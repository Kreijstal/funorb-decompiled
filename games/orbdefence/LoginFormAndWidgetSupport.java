/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginFormAndWidgetSupport {
    static int[] field_a;
    static String[] field_b;
    static byte[][] field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 != 1) {
          return;
        }
        field_c = (byte[][]) null;
        field_a = null;
    }

    final static RgbSprite[] buildSolidWidgetFrame(int param0, int param1, int param2, byte param3) {
        if (param3 >= -44) {
          LoginFormAndWidgetSupport.clearStaticReferences(45);
        }
        return DefenceTileMap.buildSolidNineSliceFrame(1, param2, 119, param0, param1);
    }

    final static void postAwtWakeupEvent(Object param0, int param1, PlatformTaskDispatcher param2) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          if (param2.field_t == null) {
            return;
          }
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (null != param2.field_t.peekEvent()) {
              LookupResponseEntry.sleepMillis(1L, 97);
              continue;
            }
            break;
          }
          try {
            if (param0 != null) {
              param2.field_t.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param0, 1001, "dummy")));
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
          }
          if (param1 != 50) {
            LoginFormAndWidgetSupport.buildSolidWidgetFrame(9, -82, 8, (byte) 43);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("vf.A(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void submitLoginFormCredentials(byte param0, String param1, String param2) {
        try {
          if (param0 <= 84) {
            LoginFormAndWidgetSupport.buildSolidWidgetFrame(-58, 69, -47, (byte) 17);
          }
          StandardContentDialog.showLoginProgressForCredentials(-1, param2, param1, false);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "vf.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_a = new int[1024];
        field_b = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
        field_c = new byte[50][];
    }
}
