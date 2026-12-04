/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class TileOverlay extends PuzzleTile {
    boolean field_j;
    PuzzleTile field_l;
    boolean field_k;
    static IndexedSprite[] field_i;

    void receiveSpiderWebPropagation(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, int param5, int param6, int param7) {
        try {
          this.field_l.receiveSpiderWebPropagation(99, param1, param2, param3, param4, param5, param6, param7);
          if (param0 < 92) {
            field_i = (IndexedSprite[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final void initializeBoardTile(boolean param0, boolean param1) {
        this.initializeOverlayForBoard(param0, param1);
        this.field_l.initializeBoardTile(true, param1);
    }

    final void drawUnderlyingTile(boolean param0, int param1, boolean param2, int param3, int param4, int param5) {
        this.field_l.drawUnderlyingTile(param0, param1, param2, param3, param4, param5);
    }

    void initializeOverlayForBoard(boolean param0, boolean param1) {
        if (!param0) {
          field_i = (IndexedSprite[]) null;
        }
    }

    final static boolean isSupportedCp1252KeyCharacter(boolean param0, char param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = CrazyCrystals.field_B;
        try {
          if (0 < param1 &&
            param1 < 128) {
            return true;
          }
          if (param1 >= 160 &&
            param1 <= 255) {
            return true;
          }
          if (!param0) {
            return true;
          }
          if (param1 != 0) {
            var6 = StartupRasterAndLoginSupport.field_d;
            var2 = var6;
            var3 = 0;
            while (var6.length > var3) {
              var4 = var6[var3];
              if (var4 != param1) {
                var3++;
                continue;
              }
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2_ref), "pn.HD(" + param0 + ',' + param1 + ')');
        }
    }

    final static int multiplyFixed16(int param0, int param1, int param2) {
        int var3 = param0 >> 16;
        int var4 = 65535 & param0;
        int var5 = param2 >> 16;
        int var6 = param2 & 65535;
        if (param1 == 160) {
          return var5 * var4 + param2 * var3 + (var6 * var4 >> 16);
        }
        TileOverlay.isSupportedCp1252KeyCharacter(false, 't');
        return var5 * var4 + param2 * var3 + (var6 * var4 >> 16);
    }

    TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            this.field_k = true;
          }
          stackIn_3_0 = this.field_l.showTileTooltip(23525, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("pn.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    int getOverlayCompletionMask(byte param0) {
        if (param0 > -40) {
          this.updateTileOverlay((PuzzleTile[][]) null, -105, (byte) 127, 83);
          return -1;
        }
        return -1;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 < 105) {
          return;
        }
        field_i = null;
    }

    final void readTileData(int param0, int param1, int param2, DataInputStream param3, byte param4) throws IOException {
        if (param4 != -35) {
          return;
        }
        try {
          this.field_l = AnimatedResultScene.decodePuzzleTile(param0, param1, param4 + 36, param2, param3);
          this.readOverlayTileData(param1, param3, param2, (byte) -78, param0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.BC(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    void updateOverlayInteractions(PuzzleTile[][] param0, int param1, int param2, boolean param3) {
        try {
          if (param3) {
            field_i = (IndexedSprite[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.UA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    void readOverlayTileData(int param0, DataInputStream param1, int param2, byte param3, int param4) throws IOException {
        RuntimeException var6 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 < -69) {
            return;
          }
          this.field_j = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_5_0 = var6;
          stackIn_5_1 = new StringBuilder().append("pn.JC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = 65 % ((-43 - param2) / 51);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("pn.B(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    void onPlayerStandingOnTile(PlayerTileEntity param0, int param1) {
        try {
          if (param1 <= 126) {
            field_i = (IndexedSprite[]) null;
          }
          this.field_l.onPlayerStandingOnTile(param0, 127);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.LB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void runTileInteractionStep(PuzzleTile[][] param0, int param1, int param2, int param3) {
        this.field_l.runTileInteractionStep(param0, param1, param2, -93);
        if (this.field_j) {
          return;
        }
        try {
          if (param3 > -8) {
            field_i = (IndexedSprite[]) null;
          }
          this.updateOverlayInteractions(param0, param1, param2, false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.IB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    protected Object clone() {
        TileOverlay var1 = (TileOverlay) (super.clone());
        var1.field_l = (PuzzleTile) (this.field_l.clone());
        return var1;
    }

    final void drawTileInInset(int param0, boolean param1, int param2, int param3, int param4, int param5) {
        this.field_l.drawTileInInset(-116, param1, param2, param3, param4, param5);
        this.drawTileForeground(-94, param2, param5, param1, param3, param4);
        if (param0 > -104) {
          this.playTileFootstepSound(-25, -57, 24);
        }
    }

    final void playTileFootstepSound(int param0, int param1, int param2) {
        this.field_l.playTileFootstepSound(param0, param1, param2);
    }

    void initializeOverlayPosition(int param0, PuzzleTile[][] param1, int param2, int param3) {
        try {
          if (param0 != -35) {
            this.field_j = false;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.KC(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void initializeTilePlacement(int param0, int param1, int param2, PuzzleTile[][] param3) {
        this.field_l.initializeTilePlacement(param0 ^ 0, param1, param2, param3);
        if (param0 != 393989) {
          return;
        }
        try {
          this.initializeOverlayPosition(-35, param3, param2, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.UB(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final int getBoardCompletionMask(int param0) {
        if (param0 <= -77) {
          return this.field_l.getBoardCompletionMask(-79) & this.getOverlayCompletionMask((byte) -50);
        }
        this.prepareTileForNextTick(-116, (PuzzleTile[][]) null, true, 66);
        return this.field_l.getBoardCompletionMask(-79) & this.getOverlayCompletionMask((byte) -50);
    }

    final void refreshTileBoardState(int param0, int param1, PuzzleTile[][] param2, int param3) {
        try {
          this.field_l.refreshTileBoardState(127, param1, param2, param3);
          if (param0 < 24) {
            this.receiveSpiderWebPropagation(-115, -9, -27, (PuzzleTile[][]) null, -113, -120, -81, -14);
          }
          this.advanceOverlayAnimation(param1, 0, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.CC(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    PuzzleTile prepareTileForNextTick(int param0, PuzzleTile[][] param1, boolean param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_j = false;
          this.field_k = false;
          this.field_l = this.field_l.prepareTileForNextTick(param0, param1, param2, param3);
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_4_0 = var5;
          stackIn_4_1 = new StringBuilder().append("pn.HB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    abstract void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5);

    final int unlockMatchingSafe(int param0, int param1, int param2, PlayerTileEntity param3, int param4) {
        RuntimeException var6 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -9352) {
            this.receiveSpiderWebSpread(103, (byte) 60, 20);
          }
          stackIn_3_0 = this.field_l.unlockMatchingSafe(-9352, param1, param2, param3, param4);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("pn.AC(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(')').toString());
        }
    }

    final PuzzleTile advanceBoardTile(int param0, int param1, PuzzleTile[][] param2, int param3) {
        RuntimeException var5 = null;
        PuzzleTile stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_l = this.field_l.advanceBoardTile(110, param1, param2, param3);
          if (param0 <= 106) {
            this.prepareTileForNextTick(-114, (PuzzleTile[][]) null, false, 61);
          }
          if (!this.field_j &&
            !this.field_k) {
            stackIn_8_0 = this.updateTileOverlay(param2, param1, (byte) -98, param3);
            return stackIn_8_0;
          }
          return (PuzzleTile) (this);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("pn.EC(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawTile(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7 = 56 / ((-70 - param1) / 33);
        this.field_l.drawTile(param0, -18, param2, param3, param4, param5);
        this.drawTileForeground(-9, param2, param0, param3, param5, param4);
    }

    PuzzleTile removeTemporaryLaserLayers(int param0) {
        this.field_l = this.field_l.removeTemporaryLaserLayers(param0);
        return (PuzzleTile) (this);
    }

    void propagateSpiderWebMaturity(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        try {
          this.field_l.propagateSpiderWebMaturity(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.EA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        this.field_l = this.field_l.receiveSpiderWebSpread(param0, param1, param2);
        return (PuzzleTile) (this);
    }

    void advanceOverlayAnimation(int param0, int param1, PuzzleTile[][] param2, int param3) {
        try {
          if (param1 != 0) {
            this.receiveSpiderWebSpread(3, (byte) -106, -30);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.W(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    TileOverlay(PuzzleTile param0) {
        try {
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "pn.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
