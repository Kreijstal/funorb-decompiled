/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginDialogState {
    static IndexedSprite[] field_a;
    static boolean field_c;
    static LoginPanel field_e;
    static int field_g;
    static String field_f;
    static String field_h;
    static String field_d;
    static int field_b;

    final static RgbSprite createUpArrowSprite(int param0, int param1, int param2, int param3, int param4) {
        int var9 = 0;
        int var8 = 0;
        int var10 = DungeonAssault.field_K;
        int var5 = -1 + 2 * param3;
        int var6 = param3 + param2;
        RgbSprite var7 = new RgbSprite(var5, var6);
        int var8Lifetime1;
        NormalMappedRenderTargetStack.pushColorRenderTarget(var7);
        for (var8 = 0; var8 < param3; var8++) {
          SoftwareRasterizer.drawHorizontalLine(-1 + (param3 - var8), var8, 1 + 2 * var8, param4);
        }
        var8Lifetime1 = -param0 + var5 >> 1;
        if (param1 != 1) {
          return (RgbSprite) null;
        }
        for (var9 = 0; param2 > var9; var9++) {
          SoftwareRasterizer.drawHorizontalLine(var8Lifetime1, param3 + var9, param0, param4);
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var7;
    }

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        if (param0 < 95) {
          field_e = (LoginPanel) null;
        }
        field_f = null;
        field_d = null;
        field_e = null;
        field_a = null;
    }

    static {
        field_h = "Waiting for sound effects";
        field_f = "Monsters";
        field_c = true;
        field_d = "Menu";
    }
}
