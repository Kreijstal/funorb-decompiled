/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RestoreOriginalTileChange extends BoardChange {
    int field_o;
    static UiComponent field_p;
    int field_n;
    static UiComponent field_m;

    final void writePayload(PacketBuffer param0, byte param1) {
        try {
          param0.writeByte(this.field_n, 0);
          int var3_int = -77 % ((param1 - 37) / 38);
          param0.writeByte(this.field_o, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tga.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void applyForAnimation(BoardChangeAnimation param0, int param1) {
        BattleScreen var3 = param0.field_o;
        param0.addChild(27799, new TileEffectAnimation(new ColoredTilePulseEffect(var3, this.field_n, this.field_o, 16777215)));
        if (param1 >= -2) {
          return;
        }
        try {
          this.applyToBattle(false, var3.field_h);
          var3.field_s.rebuildTerrainCornerMasks(73);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tga.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    void applyToBattle(boolean param0, BattleState param1) {
        int var3_int = 0;
        try {
          if (param0) {
            RestoreOriginalTileChange.releaseStatics(-106);
          }
          var3_int = param1.field_L.field_o[this.field_n][this.field_o].terrain;
          if (param1.field_L.field_o[this.field_n][this.field_o].field_a != -1 &&
            param1.field_L.field_o[this.field_n][this.field_o].field_a < 9) {
            var3_int = param1.field_L.field_o[this.field_n][this.field_o].field_a + 6;
          }
          param1.setTerrain((byte) 76, var3_int, this.field_n, this.field_o);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tga.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 >= -63) {
          RestoreOriginalTileChange.releaseStatics(110);
          field_m = null;
          field_p = null;
          return;
        }
        field_m = null;
        field_p = null;
    }

    RestoreOriginalTileChange(int param0, int param1) {
        this.field_n = param0;
        this.field_o = param1;
        this.field_j = 2;
    }

    RestoreOriginalTileChange(PacketBuffer param0) {
        try {
          this.field_j = 2;
          this.field_n = param0.readUnsignedByte(16711935);
          this.field_o = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tga.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
