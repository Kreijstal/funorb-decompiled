/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactRosterEntry extends InheritedWidgetStyle {
    int field_kb;
    static ResourceArchive field_mb;
    String field_ob;
    String field_jb;
    static IntrusiveDeque field_nb;
    static boolean field_ib;
    static String field_lb;

    ContactRosterEntry() {
        super(0L, (InheritedWidgetStyle) null);
    }

    final static void setAppletStartupMarker(java.applet.Applet param0, byte param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          FloatingLevelText.field_p = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          ChecksummedPayloadRequest.writeAppletCookie((byte) 81, param0, var3, var4, var2);
          int var6 = 114 % ((param1 - 66) / 33);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "ae.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_lb = null;
        field_mb = null;
        if (param0 != 112) {
          field_lb = (String) null;
          field_nb = null;
          return;
        }
        field_nb = null;
    }

    static {
        field_nb = new IntrusiveDeque();
        field_lb = "ALL";
    }
}
