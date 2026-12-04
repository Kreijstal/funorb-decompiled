/*
 * Decompiled by CFR-JS 0.4.0.
 */
class PacketBuffer extends IntrusiveNode {
    int position;
    static String field_r;
    static String[] field_l;
    static WidgetTransitionPhase field_i;
    static String field_q;
    static IndexedSprite[] field_j;
    static MultiStateSpriteButton field_n;
    static int field_p;
    byte[] payload;
    static ResourceArchive field_k;

    final static void drawClippedTintedMask(int param0, int param1, byte param2, RgbSprite param3, int param4, int param5) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var12Lifetime1;
        int var12Lifetime2;
        try {
          param0 = param0 + param3.field_A;
          param1 = param1 + param3.field_w;
          var6_int = param1 + SoftwareRasterizer.field_i * param0;
          var7 = 0;
          var8 = param3.field_v;
          var9 = param3.field_y;
          var10 = SoftwareRasterizer.field_i - var9;
          var11 = 0;
          if (SoftwareRasterizer.field_f > param0) {
            var12 = -param0 + SoftwareRasterizer.field_f;
            var7 = var7 + var12 * var9;
            var6_int = var6_int + var12 * SoftwareRasterizer.field_i;
            param0 = SoftwareRasterizer.field_f;
            var8 = var8 - var12;
          }
          if (SoftwareRasterizer.field_j > param1) {
            var12Lifetime1 = SoftwareRasterizer.field_j - param1;
            var6_int = var6_int + var12Lifetime1;
            var9 = var9 - var12Lifetime1;
            var10 = var10 + var12Lifetime1;
            var7 = var7 + var12Lifetime1;
            param1 = SoftwareRasterizer.field_j;
            var11 = var11 + var12Lifetime1;
          }
          if (SoftwareRasterizer.field_e < param0 + var8) {
            var8 = var8 - (var8 + (param0 - SoftwareRasterizer.field_e));
          }
          if (param2 > -60) {
            return;
          }
          if (SoftwareRasterizer.field_h < (var9 + param1)) {
            var12Lifetime2 = -SoftwareRasterizer.field_h + param1 + var9;
            var10 = var10 + var12Lifetime2;
            var11 = var11 + var12Lifetime2;
            var9 = var9 - var12Lifetime2;
          }
          if (var9 > 0 &&
            var8 > 0) {
            if (param5 != 256) {
              DungeonRoomPreviewState.blitTintedSpriteWithOpacity(param4, 0, 0, var7, param3.field_B, var10, param5, var11, 0, 0, 0, 105, SoftwareRasterizer.field_b, var9, var6_int, var8);
              if (DungeonAssault.field_K == 0) {
                return;
              }
            }
            AgeValidator.drawAdditivelyTintedSpriteMask(SoftwareRasterizer.field_b, 0, false, var8, var9, param4, 0, var10, var6_int, var7, var11, 0, 0, 0, param3.field_B);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("ec.MA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void writeShort(int value, int obfuscationGuard) {
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)(value >> 8);
          if (obfuscationGuard > -84) {
            this.readUnsignedMedium(-64);
          }
          fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)value;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ec.VA(" + value + ',' + obfuscationGuard + ')');
        }
    }

