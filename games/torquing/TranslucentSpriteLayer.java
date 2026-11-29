/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TranslucentSpriteLayer extends MenuLayer {
    static Sprite[] field_g;
    int field_c;
    static int field_h;
    static String field_m;
    int field_d;
    static FullscreenFocusCanvas field_i;
    static String field_j;
    private int field_l;
    static BitmapFont field_e;
    private IndexedSprite field_k;
    static double[][] field_f;

    final void drawTranslucentSprite(boolean param0, int param1, int param2) {
        int var10 = 0;
        int var10Lifetime1;
        int var10Lifetime2;
        param1 = param1 + (this.field_k.field_a + this.field_c);
        param2 = param2 + (this.field_d + this.field_k.field_g);
        int var4 = param2 * SoftwareRasterizer.field_j + param1;
        if (param0) {
          this.drawLayer(97);
        }
        int var5 = 0;
        int var6 = this.field_k.field_d;
        int var7 = this.field_k.field_c;
        int var8 = -var7 + SoftwareRasterizer.field_j;
        if (!(param2 >= SoftwareRasterizer.field_c)) {
          var10 = -param2 + SoftwareRasterizer.field_c;
          var4 = var4 + SoftwareRasterizer.field_j * var10;
          var6 = var6 - var10;
          param2 = SoftwareRasterizer.field_c;
          var5 = var5 + var10 * var7;
        }
        int var9 = 0;
        if (SoftwareRasterizer.field_k > param1) {
          var10Lifetime1 = SoftwareRasterizer.field_k - param1;
          var5 = var5 + var10Lifetime1;
          var9 = var9 + var10Lifetime1;
          var4 = var4 + var10Lifetime1;
          var8 = var8 + var10Lifetime1;
          param1 = SoftwareRasterizer.field_k;
          var7 = var7 - var10Lifetime1;
        }
        if (SoftwareRasterizer.field_h < var6 + param2) {
          var6 = var6 - (-SoftwareRasterizer.field_h + (var6 + param2));
        }
        if (!(SoftwareRasterizer.field_a >= var7 + param1)) {
          var10Lifetime2 = -SoftwareRasterizer.field_a + param1 + var7;
          var7 = var7 - var10Lifetime2;
          var8 = var8 + var10Lifetime2;
          var9 = var9 + var10Lifetime2;
        }
        if (0 >= var7) {
          return;
        }
        if (var6 > 0) {
          NormalMapTextureOperation.drawPaletteMaskFade(0, var5, this.field_k.field_l, var6, this.field_l, var8, SoftwareRasterizer.field_e, (byte) 29, var9, var4, var7, this.field_k.field_k);
          return;
        }
    }

    final void drawLayer(int param0) {
        if (param0 != 6) {
          field_j = (String) null;
          this.drawTranslucentSprite(false, 0, 0);
          return;
        }
        this.drawTranslucentSprite(false, 0, 0);
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_e = null;
        field_i = null;
        field_j = null;
        if (param0 != 12949) {
          return;
        }
        field_m = null;
        field_f = (double[][]) null;
    }

    TranslucentSpriteLayer(IndexedSprite param0, int param1, int param2, int param3) {
        try {
          this.field_l = param3;
          this.field_k = param0;
          this.field_c = param1;
          this.field_d = param2;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "dg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    static {
        field_h = 50;
        field_j = "Cancel";
        field_f = new double[8][3];
    }
}
