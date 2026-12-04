/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ShoppingBagTutorialLesson extends TutorialLesson {
    static MenuSelectionState field_o;
    static IntPoint field_l;
    static String field_m;
    static String field_p;
    static Sprite[] field_n;
    static int field_q;

    final void handleTutorialEvent(int param0, byte param1) {
        int var4;
        var4 = BachelorFridge.field_y;
        if (this.field_e != 0) {
          if (this.field_e != 1) {
            if (34 != param0) {
              if (param1 == 73) {
                return;
              }
              field_m = (String) null;
              return;
            }
          } else {
            if (param0 == 12) {
              this.recordTutorialStep(1);
              this.showTutorialTip(param1 + 24);
              if (!this.isLessonComplete((byte) 95)) {
                if (param1 != 73) {
                  field_m = (String) null;
                }
                return;
              }
              ShieldSpecial.advanceFridgeTutorialLesson(23621);
              if (param1 == 73) {
                return;
              }
              field_m = (String) null;
              return;
            }
            if (34 != param0) {
              if (param1 != 73) {
                field_m = (String) null;
              }
              return;
            }
          }
          if (this.field_e != 0 &&
            this.field_e != 1) {
            this.recordTutorialStep(1);
            if (this.isLessonComplete((byte) 95)) {
              ShieldSpecial.advanceFridgeTutorialLesson(23621);
            }
            if (param1 != 73) {
              field_m = (String) null;
            }
            return;
          }
          return;
        }
        if (10 == param0) {
          this.recordTutorialStep(1);
          this.showTutorialTip(85);
        } else {
          if (this.field_e != 1) {
            if (34 == param0) {
              if (this.field_e == 0) {
                return;
              }
              if (this.field_e == 1) {
                return;
              }
              this.recordTutorialStep(1);
              if (this.isLessonComplete((byte) 95)) {
                ShieldSpecial.advanceFridgeTutorialLesson(23621);
              }
            }
          } else {
            if (param0 != 12) {
              if (34 == param0) {
                if (this.field_e == 0) {
                  return;
                }
                if (this.field_e == 1) {
                  return;
                }
                this.recordTutorialStep(1);
                if (this.isLessonComplete((byte) 95)) {
                  ShieldSpecial.advanceFridgeTutorialLesson(23621);
                }
              }
            } else {
              this.recordTutorialStep(1);
              this.showTutorialTip(param1 + 24);
              if (this.isLessonComplete((byte) 95)) {
                ShieldSpecial.advanceFridgeTutorialLesson(23621);
              }
            }
          }
        }
        if (param1 == 73) {
          return;
        }
        field_m = (String) null;
    }

    final void resetLessonProgress(int param0) {
        FloodEvent.field_q = true;
        this.showTutorialTip(120);
        int var2 = -115 % ((param0 - 59) / 33);
    }

    ShoppingBagTutorialLesson() {
        super(true, new String[]{MusicPatchEnvelope.field_f, ConsumeCreatureRemainsEffect.field_l}, FullHealAnimation.field_w);
        this.field_c = new int[][]{new int[]{280, 290}, new int[]{320, 400}};
    }

    final static void clearSessionAndReloadApplet(java.applet.Applet param0, int param1) {
        try {
          BoxBlurOperator.writeAppletSessionCookie("", -76, param0);
          NetworkArchiveRequest.reloadAppletPage(param0, -118);
          if (param1 >= -78) {
            java.applet.Applet var3 = (java.applet.Applet) null;
            ShoppingBagTutorialLesson.clearSessionAndReloadApplet((java.applet.Applet) null, 36);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dp.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void releaseStatics(int param0) {
        field_m = null;
        field_o = null;
        field_l = null;
        int var1 = 35 / ((param0 + 62) / 42);
        field_p = null;
        field_n = null;
    }

    final void drawTutorialHighlights(byte param0) {
        if (param0 <= 103) {
          return;
        }
        int var2 = (int)((-Math.cos((double)(4 * ResourceArchive.field_b) * 3.141592653589793 / 100.0) + 1.0) * 256.0);
        if (this.field_e != 0) {
          MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 8160, 22997, 32000, var2 + 4096, 1280, var2 + 4096, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
          return;
        }
        MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 8880, 22997, 17000, var2 + 4096, 3200, 4096 + var2, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
    }

    static {
        field_o = new MenuSelectionState(1);
        field_l = new IntPoint(0, 0);
        field_p = "Create";
        field_m = "You can ask to join this game";
    }
}
