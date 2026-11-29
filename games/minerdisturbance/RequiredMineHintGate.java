/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RequiredMineHintGate {
    static LoginMethodPreference field_b;
    static Sprite[] field_a;
    static Sprite field_c;

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_b = null;
        field_c = null;
        if (param0) {
          field_a = (Sprite[]) null;
        }
    }

    final static boolean hasPendingRequiredMineHint(int param0) {
        int var1 = -65 % ((-17 - param0) / 45);
        return !LoginCredentialKind.field_c.isEmpty((byte) 105) ? true : false;
    }

    static {
        field_b = new LoginMethodPreference("email");
    }
}
