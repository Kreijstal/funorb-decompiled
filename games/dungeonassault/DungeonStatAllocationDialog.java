/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonStatAllocationDialog extends DungeonModalDialog {
    private MultiStateSpriteButton field_m;
    private String field_p;
    private MultiStateSpriteButton field_r;
    boolean field_s;
    private int field_q;
    static int field_t;
    int field_o;
    int field_n;

    DungeonStatAllocationDialog(String param0, int param1, int param2, int param3) {
        super(300, 174);
        try {
          this.field_o = param3;
          this.field_p = param0;
          this.field_n = param1;
          this.field_q = param2;
          this.field_m = ValidationStatusWidget.createLabeledMenuButton((-ClientSocialListSupport.field_i.field_y + this.field_a >> 1) + this.field_k, -(2 * ClientSocialListSupport.field_i.field_v) + (this.field_i + this.field_j) - 24, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -39, "Accept");
          this.field_r = ValidationStatusWidget.createLabeledMenuButton((this.field_a - ClientSocialListSupport.field_i.field_y >> 1) + this.field_k, -16 + (this.field_i + (this.field_j - ClientSocialListSupport.field_i.field_v)), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -70, "Cancel");
          this.field_f.addFirst(this.field_m, false);
          this.field_f.addFirst(this.field_r, false);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "hn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void buildStartupLogoGlow(byte param0) {
        RgbSprite var1 = null;
        RgbSprite var2 = null;
        int var3 = 0;
        int var4 = DungeonAssault.field_K;
        try {
          var1 = new RgbSprite(540, 140);
          UiWidget.pushSpriteRasterTarget(var1, (byte) 70);
          RasterProjectionViewport.syncRasterClip();
          if (param0 != -117) {
            field_t = -63;
          }
          SoftwareRasterizer.clearRaster();
          MouseWheelInput.field_d = 0;
          SecondaryNodeDequeIterator.drawStartupLogoMeshes(param0 ^ -439027613);
          var2 = var1.copy();
          for (var3 = 0; var3 < 15; var3++) {
            var2.drawSilhouette(-2, -2, 16777215);
            SoftwareRasterizer.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          ButtonGroupLink.field_l.bindAsRenderTarget();
          var1.drawHalfSize(0, 0);
          CachedArchiveSource.popRasterState(true);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "hn.C(" + param0 + ')');
        }
    }

    private final int hitTestAllocationSlider(byte param0, int param1, int param2) {
        int var7 = 0;
        int var4 = this.field_j + 50;
        int var5 = this.field_k + 32;
        param1 = param1 - var5;
        param2 = param2 - var4;
        int var6 = -47 / ((param0 + 11) / 58);
        if (param2 >= -10 && param2 < 14 && param1 >= -10 &&
          !(param1 >= 10 + (-64 + this.field_a))) {
          var7 = ((this.field_a >> 1) - (32 - (-2 + this.field_n) * param1)) / (-64 + this.field_a) + 1;
          if (var7 < 1) {
            var7 = 1;
          }
          if (-1 + this.field_n < var7) {
            var7 = this.field_n - 1;
          }
          return var7;
        }
        return -1;
    }

    final void processDialogPointerInput(boolean param0) {
        int var2 = 0;
        super.processDialogPointerInput(param0);
        if (null != DefaultTextWidgetRenderer.field_s) {
          this.field_s = DefaultTextWidgetRenderer.field_s == this.field_m ? true : false;
          this.field_d = true;
        }
        if (ClientTooltipState.field_d == 1) {
          var2 = this.hitTestAllocationSlider((byte) 113, SoundCache.field_c, AchievementIconEntry.field_k);
          if (var2 != -1) {
            this.field_o = var2;
          }
        }
    }

    final void drawDialog(int param0) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = DungeonAssault.field_K;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var8Lifetime1;
        super.drawDialog(117);
        int var2 = (this.field_a >> 1) + this.field_k;
        int var3 = 10 + this.field_j;
        IntrusiveNode.field_c.drawCentred(this.field_p, var2, var3 + IntrusiveNode.field_c.field_H, 16777215, -1);
        var3 = var3 + (10 + IntrusiveNode.field_c.field_H);
        int var4 = 50 + this.field_j;
        DungeonAssaultScreen.blendFilledRectangleWithStoredAlpha(this.field_k + 32, var4, -64 + this.field_a, 4, 0, 128, 128);
        int var5 = 119 / ((param0 - 41) / 63);
        for (var6 = 0; this.field_n - 1 > var6; var6++) {
          var7 = var6 * (this.field_a - 64) / (this.field_n - 2) + (32 + this.field_k);
          for (var8 = 0; var8 < 4; var8++) {
            SoftwareRasterizer.drawVerticalLine(-var8 + var7, var4 - (2 - var8), 8 - var8 * 2, 16711680);
            SoftwareRasterizer.drawVerticalLine(var7 - (-1 - var8), var8 - 2 + var4, -(2 * var8) + 8, 16744576);
          }
        }
        var6Lifetime1 = this.field_k + (32 + (this.field_q - 1) * (this.field_a - 64) / (this.field_n - 2));
        for (var7Lifetime1 = 0; var7Lifetime1 < 8; var7Lifetime1++) {
          SoftwareRasterizer.drawHorizontalLine(-var7Lifetime1 + var6Lifetime1, var7Lifetime1 + var4 - 6, 2, 8421504);
          SoftwareRasterizer.drawHorizontalLine(var7Lifetime1 + var6Lifetime1, var7Lifetime1 - 6 + var4, 2, 8421504);
          SoftwareRasterizer.drawHorizontalLine(-var7Lifetime1 + var6Lifetime1, var4 + 9 - var7Lifetime1, 2, 8421504);
          SoftwareRasterizer.drawHorizontalLine(var7Lifetime1 + var6Lifetime1, 9 + var4 - var7Lifetime1, 2, 8421504);
        }
        var6Lifetime2 = this.field_k + (32 + (-64 + this.field_a) * (this.field_o - 1) / (this.field_n - 2));
        for (var7Lifetime2 = 0; 8 > var7Lifetime2; var7Lifetime2++) {
          SoftwareRasterizer.drawHorizontalLine(var6Lifetime2 - var7Lifetime2, var7Lifetime2 + (-6 + var4), 2, 16744576);
          SoftwareRasterizer.drawHorizontalLine(var6Lifetime2 + var7Lifetime2, var7Lifetime2 + (var4 - 6), 2, 16711680);
          SoftwareRasterizer.drawHorizontalLine(var6Lifetime2 - var7Lifetime2, -var7Lifetime2 + (9 + var4), 2, 16744576);
          SoftwareRasterizer.drawHorizontalLine(var7Lifetime2 + var6Lifetime2, -var7Lifetime2 + var4 + 9, 2, 16711680);
        }
        var7Lifetime3 = this.hitTestAllocationSlider((byte) 55, RaiderSelectionWidget.field_S, SpriteAnimation.field_h);
        if (var7Lifetime3 != -1 + this.field_o &&
          var7Lifetime3 != -1) {
          var6Lifetime3 = 32 + (this.field_k + (this.field_a - 64) * (var7Lifetime3 - 1) / (-2 + this.field_n));
          for (var8Lifetime1 = 0; var8Lifetime1 < 8; var8Lifetime1++) {
            SoftwareRasterizer.drawHorizontalLine(-var8Lifetime1 + var6Lifetime3, var4 + (-6 + var8Lifetime1), 2, 16776960);
            SoftwareRasterizer.drawHorizontalLine(var8Lifetime1 + var6Lifetime3, var4 - 6 + var8Lifetime1, 2, 16776960);
            SoftwareRasterizer.drawHorizontalLine(var6Lifetime3 - var8Lifetime1, 9 + var4 - var8Lifetime1, 2, 16776960);
            SoftwareRasterizer.drawHorizontalLine(var8Lifetime1 + var6Lifetime3, -var8Lifetime1 + (var4 + 9), 2, 16776960);
          }
        }
        DungeonAssaultScreen.field_i[0].draw(-50 + var2, var4 + 20);
        IntrusiveNode.field_c.drawString(Integer.toString(this.field_o), -30 + var2, var4 + 36, 16711680, -1);
        DungeonAssaultScreen.field_i[1].draw(var2, var4 + 20);
        IntrusiveNode.field_c.drawString(Integer.toString(this.field_n - this.field_o), 20 + var2, 36 + var4, 65280, -1);
        QueuedBinaryServiceSubmission.field_i[1].draw(this.field_k + 20, 24 + this.field_j);
        QueuedBinaryServiceSubmission.field_i[0].draw(-36 + (this.field_a + this.field_k), this.field_j + 24);
    }

    static {
        field_t = 640;
    }
}
