/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    static int field_I;
    private int field_P;
    static int field_J;
    static Sprite field_K;
    private BitmapFont field_M;
    static String[] field_O;
    static int field_N;
    static BitmapFont field_H;
    private int field_S;
    private String field_Q;
    private boolean field_L;
    private int field_R;

    public static void clearLabeledWidgetResources(byte param0) {
        if (param0 == -61) {
          field_K = null;
          field_O = null;
          field_H = null;
          return;
        }
        String var2 = (String) null;
        LabeledWidgetContainer.openExternalUrl((byte) 115, (java.applet.Applet) null, (String) null, false);
        field_K = null;
        field_O = null;
        field_H = null;
    }

    final static int serviceArchiveConnection(byte param0) {
        PlayfieldHudAndArchiveSupport.field_b.pollArchiveSources(24561);
        int var1 = 17 / ((40 - param0) / 47);
        if (!UsernameLoginCredentials.field_c.pollNetwork((byte) 0)) {
          return FrameHistoryAndPlayfieldResources.advanceArchiveSocketHandshake((byte) 83);
        }
        return 0;
    }

    final static void openExternalUrl(byte param0, java.applet.Applet param1, String param2, boolean param3) {
        try {
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          RuntimeException stackIn_10_0 = null;
          StringBuilder stackIn_10_1 = null;
          String stackIn_11_2 = null;
          StringBuilder stackIn_13_1 = null;
          String stackIn_14_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (PlatformTaskDispatcher.field_t.startsWith("win") &&
              TextLabelFramePainter.openHttpUrlOnWindows(97, param2)) {
              return;
            }
            try {
              param1.getAppletContext().showDocument(new java.net.URL(param2), "_blank");
              if (param0 < -60) {
                return;
              }
              LabeledWidgetContainer.serviceArchiveConnection((byte) -80);
              return;
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              ThreePieceFrameSprites.reportClientError((Throwable) null, "MGR1: " + param2, 1);
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_10_0 = var4_ref;
            stackIn_10_1 = new StringBuilder().append("ke.F(").append(param0).append(',');
            if (param1 == null) {
              stackIn_11_2 = "null";
            } else {
              stackIn_11_2 = "{...}";
            }
            stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
            if (param2 == null) {
              stackIn_14_2 = "null";
            } else {
              stackIn_14_2 = "{...}";
            }
            throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static int updateMembershipSlides(boolean param0, boolean param1) {
        int stackIn_62_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_75_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = SolKnight.field_L ? 1 : 0;
        try {
          NameSuggestionsPanel.field_L = NameSuggestionsPanel.field_L + 65536;
          while (PcmOutputWorker.multiplyFixed16(NameSuggestionsPanel.field_L, RegistrationTextAndFrameState.field_b, 1513551664) >= 65536) {
            ArchiveSource.field_a = ArchiveSource.field_a + 1;
            NameSuggestionsPanel.field_L = NameSuggestionsPanel.field_L - RegistrationTextAndFrameState.field_b;
          }
          var2_int = -1;
          if (!param1) {
            LabeledWidgetContainer.floorDivide(-18, 56, 85);
          }
          if (null == EmailLoginCredentials.field_d) {
            if (IntrusiveNodeHashTable.field_e != null) {
              var2_int = IntrusiveNodeHashTable.field_e.length;
            }
          } else {
            var2_int = EmailLoginCredentials.field_d.length;
          }
          if (var2_int != -1) {
            boolean decompiledFrameRemainder0 = true;
            if (HighscoreMenuResources.field_e < RegistrationTextAndFrameState.field_c) {
              HighscoreMenuResources.field_e = HighscoreMenuResources.field_e + 1;
              if (HighscoreMenuResources.field_e > RegistrationTextAndFrameState.field_e && (null == EmailLoginCredentials.field_d ||
                null == EmailLoginCredentials.field_d[AccountMenuPainter.field_h])) {
                HighscoreMenuResources.field_e = HighscoreMenuResources.field_e - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (RegistrationTextAndFrameState.field_c <= HighscoreMenuResources.field_e &&
                  null == EmailLoginCredentials.field_d[(AccountMenuPainter.field_h + 1) % var2_int]) {
                  HighscoreMenuResources.field_e = HighscoreMenuResources.field_e - 1;
                }
              }
            }
            if (RegistrationTextAndFrameState.field_c <= HighscoreMenuResources.field_e) {
              AlternateUsernameLoginCredentials.field_g = AccountMenuPainter.field_h;
              if (!GameAssetsAndFrameTimerState.field_g) {
                AccountMenuPainter.field_h = AccountMenuPainter.field_h - 1;
                if (AccountMenuPainter.field_h < 0) {
                  AccountMenuPainter.field_h = AccountMenuPainter.field_h + var2_int;
                }
              } else {
                AccountMenuPainter.field_h = AccountMenuPainter.field_h + 1;
                if (var2_int <= AccountMenuPainter.field_h) {
                  AccountMenuPainter.field_h = AccountMenuPainter.field_h - var2_int;
                }
              }
              HighscoreMenuResources.field_e = HighscoreMenuResources.field_e - RegistrationTextAndFrameState.field_c;
            }
            if (RegistrationTextAndFrameState.field_e < HighscoreMenuResources.field_e) {
              GameAssetsAndFrameTimerState.field_g = true;
            }
          }
          if (RichTextWidget.field_S != null) {
            var3 = 357 - RichTextWidget.field_S.field_r / 2;
            var4 = 0;
            if (MusicPatchNode.field_F != 0 &&
              StandardContentDialog.field_gb > var3 &&
              StandardContentDialog.field_gb < RichTextWidget.field_S.field_t + var3) {
              if (SpriteState.field_o > 269 - RichTextWidget.field_S.field_p &&
                SpriteState.field_o < 269) {
                var4 = 1;
                HighscoreMenuResources.field_e = RegistrationTextAndFrameState.field_c;
                GameAssetsAndFrameTimerState.field_g = false;
              }
              if (SpriteState.field_o > 586 &&
                RichTextWidget.field_S.field_p + 586 > SpriteState.field_o) {
                var4 = 1;
                HighscoreMenuResources.field_e = RegistrationTextAndFrameState.field_c;
                GameAssetsAndFrameTimerState.field_g = true;
              }
            }
            if (var4 == 0 &&
              RegistrationTextAndFrameState.field_e < HighscoreMenuResources.field_e &&
              var3 < BufferedSocket.field_m &&
              BufferedSocket.field_m < var3 + RichTextWidget.field_S.field_t) {
              if (PacketBuffer.field_j > 269 - RichTextWidget.field_S.field_p &&
                PacketBuffer.field_j < 269) {
                HighscoreMenuResources.field_e = RegistrationTextAndFrameState.field_e;
              }
              if (586 < PacketBuffer.field_j &&
                RichTextWidget.field_S.field_p + 586 > PacketBuffer.field_j) {
                HighscoreMenuResources.field_e = RegistrationTextAndFrameState.field_e;
              }
            }
          }
          if (!param0) {
            return 0;
          }
          GameKeyHandler.field_b.updatePointerSelection(-117, BufferedSocket.hitTestAccountChoices(BufferedSocket.field_m, PacketBuffer.field_j, 0), BufferedSocket.hitTestAccountChoices(StandardContentDialog.field_gb, SpriteState.field_o, 0));
          if (GameKeyHandler.field_b.wasSelectionActivated((byte) -8)) {
            if (GameKeyHandler.field_b.field_f == 0) {
              stackIn_62_0 = 3;
              return stackIn_62_0;
            }
            if (GameKeyHandler.field_b.field_f == 1) {
              stackIn_65_0 = 2;
              return stackIn_65_0;
            }
          }
          while (true) {
            if (!DelegatingCanvas.pollKeyboardEvent((byte) -56)) {
              stackIn_81_0 = 0;
              return stackIn_81_0;
            }
            GameKeyHandler.field_b.handleHorizontalSelectionKey(0, false);
            if (GameKeyHandler.field_b.wasSelectionActivated((byte) -33)) {
              if (GameKeyHandler.field_b.field_f == 0) {
                stackIn_72_0 = 3;
                return stackIn_72_0;
              }
              if (GameKeyHandler.field_b.field_f == 1) {
                stackIn_75_0 = 1;
                return stackIn_75_0;
              }
            }
            if (MatchingFieldValidator.field_n != 13) {
              continue;
            }
            break;
          }
          stackIn_79_0 = 1;
          return stackIn_79_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "ke.D(" + param0 + ',' + param1 + ')');
        }
    }

    final String getTooltipText(byte param0) {
        int var2 = this.field_G.field_v ? 1 : 0;
        this.field_G.field_v = this.field_v;
        String var3 = this.field_G.getTooltipText((byte) 45);
        this.field_G.field_v = var2 != 0 ? true : false;
        if (param0 > 14) {
          return var3;
        }
        LabeledWidgetContainer.updateMembershipSlides(false, true);
        return var3;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5 = param2 + this.field_m;
        int var6 = this.field_j + param0;
        super.drawWidget(param0, param1, param2, param3 + 0);
        if (param1 != param3) {
          return;
        }
        int var7 = this.field_L ? this.field_t + (-this.field_R - 2 * this.field_P) : 0;
        this.field_M.drawParagraph(this.field_Q, this.field_P + (var5 + var7), this.field_P + var6, this.field_R - this.field_P, this.field_x - 2 * this.field_P, this.field_S, -1, this.field_L ? 0 : 2, 1, this.field_M.field_F);
    }

    final static int floorDivide(int param0, int param1, int param2) {
        if (param1 != -1697860097) {
          return 78;
        }
        int var3 = param0 >>> 31;
        return -var3 + (param0 + var3) / param2;
    }

    LabeledWidgetContainer(int param0, int param1, int param2, int param3, UiWidget param4, boolean param5, int param6, int param7, BitmapFont param8, int param9, String param10) {
        super(param0, param1, param2, param3, (WidgetRenderer) null, (WidgetEventListener) null);
        boolean stackIn_4_1 = false;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var14 = 0;
        try {
          this.field_S = param9;
          this.field_M = param8;
          this.field_G = param4;
          this.field_R = param6;
          this.field_Q = param10;
          stackIn_4_1 = (param5);
          this.field_L = stackIn_4_1;
          this.field_P = param7;
          var12_int = this.field_R - this.field_P;
          var13 = this.field_M.textHeight(param10, var12_int, this.field_M.field_F) + 2 * this.field_P;
          if (param3 >= var13) {
            var13 = param3;
          } else {
            this.setBounds(var13, param2, param0, 0, param1);
          }
          if (!this.field_L) {
            stackIn_10_0 = 2 * this.field_P + this.field_R;
          } else {
            stackIn_10_0 = 0;
          }
          var14 = stackIn_10_0;
          this.field_G.setBounds(-(2 * this.field_P) + param3, -(this.field_P * 3) + param2 - this.field_R, var14, 0, (-param3 + var13 >> 1) + this.field_P);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("ke.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    static {
    }
}
