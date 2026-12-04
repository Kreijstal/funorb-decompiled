/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class PositionedTileEntity extends TileOverlay {
    static int field_r;
    transient int field_s;
    static LoginRequestType field_q;
    transient int field_p;
    static int field_n;
    transient int field_o;
    transient int field_m;

    PuzzleTile finishEntityMove(OffsetEntityTile param0, PuzzleTile[][] param1, int param2, int param3, int param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_j = true;
          if (param4 != 17512) {
            this.receiveSpiderWebPropagation(-19, -65, -62, (PuzzleTile[][]) null, 68, 12, 92, -106);
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ea.I(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        PuzzleTile var7 = null;
        int var9 = 0;
        Object stackIn_9_0;
        PuzzleTile stackIn_9_1;
        PuzzleTile stackIn_9_2;
        int stackIn_9_3;
        int stackIn_9_4;
        PuzzleTile[][] stackIn_9_5;
        RgbSprite[] stackIn_10_6 = null;
        ExplosionTileOverlay stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        ExplosionTileOverlay var8 = null;
        var9 = CrazyCrystals.field_B;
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
          stackIn_9_0 = this;
          stackIn_9_1 = this.field_l;
          stackIn_9_2 = (PuzzleTile) (param0);
          stackIn_9_3 = param1;
          stackIn_9_4 = param2;
          stackIn_9_5 = (PuzzleTile[][]) (param3);
          if (!this.allowsBombBlastThrough((byte) 97)) {
            stackIn_10_6 = null;
          } else {
            stackIn_10_6 = (RgbSprite[]) (param4);
          }
          this.field_l = ((PuzzleTile) (Object) stackIn_9_1).applyBombBlast(stackIn_9_2, stackIn_9_3, stackIn_9_4, stackIn_9_5, stackIn_10_6, param5);
          if (this.handleDestructiveTileHit((byte) 42, param3, param0)) {
            return (PuzzleTile) (this);
          }
          ReflectionCheckAndCameraState.field_e.accumulateSpatialSound(64, param2 * 12, param1 * 12, 0, (byte) -111);
          var8 = new ExplosionTileOverlay(param0, SharedExplosionResources.field_n, (PuzzleTile) null, true);
          var8.field_l = this.replaceEntityAndClearMovementProxy(param1, param2, var8, -122, param3);
          stackIn_14_0 = var8;
          return (PuzzleTile) ((Object) stackIn_14_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_17_0 = var7_ref;
          stackIn_17_1 = new StringBuilder().append("ea.H(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param4 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param5).append(')').toString());
        }
    }

    private final boolean canPlayerEnterMovingEntity(int param0, int param1, boolean param2, PuzzleTile[][] param3, int param4, PlayerTileEntity param5, int param6) {
        boolean discarded$1 = false;
        RuntimeException var8 = null;
        PositionedTileEntity var9 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            return false;
          }
          var9 = (PositionedTileEntity) null;
          discarded$1 = this.canEntityEnterRestingEntity(59, -123, (PuzzleTile[][]) null, -125, (PositionedTileEntity) null, -112, 91);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ea.QA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(')').toString());
        }
    }

    boolean canPlayerPushRestingEntity(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        PositionedTileEntity var9 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -1) {
            return false;
          }
          var9 = (PositionedTileEntity) null;
          this.onMovingEntityCollision(-31, 46, (PuzzleTile[][]) null, -62, 17, -38, (PositionedTileEntity) null);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ea.U(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param6).append(')').toString());
        }
    }

    abstract void drawPositionedEntity(boolean param0, int param1, int param2, int param3, int param4, int param5);

    void setEntityBoardPosition(int param0, int param1, int param2) {
        if (param1 != -5) {
          this.field_s = -124;
        }
    }

    final PuzzleTile replaceEntityAndClearMovementProxy(int param0, int param1, PuzzleTile param2, int param3, PuzzleTile[][] param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        PuzzleTile var7 = null;
        PuzzleTile stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = 21 % ((param3 + 63) / 52);
          var7 = this.removeEntityFromTile(param4, param0, param2, 11460, param1);
          if (var7 != this &&
            (this.field_s | this.field_o) != 0) {
            this.removePositionedEntityProxy(param1, param4, param0, (byte) -90);
          }
          stackIn_5_0 = var7;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_8_0 = var6;
          stackIn_8_1 = new StringBuilder().append("ea.MA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final PuzzleTile onEntityEnteringTile(int param0, PositionedTileEntity param1, int param2, int param3, byte param4, int param5, PuzzleTile[][] param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_2_0 = null;
        PuzzleTile stackIn_8_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_l = this.field_l.onEntityEnteringTile(param0, param1, param2, param3, (byte) -91, param5, param6);
          if (param4 > -87) {
            stackIn_2_0 = (PuzzleTile) null;
            return stackIn_2_0;
          }
          if (this.field_o == param2 &&
            param0 == this.field_s &&
            param1.field_m * this.field_p < param1.field_p * this.field_m) {
            return (PuzzleTile) (this);
          }
          stackIn_8_0 = this.onMovingEntityCollision(param0, param5 + param2, param6, -31135, param0 + param3, param2, param1);
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_13_0 = var8;
          stackIn_13_1 = new StringBuilder().append("ea.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    boolean passesWebUpdatesToUnderlyingTile(int param0) {
        if (param0 != 0) {
          this.field_m = -77;
          return true;
        }
        return true;
    }

    PuzzleTile applyLaserBeam(LaserTraceCursor param0, byte param1, boolean param2, PuzzleTile[][] param3) {
        RuntimeException var5 = null;
        PuzzleTile stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_s > 0) {
            this.field_l = this.field_l.applyLaserBeam(param0, (byte) -101, param2, param3);
            return (PuzzleTile) (this);
          }
          if (param1 > -74) {
            this.field_p = -83;
          }
          stackIn_6_0 = super.applyLaserBeam(param0, (byte) -108, param2, param3);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("ea.S(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        boolean stackIn_9_0 = false;
        boolean stackIn_11_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.field_l.canEntityMoveIntoTile(param0, param1, param2, param3, param4, param5, param6, param7)) {
            return false;
          }
          if (this.field_o == param7 &&
            param3 == this.field_s &&
            -this.field_m + this.field_p < param6.field_p) {
            return true;
          }
          if ((this.field_o | this.field_s) != 0) {
            stackIn_11_0 = this.canEntityEnterMovingEntity(param4, param6, param5, param1, param7, false, param3);
            return stackIn_11_0;
          }
          stackIn_9_0 = this.canEntityEnterRestingEntity(param0 - 16736253, param3, param1, param5, param6, param7, param4);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_16_0 = var9;
          stackIn_16_1 = new StringBuilder().append("ea.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param7).append(')').toString());
        }
    }

    abstract int getEntitySupportFlags(boolean param0, int param1);

    public static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          return;
        }
        field_q = null;
    }

    private final boolean canEntityEnterRestingEntity(int param0, int param1, PuzzleTile[][] param2, int param3, PositionedTileEntity param4, int param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 14) {
            this.setEntityBoardPosition(-7, 39, -20);
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ea.TA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final OffsetEntityTile removePositionedEntityProxy(int param0, PuzzleTile[][] param1, int param2, byte param3) {
        OffsetEntityTile stackIn_6_0 = null;
        OffsetEntityTile stackIn_11_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        OffsetEntityTile var5 = null;
        PuzzleTile var5_ref = null;
        RuntimeException var5_ref2 = null;
        TileOverlay var6 = null;
        OffsetEntityTile var7 = null;
        int var8 = 0;
        PuzzleTile var9 = null;
        OffsetEntityTile var10 = null;
        var8 = CrazyCrystals.field_B;
        try {
          param2 = param2 + this.field_s;
          param0 = param0 + this.field_o;
          if (param3 > -87) {
            var9 = (PuzzleTile) null;
            this.removeEntityFromTile((PuzzleTile[][]) null, -82, (PuzzleTile) null, -14, 66);
          }
          if (param1[param2][param0] instanceof OffsetEntityTile &&
            this == ((OffsetEntityTile) (param1[param2][param0])).field_o) {
            var10 = (OffsetEntityTile) (param1[param2][param0]);
            var5 = var10;
            param1[param2][param0] = var10.field_l;
            stackIn_6_0 = var5;
            return stackIn_6_0;
          }
          var5_ref = param1[param2][param0];
          while (true) {
            var6 = (TileOverlay) (var5_ref);
            if (var6.field_l instanceof OffsetEntityTile &&
              ((OffsetEntityTile) (var6.field_l)).field_o == this) {
              var7 = (OffsetEntityTile) (var6.field_l);
              var6.field_l = var7.field_l;
              stackIn_11_0 = var7;
              return stackIn_11_0;
            }
            var5_ref = var6.field_l;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref2 = decompiledCaughtException;
          stackIn_15_0 = var5_ref2;
          stackIn_15_1 = new StringBuilder().append("ea.EB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    PuzzleTile removeEntityFromTile(PuzzleTile[][] param0, int param1, PuzzleTile param2, int param3, int param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 11460) {
            this.updateOverlayInteractions((PuzzleTile[][]) null, 39, 69, false);
          }
          stackIn_3_0 = this.field_l;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("ea.VA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        Object stackIn_4_0 = null;
        PuzzleTile stackIn_9_0 = null;
        TeleportParticleOverlay stackIn_32_0 = null;
        PuzzleTile stackIn_37_0 = null;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        Object var6 = null;
        OffsetEntityTile var7 = null;
        int var8 = 0;
        int var9 = 0;
        PuzzleTile var10 = null;
        PuzzleTile var11 = null;
        int var12 = 0;
        TeleportTile var13 = null;
        var12 = CrazyCrystals.field_B;
        try {
          var5_int = -13 / ((-43 - param2) / 51);
          if (0 != (this.field_s | this.field_o)) {
            this.field_m = this.field_m + 1;
            if (this.field_m != this.field_p) {
              var6 = param0[this.field_s + param1][this.field_o + param3];
              while (true) {
                if (var6 instanceof LaserBeamTile) {
                  stackIn_9_0 = this.onMovingEntityLaserHit(param0, (PuzzleTile) (this), this.field_s + param1, param3 + this.field_o, true);
                  return stackIn_9_0;
                }
                if (var6 instanceof TileOverlay) {
                  var6 = ((TileOverlay) (var6)).field_l;
                  continue;
                }
                break;
              }
              return (PuzzleTile) (this);
            }
            this.onLeavingTileSupport(param3, param1, -663, param0);
            var6 = this.field_l;
            var7 = this.removePositionedEntityProxy(param3, param0, param1, (byte) -88);
            this.field_l = param0[this.field_s + param1][this.field_o + param3];
            param0[this.field_s + param1][this.field_o + param3] = this.finishEntityMove(var7, param0, this.field_o, param1 + this.field_s, 17512, this.field_s, param3 + this.field_o);
            this.field_m = 0;
            ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
            LoginMethodToken.field_g = LoginMethodToken.field_g - ArchiveNetworkClient.field_l;
            this.field_o = 0;
            this.field_s = 0;
            BallClearingBonus.field_j = BallClearingBonus.field_j - ArchiveNetworkClient.field_l;
            ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
            SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 15;
            SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 30;
            LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 30;
            WeightedLruCache.field_a = WeightedLruCache.field_a + 15;
            stackIn_4_0 = var6;
            return (PuzzleTile) (stackIn_4_0);
          }
          var6 = this;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (((TileOverlay) (var6)).field_l instanceof TeleportTile))) {
            if (((TileOverlay) (var6)).field_l instanceof TileOverlay) {
              var6 = (TileOverlay) (((TileOverlay) (var6)).field_l);
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            var13 = (TeleportTile) (((TileOverlay) (var6)).field_l);
            if ((var13.field_u | var13.field_v) != 0) {
              var8 = param3 + var13.field_v;
              var9 = var13.field_u + param1;
              if (var8 >= 0 &&
                param0[0].length > var8 &&
                var9 >= 0 &&
                var9 < param0.length) {
                if (param0[var9][var8].canReceiveTeleport(-4128)) {
                  LoginMethodToken.field_g = LoginMethodToken.field_g + 10;
                  BallClearingBonus.field_j = BallClearingBonus.field_j + 10;
                  SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 20;
                  LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 20;
                  WeightedLruCache.field_a = WeightedLruCache.field_a + 10;
                  SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 10;
                  MouseInputHandler.field_d.accumulateSpatialSound(96, 12 * param3, param1 * 12, 60, (byte) -111);
                  MouseInputHandler.field_d.accumulateSpatialSound(96, var8 * 12, var9 * 12, 60, (byte) -111);
                  if (var13.field_o > 0) {
                    var13.field_o = var13.field_o - 1;
                    if (var13.field_o == 0) {
                      ((TileOverlay) (var6)).field_l = var13.field_l;
                    }
                    ((TileOverlay) (var6)).field_l.copyTileAttribution((byte) 94, (PuzzleTile) (this));
                  }
                  var10 = this.field_l;
                  this.field_l = param0[var9][var8];
                  this.copyTileAttribution((byte) 63, this.field_l);
                  this.setEntityBoardPosition(var8, -5, var9);
                  var11 = this.resolveEntityTileHazard(var9, var8, param0, 123);
                  if (var11 == this) {
                    this.field_k = true;
                  }
                  param0[var9][var8] = var11;
                  var13.field_t = true;
                  stackIn_32_0 = new TeleportParticleOverlay(var10);
                  return (PuzzleTile) ((Object) stackIn_32_0);
                }
                WeightedLruCache.field_a = WeightedLruCache.field_a + 1;
                LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 2;
                SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 2;
                SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 1;
                this.copyTileAttribution((byte) 86, param0[var9][var8]);
              }
            }
          }
          stackIn_37_0 = this.resolveEntityTileHazard(param1, param3, param0, 122);
          return stackIn_37_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_40_0 = var5;
          stackIn_40_1 = new StringBuilder().append("ea.B(");
          if (param0 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    PuzzleTile onMovingEntityCollision(int param0, int param1, PuzzleTile[][] param2, int param3, int param4, int param5, PositionedTileEntity param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -31135) {
            this.field_p = 33;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ea.P(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    boolean canLaserInteractWithEntity(LaserTraceCursor param0, boolean param1, PuzzleTile[][] param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            return false;
          }
          this.resolveEntityTileHazard(-66, -35, (PuzzleTile[][]) null, -13);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("ea.PA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static CampaignProgressRequest queueCampaignProgressRequest(int param0, int param1, byte param2, int param3) {
        if (param2 < 59) {
          field_r = 106;
        }
        CampaignProgressRequest var4 = new CampaignProgressRequest();
        var4.field_g = new int[param1];
        var4.field_f = param0;
        NameSuggestionsPanel.field_A.addLast(0, var4);
        ArchiveSourceManager.writeCampaignProgressRequest(param3, var4, (byte) 113);
        return var4;
    }

    final PuzzleTile prepareTileForNextTick(int param0, PuzzleTile[][] param1, boolean param2, int param3) {
        RuntimeException var5 = null;
        PuzzleTile stackIn_7_0 = null;
        PuzzleTile stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if ((this.field_o | this.field_s) != 0) {
            if (this.field_m == 0) {
              this.field_m = this.field_m + 1;
            }
            param1[param0 + this.field_s][this.field_o + param3] = param1[this.field_s + param0][this.field_o + param3].onEntityEnteringTile(this.field_s, this, this.field_o, param0, (byte) -91, param3, param1);
          }
          if (!param2) {
            stackIn_9_0 = super.prepareTileForNextTick(param0, param1, false, param3);
            return stackIn_9_0;
          }
          stackIn_7_0 = (PuzzleTile) null;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_12_0 = var5;
          stackIn_12_1 = new StringBuilder().append("ea.HB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    PuzzleTile onMovingEntityLaserHit(PuzzleTile[][] param0, PuzzleTile param1, int param2, int param3, boolean param4) {
        RuntimeException var6 = null;
        PuzzleTile stackIn_2_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4) {
            return (PuzzleTile) (this);
          }
          stackIn_2_0 = (PuzzleTile) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_7_0 = var6;
          stackIn_7_1 = new StringBuilder().append("ea.GB(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    void updateOverlayInteractions(PuzzleTile[][] param0, int param1, int param2, boolean param3) {
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        PuzzleTile var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        var6 = CrazyCrystals.field_B;
        try {
          if (param3) {
            return;
          }
          if ((this.field_o | this.field_s) == 0) {
            var5 = param0[param2][param1];
            while (true) {
              if (!(var5 instanceof ExplosionTileOverlay)) {
                if (var5 instanceof TileOverlay) {
                  var5 = ((TileOverlay) (var5)).field_l;
                  continue;
                }
                break;
              }
              if (!this.handleDestructiveTileHit((byte) 42, param0, var5)) {
                ReflectionCheckAndCameraState.field_e.accumulateSpatialSound(64, param1 * 12, 12 * param2, 0, (byte) -111);
                param0[param2][param1] = (PuzzleTile) ((Object) new ExplosionTileOverlay(var5, SharedExplosionResources.field_n, this.replaceEntityAndClearMovementProxy(param2, param1, var5, 103, param0), true));
                ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l - 1;
                LoginMethodToken.field_g = LoginMethodToken.field_g - ScrollArrowButton.field_j;
                SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a - 4;
                SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j - 2;
                WeightedLruCache.field_a = WeightedLruCache.field_a - 2;
                LevelProgressUpdate.field_h = LevelProgressUpdate.field_h - 4;
                ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
                LoginMethodToken.field_g = LoginMethodToken.field_g + ArchiveNetworkClient.field_l;
                return;
              }
              break;
            }
            this.updateRestingEntity(1, param2, param0, param1);
            if ((this.field_s | this.field_o) != 0) {
              var5 = param0[param2 + this.field_s][this.field_o + param1];
              while (!(var5 instanceof ExplosionTileOverlay)) {
                if (!(var5 instanceof TileOverlay)) {
                  return;
                }
                var5 = ((TileOverlay) (var5)).field_l;
              }
              if (this.handleDestructiveTileHit((byte) 42, param0, var5)) {
                return;
              }
              ReflectionCheckAndCameraState.field_e.accumulateSpatialSound(64, param1 * 12, 12 * param2, 0, (byte) -111);
              param0[param2][param1] = this.replaceEntityAndClearMovementProxy(param2, param1, var5, -119, param0);
              param0[this.field_s + param2][this.field_o + param1] = (PuzzleTile) ((Object) new ExplosionTileOverlay(var5, SharedExplosionResources.field_n, param0[this.field_s + param2][this.field_o + param1], true));
              LoginMethodToken.field_g = LoginMethodToken.field_g - ScrollArrowButton.field_j;
              ArchiveNetworkClient.field_l = ArchiveNetworkClient.field_l - 1;
              LoginMethodToken.field_g = LoginMethodToken.field_g + ArchiveNetworkClient.field_l;
              ScrollArrowButton.field_j = ScrollArrowButton.field_j + 1;
              SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j - 2;
              SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a - 4;
              WeightedLruCache.field_a = WeightedLruCache.field_a - 2;
              LevelProgressUpdate.field_h = LevelProgressUpdate.field_h - 4;
              return;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_26_0 = var5_ref;
          stackIn_26_1 = new StringBuilder().append("ea.UA(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final boolean canEntityEnterMovingEntity(int param0, PositionedTileEntity param1, int param2, PuzzleTile[][] param3, int param4, boolean param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param5) {
            return false;
          }
          field_q = (LoginRequestType) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("ea.DB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    PuzzleTile resolveEntityTileHazard(int param0, int param1, PuzzleTile[][] param2, int param3) {
        RuntimeException var5 = null;
        PuzzleTile stackIn_2_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 > 120) {
            return (PuzzleTile) (this);
          }
          stackIn_2_0 = (PuzzleTile) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("ea.OA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(')').toString());
        }
    }

    final void receiveSpiderWebPropagation(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, int param5, int param6, int param7) {
        PositionedTileEntity var10 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var9 = null;
        try {
          if (this.passesWebUpdatesToUnderlyingTile(0)) {
            this.field_l.receiveSpiderWebPropagation(97, param1, param2, param3, param4, param5, param6, param7);
          }
          if (param0 <= 92) {
            var10 = (PositionedTileEntity) null;
            this.onMovingEntityCollision(114, -55, (PuzzleTile[][]) null, -103, -43, -87, (PositionedTileEntity) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_7_0 = var9;
          stackIn_7_1 = new StringBuilder().append("ea.HA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    final void propagateSpiderWebMaturity(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param2 != 40) {
            this.onLeavingTileSupport(0, 110, -35, (PuzzleTile[][]) null);
          }
          if (this.passesWebUpdatesToUnderlyingTile(0)) {
            this.field_l.propagateSpiderWebMaturity(param0, param1, (byte) 40, param3);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ea.EA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var9 = 0;
        int var10 = 0;
        int var7 = 54 / ((74 - param0) / 41);
        if (this.field_s > 0) {
          return;
        }
        RasterClipSnapshot var8 = RasterClipManager.pushClippedRasterArea(SoftwareRasterizer.field_j, param4, 0, param4 + 2 * param1, SoftwareRasterizer.field_b);
        if (var8 != null) {
          var9 = 2 * this.field_m * param1 / this.field_p;
          var10 = param2 * (this.field_m * 2) / this.field_p;
          this.drawPositionedEntity(param3, var9 * this.field_o + param4, param1, param2, param5 + this.field_s * var10, 4261);
          var8.restoreClip((byte) -35);
          return;
        }
    }

    final boolean canReceiveLaserBeam(boolean param0, PuzzleTile[][] param1, LaserTraceCursor param2) {
        RuntimeException var4 = null;
        LaserTraceCursor stackIn_5_1 = null;
        boolean stackIn_6_2 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            return false;
          }
          stackIn_5_1 = (LaserTraceCursor) (param2);
          stackIn_6_2 = !(param0);
          stackIn_10_0 = (this.canLaserInteractWithEntity(stackIn_5_1, stackIn_6_2, param1)) && (this.field_l.canReceiveLaserBeam(false, param1, param2));
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("ea.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    void drawEntityInHole(int param0, int param1, int param2, int param3, boolean param4) {
        this.drawPositionedEntity(false, param1, param2, param0, param0 + param3, 4261);
        if (!param4) {
          field_q = (LoginRequestType) null;
        }
    }

    PositionedTileEntity(PuzzleTile param0) {
        super(param0);
        this.field_p = 12;
    }

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        boolean stackIn_10_0 = false;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!this.field_l.canPlayerMoveIntoTile(param0, param1, param2, param3, param4, param5, param6)) {
            return false;
          }
          if (this.field_o == param6 &&
            this.field_s == param3 &&
            param5.field_p > -this.field_m + this.field_p) {
            return true;
          }
          if ((this.field_o | this.field_s) == 0) {
            stackIn_12_0 = this.canPlayerPushRestingEntity(param3, -1, param4, param1, param6, param5, param2);
            return stackIn_12_0;
          }
          stackIn_10_0 = this.canPlayerEnterMovingEntity(param2, param6, true, param1, param4, param5, param3);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_17_0 = var8;
          stackIn_17_1 = new StringBuilder().append("ea.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param6).append(')').toString());
        }
    }

    void updateRestingEntity(int param0, int param1, PuzzleTile[][] param2, int param3) {
        try {
          if (param0 != 1) {
            this.passesWebUpdatesToUnderlyingTile(113);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ea.LA(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        if (this.passesWebUpdatesToUnderlyingTile(param1 ^ -110)) {
          this.field_l = this.field_l.receiveSpiderWebSpread(param0, (byte) -110, param2);
        }
        if (param1 == -110) {
          return (PuzzleTile) (this);
        }
        return (PuzzleTile) null;
    }

    final OffsetEntityTile findOwnedOffsetTile(int param0, int param1, PuzzleTile[][] param2, int param3) {
        PuzzleTile var5 = null;
        int var6 = 0;
        OffsetEntityTile stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var6 = CrazyCrystals.field_B;
        try {
          if (param3 <= 58) {
            this.updateTileOverlay((PuzzleTile[][]) null, 70, (byte) 75, -111);
          }
          var5 = param2[param0 + this.field_s][this.field_o + param1];
          while (true) {
            if (var5 instanceof OffsetEntityTile &&
              this == ((OffsetEntityTile) (var5)).field_o) {
              stackIn_7_0 = (OffsetEntityTile) (var5);
              return stackIn_7_0;
            }
            var5 = ((TileOverlay) (var5)).field_l;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_11_0 = var5_ref;
          stackIn_11_1 = new StringBuilder().append("ea.WA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    OffsetEntityTile beginEntityMove(PuzzleTile[][] param0, int param1, boolean param2, int param3, int param4, int param5) {
        OffsetEntityTile var7 = null;
        RuntimeException var7_ref = null;
        OffsetEntityTile var8 = null;
        OffsetEntityTile stackIn_3_0 = null;
        OffsetEntityTile stackIn_7_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if ((this.field_s | this.field_o) != 0) {
            if (!param2) {
              return null;
            }
            stackIn_7_0 = (OffsetEntityTile) null;
            return stackIn_7_0;
          }
          this.field_s = param3;
          this.field_o = param5;
          param0[param3 + param1][param4 + param5] = param0[param3 + param1][param5 + param4].onEntityEnteringTile(param3, this, param5, param1, (byte) -110, param4, param0);
          var8 = new OffsetEntityTile(this, param0[param1 + param3][param4 + param5]);
          var7 = var8;
          param0[param3 + param1][param5 + param4] = var8.reorderOffsetEntityOverlay((byte) -8);
          stackIn_3_0 = var7;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_11_0 = var7_ref;
          stackIn_11_1 = new StringBuilder().append("ea.R(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        int var3 = this.getEntitySupportFlags(param1, 0);
        if (0 != (2 & var3)) {
          var3 = var3 | 12;
        }
        int var4 = this.field_l.getTileSupportFlags(param0, param1);
        if (!param0) {
          this.onLeavingTileSupport(-122, 54, -56, (PuzzleTile[][]) null);
        }
        if ((var4 & 2) != 0) {
          var4 = var4 | 12;
        }
        return var3 & var4;
    }

    void onLeavingTileSupport(int param0, int param1, int param2, PuzzleTile[][] param3) {
        try {
          if (param2 != -663) {
            this.field_s = -24;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ea.BB(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    boolean handleDestructiveTileHit(byte param0, PuzzleTile[][] param1, PuzzleTile param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 42) {
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("ea.FB(").append(param0).append(',');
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

    static {
        field_q = new LoginRequestType(0);
        field_n = -1;
    }
}
