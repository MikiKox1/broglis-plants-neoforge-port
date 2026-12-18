package com.brugli.broglisplants.block.entity.custom;

import com.brugli.broglisplants.block.BroglisPlantsBlocks;
import com.brugli.broglisplants.block.custom.SeedBomb;
import com.brugli.broglisplants.block.entity.BroglisPlantsBlockEntities;
import com.brugli.broglisplants.entity.custom.PrimedSeedBomb;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;

public class SeedBombEntity extends BlockEntity {
   public SeedBombEntity(BlockPos pPos, BlockState pBlockState) {
      super((BlockEntityType)BroglisPlantsBlockEntities.SEED_BOMB_ENTITY.get(), pPos, pBlockState);
   }

   public void tick(Level serverLevel, BlockPos pPos) {
      BlockState state = serverLevel.getBlockState(pPos);
      if (serverLevel.isClientSide || !state.is(BroglisPlantsBlocks.SEED_BOMB.get()) || state.getValue(SeedBomb.AGE) != 3) {
         return;
      }
      // Out-of-world air is replaceable too, so the search must stop at minY.
      int maxDistance = Math.max(0, pPos.getY() - serverLevel.getMinBuildHeight());
      int i = Math.min(2, maxDistance);
      while (i < maxDistance && serverLevel.getBlockState(pPos.relative(Direction.DOWN, i)).canBeReplaced()) {
         i++;
      }

      AABB aabb = new AABB(pPos).expandTowards(0.0, -i, 0.0);
      List<Player> playerList = serverLevel.getEntitiesOfClass(Player.class, aabb);
      List<Monster> monsterList = serverLevel.getEntitiesOfClass(Monster.class, aabb);
      if ((!playerList.isEmpty() || !monsterList.isEmpty()) && serverLevel.setBlock(pPos, state.setValue(SeedBomb.AGE, 0), 2)) {
            PrimedSeedBomb seedBomb = new PrimedSeedBomb(serverLevel, pPos.getX() + 0.5, pPos.getY(), pPos.getZ() + 0.5, (Player)null);
            serverLevel.addFreshEntity(seedBomb);
            serverLevel.playSound(
               (Player)null, seedBomb.getX(), seedBomb.getY(), seedBomb.getZ(), SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 0.5F, 1.0F
            );
            serverLevel.gameEvent((Player)null, GameEvent.PRIME_FUSE, pPos);
      }
   }
}
