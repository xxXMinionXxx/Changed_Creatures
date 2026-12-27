package net.hhdsj.changed_creatures.util;

import net.hhdsj.changed_creatures.ChangedCreature;
import net.ltxprogrammer.changed.init.ChangedRegistry;
import net.ltxprogrammer.changed.init.ChangedTags;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DNAUtil {
    private static final String NBT_FORM_VARIANT   = "form_variant";
    private static final String NBT_FORM_DNA_PAIRS = "form_dna_pairs";

    // DNA 键常量
    public  static final int    DNA_SLOT_COUNT = 14;
    private static final String DNA_KEY_PREFIX = "pair_";
    public  static final List<String> DNA_PAIRS = List.of("A-T", "T-A", "C-G", "G-C");

    public static String getNbtFormDnaPairs(){
        return NBT_FORM_DNA_PAIRS;
    }
    public static ResourceLocation getResourceLocation(){
        return ChangedCreature.CCRL(NBT_FORM_DNA_PAIRS);
    }
    public static List<String> generateRandomDna(RandomSource random, float fillRatio) {
        float ratio = Mth.clamp(fillRatio, 0f, 1f);
        List<String> result = new ArrayList<>(DNA_SLOT_COUNT);
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            if (random.nextFloat() < ratio) {
                result.add(DNA_PAIRS.get(random.nextInt(DNA_PAIRS.size())));
            } else {
                result.add("");
            }
        }
        return result;
    }
    // 单键写入
    public static void setDnaPair(ItemStack stack, int index, @Nullable String value) {
        if (index < 0 || index >= DNA_SLOT_COUNT) return;
        if (value == null || !DNA_PAIRS.contains(value)) value = "";

        CompoundTag root = stack.getOrCreateTag();
        CompoundTag dna = root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)
                ? root.getCompound(NBT_FORM_DNA_PAIRS) : new CompoundTag();

        // 补齐 14 键，保证键集合一致
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String key = DNA_KEY_PREFIX + i;
            if (!dna.contains(key, Tag.TAG_STRING)) {
                dna.putString(key, "");
            }
        }
        dna.putString(DNA_KEY_PREFIX + index, value);
        root.put(NBT_FORM_DNA_PAIRS, dna);

        // 全空则整体移除
        cleanEmptyDna(stack);
    }

    // 单键读取
    public static String getDnaPair(ItemStack stack, int index) {
        if (index < 0 || index >= DNA_SLOT_COUNT) return "";
        CompoundTag root = stack.getTag();
        if (root == null || !root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)) return "";
        CompoundTag dna = root.getCompound(NBT_FORM_DNA_PAIRS);
        String key = DNA_KEY_PREFIX + index;
        return dna.contains(key, Tag.TAG_STRING) ? dna.getString(key) : "";
    }

    // 遗传：父 → 子
    public static void inheritDnaPairs(ItemStack parent, ItemStack child) {
        CompoundTag from = parent.getTag();
        if (from != null && from.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)) {
            child.getOrCreateTag().put(NBT_FORM_DNA_PAIRS,
                    from.getCompound(NBT_FORM_DNA_PAIRS).copy());
        }
        cleanEmptyDna(child);
    }

    // 遗传：双亲混合
    public static void inheritDnaPairs(ItemStack parentA, ItemStack parentB,
                                       ItemStack child, RandomSource random) {
        List<String> a = loadDnaPairs(parentA);
        List<String> b = loadDnaPairs(parentB);
        List<String> c = new ArrayList<>(DNA_SLOT_COUNT);
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            c.add(random.nextBoolean() ? a.get(i) : b.get(i));
        }
        saveDnaPairs(child, c);
    }

    // 变异
    public static void mutateDnaPairs(ItemStack stack, RandomSource random, float mutationChance) {
        List<String> dna = loadDnaPairs(stack);
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            if (random.nextFloat() < mutationChance) {
                dna.set(i, DNA_PAIRS.get(random.nextInt(DNA_PAIRS.size())));
            }
        }
        saveDnaPairs(stack, dna);
    }

    // 空 DNA 清理
    public static void cleanEmptyDna(ItemStack stack) {
        CompoundTag root = stack.getTag();
        if (root == null || !root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)) return;
        CompoundTag dna = root.getCompound(NBT_FORM_DNA_PAIRS);
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            if (!dna.getString(DNA_KEY_PREFIX + i).isEmpty()) return;
        }
        root.remove(NBT_FORM_DNA_PAIRS);
        if (root.isEmpty()) stack.setTag(null);
    }

    // 整段写入
    public static void saveDnaPairs(ItemStack stack, List<String> pairs) {
        CompoundTag root = stack.getOrCreateTag();
        CompoundTag dna  = new CompoundTag();
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String v = (i < pairs.size() && pairs.get(i) != null) ? pairs.get(i) : "";
            if (!v.isEmpty() && !DNA_PAIRS.contains(v)) v = "";
            dna.putString(DNA_KEY_PREFIX + i, v);
        }
        root.put(NBT_FORM_DNA_PAIRS, dna);
        cleanEmptyDna(stack);
    }

    public static void saveEmptyDnaPairs(ItemStack stack) {
        CompoundTag root = stack.getOrCreateTag();
        CompoundTag dna  = new CompoundTag();
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            dna.putString(DNA_KEY_PREFIX + i, "");
        }
        root.put(NBT_FORM_DNA_PAIRS, dna);
        cleanEmptyDna(stack);
    }

    // 整段读取
    public static List<String> loadDnaPairs(ItemStack stack) {
        List<String> result = new ArrayList<>(Collections.nCopies(DNA_SLOT_COUNT, ""));
        CompoundTag root = stack.getTag();
        if (root == null || !root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND))
            return result;
        CompoundTag dna = root.getCompound(NBT_FORM_DNA_PAIRS);
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String key = DNA_KEY_PREFIX + i;
            if (dna.contains(key, Tag.TAG_STRING))
                result.set(i, dna.getString(key));
        }
        return result;
    }

    // 规范化 DNA NBT（旧存档修复）
    public static void normalizeDna(ItemStack stack) {
        CompoundTag root = stack.getTag();
        if (root == null) return;
        if (!root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)) return;
        CompoundTag dna = root.getCompound(NBT_FORM_DNA_PAIRS);

        boolean any = false;
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String key = DNA_KEY_PREFIX + i;
            if (!dna.contains(key, Tag.TAG_STRING)) {
                dna.putString(key, "");
            }
            if (!dna.getString(key).isEmpty()) any = true;
        }
        if (!any) {
            root.remove(NBT_FORM_DNA_PAIRS);
            if (root.isEmpty()) stack.setTag(null);
        }
    }

    public static String getVariantId(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(NBT_FORM_VARIANT)) return null;
        String v = tag.getString(NBT_FORM_VARIANT);
        return v.isEmpty() ? null : v;
    }

    public static void setVariant(ItemStack stack, @Nullable String variantId) {
        CompoundTag tag = stack.getOrCreateTag();
        if (variantId == null || variantId.isEmpty()) {
            tag.remove(NBT_FORM_VARIANT);
            if (tag.isEmpty()) stack.setTag(null);
        } else {
            tag.putString(NBT_FORM_VARIANT, variantId);
        }
    }

    public static void setVariantTest(ItemStack stack,RandomSource random) {
        CompoundTag tag = stack.getOrCreateTag();
        try {
            var variants = ChangedRegistry.TRANSFUR_VARIANT.get()
                    .getValues().stream()
                    .filter(v -> !v.getFormId().equals(ResourceLocation.tryParse("changed:form_special")))
                    .filter(v -> !v.is(ChangedTags.TransfurVariants.TEMPORARY_ONLY))
                    .sorted(Comparator.comparing(v -> v.getFormId().toString()))
                    .toList();
                String variantId = variants.get(random.nextInt(0,variants.size()-1)).getFormId().toString();
                tag.putString(NBT_FORM_VARIANT, variantId);
        } catch (Exception ignored) {}
    }
    public static boolean hasVariant(ItemStack stack) {
        return getVariantId(stack) != null;
    }

    public static boolean hasDnaPairs(ItemStack stack) {
        CompoundTag root = stack.getTag();
        if (root == null) return false;
        if (!root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)) return false;
        CompoundTag dna = root.getCompound(NBT_FORM_DNA_PAIRS);

        int filledCount = 0;
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String key = DNA_KEY_PREFIX + i;
            if (dna.contains(key, Tag.TAG_STRING) && !dna.getString(key).isEmpty()) {
                filledCount++;
            }
        }
        return filledCount >= 1;
    }

    public static void fastCleanData(ItemStack stack){
        setVariant(stack,"");
        cleanEmptyDna(stack);
    }
}