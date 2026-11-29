/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GuestPlayConfirmationForm extends DequeWidgetContainer implements WidgetActivationListener {
    private InteractiveWidget field_I;
    private InteractiveWidget field_J;
    static int field_H;
    static RgbSprite field_G;
    private InteractiveWidget field_F;

    final static void setNoticeCenter(int param0, int param1, byte param2) {
        DiskCacheWorker.field_b = param0;
        IntrusiveDeque.field_f = param1;
        if (param2 < 61) {
          GuestPlayConfirmationForm.setNoticeCenter(-16, 15, (byte) 71);
        }
    }

    public final void onWidgetActivated(int param0, int param1, int param2, int param3, InteractiveWidget param4) {
        int var7 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        var7 = fleas.field_A ? 1 : 0;
        try {
          if (param3 != 248) {
            GuestPlayConfirmationForm.setNoticeCenter(-65, -100, (byte) -84);
          }
          if (param4 != this.field_F) {
            if (param4 == this.field_J) {
              ContentTransitionDialog.showAccountCreationForm(false);
            } else {
              if (this.field_I == param4) {
                AccountCreationStage.beginGuestPlayWithProgressDialog(65);
              }
            }
          } else {
            NodeHashTableIterator.showEmptyLoginForm((byte) -81);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_12_0 = var6;
          stackIn_12_1 = new StringBuilder().append("rb.JA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static int pollLoginHandshake(boolean param0, String param1, boolean param2, String param3, int param4, int param5) {
        try {
          int stackIn_4_0 = 0;
          int stackIn_32_0 = 0;
          boolean stackIn_44_0 = false;
          boolean stackIn_47_0 = false;
          int stackIn_75_0 = 0;
          int stackIn_78_0 = 0;
          int stackIn_85_0 = 0;
          int stackIn_90_0 = 0;
          int stackIn_98_0 = 0;
          int stackIn_100_0 = 0;
          RuntimeException stackIn_103_0 = null;
          StringBuilder stackIn_103_1 = null;
          String stackIn_104_2 = null;
          StringBuilder stackIn_106_1 = null;
          String stackIn_107_2 = null;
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
          var9 = fleas.field_A ? 1 : 0;
          try {
            if (null == ChatMessage.field_h &&
              !GrowableIntArray.pollLoginSocketConnection(false, param2)) {
              stackIn_4_0 = -1;
              return stackIn_4_0;
            }
            if (ResourceArchive.field_k == MarkerSlider.field_O) {
              if (!param2) {
                GameLoginRequestState.field_c = StripedProgressWidget.createLoginCredentials(param1, false, (byte) -35, param3);
              } else {
                var10 = (String) null;
                GameLoginRequestState.field_c = TextFieldValidator.createCredentialsForLoginType(false, QuickChatPhraseDefinition.field_w, (byte) 84, (String) null, param1);
              }
              OutgoingPacketState.field_b.position = 0;
              OutgoingPacketState.field_b.writeByte(-11, 14);
              OutgoingPacketState.field_b.writeByte(-11, GameLoginRequestState.field_c.getCredentialType(true).field_c);
              SingleChildWidgetContainer.flushOutgoingGamePackets((byte) 41, -1);
              ResourceArchive.field_k = ValidationStatusIcon.field_P;
            }
            if (ResourceArchive.field_k == ValidationStatusIcon.field_P &&
              ArchiveProvider.ensureIncomingBytes(1, true)) {
              var6_int = AccountRequestState.field_a.readUnsignedByte(false);
              if (var6_int == 0) {
                ResourceArchive.field_k = UsernameLoginCredentials.field_h;
              } else {
                ResourceArchive.field_k = TextLineMetrics.field_g;
                CanvasRasterSupport.field_a = var6_int;
                SoundEffectPlayback.field_l = -1;
              }
              AccountRequestState.field_a.position = 0;
            }
            if (UsernameLoginCredentials.field_h == ResourceArchive.field_k &&
              ArchiveProvider.ensureIncomingBytes(8, true)) {
              LoginTimingState.field_a = AccountRequestState.field_a.readLong(-71);
              AccountRequestState.field_a.position = 0;
              LoginPacketSupport.writeLoginHandshakePacket(param2, -120, GameLoginRequestState.field_c, param4, param0);
              ResourceArchive.field_k = ArchiveRequest.field_w;
            }
            boolean decompiledFrameRemainder0 = true;
            if (ArchiveRequest.field_w == ResourceArchive.field_k &&
              ArchiveProvider.ensureIncomingBytes(1, true)) {
              var6_intLifetime1 = AccountRequestState.field_a.readUnsignedByte(false);
              CanvasRasterSupport.field_a = var6_intLifetime1;
              AccountRequestState.field_a.position = 0;
              MusicPatch.field_p = null;
              if (var6_intLifetime1 != 0 &&
                var6_intLifetime1 != 1) {
                if (var6_intLifetime1 != 8) {
                  ResourceArchive.field_k = TextLineMetrics.field_g;
                  SoundEffectPlayback.field_l = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  BufferedRandomAccessFile.closeGameSocket(-28354);
                  OutlinedTextPainter.field_q = false;
                  stackIn_32_0 = var6_intLifetime1;
                  return stackIn_32_0;
                }
              }
              if (decompiledFrameRemainder0) {
                SoundEffectPlayback.field_l = -1;
                ResourceArchive.field_k = HighscoreTableRequest.field_r;
              }
            }
            if (HighscoreTableRequest.field_r == ResourceArchive.field_k &&
              ByteArrayPoolSupport.hasCompleteIncomingPacket(-128)) {
              QuickChatPhraseDefinition.field_w = AccountRequestState.field_a.readLong(-109);
              DirectByteStorage.field_k = AccountRequestState.field_a.readUnsignedByte(false);
              AccountRequestState.field_a.readUnsignedByte(false);
              MusicPatch.field_q = AccountRequestState.field_a.readUnsignedShort((byte) -116);
              var11 = AccountRequestState.field_a.readNullableString((byte) -115);
              var7 = AccountRequestState.field_a.readUnsignedByte(false);
              if ((var7 & 1) != 0) {
                ModalDialogHost.saveClientRandomSeed((byte) -37);
              }
              if (!param2) {
                stackIn_44_0 = ((var7 & 4) != 0);
                LoginProtocolState.field_a = stackIn_44_0;
                stackIn_47_0 = ((var7 & 8) != 0);
                DialControlPainter.field_i = stackIn_47_0;
                if (!DialControlPainter.field_i) {
                }
              }
              if (TutorialAndNoticeDrawing.field_e) {
                AccountRequestState.field_a.readUnsignedByte(false);
                AccountRequestState.field_a.readUnsignedByte(false);
                AccountRequestState.field_a.readInt((byte) 123);
                FleaHorizontalMotionState.field_g = AccountRequestState.field_a.readUnsignedShort((byte) -117);
                ArchiveProvider.field_c = new byte[FleaHorizontalMotionState.field_g];
                for (var8 = 0; FleaHorizontalMotionState.field_g > var8; var8++) {
                  ArchiveProvider.field_c[var8] = AccountRequestState.field_a.readByte(-127);
                }
              }
              PlayerDisplayNameState.field_e = AccountRequestState.field_a.readString(0);
              var12 = (CharSequence) ((Object) PlayerDisplayNameState.field_e);
              LocalPlayerNameState.field_a = AppletCookieSupport.normalizeAccountName(92, var12);
              AccountDialogState.field_h = AccountRequestState.field_a.readUnsignedByte(false);
              ResourceArchive.field_k = QuickChatParameterType.field_b;
              if (GameLoginRequestState.field_c.getCredentialType(true) == WhirlpoolHasher.field_g) {
                LabeledWidgetContainer.field_F.rememberLoginMethod(true, BoundedRandomAccessFile.getApplet((byte) -111));
              } else {
                if (GameLoginRequestState.field_c.getCredentialType(true) == AccountServiceResult.field_i) {
                  LoginPacketSupport.field_b.rememberLoginMethod(true, BoundedRandomAccessFile.getApplet((byte) -116));
                }
              }
              OutlinedTextPainter.field_q = false;
              if (var11 != null) {
                AppletSettingsSupport.writeAppletSettingsCookie(376, BoundedRandomAccessFile.getApplet((byte) -120), var11);
              }
              if (0 >= MusicPatch.field_q &&
                !LoginProtocolState.field_a) {
                try {
                  JavaScriptBridge.callWithoutArguments("unzap", BoundedRandomAccessFile.getApplet((byte) -65), -250);
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments("zap", new Object[]{ResourceArchive.decodeBase37DisplayName((byte) -70, QuickChatPhraseDefinition.field_w)}, -11745, BoundedRandomAccessFile.getApplet((byte) -126));
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (0 < MusicPatch.field_q) {
                ViewportSizingController.field_m = true;
              }
              OutgoingPacketState.field_b.initializeIsaacCipher(GouraudSpanRenderer.field_a, (byte) 12);
              for (var8Lifetime1 = 0; 4 > var8Lifetime1; var8Lifetime1++) {
                GouraudSpanRenderer.field_a[var8Lifetime1] = GouraudSpanRenderer.field_a[var8Lifetime1] + 50;
              }
              AccountRequestState.field_a.initializeIsaacCipher(GouraudSpanRenderer.field_a, (byte) 12);
              stackIn_75_0 = CanvasRasterSupport.field_a;
              return stackIn_75_0;
            }
            if (param5 >= -19) {
              stackIn_78_0 = 13;
              return stackIn_78_0;
            }
            if (TextLineMetrics.field_g == ResourceArchive.field_k &&
              ByteArrayPoolSupport.hasCompleteIncomingPacket(115)) {
              BufferedRandomAccessFile.closeGameSocket(-28354);
              if (7 == CanvasRasterSupport.field_a &&
                !OutlinedTextPainter.field_q) {
                OutlinedTextPainter.field_q = true;
                stackIn_85_0 = -1;
                return stackIn_85_0;
              }
              if (CanvasRasterSupport.field_a == 7) {
                CanvasRasterSupport.field_a = 3;
              }
              QuickChatParameterType.field_a = AccountRequestState.field_a.readString(0);
              OutlinedTextPainter.field_q = false;
              stackIn_90_0 = CanvasRasterSupport.field_a;
              return stackIn_90_0;
            }
            if (ChatMessage.field_h == null) {
              if (OutlinedTextPainter.field_q) {
                if (ContextualRuntimeException.getGameConnectionElapsedMillis(102) <= 30000L) {
                  QuickChatParameterType.field_a = FramedCheckboxPainter.field_d;
                } else {
                  QuickChatParameterType.field_a = FadingTooltip.field_B;
                }
                OutlinedTextPainter.field_q = false;
                stackIn_98_0 = 3;
                return stackIn_98_0;
              }
              var6_intLifetime2 = CanvasRasterSupport.field_b;
              CanvasRasterSupport.field_b = Cp1252TextDecoder.field_d;
              Cp1252TextDecoder.field_d = var6_intLifetime2;
              OutlinedTextPainter.field_q = true;
            }
            stackIn_100_0 = -1;
            return stackIn_100_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_103_0 = var6;
            stackIn_103_1 = new StringBuilder().append("rb.AA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_104_2 = "null";
            } else {
              stackIn_104_2 = "{...}";
            }
            stackIn_106_1 = ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_107_2 = "null";
            } else {
              stackIn_107_2 = "{...}";
            }
            throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_103_0), ((StringBuilder) (Object) stackIn_106_1).append(stackIn_107_2).append(',').append(param4).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void releaseLoginNoticeResources(int param0) {
        field_G = null;
        if (param0 > -95) {
          RgbSprite var2 = (RgbSprite) null;
          GuestPlayConfirmationForm.configureGameNoticeLayout(127, -14, 40, (RgbSprite) null, 38, 110, (byte) -127, -57, -56);
        }
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        int var5 = this.field_y + param1;
        int var6 = this.field_z + param0;
        LoginTimingState.field_e.drawParagraph(MouseInputHandler.field_b, var5 + 20, var6 + 20, this.field_u - 40, this.field_j - 50, 16777215, -1, 1, 0, LoginTimingState.field_e.field_H);
        super.drawWidget(param0, param1, param2, param3);
    }

    final boolean handleKey(int param0, int param1, UiComponent param2, char param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_9_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param1 == 98) {
            stackIn_6_0 = this.focusPreviousChild(param2, -28533);
            return stackIn_6_0;
          }
          if (param1 != 99) {
            return false;
          }
          stackIn_9_0 = this.focusNextChild(32, param2);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("rb.N(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    public GuestPlayConfirmationForm() {
        super(0, 0, 476, 225, (ComponentLayout) null);
        this.field_J = new InteractiveWidget(SecondaryNodeHashTable.field_h, (WidgetEventListener) null);
        this.field_F = new InteractiveWidget(DropTargetWidgetContainer.field_J, (WidgetEventListener) null);
        this.field_I = new InteractiveWidget(ArchiveLoadStep.field_g, (WidgetEventListener) null);
        TintedButtonPainter var1 = new TintedButtonPainter();
        this.field_J.field_p = (ComponentLayout) ((Object) var1);
        this.field_F.field_p = (ComponentLayout) ((Object) var1);
        this.field_I.field_p = (ComponentLayout) ((Object) var1);
        int var2 = 4;
        int var3 = 326;
        int var4 = -var2 + var3 >> 1;
        this.field_F.setBounds(-var3 + this.field_u >> 1, var4, -var2 + this.field_j - 48, 30, 80);
        this.field_I.setBounds(var2 + (var4 + (-var3 + this.field_u >> 1)), var4, -var2 + (-48 + this.field_j), 30, 80);
        this.field_J.setBounds(this.field_u - var3 >> 1, var3, this.field_j - (78 + var2 * 2), 30, 80);
        this.field_F.field_s = (WidgetEventListener) (this);
        this.field_J.field_s = (WidgetEventListener) (this);
        this.field_J.field_m = TerrainBackdropSprites.field_f;
        this.field_I.field_s = (WidgetEventListener) (this);
        this.field_I.field_m = AgeValidator.field_n;
        this.addChild((UiComponent) (this.field_F), (byte) -39);
        this.addChild((UiComponent) (this.field_J), (byte) -59);
        this.addChild((UiComponent) (this.field_I), (byte) -53);
    }

    final static void configureGameNoticeLayout(int param0, int param1, int param2, RgbSprite param3, int param4, int param5, byte param6, int param7, int param8) {
        HighscoreSubmission.field_l = param2;
        IterableNodeHashTable.field_i = param8;
        MidiPcmStream.field_V = param1;
        if (param6 <= 119) {
          return;
        }
        try {
          QuickChatPhraseDefinition.field_q = param7;
          GameMenuController.field_d = param0;
          LevelDefinition.field_d = param5;
          WhirlpoolHasher.field_m = param4;
          GameAudioResources.field_g = param3;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "rb.BA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ')');
        }
    }

    static {
    }
}
