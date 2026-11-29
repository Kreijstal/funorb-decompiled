/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BufferedRandomAccessFile {
    private BoundedRandomAccessFile field_f;
    private int field_d;
    private long field_n;
    private long field_l;
    private long field_i;
    private byte[] field_g;
    private byte[] field_m;
    private long field_h;
    private long field_a;
    private long field_k;
    static String field_j;
    private int field_c;
    private static int[] field_b;
    static String field_e;

    final long length(int param0) {
        int var2 = -3 % ((49 - param0) / 57);
        return this.field_k;
    }

    private final void flush(byte param0) throws IOException {
        long var2;
        int var7;
        long var4;
        int var6;
        var7 = OrbDefence.field_D ? 1 : 0;
        if (param0 != 68) {
          return;
        }
        if (-1L != this.field_h) {
          if (this.field_i != this.field_h) {
            this.field_f.seek(param0 ^ -8965, this.field_h);
            this.field_i = this.field_h;
          }
          this.field_f.write(0, (byte) 127, this.field_d, this.field_m);
          this.field_i = this.field_i + (long)this.field_d;
          if (this.field_l < this.field_i) {
            this.field_l = this.field_i;
          }
          var2 = -1L;
          if (this.field_n <= this.field_h &&
            this.field_h < (this.field_n + (long)this.field_c)) {
            var2 = this.field_h;
          } else {
            if (this.field_n >= this.field_h &&
              this.field_n < (long)this.field_d + this.field_h) {
              var2 = this.field_n;
            }
          }
          var4 = -1L;
          if (((long)this.field_d + this.field_h) > this.field_n &&
            this.field_n + (long)this.field_c >= (long)this.field_d + this.field_h) {
            var4 = this.field_h + (long)this.field_d;
          } else {
            if ((long)this.field_c + this.field_n > this.field_h &&
              this.field_n + (long)this.field_c <= this.field_h + (long)this.field_d) {
              var4 = (long)this.field_c + this.field_n;
            }
          }
          if (-1L < var2 &&
            var4 > var2) {
            var6 = (int)(-var2 + var4);
            ArrayBlockSupport.copyByteRange(this.field_m, (int)(var2 - this.field_h), this.field_g, (int)(-this.field_n + var2), var6);
          }
          this.field_h = -1L;
          this.field_d = 0;
        }
    }

    final void seek(long param0, int param1) throws IOException {
        if (param0 < 0L) {
          throw new IOException();
        }
        this.field_a = param0;
        if (param1 != -1) {
          this.field_h = -49L;
        }
    }

    final static void loadCommonInterfaceAssets(ResourceArchive param0, byte param1, ResourceArchive param2, ResourceArchive param3) {
        RgbSprite var18 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var20 = null;
        int[][] var17 = null;
        int[][] var7 = null;
        IndexedSprite[] var15 = null;
        int var11_int = 0;
        RgbSprite var16 = null;
        RgbSprite var19 = null;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        int var8 = 0;
        int var9 = 0;
        int var13 = OrbDefence.field_D ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          AccountInterfaceSupport.field_f = GameSocketState.loadBitmapSpriteFramesByName(13863, "commonui", param2, "frame_top");
          MusicPatchNode.field_y = GameSocketState.loadBitmapSpriteFramesByName(13863, "commonui", param2, "frame_bottom");
          DualLinkDeque.field_c = LoginCredentialKind.loadFirstBitmapSpriteByName(param2, "jagex_logo_grey", 91, "commonui");
          FullscreenFocusCanvas.field_b = GameSocketState.loadBitmapSpriteFramesByName(13863, "commonui", param2, "button");
          StartupMesh.field_C = CrossfadingMidiPcmStream.loadAlphaBitmapSpriteFramesByName("commonui", param2, "validation", -69);
          StandardContentDialog.field_bb = (BitmapFont) ((Object) LockedLevelAndStartupSupport.loadBitmapFontByName("arezzo12", (byte) -124, "commonui", param2, param3));
          SharedInterfaceResources.field_f = (BitmapFont) ((Object) LockedLevelAndStartupSupport.loadBitmapFontByName("arezzo14", (byte) -111, "commonui", param2, param3));
          if (param1 <= 91) {
            ResourceArchive var14 = (ResourceArchive) null;
            BufferedRandomAccessFile.loadCommonInterfaceAssets((ResourceArchive) null, (byte) 9, (ResourceArchive) null, (ResourceArchive) null);
          }
          ParagraphTextPainter.field_b = (BitmapFont) ((Object) LockedLevelAndStartupSupport.loadBitmapFontByName("arezzo14bold", (byte) -120, "commonui", param2, param3));
          var18 = new RgbSprite(param0.getFileByName("", 1, "button.gif"), (java.awt.Component) ((Object) GameAppletShell.field_f));
          DiskArchiveRequest.loadFirstIndexedSpriteByName(false, "commonui", param2, "dropdown");
          var5 = IndexedSpritePixelPlanes.loadIndexedSpriteFramesByName(-9945, param2, "commonui", "screen_options");
          ValidationStatusWidget.field_P = new IndexedSprite[4];
          SavedAchievementRequest.field_h = new IndexedSprite[4];
          TickSliderPainter.field_n = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{SavedAchievementRequest.field_h, ValidationStatusWidget.field_P, TickSliderPainter.field_n};
          var20 = new int[4][];
          var17 = var20;
          var7 = var17;
          var7[0] = var5[0].field_k;
          for (var8 = 1; var20.length > var8; var8++) {
            var7[var8] = (int[]) ((Object) var20[0].clone());
          }
          var8Lifetime1 = var5[0].field_l[0];
          var20[2][var8Lifetime1] = 16777215;
          var20[1][var8Lifetime1] = 2394342;
          var20[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var15 = var6[var9];
            IndexedSprite[] var10 = var15;
            for (var11_int = 0; var15.length > var11_int; var11_int++) {
              var15[var11_int] = LabeledWidgetContainer.copySpriteWithPalette(var5[var9], (byte) 37, var20[var11_int]);
            }
          }
          var9Lifetime1 = var18.field_k;
          LabeledWidgetContainer.pushRasterState(126);
          var18.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_l);
          var16 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var19 = var16;
          var19.bindAsRenderTarget();
          var18.drawOpaque(0, 0);
          var11 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var18.drawOpaque(-var18.field_o + var9Lifetime1, 0);
          var12 = new RgbSprite(-(2 * var9Lifetime1) + var18.field_o, var9Lifetime1);
          var12.bindAsRenderTarget();
          var18.drawOpaque(-var9Lifetime1, 0);
          ValidatedTextField.popRasterState((byte) -105);
          FullscreenFocusCanvas.field_b = new RgbSprite[]{var16, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "dj.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final void close(byte param0) throws IOException {
        this.flush((byte) 68);
        this.field_f.close(26);
        int var2 = 0 / ((param0 + 41) / 51);
    }

    public static void clearCommonInterfaceReferences(byte param0) {
        field_j = null;
        field_e = null;
        field_b = null;
        if (param0 <= 72) {
          ResourceArchive var2 = (ResourceArchive) null;
          BufferedRandomAccessFile.loadCommonInterfaceAssets((ResourceArchive) null, (byte) 47, (ResourceArchive) null, (ResourceArchive) null);
        }
    }

    private final void fillReadBuffer(int param0) throws IOException {
        int var2;
        int var3;
        int var4;
        var4 = OrbDefence.field_D ? 1 : 0;
        this.field_c = 0;
        if (this.field_a != this.field_i) {
          this.field_f.seek(-9025, this.field_a);
          this.field_i = this.field_a;
        }
        this.field_n = this.field_a;
        while (this.field_g.length > this.field_c) {
          var2 = -this.field_c + this.field_g.length;
          if (var2 > 200000000) {
            var2 = 200000000;
          }
          var3 = this.field_f.read(this.field_c, var2, -4837, this.field_g);
          if (var3 != -1) {
            this.field_i = this.field_i + (long)var3;
            this.field_c = this.field_c + var3;
            continue;
          }
          break;
        }
        if (param0 != 200000000) {
          field_e = (String) null;
        }
    }

    final void readFully(int param0, byte param1, int param2, byte[] param3) throws IOException {
        int incrementValue$0 = 0;
        RuntimeException stackIn_60_0 = null;
        StringBuilder stackIn_60_1 = null;
        String stackIn_61_2 = null;
        Throwable decompiledCaughtException = null;
        long var5_long = 0L;
        IOException var5 = null;
        RuntimeException var5_ref = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        int var15 = 0;
        int var10_intLifetime1;
        int var10_intLifetime2;
        int var10_intLifetime1Lifetime1;
        var15 = OrbDefence.field_D ? 1 : 0;
        try {
          try {
            if (param3.length < param2 + param0) {
              throw new ArrayIndexOutOfBoundsException(-param3.length + param0 + param2);
            }
            if (this.field_h != -1L &&
              this.field_a >= this.field_h &&
              this.field_h + (long)this.field_d >= (long)param2 + this.field_a) {
              ArrayBlockSupport.copyByteRange(this.field_m, (int)(-this.field_h + this.field_a), param3, param0, param2);
              this.field_a = this.field_a + (long)param2;
              return;
            }
            var7 = -113 / ((param1 + 65) / 40);
            var5_long = this.field_a;
            var8 = param0;
            var9 = param2;
            if (this.field_n <= this.field_a &&
              this.field_a < (long)this.field_c + this.field_n) {
              var10_int = (int)((long)this.field_c + (this.field_n - this.field_a));
              if (var10_int > param2) {
                var10_int = param2;
              }
              ArrayBlockSupport.copyByteRange(this.field_g, (int)(-this.field_n + this.field_a), param3, param0, var10_int);
              this.field_a = this.field_a + (long)var10_int;
              param2 = param2 - var10_int;
              param0 = param0 + var10_int;
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (param2 > this.field_g.length) {
              this.field_f.seek(-9025, this.field_a);
              this.field_i = this.field_a;
              while (param2 > 0) {
                var10_intLifetime1 = this.field_f.read(param0, param2, -4837, param3);
                if (-1 == var10_intLifetime1) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                this.field_i = this.field_i + (long)var10_intLifetime1;
                param0 = param0 + var10_intLifetime1;
                this.field_a = this.field_a + (long)var10_intLifetime1;
                param2 = param2 - var10_intLifetime1;
              }
              decompiledFrameRemainder0 = !(decompiledFrameCompleted0);
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0) &&
              (param2 > 0)) {
              this.fillReadBuffer(200000000);
              var10_intLifetime1Lifetime1 = param2;
              if (var10_intLifetime1Lifetime1 > this.field_c) {
                var10_intLifetime1Lifetime1 = this.field_c;
              }
              ArrayBlockSupport.copyByteRange(this.field_g, 0, param3, param0, var10_intLifetime1Lifetime1);
              param0 = param0 + var10_intLifetime1Lifetime1;
              this.field_a = this.field_a + (long)var10_intLifetime1Lifetime1;
              param2 = param2 - var10_intLifetime1Lifetime1;
            }
            if (-1L != this.field_h) {
              if (this.field_h > this.field_a &&
                0 < param2) {
                var10_intLifetime2 = param0 + (int)(-this.field_a + this.field_h);
                if (var10_intLifetime2 > param0 + param2) {
                  var10_intLifetime2 = param0 + param2;
                }
                while (var10_intLifetime2 > param0) {
                  param2--;
                  incrementValue$0 = param0;
                  param0++;
                  param3[incrementValue$0] = (byte) 0;
                  this.field_a = this.field_a + 1L;
                }
              }
              var10 = -1L;
              var12 = -1L;
              if (var5_long <= this.field_h &&
                (long)var9 + var5_long > this.field_h) {
                var10 = this.field_h;
              } else {
                if (var5_long >= this.field_h &&
                  var5_long < (this.field_h + (long)this.field_d)) {
                  var10 = var5_long;
                }
              }
              if (var5_long < this.field_h + (long)this.field_d &&
                (long)var9 + var5_long >= this.field_h + (long)this.field_d) {
                var12 = (long)this.field_d + this.field_h;
              } else {
                if ((long)var9 + var5_long > this.field_h &&
                  (this.field_h + (long)this.field_d) >= (var5_long + (long)var9)) {
                  var12 = var5_long + (long)var9;
                }
              }
              if (-1L < var10 &&
                var12 > var10) {
                var14 = (int)(-var10 + var12);
                ArrayBlockSupport.copyByteRange(this.field_m, (int)(var10 - this.field_h), param3, var8 + (int)(-var5_long + var10), var14);
                if (var12 > this.field_a) {
                  param2 = (int)((long)param2 - (var12 - this.field_a));
                  this.field_a = var12;
                }
              }
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var5 = (IOException) (Object) decompiledCaughtException;
            this.field_i = -1L;
            throw var5;
          }
          if (param2 <= 0) {
            return;
          }
          throw new EOFException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_60_0 = var5_ref;
          stackIn_60_1 = new StringBuilder().append("dj.C(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_61_2 = "null";
          } else {
            stackIn_61_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_60_0), ((StringBuilder) (Object) stackIn_60_1).append(stackIn_61_2).append(')').toString());
        }
    }

    final void readFully(byte[] param0, int param1) throws IOException {
        if (param1 != 4) {
          return;
        }
        try {
          this.readFully(0, (byte) -126, param0.length, param0);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "dj.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void write(boolean param0, byte[] param1, int param2, int param3) throws IOException {
        RuntimeException stackIn_55_0 = null;
        StringBuilder stackIn_55_1 = null;
        String stackIn_56_2 = null;
        Throwable decompiledCaughtException = null;
        int var5_int = 0;
        long var5_long = 0L;
        IOException var5 = null;
        RuntimeException var5_ref = null;
        long var7 = 0L;
        int var9 = 0;
        int var10 = 0;
        var10 = OrbDefence.field_D ? 1 : 0;
        try {
          try {
            if (param0) {
              return;
            }
            if (((long)param2 + this.field_a) > this.field_k) {
              this.field_k = this.field_a + (long)param2;
            }
            if (this.field_h != -1L) {
              if (this.field_a >= this.field_h) {
                if (this.field_a > (this.field_h + (long)this.field_d)) {
                  this.flush((byte) 68);
                }
              } else {
                this.flush((byte) 68);
              }
            }
            if (this.field_h != -1L &&
              ((long)this.field_m.length + this.field_h) < (this.field_a + (long)param2)) {
              var5_int = (int)((long)this.field_m.length + this.field_h - this.field_a);
              ArrayBlockSupport.copyByteRange(param1, param3, this.field_m, (int)(this.field_a - this.field_h), var5_int);
              param3 = param3 + var5_int;
              this.field_a = this.field_a + (long)var5_int;
              param2 = param2 - var5_int;
              this.field_d = this.field_m.length;
              this.flush((byte) 68);
            }
            if (this.field_m.length >= param2) {
              if (param2 <= 0) {
                return;
              }
              if (-1L == this.field_h) {
                this.field_h = this.field_a;
              }
              ArrayBlockSupport.copyByteRange(param1, param3, this.field_m, (int)(this.field_a - this.field_h), param2);
              this.field_a = this.field_a + (long)param2;
              if ((long)this.field_d < (-this.field_h + this.field_a)) {
                this.field_d = (int)(-this.field_h + this.field_a);
              }
              return;
            }
            if (this.field_i != this.field_a) {
              this.field_f.seek(-9025, this.field_a);
              this.field_i = this.field_a;
            }
            this.field_f.write(param3, (byte) 0, param2, param1);
            this.field_i = this.field_i + (long)param2;
            if (this.field_i > this.field_l) {
              this.field_l = this.field_i;
            }
            var5_long = -1L;
            var7 = -1L;
            if (this.field_a >= this.field_n &&
              this.field_n + (long)this.field_c > this.field_a) {
              var5_long = this.field_a;
            } else {
              if (this.field_a <= this.field_n &&
                this.field_n < ((long)param2 + this.field_a)) {
                var5_long = this.field_n;
              }
            }
            if (this.field_n < (this.field_a + (long)param2) &&
              (long)param2 + this.field_a <= (long)this.field_c + this.field_n) {
              var7 = (long)param2 + this.field_a;
            } else {
              if (this.field_n + (long)this.field_c > this.field_a &&
                (this.field_a + (long)param2) >= ((long)this.field_c + this.field_n)) {
                var7 = (long)this.field_c + this.field_n;
              }
            }
            if (var5_long > -1L &&
              var7 > var5_long) {
              var9 = (int)(var7 - var5_long);
              ArrayBlockSupport.copyByteRange(param1, (int)((long)param3 + var5_long - this.field_a), this.field_g, (int)(-this.field_n + var5_long), var9);
            }
            this.field_a = this.field_a + (long)param2;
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
          stackIn_55_0 = var5_ref;
          stackIn_55_1 = new StringBuilder().append("dj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_56_2 = "null";
          } else {
            stackIn_56_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_55_0), ((StringBuilder) (Object) stackIn_55_1).append(stackIn_56_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    BufferedRandomAccessFile(BoundedRandomAccessFile param0, int param1, int param2) throws IOException {
        long dupTemp$0 = 0L;
        this.field_d = 0;
        this.field_h = -1L;
        this.field_n = -1L;
        try {
          this.field_f = param0;
          dupTemp$0 = param0.length(1);
          this.field_l = dupTemp$0;
          this.field_k = dupTemp$0;
          this.field_g = new byte[param1];
          this.field_a = 0L;
          this.field_m = new byte[param2];
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "dj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        int var0 = 0;
        long var6 = 0L;
        long var4 = 0L;
        int var2 = 0;
        int var3 = 0;
        int var1 = 0;
        field_j = "Error connecting to server. Please try using a different server.";
        field_b = new int[98304];
        for (var0 = 92682; 46341 <= var0; var0--) {
          var6 = (long)(1 + (var0 << 1));
          var4 = (long)((var0 << 1) - 1);
          var2 = (int)(-32768L + (var4 * var4 >> 18));
          var3 = (int)(-32768L + (var6 * var6 >> 18));
          if (field_b.length <= var3) {
            var3 = field_b.length - 1;
          }
          for (var1 = var2 >= 0 ? var2 : 0; var3 >= var1; var1++) {
            field_b[var1] = var0;
          }
        }
        field_e = "Orb Points";
    }
}
