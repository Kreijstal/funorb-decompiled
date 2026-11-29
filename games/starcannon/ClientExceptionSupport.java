/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientExceptionSupport {
    static IntrusiveDeque field_d;
    static String field_b;
    static int[] field_e;
    static int field_a;
    static int field_c;

    public static void resetStaticState(boolean param0) {
        field_e = null;
        if (param0) {
          field_c = -99;
          field_d = null;
          field_b = null;
          return;
        }
        field_d = null;
        field_b = null;
    }

    final static ClientException wrapClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (param0 instanceof ClientException) {
          var2 = (ClientException) ((Object) param0);
          var2.field_b = var2.field_b + ' ' + param1;
        } else {
          var2 = new ClientException(param0, param1);
        }
        return var2;
    }

    final static void resetReflectionCheckQueue(byte param0) {
        CharacterEncodingAndFrameState.field_a = new IntrusiveDeque();
        if (param0 != 38) {
          String var2 = (String) null;
          ClientExceptionSupport.wrapClientException((Throwable) null, (String) null);
        }
    }

    static {
        field_d = new IntrusiveDeque();
        field_c = 0;
    }
}
