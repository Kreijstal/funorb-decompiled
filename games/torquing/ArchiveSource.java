/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveSource {
    static String[] field_a;

    abstract ArchiveIndex loadIndex(byte param0);

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    final static String formatInboundPacketDiagnostics(int param0) {
        int var2 = 0;
        String var7 = null;
        int var3 = 0;
        int var4 = 0;
        String var8 = null;
        int var5 = Torquing.field_u;
        String var6 = "(" + UrlRequest.field_d + " " + IntrusiveNodeHashTable.field_f + " " + ProceduralTextureArchive.field_h + ") " + AchievementUnlockState.field_e;
        String var1 = var6;
        if (param0 > ~PacketReceiveState.field_a) {
          var1 = var6 + ":";
          for (var2 = 0; var2 < PacketReceiveState.field_a; var2++) {
            var7 = var1 + ' ';
            var3 = ScaledVectorShape.field_d.payload[var2] & 255;
            var4 = var3 >> 4;
            var3 = var3 & 15;
            if (var4 < 10) {
              var4 += 48;
            } else {
              var4 += 55;
            }
            if (var3 >= 10) {
              var3 += 55;
            } else {
              var3 += 48;
            }
            var8 = var7 + (char)var4;
            var1 = var8 + (char)var3;
          }
        }
        return var1;
    }

    public static void clearArchiveSourceSharedText(byte param0) {
        if (param0 < 1) {
          ArchiveSource.formatInboundPacketDiagnostics(-64);
        }
        field_a = null;
    }

    abstract byte[] takeGroupData(int param0, boolean param1);

    static {
    }
}
