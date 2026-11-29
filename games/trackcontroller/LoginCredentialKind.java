/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCredentialKind {
    int field_b;
    static NineSliceFrame field_c;
    static int field_a;
    static String field_d;

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 >= -103) {
          return;
        }
        field_c = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void showLoginForAccountCreation(byte param0) {
        IsaacRandom.showLoginDialogWithCredentials(true, WhirlpoolDigest.field_f, TextHotspotBounds.field_l, (byte) -105);
        ArchiveIndex.field_h = true;
        int var1 = -113 % ((param0 - 15) / 60);
    }

    LoginCredentialKind(int param0) {
        this.field_b = param0;
    }

    static {
        field_d = "Menu";
    }
}
