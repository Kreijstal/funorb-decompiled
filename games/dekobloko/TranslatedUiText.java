/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TranslatedUiText {
    static SceneWidget sceneWidgetState0086;
    static volatile boolean booleanState0115;
    static String stringState0352;
    static String stringState0353;

    public static void clearLocalizedLobbyWidgetAndLabels(byte byteArgument1) {
        RuntimeException caughtExceptionLocal1 = null;
        RuntimeException runtimeExceptionLocal2 = null;
        try {
          sceneWidgetState0086 = null;
          if (byteArgument1 != -33) {
            TranslatedUiText.loadSharedInterfaceText((ResourceArchive) null, (byte) 123);
          }
          stringState0353 = null;
          stringState0352 = null;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal3) {
          caughtExceptionLocal1 = caughtParameterLocal3;
          runtimeExceptionLocal2 = caughtExceptionLocal1;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal2), "ml.B(" + byteArgument1 + ')');
        }
    }

    final static void loadSharedInterfaceText(ResourceArchive resourceArchiveArgument1, byte byteArgument2) {
        class ClientTextLoader {
            RuntimeException runtimeExceptionState0001;
            StringBuilder stringBuilderState0004;
            String stringState0354;
            boolean booleanState0116;
            RuntimeException runtimeExceptionState0002;
            byte[] byteArrayState0015;
            RuntimeException runtimeExceptionState0003;
            int integerState0515;
            ResourceArchive resourceArchiveState0012;
            byte byteState0002;
            boolean booleanState0117;
            ClientTextLoader(ResourceArchive initialParam0, byte initialParam1) {
                this.resourceArchiveState0012 = initialParam0;
                this.byteState0002 = initialParam1;
                this.runtimeExceptionState0001 = null;
                this.stringBuilderState0004 = null;
                this.stringState0354 = null;
                this.booleanState0116 = false;
                this.runtimeExceptionState0002 = null;
                this.byteArrayState0015 = null;
                this.runtimeExceptionState0003 = null;
                this.integerState0515 = 0;
            }
            void loadLoginLobbyAndChatText() throws java.lang.RuntimeException {
                Sprite.resourceArchiveState0010 = resourceArchiveState0012;
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loginm3", -15192);
                if (null != byteArrayState0015) {
                  SectorCacheStore.stringState0311 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loginm2", -15192);
                if (byteArrayState0015 != null) {
                  MatchingFieldValidator.stringState0470 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loginm1", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("idlemessage20min", -15192);
                if (byteArrayState0015 != null) {
                  HighscoreTableRequests.stringState0035 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("error_js5crc", -15192);
                if (null != byteArrayState0015) {
                  ChatHistoryState.stringState0249 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("error_js5io", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndOverlaySupport.stringState0549 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("error_js5connect_full", -15192);
                if (byteArrayState0015 != null) {
                  GameTextResources.stringState0298 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("error_js5connect", -15192);
                if (byteArrayState0015 != null) {
                  ComponentContainer.stringState0307 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_gameupdated", -15192);
                if (byteArrayState0015 != null) {
                  RootInterfaceState.stringState0018 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_unable", -15192);
                if (byteArrayState0015 != null) {
                  LobbyPlayerRow.stringState0533 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_ineligible", -15192);
                if (null != byteArrayState0015) {
                  DualNodeDeque.stringState0007 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("usernameprompt", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("passwordprompt", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("andagainprompt", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ticketing_read", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ticketing_ignore", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ticketing_oneunread", -15192);
                if (byteArrayState0015 != null) {
                  AccountNameState.stringState0005 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ticketing_xunread", -15192);
                if (null != byteArrayState0015) {
                  EmailValidationError.stringState0274 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ticketing_gotowebsite", -15192);
                if (byteArrayState0015 != null) {
                  BoundedRandomAccessFile.stringState0228 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ticketing_waitingformessages", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_on", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.stringState0452 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_friends", -15192);
                if (byteArrayState0015 != null) {
                  DialWidgetPainter.stringState0033 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_off", -15192);
                if (byteArrayState0015 != null) {
                  LobbyGameAndFriendState.stringState0341 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_lobby", -15192);
                if (byteArrayState0015 != null) {
                  LobbyOptionAndOverlaySupport.stringState0554 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_public", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatParameterKind.stringState0457 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_ignore", -15192);
                if (null != byteArrayState0015) {
                  ConfirmedEmailAvailabilityValidator.stringState0536 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_tips", -15192);
                if (null != byteArrayState0015) {
                  MenuAndChatPrivacySupport.stringState0557 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_game", -15192);
                if (byteArrayState0015 != null) {
                  ChatVisibilityAndOptionSupport.stringState0152 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_private", -15192);
                if (byteArrayState0015 != null) {
                  MenuSelectionInput.stringState0512 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_entered_game", -15192);
                if (null != byteArrayState0015) {
                  UsernameLoginCredentials.stringState0627 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_joined_your_game", -15192);
                if (null != byteArrayState0015) {
                  BoundedRandomAccessFile.stringState0229 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_entered_other_game", -15192);
                if (null != byteArrayState0015) {
                  ClientThemeSetup.stringState0046 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_left_lobby", -15192);
                if (null != byteArrayState0015) {
                  AppletPageNavigation.stringState0026 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_lost_con", -15192);
                if (byteArrayState0015 != null) {
                  FullscreenNoticeType.stringState0337 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_cannot_join_full", -15192);
                if (byteArrayState0015 != null) {
                  InterfaceSpriteThemeBuilder.stringState0055 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_cannot_join_inprogress", -15192);
                if (null != byteArrayState0015) {
                  GameMenuAndAccountSupport.stringState0160 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_declined_invite", -15192);
                if (byteArrayState0015 != null) {
                  AccountFormSupport.stringState0200 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_withdrew_request", -15192);
                if (null != byteArrayState0015) {
                  QuickChatCategoryArchive.stringState0157 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_removed", -15192);
                if (null != byteArrayState0015) {
                  RegistrationAgreementPane.stringState0343 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_x_dropped_out", -15192);
                if (null != byteArrayState0015) {
                  GameAssets.stringState0502 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_entered_other_game", -15192);
                if (byteArrayState0015 != null) {
                  EditableTextField.stringState0482 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_game_is_full", -15192);
                if (null != byteArrayState0015) {
                  GameplayControls.stringState0595 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_game_has_started", -15192);
                if (null != byteArrayState0015) {
                  ProgressDialog.stringState0460 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_you_declined_invite", -15192);
                if (byteArrayState0015 != null) {
                  PointerAndDialogHitTestState.stringState0433 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_invite_withdrawn", -15192);
                if (null != byteArrayState0015) {
                  ArchiveRequestManager.stringState0156 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_request_declined", -15192);
                if (byteArrayState0015 != null) {
                  GameTextResources.stringState0300 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_request_withdrawn", -15192);
                if (byteArrayState0015 != null) {
                  DisplayMode.stringState0106 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_all_players_have_left", -15192);
                if (byteArrayState0015 != null) {
                  ChatHistoryAndReportState.stringState0412 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_name", -15192);
                if (null != byteArrayState0015) {
                  StartupArchiveLoadQueue.stringState0069 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_rating", -15192);
                if (null != byteArrayState0015) {
                  LobbySocialTabs.stringState0031 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_friend_add", -15192);
                if (byteArrayState0015 != null) {
                  PopupAndWidgetState.stringState0370 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_friend_rm", -15192);
                if (null != byteArrayState0015) {
                  UiTextAndColourSupport.stringState0184 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_name_add", -15192);
                if (null != byteArrayState0015) {
                  BirthDateChatEnableForm.stringState0349 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_name_rm", -15192);
                if (byteArrayState0015 != null) {
                  UsernameLoginCredentials.stringState0630 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_lobby_location", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.stringState0453 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_all_games", -15192);
                if (null != byteArrayState0015) {
                  AnimatedTextPopup.stringState0267 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_status", -15192);
                if (byteArrayState0015 != null) {
                  AccountAndLobbyLabels.stringState0333 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_owner", -15192);
                if (byteArrayState0015 != null) {
                  stringState0352 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_players", -15192);
                if (byteArrayState0015 != null) {
                  DebouncedFieldValidator.stringState0038 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_avg_rating", -15192);
                if (byteArrayState0015 != null) {
                  DualNode.stringState0044 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_options", -15192);
                if (null != byteArrayState0015) {
                  ProgressMessageDialog.stringState0206 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gamelist_elapsed_time", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatHelpPanel.stringState0057 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_play_rated", -15192);
                if (null != byteArrayState0015) {
                  WhirlpoolHasher.stringState0442 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_create_unrated", -15192);
                if (byteArrayState0015 != null) {
                  AppletResizeAndConnectionState.stringState0398 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_options", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatHelpPanel.stringState0056 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_options_whocanjoin", -15192);
                if (null != byteArrayState0015) {
                  GameSession.stringState0439 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_options_players", -15192);
                if (byteArrayState0015 != null) {
                  PlayerNamePrompt.stringState0215 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_options_dontmind", -15192);
                if (byteArrayState0015 != null) {
                  LobbyGameContextSupport.stringState0220 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_options_allow_spectate", -15192);
                if (null != byteArrayState0015) {
                  StatefulWidgetPainter.stringState0040 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_options_ratedgametype", -15192);
                if (null != byteArrayState0015) {
                  ByteStorage.stringState0351 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("yes", -15192);
                if (byteArrayState0015 != null) {
                  LocalPlayerAndMenuState.stringState0214 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("no", -15192);
                if (null != byteArrayState0015) {
                  AchievementsAndQuickChatState.stringState0284 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_invite_players", -15192);
                if (null != byteArrayState0015) {
                  RichTextLayout.stringState0133 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("close", -15192);
                if (byteArrayState0015 != null) {
                  GameTextResources.stringState0299 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("add_x_to_friends", -15192);
                if (byteArrayState0015 != null) {
                  SoundCache.stringState0431 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("add_x_to_ignore", -15192);
                if (null != byteArrayState0015) {
                  NetworkArchiveRequest.stringState0427 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rm_x_from_friends", -15192);
                if (null != byteArrayState0015) {
                  DisplayNameSelectionPanel.stringState0100 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rm_x_from_ignore", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveHandshakeAndRasterSupport.stringState0387 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("send_pm_to_x", -15192);
                if (null != byteArrayState0015) {
                  DialWidget.stringState0024 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("send_qc_to_x", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatAndWidgetSupport.stringState0601 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("send_pm", -15192);
                if (null != byteArrayState0015) {
                  UsernameLoginCredentials.stringState0625 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("invite_accept_xs_game", -15192);
                if (null != byteArrayState0015) {
                  FramedAccountTextStyle.stringState0118 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("invite_decline_xs_game", -15192);
                if (byteArrayState0015 != null) {
                  ChatMessage.stringState0239 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("join_xs_game", -15192);
                if (byteArrayState0015 != null) {
                  UiTextAndColourSupport.stringState0182 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("join_request_xs_game", -15192);
                if (byteArrayState0015 != null) {
                  SessionAndPrivateChatState.stringState0544 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("join_withdraw_request_xs_game", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndMenuFrameState.stringState0181 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gameopt_kick_x_from_this_game", -15192);
                if (null != byteArrayState0015) {
                  ModelDecodingAndLobbyLabels.stringState0572 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gameopt_withdraw_invite_to_x", -15192);
                if (null != byteArrayState0015) {
                  ReturnedShapeUpdate.stringState0596 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gameopt_accept_x_into_game", -15192);
                if (null != byteArrayState0015) {
                  AchievementsAndQuickChatState.stringState0283 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gameopt_reject_x_from_game", -15192);
                if (byteArrayState0015 != null) {
                  NameSuggestionsPanel.stringState0113 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_gameopt_invite_x_to_game", -15192);
                if (null != byteArrayState0015) {
                  AnimatedMenuBackground.stringState0334 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("report_x_for_abuse", -15192);
                if (byteArrayState0015 != null) {
                  AccountAndLobbyLabels.stringState0332 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unable_to_send_message_password_a", -15192);
                if (null != byteArrayState0015) {
                  TooltipAndAccountSupport.stringState0608 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unable_to_send_message_password_b", -15192);
                if (byteArrayState0015 != null) {
                  GameConnectionStage.stringState0571 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_lobby_show_all", -15192);
                if (byteArrayState0015 != null) {
                  BufferedFile.stringState0366 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_lobby_friends_only", -15192);
                if (null != byteArrayState0015) {
                  VertexMesh.stringState0592 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_lobby_friends", -15192);
                if (byteArrayState0015 != null) {
                  DialogMessagePane.stringState0122 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_lobby_hide", -15192);
                if (null != byteArrayState0015) {
                  AccountFormSupport.stringState0201 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_game_show_all", -15192);
                if (byteArrayState0015 != null) {
                  DialogMessagePane.stringState0121 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_game_friends_only", -15192);
                if (null != byteArrayState0015) {
                  DialWidget.stringState0023 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_game_friends", -15192);
                if (null != byteArrayState0015) {
                  ReturnedShape.stringState0473 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_game_hide", -15192);
                if (byteArrayState0015 != null) {
                  DelegatingCanvas.stringState0125 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_pm_show_all", -15192);
                if (byteArrayState0015 != null) {
                  DekoBlokoClient.stringState0096 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_pm_friends_only", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringState0143 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_pm_friends", -15192);
                if (null != byteArrayState0015) {
                  LobbyLabelsAndMode.stringState0392 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mu_chat_invisible_and_silent_mode", -15192);
                if (null != byteArrayState0015) {
                  ChatAndSpriteSupport.stringState0088 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_have_been_removed_from_xs_game", -15192);
                if (null != byteArrayState0015) {
                  PlayerMenuAndTooltipSupport.stringState0517 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("your_rating_is_x", -15192);
                if (null != byteArrayState0015) {
                  GameMenuPanel.stringState0306 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_are_on_x_server", -15192);
                if (null != byteArrayState0015) {
                  LobbyRoomRow.stringState0587 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rated_game", -15192);
                if (null != byteArrayState0015) {
                  MultiplayerRankingTable.stringState0094 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unrated_game", -15192);
                if (null != byteArrayState0015) {
                  NodeHashTable.stringState0508 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rated_game_tips", -15192);
                if (byteArrayState0015 != null) {
                  CacheWorkQueue.stringState0263 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("searching_for_opponent_singular", -15192);
                if (byteArrayState0015 != null) {
                  UsernameLoginCredentials.stringState0626 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("searching_for_opponents_plural", -15192);
                if (null != byteArrayState0015) {
                  StartupScreenshotAndLobbySupport.stringState0218 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("find_opponent_singular", -15192);
                if (null != byteArrayState0015) {
                  AgeValidator.stringState0304 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("find_opponents_plural", -15192);
                if (byteArrayState0015 != null) {
                  MouseInput.stringState0619 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rated_game_tips_setup_singular", -15192);
                if (null != byteArrayState0015) {
                  TooltipAndAccountSupport.stringState0610 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rated_game_tips_setup_plural", -15192);
                if (byteArrayState0015 != null) {
                  AccountFlowStage.stringState0016 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waiting_to_start_hint", -15192);
                if (byteArrayState0015 != null) {
                  SectorCacheStore.stringState0310 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("your_game", -15192);
                if (null != byteArrayState0015) {
                  StartupFrameRenderer.stringState0278 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("game_full", -15192);
                if (byteArrayState0015 != null) {
                  StartupArchiveLoadQueue.stringState0066 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("join_requests_one", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringState0141 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("join_requests_many", -15192);
                if (byteArrayState0015 != null) {
                  UiTextAndColourSupport.stringState0183 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("xs_game", -15192);
                if (null != byteArrayState0015) {
                  BoundedRandomAccessFile.stringState0232 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waiting_for_x_to_start_game", -15192);
                if (null != byteArrayState0015) {
                  LocalPlayerAndMenuState.stringState0210 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("game_options_changed", -15192);
                if (null != byteArrayState0015) {
                  TextLayout.stringState0082 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("players_x_of_y", -15192);
                if (null != byteArrayState0015) {
                  LevelProgressStateRequest.stringState0491 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("message_lobby", -15192);
                if (null != byteArrayState0015) {
                  UsernameLoginCredentials.stringState0629 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_lobby", -15192);
                if (null != byteArrayState0015) {
                  MatchingFieldValidator.stringState0471 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("message_game", -15192);
                if (byteArrayState0015 != null) {
                  EmailLoginCredentials.stringState0376 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("message_team", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_game", -15192);
                if (null != byteArrayState0015) {
                  GameBoardSet.stringState0139 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("kick", -15192);
                if (byteArrayState0015 != null) {
                  LobbyActionsAndArtworkSupport.stringState0061 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("inviting_x", -15192);
                if (byteArrayState0015 != null) {
                  PlayerBoardUpdateQueue.stringState0325 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("x_wants_to_join", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveIndex.stringState0010 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("accept", -15192);
                if (byteArrayState0015 != null) {
                  LobbyOptionAndOverlaySupport.stringState0553 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reject", -15192);
                if (byteArrayState0015 != null) {
                  FullscreenCanvas.stringState0455 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("invite", -15192);
                if (byteArrayState0015 != null) {
                  DefaultTextWidgetRenderer.stringState0003 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("status_concluded", -15192);
                if (null != byteArrayState0015) {
                  CipherPacketBuffer.stringState0558 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("status_spectate", -15192);
                if (null != byteArrayState0015) {
                  StartupLogoAndNoticeState.stringState0196 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("status_playing", -15192);
                if (null != byteArrayState0015) {
                  LobbySocialTabs.stringState0032 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("status_join", -15192);
                if (null != byteArrayState0015) {
                  PopupActionMenu.stringState0193 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("status_private", -15192);
                if (byteArrayState0015 != null) {
                  AccountRequestAndQuickChatSupport.stringState0408 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("status_full", -15192);
                if (null != byteArrayState0015) {
                  AccountValidationResult.stringState0077 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("players_in_game", -15192);
                if (null != byteArrayState0015) {
                  LoginCredentials.stringState0282 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_are_invited_to_xs_game", -15192);
                if (null != byteArrayState0015) {
                  AccountAndLobbyLabels.stringState0330 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("asking_to_join_xs_game", -15192);
                if (null != byteArrayState0015) {
                  WhirlpoolHasher.stringState0440 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("who_can_join", -15192);
                if (byteArrayState0015 != null) {
                  ChatMessage.stringState0240 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_can_join", -15192);
                if (null != byteArrayState0015) {
                  QuickChatAndWidgetSupport.stringState0602 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_can_ask_to_join", -15192);
                if (null != byteArrayState0015) {
                  HashNode.stringState0051 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_cannot_join_in_progress", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringState0144 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_can_spectate", -15192);
                if (null != byteArrayState0015) {
                  ConfirmedEmailAvailabilityValidator.stringState0537 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("you_can_not_spectate", -15192);
                if (byteArrayState0015 != null) {
                  StatefulWidgetPainter.stringState0039 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("spectate_xs_game", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringState0145 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hide_players_in_xs_game", -15192);
                if (byteArrayState0015 != null) {
                  TileSpriteAssets.stringState0166 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("show_players_in_xs_game", -15192);
                if (null != byteArrayState0015) {
                  LevelProgressStateRequest.stringState0492 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("connecting_to_friend_server_twoline", -15192);
                if (null != byteArrayState0015) {
                  NodeHashTable.stringState0510 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading", -15192);
                if (null != byteArrayState0015) {
                  SoftwareFramebuffer.stringState0616 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("offline", -15192);
                if (null != byteArrayState0015) {
                  ChatFilterAndMembershipState.stringState0475 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("multiconst_invite_only", -15192);
                if (null != byteArrayState0015) {
                  DelegatingCanvas.stringState0124 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("multiconst_clan", -15192);
                if (byteArrayState0015 != null) {
                  MultiplayerRankingResponses.stringState0569 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("multiconst_friends", -15192);
                if (null != byteArrayState0015) {
                  LobbyLabelsAndMode.stringState0390 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("multiconst_similar_rating", -15192);
                if (null != byteArrayState0015) {
                  LobbyGameContextSupport.stringState0223 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("multiconst_open", -15192);
                if (byteArrayState0015 != null) {
                  ClientInputAndArtworkState.stringState0262 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("no_options_available", -15192);
                if (byteArrayState0015 != null) {
                  LinkWidgetPainter.stringState0394 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reportabuse", -15192);
                if (null != byteArrayState0015) {
                  BoundedRandomAccessFile.stringState0231 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("presstabtochat", -15192);
                if (byteArrayState0015 != null) {
                  NameSuggestionsPanel.stringState0114 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pressf10toquickchat", -15192);
                if (null != byteArrayState0015) {
                  FullscreenNoticeType.stringState0338 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("dob_chatdisabled", -15192);
                if (byteArrayState0015 != null) {
                  VertexMesh.stringState0591 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("dob_enterforchat", -15192);
                if (byteArrayState0015 != null) {
                  MenuTransitionTimer.stringState0589 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("tab_hidechattemporarily", -15192);
                if (null != byteArrayState0015) {
                  LoginResponseAndMatchAssets.stringState0420 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("esc_cancelprivatemessage", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveProvider.stringState0382 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("esc_cancelthisline", -15192);
                if (null != byteArrayState0015) {
                  SceneWidgetNode.stringState0318 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("privatequickchat_from_x", -15192);
                if (byteArrayState0015 != null) {
                  CacheWorkQueue.stringState0266 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("privatequickchat_to_x", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveHandshakeAndRasterSupport.stringState0388 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("privatechat_blankarea_explanation", -15192);
                if (byteArrayState0015 != null) {
                  MenuTransitionTimer.stringState0590 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("publicchat_unavailable_ratedgame", -15192);
                if (byteArrayState0015 != null) {
                  LoginCredentialKind.stringState0204 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("privatechat_friend_offline", -15192);
                if (byteArrayState0015 != null) {
                  DisplayMode.stringState0105 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("privatechat_friend_notlisted", -15192);
                if (null != byteArrayState0015) {
                  DraggableWidgetContainer.stringState0496 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("chatviewscrolledup", -15192);
                if (null != byteArrayState0015) {
                  ModalDialog.stringState0059 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("thisisrunescapeclan", -15192);
                if (null != byteArrayState0015) {
                  ComponentContainer.stringState0309 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("thisisrunescapeclan_notowner", -15192);
                if (null != byteArrayState0015) {
                  HashNode.stringState0050 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("runescapeclan", -15192);
                if (null != byteArrayState0015) {
                  HashNode.stringState0052 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rated_membersonly", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_membersonly", -15192);
                if (null != byteArrayState0015) {
                  NetworkArchiveRequest.stringState0428 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_1moreratedgame", -15192);
                if (null != byteArrayState0015) {
                  SoundCache.stringState0432 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_moreratedgames", -15192);
                if (null != byteArrayState0015) {
                  GameBoardSet.stringState0138 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_needrating", -15192);
                if (null != byteArrayState0015) {
                  PacketBuffer.stringState0632 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_unratedonly", -15192);
                if (null != byteArrayState0015) {
                  StartupLogoAndNoticeState.stringState0198 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_notunlocked", -15192);
                if (null != byteArrayState0015) {
                  QuickChatMenu.stringState0253 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_cannotbecombined1", -15192);
                if (null != byteArrayState0015) {
                  DialWidget.stringState0022 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_cannotbecombined2", -15192);
                if (null != byteArrayState0015) {
                  ConfirmedEmailAvailabilityValidator.stringState0535 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playernotmember", -15192);
                if (null != byteArrayState0015) {
                  AnimatedTextPopup.stringState0268 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_younotmember", -15192);
                if (null != byteArrayState0015) {
                  LobbyOptionsArtwork.stringState0484 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playerneedsrating", -15192);
                if (byteArrayState0015 != null) {
                  TextFieldValidator.stringState0636 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_youneedrating", -15192);
                if (byteArrayState0015 != null) {
                  StartupLogoAndNoticeState.stringState0195 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playerneedsratedgames", -15192);
                if (byteArrayState0015 != null) {
                  HighscoreSubmission.stringState0320 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_youneedratedgames", -15192);
                if (null != byteArrayState0015) {
                  PlayerBoardUpdateQueue.stringState0323 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playerneeds1ratedgame", -15192);
                if (null != byteArrayState0015) {
                  BirthDateValidator.stringState0448 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_youneed1ratedgame", -15192);
                if (null != byteArrayState0015) {
                  AppletSessionCookie.stringState0374 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playerhasntunlocked", -15192);
                if (null != byteArrayState0015) {
                  ChatAndSpriteSupport.stringState0089 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_youhaventunlocked", -15192);
                if (null != byteArrayState0015) {
                  ClientNoticeAndTextTables.stringState0540 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_trychanging1", -15192);
                if (byteArrayState0015 != null) {
                  ChatAndSpriteSupport.stringState0091 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_trychanging2", -15192);
                if (byteArrayState0015 != null) {
                  StartupArchiveLoadStep.stringState0405 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_needchanging1", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndMenuFrameState.stringState0177 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_needchanging2", -15192);
                if (null != byteArrayState0015) {
                  HighscoreTableRequests.stringState0036 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_mightchange", -15192);
                if (byteArrayState0015 != null) {
                  StartupFrameRenderer.stringState0279 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playersdontqualify", -15192);
                if (byteArrayState0015 != null) {
                  MusicTrack.stringState0561 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_playersdontqualify_selectgametab", -15192);
                if (null != byteArrayState0015) {
                  EmailFormatValidator.stringState0257 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_unselectedoptions", -15192);
                if (null != byteArrayState0015) {
                  MenuBackgroundState.stringState0235 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_pleaseselectoption1", -15192);
                if (byteArrayState0015 != null) {
                  ChatAndSpriteSupport.stringState0090 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_pleaseselectoption2", -15192);
                if (null != byteArrayState0015) {
                  BirthDateChatEnableForm.stringState0348 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_badnumplayers", -15192);
                if (null != byteArrayState0015) {
                  ClientThemeSetup.stringState0047 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_inviteplayers_or_trychanging1", -15192);
                if (byteArrayState0015 != null) {
                  DirectByteStorage.stringState0187 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_inviteplayers_or_trychanging2", -15192);
                if (byteArrayState0015 != null) {
                  StartupFrameRenderer.stringState0280 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_novalidcombos", -15192);
                if (byteArrayState0015 != null) {
                  BucketBoard.stringState0336 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameopt_pleasetrychanging", -15192);
                if (null != byteArrayState0015) {
                  PlayerNamePrompt.stringState0216 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ra_title", -15192);
                if (byteArrayState0015 != null) {
                  MenuAndChatPrivacySupport.stringState0556 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ra_mutethisplayer", -15192);
                if (byteArrayState0015 != null) {
                  NodeHashTable.stringState0505 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ra_suggestmute", -15192);
                if (null != byteArrayState0015) {
                  EditableTextField.stringState0481 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ra_intro", -15192);
                if (byteArrayState0015 != null) {
                  StandardContentDialog.stringState0423 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ra_intro_no_name", -15192);
                if (null != byteArrayState0015) {
                  StartupScreenshotAndLobbySupport.stringState0219 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ra_explanation", -15192);
                if (null != byteArrayState0015) {
                  AccountRequestAndQuickChatSupport.stringState0407 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_pillar_0", -15192);
                if (null != byteArrayState0015) {
                  TextLayout.stringState0085 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_0_0", -15192);
                if (byteArrayState0015 != null) {
                  VerticalScrollbar.stringState0277 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_0_1", -15192);
                if (null != byteArrayState0015) {
                  PopupActionMenu.stringState0194 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_0_2", -15192);
                if (byteArrayState0015 != null) {
                  NineSliceSprite.stringState0073 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_0_3", -15192);
                if (byteArrayState0015 != null) {
                  LoginCredentialKind.stringState0203 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_0_4", -15192);
                if (byteArrayState0015 != null) {
                  stringState0353 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_0_5", -15192);
                if (byteArrayState0015 != null) {
                  CacheWorkQueue.stringState0264 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_pillar_1", -15192);
                if (byteArrayState0015 != null) {
                  MultiplayerRankingResponses.stringState0568 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_1_0", -15192);
                if (byteArrayState0015 != null) {
                  ByteArrayPoolSupport.stringState0563 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_1_1", -15192);
                if (null != byteArrayState0015) {
                  MenuAndChatPrivacySupport.stringState0555 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
            }
            void loadAccountFormsAndLoadingText() throws java.lang.RuntimeException {
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_1_2", -15192);
                if (byteArrayState0015 != null) {
                  AbstractSprite.stringState0202 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_1_3", -15192);
                if (null != byteArrayState0015) {
                  UsernameLoginCredentials.stringState0624 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_1_4", -15192);
                if (byteArrayState0015 != null) {
                  LobbyGameContextSupport.stringState0222 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_pillar_2", -15192);
                if (byteArrayState0015 != null) {
                  LocalIdentityAndFriendsPanel.stringState0293 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_2_0", -15192);
                if (byteArrayState0015 != null) {
                  PopupLayoutAndChatInputSupport.stringState0593 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_2_1", -15192);
                if (null != byteArrayState0015) {
                  StartupArchiveLoadQueue.stringState0067 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rule_2_2", -15192);
                if (null != byteArrayState0015) {
                  SceneWidgetNode.stringState0319 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("createafreeaccount", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("cancel", -15192);
                if (byteArrayState0015 != null) {
                  ClientPlatformUtilities.stringState0167 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleaselogintoplay", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleaselogin", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleaselogin_member", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("invaliduserorpass", -15192);
                if (null != byteArrayState0015) {
                  FramedAccountTextStyle.stringState0115 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleasetryagain", -15192);
                if (byteArrayState0015 != null) {
                  ChatFilterAndMembershipState.stringState0477 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleasereenterpass", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("playfreeversion", -15192);
                if (null != byteArrayState0015) {
                  DialWidget.stringState0025 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reloadgame", -15192);
                if (byteArrayState0015 != null) {
                  StartupArchiveLoadStep.stringState0406 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("toserverlist", -15192);
                if (byteArrayState0015 != null) {
                  UiComponent.stringState0079 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("tocustomersupport", -15192);
                if (byteArrayState0015 != null) {
                  BirthDateInput.stringState0580 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("changedisplayname", -15192);
                if (byteArrayState0015 != null) {
                  AccountRequestAndQuickChatSupport.stringState0410 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("returntohomepage", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("justplay", -15192);
                if (byteArrayState0015 != null) {
                  ChatHistoryState.stringState0250 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("justplay_excl", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login", -15192);
                if (null != byteArrayState0015) {
                  AchievementsAndQuickChatState.stringState0285 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("goback", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringState0146 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("otheroptions", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("proceed", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("connectingtoserver", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleasewait", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("logging_in", -15192);
                if (byteArrayState0015 != null) {
                  EmailValidationError.stringState0273 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("backtoerror", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleasecheckinternet", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("attemptingtoreconnect", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("connectionlost_reconnecting", -15192);
                if (byteArrayState0015 != null) {
                  LobbySocialTabs.stringState0027 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("connectionlost_withreason", -15192);
                if (null != byteArrayState0015) {
                  NodeHashTableIterator.stringState0099 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("passwordverificationrequired", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("invalidpass", -15192);
                if (null != byteArrayState0015) {
                  QuickChatAndWidgetSupport.stringState0600 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("retry", -15192);
                if (null != byteArrayState0015) {
                  GameAssets.stringState0504 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("back", -15192);
                if (byteArrayState0015 != null) {
                  ModalDialog.stringState0060 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("exitfullscreenmode", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quittowebsite", -15192);
                if (null != byteArrayState0015) {
                  QuickChatMenu.stringState0255 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("connectionrestored", -15192);
                if (byteArrayState0015 != null) {
                  LoginCredentialPayload.stringState0186 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("warning_ifyouquit", -15192);
                if (null != byteArrayState0015) {
                  InterfaceGeometryAndChatSupport.stringState0205 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("warning_ifyouquitorleavepage", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("resubscribe_withoutlosing_fs", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("resubscribe_withoutlosing", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("customersupport_withoutlosing_fs", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("customersupport_withoutlosing", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("js5help_withoutlosing_fs", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("js5help_withoutlosing", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("checkinternet_withoutlosing_fs", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("checkinternet_withoutlosing", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_intro", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_sameaccounttip_unnamed", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("dateofbirthprompt", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fetchingcountrylist", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("countryprompt", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("countrylisterror", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("theonlypersonalquestions", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_submittingdata", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("check", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_pleasechooseausername", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_usernameblurb", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("checkingavailability", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("checking", -15192);
                if (byteArrayState0015 != null) {
                  RichTextWidget.stringState0451 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_namealreadytaken", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_sameaccounttip_named", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_nosuggestions", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alternativelygoback", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_available", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_willnowshowtermsandconditions", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fetchingterms", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("termserror", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_iagree", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_idisagree", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_pleasescrolldowntoaccept", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_linkaddress", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("openinpopupwindow", -15192);
                if (byteArrayState0015 != null) {
                  AccountDialogAndChatSupport.stringState0464 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create", -15192);
                if (byteArrayState0015 != null) {
                  DraggableWidgetContainer.stringState0497 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_pleasechooseapassword", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_passwordblurb", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_nevergivepassword", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("creatingyouraccount", -15192);
                if (byteArrayState0015 != null) {
                  NodeHashTableIterator.stringState0098 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_youmustaccept", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_passwordsdifferent", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_success", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("day", -15192);
                if (null != byteArrayState0015) {
                  KeyboardInputHandler.stringState0356 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("month", -15192);
                if (null != byteArrayState0015) {
                  FullscreenCanvas.stringState0454 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("year", -15192);
                if (byteArrayState0015 != null) {
                  PlayerContextMenu.stringState0419 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,0", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringArrayState0010[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,1", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,2", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringArrayState0010[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,3", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,4", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,5", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringArrayState0010[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,6", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringArrayState0010[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,7", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,8", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuOption.stringArrayState0010[8] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,9", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[9] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,10", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[10] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("monthnames,11", -15192);
                if (null != byteArrayState0015) {
                  GameMenuOption.stringArrayState0010[11] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_welcome", -15192);
                if (byteArrayState0015 != null) {
                  MenuBackgroundState.stringState0234 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_u13_welcome", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_createanaccount", -15192);
                if (null != byteArrayState0015) {
                  ArchiveContainerDecoder.stringState0246 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_username", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_displayname", -15192);
                if (null != byteArrayState0015) {
                  RememberedLoginMethod.stringState0260 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_password", -15192);
                if (byteArrayState0015 != null) {
                  LobbyPanelRenderer.stringState0087 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_password_confirm", -15192);
                if (null != byteArrayState0015) {
                  EmailDomainLabelValidator.stringState0191 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_email", -15192);
                if (null != byteArrayState0015) {
                  ChatVisibilityAndOptionSupport.stringState0153 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_email_confirm", -15192);
                if (byteArrayState0015 != null) {
                  IntHashTable.stringState0378 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_age", -15192);
                if (byteArrayState0015 != null) {
                  WhirlpoolHasher.stringState0444 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_u13_email", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_u13_email_confirm", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_dob", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_country", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alternatives_header", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alternatives_select", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_suggestions", -15192);
                if (null != byteArrayState0015) {
                  ValidationStatusIcon.stringState0188 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_more_suggestions", -15192);
                if (byteArrayState0015 != null) {
                  NineSliceSprite.stringState0074 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_select_alternative", -15192);
                if (null != byteArrayState0015) {
                  DekoBlokoClient.stringState0097 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_optin_news", -15192);
                if (byteArrayState0015 != null) {
                  LocalPlayerAndMenuState.stringState0211 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_agreeterms", -15192);
                if (null != byteArrayState0015) {
                  QuickChatPhrase.stringState0347 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_u13terms", -15192);
                if (null != byteArrayState0015) {
                  ArchiveContainerDecoder.stringState0247 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_username_email", -15192);
                if (byteArrayState0015 != null) {
                  StrongObjectCacheEntry.stringState0548 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_username", -15192);
                if (byteArrayState0015 != null) {
                  PlayerMenuAndTooltipSupport.stringState0514 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_email", -15192);
                if (null != byteArrayState0015) {
                  ClientTextAndPackedDataSupport.stringState0575 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_username_tooltip", -15192);
                if (null != byteArrayState0015) {
                  GameMenuAndAccountSupport.stringState0161 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_password_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_login_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_create_tooltip", -15192);
                if (null != byteArrayState0015) {
                  ClientNoticeAndTextTables.stringState0541 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_justplay_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  SectorCacheStore.stringState0312 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_back_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_no_displayname", -15192);
                if (byteArrayState0015 != null) {
                  DisplayNameSelectionPanel.stringState0102 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_username_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_username_hint", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_displayname_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  RichTextLayout.stringState0136 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_displayname_hint", -15192);
                if (byteArrayState0015 != null) {
                  ChatFilterAndMembershipState.stringState0476 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_password_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  TooltipAndAccountSupport.stringState0609 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_password_hint", -15192);
                if (null != byteArrayState0015) {
                  PlayerMenuAndTooltipSupport.stringState0518 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_password_confirm_tooltip", -15192);
                if (null != byteArrayState0015) {
                  StrongObjectCacheEntry.stringState0547 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_email_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveIndex.stringState0011 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_email_confirm_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  AccountNameState.stringState0004 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_age_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  TileSpriteAssets.stringState0165 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_optin_news_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  DialWidgetPainter.stringState0034 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_u13_email_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_u13_email_confirm_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_dob_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_country_tooltip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_optin_tooltip", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_continue", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_username_unavailable", -15192);
                if (null != byteArrayState0015) {
                  ArchiveProvider.stringState0381 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_username_available", -15192);
                if (null != byteArrayState0015) {
                  ChatAndAccountState.stringState0147 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_namelength", -15192);
                if (null != byteArrayState0015) {
                  FramedAccountTextStyle.stringState0119 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_namechars", -15192);
                if (byteArrayState0015 != null) {
                  HuffmanCodec.stringState0289 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_nameleadingspace", -15192);
                if (null != byteArrayState0015) {
                  BirthDateValidator.stringState0446 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_doublespace", -15192);
                if (byteArrayState0015 != null) {
                  ModelDecodingAndLobbyLabels.stringState0573 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_passchars", -15192);
                if (byteArrayState0015 != null) {
                  AnimatedTileRegion.stringState0566 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_passrepeated", -15192);
                if (null != byteArrayState0015) {
                  GzipDecompressor.stringState0328 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_passlength", -15192);
                if (byteArrayState0015 != null) {
                  LobbyPacketAndAccountSupport.stringState0415 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_passcontainsname", -15192);
                if (null != byteArrayState0015) {
                  AccountDialogAndChatSupport.stringState0463 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_passcontainsemail", -15192);
                if (null != byteArrayState0015) {
                  ClientThemeSetup.stringState0049 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_passcontainsname_partial", -15192);
                if (null != byteArrayState0015) {
                  IntrusiveNodeHashTable.stringState0364 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_checkname", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_invalidemail", -15192);
                if (null != byteArrayState0015) {
                  IntrusiveNodeHashTable.stringState0363 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_email_unavailable", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveNetworkClient.stringState0107 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_invaliddate", -15192);
                if (null != byteArrayState0015) {
                  DelayedInboundPacket.stringState0045 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_invalidage", -15192);
                if (null != byteArrayState0015) {
                  GameConnectionStage.stringState0570 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_yearrange", -15192);
                if (null != byteArrayState0015) {
                  ArchiveIndex.stringState0009 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_alert_mismatch", -15192);
                if (byteArrayState0015 != null) {
                  LobbySocialTabs.stringState0030 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_passwordvalid", -15192);
                if (byteArrayState0015 != null) {
                  BoardArtworkAndLabels.stringState0130 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_emailvalid", -15192);
                if (null != byteArrayState0015) {
                  AccountAndLobbyLabels.stringState0331 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("create_account_success", -15192);
                if (null != byteArrayState0015) {
                  SoftwareFramebuffer.stringState0618 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("invalid_name", -15192);
                if (byteArrayState0015 != null) {
                  SoundAndChatReportSupport.stringState0199 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("cannot_add_yourself", -15192);
                if (null != byteArrayState0015) {
                  NodeHashTable.stringState0506 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unable_to_add_friend", -15192);
                if (byteArrayState0015 != null) {
                  RootInterfaceState.stringState0020 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unable_to_add_ignore", -15192);
                if (byteArrayState0015 != null) {
                  WhirlpoolHasher.stringState0441 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unable_to_delete_friend", -15192);
                if (null != byteArrayState0015) {
                  ReflectionCheckRequest.stringState0316 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unable_to_delete_ignore", -15192);
                if (byteArrayState0015 != null) {
                  DualNode.stringState0043 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("friendlistfull", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringState0053 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("friendlistdupe", -15192);
                if (byteArrayState0015 != null) {
                  GameMenuAndAccountSupport.stringState0162 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("friendnotfound", -15192);
                if (null != byteArrayState0015) {
                  RasterStateSnapshot.stringState0607 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ignorelistfull", -15192);
                if (null != byteArrayState0015) {
                  ContentTransitionDialog.stringState0065 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ignorelistdupe", -15192);
                if (byteArrayState0015 != null) {
                  StandardContentDialog.stringState0422 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ignorenotfound", -15192);
                if (null != byteArrayState0015) {
                  EmailFormatValidator.stringState0258 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("removeignorefirst", -15192);
                if (byteArrayState0015 != null) {
                  LobbyPacketAndAccountSupport.stringState0414 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("removefriendfirst", -15192);
                if (null != byteArrayState0015) {
                  MusicTrackPlayback.stringState0369 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("enterfriend_add", -15192);
                if (null != byteArrayState0015) {
                  LocalPlayerAndMenuState.stringState0213 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("enterfriend_del", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndMenuFrameState.stringState0180 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("enterignore_add", -15192);
                if (null != byteArrayState0015) {
                  NetworkArchiveRequest.stringState0429 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("enterignore_del", -15192);
                if (byteArrayState0015 != null) {
                  LobbyActionsAndArtworkSupport.stringState0063 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("text_removed_from_game", -15192);
                if (null != byteArrayState0015) {
                  AccountFlowStage.stringState0017 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("text_lobby_pleaselogin_free", -15192);
                if (null != byteArrayState0015) {
                  StatefulWidgetPainter.stringState0041 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("opengl", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("sse", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("purejava", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_graphics", -15192);
                if (byteArrayState0015 != null) {
                  IntrusiveNodeHashTable.stringState0365 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_models", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_fonts", -15192);
                if (byteArrayState0015 != null) {
                  Js5ArchiveManager.stringState0361 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_soundeffects", -15192);
                if (byteArrayState0015 != null) {
                  ProxySocketFactory.stringState0495 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_music", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndTextTables.stringState0539 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_instruments", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_levels", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_extradata", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatHelpPanel.stringState0058 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_languages", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_textures", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("waitingfor_animations", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_graphics", -15192);
                if (byteArrayState0015 != null) {
                  LobbyActionsAndArtworkSupport.stringState0064 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_models", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_fonts", -15192);
                if (byteArrayState0015 != null) {
                  ModelDecodingAndLobbyLabels.stringState0574 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_soundeffects", -15192);
                if (byteArrayState0015 != null) {
                  LoginPanel.stringState0224 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_music", -15192);
                if (null != byteArrayState0015) {
                  AgeValidator.stringState0305 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_instruments", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_levels", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_extradata", -15192);
                if (byteArrayState0015 != null) {
                  ClientThemeSetup.stringState0048 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_languages", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_textures", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("loading_animations", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_graphics", -15192);
                if (byteArrayState0015 != null) {
                  AchievementPopupEntry.stringState0582 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_models", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_soundeffects", -15192);
                if (byteArrayState0015 != null) {
                  ReturnedShape.stringState0472 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_music", -15192);
                if (byteArrayState0015 != null) {
                  ClientTextAndPackedDataSupport.stringState0577 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_levels", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_languages", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_animations", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unpacking_toolkit", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("instructions", -15192);
                if (null != byteArrayState0015) {
                  LabeledWidgetContainer.stringState0109 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("tutorial", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("playtutorial", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("sound_colon", -15192);
                if (null != byteArrayState0015) {
                  PointerAndDialogHitTestState.stringState0434 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("music_colon", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndMenuFrameState.stringState0179 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fullscreen", -15192);
                if (byteArrayState0015 != null) {
                  MatchingFieldValidator.stringState0468 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("screensize", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("highscores", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rankings", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("achievements", -15192);
                if (null != byteArrayState0015) {
                  BirthDateChatEnableForm.stringState0350 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("achievementsthisgame", -15192);
                if (null != byteArrayState0015) {
                  BirthDateValidator.stringState0447 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("achievementsthissession", -15192);
                if (null != byteArrayState0015) {
                  ArchiveIndex.stringState0013 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("watchintroduction", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quit", -15192);
                if (byteArrayState0015 != null) {
                  TextLayout.stringState0084 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("login_createaccount", -15192);
                if (null != byteArrayState0015) {
                  ProgressDialog.stringState0461 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("tohighscores", -15192);
                if (null != byteArrayState0015) {
                  VerticalScrollbar.stringState0276 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("returntomainmenu", -15192);
                if (null != byteArrayState0015) {
                  AccountRequestAndQuickChatSupport.stringState0411 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("returntopausemenu", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("returntooptionsmenu_notpaused", -15192);
                if (null != byteArrayState0015) {
                  LinkWidgetPainter.stringState0396 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mainmenu", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pausemenu", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
            }
            void loadMatchDisplayAndMembershipText() throws java.lang.RuntimeException {
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("optionsmenu_notpaused", -15192);
                if (null != byteArrayState0015) {
                  CacheWorkQueue.stringState0265 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("menu", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("selectlevel", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("nextlevel", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("startgame", -15192);
                if (byteArrayState0015 != null) {
                  LobbyGameAndFriendState.stringState0342 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("newgame", -15192);
                if (byteArrayState0015 != null) {
                  SoundCache.stringState0430 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("resumegame", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("resumetutorial", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("skip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("skiptutorial", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("skipending", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("restartlevel", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("endtest", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                if (byteState0002 <= 112) {
                  booleanState0117 = true; return;
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("endgame", -15192);
                if (null != byteArrayState0015) {
                  WeightedObjectCache.stringState0322 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("endtutorial", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ok", -15192);
                if (byteArrayState0015 != null) {
                  ChatHistorySupport.stringState0208 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("on", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("off", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("previous", -15192);
                if (byteArrayState0015 != null) {
                  ContextualClientException.stringState0271 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("prev", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("next", -15192);
                if (byteArrayState0015 != null) {
                  ValidatedTextField.stringState0384 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_colon", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hotseatmultiplayer", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("entermultiplayerlobby", -15192);
                if (byteArrayState0015 != null) {
                  AppletSessionCookie.stringState0373 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("singleplayergame", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("returntogame", -15192);
                if (null != byteArrayState0015) {
                  LobbyMatchSetupSupport.stringState0355 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("endgameresign", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("offerdraw", -15192);
                if (byteArrayState0015 != null) {
                  ComponentContainer.stringState0308 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("canceldraw", -15192);
                if (byteArrayState0015 != null) {
                  BoardArtworkAndLabels.stringState0131 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("acceptdraw", -15192);
                if (null != byteArrayState0015) {
                  LoginResponseAndMatchAssets.stringState0421 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("resign", -15192);
                if (null != byteArrayState0015) {
                  DualNodeDeque.stringState0006 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("returntolobby", -15192);
                if (null != byteArrayState0015) {
                  LobbyLabelsAndMode.stringState0389 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("cont", -15192);
                if (null != byteArrayState0015) {
                  MultiplayerSessionState.stringState0163 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("continue_spectating", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("messages", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_fastest", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_medium", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_best", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_directx", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_opengl", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_java", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_quality_high", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_quality_low", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_mode", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_quality", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mode", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quality", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("keys", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("objective", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("currentobjective", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pressescforpausemenu", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pressescforpausemenuortoskiptutorial", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pressescforoptionsmenu_doesntpause", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pressescforoptionsmenu_doesntpause_short", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("powerups", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("latestlevel_suffix", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_name", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_cannotplayreason", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_cannotplayreason_shorter", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedworld_cannotplayreason", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("memberslevel_name", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("memberslevel_cannotplayreason", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("membersworld_cannotplayreason", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_createtip", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_createtip_line1", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_createtip_line2", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("unreachedlevel_logintip", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("memberslevel_logintip", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("displayname_none", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("levelxofy1", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("levelxofy2", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("levelxofy", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ingame_level", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mouseoveranicon", -15192);
                if (null != byteArrayState0015) {
                  ClientTextAndPackedDataSupport.stringState0579 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("notyetachieved", -15192);
                if (null != byteArrayState0015) {
                  LobbyConnectionAndDisplaySupport.stringState0269 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("achieved", -15192);
                if (null != byteArrayState0015) {
                  Js5ArchiveManager.stringState0360 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("orbpoints", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("orbcoins", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("orbpoints_colon", -15192);
                if (byteArrayState0015 != null) {
                  VerticalScrollbar.stringState0275 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("orbcoins_colon", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatPhrase.stringState0346 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("achieved_colon_description", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("secretachievement", -15192);
                if (byteArrayState0015 != null) {
                  LevelProgressStateRequest.stringState0490 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("no_highscores", -15192);
                if (null != byteArrayState0015) {
                  CachedArchiveSource.stringState0326 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_name", -15192);
                if (null != byteArrayState0015) {
                  ReturnedShapeUpdate.stringState0597 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_level", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_fromlevel", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_tolevel", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_score", -15192);
                if (byteArrayState0015 != null) {
                  PlayerMenuAndTooltipSupport.stringState0516 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_end", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("ingame_score", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("score_colon", -15192);
                if (byteArrayState0015 != null) {
                  NineSliceSprite.stringState0071 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_leavegame", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_offerrematch", -15192);
                if (byteArrayState0015 != null) {
                  ResourceArchive.stringState0287 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_offerrematch_unrated", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringState0261 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_acceptrematch", -15192);
                if (null != byteArrayState0015) {
                  LocalIdentityAndFriendsPanel.stringState0294 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_acceptrematch_unrated", -15192);
                if (byteArrayState0015 != null) {
                  AccountCreationResultPanel.stringState0623 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_cancelrematch", -15192);
                if (byteArrayState0015 != null) {
                  ProxySocketFactory.stringState0493 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_cancelrematch_unrated", -15192);
                if (null != byteArrayState0015) {
                  PcmPlayerService.stringState0467 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_rematchnewgame", -15192);
                if (byteArrayState0015 != null) {
                  QuickChatMenu.stringState0254 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_rematchnewgame_unrated", -15192);
                if (byteArrayState0015 != null) {
                  FramedAccountTextStyle.stringState0117 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_wantstodraw", -15192);
                if (byteArrayState0015 != null) {
                  AccountValidationResult.stringState0076 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_offersrematch", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_offersrematch_unrated", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_youofferrematch", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_youofferrematch_unrated", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_youofferdraw", -15192);
                if (byteArrayState0015 != null) {
                  HighscorePlayerNameEntry.stringState0498 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_youresigned", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_youresigned_rematch", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_hasresignedandleft", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_hasresigned_rematch", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_hasresigned", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_hasleft", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_haswon", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_youhavewon", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_gamedrawn", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_timeremaining", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_x_turn", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_yourturn", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("gameover", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_hidechat", -15192);
                if (null != byteArrayState0015) {
                  DiscardPromptAndLobbyOptions.stringState0314 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_showchat_nounread", -15192);
                if (byteArrayState0015 != null) {
                  LobbyPlayerRow.stringState0531 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_showchat_unread1", -15192);
                if (byteArrayState0015 != null) {
                  PlayerBoardUpdateQueue.stringState0324 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mp_showchat_unread2", -15192);
                if (byteArrayState0015 != null) {
                  BirthDateValidator.stringState0445 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("click_to_quickchat", -15192);
                if (byteArrayState0015 != null) {
                  ChatAndSpriteSupport.stringState0092 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("autorespond", -15192);
                if (null != byteArrayState0015) {
                  AccountValidationRequest.stringState0523 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_help", -15192);
                if (null != byteArrayState0015) {
                  ProgressMessageDialog.stringState0207 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_help_title", -15192);
                if (null != byteArrayState0015) {
                  DisplayMode.stringState0104 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_help,0", -15192);
                if (null != byteArrayState0015) {
                  DelegatingCanvas.stringArrayState0007[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_help,1", -15192);
                if (null != byteArrayState0015) {
                  DelegatingCanvas.stringArrayState0007[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_help,2", -15192);
                if (byteArrayState0015 != null) {
                  DelegatingCanvas.stringArrayState0007[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_help,3", -15192);
                if (null != byteArrayState0015) {
                  DelegatingCanvas.stringArrayState0007[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_help,4", -15192);
                if (byteArrayState0015 != null) {
                  DelegatingCanvas.stringArrayState0007[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_help,5", -15192);
                if (null != byteArrayState0015) {
                  DelegatingCanvas.stringArrayState0007[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_keys,0", -15192);
                if (byteArrayState0015 != null) {
                  CipherPacketBuffer.stringArrayState0049[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_keys,1", -15192);
                if (byteArrayState0015 != null) {
                  CipherPacketBuffer.stringArrayState0049[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_keys,2", -15192);
                if (null != byteArrayState0015) {
                  CipherPacketBuffer.stringArrayState0049[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_keys,3", -15192);
                if (byteArrayState0015 != null) {
                  CipherPacketBuffer.stringArrayState0049[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_keys,4", -15192);
                if (null != byteArrayState0015) {
                  CipherPacketBuffer.stringArrayState0049[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("quickchat_shortcut_keys,5", -15192);
                if (byteArrayState0015 != null) {
                  CipherPacketBuffer.stringArrayState0049[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("keychar_the_character_under_questionmark", -15192);
                if (byteArrayState0015 != null) {
                  AccountNameState.characterState0001 = ContextualClientException.decodeCp1252Byte(byteArrayState0015[0], (byte) 96);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_noratings", -15192);
                if (byteArrayState0015 != null) {
                  BoundedRandomAccessFile.stringState0230 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_rating", -15192);
                if (byteArrayState0015 != null) {
                  EmailDomainLabelValidator.stringState0190 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_played", -15192);
                if (byteArrayState0015 != null) {
                  LobbyLabelsAndMode.stringState0391 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_won", -15192);
                if (byteArrayState0015 != null) {
                  LobbyGameContextSupport.stringState0221 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_lost", -15192);
                if (byteArrayState0015 != null) {
                  AchievementPopupEntry.stringState0583 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_drawn", -15192);
                if (byteArrayState0015 != null) {
                  GameAssets.stringState0501 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("benefits_fullscreen", -15192);
                if (null != byteArrayState0015) {
                  AccountValidationRequest.stringState0522 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("benefits_noadverts", -15192);
                if (byteArrayState0015 != null) {
                  StandardContentDialog.stringState0426 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("benefits_price", -15192);
                if (byteArrayState0015 != null) {
                  ChatHistoryAndReportState.stringState0413 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("members_expansion_benefits,0", -15192);
                if (byteArrayState0015 != null) {
                  AccountFieldStatusIndicator.stringArrayState0027[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("members_expansion_benefits,1", -15192);
                if (null != byteArrayState0015) {
                  AccountFieldStatusIndicator.stringArrayState0027[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("members_expansion_benefits,2", -15192);
                if (byteArrayState0015 != null) {
                  AccountFieldStatusIndicator.stringArrayState0027[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("members_expansion_price_top", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("members_expansion_price_bottom", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_lost_seq,0", -15192);
                if (byteArrayState0015 != null) {
                  MatchingFieldValidator.stringArrayState0037[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_lost_seq,1", -15192);
                if (byteArrayState0015 != null) {
                  MatchingFieldValidator.stringArrayState0037[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_lost_seq,2", -15192);
                if (byteArrayState0015 != null) {
                  MatchingFieldValidator.stringArrayState0037[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_lost_seq,3", -15192);
                if (byteArrayState0015 != null) {
                  MatchingFieldValidator.stringArrayState0037[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_lost", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_restored", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_please_check", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_wait", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_retry", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_resume", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_or", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_exitfs", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_exitfs_quit", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_quit", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_check_fs", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("reconnect_check_nonfs", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_accept_beforeaccept", -15192);
                if (null != byteArrayState0015) {
                  AccountRegistrationPanel.stringState0528 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_button_accept", -15192);
                if (byteArrayState0015 != null) {
                  ArchiveContainerDecoder.stringState0245 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_accept_afteraccept", -15192);
                if (byteArrayState0015 != null) {
                  LoginProgressSupport.stringState0622 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_button_cancel", -15192);
                if (null != byteArrayState0015) {
                  ProxySocketFactory.stringState0494 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_accept_aftercancel", -15192);
                if (null != byteArrayState0015) {
                  ByteArrayPoolSupport.stringState0565 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_accept_countdown_sing", -15192);
                if (byteArrayState0015 != null) {
                  LabeledWidgetContainer.stringState0108 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_accept_countdown_pl", -15192);
                if (null != byteArrayState0015) {
                  EmailDomainLabelValidator.stringState0189 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_nonmember", -15192);
                if (null != byteArrayState0015) {
                  NameSuggestionsPanel.stringState0112 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_button_close", -15192);
                if (byteArrayState0015 != null) {
                  ValidatedTextField.stringState0383 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_button_members", -15192);
                if (null != byteArrayState0015) {
                  QuickChatPhrase.stringState0345 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_unavailable", -15192);
                if (byteArrayState0015 != null) {
                  AccountDialogAndChatSupport.stringState0465 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_unavailable_try_signed_applet", -15192);
                if (null != byteArrayState0015) {
                  NodeHashTable.stringState0507 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_focus", -15192);
                if (byteArrayState0015 != null) {
                  DisplayMode.stringState0103 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_focus_or_resolution", -15192);
                if (null != byteArrayState0015) {
                  TextFieldValidator.stringState0634 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_timeout", -15192);
                if (null != byteArrayState0015) {
                  StartupLogoAndNoticeState.stringState0197 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("fs_button_tryagain", -15192);
                if (byteArrayState0015 != null) {
                  ClientNoticeAndMenuFrameState.stringState0178 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_ui_fs_countdown", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_caption_title", -15192);
                if (null != byteArrayState0015) {
                  ModalDialogHost.stringState0297 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_including_gamename", -15192);
                if (null != byteArrayState0015) {
                  NameSuggestionsPanel.stringState0111 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_full_access_1", -15192);
                if (null != byteArrayState0015) {
                  AccountFlowStage.stringState0015 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_full_access_2", -15192);
                if (byteArrayState0015 != null) {
                  RichTextWidget.stringState0450 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_achievement_count_1", -15192);
                if (byteArrayState0015 != null) {
                  ScorePopup.stringState0486 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_achievement_count_2", -15192);
                if (null != byteArrayState0015) {
                  SocketFactory.stringState0611 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_exclusive_1", -15192);
                if (byteArrayState0015 != null) {
                  SocketFactory.stringState0615 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mb_exclusive_2", -15192);
                if (byteArrayState0015 != null) {
                  ScorePopup.stringState0487 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("me_extra_benefits", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_friend_tip", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_friend_tip_multi", -15192);
                if (null != byteArrayState0015) {
                  AccountFlowStage.stringState0014 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_mode_name,0", -15192);
                if (null != byteArrayState0015) {
                  ArchiveRequest.stringArrayState0041[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_mode_name,1", -15192);
                if (null != byteArrayState0015) {
                  ArchiveRequest.stringArrayState0041[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("hs_mode_name,2", -15192);
                if (null != byteArrayState0015) {
                  ArchiveRequest.stringArrayState0041[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_mode_name,0", -15192);
                if (byteArrayState0015 != null) {
                  PopupLayoutAndChatInputSupport.stringArrayState0054[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_mode_name,1", -15192);
                if (null != byteArrayState0015) {
                  PopupLayoutAndChatInputSupport.stringArrayState0054[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_mode_long_name,0", -15192);
                if (byteArrayState0015 != null) {
                  ArrayWidgetContainer.stringArrayState0025[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("rating_mode_long_name,1", -15192);
                if (null != byteArrayState0015) {
                  ArrayWidgetContainer.stringArrayState0025[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_fixed_size", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_resizable", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_fullscreen", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_done", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_apply", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_title", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_instruction", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("graphics_config_need_memory", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("pleasewait_dotdotdot", -15192);
                if (null != byteArrayState0015) {
                  TextFieldValidator.stringState0633 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("serviceunavailable", -15192);
                if (null != byteArrayState0015) {
                  NanoFrameTimer.stringState0127 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("createtouse", -15192);
                if (byteArrayState0015 != null) {
                  GzipDecompressor.stringState0327 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("achievementsoffline", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("warning", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("DEFAULT_PLAYER_NAME", -15192);
                if (null != byteArrayState0015) {
                  KeyboardEventState.stringState0620 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin1", -15192);
                if (null != byteArrayState0015) {
                  NodeHashTable.stringState0509 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,1", -15192);
                if (byteArrayState0015 != null) {
                  AchievementSubmission.stringArrayState0019[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,2", -15192);
                if (byteArrayState0015 != null) {
                  AchievementSubmission.stringArrayState0019[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,3", -15192);
                if (null != byteArrayState0015) {
                  AchievementSubmission.stringArrayState0019[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,4", -15192);
                if (null != byteArrayState0015) {
                  AchievementSubmission.stringArrayState0019[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,5", -15192);
                if (null != byteArrayState0015) {
                  AchievementSubmission.stringArrayState0019[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,6", -15192);
                if (null != byteArrayState0015) {
                  AchievementSubmission.stringArrayState0019[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin2,7", -15192);
                if (null != byteArrayState0015) {
                  AchievementSubmission.stringArrayState0019[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,1", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringArrayState0014[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,2", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringArrayState0014[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,3", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringArrayState0014[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,4", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringArrayState0014[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,5", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringArrayState0014[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,6", -15192);
                if (null != byteArrayState0015) {
                  ClientInputAndArtworkState.stringArrayState0014[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin3,7", -15192);
                if (byteArrayState0015 != null) {
                  ClientInputAndArtworkState.stringArrayState0014[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("discard", -15192);
                if (byteArrayState0015 != null) {
                  GuestPlayConfirmationForm.stringState0329 = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,1", -15192);
                if (null != byteArrayState0015) {
                  BufferedSocket.stringArrayState0036[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,2", -15192);
                if (null != byteArrayState0015) {
                  BufferedSocket.stringArrayState0036[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,3", -15192);
                if (null != byteArrayState0015) {
                  BufferedSocket.stringArrayState0036[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,4", -15192);
                if (null != byteArrayState0015) {
                  BufferedSocket.stringArrayState0036[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,5", -15192);
                if (null != byteArrayState0015) {
                  BufferedSocket.stringArrayState0036[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,6", -15192);
                if (null != byteArrayState0015) {
                  BufferedSocket.stringArrayState0036[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin4,7", -15192);
                if (byteArrayState0015 != null) {
                  BufferedSocket.stringArrayState0036[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_notloggedin", -15192);
                if (byteArrayState0015 != null) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,1", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringArrayState0002[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,2", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringArrayState0002[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,3", -15192);
                if (null != byteArrayState0015) {
                  HashNode.stringArrayState0002[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,4", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringArrayState0002[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,5", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringArrayState0002[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
            }
            void loadLoginPromptsAndSubscriptionText() throws java.lang.RuntimeException {
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,6", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringArrayState0002[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("mustlogin_alternate,7", -15192);
                if (byteArrayState0015 != null) {
                  HashNode.stringArrayState0002[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,0", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[0] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,1", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[1] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,2", -15192);
                if (byteArrayState0015 != null) {
                  ComponentDecorator.stringArrayState0020[2] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,3", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[3] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,4", -15192);
                if (byteArrayState0015 != null) {
                  ComponentDecorator.stringArrayState0020[4] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,5", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[5] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,6", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[6] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,7", -15192);
                if (byteArrayState0015 != null) {
                  ComponentDecorator.stringArrayState0020[7] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,8", -15192);
                if (byteArrayState0015 != null) {
                  ComponentDecorator.stringArrayState0020[8] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,9", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[9] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,10", -15192);
                if (byteArrayState0015 != null) {
                  ComponentDecorator.stringArrayState0020[10] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,11", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[11] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("subscription_cost_monthly,12", -15192);
                if (null != byteArrayState0015) {
                  ComponentDecorator.stringArrayState0020[12] = MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                byteArrayState0015 = AsyncUrlDownload.readNamedLocalizedGameText("sentence_separator", -15192);
                if (null != byteArrayState0015) {
                  MarkerSliderPainter.decodeCp1252Bytes(byteArrayState0015, 2);
                }
                Sprite.resourceArchiveState0010 = null;
            }
            void run() {
                integerState0515 = DekoBlokoClient.obfuscationControl ? 1 : 0;
                try {
                  loadLoginLobbyAndChatText();
                  if (booleanState0117) return;
                  loadAccountFormsAndLoadingText();
                  if (booleanState0117) return;
                  loadMatchDisplayAndMembershipText();
                  if (booleanState0117) return;
                  loadLoginPromptsAndSubscriptionText();
                  if (booleanState0117) return;
                } catch (java.lang.RuntimeException caughtParameterLocal1) {
                  runtimeExceptionState0002 = caughtParameterLocal1;
                  runtimeExceptionState0003 = runtimeExceptionState0002;
                  runtimeExceptionState0001 = (RuntimeException) (runtimeExceptionState0003);
                  stringBuilderState0004 = new StringBuilder().append("ml.A(");
                  if (resourceArchiveState0012 == null) {
                    stringState0354 = "null";
                  } else {
                    stringState0354 = "{...}";
                  }
                  throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionState0001), ((StringBuilder) (Object) stringBuilderState0004).append(stringState0354).append(',').append(byteState0002).append(')').toString());
                }
                if (integerState0515 != 0) {
                  booleanState0116 = (!GameApplet.booleanState0072);
                  GameApplet.booleanState0072 = booleanState0116;
                }
            }
        }
        ClientTextLoader bodyLocal1 = new ClientTextLoader(resourceArchiveArgument1, byteArgument2);
        bodyLocal1.run();
    }

    static {
        booleanState0115 = false;
        stringState0352 = "Owner";
        stringState0353 = "Scamming";
    }
}
