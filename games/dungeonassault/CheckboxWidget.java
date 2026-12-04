/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxWidget extends InteractiveWidget {
    static String[] field_J;
    static String field_M;
    static int field_N;
    static DungeonTooltip field_O;
    static int field_L;
    static String field_K;
    static String field_I;

    CheckboxWidget(String param0, WidgetEventListener param1, boolean param2) {
        this(param0, param1);
        try {
          this.field_E = param2 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "rb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static int[] buildColorRamp(int param0, int param1, int param2) {
        int var4 = 0;
        int[] var5 = new int[param2];
        int[] var3 = var5;
        for (var4 = 0; var4 < 64; var4++) {
          var5[var4] = RaiderSelectionWidget.blendRgbColors((byte) 101, param0, var4 << 2, param1);
        }
        return var5;
    }

    final static RgbSprite createColoredSpriteOutline(int param0, RgbSprite param1, int param2, byte param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        RgbSprite var7 = null;
        RgbSprite stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5Lifetime1;
        var6 = DungeonAssault.field_K;
        try {
          var7 = new RgbSprite(param1.field_y + param0 * 2, param1.field_v + param0 * 2);
          NormalMappedRenderTargetStack.pushColorRenderTarget(var7);
          for (var5 = 0; var5 < param0; var5++) {
            param1.drawSilhouette(-param1.field_w + param0, param0 - param1.field_A, param2);
            SoftwareRasterizer.blurRectangle(1, 1, 0, 0, var7.field_y, var7.field_v);
          }
          param1.drawSilhouette(param0 - param1.field_w, -param1.field_A + param0, 0);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          var7.field_A = param1.field_A - param0;
          var7.field_w = param1.field_w - param0;
          var5Lifetime1 = 64 / ((34 - param3) / 42);
          stackIn_5_0 = var7;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("rb.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_O = null;
        if (param0 != 4935) {
          CheckboxWidget.clearDeclaredStaticReferences(39);
        }
        field_I = null;
        field_J = null;
        field_M = null;
        field_K = null;
    }

    final static int measureSelectedFontTextWidth(byte param0, boolean param1, String param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_4_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 91) {
            var4 = (String) null;
            CheckboxWidget.measureSelectedFontTextWidthWithIntGuard(-6, true, (String) null);
          }
          if (param1) {
            stackIn_6_0 = ClientSoundAndTextSupport.field_a.stringWidth(param2);
            return stackIn_6_0;
          }
          stackIn_4_0 = IncomingGamePacketState.field_e.stringWidth(param2);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("rb.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    private CheckboxWidget(String param0, WidgetEventListener param1) {
        this(param0, LoginCredentials.field_a.field_o, param1);
        try {
          this.field_o = LoginCredentials.field_a.field_q;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "rb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private CheckboxWidget(String param0, WidgetRenderer param1, WidgetEventListener param2) {
        super(param0, param1, param2);
        try {
          this.field_o = LoginCredentials.field_a.field_q;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "rb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final void activateFromInput(int param0, int param1, int param2, int param3) {
        this.field_E = !this.field_E ? true : false;
        super.activateFromInput(param0, param1, param2, param3);
    }

    static {
        field_J = new String[]{"Rank", "Name", "Renown", "Last Raided"};
        field_N = -1;
        field_K = "The attack of this monster is lethal.";
        field_L = 0;
        field_I = "<col=8B1717>Disarm</col>";
        field_M = "Defences: ";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static int measureSelectedFontTextWidthWithIntGuard(int param0, boolean param1, String param2) {
        RuntimeException var3 = null;
        String var4 = null;
        int stackIn_4_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 91) {
            var4 = (String) null;
            CheckboxWidget.measureSelectedFontTextWidthWithIntGuard(-6, true, (String) null);
          }
          if (param1) {
            stackIn_6_0 = ClientSoundAndTextSupport.field_a.stringWidth(param2);
            return stackIn_6_0;
          }
          stackIn_4_0 = IncomingGamePacketState.field_e.stringWidth(param2);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("rb.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }
}
