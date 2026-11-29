/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class Confined extends NetworkGameClient {
    static StartupLogoMesh[] field_K;
    static int field_I;
    static int field_D;
    static String field_G;
    static int field_F;
    static int field_E;
    static boolean field_L;
    public static boolean field_J;

    final void clearClientResources(int param0) {
        RuntimeException runtimeException = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_J ? 1 : 0;
        try {
          Confined.clearStaticReferences(3000);
          KeyboardInput.clearKeyboardListenerStatics((byte) -108);
          PacketAndLoadingSupport.clearStaticReferences((byte) -92);
          MouseInput.clearStaticReferences(param0 ^ 4891);
          ResourceArchive.clearStaticReferences((byte) -63);
          DialogFrameAndHudResources.clearStaticReferences(-89);
          ProgressAndSpriteArchiveSupport.clearUiActionReference(7526);
          NetworkGameClient.clearAppletSharedReferences((byte) 82);
          ClientException.clearArchiveAndDialogStatics(3);
          GameAppletShell.clearAppletShellStatics(32575);
          AsyncUrlDownload.clearStaticReferences(param0 - 13733);
          MouseWheelInput.clearMouseWheelInputStatics((byte) 81);
          SoftwareRasterizer.clearStaticReferences();
          ArchiveNameHashAndStartupState.resetStaticState((byte) -121);
          PacketBuffer.clearBufferStatics(param0 - 196);
          ClientTimeAndListSupport.clearStaticReferences((byte) 28);
          ProgressPromptAndTextSupport.clearPromptAndTextStatics(-172274096);
          ScaledSpriteFrameFactory.clearEffectFrameSupportStatics(-12435);
          OverlayStateSupport.clearOverlaySupportStatics((byte) -54);
          BitMathAndGameText.clearStaticReferences(11645);
          ArchiveStartupSupport.clearStaticReferences((byte) -87);
          AccountNameAndChatSupport.clearStaticReferences((byte) -99);
          ShieldSirenAndHelpText.clearStaticReferences(-10619);
          ArchiveLoadingStateAndAssets.clearStaticReferences((byte) 46);
          IncomingChatMessage.clearStaticReferences(-113);
          TextEncodingAndHelpArt.clearStaticReferences(27616);
          MenuHitAndAudioSupport.resetStaticState((byte) -117);
          CollisionAndPreferenceSupport.resetStaticState((byte) 90);
          FrameTimer.clearStaticReferences((byte) 1);
          AwtRasterBuffer.clearStaticReferences((byte) -90);
          ArchiveLoadingProgress.clearStaticReferences((byte) -120);
          GameCanvas.clearStaticReferences((byte) -86);
          ViewportSizingController.clearStaticReferences((byte) 12);
          GameMenuDialog.clearStaticReferences(320);
          CachedTextureProvider.clearStaticReferences(0);
          AudioOutput.clearStaticReferences();
          TrackerModule.clearStaticReferences((byte) -111);
          TrackerPlayback.clearStaticReferences();
          GameSession.clearGameSessionGlobals(0);
          PrimaryNodeDeque.clearStaticReferences(103);
          AnimatedStoryPanel.clearStaticReferences((byte) 80);
          SkeletalAnimationFrameSet.resetStaticState((byte) 109);
          TunnelEntity.clearDeclaredStaticReferences((byte) 45);
          EnemyFighter.clearDeclaredStaticReferences(-122);
          MovingTunnelEntity.clearStaticReferences(2);
          DualLinkNode.clearGlyphAndAccountStatics(9898);
          IntrusiveNode.clearLinkedNodeStatics(14);
          DynamicLight.clearStaticReferences(false);
          ExplosionEffect.resetStaticState(0);
          MeshData.clearStaticReferences();
          TunnelCamera.clearTunnelCameraGlobals(78);
          SoftwareModelMesh.clearStaticReferences();
          Quaternion.clearRotationSupportStatics(-12961);
          ProjectileRay.clearStaticReferences((byte) 100);
          LightningArc.clearStaticReferences(true);
          HomingProjectile.clearDeclaredStaticReferences(-126);
          ExpandingPulseProjectile.clearDistortionEffectStatics(109);
          AcceleratingProjectile.resetStaticState((byte) -128);
          DampedProjectile.clearProjectileStatics((byte) -28);
          PowerUpPickup.clearStaticReferences(false);
          ShockwaveBlast.clearTunnelEntityStatics(1072);
          ClusterMissileShell.clearDeclaredStaticReferences(-27552);
          PlayerShip.clearPlayerShipGlobals(-1);
          WingPod.clearDeclaredStaticReferences(0);
          EntityShieldEffects.clearStaticReferences((byte) -93);
          EntityMotionSnapshot.clearStaticReferences(58);
          SpatialSoundSource.clearStaticReferences(14714);
          RockObstacle.clearStaticReferences((byte) -118);
          SpriteGeometry.clearStaticReferences(-1444);
          TriangleRasterizer.clearStaticReferences();
          PolygonScanlineRasterizer.clearStaticReferences();
          BossShip.clearBossAndArchiveStatics(0);
          TunnelMesh.clearTunnelMeshGlobals((byte) 83);
          DequeCursor.resetStaticState(8);
          ParticleCloud.clearStaticReferences(-16420);
          EndgameTunnelEffect.clearEndgameEffectStatics(param0 - 191);
          StageDirector.clearStaticReferences(14293);
          SecondaryNodeDeque.clearSecondaryDequeStatics(param0 - 17957);
          BitmapFont.clearStaticReferences();
          IndexedSpriteState.clearStaticReferences(0);
          DialogFrameAndTextSupport.clearDialogFrameStatics(false);
          PcmOutputWorker.clearStaticReferences(param0 - 135);
          CameraSpaceTriangleRasterizer.clearStaticReferences();
          HudAndOverlayLayoutResources.clearStaticReferences((byte) -56);
          AccountMessagesAndResultFactory.clearStaticReferences(101);
          ArchiveNetworkClient.clearArchiveTransportStatics((byte) -88);
          DiskCacheWorker.clearStaticReferences((byte) -119);
          ArchiveSourceManager.clearStaticReferences((byte) -35);
          BufferedRandomAccessFile.clearStaticReferences(param0 ^ -172);
          BufferedSocket.clearStaticReferences(116);
          PacketAndAccountNameSupport.clearStaticReferences((byte) 116);
          NineSliceAndAchievementSupport.clearFrameAndAchievementStatics(0);
          AccountDiagnosticsAndInterfaceResources.clearDiagnosticsAndInterfaceStatics((byte) 110);
          AccountCreationResultPanel.clearStaticReferences((byte) -39);
          ProgressDialog.clearChatCountsAndSharedText((byte) -87);
          StandardContentDialog.discardDeclaredStaticReferences(111);
          ProgressMessageDialog.clearArchiveIndexLoaderReference(false);
          AccountRegistrationPanel.clearAccountCreationStatics(-14508);
          GuestPlayConfirmationForm.resetStaticState((byte) 126);
          LoginPanel.releaseDeclaredStaticReferences(param0 - 191);
          DisplayNameSelectionPanel.clearStaticReferences(false);
          AccountTextValue.clearStaticReferences((byte) 127);
          UiTheme.clearStaticReferences((byte) 110);
          AccountNameDecodingSupport.clearAccountNameStatics(true);
          SkeletalAnimationRig.clearAnimationRigStatics(-94);
          CanvasRasterBufferFactory.clearStaticReferences(param0 ^ -14138);
          FaceNormal.clearStaticReferences((byte) 75);
          VertexNormalAccumulator.clearStaticReferences(-32313);
          ConcussionMissile.clearDeclaredStaticReferences(param0 + 64);
          HomingMissile.clearDeclaredStaticReferences(15);
          ClusterMissile.clearStaticReferences(true);
          NuclearMissile.clearMissileSharedResources(-11008);
          BasicMine.clearStaticReferences((byte) -91);
          ClusterMine.clearDeclaredStaticReferences(-127);
          SkeletalAnimationFrame.clearStaticReferences();
          ArchiveIndex.clearEnemyLaserAudioReference((byte) -21);
          GzipDecompressor.clearStaticReferences(-121);
          ArchiveProvider.clearStaticReferences(15866);
          CombatAndConnectionResources.clearStaticReferences((byte) 39);
          PlayerEnergyBolt.releaseDeclaredStaticReferences(119);
          EnemyEnergyBolt.clearStaticReferences(true);
          ChargeCannonProjectile.releaseDeclaredStaticReferences(param0 ^ -30194);
          WidgetStyleNode.clearDeclaredStaticReferences(param0 - 152);
          GameMenuOption.clearStaticReferences(true);
          MenuSelectionInput.clearStaticReferences((byte) 46);
          AccountNameAndFrameSupport.clearMenuAndTooltipStatics(0);
          SynthesizerVoice.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SoundCache.clearStaticReferences(27244);
          CursorNodeHashTable.clearStaticReferences(false);
          NineSliceFrame.clearStaticReferences((byte) 102);
          BitLengthAndHudAssets.clearStaticReferences((byte) 19);
          CipherPacketBuffer.clearStaticReferences(-1);
          ArchiveAndAccountStartup.clearStaticReferences(param0 ^ 198);
          AchievementUnlockEvent.clearStaticReferences(-22861);
          AnimationLoadingAndConnectionState.clearStaticReferences(param0 - 120);
          CanvasAndOverlaySupport.clearStaticReferences(false);
          TextAndHitTestSupport.clearStaticReferences((byte) -115);
          KeyboardIdleAndMenuResources.clearStaticReferences(0);
          LoginPacketMethod.resetStaticState(false);
          LoginCredentials.clearStaticReferences((byte) -64);
          BrowserRedirectPacketReader.clearStaticReferences(param0 - 16993);
          StartupAssetAndAccountSupport.clearStartupAssetStatics(false);
          InterfaceTextAndLoadingSupport.clearSharedInterfaceSprite(-8854);
          TunnelStarfield.resetStaticState(-126);
          RaisedMenuButtonResources.clearStaticReferences(0);
          SocketArchiveNetworkClient.clearStaticReferences((byte) 104);
          NetworkArchiveRequest.clearStaticReferences(false);
          SectorCacheStore.clearValidationFactoryReferences(param0 ^ 128);
          DiskArchiveRequest.clearStaticReferences((byte) 81);
          CachedArchiveSource.clearDeclaredStaticReferences(-125);
          BoundedRandomAccessFile.clearStaticReferences(param0 - 191);
          AccountAndLogoSupport.clearStaticReferences(false);
          ArchiveRequest.clearStaticReferences(-114);
          IsaacRandom.resetStaticState(-1);
          IntHashTable.clearStaticReferences(false);
          ByteStorage.clearStaticReferences(param0 ^ param0);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(79);
          GameEffectAndFrameSupport.clearStaticReferences((byte) -38);
          FullscreenStatusDialog.clearStaticReferences((byte) 122);
          PendingAccountFormState.clearStaticReferences(param0 ^ -193);
          DefaultTextWidgetRenderer.clearTextRendererStatics(param0 - 193);
          AccountDialogState.clearStaticReferences(false);
          MeshMaterial.clearStaticReferences((byte) 105);
          StartupLogoMesh.clearStaticReferences(param0 - 192);
          AudioAndDisplayResourceSupport.clearStaticReferences(-30357);
          GameAudioAndConnectionNotice.clearStaticReferences((byte) 26);
          ArchiveTimeoutAndEffectSupport.clearStaticReferences(-20562);
          ServerResponseHandlers.clearStaticReferences((byte) -81);
          AccountReconnectAndClientResources.clearStaticReferences(123);
          WidgetStyleProperties.clearStaticReferences(true);
          SecondaryNodeHashTable.clearStaticReferences((byte) 70);
          DelegatingCanvas.clearStaticReferences(-75);
          InputAndContactSupport.clearContactSupportStatics(false);
          ReflectionCheckRequest.clearStaticReferences(false);
          ByteArrayPoolSupport.clearStaticReferences((byte) 101);
          ProjectedSpriteSupport.clearStaticReferences((byte) -90);
          CheckboxRenderer.clearCheckboxRendererStatics(-110);
          StatefulWidgetStyle.clearStaticReferences(109);
          DialWidgetRenderer.clearStaticReferences(1);
          SliderRenderer.clearSliderRendererStatics(param0 ^ -30147);
          TextLayout.clearStaticReferences(-30048);
          UiWidget.clearStaticReferences(296);
          InteractiveWidget.clearStaticReferences((byte) 17);
          SingleChildWidgetContainer.clearStaticReferences(true);
          ResizableModalDialog.clearDeclaredStaticReferences((byte) -117);
          ModalDialog.releaseDeclaredStaticReferences(-1);
          DequeWidgetContainer.clearDeclaredStaticReferences(52);
          ShipGlowAndMeshSupport.clearStaticReferences((byte) -122);
          AnimationArchiveAndDialogResources.clearStaticReferences((byte) 123);
          QuickChatPhraseDefinition.clearDeclaredStaticReferences(122);
          CanvasHostSupport.clearStaticReferences((byte) -48);
          QuickChatPhraseArchive.clearStaticReferences(-108);
          WeightedObjectCache.clearStaticReferences(param0 - 182);
          StartupLogoAndDisplayOptions.clearStaticReferences((byte) 99);
          HuffmanDecoder.clearStaticReferences(true);
          RankingAndClientResources.resetStaticState((byte) 58);
          StartupAndHudText.clearStaticReferences(param0 ^ -234);
          SocketConnector.clearStaticReferences((byte) 122);
          ProxyAuthenticationRequiredException.resetStaticState((byte) -95);
          NanoFrameTimer.clearStaticReferences(-93);
          ImageProducerRasterBuffer.clearStaticReferences(-45);
          NumericTextAndOverlayState.clearStaticReferences(-14578);
          DisplayMode.clearStaticReferences((byte) 123);
          ProjectedBeam.clearStaticReferences(12259);
          BeamSoundSource.clearSpriteLoaderStatics(3981);
          AccountAndHighscoreSubmission.clearStaticReferences(107);
          AccountConnectionState.clearStaticReferences(false);
          WhirlpoolHasher.clearStaticReferences((byte) -122);
          LabeledWidgetContainer.clearDeclaredStaticReferences(param0 ^ 179);
          ValidatedTextField.clearDeclaredStaticReferences(-9466);
          EditableTextField.clearStaticReferences(false);
          ContentTransitionDialog.releaseDeclaredStaticReferences((byte) 70);
          StripedProgressWidget.clearStaticReferences((byte) -20);
          NameSuggestionsPanel.releaseDeclaredStaticReferences(-125);
          RichTextWidget.clearDeclaredStaticReferences((byte) -127);
          ValidationStatusIcon.clearDeclaredStaticReferences((byte) -94);
          ValidationStatusWidget.clearDeclaredStaticReferences(8692);
          CheckboxWidget.clearCheckboxStatics(91);
          TextFieldValidator.clearClientRequestStatics(96);
          ClientHudAndSessionSupport.clearStaticReferences(0);
          RegistrationAgreementPane.clearStaticReferences((byte) -81);
          RadialSelectorWidget.clearStaticReferences(true);
          SliderWidget.clearDeclaredStaticReferences((byte) -93);
          SoundFilter.clearStaticReferences();
          AccountFormAndClientSupport.clearStaticReferences(false);
          DirectByteStorage.clearDeclaredStaticReferences(-6348);
          RichTextLayout.clearAppletStyleReference((byte) 87);
          GrowableIntArray.clearStaticReferences(false);
          DraggableWidgetContainer.clearDeclaredStaticReferences(44);
          DropTargetWidgetContainer.clearStaticReferences((byte) 92);
          QuickChatParameterType.clearStaticReferences(64);
          IntrusiveNodeHashTable.clearStaticReferences(param0 - 245);
          IntrusiveDeque.clearStaticReferences((byte) 108);
          WeightedCacheEntry.clearStaticReferences(30661);
          StrongCacheEntry.resetStaticState(20);
          ProxySocketConnector.clearStaticReferences(param0 ^ -211);
          MouseIdleAndGameOverState.clearStaticReferences(param0 - 81);
          IntrusiveNodeHashTableIterator.clearStaticReferences((byte) -91);
          SecondaryNodeDequeIterator.clearStaticReferences(-125);
          HighscoresRequest.clearStaticReferences(-1362);
          HighscoreSubmissionRequest.clearStaticReferences((byte) 113);
          HighscoreGroup.clearChatSupportStatics(11);
          AccountNameAndButtonRenderer.clearStaticReferences(param0 - 286);
          UnderlinedLinkRenderer.clearLinkRendererStatics((byte) -128);
          AccountTextFieldRenderer.clearStaticReferences((byte) 118);
          PasswordFieldRenderer.clearStaticReferences(87);
          BeveledCheckboxRenderer.clearStaticReferences((byte) -107);
          AlphaWidgetContainer.clearStaticReferences((byte) -86);
          ContactEntry.clearStaticReferences(param0 ^ 11084);
          MatchStatisticsRequest.clearMatchStatisticsStatics(true);
          ArchiveLoadStep.clearLoadStepStatisticsScratch((byte) -114);
          ProgressMarkerRequest.clearProgressRequestStatics((byte) -3);
          ProgressSubmissionRequest.clearStaticReferences(92);
          AccountRequestState.releaseStatics(-340);
          AccountServiceResult.clearStaticReferences(-116);
          EmailAvailabilityQuery.clearStaticReferences((byte) 125);
          AccountConnectionPhase.clearAccountConnectionPhaseStatics(true);
          DelayedServerPacket.clearStaticReferences(true);
          DialogMessagePane.releaseDeclaredStaticReferences(97);
          RememberedLoginMethod.clearStaticReferences((byte) 73);
          EncodedNameLoginCredentials.clearEncodedNameLoginStatics(-12875);
          AlternateNameLoginCredentials.resetStaticState(89);
          EmailLoginCredentials.clearEmailLoginStatics(false);
          IntArrayReadRequest.clearStaticReferences(-1635);
          IntRecordWriteRequest.clearStaticReferences((byte) -50);
          FullscreenNoticeType.clearAccountArtworkStatics((byte) -102);
          RasterStateSnapshot.clearStaticReferences(98);
          BytePayloadReadRequest.clearBytePayloadSupportStatics(param0 - 147);
          BytePayloadWriteRequest.clearStaticReferences(116);
          WidgetAppearance.resetStaticState(param0 - 274);
          TextLineMetrics.clearStaticReferences(-15138);
          AccountNameAvailabilityValidator.clearStaticReferences(-119);
          PasswordValidator.clearStaticReferences((byte) -11);
          EmailFormatValidator.clearStaticReferences(62);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences(param0 - 193);
          AgeValidator.clearStaticReferences(-109);
          MatchingFieldValidator.clearInputAndSubmissionStatics(127);
          ShipGlowRenderSupport.clearShipGlowStatics((byte) 112);
          TextHotspotBounds.clearStaticReferences(-11650);
          FieldValidationStatus.resetStaticState((byte) -125);
          DebouncedFieldValidator.clearStaticReferences(true);
          EmailValidationError.clearStaticReferences(param0 - 312);
          this.field_y = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "Confined.E(" + param0 + ')');
        }
        if (GameAppletShell.field_k != 0) {
          field_J = (var3 == 0);
        }
    }

    final void initializeClient(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          this.initializeFramework((byte) 19, 20, 13, 11, false, 10, 0, 14);
          AudioOutput.configureAudio(22050, true, 10);
          FullscreenStatusDialog.field_ob = AudioOutput.createOutput(AccountDialogState.field_d, (java.awt.Component) ((Object) AccountFormAndClientSupport.field_b), 0, 1024);
          DirectByteStorage.field_h = AudioOutput.createOutput(AccountDialogState.field_d, (java.awt.Component) ((Object) AccountFormAndClientSupport.field_b), 1, 22050);
          if (param0 != -3998) {
            field_F = -38;
          }
          GameAudioAndConnectionNotice.field_a = new PcmStreamMixer();
          FullscreenStatusDialog.field_ob.setRootStream(GameAudioAndConnectionNotice.field_a);
          MeshMaterial.field_d = new PcmStreamMixer();
          DirectByteStorage.field_h.setRootStream(MeshMaterial.field_d);
          TriangleRasterizer.field_n = false;
          CameraSpaceTriangleRasterizer.field_c = 10;
          this.configureOptionalPacketHandlers(true, (byte) 111, true, true, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2), "Confined.F(" + param0 + ')');
        }
    }

    final void updateClient(int param0) {
        int stackIn_11_1 = 0;
        boolean stackIn_12_2 = false;
        RuntimeException decompiledCaughtException = null;
        ProgressSubmissionRequest var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var3 = 0;
        var3 = field_J ? 1 : 0;
        try {
          HighscoresRequest.field_r = HighscoresRequest.field_r + 1;
          CanvasHostSupport.field_b = false;
          if (null != DialogFrameAndHudResources.field_d &&
            DialogFrameAndHudResources.field_d.field_f) {
            StatefulWidgetStyle.exitFullscreenCanvas(param0 ^ -5);
            HomingMissile.closeDisplayOptionsIfOpen((byte) -29);
          }
          FullscreenStatusDialog.field_ob.serviceOutput();
          DirectByteStorage.field_h.serviceOutput();
          stackIn_11_1 = 110;
          stackIn_12_2 = (DialogFrameAndHudResources.field_d != null);
          this.serviceFramework(stackIn_11_1, stackIn_12_2);
          if (DiskCacheWorker.field_d) {
            ArchiveAndAccountStartup.queueStartupResourceArchives(false);
            DiskCacheWorker.field_d = false;
          }
          boolean decompiledFrameRemainder0 = true;
          if (DequeWidgetContainer.shouldShowStartupProgress(15214)) {
            this.updateLoginFlow((byte) -109);
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (!StartupAndHudText.field_a) {
              this.loadGameAssets((byte) -95);
            }
            if (StartupAndHudText.field_a) {
              if (!DiskCacheWorker.hasInitialAccountSetupCompleted(false)) {
                StartupAssetAndAccountSupport.pollStartupProgressMarkers(0);
              }
              if (DiskCacheWorker.hasInitialAccountSetupCompleted(false)) {
                this.updateGameAndMenu(false);
              }
            }
            if (!CachedArchiveSource.isGuestSessionActive(true)) {
              do {
                var2 = (ProgressSubmissionRequest) (DebouncedFieldValidator.field_c.removeFirst(param0 ^ -2));
                if (var2 == null) {
                  if (var3 == 0) {
                    break;
                  }
                } else {
                  ProgressAndSpriteArchiveSupport.queueProgressSubmission(var2, 4, 8795);
                }
              } while (var3 == 0);
            }
            while (true) {
              if (BytePayloadReadRequest.pollIncomingGamePacket(StripedProgressWidget.field_M, -69)) {
                this.dispatchCommonPacket(112);
                if (var3 == 0) {
                  continue;
                }
              } else {
                PacketAndAccountNameSupport.flushOutgoingPackets(0, 116);
              }
              if (!AccountReconnectAndClientResources.shouldReconnectAccount(param0 + 28405)) {
                break;
              }
              var2_int = this.attemptReconnect(-215);
              if (var2_int != 0 &&
                var2_int != 1) {
                break;
              }
              EnemyShip.resendPendingHighscoreRequests(-1, 3);
              ViewportSizingController.resendPendingServiceRequests(4, -127);
              RasterStateSnapshot.resendPendingIntegerRequests(5, 118);
              break;
            }
          }
          if (param0 != -1) {
            this.renderClientFrame(-18);
          }
          if (!CanvasHostSupport.field_b &&
            HighscoresRequest.field_v != null) {
            HighscoresRequest.field_v.refreshSceneSoundState(119);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2_ref), "Confined.H(" + param0 + ')');
        }
    }

    public Confined() {
    }

    final void renderClientFrame(int param0) {
        Object stackIn_5_0 = null;
        int stackIn_9_0 = 0;
        BinaryBitmapFont stackIn_55_0 = null;
        String[] stackIn_55_1 = null;
        String stackIn_56_2 = null;
        int stackIn_67_0 = 0;
        int stackIn_71_0 = 0;
        int stackIn_75_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_83_0 = 0;
        int stackIn_98_0 = 0;
        PlayerShip stackIn_211_0 = null;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        double var12 = 0.0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        double var17_double = 0.0;
        int var17_int = 0;
        int[] var17 = null;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var18Lifetime1;
        var23 = field_J ? 1 : 0;
        try {
          if (DialogFrameAndHudResources.field_d != null) {
            stackIn_5_0 = DialogFrameAndHudResources.field_d;
          } else {
            stackIn_5_0 = AccountFormAndClientSupport.field_b;
          }
          var2 = stackIn_5_0;
          if (DialogFrameAndHudResources.field_d != null) {
            stackIn_9_0 = 1;
          } else {
            stackIn_9_0 = CanvasRasterBufferFactory.field_e ? 1 : 0;
          }
          var3 = stackIn_9_0;
          if (DequeWidgetContainer.shouldShowStartupProgress(15214)) {
            StartupScreenRenderer.drawStartupScreen(-78, (java.awt.Canvas) (var2), var3 != 0);
            return;
          }
          if (!StartupAndHudText.field_a) {
            InterfaceTextAndLoadingSupport.drawLoadingProgressToCanvas((java.awt.Canvas) (var2), 0);
            return;
          }
          if (!DiskCacheWorker.hasInitialAccountSetupCompleted(false)) {
            PacketAndLoadingSupport.setLoadingStatus(GameMenuOption.field_c, 10265, 100.0f);
            InterfaceTextAndLoadingSupport.drawLoadingProgressToCanvas((java.awt.Canvas) (var2), 0);
            return;
          }
          IntArrayReadRequest.buildNextPaletteChunk(511);
          SoftwareRasterizer.clearRaster();
          SoftwareRasterizer.field_l = 376;
          SoftwareRasterizer.resetClip();
          if (null != HighscoresRequest.field_v.field_K) {
            HighscoresRequest.field_v.field_K.drawEndgameTunnelEffect(-108);
          }
          HighscoresRequest.field_v.drawGameScene((byte) -94);
          if (ServerResponseHandlers.shouldDrawInternalView(-96)) {
            SoftwareRasterizer.drawHorizontalLineAlpha(288, 187, 16, 16777215, 64);
            SoftwareRasterizer.drawHorizontalLineAlpha(336, 187, 16, 16777215, 64);
            SoftwareRasterizer.drawHorizontalLineAlpha(288, 188, 16, 16777215, 64);
            SoftwareRasterizer.drawHorizontalLineAlpha(336, 188, 16, 16777215, 64);
            SoftwareRasterizer.drawVerticalLineAlpha(319, 164, 12, 16777215, 64);
            SoftwareRasterizer.drawVerticalLineAlpha(320, 164, 12, 16777215, 64);
            SoftwareRasterizer.drawVerticalLineAlpha(319, 200, 12, 16777215, 64);
            SoftwareRasterizer.drawVerticalLineAlpha(320, 200, 12, 16777215, 64);
          }
          CombatAndConnectionResources.drawHudMessages(-11);
          if (!HighscoresRequest.field_v.field_y &&
            null == HighscoresRequest.field_v.field_K) {
            if (!(HighscoresRequest.field_v.field_x.field_t > 0) ||
              !(HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t] > HighscoresRequest.field_v.field_B.field_D)) {
              if (((8192 & HighscoresRequest.field_v.field_J.field_q) != 0) &&
                (null == HighscoresRequest.field_v.field_Q) &&
                (!StartupLogoAndDisplayOptions.field_a) &&
                ((EnemyShip.field_rb & 32) == 0)) {
                TunnelCamera.field_I.drawCentred(ArchiveStartupSupport.field_a, 320, 40, 7381104, -1);
                if (var23 != 0) {
                  var4 = (int)(-HighscoresRequest.field_v.field_B.field_D + HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t]) + 1;
                  stackIn_55_0 = TunnelCamera.field_I;
                  stackIn_55_1 = new String[]{Integer.toString(var4), Integer.toString(HighscoresRequest.field_v.field_J.field_o)};
                  if (1 == var4) {
                    stackIn_56_2 = MovingTunnelEntity.field_P;
                  } else {
                    stackIn_56_2 = AccountRequestState.field_d;
                  }
                  ((BinaryBitmapFont) (Object) stackIn_55_0).drawCentred(CheckboxRenderer.substituteIndexedPlaceholders(stackIn_55_1, stackIn_56_2, param0 - 50023), 320, 40, 16777215, -1);
                }
              }
            } else {
              var4 = (int)(-HighscoresRequest.field_v.field_B.field_D + HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t]) + 1;
              stackIn_55_0 = TunnelCamera.field_I;
              stackIn_55_1 = new String[]{Integer.toString(var4), Integer.toString(HighscoresRequest.field_v.field_J.field_o)};
              if (1 == var4) {
                stackIn_56_2 = MovingTunnelEntity.field_P;
              } else {
                stackIn_56_2 = AccountRequestState.field_d;
              }
              ((BinaryBitmapFont) (Object) stackIn_55_0).drawCentred(CheckboxRenderer.substituteIndexedPlaceholders(stackIn_55_1, stackIn_56_2, param0 - 50023), 320, 40, 16777215, -1);
            }
          }
          if (StandardContentDialog.field_tb >= 0) {
            var4 = StandardContentDialog.field_tb;
            if (var4 >= 2800 &&
              var4 < 3000) {
              var4 = 2800;
            }
            stackIn_67_0 = (var4 < 3000) ? 0 : 3200;
            var5 = stackIn_67_0;
            stackIn_71_0 = (var4 >= 3000) ? 3000 : 2800;
            var6 = stackIn_71_0;
            stackIn_75_0 = (var4 >= 3000) ? 5760 : 13440;
            var7 = stackIn_75_0;
            stackIn_79_0 = (3000 > var4) ? 19 : 68;
            var8 = stackIn_79_0;
            stackIn_83_0 = (var4 >= 3000) ? 5 : 6;
            var9 = stackIn_83_0;
            var10 = var8 * 6 + 20;
            var11 = 12 * var9 + 92;
            var12 = Math.pow(300.0 / (double)var7, 1.0 / (double)(var6 - var5));
            var14 = (int)(Math.pow(var12, (double)(-var5 + var4)) * (double)var7 + 0.5);
            if (var6 >= var4) {
              var16 = 1024;
              var15 = 0;
            }
            if (var6 < var4 ||
              var23 != 0) {
              var17_double = (double)(-3000 + var4) * 0.015707963267948967;
              var15 = (int)(1024.5 * Math.sin(var17_double));
              var16 = (int)(1024.5 * Math.cos(var17_double));
            }
            PolygonScanlineRasterizer.resetEdges();
            var17_int = 0;
            scanLoop1: while (true) {
              if (var17_int < ClusterMissileShell.field_eb.length) {
                stackIn_98_0 = 0;
                if (var23 != 0) {
                  break scanLoop1;
                }
                var18 = stackIn_98_0;
                while (ClusterMissileShell.field_eb[var17_int].length > var18) {
                  var19 = ClusterMissileShell.field_eb[var17_int][var18] * 2 - var8;
                  var20 = (ClusterMissileShell.field_eb[var17_int][1 + var18] * 2 - var9) * 2;
                  var21 = -(var15 * var20) + var19 * var16;
                  ClusterMissileShell.field_bb[var17_int][var18] = var10 + var21 * var14 / 51200;
                  var22 = var16 * var20 + var19 * var15;
                  ClusterMissileShell.field_bb[var17_int][1 + var18] = var22 * var14 / 51200 + var11;
                  var18 += 2;
                }
                PolygonScanlineRasterizer.addPolygonEdges(ClusterMissileShell.field_bb[var17_int], 0, ClusterMissileShell.field_eb[var17_int].length);
                var17_int++;
                continue;
              }
              PolygonScanlineRasterizer.addPolygonEdges(BufferedRandomAccessFile.field_h, 0, 8);
              PolygonScanlineRasterizer.renderSpans(0);
              PolygonScanlineRasterizer.resetEdges();
              stackIn_98_0 = 0;
              break;
            }
            var17_int = stackIn_98_0;
            do {
              if (!(var17_int < ClusterMissileShell.field_eb.length)) {
                Confined.markEmptySpanPixels(0, 0, SoftwareRasterizer.field_h);
                SoftwareModelMesh.field_h = 640;
                SoftwareModelMesh.field_G = 376;
                SoftwareModelMesh.field_j = 0;
                SoftwareModelMesh.field_u = 0;
                break;
              }
              PolygonScanlineRasterizer.addPolygonEdges(ClusterMissileShell.field_bb[var17_int], 0, ClusterMissileShell.field_eb[var17_int].length);
              var17_int++;
            } while (var23 == 0);
            var17 = WhirlpoolHasher.field_e.field_z;
            WhirlpoolHasher.field_e.field_z = SoftwareRasterizer.field_h;
            var18Lifetime1 = 128;
            if (StandardContentDialog.field_tb > 2800 &&
              StandardContentDialog.field_tb < 2850) {
              var18Lifetime1 = var18Lifetime1 + (-2800 + StandardContentDialog.field_tb) * (2850 - StandardContentDialog.field_tb) * 127 / 625;
            }
            TunnelEntity.drawModelSilhouetteGlow(var18Lifetime1, 3);
            WhirlpoolHasher.field_e.field_z = var17;
          }
          if (DelayedServerPacket.field_u != null &&
            (KeyboardInput.field_f & 32) == 0) {
            WidgetAppearance.field_a.drawRightAligned(DelayedServerPacket.field_u, 632, 364, 16777215, -1);
          }
          if (StartupLogoAndDisplayOptions.field_a &&
            0 == (32 & ArchiveIndex.field_a)) {
            TunnelCamera.field_I.drawCentred(MouseIdleAndGameOverState.field_b, 320, 196, 16777215, -1);
          }
          if (ProjectedSpriteSupport.field_b >= 0 &&
            0 == (32 & ProjectedSpriteSupport.field_b)) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 376, 16711680, 32);
            TunnelCamera.field_I.drawCentred(ContactEntry.field_nb, 320, 76, 16744576, -1);
          }
          boolean decompiledFrameRemainder1 = true;
          SoftwareRasterizer.field_l = 480;
          SoftwareRasterizer.resetClip();
          if (StartupLogoMesh.field_f != null) {
            StartupLogoMesh.field_f.drawStoryPanel((byte) 121);
            decompiledFrameRemainder1 = (var23 != 0);
          }
          if (decompiledFrameRemainder1) {
            IntrusiveDeque.field_c.drawOpaque(0, 376);
            if (0 < HighscoresRequest.field_v.field_B.field_ub) {
              PrimaryNodeDeque.drawLabeledHudCount(BitLengthAndHudAssets.field_d, 8, (byte) -30, 384, 14, HighscoresRequest.field_v.field_B.field_ub);
            }
            if (HighscoresRequest.field_v.field_B.field_tb > 0) {
              PrimaryNodeDeque.drawLabeledHudCount(DropTargetWidgetContainer.field_L, 48, (byte) -30, 384, 15, HighscoresRequest.field_v.field_B.field_tb);
            }
            if (HighscoresRequest.field_v.field_B.field_zb > 0) {
              PrimaryNodeDeque.drawLabeledHudCount(HighscoresRequest.field_x, 88, (byte) -30, 384, 16, HighscoresRequest.field_v.field_B.field_zb);
            }
            if (HighscoresRequest.field_v.field_B.field_ab > 0) {
              PrimaryNodeDeque.drawLabeledHudCount(PlayerEnergyBolt.field_db, 128, (byte) -30, 384, 17, HighscoresRequest.field_v.field_B.field_ab);
            }
            if (HighscoresRequest.field_v.field_B.field_cb) {
              EditableTextField.drawLabeledHudIcon(8, EntityShieldEffects.field_k, 10, param0 ^ -55445, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_eb) {
              EditableTextField.drawLabeledHudIcon(48, UiTheme.field_r, 11, -4245, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_Sb) {
              EditableTextField.drawLabeledHudIcon(88, AccountAndHighscoreSubmission.field_b, 12, param0 - 55445, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_rb) {
              EditableTextField.drawLabeledHudIcon(128, AwtRasterBuffer.field_g, 13, -4245, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_Bb.field_b > 8) {
              ClientHudAndSessionSupport.drawHudIconCount(272, 30613, HighscoresRequest.field_v.field_B.field_Bb.field_b - 8, 4, 384);
            }
            if (0 < HighscoresRequest.field_v.field_B.field_ib) {
              ClientHudAndSessionSupport.drawHudIconCount(312, 30613, (-1 + HighscoresRequest.field_v.field_B.field_ib) / 50 + 1, 5, 384);
            }
            if (0 < HighscoresRequest.field_v.field_B.field_Gb) {
              ClientHudAndSessionSupport.drawHudIconCount(352, param0 - 20587, (-1 + HighscoresRequest.field_v.field_B.field_Gb) / 50 + 1, 6, 384);
            }
            if (HighscoresRequest.field_v.field_B.field_R > 0) {
              ClientHudAndSessionSupport.drawHudIconCount(392, 30613, 1 + (HighscoresRequest.field_v.field_B.field_R - 1) / 50, 7, 384);
            }
            if (HighscoresRequest.field_v.field_B.field_mb) {
              TextHotspotBounds.field_t[0].drawOpaque(272, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_Eb) {
              TextHotspotBounds.field_t[1].drawOpaque(312, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_U > 0) {
              ClientHudAndSessionSupport.drawHudIconCount(352, param0 ^ 49045, (-1 + HighscoresRequest.field_v.field_B.field_U) / 50 + 1, 2, 432);
            }
            if (HighscoresRequest.field_v.field_B.field_Pb > 0) {
              ClientHudAndSessionSupport.drawHudIconCount(392, 30613, (-1 + HighscoresRequest.field_v.field_B.field_Pb) / 50 + 1, 3, 432);
            }
            var4 = 0;
            var5 = 0;
            while (true) {
              boolean decompiledFrameRemainder0 = true;
              if (var5 < 5) {
                stackIn_211_0 = HighscoresRequest.field_v.field_B;
                if (var23 == 0) {
                  if (stackIn_211_0.field_Nb[var5] != null) {
                    var4++;
                  }
                  var5++;
                  continue;
                }
              } else {
                if (var4 > 0) {
                  ClientHudAndSessionSupport.drawHudIconCount(552, param0 - 20587, var4, 8, 384);
                }
                ClientHudAndSessionSupport.drawHudIconCount(592, param0 - 20587, HighscoresRequest.field_v.field_B.field_yb, 9, 384);
                var4 = -ProgressMarkerRequest.field_t[1].field_t + 544;
                ProgressMarkerRequest.field_t[1].draw(var4, 386);
                var4 = -2 + var4 - WidgetAppearance.field_a.stringWidth(IntArrayReadRequest.field_q);
                WidgetAppearance.field_a.drawString(IntArrayReadRequest.field_q, var4, 398, 16777215, -1);
                var4 = -3 + (var4 - ProgressMarkerRequest.field_t[0].field_t);
                ProgressMarkerRequest.field_t[0].draw(var4, 386);
                WidgetAppearance.field_a.drawRightAligned(CanvasAndOverlaySupport.field_c, 521, 422, 16777215, -1);
                var4 = HighscoresRequest.field_v.field_J.field_o;
                decompiledFrameRemainder0 = !(HighscoresRequest.field_v.field_x.field_t <= 0);
                if (decompiledFrameRemainder0) {
                  stackIn_211_0 = HighscoresRequest.field_v.field_B;
                }
              }
              if ((decompiledFrameRemainder0) &&
                (stackIn_211_0.field_D < HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t])) {
                var4--;
              }
              if (var4 > 0) {
                WidgetAppearance.field_a.drawRightAligned(Integer.toString(var4), 543, 422, 16777215, -1);
              }
              WidgetAppearance.field_a.drawRightAligned(DialogMessagePane.field_O, 521, 446, 16777215, -1);
              var4 = (int)(HighscoresRequest.field_v.field_l + HighscoresRequest.field_v.field_B.field_D);
              if (var4 < 0) {
                var4 = 0;
              }
              WidgetAppearance.field_a.drawRightAligned(Integer.toString(var4), 631, 446, 16777215, -1);
              WidgetAppearance.field_a.drawRightAligned(CipherPacketBuffer.field_s, 521, 470, 16777215, -1);
              WidgetAppearance.field_a.drawRightAligned(Integer.toString(HighscoresRequest.field_v.field_h), 631, 470, 16777215, -1);
              DirectByteStorage.drawHudMeterFill(0, 176, (byte) 118, HighscoresRequest.field_v.field_B.field_Bb.field_d);
              DirectByteStorage.drawHudMeterFill(1, 208, (byte) -56, HighscoresRequest.field_v.field_B.field_Hb);
              if (null == HighscoresRequest.field_v.field_Q) {
                break;
              }
              DirectByteStorage.drawHudMeterFill(2, 240, (byte) -58, HighscoresRequest.field_v.field_Q.field_fb.field_d);
              break;
            }
          }
          if (Quaternion.field_e != null) {
            Quaternion.field_e.drawMainMenu((byte) 126);
            if (AccountNameAndChatSupport.field_d != null) {
              AccountNameAndChatSupport.field_d.drawLoginRequiredDialog(4243584);
            }
            if (null != KeyboardInput.field_a) {
              KeyboardInput.field_a.drawAchievementsMenu((byte) 95);
            }
            if (null != NineSliceFrame.field_e) {
              NineSliceFrame.field_e.drawHighscoresMenu((byte) 62);
            }
            if (EmailValidationError.field_b != null) {
              EmailValidationError.field_b.drawHelpMenu((byte) -124);
            }
          }
          if (NumericTextAndOverlayState.field_b) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 256 - AnimatedStoryPanel.field_i);
          }
          boolean decompiledSharedTail0 = !(ExplosionEffect.isDisplayOptionsOpen(-58));
          if (!decompiledSharedTail0) {
            SoftwareRasterizer.darkenRectangleHalf(0, 0, 640, 480);
            SoftwareRasterizer.fillRectangleAlpha(-30 - GameSession.getDialogContentWidth(param0 ^ 43292) / 2 + 320, 240 - IntrusiveNodeHashTable.getOverlayMenuContentHeight(true) / 2 - 20, 60 + GameSession.getDialogContentWidth(24860), IntrusiveNodeHashTable.getOverlayMenuContentHeight(true) + 40, 0, 150);
            RegistrationAgreementPane.drawOverlayMenu(-1101556575);
            decompiledSharedTail0 = (var23 != 0);
          }
          if ((decompiledSharedTail0) &&
            (ExplosionEffect.refreshIdleDeadlineAndCheckLoading((byte) 92))) {
            ArchiveProvider.drawAccountDialogBackdrop((byte) -108, var3 != 0);
          }
          if (0 < FullscreenNoticeType.field_e) {
            SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, FullscreenNoticeType.field_e * 256 / 20);
          }
          CanvasAndOverlaySupport.drawRasterToCanvas(0, 0, (java.awt.Canvas) (var2), -107);
          if (param0 != 51200) {
            field_L = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2_ref), "Confined.B(" + param0 + ')');
        }
    }

    private final void loadGameAssets(byte param0) {
        int var2_int = 0;
        SoundCache var2 = null;
        MeshData var3_ref_od = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        boolean stackIn_18_0 = false;
        int stackIn_31_0 = 0;
        int stackIn_64_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_17_0;
        double var2_double = 0.0;
        RgbSprite var2_ref = null;
        Object var2_ref2 = null;
        RuntimeException var2_ref3 = null;
        int var3 = 0;
        double[] var5_ref_double__ = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var6Lifetime1;
        double var2_doubleLifetime1;
        double var2_doubleLifetime2;
        int var4Lifetime1Lifetime1;
        int var6Lifetime1Lifetime1;
        double var2_doubleLifetime1Lifetime1;
        double var2_doubleLifetime1Lifetime2;
        double var2_doubleLifetime1Lifetime3;
        double var2_doubleLifetime1Lifetime4;
        double var2_doubleLifetime1Lifetime5;
        double var2_doubleLifetime1Lifetime6;
        double var2_doubleLifetime1Lifetime7;
        double var2_doubleLifetime1Lifetime8;
        var7 = field_J ? 1 : 0;
        try {
          if (IsaacRandom.field_d == null) {
            IntArrayReadRequest.pollAccountUiAction(ExpandingPulseProjectile.field_cb, -1856653215);
            Bzip2State.settleDialogAnimations((byte) -102);
            PacketAndLoadingSupport.setLoadingStatus(SkeletalAnimationRig.field_o, param0 ^ -10312, 50.0f);
            this.renderClientFrame(param0 ^ -51295);
            IsaacRandom.field_d = MeshData.load(ExplosionEffect.field_N, "", "player/ship");
            var2_double = 0.3 / (double)IsaacRandom.field_d.scaleToRadius(153);
            GameMenuDialog.scaleArrayInPlace((byte) -100, var2_double, AlphaWidgetContainer.field_J);
            GameMenuDialog.scaleArrayInPlace((byte) -92, var2_double, OverlayStateSupport.field_c);
            GameMenuDialog.scaleArrayInPlace((byte) -86, var2_double, FrameTimer.field_b);
            NineSliceAndAchievementSupport.field_d = MeshData.load(ExplosionEffect.field_N, "", "player/wingpod");
            var2_doubleLifetime2 = 0.1 / (double)NineSliceAndAchievementSupport.field_d.scaleToRadius(51);
            GameMenuDialog.scaleArrayInPlace((byte) -99, var2_doubleLifetime2, ProxySocketConnector.field_g);
            DisplayNameSelectionPanel.field_R[0][0] = MeshData.load(ExplosionEffect.field_N, "", "rocks/0");
            DisplayNameSelectionPanel.field_R[0][1] = MeshData.load(ExplosionEffect.field_N, "", "rocks/1");
            DisplayNameSelectionPanel.field_R[0][2] = MeshData.load(ExplosionEffect.field_N, "", "rocks/2");
            DisplayNameSelectionPanel.field_R[0][3] = MeshData.load(ExplosionEffect.field_N, "", "rocks/3");
            var4 = 0;
            while (var4 < 4) {
              DisplayNameSelectionPanel.field_R[0][var4].scaleToRadius(51);
              var4++;
              if (var7 != 0) {
                return;
              }
            }
            WeightedCacheEntry.buildSmallerRockModels((byte) 18);
            SingleChildWidgetContainer.resetFrameTiming(param0 ^ 4351);
            return;
          }
          if (null == QuickChatParameterType.field_a) {
            PacketAndLoadingSupport.setLoadingStatus(SkeletalAnimationRig.field_o, 10265, 53.0f);
            this.renderClientFrame(51200);
            QuickChatParameterType.field_a = MeshData.load(ExplosionEffect.field_N, "", "missiles/concussion");
            QuickChatParameterType.field_a.scaleToRadius(204);
            WingPod.field_Y = MeshData.load(ExplosionEffect.field_N, "", "missiles/homing");
            WingPod.field_Y.scaleToRadius(204);
            GameSession.field_f = MeshData.load(ExplosionEffect.field_N, "", "missiles/cluster");
            GameSession.field_f.scaleToRadius(204);
            ArchiveProvider.field_a = MeshData.load(ExplosionEffect.field_N, "", "missiles/cluster-shell");
            ArchiveProvider.field_a.scaleToRadius(102);
            RockObstacle.field_T = MeshData.load(ExplosionEffect.field_N, "", "missiles/nuclear");
            RockObstacle.field_T.scaleToRadius(256);
            ClientTimeAndListSupport.field_c = MeshData.load(ExplosionEffect.field_N, "", "mines/basic");
            ClientTimeAndListSupport.field_c.scaleToRadius(25);
            DiskArchiveRequest.field_A = MeshData.load(ExplosionEffect.field_N, "", "mines/cluster");
            DiskArchiveRequest.field_A.scaleToRadius(25);
            QuickChatPhraseArchive.field_c[0] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer");
            QuickChatPhraseArchive.field_c[1] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-2");
            QuickChatPhraseArchive.field_c[2] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-3");
            QuickChatPhraseArchive.field_c[3] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-4");
            QuickChatPhraseArchive.field_c[4] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-armed");
            QuickChatPhraseArchive.field_c[5] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-armed-2");
            QuickChatPhraseArchive.field_c[6] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-armed-3");
            QuickChatPhraseArchive.field_c[7] = MeshData.load(ExplosionEffect.field_N, "", "aliens/flying-saucer-armed-4");
            QuickChatPhraseArchive.field_c[8] = MeshData.load(ExplosionEffect.field_N, "", "aliens/electrocuter");
            QuickChatPhraseArchive.field_c[9] = MeshData.load(ExplosionEffect.field_N, "", "aliens/swarmer");
            QuickChatPhraseArchive.field_c[10] = MeshData.load(ExplosionEffect.field_N, "", "aliens/swarmer-2");
            QuickChatPhraseArchive.field_c[11] = MeshData.load(ExplosionEffect.field_N, "", "aliens/swarmer-3");
            QuickChatPhraseArchive.field_c[12] = MeshData.load(ExplosionEffect.field_N, "", "aliens/swarmer-4");
            var2_doubleLifetime1 = 0.5 / (double)QuickChatPhraseArchive.field_c[0].scaleToRadius(256);
            GameMenuDialog.scaleArrayInPlace((byte) -97, var2_doubleLifetime1, RankingAndClientResources.field_b);
            QuickChatPhraseArchive.field_c[1].scaleToRadius(256);
            QuickChatPhraseArchive.field_c[2].scaleToRadius(256);
            QuickChatPhraseArchive.field_c[3].scaleToRadius(256);
            var2_doubleLifetime1Lifetime1 = 0.5 / (double)QuickChatPhraseArchive.field_c[4].scaleToRadius(256);
            GameMenuDialog.scaleArrayInPlace((byte) -90, var2_doubleLifetime1Lifetime1, DisplayMode.field_a[4]);
            var2_doubleLifetime1Lifetime2 = 0.5 / (double)QuickChatPhraseArchive.field_c[5].scaleToRadius(256);
            GameMenuDialog.scaleArrayInPlace((byte) -120, var2_doubleLifetime1Lifetime2, DisplayMode.field_a[5]);
            var2_doubleLifetime1Lifetime3 = 0.5 / (double)QuickChatPhraseArchive.field_c[6].scaleToRadius(256);
            GameMenuDialog.scaleArrayInPlace((byte) -82, var2_doubleLifetime1Lifetime3, DisplayMode.field_a[6]);
            var2_doubleLifetime1Lifetime4 = 0.5 / (double)QuickChatPhraseArchive.field_c[7].scaleToRadius(256);
            GameMenuDialog.scaleArrayInPlace((byte) -82, var2_doubleLifetime1Lifetime4, DisplayMode.field_a[7]);
            QuickChatPhraseArchive.field_c[8].scaleToRadius(204);
            var2_doubleLifetime1Lifetime5 = 0.3 / (double)QuickChatPhraseArchive.field_c[9].scaleToRadius(153);
            GameMenuDialog.scaleArrayInPlace((byte) -92, var2_doubleLifetime1Lifetime5, DisplayMode.field_a[9]);
            var2_doubleLifetime1Lifetime6 = 0.3 / (double)QuickChatPhraseArchive.field_c[10].scaleToRadius(153);
            GameMenuDialog.scaleArrayInPlace((byte) -113, var2_doubleLifetime1Lifetime6, DisplayMode.field_a[10]);
            var2_doubleLifetime1Lifetime7 = 0.3 / (double)QuickChatPhraseArchive.field_c[11].scaleToRadius(153);
            GameMenuDialog.scaleArrayInPlace((byte) -120, var2_doubleLifetime1Lifetime7, DisplayMode.field_a[11]);
            var2_doubleLifetime1Lifetime8 = 0.3 / (double)QuickChatPhraseArchive.field_c[12].scaleToRadius(153);
            GameMenuDialog.scaleArrayInPlace((byte) -125, var2_doubleLifetime1Lifetime8, DisplayMode.field_a[12]);
            var4Lifetime1 = 0;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (var4Lifetime1 >= 13))) {
              stackOut_17_0 = PasswordFieldRenderer.field_C[var4Lifetime1];
              stackIn_31_0 = stackOut_17_0 ? 1 : 0;
              stackIn_18_0 = stackOut_17_0;
              if (var7 == 0) {
                if (stackIn_18_0) {
                  QuickChatPhraseArchive.field_c[var4Lifetime1].rotateY180();
                  var5_ref_double__ = DisplayMode.field_a[var4Lifetime1];
                  if (var5_ref_double__ != null) {
                    var6 = 0;
                    while (var5_ref_double__.length > var6) {
                      var5_ref_double__[var6] = -var5_ref_double__[var6];
                      var5_ref_double__[2 + var6] = -var5_ref_double__[var6 + 2];
                      var6 += 3;
                    }
                  }
                }
                var4Lifetime1++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              stackIn_31_0 = 0;
            }
            var4Lifetime1Lifetime1 = stackIn_31_0;
            while (var4Lifetime1Lifetime1 < 4) {
              BytePayloadWriteRequest.field_n[var4Lifetime1Lifetime1] = MeshData.load(ExplosionEffect.field_N, "", BytePayloadWriteRequest.field_p[var4Lifetime1Lifetime1]);
              var4Lifetime1Lifetime1++;
              if (var7 != 0) {
                return;
              }
            }
            ExplosionEffect.field_N = null;
            SingleChildWidgetContainer.resetFrameTiming(-4258);
            return;
          }
          if (DialWidgetRenderer.field_m == null) {
            PacketAndLoadingSupport.setLoadingStatus(AnimationLoadingAndConnectionState.field_b, 10265, 56.0f);
            this.renderClientFrame(51200);
            ArchiveStartupSupport.setAnimationResourceArchives(PasswordValidator.field_j, -15518, GameCanvas.field_a);
            DialWidgetRenderer.field_m = new SkeletalAnimationFrameSet(0);
            return;
          }
          if (!DialWidgetRenderer.field_m.pollAnimationFrameSet((byte) 61)) {
            return;
          }
          if (null != GameCanvas.field_a) {
            PacketAndLoadingSupport.setLoadingStatus(AnimationLoadingAndConnectionState.field_b, 10265, 56.0f);
            this.renderClientFrame(51200);
            var2_int = 0;
            scanLoop1: while (true) {
              if (var2_int < 4) {
                var3_ref_od = BytePayloadWriteRequest.field_n[var2_int];
                var4Lifetime2 = var3_ref_od.scaleToRadius(192);
                stackIn_64_0 = 0;
                if (var7 != 0) {
                  break scanLoop1;
                }
                var5 = stackIn_64_0;
                while (EntityMotionSnapshot.field_b[var2_int] > var5) {
                  var6Lifetime1 = GameCanvas.field_a.getFileIdByName(0, LoginPacketMethod.field_e[var2_int] + "attack" + (var5 + 1), param0 ^ 19);
                  EntityMotionSnapshot.field_n[var2_int][var5] = var6Lifetime1;
                  EntityMotionSnapshot.field_c[var2_int][var5] = EmailValidationError.bitwiseAnd((int) NetworkGameClient.field_u.getFile((byte) -2, 0, var6Lifetime1)[0], 255);
                  DialWidgetRenderer.field_m.scaleFrameTranslations(var4Lifetime2, 61, var6Lifetime1, 192);
                  var5++;
                }
                var5Lifetime1 = 0;
                while (MovingTunnelEntity.field_I[var2_int] > var5Lifetime1) {
                  var6Lifetime1Lifetime1 = GameCanvas.field_a.getFileIdByName(0, LoginPacketMethod.field_e[var2_int] + "ready" + (var5Lifetime1 + 1), -114);
                  MovingTunnelEntity.field_H[var2_int][var5Lifetime1] = var6Lifetime1Lifetime1;
                  MovingTunnelEntity.field_O[var2_int][var5Lifetime1] = EmailValidationError.bitwiseAnd((int) NetworkGameClient.field_u.getFile((byte) -2, 0, var6Lifetime1Lifetime1)[0], 255);
                  DialWidgetRenderer.field_m.scaleFrameTranslations(var4Lifetime2, 61, var6Lifetime1Lifetime1, 192);
                  var5Lifetime1++;
                }
                GameMenuDialog.scaleArrayInPlace((byte) -109, 1.5 / (double)var4Lifetime2, NumericTextAndOverlayState.field_c[var2_int]);
                var2_int++;
                continue scanLoop1;
              }
              PasswordValidator.field_j = null;
              GameCanvas.field_a = null;
              NetworkGameClient.field_u = null;
              stackIn_64_0 = -4258;
              break;
            }
            SingleChildWidgetContainer.resetFrameTiming(stackIn_64_0);
            return;
          }
          if (WidgetAppearance.field_a == null) {
            PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 60.0f);
            this.renderClientFrame(51200);
            AccountTextFieldRenderer.field_w = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "achievements", param0 + 96, "");
            TunnelStarfield.field_g = ProgressMessageDialog.loadNamedRgbSprite(false, "unachieved", "basic", SecondaryNodeHashTable.field_e);
            var2_ref = ProgressMessageDialog.loadNamedRgbSprite(false, "orbcoin", "basic", SecondaryNodeHashTable.field_e);
            PcmOutputWorker.field_h = new RgbSprite(20, 20);
            PcmOutputWorker.field_h.bindAsRenderTarget();
            var2_ref.drawDownscaledAreaAveraged(0, 0, 20, 20);
            RegistrationAgreementPane.field_S.setAsRasterTarget((byte) 111);
            var2_ref2 = null;
            WidgetAppearance.field_a = HighscoreSubmissionRequest.loadSpriteFontByName("", ProgressPromptAndTextSupport.field_d, EditableTextField.field_U, "fonts_bottomheavy16", (byte) 38);
            TunnelCamera.field_I = HighscoreSubmissionRequest.loadSpriteFontByName("", ProgressPromptAndTextSupport.field_d, EditableTextField.field_U, "fonts_bottomheavy32", (byte) 38);
            FullscreenStatusDialog.field_mb = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "shields_friend_small", param0 + 96, "");
            IntrusiveNodeHashTable.field_h = ScaledSpriteFrameFactory.buildScaledEffectFrames(8364, FullscreenStatusDialog.field_mb, 96);
            ClusterMine.field_U = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "shields_enemy_small", 1, "");
            DiskCacheWorker.field_e = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "shields_enemy_large", param0 + 96, "");
            PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 63.0f);
            this.renderClientFrame(51200);
            WidgetAppearance.field_l = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "shields_invincible_state", 1, "");
            ByteArrayPoolSupport.field_d = ScaledSpriteFrameFactory.buildScaledEffectFrames(8364, WidgetAppearance.field_l, 96);
            PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 66.0f);
            this.renderClientFrame(51200);
            DropTargetWidgetContainer.field_M = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "shields_invincible_flash_small", 1, "");
            WidgetStyleNode.field_u = ScaledSpriteFrameFactory.buildScaledEffectFrames(8364, DropTargetWidgetContainer.field_M, 96);
            TextAndHitTestSupport.field_c = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "shields_invincible_flash_large", 1, "");
            PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 70.0f);
            this.renderClientFrame(51200);
            TunnelEntity.field_w = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "powerup_sphere", 1, "");
            SoundCache.field_i = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "powerup_icons", 1, "");
            PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 73.0f);
            this.renderClientFrame(51200);
            ClusterMine.field_db = new RgbSprite[14];
            var3 = 0;
            do {
              if (14 <= var3) {
                ArchiveAndAccountStartup.field_b = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "player_shot", 1, "");
                StartupLogoMesh.field_K = ProgressMessageDialog.loadNamedRgbSprite(false, "power_shot", "", ProgressPromptAndTextSupport.field_d);
                DraggableWidgetContainer.field_O = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "enemy_shot", 1, "");
                PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 76.0f);
                this.renderClientFrame(51200);
                ImageProducerRasterBuffer.field_o = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "charge_cannon_blast", 1, "");
                InterfaceTextAndLoadingSupport.field_a = ProgressMessageDialog.loadNamedRgbSprite(false, "missile_flame", "", ProgressPromptAndTextSupport.field_d);
                IntrusiveDeque.field_c = ProgressMessageDialog.loadNamedRgbSprite(false, "interface", "", ProgressPromptAndTextSupport.field_d);
                TextHotspotBounds.field_t = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "interface_icons", param0 + 96, "");
                DialogFrameAndHudResources.field_c = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "interface_bars", 1, "");
                ProgressMarkerRequest.field_t = BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "interface_confined_decoration", 1, "");
                BeveledCheckboxRenderer.field_a = EmailValidationError.normalizeNineSliceSpriteBounds(126, BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "menu_frame", 1, ""));
                AcceleratingProjectile.field_T = EmailValidationError.normalizeNineSliceSpriteBounds(123, BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "menu_button_frame", 1, ""));
                RaisedMenuButtonResources.field_c = EmailValidationError.normalizeNineSliceSpriteBounds(param0 ^ -44, BeamSoundSource.loadNamedRgbSpriteFrames(ProgressPromptAndTextSupport.field_d, "menu_button_frame_raised", 1, ""));
                AccountDiagnosticsAndInterfaceResources.field_a = ProgressMessageDialog.loadNamedRgbSprite(false, "normal_key", "", ProgressPromptAndTextSupport.field_d);
                DraggableWidgetContainer.field_J = ProgressMessageDialog.loadNamedRgbSprite(false, "wide_key", "", ProgressPromptAndTextSupport.field_d);
                MatchingFieldValidator.field_j = ProgressMessageDialog.loadNamedRgbSprite(false, "arrow_keys", "", ProgressPromptAndTextSupport.field_d);
                CheckboxWidget.field_U = ProgressMessageDialog.loadNamedRgbSprite(false, "mouse", "", ProgressPromptAndTextSupport.field_d);
                PacketAndLoadingSupport.setLoadingStatus(GrowableIntArray.field_a, 10265, 80.0f);
                this.renderClientFrame(51200);
                break;
              }
              ClusterMine.field_db[var3] = ProgressMessageDialog.loadNamedRgbSprite(false, "explosion_" + var3, "", ProgressPromptAndTextSupport.field_d);
              var3++;
            } while (var7 == 0);
            var3 = 0;
            while (6 > var3) {
              SliderRenderer.field_b[var3] = StrongCacheEntry.field_C.getFileIdByName(0, Integer.toString(var3), -126);
              var3++;
              if (var7 != 0) {
                return;
              }
            }
            ProgressPromptAndTextSupport.field_d.field_k = 0;
            PowerUpPickup.field_W = new CachedTextureProvider(StrongCacheEntry.field_C, ProgressPromptAndTextSupport.field_d, 6, 128);
            ProgressPromptAndTextSupport.field_d = null;
            StrongCacheEntry.field_C = null;
            TriangleRasterizer.setTextureProvider(PowerUpPickup.field_W);
            SingleChildWidgetContainer.resetFrameTiming(-4258);
            return;
          }
          if (NineSliceAndAchievementSupport.field_a == null) {
            PacketAndLoadingSupport.setLoadingStatus(GameMenuDialog.field_r, param0 + 10360, 83.0f);
            this.renderClientFrame(param0 ^ -51295);
            ArchiveProvider.field_c[0] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-ambient").toPcmSample();
            ArchiveProvider.field_c[1] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-ambient-2").toPcmSample();
            ArchiveProvider.field_c[2] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-ambient-3").toPcmSample();
            ArchiveProvider.field_c[3] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-ambient-4").toPcmSample();
            ArchiveProvider.field_c[4] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-ambient").toPcmSample();
            ArchiveProvider.field_c[5] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-ambient-2").toPcmSample();
            ArchiveProvider.field_c[6] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-ambient-3").toPcmSample();
            ArchiveProvider.field_c[7] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-ambient-4").toPcmSample();
            ArchiveProvider.field_c[8] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "electrocuter-ambient").toPcmSample();
            ArchiveProvider.field_c[9] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-ambient").toPcmSample();
            ArchiveProvider.field_c[10] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-ambient-2").toPcmSample();
            ArchiveProvider.field_c[11] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-ambient-3").toPcmSample();
            ArchiveProvider.field_c[12] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-ambient-4").toPcmSample();
            BitLengthAndHudAssets.field_c[0] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-explode").toPcmSample();
            BitLengthAndHudAssets.field_c[1] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-explode-2").toPcmSample();
            BitLengthAndHudAssets.field_c[2] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-explode-3").toPcmSample();
            BitLengthAndHudAssets.field_c[3] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-explode-4").toPcmSample();
            BitLengthAndHudAssets.field_c[4] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-explode").toPcmSample();
            BitLengthAndHudAssets.field_c[5] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-explode-2").toPcmSample();
            BitLengthAndHudAssets.field_c[6] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-explode-3").toPcmSample();
            BitLengthAndHudAssets.field_c[7] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "saucer-armed-explode-4").toPcmSample();
            BitLengthAndHudAssets.field_c[8] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "electrocuter-explode").toPcmSample();
            BitLengthAndHudAssets.field_c[9] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-explode").toPcmSample();
            BitLengthAndHudAssets.field_c[10] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-explode-2").toPcmSample();
            BitLengthAndHudAssets.field_c[11] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-explode-3").toPcmSample();
            BitLengthAndHudAssets.field_c[12] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "swarmer-explode-4").toPcmSample();
            NineSliceAndAchievementSupport.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "player-ambient").toPcmSample();
            ArchiveLoadingStateAndAssets.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "wing-pod-ambient").toPcmSample();
            ClientTimeAndListSupport.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "player-explode").toPcmSample();
            MouseWheelInput.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "wing-pod-explode").toPcmSample();
            CombatAndConnectionResources.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-on-fire").toPcmSample();
            GameCanvas.field_d = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "power-up-collected").toPcmSample();
            DisplayMode.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-shield-fizzle").toPcmSample();
            HuffmanDecoder.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-shield-fizzle").toPcmSample();
            DelayedServerPacket.field_p = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "invincibility-fizzle").toPcmSample();
            TextHotspotBounds.field_o = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-shield-lost").toPcmSample();
            AchievementUnlockEvent.field_q = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-shield-lost").toPcmSample();
            ProgressPromptAndTextSupport.field_e = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-shot-fire").toPcmSample();
            ProjectileRay.field_fb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-shot-ambient").toPcmSample();
            FrameTimer.field_e = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-shot-hit").toPcmSample();
            ArchiveIndex.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-laser-ambient").toPcmSample();
            SingleChildWidgetContainer.resetFrameTiming(-4258);
            return;
          }
          if (null == EnemyFighter.field_Hb) {
            PacketAndLoadingSupport.setLoadingStatus(GameMenuDialog.field_r, 10265, 86.0f);
            this.renderClientFrame(51200);
            EnemyFighter.field_Hb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "normal-mine-dropped").toPcmSample();
            NuclearMissile.field_eb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-mine-dropped").toPcmSample();
            Quaternion.field_g = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "normal-mine-explode").toPcmSample();
            NineSliceFrame.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-mine-explode").toPcmSample();
            ArchiveLoadingStateAndAssets.field_g = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-shot-fire").toPcmSample();
            ProxySocketConnector.field_f = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-shot-hit").toPcmSample();
            AccountNameAndFrameSupport.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-power-shot-fire").toPcmSample();
            DequeCursor.field_f = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-power-shot-hit").toPcmSample();
            HomingProjectile.field_T = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-laser-ambient").toPcmSample();
            AccountDialogState.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-electrocute-ambient").toPcmSample();
            IntArrayReadRequest.field_r = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "enemy-electrocute-ambient").toPcmSample();
            ShipGlowAndMeshSupport.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "friend-electrocute-trying").toPcmSample();
            BeamSoundSource.field_F = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "electrocute-thunder").toPcmSample();
            ProgressSubmissionRequest.field_p = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "charge-cannon-charge").toPcmSample();
            EnemyEnergyBolt.field_cb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "charge-cannon-fire").toPcmSample();
            WidgetAppearance.field_k = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "charge-cannon-ambient").toPcmSample();
            GameEffectAndFrameSupport.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "charge-cannon-hit").toPcmSample();
            ConcussionMissile.field_bb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "disruption-charge").toPcmSample();
            ContactEntry.field_mb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "disruption-fire").toPcmSample();
            LightningArc.field_pb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "disruption-ambient").toPcmSample();
            SocketConnector.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "concussion-missile-fire").toPcmSample();
            EditableTextField.field_P = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "homing-missile-fire").toPcmSample();
            BytePayloadReadRequest.field_o = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-missile-fire").toPcmSample();
            MatchingFieldValidator.field_i = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "nuclear-missile-fire").toPcmSample();
            AccountRegistrationPanel.field_cb = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "concussion-missile-ambient").toPcmSample();
            UiWidget.field_G = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "homing-missile-ambient").toPcmSample();
            EndgameTunnelEffect.field_h = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-missile-ambient").toPcmSample();
            TunnelEntity.field_x = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "nuclear-missile-ambient").toPcmSample();
            SpriteGeometry.field_y = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-shell-ambient").toPcmSample();
            AccountTextValue.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "concussion-homing-missile-explode").toPcmSample();
            StripedProgressWidget.field_J = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-missile-explode").toPcmSample();
            AudioAndDisplayResourceSupport.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "cluster-shell-explode").toPcmSample();
            DefaultTextWidgetRenderer.field_n = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "nuclear-missile-explode").toPcmSample();
            DialogMessagePane.field_U = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "rock-explode").toPcmSample();
            ShieldSirenAndHelpText.field_a = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "shield-lost-siren").toPcmSample();
            AccountReconnectAndClientResources.field_b = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "interface-ambient").toPcmSample();
            SingleChildWidgetContainer.resetFrameTiming(-4258);
            return;
          }
          if (ClientHudAndSessionSupport.field_c == null) {
            PacketAndLoadingSupport.setLoadingStatus(GameMenuDialog.field_r, 10265, 90.0f);
            this.renderClientFrame(51200);
            ResourceArchive.field_b[0] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-sphere-ambient").toPcmSample();
            ResourceArchive.field_b[1] = VorbisSample.loadByName(AccountCreationResultPanel.field_Bb, "", "boss-cube-ambient").decodeAllToPcm();
            ResourceArchive.field_b[2] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-bird-ambient").toPcmSample();
            ResourceArchive.field_b[3] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-humanoid-ambient").toPcmSample();
            ArchiveSourceManager.field_b[0] = VorbisSample.loadByName(AccountCreationResultPanel.field_Bb, "", "boss-sphere-breakdown").decodeAllToPcm();
            ArchiveSourceManager.field_b[1] = VorbisSample.loadByName(AccountCreationResultPanel.field_Bb, "", "boss-cube-breakdown").decodeAllToPcm();
            ArchiveSourceManager.field_b[2] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-bird-breakdown").toPcmSample();
            ArchiveSourceManager.field_b[3] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-humanoid-breakdown").toPcmSample();
            AccountConnectionState.field_e[0] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-sphere-explode").toPcmSample();
            AccountConnectionState.field_e[1] = VorbisSample.loadByName(AccountCreationResultPanel.field_Bb, "", "boss-cube-explode").decodeAllToPcm();
            AccountConnectionState.field_e[2] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-bird-explode").toPcmSample();
            AccountConnectionState.field_e[3] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-humanoid-explode").toPcmSample();
            PacketAndLoadingSupport.setLoadingStatus(GameMenuDialog.field_r, 10265, 93.0f);
            this.renderClientFrame(51200);
            EmailFormatValidator.field_j[1] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-cube-arm").toPcmSample();
            EmailFormatValidator.field_j[2] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-bird-arm").toPcmSample();
            EmailFormatValidator.field_j[3] = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-humanoid-arm").toPcmSample();
            TextLayout.field_h[0] = VorbisSample.loadByName(AccountCreationResultPanel.field_Bb, "", "boss-sphere-armed-ambient").decodeAllToPcm();
            ClientHudAndSessionSupport.field_c = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-bird-flap").toPcmSample();
            SpatialSoundSource.field_q = SynthesizedSoundEffect.loadByName(GameEffectAndFrameSupport.field_b, "", "boss-bird-antiflap").toPcmSample();
            SingleChildWidgetContainer.resetFrameTiming(param0 - 4163);
            return;
          }
          if (GameAppletShell.field_c == null) {
            PacketAndLoadingSupport.setLoadingStatus(StatefulWidgetStyle.field_u, 10265, 96.0f);
            this.renderClientFrame(51200);
            var2 = new SoundCache(GameEffectAndFrameSupport.field_b, AccountCreationResultPanel.field_Bb);
            AccountCreationResultPanel.field_Bb = null;
            GameEffectAndFrameSupport.field_b = null;
            GameAppletShell.field_c = NuclearMissile.loadMusicTrackByName(var2, (byte) -65, PrimaryNodeDeque.field_b, "music/music", "");
            PrimaryNodeDeque.field_b = null;
            WingPod.field_R = new TrackerPlayback(GameAppletShell.field_c);
            WingPod.field_R.setPlaybackVolume(64 * AccountNameDecodingSupport.field_f >> 7);
            WingPod.field_R.queueOrderChange(DirectByteStorage.field_j[0], 32);
            SingleChildWidgetContainer.resetFrameTiming(-4258);
            return;
          }
          HighscoresRequest.setTickRate(param0 + 183, 50);
          if (param0 != -95) {
            field_K = (StartupLogoMesh[]) null;
          }
          DampedProjectile.setSelectionRepeatTiming((byte) -35, 50);
          TriangleRasterizer.setClip(0, 0, 640, 376);
          TriangleRasterizer.rebuildPaletteWithGamma(ProgressAndSpriteArchiveSupport.getDisplayGamma(true));
          IntHashTable.field_a = RawPcmStream.createForPlaybackRate(AccountReconnectAndClientResources.field_b, 100, 0);
          IntHashTable.field_a.setLoopCount(-1);
          GameAudioAndConnectionNotice.field_a.addChildStream(IntHashTable.field_a);
          SectorCacheStore.field_f = RawPcmStream.createForPlaybackRate(AccountReconnectAndClientResources.field_b, 47, 0);
          SectorCacheStore.field_f.setLoopCount(-1);
          GameAudioAndConnectionNotice.field_a.addChildStream(SectorCacheStore.field_f);
          Quaternion.field_j = RawPcmStream.createForPlaybackRate(AccountReconnectAndClientResources.field_b, 29, 0);
          Quaternion.field_j.setLoopCount(-1);
          GameAudioAndConnectionNotice.field_a.addChildStream(Quaternion.field_j);
          HighscoresRequest.field_v = new GameSession();
          ServerResponseHandlers.resetOpeningStory(param0 ^ 39);
          ClusterMissileShell.configureMenuThemeFromSprites(480, 320, RaisedMenuButtonResources.field_c, BeveledCheckboxRenderer.field_a, AcceleratingProjectile.field_T, 4243584, (byte) -126, 240, 9805732, 30, 5, 16777215, WidgetAppearance.field_a, 20, WidgetAppearance.field_a, 16, 50, 20, 0, 20, 16);
          MeshMaterial.field_d.addListener(WingPod.field_R);
          Quaternion.field_e = ProxySocketConnector.createOptionsMenu(false, (byte) 55);
          StartupAndHudText.field_a = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref3 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2_ref3), "Confined.T(" + param0 + ')');
        }
    }

    final static IndexedSprite[] createDecodedIndexedSprites(byte param0) {
        IndexedSprite[] var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        IndexedSprite[] stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = field_J ? 1 : 0;
        try {
          if (param0 <= 35) {
            Confined.createDecodedIndexedSprites((byte) 93);
          }
          var1 = new IndexedSprite[BossShip.field_hc];
          var2 = 0;
          do {
            if (!(var2 < BossShip.field_hc)) {
              StageDirector.clearIndexedSpriteDecodeBuffers(false);
              break;
            }
            var1[var2] = new IndexedSprite(IndexedSpriteLoader.field_a, LoginCredentials.field_e, DualLinkNode.field_p[var2], SkeletalAnimationRig.field_r[var2], InteractiveWidget.field_I[var2], TextLineMetrics.field_f[var2], AccountReconnectAndClientResources.field_f[var2], AchievementUnlockEvent.field_p);
            var2++;
          } while (var3 == 0);
          stackIn_12_0 = var1;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1_ref), "Confined.P(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_K = null;
          if (param0 != 3000) {
            field_G = (String) null;
          }
          field_G = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var1), "Confined.R(" + param0 + ')');
        }
    }

    final void disposeClient(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          StatefulWidgetStyle.exitFullscreenCanvas(4);
          if (null != DirectByteStorage.field_h) {
            DirectByteStorage.field_h.dispose();
          }
          if (null != FullscreenStatusDialog.field_ob) {
            FullscreenStatusDialog.field_ob.dispose();
          }
          if (param0 != -26129) {
            field_I = 96;
          }
          ClientTimeAndListSupport.shutdownClientServices(121);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2), "Confined.M(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultHeight(15, "confined", 640);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "Confined.init()");
        }
    }

    private final static void markEmptySpanPixels(int param0, int param1, int[] param2) {
        int var3;
        int var4;
        int var5;
        PolygonScanlineRasterizer.initializeScanlineSpans();
        while (PolygonScanlineRasterizer.nextScanlineSpan()) {
          var3 = PolygonScanlineRasterizer.field_h;
          var4 = PolygonScanlineRasterizer.field_f;
          var5 = PolygonScanlineRasterizer.field_c;
          if (var3 < 0) {
            var3 = 0;
          }
          if (var4 > 640) {
            var4 = 640;
          }
          param0 = var5 * 640 + var3;
          param1 = param0 - var3 + var4;
          while (param0 < param1) {
            if (param2[param0] == 0) {
              param2[param0] = 1;
            }
            param0++;
          }
        }
    }

    private final void updateGameAndMenu(boolean param0) {
        boolean stackIn_80_1 = false;
        boolean stackIn_214_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        int var2_intLifetime3;
        var3 = field_J ? 1 : 0;
        try {
          if (BeveledCheckboxRenderer.field_d) {
            if (20 > FullscreenNoticeType.field_e) {
              FullscreenNoticeType.field_e = FullscreenNoticeType.field_e + 1;
            }
            if (20 == FullscreenNoticeType.field_e) {
              if (!DialWidgetRenderer.field_l) {
                ClientHudAndSessionSupport.startLoginScreen((byte) 8);
                if (var3 != 0) {
                  DequeCursor.openStartupLogin((byte) 119);
                }
              } else {
                DequeCursor.openStartupLogin((byte) 119);
              }
              BeveledCheckboxRenderer.field_d = false;
            }
            return;
          }
          boolean decompiledFrameRemainder2 = true;
          if (FullscreenNoticeType.field_e == 20 &&
            !CachedArchiveSource.isGuestSessionActive(true)) {
            if (null != TunnelMesh.field_J) {
              AccountAndHighscoreSubmission.queueHighscoreSubmission(TunnelMesh.field_J, -1, 3);
            }
            if (FieldValidationStatus.field_a == 1) {
              CachedArchiveSource.switchToFullscreenOrPopup(true, 480);
              decompiledFrameRemainder2 = (var3 != 0);
            }
            if (decompiledFrameRemainder2) {
              if (FieldValidationStatus.field_a != 2) {
                if (FieldValidationStatus.field_a == 3) {
                  KeyboardInput.field_a = EmailFormatValidator.createMainMenu(320, false, false, NetworkGameClient.field_o);
                  decompiledFrameRemainder2 = (var3 != 0);
                }
                if (decompiledFrameRemainder2) {
                  if (FieldValidationStatus.field_a == 4) {
                    NineSliceFrame.field_e = StatefulWidgetStyle.createDisplayOptionsMenu(false, (byte) 118);
                    decompiledFrameRemainder2 = (var3 != 0);
                  }
                  if (decompiledFrameRemainder2) {
                    if (FieldValidationStatus.field_a == 5) {
                      WingPod.resetRunAndStageState((byte) -6, false);
                      decompiledFrameRemainder2 = (var3 != 0);
                    }
                    if (decompiledFrameRemainder2) {
                      throw new IllegalStateException(Integer.toString(FieldValidationStatus.field_a));
                    }
                  }
                }
              }
              if (decompiledFrameRemainder2) {
                ProgressSubmissionRequest.showOptionsOrProgressConfirmation(false, -73);
              }
            }
          }
          if (FullscreenNoticeType.field_e > 0) {
            FullscreenNoticeType.field_e = FullscreenNoticeType.field_e - 1;
          }
          if (ExplosionEffect.isDisplayOptionsOpen(-58)) {
            var2_int = StartupLogoAndDisplayOptions.pollDisplayOptionsAction(5);
            if (var2_int == 2) {
              StatefulWidgetStyle.exitFullscreenCanvas(4);
            }
            if (3 == var2_int) {
              CachedArchiveSource.switchToFullscreenOrPopup(true, 480);
            }
            if (var2_int == 4) {
              ClientHudAndSessionSupport.requestGameModeChange(1, (byte) 115, true);
            }
            return;
          }
          if (ExplosionEffect.refreshIdleDeadlineAndCheckLoading((byte) -70)) {
            stackIn_80_1 = (null != DialogFrameAndHudResources.field_d);
            var2_intLifetime1 = this.pollAccountUiActions(stackIn_80_1, 30116);
            if (var2_intLifetime1 == 1) {
              StatefulWidgetStyle.exitFullscreenCanvas(4);
            }
            if (2 == var2_intLifetime1) {
              StatefulWidgetStyle.exitFullscreenCanvas(4);
              DialogMessagePane.openQuitPage(param0, EmailLoginCredentials.getActiveApplet(param0));
            }
            return;
          }
          if (NumericTextAndOverlayState.field_b) {
            AnimatedStoryPanel.field_i = AnimatedStoryPanel.field_i - 1;
            WingPod.field_R.setPlaybackVolume(AnimatedStoryPanel.field_i * AccountNameDecodingSupport.field_f >> 9);
            if (0 == AnimatedStoryPanel.field_i) {
              MeshMaterial.field_d.removeOwnedListener(WingPod.field_R);
              SkeletalAnimationFrameSet.prepareRunHighscoreSubmission((byte) 105);
              ServerResponseHandlers.resetOpeningStory(-102);
              WingPod.field_R.resetWhileDetached();
              WingPod.field_R.setPlaybackVolume(AccountNameDecodingSupport.field_f * 64 >> 7);
              WingPod.field_R.queueOrderChange(DirectByteStorage.field_j[0], 32);
              Quaternion.field_e = ProxySocketConnector.createOptionsMenu(false, (byte) 55);
              ProgressSubmissionRequest.showOptionsOrProgressConfirmation(false, 36);
              HighscoresRequest.field_v.stopSceneSoundSources(-87);
              HighscoresRequest.field_v = new GameSession();
              EnemyShip.field_rb = -1;
              ProjectedSpriteSupport.field_b = -1;
              DelegatingCanvas.field_a = false;
              StartupLogoAndDisplayOptions.field_a = false;
              var2_intLifetime2 = 0;
              while (var2_intLifetime2 < 10) {
                AccountFormAndClientSupport.field_d[var2_intLifetime2] = null;
                var2_intLifetime2++;
                if (var3 != 0) {
                  return;
                }
              }
              AnimatedStoryPanel.field_i = 256;
              NumericTextAndOverlayState.field_b = false;
              return;
            }
          }
          if (!NumericTextAndOverlayState.field_b &&
            !HighscoresRequest.field_v.field_y &&
            null == HighscoresRequest.field_v.field_K &&
            !StartupLogoAndDisplayOptions.field_a &&
            Quaternion.field_e == null &&
            !MatchStatisticsRequest.isOverlayMenuSuppressed((byte) 91)) {
            Quaternion.field_e = ProxySocketConnector.createOptionsMenu(true, (byte) 55);
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameRemainder1 = true;
          boolean decompiledFrameCompleted1 = true;
          if (null != Quaternion.field_e) {
            if (ByteStorage.field_e) {
              AccountNameAndChatSupport.field_d.updateLoginRequiredDialog((byte) 68);
              decompiledFrameRemainder1 = (var3 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (!UiTheme.field_o) {
                if (!HighscoreSubmissionRequest.field_m) {
                  if (!IntrusiveNodeHashTable.field_k) {
                    if (StandardContentDialog.field_tb >= 0 &&
                      StandardContentDialog.field_tb < 3000) {
                      ClientException.advanceOtherMenuClosingAnimations((GameMenuDialog) null, 0);
                      while (BeamSoundSource.pollKeyboardEvent((byte) -96)) {
                        if (83 != SpatialSoundSource.field_r &&
                          SpatialSoundSource.field_r != 84 &&
                          13 != SpatialSoundSource.field_r) {
                          continue;
                        }
                        StandardContentDialog.field_tb = 3000;
                        if (var3 != 0) {
                          decompiledFrameCompleted1 = false;
                          break;
                        }
                        break;
                      }
                      if ((decompiledFrameCompleted1) &&
                        (decompiledFrameRemainder1 = !(StandardContentDialog.field_tb < 0)) &&
                        (decompiledFrameRemainder1 = !(3000 <= StandardContentDialog.field_tb)) &&
                        (decompiledFrameRemainder1 = (ValidationStatusWidget.field_X != 0))) {
                        StandardContentDialog.field_tb = 3000;
                        decompiledFrameRemainder1 = (var3 != 0);
                      }
                    }
                    if ((decompiledFrameRemainder1) &&
                      (decompiledFrameCompleted1)) {
                      Quaternion.field_e.updateMainMenu(-1);
                      decompiledFrameRemainder1 = (var3 != 0);
                    }
                  }
                  if ((decompiledFrameRemainder1) &&
                    (decompiledFrameCompleted1)) {
                    EmailValidationError.field_b.updateHelpMenu(0);
                    decompiledFrameRemainder1 = (var3 != 0);
                  }
                }
                if ((decompiledFrameRemainder1) &&
                  (decompiledFrameCompleted1)) {
                  NineSliceFrame.field_e.updateHighscoresMenu(3678);
                  decompiledFrameRemainder1 = (var3 != 0);
                }
              }
              if ((decompiledFrameRemainder1) &&
                (decompiledFrameCompleted1)) {
                KeyboardInput.field_a.updateAchievementsMenu((byte) 118);
                decompiledFrameRemainder1 = (var3 != 0);
              }
            }
          }
          if ((decompiledFrameRemainder1) &&
            (decompiledFrameCompleted1)) {
            while (BeamSoundSource.pollKeyboardEvent((byte) -96)) {
              if (NumericTextAndOverlayState.field_b) {
                continue;
              }
              stackIn_214_0 = HighscoresRequest.field_v.field_y;
              if (var3 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_214_0) {
                continue;
              }
              if (HighscoresRequest.field_v.field_K != null ||
                StartupLogoAndDisplayOptions.field_a) {
                if (SpatialSoundSource.field_r != 83 &&
                  84 != SpatialSoundSource.field_r &&
                  13 != SpatialSoundSource.field_r) {
                  continue;
                }
                Quaternion.field_e = ProxySocketConnector.createOptionsMenu(true, (byte) 55);
                continue;
              }
              if (SpatialSoundSource.field_r != 13) {
                continue;
              }
              Quaternion.field_e = ProxySocketConnector.createOptionsMenu(true, (byte) 55);
            }
          }
          if (decompiledFrameCompleted0) {
            if (null != Quaternion.field_e &&
              !HighscoresRequest.field_v.field_y &&
              null == HighscoresRequest.field_v.field_K &&
              !StartupLogoAndDisplayOptions.field_a) {
              return;
            }
            stackIn_214_0 = param0;
          }
          if (stackIn_214_0) {
            Confined.clearStaticReferences(117);
          }
          if (AccountConnectionPhase.field_b) {
            KeyboardInput.field_f = KeyboardInput.field_f + 1;
          }
          if ((!(StandardContentDialog.field_tb >= 0) ||
            !(StandardContentDialog.field_tb < 3000)) &&
            KeyboardInput.field_f == 320) {
            DelayedServerPacket.field_u = null;
          }
          if (StartupLogoAndDisplayOptions.field_a) {
            ArchiveIndex.field_a = ArchiveIndex.field_a + 1;
          }
          if (AccountConnectionPhase.field_b &&
            0 <= StandardContentDialog.field_tb &&
            StandardContentDialog.field_tb != 3000) {
            StandardContentDialog.field_tb = StandardContentDialog.field_tb + 1;
            if (StandardContentDialog.field_tb == 3200) {
              StandardContentDialog.field_tb = -1;
            }
          }
          if (3000 == StandardContentDialog.field_tb) {
            DelayedServerPacket.field_u = null;
          }
          boolean decompiledFrameRemainder0 = true;
          EmailLoginCredentials.advanceHudMessageAnimations((byte) 74);
          HighscoresRequest.field_v.tickGameSession(0);
          CanvasHostSupport.field_b = true;
          EnemyShip.field_rb = 63 & EnemyShip.field_rb + 1;
          if ((ProjectedSpriteSupport.field_b < 0) &&
            (decompiledFrameRemainder0 = !(HighscoresRequest.field_v.field_i)) &&
            (decompiledFrameRemainder0 = !(HighscoresRequest.field_v.field_B.field_z)) &&
            (decompiledFrameRemainder0 = !(HighscoresRequest.field_v.field_B.field_Bb.field_b <= 8)) &&
            (decompiledFrameRemainder0 = (HighscoresRequest.field_v.field_B.field_Bb.field_d == 0))) {
            ProjectedSpriteSupport.field_b = 0;
            GameAudioAndConnectionNotice.field_a.playSample(ShieldSirenAndHelpText.field_a, 100, AnimatedStoryPanel.field_i * (CheckboxWidget.field_S * 6) >> 11);
            EnemyShip.field_rb = -1;
            var2_intLifetime3 = HighscoresRequest.field_v.field_J.field_o;
            if (HighscoresRequest.field_v.field_x.field_t > 0 &&
              HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t] > HighscoresRequest.field_v.field_B.field_D) {
              var2_intLifetime3--;
            }
            if (13 <= var2_intLifetime3) {
              HighscoresRequest.field_v.field_d = true;
            }
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if (decompiledFrameRemainder0) {
            boolean decompiledSharedTail0 = (!(HighscoresRequest.field_v.field_i) &&
              !(HighscoresRequest.field_v.field_B.field_z) &&
              (HighscoresRequest.field_v.field_B.field_Bb.field_b > 8) &&
              HighscoresRequest.field_v.field_B.field_Bb.field_d == 0);
            if (!decompiledSharedTail0) {
              ProjectedSpriteSupport.field_b = -1;
              if (HighscoresRequest.field_v.field_d &&
                !HighscoresRequest.field_v.field_B.field_z) {
                NineSliceAndAchievementSupport.recordAchievementUnlock(-30867, 236, 19);
              }
              HighscoresRequest.field_v.field_d = false;
              decompiledSharedTail0 = (var3 != 0);
            }
            if (decompiledSharedTail0) {
              ProjectedSpriteSupport.field_b = 63 & 1 + ProjectedSpriteSupport.field_b;
              if (ProjectedSpriteSupport.field_b == 0) {
                GameAudioAndConnectionNotice.field_a.playSample(ShieldSirenAndHelpText.field_a, 100, AnimatedStoryPanel.field_i * CheckboxWidget.field_S * 6 >> 11);
              }
              EnemyShip.field_rb = -1;
            }
          }
          if (HighscoresRequest.field_v.field_x.field_t > 0 &&
            HighscoresRequest.field_v.field_x.field_r[HighscoresRequest.field_v.field_x.field_t] > HighscoresRequest.field_v.field_B.field_D) {
            EnemyShip.field_rb = -1;
          }
          if (AccountConnectionPhase.field_b &&
            null != StartupLogoMesh.field_f) {
            StartupLogoMesh.field_f.tickStoryPanel(-1671);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) var2), "Confined.Q(" + param0 + ')');
        }
    }

    static {
        field_I = 0;
        field_G = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
        field_F = -1;
    }
}
