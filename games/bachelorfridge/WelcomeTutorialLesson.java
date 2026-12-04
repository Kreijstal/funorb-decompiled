/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WelcomeTutorialLesson extends TutorialLesson {
    static String field_o;
    static String field_l;
    static int[] field_m;
    static IndexedSprite field_n;

    public static void clearWelcomeLessonResources(byte param0) {
        field_l = null;
        field_o = null;
        field_m = null;
        field_n = null;
        if (param0 >= -54) {
          WelcomeTutorialLesson.updateFoodPurchaseAnimations((byte) -49);
        }
    }

    final static AntialiasedBitmapFont buildAntialiasedFontFromDecodedGlyphs(int param0, byte[] param1) {
        AntialiasedBitmapFont var2 = null;
        RuntimeException var2_ref = null;
        byte[] var3 = null;
        Object stackIn_4_0 = null;
        AntialiasedBitmapFont stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -21231) {
            var3 = (byte[]) null;
            WelcomeTutorialLesson.buildAntialiasedFontFromDecodedGlyphs(-91, (byte[]) null);
          }
          if (param1 == null) {
            stackIn_4_0 = null;
            return (AntialiasedBitmapFont) (stackIn_4_0);
          }
          var2 = new AntialiasedBitmapFont(param1, MartyrDefeatAnimation.field_j, AirstrikeAnimation.field_D, ArrayWidgetContainer.field_A, InsanoSauceSpecial.field_s, LoginIdentifierType.field_f, BananarangAnimation.field_P);
          CreaturePartAnimationReference.releaseStatics(-18073);
          stackIn_6_0 = var2;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_9_0 = var2_ref;
          stackIn_9_1 = new StringBuilder().append("wa.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void drawTutorialHighlights(byte param0) {
        if (param0 <= 103) {
          WelcomeTutorialLesson.updateFoodPurchaseAnimations((byte) -22);
        }
    }

    final void handleTutorialEvent(int param0, byte param1) {
        if (param0 != 34) {
          if (param1 != 73) {
            field_o = (String) null;
          }
          return;
        }
        this.recordTutorialStep(1);
        if (this.isLessonComplete((byte) 95)) {
          this.hideTutorialTip((byte) 112);
          ShieldSpecial.advanceFridgeTutorialLesson(23621);
          return;
        }
        if (param1 != 73) {
          field_o = (String) null;
        }
    }

    WelcomeTutorialLesson() {
        super(true, new String[]{LineNoiseOperator.field_p}, GameMenuScreen.field_f);
        this.field_c = new int[][]{new int[]{160, 180}, new int[]{160, 180}};
    }

    final static void updateFoodPurchaseAnimations(byte param0) {
        FoodBasketIconWidget var1 = null;
        int var2 = BachelorFridge.field_y;
        try {
          if (param0 > -85) {
            WelcomeTutorialLesson.clearWelcomeLessonResources((byte) -63);
          }
          if (FoodBasketWidgetState.field_b.children != null) {
            var1 = (FoodBasketIconWidget) (FoodBasketWidgetState.field_b.children.beginForward((byte) 90));
            while (var1 != null) {
              if (var1.field_R == 1) {
                RasterBuffer.playBattleSound(7, 7758);
                var1.field_yb.decrementPendingFoodCount((byte) -80);
                if (var1.field_yb.field_g == 0) {
                  var1.field_yb.unlink(false);
                  var1.unlink(false);
                }
                LoginBufferAndProfileNoticeState.field_d = LoginBufferAndProfileNoticeState.field_d - 1;
              }
              var1 = (FoodBasketIconWidget) (FoodBasketWidgetState.field_b.children.nextForward(0));
            }
          }
          MoveEventAnimation.layoutFoodBasketIcons(20434);
          MeshObject.resetPendingFoodItemCounts(-119);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "wa.F(" + param0 + ')');
        }
    }

    static {
        field_m = new int[1024];
        field_o = "This is <%0>'s RuneScape clan if they have one.";
        field_l = "Rankings";
    }
}
