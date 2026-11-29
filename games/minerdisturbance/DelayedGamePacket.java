/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedGamePacket extends IntrusiveNode {
    byte[] field_s;
    long field_o;
    static ClientConnectionState field_r;
    int field_q;
    static long field_n;
    static String field_p;
    static String[][] field_t;

    final static void resetMineHintHistory(int param0) {
        PlaceMythEditorTool.field_c = new MineHintHistory();
        if (null == GrowableIntArray.field_j) {
          return;
        }
        GrowableIntArray.field_j = new MineHintHistory();
        if (param0 != 0) {
          field_p = (String) null;
        }
        SpriteFrameLoader.saveMineHintHistory(-30833);
    }

    final static void handleRankingResponse(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        RankingQuery var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String[][] var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        CipherPacketBuffer var14 = null;
        int[][] var18 = null;
        int var6_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var12 = MinerDisturbance.field_ab;
        try {
          var14 = IncomingGamePacketState.field_a;
          var2 = var14.readUnsignedByte((byte) -54);
          if (param0 != -105) {
            return;
          }
          var3 = (RankingQuery) (PendingRankingQueries.field_a.beginForward(100));
          while (var3 != null) {
            if (var3.field_r != var2) {
              var3 = (RankingQuery) (PendingRankingQueries.field_a.nextForward((byte) 56));
              continue;
            }
            break;
          }
          if (var3 == null) {
            ClientConnectionSupport.closeGameConnection(-68);
            return;
          }
          var4 = var14.readUnsignedByte((byte) -54);
          if (0 != var4) {
            var5 = var3.field_q;
            MarkerSliderRenderer.field_b[0] = CheckboxWidget.field_J;
            for (var6_int = 1; var6_int < var4; var6_int++) {
              MarkerSliderRenderer.field_b[var6_int] = var14.readString(false);
            }
            PlaceIceEditorTool.ensureRankingWorkspace(var4, 11760, var5);
            for (var6_intLifetime1 = 0; var6_intLifetime1 < var4; var6_intLifetime1++) {
              CsvAndClientPacketSupport.readPackedScoreRow((byte) -86, (PacketBuffer) (var14));
              if (var6_intLifetime1 != 0) {
                WhirlpoolHasher.appendRankingRow(MarkerSliderRenderer.field_c, PlaceEffluviumOreEditorTool.field_h, var6_intLifetime1, true, DialogFadeOutState.field_b, ArchiveProvider.field_b);
              } else {
                WhirlpoolHasher.appendRankingRow(MarkerSliderRenderer.field_c, PlaceEffluviumOreEditorTool.field_h, var6_intLifetime1, true, DialogFadeOutState.field_b, ArchiveProvider.field_b);
              }
            }
            ClientConnectionSupport.sortRankingRows(var5, -14391);
            var6 = new String[2][var5];
            var18 = new int[2][4 * var5];
            var8 = MineAchievementDescriptions.field_c;
            var9 = 0;
            var10 = 0;
            while (var9 < var8) {
              var11 = BoundedRandomAccessFile.field_a[var9];
              var6[0][var10] = MarkerSliderRenderer.field_b[var11];
              var18[0][var10 * 4] = IntrusiveNode.field_h[var11];
              var18[0][4 * var10 + 1] = ContentTransitionDialog.field_db[var11];
              var18[0][2 + 4 * var10] = ClientPlatformState.field_c[var11];
              var18[0][var10 * 4 + 3] = ToggleEndGameScreenAction.field_a[var11];
              if (AwtRasterBuffer.matchesLocalDisplayName(-27933, MarkerSliderRenderer.field_b[var11]) &&
                ToggleEndGameScreenAction.field_a[var11] + (ContentTransitionDialog.field_db[var11] + ClientPlatformState.field_c[var11]) == 0) {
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
              var11Lifetime1 = BoundedRandomAccessFile.field_a[var9Lifetime1 + var5];
              var6[1][var13] = MarkerSliderRenderer.field_b[var11Lifetime1];
              var18[1][4 * var13] = IntrusiveNode.field_h[var11Lifetime1];
              var18[1][4 * var13 + 1] = ContentTransitionDialog.field_db[var11Lifetime1];
              var18[1][var13 * 4 + 2] = ClientPlatformState.field_c[var11Lifetime1];
              var18[1][3 + var13 * 4] = ToggleEndGameScreenAction.field_a[var11Lifetime1];
              if (AwtRasterBuffer.matchesLocalDisplayName(-27933, MarkerSliderRenderer.field_b[var11Lifetime1]) &&
                ToggleEndGameScreenAction.field_a[var11Lifetime1] + ClientPlatformState.field_c[var11Lifetime1] + ContentTransitionDialog.field_db[var11Lifetime1] == 0) {
                var6[1][var13] = null;
                var13--;
              }
              var9Lifetime1++;
              var13++;
            }
            var3.unlink(34);
            return;
          }
          var3.unlink(34);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var1), "jn.C(" + param0 + ')');
        }
    }

    final static Sprite loadNamedRgbSprite(String param0, int param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        ResourceArchive var6 = null;
        Sprite stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -29553) {
            var6 = (ResourceArchive) null;
            DelayedGamePacket.loadNamedRgbSprite((String) null, -42, (String) null, (ResourceArchive) null);
          }
          var4_int = param3.getGroupIdByName(-118, param2);
          var5 = param3.getFileIdByName(param0, var4_int, param1 ^ 29451);
          stackIn_3_0 = MineMusicSelection.loadFirstRgbSpriteById(var5, var4_int, param3, 2);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("jn.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_p = null;
        int var1 = 23 % ((28 - param0) / 56);
        field_r = null;
        field_t = (String[][]) null;
    }

    DelayedGamePacket(long param0, int param1, byte[] param2) {
        try {
          this.field_s = param2;
          this.field_o = param0;
          this.field_q = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "jn.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = "Look sharp in this greaseproof suit. This fetching non-stick two piece will let you swim through oil as if it were water.";
        field_r = new ClientConnectionState();
        field_t = new String[][]{null, new String[]{"Freezing water: Sparkling water is so cold, it will start to freeze you. Unless you've packed a jumper or picked one up, you should try not stay in it for too long."}};
    }
}
