/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ArchiveNetworkClient {
    static int[] field_b;
    static String[] field_n;
    static int field_q;
    static String field_j;
    static String field_i;
    DualLinkDeque field_o;
    DualLinkDeque field_e;
    DualLinkDeque field_f;
    DualLinkDeque field_p;
    int field_m;
    PacketBuffer field_l;
    long field_d;
    byte field_k;
    volatile int field_c;
    PacketBuffer field_a;
    volatile int field_g;
    NetworkArchiveRequest field_h;

    final int getPriorityRequestCount(int param0) {
        if (param0 != 14562) {
          this.field_m = 121;
        }
        return this.field_o.size(-19099) + this.field_e.size(-19099);
    }

    final int getPrefetchRequestCount(int param0) {
        if (param0 != -3151) {
          this.field_p = (DualLinkDeque) null;
        }
        return this.field_f.size(-19099) + this.field_p.size(-19099);
    }

    final static void initializeLobbyGamePanels(String[] args, int param1, int param2, byte[] param3, String[] param4, ResourceArchive param5, int param6, String[][] param7, String[] param8, byte[] param9, String[][] param10, int param11, RgbSprite[][] param12, int[] param13, RgbSprite[][] param14) {
        LobbyTextIconWidget[] array$0 = null;
        LobbyTextIconWidget[] array$1 = null;
        LobbyTextIconWidget[] array$2 = null;
        int var19 = 0;
        LobbyWidget stackIn_6_0;
        LobbyWidget stackIn_6_1;
        long stackIn_6_2;
        LobbyWidget stackIn_6_3;
        LobbyWidget stackIn_7_0 = null;
        LobbyWidget stackIn_7_1 = null;
        String stackIn_7_4 = null;
        RuntimeException stackIn_78_0 = null;
        StringBuilder stackIn_78_1 = null;
        String stackIn_79_2 = null;
        StringBuilder stackIn_81_1 = null;
        String stackIn_82_2 = null;
        StringBuilder stackIn_84_1 = null;
        String stackIn_85_2 = null;
        StringBuilder stackIn_87_1 = null;
        String stackIn_88_2 = null;
        StringBuilder stackIn_90_1 = null;
        String stackIn_91_2 = null;
        StringBuilder stackIn_93_1 = null;
        String stackIn_94_2 = null;
        StringBuilder stackIn_96_1 = null;
        String stackIn_97_2 = null;
        StringBuilder stackIn_99_1 = null;
        String stackIn_100_2 = null;
        StringBuilder stackIn_102_1 = null;
        String stackIn_103_2 = null;
        StringBuilder stackIn_105_1 = null;
        String stackIn_106_2 = null;
        StringBuilder stackIn_108_1 = null;
        String stackIn_109_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var15 = null;
        LobbyWidget var16 = null;
        int var17_int = 0;
        LobbyWidget var17 = null;
        int var18 = 0;
        Object var19_ref = null;
        Object var20 = null;
        int var21 = 0;
        LobbyWidget var23 = null;
        LobbyWidget var24 = null;
        int var18Lifetime1;
        int var18Lifetime2;
        int var17_intLifetime1;
        int var17_intLifetime2;
        int var17_intLifetime3;
        int var17_intLifetime4;
        var21 = Chess.field_G;
        try {
          QuickChatAndLobbyAssets.field_a = param9;
          LobbyTableRow.field_qc = param7;
          FullscreenAndMenuSupport.field_f = param10;
          ChessMatchSession.field_q = param11;
          RegistrationAgreementPane.field_Q = param3;
          ContentTransitionDialog.field_pb = param4;
          MidiNoteMask.field_n = args;
          SocketConnector.field_d = param13;
          GzipInflater.field_e = param14;
          ClientContextException.field_b = param12;
          ConfirmedEmailAvailabilityValidator.field_m = param8;
          FieldValidationResult.field_c = param1;
          AccountAndArchiveBootstrapSupport.field_b = HighscorePlayerEntry.loadSpriteFramesByName(param5, "gameprivacy", param2 + 2993, "lobby");
          DualLinkDeque.field_c = HighscorePlayerEntry.loadSpriteFramesByName(param5, "ratedgame", 2993, "lobby");
          EmailSyntaxResult.field_c = HighscorePlayerEntry.loadSpriteFramesByName(param5, "opentome", 2993, "lobby");
          NoticeStyleAndSpriteSupport.field_c = HighscorePlayerEntry.loadSpriteFramesByName(param5, "allowspectators", param2 + 2993, "lobby");
          ModelResourceBase.field_a = new String[5];
          ModelResourceBase.field_a[4] = FrameAndChatAssets.field_g;
          ModelResourceBase.field_a[1] = LobbyOverlayState.field_c;
          ModelResourceBase.field_a[3] = AccountResultAndMouseInputState.field_f;
          ModelResourceBase.field_a[2] = QuickChatMenuSupport.field_a;
          ModelResourceBase.field_a[0] = LobbyScrollbar.field_Jb;
          ArrayWidgetContainer.field_G = new LobbyWidget(0L, (LobbyWidget) null);
          IndexedSpriteState.field_c = new LobbyWidget(0L, AccountSessionState.field_e, LobbyWidgetNode.field_s);
          ChessBoardState.field_c = new LobbyWidget(0L, DualLinkNode.field_j, IntrusiveDeque.field_e);
          LobbySelectionState.field_c = new ScrollableLobbyPanel(0L, new LobbyWidget(0L, (LobbyWidget) null), FrameTimer.field_b, Bzip2State.field_o);
          ArrayWidgetContainer.field_G.addChildWidget((byte) 123, IndexedSpriteState.field_c);
          if (AccountSessionState.field_c) {
            ArrayWidgetContainer.field_G.addChildWidget((byte) 127, ChessBoardState.field_c);
          }
          ArrayWidgetContainer.field_G.addChildWidget((byte) 123, LobbySelectionState.field_c);
          LobbySelectionState.field_c.field_Jb.inheritDefinedStyleProperties(EditableTextField.field_P, -2147483648);
          LobbySelectionState.field_c.field_Jb.field_cb = 1;
          var23 = LobbySelectionState.field_c.field_Jb;
          var24 = var23;
          var24.field_fb = 1;
          SoundCache.field_h = new LobbyWidget(0L, EditableTextField.field_P);
          SoundCache.field_h.field_fb = 1;
          LobbyTableRow.field_cc = new LobbyWidget(0L, LobbyAssetsAndRequests.field_h, LobbyChatMenuState.field_h.toUpperCase());
          LobbyCheckbox.field_Hb = new LobbyWidget((long)param2, DequeWidgetContainer.field_G, LogoMeshData.field_M.toUpperCase());
          LobbyActionAndArchiveSupport.field_a = new LobbyWidget(0L, DefaultTextWidgetRenderer.field_d);
          LobbyActionPackets.field_d = new LobbyWidget(0L, AccountSessionState.field_e, ByteArrayPoolSupport.field_b);
          FullscreenAndMenuSupport.field_b = new LobbyWidget(0L, DialogMessagePane.field_M, ChessScreenTransitionSupport.field_a);
          LobbyRosterAndInterfaceSupport.field_g = new LobbyWidget(0L, DialogMessagePane.field_M, IntrusiveDequeIterator.field_h);
          NanoFrameTimer.field_l = new LobbyWidget(0L, DialogMessagePane.field_M, ProgressReplyAndPointerSupport.field_l);
          ChatVisibilityAndAccountResultState.field_c = new LobbyWidget(0L, DialogMessagePane.field_M, LobbyOutputAndQuickChatSupport.field_d);
          ChatAndSpriteState.field_i = new LobbyWidget(0L, DualLinkNode.field_j, RegistrationAgreementPane.field_R);
          LobbyWidget.field_zb = new ScrollableLobbyPanel(0L, new LobbyWidget(0L, (LobbyWidget) null), FrameTimer.field_b, Bzip2State.field_o);
          ImageProducerRasterBuffer.field_l = new LobbyWidget(0L, StatefulWidgetRenderer.field_x, ClientContextException.field_c.toUpperCase());
          ImageProducerRasterBuffer.field_l.field_tb = AccountSessionState.field_c;
          stackIn_6_0 = null;
          stackIn_6_1 = null;
          stackIn_6_2 = 0L;
          stackIn_6_3 = StatefulWidgetRenderer.field_x;
          if (!AccountSessionState.field_c) {
            stackIn_7_0 = null;
            stackIn_7_1 = null;
            stackIn_7_4 = MusicPatchPcmStream.field_n;
          } else {
            stackIn_7_0 = null;
            stackIn_7_1 = null;
            stackIn_7_4 = AudioAndLogoMaterialSupport.field_f;
          }
          WidgetTextLinkRenderer.field_g = new LobbyWidget(stackIn_6_2, stackIn_6_3, ((String) (Object) stackIn_7_4).toUpperCase());
          AccountUiAndPackedDataSupport.field_c = new LobbyWidget(0L, (LobbyWidget) null);
          AccountUiAndPackedDataSupport.field_c.addChildWidget((byte) 127, LobbyCheckbox.field_Hb);
          AccountUiAndPackedDataSupport.field_c.addChildWidget((byte) 124, LobbyActionAndArchiveSupport.field_a);
          LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 126, LobbyActionPackets.field_d);
          LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 126, FullscreenAndMenuSupport.field_b);
          LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 124, LobbyRosterAndInterfaceSupport.field_g);
          if (AccountSessionState.field_c) {
            LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 126, NanoFrameTimer.field_l);
          }
          LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 124, ChatVisibilityAndAccountResultState.field_c);
          LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 125, ChatAndSpriteState.field_i);
          LobbyActionAndArchiveSupport.field_a.addChildWidget((byte) 125, LobbyWidget.field_zb);
          if (AccountSessionState.field_c) {
            AccountUiAndPackedDataSupport.field_c.addChildWidget((byte) 125, ImageProducerRasterBuffer.field_l);
          }
          AccountUiAndPackedDataSupport.field_c.addChildWidget((byte) 124, WidgetTextLinkRenderer.field_g);
          AgeValidator.field_o = new LobbyWidget(0L, EditableTextField.field_P);
          AgeValidator.field_o.field_cb = 0;
          AgeValidator.field_o.field_fb = 1;
          MenuSelectionInput.field_i = new LobbyWidget(0L, PacketBuffer.field_k, QuickChatParameterType.field_a.toUpperCase());
          AccountAndClientServiceSupport.field_c = new LobbyWidget(0L, ToggleCheckboxWidget.field_P);
          AccountAndClientServiceSupport.field_c.addChildWidget((byte) 127, AgeValidator.field_o);
          AccountAndClientServiceSupport.field_c.addChildWidget((byte) 123, MenuSelectionInput.field_i);
          HighscorePlayerEntry.field_b = new LobbyWidget(0L, FrameTimer.field_b);
          HighscorePlayerEntry.field_b.inheritDefinedStyleProperties(EditableTextField.field_P, -2147483648);
          var16 = HighscorePlayerEntry.field_b;
          HighscorePlayerEntry.field_b.field_cb = 1;
          var16.field_fb = 1;
          ChessScreenTransitionSupport.field_d = new LobbyWidget(0L, (LobbyWidget) null);
          PasswordLoginCredentials.field_j = new LobbyWidget(0L, EditableTextField.field_P);
          PasswordLoginCredentials.field_j.field_fb = 1;
          LobbyTableRow.field_vc = new LobbyWidget(0L, AccountSessionState.field_e, LobbyWidgetNode.field_s);
          ScrollableLobbyPanel.field_Ib = new LobbyWidget(0L, DualLinkNode.field_j, IntrusiveDeque.field_e);
          RichTextWidget.field_S = new ScrollableLobbyPanel(0L, new LobbyWidget(0L, (LobbyWidget) null), FrameTimer.field_b, Bzip2State.field_o);
          ChessScreenTransitionSupport.field_d.addChildWidget((byte) 127, PasswordLoginCredentials.field_j);
          ChessScreenTransitionSupport.field_d.addChildWidget((byte) 124, LobbyTableRow.field_vc);
          if (AccountSessionState.field_c) {
            ChessScreenTransitionSupport.field_d.addChildWidget((byte) 123, ScrollableLobbyPanel.field_Ib);
          }
          ChessScreenTransitionSupport.field_d.addChildWidget((byte) 125, RichTextWidget.field_S);
          LobbyAssetsAndRequests.field_d = new LobbyWidget(0L, LobbyAssetsAndRequests.field_h, IntrusiveNodeHashTable.field_f.toUpperCase());
          LobbyAssetsAndRequests.field_f = new LobbyWidget(0L, DequeWidgetContainer.field_G);
          ChatContextAndLeaderboardSupport.field_d = new LobbyWidget(0L, DefaultTextWidgetRenderer.field_d);
          DisplayNameSelectionPanel.field_M = new LobbyWidget(0L, TextFieldFrameRenderer.field_B, SocketArchiveNetworkClient.field_r.toUpperCase());
          RegistrationAgreementPane.field_P = new LobbyTextIconWidget[param6 + 4][];
          DefaultWidgetThemeSupport.field_c = new LobbyWidget[4 + param6];
          DefaultWidgetThemeSupport.field_c[0] = new LobbyWidget(0L, LobbyPlayerRow.field_Tb, Bzip2State.field_w);
          RegistrationAgreementPane.field_P[0] = new LobbyTextIconWidget[6];
          for (var17_int = 0; 5 > var17_int; var17_int++) {
            RegistrationAgreementPane.field_P[0][1 + var17_int] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, AccountAndArchiveBootstrapSupport.field_b[var17_int], ModelResourceBase.field_a[var17_int]);
          }
          if (2 <= SocketConnector.field_d.length) {
            DefaultWidgetThemeSupport.field_c[1] = new LobbyWidget(0L, LobbyPlayerRow.field_Tb, DisplayMode.field_h);
            array$0 = new LobbyTextIconWidget[1 + SocketConnector.field_d.length];
            RegistrationAgreementPane.field_P[1] = array$0;
            RegistrationAgreementPane.field_P[1][0] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) null, WhirlpoolHasher.field_k);
            for (var17_intLifetime1 = 0; var17_intLifetime1 < SocketConnector.field_d.length; var17_intLifetime1++) {
              RegistrationAgreementPane.field_P[1][var17_intLifetime1 + 1] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) null, Integer.toString(SocketConnector.field_d[var17_intLifetime1]));
            }
          }
          DefaultWidgetThemeSupport.field_c[2] = new LobbyWidget(0L, LobbyPlayerRow.field_Tb, DebouncedFieldValidator.field_d);
          RegistrationAgreementPane.field_P[2] = new LobbyTextIconWidget[]{new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) null, WhirlpoolHasher.field_k), new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, NoticeStyleAndSpriteSupport.field_c[0], HighscoreQuery.field_l), new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, NoticeStyleAndSpriteSupport.field_c[1], LobbyAndAccountResources.field_c)};
          if (ChessMatchSession.field_q > 1) {
            DefaultWidgetThemeSupport.field_c[3] = new LobbyWidget(0L, LobbyPlayerRow.field_Tb, AudioAndLogoMaterialSupport.field_a);
            array$1 = new LobbyTextIconWidget[ChessMatchSession.field_q + 1];
            RegistrationAgreementPane.field_P[3] = array$1;
            RegistrationAgreementPane.field_P[3][0] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) null, WhirlpoolHasher.field_k);
            for (var17_intLifetime2 = 0; ChessMatchSession.field_q > var17_intLifetime2; var17_intLifetime2++) {
              RegistrationAgreementPane.field_P[3][var17_intLifetime2 + 1] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) null, ContentTransitionDialog.field_pb[var17_intLifetime2]);
            }
          }
          for (var17_intLifetime3 = 0; var17_intLifetime3 < param6; var17_intLifetime3++) {
            DefaultWidgetThemeSupport.field_c[4 + var17_intLifetime3] = new LobbyWidget(0L, LobbyPlayerRow.field_Tb, MidiNoteMask.field_n[var17_intLifetime3]);
            array$2 = new LobbyTextIconWidget[ChatContextAndLeaderboardSupport.bitwiseAnd((int) RegistrationAgreementPane.field_Q[var17_intLifetime3], 255) + 1];
            RegistrationAgreementPane.field_P[var17_intLifetime3 + 4] = array$2;
            RegistrationAgreementPane.field_P[4 + var17_intLifetime3][0] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) null, WhirlpoolHasher.field_k);
            for (var18 = 0; (255 & RegistrationAgreementPane.field_Q[var17_intLifetime3]) > var18; var18++) {
              if (GzipInflater.field_e == null) {
                var19_ref = null;
              } else {
                if (GzipInflater.field_e[var17_intLifetime3] != null) {
                  var19_ref = GzipInflater.field_e[var17_intLifetime3][var18];
                } else {
                  var19_ref = null;
                }
              }
              if (LobbyTableRow.field_qc == null) {
                var20 = null;
              } else {
                if (null != LobbyTableRow.field_qc[var17_intLifetime3]) {
                  var20 = LobbyTableRow.field_qc[var17_intLifetime3][var18];
                } else {
                  var20 = null;
                }
              }
              RegistrationAgreementPane.field_P[4 + var17_intLifetime3][var18 + 1] = new LobbyTextIconWidget(0L, BufferedRandomAccessFile.field_f, (LobbyWidget) null, MarkerSliderRenderer.field_k, (RgbSprite) (var19_ref), (String) (var20));
            }
          }
          for (var17_intLifetime4 = 0; var17_intLifetime4 < 4 + param6; var17_intLifetime4++) {
            if (null != DefaultWidgetThemeSupport.field_c[var17_intLifetime4]) {
              DefaultWidgetThemeSupport.field_c[var17_intLifetime4].field_K = 11;
            }
            if (null != RegistrationAgreementPane.field_P[var17_intLifetime4]) {
              for (var18Lifetime1 = 0; RegistrationAgreementPane.field_P[var17_intLifetime4].length > var18Lifetime1; var18Lifetime1++) {
                if (RegistrationAgreementPane.field_P[var17_intLifetime4][var18Lifetime1] != null &&
                  RegistrationAgreementPane.field_P[var17_intLifetime4][var18Lifetime1].field_Hb != null) {
                  RegistrationAgreementPane.field_P[var17_intLifetime4][var18Lifetime1].field_Hb.field_K = 11;
                }
              }
            }
          }
          ProgressReplyAndPointerSupport.field_j = new LobbyWidget(0L, StatefulWidgetRenderer.field_x);
          ChessScreenController.field_g = new LobbyWidget(0L, StatefulWidgetRenderer.field_x);
          ActiveMusicStream.field_j = new LobbyWidget(0L, LobbyFrameAndArchiveSupport.field_c);
          ActiveMusicStream.field_j.inheritDefinedStyleProperties(EditableTextField.field_P, -2147483648);
          var17 = ActiveMusicStream.field_j;
          ActiveMusicStream.field_j.field_cb = 1;
          var17.field_fb = 1;
          BirthDateValidator.field_k = new LobbyWidget(0L, (LobbyWidget) null);
          BirthDateValidator.field_k.addChildWidget((byte) 126, LobbyAssetsAndRequests.field_f);
          BirthDateValidator.field_k.addChildWidget((byte) 126, ChatContextAndLeaderboardSupport.field_d);
          ChatContextAndLeaderboardSupport.field_d.addChildWidget((byte) 125, DisplayNameSelectionPanel.field_M);
          for (var18Lifetime2 = 0; var18Lifetime2 < param6 + 4; var18Lifetime2++) {
            if ((var18Lifetime2 != 1 ||
              !(SocketConnector.field_d.length < 2)) && (var18Lifetime2 != 3 ||
              !(1 >= ChessMatchSession.field_q))) {
              ChatContextAndLeaderboardSupport.field_d.addChildWidget((byte) 123, DefaultWidgetThemeSupport.field_c[var18Lifetime2]);
              for (var19 = 0; var19 < RegistrationAgreementPane.field_P[var18Lifetime2].length; var19++) {
                if (RegistrationAgreementPane.field_P[var18Lifetime2][var19] != null) {
                  ChatContextAndLeaderboardSupport.field_d.addChildWidget((byte) 123, RegistrationAgreementPane.field_P[var18Lifetime2][var19]);
                }
              }
            }
          }
          BirthDateValidator.field_k.addChildWidget((byte) 123, ProgressReplyAndPointerSupport.field_j);
          BirthDateValidator.field_k.addChildWidget((byte) 123, ChessScreenController.field_g);
          BirthDateValidator.field_k.addChildWidget((byte) 126, ActiveMusicStream.field_j);
          LobbyChatMenuState.field_f = new LobbyWidget(0L, PendingProgressSubmission.field_s, AccountNameAvailabilityValidator.field_v.toUpperCase());
          BufferedSocket.field_d = new LobbyWidget(0L, PacketBuffer.field_k, ChatAndSpriteState.field_f.toUpperCase());
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var15 = decompiledCaughtException;
          stackIn_78_0 = var15;
          stackIn_78_1 = new StringBuilder().append("wm.K(");
          if (args == null) {
            stackIn_79_2 = "null";
          } else {
            stackIn_79_2 = "{...}";
          }
          stackIn_81_1 = ((StringBuilder) (Object) stackIn_78_1).append(stackIn_79_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_82_2 = "null";
          } else {
            stackIn_82_2 = "{...}";
          }
          stackIn_84_1 = ((StringBuilder) (Object) stackIn_81_1).append(stackIn_82_2).append(',');
          if (param4 == null) {
            stackIn_85_2 = "null";
          } else {
            stackIn_85_2 = "{...}";
          }
          stackIn_87_1 = ((StringBuilder) (Object) stackIn_84_1).append(stackIn_85_2).append(',');
          if (param5 == null) {
            stackIn_88_2 = "null";
          } else {
            stackIn_88_2 = "{...}";
          }
          stackIn_90_1 = ((StringBuilder) (Object) stackIn_87_1).append(stackIn_88_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_91_2 = "null";
          } else {
            stackIn_91_2 = "{...}";
          }
          stackIn_93_1 = ((StringBuilder) (Object) stackIn_90_1).append(stackIn_91_2).append(',');
          if (param8 == null) {
            stackIn_94_2 = "null";
          } else {
            stackIn_94_2 = "{...}";
          }
          stackIn_96_1 = ((StringBuilder) (Object) stackIn_93_1).append(stackIn_94_2).append(',');
          if (param9 == null) {
            stackIn_97_2 = "null";
          } else {
            stackIn_97_2 = "{...}";
          }
          stackIn_99_1 = ((StringBuilder) (Object) stackIn_96_1).append(stackIn_97_2).append(',');
          if (param10 == null) {
            stackIn_100_2 = "null";
          } else {
            stackIn_100_2 = "{...}";
          }
          stackIn_102_1 = ((StringBuilder) (Object) stackIn_99_1).append(stackIn_100_2).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_103_2 = "null";
          } else {
            stackIn_103_2 = "{...}";
          }
          stackIn_105_1 = ((StringBuilder) (Object) stackIn_102_1).append(stackIn_103_2).append(',');
          if (param13 == null) {
            stackIn_106_2 = "null";
          } else {
            stackIn_106_2 = "{...}";
          }
          stackIn_108_1 = ((StringBuilder) (Object) stackIn_105_1).append(stackIn_106_2).append(',');
          if (param14 == null) {
            stackIn_109_2 = "null";
          } else {
            stackIn_109_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_78_0), ((StringBuilder) (Object) stackIn_108_1).append(stackIn_109_2).append(')').toString());
        }
    }

    abstract void close(byte param0);

    final boolean isPrefetchQueueFull(int param0) {
        if (param0 != -21) {
          this.field_g = -23;
        }
        return this.getPrefetchRequestCount(-3151) >= 20 ? true : false;
    }

    abstract boolean pollNetwork(int param0);

    final boolean isPriorityQueueFull(boolean param0) {
        if (!param0) {
          Object var3 = (Object) null;
          this.attachSocket((byte) 24, (Object) null, false);
        }
        return 20 <= this.getPriorityRequestCount(14562) ? true : false;
    }

    abstract void resetAfterValidationFailure(int param0);

    final static int encodeCp1252Subsequence(int param0, int param1, CharSequence param2, int param3, byte[] param4, byte param5) {
        int var7 = 0;
        int stackIn_69_0 = 0;
        RuntimeException stackIn_72_0 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        StringBuilder stackIn_75_1 = null;
        String stackIn_76_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var8 = 0;
        int var9 = 0;
        byte[] var10 = null;
        var9 = Chess.field_G;
        try {
          var6_int = -param1 + param0;
          for (var7 = 0; var7 < var6_int; var7++) {
            {
              var8 = param2.charAt(var7 + param1);
              if ((var8 <= 0 ||
                var8 >= 128) && (var8 < 160 ||
                255 < var8)) {
                switch (var8) {
                  case 8364:
                    param4[param3 + var7] = (byte)-128;
                    break;
                  case 8218:
                    param4[param3 + var7] = (byte)-126;
                    break;
                  case 402:
                    param4[param3 + var7] = (byte)-125;
                    break;
                  case 8222:
                    param4[param3 + var7] = (byte)-124;
                    break;
                  case 8230:
                    param4[var7 + param3] = (byte)-123;
                    break;
                  case 8224:
                    param4[var7 + param3] = (byte)-122;
                    break;
                  case 8225:
                    param4[param3 + var7] = (byte)-121;
                    break;
                  case 710:
                    param4[var7 + param3] = (byte)-120;
                    break;
                  case 8240:
                    param4[var7 + param3] = (byte)-119;
                    break;
                  case 352:
                    param4[var7 + param3] = (byte)-118;
                    break;
                  case 8249:
                    param4[var7 + param3] = (byte)-117;
                    break;
                  case 338:
                    param4[var7 + param3] = (byte)-116;
                    break;
                  case 381:
                    param4[var7 + param3] = (byte)-114;
                    break;
                  case 8216:
                    param4[var7 + param3] = (byte)-111;
                    break;
                  case 8217:
                    param4[var7 + param3] = (byte)-110;
                    break;
                  case 8220:
                    param4[param3 + var7] = (byte)-109;
                    break;
                  case 8221:
                    param4[var7 + param3] = (byte)-108;
                    break;
                  case 8226:
                    param4[var7 + param3] = (byte)-107;
                    break;
                  case 8211:
                    param4[param3 + var7] = (byte)-106;
                    break;
                  case 8212:
                    param4[param3 + var7] = (byte)-105;
                    break;
                  case 732:
                    param4[param3 + var7] = (byte)-104;
                    break;
                  case 8482:
                    param4[param3 + var7] = (byte)-103;
                    break;
                  case 353:
                    param4[param3 + var7] = (byte)-102;
                    break;
                  case 8250:
                    param4[var7 + param3] = (byte)-101;
                    break;
                  case 339:
                    param4[var7 + param3] = (byte)-100;
                    break;
                  case 382:
                    param4[var7 + param3] = (byte)-98;
                    break;
                  default:
                    param4[var7 + param3] = (byte)63;
                    break;
                  case 376:
                    param4[var7 + param3] = (byte)-97;
                    break;
                }
              } else {
                param4[param3 + var7] = (byte)var8;
              }
            }
          }
          if (param5 != -122) {
            var10 = (byte[]) null;
            ArchiveNetworkClient.encodeCp1252Subsequence(125, 112, (CharSequence) null, -124, (byte[]) null, (byte) 94);
          }
          stackIn_69_0 = var6_int;
          return stackIn_69_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_72_0 = var6;
          stackIn_72_1 = new StringBuilder().append("wm.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          stackIn_75_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_72_0), ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_j = null;
        field_i = null;
        if (param0 != -108) {
          return;
        }
        field_b = null;
    }

    abstract void attachSocket(byte param0, Object param1, boolean param2);

    final NetworkArchiveRequest enqueueRequest(int param0, int param1, byte param2, boolean param3, int param4) {
        long var6 = ((long)param1 << 32) + (long)param4;
        NetworkArchiveRequest var8 = new NetworkArchiveRequest();
        if (param0 <= 84) {
          return (NetworkArchiveRequest) null;
        }
        var8.secondaryKey = var6;
        var8.field_u = param3 ? true : false;
        var8.field_x = param2;
        if (!param3) {
          if (!(this.getPrefetchRequestCount(-3151) < 20)) {
            throw new RuntimeException();
          }
          this.field_f.addLast(0, var8);
        } else {
          if (this.getPriorityRequestCount(14562) >= 20) {
            throw new RuntimeException();
          }
          this.field_o.addLast(0, var8);
        }
        return var8;
    }

    ArchiveNetworkClient() {
        this.field_o = new DualLinkDeque();
        this.field_e = new DualLinkDeque();
        this.field_f = new DualLinkDeque();
        this.field_p = new DualLinkDeque();
        this.field_l = new PacketBuffer(6);
        this.field_k = (byte) 0;
        this.field_g = 0;
        this.field_c = 0;
        this.field_a = new PacketBuffer(10);
    }

    static {
        field_j = "Some players haven't unlocked the currently selected game options.<br>Please view the '<%0>' tab on the left for details.";
        field_i = "<br><br>Welcome to Chess! The main objective of chess is to put your opponent's king into a position where, regardless of what it does, it can be taken on the next turn.<br><br>To move pieces: first, select the piece you want to move by clicking on it, then click on the square you want to move it to.<br><br>If you change your mind about moving the piece you have selected, or select a piece by accident, click on it again to deselect it.<br><br>The board can be shown in either 2D or 3D. In 2D mode, the board is viewed from above. In 3D mode, the board can be rotated by pressing the arrow keys on the keyboard, clicking the arrow buttons on the screen, or by right-clicking on the board and dragging.<br><br>For more information, please choose a topic from the menu.";
        field_n = new String[]{"Connecting to update server", "Verbinde mit Aktualisierungsserver", "Connexion au serveur de mise à jour", "Conectando ao servidor de atualização", "Met updateserver verbinden", "Connecting to update server (untranslated)"};
        field_q = 0;
    }
}
