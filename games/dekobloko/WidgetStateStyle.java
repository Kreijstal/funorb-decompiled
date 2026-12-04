/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetStateStyle {
    private int integerState0760;
    private int integerState0761;
    private int integerState0762;
    private boolean booleanState0180;
    RgbSprite[] rgbSpriteArrayState0027;
    static NodeDeque nodeDequeState0032;
    RgbSprite rgbSpriteState0057;
    private int integerState0763;
    static boolean booleanState0181;
    static DisplayNameSelectionPanel uiComponentPart005State0001;
    private int integerState0764;

    final WidgetStateStyle setFaintTextHorizontalOffset(int integerArgument1, int integerArgument2) {
        if (integerArgument1 != -1) {
          this.integerState0763 = 9;
        }
        this.integerState0760 = integerArgument2;
        return this;
    }

    final void copyStyleTo(WidgetStateStyle mixedSupport118Argument1, int integerArgument2) {
        try {
          mixedSupport118Argument1.rgbSpriteState0057 = this.rgbSpriteState0057;
          if (integerArgument2 != 1) {
            WidgetStateStyle mixedSupport118Local1 = (WidgetStateStyle) null;
            this.copyStyleTo((WidgetStateStyle) null, -53);
          }
          mixedSupport118Argument1.rgbSpriteArrayState0027 = this.rgbSpriteArrayState0027;
          mixedSupport118Argument1.integerState0760 = this.integerState0760;
          mixedSupport118Argument1.integerState0763 = this.integerState0763;
          mixedSupport118Argument1.integerState0761 = this.integerState0761;
          mixedSupport118Argument1.integerState0764 = this.integerState0764;
          mixedSupport118Argument1.integerState0762 = this.integerState0762;
          mixedSupport118Argument1.booleanState0180 = this.booleanState0180;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "sn.M(" + (mixedSupport118Argument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ')');
        }
    }

    final void drawWidgetStyleLayer(int integerArgument1, UiComponent uiComponentArgument2, int integerArgument3, StatefulWidgetPainter mixedSupport009Argument4, int integerArgument5) {
        BitmapFont stackBitmapFontLocal1 = null;
        String stackStringLocal2 = null;
        int stackIntegerLocal3 = 0;
        int stackIntegerLocal4 = 0;
        int stackIntegerLocal5 = 0;
        int stackIntegerLocal6;
        int stackIntegerLocal7;
        int stackIntegerLocal8;
        int stackIntegerLocal9;
        int stackIntegerLocal10;
        int stackIntegerLocal11;
        RuntimeException stackRuntimeExceptionLocal12 = null;
        StringBuilder stackStringBuilderLocal13 = null;
        String stackStringLocal14 = null;
        StringBuilder stackStringBuilderLocal15 = null;
        String stackStringLocal16 = null;
        RuntimeException caughtExceptionLocal17 = null;
        int integerLocal18 = 0;
        String stringLocal19 = null;
        RuntimeException runtimeExceptionLocal20 = null;
        int integerLocal21 = 0;
        RgbSprite[] rgbSpriteArrayLocal22 = null;
        try {
          GameplayControls.drawNineSliceSprites(uiComponentArgument2.integerState0108, (byte) 50, this.rgbSpriteArrayState0027, uiComponentArgument2.integerState0107, integerArgument5 + uiComponentArgument2.integerState0104, integerArgument3 + uiComponentArgument2.integerState0110);
          if (integerArgument1 != -2) {
            rgbSpriteArrayLocal22 = (RgbSprite[]) null;
            this.setFrameSprites(-28, (RgbSprite[]) null);
          }
          if (null != this.rgbSpriteState0057) {
            integerLocal18 = this.integerState0760 + uiComponentArgument2.integerState0110 + integerArgument3;
            integerLocal21 = integerArgument5 + (uiComponentArgument2.integerState0104 + this.integerState0764);
            if (mixedSupport009Argument4.integerState0009 == 1) {
              integerLocal18 = integerLocal18 + (-this.rgbSpriteState0057.integerState0254 + uiComponentArgument2.integerState0107) / 2;
            }
            if (1 == mixedSupport009Argument4.integerState0004) {
              integerLocal21 = integerLocal21 + (-this.rgbSpriteState0057.integerState0260 + uiComponentArgument2.integerState0108) / 2;
            }
            if (mixedSupport009Argument4.integerState0009 == 2) {
              integerLocal18 = integerLocal18 + (uiComponentArgument2.integerState0107 - this.rgbSpriteState0057.integerState0254);
            }
            if (mixedSupport009Argument4.integerState0004 == 2) {
              integerLocal21 = integerLocal21 + (-this.rgbSpriteState0057.integerState0260 + uiComponentArgument2.integerState0108);
            }
            this.rgbSpriteState0057.draw(integerLocal18, integerLocal21);
          }
          stringLocal19 = mixedSupport009Argument4.resolveDisplayText(uiComponentArgument2, (byte) -116);
          if (stringLocal19 != null &&
            mixedSupport009Argument4.bitmapFontState0001 != null &&
            this.integerState0761 >= 0) {
            stackBitmapFontLocal1 = mixedSupport009Argument4.bitmapFontState0001;
            stackStringLocal2 = stringLocal19;
            if (this.integerState0760 == -2147483648) {
              stackIntegerLocal3 = 0;
            } else {
              stackIntegerLocal3 = this.integerState0760;
            }
            stackIntegerLocal4 = stackIntegerLocal3 + (uiComponentArgument2.integerState0110 + integerArgument3) + mixedSupport009Argument4.integerState0008;
            if (this.integerState0764 == -2147483648) {
              stackIntegerLocal5 = 0;
            } else {
              stackIntegerLocal5 = this.integerState0764;
            }
            stackIntegerLocal6 = stackIntegerLocal5 + (mixedSupport009Argument4.integerState0003 + (uiComponentArgument2.integerState0104 + integerArgument5));
            stackIntegerLocal7 = uiComponentArgument2.integerState0107 - mixedSupport009Argument4.integerState0008 - mixedSupport009Argument4.integerState0001;
            stackIntegerLocal8 = -mixedSupport009Argument4.integerState0003 + (uiComponentArgument2.integerState0108 - mixedSupport009Argument4.integerState0010);
            stackIntegerLocal9 = this.integerState0761;
            stackIntegerLocal10 = this.integerState0762;
            if (this.integerState0763 != -2147483648) {
              stackIntegerLocal11 = this.integerState0763;
            } else {
              stackIntegerLocal11 = 256;
            }
            ((BitmapFont) (Object) stackBitmapFontLocal1).drawParagraphAlpha(stackStringLocal2, stackIntegerLocal4, stackIntegerLocal6, stackIntegerLocal7, stackIntegerLocal8, stackIntegerLocal9, stackIntegerLocal10, stackIntegerLocal11, mixedSupport009Argument4.integerState0009, mixedSupport009Argument4.integerState0004, mixedSupport009Argument4.integerState0006);
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal23) {
          caughtExceptionLocal17 = caughtParameterLocal23;
          runtimeExceptionLocal20 = caughtExceptionLocal17;
          stackRuntimeExceptionLocal12 = runtimeExceptionLocal20;
          stackStringBuilderLocal13 = new StringBuilder().append("sn.L(").append(integerArgument1).append(',');
          if (uiComponentArgument2 == null) {
            stackStringLocal14 = "null";
          } else {
            stackStringLocal14 = "{...}";
          }
          stackStringBuilderLocal15 = ((StringBuilder) (Object) stackStringBuilderLocal13).append(stackStringLocal14).append(',').append(integerArgument3).append(',');
          if (mixedSupport009Argument4 == null) {
            stackStringLocal16 = "null";
          } else {
            stackStringLocal16 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal12), ((StringBuilder) (Object) stackStringBuilderLocal15).append(stackStringLocal16).append(',').append(integerArgument5).append(')').toString());
        }
    }

    final WidgetStateStyle setVerticalContentOffset(int integerArgument1, int integerArgument2) {
        this.integerState0764 = integerArgument1;
        if (integerArgument2 != -2147483648) {
          nodeDequeState0032 = (NodeDeque) null;
        }
        return this;
    }

    final static void writeAbuseReport(long longArgument1, int integerArgument2, String stringArgument3, int integerArgument4, boolean booleanArgument5, int integerArgument6) {
        int integerLocal1 = 0;
        try {
          SocketFactory.cipherPacketBufferState0002.writeCipheredByte(integerArgument2, -4);
          SocketFactory.cipherPacketBufferState0002.position = SocketFactory.cipherPacketBufferState0002.position + 1;
          if (integerArgument4 <= 34) {
            nodeDequeState0032 = (NodeDeque) null;
          }
          integerLocal1 = SocketFactory.cipherPacketBufferState0002.position;
          SocketFactory.cipherPacketBufferState0002.writeLong(longArgument1, (byte) 0);
          SocketFactory.cipherPacketBufferState0002.writeNullTerminatedString(0, stringArgument3);
          SocketFactory.cipherPacketBufferState0002.writeByte(true, integerArgument6);
          SocketFactory.cipherPacketBufferState0002.writeByte(true, booleanArgument5 ? 1 : 0);
          SocketFactory.cipherPacketBufferState0002.writeLengthByte(-integerLocal1 + SocketFactory.cipherPacketBufferState0002.position, true);
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "sn.K(" + longArgument1 + ',' + integerArgument2 + ',' + (stringArgument3 != null ? "{...}" : "null") + ',' + integerArgument4 + ',' + booleanArgument5 + ',' + integerArgument6 + ')');
        }
    }

    final static void resetArchiveConnectionFailureState(byte byteArgument1) {
        AccountValidationRequest.networkSupport003State0003.integerState0132 = 0;
        AccountValidationRequest.networkSupport003State0003.integerState0131 = 0;
        int integerLocal1 = -59 % ((-49 - byteArgument1) / 38);
    }

    final WidgetStateStyle setTextShadowColor(int integerArgument1, int integerArgument2) {
        this.integerState0762 = integerArgument2;
        if (integerArgument1 >= -76) {
          return (WidgetStateStyle) null;
        }
        return this;
    }

    final void resetAppearance(byte byteArgument1) {
        this.integerState0761 = 0;
        this.integerState0763 = 256;
        this.rgbSpriteState0057 = null;
        if (byteArgument1 <= 66) {
          return;
        }
        this.integerState0762 = -1;
        this.integerState0760 = 0;
        this.rgbSpriteArrayState0027 = null;
        this.integerState0764 = 0;
    }

    final static int pollGameLoginRequest(String stringArgument1, boolean booleanArgument2, String stringArgument3, byte byteArgument4, int integerArgument5, boolean booleanArgument6) {
        try {
          int stackIntegerLocal1 = 0;
          int stackIntegerLocal2 = 0;
          int stackIntegerLocal3 = 0;
          boolean stackBooleanLocal4 = false;
          boolean stackBooleanLocal5 = false;
          boolean stackBooleanLocal6 = false;
          boolean stackBooleanLocal7 = false;
          int stackIntegerLocal8 = 0;
          int stackIntegerLocal9 = 0;
          int stackIntegerLocal10 = 0;
          int stackIntegerLocal11 = 0;
          int stackIntegerLocal12 = 0;
          RuntimeException stackRuntimeExceptionLocal13 = null;
          StringBuilder stackStringBuilderLocal14 = null;
          String stackStringLocal15 = null;
          StringBuilder stackStringBuilderLocal16 = null;
          String stackStringLocal17 = null;
          Throwable caughtExceptionLocal18 = null;
          int integerLocal19 = 0;
          String stringLocal20 = null;
          RuntimeException runtimeExceptionLocal21 = null;
          int integerLocal22 = 0;
          int integerLocal23 = 0;
          Throwable throwableLocal24 = null;
          int integerLocal25 = 0;
          String stringLocal26 = null;
          CharSequence charSequenceLocal27 = null;
          int integerLocal28;
          int integerLocal29;
          int integerLocal30;
          integerLocal25 = DekoBlokoClient.obfuscationControl ? 1 : 0;
          try {
            if (GameSession.bufferedSocketState0002 == null &&
              !GrowableIntArray.pollGameSocketConnection(booleanArgument6, byteArgument4 - 129)) {
              stackIntegerLocal1 = -1;
              return stackIntegerLocal1;
            }
            if (DebouncedFieldValidator.mixedSupport132State0001 == StandardContentDialog.mixedSupport132State0009) {
              if (booleanArgument6) {
                stringLocal26 = (String) null;
                LobbyContactRow.mixedSupport043State0001 = LevelProgressStateRequest.createLoginCredentialPayload(GameAssets.longState0046, stringArgument3, false, (String) null, 0);
              } else {
                LobbyContactRow.mixedSupport043State0001 = MouseWheelInput.createLoginPayloadForIdentifier(false, stringArgument3, stringArgument1, 9507);
              }
              SocketFactory.cipherPacketBufferState0002.position = 0;
              SocketFactory.cipherPacketBufferState0002.writeByte(true, 14);
              SocketFactory.cipherPacketBufferState0002.writeByte(true, LobbyContactRow.mixedSupport043State0001.getLoginCredentialKind(byteArgument4 ^ 37).integerState0261);
              AccountCreationResultPanel.flushOutgoingClientPackets(4792, -1);
              StandardContentDialog.mixedSupport132State0009 = SoftwareFramebuffer.mixedSupport132State0011;
            }
            if (StandardContentDialog.mixedSupport132State0009 == SoftwareFramebuffer.mixedSupport132State0011 &&
              LobbyPacketAndAccountSupport.readAvailablePacketBytes(25973, 1)) {
              integerLocal19 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -85);
              if (integerLocal19 != 0) {
                HashNode.integerState0070 = integerLocal19;
                StandardContentDialog.mixedSupport132State0009 = HashNode.mixedSupport132State0002;
                QuickChatPhraseArchive.integerState0759 = -1;
              } else {
                StandardContentDialog.mixedSupport132State0009 = DiscardPromptAndLobbyOptions.mixedSupport132State0004;
              }
              LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
            }
            if (byteArgument4 != 55) {
              stackIntegerLocal2 = -94;
              return stackIntegerLocal2;
            }
            if (DiscardPromptAndLobbyOptions.mixedSupport132State0004 == StandardContentDialog.mixedSupport132State0009 &&
              LobbyPacketAndAccountSupport.readAvailablePacketBytes(25973, 8)) {
              Sprite.longState0027 = LabeledWidgetContainer.cipherPacketBufferState0001.readLong((byte) -108);
              LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
              PlayerNameAvailabilityValidator.buildLoginRequest(booleanArgument6, LobbyContactRow.mixedSupport043State0001, integerArgument5, (byte) 127, booleanArgument2);
              StandardContentDialog.mixedSupport132State0009 = MusicTrackPlayback.mixedSupport132State0007;
            }
            boolean frameRemainderLocal31 = true;
            if (StandardContentDialog.mixedSupport132State0009 == MusicTrackPlayback.mixedSupport132State0007 &&
              LobbyPacketAndAccountSupport.readAvailablePacketBytes(25973, 1)) {
              integerLocal28 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -46);
              PopupLayoutAndChatInputSupport.stringState0594 = null;
              HashNode.integerState0070 = integerLocal28;
              LabeledWidgetContainer.cipherPacketBufferState0001.position = 0;
              if (integerLocal28 != 0 &&
                integerLocal28 != 1) {
                if (8 != integerLocal28) {
                  QuickChatPhraseArchive.integerState0759 = -1;
                  StandardContentDialog.mixedSupport132State0009 = HashNode.mixedSupport132State0002;
                  frameRemainderLocal31 = false;
                }
                else {
                  NodeHashTable.closeGameSocket(byteArgument4 + 22);
                  VerticalScrollbar.booleanState0083 = false;
                  stackIntegerLocal3 = integerLocal28;
                  return stackIntegerLocal3;
                }
              }
              if (frameRemainderLocal31) {
                QuickChatPhraseArchive.integerState0759 = -1;
                StandardContentDialog.mixedSupport132State0009 = ArchiveProvider.mixedSupport132State0008;
              }
            }
            if (StandardContentDialog.mixedSupport132State0009 == ArchiveProvider.mixedSupport132State0008 &&
              MenuEffectsAndRankingRequests.pollInboundPacketPayload((byte) -62)) {
              GameAssets.longState0046 = LabeledWidgetContainer.cipherPacketBufferState0001.readLong((byte) -108);
              HuffmanCodec.stringState0288 = stringArgument3;
              PasswordValidator.integerState0776 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -76);
              ContactListState.integerState0123 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -113);
              Framebuffer.integerState0192 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedShort(3);
              stringLocal20 = LabeledWidgetContainer.cipherPacketBufferState0001.readNullableString(-16829);
              integerLocal22 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -93);
              if ((integerLocal22 & 1) != 0) {
                MarkerSliderPainter.storeClientRandomSeed((byte) 64);
              }
              if (!booleanArgument6) {
                stackBooleanLocal4 = (0 != (8 & integerLocal22));
                RasterStateSnapshot.booleanState0221 = stackBooleanLocal4;
                stackBooleanLocal5 = ((4 & integerLocal22) != 0);
                LinkWidgetPainter.booleanState0132 = stackBooleanLocal5;
                stackBooleanLocal6 = ((integerLocal22 & 2) != 0);
                PacketBuffer.booleanState0228 = stackBooleanLocal6;
                if (RasterStateSnapshot.booleanState0221) {
                  PacketBuffer.booleanState0228 = true;
                }
              }
              stackBooleanLocal7 = (0 != (16 & integerLocal22));
              AccountFormSupport.booleanState0057 = stackBooleanLocal7;
              if (ChatAndSpriteSupport.booleanState0021) {
                LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -25);
                LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -71);
                LabeledWidgetContainer.cipherPacketBufferState0001.readInt(byteArgument4 ^ 7606);
                ByteArrayPoolSupport.integerState0810 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedShort(3);
                DialWidget.byteArrayState0002 = new byte[ByteArrayPoolSupport.integerState0810];
                for (integerLocal23 = 0; integerLocal23 < ByteArrayPoolSupport.integerState0810; integerLocal23++) {
                  DialWidget.byteArrayState0002[integerLocal23] = LabeledWidgetContainer.cipherPacketBufferState0001.readByte((byte) -99);
                }
              }
              AppletSessionCookie.stringState0372 = LabeledWidgetContainer.cipherPacketBufferState0001.readNullTerminatedString((byte) -38);
              charSequenceLocal27 = (CharSequence) ((Object) AppletSessionCookie.stringState0372);
              LocalPlayerAndMenuState.stringState0212 = ComponentContainer.normalizeAccountName(charSequenceLocal27, (byte) 2);
              LobbyAssetsAndLogoEffects.integerState0052 = LabeledWidgetContainer.cipherPacketBufferState0001.readUnsignedByte((byte) -49);
              StandardContentDialog.mixedSupport132State0009 = SoftwareFramebuffer.mixedSupport132State0012;
              if (LobbyContactRow.mixedSupport043State0001.getLoginCredentialKind(18) != StartupArchiveLoadStep.mixedSupport048State0002) {
                if (LobbyContactRow.mixedSupport043State0001.getLoginCredentialKind(18) == MusicTrack.mixedSupport048State0003) {
                  SoundAndChatReportSupport.mixedSupport061State0002.rememberLoginMethod(-117, DraggableWidgetContainer.getActiveApplet(25144));
                }
              } else {
                RootInterfaceState.mixedSupport061State0001.rememberLoginMethod(-69, DraggableWidgetContainer.getActiveApplet(byteArgument4 ^ 25103));
              }
              VerticalScrollbar.booleanState0083 = false;
              if (stringLocal20 != null) {
                DefaultTextWidgetRenderer.writeAppletSettingsCookie(stringLocal20, false, DraggableWidgetContainer.getActiveApplet(25144));
              }
              if (Framebuffer.integerState0192 <= 0 &&
                !LinkWidgetPainter.booleanState0132) {
                try {
                  JavaScriptBridge.callWithoutArguments(true, "unzap", DraggableWidgetContainer.getActiveApplet(25144));
                } catch (java.lang.Throwable caughtParameterLocal32) {
                  caughtExceptionLocal18 = caughtParameterLocal32;
                  throwableLocal24 = caughtExceptionLocal18;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments("zap", -14541, DraggableWidgetContainer.getActiveApplet(25144), new Object[]{TextLayout.decodeBase37DisplayName(0, GameAssets.longState0046)});
                } catch (java.lang.Throwable caughtParameterLocal33) {
                  caughtExceptionLocal18 = caughtParameterLocal33;
                  throwableLocal24 = caughtExceptionLocal18;
                }
              }
              if (Framebuffer.integerState0192 > 0) {
                UiComponent.booleanState0017 = true;
              }
              SocketFactory.cipherPacketBufferState0002.setCipherSeed(ChatHistoryAndReportState.integerArrayState0179, (byte) 63);
              for (integerLocal30 = 0; integerLocal30 < 4; integerLocal30++) {
                ChatHistoryAndReportState.integerArrayState0179[integerLocal30] = ChatHistoryAndReportState.integerArrayState0179[integerLocal30] + 50;
              }
              LabeledWidgetContainer.cipherPacketBufferState0001.setCipherSeed(ChatHistoryAndReportState.integerArrayState0179, (byte) 123);
              stackIntegerLocal8 = HashNode.integerState0070;
              return stackIntegerLocal8;
            }
            if (StandardContentDialog.mixedSupport132State0009 == HashNode.mixedSupport132State0002 &&
              MenuEffectsAndRankingRequests.pollInboundPacketPayload((byte) 122)) {
              NodeHashTable.closeGameSocket(119);
              if (HashNode.integerState0070 == 7 &&
                !VerticalScrollbar.booleanState0083) {
                VerticalScrollbar.booleanState0083 = true;
                stackIntegerLocal9 = -1;
                return stackIntegerLocal9;
              }
              if (HashNode.integerState0070 == 7) {
                HashNode.integerState0070 = 3;
              }
              EditableTextField.stringState0483 = LabeledWidgetContainer.cipherPacketBufferState0001.readNullTerminatedString((byte) -38);
              VerticalScrollbar.booleanState0083 = false;
              stackIntegerLocal10 = HashNode.integerState0070;
              return stackIntegerLocal10;
            }
            if (GameSession.bufferedSocketState0002 == null) {
              if (VerticalScrollbar.booleanState0083) {
                if (PlayerMenuAndTooltipSupport.getMillisSinceLastNetworkRead(-1) <= 30000L) {
                  EditableTextField.stringState0483 = MatchingFieldValidator.stringState0470;
                } else {
                  EditableTextField.stringState0483 = SectorCacheStore.stringState0311;
                }
                VerticalScrollbar.booleanState0083 = false;
                stackIntegerLocal11 = 3;
                return stackIntegerLocal11;
              }
              integerLocal29 = StartupScreenshotAndLobbySupport.integerState0270;
              StartupScreenshotAndLobbySupport.integerState0270 = AlphaWidgetContainer.integerState0189;
              VerticalScrollbar.booleanState0083 = true;
              AlphaWidgetContainer.integerState0189 = integerLocal29;
            }
            stackIntegerLocal12 = -1;
            return stackIntegerLocal12;
          } catch (java.lang.RuntimeException caughtParameterLocal34) {
            caughtExceptionLocal18 = caughtParameterLocal34;
            runtimeExceptionLocal21 = (RuntimeException) (Object) caughtExceptionLocal18;
            stackRuntimeExceptionLocal13 = runtimeExceptionLocal21;
            stackStringBuilderLocal14 = new StringBuilder().append("sn.G(");
            if (stringArgument1 == null) {
              stackStringLocal15 = "null";
            } else {
              stackStringLocal15 = "{...}";
            }
            stackStringBuilderLocal16 = ((StringBuilder) (Object) stackStringBuilderLocal14).append(stackStringLocal15).append(',').append(booleanArgument2).append(',');
            if (stringArgument3 == null) {
              stackStringLocal17 = "null";
            } else {
              stackStringLocal17 = "{...}";
            }
            throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal13), ((StringBuilder) (Object) stackStringBuilderLocal16).append(stackStringLocal17).append(',').append(byteArgument4).append(',').append(integerArgument5).append(',').append(booleanArgument6).append(')').toString());
          }
        } catch (RuntimeException | Error uncheckedExceptionLocal35) {
          throw uncheckedExceptionLocal35;
        } catch (Throwable checkedExceptionLocal36) {
          throw new RuntimeException(checkedExceptionLocal36);
        }
    }

    final WidgetStateStyle setTextColor(int integerArgument1, byte byteArgument2) {
        this.integerState0761 = integerArgument1;
        if (byteArgument2 != 106) {
          return (WidgetStateStyle) null;
        }
        return this;
    }

    final void applyStyleOverrides(WidgetStateStyle mixedSupport118Argument1, StatefulWidgetPainter mixedSupport009Argument2, int integerArgument3, int integerArgument4, int integerArgument5, UiComponent uiComponentArgument6) {
        RuntimeException stackRuntimeExceptionLocal1 = null;
        StringBuilder stackStringBuilderLocal2 = null;
        String stackStringLocal3 = null;
        StringBuilder stackStringBuilderLocal4 = null;
        String stackStringLocal5 = null;
        StringBuilder stackStringBuilderLocal6 = null;
        String stackStringLocal7 = null;
        RuntimeException caughtExceptionLocal8 = null;
        RuntimeException runtimeExceptionLocal9 = null;
        UiComponent uiComponentLocal10 = null;
        try {
          if (this.booleanState0180) {
            mixedSupport118Argument1.drawWidgetStyleLayer(-2, uiComponentArgument6, integerArgument5, mixedSupport009Argument2, integerArgument4);
            mixedSupport118Argument1.resetAppearance((byte) 76);
          }
          if (-2147483648 != this.integerState0764) {
            mixedSupport118Argument1.integerState0764 = this.integerState0764;
          }
          if (this.integerState0760 != -2147483648) {
            mixedSupport118Argument1.integerState0760 = this.integerState0760;
          }
          if (integerArgument3 <= 121) {
            uiComponentLocal10 = (UiComponent) null;
            this.applyStyleOverrides((WidgetStateStyle) null, (StatefulWidgetPainter) null, 121, -77, -29, (UiComponent) null);
          }
          if (this.integerState0763 != -2147483648) {
            mixedSupport118Argument1.integerState0763 = this.integerState0763;
          }
          if (this.integerState0761 >= -1) {
            mixedSupport118Argument1.integerState0761 = this.integerState0761;
          }
          if (-1 <= this.integerState0762) {
            mixedSupport118Argument1.integerState0762 = this.integerState0762;
          }
          if (this.rgbSpriteState0057 != null) {
            mixedSupport118Argument1.rgbSpriteState0057 = this.rgbSpriteState0057;
          }
          if (null != this.rgbSpriteArrayState0027) {
            mixedSupport118Argument1.rgbSpriteArrayState0027 = this.rgbSpriteArrayState0027;
          }
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal11) {
          caughtExceptionLocal8 = caughtParameterLocal11;
          runtimeExceptionLocal9 = caughtExceptionLocal8;
          stackRuntimeExceptionLocal1 = runtimeExceptionLocal9;
          stackStringBuilderLocal2 = new StringBuilder().append("sn.J(");
          if (mixedSupport118Argument1 == null) {
            stackStringLocal3 = "null";
          } else {
            stackStringLocal3 = "{...}";
          }
          stackStringBuilderLocal4 = ((StringBuilder) (Object) stackStringBuilderLocal2).append(stackStringLocal3).append(',');
          if (mixedSupport009Argument2 == null) {
            stackStringLocal5 = "null";
          } else {
            stackStringLocal5 = "{...}";
          }
          stackStringBuilderLocal6 = ((StringBuilder) (Object) stackStringBuilderLocal4).append(stackStringLocal5).append(',').append(integerArgument3).append(',').append(integerArgument4).append(',').append(integerArgument5).append(',');
          if (uiComponentArgument6 == null) {
            stackStringLocal7 = "null";
          } else {
            stackStringLocal7 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal1), ((StringBuilder) (Object) stackStringBuilderLocal6).append(stackStringLocal7).append(')').toString());
        }
    }

    final WidgetStateStyle setFrameSprites(int integerArgument1, RgbSprite[] rgbSpriteArrayArgument2) {
        int integerLocal1 = 0;
        RuntimeException runtimeExceptionLocal2 = null;
        RuntimeException stackRuntimeExceptionLocal3 = null;
        StringBuilder stackStringBuilderLocal4 = null;
        String stackStringLocal5 = null;
        RuntimeException caughtExceptionLocal6 = null;
        try {
          this.rgbSpriteArrayState0027 = rgbSpriteArrayArgument2;
          integerLocal1 = -21 % ((45 - integerArgument1) / 52);
          return this;
        } catch (java.lang.RuntimeException caughtParameterLocal7) {
          caughtExceptionLocal6 = caughtParameterLocal7;
          runtimeExceptionLocal2 = caughtExceptionLocal6;
          stackRuntimeExceptionLocal3 = runtimeExceptionLocal2;
          stackStringBuilderLocal4 = new StringBuilder().append("sn.B(").append(integerArgument1).append(',');
          if (rgbSpriteArrayArgument2 == null) {
            stackStringLocal5 = "null";
          } else {
            stackStringLocal5 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal3), ((StringBuilder) (Object) stackStringBuilderLocal4).append(stackStringLocal5).append(')').toString());
        }
    }

    final static void exitFullscreen(boolean booleanArgument1) {
        if (MultiplayerRankingTable.fullscreenCanvasState0001 == null) {
          return;
        }
        LobbyPlayerRow.detachCanvasKeyboardMouseAndWheelInput(booleanArgument1, MultiplayerRankingTable.fullscreenCanvasState0001);
        MultiplayerRankingTable.fullscreenCanvasState0001.exitFullscreen(GzipDecompressor.platformServiceState0003, 115);
        MultiplayerRankingTable.fullscreenCanvasState0001 = null;
        if (null != AccountAndLobbyLabels.displayModeControllerState0001) {
          AccountAndLobbyLabels.displayModeControllerState0001.restorePreviousSize((byte) -110);
        }
        AchievementsAndQuickChatState.canvasState0001.requestFocus();
    }

    WidgetStateStyle() {
        this.integerState0760 = -2147483648;
        this.integerState0762 = -2;
        this.rgbSpriteArrayState0027 = null;
        this.booleanState0180 = false;
        this.integerState0763 = -2147483648;
        this.rgbSpriteState0057 = null;
        this.integerState0761 = -2;
        this.integerState0764 = -2147483648;
    }

    final WidgetStateStyle setPaintBeforeApplying(int integerArgument1, boolean booleanArgument2) {
        if (integerArgument1 != -16598) {
          this.booleanState0180 = true;
        }
        this.booleanState0180 = booleanArgument2 ? true : false;
        return this;
    }

    public static void clearStaticReferences(byte byteArgument1) {
        uiComponentPart005State0001 = null;
        int integerLocal1 = -72 % ((byteArgument1 - 30) / 37);
        nodeDequeState0032 = null;
    }

    static {
        nodeDequeState0032 = new NodeDeque();
    }
}
