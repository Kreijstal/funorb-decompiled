/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingHighscoreSubmission extends IntrusiveNode {
    int field_t;
    int field_p;
    int field_l;
    long field_k;
    int[] field_m;
    static boolean field_r;
    int field_n;
    int field_s;
    int field_q;
    static String field_o;
    int field_u;

    public static void clearHighscoreSubmissionReferences(int param0) {
        field_o = null;
        if (param0 != 65535) {
          PendingHighscoreSubmission.handleClientRecordAcknowledgement((byte) -8);
        }
    }

    final static void handleClientRecordAcknowledgement(byte param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        PendingClientRecord var3_ref_mk = null;
        int var3 = 0;
        int var4_int = 0;
        PendingByteArrayRequest var4 = null;
        Object var5 = null;
        int var6 = 0;
        CipheredBitPacketBuffer var9 = null;
        byte[] var13 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = stellarshard.field_B;
        try {
          var9 = EditableTextField.field_N;
          var2 = var9.readUnsignedByte(4);
          if (param0 <= 61) {
            return;
          }
          if (0 == var2) {
            var3_ref_mk = (PendingClientRecord) (IntrusiveNode.field_b.beginForward(-96));
            if (var3_ref_mk == null) {
              IntrusiveDeque.closeGameSocket(-2290);
              return;
            }
            var4_int = var9.readUnsignedByte(4);
            if (var4_int == 0) {
              var5 = null;
            } else {
              var13 = new byte[var4_int];
              var9.readBytes(0, (byte) -126, var4_int, var13);
            }
            var9.position = var9.position + 4;
            if (var9.verifyCrc32(true)) {
              var3_ref_mk.unlink(20);
              return;
            }
            IntrusiveDeque.closeGameSocket(-2290);
            return;
          }
          if (var2 != 1) {
            GameEntity.reportClientError(-111, "A1: " + LoginMethodPreference.formatInboundPacketDebug((byte) -127), (Throwable) null);
            IntrusiveDeque.closeGameSocket(-2290);
            return;
          }
          var3 = var9.readInt(false);
          var4 = (PendingByteArrayRequest) (RadialSelectorWidget.field_G.beginForward(-90));
          while (var4 != null) {
            if (var4.field_o != var3) {
              var4 = (PendingByteArrayRequest) (RadialSelectorWidget.field_G.nextForward((byte) 81));
              continue;
            }
            break;
          }
          if (var4 != null) {
            var4.unlink(20);
            return;
          }
          IntrusiveDeque.closeGameSocket(-2290);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "nf.B(" + param0 + ')');
        }
    }

    PendingHighscoreSubmission(int param0, int param1, int param2, int param3, int param4, int param5, int[] param6) {
        int fieldTemp$0 = 0;
        try {
          this.field_m = param6;
          this.field_n = param5;
          this.field_l = param2;
          this.field_q = param1;
          this.field_t = param4;
          this.field_s = param0;
          fieldTemp$0 = DirectByteStorage.field_i;
          DirectByteStorage.field_i = DirectByteStorage.field_i + 1;
          this.field_u = 65535 & fieldTemp$0;
          this.field_p = param3;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "nf.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = "Please send me news and updates (I can unsubscribe at any time)";
    }
}
