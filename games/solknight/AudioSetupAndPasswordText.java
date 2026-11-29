/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AudioSetupAndPasswordText {
    static String field_a;

    public static void clearStaticReferences(int param0) {
        if (param0 != 37) {
          AudioSetupAndPasswordText.clearStaticReferences(-37);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void initializeGameAudioOutputs(PlatformTaskDispatcher param0, boolean param1, int param2, int param3, java.awt.Component param4, MidiPcmStream param5, boolean param6, int param7) {
        try {
          PcmPlayerService.configureAudio(param7, param1, 10);
          if (param6) {
            field_a = (String) null;
          }
          RichTextWidget.field_P = PcmPlayerService.createOutput(param0, param4, 0, param2);
          StatefulWidgetTheme.field_r = PcmPlayerService.createOutput(param0, param4, 1, param3);
          HighscoreMenuResources.field_f = new PcmStreamMixer();
          FullscreenAndPlanetResources.field_a = 1000 * param3 / param7;
          StatefulWidgetTheme.field_r.setRootStream(HighscoreMenuResources.field_f);
          NameSuggestionsPanel.field_I = param5;
          NameSuggestionsPanel.field_I.setMasterVolume(1349013231, PendingAchievementNotice.field_k);
          RichTextWidget.field_P.setRootStream(NameSuggestionsPanel.field_I);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ub.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ')');
        }
    }

    final static String decodeBase37DisplayName(int param0, long param1) {
        long var7 = 0L;
        int var9 = 0;
        int var10 = 0;
        StringBuilder discarded$0 = null;
        int var11 = SolKnight.field_L ? 1 : 0;
        if (0L >= param1) {
          return null;
        }
        if (param1 >= 6582952005840035281L) {
          return null;
        }
        if (0L == param1 % 37L) {
          return null;
        }
        int var3 = 0;
        long var4 = param1;
        while (var4 != 0L) {
          var4 = var4 / 37L;
          var3++;
        }
        StringBuilder var6 = new StringBuilder(var3);
        while (param1 != 0L) {
          var7 = param1;
          param1 = param1 / 37L;
          var9 = MouseWheelInput.field_f[(int)(-(param1 * 37L) + var7)];
          if (var9 == 95) {
            var10 = var6.length() - 1;
            var9 = 160;
            var6.setCharAt(var10, Character.toUpperCase(var6.charAt(var10)));
          }
          discarded$0 = var6.append((char) var9);
        }
        if (param0 < -35) {
          var6.reverse();
          var6.setCharAt(0, Character.toUpperCase(var6.charAt(0)));
          return var6.toString();
        }
        MidiPcmStream var12 = (MidiPcmStream) null;
        AudioSetupAndPasswordText.initializeGameAudioOutputs((PlatformTaskDispatcher) null, true, 99, 116, (java.awt.Component) null, (MidiPcmStream) null, false, 43);
        var6.reverse();
        var6.setCharAt(0, Character.toUpperCase(var6.charAt(0)));
        return var6.toString();
    }

    static {
        field_a = "Passwords must be between 5 and 20 characters long";
    }
}
