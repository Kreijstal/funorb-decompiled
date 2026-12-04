/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OffsetEntityTile extends TileOverlay {
    PositionedTileEntity field_o;
    static int field_q;
    static EmailValidationError field_m;
    boolean field_p;
    static String[] field_r;
    static String field_n;
    static volatile boolean field_t;
    static String field_u;
    static java.security.SecureRandom field_s;

    private final void replaceUnderlyingEntityInBoard(int param0, int param1, PuzzleTile[][] param2, int param3, PuzzleTile param4) {
        TileOverlay var6 = null;
        int var7 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        var7 = CrazyCrystals.field_B;
        try {
          param0 = param0 - this.field_o.field_s;
          param1 = param1 - this.field_o.field_o;
          if (param3 != 12) {
            field_t = true;
          }
          if (this.field_o != param2[param0][param1]) {
            var6 = (TileOverlay) (param2[param0][param1]);
            while (this.field_o != var6.field_l) {
              var6 = (TileOverlay) (var6.field_l);
            }
            var6.field_l = param4;
            return;
          }
          param2[param0][param1] = param4;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_12_0 = var6_ref;
          stackIn_12_1 = new StringBuilder().append("sl.FA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final boolean allowsBombBlastThrough(byte param0) {
        boolean stackIn_6_0 = false;
        if (param0 < 43) {
          field_u = (String) null;
        }
        stackIn_6_0 = (this.field_o.allowsBombBlastThrough((byte) 126)) && (this.field_l.allowsBombBlastThrough((byte) 98));
        return stackIn_6_0;
    }

    final static void configureOverlayFonts(BitmapFont param0, BitmapFont param1, int param2, int param3) {
        try {
          LoginPanel.field_L = param3;
          SurvivalBonus.field_m = param0;
          int var4_int = 37 / ((param2 - 58) / 47);
          BouncyBall.field_F = param1;
          TextMenuButton.setSessionMenuCenter(SoftwareRasterizer.field_l / 2, -20, SoftwareRasterizer.field_d / 2);
          DelayedIncomingPacket.setOverlayLineMetrics(param0.field_u + param0.field_A, param1.field_A, param0.field_A, param1.field_A + param1.field_u, (byte) -16);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sl.BA(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 16736352) {
            return true;
          }
          stackIn_7_0 = (this.field_o.canEntityMoveIntoTile(16736352, param1, param2, param3, param4, param5, param6, param7)) && (this.field_l.canEntityMoveIntoTile(16736352, param1, param2, param3, param4, param5, param6, param7));
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_10_0 = var9;
          stackIn_10_1 = new StringBuilder().append("sl.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param7).append(')').toString());
        }
    }

    final PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 90 % ((param2 + 43) / 51);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("sl.B(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        Object stackIn_10_0;
        PuzzleTile stackIn_10_1;
        PuzzleTile stackIn_10_2;
        int stackIn_10_3;
        int stackIn_10_4;
        PuzzleTile[][] stackIn_10_5;
        RgbSprite[] stackIn_11_6 = null;
        PuzzleTile stackIn_16_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzleTile var7 = null;
        RuntimeException var7_ref = null;
        ExplosionTileOverlay var8 = null;
        PuzzleTile var9 = null;
        int var10 = 0;
        var10 = CrazyCrystals.field_B;
        try {
          var7 = this.field_l;
          while (true) {
            if (var7 instanceof MirrorTile) {
              return (PuzzleTile) (this);
            }
            if (var7 instanceof TileOverlay) {
              var7 = ((TileOverlay) (var7)).field_l;
              continue;
            }
            break;
          }
          stackIn_10_0 = this;
          stackIn_10_1 = this.field_l;
          stackIn_10_2 = (PuzzleTile) (param0);
          stackIn_10_3 = param1;
          stackIn_10_4 = param2;
          stackIn_10_5 = (PuzzleTile[][]) (param3);
          if (!this.field_o.allowsBombBlastThrough((byte) 121)) {
            stackIn_11_6 = null;
          } else {
            stackIn_11_6 = (RgbSprite[]) (param4);
          }
          this.field_l = ((PuzzleTile) (Object) stackIn_10_1).applyBombBlast(stackIn_10_2, stackIn_10_3, stackIn_10_4, stackIn_10_5, stackIn_11_6, param5);
          if (this.field_o.handleDestructiveTileHit((byte) 42, param3, param0)) {
            return (PuzzleTile) (this);
          }
          ReflectionCheckAndCameraState.field_e.accumulateSpatialSound(64, param2 * 12, 12 * param1, 0, (byte) -111);
          var8 = new ExplosionTileOverlay(param0, SharedExplosionResources.field_n, this.field_l, true);
          var9 = this.field_o.removeEntityFromTile(param3, -this.field_o.field_s + param1, var8, 11460, param2 - this.field_o.field_o);
          this.field_l = (PuzzleTile) ((Object) var8);
          if (var9 == this.field_o) {
            return (PuzzleTile) (this);
          }
          this.replaceUnderlyingEntityInBoard(param1, param2, param3, 12, var9);
          stackIn_16_0 = this.field_l;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_21_0 = var7_ref;
          stackIn_21_1 = new StringBuilder().append("sl.H(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param4 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param5).append(')').toString());
        }
    }

    final PuzzleTile applyLaserBeam(LaserTraceCursor param0, byte param1, boolean param2, PuzzleTile[][] param3) {
        Object var5 = null;
        PuzzleTile var6 = null;
        PuzzleTile stackIn_8_0 = null;
        Object stackIn_10_0 = null;
        Object stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -74) {
            field_r = (String[]) null;
          }
          if (this.field_o.field_s < 0) {
            var5 = this;
            this.field_l = this.field_l.applyLaserBeam(param0, (byte) -125, param2, param3);
          } else {
            var5 = super.applyLaserBeam(param0, (byte) -89, param2, param3);
          }
          if (param2) {
            var6 = this.field_o.onMovingEntityLaserHit(param3, param0.field_a, param0.field_c, param0.field_b, true);
            if (this.field_o != var6) {
              this.replaceUnderlyingEntityInBoard(param0.field_c, param0.field_b, param3, 12, var6);
              stackIn_8_0 = this.field_l;
              return stackIn_8_0;
            }
          }
          stackIn_10_0 = var5;
          return (PuzzleTile) (stackIn_10_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("sl.S(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) (stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static boolean hasValidDisplayNameStructure(boolean param0, CharSequence param1, int param2) {
        int var6 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        int var5 = 0;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = CrazyCrystals.field_B;
        try {
          if (param1 == null) {
            return false;
          }
          var3_int = param1.length();
          if (1 > var3_int) {
            return false;
          }
          if (var3_int > 12) {
            return false;
          }
          var4 = LevelLostExitPhase.normalizeDisplayName(60136, param1);
          if (var4 != null &&
            1 <= var4.length()) {
            if (!SpatialSoundEffect.isNameSeparator(var4.charAt(0), (byte) 34) &&
              !SpatialSoundEffect.isNameSeparator(var4.charAt(-1 + var4.length()), (byte) 72)) {
              var5 = 0;
              for (var6 = 0; var6 < param1.length(); var6++) {
                var7 = param1.charAt(var6);
                if (SpatialSoundEffect.isNameSeparator((char) var7, (byte) 93)) {
                  var5++;
                } else {
                  var5 = 0;
                }
                if (var5 >= 2 &&
                  !param0) {
                  return false;
                }
              }
              if (var5 <= param2) {
                return true;
              }
              return false;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_37_0 = var3;
          stackIn_37_1 = new StringBuilder().append("sl.CA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param2).append(')').toString());
        }
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        TileInspectionEntry var3 = null;
        RuntimeException var3_ref = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.field_o.showTileTooltip(param0, param1);
          if (var3 == null) {
            var3 = this.field_l.showTileTooltip(param0 + 0, param1);
          }
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("sl.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        RasterClipSnapshot var10 = null;
        int var8 = 0;
        int var9 = 0;
        if (this.field_p &&
          this.field_o.field_s >= 0) {
          var10 = RasterClipManager.pushClippedRasterArea(SoftwareRasterizer.field_j, param4, 0, param4 + param1 * 2, SoftwareRasterizer.field_b);
          if (var10 == null) {
            return;
          }
          var8 = (this.field_o.field_m - this.field_o.field_p) * param1 * 2 / this.field_o.field_p;
          var9 = param2 * (this.field_o.field_m - this.field_o.field_p) * 2 / this.field_o.field_p;
          this.field_o.drawPositionedEntity(param3, param4 + var8 * this.field_o.field_o, param1, param2, param5 + var9 * this.field_o.field_s, 4261);
          var10.restoreClip((byte) -4);
        }
        int var7 = 68 % ((74 - param0) / 41);
    }

    final static int reverseLowBits(byte param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_3_0 = 0;
        int stackIn_7_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = CrazyCrystals.field_B;
        try {
          var3_int = 0;
          if (param0 != -24) {
            stackIn_3_0 = -34;
            return stackIn_3_0;
          }
          while (0 < param2) {
            var3_int = param1 & 1 | var3_int << 1;
            param2--;
            param1 = param1 >>> 1;
          }
          stackIn_7_0 = var3_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var3), "sl.GA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void receiveSpiderWebPropagation(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, int param5, int param6, int param7) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        try {
          if (this.field_o.passesWebUpdatesToUnderlyingTile(0)) {
            this.field_l.receiveSpiderWebPropagation(126, param1, param2, param3, param4, param5, param6, param7);
          }
          if (param0 <= 92) {
            this.field_p = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_7_0 = var9;
          stackIn_7_1 = new StringBuilder().append("sl.HA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final PuzzleTile onEntityEnteringTile(int param0, PositionedTileEntity param1, int param2, int param3, byte param4, int param5, PuzzleTile[][] param6) {
        PuzzleTile stackIn_13_0 = null;
        PuzzleTile stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        BitmapFont var9 = null;
        PuzzleTile var10 = null;
        try {
          this.field_l = this.field_l.onEntityEnteringTile(param0, param1, param2, param3, (byte) -126, param5, param6);
          if (param4 > -87) {
            var9 = (BitmapFont) null;
            OffsetEntityTile.configureOverlayFonts((BitmapFont) null, (BitmapFont) null, -42, -91);
          }
          if (param1 == this.field_o) {
            return (PuzzleTile) (this);
          }
          if (this.field_o.field_o != -param2 ||
            -param0 != this.field_o.field_s ||
            !(this.field_o.field_p * param1.field_p > param1.field_p * this.field_o.field_m + this.field_o.field_p * param1.field_m)) {
            var10 = this.field_o.onMovingEntityCollision(param0, param2 + param5 - this.field_o.field_o, param6, -31135, -this.field_o.field_s + (param0 + param3), param2, param1);
            if (this.field_o != var10) {
              this.replaceUnderlyingEntityInBoard(param3 + param0, param5 + param2, param6, 12, var10);
              stackIn_13_0 = this.field_l;
              return stackIn_13_0;
            }
          }
          stackIn_15_0 = super.onEntityEnteringTile(param0, param1, param2, param3, (byte) -117, param5, param6);
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_18_0 = var8;
          stackIn_18_1 = new StringBuilder().append("sl.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        if (param1 != -110) {
          return (PuzzleTile) null;
        }
        if (this.field_o.passesWebUpdatesToUnderlyingTile(0)) {
          this.field_l = this.field_l.receiveSpiderWebSpread(param0, (byte) -110, param2);
        }
        return (PuzzleTile) (this);
    }

    OffsetEntityTile(PositionedTileEntity param0, PuzzleTile param1) {
        super(param1);
        this.field_p = true;
        try {
          this.field_o = param0;
          this.copyTileAttribution((byte) 97, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "sl.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean canReceiveLaserBeam(boolean param0, PuzzleTile[][] param1, LaserTraceCursor param2) {
        RuntimeException var4 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            field_q = -108;
          }
          stackIn_6_0 = (this.field_o.canLaserInteractWithEntity(param2, true, param1)) && (this.field_l.canReceiveLaserBeam(param0, param1, param2));
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("sl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void propagateSpiderWebMaturity(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_o.passesWebUpdatesToUnderlyingTile(0)) {
            this.field_l.propagateSpiderWebMaturity(param0, param1, (byte) 40, param3);
          }
          if (param2 != 40) {
            this.getTileSupportFlags(true, false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("sl.EA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearOffsetTileSharedReferences(boolean param0) {
        field_m = null;
        field_s = null;
        field_n = null;
        field_u = null;
        field_r = null;
        if (!param0) {
          BitmapFont var2 = (BitmapFont) null;
          OffsetEntityTile.configureOverlayFonts((BitmapFont) null, (BitmapFont) null, 111, 59);
        }
    }

    final PuzzleTile reorderOffsetEntityOverlay(byte param0) {
        LaserBeamTile var3;
        PositionedTileEntity var4;
        OffsetEntityTile var5;
        if (this.field_l instanceof LaserBeamTile) {
          var3 = (LaserBeamTile) (this.field_l);
          if (this.field_o.field_s < 0) {
            return (PuzzleTile) (this);
          }
          this.field_l = var3.field_l;
          var3.field_l = this.reorderOffsetEntityOverlay((byte) -8);
          return (PuzzleTile) ((Object) var3);
        }
        if (param0 != -8) {
          this.receiveSpiderWebPropagation(73, 92, 59, (PuzzleTile[][]) null, -47, 116, 85, -122);
        }
        if (this.field_l instanceof PositionedTileEntity) {
          var4 = (PositionedTileEntity) (this.field_l);
          if (this.field_o.field_s <= 0 && (0 != this.field_o.field_s ||
            !(0 <= var4.field_s))) {
            return (PuzzleTile) (this);
          }
          this.field_l = var4.field_l;
          var4.field_l = this.reorderOffsetEntityOverlay((byte) -8);
          return (PuzzleTile) ((Object) var4);
        }
        if (this.field_l instanceof OffsetEntityTile) {
          var5 = (OffsetEntityTile) (this.field_l);
          if (!(this.field_o.field_s <= 0) ||
            0 == this.field_o.field_s &&
            !(var5.field_o.field_s > 0)) {
            this.field_l = var5.field_l;
            var5.field_l = this.reorderOffsetEntityOverlay((byte) -8);
            return (PuzzleTile) ((Object) var5);
          }
        }
        return (PuzzleTile) (this);
    }

    final PuzzleTile onFallingObjectImpact(int param0, int param1, PuzzleTile[][] param2, PuzzleTile param3, byte param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        PuzzleTile var7 = null;
        PuzzleTile stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_l = this.field_l.onFallingObjectImpact(param0, param1, param2, param3, (byte) 127);
          if ((2 & this.field_l.getTileSupportFlags(true, false)) == 0) {
            return (PuzzleTile) (this);
          }
          var6_int = 69 % ((param4 - 73) / 42);
          var7 = this.field_o.onFallingObjectImpact(param0 - this.field_o.field_s, -this.field_o.field_o + param1, param2, param3, (byte) 126);
          if (var7 == this.field_o) {
            return (PuzzleTile) (this);
          }
          this.replaceUnderlyingEntityInBoard(param0, param1, param2, 12, var7);
          stackIn_6_0 = this.field_l;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("sl.L(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(')').toString());
        }
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        int var3 = this.field_o.getEntitySupportFlags(param1, 0);
        if ((var3 & 2) != 0) {
          var3 = var3 | 12;
        }
        int var4 = this.field_l.getTileSupportFlags(param0, param1);
        if ((2 & var4) != 0) {
          var4 = var4 | 12;
        }
        return var4 & var3;
    }

    static {
        field_n = "Warning: if you quit, you will lose any game you are in the middle of!";
        field_m = new EmailValidationError();
        field_u = "Password is valid";
        field_t = true;
    }
}
