/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CheckboxPainter implements WidgetRenderer {
    static FullscreenFocusCanvas field_a;
    static String field_b;

    final static boolean scheduleSessionReconnect(int param0) {
        if (param0 == 15000) {
          ClientErrorAndReconnectState.field_a = true;
          UnderlinedActionTextPainter.field_b = MonotonicClientClock.correctedCurrentTimeMillis(param0 - 15076) + 15000L;
          return SoundCache.field_d == 11 ? true : false;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        CheckboxPainter.loadSharedGameSoundBanks(83, (ResourceArchive) null, (ResourceArchive) null);
        ClientErrorAndReconnectState.field_a = true;
        UnderlinedActionTextPainter.field_b = MonotonicClientClock.correctedCurrentTimeMillis(param0 - 15076) + 15000L;
        return SoundCache.field_d == 11 ? true : false;
    }

    final static void loadSharedGameSoundBanks(int param0, ResourceArchive param1, ResourceArchive param2) {
        ToggleBoxPainter.aircraftEngineSamples = TitleFontSpriteDataState.loadNamedPcmSamples(param1, param0 ^ 102, param2, TextureCombineSource.field_a, (boolean[]) null);
        boolean[] var5 = (boolean[]) null;
        GameAudioAndFullscreenSupport.field_c = TitleFontSpriteDataState.loadNamedPcmSamples(param1, -107, param2, SavedGameEntry.field_d, (boolean[]) null);
        if (param0 != -4) {
          return;
        }
        try {
          boolean[] var6 = (boolean[]) null;
          FramePresentationException.field_g = TitleFontSpriteDataState.loadNamedPcmSamples(param1, -114, param2, IntegerPayloadNode.field_g, (boolean[]) null);
          OpenGlVolumeTextureData.field_b = MusicAndSampleBankState.loadPcmSampleGroups(param1, 19501, StandardContentDialog.field_T, param2, FullscreenFocusNoticeAndAudioState.field_d);
          TextureMaterialDefinition.upgradeSounds = TitleFontSpriteDataState.loadNamedPcmSamples(param1, -76, param2, DualLinkNode.field_k, FullscreenUnavailableAndAccountState.field_j);
          FloatFramebufferEffect.field_i = TitleFontSpriteDataState.loadNamedPcmSamples(param1, -114, param2, DualLinkNode.field_g, NativeLibraryArchiveAndMembershipState.field_c);
          OpenGlVolumeTexture.field_o = SynthesizedSoundEffect.loadByName(param2, "", UnderlinedActionTextPainter.field_c).toPcmSample();
          FixedPointNoiseVolumeGenerator.field_a = SynthesizedSoundEffect.loadByName(param2, "", ResizableModalDialog.field_C).toPcmSample();
          HuffmanDecodeTree.field_b = SynthesizedSoundEffect.loadByName(param2, "", OpenGlUnlitMaterialEffect.field_e).toPcmSample();
          SynthesizedSoundEffect.loadByName(param2, "", ArchiveNetworkClient.field_q).toPcmSample();
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "jf.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paintWidget(boolean param0, int param1, int param2, UiWidget param3, int param4) {
        String stackIn_13_2 = null;
        try {
          if (param1 != -7592) {
            field_b = (String) null;
          }
          int var6_int = param2 + param3.field_p;
          int var7 = param4 + param3.field_h;
          BinaryRequestAndTextFieldSupport.drawBeveledWidgetBorder(var7, (byte) 70, var6_int, param3.field_q, param3.field_n);
          Sprite var8 = LoginIdentifierKind.field_c[1];
          if (param3 instanceof InteractiveWidget &&
            ((InteractiveWidget) (param3)).field_s) {
            var8.drawAdditive(var6_int + (1 + (param3.field_q - var8.fullWidth >> 1)), (param3.field_n - var8.fullHeight >> 1) + var7 + 1, 256);
          }
          if (!param3.isFocused(28660)) {
            return;
          }
          TextLineMetrics.drawClippedDottedRectangle(var7 + 2, param3.field_n - 4, param3.field_q - 4, 2 + var6_int, 112);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var6 = decompiledCaughtException;
          RuntimeException stackIn_12_0 = var6;
          StringBuilder stackIn_12_1 = new StringBuilder().append("jf.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(')').toString());
        }
    }

    final static java.net.URL applyAppletSessionSettingsToUrl(java.applet.Applet param0, java.net.URL param1, int param2) {
        Object var3 = null;
        String stackIn_11_2 = null;
        String stackIn_14_2 = null;
        try {
          int var4 = -106 % ((param2 - 0) / 46);
          var3 = null;
          Object var5 = null;
          if (OpenGlPbuffer.field_r != null &&
            !OpenGlPbuffer.field_r.equals(param0.getParameter("settings"))) {
            var3 = OpenGlPbuffer.field_r;
            var5 = var3;
            var5 = var3;
          }
          if (SoftwareDepthBuffer.field_d != null &&
            !SoftwareDepthBuffer.field_d.equals(param0.getParameter("session"))) {
            var5 = SoftwareDepthBuffer.field_d;
          }
          java.net.URL stackIn_7_0 = OpenGlShaderObject.rewriteAppletUrlContext(param1, (String) (var3), (String) (var5), 122, -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          Object stackIn_10_0 = var3;
          StringBuilder stackIn_10_1 = new StringBuilder().append("jf.F(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          StringBuilder stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) (stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -11) {
          return;
        }
        field_a = null;
    }

    final static boolean shouldRankStatisticsRowFirst(int param0, boolean param1, byte param2, int param3) {
        if (param1) {
          if (DualLinkDequeIterator.field_c[param0] > DualLinkDequeIterator.field_c[param3]) {
            return true;
          }
          if (DualLinkDequeIterator.field_c[param3] > DualLinkDequeIterator.field_c[param0]) {
            return false;
          }
          if (NoisePlaneSampler.field_a[param0] > NoisePlaneSampler.field_a[param3]) {
            return true;
          }
          if (NoisePlaneSampler.field_a[param3] > NoisePlaneSampler.field_a[param0]) {
            return false;
          }
          int var4 = AgeAndCancelLabels.field_c[param3] + TurbulenceNoiseVolume.field_p[param3] + DraggableWidgetContainer.field_C[param3];
          if (param2 != 67) {
            CheckboxPainter.shouldRankStatisticsRowFirst(121, false, (byte) -23, -25);
          }
          int var5 = TurbulenceNoiseVolume.field_p[param0] + DraggableWidgetContainer.field_C[param0] + AgeAndCancelLabels.field_c[param0];
          if (var5 > var4) {
            return true;
          }
          if (var4 > var5) {
            return false;
          }
          return !(param3 >= param0);
        }
        if (NoisePlaneSampler.field_a[param3] < NoisePlaneSampler.field_a[param0]) {
          return true;
        }
        if (NoisePlaneSampler.field_a[param3] > NoisePlaneSampler.field_a[param0]) {
          return false;
        }
        if (DualLinkDequeIterator.field_c[param3] < DualLinkDequeIterator.field_c[param0]) {
          return true;
        }
        if (DualLinkDequeIterator.field_c[param3] > DualLinkDequeIterator.field_c[param0]) {
          return false;
        }
        int var4Lifetime1 = AgeAndCancelLabels.field_c[param3] + TurbulenceNoiseVolume.field_p[param3] + DraggableWidgetContainer.field_C[param3];
        if (param2 == 67) {
          int var5Lifetime1 = TurbulenceNoiseVolume.field_p[param0] + DraggableWidgetContainer.field_C[param0] + AgeAndCancelLabels.field_c[param0];
          if (var5Lifetime1 > var4Lifetime1) {
            return true;
          }
          if (var4Lifetime1 > var5Lifetime1) {
            return false;
          }
          return !(param3 >= param0);
        }
        CheckboxPainter.shouldRankStatisticsRowFirst(121, false, (byte) -23, -25);
        int var5Lifetime2 = TurbulenceNoiseVolume.field_p[param0] + DraggableWidgetContainer.field_C[param0] + AgeAndCancelLabels.field_c[param0];
        if (var5Lifetime2 > var4Lifetime1) {
          return true;
        }
        if (var4Lifetime1 > var5Lifetime2) {
          return false;
        }
        if (param3 >= param0) {
          return false;
        }
        return true;
    }

    static {
        field_b = "Error connecting to server. Please try using a different server.";
    }
}
