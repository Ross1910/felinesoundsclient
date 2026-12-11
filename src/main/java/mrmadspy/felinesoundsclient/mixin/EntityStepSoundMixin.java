package mrmadspy.felinesoundsclient.mixin;

import mrmadspy.felinesoundsclient.sound.FelineMuteState;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import org.slf4j.LoggerFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Entity.class})
public abstract class EntityStepSoundMixin {
   @Inject(
           method = {"playStepSound"},
           at = {@At("HEAD")},
           cancellable = true
   )
   private void felinesoundsclient$muteStepSounds(BlockPos pos, BlockState state, CallbackInfo ci) {
      Entity self = (Entity)(Object)this;
      if (FelineMuteState.isMuted(self.getId())) {
         ci.cancel();
      }

   }
}
