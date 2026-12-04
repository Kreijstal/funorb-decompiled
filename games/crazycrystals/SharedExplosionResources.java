/*
 * Decompiled by CFR-JS 0.4.0.
 */
class SharedExplosionResources extends DualLinkNode {
    static RgbSprite[] field_n;
    static String field_l;
    static volatile long field_m;

    final static void advanceToNextLevel(byte param0, boolean param1) {
        int var2;
        int var3;
        PlayerExplosionAnimation.field_o = PlayerExplosionAnimation.field_o + 1;
        var2 = CampaignAndOfflineSupport.field_a.size();
        if (CrystalTile.field_o == 1) {
          if (DelayedIncomingPacket.field_l == 0) {
            var2 = 15;
          } else {
            var3 = FrameTimer.field_b[CrystalTile.field_o] + 1;
            if (var2 <= var3) {
              if (var2 > PlayerExplosionAnimation.field_o) {
                CheckboxRenderer.field_g = SaveResultsAndMembershipSupport.field_a;
                ValidationStatusIcon.field_F = WeightedLruCache.field_a;
                AdvanceLevelAfterTallyPhase.field_e = LevelProgressUpdate.field_h;
                NameSuggestionsPanel.field_F = SessionMenuAndScoreState.field_j;
                LevelBoardSetup.resetAndStartCurrentLevel(-105, true, param1);
                FrontendMenu.field_c = true;
                return;
              }
              AlternateUsernameLoginCredentials.field_n = true;
              if (param0 != 35) {
                return;
              }
              FriendlyFirePenalty.field_i = true;
              PlayerExplosionAnimation.field_o = PlayerExplosionAnimation.field_o - 1;
              return;
            }
            var2 = var3;
          }
        }
        if (var2 > PlayerExplosionAnimation.field_o) {
          CheckboxRenderer.field_g = SaveResultsAndMembershipSupport.field_a;
          ValidationStatusIcon.field_F = WeightedLruCache.field_a;
          AdvanceLevelAfterTallyPhase.field_e = LevelProgressUpdate.field_h;
          NameSuggestionsPanel.field_F = SessionMenuAndScoreState.field_j;
          LevelBoardSetup.resetAndStartCurrentLevel(-105, true, param1);
          FrontendMenu.field_c = true;
          return;
        }
        AlternateUsernameLoginCredentials.field_n = true;
        if (param0 != 35) {
          return;
        }
        FriendlyFirePenalty.field_i = true;
        PlayerExplosionAnimation.field_o = PlayerExplosionAnimation.field_o - 1;
    }

    public static void clearBombSharedResources(int param0) {
        if (param0 != 7279) {
          SharedExplosionResources.measureIntegerBitLength(102, (byte) -53);
          field_n = null;
          field_l = null;
          return;
        }
        field_n = null;
        field_l = null;
    }

    final static void initializeMembershipOfferAssets(ResourceArchive param0, byte[] param1, IndexedSprite[] param2, int param3) {
        try {
          EditableTextField.field_L = param0;
          ValidationStatusWidget.field_I[16] = TextMenuButton.field_j;
          if (param3 != 8) {
            SharedExplosionResources.advanceToNextLevel((byte) -64, false);
          }
          ValidationStatusWidget.field_I[17] = SpiderCountStep.field_j;
          MembershipOfferSupport.configureMembershipOffers(8438015, LevelLostExitPhase.field_g, (byte) -121, 2121856, ValidationStatusWidget.field_I, 192);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "bd.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static int measureIntegerBitLength(int param0, byte param1) {
        int var2;
        int var2Lifetime1;
        if (param0 == 0) {
          return 0;
        }
        if (0 < param0) {
          var2 = 1;
          if (param0 > 65535) {
            var2 += 16;
            param0 = param0 >> 16;
          }
          if (param0 > 255) {
            var2 += 8;
            param0 = param0 >> 8;
          }
          if (param0 > 15) {
            param0 = param0 >> 4;
            var2 += 4;
          }
          if (param0 > 3) {
            var2 += 2;
            param0 = param0 >> 2;
          }
          if (param0 > 1) {
            param0 = param0 >> 1;
            var2++;
          }
          return var2;
        }
        if (param1 != 62) {
          return 93;
        }
        var2Lifetime1 = 2;
        if (param0 < -65536) {
          var2Lifetime1 += 16;
          param0 = param0 >> 16;
        }
        if (param0 < -256) {
          var2Lifetime1 += 8;
          param0 = param0 >> 8;
        }
        if (-16 > param0) {
          var2Lifetime1 += 4;
          param0 = param0 >> 4;
        }
        if (param0 < -4) {
          var2Lifetime1 += 2;
          param0 = param0 >> 2;
        }
        if (-2 > param0) {
          param0 = param0 >> 1;
          var2Lifetime1++;
        }
        return var2Lifetime1;
    }

    SharedExplosionResources() {
    }

    static {
        field_l = "This is a bomb.<br><br>Bombs blow up when<br><br>- you drop them;<br>- they get crushed;<br>- another bomb explodes<br>  nearby.<br><br>Use them to clear the<br>way. Stand back!";
        field_m = 0L;
    }
}
