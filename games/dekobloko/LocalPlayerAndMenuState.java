/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LocalPlayerAndMenuState {
    static String stringState0210;
    static String stringState0211;
    static String stringState0212;
    static String stringState0213;
    static NodeDeque nodeDequeState0009;
    static String stringState0214;
    static GameMenuPanel renderingSupport007State0005;

    final static void advanceGuideAnimation(int integerArgument1) {
        int integerLocal1 = -63 % ((integerArgument1 + 6) / 38);
        DiscardPromptAndLobbyOptions.integerState0396 = DiscardPromptAndLobbyOptions.integerState0396 + 1;
        if (DiscardPromptAndLobbyOptions.integerState0396 >= 140) {
          DiscardPromptAndLobbyOptions.integerState0396 = 0;
          StartupArchiveLoadQueue.advanceGuideBounceAnimation((byte) 71);
          if (0 == DiscardPromptAndLobbyOptions.integerState0396 % 20) {
            TileSpriteRenderer.resetGuideBounceAnimation(true);
            return;
          }
          return;
        }
        StartupArchiveLoadQueue.advanceGuideBounceAnimation((byte) 71);
        if (0 != DiscardPromptAndLobbyOptions.integerState0396 % 20) {
          return;
        }
        TileSpriteRenderer.resetGuideBounceAnimation(true);
    }

    final static void resetChatRateLimiter(byte byteArgument1) {
        if (byteArgument1 != 11) {
          return;
        }
        MouseInput.longState0054 = ClientInputAndArtworkState.correctedCurrentTimeMillis(4);
        AccountFlowStage.integerState0030 = 0;
    }

    final static void drawTwistAndSpecialTileGuide(int integerArgument1, boolean booleanArgument2) {
        UiTextAndColourSupport.drawOutlinedText(130, 256, 16694016, InterfaceSpriteThemeBuilder.stringState0054, integerArgument1 + 82, SceneWidget.renderingSupport009State0007);
        int integerLocal1 = 1 == AgeValidator.integerState0360 ? 140 : 145;
        TileSpriteAssets.rgbSpriteArrayArrayState0006[0][1].drawScaled(82 + integerArgument1, integerLocal1, 18, 18);
        integerLocal1 = integerLocal1 + ((AgeValidator.integerState0360 != 1 ? 16 : 8) + 16 * EmailDomainLabelValidator.drawOutlinedWrappedText(198, 0, integerLocal1, ReturnedShape.stringState0474, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -125, 0, 110 + integerArgument1));
        TileSpriteAssets.rgbSpriteArrayArrayState0006[0][2].drawScaled(integerArgument1 + 108, integerLocal1, 18, 18);
        TileSpriteAssets.rgbSpriteArrayArrayState0006[0][2].drawScaled(integerArgument1 + 108, integerLocal1 + 18, 18, 18);
        TileSpriteAssets.rgbSpriteArrayArrayState0006[0][2].drawScaled(108 + integerArgument1, integerLocal1 + 36, 18, 18);
        TileSpriteAssets.rgbSpriteArrayArrayState0006[0][2].drawScaled(integerArgument1 + 126, 36 + integerLocal1, 18, 18);
        ComponentDecorator.rgbSpriteState0034.draw(156 + integerArgument1, 10 + integerLocal1);
        TileSpriteRenderer.drawHalfSizeMaskedTile(0, 2, 6, 230 + integerArgument1, 36 + integerLocal1, 3, -2);
        TileSpriteRenderer.drawHalfSizeMaskedTile(0, 2, 12, integerArgument1 + 230, integerLocal1 + 18, 3, -1);
        TileSpriteRenderer.drawHalfSizeMaskedTile(0, 2, 8, integerArgument1 + 230, integerLocal1, 3, -1);
        TileSpriteRenderer.drawHalfSizeMaskedTile(0, 2, 1, integerArgument1 + 248, integerLocal1 + 36, 2, -2);
        integerLocal1 = integerLocal1 + (54 + (AgeValidator.integerState0360 == 1 ? 8 : 16));
        TileSpriteAssets.rgbSpriteArrayArrayState0006[3][1].drawScaled(82 + integerArgument1, integerLocal1, 18, 18);
        integerLocal1 = integerLocal1 + EmailDomainLabelValidator.drawOutlinedWrappedText(140, 0, integerLocal1, EditableTextField.stringState0480, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -127, 0, 110 + integerArgument1) * 16;
        QuickChatAndWidgetSupport.drawTwistGuideTileAnimation(InterfaceGeometryAndChatSupport.integerState0264, TextLineMetrics.integerState0534, integerLocal1 - (90 + (AgeValidator.integerState0360 != 1 ? 0 : 16)), integerArgument1 + 242, -1, 0, DiscardPromptAndLobbyOptions.integerState0396);
        SoftwareRaster.drawVerticalLine(309 + integerArgument1, 117, 242, 263172);
        SoftwareRaster.drawVerticalLine(integerArgument1 + 310, 117, 242, 6316128);
        UiTextAndColourSupport.drawOutlinedText(130, 256, 16694016, HighscoreTableRequest.stringState0303, 322 + integerArgument1, SceneWidget.renderingSupport009State0007);
        EmailDomainLabelValidator.drawOutlinedWrappedText(120, 0, 145, FramedAccountTextStyle.stringState0116, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -127, 0, integerArgument1 + 320);
        AppletPageNavigation.rgbSpriteState0005.draw(455 + integerArgument1, 123);
        if (!booleanArgument2) {
          UiTextAndColourSupport.drawOutlinedText(240, 256, 16694016, LoginCredentialPayload.stringState0185, 322 + integerArgument1, SceneWidget.renderingSupport009State0007);
          EmailDomainLabelValidator.drawOutlinedWrappedText(120, 0, 255, RootInterfaceState.stringState0019, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -127, 0, 320 + integerArgument1);
          AccountAndLobbyLabels.rgbSpriteState0032.draw(465 + integerArgument1, 235);
          return;
        }
    }

    final static int getFixedPointSine(int integerArgument1, byte byteArgument2) {
        if (byteArgument2 != -122) {
          stringState0214 = (String) null;
          return RasterViewport.integerArrayState0195[integerArgument1 & 2047];
        }
        return RasterViewport.integerArrayState0195[integerArgument1 & 2047];
    }

    public static void clearStaticReferences(byte byteArgument1) {
        stringState0211 = null;
        nodeDequeState0009 = null;
        stringState0213 = null;
        stringState0212 = null;
        stringState0214 = null;
        if (byteArgument1 <= -127) {
          stringState0210 = null;
          renderingSupport007State0005 = null;
          return;
        }
    }

    final static boolean isMasterChallengeUnavailable(boolean booleanArgument1) {
        boolean stackBooleanLocal1 = false;
        if (booleanArgument1) {
          return true;
        }
        if (StandardContentDialog.isOfflineMode(-30146)) {
          stackBooleanLocal1 = true;
        } else {
          if (Framebuffer.integerState0192 <= 0) {
            return true;
          }
          stackBooleanLocal1 = false;
        }
        return stackBooleanLocal1;
    }

    final static void advanceOtherMenuClosingAnimations(GameMenuPanel renderingSupport007Argument1, byte byteArgument2) {
        RuntimeException stackRuntimeExceptionLocal1 = null;
        StringBuilder stackStringBuilderLocal2 = null;
        String stackStringLocal3 = null;
        RuntimeException caughtExceptionLocal4 = null;
        RuntimeException runtimeExceptionLocal5 = null;
        try {
          if (DualNodeDeque.getLongestLobbyTransitionCountdown(-28199) != 0) {
            renderingSupport007Argument1 = null;
          }
          if (ComponentContainer.renderingSupport007State0006 != renderingSupport007Argument1 &&
            ComponentContainer.renderingSupport007State0006.integerState0363 > 0) {
            ComponentContainer.renderingSupport007State0006.integerState0363 = ComponentContainer.renderingSupport007State0006.integerState0363 - 1;
          }
          if (ChatHistoryAndReportState.renderingSupport007State0007 != null &&
            renderingSupport007Argument1 != ChatHistoryAndReportState.renderingSupport007State0007 &&
            0 < ChatHistoryAndReportState.renderingSupport007State0007.integerState0363) {
            ChatHistoryAndReportState.renderingSupport007State0007.integerState0363 = ChatHistoryAndReportState.renderingSupport007State0007.integerState0363 - 1;
          }
          if (renderingSupport007State0005 != null &&
            renderingSupport007State0005 != renderingSupport007Argument1 &&
            0 < renderingSupport007State0005.integerState0363) {
            renderingSupport007State0005.integerState0363 = renderingSupport007State0005.integerState0363 - 1;
          }
          if (null != MultiplayerRankingTable.renderingSupport007State0003 &&
            MultiplayerRankingTable.renderingSupport007State0003 != renderingSupport007Argument1 &&
            MultiplayerRankingTable.renderingSupport007State0003.integerState0363 > 0) {
            MultiplayerRankingTable.renderingSupport007State0003.integerState0363 = MultiplayerRankingTable.renderingSupport007State0003.integerState0363 - 1;
          }
          if (null != HighscoreTableRequests.renderingSupport007State0001 &&
            renderingSupport007Argument1 != HighscoreTableRequests.renderingSupport007State0001 &&
            HighscoreTableRequests.renderingSupport007State0001.integerState0363 > 0) {
            HighscoreTableRequests.renderingSupport007State0001.integerState0363 = HighscoreTableRequests.renderingSupport007State0001.integerState0363 - 1;
          }
          if (ContentTransitionDialog.renderingSupport007State0002 != null &&
            renderingSupport007Argument1 != ContentTransitionDialog.renderingSupport007State0002 &&
            ContentTransitionDialog.renderingSupport007State0002.integerState0363 > 0) {
            ContentTransitionDialog.renderingSupport007State0002.integerState0363 = ContentTransitionDialog.renderingSupport007State0002.integerState0363 - 1;
          }
          if (null != GameMenuAndAccountSupport.renderingSupport007State0004 &&
            renderingSupport007Argument1 != GameMenuAndAccountSupport.renderingSupport007State0004 &&
            GameMenuAndAccountSupport.renderingSupport007State0004.integerState0363 > 0) {
            GameMenuAndAccountSupport.renderingSupport007State0004.integerState0363 = GameMenuAndAccountSupport.renderingSupport007State0004.integerState0363 - 1;
          }
          if (MenuBackgroundState.rgbSpriteState0020 == MenuAndChatPrivacySupport.rgbSpriteState0060 &&
            renderingSupport007Argument1 != null &&
            20 > renderingSupport007Argument1.integerState0363) {
            renderingSupport007Argument1.integerState0365 = renderingSupport007Argument1.integerState0365 + 16;
            renderingSupport007Argument1.integerState0363 = renderingSupport007Argument1.integerState0363 + 1;
          }
          if (null != ChatHistoryAndReportState.renderingSupport007State0007 &&
            !DebouncedFieldValidator.booleanState0006 &&
            ChatHistoryAndReportState.renderingSupport007State0007.integerState0363 == 0) {
            ChatHistoryAndReportState.renderingSupport007State0007 = null;
          }
          if (HighscoreTableRequests.renderingSupport007State0001 != null &&
            !LoginCredentialPayload.booleanState0048 &&
            HighscoreTableRequests.renderingSupport007State0001.integerState0363 == 0) {
            HighscoreTableRequests.renderingSupport007State0001 = null;
          }
          if (null != MultiplayerRankingTable.renderingSupport007State0003 &&
            !AbuseReportPanel.booleanState0114 &&
            MultiplayerRankingTable.renderingSupport007State0003.integerState0363 == 0) {
            MultiplayerRankingTable.renderingSupport007State0003 = null;
          }
          if (null != renderingSupport007State0005 &&
            !BucketBoard.booleanState0109 &&
            renderingSupport007State0005.integerState0363 == 0) {
            renderingSupport007State0005 = null;
          }
          if (null != ContentTransitionDialog.renderingSupport007State0002 &&
            !LobbyRoomRow.booleanState0203 &&
            ContentTransitionDialog.renderingSupport007State0002.integerState0363 == 0) {
            ContentTransitionDialog.renderingSupport007State0002 = null;
          }
          if (GameMenuAndAccountSupport.renderingSupport007State0004 != null &&
            !SecondaryNodeHashTable.booleanState0121 &&
            GameMenuAndAccountSupport.renderingSupport007State0004.integerState0363 == 0) {
            GameMenuAndAccountSupport.renderingSupport007State0004 = null;
          }
          if (null != ComponentContainer.renderingSupport007State0006) {
            ComponentContainer.renderingSupport007State0006.advanceMenuTransitionSpring((byte) 111);
          }
          if (ChatHistoryAndReportState.renderingSupport007State0007 != null) {
            ChatHistoryAndReportState.renderingSupport007State0007.advanceMenuTransitionSpring((byte) 118);
          }
          if (byteArgument2 != 95) {
            return;
          }
          if (null != renderingSupport007State0005) {
            renderingSupport007State0005.advanceMenuTransitionSpring((byte) 122);
          }
          if (MultiplayerRankingTable.renderingSupport007State0003 != null) {
            MultiplayerRankingTable.renderingSupport007State0003.advanceMenuTransitionSpring((byte) 127);
          }
          if (null != HighscoreTableRequests.renderingSupport007State0001) {
            HighscoreTableRequests.renderingSupport007State0001.advanceMenuTransitionSpring((byte) 122);
          }
          if (null != ContentTransitionDialog.renderingSupport007State0002) {
            ContentTransitionDialog.renderingSupport007State0002.advanceMenuTransitionSpring((byte) 108);
          }
          if (GameMenuAndAccountSupport.renderingSupport007State0004 == null) {
            return;
          }
          GameMenuAndAccountSupport.renderingSupport007State0004.advanceMenuTransitionSpring((byte) 122);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal6) {
          caughtExceptionLocal4 = caughtParameterLocal6;
          runtimeExceptionLocal5 = caughtExceptionLocal4;
          stackRuntimeExceptionLocal1 = runtimeExceptionLocal5;
          stackStringBuilderLocal2 = new StringBuilder().append("h.H(");
          if (renderingSupport007Argument1 == null) {
            stackStringLocal3 = "null";
          } else {
            stackStringLocal3 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal1), ((StringBuilder) (Object) stackStringBuilderLocal2).append(stackStringLocal3).append(',').append(byteArgument2).append(')').toString());
        }
    }

    final static int countSetBits(int integerArgument1, int integerArgument2) {
        int integerLocal1 = 77 / ((integerArgument2 + 6) / 41);
        integerArgument1 = ((integerArgument1 & -1431655766) >>> 1) + (integerArgument1 & 1431655765);
        integerArgument1 = (integerArgument1 & 858993459) + ((-858993460 & integerArgument1) >>> 2);
        integerArgument1 = 252645135 & integerArgument1 + (integerArgument1 >>> 4);
        integerArgument1 = integerArgument1 + (integerArgument1 >>> 8);
        integerArgument1 = integerArgument1 + (integerArgument1 >>> 16);
        return integerArgument1 & 255;
    }

    static {
        stringState0211 = "Please send me news and updates (I can unsubscribe at any time)";
        stringState0213 = "Enter name of friend to add to list";
        stringState0210 = "Waiting for <%0> to start the game...";
        stringState0214 = "Yes";
    }
}
