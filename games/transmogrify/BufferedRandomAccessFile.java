/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BufferedRandomAccessFile {
    private long field_g;
    private int field_a;
    private byte[] field_e;
    private long field_c;
    private long field_i;
    private BoundedRandomAccessFile field_k;
    static String field_b;
    private int field_m;
    private long field_f;
    static ArchiveSourceManager field_j;
    private long field_n;
    static WordLanguage[] field_l;
    private byte[] field_d;
    private long field_h;

    final void seek(long param0, byte param1) throws IOException {
        if (param0 < 0L) {
          throw new IOException();
        }
        if (param1 > -119) {
          return;
        }
        this.field_f = param0;
    }

    final void close(byte param0) throws IOException {
        if (param0 > -24) {
          return;
        }
        this.flush(false);
        this.field_k.close(false);
    }

    final static void blendColoredMaskIntoRaster(int param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7, int[] param8, byte param9, int param10) {
        int var13 = 0;
        int var14 = 0;
        int incrementValue$1 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var11_int = 0;
        RuntimeException var11 = null;
        int var12 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        var20 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param9 != -53) {
            BufferedRandomAccessFile.getDiscardPromptSuffix(false, true, -95, true);
          }
          var11_int = 16711935 & param1;
          var12 = 65280 & param1;
          for (var13 = -param2; var13 < 0; var13++) {
            for (var14 = -param6; var14 < 0; var14++) {
              param7 = param3[param0++];
              if (0 == param7) {
                param10++;
              } else {
                var15 = param7 & 255;
                var16 = -var15 + 256;
                var17 = param8[param10];
                var18 = var17 & 16711935;
                var19 = var17 & 65280;
                incrementValue$1 = param10;
                param10++;
                param8[incrementValue$1] = DiskArchiveRequest.bitwiseOr(GameMenuScreen.bitwiseAnd(16711708, var19 * var16 + var12 * var15) >> 8, GameMenuScreen.bitwiseAnd(var15 * var11_int + var18 * var16 >> 8, 16711935));
              }
            }
            param0 = param0 + param4;
            param10 = param10 + param5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var11 = decompiledCaughtException;
          stackIn_15_0 = var11;
          stackIn_15_1 = new StringBuilder().append("we.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param9).append(',').append(param10).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_l = null;
        field_j = null;
        if (param0 != -11509) {
          BufferedRandomAccessFile.clearStaticReferences(45);
        }
        field_b = null;
    }

    final long length(byte param0) {
        if (param0 != 36) {
          return 67L;
        }
        return this.field_n;
    }

    private final void fillReadBuffer(boolean param0) throws IOException {
        int var2 = 0;
        int var3 = 0;
        int var4 = Transmogrify.field_A ? 1 : 0;
        this.field_a = 0;
        if (param0) {
          return;
        }
        if (~this.field_f != ~this.field_i) {
          this.field_k.seek(false, this.field_f);
          this.field_i = this.field_f;
        }
        this.field_h = this.field_f;
        while (this.field_a < this.field_e.length) {
          var2 = -this.field_a + this.field_e.length;
          if (200000000 < var2) {
            var2 = 200000000;
          }
          var3 = this.field_k.read(this.field_e, !param0 ? true : false, var2, this.field_a);
          if (var3 == -1) {
            break;
          }
          this.field_i = this.field_i + (long)var3;
          this.field_a = this.field_a + var3;
        }
    }

    final static String getDiscardPromptSuffix(boolean param0, boolean param1, int param2, boolean param3) {
        int var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param2 >= -79) {
          field_b = (String) null;
        }
        if (param3) {
          var4 += 2;
        }
        if (param0) {
          var4++;
        }
        return DialogAndOverlayRendering.field_c[var4];
    }

    final static Sprite[] createSolidNineSliceSprites(int param0, int param1, int param2, int param3) {
        if (param1 <= 110) {
          BufferedRandomAccessFile.clearStaticReferences(49);
        }
        return WordDictionary.createSolidPanelSprites(param0, param3, param2, 127, 1);
    }

    final void write(byte[] param0, int param1, byte param2, int param3) throws IOException {
        RuntimeException stackIn_54_0 = null;
        StringBuilder stackIn_54_1 = null;
        String stackIn_55_2 = null;
        Throwable decompiledCaughtException = null;
        int var5_int = 0;
        long var5_long = 0L;
        IOException var5 = null;
        RuntimeException var5_ref = null;
        long var7 = 0L;
        int var9 = 0;
        int var10 = 0;
        var10 = Transmogrify.field_A ? 1 : 0;
        try {
          try {
            if (this.field_n < this.field_f + (long)param1) {
              this.field_n = this.field_f + (long)param1;
            }
            if (this.field_c != -1L && (this.field_c > this.field_f ||
              (this.field_c + (long)this.field_m) < this.field_f)) {
              this.flush(false);
            }
            if (param2 <= 52) {
              BufferedRandomAccessFile.clearStaticReferences(48);
            }
            if (-1L != this.field_c &&
              this.field_f + (long)param1 > this.field_c + (long)this.field_d.length) {
              var5_int = (int)(-this.field_f + (this.field_c + (long)this.field_d.length));
              ArrayBlockSupport.copyByteRange(param0, param3, this.field_d, (int)(-this.field_c + this.field_f), var5_int);
              param1 = param1 - var5_int;
              this.field_f = this.field_f + (long)var5_int;
              param3 = param3 + var5_int;
              this.field_m = this.field_d.length;
              this.flush(false);
            }
            if (this.field_d.length >= param1) {
              if (param1 <= 0) {
                return;
              }
              if (-1L == this.field_c) {
                this.field_c = this.field_f;
              }
              ArrayBlockSupport.copyByteRange(param0, param3, this.field_d, (int)(this.field_f - this.field_c), param1);
              this.field_f = this.field_f + (long)param1;
              if (-this.field_c + this.field_f > (long)this.field_m) {
                this.field_m = (int)(-this.field_c + this.field_f);
              }
              return;
            }
            if (~this.field_i != ~this.field_f) {
              this.field_k.seek(false, this.field_f);
              this.field_i = this.field_f;
            }
            this.field_k.write((byte) 63, param0, param1, param3);
            this.field_i = this.field_i + (long)param1;
            if (this.field_i > this.field_g) {
              this.field_g = this.field_i;
            }
            var5_long = -1L;
            var7 = -1L;
            if (this.field_h <= this.field_f &&
              (long)this.field_a + this.field_h > this.field_f) {
              var5_long = this.field_f;
            } else {
              if (this.field_f <= this.field_h &&
                ((long)param1 + this.field_f) > this.field_h) {
                var5_long = this.field_h;
              }
            }
            if (this.field_f + (long)param1 > this.field_h &&
              (long)this.field_a + this.field_h >= this.field_f + (long)param1) {
              var7 = this.field_f + (long)param1;
            } else {
              if ((long)this.field_a + this.field_h > this.field_f &&
                ((long)param1 + this.field_f) >= ((long)this.field_a + this.field_h)) {
                var7 = this.field_h + (long)this.field_a;
              }
            }
            if (var5_long > -1L &&
              var7 > var5_long) {
              var9 = (int)(-var5_long + var7);
              ArrayBlockSupport.copyByteRange(param0, (int)(-this.field_f + (var5_long + (long)param3)), this.field_e, (int)(var5_long - this.field_h), var9);
            }
            this.field_f = this.field_f + (long)param1;
            return;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_i = -1L;
            throw var5;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_54_0 = var5_ref;
          stackIn_54_1 = new StringBuilder().append("we.F(");
          if (param0 == null) {
            stackIn_55_2 = "null";
          } else {
            stackIn_55_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_54_0), ((StringBuilder) (Object) stackIn_54_1).append(stackIn_55_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void flush(boolean param0) throws IOException {
        long var2;
        long var4;
        int var6;
        int var7;
        int var6Lifetime1;
        var7 = Transmogrify.field_A ? 1 : 0;
        if (param0) {
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_c != -1L) {
          if (~this.field_i != ~this.field_c) {
            this.field_k.seek(false, this.field_c);
            this.field_i = this.field_c;
          }
          this.field_k.write((byte) 71, this.field_d, this.field_m, 0);
          this.field_i = this.field_i + (long)this.field_m;
          if (this.field_i > this.field_g) {
            this.field_g = this.field_i;
          }
          var2 = -1L;
          var4 = -1L;
          if (this.field_h <= this.field_c &&
            this.field_h + (long)this.field_a > this.field_c) {
            var2 = this.field_c;
          } else {
            if (this.field_c <= this.field_h &&
              this.field_h < ((long)this.field_m + this.field_c)) {
              var2 = this.field_h;
            }
          }
          if ((long)this.field_m + this.field_c > this.field_h &&
            (long)this.field_a + this.field_h >= (long)this.field_m + this.field_c) {
            var4 = this.field_c + (long)this.field_m;
          } else {
            if (this.field_c < ((long)this.field_a + this.field_h)) {
              if (((long)this.field_m + this.field_c) < ((long)this.field_a + this.field_h)) {
                if (var2 > -1L &&
                  var4 > var2) {
                  var6 = (int)(var4 - var2);
                  ArrayBlockSupport.copyByteRange(this.field_d, (int)(-this.field_c + var2), this.field_e, (int)(-this.field_h + var2), var6);
                }
                this.field_c = -1L;
                this.field_m = 0;
                decompiledFrameRemainder0 = false;
              }
              else {
                var4 = (long)this.field_a + this.field_h;
              }
            }
          }
          if (decompiledFrameRemainder0) {
            if (var2 > -1L &&
              var4 > var2) {
              var6Lifetime1 = (int)(var4 - var2);
              ArrayBlockSupport.copyByteRange(this.field_d, (int)(-this.field_c + var2), this.field_e, (int)(-this.field_h + var2), var6Lifetime1);
            }
            this.field_c = -1L;
            this.field_m = 0;
          }
        }

    }

    final void readFully(int param0, int param1, byte[] param2, byte param3) throws IOException {
        int incrementValue$0 = 0;
        RuntimeException stackIn_62_0 = null;
        StringBuilder stackIn_62_1 = null;
        String stackIn_63_2 = null;
        Throwable decompiledCaughtException = null;
        long var5_long = 0L;
        IOException var5 = null;
        RuntimeException var5_ref = null;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        long var9 = 0L;
        long var11 = 0L;
        int var13 = 0;
        int var14 = 0;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime1Lifetime1;
        var14 = Transmogrify.field_A ? 1 : 0;
        try {
          try {
            if (param2.length < param1 + param0) {
              throw new ArrayIndexOutOfBoundsException(param1 + param0 - param2.length);
            }
            if (-1L != this.field_c &&
              this.field_c <= this.field_f &&
              this.field_c + (long)this.field_m >= this.field_f + (long)param1) {
              ArrayBlockSupport.copyByteRange(this.field_d, (int)(-this.field_c + this.field_f), param2, param0, param1);
              this.field_f = this.field_f + (long)param1;
              return;
            }
            var5_long = this.field_f;
            var7 = param0;
            if (param3 != 0) {
              return;
            }
            var8 = param1;
            if (this.field_f >= this.field_h &&
              (long)this.field_a + this.field_h > this.field_f) {
              var9_int = (int)((long)this.field_a + (this.field_h - this.field_f));
              if (var9_int > param1) {
                var9_int = param1;
              }
              ArrayBlockSupport.copyByteRange(this.field_e, (int)(-this.field_h + this.field_f), param2, param0, var9_int);
              param0 = param0 + var9_int;
              this.field_f = this.field_f + (long)var9_int;
              param1 = param1 - var9_int;
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (this.field_e.length < param1) {
              this.field_k.seek(false, this.field_f);
              this.field_i = this.field_f;
              while (param1 > 0) {
                var9_intLifetime1 = this.field_k.read(param2, true, param1, param0);
                if (var9_intLifetime1 == -1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                param0 = param0 + var9_intLifetime1;
                this.field_f = this.field_f + (long)var9_intLifetime1;
                this.field_i = this.field_i + (long)var9_intLifetime1;
                param1 = param1 - var9_intLifetime1;
              }
              decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0) &&
              (param1 > 0)) {
              this.fillReadBuffer(false);
              var9_intLifetime1Lifetime1 = param1;
              if (var9_intLifetime1Lifetime1 > this.field_a) {
                var9_intLifetime1Lifetime1 = this.field_a;
              }
              ArrayBlockSupport.copyByteRange(this.field_e, 0, param2, param0, var9_intLifetime1Lifetime1);
              param1 = param1 - var9_intLifetime1Lifetime1;
              this.field_f = this.field_f + (long)var9_intLifetime1Lifetime1;
              param0 = param0 + var9_intLifetime1Lifetime1;
            }
            if (-1L != this.field_c) {
              if (this.field_f < this.field_c &&
                param1 > 0) {
                var9_intLifetime2 = (int)(-this.field_f + this.field_c) + param0;
                if (var9_intLifetime2 > param0 + param1) {
                  var9_intLifetime2 = param0 + param1;
                }
                while (param0 < var9_intLifetime2) {
                  param1--;
                  incrementValue$0 = param0;
                  param0++;
                  param2[incrementValue$0] = (byte) 0;
                  this.field_f = this.field_f + 1L;
                }
              }
              var9 = -1L;
              if (var5_long <= this.field_c &&
                this.field_c < (long)var8 + var5_long) {
                var9 = this.field_c;
              } else {
                if (this.field_c <= var5_long &&
                  this.field_c + (long)this.field_m > var5_long) {
                  var9 = var5_long;
                }
              }
              var11 = -1L;
              if ((long)this.field_m + this.field_c > var5_long &&
                (this.field_c + (long)this.field_m) <= (var5_long + (long)var8)) {
                var11 = (long)this.field_m + this.field_c;
              } else {
                if (this.field_c < var5_long + (long)var8 &&
                  (long)var8 + var5_long <= (long)this.field_m + this.field_c) {
                  var11 = var5_long + (long)var8;
                }
              }
              if (var9 > -1L &&
                var9 < var11) {
                var13 = (int)(var11 - var9);
                ArrayBlockSupport.copyByteRange(this.field_d, (int)(var9 - this.field_c), param2, (int)(-var5_long + var9) + var7, var13);
                if (var11 > this.field_f) {
                  param1 = (int)((long)param1 - (var11 - this.field_f));
                  this.field_f = var11;
                }
              }
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_i = -1L;
            throw var5;
          }
          if (param1 > 0) {
            throw new EOFException();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_62_0 = var5_ref;
          stackIn_62_1 = new StringBuilder().append("we.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_63_2 = "null";
          } else {
            stackIn_63_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_62_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param3).append(')').toString());
        }
    }

    final void readFully(byte[] param0, int param1) throws IOException {
        try {
          if (param1 != 16711708) {
            BufferedRandomAccessFile.createSolidNineSliceSprites(-44, -9, 23, -38);
          }
          this.readFully(0, param0.length, param0, (byte) 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "we.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    BufferedRandomAccessFile(BoundedRandomAccessFile param0, int param1, int param2) throws IOException {
        long dupTemp$0 = 0L;
        this.field_c = -1L;
        this.field_m = 0;
        this.field_h = -1L;
        try {
          this.field_k = param0;
          dupTemp$0 = param0.length(16);
          this.field_g = dupTemp$0;
          this.field_n = dupTemp$0;
          this.field_d = new byte[param2];
          this.field_f = 0L;
          this.field_e = new byte[param1];
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "we.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_b = "Log in / Create account";
    }
}
