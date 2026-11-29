/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupFrameRenderer {
    static String stringState0278;
    static GzipDecompressor gzipDecompressorState0001;
    static int integerState0347;
    static String stringState0279;
    static String stringState0280;
    static long longState0022;
    static SceneWidget sceneWidgetState0067;

    final static void drawStartupFrame(java.awt.Canvas canvasArgument1, boolean booleanArgument2, int integerArgument3) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        RuntimeException stackRuntimeExceptionLocal3 = null;
        StringBuilder stackStringBuilderLocal4 = null;
        String stackStringLocal5 = null;
        RuntimeException caughtExceptionLocal6 = null;
        RuntimeException runtimeExceptionLocal7 = null;
        integerLocal2 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (ContentTransitionDialog.integerState0091 >= 10) {
            if (!CheckboxWidget.hasStartupLogoIntroElapsed(480)) {
              SoftwareRaster.clearRaster();
              GameSession.drawStartupLogoAnimation(240, 320, integerArgument3 ^ -21986);
              BirthDateChatEnableForm.drawFramebufferToCanvas(1, 0, 0, canvasArgument1);
            } else {
              if (StartupScreenshotAndLobbySupport.integerState0269 != 0) {
                DisplayNameSelectionPanel.drawClientStartupOverlay(true, canvasArgument1);
              } else {
                LobbyOptionAndOverlaySupport.drawAccountOverlayWithBackdrop(false, booleanArgument2, 78);
                BirthDateChatEnableForm.drawFramebufferToCanvas(1, 0, 0, canvasArgument1);
              }
            }
          } else {
            integerLocal1 = 0;
            if (AccountValidationResult.booleanState0016) {
              integerLocal1 = 1;
              AccountValidationResult.booleanState0016 = false;
            }
            DelayedInboundPacket.drawStartupProgressBar(DisplayNameSelectionPanel.getStartupLoadingPercentage(true), integerLocal1 != 0, 6, TextLayout.getStartupLoadingStatusText(-11777), TileSpriteAssets.colorState0001);
          }
          if (integerArgument3 == -6351) {
            return;
          }
          StartupFrameRenderer.clearStaticReferences(-78);
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal8) {
          caughtExceptionLocal6 = caughtParameterLocal8;
          runtimeExceptionLocal7 = caughtExceptionLocal6;
          stackRuntimeExceptionLocal3 = runtimeExceptionLocal7;
          stackStringBuilderLocal4 = new StringBuilder().append("jf.B(");
          if (canvasArgument1 == null) {
            stackStringLocal5 = "null";
          } else {
            stackStringLocal5 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal3), ((StringBuilder) (Object) stackStringBuilderLocal4).append(stackStringLocal5).append(',').append(booleanArgument2).append(',').append(integerArgument3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        sceneWidgetState0067 = null;
        stringState0278 = null;
        int integerLocal1 = -128 % ((integerArgument1 + 47) / 61);
        stringState0279 = null;
        gzipDecompressorState0001 = null;
        stringState0280 = null;
    }

    static {
        stringState0278 = "Your game";
        stringState0280 = "Invite more players, or alternatively try changing the following settings:  ";
        stringState0279 = "<%0> might change the options - wait and see.";
        integerState0347 = 0;
        gzipDecompressorState0001 = new GzipDecompressor();
    }
}
