/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class AsyncRequest extends DualLinkNode {
    boolean field_q;
    volatile boolean field_w;
    static ViewportSizingController field_u;
    static OverlayAndLoadingStatus field_t;
    static String field_s;
    boolean field_v;
    static String field_r;
    static char[] field_o;
    static GameScreen[] field_p;

    abstract byte[] getData(int param0);

    public static void clearStaticReferences(int param0) {
        field_t = null;
        if (param0 > 13) {
          field_o = null;
          field_u = null;
          field_r = null;
          field_p = null;
          field_s = null;
          return;
        }
        AsyncRequest.clearStaticReferences(103);
        field_o = null;
        field_u = null;
        field_r = null;
        field_p = null;
        field_s = null;
    }

    abstract int getProgressPercent(byte param0);

    final static void prepareRankingWorkspace(int param0, int param1, int param2) {
        if (null == PendingRankingTableRequest.field_j ||
          !(PendingRankingTableRequest.field_j.length >= param0)) {
          PendingRankingTableRequest.field_j = new int[param0 * 2];
        }
        if (SpriteState.field_u == null) {
          SpriteState.field_u = new int[2 * param0];
          if (TrackTileSprites.field_q == null ||
            !(TrackTileSprites.field_q.length >= param0)) {
            TrackTileSprites.field_q = new int[2 * param0];
          }
          if (null == AppletAndRankingState.field_a ||
            !(AppletAndRankingState.field_a.length >= param0)) {
            AppletAndRankingState.field_a = new int[param0 * 2];
          }
          if (SpriteBackedWidgetStyle.field_b == null ||
            !(param0 <= SpriteBackedWidgetStyle.field_b.length)) {
            SpriteBackedWidgetStyle.field_b = new int[param0 * 2];
          }
          if (null == TextLineMetrics.field_e ||
            !(TextLineMetrics.field_e.length >= param0)) {
            TextLineMetrics.field_e = new int[2 * param0];
          }
          if (null == ValidatedTextField.field_Y ||
            !(ValidatedTextField.field_Y.length >= param0 + param2)) {
            ValidatedTextField.field_Y = new int[2 * (param2 + param0)];
          }
          if (param1 == -14032) {
            if (SpriteBackedButtonRenderer.field_r == null ||
              !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
              SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
            }
          } else {
            field_p = (GameScreen[]) null;
            if (SpriteBackedButtonRenderer.field_r == null ||
              !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
              SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
            }
          }
        } else {
          if (SpriteState.field_u.length < param0) {
            SpriteState.field_u = new int[2 * param0];
            if (TrackTileSprites.field_q == null ||
              !(TrackTileSprites.field_q.length >= param0)) {
              TrackTileSprites.field_q = new int[2 * param0];
            }
            if (null == AppletAndRankingState.field_a ||
              !(AppletAndRankingState.field_a.length >= param0)) {
              AppletAndRankingState.field_a = new int[param0 * 2];
            }
            if (SpriteBackedWidgetStyle.field_b == null ||
              !(param0 <= SpriteBackedWidgetStyle.field_b.length)) {
              SpriteBackedWidgetStyle.field_b = new int[param0 * 2];
            }
            if (null == TextLineMetrics.field_e ||
              !(TextLineMetrics.field_e.length >= param0)) {
              TextLineMetrics.field_e = new int[2 * param0];
            }
            if (null == ValidatedTextField.field_Y) {
              ValidatedTextField.field_Y = new int[2 * (param2 + param0)];
              if (param1 != -14032) {
                field_p = (GameScreen[]) null;
              }
              if (SpriteBackedButtonRenderer.field_r == null ||
                !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
              }
            } else {
              if (ValidatedTextField.field_Y.length < param0 + param2) {
                ValidatedTextField.field_Y = new int[2 * (param2 + param0)];
                if (param1 != -14032) {
                  field_p = (GameScreen[]) null;
                }
                if (SpriteBackedButtonRenderer.field_r == null ||
                  !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                  SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
                }
              } else {
                if (param1 == -14032) {
                  if (SpriteBackedButtonRenderer.field_r == null ||
                    !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                    SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
                  }
                } else {
                  field_p = (GameScreen[]) null;
                  if (SpriteBackedButtonRenderer.field_r == null ||
                    !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                    SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
                  }
                }
              }
            }
          } else {
            if (TrackTileSprites.field_q == null ||
              !(TrackTileSprites.field_q.length >= param0)) {
              TrackTileSprites.field_q = new int[2 * param0];
            }
            if (null == AppletAndRankingState.field_a) {
              AppletAndRankingState.field_a = new int[param0 * 2];
              if (SpriteBackedWidgetStyle.field_b == null ||
                !(param0 <= SpriteBackedWidgetStyle.field_b.length)) {
                SpriteBackedWidgetStyle.field_b = new int[param0 * 2];
              }
              if (null == TextLineMetrics.field_e ||
                !(TextLineMetrics.field_e.length >= param0)) {
                TextLineMetrics.field_e = new int[2 * param0];
              }
              if (null == ValidatedTextField.field_Y ||
                !(ValidatedTextField.field_Y.length >= param0 + param2)) {
                ValidatedTextField.field_Y = new int[2 * (param2 + param0)];
              }
              if (param1 != -14032) {
                field_p = (GameScreen[]) null;
              }
              if (SpriteBackedButtonRenderer.field_r == null ||
                !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
              }
            } else {
              if (AppletAndRankingState.field_a.length >= param0) {
                if (SpriteBackedWidgetStyle.field_b == null ||
                  !(param0 <= SpriteBackedWidgetStyle.field_b.length)) {
                  SpriteBackedWidgetStyle.field_b = new int[param0 * 2];
                }
                if (null == TextLineMetrics.field_e ||
                  !(TextLineMetrics.field_e.length >= param0)) {
                  TextLineMetrics.field_e = new int[2 * param0];
                }
                if (null == ValidatedTextField.field_Y ||
                  !(ValidatedTextField.field_Y.length >= param0 + param2)) {
                  ValidatedTextField.field_Y = new int[2 * (param2 + param0)];
                }
                if (param1 != -14032) {
                  field_p = (GameScreen[]) null;
                }
                if (SpriteBackedButtonRenderer.field_r == null ||
                  !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                  SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
                }
              } else {
                AppletAndRankingState.field_a = new int[param0 * 2];
                if (SpriteBackedWidgetStyle.field_b == null ||
                  !(param0 <= SpriteBackedWidgetStyle.field_b.length)) {
                  SpriteBackedWidgetStyle.field_b = new int[param0 * 2];
                }
                if (null == TextLineMetrics.field_e ||
                  !(TextLineMetrics.field_e.length >= param0)) {
                  TextLineMetrics.field_e = new int[2 * param0];
                }
                if (null == ValidatedTextField.field_Y ||
                  !(ValidatedTextField.field_Y.length >= param0 + param2)) {
                  ValidatedTextField.field_Y = new int[2 * (param2 + param0)];
                }
                if (param1 != -14032) {
                  field_p = (GameScreen[]) null;
                }
                if (SpriteBackedButtonRenderer.field_r == null ||
                  !(SpriteBackedButtonRenderer.field_r.length >= param0)) {
                  SpriteBackedButtonRenderer.field_r = new boolean[param0 * 2];
                }
              }
            }
          }
        }
        GzipDecompressor.field_d = -2147483648;
        IntHashTable.field_c = 0;
        DraggableWidgetContainer.field_U = 2147483647;
        DiskCacheWorker.field_b = -2147483648;
        RotatedTrackSpriteFrames.field_d = 2147483647;
    }

    AsyncRequest() {
        this.field_w = true;
    }

    static {
        field_u = null;
        field_s = "Account created successfully!";
        field_t = new OverlayAndLoadingStatus();
        field_o = new char[128];
        field_r = null;
        field_p = new GameScreen[17];
    }
}
