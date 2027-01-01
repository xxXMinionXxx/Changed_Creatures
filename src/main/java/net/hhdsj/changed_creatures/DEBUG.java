package net.hhdsj.changed_creatures;

import net.hhdsj.changed_creatures.init.ChangedCreatureModItems;
import net.hhdsj.changed_creatures.util.DNAUtil;
import net.hhdsj.changed_creatures.util.PlayerDataGetHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientChatEvent;
import net.minecraftforge.client.event.ClientChatReceivedEvent;
import net.minecraftforge.event.ServerChatEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.items.ItemHandlerHelper;

@Mod.EventBusSubscriber(modid = ChangedCreature.MODID, value = Dist.CLIENT)
public class DEBUG {
    public static float wingY = 0;
    public static float wingZ = 0;
    public static float wingX = 0;
    public static float armY = 0;
    public static float armX = 0;
    public static float armZ = 0;
    private static final boolean DEBUG = true;
    private static final int RADIUS = 6;

    // ============ 客户端：玩家发送聊天时触发 ============
    @SubscribeEvent
    public static void onClientChat(ClientChatEvent event) {
        if (!DEBUG) return;
        String raw = event.getMessage();
        if (raw == null) return;
        handleClientSide(raw.trim());
    }

    @SubscribeEvent
    public static void onClientChatReceived(ClientChatReceivedEvent event) {
        if (!DEBUG) return;
        String raw = event.getMessage().getString();
        if (raw == null) return;
        // 只对玩家自己发送的消息做处理（避免系统消息误触）
        var player = net.minecraft.client.Minecraft.getInstance().player;
        if (player != null) {
            String name = player.getGameProfile().getName();
            if (!raw.startsWith("<" + name + ">") && !raw.equals(name)) {
                // 收到的不是自己发的（格式取决于聊天类型），跳过
                // 若你的聊天格式被其他 mod 改过，这里可能匹配不到，
                // 那就干脆删掉这段，只留 ClientChatEvent。
            }
        }
        // handleClientSide(raw.trim());  // 默认注释，需要时打开
    }

    /** 纯客户端的测试命令：只改渲染参数 */
    private static void handleClientSide(String msg) {
        if ("testy+".equals(msg)) wingY += 45f;
        if ("testy-".equals(msg)) wingY -= 45f;
        if ("testz+".equals(msg)) wingZ += 45f;
        if ("testz-".equals(msg)) wingZ -= 45f;
        if ("testx+".equals(msg)) wingX += 45f;
        if ("testx-".equals(msg)) wingX -= 45f;
        if ("test0y+".equals(msg)) armY += 45f;
        if ("test0y-".equals(msg)) armY -= 45f;
        if ("test0z+".equals(msg)) armZ += 45f;
        if ("test0z-".equals(msg)) armZ -= 45f;
        if ("test0x+".equals(msg)) armX += 45f;
        if ("test0x-".equals(msg)) armX -= 45f;
        if ("test-r".equals(msg)) {
            wingX = 0f;
            wingY = 0f;
            wingZ = 0f;
            armX = 0f;
            armY = 0f;
            armZ = 0f;
        }
        System.out.println("[Client] armX=" + armX + ", armY=" + armY +", wingZ=" + armZ);
        System.out.println("[Client] wingX=" + wingX + ", wingY=" + wingY +", wingZ=" + wingZ);
        if (msg.startsWith("test2") || msg.startsWith("test3")) {
            System.out.println("[Client] wingX=" + wingX + ", wingY=" + wingY +", wingZ=" + wingZ);
        }
    }

    // ============ 服务端（单人游戏=集成服务器）：改方块/玩家数据 ============
    @SubscribeEvent
    public static void onServerChat(ServerChatEvent event) {
        if (!DEBUG) return;
        String raw = event.getRawText();
        if (raw == null) return;
        String msg = raw.trim();

        if ("test".equals(msg)) {
            doSomethingOnce(event.getPlayer());
        }

        if ("test1".equals(msg)) {
            ServerPlayer player = event.getPlayer();
            PlayerDataGetHelper.SetPlayerCanFly(player, !PlayerDataGetHelper.GetPlayerCanFly(player));
            System.out.println("[Server] CanFly = " + PlayerDataGetHelper.GetPlayerCanFly(player));
        }

        if ("test1-1".equals(msg)) {
            ServerPlayer player = event.getPlayer();
            PlayerDataGetHelper.SetPlayerCanGliding(player, !PlayerDataGetHelper.GetPlayerCanGliding(player));
            System.out.println("[Server] CanGliding = " + PlayerDataGetHelper.GetPlayerCanGliding(player));
        }

    }

    private static void doSomethingOnce(ServerPlayer player) {
        ItemStack stackToGive = new ItemStack(ChangedCreatureModItems.LATEX_BASE_ITEM.get(), 1);
        DNAUtil.saveDnaPairs(stackToGive,DNAUtil.generateRandomDna(player.level().getRandom(),0.5f));
        DNAUtil.setVariantTest(stackToGive,player.level().getRandom());
        ItemHandlerHelper.giveItemToPlayer(player, stackToGive);

        /*Level level = player.level();
        BlockPos centerPos = player.blockPosition();
        int centerY = centerPos.getY();
        boolean succeeded = false;

        for (int dx = -RADIUS; dx <= RADIUS; dx++) {
            for (int dz = -RADIUS; dz <= RADIUS; dz++) {
                if (dx * dx + dz * dz > RADIUS * RADIUS) continue;
                if (dx == 0 && dz == 0) continue; // 防止把玩家自己卡住

                BlockPos targetPos = new BlockPos(
                        centerPos.getX() + dx, centerY, centerPos.getZ() + dz);

                if (level.getBlockState(targetPos).isAir()
                        && !level.getBlockState(targetPos.below()).isAir()) {
                    level.setBlock(targetPos,
                            ChangedCreatureModBlocks.LATEX_MOLTEN_CRYSTAL.get().defaultBlockState(),
                            Block.UPDATE_ALL);
                    succeeded = true;
                }
            }
        }

        if (succeeded) {
            ((ServerLevel) level).sendParticles(
                    ParticleTypes.SNOWFLAKE,
                    player.getX(), player.getY() + 0.5, player.getZ(),
                    200, 5, 0.5, 5, 0.1);
        }*/
    }
}