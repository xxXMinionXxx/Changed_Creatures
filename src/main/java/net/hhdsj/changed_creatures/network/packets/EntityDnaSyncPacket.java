package net.hhdsj.changed_creatures.network.packets;

import net.hhdsj.changed_creatures.ChangedCreature;
import net.hhdsj.changed_creatures.init.ChangedCreatureModCapabilities;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.LogicalSide;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.network.PacketDistributor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

public class EntityDnaSyncPacket implements ChangedPacket {

    private final int entityId;
    private final List<String> dnas;

    // 服务端构造：写入时使用，做一次防御性拷贝
    public EntityDnaSyncPacket(int entityId, List<String> dnas) {
        this.entityId = entityId;
        this.dnas = dnas != null ? new ArrayList<>(dnas) : new ArrayList<>();
    }

    // 客户端反序列化构造：由你的 PacketHandler 调用
    public EntityDnaSyncPacket(FriendlyByteBuf buf) {
        this.entityId = buf.readVarInt();
        int size = buf.readVarInt();
        List<String> list = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            list.add(buf.readUtf());
        }
        this.dnas = list;
    }

    @Override
    public void write(FriendlyByteBuf buffer) {
        buffer.writeVarInt(entityId);
        buffer.writeVarInt(dnas.size());
        for (String dna : dnas) {
            buffer.writeUtf(dna);
        }
    }

    @Override
    public CompletableFuture<Void> handle(NetworkEvent.Context context,
                                          CompletableFuture<Level> levelFuture,
                                          Executor sidedExecutor) {
        LogicalSide side = context.getDirection().getReceptionSide();
        if (side != LogicalSide.CLIENT) {
            return CompletableFuture.failedFuture(
                    makeIllegalSideException(side, LogicalSide.CLIENT));
        }

        context.setPacketHandled(true);

        return levelFuture.thenAcceptAsync(level ->
                        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> {
                            Entity entity = level.getEntity(entityId);
                            if (entity != null) {
                                entity.getCapability(ChangedCreatureModCapabilities.ENTITY)
                                        .ifPresent(cap -> cap.setDnas(dnas));
                            }
                        }),
                sidedExecutor);
    }

    public static void syncToTrackers(Entity entity, List<String> dnas) {
        ChangedCreature.PACKETS.getPacketHandler().send(
                PacketDistributor.TRACKING_ENTITY.with(() -> entity),
                new EntityDnaSyncPacket(entity.getId(), dnas)
        );
    }

    public static void syncToPlayer(ServerPlayer player, Entity entity, List<String> dnas) {
        ChangedCreature.PACKETS.getPacketHandler().send(
                PacketDistributor.PLAYER.with(() -> player),
                new EntityDnaSyncPacket(entity.getId(), dnas)
        );
    }
}