/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShapeDrawingTextureFilter extends TextureOperator {
    private TextureDrawingPrimitive[] field_z;
    static IntrusiveDeque field_B;
    static Model field_A;
    static Sprite field_y;
    static String field_E;
    static LobbyTabLayout field_D;

    public ShapeDrawingTextureFilter() {
        super(0, true);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -89) {
          return;
        }
        field_y = null;
        field_E = null;
        field_A = null;
        field_D = null;
        field_B = null;
    }

    final int[][] getColorRow(int param0, int param1) {
        int var4 = 0;
        int var5 = 0;
        int[][] var29 = null;
        int[][][] var30 = null;
        int var8 = 0;
        int[] var32 = null;
        int[][] var31 = null;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = Vertigo2.field_L ? 1 : 0;
        int[][] var3 = this.field_v.getColorRow(param1, -2);
        if (param0 != -3780) {
          return (int[][]) null;
        }
        if (this.field_v.field_c) {
          var4 = StripedProgressWidget.field_M;
          var5 = QuickChatMenu.field_Vb;
          var29 = new int[var5][var4];
          var30 = this.field_v.getFullColorImage(0);
          this.renderTexturePrimitives(17989, var29);
          for (var8 = 0; var8 < QuickChatMenu.field_Vb; var8++) {
            var32 = var29[var8];
            var31 = var30[var8];
            var11 = var31[0];
            var12 = var31[1];
            var13 = var31[2];
            for (var14 = 0; StripedProgressWidget.field_M > var14; var14++) {
              var15 = var32[var14];
              var13[var14] = PlayerContextMenu.bitwiseAnd(var15, 255) << 4;
              var12[var14] = PlayerContextMenu.bitwiseAnd(4080, var15 >> 4);
              var11[var14] = PlayerContextMenu.bitwiseAnd(var15 >> 12, 4080);
            }
          }
        }
        return var3;
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        int var4_int = 0;
        boolean stackIn_19_1 = false;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param1 == 0) {
            this.field_z = new TextureDrawingPrimitive[param2.readUnsignedByte(param0 - 121)];
            for (var4_int = 0; var4_int < this.field_z.length; var4_int++) {
              var5 = param2.readUnsignedByte(-11);
              var6 = var5;
              if (var6 != 0) {
                if (var6 == 1) {
                  this.field_z[var4_int] = (TextureDrawingPrimitive) ((Object) FrameTimer.decodeBezierTexturePrimitive(param2, 46));
                } else {
                  if (var6 == 2) {
                    this.field_z[var4_int] = (TextureDrawingPrimitive) ((Object) DialWidgetStyle.decodeRectanglePrimitive(false, param2));
                  } else {
                    if (var6 == 3) {
                      this.field_z[var4_int] = (TextureDrawingPrimitive) ((Object) EllipsePrimitiveDecoder.decodeEllipsePrimitive((byte) 104, param2));
                    }
                  }
                }
              } else {
                this.field_z[var4_int] = (TextureDrawingPrimitive) ((Object) LobbyTabLayout.decodeLinePrimitive(param2, (byte) 92));
              }
            }
          } else {
            if (1 == param1) {
              stackIn_19_1 = (param2.readUnsignedByte(-11) == 1);
              this.field_o = stackIn_19_1;
            }
          }
          if (param0 != 110) {
            this.renderTexturePrimitives(12, (int[][]) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_25_0 = var4;
          stackIn_25_1 = new StringBuilder().append("qo.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        if (param1 <= 91) {
          this.getColorRow(-13, -62);
        }
        int[] var4 = this.field_x.getMonochromeRow(param0, (byte) 98);
        int[] var3 = var4;
        if (this.field_x.field_i) {
          this.renderTexturePrimitives(17989, this.field_x.getFullMonochromeImage(100));
        }
        return var4;
    }

    private final void renderTexturePrimitives(int param0, int[][] param1) {
        int var5 = 0;
        int var3_int = 0;
        int var4 = 0;
        TextureDrawingPrimitive var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var9 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != 17989) {
            field_A = (Model) null;
          }
          var3_int = StripedProgressWidget.field_M;
          var4 = QuickChatMenu.field_Vb;
          RetryAndFullscreenState.setSoftwareRasterTarget(0, param1);
          WavePatternTextureFilter.setTextureRasterBounds(CrossfadingMidiPcmStream.field_x, 0, TileTextureFilter.field_z, 0, (byte) -16);
          if (this.field_z != null) {
            for (var5 = 0; this.field_z.length > var5; var5++) {
              var6 = this.field_z[var5];
              var7 = var6.field_g;
              var8 = var6.field_a;
              if (var7 < 0) {
                if (var8 >= 0) {
                  var6.drawScaledOutline(var4, var3_int, 45);
                }
              } else {
                if (var8 < 0) {
                  var6.drawScaledFill(var4, (byte) -117, var3_int);
                } else {
                  var6.drawScaledFillAndOutline(var3_int, (byte) 124, var4);
                }
              }
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("qo.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    static {
        field_E = "You cannot chat to <%0> because <%0> is offline in your friend list.";
        field_B = new IntrusiveDeque();
    }
}
