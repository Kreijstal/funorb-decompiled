/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreTransferStep extends ResultScenePhase {
    private int field_f;
    private RawPcmStream field_g;
    static RgbSprite field_e;
    static SpatialSoundEffect[] field_h;

    final ResultScenePhase updatePhase(int param0) {
        PlayerLevelStatistics dupTemp$0 = null;
        PlayerLevelStatistics dupTemp$1 = null;
        PlayerLevelStatistics dupTemp$2 = null;
        int var2;
        int var3;
        int var4;
        int var5_int;
        WallTile var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var5_intLifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var7Lifetime2;
        var10 = CrazyCrystals.field_B;
        if (this.field_f != 0) {
          this.field_f = this.field_f - 1;
          return (ResultScenePhase) (this);
        }
        var2 = 0;
        var3 = 0;
        var4 = 0;
        var5_int = 0;
        if (param0 != -2) {
          ScoreTransferStep.clearStaticReferences(true);
        }
        while (var5_int < KeyTallyStep.field_g.length) {
          var6 = 10;
          var7 = KeyTallyStep.field_g[var5_int];
          if (var7 < 0) {
            var7 = -var7;
          }
          while (var7 >= 2000) {
            var7 = var7 / 10;
            var6 = var6 * 10;
          }
          if (var7 < 1000) {
            if (var7 >= 500) {
              var6 = var6 * 2;
            }
          } else {
            var6 = var6 * 5;
          }
          var7Lifetime2 = KeyTallyStep.field_g[var5_int];
          var8 = (131072 + (HighscoreCategoryMenu.field_l[var5_int] * 16384 + 18)) / 37;
          if (var6 >= var7Lifetime2) {
            if (-var6 <= var7Lifetime2) {
              dupTemp$0 = PlayerResultState.field_a[LaserBeamTile.field_n[var5_int]];
              dupTemp$0.field_i = dupTemp$0.field_i + var7Lifetime2;
              var7Lifetime2 = 0;
            } else {
              var4++;
              dupTemp$1 = PlayerResultState.field_a[LaserBeamTile.field_n[var5_int]];
              dupTemp$1.field_i = dupTemp$1.field_i - var6;
              var3 = var3 + var8;
              var7Lifetime2 = var7Lifetime2 + var6;
              var9 = (-var7Lifetime2 - 1) / var6;
              if (var9 > var2) {
                var2 = var9;
              }
            }
          } else {
            var3 = var3 + var8;
            dupTemp$2 = PlayerResultState.field_a[LaserBeamTile.field_n[var5_int]];
            dupTemp$2.field_i = dupTemp$2.field_i + var6;
            var7Lifetime2 = var7Lifetime2 - var6;
            var4++;
            var9 = (-1 + var7Lifetime2) / var6;
            if (var2 < var9) {
              var2 = var9;
            }
          }
          KeyTallyStep.field_g[var5_int] = var7Lifetime2;
          this.checkPlayerScoreAchievements((byte) -95, var5_int);
          var5_int++;
        }
        if (0 < var4) {
          var5_intLifetime1 = 16 * KeyTile.field_m;
          if (4 > var2) {
            var5_intLifetime1 = (int)(Math.pow(8.0, (double)(-var2 + 4) / 4.0) * (double)var5_intLifetime1);
          }
          var6Lifetime1 = var3 / var4;
          if (this.field_g == null) {
            this.field_g = RawPcmStream.createForPlaybackRateWithPan(SessionMenuAndScoreState.field_f, 150, var5_intLifetime1, var6Lifetime1);
            this.field_g.setLoopCount(-1);
            TextLayout.field_d.addChildStream(this.field_g);
          }
          this.field_g.setVolumeAndPan(var5_intLifetime1, var6Lifetime1);
          this.field_f = 2;
          return (ResultScenePhase) (this);
        }
        TextLayout.field_d.removeChildStream(this.field_g);
        TextLayout.field_d.playSampleWithPan(ClientExceptionSupport.field_e, 100, 128 * KeyTile.field_m, 8192);
        var5 = new WallTile(-1, 1);
        for (var6Lifetime2 = 0; var6Lifetime2 < KeyTallyStep.field_g.length; var6Lifetime2++) {
          var7Lifetime1 = PlayerResultState.field_a[LaserBeamTile.field_n[var6Lifetime2]].field_i;
          var8Lifetime1 = 0;
          while (var7Lifetime1 > 0) {
            var7Lifetime1 = var7Lifetime1 / 10;
            var8Lifetime1 += 9;
          }
          var9Lifetime1 = 9 + (HighscoreCategoryMenu.field_l[var6Lifetime2] - 1);
          while (var8Lifetime1 >= 8) {
            FloatingScoreLabel.field_a[14][var9Lifetime1] = TallyExplosionOverlay.field_s;
            var8Lifetime1 -= 15;
            var9Lifetime1--;
          }
          if (var8Lifetime1 >= 4) {
            FloatingScoreLabel.field_a[14][var9Lifetime1] = (PuzzleTile) ((Object) var5);
          }
        }
        return (ResultScenePhase) ((Object) new DelayedGamePhase(60, new AdvanceLevelAfterTallyPhase()));
    }

    private final void checkPlayerScoreAchievements(byte param0, int param1) {
        int var3 = 0;
        int var3Lifetime1;
        if (PlayerExplosionAnimation.field_o <= FrameTimer.field_b[CrystalTile.field_o] &&
          !(CrystalTile.field_o < 1)) {
          var3 = PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_i;
          if (1000 <= var3) {
            CampaignAndOfflineSupport.recordAchievementUnlock(1, BallClearingBonus.field_j, LoginMethodToken.field_g, 247, ScrollArrowButton.field_j, 8, ArchiveNetworkClient.field_l);
          }
          if (5000 <= var3) {
            CampaignAndOfflineSupport.recordAchievementUnlock(1, BallClearingBonus.field_j, LoginMethodToken.field_g, 246, ScrollArrowButton.field_j, 9, ArchiveNetworkClient.field_l);
          }
          if (var3 >= 20000) {
            CampaignAndOfflineSupport.recordAchievementUnlock(1, BallClearingBonus.field_j, LoginMethodToken.field_g, 245, ScrollArrowButton.field_j, 10, ArchiveNetworkClient.field_l);
          }
          if (50000 <= var3) {
            CampaignAndOfflineSupport.recordAchievementUnlock(1, BallClearingBonus.field_j, LoginMethodToken.field_g, 244, ScrollArrowButton.field_j, 11, ArchiveNetworkClient.field_l);
          }
          BouncyBall.queueAchievementNotices(-10935);
        }
        var3Lifetime1 = -7 % ((19 - param0) / 47);
    }

    final static boolean hasAppletStartupCookieMarker(int param0) {
        if (param0 >= -108) {
          return false;
        }
        return LevelLostEntrancePhase.hasStatsButtonMarker(FirstTryBonus.getActiveApplet((byte) -20), -94);
    }

    final void disposePhase(byte param0) {
        if (param0 < 123) {
          field_h = (SpatialSoundEffect[]) null;
        }
        if (null != this.field_g) {
          TextLayout.field_d.removeChildStream(this.field_g);
        }
    }

    final ResultScenePhase fastForwardPhase(byte param0) {
        PlayerLevelStatistics dupTemp$0 = null;
        int var3 = CrazyCrystals.field_B;
        if (null != this.field_g) {
          TextLayout.field_d.removeChildStream(this.field_g);
        }
        int var2 = 0;
        if (param0 != -90) {
          ScoreTransferStep.drawMenuButtonFrame(44, true, -68, -50, 65, false);
        }
        while (KeyTallyStep.field_g.length > var2) {
          dupTemp$0 = PlayerResultState.field_a[LaserBeamTile.field_n[var2]];
          dupTemp$0.field_i = dupTemp$0.field_i + KeyTallyStep.field_g[var2];
          this.checkPlayerScoreAchievements((byte) -94, var2);
          var2++;
        }
        return (ResultScenePhase) ((Object) new AdvanceLevelAfterTallyPhase());
    }

    public static void clearStaticReferences(boolean param0) {
        field_h = null;
        if (param0) {
          return;
        }
        field_e = null;
    }

    ScoreTransferStep() {
        this.field_f = 0;
        this.field_g = null;
    }

    final static void drawMenuButtonFrame(int param0, boolean param1, int param2, int param3, int param4, boolean param5) {
        if (param5) {
          field_h = (SpatialSoundEffect[]) null;
        }
        RgbSprite[] var6 = ByteArrayPoolSupport.field_d;
        if (param1) {
          var6 = DirectByteStorage.field_c;
        }
        IndexedSpriteState.drawTranslucentMenuBackdrop(param3, var6, param2, param0, (byte) -71, param4);
    }

    static {
        field_h = new SpatialSoundEffect[4];
    }
}
