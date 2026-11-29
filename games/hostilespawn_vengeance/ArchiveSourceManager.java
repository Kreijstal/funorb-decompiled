/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveSourceManager {
    private NetworkArchiveRequest field_n;
    static AccountValidationError field_d;
    static PendingIntegerArrayRequest field_j;
    private DiskCacheWorker field_f;
    private ArchiveNetworkClient field_p;
    private java.math.BigInteger field_k;
    private CachedArchiveSource[] field_h;
    private PacketBuffer field_b;
    private java.math.BigInteger field_l;
    static String field_g;
    static int field_i;
    static String field_m;
    static AccountConnectionPhase field_c;
    static volatile int field_o;
    static int field_a;
    static String field_e;

    public static void clearArchiveSourceManagerStatics(int param0) {
        field_c = null;
        if (param0 >= -51) {
          String var2 = (String) null;
          ArchiveSourceManager.loadNamedIndexedSprites(true, (String) null, (ResourceArchive) null, (String) null);
        }
        field_m = null;
        field_g = null;
        field_e = null;
        field_d = null;
        field_j = null;
    }

    final void pollArchiveSources(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = HostileSpawn.field_I ? 1 : 0;
        if (null == this.field_h) {
          return;
        }
        for (var2 = 0; this.field_h.length > var2; var2++) {
          if (null != this.field_h[var2]) {
            this.field_h[var2].pollGroupPrefetches(40);
          }
        }
        if (param0 != -11) {
          return;
        }
        for (var2Lifetime1 = 0; this.field_h.length > var2Lifetime1; var2Lifetime1++) {
          if (this.field_h[var2Lifetime1] != null) {
            this.field_h[var2Lifetime1].pollBackgroundRequests(-1);
          }
        }
    }

    ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1) {
        this(param0, param1, (java.math.BigInteger) null, (java.math.BigInteger) null);
    }

    final static IndexedSprite[] loadNamedIndexedSprites(boolean param0, String param1, ResourceArchive param2, String param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        IndexedSprite[] stackIn_2_0 = null;
        IndexedSprite[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param2.getGroupIdByName((byte) -2, param1);
          if (!param0) {
            stackIn_2_0 = (IndexedSprite[]) null;
            return stackIn_2_0;
          }
          var5 = param2.getFileIdByName(var4_int, param3, -1);
          stackIn_4_0 = DialogMessagePane.loadIndexedSpriteFramesById(var4_int, (byte) 118, var5, param2);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("sg.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param3 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void advanceWorldEffects(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        GridPoint var2 = null;
        int var3 = 0;
        int[] var4 = null;
        int[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        SubtilePosition var9 = null;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        int var18 = 0;
        WorldObject var19 = null;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        WorldEntity var25 = null;
        int[] var26 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var31 = null;
        int[] var33 = null;
        var24 = HostileSpawn.field_I ? 1 : 0;
        try {
          var25 = TextHotspotBounds.field_m[0];
          var2 = var25.field_j;
          var3 = var2.getClampedTileIndex(-4);
          var29 = AccountSessionSnapshot.field_a.field_c;
          var26 = var29;
          var4 = var26;
          var33 = AccountSessionSnapshot.field_a.field_f;
          var31 = AccountSessionSnapshot.field_a.field_u;
          var28 = var31;
          var6 = var28;
          var29[var3] = 0;
          var7 = var2.field_e;
          var8 = var2.field_g;
          var9 = var25.field_l;
          var10 = var9.field_f;
          var12 = var9.field_a;
          var14 = (double)var7 + var10;
          var16 = (double)var8 + var12;
          for (var18 = 0; var18 < LoginPanelAndScoreState.field_c; var18++) {
            var19 = AlphaWidgetContainer.field_F[var18];
            var20 = var19.field_i;
            var21 = var19.field_j.field_e - var7;
            var22 = -var8 + var19.field_j.field_g;
            if (var21 < 0) {
              var21 = -var21;
            }
            if (0 > var22) {
              var22 = -var22;
            }
            regionExit1: {
              if ((30 < var21 ||
                var22 > 25) &&
                (var20 != 5 &&
                24 != var20)) {
                var19.field_i = -1;
              } else {
                var23 = var20;
                if (var23 != 20 &&
                  var23 != 0 &&
                  var23 != 18) {
                  if (var23 == 23) {
                    LockdownMissionScript.advanceProjectileThroughCollisionMap(var19, var3, var29, false);
                    break regionExit1;
                  }
                  if (32 != var23) {
                    switch (var23) {
                      case 9:
                        CursorNodeHashTable.advanceProjectileAgainstEntities(var29, var3, (byte) -128, var19);
                        break regionExit1;
                      case 1:
                        var19.normalizeGridCoordinates(8573);
                        var19.field_l.offsetAlongHeading(2, (byte) 94, var19.field_c);
                        var19.field_e = var19.field_e + 1;
                        if (var19.field_e <= 16) {
                          break regionExit1;
                        }
                        var19.field_i = -1;
                        break regionExit1;
                      case 2:
                        var19.field_e = var19.field_e + 1;
                        if (32 >= var19.field_e) {
                          break regionExit1;
                        }
                        var19.field_i = -1;
                        break regionExit1;
                      case 3:
                        var19.field_e = var19.field_e + 1;
                        if (var19.field_e <= 32) {
                          break regionExit1;
                        }
                        var19.field_i = -1;
                        break regionExit1;
                      case 21:
                        var19.normalizeGridCoordinates(8573);
                        var19.field_e = var19.field_e + 1;
                        if (var19.field_e <= 6) {
                          break regionExit1;
                        }
                        var19.field_i = -1;
                        break regionExit1;
                      case 6:
                      case 37:
                      case 8:
                      case 33:
                      case 12:
                      case 13:
                      case 14:
                      case 15:
                      case 16:
                      case 17:
                      case 30:
                      case 36:
                      default:
                        if (var23 != 4 &&
                          var23 != 28) {
                          if (var23 != 5 &&
                            var23 != 24) {
                            if (var23 == 6) {
                              var19.normalizeGridCoordinates(8573);
                              if (2 != var4[var19.field_j.getClampedTileIndex(-4)]) {
                                var19.field_l.offsetAlongHeading(1, (byte) 94, var19.field_c);
                              }
                              var19.field_e = var19.field_e + 1;
                              if (!(16 >= var19.field_e)) {
                                var19.field_i = -1;
                              }
                            } else {
                              if (var23 == 37) {
                                var19.field_l.field_f = var19.field_l.field_f - Math.sin(3.141592653589793 * var19.field_c / 128.0) * 0.05;
                                var19.field_l.field_a = var19.field_l.field_a - 0.05 * Math.cos(3.141592653589793 * var19.field_c / 128.0);
                                var19.normalizeGridCoordinates(8573);
                                if (2 > var4[var19.field_j.getClampedTileIndex(-4)]) {
                                  var19.field_l.offsetAlongHeading(1, (byte) 94, var19.field_c);
                                }
                                var19.field_e = var19.field_e + 1;
                                if (!(16 >= var19.field_e)) {
                                  var19.field_i = -1;
                                }
                              } else {
                                if (var23 != 7 &&
                                  var23 != 26) {
                                  if (var23 == 8) {
                                    if (var4[var19.field_j.getClampedTileIndex(-4)] != 2) {
                                      var19.field_l.offsetAlongHeading(var19.field_h, (byte) 94, var19.field_c);
                                    }
                                    var19.normalizeGridCoordinates(8573);
                                    var19.field_e = var19.field_e + 1;
                                    if (!(32 >= var19.field_e)) {
                                      var19.field_i = -1;
                                    }
                                  } else {
                                    if (var23 != 10 &&
                                      var23 != 25) {
                                      if (var23 != 11 &&
                                        var23 != 34) {
                                        switch (var23) {
                                          case 33:
                                            DraggableWidgetContainer.advanceEightTickEffect(var19, -2312);
                                            break regionExit1;
                                          case 12:
                                            var19.field_e = var19.field_e + 4;
                                            if (var19.field_e <= 128) {
                                              break regionExit1;
                                            }
                                            var19.field_i = -1;
                                            break regionExit1;
                                          case 13:
                                            AccountValidationAndPacketSupport.advanceProjectileWithImpactSparks((byte) -128, var14, var16, var19, var29, var25, var3);
                                            break regionExit1;
                                          case 14:
                                            MissionMusicFader.applyCloseRangeImpact(var19, var25, (byte) 110, var16, var14);
                                            break regionExit1;
                                          case 15:
                                            FrameTimer.advanceProjectileUntilContact(var14, var19, (byte) 29, var29, var3, var16);
                                            break regionExit1;
                                          case 16:
                                            DelayedPacket.advanceProjectileAndMarkImpact(var19, (byte) -116, var33, var3, var29, var31);
                                            break regionExit1;
                                          case 17:
                                            var6[var19.field_j.getClampedTileIndex(-4)] = 100;
                                            ProjectileUpdateSupport.advanceShortLivedProjectile(var19, true, var20, var29);
                                            break regionExit1;
                                          case 30:
                                            var6[var19.field_j.getClampedTileIndex(-4)] = 100;
                                            ProjectileUpdateSupport.advanceShortLivedProjectile(var19, true, var20, var29);
                                            break regionExit1;
                                          case 36:
                                          default:
                                            if (var23 != 19 &&
                                              var23 != 29) {
                                              if (var23 != 22 &&
                                                var23 != 27) {
                                                if (var23 != 31 &&
                                                  var23 != 35) {
                                                  if ((var23 == 36)) {
                                                    MusicPatch.advanceTimedWorldObject(var19, (byte) 70);
                                                  }
                                                } else {
                                                  MissionCheckpointState.updateAreaBlastEffect(var19, var29, -14808);
                                                }
                                              } else {
                                                OverlayMenuAndArchiveSetup.advanceTimedExplosive(false, var19, var29);
                                              }
                                              break regionExit1;
                                            }
                                            WeightedCacheEntry.advanceHeavyProjectile(var29, var3, 0, var19);
                                            break regionExit1;
                                        }
                                      }
                                      DequeWidgetContainer.updateShortLivedDamageEffect(var19, -127);
                                    } else {
                                      DualLinkDeque.advanceProjectileWithCloseRangeDamage(var16, var29, var19, var3, var20, var14, false);
                                    }
                                  }
                                } else {
                                  GameCanvas.advanceContactDamageProjectile(var3, -11112, var29, var19);
                                }
                              }
                            }
                          } else {
                            AsyncUrlDownload.applyProjectileBurstDamage(var3, var19, var29, 1);
                          }
                          break regionExit1;
                        }
                        ReflectionCheckRequest.advanceProjectileAndResolveImpact((byte) 78, var19, var3, var20, var29);
                        break regionExit1;
                    }
                  }
                }
                LockdownMissionScript.advanceProjectileThroughCollisionMap(var19, var3, var29, false);
              }
            }
          }
          for (var18 = -1 + LoginPanelAndScoreState.field_c; var18 >= 0; var18--) {
            if (-1 == AlphaWidgetContainer.field_F[var18].field_i) {
              LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c - 1;
              AlphaWidgetContainer.field_F[var18].field_c = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c;
              AlphaWidgetContainer.field_F[var18].field_l.copyFrom(AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l, -28860);
              AlphaWidgetContainer.field_F[var18].field_j.copyCoordinatesFrom((byte) 46, AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j);
              AlphaWidgetContainer.field_F[var18].field_h = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h;
              AlphaWidgetContainer.field_F[var18].field_e = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e;
              AlphaWidgetContainer.field_F[var18].field_i = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i;
            }
          }
          if (!param0) {
            ArchiveSourceManager.isAllowedAccountNameCharacter('ￂ', true);
          }
          var29[var3] = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "sg.B(" + param0 + ')');
        }
    }

    final boolean loadMasterIndex(int param0) {
        int var7 = 0;
        int var3;
        byte[] var4;
        byte[] var5;
        java.math.BigInteger var7_ref_java_math_BigInteger;
        int var8;
        PacketBuffer var10;
        byte[] var11;
        java.math.BigInteger var12;
        byte[] var13;
        byte[] var15;
        var8 = HostileSpawn.field_I ? 1 : 0;
        if (this.field_b != null) {
          return true;
        }
        if (this.field_n == null) {
          if (this.field_p.isPriorityQueueFull(20)) {
            return false;
          }
          this.field_n = this.field_p.enqueueRequest((byte) 0, 255, 255, -18986, true);
        }
        if (this.field_n.field_v) {
          return false;
        }
        if (param0 != -26720) {
          return true;
        }
        var10 = new PacketBuffer(this.field_n.getData((byte) 127));
        var10.field_i = 5;
        var3 = var10.readUnsignedByte(32270);
        var10.field_i = var10.field_i + var3 * 72;
        var13 = new byte[var10.field_n.length - var10.field_i];
        var11 = var13;
        var4 = var11;
        var10.readBytes(var13.length, 0, var13, param0 + 8539);
        if (this.field_k != null &&
          null != this.field_l) {
          var12 = new java.math.BigInteger(var13);
          var7_ref_java_math_BigInteger = var12.modPow(this.field_k, this.field_l);
          var5 = var7_ref_java_math_BigInteger.toByteArray();
        } else {
          var5 = var4;
        }
        if (65 != var5.length) {
          throw new RuntimeException();
        }
        var15 = AgeValidator.whirlpoolDigest(var10.field_n, 5, 113, -5 + (var10.field_i - var13.length));
        for (var7 = 0; 64 > var7; var7++) {
          if (var5[1 + var7] != var15[var7]) {
            throw new RuntimeException();
          }
        }
        this.field_b = var10;
        this.field_h = new CachedArchiveSource[var3];
        return true;
    }

    final CachedArchiveSource getOrCreateArchiveSource(boolean param0, int param1, SectorCacheStore param2, SectorCacheStore param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        CachedArchiveSource var9 = null;
        byte[] var13 = null;
        CachedArchiveSource stackIn_9_0 = null;
        CachedArchiveSource stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == this.field_b) {
            throw new RuntimeException();
          }
          if (param1 >= 0 &&
            this.field_h.length > param1) {
            if (this.field_h[param1] != null) {
              stackIn_9_0 = this.field_h[param1];
              return stackIn_9_0;
            }
            this.field_b.field_i = 6 + param1 * 72;
            var6_int = this.field_b.readInt(8195);
            var7 = this.field_b.readInt(8195);
            var13 = new byte[64];
            this.field_b.readBytes(64, param4, var13, -18181);
            var9 = new CachedArchiveSource(param1, param3, param2, this.field_p, this.field_f, var6_int, var13, var7, param0);
            this.field_h[param1] = var9;
            stackIn_11_0 = var9;
            return stackIn_11_0;
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("sg.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param4).append(')').toString());
        }
    }

    final static String getCurrentRankTitle(int param0) {
        if (param0 != 24) {
          ArchiveSourceManager.isAllowedAccountNameCharacter('ﾊ', false);
        }
        return InvalidFieldStatusAndEffectRendering.field_c[IntrusiveDequeCursor.getPlayerRankIndex(-97)];
    }

    final static boolean isAllowedAccountNameCharacter(char param0, boolean param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        char[] var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (Character.isISOControl(param0)) {
            return false;
          }
          if (LabeledCheckboxRenderer.isAsciiLetterOrDigit(param1, param0)) {
            return true;
          }
          var6 = PlanetsideMissionScript.field_g;
          var2 = var6;
          var3 = 0;
          while (var3 < var6.length) {
            var4 = var6[var3];
            if (~param0 != ~var4) {
              var3++;
              continue;
            }
            return true;
          }
          var2Lifetime1 = ReflectionCheckPacketReader.field_g;
          for (var3Lifetime1 = 0; var3Lifetime1 < var2Lifetime1.length; var3Lifetime1++) {
            var4Lifetime1 = var2Lifetime1[var3Lifetime1];
            if (param0 == var4Lifetime1) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2_ref), "sg.G(" + param0 + ',' + param1 + ')');
        }
    }

    private ArchiveSourceManager(ArchiveNetworkClient param0, DiskCacheWorker param1, java.math.BigInteger param2, java.math.BigInteger param3) {
        try {
          this.field_p = param0;
          this.field_f = param1;
          this.field_k = param2;
          this.field_l = param3;
          if (!this.field_p.isPriorityQueueFull(20)) {
            this.field_n = this.field_p.enqueueRequest((byte) 0, 255, 255, -18986, true);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "sg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = "Unfortunately we are unable to create an account for you at this time.";
        field_d = new AccountValidationError();
        field_m = "PER MONTH";
        field_o = 0;
        field_a = 0;
        field_c = new AccountConnectionPhase();
        field_e = "Click";
    }
}
