/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareNormalCubeMapEffect extends RenderEffect {
    private HardwareCubeTexture[] field_h;
    private boolean field_i;
    private boolean field_f;
    static volatile int field_g;

    HardwareNormalCubeMapEffect(HardwareRenderer param0) {
        super(param0);
        String stackIn_36_2 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        float var10 = 0.0f;
        this.field_f = false;
        try {
          if (param0.field_Pb) {
            boolean stackIn_5_1 = !(3 <= param0.field_h);
            this.field_i = stackIn_5_1;
            int stackIn_8_0 = (!this.field_i) ? 127 : 48;
            int var2_int = stackIn_8_0;
            int[][] var29 = new int[6][4096];
            int[][] var27 = new int[6][4096];
            int[][] var28 = new int[6][4096];
            int var9 = 0;
            for (int var14 = 0; var14 < 64; var14++) {
              for (int var15 = 0; var15 < 64; var15++) {
                float var11 = 2.0f * (float)var15 / 64.0f - 1.0f;
                float var12 = -1.0f + (float)var14 * 2.0f / 64.0f;
                float var13 = (float)(1.0 / Math.sqrt((double)(var12 * var12 + (var11 * var11 + 1.0f))));
                var11 = var11 * var13;
                var12 = var12 * var13;
                for (int var16 = 0; var16 < 6; var16++) {
                  if (var16 == 0) {
                    var10 = -var11;
                  } else if (var16 == 1) {
                    var10 = var11;
                  } else if (var16 == 2) {
                    var10 = var12;
                  } else if (var16 == 3) {
                    var10 = -var12;
                  } else if (var16 == 4) {
                    var10 = var13;
                  } else {
                    var10 = -var13;
                  }
                  if (!(0.0f < var10)) {
                    var6 = 0;
                    var7 = 0;
                    var8 = 0;
                  } else {
                    var6 = (int)((double)var2_int * Math.pow((double)var10, 96.0));
                    var7 = (int)(Math.pow((double)var10, 36.0) * (double)var2_int);
                    var8 = (int)((double)var2_int * Math.pow((double)var10, 12.0));
                  }
                  var27[var16][var9] = var6 << 24;
                  var28[var16][var9] = var7 << 24;
                  var29[var16][var9] = var8 << 24;
                }
                var9++;
              }
            }
            this.field_h = new HardwareCubeTexture[3];
            this.field_h[0] = this.field_b.createCubeTextureFromFaces(64, -118, false, var27);
            this.field_h[1] = this.field_b.createCubeTextureFromFaces(64, 80, false, var28);
            this.field_h[2] = this.field_b.createCubeTextureFromFaces(64, -69, false, var29);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_35_0 = var2;
          StringBuilder stackIn_35_1 = new StringBuilder().append("oj.<init>(");
          if (param0 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_35_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(')').toString());
        }
    }

    final void enableEffect(boolean param0, byte param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param1 <= 2) {
          HardwareTexture var5 = (HardwareTexture) null;
          this.bindEffectTexture(-6, -33, (HardwareTexture) null);
        }
        if (null == this.field_h) {
          this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
        } else if (!param0) {
          this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
        } else {
          this.field_b.setActiveTextureStage(1, (byte) 78);
          this.field_b.setTextureCoordinateGeneration(ResizableModalDialog.field_A, false);
          AffineTransform3D var6 = this.field_b.getTextureTransformForActiveStage(12343);
          var6.setXRotationAndScale(1024, 1);
          this.field_b.setActiveTextureTransformMode(GameAudioAndLoadingImageState.field_a, (byte) -127);
          if (this.field_i) {
            this.field_b.setActiveTextureCombineOperations(OpenGlEnvironmentWaterEffect.field_j, true, Bzip2State.field_C);
            this.field_b.setTextureColorArgument(true, 0, true, CipherPacketBuffer.field_p, false);
            this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
          } else {
            this.field_b.setActiveTextureCombineOperations(Bzip2State.field_C, true, ModulateTextureOperationState.field_a);
            this.field_b.setTextureColorSource((byte) 119, 0, ArchiveNetworkClient.field_i);
            this.field_b.setActiveTextureStage(2, (byte) 79);
            this.field_b.setActiveTextureCombineOperations(OpenGlEnvironmentWaterEffect.field_j, true, Bzip2State.field_C);
            this.field_b.setTextureColorSource((byte) 120, 0, ArchiveNetworkClient.field_i);
            this.field_b.setTextureColorArgument(true, 1, true, ArchiveNetworkClient.field_i, false);
            this.field_b.setTextureAlphaSource(SoftwareDepthBuffer.field_b, 0, 0);
            this.field_b.setActiveTextureBinding(this.field_b.field_Kb, -9135);
          }
          this.field_b.setActiveTextureStage(0, (byte) 40);
          this.field_f = true;
        }
    }

    final static boolean isAsciiDigit(char param0, byte param1) {
        int var2 = 72 / ((param1 + 82) / 34);
        boolean stackIn_4_0 = (param0 >= 48) && (param0 <= 57);
        return stackIn_4_0;
    }

    final void bindEffectTexture(int param0, int param1, HardwareTexture param2) {
        try {
          this.field_b.setActiveTextureBinding(param2, -9135);
          this.field_b.setTextureCombineMode(param0, false);
          if (param1 <= 66) {
            this.field_h = (HardwareCubeTexture[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "oj.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static int pollSessionOverlayInput(int param0) {
        int var7 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          boolean var1_int = false;
          boolean var2 = false;
          while (NameSuggestionsPanel.pollKeyboardEvent((byte) -127)) {
            MenuInputAndCaptionState.field_b.handleVerticalKey(true);
            if (MenuInputAndCaptionState.field_b.isActivated((byte) 115)) {
              var1_int = true;
            }
            if (OpenGlAnimatedTextureProgramEffect.lastKeyCode != 13) {
              continue;
            }
            var2 = true;
          }
          if (param0 != 5) {
            int stackIn_9_0 = 65;
            return stackIn_9_0;
          }
          MenuInputAndCaptionState.field_b.updatePointer(OpenGlScrollingTextureEffect.findNoticeOptionAtPoint((byte) -113, PasswordInstructionsAndReloadLabels.field_c, AppletCookieAndAudioGroupSupport.field_a), OpenGlScrollingTextureEffect.findNoticeOptionAtPoint((byte) -105, EndGameCaptionState.field_b, HardwareUnlitEffect.field_g), -24702);
          if (MenuInputAndCaptionState.field_b.isActivated((byte) 83)) {
            var1_int = true;
          }
          int var3 = 0;
          if (var1_int &&
            MenuInputAndCaptionState.field_b.selectedIndex >= 0) {
            var3 = DisplayMode.field_g[MenuInputAndCaptionState.field_b.selectedIndex];
            if (var3 == 2 ||
              5 == var3) {
              AccountResultAndClientResetState.clearSessionOverlayResources(param0 + 14178);
            }
          } else if (var2 &&
            2 != SeededGradientNoiseSampler.field_c) {
            AccountResultAndClientResetState.clearSessionOverlayResources(14183);
          }
          if (var3 == 0 &&
            SeededGradientNoiseSampler.field_c == 2) {
            long var4 = MonotonicClientClock.correctedCurrentTimeMillis(param0 ^ -64) - PacketBuffer.field_e;
            int var6 = (int)((-var4 + 10999L) / 1000L);
            if (var6 <= 0) {
              MenuScreen.showGameOverlay((byte) -119, 5, true);
              var3 = 2;
            }
          }
          int stackIn_29_0 = var3;
          return stackIn_29_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "oj.B(" + param0 + ')');
        }
    }

    final void refreshEffectState(boolean param0, boolean param1) {
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, true, Bzip2State.field_C);
        if (param0) {
          this.disableEffect(false);
        }
    }

    final static void drawStartupProgressBar(String param0, java.awt.Color param1, int param2, int param3, boolean param4) {
        String stackIn_25_2 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            java.awt.Graphics var9 = OpenGlFoamWaterReflectionEffect.field_f.getGraphics();
            if (null == OpenGlRendererShader.field_b) {
              OpenGlRendererShader.field_b = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param4) {
              var9.setColor(java.awt.Color.black);
              var9.fillRect(0, 0, GuestPlayPromptState.field_b, ArchiveIndex.field_h);
            }
            if (param1 == null) {
              param1 = new java.awt.Color(140, 17, 17);
            }
            if (param2 != 140) {
              return;
            }
            try {
              if (null == GameAudioAndLoadingImageState.field_d) {
                GameAudioAndLoadingImageState.field_d = OpenGlFoamWaterReflectionEffect.field_f.createImage(304, 34);
              }
              java.awt.Graphics var10 = GameAudioAndLoadingImageState.field_d.getGraphics();
              var10.setColor(param1);
              var10.drawRect(0, 0, 303, 33);
              var10.fillRect(2, 2, 3 * param3, 30);
              var10.setColor(java.awt.Color.black);
              var10.drawRect(1, 1, 301, 31);
              var10.fillRect(2 + 3 * param3, 2, 300 - 3 * param3, 30);
              var10.setFont(OpenGlRendererShader.field_b);
              var10.setColor(java.awt.Color.white);
              var10.drawString(param0, (304 - param0.length() * 6) / 2, 22);
              var9.drawImage(GameAudioAndLoadingImageState.field_d, GuestPlayPromptState.field_b / 2 - 152, -18 + ArchiveIndex.field_h / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Exception var6 = (Exception) (Object) decompiledCaughtException;
              int var7 = GuestPlayPromptState.field_b / 2 - 152;
              int var8 = ArchiveIndex.field_h / 2 - 18;
              var9.setColor(param1);
              var9.drawRect(var7, var8, 303, 33);
              var9.fillRect(var7 + 2, 2 + var8, param3 * 3, 30);
              var9.setColor(java.awt.Color.black);
              var9.drawRect(var7 + 1, var8 + 1, 301, 31);
              var9.fillRect(2 + (var7 + 3 * param3), var8 + 2, -(param3 * 3) + 300, 30);
              var9.setFont(OpenGlRendererShader.field_b);
              var9.setColor(java.awt.Color.white);
              var9.drawString(param0, (304 - 6 * param0.length()) / 2 + var7, 22 + var8);
            }
            if (NoiseOctavesAndDiscardPrompts.field_b != null) {
              var9.setFont(OpenGlRendererShader.field_b);
              var9.setColor(java.awt.Color.white);
              var9.drawString(NoiseOctavesAndDiscardPrompts.field_b, GuestPlayPromptState.field_b / 2 - 6 * NoiseOctavesAndDiscardPrompts.field_b.length() / 2, ArchiveIndex.field_h / 2 - 26);
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            Exception var5 = (Exception) (Object) decompiledCaughtException;
            OpenGlFoamWaterReflectionEffect.field_f.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          RuntimeException var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_24_0 = var5_ref;
          StringBuilder stackIn_24_1 = new StringBuilder().append("oj.C(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          StringBuilder stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void disableEffect(boolean param0) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (!this.field_f) {
          this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
        } else {
          this.field_b.setActiveTextureStage(1, (byte) 45);
          this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
          this.field_b.setTextureCoordinateGeneration(AccountDialogInputState.field_b, false);
          this.field_b.resetActiveTextureTransform(-21041);
          if (this.field_i) {
            this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, true, ModulateTextureOperationState.field_a);
            this.field_b.setTextureColorSource((byte) 118, 0, CipherPacketBuffer.field_p);
            this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
          } else {
            this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, param0, ModulateTextureOperationState.field_a);
            this.field_b.setTextureColorSource((byte) 121, 0, CipherPacketBuffer.field_p);
            this.field_b.setActiveTextureStage(2, (byte) 26);
            this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, true, ModulateTextureOperationState.field_a);
            this.field_b.setTextureColorSource((byte) 122, 0, CipherPacketBuffer.field_p);
            this.field_b.setTextureColorSource((byte) 121, 1, ArchiveNetworkClient.field_i);
            this.field_b.setTextureAlphaSource(CipherPacketBuffer.field_p, 0, 0);
            this.field_b.setActiveTextureBinding((HardwareTexture) null, -9135);
          }
          this.field_b.setActiveTextureStage(0, (byte) 103);
          this.field_f = false;
        }
        this.field_b.setActiveTextureCombineOperations(ModulateTextureOperationState.field_a, param0, ModulateTextureOperationState.field_a);
    }

    final void updateEffectParameters(int param0, int param1, int param2) {
        if (param0 != 1786747298) {
          HardwareNormalCubeMapEffect.pollSessionOverlayInput(-93);
        }
        if (this.field_f) {
          this.field_b.setActiveTextureStage(1, (byte) 101);
          this.field_b.setActiveTextureBinding(this.field_h[param1 - 1], -9135);
          this.field_b.setActiveTextureStage(0, (byte) 104);
        }
    }

    final static void setAppletStartupMarker(int param0, java.applet.Applet param1) {
        String stackIn_6_2 = null;
        try {
          QuickChatPhraseDefinition.field_u = true;
          String var2 = "tuhstatbut";
          String var3 = "rvnadlm";
          long var4 = -1L;
          CrossfadingMidiPcmStream.writeBrowserCookie(var2, var3, var4, param1, 0);
          if (param0 != 26099) {
            java.awt.Color var6 = (java.awt.Color) null;
            HardwareNormalCubeMapEffect.drawStartupProgressBar((String) null, (java.awt.Color) null, -128, 49, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_5_0 = var2_ref;
          StringBuilder stackIn_5_1 = new StringBuilder().append("oj.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final boolean isEffectSupported(int param0) {
        if (param0 != 3) {
          this.enableEffect(true, (byte) -77);
        }
        return true;
    }

    static {
        field_g = 0;
    }
}
