/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PauseMenuResources {
    static Archive field_e;
    static int[] field_c;
    static String field_b;
    static String field_d;
    static UiPanel field_a;

    final static void layoutPauseMenuPanels(byte param0) {
        if (param0 == -52) {
          CurveTextureFilter.field_C.setBoundsAndResetScroll(110, -(!MidiPcmStream.field_S ? 0 : 40 + (2 + GrowableIntArray.field_k + 2)) + BufferedRandomAccessFile.field_j.field_Fb, 18, 0, 0);
          ArchiveRequest.field_v.setBoundsAndResetScroll(103, 42 + GrowableIntArray.field_k, 18, 0, -40 + (-2 + (-GrowableIntArray.field_k + BufferedRandomAccessFile.field_j.field_Fb)));
          LobbyTabAndPlayerListState.field_f.setScrollPaneBounds(20, 2, GrowableIntArray.field_k, BufferedRandomAccessFile.field_j.field_db - 20, 0, BufferedRandomAccessFile.field_j.field_Fb, 3124);
          return;
        }
        field_c = (int[]) null;
        CurveTextureFilter.field_C.setBoundsAndResetScroll(110, -(!MidiPcmStream.field_S ? 0 : 40 + (2 + GrowableIntArray.field_k + 2)) + BufferedRandomAccessFile.field_j.field_Fb, 18, 0, 0);
        ArchiveRequest.field_v.setBoundsAndResetScroll(103, 42 + GrowableIntArray.field_k, 18, 0, -40 + (-2 + (-GrowableIntArray.field_k + BufferedRandomAccessFile.field_j.field_Fb)));
        LobbyTabAndPlayerListState.field_f.setScrollPaneBounds(20, 2, GrowableIntArray.field_k, BufferedRandomAccessFile.field_j.field_db - 20, 0, BufferedRandomAccessFile.field_j.field_Fb, 3124);
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 == -43) {
          field_e = null;
          field_d = null;
          return;
        }
        field_a = (UiPanel) null;
        field_e = null;
        field_d = null;
    }

    static {
        field_c = new int[]{20, 21, 6, 30, 8};
        field_b = "Age:";
        field_d = "Pause Menu";
    }
}
