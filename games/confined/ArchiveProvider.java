/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static int field_b;
    static RememberedLoginMethod field_f;
    static PcmSample[] field_c;
    static String[] field_e;
    static MeshData field_a;
    static String field_d;
    static int field_g;

    final static void ignoreCountryListResponse(int param0, String param1) {
        try {
          if (param0 != 13) {
            ArchiveProvider.clearStaticReferences(-71);
          }
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "tk.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    abstract ArchiveIndex loadIndex(byte param0);

    abstract int getGroupRequestProgressPercent(int param0, boolean param1);

    abstract byte[] takeGroupData(int param0, int param1);

    final static void drawAccountDialogBackdrop(byte param0, boolean param1) {
        ByteArrayPoolSupport.drawAccountDialogBackdrop(param1, true, true);
        if (param0 >= -89) {
          field_e = (String[]) null;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_d = null;
        field_f = null;
        field_e = null;
        if (param0 != 15866) {
          field_a = (MeshData) null;
        }
    }

    static {
        field_b = 0;
        field_f = new RememberedLoginMethod("");
        field_c = new PcmSample[13];
        field_d = "Level";
        field_g = 0;
    }
}
