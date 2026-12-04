/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RageTileReactionAnimation extends TileEffect {
    static int field_f;
    private int field_h;
    static int field_g;

    RageTileReactionAnimation(BattleScreen param0, int param1, int param2) {
        super(param0, param1, param2);
    }

    final void drawTileEffectUnderlay(int param0, int param1, int param2) {
        int var5 = BachelorFridge.field_y;
        if (15 > this.field_h) {
          LoginLabelAndSoundState.field_a.draw(param2, -32 + param0);
          if (param1 != 0) {
            this.drawTileEffectUnderlay(120, 124, -85);
            return;
          }
          return;
        }
        if (this.field_h < 30) {
          FridgeFoodItem.field_i.draw(param2, param0 - 32);
          if (param1 != 0) {
            this.drawTileEffectUnderlay(120, 124, -85);
            return;
          }
          return;
        }
        FreezerAssetLoader.field_l.draw(param2, param0 - 32);
        if (param1 == 0) {
          return;
        }
        this.drawTileEffectUnderlay(120, 124, -85);
    }

    final boolean advanceTileEffect(int param0) {
        if (param0 <= 21) {
          return true;
        }
        int fieldTemp$0 = this.field_h + 1;
        this.field_h = this.field_h + 1;
        if (fieldTemp$0 >= 75) {
          return true;
        }
        return false;
    }

    final void drawTileEffectOverlay(int param0, boolean param1, int param2) {
        if (!param1) {
          field_f = -101;
        }
    }

    static {
        field_f = 200;
        field_g = 49;
    }
}
