package de.jakomi1.betterministructures.procedures;

import de.jakomi1.betterministructures.BetterministructuresMod;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class OnGraveStoneClickProcedure {
    public static void execute(LevelAccessor world, double x, double y, double z, LivingEntity entity) {
        if (entity == null)
            return;

        ItemStack heldItem = entity.getMainHandItem();
        if (!heldItem.is(BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(BetterministructuresMod.MODID, "grave_key")))) {
            return;
        }
        entity.setItemInHand(InteractionHand.MAIN_HAND, new ItemStack(Items.AIR));
        BlockPos pos = BlockPos.containing(x, y, z);

        if (world instanceof ServerLevel level) {
            int boneCount = Mth.nextInt(RandomSource.create(), 3, 5);

            for (int i = 0; i < boneCount; i++) {
                ItemEntity bone = new ItemEntity(level, x + 0.5, y, z + 0.5, new ItemStack(Items.BONE));
                bone.setPickUpDelay(10);
                level.addFreshEntity(bone);
            }

            ItemEntity skull = new ItemEntity(level, x + 0.5, y, z + 0.5, new ItemStack(Items.SKELETON_SKULL));
            skull.setPickUpDelay(10);
            level.addFreshEntity(skull);
        }

        world.destroyBlock(pos, false);
        if (world instanceof Level level) {
            level.playSound(null, pos, SoundEvents.CHEST_OPEN, SoundSource.BLOCKS, 1.0f, 0.0f);
        }
    }
}
