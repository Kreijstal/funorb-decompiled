/*
 * Decompiled by CFR-JS 0.4.0.
 */
class UsernameLoginCredentials extends LoginCredentials {
    private String field_k;
    static LoginProtocolState field_h;
    private long field_i;
    static String field_m;
    static int field_l;
    static String field_j;

    LoginCredentialType getCredentialType(boolean param0) {
        if (!param0) {
          this.getCredentialType(false);
        }
        return AccountServiceResult.field_i;
    }

    final static void writePendingDataQueryRequest(int param0, int param1) {
        BitPacketBuffer var2 = OutgoingPacketState.field_b;
        var2.writeCipheredByte(param0 + 8, param1);
        var2.writeByte(-11, 1);
        var2.writeByte(-11, param0);
    }

    public static void clearStaticReferences(byte param0) {
        field_j = null;
        field_m = null;
        if (param0 >= -91) {
          field_j = (String) null;
        }
        field_h = null;
    }

    final static int getNoticeContentWidth(byte param0) {
        int var1 = -20 / ((-69 - param0) / 49);
        return DialogMessagePane.field_K - MidiPcmStream.field_M;
    }

    final static void appendBoundedChatHistory(ChatMessage param0, byte param1) {
        int dupTemp$3 = 0;
        int dupTemp$0 = 0;
        int var3 = 0;
        int incrementValue$2 = 0;
        int fieldTemp$1 = 0;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var5 = fleas.field_A ? 1 : 0;
        try {
          for (var2_int = 0; 3 > var2_int; var2_int++) {
            ProgressMessageDialog.field_ob[var2_int] = 0;
          }
          for (var2_intLifetime1 = 0; var2_intLifetime1 < LevelProgressRequests.field_a; var2_intLifetime1++) {
            if (~param0.field_j == ~BeveledMenuButton.field_H[var2_intLifetime1].field_j) {
              dupTemp$3 = BeveledMenuButton.field_H[var2_intLifetime1].getChatHistoryCategory(0);
              ProgressMessageDialog.field_ob[dupTemp$3] = ProgressMessageDialog.field_ob[dupTemp$3] + 1;
            }
          }
          dupTemp$0 = param0.getChatHistoryCategory(0);
          ProgressMessageDialog.field_ob[dupTemp$0] = ProgressMessageDialog.field_ob[dupTemp$0] + 1;
          if (param1 >= -27) {
            field_h = (LoginProtocolState) null;
          }
          var2_intLifetime2 = 0;
          for (var3 = 0; LevelProgressRequests.field_a > var3; var3++) {
            boolean decompiledFrameRemainder0 = true;
            if (param0.field_j == BeveledMenuButton.field_H[var3].field_j) {
              var4 = BeveledMenuButton.field_H[var3].getChatHistoryCategory(0);
              if (SecondaryNodeQueue.field_h < ProgressMessageDialog.field_ob[var4]) {
                ProgressMessageDialog.field_ob[var4] = ProgressMessageDialog.field_ob[var4] - 1;
                decompiledFrameRemainder0 = false;
              }
            }
            if (decompiledFrameRemainder0) {
              incrementValue$2 = var2_intLifetime2;
              var2_intLifetime2++;
              BeveledMenuButton.field_H[incrementValue$2] = BeveledMenuButton.field_H[var3];
            }
          }
          LevelProgressRequests.field_a = var2_intLifetime2;
          fieldTemp$1 = LevelProgressRequests.field_a;
          LevelProgressRequests.field_a = LevelProgressRequests.field_a + 1;
          BeveledMenuButton.field_H[fieldTemp$1] = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("ef.I(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(')').toString());
        }
    }

    final void writeCredentialPayload(PacketBuffer param0, byte param1) {
        try {
          int var3_int = -115 % ((-62 - param1) / 38);
          param0.writeLong(-110, this.field_i);
          param0.writeBase38String(this.field_k, (byte) 94);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ef.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean hasFriendWithName(byte param0, String param1) {
        RuntimeException var2 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= 17) {
            stackIn_6_0 = (null != AlternateUsernameLoginCredentials.findFriendByName((byte) 59, param1));
            return stackIn_6_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("ef.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    UsernameLoginCredentials(long param0, String param1) {
        try {
          this.field_i = param0;
          this.field_k = param1;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ef.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_m = "Password is valid";
        field_h = new LoginProtocolState();
    }
}
