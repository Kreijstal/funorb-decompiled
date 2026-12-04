/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class PuzzleTile {
    static EmailValidationError field_d;
    private int field_a;
    private int field_b;
    static int[] field_c;
    static int[] field_g;
    static String[] field_h;
    static String field_f;
    static String field_e;

    void runTileInteractionStep(PuzzleTile[][] param0, int param1, int param2, int param3) {
        try {
          if (param3 >= -8) {
            NineSliceFrame var6 = (NineSliceFrame) null;
            PuzzleTile.configureNoticePanelFrames(-95, (NineSliceFrame) null, -94, (NineSliceFrame) null, -123, (byte) -100);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.IB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void copyTileAttribution(byte param0, PuzzleTile param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 <= 51) {
            field_c = (int[]) null;
          }
          if (param1 != null) {
            this.recordTileAttribution(param1.getAttributedPlayerMask(false), true, param1.getAttributionTick(-3445));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("f.KB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    void onPlayerStandingOnTile(PlayerTileEntity param0, int param1) {
        try {
          if (param1 < 126) {
            this.initializeBoardTile(true, false);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.LB(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    PuzzleTile removeTemporaryLaserLayers(int param0) {
        if (param0 != -1) {
          field_c = (int[]) null;
        }
        return this;
    }

    abstract int getTileSupportFlags(boolean param0, boolean param1);

    void drawTileInInset(int param0, boolean param1, int param2, int param3, int param4, int param5) {
        if (param0 >= -104) {
          field_e = (String) null;
        }
    }

    PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        if (param1 != -110) {
          field_c = (int[]) null;
        }
        return this;
    }

    PuzzleTile onEntityEnteringTile(int param0, PositionedTileEntity param1, int param2, int param3, byte param4, int param5, PuzzleTile[][] param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_2_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 > -87) {
            stackIn_2_0 = (PuzzleTile) null;
            return stackIn_2_0;
          }
          param1.copyTileAttribution((byte) 119, this);
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_7_0 = var8;
          stackIn_7_1 = new StringBuilder().append("f.Q(").append(param0).append(',');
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
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void setAccountResponseMessage(byte param0, String[] param1, String param2, int param3) {
        String[] var4 = null;
        int var5 = 0;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref = null;
        String[] var6 = null;
        var5 = CrazyCrystals.field_B;
        try {
          AccountNameCheckStatus.field_b = ValidationStatusWidget.field_P;
          if (param3 == 255) {
            stackIn_9_0 = !(MirrorTile.field_n >= 13);
            AccountNameCheckResultState.field_a = PlayerAndAccountResultSupport.createAccountSuccessResult(stackIn_9_0, (byte) 119);
            var6 = (String[]) null;
            AccountDialogActions.publishAccountNameSuggestions((String[]) null, 3928);
          } else {
            if (100 <= param3 &&
              param3 <= 105) {
              var4 = param1;
              AccountDialogActions.publishAccountNameSuggestions(var4, 3928);
              AccountNameCheckResultState.field_a = ResizableModalDialog.createAccountSuggestionsResult(param1, 169);
            } else {
              AccountNameCheckResultState.field_a = AccountErrorAndReportState.createAccountErrorResult(param2, 20, param3);
            }
          }
          if (param0 <= 119) {
            PuzzleTile.clearPuzzleTileGlobals(-123);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_15_0 = var4_ref;
          stackIn_15_1 = new StringBuilder().append("f.PB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearPuzzleTileGlobals(int param0) {
        field_e = null;
        field_h = null;
        if (param0 != 100) {
          NineSliceFrame var2 = (NineSliceFrame) null;
          PuzzleTile.configureNoticePanelFrames(38, (NineSliceFrame) null, 75, (NineSliceFrame) null, -18, (byte) 62);
        }
        field_f = null;
        field_d = null;
        field_g = null;
        field_c = null;
    }

    int getAttributionTick(int param0) {
        if (param0 != -3445) {
          return 46;
        }
        return this.field_a;
    }

    PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        RuntimeException var7 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param5 != -87) {
            this.prepareTileForNextTick(49, (PuzzleTile[][]) null, true, -64);
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("f.H(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param5).append(')').toString());
        }
    }

    void readTileData(int param0, int param1, int param2, DataInputStream param3, byte param4) throws IOException {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        try {
          if (param4 != -35) {
            field_d = (EmailValidationError) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_5_0 = var6;
          stackIn_5_1 = new StringBuilder().append("f.BC(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param4).append(')').toString());
        }
    }

    void refreshTileBoardState(int param0, int param1, PuzzleTile[][] param2, int param3) {
        try {
          if (param0 <= 24) {
            this.onEntityEnteringTile(87, (PositionedTileEntity) null, -85, 69, (byte) 5, 44, (PuzzleTile[][]) null);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.CC(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -21) {
            return false;
          }
          this.removeTemporaryLaserLayers(7);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("f.G(").append(param0).append(',');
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

    int unlockMatchingSafe(int param0, int param1, int param2, PlayerTileEntity param3, int param4) {
        RuntimeException var6 = null;
        NineSliceFrame var7 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -9352) {
            var7 = (NineSliceFrame) null;
            PuzzleTile.configureNoticePanelFrames(38, (NineSliceFrame) null, 80, (NineSliceFrame) null, -43, (byte) -37);
          }
          stackIn_3_0 = 0;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_6_0 = var6;
          stackIn_6_1 = new StringBuilder().append("f.AC(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param4).append(')').toString());
        }
    }

    void propagateSpiderWebMaturity(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        try {
          if (param2 != 40) {
            this.getAttributedPlayerMask(false);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.EA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    void receiveSpiderWebPropagation(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, int param5, int param6, int param7) {
        try {
          if (param0 <= 92) {
            this.field_a = -55;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    void initializeTilePlacement(int param0, int param1, int param2, PuzzleTile[][] param3) {
        try {
          if (param0 != 393989) {
            this.receiveSpiderWebSpread(44, (byte) 18, -111);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.UB(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    protected Object clone() {
        try {
          Object stackIn_1_0 = null;
          Throwable decompiledCaughtException = null;
          CloneNotSupportedException var1 = null;
          try {
            stackIn_1_0 = super.clone();
            return stackIn_1_0;
          } catch (java.lang.CloneNotSupportedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (CloneNotSupportedException) (Object) decompiledCaughtException;
            var1.printStackTrace();
            return null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    boolean allowsBombBlastThrough(byte param0) {
        if (param0 < 43) {
          field_f = (String) null;
          return false;
        }
        return false;
    }

    TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        String var4 = null;
        Object stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 23525) {
            return null;
          }
          var4 = (String) null;
          PuzzleTile.setAccountResponseMessage((byte) 49, (String[]) null, (String) null, 47);
          stackIn_3_0 = null;
          return (TileInspectionEntry) (stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("f.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void recordTileAttribution(int param0, boolean param1, int param2) {
        if (this.field_a < param2) {
          this.field_b = param0;
          this.field_a = param2;
        } else {
          if (param2 == this.field_b) {
            this.field_b = this.field_b | param0;
          }
        }
        if (!param1) {
          this.clone();
        }
    }

    int getTileTerrainTheme(byte param0) {
        if (param0 >= -34) {
          return -14;
        }
        return -1;
    }

    PuzzleTile advanceBoardTile(int param0, int param1, PuzzleTile[][] param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 106) {
            field_h = (String[]) null;
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("f.EC(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    int getAttributedPlayerMask(boolean param0) {
        if (param0) {
          field_c = (int[]) null;
        }
        return this.field_b;
    }

    abstract void drawTile(int param0, int param1, int param2, boolean param3, int param4, int param5);

    PuzzleTile prepareTileForNextTick(int param0, PuzzleTile[][] param1, boolean param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2) {
            this.receiveSpiderWebPropagation(55, -78, -114, (PuzzleTile[][]) null, 74, 39, 101, 81);
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("f.HB(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    int getBoardCompletionMask(int param0) {
        if (param0 >= -77) {
          this.setTileVariant(-77, 99);
        }
        return -1;
    }

    void drawUnderlyingTile(boolean param0, int param1, boolean param2, int param3, int param4, int param5) {
        this.drawTile(param3, 102, param5, param0, param1, param4);
        if (param2) {
          field_h = (String[]) null;
        }
    }

    void setTileVariant(int param0, int param1) {
        if (param1 < 61) {
          this.onEntityEnteringTile(22, (PositionedTileEntity) null, 62, 110, (byte) -119, -24, (PuzzleTile[][]) null);
        }
    }

    boolean canEntityMoveIntoTile(int param0, PuzzleTile[][] param1, boolean param2, int param3, int param4, int param5, PositionedTileEntity param6, int param7) {
        RuntimeException var9 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 16736352) {
            return false;
          }
          this.applyLaserBeam((LaserTraceCursor) null, (byte) -122, true, (PuzzleTile[][]) null);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_6_0 = var9;
          stackIn_6_1 = new StringBuilder().append("f.M(").append(param0).append(',');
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

    PuzzleTile() {
        this.field_b = 0;
        this.field_a = 0;
    }

    abstract void playTileFootstepSound(int param0, int param1, int param2);

    boolean canReceiveLaserBeam(boolean param0, PuzzleTile[][] param1, LaserTraceCursor param2) {
        RuntimeException var4 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            return false;
          }
          field_c = (int[]) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("f.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    PuzzleTile applyLaserBeam(LaserTraceCursor param0, byte param1, boolean param2, PuzzleTile[][] param3) {
        RuntimeException var5 = null;
        PuzzleTile stackIn_2_0 = null;
        LaserBeamTile stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < -74) {
            stackIn_4_0 = new LaserBeamTile(param0.getStraightBeamSprite((byte) 84), this, param0);
            return (PuzzleTile) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (PuzzleTile) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("f.S(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void configureNoticePanelFrames(int param0, NineSliceFrame param1, int param2, NineSliceFrame param3, int param4, byte param5) {
        try {
          int var6_int = -80 % ((param5 - 59) / 44);
          SoundCache.field_c = param4;
          SpiderAttackPlayerAnimation.field_k = param3;
          ScoreModifierCountStep.field_h = param1;
          MouseInputHandler.field_a = param2;
          LoadingScreenState.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "f.WB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    boolean canReceiveTeleport(int param0) {
        if (param0 != -4128) {
          return false;
        }
        return false;
    }

    void initializeBoardTile(boolean param0, boolean param1) {
        if (!param0) {
          this.field_b = -80;
        }
    }

    PuzzleTile onFallingObjectImpact(int param0, int param1, PuzzleTile[][] param2, PuzzleTile param3, byte param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = -107 % ((param4 - 73) / 42);
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("f.L(").append(param0).append(',').append(param1).append(',');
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

    static {
        int var0 = 0;
        field_d = new EmailValidationError();
        field_c = new int[16];
        for (var0 = 0; var0 < 16; var0++) {
          field_c[var0] = 393989 * var0;
        }
        field_f = "Teleport";
        field_e = "Press M for a<br>map of the level.";
        field_g = new int[]{12632256, 16760896, 8454143, 16736352};
        field_h = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
    }
}
