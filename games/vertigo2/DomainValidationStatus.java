/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DomainValidationStatus {
    static String field_c;
    static String field_b;
    static int field_a;
    static String field_e;
    static String field_d;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static Sprite[] getCachedSpriteFrames(int param0, byte param1, int param2, int param3) {
        if (param1 < 72) {
          return (Sprite[]) null;
        }
        return CachedMaterialTextureSource.createColoredNineSliceFrame(param3, 1, param2, param0, -33);
    }

    public static void resetStaticState(int param0) {
        field_d = null;
        field_c = null;
        if (param0 == 10) {
          field_b = null;
          field_e = null;
          return;
        }
        field_a = 94;
        field_b = null;
        field_e = null;
    }

    final static SocketConnector createProxySocketConnector(String param0, byte param1, int param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        SocketConnector stackIn_2_0 = null;
        ProxySocketConnector stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).port = param2;
          ((SocketConnector) ((Object) var3)).host = param0;
          if (param1 == -109) {
            stackIn_4_0 = var3;
            return (SocketConnector) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (SocketConnector) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_7_0 = var3_ref;
          stackIn_7_1 = new StringBuilder().append("wp.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void beginConnectionRecovery(int param0) {
        if (param0 == PendingConnectionRequest.field_w) {
          RotationQuaternion.showConnectionRecoveryNotice(4);
          PendingConnectionRequest.field_w = 11;
          DiskArchiveRequest.field_E = true;
          return;
        }
        if (!DisplayNameSelectionPanel.passesStartupReadinessCheck(param0 - 10)) {
          RotationQuaternion.showConnectionRecoveryNotice(4);
          PendingConnectionRequest.field_w = 11;
          DiskArchiveRequest.field_E = true;
          return;
        }
        DiskArchiveRequest.field_E = true;
    }

    static {
        field_b = "Auto-respond to <%0>";
        field_c = "Connection lost - attempting to reconnect";
        field_e = "level complete";
        field_d = "Log in";
    }
}
