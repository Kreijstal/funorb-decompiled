/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TileSpriteRenderer {
    static int integerState0112;
    static NodeDeque nodeDequeState0004;
    static float floatState0002;
    static String stringState0086;

    final static void openChatVisibilityContextMenu(int integerArgument1, SceneWidget sceneWidgetArgument2, int integerArgument3) {
        PlayerContextMenu mixedSupport099Local1 = null;
        RgbSprite rgbSpriteLocal2 = null;
        String stringLocal3 = null;
        PlayerContextMenu mixedSupport099Local4 = null;
        RgbSprite rgbSpriteLocal5 = null;
        String stringLocal6 = null;
        PlayerContextMenu mixedSupport099Local7 = null;
        RgbSprite rgbSpriteLocal8 = null;
        String stringLocal9 = null;
        PlayerContextMenu mixedSupport099Local10 = null;
        String stringLocal11 = null;
        PlayerContextMenu mixedSupport099Local12 = null;
        RgbSprite rgbSpriteLocal13 = null;
        String stringLocal14 = null;
        PlayerContextMenu mixedSupport099Local15 = null;
        RgbSprite rgbSpriteLocal16 = null;
        String stringLocal17 = null;
        PlayerContextMenu mixedSupport099Local18 = null;
        String stringLocal19 = null;
        PlayerContextMenu mixedSupport099Local20 = null;
        RgbSprite rgbSpriteLocal21 = null;
        String stringLocal22 = null;
        PlayerContextMenu mixedSupport099Local23 = null;
        RgbSprite rgbSpriteLocal24 = null;
        String stringLocal25 = null;
        PlayerContextMenu mixedSupport099Local26 = null;
        int integerLocal27 = 0;
        int integerLocal28 = 0;
        int integerLocal29 = 0;
        int integerLocal30 = 0;
        RgbSprite rgbSpriteLocal31 = null;
        RgbSprite rgbSpriteLocal32 = null;
        RgbSprite rgbSpriteLocal33;
        RgbSprite rgbSpriteLocal34;
        RgbSprite rgbSpriteLocal35;
        RgbSprite rgbSpriteLocal36;
        RgbSprite rgbSpriteLocal37;
        RgbSprite rgbSpriteLocal38;
        RgbSprite rgbSpriteLocal39;
        RgbSprite rgbSpriteLocal40;
        RgbSprite rgbSpriteLocal41;
        RgbSprite rgbSpriteLocal42;
        RgbSprite rgbSpriteLocal43;
        RgbSprite rgbSpriteLocal44;
        RgbSprite rgbSpriteLocal45;
        RgbSprite rgbSpriteLocal46;
        RgbSprite rgbSpriteLocal47;
        try {
          PlayerMenuAndTooltipSupport.createPlayerContextMenuWithIntegerArgument((String) null, (int[]) null, 90, (VerticalScrollPane) null, sceneWidgetArgument2, (String) null, 0L, integerArgument3, -1);
          if (0 == integerArgument3) {
            mixedSupport099Local1 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal2 = AlphaWidgetContainer.rgbSpriteArrayState0010[0];
            rgbSpriteLocal31 = rgbSpriteLocal2;
            rgbSpriteLocal32 = rgbSpriteLocal31;
            rgbSpriteLocal36 = rgbSpriteLocal2;
            stringLocal3 = BufferedFile.stringState0366;
            mixedSupport099Local1.sceneWidgetPart002State0002.addIconAction(4193, 11, rgbSpriteLocal2, stringLocal3);
            mixedSupport099Local4 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal5 = AlphaWidgetContainer.rgbSpriteArrayState0010[1];
            rgbSpriteLocal37 = rgbSpriteLocal5;
            rgbSpriteLocal41 = rgbSpriteLocal37;
            rgbSpriteLocal38 = rgbSpriteLocal5;
            stringLocal6 = DialogMessagePane.stringState0122;
            mixedSupport099Local4.sceneWidgetPart002State0002.addIconAction(4193, 12, rgbSpriteLocal5, stringLocal6);
            mixedSupport099Local7 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal8 = AlphaWidgetContainer.rgbSpriteArrayState0010[2];
            rgbSpriteLocal39 = rgbSpriteLocal8;
            rgbSpriteLocal42 = rgbSpriteLocal39;
            rgbSpriteLocal40 = rgbSpriteLocal8;
            stringLocal9 = AccountFormSupport.stringState0201;
            mixedSupport099Local7.sceneWidgetPart002State0002.addIconAction(integerArgument1 ^ 4192, 13, rgbSpriteLocal8, stringLocal9);
          }
          if (integerArgument1 == integerArgument3) {
            mixedSupport099Local10 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal33 = AlphaWidgetContainer.rgbSpriteArrayState0010[0];
            rgbSpriteLocal34 = rgbSpriteLocal33;
            rgbSpriteLocal43 = rgbSpriteLocal33;
            stringLocal11 = DialogMessagePane.stringState0121;
            mixedSupport099Local10.sceneWidgetPart002State0002.addIconAction(4193, 11, rgbSpriteLocal33, stringLocal11);
            mixedSupport099Local12 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal13 = AlphaWidgetContainer.rgbSpriteArrayState0010[1];
            rgbSpriteLocal44 = rgbSpriteLocal13;
            rgbSpriteLocal45 = rgbSpriteLocal13;
            stringLocal14 = ReturnedShape.stringState0473;
            mixedSupport099Local12.sceneWidgetPart002State0002.addIconAction(integerArgument1 ^ 4192, 12, rgbSpriteLocal13, stringLocal14);
            mixedSupport099Local15 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal16 = AlphaWidgetContainer.rgbSpriteArrayState0010[2];
            rgbSpriteLocal46 = rgbSpriteLocal16;
            rgbSpriteLocal47 = rgbSpriteLocal16;
            stringLocal17 = DelegatingCanvas.stringState0125;
            mixedSupport099Local15.sceneWidgetPart002State0002.addIconAction(4193, 13, rgbSpriteLocal16, stringLocal17);
          }
          if (integerArgument3 == 2) {
            mixedSupport099Local18 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal35 = AlphaWidgetContainer.rgbSpriteArrayState0010[0];
            stringLocal19 = DekoBlokoClient.stringState0096;
            mixedSupport099Local18.sceneWidgetPart002State0002.addIconAction(4193, 11, rgbSpriteLocal35, stringLocal19);
            mixedSupport099Local20 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal21 = AlphaWidgetContainer.rgbSpriteArrayState0010[1];
            stringLocal22 = LobbyLabelsAndMode.stringState0392;
            mixedSupport099Local20.sceneWidgetPart002State0002.addIconAction(integerArgument1 ^ 4192, 12, rgbSpriteLocal21, stringLocal22);
            mixedSupport099Local23 = SceneWidget.mixedSupport099State0001;
            rgbSpriteLocal24 = AlphaWidgetContainer.rgbSpriteArrayState0010[2];
            stringLocal25 = ChatAndSpriteSupport.stringState0088;
            mixedSupport099Local23.sceneWidgetPart002State0002.addIconAction(4193, 13, rgbSpriteLocal24, stringLocal25);
          }
          mixedSupport099Local26 = SceneWidget.mixedSupport099State0001;
          integerLocal27 = sceneWidgetArgument2.integerState0892;
          integerLocal28 = sceneWidgetArgument2.integerState0886;
          integerLocal29 = sceneWidgetArgument2.integerState0896;
          integerLocal30 = sceneWidgetArgument2.integerState0915;
          mixedSupport099Local26.sceneWidgetPart002State0002.layoutPopupAtAnchor(integerLocal28, integerLocal27, 43, integerLocal30, integerLocal29);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "cg.A(" + integerArgument1 + ',' + (sceneWidgetArgument2 != null ? "{...}" : "null") + ',' + integerArgument3 + ')');
        }
    }

    public static void resetStaticState(int integerArgument1) {
        nodeDequeState0004 = null;
        if (integerArgument1 <= 123) {
          floatState0002 = 0.3723239600658417f;
        }
        stringState0086 = null;
    }

    final static void resetGuideBounceAnimation(boolean booleanArgument1) {
        MouseInput.integerState0929 = 8;
        TextLineMetrics.integerState0534 = 0;
        InterfaceGeometryAndChatSupport.integerState0264 = 0;
        if (!booleanArgument1) {
          integerState0112 = 78;
        }
        DelayedInboundPacket.integerState0065 = 8;
    }

    final static void drawLobbyTransitionOverlays(boolean booleanArgument1, int integerArgument2) {
        if (GuestPlayConfirmationForm.integerState0437 > 0 &&
          LobbyRoomRow.booleanState0202) {
          SoftwareRaster.darkenRectangleHalf(0, 0, SoftwareRaster.integerState0285, RichTextLayout.sceneWidgetState0021.integerState0886);
          TabbedPane.sceneWidgetState0115.drawWidgetInFullRaster(integerArgument2 ^ 1141039779, booleanArgument1);
        }
        if ((!(DelayedInboundPacket.integerState0064 <= 0) ||
          !(MatchOptionsAndSpecialTileArt.integerState0778 <= 0)) &&
          NanoFrameTimer.booleanState0028) {
          SoftwareRaster.darkenRectangleHalf(0, 0, SoftwareRaster.integerState0285, RichTextLayout.sceneWidgetState0021.integerState0886);
          LobbyMatchSetupSupport.sceneWidgetState0087.drawWidgetInFullRaster(1141039778, booleanArgument1);
        }
        if (integerArgument2 != 1) {
          floatState0002 = 1.5652884244918823f;
        }
    }

    final static void drawHalfSizeMaskedTile(int integerArgument1, int integerArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6, int integerArgument7) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3 = 0;
        int[] integerArrayLocal4 = EmailLoginCredentials.rgbSpriteArrayArrayArrayState0001[integerArgument1][integerArgument2][integerArgument3].integerArrayState0024;
        byte[] byteArrayLocal5 = AccountFormSupport.indexedSpriteArrayState0003[integerArgument3].byteArrayState0021;
        int[] integerArrayLocal6 = ArchiveIndex.rgbSpriteState0003.integerArrayState0024;
        int integerLocal7 = 0;
        int integerLocal8 = 0;
        for (integerLocal1 = 0; integerLocal1 < 18; integerLocal1++) {
          for (integerLocal2 = 0; integerLocal2 < 18; integerLocal2++) {
            integerLocal3 = 0;
            if (byteArrayLocal5[integerLocal7] != 0) {
              integerLocal3 = integerArrayLocal4[integerLocal7];
            }
            integerArrayLocal6[integerLocal8++] = integerLocal3;
            integerLocal7 += 2;
          }
          integerLocal7 += 36;
        }
        ArchiveIndex.rgbSpriteState0003.drawWithIntensity(integerArgument4 + integerArgument6, integerArgument5 + integerArgument7, 128);
        ArchiveIndex.rgbSpriteState0003.draw(integerArgument4, integerArgument5);
    }

    final static RgbSprite[] useFullSpriteBounds(byte byteArgument1, RgbSprite[] rgbSpriteArrayArgument2) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        RgbSprite rgbSpriteLocal3 = null;
        int integerLocal4 = 0;
        SceneWidget sceneWidgetLocal5 = null;
        RgbSprite[] stackRgbSpriteArrayLocal6 = null;
        RuntimeException stackRuntimeExceptionLocal7 = null;
        StringBuilder stackStringBuilderLocal8 = null;
        String stackStringLocal9 = null;
        RuntimeException caughtExceptionLocal10 = null;
        integerLocal4 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (byteArgument1 < 112) {
            sceneWidgetLocal5 = (SceneWidget) null;
            TileSpriteRenderer.openChatVisibilityContextMenu(-46, (SceneWidget) null, 53);
          }
          for (integerLocal1 = 0; rgbSpriteArrayArgument2.length > integerLocal1; integerLocal1++) {
            rgbSpriteLocal3 = rgbSpriteArrayArgument2[integerLocal1];
            rgbSpriteArrayArgument2[integerLocal1].integerState0256 = 0;
            rgbSpriteLocal3.integerState0259 = 0;
            rgbSpriteArrayArgument2[integerLocal1].integerState0254 = rgbSpriteArrayArgument2[integerLocal1].integerState0258;
            rgbSpriteArrayArgument2[integerLocal1].integerState0260 = rgbSpriteArrayArgument2[integerLocal1].integerState0255;
          }
          stackRgbSpriteArrayLocal6 = (RgbSprite[]) (rgbSpriteArrayArgument2);
          return stackRgbSpriteArrayLocal6;
        } catch (java.lang.RuntimeException caughtParameterLocal11) {
          caughtExceptionLocal10 = caughtParameterLocal11;
          runtimeExceptionLocal2 = caughtExceptionLocal10;
          stackRuntimeExceptionLocal7 = runtimeExceptionLocal2;
          stackStringBuilderLocal8 = new StringBuilder().append("cg.E(").append(byteArgument1).append(',');
          if (rgbSpriteArrayArgument2 == null) {
            stackStringLocal9 = "null";
          } else {
            stackStringLocal9 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal7), ((StringBuilder) (Object) stackStringBuilderLocal8).append(stackStringLocal9).append(')').toString());
        }
    }

    final static void drawProjectedTileQuad(RgbSprite rgbSpriteArgument1, IndexedSprite indexedSpriteArgument2, int integerArgument3, int integerArgument4, int integerArgument5, int integerArgument6, int integerArgument7, int integerArgument8, boolean booleanArgument9, boolean booleanArgument10, int integerArgument11, int integerArgument12) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3;
        int integerLocal4;
        int integerLocal5;
        int integerLocal6;
        int integerLocal7;
        int integerLocal8;
        int integerLocal9;
        int integerLocal10;
        int integerLocal11;
        int integerLocal12;
        int integerLocal13;
        int integerLocal14;
        int integerLocal15;
        int integerLocal16;
        int integerLocal17;
        int integerLocal18;
        int integerLocal19;
        int integerLocal20;
        int integerLocal21;
        integerLocal3 = rgbSpriteArgument1.integerState0254;
        integerLocal4 = rgbSpriteArgument1.integerState0260;
        integerLocal5 = integerArgument4 - integerArgument3;
        integerLocal6 = integerArgument3;
        if (integerLocal6 < SoftwareRaster.integerState0282) {
          integerLocal6 = SoftwareRaster.integerState0282;
        }
        integerLocal7 = integerArgument4;
        if (integerLocal7 > SoftwareRaster.integerState0281) {
          integerLocal7 = SoftwareRaster.integerState0281;
        }
        for (integerLocal1 = integerLocal6; integerLocal1 < integerLocal7; integerLocal1++) {
          integerLocal8 = (integerLocal3 * (integerLocal1 - integerArgument3) + (integerLocal5 >> 1)) / integerLocal5;
          if (integerLocal8 >= integerLocal3) {
            integerLocal8 = integerLocal3 - 1;
          }
          integerLocal9 = (integerLocal8 + integerArgument11) % integerLocal3;
          if (integerArgument12 >= 0) {
            integerLocal8 = integerArgument12;
          }
          integerLocal10 = integerArgument5 * integerLocal5 + (integerArgument6 - integerArgument5) * (integerLocal1 - integerArgument3) + (integerArgument6 - integerArgument5 >> 1);
          integerLocal11 = integerArgument7 * integerLocal5 + (integerArgument8 - integerArgument7) * (integerLocal1 - integerArgument3) + (integerArgument8 - integerArgument7 >> 1);
          integerLocal12 = integerLocal11 - integerLocal10;
          integerLocal13 = Bzip2State.floorDivideByPositiveDivisor(23841, integerLocal5, integerLocal10 + (integerLocal5 >> 1));
          if (integerLocal13 < SoftwareRaster.integerState0280) {
            integerLocal13 = SoftwareRaster.integerState0280;
          }
          integerLocal14 = Bzip2State.floorDivideByPositiveDivisor(23841, integerLocal5, integerLocal11 + (integerLocal5 >> 1));
          if (integerLocal14 > SoftwareRaster.integerState0283) {
            integerLocal14 = SoftwareRaster.integerState0283;
          }
          if (integerLocal14 > integerLocal13) {
            integerLocal15 = integerLocal4 * (integerLocal13 * integerLocal5 - integerLocal10) + (integerLocal12 >> 1);
            integerLocal16 = integerLocal4 * ((integerLocal14 - 1) * integerLocal5 - integerLocal10) + (integerLocal12 >> 1);
            if (integerLocal15 <= -integerLocal12) {
              integerLocal15 = -integerLocal12 + 1;
            }
            if (integerLocal15 >= integerLocal4 * integerLocal12) {
              integerLocal15 = integerLocal4 * integerLocal12 - 1;
            }
            if (integerLocal16 >= integerLocal4 * integerLocal12) {
              integerLocal16 = integerLocal4 * integerLocal12 - 1;
            }
            integerLocal17 = 0;
            if (integerLocal16 > integerLocal15) {
              integerLocal17 = (integerLocal16 - integerLocal15) / (integerLocal14 - integerLocal13 - 1);
            }
            integerLocal18 = integerLocal13 * SoftwareRaster.integerState0285 + integerLocal1;
            for (integerLocal2 = integerLocal13; integerLocal2 < integerLocal14; integerLocal2++) {
              integerLocal19 = integerLocal15 / integerLocal12;
              integerLocal20 = integerLocal19 * integerLocal3;
              integerLocal21 = rgbSpriteArgument1.integerArrayState0024[integerLocal20 + integerLocal9];
              if (integerLocal21 != 0 && (indexedSpriteArgument2 == null ||
                indexedSpriteArgument2.byteArrayState0021[integerLocal20 + integerLocal8] != 0)) {
                if (booleanArgument9) {
                  integerLocal21 = integerLocal21 >> 1 & 8355711;
                }
                if (booleanArgument10) {
                  integerLocal21 = integerLocal21 + (SoftwareRaster.integerArrayState0063[integerLocal18] >> 1 & 8355711);
                }
                SoftwareRaster.integerArrayState0063[integerLocal18] = integerLocal21;
              }
              integerLocal18 = integerLocal18 + SoftwareRaster.integerState0285;
              integerLocal15 = integerLocal15 + integerLocal17;
            }
          }
        }
    }

    final static void drawRootInterface(boolean booleanArgument1, int integerArgument2) {
        if (integerArgument2 < 89) {
          floatState0002 = 0.6883823275566101f;
        }
        RootInterfaceState.uiComponentPart016State0001.drawAllLayers(0, 0, (byte) -72);
    }

    final static RgbSprite buildMaskedTileSprite(int integerArgument1, int integerArgument2, int integerArgument3) {
        int integerLocal1 = 0;
        int integerLocal2 = 0;
        int integerLocal3 = 0;
        RgbSprite rgbSpriteLocal4 = new RgbSprite(36, 36);
        int[] integerArrayLocal5 = EmailLoginCredentials.rgbSpriteArrayArrayArrayState0001[integerArgument1][integerArgument2][integerArgument3].integerArrayState0024;
        byte[] byteArrayLocal6 = AccountFormSupport.indexedSpriteArrayState0003[integerArgument3].byteArrayState0021;
        int[] integerArrayLocal7 = rgbSpriteLocal4.integerArrayState0024;
        int integerLocal8 = 0;
        int integerLocal9 = 0;
        for (integerLocal1 = 0; integerLocal1 < 36; integerLocal1++) {
          for (integerLocal2 = 0; integerLocal2 < 36; integerLocal2++) {
            integerLocal3 = 0;
            if (byteArrayLocal6[integerLocal8] != 0) {
              integerLocal3 = integerArrayLocal5[integerLocal8];
            }
            integerArrayLocal7[integerLocal9++] = integerLocal3;
            integerLocal8++;
          }
        }
        return rgbSpriteLocal4;
    }

    final static Class resolveTypeDescriptor(String stringArgument1, byte byteArgument2) throws ClassNotFoundException {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        Class stackClassLocal3 = null;
        Class stackClassLocal4 = null;
        Class stackClassLocal5 = null;
        Class stackClassLocal6 = null;
        Class stackClassLocal7 = null;
        Class stackClassLocal8 = null;
        Class stackClassLocal9 = null;
        Class stackClassLocal10 = null;
        Class stackClassLocal11 = null;
        RuntimeException stackRuntimeExceptionLocal12 = null;
        StringBuilder stackStringBuilderLocal13 = null;
        String stackStringLocal14 = null;
        RuntimeException caughtExceptionLocal15 = null;
        try {
          if (stringArgument1.equals("B")) {
            stackClassLocal3 = Byte.TYPE;
            return stackClassLocal3;
          }
          if (stringArgument1.equals("I")) {
            stackClassLocal4 = Integer.TYPE;
            return stackClassLocal4;
          }
          if (stringArgument1.equals("S")) {
            stackClassLocal5 = Short.TYPE;
            return stackClassLocal5;
          }
          if (stringArgument1.equals("J")) {
            stackClassLocal6 = Long.TYPE;
            return stackClassLocal6;
          }
          if (stringArgument1.equals("Z")) {
            stackClassLocal7 = Boolean.TYPE;
            return stackClassLocal7;
          }
          if (stringArgument1.equals("F")) {
            stackClassLocal8 = Float.TYPE;
            return stackClassLocal8;
          }
          if (stringArgument1.equals("D")) {
            stackClassLocal9 = Double.TYPE;
            return stackClassLocal9;
          }
          if (stringArgument1.equals("C")) {
            stackClassLocal10 = Character.TYPE;
            return stackClassLocal10;
          }
          integerLocal1 = 85 / ((-49 - byteArgument2) / 43);
          stackClassLocal11 = Class.forName(stringArgument1);
          return stackClassLocal11;
        } catch (java.lang.RuntimeException caughtParameterLocal16) {
          caughtExceptionLocal15 = caughtParameterLocal16;
          runtimeExceptionLocal2 = caughtExceptionLocal15;
          stackRuntimeExceptionLocal12 = runtimeExceptionLocal2;
          stackStringBuilderLocal13 = new StringBuilder().append("cg.I(");
          if (stringArgument1 == null) {
            stackStringLocal14 = "null";
          } else {
            stackStringLocal14 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal12), ((StringBuilder) (Object) stackStringBuilderLocal13).append(stackStringLocal14).append(',').append(byteArgument2).append(')').toString());
        }
    }

    final static void sendLobbyJoinOrSpectateRequest(int integerArgument1, byte byteArgument2, int integerArgument3) {
        CipherPacketBuffer cipherPacketBufferLocal1 = SocketFactory.cipherPacketBufferState0002;
        if (byteArgument2 != -9) {
          nodeDequeState0004 = (NodeDeque) null;
        }
        cipherPacketBufferLocal1.writeCipheredByte(integerArgument3, -4);
        cipherPacketBufferLocal1.writeByte(true, 3);
        cipherPacketBufferLocal1.writeByte(true, 8);
        cipherPacketBufferLocal1.writeShort(-1, integerArgument1);
    }

    static {
        nodeDequeState0004 = new NodeDeque();
        stringState0086 = " Press 'ESC' to accept.";
    }
}
