/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NineSliceFrame {
    static int field_b;
    static String field_d;
    static Sprite field_c;
    static int field_e;
    private Sprite[] field_a;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        if (param0 != -4775) {
          return;
        }
        field_d = null;
    }

    final static byte[] readPackedByteArray(int param0, BitPacketBuffer param1, byte[] param2, int param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        Object stackIn_3_0 = null;
        byte[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          var4_int = param1.readBits(0, param3);
          if (var4_int == 0) {
            stackIn_3_0 = null;
            return (byte[]) (stackIn_3_0);
          }
          if (param2 == null ||
            var4_int != param2.length) {
            param2 = new byte[var4_int];
          }
          var5 = param1.readBits(0, 3);
          if (param0 != -26947) {
            field_b = -9;
          }
          var6 = (byte)param1.readBits(param0 + 26947, 8);
          if (0 >= var5) {
            for (var7 = 0; var4_int > var7; var7++) {
              param2[var7] = (byte)var6;
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param2[var7] = (byte)(var6 + param1.readBits(0, var5));
            }
          }
          stackIn_18_0 = (byte[]) (param2);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("na.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawFrame(int param0, int param1, int param2, byte param3, int param4) {
        NineSliceFramePainter.drawNineSliceFrame(this.field_a, param1, param0, param2, param4, 4);
        int var6 = -101 / ((-65 - param3) / 57);
    }

    NineSliceFrame(Sprite[] param0) {
        try {
          this.field_a = param0;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "na.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = -150;
        field_d = "Pause / Options";
    }
}
