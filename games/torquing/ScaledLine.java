/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScaledLine extends ScaledVectorShape {
    private int field_l;
    private int field_i;
    static long field_k;
    private int field_g;
    private int field_j;
    static String field_h;

    final void drawFillAndOutline(int param0, int param1, int param2) {
        if (param2 < -101) {
          return;
        }
        ScaledLine.createSolidNineSlice(-126, 108, 95, (byte) 69);
    }

    final static Sprite[] createSolidNineSlice(int param0, int param1, int param2, byte param3) {
        if (param3 != -124) {
          return (Sprite[]) null;
        }
        return SpriteState.buildSolidNineSliceSprites(param2, param0, 1, param1, (byte) 106);
    }

    final void drawFill(byte param0, int param1, int param2) {
        if (param0 > 7) {
          return;
        }
        this.field_i = 102;
    }

    ScaledLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        super(-1, param4, param5);
        this.field_l = param3;
        this.field_j = param2;
        this.field_i = param0;
        this.field_g = param1;
    }

    final static boolean advancePendingKeyCursor(int param0) {
        int fieldTemp$2 = 0;
        int var2 = 0;
        boolean stackIn_22_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Torquing.field_u;
        try {
          if (FullscreenStatusDialog.field_P.length == ConstantColorTextureOperation.field_z) {
            ConstantColorTextureOperation.field_z = -1;
          }
          if (param0 != -85) {
            field_h = (String) null;
          }
          while (true) {
            fieldTemp$2 = ConstantColorTextureOperation.field_z + 1;
            ConstantColorTextureOperation.field_z = ConstantColorTextureOperation.field_z + 1;
            if (fieldTemp$2 < FullscreenStatusDialog.field_P.length) {
              if (!FullscreenStatusDialog.field_P[ConstantColorTextureOperation.field_z]) {
                RasterStateSupport.field_b[ConstantColorTextureOperation.field_z] = ArchiveClientState.field_b;
                continue;
              }
              if (ConstantColorTextureOperation.field_z != 13 &&
                ConstantColorTextureOperation.field_z != 84 &&
                83 != ConstantColorTextureOperation.field_z &&
                ConstantColorTextureOperation.field_z != 81 &&
                ConstantColorTextureOperation.field_z != 80) {
                if (RasterStateSupport.field_b[ConstantColorTextureOperation.field_z] == TextureMetadata.field_i) {
                  continue;
                }
                RasterStateSupport.field_b[ConstantColorTextureOperation.field_z] = SliderScaleRenderer.field_e;
              } else {
                if (RasterStateSupport.field_b[ConstantColorTextureOperation.field_z] != ArchiveClientState.field_b) {
                  continue;
                }
                RasterStateSupport.field_b[ConstantColorTextureOperation.field_z] = SliderScaleRenderer.field_e;
              }
            }
            break;
          }
          stackIn_22_0 = !(ConstantColorTextureOperation.field_z >= FullscreenStatusDialog.field_P.length);
          return stackIn_22_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "ak.B(" + param0 + ')');
        }
    }

    final void drawOutline(int param0, int param1, byte param2) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var4 = this.field_i * param1 >> 12;
        if (param2 == 106) {
          var5 = param1 * this.field_j >> 12;
          var6 = this.field_g * param0 >> 12;
          var7 = this.field_l * param0 >> 12;
          MatchingFieldValidator.drawClippedShapeLine(var4, this.field_c, var6, var5, var7, false);
          return;
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1507) {
          ScaledLine.createSolidNineSlice(-101, -57, 63, (byte) -67);
          field_h = null;
          return;
        }
        field_h = null;
    }

    static {
        field_h = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
    }
}
