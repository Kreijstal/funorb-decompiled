/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeFoodListTile extends UiComponent {
    static String field_zb;
    private int field_wb;
    int field_Cb;
    static IndexedSprite field_vb;
    private String field_xb;
    private String field_Bb;
    private Sprite field_Ab;
    static boolean field_yb;

    final static String buildCharacterFilledString(int param0, int param1, char param2) {
        int var4 = 0;
        int var5 = BachelorFridge.field_y;
        char[] var6 = new char[param0];
        char[] var3 = var6;
        if (param1 != 83) {
          field_vb = (IndexedSprite) null;
        }
        for (var4 = 0; var4 < param0; var4++) {
          var6[var4] = param2;
        }
        return new String(var6);
    }

    public static void releaseStatics(byte param0) {
        field_vb = null;
        if (param0 < 9) {
          FridgeFoodListTile.buildCharacterFilledString(127, 25, 'ﾍ');
        }
        field_zb = null;
    }

    FridgeFoodListTile(Sprite param0, int param1, String param2, int param3) {
        try {
          this.field_Bb = param2;
          this.field_p = 102;
          this.field_wb = param3;
          this.field_sb = 402;
          this.field_Ab = param0;
          this.field_Cb = param1;
          this.field_xb = FoodDefinitionTableState.field_h[this.field_Cb].field_c;
          this.field_v = this.buildFoodListTilePreview(true);
          this.addChildComponent(-1, new UiComponent("buy", (UiComponent) null, 294, 70, 80, 20, BacteriumVerticalSlideAnimation.field_l));
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "uu.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    private final Sprite buildFoodListTilePreview(boolean param0) {
        Sprite var4 = new Sprite(400, 102);
        var4.bindAsRenderTarget();
        SoftwareRasterizer.fillRectangle(0, 0, 400, 102, 16777215);
        SoftwareRasterizer.drawHorizontalLine(0, 0, 380, 8698113);
        SoftwareRasterizer.drawHorizontalLine(0, 1, 380, 8698113);
        SoftwareRasterizer.drawHorizontalLine(0, 100, 380, 8698113);
        SoftwareRasterizer.drawHorizontalLine(0, 101, 380, 8698113);
        SoftwareRasterizer.fillRectangle(15, 16, 62, 56, 16768634);
        this.field_Ab.draw(18, 10);
        SoftwareRasterizer.fillRectangle(86, 10, 288, 24, 16700507);
        TileCaptureFlash.field_g.drawText(this.field_Bb, 102, 26, 11796224, -1);
        WidgetWrapper.field_z.drawText(this.field_Bb, 102, 26, 65793, -1);
        MidiNoteMask.field_g.drawParagraph(this.field_xb, 102, 36, 240, 70, 8553090, -1, 0, 0, 14);
        String var3 = FridgeRoutePlanner.substituteIndexedPlaceholders(param0, new String[]{EmailFieldCaptureState.formatLocalizedFixedPointNumber((byte) 124, 2, (long)this.field_wb, SetMoveSlotCooldownEffect.field_k, param0)}, TimedAreaAttackAnimation.field_u);
        TileCaptureFlash.field_g.drawCentred(var3, 43, 86, 16699649, -1);
        WidgetWrapper.field_z.drawCentred(var3, 43, 86, 65793, -1);
        SoftwareRasterizer.fillRoundedRectangle(294, 70, 80, 20, 9, 8698113);
        TileCaptureFlash.field_g.drawCentred(BacteriumVerticalSlideAnimation.field_l, 334, 84, 16777215, -1);
        WidgetWrapper.field_z.drawCentred(BacteriumVerticalSlideAnimation.field_l, 334, 84, 16204, -1);
        if (ProxySocketConnector.field_f <= 0 &&
          !FoodDefinitionTableState.field_h[this.field_Cb].field_e) {
          TileCaptureFlash.field_g.drawRightAligned(ActiveBattleScreenState.field_b, 288, 92, 16736256, -1);
        }
        SoftwareRasterizer.drawRectangleBorder(8, 10, 75, 83, 2, 16694784);
        ProgressDialog.field_U.setAsRasterTarget((byte) -27);
        return var4;
    }

    static {
        field_zb = "The actions have now changed to its attack abilities. Click one of these to activate it and then choose one of the yellow squares to direct your attack there, the red squares shows those your attack will affect.";
    }
}
