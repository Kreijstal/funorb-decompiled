/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class IndexedSpriteState {
    int field_d;
    static String field_i;
    int field_h;
    static int field_j;
    int field_f;
    int field_c;
    static int field_b;
    int field_k;
    int field_a;
    static LevelImpactEffect field_e;
    static int field_g;

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          IndexedSpriteState.clearStaticReferences(96);
          field_i = null;
          field_e = null;
          return;
        }
        field_i = null;
        field_e = null;
    }

    final static DefaultTextWidgetRenderer getDefaultLabelPainter(int param0) {
        if (null == MenuLabelResources.field_b) {
          MenuLabelResources.field_b = new DefaultTextWidgetRenderer(LoginCredentials.field_d, 20, 0, 0, 0, 11579568, -1, 0, 0, LoginCredentials.field_d.field_x, -1, 2147483647, true);
        }
        if (param0 == 2147483647) {
          return MenuLabelResources.field_b;
        }
        field_i = (String) null;
        return MenuLabelResources.field_b;
    }

    abstract void draw(int param0, int param1);

    abstract void drawAlpha(int param0, int param1, int param2);

    final static void drawHorizontalThreeSliceFrame(RgbSprite[] param0, int param1, int param2, int param3, int param4) {
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 == null ||
          param3 <= 0) {
          return;
        }
        if (param1 < 25) {
          return;
        }
        try {
          var5_int = param0[0].field_z;
          var6 = param0[2].field_z;
          var7 = param0[1].field_z;
          param0[0].draw(param2, param4);
          param0[2].draw(param3 + (param2 - var6), param4);
          SoftwareRasterizer.saveClip(GrowableIntArray.field_e);
          SoftwareRasterizer.intersectClip(var5_int + param2, param4, -var6 + param2 + param3, param4 + param0[1].field_C);
          var8 = var5_int + param2;
          var9 = param2 + (param3 - var6);
          for (param2 = var8; var9 > param2; param2 = param2 + var7) {
            param0[1].draw(param2, param4);
          }
          SoftwareRasterizer.restoreClip(GrowableIntArray.field_e);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "pe.EA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_i = "Level not reached";
        field_g = 64;
        field_b = -1;
    }
}
