/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextureLine extends TextureShape {
    private int field_h;
    static String field_j;
    static int[] field_g;
    private int field_l;
    static int[] field_i;
    private int field_m;
    private int field_k;

    final void drawFillOnly(int param0, int param1, int param2) {
        int var4 = -54 % ((14 - param1) / 62);
    }

    final void drawFillAndStroke(byte param0, int param1, int param2) {
        if (param0 > -70) {
          field_j = (String) null;
        }
    }

    final static int clampVerticalPanelPosition(int param0, int param1, byte param2, int param3) {
        if (!(param1 + (param3 + param0) > SoftwareRasterizer.field_c)) {
          return param3 + param1;
        }
        if (param2 < 95) {
          return 24;
        }
        if (0 > param1 - param0) {
          return -param0 + SoftwareRasterizer.field_c;
        }
        return param1 - param0;
    }

    final void drawStrokeOnly(int param0, int param1, int param2) {
        int var4 = this.field_k * param0 >> 12;
        int var5 = this.field_l * param0 >> 12;
        int var6 = param2 * this.field_h >> 12;
        int var7 = param2 * this.field_m >> 12;
        LobbyActionMenu.drawClippedLine(var7, this.field_f, param1 ^ param1, var5, var4, var6);
    }

    public static void clearTextureLineSharedAssets(int param0) {
        field_i = null;
        field_j = null;
        if (param0 == -20804) {
          field_g = null;
          return;
        }
        TextureLine.clampVerticalPanelPosition(56, 107, (byte) -3, 87);
        field_g = null;
    }

    TextureLine(int param0, int param1, int param2, int param3, int param4, int param5) {
        super(-1, param4, param5);
        this.field_m = param3;
        this.field_l = param2;
        this.field_k = param0;
        this.field_h = param1;
    }

    final static void initializeRootInterfaceAndLoginDialog(byte param0) {
        RemoveDefeatedCreatureEffect.field_i = ChangeHealthAndStatusEffect.getDefaultAccountWidgetStyle(5);
        if (param0 != 113) {
          return;
        }
        DirectionalCreatureSpriteReveal.field_m = new ModalDialogHost();
        FlySpecial.showLoginDialogWithOptions(true, true, (byte) -107);
    }

    static {
        field_j = "You are not currently logged in to the game.";
        field_i = TextLayout.createEightWordStateArray((byte) 109);
    }
}
