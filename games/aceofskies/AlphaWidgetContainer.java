/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    int field_u;
    static BitmapFontMetrics gameFontMetrics;
    static String field_x;
    static int field_w;

    public static void clearStaticReferences(int param0) {
        if (param0 > -40) {
          return;
        }
        gameFontMetrics = null;
        field_x = null;
    }

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_p, param0.field_h, param0.field_q, param0.field_n, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(this.field_n, 0, 0, this.field_q, (byte) 126);
          this.field_u = 256;
          this.field_s = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_u = 256;
    }

    final static boolean requiresNormalBufferCopy(int param0, int param1, int param2) {
        if (param0 == 14834) {
          if (!OpenGlDisplayListBlock.hasVertexLayoutFlag2048(param2, 2, param1)) {
            return false;
          }
          boolean stackIn_20_0 = SimpleDisplayAndRendererFeatureState.hasAnyFlagInMask84080(param1, param0 - 22084, param2);
          boolean stackIn_21_1 = ((param1 & 36864) == 0) ? false : true;
          if (stackIn_20_0 | stackIn_21_1 | OpenGlMaterialEffect.hasVertexFlag256(0, param1, param2)) {
            return true;
          }
          boolean stackIn_25_0 = (0 != (param1 & 8192));
          boolean stackIn_27_0 = stackIn_25_0 | HighscoreNameEntry.hasEitherVertexFlagGroup(param1, 544, param2) | BufferedRandomAccessFile.hasExtendedVertexFlagOrOverride(param2, false, param1);
          boolean stackIn_28_1 = ((55 & param2) != 0) ? false : true;
          return stackIn_27_0 & stackIn_28_1;
        }
        AlphaWidgetContainer.clearStaticReferences(13);
        if (!OpenGlDisplayListBlock.hasVertexLayoutFlag2048(param2, 2, param1)) {
          return false;
        }
        boolean stackIn_5_0 = SimpleDisplayAndRendererFeatureState.hasAnyFlagInMask84080(param1, param0 - 22084, param2);
        boolean stackIn_6_1 = ((param1 & 36864) == 0) ? false : true;
        if (stackIn_5_0 | stackIn_6_1 | OpenGlMaterialEffect.hasVertexFlag256(0, param1, param2)) {
          return true;
        }
        boolean stackIn_10_0 = (0 != (param1 & 8192));
        boolean stackIn_12_0 = stackIn_10_0 | HighscoreNameEntry.hasEitherVertexFlagGroup(param1, 544, param2) | BufferedRandomAccessFile.hasExtendedVertexFlagOrOverride(param2, false, param1);
        boolean stackIn_13_1 = ((55 & param2) != 0) ? false : true;
        return stackIn_12_0 & stackIn_13_1;
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        if (param1 != 0) {
          return;
        }
        if (this.field_s == null) {
          return;
        }
        if (0 == this.field_u) {
          return;
        }
        if (this.field_u == 256) {
          this.field_s.drawWidget((byte) 69, param1, this.field_h + param2, this.field_p + param3);
          return;
        }
        Sprite var6 = new Sprite(this.field_s.field_q, this.field_s.field_n);
        ProxySocketConnector.bindSpriteAsRasterTarget(var6, -14492);
        this.field_s.drawWidget((byte) 90, param1, 0, 0);
        FramedTextFieldPainter.popSoftwareRasterState(2765);
        var6.drawWithOpacity(param3 + this.field_p, param2 + this.field_h, this.field_u);
        if (param0 >= 64) {
          return;
        }
        gameFontMetrics = (BitmapFontMetrics) null;
    }

    final static void activateSessionOverlayMenu(int param0) {
        if (!HardwareRendererNativeHeap.isSessionOverlayVisible(true)) {
          return;
        }
        if (param0 == 8585) {
          MenuScreen.showGameOverlay((byte) -119, 4, false);
          return;
        }
        AlphaWidgetContainer.clearStaticReferences(37);
        MenuScreen.showGameOverlay((byte) -119, 4, false);
    }

    static {
        field_w = -1;
    }
}
