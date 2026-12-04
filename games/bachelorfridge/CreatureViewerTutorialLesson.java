/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureViewerTutorialLesson extends TutorialLesson {
    static EmailValidationError field_m;
    static String field_l;

    CreatureViewerTutorialLesson() {
        super(true, new String[]{MoveInfoPanel.field_n, CachedArchiveSource.field_t, FridgePlayerProfile.field_b, FoodItemPacketAndAudioSupport.field_d}, AdvanceTimedTileStage.field_o);
        this.field_c = new int[][]{new int[]{80, 20}, new int[]{320, 380}, new int[]{330, 380}, new int[]{320, 400}};
    }

    final void resetLessonProgress(int param0) {
        int var2 = -13 / ((59 - param0) / 33);
        this.showTutorialTip(117);
        FontColorPalette.field_a = true;
    }

    public static void releaseStatics(int param0) {
        field_l = null;
        if (param0 != -30518) {
          CreatureViewerTutorialLesson.releaseStatics(59);
          field_m = null;
          return;
        }
        field_m = null;
    }

    final void drawTutorialHighlights(byte param0) {
        int var2 = 0;
        int var2Lifetime1;
        if (param0 < 103) {
          CreatureViewerTutorialLesson.releaseStatics(-74);
          var2 = (int)((-Math.cos((double)(4 * ResourceArchive.field_b) * 3.141592653589793 / 100.0) + 1.0) * 256.0);
          if (this.field_e == 0) {
            MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 7520, 22997, 1000, var2 + 4096, 1840, 4096 + var2, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
            return;
          }
          return;
        }
        var2Lifetime1 = (int)((-Math.cos((double)(4 * ResourceArchive.field_b) * 3.141592653589793 / 100.0) + 1.0) * 256.0);
        if (this.field_e != 0) {
          return;
        }
        MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 7520, 22997, 1000, var2Lifetime1 + 4096, 1840, 4096 + var2Lifetime1, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
    }

    final void handleTutorialEvent(int param0, byte param1) {
        int var4;
        var4 = BachelorFridge.field_y;
        if (param1 == 73) {
          if (this.field_e == 0 &&
            11 == param0) {
            this.showTutorialTip(param1 ^ 43);
            return;
          }
          if (34 == param0) {
            if (this.field_e != 3) {
              return;
            }
            this.hideTutorialTip((byte) 112);
            return;
          }
          if (this.field_e == 0 &&
            param0 == 16) {
            this.recordTutorialStep(1);
            this.showTutorialTip(98);
            ConsumeCreatureRemainsEffect.clearBoardSelectionIndices((byte) 120);
            return;
          }
          if (this.field_e == 1 &&
            17 == param0) {
            this.recordTutorialStep(1);
            this.showTutorialTip(81);
            ClientException.field_a = true;
            return;
          }
          if (this.field_e != 2) {
            if (param0 != 37) {
              return;
            }
            if (this.field_e != 3) {
              return;
            }
            ShieldSpecial.advanceFridgeTutorialLesson(23621);
            this.showTutorialTip(125);
            return;
          }
        } else {
          this.resetLessonProgress(26);
          if (this.field_e != 0) {
            if (34 == param0) {
              if (this.field_e != 3) {
                return;
              }
              this.hideTutorialTip((byte) 112);
              return;
            }
            if (this.field_e == 0 &&
              param0 == 16) {
              this.recordTutorialStep(1);
              this.showTutorialTip(98);
              ConsumeCreatureRemainsEffect.clearBoardSelectionIndices((byte) 120);
              return;
            }
            if (this.field_e != 1) {
              if (this.field_e == 2 &&
                param0 == 18) {
                this.recordTutorialStep(1);
                DirectByteStorage.field_k = true;
                return;
              }
              if (param0 != 37) {
                return;
              }
              if (this.field_e != 3) {
                return;
              }
              ShieldSpecial.advanceFridgeTutorialLesson(23621);
              this.showTutorialTip(125);
              return;
            }
            if (17 == param0) {
              this.recordTutorialStep(1);
              this.showTutorialTip(81);
              ClientException.field_a = true;
              return;
            }
            if (this.field_e != 2) {
              if (param0 != 37) {
                return;
              }
              if (this.field_e != 3) {
                return;
              }
              ShieldSpecial.advanceFridgeTutorialLesson(23621);
              this.showTutorialTip(125);
              return;
            }
          } else {
            if (11 == param0) {
              this.showTutorialTip(param1 ^ 43);
              return;
            }
            if (34 == param0) {
              if (this.field_e != 3) {
                return;
              }
              this.hideTutorialTip((byte) 112);
              return;
            }
            if (this.field_e != 0) {
              if (this.field_e == 1 &&
                17 == param0) {
                this.recordTutorialStep(1);
                this.showTutorialTip(81);
                ClientException.field_a = true;
                return;
              }
              if (this.field_e == 2 &&
                param0 == 18) {
                this.recordTutorialStep(1);
                DirectByteStorage.field_k = true;
                return;
              }
              if (param0 == 37 &&
                this.field_e == 3) {
                ShieldSpecial.advanceFridgeTutorialLesson(23621);
                this.showTutorialTip(125);
                return;
              }
              return;
            }
            if (param0 == 16) {
              this.recordTutorialStep(1);
              this.showTutorialTip(98);
              ConsumeCreatureRemainsEffect.clearBoardSelectionIndices((byte) 120);
              return;
            }
            if (this.field_e != 1) {
              if (this.field_e == 2 &&
                param0 == 18) {
                this.recordTutorialStep(1);
                DirectByteStorage.field_k = true;
                return;
              }
              if (param0 == 37 &&
                this.field_e == 3) {
                ShieldSpecial.advanceFridgeTutorialLesson(23621);
                this.showTutorialTip(125);
                return;
              }
              return;
            }
            if (17 == param0) {
              this.recordTutorialStep(1);
              this.showTutorialTip(81);
              ClientException.field_a = true;
              return;
            }
            if (this.field_e != 2) {
              if (param0 == 37 &&
                this.field_e == 3) {
                ShieldSpecial.advanceFridgeTutorialLesson(23621);
                this.showTutorialTip(125);
                return;
              }
              return;
            }
          }
        }
        if (param0 == 18) {
          this.recordTutorialStep(1);
          DirectByteStorage.field_k = true;
        } else {
          if (param0 == 37 &&
            this.field_e == 3) {
            ShieldSpecial.advanceFridgeTutorialLesson(23621);
            this.showTutorialTip(125);
          }
        }
    }

    static {
        field_m = new EmailValidationError();
    }
}
