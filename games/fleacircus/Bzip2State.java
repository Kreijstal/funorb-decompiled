/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    static String field_G;
    boolean[] field_a;
    int field_p;
    int field_j;
    int field_q;
    int field_z;
    int[] field_d;
    byte[] field_s;
    boolean[] field_F;
    byte[] field_g;
    int[][] field_h;
    byte[] field_c;
    int field_D;
    int field_o;
    int[] field_x;
    int[] field_b;
    byte[] field_B;
    static String[] field_e;
    int field_I;
    int field_k;
    static int field_A;
    int[][] field_m;
    int field_H;
    int field_E;
    int field_n;
    int field_y;
    int field_t;
    byte[] field_f;
    int[][] field_w;
    byte[][] field_v;
    int field_u;
    byte field_C;
    byte[] field_r;
    int field_l;
    int[] field_i;

    public static void clearBzip2StateReferences(boolean param0) {
        field_G = null;
        field_e = null;
        if (!param0) {
          Bzip2State.floorModPositiveDivisor(-115, true, 120);
        }
    }

    final static int floorModPositiveDivisor(int param0, boolean param1, int param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (param1) {
          var3 = param0 - 1 & param2 >> 31;
          return (param2 + (param2 >>> 31)) % param0 + var3;
        }
        Bzip2State.floorModPositiveDivisor(-119, true, -99);
        var3Lifetime1 = param0 - 1 & param2 >> 31;
        return (param2 + (param2 >>> 31)) % param0 + var3Lifetime1;
    }

    final static void registerAnimatedLevelTile(int param0, int param1, int param2, int param3, int param4) {
        GrowableIntArray.field_h[LevelPreviewSupport.field_a] = param3;
        ArchiveSourceManager.field_e[LevelPreviewSupport.field_a] = param0;
        PcmResampler.field_c[LevelPreviewSupport.field_a] = param4;
        ReflectionCheckRequest.field_u[LevelPreviewSupport.field_a] = param2;
        FadingTooltip.field_s[LevelPreviewSupport.field_a] = 0;
        LevelPreviewSupport.field_a = LevelPreviewSupport.field_a + 1;
        if (param1 <= 122) {
          field_G = (String) null;
        }
    }

    final static String getStartupLoadingMessage(int param0) {
        if (MarkerSliderPainter.field_k < 2) {
          return AwardServiceSupport.field_a;
        }
        if (HighscorePlayerEntry.field_a != null) {
          if (!HighscorePlayerEntry.field_a.ensureIndexLoaded((byte) -98)) {
            return ChatMessage.field_a;
          }
          return AccountServiceResult.field_a;
        }
        if (!BoundedRandomAccessFile.field_d.ensureIndexLoaded((byte) -117)) {
          return SecondaryNodeQueue.field_f;
        }
        if (!BoundedRandomAccessFile.field_d.tryLoadGroupByName("commonui", -114)) {
          return IterableNodeHashTable.field_e + " - " + BoundedRandomAccessFile.field_d.getGroupLoadPercentByName(param0 + 1851, "commonui") + "%";
        }
        if (param0 != -1917) {
          return (String) null;
        }
        if (!PendingBinarySubmission.field_l.ensureIndexLoaded((byte) -100)) {
          return MusicPatchEnvelope.field_j;
        }
        if (!PendingBinarySubmission.field_l.tryLoadGroupByName("commonui", param0 + 1793)) {
          return AlternateUsernameLoginCredentials.field_q + " - " + PendingBinarySubmission.field_l.getGroupLoadPercentByName(param0 ^ 1851, "commonui") + "%";
        }
        if (!LoginCredentials.field_d.ensureIndexLoaded((byte) -108)) {
          return IterableNodeHashTable.field_h;
        }
        if (!LoginCredentials.field_d.tryLoadAllGroups(-75)) {
          return EmailValidationError.field_b + " - " + LoginCredentials.field_d.getArchiveLoadPercent((byte) -43) + "%";
        }
        return RichTextWidget.field_L;
    }

    Bzip2State() {
        this.field_s = new byte[256];
        this.field_p = 0;
        this.field_d = new int[257];
        this.field_B = new byte[18002];
        this.field_a = new boolean[16];
        this.field_w = new int[6][258];
        this.field_F = new boolean[256];
        this.field_g = new byte[18002];
        this.field_x = new int[6];
        this.field_b = new int[16];
        this.field_m = new int[6][258];
        this.field_h = new int[6][258];
        this.field_f = new byte[4096];
        this.field_v = new byte[6][258];
        this.field_i = new int[256];
        this.field_u = 0;
    }

    static {
        field_e = new String[]{"Showing by rating", "Showing by win percentage"};
        field_G = "Waiting for levels";
    }
}
