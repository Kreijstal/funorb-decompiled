/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScriptFontResources {
    static BinaryBitmapFont field_b;
    static NineSliceFrame field_a;
    static boolean[] field_c;

    final static void handleCountryListResponse(String param0, boolean param1) {
        try {
          if (!param1) {
            field_a = (NineSliceFrame) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "cb.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 < 79) {
          return;
        }
        field_c = null;
        field_b = null;
    }

    static {
    }
}
