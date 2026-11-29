/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends DequeWidgetContainer implements WidgetActivationListener {
    private InteractiveWidget field_y;
    private InteractiveWidget field_A;
    static long field_C;
    private InteractiveWidget field_z;
    static String field_B;

    public final void onWidgetActivated(InteractiveWidget param0, int param1, boolean param2, int param3, int param4) {
        RuntimeException var6 = null;
        int var7 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = StarCannon.field_A;
        try {
          if (param2) {
            return;
          }
          if (param0 == this.field_A) {
            NetworkGameClient.showDefaultLoginDialog(-1108);
            return;
          }
          if (param0 == this.field_y) {
            IncomingChatAndAccountDialog.showAccountRegistrationPanel(73);
            return;
          }
          if (this.field_z != param0) {
            return;
          }
          PasswordErrorAndFrameResources.showAccountConnectionProgress((byte) -64);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("db.E(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.field_y = new InteractiveWidget(ContentTransitionDialog.field_V, (WidgetEventListener) null);
        this.field_A = new InteractiveWidget(Bzip2State.field_v, (WidgetEventListener) null);
        this.field_z = new InteractiveWidget(LoginPanel.field_E, (WidgetEventListener) null);
        SpriteButtonRenderer var1 = new SpriteButtonRenderer();
        this.field_y.field_o = (WidgetRenderer) ((Object) var1);
        this.field_A.field_o = (WidgetRenderer) ((Object) var1);
        this.field_z.field_o = (WidgetRenderer) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = -var2 + var3 >> 1;
        this.field_A.setBounds(this.field_i - var3 >> 1, var4, (byte) 123, 30, -var2 + this.field_f - 48);
        this.field_z.setBounds(var4 + ((this.field_i - var3 >> 1) + var2), var4, (byte) 116, 30, -48 + this.field_f - var2);
        this.field_y.setBounds(this.field_i - var3 >> 1, var3, (byte) 127, 30, -(2 * var2) - 78 + this.field_f);
        this.field_A.field_g = (WidgetEventListener) (this);
        this.field_y.field_g = (WidgetEventListener) (this);
        this.field_z.field_g = (WidgetEventListener) (this);
        this.field_y.field_p = LoginAccountCreationResources.field_f;
        this.field_z.field_p = StrongCacheEntry.field_t;
        this.addChild(true, this.field_A);
        this.addChild(true, this.field_y);
        this.addChild(true, this.field_z);
    }

    final boolean handleKey(UiWidget param0, char param1, byte param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_5_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_5_0 = this.focusPreviousChild(-10, param0);
            return stackIn_5_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild((byte) -103, param0);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("db.EA(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        int var5 = param1 + this.field_s;
        int var6 = this.field_j + param3;
        LogoMeshAndSoftwareDrawing.field_c.drawParagraph(SignupAndLowGraphicsResources.field_c, 20 + var5, var6 + 20, -40 + this.field_i, this.field_f - 50, 16777215, -1, 1, 0, LogoMeshAndSoftwareDrawing.field_c.field_p);
        super.drawWidget(param0, param1, param2, param3);
    }

    public static void clearStaticReferences(int param0) {
        field_B = null;
        if (param0 >= -91) {
          field_B = (String) null;
        }
    }

    static {
        field_B = "Change display name";
    }
}
