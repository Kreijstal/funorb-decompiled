/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextHotspotBounds extends IntrusiveNode {
    int field_n;
    int field_p;
    static AccountConnectionPhase field_o;
    int field_q;
    int field_j;
    TextHotspotBounds field_k;
    int field_m;
    static PcmStreamMixer field_l;

    public static void clearStaticReferences(byte param0) {
        field_o = null;
        field_l = null;
        if (param0 < 55) {
          field_o = (AccountConnectionPhase) null;
        }
    }

    final static Sprite[] buildDecodedRgbOrArgbSprites(boolean param0) {
        int var6_int = 0;
        int var7 = 0;
        Sprite[] var1;
        int var2;
        int var3;
        int[] var6;
        int var8;
        int[] var9;
        int[] var13;
        int[] var16;
        byte[] var20;
        int[] var21;
        byte[] var22;
        var8 = Torquing.field_u;
        var1 = new Sprite[TriangleShadowMask.field_g];
        var2 = 0;
        if (!param0) {
          TextHotspotBounds.setBenefitsAnimationTiming(-48, -115);
        }
        while (TriangleShadowMask.field_g > var2) {
          var3 = PasswordValidator.field_o[var2] * MenuScreenState.field_b[var2];
          var20 = SpriteAlphaBuffers.field_b[var2];
          if (!AppletHostSupport.field_e[var2]) {
            var9 = new int[var3];
            var21 = var9;
            for (var6_int = 0; var6_int < var3; var6_int++) {
              var9[var6_int] = SelectiveColorScaleTextureOperation.field_y[FixedPointTrigSupport.bitwiseAnd((int) var20[var6_int], 255)];
            }
            var1[var2] = new Sprite(GuestPlayConfirmationForm.field_E, NineSliceSpriteSupport.field_d, PacketBuffer.field_o[var2], LabeledWidgetContainer.field_G[var2], MenuScreenState.field_b[var2], PasswordValidator.field_o[var2], var21);
          } else {
            var22 = AlphaWidgetContainer.field_G[var2];
            var16 = new int[var3];
            var13 = var16;
            var6 = var13;
            for (var7 = 0; var7 < var3; var7++) {
              var6[var7] = UiWidget.intOr(FixedPointTrigSupport.bitwiseAnd((int) var22[var7], 255) << 24, SelectiveColorScaleTextureOperation.field_y[FixedPointTrigSupport.bitwiseAnd((int) var20[var7], 255)]);
            }
            var1[var2] = (Sprite) ((Object) new ArgbSprite(GuestPlayConfirmationForm.field_E, NineSliceSpriteSupport.field_d, PacketBuffer.field_o[var2], LabeledWidgetContainer.field_G[var2], MenuScreenState.field_b[var2], PasswordValidator.field_o[var2], var16));
          }
          var2++;
        }
        TileTextureOperation.clearDecodedSpriteData(0);
        return var1;
    }

    TextHotspotBounds(int param0, int param1, int param2, int param3, int param4) {
        this.field_n = param4;
        this.field_p = param2;
        this.field_m = param1;
        this.field_j = param0;
        this.field_q = param3;
    }

    final static void setBenefitsAnimationTiming(int param0, int param1) {
        CachedTextureProvider.field_k = (param0 << 16) / 150;
        if (param1 > -123) {
          return;
        }
        CachedTextureProvider.field_q = param0 * 400 / 150;
        CachedTextureProvider.field_j = param0 * 100 / 150;
    }

    static {
        field_o = new AccountConnectionPhase();
    }
}
