/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayNameSelectionFlow {
    static LoginHandshakeStage field_a;
    static int field_c;
    static int field_b;

    final static byte[] extractBytes(int param0, boolean param1, Object param2) {
        byte[] var3 = null;
        RuntimeException var3_ref = null;
        ByteStorage var4 = null;
        byte[] stackIn_5_0 = null;
        byte[] stackIn_10_0 = null;
        byte[] stackIn_12_0 = null;
        byte[] stackIn_15_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 == null) {
            return null;
          }
          if (param0 != 0) {
            stackIn_5_0 = (byte[]) null;
            return stackIn_5_0;
          }
          if (!(param2 instanceof byte[])) {
            if (!(param2 instanceof ByteStorage)) {
              throw new IllegalArgumentException();
            }
            var4 = (ByteStorage) (param2);
            stackIn_15_0 = var4.getBytes(0);
            return stackIn_15_0;
          }
          var3 = (byte[]) (param2);
          if (param1) {
            stackIn_12_0 = MouseInputHandler.copyBytes((byte) -82, var3);
            return stackIn_12_0;
          }
          stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("qf.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -94) {
          DisplayNameSelectionFlow.clearStaticReferences(88);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void showDisplayNameSelectionPanel(int param0) {
        if (BouncedownMenuEntry.field_a != null) {
          BouncedownMenuEntry.field_a.closeDialog(true);
          DialogTransitionSupport.field_b = new DisplayNameSelectionPanel();
          TextLayout.field_c.replaceContent(10768, DialogTransitionSupport.field_b);
          if (param0 != 0) {
            field_b = 53;
            return;
          }
          return;
        }
        DialogTransitionSupport.field_b = new DisplayNameSelectionPanel();
        TextLayout.field_c.replaceContent(10768, DialogTransitionSupport.field_b);
        if (param0 == 0) {
          return;
        }
        field_b = 53;
    }

    static {
        field_a = new LoginHandshakeStage();
        field_b = 0;
    }
}
