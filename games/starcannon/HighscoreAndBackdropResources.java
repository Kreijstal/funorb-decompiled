/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreAndBackdropResources {
    static String field_c;
    private Sprite[] field_d;
    static IntrusiveDeque field_a;
    static int field_e;
    static String[] field_f;
    static BitmapFont field_b;
    static boolean field_g;

    final static Sprite[] createCenterOnlyFrameSprites(int param0, int param1) {
        Sprite[] var3 = null;
        Sprite[] var2 = null;
        Sprite[] var3Lifetime1;
        Sprite[] var2Lifetime1;
        if (param0 == 4477) {
          var3 = new Sprite[9];
          var2 = var3;
          var3[4] = SolidSpriteFactoryAndAppletState.createSolidSquareSprite(0, param1, 64);
          return var2;
        }
        field_g = false;
        var3Lifetime1 = new Sprite[9];
        var2Lifetime1 = var3Lifetime1;
        var3Lifetime1[4] = SolidSpriteFactoryAndAppletState.createSolidSquareSprite(0, param1, 64);
        return var2Lifetime1;
    }

    final static void drawPlayfieldGlow(int param0) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = StarCannon.field_A;
        int var1_int = SoftwareRasterizer.field_j;
        int var2 = SoftwareRasterizer.field_f;
        for (var3 = -1 + var2 * var1_int; var3 >= 0; var3--) {
          var4 = SoftwareRasterizer.field_a[var3];
          var5 = 0;
          if ((var4 & 8388608) == 8388608) {
            var5 = var5 | var4 & 8323072;
          }
          if ((var4 & 32768) == 32768) {
            var5 = var5 | var4 & 32512;
          }
          if ((128 & var4) == 128) {
            var5 = var5 | var4 & 127;
          }
          KeyboardAndBackdropState.field_a.field_B[var3] = var5 << 1;
        }
        RegistrationAgreementPane.field_A.bindAsRenderTarget();
        AccountSessionAndAchievementIconState.applyPlayfieldGlowBlur(3, KeyboardAndBackdropState.field_a.field_B, 3, 30603);
        DisplayNameSelectionPanel.field_y.setAsRasterTarget(33);
        if (param0 != 4) {
          return;
        }
        try {
          RegistrationAgreementPane.field_A.drawScaledAdditive(0, 0, 640, 480, RichTextLayout.field_u);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gi.A(" + param0 + ')');
        }
    }

    public static void clearHighscoreAndRenderReferences(int param0) {
        field_f = null;
        field_c = null;
        field_b = null;
        field_a = null;
        if (param0 != 640) {
          HighscoreAndBackdropResources.createCenterOnlyFrameSprites(-22, -65);
        }
    }

    HighscoreAndBackdropResources(Sprite[] param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "gi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawFrame(int param0, int param1, int param2, int param3, int param4) {
        int var6 = -49 % ((param2 - 30) / 40);
        IntrusiveDequeIterator.drawNineSliceFrame(param4, this.field_d, (byte) 43, param0, param1, param3);
    }

    static {
        field_f = new String[16];
        field_c = "Highscores";
        field_a = new IntrusiveDeque();
    }
}
