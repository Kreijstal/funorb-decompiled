/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DropTargetWidgetContainer extends ComponentDecorator {
    static String stringState0252;
    static int[] integerArrayState0100;
    static int integerState0319;
    static LobbyListPane sceneWidgetPart010State0002;

    final void pointerReleased(int integerArgument1, int integerArgument2, int integerArgument3, UiComponent uiComponentArgument4, int integerArgument5, int integerArgument6) {
        DraggableWidgetContainer uiComponentPart029Local1 = null;
        try {
          super.pointerReleased(integerArgument1, integerArgument2, integerArgument3, uiComponentArgument4, integerArgument5, integerArgument6);
          uiComponentPart029Local1 = GuestPlayConfirmationForm.uiComponentPart029State0001;
          if (uiComponentPart029Local1 != null) {
            if (!this.containsPointer(integerArgument6, (byte) -58, integerArgument5, integerArgument1, integerArgument3)) {
              return;
            }
            if (this.callbackContract006State0001 instanceof WidgetDropListener) {
              ((WidgetDropListener) (this.callbackContract006State0001)).widgetDropped(uiComponentPart029Local1, this, (byte) -128);
              GuestPlayConfirmationForm.uiComponentPart029State0001 = null;
              return;
            }
            if (uiComponentPart029Local1.callbackContract006State0001 instanceof WidgetDropListener) {
              ((WidgetDropListener) (uiComponentPart029Local1.callbackContract006State0001)).widgetDropped(uiComponentPart029Local1, this, (byte) -128);
              GuestPlayConfirmationForm.uiComponentPart029State0001 = null;
              return;
            }
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "id.IB(" + integerArgument1 + ',' + integerArgument2 + ',' + integerArgument3 + ',' + (uiComponentArgument4 != null ? "{...}" : "null") + ',' + integerArgument5 + ',' + integerArgument6 + ')');
        }
    }

    private DropTargetWidgetContainer(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, WidgetRenderer callbackContract004Argument5, WidgetEventListener callbackContract006Argument6, UiComponent uiComponentArgument7) {
        super(integerArgument1, integerArgument2, integerArgument3, integerArgument4, callbackContract004Argument5, callbackContract006Argument6);
        try {
          this.uiComponentState0002 = uiComponentArgument7;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "id.<init>(" + integerArgument1 + ',' + integerArgument2 + ',' + integerArgument3 + ',' + integerArgument4 + ',' + (callbackContract004Argument5 != null ? "{...}" : "null") + ',' + (callbackContract006Argument6 != null ? "{...}" : "null") + ',' + (uiComponentArgument7 != null ? "{...}" : "null") + ')');
        }
    }

    final static RgbSprite loadNamedRgbSprite(ResourceArchive resourceArchiveArgument1, String stringArgument2, String stringArgument3, int integerArgument4) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        int integerLocal3 = 0;
        RgbSprite stackRgbSpriteLocal4 = null;
        RuntimeException stackRuntimeExceptionLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        StringBuilder stackStringBuilderLocal8 = null;
        String stackStringLocal9 = null;
        StringBuilder stackStringBuilderLocal10 = null;
        String stackStringLocal11 = null;
        RuntimeException caughtExceptionLocal12 = null;
        try {
          if (integerArgument4 != 8192) {
            sceneWidgetPart010State0002 = (LobbyListPane) null;
          }
          integerLocal1 = resourceArchiveArgument1.getGroupIdByName(-1, stringArgument3);
          integerLocal3 = resourceArchiveArgument1.getFileIdByName(integerLocal1, 13030, stringArgument2);
          stackRgbSpriteLocal4 = AccountFlowStage.loadFirstRgbSpriteById(integerLocal3, 50, resourceArchiveArgument1, integerLocal1);
          return stackRgbSpriteLocal4;
        } catch (java.lang.RuntimeException caughtParameterLocal13) {
          caughtExceptionLocal12 = caughtParameterLocal13;
          runtimeExceptionLocal2 = caughtExceptionLocal12;
          stackRuntimeExceptionLocal5 = runtimeExceptionLocal2;
          stackStringBuilderLocal6 = new StringBuilder().append("id.F(");
          if (resourceArchiveArgument1 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          stackStringBuilderLocal8 = ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(',');
          if (stringArgument2 == null) {
            stackStringLocal9 = "null";
          } else {
            stackStringLocal9 = "{...}";
          }
          stackStringBuilderLocal10 = ((StringBuilder) (Object) stackStringBuilderLocal8).append(stackStringLocal9).append(',');
          if (stringArgument3 == null) {
            stackStringLocal11 = "null";
          } else {
            stackStringLocal11 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal5), ((StringBuilder) (Object) stackStringBuilderLocal10).append(stackStringLocal11).append(',').append(integerArgument4).append(')').toString());
        }
    }

    public static void clearLobbyPaneSharedReferences(boolean booleanArgument1) {
        integerArrayState0100 = null;
        sceneWidgetPart010State0002 = null;
        if (booleanArgument1) {
          stringState0252 = null;
          return;
        }
        RgbSprite rgbSpriteLocal1 = (RgbSprite) null;
        DropTargetWidgetContainer.configureMembershipPriceBadge(99, 26, 67, 28, -65, -116, 74, (RgbSprite) null, 106);
        stringState0252 = null;
    }

    final static void configureMembershipPriceBadge(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6, int integerArgument7, RgbSprite rgbSpriteArgument8, int integerArgument9) {
        try {
          BufferedSocket.integerState0668 = integerArgument9;
          PointerAndDialogHitTestState.integerState0591 = integerArgument6;
          ValidationStatusIcon.integerState0240 = integerArgument3;
          ProxyAuthenticationRequiredException.integerState0125 = integerArgument4;
          CachedArchiveSource.integerState0429 = integerArgument5;
          UiComponent.integerState0106 = integerArgument2;
          MouseInput.rgbSpriteState0073 = rgbSpriteArgument8;
          if (integerArgument7 != 8192) {
            DropTargetWidgetContainer.clearLobbyPaneSharedReferences(false);
          }
          SecondaryNodeHashTable.integerState0543 = integerArgument1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "id.E(" + integerArgument1 + ',' + integerArgument2 + ',' + integerArgument3 + ',' + integerArgument4 + ',' + integerArgument5 + ',' + integerArgument6 + ',' + integerArgument7 + ',' + (rgbSpriteArgument8 != null ? "{...}" : "null") + ',' + integerArgument9 + ')');
        }
    }

    final static SceneWidget getLobbyBrowsePlayerRows(int integerArgument1) {
        if (integerArgument1 != 8192) {
          DropTargetWidgetContainer.clearLobbyPaneSharedReferences(false);
          return LoginCredentials.getLobbyBrowsePlayerListContent(false);
        }
        return LoginCredentials.getLobbyBrowsePlayerListContent(false);
    }

    static {
        stringState0252 = "<%0>: <%1>";
        integerArrayState0100 = new int[8192];
    }
}
