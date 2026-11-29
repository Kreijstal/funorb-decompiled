/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveDataAndUnreadMessageState extends IntrusiveNode {
    static String field_j;
    byte[] field_i;
    static int[] field_g;
    static int field_f;
    int field_h;

    public static void clearStaticReferences(boolean param0) {
        field_j = null;
        field_g = null;
        if (!param0) {
          field_j = (String) null;
        }
    }

    private ArchiveDataAndUnreadMessageState() throws Throwable {
        throw new Error();
    }

    static {
        field_j = "You have 1 unread message!";
        field_f = 0;
    }
}
