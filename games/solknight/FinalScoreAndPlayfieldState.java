/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FinalScoreAndPlayfieldState extends IntrusiveNode {
    int field_l;
    RawPcmStream field_h;
    static int[] field_i;
    IntrusiveNode field_m;
    static String field_j;
    static int field_k;

    public static void resetStaticState(int param0) {
        if (param0 != 5010) {
          field_k = -79;
          field_j = null;
          field_i = null;
          return;
        }
        field_j = null;
        field_i = null;
    }

    final static void writeProgressSubmission(byte param0, ClientRequestAndFrameState param1, int param2) {
        RuntimeException var3 = null;
        int var4 = 0;
        BitPacketBuffer var5 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = OutgoingPacketAndAccountPromptState.field_c;
          var5.writeCipheredByte(param2, -2147483648);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(-102, 1);
          var5.writeByte(106, param1.field_n);
          var5.writeSignedSmart(param1.field_o, (byte) 98);
          var5.writeInt(param1.field_q, false);
          var5.writeInt(param1.field_r, false);
          var5.writeInt(param1.field_j, false);
          var5.writeInt(param1.field_i, false);
          var5.appendCrc32(true, var4);
          var5.backpatchByteLength(1, -var4 + var5.position);
          if (param0 < -105) {
            return;
          }
          field_k = -109;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_5_0 = var3;
          stackIn_5_1 = new StringBuilder().append("ud.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void requestPolicyPage(int param0, String param1) {
        try {
          MenuTextAndArchiveResponseState.field_c = param1;
          PlayfieldAndMenuResources.setAccountDialogResult(12, true);
          if (param0 != 11692) {
            ClientRequestAndFrameState var3 = (ClientRequestAndFrameState) null;
            FinalScoreAndPlayfieldState.writeProgressSubmission((byte) 27, (ClientRequestAndFrameState) null, -57);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ud.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    FinalScoreAndPlayfieldState(RawPcmStream param0, IntrusiveNode param1) {
        try {
          this.field_h = param0;
          this.field_l = param0.getTargetVolume();
          this.field_m = param1;
          this.field_h.setVolume(128 + this.field_l * DialogLayoutAndTextState.field_a >> 8);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ud.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = "FINAL<br>SCORE";
    }
}
