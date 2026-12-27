package net.hhdsj.changed_creatures.event;

import net.hhdsj.changed_creatures.ChangedCreature;
import net.hhdsj.changed_creatures.util.DNAUtil;
import net.hhdsj.changed_creatures.util.EntityDataHelper;
import net.ltxprogrammer.changed.entity.ChangedEntity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@Mod.EventBusSubscriber(modid = ChangedCreature.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class DNAAttributeHandler {

    private static final int SLOT_COUNT = DNAUtil.DNA_SLOT_COUNT;
    private static final int USED_SLOTS = 10;

    private static final int UPDATE_INTERVAL = 40;

    private static final Attribute[] SLOT_ATTRIBUTES = {
            Attributes.MAX_HEALTH,
            Attributes.MOVEMENT_SPEED,
            Attributes.ATTACK_DAMAGE,
            Attributes.ATTACK_SPEED,
            Attributes.JUMP_STRENGTH,
            Attributes.ARMOR,
            Attributes.ARMOR_TOUGHNESS,
            Attributes.KNOCKBACK_RESISTANCE,
            Attributes.MOVEMENT_SPEED,
            Attributes.LUCK
    };

    private static final double[] SLOT_PERCENT_AT_100 = {
            0.25,  // 生命
            0.20,  // 速度
            0.50,  // 攻击
            0.10,  // 攻速
            0.20,  // 跳跃
            0.50,  // 护甲
            0.50,  // 韧性
            0.20,  // 击退抗性
            0.20,  // 游泳
            0.00   // 幸运走固定值
    };

    private static final double LUCK_BONUS_AT_100 = 5.0;
    private static final UUID[] SLOT_UUIDS = new UUID[SLOT_COUNT];
    static {
        for (int i = 0; i < SLOT_COUNT; i++) {
            SLOT_UUIDS[i] = UUID.nameUUIDFromBytes(
                    (ChangedCreature.MODID + "dna_attr_" + i).getBytes(StandardCharsets.UTF_8));
        }
    }

    @SubscribeEvent
    public static void onLivingTick(LivingEvent.LivingTickEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity instanceof ChangedEntity || entity instanceof Player)) return;
        if (entity.level().isClientSide) return;
        if (entity.tickCount % UPDATE_INTERVAL != 0) return;

        List<String> dna = EntityDataHelper.getDnas(entity);
        applyDnaModifiers(entity, dna);
    }

    private static void applyDnaModifiers(LivingEntity entity, List<String> dna) {
        for (int i = 0; i < USED_SLOTS; i++) {
            removeModifier(entity, i);
        }

        if (dna == null || dna.isEmpty()) return;

        for (int i = 0; i < USED_SLOTS && i < dna.size(); i++) {
            double percent = dnaToPercent(dna.get(i));
            if (percent <= 0) continue;

            Attribute attr = SLOT_ATTRIBUTES[i];
            AttributeInstance inst = entity.getAttribute(attr);
            if (inst == null) continue;

            double amount;
            if (i == 9) {
                amount = LUCK_BONUS_AT_100 * percent;
            } else {
                amount = inst.getBaseValue() * SLOT_PERCENT_AT_100[i] * percent;
            }
            if (Math.abs(amount) < 1e-6) continue;

            inst.addPermanentModifier(new AttributeModifier(
                    SLOT_UUIDS[i],
                    "dna_attr_" + i,
                    amount,
                    AttributeModifier.Operation.ADDITION
            ));
        }
    }

    private static void removeModifier(LivingEntity entity, int slot) {
        AttributeInstance inst = entity.getAttribute(SLOT_ATTRIBUTES[slot]);
        if (inst != null) {
            inst.removeModifier(SLOT_UUIDS[slot]);
        }
    }

    private static double dnaToPercent(String pair) {
        if (pair == null || pair.isEmpty()) return 0;
        return switch (pair) {
            case "A-T" -> 0.25;
            case "T-A" -> 0.50;
            case "C-G" -> 0.75;
            case "G-C" -> 1.00;
            default    -> 0;
        };
    }
}