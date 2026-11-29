/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModalDialogHost extends SingleChildWidgetContainer {
    static LobbyWidget field_T;
    static String field_P;
    private IntrusiveDeque field_N;
    static int field_S;
    static String field_U;
    static String field_Q;
    static String[] field_R;
    static String field_O;
    static int field_W;
    static boolean field_V;

    final ModalDialog getTopOpenDialog(int param0) {
        IntrusiveDequeIterator var2;
        ModalDialog var3;
        int var4;
        int var5;
        var5 = Chess.field_G;
        var2 = new IntrusiveDequeIterator(this.field_N);
        var3 = (ModalDialog) (var2.beginBackward(-20229));
        var4 = 115 / ((param0 + 77) / 42);
        while (var3 != null) {
          if (var3.field_P) {
            return var3;
          }
          var3 = (ModalDialog) (var2.nextBackward(8922));
        }
        return null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = Chess.field_G;
        if (this.field_n != null) {
          this.field_n.paintWidget((byte) 66, param3, param0, true, (UiWidget) (this));
        }
        IntrusiveDequeIterator var5 = new IntrusiveDequeIterator(this.field_N);
        if (param2 >= -80) {
          this.getFocusedChild(55);
        }
        UiWidget var6 = (UiWidget) (var5.beginForward((byte) 121));
        while (var6 != null) {
          var6.drawWidget(param0 + this.field_r, param1, -95, this.field_u + param3);
          var6 = (UiWidget) (var5.nextForward((byte) -121));
        }
    }

    final void closeAllDialogs(int param0) {
        int var4 = Chess.field_G;
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_N);
        if (param0 != 0) {
          this.getFocusedChild(-52);
        }
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(-20229));
        while (var3 != null) {
          var3.field_P = false;
          var3 = (ModalDialog) (var2.nextBackward(8922));
        }
        this.field_M = null;
    }

    final void showDialog(UiWidget param0, byte param1) {
        if (!(param0 instanceof ModalDialog)) {
          throw new IllegalArgumentException();
        }
        ModalDialog var3 = (ModalDialog) (param0);
        this.field_N.addLast(var3, 91);
        var3.field_P = true;
        if (param1 >= -8) {
          return;
        }
        try {
          var3.takeFocus(0, (UiWidget) (this));
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fm.Q(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void snapAndPruneDialogs(int param0) {
        int var4 = Chess.field_G;
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_N);
        ModalDialog var3 = (ModalDialog) (var2.beginBackward(-20229));
        while (var3 != null) {
          if (var3.snapDialogAnimation(param0 - 10812)) {
            var3.unlink(-2193);
          }
          var3 = (ModalDialog) (var2.nextBackward(8922));
        }
        if (param0 != 10907) {
          this.closeAllDialogs(35);
        }
    }

    public ModalDialogHost() {
        super(0, 0, PasswordFieldRenderer.field_I, DialogMessagePane.field_O, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_N = new IntrusiveDeque();
    }

    final UiWidget getFocusedChild(int param0) {
        IntrusiveDequeIterator var2;
        ModalDialog var3;
        int var4;
        var4 = Chess.field_G;
        var2 = new IntrusiveDequeIterator(this.field_N);
        var3 = (ModalDialog) (var2.beginBackward(-20229));
        if (param0 != 0) {
          return (UiWidget) null;
        }
        while (var3 != null) {
          if (var3.field_P) {
            return var3.getFocusedChild((byte) 19);
          }
          var3 = (ModalDialog) (var2.nextBackward(param0 ^ 8922));
        }
        return null;
    }

    final void advanceDialogs(byte param0) {
        int var5 = Chess.field_G;
        int var3 = -125 / ((-55 - param0) / 55);
        IntrusiveDequeIterator var2 = new IntrusiveDequeIterator(this.field_N);
        ModalDialog var4 = (ModalDialog) (var2.beginBackward(-20229));
        while (var4 != null) {
          if (var4.advanceDialogAnimation((byte) -73)) {
            var4.unlink(-2193);
          }
          var4 = (ModalDialog) (var2.nextBackward(8922));
        }
        this.field_M = (UiWidget) ((Object) this.getTopOpenDialog(-122));
    }

    final static void collapseChildWidgetHeights(LobbyWidget param0, int param1) {
        LobbyWidget var4 = null;
        LobbyWidget var2 = null;
        int var3 = Chess.field_G;
        LobbyWidget var2Lifetime1;
        if (param1 >= -59) {
          return;
        }
        try {
          var4 = (LobbyWidget) (param0.field_I.beginBackward(-18110));
          var2 = var4;
          while (var4 != null) {
            var4.field_pb = 0;
            var4.field_vb = 0;
            var4.field_N = 0;
            var4.field_V = 0;
            var4 = (LobbyWidget) (param0.field_I.nextBackward((byte) -102));
            var2Lifetime1 = var4;
          }
          param0.field_N = 0;
          param0.field_vb = 0;
          param0.field_pb = 0;
          param0.field_V = 0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fm.P(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_T = null;
        field_O = null;
        field_R = null;
        int var1 = 117 / ((-73 - param0) / 38);
        field_P = null;
        field_Q = null;
        field_U = null;
    }

    static {
        field_U = "Show chat (1 unread message)";
        field_P = "Type your age in years";
        field_S = -1;
        field_Q = "On";
        field_O = "%W";
    }
}
