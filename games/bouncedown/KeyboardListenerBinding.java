/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardListenerBinding {
    static NineSliceSprite field_a;

    final static void detachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(GzipDecompressor.field_c);
          param1.removeFocusListener(GzipDecompressor.field_c);
          ProgressDialog.field_R = param0;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "le.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != 90) {
          field_a = (NineSliceSprite) null;
        }
    }

    static {
    }
}
