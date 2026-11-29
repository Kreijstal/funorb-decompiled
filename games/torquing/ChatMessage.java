/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatMessage {
    String field_a;
    int field_b;
    static IndexedSprite[] field_h;
    int[] field_c;
    private long field_g;
    private int field_d;
    int field_k;
    private String field_e;
    int field_f;
    static ChatMessage[] field_j;
    private boolean field_i;

    final int getFilterCategory(byte param0) {
        if (param0 != -72) {
          this.field_g = 0L;
          if (this.field_i) {
            return 2;
          }
          if (2 == this.field_f &&
            this.field_d > 0) {
            return 2;
          }
          if (~this.field_g == ~RankingMetricSupport.field_b) {
            return 1;
          }
          if (AchievementRequirements.field_b != 2) {
            return 0;
          }
          if (!LevelRun.hasNameListEntry((byte) 83, this.field_e)) {
            return 0;
          }
          return 1;
        }
        if (this.field_i) {
          return 2;
        }
        if (2 != this.field_f) {
          if (~this.field_g == ~RankingMetricSupport.field_b) {
            return 1;
          }
          if (AchievementRequirements.field_b != 2) {
            return 0;
          }
          if (!LevelRun.hasNameListEntry((byte) 83, this.field_e)) {
            return 0;
          }
          return 1;
        }
        if (this.field_d > 0) {
          return 2;
        }
        if (~this.field_g == ~RankingMetricSupport.field_b) {
          return 1;
        }
        if (AchievementRequirements.field_b != 2) {
          return 0;
        }
        if (LevelRun.hasNameListEntry((byte) 83, this.field_e)) {
          return 1;
        }
        return 0;
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_h = null;
        if (param0 != 2) {
          field_j = (ChatMessage[]) null;
        }
    }

    ChatMessage(boolean param0) {
        this.field_b = RasterState.field_n;
        this.field_k = ShapeLineRasterizer.field_b;
        this.field_e = TranslucentSpriteLayer.field_m;
        this.field_f = NoisePermutationEntry.field_u;
        this.field_d = FullscreenNoticeType.field_a;
        this.field_i = ArchiveIndex.field_a;
        if (param0) {
          this.field_c = DelegatingCanvas.field_a;
        } else {
          this.field_c = null;
        }
        this.field_g = ReflectionCheckRequest.field_r;
        this.field_a = NanoFrameTimer.field_m;
    }

    static {
    }
}
