/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CommonUiReadiness {
    final static boolean areStartupUiAssetsReady(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, boolean param3) {
        String stackIn_21_2 = null;
        String stackIn_24_2 = null;
        String stackIn_27_2 = null;
        try {
          if (param2.ensureIndexLoaded((byte) 102) &&
            param2.tryLoadGroupByName("commonui", -14012)) {
            if (param3) {
              return true;
            }
            if (param0.ensureIndexLoaded((byte) -81) &&
              param0.tryLoadGroupByName("commonui", -14012)) {
              if (param1.ensureIndexLoaded((byte) -91) &&
                param1.tryLoadGroupByName("button.gif", -14012)) {
                return true;
              }
              return false;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_20_0 = var4;
          StringBuilder stackIn_20_1 = new StringBuilder().append("bu.A(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          StringBuilder stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          StringBuilder stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean passesPasswordChecks(int param0, String param1, String param2) {
        String stackIn_31_2 = null;
        String stackIn_34_2 = null;
        try {
          if (MaskedPasswordFieldPainter.containsNonAsciiAlphanumeric(param1, (byte) -106)) {
            return false;
          }
          if (Vector2.hasUniformCharacters(param1, 26035)) {
            return false;
          }
          if (OpenGlMaterialEffectManager.hasInvalidPasswordLength(param1, 2)) {
            return false;
          }
          if (param2.length() == 0) {
            return true;
          }
          if (SeededGradientNoiseSampler.containsTextOrReverse(param2, -124, param1)) {
            return false;
          }
          if (NanoFrameTimer.containsNameOrReverseIgnoringUnderscores(param1, param2, (byte) 52)) {
            return false;
          }
          if (SoftwareFramebuffer.containsNameOrReverse(param2, param1, -103)) {
            return false;
          }
          if (param0 >= 56) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_30_0 = var3;
          StringBuilder stackIn_30_1 = new StringBuilder().append("bu.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          StringBuilder stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_30_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    static {
    }
}
