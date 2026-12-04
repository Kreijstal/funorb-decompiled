/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SectorCacheStore {
    static int field_c;
    private int field_a;
    private int field_e;
    static String field_g;
    private BufferedRandomAccessFile field_f;
    private BufferedRandomAccessFile field_d;
    static RenderSprite[] explosionSprites;

    public static void clearStaticReferences(int param0) {
        if (param0 >= -121) {
          field_g = (String) null;
        }
        explosionSprites = null;
        field_g = null;
    }

    public final String toString() {
        return "" + this.field_a;
    }

    final static void closeClientArchiveServices(int param0) {
        try {
          Throwable decompiledCaughtException = null;
          int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
          try {
            if (param0 != -18535) {
              field_g = (String) null;
            }
            if (null != MaskedPasswordFieldPainter.field_r) {
              MaskedPasswordFieldPainter.field_r.close((byte) -108);
            }
            if (ConfirmedEmailAvailabilityValidator.field_m != null) {
              ConfirmedEmailAvailabilityValidator.field_m.shutdown((byte) -85);
            }
            if (null != FramebufferEffect.field_e) {
              try {
                FramebufferEffect.field_e.close((byte) 106);
              } catch (java.io.IOException decompiledCaughtParameter0) {
                decompiledCaughtException = decompiledCaughtParameter0;
                IOException iOException = (IOException) (Object) decompiledCaughtException;
              }
            }
            if (null != WhirlpoolHasher.field_i) {
              for (int var1_int = 0; WhirlpoolHasher.field_i.length > var1_int; var1_int++) {
                if (WhirlpoolHasher.field_i[var1_int] != null) {
                  try {
                    WhirlpoolHasher.field_i[var1_int].close((byte) 106);
                  } catch (java.io.IOException decompiledCaughtParameter1) {
                    decompiledCaughtException = decompiledCaughtParameter1;
                    IOException var2 = (IOException) (Object) decompiledCaughtException;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            RuntimeException var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "bl.A(" + param0 + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final byte[] read(int param0, int param1) {
        try {
          Object var3 = null;
          int var10 = 0;
          int var11 = 0;
          int var12 = 0;
          int var13 = 0;
          int var14 = 0;
          Throwable var17 = null;
          int var18 = AceOfSkies.obfuscationControl ? 1 : 0;
          Object var3_ref = this.field_f;
          synchronized (var3_ref) {
            try {
              if ((long)(6 * param0 + 6) > this.field_d.length(param1 ^ -149)) {
                return null;
              }
              this.field_d.seek(true, (long)(param0 * 6));
              this.field_d.readFully(param1 - 255, 6, SavedGameEntry.field_i, 0);
              int var4_int = (param1 & SavedGameEntry.field_i[2]) + ((65280 & SavedGameEntry.field_i[1] << 8) + (SavedGameEntry.field_i[0] << 16 & 16711680));
              int var5 = (255 & SavedGameEntry.field_i[5]) + (((255 & SavedGameEntry.field_i[3]) << 16) + ((255 & SavedGameEntry.field_i[4]) << 8));
              if (var4_int < 0) {
                return null;
              }
              if (var4_int > this.field_e) {
                return null;
              }
              if (var5 <= 0) {
                return null;
              }
              if (this.field_f.length(-93) / 520L < (long)var5) {
                return null;
              }
              byte[] var6 = new byte[var4_int];
              int var7 = 0;
              int var8 = 0;
              while (var7 < var4_int) {
                if (0 == var5) {
                  Object stackIn_21_0 = null;
                  return (byte[]) (stackIn_21_0);
                }
                this.field_f.seek(true, (long)(var5 * 520));
                int var9 = -var7 + var4_int;
                if (param0 > 65535) {
                  if (var9 > 510) {
                    var9 = 510;
                  }
                  var14 = 10;
                  this.field_f.readFully(param1 ^ 255, var9 + var14, SavedGameEntry.field_i, 0);
                  var11 = (255 & SavedGameEntry.field_i[5]) + (65280 & SavedGameEntry.field_i[4] << 8);
                  var10 = (SavedGameEntry.field_i[3] & 255) + (65280 & SavedGameEntry.field_i[2] << 8) + (((255 & SavedGameEntry.field_i[0]) << 24) + (SavedGameEntry.field_i[1] << 16 & 16711680));
                  var13 = SavedGameEntry.field_i[9] & 255;
                  var12 = (255 & SavedGameEntry.field_i[8]) + ((SavedGameEntry.field_i[6] << 16 & 16711680) + (SavedGameEntry.field_i[7] << 8 & 65280));
                } else {
                  var14 = 8;
                  if (512 < var9) {
                    var9 = 512;
                  }
                  this.field_f.readFully(0, var14 + var9, SavedGameEntry.field_i, 0);
                  var10 = (255 & SavedGameEntry.field_i[1]) + ((SavedGameEntry.field_i[0] & 255) << 8);
                  var11 = (SavedGameEntry.field_i[3] & 255) + (65280 & SavedGameEntry.field_i[2] << 8);
                  var13 = SavedGameEntry.field_i[7] & 255;
                  var12 = (SavedGameEntry.field_i[4] << 16 & 16711680) + (((SavedGameEntry.field_i[5] & 255) << 8) + (255 & SavedGameEntry.field_i[6]));
                }
                if (param0 != var10) {
                  return null;
                }
                if (var8 != var11) {
                  return null;
                }
                if (var13 != this.field_a) {
                  Object stackIn_38_0 = null;
                  return (byte[]) (stackIn_38_0);
                }
                if (var12 < 0) {
                  return null;
                }
                if ((long)var12 > this.field_f.length(-92) / 520L) {
                  return null;
                }
                int var15 = var9 + var14;
                for (int var16 = var14; var15 > var16; var16++) {
                  int incrementValue$2 = var7;
                  var7++;
                  var6[incrementValue$2] = SavedGameEntry.field_i[var16];
                }
                var5 = var12;
                var8++;
              }
              byte[] stackIn_51_0 = var6;
              return stackIn_51_0;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              Throwable decompiledCaughtException = decompiledCaughtParameter0;
              IOException var4 = (IOException) (Object) decompiledCaughtException;
              Object stackIn_54_0 = null;
              return (byte[]) (stackIn_54_0);
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int getFrameRateLimit(int param0) {
        if (param0 <= 55) {
          SectorCacheStore.clearStaticReferences(54);
        }
        return (int)(1000000000L / AccountResultAndClientResetState.field_b);
    }

    SectorCacheStore(int param0, BufferedRandomAccessFile param1, BufferedRandomAccessFile param2, int param3) {
        this.field_f = null;
        this.field_e = 65000;
        this.field_d = null;
        try {
          this.field_f = param1;
          this.field_e = param3;
          this.field_a = param0;
          this.field_d = param2;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "bl.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final boolean write(int param0, int param1, int param2, byte[] param3) {
        Throwable var7 = null;
        boolean stackIn_10_0 = false;
        String stackIn_16_2 = null;
        try {
          if (param1 != 255) {
            byte[] var8 = (byte[]) null;
            this.write(75, 38, -78, (byte[]) null);
          }
          Object var5 = this.field_f;
          synchronized (var5) {
            if (param0 >= 0 &&
              param0 <= this.field_e) {
              boolean var6 = (this.writeSectorChain(param2, param0, true, param3, 2));
              if (!var6) {
                var6 = (this.writeSectorChain(param2, param0, false, param3, 2));
              }
              stackIn_10_0 = var6;
            } else {
              throw new IllegalArgumentException();
            }
          }
          return (stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_15_0 = var5_ref;
          StringBuilder stackIn_15_1 = new StringBuilder().append("bl.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static Sprite[] buildDecodedRgbOrArgbSprites(int param0) {
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        Sprite[] var1 = new Sprite[SingleChildWidgetContainer.field_t];
        for (int var2 = 0; SingleChildWidgetContainer.field_t > var2; var2++) {
          int var3 = SpriteWidthAndTextureCoordinateState.field_b[var2] * LegacyOpenGlCubeTextureProvider.field_e[var2];
          byte[] var21 = IndexedSpritePixelScratch.field_a[var2];
          if (!LegacyOpenGlCubeTexture.field_k[var2]) {
            int[] var10 = new int[var3];
            int[] var22 = var10;
            for (int var6 = 0; var3 > var6; var6++) {
              var10[var6] = ProceduralTextureNode.field_e[CanvasListenerRegistration.bitwiseAnd((int) var21[var6], 255)];
            }
            var1[var2] = new Sprite(SpriteDecodeWidthAndCanvasPaintState.field_a, JaggrabDownloader.field_i, FullscreenNoticeType.field_a[var2], RidgedNoiseVolume.field_j[var2], SpriteWidthAndTextureCoordinateState.field_b[var2], LegacyOpenGlCubeTextureProvider.field_e[var2], var22);
          } else {
            byte[] var15 = PerlinNoiseGenerator.field_p[var2];
            byte[] var11 = var15;
            byte[] var9 = var11;
            byte[] var5 = var9;
            int[] var17 = new int[var3];
            int[] var13 = var17;
            int[] var6_ref_int__ = var13;
            for (int var7 = 0; var3 > var7; var7++) {
              var6_ref_int__[var7] = TextFieldValidator.bitwiseOr(CanvasListenerRegistration.bitwiseAnd(-16777216, var15[var7] << 24), ProceduralTextureNode.field_e[CanvasListenerRegistration.bitwiseAnd(255, (int) var21[var7])]);
            }
            var1[var2] = (Sprite) ((Object) new ArgbSprite(SpriteDecodeWidthAndCanvasPaintState.field_a, JaggrabDownloader.field_i, FullscreenNoticeType.field_a[var2], RidgedNoiseVolume.field_j[var2], SpriteWidthAndTextureCoordinateState.field_b[var2], LegacyOpenGlCubeTextureProvider.field_e[var2], var17));
          }
        }
        if (param0 > -79) {
          return (Sprite[]) null;
        }
        OpenGlUnderwaterEffect.clearSpriteDecodeBuffers(1);
        return var1;
    }

    final static IndexedSprite loadFirstBitmapSpriteById(byte param0, int param1, ResourceArchive param2, int param3) {
        String stackIn_9_2 = null;
        try {
          if (param0 > -89) {
            SectorCacheStore.getFrameRateLimit(63);
          }
          if (GuestPlayConfirmationForm.decodeArchivedSpriteSheet(param2, (byte) -127, param1, param3)) {
            return CheckboxWidget.buildFirstDecodedIndexedSprite(15636);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_8_0 = var4;
          StringBuilder stackIn_8_1 = new StringBuilder().append("bl.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean writeSectorChain(int param0, int param1, boolean param2, byte[] param3, int param4) {
        try {
          String stackIn_72_2 = null;
          boolean decompiledRegionSelector0 = false;
          boolean decompiledRegionSelector1 = false;
          Throwable decompiledCaughtException = null;
          int var7_int = 0;
          int var11 = 0;
          int var12 = 0;
          int var13 = 0;
          EOFException var14 = null;
          int var16 = AceOfSkies.obfuscationControl ? 1 : 0;
          try {
            Object var6 = this.field_f;
            synchronized (var6) {
              try {
                if (param2) {
                  if (this.field_d.length(param4 + 79) < (long)(param0 * 6 + 6)) {
                    return false;
                  }
                  this.field_d.seek(true, (long)(6 * param0));
                  this.field_d.readFully(0, 6, SavedGameEntry.field_i, 0);
                  var7_int = (255 & SavedGameEntry.field_i[5]) + (65280 & SavedGameEntry.field_i[4] << 8) + (SavedGameEntry.field_i[3] << 16 & 16711680);
                  if (0 >= var7_int ||
                    !((this.field_f.length(116) / 520L) >= (long)var7_int)) {
                    return false;
                  }
                } else {
                  var7_int = (int)((519L + this.field_f.length(param4 - 109)) / 520L);
                  if (var7_int == 0) {
                    var7_int = 1;
                  }
                }
                SavedGameEntry.field_i[4] = (byte)(var7_int >> 8);
                SavedGameEntry.field_i[0] = (byte)(param1 >> 16);
                SavedGameEntry.field_i[1] = (byte)(param1 >> 8);
                SavedGameEntry.field_i[3] = (byte)(var7_int >> 16);
                SavedGameEntry.field_i[param4] = (byte)param1;
                SavedGameEntry.field_i[5] = (byte)var7_int;
                this.field_d.seek(true, (long)(6 * param0));
                this.field_d.write(6, SavedGameEntry.field_i, 0, 120);
                int var8 = 0;
                int var9 = 0;
                scanLoop1: while (true) {
                  if (param1 > var8) {
                    boolean decompiledFrameRemainder0 = true;
                    int var10 = 0;
                    if (param2) {
                      this.field_f.seek(true, (long)(var7_int * 520));
                      if (param0 > 65535) {
                        try {
                          this.field_f.readFully(0, 10, SavedGameEntry.field_i, 0);
                          decompiledRegionSelector0 = false;
                        } catch (java.io.EOFException decompiledCaughtParameter0) {
                          decompiledCaughtException = decompiledCaughtParameter0;
                          var14 = (EOFException) (Object) decompiledCaughtException;
                          decompiledRegionSelector0 = true;
                        }
                        if (decompiledRegionSelector0) {
                          break scanLoop1;
                        }
                        var10 = ((SavedGameEntry.field_i[6] & 255) << 16) + (((SavedGameEntry.field_i[7] & 255) << 8) + (SavedGameEntry.field_i[8] & 255));
                        var12 = (SavedGameEntry.field_i[4] << 8 & 65280) + (255 & SavedGameEntry.field_i[5]);
                        var13 = SavedGameEntry.field_i[9] & 255;
                        var11 = (-16777216 & SavedGameEntry.field_i[0] << 24) + ((255 & SavedGameEntry.field_i[1]) << 16) - (-(SavedGameEntry.field_i[2] << 8 & 65280) - (255 & SavedGameEntry.field_i[3]));
                      } else {
                        try {
                          this.field_f.readFully(0, 8, SavedGameEntry.field_i, 0);
                          decompiledRegionSelector1 = false;
                        } catch (java.io.EOFException decompiledCaughtParameter1) {
                          decompiledCaughtException = decompiledCaughtParameter1;
                          var14 = (EOFException) (Object) decompiledCaughtException;
                          decompiledRegionSelector1 = true;
                        }
                        if (decompiledRegionSelector1) {
                          break scanLoop1;
                        }
                        var12 = (65280 & SavedGameEntry.field_i[2] << 8) + (255 & SavedGameEntry.field_i[3]);
                        var13 = SavedGameEntry.field_i[7] & 255;
                        var10 = (SavedGameEntry.field_i[6] & 255) + ((SavedGameEntry.field_i[4] & 255) << 16) + (65280 & SavedGameEntry.field_i[5] << 8);
                        var11 = (65280 & SavedGameEntry.field_i[0] << 8) + (SavedGameEntry.field_i[1] & 255);
                      }
                      if (param0 == var11 &&
                        var9 == var12 &&
                        var13 == this.field_a &&
                        (decompiledFrameRemainder0 = (!(var10 >= 0) ||
                        !((long)var10 <= this.field_f.length(121) / 520L)))) {
                        return false;
                      }
                      if (decompiledFrameRemainder0) {
                        return false;
                      }
                    }
                    if (0 == var10) {
                      var10 = (int)((519L + this.field_f.length(64)) / 520L);
                      param2 = false;
                      if (var10 == 0) {
                        var10++;
                      }
                      if (var7_int == var10) {
                        var10++;
                      }
                    }
                    if (512 >= param1 - var8) {
                      var10 = 0;
                    }
                    if (65535 < param0) {
                      SavedGameEntry.field_i[8] = (byte)var10;
                      SavedGameEntry.field_i[0] = (byte)(param0 >> 24);
                      SavedGameEntry.field_i[5] = (byte)var9;
                      SavedGameEntry.field_i[7] = (byte)(var10 >> 8);
                      SavedGameEntry.field_i[2] = (byte)(param0 >> 8);
                      SavedGameEntry.field_i[3] = (byte)param0;
                      SavedGameEntry.field_i[6] = (byte)(var10 >> 16);
                      SavedGameEntry.field_i[4] = (byte)(var9 >> 8);
                      SavedGameEntry.field_i[1] = (byte)(param0 >> 16);
                      SavedGameEntry.field_i[9] = (byte)this.field_a;
                      this.field_f.seek(true, (long)(var7_int * 520));
                      this.field_f.write(10, SavedGameEntry.field_i, 0, 108);
                      var11 = param1 - var8;
                      if (510 < var11) {
                        var11 = 510;
                      }
                      this.field_f.write(var11, param3, var8, 105);
                      var8 = var8 + var11;
                    } else {
                      SavedGameEntry.field_i[1] = (byte)param0;
                      SavedGameEntry.field_i[2] = (byte)(var9 >> 8);
                      SavedGameEntry.field_i[4] = (byte)(var10 >> 16);
                      SavedGameEntry.field_i[0] = (byte)(param0 >> 8);
                      SavedGameEntry.field_i[6] = (byte)var10;
                      SavedGameEntry.field_i[5] = (byte)(var10 >> 8);
                      SavedGameEntry.field_i[7] = (byte)this.field_a;
                      SavedGameEntry.field_i[3] = (byte)var9;
                      this.field_f.seek(true, (long)(520 * var7_int));
                      this.field_f.write(8, SavedGameEntry.field_i, 0, 84);
                      var11 = -var8 + param1;
                      if (512 < var11) {
                        var11 = 512;
                      }
                      this.field_f.write(var11, param3, var8, param4 ^ 101);
                      var8 = var8 + var11;
                    }
                    var7_int = var10;
                    var9++;
                    continue;
                  }
                  break;
                }
                return true;
              } catch (java.io.IOException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                IOException var7 = (IOException) (Object) decompiledCaughtException;
                return false;
              }
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter3) {
            decompiledCaughtException = decompiledCaughtParameter3;
            RuntimeException var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_71_0 = var6_ref;
            StringBuilder stackIn_71_1 = new StringBuilder().append("bl.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_72_2 = "null";
            } else {
              stackIn_72_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param4).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
