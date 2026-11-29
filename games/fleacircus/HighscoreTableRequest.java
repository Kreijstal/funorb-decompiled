/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreTableRequest extends IntrusiveNode {
    boolean field_l;
    static boolean field_j;
    static WidgetTheme field_n;
    int[][] field_p;
    int field_k;
    int field_t;
    long[][] field_u;
    static LoginProtocolState field_r;
    static String field_o;
    String[][] field_i;
    int field_q;
    static int field_s;
    static int field_m;

    public static void resetStaticState(int param0) {
        if (param0 > 3) {
          field_n = null;
          field_o = null;
          field_r = null;
          return;
        }
        field_j = false;
        field_n = null;
        field_o = null;
        field_r = null;
    }

    final static void renderSelectedLevelPreview(int param0) {
        if (null == IntHashTable.field_b) {
          IntHashTable.field_b = new RgbSprite(640, 336);
          IntHashTable.field_b.bindAsRenderTarget();
          LevelPreviewSupport.drawLevelPreviewBoard((byte) -118, ResourceArchive.field_c.field_x, fleas.field_E);
          ArchiveProvider.field_b.setAsRasterTarget((byte) 71);
          if (param0 != 336) {
            HighscoreTableRequest.resetStaticState(-25);
            return;
          }
          return;
        }
        IntHashTable.field_b.bindAsRenderTarget();
        LevelPreviewSupport.drawLevelPreviewBoard((byte) -118, ResourceArchive.field_c.field_x, fleas.field_E);
        ArchiveProvider.field_b.setAsRasterTarget((byte) 71);
        if (param0 == 336) {
          return;
        }
        HighscoreTableRequest.resetStaticState(-25);
    }

    HighscoreTableRequest() {
    }

    static {
        field_o = "Logging in...";
        field_r = new LoginProtocolState();
        field_m = 640;
    }
}
