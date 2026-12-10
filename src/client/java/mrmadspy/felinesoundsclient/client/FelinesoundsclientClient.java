package mrmadspy.felinesoundsclient.client;

import mrmadspy.felinesoundsclient.net.FelineSoundsS2CPayload;
import mrmadspy.felinesoundsclient.sound.FelineMuteState;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

@Environment(EnvType.CLIENT)
public class FelinesoundsclientClient implements ClientModInitializer {
   public void onInitializeClient() {
      ClientPlayNetworking.registerGlobalReceiver(FelineSoundsS2CPayload.ID, (payload, context) -> context.client().execute(() -> FelineMuteState.replaceMutedIds(payload.entityIds())));
      ClientPlayConnectionEvents.DISCONNECT.register((ClientPlayConnectionEvents.Disconnect)(handler, client) -> FelineMuteState.clear());
   }
}
