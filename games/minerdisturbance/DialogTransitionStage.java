/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogTransitionStage {
    static BitmapFont field_b;
    static Sprite field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void resendProgressRecordRequests(int param0, int param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        ProgressRecordSubmission var4 = null;
        IntegerArrayQuery var5 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = MinerDisturbance.field_ab;
        try {
          var4 = (ProgressRecordSubmission) (IsaacRandom.field_h.beginForward(67));
          while (var4 != null) {
            MineProgressSupport.writeProgressRecordSubmission(param0, 1, var4);
            var4 = (ProgressRecordSubmission) (IsaacRandom.field_h.nextForward((byte) 56));
          }
          var5 = (IntegerArrayQuery) (IterableNodeHashTable.field_a.beginForward(96));
          while (var5 != null) {
            CheckboxWidget.writeIntegerArrayQuery(var5, true, param0);
            var5 = (IntegerArrayQuery) (IterableNodeHashTable.field_a.nextForward((byte) 56));
          }
          if (param1 == 21121) {
            return;
          }
          DialogTransitionStage.resendProgressRecordRequests(-85, -101);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "gh.A(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        int var1 = 120 % ((-23 - param0) / 47);
    }

    static {
    }
}
