/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FloatingLevelText extends IntrusiveNode {
    private int field_m;
    private int field_k;
    private String field_o;
    static boolean field_p;
    private int field_j;
    private int field_l;
    static String[] field_n;

    public static void clearStaticReferences(int param0) {
        if (param0 != 31238) {
          FloatingLevelText.pollArchiveMasterIndex(-114);
          field_n = null;
          return;
        }
        field_n = null;
    }

    final void advanceFadeAndRise(byte param0) {
        if (param0 <= -77) {
          this.field_j = this.field_j - 2;
          this.field_m = this.field_m - this.field_l;
          if (this.field_j < 16) {
            this.unlink(0);
          }
          return;
        }
    }

    final static boolean pollArchiveMasterIndex(int param0) {
        if (param0 != -80) {
          return true;
        }
        return BufferedSocket.field_n.loadMasterIndex((byte) -74);
    }

    final void draw(int param0) {
        int var2 = 60 % ((param0 + 38) / 54);
        MeshVertexNormal.field_c.drawParagraphAlpha(this.field_o, -80 + this.field_k, this.field_m, 160, 1000, 16776960, -1, this.field_j, 1, 0, MeshVertexNormal.field_c.field_t + MeshVertexNormal.field_c.field_x);
    }

    FloatingLevelText(String param0, int param1, int param2, int param3) {
        try {
          this.field_m = param2;
          this.field_j = 255;
          this.field_k = param1;
          this.field_o = param0;
          this.field_l = param3;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "sb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_n = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    }
}
