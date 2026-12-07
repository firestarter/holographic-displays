/*
 * Copyright (C) filoghost and contributors
 *
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package me.filoghost.holographicdisplays.nms.impl;

import me.filoghost.holographicdisplays.common.PositionCoordinates;
import me.filoghost.holographicdisplays.nms.common.EntityID;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundTeleportEntityPacket;
import net.minecraft.world.entity.PositionMoveRotation;
import net.minecraft.world.phys.Vec3;

import java.util.Set;

class EntityTeleportNMSPacket extends VersionNMSPacket {

    private final Packet<?> rawPacket;

    EntityTeleportNMSPacket(EntityID entityID, PositionCoordinates position, double positionOffsetY) {
        // Since 1.21.2 the packet holds a position, a movement delta, a rotation and a set of
        // relative flags. Build it directly: the old hand-written buffer no longer matched the codec.
        Vec3 newPosition = new Vec3(position.getX(), position.getY() + positionOffsetY, position.getZ());
        PositionMoveRotation change = new PositionMoveRotation(newPosition, Vec3.ZERO, 0.0F, 0.0F);

        this.rawPacket = new ClientboundTeleportEntityPacket(entityID.getNumericID(), change, Set.of(), false);
    }

    @Override
    Packet<?> getRawPacket() {
        return rawPacket;
    }

}
