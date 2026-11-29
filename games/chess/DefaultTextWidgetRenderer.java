/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DefaultTextWidgetRenderer implements WidgetRenderer, TextWidgetRenderer {
    static String field_a;
    int field_m;
    static String field_f;
    int field_g;
    private boolean field_o;
    int field_j;
    int field_p;
    private int field_b;
    static LobbyWidget field_d;
    int field_c;
    int field_i;
    BitmapFont field_e;
    int field_r;
    static boolean field_h;
    int field_n;
    static String field_q;
    int field_k;
    int field_l;

    public void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        if (this.field_e == null) {
          return;
        }
        try {
          this.drawTextWithDefaultStyle(param1, false, param2, param4);
          if (param0 < 58) {
            this.field_i = -19;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "hl.C(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    private final int getUnalignedTextOriginX(int param0, int param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 2668) {
            stackIn_4_0 = param2 + param3.field_u + this.field_r + (param3.field_A + param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = -91;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("hl.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void copyStyleTo(DefaultTextWidgetRenderer param0, int param1) {
        try {
          param0.field_b = this.field_b;
          param0.field_p = this.field_p;
          param0.field_m = this.field_m;
          param0.field_k = this.field_k;
          param0.field_l = this.field_l;
          param0.field_r = this.field_r;
          param0.field_j = this.field_j;
          param0.field_c = this.field_c;
          param0.field_o = this.field_o;
          param0.field_i = this.field_i;
          param0.field_g = this.field_g;
          param0.field_e = this.field_e;
          param0.field_n = this.field_n;
          if (param1 != -1053) {
            UiWidget var4 = (UiWidget) null;
            this.findTextOffsetAtScreenPosition(60, -118, 79, 112, (UiWidget) null, 19);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "hl.BA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void drawTextWithDefaultStyle(int param0, boolean param1, int param2, UiWidget param3) {
        try {
          this.drawText((byte) 119, param2, param3, param0, this.field_b, this.field_g, 0, 0);
          if (param1) {
            this.field_n = -109;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "hl.EA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        this(param0, param1, param1, param2, param2, param3, param4, param5, param6, param7, -1, 2147483647, false);
    }

    private final int getUnalignedTextOriginY(int param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        UiWidget var6 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 23) {
            var6 = (UiWidget) null;
            this.getPreferredWidth((byte) -15, (UiWidget) null);
          }
          stackIn_3_0 = this.field_m + (param3 + (param1.field_r + param1.field_k + param2));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("hl.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final int findTextOffsetAtScreenPosition(int param0, int param1, int param2, int param3, UiWidget param4, int param5) {
        RuntimeException var7 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param4, -23159);
          if (param2 != -4) {
            this.field_c = -125;
          }
          stackIn_3_0 = param4.field_t.getTextOffsetAt(param0 - this.getTextOriginY(0, param1, param4), 57, -this.getTextOriginX(param4, param3, param2 ^ 1581179901) + param5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("hl.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param5).append(')').toString());
        }
    }

    public final int getTextAreaWidth(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            this.getFontLineHeight((byte) 49);
          }
          stackIn_3_0 = param0.field_y - (this.field_r + this.field_n);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("hl.T(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public final int getTextOriginY(int param0, int param1, UiWidget param2) {
        RuntimeException var4 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 0) {
            stackIn_4_0 = this.getUnalignedTextOriginY(107, param2, 0, param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = 24;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("hl.CA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final int getTextOriginX(UiWidget param0, int param1, int param2) {
        RuntimeException var4 = null;
        DefaultTextWidgetRenderer var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -1581179903) {
            var5 = (DefaultTextWidgetRenderer) null;
            this.copyStyleTo((DefaultTextWidgetRenderer) null, 101);
          }
          stackIn_3_0 = this.getUnalignedTextOriginX(0, 2668, param1, param0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("hl.AA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void drawText(byte param0, int param1, UiWidget param2, int param3, int param4, int param5, int param6, int param7) {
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
        int var14 = 0;
        int var13Lifetime1;
        var14 = Chess.field_G;
        try {
          boolean decompiledFrameRemainder0 = true;
          LobbyContextMenu.pushAndIntersectClip(param2.field_r + (param1 + param2.field_C), param2.field_y + param2.field_u + param3, param2.field_r + param1, 80, param3 + param2.field_u);
          var11 = 36 / ((param0 - 29) / 47);
          var9_int = this.getTextAreaWidth(param2, 0);
          var10 = this.getTextAreaHeight((byte) 18, param2);
          if (this.field_o) {
            this.field_e.drawParagraph(this.resolveDisplayText(-29558, param2), this.getUnalignedTextOriginX(param6, 2668, param3, param2), this.getUnalignedTextOriginY(122, param2, param7, param1), var9_int, var10, param5, param4, this.field_l, this.field_c, this.field_j);
          } else {
            var13 = this.field_c;
            if (0 == var13) {
              var12 = this.field_e.field_C;
            } else {
              if (var13 == 2) {
                var12 = var10 - this.field_e.field_t;
              } else {
                if (var13 != 3 &&
                  1 != var13) {
                }
                var12 = this.field_e.field_C + (-this.field_e.field_t + var10 - this.field_e.field_C >> 1);
              }
            }
            var13Lifetime1 = this.field_l;
            if (var13Lifetime1 != 0 &&
              var13Lifetime1 != 3) {
              if (var13Lifetime1 == 1) {
                this.field_e.drawCentred(this.resolveDisplayText(-29558, param2), this.getUnalignedTextOriginX(param6, 2668, param3, param2) + (var9_int >> 1), var12 + this.getUnalignedTextOriginY(100, param2, param7, param1), param5, param4);
              } else {
                if ((var13Lifetime1 == 2)) {
                  this.field_e.drawRightAligned(this.resolveDisplayText(-29558, param2), var9_int + this.getUnalignedTextOriginX(param6, 2668, param3, param2), var12 + this.getUnalignedTextOriginY(37, param2, param7, param1), param5, param4);
                }
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              this.field_e.drawString(this.resolveDisplayText(-29558, param2), this.getUnalignedTextOriginX(param6, 2668, param3, param2), this.getUnalignedTextOriginY(117, param2, param7, param1) + var12, param5, param4);
            }
          }
          HighscoreQuery.restoreRasterTargetFromStack(28773);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_26_0 = var9;
          stackIn_26_1 = new StringBuilder().append("hl.LA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final static void drawLobbyPanelBackdrop(int param0, boolean param1) {
        LobbyWidget stackIn_9_0 = null;
        boolean stackIn_9_1 = false;
        boolean stackIn_10_2 = false;
        LobbyWidget stackIn_13_0 = null;
        boolean stackIn_13_1 = false;
        boolean stackIn_14_2 = false;
        LobbyWidget stackIn_23_0 = null;
        boolean stackIn_23_1 = false;
        boolean stackIn_24_2 = false;
        LobbyWidget stackIn_27_0 = null;
        boolean stackIn_27_1 = false;
        boolean stackIn_28_2 = false;
        LobbyWidget stackIn_36_0 = null;
        boolean stackIn_36_1 = false;
        boolean stackIn_37_2 = false;
        LobbyWidget stackIn_40_0 = null;
        boolean stackIn_40_1 = false;
        boolean stackIn_41_2 = false;
        if (param0 != -416228287) {
          DefaultTextWidgetRenderer.drawLobbyPanelBackdrop(60, false);
        }
        LobbyContextMenu.pushAndIntersectClip(SoftwareRasterizer.field_c, SoftwareRasterizer.field_h + 640 >> 1, 0, param0 ^ -416228335, -640 + SoftwareRasterizer.field_h >> 1);
        if (MusicVolumeAndChatState.field_e > 0) {
          if (null != ChessPieceAndFontSupport.field_h) {
            ChessPieceAndFontSupport.field_h.drawOpaque(ByteArrayPoolSupport.field_d.field_mb, 0);
          }
          stackIn_9_0 = ByteArrayPoolSupport.field_d;
          stackIn_9_1 = false;
          stackIn_10_2 = (param1) && (!ModalDialogHost.field_V);
          ((LobbyWidget) (Object) stackIn_9_0).drawWidgetFromRoot(stackIn_9_1, stackIn_10_2);
          stackIn_13_0 = AccountUiAndPackedDataSupport.field_c;
          stackIn_13_1 = false;
          stackIn_14_2 = (param1) && (!ModalDialogHost.field_V);
          ((LobbyWidget) (Object) stackIn_13_0).drawWidgetFromRoot(stackIn_13_1, stackIn_14_2);
        }
        if (AccountServiceResult.field_c > 0) {
          if (ChessPieceAndFontSupport.field_h != null) {
            ChessPieceAndFontSupport.field_h.drawOpaque(ModalDialogHost.field_T.field_mb, 0);
          }
          stackIn_36_0 = ModalDialogHost.field_T;
          stackIn_36_1 = false;
          stackIn_37_2 = (param1) && (!LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_36_0).drawWidgetFromRoot(stackIn_36_1, stackIn_37_2);
          stackIn_40_0 = BirthDateValidator.field_k;
          stackIn_40_1 = false;
          stackIn_41_2 = (param1) && (!LobbyOverlayState.field_a);
          ((LobbyWidget) (Object) stackIn_40_0).drawWidgetFromRoot(stackIn_40_1, stackIn_41_2);
        } else {
          if (AccountRequestState.field_c > 0) {
            if (ChessPieceAndFontSupport.field_h != null) {
              ChessPieceAndFontSupport.field_h.drawOpaque(ModalDialogHost.field_T.field_mb, 0);
            }
            stackIn_23_0 = ModalDialogHost.field_T;
            stackIn_23_1 = false;
            stackIn_24_2 = (param1) && (!LobbyOverlayState.field_a);
            ((LobbyWidget) (Object) stackIn_23_0).drawWidgetFromRoot(stackIn_23_1, stackIn_24_2);
            stackIn_27_0 = BirthDateValidator.field_k;
            stackIn_27_1 = false;
            stackIn_28_2 = (param1) && (!LobbyOverlayState.field_a);
            ((LobbyWidget) (Object) stackIn_27_0).drawWidgetFromRoot(stackIn_27_1, stackIn_28_2);
          }
        }
        HighscoreQuery.restoreRasterTargetFromStack(28773);
    }

    public final int getPreferredWidth(byte param0, UiWidget param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -7 % ((53 - param0) / 54);
          this.getTextLayout(param1, -23159);
          stackIn_1_0 = param1.field_t.getMaxLineRightX((byte) -24) - (-this.field_r - this.field_n);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_4_0 = var3;
          stackIn_4_1 = new StringBuilder().append("hl.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    public final int getPreferredHeight(boolean param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.getTextLayout(param1, -23159);
          if (param0) {
            stackIn_4_0 = param1.field_t.getLayoutHeight((byte) 34) - (-this.field_m - this.field_k);
            return stackIn_4_0;
          }
          stackIn_2_0 = 114;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hl.O(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    String resolveDisplayText(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -29558) {
            stackIn_4_0 = param1.field_v;
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hl.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    public final int getFontLineHeight(byte param0) {
        if (param0 < 52) {
          return 36;
        }
        return this.field_e.field_t + this.field_e.field_C;
    }

    public final void paintCaret(int param0, int param1, int param2, byte param3, UiWidget param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        TextLineMetrics var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        TextLayout var13 = null;
        TextLayout var14 = null;
        int stackIn_4_0 = 0;
        int stackIn_4_1 = 0;
        int stackIn_4_2 = 0;
        int stackIn_5_3;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4.isFocused((byte) -67)) {
            var13 = this.getTextLayout(param4, -23159);
            var14 = var13;
            var7 = var14.getLineIndexForTextOffset((byte) -74, param1);
            var8 = var13.field_a[var7];
            var9 = var14.getXForTextOffset(-5940, param1);
            var10 = this.getUnalignedTextOriginX(var9, 2668, param0, param4);
            var11 = this.getTextOriginY(0, param2, param4) + Math.max(0, var8.field_d);
            stackIn_4_0 = this.getTextOriginY(0, param2, param4);
            stackIn_4_1 = this.getTextAreaHeight((byte) 18, param4);
            stackIn_4_2 = var8.field_e;
            if (var14.field_a.length > var7 + 1) {
              stackIn_5_3 = var13.field_a[1 + var7].field_d;
            } else {
              stackIn_5_3 = var8.field_e;
            }
            var12 = stackIn_4_0 + Math.min(stackIn_4_1, Math.min(stackIn_4_2, stackIn_5_3));
            LobbyContextMenu.pushAndIntersectClip(param4.field_C + param2 + param4.field_r, param4.field_y + param4.field_u + param0, param2 + param4.field_r, 80, param4.field_u + param0);
            FullscreenFocusCanvas.field_a.drawStyleLine(var10, this.field_i, var10, var11, var12, false);
            HighscoreQuery.restoreRasterTargetFromStack(28773);
          }
          if (param3 <= -66) {
            return;
          }
          this.field_c = 69;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("hl.W(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static RgbSprite buildFirstDecodedSprite(int param0) {
        int var4_int = 0;
        int var5 = Chess.field_G;
        int var1 = SpriteDecodeAndDisplaySupport.field_c[0] * ArchiveNetworkClient.field_b[0];
        byte[] var2 = ChatAndSpriteState.field_d[0];
        int[] var3 = new int[var1];
        for (var4_int = 0; var1 > var4_int; var4_int++) {
          var3[var4_int] = AccountNameAvailabilityValidator.field_r[ChatContextAndLeaderboardSupport.bitwiseAnd((int) var2[var4_int], 255)];
        }
        RgbSprite var4 = new RgbSprite(ChessReplayButton.field_p, MouseWheelInput.field_a, FrameAndChatAssets.field_a[0], FullscreenFocusCanvas.field_c[param0], ArchiveNetworkClient.field_b[0], SpriteDecodeAndDisplaySupport.field_c[0], var3);
        ProgressDialog.clearDecodedSpriteWorkspace(4210752);
        return var4;
    }

    public static void clearStaticReferences(boolean param0) {
        field_q = null;
        field_d = null;
        field_a = null;
        if (!param0) {
          field_f = (String) null;
          field_f = null;
          return;
        }
        field_f = null;
    }

    private final int getTextAreaHeight(byte param0, UiWidget param1) {
        RuntimeException var3 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 18) {
            field_q = (String) null;
          }
          stackIn_3_0 = -this.field_k + param1.field_C - this.field_m;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("hl.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final void rebuildTextLayout(byte param0, UiWidget param1) {
        int discarded$0 = 0;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        UiWidget var8 = null;
        int var6Lifetime1;
        var7 = Chess.field_G;
        try {
          if (param1.field_t == null) {
            param1.field_t = (TextLayout) ((Object) new RichTextLayout());
          }
          var3_int = this.getTextAreaWidth(param1, 0);
          var4 = this.getTextAreaHeight((byte) 18, param1);
          var6 = this.field_c;
          if (0 != var6) {
            if (var6 == 2) {
              var5 = -this.field_e.field_t + var4;
            } else {
              if (var6 != 3 &&
                1 == var6) {
              }
              var5 = (-this.field_e.field_t + (-this.field_e.field_C + var4) >> 1) + this.field_e.field_C;
            }
          } else {
            var5 = this.field_e.field_C;
          }
          var6Lifetime1 = this.field_l;
          if (var6Lifetime1 != 0 &&
            var6Lifetime1 != 3) {
            if (var6Lifetime1 == 1) {
              if (param1.field_t instanceof RichTextLayout) {
                ((RichTextLayout) (param1.field_t)).layoutSingleLineCentered(0, this.resolveDisplayText(-29558, param1), var3_int >> 1, var5, this.field_e);
              }
            } else if (var6Lifetime1 == 2 &&
              param1.field_t instanceof RichTextLayout) {
              ((RichTextLayout) (param1.field_t)).layoutSingleLineRightAligned(0, var5, var3_int, this.resolveDisplayText(-29558, param1), this.field_e);
            }
          } else {
            if (param1.field_t instanceof RichTextLayout) {
              ((RichTextLayout) (param1.field_t)).layoutSingleLineLeftAligned(this.resolveDisplayText(-29558, param1), 0, this.field_e, var5, 8829);
            }
          }
          if (param0 > 72) {
            return;
          }
          var8 = (UiWidget) null;
          discarded$0 = this.getTextAreaHeight((byte) -13, (UiWidget) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_34_0 = var3;
          stackIn_34_1 = new StringBuilder().append("hl.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(')').toString());
        }
    }

    public final TextLayout getTextLayout(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        TextLayout stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == param0.field_t) {
            param0.field_t = (TextLayout) ((Object) new RichTextLayout());
          }
          if (!this.field_o) {
            this.rebuildTextLayout((byte) 97, param0);
          } else {
            ((RichTextLayout) (param0.field_t)).layoutWrappedText(this.field_l, (byte) 120, this.getTextAreaHeight((byte) 18, param0), this.field_j, this.field_c, this.resolveDisplayText(param1 - 6399, param0), this.getTextAreaWidth(param0, 0), this.field_e);
          }
          if (param1 != -23159) {
            field_d = (LobbyWidget) null;
          }
          stackIn_8_0 = param0.field_t;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("hl.DA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    protected DefaultTextWidgetRenderer() {
    }

    public final void paintSelection(UiWidget param0, int param1, int param2, int param3, int param4, int param5) {
        int var12 = 0;
        int stackIn_13_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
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
        var16 = Chess.field_G;
        try {
          if (param5 == param2) {
            return;
          }
          if (param0.isFocused((byte) -67)) {
            var17 = this.getTextLayout(param0, -23159);
            var18 = var17;
            if (param5 < param2) {
              var9 = param2;
              var8 = param5;
            } else {
              var8 = param2;
              var9 = param5;
            }
            var10 = var18.getLineIndexForTextOffset((byte) 126, var8);
            var11 = var18.getLineIndexForTextOffset((byte) 123, var9);
            LobbyContextMenu.pushAndIntersectClip(param3 + param0.field_r + param0.field_C, param0.field_y + param1 + param0.field_u, param3 + param0.field_r, 80, param0.field_u + param1);
            for (var12 = var10; var11 >= var12; var12++) {
              var13 = var17.field_a[var12];
              if (~var12 == ~var10) {
                stackIn_13_0 = var18.getXForTextOffset(-5940, var8);
              } else {
                stackIn_13_0 = var13.field_i[0];
              }
              var14 = stackIn_13_0;
              if (var12 != var11) {
                if (var13 == null) {
                  stackIn_18_0 = 0;
                } else {
                  stackIn_18_0 = var13.field_i[var13.field_i.length - 1];
                }
              } else {
                stackIn_18_0 = var18.getXForTextOffset(-5940, var9);
              }
              var15 = stackIn_18_0;
              FullscreenFocusCanvas.field_a.fillRectangleWithOpacity(126, param0.field_k + this.field_m + (param0.field_r + param3) + var13.field_d, this.field_p, this.getUnalignedTextOriginX(var14, 2668, param1, param0), var15 - var14, var13.field_e, this.field_p >>> 24);
            }
            HighscoreQuery.restoreRasterTargetFromStack(28773);
          }
          var7_int = -16 % ((73 - param4) / 49);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_24_0 = var7;
          stackIn_24_1 = new StringBuilder().append("hl.FA(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    DefaultTextWidgetRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, boolean param12) {
        try {
          this.field_b = param6;
          this.field_j = param9;
          this.field_k = param4;
          this.field_l = param7;
          this.field_m = param3;
          this.field_g = param5;
          this.field_i = param10;
          this.field_n = param2;
          this.field_c = param8;
          this.field_r = param1;
          this.field_p = param11;
          this.field_o = param12 ? true : false;
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "hl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ')');
        }
    }

    static {
        field_f = "Retry";
        field_a = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_q = "Type your email address again to make sure it's correct";
    }
}
