/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static int field_b;
    static String field_d;
    static IntrusiveDeque field_c;
    static String field_a;

    abstract ArchiveIndex loadIndex(byte param0);

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -7672) {
          ArchiveProvider.clearStaticReferences(119);
          field_d = null;
          field_c = null;
          return;
        }
        field_d = null;
        field_c = null;
    }

    abstract byte[] takeGroupData(int param0, int param1);

    abstract int getGroupRequestProgressPercent(byte param0, int param1);

    final static void pushSpriteRasterTarget(Sprite param0, int param1) {
        try {
          CheckboxWidget.pushRasterTarget((byte) 126);
          SoftwareRasterizer.setRasterBuffer(param0.field_D, param0.field_x, param0.field_A);
          if (param1 < 124) {
            ArchiveProvider.clearStaticReferences(-15);
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "vb.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_d = "Create a free account to start using this feature";
        field_c = new IntrusiveDeque();
        field_a = "Connection lost - attempting to reconnect";
    }
}
