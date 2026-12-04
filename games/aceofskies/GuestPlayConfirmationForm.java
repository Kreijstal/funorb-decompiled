/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends DequeWidgetContainer implements WidgetActivationListener {
    static String field_t;
    private InteractiveWidget field_v;
    static int[] field_w;
    private InteractiveWidget field_x;
    private InteractiveWidget field_u;

    public static void clearStaticReferences(byte param0) {
        int var1 = -30 / ((16 - param0) / 51);
        field_w = null;
        field_t = null;
    }

    final static boolean readBitFlag(int param0, CipherPacketBuffer param1) {
        String stackIn_7_2 = null;
        try {
          int var2_int = 110 / ((param0 - 9) / 54);
          boolean stackIn_3_0 = (param1.readBits((byte) 88, 1) == 1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("tn.W(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        int var5 = this.field_p + param3;
        int var6 = this.field_h + param2;
        DialogFontAndRenderState.field_b.drawParagraph(HardwareOpenGlRenderer.field_Mc, 20 + var5, var6 + 20, -40 + this.field_q, -50 + this.field_n, 16777215, -1, 1, 0, DialogFontAndRenderState.field_b.maxAscent);
        if (param0 <= 64) {
          this.drawWidget((byte) 126, -69, -35, 122);
        }
        super.drawWidget((byte) 110, param1, param2, param3);
    }

    final boolean handleKey(int param0, int param1, char param2, UiWidget param3) {
        String stackIn_15_2 = null;
        try {
          if (super.handleKey(33, param1, param2, param3)) {
            return true;
          }
          int var5_int = 103 % ((-53 - param0) / 33);
          if (98 == param1) {
            boolean stackIn_6_0 = this.focusPreviousChild(param3, -108);
            return stackIn_6_0;
          }
          if (99 != param1) {
            return false;
          }
          boolean stackIn_9_0 = this.focusNextChild(80, param3);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          RuntimeException stackIn_14_0 = var5;
          StringBuilder stackIn_14_1 = new StringBuilder().append("tn.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static boolean decodeArchivedSpriteSheet(ResourceArchive param0, byte param1, int param2, int param3) {
        String stackIn_11_2 = null;
        try {
          byte[] var6 = param0.getFile(param3, -10470, param2);
          byte[] var4 = var6;
          if (param1 != -127) {
            CipherPacketBuffer var5 = (CipherPacketBuffer) null;
            GuestPlayConfirmationForm.readBitFlag(-9, (CipherPacketBuffer) null);
          }
          if (var6 == null) {
            return false;
          }
          QuickChatPhraseDefinition.decodeIndexedSpriteSheet(var6, param1 + 7275);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var4_ref;
          StringBuilder stackIn_10_1 = new StringBuilder().append("tn.BA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, boolean param2) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!param2) {
          return (Sprite) null;
        }
        Sprite var6 = new Sprite(param1, param1);
        Sprite var3 = var6;
        for (int var4 = 0; var4 < var3.pixels.length; var4++) {
          var6.pixels[var4] = param0;
        }
        return var3;
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.field_u = new InteractiveWidget(SteeringMode.field_b, (WidgetEventListener) null);
        this.field_v = new InteractiveWidget(Aircraft.field_s, (WidgetEventListener) null);
        this.field_x = new InteractiveWidget(PowerIconSpriteDataState.field_a, (WidgetEventListener) null);
        FramedButtonPainter var1 = new FramedButtonPainter();
        this.field_u.field_e = (WidgetRenderer) ((Object) var1);
        this.field_v.field_e = (WidgetRenderer) ((Object) var1);
        this.field_x.field_e = (WidgetRenderer) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = var3 - var2 >> 1;
        this.field_v.setBounds(30, -var3 + this.field_q >> 1, -48 + (this.field_n - var2), var4, (byte) 127);
        this.field_x.setBounds(30, var4 + (-var3 + this.field_q >> 1) + var2, -var2 - 48 + this.field_n, var4, (byte) 123);
        this.field_u.setBounds(30, this.field_q - var3 >> 1, -(var2 * 2) + (-78 + this.field_n), var3, (byte) 126);
        this.field_v.field_o = (WidgetEventListener) (this);
        this.field_u.field_o = (WidgetEventListener) (this);
        this.field_x.field_o = (WidgetEventListener) (this);
        this.field_u.field_k = ContactListEntry.field_db;
        this.field_x.field_k = GuestPlayPromptState.field_c;
        this.addChild(this.field_v, 1);
        this.addChild(this.field_u, 1);
        this.addChild(this.field_x, 1);
    }

    final static void showLoginDialogWithPrefilledFields(int param0, boolean param1, String param2, String param3) {
        try {
          ContactUpdatesAndLoginState.field_a = param3;
          ImageProducerRasterBuffer.field_i = param2;
          OpenGlBuffer.showLoginProgressDialog(AffineTransform3D.field_o, param1, (byte) -101);
          if (param0 != 1) {
            field_w = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "tn.CA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public final void onWidgetActivated(int param0, InteractiveWidget param1, int param2, int param3, byte param4) {
        String stackIn_11_2 = null;
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var6_int = 77 % ((param4 + 27) / 61);
          if (param1 == this.field_v) {
            OpenGlBuffer.showEmptyLoginPanel(4754);
          } else if (this.field_u == param1) {
            OpenGlRenderbuffer.showRegistrationPanel((byte) 96);
          } else if (param1 == this.field_x) {
            FixedPointOrientationSupport.showLoadingPanel(111);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_10_0 = var6;
          StringBuilder stackIn_10_1 = new StringBuilder().append("tn.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_w = new int[1];
    }
}
