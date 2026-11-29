/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    long secondaryKey;
    DualLinkNode secondaryNext;
    static RgbSprite field_r;
    private static int[] field_o;
    static BitmapFont field_i;
    static int[] field_j;
    static int[] field_s;
    private static int[] field_k;
    static int[] field_l;
    static String field_q;
    static int field_m;
    static int[] field_h;
    DualLinkNode secondaryPrevious;

    final static RgbSprite[] buildSolidCenterFillFrame(byte param0, int param1) {
        if (param0 != 121) {
          field_s = (int[]) null;
        }
        RgbSprite[] var3 = new RgbSprite[9];
        RgbSprite[] var2 = var3;
        var3[4] = TextLineMetrics.createSolidSquareSprite(64, (byte) -93, param1);
        return var2;
    }

    final static IndexedSprite buildFirstDecodedIndexedSprite(int param0) {
        IndexedSprite var1 = new IndexedSprite(ClientInterfaceState.field_b, RegistrationAgreementPane.field_K, ArchiveIndex.field_i[0], EmailValidationError.field_b[0], LevelProjectile.field_o[0], RichTextWidget.field_J[0], AccountCredentialValue.field_e[0], MouseInput.field_a);
        Bzip2State.clearDecodedSpriteWorkspace((byte) -21);
        if (param0 != 7786) {
          return (IndexedSprite) null;
        }
        return var1;
    }

    final void unlinkSecondary(int obfuscationGuard) {
        if (this.secondaryPrevious == null) {
          return;
        }
        this.secondaryPrevious.secondaryNext = this.secondaryNext;
        this.secondaryNext.secondaryPrevious = this.secondaryPrevious;
        this.secondaryNext = null;
        if (obfuscationGuard != 64) {
          field_o = (int[]) null;
        }
        this.secondaryPrevious = null;
    }

    public static void clearSharedWidgetResources(int param0) {
        field_s = null;
        field_o = null;
        if (param0 != -24338) {
          DualLinkNode.buildSolidCenterFillFrame((byte) -37, -122);
        }
        field_l = null;
        field_q = null;
        field_j = null;
        field_k = null;
        field_i = null;
        field_h = null;
        field_r = null;
    }

    protected DualLinkNode() {
    }

    static {
        int var0 = 0;
        int var0Lifetime1;
        int var0Lifetime2;
        field_o = new int[256];
        field_j = new int[256];
        field_s = new int[]{24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 24, 12, 12, 24, 1, 24, 124, 12, 12, 24, 24, 99, 24};
        field_k = new int[256];
        field_l = new int[256];
        for (var0 = 0; var0 < 256; var0++) {
          field_j[var0] = 65793 * var0;
          field_k[var0] = 1 * var0;
          field_l[var0] = var0 * 65537;
        }
        for (var0Lifetime1 = 0; var0Lifetime1 < 128; var0Lifetime1++) {
          field_o[var0Lifetime1] = 131072 * var0Lifetime1;
        }
        for (var0Lifetime2 = 128; var0Lifetime2 < 256; var0Lifetime2++) {
          field_o[var0Lifetime2] = GameAppletShell.intOr(512 * (-128 + var0Lifetime2), 16711680);
        }
        field_m = 0;
        field_q = "Skip";
        field_h = new int[128];
    }
}
