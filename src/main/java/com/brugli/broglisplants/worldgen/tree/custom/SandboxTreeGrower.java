package com.brugli.broglisplants.worldgen.tree.custom;

import com.brugli.broglisplants.worldgen.BroglisPlantsConfiguredFeatures;
import java.util.Optional;
import net.minecraft.world.level.block.grower.TreeGrower;

public final class SandboxTreeGrower {
    public static final TreeGrower INSTANCE = new TreeGrower("broglisplants:sandbox_tree",
            Optional.empty(), Optional.of(BroglisPlantsConfiguredFeatures.SANDBOX_TREE_KEY), Optional.empty());
    private SandboxTreeGrower() {}
}
