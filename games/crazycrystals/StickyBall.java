/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class StickyBall extends PositionedTileEntity implements Cloneable {
    private int field_y;
    static int[] field_v;
    private int field_C;
    static String field_A;
    private int field_t;
    static int[][] field_z;
    private boolean field_B;
    private int field_w;
    private int field_x;
    static int[] field_u;

    private final RgbSprite getVerticalStickyBallSprite(int param0) {
        if (0 < this.field_t) {
          return RichTextWidget.field_C;
        }
        if (this.field_t < param0) {
          return StickyBallUpIndicator.field_a;
        }
        if (this.field_C > 0) {
          return BombClearingBonus.field_j;
        }
        return ScoreModifier.field_d;
    }

    public static void clearStaticReferences(boolean param0) {
        field_u = null;
        field_v = null;
        field_A = null;
        if (param0) {
          return;
        }
        field_z = (int[][]) null;
    }

    final PuzzleTile resolveEntityTileHazard(int param0, int param1, PuzzleTile[][] param2, int param3) {
        PuzzleTile stackIn_16_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzleTile var5 = null;
        RuntimeException var5_ref = null;
        HoleTile var6 = null;
        int var7 = 0;
        var7 = CrazyCrystals.field_B;
        try {
          var5 = this.field_l;
          while (true) {
            if (!(var5 instanceof HoleTile)) {
              if (var5 instanceof TileOverlay) {
                var5 = ((TileOverlay) (var5)).field_l;
                continue;
              }
              break;
            }
            var6 = (HoleTile) (var5);
            if (var6.field_j == null) {
              if (PlayerLevelStatistics.field_a &&
                PlayerExplosionAnimation.field_o == 4) {
                if (ServicePayloadRequest.field_f + 2 == param1 &&
                  12 + MostCrystalsBonus.field_i == param0) {
                  ProxyAuthenticationRequiredException.field_c = 1;
                }
                if (ServicePayloadRequest.field_f + 2 == param1 &&
                  MostCrystalsBonus.field_i + 27 == param0) {
                  ProxyAuthenticationRequiredException.field_c = 2;
                }
              }
              ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
              LoginMethodToken.field_g = LoginMethodToken.field_g + ArchiveNetworkClient.field_l;
              SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 256;
              SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 128;
              LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 256;
              WeightedLruCache.field_a = WeightedLruCache.field_a + 128;
              RememberedLoginMethod.field_a.accumulateSpatialSound(256, param1 * 12, 12 * param0, 0, (byte) -111);
              this.field_B = false;
              var6.field_j = (PositionedTileEntity) (this);
              stackIn_16_0 = this.removeEntityFromTile(param2, param0, (PuzzleTile) (this), 11460, param1);
              return stackIn_16_0;
            }
            break;
          }
          if (param3 < 120) {
            this.resolveEntityTileHazard(-51, 45, (PuzzleTile[][]) null, -88);
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_26_0 = var5_ref;
          stackIn_26_1 = new StringBuilder().append("cd.OA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(')').toString());
        }
    }

    final void readOverlayTileData(int param0, DataInputStream param1, int param2, byte param3, int param4) throws IOException {
        int var6_int = 0;
        int var7 = 0;
        try {
          var6_int = param1.readUnsignedByte();
          if (param3 >= -69) {
            this.field_w = 52;
          }
          this.field_t = DelayedIncomingPacket.field_h[3 & var6_int];
          this.field_C = ProgressDialog.field_S[3 & var6_int];
          var7 = (var6_int >> 1 & 2) - 1;
          this.field_y = var7 * -this.field_t;
          this.field_x = this.field_C * var7;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "cd.JC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void drawPositionedEntity(boolean param0, int param1, int param2, int param3, int param4, int param5) {
        if (this.field_B) {
          this.drawStickyBallRotatingMarkers(0.0, param3, 1, param2, param4, -72, param1);
        }
        if (param2 == 24 &&
          param3 == 24) {
          StickyBallSpriteState.field_b.draw(param1, -param3 + param4);
          if (param0) {
            this.getHorizontalStickyBallSprite(param5 - 4261).draw(param1, param4 - param3);
            this.getVerticalStickyBallSprite(0).draw(param1, param4 - param3);
          }
        } else {
          StickyBallSpriteState.field_b.drawScaled(param1, param4 - param3, param2 * 2, 3 * param3);
          if (param0) {
            this.getHorizontalStickyBallSprite(0).drawScaled(param1, -param3 + param4, 2 * param2, 3 * param3);
            this.getVerticalStickyBallSprite(param5 ^ 4261).drawScaled(param1, param4 - param3, 2 * param2, 3 * param3);
          }
        }
        if (param5 != 4261) {
          return;
        }
        if (this.field_B) {
          this.drawStickyBallRotatingMarkers(1.5707963267948966, param3, -1, param2, param4, -114, param1);
        }
    }

    final static void rasterizeHalfBlendedGradientTriangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9, int param10, int param11, int param12, int param13, int param14, int[] param15, int param16) {
        int var17_int = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = 0;
        int var30 = 0;
        int var31 = 0;
        int var32 = 0;
        int var33 = 0;
        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var42 = 0;
        RuntimeException stackIn_78_0 = null;
        StringBuilder stackIn_78_1 = null;
        String stackIn_79_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var17 = null;
        int var37 = 0;
        int var38 = 0;
        int var39 = 0;
        int var40 = 0;
        int var41 = 0;
        int var35Lifetime1;
        int var36Lifetime1;
        int var37Lifetime1;
        int var38Lifetime1;
        int var39Lifetime1;
        int var40Lifetime1;
        int var36Lifetime2;
        int var36Lifetime3;
        int var37Lifetime2;
        int var38Lifetime2;
        int var39Lifetime2;
        int var40Lifetime2;
        var42 = CrazyCrystals.field_B;
        try {
          if (0 <= param4 &&
            param2 < RasterViewport.field_b) {
            if (param0 < 0 &&
              param13 < 0 &&
              0 > param6) {
              return;
            }
            if (param0 >= RasterViewport.field_d &&
              RasterViewport.field_d <= param13 &&
              RasterViewport.field_d <= param6) {
              return;
            }
            if (param14 != 2) {
              StickyBall.resetArchiveConnectionRetryCounters((byte) -92);
            }
            var34 = param4 - param2;
            if (param2 == param8) {
              if (param2 == param4) {
                var24 = 0;
                var28 = 0;
                var17_int = param0 << 16;
                var31 = 0;
                var22 = param5;
                var29 = param7;
                var25 = param16;
                var30 = param3;
                var23 = 0;
                var19 = 0;
                var27 = 0;
                var20 = 0;
                var26 = param9;
                var21 = param10;
                var32 = 0;
                var18 = param13 << 16;
              } else {
                var35 = param4 - param8;
                if (param13 > param0) {
                  var29 = param7 << 16;
                  var20 = (param6 - param13 << 16) / var35;
                  var26 = param9 << 16;
                  var23 = (-param10 + param12 << 16) / var34;
                  var31 = (-param7 + param1 << 16) / var34;
                  var21 = param10 << 16;
                  var25 = param16 << 16;
                  var27 = (param11 - param16 << 16) / var34;
                  var22 = param5 << 16;
                  var19 = (-param0 + param6 << 16) / var34;
                  var30 = param3 << 16;
                  var18 = param13 << 16;
                  var17_int = param0 << 16;
                  var32 = (-param3 + param1 << 16) / var35;
                  var24 = (param12 - param5 << 16) / var35;
                  var28 = (param11 - param9 << 16) / var35;
                } else {
                  var24 = (-param10 + param12 << 16) / var34;
                  var29 = param3 << 16;
                  var26 = param16 << 16;
                  var32 = (-param7 + param1 << 16) / var34;
                  var17_int = param13 << 16;
                  var23 = (-param5 + param12 << 16) / var35;
                  var18 = param0 << 16;
                  var21 = param5 << 16;
                  var31 = (-param3 + param1 << 16) / var35;
                  var27 = (-param9 + param11 << 16) / var35;
                  var20 = (param6 - param0 << 16) / var34;
                  var19 = (param6 - param13 << 16) / var35;
                  var30 = param7 << 16;
                  var25 = param9 << 16;
                  var28 = (param11 - param16 << 16) / var34;
                  var22 = param10 << 16;
                }
              }
              if (param2 < 0) {
                param2 = Math.min(-param2, param8 - param2);
                var25 = var25 + var27 * param2;
                var22 = var22 + param2 * var24;
                var18 = var18 + param2 * var20;
                var29 = var29 + param2 * var31;
                var21 = var21 + var23 * param2;
                var30 = var30 + param2 * var32;
                var17_int = var17_int + var19 * param2;
                var26 = var26 + param2 * var28;
                param2 = 0;
              }
              var33 = 0;
            } else {
              var26 = param16 << 16;
              var25 = param16 << 16;
              var18 = param0 << 16;
              var17_int = param0 << 16;
              var30 = param7 << 16;
              var29 = param7 << 16;
              var22 = param10 << 16;
              var21 = param10 << 16;
              var35 = param8 - param2;
              var20 = (param6 - param0 << 16) / var34;
              var19 = (-param0 + param13 << 16) / var35;
              if (var20 <= var19) {
                var33 = 1;
                var32 = (-param7 + param3 << 16) / var35;
                var31 = (-param7 + param1 << 16) / var34;
                var28 = (-param16 + param9 << 16) / var35;
                var23 = (param12 - param10 << 16) / var34;
                var27 = (param11 - param16 << 16) / var34;
                var24 = (-param10 + param5 << 16) / var35;
                var36 = var19;
                var19 = var20;
                var20 = var36;
              } else {
                var33 = 0;
                var27 = (param9 - param16 << 16) / var35;
                var31 = (-param7 + param3 << 16) / var35;
                var32 = (param1 - param7 << 16) / var34;
                var23 = (-param10 + param5 << 16) / var35;
                var24 = (param12 - param10 << 16) / var34;
                var28 = (param11 - param16 << 16) / var34;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param2 < 0) {
                if (param8 < 0) {
                  param2 = param8 - param2;
                  var21 = var21 + var23 * param2;
                  var25 = var25 + param2 * var27;
                  var17_int = var17_int + var19 * param2;
                  var30 = var30 + var32 * param2;
                  var29 = var29 + param2 * var31;
                  var26 = var26 + var28 * param2;
                  var18 = var18 + var20 * param2;
                  var22 = var22 + param2 * var24;
                  param2 = param8;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  param2 = -param2;
                  var25 = var25 + param2 * var27;
                  var22 = var22 + param2 * var24;
                  var30 = var30 + var32 * param2;
                  var18 = var18 + param2 * var20;
                  var21 = var21 + var23 * param2;
                  var17_int = var17_int + var19 * param2;
                  var29 = var29 + var31 * param2;
                  var26 = var26 + param2 * var28;
                  param2 = 0;
                }
              }
              if (decompiledFrameRemainder0) {
                var36Lifetime2 = RasterViewport.field_a[param2];
                while (param2 < param8) {
                  var37 = var17_int >> 16;
                  if (var37 < RasterViewport.field_d) {
                    var38 = (var18 >> 16) - (var17_int >> 16);
                    if (var38 != 0) {
                      var39 = (var22 - var21) / var38;
                      var40 = (-var25 + var26) / var38;
                      var41 = (-var29 + var30) / var38;
                      if (var37 + var38 >= RasterViewport.field_d) {
                        var38 = -1 + RasterViewport.field_d - var37;
                      }
                      if (var37 < 0) {
                        ServicePayloadRequest.blendHalfRgbGradientSpan(-(var39 * var37) + var21, (byte) -52, param15, var40, -(var37 * var40) + var25, var41, var39, var29 - var41 * var37, var37 + var38, var36Lifetime2);
                      } else {
                        ServicePayloadRequest.blendHalfRgbGradientSpan(var21, (byte) -52, param15, var40, var25, var41, var39, var29, var38, var37 + var36Lifetime2);
                      }
                    } else {
                      if (var37 >= 0 &&
                        var37 < RasterViewport.field_d) {
                        ServicePayloadRequest.blendHalfRgbGradientSpan(var21, (byte) -52, param15, 0, var25, 0, 0, var29, var38, var37 + var36Lifetime2);
                      }
                    }
                  }
                  param2++;
                  if (RasterViewport.field_b <= param2) {
                    return;
                  }
                  var30 = var30 + var32;
                  var29 = var29 + var31;
                  var17_int = var17_int + var19;
                  var25 = var25 + var27;
                  var22 = var22 + var24;
                  var18 = var18 + var20;
                  var36Lifetime2 = var36Lifetime2 + SoftwareRasterizer.field_l;
                  var26 = var26 + var28;
                  var21 = var21 + var23;
                }
              }
              var36Lifetime3 = param4 - param8;
              if (var36Lifetime3 == 0) {
                var28 = 0;
                var20 = 0;
                var31 = 0;
                var19 = 0;
                var24 = 0;
                var32 = 0;
                var27 = 0;
                var23 = 0;
              } else {
                var37Lifetime2 = param6 << 16;
                var38Lifetime2 = param12 << 16;
                var39Lifetime2 = param11 << 16;
                if (var33 == 0) {
                  var29 = param3 << 16;
                  var21 = param5 << 16;
                  var17_int = param13 << 16;
                  var25 = param9 << 16;
                } else {
                  var30 = param3 << 16;
                  var18 = param13 << 16;
                  var26 = param9 << 16;
                  var22 = param5 << 16;
                }
                var40Lifetime2 = param1 << 16;
                var19 = (var37Lifetime2 - var17_int) / var36Lifetime3;
                var24 = (var38Lifetime2 - var22) / var36Lifetime3;
                var28 = (-var26 + var39Lifetime2) / var36Lifetime3;
                var32 = (var40Lifetime2 - var30) / var36Lifetime3;
                var31 = (-var29 + var40Lifetime2) / var36Lifetime3;
                var20 = (var37Lifetime2 - var18) / var36Lifetime3;
                var27 = (-var25 + var39Lifetime2) / var36Lifetime3;
                var23 = (-var21 + var38Lifetime2) / var36Lifetime3;
              }
            }
            if (param2 < 0) {
              param2 = -param2;
              var30 = var30 + var32 * param2;
              var17_int = var17_int + var19 * param2;
              var25 = var25 + var27 * param2;
              var18 = var18 + var20 * param2;
              var29 = var29 + param2 * var31;
              var21 = var21 + var23 * param2;
              var22 = var22 + var24 * param2;
              var26 = var26 + var28 * param2;
              param2 = 0;
            }
            var35Lifetime1 = RasterViewport.field_a[param2];
            while (param4 > param2) {
              var36Lifetime1 = var17_int >> 16;
              if (var36Lifetime1 < RasterViewport.field_d) {
                var37Lifetime1 = (var18 >> 16) - (var17_int >> 16);
                if (var37Lifetime1 == 0) {
                  if (var36Lifetime1 >= 0 &&
                    var36Lifetime1 < RasterViewport.field_d) {
                    ServicePayloadRequest.blendHalfRgbGradientSpan(var21, (byte) -52, param15, 0, var25, 0, 0, var29, var37Lifetime1, var35Lifetime1 + var36Lifetime1);
                  }
                } else {
                  var38Lifetime1 = (-var21 + var22) / var37Lifetime1;
                  var39Lifetime1 = (-var25 + var26) / var37Lifetime1;
                  var40Lifetime1 = (var30 - var29) / var37Lifetime1;
                  if (var36Lifetime1 + var37Lifetime1 >= RasterViewport.field_d) {
                    var37Lifetime1 = RasterViewport.field_d + (-var36Lifetime1 - 1);
                  }
                  if (var36Lifetime1 < 0) {
                    ServicePayloadRequest.blendHalfRgbGradientSpan(var21 - var36Lifetime1 * var38Lifetime1, (byte) -52, param15, var39Lifetime1, -(var39Lifetime1 * var36Lifetime1) + var25, var40Lifetime1, var38Lifetime1, -(var36Lifetime1 * var40Lifetime1) + var29, var37Lifetime1 + var36Lifetime1, var35Lifetime1);
                  } else {
                    ServicePayloadRequest.blendHalfRgbGradientSpan(var21, (byte) -52, param15, var39Lifetime1, var25, var40Lifetime1, var38Lifetime1, var29, var37Lifetime1, var35Lifetime1 + var36Lifetime1);
                  }
                }
              }
              param2++;
              if (RasterViewport.field_b <= param2) {
                return;
              }
              var30 = var30 + var32;
              var29 = var29 + var31;
              var21 = var21 + var23;
              var25 = var25 + var27;
              var35Lifetime1 = var35Lifetime1 + SoftwareRasterizer.field_l;
              var22 = var22 + var24;
              var26 = var26 + var28;
              var17_int = var17_int + var19;
              var18 = var18 + var20;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var17 = decompiledCaughtException;
          stackIn_78_0 = var17;
          stackIn_78_1 = new StringBuilder().append("cd.HC(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',').append(param11).append(',').append(param12).append(',').append(param13).append(',').append(param14).append(',');
          if (param15 == null) {
            stackIn_79_2 = "null";
          } else {
            stackIn_79_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_78_0), ((StringBuilder) (Object) stackIn_78_1).append(stackIn_79_2).append(',').append(param16).append(')').toString());
        }
    }

    final void initializeOverlayPosition(int param0, PuzzleTile[][] param1, int param2, int param3) {
        try {
          if (param0 != -35) {
            this.field_w = 37;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "cd.KC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static boolean isDecimalInteger(CharSequence param0, byte param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -92) {
            var3 = (CharSequence) null;
            StickyBall.isDecimalInteger((CharSequence) null, (byte) 47);
          }
          stackIn_3_0 = IndexedSpriteState.canParseIntInRadix(48, 10, param0, true);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("cd.IC(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean passesWebUpdatesToUnderlyingTile(int param0) {
        if (param0 != 0) {
          CharSequence var3 = (CharSequence) null;
          StickyBall.isDecimalInteger((CharSequence) null, (byte) 26);
          return false;
        }
        return false;
    }

    private final void drawStickyBallRotatingMarkers(double param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var10 = -110 % ((param5 - 47) / 56);
        int var9 = param3 + param6 << 4;
        int var11 = (param4 << 4) + (param1 << 3);
        double var12 = param0 + (double)(this.field_w + this.field_m) * 0.16534698176788384;
        int var14 = (int)(13.856406460551018 * (Math.sin(var12) * (double)param3));
        int var15 = (int)(13.856406460551018 * (Math.cos(var12) * (double)param1));
        int var16 = (this.field_x - this.field_y) * (this.field_C + this.field_t);
        SoftwareRasterizer.addRadialGlow(var9 - var14 * var16, var11 - var15 + (int)((double)param1 * 4.0) * param2, param3 << 1, 15, PuzzleTile.field_c);
        SoftwareRasterizer.addRadialGlow(var16 * var14 + var9, (int)(4.0 * (double)param1) * param2 + (var11 + var15), param3 << 1, 15, PuzzleTile.field_c);
    }

    final PuzzleTile removeEntityFromTile(PuzzleTile[][] param0, int param1, PuzzleTile param2, int param3, int param4) {
        int var7 = 0;
        PuzzleTile stackIn_14_0 = null;
        PuzzleTile stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var8 = 0;
        var8 = CrazyCrystals.field_B;
        try {
          if (ModalDialog.field_D == null) {
            BoundedRandomAccessFile.field_e = BoundedRandomAccessFile.field_e - 1;
            if (param2 != null) {
              var6_int = param2.getAttributedPlayerMask(false);
              for (var7 = 0; 3 > var7; var7++) {
                if (0 != (1 << var7 & var6_int)) {
                  PlayerResultState.field_a[var7].appendResultFlag(true, (byte) -125);
                  LoginMethodToken.field_g = LoginMethodToken.field_g + 250;
                  BallClearingBonus.field_j = BallClearingBonus.field_j + 300;
                  BallClearingBonus.field_j = BallClearingBonus.field_j - 50;
                  LoginMethodToken.field_g = LoginMethodToken.field_g - 50;
                  LoginMethodToken.field_g = LoginMethodToken.field_g - ArchiveNetworkClient.field_l;
                  ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
                  WeightedLruCache.field_a = WeightedLruCache.field_a - 1;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j - 1;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h - 1;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a - 2;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 40;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 20;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 40;
                  WeightedLruCache.field_a = WeightedLruCache.field_a + 20;
                  if (BoundedRandomAccessFile.field_e == 0) {
                    ProxyAuthenticationRequiredException.field_d = ProxyAuthenticationRequiredException.field_d | 1 << var7;
                  }
                }
              }
            }
          }
          if (param3 == 11460) {
            stackIn_16_0 = this.field_l;
            return stackIn_16_0;
          }
          stackIn_14_0 = (PuzzleTile) null;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("cd.VA(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_2_0 = null;
        TileInspectionEntry stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 23525) {
            stackIn_4_0 = PacketBuffer.getOrCreateTileHelpPanel(ScrollArrowButton.field_h, param1, new StickyBall(new FloorTile(-1), 0, 0, 0, 0), (byte) -83, MidiPcmStream.field_N);
            return stackIn_4_0;
          }
          stackIn_2_0 = (TileInspectionEntry) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("cd.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    private final RgbSprite getHorizontalStickyBallSprite(int param0) {
        if (this.field_x < 0) {
          return SecondaryIntrusiveHashTable.field_d;
        }
        if (this.field_x > 0) {
          return ProgressMessageDialog.field_eb;
        }
        if (param0 <= this.field_y) {
          return SocketConnector.field_b;
        }
        return GameConnectionStage.field_a;
    }

    final void initializeOverlayForBoard(boolean param0, boolean param1) {
        RgbSprite discarded$0 = null;
        if (!param0) {
          discarded$0 = this.getHorizontalStickyBallSprite(-72);
        }
        if (param1) {
          return;
        }
        BoundedRandomAccessFile.field_e = BoundedRandomAccessFile.field_e + 1;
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
          this.field_w = (this.field_w + 12) % 38;
          if (param4 != 17512) {
            this.field_B = true;
          }
          stackIn_3_0 = super.finishEntityMove(param0, param1, param2, param3, 17512, param5, param6);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("cd.I(");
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

    StickyBall(PuzzleTile param0, int param1, int param2, int param3, int param4) {
        super(param0);
        try {
          this.field_t = param1;
          this.field_y = param4;
          this.field_x = param3;
          this.field_C = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "cd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void resetArchiveConnectionRetryCounters(byte param0) {
        FieldValidationState.field_d.field_j = 0;
        FieldValidationState.field_d.field_p = 0;
        if (param0 > -29) {
          CharSequence var2 = (CharSequence) null;
          StickyBall.isDecimalInteger((CharSequence) null, (byte) 43);
        }
    }

    final OffsetEntityTile beginEntityMove(PuzzleTile[][] param0, int param1, boolean param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        OffsetEntityTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          StandardContentDialog.field_db.accumulateSpatialSound(64, param4 * 12, param1 * 12, 60, (byte) -111);
          if (param2) {
            this.resolveEntityTileHazard(22, 29, (PuzzleTile[][]) null, 20);
          }
          stackIn_3_0 = super.beginEntityMove(param0, param1, false, param3, param4, param5);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("cd.R(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void updateRestingEntity(int param0, int param1, PuzzleTile[][] param2, int param3) {
        int var7 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var8 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var5_intLifetime1;
        int var6Lifetime1;
        var8 = CrazyCrystals.field_B;
        try {
          this.field_B = false;
          var5_int = this.field_x;
          var6 = this.field_y;
          this.field_x = -this.field_t;
          this.field_y = -this.field_C;
          this.field_t = var5_int;
          this.field_C = var6;
          if (param0 != 1) {
            this.field_x = -119;
          }
          for (var7 = 0; 5 > var7; var7++) {
            if (param2[this.field_C + param1][param3 + this.field_t].canEntityMoveIntoTile(16736352, param2, false, this.field_C, param1, param3, (PositionedTileEntity) (this), this.field_t)) {
              this.field_B = true;
              this.beginEntityMove(param2, param1, false, this.field_C, param3, this.field_t);
              return;
            }
            BallClearingBonus.field_j = BallClearingBonus.field_j - ArchiveNetworkClient.field_l;
            ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
            this.copyTileAttribution((byte) 104, param2[this.field_C + param1][param3 + this.field_t]);
            var5_intLifetime1 = -this.field_x;
            var6Lifetime1 = -this.field_y;
            this.field_x = this.field_t;
            this.field_y = this.field_C;
            this.field_t = var5_intLifetime1;
            this.field_C = var6Lifetime1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("cd.LA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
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
          var5_int = 117 % ((-43 - param2) / 51);
          if ((this.field_o | this.field_s) != 0) {
            StandardContentDialog.field_db.accumulateSpatialSound(64, 12 * param3 + this.field_m * this.field_o, 12 * param1 + this.field_s * this.field_m, 60, (byte) -111);
          }
          stackIn_4_0 = super.updateTileOverlay(param0, param1, (byte) -109, param3);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("cd.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final int getEntitySupportFlags(boolean param0, int param1) {
        if (param1 != 0) {
          field_v = (int[]) null;
        }
        return 12;
    }

    static {
        field_A = "Mouse over an icon for details";
    }
}
