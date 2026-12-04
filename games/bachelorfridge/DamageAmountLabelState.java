/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DamageAmountLabelState {
    static String field_a;

    public static void releaseStatics(int param0) {
        if (param0 != -454605656) {
          return;
        }
        field_a = null;
    }

    final static void blendPixelWithinRaster(int param0, int param1, int param2, byte param3, int param4) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        int var10 = 0;
        int var12 = 0;
        int var13 = 0;
        if (param0 < 0) {
          return;
        }
        if (SoftwareRasterizer.field_i <= param0) {
          return;
        }
        if (param1 < 0) {
          return;
        }
        if (SoftwareRasterizer.field_c <= param1) {
          return;
        }
        if (param2 == 255) {
          SoftwareRasterizer.field_e[param0 + SoftwareRasterizer.field_i * param1] = param4;
          return;
        }
        if (param3 <= -95) {
          var5 = 256 - param2;
          var6 = ((param4 & 16759249) >> 16) * param2;
          var7 = (255 & param4 >> 8) * param2;
          var8 = param2 * (255 & param4);
          var9 = param0 + SoftwareRasterizer.field_i * param1;
          var11 = ((65384 & SoftwareRasterizer.field_e[var9]) >> 8) * var5;
          var10 = ((SoftwareRasterizer.field_e[var9] & 16765900) >> 16) * var5;
          var12 = (255 & SoftwareRasterizer.field_e[var9]) * var5;
          var13 = (var8 + var12 >> 8) + ((var7 + var11 >> 8 << 8) + (var6 + var10 >> 8 << 16));
          SoftwareRasterizer.field_e[var9] = var13;
          return;
        }
    }

    final static int packChatFilterSettings(boolean param0) {
        if (!param0) {
          return SavedRasterState.field_g + (IncomingGamePacketState.field_c << 2) + (ShuffleSpecial.field_p << 4);
        }
        field_a = (String) null;
        return SavedRasterState.field_g + (IncomingGamePacketState.field_c << 2) + (ShuffleSpecial.field_p << 4);
    }

    static {
        field_a = "Damage <%0>";
    }
}
