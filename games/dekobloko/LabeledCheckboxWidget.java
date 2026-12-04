/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LabeledCheckboxWidget extends SceneWidget {
    private SceneWidget sceneWidgetState0043;
    static RawSound[] rawSoundArrayState0001;
    private SceneWidget sceneWidgetState0044;

    LabeledCheckboxWidget(long longArgument1, RgbSprite rgbSpriteArgument2, RgbSprite rgbSpriteArgument3, int integerArgument4, SceneWidget sceneWidgetArgument5, String stringArgument6) {
        this(longArgument1, (SceneWidget) null, sceneWidgetArgument5, stringArgument6);
        try {
          this.sceneWidgetState0044.rgbSpriteState0070 = rgbSpriteArgument3;
          this.sceneWidgetState0044.rgbSpriteState0069 = rgbSpriteArgument2;
          this.sceneWidgetState0044.integerState0885 = integerArgument4;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ha.<init>(" + longArgument1 + ',' + (rgbSpriteArgument2 != null ? "{...}" : "null") + ',' + (rgbSpriteArgument3 != null ? "{...}" : "null") + ',' + integerArgument4 + ',' + (sceneWidgetArgument5 != null ? "{...}" : "null") + ',' + (stringArgument6 != null ? "{...}" : "null") + ')');
        }
    }

    public static void discardDeclaredStaticReferences(int integerArgument1) {
        if (integerArgument1 != 3) {
          return;
        }
        rawSoundArrayState0001 = null;
    }

    final static void openRegistrationPanel(int integerArgument1) {
        AccountTextUtilities.uiComponentPart031State0001 = new AccountRegistrationPanel();
        if (integerArgument1 != 0) {
          return;
        }
        LabeledWidgetContainer.uiComponentPart023State0001.replaceContent(AccountTextUtilities.uiComponentPart031State0001, (byte) 62);
    }

    final int measureLabeledCheckboxWidth(int integerArgument1, int integerArgument2) {
        if (integerArgument2 == -4168) {
          return integerArgument1 + (this.sceneWidgetState0044.measureUnboundedContentWidth(true) + this.sceneWidgetState0043.measureUnboundedContentWidth(true));
        }
        LabeledCheckboxWidget.discardDeclaredStaticReferences(-106);
        return integerArgument1 + (this.sceneWidgetState0044.measureUnboundedContentWidth(true) + this.sceneWidgetState0043.measureUnboundedContentWidth(true));
    }

    final void setLabeledCheckboxBounds(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6) {
        this.setBoundsAndResetScroll(integerArgument1, 0, integerArgument3, integerArgument6, integerArgument4);
        this.layoutCheckboxAndLabel(integerArgument5, integerArgument2 ^ integerArgument2);
    }

    private final void layoutCheckboxAndLabel(int integerArgument1, int integerArgument2) {
        this.sceneWidgetState0044.setBoundsAndResetScroll(this.sceneWidgetState0044.measureUnboundedContentWidth(true), integerArgument2, 0, this.integerState0915, 0);
        int integerLocal1 = this.sceneWidgetState0044.integerState0896 + integerArgument1;
        this.sceneWidgetState0043.setBoundsAndResetScroll(this.integerState0896 - integerLocal1, 0, 0, this.integerState0915, integerLocal1);
    }

    private LabeledCheckboxWidget(long longArgument1, SceneWidget sceneWidgetArgument2, SceneWidget sceneWidgetArgument3, String stringArgument4) {
        super(longArgument1, (SceneWidget) null);
        try {
          this.sceneWidgetState0044 = new SceneWidget(0L, sceneWidgetArgument2);
          this.sceneWidgetState0043 = new SceneWidget(0L, sceneWidgetArgument3);
          this.sceneWidgetState0043.stringState0598 = stringArgument4;
          this.addChild(this.sceneWidgetState0044, -16834);
          this.addChild(this.sceneWidgetState0043, -16834);
          this.markChildTreeForDrawStateRefresh(-126);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ha.<init>(" + longArgument1 + ',' + (sceneWidgetArgument2 != null ? "{...}" : "null") + ',' + (sceneWidgetArgument3 != null ? "{...}" : "null") + ',' + (stringArgument4 != null ? "{...}" : "null") + ')');
        }
    }

    final static int roundUpToByteBoundary(int integerArgument1, byte byteArgument2) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3;
        if (0 != (7 & integerArgument1)) {
          integerLocal2 = 8 - (integerArgument1 & 7);
        }
        if (byteArgument2 == -126) {
          integerLocal1 = integerArgument1 + integerLocal2;
          return integerLocal1;
        }
        LabeledCheckboxWidget.roundUpToByteBoundary(-69, (byte) 62);
        integerLocal3 = integerArgument1 + integerLocal2;
        return integerLocal3;
    }

    LabeledCheckboxWidget(long longArgument1, LabeledCheckboxWidget sceneWidgetPart003Argument2, String stringArgument3) {
        this(longArgument1, sceneWidgetPart003Argument2.sceneWidgetState0044, sceneWidgetPart003Argument2.sceneWidgetState0043, stringArgument3);
    }

    static {
        rawSoundArrayState0001 = new RawSound[3];
    }
}
