/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DefaultTextWidgetRenderer implements WidgetListener, TextWidgetRenderer {
    int field_d;
    private boolean field_q;
    int field_n;
    static java.applet.Applet field_o;
    private int field_g;
    int field_m;
    int field_a;
    static int[] field_b;
    static RasterTextOverlay field_s;
    static UiPanel field_f;
    int field_e;
    int field_p;
    static String field_r;
    static UiPanel field_h;
    int field_i;
    int field_j;
    int field_c;
    int field_k;
    BitmapFont field_l;

    final static void drawKeyboardHelpOverlay(int param0) {
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        Object var6 = null;
        int var7_int = 0;
        String var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!AlphaWidgetContainer.field_H) {
            return;
          }
          SoftwareRasterizer.fillRectangleAlpha(40, 40, 560, 400, 1, 164);
          SoftwareRasterizer.drawRectangleOutline(40, 40, 560, 400, 16777215);
          var1_int = 16;
          var2 = 60;
          var3 = 60;
          if (param0 <= 14) {
            field_o = (java.applet.Applet) null;
          }
          ArchiveNetworkClient.field_c.drawString("Press 'H' to close this screen", var3, var2, 16777215, -1);
          var2 = var2 + var1_int;
          var4 = var2;
          for (var5 = 0; MusicPatch.field_A.length > var5; var5++) {
            var7_int = MusicPatch.field_x[var5];
            if (var7_int == 2) {
              var6 = MusicPatch.field_A[var5] + "+ALT";
            } else {
              if (var7_int != 1) {
                if (var7_int == 3) {
                  var6 = MusicPatch.field_A[var5] + "+CTRL+ALT";
                } else {
                  if (var7_int != 0) {
                    var6 = null;
                  } else {
                    var6 = MusicPatch.field_A[var5];
                  }
                }
              } else {
                var6 = MusicPatch.field_A[var5] + "+CTRL";
              }
            }
            boolean decompiledFrameRemainder0 = true;
            var9 = var5 / 12;
            var10 = var5 - var9 * 12;
            var11 = 0;
            if (-7 + var10 >= 0) {
              var12 = -7 + (var10 + 5 * var9);
              decompiledFrameRemainder0 = !(var12 < 0);
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameRemainder0 = !(IsaacCipher.field_h.length <= var12))) {
                var7 = IsaacCipher.field_h[var12];
                var8 = 14517504;
              }
            } else {
              var12 = 7 * var9 + var10;
              decompiledFrameRemainder0 = !(IntrusiveNodeHashTable.field_a.length <= var12);
              if (decompiledFrameRemainder0) {
                var7 = IntrusiveNodeHashTable.field_a[var12];
                var8 = 39168;
                if ((1 << var12 & AnimationSkeleton.field_s) != 0) {
                  var11 = 1;
                }
              }
            }
            if (decompiledFrameRemainder0) {
              if (var11 != 0) {
                SoftwareRasterizer.fillRectangleAlpha(-10 + var3, var2 - 10, 50, 20 + var1_int, var8, 120);
              } else {
                SoftwareRasterizer.fillRectangle(var3 - 10, -10 + var2, 50, 20 + var1_int, var8);
              }
              ArchiveNetworkClient.field_c.drawParagraph((String) (var6), var3 - 10, -10 + var2, 50, 20 + var1_int, 16777215, 5592405, 1, 1, 0);
              ArchiveNetworkClient.field_c.drawParagraph(var7, -10 + (var3 + 60), var2 - 10, 140, var1_int + 20, 16777215, -1, 0, 1, 0);
              var2 = var2 + (24 + var1_int);
              if (var2 > 420) {
                var2 = var4;
                var3 += 220;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "va.H(" + param0 + ')');
        }
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_16_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != 19207) {
            stackIn_3_0 = -94;
            return stackIn_3_0;
          }
          var3_int = 1;
          while (1 < param1) {
            if ((1 & param1) != 0) {
              var3_int = var3_int * param2;
            }
            param1 = param1 >> 1;
            param2 = param2 * param2;
          }
          if (1 == param1) {
            stackIn_14_0 = var3_int * param2;
            return stackIn_14_0;
          }
          stackIn_16_0 = var3_int;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "va.O(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void setTargetFrameRate(int param0, byte param1) {
        if (param1 < 118) {
          DefaultTextWidgetRenderer.clearStaticReferences(0);
          RichTextLayout.field_w = 1000000000L / (long)param0;
          return;
        }
        RichTextLayout.field_w = 1000000000L / (long)param0;
    }

    final static boolean canAttemptLogin(byte param0) {
        if (param0 != -81) {
          field_s = (RasterTextOverlay) null;
          if (PendingConnectionRequest.field_w < 10) {
            return false;
          }
          if (!LobbyRosterAndAchievementLabels.field_c) {
            return !AccountCreationResultPanel.isGameConnectionInActiveState(95) ? true : false;
          }
          return false;
        }
        if (PendingConnectionRequest.field_w < 10) {
          return false;
        }
        if (!LobbyRosterAndAchievementLabels.field_c) {
          return !AccountCreationResultPanel.isGameConnectionInActiveState(95) ? true : false;
        }
        return false;
    }

    public final int getPreferredHeight(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param0, param1 + 102);
          if (param1 != -1) {
            this.field_k = -38;
          }
          stackIn_3_0 = param0.field_r.getLayoutHeight((byte) 116) + this.field_k + this.field_c;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("va.K(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int getTextOriginY(UiWidget param0, int param1, int param2) {
        RuntimeException var4 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 1) {
            stackIn_4_0 = this.getUnalignedTextOriginY(param2, (byte) 110, 0, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = 57;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("va.DA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final int getUnalignedTextOriginX(int param0, byte param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -94) {
            stackIn_4_0 = param3 + (param2.field_u + (param2.x + param0 + this.field_i));
            return stackIn_4_0;
          }
          stackIn_2_0 = 123;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("va.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(')').toString());
        }
    }

    public void paintWidget(boolean param0, int param1, boolean param2, UiWidget param3, int param4) {
        if (!param2) {
          this.field_k = 26;
        }
        if (this.field_l == null) {
          return;
        }
        try {
          this.drawTextWithDefaultStyle(0, param1, param4, param3);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "va.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public final int getTextOriginX(UiWidget param0, int param1, int param2) {
        RuntimeException var4 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == -14323) {
            stackIn_4_0 = this.getUnalignedTextOriginX(param1, (byte) -94, param0, 0);
            return stackIn_4_0;
          }
          stackIn_2_0 = -38;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("va.G(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public final int getPreferredWidth(UiWidget param0, byte param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param0, 46);
          if (param1 <= 98) {
            this.field_m = -99;
          }
          stackIn_3_0 = param0.field_r.getMaxLineRightX(8783) + this.field_i + this.field_j;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("va.F(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int getTextAreaHeight(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_f = (UiPanel) null;
          }
          stackIn_3_0 = -this.field_c - this.field_k + param0.height;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("va.AA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int getUnalignedTextOriginY(int param0, byte param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 110) {
            this.getFontLineHeight((byte) -120);
          }
          stackIn_3_0 = param0 - (-param3.y + (-this.field_k - param3.field_y) - param2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("va.T(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final void drawText(int param0, int param1, int param2, int param3, int param4, UiWidget param5, int param6, int param7) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var12Lifetime1;
        var13 = Vertigo2.field_L ? 1 : 0;
        try {
          boolean decompiledFrameRemainder0 = true;
          HslAdjustmentTextureFilter.setClientRasterClip(param0 + param5.y, param5.width + (param5.x + param3), param5.x + param3, -30486, param5.height + param5.y + param0);
          var9_int = this.getTextAreaWidth(-1, param5);
          var10 = this.getTextAreaHeight(param5, 0);
          if (!this.field_q) {
            var12 = this.field_d;
            if (var12 == 0) {
              var11 = this.field_l.field_z;
            } else {
              if (2 != var12) {
                if (var12 != 3 &&
                  var12 == 1) {
                }
                var11 = (-this.field_l.field_z + var10 - this.field_l.field_M >> 1) + this.field_l.field_z;
              } else {
                var11 = var10 - this.field_l.field_M;
              }
            }
            var12Lifetime1 = this.field_m;
            if (var12Lifetime1 != 0 &&
              var12Lifetime1 != 3) {
              if (1 == var12Lifetime1) {
                this.field_l.drawCentred(this.resolveDisplayText((byte) -90, param5), this.getUnalignedTextOriginX(param3, (byte) -94, param5, param7) + (var9_int >> 1), this.getUnalignedTextOriginY(param0, (byte) 110, param2, param5) + var11, param6, param1);
              } else {
                if ((2 == var12Lifetime1)) {
                  this.field_l.drawRightAligned(this.resolveDisplayText((byte) -90, param5), this.getUnalignedTextOriginX(param3, (byte) -94, param5, param7) + var9_int, this.getUnalignedTextOriginY(param0, (byte) 110, param2, param5) + var11, param6, param1);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_l.drawString(this.resolveDisplayText((byte) -90, param5), this.getUnalignedTextOriginX(param3, (byte) -94, param5, param7), this.getUnalignedTextOriginY(param0, (byte) 110, param2, param5) + var11, param6, param1);
            }
          } else {
            this.field_l.drawParagraph(this.resolveDisplayText((byte) -90, param5), this.getUnalignedTextOriginX(param3, (byte) -94, param5, param7), this.getUnalignedTextOriginY(param0, (byte) 110, param2, param5), var9_int, var10, param6, param1, this.field_m, this.field_d, this.field_n);
          }
          LobbyAndRasterUtilities.restoreRasterState(-28558);
          if (param4 > 64) {
            return;
          }
          this.field_i = -47;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_26_0 = var9;
          stackIn_26_1 = new StringBuilder().append("va.Q(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    public final void paintCaret(int param0, int param1, int param2, UiWidget param3, int param4) {
        TextLayout var13 = null;
        TextLayout var14 = null;
        int var7 = 0;
        TextLineMetrics var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        if (param0 > -81) {
          return;
        }
        try {
          if (param3.isFocused(48)) {
            var13 = this.getTextLayout(param3, 80);
            var14 = var13;
            var7 = var14.getLineIndexForTextOffset(param1, 22413);
            var8 = var13.field_c[var7];
            var9 = var14.getXForTextOffset(param1, -61);
            var10 = this.getUnalignedTextOriginX(param2, (byte) -94, param3, var9);
            var11 = this.getTextOriginY(param3, 1, param4) + Math.max(0, var8.field_f);
            var12 = this.getTextOriginY(param3, 1, param4) + Math.min(this.getTextAreaHeight(param3, 0), Math.min(var8.field_d, var14.field_c.length > 1 + var7 ? var13.field_c[1 + var7].field_f : var8.field_d));
            HslAdjustmentTextureFilter.setClientRasterClip(param3.y + param4, param3.x + param2 + param3.width, param2 + param3.x, -30486, param4 + (param3.y + param3.height));
            LoginDialogState.field_c.drawSolidLine(var10, var12, this.field_p, var10, var11, 105);
            LobbyAndRasterUtilities.restoreRasterState(-28558);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "va.J(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public final int findTextOffsetAtScreenPosition(int param0, int param1, int param2, int param3, UiWidget param4, int param5) {
        RuntimeException var7 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param4, 33);
          if (param2 > 21) {
            stackIn_4_0 = param4.field_r.getTextOffsetAt(param5 - this.getTextOriginY(param4, 1, param1), (byte) 42, param0 - this.getTextOriginX(param4, param3, -14323));
            return stackIn_4_0;
          }
          stackIn_2_0 = 114;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_7_0 = var7;
          stackIn_7_1 = new StringBuilder().append("va.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param5).append(')').toString());
        }
    }

    private final void drawTextWithDefaultStyle(int param0, int param1, int param2, UiWidget param3) {
        try {
          this.drawText(param2, this.field_g, 0, param1, 65, param3, this.field_e, param0);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "va.R(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final void rebuildTextLayout(boolean param0, UiWidget param1) {
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          if (null == param1.field_r) {
            param1.field_r = (TextLayout) ((Object) new RichTextLayout());
          }
          var3_int = this.getTextAreaWidth(-1, param1);
          var4 = this.getTextAreaHeight(param1, 0);
          var6 = this.field_d;
          if (var6 == 0) {
            var5 = this.field_l.field_z;
          } else {
            if (var6 == 2) {
              var5 = var4 - this.field_l.field_M;
            } else {
              if (var6 != 3 &&
                var6 != 1) {
              }
              var5 = (var4 - (this.field_l.field_z + this.field_l.field_M) >> 1) + this.field_l.field_z;
            }
          }
          if (param0) {
            field_o = (java.applet.Applet) null;
          }
          var6Lifetime1 = this.field_m;
          if (var6Lifetime1 != 0 &&
            var6Lifetime1 != 3) {
            if (var6Lifetime1 == 1) {
              if (!(param1.field_r instanceof RichTextLayout)) {
                return;
              }
              ((RichTextLayout) (param1.field_r)).layoutSingleLineCentered(var5, this.field_l, this.resolveDisplayText((byte) -90, param1), -12558, var3_int >> 1);
              return;
            }
            if (2 == var6Lifetime1 &&
              param1.field_r instanceof RichTextLayout) {
              ((RichTextLayout) (param1.field_r)).layoutSingleLineRightAligned(var3_int, (byte) 94, this.field_l, var5, this.resolveDisplayText((byte) -90, param1));
              return;
            }
            return;
          }
          if (!(param1.field_r instanceof RichTextLayout)) {
            return;
          }
          ((RichTextLayout) (param1.field_r)).layoutSingleLineLeftAligned(-96, this.field_l, this.resolveDisplayText((byte) -90, param1), var5, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_33_0 = var3;
          stackIn_33_1 = new StringBuilder().append("va.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final void copyStyleTo(int param0, DefaultTextWidgetRenderer param1) {
        try {
          param1.field_g = this.field_g;
          param1.field_d = this.field_d;
          param1.field_n = this.field_n;
          param1.field_p = this.field_p;
          param1.field_l = this.field_l;
          param1.field_i = this.field_i;
          if (param0 != 16777215) {
            this.field_e = 14;
          }
          param1.field_c = this.field_c;
          param1.field_j = this.field_j;
          param1.field_a = this.field_a;
          param1.field_q = this.field_q;
          param1.field_e = this.field_e;
          param1.field_m = this.field_m;
          param1.field_k = this.field_k;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "va.EA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final int getFontLineHeight(byte param0) {
        if (param0 == -91) {
          return this.field_l.field_M + this.field_l.field_z;
        }
        UiWidget var3 = (UiWidget) null;
        this.getPreferredWidth((UiWidget) null, (byte) 64);
        return this.field_l.field_M + this.field_l.field_z;
    }

    public final int getTextAreaWidth(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            this.field_p = 47;
          }
          stackIn_3_0 = -this.field_j + param1.width - this.field_i;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("va.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param1, param2, param2, param3, param4, param5, param6, param7, -1, 2147483647, false);
    }

    public final void paintSelection(UiWidget param0, int param1, boolean param2, int param3, int param4, int param5) {
        int var12 = 0;
        int stackIn_14_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        TextLineMetrics var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        TextLayout var17 = null;
        TextLayout var18 = null;
        var16 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param1 == param3) {
            return;
          }
          if (param0.isFocused(24)) {
            var17 = this.getTextLayout(param0, 122);
            var18 = var17;
            if (param3 < param1) {
              var9 = param1;
              var8 = param3;
            } else {
              var8 = param1;
              var9 = param3;
            }
            var10 = var18.getLineIndexForTextOffset(var8, 22413);
            var11 = var18.getLineIndexForTextOffset(var9, 22413);
            HslAdjustmentTextureFilter.setClientRasterClip(param0.y + param4, param0.width + param0.x + param5, param0.x + param5, -30486, param0.height + (param4 + param0.y));
            for (var12 = var10; var11 >= var12; var12++) {
              var13 = var17.field_c[var12];
              if (var12 != var10) {
                stackIn_14_0 = var13.field_c[0];
              } else {
                stackIn_14_0 = var18.getXForTextOffset(var8, -28);
              }
              var14 = stackIn_14_0;
              if (var12 != var11) {
                if (var13 == null) {
                  stackIn_19_0 = 0;
                } else {
                  stackIn_19_0 = var13.field_c[var13.field_c.length - 1];
                }
              } else {
                stackIn_19_0 = var18.getXForTextOffset(var9, 126);
              }
              var15 = stackIn_19_0;
              LoginDialogState.field_c.fillTranslucentRectangle(var13.field_d, (byte) -101, param4 + param0.y + (this.field_k + param0.field_y) + var13.field_f, this.field_a, this.field_a >>> 24, this.getUnalignedTextOriginX(param5, (byte) -94, param0, var14), var15 - var14);
            }
            LobbyAndRasterUtilities.restoreRasterState(-28558);
          }
          if (!param2) {
            return;
          }
          this.field_n = -106;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_26_0 = var7;
          stackIn_26_1 = new StringBuilder().append("va.U(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_h = null;
        field_b = null;
        field_r = null;
        field_o = null;
        if (param0 != 60) {
          return;
        }
        field_s = null;
        field_f = null;
    }

    String resolveDisplayText(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -90) {
            DefaultTextWidgetRenderer.integerPower(-117, 22, 99);
          }
          stackIn_3_0 = param1.text;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("va.BA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public final TextLayout getTextLayout(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        TextLayout stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0.field_r == null) {
            param0.field_r = (TextLayout) ((Object) new RichTextLayout());
          }
          if (param1 < 4) {
            this.field_p = -35;
          }
          if (!this.field_q) {
            this.rebuildTextLayout(false, param0);
          } else {
            ((RichTextLayout) (param0.field_r)).layoutWrappedText(this.field_d, this.resolveDisplayText((byte) -90, param0), 1, this.field_l, this.field_m, this.getTextAreaHeight(param0, 0), this.getTextAreaWidth(-1, param0), this.field_n);
          }
          stackIn_9_0 = param0.field_r;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_12_0 = var3;
          stackIn_12_1 = new StringBuilder().append("va.S(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(')').toString());
        }
    }

    protected DefaultTextWidgetRenderer() {
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, boolean param12) {
        try {
          this.field_g = param6;
          this.field_a = param11;
          this.field_q = param12 ? true : false;
          this.field_j = param2;
          this.field_d = param8;
          this.field_c = param4;
          this.field_k = param3;
          this.field_i = param1;
          this.field_e = param5;
          this.field_m = param7;
          this.field_n = param9;
          this.field_l = param0;
          this.field_p = param10;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "va.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    static {
        field_r = "<%0> cannot join; the game is full.";
        field_b = null;
    }
}
