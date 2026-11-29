/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    static IntrusiveDeque field_z;
    static String field_B;
    PacketBuffer field_A;
    static boolean field_D;
    byte field_E;
    static int field_C;
    int field_y;
    static String field_x;

    final static void handleAccountValidationReply(String param0, int param1, boolean param2, String[] param3) {
        String[] var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        String[] var6 = null;
        boolean stackIn_12_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = fleas.field_A ? 1 : 0;
        try {
          if (param2) {
            return;
          }
          StandardContentDialog.field_kb = StandardContentDialog.field_ob;
          if (param1 == 255) {
            stackIn_12_0 = !(LoginTimingState.field_c >= 13);
            LevelDefinition.field_a = DelegatingCanvas.createAccountSuccessResult(stackIn_12_0, (byte) 42);
            var6 = (String[]) null;
            NoticeActionState.publishAccountNameSuggestions(-44, (String[]) null);
            return;
          }
          if (param1 < 100) {
            LevelDefinition.field_a = DiskCacheWorker.createAccountErrorResult((byte) 36, param1, param0);
            return;
          }
          if (105 < param1) {
            LevelDefinition.field_a = DiskCacheWorker.createAccountErrorResult((byte) 36, param1, param0);
            return;
          }
          var4 = param3;
          NoticeActionState.publishAccountNameSuggestions(-100, var4);
          LevelDefinition.field_a = DelayedInboundPacket.createAccountSuggestionsResult(param3, -21916);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_16_0 = var4_ref;
          stackIn_16_1 = new StringBuilder().append("fk.E(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    public static void clearAccountDialogReferences(int param0) {
        if (param0 == 105) {
          field_B = null;
          field_z = null;
          field_x = null;
          return;
        }
        String[] var2 = (String[]) null;
        NetworkArchiveRequest.handleAccountValidationReply((String) null, 1, true, (String[]) null);
        field_B = null;
        field_z = null;
        field_x = null;
    }

    final int getProgressPercent(int param0) {
        if (param0 != 8651) {
          return 45;
        }
        if (this.field_A != null) {
          return 100 * this.field_A.position / (this.field_A.payload.length - this.field_E);
        }
        return 0;
    }

    final byte[] getData(int param0) {
        if (this.field_q) {
          throw new RuntimeException();
        }
        if (this.field_A.position < -this.field_E + this.field_A.payload.length) {
          throw new RuntimeException();
        }
        if (param0 == 100) {
          return this.field_A.payload;
        }
        field_D = false;
        return this.field_A.payload;
    }

    NetworkArchiveRequest() {
    }

    static {
        field_z = new IntrusiveDeque();
        field_B = "(Including <%0>)";
        field_x = "Waiting for sound effects";
    }
}
