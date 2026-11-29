/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SolidSpriteFactoryAndAppletState extends IntrusiveNode {
    static FullscreenNoticeType field_j;
    int field_h;
    int field_i;
    static Boolean field_g;
    static String field_k;
    static java.applet.Applet field_f;

    final static int getPendingRequestTickCount(int param0) {
        if (param0 > -15) {
          field_k = (String) null;
          return ScoreMilestoneState.field_g;
        }
        return ScoreMilestoneState.field_g;
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, int param2) {
        int var4 = 0;
        int var5 = StarCannon.field_A;
        Sprite var6 = new Sprite(param2, param2);
        Sprite var3 = var6;
        for (var4 = param0; var3.field_B.length > var4; var4++) {
          var6.field_B[var4] = param1;
        }
        return var3;
    }

    public static void clearAppletAndSpriteSupportReferences(int param0) {
        field_f = null;
        field_j = null;
        field_g = null;
        field_k = null;
        if (param0 >= -70) {
          SolidSpriteFactoryAndAppletState.createSolidSquareSprite(-48, -110, -128);
        }
    }

    final static Sprite[] createTwoTonePanelSprites(int param0, int param1, int param2, int param3, int param4) {
        Sprite[] var6 = new Sprite[9];
        Sprite[] var5 = var6;
        Sprite dupTemp$0 = SolidSpriteFactoryAndAppletState.createSolidSquareSprite(0, param1, param2);
        var6[6] = dupTemp$0;
        var5[3] = dupTemp$0;
        var5[2] = dupTemp$0;
        var5[1] = dupTemp$0;
        var5[0] = dupTemp$0;
        Sprite dupTemp$1 = SolidSpriteFactoryAndAppletState.createSolidSquareSprite(0, param3, param2);
        var6[8] = dupTemp$1;
        var5[7] = dupTemp$1;
        var5[5] = dupTemp$1;
        if (~param4 == param0) {
          return var5;
        }
        var6[4] = SolidSpriteFactoryAndAppletState.createSolidSquareSprite(0, param4, 64);
        return var5;
    }

    private SolidSpriteFactoryAndAppletState() throws Throwable {
        throw new Error();
    }

    static {
        field_j = new FullscreenNoticeType();
        field_k = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
