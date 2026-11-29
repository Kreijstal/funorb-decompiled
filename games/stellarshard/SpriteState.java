/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpriteState extends DualLinkNode {
    int field_t;
    int field_x;
    static ResourceArchive field_u;
    int field_w;
    int field_v;
    int field_s;
    int field_y;
    static boolean field_r;

    final void drawRotatedScaledSprite(int param0, int param1, int param2, byte param3, int param4) {
        int var6 = -72 / ((param3 + 46) / 58);
        this.drawRotatedSpriteAboutCenter(param0 << 8, param1 << 5, 1529956675, param4, param2);
    }

    final static void processOpenDialogInput(byte param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = stellarshard.field_B;
        try {
          if (!AccountDialogState.hasOpenDialog(false)) {
            if (RichTextLayout.field_f != null &&
              RichTextLayout.field_f.focusLost) {
              ClientClock.exitFullscreenAndRestoreCanvas((byte) -25);
              SingleChildWidgetContainer.field_z.showDialog((byte) -111, (UiWidget) (new FullscreenStatusDialog(SingleChildWidgetContainer.field_z, SliderWidget.field_K)));
            }
            return;
          }
          SingleChildWidgetContainer.field_z.processPointerInput(true, (byte) -128, QuickChatParameterType.field_d, PendingProgressQuery.field_q);
          if (param0 >= -33) {
            return;
          }
          SingleChildWidgetContainer.field_z.advanceDialogs((byte) -127);
          while (PcmResampler.pollKeyboardEvent(119)) {
            SingleChildWidgetContainer.field_z.processKeyInput(SectorCacheStore.field_f, AccountRequestState.field_b, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "ie.VA(" + param0 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_u = null;
        if (param0 != -28692) {
          field_r = false;
        }
    }

    SpriteState() {
    }

    private final void drawRotatedSpriteAboutCenter(int param0, int param1, int param2, int param3, int param4) {
        int var6 = 0;
        int var7 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        if (param2 == 1529956675) {
          var6 = this.field_w << 3;
          var7 = this.field_x << 3;
          param4 = (15 & var6) + (param4 << 4);
          param3 = (param3 << 4) + (15 & var7);
          this.drawRotatedAboutNearest(var6, var7, param4, param3, param0, param1);
          return;
        }
        field_u = (ResourceArchive) null;
        var6Lifetime1 = this.field_w << 3;
        var7Lifetime1 = this.field_x << 3;
        param4 = (15 & var6Lifetime1) + (param4 << 4);
        param3 = (param3 << 4) + (15 & var7Lifetime1);
        this.drawRotatedAboutNearest(var6Lifetime1, var7Lifetime1, param4, param3, param0, param1);
    }

    abstract void drawRotatedAboutNearest(int param0, int param1, int param2, int param3, int param4, int param5);

    static {
    }
}
