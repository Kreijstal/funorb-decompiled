/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoMaterialRecord {
    static String field_d;
    static boolean field_a;
    static int field_b;
    static String field_e;
    int field_g;
    static String field_f;
    static int field_c;

    final static void drawLobbyTransitionOverlays(byte param0, boolean param1) {
        if (AccountAndLobbyOverlaySupport.isLobbyOverlayActive((byte) 114)) {
          param1 = false;
        }
        if (param0 == -119) {
          AlphaWidgetContainer.drawSlidingLobbyPanels(-1, param1);
          DraggableWidgetContainer.drawQuickChatMenuOverlay((byte) 100);
          return;
        }
        LogoMaterialRecord.resetStaticState(108);
        AlphaWidgetContainer.drawSlidingLobbyPanels(-1, param1);
        DraggableWidgetContainer.drawQuickChatMenuOverlay((byte) 100);
    }

    final static FullscreenFocusCanvas createFullscreenCanvas(int param0, int param1, int param2, int param3, int param4, PlatformTaskDispatcher param5) {
        java.awt.Frame var6 = null;
        RuntimeException var6_ref = null;
        FullscreenFocusCanvas var7 = null;
        CharSequence var8 = null;
        java.awt.Frame var9 = null;
        FullscreenFocusCanvas stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 <= 12) {
            var8 = (CharSequence) null;
            LogoMaterialRecord.parseDecimalInteger((CharSequence) null, -47);
          }
          var9 = FullscreenAndMenuSupport.openFullscreenFrame(param0, param4, param5, param2, 3160, param1);
          var6 = var9;
          if (var9 == null) {
            return null;
          }
          var7 = new FullscreenFocusCanvas();
          var7.fullscreenFrame = var9;
          var7.fullscreenFrame.add((java.awt.Component) ((Object) var7));
          var7.setBounds(0, 0, param4, param1);
          var7.addFocusListener(var7);
          var7.requestFocus();
          stackIn_6_0 = var7;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_9_0 = var6_ref;
          stackIn_9_1 = new StringBuilder().append("fn.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static int parseDecimalInteger(CharSequence param0, int param1) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 0) {
            stackIn_4_0 = IndexedSpriteState.parseIntInRadix(10, (byte) 127, true, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = -92;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("fn.D(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_f = null;
        if (param0 >= -3) {
          field_c = 55;
          field_e = null;
          field_d = null;
          return;
        }
        field_e = null;
        field_d = null;
    }

    final static boolean routeLobbyKeyboardInput(int param0, int param1, int param2, int param3) {
        if (LobbyChatMenuState.field_b) {
          return AccountRegistrationPanel.field_O.processKeyInput(LobbyTabbedPanel.field_Ib, 73, AccountRequestText.field_a);
        }
        if (MusicVolumeAndChatState.field_c) {
          return LobbyOutputAndQuickChatSupport.handleQuickChatMenuKey(83, param3, param2);
        }
        if (LobbyScrollbar.handleLobbyChatShortcuts(-26057, param3, param2)) {
          return true;
        }
        if (param1 != 23012) {
          field_f = (String) null;
          if (!NanoFrameTimer.field_o) {
            return RegistrationAgreementPane.handleChatTextKey(param0, param2, -101);
          }
          return false;
        }
        if (!NanoFrameTimer.field_o) {
          return RegistrationAgreementPane.handleChatTextKey(param0, param2, -101);
        }
        return false;
    }

    static {
        field_e = "Confirm Password: ";
        field_d = "Playing";
        field_a = false;
        field_f = "Day";
    }
}
