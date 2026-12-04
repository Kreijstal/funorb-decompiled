/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class PlayerTileEntity extends PositionedTileEntity implements Cloneable {
    PlayerTileAnimation field_I;
    private int field_v;
    private transient int field_E;
    int field_u;
    transient int field_w;
    transient int field_t;
    static int field_D;
    transient int field_A;
    static volatile int field_C;
    transient int field_B;
    private transient boolean field_y;
    static MidiPcmStream field_x;
    static String field_z;
    private transient int field_F;
    static String field_G;
    private transient Spider field_H;

    final static void detachCanvasInputListeners(int param0, java.awt.Canvas param1) {
        AccountFormValue.detachKeyboardListeners(-1, (java.awt.Component) ((Object) param1));
        SparkBurstTileOverlay.detachMouseListeners(-110, (java.awt.Component) ((Object) param1));
        if (param0 >= -29) {
          return;
        }
        try {
          if (TextLinkRenderer.field_g != null) {
            TextLinkRenderer.field_g.detach((byte) 55, (java.awt.Component) ((Object) param1));
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fq.TC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final OffsetEntityTile beginEntityMove(PuzzleTile[][] param0, int param1, boolean param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        int stackIn_11_1 = 0;
        OffsetEntityTile stackIn_13_0 = null;
        OffsetEntityTile stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!PlayerLevelStatistics.field_a ||
            2 == this.field_u) {
            ServiceAcknowledgment.field_f = false;
          }
          if (0 > param5) {
            stackIn_11_1 = 4;
          } else {
            if (param5 > 0) {
              stackIn_11_1 = 5;
            } else {
              if (param3 >= 0) {
                stackIn_11_1 = 7;
              } else {
                stackIn_11_1 = 6;
              }
            }
          }
          this.startPlayerAnimation(stackIn_11_1, 1, -9634);
          if (!param2) {
            stackIn_15_0 = super.beginEntityMove(param0, param1, false, param3, param4, param5);
            return stackIn_15_0;
          }
          stackIn_13_0 = (OffsetEntityTile) null;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_18_0 = var7;
          stackIn_18_1 = new StringBuilder().append("fq.R(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final PuzzleTile resolveEntityTileHazard(int param0, int param1, PuzzleTile[][] param2, int param3) {
        PuzzleTile var5 = null;
        HoleTile var6 = null;
        HoleTile var7 = null;
        int var8 = 0;
        PuzzleTile stackIn_3_0 = null;
        PuzzleTile stackIn_8_0 = null;
        PuzzleTile stackIn_12_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = CrazyCrystals.field_B;
        try {
          if (param3 < 120) {
            stackIn_3_0 = (PuzzleTile) null;
            return stackIn_3_0;
          }
          var5 = this.field_l;
          while (true) {
            if (var5 instanceof LaserBeamTile) {
              stackIn_8_0 = this.removeEntityFromTile(param2, param0, (PuzzleTile) (this), 11460, param1);
              return stackIn_8_0;
            }
            if (!(var5 instanceof HoleTile)) {
              if (var5 instanceof TileOverlay) {
                var5 = ((TileOverlay) (var5)).field_l;
                continue;
              }
            } else {
              var6 = (HoleTile) (var5);
              if (var6.field_j == null) {
                BallClearingBonus.field_j = BallClearingBonus.field_j + 20;
                LoginMethodToken.field_g = LoginMethodToken.field_g + 20;
                var7 = new HoleTile();
                var7.copyTileAttribution((byte) 72, (PuzzleTile) (this));
                stackIn_12_0 = this.removeEntityFromTile(param2, param0, var7, 11460, param1);
                return stackIn_12_0;
              }
            }
            break;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_20_0 = var5_ref;
          stackIn_20_1 = new StringBuilder().append("fq.OA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean isVerticalBallBlocked(int param0, int param1, byte param2, PuzzleTile[][] param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        BouncyBall var6 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 109 / ((param2 + 54) / 45);
          if (!(param3[param1][param0] instanceof BouncyBall)) {
            return false;
          }
          var6 = (BouncyBall) (param3[param1][param0]);
          if (0 == var6.field_x) {
            return false;
          }
          if (param3[param1 - 1][param0].canEntityMoveIntoTile(16736352, param3, true, -1, param1, param0, var6, 0)) {
            return false;
          }
          if (!param3[param1 + 1][param0].canEntityMoveIntoTile(16736352, param3, true, 1, param1, param0, var6, 0)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("fq.RC(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        int var10 = 0;
        PuzzleTile stackIn_35_0 = null;
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        Spider var5 = null;
        int var5_int = 0;
        RuntimeException var5_ref = null;
        Spider var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var11 = 0;
        int var5_intLifetime1;
        int var9Lifetime1;
        var11 = CrazyCrystals.field_B;
        try {
          if (null != this.field_I) {
            return (PuzzleTile) (this);
          }
          this.field_l.onPlayerStandingOnTile(this, 127);
          if (!this.canPerformBoardAction(param3, this.field_w, 49, param1, param0)) {
            this.field_y = true;
          }
          if (this.advancePlayerAnimation(12555)) {
            this.startPlayerAnimation(LoginMethodToken.field_c[this.field_w], 0, -9634);
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_w < 4) {
            if (this.field_F < 180) {
              this.playPlayerAnimationSounds((byte) -128, param0);
              var5_int = -1 / ((-43 - param2) / 51);
              return super.updateTileOverlay(param0, param1, (byte) 43, param3);
            }
            var5 = this.findStationarySpider(param1, param3 - 1, param0, 98);
            var6 = this.findStationarySpider(param1, 1 + param3, param0, 109);
            if (var5 != null && (var6 == null ||
              Math.random() < 0.5)) {
              this.startPlayerAnimation(17, 99, -9634);
              this.field_H = var5;
              this.field_H.field_C = this;
              decompiledFrameRemainder0 = false;
            }
            else {
              if (var6 == null) {
                if (this.field_F == 360) {
                  var7 = 0;
                  var8 = 0;
                  for (var9 = 0; 8 > var9; var9++) {
                    if (this.canPerformBoardAction(param3, var9 + 8, 105, param1, param0)) {
                      var8 = var8 | 1 << var9;
                      var7++;
                    }
                  }
                  var9Lifetime1 = (int)(0.01 + (-0.02 + (double)var7) * Math.random());
                  for (var10 = 0; var10 <= var9Lifetime1; var10++) {
                    if ((1 << var10 & var8) == 0) {
                      var9Lifetime1++;
                    }
                  }
                  this.startPlayerAnimation(8 + var9Lifetime1, HighScoreSubmission.field_m[8 + var9Lifetime1], -9634);
                }
              } else {
                this.startPlayerAnimation(16, 99, -9634);
                this.field_H = var6;
                this.field_H.field_z = this;
              }
            }
          }
          this.playPlayerAnimationSounds((byte) -128, param0);
          var5_intLifetime1 = -1 / ((-43 - param2) / 51);
          stackIn_35_0 = super.updateTileOverlay(param0, param1, (byte) 43, param3);
          return stackIn_35_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_38_0 = var5_ref;
          stackIn_38_1 = new StringBuilder().append("fq.B(");
          if (param0 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 16736352) {
            stackIn_4_0 = this.field_l.canEntityMoveIntoTile(param0 + 0, param1, param2, param3, param4, param5, param6, param7);
            return stackIn_4_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_7_0 = var9;
          stackIn_7_1 = new StringBuilder().append("fq.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param7).append(')').toString());
        }
    }

    final boolean allowsBombBlastThrough(byte param0) {
        if (param0 < 43) {
          return false;
        }
        return this.field_l.allowsBombBlastThrough((byte) 53);
    }

    final void startPlayerAnimation(int param0, int param1, int param2) {
        if (param2 != -9634) {
          PositionedTileEntity var5 = (PositionedTileEntity) null;
          this.canEntityMoveIntoTile(-45, (PuzzleTile[][]) null, false, -6, 34, -108, (PositionedTileEntity) null, -128);
        }
        this.detachFromAnimationSpider((byte) -126);
        this.field_F = 0;
        this.field_E = param1;
        this.field_B = 0;
        this.field_w = param0;
        this.field_y = false;
    }

    final PuzzleTile removeEntityFromTile(PuzzleTile[][] param0, int param1, PuzzleTile param2, int param3, int param4) {
        PlayerLevelStatistics dupTemp$0 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        String var9 = null;
        int var6_intLifetime1;
        int var7Lifetime1;
        var8 = CrazyCrystals.field_B;
        try {
          if (param3 != 11460) {
            stackIn_3_0 = (PuzzleTile) null;
            return stackIn_3_0;
          }
          if (this.field_I == null) {
            LoginMethodToken.field_g = LoginMethodToken.field_g + 11;
            BallClearingBonus.field_j = BallClearingBonus.field_j + 11;
            ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
            LoginMethodToken.field_g = LoginMethodToken.field_g - ArchiveNetworkClient.field_l;
            LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 28;
            SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 28;
            SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 14;
            WeightedLruCache.field_a = WeightedLruCache.field_a + 14;
            this.detachFromAnimationSpider((byte) 76);
            if (ModalDialog.field_D == null &&
              param2 != null) {
              var6_int = param2.getAttributedPlayerMask(false);
              for (var7 = 0; var7 < 3; var7++) {
                if (~this.field_u != ~var7 &&
                  0 != (var6_int & 1 << var7)) {
                  dupTemp$0 = PlayerResultState.field_a[var7];
                  dupTemp$0.field_l = dupTemp$0.field_l + 1;
                }
              }
            }
            PlayerAndAccountResultSupport.field_a[this.field_u] = null;
            if (null == ModalDialog.field_D) {
              PlayerResultState.field_a[this.field_u].field_h = true;
            }
            ScoreModifierCountStep.field_o.addElement(this);
            var6_intLifetime1 = 1;
            for (var7Lifetime1 = 0; var7Lifetime1 < 3; var7Lifetime1++) {
              if (PlayerAndAccountResultSupport.field_a[var7Lifetime1] == null) {
                continue;
              }
              var6_intLifetime1 = 0;
              break;
            }
            if (var6_intLifetime1 != 0) {
              var9 = (String) null;
              SecondCrystalTallyStep.setBoardMusicTrack(0, (String) null, (byte) 124);
            }
            this.field_I = AccountFlowAndDeathAnimationSupport.createPlayerDeathAnimation(this, (byte) 119, param2, param0);
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("fq.VA(");
          if (param0 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void drawPositionedEntity(boolean param0, int param1, int param2, int param3, int param4, int param5) {
        int var8;
        var8 = CrazyCrystals.field_B;
        if (this.field_I == null) {
          if (24 == param2 &&
            param3 == 24) {
            this.getPlayerAnimationSprite(-110).drawGrayModulated(param1, -param3 + param4, LevelCompleteEntrancePhase.field_f[this.field_u]);
          } else {
            this.getPlayerAnimationSprite(-62).drawGrayModulatedScaled(param1, -param3 + param4, param2 * 2, param3 * 3, LevelCompleteEntrancePhase.field_f[this.field_u]);
          }
        } else {
          this.field_I.drawPlayerAnimation(false, param2, param3, (byte) -107, false, param1, param4);
        }
        if (param5 != 4261) {
          this.drawPositionedEntity(false, -26, -116, 104, 89, -124);
        }
    }

    final PuzzleTile onMovingEntityLaserHit(PuzzleTile[][] param0, PuzzleTile param1, int param2, int param3, boolean param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (2 * this.field_m >= this.field_p) {
            stackIn_3_0 = this.replaceEntityAndClearMovementProxy(-this.field_s + param2, param3 - this.field_o, param1, -117, param0);
            return stackIn_3_0;
          }
          if (!param4) {
            this.field_u = 109;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_10_0 = var6;
          stackIn_10_1 = new StringBuilder().append("fq.GB(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final int getOverlayCompletionMask(byte param0) {
        if (param0 > -40) {
          return 72;
        }
        if (PlayerLevelStatistics.field_a &&
          this.field_u != 2) {
          return -1;
        }
        return -3;
    }

    PlayerTileEntity(PuzzleTile param0, int param1, int param2, int param3) {
        super(param0);
        this.field_E = 0;
        this.field_w = 3;
        this.field_I = null;
        this.field_B = 0;
        this.field_y = false;
        this.field_F = 0;
        this.field_H = null;
        try {
          this.field_A = param2;
          this.field_u = param1;
          this.field_t = param3;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fq.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void updateRestingEntity(int param0, int param1, PuzzleTile[][] param2, int param3) {
        RuntimeException stackIn_47_0 = null;
        StringBuilder stackIn_47_1 = null;
        String stackIn_48_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = CrazyCrystals.field_B;
        try {
          if (param0 != 1) {
            this.updateRestingEntity(101, -113, (PuzzleTile[][]) null, -55);
          }
          var5_int = 0;
          var6 = 0;
          if (PlayerLevelStatistics.field_a &&
            this.field_u != 2) {
            if (this.field_v == 24) {
              var6++;
            }
            if (this.field_v == 74) {
              var5_int--;
            }
            if (25 == this.field_v) {
              var6--;
            }
            if (this.field_v == 87) {
              var5_int++;
            }
            this.field_v = this.field_v + 1;
            if (this.field_v == 124) {
              this.field_v = 0;
            }
          } else {
            if (MusicPatchEnvelope.field_k[IsaacRandom.field_e[this.field_u][0]]) {
              var5_int--;
            }
            if (MusicPatchEnvelope.field_k[IsaacRandom.field_e[this.field_u][2]]) {
              var6--;
            }
            if (MusicPatchEnvelope.field_k[IsaacRandom.field_e[this.field_u][1]]) {
              var5_int++;
            }
            if (MusicPatchEnvelope.field_k[IsaacRandom.field_e[this.field_u][3]]) {
              var6++;
            }
          }
          if (0 > var5_int &&
            param2[param1][-1 + param3].canPlayerMoveIntoTile((byte) -21, param2, param3, 0, param1, this, -1)) {
            this.beginEntityMove(param2, param1, false, 0, param3, -1);
            return;
          }
          if (var5_int > 0 &&
            param2[param1][param3 + 1].canPlayerMoveIntoTile((byte) -21, param2, param3, 0, param1, this, 1)) {
            this.beginEntityMove(param2, param1, false, 0, param3, 1);
            return;
          }
          if (var6 < 0 &&
            param2[-1 + param1][param3].canPlayerMoveIntoTile((byte) -21, param2, param3, -1, param1, this, 0)) {
            this.beginEntityMove(param2, param1, false, -1, param3, 0);
            return;
          }
          if (var6 > 0 &&
            param2[1 + param1][param3].canPlayerMoveIntoTile((byte) -21, param2, param3, 1, param1, this, 0)) {
            this.beginEntityMove(param2, param1, false, 1, param3, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_47_0 = var5;
          stackIn_47_1 = new StringBuilder().append("fq.LA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_48_2 = "null";
          } else {
            stackIn_48_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_47_0), ((StringBuilder) (Object) stackIn_47_1).append(stackIn_48_2).append(',').append(param3).append(')').toString());
        }
    }

    final PuzzleTile onMovingEntityCollision(int param0, int param1, PuzzleTile[][] param2, int param3, int param4, int param5, PositionedTileEntity param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_2_0 = null;
        PuzzleTile stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 == -31135) {
            stackIn_4_0 = this.replaceEntityAndClearMovementProxy(param4, param1, param6, param3 + 31015, param2);
            return stackIn_4_0;
          }
          stackIn_2_0 = (PuzzleTile) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("fq.P(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean handleDestructiveTileHit(byte param0, PuzzleTile[][] param1, PuzzleTile param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 42) {
            this.updateOverlayInteractions((PuzzleTile[][]) null, -104, 91, false);
          }
          if (!this.field_l.allowsBombBlastThrough((byte) 66)) {
            return false;
          }
          this.removeEntityFromTile(param1, this.field_t, new ExplosionTileOverlay(param2, (RgbSprite[]) null, (PuzzleTile) null, false), param0 + 11418, this.field_A);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("fq.FB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        int var4_int = 0;
        TileInspectionEntry stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        String var5 = null;
        String var6 = null;
        int var7 = 0;
        var7 = CrazyCrystals.field_B;
        try {
          var3_int = 0;
          for (var4_int = 0; var4_int < 3; var4_int++) {
            if (PlayerResultState.field_a[var4_int].field_b) {
              var3_int++;
            }
          }
          if (param0 != 23525) {
            field_z = (String) null;
          }
          if (!PlayerLevelStatistics.field_a) {
            var6 = BufferedRandomAccessFile.field_h;
            var5 = var6;
            var5 = var6;
            if (var3_int <= 1) {
              var4 = ThreadSleepSupport.field_c;
              var5 = PauseMenu.field_h;
            } else {
              var4 = PlayerResultState.field_c[this.field_u];
              var5 = SpiderClearingBonus.field_j;
            }
          } else {
            if (2 != this.field_u) {
              var4 = PlayerResultState.field_c[this.field_u];
              var5 = MusicPatchNode.field_s;
              var6 = ResizableModalDialog.field_F;
            } else {
              var6 = ModalDialogHost.field_E;
              var4 = ThreadSleepSupport.field_c;
              var5 = PauseMenu.field_h;
            }
          }
          stackIn_17_0 = PacketBuffer.getOrCreateTileHelpPanel(var4, param1, new PlayerTileEntity(new FloorTile(-1), this.field_u, 0, 0), (byte) -83, var5 + "<br><br>" + var6);
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_20_0 = var3;
          stackIn_20_1 = new StringBuilder().append("fq.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    final PuzzleTile finishEntityMove(OffsetEntityTile param0, PuzzleTile[][] param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_2_0 = null;
        PuzzleTile stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
          if (param4 != 17512) {
            stackIn_2_0 = (PuzzleTile) null;
            return stackIn_2_0;
          }
          BallClearingBonus.field_j = BallClearingBonus.field_j + ArchiveNetworkClient.field_l;
          this.field_A = param6;
          this.field_t = param3;
          BallClearingBonus.field_j = BallClearingBonus.field_j + ScrollArrowButton.field_j;
          ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l - 1;
          stackIn_4_0 = super.finishEntityMove(param0, param1, param2, param3, 17512, param5, param6);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("fq.I(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static boolean tryReadGameConnectionBytes(int param0, byte param1) {
        try {
          int var2 = 0;
          int var3_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var3 = null;
          if (ConfirmedEmailAvailabilityValidator.field_n.position >= param0) {
            return true;
          }
          if (FieldValidationState.field_c == null) {
            return false;
          }
          var2 = 43 / ((-3 - param1) / 34);
          try {
            var3_int = FieldValidationState.field_c.availableBytes(0);
            if (var3_int > 0) {
              if (param0 - ConfirmedEmailAvailabilityValidator.field_n.position < var3_int) {
                var3_int = -ConfirmedEmailAvailabilityValidator.field_n.position + param0;
              }
              FieldValidationState.field_c.readFully(ConfirmedEmailAvailabilityValidator.field_n.payload, var3_int, 2034, ConfirmedEmailAvailabilityValidator.field_n.position);
              MidiPcmStream.field_y = ClientClockSupport.correctedCurrentTimeMillis((byte) -60);
              ConfirmedEmailAvailabilityValidator.field_n.position = ConfirmedEmailAvailabilityValidator.field_n.position + var3_int;
              if (param0 > ConfirmedEmailAvailabilityValidator.field_n.position) {
                return false;
              }
              ConfirmedEmailAvailabilityValidator.field_n.position = 0;
              return true;
            }
            if (0 <= var3_int &&
              30000L >= ScrollArrowButton.getMillisSinceGameSocketRead(-1322)) {
              return false;
            }
            GameLoginHandshake.closeGameSocket(4);
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (IOException) (Object) decompiledCaughtException;
            GameLoginHandshake.closeGameSocket(4);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void advanceOverlayAnimation(int param0, int param1, PuzzleTile[][] param2, int param3) {
        TileOverlay var5 = null;
        int var6 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var6 = CrazyCrystals.field_B;
        try {
          if (param1 != 0) {
            return;
          }
          if (this.field_I != null) {
            this.field_I = this.field_I.advancePlayerAnimation(124);
            if (this.field_I != null) {
              return;
            }
            if ((this.field_s | this.field_o) != 0) {
              this.removePositionedEntityProxy(param3, param2, param0, (byte) -115);
            }
            if (this != param2[param0][param3]) {
              var5 = (TileOverlay) (param2[param0][param3]);
              while (var5.field_l != this) {
                var5 = (TileOverlay) (var5.field_l);
              }
              var5.field_l = this.field_l;
            } else {
              param2[param0][param3] = this.field_l;
            }
            ScoreModifierCountStep.field_o.removeElement(this);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_19_0 = var5_ref;
          stackIn_19_1 = new StringBuilder().append("fq.W(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void queueBrowserPage(int param0, String param1) {
        try {
          Bzip2State.field_z = param1;
          int var2_int = -64 / ((-73 - param0) / 44);
          CampaignAndOfflineSupport.setPendingAccountMenuAction(-25537, 12);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fq.PC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    private final void detachFromAnimationSpider(byte param0) {
        int var2;
        var2 = -37 / ((param0 + 26) / 56);
        if (null != this.field_H) {
          if (this.field_H.field_z == this) {
            this.field_H.field_z = null;
          } else {
            if (this.field_H.field_C == this) {
              this.field_H.field_C = null;
            }
          }
          this.field_H = null;
        }
    }

    final void initializeOverlayForBoard(boolean param0, boolean param1) {
        if (param1) {
          return;
        }
        if (PlayerLevelStatistics.field_a &&
          2 != this.field_u) {
          return;
        }
        if (!param0) {
          return;
        }
        PlayerAndAccountResultSupport.field_a[this.field_u] = this;
        PlayerResultState.field_a[this.field_u].field_b = true;
    }

    final boolean canLaserInteractWithEntity(LaserTraceCursor param0, boolean param1, PuzzleTile[][] param2) {
        RuntimeException var4 = null;
        PuzzleTile var5 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            return true;
          }
          var5 = (PuzzleTile) null;
          this.removeEntityFromTile((PuzzleTile[][]) null, 18, (PuzzleTile) null, 35, -62);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("fq.PA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final PuzzleTile onFallingObjectImpact(int param0, int param1, PuzzleTile[][] param2, PuzzleTile param3, byte param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        PuzzleTile stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 20;
          var6_int = 78 % ((param4 - 73) / 42);
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 10;
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 20;
          WeightedLruCache.field_a = WeightedLruCache.field_a + 10;
          LoginMethodToken.field_g = LoginMethodToken.field_g - 10;
          BallClearingBonus.field_j = BallClearingBonus.field_j - 10;
          stackIn_1_0 = this.replaceEntityAndClearMovementProxy(param0, param1, param3, 6, param2);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("fq.L(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(')').toString());
        }
    }

    final int getEntitySupportFlags(boolean param0, int param1) {
        boolean discarded$0 = false;
        if (param0) {
          return 3;
        }
        if (param1 != 0) {
          discarded$0 = this.isVerticalBallBlocked(95, -64, (byte) 36, (PuzzleTile[][]) null);
          return 0;
        }
        return 0;
    }

    private final Spider findStationarySpider(int param0, int param1, PuzzleTile[][] param2, int param3) {
        Spider var5 = null;
        RuntimeException var5_ref = null;
        Spider stackIn_2_0 = null;
        Spider stackIn_8_0 = null;
        Object stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 <= 96) {
            stackIn_2_0 = (Spider) null;
            return stackIn_2_0;
          }
          if (!(param2[param0][param1] instanceof Spider)) {
            stackIn_10_0 = null;
            return (Spider) (stackIn_10_0);
          }
          var5 = (Spider) (param2[param0][param1]);
          if (0 != (var5.field_o | var5.field_s)) {
            return null;
          }
          stackIn_8_0 = var5;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_13_0 = var5_ref;
          stackIn_13_1 = new StringBuilder().append("fq.CD(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    final void initializeOverlayPosition(int param0, PuzzleTile[][] param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException runtimeException = null;
        PlayerTileEntity var7 = null;
        int var8 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = CrazyCrystals.field_B;
        try {
          if (param0 != -35) {
            this.detachFromAnimationSpider((byte) -95);
          }
          this.field_A = param2;
          this.field_t = param3;
          if (param1 != null) {
            for (var5_int = 0; var5_int < param1.length; var5_int++) {
              for (var6 = 0; var6 < param1[0].length; var6++) {
                if ((var6 != param2 ||
                  var5_int != param3) &&
                  param1[var5_int][var6] instanceof PlayerTileEntity) {
                  var7 = (PlayerTileEntity) (param1[var5_int][var6]);
                  if (this.field_u == var7.field_u) {
                    param1[var5_int][var6] = var7.field_l;
                  }
                }
              }
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_20_0 = runtimeException;
          stackIn_20_1 = new StringBuilder().append("fq.KC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawEntityInHole(int param0, int param1, int param2, int param3, boolean param4) {
        this.field_I.drawPlayerAnimation(param4, param2, param0, (byte) -126, false, param1, param3);
    }

    final boolean advancePlayerAnimation(int param0) {
        if (!this.field_y) {
          if (this.field_w < 4) {
            this.field_F = this.field_F + 1;
          }
          this.field_B = this.field_B + 1;
          if (this.field_B >= TallyAnimationData.field_c[this.field_w] << MenuOverlay.field_c[this.field_w]) {
            this.field_B = KeyRevealStep.field_j[this.field_w] << MenuOverlay.field_c[this.field_w];
            if (this.field_B < 0) {
              return true;
            }
            if (this.field_E > 0) {
              this.field_E = this.field_E - 1;
              if (0 == this.field_E) {
                this.field_y = true;
              }
            }
          }
        } else {
          this.field_B = this.field_B - 1;
          if (this.field_B < 0) {
            return true;
          }
        }
        if (param0 == 12555) {
        }
        return false;
    }

    final void updateOverlayInteractions(PuzzleTile[][] param0, int param1, int param2, boolean param3) {
        if (null != this.field_I) {
          return;
        }
        try {
          super.updateOverlayInteractions(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "fq.UA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final int getAttributionTick(int param0) {
        if (param0 != -3445) {
          field_G = (String) null;
        }
        return IntrusiveDequeIterator.field_e;
    }

    final PuzzleTile applyLaserBeam(LaserTraceCursor param0, byte param1, boolean param2, PuzzleTile[][] param3) {
        Object var5 = null;
        LaserBeamTile stackIn_7_0 = null;
        Object stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 >= -74) {
            this.updateRestingEntity(115, -99, (PuzzleTile[][]) null, -6);
          }
          var5 = this;
          if (param2 &&
            this.field_p >= 2 * this.field_m) {
            var5 = this.replaceEntityAndClearMovementProxy(param0.field_c, param0.field_b, param0.field_a, 122, param3);
          }
          stackIn_7_0 = new LaserBeamTile(param0.getStraightBeamSprite((byte) 84), (PuzzleTile) (var5), param0);
          return (PuzzleTile) ((Object) stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("fq.S(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) (stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    private final boolean canPerformBoardAction(int param0, int param1, int param2, int param3, PuzzleTile[][] param4) {
        boolean stackIn_15_0 = false;
        boolean stackIn_19_0 = false;
        boolean stackIn_21_0 = false;
        boolean stackIn_23_0 = false;
        boolean stackIn_27_0 = false;
        boolean stackIn_31_0 = false;
        RuntimeException stackIn_38_0 = null;
        StringBuilder stackIn_38_1 = null;
        String stackIn_39_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        FallingTileEntity var8 = null;
        var7 = CrazyCrystals.field_B;
        try {
          var6_int = param1;
          if (var6_int == 12) {
            if (!(param4[-1 + param3][param0] instanceof FallingTileEntity)) {
              return false;
            }
            var8 = (FallingTileEntity) (param4[param3 - 1][param0]);
            stackIn_15_0 = ((var8.field_o | var8.field_s) == 0);
            return stackIn_15_0;
          }
          if (var6_int == 14) {
            stackIn_19_0 = this.isVerticalBallBlocked(-1 + param0, param3, (byte) 87, param4);
            return stackIn_19_0;
          }
          if (var6_int == 13) {
            stackIn_21_0 = this.isVerticalBallBlocked(param0 + 1, param3, (byte) 39, param4);
            return stackIn_21_0;
          }
          if (var6_int == 15) {
            stackIn_23_0 = this.field_l instanceof SpiderWebTile;
            return stackIn_23_0;
          }
          if (var6_int == 17) {
            stackIn_27_0 = (null != this.findStationarySpider(param3, -1 + param0, param4, 124));
            return stackIn_27_0;
          }
          if (16 == var6_int) {
            stackIn_31_0 = (this.findStationarySpider(param3, param0 + 1, param4, 100) != null);
            return stackIn_31_0;
          }
          if (param2 >= 44) {
            return true;
          }
          PlayerTileEntity.tryReadGameConnectionBytes(-24, (byte) -122);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_38_0 = var6;
          stackIn_38_1 = new StringBuilder().append("fq.ED(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_39_2 = "null";
          } else {
            stackIn_39_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_38_0), ((StringBuilder) (Object) stackIn_38_1).append(stackIn_39_2).append(')').toString());
        }
    }

    final int getAttributedPlayerMask(boolean param0) {
        if (param0) {
          return -14;
        }
        return 1 << this.field_u;
    }

    private final void playPlayerAnimationSounds(byte param0, PuzzleTile[][] param1) {
        SpatialSoundEffect stackIn_38_0 = null;
        int stackIn_39_1 = 0;
        SpatialSoundEffect stackIn_45_0 = null;
        int stackIn_46_1 = 0;
        RuntimeException stackIn_65_0 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = CrazyCrystals.field_B;
        try {
          if (param0 >= -110) {
            this.beginEntityMove((PuzzleTile[][]) null, 107, true, -13, -41, 97);
          }
          var3_int = this.field_w;
          if (var3_int != 4 &&
            var3_int != 5 &&
            6 != var3_int &&
            7 != var3_int) {
            if (9 != var3_int &&
              var3_int != 10) {
              if (var3_int == 12) {
                if (36 != this.field_B) {
                  return;
                }
                if (this.field_E != 2) {
                  return;
                }
                MembershipBenefitsMenu.field_g.accumulateSpatialSound(128, this.field_A * 12, -6 + 12 * this.field_t, 60, (byte) -111);
                return;
              }
              if (var3_int == 13) {
                if (this.field_B != 28 &&
                  this.field_B != 34) {
                  return;
                }
                stackIn_38_0 = TeleportTile.field_n;
                if (this.field_B == 28) {
                  stackIn_39_1 = 128;
                } else {
                  stackIn_39_1 = 96;
                }
                ((SpatialSoundEffect) (Object) stackIn_38_0).accumulateSpatialSound(stackIn_39_1, 6 + this.field_A * 12, 12 * this.field_t, 60, (byte) -111);
                return;
              }
              if (var3_int == 14) {
                if (this.field_B != 28 &&
                  34 != this.field_B) {
                  return;
                }
                stackIn_45_0 = TeleportTile.field_n;
                if (this.field_B != 28) {
                  stackIn_46_1 = 96;
                } else {
                  stackIn_46_1 = 128;
                }
                ((SpatialSoundEffect) (Object) stackIn_45_0).accumulateSpatialSound(stackIn_46_1, 12 * this.field_A - 6, this.field_t * 12, 60, (byte) -111);
                return;
              }
              if (15 == var3_int) {
                if (this.field_B != 0 &&
                  this.field_B != 48) {
                  return;
                }
                ScoreModifier.field_f.accumulateSpatialSound(48, this.field_A * 12, 12 * this.field_t, 60, (byte) -111);
                return;
              }
              if (var3_int == 16) {
                if (this.field_B == 30) {
                  DraggableWidgetContainer.field_E.accumulateSpatialSound(128, 12 * this.field_A + 9, 12 * this.field_t, 60, (byte) -111);
                  return;
                }
                if (this.field_B != 36) {
                  return;
                }
                if (this.field_E != 97) {
                  return;
                }
                LaserHubTile.field_q.accumulateSpatialSound(128, this.field_A * 12 + 3, this.field_t * 12, 60, (byte) -111);
                return;
              }
              if (var3_int != 17) {
                return;
              }
              if (this.field_B == 30) {
                DraggableWidgetContainer.field_E.accumulateSpatialSound(128, this.field_A * 12 - 9, 12 * this.field_t, 60, (byte) -111);
                return;
              }
              if (36 != this.field_B) {
                return;
              }
              if (this.field_E != 97) {
                return;
              }
              LaserHubTile.field_q.accumulateSpatialSound(128, -3 + this.field_A * 12, this.field_t * 12, 60, (byte) -111);
              return;
            }
            if (this.field_B == 10) {
              this.field_l.playTileFootstepSound(-29660, this.field_t * 12, this.field_A * 12);
              return;
            }
            return;
          }
          if (2 != this.field_B) {
            if (this.field_B == 8) {
              param1[this.field_t + this.field_s][this.field_A + this.field_o].playTileFootstepSound(-29660, this.field_t * 12 + this.field_s * this.field_m, this.field_m * this.field_o + this.field_A * 12);
            }
          } else {
            this.field_l.playTileFootstepSound(-29660, this.field_t * 12 + this.field_s * this.field_m, this.field_o * this.field_m + this.field_A * 12);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_65_0 = var3;
          stackIn_65_1 = new StringBuilder().append("fq.UC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(')').toString());
        }
    }

    final void setEntityBoardPosition(int param0, int param1, int param2) {
        this.field_A = param0;
        this.field_t = param2;
        if (param1 != -5) {
          this.field_u = -80;
        }
    }

    public static void clearPlayerSharedReferences(boolean param0) {
        field_G = null;
        field_z = null;
        field_x = null;
        if (!param0) {
          PlayerTileEntity.tryReadGameConnectionBytes(29, (byte) -86);
        }
    }

    final RgbSprite getPlayerAnimationSprite(int param0) {
        if (param0 > -2) {
          this.startPlayerAnimation(102, -119, -74);
        }
        return PlayerAnimationSprites.field_a[this.field_w][this.field_B >> MenuOverlay.field_c[this.field_w]];
    }

    static {
        field_C = -1;
        field_z = "OVER <%0>";
        field_G = "Arcade Highscores";
    }
}
