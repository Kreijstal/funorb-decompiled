/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static InputValidationStatus field_d;
    static int field_c;
    static String field_b;
    static String field_a;

    final static boolean updateReconnectAndCheckLoginDialog(boolean param0) {
        if (!param0) {
          FullscreenNoticeType.clearFullscreenNoticeStatics(94);
          return LoginReconnectState.refreshReconnectDeadlineAndCheckLoginStage(0);
        }
        return LoginReconnectState.refreshReconnectDeadlineAndCheckLoginStage(0);
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    public static void clearFullscreenNoticeStatics(int param0) {
        field_b = null;
        field_a = null;
        if (param0 <= 126) {
          FullscreenNoticeType.updateReconnectAndCheckLoginDialog(false);
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static boolean canAttemptAutomaticReconnect(byte param0) {
        if (param0 <= 52) {
          return false;
        }
        if (ContactListEntry.field_Jb < 10) {
          return false;
        }
        if (!ResizableModalDialog.field_R) {
          return !DelayedGamePacket.isGameSessionConnected((byte) 91) ? true : false;
        }
        return false;
    }

    final static String replaceLiteralText(String param0, int param1, String param2, String param3) {
        int var4 = 0;
        int var5 = 0;
        String stackIn_6_0 = null;
        var5 = Terraphoenix.field_V;
        var4 = param0.indexOf(param2);
        if (param1 != 0) {
          field_c = -116;
        }
        while (true) {
          if (var4 == -1) {
            return param0;
          }
          param0 = param0.substring(0, var4) + param3 + param0.substring(var4 + param2.length());
          stackIn_6_0 = (String) (param0);
          if (var5 != 0) {
            return stackIn_6_0;
          }
          var4 = ((String) (Object) stackIn_6_0).indexOf(param2, param3.length() + var4);
        }
    }

    static {
        field_b = "Play the game without logging in just yet";
        field_d = new InputValidationStatus();
        field_a = "You are not currently logged in to the<nbsp>game.";
    }
}
