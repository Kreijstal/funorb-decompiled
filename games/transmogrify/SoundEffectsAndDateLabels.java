/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundEffectsAndDateLabels {
    static CrossfadingMidiPcmStream field_a;
    static String[] field_b;
    static int[][] field_c;

    public static void clearStaticReferences(int param0) {
        if (param0 != 96) {
          PcmSample var2 = (PcmSample) null;
          SoundEffectsAndDateLabels.playSoundEffect((byte) 74, -122, (PcmSample) null);
        }
        field_b = null;
        field_c = (int[][]) null;
        field_a = null;
    }

    final static SoundPlaybackNode playSoundEffect(byte param0, int param1, PcmSample param2) {
        RuntimeException var3 = null;
        SoundPlaybackNode stackIn_2_0 = null;
        SoundPlaybackNode stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > 69) {
            stackIn_4_0 = SoundPlaybackAndDrawingState.registerSoundEffectPlayback(PcmSampleStream.createForPlaybackRateWithScaledVolumeAndPan(param2, 100, 96, param1), 4);
            return stackIn_4_0;
          }
          stackIn_2_0 = (SoundPlaybackNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("jj.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static void prepareLeaderboardRankingRows(byte param0, int param1) {
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var2_intLifetime1;
        var3 = Transmogrify.field_A ? 1 : 0;
        try {
          GameMenuScreen.sortRankingRows(param1, MatchingFieldValidator.field_l, true, true, TileLayoutAndRequestSupport.field_d, 0, InputValidationIssue.field_c);
          for (var2_int = 0; var2_int < MatchingFieldValidator.field_l; var2_int++) {
            ClientClockAndArchiveSupport.field_d[var2_int + param1] = var2_int;
          }
          GameMenuScreen.sortRankingRows(param1 + param1, param1 + MatchingFieldValidator.field_l, true, false, TextLayout.field_a, param1, MenuPageTransitions.field_a);
          var2_intLifetime1 = 60 / ((param0 - 80) / 34);
          if (MatchingFieldValidator.field_l > param1) {
            MatchingFieldValidator.field_l = param1;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var2), "jj.B(" + param0 + ',' + param1 + ')');
        }
    }

    final static void showAccountPrompt(boolean param0, String param1, int param2) {
        try {
          OverlayTextAndLoginSupport.field_b = param0;
          AccountAndGraphicsLoadingResources.field_g = true;
          SecondaryNodeDequeIterator.field_d = new ProgressMessageDialog(ResourceArchive.field_f, ArchiveRequest.field_q, param1, AccountInputAndLoginState.field_d, OverlayTextAndLoginSupport.field_b);
          ResourceArchive.field_f.showDialog((UiWidget) (SecondaryNodeDequeIterator.field_d), (byte) -71);
          if (param2 != 1702) {
            field_c = (int[][]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "jj.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_b = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
    }
}
