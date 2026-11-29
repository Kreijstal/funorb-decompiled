/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveConnectionProgress {
    static byte[][] field_b;
    static int field_c;
    static String field_a;

    final static void sendArchiveFileKeyRequest(ArchiveFileKeyRequest param0, boolean param1, int param2) {
        IsaacPacketBuffer var3 = null;
        try {
          var3 = OutgoingPacketState.field_d;
          var3.writeCipheredOpcode(96, param2);
          if (!param1) {
            ArchiveFileKeyRequest var4 = (ArchiveFileKeyRequest) null;
            ArchiveConnectionProgress.sendArchiveFileKeyRequest((ArchiveFileKeyRequest) null, false, -95);
          }
          var3.writeByte(90, param0.field_k);
          var3.writeShort(param0.field_l, 61);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pd.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_b = (byte[][]) null;
        if (param0) {
          ArchiveFileKeyRequest var2 = (ArchiveFileKeyRequest) null;
          ArchiveConnectionProgress.sendArchiveFileKeyRequest((ArchiveFileKeyRequest) null, false, -84);
        }
    }

    static {
        field_b = new byte[250][];
        field_a = "Loading levels";
    }
}
