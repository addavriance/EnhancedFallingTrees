package me.adda.enhanced_falling_trees.network;

import me.adda.enhanced_falling_trees.FallingTrees;
import me.adda.enhanced_falling_trees.api.platform.network.NetworkServices;
import net.minecraft.resources.Identifier;

public class PacketHandler {
	public static final Identifier CONFIG_PACKET_ID = Identifier.fromNamespaceAndPath(FallingTrees.MOD_ID, "config_packet");

	public static void register() {
		var network = NetworkServices.getNetworkService();
		// The dedicated server also needs an encoder for the clientbound packet.
		// Fabric defers the actual client receiver to its client-only entrypoint.
		network.registerServerToClientPacket(CONFIG_PACKET_ID, ConfigPacket::clientReceiver);
		network.registerClientToServerPacket(CONFIG_PACKET_ID, ConfigPacket::serverReceiver);
	}
}
