
package com.example.autopickup;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;

@Mod("autopickup")
public class AutoPickup {

    public AutoPickup() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (player == null || player.level().isClientSide()) return;

        Block block = event.getState().getBlock();

        var drops = Block.getDrops(event.getState(), (net.minecraft.server.level.ServerLevel) event.getLevel(), event.getPos(), null);

        for (ItemStack stack : drops) {
            boolean added = player.getInventory().add(stack);
            if (!added) {
                player.drop(stack, false);
            }
        }

        event.setCanceled(true);
        event.getLevel().destroyBlock(event.getPos(), false);
    }
}
