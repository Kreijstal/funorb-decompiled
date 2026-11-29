/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    static int field_ab;
    private String field_V;
    private Sprite field_W;
    static String field_T;
    static String field_X;
    private int field_Z;
    static Sprite field_Y;
    private FieldValidator field_U;

    final static void markAppletStartup(int param0) {
        LoginCredentialType.setAppletStartupMarker(ContactListEntry.getActiveApplet(-74), (byte) -83);
        if (param0 != 918092705) {
          ValidationStatusWidget.buildFixedPointRotationMatrix(41, false, 105);
        }
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -1463) {
            return false;
          }
          field_Y = (Sprite) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("pk.MA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static int[] buildFixedPointRotationMatrix(int param0, boolean param1, int param2) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var3 = PasswordValidator.sampleFixedPointSine((byte) -64, param0);
        int var4 = RegistrationAndSoundStatusText.sampleFixedPointCosine((byte) -30, param0);
        if (!param1) {
          var5 = PasswordValidator.sampleFixedPointSine((byte) -64, param2);
          var6 = RegistrationAndSoundStatusText.sampleFixedPointCosine((byte) -30, param2);
          var7 = (int)((long)var3 * (long)var5 >> 16);
          var8 = (int)((long)var3 * (long)var6 >> 16);
          var9 = (int)((long)var4 * (long)var5 >> 16);
          var10 = (int)((long)var4 * (long)var6 >> 16);
          return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
        }
        field_Y = (Sprite) null;
        var5 = PasswordValidator.sampleFixedPointSine((byte) -64, param2);
        var6 = RegistrationAndSoundStatusText.sampleFixedPointCosine((byte) -30, param2);
        var7 = (int)((long)var3 * (long)var5 >> 16);
        var8 = (int)((long)var3 * (long)var6 >> 16);
        var9 = (int)((long)var4 * (long)var5 >> 16);
        var10 = (int)((long)var4 * (long)var6 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        AccountFeedbackAndFrameHistory var6;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        String var17;
        Object var18;
        Sprite var19;
        Sprite var20;
        Sprite var21;
        String var22;
        Object var23;
        Sprite var24;
        Sprite var25;
        Sprite var26;
        String var27;
        Object var28;
        Sprite var29;
        Sprite var30;
        Object var33;
        TextWidgetRenderer var37;
        TextWidgetRenderer var38;
        TextWidgetRenderer var39;
        Sprite var16;
        Sprite var31;
        String var32;
        Sprite var34;
        Sprite var35;
        Sprite var36;
        TextWidgetRenderer var40;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var10Lifetime1;
        int var10Lifetime2;
        int var10Lifetime3;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        AccountFeedbackAndFrameHistory var6Lifetime1;
        AccountFeedbackAndFrameHistory var6Lifetime2;
        var18 = null;
        var23 = null;
        var28 = null;
        var33 = null;
        var13 = SolKnight.field_L ? 1 : 0;
        var6 = this.field_U.getValidationStatus(param3 ^ -9362);
        if (MusicPatchNode.field_E == var6) {
          var17 = MusicPatchEnvelope.field_e;
          if (!var17.equals(this.field_i)) {
            this.field_i = var17;
            this.rebuildHotspotBounds((byte) -21);
          }
          super.drawWidget(param0, param1, param2, param3);
          var6 = this.field_U.getValidationStatus(-9362);
          var37 = (TextWidgetRenderer) ((Object) this.field_w);
          var9 = param2 + this.field_m;
          var10 = var37.getTextOriginY((UiWidget) (this), false, param0) + (var37.getTextLayout(-21480, (UiWidget) (this)).getLayoutHeight((byte) 126) >> 1);
          if (var6 != MusicPatchNode.field_E &&
            SpriteState.field_u != var6) {
            if (NameValidationAndGameOverResources.field_f == var6) {
              var20 = PacketBuffer.field_k[2];
              var20.drawAdditive(var9, -(var20.field_t >> 1) + var10, 256);
              return;
            }
            if (var6 != IndexedSpriteState.field_g) {
              return;
            }
            var19 = PacketBuffer.field_k[1];
            var19.drawAdditive(var9, var10 - (var19.field_t >> 1), 256);
            return;
          }
          var21 = PacketBuffer.field_k[0];
          var11 = var21.field_q << 1;
          var12 = var21.field_r << 1;
          if (null == this.field_W) {
            this.field_W = new Sprite(var11, var12);
            AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
          } else {
            if (var11 > this.field_W.field_p) {
              this.field_W = new Sprite(var11, var12);
              AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
            } else {
              if (var12 <= this.field_W.field_t) {
                AgeValidator.pushRasterTargetForSprite(-125, this.field_W);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_W = new Sprite(var11, var12);
                AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
              }
            }
          }
          var21.drawRotatedAbout(112, 144, var21.field_q << 4, var21.field_r << 4, -this.field_Z << 10, 4096);
          MidiPcmStream.popRasterState(4096);
          this.field_W.drawAdditive(-(var21.field_q >> 1) + var9, var10 - var21.field_r, 256);
          return;
        }
        if (SpriteState.field_u == var6) {
          var22 = MusicPatchEnvelope.field_e;
          if (!var22.equals(this.field_i)) {
            this.field_i = var22;
            this.rebuildHotspotBounds((byte) -21);
          }
          super.drawWidget(param0, param1, param2, param3);
          var6 = this.field_U.getValidationStatus(-9362);
          var38 = (TextWidgetRenderer) ((Object) this.field_w);
          var9Lifetime1 = param2 + this.field_m;
          var10Lifetime1 = var38.getTextOriginY((UiWidget) (this), false, param0) + (var38.getTextLayout(-21480, (UiWidget) (this)).getLayoutHeight((byte) 126) >> 1);
          if (var6 != MusicPatchNode.field_E &&
            SpriteState.field_u != var6) {
            if (NameValidationAndGameOverResources.field_f == var6) {
              var25 = PacketBuffer.field_k[2];
              var25.drawAdditive(var9Lifetime1, -(var25.field_t >> 1) + var10Lifetime1, 256);
              return;
            }
            if (var6 != IndexedSpriteState.field_g) {
              return;
            }
            var24 = PacketBuffer.field_k[1];
            var24.drawAdditive(var9Lifetime1, var10Lifetime1 - (var24.field_t >> 1), 256);
            return;
          }
          var26 = PacketBuffer.field_k[0];
          var11Lifetime1 = var26.field_q << 1;
          var12Lifetime1 = var26.field_r << 1;
          if (null == this.field_W) {
            this.field_W = new Sprite(var11Lifetime1, var12Lifetime1);
            AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
          } else {
            if (var11Lifetime1 > this.field_W.field_p) {
              this.field_W = new Sprite(var11Lifetime1, var12Lifetime1);
              AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
            } else {
              if (var12Lifetime1 > this.field_W.field_t) {
                this.field_W = new Sprite(var11Lifetime1, var12Lifetime1);
                AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
              } else {
                AgeValidator.pushRasterTargetForSprite(-125, this.field_W);
                SoftwareRasterizer.clearRaster();
              }
            }
          }
          var26.drawRotatedAbout(112, 144, var26.field_q << 4, var26.field_r << 4, -this.field_Z << 10, 4096);
          MidiPcmStream.popRasterState(4096);
          this.field_W.drawAdditive(-(var26.field_q >> 1) + var9Lifetime1, var10Lifetime1 - var26.field_r, 256);
          return;
        }
        var27 = this.field_U.getValidationMessage(-111);
        if (var27 != null) {
          if (!var27.equals(this.field_i)) {
            this.field_i = var27;
            this.rebuildHotspotBounds((byte) -21);
          }
          super.drawWidget(param0, param1, param2, param3);
          var6Lifetime1 = this.field_U.getValidationStatus(-9362);
          var39 = (TextWidgetRenderer) ((Object) this.field_w);
          var9Lifetime2 = param2 + this.field_m;
          var10Lifetime2 = var39.getTextOriginY((UiWidget) (this), false, param0) + (var39.getTextLayout(-21480, (UiWidget) (this)).getLayoutHeight((byte) 126) >> 1);
          if (var6Lifetime1 != MusicPatchNode.field_E &&
            SpriteState.field_u != var6Lifetime1) {
            if (NameValidationAndGameOverResources.field_f == var6Lifetime1) {
              var30 = PacketBuffer.field_k[2];
              var30.drawAdditive(var9Lifetime2, -(var30.field_t >> 1) + var10Lifetime2, 256);
            } else {
              if (var6Lifetime1 != IndexedSpriteState.field_g) {
                return;
              }
              var29 = PacketBuffer.field_k[1];
              var29.drawAdditive(var9Lifetime2, var10Lifetime2 - (var29.field_t >> 1), 256);
            }
            return;
          }
          var31 = PacketBuffer.field_k[0];
          var16 = var31;
          var11Lifetime2 = var31.field_q << 1;
          var12Lifetime2 = var31.field_r << 1;
          if (null == this.field_W) {
            this.field_W = new Sprite(var11Lifetime2, var12Lifetime2);
            AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
          } else {
            if (var11Lifetime2 > this.field_W.field_p) {
              this.field_W = new Sprite(var11Lifetime2, var12Lifetime2);
              AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
            } else {
              if (var12Lifetime2 <= this.field_W.field_t) {
                AgeValidator.pushRasterTargetForSprite(-125, this.field_W);
                SoftwareRasterizer.clearRaster();
              } else {
                this.field_W = new Sprite(var11Lifetime2, var12Lifetime2);
                AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
              }
            }
          }
          var31.drawRotatedAbout(112, 144, var31.field_q << 4, var31.field_r << 4, -this.field_Z << 10, 4096);
          MidiPcmStream.popRasterState(4096);
          this.field_W.drawAdditive(-(var31.field_q >> 1) + var9Lifetime2, var10Lifetime2 - var31.field_r, 256);
          return;
        }
        var32 = this.field_V;
        if (!var32.equals(this.field_i)) {
          this.field_i = var32;
          this.rebuildHotspotBounds((byte) -21);
        }
        super.drawWidget(param0, param1, param2, param3);
        var6Lifetime2 = this.field_U.getValidationStatus(-9362);
        var40 = (TextWidgetRenderer) ((Object) this.field_w);
        var9Lifetime3 = param2 + this.field_m;
        var10Lifetime3 = var40.getTextOriginY((UiWidget) (this), false, param0) + (var40.getTextLayout(-21480, (UiWidget) (this)).getLayoutHeight((byte) 126) >> 1);
        if (var6Lifetime2 != MusicPatchNode.field_E &&
          SpriteState.field_u != var6Lifetime2) {
          if (NameValidationAndGameOverResources.field_f == var6Lifetime2) {
            var35 = PacketBuffer.field_k[2];
            var35.drawAdditive(var9Lifetime3, -(var35.field_t >> 1) + var10Lifetime3, 256);
            return;
          }
          if (var6Lifetime2 != IndexedSpriteState.field_g) {
            return;
          }
          var34 = PacketBuffer.field_k[1];
          var34.drawAdditive(var9Lifetime3, var10Lifetime3 - (var34.field_t >> 1), 256);
          return;
        }
        var36 = PacketBuffer.field_k[0];
        var11Lifetime3 = var36.field_q << 1;
        var12Lifetime3 = var36.field_r << 1;
        if (null == this.field_W) {
          this.field_W = new Sprite(var11Lifetime3, var12Lifetime3);
          AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
        } else {
          if (var11Lifetime3 > this.field_W.field_p) {
            this.field_W = new Sprite(var11Lifetime3, var12Lifetime3);
            AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
          } else {
            if (var12Lifetime3 <= this.field_W.field_t) {
              AgeValidator.pushRasterTargetForSprite(-125, this.field_W);
              SoftwareRasterizer.clearRaster();
            } else {
              this.field_W = new Sprite(var11Lifetime3, var12Lifetime3);
              AgeValidator.pushRasterTargetForSprite(-94, this.field_W);
            }
          }
        }
        var36.drawRotatedAbout(112, 144, var36.field_q << 4, var36.field_r << 4, -this.field_Z << 10, 4096);
        MidiPcmStream.popRasterState(4096);
        this.field_W.drawAdditive(-(var36.field_q >> 1) + var9Lifetime3, var10Lifetime3 - var36.field_r, 256);
        return;
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        int var1 = 118 % ((param0 + 39) / 46);
        field_X = null;
        field_Y = null;
        field_T = null;
    }

    final static void selectMusicTrack(byte param0, int param1, boolean param2) {
        Throwable decompiledCaughtException = null;
        Object var3 = null;
        var3 = RichTextWidget.field_P;
        synchronized (var3) {
          FullscreenFocusCanvas.playMusicTrack(StripedProgressWidget.field_M[param1], param0 + 182, param2);
          RadialSelectorWidget.field_K = PendingScoreSubmission.field_o[param1];
          LoginCipherSeedState.applyScaledAudioVolume((byte) -122);
        }
        if (param0 == -96) {
          return;
        }
        ValidationStatusWidget.buildFixedPointRotationMatrix(-56, true, 93);
    }

    final String getTooltipText(byte param0) {
        if (param0 >= 14) {
          return null;
        }
        ValidationStatusWidget.markAppletStartup(109);
        return null;
    }

    final static void registerPlayfieldObject(byte param0, Asteroid param1) {
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        Asteroid[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        Asteroid[] var4 = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          if (0 < (param1.field_b << 17) + ClientRequestAndFrameState.field_h) {
            ClientRequestAndFrameState.field_h = ClientRequestAndFrameState.field_h + (param1.field_b << 17);
            NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t + FinalScoreAndPlayfieldState.field_k * param1.field_b;
          } else {
            if (param1.field_b < ClientRequestAndFrameState.field_h >>> 17) {
              ClientRequestAndFrameState.field_h = ClientRequestAndFrameState.field_h - (param1.field_b << 17);
              NetworkArchiveRequest.field_t = NetworkArchiveRequest.field_t - FinalScoreAndPlayfieldState.field_k * param1.field_b;
            }
          }
          boolean decompiledFrameCompleted0 = true;
          if (ModalDialog.field_G != null) {
            var2_int = 0;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (ModalDialog.field_G.length <= var2_int))) {
              if (ModalDialog.field_G[var2_int] != null) {
                var2_int++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              var4 = ModalDialog.field_G;
              var2 = var4;
              ModalDialog.field_G = new Asteroid[ModalDialog.field_G.length << 1];
              ArrayBlockSupport.copyObjectRange(var2, 0, ModalDialog.field_G, 0, var4.length);
              ModalDialog.field_G[var4.length] = param1;
              decompiledFrameCompleted0 = false;
            }
            if (decompiledFrameCompleted0) {
              ModalDialog.field_G[var2_int] = param1;
              return;
            }
          }
          if (decompiledFrameCompleted0) {
            ModalDialog.field_G = new Asteroid[8];
            ModalDialog.field_G[0] = param1;
          }
          if (param0 != 32) {
            ValidationStatusWidget.unpackServiceStatusFlags((byte) 49, 75);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_19_0 = var2_ref;
          stackIn_19_1 = new StringBuilder().append("pk.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void configureMenuThemeFromSprites(int param0, int param1, int param2, BitmapFont param3, int param4, int param5, int param6, int param7, int param8, Sprite[] param9, int param10, byte param11, Sprite[] param12, int param13, int param14, int param15, int param16, BitmapFont param17, int param18, int param19, Sprite[] param20) {
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          PendingAchievementNotice.configureMenuTheme(param8, param0, param5, param15, param3, new ThreePieceFrameSprites(param20), param10, param18, param16, param13, param14, -111, param17, param1, param6, param7, new ThreePieceFrameSprites(param12), param4, new ThreePieceFrameSprites(param9), param2, param19);
          if (param11 >= -59) {
            ValidationStatusWidget.markAppletStartup(112);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_5_0 = var21;
          stackIn_5_1 = new StringBuilder().append("pk.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_8_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',');
          if (param9 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param10).append(',').append(param11).append(',');
          if (param12 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(',');
          if (param17 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param18).append(',').append(param19).append(',');
          if (param20 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final static void shutdownGameClientServices(boolean param0) {
        ProxySocketConnector.restoreCanvasAfterResize(14995);
        if (null == EmailFormatValidator.field_q) {
          ProxyAuthenticationRequiredException.clearGlobalInputListener((byte) -15);
          MenuInputAndSpriteSupport.clearMouseListenerReference(-117);
          AchievementSubmissionQueueSupport.closeArchiveAndCacheServices(param0);
          if (FullscreenAndPlanetResources.hasActiveGameConnection(60)) {
            OutgoingPacketAndAccountPromptState.field_c.writeCipheredByte(1, -2147483648);
            AccountFeedbackAndFrameHistory.flushOutgoingPackets(0, 0);
          }
          ClientClockAndMusicLoadingText.closeActiveGameConnection(param0);
          return;
        }
        IntrusiveDeque.detachCanvasInputListeners((byte) 86, EmailFormatValidator.field_q);
        ProxyAuthenticationRequiredException.clearGlobalInputListener((byte) -15);
        MenuInputAndSpriteSupport.clearMouseListenerReference(-117);
        AchievementSubmissionQueueSupport.closeArchiveAndCacheServices(param0);
        if (FullscreenAndPlanetResources.hasActiveGameConnection(60)) {
          OutgoingPacketAndAccountPromptState.field_c.writeCipheredByte(1, -2147483648);
          AccountFeedbackAndFrameHistory.flushOutgoingPackets(0, 0);
        }
        ClientClockAndMusicLoadingText.closeActiveGameConnection(param0);
    }

    final void updatePointer(int param0, int param1, int param2, UiWidget param3) {
        this.field_Z = this.field_Z + 1;
        if (param1 != 18874) {
          return;
        }
        try {
          super.updatePointer(param0, param1 + 0, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "pk.JA(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, Bzip2State.getDefaultLabelRenderer((byte) -65));
        try {
          this.field_V = param1;
          this.field_U = param0;
          this.setBounds(param5, param4, param2, 0, param3);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "pk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    final static void unpackServiceStatusFlags(byte param0, int param1) {
        RichTextLayout.field_g = (param1 & 57) >> 4;
        MusicPatchPcmStream.field_q = (15 & param1) >> 2;
        if (RichTextLayout.field_g > 2) {
          RichTextLayout.field_g = 2;
          if (2 < MusicPatchPcmStream.field_q) {
            MusicPatchPcmStream.field_q = 2;
          }
          if (param0 == -48) {
            SectorCacheStore.field_d = 3 & param1;
            if (SectorCacheStore.field_d > 2) {
              SectorCacheStore.field_d = 2;
            }
            return;
          }
          ValidationStatusWidget.maybeMarkAppletStartup(true);
        } else {
          if (2 < MusicPatchPcmStream.field_q) {
            MusicPatchPcmStream.field_q = 2;
          }
          if (param0 != -48) {
            ValidationStatusWidget.maybeMarkAppletStartup(true);
          }
        }
        SectorCacheStore.field_d = 3 & param1;
        if (SectorCacheStore.field_d <= 2) {
          return;
        }
        SectorCacheStore.field_d = 2;
    }

    final static void maybeMarkAppletStartup(boolean param0) {
        if (!param0) {
          ValidationStatusWidget.markAppletStartup(16);
        }
    }

    static {
        field_T = "Combo Power: <%0>";
        field_X = "Confirm Password: ";
    }
}
