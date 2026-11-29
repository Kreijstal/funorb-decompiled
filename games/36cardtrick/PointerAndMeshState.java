/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PointerAndMeshState {
    static int[] field_c;
    static int field_b;
    static String field_a;
    static volatile int field_d;
    static boolean[] field_e;

    final static void drawLoadingProgressToCanvas(java.awt.Canvas param0, int param1) {
        try {
          if (SecondaryLinkDeque.field_e == 11) {
            SpriteGeometry.checkLoginRequirementIfRequested(-11);
          }
          int var2_int = -107 % ((param1 + 26) / 62);
          ScoreAndDisplayNameResources.updateLoadingProgressDialog(DualLinkNode.field_g, (byte) 54, LabeledWidgetContainer.field_G, ValidationResultCode.field_b);
          FullscreenAndAccountMessages.drawRasterToCanvas(0, (byte) 115, param0, 0);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "nl.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_e = null;
        field_c = null;
        field_a = null;
        if (param0 != 10000) {
          PointerAndMeshState.pollPopupMenuAction(false);
        }
    }

    final static int pollPopupMenuAction(boolean param0) {
        int stackIn_28_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = Main.field_T;
        try {
          var1_int = 0;
          var2 = 0;
          while (GzipInflater.pollKeyboardEvent((byte) -114)) {
            TextFieldValidator.field_e.applyHorizontalKeyboardNavigation((byte) 76);
            if (TextFieldValidator.field_e.hasNewMenuActivationInput(-85)) {
              var1_int = 1;
            }
            if (MarkerSliderRenderer.field_d != 13) {
              continue;
            }
            var2 = 1;
          }
          TextFieldValidator.field_e.updatePointerSelection(ProgressMessageDialog.findOverlayMenuItemAt(AchievementQueueAndOverlayResources.field_e, true, ButtonSpritesAndOverlayState.field_b), (byte) 123, ProgressMessageDialog.findOverlayMenuItemAt(ResizableModalDialog.field_N, param0, MouseInputHandler.field_a));
          if (TextFieldValidator.field_e.hasNewMenuActivationInput(-85)) {
            var1_int = 1;
          }
          var3 = 0;
          if (var1_int != 0 &&
            TextFieldValidator.field_e.field_k >= 0) {
            var3 = WhirlpoolHasher.field_j[TextFieldValidator.field_e.field_k];
            if (var3 == 2) {
              GameMenuScreen.resetMenuAndDialogState(3);
            } else if (var3 == 5) {
              GameMenuScreen.resetMenuAndDialogState(3);
            }
          } else {
            if (var2 != 0 &&
              ValidatedTextField.field_R != 2) {
              GameMenuScreen.resetMenuAndDialogState(3);
            }
          }
          if (var3 == 0 &&
            ValidatedTextField.field_R == 2) {
            var4 = -EmailLoginCredentials.field_c + ClientClockAndStartupResources.correctedCurrentTimeMillis(54);
            var6 = (int)((10999L - var4) / 1000L);
            if (0 >= var6) {
              var3 = 2;
              AccountRequestState.buildPopupMenu(5, (byte) 126, true);
            }
          }
          stackIn_28_0 = var3;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "nl.C(" + param0 + ')');
        }
    }

    static {
        field_a = "Orb coins: <%0>";
        field_d = 0;
        field_e = new boolean[64];
    }
}
