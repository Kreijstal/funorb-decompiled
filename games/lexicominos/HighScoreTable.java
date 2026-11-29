/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighScoreTable extends IntrusiveNode {
    long[][] field_i;
    boolean field_k;
    int[][] field_n;
    String[][] field_j;
    int field_m;
    static String field_l;
    int field_h;
    int field_o;

    final static void updateTooltipState(int param0, String param1) {
        int stackIn_16_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = Lexicominos.field_L ? 1 : 0;
        try {
          CachedArchiveSource.field_m = CachedArchiveSource.field_m + 1;
          if (~ProxySocketConnector.field_e == param0 &&
            Base37LoginCredentials.field_e == -1) {
            ProxySocketConnector.field_e = AccountCreationState.field_b;
            Base37LoginCredentials.field_e = ResourceArchive.field_e;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(PendingHighScoreSubmission.field_p));
          } else {
            decompiledFrameRemainder0 = (PendingHighScoreSubmission.field_p == null);
          }
          if (decompiledFrameRemainder0) {
            if (!FullscreenExitController.field_b) {
              if (CachedArchiveSource.field_m >= RankingRequestQueue.field_b) {
                stackIn_16_0 = (RankingRequestQueue.field_b + DefaultTextWidgetRenderer.field_j > CachedArchiveSource.field_m) ? 1 : 0;
              } else {
                stackIn_16_0 = 0;
              }
            } else {
              stackIn_16_0 = 0;
            }
            var2_int = stackIn_16_0;
            if (param1 == null) {
              CachedArchiveSource.field_m = 0;
            } else {
              if (FullscreenExitController.field_b) {
                CachedArchiveSource.field_m = RankingRequestQueue.field_b;
              } else {
                if (var2_int == 0) {
                  CachedArchiveSource.field_m = 0;
                } else {
                  CachedArchiveSource.field_m = RankingRequestQueue.field_b;
                }
              }
            }
            WordTileAnimation.field_r = Base37LoginCredentials.field_e;
            if (param1 == null) {
              if (var2_int != 0) {
                FullscreenExitController.field_b = true;
              }
            } else {
              FullscreenExitController.field_b = false;
            }
            WeightedLruCache.field_g = ProxySocketConnector.field_e;
          }
          if (!FullscreenExitController.field_b &&
            RankingRequestQueue.field_b > CachedArchiveSource.field_m &&
            OrbCoinArtwork.field_c) {
            CachedArchiveSource.field_m = 0;
            WordTileAnimation.field_r = Base37LoginCredentials.field_e;
            WeightedLruCache.field_g = ProxySocketConnector.field_e;
          }
          PendingHighScoreSubmission.field_p = param1;
          Base37LoginCredentials.field_e = -1;
          if (FullscreenExitController.field_b &&
            CachedArchiveSource.field_m == TintedButtonPainter.field_u) {
            FullscreenExitController.field_b = false;
            CachedArchiveSource.field_m = 0;
          }
          ProxySocketConnector.field_e = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("sj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        if (param0 <= 3) {
          HighScoreTable.clearStaticReferences((byte) -96);
        }
    }

    final static boolean isPointInsideRectangle(int param0, int param1, int param2, int param3, int param4, boolean param5, int param6) {
        if (!param5) {
          return false;
        }
        if (param4 < param6) {
          return false;
        }
        if (param6 + param3 <= param4) {
          return false;
        }
        if (param0 < param2) {
          return false;
        }
        if (param1 + param2 > param0) {
          return true;
        }
        return false;
    }

    HighScoreTable() {
    }

    static {
        field_l = "END";
    }
}
