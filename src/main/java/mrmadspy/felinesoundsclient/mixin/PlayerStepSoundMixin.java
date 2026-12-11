package mrmadspy.felinesoundsclient.mixin;

import mrmadspy.felinesoundsclient.sound.FelineMuteState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PlayerEntity.class})
public abstract class PlayerStepSoundMixin {
   @Inject(
           method = {"playStepSound"},
           at = {@At("HEAD")},
           cancellable = true
   )
   private void felinesoundsclient$muteMyStepSounds(BlockPos pos, BlockState state, CallbackInfo ci) {
      PlayerEntity self = (PlayerEntity)(Object)this;
      if (FelineMuteState.isMuted(self.getId())) {
         ci.cancel();
      }

   }
}
