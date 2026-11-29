/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestSessionSupport {
    static int field_e;
    static QuickChatParameterType field_c;
    static DraggableWidgetContainer field_b;
    static boolean field_a;
    static int field_d;

    final static void requestGuestLogin(byte param0) {
        TooltipAndWidgetTheme.setPendingDialogAction(4, 11649);
        if (param0 != 75) {
          field_c = (QuickChatParameterType) null;
        }
    }

    final static boolean isGuestSession(int param0) {
        if (param0 != 0) {
          Object var2 = (Object) null;
          GuestSessionSupport.postAwtWakeupEvent((PlatformTaskDispatcher) null, -112, (Object) null);
        }
        return LevelProjectile.field_G;
    }

    final static void setTooltipAnchor(int param0, int param1, int param2) {
        if (param0 != 26500) {
          GuestSessionSupport.clearStaticReferences(true);
        }
        ClientException.field_c = param2;
        Bzip2State.field_B = param1;
    }

    final static void postAwtWakeupEvent(PlatformTaskDispatcher param0, int param1, Object param2) {
        int var3_int = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (param1 != 1) {
            field_a = false;
          }
          if (param0.field_x == null) {
            return;
          }
          for (var3_int = 0; var3_int < 50; var3_int++) {
            if (param0.field_x.peekEvent() != null) {
              CommonInterfaceResources.sleepMillis(1L, true);
              continue;
            }
            break;
          }
          try {
            if (param2 != null) {
              param0.field_x.postEvent((java.awt.AWTEvent) ((Object) new java.awt.event.ActionEvent(param2, 1001, "dummy")));
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("oh.D(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (param0) {
          return;
        }
        field_c = null;
    }

    static {
        field_e = -1;
        field_c = new QuickChatParameterType(0, 2, 2, 1);
    }
}
