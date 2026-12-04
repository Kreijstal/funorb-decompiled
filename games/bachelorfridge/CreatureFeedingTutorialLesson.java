/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureFeedingTutorialLesson extends TutorialLesson {
    static Sprite[] field_l;
    static AudioOutput field_m;

    final static int countSignificantBits(int param0, boolean param1) {
        int var2;
        int var2Lifetime1;
        if (0 == param0) {
          return 0;
        }
        if (param0 > 0) {
          var2 = 1;
          if (65535 < param0) {
            param0 = param0 >> 16;
            var2 += 16;
          }
          if (param0 > 255) {
            param0 = param0 >> 8;
            var2 += 8;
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
        var2Lifetime1 = 2;
        if (-65536 > param0) {
          param0 = param0 >> 16;
          var2Lifetime1 += 16;
        }
        if (param0 < -256) {
          param0 = param0 >> 8;
          var2Lifetime1 += 8;
        }
        if (param0 < -16) {
          var2Lifetime1 += 4;
          param0 = param0 >> 4;
        }
        if (param0 < -4) {
          var2Lifetime1 += 2;
          param0 = param0 >> 2;
        }
        if (param1) {
          return 49;
        }
        if (-2 > param0) {
          param0 = param0 >> 1;
          var2Lifetime1++;
        }
        return var2Lifetime1;
    }

    final void handleTutorialEvent(int param0, byte param1) {
        if (this.field_e == 0 &&
          param0 == 35) {
          this.recordTutorialStep(1);
          this.showTutorialTip(100);
          DateInputWidget.field_I = true;
        } else {
          if (param0 == 11) {
            if (0 == this.field_e) {
              return;
            }
            this.recordTutorialStep(param1 ^ 72);
            this.hideTutorialTip((byte) 112);
            if (PasswordEmailWarningState.isTutorialAdvanceUnblocked(true) &&
              this.isLessonComplete((byte) 95)) {
              ShieldSpecial.advanceFridgeTutorialLesson(param1 + 23548);
            }
          }
        }
        if (param1 != 73) {
          CreatureFeedingTutorialLesson.getActiveClientApplet(124);
        }
    }

    final static java.applet.Applet getActiveClientApplet(int param0) {
        if (LoginCredentialsAndAppletState.field_f != null) {
          return LoginCredentialsAndAppletState.field_f;
        }
        if (param0 != -31768) {
          return (java.applet.Applet) null;
        }
        return (java.applet.Applet) ((Object) DropTargetWidgetContainer.field_C);
    }

    final void drawTutorialHighlights(byte param0) {
        int var2 = (int)((1.0 - Math.cos((double)(4 * ResourceArchive.field_b) * 3.141592653589793 / 100.0)) * 256.0);
        if (this.field_e == 1) {
          MatchResultBattleUpdate.drawTransformedSpriteToRaster(OrbitingCreatureHighlight.field_j, 9280, 22997, 37000, var2 + 4096, 1760, var2 + 4096, OrbitingCreatureHighlight.field_j.field_o << 3, OrbitingCreatureHighlight.field_j.field_n << 3);
        }
        if (param0 < 103) {
          this.resetLessonProgress(8);
        }
    }

    public static void releaseStatics(boolean param0) {
        field_l = null;
        field_m = null;
        if (param0) {
          CreatureFeedingTutorialLesson.countSignificantBits(-47, true);
        }
    }

    CreatureFeedingTutorialLesson() {
        super(true, new String[]{FridgeFoodInstructionText.field_m, HomingMissileSpecial.field_p}, PizzaArenaTheme.field_j);
        this.field_c = new int[][]{new int[]{320, 400}, new int[]{320, 390}};
    }

    final void resetLessonProgress(int param0) {
        this.showTutorialTip(109);
        int var2 = -103 / ((59 - param0) / 33);
    }

    final static void initializeFlameColorRamp(byte param0) {
        int var4 = 0;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var5 = BachelorFridge.field_y;
        try {
          ByteArrayPoolSupport.field_b = new int[50];
          var1_int = (SetFriendlyEffect.getRedComponent(false, 16777088) - SetFriendlyEffect.getRedComponent(false, 16711680)) / 50;
          var2 = (UiNode.getGreenComponent(-6, 16777088) - UiNode.getGreenComponent(-127, 16711680)) / 50;
          if (param0 < 16) {
            CreatureFeedingTutorialLesson.countSignificantBits(120, true);
          }
          var3 = (InterfaceFrameSprites.toUnsignedByte(16777088, (byte) -36) - InterfaceFrameSprites.toUnsignedByte(16711680, (byte) -45)) / 50;
          for (var4 = 0; var4 < 50; var4++) {
            ByteArrayPoolSupport.field_b[var4] = LobbyOptionWidget.packRasterColorChannels(SetFriendlyEffect.getRedComponent(false, 16711680) + var4 * var1_int, (byte) -64, var4 * var3 + InterfaceFrameSprites.toUnsignedByte(16711680, (byte) -21), UiNode.getGreenComponent(-127, 16711680) + var4 * var2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "nia.H(" + param0 + ')');
        }
    }

    final static String formatIncomingPacketDiagnostics(byte param0) {
        int var2 = 0;
        String var7 = null;
        int var3 = 0;
        int var4 = 0;
        String var8 = null;
        int var5 = BachelorFridge.field_y;
        if (param0 > -80) {
          return (String) null;
        }
        String var6 = "(" + MonotonicClientClock.field_b + " " + RangeOperator.field_l + " " + AlternateUsernameCredentials.field_j + ") " + IncomingGamePacketState.field_a;
        String var1 = var6;
        if (CartoonExplosionAnimation.field_f > 0) {
          var1 = var6 + ":";
          for (var2 = 0; var2 < CartoonExplosionAnimation.field_f; var2++) {
            var7 = var1 + ' ';
            var3 = 255 & BrickPatternOperator.field_m.payload[var2];
            var4 = var3 >> 4;
            if (var4 < 10) {
              var4 += 48;
            } else {
              var4 += 55;
            }
            var3 = var3 & 15;
            var8 = var7 + (char)var4;
            if (10 > var3) {
              var3 += 48;
            } else {
              var3 += 55;
            }
            var1 = var8 + (char)var3;
          }
        }
        return var1;
    }

    static {
    }
}
