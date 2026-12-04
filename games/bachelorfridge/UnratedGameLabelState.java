/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class UnratedGameLabelState {
    static String field_a;
    static boolean[] field_b;
    static MidiPcmStream field_c;

    final static boolean pollMasterArchiveIndex(int param0) {
        if (param0 <= 89) {
          UnratedGameLabelState.pollMasterArchiveIndex(-98);
          return ArchiveDiskCacheWorkerState.field_c.loadMasterIndex((byte) 11);
        }
        return ArchiveDiskCacheWorkerState.field_c.loadMasterIndex((byte) 11);
    }

    public static void releaseStatics(byte param0) {
        field_c = null;
        field_a = null;
        field_b = null;
        if (param0 != 24) {
          field_a = (String) null;
        }
    }

    static {
        field_a = "Unrated game";
    }
}
