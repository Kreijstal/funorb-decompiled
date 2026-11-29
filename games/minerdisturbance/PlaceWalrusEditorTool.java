/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceWalrusEditorTool implements MineEditorAction {
    static Sprite[] field_d;
    static Sprite[][] field_e;
    static String field_a;
    static Sprite[] field_c;
    static String field_b;

    public final String getEditorActionLabel(byte param0) {
        int var2 = 68 / ((-33 - param0) / 62);
        return "Add Walrus";
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_e = (Sprite[][]) null;
        if (param0 != 31960) {
          return;
        }
        field_d = null;
        field_c = null;
        field_b = null;
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          return;
        }
        SecondaryNodeHashTable.field_g = 19;
        PlaceGoldOreEditorTool.field_a = 4;
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static int getClientLoadingPercent(int param0) {
        int var1;
        if (2 > SavedDataReadRequest.field_u) {
          return 0;
        }
        var1 = 78 % ((-29 - param0) / 54);
        if (0 == AccountFormState.field_c) {
          if (!ArchiveLoadRequirement.field_i.ensureIndexLoaded((byte) 125)) {
            return 20;
          }
          if (!ArchiveLoadRequirement.field_i.tryLoadGroupByName(false, "commonui")) {
            return 40;
          }
          if (!SoftwareMesh.field_r.ensureIndexLoaded((byte) 89)) {
            return 50;
          }
          if (!SoftwareMesh.field_r.tryLoadGroupByName(false, "commonui")) {
            return 60;
          }
          if (!StrongCacheValueEntry.field_C.ensureIndexLoaded((byte) 94)) {
            return 70;
          }
          if (StrongCacheValueEntry.field_C.tryLoadAllGroups(-1)) {
            return 100;
          }
          return 80;
        }
        if (null != PacketBuffer.field_r) {
          if (!PacketBuffer.field_r.ensureIndexLoaded((byte) 125)) {
            return 14;
          }
          if (!PacketBuffer.field_r.hasGroupName(false, "")) {
            return 29;
          }
          if (!PacketBuffer.field_r.tryLoadGroupByName(false, "")) {
            return 29;
          }
        }
        if (!ArchiveLoadRequirement.field_i.ensureIndexLoaded((byte) 94)) {
          return 43;
        }
        if (!ArchiveLoadRequirement.field_i.tryLoadGroupByName(false, "commonui")) {
          return 57;
        }
        if (!SoftwareMesh.field_r.ensureIndexLoaded((byte) 104)) {
          return 71;
        }
        if (!SoftwareMesh.field_r.tryLoadGroupByName(false, "commonui")) {
          return 80;
        }
        if (!StrongCacheValueEntry.field_C.ensureIndexLoaded((byte) 115)) {
          return 82;
        }
        if (StrongCacheValueEntry.field_C.tryLoadAllGroups(-1)) {
          return 100;
        }
        return 86;
    }

    static {
        field_d = new Sprite[4];
        field_e = new Sprite[2][];
        field_a = "Resume Game";
        field_b = "Ranking: Chilly Caver";
    }
}
