/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCheckboxRenderer implements WidgetRenderer {
    static GameConnectionStage field_a;
    static String[] field_b;
    static String field_c;
    static String field_d;
    static String field_e;

    final static void clearLobbyRosterState(boolean param0) {
        LobbyPlayerRow var3 = null;
        int var2 = Chess.field_G;
        ClientClockAndDisplaySupport.field_b = false;
        LobbyScrollbar.field_Rb = null;
        LobbySelectionState.field_d = null;
        if (!param0) {
          return;
        }
        try {
          if (null != LobbyInterfaceSupport.field_d) {
            LobbyInterfaceSupport.field_d.clear(-31023);
            LobbyInterfaceSupport.field_d = null;
          }
          LobbyTabbedPanel.field_Mb = null;
          if (null != BitPacketBuffer.field_t) {
            BitPacketBuffer.field_t.clear(-31023);
            BitPacketBuffer.field_t = null;
          }
          ClientContextException.field_f = null;
          if (null != LobbyScrollbar.field_Sb) {
            LobbyScrollbar.field_Sb.clear(-31023);
            LobbyScrollbar.field_Sb = null;
          }
          CacheEntry.field_v = null;
          if (null != LobbyTabbedPanel.field_Mb) {
            var3 = (LobbyPlayerRow) (LobbyTabbedPanel.field_Mb.first(false));
            while (var3 != null) {
              var3.unlinkSecondary(-1);
              var3 = (LobbyPlayerRow) (LobbyTabbedPanel.field_Mb.next(0));
            }
            LobbyTabbedPanel.field_Mb = null;
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "vf.B(" + param0 + ')');
        }
    }

    public final void paintWidget(byte param0, int param1, int param2, boolean param3, UiWidget param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        RgbSprite var8 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 58) {
            return;
          }
          var6_int = param1 + param4.field_u;
          var7 = param4.field_r + param2;
          AwtRasterBuffer.drawBeveledBorder(var7, param4.field_C, param4.field_y, (byte) 119, var6_int);
          var8 = AccountNameAvailabilityValidator.field_p[1];
          if (param4 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param4)).field_I) {
            var8.drawAdditive((param4.field_y - var8.field_v >> 1) + (var6_int + 1), (-var8.field_u + param4.field_C >> 1) + 1 + var7, 256);
          }
          if (!param4.isFocused((byte) -67)) {
            return;
          }
          ChatAndFontSupport.drawClippedDottedRectangle(param4.field_C - 4, false, var6_int + 2, param4.field_y - 4, 2 + var7);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_11_0 = var6;
          stackIn_11_1 = new StringBuilder().append("vf.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_d = null;
        field_b = null;
        if (!param0) {
          field_a = null;
          field_e = null;
          return;
        }
        field_e = (String) null;
        field_a = null;
        field_e = null;
    }

    final static void openLoginDialogWithBackButton(boolean param0, int param1) {
        FullscreenAndMenuSupport.openConfiguredLoginDialog((byte) 123, param0, false);
        if (param1 > -121) {
          field_b = (String[]) null;
        }
    }

    static {
        field_b = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
        field_a = new GameConnectionStage();
        field_c = "Go Back";
        field_d = "To <%0>: ";
        field_e = "Unable to delete name - system busy";
    }
}
