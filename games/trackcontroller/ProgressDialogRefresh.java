/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressDialogRefresh {
    static BitmapFont field_a;

    final static void refreshProgressDialogAndResetHover(byte param0) {
        if (param0 != 25) {
          field_a = (BitmapFont) null;
          if (null == AlphaWidgetContainer.field_E) {
            if (null == GameScreenState.field_e) {
              DisplayModeAndClientState.resetTooltipState(true);
              return;
            }
            GameScreenState.field_e.freezeNormalProgressAnimation((byte) 50);
            DisplayModeAndClientState.resetTooltipState(true);
            return;
          }
          AlphaWidgetContainer.field_E.snapAndPruneDialogs(-113);
          if (null != GameScreenState.field_e) {
            GameScreenState.field_e.freezeNormalProgressAnimation((byte) 50);
            DisplayModeAndClientState.resetTooltipState(true);
            return;
          }
          DisplayModeAndClientState.resetTooltipState(true);
          return;
        }
        if (null != AlphaWidgetContainer.field_E) {
          AlphaWidgetContainer.field_E.snapAndPruneDialogs(-113);
          if (null == GameScreenState.field_e) {
            DisplayModeAndClientState.resetTooltipState(true);
            return;
          }
          GameScreenState.field_e.freezeNormalProgressAnimation((byte) 50);
          DisplayModeAndClientState.resetTooltipState(true);
          return;
        }
        if (null == GameScreenState.field_e) {
          DisplayModeAndClientState.resetTooltipState(true);
          return;
        }
        GameScreenState.field_e.freezeNormalProgressAnimation((byte) 50);
        DisplayModeAndClientState.resetTooltipState(true);
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 22 / ((param0 - 46) / 53);
        field_a = null;
    }

    static {
    }
}
