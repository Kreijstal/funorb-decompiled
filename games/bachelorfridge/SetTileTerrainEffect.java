/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SetTileTerrainEffect extends EventEffect {
    int field_k;
    private int field_j;
    int field_l;
    static String field_i;
    static String field_m;

    public static void releaseStatics(byte param0) {
        field_m = null;
        field_i = null;
        if (param0 != 3) {
          field_m = (String) null;
        }
    }

    final static int lookupCatalogLabelIndex(int param0, int param1) {
        String var2 = TextInputWidget.field_E[param1][5];
        var2 = var2.toLowerCase();
        var2 = var2.trim();
        IntegerValueNode var3 = (IntegerValueNode) (AdvanceTimedTileStage.field_m.get(true, (long)var2.hashCode()));
        if (param0 > 58) {
          return var3.field_h;
        }
        field_m = (String) null;
        return var3.field_h;
    }

    SetTileTerrainEffect(int param0, int param1, int param2) {
        this.field_j = param0;
        this.field_k = param1;
        this.field_l = param2;
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          int var3_int = 96 / ((34 - param1) / 58);
          super.write(param0, (byte) -58);
          param0.writeByte(this.field_j, 0);
          param0.writeByte(this.field_k, 0);
          param0.writeByte(this.field_l, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bm.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        try {
          if (param2 != 12) {
            PacketBuffer var5 = (PacketBuffer) null;
            this.write((PacketBuffer) null, (byte) 36);
          }
          param1.setTerrain((byte) 76, this.field_j, this.field_k, this.field_l);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bm.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void setTextureShapeClipBounds(int param0, int param1, int param2, int param3, int param4) {
        SpriteTileOperator.field_q = param1;
        GreenCreatureParticleBurst.field_n = param0;
        DualLinkNode.field_l = param4;
        if (param3 != -14702) {
          return;
        }
        SnowAnimation.field_x = param2;
    }

    static {
        field_i = "Speed</col>";
        field_m = "The invitation has been withdrawn.";
    }
}
