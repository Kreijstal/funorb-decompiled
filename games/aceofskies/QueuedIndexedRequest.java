/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class QueuedIndexedRequest extends IntrusiveNode {
    int[] field_f;
    int field_e;

    final static Vector2 randomOffsetVector(double param0, byte param1) {
        double var3 = (double)GameKeyHandler.nextBoundedRandomInt(-1, OpenGlFoamWaterReflectionEffect.gameRandom, (int)(param0 * 20000.0)) - 10000.0 * param0;
        if (param1 == 28) {
          double var5 = -(param0 * 10000.0) + (double)GameKeyHandler.nextBoundedRandomInt(-1, OpenGlFoamWaterReflectionEffect.gameRandom, (int)(param0 * 20000.0));
          return new Vector2(var3 / 10000.0, var5 / 10000.0);
        }
        return (Vector2) null;
    }

    final static int floorDivide(int param0, int param1, byte param2) {
        int var3 = param1 >>> 31;
        int var4 = -72 / ((-58 - param2) / 62);
        return -var3 + (var3 + param1) / param0;
    }

    final static boolean isEmailAvailabilityCheckPending(byte param0) {
        if (param0 <= 73) {
          return false;
        }
        return !ModalDialog.field_x.isEmailAvailabilityCheckComplete(false) ? true : false;
    }

    private QueuedIndexedRequest() throws Throwable {
        throw new Error();
    }

    static {
    }
}
