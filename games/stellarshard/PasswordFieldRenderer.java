/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordFieldRenderer extends TextFieldRenderer {
    static QuickChatParameterType field_u;
    static PlatformTaskDispatcher field_v;
    static int field_w;
    static String field_x;

    final static void discardCountryListResponse(int param0, String param1) {
        try {
          if (param0 != 7110) {
            String var3 = (String) null;
            PasswordFieldRenderer.discardCountryListResponse(-21, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "il.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    PasswordFieldRenderer(int param0) {
        this(WidgetStyleProperties.field_V, param0);
    }

    final String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 0) {
            stackIn_4_0 = LoginPanel.repeatCharacter(124, '*', param0.field_m.length());
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("il.JA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    private PasswordFieldRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    final static boolean canAttemptLogin(int param0) {
        if (param0 != 32525) {
          field_x = (String) null;
          if (RankingRequestState.field_d < 10) {
            return false;
          }
          if (!OverlayUiTheme.field_a) {
            return !ClientClock.isGameSessionConnected(12871) ? true : false;
          }
          return false;
        }
        if (RankingRequestState.field_d < 10) {
          return false;
        }
        if (!OverlayUiTheme.field_a) {
          return !ClientClock.isGameSessionConnected(12871) ? true : false;
        }
        return false;
    }

    public static void resetStaticState(int param0) {
        if (param0 == -5758) {
          field_x = null;
          field_u = null;
          field_v = null;
          return;
        }
        field_w = -104;
        field_x = null;
        field_u = null;
        field_v = null;
    }

    static {
        field_u = new QuickChatParameterType(2, 4, 4, 0);
        field_x = "Quit";
    }
}
