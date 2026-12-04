/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ChatDisplayGroupCounts {
    static int[] field_a;

    public static void releaseStatics(byte param0) {
        if (param0 != 51) {
          field_a = (int[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void updateParticleList(int param0, Random param1, IntrusiveDeque param2, CubicBezierCurve param3, int param4, CurvePoint param5) {
        BattleParticle var9 = null;
        int var8 = BachelorFridge.field_y;
        try {
          var9 = (BattleParticle) (param2.beginForward((byte) 90));
          while (var9 != null) {
            var9.update(true);
            var9 = (BattleParticle) (param2.nextForward(0));
          }
          int var7 = -10 / ((param4 + 9) / 53);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "oma.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
