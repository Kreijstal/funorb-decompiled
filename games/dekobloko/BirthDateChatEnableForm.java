/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BirthDateChatEnableForm extends ArrayWidgetContainer implements WidgetActivationListener {
    static String stringState0348;
    static String stringState0349;
    static int integerState0504;
    private InteractiveComponent interactiveComponentState0011;
    private BirthDateTextFields uiComponentPart024State0001;
    static LevelProgressStateRequest mixedSupport113State0001;
    static RgbSprite rgbSpriteState0035;
    static int integerState0505;
    static String stringState0350;

    final void updatePointer(UiComponent uiComponentArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        try {
          if (integerArgument2 < 38) {
            stringState0349 = (String) null;
          }
          super.updatePointer(uiComponentArgument1, 98, integerArgument3, integerArgument4);
          this.interactiveComponentState0011.booleanState0035 = this.uiComponentPart024State0001.getFieldValidator(-128).getValidationStatus(20350) == DisplayMode.validationStatusState0001 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "mf.A(" + (uiComponentArgument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ',' + integerArgument3 + ',' + integerArgument4 + ')');
        }
    }

    public final void onWidgetActivated(byte byteArgument1, int integerArgument2, InteractiveComponent interactiveComponentArgument3, int integerArgument4, int integerArgument5) {
        if (byteArgument1 != 67) {
          integerState0505 = -124;
        }
        if (this.uiComponentPart024State0001.getFieldValidator(-101).getValidationStatus(byteArgument1 ^ 20285) != DisplayMode.validationStatusState0001) {
          return;
        }
        try {
          SectorCacheStore.submitBirthDateValidationRequest(-31, this.uiComponentPart024State0001.getDayOfMonth(-22079), this.uiComponentPart024State0001.getYear((byte) 48), this.uiComponentPart024State0001.getZeroBasedMonth(false));
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "mf.H(" + byteArgument1 + ',' + integerArgument2 + ',' + (interactiveComponentArgument3 != null ? "{...}" : "null") + ',' + integerArgument4 + ',' + integerArgument5 + ')');
        }
    }

    final static void drawFramebufferToCanvas(int integerArgument1, int integerArgument2, int integerArgument3, java.awt.Canvas canvasArgument4) {
        java.awt.Graphics graphicsLocal1 = null;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        Throwable caughtExceptionLocal5 = null;
        Exception exceptionLocal6 = null;
        RuntimeException runtimeExceptionLocal7 = null;
        try {
          try {
            graphicsLocal1 = canvasArgument4.getGraphics();
            CachedArchiveSource.framebufferState0001.drawFramebuffer((byte) 54, graphicsLocal1, integerArgument2, integerArgument3);
            graphicsLocal1.dispose();
            if (integerArgument1 != 1) {
              stringState0349 = (String) null;
            }
          } catch (java.lang.Exception caughtParameterLocal8) {
            caughtExceptionLocal5 = caughtParameterLocal8;
            exceptionLocal6 = (Exception) (Object) caughtExceptionLocal5;
            canvasArgument4.repaint();
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal9) {
          caughtExceptionLocal5 = caughtParameterLocal9;
          runtimeExceptionLocal7 = (RuntimeException) (Object) caughtExceptionLocal5;
          stackRuntimeExceptionLocal2 = runtimeExceptionLocal7;
          stackStringBuilderLocal3 = new StringBuilder().append("mf.G(").append(integerArgument1).append(',').append(integerArgument2).append(',').append(integerArgument3).append(',');
          if (canvasArgument4 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(')').toString());
        }
    }

    final static void layoutLobbyPanels(int integerArgument1) {
        GameplayControls.integerState0859 = SoftwareRaster.integerState0284;
        AccountCreationResultPanel.integerState0934 = SoftwareRaster.integerState0285;
        AccountFieldStatusIndicator.layoutSlidingLobbyColumns((byte) 115);
        DisplayMode.mixedSupport006State0001.layoutLobbySocialTabs(ValidationStatusIcon.sceneWidgetState0035.integerState0915 - 42, ValidationStatusIcon.sceneWidgetState0035.integerState0896, 0, 107, 0);
        DirectByteStorage.sceneWidgetState0034.setBoundsAndResetScroll(AppletPageNavigation.sceneWidgetState0003.integerState0896, 0, 0, ComponentContainer.integerState0377, 0);
        int integerLocal1 = ComponentContainer.integerState0377 + 2;
        AbstractSprite.sceneWidgetState0039.setBoundsAndResetScroll(AppletPageNavigation.sceneWidgetState0003.integerState0896, integerArgument1 ^ 5, !ChatHistoryAndReportState.booleanState0133 ? 0 : integerLocal1, -(!ChatHistoryAndReportState.booleanState0133 ? 0 : integerLocal1) + AppletPageNavigation.sceneWidgetState0003.integerState0915, 0);
        DelayedInboundPacket.layoutLobbyGameList((byte) -103);
        IterableNodeCollection.sceneWidgetState0126.setBoundsAndResetScroll(ValidationStatusIcon.sceneWidgetState0035.integerState0896, 0, -40 + ValidationStatusIcon.sceneWidgetState0035.integerState0915, 40, 0);
        AppletResizeAndConnectionState.sceneWidgetState0095.setBoundsAndResetScroll(TextFieldValidator.sceneWidgetState0151.integerState0896, 0, 0, 30, 0);
        AccountAndLobbyLabels.sceneWidgetState0074.setBoundsAndResetScroll(TextFieldValidator.sceneWidgetState0151.integerState0896, integerArgument1 ^ 5, 30, -70 + (TextFieldValidator.sceneWidgetState0151.integerState0915 - 2), 0);
        GameMenuAndAccountSupport.sceneWidgetState0025.setBoundsAndResetScroll(68, integerArgument1 ^ 5, 5, 30, 5);
        ContactListState.sceneWidgetState0016.setBoundsAndResetScroll(78, 0, 5, 30, 75);
        MatchOptionsAndSpecialTileArt.sceneWidgetState0118.setBoundsAndResetScroll(48, 0, 5, 30, 155);
        RegistrationAgreementPane.sceneWidgetState0079.setBoundsAndResetScroll(48, 0, integerArgument1, 30, 205);
        int integerLocal2 = !ChatHistoryAndReportState.booleanState0133 ? 200 : 250;
        EmailValidationError.sceneWidgetState0058.setBoundsAndResetScroll(363 - integerLocal2, integerArgument1 - 5, 5, 30, 5 + integerLocal2);
        QuickChatHelpPanel.sceneWidgetState0006.setBoundsAndResetScroll(-370 + (TextFieldValidator.sceneWidgetState0151.integerState0896 - 5), 0, 5, 30, 370);
        AccountFormSupport.sceneWidgetPart008State0003.setScrollPaneBounds(6, 37, PopupLayoutAndChatInputSupport.integerState0855, 5, -10 + (AccountAndLobbyLabels.sceneWidgetState0074.integerState0915 - 32), AccountAndLobbyLabels.sceneWidgetState0074.integerState0896 - 5 - 5, 2);
        int integerLocal3 = (TextFieldValidator.sceneWidgetState0151.integerState0896 + 2) / 2;
        PopupAndWidgetState.sceneWidgetState0092.setBoundsAndResetScroll(integerLocal3 - 2, 0, TextFieldValidator.sceneWidgetState0151.integerState0915 - 40, 40, 0);
        if (!ChatHistoryAndReportState.booleanState0133) {
          integerLocal3 = 0;
        }
        DraggableWidgetContainer.sceneWidgetState0109.setBoundsAndResetScroll(TextFieldValidator.sceneWidgetState0151.integerState0896 - integerLocal3, 0, TextFieldValidator.sceneWidgetState0151.integerState0915 - 40, 40, integerLocal3);
    }

    final static void initializeLobbyGamePanels(int integerArgument1, String[] stringArrayArgument2, byte[] byteArrayArgument3, ResourceArchive resourceArchiveArgument4, int integerArgument5, String[][] stringArrayArrayArgument6, RgbSprite[][] rgbSpriteArrayArrayArgument7, int integerArgument8, String[][] stringArrayArrayArgument9, String[] stringArrayArgument10, String[] stringArrayArgument11, RgbSprite[][] rgbSpriteArrayArrayArgument12, int integerArgument13, byte[] byteArrayArgument14, int[] integerArrayArgument15) {
        IconLabelWidget[] sceneWidgetPart009ArrayLocal1 = null;
        IconLabelWidget[] sceneWidgetPart009ArrayLocal2 = null;
        IconLabelWidget[] sceneWidgetPart009ArrayLocal3 = null;
        int integerLocal4 = 0;
        SceneWidget stackSceneWidgetLocal5;
        SceneWidget stackSceneWidgetLocal6;
        long stackLongLocal7;
        SceneWidget stackSceneWidgetLocal8;
        SceneWidget stackSceneWidgetLocal9 = null;
        SceneWidget stackSceneWidgetLocal10 = null;
        String stackStringLocal11 = null;
        RuntimeException stackRuntimeExceptionLocal12 = null;
        StringBuilder stackStringBuilderLocal13 = null;
        String stackStringLocal14 = null;
        StringBuilder stackStringBuilderLocal15 = null;
        String stackStringLocal16 = null;
        StringBuilder stackStringBuilderLocal17 = null;
        String stackStringLocal18 = null;
        StringBuilder stackStringBuilderLocal19 = null;
        String stackStringLocal20 = null;
        StringBuilder stackStringBuilderLocal21 = null;
        String stackStringLocal22 = null;
        StringBuilder stackStringBuilderLocal23 = null;
        String stackStringLocal24 = null;
        StringBuilder stackStringBuilderLocal25 = null;
        String stackStringLocal26 = null;
        StringBuilder stackStringBuilderLocal27 = null;
        String stackStringLocal28 = null;
        StringBuilder stackStringBuilderLocal29 = null;
        String stackStringLocal30 = null;
        StringBuilder stackStringBuilderLocal31 = null;
        String stackStringLocal32 = null;
        StringBuilder stackStringBuilderLocal33 = null;
        String stackStringLocal34 = null;
        RuntimeException caughtExceptionLocal35 = null;
        RuntimeException runtimeExceptionLocal36 = null;
        SceneWidget sceneWidgetLocal37 = null;
        int integerLocal38 = 0;
        SceneWidget sceneWidgetLocal39 = null;
        int integerLocal40 = 0;
        Object objectLocal41 = null;
        Object objectLocal42 = null;
        int integerLocal43 = 0;
        SceneWidget sceneWidgetLocal44 = null;
        SceneWidget sceneWidgetLocal45 = null;
        int integerLocal46;
        int integerLocal47;
        int integerLocal48;
        int integerLocal49;
        int integerLocal50;
        int integerLocal51;
        integerLocal43 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          AccountFieldStatusIndicator.stringArrayState0026 = stringArrayArgument11;
          ThemeTips.stringArrayState0018 = stringArrayArgument2;
          AppletNavigationContext.stringArrayArrayState0002 = stringArrayArrayArgument6;
          PlayerNamePrompt.stringArrayArrayState0003 = stringArrayArrayArgument9;
          PlayerContextMenu.stringArrayState0029 = stringArrayArgument10;
          LobbyGameContextSupport.integerState0272 = integerArgument1;
          LobbyOptionsArtwork.rgbSpriteArrayArrayState0011 = rgbSpriteArrayArrayArgument7;
          AccountTextUtilities.byteArrayState0005 = byteArrayArgument14;
          AbuseReportPanel.integerState0506 = integerArgument8;
          DualNode.rgbSpriteArrayArrayState0003 = rgbSpriteArrayArrayArgument12;
          Js5ArchiveManager.byteArrayState0017 = byteArrayArgument3;
          MarkerSliderWidget.integerArrayState0014 = integerArrayArgument15;
          ClientNoticeAndMenuFrameState.rgbSpriteArrayState0011 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument4, "lobby", "gameprivacy");
          NodeHashTable.rgbSpriteArrayState0026 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument4, "lobby", "ratedgame");
          DekoBlokoClient.rgbSpriteArrayState0006 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument4, "lobby", "opentome");
          LobbyAssetsAndLogoEffects.rgbSpriteArrayState0002 = InterfaceSpriteThemeBuilder.loadRgbSpriteFramesByName(112, resourceArchiveArgument4, "lobby", "allowspectators");
          ChatAndAccountState.stringArrayState0011 = new String[5];
          ChatAndAccountState.stringArrayState0011[2] = LobbyLabelsAndMode.stringState0390;
          ChatAndAccountState.stringArrayState0011[3] = LobbyGameContextSupport.stringState0223;
          ChatAndAccountState.stringArrayState0011[4] = ClientInputAndArtworkState.stringState0262;
          ChatAndAccountState.stringArrayState0011[1] = MultiplayerRankingResponses.stringState0569;
          ChatAndAccountState.stringArrayState0011[0] = DelegatingCanvas.stringState0124;
          AbstractSprite.sceneWidgetState0039 = new SceneWidget(0L, (SceneWidget) null);
          LoginCredentialKind.sceneWidgetState0041 = new SceneWidget(0L, MenuEffectsAndRankingRequests.sceneWidgetState0029, StartupArchiveLoadQueue.stringState0069);
          HighscoreSubmission.sceneWidgetState0071 = new SceneWidget(0L, ArchiveNetworkClient.sceneWidgetState0018, LobbySocialTabs.stringState0031);
          GameMenuOption.sceneWidgetPart008State0002 = new VerticalScrollPane(0L, new SceneWidget(0L, (SceneWidget) null), AccountFormSupport.sceneWidgetState0038, ClientNoticeAndTextTables.sceneWidgetPart006State0002);
          AbstractSprite.sceneWidgetState0039.addChild(LoginCredentialKind.sceneWidgetState0041, -16834);
          if (ChatHistoryAndReportState.booleanState0133) {
            AbstractSprite.sceneWidgetState0039.addChild(HighscoreSubmission.sceneWidgetState0071, integerArgument5 - 7940);
          }
          AbstractSprite.sceneWidgetState0039.addChild(GameMenuOption.sceneWidgetPart008State0002, -16834);
          GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.inheritDefinedStyleProperties(-122, StrongObjectCacheEntry.sceneWidgetState0125);
          sceneWidgetLocal44 = GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089;
          sceneWidgetLocal45 = sceneWidgetLocal44;
          GameMenuOption.sceneWidgetPart008State0002.sceneWidgetState0089.integerState0885 = 1;
          sceneWidgetLocal45.integerState0916 = 1;
          DirectByteStorage.sceneWidgetState0034 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          DirectByteStorage.sceneWidgetState0034.integerState0916 = 1;
          IterableNodeCollection.sceneWidgetState0126 = new SceneWidget(0L, LobbyGameContextSupport.sceneWidgetState0047, AccountRequestAndQuickChatSupport.stringState0411.toUpperCase());
          AppletResizeAndConnectionState.sceneWidgetState0095 = new SceneWidget(0L, TranslatedUiText.sceneWidgetState0086, AnimatedTextPopup.stringState0267.toUpperCase());
          AccountAndLobbyLabels.sceneWidgetState0074 = new SceneWidget(0L, DelayedInboundPacket.sceneWidgetState0005);
          GameMenuAndAccountSupport.sceneWidgetState0025 = new SceneWidget(0L, MenuEffectsAndRankingRequests.sceneWidgetState0029, AccountAndLobbyLabels.stringState0333);
          ContactListState.sceneWidgetState0016 = new SceneWidget(0L, ModalDialog.sceneWidgetState0008, TranslatedUiText.stringState0352);
          MatchOptionsAndSpecialTileArt.sceneWidgetState0118 = new SceneWidget(0L, ModalDialog.sceneWidgetState0008, DebouncedFieldValidator.stringState0038);
          RegistrationAgreementPane.sceneWidgetState0079 = new SceneWidget(0L, ModalDialog.sceneWidgetState0008, DualNode.stringState0044);
          EmailValidationError.sceneWidgetState0058 = new SceneWidget(0L, ModalDialog.sceneWidgetState0008, ProgressMessageDialog.stringState0206);
          QuickChatHelpPanel.sceneWidgetState0006 = new SceneWidget(0L, ArchiveNetworkClient.sceneWidgetState0018, QuickChatHelpPanel.stringState0057);
          AccountFormSupport.sceneWidgetPart008State0003 = new VerticalScrollPane(0L, new SceneWidget(0L, (SceneWidget) null), AccountFormSupport.sceneWidgetState0038, ClientNoticeAndTextTables.sceneWidgetPart006State0002);
          PopupAndWidgetState.sceneWidgetState0092 = new SceneWidget(0L, ContactListState.sceneWidgetState0015, WhirlpoolHasher.stringState0442.toUpperCase());
          PopupAndWidgetState.sceneWidgetState0092.booleanState0212 = ChatHistoryAndReportState.booleanState0133;
          stackSceneWidgetLocal5 = null;
          stackSceneWidgetLocal6 = null;
          stackLongLocal7 = 0L;
          stackSceneWidgetLocal8 = ContactListState.sceneWidgetState0015;
          if (ChatHistoryAndReportState.booleanState0133) {
            stackSceneWidgetLocal9 = null;
            stackSceneWidgetLocal10 = null;
            stackStringLocal11 = AppletResizeAndConnectionState.stringState0398;
          } else {
            stackSceneWidgetLocal9 = null;
            stackSceneWidgetLocal10 = null;
            stackStringLocal11 = SoundCache.stringState0430;
          }
          DraggableWidgetContainer.sceneWidgetState0109 = new SceneWidget(stackLongLocal7, stackSceneWidgetLocal8, ((String) (Object) stackStringLocal11).toUpperCase());
          TextFieldValidator.sceneWidgetState0151 = new SceneWidget(0L, (SceneWidget) null);
          TextFieldValidator.sceneWidgetState0151.addChild(AppletResizeAndConnectionState.sceneWidgetState0095, -16834);
          TextFieldValidator.sceneWidgetState0151.addChild(AccountAndLobbyLabels.sceneWidgetState0074, -16834);
          AccountAndLobbyLabels.sceneWidgetState0074.addChild(GameMenuAndAccountSupport.sceneWidgetState0025, -16834);
          AccountAndLobbyLabels.sceneWidgetState0074.addChild(ContactListState.sceneWidgetState0016, -16834);
          AccountAndLobbyLabels.sceneWidgetState0074.addChild(MatchOptionsAndSpecialTileArt.sceneWidgetState0118, -16834);
          if (ChatHistoryAndReportState.booleanState0133) {
            AccountAndLobbyLabels.sceneWidgetState0074.addChild(RegistrationAgreementPane.sceneWidgetState0079, -16834);
          }
          AccountAndLobbyLabels.sceneWidgetState0074.addChild(EmailValidationError.sceneWidgetState0058, -16834);
          AccountAndLobbyLabels.sceneWidgetState0074.addChild(QuickChatHelpPanel.sceneWidgetState0006, -16834);
          AccountAndLobbyLabels.sceneWidgetState0074.addChild(AccountFormSupport.sceneWidgetPart008State0003, integerArgument5 - 7940);
          if (ChatHistoryAndReportState.booleanState0133) {
            TextFieldValidator.sceneWidgetState0151.addChild(PopupAndWidgetState.sceneWidgetState0092, -16834);
          }
          TextFieldValidator.sceneWidgetState0151.addChild(DraggableWidgetContainer.sceneWidgetState0109, -16834);
          GameMenuAndAccountSupport.sceneWidgetState0024 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          GameMenuAndAccountSupport.sceneWidgetState0024.integerState0885 = 0;
          GameMenuAndAccountSupport.sceneWidgetState0024.integerState0916 = 1;
          UiComponent.sceneWidgetState0009 = new SceneWidget(0L, HighscoreSubmission.sceneWidgetState0072, ChatHistorySupport.stringState0208.toUpperCase());
          TabbedPane.sceneWidgetState0115 = new SceneWidget(0L, MusicTrack.sceneWidgetState0127);
          TabbedPane.sceneWidgetState0115.addChild(GameMenuAndAccountSupport.sceneWidgetState0024, -16834);
          TabbedPane.sceneWidgetState0115.addChild(UiComponent.sceneWidgetState0009, -16834);
          MultiplayerRankingTable.sceneWidgetState0012 = new SceneWidget(0L, AccountFormSupport.sceneWidgetState0038);
          MultiplayerRankingTable.sceneWidgetState0012.inheritDefinedStyleProperties(-128, StrongObjectCacheEntry.sceneWidgetState0125);
          MultiplayerRankingTable.sceneWidgetState0012.integerState0885 = 1;
          sceneWidgetLocal37 = MultiplayerRankingTable.sceneWidgetState0012;
          sceneWidgetLocal37.integerState0916 = 1;
          AnimatedTextPopup.sceneWidgetState0056 = new SceneWidget(0L, (SceneWidget) null);
          if (integerArgument5 != -8894) {
            return;
          }
          LoginPanel.sceneWidgetState0048 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          LoginPanel.sceneWidgetState0048.integerState0916 = 1;
          ReflectionCheckRequest.sceneWidgetState0070 = new SceneWidget(0L, MenuEffectsAndRankingRequests.sceneWidgetState0029, StartupArchiveLoadQueue.stringState0069);
          RichTextLayout.sceneWidgetState0020 = new SceneWidget(0L, ArchiveNetworkClient.sceneWidgetState0018, LobbySocialTabs.stringState0031);
          ValidationStatus.sceneWidgetPart008State0006 = new VerticalScrollPane(0L, new SceneWidget(0L, (SceneWidget) null), AccountFormSupport.sceneWidgetState0038, ClientNoticeAndTextTables.sceneWidgetPart006State0002);
          AnimatedTextPopup.sceneWidgetState0056.addChild(LoginPanel.sceneWidgetState0048, -16834);
          AnimatedTextPopup.sceneWidgetState0056.addChild(ReflectionCheckRequest.sceneWidgetState0070, -16834);
          if (ChatHistoryAndReportState.booleanState0133) {
            AnimatedTextPopup.sceneWidgetState0056.addChild(RichTextLayout.sceneWidgetState0020, integerArgument5 ^ 25468);
          }
          AnimatedTextPopup.sceneWidgetState0056.addChild(ValidationStatus.sceneWidgetPart008State0006, integerArgument5 ^ 25468);
          ComponentDecorator.sceneWidgetState0078 = new SceneWidget(0L, LobbyGameContextSupport.sceneWidgetState0047, LobbyLabelsAndMode.stringState0389.toUpperCase());
          UiTextAndColourSupport.sceneWidgetState0033 = new SceneWidget(0L, TranslatedUiText.sceneWidgetState0086);
          QuickChatParameterKind.sceneWidgetState0102 = new SceneWidget(0L, DelayedInboundPacket.sceneWidgetState0005);
          AccountAndLobbyLabels.sceneWidgetState0075 = new SceneWidget(0L, ArchiveContainerDecoder.sceneWidgetState0051, QuickChatHelpPanel.stringState0056.toUpperCase());
          GameConnectionStage.sceneWidgetArrayState0008 = new SceneWidget[4 + integerArgument13];
          AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001 = new IconLabelWidget[integerArgument13 + 4][];
          GameConnectionStage.sceneWidgetArrayState0008[0] = new SceneWidget(0L, HighscorePlayerNameEntry.sceneWidgetState0110, GameSession.stringState0439);
          AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[0] = new IconLabelWidget[6];
          for (integerLocal38 = 0; integerLocal38 < 5; integerLocal38++) {
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[0][integerLocal38 + 1] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, ClientNoticeAndMenuFrameState.rgbSpriteArrayState0011[integerLocal38], ChatAndAccountState.stringArrayState0011[integerLocal38]);
          }
          if (2 <= MarkerSliderWidget.integerArrayState0014.length) {
            GameConnectionStage.sceneWidgetArrayState0008[1] = new SceneWidget(0L, HighscorePlayerNameEntry.sceneWidgetState0110, PlayerNamePrompt.stringState0215);
            sceneWidgetPart009ArrayLocal1 = new IconLabelWidget[1 + MarkerSliderWidget.integerArrayState0014.length];
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[1] = sceneWidgetPart009ArrayLocal1;
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[1][0] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) null, LobbyGameContextSupport.stringState0220);
            for (integerLocal48 = 0; MarkerSliderWidget.integerArrayState0014.length > integerLocal48; integerLocal48++) {
              AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[1][integerLocal48 + 1] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) null, Integer.toString(MarkerSliderWidget.integerArrayState0014[integerLocal48]));
            }
          }
          GameConnectionStage.sceneWidgetArrayState0008[2] = new SceneWidget(0L, HighscorePlayerNameEntry.sceneWidgetState0110, StatefulWidgetPainter.stringState0040);
          AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[2] = new IconLabelWidget[]{new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) null, LobbyGameContextSupport.stringState0220), new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, LobbyAssetsAndLogoEffects.rgbSpriteArrayState0002[0], AchievementsAndQuickChatState.stringState0284), new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, LobbyAssetsAndLogoEffects.rgbSpriteArrayState0002[1], LocalPlayerAndMenuState.stringState0214)};
          if (AbuseReportPanel.integerState0506 > 1) {
            GameConnectionStage.sceneWidgetArrayState0008[3] = new SceneWidget(0L, HighscorePlayerNameEntry.sceneWidgetState0110, ByteStorage.stringState0351);
            sceneWidgetPart009ArrayLocal2 = new IconLabelWidget[AbuseReportPanel.integerState0506 + 1];
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[3] = sceneWidgetPart009ArrayLocal2;
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[3][0] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) null, LobbyGameContextSupport.stringState0220);
            for (integerLocal49 = 0; AbuseReportPanel.integerState0506 > integerLocal49; integerLocal49++) {
              AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[3][integerLocal49 + 1] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) null, PlayerContextMenu.stringArrayState0029[integerLocal49]);
            }
          }
          for (integerLocal50 = 0; integerArgument13 > integerLocal50; integerLocal50++) {
            GameConnectionStage.sceneWidgetArrayState0008[4 + integerLocal50] = new SceneWidget(0L, HighscorePlayerNameEntry.sceneWidgetState0110, AccountFieldStatusIndicator.stringArrayState0026[integerLocal50]);
            sceneWidgetPart009ArrayLocal3 = new IconLabelWidget[PlayerBoardUpdateQueue.bitwiseAnd((int) AccountTextUtilities.byteArrayState0005[integerLocal50], 255) + 1];
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[4 + integerLocal50] = sceneWidgetPart009ArrayLocal3;
            AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal50 + 4][0] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) null, LobbyGameContextSupport.stringState0220);
            for (integerLocal40 = 0; (AccountTextUtilities.byteArrayState0005[integerLocal50] & 255) > integerLocal40; integerLocal40++) {
              if (LobbyOptionsArtwork.rgbSpriteArrayArrayState0011 == null) {
                objectLocal41 = null;
              } else {
                if (null != LobbyOptionsArtwork.rgbSpriteArrayArrayState0011[integerLocal50]) {
                  objectLocal41 = LobbyOptionsArtwork.rgbSpriteArrayArrayState0011[integerLocal50][integerLocal40];
                } else {
                  objectLocal41 = null;
                }
              }
              if (null != AppletNavigationContext.stringArrayArrayState0002) {
                if (null == AppletNavigationContext.stringArrayArrayState0002[integerLocal50]) {
                  objectLocal42 = null;
                } else {
                  objectLocal42 = AppletNavigationContext.stringArrayArrayState0002[integerLocal50][integerLocal40];
                }
              } else {
                objectLocal42 = null;
              }
              AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal50 + 4][integerLocal40 + 1] = new IconLabelWidget(0L, MatchSeedAndInterfaceState.sceneWidgetState0073, (SceneWidget) null, NameSuggestionsPanel.sceneWidgetState0019, (RgbSprite) (objectLocal41), (String) (objectLocal42));
            }
          }
          for (integerLocal51 = 0; integerLocal51 < integerArgument13 + 4; integerLocal51++) {
            if (null != GameConnectionStage.sceneWidgetArrayState0008[integerLocal51]) {
              GameConnectionStage.sceneWidgetArrayState0008[integerLocal51].integerState0908 = 11;
            }
            if (null != AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal51]) {
              for (integerLocal46 = 0; integerLocal46 < AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal51].length; integerLocal46++) {
                if (AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal51][integerLocal46] != null &&
                  AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal51][integerLocal46].sceneWidgetState0100 != null) {
                  AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal51][integerLocal46].sceneWidgetState0100.integerState0908 = 11;
                }
              }
            }
          }
          MenuEffectsAndRankingRequests.sceneWidgetState0030 = new SceneWidget(0L, ContactListState.sceneWidgetState0015);
          MusicTrackPlayback.sceneWidgetState0091 = new SceneWidget(0L, ContactListState.sceneWidgetState0015);
          MatchOptionsAndSpecialTileArt.sceneWidgetState0117 = new SceneWidget(0L, ClientPlatformUtilities.sceneWidgetState0028);
          MatchOptionsAndSpecialTileArt.sceneWidgetState0117.inheritDefinedStyleProperties(-112, StrongObjectCacheEntry.sceneWidgetState0125);
          MatchOptionsAndSpecialTileArt.sceneWidgetState0117.integerState0885 = 1;
          sceneWidgetLocal39 = MatchOptionsAndSpecialTileArt.sceneWidgetState0117;
          sceneWidgetLocal39.integerState0916 = 1;
          AsyncUrlDownload.sceneWidgetState0093 = new SceneWidget(0L, (SceneWidget) null);
          AsyncUrlDownload.sceneWidgetState0093.addChild(UiTextAndColourSupport.sceneWidgetState0033, -16834);
          AsyncUrlDownload.sceneWidgetState0093.addChild(QuickChatParameterKind.sceneWidgetState0102, -16834);
          QuickChatParameterKind.sceneWidgetState0102.addChild(AccountAndLobbyLabels.sceneWidgetState0075, -16834);
          for (integerLocal47 = 0; integerLocal47 < 4 + integerArgument13; integerLocal47++) {
            if ((integerLocal47 != 1 ||
              !(MarkerSliderWidget.integerArrayState0014.length < 2)) && (integerLocal47 != 3 ||
              !(AbuseReportPanel.integerState0506 <= 1))) {
              QuickChatParameterKind.sceneWidgetState0102.addChild(GameConnectionStage.sceneWidgetArrayState0008[integerLocal47], -16834);
              for (integerLocal4 = 0; integerLocal4 < AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal47].length; integerLocal4++) {
                if (AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal47][integerLocal4] != null) {
                  QuickChatParameterKind.sceneWidgetState0102.addChild(AlternateUsernameLoginCredentials.sceneWidgetPart009ArrayArrayState0001[integerLocal47][integerLocal4], -16834);
                }
              }
            }
          }
          AsyncUrlDownload.sceneWidgetState0093.addChild(MenuEffectsAndRankingRequests.sceneWidgetState0030, -16834);
          AsyncUrlDownload.sceneWidgetState0093.addChild(MusicTrackPlayback.sceneWidgetState0091, integerArgument5 - 7940);
          AsyncUrlDownload.sceneWidgetState0093.addChild(MatchOptionsAndSpecialTileArt.sceneWidgetState0117, -16834);
          FrameTimer.sceneWidgetState0054 = new SceneWidget(0L, MatchOptionsAndSpecialTileArt.sceneWidgetState0119, RichTextLayout.stringState0133.toUpperCase());
          GameSession.sceneWidgetState0099 = new SceneWidget(0L, HighscoreSubmission.sceneWidgetState0072, GameTextResources.stringState0299.toUpperCase());
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal52) {
          caughtExceptionLocal35 = caughtParameterLocal52;
          runtimeExceptionLocal36 = caughtExceptionLocal35;
          stackRuntimeExceptionLocal12 = runtimeExceptionLocal36;
          stackStringBuilderLocal13 = new StringBuilder().append("mf.D(").append(integerArgument1).append(',');
          if (stringArrayArgument2 == null) {
            stackStringLocal14 = "null";
          } else {
            stackStringLocal14 = "{...}";
          }
          stackStringBuilderLocal15 = ((StringBuilder) (Object) stackStringBuilderLocal13).append(stackStringLocal14).append(',');
          if (byteArrayArgument3 == null) {
            stackStringLocal16 = "null";
          } else {
            stackStringLocal16 = "{...}";
          }
          stackStringBuilderLocal17 = ((StringBuilder) (Object) stackStringBuilderLocal15).append(stackStringLocal16).append(',');
          if (resourceArchiveArgument4 == null) {
            stackStringLocal18 = "null";
          } else {
            stackStringLocal18 = "{...}";
          }
          stackStringBuilderLocal19 = ((StringBuilder) (Object) stackStringBuilderLocal17).append(stackStringLocal18).append(',').append(integerArgument5).append(',');
          if (stringArrayArrayArgument6 == null) {
            stackStringLocal20 = "null";
          } else {
            stackStringLocal20 = "{...}";
          }
          stackStringBuilderLocal21 = ((StringBuilder) (Object) stackStringBuilderLocal19).append(stackStringLocal20).append(',');
          if (rgbSpriteArrayArrayArgument7 == null) {
            stackStringLocal22 = "null";
          } else {
            stackStringLocal22 = "{...}";
          }
          stackStringBuilderLocal23 = ((StringBuilder) (Object) stackStringBuilderLocal21).append(stackStringLocal22).append(',').append(integerArgument8).append(',');
          if (stringArrayArrayArgument9 == null) {
            stackStringLocal24 = "null";
          } else {
            stackStringLocal24 = "{...}";
          }
          stackStringBuilderLocal25 = ((StringBuilder) (Object) stackStringBuilderLocal23).append(stackStringLocal24).append(',');
          if (stringArrayArgument10 == null) {
            stackStringLocal26 = "null";
          } else {
            stackStringLocal26 = "{...}";
          }
          stackStringBuilderLocal27 = ((StringBuilder) (Object) stackStringBuilderLocal25).append(stackStringLocal26).append(',');
          if (stringArrayArgument11 == null) {
            stackStringLocal28 = "null";
          } else {
            stackStringLocal28 = "{...}";
          }
          stackStringBuilderLocal29 = ((StringBuilder) (Object) stackStringBuilderLocal27).append(stackStringLocal28).append(',');
          if (rgbSpriteArrayArrayArgument12 == null) {
            stackStringLocal30 = "null";
          } else {
            stackStringLocal30 = "{...}";
          }
          stackStringBuilderLocal31 = ((StringBuilder) (Object) stackStringBuilderLocal29).append(stackStringLocal30).append(',').append(integerArgument13).append(',');
          if (byteArrayArgument14 == null) {
            stackStringLocal32 = "null";
          } else {
            stackStringLocal32 = "{...}";
          }
          stackStringBuilderLocal33 = ((StringBuilder) (Object) stackStringBuilderLocal31).append(stackStringLocal32).append(',');
          if (integerArrayArgument15 == null) {
            stackStringLocal34 = "null";
          } else {
            stackStringLocal34 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal12), ((StringBuilder) (Object) stackStringBuilderLocal33).append(stackStringLocal34).append(')').toString());
        }
    }

    final void layoutChildren(int integerArgument1) {
        int integerLocal1 = 250;
        this.uiComponentPart024State0001.setBounds(25, 140, -integerLocal1 + this.integerState0107 >> 1, this.integerState0108 - 5 >> 1, -16555);
        this.interactiveComponentState0011.setBounds(30, 100, 10 + (140 + (-integerLocal1 + this.integerState0107 >> 1)), 2 + (20 + (this.integerState0108 - integerArgument1) >> 1), integerArgument1 ^ -16565);
    }

    final static void writeChatVisibilitySettings(byte byteArgument1, int integerArgument2) {
        if (byteArgument1 < 80) {
          stringState0348 = (String) null;
        }
        CipherPacketBuffer cipherPacketBufferLocal1 = SocketFactory.cipherPacketBufferState0002;
        cipherPacketBufferLocal1.writeCipheredByte(integerArgument2, -4);
        cipherPacketBufferLocal1.writeByte(true, 2);
        cipherPacketBufferLocal1.writeByte(true, 4);
        cipherPacketBufferLocal1.writeByte(true, HighscoreTableRequests.packChatVisibilitySettings(112));
    }

    public static void clearStaticReferences(int integerArgument1) {
        rgbSpriteState0035 = null;
        stringState0348 = null;
        stringState0349 = null;
        mixedSupport113State0001 = null;
        stringState0350 = null;
        if (integerArgument1 != -17690) {
          rgbSpriteState0035 = (RgbSprite) null;
        }
    }

    final void drawWidget(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        super.drawWidget(integerArgument1, -106, integerArgument3, integerArgument4);
        InterfaceSpriteThemeBuilder.bitmapFontState0006.drawString(MenuTransitionTimer.stringState0589, 4 + integerArgument1 + this.integerState0110, 4 + InterfaceSpriteThemeBuilder.bitmapFontState0006.integerState0518 + integerArgument4 + this.integerState0104, 16777215, -1);
        if (integerArgument2 >= -103) {
          InteractiveComponent interactiveComponentLocal1 = (InteractiveComponent) null;
          this.onWidgetActivated((byte) -51, -52, (InteractiveComponent) null, -94, 59);
        }
    }

    BirthDateChatEnableForm(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        super(integerArgument1, integerArgument2, integerArgument3, integerArgument4, (WidgetRenderer) null);
        this.uiComponentPart024State0001 = new BirthDateTextFields(new FramedAccountTextStyle(10000536), AccountFormSupport.booleanState0057, 0, 0, 140, 25);
        this.uiComponentPart024State0001.attachDateValidator((byte) 79, new BirthDateValidator());
        this.interactiveComponentState0011 = new InteractiveComponent(MultiplayerSessionState.stringState0163, (WidgetEventListener) (this));
        this.uiComponentArrayState0001 = new UiComponent[]{(UiComponent) ((Object) this.uiComponentPart024State0001), (UiComponent) ((Object) this.interactiveComponentState0011)};
        this.interactiveComponentState0011.callbackContract004State0006 = (WidgetRenderer) ((Object) new FramedButtonPainter());
        this.refreshLayout(119);
    }

    static {
        stringState0349 = "Add name";
        stringState0348 = "Please select options in the following rows:  ";
        rgbSpriteState0035 = new RgbSprite(36, 36);
        stringState0350 = "Achievements";
    }
}
