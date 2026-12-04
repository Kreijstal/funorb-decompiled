/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatPanelAndBackButtonResources {
    static String field_a;
    static int field_b;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = 108 % ((param0 - 59) / 48);
    }

    final static String readRequestedUrl(int param0) {
        if (param0 <= 126) {
          ChatPanelAndBackButtonResources.readRequestedUrl(19);
          return SoundCache.field_f.readString(128);
        }
        return SoundCache.field_f.readString(128);
    }

    static {
        field_a = "Go Back";
        field_b = 360;
    }
}
