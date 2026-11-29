/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountPasswordRules {
    static String field_b;
    static Sprite[][] field_a;

    final static void setStartupProgress(byte param0, float param1, String param2) {
        try {
          LoginIdentifier.field_i = param2;
          RadialSelectorWidget.field_K = param1;
          if (param0 >= -37) {
            String var4 = (String) null;
            AccountPasswordRules.passesPasswordRestrictions(false, (String) null, (String) null);
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "rd.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearPasswordSupportReferences(byte param0) {
        if (param0 < -26) {
          field_b = null;
          field_a = (Sprite[][]) null;
          return;
        }
        String var2 = (String) null;
        AccountPasswordRules.hasInvalidPasswordLength((String) null, 105);
        field_b = null;
        field_a = (Sprite[][]) null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static boolean hasInvalidPasswordLength(String param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != null &&
            param0.length() >= DraggableWidgetContainer.field_G) {
            if (param0.length() > FrameTimingHistory.field_d) {
              return true;
            }
            var2_int = 29 % ((-74 - param1) / 46);
            return false;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("rd.C(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean passesPasswordRestrictions(boolean param0, String param1, String param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_29_0 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param0) {
            AccountPasswordRules.clearPasswordSupportReferences((byte) 49);
          }
          if (AccountTextCharacterCheck.containsNonAsciiAlphanumeric(-117, param1)) {
            return false;
          }
          if (RepeatedCharacterCheck.hasUniformCharacters(param1, (byte) 19)) {
            return false;
          }
          if (AccountPasswordRules.hasInvalidPasswordLength(param1, -122)) {
            return false;
          }
          if (param2.length() == 0) {
            return true;
          }
          if (NetworkGameClient.containsTextOrReverse(param1, -56, param2)) {
            return false;
          }
          if (PasswordNameComparison.containsNameOrReverseWithoutSeparator(param1, 95, param2)) {
            return false;
          }
          if (!IndexedSpriteSheetDecoder.containsNameOrReverseWithoutUnderscores(param1, (byte) 122, param2)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_29_0 = var3;
          stackIn_29_1 = new StringBuilder().append("rd.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param2 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_29_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    static {
        field_b = "Mega laser";
        field_a = new Sprite[8][32];
    }
}
