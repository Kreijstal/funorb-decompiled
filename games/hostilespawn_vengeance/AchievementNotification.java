/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementNotification extends IntrusiveNode {
    static RgbSprite field_l;
    static LoginCredentials field_i;
    int field_h;
    static RgbSprite field_j;
    static String[] field_k;

    final static boolean selectWeaponForSlot(int param0, int param1, int param2) {
        int var3;
        int var4;
        var3 = 34 / ((-75 - param0) / 51);
        if (VolumeRampingMidiPcmStream.field_U[param1] == param2) {
          return false;
        }
        if (!VolumeRampingMidiPcmStream.field_Q[param2]) {
          return false;
        }
        if (VolumeRampingMidiPcmStream.field_U[param1] == 3 &&
          CheckboxWidgetRenderer.queuePendingSoundSample((byte) 119)) {
          RasterAndMixerState.field_c.playSample(TextInputField.field_V[36], 100, EncodedNameCredentials.field_i);
        }
        if (NetworkGameClient.field_u > 0) {
          MouseInput.field_a[param1] = ScrollableMenuPane.field_Fb[param2];
        }
        var4 = -param1 + 1;
        if (param2 != 0 &&
          VolumeRampingMidiPcmStream.field_U[var4] == param2 &&
          !VolumeRampingMidiPcmStream.field_cb[param2]) {
          VolumeRampingMidiPcmStream.field_U[var4] = 0;
        }
        VolumeRampingMidiPcmStream.field_U[param1] = param2;
        if (PendingByteArrayRead.field_l == 1 &&
          null != TextInputField.field_V[15 + param2]) {
          RasterAndMixerState.field_c.playSample(TextInputField.field_V[param2 + 15], 100, EncodedNameCredentials.field_i);
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_l = null;
        if (param0 != -15154) {
          return;
        }
        field_j = null;
        field_i = null;
    }

    final static void readPlayerDisplayName(byte param0) {
        PositionalAmbientSoundLoop.field_r = AsyncUrlDownload.field_g.readString(32);
        if (param0 <= 113) {
          field_k = (String[]) null;
        }
        CharSequence var2 = (CharSequence) ((Object) PositionalAmbientSoundLoop.field_r);
        GameAppletShell.field_c = AccountNameAndAchievementSupport.normalizeAccountName(false, var2);
    }

    final static void updateSegmentedEnemyChain(int param0) {
        int var5 = 0;
        WorldEntity stackIn_16_0 = null;
        RuntimeException decompiledCaughtException = null;
        double var1_double = 0.0;
        RuntimeException var1 = null;
        double var3 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        int var18 = 0;
        var18 = HostileSpawn.field_I ? 1 : 0;
        try {
          RoutefindingAndMeshBuckets.field_c = -1 + PacketBuffer.field_p.length;
          var1_double = (double)PacketBuffer.field_p[0].field_j.field_e + PacketBuffer.field_p[0].field_l.field_f - 1.0;
          var3 = -1.0 + (PacketBuffer.field_p[0].field_l.field_a + (double)PacketBuffer.field_p[0].field_j.field_g);
          if (param0 != -19706) {
            return;
          }
          for (var5 = 1; var5 < PacketBuffer.field_p.length; var5++) {
            if (PacketBuffer.field_p[var5] != null &&
              231 == PacketBuffer.field_p[var5].field_i) {
              var6 = PacketBuffer.field_p[var5].field_l.field_f + (double)PacketBuffer.field_p[var5].field_j.field_e;
              var8 = PacketBuffer.field_p[var5].field_l.field_a + (double)PacketBuffer.field_p[var5].field_j.field_g;
              var10 = -var1_double + var6;
              var12 = var8 - var3;
              var14 = Math.sqrt(var10 * var10 + var12 * var12);
              if (var14 > 1.0) {
                var16 = ProxySocketFactory.getHeadingBetweenPoints(var6, var1_double, 16, var8, var3);
                PacketBuffer.field_p[var5].turnTowardHeading(param0 + 19931, var16, 1);
                PacketBuffer.field_p[var5].field_l.offsetAlongHeading(-1.0 + var14, var16, 106);
                PacketBuffer.field_p[var5].normalizeSubtilePosition((byte) 117);
              }
              var1_double = var6;
              var3 = var8;
              continue;
            }
            RoutefindingAndMeshBuckets.field_c = var5 - 1;
            break;
          }
          if (null != PacketBuffer.field_p[0] &&
            PacketBuffer.field_p[0].field_w != 5) {
            PacketBuffer.field_p[0].field_o = (PacketBuffer.field_p.length - RoutefindingAndMeshBuckets.field_c) / 4 + 1;
            stackIn_16_0 = PacketBuffer.field_p[0];
            stackIn_16_0.field_C = 16 / PacketBuffer.field_p[0].field_o;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "t.D(" + param0 + ')');
        }
    }

    final static void rasterizeHalfBlendedFlatTriangle(int[] param0, boolean param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        RuntimeException stackIn_78_0 = null;
        StringBuilder stackIn_78_1 = null;
        String stackIn_79_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var16Lifetime2;
        int var16Lifetime3;
        int var17Lifetime2;
        var19 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param3 >= 0 &&
            RasterProjectionViewport.field_f > param5) {
            if (param8 < 0 &&
              param7 < 0 &&
              param4 < 0) {
              return;
            }
            if (param8 >= RasterProjectionViewport.field_h &&
              param7 >= RasterProjectionViewport.field_h &&
              param4 >= RasterProjectionViewport.field_h) {
              return;
            }
            var14 = param3 - param5;
            if (param6 == param5) {
              if (param3 == param5) {
                var10 = param7 << 16;
                var9_int = param8 << 16;
                var11 = 0;
                var12 = 0;
              } else {
                var15 = param3 - param6;
                if (param8 < param7) {
                  var10 = param7 << 16;
                  var12 = (-param7 + param4 << 16) / var15;
                  var9_int = param8 << 16;
                  var11 = (param4 - param8 << 16) / var14;
                } else {
                  var10 = param8 << 16;
                  var9_int = param7 << 16;
                  var12 = (param4 - param8 << 16) / var14;
                  var11 = (-param7 + param4 << 16) / var15;
                }
              }
              if (param5 < 0) {
                param5 = Math.min(-param5, param6 - param5);
                var9_int = var9_int + param5 * var11;
                var10 = var10 + var12 * param5;
                param5 = 0;
              }
              var13 = 0;
            } else {
              var10 = param8 << 16;
              var9_int = param8 << 16;
              var15 = -param5 + param6;
              var11 = (param7 - param8 << 16) / var15;
              var12 = (-param8 + param4 << 16) / var14;
              if (var12 > var11) {
                var13 = 0;
              } else {
                var16 = var11;
                var11 = var12;
                var12 = var16;
                var13 = 1;
              }
              boolean decompiledFrameRemainder0 = true;
              if (param5 < 0) {
                if (param6 < 0) {
                  param5 = param6 - param5;
                  var10 = var10 + var12 * param5;
                  var9_int = var9_int + var11 * param5;
                  param5 = param6;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  param5 = -param5;
                  var9_int = var9_int + var11 * param5;
                  var10 = var10 + var12 * param5;
                  param5 = 0;
                }
              }
              if (decompiledFrameRemainder0) {
                var16Lifetime2 = RasterProjectionViewport.field_e[param5];
                while (param5 < param6) {
                  var17 = var9_int >> 16;
                  if (RasterProjectionViewport.field_h > var17) {
                    var18 = -(var9_int >> 16) + (var10 >> 16);
                    if (var18 != 0) {
                      if (RasterProjectionViewport.field_h <= var17 + var18) {
                        var18 = -1 + RasterProjectionViewport.field_h - var17;
                      }
                      if (0 <= var17) {
                        AlphaWidgetContainer.blendHalfRgbSpan(param0, var18, -1, param2, var16Lifetime2 + var17);
                      } else {
                        AlphaWidgetContainer.blendHalfRgbSpan(param0, var18 + var17, -1, param2, var16Lifetime2);
                      }
                    } else {
                      if (var17 >= 0 &&
                        RasterProjectionViewport.field_h > var17) {
                        AlphaWidgetContainer.blendHalfRgbSpan(param0, var18, -1, param2, var17 + var16Lifetime2);
                      }
                    }
                  }
                  param5++;
                  if (RasterProjectionViewport.field_f <= param5) {
                    return;
                  }
                  var9_int = var9_int + var11;
                  var10 = var10 + var12;
                  var16Lifetime2 = var16Lifetime2 + SoftwareRasterizer.field_e;
                }
              }
              var16Lifetime3 = param3 - param6;
              if (var16Lifetime3 == 0) {
                var11 = 0;
                var12 = 0;
              } else {
                if (var13 == 0) {
                  var9_int = param7 << 16;
                } else {
                  var10 = param7 << 16;
                }
                var17Lifetime2 = param4 << 16;
                var12 = (var17Lifetime2 - var10) / var16Lifetime3;
                var11 = (var17Lifetime2 - var9_int) / var16Lifetime3;
              }
            }
            if (param5 < 0) {
              param5 = -param5;
              var9_int = var9_int + var11 * param5;
              var10 = var10 + param5 * var12;
              param5 = 0;
            }
            if (param1) {
              AchievementNotification.updateSegmentedEnemyChain(14);
            }
            var15Lifetime1 = RasterProjectionViewport.field_e[param5];
            while (param5 < param3) {
              var16Lifetime1 = var9_int >> 16;
              if (RasterProjectionViewport.field_h > var16Lifetime1) {
                var17Lifetime1 = -(var9_int >> 16) + (var10 >> 16);
                if (var17Lifetime1 != 0) {
                  if (RasterProjectionViewport.field_h <= var17Lifetime1 + var16Lifetime1) {
                    var17Lifetime1 = -var16Lifetime1 + (RasterProjectionViewport.field_h - 1);
                  }
                  if (var16Lifetime1 < 0) {
                    AlphaWidgetContainer.blendHalfRgbSpan(param0, var17Lifetime1 + var16Lifetime1, -1, param2, var15Lifetime1);
                  } else {
                    AlphaWidgetContainer.blendHalfRgbSpan(param0, var17Lifetime1, -1, param2, var15Lifetime1 + var16Lifetime1);
                  }
                } else {
                  if (var16Lifetime1 >= 0 &&
                    var16Lifetime1 < RasterProjectionViewport.field_h) {
                    AlphaWidgetContainer.blendHalfRgbSpan(param0, var17Lifetime1, -1, param2, var16Lifetime1 + var15Lifetime1);
                  }
                }
              }
              param5++;
              if (RasterProjectionViewport.field_f <= param5) {
                return;
              }
              var15Lifetime1 = var15Lifetime1 + SoftwareRasterizer.field_e;
              var10 = var10 + var12;
              var9_int = var9_int + var11;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_78_0 = var9;
          stackIn_78_1 = new StringBuilder().append("t.B(");
          if (param0 == null) {
            stackIn_79_2 = "null";
          } else {
            stackIn_79_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_78_0), ((StringBuilder) (Object) stackIn_78_1).append(stackIn_79_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    AchievementNotification(int param0) {
        this.field_h = param0;
    }

    static {
        field_i = null;
        field_k = new String[]{"Civilian", "Draftee", "Rookie", "Techie", "Squaddie", "Engineer", "Sergeant", "Marine", "Commando", "Elite Soldier", "Lone Wolf", "Elite Wolf", "Hero", "Elite Hero", "Slayer", "Slayer Elite", "Scourge", "Scourge Elite", "Spirit", "Vengeance"};
    }
}
