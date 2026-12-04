/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SessionConnectionState {
    static int field_a;
    private static String field_z;

    final static boolean a(boolean param0) {
        if (param0) {
          SessionConnectionState.a(false);
          if (null == MidiNote.field_l) {
            return false;
          }
          if (ArchiveLoadingProgress.field_f.a(true)) {
            return true;
          }
          return false;
        }
        if (null == MidiNote.field_l) {
          return false;
        }
        if (ArchiveLoadingProgress.field_f.a(true)) {
          return true;
        }
        return false;
    }

    static {
        field_z = "je.A(";
    }
}
