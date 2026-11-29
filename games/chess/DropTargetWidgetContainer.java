/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DropTargetWidgetContainer extends SingleChildWidgetContainer {
    static LobbyWidget field_N;
    static int field_S;
    static long field_U;
    static int field_R;
    static AccountRequestState field_T;
    static ModalDialogHost field_V;
    static int field_O;
    static String field_Q;
    static boolean field_P;

    public static void clearLoginAndDialogReferences(int param0) {
        field_V = null;
        field_Q = null;
        field_T = null;
        field_N = null;
        if (param0 != 5849) {
          String var2 = (String) null;
          DropTargetWidgetContainer.pollGameLoginRequest(-34, true, (String) null, (String) null, (byte) -54, true);
        }
    }

    final void pointerReleased(int param0, UiWidget param1, int param2, int param3, int param4, int param5) {
        DraggableWidgetContainer var7 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        try {
          super.pointerReleased(param0, param1, param2, param3, param4 ^ param4, param5);
          var7 = AwtRasterBuffer.field_a;
          if (var7 != null &&
            this.containsPointer(param0, param5, param2, (byte) -117, param3)) {
            if (this.field_p instanceof WidgetDropListener) {
              ((WidgetDropListener) (this.field_p)).widgetDropped(var7, -10925, this);
              AwtRasterBuffer.field_a = null;
              return;
            }
            if (var7.field_p instanceof WidgetDropListener) {
              ((WidgetDropListener) (var7.field_p)).widgetDropped(var7, -10925, this);
              AwtRasterBuffer.field_a = null;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_9_0 = var7_ref;
          stackIn_9_1 = new StringBuilder().append("ji.VA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static String formatNamedArchiveGroupProgress(String param0, String param1, String param2, ResourceArchive param3, byte param4) {
        RuntimeException var5 = null;
        String var6 = null;
        String stackIn_5_0 = null;
        String stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4 < 15) {
            var6 = (String) null;
            DropTargetWidgetContainer.pollGameLoginRequest(74, true, (String) null, (String) null, (byte) 108, true);
          }
          if (!param3.ensureIndexLoaded((byte) 125)) {
            stackIn_5_0 = (String) (param0);
            return stackIn_5_0;
          }
          stackIn_7_0 = param2 + " - " + param3.getGroupLoadPercentByName(param1, 0) + "%";
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_10_0 = var5;
          stackIn_10_1 = new StringBuilder().append("ji.SA(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param4).append(')').toString());
        }
    }

    final static int pollGameLoginRequest(int param0, boolean param1, String param2, String param3, byte param4, boolean param5) {
        try {
          int stackIn_6_0 = 0;
          int stackIn_31_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          boolean stackIn_49_0 = false;
          boolean stackIn_55_0 = false;
          int stackIn_82_0 = 0;
          int stackIn_93_0 = 0;
          int stackIn_95_0 = 0;
          int stackIn_104_0 = 0;
          int stackIn_106_0 = 0;
          RuntimeException stackIn_109_0 = null;
          StringBuilder stackIn_109_1 = null;
          String stackIn_110_2 = null;
          StringBuilder stackIn_112_1 = null;
          String stackIn_113_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          RuntimeException var6 = null;
          int var7 = 0;
          String var7_ref_String = null;
          int var8 = 0;
          int var9 = 0;
          Throwable var9_ref_Throwable = null;
          int var10 = 0;
          String var11 = null;
          CharSequence var12 = null;
          int var7Lifetime1;
          int var7Lifetime2;
          int var9Lifetime1;
          var10 = Chess.field_G;
          try {
            var6_int = -87 % ((20 - param4) / 61);
            if (null == ArchiveIndex.field_a &&
              !SectorCacheStore.pollLobbySocketConnection((byte) 68, param1)) {
              stackIn_6_0 = -1;
              return stackIn_6_0;
            }
            if (ConnectionStageAndAccountUiSupport.field_f == LobbyRosterAndInterfaceSupport.field_h) {
              if (!param1) {
                ModalDialog.field_K = BitPacketBuffer.createLoginRequest(false, param2, param3, true);
              } else {
                var11 = (String) null;
                ModalDialog.field_K = DualLinkNode.createLoginCredentials(false, param2, (byte) 118, (String) null, MarkerSliderRenderer.field_i);
              }
              EditableTextField.field_U.position = 0;
              EditableTextField.field_U.writeByte(14, (byte) 61);
              EditableTextField.field_U.writeByte(ModalDialog.field_K.getCredentialType((byte) 70).field_c, (byte) -73);
              LobbyOutputAndQuickChatSupport.flushLobbyPackets(-1, (byte) 83);
              ConnectionStageAndAccountUiSupport.field_f = StripedProgressWidget.field_J;
            }
            if (StripedProgressWidget.field_J == ConnectionStageAndAccountUiSupport.field_f &&
              GameConnectionStage.readIncomingBytes(5, 1)) {
              var7 = GameConnectionStage.field_h.readUnsignedByte(-89);
              GameConnectionStage.field_h.position = 0;
              if (0 == var7) {
                ConnectionStageAndAccountUiSupport.field_f = WidgetThemeAndTooltipStyle.field_d;
              } else {
                ConnectionStageAndAccountUiSupport.field_f = MusicPatchNode.field_m;
                HorizontalSpriteSlider.field_B = var7;
                StandardContentDialog.field_sb = -1;
              }
            }
            if (ConnectionStageAndAccountUiSupport.field_f == WidgetThemeAndTooltipStyle.field_d &&
              GameConnectionStage.readIncomingBytes(120, 8)) {
              MarkerSliderRenderer.field_h = GameConnectionStage.field_h.readLong((byte) 116);
              GameConnectionStage.field_h.position = 0;
              GzipInflater.writeGameLoginHandshake(param5, -27359, param1, param0, ModalDialog.field_K);
              ConnectionStageAndAccountUiSupport.field_f = MusicPatchEnvelope.field_j;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ConnectionStageAndAccountUiSupport.field_f == MusicPatchEnvelope.field_j &&
              GameConnectionStage.readIncomingBytes(81, 1)) {
              var7Lifetime1 = GameConnectionStage.field_h.readUnsignedByte(-106);
              HorizontalSpriteSlider.field_B = var7Lifetime1;
              GameConnectionStage.field_h.position = 0;
              AlphaWidgetContainer.field_N = null;
              if (var7Lifetime1 != 0 &&
                var7Lifetime1 != 1) {
                if (8 != var7Lifetime1) {
                  StandardContentDialog.field_sb = -1;
                  ConnectionStageAndAccountUiSupport.field_f = MusicPatchNode.field_m;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ImageProducerRasterBuffer.closeLobbySocket(65280);
                  DirectByteStorage.field_f = false;
                  stackIn_31_0 = var7Lifetime1;
                  return stackIn_31_0;
                }
              }
              if (decompiledFrameRemainder0) {
                StandardContentDialog.field_sb = -1;
                ConnectionStageAndAccountUiSupport.field_f = NoticeStyleAndSpriteSupport.field_d;
              }
            }
            if (ConnectionStageAndAccountUiSupport.field_f == NoticeStyleAndSpriteSupport.field_d &&
              AccountReplyFraming.pollLengthPrefixedAccountReply(false)) {
              MarkerSliderRenderer.field_i = GameConnectionStage.field_h.readLong((byte) 123);
              NoticeStyleAndSpriteSupport.field_g = param2;
              TypeZeroEncodedNameCredentials.field_t = GameConnectionStage.field_h.readUnsignedByte(-79);
              StandardContentDialog.field_rb = GameConnectionStage.field_h.readUnsignedByte(-113);
              AudioAndLogoMaterialSupport.field_d = GameConnectionStage.field_h.readUnsignedShort(674914976);
              var7_ref_String = GameConnectionStage.field_h.readNullableString(true);
              var8 = GameConnectionStage.field_h.readUnsignedByte(-91);
              if ((1 & var8) != 0) {
                ArrayWidgetContainer.appendSeedFileBytes((byte) -74);
              }
              if (!param1) {
                stackIn_43_0 = ((8 & var8) != 0);
                LobbyChatMenuState.field_b = stackIn_43_0;
                stackIn_46_0 = ((var8 & 4) != 0);
                QuickChatCategoryDefinition.field_u = stackIn_46_0;
                stackIn_49_0 = (0 != (var8 & 2));
                NanoFrameTimer.field_o = stackIn_49_0;
                if (LobbyChatMenuState.field_b) {
                  NanoFrameTimer.field_o = true;
                }
              }
              stackIn_55_0 = ((16 & var8) != 0);
              LobbyNoticeAndLoadingText.field_f = stackIn_55_0;
              if (DiskCacheWorker.field_a) {
                GameConnectionStage.field_h.readUnsignedByte(-87);
                GameConnectionStage.field_h.readUnsignedByte(-86);
                GameConnectionStage.field_h.readInt((byte) -106);
                ImageProducerRasterBuffer.field_n = GameConnectionStage.field_h.readUnsignedShort(674914976);
                ValidationStatusIcon.field_P = new byte[ImageProducerRasterBuffer.field_n];
                for (var9 = 0; ImageProducerRasterBuffer.field_n > var9; var9++) {
                  ValidationStatusIcon.field_P[var9] = GameConnectionStage.field_h.readByte(0);
                }
              }
              LobbyWidget.field_J = GameConnectionStage.field_h.readString(0);
              var12 = (CharSequence) ((Object) LobbyWidget.field_J);
              NetworkArchiveRequest.field_A = DualLinkDeque.normalizeDisplayName(var12, -2);
              FrameTimer.field_d = GameConnectionStage.field_h.readUnsignedByte(-114);
              ConnectionStageAndAccountUiSupport.field_f = NodeHashTableIterator.field_e;
              if (ModalDialog.field_K.getCredentialType((byte) 31) == PasswordLoginCredentials.field_i) {
                EncodedNameLoginCredentials.field_g.rememberLoginMethod(25799, ArrayWidgetContainer.getActiveApplet(81));
              } else {
                if (ModalDialog.field_K.getCredentialType((byte) 68) == SingleChildWidgetContainer.field_H) {
                  NineSlicePanelSprites.field_g.rememberLoginMethod(25799, ArrayWidgetContainer.getActiveApplet(81));
                }
              }
              DirectByteStorage.field_f = false;
              if (var7_ref_String != null) {
                ChessScreenController.writeAppletSettingsCookie(ArrayWidgetContainer.getActiveApplet(81), -1, var7_ref_String);
              }
              if (AudioAndLogoMaterialSupport.field_d <= 0 &&
                !QuickChatCategoryDefinition.field_u) {
                try {
                  JavaScriptBridge.callWithoutArguments(true, "unzap", ArrayWidgetContainer.getActiveApplet(81));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(ArrayWidgetContainer.getActiveApplet(81), true, new Object[]{DelayedGamePacket.decodeBase37DisplayName(37, MarkerSliderRenderer.field_i)}, "zap");
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var9_ref_Throwable = decompiledCaughtException;
                }
              }
              if (AudioAndLogoMaterialSupport.field_d > 0) {
                LobbyTableRow.field_Kb = true;
              }
              EditableTextField.field_U.setCipherSeed(AccountRegistrationPanel.field_S, (byte) -92);
              for (var9Lifetime1 = 0; var9Lifetime1 < 4; var9Lifetime1++) {
                AccountRegistrationPanel.field_S[var9Lifetime1] = AccountRegistrationPanel.field_S[var9Lifetime1] + 50;
              }
              GameConnectionStage.field_h.setCipherSeed(AccountRegistrationPanel.field_S, (byte) -92);
              stackIn_82_0 = HorizontalSpriteSlider.field_B;
              return stackIn_82_0;
            }
            if (MusicPatchNode.field_m == ConnectionStageAndAccountUiSupport.field_f &&
              AccountReplyFraming.pollLengthPrefixedAccountReply(false)) {
              ImageProducerRasterBuffer.closeLobbySocket(65280);
              if (HorizontalSpriteSlider.field_B == 7 &&
                !DirectByteStorage.field_f) {
                DirectByteStorage.field_f = true;
                stackIn_95_0 = -1;
                return stackIn_95_0;
              }
              if (HorizontalSpriteSlider.field_B == 7) {
                HorizontalSpriteSlider.field_B = 3;
              }
              LoginBootstrapSupport.field_c = GameConnectionStage.field_h.readString(0);
              DirectByteStorage.field_f = false;
              stackIn_93_0 = HorizontalSpriteSlider.field_B;
              return stackIn_93_0;
            }
            if (ArchiveIndex.field_a == null) {
              if (DirectByteStorage.field_f) {
                if (ValidationStatusWidget.getLoginRequestElapsedMillis((byte) 17) > 30000L) {
                  LoginBootstrapSupport.field_c = MultiMarkerSliderWidget.field_Q;
                } else {
                  LoginBootstrapSupport.field_c = QuickChatParameterAndSpriteSupport.field_b;
                }
                DirectByteStorage.field_f = false;
                stackIn_104_0 = 3;
                return stackIn_104_0;
              }
              var7Lifetime2 = IntHashTable.field_a;
              IntHashTable.field_a = PendingAccountFlagQuery.field_n;
              PendingAccountFlagQuery.field_n = var7Lifetime2;
              DirectByteStorage.field_f = true;
            }
            stackIn_106_0 = -1;
            return stackIn_106_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_109_0 = var6;
            stackIn_109_1 = new StringBuilder().append("ji.TA(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_110_2 = "null";
            } else {
              stackIn_110_2 = "{...}";
            }
            stackIn_112_1 = ((StringBuilder) (Object) stackIn_109_1).append(stackIn_110_2).append(',');
            if (param3 == null) {
              stackIn_113_2 = "null";
            } else {
              stackIn_113_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_109_0), ((StringBuilder) (Object) stackIn_112_1).append(stackIn_113_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private DropTargetWidgetContainer(int param0, int param1, int param2, int param3, WidgetRenderer param4, WidgetEventListener param5, UiWidget param6) {
        super(param0, param1, param2, param3, param4, param5);
        try {
          this.field_M = param6;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ji.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_S = 0;
        field_U = 20000000L;
        field_R = 20;
        field_O = 2;
        field_T = new AccountRequestState();
        field_Q = "Names cannot contain consecutive spaces";
    }
}
