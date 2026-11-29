/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledWidgetContainer extends SingleChildWidgetContainer {
    private int field_L;
    private BitmapFont field_M;
    static String field_H;
    static String field_F;
    static int field_D;
    private int field_G;
    private String field_J;
    private boolean field_E;
    private int field_I;

    final String getTooltipText(byte param0) {
        int var2 = this.field_v.field_g ? 1 : 0;
        this.field_v.field_g = this.field_g;
        String var3 = this.field_v.getTooltipText(param0);
        this.field_v.field_g = var2 != 0 ? true : false;
        return var3;
    }

    LabeledWidgetContainer(int param0, int param1, int param2, int param3, UiWidget param4, boolean param5, int param6, int param7, BitmapFont param8, int param9, String param10) {
        super(param0, param1, param2, param3, (WidgetRenderer) null, (WidgetEventListener) null);
        boolean stackIn_4_1 = false;
        int stackIn_10_0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var12_int = 0;
        RuntimeException var12 = null;
        int var13 = 0;
        int var14 = 0;
        try {
          this.field_M = param8;
          this.field_J = param10;
          stackIn_4_1 = (param5);
          this.field_E = stackIn_4_1;
          this.field_v = param4;
          this.field_I = param7;
          this.field_L = param6;
          this.field_G = param9;
          var12_int = this.field_L - this.field_I;
          var13 = this.field_M.textHeight(param10, var12_int, this.field_M.field_C) + 2 * this.field_I;
          if (var13 > param3) {
            this.setBounds(var13, 13361, param0, param2, param1);
          } else {
            var13 = param3;
          }
          if (this.field_E) {
            stackIn_10_0 = 0;
          } else {
            stackIn_10_0 = this.field_I * 2 + this.field_L;
          }
          var14 = stackIn_10_0;
          this.field_v.setBounds(-(2 * this.field_I) + param3, 13361, var14, -this.field_L + param2 - this.field_I * 3, this.field_I + (-param3 + var13 >> 1));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12 = decompiledCaughtException;
          stackIn_14_0 = var12;
          stackIn_14_1 = new StringBuilder().append("mh.<init>(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final static void queueIntegerRecordUpdate(PendingGameProgressWrite param0, int param1, int param2) {
        try {
          NetworkArchiveRequest.field_s.addFirst(-8212, param0);
          ClientClockAndRandomSupport.writeIntegerRecordUpdate((byte) -111, param0, param2);
          if (param1 != 0) {
            field_H = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "mh.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        int var7 = 0;
        int var5 = this.field_r + param3;
        int var6 = this.field_e + param2;
        super.drawWidget(param0, param1, param2, param3);
        if (param1 == 0) {
          var7 = !this.field_E ? 0 : -(this.field_I * 2) + this.field_l - this.field_L;
          this.field_M.drawParagraph(this.field_J, this.field_I + var5 + var7, var6 + this.field_I, -this.field_I + this.field_L, this.field_p - this.field_I * 2, this.field_G, -1, this.field_E ? 0 : 2, 1, this.field_M.field_C);
          return;
        }
    }

    final static void subtractVectorInPlace(float[] param0, byte param1, float[] param2) {
        if (param1 >= -124) {
          return;
        }
        try {
          param0[1] = param0[1] - param2[1];
          param0[0] = param0[0] - param2[0];
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "mh.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void attachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.setFocusTraversalKeysEnabled(false);
          if (param0 > -54) {
            java.awt.Component var3 = (java.awt.Component) null;
            LabeledWidgetContainer.attachKeyboardListeners(48, (java.awt.Component) null);
          }
          param1.addKeyListener(TextFieldValidator.field_k);
          param1.addFocusListener(TextFieldValidator.field_k);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "mh.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_F = null;
        int var1 = 46 % ((55 - param0) / 40);
        field_H = null;
    }

    static {
        field_H = "Please enter your age in years";
    }
}
