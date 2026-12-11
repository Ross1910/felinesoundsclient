package mrmadspy.felinesoundsclient.net;

import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;
import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.codec.PacketCodec;

public record FelineSoundsS2CPayload(int[] entityIds) implements CustomPayload {
   public static final Identifier CHANNEL = Identifier.of("mrmadspy", "feline_sounds");
   public static final CustomPayload.Id<FelineSoundsS2CPayload> ID;
   public static final PacketCodec<PacketByteBuf, FelineSoundsS2CPayload> CODEC;
   private static final int MAX_IDS = 2048;

   public FelineSoundsS2CPayload(PacketByteBuf buf) {
      this(readIds(buf));
   }

   private static int[] readIds(PacketByteBuf buf) {
      int count = buf.readInt();
      if (count < 0) {
         count = 0;
      }

      if (count > 2048) {
         count = 2048;
      }

      int[] ids = new int[count];

      for(int i = 0; i < count; ++i) {
         ids[i] = buf.readInt();
      }

      return ids;
   }

   private void write(PacketByteBuf buf) {
      int count = Math.min(this.entityIds.length, 2048);
      buf.writeInt(count);

      for(int i = 0; i < count; ++i) {
         buf.writeInt(this.entityIds[i]);
      }

   }

   public CustomPayload.Id<? extends CustomPayload> getId() {
      return ID;
   }

   static {
      ID = new CustomPayload.Id(CHANNEL);
      CODEC = PacketCodec.of(FelineSoundsS2CPayload::write, FelineSoundsS2CPayload::new);
   }
}
