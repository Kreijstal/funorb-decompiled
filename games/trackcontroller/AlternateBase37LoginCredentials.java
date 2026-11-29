/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateBase37LoginCredentials extends Base37LoginCredentials {
    static String field_g;
    static int field_f;

    final static java.net.URL applySessionOverridesToUrl(java.applet.Applet param0, java.net.URL param1, boolean param2) {
        Object var3 = null;
        Object var4 = null;
        java.applet.Applet var5 = null;
        java.net.URL stackIn_10_0 = null;
        Object stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            var5 = (java.applet.Applet) null;
            AlternateBase37LoginCredentials.openSubscriptionPage(-79, (java.applet.Applet) null);
          }
          var3 = null;
          var4 = null;
          if (null != field_g &&
            !field_g.equals(param0.getParameter("settings"))) {
            var3 = field_g;
            var4 = var3;
            var4 = var3;
          }
          if (null != LabeledWidgetContainer.field_P &&
            !LabeledWidgetContainer.field_P.equals(param0.getParameter("session"))) {
            var4 = LabeledWidgetContainer.field_P;
          }
          stackIn_10_0 = IntrusiveDequeCursor.rewriteAppletUrlContext(param1, 56, (String) (var3), -1, (String) (var4));
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("of.A(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) (stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void publishInputState(byte param0) {
        java.net.URL var3 = null;
        Throwable decompiledCaughtException = null;
        Object var1 = null;
        var1 = ConfirmedEmailAvailabilityValidator.mouseHandler;
        synchronized (var1) {
          SecondaryNodeDeque.mouseButton = ContentTransitionDialog.liveMouseButton;
          ProgressRequestQueue.idleTicks = ProgressRequestQueue.idleTicks + 1;
          if (param0 != 66) {
            var3 = (java.net.URL) null;
            AlternateBase37LoginCredentials.applySessionOverridesToUrl((java.applet.Applet) null, (java.net.URL) null, false);
          }
          MouseXAndInputSupport.mouseX = BitPacketBuffer.liveMouseX;
          MouseYAndWeekdayNames.mouseY = ArchiveSource.liveMouseY;
          GameScreen.mouseMoved = ConfirmedEmailAvailabilityValidator.inputPending;
          ConfirmedEmailAvailabilityValidator.inputPending = false;
          InboundPacketAndTextSupport.clickButton = AccountCreationAndLoadingSupport.pendingClick;
          ContentTransitionDialog.clickX = LabeledWidgetContainer.pressX;
          ArchiveSourceManager.clickY = GameShell.pressY;
          AccountCreationAndLoadingSupport.pendingClick = 0;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_g = null;
    }

    AlternateBase37LoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          AlternateBase37LoginCredentials.publishInputState((byte) 60);
          return PacketBuffer.field_m;
        }
        return PacketBuffer.field_m;
    }

    final static void openSubscriptionPage(int param0, java.applet.Applet param1) {
        try {
          java.net.URL var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          RuntimeException stackIn_6_0 = null;
          StringBuilder stackIn_6_1 = null;
          String stackIn_7_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            try {
              var2 = new java.net.URL(param1.getCodeBase(), "subscribe.ws");
              param1.getAppletContext().showDocument(AlternateBase37LoginCredentials.applySessionOverridesToUrl(param1, var2, false), "_top");
              var3 = 10 % ((27 - param0) / 32);
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_6_0 = var2_ref2;
            stackIn_6_1 = new StringBuilder().append("of.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_7_2 = "null";
            } else {
              stackIn_7_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
