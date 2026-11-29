/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class Terraphoenix extends GameShell {
    boolean field_J;
    private int field_pb;
    static int field_O;
    int field_vb;
    int field_Fb;
    int field_jb;
    boolean field_Y;
    private IndexedSprite field_U;
    int field_D;
    boolean field_fb;
    private int field_P;
    private IndexedSprite field_T;
    private int field_xb;
    private BattleState field_X;
    private Sprite[] field_ab;
    private int field_cb;
    int field_Bb;
    private boolean field_Gb;
    private VerticalScrollbar field_S;
    private IndexedSprite field_sb;
    private String field_bb;
    String[] field_Eb;
    boolean field_yb;
    private int field_kb;
    boolean field_db;
    private int field_W;
    private int field_K;
    int field_M;
    private int field_R;
    private VerticalScrollbar field_F;
    int field_eb;
    private LevelEditor field_Cb;
    private int field_mb;
    private SquadEquipmentScreen field_N;
    SquadInventory field_I;
    TutorialController field_wb;
    private Sprite field_Q;
    boolean field_H;
    boolean field_E;
    int field_rb;
    private int field_tb;
    private boolean field_Db;
    boolean field_ob;
    int field_ub;
    int field_qb;
    int field_gb;
    private int field_Z;
    private int field_ib;
    private ResearchScreen field_zb;
    boolean field_Ab;
    int field_hb;
    int field_G;
    SquadMemberProfile[] field_nb;
    private Sprite field_lb;
    public static int field_V;

    private final void drawInsetPanel(int param0, int param1, int param2, int param3, int param4) {
        try {
          SoftwareRasterizer.drawRectangleOutline(param1 - 3, -3 + param3, param4 + 6, 6 + param2, 10066329);
          SoftwareRasterizer.drawRectangleOutline(param1 - 2, param3 - 2, 4 + param4, 4 + param2, param0);
          SoftwareRasterizer.drawRectangleOutline(-1 + param1, -1 + param3, 2 + param4, param2 + 2, 6645093);
          SoftwareRasterizer.fillRectangle(param1, param3, param4, param2, 0);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.PA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    private final void tickGameClient(byte param0) {
        int fieldTemp$0 = 0;
        boolean stackIn_26_0 = false;
        int stackIn_27_1 = 0;
        int stackIn_70_0 = 0;
        int stackIn_272_0 = 0;
        BinaryBitmapFont stackIn_272_1 = null;
        StringBuilder stackIn_272_2 = null;
        boolean stackIn_273_3 = false;
        int stackIn_276_4;
        boolean stackIn_277_5 = false;
        int stackIn_296_0 = 0;
        boolean stackIn_297_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        WidgetNode var3_ref_g = null;
        int var4 = 0;
        WidgetNode var4_ref_g = null;
        WidgetNode var5 = null;
        int var5_int = 0;
        Sprite var6 = null;
        int var6_int = 0;
        Sprite var7 = null;
        int var8 = 0;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5_intLifetime1;
        int var6_intLifetime1;
        int var3Lifetime4;
        int var4Lifetime3;
        int var3Lifetime1Lifetime1;
        int var3Lifetime1Lifetime2;
        int var5_intLifetime1Lifetime1;
        int var6_intLifetime1Lifetime1;
        var8 = field_V;
        try {
          HighscoreQuery.field_k = HighscoreQuery.field_k + 1;
          EquipmentInstance.field_e = EquipmentInstance.field_e + 1;
          if (50 < HighscoreQuery.field_k) {
            HighscoreQuery.field_k = 0;
          }
          ArchiveIndex.field_e = ArchiveIndex.field_e + AsyncUrlDownload.field_a;
          if (EquipmentInstance.field_f != 0) {
            ArchiveIndex.field_e = ArchiveIndex.field_e + (EquipmentInstance.field_e + DisplayMode.field_j);
            AsyncUrlDownload.field_a = AsyncUrlDownload.field_a + 1;
            QuickChatPhraseRepository.field_c = QuickChatPhraseRepository.field_c + DisplayMode.field_j;
          }
          if (ClientSharedState.field_b != null &&
            ClientSharedState.field_b.field_d) {
            SquadMemberProfile.exitFullscreen((byte) 20);
          }
          if (null != SquadMemberProfile.field_k.beginBackward(9272)) {
            fieldTemp$0 = this.field_R + 1;
            this.field_R = this.field_R + 1;
            if (fieldTemp$0 == 335) {
              this.field_R = 0;
              SquadMemberProfile.field_k.removeLast((byte) 57);
            }
          }
          if (!CampaignSaveResponseAndMusic.field_b.hasMidiData(-112)) {
            stackIn_26_0 = false;
            if (ClientScreenState.field_i == 0) {
              stackIn_27_1 = 7;
            } else {
              stackIn_27_1 = 0;
            }
            DraggableWidgetContainer.selectMissionMusicTrack(stackIn_26_0, stackIn_27_1);
          }
          var2_int = 87 % ((param0 + 26) / 41);
          if (null != this.field_Cb) {
            this.handleLevelEditorInput(0);
            return;
          }
          if (TextLayout.field_b) {
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (!DefaultTextWidgetRenderer.pollKeyboardEvent(1)))) {
              stackIn_70_0 = ~ProxyAuthenticationRequiredException.field_g;
              if (var8 == 0) {
                if (stackIn_70_0 <= -10) {
                  continue;
                }
                if (KeyboardState.field_c == 84 ||
                  KeyboardState.field_c == 13) {
                  ProxyAuthenticationRequiredException.field_g = 20;
                  TextLayout.field_b = false;
                  MusicPatch.playIndexedSoundEffectWithIntGuard(79, 34);
                }
                if (KeyboardState.field_c == 97 ||
                  KeyboardState.field_c == 99) {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(53, 24);
                  ProxyAuthenticationRequiredException.field_g = 20;
                  CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o + 1;
                  if (CheckboxWidgetRenderer.field_o >= RadialSelectorWidget.countVisibleClientPanes(-118)) {
                    CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o - RadialSelectorWidget.countVisibleClientPanes(-125);
                  }
                }
                if (KeyboardState.field_c != 96 &&
                  KeyboardState.field_c != 98) {
                  continue;
                }
                MusicPatch.playIndexedSoundEffectWithIntGuard(68, 25);
                ProxyAuthenticationRequiredException.field_g = 20;
                CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o - 1;
                if (0 <= CheckboxWidgetRenderer.field_o) {
                  continue;
                }
                CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o + RadialSelectorWidget.countVisibleClientPanes(-128);
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              stackIn_70_0 = 29;
            }
            var5_int = stackIn_70_0;
            var4 = 446;
            var3 = 484;
            var6_int = 29;
            if (var3 <= DisplayMode.field_j &&
              var4 <= MouseWheelInput.field_b &&
              (var3 + var5_int) >= DisplayMode.field_j &&
              MouseWheelInput.field_b <= var4 + var6_int &&
              1 == DiskArchiveRequest.field_I &&
              ProxyAuthenticationRequiredException.field_g < 10) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(48, 24);
              ProxyAuthenticationRequiredException.field_g = 20;
              CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o + 1;
              if (CheckboxWidgetRenderer.field_o >= RadialSelectorWidget.countVisibleClientPanes(-123)) {
                CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o - RadialSelectorWidget.countVisibleClientPanes(-125);
              }
            }
            if (ArchiveRequest.field_B[7].field_d) {
              var3Lifetime4 = 127;
              var4Lifetime3 = 447;
              var5_intLifetime1 = 29;
              var6_intLifetime1 = 29;
              if (var3Lifetime4 <= DisplayMode.field_j &&
                var4Lifetime3 <= MouseWheelInput.field_b &&
                DisplayMode.field_j <= (var5_intLifetime1 + var3Lifetime4) &&
                (var6_intLifetime1 + var4Lifetime3) >= MouseWheelInput.field_b &&
                1 == DiskArchiveRequest.field_I &&
                ProxyAuthenticationRequiredException.field_g < 10) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(94, 25);
                ProxyAuthenticationRequiredException.field_g = 20;
                CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o - 1;
                if (CheckboxWidgetRenderer.field_o < 0) {
                  CheckboxWidgetRenderer.field_o = CheckboxWidgetRenderer.field_o + RadialSelectorWidget.countVisibleClientPanes(-124);
                }
              }
              var5_intLifetime1Lifetime1 = 101;
              var6_intLifetime1Lifetime1 = 29;
              var3Lifetime4 = 531;
              var4Lifetime3 = 446;
              if (DisplayMode.field_j >= var3Lifetime4 &&
                MouseWheelInput.field_b >= var4Lifetime3 &&
                (var3Lifetime4 + var5_intLifetime1Lifetime1) >= DisplayMode.field_j &&
                MouseWheelInput.field_b <= var6_intLifetime1Lifetime1 + var4Lifetime3 &&
                DiskArchiveRequest.field_I == 1) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(26, 34);
                ProxyAuthenticationRequiredException.field_g = 20;
                TextLayout.field_b = false;
              }
            }
            if (EquipmentInstance.field_f == 2) {
              TextLayout.field_b = false;
              ProxyAuthenticationRequiredException.field_g = 20;
              MusicPatch.playIndexedSoundEffectWithIntGuard(53, 34);
            }
            return;
          }
          AccountFormLabels.field_f = AccountFormLabels.field_f + 0.1;
          if (6.28 < AccountFormLabels.field_f) {
            AccountFormLabels.field_f = AccountFormLabels.field_f - 6.28;
          }
          if (ClientScreenState.field_i == 12) {
            this.handleOptionsMenuInput((byte) 120);
            return;
          }
          if (this.field_W < 480) {
            this.field_W = this.field_W + 8;
          }
          if (this.field_wb != null) {
            this.field_wb.field_c = MouseWheelInput.field_b;
            this.field_wb.field_g = DisplayMode.field_j;
            this.field_wb.field_z = DiskArchiveRequest.field_I;
          }
          if (this.field_N != null) {
            this.field_N = this.field_N.advanceEquipmentScreenTransition(this, 11803);
            if (null != this.field_N &&
              !this.field_N.field_b &&
              this.field_N.field_f < 0) {
              if (this.field_zb != null &&
                this.field_zb.field_a) {
                this.field_zb = this.field_zb.advanceResearchScreenTransition((byte) -29, this);
              }
              return;
            }
          }
          if (null != this.field_zb) {
            this.field_zb = this.field_zb.advanceResearchScreenTransition((byte) -29, this);
            if (this.field_zb != null &&
              !this.field_zb.field_a &&
              this.field_zb.field_i < 0) {
              return;
            }
          }
          if (this.field_wb != null &&
            !this.field_wb.updateTutorialProgress(0)) {
            return;
          }
          boolean decompiledFrameRemainder2 = true;
          if (15 == ClientScreenState.field_i) {
            LoginCredentials.openOfflineLoginPanelAtStage(0);
            ClientScreenState.field_i = 16;
            decompiledFrameRemainder2 = (var8 != 0);
          }
          if ((decompiledFrameRemainder2) &&
            (16 == ClientScreenState.field_i)) {
            boolean decompiledSharedTail3 = !(ClientPaneSelection.isOfflineInterfaceActive(-25704));
            if (!decompiledSharedTail3) {
              ClientScreenState.field_i = LoginCredentials.field_g;
              decompiledSharedTail3 = (var8 != 0);
            }
            if (decompiledSharedTail3) {
              GuestPlayConfirmationForm.field_K = StatefulWidgetStyle.queueAchievementProgressRequest(4, (byte) 49);
              ClientScreenState.field_i = GameLoginFlow.field_a;
              if (ClientScreenState.field_i == 16) {
                ClientScreenState.field_i = 10;
                ProxyAuthenticationRequiredException.field_g = 20;
                if (0 == CampaignScoreState.field_e) {
                  ClientScreenState.field_i = 0;
                }
                if (TutorialText.field_a > 0) {
                  ClientScreenState.field_i = 11;
                }
                this.openHighscoreSubmission(false, CampaignScoreState.field_e);
              }
            }
          }
          boolean decompiledFrameRemainder12 = true;
          boolean decompiledFrameRemainder11 = true;
          boolean decompiledFrameRemainder10 = true;
          boolean decompiledFrameRemainder9 = true;
          boolean decompiledFrameRemainder8 = true;
          boolean decompiledFrameRemainder7 = true;
          boolean decompiledFrameRemainder6 = true;
          boolean decompiledFrameRemainder5 = true;
          boolean decompiledFrameRemainder4 = true;
          boolean decompiledFrameRemainder3 = true;
          regionExit1: {
            boolean decompiledFrameRemainder1 = true;
            var3Lifetime1 = ClientScreenState.field_i;
            if (var3Lifetime1 != 14) {
              if (var3Lifetime1 == 13) {
                break regionExit1;
              }
              decompiledFrameRemainder3 = (9 != var3Lifetime1 ||
                var8 != 0);
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder4 = (0 != var3Lifetime1))) {
                if (var3Lifetime1 == 12) {
                  return;
                }
                decompiledFrameRemainder5 = (var3Lifetime1 != 1);
                if ((decompiledFrameRemainder5) &&
                  (decompiledFrameRemainder6 = (var3Lifetime1 != 2 ||
                  var8 != 0)) &&
                  (decompiledFrameRemainder7 = (var3Lifetime1 != 3)) &&
                  (decompiledFrameRemainder8 = (var3Lifetime1 != 4)) &&
                  (decompiledFrameRemainder9 = (5 != var3Lifetime1)) &&
                  (decompiledFrameRemainder10 = (6 != var3Lifetime1)) &&
                  (decompiledFrameRemainder11 = (7 != var3Lifetime1)) &&
                  (decompiledFrameRemainder12 = (var3Lifetime1 != 8 ||
                  var8 != 0))) {
                  if (10 == var3Lifetime1 &&
                    var8 == 0) {
                    if (AsyncUrlDownload.field_e[13]) {
                      MusicPatch.playIndexedSoundEffectWithIntGuard(25, 34);
                      ClientScreenState.field_i = 0;
                      ProxyAuthenticationRequiredException.field_g = 20;
                      if (!BattleIndicator.field_h) {
                        this.openHighscoreLogin(16777215);
                      }
                      GameShell.field_y = null;
                    }
                    if (DiskArchiveRequest.field_I == 1 &&
                      ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                      var3Lifetime1 = FrameTimer.field_f.stringWidth(FullscreenFocusCanvas.field_c);
                      if ((320 - var3Lifetime1 / 2) <= DisplayMode.field_j &&
                        DisplayMode.field_j <= var3Lifetime1 / 2 + 320 &&
                        MouseWheelInput.field_b >= 280 &&
                        (280 + FrameTimer.field_f.field_s) >= MouseWheelInput.field_b) {
                        MusicPatch.playIndexedSoundEffectWithIntGuard(86, 33);
                        WidgetContainer.scheduleOfflineLoginPanel(10, -25786, 10);
                      }
                    }
                    if (1 == DiskArchiveRequest.field_I) {
                      var3Lifetime1 = 320;
                      if (var3Lifetime1 - IncomingPacketState.field_b.field_r / 2 <= DisplayMode.field_j &&
                        DisplayMode.field_j <= (var3Lifetime1 + IncomingPacketState.field_b.field_r / 2) &&
                        (476 - IncomingPacketState.field_b.field_t) <= MouseWheelInput.field_b &&
                        MouseWheelInput.field_b <= 476 &&
                        1 == EquipmentInstance.field_f) {
                        MusicPatch.playIndexedSoundEffectWithIntGuard(102, 34);
                        ProxyAuthenticationRequiredException.field_g = 20;
                        ClientScreenState.field_i = 0;
                        GameShell.field_y = null;
                      }
                    }
                    if (ProxyAuthenticationRequiredException.field_g != 0) {
                      return;
                    }
                    if (AsyncUrlDownload.field_e[84]) {
                      MusicPatch.playIndexedSoundEffectWithIntGuard(87, 34);
                      ProxyAuthenticationRequiredException.field_g = 20;
                      ClientScreenState.field_i = 0;
                      if (!BattleIndicator.field_h) {
                        this.openHighscoreLogin(16777215);
                      }
                      GameShell.field_y = null;
                    }
                    if (AsyncUrlDownload.field_e[96] &&
                      DiskArchiveRequest.field_J > 0) {
                      MusicPatch.playIndexedSoundEffectWithIntGuard(22, 33);
                      DiskArchiveRequest.field_J = DiskArchiveRequest.field_J - 1;
                      ProxyAuthenticationRequiredException.field_g = 10;
                    }
                    if (!AsyncUrlDownload.field_e[97]) {
                      return;
                    }
                    if (DiskArchiveRequest.field_J >= 2) {
                      return;
                    }
                    MusicPatch.playIndexedSoundEffectWithIntGuard(114, 33);
                    ProxyAuthenticationRequiredException.field_g = 10;
                    DiskArchiveRequest.field_J = DiskArchiveRequest.field_J + 1;
                    return;
                  } else {
                    if (var3Lifetime1 != 11) {
                      return;
                    }
                    decompiledFrameRemainder1 = (var8 == 0);
                  }
                  if (decompiledFrameRemainder1) {
                    if (DiskArchiveRequest.field_I == 1) {
                      if (GameAssetState.field_i != -1) {
                        if (~GameAssetState.field_i != ~ReflectionCheckRequest.field_t) {
                          ReflectionCheckRequest.field_t = GameAssetState.field_i;
                        } else {
                          ReflectionCheckRequest.field_t = -1;
                        }
                      }
                      if (-1 == ReflectionCheckRequest.field_t &&
                        ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                        var3Lifetime1 = FrameTimer.field_f.stringWidth(FullscreenFocusCanvas.field_c);
                        if (DisplayMode.field_j >= (-(var3Lifetime1 / 2) + 320) &&
                          (var3Lifetime1 / 2 + 320) >= DisplayMode.field_j &&
                          MouseWheelInput.field_b >= 240 &&
                          MouseWheelInput.field_b <= 240 + FrameTimer.field_f.field_s) {
                          MusicPatch.playIndexedSoundEffectWithIntGuard(98, 33);
                          WidgetContainer.scheduleOfflineLoginPanel(11, -25786, 11);
                        }
                      }
                      var3Lifetime1 = 320;
                      if ((var3Lifetime1 - IncomingPacketState.field_b.field_r / 2) <= DisplayMode.field_j &&
                        DisplayMode.field_j <= (var3Lifetime1 + IncomingPacketState.field_b.field_r / 2) &&
                        MouseWheelInput.field_b >= (-IncomingPacketState.field_b.field_t + 476) &&
                        MouseWheelInput.field_b <= 476) {
                        MusicPatch.playIndexedSoundEffectWithIntGuard(87, 34);
                        ProxyAuthenticationRequiredException.field_g = 20;
                        ClientScreenState.field_i = 0;
                        GameShell.field_y = null;
                        if (!BattleIndicator.field_h) {
                          this.openHighscoreLogin(16777215);
                        }
                        if (0 < TutorialText.field_a) {
                          TutorialText.field_a = 0;
                          ClientScreenState.field_i = 10;
                        }
                      }
                    }
                    if (!AsyncUrlDownload.field_e[13]) {
                      if (!AsyncUrlDownload.field_e[84]) {
                        return;
                      }
                      if (ProxyAuthenticationRequiredException.field_g != 0) {
                        return;
                      }
                    }
                    MusicPatch.playIndexedSoundEffectWithIntGuard(54, 34);
                    ClientScreenState.field_i = 0;
                    ProxyAuthenticationRequiredException.field_g = 20;
                    if (!BattleIndicator.field_h) {
                      this.openHighscoreLogin(16777215);
                    }
                    if (0 >= TutorialText.field_a) {
                      return;
                    }
                    TutorialText.field_a = 0;
                    ClientScreenState.field_i = 10;
                    return;
                  }
                }
              }
            }
            if ((decompiledFrameRemainder12) &&
              (decompiledFrameRemainder11) &&
              (decompiledFrameRemainder10) &&
              (decompiledFrameRemainder9) &&
              (decompiledFrameRemainder8) &&
              (decompiledFrameRemainder7) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5) &&
              (decompiledFrameRemainder4) &&
              (decompiledFrameRemainder3)) {
              var3Lifetime1 = 100;
              stackIn_272_0 = var3Lifetime1;
              stackIn_272_1 = AccountRequestState.field_f;
              stackIn_272_2 = new StringBuilder().append(FullscreenNoticeType.field_a).append("<br><br>");
              stackIn_273_3 = (CampaignScoreState.field_e != 0);
              stackIn_276_4 = 98;
              stackIn_277_5 = (TutorialText.field_a != 0);
              var3Lifetime1 = stackIn_272_0 + ((BinaryBitmapFont) (Object) stackIn_272_1).lineCount(((StringBuilder) (Object) stackIn_272_2).append(QuickChatPhraseRepository.getSaveResultsLoginPromptWithIntGuard(stackIn_273_3, stackIn_276_4, stackIn_277_5, false)).toString(), 310) * 14;
              var3Lifetime1 += 24;
              if (this.drawTextMenuButtonAndTestPointer(false, 224, (byte) -44, var3Lifetime1, FullscreenFocusCanvas.field_c) &&
                1 == DiskArchiveRequest.field_I) {
                WidgetContainer.scheduleOfflineLoginPanel(14, -25786, 16);
              }
              var3Lifetime1 += 80;
              var3Lifetime1 += 24;
              if (this.drawTextMenuButtonAndTestPointer(false, 224, (byte) -44, var3Lifetime1, AccountCreationAndTokenLogin.field_b) &&
                DiskArchiveRequest.field_I == 1) {
                QuickChatPhraseRepository.field_c = QuickChatPhraseRepository.field_c - CampaignScoreState.field_e;
                TutorialText.field_a = 0;
                CampaignScoreState.field_e = 0;
                DisplayNameSelectionPanel.field_H = 0;
                ClientScreenState.field_i = 13;
                BrowserCookieSupport.initializeHighscoreMenuSelection((byte) 49, true);
              }
              if (var8 == 0) {
                return;
              }
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3)) {
            stackIn_296_0 = -102;
            stackIn_297_1 = !(FullscreenNoticeType.updateReconnectAndCheckLoginDialog(true));
            var3Lifetime1 = ResizableModalDialog.updateMembershipSlidesWithIntGuard(stackIn_296_0, stackIn_297_1);
            if (var3Lifetime1 == 3) {
              NodeHashTableIterator.openSubscriptionPage((byte) -110, AppletAndClientServices.getHostApplet(false));
            }
            if (var3Lifetime1 == 1) {
              this.field_xb = 0;
              ClientScreenState.field_i = 0;
              BattleIndicator.field_h = true;
            }
            if (var3Lifetime1 == 2) {
              BattleIndicator.field_h = true;
              ClientScreenState.field_i = 0;
              this.field_xb = -1;
            }
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4)) {
            ClientScreenState.field_i = 8;
            ConfirmedEmailAvailabilityValidator.field_q = 0;
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5)) {
            this.handleMainMenuInput(117);
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6)) {
            this.handleMissionSelectionButtons(113);
            this.handleOptionsButtonClick((byte) -80);
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7)) {
            if (this.field_X == null) {
              this.field_pb = this.field_pb + 1;
              this.field_X = new BattleState(this);
            }
            while (true) {
              if (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
                if (KeyboardState.field_c != 13) {
                  continue;
                }
                if (this.field_Bb != 0 &&
                  this.field_Bb != 13) {
                  ProxyAuthenticationRequiredException.field_g = 20;
                  if (null != this.field_X) {
                    this.field_X = null;
                    this.field_pb = this.field_pb - 1;
                  }
                  ClientScreenState.field_i = 1;
                }
                if (this.field_Bb != 0) {
                  continue;
                }
                ClientScreenState.field_i = 0;
                this.field_Gb = false;
                ProxyAuthenticationRequiredException.field_g = 20;
                BattleIndicator.field_h = true;
                if (var8 == 0) {
                  continue;
                }
              } else {
                if (this.field_F != null) {
                  this.field_F.updateRootWidget(-85, true);
                  var3Lifetime1Lifetime1 = 12;
                  if (this.field_F.pollLineUp((byte) -85) ||
                    AsyncUrlDownload.field_e[98]) {
                    BattleProjectile.field_h = BattleProjectile.field_h - var3Lifetime1Lifetime1;
                  }
                  var4Lifetime1 = 64;
                  if (this.field_F.pollLineDown((byte) -113) ||
                    AsyncUrlDownload.field_e[99]) {
                    BattleProjectile.field_h = BattleProjectile.field_h + var3Lifetime1Lifetime1;
                  }
                  if (0 != RichTextWidget.field_P) {
                    BattleProjectile.field_h = BattleProjectile.field_h + var3Lifetime1Lifetime1 * RichTextWidget.field_P;
                  }
                  if (this.field_F.pollPageUp(-1) ||
                    AsyncUrlDownload.field_e[102] ||
                    AsyncUrlDownload.field_e[104]) {
                    BattleProjectile.field_h = BattleProjectile.field_h - var4Lifetime1;
                  }
                  if (this.field_F.pollPageDown((byte) -128) ||
                    AsyncUrlDownload.field_e[103] ||
                    AsyncUrlDownload.field_e[105]) {
                    BattleProjectile.field_h = BattleProjectile.field_h + var4Lifetime1;
                  }
                  if (BattleProjectile.field_h > IntHashTable.field_a - EditableTextField.field_V) {
                    BattleProjectile.field_h = -EditableTextField.field_V + IntHashTable.field_a;
                  }
                  if (BattleProjectile.field_h < 0) {
                    BattleProjectile.field_h = 0;
                  }
                  if (this.field_F.isScrollbarThumbHeld(-1)) {
                    BattleProjectile.field_h = this.field_F.getDraggedScrollOffset(-123, IntHashTable.field_a, EditableTextField.field_V);
                  }
                  this.field_F.layoutScrollbarTrack((byte) 88, EditableTextField.field_V, BattleProjectile.field_h, IntHashTable.field_a);
                }
              }
              break;
            }
            if ((this.field_Bb != 0 ||
              Archive.field_a == 1 &&
              !(0 < (DisplayMode.field_i & 512))) && 13 != this.field_Bb) {
              if (DisplayMode.field_j >= 64 &&
                256 >= DisplayMode.field_j &&
                MouseWheelInput.field_b >= 340 &&
                MouseWheelInput.field_b <= 390) {
                this.field_Eb = new String[1];
                this.field_Eb[0] = GameArchiveAndMembershipSupport.field_f;
                if (0 == this.field_Bb) {
                  this.field_Eb[0] = WidgetNode.field_qb;
                }
                if (DiskArchiveRequest.field_I == 1) {
                  ProxyAuthenticationRequiredException.field_g = 20;
                  ClientScreenState.field_i = 1;
                  if (this.field_X != null) {
                    this.field_pb = this.field_pb - 1;
                    this.field_X = null;
                  }
                  if (this.field_Bb == 0) {
                    ClientScreenState.field_i = 0;
                    this.field_Gb = false;
                  }
                }
              }
              if (384 > DisplayMode.field_j) {
                return;
              }
              if (DisplayMode.field_j > 576) {
                return;
              }
              if (MouseWheelInput.field_b < 340) {
                return;
              }
              if (MouseWheelInput.field_b > 390) {
                return;
              }
              this.field_Eb = new String[1];
              this.field_Eb[0] = EquipmentCatalog.field_f;
              if (DiskArchiveRequest.field_I != 1) {
                return;
              }
              MusicPatch.playIndexedSoundEffectWithIntGuard(92, 33);
              ProxyAuthenticationRequiredException.field_g = 20;
              ClientScreenState.field_i = 5;
              DraggableWidgetContainer.selectMissionMusicTrack(false, this.field_X.field_i);
              var3Lifetime1Lifetime2 = 0;
              while (var3Lifetime1Lifetime2 < 12) {
                if (var8 != 0) {
                  return;
                }
                if (null != this.field_nb[var3Lifetime1Lifetime2]) {
                  if (this.field_nb[var3Lifetime1Lifetime2].field_b != null &&
                    5 < this.field_nb[var3Lifetime1Lifetime2].field_b.field_g &&
                    18 > this.field_nb[var3Lifetime1Lifetime2].field_b.field_g) {
                    this.field_fb = false;
                  }
                  if (null != this.field_nb[var3Lifetime1Lifetime2].field_A &&
                    this.field_nb[var3Lifetime1Lifetime2].field_A.field_g > 5 &&
                    18 > this.field_nb[var3Lifetime1Lifetime2].field_A.field_g) {
                    this.field_fb = false;
                  }
                  if (null != this.field_nb[var3Lifetime1Lifetime2].field_i &&
                    this.field_nb[var3Lifetime1Lifetime2].field_i.field_g == 11) {
                    this.field_fb = false;
                  }
                  if (this.field_nb[var3Lifetime1Lifetime2].field_m != null &&
                    this.field_nb[var3Lifetime1Lifetime2].field_m.field_f > 1) {
                    this.field_fb = false;
                  }
                }
                var3Lifetime1Lifetime2++;
              }
              if (var8 == 0) {
                return;
              }
            }
            if (224 > DisplayMode.field_j) {
              return;
            }
            if (DisplayMode.field_j > 416) {
              return;
            }
            if (MouseWheelInput.field_b < 340) {
              return;
            }
            if (MouseWheelInput.field_b > 390) {
              return;
            }
            this.field_Eb = new String[1];
            this.field_Eb[0] = EquipmentCatalog.field_f;
            if (DiskArchiveRequest.field_I != 1) {
              return;
            }
            MusicPatch.playIndexedSoundEffectWithIntGuard(63, 33);
            ClientScreenState.field_i = 5;
            ProxyAuthenticationRequiredException.field_g = 20;
            DraggableWidgetContainer.selectMissionMusicTrack(false, this.field_X.field_i);
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8)) {
            if (this.field_zb.field_a) {
              return;
            }
            this.updateEquipmentResearchUnlocks((byte) -124);
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9)) {
            if (this.field_N.field_b) {
              return;
            }
            this.handleSquadEquipmentInput(90);
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10)) {
            this.updateBattleScreenInput(255);
            if (var8 == 0) {
              return;
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11)) {
            this.field_xb = -1;
            this.updateActiveBattleAndCamera((byte) 126);
            if (var8 == 0) {
              return;
            }
          }
          if (decompiledFrameRemainder12) {
            this.field_xb = -1;
            this.handleMissionResultInput(true);
            if (var8 == 0) {
              return;
            }
          }
          if (0 == ConfirmedEmailAvailabilityValidator.field_q) {
            if (AccountIdentifier.field_c == 0) {
              this.field_bb = CampaignDataRequest.field_l[0];
            }
            if (1 == AccountIdentifier.field_c) {
              this.field_bb = CampaignDataRequest.field_l[1];
            }
            if (AccountIdentifier.field_c == 2) {
              this.field_bb = CampaignDataRequest.field_l[2];
            }
            if (AccountIdentifier.field_c == 3) {
              this.field_bb = CampaignDataRequest.field_l[3];
            }
            if (AccountIdentifier.field_c == 4) {
              this.field_bb = CampaignDataRequest.field_l[4];
            }
          }
          if (1 == ConfirmedEmailAvailabilityValidator.field_q) {
            boolean decompiledSharedTail2 = !(0 >= IntegerRecordRequest.field_o);
            if (!decompiledSharedTail2) {
              this.field_bb = CampaignDataRequest.field_l[9];
              decompiledSharedTail2 = (var8 != 0);
            }
            if (decompiledSharedTail2) {
              if (AccountIdentifier.field_c == 0) {
                this.field_bb = CampaignDataRequest.field_l[5];
              }
              if (1 == AccountIdentifier.field_c) {
                this.field_bb = CampaignDataRequest.field_l[6];
              }
              if (AccountIdentifier.field_c == 2) {
                this.field_bb = CampaignDataRequest.field_l[7];
              }
              if (AccountIdentifier.field_c == 3) {
                this.field_bb = CampaignDataRequest.field_l[8];
              }
            }
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
            if (AccountIdentifier.field_c == 0) {
              this.field_bb = CampaignDataRequest.field_l[10];
            }
            if (AccountIdentifier.field_c == 1) {
              this.field_bb = CampaignDataRequest.field_l[11];
            }
          }
          if (3 == ConfirmedEmailAvailabilityValidator.field_q) {
            if (AccountIdentifier.field_c == 0) {
              this.field_bb = CampaignDataRequest.field_l[12];
            }
            if (AccountIdentifier.field_c == 1) {
              this.field_bb = CampaignDataRequest.field_l[13];
            }
            if (AccountIdentifier.field_c == 2) {
              this.field_bb = CampaignDataRequest.field_l[14];
            }
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 4) {
            if (0 == AccountIdentifier.field_c &&
              500 > this.field_mb) {
              this.field_mb = 500;
            }
            this.field_bb = "";
            if (AccountIdentifier.field_c == 1) {
              this.field_mb = this.field_mb + 1;
              if (this.field_mb < 500 &&
                this.field_mb > 256) {
                this.field_mb = 500;
              }
            }
            if (AccountIdentifier.field_c == 3) {
              this.field_bb = CampaignDataRequest.field_l[15];
            }
            if (AccountIdentifier.field_c == 2) {
            }
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == -1) {
            this.field_bb = CampaignDataRequest.field_l[16];
          }
          if (-2 == ConfirmedEmailAvailabilityValidator.field_q) {
            this.field_bb = CampaignDataRequest.field_l[17];
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == -3) {
            this.field_bb = CampaignDataRequest.field_l[18];
          }
          if (-4 == ConfirmedEmailAvailabilityValidator.field_q) {
            this.field_bb = CampaignDataRequest.field_l[19];
          }
          PcmPlayerPump.field_h = 8 + 16 * AccountRequestState.field_f.lineCount(this.field_bb, 484);
          if (ProxyAuthenticationRequiredException.field_f < PcmPlayerPump.field_h) {
            PcmPlayerPump.field_h = 8 + 16 * AccountRequestState.field_f.lineCount(this.field_bb, 475);
          }
          if (this.field_S != null &&
            ProxyAuthenticationRequiredException.field_f >= PcmPlayerPump.field_h) {
            this.field_S = null;
          }
          if (null == this.field_S &&
            ProxyAuthenticationRequiredException.field_f < PcmPlayerPump.field_h) {
            ByteArrayPoolSupport.field_a = 0;
            var3_ref_g = new WidgetNode(0L, (WidgetNode) null);
            var3_ref_g.field_X = SingleChildWidgetContainer.field_G;
            var4_ref_g = new WidgetNode(0L, (WidgetNode) null);
            var4_ref_g.field_X = StartupFrameRenderer.field_b;
            var5 = new WidgetNode(0L, (WidgetNode) null);
            var5.field_V = LoginDialogAndParagraphLayout.field_e;
            var5.field_X = SingleChildWidgetContainer.field_G;
            var5.field_eb = LoginDialogAndParagraphLayout.field_e;
            var6 = StartupFrameRenderer.field_b[4];
            var7 = LoginDialogAndParagraphLayout.field_e[4];
            this.field_S = new VerticalScrollbar(0L, var3_ref_g, var6, var7, var4_ref_g, var5);
            this.field_S.setScrollbarBoundsAndRange(416, ByteArrayPoolSupport.field_a, 11, PcmPlayerPump.field_h, -689, 511, ProxyAuthenticationRequiredException.field_f, ProxyAuthenticationRequiredException.field_f);
          }
          if (this.field_S != null) {
            PcmPlayerPump.field_h = 16 * AccountRequestState.field_f.lineCount(this.field_bb.substring(0, this.field_cb), 475) + 8;
            this.field_S.updateRootWidget(-92, true);
            var3Lifetime2 = 12;
            if (this.field_S.pollLineUp((byte) -96) ||
              AsyncUrlDownload.field_e[98]) {
              ByteArrayPoolSupport.field_a = ByteArrayPoolSupport.field_a - var3Lifetime2;
            }
            var4Lifetime2 = 64;
            if (this.field_S.pollLineDown((byte) 16) ||
              AsyncUrlDownload.field_e[99]) {
              ByteArrayPoolSupport.field_a = ByteArrayPoolSupport.field_a + var3Lifetime2;
            }
            if (RichTextWidget.field_P != 0) {
              ByteArrayPoolSupport.field_a = ByteArrayPoolSupport.field_a + var3Lifetime2 * RichTextWidget.field_P;
            }
            if (this.field_S.pollPageUp(-1) ||
              AsyncUrlDownload.field_e[102] ||
              AsyncUrlDownload.field_e[104]) {
              ByteArrayPoolSupport.field_a = ByteArrayPoolSupport.field_a - var4Lifetime2;
            }
            if (this.field_S.pollPageDown((byte) -121) ||
              AsyncUrlDownload.field_e[103] ||
              AsyncUrlDownload.field_e[105]) {
              ByteArrayPoolSupport.field_a = ByteArrayPoolSupport.field_a + var4Lifetime2;
            }
            if (ByteArrayPoolSupport.field_a > -ProxyAuthenticationRequiredException.field_f + PcmPlayerPump.field_h) {
              ByteArrayPoolSupport.field_a = PcmPlayerPump.field_h - ProxyAuthenticationRequiredException.field_f;
            }
            if (ByteArrayPoolSupport.field_a < 0) {
              ByteArrayPoolSupport.field_a = 0;
            }
            if (this.field_S.isScrollbarThumbHeld(-1)) {
              ByteArrayPoolSupport.field_a = this.field_S.getDraggedScrollOffset(74, PcmPlayerPump.field_h, ProxyAuthenticationRequiredException.field_f);
            }
            this.field_S.layoutScrollbarTrack((byte) 79, ProxyAuthenticationRequiredException.field_f, ByteArrayPoolSupport.field_a, PcmPlayerPump.field_h);
          }
          if (this.field_ib < 256) {
            this.field_ib = this.field_ib + 1;
          }
          if (500 > this.field_mb) {
            this.field_mb = this.field_mb + 1;
          }
          if (this.field_cb < this.field_bb.length()) {
            var3Lifetime3 = 2;
            if (this.field_cb > 0) {
              if (this.field_bb.charAt(-1 + this.field_cb) == 44) {
                var3Lifetime3 = 25;
              }
              if (this.field_bb.charAt(-1 + this.field_cb) == 59) {
                var3Lifetime3 = 30;
              }
              if (this.field_bb.charAt(this.field_cb - 1) == 58) {
                var3Lifetime3 = 40;
              }
              if (this.field_bb.charAt(-1 + this.field_cb) == 46) {
                var3Lifetime3 = 50;
              }
              if (this.field_bb.charAt(this.field_cb - 1) == 33) {
                var3Lifetime3 = 50;
              }
            }
            if (var3Lifetime3 < this.field_mb) {
              this.field_cb = this.field_cb + 1;
              this.field_mb = 0;
              if (PcmPlayerPump.field_h - ProxyAuthenticationRequiredException.field_f <= ByteArrayPoolSupport.field_a) {
                PcmPlayerPump.field_h = AccountRequestState.field_f.lineCount(this.field_bb.substring(0, this.field_cb), 475) * 16 + 8;
                ByteArrayPoolSupport.field_a = -ProxyAuthenticationRequiredException.field_f + PcmPlayerPump.field_h;
                if (0 > ByteArrayPoolSupport.field_a) {
                  ByteArrayPoolSupport.field_a = 0;
                }
              }
              if (this.field_bb.charAt(this.field_cb - 1) != 32) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(123, 22);
              }
            }
          }
          if (DiskArchiveRequest.field_I != 0) {
            if (532 <= DisplayMode.field_j &&
              (488 - PcmResampler.field_g.field_t) <= MouseWheelInput.field_b &&
              632 > DisplayMode.field_j &&
              MouseWheelInput.field_b < (516 - PcmResampler.field_g.field_t)) {
              boolean decompiledSharedTail1 = !(this.field_cb < this.field_bb.length());
              if (!decompiledSharedTail1) {
                this.field_mb = this.field_mb - (this.field_bb.length() - this.field_cb) * 5;
                this.field_cb = this.field_bb.length();
                this.field_ib = 256;
                MusicPatch.playIndexedSoundEffectWithIntGuard(55, 33);
                decompiledSharedTail1 = (var8 != 0);
              }
              if ((decompiledSharedTail1) &&
                (500 > this.field_mb)) {
                this.field_mb = 500;
                MusicPatch.playIndexedSoundEffectWithIntGuard(19, 33);
              }
            }
            if (DisplayMode.field_j >= 532 &&
              MouseWheelInput.field_b >= (520 - PcmResampler.field_g.field_t) &&
              DisplayMode.field_j < 632 &&
              (548 - PcmResampler.field_g.field_t) > MouseWheelInput.field_b) {
              this.field_mb = 500;
              AccountIdentifier.field_c = 10;
              MusicPatch.playIndexedSoundEffectWithIntGuard(64, 33);
            }
          }
          if (500 <= this.field_mb) {
            boolean decompiledSharedTail0 = (ConfirmedEmailAvailabilityValidator.field_q == 4);
            if (!decompiledSharedTail0) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(55, 24);
              decompiledSharedTail0 = (var8 != 0);
            }
            if (decompiledSharedTail0) {
              if (0 == AccountIdentifier.field_c) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(40, 81);
              }
              if (AccountIdentifier.field_c == 1) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(23, 49);
              }
              if (1 <= AccountIdentifier.field_c) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(26, 24);
              }
            }
            this.field_cb = 0;
            this.field_mb = 0;
            this.field_ib = 0;
            AccountIdentifier.field_c = AccountIdentifier.field_c + 1;
            if (null != TextHotspotBounds.field_m) {
              TextHotspotBounds.field_m.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              DequeCursor.field_f.setAsRasterTarget(0);
            }
            SquadInventory.field_c = 32;
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              AccountIdentifier.field_c >= 5) {
              ClientScreenState.field_i = 0;
            }
            boolean decompiledFrameRemainder0 = true;
            if (1 == ConfirmedEmailAvailabilityValidator.field_q) {
              if (IntegerRecordRequest.field_o <= 0) {
                ConfirmedEmailAvailabilityValidator.field_q = 0;
                decompiledFrameRemainder0 = !(1 > AccountIdentifier.field_c);
                if (decompiledFrameRemainder0) {
                  ClientScreenState.field_i = 10;
                  if (CampaignScoreState.field_e == 0) {
                    ClientScreenState.field_i = 0;
                  }
                  ProxyAuthenticationRequiredException.field_g = 20;
                  if (TutorialText.field_a > 0) {
                    ClientScreenState.field_i = 11;
                  }
                  this.openHighscoreSubmission(false, CampaignScoreState.field_e);
                  decompiledFrameRemainder0 = (var8 != 0);
                }
              }
              if ((decompiledFrameRemainder0) &&
                (AccountIdentifier.field_c >= 4)) {
                ClientScreenState.field_i = 1;
                if (this.field_jb > 0) {
                  this.field_zb = new ResearchScreen();
                  this.field_D = 0;
                  this.field_hb = 1;
                  if (Archive.field_a == 0) {
                    this.field_wb = new TutorialController(2);
                    this.field_wb.field_i = this;
                  }
                }
              }
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 2 &&
              AccountIdentifier.field_c >= 2) {
              ClientScreenState.field_i = 1;
              if (this.field_jb > 0) {
                this.field_zb = new ResearchScreen();
                this.field_D = 0;
                this.field_hb = 1;
              }
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 3 &&
              AccountIdentifier.field_c >= 3) {
              ClientScreenState.field_i = 1;
              if (this.field_jb > 0) {
                this.field_zb = new ResearchScreen();
                this.field_D = 0;
                this.field_hb = 1;
              }
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 4 &&
              AccountIdentifier.field_c >= 4) {
              ClientScreenState.field_i = 10;
              ProxyAuthenticationRequiredException.field_g = 20;
              if (CampaignScoreState.field_e == 0) {
                ClientScreenState.field_i = 0;
              }
              if (TutorialText.field_a > 0) {
                ClientScreenState.field_i = 11;
              }
              this.openHighscoreSubmission(false, CampaignScoreState.field_e);
            }
            if (0 > ConfirmedEmailAvailabilityValidator.field_q) {
              ConfirmedEmailAvailabilityValidator.field_q = -(ConfirmedEmailAvailabilityValidator.field_q + 1);
              ClientScreenState.field_i = 10;
              if (CampaignScoreState.field_e == 0) {
                ClientScreenState.field_i = 0;
              }
              ProxyAuthenticationRequiredException.field_g = 20;
              if (0 < TutorialText.field_a) {
                ClientScreenState.field_i = 11;
              }
              this.openHighscoreSubmission(false, CampaignScoreState.field_e);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.GC(" + param0 + ')');
        }
    }

    private final int readPackedFlag(byte param0, byte[] param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 86) {
            this.field_Y = true;
          }
          stackIn_4_0 = this.readPackedBits(param1, 1, -1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.DA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void drawCampaignBackdrop(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (0 == ConfirmedEmailAvailabilityValidator.field_q) {
            CampaignDataRequest.field_q[12].drawOpaque(0, 0);
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
            CampaignDataRequest.field_q[14].drawOpaque(0, 0);
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
            CampaignDataRequest.field_q[17].drawOpaque(0, 0);
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 3) {
            CampaignDataRequest.field_q[19].drawOpaque(0, 0);
          }
          if (!param0) {
            this.writePackedSixBitValue(10, (byte[]) null, 90);
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 4) {
            CampaignDataRequest.field_q[4].drawOpaque(0, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.W(" + param0 + ')');
        }
    }

    private final void initializeGameArchives(int param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (AccountEmailAndRegistration.field_b != null) {
            GameTextArchiveLoader.loadGameInterfaceText((byte) 96, AccountEmailAndRegistration.field_b);
            AccountEmailAndRegistration.field_b = null;
            CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
          }
          GameAssetState.field_a = GameArchiveAndMembershipSupport.openGameAssetArchive(1, -117);
          var2_int = -77 / ((param0 - 56) / 62);
          GrowableIntArray.field_a = GameArchiveAndMembershipSupport.openGameAssetArchive(2, -117);
          StartupMesh.field_G = GameArchiveAndMembershipSupport.openGameAssetArchive(3, -128);
          TextNameCredentials.field_h = GameArchiveAndMembershipSupport.openGameAssetArchive(4, -118);
          ArchiveNetworkClient.field_j = GameArchiveAndMembershipSupport.openGameAssetArchive(5, -125);
          IntrusiveDeque.field_c = GameArchiveAndMembershipSupport.openGameAssetArchive(6, -119);
          AccountErrorAndNoticeLayout.field_b = GameArchiveAndMembershipSupport.openGameAssetArchive(7, -128);
          NanoFrameTimer.setMembershipInterfaceArchives(109, ByteStorage.field_d, TextFieldValidator.field_i);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.LA(" + param0 + ')');
        }
    }

    private final void setMissionNumberTooltip(int param0, int param1) {
        RuntimeException runtimeException = null;
        int var3_int = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = this.field_Bb;
          if (ConfirmedEmailAvailabilityValidator.field_q == 0) {
            var3_int++;
          }
          if (1 == ConfirmedEmailAvailabilityValidator.field_q) {
            var3_int -= 2;
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
            var3_int -= 7;
          }
          if (ConfirmedEmailAvailabilityValidator.field_q == 3) {
            var3_int -= 10;
          }
          this.field_Eb = new String[2];
          this.field_Eb[0] = InteractiveWidget.field_G;
          if (param0 != 7) {
            return;
          }
          this.field_Eb[1] = var3_int + " " + BattleIndicatorBuffer.field_f[param1];
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.U(" + param0 + ',' + param1 + ')');
        }
    }

    private final void handleMainMenuInput(int param0) {
        int stackIn_51_0 = 0;
        boolean stackIn_64_0 = false;
        boolean stackIn_89_0 = false;
        int stackIn_103_0 = 0;
        int stackIn_139_0 = 0;
        int stackIn_175_0 = 0;
        int stackIn_218_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = field_V;
        try {
          TutorialText.field_a = 0;
          if (0 != (512 & DisplayMode.field_i)) {
            this.field_kb = 2;
          }
          if ((1024 & DisplayMode.field_i) != 0) {
            this.field_kb = 3;
          }
          if (0 != (DisplayMode.field_i & 2048)) {
            this.field_kb = 4;
          }
          if ((DisplayMode.field_i & 4096) != 0) {
            this.field_K = 3;
          }
          if (0 >= IntegerRecordRequest.field_o) {
            this.field_kb = 1;
          }
          TextFieldValidator.field_k = null;
          if (param0 < 80) {
            this.drawCenteredMenuText((String) null, 127, 65, -65, -32);
          }
          var2_int = -1;
          var3 = 0;
          if (DiskArchiveRequest.field_I == 1) {
            var2_int = this.field_xb;
          }
          var4 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!DefaultTextWidgetRenderer.pollKeyboardEvent(1)))) {
            if (34 == KeyboardState.field_c &&
              AccountFormLabels.field_e >= 2) {
              this.field_Cb = new LevelEditor();
            }
            if (KeyboardState.field_c == 84) {
              var2_int = this.field_xb;
              var3 = 0;
              MusicPatch.playIndexedSoundEffectWithIntGuard(77, 33);
            }
            if (97 == KeyboardState.field_c) {
              var3 = 1;
              var2_int = this.field_xb;
            }
            if (KeyboardState.field_c == 96) {
              var2_int = this.field_xb;
              var3 = -1;
            }
            if (98 == KeyboardState.field_c) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(68, 25);
              var4 = -1;
            }
            if (99 != KeyboardState.field_c) {
              continue;
            }
            var4 = 1;
            stackIn_51_0 = 80;
            if (var6 == 0) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(stackIn_51_0, 24);
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_51_0 = 0;
          }
          var5 = stackIn_51_0;
          if (null != ProgressMessageDialog.field_ib) {
            if (~var5 == ~var2_int &&
              var3 == 0) {
              this.initializeNewCampaign((byte) -121);
              this.restoreCampaignProgress(ProgressMessageDialog.field_ib, false, true);
              stackIn_64_0 = !(IntegerRecordRequest.field_o <= 0);
              BattleIndicator.field_h = stackIn_64_0;
              ConfirmedEmailAvailabilityValidator.field_q = 0;
              ClientScreenState.field_i = 1;
              if (this.field_Bb >= 3) {
                ConfirmedEmailAvailabilityValidator.field_q = 1;
              }
              if (this.field_Bb >= 8) {
                ConfirmedEmailAvailabilityValidator.field_q = 2;
              }
              ProxyAuthenticationRequiredException.field_g = 20;
              if (this.field_Bb >= 11) {
                ConfirmedEmailAvailabilityValidator.field_q = 3;
              }
            }
            var5++;
          }
          if (var5 == var2_int &&
            0 == var3 &&
            var3 == 0) {
            this.initializeNewCampaign((byte) 42);
            stackIn_89_0 = !(IntegerRecordRequest.field_o <= 0);
            BattleIndicator.field_h = stackIn_89_0;
          }
          var5++;
          if (this.field_kb > 1) {
            if (~var5 == ~var2_int) {
              if (var3 == 0) {
                stackIn_103_0 = (DisplayMode.field_j > 320) ? 1 : -1;
                var3 = stackIn_103_0;
              }
              if (var3 == 1 &&
                ConfirmedEmailAvailabilityValidator.field_q == -1 + this.field_kb) {
                var3 = 0;
              }
              if (var3 == -1 && (ConfirmedEmailAvailabilityValidator.field_q == 0 ||
                ConfirmedEmailAvailabilityValidator.field_q == 4)) {
                var3 = 0;
              }
              if (1 == var3) {
                ConfirmedEmailAvailabilityValidator.field_q = (1 + (ConfirmedEmailAvailabilityValidator.field_q + this.field_kb)) % this.field_kb;
                MusicPatch.playIndexedSoundEffectWithIntGuard(51, 24);
              }
              if (var3 == -1) {
                ConfirmedEmailAvailabilityValidator.field_q = (-1 + this.field_kb + ConfirmedEmailAvailabilityValidator.field_q) % this.field_kb;
                MusicPatch.playIndexedSoundEffectWithIntGuard(24, 25);
              }
            }
            var5++;
          }
          if (var5 == var2_int) {
            if (0 == var3) {
              stackIn_139_0 = (DisplayMode.field_j <= 320) ? -1 : 1;
              var3 = stackIn_139_0;
            }
            if (var3 == 1 &&
              Archive.field_a < this.field_K - 1) {
              Archive.field_a = Archive.field_a + 1;
              MusicPatch.playIndexedSoundEffectWithIntGuard(113, 24);
            }
            if (var3 == -1 &&
              0 < Archive.field_a) {
              Archive.field_a = Archive.field_a - 1;
              MusicPatch.playIndexedSoundEffectWithIntGuard(33, 25);
            }
          }
          var5++;
          if (0 != EquipmentInstance.field_f &&
            ~var5 == ~this.field_xb) {
            var2_int = this.field_xb;
          }
          if (~var5 == ~var2_int) {
            if (var3 == 0) {
              if ((328 + SectorCacheStore.field_e * 100 / 128) < DisplayMode.field_j) {
                stackIn_175_0 = 1;
              } else {
                stackIn_175_0 = ((320 + SectorCacheStore.field_e * 100 / 128 - 8) > DisplayMode.field_j) ? -1 : 0;
              }
              var3 = stackIn_175_0;
            }
            if (var3 == -1) {
              SectorCacheStore.field_e = SectorCacheStore.field_e - 16;
            }
            if (var3 == 1) {
              SectorCacheStore.field_e = SectorCacheStore.field_e + 16;
            }
            if (SectorCacheStore.field_e < 0) {
              SectorCacheStore.field_e = 0;
            }
            if (128 < SectorCacheStore.field_e) {
              SectorCacheStore.field_e = 128;
            }
            if (ClientNoticeSelectionState.field_g <= 0) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(31, 70);
              ClientNoticeSelectionState.field_g = 25;
            }
          }
          var5++;
          if (ClientNoticeSelectionState.field_g > 0) {
            ClientNoticeSelectionState.field_g = ClientNoticeSelectionState.field_g - 1;
          }
          if (EquipmentInstance.field_f != 0 &&
            ~var5 == ~this.field_xb) {
            var2_int = this.field_xb;
          }
          if (~var5 == ~var2_int) {
            if (var3 == 0) {
              if (DisplayMode.field_j <= 320 + (AccountCreationResultPanel.field_sb * 100 / 128 + 8)) {
                stackIn_218_0 = (DisplayMode.field_j >= 312 + 100 * AccountCreationResultPanel.field_sb / 128) ? 0 : -1;
              } else {
                stackIn_218_0 = 1;
              }
              var3 = stackIn_218_0;
            }
            if (-1 == var3) {
              AccountCreationResultPanel.field_sb = AccountCreationResultPanel.field_sb - 16;
            }
            if (1 == var3) {
              AccountCreationResultPanel.field_sb = AccountCreationResultPanel.field_sb + 16;
            }
            if (0 > AccountCreationResultPanel.field_sb) {
              AccountCreationResultPanel.field_sb = 0;
            }
            if (AccountCreationResultPanel.field_sb > 128) {
              AccountCreationResultPanel.field_sb = 128;
            }
            CampaignSaveResponseAndMusic.field_b.setMasterVolume(2 * AccountCreationResultPanel.field_sb, -103);
          }
          var5++;
          if (~var5 == ~var2_int &&
            0 == var3) {
            this.toggleFullscreen(109);
          }
          var5++;
          if (~var2_int == ~var5 &&
            var3 == 0) {
            ProxyAuthenticationRequiredException.field_g = 20;
            ReflectionCheckRequest.field_h = false;
            TextLayout.field_b = true;
            CheckboxWidgetRenderer.field_o = 0;
          }
          var5++;
          if (!this.field_Gb) {
            if (~var5 == ~var2_int &&
              0 == var3) {
              ProxyAuthenticationRequiredException.field_g = 20;
              ClientScreenState.field_i = 10;
            }
            var5++;
            if (var2_int == var5 &&
              var3 == 0) {
              ProxyAuthenticationRequiredException.field_g = 20;
              ReflectionCheckRequest.field_t = -1;
              ClientScreenState.field_i = 11;
            }
            var5++;
            if (var5 == var2_int &&
              0 == var3) {
              if (null != ClientSharedState.field_b) {
                SquadMemberProfile.exitFullscreen((byte) 60);
              }
              GrowableIntArray.openQuitPage(AppletAndClientServices.getHostApplet(false), 100);
            }
            var5++;
          }
          this.field_xb = this.field_xb + var4;
          if (this.field_xb < 0 &&
            var4 != 0) {
            this.field_xb = this.field_xb + var5;
          }
          if (this.field_xb > (-1 + var5)) {
            this.field_xb = this.field_xb - var5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.QB(" + param0 + ')');
        }
    }

    private final void writePackedSevenBitValue(byte[] param0, int param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -39) {
            return;
          }
          this.writePackedBits(param2, param0, 7, 117);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("Terraphoenix.GA(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void drawAchievementNotification(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        AchievementNotification var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = field_V;
        try {
          var2 = (AchievementNotification) (SquadMemberProfile.field_k.beginBackward(9272));
          if (param0) {
            return;
          }
          if (var2 != null) {
            var4 = this.field_R;
            if (var4 < 80) {
              var3 = -16 + -var4 / 2 + 480;
              if (var5 != 0) {
                if (var4 < 230) {
                  var3 = 424;
                  var3 = -48 + (357 + var4 / 2);
                } else {
                  var3 = -48 + (357 + var4 / 2);
                }
              }
            } else {
              if (var4 < 230) {
                var3 = 424;
                if (var5 != 0) {
                  var3 = -48 + (357 + var4 / 2);
                }
              } else {
                var3 = -48 + (357 + var4 / 2);
              }
            }
            var3 += 16;
            SoftwareRasterizer.fillRectangleAlpha(592 + (-FrameTimer.field_f.stringWidth(RandomAccessCacheFile.field_g[var2.field_n]) - 2), var3 - 2, 44 + FrameTimer.field_f.stringWidth(RandomAccessCacheFile.field_g[var2.field_n]), 40, 0, 64);
            StatefulWidgetStyle.field_w[var2.field_n].drawScaled(600, var3, 32, 32);
            FrameTimer.field_f.drawRightAligned(RandomAccessCacheFile.field_g[var2.field_n], 592, FrameTimer.field_f.field_s + var3, 16776960, -1);
            AlphaWidgetContainer.drawNineSliceFrame(SingleChildWidgetContainer.field_G, 43, -5 + var3, 40 + FrameTimer.field_f.stringWidth(RandomAccessCacheFile.field_g[var2.field_n]) + 7, (byte) -101, 592 - FrameTimer.field_f.stringWidth(RandomAccessCacheFile.field_g[var2.field_n]) - 5);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2_ref), "Terraphoenix.LB(" + param0 + ')');
        }
    }

    private final void loadAndInitializeGameResources(boolean param0, byte param1) {
        RuntimeException decompiledCaughtException = null;
        SoundCache var3 = null;
        Object var3_ref = null;
        int var3_int = 0;
        RuntimeException var3_ref2 = null;
        PcmResampler var4 = null;
        Object var4_ref = null;
        int var5 = 0;
        int var6 = 0;
        var6 = field_V;
        try {
          TextNameCredentials.clearStaticReferences(param1 ^ 22369);
          if (param0) {
            BitPacketBuffer.pumpClientUi(3795, RichTextWidget.field_P);
          }
          if (GameAssetState.field_a != null) {
            if (StartupMesh.field_G.ensureIndexLoaded(0) &&
              StartupMesh.field_G.tryLoadAllGroups((byte) -128)) {
              if (TextNameCredentials.field_h.ensureIndexLoaded(param1 ^ -107) &&
                TextNameCredentials.field_h.tryLoadAllGroups((byte) -128)) {
                if (ArchiveNetworkClient.field_j.ensureIndexLoaded(0) &&
                  ArchiveNetworkClient.field_j.tryLoadAllGroups((byte) -128)) {
                  if (IntrusiveDeque.field_c.ensureIndexLoaded(0) &&
                    IntrusiveDeque.field_c.tryLoadAllGroups((byte) -128)) {
                    if (GameAssetState.field_a.ensureIndexLoaded(0) &&
                      GameAssetState.field_a.tryLoadAllGroups((byte) -128)) {
                      if (GrowableIntArray.field_a.ensureIndexLoaded(0) &&
                        GrowableIntArray.field_a.tryLoadAllGroups((byte) -128)) {
                        if (ByteStorage.field_d.ensureIndexLoaded(0) &&
                          ByteStorage.field_d.tryLoadGroupByName(-3, "basic")) {
                          if (IntegerRecordRequest.field_o <= 0 && (!ByteStorage.field_d.ensureIndexLoaded(param1 + 107) ||
                            !ByteStorage.field_d.tryLoadGroupByName(-3, "benefits"))) {
                            DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("benefits", GameTextArchiveLoader.field_d, ByteStorage.field_d, StrongCacheEntry.field_w, 4650), (byte) 88, 40.0f);
                            return;
                          }
                          if (AccountErrorAndNoticeLayout.field_b.ensureIndexLoaded(param1 + 107) &&
                            AccountErrorAndNoticeLayout.field_b.tryLoadAllGroups((byte) -128)) {
                            DualLinkNode.setLoadingProgress(IsaacCipher.field_h, (byte) 58, 50.0f);
                            this.renderClientFrame((byte) -89);
                            if (!param0) {
                              return;
                            }
                            LoginPrefillAndInputSupport.settleDialogsForLoading(9407);
                            this.loadMenuAndBattleSprites(-2020);
                            CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
                            return;
                          }
                          DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("", ValidationStatusWidget.field_S, AccountErrorAndNoticeLayout.field_b, SecondaryNodeHashTable.field_a, param1 + 4757), (byte) -84, 45.0f);
                          return;
                        }
                        DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("basic", GameTextArchiveLoader.field_d, ByteStorage.field_d, StrongCacheEntry.field_w, 4650), (byte) -88, 35.0f);
                        return;
                      }
                      DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("", TutorialText.field_b, GrowableIntArray.field_a, EditableTextField.field_R, 4650), (byte) -124, 30.0f);
                      return;
                    }
                    DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("", ContactListEntry.field_Nb, GameAssetState.field_a, StrongCacheEntry.field_w, 4650), (byte) 110, 25.0f);
                    return;
                  }
                  DualLinkNode.setLoadingProgress("", (byte) -82, 20.0f);
                  return;
                }
                DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("", ContactListEntry.field_Nb, ArchiveNetworkClient.field_j, EquipmentCatalog.field_b, 4650), (byte) 64, 15.0f);
                return;
              }
              DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("", SquadInventory.field_b, TextNameCredentials.field_h, IntegerRecordRequest.field_h, 4650), (byte) -95, 10.0f);
              return;
            }
            DualLinkNode.setLoadingProgress(AccountCreationAndTokenLogin.formatNamedGroupLoadingProgress("", SquadInventory.field_b, StartupMesh.field_G, IntegerRecordRequest.field_h, 4650), (byte) -121, 5.0f);
            return;
          }
          if (param1 != -107) {
            this.drawCenteredMenuText((String) null, -98, 101, 14, 104);
          }
          if (GrowableIntArray.field_a != null) {
            DualLinkNode.setLoadingProgress(ClientErrorsAndLoadingText.field_f, (byte) -122, 60.0f);
            this.renderClientFrame((byte) -89);
            ImageProducerRasterBuffer.field_k = new byte[PasswordValidator.field_n.length][];
            var3_int = 0;
            while (PasswordValidator.field_n.length > var3_int) {
              ImageProducerRasterBuffer.field_k[var3_int] = GrowableIntArray.field_a.getFileByName("", PasswordValidator.field_n[var3_int] + ".lev", -21653);
              var3_int++;
              if (var6 != 0) {
                return;
              }
            }
            GrowableIntArray.field_a = null;
            CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
            return;
          }
          if (ArchiveNetworkClient.field_j != null) {
            DualLinkNode.setLoadingProgress(IndexedSpriteState.field_e, (byte) -119, 70.0f);
            this.renderClientFrame((byte) -89);
            CampaignMusicTracks.field_a = new MusicTrack[8];
            CampaignMusicTracks.field_a[7] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_music_title");
            CampaignMusicTracks.field_a[0] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_music_title(no voices)");
            CampaignMusicTracks.field_a[1] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_music_ingame_rural");
            CampaignMusicTracks.field_a[2] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_music_ingame_urban");
            CampaignMusicTracks.field_a[3] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_music_ingame_alienbase");
            CampaignMusicTracks.field_a[4] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_jingle_success_high_scores");
            CampaignMusicTracks.field_a[5] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_jingle_fail_high_scores");
            CampaignMusicTracks.field_a[6] = MusicTrack.load(ArchiveNetworkClient.field_j, "", "terraphoenix_jingle_mission_completed");
            ArchiveNetworkClient.field_j = null;
            CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
            return;
          }
          if (null == IntrusiveDeque.field_c) {
            DualLinkNode.setLoadingProgress(AccountNameAvailabilityValidator.field_q, (byte) -88, 90.0f);
            this.renderClientFrame((byte) -89);
            StrongCacheEntry.field_u = new Sprite(64, 32);
            StrongCacheEntry.field_u.bindAsRenderTarget();
            var3_int = 0;
            do {
              if (32 <= var3_int) {
                MessageKeys.field_b = new Sprite(64, 80);
                MessageKeys.field_b.bindAsRenderTarget();
                break;
              }
              SoftwareRasterizer.drawHorizontalLine(0, var3_int, 64, var3_int);
              var3_int++;
            } while (var6 == 0);
            var3_int = 0;
            do {
              if (var3_int >= 64) {
                DequeCursor.field_f.setAsRasterTarget(param1 ^ -107);
                ClientScreenState.field_i = 8;
                TooltipTheme.setTargetFrameRate(62, 50);
                DraggableWidgetContainer.selectMissionMusicTrack(false, 7);
                break;
              }
              SoftwareRasterizer.drawHorizontalLine(0, var3_int, 64, 16 - var3_int / 2);
              var3_int++;
            } while (var6 == 0);
            if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
              GuestPlayConfirmationForm.field_K = StatefulWidgetStyle.queueAchievementProgressRequest(4, (byte) -117);
              EditableTextField.field_M = AchievementProgressRequest.queueCampaignDataRequest(false, 6);
            }
            HighscorePlayerEntry.field_h = true;
            CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
            return;
          }
          DualLinkNode.setLoadingProgress(AccountNameAvailabilityValidator.field_q, (byte) -74, 80.0f);
          this.renderClientFrame((byte) -89);
          var3 = new SoundCache(StartupMesh.field_G, TextNameCredentials.field_h);
          var4 = new PcmResampler(22050, PcmPlayerService.field_u);
          TextNameCredentials.field_h = null;
          StartupMesh.field_G = null;
          var5 = 0;
          do {
            if (!(CampaignMusicTracks.field_a.length > var5)) {
              CampaignSaveResponseAndMusic.field_b.releasePatchSampleIds(-32499);
              IntrusiveDeque.field_c = null;
              GameApplet.field_g = new PcmSample[92];
              break;
            }
            CampaignSaveResponseAndMusic.field_b.prepareTrackSamples(IntrusiveDeque.field_c, var3, CampaignMusicTracks.field_a[var5], 128, 0);
            var5++;
          } while (var6 == 0);
          var5 = 0;
          while (var5 < 92) {
            if ((var5 < 1 ||
              var5 > 21) &&
              (var5 != 82 &&
              83 != var5)) {
              GameApplet.field_g[var5] = var3.getSoundEffectByName(MarkerScaleStyle.field_b[var5], param1 + 107).resample(var4);
            }
            if (var5 >= 1 &&
              var5 <= 21 ||
              (var5 == 82 ||
              83 == var5) || var6 != 0) {
              GameApplet.field_g[var5] = var3.getMusicSampleByName(-1, MarkerScaleStyle.field_b[var5]).resample(var4);
            }
            var5++;
            if (var6 == 0) {
              continue;
            }
            break;
          }
          var4_ref = null;
          var3_ref = null;
          CheckboxWidgetRenderer.resetFrameTimingHistory((byte) 47);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var3_ref2), "Terraphoenix.FC(" + param0 + ',' + param1 + ')');
        }
    }

    private final void restoreCampaignProgress(byte[] param0, boolean param1, boolean param2) {
        int stackIn_12_0 = 0;
        int stackIn_25_0 = 0;
        SquadMemberProfile stackIn_31_0 = null;
        byte[] stackIn_31_2 = null;
        boolean stackIn_32_3 = false;
        SquadMemberProfile stackIn_35_0 = null;
        int stackIn_35_1 = 0;
        boolean stackIn_36_3 = false;
        ArmorSelection stackIn_64_0 = null;
        boolean stackIn_65_2 = false;
        int stackIn_81_0 = 0;
        SquadMemberProfile stackIn_91_0 = null;
        boolean stackIn_92_2 = false;
        int stackIn_121_0 = 0;
        int stackIn_123_0 = 0;
        int stackIn_123_1 = 0;
        boolean stackIn_125_0 = false;
        int stackIn_136_0 = 0;
        int stackIn_143_0 = 0;
        int stackIn_158_0 = 0;
        int stackIn_162_0 = 0;
        int stackIn_162_1 = 0;
        boolean stackIn_178_1 = false;
        boolean stackIn_182_1 = false;
        RuntimeException stackIn_187_0 = null;
        StringBuilder stackIn_187_1 = null;
        String stackIn_188_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_124_0;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int stackIn_123_0Lifetime1;
        int stackIn_123_1Lifetime1;
        boolean stackIn_125_0Lifetime1;
        boolean stackOut_124_0Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var5Lifetime2;
        int var6Lifetime2;
        int var7Lifetime2;
        var8 = field_V;
        try {
          ViewportSizingController.field_t = 0;
          this.field_Db = false;
          RandomAccessCacheFile.field_b = 0;
          this.field_pb = this.readPackedFourBitValue(param0, 126);
          this.field_Bb = this.readPackedFourBitValue(param0, -26);
          LoginDialogAndParagraphLayout.field_a[2].field_e = param2;
          EquipmentCatalog.field_c[1].field_q = true;
          if (3 <= this.field_Bb) {
            EquipmentCatalog.field_c[2].field_q = false;
          }
          if (this.field_Bb >= 7) {
            LoginDialogAndParagraphLayout.field_a[1].field_e = false;
          }
          stackIn_12_0 = (this.readPackedFlag((byte) 86, param0) != 1) ? 0 : 1;
          boolean decompiledFrameCompleted2 = true;
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted3 = true;
          boolean decompiledFrameRemainder0 = true;
          var4_int = stackIn_12_0;
          if (var4_int == 0 &&
            !param1) {
            var5 = 0;
            while (12 > var5) {
              stackIn_123_0 = ~this.readPackedFlag((byte) 86, param0);
              stackIn_123_1 = -2;
              if (var8 != 0) {
                if (stackIn_123_0 < stackIn_123_1) {
                  stackOut_124_0 = EquipmentCatalog.field_c[var5].field_f;
                  stackIn_143_0 = stackOut_124_0 ? 1 : 0;
                  stackIn_125_0 = stackOut_124_0;
                  decompiledFrameCompleted2 = false;
                  break;
                }
                decompiledFrameCompleted1 = false;
                break;
              }
              stackIn_25_0 = (stackIn_123_0 != stackIn_123_1) ? 0 : 1;
              var6 = stackIn_25_0;
              if (var6 != 0) {
                this.field_nb[var5] = new SquadMemberProfile();
                stackIn_31_0 = this.field_nb[var5];
                stackIn_31_2 = (byte[]) (param0);
                stackIn_32_3 = !(param2);
                stackIn_31_0.field_t = this.readPackedSevenBitValue(stackIn_31_2, stackIn_32_3) + 25;
                stackIn_35_0 = this.field_nb[var5];
                stackIn_35_1 = 40;
                stackIn_36_3 = !(param2);
                stackIn_35_0.field_w = stackIn_35_1 + this.readPackedSixBitValue(stackIn_36_3, param0);
                this.field_nb[var5].field_v = this.readPackedSevenBitValue(param0, false);
                this.field_nb[var5].field_B = this.readPackedSevenBitValue(param0, false) + 25;
                this.field_nb[var5].field_e = this.readPackedEightBitValue(param0, (byte) -113);
                this.field_nb[var5].field_h = this.readPackedTwoBitValue(false, param0);
                this.field_nb[var5].field_g = this.readPackedEightBitValue(param0, (byte) -113);
                this.field_nb[var5].field_f = this.readPackedSevenBitValue(param0, false);
                this.field_nb[var5].restoreRecruitName(50);
                this.field_nb[var5].deriveRecruitPortraitIndex((byte) -118);
                var7 = this.readPackedEquipmentType(15418, param0);
                if (var7 != 19) {
                  this.field_nb[var5].field_b = new EquipmentInstance(var7);
                } else {
                  this.field_nb[var5].field_b = null;
                }
                var7 = this.readPackedEquipmentType(15418, param0);
                if (var7 != 19) {
                  this.field_nb[var5].field_A = new EquipmentInstance(var7);
                } else {
                  this.field_nb[var5].field_A = new EquipmentInstance(0);
                }
                var7 = this.readPackedTwoBitValue(false, param0);
                if (var7 != 0) {
                  if (var7 == 1) {
                    this.field_nb[var5].field_i = new EquipmentInstance(5);
                  }
                  if (var7 == 2) {
                    this.field_nb[var5].field_i = new EquipmentInstance(11);
                  }
                  this.field_nb[var5].field_i.field_d = this.readPackedThreeBitValue(param0, 3) + 1;
                } else {
                  this.field_nb[var5].field_i = null;
                }
                this.field_nb[var5].field_m = new ArmorSelection();
                stackIn_64_0 = this.field_nb[var5].field_m;
                stackIn_65_2 = !(param2);
                stackIn_64_0.field_f = this.readPackedTwoBitValue(stackIn_65_2, param0);
                this.field_nb[var5].recalculateEquipmentLoad((byte) -123);
              } else {
                this.field_nb[var5] = null;
              }
              var5++;
            }
            if ((decompiledFrameCompleted2) &&
              (decompiledFrameCompleted1)) {
              decompiledFrameRemainder0 = (var8 != 0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledFrameCompleted2) &&
            (decompiledFrameCompleted1)) {
            var5 = 0;
            while (var5 < 12) {
              var6 = var4_int;
              stackIn_121_0 = var5;
              if (var8 != 0) {
                decompiledFrameCompleted3 = false;
                break;
              }
              if (stackIn_121_0 > 0) {
                stackIn_81_0 = (this.readPackedFlag((byte) 86, param0) != 1) ? 0 : 1;
                var6 = stackIn_81_0;
              }
              if (var6 == 0) {
                this.field_nb[var5] = null;
              } else {
                this.field_nb[var5] = new SquadMemberProfile();
                this.field_nb[var5].field_t = this.readPackedSevenBitValue(param0, false) + 25;
                this.field_nb[var5].field_w = this.readPackedSixBitValue(false, param0) + 40;
                this.field_nb[var5].field_v = this.readPackedSevenBitValue(param0, false);
                this.field_nb[var5].field_B = 25 + this.readPackedSevenBitValue(param0, false);
                this.field_nb[var5].field_e = this.readPackedEightBitValue(param0, (byte) -113);
                stackIn_91_0 = this.field_nb[var5];
                stackIn_92_2 = !(param2);
                stackIn_91_0.field_h = this.readPackedTwoBitValue(stackIn_92_2, param0);
                this.field_nb[var5].field_g = this.readPackedSevenBitValue(param0, false);
                this.field_nb[var5].field_f = this.readPackedSevenBitValue(param0, false);
                this.field_nb[var5].restoreRecruitName(50);
                this.field_nb[var5].deriveRecruitPortraitIndex((byte) -92);
                var7 = this.readPackedEquipmentType(15418, param0);
                if (var7 != 19) {
                  this.field_nb[var5].field_b = new EquipmentInstance(var7);
                } else {
                  this.field_nb[var5].field_b = null;
                }
                var7 = this.readPackedEquipmentType(15418, param0);
                if (var7 == 19) {
                  this.field_nb[var5].field_A = new EquipmentInstance(0);
                } else {
                  this.field_nb[var5].field_A = new EquipmentInstance(var7);
                }
                var7 = this.readPackedTwoBitValue(false, param0);
                if (var7 != 0) {
                  if (var7 == 1) {
                    this.field_nb[var5].field_i = new EquipmentInstance(5);
                  }
                  if (var7 == 2) {
                    this.field_nb[var5].field_i = new EquipmentInstance(11);
                  }
                  this.field_nb[var5].field_i.field_d = 1 + this.readPackedThreeBitValue(param0, 3);
                } else {
                  this.field_nb[var5].field_i = null;
                }
                this.field_nb[var5].field_m = new ArmorSelection();
                this.field_nb[var5].field_m.field_f = this.readPackedTwoBitValue(false, param0);
                this.field_nb[var5].recalculateEquipmentLoad((byte) 68);
              }
              var5++;
            }
          }
          if ((decompiledFrameCompleted3) &&
            (decompiledFrameCompleted2) &&
            (decompiledFrameCompleted1)) {
            stackIn_121_0 = 0;
          }
          if ((decompiledFrameCompleted2) &&
            (decompiledFrameCompleted1)) {
            var5Lifetime2 = stackIn_121_0;
            while (true) {
              stackIn_123_0Lifetime1 = ~this.field_I.field_a.length;
              stackIn_123_1Lifetime1 = ~var5Lifetime2;
              if (stackIn_123_0Lifetime1 >= stackIn_123_1Lifetime1) {
                break;
              }
              stackOut_124_0Lifetime1 = EquipmentCatalog.field_c[var5Lifetime2].field_f;
              stackIn_143_0 = stackOut_124_0Lifetime1 ? 1 : 0;
              stackIn_125_0Lifetime1 = stackOut_124_0Lifetime1;
              if (var8 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_125_0Lifetime1) {
                stackIn_136_0 = (this.readPackedFlag((byte) 86, param0) != 1) ? 0 : 1;
                var6Lifetime2 = stackIn_136_0;
                var7Lifetime2 = this.readPackedFourBitValue(param0, 124);
                EquipmentCatalog.field_c[var5Lifetime2].field_t = var6Lifetime2 != 0;
                this.field_I.field_a[var5Lifetime2] = var7Lifetime2;
              } else {
                if (EquipmentCatalog.field_c[var5Lifetime2].field_q) {
                  var6Lifetime2 = this.readPackedFourBitValue(param0, -87);
                  this.field_I.field_a[var5Lifetime2] = var6Lifetime2;
                }
              }
              var5Lifetime2++;
            }
          }
          if ((decompiledFrameCompleted2) &&
            (decompiledFrameCompleted0)) {
            stackIn_143_0 = 0;
          }
          var5Lifetime1 = stackIn_143_0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(var5Lifetime1 < this.field_I.field_d.length)))) {
            stackIn_162_0 = 1;
            stackIn_162_1 = var5Lifetime1;
            if (var8 == 0) {
              if (stackIn_162_0 != stackIn_162_1) {
                if (var5Lifetime1 > 1) {
                  stackIn_158_0 = (this.readPackedFlag((byte) 86, param0) != 1) ? 0 : 1;
                  var6Lifetime1 = stackIn_158_0;
                  var7Lifetime1 = this.readPackedFourBitValue(param0, 124);
                  LoginDialogAndParagraphLayout.field_a[var5Lifetime1].field_l = var6Lifetime1 != 0;
                  this.field_I.field_d[var5Lifetime1] = var7Lifetime1;
                }
              } else {
                var6Lifetime1 = this.readPackedFourBitValue(param0, -101);
                this.field_I.field_d[var5Lifetime1] = var6Lifetime1;
              }
              var5Lifetime1++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            Archive.field_a = this.readPackedTwoBitValue(false, param0);
            QuickChatPhraseRepository.field_c = QuickChatPhraseRepository.field_c - CampaignScoreState.field_e;
            CampaignScoreState.field_e = this.readPackedBits(param0, 20, -1);
            ArchiveIndex.field_e = ArchiveIndex.field_e - CampaignScoreState.field_e;
            ClientStartupAndLoginServices.field_c = this.readPackedFourBitValue(param0, 127);
            this.field_Fb = this.readPackedFourBitValue(param0, 121);
            this.field_ub = this.readPackedTwoBitValue(false, param0);
            this.field_vb = this.readPackedTwoBitValue(false, param0);
            stackIn_162_0 = -1;
            stackIn_162_1 = ~this.readPackedFlag((byte) 86, param0);
          }
          if (stackIn_162_0 == stackIn_162_1) {
            this.field_jb = 0;
          }
          if (stackIn_162_0 != stackIn_162_1 ||
            var8 != 0) {
            this.field_zb = new ResearchScreen();
            this.field_jb = 1;
          }
          if (123 > param0.length) {
            this.field_ob = false;
            this.field_fb = false;
            if (var8 == 0) {
              return;
            }
          }
          stackIn_178_1 = (this.readPackedFlag((byte) 86, param0) == 1);
          this.field_fb = stackIn_178_1;
          stackIn_182_1 = (1 == this.readPackedFlag((byte) 86, param0));
          this.field_ob = stackIn_182_1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_187_0 = var4;
          stackIn_187_1 = new StringBuilder().append("Terraphoenix.VA(");
          if (param0 == null) {
            stackIn_188_2 = "null";
          } else {
            stackIn_188_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_187_0), ((StringBuilder) (Object) stackIn_187_1).append(stackIn_188_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void initializeClient(int param0) {
        int[] stackIn_9_0 = null;
        int stackIn_9_1 = 0;
        int stackIn_10_2 = 0;
        int[] stackIn_13_0 = null;
        int stackIn_13_1 = 0;
        int stackIn_14_2 = 0;
        int[] stackIn_17_0 = null;
        int stackIn_17_1 = 0;
        int stackIn_18_2 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_V;
        try {
          this.initializeFramework(8, 5000, 9, 0, 10, false, 26, 11);
          RichTextWidget.initializeEquipmentDefinitions(0);
          ByteStorage.initializeArmorDefinitions(false);
          MarkerScaleWidget.initializeEnemyUnitDefinitions(-4168);
          var2_int = 49 % ((-60 - param0) / 46);
          SquadEquipmentScreen.field_a = new int[256];
          HighscoreAndMembershipAssets.field_d = new int[256];
          StatefulWidgetStyle.field_B = new int[256];
          var3 = 0;
          while (256 > var3) {
            if (var4 != 0) {
              return;
            }
            stackIn_9_0 = SquadEquipmentScreen.field_a;
            stackIn_9_1 = var3;
            if (var3 >= 128) {
              stackIn_10_2 = -32896 + 257 * var3;
            } else {
              stackIn_10_2 = 0;
            }
            stackIn_9_0[stackIn_9_1] = stackIn_10_2 + var3 * 65536;
            stackIn_13_0 = HighscoreAndMembershipAssets.field_d;
            stackIn_13_1 = var3;
            if (var3 >= 128) {
              stackIn_14_2 = var3 * 65537 - 8388736;
            } else {
              stackIn_14_2 = 0;
            }
            stackIn_13_0[stackIn_13_1] = stackIn_14_2 + 256 * var3;
            stackIn_17_0 = StatefulWidgetStyle.field_B;
            stackIn_17_1 = var3;
            if (128 > var3) {
              stackIn_18_2 = 0;
            } else {
              stackIn_18_2 = (-128 + var3) * 65792;
            }
            stackIn_17_0[stackIn_17_1] = stackIn_18_2 + var3 * 1;
            var3++;
          }
          PcmPlayerService.configureAudio(22050, true, 10);
          ModalDialogHost.field_I = PcmPlayerService.createOutput(DirectByteStorage.field_l, (java.awt.Component) ((Object) DisplayNameSelectionPanel.field_G), 0, 4096);
          WidgetContainer.field_E = new PcmStreamMixer();
          ModalDialogHost.field_I.setRootStream(WidgetContainer.field_E);
          CampaignSaveResponseAndMusic.field_b = new MidiPcmStream();
          CampaignSaveResponseAndMusic.field_b.setChannelProgram(9, 128, -51);
          WidgetContainer.field_E.addChildStream(CampaignSaveResponseAndMusic.field_b);
          this.configureOptionalPacketHandlers(true, false, 13, true, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.I(" + param0 + ')');
        }
    }

    private final void drawMainMenu(int param0) {
        int discarded$0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_22_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_74_0 = 0;
        int stackIn_93_0 = 0;
        int stackIn_137_0 = 0;
        int stackIn_171_0 = 0;
        int stackIn_188_0 = 0;
        int stackIn_204_0 = 0;
        int stackIn_221_0 = 0;
        int stackIn_238_0 = 0;
        int stackIn_258_0 = 0;
        int stackIn_275_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        Object var14 = null;
        String var14_ref = null;
        int var15 = 0;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var8Lifetime5;
        int var8Lifetime6;
        int var8Lifetime7;
        int var8Lifetime8;
        var15 = field_V;
        try {
          this.drawCampaignBackdrop(true);
          var2_int = 400;
          this.advanceMenuPanelTransition(true, var2_int);
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var3 = 320;
            var4 = 240;
            this.drawMenuPanelGlow(-3407, var4, var3);
            SoftwareRasterizer.setClip(320 - (SquadInventory.field_c >> 1), 0, (SquadInventory.field_c >> 1) + 320, 480);
            var5 = this.field_xb;
            if (1 != EquipmentInstance.field_f &&
              this.field_Z == DisplayMode.field_j &&
              this.field_tb == MouseWheelInput.field_b) {
              stackIn_12_0 = 0;
            } else {
              stackIn_12_0 = 1;
            }
            var6 = stackIn_12_0;
            this.field_Z = DisplayMode.field_j;
            if (var6 != 0) {
              this.field_xb = -1;
            }
            this.field_tb = MouseWheelInput.field_b;
            if ((320 - SquadInventory.field_c / 2) <= DisplayMode.field_j &&
              DisplayMode.field_j < (320 + SquadInventory.field_c / 2)) {
              stackIn_22_0 = 1;
            } else {
              stackIn_22_0 = 0;
            }
            var7 = stackIn_22_0;
            if (var7 == 0) {
              var6 = 0;
            }
            var9 = 125;
            var10 = 30;
            var11 = 0;
            var12 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
            if (ProgressMessageDialog.field_ib != null) {
              boolean decompiledFrameRemainder8 = true;
              if (this.field_xb != var11 && (!(MouseWheelInput.field_b >= (4 + var9 - var10)) ||
                !(MouseWheelInput.field_b < (var9 + 4)) ||
                var6 == 0)) {
                stackIn_40_0 = 16777215;
                decompiledFrameRemainder8 = false;
              }
              else {
                stackIn_40_0 = var12;
              }
              var8 = stackIn_40_0;
              if (var12 == var8) {
                this.field_xb = var11;
              }
              ViewportSizingController.field_t = 0;
              RandomAccessCacheFile.field_b = 0;
              discarded$0 = this.readPackedFourBitValue(ProgressMessageDialog.field_ib, -23);
              var13 = this.readPackedFourBitValue(ProgressMessageDialog.field_ib, -26);
              if (var13 > 0) {
                var14 = null;
                if (var13 < 3) {
                  var14_ref = DisplayMode.field_b + GameLoginFlow.field_e + (var13 + 1);
                } else {
                  if (var13 < 8) {
                    var14_ref = AsyncUrlDownload.field_b + GameLoginFlow.field_e + (-2 + var13);
                  } else {
                    if (var13 >= 11) {
                      var14_ref = IterableNodeHashTable.field_d + GameLoginFlow.field_e + (-10 + var13);
                    } else {
                      var14_ref = CampaignDataRequest.field_h + GameLoginFlow.field_e + (-7 + var13);
                    }
                  }
                }
                FrameTimer.field_f.drawString(var14_ref, 320, var9, var8, 0);
                AccountRequestState.field_f.drawParagraph(ClientStartupAndLoginServices.field_e, -FrameTimer.field_f.stringWidth(var14_ref) + 320, -20 + var9, -16 + FrameTimer.field_f.stringWidth(var14_ref), 24, var8, 0, 2, 1, 12);
              }
              if (var13 <= 0 ||
                var15 != 0) {
                this.drawCenteredMenuText(ClientStartupAndLoginServices.field_e, 320, var8, var9, param0 ^ 122);
              }
              var9 = var9 + var10;
              var11++;
              if (var15 != 0) {
                var9 = var9 + var10 / 2;
              }
            } else {
              var9 = var9 + var10 / 2;
            }
            boolean decompiledFrameRemainder7 = true;
            if (~var11 != ~this.field_xb && (!((4 - var10 + var9) <= MouseWheelInput.field_b) ||
              !((var9 + 4) > MouseWheelInput.field_b) ||
              var6 == 0)) {
              stackIn_74_0 = 16777215;
              decompiledFrameRemainder7 = false;
            }
            else {
              stackIn_74_0 = var12;
            }
            var8Lifetime1 = stackIn_74_0;
            if (var12 == var8Lifetime1) {
              this.field_xb = var11;
            }
            this.drawCenteredMenuText(MessageKeys.field_e, 320, var8Lifetime1, var9, 124);
            var9 = var9 + var10;
            var11++;
            if (this.field_kb > 1) {
              boolean decompiledFrameRemainder6 = true;
              if (var11 != this.field_xb && (!(MouseWheelInput.field_b >= -var10 + (var9 + 4)) ||
                !(4 + var9 > MouseWheelInput.field_b) ||
                var6 == 0)) {
                stackIn_93_0 = 16777215;
                decompiledFrameRemainder6 = false;
              }
              else {
                stackIn_93_0 = var12;
              }
              var8Lifetime2 = stackIn_93_0;
              if (var8Lifetime2 == var12) {
                this.field_xb = var11;
              }
              if (0 == ConfirmedEmailAvailabilityValidator.field_q) {
                this.drawCenteredMenuText(MidiNoteMask.field_n, 320, var8Lifetime2, var9, 105);
              }
              if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
                this.drawCenteredMenuText(PasswordFieldStyle.field_D, 320, var8Lifetime2, var9, 108);
              }
              if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
                this.drawCenteredMenuText(LoginPrefillAndInputSupport.field_b, 320, var8Lifetime2, var9, 103);
              }
              if (ConfirmedEmailAvailabilityValidator.field_q == 3) {
                this.drawCenteredMenuText(GameArchiveAndMembershipSupport.field_h, 320, var8Lifetime2, var9, param0 ^ 115);
              }
              if (ConfirmedEmailAvailabilityValidator.field_q == 4) {
                this.drawCenteredMenuText(MidiNoteMask.field_n, 320, var8Lifetime2, var9, param0 ^ 116);
              }
              if (ConfirmedEmailAvailabilityValidator.field_q > 0 &&
                ConfirmedEmailAvailabilityValidator.field_q != 4) {
                this.drawCenteredMenuText("<lt>", 170, var8Lifetime2, var9, param0 ^ 117);
              }
              if (ConfirmedEmailAvailabilityValidator.field_q != this.field_kb - 1) {
                this.drawCenteredMenuText(">", 470, var8Lifetime2, var9, 105);
              }
              var9 = var9 + var10;
              var11++;
            }
            boolean decompiledFrameRemainder5 = true;
            if (~var11 != ~this.field_xb && (!(MouseWheelInput.field_b >= 4 + var9 - var10) ||
              !(4 + var9 > MouseWheelInput.field_b) ||
              var6 == 0)) {
              stackIn_137_0 = 16777215;
              decompiledFrameRemainder5 = false;
            }
            else {
              stackIn_137_0 = var12;
            }
            var8Lifetime3 = stackIn_137_0;
            if (var8Lifetime3 == var12) {
              this.field_xb = var11;
            }
            if (Archive.field_a == 0) {
              this.drawCenteredMenuText(UiWidget.field_i, 320, var8Lifetime3, var9, param0 ^ 122);
            }
            if (1 == Archive.field_a) {
              this.drawCenteredMenuText(AccountLoginDialogSupport.field_b, 320, var8Lifetime3, var9, 103);
            }
            if (2 == Archive.field_a) {
              this.drawCenteredMenuText(AccountEmailAndRegistration.field_a, 320, var8Lifetime3, var9, 104);
            }
            if (0 < Archive.field_a) {
              this.drawCenteredMenuText("<lt>", 195, var8Lifetime3, var9, 120);
            }
            if (Archive.field_a < this.field_K - 1) {
              this.drawCenteredMenuText(">", 445, var8Lifetime3, var9, 105);
            }
            boolean decompiledFrameRemainder4 = true;
            var9 = var9 + var10;
            var11++;
            if (~var11 != ~this.field_xb && (!((var9 - var10) <= MouseWheelInput.field_b) ||
              !(var9 + 4 > MouseWheelInput.field_b) ||
              var6 == 0)) {
              stackIn_171_0 = 16777215;
              decompiledFrameRemainder4 = false;
            }
            else {
              stackIn_171_0 = var12;
            }
            var8Lifetime4 = stackIn_171_0;
            if (~var12 == ~var8Lifetime4) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder3 = true;
            FrameTimer.field_f.drawRightAligned(MarkerScaleStyle.field_d, 320, var9, var8Lifetime4, 1);
            FrameTimer.field_f.drawString("--------------", 320, var9, var8Lifetime4, 1);
            this.drawCenteredMenuText("|", 100 * SectorCacheStore.field_e / 128 + 320, var8Lifetime4, var9, 118);
            var9 = var9 + var10;
            var11++;
            if (~this.field_xb != ~var11 && (!(MouseWheelInput.field_b >= var9 - var10 + 4) ||
              !(MouseWheelInput.field_b < (var9 + 4)) ||
              var6 == 0)) {
              stackIn_188_0 = 16777215;
              decompiledFrameRemainder3 = false;
            }
            else {
              stackIn_188_0 = var12;
            }
            var8Lifetime5 = stackIn_188_0;
            if (~var12 == ~var8Lifetime5) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder2 = true;
            FrameTimer.field_f.drawRightAligned(CampaignSaveQueue.field_d, 320, var9, var8Lifetime5, 1);
            FrameTimer.field_f.drawString("--------------", 320, var9, var8Lifetime5, 1);
            this.drawCenteredMenuText("|", 320 + AccountCreationResultPanel.field_sb * 100 / 128, var8Lifetime5, var9, 106);
            var11++;
            var9 = var9 + var10;
            if (var11 != this.field_xb && (!(4 - var10 + var9 <= MouseWheelInput.field_b) ||
              !(MouseWheelInput.field_b < (4 + var9)) ||
              var6 == 0)) {
              stackIn_204_0 = 16777215;
              decompiledFrameRemainder2 = false;
            }
            else {
              stackIn_204_0 = var12;
            }
            var8Lifetime6 = stackIn_204_0;
            if (~var12 == ~var8Lifetime6) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder1 = true;
            this.drawCenteredMenuText(ArchiveProvider.field_a, 320, var8Lifetime6, var9, 103);
            var11++;
            var9 = var9 + var10;
            if (~var11 != ~this.field_xb && (!(MouseWheelInput.field_b >= -var10 + (var9 + 4)) ||
              !((4 + var9) > MouseWheelInput.field_b) ||
              var6 == 0)) {
              stackIn_221_0 = 16777215;
              decompiledFrameRemainder1 = false;
            }
            else {
              stackIn_221_0 = var12;
            }
            var8Lifetime7 = stackIn_221_0;
            if (~var8Lifetime7 == ~var12) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder0 = true;
            this.drawCenteredMenuText(ClientSharedState.field_e, 320, var8Lifetime7, var9, 125);
            var11++;
            var9 = var9 + var10;
            if (~this.field_xb != ~var11 && (!((var9 + (-var10 + 4)) <= MouseWheelInput.field_b) ||
              !(MouseWheelInput.field_b < 4 + var9) ||
              var6 == 0)) {
              stackIn_238_0 = 16777215;
              decompiledFrameRemainder0 = false;
            }
            else {
              stackIn_238_0 = var12;
            }
            var8Lifetime8 = stackIn_238_0;
            if (~var8Lifetime8 == ~var12) {
              this.field_xb = var11;
            }
            if (!this.field_Gb) {
              boolean decompiledFrameRemainder10 = true;
              this.drawCenteredMenuText(HighscoreAndMembershipAssets.field_h, 320, var8Lifetime8, var9, 107);
              var11++;
              var9 = var9 + var10;
              if (var11 != this.field_xb && (!(MouseWheelInput.field_b >= 4 + (-var10 + var9)) ||
                !((var9 + 4) > MouseWheelInput.field_b) ||
                var6 == 0)) {
                stackIn_258_0 = 16777215;
                decompiledFrameRemainder10 = false;
              }
              else {
                stackIn_258_0 = var12;
              }
              var8Lifetime8 = stackIn_258_0;
              if (~var8Lifetime8 == ~var12) {
                this.field_xb = var11;
              }
              boolean decompiledFrameRemainder9 = true;
              this.drawCenteredMenuText(DelayedGamePacket.field_j, 320, var8Lifetime8, var9, param0 + 117);
              var9 = var9 + var10;
              var11++;
              if (var11 != this.field_xb && (!(MouseWheelInput.field_b >= (4 + (-var10 + var9))) ||
                !(MouseWheelInput.field_b < var9 + 4) ||
                var6 == 0)) {
                stackIn_275_0 = 16777215;
                decompiledFrameRemainder9 = false;
              }
              else {
                stackIn_275_0 = var12;
              }
              var8Lifetime8 = stackIn_275_0;
              if (~var8Lifetime8 == ~var12) {
                this.field_xb = var11;
              }
              this.drawCenteredMenuText(ModalDialog.field_I, 320, var8Lifetime8, var9, param0 + 103);
              var11++;
              var9 = var9 + var10;
            }
            if (~this.field_xb != ~var5) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(24, 22);
            }
            SoftwareRasterizer.resetClip();
            DequeCursor.field_f.setAsRasterTarget(0);
          }
          this.drawMenuPanelFrame(param0 ^ param0);
          this.drawMenuScanlineDistortion((byte) 108);
          TutorialText.field_e.drawOpaque(0, 0);
          FrameTimer.field_e.drawOpaque(0, 439);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.GB(" + param0 + ')');
        }
    }

    private final void drawCasualtyReport(int param0) {
        Object stackIn_77_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        String var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        Object var11 = null;
        int var12_int = 0;
        Sprite var12 = null;
        int var13 = 0;
        Sprite var12Lifetime1;
        Sprite var12Lifetime2;
        Sprite var12Lifetime3;
        var13 = field_V;
        try {
          var2_int = 611;
          this.advanceMenuPanelTransition(true, var2_int);
          this.drawCampaignBackdrop(true);
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var3 = 320;
            var4 = 240;
            this.drawMenuPanelGlow(-3407, var4, var3);
            this.field_X.drawBattleView(true, false);
            if (!this.field_X.field_u) {
              var6 = 110;
              var8 = 1;
              var9 = 1;
              var10 = 0;
              var11 = null;
              this.drawInsetPanel(0, 355, 284, 92, 95);
              var5 = 0;
              while (true) {
                if (var5 < 12) {
                  stackIn_77_0 = null;
                  if (var13 == 0) {
                    if (stackIn_77_0 != this.field_X.units[var5] &&
                      this.field_X.units[var5].field_Z != null) {
                      var7 = this.field_X.units[var5].field_Z.formatRecruitNameToWidth(-1426, 87);
                      var12_int = 8421504;
                      if (var8 > 0) {
                        var12_int = ArmourAssetsAndSpriteOutlines.field_s;
                        var8--;
                      }
                      if (null == this.field_X.units[var5].tile) {
                        if (null == var11) {
                          var11 = this.field_X.units[var5].field_Z;
                        }
                        var9 = 0;
                      } else {
                        var8 = 1;
                        var12_int = (4144959 & ArmourAssetsAndSpriteOutlines.field_s >> 2) + ((16711422 & ArmourAssetsAndSpriteOutlines.field_s) >> 1);
                        var10 = 1;
                      }
                      AccountRequestState.field_f.drawString(var7, 360, var6, var12_int, -1);
                      var6 += 20;
                    }
                    var5++;
                    continue;
                  }
                } else {
                  this.drawInsetPanel(0, 461, 150, 92, 160);
                  if (var10 != 0) {
                    this.field_lb.draw(351, 386);
                    if (DisplayMode.field_j >= 351 &&
                      DisplayMode.field_j < this.field_lb.field_r + 351 &&
                      386 <= MouseWheelInput.field_b &&
                      MouseWheelInput.field_b < (386 + this.field_lb.field_t)) {
                      SoftwareRasterizer.fillRectangleAlpha(351, 386, this.field_lb.field_r, this.field_lb.field_t, 16777215, 64);
                    }
                  }
                  if (var10 != 0) {
                    if (var9 == 0) {
                      AccountRequestState.field_f.drawParagraph(GameTextArchiveLoader.field_g + "<br><br>" + SocketConnector.field_c, 466, 92, 150, 150, 16777215, -1, 1, 1, 12);
                      if (var13 != 0) {
                        AccountRequestState.field_f.drawParagraph(SocketConnector.field_c, 466, 92, 150, 150, 16777215, -1, 1, 1, 12);
                        AccountRequestState.field_f.drawParagraph(GameTextArchiveLoader.field_g, 466, 92, 150, 150, 16777215, -1, 1, 1, 12);
                      }
                    } else {
                      AccountRequestState.field_f.drawParagraph(SocketConnector.field_c, 466, 92, 150, 150, 16777215, -1, 1, 1, 12);
                      if (var13 != 0) {
                        AccountRequestState.field_f.drawParagraph(GameTextArchiveLoader.field_g, 466, 92, 150, 150, 16777215, -1, 1, 1, 12);
                      }
                    }
                  } else {
                    AccountRequestState.field_f.drawParagraph(GameTextArchiveLoader.field_g, 466, 92, 150, 150, 16777215, -1, 1, 1, 12);
                  }
                  if (var9 != 0) {
                    this.field_Q.draw(456, 329);
                    if (456 > DisplayMode.field_j) {
                      break;
                    }
                    if (DisplayMode.field_j >= 624) {
                      break;
                    }
                    if (MouseWheelInput.field_b < 329) {
                      break;
                    }
                    if (MouseWheelInput.field_b >= 413) {
                      break;
                    }
                    SoftwareRasterizer.fillRectangleAlpha(456, 329, 168, 84, 16777215, 128);
                    if (var13 == 0) {
                      break;
                    }
                  }
                  this.drawInsetPanel(0, 461, 159, 252, 160);
                  AccountRequestState.field_f.drawString(((SquadMemberProfile) (var11)).formatRecruitNameToWidth(-1426, 160), 470, 263, 65280, -1);
                  if (((SquadMemberProfile) (var11)).field_m != null) {
                    var12 = Bzip2State.field_a[((SquadMemberProfile) (var11)).field_m.field_f];
                    var12.drawScaled(509, 281, 64, 64);
                  }
                  stackIn_77_0 = null;
                }
                if (stackIn_77_0 != ((SquadMemberProfile) (var11)).field_b) {
                  var12Lifetime1 = CampaignSaveRequest.field_i[((SquadMemberProfile) (var11)).field_b.field_g];
                  var12Lifetime1.drawScaled(25 + (-(var12Lifetime1.field_p / 2) + (-(var12Lifetime1.field_r / 4) + 460)), 50 - var12Lifetime1.field_v / 2 + 281 - var12Lifetime1.field_t / 4, 50, 100);
                }
                if (null != ((SquadMemberProfile) (var11)).field_A) {
                  var12Lifetime2 = CampaignSaveRequest.field_i[((SquadMemberProfile) (var11)).field_A.field_g];
                  var12Lifetime2.drawScaled(25 + (-(var12Lifetime2.field_r / 4) + 570) - var12Lifetime2.field_p / 2, -(var12Lifetime2.field_t / 4) + 281 - (var12Lifetime2.field_v / 2 - 50), 50, 100);
                }
                if (((SquadMemberProfile) (var11)).field_i == null) {
                  break;
                }
                var12Lifetime3 = CampaignSaveRequest.field_i[((SquadMemberProfile) (var11)).field_i.field_g];
                var12Lifetime3.draw(523, 352);
                break;
              }
            }
            DequeCursor.field_f.setAsRasterTarget(0);
          }
          this.drawMenuPanelFrame(0);
          this.drawMenuScanlineDistortion((byte) 58);
          TutorialText.field_e.drawOpaque(0, 0);
          FrameTimer.field_e.drawOpaque(0, 439);
          if (param0 > -95) {
            this.field_Db = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.CB(" + param0 + ')');
        }
    }

    private final void writePackedBits(int param0, byte[] param1, int param2, int param3) {
        int var6 = 0;
        int stackIn_13_0 = 0;
        int stackIn_13_1 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = field_V;
        try {
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (param2 <= 0))) {
            stackIn_13_0 = 0;
            stackIn_13_1 = 1 & param0;
            if (var6 == 0) {
              if (stackIn_13_0 < stackIn_13_1) {
                param1[ViewportSizingController.field_t] = (byte)ResizableModalDialog.bitwiseOr((int) param1[ViewportSizingController.field_t], 1 << RandomAccessCacheFile.field_b);
              }
              param2--;
              RandomAccessCacheFile.field_b = RandomAccessCacheFile.field_b + 1;
              param0 = param0 >> 1;
              if (RandomAccessCacheFile.field_b < 8) {
                continue;
              }
              ViewportSizingController.field_t = ViewportSizingController.field_t + 1;
              RandomAccessCacheFile.field_b = 0;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_13_0 = param3;
            stackIn_13_1 = 108;
          }
          if (stackIn_13_0 < stackIn_13_1) {
            this.field_eb = -96;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("Terraphoenix.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void disposeClient(byte param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (ClientSharedState.field_b != null) {
            SquadMemberProfile.exitFullscreen((byte) 125);
          }
          if (ModalDialogHost.field_I != null) {
            ModalDialogHost.field_I.dispose();
          }
          var2_int = 117 / ((-52 - param0) / 56);
          AgeValidator.shutdownGameClient(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.C(" + param0 + ')');
        }
    }

    private final void drawMenuPanelGlow(int param0, int param1, int param2) {
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        var6 = field_V;
        try {
          var4_int = 0;
          do {
            if (var4_int >= 192) {
              var4_int = 191;
              break;
            }
            MusicPatchNode.field_E[var4_int] = (AppletAndClientServices.bitwiseAnd(var4_int * AppletAndClientServices.bitwiseAnd(16646399, ArmourAssetsAndSpriteOutlines.field_s), -33423668) >>> 9) + (AppletAndClientServices.bitwiseAnd(33423514, AppletAndClientServices.bitwiseAnd(65280, ArmourAssetsAndSpriteOutlines.field_s) * var4_int) >> 9);
            var4_int++;
          } while (var6 == 0);
          if (SquadInventory.field_c > 449) {
            var4_int = 640 - SquadInventory.field_c;
          }
          SoftwareRasterizer.addRadialGlow(param2 << 4, param1 << 4, 2900, var4_int, MusicPatchNode.field_E);
          AccountRequestState.field_f.drawParagraphAlpha(CampaignSaveRequest.field_l, -(SquadInventory.field_c / 2) + 320, -600 - (-(24 * ((0 + HighscoreQuery.field_k) % 50)) - 120), 12, 240, ArmourAssetsAndSpriteOutlines.field_s, 0, 64, 1, 1, 24);
          AccountRequestState.field_f.drawParagraphAlpha(CampaignSaveRequest.field_l, -(SquadInventory.field_c / 2) + 320, 120 + (-25 + (HighscoreQuery.field_k + 25) % 50) * 24, 12, 240, ArmourAssetsAndSpriteOutlines.field_s, 0, 64, 1, 1, 24);
          AccountRequestState.field_f.drawParagraphAlpha(CampaignSaveRequest.field_l, 320 - (-(SquadInventory.field_c / 2) + 12), 120 + (HighscoreQuery.field_k + 12) % 50 * 24 - 600, 12, 240, ArmourAssetsAndSpriteOutlines.field_s, 0, 64, 1, 1, 24);
          AccountRequestState.field_f.drawParagraphAlpha(CampaignSaveRequest.field_l, SquadInventory.field_c / 2 + 320 - 12, 120 + (-25 + (HighscoreQuery.field_k + 37) % 50) * 24, 12, 240, ArmourAssetsAndSpriteOutlines.field_s, 0, 64, 1, 1, 24);
          var5 = 0;
          do {
            if (var5 >= 640) {
              var5 = 0;
              break;
            }
            SoftwareRasterizer.drawVerticalLineAlpha(var5, 0, 480, ArmourAssetsAndSpriteOutlines.field_s, 64);
            var5 += 4;
          } while (var6 == 0);
          if (param0 != -3407) {
            return;
          }
          while (480 > var5) {
            SoftwareRasterizer.drawHorizontalLineAlpha(0, var5, 640, ArmourAssetsAndSpriteOutlines.field_s, 64);
            var5 += 4;
            if (var6 != 0) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var4), "Terraphoenix.CA(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    private final int readPackedTwoBitValue(boolean param0, byte[] param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            this.drawAchievementNotification(false);
          }
          stackIn_4_0 = this.readPackedBits(param1, 2, -1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.S(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void drawMenuScanlineDistortion(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_V;
        try {
          boolean decompiledFrameCompleted0 = true;
          BeveledTextFieldStyle.field_x = BeveledTextFieldStyle.field_x + 1;
          if (Math.random() * 10.0 < (double)(10 - Math.abs(-10 + ProxyAuthenticationRequiredException.field_g))) {
            var2_int = 0;
            while (var2_int < 480) {
              SoftwareRasterizer.setClip(-(SquadInventory.field_c >> 1) + 320, var2_int, (SquadInventory.field_c >> 1) + 320, 1 + var2_int);
              var3 = (int)(Math.sin((double)(BeveledTextFieldStyle.field_x + var2_int) * 0.02) * (double)(640 - SquadInventory.field_c >> 2));
              TextHotspotBounds.field_m.drawAdditive(var3, 0, 256);
              SoftwareRasterizer.resetClip();
              var2_int++;
              if (var4 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if ((decompiledFrameCompleted0) &&
              (var4 != 0)) {
              SoftwareRasterizer.setClip(-(SquadInventory.field_c >> 1) + 320, 0, 320 + (SquadInventory.field_c >> 1), 480);
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 192);
              TextHotspotBounds.field_m.drawAdditive(0, 0, 256);
              SoftwareRasterizer.resetClip();
            }
          } else {
            SoftwareRasterizer.setClip(-(SquadInventory.field_c >> 1) + 320, 0, 320 + (SquadInventory.field_c >> 1), 480);
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 192);
            TextHotspotBounds.field_m.drawAdditive(0, 0, 256);
            SoftwareRasterizer.resetClip();
          }
          if (param0 < 54) {
            this.field_Q = (Sprite) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.AC(" + param0 + ')');
        }
    }

    private final void writePackedSixBitValue(int param0, byte[] param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.writePackedBits(param0, param1, 6, 121);
          if (param2 != 16419) {
            this.updateBattleScreenInput(117);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("Terraphoenix.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void openHighscoreLogin(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          ClientScreenState.field_i = 13;
          if (param0 != 16777215) {
            this.drawCenteredMenuText((String) null, -96, -14, -93, -127);
          }
          BrowserCookieSupport.initializeHighscoreMenuSelection((byte) 49, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.VB(" + param0 + ')');
        }
    }

    private final void writePackedTwoBitValue(byte[] param0, int param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.writePackedBits(param2, param0, 2, param1 - 522);
          if (param1 != 640) {
            this.field_rb = 39;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("Terraphoenix.IA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final void recruitAndEquipSquadMember(int param0, byte param1) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        var4 = field_V;
        try {
          this.field_nb[param0] = new SquadMemberProfile();
          this.field_nb[param0].field_b = null;
          this.field_nb[param0].field_A = new EquipmentInstance(0);
          if (param1 >= -67) {
            this.drawHighscoresScreen(-79);
          }
          boolean decompiledFrameRemainder1 = true;
          this.field_nb[param0].field_i = null;
          this.field_qb = param0;
          if (this.field_I.field_d[3] > 0) {
            this.field_nb[param0].field_m.field_f = 3;
            this.field_I.field_d[3] = this.field_I.field_d[3] - 1;
            decompiledFrameRemainder1 = (var4 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (this.field_I.field_d[2] <= 0) {
              if (!(0 >= this.field_I.field_d[1])) {
                this.field_nb[param0].field_m.field_f = 1;
                this.field_I.field_d[1] = this.field_I.field_d[1] - 1;
                if (var4 != 0) {
                  this.field_nb[param0].field_m.field_f = 2;
                  this.field_I.field_d[2] = this.field_I.field_d[2] - 1;
                }
              }
            } else {
              this.field_nb[param0].field_m.field_f = 2;
              this.field_I.field_d[2] = this.field_I.field_d[2] - 1;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          var3_int = -LoginDialogAndParagraphLayout.field_a[this.field_nb[param0].field_m.field_f].field_f + this.field_nb[param0].field_v;
          if (!(this.field_I.field_a[16] > 0) ||
            !(var3_int >= EquipmentCatalog.field_c[16].field_s)) {
            if (this.field_I.field_a[10] > 0 &&
              var3_int >= EquipmentCatalog.field_c[10].field_s) {
              this.field_nb[param0].field_b = new EquipmentInstance(10);
              this.field_I.field_a[10] = this.field_I.field_a[10] - 1;
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (!(this.field_I.field_a[7] > 0) ||
                !(EquipmentCatalog.field_c[7].field_s <= var3_int)) {
                if (this.field_I.field_a[18] > 0 &&
                  var3_int >= EquipmentCatalog.field_c[18].field_s) {
                  this.field_nb[param0].field_b = new EquipmentInstance(18);
                  this.field_I.field_a[18] = this.field_I.field_a[18] - 1;
                  decompiledFrameRemainder0 = (var4 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (this.field_I.field_a[2] > 0 &&
                    var3_int >= EquipmentCatalog.field_c[2].field_s) {
                    this.field_nb[param0].field_b = new EquipmentInstance(2);
                    this.field_I.field_a[2] = this.field_I.field_a[2] - 1;
                    decompiledFrameRemainder0 = (var4 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    if (!(0 < this.field_I.field_a[3]) ||
                      !(EquipmentCatalog.field_c[3].field_s <= var3_int)) {
                      if ((!(this.field_I.field_a[1] <= 0)) &&
                        (!(EquipmentCatalog.field_c[1].field_s > var3_int))) {
                        this.field_nb[param0].field_b = new EquipmentInstance(1);
                        this.field_I.field_a[1] = this.field_I.field_a[1] - 1;
                        if (var4 != 0) {
                          this.field_nb[param0].field_A = new EquipmentInstance(3);
                          this.field_I.field_a[3] = this.field_I.field_a[3] - 1;
                          this.field_nb[param0].field_b = new EquipmentInstance(7);
                          this.field_I.field_a[7] = this.field_I.field_a[7] - 1;
                          this.field_nb[param0].field_b = new EquipmentInstance(16);
                          this.field_I.field_a[16] = this.field_I.field_a[16] - 1;
                        }
                      }
                    } else {
                      this.field_nb[param0].field_A = new EquipmentInstance(3);
                      this.field_I.field_a[3] = this.field_I.field_a[3] - 1;
                      if (var4 != 0) {
                        this.field_nb[param0].field_b = new EquipmentInstance(7);
                        this.field_I.field_a[7] = this.field_I.field_a[7] - 1;
                        this.field_nb[param0].field_b = new EquipmentInstance(16);
                        this.field_I.field_a[16] = this.field_I.field_a[16] - 1;
                      }
                    }
                  }
                }
              } else {
                this.field_nb[param0].field_b = new EquipmentInstance(7);
                this.field_I.field_a[7] = this.field_I.field_a[7] - 1;
                if (var4 != 0) {
                  this.field_nb[param0].field_b = new EquipmentInstance(16);
                  this.field_I.field_a[16] = this.field_I.field_a[16] - 1;
                }
              }
            }
          } else {
            this.field_nb[param0].field_b = new EquipmentInstance(16);
            this.field_I.field_a[16] = this.field_I.field_a[16] - 1;
          }
          if (null != this.field_nb[param0].field_b) {
            var3_int = var3_int - EquipmentCatalog.field_c[this.field_nb[param0].field_b.field_g].field_s;
          }
          if (this.field_nb[param0].field_A != null) {
            var3_int = var3_int - EquipmentCatalog.field_c[this.field_nb[param0].field_A.field_g].field_s;
          }
          if (!(this.field_I.field_a[11] > 0) ||
            !(var3_int >= EquipmentCatalog.field_c[11].field_s) ||
            !EquipmentCatalog.field_c[11].field_t) {
            if ((!(this.field_I.field_a[5] <= 0)) &&
              (!(EquipmentCatalog.field_c[5].field_s > var3_int))) {
              this.field_nb[param0].field_i = new EquipmentInstance(5);
              this.field_nb[param0].field_i.field_d = 1;
              this.field_I.field_a[5] = this.field_I.field_a[5] - 1;
              var3_int = var3_int - EquipmentCatalog.field_c[5].field_s;
              if (var4 != 0) {
                this.field_nb[param0].field_i = new EquipmentInstance(11);
                this.field_nb[param0].field_i.field_d = 1;
                this.field_I.field_a[11] = this.field_I.field_a[11] - 1;
                var3_int = var3_int - EquipmentCatalog.field_c[11].field_s;
              }
            }
          } else {
            this.field_nb[param0].field_i = new EquipmentInstance(11);
            this.field_nb[param0].field_i.field_d = 1;
            this.field_I.field_a[11] = this.field_I.field_a[11] - 1;
            var3_int = var3_int - EquipmentCatalog.field_c[11].field_s;
          }
          if (null == this.field_nb[param0].field_b &&
            var3_int >= EquipmentCatalog.field_c[17].field_s &&
            this.field_I.field_a[17] > 0 &&
            EquipmentCatalog.field_c[17].field_t) {
            this.field_nb[param0].field_b = new EquipmentInstance(17);
            this.field_I.field_a[17] = this.field_I.field_a[17] - 1;
          }
          boolean decompiledSharedTail0 = (null == this.field_nb[param0].field_b);
          if (!decompiledSharedTail0) {
            MusicPatch.playIndexedSoundEffectWithIntGuard(88, EquipmentCatalog.field_c[this.field_nb[param0].field_b.field_g].field_n);
            decompiledSharedTail0 = (var4 != 0);
          }
          if ((decompiledSharedTail0) &&
            (this.field_nb[param0].field_A != null)) {
            MusicPatch.playIndexedSoundEffectWithIntGuard(16, EquipmentCatalog.field_c[this.field_nb[param0].field_A.field_g].field_n);
          }
          if (this.field_nb[param0].field_m != null) {
            if (this.field_nb[param0].field_m.field_f == 1) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(68, 36);
            }
            if (2 == this.field_nb[param0].field_m.field_f) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(110, 35);
            }
            if (3 == this.field_nb[param0].field_m.field_f) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(28, 39);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var3), "Terraphoenix.FB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void handleSquadEquipmentInput(int param0) {
        int dupTemp$2 = 0;
        int dupTemp$3 = 0;
        int dupTemp$4 = 0;
        EquipmentInstance dupTemp$5 = null;
        int dupTemp$6 = 0;
        int dupTemp$7 = 0;
        int dupTemp$8 = 0;
        int dupTemp$9 = 0;
        int dupTemp$10 = 0;
        int dupTemp$11 = 0;
        int dupTemp$12 = 0;
        EquipmentInstance dupTemp$13 = null;
        int fieldTemp$14 = 0;
        int dupTemp$15 = 0;
        EquipmentInstance dupTemp$16 = null;
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_121_0 = 0;
        int stackIn_121_1 = 0;
        SquadMemberProfile stackIn_478_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7_int = 0;
        SquadInventory var7 = null;
        int var8 = 0;
        int var9 = 0;
        SquadMemberProfile stackIn_478_0Lifetime1;
        SquadInventory var7Lifetime1;
        int fieldTemp$0Lifetime1;
        int fieldTemp$1Lifetime1;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime3;
        int var2_intLifetime4;
        int var4Lifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        var9 = field_V;
        try {
          if (DisplayMode.field_j >= (-IncomingPacketState.field_b.field_r + 624) &&
            DisplayMode.field_j <= 624 &&
            (-IncomingPacketState.field_b.field_t + (464 - this.field_N.field_f)) <= MouseWheelInput.field_b &&
            MouseWheelInput.field_b <= 464 - this.field_N.field_f) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = HighscoreQuery.field_h;
            if (DiskArchiveRequest.field_I == 1) {
              this.field_N.field_b = true;
              ClientScreenState.field_i = 1;
              MusicPatch.playIndexedSoundEffectWithIntGuard(70, 27);
              if (null != this.field_X) {
                ClientScreenState.field_i = 2;
              }
            }
          }
          if (!EquipmentCatalog.field_c[18].field_t &&
            this.field_I.field_a[18] > 0) {
            EquipmentCatalog.field_c[18].field_t = true;
          }
          if (!EquipmentCatalog.field_c[4].field_t &&
            this.field_I.field_a[4] > 0) {
            EquipmentCatalog.field_c[4].field_t = true;
          }
          if (EquipmentCatalog.field_c[8].field_t &&
            !EquipmentCatalog.field_c[9].field_t &&
            this.field_I.field_a[9] > 0) {
            EquipmentCatalog.field_c[9].field_t = true;
          }
          if (EquipmentCatalog.field_c[12].field_t &&
            !EquipmentCatalog.field_c[13].field_t &&
            0 < this.field_I.field_a[13]) {
            EquipmentCatalog.field_c[13].field_t = true;
          }
          var3 = 4;
          if (this.field_Bb > 0) {
            var3 = 8;
          }
          if (this.field_Bb > 3) {
            var3 = 12;
          }
          if (this.field_Bb > 12) {
            var3 = 0;
          }
          var4 = 0;
          var5 = 0;
          var6 = 0;
          while (var6 < 12) {
            stackIn_478_0 = this.field_nb[var6];
            if (var9 != 0) {
              while (true) {
                if (stackIn_478_0 != null) {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(62, 24);
                  while (true) {
                    if (KeyboardState.field_c == 96) {
                      while (true) {
                        fieldTemp$0 = this.field_qb - 1;
                        this.field_qb = this.field_qb - 1;
                        if (fieldTemp$0 < 0) {
                          this.field_qb = 11;
                        }
                        if (null == this.field_nb[this.field_qb]) {
                          continue;
                        }
                        break;
                      }
                      MusicPatch.playIndexedSoundEffectWithIntGuard(65, 25);
                    }
                    if (KeyboardState.field_c == 13) {
                      ClientScreenState.field_i = 1;
                      this.field_N.field_b = true;
                      MusicPatch.playIndexedSoundEffectWithIntGuard(105, 27);
                      return;
                    }
                    if (!DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
                      return;
                    }
                    if (KeyboardState.field_c == 97) {
                      break;
                    }
                    if (KeyboardState.field_c == 69) {
                      break;
                    }
                  }
                }
                fieldTemp$1 = this.field_qb + 1;
                this.field_qb = this.field_qb + 1;
                if (fieldTemp$1 >= 12) {
                  this.field_qb = 0;
                }
                stackIn_478_0 = this.field_nb[this.field_qb];
              }
            }
            if (stackIn_478_0 != null) {
              var5++;
            }
            var6++;
            if (var9 == 0) {
              continue;
            }
            break;
          }
          if (var5 < var3) {
            var5 = var3;
          }
          if (1 < var5) {
            var6 = 570 / (-1 + var5);
          }
          if (1 >= var5 ||
            var9 != 0) {
            var6 = 90;
          }
          if (param0 < var6) {
            var6 = 90;
          }
          var7_int = -1 + var5;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var7_int < 0))) {
            var8 = var6;
            stackIn_121_0 = this.field_qb;
            stackIn_121_1 = var7_int;
            if (var9 == 0) {
              if (stackIn_121_0 == stackIn_121_1) {
                var8 = 90;
              }
              var4Lifetime1 = var7_int * var6;
              if (var7_int > this.field_qb) {
                var4Lifetime1 = var4Lifetime1 + (-var6 + 90);
              }
              if (DisplayMode.field_j >= var4Lifetime1 &&
                MouseWheelInput.field_b >= 371 &&
                394 >= MouseWheelInput.field_b &&
                var4Lifetime1 + var8 >= DisplayMode.field_j) {
                var2_int = this.field_D - 1;
                this.field_Eb = new String[1];
                if (null == this.field_nb[var7_int]) {
                  this.field_Eb[0] = LoginMethodPreference.field_c;
                } else {
                  this.field_Eb[0] = SecondaryNodeDequeIterator.field_b + this.field_nb[var7_int].getRecruitNameWithRank(1);
                }
                if (1 == DiskArchiveRequest.field_I) {
                  MusicPatch.playIndexedSoundEffectWithIntGuard(80, 33);
                  if (null != this.field_nb[var7_int]) {
                    this.field_qb = var7_int;
                  } else {
                    this.field_ob = false;
                    this.recruitAndEquipSquadMember(var7_int, (byte) -104);
                  }
                }
              }
              var7_int--;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_121_0 = -1;
            stackIn_121_1 = ~this.field_gb;
          }
          if (stackIn_121_0 > stackIn_121_1) {
            this.field_Eb = new String[1];
            var2_intLifetime1 = this.field_gb - 1;
            this.field_Eb[0] = EmailFormatValidator.field_n + EquipmentCatalog.field_c[var2_intLifetime1].field_j;
          }
          if (0 > this.field_gb) {
            this.field_Eb = new String[1];
            var2_intLifetime2 = -1 - this.field_gb;
            this.field_Eb[0] = EmailFormatValidator.field_n + LoginDialogAndParagraphLayout.field_a[var2_intLifetime2].field_m;
          }
          boolean decompiledFrameRemainder1 = true;
          if (this.field_gb > 0) {
            var2_intLifetime3 = -1 + this.field_gb;
            var7 = this.field_I;
            if ((!this.field_yb) &&
              (decompiledFrameRemainder1 = (DiskArchiveRequest.field_I != 0)) &&
              (decompiledFrameRemainder1 = (null != this.field_nb[this.field_qb]))) {
              if (var2_intLifetime3 != 0 &&
                3 != var2_intLifetime3 &&
                8 != var2_intLifetime3 &&
                var2_intLifetime3 != 12 &&
                var2_intLifetime3 != 5 &&
                var2_intLifetime3 != 11) {
                if (null == this.field_nb[this.field_qb].field_b) {
                  this.field_nb[this.field_qb].field_b = new EquipmentInstance(var2_intLifetime3);
                  MusicPatch.playIndexedSoundEffectWithIntGuard(31, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                  var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                  decompiledFrameRemainder1 = (var9 != 0);
                }
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = (this.field_nb[this.field_qb].field_b.field_g != var2_intLifetime3))) {
                  dupTemp$2 = this.field_nb[this.field_qb].field_b.field_g;
                  var7.field_a[dupTemp$2] = var7.field_a[dupTemp$2] + 1;
                  this.field_nb[this.field_qb].field_b = new EquipmentInstance(var2_intLifetime3);
                  MusicPatch.playIndexedSoundEffectWithIntGuard(99, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                  var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                  decompiledFrameRemainder1 = (var9 != 0);
                }
              }
              if (decompiledFrameRemainder1) {
                if (var2_intLifetime3 == 0 ||
                  var2_intLifetime3 == 3 ||
                  var2_intLifetime3 == 8 ||
                  var2_intLifetime3 == 12) {
                  if (null == this.field_nb[this.field_qb].field_A) {
                    this.field_nb[this.field_qb].field_A = new EquipmentInstance(var2_intLifetime3);
                    MusicPatch.playIndexedSoundEffectWithIntGuard(61, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                    var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                    decompiledFrameRemainder1 = (var9 != 0);
                  }
                  if ((decompiledFrameRemainder1) &&
                    (decompiledFrameRemainder1 = (~var2_intLifetime3 != ~this.field_nb[this.field_qb].field_A.field_g))) {
                    dupTemp$3 = this.field_nb[this.field_qb].field_A.field_g;
                    var7.field_a[dupTemp$3] = var7.field_a[dupTemp$3] + 1;
                    this.field_nb[this.field_qb].field_A = new EquipmentInstance(var2_intLifetime3);
                    MusicPatch.playIndexedSoundEffectWithIntGuard(25, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                    var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                    decompiledFrameRemainder1 = (var9 != 0);
                  }
                }
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameRemainder1 = (5 == var2_intLifetime3 ||
                  var2_intLifetime3 == 11))) {
                  if (this.field_nb[this.field_qb].field_i == null) {
                    this.field_nb[this.field_qb].field_i = new EquipmentInstance(var2_intLifetime3);
                    MusicPatch.playIndexedSoundEffectWithIntGuard(49, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                    this.field_nb[this.field_qb].field_i.field_d = 1;
                    var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                    decompiledFrameRemainder1 = (var9 != 0);
                  }
                  if (decompiledFrameRemainder1) {
                    if (var2_intLifetime3 != this.field_nb[this.field_qb].field_i.field_g) {
                      dupTemp$4 = this.field_nb[this.field_qb].field_i.field_g;
                      var7.field_a[dupTemp$4] = var7.field_a[dupTemp$4] + this.field_nb[this.field_qb].field_i.field_d;
                      this.field_nb[this.field_qb].field_i = new EquipmentInstance(var2_intLifetime3);
                      MusicPatch.playIndexedSoundEffectWithIntGuard(34, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                      this.field_nb[this.field_qb].field_i.field_d = 1;
                      var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                      decompiledFrameRemainder1 = (var9 != 0);
                    }
                    if ((decompiledFrameRemainder1) &&
                      (decompiledFrameRemainder1 = !(this.field_nb[this.field_qb].field_i.field_d >= 8))) {
                      MusicPatch.playIndexedSoundEffectWithIntGuard(114, EquipmentCatalog.field_c[var2_intLifetime3].field_n);
                      dupTemp$5 = this.field_nb[this.field_qb].field_i;
                      dupTemp$5.field_d = dupTemp$5.field_d + 1;
                      var7.field_a[var2_intLifetime3] = var7.field_a[var2_intLifetime3] - 1;
                      decompiledFrameRemainder1 = (var9 != 0);
                    }
                  }
                }
              }
            }
            if (decompiledFrameRemainder1) {
              this.field_Eb = new String[1];
              this.field_Eb[0] = NodeHashTableIterator.field_b + EquipmentCatalog.field_c[var2_intLifetime3].field_j;
              if (DiskArchiveRequest.field_I != 0 &&
                this.field_Fb > 0 &&
                this.field_I.field_a[var2_intLifetime3] <= 50) {
                this.field_Fb = this.field_Fb - 1;
                var8Lifetime1 = 1;
                if (var2_intLifetime3 == 3) {
                  var8Lifetime1 = 2;
                }
                if (var2_intLifetime3 == 5) {
                  var8Lifetime1 = 4;
                }
                if (5 == var2_intLifetime3 &&
                  EquipmentCatalog.field_c[11].field_t) {
                  var8Lifetime1 = 8;
                }
                if (2 == var2_intLifetime3 &&
                  EquipmentCatalog.field_c[10].field_t) {
                  var8Lifetime1 = 2;
                }
                if (var2_intLifetime3 == 18 &&
                  EquipmentCatalog.field_c[10].field_t) {
                  var8Lifetime1 = 2;
                }
                if (var2_intLifetime3 == 7 &&
                  EquipmentCatalog.field_c[16].field_t) {
                  var8Lifetime1 = 2;
                }
                if (var2_intLifetime3 == 6 &&
                  EquipmentCatalog.field_c[16].field_t) {
                  var8Lifetime1 = 2;
                }
                if (var2_intLifetime3 == 2 &&
                  EquipmentCatalog.field_c[16].field_t) {
                  var8Lifetime1 = 4;
                }
                if (var2_intLifetime3 == 18 &&
                  EquipmentCatalog.field_c[16].field_t) {
                  var8Lifetime1 = 4;
                }
                this.field_I.field_a[var2_intLifetime3] = this.field_I.field_a[var2_intLifetime3] + var8Lifetime1;
                MusicPatch.playIndexedSoundEffectWithIntGuard(106, 24);
              }
            }
          }
          boolean decompiledFrameRemainder0 = true;
          if (this.field_gb < 0) {
            var2_intLifetime4 = -1 - this.field_gb;
            var7Lifetime1 = this.field_I;
            if (this.field_yb) {
              this.field_Eb = new String[1];
              this.field_Eb[0] = NodeHashTableIterator.field_b + LoginDialogAndParagraphLayout.field_a[var2_intLifetime4].field_m;
              decompiledFrameRemainder0 = (DiskArchiveRequest.field_I != 0);
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameRemainder0 = !(0 >= this.field_Fb))) {
                this.field_Fb = this.field_Fb - 1;
                var8Lifetime2 = 1;
                if (1 == var2_intLifetime4 &&
                  LoginDialogAndParagraphLayout.field_a[2].field_l) {
                  var8Lifetime2 = 2;
                }
                if (1 == var2_intLifetime4 &&
                  LoginDialogAndParagraphLayout.field_a[3].field_l) {
                  var8Lifetime2 = 4;
                }
                if (var2_intLifetime4 == 2 &&
                  LoginDialogAndParagraphLayout.field_a[3].field_l) {
                  var8Lifetime2 = 2;
                }
                this.field_I.field_d[var2_intLifetime4] = this.field_I.field_d[var2_intLifetime4] + var8Lifetime2;
                MusicPatch.playIndexedSoundEffectWithIntGuard(60, 24);
                decompiledFrameRemainder0 = (var9 != 0);
              }
            }
            if ((decompiledFrameRemainder0) &&
              (DiskArchiveRequest.field_I != 0)) {
              if (null == this.field_nb[this.field_qb].field_m) {
                this.field_nb[this.field_qb].field_m = new ArmorSelection();
                if (var9 != 0) {
                  dupTemp$6 = this.field_nb[this.field_qb].field_m.field_f;
                  var7Lifetime1.field_d[dupTemp$6] = var7Lifetime1.field_d[dupTemp$6] + 1;
                }
              } else {
                dupTemp$6 = this.field_nb[this.field_qb].field_m.field_f;
                var7Lifetime1.field_d[dupTemp$6] = var7Lifetime1.field_d[dupTemp$6] + 1;
              }
              this.field_nb[this.field_qb].field_m.field_f = var2_intLifetime4;
              if (var2_intLifetime4 == 1) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(78, 36);
              }
              if (2 == var2_intLifetime4) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(119, 35);
              }
              if (var2_intLifetime4 == 3) {
                MusicPatch.playIndexedSoundEffectWithIntGuard(72, 39);
              }
              var7Lifetime1.field_d[var2_intLifetime4] = var7Lifetime1.field_d[var2_intLifetime4] - 1;
            }
          }
          if (DisplayMode.field_j >= 361 &&
            138 <= MouseWheelInput.field_b &&
            DisplayMode.field_j <= 436 &&
            288 >= MouseWheelInput.field_b &&
            null != this.field_nb[this.field_qb].field_b) {
            if (this.field_nb[this.field_qb].field_b != null) {
              this.field_Eb = new String[1];
              this.field_Eb[0] = BattleProjectile.field_q + EquipmentCatalog.field_c[this.field_nb[this.field_qb].field_b.field_g].field_j;
            }
            if (DiskArchiveRequest.field_I != 0) {
              dupTemp$7 = this.field_nb[this.field_qb].field_b.field_g;
              this.field_I.field_a[dupTemp$7] = this.field_I.field_a[dupTemp$7] + 1;
              this.field_nb[this.field_qb].field_b = null;
              MusicPatch.playIndexedSoundEffectWithIntGuard(120, 34);
            }
          }
          if (DisplayMode.field_j >= 556 &&
            MouseWheelInput.field_b >= 138 &&
            631 >= DisplayMode.field_j &&
            250 >= MouseWheelInput.field_b &&
            this.field_nb[this.field_qb].field_A != null) {
            if (this.field_nb[this.field_qb].field_A.field_g != 0) {
              this.field_Eb = new String[1];
              this.field_Eb[0] = BattleProjectile.field_q + EquipmentCatalog.field_c[this.field_nb[this.field_qb].field_A.field_g].field_j;
            }
            if (DiskArchiveRequest.field_I != 0) {
              dupTemp$8 = this.field_nb[this.field_qb].field_A.field_g;
              this.field_I.field_a[dupTemp$8] = this.field_I.field_a[dupTemp$8] + 1;
              this.field_nb[this.field_qb].field_A = null;
              if (0 < this.field_I.field_a[0]) {
                this.field_nb[this.field_qb].field_A = new EquipmentInstance(0);
                dupTemp$9 = this.field_nb[this.field_qb].field_A.field_g;
                this.field_I.field_a[dupTemp$9] = this.field_I.field_a[dupTemp$9] - 1;
              }
              MusicPatch.playIndexedSoundEffectWithIntGuard(37, 34);
            }
          }
          if (DisplayMode.field_j >= 453 &&
            MouseWheelInput.field_b >= 138 &&
            DisplayMode.field_j <= 540 &&
            MouseWheelInput.field_b <= 225 &&
            null != this.field_nb[this.field_qb].field_m) {
            if (0 != this.field_nb[this.field_qb].field_m.field_f) {
              this.field_Eb = new String[1];
              this.field_Eb[0] = BattleProjectile.field_q + LoginDialogAndParagraphLayout.field_a[this.field_nb[this.field_qb].field_m.field_f].field_m;
            }
            if (DiskArchiveRequest.field_I != 0) {
              dupTemp$10 = this.field_nb[this.field_qb].field_m.field_f;
              this.field_I.field_d[dupTemp$10] = this.field_I.field_d[dupTemp$10] + 1;
              this.field_nb[this.field_qb].field_m.field_f = 0;
              if (0 < this.field_I.field_d[0]) {
                this.field_I.field_d[0] = this.field_I.field_d[0] - 1;
              }
              MusicPatch.playIndexedSoundEffectWithIntGuard(81, 34);
            }
          }
          if (DisplayMode.field_j >= 578 &&
            MouseWheelInput.field_b >= 272 &&
            DisplayMode.field_j <= 628 &&
            MouseWheelInput.field_b <= 322 &&
            null != this.field_nb[this.field_qb].field_i) {
            if (this.field_nb[this.field_qb].field_i != null) {
              this.field_Eb = new String[1];
              this.field_Eb[0] = BattleProjectile.field_q + EquipmentCatalog.field_c[this.field_nb[this.field_qb].field_i.field_g].field_j;
            }
            if (DiskArchiveRequest.field_I != 0) {
              dupTemp$11 = this.field_nb[this.field_qb].field_i.field_g;
              this.field_I.field_a[dupTemp$11] = this.field_I.field_a[dupTemp$11] + this.field_nb[this.field_qb].field_i.field_d;
              this.field_nb[this.field_qb].field_i = null;
              MusicPatch.playIndexedSoundEffectWithIntGuard(22, 34);
            }
          }
          if (578 <= DisplayMode.field_j &&
            MouseWheelInput.field_b >= 312 &&
            DisplayMode.field_j <= 590 &&
            MouseWheelInput.field_b <= 334 &&
            this.field_nb[this.field_qb].field_i != null) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = KeyboardState.field_b;
            if (0 != DiskArchiveRequest.field_I) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(65, 25);
              dupTemp$12 = this.field_nb[this.field_qb].field_i.field_g;
              this.field_I.field_a[dupTemp$12] = this.field_I.field_a[dupTemp$12] + 1;
              dupTemp$13 = this.field_nb[this.field_qb].field_i;
              fieldTemp$14 = dupTemp$13.field_d - 1;
              dupTemp$13.field_d = dupTemp$13.field_d - 1;
              if (fieldTemp$14 <= 0) {
                this.field_nb[this.field_qb].field_i = null;
              }
            }
          }
          if (DisplayMode.field_j >= 616 &&
            312 <= MouseWheelInput.field_b &&
            DisplayMode.field_j <= 628 &&
            MouseWheelInput.field_b <= 334 &&
            null != this.field_nb[this.field_qb].field_i &&
            this.field_I.field_a[this.field_nb[this.field_qb].field_i.field_g] > 0 &&
            8 > this.field_nb[this.field_qb].field_i.field_d) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = PcmResampler.field_a;
            if (DiskArchiveRequest.field_I != 0) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(23, 24);
              dupTemp$15 = this.field_nb[this.field_qb].field_i.field_g;
              this.field_I.field_a[dupTemp$15] = this.field_I.field_a[dupTemp$15] - 1;
              dupTemp$16 = this.field_nb[this.field_qb].field_i;
              dupTemp$16.field_d = dupTemp$16.field_d + 1;
            }
          }
          while (true) {
            if (!DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
              return;
            }
            if (KeyboardState.field_c == 97 ||
              KeyboardState.field_c == 69) {
              while (true) {
                fieldTemp$1Lifetime1 = this.field_qb + 1;
                this.field_qb = this.field_qb + 1;
                if (fieldTemp$1Lifetime1 >= 12) {
                  this.field_qb = 0;
                }
                stackIn_478_0Lifetime1 = this.field_nb[this.field_qb];
                if (stackIn_478_0Lifetime1 == null) {
                  continue;
                }
                break;
              }
              MusicPatch.playIndexedSoundEffectWithIntGuard(62, 24);
            }
            if (KeyboardState.field_c == 96) {
              while (true) {
                fieldTemp$0Lifetime1 = this.field_qb - 1;
                this.field_qb = this.field_qb - 1;
                if (fieldTemp$0Lifetime1 < 0) {
                  this.field_qb = 11;
                }
                if (null == this.field_nb[this.field_qb]) {
                  continue;
                }
                break;
              }
              MusicPatch.playIndexedSoundEffectWithIntGuard(65, 25);
            }
            if (KeyboardState.field_c != 13) {
              continue;
            }
            ClientScreenState.field_i = 1;
            this.field_N.field_b = true;
            MusicPatch.playIndexedSoundEffectWithIntGuard(105, 27);
            if (var9 != 0) {
              return;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.NA(" + param0 + ')');
        }
    }

    private final int readPackedEightBitValue(byte[] param0, byte param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == -113) {
            stackIn_4_0 = this.readPackedBits(param0, 8, -1);
            return stackIn_4_0;
          }
          stackIn_2_0 = 69;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.EA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawOptionsMenu(byte param0) {
        int stackIn_20_0 = 0;
        int stackIn_30_0 = 0;
        int stackIn_47_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_98_0 = 0;
        int stackIn_115_0 = 0;
        int stackIn_131_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var8Lifetime5;
        var13 = field_V;
        try {
          if (TextFieldValidator.field_k != null) {
            TextFieldValidator.field_k.drawOpaque(0, 0);
            if (var13 != 0) {
              this.drawCampaignBackdrop(true);
            }
          } else {
            this.drawCampaignBackdrop(true);
          }
          var2_int = 280;
          this.advanceMenuPanelTransition(true, var2_int);
          GameAssetState.field_i = -1;
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var3 = 320;
            var4 = 240;
            this.drawMenuPanelGlow(-3407, var4, var3);
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 192);
            var5 = this.field_xb;
            if (EquipmentInstance.field_f != 1 &&
              this.field_Z == DisplayMode.field_j &&
              this.field_tb == MouseWheelInput.field_b) {
              stackIn_20_0 = 0;
            } else {
              stackIn_20_0 = 1;
            }
            var6 = stackIn_20_0;
            this.field_tb = MouseWheelInput.field_b;
            if (var6 != 0) {
              this.field_xb = -1;
            }
            this.field_Z = DisplayMode.field_j;
            if (320 - SquadInventory.field_c / 2 <= DisplayMode.field_j &&
              320 + SquadInventory.field_c / 2 > DisplayMode.field_j) {
              stackIn_30_0 = 1;
            } else {
              stackIn_30_0 = 0;
            }
            var7 = stackIn_30_0;
            this.drawCenteredMenuText("<u=ffffff>" + NodeHashTableIterator.field_d, 320, 16777215, 120, 119);
            if (var7 == 0) {
              var6 = 0;
            }
            boolean decompiledFrameRemainder5 = true;
            var9 = 200;
            var10 = 34;
            var11 = 0;
            var12 = 16776960 - ArmourAssetsAndSpriteOutlines.field_s;
            if (var11 != this.field_xb && (!(var9 - var10 + 4 <= MouseWheelInput.field_b) ||
              !(MouseWheelInput.field_b < (var9 + 4)) ||
              var6 == 0)) {
              stackIn_47_0 = 16777215;
              decompiledFrameRemainder5 = false;
            }
            else {
              stackIn_47_0 = var12;
            }
            var8 = stackIn_47_0;
            if (~var12 == ~var8) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder4 = true;
            this.drawCenteredMenuText(GameArchiveAndMembershipSupport.field_c, 320, var8, var9, 116);
            var9 = var9 + var10;
            var11++;
            if (~var11 != ~this.field_xb && (!(MouseWheelInput.field_b >= (4 + (-var10 + var9))) ||
              !(MouseWheelInput.field_b < var9 + 4) ||
              var6 == 0)) {
              stackIn_63_0 = 16777215;
              decompiledFrameRemainder4 = false;
            }
            else {
              stackIn_63_0 = var12;
            }
            var8Lifetime1 = stackIn_63_0;
            if (~var12 == ~var8Lifetime1) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder3 = true;
            FrameTimer.field_f.drawRightAligned(MarkerScaleStyle.field_d, 320, var9, var8Lifetime1, 1);
            FrameTimer.field_f.drawString("--------------", 320, var9, var8Lifetime1, 1);
            this.drawCenteredMenuText("|", 320 + 100 * SectorCacheStore.field_e / 128, var8Lifetime1, var9, 120);
            var11++;
            var9 = var9 + var10;
            if (var11 != this.field_xb && (!(4 + (var9 - var10) <= MouseWheelInput.field_b) ||
              !(MouseWheelInput.field_b < 4 + var9) ||
              var6 == 0)) {
              stackIn_79_0 = 16777215;
              decompiledFrameRemainder3 = false;
            }
            else {
              stackIn_79_0 = var12;
            }
            var8Lifetime2 = stackIn_79_0;
            if (var12 == var8Lifetime2) {
              this.field_xb = var11;
            }
            FrameTimer.field_f.drawRightAligned(CampaignSaveQueue.field_d, 320, var9, var8Lifetime2, 1);
            FrameTimer.field_f.drawString("--------------", 320, var9, var8Lifetime2, 1);
            this.drawCenteredMenuText("|", 320 + 100 * AccountCreationResultPanel.field_sb / 128, var8Lifetime2, var9, 111);
            var9 = var9 + var10;
            if (IntegerRecordRequest.field_o > 0) {
              boolean decompiledFrameRemainder2 = true;
              var11++;
              if (~var11 != ~this.field_xb && (!(MouseWheelInput.field_b >= (var9 + (-var10 + 4))) ||
                !(MouseWheelInput.field_b < 4 + var9) ||
                var6 == 0)) {
                stackIn_98_0 = 16777215;
                decompiledFrameRemainder2 = false;
              }
              else {
                stackIn_98_0 = var12;
              }
              var8Lifetime3 = stackIn_98_0;
              if (var12 == var8Lifetime3) {
                this.field_xb = var11;
              }
              this.drawCenteredMenuText(ArchiveProvider.field_a, 320, var8Lifetime3, var9, 107);
              var9 = var9 + var10;
            }
            boolean decompiledFrameRemainder1 = true;
            var11++;
            if (var11 != this.field_xb && (!(MouseWheelInput.field_b >= var9 - var10 + 4) ||
              !((var9 + 4) > MouseWheelInput.field_b) ||
              var6 == 0)) {
              stackIn_115_0 = 16777215;
              decompiledFrameRemainder1 = false;
            }
            else {
              stackIn_115_0 = var12;
            }
            var8Lifetime4 = stackIn_115_0;
            if (~var12 == ~var8Lifetime4) {
              this.field_xb = var11;
            }
            boolean decompiledFrameRemainder0 = true;
            this.drawCenteredMenuText(ClientSharedState.field_e, 320, var8Lifetime4, var9, 113);
            var9 = var9 + var10;
            var11++;
            if (var11 != this.field_xb && (!(4 + (var9 - var10) <= MouseWheelInput.field_b) ||
              !(MouseWheelInput.field_b < (var9 + 4)) ||
              var6 == 0)) {
              stackIn_131_0 = 16777215;
              decompiledFrameRemainder0 = false;
            }
            else {
              stackIn_131_0 = var12;
            }
            var8Lifetime5 = stackIn_131_0;
            if (~var12 == ~var8Lifetime5) {
              this.field_xb = var11;
            }
            if (TutorialText.field_c != 6) {
              this.drawCenteredMenuText(GrowableIntArray.field_g, 320, var8Lifetime5, var9, 113);
              if (var13 != 0) {
                this.drawCenteredMenuText(DefaultWidgetThemeSupport.field_b, 320, var8Lifetime5, var9, 111);
              }
            } else {
              this.drawCenteredMenuText(DefaultWidgetThemeSupport.field_b, 320, var8Lifetime5, var9, 111);
            }
            var11++;
            var9 = var9 + var10;
            if (~var5 != ~this.field_xb) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(86, 22);
            }
            DequeCursor.field_f.setAsRasterTarget(0);
          }
          this.drawMenuPanelFrame(0);
          if (param0 > -61) {
            this.openHighscoreSubmission(true, -113);
          }
          this.drawMenuScanlineDistortion((byte) 95);
          TutorialText.field_e.drawOpaque(0, 0);
          FrameTimer.field_e.drawOpaque(0, 439);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.JB(" + param0 + ')');
        }
    }

    private final boolean drawTextMenuButtonAndTestPointer(boolean param0, int param1, byte param2, int param3, String param4) {
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        try {
          SoftwareRasterizer.fillRectangleAlpha(param1, param3, 192, 50, 0, 128);
          var6_int = 16776960 - ArmourAssetsAndSpriteOutlines.field_s;
          if (param2 != -44) {
            this.field_sb = (IndexedSprite) null;
          }
          if (param0 &&
            HighscoreQuery.field_k < 25) {
            var6_int = 16776960;
          }
          if (param1 <= DisplayMode.field_j &&
            (param1 + 192) >= DisplayMode.field_j &&
            MouseWheelInput.field_b >= param3 &&
            MouseWheelInput.field_b <= (50 + param3)) {
            var6_int = 16777215;
          }
          FrameTimer.field_f.drawParagraph(param4, param1, param3, 192, 50, var6_int, 0, 1, 1, FrameTimer.field_f.field_s);
          SoftwareRasterizer.drawRectangleOutline(param1 - 1, -1 + param3, 194, 52, 0);
          SoftwareRasterizer.drawRectangleOutline(1 + param1, param3 + 1, 190, 48, 0);
          SoftwareRasterizer.drawRectangleOutline(param1, param3, 192, 50, var6_int);
          if (var6_int == 16777215) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("Terraphoenix.BC(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    private final void writePackedEightBitValue(byte[] param0, int param1, int param2) {
        int discarded$1 = 0;
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.writePackedBits(param2, param0, 8, 111);
          if (param1 != 16777215) {
            discarded$1 = this.readPackedThreeBitValue((byte[]) null, 52);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("Terraphoenix.IB(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static void readLocalDisplayNamePacket(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != 320) {
            field_O = 14;
          }
          CheckboxHighlightRenderer.field_f = LevelEditor.field_j.readString(-1);
          IntrusiveDeque.field_e = StripedProgressWidget.normalizeDisplayName((byte) 125, (CharSequence) ((Object) CheckboxHighlightRenderer.field_f));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "Terraphoenix.MA(" + param0 + ')');
        }
    }

    private final void drawAchievementsScreen(int param0) {
        int incrementValue$0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_160_0 = 0;
        int stackIn_160_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var3Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var13Lifetime1;
        int var5Lifetime1Lifetime1;
        var14 = field_V;
        try {
          var2_int = 480;
          this.advanceMenuPanelTransition(true, var2_int);
          this.drawCampaignBackdrop(true);
          GameAssetState.field_i = -1;
          if (10 > ProxyAuthenticationRequiredException.field_g) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var3 = 320;
            var4 = 240;
            this.drawMenuPanelGlow(-3407, var4, var3);
            CampaignSaveQueue.field_c.drawOpaque(0, 0);
            var5 = 120 + 4 * FrameTimer.field_f.field_s / 2;
            SoftwareRasterizer.drawRectangleOutline(139, 345, 362, 82, 0);
            SoftwareRasterizer.drawRectangleOutlineAlpha(140, 346, 360, 80, ArmourAssetsAndSpriteOutlines.field_s, 128);
            SoftwareRasterizer.drawRectangleOutline(111, 6 + (111 - FrameTimer.field_f.field_s), 418, -6 + (8 + var5) + (18 + FrameTimer.field_f.field_s), 0);
            SoftwareRasterizer.drawRectangleOutlineAlpha(112, -FrameTimer.field_f.field_s + 112 + 6, 416, -6 + (FrameTimer.field_f.field_s + (-120 + (var5 + 128 + 16))), ArmourAssetsAndSpriteOutlines.field_s, 128);
            var6 = 40;
            var6Lifetime1 = 144;
            var7 = 350;
            if (TutorialText.field_a <= 0) {
              if (ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                stackIn_11_0 = 0;
              } else {
                stackIn_11_0 = DisplayMode.field_i;
              }
            } else {
              stackIn_11_0 = TutorialText.field_a;
            }
            var8 = stackIn_11_0;
            var9 = 0;
            var10 = 1;
            var11 = QuickChatPhrase.hasGameFeatureFlag(0, -42) ? 1 : 0;
            var12 = 0;
            scanLoop1: while (true) {
              if (RandomAccessCacheFile.field_g.length > var12) {
                stackIn_160_0 = 0;
                stackIn_160_1 = var8 & 1 << var12;
                if (var14 == 0) {
                  regionExit2: {
                    if (stackIn_160_0 == stackIn_160_1) {
                      if (0 < TutorialText.field_a) {
                        break regionExit2;
                      }
                      if (var12 == 15) {
                        break regionExit2;
                      }
                      if (16 == var12 &&
                        var11 == 0) {
                        break regionExit2;
                      }
                      if (!(IntegerRecordRequest.field_o <= 0) ||
                        var12 == 0 ||
                        1 == var12 ||
                        2 == var12 ||
                        var12 == 3 ||
                        9 == var12) {
                        TooltipTheme.field_c.drawQuarterSize(var6Lifetime1, var7);
                      } else {
                        ByteStorage.field_b.drawQuarterSize(var6Lifetime1, var7);
                      }
                    } else {
                      StatefulWidgetStyle.field_w[var12].drawQuarterSize(var6Lifetime1, var7);
                    }
                    if (var6Lifetime1 <= DisplayMode.field_j &&
                      DisplayMode.field_j <= (32 + var6Lifetime1) &&
                      MouseWheelInput.field_b >= var7 &&
                      MouseWheelInput.field_b <= (32 + var7)) {
                      GameAssetState.field_i = var12;
                    }
                    if (~GameAssetState.field_i == ~var12) {
                      SoftwareRasterizer.drawCircleOutline(15 + var6Lifetime1, var7 + 15, 17, 0);
                      SoftwareRasterizer.drawCircleOutline(var6Lifetime1 + 15, 15 + var7, 15, 0);
                      SoftwareRasterizer.drawCircleOutline(var6Lifetime1 + 15, 15 + var7, 16, 8355711 & ArmourAssetsAndSpriteOutlines.field_s >> 1);
                    }
                    if (~ReflectionCheckRequest.field_t == ~var12) {
                      SoftwareRasterizer.drawCircleOutline(var6Lifetime1 + 15, 15 + var7, 18, 0);
                      SoftwareRasterizer.drawCircleOutline(var6Lifetime1 + 15, 15 + var7, 17, ArmourAssetsAndSpriteOutlines.field_s);
                    }
                    if (var6Lifetime1 <= DisplayMode.field_j &&
                      (32 + var6Lifetime1) >= DisplayMode.field_j &&
                      var7 <= MouseWheelInput.field_b &&
                      MouseWheelInput.field_b <= var7 + 32) {
                      GameAssetState.field_i = var12;
                    }
                    if (ReflectionCheckRequest.field_t == -1 &&
                      var6Lifetime1 <= DisplayMode.field_j &&
                      (32 + var6Lifetime1) >= DisplayMode.field_j &&
                      MouseWheelInput.field_b >= var7 &&
                      var7 + 32 >= MouseWheelInput.field_b ||
                      ReflectionCheckRequest.field_t == var12) {
                      FrameTimer.field_f.drawCentred(RandomAccessCacheFile.field_g[var12], 320, 120, 16777215, 0);
                      var10 = 0;
                      if ((var8 & 1 << var12) == 0) {
                        FrameTimer.field_f.drawCentred(StatefulWidgetStyle.field_z, 320, FrameTimer.field_f.field_s + 120, -ArmourAssetsAndSpriteOutlines.field_s + 16776960, 0);
                      } else {
                        FrameTimer.field_f.drawCentred(GameKeyHandler.field_b, 320, 120 + FrameTimer.field_f.field_s, 16777215, 0);
                      }
                      var5Lifetime1 = FrameTimer.field_f.field_s * 4 / 2 + 120;
                      if ((1 << var12 & var8) == 0) {
                        if (!(IntegerRecordRequest.field_o <= 0) ||
                          0 == var12 ||
                          1 == var12 ||
                          var12 == 2 ||
                          var12 == 3 ||
                          9 == var12) {
                          TooltipTheme.field_c.draw(120, var5Lifetime1);
                        } else {
                          ByteStorage.field_b.draw(120, var5Lifetime1);
                        }
                      } else {
                        StatefulWidgetStyle.field_w[var12].draw(120, var5Lifetime1);
                      }
                      var5Lifetime1 = var5Lifetime1 + (AccountRequestState.field_f.field_w + AccountRequestState.field_f.field_w * AccountRequestState.field_f.drawParagraph(InteractiveWidget.field_J[var12].toUpperCase() + "<br>" + "<br>" + ClientArchiveResources.field_e + ModalDialogHost.field_L[var12] + "<br>" + RichTextWidget.field_L + ImageProducerRasterBuffer.field_m[var12], 268, var5Lifetime1, 252, 480, 16777215, -1, 0, 0, AccountRequestState.field_f.field_w));
                      var13 = 0;
                      while (!(ImageProducerRasterBuffer.field_m[var12] <= var13)) {
                        IsaacCipher.field_k.drawQuarterSize(460 + var13 * -8, 250);
                        var13++;
                      }
                    }
                    incrementValue$0 = var9;
                    var9++;
                    if (incrementValue$0 != 8) {
                      var6Lifetime1 += 40;
                    } else {
                      var6Lifetime1 = 40;
                      var7 += 40;
                      var6Lifetime1 = 184;
                      if (0 == (var8 & 1 << var12)) {
                        var6Lifetime1 += 20;
                      }
                      if (var11 != 0) {
                        var6Lifetime1 -= 20;
                      }
                    }
                  }
                  var12++;
                  continue;
                }
              } else {
                if (var10 == 0) {
                  break scanLoop1;
                }
                var5Lifetime1 = 120 + 5 * FrameTimer.field_f.field_s / 2;
                stackIn_160_0 = var5Lifetime1;
                stackIn_160_1 = FrameTimer.field_f.field_s / 2;
              }
              var5Lifetime1Lifetime1 = stackIn_160_0 + stackIn_160_1;
              FrameTimer.field_f.drawParagraph(MembershipMenuHelpers.field_a, 120, 140, 400, 128, 16777215, 0, 1, 0, FrameTimer.field_f.field_s);
              if (ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                var12 = FrameTimer.field_f.stringWidth(FullscreenFocusCanvas.field_c);
                var13Lifetime1 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                if (DisplayMode.field_j >= 320 - var12 / 2 &&
                  DisplayMode.field_j <= (320 + var12 / 2) &&
                  240 <= MouseWheelInput.field_b &&
                  (FrameTimer.field_f.field_s + 240) >= MouseWheelInput.field_b) {
                  HighscoreQuery.field_k = HighscoreQuery.field_k + 25;
                  var13Lifetime1 = 16777215;
                  if (HighscoreQuery.field_k > 50) {
                    HighscoreQuery.field_k = HighscoreQuery.field_k - 50;
                  }
                  SoftwareRasterizer.drawVerticalLineAlpha(320 - (var12 / 2 + 50) + HighscoreQuery.field_k, 240, FrameTimer.field_f.field_s, var13Lifetime1, -(5 * HighscoreQuery.field_k) + 255);
                  SoftwareRasterizer.drawVerticalLineAlpha(50 + var12 / 2 + 320 - HighscoreQuery.field_k, 240, FrameTimer.field_f.field_s, var13Lifetime1, 255 - HighscoreQuery.field_k * 5);
                  HighscoreQuery.field_k = HighscoreQuery.field_k - 25;
                  if (!(HighscoreQuery.field_k >= 0)) {
                    HighscoreQuery.field_k = HighscoreQuery.field_k + 50;
                    if (var14 != 0) {
                      SoftwareRasterizer.drawHorizontalLineAlpha(-(var12 / 2) + 320, 240 - (-FrameTimer.field_f.field_s - (50 - HighscoreQuery.field_k) / 2), var12, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, -(5 * HighscoreQuery.field_k) + 255);
                      SoftwareRasterizer.drawHorizontalLineAlpha(-(var12 / 2) + 320, 240 - (-HighscoreQuery.field_k + 50) / 2, var12, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, 255 - 5 * HighscoreQuery.field_k);
                    }
                  }
                } else {
                  SoftwareRasterizer.drawHorizontalLineAlpha(-(var12 / 2) + 320, 240 - (-FrameTimer.field_f.field_s - (50 - HighscoreQuery.field_k) / 2), var12, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, -(5 * HighscoreQuery.field_k) + 255);
                  SoftwareRasterizer.drawHorizontalLineAlpha(-(var12 / 2) + 320, 240 - (-HighscoreQuery.field_k + 50) / 2, var12, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, 255 - 5 * HighscoreQuery.field_k);
                }
                FrameTimer.field_f.drawCentred(FullscreenFocusCanvas.field_c, 320, 260, var13Lifetime1, 0);
                SoftwareRasterizer.drawVerticalLineAlpha(-(var12 / 2) + 320 - (50 - HighscoreQuery.field_k), 240, FrameTimer.field_f.field_s, var13Lifetime1, -(HighscoreQuery.field_k * 5) + 255);
                SoftwareRasterizer.drawVerticalLineAlpha(-HighscoreQuery.field_k + 50 + (320 + var12 / 2), 240, FrameTimer.field_f.field_s, var13Lifetime1, -(5 * HighscoreQuery.field_k) + 255);
              }
              break;
            }
            DequeCursor.field_f.setAsRasterTarget(0);
          }
          this.drawMenuPanelFrame(0);
          if (param0 <= 122) {
            this.drawInsetPanel(-64, 40, -86, -39, -72);
          }
          this.drawMenuScanlineDistortion((byte) 122);
          CampaignSaveQueue.field_c.drawOpaque(0, 0);
          FrameTimer.field_e.drawOpaque(0, 439);
          var3Lifetime1 = 320;
          IncomingPacketState.field_b.draw(-(IncomingPacketState.field_b.field_r / 2) + var3Lifetime1, -IncomingPacketState.field_b.field_t + 476);
          if ((-(IncomingPacketState.field_b.field_r / 2) + var3Lifetime1) <= DisplayMode.field_j &&
            DisplayMode.field_j <= (var3Lifetime1 + IncomingPacketState.field_b.field_r / 2) &&
            MouseWheelInput.field_b >= 476 - IncomingPacketState.field_b.field_t &&
            MouseWheelInput.field_b <= 476) {
            SoftwareRasterizer.fillRectangleAlpha(-(IncomingPacketState.field_b.field_r / 2) + var3Lifetime1, -IncomingPacketState.field_b.field_t + 476, IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 16777215, 128);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.EC(" + param0 + ')');
        }
    }

    final void clearClientResources(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          GameKeyHandler.clearStaticReferences(true);
          if (param0 <= 64) {
            this.drawOptionsButton((byte) 120);
          }
          EquipmentDefinition.clearStaticReferences(52);
          ArmorDefinition.resetStaticState(-2);
          AchievementNotification.clearStaticReferences((byte) 107);
          IntrusiveDeque.clearStaticReferences(-22208);
          MidiPcmStream.clearMusicStreamStatics((byte) 107);
          PcmResampler.clearStaticReferences((byte) 89);
          PcmPlayerService.clearStaticReferences();
          SoundCache.clearStaticReferences(18210);
          LogoProjectionScratchState.clearStaticReferences(-79);
          AccountLoginDialogSupport.clearStaticReferences(false);
          AccountEmailAndRegistration.clearStaticReferences(-89);
          StartupMeshRenderer.clearStaticReferences(false);
          CredentialBufferState.clearCredentialBufferStatics((byte) -15);
          EquipmentCategoryLabels.clearStaticReferences((byte) -22);
          ArchiveNetworkClient.clearStaticReferences(true);
          DiskCacheWorker.clearArchiveWorkerStatics((byte) 110);
          BufferedRandomAccessFile.clearStaticReferences(false);
          BufferedSocket.resetStaticState((byte) 102);
          Archive.clearStaticReferences(127);
          GameShell.clearStaticReferences(-119);
          ClientException.resetStaticState(0);
          GameApplet.clearAppletShellStatics(-25);
          AsyncUrlDownload.clearSharedShutdownReferences((byte) 67);
          MouseInputHandler.clearStaticReferences((byte) 110);
          MouseWheelInput.resetStaticState(false);
          SoftwareRasterizer.clearStaticReferences();
          AppletAndClientServices.clearAppletSupportStatics(true);
          BrowserCookieSupport.clearMenuLayoutReferences(1000);
          ClientArchiveResources.clearStaticReferences(-21307);
          CampaignSaveQueue.clearStaticReferences(-115);
          AccountDetailsValidation.clearStaticReferences((byte) -67);
          LoadingProgressState.clearStaticReferences((byte) 63);
          ClientStartupAndLoginServices.clearClientServiceStatics(16711680);
          ClientNoticeSelectionState.clearStaticReferences(134217727);
          ChatMessage.clearStaticReferences((byte) -117);
          AccountFormLabels.clearStaticReferences(12797);
          SavedAccountLogin.clearStaticReferences((byte) 96);
          ClientSharedState.clearStaticReferences(40);
          MissionDebriefLabels.clearStaticReferences((byte) -107);
          FrameTimer.clearFrameClockStatics(0);
          RasterBuffer.clearStaticReferences((byte) -116);
          ArchiveLoadProgress.clearStaticReferences((byte) 113);
          FullscreenFocusCanvas.clearStaticReferences(-8917);
          ViewportSizingController.clearStaticReferences(126);
          GameLoginFlow.clearStaticReferences((byte) 24);
          ServiceLookupAndEmailCharacters.clearStaticReferences(1);
          SquadEquipmentScreen.clearStaticReferences(-1);
          ResearchScreen.clearResearchScreenStatics(6195);
          SquadMemberProfile.clearStaticReferences(false);
          SquadInventory.clearStaticReferences(0);
          BattleState.clearBattleStateSharedResources(20);
          LevelEditor.clearStaticReferences((byte) 19);
          TutorialController.clearStaticReferences((byte) -108);
          VerticalScrollbar.discardDeclaredStaticReferences(20);
          IntrusiveNode.clearDeclaredStaticReferences(71);
          SpriteState.clearStaticReferences((byte) -55);
          DualLinkNode.clearStaticReferences(7229);
          BitPacketBuffer.clearStaticReferences(-113);
          MembershipMenuHelpers.clearMembershipMenuStatics((byte) 121);
          EquipmentInstance.clearStaticReferences(6);
          ArmorSelection.clearStaticReferences(12653);
          BattleUnit.clearStaticReferences(1);
          BattleIndicator.clearStaticReferences(-1);
          MapTile.clearTileStaticReferences(-32);
          LoginReconnectState.clearStaticReferences(-19959);
          PcmPlayerPump.clearStaticReferences((byte) -120);
          IntrusiveNodeHashTable.clearStaticReferences((byte) 113);
          MusicPatchNode.clearStaticReferences(-96);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences((byte) 41);
          BattleIndicatorBuffer.clearStaticReferences(-24869);
          GameScoreAndAchievements.clearStaticReferences(1);
          BitmapFont.clearStaticReferences();
          AccountNameResponse.clearStaticReferences(827399017);
          CampaignMusicTracks.clearStaticReferences(109);
          QuickChatMenu.clearQuickChatMenuStatics(-3864);
          MembershipOfferParameters.clearMembershipOfferStatics(-394132240);
          LoginDialogAndParagraphLayout.clearStaticReferences(0);
          HighscoreFilterAndRanking.clearStaticReferences(-61);
          ModalDialogHost.clearStaticReferences((byte) -57);
          AccountCreationResultPanel.clearArchiveChecksumErrorText(38);
          ProgressDialog.resetDeclaredStaticState(true);
          StandardContentDialog.clearDeclaredStaticReferences(true);
          ProgressMessageDialog.discardDeclaredStaticReferences(8);
          AccountRegistrationPanel.clearStaticReferences((byte) 123);
          GuestPlayConfirmationForm.clearStaticReferences(4);
          LoginPanel.clearLoginPanelKeyAndWeaponLabels(8);
          DisplayNameSelectionPanel.clearStaticReferences(-13271);
          AccountIdentifier.clearStaticReferences(25284);
          TooltipTheme.resetStaticState((byte) 81);
          ArchiveIndex.resetStaticState((byte) 13);
          GzipDecompressor.clearStaticReferences(126);
          ArchiveProvider.clearStaticReferences((byte) -92);
          InstructionPanelArtwork.clearStaticReferences(6650);
          HighscoreAndMembershipAssets.clearDialogSharedReferences(0);
          ClientErrorsAndLoadingText.clearStaticReferences(-78);
          LoginMethodCode.clearStaticReferences((byte) -121);
          LoginCredentials.clearLoginCredentialStatics(0);
          LevelMap.clearLevelMapSharedResources(22120);
          ClientPaneSelection.clearStaticReferences(6144);
          BattleProjectile.clearStaticReferences(-50);
          DebriefDiscardText.clearStaticReferences(-11978);
          IndexedSpriteState.clearStaticReferences(-21697);
          AdminCheatOverlay.clearStaticReferences((byte) -121);
          MissionResult.clearMissionResultStaticReferences(true);
          GameAssetState.clearStaticReferences(0);
          ArmourAssetsAndSpriteOutlines.releaseDeclaredStaticReferences(21834);
          NineSliceFrame.clearFrameSharedText((byte) 73);
          StartupFrameRenderer.clearStaticReferences((byte) -58);
          DefaultWidgetThemeSupport.clearStaticReferences((byte) -123);
          WidgetNode.resetStaticState(-1);
          MidiNoteMask.clearStaticReferences((byte) 29);
          MusicPatch.clearStaticReferences((byte) 103);
          MusicPatchEnvelope.clearStaticReferences(8192);
          TutorialText.clearStaticReferences(true);
          RandomAccessCacheFile.clearStaticReferences(1);
          SynthesizerVoice.clearStaticReferences();
          VorbisDecoder.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SocketArchiveNetworkClient.clearStaticReferences(7087);
          SecondaryNodeQueue.clearStaticReferences(54);
          NetworkArchiveRequest.clearCredentialSupportStatics(30937);
          SectorCacheStore.clearStaticReferences(8);
          CachedArchiveSource.clearStaticReferences(-18440);
          PanelAndSpriteSupport.clearPanelAndSpriteStatics((byte) 53);
          ArchiveRequest.clearClientUiAndSpriteStatics(true);
          IsaacCipher.clearLogoSupportStatics(true);
          SocketConnector.clearStaticReferences(11147);
          ProxyAuthenticationRequiredException.clearStaticReferences(-122);
          WhirlpoolHasher.clearStaticReferences(23);
          IntHashTable.clearStaticReferences(false);
          ByteStorage.clearStaticReferences(false);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences((byte) -105);
          MessageKeys.clearClientTextReferences(77);
          FullscreenStatusDialog.clearDisplayNameSupportStatics(0);
          BattleControlTooltips.clearStaticReferences(true);
          DefaultTextWidgetRenderer.resetStaticState(69);
          RasterViewport.clearStaticReferences();
          ClientOverlayPaneRenderer.clearStaticReferences(true);
          MeshMaterial.resetStaticState(-81);
          StartupMesh.clearStartupMeshStatics((byte) 20);
          AccountErrorAndNoticeLayout.clearStaticReferences(false);
          StartupLogoResources.clearStaticReferences((byte) 118);
          CampaignSaveResponseAndMusic.resetStaticState(-84);
          StartupLogoAndShieldArtwork.clearStaticReferences((byte) 47);
          AccountDialogInput.clearStaticReferences(10417);
          ContactLookupAndConnectionTiming.clearSharedAccountAndGlyphStatics(false);
          SecondaryNodeHashTable.clearStaticReferences((byte) 79);
          DelegatingCanvas.resetStaticState(6453);
          LoginPrefillAndInputSupport.clearPlatformInputStatics(5540);
          CheckboxWidgetRenderer.clearStaticReferences(true);
          StatefulWidgetStyle.clearStaticReferences((byte) 54);
          RadialSelectorRenderer.resetStaticState(-108911807);
          MarkerScaleStyle.clearStaticReferences(true);
          TextLayout.clearTextLayoutAndRenderStatics((byte) -115);
          UiWidget.resetStaticState(true);
          InteractiveWidget.clearStaticReferences((byte) -82);
          SingleChildWidgetContainer.clearDeclaredStaticReferences((byte) 47);
          ModalDialog.clearStaticReferences(-195);
          WidgetContainer.clearStaticReferences(false);
          DequeCursor.clearStaticReferences(false);
          GameArchiveAndMembershipSupport.clearStaticReferences(-65);
          EquipmentCatalog.clearEquipmentCatalogStatics(21);
          QuickChatPhrase.clearStaticReferences(true);
          AccountCreationAndTokenLogin.clearAccountFormStatics(29227);
          QuickChatPhraseRepository.clearStaticReferences(-82);
          WeightedObjectCache.clearStaticReferences(1);
          KeyboardState.clearKeyboardAndMenuStatics(true);
          HuffmanDecoder.clearStaticReferences(false);
          CampaignScoreState.resetStaticState(-114);
          RasterSnapshotPool.clearRasterSnapshotPool(-22970);
          NanoFrameTimer.clearStaticReferences(1);
          ImageProducerRasterBuffer.clearStaticReferences(77);
          BattleSpriteRasterizer.clearStaticReferences(0);
          DisplayMode.clearStaticReferences(31955);
          LabeledWidgetContainer.resetStaticState(-5981);
          ValidatedTextField.clearNoticeControlStatics(false);
          EditableTextField.clearArchiveAndUiReferences(14653);
          ContentTransitionDialog.releaseDeclaredStaticReferences(-22);
          StripedProgressWidget.clearStaticReferences(true);
          NameSuggestionsPanel.clearStaticReferences((byte) 114);
          RichTextWidget.clearWidgetSharedResources(-32015);
          ValidationStatusIcon.clearDeclaredStaticReferences((byte) 121);
          ValidationStatusWidget.clearDeclaredStaticReferences((byte) -112);
          ToggleWidget.clearDeclaredStaticReferences((byte) -106);
          TextFieldValidator.clearStaticReferences((byte) 125);
          AccountFormAndCountryList.clearStaticReferences(-19266);
          RegistrationAgreementPane.clearClientDialogStatics((byte) 123);
          RadialSelectorWidget.clearClientPaneStatics(-58);
          AccountConnectionState.clearStaticReferences(123);
          SoundFilter.clearStaticReferences();
          ProxySocketConnector.clearProxyConnectorStatics(-5);
          DirectByteStorage.clearStaticReferences(0);
          RichTextLayout.clearStaticReferences(125);
          GrowableIntArray.clearStaticReferences((byte) -114);
          DraggableWidgetContainer.clearStaticReferences(true);
          DropTargetWidgetContainer.clearStaticReferences((byte) -120);
          QuickChatParameterType.clearStaticReferences(33);
          IterableNodeHashTable.clearSharedTableText(-1);
          SecondaryNodeDeque.clearStaticReferences(-112);
          StrongCacheEntry.clearStaticReferences((byte) 100);
          GameTextArchiveLoader.clearGameTextLoaderStatics(false);
          NodeHashTableIterator.clearNodeIteratorStatics(1);
          SecondaryNodeDequeIterator.clearStaticReferences(55);
          ServiceLookupRequest.clearStaticReferences(19061);
          HighscoreQuery.clearHighscoreQueryStatics(105);
          ScoreSubmission.clearStaticReferences(6);
          HighscorePlayerEntry.clearStaticReferences(-113);
          ActionButtonStyle.clearStaticReferences(true);
          IncomingPacketState.clearIncomingPacketStatics((byte) -25);
          BeveledTextFieldStyle.clearStaticReferences(48);
          PasswordFieldStyle.clearTextFieldStyleStatics(false);
          CheckboxHighlightRenderer.clearStaticReferences(-122);
          AlphaWidgetContainer.clearStaticReferences((byte) -128);
          ContactListEntry.resetDeclaredStaticState(0);
          ClientScreenState.clearStaticReferences(3);
          ArchiveLoadRequirement.clearNoticeMenuStatics(-1);
          AchievementUpdateRequest.resetStaticState((byte) 29);
          CampaignDataRequest.clearCampaignRequestStatics((byte) -122);
          CampaignSaveRequest.clearStaticReferences((byte) -17);
          BattleMessage.clearStaticReferences(102);
          AccountRequestState.clearStaticReferences(8934);
          AccountServiceResult.clearMouseSupportStatics((byte) 122);
          TextValidationResult.clearStaticReferences((byte) -82);
          AccountConnectionPhase.resetStaticState(0);
          DelayedGamePacket.clearStaticReferences(7876);
          DialogMessagePane.clearStaticReferences((byte) 124);
          LoginMethodPreference.clearStaticReferences((byte) -77);
          NumericNameCredentials.resetStaticState(-127);
          AlternateNumericNameCredentials.clearStaticReferences((byte) 53);
          TextNameCredentials.clearStaticReferences((byte) -118);
          FullscreenNoticeType.clearFullscreenNoticeStatics(127);
          RasterStateSnapshot.clearStaticReferences(true);
          IntegerRecordRequest.resetStaticState(true);
          ProgressSubmission.clearStaticReferences((byte) -113);
          WidgetStyleLayer.clearStaticReferences(-103);
          TextLineMetrics.clearStaticReferences(-119);
          AccountNameAvailabilityValidator.clearClientPacketStatics((byte) -48);
          PasswordValidator.clearStaticReferences(104682000);
          EmailFormatValidator.clearStaticReferences(true);
          ConfirmedEmailAvailabilityValidator.clearDisplayModeReferences(0);
          AgeValidator.clearDeclaredStaticReferences((byte) -76);
          MatchingFieldValidator.clearConfirmationFieldStatics((byte) -27);
          DialogFadePhase.clearSessionPacketStatics(0);
          TextHotspotBounds.clearStaticReferences(255);
          InputValidationStatus.clearStaticReferences(false);
          DebouncedFieldValidator.clearTimingSupportStatics(8191);
          EmailValidationError.clearStaticReferences(7463);
          this.field_bb = null;
          this.field_nb = null;
          this.field_wb = null;
          this.field_zb = null;
          this.field_I = null;
          this.field_sb = null;
          this.field_X = null;
          this.field_w = null;
          this.field_S = null;
          this.field_ab = null;
          this.field_Cb = null;
          this.field_lb = null;
          this.field_T = null;
          this.field_F = null;
          this.field_N = null;
          this.field_Q = null;
          this.field_U = null;
          this.field_Eb = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.A(" + param0 + ')');
        }
    }

    private final void handleMissionResultInput(boolean param0) {
        int stackIn_180_0 = 0;
        int stackIn_180_1 = 0;
        Object stackIn_212_0 = null;
        SquadMemberProfile stackIn_212_1 = null;
        SquadMemberProfile stackIn_215_0 = null;
        int stackIn_239_0 = 0;
        int stackIn_240_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5_int = 0;
        CampaignSaveRequest var5 = null;
        int var6 = 0;
        int var7 = 0;
        Object stackIn_212_0Lifetime1;
        SquadMemberProfile stackIn_212_1Lifetime1;
        SquadMemberProfile stackIn_215_0Lifetime1;
        var7 = field_V;
        try {
          boolean decompiledFrameRemainder1 = true;
          var3 = 0;
          var4 = 0;
          if ((this.field_X.field_f == 2 && (this.field_X.field_e.field_i != -1 ||
            this.field_X.field_e.field_e == this.field_X.field_e.field_f + this.field_X.field_e.field_h + this.field_X.field_e.field_k)) &&
            (decompiledFrameRemainder1 = !(DisplayMode.field_j < 384)) &&
            (decompiledFrameRemainder1 = !(DisplayMode.field_j > 576)) &&
            (decompiledFrameRemainder1 = !(MouseWheelInput.field_b < 340)) &&
            (decompiledFrameRemainder1 = !(MouseWheelInput.field_b > 390))) {
            this.field_Eb = new String[1];
            if (DiskArchiveRequest.field_I == 1) {
              var3 = 1;
            }
            this.field_Eb[0] = LogoProjectionScratchState.field_b;
            decompiledFrameRemainder1 = (var7 != 0);
          }
          if (decompiledFrameRemainder1) {
            if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
              if ((12 <= this.field_Bb) &&
                (decompiledFrameRemainder1 = !(DisplayMode.field_j < 384)) &&
                (decompiledFrameRemainder1 = !(DisplayMode.field_j > 576)) &&
                (decompiledFrameRemainder1 = !(340 > MouseWheelInput.field_b)) &&
                (decompiledFrameRemainder1 = !(MouseWheelInput.field_b > 390))) {
                this.field_Eb = new String[1];
                if (DiskArchiveRequest.field_I == 1) {
                  var3 = 1;
                }
                this.field_Eb[0] = LogoProjectionScratchState.field_b;
                decompiledFrameRemainder1 = (var7 != 0);
              }
              if ((decompiledFrameRemainder1) &&
                (!(12 <= this.field_Bb))) {
                if (DisplayMode.field_j >= 384 &&
                  DisplayMode.field_j <= 464 &&
                  364 <= MouseWheelInput.field_b &&
                  MouseWheelInput.field_b <= 414) {
                  this.field_Eb = new String[1];
                  if (DiskArchiveRequest.field_I == 1) {
                    var3 = 1;
                    var4 = 1;
                  }
                  this.field_Eb[0] = AchievementUpdateRequest.field_n;
                }
                if ((!(DisplayMode.field_j < 496)) &&
                  (!(DisplayMode.field_j > 576)) &&
                  (!(364 > MouseWheelInput.field_b)) &&
                  (!(MouseWheelInput.field_b > 414))) {
                  this.field_Eb = new String[1];
                  if (DiskArchiveRequest.field_I == 1) {
                    var3 = 1;
                  }
                  this.field_Eb[0] = DialogFadePhase.field_c;
                  if (var7 != 0) {
                    if (64 <= DisplayMode.field_j &&
                      DisplayMode.field_j <= 256 &&
                      370 <= MouseWheelInput.field_b &&
                      MouseWheelInput.field_b <= 420 &&
                      DiskArchiveRequest.field_I == 1) {
                      WidgetContainer.scheduleOfflineLoginPanel(7, -25786, 7);
                    }
                    if (DisplayMode.field_j >= 384 &&
                      DisplayMode.field_j <= 576 &&
                      MouseWheelInput.field_b >= 370 &&
                      MouseWheelInput.field_b <= 420) {
                      this.field_Eb = new String[1];
                      this.field_Eb[0] = DialogFadePhase.field_c;
                      if (DiskArchiveRequest.field_I == 1) {
                        var3 = 1;
                      }
                    }
                  }
                }
              }
            } else {
              if (64 <= DisplayMode.field_j &&
                DisplayMode.field_j <= 256 &&
                370 <= MouseWheelInput.field_b &&
                MouseWheelInput.field_b <= 420 &&
                DiskArchiveRequest.field_I == 1) {
                WidgetContainer.scheduleOfflineLoginPanel(7, -25786, 7);
              }
              if (DisplayMode.field_j >= 384 &&
                DisplayMode.field_j <= 576 &&
                MouseWheelInput.field_b >= 370 &&
                MouseWheelInput.field_b <= 420) {
                this.field_Eb = new String[1];
                this.field_Eb[0] = DialogFadePhase.field_c;
                if (DiskArchiveRequest.field_I == 1) {
                  var3 = 1;
                }
              }
            }
          }
          if (var3 != 0) {
            ProxyAuthenticationRequiredException.field_g = 20;
            MusicPatch.playIndexedSoundEffectWithIntGuard(89, 33);
            CampaignScoreState.field_e = CampaignScoreState.field_e + this.field_X.field_H;
            if (0 != (1 & DisplayMode.field_j)) {
              ArchiveIndex.field_e = ArchiveIndex.field_e - this.field_X.field_H;
              if (var7 != 0) {
                QuickChatPhraseRepository.field_c = QuickChatPhraseRepository.field_c + this.field_X.field_H;
              }
            } else {
              QuickChatPhraseRepository.field_c = QuickChatPhraseRepository.field_c + this.field_X.field_H;
            }
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameCompleted0 = true;
            regionExit1: {
              boolean decompiledFrameCompleted1 = true;
              if (this.field_X.field_f == 2) {
                var5_int = 1;
                var2_int = 0;
                while (var2_int < this.field_nb.length) {
                  stackIn_215_0 = this.field_nb[var2_int];
                  if (var7 != 0) {
                    while (true) {
                      ((SquadMemberProfile) (Object) stackIn_215_0).replenishCarriedEquipment(this.field_I, -1);
                      while (true) {
                        var2_int++;
                        break regionExit1;
                      }
                    }
                  }
                  if (stackIn_215_0 != null) {
                    var5_int = 0;
                  }
                  var2_int++;
                  if (var7 == 0) {
                    continue;
                  }
                  break;
                }
                boolean decompiledFrameRemainder0 = true;
                if (var5_int != 0 ||
                  !this.field_db &&
                  4 != this.field_Bb &&
                  this.field_Bb != 6 &&
                  (this.field_Bb != 8 ||
                  this.field_vb == 1) &&
                  (this.field_Bb != 10 ||
                  this.field_vb == 2)) {
                  ClientScreenState.field_i = 8;
                  this.field_cb = 0;
                  this.field_ib = 0;
                  this.field_bb = null;
                  ConfirmedEmailAvailabilityValidator.field_q = -(ConfirmedEmailAvailabilityValidator.field_q + 1);
                  this.field_mb = 0;
                  decompiledFrameRemainder0 = (var7 != 0);
                }
                if (decompiledFrameRemainder0) {
                  var2_int = 0;
                  ClientScreenState.field_i = 1;
                  var6 = 0;
                  scanLoop2: while (true) {
                    if (var2_int < 12) {
                      while (true) {
                        stackIn_180_0 = ~var2_int;
                        stackIn_180_1 = -13;
                        if (var7 != 0) {
                          break scanLoop2;
                        }
                        if (stackIn_180_0 > stackIn_180_1) {
                          stackIn_212_0 = null;
                          stackIn_212_1 = this.field_nb[var2_int];
                          if (stackIn_212_0 == stackIn_212_1) {
                            var2_int++;
                            continue;
                          }
                        }
                        break;
                      }
                      if (var2_int < 12) {
                        this.field_nb[var6] = this.field_nb[var2_int];
                      }
                      var2_int++;
                      var6++;
                      continue;
                    }
                    stackIn_180_0 = 1;
                    stackIn_180_1 = var6;
                    break;
                  }
                  var2_int = stackIn_180_0 + stackIn_180_1;
                  while (var2_int < 12) {
                    this.field_nb[var2_int] = null;
                    var2_int++;
                    if (var7 != 0) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                  }
                }
                if ((decompiledFrameCompleted1) &&
                  (var7 != 0)) {
                  ClientScreenState.field_i = 1;
                }
              } else {
                ClientScreenState.field_i = 1;
              }
              if (decompiledFrameCompleted1) {
                this.field_Db = false;
              }
              decompiledFrameRemainder2 = (ClientScreenState.field_i == 1);
              if (decompiledFrameRemainder2) {
                if (this.field_Bb == 0 &&
                  Archive.field_a == 0) {
                  this.field_wb = new TutorialController(1);
                  this.field_wb.field_i = this;
                }
                var2_int = 0;
                do {
                  if (var2_int >= 19) {
                    var2_int = 0;
                    break;
                  }
                  this.field_I.field_a[var2_int] = this.field_I.field_a[var2_int] + this.field_X.field_e.field_l.field_a[var2_int];
                  var2_int++;
                } while (var7 == 0);
                while (var2_int < 12) {
                  if (var7 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  stackIn_212_0Lifetime1 = null;
                  stackIn_212_1Lifetime1 = this.field_nb[var2_int];
                  if (stackIn_212_0Lifetime1 != stackIn_212_1Lifetime1) {
                    stackIn_215_0Lifetime1 = this.field_nb[var2_int];
                    ((SquadMemberProfile) (Object) stackIn_215_0Lifetime1).replenishCarriedEquipment(this.field_I, -1);
                  }
                  var2_int++;
                }
              }
            }
            if ((decompiledFrameRemainder2) &&
              (decompiledFrameCompleted0)) {
              this.field_Db = false;
            }
            if (decompiledFrameRemainder2) {
              if (!this.field_X.field_r) {
                if (2 <= this.field_Bb &&
                  !this.field_db &&
                  this.field_X.field_f == 1 &&
                  this.field_Bb < 12) {
                  if (11 == this.field_Bb) {
                    stackIn_239_0 = 0;
                    if (this.field_X.field_v) {
                      stackIn_240_1 = 0;
                    } else {
                      stackIn_240_1 = 1;
                    }
                    if (stackIn_239_0 != stackIn_240_1) {
                      this.field_jb = this.field_jb + 1;
                    }
                  } else {
                    this.field_jb = this.field_jb + 1;
                  }
                }
                if (0 < this.field_jb) {
                  ClientScreenState.field_i = 3;
                }
              }
              if (!this.field_db &&
                !this.field_X.field_r) {
                this.field_Bb = this.field_Bb + 1;
                if (this.field_Bb == 3 ||
                  this.field_Bb == 8 ||
                  11 == this.field_Bb ||
                  this.field_Bb == 14) {
                  ClientScreenState.field_i = 8;
                  this.field_ib = 0;
                  this.field_cb = 0;
                  AccountIdentifier.field_c = 0;
                  ConfirmedEmailAvailabilityValidator.field_q = ConfirmedEmailAvailabilityValidator.field_q + 1;
                  this.field_mb = 0;
                  this.field_bb = null;
                }
                if (this.field_Bb == 13) {
                  this.field_Db = true;
                  ClientScreenState.field_i = 2;
                }
              }
            }
            this.field_X = null;
            this.field_db = false;
            if (ClientScreenState.field_i == 3) {
              this.field_zb = new ResearchScreen();
              ClientScreenState.field_i = 1;
              this.field_D = 7;
              this.field_hb = 4;
            }
            if (8 == ClientScreenState.field_i &&
              ConfirmedEmailAvailabilityValidator.field_q != 4 &&
              ConfirmedEmailAvailabilityValidator.field_q >= 0) {
              DraggableWidgetContainer.selectMissionMusicTrack(false, 0);
            }
            if ((8 != ClientScreenState.field_i ||
              !(IntegerRecordRequest.field_o <= 0)) && var4 != 0) {
              ProgressMessageDialog.field_ib = this.encodeCampaignProgress((byte) -61);
              var5 = new CampaignSaveRequest(ProgressMessageDialog.field_ib);
              if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                SquadMemberProfile.queueAndSendCampaignSave((byte) 7, 6, var5);
              }
            }
          }
          if (!param0) {
            this.recruitAndEquipSquadMember(-22, (byte) 21);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.CC(" + param0 + ')');
        }
    }

    private final int readPackedEquipmentType(int param0, byte[] param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 15418) {
            this.handleOptionsButtonClick((byte) -31);
          }
          stackIn_4_0 = this.readPackedBits(param1, 5, -1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.IC(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void drawCenteredMenuText(String param0, int param1, int param2, int param3, int param4) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          FrameTimer.field_f.drawCentred(param0, param1, param3, param2, 1);
          if (param4 <= 102) {
            this.field_gb = 25;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("Terraphoenix.AA(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void updateBattleScreenInput(int param0) {
        BattleUnit stackIn_49_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        BattleUnit stackIn_49_0Lifetime1;
        var5 = field_V;
        try {
          if (param0 != 255) {
            return;
          }
          if (this.field_X == null) {
            this.field_X = new BattleState(this);
          }
          if (!this.field_X.field_u) {
            this.field_X.field_j = MouseWheelInput.field_b;
            this.field_X.field_N = DiskArchiveRequest.field_I;
            this.field_X.field_y = DisplayMode.field_j;
            var2_int = 1;
            var3 = 0;
            var4 = 0;
            scanLoop1: while (true) {
              boolean decompiledFrameCompleted0 = true;
              boolean decompiledFrameRemainder0 = true;
              regionExit2: {
                if (var4 < 12) {
                  stackIn_49_0 = this.field_X.units[var4];
                  if (var5 != 0) {
                    while (true) {
                      if (stackIn_49_0.field_Z != null &&
                        null != this.field_X.units[var4].tile) {
                        this.field_X.units[var4].tile.unit = null;
                        this.field_X.units[var4].tile = null;
                      }
                      while (true) {
                        var4--;
                        break regionExit2;
                      }
                    }
                  }
                  if (stackIn_49_0 != null &&
                    this.field_X.units[var4].field_Z != null) {
                    LoginDialogAndParagraphLayout.field_b = this.field_X.units[var4].field_F;
                    ArmorDefinition.field_c = this.field_X.units[var4].field_H;
                    if (this.field_X.units[var4].tile == null) {
                      var2_int = 0;
                      if (var5 != 0) {
                        var3 = 1;
                      }
                    } else {
                      var3 = 1;
                    }
                  }
                  var4++;
                  if (var5 == 0) {
                    continue;
                  }
                }
                decompiledFrameRemainder0 = (var3 != 0);
                if ((decompiledFrameRemainder0) &&
                  (decompiledFrameRemainder0 = !(DisplayMode.field_j < 351)) &&
                  (decompiledFrameRemainder0 = !(DisplayMode.field_j >= (351 + this.field_lb.field_r))) &&
                  (decompiledFrameRemainder0 = !(MouseWheelInput.field_b < 386)) &&
                  (decompiledFrameRemainder0 = !((this.field_lb.field_t + 386) <= MouseWheelInput.field_b))) {
                  this.field_Eb = new String[1];
                  this.field_X.field_N = 0;
                  this.field_Eb[0] = ArchiveRequest.field_t;
                  decompiledFrameRemainder0 = (DiskArchiveRequest.field_I == 1);
                  if (decompiledFrameRemainder0) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(46, 34);
                    var4 = 11;
                    while (var4 >= 0) {
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (null != this.field_X.units[var4]) {
                        stackIn_49_0Lifetime1 = this.field_X.units[var4];
                        if (stackIn_49_0Lifetime1.field_Z != null &&
                          null != this.field_X.units[var4].tile) {
                          this.field_X.units[var4].tile.unit = null;
                          this.field_X.units[var4].tile = null;
                          break;
                        }
                      }
                      var4--;
                    }
                  }
                }
              }
              if ((decompiledFrameCompleted0) &&
                (var2_int == 0)) {
                break scanLoop1;
              }
              if (DisplayMode.field_j >= 456 &&
                DisplayMode.field_j < 624 &&
                MouseWheelInput.field_b >= 329 &&
                MouseWheelInput.field_b < 413) {
                this.field_X.field_N = 0;
                this.field_Eb = new String[1];
                this.field_Eb[0] = LabeledWidgetContainer.field_K;
                if (1 == DiskArchiveRequest.field_I) {
                  this.field_X.field_u = true;
                  this.field_X.initializeBattleUnitReadiness((byte) -76);
                  while (DefaultTextWidgetRenderer.pollKeyboardEvent(param0 ^ 254)) {
                  }
                }
              }
              break;
            }
            if (IntrusiveNode.field_c == -1) {
              this.field_X.field_N = 0;
            }
            this.field_X.advanceBattleSimulation(param0 - 256, this);
            while (true) {
              if (!DefaultTextWidgetRenderer.pollKeyboardEvent(param0 ^ 254)) {
                return;
              }
              if (var5 != 0) {
                return;
              }
              if (KeyboardState.field_c != 13) {
              }
              this.field_X.handleBattleKey((byte) -106, KeyboardState.field_c);
            }
          }
          ClientScreenState.field_i = 6;
          this.field_X.field_q = this.field_X.units[0];
          LoginDialogAndParagraphLayout.field_b = 32 * (this.field_X.field_q.field_F - this.field_X.field_q.field_H);
          ArmorDefinition.field_c = (this.field_X.field_q.field_F + this.field_X.field_q.field_H) * 16;
          AchievementUpdateRequest.field_p = this.field_X.field_q.field_E;
          this.field_X.updateVisibleEnemyIndicators(-1);
          this.field_X.field_m = false;
          this.field_X.field_L = 0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.SA(" + param0 + ')');
        }
    }

    private final int readPackedSevenBitValue(byte[] param0, boolean param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            this.writePackedFourBitValue(111, 71, (byte[]) null);
          }
          stackIn_4_0 = this.readPackedBits(param0, 7, -1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.QA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void handleLevelEditorInput(int param0) {
        boolean stackIn_45_0 = false;
        boolean stackIn_53_0 = false;
        boolean stackIn_61_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = field_V;
        try {
          this.field_Cb.field_g = DiskArchiveRequest.field_I;
          this.field_Cb.field_k = DisplayMode.field_j;
          this.field_Cb.field_e = EquipmentInstance.field_f;
          if (param0 != 0) {
            return;
          }
          this.field_Cb.field_d = MouseWheelInput.field_b;
          this.field_Cb.applyLevelEditorInput(76);
          while (DefaultTextWidgetRenderer.pollKeyboardEvent(param0 + 1)) {
            if (AsyncUrlDownload.field_e[96]) {
              LoginDialogAndParagraphLayout.field_b = LoginDialogAndParagraphLayout.field_b - 48;
            }
            if (AsyncUrlDownload.field_e[97]) {
              LoginDialogAndParagraphLayout.field_b = LoginDialogAndParagraphLayout.field_b + 48;
            }
            if (AsyncUrlDownload.field_e[98]) {
              ArmorDefinition.field_c = ArmorDefinition.field_c - 48;
            }
            if (KeyboardState.field_c == 40) {
              WhirlpoolHasher.field_l = WhirlpoolHasher.field_l - 1;
              if (-1 > WhirlpoolHasher.field_l) {
                WhirlpoolHasher.field_l = -1;
              }
              if (WhirlpoolHasher.field_l == -1) {
                BrowserCookieSupport.field_c = true;
                PacketBuffer.field_j = true;
              }
            }
            if (AsyncUrlDownload.field_e[99]) {
              ArmorDefinition.field_c = ArmorDefinition.field_c + 48;
            }
            if (KeyboardState.field_c == 41) {
              WhirlpoolHasher.field_l = WhirlpoolHasher.field_l + 1;
              if (5 < WhirlpoolHasher.field_l) {
                WhirlpoolHasher.field_l = 5;
              }
            }
            if (KeyboardState.field_c == 50) {
              this.field_Cb.setTileObjectsToLastOrientation((byte) 124);
            }
            if (KeyboardState.field_c == 32) {
              stackIn_45_0 = !(PacketBuffer.field_j);
              PacketBuffer.field_j = stackIn_45_0;
            }
            if (KeyboardState.field_c == QuickChatParameterType.field_c) {
              stackIn_53_0 = !(BrowserCookieSupport.field_c);
              BrowserCookieSupport.field_c = stackIn_53_0;
            }
            if (KeyboardState.field_c == 34) {
              stackIn_61_0 = !(MouseWheelInput.field_a);
              MouseWheelInput.field_a = stackIn_61_0;
            }
            if (KeyboardState.field_c == 24) {
              this.field_Cb.resizeEditorMap(-1, 124);
            }
            if (KeyboardState.field_c == 25) {
              this.field_Cb.resizeEditorMap(1, 92);
            }
            if (KeyboardState.field_c == 64) {
              this.field_Cb.field_b = this.field_Cb.field_b - 1;
            }
            if (AccountNameResponse.field_b == KeyboardState.field_c) {
              this.field_Cb.field_a = this.field_Cb.field_a - 1;
            }
            if (KeyboardState.field_c == 65) {
              this.field_Cb.field_b = this.field_Cb.field_b + 1;
            }
            if (KeyboardState.field_c == 49) {
              this.field_Cb.field_a = this.field_Cb.field_a + 1;
            }
            if (KeyboardState.field_c == 55) {
              this.field_Cb.saveEditorMap(-13859);
            }
            if (KeyboardState.field_c == 56) {
              this.field_Cb.loadSelectedLevel((byte) -121);
            }
            if (KeyboardState.field_c == 42) {
              this.field_Cb.switchEditorLevel(param0 ^ 23172, -1);
            }
            if (KeyboardState.field_c != 43) {
              continue;
            }
            this.field_Cb.switchEditorLevel(23172, 1);
            if (var3 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.SB(" + param0 + ')');
        }
    }

    private final void handleMissionSelectionButtons(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var7 = field_V;
        try {
          var4 = 107 % ((64 - param0) / 45);
          var2_int = 13;
          var3 = 441;
          var5 = 198;
          var6 = 26;
          if (var2_int <= DisplayMode.field_j &&
            DisplayMode.field_j < var2_int + var5 &&
            MouseWheelInput.field_b >= var3 &&
            MouseWheelInput.field_b < var6 + var3) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = IndexedSpriteState.field_h;
            if (DiskArchiveRequest.field_I == 1) {
              this.field_zb = new ResearchScreen();
              this.field_D = 0;
              this.field_hb = 0;
            }
          }
          var2_intLifetime1 = 221;
          if (DisplayMode.field_j >= var2_intLifetime1 &&
            DisplayMode.field_j < (var2_intLifetime1 + var5) &&
            MouseWheelInput.field_b >= var3 &&
            var3 + var6 > MouseWheelInput.field_b) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = LabeledWidgetContainer.field_I;
            if (1 == DiskArchiveRequest.field_I) {
              this.field_hb = 0;
              this.field_N = new SquadEquipmentScreen();
            }
          }
          var2_intLifetime2 = 429;
          if (DisplayMode.field_j >= var2_intLifetime2 &&
            DisplayMode.field_j < (var2_intLifetime2 + var5) &&
            MouseWheelInput.field_b >= var3 &&
            MouseWheelInput.field_b < (var3 + var6)) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = GameArchiveAndMembershipSupport.field_i;
            if (!this.field_Db) {
              this.field_Eb = new String[2];
              this.field_Eb[1] = ClientOverlayPaneRenderer.field_c;
              this.field_Eb[0] = EquipmentCategoryLabels.field_e;
            }
            if (DiskArchiveRequest.field_I == 1 &&
              this.field_Db) {
              ProxyAuthenticationRequiredException.field_g = 20;
              ClientScreenState.field_i = 2;
            }
          }
          while (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
            if (KeyboardState.field_c != 13) {
              continue;
            }
            if (ProxyAuthenticationRequiredException.field_g >= 10) {
              continue;
            }
            TutorialText.field_c = ClientScreenState.field_i;
            ProxyAuthenticationRequiredException.field_g = 20;
            TextFieldValidator.field_k = null;
            ClientScreenState.field_i = 12;
            MusicPatch.playIndexedSoundEffectWithIntGuard(59, 33);
            if (var7 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.BA(" + param0 + ')');
        }
    }

    private final void drawHighscoresScreen(int param0) {
        int stackIn_128_0 = 0;
        int stackIn_128_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        BinaryBitmapFont var6 = null;
        String var7_ref_String = null;
        int var7 = 0;
        int var8_int = 0;
        String[] var8 = null;
        String var8_ref = null;
        int var9 = 0;
        long[] var9_ref_long__ = null;
        String var9_ref_String = null;
        int var10 = 0;
        int[] var10_ref_int__ = null;
        int var11 = 0;
        ScoreSubmission var12_ref_fb = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        String var15 = null;
        int var16 = 0;
        int var17 = 0;
        BinaryBitmapFont var6Lifetime1;
        int var3Lifetime1;
        int var8_intLifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        var17 = field_V;
        try {
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          var2_int = 580;
          this.advanceMenuPanelTransition(true, var2_int);
          this.drawCampaignBackdrop(true);
          GameAssetState.field_i = -1;
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            boolean decompiledFrameRemainder0 = true;
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var3 = 320;
            var4 = 240;
            this.drawMenuPanelGlow(-3407, var4, var3);
            AccountDetailsValidation.field_f.drawOpaque(0, 0);
            if (ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
              var6 = FrameTimer.field_f;
              var7_ref_String = ValidationStatusIcon.field_N;
              var8_int = 90 + var6.field_s + 126;
              var6.drawCentred(var7_ref_String, 320, var8_int, 16777215, 0);
              if (ClientPaneSelection.isOfflineInterfaceActive(param0 - 16802664)) {
                var9 = FrameTimer.field_f.stringWidth(FullscreenFocusCanvas.field_c);
                var10 = 16776960 - ArmourAssetsAndSpriteOutlines.field_s;
                boolean decompiledSharedTail0 = (((-(var9 / 2) + 320) <= DisplayMode.field_j) &&
                  (DisplayMode.field_j <= var9 / 2 + 320) &&
                  (MouseWheelInput.field_b >= 280) &&
                  (MouseWheelInput.field_b <= 280 + FrameTimer.field_f.field_s));
                if (!decompiledSharedTail0) {
                  SoftwareRasterizer.drawHorizontalLineAlpha(320 - var9 / 2, FrameTimer.field_f.field_s + 280 + (50 - HighscoreQuery.field_k) / 2, var9, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, -(HighscoreQuery.field_k * 5) + 255);
                  SoftwareRasterizer.drawHorizontalLineAlpha(320 - var9 / 2, -((-HighscoreQuery.field_k + 50) / 2) + 280, var9, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, -(5 * HighscoreQuery.field_k) + 255);
                  decompiledSharedTail0 = (var17 != 0);
                }
                if (decompiledSharedTail0) {
                  var10 = 16777215;
                  HighscoreQuery.field_k = HighscoreQuery.field_k + 25;
                  if (50 < HighscoreQuery.field_k) {
                    HighscoreQuery.field_k = HighscoreQuery.field_k - 50;
                  }
                  SoftwareRasterizer.drawVerticalLineAlpha(270 + (-(var9 / 2) + HighscoreQuery.field_k), 280, FrameTimer.field_f.field_s, var10, 255 - 5 * HighscoreQuery.field_k);
                  SoftwareRasterizer.drawVerticalLineAlpha(-HighscoreQuery.field_k + (320 + (var9 / 2 + 50)), 280, FrameTimer.field_f.field_s, var10, -(5 * HighscoreQuery.field_k) + 255);
                  HighscoreQuery.field_k = HighscoreQuery.field_k - 25;
                  if (HighscoreQuery.field_k < 0) {
                    HighscoreQuery.field_k = HighscoreQuery.field_k + 50;
                  }
                }
                FrameTimer.field_f.drawCentred(FullscreenFocusCanvas.field_c, 320, 300, var10, 0);
                SoftwareRasterizer.drawVerticalLineAlpha(320 - var9 / 2 + (-50 + HighscoreQuery.field_k), 280, FrameTimer.field_f.field_s, var10, -(HighscoreQuery.field_k * 5) + 255);
                SoftwareRasterizer.drawVerticalLineAlpha(320 + (var9 / 2 + 50 - HighscoreQuery.field_k), 280, FrameTimer.field_f.field_s, var10, 255 - 5 * HighscoreQuery.field_k);
              }
              decompiledFrameRemainder0 = (var17 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (GameShell.field_y == null) {
                GameShell.field_y = RasterStateSnapshot.getOrRequestHighscores(8166, 1, 23, 3, 10);
              }
              var6Lifetime1 = FrameTimer.field_f;
              var7 = 0;
              if (GameShell.field_y.field_m &&
                null != GameShell.field_y.field_p) {
                var8 = GameShell.field_y.field_p[DiskArchiveRequest.field_J];
                var9_ref_long__ = GameShell.field_y.field_l[DiskArchiveRequest.field_J];
                var10_ref_int__ = GameShell.field_y.field_q[DiskArchiveRequest.field_J];
                var11 = 0;
                var12_ref_fb = AchievementNotification.field_q;
                var13 = 90 + var6Lifetime1.field_s;
                var5 = 0;
                while (10 > var5) {
                  stackIn_128_0 = -10;
                  stackIn_128_1 = ~var5;
                  if (var17 != 0) {
                    decompiledFrameCompleted1 = false;
                    break;
                  }
                  if (stackIn_128_0 != stackIn_128_1 ||
                    var11 != 0 ||
                    0 == DisplayNameSelectionPanel.field_H) {
                    if (var8[var5] != null) {
                      var14 = 16777215;
                      if (var11 == 0 &&
                        var12_ref_fb != null &&
                        IntegerRecordRequest.matchesLocalDisplayName(122, var8[var5]) &&
                        ~var9_ref_long__[var5] == ~var12_ref_fb.field_p &&
                        ~DisplayNameSelectionPanel.field_H == ~var10_ref_int__[var5]) {
                        var11 = 1;
                        var14 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                      }
                      var15 = var8[var5];
                      var6Lifetime1.drawRightAligned(var5 + 1 + ". ", 128, var13, var14, 0);
                      var6Lifetime1.drawString(var15, 128, var13, var14, 0);
                      if (var10_ref_int__[var5] < 10000) {
                        var6Lifetime1.drawRightAligned(Integer.toString(var10_ref_int__[var5]), 512, var13, var14, 0);
                      } else {
                        var16 = var10_ref_int__[var5] % 1000;
                        if (var16 < 100) {
                          if (var16 > 10) {
                            var6Lifetime1.drawRightAligned(var10_ref_int__[var5] / 1000 + BeveledTextFieldStyle.field_w + "0" + var16, 512, var13, var14, 0);
                          } else {
                            var6Lifetime1.drawRightAligned(var10_ref_int__[var5] / 1000 + BeveledTextFieldStyle.field_w + "00" + var16, 512, var13, var14, 0);
                          }
                        } else {
                          var6Lifetime1.drawRightAligned(var10_ref_int__[var5] / 1000 + BeveledTextFieldStyle.field_w + var16, 512, var13, var14, 0);
                        }
                      }
                      var7 = 1;
                    } else {
                      var6Lifetime1.drawRightAligned(var5 + 1 + ". ", 128, var13, 8355711, 0);
                    }
                  } else {
                    var14 = 16777215;
                    var15 = CheckboxHighlightRenderer.field_f;
                    var6Lifetime1.drawString(var15, 128, var13, var14, -1);
                    var7 = 1;
                    var6Lifetime1.drawRightAligned(Integer.toString(DisplayNameSelectionPanel.field_H), 512, var13, var14, 0);
                  }
                  var13 += 28;
                  var5++;
                }
              }
              if (decompiledFrameCompleted1) {
                if (var7 != 0) {
                  AccountRequestState.field_f.drawCentred(StartupFrameRenderer.field_a, 320, 400, 16777215, 0);
                  var8_intLifetime1 = 0;
                  while (3 > var8_intLifetime1) {
                    var9_ref_String = HighscoreFilterAndRanking.field_b[var8_intLifetime1];
                    var10Lifetime1 = var8_intLifetime1 * 160 + 160;
                    var11Lifetime1 = 432;
                    var12 = 16776960 - ArmourAssetsAndSpriteOutlines.field_s;
                    stackIn_128_0 = var8_intLifetime1;
                    stackIn_128_1 = DiskArchiveRequest.field_J;
                    if (var17 != 0) {
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                    if (stackIn_128_0 == stackIn_128_1) {
                      var12 = 16777088;
                    }
                    if (DisplayMode.field_j > (var10Lifetime1 - 80) &&
                      (var10Lifetime1 + 80) > DisplayMode.field_j &&
                      MouseWheelInput.field_b > (-FrameTimer.field_f.field_s + var11Lifetime1) &&
                      (var11Lifetime1 + FrameTimer.field_f.field_p) > MouseWheelInput.field_b) {
                      var12 = 16777215;
                      if (EquipmentInstance.field_f == 1 &&
                        ~var8_intLifetime1 != ~DiskArchiveRequest.field_J) {
                        DiskArchiveRequest.field_J = var8_intLifetime1;
                        ProxyAuthenticationRequiredException.field_g = 10;
                      }
                    }
                    FrameTimer.field_f.drawCentred(var9_ref_String, var10Lifetime1, var11Lifetime1, var12, 0);
                    var8_intLifetime1++;
                  }
                }
                if ((decompiledFrameCompleted0) &&
                  (var7 == 0 ||
                  var17 != 0)) {
                  if (GameShell.field_y.field_m) {
                    if (GameShell.field_y.field_p != null) {
                      var8_ref = CredentialBufferState.field_a;
                      if (var17 != 0) {
                        var8_ref = BattleUnit.field_bb;
                        var8_ref = IntrusiveDeque.field_d;
                      }
                    } else {
                      var8_ref = BattleUnit.field_bb;
                      if (var17 != 0) {
                        var8_ref = IntrusiveDeque.field_d;
                      }
                    }
                  } else {
                    var8_ref = IntrusiveDeque.field_d;
                  }
                  var9Lifetime1 = var6Lifetime1.field_s + 216;
                  var6Lifetime1.drawCentred(var8_ref, 320, var9Lifetime1, -ArmourAssetsAndSpriteOutlines.field_s + 16776960, -1);
                }
              }
            }
            if ((decompiledFrameCompleted1) &&
              (decompiledFrameCompleted0)) {
              DequeCursor.field_f.setAsRasterTarget(param0 - 16776960);
            }
          }
          if ((decompiledFrameCompleted1) &&
            (decompiledFrameCompleted0)) {
            stackIn_128_0 = param0;
            stackIn_128_1 = 16776960;
          }
          if (stackIn_128_0 != stackIn_128_1) {
            return;
          }
          this.drawMenuPanelFrame(0);
          this.drawMenuScanlineDistortion((byte) 105);
          AccountDetailsValidation.field_f.drawOpaque(0, 0);
          FrameTimer.field_e.drawOpaque(0, 439);
          var3Lifetime1 = 320;
          IncomingPacketState.field_b.draw(-(IncomingPacketState.field_b.field_r / 2) + var3Lifetime1, 476 - IncomingPacketState.field_b.field_t);
          if ((var3Lifetime1 - IncomingPacketState.field_b.field_r / 2) <= DisplayMode.field_j &&
            (IncomingPacketState.field_b.field_r / 2 + var3Lifetime1) >= DisplayMode.field_j &&
            -IncomingPacketState.field_b.field_t + 476 <= MouseWheelInput.field_b &&
            MouseWheelInput.field_b <= 476) {
            SoftwareRasterizer.fillRectangleAlpha(var3Lifetime1 - IncomingPacketState.field_b.field_r / 2, -IncomingPacketState.field_b.field_t + 476, IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 16777215, 128);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.T(" + param0 + ')');
        }
    }

    private final void initializeNewCampaign(byte param0) {
        SquadMemberProfile dupTemp$0 = null;
        SquadMemberProfile dupTemp$1 = null;
        SquadMemberProfile dupTemp$2 = null;
        SquadMemberProfile dupTemp$3 = null;
        SquadMemberProfile dupTemp$4 = null;
        SquadMemberProfile dupTemp$5 = null;
        SquadMemberProfile dupTemp$6 = null;
        SquadMemberProfile dupTemp$7 = null;
        SquadMemberProfile dupTemp$8 = null;
        SquadMemberProfile dupTemp$9 = null;
        SquadMemberProfile dupTemp$10 = null;
        SquadMemberProfile dupTemp$11 = null;
        boolean stackIn_5_1 = false;
        boolean stackIn_9_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_V;
        try {
          this.field_Gb = true;
          this.field_D = 0;
          SocketArchiveNetworkClient.field_q = false;
          this.field_hb = 0;
          this.field_wb = null;
          stackIn_5_1 = (ConfirmedEmailAvailabilityValidator.field_q == 0);
          this.field_ob = stackIn_5_1;
          stackIn_9_1 = (ConfirmedEmailAvailabilityValidator.field_q == 0);
          this.field_fb = stackIn_9_1;
          if (ConfirmedEmailAvailabilityValidator.field_q == 4) {
            ConfirmedEmailAvailabilityValidator.field_q = 0;
          }
          RichTextWidget.initializeEquipmentDefinitions(0);
          var2_int = 17 / ((param0 + 75) / 37);
          ByteStorage.initializeArmorDefinitions(false);
          MarkerScaleWidget.initializeEnemyUnitDefinitions(-4168);
          this.field_cb = 0;
          QuickChatPhraseRepository.field_c = QuickChatPhraseRepository.field_c - CampaignScoreState.field_e;
          this.field_ib = 0;
          AchievementNotification.field_q = null;
          this.field_mb = 0;
          this.field_pb = 0;
          this.field_M = 2;
          CampaignScoreState.field_e = 0;
          if (Archive.field_a == 0) {
            this.field_M = 3;
          }
          EquipmentCatalog.field_c[2].field_q = true;
          LoginDialogAndParagraphLayout.field_a[1].field_e = true;
          if (Archive.field_a == 2) {
            this.field_M = 1;
          }
          this.field_nb[0] = new SquadMemberProfile();
          this.field_nb[0].field_b = new EquipmentInstance(2);
          if (this.field_nb[0].field_v < 32) {
            dupTemp$0 = this.field_nb[0];
            dupTemp$0.field_v = dupTemp$0.field_v + 20;
          }
          if (this.field_nb[0].field_v < 32) {
            dupTemp$1 = this.field_nb[0];
            dupTemp$1.field_v = dupTemp$1.field_v + 20;
          }
          if (50 > this.field_nb[0].field_B) {
            dupTemp$2 = this.field_nb[0];
            dupTemp$2.field_B = dupTemp$2.field_B + 20;
          }
          if (this.field_nb[0].field_B < 50) {
            dupTemp$3 = this.field_nb[0];
            dupTemp$3.field_B = dupTemp$3.field_B + 20;
          }
          this.field_nb[1] = new SquadMemberProfile();
          this.field_nb[1].field_b = new EquipmentInstance(2);
          if (this.field_nb[1].field_v < 32) {
            dupTemp$4 = this.field_nb[1];
            dupTemp$4.field_v = dupTemp$4.field_v + 20;
          }
          if (this.field_nb[1].field_v < 32) {
            dupTemp$5 = this.field_nb[1];
            dupTemp$5.field_v = dupTemp$5.field_v + 20;
          }
          if (this.field_nb[1].field_B < 50) {
            dupTemp$6 = this.field_nb[1];
            dupTemp$6.field_B = dupTemp$6.field_B + 20;
          }
          if (this.field_nb[1].field_B < 50) {
            dupTemp$7 = this.field_nb[1];
            dupTemp$7.field_B = dupTemp$7.field_B + 20;
          }
          this.field_nb[2] = new SquadMemberProfile();
          this.field_nb[2].field_b = null;
          this.field_nb[2].field_A = new EquipmentInstance(3);
          if (50 > this.field_nb[2].field_B) {
            dupTemp$8 = this.field_nb[2];
            dupTemp$8.field_B = dupTemp$8.field_B + 20;
          }
          if (this.field_nb[2].field_v > 30) {
            dupTemp$9 = this.field_nb[2];
            dupTemp$9.field_v = dupTemp$9.field_v - 20;
          }
          this.field_nb[3] = new SquadMemberProfile();
          this.field_nb[3].field_b = null;
          this.field_nb[3].field_A = new EquipmentInstance(3);
          if (this.field_nb[3].field_B < 50) {
            dupTemp$10 = this.field_nb[3];
            dupTemp$10.field_B = dupTemp$10.field_B + 20;
          }
          if (this.field_nb[3].field_v > 30) {
            dupTemp$11 = this.field_nb[3];
            dupTemp$11.field_v = dupTemp$11.field_v - 20;
          }
          var3 = 4;
          do {
            if (var3 >= 12) {
              this.field_I = new SquadInventory(Archive.field_a);
              ClientStartupAndLoginServices.field_c = 0;
              this.field_Fb = 0;
              this.field_Bb = 0;
              this.field_jb = 0;
              this.field_Db = false;
              this.field_ub = 0;
              break;
            }
            this.field_nb[var3] = null;
            var3++;
          } while (var4 == 0);
          if (Archive.field_a == 0) {
            ArchiveRequest.field_B[0].field_d = false;
            ArchiveRequest.field_B[1].field_d = false;
            ArchiveRequest.field_B[2].field_d = false;
            ArchiveRequest.field_B[3].field_d = true;
            ArchiveRequest.field_B[4].field_d = true;
            ArchiveRequest.field_B[5].field_d = false;
            ArchiveRequest.field_B[6].field_d = true;
            ArchiveRequest.field_B[7].field_d = true;
            ArchiveRequest.field_B[8].field_d = false;
          }
          this.field_vb = 0;
          if (ConfirmedEmailAvailabilityValidator.field_q == 0) {
            this.field_P = 0;
          }
          if (1 <= ConfirmedEmailAvailabilityValidator.field_q) {
            EquipmentCatalog.field_c[6].field_t = true;
            this.field_Bb = 3;
            this.field_P = -1;
            this.field_ub = 0;
            this.field_jb = 0;
            this.field_vb = 0;
            this.addRecruitmentAllowance((byte) 39);
            ArchiveRequest.field_B[0].field_d = true;
            ArchiveRequest.field_B[1].field_d = true;
            ArchiveRequest.field_B[2].field_d = true;
            ArchiveRequest.field_B[3].field_d = true;
            ArchiveRequest.field_B[4].field_d = true;
            ArchiveRequest.field_B[6].field_d = true;
            ArchiveRequest.field_B[7].field_d = true;
            ArchiveRequest.field_B[8].field_d = true;
          }
          if (ConfirmedEmailAvailabilityValidator.field_q >= 2) {
            this.field_I.field_a[6] = this.field_I.field_a[6] + 1;
            this.field_I.field_a[4] = this.field_I.field_a[4] + 1;
            this.field_I.field_a[1] = this.field_I.field_a[1] + 1;
            this.field_I.field_a[8] = this.field_I.field_a[8] + 8;
            this.field_I.field_a[9] = this.field_I.field_a[9] + 4;
            this.field_I.field_a[17] = this.field_I.field_a[17] + 2;
            this.field_I.field_a[11] = this.field_I.field_a[11] + 4;
            this.field_Bb = 8;
            this.field_ub = (int)(2.0 * Math.random()) + 1;
            this.field_jb = 4;
            this.field_vb = 0;
          }
          if (ConfirmedEmailAvailabilityValidator.field_q >= 3) {
            this.field_nb[0].field_m.field_f = 1;
            ArchiveRequest.field_B[5].field_d = true;
            this.field_nb[1].field_m.field_f = 1;
            this.field_nb[2].field_m.field_f = 1;
            this.field_nb[3].field_m.field_f = 1;
            this.field_I.field_a[13] = this.field_I.field_a[13] + 2;
            this.field_I.field_a[12] = this.field_I.field_a[12] + 4;
            this.field_I.field_a[14] = this.field_I.field_a[14] + 1;
            this.field_I.field_a[15] = this.field_I.field_a[15] + 1;
            this.field_Bb = 11;
            this.field_ub = (int)(2.0 * Math.random()) + 1;
            this.field_vb = (int)(Math.random() * 2.0) + 1;
            EquipmentCatalog.field_c[7].field_t = true;
            EquipmentCatalog.field_c[8].field_t = true;
            EquipmentCatalog.field_c[9].field_t = true;
            this.field_jb = 5;
          }
          AccountIdentifier.field_c = 0;
          ClientScreenState.field_i = 8;
          if (ConfirmedEmailAvailabilityValidator.field_q == 0) {
            ProxyAuthenticationRequiredException.field_g = 20;
            ClientScreenState.field_i = 2;
            this.field_Db = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.UA(" + param0 + ')');
        }
    }

    private final void updateActiveBattleAndCamera(byte param0) {
        boolean stackIn_22_0 = false;
        BattleState stackIn_141_0 = null;
        boolean stackIn_142_1 = false;
        int stackIn_163_0 = 0;
        int stackIn_163_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var2_intLifetime1Lifetime1;
        int var2_intLifetime1Lifetime2;
        var6 = field_V;
        try {
          if (this.field_X.field_b &&
            null != this.field_wb) {
            this.field_wb = null;
          }
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder0 = true;
          if (null != this.field_X.field_K) {
            var2_int = 32 * this.field_X.field_a - 32 * this.field_X.field_x;
            var3 = -(AchievementUpdateRequest.field_p * 48) + (16 * this.field_X.field_x + 16 * this.field_X.field_a);
            LoginDialogAndParagraphLayout.field_b = (var2_int + 9 * LoginDialogAndParagraphLayout.field_b) / 10;
            if (null != AgeValidator.field_q) {
              AgeValidator.field_q.field_g = DisplayMode.field_j;
              AgeValidator.field_q.field_c = MouseWheelInput.field_b;
              AgeValidator.field_q.field_z = DiskArchiveRequest.field_I;
            }
            if (0 != DiskArchiveRequest.field_I) {
              this.field_X.field_M = true;
            }
            ArmorDefinition.field_c = (ArmorDefinition.field_c * 9 + var3) / 10;
            if (EquipmentInstance.field_f == 0) {
              stackIn_22_0 = !(this.field_X.field_M);
              if (!stackIn_22_0) {
                this.field_X.field_M = false;
                AchievementUpdateRequest.field_p = this.field_X.field_E;
                ArmorDefinition.field_c = this.field_X.field_k;
                DelegatingCanvas.field_h = 0;
                this.field_X.field_K = null;
                LoginDialogAndParagraphLayout.field_b = this.field_X.field_c;
              }
            }
            while (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
              stackIn_163_0 = -85;
              stackIn_163_1 = ~KeyboardState.field_c;
              if (var6 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
              if (stackIn_163_0 != stackIn_163_1 &&
                KeyboardState.field_c != 83) {
                continue;
              }
              this.field_X.field_K = null;
              AchievementUpdateRequest.field_p = this.field_X.field_E;
              LoginDialogAndParagraphLayout.field_b = this.field_X.field_c;
              this.field_X.field_M = false;
              ArmorDefinition.field_c = this.field_X.field_k;
              DelegatingCanvas.field_h = 0;
            }
            if (decompiledFrameCompleted1) {
              decompiledFrameRemainder0 = (var6 != 0);
            }
          }
          if ((decompiledFrameRemainder0) &&
            (decompiledFrameCompleted1)) {
            if ((!ConfirmedEmailAvailabilityValidator.field_o ||
              !(this.field_X.field_B < 6)) &&
              this.field_X.field_J) {
              if (AsyncUrlDownload.field_e[96]) {
                LoginDialogAndParagraphLayout.field_b = LoginDialogAndParagraphLayout.field_b - 8;
                if (this.field_X.field_w) {
                  ArmorDefinition.field_c = ArmorDefinition.field_c - 4;
                }
                if (this.field_X.field_B == 6) {
                  this.field_X.field_B = 7;
                }
              }
              if (AsyncUrlDownload.field_e[97]) {
                if (this.field_X.field_B == 6) {
                  this.field_X.field_B = 7;
                }
                LoginDialogAndParagraphLayout.field_b = LoginDialogAndParagraphLayout.field_b + 8;
                if (this.field_X.field_w) {
                  ArmorDefinition.field_c = ArmorDefinition.field_c + 4;
                }
              }
              if (AsyncUrlDownload.field_e[98]) {
                ArmorDefinition.field_c = ArmorDefinition.field_c - 8;
                if (this.field_X.field_w) {
                  LoginDialogAndParagraphLayout.field_b = LoginDialogAndParagraphLayout.field_b + 8;
                  ArmorDefinition.field_c = ArmorDefinition.field_c + 4;
                }
                if (this.field_X.field_B == 6) {
                  this.field_X.field_B = 7;
                }
              }
              if (AsyncUrlDownload.field_e[99]) {
                ArmorDefinition.field_c = ArmorDefinition.field_c + 8;
                if (this.field_X.field_B == 6) {
                  this.field_X.field_B = 7;
                }
                if (this.field_X.field_w) {
                  ArmorDefinition.field_c = ArmorDefinition.field_c - 4;
                  LoginDialogAndParagraphLayout.field_b = LoginDialogAndParagraphLayout.field_b - 8;
                }
              }
              var2_intLifetime1 = 2 * -(16 * this.field_X.map.field_b - Math.abs(-(this.field_X.map.field_b * 16) + ArmorDefinition.field_c));
              var3Lifetime1 = 2 * (this.field_X.map.field_b * 16 - Math.abs(-(16 * this.field_X.map.field_b) + ArmorDefinition.field_c));
              var4 = 0;
              var5 = 32 * this.field_X.map.field_b;
              if (LoginDialogAndParagraphLayout.field_b < var2_intLifetime1) {
                LoginDialogAndParagraphLayout.field_b = var2_intLifetime1;
              }
              if (ArmorDefinition.field_c < var4) {
                ArmorDefinition.field_c = var4;
              }
              if (LoginDialogAndParagraphLayout.field_b > var3Lifetime1) {
                LoginDialogAndParagraphLayout.field_b = var3Lifetime1;
              }
              if (ArmorDefinition.field_c > var5) {
                ArmorDefinition.field_c = var5;
              }
            }
            this.field_X.field_y = DisplayMode.field_j;
            this.field_X.field_j = MouseWheelInput.field_b;
            this.field_X.field_N = DiskArchiveRequest.field_I;
            this.field_X.advanceBattleSimulation(param0 - 127, this);
            while (DefaultTextWidgetRenderer.pollKeyboardEvent(param0 ^ 127)) {
              stackIn_163_0 = KeyboardState.field_c;
              stackIn_163_1 = 13;
              if (var6 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_163_0 == stackIn_163_1) {
                TutorialText.field_c = ClientScreenState.field_i;
                ClientScreenState.field_i = 12;
                TextHotspotBounds.field_m.bindAsRenderTarget();
                SoftwareRasterizer.clearRaster();
                SquadInventory.field_c = 32;
                TextFieldValidator.field_k = new Sprite(640, 480);
                var2_intLifetime1Lifetime1 = 0;
                while (var2_intLifetime1Lifetime1 < TextFieldValidator.field_k.pixels.length) {
                  TextFieldValidator.field_k.pixels[var2_intLifetime1Lifetime1] = DequeCursor.field_f.pixels[var2_intLifetime1Lifetime1];
                  var2_intLifetime1Lifetime1++;
                }
                DequeCursor.field_f.setAsRasterTarget(0);
                MusicPatch.playIndexedSoundEffectWithIntGuard(37, 33);
                return;
              }
              this.field_X.handleBattleKey((byte) -106, KeyboardState.field_c);
            }
            if ((decompiledFrameCompleted0) &&
              (this.field_X.field_J)) {
              if (BufferedSocket.hitTestBattleButton(70, (byte) -110, 7, 7, false, 28)) {
                this.field_Eb = new String[1];
                this.field_Eb[0] = StartupMesh.field_z;
                if (DiskArchiveRequest.field_I == 1) {
                  ProxyAuthenticationRequiredException.field_g = 20;
                  TextLayout.field_b = true;
                  TextHotspotBounds.field_m.bindAsRenderTarget();
                  SoftwareRasterizer.clearRaster();
                  DequeCursor.field_f.setAsRasterTarget(0);
                  SquadInventory.field_c = 32;
                  MusicPatch.playIndexedSoundEffectWithIntGuard(22, 33);
                }
              }
              if (BufferedSocket.hitTestBattleButton(70, (byte) 110, 7, 85, false, 28)) {
                this.field_Eb = new String[1];
                if (this.field_X.field_w) {
                  this.field_Eb[0] = EquipmentCatalog.field_d;
                  if (var6 != 0) {
                    this.field_Eb[0] = InstructionPanelArtwork.field_d;
                  }
                } else {
                  this.field_Eb[0] = InstructionPanelArtwork.field_d;
                }
                if (DiskArchiveRequest.field_I == 1) {
                  stackIn_141_0 = this.field_X;
                  stackIn_142_1 = !(this.field_X.field_w);
                  stackIn_141_0.field_w = stackIn_142_1;
                  if (!this.field_X.field_w) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(16, 34);
                    if (var6 != 0) {
                      MusicPatch.playIndexedSoundEffectWithIntGuard(115, 33);
                    }
                  } else {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(115, 33);
                  }
                }
              }
              if (BufferedSocket.hitTestBattleButton(100, (byte) -123, 7, 533, false, 28)) {
                this.field_Eb = new String[1];
                this.field_Eb[0] = ClientScreenState.field_h;
                if (DiskArchiveRequest.field_I == 1) {
                  TutorialText.field_c = ClientScreenState.field_i;
                  ClientScreenState.field_i = 12;
                  TextHotspotBounds.field_m.bindAsRenderTarget();
                  SoftwareRasterizer.clearRaster();
                  TextFieldValidator.field_k = new Sprite(640, 480);
                  var2_intLifetime1Lifetime2 = 0;
                  while (true) {
                    if (TextFieldValidator.field_k.pixels.length > var2_intLifetime1Lifetime2) {
                      TextFieldValidator.field_k.pixels[var2_intLifetime1Lifetime2] = DequeCursor.field_f.pixels[var2_intLifetime1Lifetime2];
                      var2_intLifetime1Lifetime2++;
                      if (var6 == 0) {
                        continue;
                      }
                    } else {
                      DequeCursor.field_f.setAsRasterTarget(0);
                      SquadInventory.field_c = 32;
                    }
                    break;
                  }
                  MusicPatch.playIndexedSoundEffectWithIntGuard(82, 33);
                }
              }
            }
          }
          if ((decompiledFrameCompleted1) &&
            (decompiledFrameCompleted0)) {
            stackIn_163_0 = param0;
            stackIn_163_1 = 126;
          }
          if (stackIn_163_0 != stackIn_163_1) {
            this.field_Y = false;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.RA(" + param0 + ')');
        }
    }

    private final void openHighscoreSubmission(boolean param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          GameShell.field_y = null;
          if (ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
            this.field_Gb = false;
            ClientScreenState.field_i = 14;
            if (param1 == 0) {
              this.openHighscoreLogin(16777215);
            }
            return;
          }
          DisplayNameSelectionPanel.field_H = param1;
          this.field_Gb = param0;
          if (param1 > 0 &&
            !ClientPaneSelection.isOfflineInterfaceActive(-25704) &&
            !SocketArchiveNetworkClient.field_q) {
            AchievementNotification.field_q = NineSliceFrame.queueAndSendScoreSubmission(QuickChatPhraseRepository.field_c, 23, new int[]{param1}, 3, (byte) 93, 65512, ArchiveIndex.field_e, AsyncUrlDownload.field_a, EquipmentInstance.field_e);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var3), "Terraphoenix.HA(" + param0 + ',' + param1 + ')');
        }
    }

    final void drawCenteredTextWithOutline(BinaryBitmapFont param0, int param1, int param2, int param3, int param4, int param5, String param6) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        try {
          param0.drawCentred(param6, -1 + param4, param1, param3, -1);
          if (param5 != -31335) {
            this.field_K = -23;
          }
          param0.drawCentred(param6, param4 + 1, param1, param3, -1);
          param0.drawCentred(param6, param4, param1 - 1, param3, -1);
          param0.drawCentred(param6, param4, param1 + 1, param3, -1);
          param0.drawCentred(param6, param4, param1, param2, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.WA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    private final void writePackedFourBitValue(int param0, int param1, byte[] param2) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param1 >= -126) {
            this.field_E = true;
          }
          this.writePackedBits(param0, param2, 4, 109);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.EB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void advanceMenuPanelTransition(boolean param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (0 < ProxyAuthenticationRequiredException.field_g) {
            param1 -= 20;
          }
          if (~SquadInventory.field_c != ~param1) {
            SquadInventory.field_c = SquadInventory.field_c * 15 + param1 >> 4;
            if (param1 > SquadInventory.field_c) {
              SquadInventory.field_c = SquadInventory.field_c + 1;
            }
            if (SquadInventory.field_c > param1) {
              SquadInventory.field_c = SquadInventory.field_c - 1;
            }
          }
          if (TextHotspotBounds.field_m == null) {
            TextHotspotBounds.field_m = new Sprite(640, 480);
          }
          if (ProxyAuthenticationRequiredException.field_g > 0) {
            ProxyAuthenticationRequiredException.field_g = ProxyAuthenticationRequiredException.field_g - 1;
          }
          if (!param0) {
            this.field_Y = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var3), "Terraphoenix.HB(" + param0 + ',' + param1 + ')');
        }
    }

    private final void writePackedFieldOfWidth(int param0, int param1, byte[] param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.writePackedBits(param1, param2, param0, 112);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("Terraphoenix.UB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    private final void drawMissionSelectionScreen(int param0) {
        Object stackIn_537_0 = null;
        int stackIn_591_0 = 0;
        int stackIn_591_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int[][] var8 = null;
        Object var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        var15 = field_V;
        try {
          var2_int = 610;
          this.advanceMenuPanelTransition(true, var2_int);
          this.drawCampaignBackdrop(true);
          if (param0 != -7843) {
            return;
          }
          GameAssetState.field_i = -1;
          var3 = ActionButtonStyle.field_x[0];
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var4 = 320;
            var5 = 240;
            this.drawMenuPanelGlow(-3407, var5, var4);
            SoftwareRasterizer.setClip(25, 89, 448, 412);
            EquipmentCatalog.field_e.drawOpaque(0, 0);
            SoftwareRasterizer.resetClip();
            SoftwareRasterizer.drawRectangleOutline(24, 88, 425, 325, 16776960 - ArmourAssetsAndSpriteOutlines.field_s);
            if (0 == ConfirmedEmailAvailabilityValidator.field_q) {
              FrameTimer.field_f.drawString(DisplayMode.field_b + " " + var3 + " " + (this.field_Bb + 1), 32, 112, ArmourAssetsAndSpriteOutlines.field_s, 0);
            }
            if (1 == ConfirmedEmailAvailabilityValidator.field_q) {
              FrameTimer.field_f.drawString(AsyncUrlDownload.field_b + " " + var3 + " " + (this.field_Bb - 2), 32, 112, ArmourAssetsAndSpriteOutlines.field_s, 0);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
              FrameTimer.field_f.drawString(CampaignDataRequest.field_h + " " + var3 + " " + (-7 + this.field_Bb), 32, 112, ArmourAssetsAndSpriteOutlines.field_s, 0);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 3) {
              FrameTimer.field_f.drawString(IterableNodeHashTable.field_d + " " + var3 + " " + (-10 + this.field_Bb), 32, 112, ArmourAssetsAndSpriteOutlines.field_s, 0);
            }
            if (this.field_P != -1) {
              this.field_ab[this.field_P].draw(453, 89);
              SoftwareRasterizer.drawRectangleOutline(452, 88, 169, 169, -ArmourAssetsAndSpriteOutlines.field_s + 16776960);
            }
            var8 = (int[][]) null;
            if (1 == this.field_Bb) {
              var8 = new int[1][3];
              var8[0][2] = 0;
              var8[0][0] = 114;
              var8[0][1] = 195;
            }
            var9 = null;
            if (this.field_Bb == 2 ||
              this.field_Bb == 7) {
              var7 = 223;
              var6 = 165;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.sin(AccountFormLabels.field_f)), 65280);
              if (DisplayMode.field_j >= -10 + var6 &&
                (var6 + 10) > DisplayMode.field_j &&
                (var7 - 10) <= MouseWheelInput.field_b &&
                MouseWheelInput.field_b < (var7 + 10)) {
                if (this.field_Bb == 2) {
                  this.setMissionNumberTooltip(7, 2);
                }
                if (this.field_Bb == 7) {
                  this.setMissionNumberTooltip(7, 7);
                }
                if (0 != EquipmentInstance.field_f) {
                  this.field_db = false;
                  this.field_Db = true;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(69, 31);
                  }
                  this.field_P = 2;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(Math.sin(AccountFormLabels.field_f) * -5.0 + 15.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.cos(AccountFormLabels.field_f) * 5.0), 16777215);
                if (this.field_Bb == 2) {
                  var9 = MembershipMenuHelpers.field_b[1];
                }
                if (this.field_Bb == 7) {
                  var9 = MembershipMenuHelpers.field_b[2];
                }
              }
            }
            boolean decompiledFrameRemainder4 = true;
            if ((this.field_Bb != 3 && (this.field_Bb != 5 ||
              this.field_ub != 1)) &&
              (decompiledFrameRemainder4 = (9 == this.field_Bb))) {
              decompiledFrameRemainder4 = (this.field_ub == 2);
            }
            if (decompiledFrameRemainder4) {
              var7 = 297;
              var6 = 214;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.sin(AccountFormLabels.field_f)), 65280);
              if (DisplayMode.field_j >= var6 - 10 &&
                DisplayMode.field_j < (var6 + 10) &&
                MouseWheelInput.field_b >= var7 - 10 &&
                MouseWheelInput.field_b < (var7 + 10)) {
                if (this.field_Bb == 3) {
                  this.setMissionVariantTooltip("B", 3, (byte) 82);
                  if (var15 != 0) {
                    if (this.field_Bb == 5) {
                      this.setMissionNumberTooltip(7, 5);
                      this.setMissionNumberTooltip(7, 10);
                    } else {
                      this.setMissionNumberTooltip(7, 10);
                    }
                  }
                } else {
                  if (this.field_Bb == 5) {
                    this.setMissionNumberTooltip(7, 5);
                    if (var15 != 0) {
                      this.setMissionNumberTooltip(7, 10);
                    }
                  } else {
                    this.setMissionNumberTooltip(7, 10);
                  }
                }
                if (0 != EquipmentInstance.field_f) {
                  if (this.field_Bb == 3) {
                    this.field_ub = 2;
                  }
                  this.field_db = false;
                  this.field_Db = true;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(116, 31);
                  }
                  this.field_P = 3;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(-5.0 * Math.sin(AccountFormLabels.field_f) + 15.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db && (this.field_ub == 2 ||
                this.field_Bb != 3)) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.cos(AccountFormLabels.field_f) + 15.0), 16777215);
                if (this.field_Bb == 3) {
                  var9 = MembershipMenuHelpers.field_b[3];
                }
                if (this.field_Bb == 5) {
                  var9 = MembershipMenuHelpers.field_b[4];
                }
                if (this.field_Bb == 9) {
                  var9 = MembershipMenuHelpers.field_b[5];
                }
              }
            }
            boolean decompiledFrameRemainder3 = true;
            if ((this.field_Bb != 3 && (this.field_Bb != 5 ||
              this.field_ub != 2)) &&
              (decompiledFrameRemainder3 = (this.field_Bb == 9))) {
              decompiledFrameRemainder3 = (this.field_ub == 1);
            }
            if (decompiledFrameRemainder3) {
              var6 = 126;
              var7 = 197;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(Math.sin(AccountFormLabels.field_f) * 5.0 + 15.0), 65280);
              if ((var6 - 10) <= DisplayMode.field_j &&
                DisplayMode.field_j < (var6 + 10) &&
                MouseWheelInput.field_b >= (var7 - 10) &&
                10 + var7 > MouseWheelInput.field_b) {
                if (this.field_Bb != 3) {
                  if (this.field_Bb != 5) {
                    this.setMissionNumberTooltip(7, 10);
                    if (var15 != 0) {
                      this.setMissionNumberTooltip(7, 5);
                      this.setMissionVariantTooltip("A", 3, (byte) 114);
                    }
                  } else {
                    this.setMissionNumberTooltip(7, 5);
                    if (var15 != 0) {
                      this.setMissionVariantTooltip("A", 3, (byte) 114);
                    }
                  }
                } else {
                  this.setMissionVariantTooltip("A", 3, (byte) 114);
                }
                if (EquipmentInstance.field_f != 0) {
                  if (this.field_Bb == 3) {
                    this.field_ub = 1;
                  }
                  this.field_Db = true;
                  this.field_db = false;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(75, 31);
                  }
                  this.field_P = 4;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db && (this.field_ub == 1 ||
                this.field_Bb != 3)) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(Math.cos(AccountFormLabels.field_f) * 5.0 + 15.0), 16777215);
                if (this.field_Bb == 3) {
                  var9 = MembershipMenuHelpers.field_b[6];
                }
                if (this.field_Bb == 5) {
                  var9 = MembershipMenuHelpers.field_b[7];
                }
                if (this.field_Bb == 9) {
                  var9 = MembershipMenuHelpers.field_b[8];
                }
              }
            }
            if (this.field_Bb == 4) {
              var6 = 295;
              var7 = 204;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.sin(AccountFormLabels.field_f) + 15.0), 65280);
              if ((-10 + var6) <= DisplayMode.field_j &&
                DisplayMode.field_j < 10 + var6 &&
                MouseWheelInput.field_b >= -10 + var7 &&
                MouseWheelInput.field_b < (var7 + 10)) {
                this.setMissionNumberTooltip(7, 4);
                if (0 != EquipmentInstance.field_f) {
                  this.field_Db = true;
                  this.field_db = false;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(25, 31);
                  }
                  this.field_P = 5;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.cos(AccountFormLabels.field_f) + 15.0), 16777215);
                var9 = MembershipMenuHelpers.field_b[9];
              }
            }
            if (6 == this.field_Bb) {
              var7 = 282;
              var6 = 383;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * 5.0), 65280);
              if (DisplayMode.field_j >= var6 - 10 &&
                DisplayMode.field_j < (var6 + 10) &&
                var7 - 10 <= MouseWheelInput.field_b &&
                10 + var7 > MouseWheelInput.field_b) {
                this.setMissionNumberTooltip(7, 6);
                if (EquipmentInstance.field_f != 0) {
                  this.field_Db = true;
                  this.field_db = false;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(76, 31);
                  }
                  this.field_P = 6;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.cos(AccountFormLabels.field_f)), 16777215);
                var9 = MembershipMenuHelpers.field_b[10];
              }
            }
            boolean decompiledFrameRemainder2 = true;
            if ((this.field_Bb != 8) &&
              (decompiledFrameRemainder2 = (this.field_Bb == 10))) {
              decompiledFrameRemainder2 = (this.field_vb == 1);
            }
            if (decompiledFrameRemainder2) {
              var6 = 85;
              var7 = 308;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.sin(AccountFormLabels.field_f)), 65280);
              if (var6 - 10 <= DisplayMode.field_j &&
                10 + var6 > DisplayMode.field_j &&
                MouseWheelInput.field_b >= -10 + var7 &&
                MouseWheelInput.field_b < 10 + var7) {
                if (8 != this.field_Bb) {
                  this.setMissionNumberTooltip(7, 9);
                  if (var15 != 0) {
                    this.setMissionVariantTooltip("A", 9, (byte) -70);
                  }
                } else {
                  this.setMissionVariantTooltip("A", 9, (byte) -70);
                }
                if (0 != EquipmentInstance.field_f) {
                  if (this.field_Bb == 8) {
                    this.field_vb = 2;
                  }
                  this.field_Db = true;
                  this.field_db = false;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(124, 31);
                  }
                  this.field_P = 7;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db && (this.field_vb == 2 ||
                this.field_Bb == 10)) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.cos(AccountFormLabels.field_f)), 16777215);
                var9 = MembershipMenuHelpers.field_b[11];
              }
            }
            boolean decompiledFrameRemainder1 = true;
            if ((this.field_Bb != 8) &&
              (decompiledFrameRemainder1 = (this.field_Bb == 10))) {
              decompiledFrameRemainder1 = (2 == this.field_vb);
            }
            if (decompiledFrameRemainder1) {
              var6 = 300;
              var7 = 134;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.sin(AccountFormLabels.field_f) + 15.0), 65280);
              if (DisplayMode.field_j >= (-10 + var6) &&
                (10 + var6) > DisplayMode.field_j &&
                (-10 + var7) <= MouseWheelInput.field_b &&
                (var7 + 10) > MouseWheelInput.field_b) {
                if (this.field_Bb != 8) {
                  this.setMissionNumberTooltip(param0 + 7850, 8);
                  if (var15 != 0) {
                    this.setMissionVariantTooltip("B", 8, (byte) -72);
                  }
                } else {
                  this.setMissionVariantTooltip("B", 8, (byte) -72);
                }
                if (EquipmentInstance.field_f != 0) {
                  if (this.field_Bb == 8) {
                    this.field_vb = 1;
                  }
                  this.field_db = false;
                  this.field_Db = true;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(125, 31);
                  }
                  this.field_P = 9;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(-5.0 * Math.sin(AccountFormLabels.field_f) + 15.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db && (this.field_vb == 1 ||
                10 == this.field_Bb)) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.cos(AccountFormLabels.field_f) + 15.0), 16777215);
                var9 = MembershipMenuHelpers.field_b[12];
              }
            }
            if (this.field_Bb == 11) {
              var6 = 277;
              var7 = 99;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(Math.sin(AccountFormLabels.field_f) * 5.0 + 15.0), 65280);
              if (DisplayMode.field_j >= (var6 - 10) &&
                DisplayMode.field_j < (var6 + 10) &&
                (-10 + var7) <= MouseWheelInput.field_b &&
                (10 + var7) > MouseWheelInput.field_b) {
                this.setMissionNumberTooltip(7, 11);
                if (EquipmentInstance.field_f != 0) {
                  this.field_db = false;
                  this.field_Db = true;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(61, 31);
                  }
                  this.field_P = 8;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.cos(AccountFormLabels.field_f) * 5.0), 16777215);
                var9 = MembershipMenuHelpers.field_b[13];
              }
            }
            if (this.field_Bb == 12) {
              var6 = 427;
              var7 = 199;
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * 5.0), 65280);
              if (var6 - 10 <= DisplayMode.field_j &&
                var6 + 10 > DisplayMode.field_j &&
                -10 + var7 <= MouseWheelInput.field_b &&
                MouseWheelInput.field_b < 10 + var7) {
                this.setMissionNumberTooltip(7, 12);
                if (EquipmentInstance.field_f != 0) {
                  this.field_db = false;
                  this.field_Db = true;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(77, 31);
                  }
                  this.field_P = 9;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
              }
              if (this.field_Db &&
                !this.field_db) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.cos(AccountFormLabels.field_f) + 15.0), 16777215);
                var9 = MembershipMenuHelpers.field_b[14];
              }
            }
            if (ClientStartupAndLoginServices.field_c < this.field_Bb && (this.field_Bb == 4 ||
              6 == this.field_Bb ||
              8 == this.field_Bb ||
              this.field_Bb == 10)) {
              var6 = 140;
              var7 = 224;
              if ((this.field_Bb + ClientStartupAndLoginServices.field_c) % 5 == 1) {
                var7 = 290;
                var6 = 120;
              }
              if (2 == (this.field_Bb + ClientStartupAndLoginServices.field_c) % 5) {
                var6 = 257;
                var7 = 282;
              }
              if ((ClientStartupAndLoginServices.field_c + this.field_Bb) % 5 == 3) {
                var7 = 380;
                var6 = 171;
              }
              if (4 == (this.field_Bb + ClientStartupAndLoginServices.field_c) % 5) {
                var6 = 407;
                var7 = 152;
              }
              SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.sin(AccountFormLabels.field_f)), 65280);
              if (DisplayMode.field_j >= -10 + var6 &&
                var6 + 10 > DisplayMode.field_j &&
                MouseWheelInput.field_b >= -10 + var7 &&
                10 + var7 > MouseWheelInput.field_b) {
                var10 = this.field_Bb;
                if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
                  var10 -= 2;
                }
                if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
                  var10 -= 7;
                }
                this.field_Eb = new String[2];
                if (3 == ConfirmedEmailAvailabilityValidator.field_q) {
                  var10 -= 10;
                }
                this.field_Eb[0] = InteractiveWidget.field_G;
                this.field_Eb[1] = var10 + " " + BattleIndicatorBuffer.field_f[14];
                if (0 != EquipmentInstance.field_f) {
                  this.field_db = true;
                  this.field_Db = true;
                  if (!this.field_Db) {
                    MusicPatch.playIndexedSoundEffectWithIntGuard(75, 31);
                  }
                  this.field_P = 11;
                }
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(Math.sin(AccountFormLabels.field_f) * -5.0 + 15.0), 65280);
              }
              if (this.field_Db &&
                this.field_db) {
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.cos(AccountFormLabels.field_f) * 5.0), 16777215);
                var9 = MembershipMenuHelpers.field_b[15];
              }
            }
            var10 = 8;
            if (this.field_Bb > 3) {
              var10 = 12;
            }
            var11 = 0;
            while (true) {
              if (12 > var11) {
                stackIn_537_0 = null;
                if (var15 == 0) {
                  if (stackIn_537_0 != this.field_nb[var11]) {
                    var10--;
                  }
                  var11++;
                  continue;
                }
              } else {
                if (!this.field_Db) {
                  if (0 >= this.field_Fb) {
                    if (var10 <= 0) {
                      ServiceLookupRequest.drawWrappedGameText(462, 13, 16777215, 264, MembershipMenuHelpers.field_b[18], (byte) 84, 621);
                      if (var15 != 0) {
                        ServiceLookupRequest.drawWrappedGameText(462, 13, 16777215, 264, MembershipMenuHelpers.field_b[17], (byte) 72, 621);
                        ServiceLookupRequest.drawWrappedGameText(462, 13, 16777215, 264, MembershipMenuHelpers.field_b[16], (byte) 62, 621);
                      }
                    } else {
                      ServiceLookupRequest.drawWrappedGameText(462, 13, 16777215, 264, MembershipMenuHelpers.field_b[17], (byte) 72, 621);
                      if (var15 != 0) {
                        ServiceLookupRequest.drawWrappedGameText(462, 13, 16777215, 264, MembershipMenuHelpers.field_b[16], (byte) 62, 621);
                      }
                    }
                  } else {
                    ServiceLookupRequest.drawWrappedGameText(462, 13, 16777215, 264, MembershipMenuHelpers.field_b[16], (byte) 62, 621);
                  }
                }
                var11 = 384;
                if (0 < var10) {
                  LoginCredentials.field_d[6].draw(452, var11);
                  if (var10 > 1) {
                    AccountRequestState.field_f.drawParagraph(var10 + MembershipMenuHelpers.field_b[19], 486, var11 + 1, 138, 30, 16777215, -1, 0, 1, 14);
                  }
                  if (var10 == 1) {
                    AccountRequestState.field_f.drawParagraph(var10 + MembershipMenuHelpers.field_b[20], 486, -19 + (var11 + 20), 138, 30, 16777215, -1, 0, 1, 14);
                  }
                  var11 -= 34;
                }
                if (this.field_Fb > 0) {
                  ClientStartupAndLoginServices.field_f[7].drawScaled(452, var11, -1 + LoginCredentials.field_d[6].field_r, -1 + LoginCredentials.field_d[6].field_t);
                  if (this.field_Fb > 1) {
                    AccountRequestState.field_f.drawParagraph(this.field_Fb + MembershipMenuHelpers.field_b[21], 486, -19 + (20 + var11), 138, 30, 16777215, -1, 0, 1, 14);
                  }
                  if (1 == this.field_Fb) {
                    AccountRequestState.field_f.drawParagraph(this.field_Fb + MembershipMenuHelpers.field_b[22], 486, -19 + (var11 + 20), 138, 30, 16777215, -1, 0, 1, 14);
                  }
                  var11 -= 34;
                }
                stackIn_537_0 = null;
              }
              break;
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (stackIn_537_0 != var8) {
              var10 = 0;
              while (var8.length > var10) {
                var7 = var8[var10][1];
                var6 = var8[var10][0];
                SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(5.0 * Math.sin(AccountFormLabels.field_f) + 15.0), 65280);
                stackIn_591_0 = ~DisplayMode.field_j;
                stackIn_591_1 = ~(var6 - 10);
                if (var15 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_591_0 <= stackIn_591_1 &&
                  DisplayMode.field_j < 10 + var6 &&
                  MouseWheelInput.field_b >= -10 + var7 &&
                  (10 + var7) > MouseWheelInput.field_b) {
                  this.setMissionNumberTooltip(7, 1);
                  if (EquipmentInstance.field_f != 0 && (null == this.field_wb ||
                    this.field_wb.field_l == 12 &&
                    !(DisplayMode.field_j < this.field_wb.field_k) &&
                    !(this.field_wb.field_t < DisplayMode.field_j) &&
                    !(this.field_wb.field_q > MouseWheelInput.field_b) &&
                    !(MouseWheelInput.field_b > this.field_wb.field_y))) {
                    this.field_Db = true;
                    this.field_db = false;
                    this.field_P = 1;
                    if (!this.field_Db) {
                      MusicPatch.playIndexedSoundEffectWithIntGuard(20, 31);
                    }
                  }
                  SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + Math.sin(AccountFormLabels.field_f) * -5.0), 65280);
                }
                if (this.field_Db &&
                  !this.field_db) {
                  SoftwareRasterizer.drawCircleOutline(var6, var7, (int)(15.0 + 5.0 * Math.cos(AccountFormLabels.field_f)), 16777215);
                  var9 = MembershipMenuHelpers.field_b[var8[var10][2]];
                }
                var10++;
              }
            }
            if ((decompiledFrameCompleted0) &&
              (decompiledFrameRemainder0 = (var9 != null))) {
              stackIn_591_0 = 16777215;
              stackIn_591_1 = 20;
            }
            if (decompiledFrameRemainder0) {
              LoginDialogAndParagraphLayout.drawPositionedParagraph(stackIn_591_0, stackIn_591_1, 284, 621, 13, 452, (String) (var9), 0);
            }
            SoftwareRasterizer.setClip(25, 89, 448, 412);
            var10 = HighscoreQuery.field_k + 16;
            if (25 < HighscoreQuery.field_k) {
              var10 = 66 - HighscoreQuery.field_k;
            }
            var11 = 25;
            do {
              if (var11 >= 448) {
                var11 = 89;
                break;
              }
              SoftwareRasterizer.drawVerticalLineAlpha(var11, 0, 480, 65280, var10);
              var11 += 18;
            } while (var15 == 0);
            do {
              if (var11 >= 412) {
                if (25 < DisplayMode.field_j &&
                  MouseWheelInput.field_b > 89 &&
                  DisplayMode.field_j < 448 &&
                  MouseWheelInput.field_b < 412) {
                  var11 = (DisplayMode.field_j - 25) % 18;
                  var12 = (MouseWheelInput.field_b - 89) % 18;
                  var13 = (DisplayMode.field_j + (-25 - var11)) / 18;
                  var14 = (-89 + (MouseWheelInput.field_b - var12)) / 18;
                  SoftwareRasterizer.drawLineAlpha(25 + var13 * 18, 0, 25 + var13 * 18, 480, 65280, -(255 * var11 / 18) + 255);
                  SoftwareRasterizer.drawLineAlpha((1 + var13) * 18 + 25, 0, 25 + 18 * var13 + 18, 480, 65280, 255 * var11 / 18);
                  SoftwareRasterizer.drawLineAlpha(0, 18 * var14 + 89, 640, 18 * var14 + 89, 65280, 255 - 255 * var12 / 18);
                  SoftwareRasterizer.drawLineAlpha(0, (var14 + 1) * 18 + 89, 640, 107 + 18 * var14, 65280, 255 * var12 / 18);
                  SoftwareRasterizer.resetClip();
                }
                SoftwareRasterizer.resetClip();
                break;
              }
              SoftwareRasterizer.drawHorizontalLineAlpha(0, var11, 640, 65280, var10);
              var11 += 18;
            } while (var15 == 0);
            DequeCursor.field_f.setAsRasterTarget(param0 ^ -7843);
          }
          this.drawMenuPanelFrame(0);
          this.drawMenuScanlineDistortion((byte) 109);
          ValidationStatusWidget.field_ab.drawOpaque(0, 0);
          SoftwareRasterizer.setClip(0, 425, 640, 480);
          EquipmentCatalog.field_e.drawOpaque(0, 0);
          SoftwareRasterizer.resetClip();
          var4 = 13;
          var5 = 441;
          var6 = 198;
          var7 = 26;
          if (var4 <= DisplayMode.field_j &&
            DisplayMode.field_j < (var6 + var4) &&
            var5 <= MouseWheelInput.field_b &&
            var7 + var5 > MouseWheelInput.field_b) {
            SoftwareRasterizer.fillRectangleAlpha(var4, var5, var6, var7, 16777215, 64);
          }
          var4 = 221;
          if (var4 <= DisplayMode.field_j &&
            DisplayMode.field_j < var4 + var6 &&
            MouseWheelInput.field_b >= var5 &&
            (var7 + var5) > MouseWheelInput.field_b) {
            SoftwareRasterizer.fillRectangleAlpha(var4, var5, var6, var7, 16777215, 64);
          }
          var4 = 429;
          if (this.field_Db) {
            if (DisplayMode.field_j < var4) {
              return;
            }
            if ((var6 + var4) <= DisplayMode.field_j) {
              return;
            }
            if (MouseWheelInput.field_b < var5) {
              return;
            }
            if (var7 + var5 <= MouseWheelInput.field_b) {
              return;
            }
            SoftwareRasterizer.fillRectangleAlpha(var4, var5, var6, var7, 16777215, 64);
            if (var15 == 0) {
              return;
            }
          }
          this.field_P = -1;
          SoftwareRasterizer.fillRectangleAlpha(var4, var5, var6, var7, 0, 128);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.R(" + param0 + ')');
        }
    }

    private final int readPackedBits(byte[] param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_16_0 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var6 = field_V;
        try {
          if (param2 != -1) {
            this.addRecruitmentAllowance((byte) -35);
          }
          var4_int = 0;
          var5 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (param1 <= 0))) {
            stackIn_16_0 = ~(param0[ViewportSizingController.field_t] & 1 << RandomAccessCacheFile.field_b);
            if (var6 == 0) {
              if (stackIn_16_0 < -1) {
                var4_int = var4_int | 1 << var5;
              }
              param1--;
              RandomAccessCacheFile.field_b = RandomAccessCacheFile.field_b + 1;
              var5++;
              if (8 > RandomAccessCacheFile.field_b) {
                continue;
              }
              RandomAccessCacheFile.field_b = 0;
              ViewportSizingController.field_t = ViewportSizingController.field_t + 1;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_16_0 = var4_int;
          }
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_20_0 = var4;
          stackIn_20_1 = new StringBuilder().append("Terraphoenix.JA(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final int readPackedThreeBitValue(byte[] param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_2_0 = 0;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 == 3) {
            stackIn_4_0 = this.readPackedBits(param0, 3, -1);
            return stackIn_4_0;
          }
          stackIn_2_0 = -117;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.KA(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void toggleFullscreen(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (ClientSharedState.field_b != null) {
            SquadMemberProfile.exitFullscreen((byte) 52);
            if (field_V != 0) {
              GameLoginFlow.tryEnterFullscreen(2, false);
            }
          } else {
            GameLoginFlow.tryEnterFullscreen(2, false);
          }
          if (param0 < 96) {
            this.field_ub = -38;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.MB(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(-68, "terraphoenix", 32);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.init()");
        }
    }

    private final void writePackedFlag(byte[] param0, int param1, byte param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.writePackedBits(param1, param0, 1, 121);
          if (param2 > -15) {
            this.loadAndInitializeGameResources(true, (byte) -43);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("Terraphoenix.TB(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final int readPackedFourBitValue(byte[] param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -56 / ((60 - param1) / 61);
          stackIn_1_0 = this.readPackedBits(param0, 4, -1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_5_0 = var3;
          stackIn_5_1 = new StringBuilder().append("Terraphoenix.HC(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void addRecruitmentAllowance(byte param0) {
        try {
          int var2_int = 18 % ((-17 - param0) / 47);
          this.field_Fb = this.field_Fb + this.field_M;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.OB(" + param0 + ')');
        }
    }

    private final void drawMenuPanelFrame(int param0) {
        try {
          ValidationStatusWidget.field_T.drawOpaque(-(SquadInventory.field_c >> 1) + 305, 77);
          SoftwareRasterizer.fillRectangleAlpha(-(SquadInventory.field_c >> 1) + 320, 77, SquadInventory.field_c, 362, param0, 192);
          ValidationStatusWidget.field_T.drawOpaque(320 + (SquadInventory.field_c >> 1), 77);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.BB(" + param0 + ')');
        }
    }

    private final void drawMissionBriefing(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Object var7 = null;
        Object var8 = null;
        int var9 = 0;
        int var10 = 0;
        WidgetNode var10_ref_g = null;
        int var11_int = 0;
        WidgetNode var11 = null;
        WidgetNode var12 = null;
        Sprite var13 = null;
        Sprite var14 = null;
        int var15 = 0;
        var15 = field_V;
        try {
          var2_int = 610;
          this.advanceMenuPanelTransition(param0, var2_int);
          this.drawCampaignBackdrop(true);
          GameAssetState.field_i = -1;
          var3 = ActionButtonStyle.field_x[0];
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var4 = 320;
            var5 = 240;
            this.field_U.drawScaled(0, 77, 640, 362);
            SoftwareRasterizer.fillRectangleAlpha(0, 77, 640, 362, 0, 160);
            this.drawMenuPanelGlow(-3407, var5, var4);
            var6 = 127;
            if (this.field_Bb == 13) {
              this.field_P = 10;
            }
            if (this.field_P != -1) {
              SoftwareRasterizer.drawRectangleOutline(444, 99, 170, 170, 0);
              SoftwareRasterizer.drawRectangleOutline(443, 98, 172, 172, 16777215);
              SoftwareRasterizer.drawRectangleOutline(442, 97, 174, 174, 0);
              this.field_ab[this.field_P].draw(445, 100);
            }
            var7 = null;
            var8 = null;
            var9 = 1 + this.field_Bb;
            if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
              var9 -= 3;
            }
            if (2 == ConfirmedEmailAvailabilityValidator.field_q) {
              var9 -= 8;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 3) {
              var9 -= 11;
            }
            if (this.field_X == null) {
              this.drawBriefingImageScan(true);
              return;
            }
            regionExit1: {
              if (this.field_db) {
                var8 = new int[]{4, 5};
                var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[14];
                var7 = new int[]{2};
                if (this.field_X.field_n == null) {
                  this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[5], -104);
                }
                AchievementUpdateRequest.field_p = 0;
              } else {
                var10 = this.field_Bb;
                if (var10 != 0 ||
                  var15 != 0) {
                  if (var10 == 1) {
                    var8 = new int[]{13, 14, 9};
                    var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[1];
                    var7 = new int[]{11, 12};
                    if (null == this.field_X.field_n) {
                      this.field_X.addUniqueBattleMessage(0, ActionButtonStyle.field_x[15], -51);
                      this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[16], -7);
                      this.field_X.addUniqueBattleMessage(2, ActionButtonStyle.field_x[10], -97);
                    }
                    AchievementUpdateRequest.field_p = 0;
                    break regionExit1;
                  }
                  if (var10 == 2 &&
                    var15 == 0) {
                    var8 = new int[]{20, 21};
                    var7 = new int[]{17, 18, 19};
                    var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[2];
                    if (null == this.field_X.field_n) {
                      this.field_X.addUniqueBattleMessage(0, ActionButtonStyle.field_x[22], -36);
                      this.field_X.addUniqueBattleMessage(2, ActionButtonStyle.field_x[10], -48);
                    }
                    AchievementUpdateRequest.field_p = 0;
                    SoftwareRasterizer.resetClip();
                    break regionExit1;
                  }
                  if (var10 == 3) {
                    var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[3];
                    if (this.field_ub != 1) {
                      var7 = new int[]{28, 29, 30};
                      if (this.field_X.field_n == null) {
                        this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[27], -94);
                        this.field_X.addUniqueBattleMessage(2, ActionButtonStyle.field_x[10], -68);
                      }
                      var8 = new int[]{20, 26, 9};
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                    } else {
                      var7 = new int[]{23, 24, 25};
                      var8 = new int[]{20, 26, 9};
                      if (null == this.field_X.field_n) {
                        this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[27], -116);
                        this.field_X.addUniqueBattleMessage(2, ActionButtonStyle.field_x[10], -13);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                    }
                    break regionExit1;
                  }
                  if (var10 == 4) {
                    var7 = new int[]{32, 33, 34, 35};
                    var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[4];
                    var8 = new int[]{36, 37};
                    if (1 == this.field_ub) {
                      ((int[]) (var7))[0] = 31;
                    }
                    if (this.field_X.field_n == null) {
                      this.field_X.addUniqueBattleMessage(0, ActionButtonStyle.field_x[38], -41);
                      this.field_X.addUniqueBattleMessage(8, ActionButtonStyle.field_x[39], -97);
                    }
                    AchievementUpdateRequest.field_p = 0;
                    SoftwareRasterizer.resetClip();
                    break regionExit1;
                  }
                  if (var10 == 5 &&
                    var15 == 0) {
                    var8 = new int[]{43};
                    var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[5];
                    var7 = new int[]{41, 42};
                    if (1 == this.field_ub) {
                      ((int[]) (var7))[0] = 40;
                    }
                    if (null == this.field_X.field_n) {
                      this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[44], -9);
                    }
                    AchievementUpdateRequest.field_p = 0;
                    SoftwareRasterizer.resetClip();
                    break regionExit1;
                  }
                  if (var10 == 6 &&
                    var15 == 0) {
                    var7 = new int[]{45, 46, 47};
                    var8 = new int[]{36, 37};
                    var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[6];
                    if (this.field_X.field_n == null) {
                      this.field_X.addUniqueBattleMessage(0, ActionButtonStyle.field_x[38], -4);
                      this.field_X.addUniqueBattleMessage(8, ActionButtonStyle.field_x[39], -114);
                    }
                    AchievementUpdateRequest.field_p = 0;
                    SoftwareRasterizer.resetClip();
                    break regionExit1;
                  }
                  switch (var10) {
                    case 7:
                      var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[7];
                      var8 = new int[]{43};
                      var7 = new int[]{48, 49};
                      if (null == this.field_X.field_n) {
                        this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[44], -93);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                      break regionExit1;
                    case 8:
                      if (this.field_vb == 1) {
                        var8 = new int[]{53, 54};
                        var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[8];
                        var7 = new int[]{50, 51, 52};
                        if (null == this.field_X.field_n) {
                          this.field_X.addUniqueBattleMessage(3, ActionButtonStyle.field_x[55], -77);
                        }
                        AchievementUpdateRequest.field_p = 0;
                        SoftwareRasterizer.resetClip();
                      }
                      if (2 != this.field_vb) {
                        break regionExit1;
                      }
                      var7 = new int[]{56, 57, 58};
                      var8 = new int[]{36, 59, 60, 61};
                      var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[9];
                      if (null == this.field_X.field_n) {
                        this.field_X.addUniqueBattleMessage(3, ActionButtonStyle.field_x[62], -100);
                        this.field_X.addUniqueBattleMessage(8, ActionButtonStyle.field_x[39], -23);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                      break regionExit1;
                    case 9:
                      var7 = new int[]{63, 64};
                      var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[10];
                      var8 = new int[]{65};
                      if (null == this.field_X.field_n) {
                        this.field_X.addUniqueBattleMessage(1, ActionButtonStyle.field_x[44], -76);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                      break regionExit1;
                    case 10:
                      if (this.field_vb == 2) {
                        var7 = new int[]{66, 51, 52};
                        var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[8];
                        var8 = new int[]{53, 54};
                        if (null == this.field_X.field_n) {
                          this.field_X.addUniqueBattleMessage(3, ActionButtonStyle.field_x[55], -105);
                        }
                        AchievementUpdateRequest.field_p = 0;
                        SoftwareRasterizer.resetClip();
                      }
                      if (1 != this.field_vb) {
                        break regionExit1;
                      }
                      var8 = new int[]{36, 59, 50};
                      var7 = new int[]{67, 57, 58};
                      var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[9];
                      if (this.field_X.field_n == null) {
                        this.field_X.addUniqueBattleMessage(3, ActionButtonStyle.field_x[51], -38);
                        this.field_X.addUniqueBattleMessage(8, ActionButtonStyle.field_x[39], -95);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                      break regionExit1;
                    case 11:
                      var7 = new int[]{68, 69, 70};
                      var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[11];
                      var8 = new int[]{71, 72};
                      if (null == this.field_X.field_n) {
                        this.field_X.addUniqueBattleMessage(5, ActionButtonStyle.field_x[73], -4);
                        this.field_X.addUniqueBattleMessage(5, ActionButtonStyle.field_x[74], -18);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                      break regionExit1;
                    case 12:
                      var7 = new int[]{75};
                      var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[12];
                      var8 = new int[]{76};
                      if (null == this.field_X.field_n) {
                        this.field_X.addUniqueBattleMessage(6, ActionButtonStyle.field_x[77], -125);
                      }
                      AchievementUpdateRequest.field_p = 0;
                      SoftwareRasterizer.resetClip();
                      break regionExit1;
                    default:
                      break regionExit1;
                    case 13:
                      if (var15 == 0) {
                        var8 = new int[]{80, 81};
                        var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[13];
                        var7 = new int[]{78};
                        if (this.field_X.field_n == null) {
                          this.field_X.addUniqueBattleMessage(7, ActionButtonStyle.field_x[79], -37);
                        }
                        AchievementUpdateRequest.field_p = 0;
                        SoftwareRasterizer.resetClip();
                        break regionExit1;
                      }
                      break;
                  }
                }
                var3 = ModalDialog.field_L + var9 + BattleIndicatorBuffer.field_f[0];
                var8 = new int[]{8, 9};
                var7 = new int[]{6, 7};
                if (this.field_X.field_n == null) {
                  this.field_X.addUniqueBattleMessage(2, ActionButtonStyle.field_x[10], -61);
                }
                AchievementUpdateRequest.field_p = 0;
              }
            }
            boolean decompiledFrameCompleted0 = true;
            if (null != var8) {
              var10 = 340 - (1 + java.lang.reflect.Array.getLength(var8)) * 13 - 22;
              if (-22 + var10 - 96 != EditableTextField.field_V) {
                this.field_F = null;
                EditableTextField.field_V = -22 + (var10 - 96);
                BattleProjectile.field_h = 0;
              }
              var10 = var10 + 13 * ServiceLookupRequest.drawWrappedGameText(45, 13, 16777215, var10, ActionButtonStyle.field_x[3], (byte) 62, 420);
              var10 += 8;
              var11_int = 0;
              while (!(var11_int >= java.lang.reflect.Array.getLength(var8))) {
                var10 = var10 + 13 * ServiceLookupRequest.drawWrappedGameText(50, 13, 16777215, var10, ActionButtonStyle.field_x[((int[]) (var8))[var11_int]], (byte) 114, 415);
                var11_int++;
                if (var15 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
            }
            if ((decompiledFrameCompleted0) &&
              (var7 != null)) {
              var6 = 114;
              IntHashTable.field_a = var6;
              SoftwareRasterizer.setClip(0, 96, 640, EditableTextField.field_V + 96);
              var10 = 0;
              do {
                if (!(var10 < java.lang.reflect.Array.getLength(var7))) {
                  var6 = IntHashTable.field_a;
                  SoftwareRasterizer.setClip(0, 94, 640, 96);
                  break;
                }
                var6 = var6 + ServiceLookupRequest.drawWrappedGameText(45, 13, 16777088, -BattleProjectile.field_h + var6, "   " + ActionButtonStyle.field_x[((int[]) (var7))[var10]], (byte) 83, 420) * 13;
                var6 += 8;
                var10++;
              } while (var15 == 0);
              var10 = 0;
              do {
                if (!(var10 < java.lang.reflect.Array.getLength(var7))) {
                  var6 = IntHashTable.field_a;
                  SoftwareRasterizer.setClip(0, EditableTextField.field_V + 96, 640, 96 + EditableTextField.field_V + 2);
                  break;
                }
                var6 = var6 + ServiceLookupRequest.drawWrappedGameText(45, 13, 8355648, -BattleProjectile.field_h + var6, "   " + ActionButtonStyle.field_x[((int[]) (var7))[var10]], (byte) 86, 420) * 13;
                var6 += 8;
                var10++;
              } while (var15 == 0);
              var10 = 0;
              do {
                if (!(var10 < java.lang.reflect.Array.getLength(var7))) {
                  SoftwareRasterizer.resetClip();
                  break;
                }
                var6 = var6 + 13 * ServiceLookupRequest.drawWrappedGameText(45, 13, 8355648, -BattleProjectile.field_h + var6, "   " + ActionButtonStyle.field_x[((int[]) (var7))[var10]], (byte) 121, 420);
                var6 += 8;
                var10++;
              } while (var15 == 0);
              IntHashTable.field_a = var6 + (-IntHashTable.field_a - 8);
            }
            boolean decompiledFrameRemainder1 = true;
            if ((this.field_F != null ||
              !(EditableTextField.field_V < IntHashTable.field_a)) &&
              (decompiledFrameRemainder1 = !(IntHashTable.field_a > EditableTextField.field_V))) {
              this.field_F = null;
              decompiledFrameRemainder1 = (var15 != 0);
            }
            if (decompiledFrameRemainder1) {
              BattleProjectile.field_h = 0;
              var10_ref_g = new WidgetNode(0L, (WidgetNode) null);
              var10_ref_g.field_X = SingleChildWidgetContainer.field_G;
              var11 = new WidgetNode(0L, (WidgetNode) null);
              var11.field_X = StartupFrameRenderer.field_b;
              var12 = new WidgetNode(0L, (WidgetNode) null);
              var12.field_eb = LoginDialogAndParagraphLayout.field_e;
              var12.field_X = SingleChildWidgetContainer.field_G;
              var12.field_V = LoginDialogAndParagraphLayout.field_e;
              var13 = StartupFrameRenderer.field_b[4];
              var14 = LoginDialogAndParagraphLayout.field_e[4];
              this.field_F = new VerticalScrollbar(0L, var10_ref_g, var13, var14, var11, var12);
              this.field_F.setScrollbarBoundsAndRange(96, BattleProjectile.field_h, 11, IntHashTable.field_a, -689, 420, EditableTextField.field_V, EditableTextField.field_V);
            }
            if (null != this.field_F) {
              this.field_F.layoutScrollbarTrack((byte) -99, EditableTextField.field_V, BattleProjectile.field_h, IntHashTable.field_a);
              this.field_F.drawWidgetTree((byte) -36, false);
            }
            boolean decompiledFrameRemainder0 = true;
            if (this.field_Bb == 0 &&
              (Archive.field_a != 1 ||
              (DisplayMode.field_i & 512) > 0) ||
              this.field_Bb == 13) {
              SoftwareRasterizer.fillRectangleAlpha(224, 340, 192, 50, 0, 128);
              var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
              if (25 > HighscoreQuery.field_k) {
                var10 = 16776960;
              }
              if (DisplayMode.field_j >= 224 &&
                DisplayMode.field_j <= 416 &&
                MouseWheelInput.field_b >= 340 &&
                MouseWheelInput.field_b <= 390) {
                var10 = 16777215;
              }
              FrameTimer.field_f.drawParagraph(LoginPrefillAndInputSupport.field_c, 224, 340, 192, 50, var10, 0, 1, 1, FrameTimer.field_f.field_s);
              SoftwareRasterizer.drawRectangleOutline(223, 339, 194, 52, 0);
              SoftwareRasterizer.drawRectangleOutline(225, 341, 190, 48, 0);
              SoftwareRasterizer.drawRectangleOutline(224, 340, 192, 50, var10);
              decompiledFrameRemainder0 = (var15 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (this.field_Bb == 0) {
                SoftwareRasterizer.fillRectangleAlpha(64, 340, 192, 50, 0, 128);
                var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                if (64 <= DisplayMode.field_j &&
                  DisplayMode.field_j <= 256 &&
                  MouseWheelInput.field_b >= 340 &&
                  MouseWheelInput.field_b <= 390) {
                  var10 = 16777215;
                }
                FrameTimer.field_f.drawParagraph(WidgetNode.field_qb, 64, 340, 192, 50, var10, 0, 1, 1, FrameTimer.field_f.field_s);
                SoftwareRasterizer.drawRectangleOutline(63, 339, 194, 52, 0);
                SoftwareRasterizer.drawRectangleOutline(65, 341, 190, 48, 0);
                SoftwareRasterizer.drawRectangleOutline(64, 340, 192, 50, var10);
                SoftwareRasterizer.fillRectangleAlpha(384, 340, 192, 50, 0, 128);
                if (16777215 != var10) {
                  var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                  if (!(HighscoreQuery.field_k >= 25)) {
                    var10 = 16776960;
                    if (var15 != 0) {
                      var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                    }
                  }
                } else {
                  var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                }
                if (DisplayMode.field_j >= 384 &&
                  576 >= DisplayMode.field_j &&
                  MouseWheelInput.field_b >= 340 &&
                  390 >= MouseWheelInput.field_b) {
                  var10 = 16777215;
                }
                AccountRequestState.field_f.drawParagraph(MeshMaterial.field_f, 352, 280, 256, 50, 7829367 | var10, -1, 1, 1, AccountRequestState.field_f.field_s);
                FrameTimer.field_f.drawParagraph(LoginPrefillAndInputSupport.field_c, 384, 340, 192, 50, var10, 0, 1, 1, FrameTimer.field_f.field_s);
                SoftwareRasterizer.drawRectangleOutline(383, 339, 194, 52, 0);
                SoftwareRasterizer.drawRectangleOutline(385, 341, 190, 48, 0);
                SoftwareRasterizer.drawRectangleOutline(384, 340, 192, 50, var10);
                decompiledFrameRemainder0 = (var15 != 0);
              }
              if (decompiledFrameRemainder0) {
                SoftwareRasterizer.fillRectangleAlpha(64, 340, 192, 50, 0, 128);
                var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                if (64 <= DisplayMode.field_j &&
                  DisplayMode.field_j <= 256 &&
                  MouseWheelInput.field_b >= 340 &&
                  390 >= MouseWheelInput.field_b) {
                  var10 = 16777215;
                }
                FrameTimer.field_f.drawParagraph(AchievementNotification.field_m, 64, 340, 192, 50, var10, 0, 1, 1, FrameTimer.field_f.field_s);
                SoftwareRasterizer.drawRectangleOutline(63, 339, 194, 52, 0);
                SoftwareRasterizer.drawRectangleOutline(65, 341, 190, 48, 0);
                SoftwareRasterizer.drawRectangleOutline(64, 340, 192, 50, var10);
                SoftwareRasterizer.fillRectangleAlpha(384, 340, 192, 50, 0, 128);
                if (var10 != 16777215) {
                  var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                  if (!(HighscoreQuery.field_k >= 25)) {
                    var10 = 16776960;
                    if (var15 != 0) {
                      var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                    }
                  }
                } else {
                  var10 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                }
                if (384 <= DisplayMode.field_j &&
                  576 >= DisplayMode.field_j &&
                  MouseWheelInput.field_b >= 340 &&
                  MouseWheelInput.field_b <= 390) {
                  var10 = 16777215;
                }
                FrameTimer.field_f.drawParagraph(LoginPrefillAndInputSupport.field_c, 384, 340, 192, 50, var10, 0, 1, 1, FrameTimer.field_f.field_s);
                SoftwareRasterizer.drawRectangleOutline(383, 339, 194, 52, 0);
                SoftwareRasterizer.drawRectangleOutline(385, 341, 190, 48, 0);
                SoftwareRasterizer.drawRectangleOutline(384, 340, 192, 50, var10);
              }
            }
            FrameTimer.field_f.drawCentred(var3, 320, 468, 13881286, 0);
            DequeCursor.field_f.setAsRasterTarget(0);
          }
          this.drawMenuPanelFrame(0);
          HighscoreAndMembershipAssets.field_e.drawOpaque(0, 439);
          this.drawMenuScanlineDistortion((byte) 96);
          ArmorSelection.field_e.drawOpaque(0, 0);
          SoftwareRasterizer.setClip(0, 0, 158, 480);
          FrameTimer.field_e.drawOpaque(0, 439);
          SoftwareRasterizer.setClip(158, 0, 482, 480);
          HighscoreAndMembershipAssets.field_e.draw(0, 439);
          SoftwareRasterizer.setClip(482, 0, 640, 480);
          FrameTimer.field_e.drawOpaque(0, 439);
          SoftwareRasterizer.resetClip();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.WB(" + param0 + ')');
        }
    }

    private final void setMissionVariantTooltip(String param0, int param1, byte param2) {
        RuntimeException runtimeException = null;
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = this.field_Bb;
          if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
            var4_int -= 2;
          }
          if (2 == ConfirmedEmailAvailabilityValidator.field_q) {
            var4_int -= 7;
          }
          if (3 == ConfirmedEmailAvailabilityValidator.field_q) {
            var4_int -= 10;
          }
          this.field_Eb = new String[2];
          this.field_Eb[0] = InteractiveWidget.field_G;
          var5 = 113 / ((param2 - 31) / 34);
          this.field_Eb[1] = var4_int + param0 + " " + BattleIndicatorBuffer.field_f[param1];
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_17_0 = runtimeException;
          stackIn_17_1 = new StringBuilder().append("Terraphoenix.DB(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    private final byte[] encodeCampaignProgress(byte param0) {
        byte[] stackIn_10_0 = null;
        boolean stackIn_57_0 = false;
        byte[] stackIn_73_1 = null;
        int stackIn_74_2 = 0;
        int stackIn_77_0 = 0;
        byte[] stackIn_94_1 = null;
        int stackIn_95_2 = 0;
        byte[] stackIn_101_1 = null;
        int stackIn_102_2 = 0;
        byte[] stackIn_105_1 = null;
        int stackIn_106_2 = 0;
        byte[] stackIn_109_1 = null;
        int stackIn_110_2 = 0;
        byte[] stackIn_111_0 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_56_0;
        byte[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var3Lifetime1;
        var4 = field_V;
        try {
          ViewportSizingController.field_t = 0;
          var2 = new byte[123];
          RandomAccessCacheFile.field_b = 0;
          this.writePackedFourBitValue(this.field_pb, -128, var2);
          this.writePackedFourBitValue(this.field_Bb, -127, var2);
          LoginDialogAndParagraphLayout.field_a[2].field_e = true;
          EquipmentCatalog.field_c[1].field_q = true;
          if (3 <= this.field_Bb) {
            EquipmentCatalog.field_c[2].field_q = false;
          }
          if (this.field_Bb >= 7) {
            LoginDialogAndParagraphLayout.field_a[1].field_e = false;
          }
          if (param0 > -16) {
            stackIn_10_0 = (byte[]) null;
            return stackIn_10_0;
          }
          this.writePackedFlag(var2, 0, (byte) -47);
          var3 = 0;
          boolean decompiledNaturalLoopExit2 = false;
          while (!(decompiledNaturalLoopExit2 = (12 <= var3))) {
            if (var4 == 0) {
              if (null == this.field_nb[var3]) {
                this.writePackedFlag(var2, 0, (byte) -47);
              } else {
                this.writePackedFlag(var2, 1, (byte) -121);
                this.writePackedSevenBitValue(var2, -85, this.field_nb[var3].field_t - 25);
                this.writePackedSixBitValue(this.field_nb[var3].field_w - 40, var2, 16419);
                this.writePackedSevenBitValue(var2, -68, this.field_nb[var3].field_v);
                this.writePackedSevenBitValue(var2, -57, -25 + this.field_nb[var3].field_B);
                this.writePackedEightBitValue(var2, 16777215, this.field_nb[var3].field_e);
                this.writePackedTwoBitValue(var2, 640, this.field_nb[var3].field_h);
                this.writePackedEightBitValue(var2, 16777215, this.field_nb[var3].field_g);
                this.writePackedSevenBitValue(var2, -115, this.field_nb[var3].field_f);
                if (this.field_nb[var3].field_b != null) {
                  this.writePackedValue(this.field_nb[var3].field_b.field_g, var2, 5);
                } else {
                  this.writePackedValue(19, var2, 5);
                }
                if (this.field_nb[var3].field_A != null) {
                  this.writePackedValue(this.field_nb[var3].field_A.field_g, var2, 5);
                } else {
                  this.writePackedValue(19, var2, 5);
                }
                if (this.field_nb[var3].field_i != null) {
                  if (this.field_nb[var3].field_i.field_g == 5) {
                    this.writePackedTwoBitValue(var2, 640, 1);
                  } else if (this.field_nb[var3].field_i.field_g == 11) {
                    this.writePackedTwoBitValue(var2, 640, 2);
                  } else {
                    System.out.println("OMGHSH!!! HAXXXX");
                  }
                  this.writePackedFieldOfWidth(3, -1 + this.field_nb[var3].field_i.field_d, var2);
                } else {
                  this.writePackedTwoBitValue(var2, 640, 0);
                }
                this.writePackedTwoBitValue(var2, 640, this.field_nb[var3].field_m.field_f);
              }
              var3++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit2) {
            var3 = 0;
          }
          boolean decompiledNaturalLoopExit1 = false;
          while (!(decompiledNaturalLoopExit1 = (!(var3 < this.field_I.field_a.length)))) {
            stackOut_56_0 = EquipmentCatalog.field_c[var3].field_f;
            stackIn_77_0 = stackOut_56_0 ? 1 : 0;
            stackIn_57_0 = stackOut_56_0;
            if (var4 == 0) {
              if (!stackIn_57_0) {
                if (EquipmentCatalog.field_c[var3].field_q) {
                  this.writePackedFourBitValue(this.field_I.field_a[var3], -128, var2);
                }
              } else {
                stackIn_73_1 = var2;
                if (!EquipmentCatalog.field_c[var3].field_t) {
                  stackIn_74_2 = 0;
                } else {
                  stackIn_74_2 = 1;
                }
                this.writePackedFlag(stackIn_73_1, stackIn_74_2, (byte) -62);
                this.writePackedFourBitValue(this.field_I.field_a[var3], -127, var2);
              }
              var3++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit1) {
            stackIn_77_0 = 0;
          }
          var3Lifetime1 = stackIn_77_0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(this.field_I.field_d.length > var3Lifetime1)))) {
            if (var4 == 0) {
              if (1 == var3Lifetime1) {
                this.writePackedFourBitValue(this.field_I.field_d[var3Lifetime1], -127, var2);
              } else {
                if (var3Lifetime1 > 1) {
                  stackIn_94_1 = var2;
                  if (!LoginDialogAndParagraphLayout.field_a[var3Lifetime1].field_l) {
                    stackIn_95_2 = 0;
                  } else {
                    stackIn_95_2 = 1;
                  }
                  this.writePackedFlag(stackIn_94_1, stackIn_95_2, (byte) -46);
                  this.writePackedFourBitValue(this.field_I.field_d[var3Lifetime1], -127, var2);
                }
              }
              var3Lifetime1++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            this.writePackedTwoBitValue(var2, 640, Archive.field_a);
            this.writePackedBits(CampaignScoreState.field_e, var2, 20, 126);
            this.writePackedFourBitValue(ClientStartupAndLoginServices.field_c, -127, var2);
            this.writePackedFourBitValue(this.field_Fb, -127, var2);
            this.writePackedTwoBitValue(var2, 640, this.field_ub);
            this.writePackedTwoBitValue(var2, 640, this.field_vb);
          }
          stackIn_101_1 = var2;
          if (this.field_jb > 0) {
            stackIn_102_2 = 1;
          } else {
            stackIn_102_2 = 0;
          }
          this.writePackedFlag(stackIn_101_1, stackIn_102_2, (byte) -83);
          stackIn_105_1 = var2;
          if (!this.field_fb) {
            stackIn_106_2 = 0;
          } else {
            stackIn_106_2 = 1;
          }
          this.writePackedFlag(stackIn_105_1, stackIn_106_2, (byte) -47);
          stackIn_109_1 = var2;
          if (!this.field_ob) {
            stackIn_110_2 = 0;
          } else {
            stackIn_110_2 = 1;
          }
          this.writePackedFlag(stackIn_109_1, stackIn_110_2, (byte) -96);
          stackIn_111_0 = var2;
          return stackIn_111_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2_ref), "Terraphoenix.AB(" + param0 + ')');
        }
    }

    private final void handleOptionsMenuInput(byte param0) {
        int stackIn_31_0 = 0;
        int stackIn_52_0 = 0;
        int stackIn_95_0 = 0;
        BattleState stackIn_154_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = field_V;
        try {
          var2_int = -1;
          var3 = 0;
          if (DiskArchiveRequest.field_I == 1) {
            var2_int = this.field_xb;
          }
          var4 = 0;
          while (true) {
            if (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
              if (KeyboardState.field_c == 84) {
                var2_int = this.field_xb;
                var3 = 0;
              }
              if (97 == KeyboardState.field_c) {
                var3 = 1;
                var2_int = this.field_xb;
              }
              if (96 == KeyboardState.field_c) {
                var2_int = this.field_xb;
                var3 = -1;
              }
              if (KeyboardState.field_c == 98) {
                var4 = -1;
              }
              if (KeyboardState.field_c == 99) {
                var4 = 1;
              }
              if (KeyboardState.field_c != 13) {
                continue;
              }
              stackIn_31_0 = 10;
              if (var8 == 0) {
                if (stackIn_31_0 <= ProxyAuthenticationRequiredException.field_g) {
                  continue;
                }
                ProxyAuthenticationRequiredException.field_g = 20;
                ClientScreenState.field_i = TutorialText.field_c;
                return;
              }
              break;
            }
            stackIn_31_0 = 0;
            break;
          }
          var5 = stackIn_31_0;
          var6 = -10 % ((74 - param0) / 43);
          if (~var2_int == ~var5) {
            ClientScreenState.field_i = TutorialText.field_c;
            ProxyAuthenticationRequiredException.field_g = 20;
            return;
          }
          var5++;
          if (EquipmentInstance.field_f != 0 &&
            this.field_xb == var5) {
            var2_int = this.field_xb;
          }
          if (var5 == var2_int) {
            if (0 == var3) {
              if ((320 + 100 * SectorCacheStore.field_e / 128 + 8) >= DisplayMode.field_j) {
                stackIn_52_0 = (DisplayMode.field_j < (320 + SectorCacheStore.field_e * 100 / 128 - 8)) ? -1 : 0;
              } else {
                stackIn_52_0 = 1;
              }
              var3 = stackIn_52_0;
            }
            if (var3 == -1) {
              SectorCacheStore.field_e = SectorCacheStore.field_e - 16;
            }
            if (1 == var3) {
              SectorCacheStore.field_e = SectorCacheStore.field_e + 16;
            }
            if (SectorCacheStore.field_e < 0) {
              SectorCacheStore.field_e = 0;
            }
            if (128 < SectorCacheStore.field_e) {
              SectorCacheStore.field_e = 128;
            }
            if (0 >= ClientNoticeSelectionState.field_g) {
              MusicPatch.playIndexedSoundEffectWithIntGuard(34, 70);
              ClientNoticeSelectionState.field_g = 25;
            }
          }
          var5++;
          if (ClientNoticeSelectionState.field_g > 0) {
            ClientNoticeSelectionState.field_g = ClientNoticeSelectionState.field_g - 1;
          }
          if (0 != EquipmentInstance.field_f &&
            this.field_xb == var5) {
            var2_int = this.field_xb;
          }
          if (~var2_int == ~var5) {
            if (var3 == 0) {
              if ((8 + AccountCreationResultPanel.field_sb * 100 / 128 + 320) < DisplayMode.field_j) {
                stackIn_95_0 = 1;
              } else {
                stackIn_95_0 = ((100 * AccountCreationResultPanel.field_sb / 128 + 320 - 8) > DisplayMode.field_j) ? -1 : 0;
              }
              var3 = stackIn_95_0;
            }
            if (var3 == -1) {
              AccountCreationResultPanel.field_sb = AccountCreationResultPanel.field_sb - 16;
            }
            if (var3 == 1) {
              AccountCreationResultPanel.field_sb = AccountCreationResultPanel.field_sb + 16;
            }
            if (AccountCreationResultPanel.field_sb < 0) {
              AccountCreationResultPanel.field_sb = 0;
            }
            if (AccountCreationResultPanel.field_sb > 128) {
              AccountCreationResultPanel.field_sb = 128;
            }
            CampaignSaveResponseAndMusic.field_b.setMasterVolume(AccountCreationResultPanel.field_sb * 2, -119);
          }
          var5++;
          if (IntegerRecordRequest.field_o > 0) {
            if (var2_int == var5) {
              this.toggleFullscreen(115);
            }
            var5++;
          }
          if (~var2_int == ~var5) {
            ReflectionCheckRequest.field_h = false;
            TextLayout.field_b = true;
            CheckboxWidgetRenderer.field_o = 0;
            ProxyAuthenticationRequiredException.field_g = 20;
          }
          boolean decompiledFrameRemainder0 = true;
          var5++;
          if (var5 == var2_int) {
            if (TutorialText.field_c != 6) {
              this.field_xb = -1;
              if (7 == ClientScreenState.field_i) {
                EquipmentInstance.field_e = EquipmentInstance.field_e + 1;
                ArchiveIndex.field_e = ArchiveIndex.field_e + (-CampaignScoreState.field_e + AsyncUrlDownload.field_a);
                EquipmentInstance.field_e = EquipmentInstance.field_e + this.field_X.field_H;
                CampaignScoreState.field_e = CampaignScoreState.field_e + this.field_X.field_H;
              }
              ProxyAuthenticationRequiredException.field_g = 20;
              ClientScreenState.field_i = 10;
              if (CampaignScoreState.field_e == 0) {
                ClientScreenState.field_i = 0;
              }
              if (TutorialText.field_a > 0) {
                ClientScreenState.field_i = 11;
              }
              this.openHighscoreSubmission(false, CampaignScoreState.field_e);
              DraggableWidgetContainer.selectMissionMusicTrack(false, 0);
              this.field_wb = null;
              this.field_zb = null;
              this.field_N = null;
              this.field_X = null;
              decompiledFrameRemainder0 = (var8 != 0);
            }
            if (decompiledFrameRemainder0) {
              var7 = 0;
              while (true) {
                if (var7 < 12) {
                  stackIn_154_0 = this.field_X;
                  if (var8 == 0) {
                    if (stackIn_154_0.units[var7] != null &&
                      null != this.field_X.units[var7].field_Z) {
                      this.field_X.units[var7].field_P = 0;
                    }
                    var7++;
                    continue;
                  }
                } else {
                  stackIn_154_0 = this.field_X;
                }
                break;
              }
              ((BattleState) (Object) stackIn_154_0).finalizeMissionResult(70, this);
            }
          }
          var5++;
          if (var4 == -1 &&
            -1 == this.field_xb) {
            this.field_xb = 0;
          }
          this.field_xb = this.field_xb + var4;
          if (this.field_xb < 0 &&
            0 != var4) {
            this.field_xb = this.field_xb + var5;
          }
          if ((var5 - 1) < this.field_xb) {
            this.field_xb = this.field_xb - var5;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.RB(" + param0 + ')');
        }
    }

    final void renderClientFrame(byte param0) {
        int stackIn_50_0 = 0;
        int stackIn_51_1 = 0;
        int stackIn_184_0;
        int stackIn_184_1;
        BinaryBitmapFont stackIn_184_2;
        StringBuilder stackIn_184_3;
        boolean stackIn_185_4 = false;
        int stackIn_188_5;
        boolean stackIn_189_6 = false;
        BinaryBitmapFont stackIn_193_0 = null;
        boolean stackIn_193_1 = false;
        boolean stackIn_194_2 = false;
        boolean stackIn_198_3 = false;
        BinaryBitmapFont stackIn_202_0 = null;
        boolean stackIn_203_1 = false;
        boolean stackIn_207_2 = false;
        int stackIn_519_0 = 0;
        int stackIn_519_1 = 0;
        int stackIn_551_0 = 0;
        int stackIn_552_1 = 0;
        boolean stackIn_571_0 = false;
        RuntimeException decompiledCaughtException = null;
        java.awt.Canvas var2 = null;
        RuntimeException var2_ref = null;
        int var3_int = 0;
        Runtime var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        String var6_ref_String = null;
        int var7 = 0;
        BinaryBitmapFont var7_ref_ud = null;
        String var7_ref_String = null;
        Runtime var8_ref_Runtime = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var5Lifetime2;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var4Lifetime4;
        int var4Lifetime5;
        int var5Lifetime3;
        int var5Lifetime4;
        int var6Lifetime3;
        int var7Lifetime2;
        int var5Lifetime1Lifetime1;
        var10 = field_V;
        try {
          var2 = QuickChatPhrase.getActiveGameCanvas(param0 + 160);
          if (NodeHashTableIterator.isIntroOrAccountScreenActive(-127)) {
            StartupFrameRenderer.drawStartupFrame(var2, ClientStartupAndLoginServices.useFullscreenStartupPresentation((byte) -128), (byte) 80);
            return;
          }
          if (!HighscorePlayerEntry.field_h) {
            EditableTextField.drawLoadingFrame(param0 ^ 13053, var2);
            return;
          }
          if (GuestPlayConfirmationForm.field_K != null) {
            EditableTextField.drawLoadingFrame(-12966, var2);
            return;
          }
          if (EditableTextField.field_M != null) {
            EditableTextField.drawLoadingFrame(-12966, var2);
            return;
          }
          SoftwareRasterizer.clearRaster();
          if (this.field_Cb != null) {
            SoftwareRasterizer.fillRectangle(0, 0, 640, 480, 16777215);
            this.field_Cb.drawLevelEditor((byte) -107);
            this.drawAchievementNotification(false);
            AccountNameAvailabilityValidator.drawRasterToCanvas(0, var2, 0, (byte) 116);
            return;
          }
          if (Archive.field_a == 2) {
            if ((16711680 & ArmourAssetsAndSpriteOutlines.field_s) < 16711680) {
              ArmourAssetsAndSpriteOutlines.field_s = ArmourAssetsAndSpriteOutlines.field_s + 65536;
            }
            if (!((ArmourAssetsAndSpriteOutlines.field_s & 65280) <= 0)) {
              ArmourAssetsAndSpriteOutlines.field_s = ArmourAssetsAndSpriteOutlines.field_s - 256;
              if (var10 != 0) {
                if ((ArmourAssetsAndSpriteOutlines.field_s & 16711680) > 0) {
                  ArmourAssetsAndSpriteOutlines.field_s = ArmourAssetsAndSpriteOutlines.field_s - 65536;
                }
                if (65280 > (65280 & ArmourAssetsAndSpriteOutlines.field_s)) {
                  ArmourAssetsAndSpriteOutlines.field_s = ArmourAssetsAndSpriteOutlines.field_s + 256;
                }
              }
            }
          } else {
            if ((ArmourAssetsAndSpriteOutlines.field_s & 16711680) > 0) {
              ArmourAssetsAndSpriteOutlines.field_s = ArmourAssetsAndSpriteOutlines.field_s - 65536;
            }
            if (65280 > (65280 & ArmourAssetsAndSpriteOutlines.field_s)) {
              ArmourAssetsAndSpriteOutlines.field_s = ArmourAssetsAndSpriteOutlines.field_s + 256;
            }
          }
          if (TextLayout.field_b) {
            stackIn_50_0 = 1;
            if (ReflectionCheckRequest.field_h) {
              stackIn_51_1 = 0;
            } else {
              stackIn_51_1 = 1;
            }
            if (stackIn_50_0 == stackIn_51_1) {
              var3_int = 610;
              this.advanceMenuPanelTransition(true, var3_int);
              if (null == TextFieldValidator.field_k) {
                this.drawCampaignBackdrop(true);
                if (var10 != 0) {
                  TextFieldValidator.field_k.drawOpaque(0, 0);
                }
              } else {
                TextFieldValidator.field_k.drawOpaque(0, 0);
              }
              HighscoreAndMembershipAssets.field_e.drawOpaque(0, 439);
              GameAssetState.field_i = -1;
              if (10 > ProxyAuthenticationRequiredException.field_g) {
                TextHotspotBounds.field_m.bindAsRenderTarget();
                SoftwareRasterizer.clearRaster();
                var4 = 320;
                var5 = 240;
                this.drawMenuPanelGlow(-3407, var5, var4);
                MeshMaterial.refreshSelectedClientPane(-28186);
                DequeCursor.field_f.setAsRasterTarget(0);
              }
              this.drawMenuPanelFrame(0);
              this.drawMenuScanlineDistortion((byte) 125);
              StartupMeshRenderer.field_g.drawOpaque(0, 0);
              HighscoreAndMembershipAssets.field_e.draw(0, 439);
              var6 = 29;
              var5Lifetime3 = 446;
              var4Lifetime4 = 484;
              var7 = 29;
              if (var4Lifetime4 <= DisplayMode.field_j &&
                var5Lifetime3 <= MouseWheelInput.field_b &&
                (var4Lifetime4 + var6) >= DisplayMode.field_j &&
                MouseWheelInput.field_b <= (var7 + var5Lifetime3)) {
                SoftwareRasterizer.fillRectangleAlpha(var4Lifetime4, var5Lifetime3, var6, var7, 16777215, 128);
              }
              if (ArchiveRequest.field_B[7].field_d) {
                var6Lifetime3 = 29;
                var5Lifetime4 = 447;
                var7Lifetime2 = 29;
                var4Lifetime5 = 127;
                if (DisplayMode.field_j >= var4Lifetime5 &&
                  MouseWheelInput.field_b >= var5Lifetime4 &&
                  DisplayMode.field_j <= var4Lifetime5 + var6Lifetime3 &&
                  (var7Lifetime2 + var5Lifetime4) >= MouseWheelInput.field_b) {
                  SoftwareRasterizer.fillRectangleAlpha(var4Lifetime5, var5Lifetime4, var6Lifetime3, var7Lifetime2, 16777215, 128);
                }
                var6Lifetime3 = 101;
                var5Lifetime4 = 446;
                var4Lifetime5 = 531;
                var7Lifetime2 = 29;
                if (var4Lifetime5 <= DisplayMode.field_j &&
                  var5Lifetime4 <= MouseWheelInput.field_b &&
                  DisplayMode.field_j <= var6Lifetime3 + var4Lifetime5 &&
                  (var7Lifetime2 + var5Lifetime4) >= MouseWheelInput.field_b) {
                  SoftwareRasterizer.fillRectangleAlpha(var4Lifetime5, var5Lifetime4, var6Lifetime3, var7Lifetime2, 16777215, 128);
                }
              }
              AccountNameAvailabilityValidator.drawRasterToCanvas(0, var2, 0, (byte) 125);
              if (AccountFormLabels.field_e >= 2) {
                var8_ref_Runtime = Runtime.getRuntime();
                var9 = (int)(var8_ref_Runtime.totalMemory() - var8_ref_Runtime.freeMemory()) >> 20;
                FrameTimer.field_f.drawString(UiWidget.field_k + "fps, " + var9 + "MiB", 20, 20, 16777215, 0);
                if (this.field_ob) {
                  AccountRequestState.field_f.drawString("NO RECRUITING", 20, 50, 16777215, 0);
                }
                if (this.field_fb) {
                  AccountRequestState.field_f.drawString("NO RESEARCHED ITEMS", 20, 80, 16777215, 0);
                }
              }
              this.drawAchievementNotification(false);
              return;
            }
          }
          boolean decompiledFrameRemainder12 = true;
          boolean decompiledFrameRemainder2 = true;
          boolean decompiledFrameRemainder11 = true;
          boolean decompiledFrameRemainder10 = true;
          boolean decompiledFrameRemainder9 = true;
          boolean decompiledFrameRemainder8 = true;
          boolean decompiledFrameRemainder7 = true;
          boolean decompiledFrameRemainder6 = true;
          boolean decompiledFrameRemainder5 = true;
          boolean decompiledFrameRemainder4 = true;
          boolean decompiledFrameRemainder3 = true;
          boolean decompiledFrameRemainder1 = true;
          var5Lifetime1 = ClientScreenState.field_i;
          if ((var5Lifetime1 != 14) &&
            (decompiledFrameRemainder1 = (var5Lifetime1 != 13 ||
            var10 != 0)) &&
            (decompiledFrameRemainder3 = (12 != var5Lifetime1)) &&
            (decompiledFrameRemainder4 = (var5Lifetime1 != 0 ||
            var10 != 0)) &&
            (decompiledFrameRemainder5 = (1 != var5Lifetime1))) {
            decompiledFrameRemainder12 = (var5Lifetime1 != 4 ||
              var10 != 0);
            if (((decompiledFrameRemainder12) &&
              (decompiledFrameRemainder12 = (var5Lifetime1 != 3 ||
              var10 != 0))) &&
              (decompiledFrameRemainder6 = (var5Lifetime1 != 2 ||
              var10 != 0)) &&
              (decompiledFrameRemainder7 = (var5Lifetime1 != 5 ||
              var10 != 0)) &&
              (decompiledFrameRemainder8 = (var5Lifetime1 != 6)) &&
              (decompiledFrameRemainder9 = (var5Lifetime1 != 7 ||
              var10 != 0)) &&
              (decompiledFrameRemainder10 = (var5Lifetime1 != 8)) &&
              (decompiledFrameRemainder11 = (var5Lifetime1 != 10 ||
              var10 != 0)) &&
              (decompiledFrameRemainder12 = (11 == var5Lifetime1))) {
              decompiledFrameRemainder2 = (var10 != 0);
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2) &&
            (decompiledFrameRemainder1)) {
            this.drawCampaignBackdrop(true);
            var3_intLifetime1 = 320;
            this.advanceMenuPanelTransition(true, var3_intLifetime1);
            GameAssetState.field_i = -1;
            if (ProxyAuthenticationRequiredException.field_g < 10) {
              TextHotspotBounds.field_m.bindAsRenderTarget();
              SoftwareRasterizer.clearRaster();
              var5Lifetime1 = 320;
              var6Lifetime1 = 240;
              this.drawMenuPanelGlow(param0 ^ 3350, var6Lifetime1, var5Lifetime1);
              var7_ref_ud = AccountRequestState.field_f;
              var8 = 100;
              var9Lifetime1 = 12;
              stackIn_184_0 = var8;
              stackIn_184_1 = 14;
              stackIn_184_2 = var7_ref_ud;
              stackIn_184_3 = new StringBuilder().append(FullscreenNoticeType.field_a).append("<br><br>");
              stackIn_185_4 = (CampaignScoreState.field_e != 0);
              stackIn_188_5 = 119;
              stackIn_189_6 = (0 != TutorialText.field_a);
              var8 = stackIn_184_0 + stackIn_184_1 * ((BinaryBitmapFont) (Object) stackIn_184_2).drawParagraph(((StringBuilder) (Object) stackIn_184_3).append(QuickChatPhraseRepository.getSaveResultsLoginPromptWithIntGuard(stackIn_185_4, stackIn_188_5, stackIn_189_6, false)).toString(), 330 - var3_intLifetime1 / 2, var8, var3_intLifetime1 - 10, 128, 16777215, 0, 1, 0, 14);
              var8 += 24;
              if (!this.drawTextMenuButtonAndTestPointer(false, 224, (byte) -44, var8, FullscreenFocusCanvas.field_c)) {
              }
              var8 += 80;
              stackIn_193_0 = var7_ref_ud;
              stackIn_193_1 = false;
              stackIn_194_2 = (CampaignScoreState.field_e != 0);
              stackIn_198_3 = (TutorialText.field_a != 0);
              ((BinaryBitmapFont) (Object) stackIn_193_0).drawCentred(MessageKeys.getDiscardResultsSuffix(stackIn_193_1, stackIn_194_2, stackIn_198_3, 2), 320, var8, 16777215, 0);
              var8 += 24;
              if (this.drawTextMenuButtonAndTestPointer(false, 224, (byte) -44, var8, AccountCreationAndTokenLogin.field_b)) {
              }
              var8 += 80;
              stackIn_202_0 = var7_ref_ud;
              stackIn_203_1 = (0 != TutorialText.field_a);
              stackIn_207_2 = (0 != CampaignScoreState.field_e);
              ((BinaryBitmapFont) (Object) stackIn_202_0).drawCentred(AppletAndClientServices.getDiscardConfirmationText(stackIn_203_1, stackIn_207_2, (byte) -76, false), 320, var8 - (-(var9Lifetime1 * 5) - 64), 65535, -1);
              DequeCursor.field_f.setAsRasterTarget(param0 ^ -89);
            }
            this.drawMenuPanelFrame(0);
            this.drawMenuScanlineDistortion((byte) 111);
            TutorialText.field_e.drawOpaque(0, 0);
            FrameTimer.field_e.drawOpaque(0, 439);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder3) &&
            (decompiledFrameRemainder2)) {
            ValidationStatusWidget.drawMembershipBenefitsPanel(param0 ^ -28507);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder4) &&
            (decompiledFrameRemainder2)) {
            this.drawOptionsMenu((byte) -86);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder5) &&
            (decompiledFrameRemainder2)) {
            this.drawMainMenu(param0 + 90);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder6) &&
            (decompiledFrameRemainder2)) {
            this.drawMissionSelectionScreen(param0 - 7754);
            this.drawOptionsButton((byte) -62);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder7) &&
            (decompiledFrameRemainder2)) {
            this.drawMissionBriefing(true);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder8) &&
            (decompiledFrameRemainder2)) {
            this.drawCasualtyReport(-117);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder9) &&
            (decompiledFrameRemainder2)) {
            this.field_X.drawBattleView(true, false);
            if (this.field_X.field_J) {
              BufferedSocket.hitTestBattleButton(70, (byte) -108, 7, 7, true, 28);
              BufferedSocket.hitTestBattleButton(70, (byte) -103, 7, 85, true, 28);
              BufferedSocket.hitTestBattleButton(100, (byte) -70, 7, 533, true, 28);
            }
            this.field_Eb = null;
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder10) &&
            (decompiledFrameRemainder2)) {
            this.drawMissionScoreSummary(0);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder11) &&
            (decompiledFrameRemainder2)) {
            var4Lifetime1 = AccountIdentifier.field_c;
            if (0 == ConfirmedEmailAvailabilityValidator.field_q) {
              var4Lifetime1 += 8;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
              var4Lifetime1 += 13;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 2) {
              var4Lifetime1 += 17;
            }
            if (3 == ConfirmedEmailAvailabilityValidator.field_q) {
              var4Lifetime1 += 19;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 4) {
              var4Lifetime1 += 4;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == -1) {
              var4Lifetime1 = 0;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == -2) {
              var4Lifetime1 = 1;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == -3) {
              var4Lifetime1 = 2;
            }
            if (-4 == ConfirmedEmailAvailabilityValidator.field_q) {
              var4Lifetime1 = 3;
            }
            CampaignDataRequest.field_q[var4Lifetime1].drawOpaque(0, 0);
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              1 == AccountIdentifier.field_c &&
              this.field_ib < 256) {
              CampaignDataRequest.field_q[var4Lifetime1 - 1].drawWithOpacity(0, 0, 256 - this.field_ib);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              1 == AccountIdentifier.field_c &&
              this.field_mb > 468) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, -3744 + this.field_mb * 8);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              AccountIdentifier.field_c == 2 &&
              this.field_ib < 32) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, -(this.field_ib * 8) + 256);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              AccountIdentifier.field_c == 2 &&
              468 < this.field_mb) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, (-468 + this.field_mb) * 8);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              AccountIdentifier.field_c == 3 &&
              32 > this.field_ib) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, -(8 * this.field_ib) + 256);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              AccountIdentifier.field_c == 3 &&
              372 < this.field_mb) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16777215, -744 + 2 * this.field_mb);
            }
            if (0 == ConfirmedEmailAvailabilityValidator.field_q &&
              AccountIdentifier.field_c == 4 &&
              32 > this.field_ib) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16777215, 256 - this.field_ib * 8);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 0 &&
              AccountIdentifier.field_c == 4 &&
              this.field_mb > 468) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, this.field_mb * 8 - 3744);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q >= 1 &&
              ConfirmedEmailAvailabilityValidator.field_q < 4 &&
              this.field_ib < 32) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, -(this.field_ib * 8) + 256);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q >= 1 &&
              4 > ConfirmedEmailAvailabilityValidator.field_q &&
              this.field_mb > 468) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, this.field_mb * 8 - 3744);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 4 &&
              AccountIdentifier.field_c == 1 &&
              this.field_ib < 256) {
              CampaignDataRequest.field_q[var4Lifetime1 - 1].drawWithOpacity(0, 0, 256 - this.field_ib);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 4 &&
              AccountIdentifier.field_c == 2 &&
              this.field_ib < 256) {
              CampaignDataRequest.field_q[var4Lifetime1 - 1].drawWithOpacity(0, 0, -this.field_ib + 256);
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 4 &&
              AccountIdentifier.field_c >= 3 &&
              this.field_ib < 32) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, -(8 * this.field_ib) + 256);
            }
            if (4 == ConfirmedEmailAvailabilityValidator.field_q &&
              AccountIdentifier.field_c >= 2 &&
              468 < this.field_mb) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 8 * this.field_mb - 3744);
            }
            PcmResampler.field_g.drawOpaque(0, 480 - PcmResampler.field_g.field_t);
            if (this.field_bb != null) {
              var5Lifetime1Lifetime1 = 16776960;
              var6_ref_String = this.field_bb.substring(0, this.field_cb);
              var7_ref_String = this.field_bb.substring(this.field_cb);
              var8Lifetime1 = 484;
              if (this.field_S != null) {
                var8Lifetime1 = 475;
              }
              SoftwareRasterizer.setClip(9, 415, 512, 472);
              AccountRequestState.field_f.drawParagraph(var6_ref_String + "<trans=0>" + var7_ref_String, 17, -ByteArrayPoolSupport.field_a + 420, 12 + var8Lifetime1, 480, var5Lifetime1Lifetime1, 0, 3, 0, 16);
              SoftwareRasterizer.resetClip();
              if (this.field_S != null) {
                SoftwareRasterizer.drawHorizontalLineAlpha(9, 415, 512, 0, 192);
                SoftwareRasterizer.drawHorizontalLineAlpha(9, 416, 512, 0, 128);
                SoftwareRasterizer.drawHorizontalLineAlpha(9, 416, 512, 0, 64);
                SoftwareRasterizer.drawHorizontalLineAlpha(9, 470, 512, 0, 64);
                SoftwareRasterizer.drawHorizontalLineAlpha(9, 471, 512, 0, 128);
                SoftwareRasterizer.drawHorizontalLineAlpha(9, 472, 512, 0, 192);
                this.field_S.layoutScrollbarTrack((byte) 74, ProxyAuthenticationRequiredException.field_f, ByteArrayPoolSupport.field_a, PcmPlayerPump.field_h);
                this.field_S.drawWidgetTree((byte) -36, false);
              }
            }
            boolean decompiledFrameRemainder0 = true;
            if (ConfirmedEmailAvailabilityValidator.field_q == 1 &&
              IntegerRecordRequest.field_o <= 0 &&
              this.field_cb > 20) {
              if ((!(this.field_cb < this.field_bb.length()) ||
                this.field_cb % 4 >= 2) &&
                this.field_cb <= 30) {
                FrameTimer.field_f.drawCentred(MouseWheelInput.field_c, 320, 128, 0, -1);
                FrameTimer.field_f.drawCentred(Integer.toString(CampaignScoreState.field_e), 320, 152, 0, -1);
                decompiledFrameRemainder0 = (var10 != 0);
              }
              if (decompiledFrameRemainder0) {
                FrameTimer.field_f.drawCentred(MouseWheelInput.field_c, 320, 128, 16776960, -1);
                FrameTimer.field_f.drawCentred(Integer.toString(CampaignScoreState.field_e), 320, 152, 16776960, -1);
                decompiledFrameRemainder0 = (var10 != 0);
              }
            }
            if ((decompiledFrameRemainder0) && (ConfirmedEmailAvailabilityValidator.field_q == 4 &&
              3 <= AccountIdentifier.field_c &&
              this.field_cb > 20)) {
              if ((!(this.field_cb < this.field_bb.length()) ||
                this.field_cb % 4 >= 2) &&
                30 >= this.field_cb) {
                FrameTimer.field_f.drawCentred(MouseWheelInput.field_c, 320, 128, 0, -1);
                FrameTimer.field_f.drawCentred(Integer.toString(CampaignScoreState.field_e), 320, 152, 0, -1);
                if (!(Archive.field_a >= 2)) {
                  FrameTimer.field_f.drawCentred(AccountServiceResult.field_f, 320, 200, 0, -1);
                  if (var10 != 0) {
                    FrameTimer.field_f.drawCentred(MouseWheelInput.field_c, 320, 128, 16776960, -1);
                    FrameTimer.field_f.drawCentred(Integer.toString(CampaignScoreState.field_e), 320, 152, 16776960, -1);
                    if (2 > Archive.field_a) {
                      FrameTimer.field_f.drawCentred(AccountServiceResult.field_f, 320, 200, 16776960, -1);
                    }
                  }
                }
              } else {
                FrameTimer.field_f.drawCentred(MouseWheelInput.field_c, 320, 128, 16776960, -1);
                FrameTimer.field_f.drawCentred(Integer.toString(CampaignScoreState.field_e), 320, 152, 16776960, -1);
                if (2 > Archive.field_a) {
                  FrameTimer.field_f.drawCentred(AccountServiceResult.field_f, 320, 200, 16776960, -1);
                }
              }
            }
            TutorialText.field_e.drawOpaque(0, 0);
            if (DisplayMode.field_j >= 532 &&
              488 - PcmResampler.field_g.field_t <= MouseWheelInput.field_b &&
              632 > DisplayMode.field_j &&
              MouseWheelInput.field_b < 516 - PcmResampler.field_g.field_t) {
              SoftwareRasterizer.fillRectangleAlpha(532, 488 - PcmResampler.field_g.field_t, 100, 28, 16777215, 128);
            }
            decompiledFrameRemainder12 = !(DisplayMode.field_j < 532);
            if ((decompiledFrameRemainder12) &&
              (decompiledFrameRemainder12 = !(520 - PcmResampler.field_g.field_t > MouseWheelInput.field_b)) &&
              (decompiledFrameRemainder12 = !(632 <= DisplayMode.field_j)) &&
              (decompiledFrameRemainder12 = !((548 - PcmResampler.field_g.field_t) <= MouseWheelInput.field_b))) {
              SoftwareRasterizer.fillRectangleAlpha(532, 520 - PcmResampler.field_g.field_t, 100, 28, 16777215, 128);
              decompiledFrameRemainder12 = (var10 != 0);
            }
          }
          if ((decompiledFrameRemainder12) &&
            (decompiledFrameRemainder2)) {
            this.drawHighscoresScreen(16776960);
            decompiledFrameRemainder12 = (var10 != 0);
          }
          if (decompiledFrameRemainder12) {
            this.drawAchievementsScreen(125);
          }
          if (this.field_N != null &&
            12 != ClientScreenState.field_i) {
            this.field_N.drawSquadEquipmentScreen(-101, this);
          }
          if (null != this.field_zb &&
            ClientScreenState.field_i != 12) {
            this.field_zb.drawResearchScreen(-3250, this);
          }
          boolean decompiledFrameCompleted0 = true;
          if (null != this.field_Eb &&
            !TextLayout.field_b) {
            var3_intLifetime2 = 0;
            var4Lifetime2 = 4;
            var5Lifetime2 = 0;
            while (true) {
              if (this.field_Eb.length > var5Lifetime2) {
                var4Lifetime2 += 12;
                stackIn_519_0 = ~var3_intLifetime2;
                stackIn_519_1 = ~AccountRequestState.field_f.stringWidth(this.field_Eb[var5Lifetime2]);
                if (var10 == 0) {
                  if (stackIn_519_0 > stackIn_519_1) {
                    var3_intLifetime2 = AccountRequestState.field_f.stringWidth(this.field_Eb[var5Lifetime2]);
                  }
                  var5Lifetime2++;
                  continue;
                }
              } else {
                var3_intLifetime2 += 2;
                var5Lifetime2 = DisplayMode.field_j;
                stackIn_519_0 = MouseWheelInput.field_b;
                stackIn_519_1 = var4Lifetime2;
              }
              break;
            }
            var6Lifetime2 = stackIn_519_0 - stackIn_519_1;
            if (ClientScreenState.field_i == 6) {
              if (this.field_Bb != 0 ||
                !(MouseWheelInput.field_b >= 365)) {
                var5Lifetime2 = 640;
              }
              var6Lifetime2 = 365 - var4Lifetime2 - 14;
            }
            if (var5Lifetime2 < 1 + var3_intLifetime2 / 2) {
              var5Lifetime2 = 1 + var3_intLifetime2 / 2;
            }
            if (var6Lifetime2 < 0) {
              var6Lifetime2 = 0;
            }
            if (480 - var4Lifetime2 < var6Lifetime2) {
              var6Lifetime2 = 480 - var4Lifetime2;
            }
            if ((639 - var3_intLifetime2 / 2) < var5Lifetime2) {
              var5Lifetime2 = 640 - var3_intLifetime2 / 2 - 1;
            }
            SoftwareRasterizer.fillRectangleAlpha(-1 - var3_intLifetime2 / 2 + var5Lifetime2, var6Lifetime2, var3_intLifetime2 + 2, var4Lifetime2, 0, 128);
            SoftwareRasterizer.drawRectangleOutlineAlpha(var5Lifetime2 - var3_intLifetime2 / 2 - 1, var6Lifetime2, 2 + var3_intLifetime2, var4Lifetime2, 16777215, 128);
            var6Lifetime2 += 2;
            var7Lifetime1 = 0;
            while (this.field_Eb.length > var7Lifetime1) {
              var6Lifetime2 += 12;
              AccountRequestState.field_f.drawCentred(this.field_Eb[var7Lifetime1], var5Lifetime2, -2 + var6Lifetime2, 16777215, -1);
              var7Lifetime1++;
              if (var10 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              this.field_Eb = null;
            }
          }
          if (TextLayout.field_b) {
            stackIn_551_0 = 1;
            if (ReflectionCheckRequest.field_h) {
              stackIn_552_1 = 0;
            } else {
              stackIn_552_1 = 1;
            }
            if (stackIn_551_0 != stackIn_552_1) {
              ClientOverlayPaneRenderer.drawClientOverlayPane(75);
            }
          }
          if (null != this.field_wb &&
            12 != ClientScreenState.field_i) {
            this.field_wb.drawTutorialPanel((byte) -100);
          }
          this.drawAchievementNotification(false);
          if (!ValidatedTextField.isClientNoticeVisible(param0 ^ -44)) {
            if (LoginReconnectState.refreshReconnectDeadlineAndCheckLoginStage(0)) {
              stackIn_571_0 = (null != ClientSharedState.field_b);
              PcmPlayerPump.drawAccountDialogOverlay(stackIn_571_0, -1260);
              if (var10 != 0) {
                SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
                SoftwareRasterizer.fillRectangle(320 - (LevelEditor.getSharedPanelWidth(-1) / 2 + 12), 240 - PanelAndSpriteSupport.getSharedPanelHeight(param0 ^ 45) / 2 - 12, LevelEditor.getSharedPanelWidth(param0 ^ 88) + 24, PanelAndSpriteSupport.getSharedPanelHeight(40) + 24, 0);
                SquadMemberProfile.drawSharedPanelFrame(-6513);
              }
            }
          } else {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
            SoftwareRasterizer.fillRectangle(320 - (LevelEditor.getSharedPanelWidth(-1) / 2 + 12), 240 - PanelAndSpriteSupport.getSharedPanelHeight(param0 ^ 45) / 2 - 12, LevelEditor.getSharedPanelWidth(param0 ^ 88) + 24, PanelAndSpriteSupport.getSharedPanelHeight(40) + 24, 0);
            SquadMemberProfile.drawSharedPanelFrame(-6513);
          }
          if (AccountFormLabels.field_e >= 2) {
            var3 = Runtime.getRuntime();
            var4Lifetime3 = (int)(var3.totalMemory() - var3.freeMemory()) >> 20;
            FrameTimer.field_f.drawString(UiWidget.field_k + "fps, " + var4Lifetime3 + "MiB", 20, 20, 16777215, 0);
            if (this.field_ob) {
              AccountRequestState.field_f.drawString("NO RECRUITING", 20, 50, 16777215, 0);
            }
            if (this.field_fb) {
              AccountRequestState.field_f.drawString("NO RESEARCHED ITEMS", 20, 80, 16777215, 0);
            }
            if (this.field_E) {
              AccountRequestState.field_f.drawString("GRENADES", 20, 100, 16777215, 0);
            }
            if (this.field_H) {
              AccountRequestState.field_f.drawString("PISTOLS", 20, 120, 16777215, 0);
            }
            if (this.field_Ab) {
              AccountRequestState.field_f.drawString("LAUNCHERS", 20, 140, 16777215, 0);
            }
          }
          AccountNameAvailabilityValidator.drawRasterToCanvas(0, var2, 0, (byte) 125);
          if (param0 != -89) {
            this.field_S = (VerticalScrollbar) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2_ref), "Terraphoenix.B(" + param0 + ')');
        }
    }

    private final int readPackedSixBitValue(boolean param0, byte[] param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            this.writePackedFlag((byte[]) null, 83, (byte) -33);
          }
          stackIn_4_0 = this.readPackedBits(param1, 6, -1);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("Terraphoenix.V(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    private final void loadMenuAndBattleSprites(int param0) {
        int incrementValue$22 = 0;
        int incrementValue$23 = 0;
        int incrementValue$24 = 0;
        int incrementValue$25 = 0;
        int incrementValue$26 = 0;
        int incrementValue$27 = 0;
        int incrementValue$28 = 0;
        int incrementValue$29 = 0;
        int incrementValue$30 = 0;
        int incrementValue$31 = 0;
        int incrementValue$32 = 0;
        int incrementValue$33 = 0;
        int incrementValue$34 = 0;
        int incrementValue$35 = 0;
        int incrementValue$36 = 0;
        int incrementValue$37 = 0;
        int incrementValue$38 = 0;
        int incrementValue$39 = 0;
        int incrementValue$40 = 0;
        int incrementValue$41 = 0;
        int incrementValue$42 = 0;
        int incrementValue$43 = 0;
        RuntimeException runtimeException = null;
        Sprite[] var2 = null;
        IndexedSprite[] var3 = null;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        int var4Lifetime1;
        var5 = field_V;
        try {
          AccountRequestState.field_f = ByteArrayPoolSupport.loadGameBitmapFontByName((byte) 94, AccountErrorAndNoticeLayout.field_b, "", GameAssetState.field_a, "b12");
          FrameTimer.field_f = ByteArrayPoolSupport.loadGameBitmapFontByName((byte) 94, AccountErrorAndNoticeLayout.field_b, "", GameAssetState.field_a, "b24");
          var2 = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "screenshots", "member_benefits");
          if (IntegerRecordRequest.field_o <= 0) {
            NanoFrameTimer.setMembershipInterfaceArchives(112, ByteStorage.field_d, TextFieldValidator.field_i);
            ArmourAssetsAndSpriteOutlines.setMembershipPanelArtworkAndText(IntrusiveNodeHashTable.loadNamedSprite("mbfg", "member_benefits", GameAssetState.field_a, -1), (byte) 27, RandomAccessCacheFile.field_c);
            ArmorSelection.setMembershipLogoSprite(TutorialText.field_e, 40);
            GameArchiveAndMembershipSupport.configureMembershipNoticeFrame(0, 0, 16777215, IntrusiveNodeHashTable.loadNamedSprite("mbpb", "member_benefits", GameAssetState.field_a, -1), FrameTimer.field_f, 135, 0, 0, false, 135, 1500);
            QuickChatMenu.setMembershipSlideshowSprites(true, var2);
            MembershipOfferParameters.readMembershipOfferParameters(22957, ChatMessage.field_e, 0, -1, 16777215, (java.applet.Applet) (this));
          }
          TextFieldValidator.field_i = null;
          MembershipMenuHelpers.configureMenuAnimationProgress(50, 100);
          var3 = new IndexedSprite[1];
          var3[0] = CampaignSaveQueue.loadNamedIndexedSprite("sightingpic", (byte) -36, "", GameAssetState.field_a);
          AccountRequestState.field_f.setInlineSprites(var3, (int[]) null);
          ArchiveLoadProgress.field_f = IntrusiveNodeHashTable.loadNamedSprite("options", "", GameAssetState.field_a, -1);
          IntrusiveNodeHashTable.loadNamedSprite("help", "", GameAssetState.field_a, -1);
          RasterStateSnapshot.field_j = IntrusiveNodeHashTable.loadNamedSprite("next", "", GameAssetState.field_a, param0 + 2019);
          DiskCacheWorker.field_e = IntrusiveNodeHashTable.loadNamedSprite("prev", "", GameAssetState.field_a, -1);
          CampaignDataRequest.field_q = new IndexedSprite[22];
          var4 = 0;
          incrementValue$22 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$22] = CampaignSaveQueue.loadNamedIndexedSprite("deathact1", (byte) -36, "", GameAssetState.field_a);
          incrementValue$23 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$23] = CampaignSaveQueue.loadNamedIndexedSprite("deathact2", (byte) -36, "", GameAssetState.field_a);
          incrementValue$24 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$24] = CampaignSaveQueue.loadNamedIndexedSprite("deathact3", (byte) -36, "", GameAssetState.field_a);
          incrementValue$25 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$25] = CampaignSaveQueue.loadNamedIndexedSprite("deathact4", (byte) -36, "", GameAssetState.field_a);
          incrementValue$26 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$26] = CampaignSaveQueue.loadNamedIndexedSprite("finale_1", (byte) -36, "", GameAssetState.field_a);
          incrementValue$27 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$27] = CampaignSaveQueue.loadNamedIndexedSprite("finale_2", (byte) -36, "", GameAssetState.field_a);
          incrementValue$28 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$28] = CampaignSaveQueue.loadNamedIndexedSprite("finale_3", (byte) -36, "", GameAssetState.field_a);
          incrementValue$29 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$29] = CampaignSaveQueue.loadNamedIndexedSprite("victory", (byte) -36, "", GameAssetState.field_a);
          incrementValue$30 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$30] = CampaignSaveQueue.loadNamedIndexedSprite("intro1", (byte) -36, "", GameAssetState.field_a);
          incrementValue$31 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$31] = CampaignSaveQueue.loadNamedIndexedSprite("intro2", (byte) -36, "", GameAssetState.field_a);
          incrementValue$32 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$32] = CampaignSaveQueue.loadNamedIndexedSprite("intro3", (byte) -36, "", GameAssetState.field_a);
          incrementValue$33 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$33] = CampaignSaveQueue.loadNamedIndexedSprite("intro4", (byte) -36, "", GameAssetState.field_a);
          incrementValue$34 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$34] = CampaignSaveQueue.loadNamedIndexedSprite("intro5", (byte) -36, "", GameAssetState.field_a);
          incrementValue$35 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$35] = CampaignSaveQueue.loadNamedIndexedSprite("act2start1", (byte) -36, "", GameAssetState.field_a);
          incrementValue$36 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$36] = CampaignSaveQueue.loadNamedIndexedSprite("act2start2", (byte) -36, "", GameAssetState.field_a);
          incrementValue$37 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$37] = CampaignSaveQueue.loadNamedIndexedSprite("act2start3", (byte) -36, "", GameAssetState.field_a);
          incrementValue$38 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$38] = CampaignSaveQueue.loadNamedIndexedSprite("act2start4", (byte) -36, "", GameAssetState.field_a);
          incrementValue$39 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$39] = CampaignSaveQueue.loadNamedIndexedSprite("act3start1", (byte) -36, "", GameAssetState.field_a);
          incrementValue$40 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$40] = CampaignSaveQueue.loadNamedIndexedSprite("act3start2", (byte) -36, "", GameAssetState.field_a);
          incrementValue$41 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$41] = CampaignSaveQueue.loadNamedIndexedSprite("act4start1", (byte) -36, "", GameAssetState.field_a);
          incrementValue$42 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$42] = CampaignSaveQueue.loadNamedIndexedSprite("act4start2", (byte) -36, "", GameAssetState.field_a);
          incrementValue$43 = var4;
          var4++;
          CampaignDataRequest.field_q[incrementValue$43] = CampaignSaveQueue.loadNamedIndexedSprite("act4start3", (byte) -36, "", GameAssetState.field_a);
          HighscoreAndMembershipAssets.field_e = IntrusiveNodeHashTable.loadNamedSprite("instructionbbar", "menu_graphics", GameAssetState.field_a, -1);
          FrameTimer.field_e = IntrusiveNodeHashTable.loadNamedSprite("interfacebbar", "menu_graphics", GameAssetState.field_a, param0 ^ 2019);
          ValidationStatusWidget.field_T = IntrusiveNodeHashTable.loadNamedSprite("interfacevbar", "menu_graphics", GameAssetState.field_a, -1);
          SectorCacheStore.field_b = IntrusiveNodeHashTable.loadNamedSprite("ingametop", "", GameAssetState.field_a, -1);
          TooltipTheme.field_c = IntrusiveNodeHashTable.loadNamedSprite("unachieved", "basic", ByteStorage.field_d, param0 + 2019);
          ByteStorage.field_b = IntrusiveNodeHashTable.loadNamedSprite("locked", "basic", ByteStorage.field_d, param0 + 2019);
          IsaacCipher.field_k = IntrusiveNodeHashTable.loadNamedSprite("orbcoin", "basic", ByteStorage.field_d, param0 ^ 2019);
          ByteStorage.field_d = null;
          this.field_ab = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "icon_missions", "");
          this.field_U = CampaignSaveQueue.loadNamedIndexedSprite("icon_briefing", (byte) -36, "", GameAssetState.field_a);
          this.field_T = CampaignSaveQueue.loadNamedIndexedSprite("icon_loss", (byte) -36, "", GameAssetState.field_a);
          this.field_sb = CampaignSaveQueue.loadNamedIndexedSprite("icon_victory", (byte) -36, "", GameAssetState.field_a);
          this.field_lb = IntrusiveNodeHashTable.loadNamedSprite("icon_undo", "", GameAssetState.field_a, -1);
          this.field_Q = IntrusiveNodeHashTable.loadNamedSprite("icon_beginmission", "", GameAssetState.field_a, param0 ^ 2019);
          InstructionPanelArtwork.field_a = new Sprite[8];
          InstructionPanelArtwork.field_a[0] = IntrusiveNodeHashTable.loadNamedSprite("instr0", "", GameAssetState.field_a, -1);
          InstructionPanelArtwork.field_a[1] = IntrusiveNodeHashTable.loadNamedSprite("instr1", "", GameAssetState.field_a, StartupFrameRenderer.bitwiseXor(param0, 2019));
          InstructionPanelArtwork.field_a[2] = IntrusiveNodeHashTable.loadNamedSprite("instr2", "", GameAssetState.field_a, param0 + 2019);
          InstructionPanelArtwork.field_a[3] = IntrusiveNodeHashTable.loadNamedSprite("instr3", "", GameAssetState.field_a, -1);
          InstructionPanelArtwork.field_a[7] = IntrusiveNodeHashTable.loadNamedSprite("instr7", "", GameAssetState.field_a, -1);
          EquipmentCatalog.field_e = CampaignSaveQueue.loadNamedIndexedSprite("map0", (byte) -36, "menu_graphics", GameAssetState.field_a);
          StartupLogoAndShieldArtwork.field_b = IntrusiveNodeHashTable.loadNamedSprite("shield", "", GameAssetState.field_a, param0 ^ 2019);
          IncomingPacketState.field_b = IntrusiveNodeHashTable.loadNamedSprite("exitgfx", "", GameAssetState.field_a, -1);
          TutorialText.field_e = IntrusiveNodeHashTable.loadNamedSprite("titlebig", "menu_graphics", GameAssetState.field_a, -1);
          AccountDetailsValidation.field_f = CampaignSaveQueue.loadNamedIndexedSprite("title_highscores", (byte) -36, "menu_graphics", GameAssetState.field_a);
          StartupMeshRenderer.field_g = CampaignSaveQueue.loadNamedIndexedSprite("title_instructions", (byte) -36, "menu_graphics", GameAssetState.field_a);
          CampaignSaveQueue.field_c = CampaignSaveQueue.loadNamedIndexedSprite("title_achievements", (byte) -36, "menu_graphics", GameAssetState.field_a);
          ArmorSelection.field_e = CampaignSaveQueue.loadNamedIndexedSprite("title_missionbrief", (byte) -36, "menu_graphics", GameAssetState.field_a);
          ValidationStatusWidget.field_ab = CampaignSaveQueue.loadNamedIndexedSprite("title_missionselect", (byte) -36, "menu_graphics", GameAssetState.field_a);
          AgeValidator.field_p = CampaignSaveQueue.loadNamedIndexedSprite("title_debriefing", (byte) -36, "menu_graphics", GameAssetState.field_a);
          PcmResampler.field_g = IntrusiveNodeHashTable.loadNamedSprite("introbase", "menu_graphics", GameAssetState.field_a, -1);
          ClientErrorsAndLoadingText.field_e = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, param0 ^ -2020, "zmasks", "");
          LoginCredentials.field_d = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "combatbuttons", "");
          GameTextArchiveLoader.field_b = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "researchbuttons", "menu_graphics");
          StatefulWidgetStyle.field_w = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "achievements", "menu_graphics");
          AccountDialogInput.field_d = IntrusiveNodeHashTable.loadNamedSprite("soldierscreen", "menu_graphics", GameAssetState.field_a, -1);
          BattleState.field_g = IntrusiveNodeHashTable.loadNamedSprite("equipbox", "menu_graphics", GameAssetState.field_a, param0 ^ 2019);
          HighscoreAndMembershipAssets.field_g = IntrusiveNodeHashTable.loadNamedSprite("researchbox", "menu_graphics", GameAssetState.field_a, -1);
          StandardContentDialog.field_hb = IntrusiveNodeHashTable.loadNamedSprite("equipslider", "menu_graphics", GameAssetState.field_a, -1);
          ClientStartupAndLoginServices.field_f = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "equipbuttons", "menu_graphics");
          NumericNameCredentials.field_p = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "selectors", "");
          WhirlpoolHasher.field_e = IntrusiveNodeHashTable.loadNamedSprite("equipbar", "menu_graphics", GameAssetState.field_a, -1);
          SingleChildWidgetContainer.field_G = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "frame", "");
          StartupFrameRenderer.field_b = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "framedark", "");
          LoginDialogAndParagraphLayout.field_e = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, param0 ^ -2020, "framelight", "");
          ArmourAssetsAndSpriteOutlines.field_r = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "armour0", GameAssetState.field_a);
          RadialSelectorRenderer.field_i = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "armour1", GameAssetState.field_a);
          ArmorSelection.field_c = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "armour2", GameAssetState.field_a);
          DualLinkNode.field_k = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "aimdir", GameAssetState.field_a);
          ModalDialogHost.field_N = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "menaimdir", GameAssetState.field_a);
          IntegerRecordRequest.field_l = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "weaponsdir", GameAssetState.field_a);
          GrowableIntArray.field_i = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "weaponsdiralien", GameAssetState.field_a);
          TextFieldValidator.field_f = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "aimshield", GameAssetState.field_a);
          FullscreenStatusDialog.field_W = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "alienwalk_aliens", GameAssetState.field_a);
          HighscorePlayerEntry.field_e = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "alienwalk_brutes", GameAssetState.field_a);
          ByteStorage.field_a = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "manwalk", GameAssetState.field_a);
          LoginCredentials.field_f = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "menwalk", GameAssetState.field_a);
          if (QuickChatPhrase.hasGameFeatureFlag(0, 108)) {
            SquadInventory.field_e = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "zombiewalk", GameAssetState.field_a);
            ProxyAuthenticationRequiredException.field_h = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "zombie_deaths", GameAssetState.field_a);
          }
          AdminCheatOverlay.field_a = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "aliens_deaths", GameAssetState.field_a);
          KeyboardState.field_e = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "men_deaths", GameAssetState.field_a);
          BattleProjectile.field_j = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "explosion", GameAssetState.field_a);
          BattleUnit.field_M = KeyboardState.loadNamedIndexedSpriteFrames(true, "", "alienaimdir", GameAssetState.field_a);
          BattleMessage.field_i = IntrusiveNodeHashTable.loadNamedSprite("darktab", "", GameAssetState.field_a, -1);
          SquadEquipmentScreen.field_c = IntrusiveNodeHashTable.loadNamedSprite("lighttab", "", GameAssetState.field_a, -1);
          CampaignSaveRequest.field_i = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "weapons", "");
          Bzip2State.field_a = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, param0 ^ -2020, "armour", "");
          TextLineMetrics.field_c = IntrusiveNodeHashTable.loadNamedSprite("researchscreen", "menu_graphics", GameAssetState.field_a, param0 ^ 2019);
          AccountErrorAndNoticeLayout.field_a = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "floors", "");
          ContactLookupAndConnectionTiming.field_a = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "testwall", "");
          BattleIndicator.field_c = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "trees", "");
          ServiceLookupRequest.field_j = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, 0, "debris", "");
          ClientPaneSelection.field_a = new Sprite[ContactLookupAndConnectionTiming.field_a.length];
          var4Lifetime1 = 0;
          while (ContactLookupAndConnectionTiming.field_a.length > var4Lifetime1) {
            ClientPaneSelection.field_a[var4Lifetime1] = ContactLookupAndConnectionTiming.field_a[var4Lifetime1].copyMirroredHorizontally();
            var4Lifetime1++;
            if (var5 != 0) {
              return;
            }
          }
          SocketArchiveNetworkClient.field_r = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, param0 + 2020, "objects", "");
          QuickChatParameterType.field_b = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, param0 + 2020, "icons", "");
          PcmPlayerPump.field_g = AccountConnectionState.loadNamedRgbSpriteFrames(GameAssetState.field_a, param0 ^ param0, "faces", "");
          ActionButtonStyle.field_t = IntrusiveNodeHashTable.loadNamedSprite("combatview", "", GameAssetState.field_a, -1);
          GameAssetState.field_a = null;
          AccountErrorAndNoticeLayout.field_b = null;
          MatchingFieldValidator.configureInterfaceThemeFromFont(12, 12, SingleChildWidgetContainer.field_G, 12, 240, 88, 16777215, 12, 16711680, SingleChildWidgetContainer.field_G, 16744576, 6, FrameTimer.field_f, 320, SingleChildWidgetContainer.field_G);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.OA(" + param0 + ')');
        }
    }

    final void updateClient(boolean param0) {
        int stackIn_4_1 = 0;
        boolean stackIn_5_2 = false;
        int stackIn_65_1 = 0;
        boolean stackIn_66_2 = false;
        RuntimeException decompiledCaughtException = null;
        AchievementUpdateRequest var2 = null;
        RuntimeException var2_ref = null;
        int var2_int = 0;
        int var3 = 0;
        var3 = field_V;
        try {
          ModalDialogHost.field_I.serviceOutput();
          stackIn_4_1 = -107;
          stackIn_5_2 = (null != ClientSharedState.field_b);
          this.serviceFramework(stackIn_4_1, stackIn_5_2);
          if (QuickChatParameterType.field_d) {
            this.initializeGameArchives(-37);
            QuickChatParameterType.field_d = false;
          }
          if (null != ClientSharedState.field_b &&
            ClientSharedState.field_b.field_d) {
            BattleState.showFullscreenFocusNotice((byte) 115);
            SquadMemberProfile.exitFullscreen((byte) 65);
          }
          if (!NodeHashTableIterator.isIntroOrAccountScreenActive(-84)) {
            if (TooltipTheme.field_f) {
              if (ValidatedTextField.isClientNoticeVisible(101)) {
                GameLoginFlow.tryEnterFullscreen(2, false);
              }
              TooltipTheme.field_f = false;
            }
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (HighscorePlayerEntry.field_h) {
              if (GuestPlayConfirmationForm.field_K != null) {
                DualLinkNode.setLoadingProgress(MembershipOfferParameters.field_b, (byte) 44, 100.0f);
                decompiledFrameRemainder0 = !(!GuestPlayConfirmationForm.field_K.field_k);
                if (decompiledFrameRemainder0) {
                  DisplayMode.field_i = DisplayMode.field_i | GuestPlayConfirmationForm.field_K.field_m;
                  TutorialText.field_a = TutorialText.field_a & ~GuestPlayConfirmationForm.field_K.field_m;
                  GuestPlayConfirmationForm.field_K = null;
                  LoginPrefillAndInputSupport.settleDialogsForLoading(9407);
                  var2 = (AchievementUpdateRequest) (ClientErrorsAndLoadingText.field_c.beginBackward(9272));
                  while (var2 != null) {
                    ConfirmedEmailAvailabilityValidator.queuePendingAchievementUpdate(var2, 4, (byte) 80);
                    var2 = (AchievementUpdateRequest) (ClientErrorsAndLoadingText.field_c.nextBackward((byte) -119));
                    if (var3 != 0) {
                      decompiledFrameCompleted0 = false;
                      break;
                    }
                  }
                  if (decompiledFrameCompleted0) {
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                }
              }
              if ((decompiledFrameRemainder0) &&
                (decompiledFrameCompleted0)) {
                if (EditableTextField.field_M != null) {
                  DualLinkNode.setLoadingProgress(MembershipOfferParameters.field_b, (byte) 102, 100.0f);
                  decompiledFrameRemainder0 = !(!EditableTextField.field_M.field_i);
                  if (decompiledFrameRemainder0) {
                    ProgressMessageDialog.field_ib = EditableTextField.field_M.field_j;
                    this.field_I = new SquadInventory(Archive.field_a);
                    try {
                      if (null != ProgressMessageDialog.field_ib) {
                        this.restoreCampaignProgress(ProgressMessageDialog.field_ib, false, true);
                      }
                    } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
                      decompiledCaughtException = decompiledCaughtParameter0;
                      var2_ref = decompiledCaughtException;
                      WidgetStyleLayer.reportClientError((Throwable) ((Object) var2_ref), "TP Sgc", 88);
                      ProgressMessageDialog.field_ib = null;
                    }
                    this.field_zb = null;
                    EditableTextField.field_M = null;
                    LoginPrefillAndInputSupport.settleDialogsForLoading(9407);
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                }
                if (decompiledFrameRemainder0) {
                  if (!ValidatedTextField.isClientNoticeVisible(126)) {
                    if (!LoginReconnectState.refreshReconnectDeadlineAndCheckLoginStage(0)) {
                      this.tickGameClient((byte) 120);
                      decompiledFrameRemainder0 = (var3 != 0);
                    }
                    if (decompiledFrameRemainder0) {
                      stackIn_65_1 = 127;
                      stackIn_66_2 = (null != ClientSharedState.field_b);
                      var2_int = NumericNameCredentials.pollAccountMenuActions((GameShell) (this), stackIn_65_1, stackIn_66_2);
                      switch (var2_int) {
                        default:
                          break;
                        case 2364824:
                          LoginPrefillAndInputSupport.checkLoginPrefillGuard(81);
                          if (var3 == 0) {
                            break;
                          }
                        case 2:
                          if (ClientSharedState.field_b != null) {
                            SquadMemberProfile.exitFullscreen((byte) 61);
                          }
                          GrowableIntArray.openQuitPage(AppletAndClientServices.getHostApplet(false), 100);
                          if (var3 == 0) {
                            break;
                          }
                        case 1:
                          if (ClientSharedState.field_b != null) {
                            SquadMemberProfile.exitFullscreen((byte) 59);
                          }
                          break;
                      }
                      if (var3 != 0) {
                        var2_int = AccountServiceResult.pollClientNoticeInput(false);
                        if (var2_int == 2 &&
                          null != ClientSharedState.field_b) {
                          SquadMemberProfile.exitFullscreen((byte) 121);
                        }
                        if (var2_int == 3) {
                          GameLoginFlow.tryEnterFullscreen(2, false);
                        }
                        if (var2_int == 4) {
                          ServiceLookupAndEmailCharacters.resetOfflineLoginStage(0);
                          TooltipTheme.field_f = true;
                        }
                        this.loadAndInitializeGameResources(true, (byte) -107);
                      }
                    }
                  } else {
                    var2_int = AccountServiceResult.pollClientNoticeInput(false);
                    if (var2_int == 2 &&
                      null != ClientSharedState.field_b) {
                      SquadMemberProfile.exitFullscreen((byte) 121);
                    }
                    if (var2_int == 3) {
                      GameLoginFlow.tryEnterFullscreen(2, false);
                    }
                    if (var2_int == 4) {
                      ServiceLookupAndEmailCharacters.resetOfflineLoginStage(0);
                      TooltipTheme.field_f = true;
                    }
                    if (var3 != 0) {
                      this.loadAndInitializeGameResources(true, (byte) -107);
                    }
                  }
                }
              }
            } else {
              this.loadAndInitializeGameResources(true, (byte) -107);
            }
            while (true) {
              if (DialogFadePhase.pollIncomingGamePacket(-1491050718, LevelMap.field_j)) {
                this.dispatchCommonPacket(43);
                if (var3 == 0) {
                  continue;
                }
              } else {
                IntHashTable.flushGameConnectionOutput(0, 0);
              }
              break;
            }
            if (FullscreenNoticeType.canAttemptAutomaticReconnect((byte) 76)) {
              var2_int = this.reconnectAndResendRequests((byte) -13);
              if (2 == var2_int) {
                AccountConnectionPhase.requestLoginScreenRefresh(50, 320, 240, AccountRequestState.field_f, 10, 12);
              }
              if (var3 != 0) {
                this.updateLoginFlow(-20858);
                if (ReflectionCheckRequest.isMainUiReady(31996)) {
                  this.loadAndInitializeGameResources(false, (byte) -107);
                }
              }
            }
          } else {
            this.updateLoginFlow(-20858);
            if (ReflectionCheckRequest.isMainUiReady(31996)) {
              this.loadAndInitializeGameResources(false, (byte) -107);
            }
          }
          if (!param0) {
            this.field_Z = -35;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2_ref), "Terraphoenix.F(" + param0 + ')');
        }
    }

    private final void drawMissionScoreSummary(int param0) {
        boolean discarded$0 = false;
        boolean discarded$1 = false;
        boolean discarded$2 = false;
        int stackIn_171_0 = 0;
        int stackIn_180_0 = 0;
        int stackIn_180_1 = 0;
        int stackIn_222_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var14Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        int var15Lifetime1;
        int var14Lifetime3Lifetime1;
        var16 = field_V;
        try {
          var2_int = 610;
          this.advanceMenuPanelTransition(true, var2_int);
          this.drawCampaignBackdrop(true);
          GameAssetState.field_i = -1;
          var3 = ActionButtonStyle.field_x[0];
          if (ProxyAuthenticationRequiredException.field_g < 10) {
            TextHotspotBounds.field_m.bindAsRenderTarget();
            SoftwareRasterizer.clearRaster();
            var4 = 320;
            if (this.field_X.field_f == 1) {
              this.field_sb.drawScaled(0, 77, 640, 362);
            }
            var5 = 240;
            if (this.field_X.field_f == 2) {
              this.field_T.drawScaled(0, 77, 640, 362);
            }
            SoftwareRasterizer.fillRectangleAlpha(0, 77, 640, 362, 0, 160);
            this.drawMenuPanelGlow(-3407, var5, var4);
            var6 = 60;
            var7 = 430;
            var8 = 300;
            var9 = AccountRequestState.field_f.stringWidth("%") + var8;
            var10 = 1 + this.field_Bb;
            if (ConfirmedEmailAvailabilityValidator.field_q == 1) {
              var10 -= 3;
            }
            if (2 == ConfirmedEmailAvailabilityValidator.field_q) {
              var10 -= 8;
            }
            if (ConfirmedEmailAvailabilityValidator.field_q == 3) {
              var10 -= 11;
            }
            if (this.field_P != -1) {
              boolean decompiledFrameRemainder1 = true;
              SoftwareRasterizer.drawRectangleOutline(444, 99, 170, 170, 0);
              SoftwareRasterizer.drawRectangleOutline(443, 98, 172, 172, 16777215);
              SoftwareRasterizer.drawRectangleOutline(442, 97, 174, 174, 0);
              this.field_ab[this.field_P].draw(445, 100);
              if (8 <= this.field_Bb &&
                this.field_Bb <= 10) {
                if (this.field_Bb != 8) {
                  if ((this.field_Bb != 9) &&
                    (decompiledFrameRemainder1 = (this.field_Bb == 10))) {
                    if (this.field_vb != 2) {
                      var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[9];
                      decompiledFrameRemainder1 = (var16 != 0);
                    }
                    if (decompiledFrameRemainder1) {
                      var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[8];
                      decompiledFrameRemainder1 = (var16 != 0);
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[10];
                    decompiledFrameRemainder1 = (var16 != 0);
                  }
                }
                if (decompiledFrameRemainder1) {
                  if (this.field_vb == 1) {
                    var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[8];
                    if (var16 != 0) {
                      var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[9];
                      var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[this.field_Bb];
                    }
                  } else {
                    var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[9];
                    if (var16 != 0) {
                      var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[this.field_Bb];
                    }
                  }
                }
              } else {
                var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[this.field_Bb];
              }
              if (this.field_db) {
                var3 = ModalDialog.field_L + var10 + BattleIndicatorBuffer.field_f[14];
              }
            }
            var11 = 105;
            if (this.field_X.field_f == 1) {
              FrameTimer.field_f.drawString(StripedProgressWidget.field_J, 48, var11, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, 0);
            }
            if (this.field_X.field_f == 2) {
              FrameTimer.field_f.drawString(MarkerScaleStyle.field_a, 48, var11, 16776960 - ArmourAssetsAndSpriteOutlines.field_s, 0);
            }
            var11 += 32;
            var12 = 0;
            if (this.field_X.field_e.field_g > 0) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[0], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_g), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                AccountRequestState.field_f.drawRightAligned(this.field_X.field_e.field_g * 100 + TextHotspotBounds.field_l, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              }
              var11 += 12;
              var12 = var12 + this.field_X.field_e.field_g * 100;
            }
            if (this.field_X.field_e.field_j > 0) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[1], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_j), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(this.field_X.field_e.field_j * 500 + TextHotspotBounds.field_l, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 = var12 + 500 * this.field_X.field_e.field_j;
              var11 += 12;
            }
            if (this.field_X.field_e.field_m > 0) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[28], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_m), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(this.field_X.field_e.field_m * 100 + TextHotspotBounds.field_l, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
              var12 = var12 + this.field_X.field_e.field_m * 100;
            }
            if (0 < this.field_X.field_e.field_b) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[2], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_b), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(1000 * this.field_X.field_e.field_b + TextHotspotBounds.field_l, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 = var12 + 1000 * this.field_X.field_e.field_b;
              var11 += 12;
            }
            if (1 == this.field_X.field_e.field_i) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[3], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              if (!ClientPaneSelection.isOfflineInterfaceActive(param0 - 25704)) {
                AccountRequestState.field_f.drawRightAligned(DelegatingCanvas.field_e, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              }
              var11 += 12;
              var12 += 1000;
            }
            if (this.field_X.field_e.field_i == 2) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[4], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                AccountRequestState.field_f.drawRightAligned(QuickChatPhrase.field_u, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              }
              var12 += 2500;
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == 3) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[5], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(QuickChatPhrase.field_u, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 += 2500;
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == 4) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[6], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(QuickChatPhrase.field_u, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 += 2500;
              var11 += 12;
            }
            if (5 == this.field_X.field_e.field_i) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[7], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(StartupMesh.field_N, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 += 3000;
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == 6) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[8], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(NodeHashTableIterator.field_c, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
              var12 += 6000;
            }
            if (this.field_X.field_e.field_i == 7) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[9], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(EmailValidationError.field_b, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
              var12 += 10000;
            }
            if (8 == this.field_X.field_e.field_i) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[10], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(EmailValidationError.field_b, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 += 10000;
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == 9) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[11], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(TooltipTheme.field_l, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
              var12 += 5000;
            }
            if (this.field_X.field_e.field_i == 10) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[12], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(TooltipTheme.field_l, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 += 5000;
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == 11) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[13], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(HighscoreAndMembershipAssets.field_a, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
              var12 += 25000;
            }
            if (this.field_X.field_e.field_i == 12) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[14], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawRightAligned(DelegatingCanvas.field_e, var7, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var12 += 1000;
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == -1) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[15], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == -2) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[16], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == -3) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[17], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == -4) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[18], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (-5 == this.field_X.field_e.field_i) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[19], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_i == -6) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[20], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_f > 0) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[21], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_f), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_k > 0) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[22], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_k), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            if (this.field_X.field_e.field_h > 0) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[23], var6, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_h), 300, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
              var11 += 12;
            }
            var11 += 12;
            var13 = 1;
            var14 = 0;
            scanLoop1: while (true) {
              if (19 > var14) {
                stackIn_180_0 = 0;
                stackIn_180_1 = this.field_X.field_e.field_l.field_a[var14];
                if (var16 == 0) {
                  if (stackIn_180_0 < stackIn_180_1) {
                    if (var13 == 0) {
                      AccountRequestState.field_f.drawString(EquipmentCatalog.field_c[var14].field_j, 240, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
                      AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_l.field_a[var14]), 400, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
                    } else {
                      AccountRequestState.field_f.drawString(EquipmentCatalog.field_c[var14].field_j, 40, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
                      AccountRequestState.field_f.drawString(Integer.toString(this.field_X.field_e.field_l.field_a[var14]), 200, var11, ArmourAssetsAndSpriteOutlines.field_s, 0);
                    }
                    stackIn_171_0 = (var13 != 0) ? 0 : 1;
                    var13 = stackIn_171_0;
                    if (var13 != 0) {
                      var11 += 12;
                    }
                  }
                  var14++;
                  continue;
                }
              } else {
                var11 += 12;
                var11 = 300;
                if (ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                  break scanLoop1;
                }
                var14 = this.field_X.field_e.field_e * 4;
                stackIn_180_0 = var14 - (this.field_X.field_e.field_h + this.field_X.field_e.field_k) * 2;
                stackIn_180_1 = -this.field_X.field_e.field_f;
              }
              var15 = stackIn_180_0 + stackIn_180_1;
              if (var14 > 0) {
                AccountRequestState.field_f.drawString(PcmResampler.field_b, var6, var11, 16777215, 0);
                AccountRequestState.field_f.drawRightAligned(100 * var15 / var14 + "%", var9, var11, 16777215, 0);
                var12 = var12 * var15 / var14;
              }
              var11 += 12;
              AccountRequestState.field_f.drawString(MapTile.field_o, var6, var11, 16777215, 0);
              AccountRequestState.field_f.drawRightAligned(Integer.toString(var12), var8, var11, 16777215, 0);
              var11 += 12;
              break;
            }
            if (Archive.field_a == 1) {
              if (!ClientPaneSelection.isOfflineInterfaceActive(param0 - 25704)) {
                AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[24], var6, var11, 16777215, 0);
                AccountRequestState.field_f.drawRightAligned(Integer.toString(var12 / 2), var8, var11, 16777215, 0);
              }
              var12 = var12 + var12 / 2;
              var11 += 12;
              if (this.field_X.field_e.field_b + this.field_X.field_e.field_j > 0 &&
                this.field_X.field_d > 0) {
                AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[25], var6, var11, 16777215, 0);
                var14Lifetime1 = this.field_Bb * ((this.field_X.field_e.field_b + this.field_X.field_e.field_j) * 250) / this.field_X.field_d;
                AccountRequestState.field_f.drawRightAligned(Integer.toString(var14Lifetime1), var8, var11, 16777215, 0);
                var12 = var12 + var14Lifetime1;
                var11 += 12;
              }
            }
            if (2 == Archive.field_a) {
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[24], var6, var11, 16777215, 0);
              AccountRequestState.field_f.drawRightAligned(Integer.toString(var12), var8, var11, 16777215, 0);
              var12 = var12 + var12;
              var11 += 12;
              if (this.field_X.field_e.field_j + this.field_X.field_e.field_b > 0 &&
                this.field_X.field_d > 0) {
                AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[25], var6, var11, 16777215, 0);
                var14Lifetime2 = 500 * ((this.field_X.field_e.field_j + this.field_X.field_e.field_b) * this.field_Bb) / this.field_X.field_d;
                AccountRequestState.field_f.drawRightAligned(Integer.toString(var14Lifetime2), var8, var11, 16777215, 0);
                var12 = var12 + var14Lifetime2;
                var11 += 12;
              }
            }
            this.field_X.field_H = var12;
            if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
              var11 += 2;
              AccountRequestState.field_f.drawString(MissionDebriefLabels.field_c[26], var6, var11, 16777215, 0);
              AccountRequestState.field_f.drawRightAligned(Integer.toString(var12), var8, var11, 16777215, 0);
              var11 += 14;
              var11 += 14;
              FrameTimer.field_f.drawString(MissionDebriefLabels.field_c[27], 60, var11, 16777215, 0);
              FrameTimer.field_f.drawRightAligned(Integer.toString(var12 + CampaignScoreState.field_e), var8, var11, 16777215, 0);
              var11 += 12;
            }
            boolean decompiledFrameRemainder0 = true;
            if (this.field_X.field_f != 2 ||
              -1 == this.field_X.field_e.field_i &&
              this.field_X.field_e.field_e != this.field_X.field_e.field_f + this.field_X.field_e.field_k + this.field_X.field_e.field_h) {
              if (ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
                AccountRequestState.field_f.drawParagraph(BitPacketBuffer.field_q, 16, 290, 288, 60, 16777215, 0, 1, 2, AccountRequestState.field_f.field_s);
                AccountRequestState.field_f.drawParagraph(DisplayNameSelectionPanel.field_L, 336, 290, 288, 60, 16777215, 0, 1, 2, AccountRequestState.field_f.field_s);
                stackIn_222_0 = (this.drawTextMenuButtonAndTestPointer(false, 384, (byte) -44, 370, HighscorePlayerEntry.field_c)) ? 0 : 1;
                var14Lifetime3 = stackIn_222_0;
                discarded$0 = this.drawTextMenuButtonAndTestPointer(var14Lifetime3 != 0, 64, (byte) -44, 370, FullscreenFocusCanvas.field_c);
                decompiledFrameRemainder0 = (var16 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (12 <= this.field_Bb) {
                  discarded$1 = this.drawTextMenuButtonAndTestPointer(true, 384, (byte) -44, 340, HighscorePlayerEntry.field_c);
                  decompiledFrameRemainder0 = (this.field_Bb == 12);
                  if (decompiledFrameRemainder0) {
                    AccountRequestState.field_f.drawParagraph(SecondaryNodeHashTable.field_c, 352, 290, 256, 50, 16777215, 0, 1, 1, AccountRequestState.field_f.field_s);
                    decompiledFrameRemainder0 = (var16 != 0);
                  }
                }
                if ((decompiledFrameRemainder0) &&
                  (!(12 <= this.field_Bb))) {
                  var14Lifetime3Lifetime1 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                  var15Lifetime1 = 24;
                  FrameTimer.field_f.drawParagraph(IntegerRecordRequest.field_n, 384, 270, 192, 50, var14Lifetime3Lifetime1, 0, 1, 1, FrameTimer.field_f.field_s);
                  SoftwareRasterizer.fillRectangleAlpha(384, 340 + var15Lifetime1, 80, 50, 0, 128);
                  var14Lifetime3Lifetime1 = -ArmourAssetsAndSpriteOutlines.field_s + 16776960;
                  if (384 <= DisplayMode.field_j &&
                    464 >= DisplayMode.field_j &&
                    MouseWheelInput.field_b >= 340 + var15Lifetime1 &&
                    340 + var15Lifetime1 + 50 >= MouseWheelInput.field_b) {
                    var14Lifetime3Lifetime1 = 16777215;
                  }
                  FrameTimer.field_f.drawParagraph(ClientException.field_c, 384, var15Lifetime1 + 340, 80, 50, var14Lifetime3Lifetime1, 0, 1, 1, FrameTimer.field_f.field_s);
                  SoftwareRasterizer.drawRectangleOutline(383, 340 + var15Lifetime1 - 1, 82, 52, 0);
                  SoftwareRasterizer.drawRectangleOutline(385, 1 + var15Lifetime1 + 340, 78, 48, 0);
                  SoftwareRasterizer.drawRectangleOutline(384, var15Lifetime1 + 340, 80, 50, var14Lifetime3Lifetime1);
                  SoftwareRasterizer.fillRectangleAlpha(496, var15Lifetime1 + 340, 80, 50, 0, 128);
                  var14Lifetime3Lifetime1 = 16776960 - ArmourAssetsAndSpriteOutlines.field_s;
                  if (DisplayMode.field_j >= 496 &&
                    DisplayMode.field_j <= 576 &&
                    MouseWheelInput.field_b >= (var15Lifetime1 + 340) &&
                    MouseWheelInput.field_b <= (50 + (var15Lifetime1 + 340))) {
                    var14Lifetime3Lifetime1 = 16777215;
                  }
                  FrameTimer.field_f.drawParagraph(IntHashTable.field_b, 496, var15Lifetime1 + 340, 80, 50, var14Lifetime3Lifetime1, 0, 1, 1, FrameTimer.field_f.field_s);
                  SoftwareRasterizer.drawRectangleOutline(495, -1 + var15Lifetime1 + 340, 82, 52, 0);
                  SoftwareRasterizer.drawRectangleOutline(497, 340 + (var15Lifetime1 + 1), 78, 48, 0);
                  SoftwareRasterizer.drawRectangleOutline(496, 340 + var15Lifetime1, 80, 50, var14Lifetime3Lifetime1);
                  boolean decompiledSharedTail0 = (null == ProgressMessageDialog.field_ib);
                  if (!decompiledSharedTail0) {
                    AccountRequestState.field_f.drawParagraph(UiWidget.field_t, 352, 310, 256, 50, 16777215, 0, 1, 1, AccountRequestState.field_f.field_s);
                    decompiledSharedTail0 = (var16 != 0);
                  }
                  if (decompiledSharedTail0) {
                    AccountRequestState.field_f.drawParagraph(DialogFadePhase.field_d, 352, 310, 256, 50, 16777215, 0, 1, 1, AccountRequestState.field_f.field_s);
                  }
                  if (var16 != 0) {
                    discarded$2 = this.drawTextMenuButtonAndTestPointer(true, 384, (byte) -44, 340, HighscorePlayerEntry.field_c);
                  }
                }
              }
            } else {
              discarded$2 = this.drawTextMenuButtonAndTestPointer(true, 384, (byte) -44, 340, HighscorePlayerEntry.field_c);
            }
            FrameTimer.field_f.drawCentred(var3, 320, 468, 13881286, 0);
            DequeCursor.field_f.setAsRasterTarget(0);
          }
          this.drawMenuPanelFrame(param0 + 0);
          HighscoreAndMembershipAssets.field_e.drawOpaque(0, 439);
          this.drawMenuScanlineDistortion((byte) 86);
          AgeValidator.field_p.drawOpaque(0, 0);
          SoftwareRasterizer.setClip(0, param0, 158, 480);
          FrameTimer.field_e.drawOpaque(0, 439);
          SoftwareRasterizer.setClip(158, 0, 482, 480);
          HighscoreAndMembershipAssets.field_e.draw(0, 439);
          SoftwareRasterizer.setClip(482, 0, 640, 480);
          FrameTimer.field_e.drawOpaque(0, 439);
          SoftwareRasterizer.resetClip();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.DC(" + param0 + ')');
        }
    }

    private final void updateEquipmentResearchUnlocks(byte param0) {
        String[] stackIn_63_0 = null;
        int stackIn_63_1 = 0;
        StringBuilder stackIn_63_2 = null;
        String stackIn_64_3;
        String[] stackIn_69_0 = null;
        int stackIn_69_1 = 0;
        StringBuilder stackIn_69_2 = null;
        String stackIn_70_3;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        int var3Lifetime1;
        int var3Lifetime2;
        int var2_intLifetime2;
        int var2_intLifetime3;
        var4 = field_V;
        try {
          if (EquipmentCatalog.field_c[8].field_t &&
            !EquipmentCatalog.field_c[9].field_t &&
            0 < this.field_I.field_a[9]) {
            EquipmentCatalog.field_c[9].field_t = true;
          }
          if (EquipmentCatalog.field_c[12].field_t &&
            !EquipmentCatalog.field_c[13].field_t &&
            this.field_I.field_a[13] > 0) {
            EquipmentCatalog.field_c[13].field_t = true;
          }
          if (EquipmentCatalog.field_c[9].field_t &&
            !EquipmentCatalog.field_c[8].field_t &&
            this.field_I.field_a[8] > 0) {
            EquipmentCatalog.field_c[8].field_t = true;
          }
          if (EquipmentCatalog.field_c[13].field_t &&
            !EquipmentCatalog.field_c[12].field_t &&
            this.field_I.field_a[12] > 0) {
            EquipmentCatalog.field_c[12].field_t = true;
          }
          if ((-IncomingPacketState.field_b.field_r + 624) <= DisplayMode.field_j &&
            DisplayMode.field_j <= 624 &&
            MouseWheelInput.field_b >= -IncomingPacketState.field_b.field_t - this.field_zb.field_i + 464 &&
            (464 - this.field_zb.field_i) >= MouseWheelInput.field_b &&
            this.field_jb <= 0) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = AccountNameAvailabilityValidator.field_n;
            if (DiskArchiveRequest.field_I == 1) {
              ClientScreenState.field_i = 1;
              MusicPatch.playIndexedSoundEffectWithIntGuard(33, 27);
              this.field_zb.field_a = true;
            }
          }
          if (0 != this.field_gb) {
            this.field_Eb = new String[1];
            var2_int = 0;
            if (0 < this.field_gb) {
              var2_intLifetime2 = this.field_gb - 1;
              stackIn_63_0 = this.field_Eb;
              stackIn_63_1 = 0;
              stackIn_63_2 = new StringBuilder().append(SecondaryNodeDequeIterator.field_b);
              if (EquipmentCatalog.field_c[var2_intLifetime2].field_t) {
                stackIn_64_3 = EquipmentCatalog.field_c[var2_intLifetime2].field_j;
              } else {
                stackIn_64_3 = EquipmentCatalog.field_c[var2_intLifetime2].field_k;
              }
              stackIn_63_0[stackIn_63_1] = ((StringBuilder) (Object) stackIn_63_2).append(stackIn_64_3).toString();
            }
            if (0 > this.field_gb) {
              var2_intLifetime3 = -1 - this.field_gb;
              stackIn_69_0 = this.field_Eb;
              stackIn_69_1 = 0;
              stackIn_69_2 = new StringBuilder().append(SecondaryNodeDequeIterator.field_b);
              if (!LoginDialogAndParagraphLayout.field_a[var2_intLifetime3].field_l) {
                stackIn_70_3 = LoginDialogAndParagraphLayout.field_a[var2_intLifetime3].field_b;
              } else {
                stackIn_70_3 = LoginDialogAndParagraphLayout.field_a[var2_intLifetime3].field_m;
              }
              stackIn_69_0[stackIn_69_1] = ((StringBuilder) (Object) stackIn_69_2).append(stackIn_70_3).toString();
            }
            if (DiskArchiveRequest.field_I == 1) {
              this.field_D = this.field_gb;
              MusicPatch.playIndexedSoundEffectWithIntGuard(84, 33);
            }
          }
          var2_intLifetime1 = 31 % ((param0 - 68) / 38);
          if (this.field_zb.field_b &&
            0 < this.field_jb) {
            this.field_Eb = new String[1];
            this.field_Eb[0] = MidiNoteMask.field_k;
          }
          if (1 == DiskArchiveRequest.field_I &&
            this.field_zb.field_b &&
            this.field_jb > 0) {
            var3 = 0;
            if (this.field_D > 0) {
              var3Lifetime1 = this.field_D - 1;
              if (!EquipmentCatalog.field_c[var3Lifetime1].field_t) {
                EquipmentCatalog.field_c[var3Lifetime1].field_t = true;
                this.addRecruitmentAllowance((byte) 106);
                this.field_jb = this.field_jb - 1;
                MusicPatch.playIndexedSoundEffectWithIntGuard(39, 32);
              }
            }
            if (this.field_D < 0) {
              var3Lifetime2 = -this.field_D - 1;
              if (!LoginDialogAndParagraphLayout.field_a[var3Lifetime2].field_l) {
                LoginDialogAndParagraphLayout.field_a[var3Lifetime2].field_l = true;
                this.addRecruitmentAllowance((byte) -68);
                this.field_jb = this.field_jb - 1;
                MusicPatch.playIndexedSoundEffectWithIntGuard(94, 32);
              }
            }
          }
          while (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
            if (KeyboardState.field_c != 13) {
              continue;
            }
            if (this.field_jb != 0) {
              continue;
            }
            ClientScreenState.field_i = 1;
            this.field_zb.field_a = true;
            MusicPatch.playIndexedSoundEffectWithIntGuard(80, 27);
            if (var4 == 0) {
              continue;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.NB(" + param0 + ')');
        }
    }

    private final void drawBriefingImageScan(boolean param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_V;
        try {
          SoftwareRasterizer.setClip(6, 1 + this.field_W, 459, 419);
          if (null == TooltipTheme.field_s) {
            SoftwareRasterizer.fillRectangle(5, 58, 459, 419, 0);
            if (var3 != 0) {
              TooltipTheme.field_s.drawOpaque(6, 58);
            }
          } else {
            TooltipTheme.field_s.drawOpaque(6, 58);
          }
          if (!param0) {
            return;
          }
          SoftwareRasterizer.setClip(6, 58, 459, 419);
          var2_int = 0;
          while (var2_int < 25) {
            SoftwareRasterizer.drawHorizontalLineAlpha(0, this.field_W - var2_int, 640, 65280, -(var2_int * 10) + 250);
            var2_int++;
            if (var3 != 0) {
              return;
            }
          }
          SoftwareRasterizer.resetClip();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "Terraphoenix.KB(" + param0 + ')');
        }
    }

    private final void handleOptionsButtonClick(byte param0) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_V;
        try {
          if (param0 >= -18) {
            return;
          }
          if (DiskArchiveRequest.field_I == 1 &&
            DisplayMode.field_j > 540 &&
            MouseWheelInput.field_b <= 28) {
            boolean decompiledFrameCompleted0 = true;
            TutorialText.field_c = ClientScreenState.field_i;
            ClientScreenState.field_i = 12;
            ProxyAuthenticationRequiredException.field_g = 20;
            if (TutorialText.field_c != 1) {
              TextFieldValidator.field_k = new Sprite(640, 480);
              var2_int = 0;
              while (var2_int < TextFieldValidator.field_k.pixels.length) {
                TextFieldValidator.field_k.pixels[var2_int] = DequeCursor.field_f.pixels[var2_int];
                var2_int++;
                if (var3 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if ((decompiledFrameCompleted0) &&
                (var3 != 0)) {
                TextFieldValidator.field_k = null;
              }
            } else {
              TextFieldValidator.field_k = null;
            }
            if (decompiledFrameCompleted0) {
              DequeCursor.field_f.setAsRasterTarget(0);
            }
            MusicPatch.playIndexedSoundEffectWithIntGuard(66, 33);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.PB(" + param0 + ')');
        }
    }

    private final void drawOptionsButton(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 >= -19) {
            this.field_hb = 4;
          }
          if (!TextLayout.field_b) {
            ArchiveLoadProgress.field_f.draw(533, 7);
            if (DisplayMode.field_j >= 533 &&
              MouseWheelInput.field_b <= 35 &&
              DisplayMode.field_j <= 633 &&
              MouseWheelInput.field_b >= 7) {
              SoftwareRasterizer.fillRectangleAlpha(533, 8, 100, 26, 16777215, 128);
              this.field_Eb = new String[1];
              this.field_Eb[0] = ClientScreenState.field_h;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var2), "Terraphoenix.TA(" + param0 + ')');
        }
    }

    private final void writePackedValue(int param0, byte[] param1, int param2) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.writePackedBits(param0, param1, param2, 118);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("Terraphoenix.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param2).append(')').toString());
        }
    }

    public Terraphoenix() {
        this.field_J = false;
        this.field_cb = 0;
        this.field_bb = null;
        this.field_Eb = null;
        this.field_D = 0;
        this.field_W = 0;
        this.field_eb = 0;
        this.field_xb = 0;
        this.field_db = false;
        this.field_R = 0;
        this.field_K = 2;
        this.field_mb = 0;
        this.field_Gb = false;
        this.field_qb = 0;
        this.field_P = -1;
        this.field_gb = 0;
        this.field_ib = 0;
        this.field_kb = 1;
        this.field_hb = 0;
        this.field_rb = 0;
        this.field_M = 2;
        this.field_G = 0;
        this.field_nb = new SquadMemberProfile[12];
    }

    static {
        field_O = 0;
    }
}
