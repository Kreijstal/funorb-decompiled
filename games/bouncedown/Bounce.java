/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class Bounce extends GameClient {
    static RgbSprite field_G;
    private int field_I;
    private boolean field_E;
    private int field_J;
    private boolean field_L;
    private int field_K;
    static String[] field_A;
    private int field_M;
    static int field_F;
    private int field_H;
    public static int field_N;

    private final void openGameArchives(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (AccountCreationResultPanel.field_pb != null) {
            BouncedownClientSupport.loadLocalizedGameTextAndKeys(AccountCreationResultPanel.field_pb, (byte) -123);
            AccountCreationResultPanel.field_pb = null;
            RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
          }
          WhirlpoolHasher.field_c = ClientClock.openStandardResourceArchive((byte) -76, 1);
          IntrusiveNode.field_e = ClientClock.openStandardResourceArchive((byte) -76, 2);
          if (param0 != -16) {
            this.renderClientFrame(-122);
          }
          MidiPcmStream.field_D = ClientClock.openStandardResourceArchive((byte) -76, 5);
          SlimeCollisionSupport.field_e = ClientClock.openStandardResourceArchive((byte) -76, 3);
          StartupLogoResources.field_a = ClientClock.openStandardResourceArchive((byte) -76, 4);
          LobbyReconnectController.field_c = ClientClock.openStandardResourceArchive((byte) -76, 6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2), "Bounce.MA(" + param0 + ')');
        }
    }

    private final boolean drawMenuOption(String param0, boolean param1, int param2, boolean param3, int param4, byte param5, int param6) {
        RuntimeException stackIn_46_0 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var8_int = 0;
        RuntimeException var8 = null;
        try {
          var8_int = WeightedObjectCache.field_f.stringWidth(param0);
          param2 = param2 - var8_int / 2;
          if (param2 - 8 < DialogMessagePane.field_C &&
            param2 + 16 + var8_int >= DialogMessagePane.field_C &&
            StripedProgressWidget.field_y > (-WeightedObjectCache.field_f.field_s + (param4 - 8)) &&
            (param4 + 16) >= StripedProgressWidget.field_y &&
            param1) {
            param6 = 16777215;
          }
          if (param3) {
            param6 = 16777215;
          }
          if (param5 != 93) {
            return false;
          }
          WeightedObjectCache.field_f.drawString(param0, param2, param4, param6, -1);
          if (param6 == 16777215 &&
            this.field_K != 0 &&
            param1) {
            return true;
          }
          if (16777215 == param6 &&
            LoginCredentials.field_a[84] &&
            param3) {
            return true;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_46_0 = var8;
          stackIn_46_1 = new StringBuilder().append("Bounce.QA(");
          if (param0 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_46_0), ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void clearClientResources(byte param0) {
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_N;
        try {
          Bounce.clearBouncedownGlobals((byte) -99);
          ClientConnectionSupport.clearStaticReferences(17345);
          KeyboardInputHandler.clearStaticReferences(-60);
          AchievementPopup.clearStaticReferences((byte) -104);
          AccountMenuAvailability.clearLoginMenuText(false);
          PlayfieldPlatforms.clearStaticReferences(-24750);
          LoginCredentialsFactory.resetStaticState(87);
          GameClient.clearStaticReferences((byte) 115);
          ClientException.clearStaticReferences((byte) 72);
          AppletShell.clearAppletShellReferences((byte) 118);
          AsyncAssetDownload.clearStaticReferences(false);
          MouseWheelInput.clearLoadingPanelReference((byte) 53);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.clearStaticReferences(false);
          ReflectionCheckQueue.clearStaticReferences(640);
          PacketBuffer.clearStaticReferences((byte) -127);
          MenuOverlay.clearStaticReferences(true);
          CredentialPacketEncoder.clearStaticReferences(true);
          ProxySocketConnectorFactory.clearRegistrationTextReference(-23556);
          LoginScreenData.clearStaticReferences((byte) 47);
          LoginScreenController.clearStaticReferences((byte) -119);
          SpriteArchiveLoader.clearSharedRenderBuffer(119);
          GameLoginHandshake.resetStaticState(76);
          ChatMessage.clearStaticReferences(37);
          LobbyReconnectController.resetStaticState(2);
          AccountServiceResponseHandler.clearStaticReferences(-64);
          AchievementDescriptions.clearStaticReferences((byte) 25);
          AccountCreationController.clearStaticReferences(false);
          FrameTimer.clearStaticReferences((byte) -112);
          AwtRasterBuffer.clearStaticReferences(-10);
          ArchiveLoadProgress.clearStaticReferences(72);
          FullscreenFocusCanvas.clearStaticReferences(false);
          ViewportSizingController.clearDeclaredStaticReferences(-19);
          MidiPcmStream.clearStaticReferences(-112);
          ArchiveNetworkClient.clearStaticReferences(-8217);
          DiskCacheWorker.clearStaticReferences((byte) 74);
          BufferedRandomAccessFile.clearStaticText(-18695);
          BufferedSocket.clearStaticReferences(-14582);
          Platform.clearStaticReferences((byte) 64);
          Slime.clearStaticReferences(100);
          DisplayNameSelectionFlow.clearStaticReferences(-107);
          SoundCache.clearStaticReferences(118);
          AudioOutput.clearStaticReferences();
          BouncedownMenu.clearStaticReferences(4);
          IntrusiveNode.clearSharedAppletReferences((byte) 110);
          CipherPacketBuffer.clearStaticReferences(0);
          AppletClientReference.clearStaticReferences((byte) 106);
          AccountNameRequests.clearStaticReferences(-7355);
          IntrusiveNodeHashTable.clearStaticReferences(113);
          MusicPatchNode.resetStaticState(0);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.resetStaticState(0);
          LoadingTextLabels.clearStaticReferences((byte) 94);
          ArchiveConnectionHandshake.clearStaticReferences((byte) 124);
          ClientResourceDecoders.clearStaticReferences((byte) 56);
          ClientMenuSupport.clearSharedClientReferences(3);
          ModalDialogHost.clearStaticReferences(-1);
          AccountCreationResultPanel.clearStaticReferences(false);
          ProgressDialog.clearProgressDialogResources(260);
          StandardContentDialog.resetDeclaredStaticState(101);
          ProgressMessageDialog.clearDeclaredStaticReferences(5);
          AccountRegistrationPanel.clearStaticReferences(true);
          GuestPlayConfirmationForm.clearStaticReferences((byte) -81);
          LoginPanel.clearSharedLoginPanelResources(false);
          DisplayNameSelectionPanel.clearStaticReferences((byte) -117);
          LoginNameValue.clearStaticReferences((byte) 85);
          CacheSectorScratch.resetStaticState((byte) 118);
          ArchiveIndex.clearSharedArchiveText(6623);
          GzipDecompressor.clearStaticReferences(-112);
          PcmResampler.clearStaticReferences(0);
          SynthesizerVoice.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          RasterStateStack.clearStaticReferences(-13268);
          StartupLogoResources.clearStaticReferences((byte) -104);
          MenuSelectionInput.clearStaticReferences((byte) -122);
          StartupAndLoginResources.clearAudioAndLoginSharedReferences(false);
          NineSliceSprite.clearStaticText((byte) -59);
          MeshFaceBucketState.clearStaticReferences(false);
          BitmapFont.clearStaticReferences();
          DualLinkNode.clearStaticReferences((byte) 115);
          IndexedSpriteState.clearStaticReferences(111);
          BouncedownMenuEntry.clearStaticReferences(-74);
          HighscoresMenuState.clearStaticReferences(-23);
          AppletNavigation.clearSharedReferences(-1);
          ArchiveNetworkStatus.clearStaticReferences(233);
          KeyboardListenerBinding.clearStaticReferences((byte) 90);
          KeyDisplayNames.resetStaticState(255);
          LoginCredentials.clearStaticReferences(2);
          SpriteGeometry.clearStaticReferences(65);
          IsaacRandom.clearStaticReferences((byte) -30);
          SocketArchiveNetworkClient.clearStaticReferences((byte) 68);
          DualLinkNodeDeque.clearStaticReferences(-1);
          NetworkArchiveRequest.clearSharedClientResources(false);
          SectorCacheStore.resetStaticState(11826);
          DiskArchiveRequest.clearStaticReferences(-94);
          CachedArchiveSource.clearStaticReferences((byte) -49);
          BoundedRandomAccessFile.clearStaticIntArray(114);
          AccountErrorFactory.clearStaticReferences((byte) 65);
          LeaderboardMenuState.clearStaticReferences(1);
          FullscreenStatusDialog.releaseDeclaredStaticReferences((byte) -102);
          DialogTransitionSupport.clearStaticReferences((byte) 126);
          SoftwareRasterViewport.clearStaticReferences();
          LoginFlowState.clearStaticReferences(1);
          MeshMaterial.clearStaticReferences(249);
          LogoMesh.clearStaticReferences(-19800);
          if (param0 >= -98) {
            this.field_H = 17;
          }
          PanelSpriteFactory.resetStaticState(0);
          BouncedownClientSupport.clearStaticReferences(true);
          SlimeCollisionSupport.clearStaticReferences((byte) -86);
          ClientTypeLists.clearStaticReferences(-120);
          LeaderboardQueries.clearStaticReferences(0);
          InheritableRenderProperties.clearDeclaredStaticReferences((byte) -58);
          DualLinkNodeHashTable.clearStaticReferences(true);
          DelegatingCanvas.clearStaticReferences((byte) -83);
          GraphicsLoadingStatus.clearStaticReferences(-14935);
          IntHashTable.clearStaticReferences(-87);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.resetStaticState((byte) 105);
          ReflectionCheck.resetStaticState(false);
          ByteArrayPoolSupport.clearStaticReferences(true);
          LoginRetryState.clearStaticReferences((byte) 94);
          FlatCheckboxStyle.clearStaticReferences(119);
          LayeredButtonRenderer.clearStaticReferences(0);
          DialWidgetRenderer.clearStaticReferences((byte) 42);
          MarkerSliderRenderer.clearStaticText(8);
          TextLayout.resetStaticState(19599);
          UiWidget.clearDeclaredStaticReferences((byte) 122);
          SingleChildWidgetContainer.clearDeclaredStaticReferences(127);
          ResizableModalDialog.clearStaticReferences((byte) 38);
          ModalDialog.clearModalDialogResources(-11673);
          DequeWidgetContainer.clearStaticReferences(36368);
          IntrusiveDequeCursor.clearStaticReferences(17695);
          LoginFormResources.clearLoginFormResources(3);
          PackedBitInput.clearStaticReferences(false);
          QuickChatPhraseDefinition.clearStaticResources((byte) 100);
          WeightedObjectCache.clearStaticReferences(0);
          ViewportControllerSupport.clearStaticReferences(1567641170);
          HuffmanDecoder.clearStaticReferences((byte) -119);
          SocialListLookup.clearStaticReferences(8192);
          StartupLogoRenderer.resetStaticState(0);
          SocketConnector.clearStaticReferences(22085);
          ProxyAuthenticationRequiredException.resetStaticState(8191);
          ImageProducerRasterBuffer.resetStaticState(true);
          FullscreenDisplayMode.resetStaticState((byte) -83);
          MidiNoteMask.clearStaticReferences(false);
          MusicPatch.clearStaticReferences(0);
          MusicPatchEnvelope.clearStaticReferences(false);
          WhirlpoolHasher.clearStaticReferences(37);
          LabeledWidgetContainer.clearStaticReferences((byte) 123);
          EditableTextField.clearStaticReferences((byte) 94);
          ContentTransitionDialog.resetStaticState(-16167);
          StripedProgressWidget.clearStaticReferences((byte) -83);
          NameSuggestionsPanel.clearStaticReferences(true);
          RichTextWidget.clearStaticReferences((byte) -6);
          ValidationStatusIcon.clearStaticReferences((byte) -59);
          ToggleButton.clearToggleButtonSharedReferences(-22756);
          TextFieldValidator.clearDeclaredStaticReferences(24562);
          UnreadMessageState.clearStaticReferences(120);
          RegistrationAgreementPane.clearStaticReferences(true);
          DialWidget.clearStaticReferences(false);
          MarkerSliderWidget.clearPanelSprite((byte) -112);
          SoundFilter.clearStaticReferences();
          PostLoginMessageDialog.clearNameSuggestionsStage(-9192);
          RichTextLayout.resetDeclaredStaticState(60);
          DirectByteStorage.clearStaticReferences(11041);
          GrowableIntArray.clearStaticReferences(false);
          DraggableWidgetContainer.clearStaticReferences(-119);
          DropTargetWidgetContainer.clearSharedDialogText(true);
          QuickChatCommandType.clearStaticHashTablesAndText((byte) 106);
          IterableNodeHashTable.clearStaticReferences(-1);
          SecondaryNodeDeque.clearStaticReferences((byte) -53);
          WeightedCacheEntry.clearDeclaredStaticReferences(54);
          StrongCacheEntry.clearStaticReferences(-32504);
          ProxySocketConnector.clearStaticReferences((byte) 120);
          SocialListPriority.clearSharedKeyAndTableReferences(false);
          NodeHashTableIterator.clearStaticReferences(8832);
          SecondaryNodeDequeIterator.clearStaticReferences(true);
          LeaderboardQuery.clearCp1252ExtensionTable(true);
          LeaderboardSubmission.clearStaticReferences((byte) -53);
          LeaderboardPlayerRecord.resetStaticState(62771140);
          AccountNameFormatter.clearCancelLabel(19108);
          SpriteButtonStyle.clearStaticReferences(-1);
          LinkTextStyle.clearStaticReferences((byte) 51);
          TextFieldStyle.clearStaticReferences(false);
          PasswordFieldStyle.clearStaticReferences(13922);
          CheckboxStyle.clearStaticReferences(-4);
          AlphaWidgetContainer.clearStaticReferences(-32572);
          SocialListEntry.clearSocialListSharedReferences(4);
          MultiplayerLeaderboardRequest.clearStaticReferences((byte) 57);
          AchievementStatusRequest.clearStaticReferences(false);
          AchievementSubmission.clearAchievementSharedReferences(-196);
          AccountRequestState.releaseStatics((byte) -114);
          AccountServiceResult.clearAccountFormText((byte) -75);
          NameCheckRequest.clearStaticReferences((byte) -101);
          LoginHandshakeStage.clearChatMetadataAndChecksum(32578);
          DelayedIncomingPacket.clearStaticReferences((byte) -87);
          DialogMessagePane.clearStaticReferences((byte) 28);
          LoginMethodPreference.clearStaticReferences(0);
          UsernameLoginCredentials.clearStaticReferences((byte) 11);
          EmailLoginCredentials.clearStaticReferences((byte) -86);
          FullscreenNoticeType.clearStaticReferences(-65);
          LoginMenuResources.clearStaticReferences(false);
          DecimalInputParser.clearStaticReferences(false);
          PackedServerDataRequest.clearStaticReferences((byte) -72);
          TaggedServerDataRequest.resetStaticState(true);
          LayeredWidgetStyle.clearStaticReferences((byte) -64);
          TextLineMetrics.clearStaticReferences((byte) 120);
          AccountNameAvailabilityValidator.clearStaticReferences(0);
          PasswordValidator.clearStaticReferences(0);
          EmailFormatValidator.clearStaticReferences(22382);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences(false);
          AgeValidator.clearStaticReferences(-1);
          MatchingFieldValidator.clearStaticReferences((byte) -110);
          ContentTransitionPhase.clearStaticReferences(-96);
          TextHotspotBounds.clearSharedClientTextAndLoginWriter(true);
          LoginPacketWriter.clearAccountCreationErrorText(0);
          DebouncedFieldValidator.clearValidatorSharedReferences((byte) -126);
          EmailValidationError.clearStaticReferences(0);
          this.field_r = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2), "Bounce.HA(" + param0 + ')');
        }
        if (AppletShell.field_j != 0) {
          var3++;
          field_N = var3;
        }
    }

    private final void updateGameAndMenu(int param0) {
        int fieldTemp$0 = 0;
        Slime dupTemp$1 = null;
        Slime dupTemp$2 = null;
        Slime dupTemp$3 = null;
        Slime dupTemp$4 = null;
        Slime dupTemp$5 = null;
        Slime dupTemp$6 = null;
        Slime dupTemp$7 = null;
        Slime dupTemp$8 = null;
        Slime dupTemp$9 = null;
        Slime dupTemp$10 = null;
        Slime dupTemp$11 = null;
        Slime dupTemp$12 = null;
        Slime dupTemp$14 = null;
        Slime dupTemp$15 = null;
        Platform dupTemp$13 = null;
        boolean stackIn_225_0 = false;
        boolean stackIn_233_0 = false;
        MidiPcmStream stackIn_241_0 = null;
        MusicTrack stackIn_242_1 = null;
        int stackIn_307_0 = 0;
        int stackIn_307_1 = 0;
        int stackIn_464_0 = 0;
        int stackIn_464_1 = 0;
        int stackIn_478_0 = 0;
        Throwable decompiledCaughtException = null;
        BinaryBitmapFont var2 = null;
        Object var2_ref = null;
        int var2_int = 0;
        RuntimeException var2_ref2 = null;
        int var3_int = 0;
        double var3 = 0.0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var10 = 0;
        Platform dupTemp$13Lifetime1;
        int stackIn_464_0Lifetime1;
        int stackIn_464_1Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        var10 = field_N;
        try {
          if (~this.field_J != ~DialogMessagePane.field_C ||
            StripedProgressWidget.field_y != this.field_M ||
            0 != SectorCacheStore.field_e) {
            this.field_J = DialogMessagePane.field_C;
            DisplayNameSelectionFlow.field_b = -1;
            this.field_M = StripedProgressWidget.field_y;
            this.field_L = true;
          }
          if (SectorCacheStore.field_e != 0) {
            this.field_K = 1;
            if (var10 != 0) {
              this.field_K = 0;
            }
          } else {
            this.field_K = 0;
          }
          if (LoginCredentials.field_a[98]) {
            this.field_L = false;
            DisplayNameSelectionFlow.field_b = 0;
          }
          if (LoginCredentials.field_a[99]) {
            this.field_L = false;
            DisplayNameSelectionFlow.field_b = 1;
          }
          DefaultTextWidgetRenderer.field_e = DefaultTextWidgetRenderer.field_e - 1;
          if (param0 >= -120) {
            return;
          }
          if (LoginCredentials.field_a[84]) {
            this.field_L = false;
          }
          StandardContentDialog.field_cb = StandardContentDialog.field_cb + ViewportControllerSupport.field_a;
          if (AccountMenuAvailability.field_c >= 2) {
            if (LoginCredentials.field_a[32] &&
              ClientClock.field_c < 6000) {
              LeaderboardSubmission.field_n[0].field_j = 300.0;
              LeaderboardSubmission.field_n[0].field_q = 0.0;
              ClientClock.field_c = ClientClock.field_c + 10;
              StartupLogoRenderer.field_c = StartupLogoRenderer.field_c + 0.01;
            }
            if (LoginCredentials.field_a[33] &&
              ClientClock.field_c > 0) {
              LeaderboardSubmission.field_n[0].field_q = 0.0;
              ClientClock.field_c = ClientClock.field_c - 10;
              LeaderboardSubmission.field_n[0].field_j = 300.0;
              StartupLogoRenderer.field_c = StartupLogoRenderer.field_c - 0.01;
            }
          }
          if (SectorCacheStore.field_e != 0) {
            ClientMenuSupport.field_c = ClientMenuSupport.field_c - DefaultTextWidgetRenderer.field_e;
            ViewportControllerSupport.field_a = ViewportControllerSupport.field_a + 1;
          }
          if (SocialListEntry.field_nb) {
            if (RichTextWidget.isLeaderboardMenuOpen((byte) -18)) {
              AccountNameAvailabilityValidator.requestFullscreen(30432);
            }
            SocialListEntry.field_nb = false;
          }
          if (LoginPanel.field_F.beginForward((byte) -75) != null) {
            fieldTemp$0 = this.field_H + 1;
            this.field_H = this.field_H + 1;
            if (fieldTemp$0 == 335) {
              this.field_H = 0;
              LoginPanel.field_F.removeFirst((byte) -52);
            }
          }
          HuffmanDecoder.field_f = HuffmanDecoder.field_f + 1;
          if (HuffmanDecoder.field_f >= 256) {
            HuffmanDecoder.field_f = HuffmanDecoder.field_f - 256;
          }
          ToggleButton.field_C = ToggleButton.field_C + 0.1;
          if (256.0 <= ToggleButton.field_C) {
            ToggleButton.field_C = ToggleButton.field_C - 256.0;
          }
          WeightedCacheEntry.field_n = -16 + (int)(16.0 * Math.sin(ToggleButton.field_C));
          SoundCache.field_a = SoundCache.field_a + 1;
          AccountNameFormatter.field_h = AccountNameFormatter.field_h + 1;
          if (SoundCache.field_a >= 256) {
            SoundCache.field_a = SoundCache.field_a - 256;
          }
          if (256 < AccountNameFormatter.field_h) {
            AccountNameFormatter.field_h = 0;
            QuickChatPhraseDefinition.field_w = QuickChatPhraseDefinition.field_w + 1;
          }
          if (1 == LoginFormResources.field_b) {
            StartupLogoRenderer.field_c = StartupLogoRenderer.field_c + 0.001;
            if (LeaderboardSubmission.field_n[0].field_n > 0) {
              if (null == MusicPatchPcmStream.field_o ||
                !(0 >= ClientClock.field_c)) {
                DisplayNameSelectionFlow.field_c = DisplayNameSelectionFlow.field_c + 1;
                ClientClock.field_c = ClientClock.field_c + 1;
                if (!(3.0 > 5.0 * Math.random())) {
                  ClientMenuSupport.field_c = ClientMenuSupport.field_c - (ViewportControllerSupport.field_a - 1);
                  DefaultTextWidgetRenderer.field_e = DefaultTextWidgetRenderer.field_e + 1;
                  if (var10 != 0) {
                    StandardContentDialog.field_cb = StandardContentDialog.field_cb + 1;
                  }
                } else {
                  StandardContentDialog.field_cb = StandardContentDialog.field_cb + 1;
                }
              }
              if (MusicPatchPcmStream.field_o == null) {
                if (ClientClock.field_c == 1000) {
                  CredentialPacketEncoder.unlockAchievement(false, 0, 255);
                }
                if (ClientClock.field_c == 2500) {
                  CredentialPacketEncoder.unlockAchievement(false, 1, 254);
                }
                if (ClientClock.field_c == 4000) {
                  CredentialPacketEncoder.unlockAchievement(false, 2, 253);
                }
                if (5000 == ClientClock.field_c &&
                  SectorCacheStore.isFeatureEnabled(0, (byte) 88)) {
                  CredentialPacketEncoder.unlockAchievement(false, 9, 246);
                }
                if (LeaderboardSubmission.field_n[0].field_o < 95.0 &&
                  LayeredWidgetStyle.field_f < 1000) {
                  LayeredWidgetStyle.field_f = LayeredWidgetStyle.field_f + 1;
                  MarkerSliderRenderer.field_j = MarkerSliderRenderer.field_j + 1;
                }
                if (LeaderboardSubmission.field_n[0].field_o > 97.0 &&
                  1000 > AgeValidator.field_l) {
                  AgeValidator.field_l = AgeValidator.field_l + 1;
                  UnreadMessageState.field_a = UnreadMessageState.field_a + 1;
                }
                if (LeaderboardSubmission.field_n[0].field_d > 0.0 &&
                  EmailLoginCredentials.field_f < 1000) {
                  EmailLoginCredentials.field_f = EmailLoginCredentials.field_f + 1;
                  LoginNameValue.field_a = LoginNameValue.field_a + 1;
                }
                if (LayeredWidgetStyle.field_f == 1000) {
                  LayeredWidgetStyle.field_f = 1001;
                  CredentialPacketEncoder.unlockAchievement(false, 6, 249);
                }
                if (AgeValidator.field_l == 1000) {
                  AgeValidator.field_l = 1001;
                  CredentialPacketEncoder.unlockAchievement(false, 5, 250);
                }
                if (EmailLoginCredentials.field_f == 1000) {
                  EmailLoginCredentials.field_f = 1001;
                  CredentialPacketEncoder.unlockAchievement(false, 7, 248);
                }
                if (LayeredWidgetStyle.field_f == 1001 &&
                  AgeValidator.field_l == 1001 &&
                  EmailLoginCredentials.field_f == 1001) {
                  LayeredWidgetStyle.field_f = 1002;
                  CredentialPacketEncoder.unlockAchievement(false, 8, 247);
                }
              }
            }
          }
          if (PcmResampler.field_g) {
            this.field_E = false;
          }
          if (this.field_E) {
            this.field_I = (9 * this.field_I + 100) / 10;
            if (this.field_I < 100) {
              this.field_I = this.field_I + 1;
              if (var10 != 0) {
                this.field_I = this.field_I * 9 / 10;
                if (0 < this.field_I) {
                  this.field_I = this.field_I - 1;
                }
              }
            }
          } else {
            this.field_I = this.field_I * 9 / 10;
            if (0 < this.field_I) {
              this.field_I = this.field_I - 1;
            }
          }
          if (null != MusicPatchPcmStream.field_o &&
            MusicPatch.field_j == -1) {
            MusicPatchPcmStream.field_o = MusicPatchPcmStream.field_o.updateMenu((byte) -77);
          }
          if (MusicPatch.field_j != -1 &&
            MusicPatch.field_j == 0) {
            var2 = ResourceArchive.field_e;
            var3_int = var2.field_s + 200;
            var4 = 4 + var2.field_x + var2.field_F;
            var5 = ResourceArchive.field_e.stringWidth(EmailLoginCredentials.field_c);
            var6 = 320 - var5 / 2;
            var7 = 3 * var4 + var3_int;
            if ((var6 - 8) < DialogMessagePane.field_C &&
              DialogMessagePane.field_C <= (var6 - (-16 - var5)) &&
              (var7 - 8 - ResourceArchive.field_e.field_s) < StripedProgressWidget.field_y &&
              StripedProgressWidget.field_y <= 16 + var7 &&
              this.field_L &&
              1 == SectorCacheStore.field_e) {
              ProxyAuthenticationRequiredException.resetToInitialLoginDialog(-6144);
              MusicPatch.field_j = 2;
            }
            var5Lifetime1 = ResourceArchive.field_e.stringWidth(ProgressDialog.field_T);
            var6Lifetime1 = -(var5Lifetime1 / 2) + 320;
            var7Lifetime1 = var4 / 2 + 4 * var4 + var3_int + 32;
            if ((var6Lifetime1 - 8) < DialogMessagePane.field_C &&
              var5Lifetime1 + var6Lifetime1 + 16 >= DialogMessagePane.field_C &&
              (-8 + var7Lifetime1 - ResourceArchive.field_e.field_s) < StripedProgressWidget.field_y &&
              StripedProgressWidget.field_y <= var7Lifetime1 + 16 &&
              this.field_L &&
              SectorCacheStore.field_e == 1) {
              MusicPatchPcmStream.field_o.field_l = false;
              if (!this.field_L) {
                MusicPatchPcmStream.field_o.field_n = 0;
              }
              MusicPatch.field_j = -1;
              PostLoginMessageDialog.field_a = 0;
              MusicPatchPcmStream.field_o.field_e = false;
            }
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!DisplayNameSelectionPanel.pollKeyEvent((byte) -15)))) {
            if (ArchiveLoadStep.field_f == 49) {
              stackIn_225_0 = !(InteractiveWidget.field_x);
              InteractiveWidget.field_x = stackIn_225_0;
            }
            if (ArchiveLoadStep.field_f == 70) {
              stackIn_233_0 = !(MouseInputHandler.field_a);
              MouseInputHandler.field_a = stackIn_233_0;
              var2_ref = LoginCredentialsFactory.field_d;
              synchronized (var2_ref) {
                boolean decompiledSharedTail0 = !(!MouseInputHandler.field_a);
                if (!decompiledSharedTail0) {
                  AchievementStatusRequest.field_l.stop(-22719);
                  decompiledSharedTail0 = (var10 != 0);
                }
                if (decompiledSharedTail0) {
                  stackIn_241_0 = AchievementStatusRequest.field_l;
                  if (!PcmResampler.field_g) {
                    stackIn_242_1 = AccountCreationResultPanel.field_mb;
                  } else {
                    stackIn_242_1 = PanelSpriteFactory.field_c;
                  }
                  ((MidiPcmStream) (Object) stackIn_241_0).playTrack(stackIn_242_1, true, 54);
                }
                LoginCredentialsFactory.field_d.flushAndMarkDrainCheck();
              }
            }
            if (MusicPatchPcmStream.field_o != null &&
              MusicPatch.field_j == -1) {
              if (RasterStateSnapshot.field_m == 0) {
                if (ArchiveLoadStep.field_f == 98) {
                  MusicPatchPcmStream.field_o.moveKeyboardSelection(-1, 12011);
                }
                if (ArchiveLoadStep.field_f == 99) {
                  MusicPatchPcmStream.field_o.moveKeyboardSelection(1, 12011);
                }
                if (ArchiveLoadStep.field_f == 96) {
                  MusicPatchPcmStream.field_o.activateSelectedEntry(false, -31729, -1);
                }
                if (ArchiveLoadStep.field_f == 97) {
                  MusicPatchPcmStream.field_o.activateSelectedEntry(false, -31729, 1);
                }
                if (ArchiveLoadStep.field_f == 102 &&
                  !MusicPatchPcmStream.field_o.field_e) {
                  MusicPatchPcmStream.field_o.activateSelectedEntry(false, -31729, -16);
                }
                if (ArchiveLoadStep.field_f == 103 &&
                  !MusicPatchPcmStream.field_o.field_e) {
                  MusicPatchPcmStream.field_o.activateSelectedEntry(false, -31729, 16);
                }
                if (ArchiveLoadStep.field_f == 84) {
                  MusicPatchPcmStream.field_o.activateSelectedEntry(false, -31729, 0);
                }
              }
              if (ArchiveLoadStep.field_f == 13) {
                MusicPatchPcmStream.field_o.closeActiveSubmenu(-1);
              }
            }
            if (84 != ArchiveLoadStep.field_f) {
              continue;
            }
            if (MusicPatch.field_j != 0) {
              continue;
            }
            stackIn_307_0 = 0;
            stackIn_307_1 = DisplayNameSelectionFlow.field_b;
            if (var10 == 0) {
              if (stackIn_307_0 == stackIn_307_1) {
                ProxyAuthenticationRequiredException.resetToInitialLoginDialog(-6144);
                MusicPatch.field_j = 2;
              }
              if (DisplayNameSelectionFlow.field_b != 1) {
                continue;
              }
              MusicPatchPcmStream.field_o.field_l = false;
              PostLoginMessageDialog.field_a = 0;
              MusicPatchPcmStream.field_o.field_e = false;
              MusicPatch.field_j = -1;
              if (this.field_L) {
                continue;
              }
              MusicPatchPcmStream.field_o.field_n = 0;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_307_0 = 0;
            stackIn_307_1 = ClientClock.field_c;
          }
          if ((stackIn_307_0 < stackIn_307_1 ||
            !(LoginFormResources.field_b <= 1)) &&
            (LoginCredentials.field_a[13] ||
            LogoMesh.field_q != -1 &&
            (SectorCacheStore.field_e != 0 ||
            LoginCredentials.field_a[83] ||
            LoginCredentials.field_a[84])) && (PcmResampler.field_g &&
            MusicPatchPcmStream.field_o == null)) {
            PcmResampler.field_g = false;
            if (null == MusicPatchPcmStream.field_o) {
              MusicPatchPcmStream.field_o = new BouncedownMenu();
              if (var10 != 0) {
                MusicPatchPcmStream.field_o.field_b = true;
              }
            } else {
              MusicPatchPcmStream.field_o.field_b = true;
            }
            MusicPatchPcmStream.field_o.field_n = -1 + LoginFormResources.field_b;
            if (LoginFormResources.field_b == 1) {
              LeaderboardSubmission.field_n[0].field_n = 0;
              this.prepareSinglePlayerScoreSubmission(false, ClientClock.field_c);
              if (PostLoginMessageDialog.field_a <= 0) {
                MusicPatchPcmStream.field_o.field_n = 11;
                MusicPatchPcmStream.field_o.field_e = true;
                if (var10 != 0) {
                  MusicPatchPcmStream.field_o.field_l = true;
                }
              } else {
                MusicPatchPcmStream.field_o.field_l = true;
              }
              LogoMesh.field_q = -1;
            }
            StartupLogoRenderer.field_c = 1.0;
            LoginFormResources.field_b = 3;
            if (MouseInputHandler.field_a) {
              var2_ref = LoginCredentialsFactory.field_d;
              synchronized (var2_ref) {
                AchievementStatusRequest.field_l.playTrack(AccountCreationResultPanel.field_mb, true, 124);
                LoginCredentialsFactory.field_d.flushAndMarkDrainCheck();
              }
            }
          }
          if (PcmResampler.field_g) {
            if (LoginFormResources.field_b == 1) {
              if (LoginCredentials.field_a[96] ||
                LoginCredentials.field_a[EmailFormatValidator.field_m]) {
                dupTemp$1 = LeaderboardSubmission.field_n[0];
                dupTemp$1.field_c = dupTemp$1.field_c - 0.35;
              }
              if (LoginCredentials.field_a[97] ||
                LoginCredentials.field_a[ClientReadinessChecks.field_a]) {
                dupTemp$2 = LeaderboardSubmission.field_n[0];
                dupTemp$2.field_c = dupTemp$2.field_c + 0.35;
              }
            }
            if (LoginFormResources.field_b == 2) {
              if (LoginCredentials.field_a[EmailFormatValidator.field_m]) {
                dupTemp$3 = LeaderboardSubmission.field_n[0];
                dupTemp$3.field_c = dupTemp$3.field_c - 0.35;
              }
              if (LoginCredentials.field_a[ClientReadinessChecks.field_a]) {
                dupTemp$4 = LeaderboardSubmission.field_n[0];
                dupTemp$4.field_c = dupTemp$4.field_c + 0.35;
              }
              if (LoginCredentials.field_a[96]) {
                dupTemp$5 = LeaderboardSubmission.field_n[1];
                dupTemp$5.field_c = dupTemp$5.field_c - 0.35;
              }
              if (LoginCredentials.field_a[97]) {
                dupTemp$6 = LeaderboardSubmission.field_n[1];
                dupTemp$6.field_c = dupTemp$6.field_c + 0.35;
              }
            }
            if (3 <= LoginFormResources.field_b) {
              if (LoginCredentials.field_a[EmailFormatValidator.field_m]) {
                dupTemp$7 = LeaderboardSubmission.field_n[0];
                dupTemp$7.field_c = dupTemp$7.field_c - 0.35;
              }
              if (LoginCredentials.field_a[ClientReadinessChecks.field_a]) {
                dupTemp$8 = LeaderboardSubmission.field_n[0];
                dupTemp$8.field_c = dupTemp$8.field_c + 0.35;
              }
              if (LoginCredentials.field_a[UnreadMessageState.field_g]) {
                dupTemp$9 = LeaderboardSubmission.field_n[2];
                dupTemp$9.field_c = dupTemp$9.field_c - 0.35;
              }
              if (LoginCredentials.field_a[ProgressDialog.field_S]) {
                dupTemp$10 = LeaderboardSubmission.field_n[2];
                dupTemp$10.field_c = dupTemp$10.field_c + 0.35;
              }
              if (LoginCredentials.field_a[96]) {
                dupTemp$11 = LeaderboardSubmission.field_n[1];
                dupTemp$11.field_c = dupTemp$11.field_c - 0.35;
              }
              if (LoginCredentials.field_a[97]) {
                dupTemp$12 = LeaderboardSubmission.field_n[1];
                dupTemp$12.field_c = dupTemp$12.field_c + 0.35;
              }
            }
          }
          PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b - 1].field_d = 6;
          PlayfieldPlatforms.field_c[-2 + PlayfieldPlatforms.field_b].field_d = 6;
          PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b - 3].field_d = 6;
          if (null == MusicPatchPcmStream.field_o ||
            !PcmResampler.field_g) {
            SlimeCollisionSupport.resolveSlimeCollisions(false);
          }
          var2_int = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var2_int < LoginFormResources.field_b) {
              stackIn_464_0 = ~LeaderboardSubmission.field_n[var2_int].field_n;
              stackIn_464_1 = -1;
              if (var10 != 0) {
                if (stackIn_464_0 < stackIn_464_1) {
                  dupTemp$13 = PlayfieldPlatforms.field_c[var2_int];
                  dupTemp$13.field_h = dupTemp$13.field_h - StartupLogoRenderer.field_c;
                  stackIn_478_0 = compareDoublesNaNResultNegative(-16.0, PlayfieldPlatforms.field_c[var2_int].field_h);
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_464_0 >= stackIn_464_1 &&
                  LeaderboardSubmission.field_n[var2_int].field_p <= 0) {
                  LeaderboardSubmission.field_n[var2_int].fadeOutGrowthSound(DialogTransitionSupport.field_a, false);
                  LeaderboardSubmission.field_n[var2_int].fadeOutShrinkSound(DialogTransitionSupport.field_a, (byte) 106);
                } else {
                  if (null == MusicPatchPcmStream.field_o ||
                    !PcmResampler.field_g) {
                    LeaderboardSubmission.field_n[var2_int].updateSlimePhysics(PlayfieldPlatforms.field_c, EmailFormatValidator.field_l, PlayfieldPlatforms.field_b, DialogTransitionSupport.field_a, StartupLogoRenderer.field_c, (byte) 90);
                  }
                  if (!PcmResampler.field_g) {
                    if (LeaderboardSubmission.field_n[var2_int].field_h != 0) {
                      dupTemp$14 = LeaderboardSubmission.field_n[var2_int];
                      dupTemp$14.field_c = dupTemp$14.field_c - 0.35;
                    } else {
                      dupTemp$15 = LeaderboardSubmission.field_n[var2_int];
                      dupTemp$15.field_c = dupTemp$15.field_c + 0.35;
                    }
                    if (50.0 > LeaderboardSubmission.field_n[var2_int].field_u) {
                      LeaderboardSubmission.field_n[var2_int].field_h = 0;
                    }
                    if (462.0 < LeaderboardSubmission.field_n[var2_int].field_u) {
                      LeaderboardSubmission.field_n[var2_int].field_h = 1;
                    }
                  }
                }
                var2_int++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              var2_int = 0;
              while (true) {
                stackIn_464_0Lifetime1 = ~PlayfieldPlatforms.field_b;
                stackIn_464_1Lifetime1 = ~var2_int;
                if (stackIn_464_0Lifetime1 >= stackIn_464_1Lifetime1) {
                  break;
                }
                dupTemp$13Lifetime1 = PlayfieldPlatforms.field_c[var2_int];
                dupTemp$13Lifetime1.field_h = dupTemp$13Lifetime1.field_h - StartupLogoRenderer.field_c;
                stackIn_478_0 = compareDoublesNaNResultNegative(-16.0, PlayfieldPlatforms.field_c[var2_int].field_h);
                if (var10 != 0) {
                  break scanLoop1;
                }
                if (stackIn_478_0 > 0) {
                  PlayfieldPlatforms.field_c[var2_int].respawnPlatform(116, IsaacRandom.chooseRandomPlatformType(true), (double)(int)(Math.random() * 384.0 + 64.0));
                  var3 = Math.random() * 32.0;
                  if (PlayfieldPlatforms.field_c[(-4 + PlayfieldPlatforms.field_b + var2_int) % (-3 + PlayfieldPlatforms.field_b)].field_h + 32.0 + var3 > PlayfieldPlatforms.field_c[var2_int].field_h) {
                    PlayfieldPlatforms.field_c[var2_int].field_h = PlayfieldPlatforms.field_c[(var2_int - (-PlayfieldPlatforms.field_b + 4)) % (-3 + PlayfieldPlatforms.field_b)].field_h + 32.0 + var3;
                  }
                }
                PlayfieldPlatforms.field_c[var2_int].updatePlatform(-64);
                var2_int++;
              }
            }
            stackIn_478_0 = 0;
            break;
          }
          if (stackIn_478_0 < PanelSpriteFactory.field_e) {
            PanelSpriteFactory.field_e = PanelSpriteFactory.field_e + 1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2_ref2), "Bounce.OA(" + param0 + ')');
        }
    }

    final void updateClient(byte param0) {
        boolean stackIn_5_1 = false;
        int stackIn_71_1 = 0;
        boolean stackIn_72_2 = false;
        RuntimeException decompiledCaughtException = null;
        AchievementSubmission var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        var3 = field_N;
        try {
          AccountNameRequests.field_a.serviceOutput();
          LoginCredentialsFactory.field_d.serviceOutput();
          stackIn_5_1 = (DialWidgetRenderer.field_f != null);
          this.serviceFramework(stackIn_5_1, -73);
          if (ModalDialog.field_z) {
            this.openGameArchives(-16);
            ModalDialog.field_z = false;
          }
          if (param0 != 37) {
            return;
          }
          if (DialWidgetRenderer.field_f != null &&
            DialWidgetRenderer.field_f.focusLost) {
            ArchiveNetworkClient.resetOpenLeaderboardView((byte) 121);
            ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 80);
            DialWidgetRenderer.field_f.exitFullscreen((byte) -121, DebouncedFieldValidator.field_e);
            DialWidgetRenderer.field_f = null;
            MusicPatchEnvelope.field_h.requestFocus();
          }
          if (LoginPanel.shouldKeepAccountMenuOpen(-31077)) {
            this.tickAccountUi(0);
            if (!AccountMenuAvailability.isAccountMenuAvailable((byte) -118)) {
              return;
            }
            this.loadGameAssets(false, param0 + 3097);
            if (var3 == 0) {
              return;
            }
          }
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted0 = true;
          if (AwtRasterBuffer.field_c) {
            if ((TextLineMetrics.field_d != null) &&
              (decompiledFrameRemainder0 = !(!TextLineMetrics.field_d.field_g))) {
              TextHotspotBounds.field_g = TextHotspotBounds.field_g | TextLineMetrics.field_d.field_k;
              PostLoginMessageDialog.field_a = PostLoginMessageDialog.field_a & ~TextLineMetrics.field_d.field_k;
              TextLineMetrics.field_d = null;
              if (0 < PostLoginMessageDialog.field_a) {
                MusicPatchPcmStream.field_o.field_e = false;
                MusicPatchPcmStream.field_o.field_l = true;
              }
              TextLayout.resetDialogTransitionsAndTooltips((byte) -127);
              var2 = (AchievementSubmission) (IterableNodeHashTable.field_c.beginForward((byte) -104));
              while (null != var2) {
                PackedBitInput.enqueueAchievementSubmission((byte) 109, var2, 4);
                var2 = (AchievementSubmission) (IterableNodeHashTable.field_c.nextForward((byte) 70));
                if (var3 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted0) {
                decompiledFrameRemainder0 = (var3 != 0);
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0)) {
              if (RichTextWidget.isLeaderboardMenuOpen((byte) 122)) {
                var2_int = DiskCacheWorker.processLeaderboardMenuInput(param0 + 88);
                if (var2_int == 2 &&
                  DialWidgetRenderer.field_f != null) {
                  ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 111);
                  DialWidgetRenderer.field_f.exitFullscreen((byte) -121, DebouncedFieldValidator.field_e);
                  DialWidgetRenderer.field_f = null;
                  MusicPatchEnvelope.field_h.requestFocus();
                }
                if (var2_int == 3) {
                  AccountNameAvailabilityValidator.requestFullscreen(30432);
                }
                if (4 == var2_int) {
                  LoadingTextLabels.resumeOfflinePlay((byte) 122);
                  SocialListEntry.field_nb = true;
                }
                return;
              }
              if (!ArchiveIndex.scheduleRetryForInterruptedSession(false)) {
                this.updateGameAndMenu(-124);
                decompiledFrameRemainder0 = (var3 != 0);
              }
              if (decompiledFrameRemainder0) {
                stackIn_71_1 = -119;
                stackIn_72_2 = (null != DialWidgetRenderer.field_f);
                var2_intLifetime2 = ArchiveSourceManager.pollAccountMenuActions((GameClient) (this), stackIn_71_1, stackIn_72_2);
                if (1 != var2_intLifetime2) {
                  if (2 == var2_intLifetime2) {
                    if (null != DialWidgetRenderer.field_f) {
                      ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 103);
                      DialWidgetRenderer.field_f.exitFullscreen((byte) -115, DebouncedFieldValidator.field_e);
                      DialWidgetRenderer.field_f = null;
                      MusicPatchEnvelope.field_h.requestFocus();
                    }
                    TextFieldStyle.openQuitPage(DiskCacheWorker.getActiveApplet(param0 ^ 37), 6091);
                    if ((var3 != 0) &&
                      (null != DialWidgetRenderer.field_f)) {
                      ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 121);
                      DialWidgetRenderer.field_f.exitFullscreen((byte) -127, DebouncedFieldValidator.field_e);
                      DialWidgetRenderer.field_f = null;
                      MusicPatchEnvelope.field_h.requestFocus();
                    }
                  }
                } else {
                  if (null != DialWidgetRenderer.field_f) {
                    ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 121);
                    DialWidgetRenderer.field_f.exitFullscreen((byte) -127, DebouncedFieldValidator.field_e);
                    DialWidgetRenderer.field_f = null;
                    MusicPatchEnvelope.field_h.requestFocus();
                  }
                }
                if (var3 != 0) {
                  this.loadGameAssets(true, 3134);
                }
              }
            }
          } else {
            this.loadGameAssets(true, 3134);
          }
          do {
            if (!ValidationStatusWidget.readNextGamePacket(true, CachedArchiveSource.field_n)) {
              ByteArrayPoolSupport.flushGamePackets(0, true);
              break;
            }
            this.dispatchCommonPacket(-4);
          } while (var3 == 0);
          if (!SocketArchiveNetworkClient.shouldReconnectFromMenu(-11)) {
            return;
          }
          var2_intLifetime1 = this.attemptReconnect(param0 ^ 36);
          if (var2_intLifetime1 == 0 ||
            var2_intLifetime1 == 1) {
            ClientStartupResources.resendPendingPlayerData(3, (byte) -29);
            InheritableRenderProperties.resendPendingGameServiceRequests(4, -1);
          }
          if (var2_intLifetime1 != 2) {
            return;
          }
          LoginFormResources.enterLobbyFromStartup(240, (RgbSprite[]) null, 320, ResourceArchive.field_e.field_s, ConfirmedEmailAvailabilityValidator.field_p[0].field_o, WeightedObjectCache.field_f.field_s, ResourceArchive.field_e.field_s, 3, 2, ResourceArchive.field_e, WeightedObjectCache.field_f, (RgbSprite[]) null, ConfirmedEmailAvailabilityValidator.field_p[0].field_t, WeightedObjectCache.field_f.field_s);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2_ref), "Bounce.V(" + param0 + ')');
        }
    }

    final static void sortLeaderboardIndices(int param0, int param1, int param2, int param3, int param4, int param5, boolean param6) {
        int incrementValue$0 = 0;
        int stackIn_12_0 = 0;
        boolean stackIn_16_0 = false;
        boolean stackIn_25_0 = false;
        int stackIn_31_0 = 0;
        int stackIn_44_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_24_0;
        boolean stackOut_15_0;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        var14 = field_N;
        try {
          if (param5 <= param3) {
            return;
          }
          if (param1 <= (1 + param3)) {
            return;
          }
          if (param1 > (5 + param3) &&
            ~param0 != ~param4) {
            var7_int = (param4 & param0 & 1) + (param4 >> 1) + (param0 >> 1);
            var8 = param3;
            var9 = param4;
            var10 = param0;
            var11 = param3;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (var11 >= param1))) {
              var12 = LeaderboardPlayerRecord.field_f[var11];
              stackOut_24_0 = param6;
              stackIn_44_0 = stackOut_24_0 ? 1 : 0;
              stackIn_25_0 = stackOut_24_0;
              if (var14 == 0) {
                if (stackIn_25_0) {
                  stackIn_31_0 = DialWidgetRenderer.field_j[var12];
                } else {
                  stackIn_31_0 = BouncedownClientSupport.field_b[var12];
                }
                var13 = stackIn_31_0;
                if (var7_int < var13) {
                  LeaderboardPlayerRecord.field_f[var11] = LeaderboardPlayerRecord.field_f[var8];
                  incrementValue$0 = var8;
                  var8++;
                  LeaderboardPlayerRecord.field_f[incrementValue$0] = var12;
                  if (var13 < var9) {
                    var9 = var13;
                  }
                } else {
                  if (var13 > var10) {
                    var10 = var13;
                  }
                }
                var11++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              Bounce.sortLeaderboardIndices(var9, var8, 22668, param3, param4, param5, param6);
              stackIn_44_0 = param0;
            }
            Bounce.sortLeaderboardIndices(stackIn_44_0, param1, param2, var8, var10, param5, param6);
            return;
          }
          var7_intLifetime1 = -1 + param1;
          scanLoop1: while (true) {
            stackIn_12_0 = ~var7_intLifetime1;
            scanLoop2: while (stackIn_12_0 < ~param3) {
              var8Lifetime1 = param3;
              while (var7_intLifetime1 > var8Lifetime1) {
                var9Lifetime1 = LeaderboardPlayerRecord.field_f[var8Lifetime1];
                var10Lifetime1 = LeaderboardPlayerRecord.field_f[1 + var8Lifetime1];
                stackOut_15_0 = DualLinkNodeHashTable.precedesPlayerResult(var9Lifetime1, param6, var10Lifetime1, (byte) 97);
                stackIn_12_0 = stackOut_15_0 ? 1 : 0;
                stackIn_16_0 = stackOut_15_0;
                if (var14 != 0) {
                  continue scanLoop2;
                }
                if (stackIn_16_0) {
                  LeaderboardPlayerRecord.field_f[var8Lifetime1] = var10Lifetime1;
                  LeaderboardPlayerRecord.field_f[1 + var8Lifetime1] = var9Lifetime1;
                }
                var8Lifetime1++;
              }
              var7_intLifetime1--;
              if (var14 == 0) {
                continue scanLoop1;
              }
              return;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var7), "Bounce.RA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(11, (byte) 122, "bouncedown");
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "Bounce.init()");
        }
    }

    final void disposeClient(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != AccountNameRequests.field_a) {
            AccountNameRequests.field_a.dispose();
          }
          if (LoginCredentialsFactory.field_d != null) {
            LoginCredentialsFactory.field_d.dispose();
          }
          if (param0 != -111) {
            this.field_E = true;
          }
          if (DialWidgetRenderer.field_f != null) {
            ContentTransitionDialog.detachCanvasInputListeners(DialWidgetRenderer.field_f, (byte) 101);
            DialWidgetRenderer.field_f.exitFullscreen((byte) -122, DebouncedFieldValidator.field_e);
            DialWidgetRenderer.field_f = null;
            MusicPatchEnvelope.field_h.requestFocus();
          }
          ArchiveProvider.closeClientConnectionsAndInput((byte) 18);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2), "Bounce.CA(" + param0 + ')');
        }
    }

    public static void clearBouncedownGlobals(byte param0) {
        try {
          field_A = null;
          field_G = null;
          int var1_int = -98 / ((-25 - param0) / 60);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "Bounce.SA(" + param0 + ')');
        }
    }

    private final void loadGameAssets(boolean param0, int param1) {
        Throwable decompiledCaughtException = null;
        PcmResampler var3 = null;
        Object var3_ref = null;
        int var3_int = 0;
        Object var3_ref2 = null;
        RuntimeException var3_ref3 = null;
        int var5 = 0;
        var5 = field_N;
        try {
          SectorCacheStore.runFeatureFlagGuard(32459);
          EmailLoginCredentials.updateDialogInput((byte) -37, LobbyReconnectController.field_a);
          if (SlimeCollisionSupport.field_e != null) {
            if (null != WhirlpoolHasher.field_c && (!WhirlpoolHasher.field_c.ensureIndexLoaded(-79) ||
              !WhirlpoolHasher.field_c.tryLoadAllGroups((byte) -41))) {
              AgeValidator.setLoadingProgress(AgeValidator.formatArchiveLoadingMessage(LoadingTextLabels.field_a, WhirlpoolHasher.field_c, 130, AppletShell.field_k), -99, 10.0f);
              return;
            }
            if (IntrusiveNode.field_e != null && (!IntrusiveNode.field_e.ensureIndexLoaded(51) ||
              !IntrusiveNode.field_e.tryLoadAllGroups((byte) -109))) {
              AgeValidator.setLoadingProgress(AgeValidator.formatArchiveLoadingMessage(LoadingTextLabels.field_a, IntrusiveNode.field_e, 130, AppletShell.field_k), -114, 20.0f);
              return;
            }
            if (null != MidiPcmStream.field_D && (!MidiPcmStream.field_D.ensureIndexLoaded(67) ||
              !MidiPcmStream.field_D.tryLoadAllGroups((byte) -43))) {
              AgeValidator.setLoadingProgress(AgeValidator.formatArchiveLoadingMessage(AchievementSubmission.field_n, MidiPcmStream.field_D, param1 ^ 3260, LoginFormResources.field_e), -120, 30.0f);
              return;
            }
            if (SlimeCollisionSupport.field_e != null && (!SlimeCollisionSupport.field_e.ensureIndexLoaded(param1 - 3027) ||
              !SlimeCollisionSupport.field_e.tryLoadAllGroups((byte) -113))) {
              AgeValidator.setLoadingProgress(AgeValidator.formatArchiveLoadingMessage(AchievementSubmission.field_n, SlimeCollisionSupport.field_e, 130, LoginFormResources.field_e), param1 - 3156, 40.0f);
              return;
            }
            if (null != StartupLogoResources.field_a && (!StartupLogoResources.field_a.ensureIndexLoaded(94) ||
              !StartupLogoResources.field_a.tryLoadAllGroups((byte) -101))) {
              AgeValidator.setLoadingProgress(AgeValidator.formatArchiveLoadingMessage(CredentialPacketEncoder.field_b, StartupLogoResources.field_a, 130, GraphicsLoadingStatus.field_a), -86, 50.0f);
              return;
            }
            if (DelayedIncomingPacket.field_j != null && (!DelayedIncomingPacket.field_j.ensureIndexLoaded(param1 - 3219) ||
              !DelayedIncomingPacket.field_j.tryLoadGroupByName("basic", false))) {
              AgeValidator.setLoadingProgress(SocialListEntry.formatArchiveLoadingMessage((byte) -67, CredentialPacketEncoder.field_b, GraphicsLoadingStatus.field_a, DelayedIncomingPacket.field_j, "basic"), -39, 60.0f);
              return;
            }
            if (LobbyReconnectController.field_c != null && (!LobbyReconnectController.field_c.ensureIndexLoaded(param1 - 3244) ||
              !LobbyReconnectController.field_c.tryLoadAllGroups((byte) -46))) {
              AgeValidator.setLoadingProgress(SocialListEntry.formatArchiveLoadingMessage((byte) -92, AccountNameAvailabilityValidator.field_k, RichTextWidget.field_B, LobbyReconnectController.field_c, ""), param1 ^ -3159, 80.0f);
              return;
            }
            if (!param0) {
              return;
            }
            TextLayout.resetDialogTransitionsAndTooltips((byte) -127);
            AgeValidator.setLoadingProgress(SecondaryNodeDequeIterator.field_a, param1 - 3248, 85.0f);
            this.renderClientFrame(4);
            var3 = new PcmResampler(22050, AudioOutput.field_r);
            DialogTransitionSupport.field_a[0] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "dissolve1").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[3] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "slime_grows").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[4] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "slime_jump").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[5] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "slime_jump_large").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[6] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "slime_jump_small").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[7] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "slime_land").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[8] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "slime_reduces").toPcmSample().resample(var3);
            DialogTransitionSupport.field_a[9] = SynthesizedSoundEffect.loadByName(WhirlpoolHasher.field_c, "", "squish").toPcmSample().resample(var3);
            AgeValidator.setLoadingProgress(SecondaryNodeDequeIterator.field_a, -21, 90.0f);
            this.renderClientFrame(4);
            DialogTransitionSupport.field_a[11] = VorbisSample.loadByName(IntrusiveNode.field_e, "", "slime_eek").decodeAllToPcm().resample(var3);
            DialogTransitionSupport.field_a[12] = VorbisSample.loadByName(IntrusiveNode.field_e, "", "slime_falls").decodeAllToPcm().resample(var3);
            DialogTransitionSupport.field_a[13] = VorbisSample.loadByName(IntrusiveNode.field_e, "", "slime_laughs").decodeAllToPcm().resample(var3);
            DialogTransitionSupport.field_a[14] = VorbisSample.loadByName(IntrusiveNode.field_e, "", "slime_ooh").decodeAllToPcm().resample(var3);
            DialogTransitionSupport.field_a[15] = VorbisSample.loadByName(IntrusiveNode.field_e, "", "slime_ow").decodeAllToPcm().resample(var3);
            AgeValidator.setLoadingProgress(LobbyReconnectController.field_g, -125, 95.0f);
            var3_ref = null;
            this.renderClientFrame(4);
            AccountCreationResultPanel.field_mb = MusicTrack.load(SlimeCollisionSupport.field_e, "", "bounce down title screen");
            PanelSpriteFactory.field_c = MusicTrack.load(SlimeCollisionSupport.field_e, "", "bounce");
            SlimeCollisionSupport.field_e = null;
            LeaderboardMenuState.field_d = new SoundCache(WhirlpoolHasher.field_c, IntrusiveNode.field_e);
            IntrusiveNode.field_e = null;
            WhirlpoolHasher.field_c = null;
            RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
            return;
          }
          if (MidiPcmStream.field_D != null) {
            if (!AchievementStatusRequest.field_l.prepareTrackSamples((byte) -122, LeaderboardMenuState.field_d, MidiPcmStream.field_D, AccountCreationResultPanel.field_mb, 176400)) {
              return;
            }
            if (!AchievementStatusRequest.field_l.prepareTrackSamples((byte) -124, LeaderboardMenuState.field_d, MidiPcmStream.field_D, PanelSpriteFactory.field_c, 176400)) {
              return;
            }
            AchievementStatusRequest.field_l.releasePatchSampleIds(param1 ^ 3118);
            MidiPcmStream.field_D = null;
            LeaderboardMenuState.field_d = null;
            RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
            return;
          }
          if (null == StartupLogoResources.field_a) {
            PcmResampler.field_g = false;
            var3_int = 0;
            do {
              if (!(var3_int < PlayfieldPlatforms.field_b)) {
                PlayfieldPlatforms.field_b = 0;
                break;
              }
              PlayfieldPlatforms.field_c[var3_int] = new Platform();
              var3_int++;
            } while (var5 == 0);
            var3_int = 0;
            do {
              if (var3_int >= 480) {
                PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b].respawnPlatform(81, 6, (double)(int)(64.0 + Math.random() * 384.0));
                PlayfieldPlatforms.field_b = PlayfieldPlatforms.field_b + 1;
                PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b].respawnPlatform(89, 6, (double)(int)(Math.random() * 384.0 + 64.0));
                PlayfieldPlatforms.field_b = PlayfieldPlatforms.field_b + 1;
                PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b].respawnPlatform(60, 6, (double)(int)(384.0 * Math.random() + 64.0));
                PlayfieldPlatforms.field_b = PlayfieldPlatforms.field_b + 1;
                LeaderboardSubmission.field_n[0] = new Slime();
                LeaderboardSubmission.field_n[1] = new Slime();
                LeaderboardSubmission.field_n[2] = new Slime();
                TextHotspotBounds.setTargetFrameRate(50, (byte) 127);
                LoginCredentialsFactory.field_h = this;
                break;
              }
              PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b].respawnPlatform(42, 0, (double)(int)(Math.random() * 384.0 + 64.0));
              PlayfieldPlatforms.field_c[PlayfieldPlatforms.field_b].field_h = (double)var3_int;
              PlayfieldPlatforms.field_b = PlayfieldPlatforms.field_b + 1;
              var3_int += 64;
            } while (var5 == 0);
            if (param1 != 3134) {
              this.field_E = true;
            }
            MusicPatchPcmStream.field_o = new BouncedownMenu();
            var3_ref2 = LoginCredentialsFactory.field_d;
            synchronized (var3_ref2) {
              AchievementStatusRequest.field_l.setMasterVolume(DefaultTextWidgetRenderer.field_a / 2, 100);
              AchievementStatusRequest.field_l.playTrack(AccountCreationResultPanel.field_mb, true, 85);
              LoginCredentialsFactory.field_d.flushAndMarkDrainCheck();
            }
            if (!SpriteButtonStyle.isOfflineMode(767564065)) {
              TextLineMetrics.field_d = NetworkArchiveRequest.enqueueNumberedGameServiceRequest(-97, 4);
            }
            AwtRasterBuffer.field_c = true;
            RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
            return;
          }
          AgeValidator.setLoadingProgress(LeaderboardSubmission.field_i, -75, 99.0f);
          this.renderClientFrame(4);
          ResourceArchive.field_e = DisplayNameSelectionPanel.loadBitmapFontByName(param1 ^ -3135, LobbyReconnectController.field_c, "b12", StartupLogoResources.field_a, "");
          SpriteButtonStyle.field_s = DisplayNameSelectionPanel.loadBitmapFontByName(-1, LobbyReconnectController.field_c, "comic20", StartupLogoResources.field_a, "");
          WeightedObjectCache.field_f = DisplayNameSelectionPanel.loadBitmapFontByName(-1, LobbyReconnectController.field_c, "newfont", StartupLogoResources.field_a, "");
          ClientMenuSupport.field_e = SpriteArchiveLoader.loadSpriteByName("title", StartupLogoResources.field_a, "", 0);
          AccountServiceResponseHandler.field_a = SpriteArchiveLoader.loadSpriteByName("title_achievements", StartupLogoResources.field_a, "", param1 - 3134);
          AccountRequestState.field_b = SpriteArchiveLoader.loadSpriteByName("title_highscores", StartupLogoResources.field_a, "", 0);
          MenuSelectionInput.field_k = SpriteArchiveLoader.loadSpriteByName("title_instructions", StartupLogoResources.field_a, "", 0);
          ConfirmedEmailAvailabilityValidator.field_p = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -13, "frame");
          LoginFlowState.field_d = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 117, "frame_50");
          TaggedServerDataRequest.field_n = SpriteArchiveLoader.loadSpriteByName("welldone", StartupLogoResources.field_a, "", param1 ^ 3134);
          LoginMethodPreference.field_b = SpriteArchiveLoader.loadSpriteByName("betterluck", StartupLogoResources.field_a, "", 0);
          if (SectorCacheStore.isFeatureEnabled(0, (byte) 88)) {
            RichTextLayout.field_q = SpriteArchiveLoader.loadSpriteByName("bg_halloween", StartupLogoResources.field_a, "", 0);
            IntrusiveNodeHashTable.field_f = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 118, "bats");
            if (var5 != 0) {
              RichTextLayout.field_q = SpriteArchiveLoader.loadSpriteByName("background", StartupLogoResources.field_a, "", 0);
            }
          } else {
            RichTextLayout.field_q = SpriteArchiveLoader.loadSpriteByName("background", StartupLogoResources.field_a, "", 0);
          }
          BufferedSocket.field_o = SpriteArchiveLoader.loadSpriteByName("wall", StartupLogoResources.field_a, "", param1 - 3134);
          PacketBuffer.field_j = SpriteArchiveLoader.loadSpriteByName("topspikes", StartupLogoResources.field_a, "", param1 ^ 3134);
          FlatCheckboxStyle.field_m = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -68, "squish");
          DropTargetWidgetContainer.field_A = SpriteArchiveLoader.loadSpriteByName("spikes", StartupLogoResources.field_a, "", param1 ^ 3134);
          SpriteArchiveLoader.loadSpriteByName("scorebox", StartupLogoResources.field_a, "", 0);
          ArchiveNetworkStatus.field_a = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -115, "pupils");
          LoginPanel.field_G = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 111, "pops");
          Platform.field_a = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 119, "players");
          LobbyReconnectController.field_d = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -38, "newhighscore");
          PackedBitInput.field_a = SpriteArchiveLoader.loadSpriteByName("plat1", StartupLogoResources.field_a, "", 0);
          MeshMaterial.field_f = SpriteArchiveLoader.loadSpriteByName("plat1b", StartupLogoResources.field_a, "", 0);
          DisplayNameSelectionPanel.field_F = SpriteArchiveLoader.loadSpriteByName("plat2", StartupLogoResources.field_a, "", 0);
          ClientTypeLists.field_b = SpriteArchiveLoader.loadSpriteByName("eye", StartupLogoResources.field_a, "", 0);
          PanelSpriteFactory.field_d = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -63, "mouths");
          AchievementStatusRequest.field_h = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -116, "fire");
          LeaderboardPlayerRecord.field_c = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -81, "burns");
          ClientConnectionSupport.field_c = SpriteArchiveLoader.loadSpriteByName("plat0", StartupLogoResources.field_a, "", 0);
          StartupAndLoginResources.field_n = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 125, "plat3");
          BouncedownMenuEntry.field_h = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 117, "plat4");
          MatchingFieldValidator.field_j = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 120, "plat4grw");
          AccountErrorFactory.field_e = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 10, "plat4shr");
          LoadingTextLabels.field_d = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -15, "plat4spi");
          SpriteArchiveLoader.loadSpriteByName("clickme", StartupLogoResources.field_a, "", param1 - 3134);
          DualLinkNode.field_h = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 108, "achievements");
          LeaderboardMenuState.field_c = SpriteArchiveLoader.loadSpriteByName("unachieved", DelayedIncomingPacket.field_j, "basic", 0);
          SpriteArchiveLoader.loadSpriteByName("orbcoin", DelayedIncomingPacket.field_j, "basic", 0);
          LeaderboardQueries.field_a = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 114, "wins");
          LoginScreenData.field_b = SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) -94, "draw");
          SpriteArchiveLoader.loadSpriteByName("instructions", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("highscorebutton", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("1player", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("2player", StartupLogoResources.field_a, "", param1 - 3134);
          SpriteArchiveLoader.loadSpriteByName("3player", StartupLogoResources.field_a, "", param1 - 3134);
          SectorCacheStore.loadNamedSpriteFrames(StartupLogoResources.field_a, "", (byte) 114, "arrows");
          SpriteArchiveLoader.loadSpriteByName("fullscreen", StartupLogoResources.field_a, "", param1 ^ 3134);
          SpriteArchiveLoader.loadSpriteByName("musicon", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("musicoff", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("soundon", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("soundoff", StartupLogoResources.field_a, "", param1 ^ 3134);
          SpriteArchiveLoader.loadSpriteByName("quitgame", StartupLogoResources.field_a, "", 0);
          SpriteArchiveLoader.loadSpriteByName("instruct", StartupLogoResources.field_a, "", 0);
          StandardContentDialog.initializeMenuTheme(ResourceArchive.field_e, 4, 16777215, 0, WeightedObjectCache.field_f, 240, (RgbSprite[]) null, 8, 320, 20, -35, 20, (RgbSprite[]) null, 320, 16741888, 14, (RgbSprite[]) null, 8, 20, 16697912, 0);
          AppletNavigation.field_c = 16777215;
          StartupLogoResources.field_a = null;
          DirectByteStorage.field_f = 16697912;
          IntrusiveDeque.field_a = 16741888;
          RichTextWidget.resetFrameTimingAndInputHistory((byte) -44);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref3 = (RuntimeException) (Object) decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var3_ref3), "Bounce.PA(" + param0 + ',' + param1 + ')');
        }
    }

    final void initializeClient(byte param0) {
        this.initializeFramework(9, 0, 10, 3, 7, 8764, false, 8);
        AudioOutput.configureAudio(22050, true, 10);
        AccountNameRequests.field_a = AudioOutput.createOutput(DebouncedFieldValidator.field_e, (java.awt.Component) ((Object) MusicPatchEnvelope.field_h), 0, 512);
        LoginCredentialsFactory.field_d = AudioOutput.createOutput(DebouncedFieldValidator.field_e, (java.awt.Component) ((Object) MusicPatchEnvelope.field_h), 1, 22050);
        EmailFormatValidator.field_l = new PcmStreamMixer();
        AccountNameRequests.field_a.setRootStream(EmailFormatValidator.field_l);
        HighscoresMenuState.field_c = 1;
        SlimeCollisionSupport.field_a = new int[1];
        QuickChatCommandType.field_b = null;
        AchievementStatusRequest.field_l = new MidiPcmStream();
        if (param0 != -6) {
          return;
        }
        try {
          AchievementStatusRequest.field_l.setChannelProgram((byte) 114, 128, 9);
          LoginCredentialsFactory.field_d.setRootStream(AchievementStatusRequest.field_l);
          ToggleButton.field_C = 0.0;
          WeightedCacheEntry.field_n = 0;
          this.configureIncomingPacketHandlers(true, false, 22422, false, false);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "Bounce.EA(" + param0 + ')');
        }
    }

    private final void prepareSinglePlayerScoreSubmission(boolean param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0) {
            this.initializeClient((byte) -116);
          }
          if (0 < param1 &&
            !SpriteButtonStyle.isOfflineMode(767564065)) {
            ValidatedTextField.field_O = param1;
            ContentTransitionPhase.field_a = ViewportSizingController.queueLeaderboardSubmission(new int[]{param1}, ClientMenuSupport.field_c, DefaultTextWidgetRenderer.field_e, ViewportControllerSupport.field_a, StandardContentDialog.field_cb, 3, 13, 65522, (byte) 98);
            LeaderboardQueries.field_f = LeaderboardQueries.getOrQueueLeaderboardQuery(3, 10, 1, -16947, 13);
          }
          if (SpriteButtonStyle.isOfflineMode(767564065)) {
            DisplayNameSelectionFlow.field_b = 0;
            MusicPatch.field_j = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var3), "Bounce.NA(" + param0 + ',' + param1 + ')');
        }
    }

    final void renderClientFrame(int param0) {
        boolean discarded$0 = false;
        boolean discarded$1 = false;
        Object stackIn_5_0 = null;
        Object stackIn_11_0 = null;
        boolean stackIn_12_1 = false;
        BinaryBitmapFont stackIn_320_0 = null;
        int stackIn_320_1 = 0;
        boolean stackIn_320_2 = false;
        boolean stackIn_321_3 = false;
        boolean stackIn_325_4 = false;
        Object stackIn_328_0;
        String stackIn_328_1;
        boolean stackIn_328_2;
        int stackIn_328_3;
        boolean stackIn_329_4 = false;
        BinaryBitmapFont stackIn_332_0 = null;
        int stackIn_332_1 = 0;
        boolean stackIn_332_2 = false;
        boolean stackIn_333_3 = false;
        boolean stackIn_337_4 = false;
        Object stackIn_340_0;
        String stackIn_340_1;
        boolean stackIn_340_2;
        int stackIn_340_3;
        boolean stackIn_341_4 = false;
        BinaryBitmapFont stackIn_344_0 = null;
        boolean stackIn_345_1 = false;
        boolean stackIn_349_2 = false;
        int stackIn_362_0 = 0;
        boolean stackIn_363_1 = false;
        Throwable decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5_int = 0;
        Object var5 = null;
        AchievementPopup var5_ref = null;
        int var6_int = 0;
        BinaryBitmapFont var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var6_intLifetime1;
        int var7Lifetime1;
        int var7Lifetime2;
        var9 = field_N;
        try {
          if (DialWidgetRenderer.field_f != null) {
            stackIn_5_0 = DialWidgetRenderer.field_f;
          } else {
            stackIn_5_0 = MusicPatchEnvelope.field_h;
          }
          var2 = stackIn_5_0;
          if (LoginPanel.shouldKeepAccountMenuOpen(-31077)) {
            stackIn_11_0 = var2;
            if (null != DialWidgetRenderer.field_f) {
              stackIn_12_1 = true;
            } else {
              stackIn_12_1 = ResourceArchive.field_f;
            }
            AchievementSubmission.renderClientFrame((java.awt.Canvas) (stackIn_11_0), stackIn_12_1, true);
            return;
          }
          if (!AwtRasterBuffer.field_c) {
            SoundCache.paintLoadingScreen((java.awt.Canvas) (var2), 0);
            return;
          }
          if (null != TextLineMetrics.field_d) {
            SoundCache.paintLoadingScreen((java.awt.Canvas) (var2), 0);
            return;
          }
          if (param0 != 4) {
            this.field_K = 119;
          }
          var3 = 64;
          RichTextLayout.field_q.drawOpaque(0, 0);
          SoftwareRasterizer.setClip(var3, 0, var3 + 512, 446);
          PacketBuffer.field_j.draw(var3, WeightedCacheEntry.field_n);
          PacketBuffer.field_j.draw(128 + var3, WeightedCacheEntry.field_n);
          PacketBuffer.field_j.draw(var3 + 256, WeightedCacheEntry.field_n);
          PacketBuffer.field_j.draw(384 + var3, WeightedCacheEntry.field_n);
          var4 = SoundCache.field_a / 8 % 8;
          var5_int = 0;
          do {
            if (640 <= var5_int) {
              SoftwareRasterizer.resetClip();
              BufferedSocket.field_o.draw(-BufferedSocket.field_o.field_s + 640, 0);
              BufferedSocket.field_o.drawFlippedHorizontal(0, 0);
              SoftwareRasterizer.setClip(var3, 0, var3 + 512, 446);
              break;
            }
            var4 = (3 + var4) % 8;
            AchievementStatusRequest.field_h[var4].drawRotatedSprite(var5_int, 0, -741572379, var5_int % 20 + 128, 414);
            var5_int += 32;
          } while (var9 == 0);
          var5_int = 0;
          do {
            if (!(PlayfieldPlatforms.field_b > var5_int)) {
              var5_int = 0;
              break;
            }
            PlayfieldPlatforms.field_c[var5_int].drawPlatform(1, var3);
            var5_int++;
          } while (var9 == 0);
          scanLoop1: while (true) {
            if (LoginFormResources.field_b > var5_int) {
              LeaderboardSubmission.field_n[var5_int].drawSlimeAndPlayerHud(var5_int, false, var3);
              var5_int++;
              if (var9 == 0) {
                continue;
              }
            } else {
              if (MusicPatchPcmStream.field_o == null) {
                break scanLoop1;
              }
              LeaderboardSubmission.field_n[0].field_n = 3;
              LeaderboardSubmission.field_n[1].field_n = 3;
            }
            LeaderboardSubmission.field_n[2].field_n = 3;
            break;
          }
          if (null != MusicPatchPcmStream.field_o &&
            MusicPatchPcmStream.field_o.field_d) {
            LoginFormResources.field_b = 3;
          }
          regionExit2: {
            boolean decompiledFrameCompleted0 = true;
            boolean decompiledFrameCompleted1 = true;
            SoftwareRasterizer.resetClip();
            if (PcmResampler.field_g) {
              if (LoginFormResources.field_b == 1 &&
                LeaderboardSubmission.field_n[0].field_n > 1) {
                LeaderboardSubmission.field_n[0].field_n = 1;
              }
              boolean decompiledFrameCompleted2 = true;
              if (LoginFormResources.field_b > 0) {
                var5_int = 1;
                while (!(LeaderboardSubmission.field_n[0].field_n <= var5_int)) {
                  Platform.field_a[0].drawRotatedSprite(8 * (var5_int * 2 - LeaderboardSubmission.field_n[0].field_n) + var3 / 2, 0, param0 - 741572383, 32, var3 / 2 + 16);
                  var5_int++;
                  if (var9 != 0) {
                    decompiledFrameCompleted2 = false;
                    break;
                  }
                }
              }
              if ((decompiledFrameCompleted2) &&
                (LoginFormResources.field_b > 1)) {
                var5_int = 1;
                while (!(var5_int >= LeaderboardSubmission.field_n[1].field_n)) {
                  Platform.field_a[1].drawRotatedSprite(640 - var3 / 2 + (-LeaderboardSubmission.field_n[1].field_n + 2 * var5_int) * 8, 0, -741572379, 32, var3 / 2 + 16);
                  var5_int++;
                  if (var9 != 0) {
                    decompiledFrameCompleted1 = false;
                    break;
                  }
                }
              }
              if ((decompiledFrameCompleted1) &&
                (2 < LoginFormResources.field_b)) {
                var5_int = 1;
                while (!(LeaderboardSubmission.field_n[2].field_n <= var5_int)) {
                  Platform.field_a[2].drawRotatedSprite(8 * (var5_int * 2 - LeaderboardSubmission.field_n[2].field_n) + var3 / 2, 0, -741572379, 32, 16 + var3 / 2 + 240);
                  var5_int++;
                  if (var9 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                }
              }
            }
            if ((decompiledFrameCompleted0) && (LeaderboardSubmission.field_n[0].field_n > 0 &&
              LeaderboardSubmission.field_n[1].field_n > 0 &&
              LeaderboardSubmission.field_n[2].field_n > 0)) {
              break regionExit2;
            }
            if (-1 == LogoMesh.field_q) {
              var5_int = -1;
              if (LeaderboardSubmission.field_n[0].field_n > 0) {
                var5_int = 0;
              }
              if (LoginFormResources.field_b > 1) {
                if (LeaderboardSubmission.field_n[1].field_n > 0 &&
                  var5_int == -1) {
                  var5_int = 1;
                }
                if (LeaderboardSubmission.field_n[1].field_n > 0 &&
                  var5_int != 1) {
                  var5_int = -1;
                }
              }
              if (LoginFormResources.field_b > 2) {
                if (LeaderboardSubmission.field_n[2].field_n > 0 &&
                  var5_int == -1) {
                  var5_int = 2;
                }
                if (LeaderboardSubmission.field_n[2].field_n > 0 &&
                  var5_int != 2) {
                  var5_int = -1;
                }
              }
              if (var5_int != -1) {
                PanelSpriteFactory.field_e = 1;
                LogoMesh.field_q = var5_int;
              }
              if (3 == LoginFormResources.field_b &&
                LeaderboardSubmission.field_n[0].field_n <= 0 &&
                LeaderboardSubmission.field_n[1].field_n <= 0 &&
                LeaderboardSubmission.field_n[2].field_n <= 0) {
                PanelSpriteFactory.field_e = 1;
                LogoMesh.field_q = 3;
              }
              if (2 == LoginFormResources.field_b &&
                LeaderboardSubmission.field_n[0].field_n <= 0 &&
                LeaderboardSubmission.field_n[1].field_n <= 0) {
                LogoMesh.field_q = 3;
                PanelSpriteFactory.field_e = 1;
              }
              if (LoginFormResources.field_b == 1 &&
                0 >= LeaderboardSubmission.field_n[0].field_n) {
                PanelSpriteFactory.field_e = 1;
                LogoMesh.field_q = 4;
                if (SlimeCollisionSupport.field_a[0] / 2 > ClientClock.field_c) {
                  LogoMesh.field_q = 6;
                }
                if (SlimeCollisionSupport.field_a[0] < ClientClock.field_c) {
                  LogoMesh.field_q = 5;
                }
              }
              if (var9 == 0) {
                break regionExit2;
              }
            }
            if (PanelSpriteFactory.field_e > 255) {
              if (4 == LogoMesh.field_q ||
                5 == LogoMesh.field_q ||
                6 == LogoMesh.field_q) {
                QuickChatCommandType.field_b = null;
                this.prepareSinglePlayerScoreSubmission(false, ClientClock.field_c);
              }
              LogoMesh.field_q = -1;
              var5_int = 0;
              scanLoop3: while (true) {
                if (3 > var5_int) {
                  LeaderboardSubmission.field_n[var5_int].resetSlime(true);
                  var5_int++;
                  if (var9 == 0) {
                    continue;
                  }
                } else {
                  if (!PcmResampler.field_g) {
                    break scanLoop3;
                  }
                  PcmResampler.field_g = false;
                }
                if (null != MusicPatchPcmStream.field_o) {
                  MusicPatchPcmStream.field_o.field_b = true;
                  if (var9 != 0) {
                    MusicPatchPcmStream.field_o = new BouncedownMenu();
                  }
                } else {
                  MusicPatchPcmStream.field_o = new BouncedownMenu();
                }
                if (LoginFormResources.field_b == 1) {
                  if (PostLoginMessageDialog.field_a <= 0) {
                    MusicPatchPcmStream.field_o.field_n = 11;
                    MusicPatchPcmStream.field_o.field_e = true;
                    if (var9 != 0) {
                      MusicPatchPcmStream.field_o.field_l = true;
                    }
                  } else {
                    MusicPatchPcmStream.field_o.field_l = true;
                  }
                }
                if (MouseInputHandler.field_a) {
                  var5 = LoginCredentialsFactory.field_d;
                  synchronized (var5) {
                    AchievementStatusRequest.field_l.playTrack(AccountCreationResultPanel.field_mb, true, param0 ^ 98);
                    LoginCredentialsFactory.field_d.flushAndMarkDrainCheck();
                  }
                }
                break;
              }
              LoginFormResources.field_b = 3;
              StartupLogoRenderer.field_c = 1.0;
            }
          }
          if (-1 != LogoMesh.field_q &&
            PcmResampler.field_g) {
            SoftwareRasterizer.fillRectangleAlpha(64, 0, 512, 480, 0, 64);
            if (LogoMesh.field_q == 0 ||
              LogoMesh.field_q == 1 ||
              LogoMesh.field_q == 2) {
              var5_int = PanelSpriteFactory.field_e / 5 % 5 + LogoMesh.field_q * 6;
              LeaderboardQueries.field_a[var5_int].drawRotatedSprite(320, 0, -741572379, 128, 240);
            }
            if (LogoMesh.field_q == 3) {
              var5_int = PanelSpriteFactory.field_e / 20 % 8;
              LoginScreenData.field_b[var5_int].drawRotatedSprite(320, 0, -741572379, 128, 240);
            }
            if (LogoMesh.field_q == 4) {
              TaggedServerDataRequest.field_n.drawRotatedSprite(320, 0, -741572379, 128, 240);
            }
            if (LogoMesh.field_q == 5) {
              var5_int = PanelSpriteFactory.field_e / 5 % 5;
              LobbyReconnectController.field_d[var5_int].drawRotatedSprite(320, 0, -741572379, 128, 240);
            }
            if (6 == LogoMesh.field_q) {
              LoginMethodPreference.field_b.drawRotatedSprite(320, 0, -741572379, 128, 240);
            }
          }
          boolean decompiledFrameRemainder1 = true;
          if ((PcmResampler.field_g) &&
            (decompiledFrameRemainder1 = (null != MusicPatchPcmStream.field_o)) &&
            (decompiledFrameRemainder1 = (MusicPatch.field_j == -1))) {
            MusicPatchPcmStream.field_o.drawMenu(23417);
            decompiledFrameRemainder1 = (var9 != 0);
          }
          if (decompiledFrameRemainder1) {
            SoftwareRasterizer.fillRectangleAlpha(var3, 0, 512, 480, 0, 112);
            if (HighscoresMenuState.field_c == 1) {
            }
            if (3 != HighscoresMenuState.field_c) {
            }
            if (HighscoresMenuState.field_c == 2) {
            }
            SoftwareRasterizer.resetClip();
            if (null != MusicPatchPcmStream.field_o &&
              MusicPatch.field_j == -1) {
              MusicPatchPcmStream.field_o.drawMenu(23417);
            }
          }
          if (LoginFormResources.field_b == 1 ||
            !PcmResampler.field_g) {
            if (LeaderboardSubmission.field_n[0].field_n > 1) {
              LeaderboardSubmission.field_n[0].field_n = 1;
            }
            if (PcmResampler.field_g) {
              var5_int = WeightedObjectCache.field_f.stringWidth(TextHotspotBounds.field_j + "100000");
              SoftwareRasterizer.fillRectangle(-4 - var5_int / 2 + 322, 451, 8 + (var5_int - 4), 26, 0);
              LoginNameValue.drawNineSlice(30, 449, LoginFlowState.field_d, (byte) -100, var5_int + 8, -(var5_int / 2) + 316);
              var6_int = WeightedObjectCache.field_f.stringWidth(TextHotspotBounds.field_j + ClientClock.field_c);
              var7 = WeightedObjectCache.field_f.stringWidth(TextHotspotBounds.field_j);
              WeightedObjectCache.field_f.drawString(TextHotspotBounds.field_j, 320 - var6_int / 2, 471, 16777215, -1);
              WeightedObjectCache.field_f.drawString(Integer.toString(ClientClock.field_c), var7 + (320 - var6_int / 2), 473, 16777215, -1);
            }
          }
          var5_ref = (AchievementPopup) (LoginPanel.field_F.beginForward((byte) -48));
          if (var5_ref != null) {
            var7Lifetime1 = this.field_H;
            if (var7Lifetime1 < 80) {
              var6_intLifetime1 = var7Lifetime1 / 2 - 32;
              if (var9 != 0) {
                if (var7Lifetime1 >= 230) {
                  var6_intLifetime1 = 123 - var7Lifetime1 / 2;
                  var6_intLifetime1 = 8;
                } else {
                  var6_intLifetime1 = 8;
                }
              }
            } else {
              if (var7Lifetime1 >= 230) {
                var6_intLifetime1 = 123 - var7Lifetime1 / 2;
                if (var9 != 0) {
                  var6_intLifetime1 = 8;
                }
              } else {
                var6_intLifetime1 = 8;
              }
            }
            SoftwareRasterizer.drawRectangleOutline(4, var6_intLifetime1 - 4, 56 + WeightedObjectCache.field_f.stringWidth(EmailValidationError.field_b[var5_ref.field_h]), 40, 0);
            SoftwareRasterizer.drawRectangleOutline(5, var6_intLifetime1 - 3, WeightedObjectCache.field_f.stringWidth(EmailValidationError.field_b[var5_ref.field_h]) + 54, 38, 16741888);
            SoftwareRasterizer.drawRectangleOutline(6, var6_intLifetime1 - 2, 52 + WeightedObjectCache.field_f.stringWidth(EmailValidationError.field_b[var5_ref.field_h]), 36, 0);
            DualLinkNode.field_h[var5_ref.field_h].drawScaled(8, var6_intLifetime1, 32, 32);
            WeightedObjectCache.field_f.drawString(EmailValidationError.field_b[var5_ref.field_h], 47, var6_intLifetime1 + WeightedObjectCache.field_f.field_s, 0, 0);
            WeightedObjectCache.field_f.drawString(EmailValidationError.field_b[var5_ref.field_h], 48, WeightedObjectCache.field_f.field_s + (-1 + var6_intLifetime1), 0, 0);
            WeightedObjectCache.field_f.drawString(EmailValidationError.field_b[var5_ref.field_h], 48, WeightedObjectCache.field_f.field_s + var6_intLifetime1, 16746496, -1);
          }
          boolean decompiledFrameRemainder0 = true;
          if (-1 != MusicPatch.field_j) {
            if (MusicPatch.field_j == 2 ||
              MusicPatch.field_j == 3) {
              if (SpriteButtonStyle.isOfflineMode(767564065)) {
                if (MusicPatch.field_j == 3) {
                  MusicPatch.field_j = -1;
                  decompiledFrameRemainder0 = (var9 != 0);
                }
                if (decompiledFrameRemainder0) {
                  this.field_K = 0;
                  MusicPatch.field_j = 0;
                  decompiledFrameRemainder0 = (var9 != 0);
                }
              }
              if (decompiledFrameRemainder0) {
                TextLineMetrics.field_d = NetworkArchiveRequest.enqueueNumberedGameServiceRequest(-77, 4);
                MusicPatch.field_j = -1;
                this.prepareSinglePlayerScoreSubmission(false, ClientClock.field_c);
                decompiledFrameRemainder0 = (var9 != 0);
              }
            }
            if ((decompiledFrameRemainder0) &&
              (MusicPatch.field_j == 0)) {
              var6 = ResourceArchive.field_e;
              var7Lifetime2 = 200 + var6.field_s;
              var8 = var6.field_F + var6.field_x + 4;
              SoftwareRasterizer.fillRectangle(112, 190, 416, 64 + 5 * var8 + 20, 0);
              LoginNameValue.drawNineSlice(84 + (5 * var8 + 6), 187, LoginFlowState.field_d, (byte) -94, 422, 109);
              var6.drawCentred(TextFieldStyle.field_q, 320, var7Lifetime2, 16777088, -1);
              stackIn_320_0 = var6;
              stackIn_320_1 = param0 ^ 0;
              stackIn_320_2 = false;
              stackIn_321_3 = (PostLoginMessageDialog.field_a != 0);
              stackIn_325_4 = (ClientClock.field_c != 0);
              ((BinaryBitmapFont) (Object) stackIn_320_0).drawCentred(LeaderboardSubmission.getPlayerCombinationLabel(stackIn_320_1, stackIn_320_2, stackIn_321_3, stackIn_325_4), 320, var7Lifetime2 + var8, 16777088, -1);
              stackIn_328_0 = this;
              stackIn_328_1 = EmailLoginCredentials.field_c;
              stackIn_328_2 = this.field_L;
              stackIn_328_3 = 320;
              stackIn_329_4 = (DisplayNameSelectionFlow.field_b == 0);
              discarded$0 = this.drawMenuOption(stackIn_328_1, stackIn_328_2, stackIn_328_3, stackIn_329_4, var7Lifetime2 + var8 * 3, (byte) 93, 13535232);
              stackIn_332_0 = var6;
              stackIn_332_1 = 59;
              stackIn_332_2 = false;
              stackIn_333_3 = (PostLoginMessageDialog.field_a != 0);
              stackIn_337_4 = (0 != ClientClock.field_c);
              ((BinaryBitmapFont) (Object) stackIn_332_0).drawCentred(AchievementStatusRequest.getAlternativeButtonPromptPrefixWithIntGuard(stackIn_332_1, stackIn_332_2, stackIn_333_3, stackIn_337_4), 320, 32 + (var7Lifetime2 + 3 * var8), 16777088, -1);
              stackIn_340_0 = this;
              stackIn_340_1 = ProgressDialog.field_T;
              stackIn_340_2 = this.field_L;
              stackIn_340_3 = 320;
              stackIn_341_4 = (DisplayNameSelectionFlow.field_b == 1);
              discarded$1 = this.drawMenuOption(stackIn_340_1, stackIn_340_2, stackIn_340_3, stackIn_341_4, var8 / 2 + var7Lifetime2 + var8 * 4 + 32, (byte) 93, 13535232);
              stackIn_344_0 = var6;
              stackIn_345_1 = (ClientClock.field_c != 0);
              stackIn_349_2 = (PostLoginMessageDialog.field_a != 0);
              ((BinaryBitmapFont) (Object) stackIn_344_0).drawCentred(ClientStartupResources.getDiscardConfirmationText(stackIn_345_1, stackIn_349_2, 4, false), 320, 64 + (var8 * 4 + var7Lifetime2), 16777088, -1);
            }
          }
          boolean decompiledSharedTail0 = !(RichTextWidget.isLeaderboardMenuOpen((byte) 119));
          if (!decompiledSharedTail0) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
            SoftwareRasterizer.fillRectangle(-7 - SoftwareMeshFaceRenderer.getOverlayWidth(24777) / 2 + 320, 240 - (NameSuggestionsPanel.getMenuStackHeight(-21065) / 2 + 8), 14 + SoftwareMeshFaceRenderer.getOverlayWidth(24777), 16 + NameSuggestionsPanel.getMenuStackHeight(-21065), 0);
            PacketBuffer.setMenuOverlayFrame(LoginFlowState.field_d, 12, 12, (byte) -126);
            decompiledSharedTail0 = (var9 != 0);
          }
          if ((decompiledSharedTail0) &&
            (ArchiveIndex.scheduleRetryForInterruptedSession(false))) {
            stackIn_362_0 = 125;
            stackIn_363_1 = (null != DialWidgetRenderer.field_f);
            AsyncAssetDownload.drawMenuOverlay(stackIn_362_0, stackIn_363_1);
          }
          LayeredButtonRenderer.paintRasterToCanvas((java.awt.Canvas) (var2), 0, 0, -25971);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2_ref), "Bounce.U(" + param0 + ')');
        }
    }

    public Bounce() {
        this.field_K = 0;
        this.field_H = 0;
    }

    static {
        field_G = new RgbSprite(270, 70);
        field_A = new String[]{"INSTRUCTIONS", "Stay alive for as long as possible by avoiding the ceiling above and the furnace below.", "Press the escape key to leave the game.", "The movement keys are shown at the sides of the screen.", "Normal Platform", "Bouncy Platform", "Pushes you into the air. The height you bounce depends on your size.", "Cloudy Platform", "Vanishes from under you unless you are small.", "Moving Platform", "Rolls you in the direction shown.", "Growth Platform", "Makes you expand letting you squish other players, <br>but you move slower.", "Shrinking Platform", "Shrinks you letting you slide faster.", "Spikey Platform", "Gives you horns to attack with.", "Watch out for Spike the spike!", "<gt> ", "", "", " Volume ", "", "ACHIEVEMENTS", "New Achievements this game", "Achievements for all time"};
        field_F = 0;
    }

    private static int compareDoublesNaNResultNegative(double left, double right) {
        return left > right ? 1 : (left == right ? 0 : -1);
    }
}
