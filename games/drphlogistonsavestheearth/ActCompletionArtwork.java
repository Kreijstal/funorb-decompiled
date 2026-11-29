/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ActCompletionArtwork {
    static ClientConnectionPhase field_b;
    static IndexedSprite[] field_d;
    static IndexedSprite[] field_c;
    static GameAppletShell field_e;
    static int[] field_a;

    public static void clearActArtworkReferences(boolean param0) {
        field_a = null;
        field_b = null;
        field_d = null;
        if (!param0) {
          field_c = null;
          return;
        }
        CharSequence var2 = (CharSequence) null;
        ActCompletionArtwork.parseDecimalInteger(-87, (CharSequence) null);
        field_c = null;
    }

    final static int parseDecimalInteger(int param0, CharSequence param1) {
        RuntimeException var2 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 10) {
            field_c = (IndexedSprite[]) null;
          }
          stackIn_3_0 = AchievementNotification.parseIntInRadix(10, param1, 124, true);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("hh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        field_d = new IndexedSprite[9];
        field_b = new ClientConnectionPhase();
        field_e = null;
        field_a = new int[75];
    }
}
