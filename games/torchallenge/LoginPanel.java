/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanel extends DequeWidgetContainer implements TextFieldListener, WidgetActivationListener {
    private boolean field_P;
    private InteractiveWidget field_R;
    private boolean field_K;
    private String field_U;
    private EditableTextField field_T;
    private EditableTextField field_Q;
    private InteractiveWidget field_O;
    static boolean field_S;
    static int[] field_M;
    private boolean field_L;
    static int field_N;
    private InteractiveWidget field_J;

    final static void resetAccountFlow(int param0) {
        SavedGameLoadRequest.field_m = false;
        ClientClockAndInterfaceSupport.field_e = false;
        TextFieldFrameRenderer.setPendingAccountDialogAction(true, -1);
        SavedGameUpdate.field_p = AchievementAndSoundSupport.field_c;
        WidgetStyleLayer.field_a = AchievementAndSoundSupport.field_c;
        int var1 = -11 / ((83 - param0) / 37);
    }

    final void clearCredentials(int param0) {
        if (param0 != 0) {
          EditableTextField var3 = (EditableTextField) null;
          this.onTextSubmitted((EditableTextField) null, 64);
        }
        this.field_T.clearText(param0 - 22617);
        this.field_Q.clearText(param0 ^ -22617);
    }

    final static void resendPendingAchievementPackets(int param0, boolean param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        AchievementSubmission var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param1) {
            field_M = (int[]) null;
          }
          var4 = (AchievementSubmission) (PcmOutputWorker.field_d.first((byte) 118));
          while (var4 != null) {
            AchievementAndSoundSupport.writeAchievementSubmission(-127, var4, param0);
            var4 = (AchievementSubmission) (PcmOutputWorker.field_d.next(-270));
          }
          var2 = HighscoreSubmission.field_q.first((byte) -49);
          while (var2 != null) {
            TowerWallArtwork.writeLoadAchievementStateRequest(9245, param0);
            var2 = HighscoreSubmission.field_q.next(-270);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "fg.J(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_M = null;
        if (param0 >= -7) {
          field_M = (int[]) null;
        }
    }

    final void setAccountAndClearPassword(String param0, int param1) {
        EditableTextField var3 = this.field_T;
        String var4 = param0;
        if (param1 != 10) {
          return;
        }
        try {
          var3.setText(var4, false, (byte) -21);
          this.field_Q.clearText(-22617);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "fg.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    LoginPanel(String param0, String param1, boolean param2, boolean param3, boolean param4) {
        super(0, 0, 310, 190, (WidgetRenderer) null);
        LabeledWidgetContainer dupTemp$0 = null;
        LabeledWidgetContainer dupTemp$1 = null;
        boolean stackIn_4_1 = false;
        boolean stackIn_7_1 = false;
        boolean stackIn_10_1 = false;
        InteractiveWidget stackIn_18_1 = null;
        InteractiveWidget stackIn_18_2 = null;
        InteractiveWidget stackIn_19_1 = null;
        InteractiveWidget stackIn_19_2 = null;
        String stackIn_19_3 = null;
        RuntimeException stackIn_59_0 = null;
        StringBuilder stackIn_59_1 = null;
        String stackIn_60_2 = null;
        StringBuilder stackIn_62_1 = null;
        String stackIn_63_2 = null;
        RuntimeException decompiledCaughtException = null;
        ButtonSpriteRenderer var6 = null;
        RuntimeException var6_ref = null;
        BitmapFont var7 = null;
        String var8 = null;
        LoginMethodPreference var9 = null;
        LabeledWidgetContainer var12 = null;
        LabeledWidgetContainer var13 = null;
        try {
          this.field_U = param1;
          stackIn_4_1 = (param3);
          this.field_L = stackIn_4_1;
          stackIn_7_1 = (param2);
          this.field_P = stackIn_7_1;
          stackIn_10_1 = (param4);
          this.field_K = stackIn_10_1;
          if (this.field_P && (this.field_L ||
            this.field_K)) {
            throw new IllegalStateException();
          }
          this.field_T = (EditableTextField) ((Object) new ValidatedTextField(param0, (WidgetEventListener) (this), 100));
          this.field_Q = (EditableTextField) ((Object) new ValidatedTextField("", (WidgetEventListener) (this), 20));
          if (!this.field_P) {
            this.field_J = new InteractiveWidget(MidiNoteMask.field_p, (WidgetEventListener) null);
            stackIn_18_1 = null;
            stackIn_18_2 = null;
            if (this.field_K) {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = LevelSelectionAndSoundState.field_k;
            } else {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = ModalDialog.field_R;
            }
            this.field_R = new InteractiveWidget(stackIn_19_3, (WidgetEventListener) null);
            if (this.field_L) {
              this.field_O = new InteractiveWidget(RandomAccessCacheFile.field_a, (WidgetEventListener) (this));
            }
          } else {
            this.field_J = new InteractiveWidget(PointerAndTowerProjectionSupport.field_e, (WidgetEventListener) null);
            this.field_R = new InteractiveWidget(MarkedSliderRenderer.field_f, (WidgetEventListener) null);
            this.field_T.field_F = false;
          }
          this.field_T.field_q = (WidgetRenderer) ((Object) new TextFieldFrameRenderer(10000536));
          this.field_Q.field_q = (WidgetRenderer) ((Object) new PasswordFieldRenderer(10000536));
          var6 = new ButtonSpriteRenderer();
          this.field_J.field_q = (WidgetRenderer) ((Object) var6);
          if (null != this.field_R) {
            this.field_R.field_q = (WidgetRenderer) ((Object) var6);
          }
          if (this.field_O != null) {
            this.field_O.field_q = (WidgetRenderer) ((Object) var6);
          }
          this.field_T.field_r = MenuFontResources.field_d;
          if (this.field_O != null) {
            this.field_O.field_r = LoginCredentialKind.field_c;
          }
          if (!this.field_P) {
            if (!this.field_K) {
              this.field_R.field_q = (WidgetRenderer) ((Object) new LinkTextRenderer());
            } else {
              this.field_R.field_r = RosterEntryAndVolumeSupport.field_c;
              this.field_R.field_q = (WidgetRenderer) ((Object) new LinkTextRenderer());
            }
          } else {
            this.field_R.field_r = InteractiveWidget.field_J;
          }
          this.field_i = 15;
          var7 = RasterBuffer.field_g;
          if (this.field_U != null) {
            this.field_i = this.field_i + (5 + var7.textHeight(this.field_U, -40 + this.field_p, var7.field_x));
          }
          var8 = TowerEntityAndLevelState.field_b;
          var9 = TextLayout.readRememberedLoginMethod(AppletAndFullscreenState.getActiveApplet(12476), 126);
          if (LoopingSoundAndInputSupport.field_e == var9) {
            var8 = TowerLevelSession.field_d;
          } else {
            if (var9 == UiComponent.field_x) {
              var8 = DisplayNameSelectionPanel.field_N;
            }
          }
          dupTemp$0 = new LabeledWidgetContainer(10, this.field_i, this.field_p - 20, 25, this.field_T, false, 80, 3, var7, 16777215, var8);
          var12 = dupTemp$0;
          this.addChild(0, dupTemp$0);
          this.field_i = this.field_i + (5 + ((UiComponent) ((Object) var12)).field_l);
          dupTemp$1 = new LabeledWidgetContainer(10, this.field_i, this.field_p - 20, 25, this.field_Q, false, 80, 3, var7, 16777215, NanoFrameTimer.field_n);
          var13 = dupTemp$1;
          this.addChild(0, dupTemp$1);
          this.field_i = this.field_i + (5 + ((UiComponent) ((Object) var13)).field_l);
          this.field_J.field_k = (WidgetEventListener) (this);
          if (null != this.field_O) {
            this.field_O.field_k = (WidgetEventListener) (this);
          }
          if (this.field_R != null) {
            this.field_R.field_k = (WidgetEventListener) (this);
          }
          if (this.field_O == null) {
            this.field_J.setBounds((byte) 126, 8, 30, -6 + this.field_p - 10, this.field_i);
            this.field_i = this.field_i + 35;
          } else {
            this.field_J.setBounds((byte) 109, 85, 30, -95 + this.field_p, this.field_i);
            this.field_i = this.field_i + 60;
          }
          if (null != this.field_O) {
            this.field_O.setBounds((byte) 106, 8, 30, -16 + this.field_p, this.field_i);
            this.field_i = this.field_i + 35;
          }
          if (this.field_R != null) {
            if (!this.field_P &&
              !this.field_K) {
              this.field_R.setBounds((byte) 103, 8, 20, 40, this.field_i);
              this.field_i = this.field_i + 25;
            } else {
              this.field_R.setBounds((byte) 116, 8, 30, -6 + this.field_p - 10, this.field_i);
              this.field_i = this.field_i + 35;
            }
          }
          this.setBounds((byte) 125, 0, 3 + this.field_i, this.field_p, 0);
          this.addChild(0, this.field_J);
          if (null != this.field_O) {
            this.addChild(0, this.field_O);
          }
          if (null != this.field_R) {
            this.addChild(0, this.field_R);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_59_0 = var6_ref;
          stackIn_59_1 = new StringBuilder().append("fg.<init>(");
          if (param0 == null) {
            stackIn_60_2 = "null";
          } else {
            stackIn_60_2 = "{...}";
          }
          stackIn_62_1 = ((StringBuilder) (Object) stackIn_59_1).append(stackIn_60_2).append(',');
          if (param1 == null) {
            stackIn_63_2 = "null";
          } else {
            stackIn_63_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_59_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void submitLogin(int param0) {
        int var2;
        if (TorChallenge.isGuestMode(-1592) ||
          !(0 >= this.field_T.field_v.length()) &&
          !(this.field_Q.field_v.length() <= 0)) {
          MidiPcmStream.submitLoginCredentials(this.field_T.field_v, this.field_Q.field_v, (byte) 44);
        }
        var2 = 83 % ((46 - param0) / 56);
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        if (null != this.field_U) {
          RasterBuffer.field_g.drawParagraph(this.field_U, 20 + (param1 + this.field_m), 15 + this.field_i + param0, -40 + this.field_p, this.field_l, 16777215, -1, 1, 0, RasterBuffer.field_g.field_x);
        }
        if (this.field_O != null) {
          SoftwareRasterizer.drawHorizontalLine(10 + param1, 134 + param0, this.field_p - 20, 4210752);
        }
        super.drawWidget(param0, param1, param2, param3);
        if (param2) {
          this.field_J = (InteractiveWidget) null;
        }
    }

    public final void onTextChanged(EditableTextField param0, int param1) {
        try {
          if (param1 != 3) {
            this.field_U = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "fg.M(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void onTextSubmitted(EditableTextField param0, int param1) {
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 == this.field_T) {
            this.field_Q.takeFocus((UiComponent) (this), 0);
          }
          if (param0 == this.field_Q) {
            this.submitLogin(126);
          }
          if (param1 != 5) {
            this.submitLogin(13);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("fg.O(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getAccountIdentifier(byte param0) {
        if (null == this.field_T.field_v) {
          return "";
        }
        if (param0 != -39) {
          return (String) null;
        }
        return this.field_T.field_v;
    }

    final boolean handleKey(int param0, char param1, byte param2, UiComponent param3) {
        RuntimeException var5 = null;
        boolean stackIn_9_0 = false;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, (byte) 116, param3)) {
            return true;
          }
          if (param2 < 9) {
            return false;
          }
          if (param0 == 98) {
            stackIn_9_0 = this.focusPreviousChild(param3, (byte) -16);
            return stackIn_9_0;
          }
          if (param0 != 99) {
            return false;
          }
          stackIn_13_0 = this.focusNextChild(72, param3);
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("fg.E(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, boolean param4) {
        int var7 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 != this.field_J) {
            if (this.field_O == param0) {
              QuickChatFieldType.showAccountRegistrationPanel(-14956);
            } else {
              if (this.field_R == param0) {
                if (this.field_P) {
                  ProxyAuthenticationRequiredException.queueQuitToWebsiteAction(!param4);
                } else {
                  if (this.field_K) {
                    IterableNodeHashTable.showGuestPlayConfirmation(-2068);
                  } else {
                    StripedProgressWidget.queueOfflinePlayOrReloadAction(1);
                  }
                }
              }
            }
          } else {
            this.submitLogin(110);
          }
          if (param4) {
            this.field_O = (InteractiveWidget) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("fg.A(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_M = new int[]{41, 10, 22, 2, 2};
    }
}
