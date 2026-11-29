/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingClientRecord extends IntrusiveNode {
    static DefaultTextWidgetRenderer field_l;
    static int field_k;

    final static void publishAccountNameSuggestions(String[] args, boolean param1) {
        RuntimeException var2 = null;
        String[] var3 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != LoginPanel.field_B) {
            LoginPanel.field_B.field_O.setNameSuggestions(2178, args);
          }
          if (RichTextLayout.field_e != null) {
            RichTextLayout.field_e.field_F.setNameSuggestions(2178, args);
          }
          if (param1) {
            return;
          }
          var3 = (String[]) null;
          PendingClientRecord.publishAccountNameSuggestions((String[]) null, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("mk.B(");
          if (args == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    private PendingClientRecord() throws Throwable {
        throw new Error();
    }

    public static void clearStaticReferences(byte param0) {
        field_l = null;
        if (param0 > -44) {
          PendingClientRecord.clearStaticReferences((byte) -122);
        }
    }

    static {
    }
}
