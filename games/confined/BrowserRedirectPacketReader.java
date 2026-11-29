/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BrowserRedirectPacketReader {
    static String field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 != -16801) {
          return;
        }
        field_a = null;
    }

    final static String readBrowserRedirectTarget(boolean param0) {
        if (!param0) {
          field_a = (String) null;
          return QuickChatParameterType.field_c.readString(true);
        }
        return QuickChatParameterType.field_c.readString(true);
    }

    static {
        field_a = "Missile";
    }
}
