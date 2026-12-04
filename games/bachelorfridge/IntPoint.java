/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntPoint {
    int field_c;
    int field_a;
    static String field_b;

    final static IndexedSprite loadIndexedSprite(int param0, int param1, int param2, ResourceArchive param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MidiNoteMask.decodeArchivedSpriteSheet(param1, param0, -30744, param3)) {
            return null;
          }
          if (param2 != 0) {
            IntPoint.findTrackedStatusBitIndex((byte) -31, -21);
          }
          stackIn_6_0 = InvincibleSpecial.buildFirstIndexedSprite(param2 - 32124);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("aj.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void setCoordinates(int param0, int param1, int param2) {
        this.field_a = param2;
        this.field_c = param1;
        if (param0 != -1) {
          field_b = (String) null;
        }
    }

    public static void releaseStatics(int param0) {
        if (param0 < 41) {
          field_b = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    final static int findTrackedStatusBitIndex(byte param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        ResourceArchive var4 = null;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = BachelorFridge.field_y;
        try {
          if (param0 != -20) {
            var4 = (ResourceArchive) null;
            IntPoint.loadIndexedSprite(-51, -127, 29, (ResourceArchive) null);
          }
          var2_int = 0;
          while (true) {
            if (var2_int >= 29) {
              stackIn_10_0 = -1;
              return stackIn_10_0;
            }
            if (ViewportSizingController.field_q[var2_int] != param1) {
              var2_int++;
              continue;
            }
            break;
          }
          stackIn_7_0 = var2_int;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var2), "aj.A(" + param0 + ',' + param1 + ')');
        }
    }

    IntPoint(int param0, int param1) {
        this.setCoordinates(-1, param0, param1);
    }

    IntPoint(IntPoint param0) {
        try {
          this.setCoordinates(-1, param0.field_c, param0.field_a);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "aj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isAccountNameCheckPending(byte param0) {
        int var1 = 74 / ((11 - param0) / 63);
        return !DirectionalCreatureParticleSweep.field_m.hasValidationResponse(false) ? true : false;
    }

    static {
        field_b = "Played";
    }
}
