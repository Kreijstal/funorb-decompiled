/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusIcon extends InteractiveWidget {
    static SimpleDisplayAndRendererFeatureState field_x;
    private FieldValidator field_w;
    private int field_y;

    final boolean takeFocus(UiWidget param0, byte param1) {
        String stackIn_7_2 = null;
        try {
          if (param1 == -42) {
            return false;
          }
          this.getTooltipText((byte) 100);
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var3;
          StringBuilder stackIn_6_1 = new StringBuilder().append("pi.U(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 4096) {
          field_x = (SimpleDisplayAndRendererFeatureState) null;
        }
        field_x = null;
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        int var11 = AceOfSkies.obfuscationControl ? 1 : 0;
        super.drawWidget((byte) 125, param1, param2, param3);
        if (param1 != 0) {
          return;
        }
        int var5 = (this.field_q >> 1) + (param3 + this.field_p);
        int var6 = (this.field_n >> 1) + param2 + this.field_h;
        AccountValidationOutcome var8 = this.field_w.getValidationStatus(true);
        if (param0 < 64) {
          UiWidget var12 = (UiWidget) null;
          this.takeFocus((UiWidget) null, (byte) -125);
        }
        if (HardwareOpenGlRenderer.field_Pc != var8 &&
          LoginPanel.field_t != var8) {
          if (var8 == InstructionsAndAccountPromptText.field_a) {
            Sprite var13 = LoginIdentifierKind.field_c[2];
            var13.drawAdditive(var5 - (var13.width >> 1), -(var13.height >> 1) + var6, 256);
            return;
          }
          if (OpenGlVolumeTextureData.field_a != var8) {
            return;
          }
          Sprite var14 = LoginIdentifierKind.field_c[1];
          var14.drawAdditive(-(var14.width >> 1) + var5, var6 - (var14.height >> 1), 256);
          return;
        }
        Sprite var15 = LoginIdentifierKind.field_c[0];
        int var9 = var15.fullWidth << 1;
        int var10 = var15.fullHeight << 1;
        if (IndexBufferBinding.field_c != null &&
          IndexBufferBinding.field_c.width >= var9 &&
          var10 <= IndexBufferBinding.field_c.height) {
          ProxySocketConnector.bindSpriteAsRasterTarget(IndexBufferBinding.field_c, -14492);
          SoftwareRasterizer.clearFramebuffer();
        } else {
          IndexBufferBinding.field_c = new Sprite(var9, var10);
          ProxySocketConnector.bindSpriteAsRasterTarget(IndexBufferBinding.field_c, -14492);
        }
        var15.drawRotatedAbout(112, 144, var15.fullWidth << 4, var15.fullHeight << 4, -this.field_y << 10, 4096);
        FramedTextFieldPainter.popSoftwareRasterState(2765);
        IndexBufferBinding.field_c.drawAdditive(var5 - var15.fullWidth, -var15.fullHeight + var6, 256);
        return;
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        try {
          this.field_y = this.field_y + 1;
          super.updatePointer((byte) 67, param1, param2, param3);
          if (param0 <= 13) {
            ValidationStatusIcon.clearStaticReferences(-28);
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "pi.S(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final String getTooltipText(byte param0) {
        if (this.field_g) {
          return this.field_w.getValidationMessage(true);
        }
        if (param0 <= -41) {
          return null;
        }
        this.field_y = 87;
        return null;
    }

    final static int pollLoginHandshake(int param0, String param1, int param2, boolean param3, String param4, boolean param5) {
        try {
          String stackIn_99_2 = null;
          String stackIn_102_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var8_ref_Throwable = null;
          int var9 = AceOfSkies.obfuscationControl ? 1 : 0;
          try {
            if (MidiNote.field_l == null &&
              !QueuedGameValueRequest.pollLoginSocketConnection((byte) 82, param5)) {
              int stackIn_5_0 = -1;
              return stackIn_5_0;
            }
            if (KeyboardIconAndPasswordTextState.field_b == ArchiveLoadingProgress.field_f) {
              if (!param5) {
                AccountRequestState.field_a = LoginCredentialsAndLogoAudio.createLoginCredentialsFromText(param4, false, param1, false);
              } else {
                String var10 = (String) null;
                AccountRequestState.field_a = WhirlpoolHasher.createLoginCredentials(false, (String) null, param4, OpenGlTextureCombineMode.field_b, true);
              }
              LegacyOpenGlCubeTexture.outgoingPacket.position = 0;
              LegacyOpenGlCubeTexture.outgoingPacket.writeByte(param2 - 1336879960, 14);
              LegacyOpenGlCubeTexture.outgoingPacket.writeByte(-1336879960, AccountRequestState.field_a.getCredentialKind(param2 ^ -69).field_c);
              AccountServiceResult.flushOutgoingGamePackets(param2 - 21, -1);
              ArchiveLoadingProgress.field_f = CanvasListenerRegistration.field_a;
            }
            if (ArchiveLoadingProgress.field_f == CanvasListenerRegistration.field_a &&
              RasterStateSnapshot.pollIncomingBytes(1, true)) {
              int var6_int = IntKeyLookup.incomingPacket.readUnsignedByte(117);
              if (0 == var6_int) {
                ArchiveLoadingProgress.field_f = DialogFontAndRenderState.field_a;
              } else {
                ArchiveLoadingProgress.field_f = OpenGlTurbulenceVolume.field_u;
                TooltipTimingAndCalendarState.field_b = var6_int;
                ArchiveRequest.field_s = -1;
              }
              IntKeyLookup.incomingPacket.position = 0;
            }
            if (DialogFontAndRenderState.field_a == ArchiveLoadingProgress.field_f &&
              RasterStateSnapshot.pollIncomingBytes(8, true)) {
              FixedPointOrientationSupport.field_a = IntKeyLookup.incomingPacket.readLong((byte) 90);
              IntKeyLookup.incomingPacket.position = 0;
              AceOfSkies.writeLoginRequest(param0, param5, AccountRequestState.field_a, param3, -12209);
              ArchiveLoadingProgress.field_f = CacheReference.field_o;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ArchiveLoadingProgress.field_f == CacheReference.field_o &&
              RasterStateSnapshot.pollIncomingBytes(1, true)) {
              int var6_intLifetime1 = IntKeyLookup.incomingPacket.readUnsignedByte(param2 ^ 63);
              ClientInputSnapshot.field_b = null;
              TooltipTimingAndCalendarState.field_b = var6_intLifetime1;
              IntKeyLookup.incomingPacket.position = 0;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (8 != var6_intLifetime1) {
                  ArchiveLoadingProgress.field_f = OpenGlTurbulenceVolume.field_u;
                  ArchiveRequest.field_s = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ClientTimingAndSocketCleanupState.closeGameSocket(true);
                  AccountResultAndClientResetState.field_d = false;
                  int stackIn_29_0 = var6_intLifetime1;
                  return stackIn_29_0;
                }
              }
              if (decompiledFrameRemainder0) {
                ArchiveLoadingProgress.field_f = ScorchMark.field_a;
                ArchiveRequest.field_s = -1;
              }
            }
            if (ScorchMark.field_a == ArchiveLoadingProgress.field_f &&
              DisplayMode.ensureIncomingPacketPayload(0)) {
              OpenGlTextureCombineMode.field_b = IntKeyLookup.incomingPacket.readLong((byte) -87);
              PasswordInstructionsAndReloadLabels.field_d = IntKeyLookup.incomingPacket.readUnsignedByte(37);
              IntKeyLookup.incomingPacket.readUnsignedByte(param2 ^ 103);
              SimpleDisplayAndRendererFeatureState.field_a = IntKeyLookup.incomingPacket.readUnsignedShort((byte) 0);
              String var11 = IntKeyLookup.incomingPacket.readNullableString((byte) -122);
              int var7 = IntKeyLookup.incomingPacket.readUnsignedByte(118);
              if (0 != (1 & var7)) {
                Bullet.persistSessionSeedBytes(param2 + 0);
              }
              if (!param5) {
                boolean stackIn_41_0 = ((var7 & 8) != 0);
                MusicPatchPcmStream.field_j = stackIn_41_0;
                boolean stackIn_44_0 = ((var7 & 4) != 0);
                OpenGlWaterFogVertexEffect.field_k = stackIn_44_0;
                if (!MusicPatchPcmStream.field_j) {
                }
              }
              if (HighscoreNameEntry.field_a) {
                IntKeyLookup.incomingPacket.readUnsignedByte(-83);
                IntKeyLookup.incomingPacket.readUnsignedByte(105);
                IntKeyLookup.incomingPacket.readInt((byte) 123);
                ArchiveRequest.field_r = IntKeyLookup.incomingPacket.readUnsignedShort((byte) 0);
                TitleFontSpriteDataState.field_c = new byte[ArchiveRequest.field_r];
                for (int var8 = 0; ArchiveRequest.field_r > var8; var8++) {
                  TitleFontSpriteDataState.field_c[var8] = IntKeyLookup.incomingPacket.readByte(0);
                }
              }
              PasswordEmailWarningState.playerDisplayName = IntKeyLookup.incomingPacket.readNullTerminatedText(-17883);
              CharSequence var12 = (CharSequence) ((Object) PasswordEmailWarningState.playerDisplayName);
              HardwareUnlitEffect.normalizedPlayerName = RendererContextState.normalizePlayerName(param2 ^ 127, var12);
              ArchiveNetworkClient.field_c = IntKeyLookup.incomingPacket.readUnsignedByte(param2 ^ -95);
              ArchiveLoadingProgress.field_f = ArchiveSourceManager.field_e;
              if (AccountRequestState.field_a.getCredentialKind(-78) == SteeringMode.field_a) {
                ViewportSizingController.field_k.rememberLoginMethod(EditableTextField.getActiveApplet(param2 + 113), (byte) 125);
              } else if (AccountRequestState.field_a.getCredentialKind(-87) == QueuedBinaryRequest.field_e) {
                FramePresentationException.field_f.rememberLoginMethod(EditableTextField.getActiveApplet(111), (byte) 8);
              }
              AccountResultAndClientResetState.field_d = false;
              if (var11 != null) {
                RendererPointLight.writeAppletSettingsCookie((byte) -122, EditableTextField.getActiveApplet(123), var11);
              }
              if (SimpleDisplayAndRendererFeatureState.field_a <= 0 &&
                !OpenGlWaterFogVertexEffect.field_k) {
                try {
                  JavaScriptBridge.callWithoutArguments("unzap", (byte) -108, EditableTextField.getActiveApplet(115));
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments("zap", -15201, new Object[]{BufferedSocket.decodeBase37DisplayName(OpenGlTextureCombineMode.field_b, 28304)}, EditableTextField.getActiveApplet(119));
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (SimpleDisplayAndRendererFeatureState.field_a > 0) {
                ClientTimingAndSocketCleanupState.field_h = true;
              }
              LegacyOpenGlCubeTexture.outgoingPacket.initializeOpcodeCipher(true, EditableTextField.field_w);
              for (int var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                EditableTextField.field_w[var8Lifetime1] = EditableTextField.field_w[var8Lifetime1] + 50;
              }
              IntKeyLookup.incomingPacket.initializeOpcodeCipher(true, EditableTextField.field_w);
              int stackIn_70_0 = TooltipTimingAndCalendarState.field_b;
              return stackIn_70_0;
            }
            if (param2 != 0) {
              field_x = (SimpleDisplayAndRendererFeatureState) null;
            }
            if (ArchiveLoadingProgress.field_f == OpenGlTurbulenceVolume.field_u &&
              DisplayMode.ensureIncomingPacketPayload(0)) {
              ClientTimingAndSocketCleanupState.closeGameSocket(true);
              if (TooltipTimingAndCalendarState.field_b == 7 &&
                !AccountResultAndClientResetState.field_d) {
                AccountResultAndClientResetState.field_d = true;
                int stackIn_84_0 = -1;
                return stackIn_84_0;
              }
              if (7 == TooltipTimingAndCalendarState.field_b) {
                TooltipTimingAndCalendarState.field_b = 3;
              }
              HardwareRenderSprite.field_m = IntKeyLookup.incomingPacket.readNullTerminatedText(-17883);
              AccountResultAndClientResetState.field_d = false;
              int stackIn_82_0 = TooltipTimingAndCalendarState.field_b;
              return stackIn_82_0;
            }
            if (null == MidiNote.field_l) {
              if (AccountResultAndClientResetState.field_d) {
                if (30000L < ModalDialog.getElapsedClientMillis(-1)) {
                  HardwareRenderSprite.field_m = DisplayMode.field_c;
                } else {
                  HardwareRenderSprite.field_m = CheckboxPainter.field_b;
                }
                AccountResultAndClientResetState.field_d = false;
                int stackIn_93_0 = 3;
                return stackIn_93_0;
              }
              int var6_intLifetime2 = FlightGameAndAccountPacketState.field_b;
              FlightGameAndAccountPacketState.field_b = ArchiveLoadingProgress.field_h;
              ArchiveLoadingProgress.field_h = var6_intLifetime2;
              AccountResultAndClientResetState.field_d = true;
            }
            int stackIn_95_0 = -1;
            return stackIn_95_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            RuntimeException var6 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_98_0 = var6;
            StringBuilder stackIn_98_1 = new StringBuilder().append("pi.V(").append(param0).append(',');
            if (param1 == null) {
              stackIn_99_2 = "null";
            } else {
              stackIn_99_2 = "{...}";
            }
            StringBuilder stackIn_101_1 = ((StringBuilder) (Object) stackIn_98_1).append(stackIn_99_2).append(',').append(param2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_102_2 = "null";
            } else {
              stackIn_102_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_98_0), ((StringBuilder) (Object) stackIn_101_1).append(stackIn_102_2).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    ValidationStatusIcon(FieldValidator param0) {
        try {
          this.field_w = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "pi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_x = new SimpleDisplayAndRendererFeatureState();
    }
}
