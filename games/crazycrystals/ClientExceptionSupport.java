/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientExceptionSupport {
    static SpatialSoundEffect field_d;
    static int[] field_a;
    static String field_c;
    static String field_b;
    static PcmSample field_e;
    private static String field_z;

    public static void clearStaticReferences(int param0) {
        int var1 = -56 % ((param0 + 40) / 62);
        field_b = null;
        field_a = null;
        field_d = null;
        field_e = null;
        field_c = null;
    }

    final static ClientContextException wrapClientException(Throwable param0, String param1) {
        ClientContextException var2 = null;
        if (!(param0 instanceof ClientContextException)) {
          var2 = new ClientContextException(param0, param1);
        } else {
          var2 = (ClientContextException) ((Object) param0);
          var2.field_a = var2.field_a + ' ' + param1;
        }
        return var2;
    }

    static {
        field_z = "dn.A(";
        field_b = "Notice that it is safe to stand diagonally down from a rock that wants to roll.";
        field_a = new int[8192];
        field_c = "Quit to website";
    }
}
