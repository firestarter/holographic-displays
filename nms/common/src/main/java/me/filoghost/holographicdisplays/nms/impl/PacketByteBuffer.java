/*
 * Copyright (C) filoghost and contributors
 *
 * SPDX-License-Identifier: GPL-3.0-or-later
 */
package me.filoghost.holographicdisplays.nms.impl;

import io.netty.buffer.Unpooled;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.server.MinecraftServer;

import java.util.UUID;

class PacketByteBuffer {
    private static final ThreadLocal<PacketByteBuffer> LOCAL_INSTANCE = ThreadLocal.withInitial(PacketByteBuffer::new);
    private final RegistryFriendlyByteBuf buffer;

    static PacketByteBuffer get() {
        PacketByteBuffer instance = LOCAL_INSTANCE.get();
        instance.clear();
        return instance;
    }

    private PacketByteBuffer() {
        this.buffer = new RegistryFriendlyByteBuf(Unpooled.buffer(), MinecraftServer.getServer().registryAccess());
    }

    void writeBoolean(boolean flag) {
        buffer.writeBoolean(flag);
    }

    void writeByte(int i) {
        buffer.writeByte(i);
    }

    void writeShort(int i) {
        buffer.writeShort(i);
    }

    void writeInt(int i) {
        buffer.writeInt(i);
    }

    void writeDouble(double d) {
        buffer.writeDouble(d);
    }

    void writeVarInt(int i) {
        buffer.writeVarInt(i);
    }

    void writeVarIntArray(int i1) {
        writeVarInt(1);
        writeVarInt(i1);
    }

    void writeVarIntArray(int i1, int i2) {
        writeVarInt(2);
        writeVarInt(i1);
        writeVarInt(i2);
    }

    void writeUUID(UUID uuid) {
        buffer.writeUUID(uuid);
    }

    <T> void writeDataWatcherEntry(DataWatcherKey<T> key, T value) {
        buffer.writeByte(key.getIndex());
        writeVarInt(key.getSerializerTypeID());
        key.getSerializer().codec().encode(buffer, value);
    }

    void writeDataWatcherEntriesEnd() {
        buffer.writeByte(0xFF);
    }

    public RegistryFriendlyByteBuf unwrap() {
        return buffer;
    }

    void clear() {
        buffer.clear();
    }

}
