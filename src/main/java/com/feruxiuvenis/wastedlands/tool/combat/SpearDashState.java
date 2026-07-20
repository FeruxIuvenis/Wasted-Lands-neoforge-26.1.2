package com.feruxiuvenis.wastedlands.tool.combat;

import net.minecraft.world.phys.Vec3;

import java.util.HashSet;
import java.util.Set;

/** Transient per-player state for an in-progress spear dash. Not saved to disk. */
public final class SpearDashState {
    public boolean active = false;
    public Vec3 direction = Vec3.ZERO;
    public double remainingDistance = 0.0;
    public float chargeRatio = 0.0f;
    public ModSpear sourceItem = null;
    public final Set<Integer> hitEntityIds = new HashSet<>();
}