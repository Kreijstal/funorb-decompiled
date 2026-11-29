/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkerSlider extends InteractiveWidget {
    static boolean field_L;
    private GrowableIntArray field_K;
    static LoginProtocolState field_O;
    int field_M;
    static int field_N;
    int field_P;
    private int field_R;
    static boolean field_Q;

    final static void drawSpriteWithHorizontalAlphaGradient(int param0, int param1, RgbSprite param2, int param3, int param4, int param5) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        var20 = fleas.field_A ? 1 : 0;
        try {
          var6_int = (param5 - param0 << 8) / param2.field_x;
          var7 = var6_int * param2.field_q + (param0 << 8);
          param3 = param3 + param2.field_q;
          param1 = param1 + param2.field_v;
          var8 = param3 + SoftwareRasterizer.field_d * param1;
          var9 = 0;
          var10 = param2.field_t;
          if (param4 != 2147483647) {
            MarkerSlider.discardDeclaredStaticReferences(-47);
          }
          var11 = param2.field_w;
          var12 = -var11 + SoftwareRasterizer.field_d;
          var13 = 0;
          if (SoftwareRasterizer.field_b > param1) {
            var14 = -param1 + SoftwareRasterizer.field_b;
            param1 = SoftwareRasterizer.field_b;
            var8 = var8 + SoftwareRasterizer.field_d * var14;
            var9 = var9 + var14 * var11;
            var10 = var10 - var14;
          }
          if (var10 + param1 > SoftwareRasterizer.field_i) {
            var10 = var10 - (var10 + (param1 - SoftwareRasterizer.field_i));
          }
          if (SoftwareRasterizer.field_l > param3) {
            var14Lifetime1 = SoftwareRasterizer.field_l - param3;
            var8 = var8 + var14Lifetime1;
            var9 = var9 + var14Lifetime1;
            var13 = var13 + var14Lifetime1;
            param3 = SoftwareRasterizer.field_l;
            var11 = var11 - var14Lifetime1;
            var12 = var12 + var14Lifetime1;
            var7 = var7 + var6_int * var14Lifetime1;
          }
          if (var11 + param3 > SoftwareRasterizer.field_h) {
            var14Lifetime2 = var11 + (param3 - SoftwareRasterizer.field_h);
            var11 = var11 - var14Lifetime2;
            var13 = var13 + var14Lifetime2;
            var12 = var12 + var14Lifetime2;
          }
          if (var11 > 0 &&
            var10 > 0) {
            for (param1 = -var10; param1 < 0; param1++) {
              var14Lifetime3 = var7;
              for (param3 = -var11; param3 < 0; param3++) {
                var15 = var14Lifetime3 >> 8;
                var16 = 256 - var15;
                var14Lifetime3 = var14Lifetime3 + var6_int;
                if (var15 >= 0) {
                  incrementValue$0 = var9;
                  var9++;
                  var17 = param2.field_B[incrementValue$0];
                  if (0 != var17) {
                    if (255 < var15) {
                      SoftwareRasterizer.field_a[var8] = var17;
                    } else {
                      var18 = SoftwareRasterizer.field_a[var8];
                      var19 = (16711935 & var17) * var15 + (var18 & 16711935) * var16 >> 8 & 16711935;
                      SoftwareRasterizer.field_a[var8] = (KeyboardSnapshotSupport.bitwiseAnd(16711908, KeyboardSnapshotSupport.bitwiseAnd(var17, 65280) * var15 + KeyboardSnapshotSupport.bitwiseAnd(65280, var18) * var16) >> 8) + var19;
                    }
                  }
                  var8++;
                } else {
                  var8++;
                  var9++;
                }
              }
              var8 = var8 + var12;
              var9 = var9 + var13;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_32_0 = var6;
          stackIn_32_1 = new StringBuilder().append("d.DA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static TriangleMesh readPackedTriangleMesh(int param0, BitPacketBuffer param1) {
        int var7 = 0;
        TriangleMesh stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        TriangleMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        int var6Lifetime1;
        var8 = fleas.field_A ? 1 : 0;
        try {
          var2_int = param1.readBits(8, (byte) -87);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          var3 = ClientNoticeContent.readBitFlag((byte) 98, param1) ? 1 : 0;
          var4 = ClientNoticeContent.readBitFlag((byte) 98, param1) ? 1 : 0;
          var5 = new TriangleMesh();
          var5.field_w = (short)param1.readBits(16, (byte) -87);
          var5.field_n = FleaPositionState.readPackedShortArray((byte) 125, var5.field_n, 16, param1);
          var5.field_f = FleaPositionState.readPackedShortArray((byte) 125, var5.field_f, 16, param1);
          var5.field_P = FleaPositionState.readPackedShortArray((byte) 125, var5.field_P, 16, param1);
          var5.field_j = (short)param1.readBits(16, (byte) -87);
          var5.field_Q = FleaPositionState.readPackedShortArray((byte) 125, var5.field_Q, 16, param1);
          var5.field_M = FleaPositionState.readPackedShortArray((byte) 125, var5.field_M, 16, param1);
          var5.field_N = FleaPositionState.readPackedShortArray((byte) 125, var5.field_N, 16, param1);
          if (var3 != 0) {
            var5.field_p = (short)param1.readBits(16, (byte) -87);
            var5.field_r = FleaPositionState.readPackedShortArray((byte) 125, var5.field_r, 16, param1);
            var5.field_K = FleaPositionState.readPackedShortArray((byte) 125, var5.field_K, 16, param1);
            var5.field_x = FleaPositionState.readPackedShortArray((byte) 125, var5.field_x, 16, param1);
            var5.field_D = FleaPositionState.readPackedShortArray((byte) 125, var5.field_D, 16, param1);
            var5.field_F = FleaPositionState.readPackedShortArray((byte) 125, var5.field_F, 16, param1);
            var5.field_u = FleaPositionState.readPackedShortArray((byte) 125, var5.field_u, 16, param1);
          }
          if (var4 != 0) {
            param1.readBits(16, (byte) -87);
            var5.field_E = FleaPositionState.readPackedShortArray((byte) 125, var5.field_E, 16, param1);
            var5.field_i = FleaPositionState.readPackedShortArray((byte) 125, var5.field_i, 16, param1);
            var5.field_t = FleaPositionState.readPackedShortArray((byte) 125, var5.field_t, 16, param1);
            var5.field_q = FleaPositionState.readPackedShortArray((byte) 125, var5.field_q, 16, param1);
            var5.field_l = FleaPositionState.readPackedShortArray((byte) 125, var5.field_l, 16, param1);
          }
          if (ClientNoticeContent.readBitFlag((byte) 98, param1)) {
            var5.field_s = FleaPositionState.readPackedShortArray((byte) 125, var5.field_s, 16, param1);
          }
          if (ClientNoticeContent.readBitFlag((byte) 98, param1)) {
            var5.field_J = SecondaryNodeQueue.readPackedByteArray(param1, 8, var5.field_J, 16);
            var6 = 0;
            for (var7 = 0; var5.field_J.length > var7; var7++) {
              if ((var5.field_J[var7] & 255) > var6) {
                var6 = var5.field_J[var7] & 255;
              }
            }
            if (var6 != 0) {
              var5.field_h = (byte)(1 + var6);
            } else {
              var5.field_J = null;
            }
          }
          var6Lifetime1 = 37 / ((87 - param0) / 37);
          stackIn_21_0 = var5;
          return stackIn_21_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("d.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final int getMarkerValue(int param0, int param1) {
        if (0 > param0 ||
          this.field_K.size(0) <= param0) {
          return -1;
        }
        int var3 = 76 % ((param1 - 14) / 59);
        return this.field_K.get(param0, false);
    }

    final boolean pointerPressed(int param0, boolean param1, int param2, UiComponent param3, int param4, int param5, int param6) {
        int var12 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = fleas.field_A ? 1 : 0;
        try {
          if (!super.pointerPressed(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          var8_int = param4 - (param6 + this.field_M);
          var9 = this.field_u - 2 * this.field_M;
          if (var8_int > var9) {
            var8_int = var9;
          }
          if (var8_int < 0) {
            var8_int = 0;
          }
          var8_int = this.field_R * var8_int / var9;
          if (param5 != 1) {
            if (param5 == 2) {
              var10 = 2147483647;
              var11 = -1;
              for (var12 = 0; var12 < this.field_K.size(0); var12++) {
                var13 = -var8_int + this.field_K.get(var12, false);
                var13 = var13 * var13;
                if (var10 > var13) {
                  var11 = var12;
                  var10 = var13;
                }
              }
              if (0 <= var11) {
                this.field_K.removeAt(1, var11);
              }
            }
          } else {
            this.field_K.append((byte) 47, var8_int);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_25_0 = var8;
          stackIn_25_1 = new StringBuilder().append("d.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        field_O = null;
        if (param0 != -1) {
          field_O = (LoginProtocolState) null;
        }
    }

    private MarkerSlider() throws Throwable {
        throw new Error();
    }

    final int getMarkerCount(int param0) {
        if (param0 <= 24) {
          this.getMarkerCount(-5);
        }
        return this.field_K.size(0);
    }

    final static void configureClientNoticeTheme(int param0, int param1, NineSliceFrame param2, NineSliceFrame param3, int param4, int param5, int param6, BitmapFont param7, BitmapFont param8, NineSliceFrame param9, int param10, int param11, int param12, int param13, int param14, int param15, int param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          TutorialAndNoticeDrawing.configureOverlayFontsAndLayout(-5237, param15, param7, param8);
          RankingRequest.setTextLayoutMetrics(0, param17, param0, param14, param16);
          GuestPlayConfirmationForm.setNoticeCenter(param6, param4, (byte) 83);
          AsyncUrlDownload.configureNoticeChoiceFrames(param11, param2, param5, 443, param3, param19);
          if (param20 != 255) {
            field_Q = false;
          }
          EmailFormatValidator.configureNoticeFrameStyle(param10, param1, param9, false);
          PasswordTextPainter.setNoticePaletteColors(param12, 1, param18, param13);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("d.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param8 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param9 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    final int getScaleMaximum(byte param0) {
        if (param0 != 9) {
          this.field_K = (GrowableIntArray) null;
        }
        return this.field_R;
    }

    static {
        field_L = false;
        field_O = new LoginProtocolState();
    }
}
