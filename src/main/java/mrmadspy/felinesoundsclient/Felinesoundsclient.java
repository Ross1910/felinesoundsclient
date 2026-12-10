package mrmadspy.felinesoundsclient;

import mrmadspy.felinesoundsclient.net.FelineSoundsS2CPayload;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;

public class Felinesoundsclient implements ModInitializer {
   public void onInitialize() {
      PayloadTypeRegistry.playS2C().register(FelineSoundsS2CPayload.ID, FelineSoundsS2CPayload.CODEC);
   }
}
