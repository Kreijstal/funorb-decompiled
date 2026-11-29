/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingRankingTableRequest extends IntrusiveNode {
    static String field_k;
    boolean field_j;
    static String field_f;
    int[][] field_o;
    int field_l;
    static Sprite[] field_m;
    long[][] field_g;
    String[][] field_n;
    int field_i;
    int field_h;

    final static void beginAccountMenuFade(int param0, byte param1, int param2) {
        if (param1 == 60) {
          QuickChatPhraseDefinition.field_o = param0;
          TextLineMetrics.field_e = 1;
          IsaacRandom.field_e = 0;
          FullscreenStatusDialog.field_ab = param2;
          return;
        }
        PendingRankingTableRequest.clearStaticReferences((byte) 96);
        QuickChatPhraseDefinition.field_o = param0;
        TextLineMetrics.field_e = 1;
        IsaacRandom.field_e = 0;
        FullscreenStatusDialog.field_ab = param2;
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_k = null;
        if (param0 != 35) {
          PendingRankingTableRequest.clearStaticReferences((byte) -120);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final static void setTooltipAnchor(int param0, int param1, int param2) {
        PowerupDescriptionsAndTypes.field_e = param1;
        if (param2 != 1) {
          return;
        }
        FullscreenCountdownAndTooltipState.field_n = param0;
    }

    PendingRankingTableRequest() {
    }

    static {
        field_k = "POWERUPS 1/2:";
        field_f = "Sound: ";
    }
}
