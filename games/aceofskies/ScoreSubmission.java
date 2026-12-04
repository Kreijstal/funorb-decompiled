/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ScoreSubmission extends IntrusiveNode {
    int firstContextValue;
    int firstShortValue;
    int[] scores;
    static int field_l;
    int submissionId;
    int fourthContextValue;
    int secondShortValue;
    long submissionToken;
    int secondContextValue;
    int thirdContextValue;

    final static boolean hasMaterialAndVertexLayoutFlags(int param0, int param1, int param2) {
        if (param0 != 0) {
          ScoreSubmission.createRendererResources(-70);
        }
        boolean stackIn_6_0 = (0 != (param2 & 2048)) && ((param1 & 55) != 0);
        return stackIn_6_0;
    }

    final static void createRendererResources(int obfuscationGuard) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          GraphicsRenderer var6 = FlightSession.rendererManager.getActiveRenderer((byte) 100);
          if (HardwareCubeTextureProvider.aircraftSprites == null) {
            HardwareCubeTextureProvider.aircraftSprites = new RenderSprite[SteeringMode.aircraftSpriteData.length][];
            BackgroundRenderSprites.backgroundSprites = new RenderSprite[ProgressMessageDialog.backgroundSpriteData.length];
            OpenGlWaterReflectionEffect.cloudSprites = new RenderSprite[CloudSpriteAndClientFlagState.cloudSpriteData.length];
            SecondaryKeyHashTable.smokeSprites = new RenderSprite[OpenGlVertexLayout.smokeSpriteData.length];
            SectorCacheStore.explosionSprites = new RenderSprite[ProceduralTextureNode.explosionSpriteData.length];
            SoftwareDepthBuffer.keySprites = new RenderSprite[KeyboardIconAndPasswordTextState.keySpriteData.length];
            SocketConnector.levelRingSprites = new RenderSprite[LevelRingSpriteDataState.levelRingSpriteData.length];
            GlyphMask.achievementSprites = new RenderSprite[BufferElementType.achievementSpriteData.length];
            RegistrationAgreementPane.medalSprites = new RenderSprite[ByteStorage.medalSpriteData.length];
            GameKeyHandler.upgradeSprites = new RenderSprite[MenuLabelAndSoundRandomState.upgradeSpriteData.length];
            HighscoreQuery.powerBulbSprites = new RenderSprite[FullscreenFocusNoticeAndAudioState.powerBulbSpriteData.length];
            OpenGlBuffer.counterPanelSprites = new RenderSprite[OpenGlTextureCache.counterPanelSpriteData.length];
            OpenGlRendererShaderProgram.scoreDigitSprites = new RenderSprite[ValidationStatusWidget.scoreDigitSpriteData.length];
            ConfirmedEmailAvailabilityValidator.gaugeSprites = new RenderSprite[ArchiveIndex.gaugeSpriteData.length][];
            Pickup.powerchuteSprites = new RenderSprite[SeededGradientNoiseSampler.powerchuteSpriteData.length];
            HardwareMeshRenderer.powerIconSprites = new RenderSprite[PowerIconSpriteDataState.powerIconSpriteData.length];
            TextLineMetrics.scorchSprites = new RenderSprite[ScorchSpriteDataState.scorchSpriteData.length];
            AffineTransform3D.radarSprites = new RenderSprite[FlightBody.radarSpriteData.length];
            SoftCacheReference.brassButtonSprites = new RenderSprite[CancelCaptionAndSpriteAssets.brassButtonSpriteData.length];
            CipherPacketBuffer.brassSliderSprites = new RenderSprite[FixedCapacityNodeCache.brassSliderSpriteData.length];
            AlternateNumericLoginCredentials.brassFrameSprites = new RenderSprite[LoginIdentifierKind.brassFrameSpriteData.length];
            for (int var2 = 0; ConfirmedEmailAvailabilityValidator.gaugeSprites.length > var2; var2++) {
              RenderSprite[] array$0 = new RenderSprite[ArchiveIndex.gaugeSpriteData[var2].length];
              ConfirmedEmailAvailabilityValidator.gaugeSprites[var2] = array$0;
            }
          }
          for (int var2Lifetime1 = 0; var2Lifetime1 < SteeringMode.aircraftSpriteData.length; var2Lifetime1++) {
            if (HardwareCubeTextureProvider.aircraftSprites[var2Lifetime1] == null) {
              RenderSprite[] array$1 = new RenderSprite[SteeringMode.aircraftSpriteData[var2Lifetime1].length];
              HardwareCubeTextureProvider.aircraftSprites[var2Lifetime1] = array$1;
            }
            for (int var3 = 0; var3 < SteeringMode.aircraftSpriteData[var2Lifetime1].length; var3++) {
              HardwareCubeTextureProvider.aircraftSprites[var2Lifetime1][var3] = var6.createSprite(SteeringMode.aircraftSpriteData[var2Lifetime1][var3], false);
            }
          }
          for (int var2Lifetime2 = 0; var2Lifetime2 < ProgressMessageDialog.backgroundSpriteData.length; var2Lifetime2++) {
            BackgroundRenderSprites.backgroundSprites[var2Lifetime2] = var6.createSprite(ProgressMessageDialog.backgroundSpriteData[var2Lifetime2], false);
          }
          for (int var2Lifetime3 = 0; CloudSpriteAndClientFlagState.cloudSpriteData.length > var2Lifetime3; var2Lifetime3++) {
            OpenGlWaterReflectionEffect.cloudSprites[var2Lifetime3] = var6.createSprite(CloudSpriteAndClientFlagState.cloudSpriteData[var2Lifetime3], false);
          }
          for (int var2Lifetime4 = 0; OpenGlVertexLayout.smokeSpriteData.length > var2Lifetime4; var2Lifetime4++) {
            SecondaryKeyHashTable.smokeSprites[var2Lifetime4] = var6.createSprite(OpenGlVertexLayout.smokeSpriteData[var2Lifetime4], false);
          }
          for (int var2Lifetime5 = 0; ProceduralTextureNode.explosionSpriteData.length > var2Lifetime5; var2Lifetime5++) {
            SectorCacheStore.explosionSprites[var2Lifetime5] = var6.createSprite(ProceduralTextureNode.explosionSpriteData[var2Lifetime5], false);
          }
          for (int var2Lifetime6 = 0; SeededGradientNoiseSampler.powerchuteSpriteData.length > var2Lifetime6; var2Lifetime6++) {
            Pickup.powerchuteSprites[var2Lifetime6] = var6.createSprite(SeededGradientNoiseSampler.powerchuteSpriteData[var2Lifetime6], false);
          }
          for (int var2Lifetime7 = 0; PowerIconSpriteDataState.powerIconSpriteData.length > var2Lifetime7; var2Lifetime7++) {
            HardwareMeshRenderer.powerIconSprites[var2Lifetime7] = var6.createSprite(PowerIconSpriteDataState.powerIconSpriteData[var2Lifetime7], false);
          }
          for (int var2Lifetime8 = 0; ScorchSpriteDataState.scorchSpriteData.length > var2Lifetime8; var2Lifetime8++) {
            TextLineMetrics.scorchSprites[var2Lifetime8] = var6.createSprite(ScorchSpriteDataState.scorchSpriteData[var2Lifetime8], false);
          }
          for (int var2Lifetime9 = 0; FlightBody.radarSpriteData.length > var2Lifetime9; var2Lifetime9++) {
            AffineTransform3D.radarSprites[var2Lifetime9] = var6.createSprite(FlightBody.radarSpriteData[var2Lifetime9], false);
          }
          int var2Lifetime10 = 0;
          if (obfuscationGuard <= 38) {
            ScoreSubmission.createRendererResources(65);
          }
          while (var2Lifetime10 < LoginIdentifierKind.brassFrameSpriteData.length) {
            AlternateNumericLoginCredentials.brassFrameSprites[var2Lifetime10] = var6.createSprite(LoginIdentifierKind.brassFrameSpriteData[var2Lifetime10], false);
            var2Lifetime10++;
          }
          for (int var2Lifetime11 = 0; var2Lifetime11 < CancelCaptionAndSpriteAssets.brassButtonSpriteData.length; var2Lifetime11++) {
            SoftCacheReference.brassButtonSprites[var2Lifetime11] = var6.createSprite(CancelCaptionAndSpriteAssets.brassButtonSpriteData[var2Lifetime11], false);
          }
          for (int var2Lifetime12 = 0; FixedCapacityNodeCache.brassSliderSpriteData.length > var2Lifetime12; var2Lifetime12++) {
            CipherPacketBuffer.brassSliderSprites[var2Lifetime12] = var6.createSprite(FixedCapacityNodeCache.brassSliderSpriteData[var2Lifetime12], false);
          }
          FixedCapacityNodeCache.woodenTileSprite = var6.createSprite(ModalDialogHost.woodenTileSpriteData, false);
          for (int var2Lifetime13 = 0; var2Lifetime13 < KeyboardIconAndPasswordTextState.keySpriteData.length; var2Lifetime13++) {
            SoftwareDepthBuffer.keySprites[var2Lifetime13] = var6.createSprite(KeyboardIconAndPasswordTextState.keySpriteData[var2Lifetime13], false);
          }
          for (int var2Lifetime14 = 0; var2Lifetime14 < ArchiveIndex.gaugeSpriteData.length; var2Lifetime14++) {
            int var5 = 0;
            int var3Lifetime1 = var5;
            while (var5 < ArchiveIndex.gaugeSpriteData[var2Lifetime14].length) {
              ConfirmedEmailAvailabilityValidator.gaugeSprites[var2Lifetime14][var5] = var6.createSprite(ArchiveIndex.gaugeSpriteData[var2Lifetime14][var5], false);
              var5++;
            }
          }
          for (int var2Lifetime15 = 0; MenuLabelAndSoundRandomState.upgradeSpriteData.length > var2Lifetime15; var2Lifetime15++) {
            GameKeyHandler.upgradeSprites[var2Lifetime15] = var6.createSprite(MenuLabelAndSoundRandomState.upgradeSpriteData[var2Lifetime15], false);
          }
          for (int var2Lifetime16 = 0; var2Lifetime16 < FullscreenFocusNoticeAndAudioState.powerBulbSpriteData.length; var2Lifetime16++) {
            HighscoreQuery.powerBulbSprites[var2Lifetime16] = var6.createSprite(FullscreenFocusNoticeAndAudioState.powerBulbSpriteData[var2Lifetime16], false);
          }
          for (int var2Lifetime17 = 0; LevelRingSpriteDataState.levelRingSpriteData.length > var2Lifetime17; var2Lifetime17++) {
            SocketConnector.levelRingSprites[var2Lifetime17] = var6.createSprite(LevelRingSpriteDataState.levelRingSpriteData[var2Lifetime17], false);
          }
          for (int var2Lifetime18 = 0; var2Lifetime18 < OpenGlTextureCache.counterPanelSpriteData.length; var2Lifetime18++) {
            OpenGlBuffer.counterPanelSprites[var2Lifetime18] = var6.createSprite(OpenGlTextureCache.counterPanelSpriteData[var2Lifetime18], false);
          }
          for (int var2Lifetime19 = 0; var2Lifetime19 < ValidationStatusWidget.scoreDigitSpriteData.length; var2Lifetime19++) {
            OpenGlRendererShaderProgram.scoreDigitSprites[var2Lifetime19] = var6.createSprite(ValidationStatusWidget.scoreDigitSpriteData[var2Lifetime19], false);
          }
          AccountNameAvailabilityValidator.titleImage = var6.createSprite(BoundedRandomAccessFile.titleImageData, false);
          OpenGlTextureMask.bulletSprite = var6.createSprite(RendererManager.bulletSpriteData, false);
          ContactUpdatesAndLoginState.bigGameFont = var6.createFont(GameAudioAndFullscreenSupport.bigFontMetrics, LegacyOpenGlCubeTexture.bigFontSpriteData, true);
          GameAudioAndFullscreenSupport.titleFont = var6.createFont(ImageProducerRasterBuffer.titleFontMetrics, TitleFontSpriteDataState.titleFontSpriteData, true);
          PacketBuffer.gameFont = var6.createFont(AlphaWidgetContainer.gameFontMetrics, CipherPacketBuffer.fontSpriteData, true);
          for (int var2Lifetime20 = 0; BufferElementType.achievementSpriteData.length > var2Lifetime20; var2Lifetime20++) {
            GlyphMask.achievementSprites[var2Lifetime20] = var6.createSprite(BufferElementType.achievementSpriteData[var2Lifetime20], false);
          }
          for (int var2Lifetime21 = 0; var2Lifetime21 < ByteStorage.medalSpriteData.length; var2Lifetime21++) {
            RenderSprite[] stackIn_78_0 = RegistrationAgreementPane.medalSprites;
            stackIn_78_0[var2Lifetime21] = var6.createSprite(ByteStorage.medalSpriteData[var2Lifetime21], false);
          }
          RidgedNoiseVolume.coinSprite = var6.createSprite(CancelCaptionAndSpriteAssets.coinSpriteData, false);
          ClientUpdateNoticeState.lockedSprite = var6.createSprite(SecondaryKeyHashTable.lockedSpriteData, false);
          InstrumentEnvelope.unachievedSprite = var6.createSprite(HighscoreQuery.unachievedSpriteData, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "ga.A(" + obfuscationGuard + ')');
        }
    }

    ScoreSubmission(int firstShortValue, int secondShortValue, int firstContextValue, int secondContextValue, int thirdContextValue, int fourthContextValue, int[] scores) {
        try {
          this.secondShortValue = secondShortValue;
          this.secondContextValue = secondContextValue;
          this.thirdContextValue = thirdContextValue;
          this.firstShortValue = firstShortValue;
          this.scores = scores;
          int fieldTemp$0 = VertexBufferBinding.nextScoreSubmissionId;
          VertexBufferBinding.nextScoreSubmissionId = VertexBufferBinding.nextScoreSubmissionId + 1;
          this.submissionId = 65535 & fieldTemp$0;
          this.firstContextValue = firstContextValue;
          this.fourthContextValue = fourthContextValue;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "ga.<init>(" + firstShortValue + ',' + secondShortValue + ',' + firstContextValue + ',' + secondContextValue + ',' + thirdContextValue + ',' + fourthContextValue + ',' + (scores != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_l = -1;
    }
}
