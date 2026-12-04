/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ClientPlatformUtilities {
    static SceneWidget sceneWidgetState0027;
    static int[] integerArrayState0044;
    static SceneWidget sceneWidgetState0028;
    static int[] integerArrayState0045;
    static long longState0015;
    static int integerState0221;
    static String stringState0167;
    static int integerState0222;

    final static void drawKeyboardControlsLegend(int integerArgument1, byte byteArgument2, boolean booleanArgument3, int integerArgument4) {
        UiTextAndColourSupport.drawOutlinedText(integerArgument1 + 20, 256, 16777215, DisplayNameAndMeshSupport.stringState0559, integerArgument4 + 4, SceneWidget.renderingSupport009State0007);
        integerArgument1 += 26;
        UiTextAndColourSupport.drawOutlinedText(12 + integerArgument1, 256, 16777215, GameplayControls.stringArrayState0056[0], 4 + integerArgument4, DraggableWidgetContainer.renderingSupport009State0005);
        StandardContentDialog.rgbSpriteArrayState0021[0].draw(122 + integerArgument4, integerArgument1);
        integerArgument1 += 16;
        UiTextAndColourSupport.drawOutlinedText(12 + integerArgument1, byteArgument2 ^ 261, 16777215, GameplayControls.stringArrayState0056[1], integerArgument4 + 4, DraggableWidgetContainer.renderingSupport009State0005);
        StandardContentDialog.rgbSpriteArrayState0021[1].draw(integerArgument4 + 122, integerArgument1);
        integerArgument1 += 23;
        if (byteArgument2 != 5) {
          String stringLocal1 = (String) null;
          ClientPlatformUtilities.openHttpUrlOnWindows((byte) 7, (String) null);
        }
        UiTextAndColourSupport.drawOutlinedText(12 + integerArgument1, 256, 16777215, GameplayControls.stringArrayState0056[2], 4 + integerArgument4, DraggableWidgetContainer.renderingSupport009State0005);
        StandardContentDialog.rgbSpriteArrayState0021[3].draw(122 + integerArgument4, integerArgument1);
        integerArgument1 += 16;
        UiTextAndColourSupport.drawOutlinedText(integerArgument1 + 12, 256, 16777215, GameplayControls.stringArrayState0056[3], 4 + integerArgument4, DraggableWidgetContainer.renderingSupport009State0005);
        StandardContentDialog.rgbSpriteArrayState0021[2].draw(integerArgument4 + 100, integerArgument1);
        ChatAndAccountState.drawOutlinedCenteredText(16777215, 119 + integerArgument4, "/", 12 + integerArgument1, (byte) 75, DraggableWidgetContainer.renderingSupport009State0005);
        StandardContentDialog.rgbSpriteArrayState0021[4].draw(122 + integerArgument4, integerArgument1);
        integerArgument1 += 23;
        UiTextAndColourSupport.drawOutlinedText(integerArgument1 + 12, 256, 16777215, GameplayControls.stringArrayState0056[5], integerArgument4 + 4, DraggableWidgetContainer.renderingSupport009State0005);
        StandardContentDialog.rgbSpriteArrayState0021[5].draw(122 + integerArgument4, integerArgument1);
        integerArgument1 += 23;
        if (booleanArgument3) {
          UiTextAndColourSupport.drawOutlinedText(12 + integerArgument1, 256, 16777215, GameplayControls.stringArrayState0056[6], 4 + integerArgument4, DraggableWidgetContainer.renderingSupport009State0005);
          StandardContentDialog.rgbSpriteArrayState0021[6].draw(integerArgument4 + 122, integerArgument1);
        }
    }

    final static void drawLobbyAndQuickChatOverlays(int integerArgument1, boolean booleanArgument2) {
        if (RichTextLayout.hasBlockingInterfaceOverlay((byte) 80)) {
          booleanArgument2 = false;
        }
        TileSpriteRenderer.drawLobbyTransitionOverlays(booleanArgument2, 1);
        ClientNoticeAndOverlaySupport.drawQuickChatOverlay((byte) 54);
        if (integerArgument1 != 5) {
          stringState0167 = (String) null;
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        if (integerArgument1 < 26) {
          return;
        }
        integerArrayState0044 = null;
        stringState0167 = null;
        sceneWidgetState0028 = null;
        sceneWidgetState0027 = null;
        integerArrayState0045 = null;
    }

    final static RgbSprite[] splitHorizontalSpriteStrip(int integerArgument1, RgbSprite rgbSpriteArgument2, int integerArgument3) {
        int integerLocal1 = 0;
        RgbSprite cachedRgbSpriteLocal2 = null;
        int integerLocal3 = 0;
        int integerLocal4 = 0;
        RgbSprite[] stackRgbSpriteArrayLocal5 = null;
        RgbSprite[] stackRgbSpriteArrayLocal6 = null;
        RuntimeException stackRuntimeExceptionLocal7 = null;
        StringBuilder stackStringBuilderLocal8 = null;
        String stackStringLocal9 = null;
        RuntimeException caughtExceptionLocal10 = null;
        RgbSprite[] rgbSpriteArrayLocal11 = null;
        RuntimeException runtimeExceptionLocal12 = null;
        int[] integerArrayLocal13 = null;
        int integerLocal14 = 0;
        int integerLocal15 = 0;
        RgbSprite rgbSpriteLocal16 = null;
        int[] integerArrayLocal17 = null;
        int integerLocal18 = 0;
        int integerLocal19 = 0;
        int integerLocal20 = 0;
        int integerLocal21 = 0;
        int integerLocal22 = 0;
        integerLocal22 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          rgbSpriteArrayLocal11 = new RgbSprite[integerArgument1];
          integerArrayLocal13 = rgbSpriteArgument2.integerArrayState0024;
          integerLocal14 = rgbSpriteArgument2.integerState0254 / integerArgument1;
          if (integerArgument3 != -10241) {
            stackRgbSpriteArrayLocal5 = (RgbSprite[]) null;
            return stackRgbSpriteArrayLocal5;
          }
          integerLocal15 = rgbSpriteArgument2.integerState0258 - integerLocal14;
          for (integerLocal1 = 0; integerLocal1 < integerArgument1; integerLocal1++) {
            cachedRgbSpriteLocal2 = new RgbSprite(integerLocal14, rgbSpriteArgument2.integerState0255);
            rgbSpriteArrayLocal11[integerLocal1] = cachedRgbSpriteLocal2;
            rgbSpriteLocal16 = cachedRgbSpriteLocal2;
            integerArrayLocal17 = rgbSpriteLocal16.integerArrayState0024;
            integerLocal18 = integerLocal1 * integerLocal14 + rgbSpriteArgument2.integerState0259;
            integerLocal19 = rgbSpriteArgument2.integerState0256;
            integerLocal20 = integerLocal19 * integerLocal14 + integerLocal18;
            integerLocal21 = 0;
            for (integerLocal3 = -rgbSpriteArgument2.integerState0255; integerLocal3 < 0; integerLocal3++) {
              for (integerLocal4 = -integerLocal14; integerLocal4 < 0; integerLocal4++) {
                integerArrayLocal17[integerLocal21++] = integerArrayLocal13[integerLocal20++];
              }
              integerLocal20 = integerLocal20 + integerLocal15;
            }
          }
          stackRgbSpriteArrayLocal6 = rgbSpriteArrayLocal11;
          return stackRgbSpriteArrayLocal6;
        } catch (java.lang.RuntimeException caughtParameterLocal23) {
          caughtExceptionLocal10 = caughtParameterLocal23;
          runtimeExceptionLocal12 = caughtExceptionLocal10;
          stackRuntimeExceptionLocal7 = runtimeExceptionLocal12;
          stackStringBuilderLocal8 = new StringBuilder().append("fc.B(").append(integerArgument1).append(',');
          if (rgbSpriteArgument2 == null) {
            stackStringLocal9 = "null";
          } else {
            stackStringLocal9 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal7), ((StringBuilder) (Object) stackStringBuilderLocal8).append(stackStringLocal9).append(',').append(integerArgument3).append(')').toString());
        }
    }

    final static boolean openHttpUrlOnWindows(byte byteArgument1, String stringArgument2) {
        int integerLocal1 = 0;
        String stringLocal2 = null;
        Exception exceptionLocal3 = null;
        RuntimeException runtimeExceptionLocal4 = null;
        int integerLocal5 = 0;
        RuntimeException stackRuntimeExceptionLocal6 = null;
        StringBuilder stackStringBuilderLocal7 = null;
        String stackStringLocal8 = null;
        Throwable caughtExceptionLocal9 = null;
        integerLocal5 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          try {
            if (!PlatformService.stringState0171.startsWith("win")) {
              return false;
            }
            if (!stringArgument2.startsWith("http://") &&
              !stringArgument2.startsWith("https://")) {
              return false;
            }
            stringLocal2 = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789?&=,.%+-_#:/*";
            for (integerLocal1 = 0; integerLocal1 < stringArgument2.length(); integerLocal1++) {
              if (stringLocal2.indexOf((int) stringArgument2.charAt(integerLocal1)) == -1) {
                return false;
              }
            }
            Runtime.getRuntime().exec("cmd /c start \"j\" \"" + stringArgument2 + "\"");
            if (byteArgument1 == -19) {
              return true;
            }
            return false;
          } catch (java.lang.Exception caughtParameterLocal10) {
            caughtExceptionLocal9 = caughtParameterLocal10;
            exceptionLocal3 = (Exception) (Object) caughtExceptionLocal9;
            return false;
          }
        } catch (java.lang.RuntimeException caughtParameterLocal11) {
          caughtExceptionLocal9 = caughtParameterLocal11;
          runtimeExceptionLocal4 = (RuntimeException) (Object) caughtExceptionLocal9;
          stackRuntimeExceptionLocal6 = runtimeExceptionLocal4;
          stackStringBuilderLocal7 = new StringBuilder().append("fc.F(").append(byteArgument1).append(',');
          if (stringArgument2 == null) {
            stackStringLocal8 = "null";
          } else {
            stackStringLocal8 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal6), ((StringBuilder) (Object) stackStringBuilderLocal7).append(stackStringLocal8).append(')').toString());
        }
    }

    final static void closeArchiveAndCacheServices(byte byteArgument1) {
        try {
          int integerLocal1 = 0;
          IOException iOException = null;
          IOException iOExceptionLocal3 = null;
          int integerLocal4 = 0;
          int integerLocal5 = 0;
          Throwable caughtExceptionLocal6 = null;
          RuntimeException runtimeExceptionLocal7 = null;
          integerLocal5 = DekoBlokoClient.obfuscationControl ? 1 : 0;
          try {
            if (AccountValidationRequest.networkSupport003State0003 != null) {
              AccountValidationRequest.networkSupport003State0003.close((byte) 117);
            }
            if (NetworkArchiveRequestManager.cacheWorkQueueState0003 != null) {
              NetworkArchiveRequestManager.cacheWorkQueueState0003.shutdown((byte) -98);
            }
            if (null != ByteStorage.bufferedFileState0004) {
              try {
                ByteStorage.bufferedFileState0004.close((byte) 124);
              } catch (java.io.IOException caughtParameterLocal8) {
                caughtExceptionLocal6 = caughtParameterLocal8;
                iOException = (IOException) (Object) caughtExceptionLocal6;
              }
            }
            integerLocal4 = -32 % ((byteArgument1 + 41) / 50);
            if (null != QuickChatMenu.bufferedFileArrayState0001) {
              for (integerLocal1 = 0; QuickChatMenu.bufferedFileArrayState0001.length > integerLocal1; integerLocal1++) {
                if (QuickChatMenu.bufferedFileArrayState0001[integerLocal1] != null) {
                  try {
                    QuickChatMenu.bufferedFileArrayState0001[integerLocal1].close((byte) 125);
                  } catch (java.io.IOException caughtParameterLocal9) {
                    caughtExceptionLocal6 = caughtParameterLocal9;
                    iOExceptionLocal3 = (IOException) (Object) caughtExceptionLocal6;
                  }
                }
              }
              return;
            }
            return;
          } catch (java.lang.RuntimeException caughtParameterLocal10) {
            caughtExceptionLocal6 = caughtParameterLocal10;
            runtimeExceptionLocal7 = (RuntimeException) (Object) caughtExceptionLocal6;
            throw ClientException.wrapClientException((Throwable) ((Object) runtimeExceptionLocal7), "fc.C(" + byteArgument1 + ')');
          }
        } catch (RuntimeException | Error uncheckedExceptionLocal11) {
          throw uncheckedExceptionLocal11;
        } catch (Throwable checkedExceptionLocal12) {
          throw new RuntimeException(checkedExceptionLocal12);
        }
    }

    static {
        integerArrayState0044 = new int[8192];
        stringState0167 = "Cancel";
        integerArrayState0045 = new int[]{31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    }
}
