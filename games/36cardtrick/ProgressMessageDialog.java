/*
 * Decompiled by CFR-JS 0.4.0.
 */
class ProgressMessageDialog extends ContentTransitionDialog implements WidgetActivationListener {
    private StripedProgressWidget field_kb;
    static int field_ob;
    private boolean field_qb;
    static int field_jb;
    private boolean field_lb;
    private boolean field_nb;
    private BitmapFont field_pb;
    private boolean field_mb;

    final void showConnectionFailure(boolean param0) {
        this.field_kb.setColours(0, 4210752, 2121792);
        DialogMessagePane var2 = new DialogMessagePane(this, this.field_pb, RichTextWidget.field_E);
        var2.addActionButton(LoginAndSoundState.field_h, 15, -14);
        if (param0) {
          UiWidget var3 = (UiWidget) null;
          this.handleKey('9', (byte) -80, 48, (UiWidget) null);
        }
        this.replaceContent(var2, (byte) 110);
    }

    final boolean handleKey(char param0, byte param1, int param2, UiWidget param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -99) {
            this.showConnectionFailure(true);
          }
          if (13 != param2) {
            stackIn_6_0 = super.handleKey(param0, (byte) -106, param2, param3);
            return stackIn_6_0;
          }
          this.closeDialog(-122);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("af.S(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public void onWidgetActivated(int param0, int param1, int param2, InteractiveWidget param3, int param4) {
        try {
          if (this.field_qb) {
            PendingLeaderboardAcknowledgement.setPendingAccountDialogAction(3, 31888);
            this.closeDialog(13);
          } else {
            ValidationStatusWidget.openAppletRelativePage(PasswordValidator.getActiveApplet(-125), "tochangedisplayname.ws", -61);
          }
          int var6_int = -72 % ((-62 - param1) / 32);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "af.I(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static int findOverlayMenuItemAt(int param0, boolean param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_8_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = Main.field_T;
        try {
          var3_int = 0;
          var4 = RegistrationAgreementPane.field_E;
          while (var3_int < MenuThemeAndChatHistory.field_a.length) {
            var5 = RankingAndAccountDialogSupport.field_d[var3_int];
            if (var5 < 0) {
              var4 = var4 + KeyQueueAndRankingState.field_d;
            } else {
              var6 = AccountNameAvailabilityValidator.measureMenuTextWidth(false, true, MenuThemeAndChatHistory.field_a[var3_int]);
              var4 = var4 + FaceNormal.field_i;
              var7 = -(var6 >> 1) + LeaderboardDataRequest.field_g;
              if (ProxyAuthenticationRequiredException.containsPoint(SocketConnector.field_b + (SocketArchiveNetworkClient.field_o << 1), param2, param0, var4, var7 - OverlayFrameResources.field_b, 0, var6 + (OverlayFrameResources.field_b << 1))) {
                stackIn_8_0 = var5;
                return stackIn_8_0;
              }
              var4 = var4 + (FaceNormal.field_i + ((SocketArchiveNetworkClient.field_o << 1) + SocketConnector.field_b));
            }
            var3_int++;
          }
          if (!param1) {
            field_ob = -30;
          }
          stackIn_15_0 = -1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var3), "af.VB(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void closeDialog(int param0) {
        int var2;
        var2 = 115 % ((param0 + 41) / 41);
        if (!this.field_E) {
          return;
        }
        this.field_E = false;
        if (this.field_lb) {
          MouseInputHandler.replaceLoginDialogWithSavedNameForm(-9145);
        } else {
          if (this.field_nb) {
            LoginCredentials.reopenLoginFormWithSavedName(-96);
          }
        }
    }

    final static PcmStreamMixer getSharedPcmMixer(int param0) {
        if (param0 != 77) {
          return (PcmStreamMixer) null;
        }
        return PendingLeaderboardAcknowledgement.field_k;
    }

    final static java.awt.Container getAppletContainer(int param0) {
        if (null != ProxySocketConnector.field_g) {
          return (java.awt.Container) ((Object) ProxySocketConnector.field_g);
        }
        if (param0 != 3) {
          return (java.awt.Container) null;
        }
        return (java.awt.Container) ((Object) PasswordValidator.getActiveApplet(-120));
    }

    ProgressMessageDialog(ModalDialogHost param0, BitmapFont param1, String param2, boolean param3, boolean param4) {
        super(param0, new DialogMessagePane((ProgressMessageDialog) null, param1, param2), 77, 10, 10);
        try {
          this.field_nb = param4 ? true : false;
          this.field_mb = false;
          this.field_lb = param3 ? true : false;
          this.field_pb = param1;
          this.field_qb = false;
          this.field_kb = new StripedProgressWidget(13, 50, 274, 30, 15, 2113632, 4210752);
          this.field_kb.field_I = true;
          this.addChild(this.field_kb, (byte) 118);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "af.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static String getDiscardResultsPrompt(int param0, boolean param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param0 < 33) {
          CharSequence var5 = (CharSequence) null;
          ProgressMessageDialog.parseIntWithRadix(-80, (CharSequence) null, (byte) 110);
        }
        if (param2) {
          var4 += 4;
        }
        if (param3) {
          var4 += 2;
        }
        if (param1) {
          var4++;
        }
        return IncomingMessageAndDiscardPrompts.field_b[var4];
    }

    final static void configureMenuThemeFromSprites(BitmapFont param0, int param1, int param2, int param3, byte param4, int param5, int param6, int param7, int param8, int param9, int param10, RgbSprite[] param11, int param12, RgbSprite[] param13, int param14, int param15, BitmapFont param16, int param17, int param18, int param19, RgbSprite[] param20) {
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var21_int = 0;
        RuntimeException var21 = null;
        try {
          var21_int = 82 / ((-59 - param4) / 59);
          MenuThemeAndChatHistory.configureMenuTheme(param0, param5, param16, param8, param3, param14, param9, new NineSliceFrame(param13), param12, param10, param2, param15, -26024, param17, param6, param7, new NineSliceFrame(param20), param18, param19, param1, new NineSliceFrame(param11));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_4_0 = var21;
          stackIn_4_1 = new StringBuilder().append("af.AC(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param14).append(',').append(param15).append(',');
          if (param16 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',');
          if (param20 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static int parseIntWithRadix(int param0, CharSequence param1, byte param2) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == 54) {
            stackIn_4_0 = NameSuggestionsPanel.parseIntInRadix(true, param1, (byte) 122, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = -11;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("af.UB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    final void showResult(String param0, byte param1, int param2) {
        boolean stackIn_8_1 = false;
        DialogMessagePane stackIn_13_0 = null;
        String stackIn_14_1 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        DialogMessagePane var6 = null;
        var5 = Main.field_T;
        try {
          if (this.field_mb) {
            return;
          }
          if (param1 != -109) {
            ProgressMessageDialog.getSharedPcmMixer(87);
          }
          stackIn_8_1 = (param2 == 256);
          this.field_qb = stackIn_8_1;
          this.field_mb = true;
          this.field_kb.setColours(param1 + 109, 4210752, 8405024);
          var6 = new DialogMessagePane(this, this.field_pb, param0);
          if (param2 == 5) {
            var6.addActionButton(NetworkArchiveRequest.field_p, 11, -14);
            var6.addActionButton(WeightedObjectCache.field_f, 17, -14);
          } else {
            if (param2 != 256) {
              stackIn_13_0 = var6;
              if (!this.field_lb) {
                stackIn_14_1 = CachedArchiveSource.field_r;
              } else {
                stackIn_14_1 = OverlayFrameResources.field_c;
              }
              ((DialogMessagePane) (Object) stackIn_13_0).addActionButton(stackIn_14_1, -1, -14);
            } else {
              var6.addListenerButton((WidgetEventListener) (this), true, OverlayFrameResources.field_c);
            }
          }
          if (param2 != 3) {
            if (param2 == 4) {
              var6.addActionButton(TextJustification.field_a, 8, -14);
            } else {
              if (param2 != 6) {
                if (param2 != 9) {
                  this.replaceContent(var6, (byte) 95);
                  return;
                }
                var6.addListenerButton((WidgetEventListener) (this), true, MusicVolumeAndNamedTextResources.field_a);
              } else {
                var6.addActionButton(LoginMessagesAndChatCount.field_a, 9, -14);
              }
            }
          } else {
            var6.addActionButton(LogoMeshAndViewportState.field_a, 7, -14);
          }
          this.replaceContent(var6, (byte) 95);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_29_0 = var4;
          stackIn_29_1 = new StringBuilder().append("af.RB(");
          if (param0 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_ob = 0;
    }
}
