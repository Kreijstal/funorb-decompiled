/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OverlayMenuInput {
    static String field_a;
    static String field_b;

    final static int pollOverlayMenuSelection(int param0) {
        int stackIn_31_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = Lexicominos.field_L ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (IterableNodeHashTable.pollKeyboardEvent((byte) -72)) {
            RichTextWidget.field_H.handleVerticalNavigation((byte) -43);
            if (RichTextWidget.field_H.isClickOrConfirmRequested(true)) {
              var1_int = 1;
            }
            if (13 != MouseInputHandler.field_b) {
              continue;
            }
            var2 = 1;
          }
          RichTextWidget.field_H.updatePointerSelection(MusicPatchEnvelope.findOverlayOptionAt(LoginCredentialsFactory.field_a, param0 + 59719, ProxyAuthenticationRequiredException.field_a), MusicPatchEnvelope.findOverlayOptionAt(AccountCreationState.field_b, 29532, ResourceArchive.field_e), param0 ^ -30202);
          if (RichTextWidget.field_H.isClickOrConfirmRequested(true)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            RichTextWidget.field_H.field_d >= 0) {
            var3 = DefaultTextWidgetRenderer.field_g[RichTextWidget.field_H.field_d];
            if (2 == var3) {
              QuickChatParameterType.resetMenuAndDialogState((byte) 9);
            } else if (var3 == 5) {
              QuickChatParameterType.resetMenuAndDialogState((byte) 9);
            }
          } else {
            if (var2 != 0 &&
              2 != ResourceArchive.field_a) {
              QuickChatParameterType.resetMenuAndDialogState((byte) 9);
            }
          }
          if (param0 != -30187) {
            field_b = (String) null;
          }
          if (var3 == 0 &&
            ResourceArchive.field_a == 2) {
            var4 = -CachedArchiveSource.field_x + ClientTimingSupport.correctedCurrentTimeMillis(0);
            var6 = (int)((10999L - var4) / 1000L);
            if (var6 <= 0) {
              GradientPanelPainter.showGameOverlay(5, true, (byte) 115);
              var3 = 2;
            }
          }
          stackIn_31_0 = var3;
          return stackIn_31_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) var1), "lb.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -11) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_b = "To Customer Support";
        field_a = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
    }
}
