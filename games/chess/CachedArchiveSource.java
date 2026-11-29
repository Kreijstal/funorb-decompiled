/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedArchiveSource extends ArchiveProvider {
    private int field_g;
    private IntrusiveNodeHashTable field_j;
    static String field_B;
    static String[] field_C;
    private ArchiveNetworkClient field_s;
    private byte[] field_u;
    private ArchiveIndex field_n;
    private int field_v;
    static MeshData[] field_w;
    private SectorCacheStore field_z;
    static int field_F;
    private SectorCacheStore field_h;
    private int field_l;
    private byte[] field_E;
    static String[] field_m;
    static IndexedSprite field_y;
    static String[] field_A;
    static int field_p;
    private DiskCacheWorker field_f;
    private ArchiveRequest field_q;
    private boolean field_x;
    private IntrusiveDeque field_t;
    private IntrusiveDeque field_i;
    private int field_r;
    private boolean field_k;
    private long field_o;
    private boolean field_D;

    final static void initializeChatWidgets(LobbyWidget param0, LobbyWidget param1, LobbyWidget param2, LobbyWidget param3, LobbyScrollbar param4, LobbyWidget param5, LobbyWidget param6, LobbyWidget param7, boolean param8, boolean param9, LobbyWidget param10, BitmapFont param11) {
        String stackIn_27_0 = null;
        int stackIn_31_0 = 0;
        RuntimeException stackIn_41_0 = null;
        StringBuilder stackIn_41_1 = null;
        String stackIn_42_2 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        StringBuilder stackIn_49_1 = null;
        String stackIn_50_2 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        StringBuilder stackIn_57_1 = null;
        String stackIn_58_2 = null;
        StringBuilder stackIn_61_1 = null;
        String stackIn_62_2 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
        RuntimeException decompiledCaughtException = null;
        RgbSprite var12 = null;
        RuntimeException var12_ref = null;
        int[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        RgbSprite[] var16 = null;
        LobbyWidget var17 = null;
        int var18 = 0;
        String var19 = null;
        int var20 = 0;
        var20 = Chess.field_G;
        try {
          ModalDialog.field_M = param10;
          TextFieldValidator.field_i[3] = 16736511;
          QuickChatMenuSupport.field_b = param8;
          TextFieldValidator.field_i[2] = 9474303;
          TextFieldValidator.field_i[4] = 16711935;
          TextFieldValidator.field_i[0] = 16764000;
          TextFieldValidator.field_i[1] = 6356832;
          LobbyAssetsAndRequests.field_a = param11;
          LabeledWidgetContainer.field_P[2] = 16736352;
          LabeledWidgetContainer.field_P[1] = 6356832;
          TextFieldValidator.field_i[4] = 16711935;
          LabeledWidgetContainer.field_P[3] = 16736511;
          LabeledWidgetContainer.field_P[0] = 16764000;
          AccountNameAvailabilityValidator.field_l = 8421504;
          var12 = new RgbSprite(4, 4);
          var13 = var12.field_x;
          var14 = var12.field_x;
          var15 = var12.field_x;
          var12.field_x[15] = 7368816;
          var15[8] = 7368816;
          var13[2] = 7368816;
          var14[5] = 7368816;
          var16 = new RgbSprite[9];
          var16[4] = var12;
          AccountNameAvailabilityValidator.field_m = new LobbyWidget(0L, param3);
          DropTargetWidgetContainer.field_N = new LobbyWidget(0L, param6);
          if (param9) {
            CachedArchiveSource.formatArchiveLoadingProgress((String) null, (String) null, (ResourceArchive) null, -40);
          }
          AccountNameAvailabilityValidator.field_m.addChildWidget((byte) 125, DropTargetWidgetContainer.field_N);
          var17 = new LobbyWidget(0L, (LobbyWidget) null);
          var17.field_I = new IntrusiveDeque();
          ChessAchievementSubmission.field_j = new ScrollableLobbyPanel(0L, var17, param1, param4);
          DropTargetWidgetContainer.field_N.addChildWidget((byte) 123, ChessAchievementSubmission.field_j);
          IntrusiveDequeIterator.field_e = new LobbyWidget(0L, param2);
          DropTargetWidgetContainer.field_N.addChildWidget((byte) 126, IntrusiveDequeIterator.field_e);
          BoundedRandomAccessFile.field_f = new LobbyWidget(0L, param5);
          BoundedRandomAccessFile.field_f.field_xb = LobbyAssetsAndRequests.field_a;
          IntrusiveDequeIterator.field_e.addChildWidget((byte) 125, BoundedRandomAccessFile.field_f);
          IntrusiveDequeIterator.field_e.hideDescendantAppearances(0);
          AccountResultAndMouseInputState.field_c = new LobbyWidget(0L, (LobbyWidget) null);
          AccountResultAndMouseInputState.field_c.field_Ab = var16;
          IntrusiveDequeIterator.field_e.addChildWidget((byte) 124, AccountResultAndMouseInputState.field_c);
          NameSuggestionsPanel.field_K = new LobbyWidget[5];
          ChessPieceAndFontSupport.field_i = new LobbyWidget[5];
          UiWidget.field_l = new LobbyWidget[5];
          DelegatingCanvas.field_d = new LobbyWidget[5];
          var18 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var18 >= 5))) {
            stackIn_31_0 = 0;
            if (var20 == 0) {
              boolean decompiledFrameRemainder0 = true;
              if (stackIn_31_0 != var18) {
                if (var18 == 1 &&
                  QuickChatMenuSupport.field_b) {
                  var19 = ChatTextAndNavigationSupport.field_b;
                } else {
                  decompiledFrameRemainder0 = (var18 == 2);
                  if (decompiledFrameRemainder0) {
                    var19 = FullscreenFocusCanvas.field_k;
                  }
                }
              } else {
                if (!QuickChatMenuSupport.field_b) {
                  stackIn_27_0 = FullscreenNoticeType.field_e;
                } else {
                  stackIn_27_0 = DirectByteStorage.field_c;
                }
                var19 = stackIn_27_0;
              }
              if (decompiledFrameRemainder0) {
                DelegatingCanvas.field_d[var18] = new LobbyWidget(0L, param0);
                NameSuggestionsPanel.field_K[var18] = new LobbyWidget(0L, ModalDialog.field_M, var19);
                ChessPieceAndFontSupport.field_i[var18] = new LobbyWidget(0L, (LobbyWidget) null);
                ChessPieceAndFontSupport.field_i[var18].field_cb = 1;
                UiWidget.field_l[var18] = new LobbyWidget(0L, ModalDialog.field_M);
                UiWidget.field_l[var18].field_cb = 1;
                DelegatingCanvas.field_d[var18].addChildWidget((byte) 125, NameSuggestionsPanel.field_K[var18]);
                DelegatingCanvas.field_d[var18].addChildWidget((byte) 123, ChessPieceAndFontSupport.field_i[var18]);
                DelegatingCanvas.field_d[var18].addChildWidget((byte) 127, UiWidget.field_l[var18]);
                DelegatingCanvas.field_d[var18].hideDescendantAppearances(0);
                AccountNameAvailabilityValidator.field_m.addChildWidget((byte) 127, DelegatingCanvas.field_d[var18]);
                ChessScreenAndThemeSupport.field_d = ChessScreenAndThemeSupport.field_d + 1;
              }
              var18++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            ContentTransitionDialog.field_jb = new LobbyWidget(0L, param7);
            ContentTransitionDialog.field_jb.field_db = FramedTextWidgetRenderer.field_b;
            AccountNameAvailabilityValidator.field_m.addChildWidget((byte) 127, ContentTransitionDialog.field_jb);
            stackIn_31_0 = TextLayout.isLobbySocketAuthenticated(21549) ? 1 : 0;
          }
          if (stackIn_31_0 != 0 &&
            !LobbyChatMenuState.field_b) {
            return;
          }
          AccountRegistrationPanel.field_O = new BirthDateChatEnableForm(0, 0, 0, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var12_ref = decompiledCaughtException;
          stackIn_41_0 = var12_ref;
          stackIn_41_1 = new StringBuilder().append("da.D(");
          if (param0 == null) {
            stackIn_42_2 = "null";
          } else {
            stackIn_42_2 = "{...}";
          }
          stackIn_45_1 = ((StringBuilder) (Object) stackIn_41_1).append(stackIn_42_2).append(',');
          if (param1 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          stackIn_49_1 = ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',');
          if (param2 == null) {
            stackIn_50_2 = "null";
          } else {
            stackIn_50_2 = "{...}";
          }
          stackIn_53_1 = ((StringBuilder) (Object) stackIn_49_1).append(stackIn_50_2).append(',');
          if (param3 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          stackIn_57_1 = ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',');
          if (param4 == null) {
            stackIn_58_2 = "null";
          } else {
            stackIn_58_2 = "{...}";
          }
          stackIn_61_1 = ((StringBuilder) (Object) stackIn_57_1).append(stackIn_58_2).append(',');
          if (param5 == null) {
            stackIn_62_2 = "null";
          } else {
            stackIn_62_2 = "{...}";
          }
          stackIn_65_1 = ((StringBuilder) (Object) stackIn_61_1).append(stackIn_62_2).append(',');
          if (param6 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',');
          if (param7 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param8).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          stackIn_77_1 = ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(',');
          if (param11 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_41_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(')').toString());
        }
    }

    final static int pollAccountServiceRequest(int param0, AccountRequestText param1, String param2, AccountRequestText param3, int param4, byte param5, boolean param6) {
        int stackIn_3_0 = 0;
        int stackIn_9_0 = 0;
        PacketBuffer stackIn_28_0 = null;
        boolean stackIn_28_1 = false;
        String stackIn_29_2 = null;
        PacketBuffer stackIn_32_0 = null;
        boolean stackIn_32_1 = false;
        String stackIn_33_2 = null;
        int stackIn_49_0 = 0;
        int stackIn_76_0 = 0;
        int stackIn_91_0 = 0;
        int stackIn_105_0 = 0;
        int stackIn_108_0 = 0;
        RuntimeException stackIn_112_0 = null;
        StringBuilder stackIn_112_1 = null;
        String stackIn_113_2 = null;
        StringBuilder stackIn_116_1 = null;
        String stackIn_117_2 = null;
        StringBuilder stackIn_120_1 = null;
        String stackIn_121_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var7 = null;
        RuntimeException var7_ref = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        var13 = Chess.field_G;
        try {
          if (param5 != -70) {
            stackIn_3_0 = 6;
            return stackIn_3_0;
          }
          var7 = param1.getRequestText((byte) -64);
          var8 = param3.getRequestText((byte) -64);
          if (ArchiveIndex.field_a == null) {
            var9 = SectorCacheStore.pollLobbySocketConnection((byte) 68, false) ? 1 : 0;
            if (var9 == 0) {
              stackIn_9_0 = -1;
              return stackIn_9_0;
            }
          }
          if (ConnectionStageAndAccountUiSupport.field_f == LobbyRosterAndInterfaceSupport.field_h) {
            boolean decompiledFrameRemainder0 = true;
            EditableTextField.field_U.position = 0;
            AccountResultAndMouseInputState.field_b = null;
            if (param2 != null) {
              var9 = 0;
              ProxySocketConnector.field_h.position = 0;
              if (param6) {
                var9 = var9 | 1;
              }
              ProxySocketConnector.field_h.writeInt(EncodedNameLoginCredentials.field_d.nextInt(), (byte) -81);
              ProxySocketConnector.field_h.writeInt(EncodedNameLoginCredentials.field_d.nextInt(), (byte) -81);
              ProxySocketConnector.field_h.writePrefixedString(true, var7);
              ProxySocketConnector.field_h.writePrefixedString(true, var8);
              ProxySocketConnector.field_h.writePrefixedString(true, ChessTextAndInterfaceSupport.normalizeAccountNameForRequest((CharSequence) ((Object) param2), (byte) -57));
              ProxySocketConnector.field_h.writeShort(param0, 86);
              ProxySocketConnector.field_h.writeByte(param4, (byte) 92);
              ProxySocketConnector.field_h.writeByte(var9, (byte) -107);
              EditableTextField.field_U.writeByte(18, (byte) 96);
              EditableTextField.field_U.position = EditableTextField.field_U.position + 2;
              var10 = EditableTextField.field_U.position;
              var11_ref_String = ChessBoardAndScoreSupport.readSavedAppletSettings(ArrayWidgetContainer.getActiveApplet(81), (byte) 87);
              if (null == var11_ref_String) {
                var11_ref_String = "";
              }
              EditableTextField.field_U.writeString(-104, var11_ref_String);
              AccountAndLobbyOverlaySupport.writeEncryptedCredentialPayload(SecondaryNodeHashTable.field_k, ProxySocketConnector.field_h, EditableTextField.field_U, 86, RichTextWidget.field_M);
              EditableTextField.field_U.backpatchShortLength(EditableTextField.field_U.position - var10, 70);
              decompiledFrameRemainder0 = (var13 != 0);
            }
            if (decompiledFrameRemainder0) {
              ProxySocketConnector.field_h.position = 0;
              ProxySocketConnector.field_h.writeInt(EncodedNameLoginCredentials.field_d.nextInt(), (byte) -81);
              ProxySocketConnector.field_h.writeInt(EncodedNameLoginCredentials.field_d.nextInt(), (byte) -81);
              stackIn_28_0 = ProxySocketConnector.field_h;
              stackIn_28_1 = true;
              if (param1.shouldIncludeRequestText(-10585)) {
                stackIn_29_2 = var7;
              } else {
                stackIn_29_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_28_0).writePrefixedString(stackIn_28_1, stackIn_29_2);
              stackIn_32_0 = ProxySocketConnector.field_h;
              stackIn_32_1 = true;
              if (!param3.shouldIncludeRequestText(-10585)) {
                stackIn_33_2 = "";
              } else {
                stackIn_33_2 = var8;
              }
              ((PacketBuffer) (Object) stackIn_32_0).writePrefixedString(stackIn_32_1, stackIn_33_2);
              EditableTextField.field_U.writeByte(16, (byte) 63);
              EditableTextField.field_U.position = EditableTextField.field_U.position + 1;
              var9 = EditableTextField.field_U.position;
              AccountAndLobbyOverlaySupport.writeEncryptedCredentialPayload(SecondaryNodeHashTable.field_k, ProxySocketConnector.field_h, EditableTextField.field_U, 55, RichTextWidget.field_M);
              EditableTextField.field_U.backpatchByteLength(EditableTextField.field_U.position - var9, -1);
            }
            LobbyOutputAndQuickChatSupport.flushLobbyPackets(-1, (byte) -27);
            ConnectionStageAndAccountUiSupport.field_f = SecondaryNodeHashTable.field_f;
          }
          if (ConnectionStageAndAccountUiSupport.field_f == SecondaryNodeHashTable.field_f &&
            GameConnectionStage.readIncomingBytes(82, 1)) {
            var9 = GameConnectionStage.field_h.readUnsignedByte(-115);
            GameConnectionStage.field_h.position = 0;
            if (var9 < 100 ||
              var9 > 105) {
              if (var9 == 248) {
                AccountSessionState.setAppletStartupMarker(ArrayWidgetContainer.getActiveApplet(81), (byte) -12);
                LoginBootstrapSupport.field_c = AccountUiAndPackedDataSupport.field_d;
                ImageProducerRasterBuffer.closeLobbySocket(param5 + 65350);
                DirectByteStorage.field_f = false;
                stackIn_49_0 = var9;
                return stackIn_49_0;
              }
              if (var9 != 99) {
                StandardContentDialog.field_sb = -1;
                ConnectionStageAndAccountUiSupport.field_f = GuestPlayConfirmationForm.field_P;
                HorizontalSpriteSlider.field_B = var9;
                if (var13 != 0) {
                  GameConnectionStage.readIncomingBytes(50, ChatVisibilityAndAccountResultState.getAccountReplyFlagLength((byte) -122));
                  AccountResultAndMouseInputState.field_b = new Boolean(ContextMenuOverlayState.readBooleanByte(param5 + 68, GameConnectionStage.field_h));
                  GameConnectionStage.field_h.position = 0;
                  EmailSyntaxResult.field_b = new String[-100 + var9];
                  ConnectionStageAndAccountUiSupport.field_f = AccountCheckboxRenderer.field_a;
                }
              } else {
                GameConnectionStage.readIncomingBytes(50, ChatVisibilityAndAccountResultState.getAccountReplyFlagLength((byte) -122));
                AccountResultAndMouseInputState.field_b = new Boolean(ContextMenuOverlayState.readBooleanByte(param5 + 68, GameConnectionStage.field_h));
                GameConnectionStage.field_h.position = 0;
                if (var13 != 0) {
                  EmailSyntaxResult.field_b = new String[-100 + var9];
                  ConnectionStageAndAccountUiSupport.field_f = AccountCheckboxRenderer.field_a;
                }
              }
            } else {
              EmailSyntaxResult.field_b = new String[-100 + var9];
              ConnectionStageAndAccountUiSupport.field_f = AccountCheckboxRenderer.field_a;
            }
          }
          if (AccountCheckboxRenderer.field_a == ConnectionStageAndAccountUiSupport.field_f) {
            var9 = 2;
            if (GameConnectionStage.readIncomingBytes(param5 + 103, var9)) {
              var10 = GameConnectionStage.field_h.readUnsignedShort(674914976);
              GameConnectionStage.field_h.position = 0;
              if (GameConnectionStage.readIncomingBytes(-122, var10)) {
                var11 = EmailSyntaxResult.field_b.length;
                var12 = 0;
                do {
                  if (var12 >= var11) {
                    ImageProducerRasterBuffer.closeLobbySocket(65280);
                    DirectByteStorage.field_f = false;
                    break;
                  }
                  EmailSyntaxResult.field_b[var12] = GameConnectionStage.field_h.readPrefixedString(false);
                  var12++;
                } while (var13 == 0);
                stackIn_76_0 = var11 + 100;
                return stackIn_76_0;
              }
            }
          }
          if (GuestPlayConfirmationForm.field_P == ConnectionStageAndAccountUiSupport.field_f &&
            AccountReplyFraming.pollLengthPrefixedAccountReply(false)) {
            boolean decompiledSharedTail0 = (HorizontalSpriteSlider.field_B == 255);
            if (!decompiledSharedTail0) {
              LoginBootstrapSupport.field_c = GameConnectionStage.field_h.readString(0);
              decompiledSharedTail0 = (var13 != 0);
            }
            if (decompiledSharedTail0) {
              var9_ref_String = GameConnectionStage.field_h.readNullableString(true);
              if (null != var9_ref_String) {
                ChessScreenController.writeAppletSettingsCookie(ArrayWidgetContainer.getActiveApplet(81), -1, var9_ref_String);
              }
            }
            ImageProducerRasterBuffer.closeLobbySocket(65280);
            DirectByteStorage.field_f = false;
            stackIn_91_0 = HorizontalSpriteSlider.field_B;
            return stackIn_91_0;
          }
          if (null == ArchiveIndex.field_a) {
            if (DirectByteStorage.field_f) {
              if (ValidationStatusWidget.getLoginRequestElapsedMillis((byte) -121) > 30000L) {
                LoginBootstrapSupport.field_c = MultiMarkerSliderWidget.field_Q;
                if (var13 != 0) {
                  LoginBootstrapSupport.field_c = QuickChatParameterAndSpriteSupport.field_b;
                }
              } else {
                LoginBootstrapSupport.field_c = QuickChatParameterAndSpriteSupport.field_b;
              }
              DirectByteStorage.field_f = false;
              stackIn_105_0 = 249;
              return stackIn_105_0;
            }
            var9 = IntHashTable.field_a;
            IntHashTable.field_a = PendingAccountFlagQuery.field_n;
            PendingAccountFlagQuery.field_n = var9;
            DirectByteStorage.field_f = true;
          }
          stackIn_108_0 = -1;
          return stackIn_108_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_112_0 = var7_ref;
          stackIn_112_1 = new StringBuilder().append("da.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_113_2 = "null";
          } else {
            stackIn_113_2 = "{...}";
          }
          stackIn_116_1 = ((StringBuilder) (Object) stackIn_112_1).append(stackIn_113_2).append(',');
          if (param2 == null) {
            stackIn_117_2 = "null";
          } else {
            stackIn_117_2 = "{...}";
          }
          stackIn_120_1 = ((StringBuilder) (Object) stackIn_116_1).append(stackIn_117_2).append(',');
          if (param3 == null) {
            stackIn_121_2 = "null";
          } else {
            stackIn_121_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_112_0), ((StringBuilder) (Object) stackIn_120_1).append(stackIn_121_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final byte[] takeGroupData(int param0, int param1) {
        ArchiveRequest var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        Object stackIn_4_0 = null;
        byte[] stackIn_7_0 = null;
        byte[] stackIn_9_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.loadGroupRequest(param0, 0, (byte) 51);
          if (null == var3) {
            stackIn_4_0 = null;
            return (byte[]) (stackIn_4_0);
          }
          if (param1 != 1) {
            stackIn_7_0 = (byte[]) null;
            return stackIn_7_0;
          }
          var4 = var3.getData(false);
          var3.unlink(-2193);
          stackIn_9_0 = var4;
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3_ref), "da.C(" + param0 + ',' + param1 + ')');
        }
    }

    final ArchiveIndex loadIndex(int param0) {
        ArchiveIndex stackIn_5_0 = null;
        Object stackIn_13_0 = null;
        Object stackIn_19_0 = null;
        ArchiveIndex stackIn_22_0 = null;
        Object stackIn_39_0 = null;
        Object stackIn_53_0 = null;
        ArchiveIndex stackIn_61_0 = null;
        RuntimeException decompiledCaughtException = null;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = Chess.field_G;
        try {
          if (null != this.field_n) {
            stackIn_5_0 = this.field_n;
            return stackIn_5_0;
          }
          if (null == this.field_q) {
            if (this.field_s.isPriorityQueueFull(true)) {
              stackIn_13_0 = null;
              return (ArchiveIndex) (stackIn_13_0);
            }
            this.field_q = (ArchiveRequest) ((Object) this.field_s.enqueueRequest(107, 255, (byte) 0, true, this.field_v));
          }
          if (this.field_q.field_s) {
            stackIn_19_0 = null;
            return (ArchiveIndex) (stackIn_19_0);
          }
          if (param0 < 18) {
            stackIn_22_0 = (ArchiveIndex) null;
            return stackIn_22_0;
          }
          var2 = this.field_q.getData(false);
          if (!(this.field_q instanceof DiskArchiveRequest)) {
            try {
              if (null == var2) {
                throw new RuntimeException();
              }
              this.field_n = new ArchiveIndex(var2, this.field_l, this.field_u);
            } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
              this.field_s.resetAfterValidationFailure(0);
              this.field_n = null;
              if (!this.field_s.isPriorityQueueFull(true)) {
                this.field_q = (ArchiveRequest) ((Object) this.field_s.enqueueRequest(109, 255, (byte) 0, true, this.field_v));
                if (var4 != 0) {
                  this.field_q = null;
                }
              } else {
                this.field_q = null;
              }
              stackIn_53_0 = null;
              return (ArchiveIndex) (stackIn_53_0);
            }
            if (null != this.field_h) {
              this.field_f.requestWrite(var2, this.field_v, 2, this.field_h);
            }
          } else {
            try {
              if (var2 == null) {
                throw new RuntimeException();
              }
              this.field_n = new ArchiveIndex(var2, this.field_l, this.field_u);
              if (~this.field_n.field_s != ~this.field_g) {
                throw new RuntimeException();
              }
            } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3 = decompiledCaughtException;
              this.field_n = null;
              boolean decompiledSharedTail0 = !(this.field_s.isPriorityQueueFull(true));
              if (!decompiledSharedTail0) {
                this.field_q = null;
                decompiledSharedTail0 = (var4 != 0);
              }
              if (decompiledSharedTail0) {
                this.field_q = (ArchiveRequest) ((Object) this.field_s.enqueueRequest(115, 255, (byte) 0, true, this.field_v));
              }
              stackIn_39_0 = null;
              return (ArchiveIndex) (stackIn_39_0);
            }
          }
          if (null != this.field_z) {
            this.field_E = new byte[this.field_n.field_g];
          }
          this.field_q = null;
          stackIn_61_0 = this.field_n;
          return stackIn_61_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "da.F(" + param0 + ')');
        }
    }

    final static void crossProduct3(double[] param0, int param1, double[] param2, int param3, int param4, int param5, double[] param6) {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        try {
          param6[param4] = param2[param3 - param5] * param0[param1 + 1] - param2[param3 + 1] * param0[param1 + 2];
          param6[param4 + 1] = -(param0[param1] * param2[2 + param3]) + param0[2 + param1] * param2[param3];
          param6[param4 + 2] = -(param2[param3] * param0[param1 + 1]) + param2[param3 + 1] * param0[param1];
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_5_0 = var7;
          stackIn_5_1 = new StringBuilder().append("da.I(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void pollGroupPrefetches(int param0) {
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$1 = null;
        RuntimeException decompiledCaughtException = null;
        IntrusiveNode var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        var4 = Chess.field_G;
        try {
          if (this.field_t == null) {
            return;
          }
          if (this.loadIndex(95) == null) {
            return;
          }
          if (param0 != 12460) {
            CachedArchiveSource.getLobbyFriendListContent((byte) 56);
          }
          var2 = this.field_i.beginBackward(-18110);
          while (var2 != null) {
            var3 = (int)var2.key;
            if (var4 != 0) {
              return;
            }
            if (var3 < 0 ||
              !(var3 < this.field_n.field_g) ||
              this.field_n.field_l[var3] == 0) {
              var2.unlink(param0 ^ -14397);
            } else {
              if (this.field_E[var3] == 0) {
                discarded$0 = this.loadGroupRequest(var3, 1, (byte) 74);
              }
              if (-1 == this.field_E[var3]) {
                discarded$1 = this.loadGroupRequest(var3, 2, (byte) 89);
              }
              if (this.field_E[var3] == 1) {
                var2.unlink(-2193);
              }
            }
            var2 = this.field_i.nextBackward((byte) -127);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "da.B(" + param0 + ')');
        }
    }

    final void prefetchAllGroups(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (this.field_z == null) {
            return;
          }
          this.field_x = true;
          if (param0 != 108) {
            this.field_g = -13;
          }
          if (this.field_t == null) {
            this.field_t = new IntrusiveDeque();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "da.P(" + param0 + ')');
        }
    }

    final static String formatArchiveLoadingProgress(String param0, String param1, ResourceArchive param2, int param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String stackIn_4_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 86 % ((param3 + 7) / 41);
          if (!param2.ensureIndexLoaded((byte) 118)) {
            stackIn_4_0 = (String) (param0);
            return stackIn_4_0;
          }
          stackIn_6_0 = param1 + " - " + param2.getArchiveLoadPercent((byte) -108) + "%";
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("da.H(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    private final ArchiveRequest loadGroupRequest(int param0, int param1, byte param2) {
        Object stackIn_46_0 = null;
        Object stackIn_57_0 = null;
        Object stackIn_64_0 = null;
        byte stackIn_82_0 = 0;
        Object stackIn_98_0 = null;
        int stackIn_103_0 = 0;
        byte stackIn_103_1 = 0;
        Object stackIn_111_0 = null;
        byte stackIn_131_0 = 0;
        byte stackIn_131_1 = 0;
        int stackIn_138_0 = 0;
        int stackIn_138_1 = 0;
        Object stackIn_150_0 = null;
        Object stackIn_159_0 = null;
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        byte stackOut_130_0;
        byte stackOut_130_1;
        byte stackOut_81_0;
        Object var4 = null;
        byte[] var5 = null;
        int var6_int = 0;
        Exception var6 = null;
        RuntimeException var6_ref = null;
        byte[] var7_ref_byte__ = null;
        int var7 = 0;
        byte[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        var10 = Chess.field_G;
        try {
          var4 = (ArchiveRequest) (this.field_j.findByKey(-127, (long)param0));
          if (param2 < 50) {
            this.field_o = -55L;
          }
          if (null != var4 &&
            0 == param1 &&
            !((ArchiveRequest) (var4)).field_u &&
            ((ArchiveRequest) (var4)).field_s) {
            ((ArchiveRequest) (var4)).unlink(-2193);
            var4 = null;
          }
          if (null == var4) {
            boolean decompiledFrameRemainder2 = true;
            if (0 == param1) {
              if (this.field_z != null &&
                this.field_E[param0] != -1) {
                var4 = this.field_f.readNow((byte) -111, param0, this.field_z);
                decompiledFrameRemainder2 = false;
              }
              else {
                if (!this.field_s.isPriorityQueueFull(true)) {
                  var4 = this.field_s.enqueueRequest(113, this.field_v, (byte) 2, true, param0);
                  decompiledFrameRemainder2 = (var10 != 0);
                }
                if (decompiledFrameRemainder2) {
                  stackIn_57_0 = null;
                  return (ArchiveRequest) (stackIn_57_0);
                }
              }
            }
            if (decompiledFrameRemainder2) {
              if (param1 == 1) {
                if (null == this.field_z) {
                  throw new RuntimeException();
                }
                var4 = this.field_f.requestRead(this.field_z, param0, (byte) -45);
              }
              if (param1 != 1 ||
                var10 != 0) {
                if (2 != param1) {
                  throw new RuntimeException();
                }
                if (null == this.field_z) {
                  throw new RuntimeException();
                }
                if (this.field_E[param0] != -1) {
                  throw new RuntimeException();
                }
                if (!this.field_s.isPrefetchQueueFull(-21)) {
                  var4 = this.field_s.enqueueRequest(88, this.field_v, (byte) 2, false, param0);
                  decompiledFrameRemainder2 = (var10 != 0);
                }
                if (decompiledFrameRemainder2) {
                  stackIn_46_0 = null;
                  return (ArchiveRequest) (stackIn_46_0);
                }
              }
            }
            this.field_j.put(-125, (long)param0, (IntrusiveNode) (var4));
          }
          if (((ArchiveRequest) (var4)).field_s) {
            stackIn_64_0 = null;
            return (ArchiveRequest) (stackIn_64_0);
          }
          var5 = ((ArchiveRequest) (var4)).getData(false);
          if (var4 instanceof DiskArchiveRequest) {
            try {
              if (var5 != null &&
                2 < var5.length) {
                ModalDialog.field_O.reset();
                ModalDialog.field_O.update(var5, 0, var5.length - 2);
                var6_int = (int)ModalDialog.field_O.getValue();
                if (~var6_int != ~this.field_n.field_p[param0]) {
                  throw new RuntimeException();
                }
                boolean decompiledFrameCompleted1 = true;
                if (null != this.field_n.field_t &&
                  this.field_n.field_t[param0] != null) {
                  var7_ref_byte__ = this.field_n.field_t[param0];
                  var8 = NanoFrameTimer.whirlpoolDigest(0, -2 + var5.length, (byte) -43, var5);
                  var9 = 0;
                  while (64 > var9) {
                    stackOut_130_0 = var7_ref_byte__[var9];
                    stackIn_138_0 = stackOut_130_0;
                    stackIn_131_0 = stackOut_130_0;
                    stackOut_130_1 = var8[var9];
                    stackIn_138_1 = stackOut_130_1;
                    stackIn_131_1 = stackOut_130_1;
                    if (var10 != 0) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                    if (stackIn_131_0 != stackIn_131_1) {
                      throw new RuntimeException();
                    }
                    var9++;
                  }
                }
                if (decompiledFrameCompleted1) {
                  stackIn_138_0 = (var5[var5.length - 2] & 255) << 8;
                  stackIn_138_1 = -(var5[-1 + var5.length] & 255);
                }
                var7 = stackIn_138_0 - stackIn_138_1;
                if (var7 != (65535 & this.field_n.field_b[param0])) {
                  throw new RuntimeException();
                }
                if (1 != this.field_E[param0]) {
                  if (this.field_E[param0] != 0) {
                  }
                  this.field_E[param0] = (byte) 1;
                }
                if (!((ArchiveRequest) (var4)).field_u) {
                  ((ArchiveRequest) (var4)).unlink(-2193);
                }
                stackIn_150_0 = var4;
                return (ArchiveRequest) (stackIn_150_0);
              }
              throw new RuntimeException();
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6 = (Exception) (Object) decompiledCaughtException;
              this.field_E[param0] = (byte) -1;
              ((ArchiveRequest) (var4)).unlink(-2193);
              if (((ArchiveRequest) (var4)).field_u &&
                !this.field_s.isPriorityQueueFull(true)) {
                var4 = this.field_s.enqueueRequest(96, this.field_v, (byte) 2, true, param0);
                this.field_j.put(-117, (long)param0, (IntrusiveNode) (var4));
              }
              stackIn_159_0 = null;
              return (ArchiveRequest) (stackIn_159_0);
            }
          }
          try {
            boolean decompiledFrameRemainder1 = true;
            boolean decompiledFrameCompleted0 = true;
            if (null != var5 &&
              var5.length > 2) {
              ModalDialog.field_O.reset();
              ModalDialog.field_O.update(var5, 0, -2 + var5.length);
              var6_int = (int)ModalDialog.field_O.getValue();
              if (var6_int != this.field_n.field_p[param0]) {
                throw new RuntimeException();
              }
              if (null != this.field_n.field_t &&
                null != this.field_n.field_t[param0]) {
                var7_ref_byte__ = this.field_n.field_t[param0];
                var8 = NanoFrameTimer.whirlpoolDigest(0, var5.length - 2, (byte) 111, var5);
                var9 = 0;
                while (var9 < 64) {
                  stackOut_81_0 = var8[var9];
                  stackIn_103_0 = stackOut_81_0;
                  stackIn_82_0 = stackOut_81_0;
                  stackIn_103_1 = var7_ref_byte__[var9];
                  if (var10 != 0) {
                    decompiledRegionSelector0 = 0;
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  if (stackIn_82_0 != stackIn_103_1) {
                    throw new RuntimeException();
                  }
                  var9++;
                }
              }
              if (decompiledFrameCompleted0) {
                this.field_s.field_g = 0;
                this.field_s.field_c = 0;
                decompiledRegionSelector0 = 1;
                decompiledFrameRemainder1 = false;
              }
            }
            if ((decompiledFrameRemainder1) &&
              (decompiledFrameCompleted0)) {
              throw new RuntimeException();
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            this.field_s.resetAfterValidationFailure(0);
            ((ArchiveRequest) (var4)).unlink(-2193);
            if (((ArchiveRequest) (var4)).field_u &&
              !this.field_s.isPriorityQueueFull(true)) {
              var4 = this.field_s.enqueueRequest(118, this.field_v, (byte) 2, true, param0);
              this.field_j.put(92, (long)param0, (IntrusiveNode) (var4));
            }
            stackIn_98_0 = null;
            return (ArchiveRequest) (stackIn_98_0);
          }
          boolean decompiledFrameRemainder0 = true;
          if (decompiledRegionSelector0 != 0) {
            var5[var5.length - 2] = (byte)(this.field_n.field_b[param0] >>> 8);
            var5[-1 + var5.length] = (byte)this.field_n.field_b[param0];
            decompiledFrameRemainder0 = (null != this.field_z);
            if (decompiledFrameRemainder0) {
              this.field_f.requestWrite(var5, param0, 2, this.field_z);
              stackIn_103_0 = 1;
              stackIn_103_1 = this.field_E[param0];
            }
          }
          if ((decompiledFrameRemainder0) &&
            (stackIn_103_0 != stackIn_103_1)) {
            this.field_E[param0] = (byte) 1;
          }
          if (!((ArchiveRequest) (var4)).field_u) {
            ((ArchiveRequest) (var4)).unlink(-2193);
          }
          stackIn_111_0 = var4;
          return (ArchiveRequest) (stackIn_111_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var4 = (RuntimeException) (Object) decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) (var4), "da.K(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean isLobbyScreenIndex(int param0, boolean param1) {
        RuntimeException var2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            field_F = 64;
          }
          return !(param0 < 0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "da.M(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearArchiveAndMenuSupportReferences(int param0) {
        field_y = null;
        field_m = null;
        field_w = null;
        field_B = null;
        if (param0 != 16) {
          return;
        }
        try {
          field_A = null;
          field_C = null;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "da.O(" + param0 + ')');
        }
    }

    final static String joinTextRange(CharSequence[] param0, int param1, int param2, int param3) {
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        String stackIn_5_0 = null;
        String stackIn_11_0 = null;
        String stackIn_13_0 = null;
        String stackIn_32_0 = null;
        RuntimeException stackIn_36_0 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        RuntimeException decompiledCaughtException = null;
        CharSequence var4 = null;
        int var4_int = 0;
        RuntimeException var4_ref = null;
        int var5 = 0;
        int var6_int = 0;
        StringBuilder var6 = null;
        CharSequence var7_ref_CharSequence = null;
        int var7 = 0;
        CharSequence var8 = null;
        int var9 = 0;
        var9 = Chess.field_G;
        try {
          if (0 == param3) {
            stackIn_5_0 = "";
            return stackIn_5_0;
          }
          if (~param3 == param1) {
            var4 = param0[param2];
            if (null != var4) {
              stackIn_13_0 = var4.toString();
              return stackIn_13_0;
            }
            stackIn_11_0 = "null";
            return stackIn_11_0;
          }
          var4_int = param2 + param3;
          var5 = 0;
          var6_int = param2;
          while (var4_int > var6_int) {
            var7_ref_CharSequence = param0[var6_int];
            if (null == var7_ref_CharSequence) {
              var5 += 4;
              if (var9 != 0) {
                var5 = var5 + var7_ref_CharSequence.length();
              }
            } else {
              var5 = var5 + var7_ref_CharSequence.length();
            }
            var6_int++;
            if (var9 == 0) {
              continue;
            }
            break;
          }
          var6 = new StringBuilder(var5);
          var7 = param2;
          while (var4_int > var7) {
            var8 = param0[var7];
            if (var8 != null) {
              discarded$0 = var6.append(var8);
              if (var9 != 0) {
                discarded$1 = var6.append("null");
              }
            } else {
              discarded$1 = var6.append("null");
            }
            var7++;
            if (var9 == 0) {
              continue;
            }
            break;
          }
          stackIn_32_0 = var6.toString();
          return stackIn_32_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_36_0 = var4_ref;
          stackIn_36_1 = new StringBuilder().append("da.E(");
          if (param0 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_36_0), ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final int getGroupRequestProgressPercent(int param0, int param1) {
        ArchiveRequest var3 = null;
        RuntimeException var3_ref = null;
        int var4 = 0;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = (ArchiveRequest) (this.field_j.findByKey(-121, (long)param1));
          if (null != var3) {
            stackIn_2_0 = var3.getProgressPercent(89);
            return stackIn_2_0;
          }
          var4 = -18 % ((-1 - param0) / 45);
          stackIn_4_0 = 0;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var3_ref), "da.J(" + param0 + ',' + param1 + ')');
        }
    }

    final static LobbyWidget getLobbyFriendListContent(byte param0) {
        RuntimeException var1 = null;
        LobbyWidget stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 >= -105) {
            CachedArchiveSource.clearArchiveAndMenuSupportReferences(65);
          }
          stackIn_4_0 = ValidationStatusWidget.field_bb.field_Fb;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "da.G(" + param0 + ')');
        }
    }

    final void pollBackgroundRequests(int param0) {
        ArchiveRequest discarded$1 = null;
        ArchiveRequest discarded$3 = null;
        ArchiveRequest discarded$0 = null;
        ArchiveRequest discarded$2 = null;
        int stackIn_23_0 = 0;
        int stackIn_23_1 = 0;
        int stackIn_67_0 = 0;
        int stackIn_67_1 = 0;
        int stackIn_96_0 = 0;
        int stackIn_96_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        ArchiveRequest var2 = null;
        RuntimeException var2_ref = null;
        IntrusiveNode var3 = null;
        int var4 = 0;
        int var5 = 0;
        IntrusiveNode var3Lifetime1;
        int stackIn_23_0Lifetime1;
        int stackIn_23_1Lifetime1;
        int stackIn_67_0Lifetime1;
        int stackIn_67_1Lifetime1;
        int var2_intLifetime1;
        int var4Lifetime1;
        var5 = Chess.field_G;
        try {
          regionExit1: {
            boolean decompiledFrameRemainder0 = true;
            if (this.field_t != null) {
              if (this.loadIndex(param0 ^ 108) == null) {
                return;
              }
              if (this.field_k) {
                var2_int = 1;
                var3 = this.field_t.beginBackward(-18110);
                scanLoop2: while (true) {
                  if (null != var3) {
                    var4 = (int)var3.key;
                    stackIn_23_0 = -1;
                    stackIn_23_1 = ~this.field_E[var4];
                    if (var5 != 0) {
                      if (stackIn_23_0 > stackIn_23_1) {
                        stackIn_96_0 = -1;
                        stackIn_96_1 = ~this.field_n.field_l[this.field_r];
                        break regionExit1;
                      }
                      break scanLoop2;
                    }
                    if (stackIn_23_0 == stackIn_23_1) {
                      discarded$1 = this.loadGroupRequest(var4, 1, (byte) 67);
                    }
                    if (0 == this.field_E[var4]) {
                      var2_int = 0;
                    } else {
                      var3.unlink(-2193);
                    }
                    var3 = this.field_t.nextBackward((byte) -114);
                    continue;
                  }
                  while (true) {
                    stackIn_23_0Lifetime1 = ~this.field_r;
                    stackIn_23_1Lifetime1 = ~this.field_n.field_l.length;
                    if (stackIn_23_0Lifetime1 <= stackIn_23_1Lifetime1) {
                      break;
                    }
                    stackIn_96_0 = -1;
                    stackIn_96_1 = ~this.field_n.field_l[this.field_r];
                    if (var5 != 0) {
                      break regionExit1;
                    }
                    if (stackIn_96_0 == stackIn_96_1) {
                      this.field_r = this.field_r + 1;
                      continue;
                    }
                    if (this.field_f.field_c >= 250) {
                      var2_int = 0;
                      break;
                    }
                    if (0 == this.field_E[this.field_r]) {
                      discarded$0 = this.loadGroupRequest(this.field_r, 1, (byte) 86);
                    }
                    if (0 == this.field_E[this.field_r]) {
                      var3 = new IntrusiveNode();
                      var3.key = (long)this.field_r;
                      this.field_t.addFirst(var3, (byte) -49);
                      var2_int = 0;
                    }
                    this.field_r = this.field_r + 1;
                  }
                  break;
                }
                if (var2_int != 0) {
                  this.field_k = false;
                  this.field_r = 0;
                }
                decompiledFrameRemainder0 = (var5 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (this.field_x) {
                  var2_intLifetime1 = 1;
                  var3Lifetime1 = this.field_t.beginBackward(param0 ^ -18112);
                  scanLoop3: while (true) {
                    if (var3Lifetime1 != null) {
                      var4Lifetime1 = (int)var3Lifetime1.key;
                      stackIn_67_0 = ~this.field_E[var4Lifetime1];
                      stackIn_67_1 = -2;
                      if (var5 != 0) {
                        if (stackIn_67_0 < stackIn_67_1) {
                          stackIn_96_0 = 0;
                          stackIn_96_1 = this.field_n.field_l[this.field_r];
                          break regionExit1;
                        }
                        break scanLoop3;
                      }
                      if (stackIn_67_0 != stackIn_67_1) {
                        discarded$3 = this.loadGroupRequest(var4Lifetime1, 2, (byte) 54);
                      }
                      if (this.field_E[var4Lifetime1] == 1) {
                        var3Lifetime1.unlink(param0 ^ -2195);
                      } else {
                        var2_intLifetime1 = 0;
                      }
                      var3Lifetime1 = this.field_t.nextBackward((byte) -117);
                      continue;
                    }
                    while (true) {
                      stackIn_67_0Lifetime1 = this.field_r;
                      stackIn_67_1Lifetime1 = this.field_n.field_l.length;
                      if (stackIn_67_0Lifetime1 >= stackIn_67_1Lifetime1) {
                        break;
                      }
                      stackIn_96_0 = 0;
                      stackIn_96_1 = this.field_n.field_l[this.field_r];
                      if (var5 != 0) {
                        break regionExit1;
                      }
                      if (stackIn_96_0 == stackIn_96_1) {
                        this.field_r = this.field_r + 1;
                        continue;
                      }
                      if (this.field_s.isPrefetchQueueFull(-21)) {
                        var2_intLifetime1 = 0;
                        break;
                      }
                      if (this.field_E[this.field_r] != 1) {
                        discarded$2 = this.loadGroupRequest(this.field_r, 2, (byte) 77);
                      }
                      if (1 != this.field_E[this.field_r]) {
                        var3Lifetime1 = new IntrusiveNode();
                        var3Lifetime1.key = (long)this.field_r;
                        this.field_t.addFirst(var3Lifetime1, (byte) 108);
                        var2_intLifetime1 = 0;
                      }
                      this.field_r = this.field_r + 1;
                    }
                    break;
                  }
                  if (var2_intLifetime1 != 0) {
                    this.field_x = false;
                    this.field_r = 0;
                  }
                  if (var5 != 0) {
                    this.field_t = null;
                  }
                } else {
                  this.field_t = null;
                }
              }
            }
            stackIn_96_0 = param0;
            stackIn_96_1 = 2;
          }
          if (stackIn_96_0 != stackIn_96_1) {
            this.prefetchAllGroups((byte) 1);
          }
          if (this.field_D &&
            ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) >= this.field_o) {
            var2 = (ArchiveRequest) (this.field_j.first(true));
            while (var2 != null) {
              if (var5 != 0) {
                return;
              }
              if (!var2.field_s ||
                var5 != 0) {
                if (!var2.field_q) {
                  var2.field_q = true;
                } else {
                  if (!var2.field_u) {
                    throw new RuntimeException();
                  }
                  var2.unlink(-2193);
                }
              }
              var2 = (ArchiveRequest) (this.field_j.next((byte) 124));
            }
            this.field_o = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) + 1000L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "da.A(" + param0 + ')');
        }
    }

    final static void openLobbyPlayerContextMenu(LobbyPlayerRow param0, int param1, int param2, int param3, int param4, ScrollableLobbyPanel param5, boolean param6) {
        LobbyContextMenuController var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7_ref = null;
        try {
          DirectByteStorage.createPlayerActionContextWithIntGuard(param0.field_Yb, param0.field_Lb, -122, param5, -1, param0, (int[]) null, -1, param0.field_Rb);
          LobbyMenuAndLeaderboardState.field_d.addPlayerTableActions(0, true);
          LobbyMenuAndLeaderboardState.field_d.addContactAndChatActions(17, (int[]) null, 0);
          LobbyMenuAndLeaderboardState.field_d.addReportPlayerAction(-32);
          if (param6) {
            field_C = (String[]) null;
          }
          var7 = LobbyMenuAndLeaderboardState.field_d;
          var8 = param4;
          var9 = param1;
          var10 = param2;
          var11 = param3;
          var7.field_b.layoutContextMenu(true, var8, var11, var9, var10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7_ref = decompiledCaughtException;
          stackIn_8_0 = var7_ref;
          stackIn_8_1 = new StringBuilder().append("da.L(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param6).append(')').toString());
        }
    }

    CachedArchiveSource(int param0, SectorCacheStore param1, SectorCacheStore param2, ArchiveNetworkClient param3, DiskCacheWorker param4, int param5, byte[] param6, int param7, boolean param8) {
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10 = null;
        this.field_j = new IntrusiveNodeHashTable(16);
        this.field_r = 0;
        this.field_i = new IntrusiveDeque();
        this.field_o = 0L;
        try {
          this.field_z = param1;
          this.field_v = param0;
          if (null == this.field_z) {
            this.field_k = false;
            if (Chess.field_G != 0) {
              this.field_k = true;
              this.field_t = new IntrusiveDeque();
            }
          } else {
            this.field_k = true;
            this.field_t = new IntrusiveDeque();
          }
          this.field_f = param4;
          this.field_D = param8;
          this.field_s = param3;
          this.field_h = param2;
          this.field_g = param7;
          this.field_u = param6;
          this.field_l = param5;
          if (null != this.field_h) {
            this.field_q = (ArchiveRequest) ((Object) this.field_f.readNow((byte) -111, this.field_v, this.field_h));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10 = decompiledCaughtException;
          stackIn_12_0 = var10;
          stackIn_12_1 = new StringBuilder().append("da.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param4 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param7).append(',').append(param8).append(')').toString());
        }
    }

    static {
        field_B = "This option is restricted. Your rating is currently <%0>.<br>Can you achieve the qualifying rating of <%1>?";
        field_C = new String[]{"Showing by rating", "Showing by win percentage"};
        field_m = new String[]{"Royalty", "Defender", "Quick Mover", "Safe Mover", "Pacifist", "Newcomer", "Challenger", "Victor", "Champion", "Master", "Samhain Sovereign"};
        field_p = -1;
        field_A = new String[16];
    }
}
