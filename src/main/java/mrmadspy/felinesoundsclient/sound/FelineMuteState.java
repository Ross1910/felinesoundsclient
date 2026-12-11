package mrmadspy.felinesoundsclient.sound;

import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;

public final class FelineMuteState {
   private static final IntSet MUTED = new IntOpenHashSet();

   private FelineMuteState() {
   }

   public static void replaceMutedIds(int[] ids) {
      MUTED.clear();

      for(int id : ids) {
         MUTED.add(id);
      }

   }

   public static boolean isMuted(int entityId) {
      return MUTED.contains(entityId);
   }

   public static void clear() {
      MUTED.clear();
   }

   public static boolean hasMutedEntityNear(World world, double x, double y, double z, double radius) {
      double r2 = radius * radius;
      IntIterator var11 = MUTED.iterator();

      while(var11.hasNext()) {
         int id = (Integer)var11.next();
         Entity e = world.getEntityById(id);
         if (e != null && e.squaredDistanceTo(x, y, z) <= r2) {
            return true;
         }
      }

      return false;
   }
}
