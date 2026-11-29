/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends AsyncRequest {
    byte field_B;
    int field_z;
    static int field_y;
    static int[] field_A;
    PacketBuffer field_x;

    final static void drawStartupLogoAnimation(int param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        var9 = TrackController.field_F ? 1 : 0;
        if (0 > StartupProgressPainter.field_a) {
          return;
        }
        var3 = -135 + param0;
        var4 = param2 - 35;
        var5 = 256;
        if (75 > StartupProgressPainter.field_a) {
          var5 = (StartupProgressPainter.field_a << 8) / 75;
        }
        if (StartupProgressPainter.field_a > 200) {
          var5 = (250 - StartupProgressPainter.field_a << 8) / 50;
        }
        SecondaryNodeQueueWithCursor.pushSpriteRasterTarget((byte) -35, PendingReflectionCheck.field_l);
        RasterProjectionViewport.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        PacketBuffer.drawStartupLogoMeshes((byte) -78);
        if (256 > var5) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.stride, SoftwareRasterizer.field_k, 0, -var5 + 256);
          GameShell.restoreRasterState(119);
          if (150 <= StartupProgressPainter.field_a) {
            AsyncUrlDownload.field_d.drawTransparentWithOpacity(var3 + 15, 10 + var4, var5);
          } else {
            PendingReflectionCheck.field_l.drawHalfSize(var3, var4);
          }
        } else {
          GameShell.restoreRasterState(119);
          if (150 <= StartupProgressPainter.field_a) {
            AsyncUrlDownload.field_d.drawTransparentWithOpacity(var3 + 15, 10 + var4, var5);
            var6 = StartupProgressPainter.field_a - 125;
            var7 = 43 / ((param1 + 18) / 54);
            if (var6 <= 0) {
              var6 = StartupProgressPainter.field_a - 140;
              if (var6 > 0) {
                var8 = 256;
                if (var6 < 20) {
                  var8 = 256 * var6 / 20;
                }
                SliderWidgetRenderer.field_g.drawTransparentWithOpacity(15 + var3, var4 + 10, var8 * var5 >> 8);
              }
            } else {
              if (var6 >= 50) {
                var6 = StartupProgressPainter.field_a - 140;
                if (var6 > 0) {
                  var8 = 256;
                  if (var6 < 20) {
                    var8 = 256 * var6 / 20;
                  }
                  SliderWidgetRenderer.field_g.drawTransparentWithOpacity(15 + var3, var4 + 10, var8 * var5 >> 8);
                }
              } else {
                if (var6 < 20) {
                  var8 = 256 * var6 / 20;
                  MidiVoice.field_E.drawAdditiveWithIntensity(var3, var4, var8);
                  var6 = StartupProgressPainter.field_a - 140;
                  if (var6 > 0) {
                    var8 = 256;
                    if (var6 < 20) {
                      var8 = 256 * var6 / 20;
                    }
                    SliderWidgetRenderer.field_g.drawTransparentWithOpacity(15 + var3, var4 + 10, var8 * var5 >> 8);
                  }
                } else {
                  if (30 > var6) {
                    MidiVoice.field_E.drawAdditiveWithIntensity(var3, var4, 256);
                    var6 = StartupProgressPainter.field_a - 140;
                    if (var6 > 0) {
                      var8 = 256;
                      if (var6 < 20) {
                        var8 = 256 * var6 / 20;
                      }
                      SliderWidgetRenderer.field_g.drawTransparentWithOpacity(15 + var3, var4 + 10, var8 * var5 >> 8);
                    }
                  } else {
                    var8 = (-(256 * var6) + 12800) / 20;
                    MidiVoice.field_E.drawAdditiveWithIntensity(var3, var4, var8);
                    var6 = StartupProgressPainter.field_a - 140;
                    if (var6 > 0) {
                      var8 = 256;
                      if (var6 < 20) {
                        var8 = 256 * var6 / 20;
                      }
                      SliderWidgetRenderer.field_g.drawTransparentWithOpacity(15 + var3, var4 + 10, var8 * var5 >> 8);
                    }
                  }
                }
              }
            }
            return;
          }
          PendingReflectionCheck.field_l.drawHalfSize(var3, var4);
        }
        var6Lifetime1 = StartupProgressPainter.field_a - 125;
        var7Lifetime1 = 43 / ((param1 + 18) / 54);
        if (var6Lifetime1 > 0 &&
          var6Lifetime1 < 50) {
          if (var6Lifetime1 < 20) {
            var8Lifetime1 = 256 * var6Lifetime1 / 20;
            MidiVoice.field_E.drawAdditiveWithIntensity(var3, var4, var8Lifetime1);
          } else {
            if (30 > var6Lifetime1) {
              MidiVoice.field_E.drawAdditiveWithIntensity(var3, var4, 256);
            } else {
              var8Lifetime1 = (-(256 * var6Lifetime1) + 12800) / 20;
              MidiVoice.field_E.drawAdditiveWithIntensity(var3, var4, var8Lifetime1);
            }
          }
        }
        var6Lifetime2 = StartupProgressPainter.field_a - 140;
        if (var6Lifetime2 > 0) {
          var8Lifetime2 = 256;
          if (var6Lifetime2 < 20) {
            var8Lifetime2 = 256 * var6Lifetime2 / 20;
          }
          SliderWidgetRenderer.field_g.drawTransparentWithOpacity(15 + var3, var4 + 10, var8Lifetime2 * var5 >> 8);
        }
        return;
    }

    public static void clearStaticReferences(byte param0) {
        field_A = null;
        if (param0 != -81) {
          field_A = (int[]) null;
        }
    }

    final int getProgressPercent(byte param0) {
        if (null == this.field_x) {
          return 0;
        }
        if (param0 == 43) {
          return this.field_x.position * 100 / (this.field_x.payload.length - this.field_B);
        }
        field_y = -41;
        return this.field_x.position * 100 / (this.field_x.payload.length - this.field_B);
    }

    final byte[] getData(int param0) {
        if (param0 != 512) {
          return (byte[]) null;
        }
        if (this.field_w) {
          throw new RuntimeException();
        }
        if (-this.field_B + this.field_x.payload.length <= this.field_x.position) {
          return this.field_x.payload;
        }
        throw new RuntimeException();
    }

    NetworkArchiveRequest() {
    }

    static {
    }
}
