package me.adda.enhanced_falling_trees.utils;

import io.netty.handler.codec.DecoderException;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BlockMapEntityData implements EntityDataSerializer<Map<BlockPos, BlockState>> {
	private static final int MAX_BLOCKS = 1000;

	public static final EntityDataSerializer<Map<BlockPos, BlockState>> BLOCK_MAP = new BlockMapEntityData();

	@Override
	public Map<BlockPos, BlockState> copy(Map<BlockPos, BlockState> value) {
		return new ConcurrentHashMap<>(value);
	}

	@Override
	public StreamCodec<? super RegistryFriendlyByteBuf, Map<BlockPos, BlockState>> codec() {
		return StreamCodec.of(
				(buffer, value) -> {
					var entries = value.entrySet().stream().limit(MAX_BLOCKS).toList();
					buffer.writeVarInt(entries.size());

					for (var entry : entries) {
						buffer.writeBlockPos(entry.getKey());
						buffer.writeVarInt(Block.getId(entry.getValue()));
					}
				},
				buffer -> {
					int size = buffer.readVarInt();
					if (size < 0 || size > MAX_BLOCKS) {
						throw new DecoderException("Invalid falling tree block count: " + size);
					}

					Map<BlockPos, BlockState> blocks = new HashMap<>(size);
					for (int i = 0; i < size; i++) {
						blocks.put(buffer.readBlockPos(), Block.stateById(buffer.readVarInt()));
					}
					return blocks;
				}
		);
	}
}
