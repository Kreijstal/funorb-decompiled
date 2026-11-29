/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LevelSession {
    private boolean field_U;
    boolean field_F;
    static LoginPacketMethod field_V;
    static IndexedSprite[] field_db;
    static java.applet.Applet field_K;
    private boolean field_ab;
    private boolean field_W;
    static String field_Y;
    private IntrusiveDeque field_I;
    static int field_ib;
    static int field_e;
    private int field_r;
    private int field_P;
    int field_gb;
    double field_c;
    private int field_o;
    int field_A;
    private LevelProjectile[] field_v;
    private PcmSampleStream field_M;
    double field_j;
    int field_H;
    int levelNumber;
    private PowerUpPickup[] field_d;
    int field_T;
    private LevelProjectile[] field_m;
    LevelDefinition field_G;
    private LevelActor[] field_n;
    private int field_x;
    private int field_p;
    private LevelImpactEffect[] field_hb;
    private int[] field_t;
    private Random field_l;
    private boolean field_O;
    private int field_u;
    int field_w;
    private int field_bb;
    private int field_Z;
    private int field_s;
    private int field_Q;
    private LevelImpactEffect[] field_B;
    int field_L;
    private boolean field_a;
    double field_D;
    private int field_E;
    double field_N;
    int field_R;
    private int field_S;
    private int field_g;
    private int field_b;
    private int[] field_cb;
    private int field_f;
    private ParticleTrail[] field_k;
    private int field_C;
    private int field_i;
    int field_X;
    private ParticleTrail[] field_h;
    private boolean field_eb;
    private PcmSampleStream field_z;
    int field_fb;
    private boolean field_y;
    int field_J;

    private final void drawScrollingLevelBackground(int param0) {
        double stackIn_5_0 = 0.0;
        BranchingArcEffect stackIn_37_0 = null;
        int stackIn_37_1 = 0;
        int stackIn_37_2 = 0;
        boolean stackIn_38_3;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        double var5 = 0.0;
        double var7 = 0.0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        BranchingArcEffect var11_ref_gg = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        var16 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 0) {
          return;
        }
        var5 = (double)this.field_G.field_h.length;
        var7 = var5 - 640.0;
        if (!(var7 > (double)this.field_J)) {
          stackIn_5_0 = var7;
        } else {
          stackIn_5_0 = (double)this.field_J;
        }
        boolean decompiledFrameRemainder5 = true;
        var9 = (int)stackIn_5_0;
        var11 = this.levelNumber;
        if (0 != var11) {
          if ((var11 != 1 ||
            var16 != 0) &&
            (decompiledFrameRemainder5 = (2 != var11 ||
            var16 != 0))) {
            boolean decompiledFrameRemainder4 = true;
            boolean decompiledFrameRemainder3 = true;
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameRemainder1 = true;
            boolean decompiledFrameRemainder0 = true;
            if (3 == var11) {
              AppletAccess.field_b.drawOpaque(0, 0);
              var3 = 2 * WidgetStyle.field_K[0].field_z;
              var2 = 0;
              do {
                if (var2 >= 2) {
                  SpriteAndRasterEffects.drawRedChannelMask(ClientOverlayState.field_b, (int)((double)((-640 + var3) * -var9) / var7), 0);
                  break;
                }
                WidgetStyle.field_K[var2].drawAdditive((int)((double)((var3 - 640) * -var9) / var7), 0, 450);
                var2++;
              } while (var16 == 0);
              if (var16 == 0) {
                return;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              if ((var11 != 4) &&
                (decompiledFrameRemainder1 = (var11 != 5 ||
                var16 != 0)) &&
                (decompiledFrameRemainder2 = (var11 != 6)) &&
                (decompiledFrameRemainder3 = (var11 != 7 ||
                var16 != 0)) &&
                (decompiledFrameRemainder4 = (var11 != 8))) {
                return;
              }
            }
            if ((decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1)) {
              AppletAccess.field_b.drawOpaque(0, 0);
              var3 = WidgetStyle.field_K[0].field_z * 2;
              var10 = (int)((double)((-640 + var3) * -var9) / var7);
              var2 = 0;
              do {
                if (var2 >= 2) {
                  ClientOverlayState.field_b.draw(var10, 0);
                  break;
                }
                WidgetStyle.field_K[var2].drawAdditive(var10, 0, 450);
                var2++;
              } while (var16 == 0);
              if (LoginMethod.field_e != 2) {
                return;
              }
              var2 = 0;
              do {
                if (var2 >= 75) {
                  SingleChildWidgetContainer.field_F.drawAdditive(var10 + 300, 200, 256);
                  break;
                }
                var11 = AccountAndArchiveServices.field_f[var2];
                var12 = LoginPanel.field_Q[var2] - var9 / MembershipTextResources.field_c[var2];
                var13 = StartupProgressState.field_e[var2];
                var14 = ContentTransitionDialog.field_ib[var2];
                var15 = ActCompletionArtwork.field_a[var2];
                EditableTextField.field_R[var11].drawTransformedAboutCenter(5, var13, var15, var14, var12);
                var2++;
              } while (var16 == 0);
              if (var16 == 0) {
                return;
              }
            }
            if ((decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2)) {
              AppletAccess.field_b.drawOpaque(0, 0);
              var3 = 2 * WidgetStyle.field_K[0].field_z;
              var2 = 0;
              while (true) {
                if (2 > var2) {
                  WidgetStyle.field_K[var2].drawAdditive((int)((double)((var3 - 640) * -var9) / var7), 0, 450);
                  var2++;
                  if (var16 == 0) {
                    continue;
                  }
                } else {
                  SpriteAndRasterEffects.drawGreenChannelMask(ClientOverlayState.field_b, (int)((double)(-var9 * (var3 - 640)) / var7), 0);
                }
                break;
              }
              if (var16 == 0) {
                return;
              }
            }
            if ((decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3)) {
              SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 430, 7091712, 131328);
              var3 = EmailValidationError.field_g.field_d;
              EmailValidationError.field_g.drawAlpha((int)((double)(-var9 * (var3 - 640)) / var7), 0, 128);
              var3 = MusicPatchNode.field_w.field_d * 2;
              MusicPatchNode.field_w.drawWithIndexedSkipRuns((int)((double)((-640 + var3) * -var9) / var7), 0);
              MusicPatchNode.field_w.drawWithIndexedSkipRuns((int)(-((double)((-640 + var3) * var9) / var7) + (double)(var3 / 2)), 0);
              if (var16 == 0) {
                return;
              }
            }
            if (decompiledFrameRemainder4) {
              SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 430, 27648, 512);
              var3 = ArchiveNetworkClient.field_e.field_d;
              ArchiveNetworkClient.field_e.drawAlpha((int)((double)(-var9 * (-640 + var3)) / var7), 0, 128);
              var3 = RankingQuery.field_k.field_d * 2;
              RankingQuery.field_k.drawWithIndexedSkipRuns((int)((double)(-var9 * (var3 - 640)) / var7), 0);
              RankingQuery.field_k.drawWithIndexedSkipRuns((int)(-((double)((var3 - 640) * var9) / var7) + (double)(var3 / 2)), 0);
              if (var16 == 0) {
                return;
              }
            }
            SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 430, 27648, 512);
            var3 = AlienBackgroundArtwork.field_b.field_d;
            AlienBackgroundArtwork.field_b.drawAlpha((int)((double)((var3 - 640) * -var9) / var7), 0, 128);
            var3 = 2 * MatchingFieldValidator.field_v.field_d;
            MatchingFieldValidator.field_v.draw((int)((double)((var3 - 640) * -var9) / var7), 0);
            MatchingFieldValidator.field_v.drawFlippedHorizontal((int)((double)(var3 / 2) - (double)((-640 + var3) * var9) / var7), 0);
            return;
          }
        } else {
          AccountRegistrationPanel.field_O.drawOpaque(0, 0);
          var3 = MouseWheelInput.field_f.field_d;
          if (LoginMethod.field_e == 2) {
            this.drawBackgroundStreaksAndImpacts((byte) -51);
          }
          var4 = (int)((double)(-var9 * (var3 - 640)) / var7);
          if (LoginMethod.field_e != 0) {
            this.drawCloudSilhouetteAndLightning((byte) 51, var4);
          }
          this.drawAdditiveBackgroundGlows((byte) 0, var4);
          MouseWheelInput.field_f.drawWithIndexedSkipRuns(var4, 0);
          var3 = 2 * WhirlpoolHasher.field_o.field_d;
          WhirlpoolHasher.field_o.drawWithIndexedSkipRuns((int)((double)((var3 - 640) * -var9) / var7), 0);
          WhirlpoolHasher.field_o.drawWithIndexedSkipRuns((int)(-((double)(var9 * (-640 + var3)) / var7) + (double)(var3 / 2)), 0);
          if (var16 == 0) {
            return;
          }
        }
        if (decompiledFrameRemainder5) {
          SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 430, 262656, 11754240);
          var3 = AppletSessionSupport.field_e.field_d;
          var4 = (int)((double)((var3 - 640) * -var9) / var7);
          if (LoginMethod.field_e == 2) {
            this.drawBackgroundStreaksAndImpacts((byte) -101);
          }
          if (LoginMethod.field_e != 0) {
            this.drawCloudSilhouetteAndLightning((byte) -120, var4);
          }
          this.drawAdditiveBackgroundGlows((byte) 0, var4);
          AppletSessionSupport.field_e.drawWithIndexedSkipRuns(var4, 0);
          var3 = WhirlpoolHasher.field_o.field_d * 2;
          WhirlpoolHasher.field_o.drawWithIndexedSkipRuns((int)((double)(-var9 * (-640 + var3)) / var7), 0);
          WhirlpoolHasher.field_o.drawWithIndexedSkipRuns((int)((double)(var3 / 2) - (double)(var9 * (var3 - 640)) / var7), 0);
          if (var16 == 0) {
            return;
          }
        }
        SoftwareRasterizer.fillRectangleVerticalGradient(0, 0, 640, 430, 258, 13932);
        if (LoginMethod.field_e != 0 &&
          0 <= DrPhlogistonSavesTheEarth.field_K) {
          var11_ref_gg = new BranchingArcEffect(PowerUpPickup.field_a, StatefulWidgetStyle.field_y, 70, 0.0, 1.0, 1.0, 1, 1.5, 0.99, 1);
          var11_ref_gg.field_o = var9 >> 3;
          var12 = DrPhlogistonSavesTheEarth.field_K * 128;
          var13 = 64 * DrPhlogistonSavesTheEarth.field_K;
          var13 = var13 >> 8;
          var14 = 255 * DrPhlogistonSavesTheEarth.field_K;
          var12 = var12 >> 8;
          var13 = var13 << 8;
          var14 = var14 >> 8;
          var12 = var12 << 16;
          stackIn_37_0 = var11_ref_gg;
          stackIn_37_1 = -1093327740;
          stackIn_37_2 = 16777215;
          stackIn_38_3 = (LoginMethod.field_e == 2);
          ((BranchingArcEffect) (Object) stackIn_37_0).drawBranchingArc(stackIn_37_1, stackIn_37_2, stackIn_38_3, var14 | (var13 | var12));
        }
        var3 = HyperlinkPainter.field_h.field_d;
        var4 = (int)((double)((var3 - 640) * -var9) / var7);
        if (LoginMethod.field_e != 0) {
          this.drawCloudSilhouetteAndLightning((byte) -105, var4);
        }
        this.drawAdditiveBackgroundGlows((byte) 0, var4);
        HyperlinkPainter.field_h.drawWithIndexedSkipRuns(var4, 0);
        var3 = 2 * WhirlpoolHasher.field_o.field_d;
        WhirlpoolHasher.field_o.drawWithIndexedSkipRuns((int)((double)((var3 - 640) * -var9) / var7), 0);
        WhirlpoolHasher.field_o.drawWithIndexedSkipRuns((int)((double)(var3 / 2) - (double)((var3 - 640) * var9) / var7), 0);
        return;

    }

    private final void integratePlayerMovement(int param0) {
        boolean decompiledFrameRemainder0 = true;
        this.field_D = this.field_D + this.field_j;
        this.field_N = this.field_N + this.field_c;
        if (((!this.field_U ||
          0 >= this.field_w) && (this.field_G.field_h.length <= (this.field_J + 640) &&
          !this.field_eb)) &&
          (decompiledFrameRemainder0 = (!(this.field_ab) ||
          !(150 > ValidationStatusIcon.field_J)))) {
          this.field_c = 5.0;
          decompiledFrameRemainder0 = !(!DrPhlogistonSavesTheEarth.field_D);
        }
        if (decompiledFrameRemainder0) {
          if (this.field_D < 0.0) {
            this.field_j = 0.0;
            this.field_D = 0.0;
          }
          if ((double)MusicPatchEnvelope.field_e + this.field_D > 430.0) {
            this.field_j = 0.0;
            this.field_D = (double)(430 - MusicPatchEnvelope.field_e);
          }
          if (0.0 > this.field_N) {
            this.field_N = 0.0;
            this.field_c = 0.0;
          }
          if (this.field_N + (double)MusicPatchPcmStream.field_l > 640.0) {
            this.field_c = 0.0;
            this.field_N = (double)(-MusicPatchPcmStream.field_l + 640);
          }
          this.field_j = this.field_j - this.field_j / 20.0;
          this.field_c = this.field_c - this.field_c / 20.0;
        }
        this.field_M.setScaledPan(ConfirmedEmailAvailabilityValidator.computeHorizontalAudioPan(125, (int)this.field_N));
        this.field_z.setScaledPan(ConfirmedEmailAvailabilityValidator.computeHorizontalAudioPan(119, (int)this.field_N));
        if (param0 != -8499) {
          this.advanceImpactEffects(-18);
        }
        if (this.field_z.isSamplePositionOutOfRange() &&
          this.field_z.getSamplePosition() == ((PcmSample) (this.field_z.field_i)).field_i.length) {
          this.field_z.setSamplePosition(-1);
          ClientFrameQueues.playSoundEffectAtVolumeAndPan(-27610, 32, ConfirmedEmailAvailabilityValidator.computeHorizontalAudioPan(105, (int)this.field_N), GameProgressUpdate.field_r[8]);
        }
    }

    final void returnToMenuWithRunResults(byte param0) {
        int var2;
        int var3;
        int stackIn_3_0 = 0;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        stackIn_3_0 = (CheckboxPainter.field_g > 0) ? 0 : 11;
        IterableNodeHashTable.field_d = stackIn_3_0;
        if (StartupMeshMaterial.field_h != 0) {
          RasterStateSnapshot.switchGameMenuPage(-76, false, 9);
          if (var3 != 0) {
            if (0 == this.field_H) {
              RasterStateSnapshot.switchGameMenuPage(-109, false, 0);
              RasterStateSnapshot.switchGameMenuPage(-106, false, 2);
            } else {
              RasterStateSnapshot.switchGameMenuPage(-106, false, 2);
            }
          }
        } else {
          if (0 == this.field_H) {
            RasterStateSnapshot.switchGameMenuPage(-109, false, 0);
            if (var3 != 0) {
              RasterStateSnapshot.switchGameMenuPage(-106, false, 2);
            }
          } else {
            RasterStateSnapshot.switchGameMenuPage(-106, false, 2);
          }
        }
        if (param0 <= 35) {
          this.integratePlayerMovement(-104);
        }
        if (this.requiresLoginForRunResults(31578)) {
          GouraudRasterizer.field_d = 5;
        }
        if (!GuestSessionSupport.isGuestSession(0)) {
          LevelActor.field_h = this.buildRunScoreSubmission((byte) -68);
        }
        var2 = 0;
        while (this.field_n.length > var2) {
          if (var3 == 0) {
            if (null != this.field_n[var2]) {
              this.field_n[var2].detachActorAudio(7769);
            }
            var2++;
            continue;
          }
          break;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_db = null;
        field_V = null;
        if (param0 != 24342) {
          LevelSession.clearStaticReferences(-24);
        }
        field_Y = null;
        field_K = null;
    }

    private final void resolvePlayerActorContact(LevelActor param0, int param1) {
        RuntimeException runtimeException = null;
        double var3_double = 0.0;
        double var5 = 0.0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            !param0.field_s &&
            0 > this.field_fb) {
            var3_double = this.field_c - param0.field_l;
            var5 = -param0.field_j + this.field_j;
            if (param1 > -115) {
              this.advanceImpactEffects(-90);
            }
            if (!GameplayPresentationSupport.field_c[param0.field_Q]) {
              this.field_c = -(var3_double / 2.0) + param0.field_l;
              this.field_j = param0.field_j - var5 / 2.0;
              if (DrPhlogistonSavesTheEarth.field_D) {
                this.field_c = param0.field_l - var3_double;
                this.field_j = -var5 + param0.field_j;
              }
            } else {
              this.field_c = param0.field_l - var3_double;
              this.field_j = -var5 + param0.field_j;
            }
            this.field_N = this.field_N + this.field_c;
            this.field_D = this.field_D + this.field_j;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_15_0 = runtimeException;
          stackIn_15_1 = new StringBuilder().append("j.OB(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    final void resetLevelSession(int param0) {
        int var2 = 0;
        int var3 = 0;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        if (param0 <= 79) {
          return;
        }
        do {
          if (this.field_m.length <= var2) {
            var2 = 0;
            break;
          }
          this.field_m[var2] = null;
          var2++;
        } while (var3 == 0);
        do {
          if (this.field_v.length <= var2) {
            var2 = 0;
            break;
          }
          this.field_v[var2] = null;
          var2++;
        } while (var3 == 0);
        do {
          if (this.field_d.length <= var2) {
            var2 = 0;
            break;
          }
          this.field_d[var2] = null;
          var2++;
        } while (var3 == 0);
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (this.field_n.length <= var2))) {
          if (var3 == 0) {
            if (null != this.field_n[var2]) {
              this.field_n[var2].detachActorAudio(7769);
            }
            this.field_n[var2] = null;
            var2++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          var2 = 0;
        }
        while (this.field_B.length > var2) {
          this.field_B[var2] = null;
          var2++;
          if (var3 != 0) {
            return;
          }
        }
        EmailAddressValidator.field_d.bindAsRenderTarget();
        SoftwareRasterizer.clearRaster();
        ArchiveRequest.field_C.setAsRasterTarget(119);
        LogoSpecularTable.field_a = 0;
        this.field_b = 0;
        EmailAddressValidator.field_f = 0;
        HighscoreSubmissionRequest.field_k = 0;
        this.field_U = false;
        MatchingFieldValidator.field_u = 0;
        this.field_J = 0;
        SecondaryNodeDeque.field_c = 0;
        BitPacketBuffer.field_m = 0;
        this.field_Z = 0;
        this.field_ab = false;
        this.field_u = 0;
        IntrusiveNode.field_f = 0;
        this.field_S = 0;
        CursorBackedSecondaryDeque.field_d = false;
        GameplayPresentationSupport.field_b = 0;
        return;
    }

    private final void advancePowerUpPickups(int param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 < 18) {
          field_ib = -47;
        }
        var2 = 0;
        while (var2 < 160) {
          if (var3 == 0) {
            if (null != this.field_d[var2]) {
              EmailAddressValidator.field_f = EmailAddressValidator.field_f | 1 << this.levelNumber;
              if (this.field_d[var2].advancePickupAndCheckExpiry((byte) -127)) {
                this.field_d[var2] = null;
                MatchingFieldValidator.field_u = MatchingFieldValidator.field_u | 1 << this.levelNumber;
              }
            }
            var2++;
            continue;
          }
          break;
        }
    }

    private final void queueActorImpactEffect(int param0, int param1, int param2, LevelActor param3, int param4) {
        int var6_int = 0;
        LevelImpactEffect var7 = null;
        try {
          if (param4 > -106) {
            this.drawScrollingLevelBackground(127);
          }
          var6_int = this.findOrResetImpactEffectSlot((byte) 105);
          var7 = new LevelImpactEffect(param3.field_w, param0, param1, param2);
          if (param3.isBossActor(-83)) {
            IndexedSpriteState.field_e = var7;
          }
          this.field_B[var6_int] = var7;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "j.LA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    private final void drawActiveImpactEffects(int param0) {
        int var2;
        int var3;
        int var4;
        int var2Lifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        while (var2 < 3801) {
          if (null != this.field_B[var2]) {
            this.field_B[var2].drawImpactEffect(true);
          }
          var2++;
          if (var4 == 0) {
            continue;
          }
          break;
        }
        var3 = 68 % ((16 - param0) / 58);
        if (null != GameplayPresentationSupport.field_e) {
          var2Lifetime1 = 0;
          while (!(ParticleTrail.field_j.length <= var2Lifetime1)) {
            if (var4 != 0) {
              break;
            }
            if (null != ParticleTrail.field_j[var2Lifetime1]) {
              ParticleTrail.field_j[var2Lifetime1].drawImpactEffect(true);
            }
            var2Lifetime1++;
          }
        }
    }

    private final void recordDefeatedActor(LevelActor param0, int param1) {
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          boolean decompiledFrameRemainder3 = true;
          boolean decompiledFrameRemainder2 = true;
          boolean decompiledFrameRemainder1 = true;
          boolean decompiledFrameRemainder0 = true;
          this.field_cb[param0.field_Q] = this.field_cb[param0.field_Q] + 1;
          var3_int = param0.field_Q;
          if (((2 != var3_int ||
            var4 != 0) && (var3_int != 39 ||
            var4 != 0) && (var3_int != 47 ||
            var4 != 0)) &&
            (decompiledFrameRemainder0 = (var3_int != 4))) {
            decompiledFrameRemainder1 = (var3_int != 14 ||
              var4 != 0);
            if (((decompiledFrameRemainder1) &&
              (decompiledFrameRemainder1 = (var3_int != 13))) &&
              (decompiledFrameRemainder2 = (var3_int != 12 ||
              var4 != 0)) &&
              (decompiledFrameRemainder3 = (var3_int == 36))) {
              decompiledFrameRemainder2 = (var4 != 0);
            }
          }
          if (((decompiledFrameRemainder3) && (decompiledFrameRemainder2) && (decompiledFrameRemainder1) && (decompiledFrameRemainder0)) &&
            (decompiledFrameRemainder3 = (this.field_cb[47] + (this.field_cb[2] + this.field_cb[39]) == 15))) {
            this.unlockAchievement(0, 255, (byte) -123);
            decompiledFrameRemainder3 = (var4 != 0);
          }
          if (((decompiledFrameRemainder3) && (decompiledFrameRemainder2) && (decompiledFrameRemainder1)) &&
            (decompiledFrameRemainder3 = (15 == this.field_cb[param0.field_Q]))) {
            this.unlockAchievement(1, 254, (byte) -83);
            decompiledFrameRemainder3 = (var4 != 0);
          }
          if (((decompiledFrameRemainder3) && (decompiledFrameRemainder2)) &&
            (decompiledFrameRemainder3 = (this.field_cb[14] + this.field_cb[13] == 15))) {
            this.unlockAchievement(2, 253, (byte) -127);
            decompiledFrameRemainder3 = (var4 != 0);
          }
          if ((decompiledFrameRemainder3) &&
            (this.field_cb[36] + this.field_cb[12] == 15)) {
            this.unlockAchievement(3, 252, (byte) -77);
          }
          if (param1 < 39) {
            this.field_L = 106;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_38_0 = var3;
          stackIn_38_1 = new StringBuilder().append("j.SA(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void losePlayerLife(int param0) {
        boolean stackIn_29_0 = false;
        boolean stackIn_31_1 = false;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_eb) {
          return;
        }
        this.field_w = this.field_w - 1;
        this.setPlayerShieldStrength(255, 0);
        IntrusiveNode.detachSoundEffectStream(this.field_M, param0 ^ -6799);
        if (this.levelNumber >= 0) {
          LogoSpecularTable.field_a = LogoSpecularTable.field_a | 1 << this.levelNumber;
          IntrusiveNode.field_f = IntrusiveNode.field_f | 1 << this.levelNumber;
        }
        this.field_fb = 225;
        scanLoop1: while (true) {
          if (this.field_L > 1) {
            this.field_d[this.findFreePickupSlot(ProxyAuthenticationRequiredException.bitwiseXor(param0, -6111))] = new PowerUpPickup(this.field_N, this.field_D, 7, true, false);
            this.field_L = this.field_L - 1;
            if (var5 != 0) {
              break scanLoop1;
            }
            if (var5 == 0) {
              continue;
            }
          }
          while (this.field_A > 1) {
            this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(this.field_N, this.field_D, 1, true, false);
            this.field_A = this.field_A - 1;
            if (var5 != 0) {
              break scanLoop1;
            }
            if (var5 == 0) {
              continue;
            }
            break;
          }
          this.field_u = 0;
          break;
        }
        if (param0 != -6111) {
          this.resolvePlayerActorCollisions((byte) -99);
        }
        this.field_S = 0;
        var2 = ConfirmedEmailAvailabilityValidator.computeHorizontalAudioPan(110, (int)this.field_N);
        if (this.field_w <= 0) {
          IterableNodeHashTable.field_i = false;
          var3 = 0;
          scanLoop2: while (true) {
            if (var3 < this.field_n.length) {
              if (var5 != 0) {
                break scanLoop2;
              }
              if (this.field_n[var3] != null &&
                !this.field_n[var3].field_s) {
                var4 = this.field_n[var3].field_Q;
                stackIn_29_0 = IterableNodeHashTable.field_i;
                stackIn_31_1 = (var4 == 5) || (var4 == 11) || (var4 == 17) || (var4 == 18);
                IterableNodeHashTable.field_i = stackIn_29_0 | stackIn_31_1;
              }
              var3++;
              if (var5 == 0) {
                continue;
              }
            }
            ByteArrayPoolSupport.switchMusicTrack(param0 + 6110, false, MaskedTextFieldPainter.field_x);
            this.field_eb = true;
            ClientFrameQueues.playSoundEffectAtVolumeAndPan(-27610, 64, var2, GameProgressUpdate.field_r[9]);
            this.checkLevelPerformanceAchievements(param0 ^ -6049);
            break;
          }
          this.field_s = this.field_J;
          if (var5 == 0) {
            return;
          }
        }
        this.queueImpactEffect(9, MusicPatchEnvelope.field_q + (int)this.field_D, -1, (int)this.field_N + MusicPatchPcmStream.field_p, param0 ^ -31963);
        this.field_z.setScaledVolume(64);
        PacketBuffer.queueSoundSamplePlayback(param0 ^ 1630761897, this.field_z);
        return;
    }

    private final void drawLevelHud(int param0) {
        int stackIn_11_0 = 0;
        int stackIn_24_1 = 0;
        IndexedSprite stackIn_26_0 = null;
        int stackIn_26_1 = 0;
        int stackIn_26_2 = 0;
        int stackIn_40_0 = 0;
        int stackIn_52_0 = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        String var10 = null;
        int var11_int = 0;
        BinaryBitmapFont var11 = null;
        int var12_int = 0;
        RgbSprite var12 = null;
        int var13_int = 0;
        double var13 = 0.0;
        int var15_int = 0;
        Runtime var15 = null;
        int var16 = 0;
        int var17 = 0;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var16Lifetime1;
        var17 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        GameplayHudResources.field_c.draw(0, 0);
        var2 = (double)this.field_gb / 256.0 * 3.141592653589793;
        var4 = 89;
        var5 = 464;
        var6 = var4 - (int)(DequeWidgetContainer.sampleCosine(var2, param0 + 35407) * 27.0);
        var7 = -(int)(27.0 * KeyboardAndHudState.sampleSine(65535, var2)) + var5;
        var8 = -1;
        scanLoop1: while (true) {
          if (var8 <= 1) {
            stackIn_11_0 = -1;
            if (var17 != 0) {
              break scanLoop1;
            }
            var9 = stackIn_11_0;
            while (var9 <= 1) {
              SoftwareRasterizer.drawLine(var4 + var9, var8 + var5, var6, var7, 16711680);
              var9++;
            }
            var8++;
            continue scanLoop1;
          }
          SoftwareRasterizer.fillCircle(89, 464, 3, 16711680);
          var8 = this.field_H;
          stackIn_11_0 = -1;
          break;
        }
        var9 = stackIn_11_0;
        do {
          if (0 == var8) {
            if (var9 < 6) {
              var9 = 6;
            }
            break;
          }
          var9++;
          var8 = var8 / 10;
        } while (var17 == 0);
        var10_int = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (var9 < var10_int))) {
          var11_int = (int)(Math.floor((double)this.field_H / Math.pow(10.0, (double)(var10_int + 1))) * Math.pow(10.0, (double)(1 + var10_int)));
          var12_int = (int)Math.floor((double)(-var11_int + this.field_H) / Math.pow(10.0, (double)var10_int));
          stackIn_26_0 = DraggableWidgetContainer.field_S[var12_int];
          stackIn_26_1 = ~var9;
          stackIn_26_2 = -7;
          if (var17 == 0) {
            if (stackIn_26_1 == stackIn_26_2) {
              stackIn_24_1 = 21;
            } else {
              stackIn_24_1 = 18;
            }
            ((IndexedSprite) (Object) stackIn_26_0).drawOpaque(-(stackIn_24_1 * var10_int) + 320, 438);
            var10_int++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_26_0 = DraggableWidgetContainer.field_S[this.field_L];
          stackIn_26_1 = 161;
          stackIn_26_2 = 438;
        }
        ((IndexedSprite) (Object) stackIn_26_0).drawOpaque(stackIn_26_1, stackIn_26_2);
        if (this.field_w >= 0) {
          DraggableWidgetContainer.field_S[this.field_w].drawOpaque(383, 438);
        }
        LabeledWidgetContainer.field_R[DisplayNameSelectionPanel.field_J].draw(408, 429);
        SoftwareRasterizer.saveClip(this.field_t);
        SoftwareRasterizer.setClip(400, 425, 515, 475);
        if (this.field_J - DisplayNameSupport.field_c <= 10) {
          LabeledWidgetContainer.field_R[PowerUpPickup.field_t].draw(408, -((-DisplayNameSupport.field_c + this.field_J) * 5) + 479);
          if (var17 != 0) {
            LabeledWidgetContainer.field_R[PowerUpPickup.field_t].draw(408, 429);
          }
        } else {
          LabeledWidgetContainer.field_R[PowerUpPickup.field_t].draw(408, 429);
        }
        SoftwareRasterizer.restoreClip(this.field_t);
        var10 = "x" + this.field_A;
        var11 = ScriptFontResources.field_b;
        var12 = new RgbSprite(var11.stringWidth(var10), var11.field_x + var11.field_S);
        var12.bindAsRenderTarget();
        if (param0 != -2639) {
          this.field_T = -118;
        }
        var11.drawString(var10, 0, var11.field_x, 16777215, -1);
        ArchiveRequest.field_C.setAsRasterTarget(116);
        var12.drawHalfSize(-(var12.field_y / 2) + 503, var12.field_w / 2 + 443);
        if (this.field_Z > 0) {
          stackIn_40_0 = (this.field_Z % 20 < 10) ? 16711680 : 0;
          var13_int = stackIn_40_0;
          ScriptFontResources.field_b.drawRightAligned(AwtRasterBuffer.field_b, 620, ScriptFontResources.field_b.field_x + 10, var13_int, 0);
        }
        var4Lifetime1 = 551;
        var5Lifetime1 = 464;
        var13 = (double)this.field_u / 200.0 * 3.141592653589793;
        var6Lifetime1 = -(int)(27.0 * DequeWidgetContainer.sampleCosine(var13, 32768)) + var4Lifetime1;
        var7Lifetime1 = -(int)(KeyboardAndHudState.sampleSine(param0 + 68174, var13) * 27.0) + var5Lifetime1;
        var15_int = -1;
        scanLoop2: while (true) {
          if (var15_int <= 1) {
            stackIn_52_0 = -1;
            if (var17 != 0) {
              break scanLoop2;
            }
            var16 = stackIn_52_0;
            while (var16 <= 1) {
              SoftwareRasterizer.drawLine(var4Lifetime1 + var16, var5Lifetime1 + var15_int, var6Lifetime1, var7Lifetime1, 16711680);
              var16++;
            }
            var15_int++;
            continue scanLoop2;
          }
          SoftwareRasterizer.fillCircle(89, 464, 3, 16711680);
          stackIn_52_0 = this.field_F ? 1 : 0;
          break;
        }
        if (stackIn_52_0 != 0) {
          KeyboardAndHudState.field_d.drawCentred("lvl: " + Integer.toString(this.levelNumber) + "; fps: " + AccountFormSupport.field_a, 112, 32, 65280, 65280);
          KeyboardAndHudState.field_d.drawRightAligned("Bonus: " + this.field_R, 630, 32, 16777215, 16777215);
          var15 = Runtime.getRuntime();
          var16Lifetime1 = (int)(var15.totalMemory() - var15.freeMemory()) >> 20;
          KeyboardAndHudState.field_d.drawCentred(Integer.toString(var16Lifetime1), 330, 35, 16711680, 16711680);
        }
        return;
    }

    private final void updateBackgroundGlowTexture(int param0) {
        if (LoginMethod.field_e != 2) {
          return;
        }
        if (param0 != 215) {
          this.advancePowerUpPickups(45);
        }
        if ((this.field_J & 1) == 0) {
          return;
        }
        EmailAddressValidator.field_d = ValidationStatusIcon.updateMaskedGlowTexture(EmailAddressValidator.field_d, 65280, (-8096 + this.field_J) / 20, FullscreenFocusCanvas.field_f, 16711680, true);
    }

    private final void drawPlayerProjectilesAndArc(int param0) {
        int var2_int;
        BranchingArcEffect var2;
        int var3;
        BranchingArcEffect stackIn_13_0 = null;
        int stackIn_13_1 = 0;
        int stackIn_13_2 = 0;
        boolean stackIn_14_3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != -3) {
          this.drawLevelFrame(-39);
        }
        var2_int = 0;
        while (var2_int < 1400) {
          if (var3 == 0) {
            if (this.field_m[var2_int] != null) {
              this.field_m[var2_int].drawProjectileAndTrail((byte) 119);
            }
            var2_int++;
            continue;
          }
          break;
        }
        if (this.field_a) {
          var2 = new BranchingArcEffect((int)((double)MusicPatchPcmStream.field_p + this.field_N), (int)((double)MusicPatchEnvelope.field_q + this.field_D), 15, 0.0, 6.283185307179586, 1.5707963267948966, 3, 1.9, 0.92, this.field_J >> 1);
          stackIn_13_0 = var2;
          stackIn_13_1 = -1093327740;
          stackIn_13_2 = 16777215;
          stackIn_14_3 = (LoginMethod.field_e == 2);
          ((BranchingArcEffect) (Object) stackIn_13_0).drawBranchingArc(stackIn_13_1, stackIn_13_2, stackIn_14_3, 8405247);
          this.field_a = false;
        }
        return;
    }

    private final void drawPlayerShipAndEffects(int param0) {
        int stackIn_16_0;
        int stackIn_16_1;
        int stackIn_16_2;
        int stackIn_16_3;
        int stackIn_17_4 = 0;
        int stackIn_19_3;
        int[] stackIn_20_4;
        int stackIn_36_0 = 0;
        int stackIn_36_1 = 0;
        IndexedSprite var2 = null;
        IndexedSprite[] var3_ref_he__ = null;
        int var3 = 0;
        int var4 = 0;
        IndexedSprite var5 = null;
        IndexedSprite var6 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (0 >= this.field_fb) {
          var5 = ArchiveIndex.field_e;
          var2 = var5;
          if (this.field_y) {
            var5.drawTinted(-var5.field_a + (int)this.field_N, (int)this.field_D - var5.field_f, 128, this.field_r);
            this.field_y = false;
            if (var4 != 0) {
              var5.draw(-var5.field_a + (int)this.field_N, (int)this.field_D - var5.field_f);
              var3_ref_he__ = PlayerSpawnAnimationAssets.field_b;
              var6 = var3_ref_he__[(-1 + var3_ref_he__.length) * (225 - this.field_fb) / 225];
              var2 = var6;
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 430, 16777215, this.field_fb * 255 / 225);
              var2.drawAlpha(-var6.field_a + (int)this.field_N, -var6.field_f + (int)this.field_D, (225 - this.field_fb) * 256 / 225);
            }
          } else {
            var5.draw(-var5.field_a + (int)this.field_N, (int)this.field_D - var5.field_f);
            if (var4 != 0) {
              var3_ref_he__ = PlayerSpawnAnimationAssets.field_b;
              var6 = var3_ref_he__[(-1 + var3_ref_he__.length) * (225 - this.field_fb) / 225];
              var2 = var6;
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 430, 16777215, this.field_fb * 255 / 225);
              var2.drawAlpha(-var6.field_a + (int)this.field_N, -var6.field_f + (int)this.field_D, (225 - this.field_fb) * 256 / 225);
            }
          }
        } else {
          var3_ref_he__ = PlayerSpawnAnimationAssets.field_b;
          var6 = var3_ref_he__[(-1 + var3_ref_he__.length) * (225 - this.field_fb) / 225];
          var2 = var6;
          SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 430, 16777215, this.field_fb * 255 / 225);
          var2.drawAlpha(-var6.field_a + (int)this.field_N, -var6.field_f + (int)this.field_D, (225 - this.field_fb) * 256 / 225);
        }
        if (param0 != -5651) {
          return;
        }
        var3 = 0;
        scanLoop1: while (true) {
          if (var3 < this.field_h.length) {
            this.field_h[var3].drawParticleTrail(param0 + 5650);
            stackIn_36_0 = ~this.field_u;
            stackIn_36_1 = -1;
            if (var4 != 0) {
              if (stackIn_36_0 > stackIn_36_1) {
                this.field_k[var3].drawParticleTrail(-1);
                var3++;
                return;
              }
              break scanLoop1;
            }
            if (stackIn_36_0 < stackIn_36_1) {
              stackIn_16_0 = (int)((double)MusicPatchPcmStream.field_l + this.field_N) << 4;
              stackIn_16_1 = (int)(this.field_D + (double)MusicPatchEnvelope.field_q) << 4;
              stackIn_16_2 = 256;
              stackIn_16_3 = this.field_u;
              if (50 < this.field_u) {
                stackIn_17_4 = 2;
              } else {
                stackIn_17_4 = 4;
              }
              stackIn_19_3 = stackIn_16_3 / stackIn_17_4;
              if (50 >= this.field_u) {
                stackIn_20_4 = DualLinkNode.field_j;
              } else {
                stackIn_20_4 = DualLinkNode.field_l;
              }
              SoftwareRasterizer.addRadialGlow(stackIn_16_0, stackIn_16_1, stackIn_16_2, stackIn_19_3, stackIn_20_4);
            }
            var3++;
            continue;
          }
          if (!this.field_eb) {
            break scanLoop1;
          }
          if (null == this.field_k) {
            break scanLoop1;
          }
          var3 = 0;
          while (var3 < this.field_k.length) {
            this.field_k[var3].drawParticleTrail(-1);
            var3++;
            if (var4 != 0) {
              return;
            }
          }
          break;
        }
        GameLoginPacketSupport.field_c = var2;
        return;
    }

    private final void collectOverlappingPowerUps(int param0) {
        int var2;
        PowerUpPickup var3;
        int var4;
        int var5;
        boolean decompiledFrameCompleted0 = true;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if ((200 > this.field_fb ||
          !(ValidationStatusIcon.field_J <= 0)) && this.field_w > 0) {
          var2 = 0;
          while (160 > var2) {
            var3 = this.field_d[var2];
            if (var5 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
            if (var3 != null &&
              SpritePixelCollision.overlapsOpaquePixels(GameLoginPacketSupport.field_c, (int)this.field_N, (int)this.field_D, var3.field_n, (int)var3.field_d, (int)var3.field_k)) {
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameRemainder1 = true;
              boolean decompiledFrameRemainder4 = true;
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder0 = true;
              var4 = var3.field_g;
              if (((4 != var4 ||
                var5 != 0) && (var4 != 5 ||
                var5 != 0) && (var4 != 6 ||
                var5 != 0)) &&
                (decompiledFrameRemainder0 = (7 != var4)) &&
                (decompiledFrameRemainder3 = (3 != var4)) &&
                (decompiledFrameRemainder4 = (var4 != 2 ||
                var5 != 0)) &&
                (decompiledFrameRemainder2 = (var4 == 1))) {
                decompiledFrameRemainder1 = false;
              }
              if ((decompiledFrameRemainder4) &&
                (decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1) &&
                (decompiledFrameRemainder0)) {
                this.addDifficultyScaledScore((byte) -90, var3.field_m);
                decompiledFrameRemainder2 = false;
              }
              if ((decompiledFrameRemainder4) &&
                (decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                this.field_L = this.field_L + 1;
                decompiledFrameRemainder2 = false;
              }
              if ((decompiledFrameRemainder4) &&
                (decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                this.field_w = this.field_w + 1;
                if (!(9 >= this.field_w)) {
                  this.field_w = 9;
                }
                decompiledFrameRemainder2 = false;
              }
              if ((decompiledFrameRemainder2) &&
                (decompiledFrameRemainder1)) {
                this.setPlayerShieldStrength(this.field_gb + 64, 0);
                decompiledFrameRemainder2 = false;
              }
              if (decompiledFrameRemainder2) {
                this.field_A = this.field_A + 1;
              }
              this.setPlayerShieldStrength(this.field_gb, 0);
              this.field_d[var2] = null;
              HighscoreSubmissionRequest.field_k = HighscoreSubmissionRequest.field_k | 1 << this.levelNumber;
              DisplayNameSelectionPanel.playPannedSoundEffect(GameProgressUpdate.field_r[70], ConfirmedEmailAvailabilityValidator.computeHorizontalAudioPan(118, (int)this.field_N), -1321705304);
            }
            var2++;
          }
        }
        if ((decompiledFrameCompleted0) &&
          (param0 < 91)) {
          this.field_v = (LevelProjectile[]) null;
        }

    }

    final void tickLevelSession(int param0) {
        int fieldTemp$0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_66_1 = 0;
        int var2_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        LevelActor var5 = null;
        RgbSprite var6 = null;
        LevelActor var7 = null;
        LevelActor var8 = null;
        LevelActor var9 = null;
        LevelActor var8Lifetime1;
        LevelActor var8Lifetime2;
        int var2_intLifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 > -67) {
          this.drawAchievementNotification((byte) 58);
        }
        if (BufferedSocket.field_a == -150) {
          System.gc();
        }
        if (~BalancedTextWrapper.field_b != ~this.levelNumber) {
          this.initializeBackgroundGlowPositions((byte) 111);
        }
        if (null != this.field_I.beginForward(-11151)) {
          fieldTemp$0 = this.field_bb + 1;
          this.field_bb = this.field_bb + 1;
          if (fieldTemp$0 == 335) {
            this.field_bb = 0;
            this.field_I.removeFirst(180479896);
          }
        }
        while (true) {
          if (ClientFrameQueues.pollKeyboardEvent(-114)) {
            stackIn_66_0 = 150;
            stackIn_66_1 = ValidationStatusIcon.field_J;
            if (var4 == 0) {
              if (stackIn_66_0 < stackIn_66_1) {
                ValidationStatusIcon.field_J = 500;
              }
              if (AchievementArtwork.field_c != 13) {
                continue;
              }
              if (null != DequeCursor.field_b) {
                var6 = DequeCursor.field_b;
                ArrayBlockSupport.copyIntRange(SoftwareRasterizer.field_l, 0, var6.field_B, 0, var6.field_B.length);
              } else {
                DequeCursor.field_b = SpriteAndRasterEffects.copyRasterToRgbSprite();
              }
              DequeCursor.field_b.bindAsRenderTarget();
              SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 480, 22070844, 255);
              ArchiveRequest.field_C.setAsRasterTarget(117);
              RasterStateSnapshot.switchGameMenuPage(-78, false, 1);
              return;
            }
            break;
          }
          this.integratePlayerMovement(-8499);
          this.advanceTutorialHints((byte) -1);
          this.advanceBackgroundStreaksAndImpacts(1052688);
          this.updateRainAndLightning(0);
          if (BufferedSocket.field_a > 0) {
            this.processPlayerControls(215);
            this.spawnScheduledLevelActors(114);
            this.advanceProjectilesAndQueuedBursts(true);
            this.advancePowerUpPickups(19);
            this.advanceImpactEffects(0);
            this.updateBackgroundGlowTexture(215);
            this.updateActorsAndRemoveExpired(0);
            this.collectOverlappingPowerUps(114);
            if (ValidationStatusIcon.field_J == 0) {
              this.resolveActorTerrainAndPickupCollisions(-6718);
              this.resolveProjectileActorCollisions(true);
              if (!this.field_eb) {
                this.resolvePlayerActorCollisions((byte) 123);
              }
            }
            this.advanceRunEndingSequence(-125);
            this.field_fb = this.field_fb - 1;
            if (this.field_fb > 0) {
              this.queueImpactEffect(11, (int)this.field_D + ActorParticleTrail.nextBoundedRandomInt(MusicPatchEnvelope.field_e, 4, this.field_l), -1, (int)this.field_N + ActorParticleTrail.nextBoundedRandomInt(MusicPatchPcmStream.field_l, 4, this.field_l), 27396);
            }
            this.field_Z = this.field_Z - 1;
            if (this.canContinueLevelScroll(115)) {
              this.field_J = this.field_J + 1;
              this.field_l.setSeed((long)(this.field_J + (this.levelNumber << 16)));
              if (var4 == 0) {
                return;
              }
            }
            if (!this.field_U ||
              this.field_ab) {
              var2_int = 0;
              while (true) {
                if (var2_int < 1600) {
                  var5 = this.field_n[var2_int];
                  var8 = var5;
                  var8Lifetime2 = var5;
                  var7 = var5;
                  if (var4 == 0) {
                    boolean decompiledFrameRemainder0 = true;
                    if (var7 != null) {
                      if (var7.isSceneryActor(false) ||
                        WeightedCacheEntry.field_v[var5.field_Q] ||
                        !(0 < var7.field_H)) {
                        if (!(!GameplayPresentationSupport.field_c[var5.field_Q])) {
                          var7.field_o = var7.field_o + 1.0;
                        }
                        decompiledFrameRemainder0 = false;
                      }
                      else {
                        this.spawnActorDestructionEffects(119, (LevelProjectile) null, var5);
                        this.field_n[var2_int].detachActorAudio(7769);
                        this.field_n[var2_int] = null;
                      }
                    }
                    var2_int++;
                    continue;
                  }
                } else {
                  this.advanceLevelCompletion(1);
                }
                break;
              }
              if (var4 == 0) {
                return;
              }
            }
            this.field_J = this.field_J + 1;
            this.field_l.setSeed((long)(this.field_J + (this.levelNumber << 16)));
            var2_intLifetime1 = this.levelNumber;
            if (var2_intLifetime1 == 2 &&
              var4 == 0) {
              if (this.field_J % 298 != 0) {
                return;
              }
              var2_intLifetime1 = ActorParticleTrail.nextBoundedRandomInt(9, 4, this.field_l) + 19;
              if (var2_intLifetime1 >= 21) {
                var2_intLifetime1 += 2;
              }
              var8Lifetime1 = this.spawnLevelActor(0, true, var2_intLifetime1, this.field_J, 0, true);
              var8Lifetime1.field_H = 1;
              var8Lifetime1.applyDamageAndCheckDestruction(2, 10);
              var8Lifetime1.field_N = (double)(-var8Lifetime1.getCurrentActorSprite((byte) 55).field_c + 430);
              var8Lifetime1.field_o = 640.0;
              return;
            } else {
              if (var2_intLifetime1 == 5 &&
                var4 == 0) {
                return;
              }
              if (var2_intLifetime1 != 8) {
                return;
              }
            }
            if (0 != this.field_J % EmailAvailabilityQuery.field_b[0].field_d) {
              return;
            }
            var9 = this.spawnLevelActor(0, true, 31, this.field_J, 0, true);
            var9.field_N = (double)(430 - var9.getCurrentActorSprite((byte) 55).field_c);
            var9.field_o = 640.0;
            if (var4 == 0) {
              return;
            }
          }
          stackIn_66_0 = ~BufferedSocket.field_a;
          stackIn_66_1 = 149;
          break;
        }
        if (stackIn_66_0 == stackIn_66_1) {
          this.spawnScheduledLevelActors(116);
        }
        var2 = -((double)BufferedSocket.field_a / -150.0) + 1.0;
        BufferedSocket.field_a = BufferedSocket.field_a + 1;
        this.field_N = (double)(-MusicPatchPcmStream.field_l) + (double)(275 + MusicPatchPcmStream.field_l) * var2;
        if (ParticleTrail.field_f[83]) {
          BufferedSocket.field_a = BufferedSocket.field_a + 10;
          return;
        }
        return;
    }

    private final void resolvePlayerActorCollisions(byte param0) {
        int stackIn_12_0 = 0;
        int stackIn_18_0 = 0;
        int var2 = 0;
        LevelActor var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2Lifetime1;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        while (var2 < 1600) {
          var3 = this.field_n[var2];
          if (var6 != 0) {
            return;
          }
          if (var3 != null &&
            var3.canBeHitByProjectileRay(-117) && (SpritePixelCollision.overlapsOpaquePixels(GameLoginPacketSupport.field_c, (int)this.field_N, (int)this.field_D, var3.getCurrentActorSprite((byte) 55), (int)var3.field_o, (int)var3.field_N) ||
            var3.field_D != null &&
            SpritePixelCollision.overlapsOpaquePixels(GameLoginPacketSupport.field_c, (int)this.field_N, (int)this.field_D, var3.field_D, var3.field_d, var3.field_p))) {
            if (var3.field_s) {
              stackIn_12_0 = 0;
            } else {
              stackIn_12_0 = var3.applyDamageAndCheckDestruction(16, 10) ? 1 : 0;
            }
            var4 = stackIn_12_0;
            if (var3.field_Q != 6 &&
              var3.field_Q != 37) {
              if (!WeightedCacheEntry.field_v[var3.field_Q]) {
                stackIn_18_0 = (!var3.field_s) ? 16 : 1;
                var5 = stackIn_18_0;
                this.setPlayerShieldStrength(-var5 + this.field_gb, 0);
              } else {
                this.setPlayerShieldStrength(this.field_gb - 8, 0);
              }
            } else {
              var4 = 1;
              this.setPlayerShieldStrength(-100 + this.field_gb, 0);
            }
            if (var4 == 0) {
              this.resolvePlayerActorContact(var3, -128);
            } else {
              this.recordDefeatedActor(var3, 122);
              this.addDifficultyScaledScore((byte) -82, WeightedCacheEntry.field_x[var3.field_Q]);
              if (var3.isSceneryActor(false)) {
              }
              this.spawnActorDestructionEffects(114, (LevelProjectile) null, var3);
              if (!ClientFrameQueues.field_d[var3.field_Q]) {
                this.field_n[var2].detachActorAudio(7769);
                this.field_n[var2] = null;
              }
              if (var3.isBossActor(40)) {
                this.startBossDestructionSequence(var3, 0);
              }
            }
          }
          var2++;
        }
        var2Lifetime1 = -63 % ((44 - param0) / 57);
        return;
    }

    private final void checkLevelPerformanceAchievements(int param0) {
        int var2;
        if ((BitPacketBuffer.field_m >> this.levelNumber & 1) == 0 &&
          this.field_w > 0) {
          this.unlockAchievement(4, 251, (byte) -95);
        }
        if (0 == (IntrusiveNode.field_f >> this.levelNumber & 1)) {
          this.unlockAchievement(5, 250, (byte) -116);
        }
        if (0 == (1 & LogoSpecularTable.field_a >> this.levelNumber)) {
          this.unlockAchievement(6, 249, (byte) -99);
        }
        var2 = 125 / ((param0 - 82) / 34);
        if ((1 & EmailAddressValidator.field_f >> this.levelNumber) != 0 &&
          0 == (MatchingFieldValidator.field_u >> this.levelNumber & 1) &&
          this.field_w > 0) {
          this.unlockAchievement(7, 248, (byte) -125);
        }
        if ((EmailAddressValidator.field_f >> this.levelNumber & 1) != 0 &&
          0 == (1 & HighscoreSubmissionRequest.field_k >> this.levelNumber) &&
          this.field_w > 0) {
          this.unlockAchievement(8, 247, (byte) -90);
        }
        if ((1 & GameplayPresentationSupport.field_b >> this.levelNumber) == 0 &&
          0 < this.field_w) {
          this.unlockAchievement(9, 246, (byte) -99);
        }
        if (2 == this.levelNumber &&
          this.field_w > 0) {
          this.unlockAchievement(10, 245, (byte) -123);
        }
        if (this.levelNumber == 5 &&
          this.field_w > 0) {
          this.unlockAchievement(11, 244, (byte) -81);
        }
        if (8 == this.levelNumber &&
          this.field_w > 0) {
          this.unlockAchievement(12, 243, (byte) -94);
          if (WidgetStyle.field_G == 2) {
            this.unlockAchievement(14, 241, (byte) -112);
          }
        }
        if (0 == (SecondaryNodeDeque.field_c >> this.levelNumber & 1) &&
          2 >= this.levelNumber && this.field_w > 0) {
          this.unlockAchievement(13, 242, (byte) -96);
        }
    }

    private final int findFirstFreeActorSlot(int param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        if (param0 <= 48) {
          return 48;
        }
        while (this.field_n[var2] != null) {
          var2++;
          if (var3 == 0) {
            continue;
          }
          break;
        }
        return var2;
    }

    final HighscoreSubmissionRequest buildRunScoreSubmission(byte param0) {
        if (0 < this.field_H &&
          !this.field_W) {
          return UiWidget.queueAndSendScoreSubmission(true, this.field_f, this.field_x, 3, this.field_i, 65514, this.field_g, new int[]{this.field_H}, 21);
        }
        if (param0 == -68) {
          return null;
        }
        return (HighscoreSubmissionRequest) null;
    }

    private final void drawCloudSilhouetteAndLightning(byte param0, int param1) {
        FullscreenFocusCanvas.field_e.drawSilhouette(0, 0, 1907987);
        int var3 = -87 / ((-57 - param0) / 40);
        if (RadialSelectorWidget.field_M >= 0) {
          FullscreenFocusCanvas.field_e.drawWithOpacity(0, 0, RadialSelectorWidget.field_M);
        }
    }

    final void setPlayerShieldStrength(int param0, int param1) {
        if (param1 != 0) {
          this.advanceBackgroundStreaksAndImpacts(-84);
        }
        if (this.field_fb < 0) {
          if (this.levelNumber >= 0 &&
            param0 < this.field_gb) {
            IntrusiveNode.field_f = IntrusiveNode.field_f | 1 << this.levelNumber;
          }
          this.field_y = true;
          this.field_gb = param0;
          if (255 < this.field_gb) {
            this.field_gb = 255;
          }
          if (this.field_gb < 0) {
            this.losePlayerLife(-6111);
            if (DrPhlogistonSavesTheEarth.field_D) {
              this.field_r = ClientLookupTables.field_e[this.field_gb];
            }
          } else {
            this.field_r = ClientLookupTables.field_e[this.field_gb];
          }
        }
    }

    private final void advanceRunEndingSequence(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 > -122) {
          this.spawnScheduledLevelActors(-24);
        }
        boolean decompiledFrameCompleted0 = true;
        if (this.field_eb) {
          this.field_M.setScaledVolume(0);
          this.field_u = 0;
          var2 = -this.field_s + this.field_J;
          if (var2 <= 300) {
            boolean decompiledFrameCompleted1 = true;
            this.field_c = this.field_c + (-0.5 + Math.random());
            this.field_j = this.field_j + (-0.4 + Math.random());
            if (this.field_k == null) {
              this.field_k = new ParticleTrail[10];
              var3 = 0;
              while (this.field_k.length > var3) {
                this.field_k[var3] = new ParticleTrail();
                var3++;
                if (var4 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
              }
            }
            if (decompiledFrameCompleted1) {
              var3 = 0;
            }
            while (var3 < this.field_k.length) {
              this.field_k[var3].advanceAndEmitTrailParticle((int)this.field_D + ActorParticleTrail.nextBoundedRandomInt(MusicPatchEnvelope.field_e, 4, this.field_l), var2 / 4, 1049600, -104, 1, (int)this.field_N + ActorParticleTrail.nextBoundedRandomInt(MusicPatchPcmStream.field_l, 4, this.field_l));
              var3++;
              if (var4 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if ((decompiledFrameCompleted0) &&
              (var4 != 0)) {
              this.resetLevelSession(87);
              this.returnToMenuWithRunResults((byte) 76);
            }
          } else {
            this.resetLevelSession(87);
            this.returnToMenuWithRunResults((byte) 76);
          }
        }

    }

    private final void drawGetReadyOverlay(boolean param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5_int = 0;
        String var5 = null;
        int var6 = 0;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = BufferedSocket.field_a * 3 * DraggableWidgetContainer.field_S[0].field_c / -150;
        var3 = (-TextHotspotBounds.field_m.field_h + 640) / 2;
        var4 = -(TextHotspotBounds.field_m.field_h / 2) + 120;
        boolean decompiledSharedTail0 = !(BufferedSocket.field_a <= -25);
        if (!decompiledSharedTail0) {
          TextHotspotBounds.field_m.draw(var3, var4);
          decompiledSharedTail0 = (var6 != 0);
        }
        if (decompiledSharedTail0) {
          var5_int = -(BufferedSocket.field_a * 10);
          var4 = var4 - (255 - var5_int) / 2;
          TextHotspotBounds.field_m.drawAlpha(var3, var4, var5_int);
        }
        SoftwareRasterizer.setClip(var3 + 94, 101 + var4, var3 + 116, var4 + 131);
        var5_int = 0;
        do {
          if (var5_int > 3) {
            SoftwareRasterizer.resetClip();
            ScriptFontResources.field_b.drawCentred(AccountCredentialValue.field_f, 320, 45 + var4, 16777215, 0);
            break;
          }
          DraggableWidgetContainer.field_S[var5_int].drawOpaque(var3 + 94, -var2 + (48 + (var4 + 53 - DraggableWidgetContainer.field_S[0].field_c * -var5_int)));
          var5_int++;
        } while (var6 == 0);
        if (!param0) {
          return;
        }
        var5 = ResourceLoadingStep.field_d + (this.levelNumber / 3 + 1) + "-" + (this.levelNumber % 3 + 1);
        ScriptFontResources.field_b.drawCentred(var5, 320, ScriptFontResources.field_b.field_E + (var4 + 45), 16777215, 0);
        return;
    }

    private final void processPlayerControls(int param0) {
        boolean stackIn_15_0 = false;
        boolean stackIn_21_1 = false;
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (ParticleTrail.field_f[98]) {
          SingleChildWidgetContainer.field_C[0] = true;
          this.field_j = this.field_j - 0.5;
        }
        if (ParticleTrail.field_f[99]) {
          this.field_j = this.field_j + 0.5;
          SingleChildWidgetContainer.field_C[1] = true;
        }
        if (ParticleTrail.field_f[96]) {
          this.field_c = this.field_c - 0.5;
          SingleChildWidgetContainer.field_C[2] = true;
        }
        if (ParticleTrail.field_f[97]) {
          this.field_c = this.field_c + 0.5;
          SingleChildWidgetContainer.field_C[3] = true;
        }
        if (ParticleTrail.field_f[81] &&
          this.field_O) {
          DisplayNameSupport.field_c = this.field_J;
          DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
          scanLoop1: while (true) {
            PowerUpPickup.field_t = (PowerUpPickup.field_t + 1) % 4;
            stackIn_15_0 = CheckboxWidget.field_J[this.levelNumber][PowerUpPickup.field_t];
            do {
              if (!stackIn_15_0) {
                continue scanLoop1;
              }
              stackIn_15_0 = true;
            } while (var3 != 0);
            break;
          }
          StartupPresentation.field_e = stackIn_15_0;
        }
        stackIn_21_1 = !(ParticleTrail.field_f[81]);
        this.field_O = stackIn_21_1;
        if (param0 != 215) {
          return;
        }
        boolean decompiledFrameRemainder3 = true;
        if (ParticleTrail.field_f[TextLayout.field_e] &&
          0 != PowerUpPickup.field_t) {
          if (!CheckboxWidget.field_J[this.levelNumber][0]) {
            this.field_Z = 50;
            if (var3 != 0) {
              DisplayNameSupport.field_c = this.field_J;
              DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
              PowerUpPickup.field_t = 0;
            }
          } else {
            DisplayNameSupport.field_c = this.field_J;
            DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
            PowerUpPickup.field_t = 0;
          }
          StartupPresentation.field_e = true;
          decompiledFrameRemainder3 = (var3 != 0);
        }
        if (decompiledFrameRemainder3) {
          if (!ParticleTrail.field_f[ArchiveRequest.field_A] ||
            PowerUpPickup.field_t == 1) {
            if ((!ParticleTrail.field_f[IntrusiveDeque.field_f] ||
              2 == PowerUpPickup.field_t) &&
              (decompiledFrameRemainder3 = !(!ParticleTrail.field_f[Base37TextSupport.field_c])) &&
              (decompiledFrameRemainder3 = (PowerUpPickup.field_t != 3))) {
              if (CheckboxWidget.field_J[this.levelNumber][3]) {
                DisplayNameSupport.field_c = this.field_J;
                DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
                PowerUpPickup.field_t = 3;
                if (var3 != 0) {
                  this.field_Z = 50;
                }
              } else {
                this.field_Z = 50;
              }
              StartupPresentation.field_e = true;
              decompiledFrameRemainder3 = (var3 != 0);
            }
            if (decompiledFrameRemainder3) {
              if (!CheckboxWidget.field_J[this.levelNumber][2]) {
                this.field_Z = 50;
                if (var3 != 0) {
                  DisplayNameSupport.field_c = this.field_J;
                  DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
                  PowerUpPickup.field_t = 2;
                }
              } else {
                DisplayNameSupport.field_c = this.field_J;
                DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
                PowerUpPickup.field_t = 2;
              }
              StartupPresentation.field_e = true;
              if (var3 != 0) {
                if (CheckboxWidget.field_J[this.levelNumber][1]) {
                  DisplayNameSupport.field_c = this.field_J;
                  DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
                  PowerUpPickup.field_t = 1;
                  this.field_Z = 50;
                } else {
                  this.field_Z = 50;
                }
                StartupPresentation.field_e = true;
              }
            }
          } else {
            if (CheckboxWidget.field_J[this.levelNumber][1]) {
              DisplayNameSupport.field_c = this.field_J;
              DisplayNameSelectionPanel.field_J = PowerUpPickup.field_t;
              PowerUpPickup.field_t = 1;
              if (var3 != 0) {
                this.field_Z = 50;
              }
            } else {
              this.field_Z = 50;
            }
            StartupPresentation.field_e = true;
          }
        }
        if ((ParticleTrail.field_f[83] ||
          ParticleTrail.field_f[84]) &&
          (this.field_S == 0 &&
          this.field_J >= this.field_b &&
          0 >= ValidationStatusIcon.field_J)) {
          if (PowerUpPickup.field_t == 3) {
            WeightedReferenceCache.field_d = true;
          }
          this.field_S = this.field_A;
          DialPainter.field_g = true;
        }
        boolean decompiledFrameRemainder2 = true;
        if (!ParticleTrail.field_f[82] &&
          !ParticleTrail.field_f[WhirlpoolHasher.field_a] ||
          !this.canContinueLevelScroll(param0 ^ 176)) {
          if (this.field_u > 50) {
            this.firePlayerWeapon(23, (byte) 113);
            this.field_E = 0;
            AppletAccess.field_d = true;
            this.field_u = 0;
            decompiledFrameRemainder2 = (var3 != 0);
          }
          if (decompiledFrameRemainder2) {
            this.field_u = 0;
            decompiledFrameRemainder2 = (var3 != 0);
          }
        }
        if (decompiledFrameRemainder2) {
          if (this.field_u == 0) {
            PacketBuffer.queueSoundSamplePlayback(-1630758008, this.field_M);
          }
          this.field_M.setSampleStepMagnitude(this.field_u + 196);
          this.field_M.setScaledVolume((int)((25.0 + (double)this.field_u / 2.0) * (double)SecondaryNodeDeque.field_e / 80.0));
          this.field_u = this.field_u + 1;
          if (this.field_u > 200) {
            this.field_u = 200;
            this.field_E = this.field_E + 1;
            var2 = (int)(Math.exp((double)(-this.field_E) / 100.0) * 125.0);
            this.field_M.setScaledVolume(SecondaryNodeDeque.field_e * var2 / 80);
          }
          if (this.field_u > 50) {
            EmailFormatValidator.field_w = true;
          }
        }
        if (0 == this.field_u) {
          IntrusiveNode.detachSoundEffectStream(this.field_M, 3408);
          this.field_M.setSamplePosition(-1);
        }
        boolean decompiledFrameRemainder1 = true;
        if (WhirlpoolHasher.field_j >= 2) {
          if (!this.field_W) {
            this.field_W = ParticleTrail.field_f[12];
            decompiledFrameRemainder1 = (var3 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (ParticleTrail.field_f[11]) {
              if (ParticleTrail.field_f[25]) {
                ModalDialogHost.setTargetFrameRate(0, 1);
              }
              if (ParticleTrail.field_f[16]) {
                ModalDialogHost.setTargetFrameRate(0, 2);
              }
              if (ParticleTrail.field_f[17]) {
                ModalDialogHost.setTargetFrameRate(param0 ^ 215, 4);
              }
              if (ParticleTrail.field_f[18]) {
                ModalDialogHost.setTargetFrameRate(0, 8);
              }
              if (ParticleTrail.field_f[19]) {
                ModalDialogHost.setTargetFrameRate(0, 16);
              }
              if (ParticleTrail.field_f[20]) {
                ModalDialogHost.setTargetFrameRate(param0 - 215, 32);
              }
              if (ParticleTrail.field_f[21]) {
                ModalDialogHost.setTargetFrameRate(param0 - 215, 50);
              }
              if (ParticleTrail.field_f[22]) {
                ModalDialogHost.setTargetFrameRate(0, 100);
              }
            }
            if (ParticleTrail.field_f[10]) {
              this.field_W = true;
              this.addDifficultyScaledScore((byte) -53, 1234567);
            }
            if (ParticleTrail.field_f[88]) {
              this.field_W = true;
              this.addDifficultyScaledScore((byte) -87, -this.field_H);
            }
            if (ParticleTrail.field_f[103]) {
              this.field_W = true;
              this.field_w = 0;
              this.losePlayerLife(-6111);
            }
            boolean decompiledFrameCompleted0 = true;
            if (ParticleTrail.field_f[85]) {
              this.field_W = true;
              var2Lifetime1 = 0;
              while (var2Lifetime1 < this.field_n.length) {
                if (var3 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (null != this.field_n[var2Lifetime1]) {
                  this.field_n[var2Lifetime1].detachActorAudio(7769);
                }
                this.field_n[var2Lifetime1] = null;
                var2Lifetime1++;
              }
            }
            if ((decompiledFrameCompleted0) &&
              (ParticleTrail.field_f[27])) {
              this.field_F = true;
              this.field_W = true;
            }
            boolean decompiledFrameRemainder0 = true;
            if (0 == (this.field_J & 15)) {
              if (ParticleTrail.field_f[90]) {
                this.field_W = true;
                this.spawnPowerUpPickup(119, (double)ActorParticleTrail.nextBoundedRandomInt(430, 4, this.field_l), 640.0, false, false);
              }
              if (ParticleTrail.field_f[89]) {
                this.field_W = true;
                this.spawnLevelActor(ActorParticleTrail.nextBoundedRandomInt(430, 4, this.field_l), false, ActorParticleTrail.nextBoundedRandomInt(77, 4, this.field_l), 640, 0, true);
              }
              if (ParticleTrail.field_f[80] &&
                ParticleTrail.field_f[86]) {
                this.field_W = true;
                if (ParticleTrail.field_f[16]) {
                  this.unlockAchievement(0, 255, (byte) -105);
                }
                if (ParticleTrail.field_f[17]) {
                  this.unlockAchievement(1, 254, (byte) -118);
                }
                if (ParticleTrail.field_f[18]) {
                  this.unlockAchievement(2, 253, (byte) -81);
                }
                if (ParticleTrail.field_f[19]) {
                  this.unlockAchievement(3, 252, (byte) -77);
                }
                if (ParticleTrail.field_f[20]) {
                  this.unlockAchievement(4, 251, (byte) -83);
                }
                if (ParticleTrail.field_f[21]) {
                  this.unlockAchievement(5, 250, (byte) -107);
                }
                if (ParticleTrail.field_f[22]) {
                  this.unlockAchievement(6, 249, (byte) -121);
                }
                if (ParticleTrail.field_f[23]) {
                  this.unlockAchievement(7, 248, (byte) -105);
                }
                if (ParticleTrail.field_f[24]) {
                  this.unlockAchievement(8, 247, (byte) -90);
                }
                if (ParticleTrail.field_f[25]) {
                  this.unlockAchievement(9, 246, (byte) -92);
                }
                if (ParticleTrail.field_f[32]) {
                  this.unlockAchievement(10, 245, (byte) -105);
                }
                if (ParticleTrail.field_f[33]) {
                  this.unlockAchievement(11, 244, (byte) -80);
                }
                if (ParticleTrail.field_f[34]) {
                  this.unlockAchievement(12, 243, (byte) -107);
                }
                decompiledFrameRemainder0 = !(!ParticleTrail.field_f[35]);
                if (decompiledFrameRemainder0) {
                  this.unlockAchievement(13, 242, (byte) -96);
                  decompiledFrameRemainder0 = (var3 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                if (ParticleTrail.field_f[80] &&
                  !ParticleTrail.field_f[86]) {
                  this.field_W = true;
                  if (ParticleTrail.field_f[16]) {
                    this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(640.0, 215.0, 1, false, false);
                  }
                  if (ParticleTrail.field_f[17]) {
                    this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(640.0, 215.0, 2, false, false);
                  }
                  if (ParticleTrail.field_f[18]) {
                    this.field_d[this.findFreePickupSlot(ProxyAuthenticationRequiredException.bitwiseXor(param0, 215))] = new PowerUpPickup(640.0, 215.0, 3, false, false);
                  }
                  if (ParticleTrail.field_f[19]) {
                    this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(640.0, 215.0, 4, false, false);
                  }
                  if (ParticleTrail.field_f[20]) {
                    this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(640.0, 215.0, 5, false, false);
                  }
                  if (ParticleTrail.field_f[21]) {
                    this.field_d[this.findFreePickupSlot(ProxyAuthenticationRequiredException.bitwiseXor(param0, 215))] = new PowerUpPickup(640.0, 215.0, 6, false, false);
                  }
                  decompiledFrameRemainder0 = !(!ParticleTrail.field_f[22]);
                  if (decompiledFrameRemainder0) {
                    this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(640.0, 215.0, 7, false, false);
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                }
                if ((decompiledFrameRemainder0) && (ParticleTrail.field_f[86] &&
                  !ParticleTrail.field_f[80])) {
                  this.field_W = true;
                  if (!ParticleTrail.field_f[102]) {
                    if (ParticleTrail.field_f[16]) {
                      this.spawnLevelActor(250, true, 0, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[17]) {
                      this.spawnLevelActor(215, true, 1, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[18]) {
                      this.spawnLevelActor(215, true, 2, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[19]) {
                      this.spawnLevelActor(215, true, 3, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[20]) {
                      this.spawnLevelActor(215, true, 4, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[21]) {
                      this.spawnLevelActor(215, true, 5, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[22]) {
                      this.spawnLevelActor(215, true, 6, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[23]) {
                      this.spawnLevelActor(215, true, 7, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[24]) {
                      this.spawnLevelActor(215, true, 8, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[25]) {
                      this.spawnLevelActor(215, true, 9, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[26]) {
                      this.spawnLevelActor(215, true, 10, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[27]) {
                      this.spawnLevelActor(215, true, 11, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[32]) {
                      this.spawnLevelActor(215, true, 12, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[33]) {
                      this.spawnLevelActor(215, true, 13, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[34]) {
                      this.spawnLevelActor(215, true, 14, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[35]) {
                      this.spawnLevelActor(215, true, 15, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[36]) {
                      this.spawnLevelActor(215, true, 16, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[37]) {
                      this.spawnLevelActor(215, true, 17, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[38]) {
                      this.spawnLevelActor(215, true, 18, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[39]) {
                      this.spawnLevelActor(215, true, 19, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[40]) {
                      this.spawnLevelActor(215, true, 20, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[41]) {
                      this.spawnLevelActor(215, true, 21, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[42]) {
                      this.spawnLevelActor(215, true, 22, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[43]) {
                      this.spawnLevelActor(215, true, 23, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[48]) {
                      this.spawnLevelActor(215, true, 24, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[49]) {
                      this.spawnLevelActor(215, true, 25, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[50]) {
                      this.spawnLevelActor(215, true, 26, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[51]) {
                      this.spawnLevelActor(215, true, 27, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[52]) {
                      this.spawnLevelActor(215, true, 28, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[53]) {
                      this.spawnLevelActor(215, true, 29, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[54]) {
                      this.spawnLevelActor(215, true, 30, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[55]) {
                      this.spawnLevelActor(215, true, 31, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[56]) {
                      this.spawnLevelActor(215, true, 32, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[57]) {
                      this.spawnLevelActor(215, true, 33, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[58]) {
                      this.spawnLevelActor(215, true, 34, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[59]) {
                      this.spawnLevelActor(215, true, 35, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[74]) {
                      this.spawnLevelActor(215, true, 36, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[64]) {
                      this.spawnLevelActor(215, true, 37, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[65]) {
                      this.spawnLevelActor(215, true, 38, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[66]) {
                      this.spawnLevelActor(215, true, 39, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[67]) {
                      this.spawnLevelActor(215, true, 40, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[68]) {
                      this.spawnLevelActor(215, true, 41, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[69]) {
                      this.spawnLevelActor(215, true, 42, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[70]) {
                      this.spawnLevelActor(250, true, 43, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[71]) {
                      this.spawnLevelActor(250, true, 44, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[72]) {
                      this.spawnLevelActor(250, true, 45, 640, 0, true);
                    }
                    decompiledFrameRemainder0 = !(!ParticleTrail.field_f[73]);
                    if (decompiledFrameRemainder0) {
                      this.spawnLevelActor(250, true, 46, 640, 0, true);
                      decompiledFrameRemainder0 = (var3 != 0);
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    if (ParticleTrail.field_f[16]) {
                      this.spawnLevelActor(250, true, 47, -90, 0, true);
                    }
                    if (ParticleTrail.field_f[17]) {
                      this.spawnLevelActor(215, true, 48, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[18]) {
                      this.spawnLevelActor(215, true, 49, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[19]) {
                      this.spawnLevelActor(215, true, 50, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[20]) {
                      this.spawnLevelActor(215, true, 51, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[21]) {
                      this.spawnLevelActor(215, true, 52, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[22]) {
                      this.spawnLevelActor(215, true, 53, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[23]) {
                      this.spawnLevelActor(215, true, 54, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[24]) {
                      this.spawnLevelActor(215, true, 55, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[25]) {
                      this.spawnLevelActor(215, true, 56, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[26]) {
                      this.spawnLevelActor(215, true, 57, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[27]) {
                      this.spawnLevelActor(215, true, 58, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[32]) {
                      this.spawnLevelActor(215, true, 59, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[33]) {
                      this.spawnLevelActor(215, true, 60, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[34]) {
                      this.spawnLevelActor(215, true, 61, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[35]) {
                      this.spawnLevelActor(215, true, 62, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[36]) {
                      this.spawnLevelActor(215, true, 63, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[37]) {
                      this.spawnLevelActor(215, true, 64, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[38]) {
                      this.spawnLevelActor(215, true, 65, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[39]) {
                      this.spawnLevelActor(215, true, 66, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[40]) {
                      this.spawnLevelActor(215, true, 67, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[41]) {
                      this.spawnLevelActor(215, true, 68, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[42]) {
                      this.spawnLevelActor(215, true, 69, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[43]) {
                      this.spawnLevelActor(215, true, 70, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[48]) {
                      this.spawnLevelActor(215, true, 71, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[49]) {
                      this.spawnLevelActor(215, true, 72, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[50]) {
                      this.spawnLevelActor(215, true, 73, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[51]) {
                      this.spawnLevelActor(215, true, 74, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[52]) {
                      this.spawnLevelActor(215, true, 75, 640, 0, true);
                    }
                    if (ParticleTrail.field_f[53]) {
                      this.spawnLevelActor(215, true, 76, 640, 0, true);
                    }
                  }
                }
              }
            }
            if (ParticleTrail.field_f[87]) {
              this.field_ab = true;
              this.field_W = true;
              this.advanceLevelCompletion(1);
            }
            if (ParticleTrail.field_f[2]) {
              this.field_ab = true;
              this.levelNumber = 0;
              this.field_W = true;
              this.advanceLevelCompletion(1);
            }
            if (ParticleTrail.field_f[3]) {
              this.field_W = true;
              this.levelNumber = 1;
              this.field_ab = true;
              this.advanceLevelCompletion(1);
            }
            if (ParticleTrail.field_f[4]) {
              this.field_ab = true;
              this.field_W = true;
              this.levelNumber = 2;
              this.advanceLevelCompletion(1);
            }
            if (ParticleTrail.field_f[5]) {
              this.levelNumber = 3;
              this.field_ab = true;
              this.field_W = true;
              this.advanceLevelCompletion(1);
            }
            if (ParticleTrail.field_f[6]) {
              this.field_ab = true;
              this.levelNumber = 4;
              this.field_W = true;
              this.advanceLevelCompletion(param0 ^ 214);
            }
            if (ParticleTrail.field_f[7]) {
              this.field_ab = true;
              this.field_W = true;
              this.levelNumber = 5;
              this.advanceLevelCompletion(1);
            }
            if (ParticleTrail.field_f[8]) {
              this.field_ab = true;
              this.levelNumber = 6;
              this.field_W = true;
              this.advanceLevelCompletion(param0 ^ 214);
            }
            if (ParticleTrail.field_f[9]) {
              this.field_W = true;
              this.levelNumber = 7;
              this.field_ab = true;
              this.advanceLevelCompletion(1);
            }
          }
        }

    }

    private final void queueBackgroundImpactEffect(int param0, int param1, int param2) {
        int var5 = 97 % ((50 - param1) / 52);
        int var4 = this.findFreeBackgroundEffectSlot(1280);
        this.field_hb[var4] = new LevelImpactEffect(13, param2, param0, -1);
    }

    private final void advanceTutorialHints(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != -1) {
          this.drawRainOverlay(-22);
        }
        if (this.levelNumber == 0 ||
          this.levelNumber == 3) {
          var2 = 1;
          var3 = 0;
          scanLoop1: while (true) {
            if (SingleChildWidgetContainer.field_C.length > var3) {
              var2 = var2 != 0 & SingleChildWidgetContainer.field_C[var3] ? 1 : 0;
              var3++;
              if (var4 == 0) {
                continue;
              }
            } else {
              if (StandardContentDialog.field_tb == 0 &&
                var2 != 0) {
                StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
              }
            }
            if (StandardContentDialog.field_tb == 1 &&
              DialPainter.field_g) {
              StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
            }
            if (2 == StandardContentDialog.field_tb &&
              StartupPresentation.field_e) {
              StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
            }
            if (StandardContentDialog.field_tb == 3 &&
              EmailFormatValidator.field_w) {
              StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
            }
            if (StandardContentDialog.field_tb == 4 &&
              AppletAccess.field_d) {
              StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
            }
            if (5 == StandardContentDialog.field_tb &&
              WeightedReferenceCache.field_d) {
              StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
            }
            if (5 == StandardContentDialog.field_tb &&
              this.levelNumber == 0) {
              StartupProgressState.field_f = StartupProgressState.field_f + 1;
              if (var4 == 0) {
                break scanLoop1;
              }
            }
            if (StandardContentDialog.field_tb != 6 ||
              this.levelNumber != 3) {
              StartupProgressState.field_f = 0;
              if (var4 == 0) {
                break scanLoop1;
              }
            }
            StartupProgressState.field_f = StartupProgressState.field_f + 1;
            break;

          }
        }

    }

    private final void advanceProjectilesAndQueuedBursts(boolean param0) {
        int stackIn_17_0 = 0;
        int stackIn_21_0 = 0;
        Object stackIn_57_0 = null;
        LevelProjectile stackIn_57_1 = null;
        int var2 = 0;
        LevelProjectile var3_ref_gf = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var2Lifetime1;
        int var4Lifetime1;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_S > 0 &&
          this.field_b <= this.field_J) {
          this.firePlayerWeapon(PowerUpPickup.field_t + 19, (byte) 34);
          if (this.field_S <= 0) {
            boolean decompiledSharedTail1 = (PowerUpPickup.field_t == 2);
            if (!decompiledSharedTail1) {
              var2 = EmailFormatValidator.field_v[PowerUpPickup.field_t];
              decompiledSharedTail1 = (var5 != 0);
            }
            if (decompiledSharedTail1) {
              var2 = (int)((double)EmailFormatValidator.field_v[PowerUpPickup.field_t] / Math.pow(1.25, (double)this.field_A));
            }
            this.field_b = this.field_J + var2;
            if (var5 != 0) {
              this.field_b = this.field_b + BranchingArcEffect.field_i[PowerUpPickup.field_t];
            }
          } else {
            this.field_b = this.field_b + BranchingArcEffect.field_i[PowerUpPickup.field_t];
          }
        }
        var2Lifetime1 = 0;
        scanLoop1: while (true) {
          if (var2Lifetime1 < 1400) {
            var3_ref_gf = this.field_m[var2Lifetime1];
            stackIn_57_0 = null;
            stackIn_57_1 = var3_ref_gf;
            if (var5 != 0) {
              while (true) {
                if (stackIn_57_0 != stackIn_57_1 &&
                  this.field_v[var2Lifetime1].tickProjectile((byte) -93)) {
                  this.field_v[var2Lifetime1] = null;
                }
                var2Lifetime1++;
                break scanLoop1;
              }
            }
            if (stackIn_57_0 != stackIn_57_1) {
              boolean decompiledSharedTail0 = (28 == var3_ref_gf.field_I);
              if (!decompiledSharedTail0) {
                stackIn_17_0 = (!var3_ref_gf.advanceProjectileMotion(16510, this.field_D, 640.0)) ? 0 : 1;
                var4 = stackIn_17_0;
                decompiledSharedTail0 = (var5 != 0);
              }
              if (decompiledSharedTail0) {
                stackIn_21_0 = (!var3_ref_gf.repositionAndAdvanceProjectile(var3_ref_gf.field_d, this.field_D + (double)MusicPatchEnvelope.field_q, this.field_N + (double)MusicPatchPcmStream.field_p, var3_ref_gf.field_F, param0)) ? 0 : 1;
                var4 = stackIn_21_0;
              }
              if (var3_ref_gf.field_I == 20 &&
                435.0 < var3_ref_gf.field_m) {
                var4 = 1;
                this.queueImpactEffect(GameMenuPage.field_h[var3_ref_gf.field_I], (int)var3_ref_gf.field_m, LevelProjectile.field_k[var3_ref_gf.field_I], (int)var3_ref_gf.field_i, 27396);
              }
              if (var4 != 0) {
                this.field_m[var2Lifetime1] = null;
              }
            }
            var2Lifetime1++;
            if (var5 == 0) {
              continue;
            }
          }
          if (!param0) {
            return;
          }
          var2Lifetime1 = 0;
          while (800 > var2Lifetime1) {
            if (null != this.field_v[var2Lifetime1] &&
              this.field_v[var2Lifetime1].tickProjectile((byte) -93)) {
              this.field_v[var2Lifetime1] = null;
            }
            var2Lifetime1++;
            if (var5 == 0) {
              continue;
            }
            break;
          }
          break;
        }
        var3 = 0;
        while (this.field_h.length > var3) {
          if (var5 == 0) {
            if (this.field_u >= 50) {
              if (100 > this.field_u) {
                var4Lifetime1 = 65536 * (this.field_u >> 3);
              } else if (150 > this.field_u) {
                var4Lifetime1 = (this.field_u >> 3) * 65792;
              } else {
                var4Lifetime1 = 65537 * (this.field_u >> 3);
              }
            } else {
              var4Lifetime1 = 65793 * (this.field_u >> 4);
            }
            this.field_h[var3].advanceAndEmitTrailParticle((int)(this.field_D + (double)ActorParticleTrail.nextBoundedRandomInt((int)(1.5 * (double)MusicPatchEnvelope.field_e), 4, this.field_l) - (double)(MusicPatchEnvelope.field_e / 3)), 15, var4Lifetime1, -5, 1, (int)(this.field_N + (double)ActorParticleTrail.nextBoundedRandomInt((int)((double)MusicPatchPcmStream.field_l * 1.5), 4, this.field_l) - (double)(MusicPatchPcmStream.field_l / 3)));
            var3++;
            continue;
          }
          break;
        }
        return;
    }

    private final int findFreePlayerProjectileSlot(byte param0) {
        int var2 = 0;
        int var3 = 0;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        do {
          if (this.field_m[var2] == null) {
            if (param0 != 119) {
              this.advanceTutorialHints((byte) -102);
            }
            break;
          }
          var2++;
        } while (var3 == 0);
        return var2;
    }

    private final void initializeBackgroundGlowPositions(byte param0) {
        Object var2;
        int var3;
        int var4;
        boolean stackIn_15_0 = false;
        int stackIn_20_0 = 0;
        boolean stackOut_14_0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = null;
        if (0 == this.levelNumber) {
          var2 = MouseWheelInput.field_f;
        }
        if (param0 <= 109) {
          return;
        }
        if (1 == this.levelNumber) {
          var2 = AppletSessionSupport.field_e;
        }
        if (2 == this.levelNumber) {
          var2 = HyperlinkPainter.field_h;
        }
        if (var2 == null) {
          return;
        }
        var3 = 0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (var3 >= 20))) {
          ClientResourceFactories.field_g[var3] = ActorParticleTrail.nextBoundedRandomInt(640, 4, this.field_l);
          stackOut_14_0 = ((IndexedSprite) (var2)).isOpaqueAt(0, 0, ClientResourceFactories.field_g[var3], 305);
          stackIn_20_0 = stackOut_14_0 ? 1 : 0;
          stackIn_15_0 = stackOut_14_0;
          if (var4 == 0) {
            if (!stackIn_15_0) {
              var3--;
            }
            var3++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          EmailAddressValidator.field_d.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangle(0, 0, EmailAddressValidator.field_d.field_y, EmailAddressValidator.field_d.field_w, 0);
          ArchiveRequest.field_C.setAsRasterTarget(124);
          stackIn_20_0 = this.levelNumber;
        }
        BalancedTextWrapper.field_b = stackIn_20_0;
        return;
    }

    private final void addPendingBonusPoints(byte param0, int param1) {
        if (0 < param1) {
          this.field_R = this.field_R + param1;
        }
        if (param0 != -61) {
          this.setPlayerShieldStrength(-77, -76);
        }
    }

    final void queueEnemyProjectile(int param0, LevelProjectile param1) {
        try {
          if (param0 != 24) {
            this.resolveActorTerrainAndPickupCollisions(69);
          }
          this.field_v[this.findFreeEnemyProjectileSlot((byte) -111)] = param1;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "j.RA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void advanceLevelCompletion(int param0) {
        int var2 = 0;
        int var3 = 0;
        GameProgressUpdate var4 = null;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 1) {
          return;
        }
        if (this.field_eb) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        this.field_Z = 0;
        this.field_fb = 0;
        if (ValidationStatusIcon.field_J >= 500) {
          this.resetLevelSession(94);
          var2 = 0;
          while (true) {
            if (SingleChildWidgetContainer.field_C.length > var2) {
              SingleChildWidgetContainer.field_C[var2] = true;
              var2++;
              if (var3 == 0) {
                continue;
              }
            } else {
              DialPainter.field_g = true;
              StartupPresentation.field_e = true;
              EmailFormatValidator.field_w = true;
              AppletAccess.field_d = true;
              MembershipOfferSupport.openActCompletionPage(34);
            }
            break;
          }
          decompiledFrameRemainder0 = (var3 != 0);
        }
        if (decompiledFrameRemainder0) {
          if (ValidationStatusIcon.field_J == 0) {
            LevelProjectile.field_D = Math.max(1 + LoginMethod.field_a.levelNumber, LevelProjectile.field_D);
            var4 = new GameProgressUpdate(0, -1 + LevelProjectile.field_D, 0, 0, 0, 0);
            if (GuestSessionSupport.isGuestSession(param0 - 1)) {
              AlphaWidgetContainer.field_M.addLast(var4, param0 + 254);
              if (var3 != 0) {
                RankingAndProgressState.queueAndSendProgressUpdate(5, var4, -11659);
              }
            } else {
              RankingAndProgressState.queueAndSendProgressUpdate(5, var4, -11659);
            }
          }
          if (!(ValidationStatusIcon.field_J > 128) ||
            this.field_R == 0) {
            ValidationStatusIcon.field_J = ValidationStatusIcon.field_J + 1;
          }
          this.checkLevelPerformanceAchievements(param0 + 122);
        }

    }

    private final void drawLevelEndOverlay(int param0) {
        int var2;
        int var3;
        String var4;
        String var5;
        int var6;
        int var2Lifetime1;
        boolean decompiledFrameRemainder0 = true;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if ((ValidationStatusIcon.field_J <= 0) &&
          (decompiledFrameRemainder0 = (this.field_eb))) {
          var2 = (-this.field_s + this.field_J) * 255 / 300;
          if (255 < var2) {
            var2 = 255;
          }
          SpriteAndRasterEffects.offsetRasterColorChannels(64 + var2 / 2, -(var2 / 2 + 64), -(var2 / 2 + 64));
          SpriteAndRasterEffects.adjustRasterContrast(var2 * 2 + 128);
          decompiledFrameRemainder0 = (var6 != 0);
        }
        if (decompiledFrameRemainder0) {
          if (150 < ValidationStatusIcon.field_J) {
            if (this.field_D > (double)MusicPatchEnvelope.field_e) {
              this.field_j = this.field_j - 0.5;
              if (var6 != 0) {
                this.field_j = 0.0;
              }
            } else {
              this.field_j = 0.0;
            }
          }
          if (ValidationStatusIcon.field_J >= 50) {
            SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 430, 22070844, 255);
            var2Lifetime1 = ValidationStatusIcon.field_J * 2;
            if (255 < var2Lifetime1) {
              var2Lifetime1 = 255;
            }
            var3 = (-150 + ValidationStatusIcon.field_J) * 2;
            if (var3 > 255) {
              var3 = 255;
            }
            ScriptFontResources.field_b.drawCentredAlpha(TextValidationStatus.field_d, 320, 200, 16777215, -1, var2Lifetime1);
            if (0 > var3) {
              var3 = 0;
            }
            var4 = QuickChatParameterType.field_g + this.field_H;
            ScriptFontResources.field_b.drawCentredAlpha(var4, 320, 250, 16777215, -1, var2Lifetime1);
            if (0 < this.field_R) {
              var5 = ArchiveIndex.field_o + this.field_T + ClientDisplaySupport.field_c + this.field_X + DefaultTextWidgetRenderer.field_h + this.field_R;
              ScriptFontResources.field_b.drawCentredAlpha(var5, 320, 255 + ScriptFontResources.field_b.field_x, 16777215, -1, var2Lifetime1);
              if (var2Lifetime1 > 200) {
                if (this.field_R <= 29) {
                  this.addDifficultyScaledScore((byte) -100, this.field_R);
                  this.field_R = 0;
                  if (var6 != 0) {
                    this.field_R = this.field_R - 29;
                    this.addDifficultyScaledScore((byte) -100, 29);
                  }
                } else {
                  this.field_R = this.field_R - 29;
                  this.addDifficultyScaledScore((byte) -100, 29);
                }
              }
            }
            ScriptFontResources.field_b.drawCentredAlpha(ProgressPacketAndFixedPointSupport.field_b, 320, 320, 16711680, -1, var3);
            if (var6 != 0) {
              SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 430, 22070844, ValidationStatusIcon.field_J * 5);
            }
          } else {
            SpriteAndRasterEffects.blendRasterRegionWithLuminanceTint(0, 0, 640, 430, 22070844, ValidationStatusIcon.field_J * 5);
          }
        }
        if (param0 != 7) {
          this.field_u = -51;
        }
    }

    private final void drawRainOverlay(int param0) {
        int var2 = 0;
        int var3 = 0;
        boolean decompiledFrameCompleted0 = true;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = this.levelNumber;
        if (var2 == 2) {
          var2 = 0;
          while (var2 < 64) {
            SoftwareRasterizer.drawVerticalLineAlpha(var2 * 10, ClientPacketSupport.field_c[var2], 20, 16777215, 64);
            var2++;
            if (var3 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
          }
        }
        if ((decompiledFrameCompleted0) &&
          (param0 > -56)) {
          field_e = 123;
        }

    }

    private final void spawnPowerUpPickup(int param0, double param1, double param2, boolean param3, boolean param4) {
        if (param0 <= 111) {
          this.resolveProjectileActorCollisions(true);
        }
        int var8 = this.levelNumber <= 5 ? 430 : 334;
        if ((double)var8 < param1) {
          param1 = (double)(-ConnectionTimingSupport.field_x.field_c + var8);
        }
        this.field_d[this.findFreePickupSlot(0)] = new PowerUpPickup(param2, param1, param3, param4);
    }

    private final void drawAchievementNotification(byte param0) {
        AchievementNotification var2;
        int var3;
        int var4;
        int var5;
        int var6;
        AchievementNotification var7;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var3 = -108 / ((param0 - 60) / 54);
        var7 = (AchievementNotification) (this.field_I.beginForward(-11151));
        var2 = var7;
        if (var2 != null) {
          var5 = this.field_bb;
          if (80 <= var5) {
            if (var5 < 230) {
              var4 = 8;
              if (var6 != 0) {
                var4 = -(var5 / 2) + 123;
                var4 = var5 / 2 - 32;
              }
            } else {
              var4 = -(var5 / 2) + 123;
              if (var6 != 0) {
                var4 = var5 / 2 - 32;
              }
            }
          } else {
            var4 = var5 / 2 - 32;
          }
          AchievementArtwork.field_b[var7.field_h].drawQuarterSizeAveraged(8, var4);
          AccountCredentialValue.field_g.drawString(ByteArrayPoolSupport.field_b[var7.field_h], 48, AccountCredentialValue.field_g.field_x + var4, 16777215, -1);
        }
    }

    private final void addDifficultyScaledScore(byte param0, int param1) {
        int var3 = 0;
        if (param0 >= -37) {
          return;
        }
        if (param1 > 0) {
          var3 = (int)(DialogTransitionPhase.getDifficultyScale((byte) 97) * (double)this.field_L * (double)param1);
          this.field_i = this.field_i + var3;
          this.field_g = this.field_g ^ var3;
          this.field_H = this.field_H + var3;
          this.field_f = this.field_f + var3;
          this.field_x = this.field_x ^ var3;
          this.field_f = this.field_f + var3;
        }
    }

    private final void resolveActorTerrainAndPickupCollisions(int param0) {
        int stackIn_5_0 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        LevelActor var6 = null;
        int var7_int = 0;
        PowerUpPickup var7 = null;
        int var8 = 0;
        int var9 = 0;
        LevelActor var10 = null;
        double var11 = 0.0;
        double var13 = 0.0;
        double var15 = 0.0;
        double var17 = 0.0;
        int var19 = 0;
        int var20 = 0;
        LevelActor var10Lifetime1;
        LevelActor var10Lifetime2;
        int var8Lifetime1;
        double var11Lifetime1;
        double var13Lifetime1;
        var19 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (3 == this.levelNumber) {
          return;
        }
        var4 = this.field_G.field_h.length;
        var5 = -this.field_J + var4;
        var7_int = 0;
        while (true) {
          stackIn_5_0 = 1600;
          if (stackIn_5_0 > var7_int) {
            var6 = this.field_n[var7_int];
            var10 = var6;
            var10Lifetime2 = var6;
            if (var19 == 0) {
              if (var6 != null &&
                !var6.field_s &&
                !GameplayPresentationSupport.field_c[var6.field_Q] &&
                var6.field_Q != 40) {
                var3 = var6.field_I + ((int)var6.field_o + this.field_J);
                var8 = (int)var6.field_o;
                while ((int)((double)var6.field_m + var6.field_o) > var8) {
                  stackIn_5_0 = var8 + this.field_J;
                  if (stackIn_5_0 < 0) {
                    break;
                  }
                  if (var8 < var5) {
                    var2 = -this.field_G.field_h[this.field_J + var8] + 430;
                  } else {
                    var2 = 330;
                    if (3 == this.levelNumber ||
                      this.levelNumber == 4 ||
                      5 == this.levelNumber) {
                      var2 = 0;
                    }
                  }
                  if (var4 > var3 &&
                    var6.field_N + (double)var6.field_O > (double)(430 - this.field_G.field_h[var3]) ||
                    var6.getCurrentActorSprite((byte) 55).isOpaqueAt((int)var6.field_o, (int)var6.field_N, var8, var2)) {
                    var6.field_j = -2.0;
                    var6.field_N = var6.field_N - 5.0;
                    var6.chooseActorMovementTarget(5);
                  }
                  var8++;
                }
              }
              var7_int++;
              continue;
            }
          } else {
            if (param0 != -6718) {
              this.spawnPowerUpPickup(121, -0.13010396482122083, -0.11679658977195154, true, true);
            }
          }
          var20 = 0;
          var8Lifetime1 = var20;
          while (var20 < 160) {
            var7 = this.field_d[var20];
            if (var19 == 0) {
              if (var7 != null &&
                var7.field_q) {
                var9 = 0;
                while (var9 < 1600) {
                  var10Lifetime1 = this.field_n[var9];
                  if (var10Lifetime1 != null &&
                    GameplayPresentationSupport.field_c[var10Lifetime1.field_Q] &&
                    !var10Lifetime1.field_s &&
                    SpritePixelCollision.overlapsOpaquePixels(var10Lifetime1.getCurrentActorSprite((byte) 55), (int)var10Lifetime1.field_o, (int)var10Lifetime1.field_N, var7.field_n, (int)var7.field_d, (int)var7.field_k)) {
                    var11 = 0.0;
                    var11Lifetime1 = -var7.field_b - 1.0 + -1.0;
                    var13 = 0.0;
                    var7.field_b = var11Lifetime1;
                    var13Lifetime1 = -var7.field_p;
                    var7.field_p = var13Lifetime1;
                    var15 = Math.sqrt(var7.field_b * var7.field_b + var7.field_p * var7.field_p);
                    if (var15 != 0.0) {
                      var7.field_b = var7.field_b / var15;
                      var7.field_p = var7.field_p / var15;
                      var17 = Math.pow(0.95, (double)var7.field_c);
                      var7.field_b = var7.field_b * var17;
                      var7.field_p = var7.field_p * var17;
                    } else {
                      var17 = Math.random() * 6.283185307179586;
                      var7.field_b = KeyboardAndHudState.sampleSine(65535, var17);
                      var7.field_p = DequeWidgetContainer.sampleCosine(var17, 32768);
                    }
                  }
                  var9++;
                }
              }
              var20++;
              continue;
            }
            break;
          }
          return;
        }
    }

    private final void firePlayerWeapon(int param0, byte param1) {
        double stackIn_99_0 = 0.0;
        double stackIn_100_1 = 0.0;
        int stackIn_111_0 = 0;
        double var3 = 0.0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        int var13_int = 0;
        double var13 = 0.0;
        double var15 = 0.0;
        double[] var17 = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        double var24 = 0.0;
        double var26 = 0.0;
        Object var28 = null;
        int var29 = 0;
        double var30 = 0.0;
        int var32 = 0;
        LevelProjectile var32_ref_gf = null;
        int var33 = 0;
        int var34 = 0;
        double var34_double = 0.0;
        double var36 = 0.0;
        int var38 = 0;
        LevelActor var39 = null;
        LevelActor var40 = null;
        LevelActor var41 = null;
        LevelActor var42 = null;
        var38 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param1 < 21) {
          this.queueImpactEffect(-113, -38, 62, 92, 4);
        }
        var3 = 0.0;
        var5 = 0.0;
        var7 = 0.0;
        var9 = 0.0;
        if (this.field_eb) {
          return;
        }
        boolean decompiledFrameRemainder6 = true;
        boolean decompiledFrameRemainder5 = true;
        boolean decompiledFrameRemainder4 = true;
        boolean decompiledFrameRemainder3 = true;
        boolean decompiledFrameRemainder2 = true;
        var5 = (double)MusicPatchEnvelope.field_q + this.field_D;
        BitPacketBuffer.field_m = BitPacketBuffer.field_m | 1 << this.levelNumber;
        var3 = this.field_N + (double)MusicPatchPcmStream.field_p;
        var13_int = param0;
        if (((19 != var13_int ||
          var38 != 0) && var13_int != 24 && (var13_int != 25 ||
          var38 != 0)) &&
          (decompiledFrameRemainder2 = (var13_int != 20 ||
          var38 != 0)) &&
          (decompiledFrameRemainder3 = (var13_int != 21 ||
          var38 != 0)) &&
          (decompiledFrameRemainder4 = (22 != var13_int ||
          var38 != 0)) &&
          (decompiledFrameRemainder6 = (var13_int == 23))) {
          decompiledFrameRemainder5 = (var38 != 0);
        }
        if ((decompiledFrameRemainder6) &&
          (decompiledFrameRemainder5) &&
          (decompiledFrameRemainder4) &&
          (decompiledFrameRemainder3) &&
          (decompiledFrameRemainder2)) {
          var7 = 23.0;
          if (param0 == 25) {
            var7 = 34.0;
          }
          var9 = 0.0;
          var5 = var5 + 1.0;
          var3 = -32.0 + (this.field_N + (double)MusicPatchPcmStream.field_l);
          decompiledFrameRemainder6 = (var38 != 0);
        }
        if ((decompiledFrameRemainder6) &&
          (decompiledFrameRemainder5) &&
          (decompiledFrameRemainder4) &&
          (decompiledFrameRemainder3)) {
          var7 = this.field_c;
          var9 = 0.0;
          decompiledFrameRemainder6 = (var38 != 0);
        }
        if ((decompiledFrameRemainder6) &&
          (decompiledFrameRemainder5) &&
          (decompiledFrameRemainder4)) {
          param0 = 28;
          decompiledFrameRemainder6 = (var38 != 0);
        }
        if ((decompiledFrameRemainder6) &&
          (decompiledFrameRemainder5)) {
          var9 = (double)(ActorParticleTrail.nextBoundedRandomInt(this.field_S * 4, 4, this.field_l) - this.field_S * 2);
          var7 = 10.0;
          decompiledFrameRemainder6 = (var38 != 0);
        }
        if (decompiledFrameRemainder6) {
          var7 = 10.0;
          var9 = 0.0;
        }
        regionExit1: {
          regionExit2: {
            boolean decompiledFrameCompleted0 = true;
            var32 = param0;
            if (var32 == 19 &&
              var38 == 0) {
              var32 = this.field_S;
              switch ((var38 == 0
                || var32 == 1
                || var32 == 3
                || var32 == 5
                || var32 == 6
                || var32 == 7
                || var32 == 8
                ) ? var32 : -1) {
                case 1:
                  var9 = var9 + 3.0 * (Math.random() - 0.5);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3, var5, var7, var9, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit1;
                  }
                case 2:
                  var11 = 2.0 * (-0.5 + Math.random()) + 0.5;
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3 - 10.0, var5 - 6.0, var7, var9 + var11, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3 - 10.0, 6.0 + var5, var7, var9 - var11, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                case 3:
                  var11 = (Math.random() - 0.5) * 1.0 + 1.0;
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3 - 10.0, var5 - 6.0, var7, var9 - var11, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3, var5, var7, var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, -10.0 + var3, 6.0 + var5, var7, var9 + var11, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                case 4:
                  var11 = 0.5 + (Math.random() - 0.5) * 1.0;
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, -10.0 + var3, -6.0 + var5, var7, var9 - var11, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3, var5, 2.0 + var7, var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, -10.0 + var3, var5 + 6.0, var7, var9 + var11, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                case 5:
                  var11 = 0.5 + 2.0 * (Math.random() - 0.5);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, -10.0 + var3, -6.0 + var5, 2.0 + var7, -var11 + var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3, var5, var7, var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3 - 10.0, var5 + 6.0, var7 + 2.0, var9 + var11, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                case 6:
                  var11 = 1.0 + 1.5 * (-0.5 + Math.random());
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3 - 10.0, -6.0 + var5, 2.0 + var7, -var11 + var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3, var5, 2.0 + var7, var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3 - 10.0, var5 + 6.0, 2.0 + var7, var9 + var11, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                case 7:
                  var11 = 2.0 * (-0.5 + Math.random()) + 0.5;
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, -10.0 + var3, var5 - 6.0, var7 + 2.0, -var11 + var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(25, var3, var5, 5.0 + var7, var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3 - 10.0, var5 + 6.0, 2.0 + var7, var9 + var11, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                case 8:
                  var11 = 0.5 + 2.5 * (-0.5 + Math.random());
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(25, var3 - 10.0, -3.0 + var5, 5.0 + var7, var9 - var11, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(24, var3, var5, var7 + 2.0, var9, 800.0, this.field_D);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(25, var3 - 10.0, var5 + 3.0, 5.0 + var7, var11 + var9, 800.0, this.field_D);
                  this.field_S = 0;
                  {
                    break regionExit2;
                  }
                default:
                  break;
              }
              var11 = 1.0 + (-0.5 + Math.random()) * 2.5;
              this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(25, -10.0 + var3, -3.0 + var5, 5.0 + var7, -var11 + var9, 800.0, this.field_D);
              this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(25, var3, var5, var7 + 5.0, var9, 800.0, this.field_D);
              this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(25, var3 - 10.0, var5 + 3.0, 5.0 + var7, var9 + var11, 800.0, this.field_D);
              if (this.field_S == 9) {
                this.field_S = 0;
              } else {
                this.field_S = this.field_S - 3;
              }
              break regionExit2;
            } else if (var32 != 21 ||
              var38 != 0) {
              if (28 == var32 &&
                var38 == 0) {
                var23 = -1;
                var26 = 150.0;
                var18 = (int)((double)MusicPatchPcmStream.field_p + this.field_N);
                var20 = 0;
                var29 = 0;
                var28 = null;
                var19 = (int)(this.field_D + (double)MusicPatchEnvelope.field_q);
                while (var29 == 0) {
                  stackIn_111_0 = 0;
                  var32 = stackIn_111_0;
                  while (1600 > var32) {
                    var39 = this.field_n[var32];
                    var40 = var39;
                    var42 = var40;
                    var40 = var39;
                    var42 = var40;
                    var41 = var39;
                    if (var41 != null &&
                      !var41.isSceneryActor(false) &&
                      !var41.field_s &&
                      !WeightedCacheEntry.field_v[var39.field_Q] && (0 == var20 ||
                      var41.isBossActor(63))) {
                      var24 = AlphaWidgetContainer.vectorMagnitude(true, -var41.field_o - (double)var41.field_I - (double)var20 + (double)var18, -var41.field_N - (double)var41.field_t + (double)var19);
                      stackIn_99_0 = var24;
                      if (var41.field_Q == 36) {
                        stackIn_100_1 = 30.0;
                      } else {
                        stackIn_100_1 = 0.0;
                      }
                      var24 = stackIn_99_0 - stackIn_100_1;
                      if (var24 < var26) {
                        var23 = var32;
                        var24 = var26;
                      }
                    }
                    var32++;
                  }
                  if (var23 != -1) {
                    var29 = 1;
                    continue;
                  }
                  if (var20 == 0) {
                    var20 = -100;
                    continue;
                  }
                  if (-100 != var20) {
                    var29 = 1;
                    continue;
                  }
                  var20 = 100;
                }
                stackIn_111_0 = 0;
                if (stackIn_111_0 == ~var23) {
                  this.field_a = true;
                } else {
                  var40 = this.field_n[var23];
                  var42 = var40;
                  var21 = var42.field_I + (int)var42.field_o;
                  var22 = var42.field_t + (int)var42.field_N;
                  if (var42.field_Q == 0 ||
                    var42.field_Q == 35) {
                    var22 = var22 - var42.field_t / 2;
                  }
                  var32_ref_gf = new LevelProjectile(param0, var3, var5, 0.0, 0.0, (double)var21, (double)var22);
                  var32_ref_gf.field_l = this.field_J;
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = var32_ref_gf;
                  if (var42.applyDamageAndCheckDestruction(var32_ref_gf.field_t, 10)) {
                    this.recordDefeatedActor(var42, 57);
                    this.addDifficultyScaledScore((byte) -63, WeightedCacheEntry.field_x[var40.field_Q]);
                    if (!var42.isSceneryActor(false) &&
                      RichTextWidget.field_I[var40.field_Q] != 0) {
                      this.field_o = this.field_o - 1;
                    }
                    if (0 == this.field_o ||
                      !(RichTextWidget.field_I[var40.field_Q] >= 0)) {
                      this.field_o = 5 + ActorParticleTrail.nextBoundedRandomInt(10, 4, this.field_l);
                      var34 = Math.abs(RichTextWidget.field_I[var40.field_Q]);
                      while (var34 > 0) {
                        this.spawnPowerUpPickup(121, var42.field_N + (double)ActorParticleTrail.nextBoundedRandomInt(var42.field_O / 2, 4, this.field_l), var42.field_o + (double)ActorParticleTrail.nextBoundedRandomInt(var42.field_m, 4, this.field_l), false, GameplayPresentationSupport.field_c[var40.field_Q]);
                        var34--;
                      }
                    }
                    this.spawnActorDestructionEffects(116, (LevelProjectile) null, var40);
                    if (!ClientFrameQueues.field_d[var40.field_Q]) {
                      this.field_n[var23].detachActorAudio(7769);
                      this.field_n[var23] = null;
                    }
                    if (var42.isBossActor(-120)) {
                      this.startBossDestructionSequence(var42, 0);
                    }
                  }
                }
                this.field_S = 0;
                return;
              }
              boolean decompiledFrameRemainder1 = true;
              boolean decompiledFrameRemainder0 = true;
              if (23 == var32 &&
                var38 == 0) {
                this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3, var5, var7, var9, 800.0, this.field_D, this.field_u);
                break regionExit2;
              } else {
                if (var32 != 22) {
                  decompiledFrameRemainder0 = (var32 != 20);
                  decompiledFrameRemainder1 = !(decompiledFrameRemainder0);
                }
              }
              if ((decompiledFrameRemainder1) &&
                (decompiledFrameRemainder0)) {
                this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(22, var3, var5, var7, var9, 800.0, this.field_D);
                this.field_S = this.field_S - 1;
                if (var38 == 0) {
                  break regionExit2;
                }
              }
              if (decompiledFrameRemainder1) {
                var30 = (double)this.field_S / 4.0;
                var32 = 0;
                while (this.field_S > var32) {
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3, var5, -var30 + (var7 + (double)var32), var9, 800.0, this.field_D);
                  this.field_S = this.field_S - 1;
                  var32++;
                  if (var38 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                }
                if ((decompiledFrameCompleted0) &&
                  (var38 == 0)) {
                  break regionExit2;
                }
              }
              if (decompiledFrameCompleted0) {
                this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var3, var5, var7, var9, 800.0, this.field_D);
                this.field_S = this.field_S - 1;
                break regionExit1;
              }
            }
            if (decompiledFrameCompleted0) {
              var5 = var5 + 13.0;
              var13 = 20.0;
              var3 = var3 + 14.0;
              var17 = new double[]{0.0, 0.7853981633974483, -0.7853981633974483, 2.6179938779914944, -2.6179938779914944};
              var32 = -2;
              while (var32 <= 2) {
                var15 = (double)var32 * 0.15 / 2.0 + 1.5707963267948966;
                var33 = 0;
                while (var33 < 5) {
                  var34_double = KeyboardAndHudState.sampleSine(65535, (double)this.field_J / 5.0) * var13 * KeyboardAndHudState.sampleSine(65535, var17[var33] + var15);
                  var36 = var13 * KeyboardAndHudState.sampleSine(65535, (double)this.field_J / 5.0) * DequeWidgetContainer.sampleCosine(var17[var33] + var15, 32768);
                  this.field_m[this.findFreePlayerProjectileSlot((byte) 119)] = new LevelProjectile(param0, var34_double + (-15.0 + var3), var36 + var5, KeyboardAndHudState.sampleSine(65535, var15 + var17[var33]) * var13, DequeWidgetContainer.sampleCosine(var15 + var17[var33], 32768) * var13, 800.0, this.field_D);
                  var33++;
                }
                var32++;
              }
              this.field_S = this.field_S - 1;
            }
          }
        }
    }

    private final void drawEnemyProjectiles(byte param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        while (var2 < 800) {
          if (var3 != 0) {
            return;
          }
          if (null != this.field_v[var2]) {
            this.field_v[var2].drawProjectileAndTrail((byte) 114);
          }
          var2++;
        }
        if (param0 != 97) {
          this.field_A = -89;
        }
        return;
    }

    private final void spawnActorDestructionEffects(int param0, LevelProjectile param1, LevelActor param2) {
        int var4_int = 0;
        int stackIn_2_1 = 0;
        int stackIn_2_2 = 0;
        int stackIn_3_3 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          stackIn_2_1 = (int)param2.field_o + param2.field_I;
          stackIn_2_2 = (int)param2.field_N + param2.field_t;
          if (param1 != null) {
            stackIn_3_3 = LevelProjectile.field_k[param1.field_I];
          } else {
            stackIn_3_3 = -1;
          }
          this.queueActorImpactEffect(stackIn_2_1, stackIn_2_2, stackIn_3_3, param2, -111);
          if (param2.field_Q == 42) {
            var4_int = param2.getProjectedImpactVerticalOffset((byte) -122);
            if (0 < var4_int) {
              this.queueImpactEffect(11, var4_int + ((int)param2.field_N + param2.field_t), -1, param2.field_I + (int)param2.field_o - 5, 27396);
            }
          }
          if (param0 <= 97) {
            this.unlockAchievement(60, -64, (byte) -16);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("j.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final LevelActor spawnLevelActor(int param0, boolean param1, int param2, int param3, int param4, boolean param5) {
        LevelActor dupTemp$1 = null;
        int var7;
        LevelActor var8;
        int var9;
        var9 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var8 = new LevelActor(param2, param4, this.field_J, param3, param0, param1);
        if (!param5) {
          this.field_d = (PowerUpPickup[]) null;
        }
        if (var8.isBossActor(49)) {
          ByteArrayPoolSupport.switchMusicTrack(-1, true, BitPacketBuffer.field_l);
          this.field_U = true;
        }
        if (!var8.isSceneryActor(false) &&
          !param1) {
          var7 = this.findFirstFreeActorSlot(116);
          if (var9 != 0) {
            var7 = this.findLastFreeActorSlot(2183);
          }
        } else {
          var7 = this.findLastFreeActorSlot(2183);
        }
        this.field_n[var7] = var8;
        if (!param1) {
          if (param2 == 8 ||
            param2 == 9 ||
            param2 == 10) {
            dupTemp$1 = this.field_n[var7];
            dupTemp$1.field_j = dupTemp$1.field_j / 3.0;
            if (var9 != 0) {
              this.field_n[var7].field_o = (double)param3;
            }
          }
        } else {
          this.field_n[var7].field_o = (double)param3;
        }
        this.field_n[var7].chooseActorMovementTarget(5);
        return var8;
    }

    private final void advanceBackgroundStreaksAndImpacts(int param0) {
        int stackIn_8_0 = 0;
        int stackIn_24_0 = 0;
        int var2 = 0;
        int var3_int = 0;
        LevelImpactEffect var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var2Lifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.levelNumber != 0 &&
          this.levelNumber != 1) {
          return;
        }
        var2 = 0;
        if (param0 != 1052688) {
          this.drawLevelFrame(53);
        }
        stackIn_8_0 = var2;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (stackIn_8_0 >= 2))) {
          stackIn_24_0 = 0;
          if (var4 == 0) {
            var3_int = stackIn_24_0;
            while (var3_int < 20) {
              EmailValidationError.field_h[var2][var3_int].advanceAndEmitTrailParticle((int)ResourceArchive.field_f[var2], 3, BitPacketBuffer.field_n[var2], -21, 1, (int)IterableNodeHashTable.field_f[var2]);
              IterableNodeHashTable.field_f[var2] = IterableNodeHashTable.field_f[var2] + 0.3;
              ResourceArchive.field_f[var2] = ResourceArchive.field_f[var2] + 0.6;
              stackIn_8_0 = compareDoublesNaNResultNegative(ResourceArchive.field_f[var2], 305.0);
              if (stackIn_8_0 > 0) {
                RadialSelectorWidget.field_M = 256;
                this.queueBackgroundImpactEffect((int)ResourceArchive.field_f[var2], -84, (int)IterableNodeHashTable.field_f[var2]);
                IterableNodeHashTable.field_f[var2] = (double)(ActorParticleTrail.nextBoundedRandomInt(640, 4, this.field_l) - 100);
                ResourceArchive.field_f[var2] = (double)(-ActorParticleTrail.nextBoundedRandomInt(1720, 4, this.field_l));
                if (ActorParticleTrail.nextBoundedRandomInt(5, 4, this.field_l) >= 4) {
                  BitPacketBuffer.field_n[var2] = 2102528;
                } else {
                  BitPacketBuffer.field_n[var2] = 1052688;
                }
              }
              if (640.0 < IterableNodeHashTable.field_f[var2]) {
                IterableNodeHashTable.field_f[var2] = 0.0;
              }
              var3_int++;
            }
            var2++;
            stackIn_8_0 = var2;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_24_0 = 0;
        }
        var5 = stackIn_24_0;
        var2Lifetime1 = var5;
        while (var5 < 3801) {
          var3 = this.field_hb[var5];
          if (var4 == 0) {
            if (var3 != null &&
              var3.advanceEffectAndCheckCompletion((byte) -107)) {
              this.field_hb[var5] = null;
            }
            var5++;
            continue;
          }
          break;
        }
        return;
    }

    private final void startBossDestructionSequence(LevelActor param0, int param1) {
        boolean stackIn_17_1 = false;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          GameplayPresentationSupport.field_e = param0.getCurrentActorSprite((byte) 55);
          AppletNavigationSupport.field_a = (int)param0.field_N;
          PendingReflectionCheck.field_m = (int)param0.field_o;
          var3_int = 0;
          do {
            if (!(ParticleTrail.field_j.length > var3_int)) {
              this.field_U = false;
              break;
            }
            ParticleTrail.field_j[var3_int] = new LevelImpactEffect(ActorParticleTrail.nextBoundedRandomInt(6, param1 + 4, this.field_l), PendingReflectionCheck.field_m + ActorParticleTrail.nextBoundedRandomInt(GameplayPresentationSupport.field_e.field_h, 4, this.field_l), AppletNavigationSupport.field_a + ActorParticleTrail.nextBoundedRandomInt(GameplayPresentationSupport.field_e.field_c, 4, this.field_l), -1);
            var3_int++;
          } while (var4 == 0);
          var3_int = param1;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (this.field_n.length <= var3_int))) {
            if (var4 == 0) {
              if (null != this.field_n[var3_int]) {
                this.field_U = this.field_U | this.field_n[var3_int].isBossActor(param1 ^ 80);
              }
              var3_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_17_1 = !(this.field_U);
            this.field_ab = stackIn_17_1;
          }
          if (this.field_ab) {
            this.advanceLevelCompletion(1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_23_0 = var3;
          stackIn_23_1 = new StringBuilder().append("j.A(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawLevelFrame(int param0) {
        if (0 != LoginMethod.field_e) {
          this.drawScrollingLevelBackground(param0 ^ 6212);
          if (DrPhlogistonSavesTheEarth.field_D) {
            SoftwareRasterizer.clearRaster();
          }
        } else {
          SoftwareRasterizer.clearRaster();
        }
        this.drawEnemyProjectiles((byte) 97);
        this.drawLevelActors(-1601);
        this.drawPowerUpPickups((byte) -125);
        this.drawPlayerProjectilesAndArc(-3);
        this.drawPlayerShipAndEffects(-5651);
        this.drawActiveImpactEffects(-64);
        this.drawRainOverlay(-122);
        if (BufferedSocket.field_a <= 0) {
          this.drawGetReadyOverlay(true);
        }
        this.drawLevelEndOverlay(7);
        this.drawAchievementNotification((byte) 123);
        this.drawInLevelTutorialHints(1);
        this.drawLevelHud(param0 ^ -4619);
        if (param0 != 6212) {
          this.updateBackgroundGlowTexture(-74);
        }
        if (this.field_W) {
          ScriptFontResources.field_b.drawCentredAlpha("Cheating!", 270, 465, 16777215, -1, (int)(KeyboardAndHudState.sampleSine(65535, (double)this.field_J / 50.0) * 128.0 + 128.0));
        }
    }

    private final boolean canContinueLevelScroll(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 <= 65) {
          this.field_S = -21;
        }
        stackIn_6_0 = (640 + this.field_J < this.field_G.field_h.length) && (!this.field_ab);
        return stackIn_6_0;
    }

    private final void updateRainAndLightning(int param0) {
        int var2;
        int var3;
        int var4;
        int stackIn_7_0 = 0;
        int stackIn_7_1 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = param0;
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (64 <= var2))) {
          ClientPacketSupport.field_c[var2] = ClientPacketSupport.field_c[var2] + 10;
          stackIn_7_0 = 430;
          stackIn_7_1 = ClientPacketSupport.field_c[var2];
          if (var4 == 0) {
            if (stackIn_7_0 < stackIn_7_1) {
              ClientPacketSupport.field_c[var2] = -20;
            }
            var2++;
            continue;
          }
          break;
        }
        if (decompiledNaturalLoopExit0) {
          stackIn_7_0 = -3;
          stackIn_7_1 = ~this.levelNumber;
        }
        boolean decompiledFrameRemainder0 = true;
        if (stackIn_7_0 == stackIn_7_1 &&
          ActorParticleTrail.nextBoundedRandomInt(100, 4, this.field_l) < 1) {
          RadialSelectorWidget.field_M = 255;
          DrPhlogistonSavesTheEarth.field_K = 255;
          var2 = 0;
          var3 = 0;
          scanLoop1: while (true) {
            PowerUpPickup.field_a = ActorParticleTrail.nextBoundedRandomInt(640, 4, this.field_l);
            var3++;
            StatefulWidgetStyle.field_y = ActorParticleTrail.nextBoundedRandomInt(75, param0 + 4, this.field_l);
            var2 = var2 != 0 | FullscreenFocusCanvas.field_e.isOpaqueAtScreenPosition(0, 0, PowerUpPickup.field_a, StatefulWidgetStyle.field_y) ? 1 : 0;
            do {
              if (var3 < 100 &&
                var2 == 0) {
                continue scanLoop1;
              }
            } while (var4 != 0);
            break;
          }
          decompiledFrameRemainder0 = false;
        }
        else {
          DrPhlogistonSavesTheEarth.field_K = DrPhlogistonSavesTheEarth.field_K - 10;
        }
        if (RadialSelectorWidget.field_M > 64) {
          RadialSelectorWidget.field_M = RadialSelectorWidget.field_M - 10;
        }
        return;
    }

    private final int findFreeBackgroundEffectSlot(int param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 1280) {
          return 14;
        }
        var2 = 0;
        while (this.field_hb[var2] != null) {
          var2++;
          if (var3 == 0) {
            continue;
          }
          break;
        }
        return var2;
    }

    private final int findFreePickupSlot(int param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = param0;
        while (this.field_d[var2] != null) {
          var2++;
          if (var3 == 0) {
            continue;
          }
          break;
        }
        return var2;
    }

    private final void resolveProjectileActorCollisions(boolean param0) {
        LevelActor stackIn_39_0 = null;
        boolean stackIn_40_1 = false;
        int stackIn_50_0 = 0;
        LevelProjectile stackIn_67_0 = null;
        LevelProjectile stackIn_124_0 = null;
        int var2 = 0;
        LevelProjectile var3 = null;
        LevelActor var4 = null;
        int var5 = 0;
        LevelActor var6 = null;
        int var6_int = 0;
        int var8 = 0;
        int var9 = 0;
        LevelProjectile var10 = null;
        LevelProjectile var11 = null;
        LevelProjectile var12 = null;
        LevelProjectile var13 = null;
        LevelActor var6Lifetime1;
        LevelActor var6Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        var9 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        scanLoop1: while (true) {
          if (1400 > var2) {
            var10 = this.field_m[var2];
            var12 = var10;
            var3 = var12;
            stackIn_50_0 = 0;
            if (var9 == 0) {
              var5 = stackIn_50_0;
              while (var5 < 1600) {
                stackIn_124_0 = this.field_m[var2];
                if (stackIn_124_0 != null) {
                  var4 = this.field_n[var5];
                  var6 = var4;
                  var6 = var4;
                  if (var4 != null &&
                    !var4.field_s && (SpritePixelCollision.overlapsOpaquePixels(var12.field_g, (int)var12.field_i, (int)var12.field_m, var4.getCurrentActorSprite((byte) 55), (int)var4.field_o, (int)var4.field_N) ||
                    var4.field_D != null &&
                    SpritePixelCollision.overlapsOpaquePixels(var12.field_g, (int)var12.field_i, (int)var12.field_m, var4.field_D, var4.field_d, var4.field_p))) {
                    if (23 == var12.field_I) {
                      var6_int = 50;
                      if (!(var6_int <= var12.field_t)) {
                        var6_int = var12.field_t;
                      }
                    } else {
                      var6_int = var12.field_t;
                    }
                    if (var4.applyDamageAndCheckDestruction(var6_int, 10)) {
                      this.recordDefeatedActor(var4, 64);
                      this.addDifficultyScaledScore((byte) -126, WeightedCacheEntry.field_x[var4.field_Q]);
                      if (!var4.isSceneryActor(false) &&
                        0 != RichTextWidget.field_I[var4.field_Q]) {
                        this.field_o = this.field_o - 1;
                      }
                      if (this.field_o == 0 ||
                        !(RichTextWidget.field_I[var4.field_Q] >= 0)) {
                        this.field_o = ActorParticleTrail.nextBoundedRandomInt(10, 4, this.field_l) + 5;
                        var8 = Math.abs(RichTextWidget.field_I[var4.field_Q]);
                        while (var8 > 0) {
                          this.spawnPowerUpPickup(123, var4.field_N + (double)ActorParticleTrail.nextBoundedRandomInt(var4.field_O / 2, 4, this.field_l), var4.field_o + (double)ActorParticleTrail.nextBoundedRandomInt(var4.field_m, 4, this.field_l), false, GameplayPresentationSupport.field_c[var4.field_Q]);
                          var8--;
                        }
                      }
                      this.spawnActorDestructionEffects(102, var10, var4);
                      if (!ClientFrameQueues.field_d[var4.field_Q]) {
                        this.field_n[var5].detachActorAudio(7769);
                        this.field_n[var5] = null;
                      }
                      if (var4.isBossActor(-65)) {
                        this.startBossDestructionSequence(var4, 0);
                      }
                      stackIn_39_0 = var4;
                      stackIn_40_1 = !(param0);
                      if (((LevelActor) (Object) stackIn_39_0).isSceneryActor(stackIn_40_1)) {
                        SecondaryNodeDeque.field_c = SecondaryNodeDeque.field_c | 1 << this.levelNumber;
                      }
                    }
                    if (var12.field_I == 23) {
                      var12.field_t = var12.field_t - var6_int;
                      if (var12.field_t <= 0) {
                        this.field_m[var2] = null;
                      }
                      this.queueImpactEffect(GameMenuPage.field_h[var10.field_I], var12.field_u + (int)var12.field_m, LevelProjectile.field_k[var10.field_I], var12.field_q + (int)var12.field_i, 27396);
                    } else {
                      this.queueImpactEffect(GameMenuPage.field_h[var10.field_I], (int)var12.field_m + var12.field_u, LevelProjectile.field_k[var10.field_I], var12.field_q + (int)var12.field_i, 27396);
                      this.field_m[var2] = null;
                    }
                  }
                  var5++;
                  continue;
                }
                break;
              }
              var2++;
              continue;
            }
          } else {
            stackIn_50_0 = ~this.field_fb;
          }
          if (stackIn_50_0 > -1) {
            var2 = 0;
            while (var2 < 800) {
              var11 = this.field_v[var2];
              var3 = var11;
              var3 = var11;
              var13 = var11;
              var3 = var13;
              stackIn_124_0 = var13;
              if (var9 != 0) {
                break scanLoop1;
              }
              if (stackIn_124_0 != null &&
                SpritePixelCollision.overlapsOpaquePixels(var13.field_g, (int)var13.field_i, (int)var13.field_m, GameLoginPacketSupport.field_c, (int)this.field_N, (int)this.field_D)) {
                this.setPlayerShieldStrength(this.field_gb - var13.field_t, 0);
                this.queueImpactEffect(GameMenuPage.field_h[var11.field_I], (int)var13.field_m, LevelProjectile.field_k[var11.field_I], (int)var13.field_i, 27396);
                if (!ResourceLoadingStep.field_f[var11.field_I]) {
                  this.field_v[var2] = null;
                }
              }
              var2++;
            }
          }
          if (!param0) {
            this.field_v = (LevelProjectile[]) null;
          }
          var2 = 0;
          while (true) {
            if (800 <= var2) {
              return;
            }
            var3 = this.field_v[var2];
            if (var9 != 0) {
              return;
            }
            stackIn_67_0 = var3;
            if (stackIn_67_0 != null) {
              var5Lifetime2 = 0;
              while (var5Lifetime2 < 1600) {
                var6Lifetime2 = this.field_n[var5Lifetime2];
                boolean decompiledFrameRemainder1 = true;
                if (var6Lifetime2 != null) {
                  if (!WeightedCacheEntry.field_v[var6Lifetime2.field_Q]) {
                    if ((!(!var6Lifetime2.isSceneryActor(false))) &&
                      (!(var6Lifetime2.field_s)) &&
                      (!(!SpritePixelCollision.overlapsOpaquePixels(var3.field_g, (int)var3.field_i, (int)var3.field_m, var6Lifetime2.getCurrentActorSprite((byte) 55), (int)var6Lifetime2.field_o, (int)var6Lifetime2.field_N)))) {
                      this.queueImpactEffect(GameMenuPage.field_h[var3.field_I], (int)var3.field_m, LevelProjectile.field_k[var3.field_I], (int)var3.field_i, 27396);
                      if (var6Lifetime2.applyDamageAndCheckDestruction(var3.field_t, 10)) {
                        this.spawnActorDestructionEffects(120, var3, var6Lifetime2);
                        if (!GameplayPresentationSupport.field_c[var6Lifetime2.field_Q]) {
                          this.field_n[var5Lifetime2].detachActorAudio(7769);
                          this.field_n[var5Lifetime2] = null;
                        }
                      }
                      if (!ResourceLoadingStep.field_f[var3.field_I]) {
                        this.field_v[var2] = null;
                      }
                    }
                    decompiledFrameRemainder1 = false;
                  }
                  else {
                    if (SpritePixelCollision.overlapsOpaquePixels(var3.field_g, (int)var3.field_i, (int)var3.field_m, var6Lifetime2.getCurrentActorSprite((byte) 55), (int)var6Lifetime2.field_o, (int)var6Lifetime2.field_N)) {
                      this.queueImpactEffect(GameMenuPage.field_h[var3.field_I], (int)var3.field_m, LevelProjectile.field_k[var3.field_I], (int)var3.field_i, 27396);
                      this.field_v[var2] = null;
                    }
                  }
                }
                var5Lifetime2++;
              }
            }
            var2++;
          }

        }
        while (true) {
          boolean decompiledFrameCompleted0 = true;
          if (stackIn_124_0 != null) {
            var5Lifetime1 = 0;
            while (var5Lifetime1 < 1600) {
              var6Lifetime1 = this.field_n[var5Lifetime1];
              if (var9 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              boolean decompiledFrameRemainder0 = true;
              if (var6Lifetime1 != null) {
                if (!WeightedCacheEntry.field_v[var6Lifetime1.field_Q]) {
                  if ((!(!var6Lifetime1.isSceneryActor(false))) &&
                    (!(var6Lifetime1.field_s)) &&
                    (!(!SpritePixelCollision.overlapsOpaquePixels(var3.field_g, (int)var3.field_i, (int)var3.field_m, var6Lifetime1.getCurrentActorSprite((byte) 55), (int)var6Lifetime1.field_o, (int)var6Lifetime1.field_N)))) {
                    this.queueImpactEffect(GameMenuPage.field_h[var3.field_I], (int)var3.field_m, LevelProjectile.field_k[var3.field_I], (int)var3.field_i, 27396);
                    if (var6Lifetime1.applyDamageAndCheckDestruction(var3.field_t, 10)) {
                      this.spawnActorDestructionEffects(120, var3, var6Lifetime1);
                      if (!GameplayPresentationSupport.field_c[var6Lifetime1.field_Q]) {
                        this.field_n[var5Lifetime1].detachActorAudio(7769);
                        this.field_n[var5Lifetime1] = null;
                      }
                    }
                    if (!ResourceLoadingStep.field_f[var3.field_I]) {
                      this.field_v[var2] = null;
                    }
                  }
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (SpritePixelCollision.overlapsOpaquePixels(var3.field_g, (int)var3.field_i, (int)var3.field_m, var6Lifetime1.getCurrentActorSprite((byte) 55), (int)var6Lifetime1.field_o, (int)var6Lifetime1.field_N)) {
                    this.queueImpactEffect(GameMenuPage.field_h[var3.field_I], (int)var3.field_m, LevelProjectile.field_k[var3.field_I], (int)var3.field_i, 27396);
                    this.field_v[var2] = null;
                  }
                }
              }
              var5Lifetime1++;
            }
          }
          if (decompiledFrameCompleted0) {
            var2++;
          }
          if (var9 != 0) {
            break;
          }
          if (800 <= var2) {
            return;
          }
          var3 = this.field_v[var2];
          stackIn_124_0 = var3;
        }
        return;
    }

    private final void drawAdditiveBackgroundGlows(byte param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int stackIn_5_0 = 0;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (LoginMethod.field_e != 2) {
          return;
        }
        stackIn_5_0 = (2 == this.levelNumber) ? 381 : 305;
        var3 = stackIn_5_0;
        var4 = 0;
        while (var4 < 20) {
          EmailAddressValidator.field_d.drawAdditive(ClientResourceFactories.field_g[var4], var3 - EmailAddressValidator.field_d.field_w, 256);
          var4++;
          if (var5 != 0) {
            return;
          }
        }
        if (param0 != 0) {
          this.setPlayerShieldStrength(-86, -83);
        }
        return;
    }

    private final void advanceImpactEffects(int param0) {
        int var2 = 0;
        int var4 = 0;
        LevelImpactEffect stackIn_15_0 = null;
        LevelImpactEffect stackIn_37_0 = null;
        int var2Lifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = param0;
        while (var2 < 3801) {
          stackIn_37_0 = this.field_B[var2];
          if (var4 != 0) {
            while (true) {
              if (stackIn_37_0 != null &&
                null != IndexedSpriteState.field_e &&
                ParticleTrail.field_j[var2].advanceEffectAndCheckCompletion((byte) -125)) {
                if (IndexedSpriteState.field_e.field_j) {
                  ParticleTrail.field_j[var2] = null;
                }
                ParticleTrail.field_j[var2] = new LevelImpactEffect(ActorParticleTrail.nextBoundedRandomInt(6, ProxyAuthenticationRequiredException.bitwiseXor(param0, 4), this.field_l), PendingReflectionCheck.field_m + ActorParticleTrail.nextBoundedRandomInt(GameplayPresentationSupport.field_e.field_h, 4, this.field_l), AppletNavigationSupport.field_a + ActorParticleTrail.nextBoundedRandomInt(GameplayPresentationSupport.field_e.field_c, ProxyAuthenticationRequiredException.bitwiseXor(param0, 4), this.field_l), -1);
              }
              var2++;
              return;
            }
          }
          if (stackIn_37_0 != null &&
            this.field_B[var2].advanceEffectAndCheckCompletion((byte) -106)) {
            this.field_B[var2] = null;
          }
          var2++;
          if (var4 == 0) {
            continue;
          }
          break;
        }
        if (null == GameplayPresentationSupport.field_e) {
          return;
        }
        var2Lifetime1 = 0;
        while (true) {
          if (ParticleTrail.field_j.length <= var2Lifetime1) {
            return;
          }
          if (var4 != 0) {
            return;
          }
          stackIn_15_0 = ParticleTrail.field_j[var2Lifetime1];
          if (stackIn_15_0 != null &&
            null != IndexedSpriteState.field_e &&
            ParticleTrail.field_j[var2Lifetime1].advanceEffectAndCheckCompletion((byte) -125)) {
            if (IndexedSpriteState.field_e.field_j) {
              ParticleTrail.field_j[var2Lifetime1] = null;
            } else {
              ParticleTrail.field_j[var2Lifetime1] = new LevelImpactEffect(ActorParticleTrail.nextBoundedRandomInt(6, ProxyAuthenticationRequiredException.bitwiseXor(param0, 4), this.field_l), PendingReflectionCheck.field_m + ActorParticleTrail.nextBoundedRandomInt(GameplayPresentationSupport.field_e.field_h, 4, this.field_l), AppletNavigationSupport.field_a + ActorParticleTrail.nextBoundedRandomInt(GameplayPresentationSupport.field_e.field_c, ProxyAuthenticationRequiredException.bitwiseXor(param0, 4), this.field_l), -1);
            }
          }
          var2Lifetime1++;
        }
    }

    private final int findFreeEnemyProjectileSlot(byte param0) {
        int var2;
        int var3;
        int var4;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        var3 = 17 % ((param0 - 0) / 36);
        while (null != this.field_v[var2]) {
          var2++;
          if (var4 == 0) {
            continue;
          }
          break;
        }
        return var2;
    }

    private final void drawLevelActors(int param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != -1601) {
          this.updateRainAndLightning(-47);
        }
        var2 = 0;
        while (var2 < 1600) {
          if (var3 == 0) {
            if (this.field_n[var2] != null) {
              this.field_n[var2].drawActorAndEffects(30325);
            }
            var2++;
            continue;
          }
          break;
        }
    }

    private final void drawPowerUpPickups(byte param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 > -111) {
          this.field_X = -33;
        }
        var2 = 0;
        while (160 > var2) {
          if (var3 == 0) {
            if (this.field_d[var2] != null) {
              this.field_d[var2].drawPowerUpPickup((byte) -114);
            }
            var2++;
            continue;
          }
          break;
        }
    }

    private final void queueImpactEffect(int param0, int param1, int param2, int param3, int param4) {
        int var6 = this.findOrResetImpactEffectSlot((byte) 113);
        LevelImpactEffect var7 = new LevelImpactEffect(param0, param3, param1, param2);
        if (param4 != 27396) {
          return;
        }
        this.field_B[var6] = var7;
    }

    private final int findOrResetImpactEffectSlot(byte param0) {
        int var2 = 0;
        int var4 = 0;
        Throwable decompiledCaughtException = null;
        ArrayIndexOutOfBoundsException var3 = null;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 < 24) {
          return 68;
        }
        var2 = 0;
        try {
          while (this.field_B[var2] != null) {
            var2++;
            if (var4 == 0) {
              continue;
            }
            break;
          }
        } catch (java.lang.ArrayIndexOutOfBoundsException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (ArrayIndexOutOfBoundsException) (Object) decompiledCaughtException;
          var2 = 0;
          this.field_B = new LevelImpactEffect[this.field_B.length];
        }
        return var2;
    }

    private final void updateActorsAndRemoveExpired(int param0) {
        int var2;
        LevelActor var3;
        int var4;
        int var5;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = param0;
        while (var2 < 1600) {
          var3 = this.field_n[var2];
          if (var5 == 0) {
            if (var3 != null &&
              var3.updateActorAndCheckRemoval((byte) 119)) {
              this.field_n[var2].detachActorAudio(7769);
              this.field_n[var2] = null;
              if (!var3.isSceneryActor(false) &&
                var3.field_Q != 8 &&
                var3.field_Q != 9 &&
                var3.field_Q != 10) {
                GameplayPresentationSupport.field_b = GameplayPresentationSupport.field_b | 1 << this.levelNumber;
              }
              var4 = var3.field_Q;
              if (WeightedCacheEntry.field_x[var4] < 0) {
                if (0 < var3.field_H) {
                  this.addPendingBonusPoints((byte) -61, -WeightedCacheEntry.field_x[var4]);
                  this.field_T = this.field_T + 1;
                }
                this.field_X = this.field_X + 1;
              }
            }
            var2++;
            continue;
          }
          break;
        }
    }

    private final int findLastFreeActorSlot(int param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 != 2183) {
          this.field_S = -10;
        }
        var2 = -1 + this.field_n.length;
        while (null != this.field_n[var2]) {
          var2--;
          if (var3 == 0) {
            continue;
          }
          break;
        }
        return var2;
    }

    private final void spawnScheduledLevelActors(int param0) {
        int var2;
        int var3;
        int var4_int;
        LevelActor var4;
        int var5;
        Object var6;
        int var7;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = this.field_G.field_c.length;
        var3 = -50;
        var4_int = this.levelNumber;
        if (6 == var4_int &&
          var7 == 0 ||
          (7 == var4_int ||
          var4_int == 8)) {
          var3 = -25;
        }
        if (param0 < 112) {
          this.field_C = 62;
        }
        var5 = 0;
        while (var5 < var2) {
          var4 = this.field_G.field_c[var5];
          if (var7 == 0) {
            if (var4 != null) {
              var6 = null;
              if (~(640 + this.field_J) != ~var4.field_k) {
                if (this.field_J == 0 &&
                  var4.field_k < (640 + this.field_J)) {
                  var6 = this.spawnLevelActor(-var4.field_W + (430 + var3), true, var4.field_Q, var4.field_k, var4.field_J, true);
                }
              } else {
                var6 = this.spawnLevelActor(var3 + (430 - var4.field_W), false, var4.field_Q, this.field_J, var4.field_J, true);
              }
              if (var6 != null &&
                ((LevelActor) (var6)).field_Q == 38) {
                ((LevelActor) (var6)).field_H = ((LevelActor) (var6)).field_H * (1 + this.levelNumber);
              }
            }
            var5++;
            continue;
          }
          break;
        }
    }

    final boolean requiresLoginForRunResults(int param0) {
        boolean stackIn_9_0 = false;
        if (param0 != 31578) {
          this.drawCloudSilhouetteAndLightning((byte) 45, -85);
        }
        boolean decompiledFrameRemainder0 = true;
        if (GuestSessionSupport.isGuestSession(param0 ^ 31578) && (0 != StartupMeshMaterial.field_h ||
          LoginMethod.field_a.field_H != 0 ||
          LoginMethod.field_a.levelNumber != 0)) {
          stackIn_9_0 = true;
          decompiledFrameRemainder0 = false;
        }
        else {
          stackIn_9_0 = false;
        }
        return stackIn_9_0;
    }

    private final void drawInLevelTutorialHints(int param0) {
        int var2;
        int stackIn_5_0 = 0;
        if (ValidationIndicatorPainter.field_b != 0) {
          return;
        }
        this.advanceTutorialHints((byte) -1);
        if (StartupProgressState.field_f >= 96) {
          stackIn_5_0 = 96;
        } else {
          stackIn_5_0 = StartupProgressState.field_f;
        }
        var2 = stackIn_5_0;
        if (param0 != 1) {
          field_ib = -60;
        }
        if (this.levelNumber != 0) {
          if ((3 == this.levelNumber) &&
            (!(ValidationStatusIcon.field_J > 0)) &&
            (!(WeightedReferenceCache.field_i.length <= StandardContentDialog.field_tb))) {
            ScriptFontResources.field_b.drawParagraph(WeightedReferenceCache.field_i[StandardContentDialog.field_tb], 0, 334, 544, 96, 16777215, 0, 2, 1, ScriptFontResources.field_b.field_x);
            ClientResourceFactories.field_a[1].draw(-ClientResourceFactories.field_a[1].field_h + var2 + 640, 430 - ClientResourceFactories.field_a[1].field_c);
            if ((DrPhlogistonSavesTheEarth.field_D) &&
              ((-1 + WeightedReferenceCache.field_i.length) > StandardContentDialog.field_tb)) {
              ScriptFontResources.field_b.drawParagraph(WeightedReferenceCache.field_i[StandardContentDialog.field_tb], 0, 334, 544, 96, 16777215, 0, 2, 1, ScriptFontResources.field_b.field_x);
              ClientResourceFactories.field_a[0].draw(var2 + 640 - ClientResourceFactories.field_a[0].field_h, -ClientResourceFactories.field_a[0].field_c + 430);
            }
          }
        } else {
          if ((-1 + WeightedReferenceCache.field_i.length) > StandardContentDialog.field_tb) {
            ScriptFontResources.field_b.drawParagraph(WeightedReferenceCache.field_i[StandardContentDialog.field_tb], 0, 334, 544, 96, 16777215, 0, 2, 1, ScriptFontResources.field_b.field_x);
            ClientResourceFactories.field_a[0].draw(var2 + 640 - ClientResourceFactories.field_a[0].field_h, -ClientResourceFactories.field_a[0].field_c + 430);
          }
        }
    }

    private final void unlockAchievement(int param0, int param1, byte param2) {
        if (param2 > -75) {
          return;
        }
        int var4 = 1 << param0;
        if ((var4 & ActorParticleTrail.field_j) != 0) {
          return;
        }
        ActorParticleTrail.field_j = ActorParticleTrail.field_j | var4;
        StartupMeshMaterial.field_h = StartupMeshMaterial.field_h | var4;
        this.field_I.addLast(new AchievementNotification(param0), 255);
        if (!this.field_W) {
          MatchingFieldValidator.field_x.addLast(new AchievementSubmission(param0, param1, this.field_Q, this.field_P, this.field_p, this.field_C), 255);
        }
    }

    private final void drawBackgroundStreaksAndImpacts(byte param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int stackIn_12_0 = 0;
        int var2Lifetime1;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = 0;
        if (param0 >= 0) {
          this.queueImpactEffect(36, -16, 69, 83, -103);
        }
        scanLoop1: while (true) {
          if (2 > var2) {
            stackIn_12_0 = 0;
            if (var4 != 0) {
              break scanLoop1;
            }
            var3 = stackIn_12_0;
            while (var3 < 20) {
              EmailValidationError.field_h[var2][var3].drawParticleTrail(-1);
              var3++;
            }
            var2++;
            continue scanLoop1;
          }
          stackIn_12_0 = 0;
          break;
        }
        var5 = stackIn_12_0;
        var2Lifetime1 = var5;
        while (var5 < 3801) {
          if (var4 == 0) {
            if (this.field_hb[var5] != null) {
              this.field_hb[var5].drawImpactEffect(true);
            }
            var5++;
            continue;
          }
          break;
        }
        return;
    }

    LevelSession(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int stackIn_16_0 = 0;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        this.field_U = false;
        this.field_F = false;
        this.field_ab = false;
        this.field_W = false;
        this.field_I = new IntrusiveDeque();
        this.field_o = 10;
        this.field_c = 0.0;
        this.field_A = 1;
        this.field_d = new PowerUpPickup[160];
        this.field_gb = 255;
        this.field_t = new int[4];
        this.field_P = 268435455;
        this.field_u = 0;
        this.field_m = new LevelProjectile[1400];
        this.field_w = 3;
        this.field_L = 1;
        this.field_n = new LevelActor[1600];
        this.field_bb = 0;
        this.field_hb = new LevelImpactEffect[3801];
        this.field_E = 0;
        this.field_Z = 0;
        this.field_O = true;
        this.field_s = 2147483647;
        this.field_T = 0;
        this.field_S = 0;
        this.field_a = false;
        this.field_D = 190.0;
        this.field_B = new LevelImpactEffect[3801];
        this.field_R = 0;
        this.field_X = 0;
        this.field_b = 0;
        this.field_h = new ParticleTrail[3];
        this.field_j = 0.0;
        this.field_v = new LevelProjectile[800];
        this.field_H = 0;
        this.field_cb = new int[77];
        this.field_N = (double)(-MusicPatchPcmStream.field_l);
        this.field_Q = 0;
        this.field_k = null;
        this.field_p = this.field_Q ^ this.field_P;
        this.field_C = 268435456 - this.field_p;
        this.field_eb = false;
        this.field_fb = -1;
        this.field_J = 0;
        PowerUpPickup.field_t = 0;
        ProxyAuthenticationRequiredException.field_c = true;
        StartupMeshMaterial.field_h = 0;
        this.field_l = new Random(9416L);
        var2 = 0;
        do {
          if (64 <= var2) {
            var2 = 0;
            break;
          }
          ClientPacketSupport.field_c[var2] = ActorParticleTrail.nextBoundedRandomInt(430, 4, this.field_l);
          var2++;
        } while (var4 == 0);
        scanLoop1: while (true) {
          if (var2 < 2) {
            IterableNodeHashTable.field_f[var2] = (double)(ActorParticleTrail.nextBoundedRandomInt(640, 4, this.field_l) - 100);
            ResourceArchive.field_f[var2] = (double)(-ActorParticleTrail.nextBoundedRandomInt(1720, 4, this.field_l));
            stackIn_16_0 = 0;
            if (var4 != 0) {
              break scanLoop1;
            }
            var3 = stackIn_16_0;
            while (true) {
              if (20 > var3) {
                EmailValidationError.field_h[var2][var3] = new ParticleTrail();
                var3++;
                continue;
              }
              if (ActorParticleTrail.nextBoundedRandomInt(5, 4, this.field_l) >= 4) {
                BitPacketBuffer.field_n[var2] = 2102528;
              } else {
                BitPacketBuffer.field_n[var2] = 1052688;
              }
              break;
            }
            var2++;
            continue scanLoop1;
          }
          stackIn_16_0 = 0;
          break;
        }
        var2 = stackIn_16_0;
        do {
          if (var2 >= 75) {
            this.field_x = -1901789184;
            ValidationStatusIcon.field_J = 0;
            this.field_g = 15132;
            BufferedSocket.field_a = -150;
            this.field_f = 0;
            this.levelNumber = -1 + param0;
            this.field_M = PcmSampleStream.createForSampleStepWithScaledVolume(GameProgressUpdate.field_r[5], 256, SecondaryNodeDeque.field_e * 24 / 80);
            this.field_M.setLoopBounds(0, GameProgressUpdate.field_r[5].field_i.length);
            this.field_M.setLoopCount(-1);
            this.field_z = PcmSampleStream.createForSampleStepWithScaledVolume(GameProgressUpdate.field_r[7], 256, 48);
            break;
          }
          LoginPanel.field_Q[var2] = ActorParticleTrail.nextBoundedRandomInt(1280, 4, this.field_l);
          StartupProgressState.field_e[var2] = 107 + ActorParticleTrail.nextBoundedRandomInt(215, 4, this.field_l);
          ContentTransitionDialog.field_ib[var2] = ActorParticleTrail.nextBoundedRandomInt(65535, 4, this.field_l);
          ActCompletionArtwork.field_a[var2] = ActorParticleTrail.nextBoundedRandomInt(4096, 4, this.field_l) * ActorParticleTrail.nextBoundedRandomInt(2048, 4, this.field_l) >> 12;
          AccountAndArchiveServices.field_f[var2] = ActorParticleTrail.nextBoundedRandomInt(5, 4, this.field_l);
          MembershipTextResources.field_c[var2] = 15 + ActorParticleTrail.nextBoundedRandomInt(10, 4, this.field_l);
          var2++;
        } while (var4 == 0);
        var2 = 0;
        while (var2 < this.field_h.length) {
          this.field_h[var2] = new ParticleTrail();
          var2++;
          if (var4 != 0) {
            return;
          }
        }
        this.setPlayerShieldStrength(255, 0);
        return;
    }

    static {
        field_V = new LoginPacketMethod(0);
        field_Y = "Logging in...";
    }

    private static int compareDoublesNaNResultNegative(double left, double right) {
        return left > right ? 1 : (left == right ? 0 : -1);
    }
}
