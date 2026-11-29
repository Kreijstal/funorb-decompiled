/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MissionTrackAndProjectileSupport {
    static RgbSprite field_c;
    static RgbSprite field_b;
    static int field_a;
    static int[] field_d;
    static RgbSprite field_e;

    final static void switchMissionTrack(int param0, int param1, MusicTrack param2, int param3, boolean param4) {
        try {
          if (param1 != 14654) {
            MusicTrack var6 = (MusicTrack) null;
            MissionTrackAndProjectileSupport.switchMissionTrack(-25, -74, (MusicTrack) null, -65, false);
          }
          StatefulWidgetRenderer.field_w.switchTrack(param0, (byte) -4, !param4 ? true : false, param3, param2, 1000000);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "r.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ')');
        }
    }

    final static void initializePlayerProjectile(int param0, int param1, WorldObject param2, int param3, WorldEntity param4) {
        int stackIn_24_0 = 0;
        int stackIn_27_0 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        StringBuilder stackIn_56_1 = null;
        String stackIn_57_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          AccountSessionSnapshot.field_a.field_c[param4.field_j.getClampedTileIndex(-4)] = 0;
          param2.field_c = param4.field_c;
          param2.field_j.copyCoordinatesFrom((byte) 46, param4.field_j);
          param2.field_l.copyFrom(param4.field_l, param3 - 28855);
          param2.field_h = 0;
          param2.field_l.field_a = param2.field_l.field_a - 0.5;
          param2.field_e = 0;
          param2.field_l.field_f = param2.field_l.field_f - 0.5;
          param2.field_i = GzipDecompressor.field_f[param1];
          param2.field_l.offsetAlongHeading(6, (byte) 94, param2.field_c + 192.0);
          param2.field_l.offsetAlongHeading(20, (byte) 94, param2.field_c);
          var5_int = 0;
          if (param3 != -5) {
            field_d = (int[]) null;
          }
          var6 = param1;
          if (var6 == 0) {
            var5_int = 4 - 2 * WeightedObjectCache.field_j;
          } else {
            if (var6 == 1) {
              var5_int = 5;
              if (FullscreenNoticeType.field_g > 0) {
                param2.field_i = 7;
                FullscreenNoticeType.field_g = FullscreenNoticeType.field_g - 1;
              }
            } else {
              if (var6 == 2) {
                param2.field_c = param2.field_c + (double)param0;
                var5_int = 5;
              } else {
                if (var6 == 3) {
                  if (0 == param0) {
                    stackIn_24_0 = (30 > NetworkGameClient.field_u) ? 1 : 0;
                  } else {
                    stackIn_24_0 = 0;
                  }
                  var6 = stackIn_24_0;
                  stackIn_27_0 = (0 >= MissionMapEditor.field_k) ? 0 : 1;
                  var7 = stackIn_27_0;
                  if (var6 != 0 &&
                    var7 != 0) {
                    param2.field_i = 30;
                  } else {
                    if (var6 != 0) {
                      param2.field_i = 17;
                    } else {
                      param2.field_i = 4;
                    }
                  }
                  var5_int = 20;
                  param2.field_c = param2.field_c + (double)(5 * param0 + 2);
                } else {
                  if (var6 == 4) {
                    if (0 < GamePacketDiagnostics.field_j) {
                      param2.field_i = 24;
                      GamePacketDiagnostics.field_j = GamePacketDiagnostics.field_j - 1;
                    }
                    var5_int = 0;
                  } else {
                    if (var6 != 5) {
                      if (6 != var6) {
                        if (var6 == 7) {
                          if (ResourceArchive.field_h > 0) {
                            ResourceArchive.field_h = ResourceArchive.field_h - 1;
                            param2.field_i = 27;
                          }
                          var5_int = 2;
                        }
                      } else {
                        var5_int = 5;
                        if (GamePacketDiagnostics.field_j > 0) {
                          param2.field_i = 25;
                          GamePacketDiagnostics.field_j = GamePacketDiagnostics.field_j - 1;
                        }
                      }
                    } else {
                      if (ResourceArchive.field_h > 0) {
                        ResourceArchive.field_h = ResourceArchive.field_h - 1;
                        param2.field_i = 26;
                      }
                      var5_int = 2;
                    }
                  }
                }
              }
            }
          }
          if (0 >= var5_int) {
            return;
          }
          param2.turnTowardHeading(param3 + 230, param2.field_c + (Math.random() - 0.5) * (double)var5_int, 50);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_53_0 = var5;
          stackIn_53_1 = new StringBuilder().append("r.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          stackIn_56_1 = ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_57_2 = "null";
          } else {
            stackIn_57_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_56_1).append(stackIn_57_2).append(')').toString());
        }
    }

    final static void showAccountNotice(String param0, String param1, int param2) {
        try {
          if (param2 >= -20) {
            MusicTrack var4 = (MusicTrack) null;
            MissionTrackAndProjectileSupport.switchMissionTrack(60, -88, (MusicTrack) null, 75, false);
          }
          PendingIntegerArrayRequest.setAccountNoticeAndShow((byte) 115, false, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "r.A(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        if (param0 == 13496) {
          field_c = null;
          field_e = null;
          field_b = null;
          return;
        }
        field_e = (RgbSprite) null;
        field_c = null;
        field_e = null;
        field_b = null;
    }

    static {
        field_a = 1;
        field_d = new int[]{24, 5};
    }
}
