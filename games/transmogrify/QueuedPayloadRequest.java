/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QueuedPayloadRequest extends IntrusiveNode {
    byte[] field_k;
    int field_j;
    static int field_l;
    static DynamicTextParameterType field_g;
    static int field_h;
    static ProgressDialog field_m;
    static boolean field_i;

    final static void handleServiceRequestAcknowledgement(int param0) {
        QueuedServiceRequest var1 = (QueuedServiceRequest) (ArchiveAndClientRequestSupport.field_e.beginForward((byte) -95));
        if (var1 == null) {
          NamedSpriteLoader.closeGameConnection(1);
          return;
        }
        BitPacketBuffer var2 = WordLanguage.field_l;
        var2.readInt((byte) -126);
        if (param0 == 0) {
          var2.readInt((byte) -108);
          var2.readInt((byte) -105);
          var2.readInt((byte) -119);
          var1.unlink(param0 + 5);
          return;
        }
        QueuedPayloadRequest.resetStaticState(38);
        var2.readInt((byte) -108);
        var2.readInt((byte) -105);
        var2.readInt((byte) -119);
        var1.unlink(param0 + 5);
    }

    public static void resetStaticState(int param0) {
        if (param0 < 10) {
          field_i = true;
          field_m = null;
          field_g = null;
          return;
        }
        field_m = null;
        field_g = null;
    }

    private QueuedPayloadRequest() throws Throwable {
        throw new Error();
    }

    final static void checkAppletUsernameParameter(java.applet.Applet param0, byte param1) {
        RuntimeException runtimeException = null;
        String var2 = null;
        CharSequence var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (ContactListEntry.encodeBase37AccountName(114, var3) != 0L) {
              if (param1 != -112) {
                QueuedPayloadRequest.resetStaticState(-50);
              }
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("gh.B(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_l = -17;
        field_g = new DynamicTextParameterType(10, 2, 2, 0);
        field_i = false;
    }
}
