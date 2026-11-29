/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshMaterial {
    int field_b;
    static IntrusiveDeque field_d;
    private static ClientProtocolPhase field_a;
    static String field_c;

    final static String getAccountNameValidationError(CharSequence param0, int param1, boolean param2) {
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        CharSequence var6 = null;
        String stackIn_3_0 = null;
        String stackIn_11_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = Main.field_T;
        try {
          var3 = EmailLoginCredentials.getDisplayNameFormatError(false, param0, param2);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          if (param1 != -30773) {
            var6 = (CharSequence) null;
            MeshMaterial.getAccountNameValidationError((CharSequence) null, 19, false);
          }
          var4 = 0;
          while (true) {
            if (var4 >= param0.length()) {
              return null;
            }
            if (ReflectionCheckRequest.isAllowedAccountNameCharacter(true, param0.charAt(var4))) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_11_0 = AccountScreenAndDateResources.field_a;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_16_0 = var3_ref;
          stackIn_16_1 = new StringBuilder().append("ha.C(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static int advanceGameLoginHandshake(boolean param0, String param1, int param2, boolean param3, int param4, String param5) {
        try {
          int stackIn_6_0 = 0;
          int stackIn_29_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          int stackIn_73_0 = 0;
          int stackIn_79_0 = 0;
          int stackIn_84_0 = 0;
          int stackIn_95_0 = 0;
          int stackIn_97_0 = 0;
          RuntimeException stackIn_100_0 = null;
          StringBuilder stackIn_100_1 = null;
          String stackIn_101_2 = null;
          StringBuilder stackIn_103_1 = null;
          String stackIn_104_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          RuntimeException var6 = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          String var10 = null;
          String var11 = null;
          CharSequence var12 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = Main.field_T;
          try {
            if (null == GameConnectionState.field_j &&
              !DisplayMode.pollGameSocketConnection(113, param3)) {
              stackIn_6_0 = -1;
              return stackIn_6_0;
            }
            if (ByteArrayStore.field_a == ClientRequestAndOverlayState.field_b) {
              if (param3) {
                var10 = (String) null;
                LoginAndSoundState.field_k = AccountServiceResult.createLoginCredentials(-108, false, SecondaryLinkDeque.field_a, (String) null, param1);
              } else {
                LoginAndSoundState.field_k = MarkerSliderRenderer.createLoginCredentialsFromText(param1, param5, (byte) -18, false);
              }
              NetworkArchiveRequest.field_r.position = 0;
              NetworkArchiveRequest.field_r.writeByte(-9469, 14);
              NetworkArchiveRequest.field_r.writeByte(-9469, LoginAndSoundState.field_k.getCredentialType((byte) -24).field_b);
              LoginCredentialType.flushOutgoingGamePackets((byte) -118, -1);
              ClientRequestAndOverlayState.field_b = QuickChatPhraseDefinition.field_q;
            }
            if (ClientRequestAndOverlayState.field_b == QuickChatPhraseDefinition.field_q &&
              OutlinedTextWidgetRenderer.fillIncomingPacketBuffer(1, (byte) 122)) {
              var6_int = EmailFormatValidator.field_j.readUnsignedByte(94);
              if (var6_int == 0) {
                ClientRequestAndOverlayState.field_b = DiskArchiveRequest.field_w;
              } else {
                ClientRequestAndOverlayState.field_b = field_a;
                IncomingPacketState.field_a = -1;
                WeightedCacheEntry.field_l = var6_int;
              }
              EmailFormatValidator.field_j.position = 0;
            }
            if (DiskArchiveRequest.field_w == ClientRequestAndOverlayState.field_b &&
              OutlinedTextWidgetRenderer.fillIncomingPacketBuffer(8, (byte) 127)) {
              MenuTransitionAndSpriteState.field_b = EmailFormatValidator.field_j.readLong(true);
              EmailFormatValidator.field_j.position = 0;
              ResizableModalDialog.writeEncryptedLoginRequest(param4, (byte) -111, param3, LoginAndSoundState.field_k, param0);
              ClientRequestAndOverlayState.field_b = ProgressDialog.field_eb;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ProgressDialog.field_eb == ClientRequestAndOverlayState.field_b &&
              OutlinedTextWidgetRenderer.fillIncomingPacketBuffer(1, (byte) 121)) {
              var6_intLifetime1 = EmailFormatValidator.field_j.readUnsignedByte(34);
              WeightedCacheEntry.field_l = var6_intLifetime1;
              MenuAssetsAndLoginText.field_b = null;
              EmailFormatValidator.field_j.position = 0;
              if (0 != var6_intLifetime1 &&
                1 != var6_intLifetime1) {
                if (var6_intLifetime1 != 8) {
                  IncomingPacketState.field_a = -1;
                  ClientRequestAndOverlayState.field_b = field_a;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  GameConnectionCleanup.closeGameConnection((byte) -126);
                  UiWidget.field_w = false;
                  stackIn_29_0 = var6_intLifetime1;
                  return stackIn_29_0;
                }
              }
              if (decompiledFrameRemainder0) {
                IncomingPacketState.field_a = -1;
                ClientRequestAndOverlayState.field_b = NineSliceFrame.field_a;
              }
            }
            if (ClientRequestAndOverlayState.field_b == NineSliceFrame.field_a &&
              ValidationStatusIcon.readVariablePacketLength(false)) {
              SecondaryLinkDeque.field_a = EmailFormatValidator.field_j.readLong(true);
              NanoFrameTimer.field_f = EmailFormatValidator.field_j.readUnsignedByte(-109);
              EmailFormatValidator.field_j.readUnsignedByte(-103);
              ArchiveIndex.field_c = EmailFormatValidator.field_j.readUnsignedShort((byte) 72);
              var11 = EmailFormatValidator.field_j.readNullableString((byte) 29);
              var7 = EmailFormatValidator.field_j.readUnsignedByte(113);
              if (0 != (var7 & 1)) {
                NameSuggestionsPanel.persistClientRandomSeed((byte) -86);
              }
              if (!param3) {
                stackIn_43_0 = ((var7 & 4) != 0);
                AppletSettings.field_c = stackIn_43_0;
                stackIn_46_0 = ((8 & var7) != 0);
                SoundCache.field_b = stackIn_46_0;
                if (SoundCache.field_b) {
                }
              }
              if (ViewportSizingController.field_m) {
                EmailFormatValidator.field_j.readUnsignedByte(124);
                EmailFormatValidator.field_j.readUnsignedByte(101);
                EmailFormatValidator.field_j.readInt((byte) 125);
                PacketBuffer.field_j = EmailFormatValidator.field_j.readUnsignedShort((byte) 72);
                LeaderboardModeAndSpriteResources.field_d = new byte[PacketBuffer.field_j];
                for (var8 = 0; var8 < PacketBuffer.field_j; var8++) {
                  LeaderboardModeAndSpriteResources.field_d[var8] = EmailFormatValidator.field_j.readByte(true);
                }
              }
              PlayerNameAndInterfaceText.field_c = EmailFormatValidator.field_j.readString(false);
              var12 = (CharSequence) ((Object) PlayerNameAndInterfaceText.field_c);
              ContactListEntry.field_fb = LoginCredentials.normalizeAccountName((byte) 116, var12);
              IntrusiveNode.field_b = EmailFormatValidator.field_j.readUnsignedByte(-117);
              ClientRequestAndOverlayState.field_b = PendingScoreSubmission.field_q;
              if (LoginAndSoundState.field_k.getCredentialType((byte) -24) != StrongCacheEntry.field_o) {
                if (LoginAndSoundState.field_k.getCredentialType((byte) -24) == SectorCacheStore.field_h) {
                  UsernameLoginAndArchiveState.field_e.rememberLoginMethod(PasswordValidator.getActiveApplet(-120), 0);
                }
              } else {
                IntHashTable.field_c.rememberLoginMethod(PasswordValidator.getActiveApplet(-125), 0);
              }
              UiWidget.field_w = false;
              if (var11 != null) {
                UiWidget.writeAppletSettingsCookie(PasswordValidator.getActiveApplet(-128), 0, var11);
              }
              if (ArchiveIndex.field_c <= 0 &&
                !AppletSettings.field_c) {
                try {
                  JavaScriptBridge.callWithoutArguments("unzap", -12151, PasswordValidator.getActiveApplet(-125));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(new Object[]{RasterStateSnapshot.decodeBase37DisplayName(0, SecondaryLinkDeque.field_a)}, "zap", (byte) 111, PasswordValidator.getActiveApplet(-125));
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (ArchiveIndex.field_c > 0) {
                RichTextWidget.field_F = true;
              }
              NetworkArchiveRequest.field_r.setCipherSeed(DialogLayoutAndSpriteOffsets.field_e, 8);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                DialogLayoutAndSpriteOffsets.field_e[var8Lifetime1] = DialogLayoutAndSpriteOffsets.field_e[var8Lifetime1] + 50;
              }
              EmailFormatValidator.field_j.setCipherSeed(DialogLayoutAndSpriteOffsets.field_e, 8);
              stackIn_73_0 = WeightedCacheEntry.field_l;
              return stackIn_73_0;
            }
            if (field_a == ClientRequestAndOverlayState.field_b &&
              ValidationStatusIcon.readVariablePacketLength(false)) {
              GameConnectionCleanup.closeGameConnection((byte) -125);
              if (7 == WeightedCacheEntry.field_l &&
                !UiWidget.field_w) {
                UiWidget.field_w = true;
                stackIn_79_0 = -1;
                return stackIn_79_0;
              }
              if (WeightedCacheEntry.field_l == 7) {
                WeightedCacheEntry.field_l = 3;
              }
              FaceNormal.field_a = EmailFormatValidator.field_j.readString(false);
              UiWidget.field_w = false;
              stackIn_84_0 = WeightedCacheEntry.field_l;
              return stackIn_84_0;
            }
            if (param2 < 7) {
              MeshMaterial.clearStaticReferences(-3);
            }
            if (GameConnectionState.field_j == null) {
              if (UiWidget.field_w) {
                if (AccountUiSupport.getAccountRequestElapsedMillis((byte) 79) > 30000L) {
                  FaceNormal.field_a = ImageProducerRasterBuffer.field_k;
                } else {
                  FaceNormal.field_a = FaceNormal.field_f;
                }
                UiWidget.field_w = false;
                stackIn_95_0 = 3;
                return stackIn_95_0;
              }
              var6_intLifetime2 = MouseInputHandler.field_e;
              MouseInputHandler.field_e = AccountNameAvailabilityValidator.field_l;
              UiWidget.field_w = true;
              AccountNameAvailabilityValidator.field_l = var6_intLifetime2;
            }
            stackIn_97_0 = -1;
            return stackIn_97_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_100_0 = var6;
            stackIn_100_1 = new StringBuilder().append("ha.B(").append(param0).append(',');
            if (param1 == null) {
              stackIn_101_2 = "null";
            } else {
              stackIn_101_2 = "{...}";
            }
            stackIn_103_1 = ((StringBuilder) (Object) stackIn_100_1).append(stackIn_101_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_100_0), ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -98) {
          field_c = (String) null;
        }
        field_a = null;
        field_d = null;
        field_c = null;
    }

    static {
        field_d = new IntrusiveDeque();
        field_a = new ClientProtocolPhase();
        field_c = "Please check if address is correct";
    }
}
