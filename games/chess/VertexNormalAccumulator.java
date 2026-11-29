/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class VertexNormalAccumulator {
    static volatile int field_b;
    int field_j;
    int field_i;
    static int[] field_k;
    static int field_a;
    int field_d;
    static ChessMatchStatsSubmission field_e;
    static int field_c;
    static int[][] field_h;
    static int field_f;
    int field_g;

    final static void beginLoginWithEnteredCredentials(int param0, String param1, String param2) {
        try {
          LoginProgressAndTextSupport.showLoginProgressForCredentials(false, param2, -5136, param1);
          int var3_int = 59 % ((param0 - 43) / 38);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "cb.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          return;
        }
        field_e = null;
        field_k = null;
        field_h = (int[][]) null;
    }

    final static void applyQueuedKeyboardChanges(byte param0) {
        Object var1 = null;
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Chess.field_G;
        try {
          var1 = ChatVisibilityAndAccountResultState.field_d;
          synchronized (var1) {
            EncodedNameLoginCredentials.field_h = SpriteStateButton.field_y;
            ImageProducerRasterBuffer.field_o = ImageProducerRasterBuffer.field_o + 1;
            if (0 > AccountAndLobbyOverlaySupport.field_e) {
              for (var2 = 0; var2 < 112; var2++) {
                ScrollableLobbyPane.field_Jb[var2] = false;
              }
              AccountAndLobbyOverlaySupport.field_e = LobbyAssetsAndRequests.field_i;
            } else {
              while (LobbyAssetsAndRequests.field_i != AccountAndLobbyOverlaySupport.field_e) {
                var2 = IntrusiveNodeHashTable.field_h[LobbyAssetsAndRequests.field_i];
                LobbyAssetsAndRequests.field_i = 1 + LobbyAssetsAndRequests.field_i & 127;
                if (0 <= var2) {
                  ScrollableLobbyPane.field_Jb[var2] = true;
                  continue;
                }
                ScrollableLobbyPane.field_Jb[~var2] = false;
              }
            }
            SpriteStateButton.field_y = ChatContextAndLeaderboardSupport.field_e;
            if (param0 != 12) {
              field_k = (int[]) null;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "cb.B(" + param0 + ')');
        }
    }

    static {
        field_b = -1;
        field_a = 360;
        field_e = null;
    }
}
