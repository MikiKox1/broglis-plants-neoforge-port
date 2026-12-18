package com.brugli.broglisplants.worldgen.tree.custom;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;

public final class SandboxTreeGrower {
    public static final TreeGrower INSTANCE = new TreeGrower("broglisplants:sandbox_tree",
        WeightedList.of(ResourceKey.create(Registries.FEATURE, Identifier.parse("broglisplants:sandbox_tree"))),
        WeightedList.of(), WeightedList.of(), null);
    private SandboxTreeGrower() {}
}
