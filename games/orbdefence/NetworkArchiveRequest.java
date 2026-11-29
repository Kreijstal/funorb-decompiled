/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    byte field_s;
    static int[] field_q;
    static String field_r;
    static AudioOutput field_w;
    static String field_x;
    static BitPacketBuffer field_t;
    int field_v;
    PacketBuffer field_u;

    public static void clearStaticReferences(byte param0) {
        field_x = null;
        if (param0 == 61) {
          field_r = null;
          field_q = null;
          field_w = null;
          field_t = null;
          return;
        }
        field_q = (int[]) null;
        field_r = null;
        field_q = null;
        field_w = null;
        field_t = null;
    }

    final static boolean isAsciiLetter(int param0, char param1) {
        boolean stackIn_25_0 = false;
        if (param0 != -91) {
          NetworkArchiveRequest.drawStartupLogoFrame(7, true, -24);
          if (param1 >= 65 &&
            param1 <= 90) {
            return true;
          }
          if (param1 < 97) {
            return false;
          }
          if (122 < param1) {
            return false;
          }
          return true;
        }
        if (param1 < 65) {
          if (param1 < 97) {
            return false;
          }
          if (122 >= param1) {
            return true;
          }
          return false;
        }
        if (param1 <= 90) {
          return true;
        }
        stackIn_25_0 = (param1 >= 97) && (122 >= param1);
        return stackIn_25_0;
    }

    final static int parseSignedIntInRadix(CharSequence param0, int param1, int param2) {
        RuntimeException var3 = null;
        CharSequence var4 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 != -10) {
            var4 = (CharSequence) null;
            NetworkArchiveRequest.parseSignedIntInRadix((CharSequence) null, -84, 37);
          }
          stackIn_3_0 = IntHashTable.parseIntInRadix(true, param0, -126, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("cd.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final byte[] getData(int param0) {
        if (param0 != 0) {
          CharSequence var3 = (CharSequence) null;
          NetworkArchiveRequest.parseSignedIntInRadix((CharSequence) null, 97, -111);
          if (this.field_l) {
            throw new RuntimeException();
          }
          if (-this.field_s + this.field_u.payload.length <= this.field_u.position) {
            return this.field_u.payload;
          }
          throw new RuntimeException();
        }
        if (this.field_l) {
          throw new RuntimeException();
        }
        if (-this.field_s + this.field_u.payload.length <= this.field_u.position) {
          return this.field_u.payload;
        }
        throw new RuntimeException();
    }

    final int getProgressPercent(int param0) {
        if (null == this.field_u) {
          return 0;
        }
        if (param0 == 100) {
          return 100 * this.field_u.position / (this.field_u.payload.length - this.field_s);
        }
        return -78;
    }

    final static void drawStartupLogoFrame(int param0, boolean param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = OrbDefence.field_D ? 1 : 0;
        if (ClientClockAndIntroState.field_b < 0) {
          return;
        }
        var3 = -135 + param0;
        var4 = param2 - 35;
        var5 = 256;
        if (ClientClockAndIntroState.field_b < 75) {
          var5 = (ClientClockAndIntroState.field_b << 8) / 75;
        }
        if (200 < ClientClockAndIntroState.field_b) {
          var5 = (250 - ClientClockAndIntroState.field_b << 8) / 50;
        }
        CanvasRenderingSupport.bindSpriteRasterBuffer(-121, MenuPageState.field_a);
        TriangleRasterizerState.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        RadialSelectorWidget.drawStartupLogoMeshes(97);
        if (var5 < 256) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_l, 0, 256 - var5);
          ValidatedTextField.popRasterState((byte) -105);
          if (150 <= ClientClockAndIntroState.field_b) {
            CrossfadingMidiPcmStream.field_j.drawWithOpacity(15 + var3, var4 + 10, var5);
          } else {
            MenuPageState.field_a.drawHalfSize(var3, var4);
          }
          var6 = ClientClockAndIntroState.field_b - 125;
          if (param1) {
            field_w = (AudioOutput) null;
          }
          if (0 < var6 &&
            var6 < 50) {
            if (20 <= var6) {
              if (var6 >= 30) {
                var7 = (12800 - 256 * var6) / 20;
                DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
              } else {
                DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, 256);
              }
            } else {
              var7 = 256 * var6 / 20;
              DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
            }
          }
        } else {
          ValidatedTextField.popRasterState((byte) -105);
          if (150 <= ClientClockAndIntroState.field_b) {
            CrossfadingMidiPcmStream.field_j.drawWithOpacity(15 + var3, var4 + 10, var5);
            var6 = ClientClockAndIntroState.field_b - 125;
            if (param1) {
              field_w = (AudioOutput) null;
              if (0 < var6 &&
                var6 < 50) {
                if (20 <= var6) {
                  if (var6 >= 30) {
                    var7 = (12800 - 256 * var6) / 20;
                    DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
                  } else {
                    DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, 256);
                  }
                } else {
                  var7 = 256 * var6 / 20;
                  DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
                }
              }
              var6 = ClientClockAndIntroState.field_b - 140;
              if (var6 > 0) {
                var7 = 256;
                if (20 > var6) {
                  var7 = 256 * var6 / 20;
                }
                ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7 * var5 >> 8);
              }
            } else {
              if (0 >= var6) {
                var6 = ClientClockAndIntroState.field_b - 140;
                if (var6 > 0) {
                  var7 = 256;
                  if (20 > var6) {
                    var7 = 256 * var6 / 20;
                  }
                  ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7 * var5 >> 8);
                }
              } else {
                if (var6 >= 50) {
                  var6 = ClientClockAndIntroState.field_b - 140;
                  if (var6 > 0) {
                    var7 = 256;
                    if (20 > var6) {
                      var7 = 256 * var6 / 20;
                    }
                    ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7 * var5 >> 8);
                  }
                } else {
                  if (20 > var6) {
                    var7 = 256 * var6 / 20;
                    DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
                    var6 = ClientClockAndIntroState.field_b - 140;
                    if (var6 > 0) {
                      var7 = 256;
                      if (20 > var6) {
                        var7 = 256 * var6 / 20;
                      }
                      ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7 * var5 >> 8);
                    }
                  } else {
                    if (var6 < 30) {
                      DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, 256);
                      var6 = ClientClockAndIntroState.field_b - 140;
                      if (var6 > 0) {
                        var7 = 256;
                        if (20 > var6) {
                          var7 = 256 * var6 / 20;
                        }
                        ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7 * var5 >> 8);
                      }
                    } else {
                      var7 = (12800 - 256 * var6) / 20;
                      DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
                      var6 = ClientClockAndIntroState.field_b - 140;
                      if (var6 > 0) {
                        var7 = 256;
                        if (20 > var6) {
                          var7 = 256 * var6 / 20;
                        }
                        ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7 * var5 >> 8);
                      }
                    }
                  }
                }
              }
            }
            return;
          }
          MenuPageState.field_a.drawHalfSize(var3, var4);
          var6 = ClientClockAndIntroState.field_b - 125;
          if (param1) {
            field_w = (AudioOutput) null;
            if (0 < var6 &&
              var6 < 50) {
              if (20 <= var6) {
                if (var6 >= 30) {
                  var7 = (12800 - 256 * var6) / 20;
                  DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
                } else {
                  DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, 256);
                }
              } else {
                var7 = 256 * var6 / 20;
                DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
              }
            }
          } else {
            if (0 < var6 &&
              var6 < 50) {
              if (20 > var6) {
                var7 = 256 * var6 / 20;
                DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
              } else {
                if (var6 < 30) {
                  DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, 256);
                } else {
                  var7 = (12800 - 256 * var6) / 20;
                  DefaultTextWidgetRenderer.field_k.drawAdditive(var3, var4, var7);
                }
              }
            }
          }
        }
        var6Lifetime1 = ClientClockAndIntroState.field_b - 140;
        if (var6Lifetime1 > 0) {
          var7Lifetime1 = 256;
          if (20 > var6Lifetime1) {
            var7Lifetime1 = 256 * var6Lifetime1 / 20;
          }
          ClientInputAndNoticeResources.field_a.drawWithOpacity(var3 + 15, 10 + var4, var7Lifetime1 * var5 >> 8);
        }
        return;
    }

    NetworkArchiveRequest() {
    }

    static {
        field_r = "ATOMIC SHOT";
        field_x = "You have <%0> unread messages!";
        field_q = new int[8192];
    }
}
