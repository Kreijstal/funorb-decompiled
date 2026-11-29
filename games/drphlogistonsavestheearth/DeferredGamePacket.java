/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DeferredGamePacket extends IntrusiveNode {
    static int field_i;
    static String field_h;
    static IndexedSprite[] field_m;
    int field_n;
    long field_k;
    static String field_l;
    byte[] field_j;

    final static void setMusicVolume(int param0, int param1) {
        SecondaryNodeDequeIterator.field_b = param1;
        StartupPresentation.field_a.setMidiMasterVolume(param1 * 128 / param0, (byte) -13);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 == 80) {
          field_m = null;
          field_h = null;
          field_l = null;
          return;
        }
        field_m = (IndexedSprite[]) null;
        field_m = null;
        field_h = null;
        field_l = null;
    }

    DeferredGamePacket(long param0, int param1, byte[] param2) {
        try {
          this.field_k = param0;
          this.field_j = param2;
          this.field_n = param1;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "wk.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_h = "Accept";
        field_l = "As you are under 13, we won't save your email address on our systems. Your email address will still be used to log in, but you won't recieve any emails from Jagex. For more information, please check the relevant parts of our <%0><hotspot=0>Terms and Conditions</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
