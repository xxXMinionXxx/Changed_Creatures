package net.hhdsj.changed_creatures.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.hhdsj.changed_creatures.init.ChangedCreatureModTransfurVariants;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.ltxprogrammer.changed.init.ChangedTags;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.nio.file.Path;
import java.util.*;
import java.util.concurrent.CompletableFuture;

public class AbilityLatexVariantTagsProvider implements DataProvider {

    // key = TagKey，value = 该 tag 下的变体列表
    private static final Map<TagKey<TransfurVariant<?>>, List<RegistryObject<? extends TransfurVariant<?>>>> LATEX_ENTITIES = new LinkedHashMap<>();

    private final PackOutput output;

    public AbilityLatexVariantTagsProvider(PackOutput output) {
        this.output = output;
    }

    private void addTags() {
        addLatex(ChangedTags.TransfurVariants.LATEX,
                ChangedCreatureModTransfurVariants.ABYSS_NIGHT_MARE_DRAGON_BEAST,
                ChangedCreatureModTransfurVariants.LATEX_INGERTE_FOX,
                ChangedCreatureModTransfurVariants.LATEX_EYRO_END_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_XUAN_JIN_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_XUAN_JIN_WOLF_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_PEAUNT_BUTTER_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_STEPPEN_WOLF,
                ChangedCreatureModTransfurVariants.PROTOGEN_NYXARIX,
                ChangedCreatureModTransfurVariants.LATEX_FROST_SCALE_DRAGON_TAUR,
                ChangedCreatureModTransfurVariants.LATEX_CRYSTAL_JELLY,
                ChangedCreatureModTransfurVariants.LATEX_EMBERSCALES_MAGMA_DRAGON_MALE,
                ChangedCreatureModTransfurVariants.LATEX_DUSK_DAWN_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_DUSK_DAWN_DRAGON_FEMALE,
                ChangedCreatureModTransfurVariants.LATEX_ETAN_KIND,
                ChangedCreatureModTransfurVariants.LATEX_ORANGE_FOX,
                ChangedCreatureModTransfurVariants.LATEX_KCAHRA_SHARK,
                ChangedCreatureModTransfurVariants.LATEX_BLUE_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_DARKFU_LATEX_WOLF_MALE,
                ChangedCreatureModTransfurVariants.LATEX_ICE_DRAGON,
                ChangedCreatureModTransfurVariants.INK_SUGER_PUP,
                ChangedCreatureModTransfurVariants.LATEX_KAMONA_HSGUY_DRAGON_WOLF,
                ChangedCreatureModTransfurVariants.BLACK_PUP_MALE,
                ChangedCreatureModTransfurVariants.WHITE_BLUE_PUP,
                ChangedCreatureModTransfurVariants.LATEX_PURPLE_WS_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_THREE_MONTH_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_YUN_XQ_HOT_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_FRUIT_DRAGON_WOLF,
                ChangedCreatureModTransfurVariants.LATEXYAOLINGDRAGON,
                ChangedCreatureModTransfurVariants.LATEX_YUN_XQ_ICE_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_PRTPLE_COOC_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_YUN_QI_ICE_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_RADIATION_FOX,
                ChangedCreatureModTransfurVariants.LATEXNIGHTOWL,
                ChangedCreatureModTransfurVariants.LATEX_LUO_HONG_EARLY_SPRING_FOX_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_IQ_GOLD_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_DARK_PURPLE_DRAGON_TAUR,
                ChangedCreatureModTransfurVariants.LATEX_DARK_PURPLE_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_NEONDIMNESS_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_CHENG_XI,
                ChangedCreatureModTransfurVariants.LATEX_DIVINE_SWORD_KITSUNE,
                ChangedCreatureModTransfurVariants.LATEX_GAO_HUI_FOX,
                ChangedCreatureModTransfurVariants.LATEX_HYAZINTHE_FOX,
                ChangedCreatureModTransfurVariants.LATEX_YUE_XI_FOX_FEMALE,
                ChangedCreatureModTransfurVariants.LATEX_ENKANG_DRAGON_SHARK,
                ChangedCreatureModTransfurVariants.LATEX_QIAN_GUI_SHARK,
                ChangedCreatureModTransfurVariants.LATEX_DAWN_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_BLUEVE_CAT,
                ChangedCreatureModTransfurVariants.LATEX_FLORA_FOX,
                ChangedCreatureModTransfurVariants.LATEX_LUOLONG_DRAGON_SHARK
        );
        // 水生
        addLatex(ChangedTags.TransfurVariants.AQUATIC,
                ChangedCreatureModTransfurVariants.LATEX_KCAHRA_SHARK,
                ChangedCreatureModTransfurVariants.LATEX_ENKANG_DRAGON_SHARK,
                ChangedCreatureModTransfurVariants.LATEX_QIAN_GUI_SHARK,
                ChangedCreatureModTransfurVariants.LATEX_LUOLONG_DRAGON_SHARK,
                ChangedCreatureModTransfurVariants.EMBER_PROTOGEN_DRAGON
        );

        // 有翼（背部）
        addLatex(ChangedTags.TransfurVariants.WINGED_BACK,
                ChangedCreatureModTransfurVariants.LATEX_EYRO_END_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_XUAN_JIN_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_DUSK_DAWN_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_ICE_DRAGON,
                ChangedCreatureModTransfurVariants.EMBER_PROTOGEN_DRAGON
        );

        // 深色胶乳
        addLatex(ChangedTags.TransfurVariants.DARK_LATEX,
                ChangedCreatureModTransfurVariants.LATEX_DARK_PURPLE_DRAGON,
                ChangedCreatureModTransfurVariants.LATEX_DARK_PURPLE_DRAGON_TAUR,
                ChangedCreatureModTransfurVariants.LATEX_DARKFU_LATEX_WOLF_MALE
        );

        // 四足
        addLatex(ChangedTags.TransfurVariants.QUADRUPEDAL,
                ChangedCreatureModTransfurVariants.LATEX_STEPPEN_WOLF,
                ChangedCreatureModTransfurVariants.LATEX_ORANGE_FOX
        );
    }

