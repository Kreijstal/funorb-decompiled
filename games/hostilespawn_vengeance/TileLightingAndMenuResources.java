/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileLightingAndMenuResources {
    static AccountConnectionPhase field_c;
    static String field_b;
    static String field_d;
    static DefaultTextWidgetRenderer field_a;
    static String field_e;

    final static void requestInitialMissionScores(int param0) {
        ProxySocketFactory.field_h[0] = ScoreLookupAndRoutefindingState.queueScoreLookup(128, 5, 0, 1);
        ProxySocketFactory.field_h[1] = ScoreLookupAndRoutefindingState.queueScoreLookup(128, 5, 1, 1);
        LabeledWidgetContainer.field_L = RichTextWidget.queueByteArrayRead(6, param0);
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 >= -24) {
          return;
        }
        field_a = null;
        field_e = null;
        field_d = null;
        field_b = null;
    }

    final static int getTileLightLevel(byte param0, int param1) {
        int stackIn_21_0 = 0;
        int stackIn_37_0 = 0;
        Throwable decompiledCaughtException = null;
        int var2_int = 0;
        Exception var2 = null;
        try {
          var2_int = AccountSessionSnapshot.field_a.field_u[param1];
          if (AccountSessionSnapshot.field_a.field_r[param1] &&
            LockdownMissionScript.field_d &&
            AccountSessionSnapshot.field_a.field_c[param1] == 2) {
            var2_int = 0;
          }
          if (AccountSessionSnapshot.field_a.field_i[param1] < var2_int &&
            MissionTrackAndProjectileSupport.field_a > 0) {
            var2_int = AccountSessionSnapshot.field_a.field_i[param1];
          }
          if (25 < var2_int) {
            var2_int = 25;
          }
          if (AccountSessionSnapshot.field_a.field_f[param1] == 0) {
            var2_int = 0;
          } else {
            if (FieldValidationStatus.field_c == 0 &&
              MissionSelectionAndResourceAccess.field_c == 2 &&
              StatefulWidgetRenderer.field_t != 14 && (!(AccountSessionSnapshot.field_a.field_y[param1] < 480) ||
              AccountSessionSnapshot.field_a.field_o[param1] >> 8 == 4)) {
              var2_int = 0;
            }
          }
          if (param0 > -103) {
            stackIn_21_0 = 34;
            return stackIn_21_0;
          }
          if (AccountSessionSnapshot.field_a.field_o[param1] > 0 &&
            0 == DisplayMode.field_b[AccountSessionSnapshot.field_a.field_o[param1]].field_a) {
            var2_int = 25;
          }
          if ((RichTextWidget.field_I & 2) == 0) {
            if (0 > var2_int) {
              var2_int = 0;
            }
            return var2_int;
          }
          if (AccountSessionSnapshot.field_a.field_o[param1] != -1 &&
            (AccountSessionSnapshot.field_a.field_o[param1] & 255) != 0 &&
            0 < DisplayMode.field_b[AccountSessionSnapshot.field_a.field_o[param1]].field_a) {
            var2_int = 25;
          }
          if (0 > var2_int) {
            var2_int = 0;
          }
          stackIn_37_0 = var2_int;
          return stackIn_37_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (Exception) (Object) decompiledCaughtException;
          return 0;
        }
    }

    static {
        field_b = "So many eggs. I should be careful.";
        field_c = new AccountConnectionPhase();
        field_d = "Main Menu";
        field_e = "This rocket launcher should help clear the way.";
    }
}
