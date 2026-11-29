/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveSource {
    static ClientAudioAndAccountSetup field_c;
    static int field_b;
    static volatile int liveMouseY;
    private static String field_z;

    abstract byte[] takeGroupData(int param0, int param1);

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        if (param0) {
          ArchiveSource.clearStaticReferences(false);
        }
    }

    abstract ArchiveIndex loadIndex(int param0);

    static {
        field_z = "wi.J(";
        field_b = 9;
        field_c = new ClientAudioAndAccountSetup();
        liveMouseY = -1;
    }
}
