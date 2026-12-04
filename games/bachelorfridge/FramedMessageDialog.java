/*
 * Decompiled by CFR-JS 0.4.0.
 */
class FramedMessageDialog {
    int field_f;
    int field_g;
    int field_c;
    String field_b;
    UiComponent field_a;
    int field_d;
    private UiComponent field_e;

    final static void initializeLowercaseCatalogLookup(int param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = BachelorFridge.field_y;
        try {
          VerticalScrollbar.field_zb = new IntrusiveNodeHashTable(param0);
          for (var1_int = 0; var1_int < FloatingNotice.field_f.length; var1_int++) {
            VerticalScrollbar.field_zb.put((long)FloatingNotice.field_f[var1_int].toLowerCase().hashCode(), (byte) 104, new IntegerValueNode(var1_int));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "lg.J(" + param0 + ')');
        }
    }

    final void addDialogButton(String param0, int param1, int param2, int param3, int param4, int param5) {
        UiComponent var7 = null;
        if (param2 != -4586) {
          return;
        }
        try {
          var7 = new UiComponent(param0, this.field_e, param5, param4, param3, param1, param0);
          this.field_a.addChildComponent(-1, var7);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lg.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void initializeCatalogCategoryIndex(int param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = BachelorFridge.field_y;
        try {
          DualLinkNode.field_f = new IntrusiveNodeHashTable(64);
          if (param0 >= -10) {
            FramedMessageDialog.initializeLowercaseCatalogLookup(56);
          }
          for (var1_int = 0; FridgeRouteNode.field_i.length > var1_int; var1_int++) {
            DualLinkNode.field_f.put((long)FridgeRouteNode.field_i[var1_int].toLowerCase().hashCode(), (byte) -102, new IntegerValueNode(var1_int));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "lg.K(" + param0 + ')');
        }
    }

    final static void switchClientScreenMode(boolean param0, int param1, boolean param2) {
        MatchingFieldValidator.selectClientScreen(2, param1, ClientModeAndKeyboardState.field_m, param2);
        if (!param0) {
          return;
        }
    }

    final int pollDialogButtonIndex(int param0) {
        int var4 = BachelorFridge.field_y;
        this.field_a.updateComponentTreeInput(19842, true);
        UiComponent var2 = (UiComponent) (this.field_a.children.beginForward((byte) 90));
        int var3 = param0;
        while (var2 != null) {
          var2.updateComponentTreeInput(param0 ^ 19842, true);
          if (1 == var2.field_R) {
            return var3;
          }
          var2 = (UiComponent) (this.field_a.children.nextForward(0));
          var3++;
        }
        return -1;
    }

    FramedMessageDialog(int param0, int param1, int param2, int param3, int param4, String param5) {
        try {
          this.field_c = param3;
          this.field_f = param1;
          this.field_d = param2;
          this.field_g = param0;
          this.field_e = FridgeRouteNode.createStyledWidget(13558251, 13558251, 13558251, (byte) -119, TileCaptureFlash.field_g, 13558251, 1118481, 13558251);
          this.field_e.field_N = 1;
          this.field_e.field_eb = WidgetStyle.field_w;
          this.field_e.field_db = BattleState.field_I;
          this.field_b = param5;
          this.field_e.field_A = RageSpecial.field_p;
          this.field_a = new UiComponent();
          this.field_a.setBounds(this.field_c >> 2, 31407, this.field_d, this.field_g, -(this.field_c >> 2) + this.field_f + this.field_c);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "lg.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
