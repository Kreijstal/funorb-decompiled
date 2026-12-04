/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class BananarangAnimation extends EventAnimation {
    private int field_I;
    static int field_Q;
    private Sprite field_J;
    private int field_L;
    private int field_O;
    private boolean field_N;
    private int field_K;
    private boolean field_w;
    static Random field_v;
    private int field_D;
    private int field_x;
    private int field_F;
    private BananarangEvent field_B;
    private int field_G;
    static Sprite field_y;
    static int[] field_z;
    static long[] field_C;
    private CreatureActor field_R;
    static String field_A;
    static String field_E;
    static byte[][] field_P;

    final static void releaseBattleSpriteBanks(int param0) {
        GreenTileParticleEffect.field_h = null;
        FlySpecial.field_p = null;
        GameMenuScreen.field_d = null;
        PassiveMoveDefinition.field_n = null;
        ArchiveRequest.field_r = null;
        RageSpecial.field_p = null;
        ColorizeOperator.field_k = null;
        NoEffectSpecialEvent.field_q = null;
        FreezerPadlockSprite.field_a = null;
        AxisScrollbar.field_xb = null;
        ArenaCombatTutorialLesson.field_l = null;
        PerlinNoiseOperator.field_y = null;
        WidgetStyle.field_w = null;
        InterfaceSpriteBounds.field_e = null;
        SpriteTileOperator.field_r = null;
        IceTrayTopSpriteState.field_c = null;
        ZombiesEvent.field_q = null;
        if (param0 == 17035) {
          BattleVictoryWarningAndAssets.field_b = null;
          MouldyFoodIconState.field_c = null;
          OneAnimation.field_E = null;
          WelcomeTutorialLesson.field_n = null;
          ClientModeAndKeyboardState.field_l = null;
          RasterClipAndTileIconState.field_l = null;
          AccountRequestField.field_b = null;
          CrossedSineBandsOperator.field_s = null;
          BlendModeOperator.field_k = null;
          SnowAnimation.field_y = null;
          AccountServiceResult.field_b = null;
          StartupUiAndReportTextState.field_b = null;
          BattleState.field_I = null;
          CreatureFeedingTutorialLesson.field_l = null;
          PassiveMoveDefinition.field_o = null;
          FridgeControlIconState.field_a = null;
          RichTextLayout.field_g = null;
          ZombiesAnimation.field_y = null;
          AlphaWidgetContainer.field_D = null;
          TextureCubicCurve.field_l = null;
          InvincibleSpecial.field_p = null;
          TeleportAnimation.field_v = null;
          DisableAnimation.field_v = null;
          GreenTileParticleEffect.field_i = null;
          RefreshingAnimation.field_v = null;
          SmallFoodCategoryIcons.field_b = null;
          EquipmentRequirementAndFriendIndexState.field_l = null;
          ColorGradientOperator.field_m = null;
          Runtime.getRuntime().gc();
          return;
        }
        IntrusiveDeque var2 = (IntrusiveDeque) null;
        BananarangAnimation.drawBattleEffectParticleTrails((IntrusiveDeque) null, true, -4, -1, -110, -21);
        BattleVictoryWarningAndAssets.field_b = null;
        MouldyFoodIconState.field_c = null;
        OneAnimation.field_E = null;
        WelcomeTutorialLesson.field_n = null;
        ClientModeAndKeyboardState.field_l = null;
        RasterClipAndTileIconState.field_l = null;
        AccountRequestField.field_b = null;
        CrossedSineBandsOperator.field_s = null;
        BlendModeOperator.field_k = null;
        SnowAnimation.field_y = null;
        AccountServiceResult.field_b = null;
        StartupUiAndReportTextState.field_b = null;
        BattleState.field_I = null;
        CreatureFeedingTutorialLesson.field_l = null;
        PassiveMoveDefinition.field_o = null;
        FridgeControlIconState.field_a = null;
        RichTextLayout.field_g = null;
        ZombiesAnimation.field_y = null;
        AlphaWidgetContainer.field_D = null;
        TextureCubicCurve.field_l = null;
        InvincibleSpecial.field_p = null;
        TeleportAnimation.field_v = null;
        DisableAnimation.field_v = null;
        GreenTileParticleEffect.field_i = null;
        RefreshingAnimation.field_v = null;
        SmallFoodCategoryIcons.field_b = null;
        EquipmentRequirementAndFriendIndexState.field_l = null;
        ColorGradientOperator.field_m = null;
        Runtime.getRuntime().gc();
    }

    BananarangAnimation(BattleScreen param0, BananarangEvent param1) {
        super(param0, param1);
        this.field_L = 0;
        this.field_N = false;
        this.field_x = -1;
        this.field_D = -1;
        try {
          this.field_B = param1;
          this.field_R = this.field_B.creature.resolveCreatureView(-27449, this.screen);
          this.field_O = this.field_R.field_s.tileX;
          this.field_G = this.field_R.field_s.tileY;
          this.field_F = this.field_B.field_r;
          this.field_K = this.field_R.field_s.tileX;
          this.field_I = this.field_R.field_s.tileY;
          this.field_J = MenuAndFriendRemovalState.field_a.toRgbSprite();
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "baa.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isFinished(byte param0) {
        int var3 = 0;
        int var4 = 0;
        IntPoint var5 = null;
        IntPoint var5Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        if (this.field_m.isLinked((byte) -106)) {
          return false;
        }
        if (!this.field_N) {
          this.field_N = true;
          MartyrAnimation.playIndexedSoundEffect(6, (byte) -62);
        }
        int var2 = 59 % ((param0 - 71) / 47);
        int fieldTemp$0 = this.field_L - 1;
        this.field_L = this.field_L - 1;
        if (fieldTemp$0 >= 0) {
          var3 = (-this.field_O + this.field_K << 16) * (-this.field_L + 6) / 6 + (this.field_O << 16);
          var4 = (-this.field_L + 6) * (-this.field_I + this.field_G << 16) / 6 + (this.field_I << 16);
          var5 = this.screen.field_s.getFixedPointScreenPosition(false, var4, var3);
          var5.field_a = var5.field_a - this.screen.field_s.field_B;
          var5.field_c = var5.field_c - this.screen.field_s.field_b;
          this.screen.field_s.setClampedBoardOrigin(2, -var5.field_a + 240, 320 - var5.field_c);
          return false;
        }
        this.field_O = this.field_K;
        this.field_I = this.field_G;
        if (this.advanceBananarangProjectile(-44)) {
          this.applyMatchingBattleEventAnimations(this.field_K, this.field_G, this.field_R, 0);
          this.field_L = this.field_L + 6;
          var3Lifetime1 = (-this.field_O + this.field_K << 16) * (-this.field_L + 6) / 6 + (this.field_O << 16);
          var4Lifetime1 = (-this.field_L + 6) * (-this.field_I + this.field_G << 16) / 6 + (this.field_I << 16);
          var5Lifetime1 = this.screen.field_s.getFixedPointScreenPosition(false, var4Lifetime1, var3Lifetime1);
          var5Lifetime1.field_a = var5Lifetime1.field_a - this.screen.field_s.field_B;
          var5Lifetime1.field_c = var5Lifetime1.field_c - this.screen.field_s.field_b;
          this.screen.field_s.setClampedBoardOrigin(2, -var5Lifetime1.field_a + 240, 320 - var5Lifetime1.field_c);
          return false;
        }
        this.verifyBananarangEffectsDrained(-126);
        return true;
    }

    private final void verifyBananarangEffectsDrained(int param0) {
        if (param0 > -98) {
          this.field_R = (CreatureActor) null;
          if (!this.field_B.effects.isEmpty(12917)) {
            throw new IllegalStateException();
          }
          return;
        }
        if (!this.field_B.effects.isEmpty(12917)) {
          throw new IllegalStateException();
        }
    }

    final static void drawBattleEffectParticleTrails(IntrusiveDeque param0, boolean param1, int param2, int param3, int param4, int param5) {
        BattleEffectParticle var6 = null;
        int var7 = 0;
        int var8 = 0;
        IntrusiveDeque var9 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        var8 = BachelorFridge.field_y;
        try {
          if (!param1) {
            var9 = (IntrusiveDeque) null;
            BananarangAnimation.drawBattleEffectParticleTrails((IntrusiveDeque) null, true, 50, 90, 110, 28);
          }
          var6 = (BattleEffectParticle) (param0.beginForward((byte) 90));
          while (var6 != null) {
            var7 = (326565 * (int)var6.field_j + 8357 * (int)var6.field_m & 630) + (var6.field_n >> 1);
            param2 = var6.field_i;
            if (var7 > 256) {
              var7 = 256;
            }
            SoftwareRasterizer.addVerticalLine(((int)var6.field_m * param5 >> 16) + param3, -2 + param4 - (((int)var6.field_j - (int)var6.field_l) * param5 >> 16), 5, param2);
            SoftwareRasterizer.fillCircleAlpha(param3 + (int)var6.field_m, (int)var6.field_l + param4 - 2, (-var6.field_n + 128) / 12, param2, 256 - var7 >> 3);
            var6 = (BattleEffectParticle) (param0.nextForward(0));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_12_0 = var6_ref;
          stackIn_12_1 = new StringBuilder().append("baa.C(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void releaseStatics(int param0) {
        field_C = null;
        field_E = null;
        field_P = (byte[][]) null;
        int var1 = -80 / ((68 - param0) / 43);
        field_v = null;
        field_y = null;
        field_z = null;
        field_A = null;
    }

    private final boolean advanceBananarangProjectile(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime1Lifetime1;
        int var2Lifetime2Lifetime1;
        var3 = BachelorFridge.field_y;
        if (param0 > -8) {
          return true;
        }
        if (!this.field_w) {
          while (true) {
            this.field_K = this.field_O;
            this.field_G = this.field_I;
            var2 = this.field_F;
            if (2 != var2) {
              if (var2 != 4) {
                if (1 != var2) {
                  if (var2 != 3) {
                    throw new IllegalStateException();
                  }
                  this.field_G = this.field_G + 1;
                } else {
                  this.field_G = this.field_G - 1;
                }
              } else {
                this.field_K = this.field_K + 1;
              }
            } else {
              this.field_K = this.field_K - 1;
            }
            var2Lifetime3 = 0;
            if (this.field_K < 0) {
              this.field_F = 3;
              var2Lifetime3 = 1;
            }
            if (this.screen.field_h.width <= this.field_K) {
              var2Lifetime3 = 1;
              this.field_F = 1;
            }
            if (this.field_G < 0) {
              this.field_F = 2;
              var2Lifetime3 = 1;
            }
            if (this.field_G >= this.screen.field_h.height) {
              var2Lifetime3 = 1;
              this.field_F = 4;
            }
            if (var2Lifetime3 != 0) {
              if (this.field_w) {
                continue;
              }
              this.field_x = this.field_I;
              this.field_D = this.field_O;
              this.field_w = true;
              continue;
            }
            break;
          }
          if (!this.field_w) {
            return true;
          }
          if (this.field_D != this.field_K) {
            return true;
          }
          if (this.field_x != this.field_G) {
            return true;
          }
          this.field_F = LoginCredentialsAndAppletState.getSpriteScalingPreset(this.field_B.field_r, 60);
          return true;
        }
        if (this.field_O != this.field_R.field_s.tileX) {
          while (true) {
            this.field_K = this.field_O;
            this.field_G = this.field_I;
            var2Lifetime1 = this.field_F;
            if (2 != var2Lifetime1) {
              if (var2Lifetime1 != 4) {
                if (1 != var2Lifetime1) {
                  if (var2Lifetime1 != 3) {
                    throw new IllegalStateException();
                  }
                  this.field_G = this.field_G + 1;
                } else {
                  this.field_G = this.field_G - 1;
                }
              } else {
                this.field_K = this.field_K + 1;
              }
            } else {
              this.field_K = this.field_K - 1;
            }
            var2Lifetime1Lifetime1 = 0;
            if (this.field_K < 0) {
              this.field_F = 3;
              var2Lifetime1Lifetime1 = 1;
            }
            if (this.screen.field_h.width <= this.field_K) {
              var2Lifetime1Lifetime1 = 1;
              this.field_F = 1;
            }
            if (this.field_G < 0) {
              this.field_F = 2;
              var2Lifetime1Lifetime1 = 1;
            }
            if (this.field_G >= this.screen.field_h.height) {
              var2Lifetime1Lifetime1 = 1;
              this.field_F = 4;
            }
            if (var2Lifetime1Lifetime1 != 0) {
              if (this.field_w) {
                continue;
              }
              this.field_x = this.field_I;
              this.field_D = this.field_O;
              this.field_w = true;
              continue;
            }
            break;
          }
          if (!this.field_w) {
            return true;
          }
          if (this.field_D != this.field_K) {
            return true;
          }
          if (this.field_x != this.field_G) {
            return true;
          }
          this.field_F = LoginCredentialsAndAppletState.getSpriteScalingPreset(this.field_B.field_r, 60);
          return true;
        }
        if (this.field_I == this.field_R.field_s.tileY) {
          return false;
        }
        while (true) {
          this.field_K = this.field_O;
          this.field_G = this.field_I;
          var2Lifetime2 = this.field_F;
          if (2 != var2Lifetime2) {
            if (var2Lifetime2 != 4) {
              if (1 != var2Lifetime2) {
                if (var2Lifetime2 != 3) {
                  throw new IllegalStateException();
                }
                this.field_G = this.field_G + 1;
              } else {
                this.field_G = this.field_G - 1;
              }
            } else {
              this.field_K = this.field_K + 1;
            }
          } else {
            this.field_K = this.field_K - 1;
          }
          var2Lifetime2Lifetime1 = 0;
          if (this.field_K < 0) {
            this.field_F = 3;
            var2Lifetime2Lifetime1 = 1;
          }
          if (this.screen.field_h.width <= this.field_K) {
            var2Lifetime2Lifetime1 = 1;
            this.field_F = 1;
          }
          if (this.field_G < 0) {
            this.field_F = 2;
            var2Lifetime2Lifetime1 = 1;
          }
          if (this.field_G >= this.screen.field_h.height) {
            var2Lifetime2Lifetime1 = 1;
            this.field_F = 4;
          }
          if (var2Lifetime2Lifetime1 != 0) {
            if (this.field_w) {
              continue;
            }
            this.field_x = this.field_I;
            this.field_D = this.field_O;
            this.field_w = true;
            continue;
          }
          break;
        }
        if (this.field_w &&
          this.field_D == this.field_K &&
          this.field_x == this.field_G) {
          this.field_F = LoginCredentialsAndAppletState.getSpriteScalingPreset(this.field_B.field_r, 60);
          return true;
        }
        return true;
    }

    final void drawBattleAnimation(int param0) {
        IntPoint var9 = null;
        int var3 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        if (this.field_m.isLinked((byte) -106)) {
          return;
        }
        if (this.field_f) {
          return;
        }
        int var2 = (this.field_K << 16) + (-this.field_K + this.field_O << 16) * this.field_L / 6;
        if (param0 < -10) {
          var3 = this.field_L * (this.field_I - this.field_G << 16) / 6 + (this.field_G << 16);
          var9 = this.screen.field_s.getFixedPointScreenPosition(false, var3, var2);
          var5 = 16;
          var6 = 64 - (var5 >> 2);
          var7 = 48 - (var5 >> 2);
          ScaledSpriteRasterizer.drawScaledSprite(this.screen.field_s.field_y, -(var6 >> 1) + var9.field_c + 64, -(var7 >> 1) + (var9.field_a + 24), var6, var7);
          this.field_J.drawRotated(ResourceArchive.field_b << 12, -var5 - 20 + var9.field_a, 64 + var9.field_c, -1049413117, 3072);
          return;
        }
        this.field_J = (Sprite) null;
        var3Lifetime1 = this.field_L * (this.field_I - this.field_G << 16) / 6 + (this.field_G << 16);
        IntPoint var8 = this.screen.field_s.getFixedPointScreenPosition(false, var3Lifetime1, var2);
        var5Lifetime1 = 16;
        var6Lifetime1 = 64 - (var5Lifetime1 >> 2);
        var7Lifetime1 = 48 - (var5Lifetime1 >> 2);
        ScaledSpriteRasterizer.drawScaledSprite(this.screen.field_s.field_y, -(var6Lifetime1 >> 1) + var8.field_c + 64, -(var7Lifetime1 >> 1) + (var8.field_a + 24), var6Lifetime1, var7Lifetime1);
        this.field_J.drawRotated(ResourceArchive.field_b << 12, -var5Lifetime1 - 20 + var8.field_a, 64 + var8.field_c, -1049413117, 3072);
    }

    static {
        field_Q = 2;
        field_v = new Random();
        field_C = new long[32];
        field_E = "Pause Menu";
        field_A = "Add friend";
    }
}
