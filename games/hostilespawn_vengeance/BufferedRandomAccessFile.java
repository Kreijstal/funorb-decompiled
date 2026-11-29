/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BufferedRandomAccessFile {
    private int field_m;
    private byte[] field_d;
    private long field_i;
    private BoundedRandomAccessFile field_j;
    static String field_n;
    private long field_f;
    static int field_p;
    static RgbSprite field_o;
    private int field_a;
    private long field_g;
    private long field_k;
    static RgbSprite field_l;
    private byte[] field_e;
    private long field_h;
    static int[] field_b;
    private long field_c;

    final long length(int param0) {
        int var2 = 76 % ((param0 - 55) / 48);
        return this.field_f;
    }

    final static String getLoginNameWithFallback(int param0) {
        int var1 = -119 % ((25 - param0) / 59);
        String var2 = "";
        if (null != LoginPanelAndScoreState.field_e) {
          var2 = LoginPanelAndScoreState.field_e.getAccountIdentifier(80);
        }
        if (var2.length() == 0) {
          var2 = SpriteBase.getPlayerDisplayName(-30519);
        }
        if (0 == var2.length()) {
          var2 = AccountTextAndPasswordRules.field_g;
        }
        return var2;
    }

    final void write(int param0, int param1, byte[] param2, byte param3) throws IOException {
        RuntimeException stackIn_50_0 = null;
        StringBuilder stackIn_50_1 = null;
        String stackIn_51_2 = null;
        Throwable decompiledCaughtException = null;
        int var5_int = 0;
        long var5_long = 0L;
        IOException var5 = null;
        RuntimeException var5_ref = null;
        long var7 = 0L;
        int var9 = 0;
        int var10 = 0;
        var10 = HostileSpawn.field_I ? 1 : 0;
        try {
          try {
            if (this.field_f < this.field_h + (long)param0) {
              this.field_f = (long)param0 + this.field_h;
            }
            if (param3 < 32) {
              return;
            }
            if (this.field_i != -1L && (this.field_h < this.field_i ||
              (this.field_i + (long)this.field_m) < this.field_h)) {
              this.flush(-1);
            }
            if (this.field_i != -1L &&
              ((long)param0 + this.field_h) > (this.field_i + (long)this.field_e.length)) {
              var5_int = (int)(-this.field_h + (this.field_i + (long)this.field_e.length));
              ArrayBlockSupport.copyByteRange(param2, param1, this.field_e, (int)(this.field_h - this.field_i), var5_int);
              param1 = param1 + var5_int;
              this.field_h = this.field_h + (long)var5_int;
              param0 = param0 - var5_int;
              this.field_m = this.field_e.length;
              this.flush(-1);
            }
            if (param0 <= this.field_e.length) {
              if (param0 <= 0) {
                return;
              }
              if (this.field_i == -1L) {
                this.field_i = this.field_h;
              }
              ArrayBlockSupport.copyByteRange(param2, param1, this.field_e, (int)(this.field_h - this.field_i), param0);
              this.field_h = this.field_h + (long)param0;
              if ((long)this.field_m < (this.field_h - this.field_i)) {
                this.field_m = (int)(this.field_h - this.field_i);
              }
              return;
            }
            if (this.field_k != this.field_h) {
              this.field_j.seek(-18127, this.field_h);
              this.field_k = this.field_h;
            }
            this.field_j.write(0, param2, param1, param0);
            this.field_k = this.field_k + (long)param0;
            if (this.field_g < this.field_k) {
              this.field_g = this.field_k;
            }
            var5_long = -1L;
            if (this.field_c <= this.field_h &&
              this.field_c + (long)this.field_a > this.field_h) {
              var5_long = this.field_h;
            } else {
              if (this.field_h <= this.field_c &&
                this.field_c < ((long)param0 + this.field_h)) {
                var5_long = this.field_c;
              }
            }
            var7 = -1L;
            if (this.field_c < ((long)param0 + this.field_h) &&
              ((long)this.field_a + this.field_c) >= (this.field_h + (long)param0)) {
              var7 = (long)param0 + this.field_h;
            } else {
              if (this.field_h < (this.field_c + (long)this.field_a) &&
                (this.field_h + (long)param0) >= ((long)this.field_a + this.field_c)) {
                var7 = (long)this.field_a + this.field_c;
              }
            }
            if (-1L < var5_long &&
              var7 > var5_long) {
              var9 = (int)(-var5_long + var7);
              ArrayBlockSupport.copyByteRange(param2, (int)(-this.field_h + ((long)param1 + var5_long)), this.field_d, (int)(var5_long - this.field_c), var9);
            }
            this.field_h = this.field_h + (long)param0;
            return;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_k = -1L;
            throw var5;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_50_0 = var5_ref;
          stackIn_50_1 = new StringBuilder().append("bn.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_51_2 = "null";
          } else {
            stackIn_51_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_50_0), ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param3).append(')').toString());
        }
    }

    final void close(int param0) throws IOException {
        this.flush(-1);
        this.field_j.close(-1);
        if (param0 != 0) {
          BufferedRandomAccessFile.clearStaticReferences(true);
        }
    }

    private final void flush(int param0) throws IOException {
        long var2;
        long var4;
        int var6;
        int var7;
        var7 = HostileSpawn.field_I ? 1 : 0;
        if (this.field_i != (long)param0) {
          if (~this.field_i != ~this.field_k) {
            this.field_j.seek(-18127, this.field_i);
            this.field_k = this.field_i;
          }
          this.field_j.write(0, this.field_e, 0, this.field_m);
          this.field_k = this.field_k + (long)this.field_m;
          if (this.field_g < this.field_k) {
            this.field_g = this.field_k;
          }
          var2 = -1L;
          var4 = -1L;
          if (this.field_c <= this.field_i &&
            this.field_i < this.field_c + (long)this.field_a) {
            var2 = this.field_i;
          } else {
            if (this.field_c >= this.field_i &&
              (long)this.field_m + this.field_i > this.field_c) {
              var2 = this.field_c;
            }
          }
          if (this.field_c < (this.field_i + (long)this.field_m) &&
            (this.field_c + (long)this.field_a) >= (this.field_i + (long)this.field_m)) {
            var4 = (long)this.field_m + this.field_i;
          } else {
            if (this.field_i < (long)this.field_a + this.field_c &&
              this.field_i + (long)this.field_m >= this.field_c + (long)this.field_a) {
              var4 = (long)this.field_a + this.field_c;
            }
          }
          if (var2 > -1L &&
            var2 < var4) {
            var6 = (int)(-var2 + var4);
            ArrayBlockSupport.copyByteRange(this.field_e, (int)(-this.field_i + var2), this.field_d, (int)(-this.field_c + var2), var6);
          }
          this.field_m = 0;
          this.field_i = -1L;
        }
    }

    final void readFully(byte[] param0, byte param1) throws IOException {
        if (param1 >= -65) {
          return;
        }
        try {
          this.readFully(param0, (byte) -75, 0, param0.length);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "bn.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void fillReadBuffer(int param0) throws IOException {
        int var2 = 0;
        int var3 = 0;
        int var4 = HostileSpawn.field_I ? 1 : 0;
        this.field_a = 0;
        if (param0 != 13740) {
          this.field_c = -22L;
        }
        if (this.field_h != this.field_k) {
          this.field_j.seek(param0 - 31867, this.field_h);
          this.field_k = this.field_h;
        }
        this.field_c = this.field_h;
        while (this.field_a < this.field_d.length) {
          var2 = this.field_d.length - this.field_a;
          if (var2 > 200000000) {
            var2 = 200000000;
          }
          var3 = this.field_j.read(this.field_d, false, var2, this.field_a);
          if (var3 == -1) {
            break;
          }
          this.field_a = this.field_a + var3;
          this.field_k = this.field_k + (long)var3;
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_b = null;
        field_l = null;
        field_n = null;
        field_o = null;
    }

    final static void drawTwinBeamTrail(boolean param0, int param1, WorldObject param2, int param3) {
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var4_int = 0;
        int var7 = 0;
        int var10 = 0;
        int var6 = 0;
        int var5 = 0;
        int var8 = 0;
        int var11 = 0;
        int var9 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        double var19 = 0.0;
        double var21 = 0.0;
        double var23 = 0.0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        int var28 = 0;
        int var29 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (!param0) {
            field_n = (String) null;
          }
          var12 = PendingByteArrayRead.field_p.field_e + 32;
          var13 = PendingByteArrayRead.field_p.field_g + 12;
          var14 = -var12 + IntrusiveNode.field_e;
          var15 = KeyboardInput.field_l - var13;
          var4_int = var14 << 2;
          var7 = param1 << 2;
          var10 = 1;
          var6 = param3 << 2;
          var5 = var15 << 2;
          var8 = 8;
          var11 = 1;
          var9 = 16;
          var16 = (32 - param2.field_e) * 200 / 32;
          var17 = (int)((double)var8 / 1.0);
          var18 = (int)((double)var9 / 1.2);
          var19 = 62.83185307179586 + param2.field_c;
          var21 = 12.0;
          var23 = 3.141592653589793 * var19 / 128.0;
          var25 = (int)(Math.sin(var23) * -var21);
          var26 = (int)(-var21 * Math.cos(var23));
          for (var27 = 0; var27 < 255; var27++) {
            var28 = 3 * (var27 - 128);
            if (var28 > 255) {
              var28 = 255;
            }
            if (var28 < 0) {
              var28 = 0;
            }
            DefaultTextWidgetRenderer.field_e[var27] = 256 * var27 + var28;
          }
          PasswordTextWidgetRenderer.drawTaperedGradientStroke((byte) var10, var26 + var7, var5 + var26, EntityTypeAndRenderSupport.field_c, var9, var25 + var6, (byte) var11, 85, var4_int + var25, var16, var8);
          DualLinkNodeDeque.drawTaperedGradientStroke((byte) var10, DefaultTextWidgetRenderer.field_e, (byte) var11, var17, var4_int + var25, var5 + var26, var7 + var26, var18, var16, var6 + var25, 9233);
          PasswordTextWidgetRenderer.drawTaperedGradientStroke((byte) var10, -var26 + var7, var5 - var26, EntityTypeAndRenderSupport.field_c, var9, var6 - var25, (byte) var11, 117, -var25 + var4_int, var16, var8);
          DualLinkNodeDeque.drawTaperedGradientStroke((byte) var10, DefaultTextWidgetRenderer.field_e, (byte) var11, var17, var4_int - var25, -var26 + var5, -var26 + var7, var18, var16, -var25 + var6, 9233);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "bn.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static java.applet.Applet getActiveApplet(int param0) {
        if (param0 != -1) {
          field_n = (String) null;
        }
        if (WorldObject.field_a != null) {
          return WorldObject.field_a;
        }
        return (java.applet.Applet) ((Object) RegistrationAgreementPane.field_E);
    }

    final static void awardEntityScore(int param0, WorldEntity param1) {
        try {
          if (param0 != 3) {
            WorldObject var3 = (WorldObject) null;
            BufferedRandomAccessFile.drawTwinBeamTrail(false, -123, (WorldObject) null, 64);
          }
          FullscreenFocusCanvas.addMissionScoreAndAdjustBaseline(param1.field_M, false);
          param1.field_M = 0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "bn.M(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void seek(long param0, byte param1) throws IOException {
        if (param0 < 0L) {
          throw new IOException();
        }
        if (param1 < 83) {
          WorldObject var5 = (WorldObject) null;
          BufferedRandomAccessFile.drawTwinBeamTrail(false, 118, (WorldObject) null, 42);
        }
        this.field_h = param0;
    }

    final void readFully(byte[] param0, byte param1, int param2, int param3) throws IOException {
        int incrementValue$0 = 0;
        RuntimeException stackIn_63_0 = null;
        StringBuilder stackIn_63_1 = null;
        String stackIn_64_2 = null;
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
        var14 = HostileSpawn.field_I ? 1 : 0;
        try {
          try {
            if (param3 + param2 > param0.length) {
              throw new ArrayIndexOutOfBoundsException(-param0.length + param3 + param2);
            }
            if (this.field_i != -1L &&
              this.field_h >= this.field_i &&
              (long)param3 + this.field_h <= this.field_i + (long)this.field_m) {
              ArrayBlockSupport.copyByteRange(this.field_e, (int)(-this.field_i + this.field_h), param0, param2, param3);
              this.field_h = this.field_h + (long)param3;
              return;
            }
            var5_long = this.field_h;
            var7 = param2;
            var8 = param3;
            if (this.field_c <= this.field_h &&
              (this.field_c + (long)this.field_a) > this.field_h) {
              var9_int = (int)(-this.field_h + this.field_c + (long)this.field_a);
              if (param3 < var9_int) {
                var9_int = param3;
              }
              ArrayBlockSupport.copyByteRange(this.field_d, (int)(this.field_h - this.field_c), param0, param2, var9_int);
              param2 = param2 + var9_int;
              this.field_h = this.field_h + (long)var9_int;
              param3 = param3 - var9_int;
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (param3 > this.field_d.length) {
              this.field_j.seek(-18127, this.field_h);
              this.field_k = this.field_h;
              while (param3 > 0) {
                var9_intLifetime1 = this.field_j.read(param0, false, param3, param2);
                if (var9_intLifetime1 == -1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                this.field_k = this.field_k + (long)var9_intLifetime1;
                this.field_h = this.field_h + (long)var9_intLifetime1;
                param2 = param2 + var9_intLifetime1;
                param3 = param3 - var9_intLifetime1;
              }
              decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0) &&
              (param3 > 0)) {
              this.fillReadBuffer(13740);
              var9_intLifetime1Lifetime1 = param3;
              if (this.field_a < var9_intLifetime1Lifetime1) {
                var9_intLifetime1Lifetime1 = this.field_a;
              }
              ArrayBlockSupport.copyByteRange(this.field_d, 0, param0, param2, var9_intLifetime1Lifetime1);
              param3 = param3 - var9_intLifetime1Lifetime1;
              this.field_h = this.field_h + (long)var9_intLifetime1Lifetime1;
              param2 = param2 + var9_intLifetime1Lifetime1;
            }
            if (-1L != this.field_i) {
              if (this.field_h < this.field_i &&
                param3 > 0) {
                var9_intLifetime2 = (int)(-this.field_h + this.field_i) + param2;
                if (var9_intLifetime2 > param2 + param3) {
                  var9_intLifetime2 = param3 + param2;
                }
                while (param2 < var9_intLifetime2) {
                  incrementValue$0 = param2;
                  param2++;
                  param0[incrementValue$0] = (byte) 0;
                  param3--;
                  this.field_h = this.field_h + 1L;
                }
              }
              var9 = -1L;
              if (this.field_i >= var5_long &&
                this.field_i < var5_long + (long)var8) {
                var9 = this.field_i;
              } else {
                if (this.field_i <= var5_long &&
                  var5_long < (this.field_i + (long)this.field_m)) {
                  var9 = var5_long;
                }
              }
              var11 = -1L;
              if (var5_long < (long)this.field_m + this.field_i &&
                (this.field_i + (long)this.field_m) <= (var5_long + (long)var8)) {
                var11 = (long)this.field_m + this.field_i;
              } else {
                if (this.field_i < ((long)var8 + var5_long) &&
                  this.field_i + (long)this.field_m >= var5_long + (long)var8) {
                  var11 = var5_long + (long)var8;
                }
              }
              if (var9 > -1L &&
                var11 > var9) {
                var13 = (int)(var11 - var9);
                ArrayBlockSupport.copyByteRange(this.field_e, (int)(var9 - this.field_i), param0, var7 + (int)(-var5_long + var9), var13);
                if (this.field_h < var11) {
                  param3 = (int)((long)param3 - (-this.field_h + var11));
                  this.field_h = var11;
                }
              }
            }
            if (param1 >= -17) {
              BufferedRandomAccessFile.clearStaticReferences(false);
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_k = -1L;
            throw var5;
          }
          if (param3 > 0) {
            throw new EOFException();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_63_0 = var5_ref;
          stackIn_63_1 = new StringBuilder().append("bn.K(");
          if (param0 == null) {
            stackIn_64_2 = "null";
          } else {
            stackIn_64_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_63_0), ((StringBuilder) (Object) stackIn_63_1).append(stackIn_64_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    BufferedRandomAccessFile(BoundedRandomAccessFile param0, int param1, int param2) throws IOException {
        long dupTemp$0 = 0L;
        this.field_m = 0;
        this.field_i = -1L;
        this.field_c = -1L;
        try {
          this.field_j = param0;
          dupTemp$0 = param0.length(-1);
          this.field_g = dupTemp$0;
          this.field_f = dupTemp$0;
          this.field_e = new byte[param2];
          this.field_d = new byte[param1];
          this.field_h = 0L;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "bn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_n = "This rocket launcher will help me get past blast doors and turrets.";
    }
}
