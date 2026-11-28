/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupUiAssetGate {
    static boolean field_a;
    static int field_b;

    final static boolean areStartupUiAssetsReady(ResourceArchive param0, boolean param1, ResourceArchive param2, ResourceArchive param3) {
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
          if (!param2.ensureIndexLoaded((byte) -119)) {
            return false;
          }
          if (!param2.tryLoadGroupByName((byte) 120, "commonui")) {
            return false;
          }
          if (param3.ensureIndexLoaded((byte) -117) &&
            param3.tryLoadGroupByName((byte) -79, "commonui")) {
            if (!param1) {
              field_a = false;
            }
            if (param0.ensureIndexLoaded((byte) -118) &&
              param0.tryLoadGroupByName((byte) 127, "button.gif")) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("ud.A(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    static {
        field_b = 8239616;
    }
}
