/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RasterClipSnapshot {
    static PcmSample field_a;
    private int field_g;
    private int field_f;
    private int field_c;
    private int field_b;
    static long field_d;
    static int field_e;

    final static IndexedSprite[] createDecodedIndexedSpriteFrames(int param0) {
        int var2 = 0;
        int var3 = CrazyCrystals.field_B;
        IndexedSprite[] var1 = new IndexedSprite[LoginCredentials.field_a];
        for (var2 = 0; var2 < LoginCredentials.field_a; var2++) {
          var1[var2] = new IndexedSprite(SecondaryIntrusiveDeque.field_c, CloneableTileOverlay.field_o, PlayerExplosionAnimation.field_k[var2], MouseWheelInput.field_a[var2], PlayerExplosionAnimation.field_l[var2], SessionMenuAndScoreState.field_c[var2], DecodedSpritePixels.field_c[var2], BouncyBall.field_z);
        }
        if (param0 >= -44) {
          RasterClipSnapshot.clearStaticReferences(97);
        }
        TextLinkRenderer.clearDecodedSpriteData(2188450);
        return var1;
    }

    final static void showLoginFormInAccountDialog(byte param0) {
        if (!NameCheckAndPixelEffects.field_d) {
          throw new IllegalStateException();
        }
        if (null != SectorCacheStore.field_a) {
          SectorCacheStore.field_a.closeDialog((byte) -99);
        }
        String var1 = AccountLoginText.getPrefilledLoginName((byte) 104);
        GameConnectionStage.field_b = new LoginPanel(var1, (String) null, true, false, false);
        LastCrystalBonus.field_g.showDialog(-3264, MouseWheelInput.field_d);
        if (param0 != -12) {
          field_d = -98L;
        }
        MouseWheelInput.field_d.replaceContent((UiWidget) (GameConnectionStage.field_b), (byte) -50);
        MouseWheelInput.field_d.finishResize(param0 + 11);
    }

    final void restoreClip(byte param0) {
        SoftwareRasterizer.setClip(this.field_c, this.field_g, this.field_f, this.field_b);
        if (param0 >= -2) {
          RasterClipSnapshot.showLoginFormInAccountDialog((byte) -27);
        }
    }

    final static void drawClippedAdditiveSpriteHighlight(int param0, int param1, RgbSprite param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var9_int = 0;
        int var10 = 0;
        int var11 = 0;
        int var9_intLifetime1;
        int var10Lifetime1;
        try {
          var9_int = param3 + param2.field_v + (param0 - param8);
          var10 = param2.field_v + (param3 + param0) + param6;
          var11 = (param2.field_u >> 1) + (param1 + param2.field_t);
          SoftwareRasterizer.intersectClip(var9_int, 0, var10, var11 + param5);
          param2.drawAdditive(param3 - 1, -1 + param1, param7);
          param2.drawAdditive(-1 + param3, 1 + param1, param7);
          SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
          SoftwareRasterizer.intersectClip(1 + var9_int, 0, var10 + 1, param5 + var11);
          param2.drawAdditive(param3 + 1, -1 + param1, param7);
          param2.drawAdditive(param3 + 1, 1 + param1, param7);
          SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
          var10Lifetime1 = param3 + param2.field_l + param2.field_v - (param0 + param8);
          var9_intLifetime1 = -param0 + param2.field_l + (param2.field_v + param3 - param6);
          SoftwareRasterizer.intersectClip(var9_intLifetime1, -param5 + var11, var10Lifetime1, 480);
          param2.drawAdditive(param3 - 1, -1 + param1, param7);
          param2.drawAdditive(param3 - 1, param1 + 1, param7);
          SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
          SoftwareRasterizer.intersectClip(1 + var9_intLifetime1, var11 - param5, 1 + var10Lifetime1, param4);
          param2.drawAdditive(param3 + 1, param1 - 1, param7);
          param2.drawAdditive(param3 + 1, param1 + 1, param7);
          SoftwareRasterizer.restoreClip(SpriteGeometry.field_m);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wm.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    RasterClipSnapshot(int param0, int param1, int param2, int param3) {
        this.field_g = param1;
        this.field_f = param2;
        this.field_c = param0;
        this.field_b = param3;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -1) {
          RasterClipSnapshot.clearStaticReferences(-12);
        }
    }

    static {
        field_e = 0;
    }
}
