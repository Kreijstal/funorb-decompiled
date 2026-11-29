/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModalDialogHost extends SingleChildWidgetContainer {
    private IntrusiveDeque field_C;
    static Sprite[] field_D;
    static String field_E;
    static int[] field_I;
    static ProgressMessageDialog field_G;
    static byte[][] field_H;
    static int[] field_B;
    static int field_F;
    static String field_A;

    final void snapAndPruneDialogs(int param0) {
        int var4 = stellarshard.field_B;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        if (param0 != -21535) {
          field_H = (byte[][]) null;
        }
        ModalDialog var3 = (ModalDialog) (var2.first((byte) 115));
        while (var3 != null) {
          if (var3.snapDialogAnimation(103)) {
            var3.unlink(20);
          }
          var3 = (ModalDialog) (var2.next(true));
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_I = null;
        field_E = null;
        field_H = (byte[][]) null;
        field_B = null;
        field_D = null;
        field_G = null;
        if (param0 < 21) {
          ModalDialogHost.clearStaticReferences((byte) -109);
        }
        field_A = null;
    }

    final void advanceDialogs(byte param0) {
        int var4 = stellarshard.field_B;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        if (param0 >= -126) {
          this.getTopOpenDialog((byte) -45);
        }
        ModalDialog var3 = (ModalDialog) (var2.first((byte) 119));
        while (var3 != null) {
          if (var3.advanceDialogAnimation(true)) {
            var3.unlink(20);
          }
          var3 = (ModalDialog) (var2.next(true));
        }
        this.field_y = (UiWidget) ((Object) this.getTopOpenDialog((byte) -97));
    }

    final void closeAllDialogs(byte param0) {
        int var4 = stellarshard.field_B;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        ModalDialog var3 = (ModalDialog) (var2.first((byte) 124));
        while (var3 != null) {
          var3.field_G = false;
          var3 = (ModalDialog) (var2.next(true));
        }
        this.field_y = null;
        if (param0 <= 7) {
          this.closeAllDialogs((byte) 100);
        }
    }

    final void showDialog(byte param0, UiWidget param1) {
        ModalDialog var4 = null;
        try {
          if (!(param1 instanceof ModalDialog)) {
            throw new IllegalArgumentException();
          }
          int var3_int = 32 / ((-36 - param0) / 50);
          var4 = (ModalDialog) (param1);
          this.field_C.addFirst(-1, var4);
          var4.field_G = true;
          var4.takeFocus(-2147483648, (UiWidget) (this));
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ei.K(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        int var7 = stellarshard.field_B;
        if (this.field_u != null) {
          this.field_u.paintWidget(true, param3, param2, (UiWidget) (this), param1 + 4606);
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.field_C);
        if (param1 != -57) {
          return;
        }
        UiWidget var6 = (UiWidget) (var5.last((byte) -87));
        while (var6 != null) {
          var6.drawWidget(param0, (byte) -57, param2 + this.field_k, this.field_w + param3);
          var6 = (UiWidget) (var5.previous(90));
        }
    }

    final UiWidget getFocusedChild(int param0) {
        IntrusiveDequeCursor var2;
        ModalDialog var3;
        int var4;
        var4 = stellarshard.field_B;
        if (param0 != 257) {
          field_E = (String) null;
        }
        var2 = new IntrusiveDequeCursor(this.field_C);
        var3 = (ModalDialog) (var2.first((byte) 115));
        while (var3 != null) {
          if (var3.field_G) {
            return var3.getFocusedChild((byte) -45);
          }
          var3 = (ModalDialog) (var2.next(true));
        }
        return null;
    }

    final ModalDialog getTopOpenDialog(byte param0) {
        int var4 = stellarshard.field_B;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_C);
        ModalDialog var3 = (ModalDialog) (var2.first((byte) 116));
        while (var3 != null) {
          if (var3.field_G) {
            return var3;
          }
          var3 = (ModalDialog) (var2.next(true));
        }
        if (param0 <= -91) {
          return null;
        }
        CharSequence[] var5 = (CharSequence[]) null;
        ModalDialogHost.joinCharSequences((CharSequence[]) null, (byte) 55);
        return null;
    }

    final static String joinCharSequences(CharSequence[] param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 114 % ((param1 - 64) / 58);
          stackIn_1_0 = AccountNameAvailabilityValidator.joinTextRange((byte) -50, param0, 0, param0.length);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("ei.S(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    public ModalDialogHost() {
        super(0, 0, AccountServiceResult.field_b, DialogMessagePane.field_F, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_C = new IntrusiveDeque();
    }

    static {
        int var0 = 0;
        field_E = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_H = new byte[250][];
        field_B = new int[256];
        field_I = new int[256];
        for (var0 = 0; field_B.length > var0; var0++) {
          field_B[var0] = 65793 * var0;
          field_I[var0] = var0 * 257;
        }
        field_A = "Tri gun";
    }
}
