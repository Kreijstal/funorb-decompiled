/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    private String field_j;
    static String field_i;
    private String field_h;
    static String field_g;

    final static void attachKeyboardListeners(java.awt.Component param0, int param1) {
        param0.setFocusTraversalKeysEnabled(false);
        if (param1 != 30) {
          return;
        }
        try {
          param0.addKeyListener(EntityMotionSnapshot.field_p);
          param0.addFocusListener(EntityMotionSnapshot.field_p);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ii.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void writeCredentials(PacketBuffer param0, byte param1) {
        if (param1 <= 47) {
          return;
        }
        try {
          param0.writePrefixedString(this.field_h, (byte) 46);
          param0.writeBase38String(11404, this.field_j);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ii.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static java.applet.Applet getActiveApplet(boolean param0) {
        if (null != UiTheme.field_d) {
          return UiTheme.field_d;
        }
        if (param0) {
          field_i = (String) null;
        }
        return (java.applet.Applet) ((Object) AccountReconnectAndClientResources.field_e);
    }

    final LoginPacketMethod getLoginMethod(byte param0) {
        int var2 = 111 % ((51 - param0) / 57);
        return IntrusiveNodeHashTable.field_a;
    }

    public static void clearEmailLoginStatics(boolean param0) {
        field_g = null;
        field_i = null;
        if (param0) {
          EmailLoginCredentials.getActiveApplet(false);
        }
    }

    final static void advanceHudMessageAnimations(byte param0) {
        int var1_int = 0;
        int var6 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_19_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var6 = Confined.field_J ? 1 : 0;
        try {
          if (param0 != 74) {
            field_i = (String) null;
          }
          for (var1_int = 0; var1_int < 10; var1_int++) {
            if (AccountFormAndClientSupport.field_d[var1_int] != null) {
              stackIn_11_0 = ((1 << var1_int & ProgressPromptAndTextSupport.field_a) != 0) ? 32 : 16;
              var2 = stackIn_11_0;
              stackIn_14_0 = ((1 << var1_int & ProgressPromptAndTextSupport.field_a) != 0) ? 50 : 30;
              var3 = stackIn_14_0;
              CollisionAndPreferenceSupport.field_a[var1_int] = CollisionAndPreferenceSupport.field_a[var1_int] + 1;
              if (var3 != CollisionAndPreferenceSupport.field_a[var1_int]) {
                stackIn_19_0 = ((1 << var1_int & ProgressPromptAndTextSupport.field_a) != 0) ? 1024 : 512;
                var4 = stackIn_19_0 / (CollisionAndPreferenceSupport.field_a[var1_int] + 8);
                var5 = HudAndOverlayLayoutResources.field_g[var1_int] - var4;
                if (var5 < 4 + var2 << 4) {
                  var5 = var2 + 4 << 4;
                }
                HudAndOverlayLayoutResources.field_g[var1_int] = var5;
              } else {
                AccountFormAndClientSupport.field_d[var1_int] = null;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "ii.C(" + param0 + ')');
        }
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_h = param0;
          this.field_j = param1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "ii.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = "Spread fire";
        field_g = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
