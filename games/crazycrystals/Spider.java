/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Spider extends PositionedTileEntity implements Cloneable {
    static int[] field_A;
    private transient boolean field_w;
    private RgbSprite[] field_y;
    transient PlayerTileEntity field_C;
    transient PlayerTileEntity field_z;
    transient int field_u;
    private boolean field_B;
    int field_E;
    transient int field_t;
    static SaveResultsAndMembershipSupport field_D;
    static int field_v;
    static RgbSprite[] field_x;

    final boolean canLaserInteractWithEntity(LaserTraceCursor param0, boolean param1, PuzzleTile[][] param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("mi.PA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        PuzzleTile stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_l.propagateSpiderWebMaturity(param0, param3, (byte) 40, param1);
          var5_int = 67 / ((param2 + 43) / 51);
          if ((this.field_s | this.field_o) != 0) {
            QuickChatAndSoundState.field_a.accumulateSpatialSound(128, 12 * param3 + this.field_m * this.field_o, this.field_m * this.field_s + 12 * param1, 0, (byte) -111);
          }
          stackIn_4_0 = super.updateTileOverlay(param0, param1, (byte) -110, param3);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("mi.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static ResourceArchive openDiscardingResourceArchive(int param0, int param1) {
        if (param1 > -94) {
          return (ResourceArchive) null;
        }
        return DisplayNameSelectionPanel.createCachedResourceArchive(param0, -114, false, true, false, 1);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_A = null;
        if (param0 != -20188) {
          return;
        }
        field_x = null;
        field_D = null;
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            this.resolveEntityTileHazard(115, 40, (PuzzleTile[][]) null, -25);
          }
          stackIn_3_0 = PacketBuffer.getOrCreateTileHelpPanel(SurvivalBonus.field_n, param1, new Spider(new FloorTile(-1), true), (byte) -83, GrowableIntArray.field_c);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("mi.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static RgbSprite[] createSolidPanelFrame(int param0, int param1) {
        int var3 = -18 % ((param0 + 26) / 60);
        RgbSprite[] var4 = new RgbSprite[9];
        RgbSprite[] var2 = var4;
        var4[4] = SpriteGeometry.createSolidSquareSprite(64, -64, param1);
        return var2;
    }

    final void initializeOverlayPosition(int param0, PuzzleTile[][] param1, int param2, int param3) {
        try {
          this.field_t = param2;
          this.field_u = param3;
          if (param0 != -35) {
            this.field_w = false;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mi.KC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final PuzzleTile resolveEntityTileHazard(int param0, int param1, PuzzleTile[][] param2, int param3) {
        PuzzleTile var5 = null;
        int var6 = 0;
        PuzzleTile stackIn_5_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var6 = CrazyCrystals.field_B;
        try {
          var5 = this.field_l;
          if (param3 <= 120) {
            this.updateTileOverlay((PuzzleTile[][]) null, -56, (byte) -57, -94);
          }
          while (true) {
            if (var5 instanceof LaserBeamTile) {
              stackIn_5_0 = this.removeEntityFromTile(param2, param0, (PuzzleTile) (this), 11460, param1);
              return stackIn_5_0;
            }
            if (var5 instanceof TileOverlay) {
              var5 = ((TileOverlay) (var5)).field_l;
              continue;
            }
            break;
          }
          this.field_l = this.field_l.receiveSpiderWebSpread(param0, (byte) -110, param1);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_13_0 = var5_ref;
          stackIn_13_1 = new StringBuilder().append("mi.OA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    final static int getKeyboardFrameCounter(byte param0) {
        if (param0 != 125) {
          Spider.clearDeclaredStaticReferences(-58);
          return RasterClipManager.field_a;
        }
        return RasterClipManager.field_a;
    }

    final PuzzleTile finishEntityMove(OffsetEntityTile param0, PuzzleTile[][] param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 20;
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 40;
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 40;
          WeightedLruCache.field_a = WeightedLruCache.field_a + 20;
          this.field_t = param6;
          if (param4 != 17512) {
            Spider.getKeyboardFrameCounter((byte) -65);
          }
          LoginMethodToken.field_g = LoginMethodToken.field_g - 10;
          BallClearingBonus.field_j = BallClearingBonus.field_j - 10;
          this.field_u = param3;
          stackIn_3_0 = super.finishEntityMove(param0, param1, param2, param3, 17512, param5, param6);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("mi.I(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final int getEntitySupportFlags(boolean param0, int param1) {
        if (param1 != 0) {
          return -65;
        }
        return 3;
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
          var5 = this;
          if (param1 > -74) {
            this.resolveEntityTileHazard(18, 7, (PuzzleTile[][]) null, -101);
          }
          if (param2 &&
            this.field_p >= 2 * this.field_m) {
            var5 = this.replaceEntityAndClearMovementProxy(param0.field_c, param0.field_b, param0.field_a, -119, param3);
          }
          stackIn_7_0 = new LaserBeamTile(param0.getStraightBeamSprite((byte) 84), (PuzzleTile) (var5), param0);
          return (PuzzleTile) ((Object) stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("mi.S(");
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

    final PuzzleTile onMovingEntityLaserHit(PuzzleTile[][] param0, PuzzleTile param1, int param2, int param3, boolean param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_2_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_p <= this.field_m * 2) {
            stackIn_2_0 = this.replaceEntityAndClearMovementProxy(-this.field_s + param2, param3 - this.field_o, param1, -124, param0);
            return stackIn_2_0;
          }
          if (!param4) {
            field_A = (int[]) null;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("mi.GB(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final OffsetEntityTile beginEntityMove(PuzzleTile[][] param0, int param1, boolean param2, int param3, int param4, int param5) {
        int var8 = 0;
        OffsetEntityTile stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        var8 = CrazyCrystals.field_B;
        try {
          QuickChatAndSoundState.field_a.accumulateSpatialSound(128, param4 * 12, param1 * 12, 0, (byte) -111);
          if (0 >= param3) {
            if (param3 < 0) {
              this.field_y = DisplayMode.field_h;
            } else {
              if (0 < param5) {
                this.field_y = SpiderSpritesAndMenuText.field_c;
              } else {
                this.field_y = AccountCreationResultPanel.field_qb;
              }
            }
          } else {
            this.field_y = MusicPatchEnvelope.field_d;
          }
          if (param2) {
            this.field_C = (PlayerTileEntity) null;
          }
          stackIn_11_0 = super.beginEntityMove(param0, param1, false, param3, param4, param5);
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_14_0 = var7;
          stackIn_14_1 = new StringBuilder().append("mi.R(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    Spider(PuzzleTile param0) {
        this(param0, false);
    }

    final void drawPositionedEntity(boolean param0, int param1, int param2, int param3, int param4, int param5) {
        RgbSprite stackIn_6_0 = null;
        RgbSprite stackIn_20_0 = null;
        RgbSprite stackIn_31_0 = null;
        RgbSprite stackIn_40_0 = null;
        RgbSprite stackIn_48_0 = null;
        RgbSprite stackIn_60_0 = null;
        RgbSprite stackIn_69_0 = null;
        RgbSprite stackIn_77_0 = null;
        RgbSprite var7;
        int var8;
        PuzzleTile var9;
        RgbSprite var7Lifetime1;
        RgbSprite var7Lifetime2;
        RgbSprite var7Lifetime3;
        RgbSprite var7Lifetime1Lifetime1;
        RgbSprite var7Lifetime1Lifetime2;
        var8 = CrazyCrystals.field_B;
        if (param5 != 4261) {
          var9 = (PuzzleTile) null;
          this.onMovingEntityLaserHit((PuzzleTile[][]) null, (PuzzleTile) null, -83, 121, true);
        }
        if (0 != this.field_m) {
          if (this.field_B) {
            stackIn_6_0 = RadialSelectorWidget.field_H;
          } else {
            stackIn_6_0 = this.field_y[(this.field_E + this.field_m) % 12];
          }
          var7 = stackIn_6_0;
          if (param2 == 24 &&
            24 == param3) {
            var7.draw(param1, -param3 + param4);
            return;
          }
          var7.drawScaled(param1, -param3 + param4, 2 * param2, param3 * 3);
          return;
        }
        if (24 != param2) {
          if (this.field_z != null) {
            PlayerAnimationSprites.field_a[18][this.field_z.field_B >> MenuOverlay.field_c[16]].drawGrayModulatedScaled(param1, param4 - param3, param2, param3 * 3, LevelCompleteEntrancePhase.field_f[this.field_z.field_u]);
            if (null != this.field_C) {
              PlayerAnimationSprites.field_a[19][this.field_C.field_B >> MenuOverlay.field_c[17]].drawGrayModulatedScaled(param2 + param1, -param3 + param4, param2, 3 * param3, LevelCompleteEntrancePhase.field_f[this.field_C.field_u]);
            }
            if (this.field_B) {
              stackIn_31_0 = RadialSelectorWidget.field_H;
            } else {
              stackIn_31_0 = this.field_y[(this.field_E + this.field_m) % 12];
            }
            var7Lifetime1 = stackIn_31_0;
            if (param2 == 24 &&
              24 == param3) {
              var7Lifetime1.draw(param1, -param3 + param4);
              return;
            }
            var7Lifetime1.drawScaled(param1, -param3 + param4, 2 * param2, param3 * 3);
            return;
          }
          if (null == this.field_C) {
            if (this.field_B) {
              stackIn_40_0 = RadialSelectorWidget.field_H;
            } else {
              stackIn_40_0 = this.field_y[(this.field_E + this.field_m) % 12];
            }
            var7Lifetime1Lifetime1 = stackIn_40_0;
            if (param2 == 24 &&
              24 == param3) {
              var7Lifetime1Lifetime1.draw(param1, -param3 + param4);
              return;
            }
            var7Lifetime1Lifetime1.drawScaled(param1, -param3 + param4, 2 * param2, param3 * 3);
            return;
          }
          PlayerAnimationSprites.field_a[19][this.field_C.field_B >> MenuOverlay.field_c[17]].drawGrayModulatedScaled(param2 + param1, -param3 + param4, param2, 3 * param3, LevelCompleteEntrancePhase.field_f[this.field_C.field_u]);
          if (this.field_B) {
            stackIn_48_0 = RadialSelectorWidget.field_H;
          } else {
            stackIn_48_0 = this.field_y[(this.field_E + this.field_m) % 12];
          }
          var7Lifetime1Lifetime2 = stackIn_48_0;
          if (param2 == 24 &&
            24 == param3) {
            var7Lifetime1Lifetime2.draw(param1, -param3 + param4);
            return;
          }
          var7Lifetime1Lifetime2.drawScaled(param1, -param3 + param4, 2 * param2, param3 * 3);
          return;
        }
        if (param3 != 24) {
          if (this.field_z != null) {
            PlayerAnimationSprites.field_a[18][this.field_z.field_B >> MenuOverlay.field_c[16]].drawGrayModulatedScaled(param1, param4 - param3, param2, param3 * 3, LevelCompleteEntrancePhase.field_f[this.field_z.field_u]);
          }
          if (null != this.field_C) {
            PlayerAnimationSprites.field_a[19][this.field_C.field_B >> MenuOverlay.field_c[17]].drawGrayModulatedScaled(param2 + param1, -param3 + param4, param2, 3 * param3, LevelCompleteEntrancePhase.field_f[this.field_C.field_u]);
          }
          if (this.field_B) {
            stackIn_20_0 = RadialSelectorWidget.field_H;
          } else {
            stackIn_20_0 = this.field_y[(this.field_E + this.field_m) % 12];
          }
          var7Lifetime2 = stackIn_20_0;
          if (param2 == 24 &&
            24 == param3) {
            var7Lifetime2.draw(param1, -param3 + param4);
            return;
          }
          var7Lifetime2.drawScaled(param1, -param3 + param4, 2 * param2, param3 * 3);
          return;
        }
        if (null != this.field_z) {
          PlayerAnimationSprites.field_a[18][this.field_z.field_B >> MenuOverlay.field_c[16]].drawGrayModulated(param1, -param3 + param4, LevelCompleteEntrancePhase.field_f[this.field_z.field_u]);
          if (null != this.field_C) {
            PlayerAnimationSprites.field_a[19][this.field_C.field_B >> MenuOverlay.field_c[17]].drawGrayModulated(param1 + param2, param4 - param3, LevelCompleteEntrancePhase.field_f[this.field_C.field_u]);
          }
          if (this.field_B) {
            stackIn_60_0 = RadialSelectorWidget.field_H;
          } else {
            stackIn_60_0 = this.field_y[(this.field_E + this.field_m) % 12];
          }
          var7Lifetime3 = stackIn_60_0;
        } else {
          if (null == this.field_C) {
            if (this.field_B) {
              stackIn_69_0 = RadialSelectorWidget.field_H;
            } else {
              stackIn_69_0 = this.field_y[(this.field_E + this.field_m) % 12];
            }
            var7Lifetime3 = stackIn_69_0;
          } else {
            PlayerAnimationSprites.field_a[19][this.field_C.field_B >> MenuOverlay.field_c[17]].drawGrayModulated(param1 + param2, param4 - param3, LevelCompleteEntrancePhase.field_f[this.field_C.field_u]);
            if (this.field_B) {
              stackIn_77_0 = RadialSelectorWidget.field_H;
            } else {
              stackIn_77_0 = this.field_y[(this.field_E + this.field_m) % 12];
            }
            var7Lifetime3 = stackIn_77_0;
          }
        }
        if (param2 == 24 &&
          24 == param3) {
          var7Lifetime3.draw(param1, -param3 + param4);
          return;
        }
        var7Lifetime3.drawScaled(param1, -param3 + param4, 2 * param2, param3 * 3);
    }

    final static void updateBoardCameraTransitionDuration(int param0) {
        double var7 = 0.0;
        double var1 = StartupProgressState.field_c[0] / StartupProgressState.field_c[2] - ReflectionCheckAndCameraState.field_d[0] / ReflectionCheckAndCameraState.field_d[2];
        double var3 = -(ReflectionCheckAndCameraState.field_d[1] / ReflectionCheckAndCameraState.field_d[2]) + StartupProgressState.field_c[1] / StartupProgressState.field_c[2];
        double var5 = Math.log(StartupProgressState.field_c[2] / ReflectionCheckAndCameraState.field_d[2]) * 24.0;
        double var7Lifetime1;
        if (param0 == 22075) {
          var7 = Math.sqrt(var5 * var5 + (var3 * var3 + var1 * var1));
          MostCrystalsBonus.field_g = (int)(Math.sqrt(var7) * 12.0);
          return;
        }
        field_A = (int[]) null;
        var7Lifetime1 = Math.sqrt(var5 * var5 + (var3 * var3 + var1 * var1));
        MostCrystalsBonus.field_g = (int)(Math.sqrt(var7Lifetime1) * 12.0);
    }

    final void initializeOverlayForBoard(boolean param0, boolean param1) {
        if (param1) {
          return;
        }
        if (!param0) {
          Spider.updateBoardCameraTransitionDuration(-117);
          WidgetStateStyle.field_d = WidgetStateStyle.field_d + 1;
          return;
        }
        WidgetStateStyle.field_d = WidgetStateStyle.field_d + 1;
    }

    Spider(PuzzleTile param0, boolean param1) {
        super(param0);
        this.field_w = false;
        this.field_y = DisplayMode.field_h;
        this.field_B = false;
        this.field_z = null;
        this.field_C = null;
        try {
          this.field_B = param1 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "mi.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final PuzzleTile removeEntityFromTile(PuzzleTile[][] param0, int param1, PuzzleTile param2, int param3, int param4) {
        int var7_int = 0;
        PlayerLevelStatistics dupTemp$0 = null;
        PuzzleTile stackIn_16_0 = null;
        PuzzleTile stackIn_19_0 = null;
        PuzzleTile stackIn_23_0 = null;
        SparkBurstTileOverlay stackIn_27_0 = null;
        SparkBurstTileOverlay stackIn_29_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        SparkBurstTileOverlay var7 = null;
        int var8 = 0;
        OffsetEntityTile var9 = null;
        var8 = CrazyCrystals.field_B;
        try {
          if (null == ModalDialog.field_D) {
            WidgetStateStyle.field_d = WidgetStateStyle.field_d - 1;
            if (param2 != null) {
              var6_int = param2.getAttributedPlayerMask(false);
              for (var7_int = 0; var7_int < 3; var7_int++) {
                if ((var6_int & 1 << var7_int) != 0) {
                  dupTemp$0 = PlayerResultState.field_a[var7_int];
                  dupTemp$0.field_d = dupTemp$0.field_d + 1;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 5;
                  WeightedLruCache.field_a = WeightedLruCache.field_a + 2;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 2;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 5;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 4;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 4;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 2;
                  WeightedLruCache.field_a = WeightedLruCache.field_a + 2;
                  LoginMethodToken.field_g = LoginMethodToken.field_g + 400;
                  BallClearingBonus.field_j = BallClearingBonus.field_j + 500;
                  BallClearingBonus.field_j = BallClearingBonus.field_j + 20;
                  LoginMethodToken.field_g = LoginMethodToken.field_g + 20;
                  if (WidgetStateStyle.field_d == 0) {
                    ModalDialogHost.field_B = ModalDialogHost.field_B | 1 << var7_int;
                  }
                  ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
                  BallClearingBonus.field_j = BallClearingBonus.field_j - ArchiveNetworkClient.field_l;
                }
              }
              ModalDialogHost.field_B = ModalDialogHost.field_B | 8;
            }
          }
          if (!(param2 instanceof FallingTileEntity) &&
            !(param2 instanceof ExplosionTileOverlay)) {
            if (param3 != 11460) {
              stackIn_19_0 = (PuzzleTile) null;
              return stackIn_19_0;
            }
            SoundCache.field_h.accumulateSpatialSound(192, this.field_o * this.field_m + 12 * param4, 12 * param1 + this.field_s * this.field_m, 0, (byte) -111);
            if ((this.field_s | this.field_o) == 0) {
              stackIn_29_0 = new SparkBurstTileOverlay(this.field_l, 0, 0);
              return (PuzzleTile) ((Object) stackIn_29_0);
            }
            var9 = this.findOwnedOffsetTile(param1, param4, param0, 85);
            if (this.field_s > 0) {
              var9.field_l = (PuzzleTile) ((Object) new SparkBurstTileOverlay(var9.field_l, 0, -12 + this.field_m * this.field_s));
              stackIn_23_0 = this.field_l;
              return stackIn_23_0;
            }
            ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l + 1;
            LoginMethodToken.field_g = LoginMethodToken.field_g + ScrollArrowButton.field_j;
            var7 = new SparkBurstTileOverlay(this.field_l, this.field_m * this.field_o, this.field_s * this.field_m);
            if (this.field_s == 0) {
              var9.field_l = (PuzzleTile) ((Object) new OffsetSparkBurstOverlay(var9.field_l, var7, this.field_o, 0));
            }
            stackIn_27_0 = var7;
            return (PuzzleTile) ((Object) stackIn_27_0);
          }
          ClientErrorReporter.field_b.accumulateSpatialSound(256, this.field_o * this.field_m + 12 * param4, this.field_m * this.field_s + param1 * 12, 0, (byte) -111);
          stackIn_16_0 = this.field_l;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_32_0 = var6;
          stackIn_32_1 = new StringBuilder().append("mi.VA(");
          if (param0 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void setEntityBoardPosition(int param0, int param1, int param2) {
        this.field_u = param2;
        if (param1 != -5) {
          return;
        }
        this.field_t = param0;
    }

    final void updateRestingEntity(int param0, int param1, PuzzleTile[][] param2, int param3) {
        boolean stackIn_16_0 = false;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzleTile var5 = null;
        RuntimeException var5_ref = null;
        SpiderWebTile var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = CrazyCrystals.field_B;
        try {
          if (param0 != 1) {
            this.updateRestingEntity(126, -128, (PuzzleTile[][]) null, 20);
          }
          var5 = this.field_l;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var5 instanceof SpiderWebTile))) {
            stackIn_16_0 = var5 instanceof TileOverlay;
            if (stackIn_16_0) {
              var5 = ((TileOverlay) (var5)).field_l;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            var6 = (SpiderWebTile) (var5);
            if (var6.field_r) {
              LoginMethodToken.field_g = LoginMethodToken.field_g - ScrollArrowButton.field_j;
              ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l - 1;
              var7 = var6.field_u;
              var8 = var6.field_v;
              if (0 != (var8 | var7) &&
                param2[var8 + param1][var7 + param3].canEntityMoveIntoTile(16736352, param2, false, var8, param1, param3, (PositionedTileEntity) (this), var7)) {
                this.recordTileAttribution(1 << var6.field_w, true, var6.field_p);
                if (!this.field_w) {
                  this.field_l.recordTileAttribution(1 << var6.field_w, true, var6.field_p);
                  this.field_w = true;
                }
                this.beginEntityMove(param2, param1, false, var8, param3, var7);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_22_0 = var5_ref;
          stackIn_22_1 = new StringBuilder().append("mi.LA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param3).append(')').toString());
        }
    }

    final PuzzleTile onMovingEntityCollision(int param0, int param1, PuzzleTile[][] param2, int param3, int param4, int param5, PositionedTileEntity param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param6 instanceof PlayerTileEntity) {
            return (PuzzleTile) (this);
          }
          if (param3 != -31135) {
            this.updateRestingEntity(78, -21, (PuzzleTile[][]) null, 71);
          }
          WeightedLruCache.field_a = WeightedLruCache.field_a + 1;
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 2;
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 1;
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 2;
          stackIn_7_0 = this.replaceEntityAndClearMovementProxy(param4, param1, param6, 13, param2);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_10_0 = var8;
          stackIn_10_1 = new StringBuilder().append("mi.P(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    static {
        field_D = new SaveResultsAndMembershipSupport();
        field_v = 20;
    }
}
