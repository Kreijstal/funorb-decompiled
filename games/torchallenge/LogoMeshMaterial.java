/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoMeshMaterial {
    static String field_a;
    static int field_e;
    int field_b;
    static String field_c;
    static int field_d;

    final static void handleCountryListResponse(String param0, int param1) {
        try {
          if (param1 > -90) {
            field_d = 111;
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ti.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearRegistrationLabelReferences(boolean param0) {
        if (param0) {
          field_c = null;
          field_a = null;
          return;
        }
        String var2 = (String) null;
        LogoMeshMaterial.handleCountryListResponse((String) null, 103);
        field_c = null;
        field_a = null;
    }

    static {
        field_a = "Please send me news and updates (I can unsubscribe at any time)";
        field_c = "Cancel";
        field_d = 0;
    }
}
