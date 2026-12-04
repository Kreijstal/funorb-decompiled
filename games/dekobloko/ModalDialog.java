/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ModalDialog extends ComponentContainer {
    static int integerState0073;
    boolean booleanState0011;
    private ModalDialogHost uiComponentPart016State0002;
    static String stringState0059;
    static PlatformService platformServiceState0001;
    static SceneWidget sceneWidgetState0008;
    private int integerState0074;
    static char[] characterArrayState0003;
    static String stringState0060;

    private final int getTargetAlpha(int integerArgument1) {
        if (integerArgument1 != -10604) {
          return -74;
        }
        return !this.booleanState0011 ? 0 : this.uiComponentPart016State0002.getTopOpenDialog((byte) -83) == this ? 256 : 0;
    }

    final void setCenteredSize(int integerArgument1, int integerArgument2, int integerArgument3) {
        if (integerArgument1 <= 92) {
          this.advanceDialogAnimation((byte) -10);
        }
        this.setBounds(integerArgument3, integerArgument2, TextLayout.integerState0111 - integerArgument2 >> 1, -integerArgument3 + AchievementPopupEntry.integerState0836 >> 1, -16555);
    }

    final void drawWidget(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        if (this.integerState0074 == 0) {
          return;
        }
        if (256 <= this.integerState0074) {
          if (integerArgument3 != 0) {
            return;
          }
          this.drawDialogBackground(-128, integerArgument4 + this.integerState0104, integerArgument1 + this.integerState0110);
          super.drawWidget(integerArgument1, -122, integerArgument3, integerArgument4);
          return;
        }
        if (null == NodeHashTable.rgbSpriteState0055 ||
          !(this.integerState0107 <= NodeHashTable.rgbSpriteState0055.integerState0258) ||
          !(this.integerState0108 <= NodeHashTable.rgbSpriteState0055.integerState0255)) {
          NodeHashTable.rgbSpriteState0055 = new RgbSprite(this.integerState0107, this.integerState0108);
        }
        ValidationStatus.bindSpriteRasterBuffer(true, NodeHashTable.rgbSpriteState0055);
        SoftwareRaster.clearRaster();
        this.drawDialogBackground(-128, 0, 0);
        super.drawWidget(-this.integerState0110 - integerArgument1, -116, integerArgument3, -integerArgument4 - this.integerState0104);
        ByteStorage.popRasterState((byte) -5);
        NodeHashTable.rgbSpriteState0055.drawWithOpacity(this.integerState0110 + integerArgument1, this.integerState0104 + integerArgument4, this.integerState0074);
        if (integerArgument2 >= -103) {
          this.integerState0074 = -41;
        }
    }

    ModalDialog(ModalDialogHost uiComponentPart016Argument1, int integerArgument2, int integerArgument3) {
        super(-integerArgument2 + TextLayout.integerState0111 >> 1, AchievementPopupEntry.integerState0836 - integerArgument3 >> 1, integerArgument2, integerArgument3, (WidgetRenderer) null);
        try {
          this.booleanState0011 = false;
          this.integerState0074 = 0;
          this.uiComponentPart016State0002 = uiComponentPart016Argument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "bl.<init>(" + (uiComponentPart016Argument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ',' + integerArgument3 + ')');
        }
    }

    final UiComponent getFocusedChild(byte byteArgument1) {
        UiComponent uiComponentLocal1 = super.getFocusedChild(byteArgument1);
        if (uiComponentLocal1 != null) {
          return uiComponentLocal1;
        }
        return (UiComponent) (this);
    }

    final static void showClientNotice(int integerArgument1, int integerArgument2, boolean booleanArgument3) {
        int stackIntegerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        String[] stackStringArrayLocal3 = null;
        int stackIntegerLocal4 = 0;
        String stackStringLocal5 = null;
        String[] stackStringArrayLocal6 = null;
        int stackIntegerLocal7 = 0;
        String stackStringLocal8 = null;
        boolean stackBooleanLocal9 = false;
        String stackStringLocal10 = null;
        boolean stackBooleanLocal11 = false;
        int stackIntegerLocal12 = 0;
        int stackIntegerLocal13 = 0;
        RuntimeException caughtExceptionLocal14 = null;
        int integerLocal15 = 0;
        RuntimeException runtimeExceptionLocal16 = null;
        int integerLocal17 = 0;
        String[] stringArrayLocal18 = null;
        int integerLocal19 = 0;
        int integerLocal20 = 0;
        int integerLocal21 = 0;
        int integerLocal22 = 0;
        int integerLocal23 = 0;
        String[] stringArrayLocal24 = null;
        String stringLocal25 = null;
        String stringLocal26 = null;
        String[] stringArrayLocal27;
        int integerLocal28;
        int integerLocal29;
        int integerLocal30;
        int integerLocal31;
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
        integerLocal23 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          ClientNoticeAndMenuFrameState.booleanState0046 = true;
          StatefulWidgetPainter.integerState0054 = integerArgument2;
          if (StatefulWidgetPainter.integerState0054 == 0) {
            integerLocal15 = PasswordValidator.wrapBalancedText(NameSuggestionsPanel.stringState0112, 124, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
            integerLocal17 = 3 + integerLocal15;
            EditableTextField.stringArrayState0039 = new String[integerLocal17];
            LocalIdentityAndFriendsPanel.integerArrayState0119 = new int[integerLocal17];
            for (integerLocal19 = 0; integerLocal19 < integerLocal17; integerLocal19++) {
              LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal19] = -1;
            }
            BirthDateValidator.integerArrayState0192 = new int[2];
            for (integerLocal19 = 0; integerLocal15 > integerLocal19; integerLocal19++) {
              EditableTextField.stringArrayState0039[integerLocal19] = VertexMesh.stringArrayState0053[integerLocal19];
            }
            EditableTextField.stringArrayState0039[integerLocal17 - 3] = "";
            EditableTextField.stringArrayState0039[-2 + integerLocal17] = QuickChatPhrase.stringState0345;
            LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal17 - 2] = 0;
            BirthDateValidator.integerArrayState0192[0] = 4;
            EditableTextField.stringArrayState0039[-1 + integerLocal17] = ValidatedTextField.stringState0383;
            LocalIdentityAndFriendsPanel.integerArrayState0119[-1 + integerLocal17] = 1;
            BirthDateValidator.integerArrayState0192[1] = 5;
          } else if (StatefulWidgetPainter.integerState0054 == 1) {
            integerLocal15 = PasswordValidator.wrapBalancedText(NameSuggestionsPanel.stringState0112, 96, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
            integerLocal17 = integerLocal15 + 2;
            LocalIdentityAndFriendsPanel.integerArrayState0119 = new int[integerLocal17];
            EditableTextField.stringArrayState0039 = new String[integerLocal17];
            for (integerLocal19 = 0; integerLocal17 > integerLocal19; integerLocal19++) {
              LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal19] = -1;
            }
            BirthDateValidator.integerArrayState0192 = new int[1];
            for (integerLocal19 = 0; integerLocal19 < integerLocal15; integerLocal19++) {
              EditableTextField.stringArrayState0039[integerLocal19] = VertexMesh.stringArrayState0053[integerLocal19];
            }
            EditableTextField.stringArrayState0039[-2 + integerLocal17] = "";
            EditableTextField.stringArrayState0039[-1 + integerLocal17] = ValidatedTextField.stringState0383;
            LocalIdentityAndFriendsPanel.integerArrayState0119[-1 + integerLocal17] = 0;
            BirthDateValidator.integerArrayState0192[0] = 5;
          } else if (StatefulWidgetPainter.integerState0054 != 2) {
            if (StatefulWidgetPainter.integerState0054 == 3) {
              if (!GzipDecompressor.platformServiceState0003.booleanState0043) {
                integerLocal15 = PasswordValidator.wrapBalancedText(NodeHashTable.stringState0507, 81, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
              } else {
                integerLocal15 = PasswordValidator.wrapBalancedText(AccountDialogAndChatSupport.stringState0465, 99, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
              }
              integerLocal17 = 2 + integerLocal15;
              EditableTextField.stringArrayState0039 = new String[integerLocal17];
              LocalIdentityAndFriendsPanel.integerArrayState0119 = new int[integerLocal17];
              for (integerLocal19 = 0; integerLocal19 < integerLocal17; integerLocal19++) {
                LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal19] = -1;
              }
              BirthDateValidator.integerArrayState0192 = new int[1];
              for (integerLocal19 = 0; integerLocal19 < integerLocal15; integerLocal19++) {
                EditableTextField.stringArrayState0039[integerLocal19] = VertexMesh.stringArrayState0053[integerLocal19];
              }
              EditableTextField.stringArrayState0039[integerLocal17 - 2] = "";
              EditableTextField.stringArrayState0039[integerLocal17 - 1] = ValidatedTextField.stringState0383;
              LocalIdentityAndFriendsPanel.integerArrayState0119[-1 + integerLocal17] = 0;
              BirthDateValidator.integerArrayState0192[0] = 5;
            } else if (StatefulWidgetPainter.integerState0054 == 4) {
              integerLocal15 = PasswordValidator.wrapBalancedText(DisplayMode.stringState0103, 117, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
              integerLocal17 = 2 + integerLocal15;
              LocalIdentityAndFriendsPanel.integerArrayState0119 = new int[integerLocal17];
              EditableTextField.stringArrayState0039 = new String[integerLocal17];
              for (integerLocal19 = 0; integerLocal17 > integerLocal19; integerLocal19++) {
                LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal19] = -1;
              }
              BirthDateValidator.integerArrayState0192 = new int[1];
              for (integerLocal19 = 0; integerLocal15 > integerLocal19; integerLocal19++) {
                EditableTextField.stringArrayState0039[integerLocal19] = VertexMesh.stringArrayState0053[integerLocal19];
              }
              EditableTextField.stringArrayState0039[-2 + integerLocal17] = "";
              EditableTextField.stringArrayState0039[integerLocal17 - 1] = ValidatedTextField.stringState0383;
              LocalIdentityAndFriendsPanel.integerArrayState0119[-1 + integerLocal17] = 0;
              BirthDateValidator.integerArrayState0192[0] = 5;
            } else {
              if (StatefulWidgetPainter.integerState0054 != 5) {
                throw new IllegalArgumentException();
              }
              integerLocal15 = PasswordValidator.wrapBalancedText(StartupLogoAndNoticeState.stringState0197, 76, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
              integerLocal17 = 3 + integerLocal15;
              EditableTextField.stringArrayState0039 = new String[integerLocal17];
              LocalIdentityAndFriendsPanel.integerArrayState0119 = new int[integerLocal17];
              for (integerLocal19 = 0; integerLocal19 < integerLocal17; integerLocal19++) {
                LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal19] = -1;
              }
              BirthDateValidator.integerArrayState0192 = new int[2];
              for (integerLocal19 = 0; integerLocal15 > integerLocal19; integerLocal19++) {
                EditableTextField.stringArrayState0039[integerLocal19] = VertexMesh.stringArrayState0053[integerLocal19];
              }
              EditableTextField.stringArrayState0039[-3 + integerLocal17] = "";
              EditableTextField.stringArrayState0039[integerLocal17 - 2] = ClientNoticeAndMenuFrameState.stringState0178;
              LocalIdentityAndFriendsPanel.integerArrayState0119[-2 + integerLocal17] = 0;
              BirthDateValidator.integerArrayState0192[0] = 3;
              EditableTextField.stringArrayState0039[integerLocal17 - 1] = ValidatedTextField.stringState0383;
              LocalIdentityAndFriendsPanel.integerArrayState0119[-1 + integerLocal17] = 1;
              BirthDateValidator.integerArrayState0192[1] = 5;
            }
          } else {
            integerLocal15 = PasswordValidator.wrapBalancedText(NodeHashTableIterator.substituteIndexedPlaceholders(91, LabeledWidgetContainer.stringState0108, new String[]{"<br><%0><br>"}), 86, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
            integerLocal17 = -1;
            for (integerLocal19 = 0; integerLocal19 < integerLocal15; integerLocal19++) {
              if (!"<%0>".equals(VertexMesh.stringArrayState0053[integerLocal19])) {
                continue;
              }
              integerLocal17 = integerLocal19;
              break;
            }
            if (integerLocal17 == -1) {
              throw new IllegalStateException();
            }
            MatchOptionsAndSpecialTileArt.stringArrayState0047 = new String[integerLocal17];
            ArrayBlockSupport.copyObjectRange(VertexMesh.stringArrayState0053, 0, MatchOptionsAndSpecialTileArt.stringArrayState0047, 0, integerLocal17);
            ClientException.stringArrayState0006 = new String[-1 + (integerLocal15 - integerLocal17)];
            ArrayBlockSupport.copyObjectRange(VertexMesh.stringArrayState0053, 1 + integerLocal17, ClientException.stringArrayState0006, 0, -integerLocal17 + integerLocal15 - 1);
            integerLocal17 = -1;
            integerLocal15 = PasswordValidator.wrapBalancedText(NodeHashTableIterator.substituteIndexedPlaceholders(86, EmailDomainLabelValidator.stringState0189, new String[]{"<br><%0><br>"}), 112, LobbyLabelsAndMode.integerState0568, VertexMesh.stringArrayState0053, EditableTextField.bitmapFontState0019);
            for (integerLocal19 = 0; integerLocal19 < integerLocal15; integerLocal19++) {
              if (!"<%0>".equals(VertexMesh.stringArrayState0053[integerLocal19])) {
                continue;
              }
              integerLocal17 = integerLocal19;
              break;
            }
            if (-1 == integerLocal17) {
              throw new IllegalStateException();
            }
            BirthDateInput.stringArrayState0051 = new String[integerLocal17];
            ArrayBlockSupport.copyObjectRange(VertexMesh.stringArrayState0053, 0, BirthDateInput.stringArrayState0051, 0, integerLocal17);
            LobbyContactRow.stringArrayState0057 = new String[integerLocal15 - (integerLocal17 + 1)];
            ArrayBlockSupport.copyObjectRange(VertexMesh.stringArrayState0053, integerLocal17 + 1, LobbyContactRow.stringArrayState0057, 0, -1 + (-integerLocal17 + integerLocal15));
            if (MatchOptionsAndSpecialTileArt.stringArrayState0047.length >= BirthDateInput.stringArrayState0051.length) {
              stackIntegerLocal1 = MatchOptionsAndSpecialTileArt.stringArrayState0047.length;
            } else {
              stackIntegerLocal1 = BirthDateInput.stringArrayState0051.length;
            }
            integerLocal19 = stackIntegerLocal1;
            if (ClientException.stringArrayState0006.length < LobbyContactRow.stringArrayState0057.length) {
              stackIntegerLocal2 = LobbyContactRow.stringArrayState0057.length;
            } else {
              stackIntegerLocal2 = ClientException.stringArrayState0006.length;
            }
            integerLocal20 = stackIntegerLocal2;
            integerLocal21 = integerLocal19 + (7 + integerLocal20);
            EditableTextField.stringArrayState0039 = new String[integerLocal21];
            LocalIdentityAndFriendsPanel.integerArrayState0119 = new int[integerLocal21];
            for (integerLocal22 = 0; integerLocal21 > integerLocal22; integerLocal22++) {
              LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal22] = -1;
            }
            BirthDateValidator.integerArrayState0192 = new int[2];
            EditableTextField.stringArrayState0039[1] = ArchiveContainerDecoder.stringState0245;
            LocalIdentityAndFriendsPanel.integerArrayState0119[1] = 0;
            EditableTextField.stringArrayState0039[0] = AccountRegistrationPanel.stringState0528;
            BirthDateValidator.integerArrayState0192[0] = 5;
            EditableTextField.stringArrayState0039[2] = LoginProgressSupport.stringState0622;
            LocalIdentityAndFriendsPanel.integerArrayState0119[3] = 1;
            EditableTextField.stringArrayState0039[3] = ProxySocketFactory.stringState0494;
            EditableTextField.stringArrayState0039[4] = ByteArrayPoolSupport.stringState0565;
            BirthDateValidator.integerArrayState0192[1] = 2;
            EditableTextField.stringArrayState0039[5] = "";
            for (integerLocal39 = 0; integerLocal39 < integerLocal19; integerLocal39++) {
              stackStringArrayLocal3 = EditableTextField.stringArrayState0039;
              stackIntegerLocal4 = integerLocal39 + 6;
              if (-integerLocal19 + (integerLocal39 + BirthDateInput.stringArrayState0051.length) >= 0) {
                stackStringLocal5 = BirthDateInput.stringArrayState0051[-integerLocal19 + (BirthDateInput.stringArrayState0051.length + integerLocal39)];
              } else {
                stackStringLocal5 = "";
              }
              stackStringArrayLocal3[stackIntegerLocal4] = stackStringLocal5;
            }
            EditableTextField.stringArrayState0039[integerLocal19 + 6] = null;
            LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal19 + 6] = -2;
            for (integerLocal40 = 0; integerLocal40 < integerLocal20; integerLocal40++) {
              stackStringArrayLocal6 = EditableTextField.stringArrayState0039;
              stackIntegerLocal7 = 7 - (-integerLocal19 - integerLocal40);
              if (LobbyContactRow.stringArrayState0057.length <= integerLocal40) {
                stackStringLocal8 = "";
              } else {
                stackStringLocal8 = LobbyContactRow.stringArrayState0057[integerLocal40];
              }
              stackStringArrayLocal6[stackIntegerLocal7] = stackStringLocal8;
            }
            FramedAccountTextStyle.longState0007 = ClientInputAndArtworkState.correctedCurrentTimeMillis(4);
          }
          if (integerArgument1 > -8) {
            platformServiceState0001 = (PlatformService) null;
          }
          LocalIdentityAndFriendsPanel.mixedSupport116State0001.integerState0756 = BirthDateValidator.integerArrayState0192.length;
          integerLocal33 = 0;
          for (integerLocal34 = 0; integerLocal34 < EditableTextField.stringArrayState0039.length; integerLocal34++) {
            stackBooleanLocal9 = false;
            stackStringLocal10 = EditableTextField.stringArrayState0039[integerLocal34];
            stackBooleanLocal11 = !(LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal34] < 0);
            integerLocal28 = NodeHashTable.measureNoticeTextWidth(stackBooleanLocal9, stackStringLocal10, stackBooleanLocal11);
            if (integerLocal28 > integerLocal33) {
              integerLocal33 = integerLocal28;
            }
          }
          if (StatefulWidgetPainter.integerState0054 == 2) {
            stringArrayLocal24 = MatchOptionsAndSpecialTileArt.stringArrayState0047;
            stringArrayLocal18 = stringArrayLocal24;
            for (integerLocal29 = 0; stringArrayLocal24.length > integerLocal29; integerLocal29++) {
              stringLocal25 = stringArrayLocal24[integerLocal29];
              integerLocal37 = NodeHashTable.measureNoticeTextWidth(false, stringLocal25, false);
              if (integerLocal37 > integerLocal33) {
                integerLocal33 = integerLocal37;
              }
            }
            stringArrayLocal27 = ClientException.stringArrayState0006;
            for (integerLocal41 = 0; integerLocal41 < stringArrayLocal27.length; integerLocal41++) {
              stringLocal26 = stringArrayLocal27[integerLocal41];
              integerLocal42 = NodeHashTable.measureNoticeTextWidth(false, stringLocal26, false);
              if (integerLocal33 < integerLocal42) {
                integerLocal33 = integerLocal42;
              }
            }
          }
          QuickChatMenu.integerState0330 = (BufferedSocket.integerState0665 + AccountFieldStatusIndicator.integerState0575 << 1) * LocalIdentityAndFriendsPanel.mixedSupport116State0001.integerState0756;
          DisplayModeController.integerState0700 = -(integerLocal33 >> 1) + (integerLocal33 + BufferedSocket.integerState0661);
          SoundAndChatReportSupport.integerState0251 = BufferedSocket.integerState0661 - (integerLocal33 >> 1);
          for (integerLocal35 = 0; EditableTextField.stringArrayState0039.length > integerLocal35; integerLocal35++) {
            stackIntegerLocal12 = QuickChatMenu.integerState0330;
            if (LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal35] < 0) {
              stackIntegerLocal13 = GameMenuPanel.integerState0362;
            } else {
              stackIntegerLocal13 = NineSliceSprite.integerState0100;
            }
            QuickChatMenu.integerState0330 = stackIntegerLocal12 + stackIntegerLocal13;
          }
          ClientPlatformUtilities.integerState0221 = MultiplayerRankingResponses.integerState0819 - (QuickChatMenu.integerState0330 >> 1);
          LobbyPlayerRow.integerArrayArrayState0020 = new int[EditableTextField.stringArrayState0039.length][];
          integerLocal36 = 0;
          integerLocal30 = ClientPlatformUtilities.integerState0221;
          while (EditableTextField.stringArrayState0039.length > integerLocal36) {
            integerLocal31 = LocalIdentityAndFriendsPanel.integerArrayState0119[integerLocal36];
            if (integerLocal31 >= 0) {
              integerLocal38 = NodeHashTable.measureNoticeTextWidth(false, EditableTextField.stringArrayState0039[integerLocal36], true);
              integerLocal30 = integerLocal30 + BufferedSocket.integerState0665;
              integerLocal32 = BufferedSocket.integerState0661 - (integerLocal38 >> 1);
              LobbyPlayerRow.integerArrayArrayState0020[integerLocal36] = new int[4];
              LobbyPlayerRow.integerArrayArrayState0020[integerLocal36][0] = integerLocal32 - GrowableIntArray.integerState0499;
              LobbyPlayerRow.integerArrayArrayState0020[integerLocal36][1] = integerLocal30;
              LobbyPlayerRow.integerArrayArrayState0020[integerLocal36][2] = integerLocal38 + (GrowableIntArray.integerState0499 << 1);
              integerLocal30 = integerLocal30 + ((AccountFieldStatusIndicator.integerState0575 << 1) + BufferedSocket.integerState0665 + NineSliceSprite.integerState0100);
              LobbyPlayerRow.integerArrayArrayState0020[integerLocal36][3] = NineSliceSprite.integerState0100 + (AccountFieldStatusIndicator.integerState0575 << 1);
            } else {
              integerLocal30 = integerLocal30 + GameMenuPanel.integerState0362;
            }
            integerLocal36++;
          }
          if (StatefulWidgetPainter.integerState0054 != 2) {
            LocalIdentityAndFriendsPanel.mixedSupport116State0001.initializeSelection(0, 0, ClientNoticeAndOverlaySupport.findClientNoticeButtonAt(HashNode.integerState0069, (byte) -81, PointerAndDialogHitTestState.integerState0590), booleanArgument3);
          } else {
            LocalIdentityAndFriendsPanel.mixedSupport116State0001.initializeSelection(-1, 0, -1, booleanArgument3);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal43) {
          caughtExceptionLocal14 = caughtParameterLocal43;
          runtimeExceptionLocal16 = caughtExceptionLocal14;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal16), "bl.IC(" + integerArgument1 + ',' + integerArgument2 + ',' + booleanArgument3 + ')');
        }
    }

    final static void drawSpecialItemsGuidePage(int integerArgument1, int integerArgument2) {
        int integerLocal1;
        UiTextAndColourSupport.drawOutlinedText(130, integerArgument2 ^ 12362, 16694016, GrowableIntArray.stringState0339, 80 + integerArgument1, SceneWidget.renderingSupport009State0007);
        int integerLocal2 = 145;
        AgeValidator.rgbSpriteState0026.drawScaled(integerArgument1 + 82, integerLocal2, 18, 18);
        integerLocal2 = integerLocal2 + (16 + EmailDomainLabelValidator.drawOutlinedWrappedText(188, 0, integerLocal2, SecondaryNodeHashTable.stringState0367, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -127, 0, integerArgument1 + 110) * 16);
        MatchOptionsAndSpecialTileArt.getThemedSpecialTileSprite(true, 2).drawScaled(82 + integerArgument1, integerLocal2, 18, 18);
        integerLocal2 = integerLocal2 + ((AgeValidator.integerState0360 == 0 ? 16 : 0) + EmailDomainLabelValidator.drawOutlinedWrappedText(188, 0, integerLocal2, GameTextResources.stringState0301, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -127, 0, integerArgument1 + 110) * 16);
        GameplayControls.drawSpecialTileMatchAnimation(TextLineMetrics.integerState0534, integerArgument1 + 190, 3, InterfaceGeometryAndChatSupport.integerState0264, DiscardPromptAndLobbyOptions.integerState0396, integerLocal2, -22981);
        SoftwareRaster.drawVerticalLine(309 + integerArgument1, 117, 242, 263172);
        SoftwareRaster.drawVerticalLine(310 + integerArgument1, 117, 242, 6316128);
        UiTextAndColourSupport.drawOutlinedText(130, integerArgument2 ^ 12362, 16694016, LobbyPanelTransitions.stringState0233, 320 + integerArgument1, SceneWidget.renderingSupport009State0007);
        integerLocal1 = 145;
        MatchOptionsAndSpecialTileArt.getThemedSpecialTileSprite(true, 0).drawScaled(320 + integerArgument1, integerLocal1, 18, 18);
        integerLocal1 = integerLocal1 + (16 * EmailDomainLabelValidator.drawOutlinedWrappedText(212, 0, integerLocal1, DelegatingCanvas.stringState0123, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -128, 0, 348 + integerArgument1) + 16);
        if (integerArgument2 != 12618) {
          ModalDialog.showClientNotice(105, 85, false);
        }
        UiTextAndColourSupport.drawOutlinedText(integerLocal1 + 14, 256, 16694016, HighscoreTableRequest.stringState0303, integerArgument1 + 320, SceneWidget.renderingSupport009State0007);
        integerLocal1 += 29;
        MatchOptionsAndSpecialTileArt.getThemedSpecialTileSprite(true, 3).drawScaled(integerArgument1 + 320, integerLocal1, 18, 18);
        integerLocal1 = integerLocal1 + (16 + EmailDomainLabelValidator.drawOutlinedWrappedText(212, 0, integerLocal1, AchievementSubmission.stringState0313, 16, 64, 16777215, DraggableWidgetContainer.renderingSupport009State0005, (byte) -128, 0, 348 + integerArgument1) * 16);
    }

    boolean snapDialogAnimation(byte byteArgument1) {
        boolean stackBooleanLocal1 = false;
        this.integerState0074 = this.getTargetAlpha(-10604);
        if (byteArgument1 < 77) {
          this.booleanState0011 = false;
        }
        stackBooleanLocal1 = (0 == this.integerState0074) && (!this.booleanState0011);
        return stackBooleanLocal1;
    }

    boolean advanceDialogAnimation(byte byteArgument1) {
        int integerLocal1;
        int integerLocal2;
        boolean stackBooleanLocal3 = false;
        integerLocal1 = this.getTargetAlpha(-10604);
        integerLocal2 = integerLocal1 - this.integerState0074;
        if (byteArgument1 <= 15) {
          this.drawWidget(-126, -71, 58, -27);
        }
        if (0 < integerLocal2) {
          this.integerState0074 = this.integerState0074 + (-1 + integerLocal2 + 8) / 8;
        }
        if (integerLocal2 < 0) {
          this.integerState0074 = this.integerState0074 + (1 + (-16 + integerLocal2)) / 16;
        }
        stackBooleanLocal3 = (this.integerState0074 == 0) && (integerLocal1 == 0) && (!this.booleanState0011);
        return stackBooleanLocal3;
    }

    abstract void drawDialogBackground(int integerArgument1, int integerArgument2, int integerArgument3);

    final static void initializeRootInterfaceAndLoginDialog(byte byteArgument1) {
        DelayedInboundPacket.networkSupport002State0001 = ClientThemeSetup.getSharedUiTheme(true);
        if (byteArgument1 > -12) {
          characterArrayState0003 = (char[]) null;
        }
        RootInterfaceState.uiComponentPart016State0001 = new ModalDialogHost();
        ArchiveNetworkClient.openLoginWithoutPrefill(true, true, (byte) 66);
    }

    public static void clearStaticReferences(int integerArgument1) {
        sceneWidgetState0008 = null;
        if (integerArgument1 != 2) {
          stringState0060 = (String) null;
        }
        platformServiceState0001 = null;
        stringState0059 = null;
        stringState0060 = null;
        characterArrayState0003 = null;
    }

    static {
        stringState0059 = "Chat view has been scrolled up. Scroll down to chat.";
        characterArrayState0003 = new char[128];
        stringState0060 = "Back";
    }
}
