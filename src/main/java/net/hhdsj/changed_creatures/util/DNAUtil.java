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
        String pair = dna.contains(key, Tag.TAG_STRING) ? dna.getString(key) : "";
        return DNA_PAIRS.contains(pair) ? pair : "";
    }

    // 遗传：父 → 子
    public static void inheritDnaPairs(ItemStack parent, ItemStack child) {
        saveDnaPairs(child, loadDnaPairs(parent));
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
        mutateDnaPairs(stack, random, mutationChance, mutationChance);
    }

    public static void mutateDnaPairs(ItemStack stack, RandomSource random,
                                      float minMutationChance, float maxMutationChance) {
        float minChance = Mth.clamp(Math.min(minMutationChance, maxMutationChance), 0f, 1f);
        float maxChance = Mth.clamp(Math.max(minMutationChance, maxMutationChance), 0f, 1f);
        List<String> dna = loadDnaPairs(stack);
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String currentPair = dna.get(i);
            if (!currentPair.isEmpty()
                    && random.nextFloat() < Mth.lerp(random.nextFloat(), minChance, maxChance)) {
                int nextPair = random.nextInt(DNA_PAIRS.size() - 1);
                int currentIndex = DNA_PAIRS.indexOf(currentPair);
                if (nextPair >= currentIndex) nextPair++;
                dna.set(i, DNA_PAIRS.get(nextPair));
            }
        }
        saveDnaPairs(stack, dna);
    }

    // 空 DNA 清理
    public static void cleanEmptyDna(ItemStack stack) {
        CompoundTag root = stack.getTag();
        if (root == null || !root.contains(NBT_FORM_DNA_PAIRS, Tag.TAG_COMPOUND)) return;
        CompoundTag dna = root.getCompound(NBT_FORM_DNA_PAIRS);
        boolean hasDna = false;
        for (int i = 0; i < DNA_SLOT_COUNT; i++) {
            String key = DNA_KEY_PREFIX + i;
            String pair = dna.contains(key, Tag.TAG_STRING) ? dna.getString(key) : "";
            pair = getValidDnaPair(pair);
            dna.putString(key, pair);
            hasDna |= !pair.isEmpty();
        }
        if (hasDna) return;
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
                result.set(i, getValidDnaPair(dna.getString(key)));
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
            String pair = dna.contains(key, Tag.TAG_STRING) ? dna.getString(key) : "";
            pair = getValidDnaPair(pair);
            dna.putString(key, pair);
            if (!pair.isEmpty()) any = true;
        }
        if (!any) {
            root.remove(NBT_FORM_DNA_PAIRS);
            if (root.isEmpty()) stack.setTag(null);
        }
    }

    public static String getVariantId(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(NBT_FORM_VARIANT, Tag.TAG_STRING)) return null;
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
        var variants = ChangedRegistry.TRANSFUR_VARIANT.get()
                .getValues().stream()
                .filter(v -> !v.getFormId().equals(ResourceLocation.tryParse("changed:form_special")))
                .filter(v -> !v.is(ChangedTags.TransfurVariants.TEMPORARY_ONLY))
                .sorted(Comparator.comparing(v -> v.getFormId().toString()))
                .toList();
        if (!variants.isEmpty()) {
            setVariant(stack, variants.get(random.nextInt(variants.size())).getFormId().toString());
        }
    }
    public static boolean hasVariant(ItemStack stack) {
        return getVariantId(stack) != null;
    }

    public static boolean hasDnaPairs(ItemStack stack) {
        return loadDnaPairs(stack).stream().anyMatch(pair -> !pair.isEmpty());
    }

    public static void fastCleanData(ItemStack stack){
        setVariant(stack,"");
        cleanEmptyDna(stack);
    }

    private static String getValidDnaPair(String pair) {
        return DNA_PAIRS.contains(pair) ? pair : "";
    }

}