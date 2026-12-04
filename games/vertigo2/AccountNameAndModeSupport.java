/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAndModeSupport {
    static String field_b;
    static String[] field_c;
    static String field_a;

    final static String getAccountNameValidationError(byte param0, CharSequence param1) {
        RuntimeException var2 = null;
        String var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 79) {
            var3 = (String) null;
            AccountNameAndModeSupport.containsNameOrReverseIgnoringUnderscores(112, (String) null, (String) null);
          }
          stackIn_3_0 = DisplayNameAndLobbySupport.getDisplayNameCharacterError((byte) -119, false, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("gm.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static boolean containsNameOrReverseIgnoringUnderscores(int param0, String param1, String param2) {
        int var3_int = 0;
        String var4 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          var3_int = 114 / ((param0 - 55) / 42);
          param1 = LevelCamera.replaceCharacterInString((byte) -103, "", '_', param1);
          var4 = StatefulWidgetRenderer.reverseString(param1, false);
          stackIn_5_0 = (param2.indexOf(param1) != -1) || (param2.indexOf(var4) != -1);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("gm.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void playIndexedGameSound(int param0, byte param1) {
        PcmSample[] var3 = null;
        PcmSample[] var2 = null;
        PcmSample[] var3Lifetime1;
        PcmSample[] var2Lifetime1;
        if (param1 != -55) {
          AccountNameAndModeSupport.playIndexedGameSound(58, (byte) -65);
          var3 = LobbyThemeAndLeaderboardSupport.field_b[param0];
          var2 = var3;
          if (1 == var3.length) {
            WidgetAppearance.playSoundEffect(LobbyThemeAndLeaderboardSupport.field_b[param0][0], false);
            return;
          }
          WidgetAppearance.playSoundEffect(var3[PendingIntegerArrayRequest.nextClientRandomInt(var3.length, (byte) 83)], false);
          return;
        }
        var3Lifetime1 = LobbyThemeAndLeaderboardSupport.field_b[param0];
        var2Lifetime1 = var3Lifetime1;
        if (1 == var3Lifetime1.length) {
          WidgetAppearance.playSoundEffect(LobbyThemeAndLeaderboardSupport.field_b[param0][0], false);
          return;
        }
        WidgetAppearance.playSoundEffect(var3Lifetime1[PendingIntegerArrayRequest.nextClientRandomInt(var3Lifetime1.length, (byte) 83)], false);
    }

    final static SavedLoginMethod[] getSupportedLoginMethods(int param0) {
        if (param0 == 7554) {
          return new SavedLoginMethod[]{IntrusiveNode.field_j, FixedCapacityNodeCache.field_i, DisplayNameSelectionPanel.field_N};
        }
        field_a = (String) null;
        return new SavedLoginMethod[]{IntrusiveNode.field_j, FixedCapacityNodeCache.field_i, DisplayNameSelectionPanel.field_N};
    }

    final static void openSupportPage(java.applet.Applet param0, byte param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException var2_ref = null;
          java.applet.Applet var3 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "tosupport.ws");
              param0.getAppletContext().showDocument(ViewportSizingController.rewriteAppletNavigationUrl(param0, var2, 0), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref2 = (Exception) (Object) decompiledCaughtException;
              var2_ref2.printStackTrace();
            }
            if (param1 <= -114) {
              return;
            }
            var3 = (java.applet.Applet) null;
            AccountNameAndModeSupport.openSupportPage((java.applet.Applet) null, (byte) 34);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref;
            stackIn_8_1 = new StringBuilder().append("gm.B(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        if (param0 != 0) {
          field_b = (String) null;
        }
    }

    static {
        field_a = "Start Game";
        field_b = "Only show private chat from my friends and opponents";
    }
}
