/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogTile extends TileOverlay implements Cloneable {
    static long field_m;

    final void receiveSpiderWebPropagation(int param0, int param1, int param2, PuzzleTile[][] param3, int param4, int param5, int param6, int param7) {
        try {
          if (param0 < 92) {
            this.getTileSupportFlags(true, false);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "vb.HA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          return -17;
        }
        return 2;
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 23525) {
            this.drawTileForeground(-84, -83, 69, false, 69, 108);
          }
          stackIn_3_0 = PacketBuffer.getOrCreateTileHelpPanel(MarkedValueWidget.field_F, param1, new LogTile(new FloorTile(-1)), (byte) -83, TextMenuLabel.field_m);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("vb.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final PuzzleTile onEntityEnteringTile(int param0, PositionedTileEntity param1, int param2, int param3, byte param4, int param5, PuzzleTile[][] param6) {
        RuntimeException var8 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 >= -87) {
            field_m = 115L;
          }
          LoginMethodToken.field_g = LoginMethodToken.field_g - ArchiveNetworkClient.field_l;
          ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
          BallClearingBonus.field_h.accumulateSpatialSound(256, 12 * (param5 + param2), (param0 + param3) * 12, 0, (byte) -111);
          this.field_l.copyTileAttribution((byte) 92, param1);
          stackIn_3_0 = this.field_l.onEntityEnteringTile(param0, param1, param2, param3, (byte) -109, param5, param6);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("vb.Q(").append(param0).append(',');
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
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    LogTile(PuzzleTile param0) {
        super(param0);
    }

    final PuzzleTile applyBombBlast(PuzzleTile param0, int param1, int param2, PuzzleTile[][] param3, RgbSprite[] param4, byte param5) {
        RuntimeException var7 = null;
        ExplosionTileOverlay stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 24;
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 24;
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 12;
          WeightedLruCache.field_a = WeightedLruCache.field_a + 12;
          if (param5 != -87) {
            field_m = -6L;
          }
          ReflectionCheckAndCameraState.field_e.accumulateSpatialSound(64, 12 * param2, 12 * param1, 0, (byte) -111);
          stackIn_3_0 = new ExplosionTileOverlay(param0, SharedExplosionResources.field_n, this.field_l, true);
          return (PuzzleTile) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("vb.H(");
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

    final void drawTileForeground(int param0, int param1, int param2, boolean param3, int param4, int param5) {
        int var7 = -78 % ((74 - param0) / 41);
        if (param1 != 24) {
          HoleTile.field_k.drawScaled(param4, param5 - param2, 2 * param1, 3 * param2);
          return;
        }
        if (24 == param2) {
          HoleTile.field_k.draw(param4, -param2 + param5);
          return;
        }
        HoleTile.field_k.drawScaled(param4, param5 - param2, 2 * param1, 3 * param2);
    }

    final PuzzleTile receiveSpiderWebSpread(int param0, byte param1, int param2) {
        if (param1 != -110) {
          return (PuzzleTile) null;
        }
        return (PuzzleTile) (this);
    }

    static {
    }
}
