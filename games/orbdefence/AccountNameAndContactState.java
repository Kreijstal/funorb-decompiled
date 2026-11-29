/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAndContactState {
    static int field_e;
    static String field_c;
    static int field_d;
    static IntrusiveDeque field_b;
    static ResourceArchive field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_b = null;
        int var1 = -2 % ((param0 - 29) / 52);
    }

    final static AccountServiceResult pollAccountNameCheck(String param0, boolean param1) {
        RuntimeException var2 = null;
        AccountServiceResult stackIn_2_0 = null;
        Object stackIn_5_0 = null;
        AccountServiceResult stackIn_9_0 = null;
        Object stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            stackIn_2_0 = (AccountServiceResult) null;
            return stackIn_2_0;
          }
          if (FriendLookupAndAwardSupport.field_c == PacketBuffer.field_m) {
            stackIn_5_0 = null;
            return (AccountServiceResult) (stackIn_5_0);
          }
          if (MenuPageState.field_d == FriendLookupAndAwardSupport.field_c &&
            param0.equals(CredentialPacketBuffer.field_a)) {
            FriendLookupAndAwardSupport.field_c = GameConnectionPhase.field_h;
            stackIn_9_0 = DiskArchiveRequest.field_q;
            return stackIn_9_0;
          }
          DiskArchiveRequest.field_q = null;
          CredentialPacketBuffer.field_a = param0;
          FriendLookupAndAwardSupport.field_c = PacketBuffer.field_m;
          stackIn_11_0 = null;
          return (AccountServiceResult) (stackIn_11_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("lf.A(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_d = 0;
    }
}
