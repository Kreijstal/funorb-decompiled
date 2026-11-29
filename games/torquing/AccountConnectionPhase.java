/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountConnectionPhase {
    static String field_a;
    static boolean field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 != -55) {
          return;
        }
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final boolean isLoginOrSessionPhase(int param0) {
        if (param0 <= 98) {
          return true;
        }
        if (PointerAndAccountState.field_a == this) {
          return true;
        }
        if (QuickChatPhrase.field_t == this) {
          return true;
        }
        if (this != InheritedWidgetStyle.field_cb) {
          return false;
        }
        return true;
    }

    static {
        field_a = "Please send me news and updates (I can unsubscribe at any time)";
        field_b = false;
    }
}
