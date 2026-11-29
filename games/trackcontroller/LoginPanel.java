/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanel extends DequeWidgetContainer implements TextFieldListener, ButtonListener {
    private boolean field_L;
    private ButtonWidget field_G;
    private ButtonWidget field_O;
    static ChatMessageRecord[] field_C;
    private String field_M;
    private EditableTextField field_H;
    static Archive field_D;
    static int field_N;
    private boolean field_K;
    private EditableTextField field_F;
    private boolean field_I;
    private ButtonWidget field_J;

    final static LoginCredentials createLoginCredentialsFromText(int param0, boolean param1, String param2, String param3) {
        long var4_long = 0L;
        RuntimeException var4 = null;
        Object var6 = null;
        CharSequence var7 = null;
        LoginCredentials stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 20) {
            field_C = (ChatMessageRecord[]) null;
          }
          var4_long = 0L;
          var6 = null;
          if (param3.indexOf('@') != -1) {
            var6 = param3;
          } else {
            var7 = (CharSequence) ((Object) param3);
            var4_long = WeightedObjectCacheEntry.encodeBase37AccountName((byte) -81, var7);
          }
          stackIn_6_0 = AccountIdentifierAndResourceSupport.createLoginCredentials(var4_long, param2, param1, (String) (var6), (byte) -124);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("rl.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void setAccountAndClearPassword(byte param0, String param1) {
        EditableTextField var3 = null;
        String var4 = null;
        try {
          if (param0 < 45) {
            this.field_H = (EditableTextField) null;
          }
          var3 = this.field_H;
          var4 = param1;
          var3.setText(false, var4, 122);
          this.field_F.clearText(-68);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rl.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        if (null != this.field_M) {
          RankingResponseHandler.field_c.drawParagraph(this.field_M, param1 + this.field_p + 20, this.field_m + param2 + 15, this.field_x - 40, this.field_u, 16777215, -1, 1, 0, RankingResponseHandler.field_c.field_G);
        }
        if (this.field_O != null) {
          SoftwareRasterizer.drawHorizontalLine(param1 + 10, 134 + param2, this.field_x - 20, 4210752);
        }
        super.drawWidget(param0, param1, param2, param3);
    }

    final void clearCredentials(byte param0) {
        if (param0 < 117) {
          return;
        }
        this.field_H.clearText(-73);
        this.field_F.clearText(-72);
    }

    public static void clearStaticReferences(boolean param0) {
        field_C = null;
        if (param0) {
          return;
        }
        field_D = null;
    }

    public final void onTextChanged(int param0, EditableTextField param1) {
        try {
          if (param0 != -12230) {
            this.field_I = true;
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rl.N(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    LoginPanel(String param0, String param1, boolean param2, boolean param3, boolean param4) {
        super(0, 0, 310, 190, (WidgetRenderer) null);
        LabeledWidgetContainer dupTemp$0 = null;
        LabeledWidgetContainer dupTemp$1 = null;
        boolean stackIn_4_1 = false;
        boolean stackIn_7_1 = false;
        boolean stackIn_10_1 = false;
        ButtonWidget stackIn_18_1 = null;
        ButtonWidget stackIn_18_2 = null;
        ButtonWidget stackIn_19_1 = null;
        ButtonWidget stackIn_19_2 = null;
        String stackIn_19_3 = null;
        RuntimeException stackIn_59_0 = null;
        StringBuilder stackIn_59_1 = null;
        String stackIn_60_2 = null;
        StringBuilder stackIn_62_1 = null;
        String stackIn_63_2 = null;
        RuntimeException decompiledCaughtException = null;
        SpriteBackedButtonRenderer var6 = null;
        RuntimeException var6_ref = null;
        BitmapFont var7 = null;
        String var8 = null;
        LoginMethod var9 = null;
        LabeledWidgetContainer var12 = null;
        LabeledWidgetContainer var13 = null;
        try {
          stackIn_4_1 = (param2);
          this.field_L = stackIn_4_1;
          stackIn_7_1 = (param4);
          this.field_I = stackIn_7_1;
          stackIn_10_1 = (param3);
          this.field_K = stackIn_10_1;
          this.field_M = param1;
          if (this.field_L && (this.field_K ||
            this.field_I)) {
            throw new IllegalStateException();
          }
          this.field_H = (EditableTextField) ((Object) new ValidatedTextField(param0, (WidgetEventListener) (this), 100));
          this.field_F = (EditableTextField) ((Object) new ValidatedTextField("", (WidgetEventListener) (this), 20));
          if (!this.field_L) {
            this.field_G = new ButtonWidget(NameSuggestionsPanel.field_H, (WidgetEventListener) null);
            stackIn_18_1 = null;
            stackIn_18_2 = null;
            if (!this.field_I) {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = LevelData.field_p;
            } else {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = DebouncedFieldValidator.field_d;
            }
            this.field_J = new ButtonWidget(stackIn_19_3, (WidgetEventListener) null);
            if (this.field_K) {
              this.field_O = new ButtonWidget(LoginAndAchievementPackets.field_f, (WidgetEventListener) (this));
            }
          } else {
            this.field_G = new ButtonWidget(GameScreenState.field_c, (WidgetEventListener) null);
            this.field_J = new ButtonWidget(MeshMaterial.field_b, (WidgetEventListener) null);
            this.field_H.field_B = false;
          }
          this.field_H.field_y = (WidgetRenderer) ((Object) new HighlightedTextWidgetRenderer(10000536));
          this.field_F.field_y = (WidgetRenderer) ((Object) new DefaultFontHighlightedTextRenderer(10000536));
          var6 = new SpriteBackedButtonRenderer();
          this.field_G.field_y = (WidgetRenderer) ((Object) var6);
          if (this.field_J != null) {
            this.field_J.field_y = (WidgetRenderer) ((Object) var6);
          }
          if (null != this.field_O) {
            this.field_O.field_y = (WidgetRenderer) ((Object) var6);
          }
          this.field_H.field_n = AccountIdentifierAndResourceSupport.field_a;
          if (this.field_O != null) {
            this.field_O.field_n = DefaultTextWidgetRenderer.field_g;
          }
          if (!this.field_L) {
            if (!this.field_I) {
              this.field_J.field_y = (WidgetRenderer) ((Object) new HyperlinkRenderer());
            } else {
              this.field_J.field_n = LoginIdentifier.field_b;
              this.field_J.field_y = (WidgetRenderer) ((Object) new HyperlinkRenderer());
            }
          } else {
            this.field_J.field_n = DialogMessagePane.field_E;
          }
          this.field_m = 15;
          var7 = RankingResponseHandler.field_c;
          if (this.field_M != null) {
            this.field_m = this.field_m + (var7.textHeight(this.field_M, -40 + this.field_x, var7.field_G) + 5);
          }
          var8 = FrameTimingAndBoardControlState.field_i;
          var9 = LevelCatalog.readRememberedLoginMethod(100, CachedArchiveSource.getActiveApplet((byte) 77));
          if (WidgetThemeAndTooltipStyle.field_o != var9) {
            if (SpriteBackedWidgetStyle.field_f == var9) {
              var8 = MidiPlayer.field_q;
            }
          } else {
            var8 = GameApplet.field_m;
          }
          dupTemp$0 = new LabeledWidgetContainer(10, this.field_m, this.field_x - 20, 25, this.field_H, false, 80, 3, var7, 16777215, var8);
          var12 = dupTemp$0;
          this.addChild(false, dupTemp$0);
          this.field_m = this.field_m + (5 + ((UiWidget) ((Object) var12)).field_u);
          dupTemp$1 = new LabeledWidgetContainer(10, this.field_m, this.field_x - 20, 25, this.field_F, false, 80, 3, var7, 16777215, DisplayModeAndClientState.field_d);
          var13 = dupTemp$1;
          this.addChild(false, dupTemp$1);
          this.field_m = this.field_m + (5 + ((UiWidget) ((Object) var13)).field_u);
          this.field_G.field_l = (WidgetEventListener) (this);
          if (null != this.field_O) {
            this.field_O.field_l = (WidgetEventListener) (this);
          }
          if (this.field_J != null) {
            this.field_J.field_l = (WidgetEventListener) (this);
          }
          if (this.field_O == null) {
            this.field_G.setBounds(30, -3050, this.field_m, -10 + (-6 + this.field_x), 8);
            this.field_m = this.field_m + 35;
          } else {
            this.field_G.setBounds(30, -3050, this.field_m, -95 + this.field_x, 85);
            this.field_m = this.field_m + 60;
          }
          if (null != this.field_O) {
            this.field_O.setBounds(30, -3050, this.field_m, this.field_x - 16, 8);
            this.field_m = this.field_m + 35;
          }
          if (this.field_J != null) {
            if (!this.field_L &&
              !this.field_I) {
              this.field_J.setBounds(20, -3050, this.field_m, 40, 8);
              this.field_m = this.field_m + 25;
            } else {
              this.field_J.setBounds(30, -3050, this.field_m, -16 + this.field_x, 8);
              this.field_m = this.field_m + 35;
            }
          }
          this.setBounds(this.field_m + 3, -3050, 0, this.field_x, 0);
          this.addChild(false, this.field_G);
          if (this.field_O != null) {
            this.addChild(false, this.field_O);
          }
          if (this.field_J != null) {
            this.addChild(false, this.field_J);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_59_0 = var6_ref;
          stackIn_59_1 = new StringBuilder().append("rl.<init>(");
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
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_59_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final boolean handleKey(byte param0, char param1, UiWidget param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey((byte) -38, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(param2, -45);
            return stackIn_6_0;
          }
          if (param3 == 99) {
            stackIn_10_0 = this.focusNextChild(param2, true);
            return stackIn_10_0;
          }
          var5_int = -54 / ((17 - param0) / 51);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("rl.GA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
        }
    }

    private final void submitLogin(boolean param0) {
        if (Archive.isPasswordOnlyLogin((byte) -128) ||
          !(0 >= this.field_H.field_s.length()) &&
          !(this.field_F.field_s.length() <= 0)) {
          WeightedObjectCacheEntry.submitLoginFields(this.field_H.field_s, 224, this.field_F.field_s);
        }
        if (param0) {
          this.submitLogin(true);
        }
    }

    public final void onTextSubmitted(int param0, EditableTextField param1) {
        if (this.field_H == param1) {
          this.field_F.takeFocus((byte) -108, (UiWidget) (this));
        }
        if (param0 >= -23) {
          return;
        }
        try {
          if (this.field_F == param1) {
            this.submitLogin(false);
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "rl.L(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(ButtonWidget param0, int param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = TrackController.field_F ? 1 : 0;
        try {
          if (this.field_G == param0) {
            this.submitLogin(false);
          } else {
            if (param0 != this.field_O) {
              if (param0 == this.field_J) {
                if (!this.field_L) {
                  if (!this.field_I) {
                    AccountIdentifierAndResourceSupport.requestGuestPlay((byte) 93);
                  } else {
                    ModalDialog.showGuestPlayConfirmation(param4 ^ 1217388583);
                  }
                } else {
                  PendingRankingTableRequest.requestAppletQuit((byte) -58);
                }
              }
            } else {
              EditableTextField.showAccountCreationForm(-127);
            }
          }
          if (param4 != -27322) {
            this.field_O = (ButtonWidget) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("rl.A(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final String getAccountIdentifier(boolean param0) {
        if (null == this.field_H.field_s) {
          return "";
        }
        if (!param0) {
          return (String) null;
        }
        return this.field_H.field_s;
    }

    static {
    }
}
