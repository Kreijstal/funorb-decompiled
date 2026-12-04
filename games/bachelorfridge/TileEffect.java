/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TileEffect {
    TileEffect field_b;
    BattleScreen field_e;
    int field_d;
    static String field_a;
    int field_c;

    abstract void drawTileEffectOverlay(int param0, boolean param1, int param2);

    public static void releaseStatics(byte param0) {
        if (param0 != -110) {
          return;
        }
        field_a = null;
    }

    final static void startFridgeTutorialSession(byte param0) {
        if (!AttackUpAllAnimation.isAccountBackActionPending(-29919)) {
          StandardContentDialog.field_fb.writeCipheredByte(78, (byte) 109);
          MatchingFieldValidator.field_j = true;
          if (param0 == -88) {
            Crc32Table.handleCurrentTutorialEvent(0, (byte) 101);
            return;
          }
          return;
        }
        ColorFillOperator.initializeFridgeTutorialStages(CreatureBounceAnimation.field_m.field_g, 20208);
        FlirtAnimation.leaveBattleForLobby((byte) -93);
        if (param0 == -88) {
          Crc32Table.handleCurrentTutorialEvent(0, (byte) 101);
          return;
        }
    }

    abstract boolean advanceTileEffect(int param0);

    void attachTileEffect(int param0) {
        int var3 = BachelorFridge.field_y;
        if (param0 != 0) {
          TileEffect.startFridgeTutorialSession((byte) 107);
        }
        TileEffect var2 = this.field_e.field_D[this.field_d][this.field_c];
        if (var2 == null) {
          this.field_e.field_D[this.field_d][this.field_c] = this;
          return;
        }
        while (null != var2.field_b) {
          var2 = var2.field_b;
        }
        var2.field_b = this;
    }

    void drawTileEffectUnderlay(int param0, int param1, int param2) {
        if (param1 != 0) {
          return;
        }
        this.field_e.field_s.drawOwnedTerrainMarker(-1, param2, this.field_d, param0, this.field_c);
    }

    TileEffect(BattleScreen param0, int param1, int param2) {
        try {
          this.field_e = param0;
          this.field_d = param1;
          this.field_c = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "kj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_a = "Waiting for graphics";
    }
}
