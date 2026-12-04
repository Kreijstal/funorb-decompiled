/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BoardEdgeTile extends BoardTile {
    boolean field_o;

    BoardEdgeTile(int param0) {
        super(param0);
    }

    final static boolean isAllowedPasswordText(String param0, int param1, String param2) {
        RuntimeException var3 = null;
        RuntimeException stackIn_34_0 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ClientModeAndKeyboardState.containsNonAlphanumericCharacters(param0, (byte) 63)) {
            return false;
          }
          if (StartFloodEffect.hasUniformCharacters(41, param0)) {
            return false;
          }
          if (InsanoSauceSpecial.hasInvalidPasswordLength(15, param0)) {
            return false;
          }
          if (param1 != 20133) {
            return false;
          }
          if (param2.length() == 0) {
            return true;
          }
          if (PasswordSubstringAndLoginState.containsTextOrReverse(param1 - 20165, param2, param0)) {
            return false;
          }
          if (VerticalScrollbar.containsNameVariant(param0, param2, true)) {
            return false;
          }
          if (!StartupArchiveState.containsTextOrItsReverseIgnoringUnderscores(param2, param0, false)) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_34_0 = var3;
          stackIn_34_1 = new StringBuilder().append("bq.A(");
          if (param0 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          stackIn_37_1 = ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_34_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(')').toString());
        }
    }

    static {
    }
}
