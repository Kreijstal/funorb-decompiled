/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameSuggestionText {
    static String field_c;
    static String field_d;
    static String field_b;
    static int[][] field_a;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = (int[][]) null;
        field_d = null;
        int var1 = 40 % ((param0 - 22) / 63);
        field_c = null;
    }

    final static boolean hasOpenOverlayDialog(int param0) {
        if (param0 != -12863) {
          AccountNameSuggestionText.clearStaticReferences(8);
          if (null == PendingAchievementProgressRequest.field_k) {
            return false;
          }
          if (PendingAchievementProgressRequest.field_k.getTopOpenDialog((byte) -118) != null) {
            return true;
          }
          return false;
        }
        if (null == PendingAchievementProgressRequest.field_k) {
          return false;
        }
        if (PendingAchievementProgressRequest.field_k.getTopOpenDialog((byte) -118) != null) {
          return true;
        }
        return false;
    }

    final static IndexedSprite loadIndexedSpriteFromArchive(int param0, ResourceArchive param1, int param2, boolean param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param3) {
            field_c = (String) null;
          }
          if (WhirlpoolHasher.decodeArchiveSpriteGroup(param2, 0, param0, param1)) {
            return StartupLogoRenderer.createDecodedIndexedSprite(0);
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("ae.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_d = "Suggested names: ";
        field_c = "Use this alternative as your account name";
        field_b = "This password contains your Player Name, and would be easy to guess";
    }
}