    private final static int encodeCp1252(int param0, int param1, byte[] param2, int param3, int param4, CharSequence param5) {
        int stackIn_3_0 = 0;
        int stackIn_187_0 = 0;
        RuntimeException stackIn_191_0 = null;
        StringBuilder stackIn_191_1 = null;
        String stackIn_192_2 = null;
        StringBuilder stackIn_195_1 = null;
        String stackIn_196_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = DungeonAssault.field_K;
        try {
          var6_int = -param1 + param0;
          var7 = 0;
          if (param3 != -1) {
            stackIn_3_0 = 1;
            return stackIn_3_0;
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var6_int <= var7))) {
            var8 = param5.charAt(var7 + param1);
            stackIn_187_0 = -1;
            if (var9 == 0) {
              regionExit1: {
                if ((stackIn_187_0 <= ~var8 ||
                  var8 >= 128) &&
                  (var8 < 160 ||
                  var8 > 255)) {
                  switch (var8) {
                    case 402:
                      param2[var7 + param4] = (byte) -125;
                      break regionExit1;
                    case 8224:
                      param2[var7 + param4] = (byte) -122;
                      break regionExit1;
                    case 8225:
                      param2[var7 + param4] = (byte) -121;
                      break regionExit1;
                    default:
                      switch (var8) {
                        case 8249:
                          param2[param4 + var7] = (byte) -117;
                          break regionExit1;
                        case 8216:
                          param2[param4 + var7] = (byte) -111;
                          break regionExit1;
                        case 8221:
                          param2[param4 + var7] = (byte) -108;
                          break regionExit1;
                        case 8226:
                          param2[param4 + var7] = (byte) -107;
                          break regionExit1;
                        case 8212:
                          param2[param4 + var7] = (byte) -105;
                          break regionExit1;
                        case 732:
                          param2[var7 + param4] = (byte) -104;
                          break regionExit1;
                        case 353:
                          param2[param4 + var7] = (byte) -102;
                          break regionExit1;
                        default:
                          param2[var7 + param4] = (byte) 63;
                          break regionExit1;
                        case 376:
                          param2[param4 + var7] = (byte) -97;
                          break regionExit1;
                        case 382:
                          param2[var7 + param4] = (byte) -98;
                          break regionExit1;
                        case 339:
                          param2[param4 + var7] = (byte) -100;
                          break regionExit1;
                        case 8250:
                          param2[param4 + var7] = (byte) -101;
                          break regionExit1;
                        case 8482:
                          param2[var7 + param4] = (byte) -103;
                          break regionExit1;
                        case 8211:
                          param2[var7 + param4] = (byte) -106;
                          break regionExit1;
                        case 8220:
                          param2[var7 + param4] = (byte) -109;
                          break regionExit1;
                        case 8217:
                          param2[param4 + var7] = (byte) -110;
                          break regionExit1;
                        case 381:
                          param2[var7 + param4] = (byte) -114;
                          break regionExit1;
                        case 338:
                          param2[var7 + param4] = (byte) -116;
                          break regionExit1;
                      }
                    case 352:
                      param2[param4 + var7] = (byte) -118;
                      break regionExit1;
                    case 8240:
                      param2[var7 + param4] = (byte) -119;
                      break regionExit1;
                    case 710:
                      param2[param4 + var7] = (byte) -120;
                      break regionExit1;
                    case 8230:
                      param2[param4 + var7] = (byte) -123;
                      break regionExit1;
                    case 8222:
                      param2[var7 + param4] = (byte) -124;
                      break regionExit1;
                    case 8218:
                      param2[var7 + param4] = (byte) -126;
                      break regionExit1;
                    case 8364:
                      param2[param4 + var7] = (byte) -128;
                      break regionExit1;
                  }
                }
                param2[param4 + var7] = (byte)var8;
              }
              var7++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_187_0 = var6_int;
          }
          return stackIn_187_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_191_0 = var6;
          stackIn_191_1 = new StringBuilder().append("ec.QA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_192_2 = "null";
          } else {
            stackIn_192_2 = "{...}";
          }
          stackIn_195_1 = ((StringBuilder) (Object) stackIn_191_1).append(stackIn_192_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_196_2 = "null";
          } else {
            stackIn_196_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_191_0), ((StringBuilder) (Object) stackIn_195_1).append(stackIn_196_2).append(')').toString());
        }
    }

    final void writeByte(int obfuscationGuard, int value) {
        int fieldTemp$1 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (obfuscationGuard != 6) {
            this.writeVarInt(-27, -85);
          }
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)value;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ec.U(" + obfuscationGuard + ',' + value + ')');
        }
    }

    final void writeLong40(long value, int obfuscationGuard) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte)(int)(value >> 32);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(int)(value >> 24);
          fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)(int)(value >> 16);
          fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)(int)(value >> 8);
          fieldTemp$4 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$4] = (byte)(int)value;
          if (obfuscationGuard != 836) {
            this.backpatchByteLength(-37, -35);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.RA(" + value + ',' + obfuscationGuard + ')');
        }
    }

    final void encryptXtea(int[] param0, boolean param1) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = DungeonAssault.field_K;
        try {
          var3_int = this.position / 8;
          this.position = 0;
          var4 = 0;
          if (!param1) {
            field_n = (MultiStateSpriteButton) null;
          }
          while (var3_int > var4) {
            var5 = this.readInt(-56);
            var6 = this.readInt(-54);
            var7 = 0;
            var8 = -1640531527;
            if (var10 != 0) {
              return;
            }
            var9 = 32;
            while (true) {
              incrementValue$0 = var9;
              var9--;
              if (incrementValue$0 > 0) {
                var5 = var5 + (var6 + (var6 << 4 ^ var6 >>> 5) ^ param0[3 & var7] + var7);
                var7 = var7 + var8;
                var6 = var6 + (var5 + (var5 >>> 5 ^ var5 << 4) ^ param0[1138753539 & var7 >>> 11] + var7);
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt((byte) 63, var5);
            this.writeInt((byte) 63, var6);
            var4++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ec.N(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final void writeBase38String(String param0, byte param1) {
        int stackIn_32_0 = 0;
        int stackIn_32_1 = 0;
        RuntimeException stackIn_39_0 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var3_long = 0L;
        RuntimeException var3 = null;
        long var5 = 0L;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = DungeonAssault.field_K;
        try {
          var3_long = 0L;
          var5 = 0L;
          var7 = param0.length();
          var8 = 19;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var8 < 0))) {
            var3_long = var3_long * 38L;
            stackIn_32_0 = ~var7;
            stackIn_32_1 = ~var8;
            if (var10 == 0) {
              if (stackIn_32_0 < stackIn_32_1) {
                var9 = param0.charAt(var8);
                if (var9 >= 65 &&
                  var9 <= 90) {
                  var3_long = var3_long + (long)(var9 - 63);
                } else {
                  if (var9 >= 97 &&
                    122 >= var9) {
                    var3_long = var3_long + (long)(2 + var9 - 97);
                  } else {
                    if (var9 < 48 ||
                      var9 > 57) {
                      var3_long = var3_long + 1L;
                    } else {
                      var3_long = var3_long + (long)(-48 + (28 + var9));
                    }
                  }
                }
              }
              if (var8 == 10) {
                var5 = var3_long;
                var3_long = 0L;
              }
              var8--;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            this.writeLong56(var3_long, (byte) -123);
            this.writeLong56(var5, (byte) -104);
            stackIn_32_0 = param1;
            stackIn_32_1 = 84;
          }
          if (stackIn_32_0 <= stackIn_32_1) {
            this.readLong((byte) 18);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_39_0 = var3;
          stackIn_39_1 = new StringBuilder().append("ec.DB(");
          if (param0 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_39_0), ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void writeLong56(long param0, byte param1) {
        int fieldTemp$7 = 0;
        int fieldTemp$8 = 0;
        int fieldTemp$9 = 0;
        int fieldTemp$10 = 0;
        int fieldTemp$11 = 0;
        int fieldTemp$12 = 0;
        int fieldTemp$13 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          fieldTemp$7 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$7] = (byte)(int)(param0 >> 48);
          fieldTemp$8 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$8] = (byte)(int)(param0 >> 40);
          fieldTemp$9 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$9] = (byte)(int)(param0 >> 32);
          fieldTemp$10 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$10] = (byte)(int)(param0 >> 24);
          fieldTemp$11 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$11] = (byte)(int)(param0 >> 16);
          if (param1 >= -26) {
            field_l = (String[]) null;
          }
          fieldTemp$12 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$12] = (byte)(int)(param0 >> 8);
          fieldTemp$13 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$13] = (byte)(int)param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var4), "ec.FB(" + param0 + ',' + param1 + ')');
        }
    }

    final void padWithZeros(int obfuscationGuard, int endPosition) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = DungeonAssault.field_K;
        try {
          if (obfuscationGuard != 3) {
            field_p = 126;
          }
          while (this.position < endPosition) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            this.payload[fieldTemp$0] = (byte) 0;
            if (var4 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ec.T(" + obfuscationGuard + ',' + endPosition + ')');
        }
    }

    final static IndexedSprite buildFirstDecodedIndexedSprite(int param0) {
        IndexedSprite stackIn_1_0 = null;
        RuntimeException decompiledCaughtException = null;
        IndexedSprite var1 = null;
        RuntimeException var1_ref = null;
        try {
          var1 = new IndexedSprite(FindDragonDialog.field_x, DualLinkHashTable.field_i, MusicPatchPcmStream.field_t[0], RichTextLayout.field_g[0], DecodedSpriteMetrics.field_f[param0], DialControlRenderer.field_k[0], DecodedSpritePixelBuffers.field_q[0], CachedResourceArchiveFactory.field_b);
          SpriteDecodeBufferCleanup.clearDecodedSpriteBuffers(500);
          stackIn_1_0 = var1;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var1_ref), "ec.CB(" + param0 + ')');
        }
    }

    final long readLong56(byte obfuscationGuard) {
        long stackIn_1_0 = 0L;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        long var3 = 0L;
        long var5 = 0L;
        try {
          var2_int = -31 / ((obfuscationGuard + 24) / 58);
          var3 = (long)this.readUnsignedMedium(-112) & 4294967295L;
          var5 = 4294967295L & (long)this.readInt(-111);
          stackIn_1_0 = (var3 << 32) + var5;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.SA(" + obfuscationGuard + ')');
        }
    }

    final void writeLong(int param0, long param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        int fieldTemp$4 = 0;
        int fieldTemp$5 = 0;
        int fieldTemp$6 = 0;
        int fieldTemp$7 = 0;
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte)(int)(param1 >> 56);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(int)(param1 >> 48);
          fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)(int)(param1 >> 40);
          fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)(int)(param1 >> 32);
          fieldTemp$4 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$4] = (byte)(int)(param1 >> 24);
          fieldTemp$5 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$5] = (byte)(int)(param1 >> 16);
          fieldTemp$6 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$6] = (byte)(int)(param1 >> 8);
          fieldTemp$7 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$7] = (byte)(int)param1;
          if (param0 <= 26) {
            this.readUnsignedShort(3);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.EB(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_n = null;
        field_k = null;
        field_r = null;
        field_l = null;
        if (param0 != 25) {
          return;
        }
        try {
          field_i = null;
          field_q = null;
          field_j = null;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.S(" + param0 + ')');
        }
    }

    final int readInt(int obfuscationGuard) {
        RuntimeException var2 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (obfuscationGuard > -29) {
            this.readUnsignedMedium(30);
          }
          this.position = this.position + 4;
          stackIn_4_0 = (this.payload[this.position - 2] << 8 & 65280) + ((this.payload[-3 + this.position] & 255) << 16) + ((this.payload[this.position - 4] << 24 & -16777216) + (this.payload[this.position - 1] & 255));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.BA(" + obfuscationGuard + ')');
        }
    }

    final int readSignedMedium(byte obfuscationGuard) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int stackIn_3_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = 90 % ((-5 - obfuscationGuard) / 62);
          this.position = this.position + 3;
          var3 = (this.payload[-1 + this.position] & 255) + ((this.payload[this.position - 3] & 255) << 16) + ((this.payload[-2 + this.position] & 255) << 8);
          if (var3 > 8388607) {
            var3 = var3 - 16777216;
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.OA(" + obfuscationGuard + ')');
        }
    }

    final void writeSignedSmart(int param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < ~param1 &&
            param1 >= -64) {
            this.writeByte(6, 64 + param1);
            return;
          }
          if (param1 < 16384 &&
            -16384 <= param1) {
            this.writeShort(param1 + 49152, -104);
            return;
          }
          throw new IllegalArgumentException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ec.KA(" + param0 + ',' + param1 + ')');
        }
    }

    final String readPrefixedString(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        String stackIn_11_0 = null;
        String stackIn_13_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          var2_int = this.payload[fieldTemp$0];
          if (var2_int != 0) {
            throw new IllegalStateException("");
          }
          var3 = this.position;
          if (param0 != -21030) {
            field_p = 56;
          }
          do {
            fieldTemp$1 = this.position;
            this.position = this.position + 1;
          } while (0 != this.payload[fieldTemp$1]);
          var4 = -1 + (this.position - var3);
          if (var4 != 0) {
            stackIn_13_0 = MidiNoteMask.decodeCp1252String((byte) -24, this.payload, var4, var3);
            return stackIn_13_0;
          }
          stackIn_11_0 = "";
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.BB(" + param0 + ')');
        }
    }

    final void readBytes(byte param0, int param1, int param2, byte[] param3) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = DungeonAssault.field_K;
        try {
          var5_int = param1;
          while (param1 + param2 > var5_int) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            param3[var5_int] = this.payload[fieldTemp$0];
            var5_int++;
            if (var6 != 0) {
              return;
            }
          }
          if (param0 >= -86) {
            this.payload = (byte[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("ec.NA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static void loadGameInterfaceText(ResourceArchive param0, boolean param1) {
        class GameTextLoader {
            RuntimeException stackIn_2776_0;
            StringBuilder stackIn_2776_1;
            String stackIn_2777_2;
            boolean stackIn_2785_0;
            RuntimeException decompiledCaughtException;
            byte[] var2;
            RuntimeException var2_ref;
            int var3;
            ResourceArchive param0;
            boolean param1;
            boolean finished;
            GameTextLoader(ResourceArchive initialParam0, boolean initialParam1) {
                this.param0 = initialParam0;
                this.param1 = initialParam1;
                this.stackIn_2776_0 = null;
                this.stackIn_2776_1 = null;
                this.stackIn_2777_2 = null;
                this.stackIn_2785_0 = false;
                this.decompiledCaughtException = null;
                this.var2 = null;
                this.var2_ref = null;
                this.var3 = 0;
            }
            void loadAchievementsInstructionsAndAdventurerNames() throws java.lang.RuntimeException {
                DungeonLocalizationResources.field_d = param0;
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_game_name", false);
                if (var2 != null) {
                  RememberedLoginMethod.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_benefits,0", false);
                if (var2 != null) {
                  SpriteFrameSkin.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_benefits,1", false);
                if (null != var2) {
                  SpriteFrameSkin.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_benefits,2", false);
                if (var2 != null) {
                  SpriteFrameSkin.field_b[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_benefits,3", false);
                if (null != var2) {
                  SpriteFrameSkin.field_b[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,0", false);
                if (null != var2) {
                  FindDragonDialog.field_o[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,1", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,2", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,3", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,4", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,5", param1);
                if (null != var2) {
                  FindDragonDialog.field_o[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,6", false);
                if (null != var2) {
                  FindDragonDialog.field_o[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,7", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,8", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,9", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,10", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[10] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,11", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[11] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,12", false);
                if (null != var2) {
                  FindDragonDialog.field_o[12] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,13", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[13] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,14", false);
                if (null != var2) {
                  FindDragonDialog.field_o[14] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,15", false);
                if (null != var2) {
                  FindDragonDialog.field_o[15] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,16", false);
                if (null != var2) {
                  FindDragonDialog.field_o[16] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,17", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[17] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,18", param1);
                if (null != var2) {
                  FindDragonDialog.field_o[18] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,19", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[19] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,20", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[20] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,21", false);
                if (null != var2) {
                  FindDragonDialog.field_o[21] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,22", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[22] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,23", false);
                if (null != var2) {
                  FindDragonDialog.field_o[23] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,24", false);
                if (null != var2) {
                  FindDragonDialog.field_o[24] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,25", false);
                if (null != var2) {
                  FindDragonDialog.field_o[25] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,26", false);
                if (null != var2) {
                  FindDragonDialog.field_o[26] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,27", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[27] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,28", false);
                if (null != var2) {
                  FindDragonDialog.field_o[28] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,29", false);
                if (null != var2) {
                  FindDragonDialog.field_o[29] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,30", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[30] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,31", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[31] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,32", false);
                if (null != var2) {
                  FindDragonDialog.field_o[32] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,33", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[33] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,34", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[34] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,35", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[35] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,36", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[36] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,37", false);
                if (null != var2) {
                  FindDragonDialog.field_o[37] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,38", param1);
                if (null != var2) {
                  FindDragonDialog.field_o[38] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,39", param1);
                if (var2 != null) {
                  FindDragonDialog.field_o[39] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,40", param1);
                if (null != var2) {
                  FindDragonDialog.field_o[40] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,41", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[41] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,42", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[42] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,43", false);
                if (null != var2) {
                  FindDragonDialog.field_o[43] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,44", false);
                if (var2 != null) {
                  FindDragonDialog.field_o[44] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_names,45", param1);
                if (null != var2) {
                  FindDragonDialog.field_o[45] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,0", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,1", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,2", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,3", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,4", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,5", param1);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,6", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,7", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,8", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,9", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,10", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[10] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,11", param1);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[11] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,12", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[12] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,13", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[13] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,14", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[14] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,15", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[15] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,16", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[16] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,17", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[17] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,18", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[18] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,19", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[19] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,20", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[20] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,21", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[21] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,22", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[22] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,23", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[23] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,24", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[24] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,25", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[25] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,26", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[26] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,27", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[27] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,28", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[28] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,29", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[29] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,30", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[30] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,31", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[31] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,32", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[32] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,33", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[33] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,34", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[34] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,35", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[35] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,36", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[36] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,37", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[37] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,38", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[38] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,39", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[39] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,40", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[40] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,41", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[41] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,42", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[42] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,43", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[43] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,44", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_k[44] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_criteria,45", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_k[45] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,0", false);
                if (var2 != null) {
                  TriangleMesh.field_J[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,1", false);
                if (null != var2) {
                  TriangleMesh.field_J[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,2", false);
                if (null != var2) {
                  TriangleMesh.field_J[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,3", param1);
                if (null != var2) {
                  TriangleMesh.field_J[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,4", false);
                if (null != var2) {
                  TriangleMesh.field_J[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,5", false);
                if (var2 != null) {
                  TriangleMesh.field_J[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,6", false);
                if (var2 != null) {
                  TriangleMesh.field_J[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,7", param1);
                if (var2 != null) {
                  TriangleMesh.field_J[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("intro_captions,8", false);
                if (var2 != null) {
                  TriangleMesh.field_J[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,0", false);
                if (var2 != null) {
                  DungeonTooltip.field_a[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,1", param1);
                if (null != var2) {
                  DungeonTooltip.field_a[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,2", param1);
                if (null != var2) {
                  DungeonTooltip.field_a[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,3", false);
                if (var2 != null) {
                  DungeonTooltip.field_a[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,4", false);
                if (null != var2) {
                  DungeonTooltip.field_a[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,5", false);
                if (var2 != null) {
                  DungeonTooltip.field_a[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,6", false);
                if (var2 != null) {
                  DungeonTooltip.field_a[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_pages,7", param1);
                if (var2 != null) {
                  DungeonTooltip.field_a[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_monsterroom", false);
                if (var2 != null) {
                  BoundedRandomSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_traproom", false);
                if (null != var2) {
                  StateStyledWidget.field_D = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_guardianroom", false);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,0", false);
                if (null != var2) {
                  ButtonGroupLink.field_j[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,1", false);
                if (null != var2) {
                  ButtonGroupLink.field_j[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,2", false);
                if (var2 != null) {
                  ButtonGroupLink.field_j[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,3", param1);
                if (null != var2) {
                  ButtonGroupLink.field_j[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,4", false);
                if (var2 != null) {
                  ButtonGroupLink.field_j[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,5", false);
                if (var2 != null) {
                  ButtonGroupLink.field_j[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,6", param1);
                if (null != var2) {
                  ButtonGroupLink.field_j[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("instructions_subtitles_text,7", false);
                if (var2 != null) {
                  ButtonGroupLink.field_j[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_welcome1,0", false);
                if (var2 != null) {
                  RichTextWidget.field_J[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_welcome1,1", false);
                if (var2 != null) {
                  RichTextWidget.field_J[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_welcome2,0", param1);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_C[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_welcome2,1", false);
                if (null != var2) {
                  QuickChatPhraseDefinition.field_C[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiding1,1", param1);
                if (null != var2) {
                  StableScreenAssets.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiding2,0", param1);
                if (null != var2) {
                  DiskArchiveRequest.field_J[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiding2,1", false);
                if (var2 != null) {
                  DiskArchiveRequest.field_J[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiders1,1", false);
                if (var2 != null) {
                  DungeonBuilderScreen.field_J[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiders2,1", param1);
                if (null != var2) {
                  ArchiveSourceManager.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiders3,1", param1);
                if (var2 != null) {
                  KeyboardInput.field_a[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiders4,0", false);
                if (null != var2) {
                  RaiderDefinition.field_y[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raiders4,1", false);
                if (var2 != null) {
                  RaiderDefinition.field_y[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_rooms1,0", param1);
                if (null != var2) {
                  MultiStateSpriteButton.field_E[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_rooms1,1", param1);
                if (null != var2) {
                  MultiStateSpriteButton.field_E[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_rooms2,1", param1);
                if (var2 != null) {
                  DungeonWidgetContainer.field_C[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_firstroom1a,0", param1);
                if (var2 != null) {
                  WeightedLruCache.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_firstroom1a,1", param1);
                if (null != var2) {
                  WeightedLruCache.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_firstroom1b,0", false);
                if (null != var2) {
                  ViewportSizingController.field_m[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_firstroom1b,1", false);
                if (var2 != null) {
                  ViewportSizingController.field_m[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_firstroom2,1", false);
                if (var2 != null) {
                  MusicPatchNode.field_q[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_monster1,0", param1);
                if (var2 != null) {
                  StableScreenAssets.field_i[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_monster1,1", false);
                if (null != var2) {
                  StableScreenAssets.field_i[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_monster2,1", false);
                if (var2 != null) {
                  PlayerDungeonProfile.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_monster3,1", false);
                if (var2 != null) {
                  DungeonTutorialPages.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_strategies1,0", param1);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_C[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_strategies1,1", false);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_C[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_strategies2,1", false);
                if (var2 != null) {
                  MusicPatchNode.field_F[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_strategies3,1", false);
                if (null != var2) {
                  MouseWheelInput.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_strategies4,1", false);
                if (null != var2) {
                  DualLinkNode.field_j[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_trap1,0", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_t[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_trap1,1", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_t[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_trap2,1", false);
                if (null != var2) {
                  KeyboardEventState.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_guardian1,0", false);
                if (var2 != null) {
                  SpriteAnimation.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_guardian1,1", false);
                if (null != var2) {
                  SpriteAnimation.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_guardian2,1", param1);
                if (var2 != null) {
                  PcmOutputWorker.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_victory,0", false);
                if (var2 != null) {
                  RaiderSelectionWidget.field_O[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_victory,1", false);
                if (var2 != null) {
                  RaiderSelectionWidget.field_O[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_defeat,0", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_j[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_defeat,1", param1);
                if (null != var2) {
                  FullscreenFocusCanvas.field_j[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_defeat_repeated,0", param1);
                if (null != var2) {
                  EditableTextField.field_S[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_defeat_repeated,1", param1);
                if (null != var2) {
                  EditableTextField.field_S[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_death,0", false);
                if (null != var2) {
                  ProxyAuthenticationRequiredException.field_c[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_death,1", param1);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_hoardroom,0", false);
                if (null != var2) {
                  ProxySocketConnector.field_j[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_hoardroom,1", false);
                if (null != var2) {
                  ProxySocketConnector.field_j[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_abilities,0", false);
                if (null != var2) {
                  ArchiveProvider.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_abilities,1", false);
                if (var2 != null) {
                  ArchiveProvider.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_modifiers,0", param1);
                if (var2 != null) {
                  AsyncUrlDownload.field_m[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_modifiers,1", param1);
                if (var2 != null) {
                  AsyncUrlDownload.field_m[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raid_complete,0", false);
                if (null != var2) {
                  MidiPcmStream.field_M[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_raid_complete,1", false);
                if (var2 != null) {
                  MidiPcmStream.field_M[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_construction1,0", param1);
                if (var2 != null) {
                  TriangleMesh.field_E[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_construction1,1", false);
                if (null != var2) {
                  TriangleMesh.field_E[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_construction2,1", false);
                if (null != var2) {
                  LabeledWidgetContainer.field_O[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_placeroom1,1", false);
                if (var2 != null) {
                  TextLineMetrics.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_placeroom2,1", param1);
                if (null != var2) {
                  CachedResourceArchiveFactory.field_g[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_stable1,0", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_n[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_stable1,1", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_n[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_stable2,1", false);
                if (null != var2) {
                  AchievementScreenEffects.field_a[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_stable3,1", false);
                if (null != var2) {
                  TextTemplateBinding.field_a[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_stable_noraider,1", false);
                if (var2 != null) {
                  TutorialScrollResources.field_g[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_end_justplay,0", param1);
                if (null != var2) {
                  GameAppletShell.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_end_justplay,1", false);
                if (var2 != null) {
                  GameAppletShell.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_dragonsofrenown1,0", false);
                if (var2 != null) {
                  ArchiveRequest.field_A[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_dragonsofrenown1,1", param1);
                if (var2 != null) {
                  ArchiveRequest.field_A[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_dragonsofrenown2,1", false);
                if (var2 != null) {
                  RaidPartySelectionState.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_dragonsofrenown3,1", false);
                if (var2 != null) {
                  BufferedSocket.field_k[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_dragonsofrenown4,1", false);
                if (null != var2) {
                  ByteStorage.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_selectraiders,1", param1);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_A[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tutorial_justplay_warning", param1);
                if (null != var2) {
                  DecodedSpritePixelBuffers.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("goblin_runt", param1);
                if (null != var2) {
                  DungeonLocalizationResources.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("saurus_spawn", false);
                if (null != var2) {
                  ValidationStatusIcon.field_J = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("goblin_cleaver", false);
                if (null != var2) {
                  DecodedSpritePixelBuffers.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orc_warrior", false);
                if (null != var2) {
                  FrameTimer.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("witch", false);
                if (var2 != null) {
                  RotatedInterfaceArtwork.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("beastman", param1);
                if (null != var2) {
                  DungeonAssault.field_J = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("saurus_slink", false);
                if (var2 != null) {
                  WidgetTransitionPhase.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("mercenary_knight", false);
                if (var2 != null) {
                  ArchiveChecksumSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("priest", false);
                if (null != var2) {
                  StandardContentDialog.field_Cb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orc_blademaster", false);
                if (null != var2) {
                  Bzip2State.field_H = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("goblin_scout", false);
                if (null != var2) {
                  LoginPanel.field_W = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("necromancer", false);
                if (null != var2) {
                  LogoMeshDecoder.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ogre_thug", false);
                if (var2 != null) {
                  SaveChangesDialog.field_v = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("enchantress", false);
                if (null != var2) {
                  WidgetTreeNode.field_jb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("saurus_warrior", false);
                if (null != var2) {
                  AlphaWidgetContainer.field_I = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orc_shaman", false);
                if (null != var2) {
                  CurrentRaidView.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("cave_troll", false);
                if (var2 != null) {
                  DisplayNameValidationSupport.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("northman_ranger", false);
                if (var2 != null) {
                  TextLinkRenderer.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("dwarf_renegade", false);
                if (null != var2) {
                  MenuSelectionInput.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("thief", false);
            }
            void loadAdventurerAndAbilityDescriptions() throws java.lang.RuntimeException {
                if (null != var2) {
                  DungeonSoundEffectPlayback.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("zealot", false);
                if (var2 != null) {
                  SocialContactNode.field_Mb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("dark_elf_assassin", false);
                if (var2 != null) {
                  AccountCreationService.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("berserker", false);
                if (null != var2) {
                  SaveChangesDialog.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ogre_brute", false);
                if (var2 != null) {
                  GameSocketState.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("spy", false);
                if (var2 != null) {
                  RaiderTypeDefinitions.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("shapeshifter", false);
                if (null != var2) {
                  ClientSoundAndTextSupport.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("black_knight", param1);
                if (var2 != null) {
                  RaidSetupAndResultsDialog.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("minotaur", false);
                if (var2 != null) {
                  MeshPriorityBucketSupport.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("warlock", false);
                if (null != var2) {
                  ImageProducerRasterBuffer.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("death_knight", param1);
                if (var2 != null) {
                  PlainTextTooltip.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("chaos_champion", false);
                if (var2 != null) {
                  RaiderRecruitmentScreen.field_v = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("centaur", false);
                if (var2 != null) {
                  DungeonRoomDefinitions.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("daemonette", false);
                if (var2 != null) {
                  GouraudTriangleDrawing.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("dryad", false);
                if (null != var2) {
                  UiWidget.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("none", false);
                if (null != var2) {
                  PasswordFieldRenderer.field_A = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("unknown", false);
                if (var2 != null) {
                  ButtonGroupLink.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("hoard", false);
                if (null != var2) {
                  RegistrationAgreementPane.field_S = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("entrance", param1);
                if (null != var2) {
                  ProgressDialog.field_mb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("pit", false);
                if (var2 != null) {
                  DungeonRaidScreen.field_F = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("snakes", param1);
                if (var2 != null) {
                  FindDragonDialog.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("nails", false);
                if (var2 != null) {
                  SavedRasterState.field_w = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("hidden_pit", false);
                if (null != var2) {
                  InsetIconLabelRenderer.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("teleport", param1);
                if (var2 != null) {
                  DungeonPreviewSelection.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("hidden_nails", param1);
                if (null != var2) {
                  FullscreenStatusDialog.field_mb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("bottomless_pit", false);
                if (null != var2) {
                  HorizontalScrollbar.field_z = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("crusher", false);
                if (null != var2) {
                  DualLinkNode.field_u = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("hidden_darts", false);
                if (var2 != null) {
                  LogoMeshMaterial.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("whirling_blades", false);
                if (null != var2) {
                  NanoFrameTimer.field_o = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("poison_gas", false);
                if (null != var2) {
                  DefaultWidgetThemeAccess.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("giant_rats", false);
                if (null != var2) {
                  RoomConstructionOptionWidget.field_O = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("rot_worms", false);
                if (null != var2) {
                  HighscoreSubmissionQueue.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("troglodytes", false);
                if (null != var2) {
                  AccountCreationResultPanel.field_Ub = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("giant_snake", false);
                if (var2 != null) {
                  ProgressDialog.field_rb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("giant_spider", false);
                if (null != var2) {
                  VerticalScrollbar.field_G = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("skeleton_sentinels", false);
                if (var2 != null) {
                  MusicPatchPcmStream.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("corrosive_slime", false);
                if (null != var2) {
                  NameSuggestionsPanel.field_P = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("razor_construct", param1);
                if (var2 != null) {
                  DungeonConstructionBudget.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("rabid_wolf", param1);
                if (var2 != null) {
                  RaidPresentationResources.field_Kb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("vampire_bats", false);
                if (var2 != null) {
                  OverheadDungeonViewport.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("imp", param1);
                if (var2 != null) {
                  AccountCreationResultPanel.field_Vb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("stone_golem", false);
                if (var2 != null) {
                  WeightedCacheEntry.field_v = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("spectre", false);
                if (null != var2) {
                  RaiderRecruitmentScreen.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("banshee", false);
                if (var2 != null) {
                  DiskCacheWorker.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("raging_beast", param1);
                if (null != var2) {
                  Raider.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("basilisk", param1);
                if (null != var2) {
                  field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("pit_demon", false);
                if (null != var2) {
                  MusicPatch.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("vampire_lord", false);
                if (null != var2) {
                  DefaultWidgetThemeAccess.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("hell_beast", false);
                if (var2 != null) {
                  ImageProducerRasterBuffer.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("demon_lord", false);
                if (var2 != null) {
                  FrameTimer.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tripwire_bell", param1);
                if (var2 != null) {
                  DungeonMusicAndMenuResources.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("hall_of_glass", param1);
                if (null != var2) {
                  AchievementDisplayState.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("magical_guardian_room", false);
                if (null != var2) {
                  DualLinkNode.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_goblin_runt", false);
                if (var2 != null) {
                  FullscreenStatusDialog.field_lb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_saurus_spawn", false);
                if (var2 != null) {
                  IntegerListNode.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_goblin_cleaver", false);
                if (null != var2) {
                  ProgressUpdateRequest.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_orc_warrior", false);
                if (var2 != null) {
                  TextTemplateVariables.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_witch", param1);
                if (var2 != null) {
                  AchievementScreenEffects.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_beastman", false);
                if (null != var2) {
                  DungeonRoomDefinitions.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_saurus_slink", false);
                if (var2 != null) {
                  NetworkGameClient.field_t = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_mercenary_knight", false);
                if (null != var2) {
                  RaiderSelectionWidget.field_ab = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_priest", false);
                if (null != var2) {
                  RaiderDetailsTooltip.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_orc_blademaster", param1);
                if (var2 != null) {
                  DualLinkHashTable.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_goblin_scout", false);
                if (null != var2) {
                  StripedProgressWidget.field_Q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_necromancer", false);
                if (var2 != null) {
                  IndexedParticleEmitter.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_ogre_thug", false);
                if (null != var2) {
                  RememberedLoginMethod.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_enchantress", false);
                if (var2 != null) {
                  IntegerListNode.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_saurus_warrior", false);
                if (null != var2) {
                  LogoMeshDecoder.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_orc_shaman", false);
                if (var2 != null) {
                  CurrentRaidView.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_cave_troll", param1);
                if (null != var2) {
                  RaiderDefinition.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_northman_ranger", false);
                if (var2 != null) {
                  ReflectionCheckRequest.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_dwarf_renegade", false);
                if (var2 != null) {
                  GameRequestBuffers.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_thief", false);
                if (var2 != null) {
                  DungeonTileState.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_zealot", false);
                if (var2 != null) {
                  DungeonConfirmationDialog.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_dark_elf_assassin", false);
                if (var2 != null) {
                  AgeValidator.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_berserker", param1);
                if (var2 != null) {
                  DungeonRoomDefinitions.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_ogre_brute", false);
                if (var2 != null) {
                  CheckboxRenderer.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_spy", false);
                if (var2 != null) {
                  IncomingGamePacketState.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_shapeshifter", param1);
                if (var2 != null) {
                  MarkerSliderWidget.field_M = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_black_knight", false);
                if (var2 != null) {
                  DelegatingCanvas.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_minotaur", false);
                if (var2 != null) {
                  ClientSocialListSupport.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_warlock", false);
                if (null != var2) {
                  IterableNodeHashTable.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_death_knight", false);
                if (null != var2) {
                  ProgressLookupRequest.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_chaos_champion", false);
                if (null != var2) {
                  ClientTooltipState.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_centaur", false);
                if (null != var2) {
                  SoundEffectVolumeSettings.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_daemonette", param1);
                if (var2 != null) {
                  AccountServiceResult.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_dryad", param1);
                if (var2 != null) {
                  QueuedGameServiceRequest.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_none", false);
                if (var2 != null) {
                  ResourceArchive.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_unknown", false);
                if (var2 != null) {
                  StartupArchiveIndex.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_pit", false);
                if (null != var2) {
                  SocketConnector.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_snakes", false);
                if (var2 != null) {
                  AchievementScreenEffects.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_nails", false);
                if (null != var2) {
                  HighscoreSubmission.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_hidden_pit", false);
                if (var2 != null) {
                  RichTextWidget.field_L = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_teleport", false);
                if (var2 != null) {
                  ClientOverlayActionSupport.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_hidden_nails", param1);
                if (var2 != null) {
                  LoginCredentials.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_bottomless_pit", param1);
                if (var2 != null) {
                  SoundEffectHandle.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_crusher", false);
                if (var2 != null) {
                  ClientSceneResources.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_hidden_darts", false);
                if (var2 != null) {
                  PlainTextTooltip.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_whirling_blades", false);
                if (var2 != null) {
                  ChatMessageBuffer.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_poison_gas", param1);
                if (var2 != null) {
                  RoomConstructionOptionWidget.field_P = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_giant_rats", false);
                if (null != var2) {
                  CachedSpriteReference.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_rot_worms", false);
                if (null != var2) {
                  ChatHistory.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_troglodytes", false);
                if (var2 != null) {
                  TutorialScrollResources.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_giant_snake", false);
                if (var2 != null) {
                  SocialListConnectionState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_giant_spider", false);
                if (var2 != null) {
                  RaidRankingsQueue.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_skeleton_sentinels", false);
                if (null != var2) {
                  ValidationStatusWidget.field_Y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_corrosive_slime", false);
                if (null != var2) {
                  ClientFrameRateCounter.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_razor_construct", param1);
                if (null != var2) {
                  TriangleMesh.field_D = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_rabid_wolf", false);
                if (var2 != null) {
                  DungeonBuilderInterfaceSupport.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_vampire_bats", false);
                if (var2 != null) {
                  ScrollableWidgetContainer.field_R = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_imp", param1);
                if (var2 != null) {
                  CachedArchiveSource.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_stone_golem", false);
                if (var2 != null) {
                  ProgressDialog.field_lb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_spectre", param1);
                if (var2 != null) {
                  MembershipBenefitsResources.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_banshee", false);
                if (var2 != null) {
                  HighscorePlayerNameRecord.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_raging_beast", param1);
                if (var2 != null) {
                  QueuedAchievementQuery.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_basilisk", param1);
                if (var2 != null) {
                  ClientSocialListSupport.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_pit_demon", false);
                if (var2 != null) {
                  ResizableModalDialog.field_eb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_vampire_lord", false);
                if (null != var2) {
                  StateStyledWidget.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_hell_beast", false);
                if (null != var2) {
                  LogoMeshMaterial.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_demon_lord", param1);
                if (null != var2) {
                  NanoFrameTimer.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_tripwire_bell", param1);
                if (null != var2) {
                  AccountCreationResultPanel.field_Nb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_hall_of_glass", false);
                if (null != var2) {
                  TextLineMetrics.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("desc_magical_guardian_room", false);
                if (null != var2) {
                  PasswordFieldRenderer.field_z = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_nails", false);
                if (null != var2) {
                  DungeonProfileState.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_teleport", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_hidden_nails", param1);
                if (null != var2) {
                  KeyboardQueueState.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_bottomless_pit", param1);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_w = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_lethal", param1);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_hidden_darts", false);
                if (var2 != null) {
                  WidgetTransitionPhase.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_whirling_blades", false);
                if (null != var2) {
                  NodeHashTableIterator.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_rot_worms", false);
                if (null != var2) {
                  RaiderStatChangeText.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_skeleton_sentinels", param1);
                if (var2 != null) {
                  PlayerDungeonProfile.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_corrosive_slime", false);
                if (var2 != null) {
                  TextTemplateVariables.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_razor_construct", false);
                if (var2 != null) {
                  DecodedSpritePixelBuffers.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_rabid_wolf", false);
                if (var2 != null) {
                  IndexedParticleEmitter.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_vampire_bats", false);
                if (var2 != null) {
                  LogoMeshDecoder.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_stone_golem", false);
                if (null != var2) {
                  ProgressRequestSupport.field_w = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_spectre", param1);
                if (null != var2) {
                  EmailFormatValidator.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_banshee", param1);
                if (var2 != null) {
                  MarkerSliderWidget.field_L = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_vampire_lord", false);
                if (var2 != null) {
                  DungeonTileState.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_demon_lord", param1);
                if (var2 != null) {
                  IntroSlideshow.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_tripwire_bell", false);
                if (var2 != null) {
                  LoginCredentials.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_hall_of_glass", param1);
                if (var2 != null) {
                  WeightedLruCache.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("tip_magical_guardian_room", false);
                if (var2 != null) {
                  DequeWidgetContainer.field_J = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_pitimmunity,0", false);
                if (var2 != null) {
                  DeferredGamePacket.field_i[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_pitimmunity,1", false);
                if (null != var2) {
                  DeferredGamePacket.field_i[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostdef,0", param1);
                if (var2 != null) {
                  SocialContactNode.field_Gb[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostdef,1", false);
                if (var2 != null) {
                  SocialContactNode.field_Gb[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostsneak,0", false);
                if (null != var2) {
                  TextLinkRenderer.field_g[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostsneak,1", false);
                if (null != var2) {
                  TextLinkRenderer.field_g[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_tough,0", param1);
                if (null != var2) {
                  RaiderStatChangeText.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_tough,1", false);
                if (var2 != null) {
                  RaiderStatChangeText.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_retreat,0", false);
                if (var2 != null) {
                  DualLinkDeque.field_c[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_retreat,1", param1);
                if (var2 != null) {
                  DualLinkDeque.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_sacrifice_green,0", false);
                if (var2 != null) {
                  IndexedParticleEmitter.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_sacrifice_green,1", false);
                if (null != var2) {
                  IndexedParticleEmitter.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_thief,0", param1);
                if (null != var2) {
                  DungeonRoomPreviewState.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_thief,1", false);
                if (var2 != null) {
                  DungeonRoomPreviewState.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_summon,0", param1);
                if (var2 != null) {
                  ClientSocialListSupport.field_a[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_summon,1", false);
                if (var2 != null) {
                  ClientSocialListSupport.field_a[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_revive,0", param1);
                if (var2 != null) {
                  DefaultTextWidgetRenderer.field_h[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_revive,1", false);
                if (null != var2) {
                  DefaultTextWidgetRenderer.field_h[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_circumvent,0", false);
                if (var2 != null) {
                  HuffmanDecoder.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_circumvent,1", false);
                if (null != var2) {
                  HuffmanDecoder.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_scout,0", false);
                if (var2 != null) {
                  RaidRankingsQueue.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_scout,1", false);
                if (null != var2) {
                  RaidRankingsQueue.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_spy,0", false);
                if (null != var2) {
                  GameSocketState.field_g[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_spy,1", false);
                if (var2 != null) {
                  GameSocketState.field_g[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_glamour,0", false);
                if (null != var2) {
                  RaiderSelectionWidget.field_P[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_glamour,1", false);
                if (null != var2) {
                  RaiderSelectionWidget.field_P[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_intimidate,0", param1);
                if (null != var2) {
                  ModalDialog.field_N[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_intimidate,1", param1);
                if (null != var2) {
                  ModalDialog.field_N[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_ferocity,0", false);
                if (var2 != null) {
                  DualLinkNode.field_t[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_ferocity,1", false);
                if (null != var2) {
                  DualLinkNode.field_t[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_firststrike,0", param1);
                if (null != var2) {
                  StateStyledWidget.field_F[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_firststrike,1", false);
                if (null != var2) {
                  StateStyledWidget.field_F[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fragility,0", false);
                if (var2 != null) {
                  LayeredWidgetTreeNode.field_oc[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fragility,1", false);
                if (var2 != null) {
                  LayeredWidgetTreeNode.field_oc[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_armoured,0", false);
                if (var2 != null) {
                  DungeonWidgetContainer.field_z[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_armoured,1", param1);
                if (var2 != null) {
                  DungeonWidgetContainer.field_z[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fireimmunity,0", false);
                if (null != var2) {
                  BoundedRandomAccessFile.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fireimmunity,1", false);
                if (var2 != null) {
                  BoundedRandomAccessFile.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_immortal,0", false);
                if (var2 != null) {
                  AchievementSubmissionSupport.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_immortal,1", false);
                if (null != var2) {
                  AchievementSubmissionSupport.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_chaos_champion,0", false);
                if (null != var2) {
                  LayeredWidgetTreeNode.field_Rb[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_chaos_champion,1", false);
                if (var2 != null) {
                  LayeredWidgetTreeNode.field_Rb[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fickle,0", param1);
                if (null != var2) {
                  RaidRankingsRequest.field_k[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fickle,1", false);
                if (null != var2) {
                  RaidRankingsRequest.field_k[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_redistribute,0", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_S[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_redistribute,1", param1);
                if (var2 != null) {
                  RadialSelectorWidget.field_S[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_pitimmunity_brief,0", param1);
                if (null != var2) {
                  IntrusiveNode.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_pitimmunity_brief,1", false);
                if (null != var2) {
                  IntrusiveNode.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostdef_brief,0", false);
                if (var2 != null) {
                  ProxySocketConnector.field_l[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostdef_brief,1", false);
                if (var2 != null) {
                  ProxySocketConnector.field_l[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostsneak_brief,0", false);
                if (var2 != null) {
                  ClientSecureRandomState.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_boostsneak_brief,1", false);
                if (var2 != null) {
                  ClientSecureRandomState.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_tough_brief,0", false);
                if (var2 != null) {
                  BufferedSocket.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_tough_brief,1", false);
                if (null != var2) {
                  BufferedSocket.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_retreat_brief,0", false);
                if (var2 != null) {
                  DropTargetWidgetContainer.field_H[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_retreat_brief,1", false);
                if (null != var2) {
                  DropTargetWidgetContainer.field_H[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_sacrifice_green_brief,0", false);
                if (var2 != null) {
                  ArchiveNetworkClient.field_l[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_sacrifice_green_brief,1", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_l[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_thief_brief,0", false);
                if (var2 != null) {
                  HighscoreLookupRequest.field_i[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_thief_brief,1", false);
                if (null != var2) {
                  HighscoreLookupRequest.field_i[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_summon_brief,0", false);
                if (var2 != null) {
                  MeshRenderTables.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_summon_brief,1", false);
                if (var2 != null) {
                  MeshRenderTables.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_revive_brief,0", param1);
                if (null != var2) {
                  ClientSecureRandomState.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_revive_brief,1", param1);
                if (var2 != null) {
                  ClientSecureRandomState.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_circumvent_brief,0", false);
                if (var2 != null) {
                  SocketConnector.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_circumvent_brief,1", false);
                if (var2 != null) {
                  SocketConnector.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_scout_brief,0", false);
                if (var2 != null) {
                  NameSuggestionsPanel.field_K[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_scout_brief,1", false);
                if (var2 != null) {
                  NameSuggestionsPanel.field_K[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_spy_brief,0", false);
                if (null != var2) {
                  RichTextLayout.field_n[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_spy_brief,1", false);
                if (null != var2) {
                  RichTextLayout.field_n[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_glamour_brief,0", false);
                if (null != var2) {
                  DungeonViewSettings.field_Kb[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_glamour_brief,1", false);
                if (null != var2) {
                  DungeonViewSettings.field_Kb[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_intimidate_brief,0", false);
                if (var2 != null) {
                  MeshPriorityBucketSupport.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_intimidate_brief,1", param1);
                if (null != var2) {
                  MeshPriorityBucketSupport.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_ferocity_brief,0", param1);
                if (null != var2) {
                  DungeonMusicAndMenuResources.field_a[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_ferocity_brief,1", false);
                if (var2 != null) {
                  DungeonMusicAndMenuResources.field_a[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_firststrike_brief,0", false);
                if (null != var2) {
                  ClientSceneResources.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_firststrike_brief,1", param1);
                if (var2 != null) {
                  ClientSceneResources.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fragility_brief,0", param1);
                if (var2 != null) {
                  ClientOverlayActionSupport.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fragility_brief,1", false);
                if (var2 != null) {
                  ClientOverlayActionSupport.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_armoured_brief,0", false);
                if (null != var2) {
                  DungeonWidget.field_j[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_armoured_brief,1", false);
                if (null != var2) {
                  DungeonWidget.field_j[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fireimmunity_brief,0", false);
                if (null != var2) {
                  LoginPanel.field_N[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
            }
            void loadAbilitiesTitlesAndEncounterActions() throws java.lang.RuntimeException {
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fireimmunity_brief,1", false);
                if (null != var2) {
                  LoginPanel.field_N[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_immortal_brief,0", false);
                if (var2 != null) {
                  IconLabelTooltip.field_e[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_immortal_brief,1", false);
                if (null != var2) {
                  IconLabelTooltip.field_e[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_chaos_champion_brief,0", param1);
                if (var2 != null) {
                  RichTextWidget.field_N[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_chaos_champion_brief,1", false);
                if (null != var2) {
                  RichTextWidget.field_N[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fickle_brief,0", param1);
                if (null != var2) {
                  DisplayNameValidationSupport.field_c[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_fickle_brief,1", false);
                if (var2 != null) {
                  DisplayNameValidationSupport.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_redistribute_brief,0", false);
                if (null != var2) {
                  WeightedCacheEntry.field_z[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_redistribute_brief,1", param1);
                if (var2 != null) {
                  WeightedCacheEntry.field_z[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_ferocity_message", false);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_N = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_armoured_message", false);
                if (null != var2) {
                  DungeonTutorialPages.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("ability_room_armoured_message", false);
                if (null != var2) {
                  IterableNodeHashTable.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("fatal_monster", param1);
                if (var2 != null) {
                  CheckboxWidget.field_K = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("fatal_trap", false);
                if (null != var2) {
                  DungeonProfileState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("fatal_guardian", param1);
                if (var2 != null) {
                  SaveChangesDialog.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("fatal_brief", false);
                if (null != var2) {
                  IndexedParticleEmitter.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_preservation", false);
                if (null != var2) {
                  FullscreenFocusCanvas.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_majesty", param1);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_z = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_brilliance", false);
                if (var2 != null) {
                  LogoMeshDecoder.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_war", false);
                if (null != var2) {
                  TextLineMetrics.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_preservation_desc", false);
                if (var2 != null) {
                  SingleChildWidgetContainer.field_E = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_majesty_desc", false);
                if (var2 != null) {
                  IsometricDungeonViewport.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_brilliance_desc", false);
                if (null != var2) {
                  StateStyledWidget.field_C = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("orb_war_desc", false);
                if (null != var2) {
                  DropTargetWidgetContainer.field_J = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_male,0", false);
                if (null != var2) {
                  FieldValidationState.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_male,1", false);
                if (null != var2) {
                  FieldValidationState.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_male,2", false);
                if (null != var2) {
                  FieldValidationState.field_b[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_male,3", false);
                if (null != var2) {
                  FieldValidationState.field_b[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_male,4", param1);
                if (var2 != null) {
                  FieldValidationState.field_b[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_male,5", false);
                if (null != var2) {
                  FieldValidationState.field_b[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_female,0", false);
                if (null != var2) {
                  FullscreenFocusCanvas.field_h[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_female,1", param1);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_h[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_female,2", false);
                if (null != var2) {
                  FullscreenFocusCanvas.field_h[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_female,3", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_h[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_female,4", false);
                if (var2 != null) {
                  FullscreenFocusCanvas.field_h[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_age_female,5", false);
                if (null != var2) {
                  FullscreenFocusCanvas.field_h[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,0", param1);
                if (null != var2) {
                  RadialSelectorWidget.field_O[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,1", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,2", param1);
                if (null != var2) {
                  RadialSelectorWidget.field_O[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,3", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,4", param1);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,5", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,6", false);
                if (null != var2) {
                  RadialSelectorWidget.field_O[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_male,7", false);
                if (var2 != null) {
                  RadialSelectorWidget.field_O[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,0", false);
                if (null != var2) {
                  IsaacRandom.field_f[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,1", false);
                if (var2 != null) {
                  IsaacRandom.field_f[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,2", param1);
                if (var2 != null) {
                  IsaacRandom.field_f[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,3", param1);
                if (null != var2) {
                  IsaacRandom.field_f[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,4", param1);
                if (var2 != null) {
                  IsaacRandom.field_f[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,5", false);
                if (null != var2) {
                  IsaacRandom.field_f[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,6", false);
                if (var2 != null) {
                  IsaacRandom.field_f[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_mastery_female,7", false);
                if (var2 != null) {
                  IsaacRandom.field_f[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,0", param1);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_m[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,1", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_m[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,2", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_m[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,3", false);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_m[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,4", param1);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_m[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,5", false);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_m[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,6", false);
                if (var2 != null) {
                  BufferedRandomAccessFile.field_m[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,7", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_m[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_male,8", false);
                if (null != var2) {
                  BufferedRandomAccessFile.field_m[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,0", false);
                if (var2 != null) {
                  DisplayMode.field_h[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,1", false);
                if (null != var2) {
                  DisplayMode.field_h[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,2", false);
                if (var2 != null) {
                  DisplayMode.field_h[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,3", false);
                if (var2 != null) {
                  DisplayMode.field_h[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,4", param1);
                if (var2 != null) {
                  DisplayMode.field_h[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,5", false);
                if (var2 != null) {
                  DisplayMode.field_h[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,6", false);
                if (null != var2) {
                  DisplayMode.field_h[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,7", param1);
                if (var2 != null) {
                  DisplayMode.field_h[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_aggression_female,8", false);
                if (null != var2) {
                  DisplayMode.field_h[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_male,0", false);
                if (null != var2) {
                  AchievementDisplayState.field_c[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_male,1", false);
                if (null != var2) {
                  AchievementDisplayState.field_c[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_male,2", false);
                if (null != var2) {
                  AchievementDisplayState.field_c[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_male,3", false);
                if (null != var2) {
                  AchievementDisplayState.field_c[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_male,4", false);
                if (null != var2) {
                  AchievementDisplayState.field_c[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_female,0", false);
                if (var2 != null) {
                  ClientWidgetTheme.field_n[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_female,1", false);
                if (var2 != null) {
                  ClientWidgetTheme.field_n[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_female,2", false);
                if (var2 != null) {
                  ClientWidgetTheme.field_n[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_female,3", false);
                if (null != var2) {
                  ClientWidgetTheme.field_n[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_achievements_female,4", false);
                if (null != var2) {
                  ClientWidgetTheme.field_n[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,0", param1);
                if (var2 != null) {
                  PackedBitSet.field_i[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,1", false);
                if (var2 != null) {
                  PackedBitSet.field_i[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,2", param1);
                if (var2 != null) {
                  PackedBitSet.field_i[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,3", false);
                if (var2 != null) {
                  PackedBitSet.field_i[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,4", false);
                if (null != var2) {
                  PackedBitSet.field_i[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,5", param1);
                if (var2 != null) {
                  PackedBitSet.field_i[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,6", false);
                if (null != var2) {
                  PackedBitSet.field_i[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,7", false);
                if (var2 != null) {
                  PackedBitSet.field_i[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,8", false);
                if (null != var2) {
                  PackedBitSet.field_i[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_male,9", false);
                if (var2 != null) {
                  PackedBitSet.field_i[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,0", param1);
                if (var2 != null) {
                  PackedBitSet.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,1", false);
                if (null != var2) {
                  PackedBitSet.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,2", false);
                if (var2 != null) {
                  PackedBitSet.field_d[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,3", false);
                if (null != var2) {
                  PackedBitSet.field_d[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,4", false);
                if (var2 != null) {
                  PackedBitSet.field_d[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,5", false);
                if (null != var2) {
                  PackedBitSet.field_d[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,6", false);
                if (var2 != null) {
                  PackedBitSet.field_d[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,7", false);
                if (null != var2) {
                  PackedBitSet.field_d[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,8", false);
                if (null != var2) {
                  PackedBitSet.field_d[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_female,9", false);
                if (null != var2) {
                  PackedBitSet.field_d[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,0", false);
                if (var2 != null) {
                  EmailValidationError.field_d[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,1", false);
                if (null != var2) {
                  EmailValidationError.field_d[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,2", param1);
                if (null != var2) {
                  EmailValidationError.field_d[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,3", false);
                if (var2 != null) {
                  EmailValidationError.field_d[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,4", false);
                if (null != var2) {
                  EmailValidationError.field_d[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,5", false);
                if (var2 != null) {
                  EmailValidationError.field_d[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,6", false);
                if (var2 != null) {
                  EmailValidationError.field_d[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,7", param1);
                if (var2 != null) {
                  EmailValidationError.field_d[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,8", false);
                if (var2 != null) {
                  EmailValidationError.field_d[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_game,9", false);
                if (null != var2) {
                  EmailValidationError.field_d[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,0", false);
                if (null != var2) {
                  KeyboardEventState.field_b[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,1", false);
                if (var2 != null) {
                  KeyboardEventState.field_b[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,2", false);
                if (var2 != null) {
                  KeyboardEventState.field_b[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,3", param1);
                if (var2 != null) {
                  KeyboardEventState.field_b[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,4", false);
                if (null != var2) {
                  KeyboardEventState.field_b[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,5", false);
                if (null != var2) {
                  KeyboardEventState.field_b[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,6", false);
                if (null != var2) {
                  KeyboardEventState.field_b[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,7", param1);
                if (var2 != null) {
                  KeyboardEventState.field_b[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,8", false);
                if (var2 != null) {
                  KeyboardEventState.field_b[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_external_achievement,9", false);
                if (var2 != null) {
                  KeyboardEventState.field_b[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,0", param1);
                if (null != var2) {
                  FindDragonDialog.field_q[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,1", param1);
                if (var2 != null) {
                  FindDragonDialog.field_q[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,2", param1);
                if (var2 != null) {
                  FindDragonDialog.field_q[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,3", false);
                if (null != var2) {
                  FindDragonDialog.field_q[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,4", false);
                if (null != var2) {
                  FindDragonDialog.field_q[4] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,5", param1);
                if (var2 != null) {
                  FindDragonDialog.field_q[5] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,6", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[6] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,7", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[7] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,8", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[8] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,9", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[9] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,10", false);
                if (null != var2) {
                  FindDragonDialog.field_q[10] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,11", param1);
                if (var2 != null) {
                  FindDragonDialog.field_q[11] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,12", false);
                if (null != var2) {
                  FindDragonDialog.field_q[12] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,13", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[13] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,14", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[14] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("titles_purchased,15", false);
                if (var2 != null) {
                  FindDragonDialog.field_q[15] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_initiate_raid", param1);
                if (var2 != null) {
                  RaidMusicPlayback.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dragons_of_renown", false);
                if (null != var2) {
                  AwtRasterBuffer.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_my_profile", false);
                if (null != var2) {
                  ResizableModalDialog.field_W = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_construction", false);
                if (null != var2) {
                  StripedProgressWidget.field_C = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_stable", false);
                if (null != var2) {
                  StableScreenAssets.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_result", false);
                if (null != var2) {
                  ArchiveNetworkClient.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_continue", false);
                if (var2 != null) {
                  RaiderSelectionWidget.field_X = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dungeon_assault", false);
                if (var2 != null) {
                  SocketArchiveNetworkClient.field_u = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_instructions", param1);
                if (var2 != null) {
                  ViewportSizingController.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_achievements", false);
                if (null != var2) {
                  RaidTargetSelectionState.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_profile", param1);
                if (var2 != null) {
                  DisplayNameSelectionPanel.field_K = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dungeon_builder", param1);
                if (var2 != null) {
                  DungeonBuilderInterfaceSupport.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_cost_colon", false);
                if (var2 != null) {
                  ConnectionStage.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_treasure_colon", param1);
                if (var2 != null) {
                  StrongCacheEntry.field_I = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_menu", param1);
                if (null != var2) {
                  TextLayout.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_rooms", false);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_commit", param1);
                if (null != var2) {
                  MasteryOrbWidget.field_P = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_cancel", false);
                if (var2 != null) {
                  MatchingFieldValidator.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_members_only", false);
                if (var2 != null) {
                  LoginPanel.field_T = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_orbmode", false);
                if (var2 != null) {
                  MatchingFieldValidator.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_x_renown", false);
                if (null != var2) {
                  OverlayActionState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_exit", false);
                if (null != var2) {
                  FullscreenNoticeType.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raid", param1);
                if (var2 != null) {
                  GuestPlayConfirmationForm.field_Y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_search", param1);
                if (var2 != null) {
                  Raider.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_search_tip", false);
                if (var2 != null) {
                  LoginCredentials.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_recently_raided", false);
                if (null != var2) {
                  ClientTooltipState.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dismiss", false);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_revive", param1);
                if (null != var2) {
                  AnimatedTooltipDisplay.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_heal", false);
                if (var2 != null) {
                  MenuSelectionInput.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raid_fatal", false);
                if (null != var2) {
                  DialogMessagePane.field_P = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_recruit", false);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_recruitment", false);
                if (var2 != null) {
                  IndexedParticleEmitter.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_selection", param1);
                if (null != var2) {
                  WidgetStyle.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_inst_trap", param1);
                if (var2 != null) {
                  StateStyledWidget.field_y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_inst_monster", false);
                if (null != var2) {
                  SecondaryNodeDequeIterator.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_inst_guardian", false);
                if (null != var2) {
                  KeyboardInput.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_renowntable_hint", false);
                if (var2 != null) {
                  DungeonTileState.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_stake", param1);
                if (null != var2) {
                  DungeonTutorialPages.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_protection", false);
                if (null != var2) {
                  EmailLoginCredentials.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_bounty", param1);
                if (null != var2) {
                  DungeonMusicAndMenuResources.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_bounty_protection", false);
                if (null != var2) {
                  IntHashTable.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_bounty_claimed", param1);
                if (var2 != null) {
                  PackedBitSet.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_please_wait", false);
                if (null != var2) {
                  MouseWheelInput.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_gold_stolen", param1);
                if (null != var2) {
                  SpriteAnimation.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_renown_lost", false);
                if (var2 != null) {
                  DecodedSpriteMetrics.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_spendable_renown", param1);
                if (var2 != null) {
                  FullscreenStatusDialog.field_jb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_renown_gained", false);
                if (var2 != null) {
                  DungeonModalDialog.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_risk_of_waking", false);
                if (null != var2) {
                  RaidRankingsQueue.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_too_heavy", false);
                if (null != var2) {
                  SoundEffectVolumeSettings.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_steal_gold", false);
                if (var2 != null) {
                  EmailValidationError.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_claim_bounty", param1);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hoard_room", param1);
                if (null != var2) {
                  AchievementSubmission.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_accept", param1);
                if (var2 != null) {
                  QueuedAchievementQuery.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_close", false);
                if (null != var2) {
                  TexturedTitleSprite.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_orbs_of_mastery", false);
                if (var2 != null) {
                  MasteryOrbTheme.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_renown_and_raids", false);
                if (null != var2) {
                  BoundedRandomSupport.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_cost_x", false);
                if (null != var2) {
                  NodeHashTableIterator.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_plan", false);
                if (var2 != null) {
                  ProgressUpdateRequest.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_3dview", false);
                if (null != var2) {
                  SoundEffect.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_viewstyle", param1);
                if (var2 != null) {
                  MeshPriorityBucketSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_isometric", false);
                if (var2 != null) {
                  DelegatingCanvas.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_topdown", false);
                if (var2 != null) {
                  DungeonRaidScreen.field_V = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_buy", false);
                if (null != var2) {
                  RenownRankingsScreen.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_orb_warning", false);
                if (var2 != null) {
                  MenuTextAndBackdropSupport.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_charging_hint_none", false);
                if (var2 != null) {
                  ValidationStatusIcon.field_L = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_charging_hint_x", false);
                if (var2 != null) {
                  LabeledWidgetContainer.field_G = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_charging_hint_one", false);
                if (null != var2) {
                  RaidEncounterDialog.field_v = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dungeon_reset", false);
                if (null != var2) {
                  ScaledAnimationFrameCache.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_orbs_active_x", param1);
                if (null != var2) {
                  ResourceArchive.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_orbs_charging_x", false);
                if (null != var2) {
                  ClientOverlayActionSupport.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_limit_reached", false);
                if (null != var2) {
                  TriangleMesh.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_limit_reached_long", false);
                if (var2 != null) {
                  ArchiveLoadStep.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_stole_gold", param1);
                if (var2 != null) {
                  ProgressDialog.field_qb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_woke_dragon", false);
                if (var2 != null) {
                  LogoMeshMaterial.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raiders_died_none", false);
                if (null != var2) {
                  TextLayout.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raiders_died_one", param1);
                if (var2 != null) {
                  ClientSecureRandomState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raiders_died_x", false);
                if (var2 != null) {
                  FieldValidationState.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_status_postcombat", param1);
                if (null != var2) {
                  DiskArchiveRequest.field_E = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_status_pregame", false);
                if (null != var2) {
                  DropTargetWidgetContainer.field_I = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_flee_tooltip", false);
                if (var2 != null) {
                  MarkerSliderWidget.field_I = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_advance_tooltip", false);
                if (var2 != null) {
                  AchievementIconEntry.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_charge_tooltip", false);
                if (null != var2) {
                  RaidActionResult.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarm_trap_tooltip", false);
            }
            void loadEncounterActionsAndRenownText() throws java.lang.RuntimeException {
                if (var2 != null) {
                  DungeonTileState.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarm_guardian_tooltip", false);
                if (var2 != null) {
                  GameAppletShell.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_sneak_past_tooltip", false);
                if (null != var2) {
                  IntegerListNode.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_continue_tooltip", false);
                if (var2 != null) {
                  StrongCacheEntry.field_H = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_flee_coloured", false);
                if (null != var2) {
                  ArchiveProvider.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_advance_coloured", false);
                if (var2 != null) {
                  LoginPanel.field_L = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_charge_coloured", param1);
                if (null != var2) {
                  ClientWidgetTheme.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarm_trap_coloured", false);
                if (null != var2) {
                  RaidTargetSelectionState.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarm_guardian_coloured", false);
                if (null != var2) {
                  RaiderTypeImageButton.field_S = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_useskill_coloured", false);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_flee_minitip", false);
                if (null != var2) {
                  DecodedSpriteMetrics.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_advance_minitip", param1);
                if (null != var2) {
                  NameSuggestionsPanel.field_Q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_charge_minitip", false);
                if (var2 != null) {
                  MainMenuTitleArtwork.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarm_trap_minitip", param1);
                if (null != var2) {
                  PasswordValidator.field_o = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarm_guardian_minitip", param1);
                if (var2 != null) {
                  CheckboxWidget.field_I = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_useskill_minitip", false);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_guardian_detected_alerted", false);
                if (var2 != null) {
                  ResourceArchive.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_snuck_past_guardian", param1);
                if (null != var2) {
                  AwtRasterBuffer.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_guardian_trapped_alerted", param1);
                if (var2 != null) {
                  StartupRenderingSupport.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_avoided_guardian", false);
                if (null != var2) {
                  DungeonWidgetContainer.field_G = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_monster_wins", param1);
                if (var2 != null) {
                  RaiderDefinition.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_monster_attacks", false);
                if (var2 != null) {
                  RaiderTypeImageButton.field_R = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_wins", param1);
                if (null != var2) {
                  IsometricDungeonViewport.field_p = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_escapes", param1);
                if (null != var2) {
                  RegistrationAgreementPane.field_K = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_attacks", false);
                if (var2 != null) {
                  AccountNameResponses.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_dodges", false);
                if (var2 != null) {
                  HighscoreLookupRequest.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_success", false);
                if (var2 != null) {
                  DungeonRoomType.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_failure", param1);
                if (var2 != null) {
                  MusicPatchNode.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_party_sneaks_past", false);
                if (var2 != null) {
                  DungeonRoomPreviewState.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_monster_failed_to_trap", false);
                if (null != var2) {
                  RaiderDetailsTooltip.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_detected", param1);
                if (var2 != null) {
                  CachedResourceArchiveFactory.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_avoided_detection", param1);
                if (var2 != null) {
                  RaidActionResult.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raiders_flee_in_terror", false);
                if (var2 != null) {
                  DirectByteStorage.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_trapped_incap", false);
                if (null != var2) {
                  GrowableIntArray.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_trapped_killed", param1);
                if (null != var2) {
                  AchievementSubmissionSupport.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_avoided_trap", false);
                if (null != var2) {
                  RememberedLoginMethod.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_disarmed_trap", param1);
                if (null != var2) {
                  UsernameLoginCredentials.field_l = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_status_precombat", param1);
                if (var2 != null) {
                  TutorialScrollResources.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_select_room", false);
                if (null != var2) {
                  WidgetStyle.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_select_raider", param1);
                if (var2 != null) {
                  NodeHashTableIterator.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_party_defeated", false);
                if (null != var2) {
                  HighscoreLookupRequest.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hoardroom_hint", false);
                if (null != var2) {
                  SocketConnector.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_cost", false);
                if (var2 != null) {
                  ValidationStatusWidget.field_U = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_attack", false);
                if (null != var2) {
                  SpriteFrameSkin.field_d = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_defence", false);
                if (null != var2) {
                  IntrusiveDequeCursor.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dodge", false);
                if (var2 != null) {
                  RaidRankingsRequest.field_n = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_sneak", param1);
                if (var2 != null) {
                  QuickChatPhraseDefinition.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_snare", false);
                if (null != var2) {
                  BufferedSocket.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_detect", param1);
                if (null != var2) {
                  WeightedLruCache.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_sort_raiders_by", false);
                if (var2 != null) {
                  DungeonGridDimensions.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_sort_rooms_by", false);
                if (null != var2) {
                  SocketArchiveNetworkClient.field_w = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_modifier_stat_increased", false);
                if (var2 != null) {
                  IntrusiveListLinking.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_modifier_stat_decreased", param1);
                if (null != var2) {
                  RaiderStatChangeText.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_modifier_glamour", false);
                if (var2 != null) {
                  DungeonModalDialog.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dead", false);
                if (null != var2) {
                  GameAppletShell.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_incapacitated", false);
                if (var2 != null) {
                  DungeonViewSettings.field_Hb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_ability_used", false);
                if (null != var2) {
                  ProgressDialog.field_nb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_disarmed", false);
                if (var2 != null) {
                  InstructionsScreen.field_t = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_defeated", param1);
                if (var2 != null) {
                  DequeWidgetContainer.field_C = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_modifier_blinded", false);
                if (null != var2) {
                  ClientSceneResources.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_passive_ability", param1);
                if (null != var2) {
                  EditableTextField.field_J = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_ability_ready", param1);
                if (null != var2) {
                  RaidPresentationResources.field_Jb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_active_ability", param1);
                if (null != var2) {
                  SoundCache.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_activeraider", param1);
                if (var2 != null) {
                  FieldValidationState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_useskill", false);
                if (var2 != null) {
                  PasswordValidator.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider", param1);
                if (null != var2) {
                  ScreenPoint.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_monster", false);
                if (var2 != null) {
                  AccountRequestState.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_trap", false);
                if (var2 != null) {
                  DungeonAssault.field_H = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_guardian", false);
                if (var2 != null) {
                  DisplayMode.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raiders", false);
                if (null != var2) {
                  AchievementSubmission.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_monsters", param1);
                if (null != var2) {
                  LoginDialogState.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_traps", false);
                if (var2 != null) {
                  SecondaryNodeDeque.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_guardians", false);
                if (var2 != null) {
                  PackedBitSet.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_no_defences", false);
                if (var2 != null) {
                  ValidatedTextField.field_V = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_defences", false);
                if (null != var2) {
                  CheckboxWidget.field_M = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_no_raids", false);
                if (var2 != null) {
                  IntrusiveNodeHashTable.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_outcome", false);
                if (null != var2) {
                  TextFieldValidator.field_k = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raids", false);
                if (null != var2) {
                  DungeonBuilderScreen.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_income_rate", false);
                if (var2 != null) {
                  ChatMessage.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_unspent_x", false);
                if (null != var2) {
                  GrowableIntArray.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_highest_x", false);
                if (var2 != null) {
                  ProgressUpdateRequest.field_j = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_renown_x", false);
                if (null != var2) {
                  MusicPatch.field_s = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_confirm_changes", false);
                if (null != var2) {
                  TextLinkRenderer.field_h = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_confirm_changes_dungeon", false);
                if (var2 != null) {
                  CipherPacketBuffer.field_x = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_confirm_changes_stable", false);
                if (var2 != null) {
                  StrongCacheEntry.field_F = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_save_and_exit", param1);
                if (null != var2) {
                  IntroSequenceScreen.field_u = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_exit_without_saving", false);
                if (var2 != null) {
                  RaidRankingsRequest.field_o = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_save_and_exit_brief", false);
                if (var2 != null) {
                  DraggableWidgetContainer.field_M = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_exit_without_saving_brief", false);
                if (var2 != null) {
                  ProgressMessageDialog.field_Lb = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_warning_activate_dungeon", false);
                if (var2 != null) {
                  SecondaryNodeDeque.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dungeon_builder_hint", false);
                if (var2 != null) {
                  VolumeAdjustedMusicTrack.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_activate_dungeon_dialog_title", false);
                if (var2 != null) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_activate_dungeon_dialog_body", param1);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_raider_recruitment_hint", param1);
                if (var2 != null) {
                  IntegerListNode.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_dismiss_tooltip", false);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_revive_tooltip", param1);
                if (null != var2) {
                  PlainTextTooltip.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_heal_tooltip", false);
                if (null != var2) {
                  RaidMusicPlayback.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_recruit_tooltip", false);
                if (null != var2) {
                  IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_heading", param1);
                if (null != var2) {
                  LoginRequestType.field_a = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_age_x", false);
                if (null != var2) {
                  ScreenWipeTransition.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_age_one", param1);
                if (var2 != null) {
                  MatchingFieldValidator.field_m = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_mastery_x", false);
                if (null != var2) {
                  WeightedCacheEntry.field_y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_mastery_one", false);
                if (null != var2) {
                  AsyncUrlDownload.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_aggression", false);
                if (var2 != null) {
                  DungeonRoomType.field_f = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_achievement", false);
                if (var2 != null) {
                  TextLayout.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_external", false);
                if (var2 != null) {
                  GzipDecompressor.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_requirements_unknown", false);
                if (var2 != null) {
                  CheckboxRenderer.field_e = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_title_hint", param1);
                if (var2 != null) {
                  DungeonAssault.field_G = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_recently_raided_by", false);
                if (null != var2) {
                  InsetIconLabelRenderer.field_o = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_redistribute", false);
                if (null != var2) {
                  MarkerSliderWidget.field_P = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_spy", false);
                if (var2 != null) {
                  RaidRankingsQueue.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_sacrifice_raider", false);
                if (null != var2) {
                  WeightedCacheEntry.field_D = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_sacrifice_greenskin", param1);
                if (var2 != null) {
                  GameRequestBuffers.field_g = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_sacrifice_goblin", param1);
                if (var2 != null) {
                  NetworkArchiveRequest.field_F = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_scout_room", false);
                if (var2 != null) {
                  StableScreenAssets.field_c = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_revive", false);
                if (var2 != null) {
                  RaidActionResult.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_ability_glamour", false);
                if (null != var2) {
                  QueuedGameServiceRequest.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_ability_boostsneak", param1);
                if (null != var2) {
                  ArchiveNetworkClient.field_r = IntrusiveDequeCursor.decodeCp1252Bytes(var2, param1);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_hint_ability_boostdef", param1);
                if (var2 != null) {
                  QueuedAchievementQuery.field_i = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_acv_hunter_singleton", false);
                if (var2 != null) {
                  SavedRasterState.field_y = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_acv_hunter", false);
                if (var2 != null) {
                  ModalDialogHost.field_H = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_acv_riches", false);
                if (null != var2) {
                  HighscoreSubmission.field_q = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("text_acv_habit", param1);
                if (var2 != null) {
                  ProxyAuthenticationRequiredException.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("title_dtdtdt", param1);
                if (var2 != null) {
                  ValidationStatusIcon.field_K = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("renowntable_column_text,0", false);
                if (null != var2) {
                  CheckboxWidget.field_J[0] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("renowntable_column_text,1", false);
                if (null != var2) {
                  CheckboxWidget.field_J[1] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("renowntable_column_text,2", param1);
                if (var2 != null) {
                  CheckboxWidget.field_J[2] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("renowntable_column_text,3", false);
                if (null != var2) {
                  CheckboxWidget.field_J[3] = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("renowntable_error", false);
                if (var2 != null) {
                  DungeonRoomType.field_D = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                var2 = DungeonProfileState.readNamedDungeonTextBytes("achievement_title", false);
                if (var2 != null) {
                  DungeonBuilderInterfaceSupport.field_b = IntrusiveDequeCursor.decodeCp1252Bytes(var2, false);
                }
                DungeonLocalizationResources.field_d = null;
            }
            void run() {
                var3 = DungeonAssault.field_K;
                try {
                  loadAchievementsInstructionsAndAdventurerNames();
                  if (finished) return;
                  loadAdventurerAndAbilityDescriptions();
                  if (finished) return;
                  loadAbilitiesTitlesAndEncounterActions();
                  if (finished) return;
                  loadEncounterActionsAndRenownText();
                  if (finished) return;
                } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var2_ref = decompiledCaughtException;
                  stackIn_2776_0 = (RuntimeException) (var2_ref);
                  stackIn_2776_1 = new StringBuilder().append("ec.P(");
                  if (param0 == null) {
                    stackIn_2777_2 = "null";
                  } else {
                    stackIn_2777_2 = "{...}";
                  }
                  throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_2776_0), ((StringBuilder) (Object) stackIn_2776_1).append(stackIn_2777_2).append(',').append(param1).append(')').toString());
                }
                if (var3 != 0) {
                  stackIn_2785_0 = (!GameAppletShell.field_j);
                  GameAppletShell.field_j = stackIn_2785_0;
                }
            }
        }
        GameTextLoader decompiledBody = new GameTextLoader(param0, param1);
        decompiledBody.run();
    }

    final void backpatchIntLength(int param0, int param1) {
        try {
          this.payload[-param1 + this.position - 4] = (byte)(param1 >> 24);
          this.payload[this.position + (-param1 - 3)] = (byte)(param1 >> 16);
          this.payload[-param1 + (this.position - 2)] = (byte)(param1 >> 8);
          this.payload[-param1 + this.position - param0] = (byte)param1;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.HA(" + param0 + ',' + param1 + ')');
        }
    }

    final int readUnsignedSmart(byte param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 58) {
            this.encryptXtea((int[]) null, true);
          }
          var2_int = this.payload[this.position] & 255;
          if (var2_int < 128) {
            stackIn_7_0 = this.readUnsignedByte(true);
            return stackIn_7_0;
          }
          stackIn_5_0 = this.readUnsignedShort(param0 ^ 58) - 32768;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.EA(" + param0 + ')');
        }
    }

    final int readUnsignedMedium(int param0) {
        RuntimeException var2 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          this.position = this.position + 3;
          if (param0 >= -93) {
            this.readLong56((byte) 41);
          }
          stackIn_4_0 = ((this.payload[this.position - 3] & 255) << 16) + (((this.payload[this.position - 2] & 255) << 8) + (255 & this.payload[-1 + this.position]));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.J(" + param0 + ')');
        }
    }

    final static boolean containsPointInRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var7 = null;
        boolean stackIn_16_0 = false;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param6 < 54) {
            return true;
          }
          stackIn_16_0 = (param4 <= param2) && (param4 + param3 > param2) && (param5 >= param0) && ((param0 + param1) > param5);
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var7), "ec.CA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    final void backpatchShortLength(int param0, int param1) {
        try {
          this.payload[-param0 + this.position - 2] = (byte)(param0 >> 8);
          this.payload[-param0 + this.position - param1] = (byte)param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.AA(" + param0 + ',' + param1 + ')');
        }
    }

    final void writeString(String param0, byte param1) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = param0.indexOf('\0');
          if (0 <= var3_int) {
            throw new IllegalArgumentException("");
          }
          this.position = this.position + PacketBuffer.encodeCp1252(param0.length(), 0, this.payload, -1, this.position, (CharSequence) ((Object) param0));
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte) 0;
          if (param1 != -20) {
            field_k = (ResourceArchive) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("ec.L(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final void applyRsa(java.math.BigInteger param0, int param1, java.math.BigInteger param2) {
        RuntimeException runtimeException = null;
        int var4_int = 0;
        byte[] var5 = null;
        java.math.BigInteger var6 = null;
        java.math.BigInteger var7 = null;
        byte[] var8 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = this.position;
          this.position = 0;
          var5 = new byte[var4_int];
          this.readBytes((byte) -126, 0, var4_int, var5);
          var6 = new java.math.BigInteger(var5);
          var7 = var6.modPow(param2, param0);
          if (param1 != 2) {
            field_l = (String[]) null;
          }
          var8 = var7.toByteArray();
          this.position = 0;
          this.writeShort(var8.length, -97);
          this.writeBytes(var8, 1, var8.length, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("ec.WA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final int readSignedSmart(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = this.payload[this.position] & 255;
          if (param0 != 0) {
            stackIn_2_0 = 78;
            return stackIn_2_0;
          }
          if (var2_int >= 128) {
            stackIn_7_0 = this.readUnsignedShort(0) - 49152;
            return stackIn_7_0;
          }
          stackIn_5_0 = -64 + this.readUnsignedByte(true);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.W(" + param0 + ')');
        }
    }

    final String readNullableString(boolean param0) {
        RuntimeException var2 = null;
        Object stackIn_2_0 = null;
        String stackIn_7_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (0 == this.payload[this.position]) {
            this.position = this.position + 1;
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (!param0) {
            this.applyRsa((java.math.BigInteger) null, 11, (java.math.BigInteger) null);
          }
          stackIn_7_0 = this.readString(-100);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.Q(" + param0 + ')');
        }
    }

    final void backpatchByteLength(int param0, int param1) {
        try {
          this.payload[param1 - param0 + this.position] = (byte)param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.JA(" + param0 + ',' + param1 + ')');
        }
    }

    final int readUnsignedShort(int param0) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          this.position = this.position + 2;
          if (param0 == 0) {
            stackIn_4_0 = ((255 & this.payload[this.position - 2]) << 8) + (255 & this.payload[-1 + this.position]);
            return stackIn_4_0;
          }
          stackIn_2_0 = -80;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.UA(" + param0 + ')');
        }
    }

    final void writeVarInt(int param0, int param1) {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (0 != (param1 & -128)) {
            if ((param1 & -16384) != 0) {
              if (0 != (param1 & -2097152)) {
                if ((param1 & -268435456) != 0) {
                  this.writeByte(6, 128 | param1 >>> 28);
                }
                this.writeByte(6, param1 >>> 21 | 128);
              }
              this.writeByte(6, (param1 | 2102129) >>> 14);
            }
            this.writeByte(param0 + 268435462, 128 | param1 >>> 7);
          }
          if (param0 != -268435456) {
            return;
          }
          this.writeByte(6, param1 & 127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.IA(" + param0 + ',' + param1 + ')');
        }
    }

    final void decryptXteaRange(int param0, int[] param1, int param2, int param3) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = DungeonAssault.field_K;
        try {
          if (param3 != -10708) {
            field_q = (String) null;
          }
          var5_int = this.position;
          this.position = param2;
          var6 = (param0 - param2) / 8;
          var7 = 0;
          while (var7 < var6) {
            var8 = this.readInt(-52);
            var9 = this.readInt(param3 + 10677);
            var10 = -957401312;
            var11 = -1640531527;
            if (var13 != 0) {
              return;
            }
            var12 = 32;
            while (true) {
              incrementValue$0 = var12;
              var12--;
              if (0 < incrementValue$0) {
                var9 = var9 - (var10 + param1[(7507 & var10) >>> 11] ^ var8 + (var8 >>> 5 ^ var8 << 4));
                var10 = var10 - var11;
                var8 = var8 - (param1[3 & var10] + var10 ^ (var9 << 4 ^ var9 >>> 5) + var9);
                continue;
              }
              break;
            }
            this.position = this.position - 8;
            this.writeInt((byte) 63, var8);
            this.writeInt((byte) 63, var9);
            var7++;
          }
          this.position = var5_int;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("ec.GA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void writeInt(byte param0, int param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte)(param1 >> 24);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(param1 >> 16);
          fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)(param1 >> 8);
          fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte)param1;
          if (param0 != 63) {
            field_p = 0;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.I(" + param0 + ',' + param1 + ')');
        }
    }

    final String readString(int param0) {
        int fieldTemp$0 = 0;
        String stackIn_6_0 = null;
        String stackIn_9_0 = null;
        String stackIn_11_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        try {
          var2_int = this.position;
          do {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
          } while (this.payload[fieldTemp$0] != 0);
          var3 = -var2_int + this.position - 1;
          if (param0 >= -88) {
            stackIn_6_0 = (String) null;
            return stackIn_6_0;
          }
          if (var3 != 0) {
            stackIn_11_0 = MidiNoteMask.decodeCp1252String((byte) -24, this.payload, var3, var2_int);
            return stackIn_11_0;
          }
          stackIn_9_0 = "";
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.K(" + param0 + ')');
        }
    }

    final int appendCrc32(byte param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -106) {
            stackIn_2_0 = -109;
            return stackIn_2_0;
          }
          var3_int = TextTemplateVariables.computeCrc32(this.position, 67, param1, this.payload);
          this.writeInt((byte) 63, var3_int);
          stackIn_4_0 = var3_int;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var3), "ec.FA(" + param0 + ',' + param1 + ')');
        }
    }

    final long readLong(byte param0) {
        long var2_long = 0L;
        RuntimeException var2 = null;
        long var4 = 0L;
        long stackIn_4_0 = 0L;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 45) {
            this.payload = (byte[]) null;
          }
          var2_long = 4294967295L & (long)this.readInt(-86);
          var4 = (long)this.readInt(-94) & 4294967295L;
          stackIn_4_0 = (var2_long << 32) + var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.DA(" + param0 + ')');
        }
    }

    final int readUnsignedShortOrInt(int param0) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_5_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 1) {
            stackIn_2_0 = 73;
            return stackIn_2_0;
          }
          if (this.payload[this.position] >= 0) {
            stackIn_7_0 = this.readUnsignedShort(0);
            return stackIn_7_0;
          }
          stackIn_5_0 = 2147483647 & this.readInt(param0 - 95);
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.O(" + param0 + ')');
        }
    }

    final byte readByte(byte param0) {
        int fieldTemp$1 = 0;
        RuntimeException var2 = null;
        byte stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 2) {
            field_l = (String[]) null;
          }
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          stackIn_4_0 = this.payload[fieldTemp$1];
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.M(" + param0 + ')');
        }
    }

    final int readUnsignedByte(boolean param0) {
        int fieldTemp$1 = 0;
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            stackIn_2_0 = -37;
            return stackIn_2_0;
          }
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          stackIn_4_0 = 255 & this.payload[fieldTemp$1];
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.AB(" + param0 + ')');
        }
    }

    final static int[] findDungeonRoomDistances(int param0, int param1) {
        int[] stackIn_28_0 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int var3_int = 0;
        IntrusiveDeque var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = DungeonAssault.field_K;
        try {
          var2 = new int[DungeonGridDimensions.field_k];
          var3_int = 0;
          do {
            if (!(var3_int < DungeonGridDimensions.field_k)) {
              var2[param0] = 0;
              break;
            }
            var2[var3_int] = 2147483647;
            var3_int++;
          } while (var6 == 0);
          if (param1 != 5) {
            field_p = -121;
          }
          var3 = new IntrusiveDeque();
          var3.addFirst(new IntegerListNode(param0), false);
          while (!var3.isEmpty((byte) -87)) {
            var4 = ((IntegerListNode) (var3.removeLast((byte) -124))).field_j;
            var5 = 1 + var2[var4];
            if (var4 % DungeonGridDimensions.field_j > 0) {
              ClientSceneResources.queueReachableRoomAtDistance(var3, var2, var5, -32, -1 + var4, var4 + (-1 - var4 / DungeonGridDimensions.field_j));
            }
            if (DungeonGridDimensions.field_j - 1 > var4 % DungeonGridDimensions.field_j) {
              ClientSceneResources.queueReachableRoomAtDistance(var3, var2, var5, 120, 1 + var4, var4 - var4 / DungeonGridDimensions.field_j);
            }
            if (var4 >= DungeonGridDimensions.field_j) {
              ClientSceneResources.queueReachableRoomAtDistance(var3, var2, var5, 127, var4 - DungeonGridDimensions.field_j, (DungeonGridDimensions.field_l >> 1) + var4 - DungeonGridDimensions.field_j);
            }
            if (DungeonGridDimensions.field_k - DungeonGridDimensions.field_j > var4) {
              ClientSceneResources.queueReachableRoomAtDistance(var3, var2, var5, -105, DungeonGridDimensions.field_j + var4, var4 + (DungeonGridDimensions.field_l >> 1));
            }
            if (var6 == 0) {
              continue;
            }
            break;
          }
          stackIn_28_0 = var2;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2_ref), "ec.LA(" + param0 + ',' + param1 + ')');
        }
    }

    final void writeMedium(byte param0, int param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$0] = (byte)(param1 >> 16);
          fieldTemp$1 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$1] = (byte)(param1 >> 8);
          fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte)param1;
          if (param0 != -106) {
            this.readSignedMedium((byte) -94);
          }
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.V(" + param0 + ',' + param1 + ')');
        }
    }

    final int readVarInt(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        byte stackIn_7_0 = 0;
        int stackIn_9_0 = 0;
        RuntimeException decompiledCaughtException = null;
        byte stackOut_6_0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = DungeonAssault.field_K;
        try {
          fieldTemp$0 = this.position;
          this.position = this.position + 1;
          var2_int = this.payload[fieldTemp$0];
          if (param0 != -651413500) {
            field_q = (String) null;
          }
          var3 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var2_int >= 0))) {
            var3 = (127 & var2_int | var3) << 7;
            fieldTemp$1 = this.position;
            this.position = this.position + 1;
            stackOut_6_0 = this.payload[fieldTemp$1];
            stackIn_9_0 = stackOut_6_0;
            stackIn_7_0 = stackOut_6_0;
            if (var4 == 0) {
              var2_int = stackIn_7_0;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_9_0 = var3 | var2_int;
          }
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.R(" + param0 + ')');
        }
    }

    final boolean verifyCrc32(boolean param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          this.position = this.position - 4;
          if (!param0) {
            return true;
          }
          var2_int = TextTemplateVariables.computeCrc32(this.position, 99, 0, this.payload);
          var3 = this.readInt(-80);
          if (var2_int != var3) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var2), "ec.GB(" + param0 + ')');
        }
    }

    final void writePrefixedString(int param0, String param1) {
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = param1.indexOf('\0');
          if (var3_int >= 0) {
            throw new IllegalArgumentException("");
          }
          fieldTemp$2 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$2] = (byte) 0;
          this.position = this.position + PacketBuffer.encodeCp1252(param1.length(), 0, this.payload, param0 ^ -3, this.position, (CharSequence) ((Object) param1));
          fieldTemp$3 = this.position;
          this.position = this.position + 1;
          this.payload[fieldTemp$3] = (byte) 0;
          if (param0 != 2) {
            this.backpatchShortLength(-99, -104);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_10_0 = runtimeException;
          stackIn_10_1 = new StringBuilder().append("ec.TA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    PacketBuffer(int param0) {
        try {
          this.position = 0;
          this.payload = ByteArrayPoolSupport.acquireByteArray(param0, false);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ec.<init>(" + param0 + ')');
        }
    }

    final void writeBytes(byte[] param0, int param1, int param2, int param3) {
        int fieldTemp$0 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        var6 = DungeonAssault.field_K;
        try {
          if (param1 != 1) {
            field_j = (IndexedSprite[]) null;
          }
          var5_int = param3;
          while (param2 + param3 > var5_int) {
            fieldTemp$0 = this.position;
            this.position = this.position + 1;
            this.payload[fieldTemp$0] = param0[var5_int];
            var5_int++;
            if (var6 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("ec.PA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    PacketBuffer(byte[] param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.payload = param0;
          this.position = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("ec.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_q = "Basilisk";
        field_i = new WidgetTransitionPhase();
    }
}
