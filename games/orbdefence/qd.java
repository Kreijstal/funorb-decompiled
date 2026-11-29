/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class qd {
    static ClientNoticeText field_b;
    static String field_a;
    static String[] field_c;
    static int[][] field_d;

    final static void a(int param0, boolean param1) {
        if (param0 <= 1) {
          qd.a(-55, true);
          ArchiveRequest.a(-100, param1, false);
          return;
        }
        ArchiveRequest.a(-100, param1, false);
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void a(byte param0) {
        AchievementNotification.field_j.replaceContent(false, new GuestPlayConfirmationForm());
        if (param0 < 116) {
          qd.a((byte) -27);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_d = (int[][]) null;
        field_b = null;
        int var1 = 57 % ((param0 - 21) / 39);
    }

    static {
        field_a = "Waiting for music";
        field_b = new ClientNoticeText();
        field_c = new String[255];
    }
}
