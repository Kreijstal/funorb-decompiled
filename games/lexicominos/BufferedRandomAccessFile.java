/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BufferedRandomAccessFile {
    private long field_m;
    private long field_g;
    static String field_i;
    private int field_a;
    private BoundedRandomAccessFile field_n;
    private long field_h;
    private byte[] field_j;
    static RgbSprite[] field_b;
    private int field_c;
    static FieldValidationState field_q;
    private long field_o;
    private long field_e;
    private byte[] field_p;
    static RgbSprite field_d;
    private long field_k;
    static int field_l;
    static byte[][] field_f;

    private final void flush(int param0) throws IOException {
        int var2;
        long var3;
        long var5;
        int var7;
        int var8;
        var8 = Lexicominos.field_L ? 1 : 0;
        var2 = -124 % ((param0 + 13) / 50);
        if (this.field_g != -1L) {
          if (~this.field_e != ~this.field_g) {
            this.field_n.seek((byte) -55, this.field_g);
            this.field_e = this.field_g;
          }
          this.field_n.write(1, 0, this.field_p, this.field_a);
          this.field_e = this.field_e + (long)this.field_a;
          if (this.field_e > this.field_m) {
            this.field_m = this.field_e;
          }
          var3 = -1L;
          if (this.field_k <= this.field_g &&
            this.field_g < this.field_k + (long)this.field_c) {
            var3 = this.field_g;
          } else {
            if (this.field_k >= this.field_g &&
              this.field_k < (this.field_g + (long)this.field_a)) {
              var3 = this.field_k;
            }
          }
          var5 = -1L;
          if ((this.field_g + (long)this.field_a) > this.field_k &&
            (this.field_k + (long)this.field_c) >= ((long)this.field_a + this.field_g)) {
            var5 = (long)this.field_a + this.field_g;
          } else {
            if (this.field_g < (long)this.field_c + this.field_k &&
              ((long)this.field_c + this.field_k) <= (this.field_g + (long)this.field_a)) {
              var5 = (long)this.field_c + this.field_k;
            }
          }
          if (-1L < var3 &&
            var3 < var5) {
            var7 = (int)(-var3 + var5);
            ArrayBlockSupport.copyByteRange(this.field_p, (int)(var3 - this.field_g), this.field_j, (int)(-this.field_k + var3), var7);
          }
          this.field_a = 0;
          this.field_g = -1L;
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 3 % ((-62 - param0) / 41);
        field_i = null;
        field_b = null;
        field_q = null;
        field_f = (byte[][]) null;
        field_d = null;
    }

    final void close(int param0) throws IOException {
        this.flush(126);
        this.field_n.close(true);
        if (param0 != 0) {
          this.length((byte) -30);
        }
    }

    private final void fillReadBuffer(int param0) throws IOException {
        int var2;
        int var3;
        int var4;
        var4 = Lexicominos.field_L ? 1 : 0;
        this.field_c = 0;
        if (~this.field_h != ~this.field_e) {
          this.field_n.seek((byte) -55, this.field_h);
          this.field_e = this.field_h;
        }
        this.field_k = this.field_h;
        while (this.field_c < this.field_j.length) {
          var2 = -this.field_c + this.field_j.length;
          if (200000000 < var2) {
            var2 = 200000000;
          }
          var3 = this.field_n.read(var2, this.field_c, (byte) 116, this.field_j);
          if (-1 != var3) {
            this.field_e = this.field_e + (long)var3;
            this.field_c = this.field_c + var3;
            continue;
          }
          break;
        }
        if (param0 != -29960) {
          this.length((byte) -112);
        }
    }

    final void seek(byte param0, long param1) throws IOException {
        if (param1 < 0L) {
          throw new IOException();
        }
        if (param0 != 40) {
          return;
        }
        this.field_h = param1;
    }

    final void readFully(byte[] param0, int param1) throws IOException {
        try {
          this.readFully(param1, param0, param0.length, -1);
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "be.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final long length(byte param0) {
        if (param0 != -122) {
          BufferedRandomAccessFile.clearStaticReferences((byte) 125);
        }
        return this.field_o;
    }

    final void readFully(int param0, byte[] param1, int param2, int param3) throws IOException {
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
        var14 = Lexicominos.field_L ? 1 : 0;
        try {
          try {
            if (param1.length < param0 + param2) {
              throw new ArrayIndexOutOfBoundsException(param2 + param0 - param1.length);
            }
            if (-1L != this.field_g &&
              this.field_h >= this.field_g &&
              this.field_h + (long)param2 <= (long)this.field_a + this.field_g) {
              ArrayBlockSupport.copyByteRange(this.field_p, (int)(-this.field_g + this.field_h), param1, param0, param2);
              this.field_h = this.field_h + (long)param2;
              return;
            }
            var5_long = this.field_h;
            var7 = param0;
            var8 = param2;
            if (this.field_k <= this.field_h &&
              this.field_h < ((long)this.field_c + this.field_k)) {
              var9_int = (int)((long)this.field_c + this.field_k - this.field_h);
              if (var9_int > param2) {
                var9_int = param2;
              }
              ArrayBlockSupport.copyByteRange(this.field_j, (int)(-this.field_k + this.field_h), param1, param0, var9_int);
              param2 = param2 - var9_int;
              this.field_h = this.field_h + (long)var9_int;
              param0 = param0 + var9_int;
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (this.field_j.length < param2) {
              this.field_n.seek((byte) -55, this.field_h);
              this.field_e = this.field_h;
              while (0 < param2) {
                var9_intLifetime1 = this.field_n.read(param2, param0, (byte) -121, param1);
                if (var9_intLifetime1 == -1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                param2 = param2 - var9_intLifetime1;
                this.field_e = this.field_e + (long)var9_intLifetime1;
                this.field_h = this.field_h + (long)var9_intLifetime1;
                param0 = param0 + var9_intLifetime1;
              }
              decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0) &&
              (param2 > 0)) {
              this.fillReadBuffer(-29960);
              var9_intLifetime1Lifetime1 = param2;
              if (this.field_c < var9_intLifetime1Lifetime1) {
                var9_intLifetime1Lifetime1 = this.field_c;
              }
              ArrayBlockSupport.copyByteRange(this.field_j, 0, param1, param0, var9_intLifetime1Lifetime1);
              param0 = param0 + var9_intLifetime1Lifetime1;
              this.field_h = this.field_h + (long)var9_intLifetime1Lifetime1;
              param2 = param2 - var9_intLifetime1Lifetime1;
            }
            if (this.field_g != (long)param3) {
              if (this.field_h < this.field_g &&
                0 < param2) {
                var9_intLifetime2 = param0 + (int)(-this.field_h + this.field_g);
                if (param2 + param0 < var9_intLifetime2) {
                  var9_intLifetime2 = param2 + param0;
                }
                while (var9_intLifetime2 > param0) {
                  param2--;
                  incrementValue$0 = param0;
                  param0++;
                  param1[incrementValue$0] = (byte) 0;
                  this.field_h = this.field_h + 1L;
                }
              }
              var9 = -1L;
              if (this.field_g >= var5_long &&
                this.field_g < var5_long + (long)var8) {
                var9 = this.field_g;
              } else {
                if (var5_long >= this.field_g &&
                  var5_long < (this.field_g + (long)this.field_a)) {
                  var9 = var5_long;
                }
              }
              var11 = -1L;
              if (var5_long < ((long)this.field_a + this.field_g) &&
                this.field_g + (long)this.field_a <= (long)var8 + var5_long) {
                var11 = this.field_g + (long)this.field_a;
              } else {
                if ((var5_long + (long)var8) > this.field_g &&
                  this.field_g + (long)this.field_a >= (long)var8 + var5_long) {
                  var11 = (long)var8 + var5_long;
                }
              }
              if (-1L < var9 &&
                var11 > var9) {
                var13 = (int)(var11 - var9);
                ArrayBlockSupport.copyByteRange(this.field_p, (int)(-this.field_g + var9), param1, (int)(var9 - var5_long) + var7, var13);
                if (this.field_h < var11) {
                  param2 = (int)((long)param2 - (-this.field_h + var11));
                  this.field_h = var11;
                }
              }
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_e = -1L;
            throw var5;
          }
          if (param2 > 0) {
            throw new EOFException();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_62_0 = var5_ref;
          stackIn_62_1 = new StringBuilder().append("be.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_63_2 = "null";
          } else {
            stackIn_63_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_62_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void write(int param0, byte[] param1, int param2, int param3) throws IOException {
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        Throwable decompiledCaughtException = null;
        int var5_int = 0;
        long var5_long = 0L;
        IOException var5 = null;
        RuntimeException var5_ref = null;
        long var7 = 0L;
        int var9 = 0;
        int var10 = 0;
        var10 = Lexicominos.field_L ? 1 : 0;
        try {
          try {
            if (this.field_o < (this.field_h + (long)param2)) {
              this.field_o = (long)param2 + this.field_h;
            }
            if (param3 != -31593) {
              BufferedRandomAccessFile.clearStaticReferences((byte) -7);
            }
            if (this.field_g != -1L) {
              if (this.field_g <= this.field_h) {
                if ((this.field_g + (long)this.field_a) < this.field_h) {
                  this.flush(65);
                }
              } else {
                this.flush(65);
              }
            }
            if (this.field_g != -1L &&
              ((long)param2 + this.field_h) > ((long)this.field_p.length + this.field_g)) {
              var5_int = (int)((long)this.field_p.length + (this.field_g - this.field_h));
              ArrayBlockSupport.copyByteRange(param1, param0, this.field_p, (int)(-this.field_g + this.field_h), var5_int);
              param0 = param0 + var5_int;
              this.field_h = this.field_h + (long)var5_int;
              param2 = param2 - var5_int;
              this.field_a = this.field_p.length;
              this.flush(93);
            }
            if (this.field_p.length >= param2) {
              if (param2 <= 0) {
                return;
              }
              if (this.field_g == -1L) {
                this.field_g = this.field_h;
              }
              ArrayBlockSupport.copyByteRange(param1, param0, this.field_p, (int)(-this.field_g + this.field_h), param2);
              this.field_h = this.field_h + (long)param2;
              if ((-this.field_g + this.field_h) > (long)this.field_a) {
                this.field_a = (int)(-this.field_g + this.field_h);
              }
              return;
            }
            if (~this.field_h != ~this.field_e) {
              this.field_n.seek((byte) -55, this.field_h);
              this.field_e = this.field_h;
            }
            this.field_n.write(1, param0, param1, param2);
            this.field_e = this.field_e + (long)param2;
            if (this.field_m < this.field_e) {
              this.field_m = this.field_e;
            }
            var5_long = -1L;
            var7 = -1L;
            if (this.field_k <= this.field_h &&
              this.field_h < (this.field_k + (long)this.field_c)) {
              var5_long = this.field_h;
            } else {
              if (this.field_k >= this.field_h &&
                this.field_h + (long)param2 > this.field_k) {
                var5_long = this.field_k;
              }
            }
            if ((this.field_h + (long)param2) > this.field_k &&
              (this.field_k + (long)this.field_c) >= (this.field_h + (long)param2)) {
              var7 = (long)param2 + this.field_h;
            } else {
              if ((this.field_k + (long)this.field_c) > this.field_h &&
                (long)this.field_c + this.field_k <= (long)param2 + this.field_h) {
                var7 = (long)this.field_c + this.field_k;
              }
            }
            if (var5_long > -1L &&
              var7 > var5_long) {
              var9 = (int)(var7 - var5_long);
              ArrayBlockSupport.copyByteRange(param1, (int)(-this.field_h + ((long)param0 + var5_long)), this.field_j, (int)(var5_long - this.field_k), var9);
            }
            this.field_h = this.field_h + (long)param2;
            return;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_e = -1L;
            throw var5;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_53_0 = var5_ref;
          stackIn_53_1 = new StringBuilder().append("be.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    BufferedRandomAccessFile(BoundedRandomAccessFile param0, int param1, int param2) throws IOException {
        long dupTemp$0 = 0L;
        this.field_a = 0;
        this.field_g = -1L;
        this.field_k = -1L;
        try {
          this.field_n = param0;
          dupTemp$0 = param0.length(-45);
          this.field_m = dupTemp$0;
          this.field_o = dupTemp$0;
          this.field_h = 0L;
          this.field_j = new byte[param1];
          this.field_p = new byte[param2];
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "be.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_i = "Log in";
        field_q = new FieldValidationState();
        field_d = new RgbSprite(540, 140);
    }
}
