/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupUiAndReportTextState {
    static Sprite field_b;
    static String field_a;
    static IntrusiveDeque field_e;
    static IndexedSprite field_c;
    static String field_d;

    final static GameClock createNanoGameClock(int param0) {
        if (param0 != -4127) {
          StartupUiAndReportTextState.createNanoGameClock(23);
          return (GameClock) ((Object) new NanoGameClock());
        }
        return (GameClock) ((Object) new NanoGameClock());
    }

    public static void releaseStatics(int param0) {
        field_a = null;
        field_e = null;
        field_c = null;
        field_d = null;
        field_b = null;
        if (param0 != 12745) {
          field_e = (IntrusiveDeque) null;
        }
    }

    final static boolean areStartupUiAssetsReady(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1.ensureIndexLoaded(0) &&
            param1.tryLoadGroupByName("commonui", 20637)) {
            if (param3 < 23) {
              field_a = (String) null;
            }
            if (!param0.ensureIndexLoaded(0)) {
              return false;
            }
            if (!param0.tryLoadGroupByName("commonui", 20637)) {
              return false;
            }
            if (param2.ensureIndexLoaded(0) &&
              param2.tryLoadGroupByName("button.gif", 20637)) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("us.A(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_a = "You need 5 or more creatures to delete one.";
        field_e = new IntrusiveDeque();
        field_d = "Breaking real-world laws";
    }
}
