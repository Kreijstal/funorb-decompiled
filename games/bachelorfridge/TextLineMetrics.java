/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    int field_d;
    int field_c;
    static Sprite[] field_b;
    int[] field_a;

    final int findNearestCharacterIndex(int param0, int param1) {
        int var3 = 0;
        int var4;
        var4 = BachelorFridge.field_y;
        if (this.field_a != null &&
          this.field_a.length != 0) {
          for (var3 = 1; var3 < this.field_a.length; var3++) {
            if ((this.field_a[var3 - 1] + this.field_a[var3] >> 1) > param0) {
              return -1 + var3;
            }
          }
          if (param1 != 0) {
            TextLineMetrics.clearStaticReferences((byte) 105);
          }
          return -1 + this.field_a.length;
        }
        return 0;
    }

    final int getRightX(int param0) {
        int stackIn_6_0 = 0;
        if (param0 != 0) {
          return 72;
        }
        if (null != this.field_a &&
          0 != this.field_a.length) {
          stackIn_6_0 = this.field_a[this.field_a.length - 1];
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    final static void tickLobbyListEntries(byte param0) {
        RuntimeException decompiledCaughtException = null;
        LobbyPlayerEntry var1 = null;
        LobbyGameRosterEntry var1_ref = null;
        RuntimeException var1_ref2 = null;
        int var2 = 0;
        int var3 = 0;
        LobbyPlayerEntry var1Lifetime1;
        var3 = BachelorFridge.field_y;
        try {
          var1 = (LobbyPlayerEntry) (SpectatorListState.field_l.beginForward((byte) 90));
          while (var1 != null) {
            if (0 < var1.field_Mb) {
              var1.field_Mb = var1.field_Mb - 1;
              if (var1.field_Mb == 0) {
                var1.field_yb = 0;
                if (var1.isDetachedFromSecondaryList((byte) 21)) {
                  var1.unlink(false);
                }
              }
            }
            var1 = (LobbyPlayerEntry) (SpectatorListState.field_l.nextForward(0));
          }
          var1_ref = (LobbyGameRosterEntry) (NumericDateInputWidget.field_M.beginForward((byte) 90));
          while (var1_ref != null) {
            if (var1_ref.field_Mb > 0) {
              var1_ref.field_Mb = var1_ref.field_Mb - 1;
              if (var1_ref.field_Mb == 0) {
                var1_ref.field_ec = 0;
                if (var1_ref.isUnlinkedLobbyGame(26)) {
                  var1_ref.unlink(false);
                }
              }
            }
            var1_ref = (LobbyGameRosterEntry) (NumericDateInputWidget.field_M.nextForward(0));
          }
          var1Lifetime1 = (LobbyPlayerEntry) (LobbyListAndActionState.field_g.beginForward((byte) 90));
          while (var1Lifetime1 != null) {
            if (var1Lifetime1.field_Mb <= 0) {
              var1Lifetime1 = (LobbyPlayerEntry) (LobbyListAndActionState.field_g.nextForward(0));
              continue;
            }
            var1Lifetime1.field_Mb = var1Lifetime1.field_Mb - 1;
            if (0 == var1Lifetime1.field_Mb) {
              var1Lifetime1.field_yb = 0;
              if (var1Lifetime1.isDetachedFromSecondaryList((byte) 21)) {
                var1Lifetime1.unlink(false);
              }
            }
            var1Lifetime1 = (LobbyPlayerEntry) (LobbyListAndActionState.field_g.nextForward(0));
          }
          var2 = -100 % ((param0 + 66) / 37);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref2), "mla.D(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 < 52) {
          TextLineMetrics.clearStaticReferences((byte) -89);
        }
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_d = param1;
        this.field_c = param0;
        this.field_a = new int[1 + param2];
    }

    static {
    }
}
