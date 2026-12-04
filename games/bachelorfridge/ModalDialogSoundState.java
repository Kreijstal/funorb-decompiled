/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ModalDialogSoundState {
    static PcmSampleStream field_a;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != 52) {
          ModalDialogSoundState.clearStaticReferences((byte) 101);
        }
    }

    static {
        field_z = "sla.A(";
    }
}
