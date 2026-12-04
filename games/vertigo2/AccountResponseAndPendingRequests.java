/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountResponseAndPendingRequests {
    static String field_c;
    static boolean[][] field_b;
    static String field_a;

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        int var1 = 96 / ((-42 - param0) / 60);
        field_b = (boolean[][]) null;
        field_c = null;
    }

    final static void setAccountCreationResponse(int param0, String[] param1, String param2, int param3) {
        RuntimeException var4 = null;
        int var5 = 0;
        int stackIn_6_0 = 0;
        boolean stackIn_7_1 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != -14) {
            field_a = (String) null;
          }
          ContactNamePrompt.field_Hb = AccountCreationResultPanel.field_qb;
          if (param3 != 255) {
            if (param3 < 100) {
              NineSliceFrame.field_f = HashNoiseTextureFilter.createAccountErrorResult(param3, true, param2);
              return;
            }
            if (param3 <= 105) {
              NineSliceFrame.field_f = StrongCacheEntry.createAccountSuggestionsResult(param0 ^ 7, param1);
              return;
            }
            NineSliceFrame.field_f = HashNoiseTextureFilter.createAccountErrorResult(param3, true, param2);
            return;
          }
          stackIn_6_0 = -2956;
          stackIn_7_1 = !(GameOverlayResources.field_e >= 13);
          NineSliceFrame.field_f = ClientRuntimeState.createAccountSuccessResult(stackIn_6_0, stackIn_7_1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("dl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void updateBrightnessLookupTable(double param0, byte param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int[] stackIn_9_0 = null;
        int stackIn_9_1 = 0;
        int stackIn_10_2 = 0;
        RuntimeException decompiledCaughtException = null;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param1 > -100) {
            return;
          }
          if (LoginPanel.field_F == param0) {
            return;
          }
          for (var3_int = 0; 256 > var3_int; var3_int++) {
            var4 = (int)(Math.pow((double)var3_int / 255.0, param0) * 255.0);
            stackIn_9_0 = IntrusiveNode.field_l;
            stackIn_9_1 = var3_int;
            if (var4 <= 255) {
              stackIn_10_2 = var4;
            } else {
              stackIn_10_2 = 255;
            }
            stackIn_9_0[stackIn_9_1] = stackIn_10_2;
          }
          LoginPanel.field_F = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "dl.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void resendPendingMatchResultRequests(int param0, int param1) {
        int var3 = 0;
        MatchResultsRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != -5996) {
            AccountResponseAndPendingRequests.clearStaticReferences((byte) -91);
          }
          var4 = (MatchResultsRequest) (LoginPanel.field_M.beginBackward((byte) 100));
          while (var4 != null) {
            DelegatingCanvas.writeMatchResultsRequest(param1, var4, param0 + 5996);
            var4 = (MatchResultsRequest) (LoginPanel.field_M.nextBackward(42));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "dl.E(" + param0 + ',' + param1 + ')');
        }
    }

    final static boolean pollVariableLengthGamePacket(byte param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (-1 == LobbyLayoutAndPacketState.field_b) {
          if (!AccountNameLoginRequest.pollGamePacketBytes(1, (byte) -104)) {
            return false;
          }
          LobbyLayoutAndPacketState.field_b = SoundCache.field_f.readUnsignedByte(-11);
          SoundCache.field_f.position = 0;
        }
        if (LobbyLayoutAndPacketState.field_b != -2) {
          var1 = -112 % ((param0 - 11) / 52);
          return AccountNameLoginRequest.pollGamePacketBytes(LobbyLayoutAndPacketState.field_b, (byte) -104);
        }
        if (!AccountNameLoginRequest.pollGamePacketBytes(2, (byte) -104)) {
          return false;
        }
        LobbyLayoutAndPacketState.field_b = SoundCache.field_f.readUnsignedShort((byte) -11);
        SoundCache.field_f.position = 0;
        var1Lifetime1 = -112 % ((param0 - 11) / 52);
        return AccountNameLoginRequest.pollGamePacketBytes(LobbyLayoutAndPacketState.field_b, (byte) -104);
    }

    static {
        field_c = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
        field_a = "Score";
    }
}
