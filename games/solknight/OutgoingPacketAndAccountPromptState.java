/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OutgoingPacketAndAccountPromptState {
    static BitPacketBuffer field_c;
    static String field_b;
    static int field_a;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_c = null;
        if (param0 <= 94) {
          field_c = (BitPacketBuffer) null;
        }
    }

    final static void runOutgoingPacketCleanupHook(int param0) {
        if (param0 >= -81) {
          OutgoingPacketAndAccountPromptState.runOutgoingPacketCleanupHook(-62);
        }
    }

    static {
        field_a = 100;
        field_b = "Create your own free Jagex account";
    }
}
