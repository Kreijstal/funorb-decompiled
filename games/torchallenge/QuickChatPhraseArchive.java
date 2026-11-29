/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseArchive {
    private ResourceArchive field_g;
    private WeightedLruCache field_e;
    static int[] field_b;
    private ResourceArchive field_f;
    static int field_c;
    static ResourceArchive field_a;
    static Sprite[][][] field_d;

    final QuickChatPhrase getPhraseDefinition(int param0, byte param1) {
        QuickChatPhrase var3 = null;
        byte[] var4 = null;
        QuickChatPhrase stackIn_2_0 = null;
        QuickChatPhrase stackIn_14_0 = null;
        QuickChatPhrase stackIn_16_0 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        QuickChatPhrase var3Lifetime1;
        try {
          var3 = (QuickChatPhrase) (this.field_e.getValueAndRefreshRecency((long)param0, 0));
          if (var3 != null) {
            stackIn_2_0 = var3;
            return stackIn_2_0;
          }
          if (param0 >= 32768) {
            var4 = this.field_g.getFile(1, param0 & 32767, 0);
          } else {
            var4 = this.field_f.getFile(1, param0, 0);
          }
          var3Lifetime1 = new QuickChatPhrase();
          if (var4 != null) {
            var3Lifetime1.decodePhraseDefinition(new PacketBuffer(var4), (byte) -113);
          }
          if (param0 >= 32768) {
            var3Lifetime1.markExtendedPhraseLinks(0);
          }
          if (param1 > -8) {
            stackIn_14_0 = (QuickChatPhrase) null;
            return stackIn_14_0;
          }
          this.field_e.putValue(var3Lifetime1, (byte) 96, (long)param0);
          stackIn_16_0 = var3Lifetime1;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3_ref), "sf.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void drawNineSliceIntoSprite(Sprite param0, Sprite[] param1, int param2, int param3, int param4, int param5, byte param6) {
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        RuntimeException stackIn_12_0 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var7_int = param4 + (param5 - 1);
          var8 = -1 + (param3 + param2);
          var9 = param1[0].fullWidth;
          var10 = param1[0].fullHeight;
          param0.bindAsRenderTarget();
          param1[0].drawTransparent(param4, param2);
          param1[2].drawTransparent(-var9 + var7_int, param2);
          param1[6].drawTransparent(param4, var8 - var10);
          param1[8].drawTransparent(var7_int - var9, -var10 + var8);
          param1[1].drawScaled(var9 + param4, param2, -(2 * var9) + param5, var10);
          param1[7].drawScaled(param4 + var9, var8 - var10, param5 - var9 * 2, var10);
          param1[3].drawScaled(param4, param2 + var10, var9, param3 - var10 * 2);
          if (param6 != -55) {
            field_a = (ResourceArchive) null;
          }
          param1[5].drawScaled(var7_int - var9, param2 + var10, var9, param3 - var10 * 2);
          param1[4].drawScaled(param4 + var9, param2 + var10, -(var9 * 2) + param5, -(2 * var10) + param3);
          SectorCacheStore.field_f.bindAsTarget(-47);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_7_0 = var7;
          stackIn_7_1 = new StringBuilder().append("sf.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_11_0 = stackIn_7_0;
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_12_0 = stackIn_11_0;
            stackIn_12_2 = "null";
          } else {
            stackIn_12_0 = stackIn_7_0;
            stackIn_12_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final static void updateSceneMusicTrack(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = TorChallenge.field_F ? 1 : 0;
        try {
          var2 = 99 / ((72 - param0) / 41);
          var1_int = -1;
          var3 = FieldValidationStatus.field_g;
          var4 = LevelSelectionAndSoundState.field_b ? 1 : 0;
          if (MusicPatchPcmStream.field_q > 0) {
            MusicPatchPcmStream.field_q = MusicPatchPcmStream.field_q - 1;
          }
          boolean decompiledFrameRemainder0 = true;
          if (DefaultTextWidgetRenderer.field_o != 1 && (DefaultTextWidgetRenderer.field_o != 3 ||
            !FullscreenFocusCanvas.field_j)) {
            if (DefaultTextWidgetRenderer.field_o == -1 &&
              var4 == 0 &&
              TowerEntityAndLevelState.field_e >= 0 &&
              BufferedSocket.field_p != null &&
              SocketConnector.field_k > 0) {
              if (0 == TowerEntityAndLevelState.field_e) {
                var1_int = 0;
              } else {
                if (TowerEntityAndLevelState.field_e == 1) {
                  var1_int = 1;
                } else {
                  if (TowerEntityAndLevelState.field_e == 2) {
                    var1_int = 2;
                  } else {
                    if (TowerEntityAndLevelState.field_e == 3) {
                      var1_int = 3;
                    } else {
                      if (TowerEntityAndLevelState.field_e == 4) {
                        var1_int = 4;
                      } else {
                        if (TowerEntityAndLevelState.field_e == 5) {
                          var1_int = 5;
                        } else {
                          if (TowerEntityAndLevelState.field_e == 6) {
                            var1_int = 6;
                          } else {
                            if (TowerEntityAndLevelState.field_e == 7) {
                              var1_int = 6;
                            } else {
                              if ((8 == TowerEntityAndLevelState.field_e)) {
                                var1_int = 6;
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            } else {
              if (13 == DefaultTextWidgetRenderer.field_o && (var3 == 2 ||
                var3 == 1 ||
                3 == var3)) {
                var1_int = 9;
              } else {
                if (DefaultTextWidgetRenderer.field_o == 13 &&
                  var3 == 4) {
                  var1_int = -1;
                } else {
                  if (13 == DefaultTextWidgetRenderer.field_o &&
                    var3 == 5) {
                    if (ReflectionCheckRequest.field_x) {
                      var1_int = 11;
                    } else {
                      var1_int = 10;
                    }
                  } else {
                    if ((13 != DefaultTextWidgetRenderer.field_o ||
                      var3 != 7) &&
                      DefaultTextWidgetRenderer.field_o != 15) {
                      if (13 == DefaultTextWidgetRenderer.field_o &&
                        6 == var3) {
                        var1_int = 12;
                      } else {
                        if (DefaultTextWidgetRenderer.field_o != 0 &&
                          12 != DefaultTextWidgetRenderer.field_o &&
                          3 != DefaultTextWidgetRenderer.field_o &&
                          2 != DefaultTextWidgetRenderer.field_o &&
                          DefaultTextWidgetRenderer.field_o != 4) {
                          if ((-1 != DefaultTextWidgetRenderer.field_o)) {
                            var1_int = 8;
                          }
                        } else {
                          var1_int = 7;
                        }
                      }
                    } else {
                      var1_int = 13;
                    }
                  }
                }
              }
            }
            decompiledFrameRemainder0 = false;
          }
          else {
            var1_int = SecondaryNodeDequeIterator.field_d;
          }
          if (~SecondaryNodeDequeIterator.field_d != ~var1_int) {
            NanoFrameTimer.stopMusicTrack(1);
            if (var1_int != -1) {
              MusicPatchPcmStream.field_q = 10;
            }
            SecondaryNodeDequeIterator.field_d = var1_int;
          } else {
            if (MusicPatchPcmStream.field_q == 0) {
              MusicPatchPcmStream.field_q = -1;
              if (SecondaryNodeDequeIterator.field_d != -1) {
                var5 = ImageProducerRasterBuffer.field_n[var1_int] ? 1 : 0;
                TextLayout.switchMusicTrackAtDefaultVolume(var5 != 0, (byte) -79, DiskArchiveRequest.field_x[var1_int]);
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "sf.B(" + param0 + ')');
        }
    }

    public static void clearSceneAndMusicReferences(boolean param0) {
        try {
          if (param0) {
            field_c = 84;
          }
          field_d = (Sprite[][][]) null;
          field_b = null;
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "sf.D(" + param0 + ')');
        }
    }

    private QuickChatPhraseArchive() throws Throwable {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          throw new Error();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "sf.<init>()");
        }
    }

    static {
        field_c = 0;
        field_b = new int[12];
        field_d = new Sprite[4][2][2];
    }
}
