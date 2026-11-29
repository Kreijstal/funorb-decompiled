/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelObject extends LevelEntity {
    static MonochromeCacheRow field_l;
    int field_r;
    private int field_o;
    private int field_j;
    private ShadowCasterShape field_q;
    static IntrusiveDeque field_p;
    LevelObject field_t;
    private int field_k;
    static String field_s;
    static int field_n;
    private int field_m;
    static int field_u;

    final static ScaledLine readScaledLineShape(PacketBuffer param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        ScaledLine stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -118 / ((12 - param1) / 49);
          stackIn_1_0 = new ScaledLine(param0.readShort(65536), param0.readShort(65536), param0.readShort(65536), param0.readShort(65536), param0.readUnsignedMedium((byte) 62), param0.readUnsignedByte((byte) -101));
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("tl.E(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    LevelObject(int param0, int param1, int param2, int param3, int param4) {
        super((double)param0, (double)param1, (double)param2);
        this.field_j = param2;
        this.field_r = param3;
        this.field_o = param1;
        this.field_m = param0;
        this.field_k = param4;
    }

    final boolean isMovingRepulsionObject(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 25468) {
          return false;
        }
        stackIn_6_0 = (7 == this.field_r) && (0 != this.field_k);
        return stackIn_6_0;
    }

    public static void resetStaticState(byte param0) {
        field_s = null;
        field_l = null;
        if (param0 >= -95) {
          field_u = -20;
        }
        field_p = null;
    }

    final ShadowCasterShape createShadowCasterShape(byte param0) {
        if (param0 > -24) {
          this.field_t = (LevelObject) null;
        }
        return (ShadowCasterShape) ((Object) new SphericalShadowCaster(this.field_g[0], this.field_g[1], this.field_g[2], (double)this.getHorizontalBoundingRadius(-109)));
    }

    final Model getObjectModel(int param0) {
        int var5 = 0;
        Model var2;
        int var3;
        int var4;
        int var6;
        Model var7;
        Model var8;
        Model var9;
        Model var10;
        int var3Lifetime1;
        int var4Lifetime1;
        Model var2Lifetime1;
        var6 = Torquing.field_u;
        if (this.field_r != 2) {
          if (this.field_r != 1) {
            if (param0 != -2) {
              return (Model) null;
            }
            return MouseWheelInput.field_c[this.field_r];
          }
          var2 = (Model) (MenuBackdropState.field_e.findByKey((long)this.field_k, (byte) 94));
          if (var2 == null) {
            var8 = new Model(MouseWheelInput.field_c[this.field_r], true, false, true, true);
            var10 = var8;
            var2 = var10;
            if (this.field_k > 100) {
              if (this.field_k > 250) {
                if (this.field_k <= 500) {
                  var3 = 107;
                } else {
                  var3 = 12256;
                }
              } else {
                var3 = 3800;
              }
            } else {
              var3 = 127;
            }
            for (var4 = var10.field_l.faceCount - 1; var4 >= 0; var4--) {
              if (var8.field_l.field_m[var4] == 127) {
                var8.field_l.field_m[var4] = (short)var3;
              }
            }
            MenuBackdropState.field_e.put(false, (long)this.field_k, var10);
          }
          return var2;
        }
        var2Lifetime1 = (Model) (RankingRequest.field_k.findByKey((long)this.field_k, (byte) 117));
        if (var2Lifetime1 == null) {
          var7 = new Model(MouseWheelInput.field_c[this.field_r], true, false, true, true);
          var9 = var7;
          var2Lifetime1 = var9;
          if (this.field_k > 5) {
            if (this.field_k > 10) {
              if (this.field_k > 15) {
                if (this.field_k <= 20) {
                  var4Lifetime1 = 1023;
                  var3Lifetime1 = 0;
                } else {
                  if (25 >= this.field_k) {
                    var3Lifetime1 = 44032;
                    var4Lifetime1 = 1023;
                  } else {
                    if (this.field_k <= 30) {
                      var3Lifetime1 = 21504;
                      var4Lifetime1 = 1023;
                    } else {
                      var4Lifetime1 = 1023;
                      var3Lifetime1 = 11264;
                    }
                  }
                }
              } else {
                var3Lifetime1 = 5120;
                var4Lifetime1 = 1023;
              }
            } else {
              var3Lifetime1 = 96;
              var4Lifetime1 = 0;
            }
          } else {
            var4Lifetime1 = 0;
            var3Lifetime1 = 32;
          }
          for (var5 = var9.field_l.faceCount - 1; var5 >= 0; var5--) {
            if (var7.field_l.field_m[var5] != 127) {
              var9.field_l.field_m[var5] = (short)UiWidget.intOr(FixedPointTrigSupport.bitwiseAnd((int) var7.field_l.field_m[var5], var4Lifetime1), var3Lifetime1);
            }
          }
          RankingRequest.field_k.put(false, (long)this.field_k, var9);
        }
        return var2Lifetime1;
    }

    final static IntArrayReadRequest queueIntArrayRead(int param0, int param1, int param2, int param3) {
        if (param3 != 0) {
          LevelObject.queueIntArrayRead(44, -118, 22, -115);
        }
        IntArrayReadRequest var4 = new IntArrayReadRequest();
        var4.field_k = new int[param2];
        var4.field_m = param1;
        LevelProgressRequestState.field_s.addFirst((byte) 54, var4);
        RadialSelectorWidget.sendLevelProgressQuery(var4, (byte) 119, param0);
        return var4;
    }

    final void applyContactEffect(LevelRun param0, int param1) {
        IntrusiveDeque stackIn_43_0;
        int stackIn_43_1;
        FloatingLevelText stackIn_43_2;
        FloatingLevelText stackIn_43_3;
        String stackIn_43_4;
        int stackIn_43_5;
        int stackIn_43_6;
        FloatingLevelText stackIn_44_2;
        FloatingLevelText stackIn_44_3;
        int stackIn_44_7;
        IntrusiveDeque stackIn_47_0;
        int stackIn_47_1;
        FloatingLevelText stackIn_47_2;
        FloatingLevelText stackIn_47_3;
        String stackIn_47_4;
        int stackIn_47_5;
        int stackIn_47_6;
        FloatingLevelText stackIn_48_2;
        FloatingLevelText stackIn_48_3;
        int stackIn_48_7;
        RuntimeException stackIn_59_0 = null;
        StringBuilder stackIn_59_1 = null;
        String stackIn_60_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        int[] var13 = null;
        var10 = Torquing.field_u;
        try {
          if (param1 != 19) {
            return;
          }
          var13 = ProxySocketConnector.field_i;
          var12 = var13;
          var11 = var12;
          var3 = var11;
          var4 = (-var13[2] + this.field_j) * var13[5] + var13[3] * (-var13[0] + this.field_m) + (-var13[1] + this.field_o) * var13[4] >> 16;
          var5 = (this.field_j - var13[2]) * var13[8] + ((-var13[1] + this.field_o) * var13[7] + var13[6] * (this.field_m - var13[0])) >> 16;
          var6 = var13[9] * (-var13[0] + this.field_m) + var13[10] * (this.field_o - var13[1]) + var13[11] * (this.field_j - var13[2]) >> 16;
          var7 = (var4 << 9) / var6 + TriangleRasterizer.field_g;
          var8 = (var5 << 9) / var6 + TriangleRasterizer.field_b;
          var9 = this.field_r;
          if (0 == var9) {
            param0.completeLevelRun(param1 ^ 111);
            DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[18]);
            ResourceArchive.field_k[11].setLooping(false);
            SingleChildWidgetContainer.restartMusicWithPlayer(ResourceArchive.field_k[11], 0);
          } else {
            if (var9 != 1) {
              if (var9 == 2) {
                param0.addLevelTime((byte) 122, 1000 * this.field_k);
                stackIn_47_0 = param0.field_e;
                stackIn_47_1 = 54;
                stackIn_47_2 = null;
                stackIn_47_3 = null;
                stackIn_47_4 = NormalMapTextureOperation.formatRoundedUpMinutesAndSeconds(this.field_k * 1000, (byte) 21);
                stackIn_47_5 = var7;
                stackIn_47_6 = var8;
                if (this.field_k >= 30) {
                  stackIn_48_2 = null;
                  stackIn_48_3 = null;
                  stackIn_48_7 = 2;
                } else {
                  stackIn_48_2 = null;
                  stackIn_48_3 = null;
                  stackIn_48_7 = 3;
                }
                ((IntrusiveDeque) (Object) stackIn_47_0).addFirst((byte) stackIn_47_1, new FloatingLevelText(stackIn_47_4, stackIn_47_5, stackIn_47_6, stackIn_48_7));
                DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[7]);
              } else {
                if (var9 == 4) {
                  param0.enableSpikes((byte) 122);
                  param0.field_e.addFirst((byte) 54, new FloatingLevelText(MeshScalingSupport.field_b, var7, var8, 3));
                  DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[9]);
                } else {
                  if (var9 == 5) {
                    param0.startLevelRotation((byte) 121);
                    DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[8]);
                    DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[27]);
                  } else {
                    if (var9 != 7) {
                      if (var9 != 6) {
                        if (var9 == 8) {
                          param0.incrementRepulsionCharges(0);
                          param0.field_e.addFirst((byte) 54, new FloatingLevelText(UnderlinedTextRenderer.field_i, var7, var8, 3));
                          DisplayNameSelectionPanel.playGameSound(param1 + 81, DisplayNameSelectionPanel.field_F[18]);
                        } else {
                          if (9 != var9 &&
                            var9 != 10 &&
                            var9 != 11 &&
                            var9 != 12 &&
                            var9 != 13 &&
                            var9 != 14 &&
                            var9 != 15) {
                            if (var9 == 16) {
                              param0.field_e.addFirst((byte) 54, new FloatingLevelText(Integer.toString(1000), var7, var8, 2));
                              param0.addRunScore((byte) 124, 1000);
                              param0.markOrbCollected(-9 + this.field_r, -73);
                              return;
                            }
                            if (var9 != 17 &&
                              18 != var9 &&
                              var9 != 19 &&
                              var9 != 21 &&
                              var9 != 20 &&
                              var9 != 22 &&
                              var9 != 23 &&
                              var9 != 24) {
                              return;
                            }
                            param0.addRunScore((byte) 113, 1000);
                            param0.field_e.addFirst((byte) 54, new FloatingLevelText(ScrollingCircleRenderer.field_c, var7, var8, 3));
                            param0.setPlayerModel((byte) -68, MouseWheelInput.field_c[this.field_r], 1092, 72);
                            param0.field_i = MouseWheelInput.field_c[this.field_r];
                            param0.field_z = param0.field_z | 1 << param0.field_d.id;
                            ResourceArchive.field_k[10].resetWhileDetached();
                            SingleChildWidgetContainer.restartMusicWithPlayer(ResourceArchive.field_k[10], 0);
                            return;
                          }
                          param0.field_e.addFirst((byte) 54, new FloatingLevelText(Integer.toString(1000), var7, var8, 2));
                          param0.addRunScore((byte) 124, 1000);
                          param0.markOrbCollected(-9 + this.field_r, -73);
                        }
                      } else {
                        param0.enableGyroBrake(-7045);
                        param0.field_e.addFirst((byte) 54, new FloatingLevelText(InvertTextureOperation.field_u, var7, var8, 3));
                        DisplayNameSelectionPanel.playGameSound(param1 ^ 119, DisplayNameSelectionPanel.field_F[19]);
                        DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[10]);
                      }
                    } else {
                      param0.applyObjectRepulsion(this.field_c, this.field_g[1], this.field_g[0], this.field_h, this.field_g[2], 0);
                      DisplayNameSelectionPanel.playGameSound(param1 + 81, DisplayNameSelectionPanel.field_F[13]);
                    }
                  }
                }
              }
            } else {
              param0.addRunScore((byte) 98, this.field_k);
              stackIn_43_0 = param0.field_e;
              stackIn_43_1 = 54;
              stackIn_43_2 = null;
              stackIn_43_3 = null;
              stackIn_43_4 = Integer.toString(this.field_k);
              stackIn_43_5 = var7;
              stackIn_43_6 = var8;
              if (this.field_k < 500) {
                stackIn_44_2 = null;
                stackIn_44_3 = null;
                stackIn_44_7 = 3;
              } else {
                stackIn_44_2 = null;
                stackIn_44_3 = null;
                stackIn_44_7 = 2;
              }
              ((IntrusiveDeque) (Object) stackIn_43_0).addFirst((byte) stackIn_43_1, new FloatingLevelText(stackIn_43_4, stackIn_43_5, stackIn_43_6, stackIn_44_7));
              DisplayNameSelectionPanel.playGameSound(param1 + 81, DisplayNameSelectionPanel.field_F[19]);
              DisplayNameSelectionPanel.playGameSound(100, DisplayNameSelectionPanel.field_F[6]);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_59_0 = var3_ref;
          stackIn_59_1 = new StringBuilder().append("tl.F(");
          if (param0 == null) {
            stackIn_60_2 = "null";
          } else {
            stackIn_60_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_59_0), ((StringBuilder) (Object) stackIn_59_1).append(stackIn_60_2).append(',').append(param1).append(')').toString());
        }
    }

    final boolean overlapsPlayerSphere(int param0, double[] param1) {
        double var3_double = 0.0;
        RuntimeException var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_double = VectorMath3D.distanceBetweenPoints(param1, param0, this.field_g, 0) - 30.0;
          stackIn_3_0 = !(!((double)this.getHorizontalBoundingRadius(param0 ^ -127) > var3_double));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("tl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    private final int getHorizontalBoundingRadius(int param0) {
        int var5 = 0;
        int var2;
        MeshGeometry var3;
        int var4;
        int var6;
        int var7;
        int var8;
        int var9;
        var9 = Torquing.field_u;
        var2 = -108 % ((-61 - param0) / 36);
        if (0 == WeightedLruCache.field_e[this.field_r]) {
          var3 = this.getObjectModel(-2).field_l;
          var4 = 0;
          for (var5 = 0; var3.field_f > var5; var5++) {
            var6 = var3.field_M[var5];
            var7 = var3.field_E[var5];
            var8 = var7 * var7 + var6 * var6;
            if (var4 < var8) {
              var4 = var8;
            }
          }
          WeightedLruCache.field_e[this.field_r] = (int)(0.99 + Math.sqrt((double)var4));
        }
        return WeightedLruCache.field_e[this.field_r];
    }

    final double stepObjectMotion(int param0, double param1) {
        if (param0 != 0) {
          this.getObjectModel(-97);
        }
        if (this.isMovingRepulsionObject(25468)) {
          this.field_g = LevelPhysicsIntegrator.integrateRollingPose(param1, ShapeRasterState.field_h, false, param0 - 6076, false, false, 30.0, 0.0, this.field_a, this.field_g, ShapeRasterState.field_h);
          this.updateMeshTransformFromPose(0);
          this.field_h.updateTransformedMeshVertices(this.getObjectModel(-2), this.field_f);
        }
        return VectorMath3D.dotProduct3(this.field_g, 0, IntrusiveDequeCursor.field_d, 0);
    }

    final void resetToLevelPlacement(byte param0) {
        this.field_g = new double[13];
        this.field_g[2] = (double)this.field_j;
        this.field_g[1] = (double)this.field_o;
        this.field_g[6] = 1.0;
        this.field_g[0] = (double)this.field_m;
        if (param0 >= -77) {
          return;
        }
        if (3 != this.field_r && (this.field_r < 25 ||
          this.field_r > 31)) {
          LoginMethod.resolveInitialTerrainPenetration(this.field_a, 0.08, this.field_g, 16777215, 30.0);
        }
        this.updateMeshTransformFromPose(0);
        this.field_d = null;
        if (null != this.field_q) {
          this.field_d = this.field_q;
        } else {
          this.refreshShadowCasterShape(1);
          this.field_q = this.field_d;
        }
    }

    static {
        field_l = new MonochromeCacheRow(0, 0);
        field_s = "Orb points: <%0>";
        field_p = new IntrusiveDeque();
    }
}
