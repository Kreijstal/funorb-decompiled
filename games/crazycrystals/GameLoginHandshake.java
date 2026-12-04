/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameLoginHandshake {
    static int field_b;
    static SpatialSoundEffect field_c;
    static PcmSample field_a;

    final static void closeGameSocket(int param0) {
        if (FieldValidationState.field_c != null) {
          FieldValidationState.field_c.close((byte) -118);
          FieldValidationState.field_c = null;
        }
        if (param0 != 4) {
          field_a = (PcmSample) null;
        }
    }

    final static int pollGameLoginHandshake(String param0, boolean param1, String param2, int param3, boolean param4, boolean param5) {
        try {
          int stackIn_4_0 = 0;
          CipherPacketBuffer stackIn_24_0 = null;
          boolean stackIn_25_1 = false;
          int stackIn_34_0 = 0;
          boolean stackIn_45_0 = false;
          boolean stackIn_48_0 = false;
          int stackIn_74_0 = 0;
          int stackIn_85_0 = 0;
          int stackIn_87_0 = 0;
          int stackIn_94_0 = 0;
          int stackIn_97_0 = 0;
          RuntimeException stackIn_100_0 = null;
          StringBuilder stackIn_100_1 = null;
          String stackIn_101_2 = null;
          StringBuilder stackIn_103_1 = null;
          String stackIn_104_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          CharSequence var11 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = CrazyCrystals.field_B;
          try {
            if (FieldValidationState.field_c == null &&
              !ResultScene.pollLoginConnection((byte) -19, param4)) {
              stackIn_4_0 = -1;
              return stackIn_4_0;
            }
            if (param1) {
              field_b = -101;
            }
            if (ScoreTallyRevealPhase.field_k == HighScoreAndQuickChatSupport.field_a) {
              if (param4) {
                var10 = (String) null;
                GameConnectionStage.field_c = SpiderRevealStep.createLoginCredentials(0, false, FriendlyFirePenalty.field_h, param0, (String) null);
              } else {
                GameConnectionStage.field_c = TileScoreTallyStep.createLoginCredentialsFromText(false, param0, param1, param2);
              }
              HighScoreNameEntry.field_f.position = 0;
              HighScoreNameEntry.field_f.writeByte(true, 14);
              HighScoreNameEntry.field_f.writeByte(true, GameConnectionStage.field_c.getLoginRequestType(0).field_b);
              HighScoreTableRequest.flushGameConnectionOutput(-1, (byte) -48);
              ScoreTallyRevealPhase.field_k = CheckboxWidget.field_F;
            }
            if (ScoreTallyRevealPhase.field_k == CheckboxWidget.field_F &&
              PlayerTileEntity.tryReadGameConnectionBytes(1, (byte) 50)) {
              var6_int = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
              ConfirmedEmailAvailabilityValidator.field_n.position = 0;
              if (var6_int == 0) {
                ScoreTallyRevealPhase.field_k = SecondCrystalRevealStep.field_j;
              } else {
                FullscreenNoticeType.field_b = var6_int;
                AccountDialogActions.field_b = -1;
                ScoreTallyRevealPhase.field_k = GameCanvas.field_a;
              }
            }
            if (ScoreTallyRevealPhase.field_k == SecondCrystalRevealStep.field_j &&
              PlayerTileEntity.tryReadGameConnectionBytes(8, (byte) 90)) {
              stackIn_24_0 = ConfirmedEmailAvailabilityValidator.field_n;
              stackIn_25_1 = !(param1);
              CipherPacketBuffer.field_m = ((CipherPacketBuffer) (Object) stackIn_24_0).readLong(stackIn_25_1);
              ConfirmedEmailAvailabilityValidator.field_n.position = 0;
              LoginPacketSupport.writeLoginHandshakePacket(param4, (byte) 75, GameConnectionStage.field_c, param3, param5);
              ScoreTallyRevealPhase.field_k = ImageProducerRasterBuffer.field_k;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ImageProducerRasterBuffer.field_k == ScoreTallyRevealPhase.field_k &&
              PlayerTileEntity.tryReadGameConnectionBytes(1, (byte) -70)) {
              var6_intLifetime1 = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
              FullscreenNoticeType.field_b = var6_intLifetime1;
              NetworkArchiveRequest.field_r = null;
              ConfirmedEmailAvailabilityValidator.field_n.position = 0;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  AccountDialogActions.field_b = -1;
                  ScoreTallyRevealPhase.field_k = GameCanvas.field_a;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  GameLoginHandshake.closeGameSocket(4);
                  SurvivalBonus.field_g = false;
                  stackIn_34_0 = var6_intLifetime1;
                  return stackIn_34_0;
                }
              }
              if (decompiledFrameRemainder0) {
                ScoreTallyRevealPhase.field_k = TeleportParticleOverlay.field_y;
                AccountDialogActions.field_b = -1;
              }
            }
            if (TeleportParticleOverlay.field_y == ScoreTallyRevealPhase.field_k &&
              ModalDialogHost.pollIncomingPacketPayload((byte) 60)) {
              FriendlyFirePenalty.field_h = ConfirmedEmailAvailabilityValidator.field_n.readLong(true);
              MembershipBenefitsMenu.field_h = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
              ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
              DelayedIncomingPacket.field_l = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedShort((byte) -7);
              var6 = ConfirmedEmailAvailabilityValidator.field_n.readNullableString(0);
              var7 = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
              if ((var7 & 1) != 0) {
                ClientSessionPacketSupport.storeReceivedClientSeed(65);
              }
              if (!param4) {
                stackIn_45_0 = ((4 & var7) != 0);
                BufferedRandomAccessFile.field_j = stackIn_45_0;
                stackIn_48_0 = ((8 & var7) != 0);
                NameCheckAndPixelEffects.field_b = stackIn_48_0;
                if (!NameCheckAndPixelEffects.field_b) {
                }
              }
              if (SpiderSpritesAndMenuText.field_b) {
                ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
                ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
                ConfirmedEmailAvailabilityValidator.field_n.readInt((byte) -29);
                SecondCrystalTallyStep.field_f = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedShort((byte) -7);
                SecondaryIntrusiveDeque.field_f = new byte[SecondCrystalTallyStep.field_f];
                for (var8 = 0; var8 < SecondCrystalTallyStep.field_f; var8++) {
                  SecondaryIntrusiveDeque.field_f[var8] = ConfirmedEmailAvailabilityValidator.field_n.readByte((byte) 113);
                }
              }
              SessionMenuAndScoreState.field_g = ConfirmedEmailAvailabilityValidator.field_n.readString(119);
              var11 = (CharSequence) ((Object) SessionMenuAndScoreState.field_g);
              ArchiveProvider.field_b = LevelLostExitPhase.normalizeDisplayName(60136, var11);
              ProgressDialog.field_V = ConfirmedEmailAvailabilityValidator.field_n.readUnsignedByte(255);
              ScoreTallyRevealPhase.field_k = LevelCompleteEntrancePhase.field_h;
              if (GameConnectionStage.field_c.getLoginRequestType(0) == CheckboxWidget.field_C) {
                AccountFlowAndDeathAnimationSupport.field_d.rememberLoginMethod(1, FirstTryBonus.getActiveApplet((byte) -20));
              } else {
                if (GameConnectionStage.field_c.getLoginRequestType(0) == PlayerExplosionAnimation.field_n) {
                  ClientErrorReporter.field_c.rememberLoginMethod(1, FirstTryBonus.getActiveApplet((byte) -20));
                }
              }
              SurvivalBonus.field_g = false;
              if (var6 != null) {
                WhirlpoolHasher.writeAppletSettingsCookie(-77, var6, FirstTryBonus.getActiveApplet((byte) -20));
              }
              if (DelayedIncomingPacket.field_l <= 0 &&
                !BufferedRandomAccessFile.field_j) {
                try {
                  JavaScriptBridge.callWithoutArguments(FirstTryBonus.getActiveApplet((byte) -20), "unzap", -115);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(-3729, "zap", FirstTryBonus.getActiveApplet((byte) -20), new Object[]{DiskCacheWorker.decodeBase37DisplayName(37, FriendlyFirePenalty.field_h)});
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (DelayedIncomingPacket.field_l > 0) {
                ByteStorageAndMenuSupport.field_d = true;
              }
              HighScoreNameEntry.field_f.setCipherSeed(WallTile.field_r, true);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                WallTile.field_r[var8Lifetime1] = WallTile.field_r[var8Lifetime1] + 50;
              }
              ConfirmedEmailAvailabilityValidator.field_n.setCipherSeed(WallTile.field_r, true);
              stackIn_74_0 = FullscreenNoticeType.field_b;
              return stackIn_74_0;
            }
            if (GameCanvas.field_a == ScoreTallyRevealPhase.field_k &&
              ModalDialogHost.pollIncomingPacketPayload((byte) 60)) {
              GameLoginHandshake.closeGameSocket(4);
              if (FullscreenNoticeType.field_b == 7 &&
                !SurvivalBonus.field_g) {
                SurvivalBonus.field_g = true;
                stackIn_87_0 = -1;
                return stackIn_87_0;
              }
              if (FullscreenNoticeType.field_b == 7) {
                FullscreenNoticeType.field_b = 3;
              }
              MainMenu.field_j = ConfirmedEmailAvailabilityValidator.field_n.readString(123);
              SurvivalBonus.field_g = false;
              stackIn_85_0 = FullscreenNoticeType.field_b;
              return stackIn_85_0;
            }
            if (FieldValidationState.field_c == null) {
              if (SurvivalBonus.field_g) {
                if (30000L < ScrollArrowButton.getMillisSinceGameSocketRead(-1322)) {
                  MainMenu.field_j = MouseWheelInput.field_f;
                } else {
                  MainMenu.field_j = MainMenu.field_k;
                }
                SurvivalBonus.field_g = false;
                stackIn_94_0 = 3;
                return stackIn_94_0;
              }
              var6_intLifetime2 = LevelLostExitPhase.field_j;
              LevelLostExitPhase.field_j = ScoreTallyRevealPhase.field_l;
              ScoreTallyRevealPhase.field_l = var6_intLifetime2;
              SurvivalBonus.field_g = true;
            }
            stackIn_97_0 = -1;
            return stackIn_97_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_100_0 = var6_ref;
            stackIn_100_1 = new StringBuilder().append("jj.C(");
            if (param0 == null) {
              stackIn_101_2 = "null";
            } else {
              stackIn_101_2 = "{...}";
            }
            stackIn_103_1 = ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_100_0), ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -60 % ((-53 - param0) / 42);
        field_c = null;
        field_a = null;
    }

    static {
    }
}
