/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiNoteMask extends IntrusiveNode {
    byte[] field_l;
    static RawPcmStream field_i;
    static int field_k;
    static String field_j;

    final static void drawClippedSpriteFrame(int param0, int param1, int param2, int param3) {
        SoftwareRasterizer.saveClip(TriangleMesh.field_R);
        int var4 = param2;
        int var5 = param0;
        SoftwareRasterizer.setClip(var4, var5, 16 + var4, var5 + 16);
        TerrainBackdropSprites.field_a[param3].drawOpaque(0, param1);
        SoftwareRasterizer.restoreClip(TriangleMesh.field_R);
    }

    MidiNoteMask(byte[] param0) {
        try {
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "oj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_i = null;
        if (param0 < 49) {
          return;
        }
        field_j = null;
    }

    static {
        field_k = 2;
        field_j = "Once you have saved enough fleas, a button will appear allowing you to go on to the next level. If you want to, you can stay on your current level and try to save more fleas for bonus points!";
    }
}
