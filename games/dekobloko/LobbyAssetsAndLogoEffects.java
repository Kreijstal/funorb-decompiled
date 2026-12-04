/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyAssetsAndLogoEffects {
    static int integerState0051;
    static RgbSprite[][] rgbSpriteArrayArrayState0002;
    static int integerState0052;
    static RgbSprite rgbSpriteState0006;
    static RgbSprite[] rgbSpriteArrayState0002;
    static int integerState0053;

    final static void buildStartupLogoGlowSprite(boolean booleanArgument1) {
        RgbSprite rgbSpriteLocal1 = null;
        RgbSprite rgbSpriteLocal2 = null;
        int integerLocal3 = 0;
        int integerLocal4 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          rgbSpriteLocal1 = new RgbSprite(540, 140);
          ValidationStatus.bindSpriteRasterBuffer(booleanArgument1, rgbSpriteLocal1);
          RasterViewport.syncRasterClip();
          SoftwareRaster.clearRaster();
          StartupLogoAndNoticeState.integerState0250 = 0;
          GameplayControls.drawStartupLogoMeshes(0);
          rgbSpriteLocal2 = rgbSpriteLocal1.copy();
          for (integerLocal3 = 0; 15 > integerLocal3; integerLocal3++) {
            rgbSpriteLocal2.drawSilhouette(-2, -2, 16777215);
            SoftwareRaster.blurRectangle(4, 4, 0, 0, 540, 140);
          }
          RichTextWidget.rgbSpriteState0045.bindAsRenderTarget();
          rgbSpriteLocal1.drawHalfSize(0, 0);
          ByteStorage.popRasterState((byte) -5);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bb.E(" + booleanArgument1 + ')');
        }
    }

    final static void clearChatOverlays(boolean booleanArgument1) {
        if (!booleanArgument1) {
          LobbyAssetsAndLogoEffects.checkStartupResourceGuard((byte) -17);
        }
        AccountRegistrationPanel.closePlayerContextMenu((byte) -121);
        ProxyAuthenticationRequiredException.clearActiveNamePrompt(booleanArgument1);
        ChatHistoryAndReportState.sceneWidgetPart007State0001 = null;
        PlayerContextMenu.setQuickChatOverlayOpen(false);
    }

    public static void clearStaticReferences(int integerArgument1) {
        rgbSpriteState0006 = null;
        rgbSpriteArrayArrayState0002 = (RgbSprite[][]) null;
        int integerLocal1 = -3 / ((integerArgument1 - 37) / 58);
        rgbSpriteArrayState0002 = null;
    }

    final static void loadLobbyInterfaceSprites(boolean booleanArgument1, ResourceArchive resourceArchiveArgument2, IndexedSprite[] indexedSpriteArrayArgument3, int[] integerArrayArgument4, ResourceArchive resourceArchiveArgument5) {
        RgbSprite[] cachedRgbSpriteArrayLocal1 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal2 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal3 = null;
        RgbSprite[] cachedRgbSpriteArrayLocal4 = null;
        IndexedSprite[] indexedSpriteArrayLocal5 = null;
        IndexedSprite[] indexedSpriteArrayLocal6 = null;
        int[] integerArrayLocal7 = null;
        int integerLocal8 = 0;
        int integerLocal9 = 0;
        int[] integerArrayLocal10 = null;
        IndexedSprite[] indexedSpriteArrayLocal11 = null;
        int[] integerArrayLocal12 = null;
        int[] integerArrayLocal13 = null;
        int[] integerArrayLocal14 = null;
        int[] integerArrayLocal15 = null;
        RuntimeException stackRuntimeExceptionLocal16 = null;
        StringBuilder stackStringBuilderLocal17 = null;
        String stackStringLocal18 = null;
        StringBuilder stackStringBuilderLocal19 = null;
        String stackStringLocal20 = null;
        StringBuilder stackStringBuilderLocal21 = null;
        String stackStringLocal22 = null;
        StringBuilder stackStringBuilderLocal23 = null;
        String stackStringLocal24 = null;
        RuntimeException caughtExceptionLocal25 = null;
        RuntimeException runtimeExceptionLocal26 = null;
        BinaryBitmapFont renderingSupport009Local27 = null;
        SceneWidget sceneWidgetLocal28 = null;
        SceneWidget sceneWidgetLocal29 = null;
        SceneWidget sceneWidgetLocal30 = null;
        SceneWidget sceneWidgetLocal31 = null;
        RgbSprite[] rgbSpriteArrayLocal32 = null;
        RgbSprite[] rgbSpriteArrayLocal33 = null;
        RgbSprite[] rgbSpriteArrayLocal34 = null;
        SceneWidget sceneWidgetLocal35 = null;
        RgbSprite[] rgbSpriteArrayLocal36 = null;
        RgbSprite[] rgbSpriteArrayLocal37 = null;
        int integerLocal38;
        int integerLocal39;
        int integerLocal40;
        integerLocal9 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          indexedSpriteArrayLocal11 = ResizableModalDialog.loadIndexedSpriteFramesByName("crowns", resourceArchiveArgument2, false, "lobby");
          indexedSpriteArrayLocal5 = indexedSpriteArrayLocal11;
          KeyboardInputHandler.integerState0530 = indexedSpriteArrayLocal11.length;
          if (indexedSpriteArrayArgument3 != null) {
            indexedSpriteArrayLocal6 = new IndexedSprite[indexedSpriteArrayArgument3.length + KeyboardInputHandler.integerState0530];
            for (integerLocal8 = 0; KeyboardInputHandler.integerState0530 > integerLocal8; integerLocal8++) {
              indexedSpriteArrayLocal6[integerLocal8] = indexedSpriteArrayLocal11[integerLocal8];
            }
            for (integerLocal40 = 0; indexedSpriteArrayArgument3.length > integerLocal40; integerLocal40++) {
              indexedSpriteArrayLocal6[integerLocal40 + KeyboardInputHandler.integerState0530] = indexedSpriteArrayArgument3[integerLocal40];
            }
            indexedSpriteArrayLocal5 = indexedSpriteArrayLocal6;
          }
          integerArrayLocal14 = new int[indexedSpriteArrayLocal5.length];
          integerArrayLocal12 = integerArrayLocal14;
          integerArrayLocal10 = integerArrayLocal12;
          integerArrayLocal15 = integerArrayLocal10;
          integerArrayLocal13 = integerArrayLocal15;
          integerArrayLocal7 = integerArrayLocal13;
          for (integerLocal38 = 0; integerLocal38 < KeyboardInputHandler.integerState0530; integerLocal38++) {
            integerArrayLocal14[integerLocal38] = 10;
          }
          if (indexedSpriteArrayArgument3 != null) {
            if (integerArrayArgument4 != null) {
              for (integerLocal39 = 0; indexedSpriteArrayArgument3.length > integerLocal39; integerLocal39++) {
                integerArrayLocal7[integerLocal39 + KeyboardInputHandler.integerState0530] = integerArrayArgument4[integerLocal39];
              }
            } else {
              for (integerLocal39 = 0; integerLocal39 < indexedSpriteArrayArgument3.length; integerLocal39++) {
                integerArrayLocal7[integerLocal39 + KeyboardInputHandler.integerState0530] = indexedSpriteArrayArgument3[integerLocal39].integerState0423;
              }
            }
          }
          GameApplet.integerState0292 = 2;
          ComponentContainer.integerState0377 = 15;
          MouseInput.integerState0928 = 11;
          SecondaryNodeHashTable.integerState0540 = 4;
          LobbyConnectionAndDisplaySupport.integerState0335 = 2;
          renderingSupport009Local27 = AccountValidationResult.loadBitmapFontByName("largefont", resourceArchiveArgument5, resourceArchiveArgument2, (byte) 91, "lobby");
          MatchOptionsAndSpecialTileArt.renderingSupport009State0006 = AccountValidationResult.loadBitmapFontByName("generalfont", resourceArchiveArgument5, resourceArchiveArgument2, (byte) 121, "lobby");
          TextLineMetrics.renderingSupport009State0004 = AccountValidationResult.loadBitmapFontByName("chatfont", resourceArchiveArgument5, resourceArchiveArgument2, (byte) 102, "lobby");
          renderingSupport009Local27.setInlineSprites(indexedSpriteArrayLocal5, integerArrayLocal15);
          MatchOptionsAndSpecialTileArt.renderingSupport009State0006.setInlineSprites(indexedSpriteArrayLocal5, integerArrayLocal15);
          TextLineMetrics.renderingSupport009State0004.setInlineSprites(indexedSpriteArrayLocal5, integerArrayLocal15);
          sceneWidgetLocal28 = new SceneWidget(0L, (SceneWidget) null);
          sceneWidgetLocal28.integerState0908 = ComponentContainer.integerState0377;
          sceneWidgetLocal28.integerState0910 = 16777215;
          sceneWidgetLocal28.bitmapFontState0020 = (BitmapFont) ((Object) renderingSupport009Local27);
          sceneWidgetLocal29 = sceneWidgetLocal28;
          sceneWidgetLocal28.integerState0885 = 1;
          sceneWidgetLocal29.integerState0916 = 1;
          sceneWidgetLocal30 = new SceneWidget(0L, (SceneWidget) null);
          sceneWidgetLocal30.integerState0908 = ComponentContainer.integerState0377;
          sceneWidgetLocal30.integerState0910 = 16777215;
          sceneWidgetLocal30.bitmapFontState0020 = (BitmapFont) ((Object) MatchOptionsAndSpecialTileArt.renderingSupport009State0006);
          sceneWidgetLocal31 = sceneWidgetLocal30;
          sceneWidgetLocal30.integerState0885 = 1;
          sceneWidgetLocal31.integerState0916 = 1;
          TranslatedUiText.sceneWidgetState0086 = new SceneWidget(0L, sceneWidgetLocal28);
          TranslatedUiText.sceneWidgetState0086.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 116, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "heading"));
          QuickChatAndWidgetSupport.sceneWidgetState0146 = new SceneWidget(0L, (SceneWidget) null);
          QuickChatAndWidgetSupport.sceneWidgetState0146.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(false, 120, false, 8421504, 4210752, -26198);
          ProxyAuthenticationRequiredException.sceneWidgetState0017 = new SceneWidget(0L, (SceneWidget) null);
          ProxyAuthenticationRequiredException.sceneWidgetState0017.rgbSpriteArrayState0033 = RichTextLayout.buildGradientNineSliceFrame(1, -20982, 3, 114, 6316128, 6316128);
          RootInterfaceState.sceneWidgetState0002 = new SceneWidget(0L, (SceneWidget) null);
          RootInterfaceState.sceneWidgetState0002.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 126, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "popup"));
          rgbSpriteArrayLocal32 = TileSpriteRenderer.useFullSpriteBounds((byte) 118, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "popup_mouseover"));
          rgbSpriteArrayLocal33 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "button");
          rgbSpriteArrayLocal34 = TileSpriteRenderer.useFullSpriteBounds((byte) 119, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "tab_active"));
          MatchOptionsAndSpecialTileArt.sceneWidgetState0119 = new SceneWidget(0L, sceneWidgetLocal28);
          MatchOptionsAndSpecialTileArt.sceneWidgetState0119.rgbSpriteArrayState0033 = rgbSpriteArrayLocal34;
          FullscreenStatusDialog.sceneWidgetState0053 = new SceneWidget(0L, (SceneWidget) null);
          FullscreenStatusDialog.sceneWidgetState0053.rgbSpriteState0070 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "closebutton", "lobby", 8192);
          FullscreenStatusDialog.sceneWidgetState0053.rgbSpriteState0067 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "closebutton_mouseover", "lobby", 8192);
          ArchiveContainerDecoder.sceneWidgetState0051 = new SceneWidget(0L, sceneWidgetLocal28);
          ArchiveContainerDecoder.sceneWidgetState0051.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(true, 40, true, 3815994, 2039583, -26198);
          MenuEffectsAndRankingRequests.sceneWidgetState0029 = new SceneWidget(0L, sceneWidgetLocal30);
          MenuEffectsAndRankingRequests.sceneWidgetState0029.integerState0893 = 2;
          MenuEffectsAndRankingRequests.sceneWidgetState0029.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(false, 30, true, 3815994, 2039583, -26198);
          ModalDialog.sceneWidgetState0008 = new SceneWidget(0L, sceneWidgetLocal30);
          ModalDialog.sceneWidgetState0008.integerState0893 = 2;
          ModalDialog.sceneWidgetState0008.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(false, 30, false, 3815994, 2039583, -26198);
          ArchiveNetworkClient.sceneWidgetState0018 = new SceneWidget(0L, sceneWidgetLocal30);
          ArchiveNetworkClient.sceneWidgetState0018.integerState0893 = 2;
          ArchiveNetworkClient.sceneWidgetState0018.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(true, 30, false, 3815994, 2039583, -26198);
          StrongObjectCacheEntry.sceneWidgetState0125 = new SceneWidget(0L, (SceneWidget) null);
          StrongObjectCacheEntry.sceneWidgetState0125.bitmapFontState0020 = (BitmapFont) ((Object) MatchOptionsAndSpecialTileArt.renderingSupport009State0006);
          StrongObjectCacheEntry.sceneWidgetState0125.integerState0908 = ComponentContainer.integerState0377;
          StrongObjectCacheEntry.sceneWidgetState0125.integerState0885 = 1;
          StrongObjectCacheEntry.sceneWidgetState0125.integerState0910 = 13421772;
          NameSuggestionsPanel.sceneWidgetState0019 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          NameSuggestionsPanel.sceneWidgetState0019.integerState0912 = 8421504;
          NameSuggestionsPanel.sceneWidgetState0019.integerState0906 = 16777215;
          NameSuggestionsPanel.sceneWidgetState0019.integerState0889 = 16777215;
          NameSuggestionsPanel.sceneWidgetState0019.integerState0910 = 16764006;
          NameSuggestionsPanel.sceneWidgetState0019.integerState0899 = 16777215;
          sceneWidgetLocal35 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
          sceneWidgetLocal35.integerState0908 = ComponentContainer.integerState0377;
          sceneWidgetLocal35.integerState0910 = 16777215;
          sceneWidgetLocal35.bitmapFontState0020 = (BitmapFont) ((Object) renderingSupport009Local27);
          ClientPlatformUtilities.sceneWidgetState0028 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          ClientPlatformUtilities.sceneWidgetState0028.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(booleanArgument1, 16, false, 2236962, 2236962, -26198);
          ClientPlatformUtilities.sceneWidgetState0028.integerState0893 = 2;
          HighscorePlayerNameEntry.sceneWidgetState0110 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          HighscorePlayerNameEntry.sceneWidgetState0110.rgbSpriteArrayState0033 = WhirlpoolHasher.createGradientPanelSprites(false, 16, false, 1513239, 1513239, -26198);
          HighscorePlayerNameEntry.sceneWidgetState0110.integerState0893 = 2;
          ClientPlatformUtilities.sceneWidgetState0027 = new SceneWidget(0L, ClientPlatformUtilities.sceneWidgetState0028);
          ClientPlatformUtilities.sceneWidgetState0027.inheritDefinedStyleProperties(-118, NameSuggestionsPanel.sceneWidgetState0019);
          AbstractSprite.sceneWidgetState0040 = new SceneWidget(0L, HighscorePlayerNameEntry.sceneWidgetState0110);
          AbstractSprite.sceneWidgetState0040.inheritDefinedStyleProperties(-125, NameSuggestionsPanel.sceneWidgetState0019);
          rgbSpriteArrayLocal36 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "button_mouseover");
          ClientInputAndArtworkState.sceneWidgetPart002State0001 = new PopupActionMenu(RootInterfaceState.sceneWidgetState0002, rgbSpriteArrayLocal32, StrongObjectCacheEntry.sceneWidgetState0125, NameSuggestionsPanel.sceneWidgetState0019, 3, 2, LobbyConnectionAndDisplaySupport.integerState0335, 3, ComponentContainer.integerState0377);
          AchievementPopupEntry.sceneWidgetState0128 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
          AchievementPopupEntry.sceneWidgetState0128.rgbSpriteArrayState0035 = rgbSpriteArrayLocal36;
          AchievementPopupEntry.sceneWidgetState0128.integerState0902 = 1;
          AchievementPopupEntry.sceneWidgetState0128.integerState0901 = 1;
          AchievementPopupEntry.sceneWidgetState0128.rgbSpriteArrayState0033 = rgbSpriteArrayLocal33;
          AchievementPopupEntry.sceneWidgetState0128.integerState0884 = 1;
          AchievementPopupEntry.sceneWidgetState0128.integerState0913 = 1;
          AchievementPopupEntry.sceneWidgetState0128.rgbSpriteArrayState0036 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "button_mouseheld");
          AchievementPopupEntry.sceneWidgetState0128.rgbSpriteArrayState0032 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "button_active");
          AchievementPopupEntry.sceneWidgetState0128.rgbSpriteArrayState0034 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "button_disabled");
          AchievementPopupEntry.sceneWidgetState0128.integerState0916 = 1;
          GameMenuOption.sceneWidgetState0022 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
          GameMenuOption.sceneWidgetState0022.integerState0916 = 1;
          GameMenuOption.sceneWidgetState0022.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 125, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "tab_inactive"));
          GameMenuOption.sceneWidgetState0022.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 126, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "tab_mouseover"));
          GameMenuOption.sceneWidgetState0022.rgbSpriteArrayState0032 = rgbSpriteArrayLocal34;
          TileSpriteAssets.sceneWidgetState0026 = new SceneWidget(0L, (SceneWidget) null);
          TileSpriteAssets.sceneWidgetState0026.rgbSpriteArrayState0033 = RichTextLayout.buildGradientNineSliceFrame(-1, -20982, 3, 206, 1127256, 1856141);
          DelayedInboundPacket.sceneWidgetState0005 = new SceneWidget(0L, (SceneWidget) null);
          DelayedInboundPacket.sceneWidgetState0005.rgbSpriteArrayState0033 = RichTextLayout.buildGradientNineSliceFrame(-1, -20982, 3, 290, 6052956, 11579568);
          ContactListState.sceneWidgetState0015 = new SceneWidget(0L, sceneWidgetLocal35);
          ContactListState.sceneWidgetState0015.integerState0913 = 1;
          ContactListState.sceneWidgetState0015.integerState0884 = 1;
          ContactListState.sceneWidgetState0015.integerState0916 = 1;
          ContactListState.sceneWidgetState0015.integerState0901 = 1;
          ContactListState.sceneWidgetState0015.integerState0902 = 1;
          HighscoreSubmission.sceneWidgetState0072 = new SceneWidget(0L, ContactListState.sceneWidgetState0015);
          ComponentDecorator.sceneWidgetState0077 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
          ComponentDecorator.sceneWidgetState0077.integerState0916 = 1;
          ComponentDecorator.sceneWidgetState0077.integerState0913 = 1;
          ComponentDecorator.sceneWidgetState0077.integerState0901 = 1;
          ComponentDecorator.sceneWidgetState0077.integerState0902 = 1;
          ComponentDecorator.sceneWidgetState0077.integerState0884 = 1;
          AnimatedMenuBackground.sceneWidgetState0076 = new SceneWidget(0L, ComponentDecorator.sceneWidgetState0077);
          ProgressMessageDialog.sceneWidgetState0042 = new SceneWidget(0L, ComponentDecorator.sceneWidgetState0077);
          LobbyGameContextSupport.sceneWidgetState0047 = new SceneWidget(0L, ContactListState.sceneWidgetState0015);
          AsyncUrlDownload.sceneWidgetState0094 = new SceneWidget(0L, ComponentDecorator.sceneWidgetState0077);
          NodeDequeCursor.sceneWidgetState0104 = new SceneWidget(0L, ComponentDecorator.sceneWidgetState0077);
          MatchSeedAndInterfaceState.sceneWidgetState0073 = new SceneWidget(0L, ComponentDecorator.sceneWidgetState0077);
          ComponentDecorator.sceneWidgetState0077.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 116, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "smallbutton"));
          ComponentDecorator.sceneWidgetState0077.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 113, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "smallbutton_mouseover"));
          cachedRgbSpriteArrayLocal1 = TileSpriteRenderer.useFullSpriteBounds((byte) 127, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "smallbutton_active"));
          ComponentDecorator.sceneWidgetState0077.rgbSpriteArrayState0032 = cachedRgbSpriteArrayLocal1;
          ComponentDecorator.sceneWidgetState0077.rgbSpriteArrayState0036 = cachedRgbSpriteArrayLocal1;
          ComponentDecorator.sceneWidgetState0077.rgbSpriteArrayState0034 = TileSpriteRenderer.useFullSpriteBounds((byte) 115, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "smallbutton_disabled"));
          HighscoreSubmission.sceneWidgetState0072.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 123, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "mediumbutton"));
          HighscoreSubmission.sceneWidgetState0072.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 117, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "mediumbutton_mouseover"));
          HighscoreSubmission.sceneWidgetState0072.rgbSpriteArrayState0036 = TileSpriteRenderer.useFullSpriteBounds((byte) 114, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "mediumbutton_mouseheld"));
          ContactListState.sceneWidgetState0015.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 120, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "bigbutton"));
          ContactListState.sceneWidgetState0015.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 114, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "bigbutton_mouseover"));
          ContactListState.sceneWidgetState0015.rgbSpriteArrayState0036 = TileSpriteRenderer.useFullSpriteBounds((byte) 123, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "bigbutton_mouseheld"));
          ContactListState.sceneWidgetState0015.rgbSpriteArrayState0034 = TileSpriteRenderer.useFullSpriteBounds((byte) 121, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "bigbutton_disabled"));
          AnimatedMenuBackground.sceneWidgetState0076.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 125, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "greenbutton"));
          AnimatedMenuBackground.sceneWidgetState0076.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 114, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "greenbutton_mouseover"));
          AnimatedMenuBackground.sceneWidgetState0076.rgbSpriteArrayState0036 = TileSpriteRenderer.useFullSpriteBounds((byte) 123, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "greenbutton_mouseheld"));
          ProgressMessageDialog.sceneWidgetState0042.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 113, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "redbutton"));
          ProgressMessageDialog.sceneWidgetState0042.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 113, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "redbutton_mouseover"));
          ProgressMessageDialog.sceneWidgetState0042.rgbSpriteArrayState0036 = TileSpriteRenderer.useFullSpriteBounds((byte) 123, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "redbutton_mouseheld"));
          LobbyGameContextSupport.sceneWidgetState0047.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 119, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "backbutton"));
          LobbyGameContextSupport.sceneWidgetState0047.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 117, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "backbutton_mouseover"));
          LobbyGameContextSupport.sceneWidgetState0047.rgbSpriteArrayState0036 = TileSpriteRenderer.useFullSpriteBounds((byte) 120, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "backbutton_mouseheld"));
          LobbyGameContextSupport.sceneWidgetState0047.rgbSpriteArrayState0034 = TileSpriteRenderer.useFullSpriteBounds((byte) 120, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "backbutton_disabled"));
          MatchSeedAndInterfaceState.sceneWidgetState0073.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 122, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "gameoptionbutton"));
          MatchSeedAndInterfaceState.sceneWidgetState0073.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 123, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "gameoptionbutton_mouseover"));
          cachedRgbSpriteArrayLocal2 = TileSpriteRenderer.useFullSpriteBounds((byte) 117, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "gameoptionbutton_active"));
          MatchSeedAndInterfaceState.sceneWidgetState0073.rgbSpriteArrayState0032 = cachedRgbSpriteArrayLocal2;
          MatchSeedAndInterfaceState.sceneWidgetState0073.rgbSpriteArrayState0036 = cachedRgbSpriteArrayLocal2;
          MatchSeedAndInterfaceState.sceneWidgetState0073.rgbSpriteArrayState0034 = TileSpriteRenderer.useFullSpriteBounds((byte) 114, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "gameoptionbutton_disabled"));
          AsyncUrlDownload.sceneWidgetState0094.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 124, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatbutton"));
          AsyncUrlDownload.sceneWidgetState0094.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 114, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatbutton_mouseover"));
          cachedRgbSpriteArrayLocal3 = TileSpriteRenderer.useFullSpriteBounds((byte) 125, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatbutton_active"));
          AsyncUrlDownload.sceneWidgetState0094.rgbSpriteArrayState0032 = cachedRgbSpriteArrayLocal3;
          AsyncUrlDownload.sceneWidgetState0094.rgbSpriteArrayState0036 = cachedRgbSpriteArrayLocal3;
          NodeDequeCursor.sceneWidgetState0104.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 124, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatfilterbutton"));
          NodeDequeCursor.sceneWidgetState0104.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 125, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatfilterbutton_mouseover"));
          cachedRgbSpriteArrayLocal4 = TileSpriteRenderer.useFullSpriteBounds((byte) 126, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "chatfilterbutton_active"));
          NodeDequeCursor.sceneWidgetState0104.rgbSpriteArrayState0032 = cachedRgbSpriteArrayLocal4;
          NodeDequeCursor.sceneWidgetState0104.rgbSpriteArrayState0036 = cachedRgbSpriteArrayLocal4;
          rgbSpriteArrayLocal37 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "checkbox");
          DialWidgetPainter.sceneWidgetPart003State0001 = new LabeledCheckboxWidget(0L, rgbSpriteArrayLocal37[1], rgbSpriteArrayLocal37[0], 1, NameSuggestionsPanel.sceneWidgetState0019, (String) null);
          TextLayout.sceneWidgetState0011 = new SceneWidget(0L, (SceneWidget) null);
          TextLayout.sceneWidgetState0011.rgbSpriteArrayState0033 = NodeDeque.createSingleTileFrameSprites(DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "slideregion", "lobby", 8192), 32169);
          TextLayout.sceneWidgetState0011.rgbSpriteArrayState0035 = NodeDeque.createSingleTileFrameSprites(DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "slideregion_mouseover", "lobby", 8192), 32169);
          TextLayout.sceneWidgetState0011.rgbSpriteArrayState0036 = NodeDeque.createSingleTileFrameSprites(DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "slideregion_mouseheld", "lobby", 8192), 32169);
          TextLayout.sceneWidgetState0011.rgbSpriteArrayState0034 = NodeDeque.createSingleTileFrameSprites(DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "slideregion_disabled", "lobby", 8192), 32169);
          IntrusiveNodeHashTable.sceneWidgetState0088 = new SceneWidget(0L, (SceneWidget) null);
          IntrusiveNodeHashTable.sceneWidgetState0088.rgbSpriteArrayState0033 = TileSpriteRenderer.useFullSpriteBounds((byte) 122, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "dragbar"));
          IntrusiveNodeHashTable.sceneWidgetState0088.rgbSpriteArrayState0035 = TileSpriteRenderer.useFullSpriteBounds((byte) 118, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "dragbar_mouseover"));
          IntrusiveNodeHashTable.sceneWidgetState0088.rgbSpriteArrayState0036 = TileSpriteRenderer.useFullSpriteBounds((byte) 118, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "dragbar_mouseheld"));
          IntrusiveNodeHashTable.sceneWidgetState0088.rgbSpriteArrayState0034 = TileSpriteRenderer.useFullSpriteBounds((byte) 124, InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument2, "lobby", "dragbar_disabled"));
          LobbyPacketAndAccountSupport.sceneWidgetState0096 = new SceneWidget(0L, (SceneWidget) null);
          LobbyPacketAndAccountSupport.sceneWidgetState0096.rgbSpriteState0070 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "upbutton", "lobby", 8192);
          LobbyPacketAndAccountSupport.sceneWidgetState0096.rgbSpriteState0067 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "upbutton_mouseover", "lobby", 8192);
          LobbyPacketAndAccountSupport.sceneWidgetState0096.rgbSpriteState0066 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "upbutton_mouseheld", "lobby", 8192);
          LobbyPacketAndAccountSupport.sceneWidgetState0096.rgbSpriteState0065 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "upbutton_disabled", "lobby", 8192);
          DisplayNameSelectionPanel.sceneWidgetState0014 = new SceneWidget(0L, (SceneWidget) null);
          DisplayNameSelectionPanel.sceneWidgetState0014.rgbSpriteState0070 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "downbutton", "lobby", 8192);
          DisplayNameSelectionPanel.sceneWidgetState0014.rgbSpriteState0067 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "downbutton_mouseover", "lobby", 8192);
          DisplayNameSelectionPanel.sceneWidgetState0014.rgbSpriteState0066 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "downbutton_mouseheld", "lobby", 8192);
          DisplayNameSelectionPanel.sceneWidgetState0014.rgbSpriteState0065 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument2, "downbutton_disabled", "lobby", 8192);
          ClientNoticeAndTextTables.sceneWidgetPart006State0002 = new VerticalScrollbar(0L, LobbyPacketAndAccountSupport.sceneWidgetState0096, DisplayNameSelectionPanel.sceneWidgetState0014, TextLayout.sceneWidgetState0011, IntrusiveNodeHashTable.sceneWidgetState0088);
          DropTargetWidgetContainer.sceneWidgetPart010State0002 = new LobbyListPane(0L, (SceneWidget) null, AccountFormSupport.sceneWidgetState0038, ClientNoticeAndTextTables.sceneWidgetPart006State0002, ComponentDecorator.sceneWidgetState0077, (String) null, (String) null);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal41) {
          caughtExceptionLocal25 = caughtParameterLocal41;
          runtimeExceptionLocal26 = caughtExceptionLocal25;
          stackRuntimeExceptionLocal16 = runtimeExceptionLocal26;
          stackStringBuilderLocal17 = new StringBuilder().append("bb.C(").append(booleanArgument1).append(',');
          if (resourceArchiveArgument2 == null) {
            stackStringLocal18 = "null";
          } else {
            stackStringLocal18 = "{...}";
          }
          stackStringBuilderLocal19 = ((StringBuilder) (Object) stackStringBuilderLocal17).append(stackStringLocal18).append(',');
          if (indexedSpriteArrayArgument3 == null) {
            stackStringLocal20 = "null";
          } else {
            stackStringLocal20 = "{...}";
          }
          stackStringBuilderLocal21 = ((StringBuilder) (Object) stackStringBuilderLocal19).append(stackStringLocal20).append(',');
          if (integerArrayArgument4 == null) {
            stackStringLocal22 = "null";
          } else {
            stackStringLocal22 = "{...}";
          }
          stackStringBuilderLocal23 = ((StringBuilder) (Object) stackStringBuilderLocal21).append(stackStringLocal22).append(',');
          if (resourceArchiveArgument5 == null) {
            stackStringLocal24 = "null";
          } else {
            stackStringLocal24 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal16), ((StringBuilder) (Object) stackStringBuilderLocal23).append(stackStringLocal24).append(')').toString());
        }
    }

    final static RgbSprite[] loadNineSliceSpritesByName(int integerArgument1, String stringArgument2, ResourceArchive resourceArchiveArgument3, String stringArgument4) {
        RgbSprite[] rgbSpriteArrayLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        RgbSprite[] rgbSpriteArrayLocal3 = null;
        RgbSprite[] stackRgbSpriteArrayLocal4 = null;
        RgbSprite[] stackRgbSpriteArrayLocal5 = null;
        RuntimeException stackRuntimeExceptionLocal6 = null;
        StringBuilder stackStringBuilderLocal7 = null;
        String stackStringLocal8 = null;
        StringBuilder stackStringBuilderLocal9 = null;
        String stackStringLocal10 = null;
        StringBuilder stackStringBuilderLocal11 = null;
        String stackStringLocal12 = null;
        RuntimeException caughtExceptionLocal13 = null;
        try {
          rgbSpriteArrayLocal3 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(integerArgument1 ^ 18144, resourceArchiveArgument3, stringArgument2, stringArgument4);
          rgbSpriteArrayLocal1 = rgbSpriteArrayLocal3;
          rgbSpriteArrayLocal3[1].integerState0254 = rgbSpriteArrayLocal3[1].integerState0258;
          rgbSpriteArrayLocal3[3].integerState0260 = rgbSpriteArrayLocal3[3].integerState0255;
          rgbSpriteArrayLocal3[7].integerState0254 = rgbSpriteArrayLocal3[7].integerState0258;
          if (integerArgument1 != 18064) {
            stackRgbSpriteArrayLocal4 = (RgbSprite[]) null;
            return stackRgbSpriteArrayLocal4;
          }
          rgbSpriteArrayLocal3[5].integerState0260 = rgbSpriteArrayLocal3[5].integerState0255;
          stackRgbSpriteArrayLocal5 = rgbSpriteArrayLocal1;
          return stackRgbSpriteArrayLocal5;
        } catch (java.lang.RuntimeException caughtParameterLocal14) {
          caughtExceptionLocal13 = caughtParameterLocal14;
          runtimeExceptionLocal2 = caughtExceptionLocal13;
          stackRuntimeExceptionLocal6 = runtimeExceptionLocal2;
          stackStringBuilderLocal7 = new StringBuilder().append("bb.F(").append(integerArgument1).append(',');
          if (stringArgument2 == null) {
            stackStringLocal8 = "null";
          } else {
            stackStringLocal8 = "{...}";
          }
          stackStringBuilderLocal9 = ((StringBuilder) (Object) stackStringBuilderLocal7).append(stackStringLocal8).append(',');
          if (resourceArchiveArgument3 == null) {
            stackStringLocal10 = "null";
          } else {
            stackStringLocal10 = "{...}";
          }
          stackStringBuilderLocal11 = ((StringBuilder) (Object) stackStringBuilderLocal9).append(stackStringLocal10).append(',');
          if (stringArgument4 == null) {
            stackStringLocal12 = "null";
          } else {
            stackStringLocal12 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal6), ((StringBuilder) (Object) stackStringBuilderLocal11).append(stackStringLocal12).append(')').toString());
        }
    }

    final static void checkStartupResourceGuard(byte byteArgument1) {
        if (byteArgument1 != -22) {
          LobbyAssetsAndLogoEffects.clearStaticReferences(-30);
        }
    }

    static {
        integerState0051 = -1;
        rgbSpriteArrayArrayState0002 = new RgbSprite[8][];
        integerState0053 = 0;
    }
}
