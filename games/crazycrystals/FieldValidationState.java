/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FieldValidationState {
    static String field_b;
    static IntrusiveDeque field_a;
    static BufferedSocket field_c;
    static ArchiveNetworkClient field_d;

    public static void clearStaticReferences(byte param0) {
        int var1 = -48 % ((49 - param0) / 41);
        field_a = null;
        field_b = null;
        field_c = null;
        field_d = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_b = "Unpacking graphics";
        field_a = new IntrusiveDeque();
    }
}
