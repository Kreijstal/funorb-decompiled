/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WhiteNoiseOperator extends TextureOperator {
    static Sprite field_k;

    final static void leaveFridgeAndSave(int param0) {
        if (SliderTickRenderer.field_h) {
          return;
        }
        TeleportAnimation.requestFridgeSave(-116);
        FridgeViewProgressState.field_c = -3;
        if (!AccountRequestState.field_a) {
          StatusEffectInfo.refreshActiveClientScreen(true);
          OrbitingCreatureHighlight.field_h = false;
          FramedMessageDialog.switchClientScreenMode(true, -4, true);
          if (param0 >= 115) {
            Crc32Table.handleCurrentTutorialEvent(18, (byte) 117);
            return;
          }
          return;
        }
        ReportReasonDialog.initializeBattleInterface(-28716);
        if (param0 >= 115) {
          Crc32Table.handleCurrentTutorialEvent(18, (byte) 117);
          return;
        }
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int var4 = 0;
        int var5 = 0;
        int var6 = BachelorFridge.field_y;
        if (param1 != 0) {
          return (int[]) null;
        }
        int[] var7 = this.field_j.getMonochromeRow(param0, -1);
        int[] var3 = var7;
        if (this.field_j.field_m) {
          var4 = ShapeRasterState.field_f[param0];
          for (var5 = 0; AccountRequestField.field_d > var5; var5++) {
            var7[var5] = this.sampleWhiteNoise(false, MaskBlendOperator.field_k[var5], var4) % 4096;
          }
          return var3;
        }
        return var3;
    }

    public static void releaseStatics(boolean param0) {
        if (param0) {
          WhiteNoiseOperator.leaveFridgeAndSave(42);
          field_k = null;
          return;
        }
        field_k = null;
    }

    private final int sampleWhiteNoise(boolean param0, int param1, int param2) {
        int var4 = param1 + 57 * param2;
        if (!param0) {
          var4 = var4 ^ var4 << 1;
          return -((var4 * (789221 + var4 * (var4 * 15731)) + 1376312589 & 2147483647) / 262144) + 4096;
        }
        return -81;
    }

    public WhiteNoiseOperator() {
        super(0, true);
    }

    static {
    }
}
