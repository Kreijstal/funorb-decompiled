/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanel extends WidgetContainer implements TextFieldListener, WidgetActivationListener {
    private boolean field_O;
    static String[] field_L;
    static String[] field_J;
    private boolean field_Q;
    private InteractiveWidget field_G;
    static int field_P;
    private InteractiveWidget field_K;
    static int field_H;
    private EditableTextField field_N;
    private EditableTextField field_R;
    private InteractiveWidget field_F;
    private boolean field_M;
    private String field_I;

    final void clearCredentials(byte param0) {
        this.field_N.clearText(-1);
        this.field_R.clearText(-1);
        if (param0 >= -78) {
          field_L = (String[]) null;
        }
    }

    final static void configureNoticeButtonFrames(NineSliceFrame param0, NineSliceFrame param1, int param2, int param3, int param4, int param5) {
        FullscreenStatusDialog.field_ab = param3;
        if (param4 >= -125) {
          return;
        }
        try {
          ViewportSizingController.field_q = param1;
          BattleIndicator.field_j = param5;
          ChatMessage.field_b = param2;
          HuffmanDecoder.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "uh.S(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2 + 0, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(48, param1);
            return stackIn_6_0;
          }
          if (param2 != 30) {
            field_H = -39;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_11_0 = this.focusNextChild(param1, (byte) 84);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("uh.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    LoginPanel(String param0, String param1, boolean param2, boolean param3, boolean param4) {
        super(0, 0, 310, 190, (WidgetActionListener) null);
        LabeledWidgetContainer dupTemp$0 = null;
        LabeledWidgetContainer dupTemp$1 = null;
        boolean stackIn_4_1 = false;
        boolean stackIn_7_1 = false;
        boolean stackIn_10_1 = false;
        InteractiveWidget stackIn_17_1 = null;
        InteractiveWidget stackIn_17_2 = null;
        InteractiveWidget stackIn_18_1 = null;
        InteractiveWidget stackIn_18_2 = null;
        String stackIn_18_3 = null;
        RuntimeException stackIn_59_0 = null;
        StringBuilder stackIn_59_1 = null;
        String stackIn_60_2 = null;
        StringBuilder stackIn_62_1 = null;
        String stackIn_63_2 = null;
        RuntimeException decompiledCaughtException = null;
        ActionButtonStyle var6 = null;
        RuntimeException var6_ref = null;
        BitmapFont var7 = null;
        String var8 = null;
        LoginMethodPreference var9 = null;
        LabeledWidgetContainer var12 = null;
        LabeledWidgetContainer var13 = null;
        try {
          stackIn_4_1 = (param4);
          this.field_Q = stackIn_4_1;
          this.field_I = param1;
          stackIn_7_1 = (param3);
          this.field_M = stackIn_7_1;
          stackIn_10_1 = (param2);
          this.field_O = stackIn_10_1;
          if (this.field_O && (this.field_M ||
            this.field_Q)) {
            throw new IllegalStateException();
          }
          this.field_N = (EditableTextField) ((Object) new ValidatedTextField(param0, (WidgetEventListener) (this), 100));
          this.field_R = (EditableTextField) ((Object) new ValidatedTextField("", (WidgetEventListener) (this), 20));
          if (this.field_O) {
            this.field_F = new InteractiveWidget(HighscoreFilterAndRanking.field_c, (WidgetEventListener) null);
            this.field_G = new InteractiveWidget(LoadingProgressState.field_c, (WidgetEventListener) null);
            this.field_N.field_A = false;
          } else {
            this.field_F = new InteractiveWidget(StartupLogoResources.field_a, (WidgetEventListener) null);
            stackIn_17_1 = null;
            stackIn_17_2 = null;
            if (!this.field_Q) {
              stackIn_18_1 = null;
              stackIn_18_2 = null;
              stackIn_18_3 = AccountIdentifier.field_b;
            } else {
              stackIn_18_1 = null;
              stackIn_18_2 = null;
              stackIn_18_3 = AccountErrorAndNoticeLayout.field_c;
            }
            this.field_G = new InteractiveWidget(stackIn_18_3, (WidgetEventListener) null);
            if (this.field_M) {
              this.field_K = new InteractiveWidget(IndexedSpriteState.field_j, (WidgetEventListener) (this));
            }
          }
          this.field_N.listener = (WidgetActionListener) ((Object) new BeveledTextFieldStyle(10000536));
          this.field_R.listener = (WidgetActionListener) ((Object) new PasswordFieldStyle(10000536));
          var6 = new ActionButtonStyle();
          this.field_F.listener = (WidgetActionListener) ((Object) var6);
          if (null != this.field_G) {
            this.field_G.listener = (WidgetActionListener) ((Object) var6);
          }
          if (this.field_K != null) {
            this.field_K.listener = (WidgetActionListener) ((Object) var6);
          }
          this.field_N.field_x = FullscreenStatusDialog.field_Z;
          if (this.field_K != null) {
            this.field_K.field_x = LoginDialogAndParagraphLayout.field_d;
          }
          if (this.field_O) {
            this.field_G.field_x = CredentialBufferState.field_c;
          } else {
            if (this.field_Q) {
              this.field_G.field_x = FullscreenNoticeType.field_b;
              this.field_G.listener = (WidgetActionListener) ((Object) new IncomingPacketState());
            } else {
              this.field_G.listener = (WidgetActionListener) ((Object) new IncomingPacketState());
            }
          }
          this.y = 15;
          var7 = WeightedObjectCache.field_e;
          if (null != this.field_I) {
            this.y = this.y + (var7.textHeight(this.field_I, this.width - 40, var7.field_s) + 5);
          }
          var8 = WidgetContainer.field_D;
          var9 = AccountDialogInput.readRememberedLoginMethod(false, AppletAndClientServices.getHostApplet(false));
          if (var9 == RasterBuffer.field_g) {
            var8 = LoadingProgressState.field_b;
          } else {
            if (GameShell.field_u == var9) {
              var8 = AccountFormLabels.field_a;
            }
          }
          dupTemp$0 = new LabeledWidgetContainer(10, this.y, this.width - 20, 25, this.field_N, false, 80, 3, var7, 16777215, var8);
          var12 = dupTemp$0;
          this.addChild((byte) 95, dupTemp$0);
          this.y = this.y + (((UiWidget) ((Object) var12)).height + 5);
          dupTemp$1 = new LabeledWidgetContainer(10, this.y, this.width - 20, 25, this.field_R, false, 80, 3, var7, 16777215, InteractiveWidget.field_E);
          var13 = dupTemp$1;
          this.addChild((byte) 95, dupTemp$1);
          this.field_F.field_r = (WidgetEventListener) (this);
          this.y = this.y + (((UiWidget) ((Object) var13)).height + 5);
          if (null != this.field_K) {
            this.field_K.field_r = (WidgetEventListener) (this);
          }
          if (null != this.field_G) {
            this.field_G.field_r = (WidgetEventListener) (this);
          }
          if (null != this.field_K) {
            this.field_F.setBounds(this.y, (byte) 83, -95 + this.width, 85, 30);
            this.y = this.y + 60;
          } else {
            this.field_F.setBounds(this.y, (byte) 94, -10 + (-6 + this.width), 8, 30);
            this.y = this.y + 35;
          }
          if (this.field_K != null) {
            this.field_K.setBounds(this.y, (byte) 83, -10 + (-6 + this.width), 8, 30);
            this.y = this.y + 35;
          }
          if (null != this.field_G) {
            if (!this.field_O &&
              !this.field_Q) {
              this.field_G.setBounds(this.y, (byte) 99, 40, 8, 20);
              this.y = this.y + 25;
            } else {
              this.field_G.setBounds(this.y, (byte) 94, -10 + (this.width - 6), 8, 30);
              this.y = this.y + 35;
            }
          }
          this.setBounds(0, (byte) 93, this.width, 0, 3 + this.y);
          this.addChild((byte) 95, this.field_F);
          if (this.field_K != null) {
            this.addChild((byte) 95, this.field_K);
          }
          if (this.field_G != null) {
            this.addChild((byte) 95, this.field_G);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_59_0 = var6_ref;
          stackIn_59_1 = new StringBuilder().append("uh.<init>(");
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
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_59_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearLoginPanelKeyAndWeaponLabels(int param0) {
        field_L = null;
        if (param0 != 8) {
          NineSliceFrame var2 = (NineSliceFrame) null;
          LoginPanel.configureNoticeButtonFrames((NineSliceFrame) null, (NineSliceFrame) null, 103, -96, 28, 84);
        }
        field_J = null;
    }

    public final void onTextSubmitted(EditableTextField param0, boolean param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1) {
            this.clearCredentials((byte) 36);
          }
          if (this.field_N == param0) {
            this.field_R.takeFocus((byte) 17, (UiWidget) (this));
          }
          if (this.field_R == param0) {
            this.submitLogin((byte) 121);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("uh.T(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onTextChanged(EditableTextField param0, byte param1) {
        try {
          if (param1 != 83) {
            LoginPanel.clearLoginPanelKeyAndWeaponLabels(-1);
          }
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "uh.N(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final String getAccountIdentifier(boolean param0) {
        if (this.field_N.text == null) {
          return "";
        }
        if (param0) {
          return (String) null;
        }
        return this.field_N.text;
    }

    final static void checkAppletUsernameParameter(int param0, java.applet.Applet param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        CharSequence var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -31312) {
            LoginPanel.buildCharacterFilledString(116, 56, '￾');
          }
          var2 = param1.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (0L != MusicPatch.encodeBase37AccountName(-82, var3)) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("uh.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final void setAccountAndClearPassword(String param0, int param1) {
        EditableTextField var3 = null;
        String var4 = null;
        try {
          var3 = this.field_N;
          var4 = param0;
          var3.setText(false, (byte) -128, var4);
          this.field_R.clearText(param1);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "uh.Q(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (null != this.field_I) {
          WeightedObjectCache.field_e.drawParagraph(this.field_I, this.x + param0 + 20, this.y + (param3 + 15), -40 + this.width, this.height, 16777215, -1, 1, 0, WeightedObjectCache.field_e.field_s);
        }
        if (this.field_K != null) {
          SoftwareRasterizer.drawHorizontalLine(param0 + 10, param3 + 134, this.width - 20, 4210752);
        }
        if (param1 > -106) {
          this.field_R = (EditableTextField) null;
        }
        super.drawWidget(param0, -118, param2, param3);
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        var7 = Terraphoenix.field_V;
        try {
          if (param0 != this.field_F) {
            if (param0 != this.field_K) {
              if (this.field_G == param0) {
                if (this.field_O) {
                  ProgressMessageDialog.queueAlternateLoginAction(-74);
                } else {
                  if (this.field_Q) {
                    DefaultTextWidgetRenderer.showAccountPrompt(-24);
                  } else {
                    CredentialBufferState.setLoginWorkflowStage(4);
                  }
                }
              }
            } else {
              QuickChatPhraseRepository.showRegistrationForm(-110);
            }
          } else {
            this.submitLogin((byte) 112);
          }
          var6_int = -66 % ((-5 - param4) / 57);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_15_0 = var6;
          stackIn_15_1 = new StringBuilder().append("uh.I(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void submitLogin(byte param0) {
        if (param0 < 77) {
          this.drawWidget(-35, 9, -77, 87);
        }
        if (ClientScreenState.isSavedLoginAvailable(true) ||
          !(this.field_N.text.length() <= 0) &&
          !(this.field_R.text.length() <= 0)) {
          DisplayNameSelectionPanel.submitLoginFields(this.field_R.text, (byte) 75, this.field_N.text);
        }
    }

    final static String buildCharacterFilledString(int param0, int param1, char param2) {
        int var4 = 0;
        int var5 = Terraphoenix.field_V;
        char[] var6 = new char[param1];
        char[] var3 = var6;
        for (var4 = param0; param1 > var4; var4++) {
          var6[var4] = param2;
        }
        return new String(var6);
    }

    static {
        field_J = new String[]{"[BACKSPACE]", "[HOME]", "[F9]", "[F10]", "[F11]", "[ESC]"};
        field_P = 0;
        field_L = new String[]{"Pistol", "Shotgun", "Automatic Rifle", "Submachine Gun", "Rocket Launcher", "Grenade", "Laser Cannon", "Miniturised Laser", "Pulse Pistol", "Pulse Gun", "Pulse Carbine", "Pulse Grenade", "Fusion Pistol", "Fusion Gun", "Fusion Cannon", "Fusion Launcher", "Fusion Rifle", "Shield Module", "Light Machine Gun", "", ""};
    }
}
