/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedAccountTextState {
    static String field_a;

    final static void compactFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = SolKnight.field_L ? 1 : 0;
        try {
          var1_int = MenuAndAccountFlowState.field_b[0];
          for (var2 = param0; var2 < MenuAndAccountFlowState.field_b.length; var2++) {
            var3 = MenuAndAccountFlowState.field_b[var2];
            ArrayBlockSupport.copyIntRange(LevelResultsAndNameSuggestionResources.field_a, var2 << 4, LevelResultsAndNameSuggestionResources.field_a, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "ek.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 < 41) {
          field_a = (String) null;
        }
    }

    static {
    }
}
