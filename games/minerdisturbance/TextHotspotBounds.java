/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    static Sprite[] field_x;
    static String field_t;
    int field_n;
    int field_s;
    int field_p;
    TextHotspotBounds field_v;
    static MouseInputHandler field_y;
    static boolean field_q;
    int field_o;
    static int field_r;
    static int field_w;
    int field_u;

    final static ResourceArchive openCachedResourceArchive(int param0, int param1) {
        if (param0 != 1) {
          return (ResourceArchive) null;
        }
        return DefaultTextWidgetRenderer.createCachedResourceArchive(74, param1, false, false, true, 1);
    }

    final static int floorDivideByPositiveInt(boolean param0, int param1, int param2) {
        int var3 = 0;
        int var3Lifetime1;
        if (!param0) {
          var3 = param1 >>> 31;
          return -var3 + (var3 + param1) / param2;
        }
        TextHotspotBounds.clearDeclaredStaticReferences(-94);
        var3Lifetime1 = param1 >>> 31;
        return -var3Lifetime1 + (var3Lifetime1 + param1) / param2;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_x = null;
        if (param0 != 0) {
          return;
        }
        field_y = null;
        field_t = null;
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_n = param0;
        this.field_u = param2;
        this.field_p = param3;
        this.field_s = param1;
        this.field_o = param4;
    }

    static {
        field_t = "Torch: Illuminates the caves and shafts around you.";
        field_q = false;
        field_r = 0;
        field_y = new MouseInputHandler();
        field_w = 33;
    }
}
