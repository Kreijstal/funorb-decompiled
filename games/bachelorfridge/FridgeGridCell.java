/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeGridCell {
    static long field_a;
    byte field_d;
    static int[][] field_c;
    static int[] field_b;
    int field_e;
    static String field_g;
    FridgeFoodItem field_f;

    final static void readLeaderboardResponse(byte param0) {
        String[][] dupTemp$0 = null;
        int[][] dupTemp$1 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        LeaderboardQueryResult var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        BitPacketBuffer var14 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = BachelorFridge.field_y;
        try {
          var14 = BrickPatternOperator.field_m;
          var2 = var14.readUnsignedByte(16711935);
          var3 = (LeaderboardQueryResult) (LeaderboardRequestAndNoticeState.field_f.beginForward((byte) 90));
          if (param0 < 98) {
            return;
          }
          while (var3 != null) {
            if (var2 != var3.field_o) {
              var3 = (LeaderboardQueryResult) (LeaderboardRequestAndNoticeState.field_f.nextForward(0));
              continue;
            }
            break;
          }
          if (var3 == null) {
            GameStartedAndIgnoreListState.closeAccountTransport((byte) -113);
            return;
          }
          var4 = var14.readUnsignedByte(16711935);
          if (var4 != 0) {
            PasswordSubstringAndLoginState.field_a[0] = CreatureViewerTutorialLesson.field_l;
            var5 = var3.field_i;
            for (var6_int = 1; var4 > var6_int; var6_int++) {
              PasswordSubstringAndLoginState.field_a[var6_int] = var14.readString(80);
            }
            LobbyEntryStyleAndIconState.ensureParallelLayoutArrays(var5, -10410, var4);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              FridgeDoorArtworkAndPackedState.readPackedScoreRow(var14, 2064384);
              if (var6_intLifetime1 == 0) {
                var3.field_h = CreaturePartAnimationReference.field_a;
                var3.field_f = ChatComposerState.field_b;
                var3.field_l = TextureEllipse.field_k;
                var3.field_j = ClientSurfaceAndLobbyLabels.field_g;
                MemberAccessMessages.appendRankingRecord(var6_intLifetime1, ClientSurfaceAndLobbyLabels.field_g, CreaturePartAnimationReference.field_a, false, TextureEllipse.field_k, ChatComposerState.field_b);
              } else {
                MemberAccessMessages.appendRankingRecord(var6_intLifetime1, ClientSurfaceAndLobbyLabels.field_g, CreaturePartAnimationReference.field_a, false, TextureEllipse.field_k, ChatComposerState.field_b);
              }
            }
            FridgeFoodItem.sortAndLimitRankingRows(8766, var5);
            dupTemp$0 = new String[2][var5];
            var3.field_k = dupTemp$0;
            var6 = dupTemp$0;
            dupTemp$1 = new int[2][var5 * 4];
            var3.field_g = dupTemp$1;
            var7 = dupTemp$1;
            var8 = DirectionalCreatureParticleSweep.field_l;
            var9 = 0;
            var10 = 0;
            while (var8 > var9) {
              var11 = EmbossOperator.field_k[var9];
              var6[0][var10] = PasswordSubstringAndLoginState.field_a[var11];
              var7[0][4 * var10] = ChatComposerState.field_a[var11];
              var7[0][1 + var10 * 4] = CartoonExplosionSprites.field_a[var11];
              var7[0][2 + var10 * 4] = BattleResultsTutorialLesson.field_o[var11];
              var7[0][3 + var10 * 4] = ContentTransitionDialog.field_X[var11];
              if (FridgeControlsTutorialLesson.matchesLocalPlayerName((byte) 52, PasswordSubstringAndLoginState.field_a[var11]) &&
                0 == BattleResultsTutorialLesson.field_o[var11] + CartoonExplosionSprites.field_a[var11] + ContentTransitionDialog.field_X[var11]) {
                var6[0][var10] = null;
                var10--;
              }
              var9++;
              var10++;
            }
            var9Lifetime1 = 0;
            var13 = 0;
            var10Lifetime1 = var13;
            while (var9Lifetime1 < var8) {
              var11Lifetime1 = EmbossOperator.field_k[var5 + var9Lifetime1];
              var6[1][var13] = PasswordSubstringAndLoginState.field_a[var11Lifetime1];
              var7[1][4 * var13] = ChatComposerState.field_a[var11Lifetime1];
              var7[1][4 * var13 + 1] = CartoonExplosionSprites.field_a[var11Lifetime1];
              var7[1][4 * var13 + 2] = BattleResultsTutorialLesson.field_o[var11Lifetime1];
              var7[1][4 * var13 + 3] = ContentTransitionDialog.field_X[var11Lifetime1];
              if (FridgeControlsTutorialLesson.matchesLocalPlayerName((byte) 52, PasswordSubstringAndLoginState.field_a[var11Lifetime1]) &&
                BattleResultsTutorialLesson.field_o[var11Lifetime1] + (CartoonExplosionSprites.field_a[var11Lifetime1] + ContentTransitionDialog.field_X[var11Lifetime1]) == 0) {
                var6[1][var13] = null;
                var13--;
              }
              var9Lifetime1++;
              var13++;
            }
          }
          var3.field_p = true;
          var3.unlink(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "wda.C(" + param0 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 != 4) {
          return;
        }
        field_c = (int[][]) null;
        field_g = null;
        field_b = null;
    }

    final boolean placeFoodOnFridgeTile(boolean param0, FridgeFoodItem param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == null) {
            return false;
          }
          if (this.field_f != null &&
            this.field_f.field_a) {
            return false;
          }
          this.field_f = param1;
          this.field_f.randomizeMouldPattern((byte) -83);
          if (!param0) {
            return true;
          }
          field_g = (String) null;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("wda.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    FridgeGridCell(byte param0, int param1) {
        this.field_d = param0;
        this.field_e = param1;
    }

    FridgeGridCell(PacketBuffer param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_d = param0.readByte(true);
          this.field_e = param0.readUnsignedByte(16711935);
          if (param0.readByte(true) != -1) {
            param0.position = param0.position - 1;
            this.field_f = new FridgeFoodItem(param0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("wda.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_g = "Wait...";
        field_b = new int[24];
    }
}
