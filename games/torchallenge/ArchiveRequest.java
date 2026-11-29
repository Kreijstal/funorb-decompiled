/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveRequest extends DualLinkNode {
    boolean field_s;
    volatile boolean field_v;
    boolean field_p;
    static int field_r;
    static GameConnectionState field_t;
    static int[] field_w;
    static PlatformTaskDispatcher field_u;
    static int[] field_q;

    final static void initializeBenefitsSlideshow(int param0, boolean param1) {
        int var2 = 82 % ((param0 - 9) / 57);
        BenefitsAndTileCollisionState.field_h = 0;
        DirectByteStorage.field_j = 0;
        EmailLoginCredentials.field_i = 0;
        FullscreenNoticeType.field_d = SavedGameUpdate.field_k;
        ByteStorage.field_c = new MenuSelectionInput(2);
        ByteStorage.field_c.initializeSelection((byte) -123, param1, -1, BenefitsAndVictoryAssets.findBenefitsButtonAtPoint(MarkedSliderRenderer.field_d, -19503, ConfirmedEmailAvailabilityValidator.field_u));
    }

    final static void shadeTowerStripSprites(int param0, int param1, int[] param2, int param3, int[][] param4, int[][] param5, int param6) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var7_intLifetime1;
        int var10Lifetime1;
        var11 = TorChallenge.field_F ? 1 : 0;
        try {
          var7_int = param5[param3][1] - param5[param3][0];
          var8 = 64;
          var9 = param2[var7_int - 1] + param2[0] >> 1;
          for (var10 = 0; var10 < 3; var10++) {
            AsyncUrlDownload.field_e[var10][param3].bindAsRenderTarget();
            SoftwareRasterizer.saveClip(HighscoreQuery.field_y);
            if (var7_int > 0) {
              SoftwareRasterizer.intersectClip(0, 0, var7_int, var8);
              SpriteRasterEffects.drawOpaqueWithColumnBrightness(TowerAndMenuAssets.field_b[var10][param0][var7_int - 1], param2);
              SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
              SectorCacheStore.field_f.bindAsTarget(-106);
            }
          }
          var12 = 0;
          var10Lifetime1 = var12;
          while (var12 <= 1) {
            StrongCacheEntry.field_v[var12][param3].bindAsRenderTarget();
            SoftwareRasterizer.saveClip(HighscoreQuery.field_y);
            if (var12 == 0 &&
              param0 == 0) {
              var7_intLifetime1 = param5[param3][1] - param4[param3][0];
            } else if (var12 == 0 &&
              1 == param0) {
              var7_intLifetime1 = -param5[param3][0] + param4[param3][1];
            } else if (var12 == 1 &&
              param0 == 0) {
              var7_intLifetime1 = param5[param3][1] - param4[param3][0];
            } else {
              var7_intLifetime1 = param4[param3][1] - param5[param3][0];
            }
            if (var7_intLifetime1 > 0) {
              SoftwareRasterizer.intersectClip(0, 0, var7_intLifetime1, var8);
              SpriteRasterEffects.drawOpaqueWithBrightness(TowerAndBossState.field_a[param0][var7_intLifetime1 - 1], var9);
              SoftwareRasterizer.restoreClip(HighscoreQuery.field_y);
              SectorCacheStore.field_f.bindAsTarget(-106);
            }
            var12++;
          }
          SectorCacheStore.field_f.bindAsTarget(-27);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_31_0 = var7;
          stackIn_31_1 = new StringBuilder().append("sh.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          stackIn_37_1 = ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',');
          if (param5 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearClientInputReferences(boolean param0) {
        field_q = null;
        field_t = null;
        field_w = null;
        if (!param0) {
          ArchiveRequest.buildFirstDecodedIndexedSprite(99);
        }
        field_u = null;
    }

    abstract int getProgressPercent(int param0);

    final static IndexedSprite buildFirstDecodedIndexedSprite(int param0) {
        if (param0 >= -121) {
          field_r = 30;
        }
        IndexedSprite var1 = new IndexedSprite(PasswordFieldRenderer.field_B, BenefitsAndLoginState.field_g, GameApplet.field_e[0], ImageProducerRasterBuffer.field_t[0], MusicPatchPcmStream.field_r[0], TextLayout.field_e[0], NineSliceFrame.field_a[0], WhirlpoolHasher.field_m);
        TowerProjectionAndSpriteState.clearDecodedSpriteData(0);
        return var1;
    }

    ArchiveRequest() {
        this.field_v = true;
    }

    abstract byte[] getData(int param0);

    static {
        field_r = 256;
        field_t = new GameConnectionState();
        field_w = new int[4];
        field_q = new int[]{0, 0};
    }
}
