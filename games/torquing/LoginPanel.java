/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanel extends WidgetContainer implements TextFieldListener, WidgetActivationListener {
    static String field_M;
    private InteractiveWidget field_B;
    private boolean field_I;
    private InteractiveWidget field_D;
    static Sprite field_J;
    private String field_N;
    private InteractiveWidget field_K;
    private boolean field_F;
    private EditableTextField field_C;
    static BitmapFont field_E;
    private EditableTextField field_L;
    private boolean field_G;
    static char[] field_H;

    final boolean handleKey(int param0, UiWidget param1, char param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = -115 / ((-33 - param3) / 57);
          if (super.handleKey(param0, param1, param2, -117)) {
            return true;
          }
          if (param0 == 98) {
            stackIn_5_0 = this.focusPreviousChild((byte) -94, param1);
            return stackIn_5_0;
          }
          if (param0 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(param1, -9928);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("pe.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void clearCredentials(int param0) {
        this.field_C.clearText((byte) 85);
        if (param0 != 16180) {
          return;
        }
        this.field_L.clearText((byte) 77);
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
        ThemedButtonRenderer var6 = null;
        RuntimeException var6_ref = null;
        BitmapFont var7 = null;
        String var8 = null;
        LoginMethod var9 = null;
        LabeledWidgetContainer var12 = null;
        LabeledWidgetContainer var13 = null;
        try {
          stackIn_4_1 = (param4);
          this.field_F = stackIn_4_1;
          stackIn_7_1 = (param2);
          this.field_G = stackIn_7_1;
          stackIn_10_1 = (param3);
          this.field_I = stackIn_10_1;
          this.field_N = param1;
          if (this.field_G && (this.field_I ||
            this.field_F)) {
            throw new IllegalStateException();
          }
          this.field_C = (EditableTextField) ((Object) new ValidatedTextField(param0, (WidgetEventListener) (this), 100));
          this.field_L = (EditableTextField) ((Object) new ValidatedTextField("", (WidgetEventListener) (this), 20));
          if (!this.field_G) {
            this.field_K = new InteractiveWidget(AchievementProgressUpdate.field_r, (WidgetEventListener) null);
            stackIn_18_1 = null;
            stackIn_18_2 = null;
            if (!this.field_F) {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = CubicCurveRasterizer.field_a;
            } else {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = FrameTimer.field_c;
            }
            this.field_B = new InteractiveWidget(stackIn_19_3, (WidgetEventListener) null);
            if (this.field_I) {
              this.field_D = new InteractiveWidget(CubicCurveRasterizer.field_e, (WidgetEventListener) (this));
            }
          } else {
            this.field_K = new InteractiveWidget(ContactLookupSupport.field_b, (WidgetEventListener) null);
            this.field_B = new InteractiveWidget(PolygonShadowCaster.field_q, (WidgetEventListener) null);
            this.field_C.field_x = false;
          }
          this.field_C.renderer = (WidgetRenderer) ((Object) new AccountTextFieldRenderer(10000536));
          this.field_L.renderer = (WidgetRenderer) ((Object) new PasswordFieldRenderer(10000536));
          var6 = new ThemedButtonRenderer();
          this.field_K.renderer = (WidgetRenderer) ((Object) var6);
          if (null != this.field_B) {
            this.field_B.renderer = (WidgetRenderer) ((Object) var6);
          }
          if (this.field_D != null) {
            this.field_D.renderer = (WidgetRenderer) ((Object) var6);
          }
          this.field_C.field_n = MembershipTextResources.field_e;
          if (this.field_D != null) {
            this.field_D.field_n = MatchingFieldValidator.field_q;
          }
          if (this.field_G) {
            this.field_B.field_n = VoronoiTextureOperation.field_v;
          } else {
            if (this.field_F) {
              this.field_B.field_n = ScaledRectangle.field_m;
              this.field_B.renderer = (WidgetRenderer) ((Object) new UnderlinedTextRenderer());
            } else {
              this.field_B.renderer = (WidgetRenderer) ((Object) new UnderlinedTextRenderer());
            }
          }
          this.y = 15;
          var7 = TranslucentSpriteLayer.field_e;
          if (this.field_N != null) {
            this.y = this.y + (5 + var7.textHeight(this.field_N, this.width - 40, var7.field_x));
          }
          var8 = GrowableIntArray.field_c;
          var9 = TileTextureOperation.readRememberedLoginMethod(false, AppletContextSupport.getCurrentApplet(9));
          if (var9 != RangeRemapTextureOperation.field_u) {
            if (IntArrayReadRequest.field_l == var9) {
              var8 = ProxySocketConnector.field_g;
            }
          } else {
            var8 = TileTextureOperation.field_v;
          }
          dupTemp$0 = new LabeledWidgetContainer(10, this.y, this.width - 20, 25, this.field_C, false, 80, 3, var7, 16777215, var8);
          var12 = dupTemp$0;
          this.addChild(dupTemp$0, -6938);
          this.y = this.y + (((UiWidget) ((Object) var12)).height + 5);
          dupTemp$1 = new LabeledWidgetContainer(10, this.y, -20 + this.width, 25, this.field_L, false, 80, 3, var7, 16777215, ColorGradientTextureOperation.field_v);
          var13 = dupTemp$1;
          this.addChild(dupTemp$1, -6938);
          this.field_K.listener = (WidgetEventListener) (this);
          this.y = this.y + (5 + ((UiWidget) ((Object) var13)).height);
          if (this.field_D != null) {
            this.field_D.listener = (WidgetEventListener) (this);
          }
          if (null != this.field_B) {
            this.field_B.listener = (WidgetEventListener) (this);
          }
          if (this.field_D == null) {
            this.field_K.setBounds((byte) -46, 8, this.y, 30, -16 + this.width);
            this.y = this.y + 35;
          } else {
            this.field_K.setBounds((byte) -97, 85, this.y, 30, this.width - 95);
            this.y = this.y + 60;
          }
          if (null != this.field_D) {
            this.field_D.setBounds((byte) -18, 8, this.y, 30, this.width - 6 - 10);
            this.y = this.y + 35;
          }
          if (null != this.field_B) {
            if (!this.field_G &&
              !this.field_F) {
              this.field_B.setBounds((byte) -21, 8, this.y, 20, 40);
              this.y = this.y + 25;
            } else {
              this.field_B.setBounds((byte) -13, 8, this.y, 30, -6 + this.width - 10);
              this.y = this.y + 35;
            }
          }
          this.setBounds((byte) 123, 0, 0, 3 + this.y, this.width);
          this.addChild(this.field_K, -6938);
          if (this.field_D != null) {
            this.addChild(this.field_D, -6938);
          }
          if (this.field_B != null) {
            this.addChild(this.field_B, -6938);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_59_0 = var6_ref;
          stackIn_59_1 = new StringBuilder().append("pe.<init>(");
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
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_59_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void updateTextureGammaTable(byte param0, double param1) {
        int var3_int = 0;
        int var4 = 0;
        int var5 = Torquing.field_u;
        try {
          if (param0 >= -97) {
            field_H = (char[]) null;
          }
          if (param1 != DebouncedFieldValidator.field_a) {
            for (var3_int = 0; var3_int < 256; var3_int++) {
              var4 = (int)(Math.pow((double)var3_int / 255.0, param1) * 255.0);
              SecondaryNodeHashTable.field_b[var3_int] = 255 >= var4 ? var4 : 255;
            }
            DebouncedFieldValidator.field_a = param1;
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pe.C(" + param0 + ',' + param1 + ')');
        }
    }

    final String getAccountIdentifier(int param0) {
        if (param0 >= -68) {
          this.field_B = (InteractiveWidget) null;
        }
        if (this.field_C.text == null) {
          return "";
        }
        return this.field_C.text;
    }

    final void setAccountAndClearPassword(int param0, String param1) {
        EditableTextField var3 = null;
        String var4 = null;
        try {
          if (param0 >= -54) {
            field_E = (BitmapFont) null;
          }
          var3 = this.field_C;
          var4 = param1;
          var3.setText(false, var4, true);
          this.field_L.clearText((byte) 68);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pe.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onTextChanged(int param0, EditableTextField param1) {
        try {
          if (param0 <= 3) {
            this.getAccountIdentifier(127);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pe.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearLoginPanelStatics(byte param0) {
        field_J = null;
        field_E = null;
        field_M = null;
        field_H = null;
        if (param0 >= -105) {
          LoginPanel.updateTextureGammaTable((byte) -24, -0.6311276396635903);
        }
    }

    final static byte[] readPackedByteArray(int param0, int param1, byte[] param2, IsaacPacketBuffer param3) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var8 = Torquing.field_u;
        try {
          var4_int = param3.readBits(param1, -90);
          if (param0 <= 74) {
            field_J = (Sprite) null;
          }
          if (var4_int == 0) {
            return null;
          }
          if (param2 == null ||
            param2.length != var4_int) {
            param2 = new byte[var4_int];
          }
          var5 = param3.readBits(3, 78);
          var6 = (byte)param3.readBits(8, -93);
          if (var5 <= 0) {
            for (var7 = 0; var7 < var4_int; var7++) {
              param2[var7] = (byte)var6;
            }
          } else {
            for (var7 = 0; var4_int > var7; var7++) {
              param2[var7] = (byte)(param3.readBits(var5, -58) + var6);
            }
          }
          stackIn_18_0 = (byte[]) (param2);
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("pe.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    private final void submitLogin(byte param0) {
        if (PlayerBall.allowsEmptyCredentials(0) ||
          !(this.field_C.text.length() <= 0) &&
          !(0 >= this.field_L.text.length())) {
          AudioService.submitLoginFields(this.field_C.text, 122, this.field_L.text);
        }
        if (param0 < 120) {
          this.handleKey(99, (UiWidget) null, 'ﾠ', 63);
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        if (null != this.field_N) {
          TranslucentSpriteLayer.field_e.drawParagraph(this.field_N, param3 + this.x + 20, param2 + this.y + 15, -40 + this.width, this.height, 16777215, -1, 1, 0, TranslucentSpriteLayer.field_e.field_x);
        }
        if (param1 >= -7) {
          this.field_C = (EditableTextField) null;
        }
        if (null != this.field_D) {
          SoftwareRasterizer.drawHorizontalLine(param3 + 10, 134 + param2, -20 + this.width, 4210752);
        }
        super.drawWidget(param0, (byte) -98, param2, param3);
    }

    final static ContactImpulseSolver[] decodeStartupLogoMaterials(byte param0, IsaacPacketBuffer param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4_int = 0;
        ContactImpulseSolver[] var4 = null;
        int var6_int = 0;
        ContactImpulseSolver var6 = null;
        int var7 = 0;
        Object stackIn_3_0 = null;
        ContactImpulseSolver[] stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Torquing.field_u;
        try {
          var2_int = param1.readBits(8, -80);
          if (var2_int > 0) {
            stackIn_3_0 = null;
            return (ContactImpulseSolver[]) (stackIn_3_0);
          }
          var4_int = -80 / ((-20 - param0) / 36);
          var3 = param1.readBits(12, -73);
          var4 = new ContactImpulseSolver[var3];
          for (var5 = 0; var5 < var3; var5++) {
            if (IsaacPacketBuffer.readBooleanBit(param1, -103)) {
              var6 = new ContactImpulseSolver();
              param1.readBits(24, -59);
              param1.readBits(24, 55);
              var6.field_a = param1.readBits(24, -85);
              param1.readBits(9, -113);
              param1.readBits(12, -114);
              param1.readBits(12, 99);
              param1.readBits(12, 97);
              var4[var5] = var6;
            } else {
              var6_int = param1.readBits(AccountValidationSupport.signedBitLength(-1 + var5, 2), -64);
              var4[var5] = var4[var6_int];
            }
          }
          stackIn_11_0 = var4;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("pe.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final void onTextSubmitted(EditableTextField param0, byte param1) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 > -122) {
            this.field_F = false;
          }
          if (this.field_C == param0) {
            this.field_L.takeFocus((UiWidget) (this), false);
          }
          if (this.field_L == param0) {
            this.submitLogin((byte) 124);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("pe.I(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    public final void onWidgetActivated(byte param0, InteractiveWidget param1, int param2, int param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = Torquing.field_u;
        try {
          if (param0 > -85) {
            this.field_F = false;
          }
          if (param1 == this.field_K) {
            this.submitLogin((byte) 123);
          } else {
            if (param1 == this.field_D) {
              ViewportSizingController.openRegistrationPanel(11);
            } else {
              if (this.field_B == param1) {
                if (this.field_G) {
                  DraggableWidgetContainer.requestLoginPanelAction(2);
                } else {
                  if (!this.field_F) {
                    ColorCacheRow.queueContinueWithoutAccountAction((byte) -110);
                  } else {
                    VertexMesh.showGuestPlayConfirmation((byte) 105);
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_16_0 = var6;
          stackIn_16_1 = new StringBuilder().append("pe.NA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_M = "Discard";
        field_H = new char[128];
    }
}
