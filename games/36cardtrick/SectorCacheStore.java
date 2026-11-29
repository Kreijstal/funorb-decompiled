/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SectorCacheStore {
    private BufferedRandomAccessFile field_g;
    static int field_f;
    static LoginCredentialType field_h;
    private int field_i;
    static String field_a;
    private BufferedRandomAccessFile field_d;
    private int field_c;
    static EmailValidationError field_b;
    static String field_e;

    final static void initializeMenuLabels(boolean param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Main.field_T;
        try {
          if (IntrusiveDeque.field_c != null) {
            return;
          }
          IntrusiveDeque.field_c = new String[22];
          IntrusiveDeque.field_c[3] = DialogTransitionPhase.field_a;
          IntrusiveDeque.field_c[0] = GuestPlayConfirmationForm.field_J;
          IntrusiveDeque.field_c[5] = field_e;
          IntrusiveDeque.field_c[15] = HighscorePlayerEntry.field_g;
          IntrusiveDeque.field_c[12] = ClientFocusAndValidationState.field_f;
          IntrusiveDeque.field_c[9] = field_a;
          IntrusiveDeque.field_c[13] = WhirlpoolHasher.field_e;
          IntrusiveDeque.field_c[1] = ValidationResultCode.field_e;
          IntrusiveDeque.field_c[14] = RasterRestoreAndMusicSupport.field_c;
          IntrusiveDeque.field_c[16] = ProxySocketConnector.field_f;
          IntrusiveDeque.field_c[17] = CheckboxRenderer.field_b;
          IntrusiveDeque.field_c[10] = StrongCacheEntry.field_m;
          if (!param0) {
            return;
          }
          IntrusiveDeque.field_c[2] = AsyncUrlDownload.field_e;
          IntrusiveDeque.field_c[4] = ArchiveFactoryAndRenderBuffers.field_d;
          IntrusiveDeque.field_c[11] = Main.field_y;
          IntrusiveDeque.field_c[8] = WeightedObjectCache.field_b;
          IntrusiveDeque.field_c[7] = ClientClockAndStartupResources.field_f;
          IntrusiveDeque.field_c[6] = AlphaWidgetContainer.field_D;
          IntrusiveDeque.field_c[20] = AccountRequestText.field_d[2];
          IntrusiveDeque.field_c[19] = AccountRequestText.field_d[1];
          IntrusiveDeque.field_c[21] = AlphaWidgetContainer.field_D;
          IntrusiveDeque.field_c[18] = AccountRequestText.field_d[0];
          for (var1_int = 0; IntrusiveDeque.field_c.length > var1_int; var1_int++) {
            IntrusiveDeque.field_c[var1_int] = IntrusiveDeque.field_c[var1_int].toUpperCase();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "hc.B(" + param0 + ')');
        }
    }

    final boolean write(byte[] param0, int param1, int param2, int param3) {
        Object var5 = null;
        Object var5_ref = null;
        RuntimeException var5_ref2 = null;
        int var6 = 0;
        Throwable var7 = null;
        int stackIn_11_0 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          var5_ref = this.field_d;
          synchronized (var5_ref) {
            if (0 <= param2 &&
              param2 <= this.field_i) {
              if (param1 < 51) {
                return false;
              }
              var6 = this.writeSectorChain(true, param0, param3, param2, (byte) 2) ? 1 : 0;
              if (var6 == 0) {
                var6 = this.writeSectorChain(false, param0, param3, param2, (byte) 2) ? 1 : 0;
              }
              stackIn_11_0 = var6;
            } else {
              throw new IllegalArgumentException();
            }
          }
          return stackIn_11_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_16_0 = var5_ref2;
          stackIn_16_1 = new StringBuilder().append("hc.D(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static IndexedSprite[] createDecodedIndexedSprites(int param0) {
        int var2 = 0;
        int var3 = Main.field_T;
        IndexedSprite[] var1 = new IndexedSprite[SpriteTextureProvider.field_c];
        for (var2 = 0; var2 < SpriteTextureProvider.field_c; var2++) {
          var1[var2] = new IndexedSprite(ConfirmedEmailAvailabilityValidator.field_l, FrameTimer.field_a, DialogLayoutAndSpriteOffsets.field_c[var2], FullscreenNoticeType.field_b[var2], NetworkArchiveRequest.field_q[var2], MenuTransitionAndSpriteState.field_a[var2], EmailFormatValidator.field_k[var2], ImageProducerRasterBuffer.field_i);
        }
        PendingAchievementAcknowledgement.clearDecodedSpriteData(param0 ^ -3343315);
        if (param0 != 3343272) {
          return (IndexedSprite[]) null;
        }
        return var1;
    }

    final static byte[] getNamedClientTextBytes(String param0, byte param1) {
        RuntimeException var2 = null;
        String var3 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -127) {
            var3 = (String) null;
            SectorCacheStore.getNamedClientTextBytes((String) null, (byte) 7);
          }
          stackIn_3_0 = FrameTimer.field_d.getFileByName((byte) 7, param0, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("hc.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final byte[] read(byte param0, int param1) {
        try {
          int var16 = 0;
          int incrementValue$2 = 0;
          Object var3 = null;
          Object var3_ref = null;
          int var4_int = 0;
          int var5 = 0;
          byte[] var6 = null;
          int var7 = 0;
          int var8 = 0;
          int var9 = 0;
          int var10 = 0;
          int var11 = 0;
          int var12 = 0;
          int var13 = 0;
          int var14 = 0;
          int var15 = 0;
          int var18 = 0;
          Object stackIn_3_0 = null;
          byte[] stackIn_7_0 = null;
          Object stackIn_19_0 = null;
          Object stackIn_25_0 = null;
          Object stackIn_48_0 = null;
          byte[] stackIn_54_0 = null;
          Object stackIn_57_0 = null;
          Throwable decompiledCaughtException = null;
          IOException var4 = null;
          var18 = Main.field_T;
          var3_ref = this.field_d;
          synchronized (var3_ref) {
            try {
              if ((long)(6 + 6 * param1) > this.field_g.length((byte) -95)) {
                stackIn_3_0 = null;
                return (byte[]) (stackIn_3_0);
              }
              this.field_g.seek((long)(param1 * 6), 79);
              this.field_g.readFully((byte) -118, LeaderboardModeAndSpriteResources.field_e, 0, 6);
              if (param0 != 19) {
                stackIn_7_0 = (byte[]) null;
                return stackIn_7_0;
              }
              var4_int = (255 & LeaderboardModeAndSpriteResources.field_e[2]) + (((LeaderboardModeAndSpriteResources.field_e[0] & 255) << 16) + (LeaderboardModeAndSpriteResources.field_e[1] << 8 & 65280));
              var5 = (255 & LeaderboardModeAndSpriteResources.field_e[5]) + ((255 & LeaderboardModeAndSpriteResources.field_e[3]) << 16) + ((255 & LeaderboardModeAndSpriteResources.field_e[4]) << 8);
              if (var4_int < 0) {
                return null;
              }
              if (this.field_i < var4_int) {
                return null;
              }
              if (0 >= var5) {
                return null;
              }
              if ((long)var5 > (this.field_d.length((byte) -95) / 520L)) {
                stackIn_19_0 = null;
                return (byte[]) (stackIn_19_0);
              }
              var6 = new byte[var4_int];
              var7 = 0;
              var8 = 0;
              while (var7 < var4_int) {
                if (var5 == 0) {
                  stackIn_25_0 = null;
                  return (byte[]) (stackIn_25_0);
                }
                this.field_d.seek((long)(520 * var5), 55);
                var9 = var4_int - var7;
                if (param1 <= 65535) {
                  var14 = 8;
                  if (var9 > 512) {
                    var9 = 512;
                  }
                  this.field_d.readFully((byte) -118, LeaderboardModeAndSpriteResources.field_e, 0, var14 + var9);
                  var12 = ((LeaderboardModeAndSpriteResources.field_e[4] & 255) << 16) + ((255 & LeaderboardModeAndSpriteResources.field_e[5]) << 8) + (LeaderboardModeAndSpriteResources.field_e[6] & 255);
                  var11 = (LeaderboardModeAndSpriteResources.field_e[2] << 8 & 65280) + (LeaderboardModeAndSpriteResources.field_e[3] & 255);
                  var13 = LeaderboardModeAndSpriteResources.field_e[7] & 255;
                  var10 = (LeaderboardModeAndSpriteResources.field_e[1] & 255) + ((255 & LeaderboardModeAndSpriteResources.field_e[0]) << 8);
                } else {
                  var14 = 10;
                  if (var9 > 510) {
                    var9 = 510;
                  }
                  this.field_d.readFully((byte) -118, LeaderboardModeAndSpriteResources.field_e, 0, var9 + var14);
                  var10 = (255 & LeaderboardModeAndSpriteResources.field_e[3]) + ((LeaderboardModeAndSpriteResources.field_e[0] & 255) << 24) - (-((LeaderboardModeAndSpriteResources.field_e[1] & 255) << 16) - (65280 & LeaderboardModeAndSpriteResources.field_e[2] << 8));
                  var13 = LeaderboardModeAndSpriteResources.field_e[9] & 255;
                  var12 = (16711680 & LeaderboardModeAndSpriteResources.field_e[6] << 16) + ((LeaderboardModeAndSpriteResources.field_e[7] << 8 & 65280) + (LeaderboardModeAndSpriteResources.field_e[8] & 255));
                  var11 = (255 & LeaderboardModeAndSpriteResources.field_e[5]) + (65280 & LeaderboardModeAndSpriteResources.field_e[4] << 8);
                }
                if (var10 != param1) {
                  return null;
                }
                if (var11 != var8) {
                  return null;
                }
                if (var13 != this.field_c) {
                  return null;
                }
                if (var12 < 0) {
                  return null;
                }
                if ((long)var12 > this.field_d.length((byte) -95) / 520L) {
                  stackIn_48_0 = null;
                  return (byte[]) (stackIn_48_0);
                }
                var15 = var14 + var9;
                var5 = var12;
                var8++;
                for (var16 = var14; var15 > var16; var16++) {
                  incrementValue$2 = var7;
                  var7++;
                  var6[incrementValue$2] = LeaderboardModeAndSpriteResources.field_e[var16];
                }
              }
              stackIn_54_0 = var6;
              return stackIn_54_0;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (IOException) (Object) decompiledCaughtException;
              stackIn_57_0 = null;
              return (byte[]) (stackIn_57_0);
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final String toString() {
        return "" + this.field_c;
    }

    SectorCacheStore(int param0, BufferedRandomAccessFile param1, BufferedRandomAccessFile param2, int param3) {
        this.field_g = null;
        this.field_d = null;
        this.field_i = 65000;
        try {
          this.field_c = param0;
          this.field_g = param2;
          this.field_i = param3;
          this.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "hc.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          field_a = (String) null;
        }
        field_a = null;
        field_h = null;
        field_b = null;
        field_e = null;
    }

    private final boolean writeSectorChain(boolean param0, byte[] param1, int param2, int param3, byte param4) {
        try {
          RuntimeException stackIn_74_0 = null;
          StringBuilder stackIn_74_1 = null;
          String stackIn_75_2 = null;
          int decompiledRegionSelector0 = 0;
          int decompiledRegionSelector1 = 0;
          Throwable decompiledCaughtException = null;
          Object var6 = null;
          RuntimeException var6_ref = null;
          int var7_int = 0;
          IOException var7 = null;
          int var8 = 0;
          int var9 = 0;
          int var10 = 0;
          int var11 = 0;
          int var12 = 0;
          int var13 = 0;
          EOFException var14 = null;
          int var16 = 0;
          var16 = Main.field_T;
          try {
            var6 = this.field_d;
            synchronized (var6) {
              try {
                if (param0) {
                  if (this.field_g.length((byte) -95) < (long)(6 + param2 * 6)) {
                    return false;
                  }
                  this.field_g.seek((long)(param2 * 6), -65);
                  this.field_g.readFully((byte) -118, LeaderboardModeAndSpriteResources.field_e, 0, 6);
                  var7_int = (LeaderboardModeAndSpriteResources.field_e[3] << 16 & 16711680) + ((255 & LeaderboardModeAndSpriteResources.field_e[4]) << 8) + (255 & LeaderboardModeAndSpriteResources.field_e[5]);
                  if (var7_int <= 0 ||
                    !((long)var7_int <= this.field_d.length((byte) -95) / 520L)) {
                    return false;
                  }
                } else {
                  var7_int = (int)((this.field_d.length((byte) -95) + 519L) / 520L);
                  if (var7_int == 0) {
                    var7_int = 1;
                  }
                }
                LeaderboardModeAndSpriteResources.field_e[2] = (byte)param3;
                LeaderboardModeAndSpriteResources.field_e[5] = (byte)var7_int;
                LeaderboardModeAndSpriteResources.field_e[1] = (byte)(param3 >> 8);
                LeaderboardModeAndSpriteResources.field_e[0] = (byte)(param3 >> 16);
                LeaderboardModeAndSpriteResources.field_e[3] = (byte)(var7_int >> 16);
                LeaderboardModeAndSpriteResources.field_e[4] = (byte)(var7_int >> 8);
                this.field_g.seek((long)(6 * param2), -76);
                this.field_g.write(LeaderboardModeAndSpriteResources.field_e, 0, 6, -1);
                if (param4 != 2) {
                  return false;
                }
                var8 = 0;
                var9 = 0;
                scanLoop1: while (true) {
                  if (param3 > var8) {
                    boolean decompiledFrameRemainder0 = true;
                    var10 = 0;
                    if (param0) {
                      this.field_d.seek((long)(var7_int * 520), -98);
                      if (param2 > 65535) {
                        try {
                          this.field_d.readFully((byte) -118, LeaderboardModeAndSpriteResources.field_e, 0, 10);
                          decompiledRegionSelector0 = 0;
                        } catch (java.io.EOFException decompiledCaughtParameter0) {
                          decompiledCaughtException = decompiledCaughtParameter0;
                          var14 = (EOFException) (Object) decompiledCaughtException;
                          decompiledRegionSelector0 = 1;
                        }
                        if (decompiledRegionSelector0 != 0) {
                          break scanLoop1;
                        }
                        var10 = (16711680 & LeaderboardModeAndSpriteResources.field_e[6] << 16) + (LeaderboardModeAndSpriteResources.field_e[7] << 8 & 65280) + (LeaderboardModeAndSpriteResources.field_e[8] & 255);
                        var13 = 255 & LeaderboardModeAndSpriteResources.field_e[9];
                        var12 = (LeaderboardModeAndSpriteResources.field_e[5] & 255) + ((LeaderboardModeAndSpriteResources.field_e[4] & 255) << 8);
                        var11 = ((255 & LeaderboardModeAndSpriteResources.field_e[1]) << 16) + ((255 & LeaderboardModeAndSpriteResources.field_e[0]) << 24) - (-(LeaderboardModeAndSpriteResources.field_e[2] << 8 & 65280) - (LeaderboardModeAndSpriteResources.field_e[3] & 255));
                      } else {
                        try {
                          this.field_d.readFully((byte) -118, LeaderboardModeAndSpriteResources.field_e, 0, 8);
                          decompiledRegionSelector1 = 0;
                        } catch (java.io.EOFException decompiledCaughtParameter1) {
                          decompiledCaughtException = decompiledCaughtParameter1;
                          var14 = (EOFException) (Object) decompiledCaughtException;
                          decompiledRegionSelector1 = 1;
                        }
                        if (decompiledRegionSelector1 != 0) {
                          break scanLoop1;
                        }
                        var11 = ((255 & LeaderboardModeAndSpriteResources.field_e[0]) << 8) + (LeaderboardModeAndSpriteResources.field_e[1] & 255);
                        var12 = ((255 & LeaderboardModeAndSpriteResources.field_e[2]) << 8) + (255 & LeaderboardModeAndSpriteResources.field_e[3]);
                        var13 = LeaderboardModeAndSpriteResources.field_e[7] & 255;
                        var10 = (LeaderboardModeAndSpriteResources.field_e[6] & 255) + ((LeaderboardModeAndSpriteResources.field_e[5] << 8 & 65280) + (16711680 & LeaderboardModeAndSpriteResources.field_e[4] << 16));
                      }
                      if ((var11 == param2 &&
                        var12 == var9 &&
                        this.field_c == var13) &&
                        (decompiledFrameRemainder0 = (!(0 <= var10) ||
                        !(this.field_d.length((byte) -95) / 520L >= (long)var10)))) {
                        return false;
                      }
                      if (decompiledFrameRemainder0) {
                        return false;
                      }
                    }
                    if (var10 == 0) {
                      var10 = (int)((this.field_d.length((byte) -95) + 519L) / 520L);
                      param0 = false;
                      if (var10 == 0) {
                        var10++;
                      }
                      if (var7_int == var10) {
                        var10++;
                      }
                    }
                    if (-var8 + param3 <= 512) {
                      var10 = 0;
                    }
                    if (65535 >= param2) {
                      LeaderboardModeAndSpriteResources.field_e[4] = (byte)(var10 >> 16);
                      LeaderboardModeAndSpriteResources.field_e[5] = (byte)(var10 >> 8);
                      LeaderboardModeAndSpriteResources.field_e[3] = (byte)var9;
                      LeaderboardModeAndSpriteResources.field_e[6] = (byte)var10;
                      LeaderboardModeAndSpriteResources.field_e[7] = (byte)this.field_c;
                      LeaderboardModeAndSpriteResources.field_e[1] = (byte)param2;
                      LeaderboardModeAndSpriteResources.field_e[0] = (byte)(param2 >> 8);
                      LeaderboardModeAndSpriteResources.field_e[2] = (byte)(var9 >> 8);
                      this.field_d.seek((long)(520 * var7_int), 23);
                      this.field_d.write(LeaderboardModeAndSpriteResources.field_e, 0, 8, param4 ^ -3);
                      var11 = param3 - var8;
                      if (var11 > 512) {
                        var11 = 512;
                      }
                      this.field_d.write(param1, var8, var11, -1);
                      var8 = var8 + var11;
                    } else {
                      LeaderboardModeAndSpriteResources.field_e[5] = (byte)var9;
                      LeaderboardModeAndSpriteResources.field_e[2] = (byte)(param2 >> 8);
                      LeaderboardModeAndSpriteResources.field_e[9] = (byte)this.field_c;
                      LeaderboardModeAndSpriteResources.field_e[3] = (byte)param2;
                      LeaderboardModeAndSpriteResources.field_e[1] = (byte)(param2 >> 16);
                      LeaderboardModeAndSpriteResources.field_e[4] = (byte)(var9 >> 8);
                      LeaderboardModeAndSpriteResources.field_e[8] = (byte)var10;
                      LeaderboardModeAndSpriteResources.field_e[7] = (byte)(var10 >> 8);
                      LeaderboardModeAndSpriteResources.field_e[6] = (byte)(var10 >> 16);
                      LeaderboardModeAndSpriteResources.field_e[0] = (byte)(param2 >> 24);
                      this.field_d.seek((long)(var7_int * 520), 108);
                      this.field_d.write(LeaderboardModeAndSpriteResources.field_e, 0, 10, -1);
                      var11 = param3 - var8;
                      if (var11 > 510) {
                        var11 = 510;
                      }
                      this.field_d.write(param1, var8, var11, -1);
                      var8 = var8 + var11;
                    }
                    var9++;
                    var7_int = var10;
                    continue;
                  }
                  break;
                }
                return true;
              } catch (java.io.IOException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var7 = (IOException) (Object) decompiledCaughtException;
                return false;
              }
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_74_0 = var6_ref;
            stackIn_74_1 = new StringBuilder().append("hc.E(").append(param0).append(',');
            if (param1 == null) {
              stackIn_75_2 = "null";
            } else {
              stackIn_75_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_74_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_a = "Achievements";
        field_f = -1;
        field_h = new LoginCredentialType(2);
        field_b = new EmailValidationError();
        field_e = "Instructions";
    }
}
