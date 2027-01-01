package net.hhdsj.changed_creatures.event;

import net.hhdsj.changed_creatures.ChangedCreature;
import net.hhdsj.changed_creatures.capability.EntityCapabilityProvider;
import net.hhdsj.changed_creatures.capability.IEntityCapability;
import net.hhdsj.changed_creatures.init.ChangedCreatureModCapabilities;
import net.hhdsj.changed_creatures.item.LatexBaseItem;
import net.hhdsj.changed_creatures.network.packets.EntityDnaSyncPacket;
import net.hhdsj.changed_creatures.util.DNAUtil;
import net.hhdsj.changed_creatures.util.EntityDataHelper;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.ltxprogrammer.changed.entity.TransfurCause;
import net.ltxprogrammer.changed.entity.TransfurContext;
import net.ltxprogrammer.changed.entity.variant.TransfurVariant;
import net.ltxprogrammer.changed.init.ChangedRegistry;
import net.ltxprogrammer.changed.init.ChangedTags;
import net.ltxprogrammer.changed.process.ProcessTransfur;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;

@Mod.EventBusSubscriber(modid = ChangedCreature.MODID)
public class PlayerEntityDataHandler {

    @SubscribeEvent
    public static void onPlayerClone(PlayerEvent.Clone event) {
        event.getOriginal().reviveCaps();
        event.getOriginal().getCapability(ChangedCreatureModCapabilities.ENTITY).ifPresent(oldCap -> {
            event.getEntity().getCapability(ChangedCreatureModCapabilities.ENTITY).ifPresent(newCap -> {
                newCap.setDnas(new ArrayList<>(oldCap.getDnas()));
            });
        });
        event.getOriginal().invalidateCaps();

        if (event.getEntity() instanceof ServerPlayer newPlayer) {
            newPlayer.getCapability(ChangedCreatureModCapabilities.ENTITY).ifPresent(cap -> {
                EntityDnaSyncPacket.syncToTrackers(newPlayer, cap.getDnas());
                EntityDnaSyncPacket.syncToPlayer(newPlayer, newPlayer, cap.getDnas());
            });
        }
    }

    @SubscribeEvent
    public static void onStartTracking(PlayerEvent.StartTracking event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        Entity target = event.getTarget();

        player.serverLevel().getServer().execute(() -> {
            target.getCapability(ChangedCreatureModCapabilities.ENTITY)
                    .resolve()
                    .ifPresent(cap -> EntityDnaSyncPacket.syncToPlayer(player, target, cap.getDnas()));
        });
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        event.register(IEntityCapability.class);
    }

    @SubscribeEvent
    public static void onAttachCapabilitiesEntity(AttachCapabilitiesEvent<Entity> event) {
        if (event.getCapabilities().containsKey(DNAUtil.getResourceLocation())) return;

        if (event.getObject() instanceof ChangedEntity || event.getObject() instanceof Player) {
            event.addCapability(DNAUtil.getResourceLocation(), new EntityCapabilityProvider());
        }
    }

    @SubscribeEvent
    public static void onEntityJoinLevel(EntityJoinLevelEvent event) {
        Entity entity = event.getEntity();
        Level level = event.getLevel();

        if (level.isClientSide() || event.loadedFromDisk()) return;
        if (!EntityDataHelper.getDnas(entity).isEmpty()) return;
        entity.getCapability(ChangedCreatureModCapabilities.ENTITY).ifPresent(cap -> {
            if (!(entity instanceof ChangedEntity || entity instanceof ServerPlayer)) return;
            if (cap.getDnas().isEmpty()) {
                List<String> initialDnas = DNAUtil.generateRandomDna(level.getRandom(), 0.95f);
                cap.setDnas(initialDnas);
                System.out.println("实体:" + entity.getStringUUID() + "\nDna序列数据:" + initialDnas);
            }
            EntityDnaSyncPacket.syncToTrackers(entity, cap.getDnas());

            if (entity instanceof ServerPlayer player) {
                EntityDnaSyncPacket.syncToPlayer(player, entity, cap.getDnas());
            }
        });
    }

    @SubscribeEvent
    public static void onEntityInteract(PlayerInteractEvent.EntityInteract event) {
        Player player = event.getEntity();
        Entity target = event.getTarget();
        InteractionHand hand = event.getHand();
        ItemStack itemInHand = player.getItemInHand(hand);
        if (player.level().isClientSide) return;

        if (!itemInHand.isEmpty()) {
            handleItemInHand(player, target, itemInHand, hand);
        }
    }

    private static void handleItemInHand(Player player, Entity target, ItemStack item, InteractionHand hand) {
        if (!(item.getItem() instanceof LatexBaseItem)) return;

        if (DNAUtil.hasVariant(item) && DNAUtil.hasDnaPairs(item)) {
            if (!(target instanceof LivingEntity livingEntity)) return;
            String variantId = DNAUtil.getVariantId(item);
            if (variantId == null) return;
            TransfurVariant<?> variant = ChangedRegistry.TRANSFUR_VARIANT.get()
                    .getValue(ResourceLocation.tryParse(variantId));
            if (variant == null) return;

            EntityDataHelper.setDnasAndSync(livingEntity, DNAUtil.loadDnaPairs(item));
            ProcessTransfur.transfur(livingEntity, target.level(), variant, true,
                    TransfurContext.hazard(TransfurCause.DEFAULT));

            if (!player.getAbilities().instabuild) {
                item.shrink(1);
            }
            return;
        }

        if (DNAUtil.hasDnaPairs(item)) return;
        TransfurVariant<?> variant;
        List<String> dnaPairs;

        if (target instanceof Player player1) {
            var current = ProcessTransfur.getPlayerTransfurVariant(player1);
            if (current == null) return;
            variant = current.getParent();
            if (variant == null) return;
            dnaPairs = EntityDataHelper.getDnas(player1);
        } else if (target instanceof ChangedEntity changedEntity) {
            variant = changedEntity.getSelfVariant();
            if (variant == null) return;
            dnaPairs = EntityDataHelper.getDnas(target);
        } else {
            return;
        }

        if (item.getCount() > 1) {
            ItemStack one = item.copy();
            one.setCount(1);
            item.shrink(1);

            DNAUtil.saveDnaPairs(one, dnaPairs);
            DNAUtil.setVariant(one, variant.getFormId().toString());

            if (!player.getInventory().add(one)) {
                player.drop(one, false);
            }
        } else {
            DNAUtil.saveDnaPairs(item, dnaPairs);
            DNAUtil.setVariant(item, variant.getFormId().toString());
        }
    }

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent event) {

        if (!(event.getEntity() instanceof Player player)) return;
        if (event.getSource().is(ChangedTags.DamageTypes.IS_TRANSFUR)) {
            if (ProcessTransfur.getPlayerTransfurVariant(player) == null) {
                if (event.getSource().getEntity() != null) {
                    EntityDataHelper.setDnasAndSync(player,EntityDataHelper.getDnas(event.getSource().getEntity()));
                }
            }
        }
    }
}