/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class InstrumentEnvelope {
    int field_i;
    int field_j;
    int field_a;
    static String field_d;
    int field_f;
    static RenderSprite unachievedSprite;
    int field_l;
    byte[] field_e;
    int field_h;
    static int field_c;
    int field_b;
    byte[] field_g;

    public static void clearStaticReferences(byte param0) {
        unachievedSprite = null;
        if (param0 >= -69) {
          return;
        }
        field_d = null;
    }

    final static void readQueuedValueArrayResponse(int param0) {
        Object var16 = null;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param0 <= 39) {
            unachievedSprite = (RenderSprite) null;
          }
          CipherPacketBuffer var13 = IntKeyLookup.incomingPacket;
          int var2 = var13.readUnsignedByte(121);
          if (var2 == 0) {
            int[] var11 = OpenGlVertexBufferObject.allocateReplyValues(true);
            int[] var17 = var11;
            int[] var15 = var17;
            int[] var3 = var15;
            int[] var10 = var11;
            int[] var4 = var10;
            CipherPacketBuffer var5 = var13;
            int var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(-97);
            for (int var7 = 0; var7 < var6; var7++) {
              var10[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) 124);
            }
            AchievementStateRequest var16_ref = (AchievementStateRequest) (ModelMeshGeometry.field_w.first(268435455));
            if (var16_ref == null) {
              ClientTimingAndSocketCleanupState.closeGameSocket(true);
              return;
            }
            var16_ref.field_g = true;
            var16_ref.field_e = var17[0];
            var16_ref.field_f = var3;
            var16_ref.unlink(-124);
            return;
          }
          if (var2 == 1) {
            AchievementSubmission var12 = (AchievementSubmission) (OpenGlFoamWaterReflectionEffect.field_j.first(268435455));
            if (var12 == null) {
              ClientTimingAndSocketCleanupState.closeGameSocket(true);
              return;
            }
            var12.unlink(-123);
          } else if (var2 == 2) {
            AchievementStateRequest var14 = (AchievementStateRequest) (ModelMeshGeometry.field_w.first(268435455));
            if (var14 == null) {
              ClientTimingAndSocketCleanupState.closeGameSocket(true);
              return;
            }
            var14.field_f = OpenGlVertexBufferObject.allocateReplyValues(true);
            var14.field_g = true;
            var14.field_e = var14.field_f[0];
            var14.unlink(-125);
          } else {
            ClientErrorAndReconnectState.reportClientException("A1: " + CipherPacketBuffer.describeIncomingPacket((byte) 65), (byte) -52, (Throwable) null);
            ClientTimingAndSocketCleanupState.closeGameSocket(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "dh.A(" + param0 + ')');
        }
    }

    final static void switchMidiScore(int param0, int param1, boolean param2, int param3, MusicTrack param4) {
        try {
          DualLinkNode.field_e.switchTrack((byte) -50, param3, !param2 ? true : false, param1, param4, param0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "dh.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = "If you do nothing the game will revert to normal view in <%0> seconds.";
        field_c = -1;
    }
}
