/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CountdownAndDialogAssets {
    static IntrusiveDeque field_c;
    static Sprite[] field_b;
    static String[] countdownLabels;

    final static long getMillisSinceLastPacketRead(boolean param0) {
        if (!param0) {
          CountdownAndDialogAssets.clearStaticReferences(true);
        }
        return -CheckboxRenderer.field_q + ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
    }

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        if (!param0) {
          return;
        }
        countdownLabels = null;
        field_b = null;
    }

    final static String getPendingLoginSecret(byte param0) {
        if (param0 != 102) {
          field_c = (IntrusiveDeque) null;
        }
        if (ArchiveRequest.field_v == DisplayNameAndTextResources.field_d) {
          return LeaderboardPlayerEntry.field_h;
        }
        return LoginCredentials.field_c;
    }

    static {
        field_c = new IntrusiveDeque();
        countdownLabels = new String[]{"Ready", "Set", "Go"};
    }
}
