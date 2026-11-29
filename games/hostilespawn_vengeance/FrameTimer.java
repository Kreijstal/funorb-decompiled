/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class FrameTimer {
    static int[] field_c;
    static RgbSprite field_d;
    static String field_a;
    static int field_b;

    abstract int advanceTicks(byte param0, long param1);

    final static boolean canParseIntInRadix(boolean param0, int param1, int param2, CharSequence param3) {
        int var9 = 0;
        int stackIn_41_0 = 0;
        RuntimeException stackIn_44_0 = null;
        StringBuilder stackIn_44_1 = null;
        String stackIn_45_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        var12 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param1 >= 2 &&
            36 >= param1) {
            var4_int = 0;
            var5 = 0;
            var6 = 104 / ((16 - param2) / 50);
            var7 = 0;
            var8 = param3.length();
            for (var9 = 0; var9 < var8; var9++) {
              boolean decompiledFrameRemainder0 = true;
              var10 = param3.charAt(var9);
              if ((var9 == 0) &&
                (var10 == 45)) {
                var4_int = 1;
                decompiledFrameRemainder0 = false;
              }
              if ((decompiledFrameRemainder0) && (var9 != 0 || (43 != var10 ||
                !param0))) {
                if (48 <= var10 &&
                  57 >= var10) {
                  var10 -= 48;
                } else if (var10 >= 65 &&
                  var10 <= 90) {
                  var10 -= 55;
                } else if (var10 >= 97 &&
                  122 >= var10) {
                  var10 -= 87;
                } else {
                  return false;
                }
                if (var10 >= param1) {
                  return false;
                }
                if (var4_int != 0) {
                  var10 = -var10;
                }
                var11 = param1 * var7 + var10;
                if (var7 != var11 / param1) {
                  return false;
                }
                var7 = var11;
                var5 = 1;
              }
            }
            stackIn_41_0 = var5;
            return stackIn_41_0 != 0;
          }
          throw new IllegalArgumentException("" + param1);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_44_0 = var4;
          stackIn_44_1 = new StringBuilder().append("in.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_45_2 = "null";
          } else {
            stackIn_45_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_44_0), ((StringBuilder) (Object) stackIn_44_1).append(stackIn_45_2).append(')').toString());
        }
    }

    final static void drawTimedEffectFrame(int param0, WorldObject param1, int param2, int param3) {
        int var4_int = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          var4_int = param1.field_e / param0;
          if (var4_int >= 0 &&
            MissionMap.field_p.length > var4_int) {
            MissionMap.field_p[var4_int].drawRotatedAroundCenter(true, 128, (int)param1.field_c, param3, param2);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("in.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void advanceProjectileUntilContact(double param0, WorldObject param1, byte param2, int[] param3, int param4, double param5) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        SubtilePosition var9 = null;
        int var10 = 0;
        GridPoint var11 = null;
        var10 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param2 != 29) {
            return;
          }
          var11 = new GridPoint(param1.field_j);
          var9 = new SubtilePosition(param1.field_l);
          param1.field_e = 0;
          param3[param4] = 0;
          while (param1.field_e == 0) {
            param1.field_l.offsetAlongHeading(2, (byte) 94, param1.field_c);
            param1.normalizeGridCoordinates(8573);
            if (2 == param3[param1.field_j.getClampedTileIndex(-4)]) {
              param1.field_e = 1;
            }
            if (!param1.isWithinPickupReach(param0, param5, 29821)) {
              continue;
            }
            param1.field_i = 13;
            param1.field_e = 0;
            param1.field_j.copyCoordinatesFrom((byte) 46, var11);
            param1.field_l.copyFrom(var9, -28860);
            break;
          }
          param3[param4] = 3;
          if (param1.field_i != 13) {
            param1.field_i = -1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_14_0 = var8;
          stackIn_14_1 = new StringBuilder().append("in.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    abstract void resetTiming(boolean param0);

    abstract long getDelayMillis(byte param0);

    final int waitAndCountTicks(long param0, int param1) {
        if (param1 < 90) {
          field_a = (String) null;
        }
        long var4 = this.getDelayMillis((byte) -78);
        if (var4 > 0L) {
          InvasionMissionScript.sleepMillis(var4, (byte) -49);
        }
        return this.advanceTicks((byte) -125, param0);
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        int var1 = -86 % ((param0 + 24) / 52);
        field_d = null;
        field_c = null;
    }

    final static void drawWeaponsAndAmmoHud(boolean param0) {
        int var10 = 0;
        int stackIn_63_0 = 0;
        int stackIn_65_0;
        int stackIn_65_1;
        int stackIn_65_2;
        int stackIn_65_3;
        int stackIn_66_4;
        CoverageBitmapFont stackIn_85_0;
        String stackIn_85_1;
        int stackIn_85_2;
        int stackIn_85_3;
        int stackIn_86_4;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var8_ref_String = null;
        int var9 = 0;
        int var11 = 0;
        int var12 = 0;
        int var1_intLifetime1;
        int var1_intLifetime2;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        var12 = HostileSpawn.field_I ? 1 : 0;
        try {
          var4 = new String[8];
          var4[0] = RoutefindingAndMeshBuckets.field_b;
          var4[1] = Integer.toString(VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[1]]);
          var4[2] = Integer.toString((9 + VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[2]]) / 10);
          var4[3] = Integer.toString((VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[3]] + 49) / 50);
          var4[4] = Integer.toString((VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[4]] + 4) / 5);
          var4[5] = Integer.toString(VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[5]]);
          var4[6] = Integer.toString(VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[6]]);
          var4[7] = Integer.toString(VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[7]]);
          for (var1_int = 0; var1_int < 2; var1_int++) {
            var2 = 8;
            if (1 == var1_int) {
              var2 = 632 - TileLightingAndSpriteDecoding.field_g[0].field_u;
            }
            var3 = 8;
            var5 = VolumeRampingMidiPcmStream.field_U[var1_int];
            if (var5 >= 0) {
              var6 = 16772608;
              var7 = BreachMissionScript.field_r[var5];
              if (var7 >= 0 &&
                VolumeRampingMidiPcmStream.field_ib[var7] <= 0) {
                var6 = 16728128;
              }
              if (var1_int == 0) {
                GridPoint.field_c.draw(0, 0);
                WeightedObjectCache.drawShadedHudIcon(var2, -112, var5, var3 - 16, var6);
              } else {
                GridPoint.field_c.drawFlippedHorizontal(640 - GridPoint.field_c.field_z, 0);
                LogoMesh.drawMirroredHudIcon(var2, -16 + var3, 0, var5, var6);
              }
              if (var1_int != 0) {
                SoftwareRasterizer.setClip(515, 0, 640, 480);
                SoftwareRasterizer.resetClip();
              } else {
                SoftwareRasterizer.setClip(0, 0, 125, 480);
                SoftwareRasterizer.resetClip();
              }
              if (var7 != -1) {
                if (var1_int == 0) {
                  var2 = var2 + (8 + TileLightingAndSpriteDecoding.field_g[0].field_u);
                  OverlayMenuAndArchiveSetup.field_a[var7].draw(46, 5 + var3);
                } else {
                  if (var1_int == 1) {
                    var2 -= 24;
                    OverlayMenuAndArchiveSetup.field_a[var7].draw(562, 5 + var3);
                  }
                }
              }
              if (var5 >= 0) {
                var8_ref_String = var4[var5];
                if (0 <= var7 &&
                  VolumeRampingMidiPcmStream.field_ib[var7] <= 0) {
                  var8_ref_String = MusicPatch.field_p.toUpperCase();
                }
                if (var1_int != 0) {
                  if (var1_int == 1) {
                    var2 -= 24;
                    if (var5 == 0) {
                      ClientLookupTables.field_e.drawString(var8_ref_String, 572, 32 + var3, 16772608, 0);
                    } else {
                      MouseWheelInput.drawFixedAdvanceText(7, 42 + var3, var6, 0, var8_ref_String, ValidationStatusWidget.field_Z, 572);
                    }
                  }
                } else {
                  if (var5 == 0) {
                    ClientLookupTables.field_e.drawRightAligned(var8_ref_String, 68, var3 + 32, 16772608, 0);
                  } else {
                    HudTextAndScoreLookupSupport.drawRightAlignedFixedAdvanceText(7, var3 + 42, false, ValidationStatusWidget.field_Z, 68, var6, var8_ref_String);
                  }
                  var2 += 24;
                }
              }
            }
          }
          var5Lifetime1 = 150;
          var6Lifetime1 = 5;
          for (var1_intLifetime1 = 0; var1_intLifetime1 < VolumeRampingMidiPcmStream.field_Q.length; var1_intLifetime1++) {
            if (VolumeRampingMidiPcmStream.field_Q[var1_intLifetime1] &&
              BreachMissionScript.field_r[var1_intLifetime1] >= 0) {
            }
          }
          if (param0) {
            field_b = 104;
          }
          for (var1_intLifetime2 = 0; var1_intLifetime2 < 8; var1_intLifetime2++) {
            if (VolumeRampingMidiPcmStream.field_Q[var1_intLifetime2]) {
              if ((5 & ProxySocketFactory.field_m) == 0 &&
                MousePositionAndCp1252Input.field_c >= -7 + var5Lifetime1 &&
                MousePositionAndCp1252Input.field_c < LinkTextWidgetRenderer.field_j.field_z + var5Lifetime1 + 9 &&
                CachedArchiveSource.field_m < LinkTextWidgetRenderer.field_j.field_A + var6Lifetime1) {
                PendingIntegerArrayRequest.field_h = var1_intLifetime2;
              }
              var7Lifetime1 = 0;
              if (var1_intLifetime2 == PendingIntegerArrayRequest.field_h) {
                stackIn_63_0 = (0 == (ProxySocketFactory.field_m & 5)) ? 0 : 1;
                var7Lifetime1 = stackIn_63_0;
                stackIn_65_0 = var5Lifetime1 + 2;
                stackIn_65_1 = var6Lifetime1 + 2;
                stackIn_65_2 = -7 + LinkTextWidgetRenderer.field_j.field_z;
                stackIn_65_3 = LinkTextWidgetRenderer.field_j.field_A - 6;
                if (var7Lifetime1 != 0) {
                  stackIn_66_4 = 16776960;
                } else {
                  stackIn_66_4 = 8421504;
                }
                SoftwareRasterizer.fillRectangle(stackIn_65_0, stackIn_65_1, stackIn_65_2, stackIn_65_3, stackIn_66_4);
              }
              LinkTextWidgetRenderer.field_j.draw(var5Lifetime1, var6Lifetime1);
              if (var1_intLifetime2 > 0 &&
                VolumeRampingMidiPcmStream.field_ib[BreachMissionScript.field_r[var1_intLifetime2]] <= 0) {
                var8 = 0;
                for (var9 = 0; ShadedMeshRenderer.field_b[var1_intLifetime2].field_A > var9; var9 += 2) {
                  for (var10 = 0; ShadedMeshRenderer.field_b[var1_intLifetime2].field_z > var10; var10 += 2) {
                    var11 = ShadedMeshRenderer.field_b[var1_intLifetime2].field_D[var8 + var10];
                    var11 = (255 & var11 >> 16) / 4;
                    var11 = var11 * 262401;
                    SoftwareRasterizer.addPixel(4 + var10 / 2 + var5Lifetime1, var9 / 2 + var6Lifetime1, var11);
                  }
                  var8 = var8 + ShadedMeshRenderer.field_b[var1_intLifetime2].field_u * 2;
                }
              } else {
                ShadedMeshRenderer.field_b[var1_intLifetime2].drawScaledAdditive(var5Lifetime1 + 4, var6Lifetime1, ShadedMeshRenderer.field_b[var1_intLifetime2].field_z / 2, ShadedMeshRenderer.field_b[var1_intLifetime2].field_A / 2, 256);
              }
              if (VolumeRampingMidiPcmStream.field_cb[var1_intLifetime2]) {
                var8Lifetime1 = 12 + var5Lifetime1;
                var9Lifetime1 = var6Lifetime1 + 3;
                ClientLookupTables.field_e.drawCharacter('2', var8Lifetime1 - 1, var9Lifetime1, 65793);
                ClientLookupTables.field_e.drawCharacter('2', var8Lifetime1 + 1, var9Lifetime1, 65793);
                ClientLookupTables.field_e.drawCharacter('2', var8Lifetime1, -1 + var9Lifetime1, 65793);
                ClientLookupTables.field_e.drawCharacter('2', var8Lifetime1, 1 + var9Lifetime1, 65793);
                ClientLookupTables.field_e.drawCharacter('2', var8Lifetime1, var9Lifetime1, 16772608);
              }
              if (ByteArrayPoolSupport.field_i == var1_intLifetime2) {
                var7Lifetime1 = 1;
              }
              if (var7Lifetime1 != 0) {
                SoftwareRasterizer.fillRectangle(var5Lifetime1 + 24, var6Lifetime1 + 16, 9, 10, 16776960);
              }
              stackIn_85_0 = ValidationStatusWidget.field_Z;
              stackIn_85_1 = Integer.toString(1 + var1_intLifetime2);
              stackIn_85_2 = var5Lifetime1 + 29;
              stackIn_85_3 = var6Lifetime1 + 26;
              if (var7Lifetime1 != 0) {
                stackIn_86_4 = 0;
              } else {
                stackIn_86_4 = 16776960;
              }
              ((CoverageBitmapFont) (Object) stackIn_85_0).drawCentred(stackIn_85_1, stackIn_85_2, stackIn_85_3, stackIn_86_4, -1);
            }
            var5Lifetime1 += 46;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "in.F(" + param0 + ')');
        }
    }

    static {
        field_c = new int[8192];
        field_b = 838899712;
        field_a = "Loading fonts";
    }
}
