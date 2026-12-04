/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateUsernameCredentials extends EncodedUsernameCredentials {
    static Sprite field_i;
    static String[] field_h;
    static int[][] field_l;
    static int field_j;
    static int field_m;
    static String field_k;

    final LoginPacketKind getLoginPacketKind(byte param0) {
        if (param0 != -106) {
          this.getLoginPacketKind((byte) 64);
          return EmailLoginCredentials.field_g;
        }
        return EmailLoginCredentials.field_g;
    }

    AlternateUsernameCredentials(long param0, String param1) {
        super(param0, param1);
    }

    public static void clearStaticReferences(byte param0) {
        field_l = (int[][]) null;
        field_i = null;
        field_k = null;
        if (param0 >= -119) {
          AlternateUsernameCredentials.clearStaticReferences((byte) 21);
          field_h = null;
          return;
        }
        field_h = null;
    }

    static {
        field_j = -1;
        field_h = new String[]{null, "To store your progress, you<nbsp>must", "To store your score, you<nbsp>must", "To store your score and progress, you<nbsp>must", "To store your achievements, you<nbsp>must", "To store your achievements and progress, you<nbsp>must", "To store your achievements and score, you<nbsp>must", "To store your achievements, score and progress, you<nbsp>must"};
    }
}
