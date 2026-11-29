/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModalDialogHost extends SingleChildWidgetContainer {
    static java.awt.Color field_H;
    private IntrusiveDeque field_B;
    static String field_G;
    static String field_C;
    static GameConnectionPhase field_E;
    static int[] field_I;

    final void advanceDialogs(int param0) {
        int var5 = OrbDefence.field_D ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        int var4 = -70 / ((param0 - 85) / 32);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(27935));
        while (var3 != null) {
          if (var3.advanceDialogAnimation(false)) {
            var3.unlink(57);
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        this.field_y = (UiWidget) ((Object) this.getTopOpenDialog(3469));
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        field_I = null;
        field_E = null;
        field_C = null;
        if (param0 > -18) {
          field_H = (java.awt.Color) null;
        }
        field_H = null;
        field_G = null;
    }

    final UiWidget getFocusedChild(boolean param0) {
        int var4 = OrbDefence.field_D ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(27935));
        while (var3 != null) {
          if (var3.field_A) {
            return var3.getFocusedChild((byte) -109);
          }
          var3 = (ModalDialog) (var2.nextBackward(!param0 ? true : false));
        }
        if (!param0) {
          return null;
        }
        field_I = (int[]) null;
        return null;
    }

    final void closeAllDialogs(int param0) {
        int var4 = OrbDefence.field_D ? 1 : 0;
        if (param0 != 7920) {
          this.field_B = (IntrusiveDeque) null;
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(27935));
        while (var3 != null) {
          var3.field_A = false;
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        this.field_y = null;
    }

    final ModalDialog getTopOpenDialog(int param0) {
        int var4 = OrbDefence.field_D ? 1 : 0;
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(param0 + 24466));
        while (var3 != null) {
          if (var3.field_A) {
            return var3;
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
        if (param0 == 3469) {
          return null;
        }
        CharSequence var5 = (CharSequence) null;
        ModalDialogHost.hashCp1252Text((byte) -126, (CharSequence) null);
        return null;
    }

    public ModalDialogHost() {
        super(0, 0, TextLineMetrics.field_a, AppletSessionCookieSupport.field_d, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_B = new IntrusiveDeque();
    }

    final void snapAndPruneDialogs(int param0) {
        int var4 = OrbDefence.field_D ? 1 : 0;
        if (param0 > -5) {
          this.advanceDialogs(-56);
        }
        IntrusiveDequeCursor var2 = new IntrusiveDequeCursor(this.field_B);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(27935));
        while (var3 != null) {
          if (var3.snapDialogAnimation(194)) {
            var3.unlink(57);
          }
          var3 = (ModalDialog) (var2.nextBackward(true));
        }
    }

    final static boolean isAccountNameSeparator(char param0, int param1) {
        boolean stackIn_9_0 = false;
        if (param1 != -46) {
          field_H = (java.awt.Color) null;
        }
        stackIn_9_0 = (param0 == 160) || (param0 == 32) || (param0 == 95) || (param0 == 45);
        return stackIn_9_0;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = OrbDefence.field_D ? 1 : 0;
        if (null != this.field_j) {
          this.field_j.paintWidget(param0, param3, (UiWidget) (this), param2 - 1052969, true);
        }
        IntrusiveDequeCursor var5 = new IntrusiveDequeCursor(this.field_B);
        UiWidget var6 = (UiWidget) (var5.beginForward(param2 ^ -1040926));
        if (param2 != 1048575) {
          UiWidget var8 = (UiWidget) null;
          this.showDialog((byte) -95, (UiWidget) null);
        }
        while (var6 != null) {
          var6.drawWidget(param0 + this.field_n, param1, param2 ^ 0, param3 + this.field_s);
          var6 = (UiWidget) (var5.nextForward((byte) -84));
        }
    }

    final void showDialog(byte param0, UiWidget param1) {
        ModalDialog var3 = null;
        CharSequence var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (!(param1 instanceof ModalDialog)) {
            throw new IllegalArgumentException();
          }
          var3 = (ModalDialog) (param1);
          this.field_B.addFirst(var3, 9);
          var3.field_A = true;
          var3.takeFocus(-81, (UiWidget) (this));
          if (param0 != 74) {
            var4 = (CharSequence) null;
            ModalDialogHost.hashCp1252Text((byte) 48, (CharSequence) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("sk.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static int hashCp1252Text(byte param0, CharSequence param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var5 = 0;
        CharSequence var6 = null;
        int stackIn_7_0 = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param0 != 76) {
            var6 = (CharSequence) null;
            ModalDialogHost.hashCp1252Text((byte) 9, (CharSequence) null);
          }
          var2_int = param1.length();
          var3 = 0;
          for (var4 = 0; var4 < var2_int; var4++) {
            var3 = -var3 + (var3 << 5) + ValidatedTextField.encodeCp1252Character(-109, param1.charAt(var4));
          }
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("sk.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    static {
        field_C = "Continue";
        field_H = new java.awt.Color(10040319);
        field_E = new GameConnectionPhase();
        field_I = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647, -1};
    }
}
