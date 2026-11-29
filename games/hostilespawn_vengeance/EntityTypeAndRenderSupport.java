/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EntityTypeAndRenderSupport {
    static int[] field_c;
    static java.applet.Applet field_g;
    static int field_f;
    static int[] field_a;
    static RgbSprite field_b;
    static boolean field_e;
    static RgbSprite field_d;

    final static int sampleFixedPointSine(int param0, int param1) {
        param0 = param0 & param1;
        if (4096 <= param0) {
          return param0 < 6144 ? -DequeWidgetContainer.field_B[-4096 + param0] : -DequeWidgetContainer.field_B[8192 - param0];
        }
        return param0 < 2048 ? DequeWidgetContainer.field_B[param0] : DequeWidgetContainer.field_B[4096 - param0];
    }

    final static boolean isSolidEntityType(int param0, byte param1) {
        int var2;
        int var3;
        var3 = HostileSpawn.field_I ? 1 : 0;
        var2 = param0;
        if (var2 != 1) {
          if (var2 == 3) {
            return true;
          }
          if (4 != var2) {
            if (var2 == 8) {
              return true;
            }
            if (18 == var2) {
              return true;
            }
            if (var2 == 19) {
              return true;
            }
            if (26 == var2) {
              return true;
            }
            if (var2 == 28) {
              return true;
            }
            if (var2 == 24) {
              return true;
            }
            if (27 == var2) {
              return true;
            }
            if (var2 == 23) {
              return true;
            }
            if (var2 == 25) {
              return true;
            }
            if (var2 == 225) {
              return true;
            }
            if (231 == var2) {
              return true;
            }
            if (param1 != -64) {
              field_a = (int[]) null;
            }
            return false;
          }
        }
        return true;
    }

    final static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -30074) {
          field_b = (RgbSprite) null;
        }
    }

    final static void drawShadedPromptFrame(int param0, int param1, int param2, int param3, int param4, int param5) {
        SoftwareRasterizer.fillRectangleAlpha(param5, param3, param1, param4, 0, 128 * param2 / 256);
        int var6 = -60 % ((-23 - param0) / 45);
        ViewportSizingController.drawTranslucentCornerBrackets(param3, -1 + (param5 + param1), param5, param2, param4 + (param3 - 1), (byte) 101);
    }

    public static void clearStaticReferences(int param0) {
        if (param0 <= 116) {
          field_b = (RgbSprite) null;
        }
        field_b = null;
        field_g = null;
        field_a = null;
        field_c = null;
        field_d = null;
    }

    final static DefaultTextWidgetRenderer getDefaultTextWidgetRenderer(int param0) {
        if (param0 < 71) {
          EntityTypeAndRenderSupport.getDefaultTextWidgetRenderer(123);
        }
        if (null == TileLightingAndMenuResources.field_a) {
          TileLightingAndMenuResources.field_a = new DefaultTextWidgetRenderer(AlphaWidgetContainer.field_G, 20, 0, 0, 0, 11579568, -1, 0, 0, AlphaWidgetContainer.field_G.field_y, -1, 2147483647, true);
        }
        return TileLightingAndMenuResources.field_a;
    }

    static {
        int var0 = 0;
        field_c = new int[255];
        for (var0 = 0; var0 < 255; var0++) {
          field_c[var0] = var0 * 65793;
        }
    }
}
