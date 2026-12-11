package mrmadspy.felinesoundsclient.client.mixin;

import mrmadspy.felinesoundsclient.sound.FelineMuteState;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.network.packet.s2c.play.PlaySoundFromEntityS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.util.Identifier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.sound.SoundEvent;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.Registries;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin({ClientPlayNetworkHandler.class})
public abstract class PlaySoundFromEntityMixin {
   @Inject(
           method = {"onPlaySoundFromEntity"},
           at = {@At("HEAD")},
           cancellable = true
   )
   private void felinesoundsclient$muteRemoteEntityStepSounds(PlaySoundFromEntityS2CPacket packet, CallbackInfo ci) {
      int entityId = packet.getEntityId();
      if (FelineMuteState.isMuted(entityId)) {
         if (isStepSound(packet.getSound())) {
            ci.cancel();
         }
      }
   }

   @Inject(
           method = {"onPlaySound"},
           at = {@At("HEAD")},
           cancellable = true
   )
   private void felinesoundsclient$mutePositionalStepSounds(PlaySoundS2CPacket packet, CallbackInfo ci) {
      LoggerFactory.getLogger("RossTest").info("-----NEW SOUND-----");
      LoggerFactory.getLogger("RossTest").info(packet.getSound().getIdAsString());
      LoggerFactory.getLogger("RossTest").info(packet.getSound().value().toString());
      LoggerFactory.getLogger("RossTest").info(packet.getSound().);
//      if (isStepSound(packet.getSound())) {
//         MinecraftClient mc = MinecraftClient.getInstance();
//         ClientWorld world = mc.world;
//         if (world != null) {
//            double x = packet.getX();
//            double y = packet.getY();
//            double z = packet.getZ();
//            if (FelineMuteState.hasMutedEntityNear(world, x, y, z, (double)20.0F)) {
//               ci.cancel();
//            }
//
//         }
//      }
   }

   private static boolean isStepSound(RegistryEntry<SoundEvent> soundEntry) {
      SoundEvent sound = soundEntry.value();
      Identifier id = Registries.SOUND_EVENT.getId(sound);
      if (id == null) {
         return false;
      } else {
         String path = id.getPath();
         return path.endsWith(".step") || path.contains(".step.");
      }
   }
}
