/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardListenerRemoval {
    static IndexedSprite field_d;
    static int field_c;
    static IndexedSprite[] field_b;
    static int field_a;

    final static void detachKeyboardListeners(int param0, java.awt.Component param1) {
        try {
          param1.removeKeyListener(KeyboardAndHudState.field_c);
          param1.removeFocusListener(KeyboardAndHudState.field_c);
          ValidationStatusIcon.field_O = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "tb.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static String getStartupLoadingMessage(byte param0) {
        if (SocketConnector.field_f < 2) {
          return AccountCredentialValue.field_c;
        }
        if (DiskArchiveRequest.field_I != null) {
          if (!DiskArchiveRequest.field_I.ensureIndexLoaded(0)) {
            return TextLineMetrics.field_d;
          }
          return LabeledWidgetContainer.field_J;
        }
        if (!AccountCreationResultPanel.field_Jb.ensureIndexLoaded(0)) {
          return LevelImpactEffect.field_o;
        }
        if (!AccountCreationResultPanel.field_Jb.tryLoadGroupByName(255, "commonui")) {
          return QuickChatParameterType.field_b + " - " + AccountCreationResultPanel.field_Jb.getGroupLoadPercentByName(10461, "commonui") + "%";
        }
        if (!ResourceLoadingProgress.field_i.ensureIndexLoaded(0)) {
          return ByteStorage.field_d;
        }
        if (param0 != -81) {
          return (String) null;
        }
        if (!ResourceLoadingProgress.field_i.tryLoadGroupByName(255, "commonui")) {
          return IndexedSpriteFrameLoader.field_a + " - " + ResourceLoadingProgress.field_i.getGroupLoadPercentByName(param0 + 10542, "commonui") + "%";
        }
        if (!MusicPatch.field_t.ensureIndexLoaded(0)) {
          return FullscreenNoticeType.field_b;
        }
        if (!MusicPatch.field_t.tryLoadAllGroups((byte) 68)) {
          return PcmOutputWorker.field_a + " - " + MusicPatch.field_t.getArchiveLoadPercent((byte) 95) + "%";
        }
        return MarkerSliderWidget.field_J;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_d = null;
        int var1 = 78 / ((param0 + 6) / 36);
    }

    static {
    }
}
