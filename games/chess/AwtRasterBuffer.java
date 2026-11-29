/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AwtRasterBuffer {
    static int field_h;
    int field_e;
    java.awt.Image field_j;
    int field_i;
    static IntrusiveDeque field_c;
    int[] field_b;
    static LobbyWidget field_g;
    static BitmapFont field_d;
    static DraggableWidgetContainer field_a;
    static long[] field_f;

    abstract void drawImage(int param0, int param1, java.awt.Graphics param2, int param3);

    final void setAsRasterTarget(int param0) {
        if (param0 != 48) {
          return;
        }
        SoftwareRasterizer.setRasterBuffer(this.field_b, this.field_e, this.field_i);
    }

    final static void drawBeveledBorder(int param0, int param1, int param2, byte param3, int param4) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = Chess.field_G;
        try {
          SoftwareRasterizer.drawHorizontalLine(param4, param0, 1 + param2, 10000536);
          SoftwareRasterizer.drawHorizontalLine(param4, param1 + param0, 1 + param2, 12105912);
          var5_int = 1;
          var6 = param1;
          if (param0 + var5_int < SoftwareRasterizer.field_a) {
            var5_int = SoftwareRasterizer.field_a - param0;
          }
          if (SoftwareRasterizer.field_b < var6 + param0) {
            var6 = -param0 + SoftwareRasterizer.field_b;
          }
          for (var7 = var5_int; var7 < var6; var7++) {
            var8 = 48 * var7 / param1 + 152;
            var9 = var8 | (var8 << 8 | var8 << 16);
            SoftwareRasterizer.field_d[param4 + (var7 + param0) * SoftwareRasterizer.field_h] = var9;
            SoftwareRasterizer.field_d[param4 + (param0 + var7) * SoftwareRasterizer.field_h + param2] = var9;
          }
          if (param3 <= 115) {
            field_f = (long[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var5), "vj.I(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_g = null;
        field_f = null;
        int var1 = -108 / ((-34 - param0) / 62);
        field_c = null;
    }

    abstract void initialize(java.awt.Component param0, int param1, int param2, int param3);

    static {
        field_c = new IntrusiveDeque();
        field_f = new long[32];
    }
}
