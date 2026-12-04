/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ResizableModalDialog extends ModalDialog {
    private int field_L;
    static String field_K;
    private int field_S;
    static String field_U;
    static String field_Q;
    static int field_O;
    static String field_P;
    private int field_T;
    private int field_R;
    private int field_M;
    static boolean field_V;
    private int field_N;

    boolean advanceDialogAnimation(int param0) {
        int var2 = 0;
        int var3 = 0;
        int fieldTemp$0 = 0;
        int var4 = 0;
        int var5 = 0;
        if (0 >= this.field_L) {
        } else {
          var2 = this.field_S;
          var3 = this.field_T;
          fieldTemp$0 = this.field_R + 1;
          this.field_R = this.field_R + 1;
          if (fieldTemp$0 >= this.field_L) {
            this.field_L = 0;
            this.resizeCompleted((byte) -24);
          } else {
            var4 = this.field_R * (this.field_L * 2 - this.field_R);
            var5 = this.field_L * this.field_L;
            var3 = (-this.field_N + this.field_T) * var4 / var5 + this.field_N;
            var2 = (this.field_S - this.field_M) * var4 / var5 + this.field_M;
          }
          this.setCenteredSize(-1535749535, var2, var3);
        }
        if (param0 != 17) {
          field_P = (String) null;
        }
        return super.advanceDialogAnimation(17);
    }

    void resizeCompleted(byte param0) {
        if (param0 > -19) {
          this.field_S = 15;
        }
    }

    final static SamplePlaybackEntry addSampleToSoundMixer(SamplePlaybackStream param0, int param1) {
        SamplePlaybackEntry var2 = null;
        RuntimeException var2_ref = null;
        SamplePlaybackEntry stackIn_2_0 = null;
        SamplePlaybackEntry stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -59) {
            stackIn_2_0 = (SamplePlaybackEntry) null;
            return stackIn_2_0;
          }
          var2 = new SamplePlaybackEntry(param0, param0);
          ChatPanelSetup.field_b.addFirst(var2, false);
          MouseWheelInput.field_g.addChildStream(param0);
          stackIn_4_0 = var2;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_7_0 = var2_ref;
          stackIn_7_1 = new StringBuilder().append("sp.IA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    void finishResize(byte param0) {
        if (this.field_L <= 0) {
          return;
        }
        this.setCenteredSize(param0 ^ 1535749512, this.field_S, this.field_T);
        if (param0 != -23) {
          return;
        }
        this.field_L = 0;
        this.resizeCompleted((byte) -56);
    }

    void drawDialogBackground(byte param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var9Lifetime2;
        int var12Lifetime1;
        int var13Lifetime1;
        var16 = Vertigo2.field_L ? 1 : 0;
        SoftwareRasterizer.fillRectangleVerticalGradient(param1 + 6, param2 + 35, -12 + this.width, -40 + this.height, 2105376, 0);
        var5 = 211;
        var4 = 35;
        var6 = 194;
        var7 = 0;
        var8 = param2;
        while (var4 > var7) {
          if (SoftwareRasterizer.field_f <= var8 &&
            SoftwareRasterizer.field_c > var8) {
            var9 = (var6 - var5) * var7 / var4 + var5;
            var10 = 0;
            var11 = this.width;
            if (var7 <= 20) {
              while (var10 <= 20) {
                var12 = (-var10 + 20) * (20 - var10) + (20 - var7) * (20 - var7);
                if (var12 <= 462) {
                  if (var12 < 420) {
                    break;
                  }
                  var13 = var9 * (-var12 + 462) / 42;
                  var13 = var13 | (var13 << 16 | var13 << 8);
                  SoftwareRasterizer.field_l[var10 + (SoftwareRasterizer.field_e * var8 + param1)] = var13;
                }
                var10++;
              }
            }
            if (var7 <= 20) {
              var12Lifetime1 = var11;
              var11 -= 21;
              var13Lifetime1 = 0;
              while (var13Lifetime1 <= 20) {
                var14 = (-var7 + 20) * (-var7 + 20) + var13Lifetime1 * var13Lifetime1;
                if (462 >= var14) {
                  if (var14 < 420) {
                    var12Lifetime1 = var11 + 1;
                  } else {
                    var15 = (-var14 + 462) * var9 / 42;
                    var15 = var15 | (var15 << 8 | var15 << 16);
                    SoftwareRasterizer.field_l[param1 + (SoftwareRasterizer.field_e * var8 + var11)] = var15;
                  }
                  var13Lifetime1++;
                  var11++;
                  continue;
                }
                break;
              }
              var11 = var12Lifetime1;
            }
            var9 = var9 | (var9 << 16 | var9 << 8);
            SoftwareRasterizer.drawHorizontalLine(param1 + var10, var8, var11 - var10, var9);
          }
          var8++;
          var7++;
        }
        var6Lifetime1 = 169;
        var4Lifetime1 = 22;
        var5Lifetime1 = 194;
        if (param0 >= -92) {
          this.resizeCompleted((byte) -71);
        }
        var7Lifetime1 = 0;
        var8Lifetime1 = 35 + param2;
        while (var4Lifetime1 > var7Lifetime1) {
          var9Lifetime1 = (-var5Lifetime1 + var6Lifetime1) * var7Lifetime1 / var4Lifetime1 + var5Lifetime1;
          var9Lifetime1 = var9Lifetime1 | (var9Lifetime1 << 8 | var9Lifetime1 << 16);
          SoftwareRasterizer.drawHorizontalLine(param1, var8Lifetime1, 6, var9Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(-6 + this.width + param1, var8Lifetime1, 6, var9Lifetime1);
          var7Lifetime1++;
          var8Lifetime1++;
        }
        ShapeDrawingTextureFilter.field_y.draw(-90 + (param1 + this.width), 10 + param2);
        FlipTextureFilter.drawHorizontalThreeSlice(1, this.width - 10, param1 + 5, LevelSimulation.field_a, param2 + 35);
        FlipTextureFilter.drawHorizontalThreeSlice(1, this.width, param1, RasterSpanAndClientResources.field_b, -22 + (this.height + param2));
        var4Lifetime2 = -79 + this.height;
        var5Lifetime2 = 169;
        var6Lifetime2 = 127;
        var7Lifetime2 = 0;
        var8Lifetime2 = param2 + 57;
        while (var7Lifetime2 < var4Lifetime2) {
          var9Lifetime2 = var5Lifetime2 + var7Lifetime2 * (-var5Lifetime2 + var6Lifetime2) / var4Lifetime2;
          var9Lifetime2 = var9Lifetime2 | (var9Lifetime2 << 8 | var9Lifetime2 << 16);
          SoftwareRasterizer.drawHorizontalLine(param1, var8Lifetime2, 6, var9Lifetime2);
          SoftwareRasterizer.drawHorizontalLine(-6 + (param1 + this.width), var8Lifetime2, 6, var9Lifetime2);
          var8Lifetime2++;
          var7Lifetime2++;
        }
    }

    ResizableModalDialog(ModalDialogHost param0, int param1, int param2) {
        super(param0, param1, param2);
        this.field_R = 0;
        this.field_L = 0;
    }

    boolean snapDialogAnimation(int param0) {
        if (param0 != -1) {
          return true;
        }
        this.finishResize((byte) -23);
        return super.snapDialogAnimation(-1);
    }

    public static void resetStaticState(int param0) {
        field_P = null;
        field_Q = null;
        if (param0 != -6) {
          field_O = 103;
        }
        field_U = null;
        field_K = null;
    }

    final static QuickChatCategoryDefinition findDefaultQuickChatCategory(byte param0) {
        int var1 = 0;
        int var2_int = 0;
        QuickChatCategoryDefinition var3 = null;
        QuickChatCategoryDefinition stackIn_5_0 = null;
        Throwable decompiledCaughtException = null;
        IllegalArgumentException var2 = null;
        var1 = -5 / ((param0 - 60) / 44);
        try {
          var2_int = 0;
          while (true) {
            var3 = QuickChatAndAccountResources.field_d.getQuickChatCategory(var2_int, true);
            if (var3.field_y) {
              stackIn_5_0 = var3;
              return stackIn_5_0;
            }
            var2_int++;
          }
        } catch (java.lang.IllegalArgumentException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (IllegalArgumentException) (Object) decompiledCaughtException;
          return null;
        }
    }

    final void resizeDialog(int param0, int param1, int param2, byte param3) {
        if (0 >= param0) {
          this.setCenteredSize(-1535749535, param1, param2);
          return;
        }
        this.field_R = 0;
        this.field_S = param1;
        this.field_T = param2;
        this.field_M = this.width;
        if (param3 <= 36) {
          this.field_N = 65;
        }
        this.field_N = this.height;
        this.field_L = param0;
    }

    static {
        field_K = "This game has started.";
        field_P = "Hide game chat";
        field_Q = "Log in / Create account";
    }
}
