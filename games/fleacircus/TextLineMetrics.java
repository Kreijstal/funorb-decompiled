/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    int field_c;
    int field_a;
    static LoginProtocolState field_g;
    static String field_f;
    int[] field_d;
    static String field_e;
    static GameMenuController[] field_b;

    final static LevelProgressRequest requestLevelProgress(int param0, int param1, int param2, int param3) {
        LevelProgressRequest var4 = new LevelProgressRequest();
        var4.field_i = param0;
        var4.field_m = new int[param1];
        StripedProgressWidget.field_O.addLast(false, var4);
        int var5 = 109 / ((72 - param3) / 46);
        MouseInputHandler.writeLevelProgressRequest(param2, var4, (byte) -99);
        return var4;
    }

    final int getRightX(byte param0) {
        int stackIn_6_0 = 0;
        if (param0 != -42) {
          this.findNearestCharacterIndex(85, 27);
        }
        if (null != this.field_d &&
          this.field_d.length != 0) {
          stackIn_6_0 = this.field_d[this.field_d.length - 1];
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    final static void readPlayerDisplayNameUpdate(byte param0) {
        if (param0 != 15) {
          TextLineMetrics.clearStaticReferences((byte) -9);
        }
        PlayerDisplayNameState.field_e = AccountRequestState.field_a.readString(0);
        CharSequence var2 = (CharSequence) ((Object) PlayerDisplayNameState.field_e);
        LocalPlayerNameState.field_a = AppletCookieSupport.normalizeAccountName(param0 - 127, var2);
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_f = null;
        field_g = null;
        field_e = null;
        if (param0 < 1) {
          field_e = (String) null;
        }
    }

    final int findNearestCharacterIndex(int param0, int param1) {
        int var3 = 0;
        int var4;
        var4 = fleas.field_A ? 1 : 0;
        if (this.field_d == null) {
          return 0;
        }
        if (this.field_d.length == 0) {
          return 0;
        }
        if (param0 != 6759) {
          return -64;
        }
        for (var3 = 1; var3 < this.field_d.length; var3++) {
          if (param1 < this.field_d[var3 - 1] + this.field_d[var3] >> 1) {
            return var3 - 1;
          }
        }
        return this.field_d.length - 1;
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_d = new int[1 + param2];
        this.field_a = param0;
        this.field_c = param1;
    }

    static {
        field_f = "Open in popup window";
        field_g = new LoginProtocolState();
        field_b = new GameMenuController[11];
    }
}
