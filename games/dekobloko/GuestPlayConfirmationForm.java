/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends ComponentContainer implements WidgetActivationListener {
    static DraggableWidgetContainer uiComponentPart029State0001;
    private InteractiveComponent interactiveComponentState0007;
    private InteractiveComponent interactiveComponentState0008;
    private InteractiveComponent interactiveComponentState0009;
    static int integerState0437;
    static String stringState0329;
    static int integerState0438;

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (WidgetRenderer) null);
        this.interactiveComponentState0009 = new InteractiveComponent(ArchiveContainerDecoder.stringState0246, (WidgetEventListener) null);
        this.interactiveComponentState0008 = new InteractiveComponent(GameMenuOption.stringState0146, (WidgetEventListener) null);
        this.interactiveComponentState0007 = new InteractiveComponent(ChatHistoryState.stringState0250, (WidgetEventListener) null);
        FramedButtonPainter mixedSupport041Local1 = new FramedButtonPainter();
        this.interactiveComponentState0009.callbackContract004State0006 = (WidgetRenderer) ((Object) mixedSupport041Local1);
        this.interactiveComponentState0008.callbackContract004State0006 = (WidgetRenderer) ((Object) mixedSupport041Local1);
        this.interactiveComponentState0007.callbackContract004State0006 = (WidgetRenderer) ((Object) mixedSupport041Local1);
        int integerLocal2 = 4;
        int integerLocal3 = 326;
        int integerLocal4 = integerLocal3 - integerLocal2 >> 1;
        this.interactiveComponentState0008.setBounds(30, integerLocal4, -integerLocal3 + this.integerState0107 >> 1, -integerLocal2 + (this.integerState0108 - 48), -16555);
        this.interactiveComponentState0007.setBounds(30, integerLocal4, integerLocal4 + ((-integerLocal3 + this.integerState0107 >> 1) + integerLocal2), -48 + (this.integerState0108 - integerLocal2), -16555);
        this.interactiveComponentState0009.setBounds(30, integerLocal3, this.integerState0107 - integerLocal3 >> 1, -(2 * integerLocal2) - 78 + this.integerState0108, -16555);
        this.interactiveComponentState0008.callbackContract006State0001 = (WidgetEventListener) (this);
        this.interactiveComponentState0009.callbackContract006State0001 = (WidgetEventListener) (this);
        this.interactiveComponentState0009.stringState0080 = ClientNoticeAndTextTables.stringState0541;
        this.interactiveComponentState0007.callbackContract006State0001 = (WidgetEventListener) (this);
        this.interactiveComponentState0007.stringState0080 = SectorCacheStore.stringState0312;
        this.addChild(this.interactiveComponentState0008, (byte) -55);
        this.addChild(this.interactiveComponentState0009, (byte) -55);
        this.addChild(this.interactiveComponentState0007, (byte) -55);
    }

    public static void clearStaticReferences(byte byteArgument1) {
        if (byteArgument1 != 1) {
          stringState0329 = (String) null;
          stringState0329 = null;
          uiComponentPart029State0001 = null;
          return;
        }
        stringState0329 = null;
        uiComponentPart029State0001 = null;
    }

    final static int updateMembershipSlides(int integerArgument1, boolean booleanArgument2) {
        int stackIntegerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        int stackIntegerLocal6 = 0;
        int stackIntegerLocal7 = 0;
        int stackIntegerLocal8 = 0;
        RuntimeException caughtExceptionLocal9 = null;
        int integerLocal10 = 0;
        RuntimeException runtimeExceptionLocal11 = null;
        int integerLocal12 = 0;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        integerLocal14 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          ProxySocketFactory.integerState0732 = ProxySocketFactory.integerState0732 + 65536;
          while (GameConnectionStage.multiplyFixedPoint16(DelegatingCanvas.integerState0148, ProxySocketFactory.integerState0732, integerArgument1 + 11469) >= 65536) {
            ProxySocketFactory.integerState0732 = ProxySocketFactory.integerState0732 - DelegatingCanvas.integerState0148;
            AccountDialogAndChatSupport.integerState0682 = AccountDialogAndChatSupport.integerState0682 + 1;
          }
          integerLocal10 = -1;
          if (null != ContactListState.rgbSpriteArrayState0008) {
            integerLocal10 = ContactListState.rgbSpriteArrayState0008.length;
          } else {
            if (ObjectCacheEntry.rgbSpriteArrayState0031 != null) {
              integerLocal10 = ObjectCacheEntry.rgbSpriteArrayState0031.length;
            }
          }
          if (-1 != integerLocal10) {
            boolean frameRemainderLocal15 = true;
            if (QuickChatCategory.integerState0019 < DelegatingCanvas.integerState0146) {
              QuickChatCategory.integerState0019 = QuickChatCategory.integerState0019 + 1;
              if (DelegatingCanvas.integerState0147 < QuickChatCategory.integerState0019 && (null == ContactListState.rgbSpriteArrayState0008 ||
                ContactListState.rgbSpriteArrayState0008[KeyboardEventState.integerState0930] == null)) {
                QuickChatCategory.integerState0019 = QuickChatCategory.integerState0019 - 1;
                frameRemainderLocal15 = false;
              }
              else {
                if (QuickChatCategory.integerState0019 >= DelegatingCanvas.integerState0146 &&
                  ContactListState.rgbSpriteArrayState0008[(1 + KeyboardEventState.integerState0930) % integerLocal10] == null) {
                  QuickChatCategory.integerState0019 = QuickChatCategory.integerState0019 - 1;
                }
              }
            }
            if (DelegatingCanvas.integerState0146 <= QuickChatCategory.integerState0019) {
              HashNode.integerState0068 = KeyboardEventState.integerState0930;
              if (PlayerBoardUpdateQueue.booleanState0098) {
                KeyboardEventState.integerState0930 = KeyboardEventState.integerState0930 + 1;
                if (KeyboardEventState.integerState0930 >= integerLocal10) {
                  KeyboardEventState.integerState0930 = KeyboardEventState.integerState0930 - integerLocal10;
                }
              } else {
                KeyboardEventState.integerState0930 = KeyboardEventState.integerState0930 - 1;
                if (KeyboardEventState.integerState0930 < 0) {
                  KeyboardEventState.integerState0930 = KeyboardEventState.integerState0930 + integerLocal10;
                }
              }
              QuickChatCategory.integerState0019 = QuickChatCategory.integerState0019 - DelegatingCanvas.integerState0146;
            }
            if (DelegatingCanvas.integerState0147 < QuickChatCategory.integerState0019) {
              PlayerBoardUpdateQueue.booleanState0098 = true;
            }
          }
          if (SoundAndChatReportSupport.rgbSpriteState0017 != null) {
            integerLocal12 = -(SoundAndChatReportSupport.rgbSpriteState0017.integerState0260 / 2) + 357;
            integerLocal13 = 0;
            if (QuickChatMenu.integerState0328 != 0 &&
              TextLineMetrics.integerState0535 > integerLocal12 &&
              TextLineMetrics.integerState0535 < SoundAndChatReportSupport.rgbSpriteState0017.integerState0255 + integerLocal12) {
              if (LoginPanel.integerState0276 > 269 - SoundAndChatReportSupport.rgbSpriteState0017.integerState0258 &&
                LoginPanel.integerState0276 < 269) {
                PlayerBoardUpdateQueue.booleanState0098 = false;
                integerLocal13 = 1;
                QuickChatCategory.integerState0019 = DelegatingCanvas.integerState0146;
              }
              if (LoginPanel.integerState0276 > 586 &&
                LoginPanel.integerState0276 < SoundAndChatReportSupport.rgbSpriteState0017.integerState0258 + 586) {
                PlayerBoardUpdateQueue.booleanState0098 = true;
                integerLocal13 = 1;
                QuickChatCategory.integerState0019 = DelegatingCanvas.integerState0146;
              }
            }
            if (integerLocal13 == 0 &&
              QuickChatCategory.integerState0019 > DelegatingCanvas.integerState0147 &&
              integerLocal12 < PointerAndDialogHitTestState.integerState0590 &&
              PointerAndDialogHitTestState.integerState0590 < SoundAndChatReportSupport.rgbSpriteState0017.integerState0255 + integerLocal12) {
              if (269 - SoundAndChatReportSupport.rgbSpriteState0017.integerState0258 < HashNode.integerState0069 &&
                HashNode.integerState0069 < 269) {
                QuickChatCategory.integerState0019 = DelegatingCanvas.integerState0147;
              }
              if (HashNode.integerState0069 > 586 &&
                HashNode.integerState0069 < 586 + SoundAndChatReportSupport.rgbSpriteState0017.integerState0258) {
                QuickChatCategory.integerState0019 = DelegatingCanvas.integerState0147;
              }
            }
          }
          if (integerArgument1 != 0) {
            stackIntegerLocal1 = 81;
            return stackIntegerLocal1;
          }
          if (booleanArgument2) {
            ChatFilterAndMembershipState.mixedSupport116State0003.updatePointerSelection(LobbySocialTabs.hitTestMembershipBenefitsButton(HashNode.integerState0069, PointerAndDialogHitTestState.integerState0590, (byte) 7), -20563, LobbySocialTabs.hitTestMembershipBenefitsButton(LoginPanel.integerState0276, TextLineMetrics.integerState0535, (byte) 7));
            if (ChatFilterAndMembershipState.mixedSupport116State0003.isActivationRequested((byte) 114)) {
              if (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 0) {
                stackIntegerLocal2 = 3;
                return stackIntegerLocal2;
              }
              if (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 1) {
                stackIntegerLocal3 = 2;
                return stackIntegerLocal3;
              }
            }
            stackIntegerLocal4 = -125;
            while (DualNodeDeque.pollKeyboardEventWithIntegerArgument(stackIntegerLocal4)) {
              ChatFilterAndMembershipState.mixedSupport116State0003.handleArrowNavigation((byte) 58, 0);
              if (ChatFilterAndMembershipState.mixedSupport116State0003.isActivationRequested((byte) 114)) {
                if (ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754 == 0) {
                  stackIntegerLocal5 = 3;
                  return stackIntegerLocal5;
                }
                if (1 == ChatFilterAndMembershipState.mixedSupport116State0003.integerState0754) {
                  stackIntegerLocal6 = 1;
                  return stackIntegerLocal6;
                }
              }
              if (KeyboardEventState.integerState0931 != 13) {
                stackIntegerLocal4 = -125;
                continue;
              }
              stackIntegerLocal7 = 1;
              return stackIntegerLocal7;
            }
          }
          stackIntegerLocal8 = 0;
          return stackIntegerLocal8;
        } catch (java.lang.RuntimeException caughtParameterLocal16) {
          caughtExceptionLocal9 = caughtParameterLocal16;
          runtimeExceptionLocal11 = caughtExceptionLocal9;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal11), "lg.F(" + integerArgument1 + ',' + booleanArgument2 + ')');
        }
    }

    final static void queueGuestPlayAction(int integerArgument1) {
        if (integerArgument1 != 8927) {
          uiComponentPart029State0001 = (DraggableWidgetContainer) null;
          MouseWheelInput.setPendingAccountDialogAction(4, (byte) -111);
          return;
        }
        MouseWheelInput.setPendingAccountDialogAction(4, (byte) -111);
    }

    final static void drawQuickChatHelpOverlay(boolean booleanArgument1, int integerArgument2) {
        if (integerArgument2 > -101) {
          return;
        }
        if (null != GameTextResources.sceneWidgetPart001State0001) {
          SoftwareRaster.darkenRectangleHalf(SoftwareRaster.integerState0282, SoftwareRaster.integerState0280, SoftwareRaster.integerState0281 - SoftwareRaster.integerState0282, SoftwareRaster.integerState0283 - SoftwareRaster.integerState0280);
          GameTextResources.sceneWidgetPart001State0001.drawWidgetInFullRaster(1141039778, booleanArgument1);
          return;
        }
    }

    final void drawWidget(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3;
        int integerLocal4;
        if (integerArgument2 < -103) {
          integerLocal1 = integerArgument1 + this.integerState0110;
          integerLocal2 = this.integerState0104 + integerArgument4;
          MenuBackgroundState.bitmapFontState0015.drawParagraph(MenuBackgroundState.stringState0234, integerLocal1 + 20, integerLocal2 + 20, this.integerState0107 - 40, this.integerState0108 - 50, 16777215, -1, 1, 0, MenuBackgroundState.bitmapFontState0015.integerState0518);
          super.drawWidget(integerArgument1, -109, integerArgument3, integerArgument4);
          return;
        }
        integerState0437 = 48;
        integerLocal3 = integerArgument1 + this.integerState0110;
        integerLocal4 = this.integerState0104 + integerArgument4;
        MenuBackgroundState.bitmapFontState0015.drawParagraph(MenuBackgroundState.stringState0234, integerLocal3 + 20, integerLocal4 + 20, this.integerState0107 - 40, this.integerState0108 - 50, 16777215, -1, 1, 0, MenuBackgroundState.bitmapFontState0015.integerState0518);
        super.drawWidget(integerArgument1, -109, integerArgument3, integerArgument4);
    }

    public final void onWidgetActivated(byte byteArgument1, int integerArgument2, InteractiveComponent interactiveComponentArgument3, int integerArgument4, int integerArgument5) {
        int integerLocal1 = 0;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException caughtExceptionLocal5 = null;
        RuntimeException runtimeExceptionLocal6 = null;
        integerLocal1 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (this.interactiveComponentState0008 == interactiveComponentArgument3) {
            BirthDateInput.resetLoginPanel((byte) 105);
          } else {
            if (interactiveComponentArgument3 != this.interactiveComponentState0009) {
              if (this.interactiveComponentState0007 == interactiveComponentArgument3) {
                EditableTextField.showProgressAndQueueOptionalGuestAction(false);
              }
            } else {
              LabeledCheckboxWidget.openRegistrationPanel(0);
            }
          }
          if (byteArgument1 == 67) {
            return;
          }
          stringState0329 = (String) null;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal5 = caughtParameterLocal7;
          runtimeExceptionLocal6 = caughtExceptionLocal5;
          stackRuntimeExceptionLocal2 = runtimeExceptionLocal6;
          stackStringBuilderLocal3 = new StringBuilder().append("lg.H(").append(byteArgument1).append(',').append(integerArgument2).append(',');
          if (interactiveComponentArgument3 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(',').append(integerArgument4).append(',').append(integerArgument5).append(')').toString());
        }
    }

    final boolean handleKey(int integerArgument1, int integerArgument2, UiComponent uiComponentArgument3, char characterArgument4) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        boolean stackBooleanLocal3 = false;
        boolean stackBooleanLocal4 = false;
        RuntimeException stackRuntimeExceptionLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        RuntimeException caughtExceptionLocal8 = null;
        try {
          if (super.handleKey(95, integerArgument2, uiComponentArgument3, characterArgument4)) {
            return true;
          }
          if (integerArgument2 == 98) {
            stackBooleanLocal3 = this.focusPreviousChild(uiComponentArgument3, (byte) -74);
            return stackBooleanLocal3;
          }
          if (integerArgument2 == 99) {
            stackBooleanLocal4 = this.focusNextChild(32, uiComponentArgument3);
            return stackBooleanLocal4;
          }
          integerLocal1 = 86 / ((integerArgument1 + 22) / 49);
          return false;
        } catch (java.lang.RuntimeException caughtParameterLocal9) {
          caughtExceptionLocal8 = caughtParameterLocal9;
          runtimeExceptionLocal2 = caughtExceptionLocal8;
          stackRuntimeExceptionLocal5 = runtimeExceptionLocal2;
          stackStringBuilderLocal6 = new StringBuilder().append("lg.QA(").append(integerArgument1).append(',').append(integerArgument2).append(',');
          if (uiComponentArgument3 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal5), ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(',').append(characterArgument4).append(')').toString());
        }
    }

    static {
        stringState0329 = "Discard";
        integerState0438 = -1;
    }
}
