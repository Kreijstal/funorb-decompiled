/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EarthTile extends CloneableTileOverlay implements Cloneable {
    private int field_r;
    static int field_q;
    static RgbSprite field_p;

    final void initializeOverlayForBoard(boolean param0, boolean param1) {
        if (!param0) {
          return;
        }
        int var3 = -1 + NanoFrameTimer.field_o.length;
        int var4 = (int)(3.0 * ((double)var3 * Math.random()));
        if (var4 < 0) {
          return;
        }
        if (var4 < var3) {
          this.field_r = 1 + var4;
          return;
        }
    }

    protected final Object clone() {
        EarthTile var1 = (EarthTile) (super.clone());
        var1.field_r = this.field_r;
        return var1;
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
            this.onEntityEnteringTile(-78, (PositionedTileEntity) null, 7, -88, (byte) 87, 74, (PuzzleTile[][]) null);
          }
          stackIn_3_0 = PacketBuffer.getOrCreateTileHelpPanel(MarkedValueWidget.field_H, param1, new EarthTile(new FloorTile(-1)), (byte) -83, IndexedSpriteState.field_b);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("kn.V(").append(param0).append(',');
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
        PlayerTileEntity var9 = null;
        PuzzleTile stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          BallClearingBonus.field_j = BallClearingBonus.field_j - 3;
          if (param4 > -87) {
            this.onEntityEnteringTile(-12, (PositionedTileEntity) null, -116, -77, (byte) 28, -29, (PuzzleTile[][]) null);
          }
          LoginMethodToken.field_g = LoginMethodToken.field_g - 3;
          ScrollArrowButton.field_j = ScrollArrowButton.field_j - 1;
          LoginMethodToken.field_g = LoginMethodToken.field_g - ArchiveNetworkClient.field_l;
          IntrusiveDequeIterator.field_f.accumulateSpatialSound(32, (param5 + param2) * 12, (param3 + param0) * 12, 60, (byte) -111);
          var9 = (PlayerTileEntity) (param1);
          this.field_l.recordTileAttribution(1 << var9.field_u, true, IntrusiveDequeIterator.field_e);
          stackIn_3_0 = this.field_l.onEntityEnteringTile(param0, param1, param2, param3, (byte) -98, param5, param6);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("kn.Q(").append(param0).append(',');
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

    final boolean canPlayerMoveIntoTile(byte param0, PuzzleTile[][] param1, int param2, int param3, int param4, PlayerTileEntity param5, int param6) {
        RuntimeException var8 = null;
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
          field_q = -71;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_6_0 = var8;
          stackIn_6_1 = new StringBuilder().append("kn.G(").append(param0).append(',');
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
        int var7 = 122 % ((param0 - 74) / 41);
        if (param1 != 24) {
          NanoFrameTimer.field_o[MouseWheelInput.field_j ? this.field_r : 0].drawScaled(param4, param5 - param2, param1 * 2, param2 * 3);
          return;
        }
        if (param2 == 24) {
          NanoFrameTimer.field_o[!MouseWheelInput.field_j ? 0 : this.field_r].draw(param4, param5 - param2);
          return;
        }
        NanoFrameTimer.field_o[MouseWheelInput.field_j ? this.field_r : 0].drawScaled(param4, param5 - param2, param1 * 2, param2 * 3);
    }

    final int getTileSupportFlags(boolean param0, boolean param1) {
        if (!param0) {
          field_q = 34;
          return 0;
        }
        return 0;
    }

    EarthTile(PuzzleTile param0) {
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
          if (param5 != -87) {
            this.field_r = 127;
          }
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 64;
          WeightedLruCache.field_a = WeightedLruCache.field_a + 64;
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 128;
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 128;
          ReflectionCheckAndCameraState.field_e.accumulateSpatialSound(64, param2 * 12, 12 * param1, 0, (byte) -111);
          this.field_l.copyTileAttribution((byte) 108, param0);
          stackIn_3_0 = new ExplosionTileOverlay(param0, SharedExplosionResources.field_n, this.field_l, true);
          return (PuzzleTile) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_6_0 = var7;
          stackIn_6_1 = new StringBuilder().append("kn.H(");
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

    public static void clearStaticReferences(int param0) {
        int var1 = -57 % ((-51 - param0) / 48);
        field_p = null;
    }

    static {
    }
}
