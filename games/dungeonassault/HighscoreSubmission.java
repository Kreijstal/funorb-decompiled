/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSubmission extends IntrusiveNode {
    int field_n;
    int field_r;
    static String field_j;
    int[] field_p;
    static RgbSprite field_o;
    static String field_q;
    int field_k;
    int field_s;
    int field_m;
    int field_i;
    int field_l;

    final static RgbSprite createLeftArrowSprite(int param0) {
        int var2 = 0;
        int var3 = DungeonAssault.field_K;
        int var2Lifetime1;
        if (param0 != 2) {
          return (RgbSprite) null;
        }
        RgbSprite var1 = new RgbSprite(11, 11);
        NormalMappedRenderTargetStack.pushColorRenderTarget(var1);
        for (var2 = 0; var2 < 6; var2++) {
          SoftwareRasterizer.drawVerticalLine(var2, -var2 + 5, 2 * var2 + 1, 65793);
        }
        for (var2Lifetime1 = 6; var2Lifetime1 < 11; var2Lifetime1++) {
          SoftwareRasterizer.drawVerticalLine(var2Lifetime1, 4, 3, 65793);
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        return var1;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_q = null;
        field_j = null;
        if (param0 != 1) {
          HighscoreSubmission.clearDeclaredStaticReferences(-32);
        }
        field_o = null;
    }

    private HighscoreSubmission() throws Throwable {
        throw new Error();
    }

    static {
        field_j = "The path between the nails on the floor of this room is difficult and treacherous. A misstep could cause severe injury.<br><br>Trapped raiders permanently lose 1 <%defence>. (If <%defence> reduced to 0, the raider dies)";
        field_q = "You have earned a total of <%0> Treasure";
    }
}
