/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenNoticeType {
    static LeaderboardRequest field_c;
    static String field_a;
    static int field_b;

    final static void setTextFieldPointerCoordinates(byte param0, int param1, int param2) {
        ArchiveIndex.field_d = param2;
        StartupMenuSupport.field_f = param1;
        if (param0 < 106) {
          FullscreenNoticeType.setTextFieldPointerCoordinates((byte) 102, -98, 95);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_c = null;
        if (param0) {
          FullscreenNoticeType.clearStaticReferences(false);
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_c = null;
        field_a = "<u>Tutorial: lesson 1<br>Type your word with the keyboard or use the mouse to drag letters. Then press 'ENTER' or click the 'Submit' button.<br><br>";
    }
}
