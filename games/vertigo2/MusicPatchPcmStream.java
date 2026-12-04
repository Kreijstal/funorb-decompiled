/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchPcmStream extends PcmStream {
    static String field_x;
    private MidiPcmStream field_s;
    static String field_A;
    IntrusiveDeque field_w;
    static int field_B;
    PcmStreamMixer field_z;
    static UiPanel field_t;
    static int field_u;
    static String field_v;
    static boolean field_y;
    static Model field_r;

    final static void initializeQuickChatMenu(BitmapFont param0, int param1, Archive param2) {
        int var8 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        QuickChatCategoryDefinition var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        Throwable var10 = null;
        Throwable var11 = null;
        int[] var15 = null;
        var9 = Vertigo2.field_L ? 1 : 0;
        try {
          var3_int = QuickChatHelpPanel.field_Lb;
          BirthDateChatEnableForm.field_L = new UiPanel(0L, (UiPanel) null);
          if (param2 == null) {
            var10 = (Throwable) null;
            HuffmanCodec.reportClientError((Throwable) null, "QC1", 0);
            return;
          }
          param2.field_b = false;
          param2.field_d = 0;
          QuickChatAndAccountResources.field_d = new QuickChatCategoryArchive(var3_int, param2, param2);
          KeyboardAndQuickChatResources.field_k = new QuickChatPhraseArchive(var3_int, param2, param2, new TextureFilterFactory());
          var4 = ResizableModalDialog.findDefaultQuickChatCategory((byte) -113);
          if (var4 == null) {
            var11 = (Throwable) null;
            HuffmanCodec.reportClientError((Throwable) null, "QC2", 0);
            return;
          }
          MusicPatchNode.initializeQuickChatHelpShortcut(var4, 97);
          NineSliceFrame.field_g = DiskArchiveRequest.createWidgetColorTheme(5138823, 0, 1513239, 2245737, 4020342, 1513239, 1127256, (BitmapFont) null, 65793, 65793, param1 ^ 94, 65793, 8947848);
          GameMenuScreen.field_c = DiskArchiveRequest.createWidgetColorTheme(0, 16764006, 0, 0, 0, 0, 0, param0, 0, 0, 88, 0, 0);
          DefaultTextWidgetRenderer.field_h = DiskArchiveRequest.createWidgetColorTheme(0, 16777215, 0, 0, 0, 0, 0, param0, 0, 0, 125, 0, 0);
          var5 = SoftwareRasterizer.field_e;
          var6 = SoftwareRasterizer.field_j;
          var15 = SoftwareRasterizer.field_l;
          ChatPanelSetup.field_g = new Sprite(10, 14);
          ChatPanelSetup.field_g.bindAsRenderTarget();
          for (var8 = param1; var8 < 7; var8++) {
            SoftwareRasterizer.drawVerticalLine(var8, 1 + var8, -(var8 << 1) + 14, 16777215);
          }
          SoftwareRasterizer.setRasterBuffer(var15, var5, var6);
          ValidationStatusIcon.field_H = ProgressMessageDialog.buildQuickChatCategoryMenu(DefaultTextWidgetRenderer.field_h, GameMenuScreen.field_c, var4, 10, NineSliceFrame.field_g);
          BirthDateChatEnableForm.field_L.field_M = new IntrusiveDeque();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("rq.L(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static Sprite loadSpriteByName(Archive param0, String param1, String param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        Sprite stackIn_2_0 = null;
        Sprite stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != 98) {
            stackIn_2_0 = (Sprite) null;
            return stackIn_2_0;
          }
          var4_int = param0.getGroupIdByName((byte) 120, param2);
          var5 = param0.getFileIdByName(var4_int, param1, 96);
          stackIn_4_0 = SpriteLookupAndChatRateLimit.loadFirstRgbOrArgbSpriteById(param0, var5, (byte) -94, var4_int);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("rq.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    final void skipFrames(int param0) {
        int var2;
        MusicPatchNode var3;
        int var4;
        var4 = Vertigo2.field_L ? 1 : 0;
        this.field_z.skipFrames(param0);
        var3 = (MusicPatchNode) (this.field_w.beginBackward((byte) 100));
        while (var3 != null) {
          if (!this.field_s.isVoiceInactive(-1, var3)) {
            var2 = param0;
            do {
              if (var2 <= var3.field_H) {
                this.skipVoiceFrames(-1, var2, var3);
                var3.field_H = var3.field_H - var2;
                break;
              }
              this.skipVoiceFrames(-1, var3.field_H, var3);
              var2 = var2 - var3.field_H;
            } while (!this.field_s.updateVoice(0, var3, var2, (int[]) null, (byte) 121));
          }
          var3 = (MusicPatchNode) (this.field_w.nextBackward(43));
        }
    }

    private final void skipVoiceFrames(int param0, int param1, MusicPatchNode param2) {
        MidiPcmStream stackIn_6_0 = null;
        MusicPatchNode stackIn_6_1 = null;
        int stackIn_6_2 = 0;
        boolean stackIn_7_3;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        try {
          if (~(4 & this.field_s.field_N[param2.field_q]) != param0 &&
            param2.field_E < 0) {
            var4_int = this.field_s.field_B[param2.field_q] / AudioOutput.field_u;
            var5 = (1048575 + (var4_int - param2.field_o)) / var4_int;
            param2.field_o = 1048575 & var4_int * param1 + param2.field_o;
            if (param1 >= var5) {
              if (0 == this.field_s.field_H[param2.field_q]) {
                param2.field_J = SamplePlaybackStream.createForSampleStep(param2.field_z, param2.field_J.getSampleStepMagnitude(), param2.field_J.getTargetVolume(), param2.field_J.getPan());
              } else {
                param2.field_J = SamplePlaybackStream.createForSampleStep(param2.field_z, param2.field_J.getSampleStepMagnitude(), 0, param2.field_J.getPan());
                stackIn_6_0 = this.field_s;
                stackIn_6_1 = (MusicPatchNode) (param2);
                stackIn_6_2 = 92;
                stackIn_7_3 = !(param2.field_K.field_n[param2.field_B] >= 0);
                ((MidiPcmStream) (Object) stackIn_6_0).applySampleOffset(stackIn_6_1, (byte) stackIn_6_2, stackIn_7_3);
              }
              if (param2.field_K.field_n[param2.field_B] < 0) {
                param2.field_J.setLoopCount(-1);
              }
              param1 = param2.field_o / var4_int;
            }
          }
          param2.field_J.skipFrames(param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_17_0 = var4;
          stackIn_17_1 = new StringBuilder().append("rq.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_x = null;
        field_r = null;
        field_v = null;
        field_A = null;
        field_t = null;
        if (param0 != 0) {
          field_y = true;
        }
    }

    private final void renderVoiceFrames(int param0, int[] param1, int param2, byte param3, MusicPatchNode param4, int param5) {
        MidiPcmStream stackIn_12_0 = null;
        MusicPatchNode stackIn_12_1 = null;
        int stackIn_12_2 = 0;
        boolean stackIn_13_3;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        SamplePlaybackStream var11 = null;
        int var12 = 0;
        Archive var13 = null;
        var12 = Vertigo2.field_L ? 1 : 0;
        try {
          if (0 != (4 & this.field_s.field_N[param4.field_q]) &&
            param4.field_E < 0) {
            var7_int = this.field_s.field_B[param4.field_q] / AudioOutput.field_u;
            while (true) {
              var8 = (1048575 - (-var7_int + param4.field_o)) / var7_int;
              if (param2 < var8) {
                param4.field_o = param4.field_o + param2 * var7_int;
                break;
              }
              param4.field_J.mixInto(param1, param0, var8);
              param4.field_o = param4.field_o + (var8 * var7_int - 1048576);
              param0 = param0 + var8;
              param2 = param2 - var8;
              var9 = AudioOutput.field_u / 100;
              var10 = 262144 / var7_int;
              if (var9 > var10) {
                var9 = var10;
              }
              var11 = param4.field_J;
              if (this.field_s.field_H[param4.field_q] != 0) {
                param4.field_J = SamplePlaybackStream.createForSampleStep(param4.field_z, var11.getSampleStepMagnitude(), 0, var11.getPan());
                stackIn_12_0 = this.field_s;
                stackIn_12_1 = (MusicPatchNode) (param4);
                stackIn_12_2 = 87;
                stackIn_13_3 = !(param4.field_K.field_n[param4.field_B] >= 0);
                ((MidiPcmStream) (Object) stackIn_12_0).applySampleOffset(stackIn_12_1, (byte) stackIn_12_2, stackIn_13_3);
                param4.field_J.rampVolume(var9, var11.getTargetVolume());
              } else {
                param4.field_J = SamplePlaybackStream.createForSampleStep(param4.field_z, var11.getSampleStepMagnitude(), var11.getTargetVolume(), var11.getPan());
              }
              if (0 > param4.field_K.field_n[param4.field_B]) {
                param4.field_J.setLoopCount(-1);
              }
              var11.fadeOutAndUnlink(var9);
              var11.mixInto(param1, param0, -param0 + param5);
              if (!var11.hasRemainingRampFrames()) {
                continue;
              }
              this.field_z.addChildStream(var11);
            }
          }
          param4.field_J.mixInto(param1, param0, param2);
          if (param3 < 49) {
            var13 = (Archive) null;
            MusicPatchPcmStream.initializeQuickChatMenu((BitmapFont) null, 118, (Archive) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("rq.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param5).append(')').toString());
        }
    }

    final static void openGameNoticeOverlay(boolean param0, byte param1, int param2, boolean param3, String param4) {
        String stackIn_4_0 = null;
        int stackIn_25_0 = 0;
        String stackIn_25_1 = null;
        boolean stackIn_26_2 = false;
        int stackIn_36_0 = 0;
        int stackIn_37_1 = 0;
        RuntimeException stackIn_42_0 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        String var12 = null;
        int var8Lifetime1;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        var11 = Vertigo2.field_L ? 1 : 0;
        try {
          CurveTextureFilter.field_D = param2;
          MandelbrotTextureFilter.field_z = true;
          var7 = 55 / ((23 - param1) / 41);
          var12 = param4;
          if (param0) {
            stackIn_4_0 = ResizableModalDialog.field_Q;
          } else {
            stackIn_4_0 = CellularNoiseTextureFilter.field_M;
          }
          var6 = stackIn_4_0;
          if (CurveTextureFilter.field_D == 0) {
            var8 = CellularNoiseTextureFilter.wrapBalancedText(480, var12, (byte) 79, RotationQuaternion.field_n, ReflectionCheckRequest.field_s);
            var9 = 3 + var8;
            MusicPatch.field_y = new String[var9];
            ClientException.field_f = new int[var9];
            for (var10 = 0; var9 > var10; var10++) {
              ClientException.field_f[var10] = -1;
            }
            PlayerNameAndMenuSupport.field_c = new int[2];
            for (var10 = 0; var8 > var10; var10++) {
              MusicPatch.field_y[var10] = RotationQuaternion.field_n[var10];
            }
            MusicPatch.field_y[var9 - 3] = "";
            MusicPatch.field_y[var9 - 2] = var6;
            ClientException.field_f[-2 + var9] = 0;
            PlayerNameAndMenuSupport.field_c[0] = 1;
            MusicPatch.field_y[-1 + var9] = ValidationStatusIcon.field_N;
            ClientException.field_f[-1 + var9] = 1;
            PlayerNameAndMenuSupport.field_c[1] = 2;
          } else {
            if (CurveTextureFilter.field_D != 1) {
              throw new IllegalArgumentException();
            }
            var8 = CellularNoiseTextureFilter.wrapBalancedText(480, var12, (byte) 99, RotationQuaternion.field_n, ReflectionCheckRequest.field_s);
            var9 = 2 + var8;
            MusicPatch.field_y = new String[var9];
            ClientException.field_f = new int[var9];
            for (var10 = 0; var10 < var9; var10++) {
              ClientException.field_f[var10] = -1;
            }
            PlayerNameAndMenuSupport.field_c = new int[1];
            for (var10 = 0; var8 > var10; var10++) {
              MusicPatch.field_y[var10] = RotationQuaternion.field_n[var10];
            }
            MusicPatch.field_y[-2 + var9] = "";
            MusicPatch.field_y[-1 + var9] = ValidationStatusIcon.field_N;
            ClientException.field_f[var9 - 1] = 0;
            PlayerNameAndMenuSupport.field_c[0] = 2;
          }
          FractalNoiseTextureFilter.field_G.itemCount = PlayerNameAndMenuSupport.field_c.length;
          var8Lifetime1 = 0;
          for (var9Lifetime1 = 0; MusicPatch.field_y.length > var9Lifetime1; var9Lifetime1++) {
            stackIn_25_0 = 121;
            stackIn_25_1 = MusicPatch.field_y[var9Lifetime1];
            stackIn_26_2 = !(ClientException.field_f[var9Lifetime1] < 0);
            var10Lifetime1 = RadialSelectorWidget.measureSelectedFontTextWidth(stackIn_25_0, stackIn_25_1, stackIn_26_2);
            if (ClientException.field_f[var9Lifetime1] != -1) {
              var10Lifetime1 = var10Lifetime1 + AppletNavigationSupport.field_a * 2;
            }
            if (var10Lifetime1 > var8Lifetime1) {
              var8Lifetime1 = var10Lifetime1;
            }
          }
          AccountPacketAndNumericSupport.field_d = -(var8Lifetime1 >> 1) + var8Lifetime1 + QuickChatAndAccountResources.field_a;
          TextHotspotBounds.field_o = -(var8Lifetime1 >> 1) + QuickChatAndAccountResources.field_a;
          MedalTimeAndNameStatus.field_d = FractalNoiseTextureFilter.field_G.itemCount * (ThreeSliceButtonStyle.field_y + LoginDialogState.field_h << 1);
          for (var9Lifetime2 = 0; var9Lifetime2 < MusicPatch.field_y.length; var9Lifetime2++) {
            stackIn_36_0 = MedalTimeAndNameStatus.field_d;
            if (ClientException.field_f[var9Lifetime2] >= 0) {
              stackIn_37_1 = TextFieldStyle.field_v;
            } else {
              stackIn_37_1 = ResignationAndConnectionState.field_a;
            }
            MedalTimeAndNameStatus.field_d = stackIn_36_0 + stackIn_37_1;
          }
          TextureMaterialProperties.field_d = -(MedalTimeAndNameStatus.field_d >> 1) + MouseClickAndLobbyFrameState.field_b;
          FractalNoiseTextureFilter.field_G.initializeSelection(param3, StripedProgressWidget.hitTestNoticeOverlayRow(MenuProjectionAndPointerState.field_d, true, PacketBuffer.field_n), 0, (byte) 80);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_42_0 = var5;
          stackIn_42_1 = new StringBuilder().append("rq.K(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_42_0), ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(')').toString());
        }
    }

    final static void drawTranslucentDialogFrame(int param0, int param1, int param2, int param3, int param4, int param5) {
        Sprite var6 = new Sprite(param1, param0);
        int var7 = 47 % ((3 - param4) / 57);
        var6.bindAsRenderTarget();
        SoftwareRasterizer.fillRoundedRectangle(0, 0, param1, param0, 12, 5921370);
        SoftwareRasterizer.fillRoundedRectangle(4, 4, -8 + param1, -8 + param0, 8, 0);
        TextLayout.field_g.setAsRasterTarget(-125);
        SoftwareRasterizer.fillRoundedRectangleAlpha(param3, param2, param1, param0, 12, 0, param5);
        var6.draw(param3, param2);
    }

    final void mixInto(int[] param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        MusicPatchNode var6 = null;
        int var7 = 0;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var7 = Vertigo2.field_L ? 1 : 0;
        try {
          this.field_z.mixInto(param0, param1, param2);
          var6 = (MusicPatchNode) (this.field_w.beginBackward((byte) 100));
          while (var6 != null) {
            stackIn_4_0 = this.field_s.isVoiceInactive(-1, var6);
            boolean decompiledFrameCompleted0 = true;
            if (!stackIn_4_0) {
              var4_int = param1;
              var5 = param2;
              while (var5 > var6.field_H) {
                this.renderVoiceFrames(var4_int, param0, var6.field_H, (byte) 73, var6, var5 + var4_int);
                var5 = var5 - var6.field_H;
                var4_int = var4_int + var6.field_H;
                if (this.field_s.updateVoice(var4_int, var6, var5, param0, (byte) 114)) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted0) {
                this.renderVoiceFrames(var4_int, param0, var5, (byte) 120, var6, var5 + var4_int);
                var6.field_H = var6.field_H - var5;
              }
            }
            var6 = (MusicPatchNode) (this.field_w.nextBackward(35));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("rq.G(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final PcmStream firstChildStream() {
        MusicPatchNode var1 = (MusicPatchNode) (this.field_w.beginBackward((byte) 100));
        if (var1 == null) {
          return null;
        }
        if (var1.field_J != null) {
          return (PcmStream) ((Object) var1.field_J);
        }
        return this.nextChildStream();
    }

    MusicPatchPcmStream(MidiPcmStream param0) {
        this.field_w = new IntrusiveDeque();
        this.field_z = new PcmStreamMixer();
        try {
          this.field_s = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "rq.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final PcmStream nextChildStream() {
        MusicPatchNode var1_ref = null;
        int var2 = Vertigo2.field_L ? 1 : 0;
        do {
          var1_ref = (MusicPatchNode) (this.field_w.nextBackward(119));
          if (var1_ref == null) {
            return null;
          }
        } while (var1_ref.field_J == null);
        return (PcmStream) ((Object) var1_ref.field_J);
    }

    final static boolean getAccountCreationCheckboxValue(byte param0) {
        if (param0 <= 13) {
          field_x = (String) null;
        }
        return ArchiveProvider.field_b;
    }

    final int getSchedulingCost() {
        return 0;
    }

    static {
        field_A = "Purple";
        field_B = 0;
        field_x = "Blue";
        field_v = "Players";
        field_y = false;
    }
}
