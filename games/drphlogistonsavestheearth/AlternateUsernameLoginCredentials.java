/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateUsernameLoginCredentials extends UsernameLoginCredentials {
    static LoginPacketMethod field_p;
    static byte[][] field_o;

    final LoginPacketMethod getLoginMethod(byte param0) {
        if (param0 != -98) {
          this.getLoginMethod((byte) -62);
          return LevelSession.field_V;
        }
        return LevelSession.field_V;
    }

    public static void clearAlternateLoginStatics(byte param0) {
        if (param0 == 104) {
          field_p = null;
          field_o = (byte[][]) null;
          return;
        }
        String var2 = (String) null;
        AlternateUsernameLoginCredentials.printDecodedErrorMessage(61, (String) null);
        field_p = null;
        field_o = (byte[][]) null;
    }

    final static void printDecodedErrorMessage(int param0, String param1) {
        if (param0 == -1054) {
          System.out.println("Error: " + AccountRequestState.replaceTextOccurrences("%0a", (byte) 127, "\n", param1));
          return;
        }
    }

    AlternateUsernameLoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    static {
        field_p = new LoginPacketMethod(3);
    }
}
