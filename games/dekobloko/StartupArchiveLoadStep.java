/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupArchiveLoadStep {
    static String[] stringArrayState0028;
    ResourceArchive resourceArchiveState0013;
    String stringState0402;
    String stringState0403;
    int integerState0577;
    String stringState0404;
    static NodeDeque nodeDequeState0023;
    static String stringState0405;
    static int integerState0578;
    static String stringState0406;
    static LoginCredentialKind mixedSupport048State0002;

    public static void clearStaticReferences(byte byteArgument1) {
        if (byteArgument1 != 78) {
          StartupArchiveLoadStep.clearStaticReferences((byte) -103);
        }
        stringArrayState0028 = null;
        mixedSupport048State0002 = null;
        stringState0405 = null;
        stringState0406 = null;
        nodeDequeState0023 = null;
    }

    final static void drawAccountProgressRibbon(boolean booleanArgument1) {
        int integerLocal1;
        String stringLocal2;
        int integerLocal3;
        integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        integerLocal1 = -(45 * (ComponentContainer.renderingSupport007State0006.integerState0363 * ComponentContainer.renderingSupport007State0006.integerState0363) / 400) + 45;
        SoftwareRaster.fillRectangleAlpha(0, integerLocal1 + 435, 640, 28, 16763904, 100);
        SoftwareRaster.drawHorizontalLine(0, integerLocal1 + 435, 640, 0);
        SoftwareRaster.drawHorizontalLine(0, integerLocal1 + 462, 640, 0);
        if (!booleanArgument1) {
          StartupArchiveLoadStep.drawAccountProgressRibbon(true);
        }
        if (DropTargetWidgetContainer.integerState0319 == 0) {
          stringLocal2 = stringArrayState0028[0];
        } else {
          if (DropTargetWidgetContainer.integerState0319 >= 3) {
            if (DropTargetWidgetContainer.integerState0319 < 7) {
              stringLocal2 = NodeHashTableIterator.substituteIndexedPlaceholders(83, stringArrayState0028[2], new String[]{Integer.toString(DropTargetWidgetContainer.integerState0319 + 1), Integer.toString(8)});
            } else {
              stringLocal2 = stringArrayState0028[3];
            }
          } else {
            stringLocal2 = NodeHashTableIterator.substituteIndexedPlaceholders(85, stringArrayState0028[1], new String[]{Integer.toString(DropTargetWidgetContainer.integerState0319 + 1), Integer.toString(8)});
          }
        }
        UiTextAndColourSupport.drawOutlinedText(integerLocal1 + 454, 256, 16777215, stringLocal2, -(1023 & LobbyAssetsAndLogoEffects.integerState0053) - 382, SceneWidget.renderingSupport009State0007);
        UiTextAndColourSupport.drawOutlinedText(integerLocal1 + 454, 256, 16777215, stringLocal2, -(LobbyAssetsAndLogoEffects.integerState0053 & 1023) + 642, SceneWidget.renderingSupport009State0007);
    }

    final static void drawMembershipBenefitsScreen(int integerArgument1) {
        int stackIntegerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        boolean stackBooleanLocal5 = false;
        int stackIntegerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        boolean stackBooleanLocal8 = false;
        RuntimeException caughtExceptionLocal9 = null;
        RgbSprite rgbSpriteLocal10 = null;
        int integerLocal11 = 0;
        RuntimeException runtimeExceptionLocal12 = null;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        int integerLocal15 = 0;
        int integerLocal16 = 0;
        int integerLocal17 = 0;
        int integerLocal18 = 0;
        int integerLocal19 = 0;
        int integerLocal20 = 0;
        RgbSprite rgbSpriteLocal21 = null;
        int integerLocal22 = 0;
        RgbSprite rgbSpriteLocal23 = null;
        RgbSprite rgbSpriteLocal24 = null;
        String stringLocal25 = null;
        RgbSprite rgbSpriteLocal26 = null;
        String stringLocal27 = null;
        int[] integerArrayLocal28 = null;
        int[] integerArrayLocal29 = null;
        int[] integerArrayLocal30 = null;
        int[] integerArrayLocal31 = null;
        int integerLocal32;
        int integerLocal33;
        int integerLocal34;
        int integerLocal35;
        int integerLocal36;
        int integerLocal37;
        int integerLocal38;
        int integerLocal39;
        int integerLocal40;
        int integerLocal41;
        int integerLocal42;
        int integerLocal43;
        int integerLocal44;
        int integerLocal45;
        int integerLocal46;
        int integerLocal47;
        int integerLocal48;
        integerLocal22 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (CachedArchiveSource.resourceArchiveState0011 != null &&
            CachedArchiveSource.resourceArchiveState0011.ensureIndexLoaded((byte) 121) &&
            CachedArchiveSource.resourceArchiveState0011.tryLoadGroupByName("benefits", (byte) -119) &&
            GameBoardSet.resourceArchiveState0004 != null &&
            GameBoardSet.resourceArchiveState0004.ensureIndexLoaded((byte) 121) &&
            GameBoardSet.resourceArchiveState0004.tryLoadGroupByName("benefits", (byte) 102)) {
            DialogMessagePane.rgbSpriteState0012 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "headline", "benefits", integerArgument1 + 7802);
            LobbyPanelTransitions.rgbSpriteState0019 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "blurbpane", "benefits", 8192);
            RichTextLayout.rgbSpriteState0015 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "button", "benefits", 8192);
            NetworkArchiveRequest.rgbSpriteState0043 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "signup_text", "benefits", 8192);
            GzipDecompressor.rgbSpriteState0031 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "menu_text", "benefits", 8192);
            WidgetThemeAndTooltipRenderer.rgbSpriteState0008 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "button_frame", "benefits", integerArgument1 ^ 8582);
            SoundAndChatReportSupport.rgbSpriteState0017 = DropTargetWidgetContainer.loadNamedRgbSprite(CachedArchiveSource.resourceArchiveState0011, "arrow", "benefits", 8192);
            AppletPageNavigation.bitmapFontState0002 = (BitmapFont) ((Object) AccountValidationResult.loadBitmapFontByName("large_font", GameBoardSet.resourceArchiveState0004, CachedArchiveSource.resourceArchiveState0011, (byte) 114, "benefits"));
            LobbyActionsAndArtworkSupport.bitmapFontState0007 = (BitmapFont) ((Object) AccountValidationResult.loadBitmapFontByName("small_font", GameBoardSet.resourceArchiveState0004, CachedArchiveSource.resourceArchiveState0011, (byte) 112, "benefits"));
            integerArrayLocal28 = SoftwareRaster.integerArrayState0063;
            integerLocal13 = SoftwareRaster.integerState0285;
            integerLocal14 = SoftwareRaster.integerState0284;
            SoftwareRaster.saveClip(LoginPanel.integerArrayState0055);
            rgbSpriteLocal23 = new RgbSprite(4 + SoundAndChatReportSupport.rgbSpriteState0017.integerState0258, SoundAndChatReportSupport.rgbSpriteState0017.integerState0255 + 4);
            rgbSpriteLocal23.bindAsRenderTarget();
            SoundAndChatReportSupport.rgbSpriteState0017.drawGrayModulated(2, 2, PopupAndWidgetState.integerState0546);
            MatchingFieldValidator.outlineSpriteRegion(2, 1, 0, 2, rgbSpriteLocal23, 0, rgbSpriteLocal23.integerState0258, rgbSpriteLocal23.integerState0255);
            SoundAndChatReportSupport.rgbSpriteState0017 = rgbSpriteLocal23;
            MatchSeedAndInterfaceState.rgbSpriteState0028 = SoundAndChatReportSupport.rgbSpriteState0017.copyMirroredHorizontally();
            rgbSpriteLocal24 = new RgbSprite(195, 221);
            integerLocal17 = rgbSpriteLocal24.integerState0258 / 2;
            rgbSpriteLocal24.bindAsRenderTarget();
            AppletPageNavigation.bitmapFontState0002.drawCentred(NodeHashTableIterator.substituteIndexedPlaceholders(84, AccountFlowStage.stringState0015, new String[]{SoftwareFramebuffer.stringState0617}), integerLocal17, 40, 16777215, -1);
            LobbyActionsAndArtworkSupport.bitmapFontState0007.drawCentred(NodeHashTableIterator.substituteIndexedPlaceholders(90, RichTextWidget.stringState0450, new String[]{SoftwareFramebuffer.stringState0617}), integerLocal17, 60, 16777215, -1);
            AppletPageNavigation.bitmapFontState0002.drawCentred(NodeHashTableIterator.substituteIndexedPlaceholders(126, ScorePopup.stringState0486, new String[]{PlayerNameAvailabilityValidator.stringState0291}), integerLocal17, 110, 16777215, -1);
            LobbyActionsAndArtworkSupport.bitmapFontState0007.drawCentred(NodeHashTableIterator.substituteIndexedPlaceholders(94, SocketFactory.stringState0611, new String[]{PlayerNameAvailabilityValidator.stringState0291}), integerLocal17, 130, 16777215, -1);
            AppletPageNavigation.bitmapFontState0002.drawCentred(SocketFactory.stringState0615, integerLocal17, 180, 16777215, -1);
            LobbyActionsAndArtworkSupport.bitmapFontState0007.drawCentred(ScorePopup.stringState0487, integerLocal17, 200, 16777215, -1);
            MatchingFieldValidator.outlineSpriteRegion(3, 1, 0, integerArgument1 ^ 388, rgbSpriteLocal24, 0, rgbSpriteLocal24.integerState0258, rgbSpriteLocal24.integerState0255);
            LobbyPanelTransitions.rgbSpriteState0019.bindAsRenderTarget();
            rgbSpriteLocal24.draw(18 - LobbyPanelTransitions.rgbSpriteState0019.integerState0259, 241 - LobbyPanelTransitions.rgbSpriteState0019.integerState0256);
            for (integerLocal18 = 0; integerLocal18 < CheckboxWidget.stringArrayState0008.length; integerLocal18++) {
              ObjectCacheEntry.rgbSpriteArrayState0031[integerLocal18].bindAsRenderTarget();
              LobbyActionsAndArtworkSupport.bitmapFontState0007.drawParagraph(CheckboxWidget.stringArrayState0008[integerLocal18], 3, 3, -6 + ObjectCacheEntry.rgbSpriteArrayState0031[integerLocal18].integerState0258, -6 + ObjectCacheEntry.rgbSpriteArrayState0031[integerLocal18].integerState0255, PopupAndWidgetState.integerState0546, -1, 1, 1, LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0518 + LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0523);
              MatchingFieldValidator.outlineSpriteRegion(3, 1, 0, 2, ObjectCacheEntry.rgbSpriteArrayState0031[integerLocal18], 0, ObjectCacheEntry.rgbSpriteArrayState0031[integerLocal18].integerState0258, ObjectCacheEntry.rgbSpriteArrayState0031[integerLocal18].integerState0255);
            }
            CheckboxWidget.stringArrayState0008 = null;
            AsyncUrlDownload.rgbSpriteState0037 = NetworkArchiveRequest.rgbSpriteState0043.copy();
            AsyncUrlDownload.rgbSpriteState0037.bindAsRenderTarget();
            LobbyContactRow.recolorGreenPixelsInClip(31, 0, 2 * SoftwareRaster.integerState0284 / 3, 0, 64, SoftwareRaster.integerState0285);
            SoftwareRaster.setRasterBuffer(integerArrayLocal28, integerLocal13, integerLocal14);
            SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
            CachedArchiveSource.resourceArchiveState0011 = null;
            MenuSelectionInput.integerState0753 = 434 + (-WidgetThemeAndTooltipRenderer.rgbSpriteState0008.integerState0258 + RichTextLayout.rgbSpriteState0015.integerState0258) / 2;
            LoginAndBoardViewState.integerState0151 = (RichTextLayout.rgbSpriteState0015.integerState0258 - WidgetThemeAndTooltipRenderer.rgbSpriteState0008.integerState0258) / 2 + 231;
            SecondaryNodeDequeIterator.integerState0138 = 390 + (-WidgetThemeAndTooltipRenderer.rgbSpriteState0008.integerState0255 + RichTextLayout.rgbSpriteState0015.integerState0255) / 2;
            MenuSelectionInput.integerState0751 = 390 + (-WidgetThemeAndTooltipRenderer.rgbSpriteState0008.integerState0255 + RichTextLayout.rgbSpriteState0015.integerState0255) / 2;
          }
          if (PlayerBoardUpdateQueue.rgbSpriteState0030 == null) {
            return;
          }
          if (MouseInput.rgbSpriteState0073 != null &&
            null != AppletPageNavigation.bitmapFontState0002) {
            integerArrayLocal29 = SoftwareRaster.integerArrayState0063;
            integerLocal32 = SoftwareRaster.integerState0285;
            integerLocal37 = SoftwareRaster.integerState0284;
            SoftwareRaster.saveClip(LoginPanel.integerArrayState0055);
            stringLocal25 = NodeHashTableIterator.substituteIndexedPlaceholders(120, ChatHistoryAndReportState.stringState0413, new String[]{ComponentDecorator.stringArrayState0020[AccountDialogAndChatSupport.integerState0683]});
            integerLocal16 = AppletPageNavigation.bitmapFontState0002.maxLineWidth(stringLocal25, UiComponent.integerState0106);
            integerLocal41 = AppletPageNavigation.bitmapFontState0002.textHeight(stringLocal25, UiComponent.integerState0106, AppletPageNavigation.bitmapFontState0002.integerState0518 + AppletPageNavigation.bitmapFontState0002.integerState0523);
            integerLocal43 = PointerAndDialogHitTestState.integerState0591 + (-integerLocal16 + UiComponent.integerState0106) / 2;
            integerLocal16 += 6;
            integerLocal19 = BufferedSocket.integerState0668 + (SecondaryNodeHashTable.integerState0543 - integerLocal41) / 2;
            integerLocal43 -= 3;
            if (0 > integerLocal43) {
              integerLocal20 = -integerLocal43;
              integerLocal16 = integerLocal16 + integerLocal20 * 2;
              CachedArchiveSource.integerState0429 = CachedArchiveSource.integerState0429 - integerLocal20;
              PointerAndDialogHitTestState.integerState0591 = PointerAndDialogHitTestState.integerState0591 + integerLocal20;
              integerLocal43 = integerLocal43 + integerLocal20;
              MouseInput.rgbSpriteState0073.integerState0259 = MouseInput.rgbSpriteState0073.integerState0259 + integerLocal20;
              MouseInput.rgbSpriteState0073.integerState0254 = MouseInput.rgbSpriteState0073.integerState0254 + 2 * integerLocal20;
            }
            integerLocal19 -= 3;
            integerLocal41 += 6;
            if (MouseInput.rgbSpriteState0073.integerState0254 < integerLocal16 + integerLocal43) {
              integerLocal46 = integerLocal16 + (integerLocal43 - MouseInput.rgbSpriteState0073.integerState0254);
              CachedArchiveSource.integerState0429 = CachedArchiveSource.integerState0429 - integerLocal46;
              integerLocal43 = integerLocal43 + integerLocal46;
              PointerAndDialogHitTestState.integerState0591 = PointerAndDialogHitTestState.integerState0591 + integerLocal46;
              integerLocal16 = integerLocal16 + 2 * integerLocal46;
              MouseInput.rgbSpriteState0073.integerState0254 = MouseInput.rgbSpriteState0073.integerState0254 + integerLocal46 * 2;
              MouseInput.rgbSpriteState0073.integerState0259 = MouseInput.rgbSpriteState0073.integerState0259 + integerLocal46;
            }
            if (integerLocal19 < 0) {
              integerLocal47 = -integerLocal19;
              ValidationStatusIcon.integerState0240 = ValidationStatusIcon.integerState0240 - integerLocal47;
              integerLocal19 = integerLocal19 + integerLocal47;
              integerLocal41 = integerLocal41 + integerLocal47 * 2;
              BufferedSocket.integerState0668 = BufferedSocket.integerState0668 + integerLocal47;
              MouseInput.rgbSpriteState0073.integerState0260 = MouseInput.rgbSpriteState0073.integerState0260 + 2 * integerLocal47;
              MouseInput.rgbSpriteState0073.integerState0256 = MouseInput.rgbSpriteState0073.integerState0256 + integerLocal47;
            }
            if (MouseInput.rgbSpriteState0073.integerState0260 < integerLocal41 + integerLocal19) {
              integerLocal48 = integerLocal19 + (integerLocal41 - MouseInput.rgbSpriteState0073.integerState0260);
              MouseInput.rgbSpriteState0073.integerState0256 = MouseInput.rgbSpriteState0073.integerState0256 + integerLocal48;
              integerLocal41 = integerLocal41 + integerLocal48 * 2;
              MouseInput.rgbSpriteState0073.integerState0260 = MouseInput.rgbSpriteState0073.integerState0260 + 2 * integerLocal48;
              integerLocal19 = integerLocal19 + integerLocal48;
              ValidationStatusIcon.integerState0240 = ValidationStatusIcon.integerState0240 - integerLocal48;
              BufferedSocket.integerState0668 = BufferedSocket.integerState0668 + integerLocal48;
            }
            MouseInput.rgbSpriteState0073.normalizeCanvas();
            rgbSpriteLocal21 = new RgbSprite(MouseInput.rgbSpriteState0073.integerState0254, MouseInput.rgbSpriteState0073.integerState0260);
            rgbSpriteLocal21.bindAsRenderTarget();
            AppletPageNavigation.bitmapFontState0002.drawParagraph(stringLocal25, PointerAndDialogHitTestState.integerState0591, BufferedSocket.integerState0668, UiComponent.integerState0106, SecondaryNodeHashTable.integerState0543, 16777215, -1, 1, 1, AppletPageNavigation.bitmapFontState0002.integerState0518 + AppletPageNavigation.bitmapFontState0002.integerState0523);
            MatchingFieldValidator.outlineSpriteRegion(3, 1, 0, 2, rgbSpriteLocal21, 0, rgbSpriteLocal21.integerState0254, rgbSpriteLocal21.integerState0260);
            MouseInput.rgbSpriteState0073.bindAsRenderTarget();
            rgbSpriteLocal21.draw(0, 0);
            SceneWidget.rgbSpriteState0068 = new RgbSprite(640, 480);
            SceneWidget.rgbSpriteState0068.bindAsRenderTarget();
            MouseInput.rgbSpriteState0073.drawRotated((MouseInput.rgbSpriteState0073.integerState0254 >> 1) + CachedArchiveSource.integerState0429, (MouseInput.rgbSpriteState0073.integerState0260 >> 1) + ValidationStatusIcon.integerState0240, ProxyAuthenticationRequiredException.integerState0125, 4096);
            MouseInput.rgbSpriteState0073 = null;
            SceneWidget.rgbSpriteState0068.trimTransparentBorders();
            SoftwareRaster.setRasterBuffer(integerArrayLocal29, integerLocal32, integerLocal37);
            SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
          }
          if (KeyboardInputHandler.stringState0358 != null &&
            null != LobbyActionsAndArtworkSupport.bitmapFontState0007) {
            integerArrayLocal30 = SoftwareRaster.integerArrayState0063;
            integerLocal33 = SoftwareRaster.integerState0285;
            integerLocal38 = SoftwareRaster.integerState0284;
            SoftwareRaster.saveClip(LoginPanel.integerArrayState0055);
            rgbSpriteLocal26 = new RgbSprite(412, 43);
            stringLocal27 = NodeHashTableIterator.substituteIndexedPlaceholders(122, NameSuggestionsPanel.stringState0111, new String[]{KeyboardInputHandler.stringState0358});
            KeyboardInputHandler.stringState0358 = null;
            rgbSpriteLocal26.bindAsRenderTarget();
            LobbyActionsAndArtworkSupport.bitmapFontState0007.drawParagraph(stringLocal27, 3, 3, rgbSpriteLocal26.integerState0258 - 6, rgbSpriteLocal26.integerState0255 - 6, 16777215, -1, 0, 1, LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0518 + LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0523);
            MatchingFieldValidator.outlineSpriteRegion(3, 1, 0, 2, rgbSpriteLocal26, 0, rgbSpriteLocal26.integerState0258, rgbSpriteLocal26.integerState0255);
            PlayerBoardUpdateQueue.rgbSpriteState0030.bindAsRenderTarget();
            rgbSpriteLocal26.draw(-PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0259 + 199, -PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0256 + 83);
            SoftwareRaster.setRasterBuffer(integerArrayLocal30, integerLocal33, integerLocal38);
            SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
          }
          if (LobbyPacketAndAccountSupport.rgbSpriteState0040 != null &&
            LobbyActionsAndArtworkSupport.bitmapFontState0007 != null) {
            integerArrayLocal31 = SoftwareRaster.integerArrayState0063;
            integerLocal34 = SoftwareRaster.integerState0285;
            integerLocal39 = SoftwareRaster.integerState0284;
            SoftwareRaster.saveClip(LoginPanel.integerArrayState0055);
            integerLocal15 = 6 + LobbyActionsAndArtworkSupport.bitmapFontState0007.maxLineWidth(ModalDialogHost.stringState0297, 640);
            integerLocal40 = 20 + (integerLocal15 + LobbyPacketAndAccountSupport.rgbSpriteState0040.integerState0254);
            integerLocal42 = -(integerLocal40 / 2) + 427;
            integerLocal44 = 20 + (integerLocal42 + LobbyPacketAndAccountSupport.rgbSpriteState0040.integerState0254);
            PlayerBoardUpdateQueue.rgbSpriteState0030.bindAsRenderTarget();
            LobbyActionsAndArtworkSupport.bitmapFontState0007.drawString(ModalDialogHost.stringState0297, integerLocal44 - PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0259, LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0523 + (LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0518 + (-PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0256 + 155)), 16777215, -1);
            MatchingFieldValidator.outlineSpriteRegion(3, 1, -PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0259 + (integerLocal44 - 4), integerArgument1 ^ 388, PlayerBoardUpdateQueue.rgbSpriteState0030, -PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0256 + 155, integerLocal15, 50);
            integerLocal45 = -PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0256 + 155 - (-LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0518 - 3 + LobbyPacketAndAccountSupport.rgbSpriteState0040.integerState0260 - LobbyActionsAndArtworkSupport.bitmapFontState0007.integerState0523) / 2;
            LobbyPacketAndAccountSupport.rgbSpriteState0040.draw(integerLocal42 - PlayerBoardUpdateQueue.rgbSpriteState0030.integerState0259, integerLocal45);
            SoftwareRaster.setRasterBuffer(integerArrayLocal31, integerLocal34, integerLocal39);
            SoftwareRaster.restoreClip(LoginPanel.integerArrayState0055);
            LobbyPacketAndAccountSupport.rgbSpriteState0040 = null;
          }
          SoftwareRaster.saveClip(LoginPanel.integerArrayState0055);
          if (integerArgument1 != 390) {
            StartupArchiveLoadStep.clearStaticReferences((byte) 100);
          }
          SoftwareRaster.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, ProgressDialog.integerState0673, SceneWidget.integerState0909);
          SoftwareRaster.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, ProgressDialog.integerState0673, SceneWidget.integerState0909);
          if (null != DialogMessagePane.rgbSpriteState0012) {
            DialogMessagePane.rgbSpriteState0012.draw(0, 0);
          }
          if (null != LobbyPanelTransitions.rgbSpriteState0019) {
            LobbyPanelTransitions.rgbSpriteState0019.draw(0, 0);
          }
          PlayerBoardUpdateQueue.rgbSpriteState0030.draw(0, 0);
          if (null != SceneWidget.rgbSpriteState0068) {
            SceneWidget.rgbSpriteState0068.draw(0, 0);
          }
          if (RichTextLayout.rgbSpriteState0015 != null &&
            null != WidgetThemeAndTooltipRenderer.rgbSpriteState0008) {
            RichTextLayout.rgbSpriteState0015.draw(231, 390);
            rgbSpriteLocal10 = NetworkArchiveRequest.rgbSpriteState0043;
            if (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 0) {
              rgbSpriteLocal10 = AsyncUrlDownload.rgbSpriteState0037;
            }
            rgbSpriteLocal10.draw(0, 0);
            stackIntegerLocal1 = AccountDialogAndChatSupport.integerState0682;
            if (0 == ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754) {
              stackIntegerLocal2 = 4;
            } else {
              stackIntegerLocal2 = 3;
            }
            integerLocal35 = (LocalPlayerAndMenuState.getFixedPointSine(stackIntegerLocal1 << stackIntegerLocal2, (byte) -122) * 40 >> 16) + 40;
            if (integerLocal35 > 0) {
              RichTextLayout.rgbSpriteState0015.drawAdditive(230, 389, integerLocal35);
              RichTextLayout.rgbSpriteState0015.drawAdditive(232, 389, integerLocal35);
              RichTextLayout.rgbSpriteState0015.drawAdditive(232, 391, integerLocal35);
              RichTextLayout.rgbSpriteState0015.drawAdditive(230, 391, integerLocal35);
              rgbSpriteLocal10.drawAdditive(1, 1, integerLocal35);
              rgbSpriteLocal10.drawAdditive(-1, 1, integerLocal35);
              rgbSpriteLocal10.drawAdditive(1, -1, integerLocal35);
              rgbSpriteLocal10.drawAdditive(-1, -1, integerLocal35);
            }
            stackIntegerLocal3 = LoginAndBoardViewState.integerState0151;
            stackIntegerLocal4 = MenuSelectionInput.integerState0751;
            stackBooleanLocal5 = (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 0);
            LobbySocialTabs.drawMembershipBenefitsButton(stackIntegerLocal3, stackIntegerLocal4, stackBooleanLocal5, 40);
          }
          if (null != RichTextLayout.rgbSpriteState0015 &&
            WidgetThemeAndTooltipRenderer.rgbSpriteState0008 != null) {
            RichTextLayout.rgbSpriteState0015.draw(434, 390);
            GzipDecompressor.rgbSpriteState0031.draw(0, 0);
            if (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 1) {
              LobbyContactRow.recolorGreenPixelsInClip(31, 436, 7 * RichTextLayout.rgbSpriteState0015.integerState0255 / 12, 392, 64, -4 + RichTextLayout.rgbSpriteState0015.integerState0258);
            }
            stackIntegerLocal6 = MenuSelectionInput.integerState0753;
            stackIntegerLocal7 = SecondaryNodeDequeIterator.integerState0138;
            stackBooleanLocal8 = (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 1);
            LobbySocialTabs.drawMembershipBenefitsButton(stackIntegerLocal6, stackIntegerLocal7, stackBooleanLocal8, 40);
          }
          if (null != SoundAndChatReportSupport.rgbSpriteState0017) {
            integerLocal11 = -(SoundAndChatReportSupport.rgbSpriteState0017.integerState0260 / 2) + 357;
            SoundAndChatReportSupport.rgbSpriteState0017.draw(-SoundAndChatReportSupport.rgbSpriteState0017.integerState0254 + 269, integerLocal11);
            MatchSeedAndInterfaceState.rgbSpriteState0028.draw(586, integerLocal11);
            if (integerLocal11 < PointerAndDialogHitTestState.integerState0590 &&
              integerLocal11 + SoundAndChatReportSupport.rgbSpriteState0017.integerState0255 > PointerAndDialogHitTestState.integerState0590) {
              integerLocal36 = (40 * LocalPlayerAndMenuState.getFixedPointSine(AccountDialogAndChatSupport.integerState0682 << 4, (byte) -122) >> 16) + 40;
              if (0 < integerLocal36) {
                if (HashNode.integerState0069 > 269 - SoundAndChatReportSupport.rgbSpriteState0017.integerState0258 &&
                  HashNode.integerState0069 < 269) {
                  SoundAndChatReportSupport.rgbSpriteState0017.drawAdditive(-SoundAndChatReportSupport.rgbSpriteState0017.integerState0254 + 269 - 1, integerLocal11 - 1, integerLocal36);
                  SoundAndChatReportSupport.rgbSpriteState0017.drawAdditive(1 + (269 - SoundAndChatReportSupport.rgbSpriteState0017.integerState0254), -1 + integerLocal11, integerLocal36);
                  SoundAndChatReportSupport.rgbSpriteState0017.drawAdditive(-SoundAndChatReportSupport.rgbSpriteState0017.integerState0254 + 269 - 1, 1 + integerLocal11, integerLocal36);
                  SoundAndChatReportSupport.rgbSpriteState0017.drawAdditive(-SoundAndChatReportSupport.rgbSpriteState0017.integerState0254 + 269 + 1, integerLocal11 + 1, integerLocal36);
                } else {
                  if (586 < HashNode.integerState0069) {
                    if (586 + SoundAndChatReportSupport.rgbSpriteState0017.integerState0258 <= HashNode.integerState0069) {
                      StartupScreenshotAndLobbySupport.drawStartupScreenshotCarousel(73);
                      ObjectCacheEntry.rgbSpriteArrayState0031[KeyboardEventState.integerState0930].draw(269, 340);
                      return;
                    }
                    MatchSeedAndInterfaceState.rgbSpriteState0028.drawAdditive(585, -1 + integerLocal11, integerLocal36);
                    MatchSeedAndInterfaceState.rgbSpriteState0028.drawAdditive(587, -1 + integerLocal11, integerLocal36);
                    MatchSeedAndInterfaceState.rgbSpriteState0028.drawAdditive(585, 1 + integerLocal11, integerLocal36);
                    MatchSeedAndInterfaceState.rgbSpriteState0028.drawAdditive(587, 1 + integerLocal11, integerLocal36);
                  }
                }
              }
            }
          }
          StartupScreenshotAndLobbySupport.drawStartupScreenshotCarousel(73);
          ObjectCacheEntry.rgbSpriteArrayState0031[KeyboardEventState.integerState0930].draw(269, 340);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal49) {
          caughtExceptionLocal9 = caughtParameterLocal49;
          runtimeExceptionLocal12 = caughtExceptionLocal9;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal12), "pb.A(" + integerArgument1 + ')');
        }
    }

    final static void loadStartupLogoMeshesAndMaterials(ResourceArchive resourceArchiveArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        VertexMesh mixedSupport138Local3 = null;
        int[] integerArrayLocal4 = null;
        int integerLocal5 = 0;
        CipherPacketBuffer cipherPacketBufferLocal6 = null;
        int integerLocal7 = 0;
        CipherPacketBuffer cipherPacketBufferLocal8 = null;
        RuntimeException stackRuntimeExceptionLocal9 = null;
        StringBuilder stackStringBuilderLocal10 = null;
        String stackStringLocal11 = null;
        RuntimeException caughtExceptionLocal12 = null;
        RuntimeException runtimeExceptionLocal13 = null;
        int integerLocal14;
        integerLocal5 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          cipherPacketBufferLocal6 = new CipherPacketBuffer(resourceArchiveArgument1.getFileByName(0, "", "logo.fo3d"));
          cipherPacketBufferLocal8 = cipherPacketBufferLocal6;
          integerLocal1 = cipherPacketBufferLocal8.readUnsignedByte((byte) -124);
          cipherPacketBufferLocal8.beginBitAccess((byte) -108);
          MatchSeedAndInterfaceState.clientExceptionArrayState0001 = ReturnedShape.decodeStartupLogoMaterials(122, cipherPacketBufferLocal8);
          NameSuggestionsPanel.integerArrayArrayState0006 = new int[integerLocal1][];
          ContextualClientException.mixedSupport138ArrayState0001 = new VertexMesh[integerLocal1];
          for (integerLocal2 = 0; integerLocal2 < integerLocal1; integerLocal2++) {
            ContextualClientException.mixedSupport138ArrayState0001[integerLocal2] = ModelDecodingAndLobbyLabels.decodePackedLogoMesh(-128, cipherPacketBufferLocal6);
          }
          cipherPacketBufferLocal8.endBitAccess((byte) -124);
          if (integerArgument2 >= -1) {
            stringState0406 = (String) null;
          }
          integerLocal7 = 0;
          integerLocal14 = integerLocal7;
          while (integerLocal1 > integerLocal7) {
            mixedSupport138Local3 = ContextualClientException.mixedSupport138ArrayState0001[integerLocal7];
            mixedSupport138Local3.scaleVertices(6, 6, (byte) 31, 6, 1);
            mixedSupport138Local3.computeVertexBounds(-14200);
            integerArrayLocal4 = new int[]{mixedSupport138Local3.integerState0849 + mixedSupport138Local3.integerState0851 >> 1, mixedSupport138Local3.integerState0852 + mixedSupport138Local3.integerState0850 >> 1, mixedSupport138Local3.integerState0853 + mixedSupport138Local3.integerState0854 >> 1};
            NameSuggestionsPanel.integerArrayArrayState0006[integerLocal7] = integerArrayLocal4;
            mixedSupport138Local3.translateVertices((byte) -111, -integerArrayLocal4[0], -integerArrayLocal4[1], -integerArrayLocal4[2]);
            integerLocal7++;
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal15) {
          caughtExceptionLocal12 = caughtParameterLocal15;
          runtimeExceptionLocal13 = caughtExceptionLocal12;
          stackRuntimeExceptionLocal9 = runtimeExceptionLocal13;
          stackStringBuilderLocal10 = new StringBuilder().append("pb.B(");
          if (resourceArchiveArgument1 == null) {
            stackStringLocal11 = "null";
          } else {
            stackStringLocal11 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal9), ((StringBuilder) (Object) stackStringBuilderLocal10).append(stackStringLocal11).append(',').append(integerArgument2).append(')').toString());
        }
    }

    static {
        stringArrayState0028 = new String[]{"Play Stamina Mode to unlock themes for the multiplayer game!", "<%0> of <%1> themes unlocked for multiplayer - play Stamina Mode to unlock up to 4!", "<%0> of <%1> themes unlocked for multiplayer - play the Master Challenge to unlock the rest!", "All themes unlocked for multiplayer! Can you beat your Stamina and Master Challenge highscores?"};
        stringState0405 = "Try changing the following settings:  ";
        nodeDequeState0023 = new NodeDeque();
        integerState0578 = 128;
        stringState0406 = "Reload game";
        mixedSupport048State0002 = new LoginCredentialKind(3);
    }
}
