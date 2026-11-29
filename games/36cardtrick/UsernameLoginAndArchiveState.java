/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class UsernameLoginAndArchiveState {
    static LoginMethodPreference field_e;
    static int field_d;
    static PacketBuffer field_a;
    static int field_c;
    static String field_b;

    final static IndexedSprite loadFirstIndexedSpriteById(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!OverlayFrameResources.decodeSpriteSheetFromArchive(param2, param0, param3 + 34170, param1)) {
            return null;
          }
          if (param3 != -8691) {
            field_c = -28;
          }
          stackIn_6_0 = ProxyAuthenticationRequiredException.takeFirstDecodedIndexedSprite(0);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("oj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isAccountNameValidationPending(int param0) {
        if (param0 <= 84) {
          return false;
        }
        return !NameSuggestionSupport.field_a.hasValidationResult(640) ? true : false;
    }

    public static void resetStaticState(byte param0) {
        field_e = null;
        if (param0 != -105) {
          field_c = 6;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_e = new LoginMethodPreference("usename");
        field_b = "Unfortunately your configuration doesn't support fullscreen mode.";
    }
}
