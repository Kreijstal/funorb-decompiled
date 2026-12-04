/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundAndChatReportSupport {
    static int integerState0251;
    static LobbyListPane sceneWidgetPart010State0001;
    static String stringState0199;
    static boolean booleanState0054;
    static RgbSprite rgbSpriteState0017;
    static RememberedLoginMethod mixedSupport061State0002;
    static int integerState0252;
    static volatile int integerState0253;
    static volatile boolean booleanState0055;
    static boolean booleanState0056;

    final static int getBoardFillTier(BucketBoard bucketBoardArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        int stackIntegerLocal2 = 0;
        int stackIntegerLocal3 = 0;
        RuntimeException stackRuntimeExceptionLocal4 = null;
        StringBuilder stackStringBuilderLocal5 = null;
        String stackStringLocal6 = null;
        RuntimeException caughtExceptionLocal7 = null;
        int integerLocal8 = 0;
        RuntimeException runtimeExceptionLocal9 = null;
        int integerLocal10 = 0;
        int integerLocal11 = 0;
        int integerLocal12 = 0;
        BucketBoard bucketBoardLocal13 = null;
        int integerLocal14;
        integerLocal12 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (bucketBoardArgument1 == null) {
            stackIntegerLocal2 = 0;
            return stackIntegerLocal2;
          }
          integerLocal8 = 0;
          integerLocal10 = 10000 / bucketBoardArgument1.boardWidth;
          if (integerArgument2 <= 14) {
            bucketBoardLocal13 = (BucketBoard) null;
            SoundAndChatReportSupport.getBoardFillTier((BucketBoard) null, 96);
          }
          for (integerLocal11 = bucketBoardArgument1.integerState0473; bucketBoardArgument1.boardHeight > integerLocal11; integerLocal11++) {
            for (integerLocal1 = 0; bucketBoardArgument1.boardWidth > integerLocal1; integerLocal1++) {
              if (bucketBoardArgument1.settledCells[integerLocal11 * bucketBoardArgument1.boardWidth + integerLocal1] != 0) {
                integerLocal8 = integerLocal8 + integerLocal10;
              }
            }
            integerLocal10 = integerLocal10 * 3 / 4;
          }
          integerLocal8 = integerLocal8 + integerLocal10 * bucketBoardArgument1.boardWidth;
          integerLocal14 = 0;
          if (integerLocal8 >= 5000) {
            integerLocal14 = 1;
          }
          if (integerLocal8 >= 20000) {
            integerLocal14 = 2;
          }
          stackIntegerLocal3 = integerLocal14;
          return stackIntegerLocal3;
        } catch (java.lang.RuntimeException caughtParameterLocal15) {
          caughtExceptionLocal7 = caughtParameterLocal15;
          runtimeExceptionLocal9 = caughtExceptionLocal7;
          stackRuntimeExceptionLocal4 = runtimeExceptionLocal9;
          stackStringBuilderLocal5 = new StringBuilder().append("ge.E(");
          if (bucketBoardArgument1 == null) {
            stackStringLocal6 = "null";
          } else {
            stackStringLocal6 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal4), ((StringBuilder) (Object) stackStringBuilderLocal5).append(stackStringLocal6).append(',').append(integerArgument2).append(')').toString());
        }
    }

    final static LoginCredentials createDisplayNameValidationField(byte byteArgument1) {
        String stringLocal1 = AccountNameState.getDisplayNameForAccountRequest(byteArgument1 + 35);
        if (stringLocal1 != null &&
          stringLocal1.indexOf('@') >= 0) {
          stringLocal1 = "";
        }
        if (byteArgument1 != -89) {
          integerState0252 = 0;
        }
        return new LoginCredentials(AccountNameState.getDisplayNameForAccountRequest(-65), AnimatedTileRegion.isDisplayNameValidationStage((byte) -17));
    }

    public static void clearStaticReferences(boolean booleanArgument1) {
        stringState0199 = null;
        if (!booleanArgument1) {
          return;
        }
        sceneWidgetPart010State0001 = null;
        rgbSpriteState0017 = null;
        mixedSupport061State0002 = null;
    }

    final static PalettedBitmapFont buildPalettedBitmapFontFromGlyphs(byte byteArgument1, int integerArgument2, int integerArgument3, IndexedSprite[] indexedSpriteArrayArgument4, byte[] byteArrayArgument5, int integerArgument6) {
        int integerLocal1 = 0;
        byte[] byteArrayLocal2 = null;
        int previousIntegerLocal3 = 0;
        int integerLocal4 = 0;
        int previousIntegerLocal5 = 0;
        PalettedBitmapFont stackRenderingSupport010Local6 = null;
        RuntimeException stackRuntimeExceptionLocal7 = null;
        StringBuilder stackStringBuilderLocal8 = null;
        String stackStringLocal9 = null;
        StringBuilder stackStringBuilderLocal10 = null;
        String stackStringLocal11 = null;
        RuntimeException caughtExceptionLocal12 = null;
        int[] integerArrayLocal13 = null;
        RuntimeException runtimeExceptionLocal14 = null;
        int[] integerArrayLocal15 = null;
        int[] integerArrayLocal16 = null;
        int[] integerArrayLocal17 = null;
        int[] integerArrayLocal18 = null;
        int integerLocal19 = 0;
        byte[][] byteArrayArrayLocal20 = null;
        int integerLocal21 = 0;
        int integerLocal22 = 0;
        PalettedBitmapFont renderingSupport010Local23 = null;
        byte[] byteArrayLocal24 = null;
        byte[] byteArrayLocal25 = null;
        int integerLocal26 = 0;
        int integerLocal27 = 0;
        int integerLocal28 = 0;
        int integerLocal29 = 0;
        int integerLocal30 = 0;
        int integerLocal31 = 0;
        int integerLocal32 = 0;
        int integerLocal33 = 0;
        int[] integerArrayLocal34 = null;
        int[] integerArrayLocal35 = null;
        int[] integerArrayLocal36 = null;
        int[] integerArrayLocal37 = null;
        byte[][] byteArrayArrayLocal38 = null;
        int[] integerArrayLocal39 = null;
        int[] integerArrayLocal40 = null;
        int[] integerArrayLocal41 = null;
        int[] integerArrayLocal42 = null;
        byte[][] byteArrayArrayLocal43 = null;
        int[] integerArrayLocal44 = null;
        int[] integerArrayLocal45 = null;
        int integerLocal46;
        int integerLocal47;
        int integerLocal48;
        int integerLocal49;
        integerLocal33 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (256 != indexedSpriteArrayArgument4.length) {
            throw new IllegalArgumentException();
          }
          integerArrayLocal41 = new int[256];
          integerArrayLocal36 = integerArrayLocal41;
          integerArrayLocal13 = integerArrayLocal36;
          integerArrayLocal42 = new int[256];
          integerArrayLocal37 = integerArrayLocal42;
          integerArrayLocal15 = integerArrayLocal37;
          integerArrayLocal39 = new int[256];
          integerArrayLocal34 = integerArrayLocal39;
          integerArrayLocal16 = integerArrayLocal34;
          integerArrayLocal40 = new int[256];
          integerArrayLocal35 = integerArrayLocal40;
          integerArrayLocal17 = integerArrayLocal35;
          integerLocal19 = -2 / ((48 - byteArgument1) / 43);
          integerArrayLocal18 = new int[]{0, integerArgument2, integerArgument6};
          byteArrayArrayLocal43 = new byte[256][];
          byteArrayArrayLocal38 = byteArrayArrayLocal43;
          byteArrayArrayLocal20 = byteArrayArrayLocal38;
          integerArrayLocal45 = SoftwareRaster.integerArrayState0063;
          integerLocal21 = SoftwareRaster.integerState0285;
          integerLocal22 = SoftwareRaster.integerState0284;
          integerArrayLocal44 = new int[4];
          SoftwareRaster.saveClip(integerArrayLocal44);
          for (integerLocal1 = 0; integerLocal1 < 256; integerLocal1++) {
            integerArrayLocal13[integerLocal1] = indexedSpriteArrayArgument4[integerLocal1].integerState0427 - integerArgument3;
            integerArrayLocal15[integerLocal1] = indexedSpriteArrayArgument4[integerLocal1].integerState0428 - integerArgument3;
            integerArrayLocal16[integerLocal1] = (integerArgument3 << 1) + indexedSpriteArrayArgument4[integerLocal1].integerState0425;
            integerArrayLocal17[integerLocal1] = indexedSpriteArrayArgument4[integerLocal1].integerState0426 + (integerArgument3 << 1);
            byteArrayLocal2 = new byte[integerArrayLocal39[integerLocal1] * integerArrayLocal40[integerLocal1]];
            byteArrayArrayLocal20[integerLocal1] = byteArrayLocal2;
            byteArrayLocal24 = byteArrayLocal2;
            byteArrayLocal25 = indexedSpriteArrayArgument4[integerLocal1].byteArrayState0021;
            integerLocal26 = indexedSpriteArrayArgument4[integerLocal1].integerState0425;
            integerLocal27 = indexedSpriteArrayArgument4[integerLocal1].integerState0426;
            integerLocal28 = integerArrayLocal39[integerLocal1];
            integerLocal29 = integerLocal28 - integerLocal26;
            SoftwareRaster.setRasterBuffer(new int[integerArrayLocal40[integerLocal1] * integerArrayLocal39[integerLocal1]], integerArrayLocal39[integerLocal1], integerArrayLocal40[integerLocal1]);
            integerLocal30 = 0;
            for (integerLocal31 = 0; integerLocal31 < integerLocal27; integerLocal31++) {
              for (integerLocal32 = 0; integerLocal26 > integerLocal32; integerLocal32++) {
                previousIntegerLocal3 = integerLocal30;
                integerLocal30++;
                if (0 != byteArrayLocal25[previousIntegerLocal3]) {
                  SoftwareRaster.fillRectangle(integerLocal32, integerLocal31, (integerArgument3 << 1) + 1, (integerArgument3 << 1) + 1, 2);
                }
              }
            }
            integerLocal46 = 0;
            for (integerLocal47 = 0; byteArrayLocal24.length > integerLocal47; integerLocal47++) {
              byteArrayLocal24[integerLocal47] = (byte)SoftwareRaster.integerArrayState0063[integerLocal47];
            }
            integerLocal48 = (1 + integerArrayLocal39[integerLocal1]) * integerArgument3;
            for (integerLocal49 = 0; integerLocal49 < integerLocal27; integerLocal49++) {
              for (integerLocal4 = 0; integerLocal26 > integerLocal4; integerLocal4++) {
                if (byteArrayLocal25[integerLocal46++] != 0) {
                  previousIntegerLocal5 = integerLocal48;
                  integerLocal48++;
                  byteArrayLocal24[previousIntegerLocal5] = (byte) 1;
                } else {
                  integerLocal48++;
                }
              }
              integerLocal48 = integerLocal48 + integerLocal29;
            }
          }
          renderingSupport010Local23 = new PalettedBitmapFont(byteArrayArgument5, integerArrayLocal41, integerArrayLocal42, integerArrayLocal39, integerArrayLocal40, integerArrayLocal18, byteArrayArrayLocal43);
          renderingSupport010Local23.integerState0517 = renderingSupport010Local23.integerState0517 - integerArgument3;
          renderingSupport010Local23.integerState0523 = renderingSupport010Local23.integerState0523 - integerArgument3;
          renderingSupport010Local23.integerState0518 = renderingSupport010Local23.integerState0518 - integerArgument3;
          SoftwareRaster.setRasterBuffer(integerArrayLocal45, integerLocal21, integerLocal22);
          SoftwareRaster.restoreClip(integerArrayLocal44);
          stackRenderingSupport010Local6 = renderingSupport010Local23;
          return stackRenderingSupport010Local6;
        } catch (java.lang.RuntimeException caughtParameterLocal50) {
          caughtExceptionLocal12 = caughtParameterLocal50;
          runtimeExceptionLocal14 = caughtExceptionLocal12;
          stackRuntimeExceptionLocal7 = runtimeExceptionLocal14;
          stackStringBuilderLocal8 = new StringBuilder().append("ge.B(").append(byteArgument1).append(',').append(integerArgument2).append(',').append(integerArgument3).append(',');
          if (indexedSpriteArrayArgument4 == null) {
            stackStringLocal9 = "null";
          } else {
            stackStringLocal9 = "{...}";
          }
          stackStringBuilderLocal10 = ((StringBuilder) (Object) stackStringBuilderLocal8).append(stackStringLocal9).append(',');
          if (byteArrayArgument5 == null) {
            stackStringLocal11 = "null";
          } else {
            stackStringLocal11 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal7), ((StringBuilder) (Object) stackStringBuilderLocal10).append(stackStringLocal11).append(',').append(integerArgument6).append(')').toString());
        }
    }

    final static void playSoundAtOriginalPitch(int integerArgument1, int integerArgument2, byte byteArgument3, RawSound rawSoundArgument4) {
        try {
          DialWidget.playPitchedSoundEffect(80, 0, rawSoundArgument4, integerArgument1, integerArgument2);
          if (byteArgument3 != 127) {
            SoundAndChatReportSupport.initializeAbuseReportCategories((byte) 73);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ge.D(" + integerArgument1 + ',' + integerArgument2 + ',' + byteArgument3 + ',' + (rawSoundArgument4 != null ? "{...}" : "null") + ')');
        }
    }

    final static void initializeAbuseReportCategories(byte byteArgument1) {
        BirthDateTextFields.stringArrayState0032 = new String[NetworkArchiveRequestManager.integerState0598];
        BirthDateTextFields.stringArrayState0032[18] = AbstractSprite.stringState0202;
        BirthDateTextFields.stringArrayState0032[17] = MenuAndChatPrivacySupport.stringState0555;
        BirthDateTextFields.stringArrayState0032[5] = NineSliceSprite.stringState0073;
        BirthDateTextFields.stringArrayState0032[4] = CacheWorkQueue.stringState0264;
        BirthDateTextFields.stringArrayState0032[9] = PopupActionMenu.stringState0194;
        BirthDateTextFields.stringArrayState0032[15] = TranslatedUiText.stringState0353;
        BirthDateTextFields.stringArrayState0032[21] = StartupArchiveLoadQueue.stringState0067;
        BirthDateTextFields.stringArrayState0032[11] = SceneWidgetNode.stringState0319;
        BirthDateTextFields.stringArrayState0032[7] = LoginCredentialKind.stringState0203;
        BirthDateTextFields.stringArrayState0032[20] = LobbyGameContextSupport.stringState0222;
        BirthDateTextFields.stringArrayState0032[19] = UsernameLoginCredentials.stringState0624;
        BirthDateTextFields.stringArrayState0032[6] = VerticalScrollbar.stringState0277;
        BirthDateTextFields.stringArrayState0032[13] = PopupLayoutAndChatInputSupport.stringState0593;
        if (byteArgument1 != 123) {
          integerState0251 = 114;
        }
        BirthDateTextFields.stringArrayState0032[16] = ByteArrayPoolSupport.stringState0563;
    }

    final static void setChatHuffmanCodec(byte byteArgument1, HuffmanCodec huffmanCodecArgument2) {
        try {
          if (byteArgument1 > -65) {
            byte[] byteArrayLocal1 = (byte[]) null;
            SoundAndChatReportSupport.buildPalettedBitmapFontFromGlyphs((byte) -116, -89, -66, (IndexedSprite[]) null, (byte[]) null, 119);
          }
          QuickChatPhrase.huffmanCodecState0001 = huffmanCodecArgument2;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "ge.G(" + byteArgument1 + ',' + (huffmanCodecArgument2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        booleanState0054 = false;
        stringState0199 = "Invalid name";
        mixedSupport061State0002 = new RememberedLoginMethod("usename");
        integerState0253 = 0;
        booleanState0055 = true;
    }
}
