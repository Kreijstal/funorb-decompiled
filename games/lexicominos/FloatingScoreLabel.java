/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FloatingScoreLabel extends IntrusiveNode {
    static ArchiveLoadingProgress field_i;
    static int field_o;
    static String field_j;
    static int field_l;
    private String field_k;
    static PacketBuffer field_m;
    private int field_h;
    int field_n;

    final void raiseAndExpireScoreLabel(byte param0) {
        int fieldTemp$0 = 0;
        if (param0 > -17) {
          field_i = (ArchiveLoadingProgress) null;
          fieldTemp$0 = this.field_h - 1;
          this.field_h = this.field_h - 1;
          if (FrameTimer.field_a.field_E > fieldTemp$0) {
            this.unlink((byte) -123);
            return;
          }
          return;
        }
        int fieldTemp$1 = this.field_h - 1;
        this.field_h = this.field_h - 1;
        if (FrameTimer.field_a.field_E <= fieldTemp$1) {
          return;
        }
        this.unlink((byte) -123);
    }

    final void drawScoreLabel(byte param0) {
        FrameTimer.field_a.drawCentred(this.field_k, this.field_n, this.field_h, 0, -1);
        if (param0 != -34) {
          this.raiseAndExpireScoreLabel((byte) -119);
        }
    }

    final static boolean pollMasterArchiveIndex(byte param0) {
        if (param0 != -53) {
          FloatingScoreLabel.pollMasterArchiveIndex((byte) 85);
          return GameMusicSelector.field_a.loadMasterIndex(-79);
        }
        return GameMusicSelector.field_a.loadMasterIndex(-79);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == -62) {
          field_j = null;
          field_m = null;
          field_i = null;
          return;
        }
        field_m = (PacketBuffer) null;
        field_j = null;
        field_m = null;
        field_i = null;
    }

    FloatingScoreLabel(int param0, int param1, int param2) {
        this.field_k = Integer.toString(param0);
        this.field_h = param2;
        this.field_n = param1;
    }

    static {
        field_j = "Please check if address is correct";
    }
}
