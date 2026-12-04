/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SparkBurstTileOverlay extends TileOverlay {
    private int[] field_p;
    static int field_t;
    private int[] field_o;
    private int[] field_v;
    private int[] field_q;
    boolean field_s;
    private int[] field_m;
    private int[] field_n;
    private int[] field_r;
    static String field_x;
    static String field_u;
    private int[] field_w;

    final boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        LaserTraceCursor var10 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 16736352) {
            return true;
          }
          var10 = (LaserTraceCursor) null;
          this.canReceiveLaserBeam(true, (PuzzleTile[][]) null, (LaserTraceCursor) null);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_6_0 = var9;
          stackIn_6_1 = new StringBuilder().append("ji.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param7).append(')').toString());
        }
    }

    final boolean canReceiveLaserBeam(boolean param0, PuzzleTile[][] param1, LaserTraceCursor param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return true;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("ji.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        LaserTraceCursor var9 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -21) {
            return true;
          }
          var9 = (LaserTraceCursor) null;
          this.canReceiveLaserBeam(false, (PuzzleTile[][]) null, (LaserTraceCursor) null);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ji.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(')').toString());
        }
    }

    final boolean canReceiveTeleport(int param0) {
        if (param0 != -4128) {
          return true;
        }
        return true;
    }

    final PuzzleTile onFallingObjectImpact(int param0, int param1, PuzzleTile[][] param2, PuzzleTile param3, byte param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = -119 / ((param4 - 73) / 42);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("ji.L(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(')').toString());
        }
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          return 58;
        }
        return 3;
    }

    final static void detachMouseListeners(int param0, java.awt.Component param1) {
        try {
          int var2_int = -94 / ((param0 - 43) / 35);
          param1.removeMouseListener(IntrusiveDequeIterator.field_b);
          param1.removeMouseMotionListener(IntrusiveDequeIterator.field_b);
          param1.removeFocusListener(IntrusiveDequeIterator.field_b);
          MenuOverlay.field_b = 0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ji.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        Object stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        var7 = CrazyCrystals.field_B;
        try {
          this.field_s = true;
          var5_int = 0;
          var6 = 101 % ((param2 + 43) / 51);
          while (192 > var5_int) {
            if (this.field_m[var5_int] > 0) {
              this.field_s = false;
              this.field_v[var5_int] = this.field_v[var5_int] + this.field_r[var5_int];
              this.field_o[var5_int] = this.field_o[var5_int] + this.field_w[var5_int];
              this.field_q[var5_int] = this.field_q[var5_int] + this.field_n[var5_int];
              this.field_r[var5_int] = this.field_r[var5_int] - this.field_r[var5_int] / 8;
              this.field_w[var5_int] = this.field_w[var5_int] - this.field_w[var5_int] / 8;
              this.field_n[var5_int] = this.field_n[var5_int] - this.field_n[var5_int] / 8;
              if (this.field_q[var5_int] < 0) {
                this.field_q[var5_int] = -this.field_q[var5_int];
                if (this.field_n[var5_int] < 0) {
                  this.field_n[var5_int] = -this.field_n[var5_int];
                }
              }
              this.field_n[var5_int] = this.field_n[var5_int] - 64;
              this.field_m[var5_int] = this.field_m[var5_int] - this.field_p[var5_int];
              if (0 > this.field_m[var5_int]) {
                this.field_m[var5_int] = 0;
              }
            }
            var5_int++;
          }
          if (this.field_s) {
            stackIn_15_0 = this.field_l;
          } else {
            stackIn_15_0 = this;
          }
          return (PuzzleTile) (stackIn_15_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("ji.B(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    SparkBurstTileOverlay(PuzzleTile param0, int param1, int param2) {
        super(param0);
        int var4_int = 0;
        double var5 = 0.0;
        double var7 = 0.0;
        double var9 = 0.0;
        double var11 = 0.0;
        int var13 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        this.field_p = new int[192];
        this.field_v = new int[192];
        this.field_o = new int[192];
        this.field_n = new int[192];
        this.field_s = false;
        this.field_q = new int[192];
        this.field_r = new int[192];
        this.field_m = new int[192];
        this.field_w = new int[192];
        try {
          for (var4_int = 0; var4_int < 192; var4_int++) {
            this.field_v[var4_int] = param1 * 5461 + 32768;
            this.field_o[var4_int] = param2 * 5461 + 32768;
            this.field_q[var4_int] = 32768;
            var5 = Math.random() * 6.283185307179586;
            var7 = 1.998 * Math.random() - 0.999;
            var9 = 4096.0 * Math.pow(Math.random(), 0.3333333333333333);
            var11 = var9 * Math.sqrt(1.0 - var7 * var7);
            this.field_r[var4_int] = (int)(var11 * Math.sin(var5));
            this.field_w[var4_int] = (int)(var11 * Math.cos(var5));
            this.field_n[var4_int] = (int)(var7 * var9);
            this.field_m[var4_int] = 255;
            var13 = (int)Math.pow(4.0, Math.random() + 1.0);
            this.field_p[var4_int] = var13;
            this.field_v[var4_int] = this.field_v[var4_int] + this.field_r[var4_int];
            this.field_o[var4_int] = this.field_o[var4_int] + this.field_w[var4_int];
            this.field_q[var4_int] = this.field_q[var4_int] + this.field_n[var4_int];
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("ji.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean hasStartupLogoIntroElapsed(int param0) {
        if (param0 != 250) {
          field_t = -10;
        }
        return 250 < ClientTextEncoding.field_c ? true : false;
    }

    final void drawGlowingTileParticles(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        int var10 = 0;
        int var9;
        int var16;
        RasterClipSnapshot var17;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        var16 = CrazyCrystals.field_B;
        var17 = RasterClipManager.pushClippedRasterArea(480, param6, 0, param6 + param2 * 2, 0);
        if (var17 == null) {
          return;
        }
        param4 = param4 - 2 * param1 * param0;
        param6 = param6 - param3 * (param2 * 2);
        var9 = param1 * param2 / 3;
        for (var10 = 0; var10 < var9; var10++) {
          if (this.field_m[var10] > 0) {
            var11 = param6 + (param2 * this.field_v[var10] >> 15);
            var12 = (param1 * (this.field_o[var10] * 2 - this.field_q[var10]) >> 16) + param4;
            var13 = (65280 & ~((255 - this.field_m[var10]) * (255 - this.field_m[var10]))) << 8;
            var14 = this.field_m[var10] << 8 | this.field_m[var10] >> 1;
            var15 = var13 | var14;
            SoftwareRasterizer.addPixel(var11, var12, var15);
            SoftwareRasterizer.addPixel(-1 + var11, var12, var15 >> 1 & 8355711);
            SoftwareRasterizer.addPixel(var11 + 1, var12, (var15 & 16711423) >> 1);
            SoftwareRasterizer.addPixel(var11, -1 + var12, var15 >> 1 & 8355711);
            SoftwareRasterizer.addPixel(var11, 1 + var12, var15 >> 1 & 8355711);
          }
        }
        if (param5 != 5461) {
          this.field_n = (int[]) null;
        }
        var17.restoreClip((byte) -79);
    }

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7 = -77 / ((param0 - 74) / 41);
        this.drawGlowingTileParticles(0, param2, param1, 0, param5, 5461, param4);
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 != -8) {
          return;
        }
        field_u = null;
        field_x = null;
    }

    final int getAttributedPlayerMask(boolean param0) {
        if (param0) {
          SparkBurstTileOverlay.clearDeclaredStaticReferences((byte) -61);
        }
        return this.field_l.getAttributedPlayerMask(false);
    }

    final boolean allowsBombBlastThrough(byte param0) {
        if (param0 < 43) {
          return false;
        }
        return true;
    }

    final int getAttributionTick(int param0) {
        if (param0 != -3445) {
          field_x = (String) null;
        }
        return this.field_l.getAttributionTick(-3445);
    }

    final PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_l = this.field_l.applyBombBlast(param0, param1, param2, param3, param4, param5);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("ji.H(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param4 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_t = 55;
        field_u = "Esc";
    }
}
