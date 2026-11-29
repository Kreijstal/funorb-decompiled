/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementQuery extends IntrusiveNode {
    static int field_n;
    int[] field_p;
    boolean field_o;

    final static void handleAchievementResponse(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        CipherPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        AchievementSubmission var11 = null;
        AchievementQuery var12 = null;
        CipherPacketBuffer var13 = null;
        AchievementQuery var14 = null;
        var8 = MinerDisturbance.field_ab;
        try {
          if (param0 != -15003) {
            field_n = -89;
          }
          var13 = IncomingGamePacketState.field_a;
          var2 = var13.readUnsignedByte((byte) -54);
          if (0 == var2) {
            var10 = WeightedLruCache.createAchievementBitTable(0);
            var3 = var10;
            var9 = var10;
            var4 = var9;
            var5 = var13;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte((byte) -54);
            for (var7 = 0; var6 > var7; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) 118);
            }
            var12 = (AchievementQuery) (StatefulWidgetRenderer.field_v.beginForward(110));
            if (var12 == null) {
              ClientConnectionSupport.closeGameConnection(param0 + 14967);
              return;
            }
            var12.field_p = var3;
            var12.field_o = true;
            var12.unlink(34);
            return;
          }
          if (var2 == 1) {
            var11 = (AchievementSubmission) (MineEditorShortcut.field_v.beginForward(101));
            if (var11 == null) {
              ClientConnectionSupport.closeGameConnection(param0 + 14908);
              return;
            }
            var11.unlink(param0 + 15037);
            return;
          }
          if (var2 != 2) {
            MidiPcmStream.reportClientError((Throwable) null, param0 ^ -15004, "A1: " + ArchiveLoadRequirement.formatInboundPacketDebug((byte) 116));
            ClientConnectionSupport.closeGameConnection(-110);
            return;
          }
          var14 = (AchievementQuery) (StatefulWidgetRenderer.field_v.beginForward(64));
          if (var14 == null) {
            ClientConnectionSupport.closeGameConnection(-79);
            return;
          }
          var14.field_p = WeightedLruCache.createAchievementBitTable(param0 + 15003);
          var14.field_o = true;
          var14.unlink(34);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "ki.A(" + param0 + ')');
        }
    }

    final static Sprite[] loadRgbSpriteFramesById(int param0, ResourceArchive param1, int param2, byte param3) {
        RuntimeException var4 = null;
        ResourceArchive var5 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!Bzip2State.decodeSpriteSheetFromArchive(param0, param3 ^ -261, param2, param1)) {
            return null;
          }
          if (param3 != -7) {
            var5 = (ResourceArchive) null;
            AchievementQuery.loadRgbSpriteFramesById(-56, (ResourceArchive) null, -11, (byte) 16);
          }
          stackIn_6_0 = ClearFluidEditorTool.buildDecodedRgbSpriteFrames(-29);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("ki.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    AchievementQuery() {
        this.field_o = false;
    }

    static {
    }
}
