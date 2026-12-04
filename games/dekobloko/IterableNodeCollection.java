/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableNodeCollection implements Iterable {
    static SceneWidget sceneWidgetState0126;
    DualNode dualNodeState0009;
    static boolean booleanState0193;
    static int integerState0802;

    final static GameMenuPanel createAchievementsMenu(int[] integerArrayArgument1, boolean booleanArgument2, int integerArgument3, int integerArgument4) {
        GameMenuPanel stackRenderingSupport007Local1 = null;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException caughtExceptionLocal5 = null;
        RuntimeException runtimeExceptionLocal6 = null;
        GameMenuOption gameDomainSupport002Local7 = null;
        GameMenuPanel renderingSupport007Local8 = null;
        GameMenuOption gameDomainSupport002Local9 = null;
        GameMenuOption gameDomainSupport002Local10 = null;
        GameMenuOption gameDomainSupport002Local11 = null;
        GameMenuOption gameDomainSupport002Local12 = null;
        try {
          renderingSupport007Local8 = new GameMenuPanel(3);
          renderingSupport007Local8.integerArrayState0121 = integerArrayArgument1;
          renderingSupport007Local8.integerState0366 = integerArgument3;
          if (StandardContentDialog.isOfflineMode(-30146)) {
            gameDomainSupport002Local7 = new GameMenuOption(20, ProgressDialog.stringState0461, DefaultTextWidgetRenderer.renderingSupport009State0001);
            gameDomainSupport002Local7.integerState0178 = 387;
            gameDomainSupport002Local7.integerState0174 = 320 - gameDomainSupport002Local7.integerState0176 / 2;
            renderingSupport007Local8.addMenuOption(gameDomainSupport002Local7, 100);
          }
          if (AbuseReportPanel.booleanState0114) {
            gameDomainSupport002Local9 = new GameMenuOption(10, VerticalScrollbar.stringState0276, DefaultTextWidgetRenderer.renderingSupport009State0001);
            gameDomainSupport002Local9.integerState0174 = -(gameDomainSupport002Local9.integerState0176 / 2) + 320;
            gameDomainSupport002Local9.integerState0178 = 387;
            renderingSupport007Local8.addMenuOption(gameDomainSupport002Local9, 101);
          }
          if (LoginCredentialPayload.booleanState0048) {
            gameDomainSupport002Local10 = new GameMenuOption(19, VerticalScrollbar.stringState0276, DefaultTextWidgetRenderer.renderingSupport009State0001);
            gameDomainSupport002Local10.integerState0178 = 387;
            gameDomainSupport002Local10.integerState0174 = -(gameDomainSupport002Local10.integerState0176 / 2) + 320;
            renderingSupport007Local8.addMenuOption(gameDomainSupport002Local10, 100);
          }
          if (LoginPanel.booleanState0066) {
            gameDomainSupport002Local11 = new GameMenuOption(3, AppletSessionCookie.stringState0373, DefaultTextWidgetRenderer.renderingSupport009State0001);
            gameDomainSupport002Local11.integerState0174 = -(gameDomainSupport002Local11.integerState0176 / 2) + 320;
            gameDomainSupport002Local11.integerState0178 = 387;
            renderingSupport007Local8.addMenuOption(gameDomainSupport002Local11, 123);
          }
          gameDomainSupport002Local12 = new GameMenuOption(13, AccountRequestAndQuickChatSupport.stringState0411, DefaultTextWidgetRenderer.renderingSupport009State0001);
          if (integerArgument4 > -103) {
            IterableNodeCollection.pushRasterState(-120);
          }
          gameDomainSupport002Local12.integerState0174 = 320 - gameDomainSupport002Local12.integerState0176 / 2;
          gameDomainSupport002Local12.integerState0178 = 415;
          renderingSupport007Local8.addMenuOption(gameDomainSupport002Local12, 106);
          if (renderingSupport007Local8.mixedSupport116State0002.integerState0756 >= 3) {
            renderingSupport007Local8.layoutCenteredMenuRows(387, 320, true, -118, 24);
          }
          renderingSupport007Local8.integerState0368 = 520;
          renderingSupport007Local8.integerState0372 = 215;
          renderingSupport007Local8.integerState0375 = 166;
          renderingSupport007Local8.integerState0374 = 62;
          renderingSupport007Local8.initializeMenuSelection(0, booleanArgument2, -129);
          stackRenderingSupport007Local1 = renderingSupport007Local8;
          return stackRenderingSupport007Local1;
        } catch (java.lang.RuntimeException caughtParameterLocal13) {
          caughtExceptionLocal5 = caughtParameterLocal13;
          runtimeExceptionLocal6 = caughtExceptionLocal5;
          stackRuntimeExceptionLocal2 = runtimeExceptionLocal6;
          stackStringBuilderLocal3 = new StringBuilder().append("uh.E(");
          if (integerArrayArgument1 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(',').append(booleanArgument2).append(',').append(integerArgument3).append(',').append(integerArgument4).append(')').toString());
        }
    }

    final DualNode removeFirst(byte byteArgument1) {
        DualNode dualNodeLocal1 = this.dualNodeState0009.dualNodeState0003;
        if (dualNodeLocal1 == this.dualNodeState0009) {
          return null;
        }
        dualNodeLocal1.unlinkSecondary((byte) 97);
        if (byteArgument1 < 51) {
          int[] integerArrayLocal2 = (int[]) null;
          IterableNodeCollection.createAchievementsMenu((int[]) null, true, 58, 67);
        }
        return dualNodeLocal1;
    }

    final static void pushRasterState(int integerArgument1) {
        RasterStateSnapshot cachedMixedSupport144Local1 = (RasterStateSnapshot) (WidgetStateStyle.nodeDequeState0032.removeFirst(-89));
        RasterStateSnapshot mixedSupport144Local2 = cachedMixedSupport144Local1;
        RasterStateSnapshot mixedSupport144Local3 = cachedMixedSupport144Local1;
        if (integerArgument1 != -9074) {
          return;
        }
        if (mixedSupport144Local2 == null) {
          mixedSupport144Local3 = new RasterStateSnapshot();
        }
        mixedSupport144Local3.captureRasterState((byte) 37, SoftwareRaster.integerState0284, SoftwareRaster.integerArrayState0063, SoftwareRaster.integerState0285, SoftwareRaster.integerState0281, SoftwareRaster.integerState0282, SoftwareRaster.integerState0280, SoftwareRaster.integerState0283);
        ChatAndSpriteSupport.nodeDequeState0005.addFirst(mixedSupport144Local3, 2777);
    }

    final static void normalizeIndexedSpriteCanvases(IndexedSprite[] indexedSpriteArrayArgument1, byte byteArgument2) {
        int integerLocal1 = 0;
        int integerLocal2 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        int integerLocal3;
        try {
          if (indexedSpriteArrayArgument1 != null) {
            for (integerLocal1 = 0; indexedSpriteArrayArgument1.length > integerLocal1; integerLocal1++) {
              indexedSpriteArrayArgument1[integerLocal1].normalizeCanvas();
            }
          }
          integerLocal3 = -73 / ((byteArgument2 - 53) / 55);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "uh.D(" + (indexedSpriteArrayArgument1 != null ? "{...}" : "null") + ',' + byteArgument2 + ')');
        }
    }

    final static void drawClientMessageDialogChoices(int integerArgument1) {
        int integerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        String stackStringLocal3 = null;
        boolean stackBooleanLocal4 = false;
        NineSliceSprite stackMixedSupport015Local5 = null;
        RuntimeException caughtExceptionLocal6 = null;
        int integerLocal7 = 0;
        RuntimeException runtimeExceptionLocal8 = null;
        int integerLocal9 = 0;
        int integerLocal10 = 0;
        int integerLocal11 = 0;
        String stringLocal12 = null;
        int integerLocal13 = 0;
        int integerLocal14 = 0;
        NineSliceSprite mixedSupport015Local15 = null;
        int integerLocal16 = 0;
        IndexedSprite[] indexedSpriteArrayLocal17 = null;
        integerLocal16 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          integerLocal7 = -ArchiveIndex.integerState0021 + TileSpriteAssets.integerState0219;
          ArchiveIndex.integerState0021 = -(integerLocal7 >> 1) + AccountFlowStage.integerState0029;
          if (integerArgument1 != 32659) {
            indexedSpriteArrayLocal17 = (IndexedSprite[]) null;
            IterableNodeCollection.normalizeIndexedSpriteCanvases((IndexedSprite[]) null, (byte) 12);
          }
          TileSpriteAssets.integerState0219 = ArchiveIndex.integerState0021 + integerLocal7;
          LobbyOptionsArtwork.integerState0721 = -(QuickChatCategory.integerState0018 >> 1) + DiscardPromptAndLobbyOptions.integerState0402;
          integerLocal9 = LobbyOptionsArtwork.integerState0721;
          for (integerLocal1 = 0; integerLocal1 < AlphaWidgetContainer.stringArrayState0012.length; integerLocal1++) {
            integerLocal10 = DisplayNameAndMeshSupport.integerArrayState0211[integerLocal1];
            if (integerLocal10 >= 0) {
              if (AccountCreationResultPanel.mixedSupport116State0004.integerState0754 == integerLocal10) {
                integerLocal11 = LobbyGameContextSupport.integerState0271;
              } else {
                integerLocal11 = ArchiveContainerDecoder.integerState0296;
              }
            } else {
              integerLocal11 = FrameTimer.integerState0320;
            }
            stringLocal12 = AlphaWidgetContainer.stringArrayState0012[integerLocal1];
            stackIntegerLocal2 = 0;
            stackStringLocal3 = stringLocal12;
            stackBooleanLocal4 = !(integerLocal10 < 0);
            integerLocal13 = NetworkArchiveRequestManager.measureDialogTextWidth(stackIntegerLocal2, stackStringLocal3, stackBooleanLocal4);
            integerLocal14 = -(integerLocal13 >> 1) + AccountFlowStage.integerState0029;
            if (integerLocal10 >= 0) {
              integerLocal9 = integerLocal9 + PcmResampler.integerState0344;
              if (integerLocal10 != AccountCreationResultPanel.mixedSupport116State0004.integerState0754) {
                stackMixedSupport015Local5 = FullscreenCanvas.mixedSupport015State0004;
              } else {
                stackMixedSupport015Local5 = AccountFormSupport.mixedSupport015State0002;
              }
              mixedSupport015Local15 = stackMixedSupport015Local5;
              if (mixedSupport015Local15 != null) {
                mixedSupport015Local15.drawNineSlice(integerLocal13 + (DebouncedFieldValidator.integerState0050 << 1), 97, -DebouncedFieldValidator.integerState0050 + integerLocal14, integerLocal9, (CachedArchiveSource.integerState0433 << 1) + BirthDateInput.integerState0835);
              }
              integerLocal9 = integerLocal9 + CachedArchiveSource.integerState0433;
            }
            if (integerLocal10 >= 0) {
              AppletPageNavigation.bitmapFontState0003.drawString(stringLocal12, integerLocal14, AccountFieldStatusIndicator.integerState0576 + integerLocal9, integerLocal11, -1);
              integerLocal9 = integerLocal9 + (CachedArchiveSource.integerState0433 + PcmResampler.integerState0344 + BirthDateInput.integerState0835);
            } else {
              SoftwareFramebuffer.bitmapFontState0021.drawString(stringLocal12, integerLocal14, PlayerNamePrompt.integerState0267 + integerLocal9, integerLocal11, -1);
              integerLocal9 = integerLocal9 + ComponentDecorator.integerState0497;
            }
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal18) {
          caughtExceptionLocal6 = caughtParameterLocal18;
          runtimeExceptionLocal8 = caughtExceptionLocal6;
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal8), "uh.A(" + integerArgument1 + ')');
        }
    }

    public static void clearSharedLobbyActionWidget(byte byteArgument1) {
        sceneWidgetState0126 = null;
        if (byteArgument1 <= 44) {
          IterableNodeCollection.drawClientMessageDialogChoices(-20);
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    final void addLast(byte byteArgument1, DualNode dualNodeArgument2) {
        RuntimeException stackRuntimeExceptionLocal1 = null;
        StringBuilder stackStringBuilderLocal2 = null;
        String stackStringLocal3 = null;
        RuntimeException caughtExceptionLocal4 = null;
        RuntimeException runtimeExceptionLocal5 = null;
        try {
          if (dualNodeArgument2.dualNodeState0004 != null) {
            dualNodeArgument2.unlinkSecondary((byte) 85);
          }
          dualNodeArgument2.dualNodeState0004 = this.dualNodeState0009.dualNodeState0004;
          dualNodeArgument2.dualNodeState0003 = this.dualNodeState0009;
          dualNodeArgument2.dualNodeState0004.dualNodeState0003 = dualNodeArgument2;
          dualNodeArgument2.dualNodeState0003.dualNodeState0004 = dualNodeArgument2;
          if (byteArgument1 != 4) {
            sceneWidgetState0126 = (SceneWidget) null;
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal6) {
          caughtExceptionLocal4 = caughtParameterLocal6;
          runtimeExceptionLocal5 = caughtExceptionLocal4;
          stackRuntimeExceptionLocal1 = runtimeExceptionLocal5;
          stackStringBuilderLocal2 = new StringBuilder().append("uh.B(").append(byteArgument1).append(',');
          if (dualNodeArgument2 == null) {
            stackStringLocal3 = "null";
          } else {
            stackStringLocal3 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal1), ((StringBuilder) (Object) stackStringBuilderLocal2).append(stackStringLocal3).append(')').toString());
        }
    }

    IterableNodeCollection() {
        this.dualNodeState0009 = new DualNode();
        this.dualNodeState0009.dualNodeState0003 = this.dualNodeState0009;
        this.dualNodeState0009.dualNodeState0004 = this.dualNodeState0009;
    }

    static {
    }
}
