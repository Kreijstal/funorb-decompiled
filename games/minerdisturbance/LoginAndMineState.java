/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginAndMineState {
    static PacketBuffer field_c;
    static Sprite field_d;
    static int field_b;
    static String field_a;

    final static AccountServiceResult pollAccountNameCheck(byte param0, String param1) {
        RuntimeException var2 = null;
        Object stackIn_4_0 = null;
        Object stackIn_9_0 = null;
        AccountServiceResult stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -75) {
            LoginAndMineState.clearStaticReferences((byte) -48);
          }
          if (AccountRequestState.field_h == AwtRasterBuffer.field_e) {
            stackIn_4_0 = null;
            return (AccountServiceResult) (stackIn_4_0);
          }
          if (AccountRequestState.field_h == MembershipExpansionPanel.field_p &&
            param1.equals(ProxySocketConnector.field_m)) {
            AccountRequestState.field_h = MinerMarket.field_t;
            stackIn_11_0 = IterableNodeHashTable.field_d;
            return stackIn_11_0;
          }
          ProxySocketConnector.field_m = param1;
          IterableNodeHashTable.field_d = null;
          AccountRequestState.field_h = AwtRasterBuffer.field_e;
          stackIn_9_0 = null;
          return (AccountServiceResult) (stackIn_9_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("rf.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static boolean shouldUseBurningJetpackSprites(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 != 13) {
          return false;
        }
        if (PlaceRockEditorTool.field_f == 13) {
          stackIn_7_0 = true;
        } else {
          if (HuffmanDecoder.field_b > 0) {
            return true;
          }
          stackIn_7_0 = false;
        }
        return stackIn_7_0;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        field_d = null;
        if (param0 != -56) {
          LoginAndMineState.clearStaticReferences((byte) -36);
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_c = new PacketBuffer(256);
        field_a = "Logging in...";
    }
}
