/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static RotationQuaternion field_a;

    abstract void writeToLoginBuffer(PacketBuffer param0, byte param1);

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 != -120) {
          java.applet.Applet var2 = (java.applet.Applet) null;
          LoginCredentials.clearSessionCookieAndReload((java.applet.Applet) null, (byte) 102);
        }
    }

    final static void clearSessionCookieAndReload(java.applet.Applet param0, byte param1) {
        try {
          if (param1 != 108) {
            field_a = (RotationQuaternion) null;
          }
          ContactCandidateSupport.writeAppletSessionCookie("", true, param0);
          LoginCredentialKind.reloadAppletPage(25530, param0);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "bc.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    abstract LoginCredentialKind getCredentialKind(boolean param0);

    static {
        field_a = new RotationQuaternion();
    }
}
