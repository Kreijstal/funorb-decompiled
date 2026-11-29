/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    int field_x;
    static int field_v;
    int field_B;
    int field_C;
    static int field_z;
    int field_u;
    int field_y;
    int field_A;
    static String field_w;

    final void drawScaledRotatedSprite(int param0, int param1, int param2, int param3, int param4) {
        this.drawTransformedSpriteAt(-76, param3, param0 << 5, param1 << 8, param2);
        if (param4 != -1271909436) {
          this.drawScaledRotatedSprite(-8, 64, 41, -87, -94);
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_w = null;
    }

    final void drawTransformedSpriteAt(int param0, int param1, int param2, int param3, int param4) {
        int var6 = this.field_x << 3;
        int var7 = this.field_A << 3;
        param1 = (15 & var6) + (param1 << 4);
        param4 = (15 & var7) + (param4 << 4);
        if (param0 <= -68) {
          this.rotateNearest(var6, var7, param1, param4, param3, param2);
          return;
        }
        this.field_B = -126;
        this.rotateNearest(var6, var7, param1, param4, param3, param2);
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    abstract void rotateNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    SpriteState() {
    }

    static {
        field_v = 50;
        field_w = "Player names can be up to 12 letters, numbers and underscores";
    }
}
