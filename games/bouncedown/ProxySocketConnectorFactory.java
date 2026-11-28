/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProxySocketConnectorFactory {
    static String field_a;

    final static SocketConnector createProxySocketConnector(int param0, byte param1, String param2) {
        ProxySocketConnector var3 = null;
        RuntimeException var3_ref = null;
        ProxySocketConnector stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -117) {
            field_a = (String) null;
          }
          var3 = new ProxySocketConnector();
          ((SocketConnector) ((Object) var3)).field_e = param0;
          ((SocketConnector) ((Object) var3)).field_d = param2;
          stackIn_3_0 = var3;
          return (SocketConnector) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("je.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearRegistrationTextReference(int param0) {
        field_a = null;
        if (param0 != -23556) {
          String var2 = (String) null;
          ProxySocketConnectorFactory.createProxySocketConnector(-102, (byte) 6, (String) null);
        }
    }

    static {
    }
}
