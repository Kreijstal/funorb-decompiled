/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class WeightedCacheEntry extends DualLinkNode {
    static int field_s;
    static boolean[] field_q;
    static String[] field_u;
    static IndexedSprite field_t;
    int field_r;
    static int[] field_p;

    final static Sprite[] buildDecodedRgbSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var10 = null;
        int[] var11 = null;
        int[] var9 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = TorChallenge.field_F ? 1 : 0;
        Sprite[] var1 = new Sprite[OfflineSessionAndSaveSupport.field_b];
        if (param0 != 204) {
          field_u = (String[]) null;
        }
        for (var2 = 0; var2 < OfflineSessionAndSaveSupport.field_b; var2++) {
          var3 = TextLayout.field_e[var2] * MusicPatchPcmStream.field_r[var2];
          var10 = NineSliceFrame.field_a[var2];
          var11 = new int[var3];
          var9 = var11;
          var5 = var9;
          for (var6 = 0; var6 < var3; var6++) {
            var5[var6] = WhirlpoolHasher.field_m[SavedProgressAndConnectionStatus.bitwiseAnd((int) var10[var6], 255)];
          }
          var1[var2] = new Sprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[var2], ImageProducerRasterBuffer.field_t[var2], MusicPatchPcmStream.field_r[var2], TextLayout.field_e[var2], var11);
        }
        TowerProjectionAndSpriteState.clearDecodedSpriteData(0);
        return var1;
    }

    abstract Object getCachedValue(byte param0);

    public static void clearCacheEntryStatics(int param0) {
        field_q = null;
        field_p = null;
        field_t = null;
        field_u = null;
        if (param0 != 18972) {
          WeightedCacheEntry.initializeAbsoluteSineTable((byte) -89);
        }
    }

    final static void drawAttackHitPuffs(int param0, int param1, int param2) {
        int var15 = 0;
        int var16 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        Sprite var14 = null;
        int var17 = 0;
        var17 = TorChallenge.field_F ? 1 : 0;
        try {
          var9 = SecondaryNodeDeque.field_a[0][0].fullWidth;
          var10 = SecondaryNodeDeque.field_a[0][0].fullHeight;
          var13 = 4;
          for (var15 = 0; var15 < 8; var15++) {
            for (var16 = 0; var16 < 3; var16++) {
              var11 = ClientTimingAndPlayback.field_c[var15][var16][4];
              if (var11 > 0 &&
                24 > var11) {
                var12 = (24 - var11) / var13;
                if (var12 >= 0 &&
                  var12 < 6) {
                  var4 = ClientTimingAndPlayback.field_c[var15][var16][2];
                  var6 = ClientTimingAndPlayback.field_c[var15][var16][3];
                  var5 = ClientTimingAndPlayback.field_c[var15][var16][1];
                  var3_int = ClientTimingAndPlayback.field_c[var15][var16][0];
                  var4 = -(256 * (var9 >> 1) / 32) + var4;
                  var3_int = var3_int + var4 / 256;
                  var4 = var4 % 256;
                  var6 = var6 - (var10 >> 1) * 256 / 64;
                  var5 = var5 + var6 / 256;
                  var6 = var6 % 256;
                  PointerAndTowerProjectionSupport.projectFractionalTowerPosition(var4, var5, param1, param0, var3_int, var6, -2140919664);
                  var14 = SecondaryNodeDeque.field_a[CommonInterfaceAssets.field_c][var12];
                  var7 = MusicPatchNode.field_n[0];
                  var8 = MusicPatchNode.field_n[2];
                  var14.drawTransparentWithOpacity(var7, var8, 160);
                }
              }
            }
          }
          if (param2 <= 35) {
            WeightedCacheEntry.buildDecodedRgbSpriteFrames(-115);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "lb.E(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    abstract boolean usesSoftReference(int param0);

    final static void initializeAbsoluteSineTable(byte param0) {
        int var9 = 0;
        double var1_double = 0.0;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var10 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var10 = TorChallenge.field_F ? 1 : 0;
        try {
          IntHashTable.field_a = new int[2048];
          var7 = 1024.0;
          if (param0 > 0) {
            WeightedCacheEntry.clearCacheEntryStatics(-1);
          }
          for (var9 = 0; var9 < 2048; var9++) {
            var3 = (double)(var9 + 0);
            var1_double = var3 / var7;
            var5 = Math.sin(3.141592653589793 * var1_double);
            if (var5 < 0.0) {
              var5 = -var5;
            }
            var5 = 65536.0 * var5;
            IntHashTable.field_a[var9] = (int)var5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "lb.C(" + param0 + ')');
        }
    }

    WeightedCacheEntry(int param0) {
        this.field_r = param0;
    }

    static {
        field_q = new boolean[]{true, true, true, true, false, false, false, true, true, true};
        field_s = 0;
        field_u = new String[]{"Life+", "Health+", "Speed+", "Jump+"};
        field_p = new int[]{6, 6, 6};
    }
}
