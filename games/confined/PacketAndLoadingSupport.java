/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PacketAndLoadingSupport {
    static int field_e;
    static int[] field_f;
    static String field_a;
    static String[] field_d;
    static MouseWheelInput field_c;
    static boolean field_g;
    static String field_b;

    final static boolean pollLengthPrefixedAccountPacket(int param0) {
        int var1 = 0;
        int var1Lifetime1;
        if (EncodedNameLoginCredentials.field_i == -1) {
          if (!ProgressDialog.pollIncomingBytes(1, (byte) -78)) {
            return false;
          }
          EncodedNameLoginCredentials.field_i = QuickChatParameterType.field_c.readUnsignedByte(32);
          QuickChatParameterType.field_c.position = 0;
        }
        if (EncodedNameLoginCredentials.field_i != -2) {
          var1 = -122 / ((param0 + 9) / 57);
          return ProgressDialog.pollIncomingBytes(EncodedNameLoginCredentials.field_i, (byte) 43);
        }
        if (ProgressDialog.pollIncomingBytes(2, (byte) -111)) {
          EncodedNameLoginCredentials.field_i = QuickChatParameterType.field_c.readUnsignedShort((byte) 25);
          QuickChatParameterType.field_c.position = 0;
          var1Lifetime1 = -122 / ((param0 + 9) / 57);
          return ProgressDialog.pollIncomingBytes(EncodedNameLoginCredentials.field_i, (byte) 43);
        }
        return false;
    }

    final static void setLoadingStatus(String param0, int param1, float param2) {
        try {
          ProxySocketConnector.field_h = param2;
          AccountDiagnosticsAndInterfaceResources.field_b = param0;
          if (param1 != 10265) {
            field_d = (String[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "jc.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        field_f = null;
        field_a = null;
        field_c = null;
        field_b = null;
        if (param0 != -92) {
          field_a = (String) null;
        }
    }

    static {
        field_a = "Data server full or too many connections from your address. Please try again in a few minutes.";
        field_f = new int[]{0, 0, 0, -65536, 0, 0, 0, 65536, 0, 0, 0, -65536};
        field_b = "You have 1 unread message!";
    }
}
