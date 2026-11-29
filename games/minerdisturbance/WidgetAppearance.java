/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetAppearance {
    static int[][] field_g;
    private int field_b;
    static Sprite[] field_a;
    private int field_h;
    static int field_f;
    private boolean field_l;
    private int field_k;
    private int field_c;
    Sprite field_e;
    static MineMenuPage[] field_i;
    private int field_j;
    Sprite[] field_d;

    final static void resendHighscoreSubmissionsAndQueries(byte param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        HighscoreSubmission var5 = null;
        HighscoreRequest var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = MinerDisturbance.field_ab;
        try {
          var5 = (HighscoreSubmission) (ArchiveLoadRequirement.field_k.beginForward(102));
          while (var5 != null) {
            CanvasSupport.writeHighscoreSubmissionPacket(-20680, param1, var5);
            var5 = (HighscoreSubmission) (ArchiveLoadRequirement.field_k.nextForward((byte) 56));
          }
          var3 = -120 % ((14 - param0) / 44);
          var6 = (HighscoreRequest) (LoginMethodPreference.field_g.beginForward(77));
          while (var6 != null) {
            HighscoreRequest.writeHighscoreRequestPacket((byte) 126, param1, var6);
            var6 = (HighscoreRequest) (LoginMethodPreference.field_g.nextForward((byte) 56));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "nb.B(" + param0 + ',' + param1 + ')');
        }
    }

    final WidgetAppearance setTextShadowColor(int param0, boolean param1) {
        this.field_j = param0;
        if (!param1) {
          return (WidgetAppearance) null;
        }
        return this;
    }

    final void drawWidgetAppearance(int param0, UiWidget param1, StatefulWidgetRenderer param2, int param3, int param4) {
        BitmapFont stackIn_19_0 = null;
        String stackIn_19_1 = null;
        int stackIn_19_2 = 0;
        int stackIn_20_3 = 0;
        int stackIn_22_2;
        int stackIn_22_3;
        int stackIn_22_4;
        int stackIn_23_5 = 0;
        int stackIn_25_3;
        int stackIn_25_4;
        int stackIn_25_5;
        int stackIn_25_6;
        int stackIn_25_7;
        int stackIn_26_8;
        RuntimeException stackIn_30_0 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7_int = 0;
        String var7 = null;
        int var6_intLifetime1;
        try {
          ArchiveIndex.drawNineSliceFrame(param1.field_t + param3, param1.field_q, param0 + param1.field_u, param1.field_v, (byte) 55, this.field_d);
          if (null != this.field_e) {
            var6_int = param1.field_u + (param0 + this.field_c);
            var7_int = this.field_k + (param1.field_t + param3);
            if (param2.field_j == 1) {
              var6_int = var6_int + (param1.field_v - this.field_e.field_x) / 2;
            }
            if (param2.field_d == 1) {
              var7_int = var7_int + (-this.field_e.field_A + param1.field_q) / 2;
            }
            if (2 == param2.field_j) {
              var6_int = var6_int + (-this.field_e.field_x + param1.field_v);
            }
            if (2 == param2.field_d) {
              var7_int = var7_int + (-this.field_e.field_A + param1.field_q);
            }
            this.field_e.draw(var6_int, var7_int);
          }
          var6_intLifetime1 = -22 / ((param4 + 35) / 61);
          var7 = param2.resolveDisplayText(param1, (byte) -115);
          if (var7 != null &&
            param2.field_k != null &&
            this.field_h >= 0) {
            stackIn_19_0 = param2.field_k;
            stackIn_19_1 = var7;
            stackIn_19_2 = param1.field_u + param0 + param2.field_n;
            if (-2147483648 != this.field_c) {
              stackIn_20_3 = this.field_c;
            } else {
              stackIn_20_3 = 0;
            }
            stackIn_22_2 = stackIn_19_2 + stackIn_20_3;
            stackIn_22_3 = param1.field_t + param3;
            stackIn_22_4 = param2.field_c;
            if (-2147483648 == this.field_k) {
              stackIn_23_5 = 0;
            } else {
              stackIn_23_5 = this.field_k;
            }
            stackIn_25_3 = stackIn_22_3 + (stackIn_22_4 + stackIn_23_5);
            stackIn_25_4 = -param2.field_i + (param1.field_v - param2.field_n);
            stackIn_25_5 = param1.field_q - param2.field_c - param2.field_l;
            stackIn_25_6 = this.field_h;
            stackIn_25_7 = this.field_j;
            if (this.field_b == -2147483648) {
              stackIn_26_8 = 256;
            } else {
              stackIn_26_8 = this.field_b;
            }
            ((BitmapFont) (Object) stackIn_19_0).drawParagraphAlpha(stackIn_19_1, stackIn_22_2, stackIn_25_3, stackIn_25_4, stackIn_25_5, stackIn_25_6, stackIn_25_7, stackIn_26_8, param2.field_j, param2.field_d, param2.field_e);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_30_0 = var6;
          stackIn_30_1 = new StringBuilder().append("nb.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final WidgetAppearance setDrawBeforeMerge(int param0, boolean param1) {
        if (param0 == -13903) {
          this.field_l = param1 ? true : false;
          return this;
        }
        this.setContentOffsetY(-40, (byte) 105);
        this.field_l = param1 ? true : false;
        return this;
    }

    final WidgetAppearance setFrameSprites(Sprite[] param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_d = param0;
          if (param1 != 7392) {
            this.setTextShadowColor(64, false);
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("nb.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void copyAppearanceTo(WidgetAppearance param0, byte param1) {
        try {
          param0.field_c = this.field_c;
          param0.field_h = this.field_h;
          param0.field_k = this.field_k;
          param0.field_l = this.field_l;
          int var3_int = -79 % ((-91 - param1) / 32);
          param0.field_b = this.field_b;
          param0.field_d = this.field_d;
          param0.field_e = this.field_e;
          param0.field_j = this.field_j;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "nb.L(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final WidgetAppearance setContentOffsetY(int param0, byte param1) {
        if (param1 >= -32) {
          return (WidgetAppearance) null;
        }
        this.field_k = param0;
        return this;
    }

    final WidgetAppearance setContentOffsetX(int param0, byte param1) {
        if (param1 != -93) {
          return (WidgetAppearance) null;
        }
        this.field_c = param0;
        return this;
    }

    final void resetAppearance(int param0) {
        this.field_j = param0;
        this.field_b = 256;
        this.field_k = 0;
        this.field_c = 0;
        this.field_e = null;
        this.field_h = 0;
        this.field_d = null;
    }

    final void applyAppearanceOverrides(int param0, UiWidget param1, StatefulWidgetRenderer param2, WidgetAppearance param3, int param4, int param5) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        try {
          if (this.field_l) {
            param3.drawWidgetAppearance(param5, param1, param2, param4, param0 - 14206);
            param3.resetAppearance(param0 ^ -14098);
          }
          if (param0 != 14097) {
            this.field_d = (Sprite[]) null;
          }
          if (this.field_k != -2147483648) {
            param3.field_k = this.field_k;
          }
          if (-1 <= this.field_h) {
            param3.field_h = this.field_h;
          }
          if (null != this.field_d) {
            param3.field_d = this.field_d;
          }
          if (null != this.field_e) {
            param3.field_e = this.field_e;
          }
          if (this.field_b != -2147483648) {
            param3.field_b = this.field_b;
          }
          if (this.field_j >= -1) {
            param3.field_j = this.field_j;
          }
          if (this.field_c == -2147483648) {
            return;
          }
          param3.field_c = this.field_c;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_26_0 = var7;
          stackIn_26_1 = new StringBuilder().append("nb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param3 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearMenuLayoutReferences(int param0) {
        field_g = (int[][]) null;
        field_i = null;
        if (param0 != 19) {
          WidgetAppearance.resendHighscoreSubmissionsAndQueries((byte) -93, 97);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final WidgetAppearance setTextColor(int param0, int param1) {
        this.field_h = param1;
        if (param0 <= 63) {
          WidgetAppearance.resendHighscoreSubmissionsAndQueries((byte) 61, -107);
          return this;
        }
        return this;
    }

    WidgetAppearance() {
        this.field_l = false;
        this.field_b = -2147483648;
        this.field_e = null;
        this.field_h = -2;
        this.field_k = -2147483648;
        this.field_c = -2147483648;
        this.field_j = -2;
        this.field_d = null;
    }

    static {
        field_g = new int[][]{new int[]{6, 7, 0, 2, 3, 9, 11, 1, 5, 8, 14, 4, 10, 12, 13}, new int[]{6, 7, 16, 0, 2, 3, 11, 5, 1, 19, 18, 17, 4, 9, 8, 14, 20, 15, 12, 13}};
        field_f = 0;
    }
}
