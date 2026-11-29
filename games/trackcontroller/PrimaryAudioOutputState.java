/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PrimaryAudioOutputState {
    static AudioOutput field_b;
    static long field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 <= 102) {
          PrimaryAudioOutputState.clearStaticReferences((byte) 86);
        }
    }

    static {
        field_z = "sb.A(";
    }
}
