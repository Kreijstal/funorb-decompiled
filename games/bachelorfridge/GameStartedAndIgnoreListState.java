/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameStartedAndIgnoreListState {
    static Sprite[] field_d;
    static int field_a;
    static String field_f;
    static String field_b;
    static String field_e;
    static int field_c;

    public static void releaseStatics(int param0) {
        field_f = null;
        field_e = null;
        field_b = null;
        int var1 = 55 / ((param0 - 38) / 48);
        field_d = null;
    }

    final static void closeAccountTransport(byte param0) {
        if (GameSocketState.field_b != null) {
          GameSocketState.field_b.close((byte) 45);
          GameSocketState.field_b = null;
          if (param0 > -64) {
            field_b = (String) null;
            return;
          }
          return;
        }
        if (param0 <= -64) {
          return;
        }
        field_b = (String) null;
    }

    final static int readCatalogIntegerOrMissing(int param0, int param1, int param2) {
        NumberFormatException var3 = null;
        int stackIn_3_0 = 0;
        Throwable decompiledCaughtException = null;
        if (param2 != -16306) {
          GameStartedAndIgnoreListState.closeAccountTransport((byte) 16);
        }
        try {
          stackIn_3_0 = Integer.parseInt(TextInputWidget.field_E[param0][param1]);
          return stackIn_3_0;
        } catch (java.lang.NumberFormatException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (NumberFormatException) (Object) decompiledCaughtException;
          return -1;
        }
    }

    static {
        field_b = "This game has started.";
        field_e = "<%0> is not on your ignore list.";
        field_f = "Enter name of friend to delete from list";
    }
}
