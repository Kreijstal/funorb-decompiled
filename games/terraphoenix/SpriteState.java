/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    static long field_y;
    int field_t;
    int field_p;
    int field_v;
    int field_u;
    int field_q;
    static DraggableWidgetContainer field_w;
    static volatile long field_x;
    static char[] field_s;
    int field_r;

    private final void drawRotatedSpriteAt(byte param0, int param1, int param2, int param3, int param4) {
        int var6 = this.field_q << 3;
        int var7 = this.field_u << 3;
        param4 = (var6 & 15) + (param4 << 4);
        if (param0 == 88) {
          param1 = (var7 & 15) + (param1 << 4);
          this.rotateNearest(var6, var7, param4, param1, param2, param3);
          return;
        }
        this.field_v = -52;
        param1 = (var7 & 15) + (param1 << 4);
        this.rotateNearest(var6, var7, param4, param1, param2, param3);
    }

    final void drawRotatedAndScaledSprite(int param0, int param1, int param2, int param3, byte param4) {
        if (param4 == 21) {
          this.drawRotatedSpriteAt((byte) 88, param3, param0 << 8, param1 << 5, param2);
          return;
        }
        this.drawRotatedSpriteAt((byte) -117, -7, -108, 10, -112);
        this.drawRotatedSpriteAt((byte) 88, param3, param0 << 8, param1 << 5, param2);
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 > -47) {
          SpriteState.clearStaticReferences((byte) -67);
          field_w = null;
          field_s = null;
          return;
        }
        field_w = null;
        field_s = null;
    }

    abstract void rotateNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    SpriteState() {
    }

    static {
        field_x = 0L;
        field_s = new char[]{(char)8364, (char)0, (char)8218, (char)402, (char)8222, (char)8230, (char)8224, (char)8225, (char)710, (char)8240, (char)352, (char)8249, (char)338, (char)0, (char)381, (char)0, (char)0, (char)8216, (char)8217, (char)8220, (char)8221, (char)8226, (char)8211, (char)8212, (char)732, (char)8482, (char)353, (char)8250, (char)339, (char)0, (char)382, (char)376};
    }
}
