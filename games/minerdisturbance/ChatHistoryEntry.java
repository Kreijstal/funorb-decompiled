/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatHistoryEntry {
    int field_g;
    int field_d;
    static ResourceArchive field_c;
    static String[] field_l;
    private long field_k;
    String field_e;
    private int field_h;
    static int[] field_b;
    private String field_m;
    static String field_i;
    private boolean field_j;
    int[] field_a;
    int field_f;

    public static void clearStaticReferences(int param0) {
        field_l = null;
        field_i = null;
        field_b = null;
        field_c = null;
        if (param0 != 8192) {
          field_i = (String) null;
        }
    }

    final static SocketConnector createProxySocketConnector(byte param0, String param1, int param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -34) {
            field_b = (int[]) null;
          }
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).field_f = param1;
          ((SocketConnector) ((Object) var3)).field_e = param2;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("id.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final int getChatRetentionCategory(int param0) {
        if (this.field_j) {
          return 2;
        }
        if (this.field_g == 2) {
          if (this.field_h > 0) {
            return 2;
          }
          if (param0 < 25) {
            return 26;
          }
          if (MineMenuInitialization.field_f == this.field_k) {
            return 1;
          }
          if (AccountTextSupport.field_g != 2) {
            return 0;
          }
          if (SessionTransitionSupport.hasSecondaryContactNamed(this.field_m, (byte) 66)) {
            return 1;
          }
          return 0;
        }
        if (param0 < 25) {
          return 26;
        }
        if (MineMenuInitialization.field_f == this.field_k) {
          return 1;
        }
        if (AccountTextSupport.field_g != 2) {
          return 0;
        }
        if (SessionTransitionSupport.hasSecondaryContactNamed(this.field_m, (byte) 66)) {
          return 1;
        }
        return 0;
    }

    ChatHistoryEntry(boolean param0) {
        this.field_h = LabeledCheckboxRenderer.field_a;
        this.field_m = CrossfadingMidiPcmStream.field_x;
        this.field_e = MineEditorTools.field_c;
        this.field_k = ProgressRecordSubmission.field_v;
        this.field_d = MineProgressSupport.field_e;
        this.field_g = AccountTextInput.field_i;
        if (param0) {
          this.field_a = IntrusiveNode.field_l;
        } else {
          this.field_a = null;
        }
        this.field_f = ViewportSizingController.field_c;
        this.field_j = SoundEffectPlayback.field_u;
    }

    static {
        field_b = new int[8192];
        field_l = new String[]{"Move back to the previous menu level.", "Return to the top level of the menu.", "Auto-respond to the last thing in your chat window.", "Open the Quick Chat menu.", "Repeat the last thing you said.", "Close the Quick Chat menu."};
        field_i = "Email (Login):";
    }
}
