/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountFormState {
    static AccountRegistrationPanel field_b;
    static int field_c;
    static QuickChatParameterType field_e;
    static String field_d;
    static int field_a;

    public static void clearStaticReferences(byte param0) {
        int var1 = -38 % ((-45 - param0) / 59);
        field_d = null;
        field_b = null;
        field_e = null;
    }

    final static String repeatCharacter(int param0, boolean param1, char param2) {
        int var4 = 0;
        int var5 = MinerDisturbance.field_ab;
        char[] var6 = new char[param0];
        char[] var3 = var6;
        for (var4 = 0; param0 > var4; var4++) {
          var6[var4] = param2;
        }
        if (!param1) {
          return new String(var3);
        }
        AccountFormState.clearStaticReferences((byte) 81);
        return new String(var3);
    }

    static {
        field_e = new QuickChatParameterType(1, 2, 2, 0);
        field_d = "Click here to collapse or expand the map.";
    }
}