    @SafeVarargs
    private void addLatex(TagKey<TransfurVariant<?>> tag, RegistryObject<? extends TransfurVariant<?>>... variants) {
        List<RegistryObject<? extends TransfurVariant<?>>> list =
                LATEX_ENTITIES.computeIfAbsent(tag, k -> new ArrayList<>());
        list.addAll(Arrays.asList(variants));
    }

    @Override
    public @NotNull CompletableFuture<?> run(CachedOutput cache) {
        LATEX_ENTITIES.clear();
        addTags();

        Path dataPack = output.getOutputFolder(PackOutput.Target.DATA_PACK);
        List<CompletableFuture<?>> futures = new ArrayList<>();

        // 每个 TagKey 生成一个 json
        for (Map.Entry<TagKey<TransfurVariant<?>>, List<RegistryObject<? extends TransfurVariant<?>>>> entry : LATEX_ENTITIES.entrySet()) {
            addEntityTag(futures, cache, dataPack, entry.getKey(), entry.getValue());
        }

        return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
    }

    private static void addEntityTag(
            List<CompletableFuture<?>> futures,
            CachedOutput cache,
            Path dataPack,
            TagKey<TransfurVariant<?>> tagKey,
            List<RegistryObject<? extends TransfurVariant<?>>> entities
    ) {
        JsonArray array = new JsonArray();
        for (RegistryObject<? extends TransfurVariant<?>> obj : entities) {
            ResourceLocation id = obj.getId();
            array.add(id.toString());
        }

        JsonObject tag = new JsonObject();
        tag.addProperty("replace", false);
        tag.add("values", array);

        ResourceLocation registryId = tagKey.registry().location();
        ResourceLocation tagId = tagKey.location();

        Path path = dataPack.resolve(
                tagId.getNamespace() + "/tags/"
                        + registryId.getNamespace() + "/" + registryId.getPath() + "/"
                        + tagId.getPath() + ".json"
        );

        System.out.println("生成 tag 文件: " + path);
        futures.add(DataProvider.saveStable(cache, tag, path));
    }

    @Override
    public String getName() {
        return "ChangedCreatures Ability Latex Variant Tags";
    }
}