/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GamePacketDiagnostics {
    static RgbSprite field_d;
    static AccountValidationError field_f;
    static int field_j;
    static String[] field_c;
    static WidgetTheme field_e;
    static RgbSprite field_g;
    static PlatformTaskDispatcher field_b;
    static int field_i;
    static long field_h;
    static RgbSprite field_a;

    final static String formatGamePacketDiagnostics(byte param0) {
        int var2 = 0;
        String var1;
        int var3;
        int var4;
        int var5;
        String var6;
        String var7;
        String var8;
        var5 = HostileSpawn.field_I ? 1 : 0;
        var6 = "(" + DebouncedFieldValidator.field_f + " " + ArchiveRequest.field_u + " " + PendingIntegerRecordUpdate.field_o + ") " + ImageProducerRasterBuffer.field_k;
        var1 = var6;
        if (PendingScoreSubmission.field_q > 0) {
          var1 = var6 + ":";
          for (var2 = 0; var2 < PendingScoreSubmission.field_q; var2++) {
            var7 = var1 + ' ';
            var1 = var7;
            var3 = 255 & AsyncUrlDownload.field_g.field_n[var2];
            var4 = var3 >> 4;
            if (var4 >= 10) {
              var4 += 55;
            } else {
              var4 += 48;
            }
            var3 = var3 & 15;
            if (var3 < 10) {
              var3 += 48;
            } else {
              var3 += 55;
            }
            var8 = var7 + (char)var4;
            var1 = var8 + (char)var3;
          }
        }
        if (param0 < -121) {
          return var1;
        }
        return (String) null;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_g = null;
        field_d = null;
        field_a = null;
        field_c = null;
        field_f = null;
        if (param0 != -105) {
          return;
        }
        field_e = null;
    }

    static {
        field_j = 0;
        field_c = new String[16];
        field_i = -1;
        field_f = new AccountValidationError();
    }
}
