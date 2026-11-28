/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends DequeWidgetContainer implements WidgetActivationListener {
    private InteractiveWidget field_z;
    private InteractiveWidget field_A;
    static IntrusiveDeque field_B;
    private InteractiveWidget field_F;
    static int field_C;
    static String field_E;
    static int field_D;
    static volatile boolean field_H;

    final boolean handleKey(UiWidget param0, char param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param2 == 98) {
            stackIn_6_0 = this.focusPreviousChild((byte) -71, param0);
            return stackIn_6_0;
          }
          if (param2 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param0, 19755);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("k.E(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onWidgetActivated(byte param0, int param1, int param2, int param3, InteractiveWidget param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = Bounce.field_N;
        try {
          if (param0 < 6) {
            return;
          }
          if (this.field_A == param4) {
            DualLinkNodeHashTable.showBlankLoginPanel(0);
            return;
          }
          if (this.field_z == param4) {
            CipherPacketBuffer.openAccountRegistrationPanel(8);
            return;
          }
          if (this.field_F != param4) {
            return;
          }
          PcmResampler.showPostLoginMessageAndQueueMenuAction((byte) -10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("k.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.field_z = new InteractiveWidget(ResourceArchive.field_m, (WidgetEventListener) null);
        this.field_A = new InteractiveWidget(AccountServiceResult.field_e, (WidgetEventListener) null);
        this.field_F = new InteractiveWidget(LoginMenuResources.field_i, (WidgetEventListener) null);
        SpriteButtonStyle var1 = new SpriteButtonStyle();
        this.field_z.field_j = (WidgetRenderer) ((Object) var1);
        this.field_A.field_j = (WidgetRenderer) ((Object) var1);
        this.field_F.field_j = (WidgetRenderer) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = var3 - var2 >> 1;
        this.field_A.setBounds(30, 80, var4, -var3 + this.field_k >> 1, this.field_m - (48 + var2));
        this.field_F.setBounds(30, 80, var4, var4 + (this.field_k - var3 >> 1) + var2, -var2 - 48 + this.field_m);
        this.field_z.setBounds(30, 80, var3, this.field_k - var3 >> 1, -(2 * var2) + (-78 + this.field_m));
        this.field_A.field_n = (WidgetEventListener) (this);
        this.field_z.field_n = (WidgetEventListener) (this);
        this.field_z.field_q = ClientTypeLists.field_a;
        this.field_F.field_n = (WidgetEventListener) (this);
        this.field_F.field_q = KeyboardInputHandler.field_a;
        this.addChild(this.field_A, true);
        this.addChild(this.field_z, true);
        this.addChild(this.field_F, true);
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var5 = param3 + this.field_r;
        int var6 = param1 + this.field_i;
        if (param2 >= 33) {
          FrameTimer.field_a.drawParagraph(LinkTextStyle.field_d, 20 + var5, var6 + 20, this.field_k - 40, this.field_m - 50, 16777215, -1, 1, 0, FrameTimer.field_a.field_s);
          super.drawWidget(param0, param1, 50, param3);
          return;
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -81) {
          GuestPlayConfirmationForm.clearStaticReferences((byte) 88);
          field_B = null;
          field_E = null;
          return;
        }
        field_B = null;
        field_E = null;
    }

    static {
        field_B = new IntrusiveDeque();
        field_C = 0;
        field_E = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
        field_H = true;
    }
}
