/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends ComponentDecorator {
    int integerState0187;
    static NodeDeque nodeDequeState0008;
    static PacketBuffer packetBufferState0004;
    static RgbSprite[] rgbSpriteArrayState0010;
    static int[] integerArrayState0039;
    static int integerState0188;
    static String[] stringArrayState0012;
    static String stringState0150;
    static int integerState0189;

    public static void clearStaticReferences(int integerArgument1) {
        stringArrayState0012 = null;
        stringState0150 = null;
        integerArrayState0039 = null;
        nodeDequeState0008 = null;
        if (integerArgument1 != 0) {
          return;
        }
        rgbSpriteArrayState0010 = null;
        packetBufferState0004 = null;
    }

    final void drawWidget(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        RgbSprite rgbSpriteLocal1;
        RgbSprite rgbSpriteLocal2;
        if (integerArgument2 <= -103) {
          if (0 != integerArgument3) {
            return;
          }
          if (null == this.uiComponentState0002) {
            return;
          }
          if (this.integerState0187 == 0) {
            return;
          }
          if (this.integerState0187 == 256) {
            this.uiComponentState0002.drawWidget(integerArgument1 + this.integerState0110, -128, integerArgument3, this.integerState0104 + integerArgument4);
            return;
          }
          rgbSpriteLocal2 = new RgbSprite(this.uiComponentState0002.integerState0107, this.uiComponentState0002.integerState0108);
          ValidationStatus.bindSpriteRasterBuffer(true, rgbSpriteLocal2);
          this.uiComponentState0002.drawWidget(0, -107, integerArgument3, 0);
          ByteStorage.popRasterState((byte) -5);
          rgbSpriteLocal2.drawWithOpacity(integerArgument1 + this.integerState0110, integerArgument4 + this.integerState0104, this.integerState0187);
          return;
        }
        AlphaWidgetContainer.advanceChatPanelSlide((byte) -51);
        if (0 != integerArgument3) {
          return;
        }
        if (null == this.uiComponentState0002) {
          return;
        }
        if (this.integerState0187 == 0) {
          return;
        }
        if (this.integerState0187 == 256) {
          this.uiComponentState0002.drawWidget(integerArgument1 + this.integerState0110, -128, integerArgument3, this.integerState0104 + integerArgument4);
          return;
        }
        rgbSpriteLocal1 = new RgbSprite(this.uiComponentState0002.integerState0107, this.uiComponentState0002.integerState0108);
        ValidationStatus.bindSpriteRasterBuffer(true, rgbSpriteLocal1);
        this.uiComponentState0002.drawWidget(0, -107, integerArgument3, 0);
        ByteStorage.popRasterState((byte) -5);
        rgbSpriteLocal1.drawWithOpacity(integerArgument1 + this.integerState0110, integerArgument4 + this.integerState0104, this.integerState0187);
        return;
    }

    AlphaWidgetContainer(UiComponent uiComponentArgument1) {
        super(uiComponentArgument1.integerState0110, uiComponentArgument1.integerState0104, uiComponentArgument1.integerState0107, uiComponentArgument1.integerState0108, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          uiComponentArgument1.setBounds(this.integerState0108, this.integerState0107, 0, 0, -16555);
          this.integerState0187 = 256;
          this.uiComponentState0002 = uiComponentArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ef.<init>(" + (uiComponentArgument1 != null ? "{...}" : "null") + ')');
        }
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.integerState0187 = 256;
    }

    final static void advanceChatPanelSlide(byte byteArgument1) {
        if (QuickChatCategory.integerState0017 != CachedArchiveSource.framebufferState0001.integerState0191) {
          GameSession.integerState0618 = GameSession.integerState0618 + (CachedArchiveSource.framebufferState0001.integerState0191 - QuickChatCategory.integerState0017);
          QuickChatCategory.integerState0017 = CachedArchiveSource.framebufferState0001.integerState0191;
          if (!(0 >= ModalDialog.integerState0073)) {
            ModalDialog.integerState0073 = ModalDialog.integerState0073 - 1;
          }
          if (!(ModalDialog.integerState0073 <= 0)) {
            LinkWidgetPainter.updateChatPanelSlideBounds((byte) -100);
          }
          if (byteArgument1 < 51) {
            AlphaWidgetContainer.clearStaticReferences(-58);
            return;
          }
          return;
        }
        if (!(0 >= ModalDialog.integerState0073)) {
          ModalDialog.integerState0073 = ModalDialog.integerState0073 - 1;
        }
        if (!(ModalDialog.integerState0073 <= 0)) {
          LinkWidgetPainter.updateChatPanelSlideBounds((byte) -100);
        }
        if (byteArgument1 >= 51) {
          return;
        }
        AlphaWidgetContainer.clearStaticReferences(-58);
    }

    static {
        nodeDequeState0008 = new NodeDeque();
    }
}
