package paaprikaa.bonemealallflowers;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.event.entity.player.BonemealEvent;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;


@Mod(BonemealAllFlowers.MOD_ID)
public class BonemealAllFlowers {
    public static final String MOD_ID = "bonemealallflowers";

    public BonemealAllFlowers( ) {
        NeoForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void extendBonemeal(BonemealEvent bonemealEvent) {
        BlockState state = bonemealEvent.getState();
        if (state.is(BlockTags.SMALL_FLOWERS) || state.is(Blocks.SPORE_BLOSSOM) || state.is(Blocks.PITCHER_PLANT)) {
            if (!bonemealEvent.getLevel().isClientSide) {
                Block.popResource(bonemealEvent.getLevel(), bonemealEvent.getPos(), new ItemStack(state.getBlock()));
                bonemealEvent.getStack().consume(1, bonemealEvent.getPlayer());
            }
            bonemealEvent.setSuccessful(true);
        }
    }
}
