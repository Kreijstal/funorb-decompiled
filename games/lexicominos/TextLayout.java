/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextLayout {
    TextLineMetrics[] field_c;
    static ClientStateMarker field_e;
    static String[] field_b;
    static boolean field_a;
    static int field_d;

    public static void resetStaticState(boolean param0) {
        field_b = null;
        field_e = null;
        if (!param0) {
          field_d = -91;
        }
    }

    final int computeJustificationStep(int param0, boolean param1, int param2, String param3) {
        int var8 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_16_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = Lexicominos.field_L ? 1 : 0;
        try {
          var5_int = 0;
          var6 = param1 ? 1 : 0;
          var7 = param3.length();
          for (var8 = 0; var7 > var8; var8++) {
            var9 = param3.charAt(var8);
            if (var9 != 60) {
              if (62 != var9) {
                if (var6 == 0 &&
                  var9 == 32) {
                  var5_int++;
                }
              } else {
                var6 = 0;
              }
            } else {
              var6 = 1;
            }
          }
          if (var5_int <= 0) {
            stackIn_18_0 = 0;
            return stackIn_18_0;
          }
          stackIn_16_0 = (-param2 + param0 << 8) / var5_int;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_21_0 = var5;
          stackIn_21_1 = new StringBuilder().append("ve.D(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static int pollGameLoginHandshake(String param0, byte param1, boolean param2, boolean param3, String param4, int param5) {
        try {
          int stackIn_5_0 = 0;
          int stackIn_20_0 = 0;
          int stackIn_30_0 = 0;
          boolean stackIn_43_0 = false;
          boolean stackIn_46_0 = false;
          int stackIn_73_0 = 0;
          int stackIn_84_0 = 0;
          int stackIn_86_0 = 0;
          int stackIn_93_0 = 0;
          int stackIn_96_0 = 0;
          RuntimeException stackIn_99_0 = null;
          StringBuilder stackIn_99_1 = null;
          String stackIn_100_2 = null;
          StringBuilder stackIn_102_1 = null;
          String stackIn_103_2 = null;
          Throwable decompiledCaughtException = null;
          int var6_int = 0;
          String var6 = null;
          RuntimeException var6_ref = null;
          int var7 = 0;
          int var8 = 0;
          Throwable var8_ref_Throwable = null;
          int var9 = 0;
          CharSequence var11 = null;
          int var6_intLifetime1;
          int var6_intLifetime2;
          int var8Lifetime1;
          var9 = Lexicominos.field_L ? 1 : 0;
          try {
            if (null == DelegatingCanvas.field_b &&
              !ClientStateMarker.pollDirectSocketRequest(param3, true)) {
              stackIn_5_0 = -1;
              return stackIn_5_0;
            }
            if (AgeValidator.field_m == RadialSelectorWidget.field_E) {
              if (param3) {
                LoginSessionState.field_b = LoginCredentialsFactory.createLoginCredentials(MusicPatchEnvelope.field_f, param1 ^ 27988, (String) null, false, param0);
              } else {
                LoginSessionState.field_b = DiskArchiveRequest.createLoginCredentialsFromText(param0, param4, false, param1 ^ 118);
              }
              SpriteGeometry.field_q.position = 0;
              SpriteGeometry.field_q.writeByte(14, param1 + 24);
              SpriteGeometry.field_q.writeByte(LoginSessionState.field_b.getCredentialKind((byte) 45).field_b, -1);
              WhirlpoolHasher.flushGameSocketWrites(-1, -1);
              AgeValidator.field_m = DialogTransitionPhase.field_d;
            }
            if (AgeValidator.field_m == DialogTransitionPhase.field_d &&
              EmailLoginCredentials.pollIncomingBytes(1, 10343)) {
              var6_int = IntroAnimationDecoder.field_a.readUnsignedByte(true);
              IntroAnimationDecoder.field_a.position = 0;
              if (var6_int == 0) {
                AgeValidator.field_m = InteractiveWidget.field_z;
              } else {
                ArchiveSourceManager.field_d = var6_int;
                EmailLoginCredentials.field_c = -1;
                AgeValidator.field_m = CrossfadingMidiPcmStream.field_l;
              }
            }
            if (param1 != -25) {
              stackIn_20_0 = 43;
              return stackIn_20_0;
            }
            if (InteractiveWidget.field_z == AgeValidator.field_m &&
              EmailLoginCredentials.pollIncomingBytes(8, 10343)) {
              LoginPanel.field_M = IntroAnimationDecoder.field_a.readLong((byte) 49);
              IntroAnimationDecoder.field_a.position = 0;
              DebouncedFieldValidator.sendLoginHandshakePacket(param2, param3, LoginSessionState.field_b, (byte) -82, param5);
              AgeValidator.field_m = DualLinkHashTable.field_h;
            }
            boolean decompiledFrameRemainder0 = true;
            if (AgeValidator.field_m == DualLinkHashTable.field_h &&
              EmailLoginCredentials.pollIncomingBytes(1, 10343)) {
              var6_intLifetime1 = IntroAnimationDecoder.field_a.readUnsignedByte(true);
              IntroAnimationDecoder.field_a.position = 0;
              ArchiveSourceManager.field_d = var6_intLifetime1;
              SliderWidgetPainter.field_b = null;
              if (0 != var6_intLifetime1 &&
                var6_intLifetime1 != 1) {
                if (8 != var6_intLifetime1) {
                  EmailLoginCredentials.field_c = -1;
                  AgeValidator.field_m = CrossfadingMidiPcmStream.field_l;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-30);
                  CheckboxLabelPainter.field_p = false;
                  stackIn_30_0 = var6_intLifetime1;
                  return stackIn_30_0;
                }
              }
              if (decompiledFrameRemainder0) {
                EmailLoginCredentials.field_c = -1;
                AgeValidator.field_m = CachedArchiveSource.field_q;
              }
            }
            if (AgeValidator.field_m == CachedArchiveSource.field_q &&
              NetworkArchiveRequest.pollPacketPayload(param1 ^ -27)) {
              MusicPatchEnvelope.field_f = IntroAnimationDecoder.field_a.readLong((byte) -110);
              PendingAchievementSubmission.field_i = IntroAnimationDecoder.field_a.readUnsignedByte(true);
              IntroAnimationDecoder.field_a.readUnsignedByte(true);
              AppletCanvasSupport.field_c = IntroAnimationDecoder.field_a.readUnsignedShort(param1 - 1698573631);
              var6 = IntroAnimationDecoder.field_a.readNullableString((byte) -90);
              var7 = IntroAnimationDecoder.field_a.readUnsignedByte(true);
              if ((1 & var7) != 0) {
                GamePacketLengthTable.storeClientSeedFromPacket((byte) 120);
              }
              if (!param3) {
                stackIn_43_0 = ((var7 & 4) != 0);
                AchievementSubmissionQueue.field_c = stackIn_43_0;
                stackIn_46_0 = ((8 & var7) != 0);
                RasterState.field_k = stackIn_46_0;
                if (RasterState.field_k) {
                }
              }
              if (GameAppletShell.field_c) {
                IntroAnimationDecoder.field_a.readUnsignedByte(true);
                IntroAnimationDecoder.field_a.readUnsignedByte(true);
                IntroAnimationDecoder.field_a.readInt((byte) 19);
                LoginCredentialsFactory.field_f = IntroAnimationDecoder.field_a.readUnsignedShort(-1698573656);
                WhirlpoolHasher.field_d = new byte[LoginCredentialsFactory.field_f];
                for (var8 = 0; LoginCredentialsFactory.field_f > var8; var8++) {
                  WhirlpoolHasher.field_d[var8] = IntroAnimationDecoder.field_a.readByte(true);
                }
              }
              SliderWidgetPainter.field_c = IntroAnimationDecoder.field_a.readString(false);
              var11 = (CharSequence) ((Object) SliderWidgetPainter.field_c);
              MusicPatchNode.field_t = ProxyAuthenticationRequiredException.normalizeAccountName(var11, (byte) -48);
              BufferedRandomAccessFile.field_l = IntroAnimationDecoder.field_a.readUnsignedByte(true);
              AgeValidator.field_m = ConnectedGameState.field_b;
              if (LoginSessionState.field_b.getCredentialKind((byte) 45) == LabeledWidgetContainer.field_M) {
                NameSuggestionsPanel.field_J.rememberLoginMethod(RichTextLayout.getHostApplet(-14047), 4096);
              } else {
                if (LoginSessionState.field_b.getCredentialKind((byte) 45) == ReflectionCheckReplyWriter.field_a) {
                  GuestPlayConfirmationForm.field_B.rememberLoginMethod(RichTextLayout.getHostApplet(-14047), 4096);
                }
              }
              CheckboxLabelPainter.field_p = false;
              if (var6 != null) {
                MouseWheelInput.writeAppletSettingsCookie(var6, -11971, RichTextLayout.getHostApplet(-14047));
              }
              if (0 >= AppletCanvasSupport.field_c &&
                !AchievementSubmissionQueue.field_c) {
                try {
                  JavaScriptBridge.callWithoutArguments(true, RichTextLayout.getHostApplet(-14047), "unzap");
                } catch (java.lang.Throwable decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              } else {
                try {
                  JavaScriptBridge.callWithArguments(RichTextLayout.getHostApplet(-14047), 22347, "zap", new Object[]{AppletCanvasSupport.decodeBase37DisplayName(MusicPatchEnvelope.field_f, param1 + 62)});
                } catch (java.lang.Throwable decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var8_ref_Throwable = decompiledCaughtException;
                }
              }
              if (AppletCanvasSupport.field_c > 0) {
                MidiPcmStream.field_F = true;
              }
              SpriteGeometry.field_q.setCipherSeed(DropTargetWidgetContainer.field_F, param1 ^ -48);
              for (var8Lifetime1 = 0; var8Lifetime1 < 4; var8Lifetime1++) {
                DropTargetWidgetContainer.field_F[var8Lifetime1] = DropTargetWidgetContainer.field_F[var8Lifetime1] + 50;
              }
              IntroAnimationDecoder.field_a.setCipherSeed(DropTargetWidgetContainer.field_F, 16);
              stackIn_73_0 = ArchiveSourceManager.field_d;
              return stackIn_73_0;
            }
            if (AgeValidator.field_m == CrossfadingMidiPcmStream.field_l &&
              NetworkArchiveRequest.pollPacketPayload(param1 + 27)) {
              ProxyAuthenticationRequiredException.closeBufferedSocketWithIntGuard(-96);
              if (7 == ArchiveSourceManager.field_d &&
                !CheckboxLabelPainter.field_p) {
                CheckboxLabelPainter.field_p = true;
                stackIn_86_0 = -1;
                return stackIn_86_0;
              }
              if (ArchiveSourceManager.field_d == 7) {
                ArchiveSourceManager.field_d = 3;
              }
              MusicPatch.field_p = IntroAnimationDecoder.field_a.readString(false);
              CheckboxLabelPainter.field_p = false;
              stackIn_84_0 = ArchiveSourceManager.field_d;
              return stackIn_84_0;
            }
            if (DelegatingCanvas.field_b == null) {
              if (CheckboxLabelPainter.field_p) {
                if (ClientSocketTiming.getMillisSinceInboundActivity(-92) <= 30000L) {
                  MusicPatch.field_p = ArchiveLoadStep.field_h;
                } else {
                  MusicPatch.field_p = NetworkGameClient.field_t;
                }
                CheckboxLabelPainter.field_p = false;
                stackIn_93_0 = 3;
                return stackIn_93_0;
              }
              var6_intLifetime2 = LogoMaterial.field_a;
              LogoMaterial.field_a = SingleChildWidgetContainer.field_y;
              CheckboxLabelPainter.field_p = true;
              SingleChildWidgetContainer.field_y = var6_intLifetime2;
            }
            stackIn_96_0 = -1;
            return stackIn_96_0;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var6_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_99_0 = var6_ref;
            stackIn_99_1 = new StringBuilder().append("ve.G(");
            if (param0 == null) {
              stackIn_100_2 = "null";
            } else {
              stackIn_100_2 = "{...}";
            }
            stackIn_102_1 = ((StringBuilder) (Object) stackIn_99_1).append(stackIn_100_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
            if (param4 == null) {
              stackIn_103_2 = "null";
            } else {
              stackIn_103_2 = "{...}";
            }
            throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_99_0), ((StringBuilder) (Object) stackIn_102_1).append(stackIn_103_2).append(',').append(param5).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int getMaxLineRightX(byte param0) {
        int var4 = 0;
        int var2;
        TextLineMetrics[] var3;
        TextLineMetrics var5;
        int var7;
        int var6;
        var7 = Lexicominos.field_L ? 1 : 0;
        var2 = -1;
        if (this.field_c != null) {
          var3 = this.field_c;
          for (var4 = 0; var3.length > var4; var4++) {
            var5 = var3[var4];
            if (var5 != null) {
              var6 = var5.getRightX((byte) 103);
              if (var2 < var6) {
                var2 = var6;
              }
            }
          }
        }
        if (param0 != 94) {
          TextLayout.resetStaticState(true);
        }
        return var2;
    }

    final int getTextOffsetAt(int param0, byte param1, int param2) {
        int var5 = 0;
        TextLineMetrics var6 = null;
        int var7 = 0;
        int var8 = Lexicominos.field_L ? 1 : 0;
        if (null == this.field_c ||
          this.field_c.length == 0 ||
          param2 < this.field_c[0].field_d) {
          return -1;
        }
        if (param1 > -97) {
          this.getXForTextOffset((byte) -5, -94);
        }
        if (this.field_c[this.field_c.length - 1].field_c < param2) {
          return -1;
        }
        if (this.field_c.length == 1) {
          return this.field_c[0].findNearestCharacterIndex(param0, (byte) -100);
        }
        int var4 = 0;
        for (var5 = 0; this.field_c.length > var5; var5++) {
          var6 = this.field_c[var5];
          if (var6.field_d <= param2 &&
            !(param2 > var6.field_c)) {
            var7 = var6.findNearestCharacterIndex(param0, (byte) -100);
            if (var7 == -1) {
              return -1;
            }
            return var7 + var4;
          }
          var4 = var4 + (-1 + var6.field_a.length);
        }
        return -1;
    }

    final int getLayoutHeight(int param0) {
        int stackIn_6_0 = 0;
        if (param0 != 0) {
          return 36;
        }
        if (this.field_c != null &&
          this.field_c.length > 0) {
          stackIn_6_0 = -this.field_c[0].field_d + this.field_c[-1 + this.field_c.length].field_c;
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    final int getLineIndexForTextOffset(int param0, int param1) {
        int var3 = 0;
        TextLineMetrics var4 = null;
        int var5 = Lexicominos.field_L ? 1 : 0;
        for (var3 = 0; var3 < this.field_c.length; var3++) {
          var4 = this.field_c[var3];
          if (var4.field_a.length > param1) {
            return var3;
          }
          param1 = param1 - (var4.field_a.length - 1);
        }
        if (param0 != 28276) {
          this.getTextOffsetAt(73, (byte) 15, -124);
        }
        return this.field_c.length;
    }

    final int getXForTextOffset(byte param0, int param1) {
        int var4 = 0;
        TextLineMetrics var5 = null;
        int var6 = Lexicominos.field_L ? 1 : 0;
        TextLineMetrics[] var7 = this.field_c;
        TextLineMetrics[] var3 = var7;
        if (param0 > -108) {
          return 107;
        }
        for (var4 = 0; var4 < var7.length; var4++) {
          var5 = var7[var4];
          if (var5.field_a.length > param1) {
            return var5.field_a[param1];
          }
          param1 = param1 - (var5.field_a.length - 1);
        }
        return 0;
    }

    final static String getAccountEmailInput(int param0) {
        if (AccountCreationState.field_c == DualLinkNode.field_i) {
          return Lexicominos.field_H;
        }
        if (!HuffmanCodec.field_c.hasValidationResult(param0 ^ 25590)) {
          return HuffmanCodec.field_c.getIdentifier(false);
        }
        if (param0 != 25594) {
          return (String) null;
        }
        if (DualLinkNode.field_i == MouseWheelInput.field_c) {
          return HuffmanCodec.field_c.getIdentifier(false);
        }
        return AwtRasterBuffer.field_d;
    }

    static {
        field_e = new ClientStateMarker();
        field_b = new String[]{"The dictionaries used by Lexicominos have been compiled with reference to multiple independent sources.", "Certain words, which may offend some players, have been omitted, as have all words shorter than 3 letters or longer than 8."};
        field_a = true;
    }
}
