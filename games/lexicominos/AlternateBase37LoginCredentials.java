/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateBase37LoginCredentials extends Base37LoginCredentials {
    static int[] field_k;
    static String field_l;
    static boolean field_m;
    static int field_o;
    static DualLinkHashTable field_n;

    public static void clearDeclaredStaticReferences(boolean param0) {
        if (param0) {
          AlternateBase37LoginCredentials.clearDeclaredStaticReferences(false);
          field_l = null;
          field_n = null;
          field_k = null;
          return;
        }
        field_l = null;
        field_n = null;
        field_k = null;
    }

    AlternateBase37LoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final LoginCredentialKind getCredentialKind(byte param0) {
        if (param0 != 45) {
          AlternateBase37LoginCredentials.clearDeclaredStaticReferences(true);
          return LabeledWidgetContainer.field_L;
        }
        return LabeledWidgetContainer.field_L;
    }

    static {
        field_k = new int[8192];
        field_l = "Accept";
    }
}
