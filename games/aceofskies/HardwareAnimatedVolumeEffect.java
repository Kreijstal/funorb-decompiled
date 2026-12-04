/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareAnimatedVolumeEffect extends RenderEffect {
    private float field_h;
    static SoftwareViewportPanel field_g;
    static Sprite[] field_i;
    private HardwareWaterTextureResources field_f;

    final void disableEffect(boolean param0) {
        this.field_b.setActiveTextureStage(1, (byte) 106);
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, param0, ModulateTextureOperationState.field_a);
        this.field_b.setTextureColorSource((byte) 122, 0, CipherPacketBuffer.field_p);
        this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        this.field_b.setStageTextureCoordinateIndex(1, (byte) -99);
        this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
        this.field_b.setActiveTextureStage(0, (byte) 57);
        this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
    }

    HardwareAnimatedVolumeEffect(HardwareRenderer param0, HardwareWaterTextureResources param1) {
        super(param0);
        this.field_h = 0.0f;
        try {
          this.field_f = param1;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "u.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, true, Bzip2State.field_C);
        if (param0) {
          this.updateEffectTextureTransform(6);
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        this.field_b.setActiveTextureStage(1, (byte) 41);
        this.field_b.setActiveTextureCombineOperations(OpenGlEnvironmentWaterEffect.field_j, true, Bzip2State.field_C);
        if (param1 < 2) {
          this.field_h = -0.11807350814342499f;
        }
        this.field_b.setTextureColorArgument(true, 0, true, CipherPacketBuffer.field_p, false);
        this.field_b.setTextureAlphaSource(ArchiveNetworkClient.field_i, 0, 0);
        this.field_b.setStageTextureCoordinateIndex(0, (byte) -86);
        this.field_b.setActiveTextureStage(0, (byte) 127);
        this.field_b.setTextureFactorColor((byte) -74, -16777216);
        this.field_b.setTextureAlphaSource(GameKeyHandler.field_a, 0, 0);
        this.updateEffectTextureTransform(18580);
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 != 1786747298) {
          HardwareTexture var6 = (HardwareTexture) null;
          this.bindEffectTexture(-79, -84, (HardwareTexture) null);
        }
        this.field_b.setActiveTextureStage(1, (byte) 111);
        if ((128 & param1) != 0) {
          this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
        } else if ((1 & param2) != 1) {
          if (!this.field_f.field_e) {
            this.field_b.setActiveTextureBinding(this.field_f.field_i[0], -9135);
          } else {
            this.field_b.setActiveTextureBinding(this.field_f.field_f, -9135);
          }
        } else if (this.field_f.field_e) {
          this.field_h = (float)(this.field_b.field_r % 4000) / 4000.0f;
          this.field_b.setActiveTextureBinding(this.field_f.field_f, -9135);
        } else {
          int var4 = this.field_b.field_r % 4000 * 16 / 4000;
          this.field_b.setActiveTextureBinding(this.field_f.field_i[var4], -9135);
        }
        this.field_b.setActiveTextureStage(0, (byte) 44);
    }

    final static int pollAccountRequest(LoginIdentifierInput param0, int param1, String param2, boolean param3, int param4, int param5, LoginIdentifierInput param6) {
        String stackIn_12_2 = null;
        String stackIn_15_2 = null;
        String stackIn_70_2 = null;
        String stackIn_73_2 = null;
        String stackIn_76_2 = null;
        int var9 = 0;
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          String var14 = param6.getIdentifierText(-17233);
          String var8 = param0.getIdentifierText(-17233);
          if (MidiNote.field_l == null &&
            !QueuedGameValueRequest.pollLoginSocketConnection((byte) -116, false)) {
            int stackIn_5_0 = -1;
            return stackIn_5_0;
          }
          if (ArchiveLoadingProgress.field_f == KeyboardIconAndPasswordTextState.field_b) {
            LegacyOpenGlCubeTexture.outgoingPacket.position = 0;
            StrongCacheReference.field_r = null;
            if (param2 != null) {
              var9 = 0;
              HardwareVertexLayout.field_c.position = 0;
              if (param3) {
                var9 = var9 | 1;
              }
              HardwareVertexLayout.field_c.writeInt((byte) 113, OpenGlMaterialEffectManager.field_h.nextInt());
              HardwareVertexLayout.field_c.writeInt((byte) 115, OpenGlMaterialEffectManager.field_h.nextInt());
              HardwareVertexLayout.field_c.writePrefixedString(false, var14);
              HardwareVertexLayout.field_c.writePrefixedString(false, var8);
              CharSequence var15 = (CharSequence) ((Object) param2);
              HardwareVertexLayout.field_c.writePrefixedString(false, ArchiveProvider.sanitizeAsciiAccountName((byte) -81, var15));
              HardwareVertexLayout.field_c.writeShort(param1, 23385);
              HardwareVertexLayout.field_c.writeByte(-1336879960, param5);
              HardwareVertexLayout.field_c.writeByte(-1336879960, var9);
              LegacyOpenGlCubeTexture.outgoingPacket.writeByte(-1336879960, 18);
              LegacyOpenGlCubeTexture.outgoingPacket.position = LegacyOpenGlCubeTexture.outgoingPacket.position + 2;
              int var10 = LegacyOpenGlCubeTexture.outgoingPacket.position;
              String var11_ref_String = RendererTransform.readSavedAppletSettings(EditableTextField.getActiveApplet(108), false);
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              LegacyOpenGlCubeTexture.outgoingPacket.writeString(-117, var11_ref_String);
              ScorchSpriteDataState.writeRsaPacketPayload(FloatFramebufferEffect.field_j, UpdateConnectionTextAndLoginModulus.field_a, LegacyOpenGlCubeTexture.outgoingPacket, HardwareVertexLayout.field_c, 92);
              LegacyOpenGlCubeTexture.outgoingPacket.backpatchShortLength(false, LegacyOpenGlCubeTexture.outgoingPacket.position - var10);
            } else {
              HardwareVertexLayout.field_c.position = 0;
              HardwareVertexLayout.field_c.writeInt((byte) 88, OpenGlMaterialEffectManager.field_h.nextInt());
              HardwareVertexLayout.field_c.writeInt((byte) 23, OpenGlMaterialEffectManager.field_h.nextInt());
              PacketBuffer stackIn_11_0 = HardwareVertexLayout.field_c;
              boolean stackIn_11_1 = false;
              if (param6.shouldSubmitIdentifier(-109)) {
                stackIn_12_2 = var14;
              } else {
                stackIn_12_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_11_0).writePrefixedString(stackIn_11_1, stackIn_12_2);
              PacketBuffer stackIn_14_0 = HardwareVertexLayout.field_c;
              boolean stackIn_14_1 = false;
              if (!param0.shouldSubmitIdentifier(-103)) {
                stackIn_15_2 = "";
              } else {
                stackIn_15_2 = var8;
              }
              ((PacketBuffer) (Object) stackIn_14_0).writePrefixedString(stackIn_14_1, stackIn_15_2);
              LegacyOpenGlCubeTexture.outgoingPacket.writeByte(-1336879960, 16);
              LegacyOpenGlCubeTexture.outgoingPacket.position = LegacyOpenGlCubeTexture.outgoingPacket.position + 1;
              var9 = LegacyOpenGlCubeTexture.outgoingPacket.position;
              ScorchSpriteDataState.writeRsaPacketPayload(FloatFramebufferEffect.field_j, UpdateConnectionTextAndLoginModulus.field_a, LegacyOpenGlCubeTexture.outgoingPacket, HardwareVertexLayout.field_c, 78);
              LegacyOpenGlCubeTexture.outgoingPacket.patchByteLength(LegacyOpenGlCubeTexture.outgoingPacket.position - var9, (byte) 85);
            }
            AccountServiceResult.flushOutgoingGamePackets(-37, -1);
            ArchiveLoadingProgress.field_f = RendererAuxiliaryCacheEntry.field_h;
          }
          if (RendererAuxiliaryCacheEntry.field_h == ArchiveLoadingProgress.field_f &&
            RasterStateSnapshot.pollIncomingBytes(1, true)) {
            int var9Lifetime1 = IntKeyLookup.incomingPacket.readUnsignedByte(78);
            IntKeyLookup.incomingPacket.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              ArchiveLoadingProgress.field_f = OpenGlUnderwaterEffect.field_m;
              OpenGlWaterReflectionEffect.field_j = new String[-100 + var9Lifetime1];
            } else {
              if (var9Lifetime1 == 248) {
                HardwareNormalCubeMapEffect.setAppletStartupMarker(26099, EditableTextField.getActiveApplet(112));
                HardwareRenderSprite.field_m = RasterStateSnapshot.field_h;
                ClientTimingAndSocketCleanupState.closeGameSocket(true);
                AccountResultAndClientResetState.field_d = false;
                int stackIn_35_0 = var9Lifetime1;
                return stackIn_35_0;
              }
              if (var9Lifetime1 == 99) {
                RasterStateSnapshot.pollIncomingBytes(QuickChatPhraseArchive.getAccountBooleanReplyLength(1), true);
                StrongCacheReference.field_r = new Boolean(AccountDialogInputState.readBooleanByte(true, IntKeyLookup.incomingPacket));
                IntKeyLookup.incomingPacket.position = 0;
              } else {
                ArchiveRequest.field_s = -1;
                ArchiveLoadingProgress.field_f = LoginIdentifierInput.field_a;
                TooltipTimingAndCalendarState.field_b = var9Lifetime1;
              }
            }
          }
          if (ArchiveLoadingProgress.field_f == OpenGlUnderwaterEffect.field_m) {
            int var9Lifetime2 = 2;
            if (RasterStateSnapshot.pollIncomingBytes(var9Lifetime2, true)) {
              int var10Lifetime1 = IntKeyLookup.incomingPacket.readUnsignedShort((byte) 0);
              IntKeyLookup.incomingPacket.position = 0;
              if (RasterStateSnapshot.pollIncomingBytes(var10Lifetime1, true)) {
                int var11 = OpenGlWaterReflectionEffect.field_j.length;
                for (int var12 = 0; var11 > var12; var12++) {
                  OpenGlWaterReflectionEffect.field_j[var12] = IntKeyLookup.incomingPacket.readPrefixedString((byte) 77);
                }
                ClientTimingAndSocketCleanupState.closeGameSocket(true);
                AccountResultAndClientResetState.field_d = false;
                int stackIn_45_0 = 100 + var11;
                return stackIn_45_0;
              }
            }
          }
          if (LoginIdentifierInput.field_a == ArchiveLoadingProgress.field_f &&
            DisplayMode.ensureIncomingPacketPayload(0)) {
            if (TooltipTimingAndCalendarState.field_b == 255) {
              String var9_ref_String = IntKeyLookup.incomingPacket.readNullableString((byte) -109);
              if (var9_ref_String != null) {
                RendererPointLight.writeAppletSettingsCookie((byte) -125, EditableTextField.getActiveApplet(118), var9_ref_String);
              }
            } else {
              HardwareRenderSprite.field_m = IntKeyLookup.incomingPacket.readNullTerminatedText(-17883);
            }
            ClientTimingAndSocketCleanupState.closeGameSocket(true);
            AccountResultAndClientResetState.field_d = false;
            int stackIn_55_0 = TooltipTimingAndCalendarState.field_b;
            return stackIn_55_0;
          }
          if (MidiNote.field_l == null) {
            if (AccountResultAndClientResetState.field_d) {
              if (ModalDialog.getElapsedClientMillis(-1) <= 30000L) {
                HardwareRenderSprite.field_m = CheckboxPainter.field_b;
              } else {
                HardwareRenderSprite.field_m = DisplayMode.field_c;
              }
              AccountResultAndClientResetState.field_d = false;
              int stackIn_63_0 = 249;
              return stackIn_63_0;
            }
            int var9Lifetime3 = FlightGameAndAccountPacketState.field_b;
            FlightGameAndAccountPacketState.field_b = ArchiveLoadingProgress.field_h;
            ArchiveLoadingProgress.field_h = var9Lifetime3;
            AccountResultAndClientResetState.field_d = true;
          }
          int var9Lifetime4 = 74 % ((-57 - param4) / 47);
          int stackIn_66_0 = -1;
          return stackIn_66_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7 = decompiledCaughtException;
          RuntimeException stackIn_69_0 = var7;
          StringBuilder stackIn_69_1 = new StringBuilder().append("u.E(");
          if (param0 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          StringBuilder stackIn_72_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          StringBuilder stackIn_75_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_69_0), ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(')').toString());
        }
    }

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        try {
          if (param1 <= 66) {
            HardwareAnimatedVolumeEffect.sampleFixedPointCosine(97, 109);
          }
          this.field_b.setActiveTextureBinding(param2, -9135);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "u.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          return true;
        }
        return this.field_f.hasWaterNoiseTextures(false);
    }

    final static int sampleFixedPointCosine(int param0, int param1) {
        if (param0 > -106) {
          field_g = (SoftwareViewportPanel) null;
        }
        param1 = param1 & 8191;
        if (param1 < 4096) {
          return param1 >= 2048 ? -FramePresentationException.field_c[param1 - 2048] : FramePresentationException.field_c[-param1 + 2048];
        }
        return 6144 > param1 ? -FramePresentationException.field_c[-param1 + 6144] : FramePresentationException.field_c[-6144 + param1];
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_i = null;
        field_g = null;
    }

    final void updateEffectTextureTransform(int param0) {
        if (param0 != 18580) {
          this.field_h = 1.6919490098953247f;
        }
        if (0 == this.field_b.getActiveTextureStageIndex(7693)) {
          AffineTransform3D var2 = this.field_b.getActiveTextureTransform(100);
          this.field_b.setActiveTextureStage(1, (byte) 89);
          AffineTransform3D var3 = this.field_b.getTextureTransformForActiveStage(param0 ^ 30883);
          var3.copyFrom(var2, true);
          var3.scale(0.125f, 1.0f, 0.125f, 0);
          var3.translate(0.0f, (byte) -125, this.field_h, 0.0f);
          this.field_b.setActiveTextureTransformMode(GameAudioAndLoadingImageState.field_a, (byte) 123);
          this.field_b.setActiveTextureStage(0, (byte) 111);
        }
    }

    static {
    }
}
