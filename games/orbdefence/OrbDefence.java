/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class OrbDefence extends NetworkGameClient {
    static String field_C;
    static String field_E;
    public static boolean field_D;

    final void updateClient(byte param0) {
        boolean discarded$0 = false;
        int stackIn_5_1 = 0;
        boolean stackIn_6_2 = false;
        boolean stackIn_31_1 = false;
        int var2;
        AchievementSubmission var3_ref_ha;
        int var3;
        int var4;
        int var2Lifetime1;
        var4 = field_D ? 1 : 0;
        MidiPcmStream.serviceAudioAndPruneFinishedEffects(false);
        if (null != PacketBuffer.field_k &&
          PacketBuffer.field_k.field_e) {
          DefencePlayerState.exitFullscreen(true);
          AccountLookupText.showOfflineNotice(4);
        }
        stackIn_5_1 = 123;
        stackIn_6_2 = (PacketBuffer.field_k != null);
        this.serviceFramework(stackIn_5_1, stackIn_6_2);
        if (ChatAndAccountNameSupport.field_b) {
          this.openStartupResourceArchives((byte) -123);
          ChatAndAccountNameSupport.field_b = false;
        }
        if (PasswordTextPainter.shouldShowStartupOrLogin((byte) -126)) {
          this.advanceAccountAndLoadingFlow(false);
          if (PasswordTextPainter.shouldShowStartupOrLogin((byte) -126)) {
            if (!GameReadinessSupport.isGameViewReady((byte) -117)) {
              return;
            }
            discarded$0 = this.loadGameAssets(false, (byte) 97);
            return;
          }
        }
        if (!DefenceRun.field_j) {
          EditableTextField.pollAccountDialogInput(false, CheckboxWidget.field_K);
          if (this.loadGameAssets(true, (byte) 97)) {
            DefenceRun.field_j = true;
          }
        } else {
          if (!ArchiveLoadStage.isSavedAchievementStateReady((byte) -72)) {
            PasswordValidator.pollSavedAchievements((byte) 118);
            if (ArchiveLoadStage.isSavedAchievementStateReady((byte) -72)) {
              MeshProjectionSupport.finishAccountDialogTransitions(-2027485778);
              ImageProducerRasterBuffer.initializeUnlockedMenuPages(0);
              if (5 == MenuPageState.field_c &&
                TextLayout.field_f == 0) {
                MenuPageState.field_c = 2;
                MenuPageTransitionSupport.transitionToMenuPage((byte) -96, 2, false);
              }
              if (MembershipArtworkSupport.isClientNoticeOpen((byte) 125)) {
                ReflectionCheckRequest.applyDefaultAccountUiTheme(8, ProxyAuthenticationRequiredException.field_d, true, RegistrationAgreementPane.field_I.field_B + RegistrationAgreementPane.field_I.field_E, 6, 6, RegistrationAgreementPane.field_I, RegistrationAgreementPane.field_I.field_E, (byte) 5, 320, 240, ParagraphTextPainter.field_f);
              }
            }
          } else {
            if (!MembershipArtworkSupport.isClientNoticeOpen((byte) 106)) {
              if (DialogMessagePane.requestReconnectAndCheckConnectionLostState(783)) {
                stackIn_31_1 = (null != PacketBuffer.field_k);
                var2 = this.pollAccountUiActions(stackIn_31_1, false);
                if (var2 == 1 ||
                  var2 == 2) {
                  if (null != PacketBuffer.field_k) {
                    DefencePlayerState.exitFullscreen(true);
                  }
                  if (2 == var2) {
                    GameMenuPage.openQuitPage(-106, AsyncUrlDownload.getActiveApplet((byte) -120));
                  }
                }
              } else {
                this.advanceMenuAndGameplay(false);
              }
            } else {
              if (StrongCacheEntry.field_r != 0) {
                this.advanceMenuAndGameplay(false);
              } else {
                var2 = TextFieldValidator.pollClientNoticeInput(0);
                if (var2 == 2) {
                  DefencePlayerState.exitFullscreen(true);
                } else {
                  if (var2 != 3) {
                    if (var2 == 4) {
                      GuestPlayState.returnToLoginAfterGuestPlay((byte) -110);
                    }
                  } else {
                    ReflectionCheckRequest.applyDefaultAccountUiTheme(8, ProxyAuthenticationRequiredException.field_d, true, RegistrationAgreementPane.field_I.field_E + RegistrationAgreementPane.field_I.field_B, 6, 6, RegistrationAgreementPane.field_I, RegistrationAgreementPane.field_I.field_E, (byte) 5, 320, 240, ParagraphTextPainter.field_f);
                  }
                }
                if (!MembershipArtworkSupport.isClientNoticeOpen((byte) 114)) {
                  GameMenuState.field_cb[MenuPageState.field_c].restoreDefaultOptionSelection(true, (byte) 93);
                }
              }
            }
          }
        }
        var2Lifetime1 = -59 / ((54 - param0) / 39);
        if (!GuestPlayState.isGuestPlay((byte) -70)) {
          while (true) {
            var3_ref_ha = (AchievementSubmission) (MouseWheelInput.field_b.removeFirst(0));
            if (var3_ref_ha == null) {
              break;
            }
            DefenceRun.queueAchievementSubmission(4, var3_ref_ha, (byte) -4);
          }
        }
        while (AsyncUrlDownload.pollIncomingGamePacket(FriendLookupAndAwardSupport.field_b, -16)) {
          this.dispatchCommonPacket((byte) -115);
        }
        ClientNetworkPump.flushOutgoingGamePackets(0, -1);
        if (ModalDialog.needsGameLogin(true)) {
          var3 = this.reconnectAndResendRequests(7);
          if (2 == var3) {
            ProxySocketConnector.enterConnectionLostState((byte) -121);
          }
        }
    }

    final static void initializeLogoRasterization(boolean param0) {
        int var1_int = 0;
        double var2 = 0.0;
        int var4 = 0;
        int var5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        var4 = field_D ? 1 : 0;
        try {
          if (param0) {
            field_C = (String) null;
          }
          TriangleRasterizerState.syncViewportToRasterClip();
          LogoRotationSupport.field_c = new int[260];
          WidgetStyleProperties.field_O = 11;
          for (var1_int = 0; var1_int < 256; var1_int++) {
            var2 = 15.0;
            LogoRotationSupport.field_c[var1_int] = (int)(Math.pow((double)((float)var1_int / 256.0f), var2) * 255.0);
          }
          var5 = 256;
          var1_intLifetime1 = var5;
          while (var5 < LogoRotationSupport.field_c.length) {
            LogoRotationSupport.field_c[var5] = 255;
            var5++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "OrbDefence.B(" + param0 + ')');
        }
    }

    private final void openStartupResourceArchives(byte param0) {
        if (PasswordTextPainter.field_x != null) {
          AccountRequestState.loadLocalizedGameText(PasswordTextPainter.field_x, (byte) 63);
          PasswordTextPainter.field_x = null;
          SoundCache.resetFrameTiming(113);
        }
        ClientNetworkPump.field_d = GameArchiveAndDisplayNameSupport.openGameResourceArchive(4, -32585);
        EnemyOrb.field_r = GameArchiveAndDisplayNameSupport.openGameResourceArchive(5, -32585);
        DefenceTileMap.field_q = GameArchiveAndDisplayNameSupport.openGameResourceArchive(6, -32585);
        AccountCreationResultPanel.field_hb = GameArchiveAndDisplayNameSupport.openGameResourceArchive(7, -32585);
        int var2 = 13 / ((-73 - param0) / 49);
        ContentTransitionDialog.field_N = GameArchiveAndDisplayNameSupport.openGameResourceArchive(8, -32585);
        LoginPacketSupport.field_c = GameArchiveAndDisplayNameSupport.openGameResourceArchive(9, -32585);
        MidiNoteMask.setMembershipBenefitsArchives(TilePathCandidate.field_b, -29608, GameAppletShell.field_d);
    }

    final static void decodeIndexedSpriteSheet(byte[] param0, byte param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_21_0 = 0;
        int stackIn_21_1 = 0;
        int stackIn_32_0 = 0;
        int stackIn_32_1 = 0;
        int stackIn_39_1 = 0;
        int stackIn_52_1 = 0;
        RuntimeException stackIn_57_0 = null;
        StringBuilder stackIn_57_1 = null;
        String stackIn_58_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        byte[] var9 = null;
        byte[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        PacketBuffer var17 = null;
        PacketBuffer var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        byte[] var22 = null;
        int stackIn_21_0Lifetime1;
        int stackIn_21_1Lifetime1;
        int stackIn_32_0Lifetime1;
        int stackIn_32_1Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        int var5Lifetime5;
        int var13Lifetime1;
        int var13Lifetime2;
        int var14Lifetime1;
        int var14Lifetime2;
        int var13Lifetime3;
        int stackIn_21_0Lifetime1Lifetime1;
        int stackIn_21_1Lifetime1Lifetime1;
        var16 = field_D ? 1 : 0;
        try {
          var17 = new PacketBuffer(param0);
          var18 = var17;
          var18.position = param0.length - 2;
          DialogMessagePane.field_K = var18.readUnsignedShort(98203176);
          AchievementSubmission.field_g = new boolean[DialogMessagePane.field_K];
          ClientFontResources.field_g = new int[DialogMessagePane.field_K];
          FullscreenAndDialogSupport.field_a = new int[DialogMessagePane.field_K];
          SpriteFrameWidths.field_b = new int[DialogMessagePane.field_K];
          ProxySocketConnector.field_i = new byte[DialogMessagePane.field_K][];
          IndexedSpritePixelPlanes.field_a = new byte[DialogMessagePane.field_K][];
          SpriteDecodeOffsetsAndPlatformState.field_a = new int[DialogMessagePane.field_K];
          var18.position = param0.length - (7 + 8 * DialogMessagePane.field_K);
          ModalDialog.field_B = var18.readUnsignedShort(98203176);
          var3 = -1 % ((-4 - param1) / 62);
          MusicPatchNode.field_r = var18.readUnsignedShort(98203176);
          var4 = (var18.readUnsignedByte((byte) 90) & 255) + 1;
          for (var5 = 0; DialogMessagePane.field_K > var5; var5++) {
            ClientFontResources.field_g[var5] = var17.readUnsignedShort(98203176);
          }
          for (var5Lifetime1 = 0; var5Lifetime1 < DialogMessagePane.field_K; var5Lifetime1++) {
            SpriteDecodeOffsetsAndPlatformState.field_a[var5Lifetime1] = var18.readUnsignedShort(98203176);
          }
          for (var5Lifetime2 = 0; DialogMessagePane.field_K > var5Lifetime2; var5Lifetime2++) {
            SpriteFrameWidths.field_b[var5Lifetime2] = var18.readUnsignedShort(98203176);
          }
          for (var5Lifetime3 = 0; DialogMessagePane.field_K > var5Lifetime3; var5Lifetime3++) {
            FullscreenAndDialogSupport.field_a[var5Lifetime3] = var18.readUnsignedShort(98203176);
          }
          var18.position = -(3 * (-1 + var4)) - 8 * DialogMessagePane.field_K + param0.length - 7;
          WhirlpoolHasher.field_g = new int[var4];
          var5Lifetime4 = 1;
          while (var5Lifetime4 < var4) {
            WhirlpoolHasher.field_g[var5Lifetime4] = var18.readUnsignedMedium((byte) -30);
            stackIn_21_0 = ~WhirlpoolHasher.field_g[var5Lifetime4];
            stackIn_21_1 = -1;
            if (stackIn_21_0 == stackIn_21_1) {
              WhirlpoolHasher.field_g[var5Lifetime4] = 1;
            }
            var5Lifetime4++;
          }
          var18.position = 0;
          var5Lifetime5 = 0;
          while (true) {
            stackIn_21_0Lifetime1 = ~var5Lifetime5;
            stackIn_21_1Lifetime1 = ~DialogMessagePane.field_K;
            if (stackIn_21_0Lifetime1 <= stackIn_21_1Lifetime1) {
              return;
            }
            {
              var6 = SpriteFrameWidths.field_b[var5Lifetime5];
              var7 = FullscreenAndDialogSupport.field_a[var5Lifetime5];
              var8 = var7 * var6;
              var21 = new byte[var8];
              var19 = var21;
              var9 = var19;
              IndexedSpritePixelPlanes.field_a[var5Lifetime5] = var21;
              var22 = new byte[var8];
              var20 = var22;
              var10 = var20;
              ProxySocketConnector.field_i[var5Lifetime5] = var22;
              var11 = 0;
              var12 = var18.readUnsignedByte((byte) 90);
              if ((1 & var12) == 0) {
                for (var13 = 0; var8 > var13; var13++) {
                  var9[var13] = var18.readByte(-20398);
                }
                if (((var12 & 2) != 0)) {
                  for (var13Lifetime3 = 0; var13Lifetime3 < var8; var13Lifetime3++) {
                    dupTemp$0 = var18.readByte(-20398);
                    var10[var13Lifetime3] = dupTemp$0;
                    var14 = dupTemp$0;
                    stackIn_21_0Lifetime1Lifetime1 = var11;
                    stackIn_21_1Lifetime1Lifetime1 = ~var14;
                    if (stackIn_21_1Lifetime1Lifetime1 == 0) {
                      stackIn_52_1 = 0;
                    } else {
                      stackIn_52_1 = 1;
                    }
                    var11 = stackIn_21_0Lifetime1Lifetime1 | stackIn_52_1;
                  }
                }
              } else {
                for (var13Lifetime1 = 0; var6 > var13Lifetime1; var13Lifetime1++) {
                  for (var14Lifetime1 = 0; var7 > var14Lifetime1; var14Lifetime1++) {
                    var9[var13Lifetime1 + var14Lifetime1 * var6] = var18.readByte(-20398);
                  }
                }
                if ((2 & var12) != 0) {
                  var13Lifetime2 = 0;
                  while (true) {
                    stackIn_32_0 = var13Lifetime2;
                    stackIn_32_1 = var6;
                    if (stackIn_32_0 >= stackIn_32_1) {
                      break;
                    }
                    for (var14Lifetime2 = 0; var14Lifetime2 < var7; var14Lifetime2++) {
                      dupTemp$1 = var18.readByte(-20398);
                      var10[var14Lifetime2 * var6 + var13Lifetime2] = dupTemp$1;
                      var15 = dupTemp$1;
                      stackIn_32_0Lifetime1 = var11;
                      stackIn_32_1Lifetime1 = ~var15;
                      if (stackIn_32_1Lifetime1 == 0) {
                        stackIn_39_1 = 0;
                      } else {
                        stackIn_39_1 = 1;
                      }
                      var11 = stackIn_32_0Lifetime1 | stackIn_39_1;
                    }
                    var13Lifetime2++;
                  }
                }
              }
            }
            AchievementSubmission.field_g[var5Lifetime5] = var11 != 0;
            var5Lifetime5++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_57_0 = var2;
          stackIn_57_1 = new StringBuilder().append("OrbDefence.I(");
          if (param0 == null) {
            stackIn_58_2 = "null";
          } else {
            stackIn_58_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_57_0), ((StringBuilder) (Object) stackIn_57_1).append(stackIn_58_2).append(',').append(param1).append(')').toString());
        }
    }

    public OrbDefence() {
    }

    final void disposeClient(int param0) {
        ClientResourceSupport.disposeAudioOutputs(-4062);
        if (param0 != 176400) {
          field_E = (String) null;
        }
        if (PacketBuffer.field_k != null) {
          DefencePlayerState.exitFullscreen(true);
        }
        AsyncUrlDownload.shutdownClientServices((byte) 63);
    }

    final void clearClientResources(boolean param0) {
        OrbDefence.clearStaticReferences((byte) -119);
        AchievementNotification.resetStaticState(96);
        IntrusiveDeque.clearStaticReferences(9);
        ActiveDefenceRunState.clearStaticReferences(71);
        ClientNoticeArtwork.clearStaticReferences(-1178583839);
        KeyboardListener.resetStaticState(118);
        MembershipArtworkSupport.clearStaticReferences((byte) -126);
        GameOutputPacketState.clearStaticReferences(param0);
        NetworkGameClient.clearStaticReferences(-97);
        ContextualClientException.clearStaticReferences(-10013);
        GameAppletShell.clearAppletCanvasReferences(13695);
        AsyncUrlDownload.clearStaticReferences(0);
        MouseInputListener.clearMouseListenerSupportText(8);
        MouseWheelInput.clearStaticReferences(121);
        SoftwareRasterizer.clearStaticReferences();
        ResourceArchive.clearStaticReferences(false);
        BitmapFont.clearStaticReferences();
        StartupMeshAndSettingsSupport.clearStartupMeshReferences(true);
        GuestPlayState.clearGuestPlaySupportReferences((byte) -87);
        PacketBuffer.clearDeclaredStaticReferences(10);
        ClientClockAndIntroState.resetStaticState(-5046);
        HandshakeAndMouseInputState.resetStaticState((byte) -77);
        GamePacketAndEffectsSupport.clearStaticReferences(true);
        SpritePaletteDecodeState.clearStaticReferences((byte) 23);
        RasterColorAndConnectionSupport.clearStaticReferences(false);
        AccountModalState.clearStaticReferences(63);
        MembershipBenefitsScreen.clearStaticReferences((byte) -64);
        MenuRasterAndAnimationSupport.clearStaticReferences((byte) 24);
        AccountNameAndContactState.clearStaticReferences(117);
        ChatMessage.clearStaticReferences((byte) -123);
        SpriteFrameWidths.clearStaticReferences(-122);
        AccountDialogAndAgeSupport.resetStaticState(-20008);
        FrameTimer.clearStaticReferences((byte) -14);
        RasterBuffer.resetStaticState((byte) -27);
        StagedArchiveLoader.clearStaticReferences(124);
        FullscreenFocusCanvas.clearStaticReferences(29967);
        ViewportSizingController.clearStaticReferences((byte) 65);
        SoundCache.clearStaticReferences(13461);
        GameMenuPage.clearStaticReferences(-92);
        DefenceGameView.clearStaticReferences((byte) 15);
        FrameClockAndArchiveSupport.clearStaticReferences((byte) 50);
        ArchiveNetworkClient.clearStaticReferences(1);
        DiskCacheWorker.clearSocketConnectorReferences(-122);
        ArchiveSourceManager.clearStaticReferences(param0);
        BufferedRandomAccessFile.clearCommonInterfaceReferences((byte) 78);
        BufferedSocket.clearStaticReferences((byte) -95);
        IntrusiveNode.clearStaticReferences(40);
        MidiPcmStream.resetStaticState(116);
        IntrusiveNodeHashTable.clearStaticReferences(1);
        MusicPatchNode.resetStaticState(22);
        MidiFileReader.clearStaticReferences();
        MusicPatchPcmStream.clearDeclaredStaticReferences(79);
        AudioOutput.clearStaticReferences();
        CrossfadingMidiPcmStream.clearStaticReferences(true);
        ClientResourceSupport.clearClientResourceReferences((byte) 29);
        MenuSelectionInput.clearStaticReferences(true);
        NineSliceFrame.clearStaticReferences(param0);
        SharedInterfaceResources.clearGameResourceReferences(5);
        AppletRuntimeState.clearStaticReferences((byte) -94);
        ClientInputAndNoticeResources.resetStaticState(-32311);
        ConnectionDialogSupport.clearStaticReferences((byte) -115);
        ArchiveIndex.clearStaticReferences(100);
        GzipDecompressor.clearStaticReferences(1000000);
        ArchiveProvider.clearStaticReferences((byte) 9);
        AccountNameAndLevelPreviewSupport.clearStaticReferences(1280);
        MeshProjectionSupport.clearMeshAndAccountResources((byte) -107);
        AppletBrowserSupport.clearBrowserSupportReferences((byte) -80);
        ModalDialogHost.releaseDeclaredStaticReferences(-79);
        AccountCreationResultPanel.resetDeclaredStaticReferences(11285);
        ProgressDialog.clearStaticReferences(false);
        StandardContentDialog.resetStaticState(-1);
        ProgressMessageDialog.resetStaticState((byte) -94);
        AccountRegistrationPanel.clearStaticReferences(!param0 ? true : false);
        LoginPanel.clearLoginFormReferences(-100);
        DisplayNameSelectionPanel.resetStaticState(!param0 ? true : false);
        AccountLookupText.clearStaticReferences((byte) 107);
        WidgetTheme.clearStaticReferences(13756);
        StartupMeshesAndDisplayCapabilities.clearStaticReferences(-1459);
        SynthesizerVoice.clearStaticReferences();
        VorbisSample.clearStaticReferences();
        VorbisFloor.clearStaticReferences();
        AccountInterfaceSupport.resetStaticState((byte) -30);
        DualLinkNode.clearDeclaredStaticReferences((byte) -128);
        IndexedSpriteState.clearStaticReferences((byte) 125);
        GameReadinessSupport.clearStaticReferences((byte) 126);
        DefenceRun.clearRunResources((byte) -69);
        IntrusiveDequeCursor.clearDeclaredStaticReferences(125);
        EnemyOrb.clearStaticReferences((byte) -19);
        DefencePlayerState.clearStaticReferences((byte) -98);
        DefenceTileMap.clearStaticReferences((byte) 119);
        SpriteGeometry.clearDeclaredStaticReferences(-31028);
        GameSocketAndNoticeTextSupport.clearStaticReferences(true);
        ResourceOrb.clearDeclaredStaticReferences(384);
        BitPacketBuffer.clearStaticReferences(false);
        SpriteDecodeOffsetsAndPlatformState.clearStaticReferences((byte) -69);
        LockedLevelAndStartupSupport.clearLockedLevelMessage(-25829);
        CanvasRenderingSupport.clearStaticReferences(-2079);
        AppletSessionCookieSupport.clearStaticReferences(-21248);
        FixedPointCosineSupport.clearStaticReferences(127);
        LoginCredentialKind.clearStaticReferences((byte) -102);
        MenuTransitionDither.clearStaticReferences();
        IsaacRandom.clearStaticReferences((byte) -77);
        WhirlpoolLookupTables.clearStaticReferences(-16996);
        PcmOutputWorker.clearStaticReferences((byte) 90);
        SocketArchiveNetworkClient.clearStaticReferences((byte) 29);
        SecondaryNodeDeque.resetStaticState(0);
        NetworkArchiveRequest.clearStaticReferences((byte) 61);
        DiskArchiveRequest.clearStaticReferences((byte) -99);
        CachedArchiveSource.clearDeclaredStaticReferences((byte) -102);
        BoundedRandomAccessFile.clearStaticReferences(128);
        IndexedSpritePixelPlanes.clearStaticReferences(-128);
        ArchiveRequest.releaseDeclaredStaticReferences((byte) -90);
        ClientFontResources.clearStaticReferences(0);
        FullscreenStatusDialog.resetStaticState(true);
        DefaultTextWidgetRenderer.clearStaticReferences(true);
        TriangleRasterizerState.clearStaticReferences();
        GameSocketState.clearStaticReferences((byte) 73);
        MeshMaterial.clearStaticReferences(false);
        StartupMesh.clearStaticReferences(100);
        FullscreenAndDialogSupport.clearStaticReferences((byte) 98);
        LoginPacketSupport.clearStaticReferences(104);
        SavedAchievementState.clearStaticReferences(-17303);
        FriendLookupAndAwardSupport.resetStaticState(2);
        GuestLoginAndTutorialState.clearStaticReferences(17);
        AccountNameAndSpriteSupport.clearStaticReferences(-415277564);
        ActiveCanvasSupport.clearStaticReferences(-9698);
        WidgetStyleProperties.clearStyleSupportReferences((byte) 7);
        SecondaryNodeHashTable.clearStaticReferences((byte) -112);
        DelegatingCanvas.clearStaticReferences((byte) 3);
        ClientNetworkPump.clearStaticReferences(-21000);
        ByteStorage.clearStaticReferences(14);
        Bzip2Decompressor.clearStaticReferences();
        Bzip2State.clearStaticReferences(16);
        ReflectionCheckRequest.clearStaticReferences(true);
        ByteArrayPoolSupport.clearProgressSupportReferences(109);
        GameArchiveAndDisplayNameSupport.clearStaticReferences((byte) -122);
        CrossCheckboxPainter.clearStaticReferences(1);
        StatefulWidgetPainter.clearStaticReferences((byte) 64);
        CircularSliderPainter.clearStaticReferences(false);
        TickSliderPainter.clearStaticReferences(22499);
        TextLayout.clearStaticReferences(0);
        UiWidget.clearDeclaredStaticReferences(-75);
        InteractiveWidget.resetStaticState(99);
        SingleChildWidgetContainer.clearStaticReferences((byte) 81);
        ResizableModalDialog.releaseDeclaredStaticReferences(-15640);
        ModalDialog.clearDeclaredStaticReferences((byte) 87);
        DequeWidgetContainer.clearStaticReferences((byte) -95);
        DefaultWidgetThemeSupport.clearStaticReferences(24);
        MenuPageState.clearStaticReferences(-17218);
        QuickChatPhrase.clearDeclaredStaticReferences(-12563);
        MenuPageTransitionSupport.clearStaticReferences((byte) 126);
        QuickChatPhraseLoader.clearStaticReferences((byte) -59);
        WeightedLruCache.clearStaticReferences(2867);
        LogoRotationSupport.resetStaticState(0);
        HuffmanDecoder.clearStaticReferences(0);
        WidgetThemeState.clearStaticReferences(114);
        CredentialPacketBuffer.clearStaticReferences(-12150);
        ProxyAuthenticationRequiredException.clearStaticReferences(48);
        NanoFrameTimer.clearDeclaredStaticReferences((byte) -22);
        ImageProducerRasterBuffer.clearRasterBufferSupportReference((byte) 68);
        DisplayMode.clearStaticReferences(-101);
        MidiNoteMask.clearMidiMaskSupportReference(12);
        MenuOrbAnimation.clearMenuAnimationReferences((byte) -87);
        PendingTurretShot.clearStaticReferences((byte) 104);
        TilePathMinHeap.clearStaticReferences(0);
        LoginPasswordSupport.resetStaticState(-5);
        WidgetTooltipState.clearVictoryMessage((byte) 126);
        WorldParticle.clearDeclaredStaticReferences(5);
        WhirlpoolHasher.clearLoginSupportReferences((byte) 116);
        MusicPatchEnvelope.clearSharedMusicPatchReferences(-127);
        LabeledWidgetContainer.releaseDeclaredStaticReferences(-115);
        ValidatedTextField.clearHighscoreDialogReferences(119);
        EditableTextField.clearSharedTextSupportReferences(1);
        ContentTransitionDialog.discardDeclaredStaticReferences(0);
        StripedProgressWidget.clearStaticReferences((byte) 120);
        NameSuggestionsPanel.releaseDeclaredStaticReferences(29858);
        RichTextWidget.releaseDeclaredStaticReferences(-3213);
        ValidationStatusWidget.discardDeclaredStaticReferences(79);
        CheckboxWidget.clearStaticReferences((byte) -83);
        TextFieldValidator.clearTextValidatorReferences(-104);
        FriendListAndLoginState.clearStaticReferences((byte) -83);
        RegistrationAgreementPane.resetStaticState((byte) -19);
        TickSliderWidget.clearStaticReferences((byte) -13);
        SoundFilter.clearStaticReferences();
        TilePathCandidate.clearStaticReferences(-99);
        ChatAndAccountNameSupport.clearChatSupportReferences(param0);
        GameMenuState.clearMenuAndArchiveReferences(8864);
        MembershipScreenshotPreview.clearScreenshotPreviewText(139);
        AccountNameAndMenuTextSupport.clearSharedSpriteReference(false);
        LoginFormAndWidgetSupport.clearStaticReferences(1);
        RichTextLayout.clearDeclaredStaticReferences(0);
        GrowableIntArray.clearStartupStatusReferences((byte) -58);
        DraggableWidgetContainer.clearDeclaredStaticReferences((byte) -119);
        DropTargetWidgetContainer.releaseDeclaredStaticReferences(21006);
        QuickChatParameterType.clearStaticReferences(50);
        IterableNodeHashTable.clearStaticReferences(-1);
        DualLinkDeque.clearStaticReferences(param0);
        WeightedCacheEntry.clearDeclaredStaticReferences(127);
        StrongCacheEntry.releaseDeclaredStaticReferences(96);
        ProxySocketConnector.clearStaticReferences(-77);
        LoadingDialogSupport.clearStaticReferences(-127);
        NodeHashTableIterator.clearStaticReferences(-1);
        DualLinkDequeIterator.resetStaticState(false);
        HighscoreTable.clearHighscoreTableResources(false);
        HighscoreSubmission.clearStaticReferences(false);
        LookupResponseEntry.clearStaticReferences(119);
        TrackedSoundEffect.clearStaticReferences(true);
        PendingValueRequest.clearValueRequestSupportReferences((byte) 86);
        ThreeSliceButtonPainter.clearStaticReferences((byte) -108);
        ParagraphTextPainter.clearClientDialogReferences(4784);
        PasswordTextPainter.clearStaticReferences(-123);
        FocusedCheckboxPainter.clearStaticReferences(-8601);
        AlphaWidgetContainer.releaseDeclaredStaticReferences(37);
        SocialContactEntry.clearDisplayNameSelectionPanelReference(67);
        PendingRankingRequest.clearStaticReferences((byte) -128);
        ArchiveLoadStage.clearStaticReferences(true);
        SavedAchievementRequest.clearStaticReferences(!param0 ? true : false);
        AchievementSubmission.clearStaticReferences((byte) 99);
        AccountRequestState.releaseStatics(8);
        AccountServiceResult.clearStaticReferences(-28342);
        AccountNameValidationResult.clearStaticReferences((byte) -67);
        GameConnectionPhase.clearStaticReferences(-127);
        TimedIncomingPacket.clearStartupProgressReferences(31);
        DialogMessagePane.clearDeclaredStaticReferences((byte) 122);
        RememberedLoginMethod.clearStaticReferences(76);
        UsernameLoginCredentials.clearStaticReferences(-26268);
        EmailLoginCredentials.resetStaticState(-93);
        FullscreenNoticeType.clearStaticReferences(100);
        RasterStateSnapshot.clearDeclaredStaticReferences(95);
        PendingIntegerLookup.clearStaticReferences((byte) 125);
        PendingLookupUpdate.clearDeclaredStaticReferences(32);
        PendingBinarySubmission.clearDeclaredStaticReferences(-26818);
        PendingServiceRequest.clearStaticReferences(param0);
        WidgetStyleLayer.clearWidgetStyleTextReferences((byte) -105);
        TextLineMetrics.clearWidgetStyleReferences(-1);
        AccountNameAvailabilityValidator.clearStaticReferences((byte) -97);
        PasswordValidator.resetStaticState((byte) -15);
        EmailFormatValidator.resetStaticState(-24392);
        ConfirmedEmailAvailabilityValidator.clearNameValidationReferences(-1);
        AgeValidator.clearDeclaredStaticReferences(-1);
        MatchingFieldValidator.clearStaticReferences((byte) -41);
        ClientNoticeText.clearStaticReferences(false);
        TextHotspotBounds.clearStaticReferences((byte) 83);
        LoginDialogSupport.clearStaticReferences(-96);
        DebouncedFieldValidator.clearStaticReferences(7312);
        EmailValidationError.clearStaticReferences((byte) -14);
        this.field_n = null;
    }

    final void renderClientFrame(byte param0) {
        int stackIn_39_0 = 0;
        boolean stackIn_40_1 = false;
        int var3_int;
        AchievementNotification var3;
        int var4;
        int var5;
        int var6;
        java.awt.Canvas var7;
        var6 = field_D ? 1 : 0;
        var7 = ActiveCanvasSupport.getActiveCanvas((byte) 114);
        if (PasswordTextPainter.shouldShowStartupOrLogin((byte) -126)) {
          WhirlpoolLookupTables.drawStartupOrLoginFrame((byte) -54, var7, IntrusiveDequeCursor.isFullscreenOrFixedDisplay(false));
          return;
        }
        if (!DefenceRun.field_j) {
          PasswordValidator.drawReconnectProgressFrame(0, var7);
          return;
        }
        if (!ArchiveLoadStage.isSavedAchievementStateReady((byte) -72)) {
          TilePathCandidate.setStartupProgressText(100.0f, ArchiveNetworkClient.field_i, (byte) 113);
          PasswordValidator.drawReconnectProgressFrame(0, var7);
          return;
        }
        SoftwareRasterizer.clearRaster();
        if (~ValidationStatusWidget.field_S != ~MenuPageState.field_c) {
          if (5 <= RichTextWidget.field_O) {
            if (ValidationStatusWidget.field_S != -1) {
              if (ValidationStatusWidget.field_S == 1 &&
                SecondaryNodeDeque.field_f != null) {
                SecondaryNodeDeque.field_f.drawDefenceGame(2, false);
              }
              GameMenuState.field_cb[ValidationStatusWidget.field_S].drawMenuPage((byte) -119);
            } else {
              SecondaryNodeDeque.field_f.drawDefenceGame(2, false);
            }
            MenuTransitionDither.drawDitheredTransition(10 - RichTextWidget.field_O, 0, MenuTransitionDither.field_a);
          } else {
            if (MenuPageState.field_c != -1) {
              if (MenuPageState.field_c == 1 &&
                null != SecondaryNodeDeque.field_f) {
                SecondaryNodeDeque.field_f.drawDefenceGame(2, false);
              }
              GameMenuState.field_cb[MenuPageState.field_c].drawMenuPage((byte) -120);
            } else {
              SecondaryNodeDeque.field_f.drawDefenceGame(2, false);
            }
            MenuTransitionDither.drawDitheredTransition(RichTextWidget.field_O, 0, MenuTransitionDither.field_a);
          }
        } else {
          if (-1 != MenuPageState.field_c) {
            if (MenuPageState.field_c == 1 &&
              SecondaryNodeDeque.field_f != null) {
              SecondaryNodeDeque.field_f.drawDefenceGame(2, false);
            }
            GameMenuState.field_cb[MenuPageState.field_c].drawMenuPage((byte) 6);
          } else {
            SecondaryNodeDeque.field_f.drawDefenceGame(2, true);
          }
        }
        if (MembershipArtworkSupport.isClientNoticeOpen((byte) 124)) {
          SoftwareRasterizer.darkenRectangleHalf(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_l);
          BoundedRandomAccessFile.drawNoticeWithSpriteFrame(4 + DefenceRun.field_w[0].field_o, DefenceRun.field_w[0].field_k + 4, false, DefenceRun.field_w);
        }
        if (StrongCacheEntry.field_r != 0) {
          var3_int = 256 * RichTextWidget.field_O / 10;
          if (var3_int > 0) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_f, SoftwareRasterizer.field_l, 0, var3_int);
          }
        }
        if (DialogMessagePane.requestReconnectAndCheckConnectionLostState(783) &&
          !MembershipArtworkSupport.isClientNoticeOpen((byte) 101)) {
          stackIn_39_0 = 82;
          if (null == PacketBuffer.field_k) {
            stackIn_40_1 = EmailFormatValidator.field_o;
          } else {
            stackIn_40_1 = true;
          }
          FramedTextPainter.drawModalOverlayWithIntGuard(stackIn_39_0, stackIn_40_1);
        }
        if (2 <= AccountRequestState.field_d) {
          RegistrationAgreementPane.field_I.drawString(Integer.toString(ReflectionCheckRequest.field_f), 20, 20, 16777215, 1);
        }
        if (param0 >= -72) {
          field_C = (String) null;
        }
        var3 = (AchievementNotification) (ResourceOrb.field_r.beginForward((byte) 120));
        if (var3 != null) {
          var5 = StrongCacheEntry.field_x;
          if (var5 >= 80) {
            if (var5 < 230) {
              var4 = 96;
            } else {
              var4 = 96 + (300 + (160 - 2 * var5));
            }
          } else {
            var4 = 96 + 2 * (-80 + var5);
          }
          SoftwareRasterizer.fillCircleAlpha(var4, 417, 57, 16777215, 64);
          SoftwareRasterizer.fillCircleAlpha(var4, 417, 56, 16777215, 128);
          SoftwareRasterizer.fillCircleAlpha(var4, 417, 55, 16777215, 192);
          SoftwareRasterizer.fillCircleAlpha(var4, 417, 54, 0, 255);
          RichTextLayout.field_o[var3.field_k].drawHalfSize(var4 - 32, 370);
          RegistrationAgreementPane.field_I.drawCentred(HighscoreTable.field_j[var3.field_k], var4 - 1, 440 + RegistrationAgreementPane.field_I.field_H, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(HighscoreTable.field_j[var3.field_k], var4, RegistrationAgreementPane.field_I.field_H + 439, 0, 0);
          RegistrationAgreementPane.field_I.drawCentred(HighscoreTable.field_j[var3.field_k], var4, 440 + RegistrationAgreementPane.field_I.field_H, 15610879, -1);
        }
        AchievementNotification.drawRasterToCanvas(0, (byte) -83, 0, var7);
        return;
    }

    final void initializeClient(byte param0) {
        this.initializeFramework(false, (byte) 88, 10, 3, 1, 0, 2, 60);
        int var3 = 112 / ((param0 + 4) / 39);
        MidiPcmStream var2 = new MidiPcmStream();
        var2.setChannelProgram(128, 9, (byte) 125);
        HighscoreTable.initializeMidiAudioOutput(22050, var2, true, 1024, (java.awt.Component) ((Object) GameAppletShell.field_f), SpriteDecodeOffsetsAndPlatformState.field_c);
        MusicPatchNode.field_C = 16777215;
        AccountNameAndContactState.field_e = 15632639;
        FixedPointCosineSupport.field_c = 16777215;
        this.configureOptionalPacketHandlers(false, true, true, false, false);
    }

    private final boolean loadGameAssets(boolean param0, byte param1) {
        int[] array$1 = null;
        int var4_int = 0;
        int var7_int = 0;
        int var3;
        int[] var3_ref_int__;
        IndexedSprite[] var4;
        int[] var5;
        int var6;
        RgbSprite[] var6_ref_hj__;
        RgbSprite var7;
        int var9;
        int[] var10;
        int[] var11;
        RgbSprite var12;
        RgbSprite var13;
        int[] var14;
        int var3Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        var9 = field_D ? 1 : 0;
        WidgetTheme.initializeMenuOptionLabels(param1 ^ 20);
        if (null != DefenceTileMap.field_q) {
          if (TilePathCandidate.field_b.ensureIndexLoaded(-1) &&
            TilePathCandidate.field_b.tryLoadGroupByName((byte) 102, "basic")) {
            if (!TilePathCandidate.field_b.tryLoadGroupByName((byte) 99, "arialbold14")) {
              TilePathCandidate.setStartupProgressText(4.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(TextFieldValidator.field_e, TilePathCandidate.field_b, -14416, ProxyAuthenticationRequiredException.field_a, "arialbold14"), (byte) 118);
              return false;
            }
            if (GameAppletShell.field_d.ensureIndexLoaded(-1) &&
              GameAppletShell.field_d.tryLoadGroupByName((byte) 121, "arialbold14")) {
              if (!TilePathCandidate.field_b.tryLoadGroupByName((byte) 81, "arial13")) {
                TilePathCandidate.setStartupProgressText(4.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(TextFieldValidator.field_e, TilePathCandidate.field_b, param1 - 14513, ProxyAuthenticationRequiredException.field_a, "arial13"), (byte) 112);
                return false;
              }
              if (GameAppletShell.field_d.ensureIndexLoaded(param1 - 98) &&
                GameAppletShell.field_d.tryLoadGroupByName((byte) -84, "arial13")) {
                if (DefenceTileMap.field_q.ensureIndexLoaded(-1) &&
                  DefenceTileMap.field_q.tryLoadAllGroups(7715)) {
                  if (AccountCreationResultPanel.field_hb.ensureIndexLoaded(-1) &&
                    AccountCreationResultPanel.field_hb.tryLoadAllGroups(7715)) {
                    if (ContentTransitionDialog.field_N.ensureIndexLoaded(-1) &&
                      ContentTransitionDialog.field_N.tryLoadAllGroups(param1 + 7618)) {
                      if (LoginPacketSupport.field_c.ensureIndexLoaded(-1) &&
                        LoginPacketSupport.field_c.tryLoadAllGroups(param1 + 7618)) {
                        if (ClientNetworkPump.field_d.ensureIndexLoaded(-1) &&
                          ClientNetworkPump.field_d.tryLoadAllGroups(7715)) {
                          if (EnemyOrb.field_r.ensureIndexLoaded(param1 ^ -98) &&
                            EnemyOrb.field_r.tryLoadAllGroups(param1 + 7618)) {
                            TilePathCandidate.setStartupProgressText(65.0f, WorldParticle.field_i, (byte) 122);
                            this.renderClientFrame((byte) -80);
                            if (!param0) {
                              return false;
                            }
                            IntrusiveNodeHashTable.field_a = new PcmSample[60];
                            MeshProjectionSupport.finishAccountDialogTransitions(param1 - 2027485875);
                            AccountNameAndLevelPreviewSupport.field_b = new SoundCache(DefenceTileMap.field_q, AccountCreationResultPanel.field_hb);
                            IntrusiveNodeHashTable.field_a[0] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_select_menu_item").toPcmSample();
                            IntrusiveNodeHashTable.field_a[30] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_mouseover_options").toPcmSample();
                            IntrusiveNodeHashTable.field_a[1] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_place_turret_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[2] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_select_turret").toPcmSample();
                            IntrusiveNodeHashTable.field_a[3] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_upgrade_turret").toPcmSample();
                            IntrusiveNodeHashTable.field_a[5] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_fast_blast_1").toPcmSample();
                            IntrusiveNodeHashTable.field_a[10] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_chain_shot_1").toPcmSample();
                            IntrusiveNodeHashTable.field_a[15] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_big_shot_1").toPcmSample();
                            IntrusiveNodeHashTable.field_a[20] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_ice_shot_1").toPcmSample();
                            IntrusiveNodeHashTable.field_a[25] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_beam_blast_1").toPcmSample();
                            IntrusiveNodeHashTable.field_a[6] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_fast_blast_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[11] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_chain_shot_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[16] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_big_shot_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[21] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_ice_shot_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[26] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_beam_blast_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[7] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_fast_blast_3").toPcmSample();
                            IntrusiveNodeHashTable.field_a[12] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_chain_shot_3").toPcmSample();
                            IntrusiveNodeHashTable.field_a[17] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_big_shot_3").toPcmSample();
                            IntrusiveNodeHashTable.field_a[22] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_ice_shot_3").toPcmSample();
                            IntrusiveNodeHashTable.field_a[27] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_beam_blast_3").toPcmSample();
                            IntrusiveNodeHashTable.field_a[8] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_fast_blast_4").toPcmSample();
                            IntrusiveNodeHashTable.field_a[13] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_chain_shot_4").toPcmSample();
                            IntrusiveNodeHashTable.field_a[18] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_big_shot_4").toPcmSample();
                            IntrusiveNodeHashTable.field_a[23] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_ice_shot_4").toPcmSample();
                            IntrusiveNodeHashTable.field_a[28] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_beam_blast_4").toPcmSample();
                            IntrusiveNodeHashTable.field_a[9] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_fast_blast_5").toPcmSample();
                            IntrusiveNodeHashTable.field_a[14] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_chain_shot_5").toPcmSample();
                            IntrusiveNodeHashTable.field_a[19] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_big_shot_5").toPcmSample();
                            IntrusiveNodeHashTable.field_a[24] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_ice_shot_5").toPcmSample();
                            IntrusiveNodeHashTable.field_a[29] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_beam_blast_5").toPcmSample();
                            IntrusiveNodeHashTable.field_a[44] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_start_game").toPcmSample();
                            IntrusiveNodeHashTable.field_a[45] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_end_game").toPcmSample();
                            IntrusiveNodeHashTable.field_a[46] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_display_wave_message").toPcmSample();
                            IntrusiveNodeHashTable.field_a[47] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_remove_wave_message").toPcmSample();
                            IntrusiveNodeHashTable.field_a[49] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_norb_death_1").toPcmSample();
                            IntrusiveNodeHashTable.field_a[50] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_norb_death_2").toPcmSample();
                            IntrusiveNodeHashTable.field_a[51] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_norb_death_3").toPcmSample();
                            IntrusiveNodeHashTable.field_a[52] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_norb_death_4").toPcmSample();
                            IntrusiveNodeHashTable.field_a[53] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_norb_death_5").toPcmSample();
                            IntrusiveNodeHashTable.field_a[54] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "Orb_defence_norb_boss_death").toPcmSample();
                            IntrusiveNodeHashTable.field_a[55] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_destroy_orb").toPcmSample();
                            IntrusiveNodeHashTable.field_a[56] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_barrier_initialise").toPcmSample();
                            IntrusiveNodeHashTable.field_a[59] = SynthesizedSoundEffect.loadByName(DefenceTileMap.field_q, "", "orb_defence_barrier_explode").toPcmSample();
                            DefenceTileMap.field_q = null;
                            SoundCache.resetFrameTiming(39);
                            return false;
                          }
                          TilePathCandidate.setStartupProgressText(55.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(TextFieldValidator.field_e, EnemyOrb.field_r, param1 ^ -14383, ProxyAuthenticationRequiredException.field_a, ""), (byte) 105);
                          return false;
                        }
                        TilePathCandidate.setStartupProgressText(45.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(SingleChildWidgetContainer.field_z, ClientNetworkPump.field_d, param1 - 14513, AlphaWidgetContainer.field_B, ""), (byte) 120);
                        return false;
                      }
                      TilePathCandidate.setStartupProgressText(40.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(AchievementSubmission.field_l, LoginPacketSupport.field_c, -14416, LoginDialogSupport.field_a, ""), (byte) 112);
                      return false;
                    }
                    TilePathCandidate.setStartupProgressText(30.0f, MidiNoteMask.formatArchiveGroupProgressById(ContentTransitionDialog.field_N, UsernameLoginCredentials.field_d, RasterColorAndConnectionSupport.field_c, 0, -93), (byte) 113);
                    return false;
                  }
                  TilePathCandidate.setStartupProgressText(20.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(LookupResponseEntry.field_b, AccountCreationResultPanel.field_hb, -14416, HighscoreSubmission.field_u, ""), (byte) 111);
                  return false;
                }
                TilePathCandidate.setStartupProgressText(10.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(LookupResponseEntry.field_b, DefenceTileMap.field_q, -14416, HighscoreSubmission.field_u, ""), (byte) 114);
                return false;
              }
              TilePathCandidate.setStartupProgressText(5.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(TextFieldValidator.field_e, GameAppletShell.field_d, -14416, ProxyAuthenticationRequiredException.field_a, "arial13"), (byte) 122);
              return false;
            }
            TilePathCandidate.setStartupProgressText(5.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(TextFieldValidator.field_e, GameAppletShell.field_d, -14416, ProxyAuthenticationRequiredException.field_a, "arialbold14"), (byte) 113);
            return false;
          }
          TilePathCandidate.setStartupProgressText(3.0f, TextLineMetrics.formatArchiveGroupLoadingProgress(SingleChildWidgetContainer.field_z, TilePathCandidate.field_b, param1 - 14513, AlphaWidgetContainer.field_B, "basic"), (byte) 120);
          return false;
        }
        if (null != AccountCreationResultPanel.field_hb) {
          TilePathCandidate.setStartupProgressText(70.0f, WorldParticle.field_i, (byte) 120);
          this.renderClientFrame((byte) -82);
          IntrusiveNodeHashTable.field_a[31] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_normo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[32] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_swarmo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[33] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_zoomo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[34] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_tougho_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[35] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_flybo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[36] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_bombo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[37] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_blambo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[38] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_irono_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[39] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_awesomeo_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[40] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_sneako_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[41] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_splitto_boss_arrive").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[57] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_Barrier_Norb_Electrocute").decodeAllToPcm();
          IntrusiveNodeHashTable.field_a[58] = VorbisSample.loadByName(AccountCreationResultPanel.field_hb, "", "orb_defence_Electro_Turret_shoot").decodeAllToPcm();
          AccountCreationResultPanel.field_hb = null;
          SoundCache.resetFrameTiming(param1 - 8);
          return false;
        }
        if (LoginPacketSupport.field_c != null) {
          AccountLookupText.field_b = new MusicTrack[15];
          TilePathCandidate.setStartupProgressText(75.0f, FullscreenAndDialogSupport.field_e, (byte) 125);
          this.renderClientFrame((byte) -116);
          AccountLookupText.field_b[0] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_1_construction");
          AccountLookupText.field_b[1] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_1_waves");
          AccountLookupText.field_b[2] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_1_boss");
          AccountLookupText.field_b[3] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_2_construction");
          AccountLookupText.field_b[4] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_2_waves");
          AccountLookupText.field_b[5] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_2_boss");
          AccountLookupText.field_b[6] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_3_construction");
          AccountLookupText.field_b[7] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_3_waves");
          AccountLookupText.field_b[8] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_3_boss");
          AccountLookupText.field_b[9] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_4_construction");
          AccountLookupText.field_b[10] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_4_waves");
          AccountLookupText.field_b[11] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_level_4_boss");
          AccountLookupText.field_b[12] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_titlescreen_1");
          AccountLookupText.field_b[14] = MusicTrack.load(LoginPacketSupport.field_c, "", "Orb_defence_gameover");
          LoginPacketSupport.field_c = null;
          SoundCache.resetFrameTiming(param1 - 71);
          return false;
        }
        if (ContentTransitionDialog.field_N != null) {
          for (var3 = 0; 15 > var3; var3++) {
            if (null != AccountLookupText.field_b[var3] &&
              !MenuSelectionInput.field_c.prepareTrackSamples(ContentTransitionDialog.field_N, AccountNameAndLevelPreviewSupport.field_b, (byte) 31, AccountLookupText.field_b[var3], 176400)) {
              SoundCache.resetFrameTiming(param1 ^ 0);
              return false;
            }
          }
          MenuSelectionInput.field_c.releasePatchSampleIds((byte) 27);
          ContentTransitionDialog.field_N = null;
          AccountNameAndLevelPreviewSupport.field_b = null;
          SoundCache.resetFrameTiming(64);
          return false;
        }
        if (null != TilePathCandidate.field_b) {
          TilePathCandidate.setStartupProgressText(90.0f, IterableNodeHashTable.field_c, (byte) 119);
          this.renderClientFrame((byte) -113);
          DelegatingCanvas.field_d = LoginCredentialKind.loadFirstBitmapSpriteByName(TilePathCandidate.field_b, "unachieved", 45, "basic");
          WorldParticle.field_n = LoginCredentialKind.loadFirstBitmapSpriteByName(TilePathCandidate.field_b, "locked", -90, "basic");
          ClientNoticeArtwork.field_b = LoginCredentialKind.loadFirstBitmapSpriteByName(TilePathCandidate.field_b, "orbcoin", 105, "basic");
          WidgetTooltipState.alignSpriteCanvasToFourPixels(2408, DelegatingCanvas.field_d);
          WidgetTooltipState.alignSpriteCanvasToFourPixels(param1 ^ 2313, WorldParticle.field_n);
          WidgetTooltipState.alignSpriteCanvasToFourPixels(param1 ^ 2313, ClientNoticeArtwork.field_b);
          RegistrationAgreementPane.field_I = ConfirmedEmailAvailabilityValidator.loadBinaryBitmapFontByName("", "arialbold14", param1 - 202, GameAppletShell.field_d, TilePathCandidate.field_b);
          ClientFontResources.field_c = ConfirmedEmailAvailabilityValidator.loadBinaryBitmapFontByName("", "arial13", 90, GameAppletShell.field_d, TilePathCandidate.field_b);
          GameAppletShell.field_d = null;
          TilePathCandidate.field_b = null;
          SoundCache.resetFrameTiming(param1 ^ 59);
          return false;
        }
        if (null == ClientNetworkPump.field_d) {
          if (BoundedRandomAccessFile.initializeMenuPageLayouts(10489)) {
            for (var3Lifetime1 = 0; var3Lifetime1 < 9; var3Lifetime1++) {
              GameMenuState.field_cb[var3Lifetime1] = new GameMenuPage(var3Lifetime1);
            }
            MenuPageState.field_c = 0;
            TextHotspotBounds.setTargetFrameRate(false, 50);
            IntrusiveDequeCursor.setSlideshowTiming((byte) -62, 50);
            TextFieldValidator.switchMidiTrack(AccountLookupText.field_b[12], param1 ^ 99, false, 1, true, 2);
            WidgetTheme.field_p = 0;
          }
          if (param1 == 97) {
            return true;
          }
          field_E = (String) null;
          return true;
        }
        LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "background", -117, "");
        TextHotspotBounds.field_t = WidgetStyleProperties.loadAlphaBitmapFontByName("", EnemyOrb.field_r, -1, "aafont", ClientNetworkPump.field_d);
        var14 = TextHotspotBounds.field_t.field_J[0];
        var11 = var14;
        var10 = var11;
        var3_ref_int__ = var10;
        TextHotspotBounds.field_t.field_J = new int[2][];
        TextHotspotBounds.field_t.field_J[0] = var14;
        array$1 = new int[var14.length];
        TextHotspotBounds.field_t.field_J[1] = array$1;
        for (var4_int = 0; var14.length > var4_int; var4_int++) {
          TextHotspotBounds.field_t.field_J[1][var4_int] = EditableTextField.bitwiseAnd(var14[var4_int], 16711935);
        }
        var4 = IndexedSpritePixelPlanes.loadIndexedSpriteFramesByName(-9945, ClientNetworkPump.field_d, "", "keys");
        var5 = new int[]{14, 14, 14, 15, 15};
        for (var6 = 0; var4.length > var6; var6++) {
          var4[var6].field_c = 2 + var4[var6].field_h;
          var4[var6].field_b = 1;
        }
        RegistrationAgreementPane.field_I.setInlineSprites(var4, var5);
        ClientFontResources.field_c.setInlineSprites(var4, var5);
        UiWidget.field_u = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "menu_overlays");
        ClientResourceSupport.field_d = new RgbSprite[6];
        ClientResourceSupport.field_d[0] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "baseimage", -83, "");
        ClientResourceSupport.field_d[1] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "baseimage2", 79, "");
        ClientResourceSupport.field_d[2] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "baseimage3", ChatAndAccountNameSupport.bitwiseXor((int) param1, -84), "");
        ClientResourceSupport.field_d[3] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "baseimage4", ChatAndAccountNameSupport.bitwiseXor((int) param1, -95), "");
        ClientResourceSupport.field_d[4] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "baseimage5", -72, "");
        ClientResourceSupport.field_d[5] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "baseimage6", -58, "");
        TextFieldValidator.field_g = new RgbSprite[6];
        for (var6Lifetime1 = 0; TextFieldValidator.field_g.length > var6Lifetime1; var6Lifetime1++) {
          TextFieldValidator.field_g[var6Lifetime1] = new RgbSprite(160, 120);
        }
        AccountNameAndMenuTextSupport.field_ab = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "anorb", param1 ^ -64, "");
        CircularSliderPainter.field_g = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "walk_norb");
        TrackedSoundEffect.field_g = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "turrettest");
        AccountNameAndLevelPreviewSupport.renderLevelPreviewThumbnails(105);
        LoginCredentialKind.field_b = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "titleimage", 46, "");
        LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "orbpilon", 120, "");
        GameSocketState.loadBitmapSpriteFramesByName(param1 + 13766, "", ClientNetworkPump.field_d, "wall");
        AccountNameAvailabilityValidator.field_q = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "edging");
        FixedPointCosineSupport.field_b = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "floors_1");
        GameSocketState.loadBitmapSpriteFramesByName(param1 ^ 13894, "", ClientNetworkPump.field_d, "turrets");
        DefaultWidgetThemeSupport.field_b = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "explosion");
        GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "bosses");
        MouseInputListener.field_a = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_shine", -79, "");
        ArchiveLoadStage.field_e = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_swarm_bar", param1 ^ -8, "");
        ProgressMessageDialog.field_X = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_topbar_center", 38, "");
        TickSliderPainter.field_c = new RgbSprite[2];
        TickSliderPainter.field_c[0] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_turret_unavailable", -119, "");
        TickSliderPainter.field_c[1] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_turret_available", -62, "");
        KeyboardListener.field_d = new RgbSprite[3];
        KeyboardListener.field_d[0] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_topbutton_blue", 83, "");
        KeyboardListener.field_d[1] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_topbutton_green", -60, "");
        KeyboardListener.field_d[2] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "in_game_topbutton_grey", 71, "");
        DefenceRun.field_w = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "frame");
        ProxyAuthenticationRequiredException.field_d = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "button_frame");
        ParagraphTextPainter.field_f = GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "button_raised");
        GameSocketState.loadBitmapSpriteFramesByName(param1 ^ 13894, "", ClientNetworkPump.field_d, "button_depressed");
        RichTextLayout.field_o = new RgbSprite[24];
        RichTextLayout.field_o[0] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_1", -99, "");
        RichTextLayout.field_o[1] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_2", -71, "");
        RichTextLayout.field_o[2] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_3", 45, "");
        RichTextLayout.field_o[3] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_4", 92, "");
        RichTextLayout.field_o[4] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_5", -100, "");
        RichTextLayout.field_o[5] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_6", -115, "");
        RichTextLayout.field_o[6] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_7", ChatAndAccountNameSupport.bitwiseXor((int) param1, 55), "");
        RichTextLayout.field_o[7] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_8", 72, "");
        RichTextLayout.field_o[8] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_9", 58, "");
        RichTextLayout.field_o[9] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_10", -116, "");
        RichTextLayout.field_o[10] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_11", 57, "");
        RichTextLayout.field_o[11] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_12", -79, "");
        RichTextLayout.field_o[12] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_13", 38, "");
        RichTextLayout.field_o[13] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_14", 87, "");
        RichTextLayout.field_o[14] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_15", 98, "");
        RichTextLayout.field_o[15] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_16", ChatAndAccountNameSupport.bitwiseXor((int) param1, 62), "");
        RichTextLayout.field_o[16] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_17", 51, "");
        RichTextLayout.field_o[17] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_18", ChatAndAccountNameSupport.bitwiseXor((int) param1, -29), "");
        RichTextLayout.field_o[18] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_19", param1 - 202, "");
        RichTextLayout.field_o[19] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_20", 87, "");
        RichTextLayout.field_o[20] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_21", -70, "");
        RichTextLayout.field_o[21] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_22", -125, "");
        RichTextLayout.field_o[22] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_23", 120, "");
        RichTextLayout.field_o[23] = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "achievements_icon_24", -98, "");
        QuickChatParameterType.buildGameplayPanelSprites((byte) -27);
        var6_ref_hj__ = RichTextLayout.field_o;
        for (var7_int = 0; var7_int < var6_ref_hj__.length; var7_int++) {
          var12 = var6_ref_hj__[var7_int];
          WidgetTooltipState.alignSpriteCanvasToFourPixels(2408, var12);
        }
        var6Lifetime2 = RegistrationAgreementPane.field_I.field_H + RegistrationAgreementPane.field_I.field_B;
        QuickChatParameterType.field_e = new RgbSprite(var6Lifetime2, var6Lifetime2);
        QuickChatParameterType.field_e.bindAsRenderTarget();
        ClientNoticeArtwork.field_b.drawDownscaledAreaAveraged(0, 0, var6Lifetime2, var6Lifetime2);
        ClientNoticeArtwork.field_b = null;
        BufferedSocket.field_a.setAsRasterTarget(-40);
        DualLinkNode.readMembershipOfferParameters(80, (byte) -38, (java.applet.Applet) (this), SpriteGeometry.field_r, 0, 255);
        var7 = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "mb_frames", param1 ^ 38, "");
        ImageProducerRasterBuffer.configureMembershipBenefitsHeader(-63, ContextualClientException.field_e, var7);
        UiWidget.setMembershipGameLogo(param1 - 97, LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "mb_logo", 40, ""));
        ProxyAuthenticationRequiredException.setMembershipSlideshowSprites(90, GameSocketState.loadBitmapSpriteFramesByName(13863, "", ClientNetworkPump.field_d, "mb_sshots"));
        var13 = LoginCredentialKind.loadFirstBitmapSpriteByName(ClientNetworkPump.field_d, "mb_pricing_bg", 60, "");
        SingleChildWidgetContainer.configureMembershipPricingPanel(var13, 80, (byte) 45, 10, 10, 10, 140, 1500, 10);
        ClientNetworkPump.field_d = null;
        EnemyOrb.field_r = null;
        SoundCache.resetFrameTiming(70);
        return false;
    }

    public final void init() {
        this.startWithDefaultSize(11, "orbdefence", (byte) 20);
    }

    private final void advanceMenuAndGameplay(boolean param0) {
        int fieldTemp$0 = 0;
        int var3;
        var3 = field_D ? 1 : 0;
        if (AccountRequestState.field_d >= 2 &&
          IterableNodeHashTable.field_a[41]) {
          DefencePlayerState.field_g = 16777215;
          DirectByteStorage.field_d = true;
        }
        if (!RememberedLoginMethod.field_f) {
          MusicPatchPcmStream.field_n[25] = DisplayMode.field_c;
        } else {
          MusicPatchPcmStream.field_n[25] = TextHotspotBounds.field_m;
        }
        if (param0) {
          return;
        }
        if (ResourceOrb.field_r.beginForward((byte) -55) != null) {
          fieldTemp$0 = StrongCacheEntry.field_x + 1;
          StrongCacheEntry.field_x = StrongCacheEntry.field_x + 1;
          if (fieldTemp$0 == 335) {
            StrongCacheEntry.field_x = 0;
            ResourceOrb.field_r.removeFirst(0);
          }
        }
        if (0 != StrongCacheEntry.field_r) {
          if (StrongCacheEntry.field_r != 1) {
            if (StrongCacheEntry.field_r != 2) {
              RichTextWidget.field_O = RichTextWidget.field_O - 1;
              if (0 == RichTextWidget.field_O) {
                StrongCacheEntry.field_r = 0;
              }
            } else {
              if (!GuestPlayState.isGuestPlay((byte) 102)) {
                SavedAchievementState.field_c = LoginPacketSupport.requestSavedAchievements(4, param0);
                if (null != SecondaryNodeDeque.field_f) {
                  SecondaryNodeDeque.field_f.queueRunHighscore(-1);
                }
                MenuPageState.field_c = Bzip2State.field_B;
                if (MenuPageState.field_c == -2) {
                  MenuPageState.field_c = 0;
                  ReflectionCheckRequest.applyDefaultAccountUiTheme(8, ProxyAuthenticationRequiredException.field_d, false, RegistrationAgreementPane.field_I.field_E + RegistrationAgreementPane.field_I.field_B, 6, 6, RegistrationAgreementPane.field_I, RegistrationAgreementPane.field_I.field_E, (byte) 5, 320, 240, ParagraphTextPainter.field_f);
                }
              } else {
                MenuPageState.field_c = TextLayout.field_a;
              }
              ValidationStatusWidget.field_S = MenuPageState.field_c;
              RichTextWidget.field_O = 9;
              StrongCacheEntry.field_r = 3;
            }
          } else {
            RichTextWidget.field_O = RichTextWidget.field_O + 1;
            if (RichTextWidget.field_O == 10) {
              if (MembershipArtworkSupport.isClientNoticeOpen((byte) 108)) {
                GuestPlayState.returnToLoginAfterGuestPlay((byte) -110);
              } else {
                ClientClockAndIntroState.returnToLoginAfterGuestPlay((byte) 104);
              }
              StrongCacheEntry.field_r = 2;
            }
          }
        } else {
          if (~MenuPageState.field_c == ~ValidationStatusWidget.field_S) {
            if (MenuPageState.field_c != -1) {
              GameMenuState.field_cb[MenuPageState.field_c].updateMenuPage(param0);
            } else {
              SecondaryNodeDeque.field_f.tickDefenceGameView(28803, true);
            }
          } else {
            RichTextWidget.field_O = RichTextWidget.field_O + 1;
            if (RichTextWidget.field_O == 10) {
              if (MenuPageState.field_c == 2) {
                SingleChildWidgetContainer.field_x = null;
              }
              MenuPageState.field_c = ValidationStatusWidget.field_S;
              RichTextWidget.field_O = 0;
            }
          }
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -102) {
          return;
        }
        field_E = null;
        field_C = null;
    }

    static {
        field_C = "Updates will sent to the email address you've given";
        field_E = "???";
    }
}
