/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SessionInputState {
    static int field_c;
    static int field_g;
    static String field_f;
    static int field_h;
    static int[] field_j;
    static int[] field_i;
    static String[] field_d;
    static KeyHandler field_e;
    static String field_b;
    static NineSliceFrame field_a;

    final static boolean isSessionFlagSet(int param0, int param1) {
        if (param1 == -1) {
          return true;
        }
        if (param0 == -12663) {
          return (ValidatedTextField.field_U & 1 << param1) != 0 ? true : false;
        }
        field_f = (String) null;
        return (ValidatedTextField.field_U & 1 << param1) != 0 ? true : false;
    }

    final static void completeAccountCreationRequest(String param0, String[] param1, int param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = stellarshard.field_B;
        try {
          IndexedSpriteState.field_l = PendingRankingListRequest.field_m;
          var4_int = 63 / ((-39 - param3) / 62);
          if (255 == param2) {
            stackIn_5_0 = !(PendingRankingRequest.field_k >= 13);
            DelegatingCanvas.field_d = SingleChildWidgetContainer.createAccountSuccessResult(stackIn_5_0, 0);
            return;
          }
          if (param2 < 100) {
            DelegatingCanvas.field_d = ArchiveNetworkClient.createAccountErrorResult(param2, true, param0);
            return;
          }
          if (105 >= param2) {
            DelegatingCanvas.field_d = ObjectCacheEntry.createAccountSuggestionsResult(true, param1);
            return;
          }
          DelegatingCanvas.field_d = ArchiveNetworkClient.createAccountErrorResult(param2, true, param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("pk.A(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void requestAccountUiRefresh(int param0) {
        if (10 == RankingRequestState.field_d) {
          ArchiveRequest.resetAccountUiForReconnect(107);
          RankingRequestState.field_d = 11;
        } else {
          if (!DelayedInboundPacket.isLoginStartupAllowed(-72)) {
            ArchiveRequest.resetAccountUiForReconnect(107);
            RankingRequestState.field_d = 11;
          }
        }
        if (param0 != 4) {
          SessionInputState.isSessionFlagSet(105, -118);
        }
        SpriteButtonRenderer.field_v = true;
    }

    public static void clearSessionInputReferences(byte param0) {
        field_e = null;
        field_j = null;
        field_b = null;
        field_i = null;
        if (param0 > 25) {
          field_a = null;
          field_f = null;
          field_d = null;
          return;
        }
        SessionInputState.requestAccountUiRefresh(75);
        field_a = null;
        field_f = null;
        field_d = null;
    }

    static {
        field_f = "Passwords can only contain letters and numbers";
        field_h = 100;
        field_i = new int[4];
        field_e = new KeyHandler();
    }
}
