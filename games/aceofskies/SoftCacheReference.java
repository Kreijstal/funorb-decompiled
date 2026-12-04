/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoftCacheReference extends CacheReference {
    static String[] field_t;
    static String field_s;
    static int field_q;
    static RenderSprite[] brassButtonSprites;
    private java.lang.ref.SoftReference field_r;

    public static void clearStaticReferences(int param0) {
        if (param0 == 255) {
          field_t = null;
          field_s = null;
          brassButtonSprites = null;
          return;
        }
        brassButtonSprites = (RenderSprite[]) null;
        field_t = null;
        field_s = null;
        brassButtonSprites = null;
    }

    final static void setMenuCenter(int param0, int param1, byte param2) {
        TooltipCenterXState.field_a = param1;
        if (param2 < 22) {
          SoftCacheReference.setMenuCenter(127, -101, (byte) 75);
          Aircraft.field_o = param0;
          return;
        }
        Aircraft.field_o = param0;
    }

    final Object getCachedValue(byte param0) {
        if (param0 != 74) {
          SoftCacheReference.setMenuCenter(69, -77, (byte) 76);
          return this.field_r.get();
        }
        return this.field_r.get();
    }

    SoftCacheReference(Object param0, int param1) {
        super(param1);
        try {
          this.field_r = new java.lang.ref.SoftReference(param0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "mb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void pollFullscreenDialogInput(byte param0) {
        int var2 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (!RenderStateStack.hasActiveWindow((byte) 102)) {
            if (null != CheckboxPainter.field_a &&
              CheckboxPainter.field_a.field_b) {
              FullscreenFocusNoticeAndAudioState.exitFullscreen(-32546);
              HardwareCubeTextureProvider.field_e.showDialog(new FullscreenStatusDialog(HardwareCubeTextureProvider.field_e, OpenGlIndexBuffer.field_r), 0);
            }
            return;
          }
          HardwareCubeTextureProvider.field_e.processPointerInput(OpenGlRectangleTexture.field_l, true, DialogFontAndRenderState.field_d, true);
          HardwareCubeTextureProvider.field_e.advanceDialogs((byte) 33);
          if (param0 < 120) {
            return;
          }
          while (NameSuggestionsPanel.pollKeyboardEvent((byte) -127)) {
            HardwareCubeTextureProvider.field_e.processKeyInput(108, AccountServiceResult.field_e, OpenGlAnimatedTextureProgramEffect.lastKeyCode);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "mb.F(" + param0 + ')');
        }
    }

    final boolean isSoftReference(int param0) {
        if (param0 != 0) {
          return false;
        }
        return true;
    }

    static {
        field_t = new String[255];
        field_s = "Quit to website";
    }
}
