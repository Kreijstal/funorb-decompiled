/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlVertexLayout extends HardwareVertexLayout {
    PackedVertexAttributeLayout[] field_g;
    static byte[][] field_f;
    static IntrusiveDeque pendingScoreSubmissions;
    static HuffmanDecodeTree field_i;
    static SpriteData[] smokeSpriteData;
    static String[] field_e;

    final static boolean loadHardwareRendererLibraries(boolean param0) {
        if (!GzipInflater.loadClientNativeLibrary("jaclib", (byte) -16)) {
          return false;
        }
        if (param0) {
          return GzipInflater.loadClientNativeLibrary("hw3d", (byte) -16);
        }
        pendingScoreSubmissions = (IntrusiveDeque) null;
        return GzipInflater.loadClientNativeLibrary("hw3d", (byte) -16);
    }

    public static void clearStaticReferences(int param0) {
        field_f = (byte[][]) null;
        smokeSpriteData = null;
        pendingScoreSubmissions = null;
        field_e = null;
        field_i = null;
        if (param0 != 400) {
          field_f = (byte[][]) null;
        }
    }

    final static void registerSessionOverlayMenu(boolean param0) {
        OpenGlBuffer.menuActions[4] = new int[]{5};
        if (!param0) {
          OpenGlVertexLayout.registerSessionOverlayMenu(false);
        }
        GlyphMask.menuScreens[4] = new MenuScreen(4);
        GraphicsMemoryHeap.registerMenuLayout(32, new int[]{8, 9, 10, 21, 5, 20}, 400, 30, 2, 468, (byte) 120);
        GlyphMask.menuScreens[2] = new MenuScreen(2);
        if (SimpleDisplayAndRendererFeatureState.field_a <= 0) {
          TextLineMetrics.returnMenuId = 0;
          if ((64 & DraggableWidgetContainer.field_D) != 0) {
            OpenGlDisplayListBlock.registerInitialMenuScreen(true);
            return;
          }
          if (PasswordInstructionsAndReloadLabels.field_d < 2) {
            return;
          }
          OpenGlDisplayListBlock.registerInitialMenuScreen(true);
          return;
        }
        if (RadialSelectorWidget.isPlatformFullscreenAvailable(AccountValidationOutcome.field_b, (byte) 75)) {
          GraphicsMemoryHeap.registerMenuLayout(32, new int[]{1, 12, 13, 4, 3, 7}, 180, 170, 1, 470, (byte) 121);
          GlyphMask.menuScreens[1] = new MenuScreen(1);
          GraphicsMemoryHeap.registerMenuLayout(32, new int[]{12, 13, 4, 5}, 180, 170, 7, 470, (byte) 87);
          GlyphMask.menuScreens[7] = new MenuScreen(7);
        }
        TextLineMetrics.returnMenuId = 0;
        if ((64 & DraggableWidgetContainer.field_D) != 0) {
          OpenGlDisplayListBlock.registerInitialMenuScreen(true);
          return;
        }
        if (PasswordInstructionsAndReloadLabels.field_d >= 2) {
          OpenGlDisplayListBlock.registerInitialMenuScreen(true);
          return;
        }
    }

    OpenGlVertexLayout(PackedVertexAttributeLayout[] param0) {
        try {
          this.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "tq.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_f = new byte[250][];
        pendingScoreSubmissions = new IntrusiveDeque();
        field_e = new String[]{"All scores", "My scores", "Best each"};
    }
}
