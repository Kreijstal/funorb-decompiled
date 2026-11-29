/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterKind {
    int field_g;
    int field_a;
    static int field_e;
    static String field_h;
    static java.awt.Canvas field_d;
    static byte[] field_c;
    static String[] field_b;
    static String field_f;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static int getKeyboardIdleTicks(int param0) {
        int var1 = -3 % ((64 - param0) / 36);
        return ConstantColorTextureOperation.field_w;
    }

    final static void drawMenuGradientBackground(int param0, int param1) {
        int var2 = 0;
        int var3 = 0;
        if (param1 != 1) {
          return;
        }
        if (FramedPanelLayer.isGameFeatureEnabled(-22426, 0)) {
          param0 = 6;
        }
        if (param0 == 7) {
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 1, 638, 239, 723726, 2303291);
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 240, 638, 70, 2303291, 3487838);
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 310, 638, 50, 3487838, 4739447);
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 360, 638, 40, 4739447, 6712964);
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 400, 638, 35, 6712964, 10063235);
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 435, 638, 25, 10063235, 14721899);
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 460, 638, 19, 14721899, 16359760);
        } else {
          var2 = 1208736;
          var3 = 13426923;
          if (4 == param0) {
            var2 = 1207964;
            var3 = 402741;
          }
          if (param0 == 6) {
            var3 = 1207964;
            var2 = 402741;
          }
          SoftwareRasterizer.fillRectangleVerticalGradient(1, 1, 638, 478, var2, var3);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_h = null;
        field_d = null;
        field_c = null;
        int var1 = 1 % ((param0 - 18) / 53);
        field_f = null;
    }

    QuickChatParameterKind(int param0, int param1, int param2, int param3) {
        this.field_g = param0;
        this.field_a = param3;
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_8_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Torquing.field_u;
        try {
          var3_int = 1;
          while (param2 > 1) {
            if (0 != (param2 & 1)) {
              var3_int = var3_int * param1;
            }
            param2 = param2 >> 1;
            param1 = param1 * param1;
          }
          if (param0 != 25518) {
            stackIn_8_0 = 43;
            return stackIn_8_0;
          }
          if (param2 != 1) {
            stackIn_13_0 = var3_int;
            return stackIn_13_0;
          }
          stackIn_11_0 = param1 * var3_int;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var3), "k.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int incrementValue$0 = 0;
        field_h = "Unpacking graphics";
        field_e = 0;
        field_b = new String[]{"Junior Explorer", "Expert Explorer", "Master Explorer", "Extreme Explorer", "Survivor", "Master Survivor", "Junior Torquester", "Torquester", "Hoarder", "Expert Hoarder", "Master Hoarder", "Virtuoso Hoarder", "Diviner of Secrets", "Order of the Golden Torque", "Knife-edge Skillster", "Skin Artist", "Ghostlit"};
        int var0 = 0;
        field_c = new byte[32896];
        for (var1 = 0; var1 < 256; var1++) {
          for (var2 = 0; var2 <= var1; var2++) {
            incrementValue$0 = var0;
            var0++;
            field_c[incrementValue$0] = (byte)(int)(255.0 / Math.sqrt((double)((float)(var2 * var2 + var1 * var1 + 65535) / 65535.0f)));
          }
        }
        field_f = "If you do nothing the game will revert to normal view in <%0> seconds.";
    }
}
