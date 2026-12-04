/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TeleportParticleOverlay extends TileOverlay {
    static RgbSprite[] field_s;
    private int[] field_w;
    private int[] field_x;
    static GameConnectionStage field_y;
    private int[] field_t;
    private int[] field_v;
    private int[] field_n;
    private int[] field_p;
    private int[] field_q;
    private boolean field_m;
    static String field_r;
    private int[] field_u;
    static String field_o;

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
          var6_int = -29 % ((73 - param4) / 42);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("fm.L(").append(param0).append(',').append(param1).append(',');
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
          this.field_v = (int[]) null;
        }
        return 3;
    }

    final boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 16736352) {
            return true;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_7_0 = var9;
          stackIn_7_1 = new StringBuilder().append("fm.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param7).append(')').toString());
        }
    }

    final boolean canReceiveTeleport(int param0) {
        if (param0 != -4128) {
          this.drawTileForeground(-88, 37, -23, false, -124, 50);
        }
        return true;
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
          stackIn_4_1 = new StringBuilder().append("fm.H(");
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

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        PlayerTileEntity var9 = null;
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
          var9 = (PlayerTileEntity) null;
          this.canPlayerMoveIntoTile((byte) 57, (PuzzleTile[][]) null, 69, 76, 55, (PlayerTileEntity) null, 64);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("fm.G(").append(param0).append(',');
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

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        this.drawRadiatingTileParticles(param5, false, param1, param2, param4);
        int var7 = 114 / ((74 - param0) / 41);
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
          this.field_m = true;
          var5_int = 0;
          var6 = 110 / ((param2 + 43) / 51);
          while (var5_int < 24) {
            if (this.field_t[var5_int] > 0) {
              this.field_m = false;
              this.field_u[var5_int] = SpiderWebTile.bitwiseAnd(65535, this.field_u[var5_int] + this.field_p[var5_int] / (this.field_x[var5_int] >> 8));
              this.field_x[var5_int] = this.field_x[var5_int] + this.field_n[var5_int];
              this.field_q[var5_int] = this.field_q[var5_int] + this.field_w[var5_int];
              this.field_n[var5_int] = this.field_n[var5_int] - this.field_n[var5_int] / 8;
              this.field_w[var5_int] = this.field_w[var5_int] - this.field_w[var5_int] / 8;
              if (this.field_q[var5_int] < 0) {
                this.field_q[var5_int] = -this.field_q[var5_int];
                if (this.field_w[var5_int] < 0) {
                  this.field_w[var5_int] = -this.field_w[var5_int];
                }
              }
              this.field_w[var5_int] = this.field_w[var5_int] - 64;
              this.field_t[var5_int] = this.field_t[var5_int] - this.field_v[var5_int];
              if (this.field_t[var5_int] < 0) {
                this.field_t[var5_int] = 0;
              }
            }
            var5_int++;
          }
          if (this.field_m) {
            stackIn_15_0 = this.field_l;
          } else {
            stackIn_15_0 = this;
          }
          return (PuzzleTile) (stackIn_15_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("fm.B(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > -80) {
          TeleportParticleOverlay.clearStaticReferences(-18);
        }
        field_s = null;
        field_o = null;
        field_y = null;
        field_r = null;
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
          stackIn_7_1 = new StringBuilder().append("fm.A(").append(param0).append(',');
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

    private final void drawRadiatingTileParticles(int param0, boolean param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var12 = 0;
        int var18;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var15Lifetime1;
        var18 = CrazyCrystals.field_B;
        if (param1) {
          return;
        }
        for (var6 = 0; 24 > var6; var6++) {
          if (0 < this.field_t[var6]) {
            var7 = 32768 + (int)((double)this.field_x[var6] * Math.sin((double)this.field_u[var6] * 0.00009587379924285257));
            var8 = (int)((double)this.field_x[var6] * Math.cos((double)this.field_u[var6] * 0.00009587379924285257)) + 32768;
            var9 = param4 + (param2 * var7 >> 15);
            var10 = (param3 * (var8 * 2 - this.field_q[var6]) >> 16) + param0;
            var11 = this.field_t[var6] * param2 * param3 / 144;
            for (var12 = 0; var12 < var11 >> 6; var12++) {
              var13 = var11 - (var12 << 6);
              var14 = var13 << 23 >> 31;
              var13 = (var14 ^ var13) & 255;
              var15 = var14 ^ AccountRegistrationPanel.field_J[var6 & 3];
              var16 = 16711935 & (var15 & 16711935) * var13 >> 8;
              var17 = 65280 & var13 * (var15 & 65280) >> 8;
              var15Lifetime1 = var14 ^ (var16 | var17);
              SoftwareRasterizer.addPixel(-var12 + var9, var10, var15Lifetime1);
              if (0 < var12) {
                SoftwareRasterizer.addPixel(var12 + var9, var10, var15Lifetime1);
                SoftwareRasterizer.addPixel(var9, -var12 + var10, var15Lifetime1);
                SoftwareRasterizer.addPixel(var9, var12 + var10, var15Lifetime1);
              }
            }
          }
        }
    }

    final boolean allowsBombBlastThrough(byte param0) {
        if (param0 <= 43) {
          this.canReceiveTeleport(99);
          return true;
        }
        return true;
    }

    final int getAttributedPlayerMask(boolean param0) {
        if (param0) {
          return 67;
        }
        return this.field_l.getAttributedPlayerMask(param0);
    }

    final int getAttributionTick(int param0) {
        if (param0 != -3445) {
          return -25;
        }
        return this.field_l.getAttributionTick(-3445);
    }

    TeleportParticleOverlay(PuzzleTile param0) {
        super(param0);
        int var2_int = 0;
        int var3 = 0;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        this.field_x = new int[24];
        this.field_v = new int[24];
        this.field_w = new int[24];
        this.field_t = new int[24];
        this.field_p = new int[24];
        this.field_m = false;
        this.field_n = new int[24];
        this.field_q = new int[24];
        this.field_u = new int[24];
        try {
          for (var2_int = 0; var2_int < 24; var2_int++) {
            this.field_u[var2_int] = (int)(65536.0 * Math.random());
            this.field_x[var2_int] = 6144;
            this.field_q[var2_int] = 32768;
            this.field_p[var2_int] = (int)(Math.random() * 524288.0);
            this.field_n[var2_int] = (int)(Math.random() * 3084.0);
            this.field_w[var2_int] = (int)(-4096.0 + Math.random() * 8192.0);
            this.field_t[var2_int] = 127;
            var3 = (int)Math.pow(4.0, 1.0 + Math.random());
            this.field_v[var2_int] = var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("fm.<init>(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_y = new GameConnectionStage();
        field_r = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_o = "This game has been updated! Please reload this page.";
    }
}
