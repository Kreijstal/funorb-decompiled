/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginMethodPreference {
    private String field_b;
    static int[] field_d;
    static QuickChatParameterType field_a;
    static String field_e;
    static IntrusiveDeque field_g;
    static ProgressMessageDialog field_h;
    static int field_c;
    static int field_f;

    final void rememberLoginMethod(java.applet.Applet param0, int param1) {
        try {
          if (param1 != 447616545) {
            this.toString();
          }
          DefaultTextWidgetRenderer.writeBrowserCookie("jagex-last-login-method", param1 - 447616669, this.field_b, 31536000L, param0);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "sj.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final boolean matchesLoginMethodToken(int param0, String param1) {
        RuntimeException var3 = null;
        String var4 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 2) {
            var4 = (String) null;
            LoginMethodPreference.submitLoginFields((String) null, 17, (String) null);
          }
          stackIn_3_0 = this.field_b.equals(param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("sj.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void resetStaticState(byte param0) {
        field_h = null;
        field_d = null;
        field_g = null;
        field_e = null;
        if (param0 <= 10) {
          field_f = 60;
        }
        field_a = null;
    }

    LoginMethodPreference(String param0) {
        try {
          this.field_b = param0;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "sj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static int findNoticeOptionAtPoint(int param0, byte param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_10_0 = 0;
        int stackIn_16_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var8 = MinerDisturbance.field_ab;
        try {
          var3_int = 0;
          var4 = DelimitedTextField.field_p;
          while (var3_int < MarkerSlider.field_K.length) {
            var5 = IsaacRandom.field_m[var3_int];
            if (0 <= var5) {
              var6 = PlaceBouldersEditorTool.measureMenuRowText(MarkerSlider.field_K[var3_int], true, -15388);
              var7 = -(var6 >> 1) + PlaceRockEditorTool.field_e;
              var4 = var4 + SpriteState.field_z;
              if (InteractiveWidget.isPointInsideRectangle(103, var4, RasterTargetSnapshot.field_u + (OutgoingGamePacketState.field_d << 1), var7 - FillWaterEditorTool.field_a, param0, (FillWaterEditorTool.field_a << 1) + var6, param2)) {
                stackIn_10_0 = var5;
                return stackIn_10_0;
              }
              var4 = var4 + (RasterTargetSnapshot.field_u + (SpriteState.field_z + (OutgoingGamePacketState.field_d << 1)));
            } else {
              var4 = var4 + CrossfadingMidiPcmStream.field_z;
            }
            var3_int++;
          }
          if (param1 <= 123) {
            LoginMethodPreference.findNoticeOptionAtPoint(-11, (byte) 112, -37);
          }
          stackIn_16_0 = -1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var3), "sj.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void submitLoginFields(String param0, int param1, String param2) {
        try {
          if (param1 != 19260) {
            field_g = (IntrusiveDeque) null;
          }
          MatchingFieldValidator.stageCredentialsAndShowLoginProgress(param0, param2, param1 - 19380, false);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "sj.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new QuickChatParameterType(10, 2, 2, 0);
        field_e = "This password contains your email address, and would be easy to guess";
        field_g = new IntrusiveDeque();
        field_f = 0;
    }
}
