/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingProgressBar {
    private Sprite field_e;
    private Sprite field_c;
    int field_d;
    private int field_b;
    static UiPanel field_a;

    final static void initializeLobbyGamePanels(int param0, Sprite[][] param1, int param2, String[][] param3, Sprite[][] param4, String[] param5, String[] param6, int param7, String[][] param8, int param9, int[] param10, String[] param11, byte[] param12, byte[] param13, Archive param14) {
        IconLabelWidget[] array$0 = null;
        IconLabelWidget[] array$1 = null;
        IconLabelWidget[] array$2 = null;
        int var19 = 0;
        UiPanel stackIn_6_0;
        UiPanel stackIn_6_1;
        long stackIn_6_2;
        UiPanel stackIn_6_3;
        UiPanel stackIn_7_0 = null;
        UiPanel stackIn_7_1 = null;
        String stackIn_7_4 = null;
        RuntimeException stackIn_75_0 = null;
        StringBuilder stackIn_75_1 = null;
        String stackIn_76_2 = null;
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
        RuntimeException decompiledCaughtException = null;
        RuntimeException var15 = null;
        UiPanel var16 = null;
        int var17_int = 0;
        UiPanel var17 = null;
        int var18 = 0;
        Object var19_ref = null;
        Object var20 = null;
        int var21 = 0;
        UiPanel var23 = null;
        UiPanel var24 = null;
        int var18Lifetime1;
        int var18Lifetime2;
        int var17_intLifetime1;
        int var17_intLifetime2;
        int var17_intLifetime3;
        int var17_intLifetime4;
        var21 = Vertigo2.field_L ? 1 : 0;
        try {
          VerticalGradientTextureFilter.field_z = param2;
          MusicPatchEnvelope.field_p = param5;
          LobbyConnectionState.field_c = param11;
          TextureDrawingPrimitive.field_c = param4;
          StrongCacheEntry.field_G = param12;
          RandomLineTextureFilter.field_C = param6;
          MatchingFieldValidator.field_m = param3;
          LobbyPreviewResources.field_d = param1;
          AnimatedMenuBackdrop.field_f = param8;
          PlayerNameAndMenuSupport.field_a = param10;
          SecondaryNodeHashTable.field_c = param13;
          ResizableModalDialog.field_O = param0;
          SocketArchiveNetworkClient.field_r = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param14, "lobby", "gameprivacy", true);
          DisplayNameSelectionPanel.field_I = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param14, "lobby", "ratedgame", true);
          LobbyInitializationAndMath.field_c = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param14, "lobby", "opentome", true);
          MedalTimeAndNameStatus.field_a = SpriteArchiveAndClientClock.loadRgbSpriteFramesByName(param14, "lobby", "allowspectators", true);
          AccountNameAndModeSupport.field_c = new String[5];
          AccountNameAndModeSupport.field_c[1] = DiskCacheWorker.field_k;
          AccountNameAndModeSupport.field_c[0] = StatusMessageDialogSupport.field_x;
          AccountNameAndModeSupport.field_c[2] = QueuedPlayerSlot.field_q;
          AccountNameAndModeSupport.field_c[4] = IntHashTable.field_g;
          AccountNameAndModeSupport.field_c[3] = QuickChatParameterType.field_b;
          BufferedRandomAccessFile.field_j = new UiPanel(0L, (UiPanel) null);
          CurveTextureFilter.field_C = new UiPanel((long)param9, MidiPcmStream.field_t, LevelCompletionAndScoreResources.field_c);
          ArchiveRequest.field_v = new UiPanel(0L, MouseInputHandler.field_a, RangeMaskTextureFilter.field_D);
          LobbyTabAndPlayerListState.field_f = new ScrollableWidgetPane(0L, new UiPanel(0L, (UiPanel) null), LobbyStyleAndMessageResources.field_c, BrickPatternTextureFilter.field_H);
          BufferedRandomAccessFile.field_j.addChildWidget(CurveTextureFilter.field_C, 118);
          if (MidiPcmStream.field_S) {
            BufferedRandomAccessFile.field_j.addChildWidget(ArchiveRequest.field_v, 121);
          }
          BufferedRandomAccessFile.field_j.addChildWidget(LobbyTabAndPlayerListState.field_f, 123);
          LobbyTabAndPlayerListState.field_f.field_Lb.inheritDefinedStyleProperties(AccountRequestState.field_b, param9 - 27);
          LobbyTabAndPlayerListState.field_f.field_Lb.field_ab = 1;
          var23 = LobbyTabAndPlayerListState.field_f.field_Lb;
          var24 = var23;
          var24.field_O = 1;
          LoginFlowResources.field_c = new UiPanel(0L, AccountRequestState.field_b);
          LoginFlowResources.field_c.field_O = 1;
          DirectByteStorage.field_j = new UiPanel(0L, ByteArrayPoolSupport.field_b, RichTextLayout.field_x.toUpperCase());
          EmailLocalPartValidation.field_s = new UiPanel(0L, IncomingGamePacketReader.field_q, MouseWheelInput.field_j.toUpperCase());
          LobbyTabAndPlayerListState.field_b = new UiPanel(0L, SharedPanelAndClientSettingsResources.field_b);
          PauseMenuResources.field_a = new UiPanel(0L, MidiPcmStream.field_t, MusicPatchNode.field_u);
          ColorImageRowEntry.field_n = new UiPanel(0L, TabbedWidgetPane.field_Ib, ProceduralTextureGraph.field_B);
          QuickChatParameterType.field_f = new UiPanel(0L, TabbedWidgetPane.field_Ib, MenuSelectionCursor.field_h);
          GamePanelPresentation.field_b = new UiPanel(0L, TabbedWidgetPane.field_Ib, SecondaryNodeHashTable.field_j);
          SocialListPlayerRow.field_Nb = new UiPanel(0L, TabbedWidgetPane.field_Ib, ClampTextureFilter.field_C);
          MouseInputHandler.field_b = new UiPanel(0L, MouseInputHandler.field_a, ChatPanelSetup.field_a);
          CachedArchiveSource.field_v = new ScrollableWidgetPane(0L, new UiPanel(0L, (UiPanel) null), LobbyStyleAndMessageResources.field_c, BrickPatternTextureFilter.field_H);
          PlayerContextMenu.field_h = new UiPanel(0L, SpriteState.field_u, LobbyTabAndPlayerListState.field_c.toUpperCase());
          PlayerContextMenu.field_h.field_lb = MidiPcmStream.field_S;
          stackIn_6_0 = null;
          stackIn_6_1 = null;
          stackIn_6_2 = 0L;
          stackIn_6_3 = SpriteState.field_u;
          if (MidiPcmStream.field_S) {
            stackIn_7_0 = null;
            stackIn_7_1 = null;
            stackIn_7_4 = HighscoreSummaryRow.field_d;
          } else {
            stackIn_7_0 = null;
            stackIn_7_1 = null;
            stackIn_7_4 = ColorGradientTextureFilter.field_C;
          }
          FixedCapacityNodeCache.field_f = new UiPanel(stackIn_6_2, stackIn_6_3, ((String) (Object) stackIn_7_4).toUpperCase());
          QuickChatCategoryDefinition.field_A = new UiPanel(0L, (UiPanel) null);
          QuickChatCategoryDefinition.field_A.addChildWidget(EmailLocalPartValidation.field_s, 123);
          QuickChatCategoryDefinition.field_A.addChildWidget(LobbyTabAndPlayerListState.field_b, 125);
          LobbyTabAndPlayerListState.field_b.addChildWidget(PauseMenuResources.field_a, param9 + 124);
          LobbyTabAndPlayerListState.field_b.addChildWidget(ColorImageRowEntry.field_n, 120);
          LobbyTabAndPlayerListState.field_b.addChildWidget(QuickChatParameterType.field_f, param9 ^ 121);
          if (MidiPcmStream.field_S) {
            LobbyTabAndPlayerListState.field_b.addChildWidget(GamePanelPresentation.field_b, 125);
          }
          LobbyTabAndPlayerListState.field_b.addChildWidget(SocialListPlayerRow.field_Nb, 122);
          LobbyTabAndPlayerListState.field_b.addChildWidget(MouseInputHandler.field_b, 120);
          LobbyTabAndPlayerListState.field_b.addChildWidget(CachedArchiveSource.field_v, 123);
          if (MidiPcmStream.field_S) {
            QuickChatCategoryDefinition.field_A.addChildWidget(PlayerContextMenu.field_h, 118);
          }
          QuickChatCategoryDefinition.field_A.addChildWidget(FixedCapacityNodeCache.field_f, param9 + 123);
          DialogMessagePane.field_I = new UiPanel(0L, AccountRequestState.field_b);
          DialogMessagePane.field_I.field_ab = 0;
          DialogMessagePane.field_I.field_O = 1;
          MenuProjectionAndPointerState.field_c = new UiPanel(0L, LevelScoreSubmission.field_t, LinearRemapTextureFilter.field_y.toUpperCase());
          ReflectionCheckRequest.field_v = new UiPanel(0L, PlayerAvatarRenderer.field_D);
          ReflectionCheckRequest.field_v.addChildWidget(DialogMessagePane.field_I, 118);
          ReflectionCheckRequest.field_v.addChildWidget(MenuProjectionAndPointerState.field_c, 119);
          ViewportAndTextDrawing.field_a = new UiPanel(0L, LobbyStyleAndMessageResources.field_c);
          ViewportAndTextDrawing.field_a.inheritDefinedStyleProperties(AccountRequestState.field_b, -83);
          var16 = ViewportAndTextDrawing.field_a;
          ViewportAndTextDrawing.field_a.field_ab = 1;
          var16.field_O = 1;
          DebouncedFieldValidator.field_g = new UiPanel(0L, (UiPanel) null);
          CrossPatternTextureFilter.field_D = new UiPanel(0L, AccountRequestState.field_b);
          CrossPatternTextureFilter.field_D.field_O = 1;
          StartupLogoLightingResources.field_a = new UiPanel(0L, MidiPcmStream.field_t, LevelCompletionAndScoreResources.field_c);
          ClampTextureFilter.field_z = new UiPanel(0L, MouseInputHandler.field_a, RangeMaskTextureFilter.field_D);
          RoomPlayerListAndSpriteSupport.field_d = new ScrollableWidgetPane(0L, new UiPanel(0L, (UiPanel) null), LobbyStyleAndMessageResources.field_c, BrickPatternTextureFilter.field_H);
          DebouncedFieldValidator.field_g.addChildWidget(CrossPatternTextureFilter.field_D, 118);
          DebouncedFieldValidator.field_g.addChildWidget(StartupLogoLightingResources.field_a, param9 + 125);
          if (MidiPcmStream.field_S) {
            DebouncedFieldValidator.field_g.addChildWidget(ClampTextureFilter.field_z, 119);
          }
          DebouncedFieldValidator.field_g.addChildWidget(RoomPlayerListAndSpriteSupport.field_d, 124);
          DisplayNameSelectionPanel.field_G = new UiPanel(0L, ByteArrayPoolSupport.field_b, MeshRasterAndLobbyResources.field_a.toUpperCase());
          QuickChatCategoryDefinition.field_x = new UiPanel(0L, IncomingGamePacketReader.field_q);
          PixelCacheSlot.field_s = new UiPanel(0L, SharedPanelAndClientSettingsResources.field_b);
          SpriteOffsetsAndLobbyNotice.field_b = new UiPanel(0L, LobbyAndLoginResources.field_f, GameOptionsAndLoadingMessages.field_c.toUpperCase());
          IterableNodeHashTable.field_h = new UiPanel[4 + param7];
          LabeledWidgetContainer.field_S = new IconLabelWidget[param7 + 4][];
          IterableNodeHashTable.field_h[0] = new UiPanel(0L, ChatPanelSetup.field_e, PlayerState.field_b);
          LabeledWidgetContainer.field_S[0] = new IconLabelWidget[6];
          for (var17_int = 0; var17_int < 5; var17_int++) {
            LabeledWidgetContainer.field_S[0][1 + var17_int] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, SocketArchiveNetworkClient.field_r[var17_int], AccountNameAndModeSupport.field_c[var17_int]);
          }
          if (PlayerNameAndMenuSupport.field_a.length >= 2) {
            IterableNodeHashTable.field_h[1] = new UiPanel(0L, ChatPanelSetup.field_e, MusicPatchPcmStream.field_v);
            array$0 = new IconLabelWidget[PlayerNameAndMenuSupport.field_a.length + 1];
            LabeledWidgetContainer.field_S[1] = array$0;
            LabeledWidgetContainer.field_S[1][0] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) null, IncomingPlayerInputBatch.field_r);
            for (var17_intLifetime1 = 0; var17_intLifetime1 < PlayerNameAndMenuSupport.field_a.length; var17_intLifetime1++) {
              LabeledWidgetContainer.field_S[1][var17_intLifetime1 + 1] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) null, Integer.toString(PlayerNameAndMenuSupport.field_a[var17_intLifetime1]));
            }
          }
          IterableNodeHashTable.field_h[2] = new UiPanel(0L, ChatPanelSetup.field_e, ChatHistoryAndClientUi.field_f);
          LabeledWidgetContainer.field_S[2] = new IconLabelWidget[]{new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) null, IncomingPlayerInputBatch.field_r), new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, MedalTimeAndNameStatus.field_a[0], CampaignProgressUpdate.field_w), new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, MedalTimeAndNameStatus.field_a[1], ProxyAuthenticationRequiredException.field_h)};
          if (ResizableModalDialog.field_O > 1) {
            IterableNodeHashTable.field_h[3] = new UiPanel(0L, ChatPanelSetup.field_e, ArrayWidgetContainer.field_H);
            array$1 = new IconLabelWidget[1 + ResizableModalDialog.field_O];
            LabeledWidgetContainer.field_S[3] = array$1;
            LabeledWidgetContainer.field_S[3][0] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) null, IncomingPlayerInputBatch.field_r);
            for (var17_intLifetime2 = 0; var17_intLifetime2 < ResizableModalDialog.field_O; var17_intLifetime2++) {
              LabeledWidgetContainer.field_S[3][var17_intLifetime2 + 1] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) null, MusicPatchEnvelope.field_p[var17_intLifetime2]);
            }
          }
          for (var17_intLifetime3 = 0; var17_intLifetime3 < param7; var17_intLifetime3++) {
            IterableNodeHashTable.field_h[var17_intLifetime3 + 4] = new UiPanel(0L, ChatPanelSetup.field_e, RandomLineTextureFilter.field_C[var17_intLifetime3]);
            array$2 = new IconLabelWidget[PlayerContextMenu.bitwiseAnd((int) StrongCacheEntry.field_G[var17_intLifetime3], 255) + 1];
            LabeledWidgetContainer.field_S[var17_intLifetime3 + 4] = array$2;
            LabeledWidgetContainer.field_S[4 + var17_intLifetime3][0] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) null, IncomingPlayerInputBatch.field_r);
            for (var18 = 0; (255 & StrongCacheEntry.field_G[var17_intLifetime3]) > var18; var18++) {
              if (LobbyPreviewResources.field_d != null) {
                if (LobbyPreviewResources.field_d[var17_intLifetime3] == null) {
                  var19_ref = null;
                } else {
                  var19_ref = LobbyPreviewResources.field_d[var17_intLifetime3][var18];
                }
              } else {
                var19_ref = null;
              }
              if (null != MatchingFieldValidator.field_m) {
                if (MatchingFieldValidator.field_m[var17_intLifetime3] == null) {
                  var20 = null;
                } else {
                  var20 = MatchingFieldValidator.field_m[var17_intLifetime3][var18];
                }
              } else {
                var20 = null;
              }
              LabeledWidgetContainer.field_S[4 + var17_intLifetime3][1 + var18] = new IconLabelWidget(0L, GameplayScreen.field_l, (UiPanel) null, LobbyTabAndPlayerListState.field_e, (Sprite) (var19_ref), (String) (var20));
            }
          }
          for (var17_intLifetime4 = 0; var17_intLifetime4 < param7 + 4; var17_intLifetime4++) {
            if (IterableNodeHashTable.field_h[var17_intLifetime4] != null) {
              IterableNodeHashTable.field_h[var17_intLifetime4].field_qb = 11;
            }
            if (null != LabeledWidgetContainer.field_S[var17_intLifetime4]) {
              for (var18Lifetime1 = 0; var18Lifetime1 < LabeledWidgetContainer.field_S[var17_intLifetime4].length; var18Lifetime1++) {
                if (LabeledWidgetContainer.field_S[var17_intLifetime4][var18Lifetime1] != null &&
                  null != LabeledWidgetContainer.field_S[var17_intLifetime4][var18Lifetime1].field_Jb) {
                  LabeledWidgetContainer.field_S[var17_intLifetime4][var18Lifetime1].field_Jb.field_qb = 11;
                }
              }
            }
          }
          GameMenuScreen.field_f = new UiPanel(0L, SpriteState.field_u);
          OutgoingPlayerInputQueue.field_g = new UiPanel(0L, SpriteState.field_u);
          ColorImageRowCache.field_f = new UiPanel(0L, RichTextWidget.field_N);
          ColorImageRowCache.field_f.inheritDefinedStyleProperties(AccountRequestState.field_b, -86);
          var17 = ColorImageRowCache.field_f;
          ColorImageRowCache.field_f.field_ab = 1;
          var17.field_O = 1;
          LobbyTabLayout.field_c = new UiPanel(0L, (UiPanel) null);
          LobbyTabLayout.field_c.addChildWidget(QuickChatCategoryDefinition.field_x, 120);
          LobbyTabLayout.field_c.addChildWidget(PixelCacheSlot.field_s, 118);
          PixelCacheSlot.field_s.addChildWidget(SpriteOffsetsAndLobbyNotice.field_b, 121);
          for (var18Lifetime2 = 0; 4 + param7 > var18Lifetime2; var18Lifetime2++) {
            if ((1 != var18Lifetime2 ||
              !(PlayerNameAndMenuSupport.field_a.length < 2)) && (var18Lifetime2 != 3 ||
              !(ResizableModalDialog.field_O <= 1))) {
              PixelCacheSlot.field_s.addChildWidget(IterableNodeHashTable.field_h[var18Lifetime2], param9 + 121);
              for (var19 = 0; LabeledWidgetContainer.field_S[var18Lifetime2].length > var19; var19++) {
                if (LabeledWidgetContainer.field_S[var18Lifetime2][var19] != null) {
                  PixelCacheSlot.field_s.addChildWidget(LabeledWidgetContainer.field_S[var18Lifetime2][var19], 123);
                }
              }
            }
          }
          LobbyTabLayout.field_c.addChildWidget(GameMenuScreen.field_f, 119);
          LobbyTabLayout.field_c.addChildWidget(OutgoingPlayerInputQueue.field_g, 123);
          LobbyTabLayout.field_c.addChildWidget(ColorImageRowCache.field_f, 118);
          ProceduralTextureGraph.field_x = new UiPanel(0L, TextureOperator.field_s, FixedPointTrigAndRasterSupport.field_g.toUpperCase());
          Vertigo2.field_M = new UiPanel(0L, LevelScoreSubmission.field_t, DateInputWidget.field_I.toUpperCase());
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var15 = decompiledCaughtException;
          stackIn_75_0 = var15;
          stackIn_75_1 = new StringBuilder().append("ha.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          stackIn_78_1 = ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_79_2 = "null";
          } else {
            stackIn_79_2 = "{...}";
          }
          stackIn_81_1 = ((StringBuilder) (Object) stackIn_78_1).append(stackIn_79_2).append(',');
          if (param4 == null) {
            stackIn_82_2 = "null";
          } else {
            stackIn_82_2 = "{...}";
          }
          stackIn_84_1 = ((StringBuilder) (Object) stackIn_81_1).append(stackIn_82_2).append(',');
          if (param5 == null) {
            stackIn_85_2 = "null";
          } else {
            stackIn_85_2 = "{...}";
          }
          stackIn_87_1 = ((StringBuilder) (Object) stackIn_84_1).append(stackIn_85_2).append(',');
          if (param6 == null) {
            stackIn_88_2 = "null";
          } else {
            stackIn_88_2 = "{...}";
          }
          stackIn_90_1 = ((StringBuilder) (Object) stackIn_87_1).append(stackIn_88_2).append(',').append(param7).append(',');
          if (param8 == null) {
            stackIn_91_2 = "null";
          } else {
            stackIn_91_2 = "{...}";
          }
          stackIn_93_1 = ((StringBuilder) (Object) stackIn_90_1).append(stackIn_91_2).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_94_2 = "null";
          } else {
            stackIn_94_2 = "{...}";
          }
          stackIn_96_1 = ((StringBuilder) (Object) stackIn_93_1).append(stackIn_94_2).append(',');
          if (param11 == null) {
            stackIn_97_2 = "null";
          } else {
            stackIn_97_2 = "{...}";
          }
          stackIn_99_1 = ((StringBuilder) (Object) stackIn_96_1).append(stackIn_97_2).append(',');
          if (param12 == null) {
            stackIn_100_2 = "null";
          } else {
            stackIn_100_2 = "{...}";
          }
          stackIn_102_1 = ((StringBuilder) (Object) stackIn_99_1).append(stackIn_100_2).append(',');
          if (param13 == null) {
            stackIn_103_2 = "null";
          } else {
            stackIn_103_2 = "{...}";
          }
          stackIn_105_1 = ((StringBuilder) (Object) stackIn_102_1).append(stackIn_103_2).append(',');
          if (param14 == null) {
            stackIn_106_2 = "null";
          } else {
            stackIn_106_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_75_0), ((StringBuilder) (Object) stackIn_105_1).append(stackIn_106_2).append(')').toString());
        }
    }

    final static void advanceLobbyPanelClosingTransitions(byte param0) {
        int var2;
        var2 = Vertigo2.field_L ? 1 : 0;
        if (ArchiveRequest.field_y > 0) {
          ArchiveRequest.field_y = ArchiveRequest.field_y - 1;
        } else {
          if (0 < NumericDateInputWidget.field_P) {
            NumericDateInputWidget.field_P = NumericDateInputWidget.field_P - 1;
          } else {
            if (0 < NineSliceFrame.field_b) {
              NineSliceFrame.field_b = NineSliceFrame.field_b - 1;
            }
          }
        }
        if (ArchiveRequest.field_y > 0) {
          CachedNoisePermutation.layoutSlidingLobbyPanels(202);
        }
        if (NumericDateInputWidget.field_P > 0) {
          SpriteSheetLoader.layoutSlidingLobbyPanels(NumericDateInputWidget.field_P, -128);
        }
        if (param0 <= 72) {
          field_a = (UiPanel) null;
        }
        if (NineSliceFrame.field_b > 0) {
          SpriteSheetLoader.layoutSlidingLobbyPanels(NineSliceFrame.field_b, -128);
        }
    }

    LoadingProgressBar(int param0, int param1, int param2) {
        this.field_d = param2;
        this.field_b = param1;
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 > -101) {
          LoadingProgressBar.clearStaticReferences((byte) 61);
        }
    }

    final void drawLoadingProgressBar(int param0, boolean param1, int param2, int param3, int param4) {
        int stackIn_19_0 = 0;
        int stackIn_19_1 = 0;
        int stackIn_20_2 = 0;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var10Lifetime1;
        int var10Lifetime2;
        var11 = Vertigo2.field_L ? 1 : 0;
        if (2 * param3 > param0) {
          return;
        }
        if (param3 < 25) {
          return;
        }
        var6 = param0 * (this.field_d * 100 / this.field_b) / 100;
        var7 = param3 / 2;
        var8 = param2;
        param2 = 0;
        var9 = param4;
        if (this.field_c == null ||
          this.field_c.field_y != param0 &&
          param3 != this.field_c.field_t) {
          this.field_c = new Sprite(param0, param3);
        }
        param4 = 0;
        this.field_c.bindAsRenderTarget();
        SoftwareRasterizer.fillRoundedRectangle(param2, param4, param0, param3, 12, 16777215);
        if (null == this.field_e ||
          this.field_e.field_y != param0 &&
          param3 != this.field_e.field_t) {
          this.field_e = new Sprite(param0, param3);
        }
        this.field_e.bindAsRenderTarget();
        SoftwareRasterizer.fillCircle(param2 + var7, var7 + param4, -3 + var7, 4027280);
        if (!param1) {
          LoadingProgressBar.clearStaticReferences((byte) -33);
        }
        SoftwareRasterizer.fillRectangle(param2 + 9, param4, -18 + param0, param3, 4027280);
        SoftwareRasterizer.fillCircle(-15 + param0 + param2, var7 + param4, -2 + (-1 + var7), 4027280);
        var10 = 0;
        while (true) {
          stackIn_19_0 = ~var10;
          stackIn_19_1 = param0 + (1 - var6);
          if (var6 == 0) {
            stackIn_20_2 = 14;
          } else {
            stackIn_20_2 = 0;
          }
          if (stackIn_19_0 > ~((stackIn_19_1 - stackIn_20_2) / 10)) {
            SoftwareRasterizer.fillRectangle(-(var10 * 10) + (param0 + param2) - 19, var7 * (var10 % 2) + param4, 10, 14, 3434371);
            var10++;
            continue;
          }
          break;
        }
        SoftwareRasterizer.fillRectangle(param0 + (param2 - 10), param4 + var7, 9, 7, 3434371);
        SoftwareRasterizer.fillRectangle(param0 + param2 - 10, param4 + var7, 6, 10, 3434371);
        if (var6 == 0) {
          SoftwareRasterizer.fillRectangle(3 + param2, 4 + param4, 9, 10, 3434371);
          SoftwareRasterizer.fillRectangle(param2 + 6, 4 + param4, 6, 10, 3434371);
        }
        SoftwareRasterizer.setClip(param2, param4, -1 + (param2 + var6), param3 + param4);
        SoftwareRasterizer.fillCircle(param2 + var7, var7 + param4, -2 + (-1 + var7), 7220326);
        SoftwareRasterizer.fillRectangle(9 + param2, param4, param0 - 18, param3, 7220326);
        SoftwareRasterizer.fillCircle(-15 + (param2 + param0), param4 + param3 / 2, -3 + var7, 7220326);
        for (var10Lifetime1 = 0; var6 / 10 > var10Lifetime1; var10Lifetime1++) {
          SoftwareRasterizer.fillRectangle(10 + param2 + var10Lifetime1 * 10, var10Lifetime1 % 2 * var7 + param4, 10, 14, 8795773);
        }
        SoftwareRasterizer.fillRectangle(1 + param2, param4 + var7, 9, 7, 8795773);
        SoftwareRasterizer.fillRectangle(param2 + 4, var7 + param4, 6, 10, 8795773);
        SoftwareRasterizer.resetClip();
        IncomingPlayerInputBatch.drawRoundedDialogFrame(16777215, (byte) 57, param4, param0, param2, 40, param3, 3355443);
        MidiPcmStream.drawRoundedPanelBackdrop(param2, param3, param0, 0, param4);
        TextLayout.field_g.setAsRasterTarget(-60);
        for (var10Lifetime2 = 0; this.field_e.field_F.length > var10Lifetime2; var10Lifetime2++) {
          this.field_e.field_F[var10Lifetime2] = PlayerContextMenu.bitwiseAnd(this.field_e.field_F[var10Lifetime2], this.field_c.field_F[var10Lifetime2]);
        }
        this.field_e.draw(var8, var9);
        return;
    }

    static {
    }
}
