/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveProvider {
    static int field_a;
    static int field_b;

    abstract byte[] takeGroupData(int param0, boolean param1);

    final static void initializeLoginMenu(int param0, ResourceArchive param1, ResourceArchive param2, ResourceArchive param3, boolean param4) {
        try {
          if (param0 != 1) {
            field_b = 63;
          }
          ViewportSizingController.field_k = LayeredWidgetStyle.createNameCheckRequest(2, "");
          ViewportSizingController.field_k.complete(false, (byte) -48);
          DialogMessagePane.loadCommonInterfaceAssets(param2, 118, param3, param1);
          ProxyAuthenticationRequiredException.prepareAndOpenLoginDialog(param0 ^ 127);
          RichTextWidget.field_F = PanelSpriteFactory.field_a;
          DialWidget.field_B = PanelSpriteFactory.field_a;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "td.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final static boolean isReconnectFlowActive(int param0) {
        if (param0 != 1) {
          return true;
        }
        return WidgetTheme.field_g;
    }

    abstract int getGroupRequestProgressPercent(int param0, int param1);

    final static void closeClientConnectionsAndInput(byte param0) {
        QuickChatCommandType.exitFullscreenAndRestoreFocus(true);
        if (MusicPatchEnvelope.field_h != null) {
          ContentTransitionDialog.detachCanvasInputListeners(MusicPatchEnvelope.field_h, (byte) 86);
        }
        DisplayNameSelectionPanel.releaseKeyboardInput(8927);
        LoginScreenData.releaseMouseInput(-660);
        ReflectionCheck.closeClientCacheResources((byte) 48);
        if (!PasswordFieldStyle.hasActiveGameConnection(true)) {
          ClientConnectionSupport.closeGameConnection(param0);
          return;
        }
        ReflectionCheck.field_p.writeCipheredByte(true, 1);
        ByteArrayPoolSupport.flushGamePackets(0, true);
        ClientConnectionSupport.closeGameConnection(param0);
    }

    abstract ArchiveIndex loadIndex(int param0);

    static {
    }
}
