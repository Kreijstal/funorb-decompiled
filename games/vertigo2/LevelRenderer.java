/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelRenderer {
    private LevelRenderable[] field_a;
    private int[][] field_u;
    static ArgbSprite field_o;
    static int field_n;
    static int field_t;
    private LevelCamera field_s;
    private LoadingProgressBar field_f;
    private float field_p;
    private int field_l;
    static boolean field_b;
    static String field_e;
    private int[][] field_r;
    static String field_m;
    private int[] field_j;
    private int field_i;
    private int field_q;
    private PlayerAvatarRenderer[] field_c;
    private int field_d;
    private BlastEffectRenderer[] field_g;
    private int field_k;
    private String[] field_h;
    private int[][] field_v;

    final void advanceMatchRenderState(LevelSimulation param0, byte param1, boolean param2, int param3) {
        BlastEffectRenderer[] stackIn_90_0 = null;
        int stackIn_91_1 = 0;
        RuntimeException stackIn_98_0 = null;
        StringBuilder stackIn_98_1 = null;
        String stackIn_99_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        LevelSimulation var12 = null;
        PlayerState var13 = null;
        BlastDebrisBatch var14 = null;
        PlayerState var15 = null;
        int var6Lifetime1;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        var11 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_l == this.field_d) {
            if (param3 >= 0) {
              boolean decompiledFrameRemainder0 = true;
              var13 = param0.field_f[param3];
              var6 = MatchSession.floorDivideByPositive(var13.field_E, false, 128);
              var7 = MatchSession.floorDivideByPositive(var13.field_y, false, 128);
              var8 = MatchSession.floorDivideByPositive(var13.field_k + 120, false, 240);
              var9 = this.field_s.field_q;
              if ((var9 != 0 ||
                param0.getTileAt((byte) 108, -1 + var7, var6, var8 - 1) == null) && (var9 != 1 ||
                null == param0.getTileAt((byte) 108, var7, var6 - 1, var8 - 1)) && (var9 != 2 ||
                param0.getTileAt((byte) 108, 1 + var7, var6, -1 + var8) == null) && (3 != var9 ||
                param0.getTileAt((byte) 108, var7, 1 + var6, -1 + var8) == null)) {
                this.field_s.setCameraMode(1, 125);
                decompiledFrameRemainder0 = false;
              }
              else {
                this.field_s.setCameraMode(0, -125);
              }
              if (param2 &&
                UiPanel.field_eb[MouseWheelInput.field_d] &&
                param0.getSimulationPhase(param1 ^ -9869) == 1 &&
                !var13.field_G &&
                var13.getPlayerPhase(param1 ^ 119) != 4 &&
                !param0.isLevelOverviewActive(-2)) {
                this.field_s.setCameraMode(2, 40);
              }
              if (var13.field_G &&
                5 != var13.getPlayerPhase(-1)) {
                this.field_s.setCameraMode(var13.getVerticalVelocity((byte) -127), param1 ^ -66);
              }
              this.field_s.advanceCameraMotion(-1);
              var10 = var13.getPlayerPhase(param1 ^ 119);
              if (var10 != this.field_i &&
                this.field_i == 7) {
                this.field_s.resetCameraZoomTransition(param1 ^ -594);
              }
              this.field_i = var13.getPlayerPhase(-1);
            }
          } else {
            this.field_p = this.field_p + 0.05000000074505806f;
            if (1.0f <= this.field_p) {
              this.field_d = param3;
              this.field_l = param3;
              this.field_p = 0.0f;
            }
          }
          var5_int = param0.getSimulationPhase(param1 ^ -9869);
          if (param1 != -120) {
            var12 = (LevelSimulation) null;
            this.drawAlternateLevelPreview(true, 50, (LevelSimulation) null, (byte) -74);
          }
          boolean decompiledFrameRemainder1 = true;
          var6Lifetime1 = param0.field_n;
          var7Lifetime1 = var5_int;
          if (var7Lifetime1 == 6) {
            if ((param0.field_w == 0 ||
              param0.field_w == 3) &&
              (var6Lifetime1 > 200 &&
              200 >= this.field_q)) {
              AccountNameAndModeSupport.playIndexedGameSound(25, (byte) -55);
            }
            if (this.field_k != var5_int) {
              for (var7Lifetime1 = 0; var7Lifetime1 < this.field_c.length; var7Lifetime1++) {
                this.field_c[var7Lifetime1].resetAvatarAnimation(-23);
              }
            }
            for (var7Lifetime1 = 0; var7Lifetime1 < this.field_c.length; var7Lifetime1++) {
              this.field_c[var7Lifetime1].requestAvatarAnimation(0, (byte) -36);
            }
            if ((param0.field_w == 2)) {
              if (param3 == 0) {
                if (param0.field_E < 50) {
                  this.field_c[0].requestAvatarAnimation(19, (byte) -36);
                } else {
                  if (param0.field_E > 50) {
                    this.field_c[1].requestAvatarAnimation(19, (byte) -36);
                  }
                }
              }
              if ((param3 == 1)) {
                if (param0.field_E > 50) {
                  this.field_c[0].requestAvatarAnimation(19, (byte) -36);
                }
                if (!(param0.field_E >= 50)) {
                  this.field_c[1].requestAvatarAnimation(19, (byte) -36);
                }
              }
            }
            decompiledFrameRemainder1 = false;
          }
          else {
            if (var7Lifetime1 == 0) {
              this.field_c[0].setPlayerSlot(0, param1 ^ 25116);
              if (1 < this.field_c.length) {
                this.field_c[1].setPlayerSlot(1, -25196);
              }
            } else {
              if ((var7Lifetime1 == 2 ||
                var7Lifetime1 == 7) && var6Lifetime1 >= 75) {
                this.field_c[0].requestAvatarAnimation(25, (byte) -36);
                if (param0.field_w != 0 &&
                  param0.field_w != 3) {
                  this.field_c[1].requestAvatarAnimation(25, (byte) -36);
                }
              }
            }
          }
          this.field_k = var5_int;
          this.field_q = var6Lifetime1;
          for (var7Lifetime2 = 0; var7Lifetime2 < this.field_g.length; var7Lifetime2++) {
            this.field_g[var7Lifetime2].advanceBlastEffect((byte) 68);
          }
          for (var7Lifetime3 = 0; var7Lifetime3 < 4; var7Lifetime3++) {
            var14 = param0.popParticleEffect((byte) -114);
            if (var14 != null) {
              if (var14.field_h < 0) {
                var14.field_h = (byte) 0;
              }
              stackIn_90_0 = this.field_g;
              if (var14.field_h <= 1) {
                stackIn_91_1 = var14.field_h;
              } else {
                stackIn_91_1 = 0;
              }
              ((BlastEffectRenderer) (Object) stackIn_90_0[stackIn_91_1]).startBlastEffect(111, var14.field_j, var14.field_b, var14.field_c, var14.field_f, var14.field_g);
              continue;
            }
            break;
          }
          for (var7Lifetime4 = 0; var7Lifetime4 < param0.field_f.length; var7Lifetime4++) {
            var15 = param0.field_f[var7Lifetime4];
            this.field_c[var7Lifetime4].advanceAvatarAnimation(var15, (byte) -76);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_98_0 = var5;
          stackIn_98_1 = new StringBuilder().append("am.F(");
          if (param0 == null) {
            stackIn_99_2 = "null";
          } else {
            stackIn_99_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_98_0), ((StringBuilder) (Object) stackIn_98_1).append(stackIn_99_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawLevelSelectionPreview(int param0, int param1, LevelSimulation param2) {
        int incrementValue$2 = 0;
        int incrementValue$1 = 0;
        int incrementValue$0 = 0;
        int stackIn_7_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_69_0 = 0;
        LevelRenderable stackIn_82_0 = null;
        int stackIn_82_1 = 0;
        int[] stackIn_82_2 = null;
        boolean stackIn_83_3;
        LevelRenderable stackIn_86_0 = null;
        int stackIn_86_1 = 0;
        int[] stackIn_86_2 = null;
        boolean stackIn_87_3;
        LevelRenderable stackIn_99_0 = null;
        int stackIn_99_1 = 0;
        int[] stackIn_99_2 = null;
        boolean stackIn_100_3;
        LevelRenderable stackIn_106_0 = null;
        boolean stackIn_106_1 = false;
        int[] stackIn_106_2 = null;
        boolean stackIn_107_3;
        RuntimeException stackIn_111_0 = null;
        StringBuilder stackIn_111_1 = null;
        String stackIn_112_2 = null;
        RuntimeException decompiledCaughtException = null;
        PlayerState[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        PlayerState var7_ref_wo = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        ArgbSprite var11_ref_fe = null;
        int var11 = 0;
        int var12_int = 0;
        LevelTile[] var12 = null;
        int var13_int = 0;
        MovingLevelTile[] var13 = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17_int = 0;
        int[] var17 = null;
        int var18 = 0;
        int var19_int = 0;
        Object var19 = null;
        int var20 = 0;
        int var21 = 0;
        PlayerState[] var22 = null;
        int var6Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var13_intLifetime1;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        int var15Lifetime1;
        int var15Lifetime2;
        int var18Lifetime1;
        var21 = Vertigo2.field_L ? 1 : 0;
        try {
          var22 = param2.field_f;
          var4 = var22;
          if (0 <= param0) {
            stackIn_7_0 = (param2.canFollowPlayerWithCamera((byte) 104)) ? 1 : 0;
          } else {
            stackIn_7_0 = 0;
          }
          var5 = stackIn_7_0;
          if (var5 == 0) {
            PendingConnectionRequest.buildLookAtCameraTransform(false, 380, -420, this.field_s.field_e, -390, 0, -140, 180, 0, 0, -1);
          } else {
            if (!param2.isLevelOverviewActive(-2)) {
              if (this.field_s.field_o) {
                this.field_s.field_o = false;
                this.field_s.resetCameraZoomTransition(550);
              }
              var7_ref_wo = var22[param0];
              if (this.field_d == this.field_l) {
                this.field_s.updateViewTransform(var7_ref_wo.field_k, var7_ref_wo.field_E, 12257, var7_ref_wo.field_y);
              } else {
                var8 = var7_ref_wo.field_E - var22[this.field_d].field_E;
                var9 = -var22[this.field_d].field_y + var7_ref_wo.field_y;
                var10 = -var22[this.field_d].field_k + var7_ref_wo.field_k;
                this.field_s.updateViewTransform(var22[this.field_d].field_k + (int)((float)var10 * this.field_p), var22[this.field_d].field_E + (int)((float)var8 * this.field_p), 12257, var22[this.field_d].field_y + (int)(this.field_p * (float)var9));
              }
            } else {
              this.field_s.startLevelOverview(param2.field_D, param2.field_A + 1000, param2.field_v, false, param2.field_h, param2.field_K, -1000 + param2.field_z);
              if (!this.field_s.field_o) {
                this.field_s.resetCameraZoomTransition(550);
                this.field_s.startLevelOverview(param2.field_D, param2.field_A, param2.field_v, false, param2.field_h, param2.field_K, param2.field_z);
              }
              this.field_s.updateViewTransform(0, 0, 12257, 0);
            }
          }
          for (var6 = 0; var6 < this.field_c.length; var6++) {
            this.field_c[var6].syncPlayerPosition(false, var22[var6]);
          }
          if (!PendingConnectionRequest.field_t) {
            RegistrationAgreementPane.field_N.drawOpaque(0, 0);
          } else {
            RectangleTexturePrimitive.field_l.drawOriginCenteredTexturedMesh(this.field_s.field_e, 28580);
          }
          YawTransformConfiguration.setYawTransform(true, ProxyAuthenticationRequiredException.field_f);
          var6Lifetime1 = this.field_s.field_e[0];
          var7 = this.field_s.field_e[2];
          var8Lifetime1 = this.field_s.field_e[1];
          var9Lifetime1 = param2.getSimulationPhase(9979);
          if (var9Lifetime1 != 7) {
            if (var9Lifetime1 != 6) {
              if (var9Lifetime1 != 3) {
                stackIn_35_0 = (var9Lifetime1 == 4) ? 1 : 0;
              } else {
                stackIn_35_0 = 1;
              }
            } else {
              stackIn_35_0 = 1;
            }
          } else {
            stackIn_35_0 = 1;
          }
          var10Lifetime1 = stackIn_35_0;
          if (LevelCamera.field_r) {
            var11_ref_fe = MedalTimeAndNameStatus.field_b;
            var12_int = MedalTimeAndNameStatus.field_b.field_y << 5;
            var13_int = MedalTimeAndNameStatus.field_b.field_t << 5;
            var14 = Vertigo2.field_C.field_y << 4;
            var15 = Vertigo2.field_C.field_t << 4;
            var16 = TextureOperator.field_p.field_y << 4;
            var17_int = TextureOperator.field_p.field_t << 4;
            var18 = TickMarkSlider.field_M.field_y << 4;
            var19_int = TickMarkSlider.field_M.field_t << 4;
            if (this.field_s.field_o ||
              var10Lifetime1 != 0) {
              var16 = var16 / 2;
              var12_int = var12_int / 2;
              var19_int = var19_int / 2;
              var13_int = var13_int / 2;
              var14 = var14 / 2;
              var15 = var15 / 2;
              var18 = var18 / 2;
              var17_int = var17_int / 2;
            }
            MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_r[0][1], TickMarkSlider.field_M, var19_int, this.field_r[0][0], this.field_s.field_e, this.field_r[0][2], var18, -98);
            for (var20 = 0; 1000 > var20; var20++) {
              MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_u[var20][1], var11_ref_fe, var13_int, this.field_u[var20][0], this.field_s.field_e, this.field_u[var20][2], var12_int, -118);
            }
            MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_v[0][1], Vertigo2.field_C, var15, this.field_v[0][0], this.field_s.field_e, this.field_v[0][2], var14, -124);
            MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_v[1][1], TextureOperator.field_p, var17_int, this.field_v[1][0], this.field_s.field_e, this.field_v[1][2], var16, -114);
          }
          var11 = 0;
          var12 = param2.getLevelTiles(126);
          for (var13_intLifetime1 = param2.getTileSlotCount(-115) - 1; var13_intLifetime1 >= 0; var13_intLifetime1--) {
            if (var12[var13_intLifetime1] != null) {
              this.field_j[var11] = var12[var13_intLifetime1].getRenderDepthKey(var7, -128, var6Lifetime1, var8Lifetime1);
              incrementValue$2 = var11;
              var11++;
              this.field_a[incrementValue$2] = (LevelRenderable) ((Object) var12[var13_intLifetime1]);
            }
          }
          var13 = param2.getLevelObjects(9384);
          for (var14Lifetime1 = param2.getLevelObjectCount((byte) 117) - 1; var14Lifetime1 >= 0; var14Lifetime1--) {
            this.field_j[var11] = var13[var14Lifetime1].getRenderDepthKey(var7, -113, var6Lifetime1, var8Lifetime1);
            incrementValue$1 = var11;
            var11++;
            this.field_a[incrementValue$1] = (LevelRenderable) ((Object) var13[var14Lifetime1]);
          }
          if (var10Lifetime1 != 0) {
            this.field_c[0].setPlayerSlot(param0, -25196);
          }
          if (var9Lifetime1 != 0) {
            for (var14Lifetime2 = 0; this.field_c.length > var14Lifetime2; var14Lifetime2++) {
              this.field_j[var11] = this.field_c[var14Lifetime2].getRenderDepthKey(var6Lifetime1, var7, 0, var8Lifetime1);
              incrementValue$0 = var11;
              var11++;
              this.field_a[incrementValue$0] = (LevelRenderable) ((Object) this.field_c[var14Lifetime2]);
              if (var10Lifetime1 != 0) {
                break;
              }
            }
          }
          this.sortRenderQueueByDepth(-1 + var11, 3, 0);
          if (param1 < 82) {
            return;
          }
          var14Lifetime3 = param2.field_n;
          if (var9Lifetime1 != 2 &&
            7 != var9Lifetime1) {
            for (var15Lifetime1 = var11 - 1; 0 <= var15Lifetime1; var15Lifetime1--) {
              stackIn_106_0 = this.field_a[var15Lifetime1];
              stackIn_106_1 = false;
              stackIn_106_2 = this.field_s.field_e;
              stackIn_107_3 = (param2.field_w == 2);
              ((LevelRenderable) (Object) stackIn_106_0).drawRenderable(stackIn_106_1, stackIn_106_2, stackIn_107_3, this.field_s.field_o);
            }
            return;
          }
          stackIn_69_0 = (50 > var14Lifetime3) ? 0 : 1;
          var15Lifetime2 = stackIn_69_0;
          if (var15Lifetime2 != 0) {
            for (var16 = 0; this.field_c.length > var16; var16++) {
              this.field_c[var16].requestAvatarAnimation(6, (byte) -36);
            }
            this.field_s.field_e[1] = this.field_s.field_e[1] - (20 * var14Lifetime3 - 1000);
            for (var16 = var11 - 1; 0 <= var16; var16--) {
              if (this.field_a[var16] instanceof PlayerAvatarRenderer) {
                stackIn_99_0 = this.field_a[var16];
                stackIn_99_1 = -30;
                stackIn_99_2 = this.field_s.field_e;
                stackIn_100_3 = (param2.field_w == 2);
                ((LevelRenderable) (Object) stackIn_99_0).drawWithFaceAlpha(stackIn_99_1, stackIn_99_2, stackIn_100_3, (byte[]) null, this.field_s.field_o);
              }
            }
            return;
          }
          var16 = var14Lifetime3 * 24 / 50;
          var17 = TriangleRasterizer.field_c;
          var18Lifetime1 = var16;
          if (12 <= var18Lifetime1) {
            var18Lifetime1 = 11;
          }
          TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var18Lifetime1];
          var19 = null;
          var16 -= 12;
          if (var16 >= 0) {
            if (var16 >= 12) {
              var16 = 11;
            }
            var19 = HorizontalGradientTextureFilter.field_A[var16];
          }
          for (var20 = -1 + var11; 0 <= var20; var20--) {
            if (!(this.field_a[var20] instanceof PlayerAvatarRenderer)) {
              stackIn_86_0 = this.field_a[var20];
              stackIn_86_1 = -30;
              stackIn_86_2 = this.field_s.field_e;
              stackIn_87_3 = (2 == param2.field_w);
              ((LevelRenderable) (Object) stackIn_86_0).drawWithFaceAlpha(stackIn_86_1, stackIn_86_2, stackIn_87_3, (byte[]) (var19), this.field_s.field_o);
            } else {
              TriangleRasterizer.field_c = var17;
              stackIn_82_0 = this.field_a[var20];
              stackIn_82_1 = -30;
              stackIn_82_2 = this.field_s.field_e;
              stackIn_83_3 = (param2.field_w == 2);
              ((LevelRenderable) (Object) stackIn_82_0).drawWithFaceAlpha(stackIn_82_1, stackIn_82_2, stackIn_83_3, (byte[]) null, this.field_s.field_o);
              TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var18Lifetime1];
            }
          }
          TriangleRasterizer.field_c = var17;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_111_0 = var4_ref;
          stackIn_111_1 = new StringBuilder().append("am.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_112_2 = "null";
          } else {
            stackIn_112_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_111_0), ((StringBuilder) (Object) stackIn_111_1).append(stackIn_112_2).append(')').toString());
        }
    }

    final void resetAvatarAndBlastEffects(byte param0) {
        int var2 = 0;
        int var3 = Vertigo2.field_L ? 1 : 0;
        for (var2 = 0; var2 < this.field_c.length; var2++) {
          this.field_c[var2].resetAvatarAnimation(-125);
          this.field_g[var2].expireBlastEffect(-96);
        }
        if (param0 < 115) {
          this.field_f = (LoadingProgressBar) null;
        }
    }

    final void rotateCameraLeft(int param0) {
        if (param0 != 15481) {
          this.rotateCameraRight((byte) -1);
        }
        if (!this.field_s.hasAcceptedRequestedHeading(true)) {
          return;
        }
        this.field_s.field_q = (3 + this.field_s.field_q) % 4;
    }

    final void rotateCameraRight(byte param0) {
        if (!this.field_s.hasAcceptedRequestedHeading(true)) {
          return;
        }
        this.field_s.field_q = (this.field_s.field_q + 1) % 4;
        if (param0 <= 47) {
          this.field_h = (String[]) null;
        }
    }

    final boolean isFocusTransitionActive(boolean param0) {
        if (!param0) {
          LevelSimulation var3 = (LevelSimulation) null;
          this.advancePreviewRenderState((LevelSimulation) null, -30, -79);
        }
        return this.field_l != this.field_d ? true : false;
    }

    final void advancePreviewRenderState(LevelSimulation param0, int param1, int param2) {
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        PlayerState var11 = null;
        int var5Lifetime1;
        var10 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_l != this.field_d) {
            this.field_p = this.field_p + 0.05000000074505806f;
            if (this.field_p >= 1.0f) {
              this.field_d = param1;
              this.field_l = param1;
              this.field_p = 0.0f;
            }
          } else {
            if (0 <= param1) {
              boolean decompiledFrameRemainder0 = true;
              var11 = param0.field_f[param1];
              var5 = MatchSession.floorDivideByPositive(var11.field_E, false, 128);
              var6 = MatchSession.floorDivideByPositive(var11.field_y, false, 128);
              var7 = MatchSession.floorDivideByPositive(120 + var11.field_k, false, 240);
              var8 = this.field_s.field_q;
              if ((var8 != 0 ||
                null == param0.getTileAt((byte) 108, var6 - 1, var5, -1 + var7)) && (1 != var8 ||
                null == param0.getTileAt((byte) 108, var6, -1 + var5, var7 - 1)) && (var8 != 2 ||
                null == param0.getTileAt((byte) 108, var6 + 1, var5, -1 + var7)) && (var8 != 3 ||
                param0.getTileAt((byte) 108, var6, 1 + var5, -1 + var7) == null)) {
                this.field_s.setCameraMode(1, 94);
                decompiledFrameRemainder0 = false;
              }
              else {
                this.field_s.setCameraMode(0, 109);
              }
              if (var11.field_G) {
                this.field_s.setCameraMode(var11.getVerticalVelocity((byte) -128), -115);
              }
              this.field_s.advanceCameraMotion(-1);
              var9 = var11.getPlayerPhase(-1);
              if (this.field_i != var9 &&
                this.field_i == 7) {
                this.field_s.resetCameraZoomTransition(550);
              }
              this.field_i = var11.getPlayerPhase(-1);
            }
          }
          var4_int = param0.getSimulationPhase(9979);
          if (param2 >= -9) {
            this.field_p = 0.5239396691322327f;
          }
          var5Lifetime1 = var4_int;
          if (6 == var5Lifetime1) {
            if (0 == this.field_c[0].getAvatarAnimationId(false)) {
              this.field_c[0].requestAvatarAnimation(22, (byte) -36);
            }
          } else {
            if (var5Lifetime1 == 0) {
              this.field_c[0].setPlayerSlot(0, -25196);
              if (1 < this.field_c.length) {
                this.field_c[1].setPlayerSlot(1, -25196);
              }
            }
          }
          this.field_k = var4_int;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_41_0 = var4;
          stackIn_41_1 = new StringBuilder().append("am.C(");
          if (param0 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void drawMatchFrame(int param0, int param1, int param2, boolean param3, LevelSimulation param4, int param5, int param6, int param7, int param8) {
        int incrementValue$4 = 0;
        int incrementValue$3 = 0;
        int incrementValue$2 = 0;
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int stackIn_4_0 = 0;
        int stackIn_10_0 = 0;
        PlayerAvatarRenderer stackIn_34_0 = null;
        boolean stackIn_35_1 = false;
        int stackIn_56_0 = 0;
        int stackIn_134_0 = 0;
        LevelRenderable stackIn_152_0 = null;
        boolean stackIn_152_1 = false;
        int[] stackIn_152_2 = null;
        boolean stackIn_153_3;
        LevelRenderable stackIn_157_0 = null;
        boolean stackIn_158_1 = false;
        int[] stackIn_160_2 = null;
        boolean stackIn_161_3;
        LevelRenderable stackIn_172_0 = null;
        int stackIn_172_1 = 0;
        int[] stackIn_172_2 = null;
        boolean stackIn_173_3;
        int stackIn_196_0 = 0;
        LevelRenderable stackIn_212_0 = null;
        int stackIn_212_1 = 0;
        int[] stackIn_212_2 = null;
        boolean stackIn_213_3;
        LevelRenderable stackIn_226_0 = null;
        boolean stackIn_227_1 = false;
        int[] stackIn_229_2 = null;
        boolean stackIn_230_3;
        LevelSimulation stackIn_314_0 = null;
        int stackIn_314_1 = 0;
        boolean stackIn_316_2 = false;
        RuntimeException stackIn_359_0 = null;
        StringBuilder stackIn_359_1 = null;
        String stackIn_360_2 = null;
        RuntimeException decompiledCaughtException = null;
        PlayerState[] var10 = null;
        RuntimeException var10_ref = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        PlayerState var14_ref_wo = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        ArgbSprite var18_ref_fe = null;
        int var18 = 0;
        int var19 = 0;
        int var20_int = 0;
        LevelTile[] var20 = null;
        int var21_int = 0;
        MovingLevelTile[] var21 = null;
        int var22 = 0;
        int var23 = 0;
        BlastDebrisModel[] var23_ref_hi__ = null;
        int var24 = 0;
        int var25 = 0;
        int[] var25_ref_int__ = null;
        int var26 = 0;
        int[] var26_ref_int__ = null;
        int var27_int = 0;
        String[] var27 = null;
        int var28 = 0;
        Object var28_ref = null;
        int var29 = 0;
        String var29_ref_String = null;
        Object var30_ref = null;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        PlayerState[] var33 = null;
        Object var34 = null;
        PlayerAvatarRenderer var34_ref = null;
        Model var35 = null;
        SoftwareModelMesh var36 = null;
        Object var37 = null;
        PlayerAvatarRenderer var37_ref = null;
        String[] var38 = null;
        String[] var39 = null;
        String var40 = null;
        String[] var41 = null;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var19Lifetime1;
        int var21_intLifetime1;
        int var22Lifetime1;
        int var22Lifetime2;
        int var22Lifetime3;
        int var22Lifetime4;
        int var22Lifetime5;
        int var23Lifetime1;
        int var26Lifetime1;
        int var26Lifetime2;
        int var30Lifetime1;
        int var26Lifetime1Lifetime1;
        var34 = null;
        var37 = null;
        var32 = Vertigo2.field_L ? 1 : 0;
        try {
          var33 = param4.field_f;
          var10 = var33;
          stackIn_4_0 = (param4.field_w != 2) ? 0 : 1;
          var11 = stackIn_4_0;
          if (param8 >= 0) {
            stackIn_10_0 = (param4.canFollowPlayerWithCamera((byte) 104)) ? 1 : 0;
          } else {
            stackIn_10_0 = 0;
          }
          var12 = stackIn_10_0;
          if (var12 != 0) {
            if (param4.isLevelOverviewActive(-2) &&
              0 <= param0) {
              if (!this.field_s.field_o) {
                this.field_s.resetCameraZoomTransition(550);
                this.field_s.startLevelOverview(param4.field_D, param4.field_A, param4.field_v, false, param4.field_h, param4.field_K, param4.field_z);
              }
              this.field_s.updateViewTransform(0, 0, 12257, 0);
            } else {
              if (this.field_s.field_o) {
                this.field_s.field_o = false;
                this.field_s.resetCameraZoomTransition(550);
              }
              var14_ref_wo = var33[param8];
              if (this.field_d == this.field_l) {
                if (5 != param4.getSimulationPhase(9979)) {
                  this.field_s.updateViewTransform(var14_ref_wo.field_k, var14_ref_wo.field_E, 12257, var14_ref_wo.field_y);
                }
              } else {
                var15 = -var10[this.field_d].field_E + var14_ref_wo.field_E;
                var16 = var14_ref_wo.field_y - var10[this.field_d].field_y;
                var17 = -var10[this.field_d].field_k + var14_ref_wo.field_k;
                this.field_s.updateViewTransform((int)((float)var17 * this.field_p) + var10[this.field_d].field_k, (int)(this.field_p * (float)var15) + var10[this.field_d].field_E, 12257, var10[this.field_d].field_y + (int)((float)var16 * this.field_p));
              }
            }
          } else {
            if (param4.field_w != 0 &&
              3 != param4.field_w) {
              PendingConnectionRequest.buildLookAtCameraTransform(!param3, 180, -120, this.field_s.field_e, -270, -80, -140, 180, 0, 0, -1);
            } else {
              PendingConnectionRequest.buildLookAtCameraTransform(false, param4.field_f[0].field_E, -420, this.field_s.field_e, -270, -64, -140, param4.field_f[0].field_y, 0, 0, -1);
            }
          }
          for (var13 = 0; this.field_c.length > var13; var13++) {
            stackIn_34_0 = this.field_c[var13];
            stackIn_35_1 = !(param3);
            ((PlayerAvatarRenderer) (Object) stackIn_34_0).syncPlayerPosition(stackIn_35_1, var33[var13]);
          }
          if (PendingConnectionRequest.field_t) {
            RectangleTexturePrimitive.field_l.drawOriginCenteredTexturedMesh(this.field_s.field_e, 28580);
          } else {
            RegistrationAgreementPane.field_N.drawOpaque(0, 0);
          }
          YawTransformConfiguration.setYawTransform(param3, ProxyAuthenticationRequiredException.field_f);
          var13Lifetime1 = param4.getSimulationPhase(9979);
          if (var13Lifetime1 == 4) {
            var14 = 255 * param4.field_n / 200;
            if (var14 > 255) {
              var14 = 255;
            }
            if (0 < var14) {
              QuickChatPhraseArchive.projectAndDrawSceneSprite(this.field_s.field_e, 3000, VerticalScrollbar.field_Hb, 1300, var14, (VerticalScrollbar.field_Hb.field_B << 3) + 2000, 4000, 10, 2000 + (VerticalScrollbar.field_Hb.field_x << 3));
            }
          }
          var14Lifetime1 = this.field_s.field_e[0];
          var15Lifetime1 = this.field_s.field_e[2];
          var16Lifetime1 = this.field_s.field_e[1];
          if (var13Lifetime1 != 7) {
            if (var13Lifetime1 != 6) {
              if (3 != var13Lifetime1) {
                stackIn_56_0 = (var13Lifetime1 == 4) ? 1 : 0;
              } else {
                stackIn_56_0 = 1;
              }
            } else {
              stackIn_56_0 = 1;
            }
          } else {
            stackIn_56_0 = 1;
          }
          var17Lifetime1 = stackIn_56_0;
          if (LevelCamera.field_r) {
            var18_ref_fe = MedalTimeAndNameStatus.field_b;
            var19 = MedalTimeAndNameStatus.field_b.field_y << 3;
            var20_int = MedalTimeAndNameStatus.field_b.field_t << 3;
            var21_int = Vertigo2.field_C.field_y << 3;
            var22 = Vertigo2.field_C.field_t << 3;
            var23 = TextureOperator.field_p.field_y << 3;
            var24 = TextureOperator.field_p.field_t << 3;
            var25 = TickMarkSlider.field_M.field_y << 3;
            var26 = TickMarkSlider.field_M.field_t << 3;
            if (var13Lifetime1 != 4) {
              MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_r[0][1], TickMarkSlider.field_M, var26, this.field_r[0][0], this.field_s.field_e, this.field_r[0][2], var25, -86);
            }
            if (var13Lifetime1 != 4) {
              for (var27_int = 0; var27_int < 1000; var27_int++) {
                MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_u[var27_int][1], var18_ref_fe, var20_int, this.field_u[var27_int][0], this.field_s.field_e, this.field_u[var27_int][2], var19, -95);
              }
            } else {
              if (200 > param4.field_n) {
                var27_int = -(param4.field_n * 255 / 200) + 255;
                for (var28 = 0; var28 < 1000; var28++) {
                  QuickChatPhraseArchive.projectAndDrawSceneSprite(this.field_s.field_e, this.field_u[var28][2], var18_ref_fe, this.field_u[var28][1], var27_int, var20_int, this.field_u[var28][0], 10, var19);
                }
              }
            }
            if (var13Lifetime1 != 4) {
              MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_v[0][1], Vertigo2.field_C, var22, this.field_v[0][0], this.field_s.field_e, this.field_v[0][2], var21_int, -128);
              MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_v[1][1], TextureOperator.field_p, var24, this.field_v[1][0], this.field_s.field_e, this.field_v[1][2], var23, -128);
            }
          }
          if (ClientRuntimeState.field_r) {
            SoftwareRasterizer.grayscaleRectangle(0, 0, 640, 480);
          }
          var18 = var16Lifetime1 - 240;
          if (param4.getSimulationPhase(9979) == 1 &&
            !this.field_s.field_o &&
            var16Lifetime1 + 240 < var33[param8].field_k) {
            var18 = var16Lifetime1;
          }
          var19Lifetime1 = 0;
          var20 = param4.getLevelTiles(108);
          for (var21_intLifetime1 = -1 + param4.getTileSlotCount(81); var21_intLifetime1 >= 0; var21_intLifetime1--) {
            if (var20[var21_intLifetime1] != null &&
              var18 < var20[var21_intLifetime1].field_s) {
              this.field_j[var19Lifetime1] = var20[var21_intLifetime1].getRenderDepthKey(var15Lifetime1, -112, var14Lifetime1, var16Lifetime1);
              incrementValue$4 = var19Lifetime1;
              var19Lifetime1++;
              this.field_a[incrementValue$4] = (LevelRenderable) ((Object) var20[var21_intLifetime1]);
            }
          }
          var21 = param4.getLevelObjects(9384);
          for (var22Lifetime1 = param4.getLevelObjectCount((byte) -128) - 1; var22Lifetime1 >= 0; var22Lifetime1--) {
            if (var18 < var21[var22Lifetime1].field_s) {
              this.field_j[var19Lifetime1] = var21[var22Lifetime1].getRenderDepthKey(var15Lifetime1, -104, var14Lifetime1, var16Lifetime1);
              incrementValue$3 = var19Lifetime1;
              var19Lifetime1++;
              this.field_a[incrementValue$3] = (LevelRenderable) ((Object) var21[var22Lifetime1]);
            }
          }
          for (var22Lifetime2 = 0; this.field_g.length > var22Lifetime2; var22Lifetime2++) {
            var23_ref_hi__ = this.field_g[var22Lifetime2].getActiveDebrisModels(-34);
            if (var23_ref_hi__ != null) {
              for (var24 = 0; this.field_g[var22Lifetime2].field_k > var24; var24++) {
                this.field_j[var19Lifetime1] = var23_ref_hi__[var24].getRenderDepthKey((byte) -127, var15Lifetime1, var14Lifetime1, var16Lifetime1);
                incrementValue$2 = var19Lifetime1;
                var19Lifetime1++;
                this.field_a[incrementValue$2] = (LevelRenderable) ((Object) var23_ref_hi__[var24]);
              }
            }
          }
          if (var17Lifetime1 != 0) {
            this.field_c[0].setPlayerSlot(param8, -25196);
            if (this.field_c.length > 1) {
              this.field_c[1].setPlayerSlot(1 - param8, -25196);
            }
            if (var13Lifetime1 != 0) {
              for (var22Lifetime3 = 0; var22Lifetime3 < this.field_c.length; var22Lifetime3++) {
                this.field_j[var19Lifetime1] = this.field_c[var22Lifetime3].getRenderDepthKey(var14Lifetime1, var15Lifetime1, 0, var16Lifetime1);
                incrementValue$0 = var19Lifetime1;
                var19Lifetime1++;
                this.field_a[incrementValue$0] = (LevelRenderable) ((Object) this.field_c[var22Lifetime3]);
              }
            }
          } else {
            if (var13Lifetime1 != 0) {
              for (var22Lifetime3 = 0; var22Lifetime3 < this.field_c.length; var22Lifetime3++) {
                this.field_j[var19Lifetime1] = this.field_c[var22Lifetime3].getRenderDepthKey(var14Lifetime1, var15Lifetime1, 0, var16Lifetime1);
                incrementValue$1 = var19Lifetime1;
                var19Lifetime1++;
                this.field_a[incrementValue$1] = (LevelRenderable) ((Object) this.field_c[var22Lifetime3]);
              }
            }
          }
          this.sortRenderQueueByDepth(-1 + var19Lifetime1, 3, 0);
          if (!HorizontalGradientTextureFilter.field_C) {
            for (var22Lifetime4 = 0; var22Lifetime4 < this.field_c.length; var22Lifetime4++) {
              this.field_c[var22Lifetime4].prepareAnimatedAvatarMesh(true);
            }
          } else {
            if (null == CellularNoiseTextureFilter.field_J ||
              CellularNoiseTextureFilter.field_J.length != this.field_c.length) {
              CellularNoiseTextureFilter.field_J = new Model[this.field_c.length];
            }
            if (null == AccountCreationResultPanel.field_ob ||
              this.field_c.length != AccountCreationResultPanel.field_ob.length) {
              AccountCreationResultPanel.field_ob = new int[this.field_c.length][3];
            }
            if (null == DefaultTextWidgetRenderer.field_b) {
              DefaultTextWidgetRenderer.field_b = new int[]{0, 0, 0, 65535, 0, 0, 0, 65535, 0, 0, 0, 65535};
            }
            for (var22Lifetime4 = 0; this.field_c.length > var22Lifetime4; var22Lifetime4++) {
              this.field_c[var22Lifetime4].prepareAnimatedAvatarMesh(true);
              CellularNoiseTextureFilter.field_J[var22Lifetime4] = this.field_c[var22Lifetime4].createAvatarShadowMesh((byte) 4);
              AccountCreationResultPanel.field_ob[var22Lifetime4][0] = this.field_c[var22Lifetime4].field_w;
              AccountCreationResultPanel.field_ob[var22Lifetime4][1] = this.field_c[var22Lifetime4].field_z;
              AccountCreationResultPanel.field_ob[var22Lifetime4][2] = this.field_c[var22Lifetime4].field_x;
            }
          }
          var22Lifetime5 = param4.field_n;
          if (this.field_s.getCameraMode(-1870) != 2) {
            stackIn_134_0 = (this.field_s.getPreviousCameraMode(1) == 2) ? 1 : 0;
          } else {
            stackIn_134_0 = 1;
          }
          var23Lifetime1 = stackIn_134_0;
          if (var13Lifetime1 != 2 &&
            var13Lifetime1 != 7) {
            for (var24 = var19Lifetime1 - 1; 0 <= var24; var24--) {
              if (!(this.field_a[var24] instanceof PlayerAvatarRenderer)) {
                var25_ref_int__ = TriangleRasterizer.field_c;
                var26Lifetime1 = this.field_a[var24].getRenderHeight(5) - var33[param8].field_k;
                if (var26Lifetime1 > 0 &&
                  !this.field_s.field_o) {
                  if (var26Lifetime1 < 720) {
                    var27_int = var26Lifetime1 / PendingConnectionRequest.field_v;
                  } else {
                    var27_int = 15;
                  }
                  TriangleRasterizer.field_c = Vertigo2.field_J[var27_int];
                }
                if (var23Lifetime1 != 0) {
                  if (this.field_a[var24].getRenderHeight(5) < -16 + var33[param8].field_k) {
                    var27_int = 24;
                    var28_ref = TriangleRasterizer.field_c;
                    var29 = var27_int;
                    if (12 <= var29) {
                      var29 = 11;
                    }
                    TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var29];
                    var27_int -= 12;
                    var30_ref = null;
                    if (var27_int >= 0) {
                      if (var27_int >= 12) {
                        var27_int = 11;
                      }
                      var30_ref = HorizontalGradientTextureFilter.field_A[var27_int];
                    }
                    stackIn_172_0 = this.field_a[var24];
                    stackIn_172_1 = -30;
                    stackIn_172_2 = this.field_s.field_e;
                    stackIn_173_3 = (param4.field_w == 2);
                    ((LevelRenderable) (Object) stackIn_172_0).drawWithFaceAlpha(stackIn_172_1, stackIn_172_2, stackIn_173_3, (byte[]) (var30_ref), this.field_s.field_o);
                    TriangleRasterizer.field_c = (int[]) (var28_ref);
                  } else {
                    stackIn_157_0 = this.field_a[var24];
                    stackIn_158_1 = !(param3);
                    stackIn_160_2 = this.field_s.field_e;
                    stackIn_161_3 = (param4.field_w == 2);
                    ((LevelRenderable) (Object) stackIn_157_0).drawRenderable(stackIn_158_1, stackIn_160_2, stackIn_161_3, this.field_s.field_o);
                  }
                } else {
                  stackIn_152_0 = this.field_a[var24];
                  stackIn_152_1 = false;
                  stackIn_152_2 = this.field_s.field_e;
                  stackIn_153_3 = (param4.field_w == 2);
                  ((LevelRenderable) (Object) stackIn_152_0).drawRenderable(stackIn_152_1, stackIn_152_2, stackIn_153_3, this.field_s.field_o);
                }
                TriangleRasterizer.field_c = var25_ref_int__;
              } else {
                var34_ref = (PlayerAvatarRenderer) (this.field_a[var24]);
                if (var34_ref.getPlayerSlot(100) != param8) {
                  var34_ref.drawWithFaceAlpha(-30, this.field_s.field_e, var11 != 0, HorizontalGradientTextureFilter.field_A[5], this.field_s.field_o);
                } else {
                  var34_ref.drawRenderable(false, this.field_s.field_e, var11 != 0, this.field_s.field_o);
                }
              }
              if (HorizontalGradientTextureFilter.field_C &&
                var13Lifetime1 != 0 &&
                this.field_a[var24].field_d != 0) {
                for (var25 = 0; var25 < this.field_c.length; var25++) {
                  if (CellularNoiseTextureFilter.field_J[var25] != null &&
                    (var25 + 1 & this.field_a[var24].field_d) != 0) {
                    DefaultTextWidgetRenderer.field_b[0] = AccountCreationResultPanel.field_ob[var25][0];
                    DefaultTextWidgetRenderer.field_b[2] = AccountCreationResultPanel.field_ob[var25][1];
                    DefaultTextWidgetRenderer.field_b[1] = this.field_a[var24].getShadowSurfaceHeight(true);
                    var26Lifetime1Lifetime1 = -(128 * (DefaultTextWidgetRenderer.field_b[1] - AccountCreationResultPanel.field_ob[var25][2]) / 960) + 128;
                    if (var26Lifetime1Lifetime1 > 10 &&
                      var26Lifetime1Lifetime1 <= 128) {
                      var35 = new Model(CellularNoiseTextureFilter.field_J[var25], false, true, true, true);
                      var35.scaleVertices(var26Lifetime1Lifetime1, 128, var26Lifetime1Lifetime1);
                      var36 = this.field_a[var24].buildClippedShadowMesh(var35, AccountCreationResultPanel.field_ob[var25][0], AccountCreationResultPanel.field_ob[var25][1], (byte) -101);
                      if (var36 != null &&
                        var36.field_T < 4096 &&
                        var36.field_w < 4096) {
                        var36.field_K = false;
                        var36.drawTransformed(this.field_s.field_e, DefaultTextWidgetRenderer.field_b);
                      }
                    }
                  }
                }
              }
            }
          } else {
            stackIn_196_0 = (var22Lifetime5 < 50) ? 0 : 1;
            var24 = stackIn_196_0;
            if (var24 != 0) {
              for (var25 = 0; this.field_c.length > var25; var25++) {
                this.field_c[var25].requestAvatarAnimation(6, (byte) -36);
              }
              this.field_s.field_e[1] = this.field_s.field_e[1] - (-1000 + var22Lifetime5 * 20);
              for (var25 = -1 + var19Lifetime1; var25 >= 0; var25--) {
                if (this.field_a[var25] instanceof PlayerAvatarRenderer) {
                  stackIn_226_0 = this.field_a[var25];
                  stackIn_227_1 = !(param3);
                  stackIn_229_2 = this.field_s.field_e;
                  stackIn_230_3 = (param4.field_w == 2);
                  ((LevelRenderable) (Object) stackIn_226_0).drawRenderable(stackIn_227_1, stackIn_229_2, stackIn_230_3, this.field_s.field_o);
                }
              }
            } else {
              var25 = var22Lifetime5 * 24 / 50;
              var26_ref_int__ = TriangleRasterizer.field_c;
              var27_int = var25;
              if (12 <= var27_int) {
                var27_int = 11;
              }
              TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var27_int];
              var28_ref = null;
              var25 -= 12;
              if (0 <= var25) {
                if (var25 >= 12) {
                  var25 = 11;
                }
                var28_ref = HorizontalGradientTextureFilter.field_A[var25];
              }
              for (var29 = var19Lifetime1 - 1; var29 >= 0; var29--) {
                if (this.field_a[var29] instanceof PlayerAvatarRenderer) {
                  var37_ref = (PlayerAvatarRenderer) (this.field_a[var29]);
                  TriangleRasterizer.field_c = var26_ref_int__;
                  if (var37_ref.getPlayerSlot(108) != param8) {
                    stackIn_212_0 = this.field_a[var29];
                    stackIn_212_1 = -30;
                    stackIn_212_2 = this.field_s.field_e;
                    stackIn_213_3 = (param4.field_w == 2);
                    ((LevelRenderable) (Object) stackIn_212_0).drawWithFaceAlpha(stackIn_212_1, stackIn_212_2, stackIn_213_3, HorizontalGradientTextureFilter.field_A[8], this.field_s.field_o);
                  } else {
                    var37_ref.drawRenderable(false, this.field_s.field_e, var11 != 0, this.field_s.field_o);
                  }
                  TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var27_int];
                } else {
                  this.field_a[var29].drawWithFaceAlpha(-30, this.field_s.field_e, var11 != 0, (byte[]) (var28_ref), this.field_s.field_o);
                }
              }
              TriangleRasterizer.field_c = var26_ref_int__;
            }
          }
          for (var24 = 0; var24 < this.field_g.length; var24++) {
            this.field_g[var24].drawBlastEffect(this.field_s.field_e, -926966430);
          }
          var27_int = var13Lifetime1;
          if (var27_int == 0) {
            if (param4.field_w == 0) {
              DefaultTextWidgetRenderer.field_s.renderRightAlignedText(620, -45, 16777215, 30, -1, Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(param7 + 1)}, LevelSelectionList.field_o, -121));
              return;
            }
            if (param4.field_w == 1) {
              var38 = new String[4];
              var27 = var38;
              var27[0] = NormalMapTextureFilter.field_H;
              var27[1] = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(param2), Integer.toString(param1)}, SectorCacheStore.field_c, -118);
              var27[2] = LobbyConnectionState.field_d;
              var27[3] = DebouncedFieldValidator.field_c;
              var28 = 1;
              for (var29 = 0; var38.length > var29; var29++) {
                var28 = Math.max(var28, DefaultTextWidgetRenderer.field_s.measureTextWidth(1, var38[var29]));
              }
              var28 += 20;
              var29 = -(var28 / 2) + 610;
              FullscreenFocusCanvas.drawTiledHeaderStrip(!param3, var29 - var28 / 2, var28, 5);
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var38[0], 16777215, -1, var29, 30, 2);
              FullscreenFocusCanvas.drawTiledHeaderStrip(false, -(var28 / 2) + var29, var28, 55);
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var38[1], 16777215, -1, var29, 80, 2);
              if (param0 < 0) {
                return;
              }
              FullscreenFocusCanvas.drawTiledHeaderStrip(false, -(var28 / 2) + var29, var28, 105);
              if (param8 != 0) {
                DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var38[3], 2479095, -1, var29, 130, 2);
                return;
              }
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var38[2], 16131600, -1, var29, 130, 2);
              return;
            }
            if (param4.field_w == 2) {
              var39 = new String[4];
              var27 = var39;
              var27[0] = AccountNameAvailabilityValidator.field_r;
              var27[1] = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(param2), Integer.toString(param1)}, SectorCacheStore.field_c, -126);
              var27[3] = DebouncedFieldValidator.field_c;
              var27[2] = LobbyConnectionState.field_d;
              var28 = 1;
              for (var29 = 0; var39.length > var29; var29++) {
                var28 = Math.max(var28, DefaultTextWidgetRenderer.field_s.measureTextWidth(1, var39[var29]));
              }
              var28 += 20;
              var29 = 610 - var28 / 2;
              FullscreenFocusCanvas.drawTiledHeaderStrip(false, -(var28 / 2) + var29, var28, 5);
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var39[0], 16777215, -1, var29, 30, 2);
              FullscreenFocusCanvas.drawTiledHeaderStrip(false, -(var28 / 2) + var29, var28, 55);
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var39[1], 16777215, -1, var29, 80, 2);
              if (0 > param0) {
                return;
              }
              FullscreenFocusCanvas.drawTiledHeaderStrip(!param3, var29 - var28 / 2, var28, 105);
              if (param8 == 0) {
                DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(LobbyConnectionState.field_d, 16131600, -1, var29, 130, 2);
                return;
              }
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(DebouncedFieldValidator.field_c, 2479095, -1, var29, 130, 2);
              return;
            }
          } else {
            if (2 == var27_int) {
              return;
            }
            if (var27_int == 5) {
              var24 = -1;
              var25 = 0;
              if (param4.didFirstPlayerDie(94)) {
                var24 = (param0 == 0) ? 5 : 7;
                var27_int = -(GameOverlayResources.field_d[var24].field_x / 2) + 320;
                var25 = 1;
                GameOverlayResources.field_d[var24].draw(var27_int, 70);
              }
              if (!param4.didSecondPlayerDie(-15531)) {
                return;
              }
              var24 = (param0 != 1) ? 8 : 5;
              var27_int = 70;
              if (var25 != 0) {
                var27_int = var27_int + (GameOverlayResources.field_d[7].field_B + 20);
              }
              var28 = -(GameOverlayResources.field_d[var24].field_x / 2) + 320;
              GameOverlayResources.field_d[var24].draw(var28, var27_int);
              return;
            }
            if (var27_int == 3) {
              GameOverlayResources.field_d[0].draw(320 - GameOverlayResources.field_d[0].field_x / 2, 70);
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(RandomLineTextureFilter.field_y, 16777215, -1, 320, 420, 2);
              return;
            }
            if (4 == var27_int) {
              GameOverlayResources.field_d[6].draw(-(GameOverlayResources.field_d[6].field_x / 2) + 320, -20);
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(RandomLineTextureFilter.field_y, 16777215, -1, 320, 420, 2);
              return;
            }
            if (var27_int == 6) {
              if (param4.field_w != 2) {
                GameOverlayResources.field_d[1].draw(320 - GameOverlayResources.field_d[1].field_x / 2, 70);
              }
              if (0 == param4.field_w) {
                DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(RandomLineTextureFilter.field_y, 16777215, -1, 320, 420, 2);
                return;
              }
              var27_int = (-var22Lifetime5 + 250) / 50;
              if (var27_int < 0) {
                var27_int = 0;
              }
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var27_int)}, ValidationStatusIcon.field_T, -114), 16777215, -1, 320, 420, 2);
              if (param4.field_w == 2) {
                var28 = param4.field_E;
                if (param0 >= 0) {
                  if (50 >= var28) {
                    if (var28 < 50) {
                      if (0 != param8) {
                        var29_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(-var28 + 100), MusicPatchPcmStream.field_x}, MusicPatchNode.field_L, -13);
                        GameOverlayResources.field_d[2].draw(320 - GameOverlayResources.field_d[2].field_x / 2, 70);
                      } else {
                        var29_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var28), MusicPatchPcmStream.field_A}, MultiplayerStatusMessages.field_b, -118);
                        GameOverlayResources.field_d[3].draw(320 - GameOverlayResources.field_d[3].field_x / 2, 70);
                      }
                    } else {
                      var29_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var28), MusicPatchPcmStream.field_A}, DualLinkNode.field_q, 90);
                      GameOverlayResources.field_d[4].draw(-(GameOverlayResources.field_d[4].field_x / 2) + 320, 70);
                    }
                  } else {
                    if (param8 != 0) {
                      var29_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(-var28 + 100), MusicPatchPcmStream.field_x}, MultiplayerStatusMessages.field_b, 47);
                      GameOverlayResources.field_d[3].draw(-(GameOverlayResources.field_d[3].field_x / 2) + 320, 70);
                    } else {
                      var29_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var28), MusicPatchPcmStream.field_A}, MusicPatchNode.field_L, -126);
                      GameOverlayResources.field_d[2].draw(320 - GameOverlayResources.field_d[2].field_x / 2, 70);
                    }
                  }
                } else {
                  var29_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(var28), MusicPatchPcmStream.field_A}, DualLinkNode.field_q, -128);
                  if (50 >= var28) {
                    if (var28 < 50) {
                      GameOverlayResources.field_d[10].draw(-(GameOverlayResources.field_d[10].field_x / 2) + 320, 70);
                    } else {
                      GameOverlayResources.field_d[4].draw(320 - GameOverlayResources.field_d[4].field_x / 2, 70);
                    }
                  } else {
                    GameOverlayResources.field_d[9].draw(320 - GameOverlayResources.field_d[9].field_x / 2, 70);
                  }
                }
                DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(var29_ref_String, 16777215, -1, 320, 200, 2);
              }
              return;
            }
            if (var27_int == 1) {
              stackIn_314_0 = (LevelSimulation) (param4);
              stackIn_314_1 = 3;
              stackIn_316_2 = (param4.field_w == 0) || (param4.field_w == 3);
              var26Lifetime2 = ((LevelSimulation) (Object) stackIn_314_0).getPaintedTilePercent(stackIn_314_1, stackIn_316_2);
              this.field_f.field_d = var26Lifetime2;
              this.field_f.drawLoadingProgressBar(200, true, 220, 28, 14);
              if (param4.field_w != 2) {
                if (1 == param4.field_w) {
                  FullscreenFocusCanvas.drawTiledHeaderStrip(!param3, 20, DefaultTextWidgetRenderer.field_s.measureTextWidth(1, ConstantMonochromeTextureFilter.field_A), 55);
                  DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 104, -1, 20, ConstantMonochromeTextureFilter.field_A, 80);
                }
              } else {
                var27_int = param4.field_I / 50;
                FullscreenFocusCanvas.drawTiledHeaderStrip(false, 20, DefaultTextWidgetRenderer.field_s.measureTextWidth(1, GameplayScreen.field_e), 10);
                if (var27_int < 0) {
                  var27_int = 0;
                }
                DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16777215, (byte) 52, -1, 20, GameplayScreen.field_e, 35);
                if (param4.field_I > 0) {
                  var40 = Vertigo2.substituteIndexedPlaceholders(new String[]{MusicPatchEnvelope.formatElapsedGameTime(-121, true, false, param4.field_I)}, ClientWidgetTheme.field_f, -3);
                  var29 = DefaultTextWidgetRenderer.field_s.measureTextWidth(1, var40);
                  FullscreenFocusCanvas.drawTiledHeaderStrip(false, -20 - var29 + 640, var29, 60);
                  var30 = 16777215;
                  if (var27_int < 10) {
                    var31 = (int)(100.0 * (Math.sin((double)param4.field_I / 8.0) + 1.0)) + 55;
                    var30 = var31 + (var31 << 8) + 16711680;
                  }
                  DefaultTextWidgetRenderer.field_s.renderTextToOverlay(var30, (byte) 108, -1, 640 - (var29 + 20), var40, 66 + DefaultTextWidgetRenderer.field_s.field_k);
                }
              }
              if (param8 >= 0 &&
                var22Lifetime5 > 25) {
                var33[param8].drawPlayerHud(param4.field_w, 3, param5, 0, this.field_s.field_o, param6);
              }
              if (param4.field_w == 0 &&
                param7 == 0) {
                MusicPatchPcmStream.drawTranslucentDialogFrame(190, 210, 282, 20, 64, 150);
                ArchiveNetworkClient.field_c.drawParagraph(LoginMethodPreference.field_c, 40, 292, 200, 160, 16777215, -1, 0, 0, DefaultTextWidgetRenderer.field_s.field_c + DefaultTextWidgetRenderer.field_s.field_j);
                ArchiveNetworkClient.field_c.drawParagraph(HighscoreSummaryRow.field_g, 50, 294, 160, 160, 16777215, -1, 2, 0, DefaultTextWidgetRenderer.field_s.field_c + DefaultTextWidgetRenderer.field_s.field_j);
              }
              if (param4.field_w != 2 &&
                1 != param4.field_w) {
                return;
              }
              var41 = new String[2];
              var27 = var41;
              var27[0] = Vertigo2.substituteIndexedPlaceholders(new String[]{this.field_h[0]}, EmailFormatValidator.field_m, -125);
              var27[1] = Vertigo2.substituteIndexedPlaceholders(new String[]{this.field_h[1]}, RasterBuffer.field_h, -125);
              var28 = 1;
              for (var29 = 0; var29 < var41.length; var29++) {
                if (param0 != var29) {
                  var28 = Math.max(var28, DefaultTextWidgetRenderer.field_s.measureTextWidth(1, var41[var29]));
                }
              }
              var29 = 20;
              var30Lifetime1 = 85;
              if (param4.field_w == 1) {
                var30Lifetime1 += 45;
              }
              if (param0 != 0) {
                FullscreenFocusCanvas.drawTiledHeaderStrip(false, var29, var28, 5 + (-30 + var30Lifetime1));
                DefaultTextWidgetRenderer.field_s.renderTextToOverlay(16131600, (byte) 89, -1, var29, var41[0], var30Lifetime1);
                var30Lifetime1 += 50;
              }
              if (param0 != 1) {
                FullscreenFocusCanvas.drawTiledHeaderStrip(false, var29, var28, -30 + var30Lifetime1 + 5);
                DefaultTextWidgetRenderer.field_s.renderTextToOverlay(2479095, (byte) 98, -1, var29, var41[1], var30Lifetime1);
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_359_0 = var10_ref;
          stackIn_359_1 = new StringBuilder().append("am.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_360_2 = "null";
          } else {
            stackIn_360_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_359_0), ((StringBuilder) (Object) stackIn_359_1).append(stackIn_360_2).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    final int getRequestedCameraHeading(byte param0) {
        if (param0 >= -105) {
          return 101;
        }
        return this.field_s.field_q;
    }

    private final void sortRenderQueueByDepth(int param0, int param1, int param2) {
        int incrementValue$1 = 0;
        int var8 = 0;
        int incrementValue$0 = 0;
        int var4;
        int var5;
        LevelRenderable var6;
        int var7;
        LevelRenderable var9;
        int var10;
        int var11;
        var11 = Vertigo2.field_L ? 1 : 0;
        if (param1 != 3) {
          this.field_v = (int[][]) null;
        }
        if (param0 > param2) {
          var4 = (param0 + param2) / 2;
          while (true) {
            if (null == this.field_a[var4]) {
              if (param2 == var4) {
                this.sortRenderQueueByDepth(param0, 3, var4 + 1);
                return;
              }
              this.field_a[var4] = this.field_a[param2];
              incrementValue$1 = param2;
              param2++;
              this.field_a[incrementValue$1] = null;
              continue;
            }
            break;
          }
          var5 = param2;
          var6 = this.field_a[var4];
          var7 = this.field_j[var4];
          this.field_a[var4] = this.field_a[param0];
          this.field_a[param0] = var6;
          this.field_j[var4] = this.field_j[param0];
          this.field_j[param0] = var7;
          for (var8 = param2; param0 > var8; var8++) {
            if (null == this.field_a[var8]) {
              this.field_a[var8] = this.field_a[var5];
              this.field_j[var8] = this.field_j[var5];
              incrementValue$0 = var5;
              var5++;
              this.field_a[incrementValue$0] = null;
            } else {
              if (var7 > this.field_j[var8]) {
                var9 = this.field_a[var8];
                var10 = this.field_j[var8];
                this.field_a[var8] = this.field_a[var5];
                this.field_j[var8] = this.field_j[var5];
                this.field_a[var5] = var9;
                this.field_j[var5] = var10;
                var5++;
              }
            }
          }
          this.field_a[param0] = this.field_a[var5];
          this.field_j[param0] = this.field_j[var5];
          this.field_a[var5] = var6;
          this.field_j[var5] = var7;
          this.sortRenderQueueByDepth(var5 - 1, param1 ^ 0, param2);
          this.sortRenderQueueByDepth(param0, 3, 1 + var5);
        }
    }

    final void drawAlternateLevelPreview(boolean param0, int param1, LevelSimulation param2, byte param3) {
        int incrementValue$2 = 0;
        int incrementValue$1 = 0;
        int incrementValue$0 = 0;
        int stackIn_7_0 = 0;
        int stackIn_38_0 = 0;
        LevelRenderable stackIn_72_0 = null;
        boolean stackIn_72_1 = false;
        int[] stackIn_72_2 = null;
        boolean stackIn_73_3;
        int stackIn_77_0 = 0;
        LevelRenderable stackIn_91_0 = null;
        int stackIn_91_1 = 0;
        int[] stackIn_91_2 = null;
        boolean stackIn_92_3;
        LevelRenderable stackIn_95_0 = null;
        int stackIn_95_1 = 0;
        int[] stackIn_95_2 = null;
        boolean stackIn_96_3;
        LevelRenderable stackIn_108_0 = null;
        int stackIn_108_1 = 0;
        int[] stackIn_108_2 = null;
        boolean stackIn_109_3;
        RuntimeException stackIn_114_0 = null;
        StringBuilder stackIn_114_1 = null;
        String stackIn_115_2 = null;
        RuntimeException decompiledCaughtException = null;
        PlayerState[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        PlayerState var8_ref_wo = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        ArgbSprite var13_ref_fe = null;
        int var13 = 0;
        int var14_int = 0;
        LevelTile[] var14 = null;
        int var15_int = 0;
        MovingLevelTile[] var15 = null;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19_int = 0;
        int[] var19 = null;
        int var20 = 0;
        int var21_int = 0;
        Object var21 = null;
        int var22 = 0;
        int var23 = 0;
        PlayerState[] var24 = null;
        int var7Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var15_intLifetime1;
        int var16Lifetime1;
        int var16Lifetime2;
        int var16Lifetime3;
        int var17Lifetime1;
        int var20Lifetime1;
        var23 = Vertigo2.field_L ? 1 : 0;
        try {
          var24 = param2.field_f;
          var5 = var24;
          if (0 <= param1) {
            stackIn_7_0 = (param2.canFollowPlayerWithCamera((byte) 104)) ? 1 : 0;
          } else {
            stackIn_7_0 = 0;
          }
          var6 = stackIn_7_0;
          if (var6 == 0) {
            PendingConnectionRequest.buildLookAtCameraTransform(false, 380, -420, this.field_s.field_e, -390, 0, -140, 180, 0, 0, -1);
          } else {
            if (!param2.isLevelOverviewActive(-2)) {
              if (this.field_s.field_o) {
                this.field_s.field_o = false;
                this.field_s.resetCameraZoomTransition(550);
              }
              var8_ref_wo = var24[param1];
              if (this.field_l == this.field_d) {
                this.field_s.updateViewTransform(var8_ref_wo.field_k, var8_ref_wo.field_E, 12257, var8_ref_wo.field_y);
              } else {
                var9 = var8_ref_wo.field_E - var24[this.field_d].field_E;
                var10 = var8_ref_wo.field_y - var24[this.field_d].field_y;
                var11 = -var24[this.field_d].field_k + var8_ref_wo.field_k;
                this.field_s.updateViewTransform((int)((float)var11 * this.field_p) + var24[this.field_d].field_k, (int)(this.field_p * (float)var9) + var24[this.field_d].field_E, 12257, var24[this.field_d].field_y + (int)(this.field_p * (float)var10));
              }
            } else {
              this.field_s.startLevelOverview(param2.field_D, 2000 + param2.field_A, param2.field_v, false, param2.field_h, param2.field_K, param2.field_z - 2000);
              if (!this.field_s.field_o) {
                this.field_s.resetCameraZoomTransition(550);
                this.field_s.startLevelOverview(param2.field_D, param2.field_A, param2.field_v, false, param2.field_h, param2.field_K, param2.field_z);
              }
              this.field_s.updateViewTransform(0, 0, 12257, 0);
            }
          }
          for (var7 = 0; var7 < this.field_c.length; var7++) {
            this.field_c[var7].syncPlayerPosition(false, var24[var7]);
          }
          if (param0) {
            if (!PendingConnectionRequest.field_t) {
              RegistrationAgreementPane.field_N.drawOpaque(0, 0);
            } else {
              RectangleTexturePrimitive.field_l.drawOriginCenteredTexturedMesh(this.field_s.field_e, 28580);
            }
            YawTransformConfiguration.setYawTransform(true, ProxyAuthenticationRequiredException.field_f);
          }
          var7Lifetime1 = this.field_s.field_e[0];
          var8 = this.field_s.field_e[2];
          var9Lifetime1 = this.field_s.field_e[1];
          var11Lifetime1 = 31 % ((82 - param3) / 37);
          var10Lifetime1 = param2.getSimulationPhase(9979);
          if (var10Lifetime1 != 7) {
            if (var10Lifetime1 != 6) {
              if (var10Lifetime1 != 3) {
                stackIn_38_0 = (4 == var10Lifetime1) ? 1 : 0;
              } else {
                stackIn_38_0 = 1;
              }
            } else {
              stackIn_38_0 = 1;
            }
          } else {
            stackIn_38_0 = 1;
          }
          var12 = stackIn_38_0;
          if (LevelCamera.field_r &&
            param0) {
            var13_ref_fe = MedalTimeAndNameStatus.field_b;
            var14_int = MedalTimeAndNameStatus.field_b.field_y << 5;
            var15_int = MedalTimeAndNameStatus.field_b.field_t << 5;
            var16 = Vertigo2.field_C.field_y << 4;
            var17 = Vertigo2.field_C.field_t << 4;
            var18 = TextureOperator.field_p.field_y << 4;
            var19_int = TextureOperator.field_p.field_t << 4;
            var20 = TickMarkSlider.field_M.field_y << 4;
            var21_int = TickMarkSlider.field_M.field_t << 4;
            if (this.field_s.field_o ||
              var12 != 0) {
              var21_int = var21_int / 2;
              var16 = var16 / 2;
              var18 = var18 / 2;
              var17 = var17 / 2;
              var19_int = var19_int / 2;
              var15_int = var15_int / 2;
              var14_int = var14_int / 2;
              var20 = var20 / 2;
            }
            MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_r[0][1], TickMarkSlider.field_M, var21_int, this.field_r[0][0], this.field_s.field_e, this.field_r[0][2], var20, -123);
            for (var22 = 0; var22 < 1000; var22++) {
              MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_u[var22][1], var13_ref_fe, var15_int, this.field_u[var22][0], this.field_s.field_e, this.field_u[var22][2], var14_int, -105);
            }
            MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_v[0][1], Vertigo2.field_C, var17, this.field_v[0][0], this.field_s.field_e, this.field_v[0][2], var16, -96);
            MenuProjectionAndPointerState.drawProjectedSceneSprite(this.field_v[1][1], TextureOperator.field_p, var19_int, this.field_v[1][0], this.field_s.field_e, this.field_v[1][2], var18, -89);
          }
          var13 = 0;
          var14 = param2.getLevelTiles(121);
          for (var15_intLifetime1 = -1 + param2.getTileSlotCount(102); var15_intLifetime1 >= 0; var15_intLifetime1--) {
            if (var14[var15_intLifetime1] != null) {
              this.field_j[var13] = var14[var15_intLifetime1].getRenderDepthKey(var8, -116, var7Lifetime1, var9Lifetime1);
              incrementValue$2 = var13;
              var13++;
              this.field_a[incrementValue$2] = (LevelRenderable) ((Object) var14[var15_intLifetime1]);
            }
          }
          var15 = param2.getLevelObjects(9384);
          for (var16Lifetime1 = -1 + param2.getLevelObjectCount((byte) 82); 0 <= var16Lifetime1; var16Lifetime1--) {
            this.field_j[var13] = var15[var16Lifetime1].getRenderDepthKey(var8, -128, var7Lifetime1, var9Lifetime1);
            incrementValue$1 = var13;
            var13++;
            this.field_a[incrementValue$1] = (LevelRenderable) ((Object) var15[var16Lifetime1]);
          }
          if (var12 != 0) {
            this.field_c[0].setPlayerSlot(param1, -25196);
          }
          if (var10Lifetime1 != 0) {
            for (var16Lifetime2 = 0; this.field_c.length > var16Lifetime2; var16Lifetime2++) {
              this.field_j[var13] = this.field_c[var16Lifetime2].getRenderDepthKey(var7Lifetime1, var8, 0, var9Lifetime1);
              incrementValue$0 = var13;
              var13++;
              this.field_a[incrementValue$0] = (LevelRenderable) ((Object) this.field_c[var16Lifetime2]);
              if (var12 != 0) {
                break;
              }
            }
          }
          this.sortRenderQueueByDepth(var13 - 1, 3, 0);
          var16Lifetime3 = param2.field_n;
          if (2 != var10Lifetime1 &&
            7 != var10Lifetime1) {
            for (var17Lifetime1 = -1 + var13; var17Lifetime1 >= 0; var17Lifetime1--) {
              stackIn_72_0 = this.field_a[var17Lifetime1];
              stackIn_72_1 = false;
              stackIn_72_2 = this.field_s.field_e;
              stackIn_73_3 = (2 == param2.field_w);
              ((LevelRenderable) (Object) stackIn_72_0).drawRenderable(stackIn_72_1, stackIn_72_2, stackIn_73_3, this.field_s.field_o);
            }
          } else {
            stackIn_77_0 = (50 > var16Lifetime3) ? 0 : 1;
            var17Lifetime1 = stackIn_77_0;
            if (var17Lifetime1 != 0) {
              for (var18 = 0; var18 < this.field_c.length; var18++) {
                this.field_c[var18].requestAvatarAnimation(6, (byte) -36);
              }
              this.field_s.field_e[1] = this.field_s.field_e[1] - (-50 + var16Lifetime3) * 20;
              for (var18 = var13 - 1; var18 >= 0; var18--) {
                if (this.field_a[var18] instanceof PlayerAvatarRenderer) {
                  stackIn_108_0 = this.field_a[var18];
                  stackIn_108_1 = -30;
                  stackIn_108_2 = this.field_s.field_e;
                  stackIn_109_3 = (param2.field_w == 2);
                  ((LevelRenderable) (Object) stackIn_108_0).drawWithFaceAlpha(stackIn_108_1, stackIn_108_2, stackIn_109_3, (byte[]) null, this.field_s.field_o);
                }
              }
            } else {
              var18 = var16Lifetime3 * 24 / 50;
              var19 = TriangleRasterizer.field_c;
              var20Lifetime1 = var18;
              if (var20Lifetime1 >= 12) {
                var20Lifetime1 = 11;
              }
              TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var20Lifetime1];
              var21 = null;
              var18 -= 12;
              if (0 <= var18) {
                if (var18 >= 12) {
                  var18 = 11;
                }
                var21 = HorizontalGradientTextureFilter.field_A[var18];
              }
              for (var22 = -1 + var13; var22 >= 0; var22--) {
                if (!(this.field_a[var22] instanceof PlayerAvatarRenderer)) {
                  stackIn_95_0 = this.field_a[var22];
                  stackIn_95_1 = -30;
                  stackIn_95_2 = this.field_s.field_e;
                  stackIn_96_3 = (param2.field_w == 2);
                  ((LevelRenderable) (Object) stackIn_95_0).drawWithFaceAlpha(stackIn_95_1, stackIn_95_2, stackIn_96_3, (byte[]) (var21), this.field_s.field_o);
                } else {
                  TriangleRasterizer.field_c = var19;
                  stackIn_91_0 = this.field_a[var22];
                  stackIn_91_1 = -30;
                  stackIn_91_2 = this.field_s.field_e;
                  stackIn_92_3 = (param2.field_w == 2);
                  ((LevelRenderable) (Object) stackIn_91_0).drawWithFaceAlpha(stackIn_91_1, stackIn_91_2, stackIn_92_3, (byte[]) null, this.field_s.field_o);
                  TriangleRasterizer.field_c = LinearRemapTextureFilter.field_G[var20Lifetime1];
                }
              }
              TriangleRasterizer.field_c = var19;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_114_0 = var5_ref;
          stackIn_114_1 = new StringBuilder().append("am.M(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_115_2 = "null";
          } else {
            stackIn_115_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_114_0), ((StringBuilder) (Object) stackIn_114_1).append(stackIn_115_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_m = null;
        if (param0 != 1) {
          return;
        }
        field_e = null;
        field_o = null;
    }

    final void startFocusTransition(byte param0, int param1, int param2) {
        this.field_p = 0.0f;
        if (param0 != -17) {
          this.field_v = (int[][]) null;
        }
        this.field_d = param1;
        this.field_l = param2;
    }

    LevelRenderer(int param0, int param1, String[] param2) {
        int var4_int = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var4_intLifetime1;
        int var4_intLifetime2;
        int var4_intLifetime3;
        int var4_intLifetime4;
        int var4_intLifetime5;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        double var6Lifetime1;
        double var6Lifetime2;
        double var6Lifetime3;
        try {
          this.field_s = new LevelCamera();
          this.field_c = new PlayerAvatarRenderer[param1];
          this.field_h = new String[param1];
          this.field_a = new LevelRenderable[500];
          this.field_j = new int[500];
          for (var4_int = 0; var4_int < param1; var4_int++) {
            this.field_c[var4_int] = new PlayerAvatarRenderer();
            this.field_h[var4_int] = param2[var4_int];
          }
          this.field_u = new int[1000][3];
          for (var4_intLifetime1 = 0; var4_intLifetime1 < 900; var4_intLifetime1++) {
            var5 = 3920 + PendingIntegerArrayRequest.nextClientRandomInt(1920, (byte) 83);
            var6 = 2.0 * (Math.random() * 3.141592653589793);
            this.field_u[var4_intLifetime1][0] = (int)(320.0 + (double)var5 * Math.cos(var6));
            this.field_u[var4_intLifetime1][2] = (int)(Math.sin(var6) * (double)var5 + 320.0);
            this.field_u[var4_intLifetime1][1] = PendingIntegerArrayRequest.nextClientRandomInt(14400, (byte) 83) - 1800;
          }
          for (var4_intLifetime2 = 900; 1000 > var4_intLifetime2; var4_intLifetime2++) {
            var5Lifetime1 = PendingIntegerArrayRequest.nextClientRandomInt(5840, (byte) 83);
            var6Lifetime1 = Math.random() * 3.141592653589793 * 2.0;
            this.field_u[var4_intLifetime2][0] = (int)(320.0 + Math.cos(var6Lifetime1) * (double)var5Lifetime1);
            this.field_u[var4_intLifetime2][2] = (int)(320.0 + (double)var5Lifetime1 * Math.sin(var6Lifetime1));
            this.field_u[var4_intLifetime2][1] = 12600;
          }
          this.field_v = new int[2][3];
          for (var4_intLifetime3 = 0; var4_intLifetime3 < 2; var4_intLifetime3++) {
            var5Lifetime2 = 2560 + PendingIntegerArrayRequest.nextClientRandomInt(2000, (byte) 83);
            var6Lifetime2 = Math.random() * 3.141592653589793 * 2.0;
            this.field_v[var4_intLifetime3][0] = (int)(Math.cos(var6Lifetime2) * (double)var5Lifetime2 + 320.0);
            this.field_v[var4_intLifetime3][2] = (int)(320.0 + Math.sin(var6Lifetime2) * (double)var5Lifetime2);
            this.field_v[var4_intLifetime3][1] = PendingIntegerArrayRequest.nextClientRandomInt(7200, (byte) 83) + 1800;
          }
          this.field_r = new int[1][3];
          for (var4_intLifetime4 = 0; var4_intLifetime4 < 1; var4_intLifetime4++) {
            var5Lifetime3 = PendingIntegerArrayRequest.nextClientRandomInt(1920, (byte) 83) + 3920;
            var6Lifetime3 = 3.141592653589793 * Math.random() * 2.0;
            this.field_r[var4_intLifetime4][0] = (int)(320.0 + Math.cos(var6Lifetime3) * (double)var5Lifetime3);
            this.field_r[var4_intLifetime4][2] = (int)(320.0 + (double)var5Lifetime3 * Math.sin(var6Lifetime3));
            this.field_r[var4_intLifetime4][1] = 1800 + PendingIntegerArrayRequest.nextClientRandomInt(7200, (byte) 83);
          }
          this.field_g = new BlastEffectRenderer[param1 + 1];
          for (var4_intLifetime5 = 0; var4_intLifetime5 < this.field_g.length; var4_intLifetime5++) {
            this.field_g[var4_intLifetime5] = new BlastEffectRenderer();
          }
          this.field_p = 1.100000023841858f;
          this.field_f = new LoadingProgressBar(0, 100, 0);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "am.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_t = 96;
        field_e = "Click";
        field_m = "Please try again in a few minutes.";
    }
}
