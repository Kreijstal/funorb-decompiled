/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TowerProjectionSetup {
    static String field_g;
    static int[] field_e;
    static int[][] field_a;
    static boolean field_i;
    static String field_c;
    static Sprite[][][][] field_d;
    static boolean field_h;
    static int[] field_f;
    static int[][][] field_j;
    static int field_b;

    final static void initializeTowerProjection(int param0, int param1) {
        int var2;
        SpriteAndPanelRenderSupport.field_i = null;
        var2 = 32 + 4 * param0;
        SavedRasterState.field_m = null;
        if (param1 != -22081) {
          return;
        }
        SavedRasterState.field_m = new TowerSceneRenderer(var2, param0);
        SpriteAndPanelRenderSupport.field_i = SavedRasterState.field_m;
        if (IntHashTable.field_a == null) {
          WeightedCacheEntry.initializeAbsoluteSineTable((byte) -81);
        }
        if (CrossfadingMidiPcmStream.field_m == null) {
          PacketBuffer.initializeFixedPointCosineTable(-7668);
        }
        if (null == IsaacPacketBuffer.field_z) {
          StandardContentDialog.initializeFixedPointTangentTable(115);
        }
        if (null == ResourceArchive.field_j) {
          ClientClockAndInterfaceSupport.initializeFixedPointReciprocals((byte) 50);
        }
        if (null != WeightedLruCache.field_c[param0] &&
          !ClientTimingAndPlayback.field_a) {
          LevelDecoder.decodeLevelEntities(false, WeightedLruCache.field_c[param0], param1 ^ -2282, false);
        }
        SavedRasterState.field_m.rebuildTowerColumnProjection((byte) 63);
        SavedRasterState.field_m.buildCroppedTowerSpriteCache(param1 + 22083, param0);
    }

    final static boolean isEmailAvailabilityPending(byte param0) {
        if (param0 > -44) {
          return false;
        }
        return !HighscoreSubmission.field_k.hasAvailabilityReply(0) ? true : false;
    }

    final static int countSetBits(int param0, int param1) {
        param0 = (param0 & 1431655765) + (param1 & param0 >>> 1);
        param0 = (param0 & 858993459) + (-1288490189 & param0 >>> 2);
        param0 = (param0 >>> 4) + param0 & 252645135;
        param0 = param0 + (param0 >>> 8);
        param0 = param0 + (param0 >>> 16);
        return 255 & param0;
    }

    final static Object storeBytes(boolean param0, boolean param1, byte[] param2) {
        DirectByteStorage var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_2_0 = null;
        DirectByteStorage stackIn_5_0 = null;
        Object stackIn_8_0 = null;
        byte[] stackIn_11_0 = null;
        byte[] stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == null) {
            stackIn_2_0 = null;
            return stackIn_2_0;
          }
          if (param2.length > 136) {
            var3 = new DirectByteStorage();
            ((ByteStorage) ((Object) var3)).setBytes(50, param2);
            stackIn_5_0 = var3;
            return stackIn_5_0;
          }
          if (param0) {
            stackIn_8_0 = (Object) null;
            return stackIn_8_0;
          }
          if (!param1) {
            stackIn_13_0 = (byte[]) (param2);
            return stackIn_13_0;
          }
          stackIn_11_0 = StripedProgressWidget.copyBytes(param2, -48);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ah.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_a = (int[][]) null;
        field_f = null;
        field_j = (int[][][]) null;
        field_e = null;
        field_c = null;
        field_d = (Sprite[][][][]) null;
        if (param0 <= 26) {
          field_g = (String) null;
          return;
        }
    }

    final static void resendPendingLevelProgressPackets(byte param0, int param1) {
        int var3 = 0;
        LevelProgressRequest var4 = null;
        LevelResultSubmission var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          var5 = (LevelResultSubmission) (NumericLoginCredentials.field_d.first((byte) 118));
          if (param0 != -86) {
            field_i = true;
          }
          while (var5 != null) {
            HighscoreQuery.writeLevelResultSubmission(param1, var5, -15024);
            var5 = (LevelResultSubmission) (NumericLoginCredentials.field_d.next(-270));
          }
          var4 = (LevelProgressRequest) (MatchingFieldValidator.field_q.first((byte) -18));
          while (var4 != null) {
            RankingQuery.writeLevelProgressQuery(var4, 2, param1);
            var4 = (LevelProgressRequest) (MatchingFieldValidator.field_q.next(param0 ^ 344));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "ah.D(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_a = new int[][]{new int[]{3, 2, 2, 6, 2, 0, 6}, new int[]{2, 4, 6, 6, 5, 5, 0}, new int[]{3, 2, 4, 6, 3, 0, 6}};
        field_i = false;
        field_d = new Sprite[9][8][3][];
        field_h = false;
        field_e = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647, -1};
        field_f = new int[]{20, 30, 40};
        field_c = "This password contains repeated characters, and would be easy to guess";
        field_j = new int[][][]{new int[][]{new int[]{40, 40, 40, 40, 40, 40}, new int[]{0}, new int[]{0}, new int[]{40, 40, 40, 40, 40, 40}, new int[]{0}, new int[]{0}, new int[]{0}}, new int[][]{new int[]{60, 60, 60, 60, 60, 60}, new int[]{60, 60, 60, 60, 60}, new int[]{60, 60, 60, 60}, new int[]{0}, new int[]{0}, new int[]{60, 60, 60, 60, 60, 60, 60}, new int[]{0}}, new int[][]{new int[]{30, 30, 30, 30, 30, 30}, new int[]{0}, new int[]{0}, new int[]{0}, new int[]{30, 30, 30, 30, 30, 30}, new int[]{0}, new int[]{30, 30, 30, 30, 30, 30}}};
    }
}
