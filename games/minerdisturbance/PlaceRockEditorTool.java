/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlaceRockEditorTool implements MineEditorAction {
    static int field_d;
    static int field_e;
    static long field_c;
    static int field_f;
    static boolean field_b;
    static String field_a;

    public static void resetStaticState(int param0) {
        if (param0 != 3) {
          field_f = 89;
          field_a = null;
          return;
        }
        field_a = null;
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          PlaceRockEditorTool.resetStaticState(50);
          PlaceGoldOreEditorTool.field_a = 2;
          SecondaryNodeDequeIterator.field_a = 1;
          return;
        }
        PlaceGoldOreEditorTool.field_a = 2;
        SecondaryNodeDequeIterator.field_a = 1;
    }

    public final String getEditorActionLabel(byte param0) {
        int var2 = 111 / ((param0 + 33) / 62);
        return "Make Rock Rock";
    }

    final static void setMineRunEndState(byte param0, int param1) {
        int var2;
        int var3;
        var3 = MinerDisturbance.field_ab;
        if (param0 != -38) {
          return;
        }
        if (ProgressRecordSubmission.isOutsideMineRun(-31391)) {
          return;
        }
        if (!ValidatedTextField.field_V) {
          MineSplashSound.field_a = true;
          return;
        }
        ViewportSizingController.field_h = param1;
        var2 = param1;
        if (4 == var2) {
          MarkerSlider.playMineSound(3, param0 ^ 70);
        } else {
          if (var2 == 2) {
            MarkerSlider.playMineSound(7, -96);
          } else {
            if (var2 == 1) {
              MarkerSlider.playMineSound(6, param0 - 63);
            } else {
              if (var2 == 11) {
                MarkerSlider.playMineSound(6, param0 - 63);
              } else {
                if (var2 == 7) {
                  ValidatedTextField.field_V = false;
                  MarkerSlider.playMineSound(4, -90);
                } else {
                  if (var2 == 10) {
                    ValidatedTextField.field_V = false;
                    MarkerSlider.playMineSound(4, -90);
                  } else {
                    if (3 == var2) {
                      MarkerSlider.playMineSound(4, -90);
                    } else {
                      if (12 == var2) {
                        MarkerSlider.playMineSound(4, -90);
                      }
                    }
                  }
                }
              }
            }
          }
        }
        AchievementPopupEntry.field_r = 0;
        return;
    }

    static {
        field_c = 20000000L;
        field_b = false;
        field_a = "Super Volcano";
    }
}
