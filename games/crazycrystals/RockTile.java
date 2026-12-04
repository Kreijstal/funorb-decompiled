/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RockTile extends FallingTileEntity implements Cloneable {
    static PcmSample field_x;
    static RgbSprite[] field_y;

    final void drawPositionedEntity(boolean param0, int param1, int param2, int param3, int param4, int param5) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = CrazyCrystals.field_B;
        if (param5 != 4261) {
          RockTile.clearStaticReferences(true);
        }
        if (this.field_u) {
          var7 = param2 + param1 << 4;
          var8 = (param4 << 4) + (param3 << 3);
          var9 = param2 * 4096 / 24;
          var10 = (int)(1024.0 * Math.random() - 512.0);
          MouseWheelInput.field_i.drawRotatedAbout(384, 576, var7, var8, var10, var9);
          return;
        }
        if (24 != param2) {
          MouseWheelInput.field_i.drawScaled(param1, -param3 + param4, 2 * param2, 3 * param3);
          return;
        }
        if (param3 == 24) {
          MouseWheelInput.field_i.draw(param1, -param3 + param4);
          return;
        }
        MouseWheelInput.field_i.drawScaled(param1, -param3 + param4, 2 * param2, 3 * param3);
    }

    RockTile(PuzzleTile param0) {
        super(param0);
    }

    public static void clearStaticReferences(boolean param0) {
        field_y = null;
        field_x = null;
        if (!param0) {
          field_x = (PcmSample) null;
        }
    }

    final OffsetEntityTile beginEntityMove(PuzzleTile[][] param0, int param1, boolean param2, int param3, int param4, int param5) {
        RuntimeException var7 = null;
        OffsetEntityTile stackIn_4_0 = null;
        OffsetEntityTile stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (0 < param3) {
            SaveResultsAndMembershipSupport.field_c.accumulateSpatialSound(64, param4 * 12, 12 * param1, 0, (byte) -111);
          }
          if (!param2) {
            stackIn_6_0 = super.beginEntityMove(param0, param1, false, param3, param4, param5);
            return stackIn_6_0;
          }
          stackIn_4_0 = (OffsetEntityTile) null;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_9_0 = var7;
          stackIn_9_1 = new StringBuilder().append("bb.R(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final TileInspectionEntry showTileTooltip(int param0, TileInspectionEntry param1) {
        RuntimeException var3 = null;
        TileInspectionEntry stackIn_2_0 = null;
        TileInspectionEntry stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 23525) {
            stackIn_4_0 = PacketBuffer.getOrCreateTileHelpPanel(NodeHashTableIterator.field_e, param1, new RockTile(new FloorTile(-1)), (byte) -83, FirstCrystalTallyStep.field_g);
            return stackIn_4_0;
          }
          stackIn_2_0 = (TileInspectionEntry) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("bb.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final boolean continueAfterLandingImpact(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        RuntimeException var5 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 >= 0) {
            RockTile.clearStaticReferences(false);
          }
          BallClearingBonus.field_j = BallClearingBonus.field_j - 5;
          LoginMethodToken.field_g = LoginMethodToken.field_g - 5;
          SaveResultsAndMembershipSupport.field_a = SaveResultsAndMembershipSupport.field_a + 10;
          SessionMenuAndScoreState.field_j = SessionMenuAndScoreState.field_j + 5;
          WeightedLruCache.field_a = WeightedLruCache.field_a + 5;
          LevelProgressUpdate.field_h = LevelProgressUpdate.field_h + 10;
          AwtRasterBuffer.field_a.accumulateSpatialSound(64, 12 * param3, param1 * 12, 0, (byte) -111);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("bb.KA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final PuzzleTile updateTileOverlay(PuzzleTile[][] param0, int param1, byte param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        PuzzleTile stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_s > 0) {
            SaveResultsAndMembershipSupport.field_c.accumulateSpatialSound(64, this.field_o * this.field_m + param3 * 12, this.field_m * this.field_s + param1 * 12, 0, (byte) -111);
          }
          var5_int = -102 % ((-43 - param2) / 51);
          stackIn_4_0 = super.updateTileOverlay(param0, param1, (byte) -105, param3);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_7_0 = var5;
          stackIn_7_1 = new StringBuilder().append("bb.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
    }
}
