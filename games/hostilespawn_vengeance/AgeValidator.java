/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AgeValidator extends TextFieldValidator {
    static String field_r;
    static String field_q;
    static RgbSprite field_p;
    static RgbSprite field_o;

    final static void computeJustifiedCaretPositions(int param0, byte param1, BitmapFont param2, String param3, TextLineMetrics param4) {
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = HostileSpawn.field_I ? 1 : 0;
        try {
          var5_int = 0;
          var6 = -1;
          var7 = 1;
          var8 = -125 / ((param1 - 0) / 54);
          while (var7 < param3.length()) {
            var9 = param3.charAt(var7);
            if (var9 == 60) {
              var6 = (var5_int >> 8) - (-param4.field_b[0] - param2.stringWidth(param3.substring(0, var7)));
            }
            if (var6 != -1) {
              param4.field_b[var7] = var6;
            } else {
              if (var9 == 32) {
                var5_int = var5_int + param0;
              }
              param4.field_b[var7] = param4.field_b[0] + ((var5_int >> 8) - (-param2.stringWidth(param3.substring(0, 1 + var7)) + param2.charWidth((char) var9)));
            }
            if (var9 == 62) {
              var6 = -1;
            }
            var7++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("ld.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param4 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static void drawRotatedSpriteWithAlpha(int param0, byte param1, int param2, int param3, RgbSprite param4, int param5) {
        int var6_int = 0;
        int var7 = 0;
        try {
          if (param1 != -84) {
            TextLineMetrics var8 = (TextLineMetrics) null;
            AgeValidator.computeJustifiedCaretPositions(-5, (byte) -60, (BitmapFont) null, (String) null, (TextLineMetrics) null);
          }
          var6_int = param4.field_u << 3;
          param3 = (param3 << 4) + (15 & var6_int);
          var7 = param4.field_r << 3;
          param5 = (param5 << 4) + (var7 & 15);
          StartupProgressAndStatusResources.rasterizeRotatedSpriteWithAlpha(var7, var6_int, param5, false, param3, param0, param2, param4);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "ld.H(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    AgeValidator(EditableTextField param0) {
        super(param0);
    }

    final FieldValidationStatus getValidationStatus(String param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        CharSequence var5 = null;
        CharSequence var6 = null;
        FieldValidationStatus stackIn_3_0 = null;
        FieldValidationStatus stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = (CharSequence) ((Object) param0);
          if (!TextInputField.isDecimalInteger((byte) 122, var5)) {
            stackIn_3_0 = InvalidFieldStatusAndEffectRendering.field_d;
            return stackIn_3_0;
          }
          var4 = -7 % ((param1 - 3) / 42);
          var6 = (CharSequence) ((Object) param0);
          var3_int = TextFieldValidator.parseDecimalInteger(-83, var6);
          if (0 < var3_int &&
            130 >= var3_int) {
            return QuickChatParameterType.field_d;
          }
          stackIn_8_0 = InvalidFieldStatusAndEffectRendering.field_d;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("ld.L(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int fireSelectedWeapon(int param0, int param1) {
        int dupTemp$0 = 0;
        int dupTemp$1 = 0;
        int stackIn_97_0 = 0;
        int stackIn_99_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5_int = 0;
        WorldObject var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        TextLineMetrics var9 = null;
        WorldObject var10 = null;
        WorldEntity var11 = null;
        WorldObject var12 = null;
        WorldObject var13 = null;
        WorldObject var14 = null;
        WorldObject var12Lifetime1;
        WorldObject var12Lifetime2;
        WorldObject var13Lifetime1;
        int var6Lifetime1;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          var11 = TextHotspotBounds.field_m[0];
          var3 = 0;
          if (param0 >= -5) {
            var9 = (TextLineMetrics) null;
            AgeValidator.computeJustifiedCaretPositions(20, (byte) 120, (BitmapFont) null, (String) null, (TextLineMetrics) null);
          }
          var4 = 0;
          if (param1 == 1 &&
            0 > CursorNodeHashTable.field_e) {
            CursorNodeHashTable.field_e = (int)(5.0 * Math.random());
          }
          if (param1 == 6 &&
            0 > ObjectiveWaypointIndicator.field_b) {
            ObjectiveWaypointIndicator.field_b = (int)(Math.random() * 3.0);
          }
          boolean decompiledFrameRemainder0 = true;
          if (3 == param1 &&
            NetworkGameClient.field_u <= 10) {
            if ((!GzipDecompressor.field_c[0] ||
              VolumeRampingMidiPcmStream.field_U[0] != 3) &&
              (!GzipDecompressor.field_c[1] ||
              VolumeRampingMidiPcmStream.field_U[1] != 3)) {
              if ((NetworkGameClient.field_u == 0)) {
                var4 = 1;
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              NetworkGameClient.field_u = 35;
              var3 = 1;
            }
          }
          if (0 == param1) {
            LabeledWidgetContainer.field_M = ScrollableMenuPane.field_Fb[0];
            WeightedObjectCache.field_j = WeightedObjectCache.field_j + 1;
          }
          if (PendingByteArrayRead.field_l == 1) {
            var5_int = 100;
            var6 = EncodedNameCredentials.field_i;
            var7 = param1;
            if (0 == var7) {
              if (WeightedObjectCache.field_j > 2) {
                WeightedObjectCache.field_j = 2;
              }
              RasterAndMixerState.field_c.playSample(TextInputField.field_V[12 + WeightedObjectCache.field_j], var5_int, var6);
            } else {
              if (var7 != 1) {
                if (var7 == 2) {
                  RasterAndMixerState.field_c.playSample(TextInputField.field_V[(int)(5.0 * Math.random()) + 23], var5_int, var6);
                } else {
                  if (var7 == 3) {
                    if (var3 != 0 &&
                      null == HuffmanDecoder.field_c) {
                      HuffmanDecoder.field_c = RawPcmStream.createForPlaybackRate(TextInputField.field_V[35], var5_int, var6);
                      HuffmanDecoder.field_c.setLoopCount(120);
                      RasterAndMixerState.field_c.addChildStream(HuffmanDecoder.field_c);
                    }
                    if (var4 != 0) {
                      CheckboxWidgetRenderer.queuePendingSoundSample((byte) 119);
                      RasterAndMixerState.field_c.playSample(TextInputField.field_V[36], var5_int, var6);
                    }
                  } else {
                    if (var7 != 4) {
                      if (var7 == 5) {
                        RasterAndMixerState.field_c.playSample(TextInputField.field_V[37], var5_int, var6);
                      } else {
                        if (var7 != 6) {
                          if (7 == var7) {
                            RasterAndMixerState.field_c.playSample(TextInputField.field_V[39], var5_int, var6);
                          }
                        } else {
                          AccountNameNormalizationSupport.field_a = true;
                          RasterAndMixerState.field_c.playSample(TextInputField.field_V[ObjectiveWaypointIndicator.field_b + 28], var5_int, var6);
                        }
                      }
                    } else {
                      AccountNameNormalizationSupport.field_a = true;
                      RasterAndMixerState.field_c.playSample(TextInputField.field_V[(int)(Math.random() * 4.0) + 31], var5_int, var6);
                    }
                  }
                }
              } else {
                RasterAndMixerState.field_c.playSample(TextInputField.field_V[CursorNodeHashTable.field_e + 0], var5_int, var6);
                UiWidget.field_k = UiWidget.field_k + 1;
              }
            }
          }
          ByteArrayPoolSupport.field_i = param1;
          var10 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c];
          var12 = var10;
          var13 = var12;
          var12Lifetime1 = var10;
          var5 = var10;
          var6Lifetime1 = param1;
          if (0 != var6Lifetime1) {
            if (var6Lifetime1 != 1) {
              if (var6Lifetime1 == 2) {
                dupTemp$0 = BreachMissionScript.field_r[param1];
                VolumeRampingMidiPcmStream.field_ib[dupTemp$0] = VolumeRampingMidiPcmStream.field_ib[dupTemp$0] - 9;
                for (var6Lifetime1 = -17; 17 >= var6Lifetime1; var6Lifetime1 += 4) {
                  var13Lifetime1 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c];
                  MissionTrackAndProjectileSupport.initializePlayerProjectile(var6Lifetime1, param1, var13Lifetime1, -5, var11);
                  LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                }
                InfestStationMissionScript.field_v = 4;
              } else {
                if (var6Lifetime1 == 3) {
                  for (var6Lifetime1 = -1; var6Lifetime1 <= 1; var6Lifetime1++) {
                    var14 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c];
                    var5 = var14;
                    MissionTrackAndProjectileSupport.initializePlayerProjectile(var6Lifetime1, param1, var14, -5, var11);
                    LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                  }
                } else {
                  if (4 != var6Lifetime1) {
                    if (var6Lifetime1 != 5) {
                      if (var6Lifetime1 != 6) {
                        if (7 != var6Lifetime1) {
                          return 0;
                        }
                        MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var10, -5, var11);
                        if (0.5 > Math.random()) {
                          var5.field_f = true;
                        }
                        LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                      } else {
                        MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var10, -5, var11);
                        LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                        if (!(10 <= InfestStationMissionScript.field_v) ||
                          !(InfestStationMissionScript.field_v < 12)) {
                          InfestStationMissionScript.field_v = 10;
                        }
                      }
                    } else {
                      MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var10, -5, var11);
                      LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                    }
                  } else {
                    dupTemp$1 = BreachMissionScript.field_r[param1];
                    VolumeRampingMidiPcmStream.field_ib[dupTemp$1] = VolumeRampingMidiPcmStream.field_ib[dupTemp$1] - 4;
                    MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var10, -5, var11);
                    LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
                    KeyboardInput.field_l = (int)((0.5 + ((double)var10.field_j.field_g + var10.field_l.field_a)) * 24.0);
                    IntrusiveNode.field_e = (int)(24.0 * (0.5 + (var10.field_l.field_f + (double)var10.field_j.field_e)));
                  }
                }
              }
            } else {
              MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var10, -5, var11);
              LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
              var12Lifetime2 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c];
              var13Lifetime1 = var12Lifetime2;
              var13Lifetime1 = var12Lifetime2;
              MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var12Lifetime2, -5, var11);
              LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
              if (InfestStationMissionScript.field_v == -1 ||
                !(3 > InfestStationMissionScript.field_v)) {
                InfestStationMissionScript.field_v = 0;
              }
              if (var12Lifetime2.field_i == 0) {
                var12Lifetime2.field_i = 32;
              }
            }
          } else {
            MissionTrackAndProjectileSupport.initializePlayerProjectile(0, param1, var10, -5, var11);
            LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
          }
          if (0 == param1 &&
            WeightedObjectCache.field_j < 2) {
            stackIn_97_0 = 8;
            return stackIn_97_0;
          }
          stackIn_99_0 = ScrollableMenuPane.field_Fb[param1];
          return stackIn_99_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var2), "ld.E(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearAgeValidatorStatics(int param0) {
        field_p = null;
        field_o = null;
        field_r = null;
        field_q = null;
        if (param0 < 29) {
          AgeValidator.queueHighscoreLookupIfAbsent(true, 18);
        }
    }

    final static byte[] whirlpoolDigest(byte[] param0, int param1, int param2, int param3) {
        int var5_int = 0;
        byte[] var4 = null;
        int var7 = 0;
        byte[] var8 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        WhirlpoolHasher var5 = null;
        byte[] var6 = null;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param1 > 0) {
            var8 = new byte[param3];
            var4 = var8;
            for (var5_int = 0; param3 > var5_int; var5_int++) {
              var8[var5_int] = param0[var5_int + param1];
            }
          } else {
            var4 = param0;
          }
          var5 = new WhirlpoolHasher();
          if (param2 < 92) {
            field_p = (RgbSprite) null;
          }
          var5.reset((byte) 30);
          var5.updateBits((byte) 123, var4, (long)(param3 * 8));
          var6 = new byte[64];
          var5.finishDigest(var6, 0, -6);
          stackIn_9_0 = var6;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_12_0 = var4_ref;
          stackIn_12_1 = new StringBuilder().append("ld.G(");
          if (param0 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void queueHighscoreLookupIfAbsent(boolean param0, int param1) {
        if (param0) {
          TextLineMetrics var3 = (TextLineMetrics) null;
          AgeValidator.computeJustifiedCaretPositions(-17, (byte) 69, (BitmapFont) null, (String) null, (TextLineMetrics) null);
        }
        if (WorldObject.field_m[param1] == null) {
          WorldObject.field_m[param1] = HighscoreRequestAndHudAssets.getOrRequestHighscores(10, 6413, 3, EmailFormatValidator.field_p[param1], 1);
        }
    }

    final String getValidationMessage(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 96 % ((param0 + 24) / 35);
          if (this.getValidationStatus(param1, (byte) -70) != InvalidFieldStatusAndEffectRendering.field_d) {
            return null;
          }
          stackIn_3_0 = SpriteLoadingAndHighscoreSupport.field_a;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("ld.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_r = "Email address is unavailable";
        field_q = "Locate the entrance to the spawn hive.";
    }
}
