/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class ChatAndAccountState {
    static String[] stringArrayState0011;
    static String stringState0147;
    static Calendar calendarState0001;
    static String stringState0148;
    static int integerState0181;
    static int integerState0182;
    static String stringState0149;

    final static void drawOutlinedCenteredText(int integerArgument1, int integerArgument2, String stringArgument3, int integerArgument4, byte byteArgument5, BitmapFont bitmapFontArgument6) {
        int integerLocal1 = 0;
        try {
          integerLocal1 = 2;
          if (DraggableWidgetContainer.renderingSupport009State0005 == bitmapFontArgument6) {
            integerLocal1 = 1;
          }
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 - integerLocal1, integerArgument4 - integerLocal1, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, -integerLocal1 + integerArgument2, integerArgument4, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 - integerLocal1, integerArgument4 + integerLocal1, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2, integerArgument4 - integerLocal1, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2, integerLocal1 + integerArgument4, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 + integerLocal1, integerArgument4 - integerLocal1, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, integerLocal1 + integerArgument2, integerArgument4, 0, -1);
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 + integerLocal1, integerArgument4 + integerLocal1, 0, -1);
          if (bitmapFontArgument6 == SceneWidget.renderingSupport009State0007) {
            bitmapFontArgument6.drawCentred(stringArgument3, 1 + integerArgument2, integerArgument4 - integerLocal1, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 - 1, -integerLocal1 + integerArgument4, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 + integerLocal1, integerArgument4 - 1, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, -integerLocal1 + integerArgument2, -1 + integerArgument4, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, integerLocal1 + integerArgument2, 1 + integerArgument4, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 - integerLocal1, 1 + integerArgument4, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 + 1, integerLocal1 + integerArgument4, 0, -1);
            bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2 - 1, integerLocal1 + integerArgument4, 0, -1);
          }
          if (byteArgument5 != 75) {
            stringState0149 = (String) null;
          }
          bitmapFontArgument6.drawCentred(stringArgument3, integerArgument2, integerArgument4, integerArgument1, -1);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ed.E(" + integerArgument1 + ',' + integerArgument2 + ',' + (stringArgument3 != null ? "{...}" : "null") + ',' + integerArgument4 + ',' + byteArgument5 + ',' + (bitmapFontArgument6 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int integerArgument1) {
        stringState0148 = null;
        stringArrayState0011 = null;
        int integerLocal1 = -49 / ((-30 - integerArgument1) / 54);
        stringState0147 = null;
        calendarState0001 = null;
        stringState0149 = null;
    }

    final static void drawChatPanelAndOverlay(byte byteArgument1, boolean booleanArgument2) {
        int integerLocal1 = -33 / ((byteArgument1 - 79) / 41);
        RichTextLayout.sceneWidgetState0021.drawWidgetInFullRaster(1141039778, booleanArgument2);
        BirthDateChatEnableForm uiComponentPart019Local2 = StatefulWidgetPainter.uiComponentPart019State0001;
        if (uiComponentPart019Local2 == null) {
          return;
        }
        uiComponentPart019Local2.drawAllLayers(RichTextLayout.sceneWidgetState0021.integerState0886, RichTextLayout.sceneWidgetState0021.integerState0892, (byte) -72);
    }

    final static void initializeStartupLogoAnimation(ResourceArchive resourceArchiveArgument1, int integerArgument2, PcmStreamMixer pcmStreamMixerArgument3, int integerArgument4) {
        GameAssets.integerState0747 = integerArgument2 * KeyboardInputHandler.getTickRate((byte) -74) / 1000;
        if (integerArgument4 != 20350) {
          return;
        }
        try {
          LoginProgressSupport.loadStartupLogoAudio((byte) -51, resourceArchiveArgument1);
          StartupArchiveLoadStep.loadStartupLogoMeshesAndMaterials(resourceArchiveArgument1, -2);
          QuickChatCategoryArchive.loadStartupLogoFinalFrame((byte) -113, resourceArchiveArgument1);
          ClientThemeSetup.initializeLogoGammaTable(-120);
          LobbyAssetsAndLogoEffects.buildStartupLogoGlowSprite(true);
          StartupLogoAndNoticeState.integerState0250 = 0 - GameAssets.integerState0747;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ed.A(" + (resourceArchiveArgument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ',' + (pcmStreamMixerArgument3 != null ? "{...}" : "null") + ',' + integerArgument4 + ')');
        }
    }

    final static void returnToLoginScreen(int integerArgument1) {
        if (!ClientTextAndPackedDataSupport.booleanState0194) {
          throw new IllegalStateException();
        }
        RichTextWidget.booleanState0152 = true;
        GameplayControls.openDefaultLoginPanel(true, 841566312);
        StartupScreenshotAndLobbySupport.integerState0269 = 0;
        if (integerArgument1 > 101) {
          return;
        }
        String stringLocal1 = (String) null;
        ChatAndAccountState.findFriendByName((String) null, (byte) -16);
    }

    final static LobbyContactRow findFriendByName(String stringArgument1, byte byteArgument2) {
        String stringLocal1 = null;
        int integerLocal2 = 0;
        LobbyContactRow sceneWidgetPart014Local3 = null;
        String stringLocal4 = null;
        int integerLocal5 = 0;
        CharSequence charSequenceLocal6 = null;
        CharSequence charSequenceLocal7 = null;
        LobbyContactRow stackSceneWidgetPart014Local8 = null;
        RuntimeException stackRuntimeExceptionLocal9 = null;
        StringBuilder stackStringBuilderLocal10 = null;
        String stackStringLocal11 = null;
        RuntimeException caughtExceptionLocal12 = null;
        RuntimeException runtimeExceptionLocal13 = null;
        integerLocal5 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (LobbyGameAndFriendState.secondaryNodeHashTableState0003 == null) {
            return null;
          }
          if (stringArgument1 == null) {
            return null;
          }
          if (stringArgument1.length() == 0) {
            return null;
          }
          charSequenceLocal6 = (CharSequence) ((Object) stringArgument1);
          stringLocal1 = ComponentContainer.normalizeAccountName(charSequenceLocal6, (byte) 2);
          integerLocal2 = 38 % ((-44 - byteArgument2) / 47);
          if (stringLocal1 == null) {
            return null;
          }
          sceneWidgetPart014Local3 = (LobbyContactRow) (LobbyGameAndFriendState.secondaryNodeHashTableState0003.get(24710, (long)stringLocal1.hashCode()));
          while (sceneWidgetPart014Local3 != null) {
            charSequenceLocal7 = (CharSequence) ((Object) sceneWidgetPart014Local3.stringState0606);
            stringLocal4 = ComponentContainer.normalizeAccountName(charSequenceLocal7, (byte) 2);
            if (stringLocal4.equals(stringLocal1)) {
              stackSceneWidgetPart014Local8 = sceneWidgetPart014Local3;
              return stackSceneWidgetPart014Local8;
            }
            sceneWidgetPart014Local3 = (LobbyContactRow) (LobbyGameAndFriendState.secondaryNodeHashTableState0003.nextWithSameKey(-17713));
          }
          return null;
        } catch (java.lang.RuntimeException caughtParameterLocal14) {
          caughtExceptionLocal12 = caughtParameterLocal14;
          runtimeExceptionLocal13 = caughtExceptionLocal12;
          stackRuntimeExceptionLocal9 = runtimeExceptionLocal13;
          stackStringBuilderLocal10 = new StringBuilder().append("ed.B(");
          if (stringArgument1 == null) {
            stackStringLocal11 = "null";
          } else {
            stackStringLocal11 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal9), ((StringBuilder) (Object) stackStringBuilderLocal10).append(stackStringLocal11).append(',').append(byteArgument2).append(')').toString());
        }
    }

    static {
        stringState0147 = "Name is available";
        calendarState0001 = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        stringState0148 = null;
    }
}
