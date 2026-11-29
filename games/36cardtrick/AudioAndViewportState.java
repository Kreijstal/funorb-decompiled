/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AudioAndViewportState {
    static volatile boolean field_d;
    static int[] field_a;
    static String field_b;
    static String field_c;
    static int[] field_e;

    final static boolean rankingEntryPrecedes(int param0, int param1, boolean param2, int param3) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        int var5Lifetime2;
        if (param2) {
          if (ConfirmedEmailAvailabilityValidator.field_n[param1] < ConfirmedEmailAvailabilityValidator.field_n[param3]) {
            return true;
          }
          if (ConfirmedEmailAvailabilityValidator.field_n[param1] > ConfirmedEmailAvailabilityValidator.field_n[param3]) {
            return false;
          }
          if (CheckboxRenderer.field_l[param1] < CheckboxRenderer.field_l[param3]) {
            return true;
          }
          if (CheckboxRenderer.field_l[param1] > CheckboxRenderer.field_l[param3]) {
            return false;
          }
          if (param0 != -29680) {
            field_a = (int[]) null;
          }
          var4 = AchievementQueueAndOverlayResources.field_c[param1] + (ProxySocketConnector.field_h[param1] + TextLayout.field_b[param1]);
          var5 = AchievementQueueAndOverlayResources.field_c[param3] + TextLayout.field_b[param3] + ProxySocketConnector.field_h[param3];
          if (var4 < var5) {
            return true;
          }
          if (var5 < var4) {
            return false;
          }
          return !(param3 <= param1);
        }
        if (CheckboxRenderer.field_l[param1] < CheckboxRenderer.field_l[param3]) {
          return true;
        }
        if (CheckboxRenderer.field_l[param1] > CheckboxRenderer.field_l[param3]) {
          return false;
        }
        if (ConfirmedEmailAvailabilityValidator.field_n[param3] > ConfirmedEmailAvailabilityValidator.field_n[param1]) {
          return true;
        }
        if (ConfirmedEmailAvailabilityValidator.field_n[param3] < ConfirmedEmailAvailabilityValidator.field_n[param1]) {
          return false;
        }
        if (param0 == -29680) {
          var4Lifetime1 = AchievementQueueAndOverlayResources.field_c[param1] + (ProxySocketConnector.field_h[param1] + TextLayout.field_b[param1]);
          var5Lifetime1 = AchievementQueueAndOverlayResources.field_c[param3] + TextLayout.field_b[param3] + ProxySocketConnector.field_h[param3];
          if (var4Lifetime1 < var5Lifetime1) {
            return true;
          }
          if (var5Lifetime1 < var4Lifetime1) {
            return false;
          }
          return !(param3 <= param1);
        }
        field_a = (int[]) null;
        var4Lifetime2 = AchievementQueueAndOverlayResources.field_c[param1] + (ProxySocketConnector.field_h[param1] + TextLayout.field_b[param1]);
        var5Lifetime2 = AchievementQueueAndOverlayResources.field_c[param3] + TextLayout.field_b[param3] + ProxySocketConnector.field_h[param3];
        if (var4Lifetime2 < var5Lifetime2) {
          return true;
        }
        if (var5Lifetime2 < var4Lifetime2) {
          return false;
        }
        if (param3 <= param1) {
          return false;
        }
        return true;
    }

    final static void initializeGameAudioOutputs(java.awt.Component param0, int param1, byte param2, PlatformTaskDispatcher param3, boolean param4) {
        AudioOutput.configureAudio(param1, param4, 10);
        RankingAndAccountDialogSupport.field_e = AudioOutput.createOutput(param3, param0, 0, 22050);
        GameConnectionState.field_g = AudioOutput.createOutput(param3, param0, 1, 1024);
        AccountCreationResultPanel.field_tb = new PcmStreamMixer();
        if (param2 <= 66) {
          return;
        }
        try {
          GameConnectionState.field_g.setRootStream(AccountCreationResultPanel.field_tb);
          LoginAndSoundState.field_e = new PcmStreamMixer();
          RankingAndAccountDialogSupport.field_e.setRootStream(LoginAndSoundState.field_e);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "oa.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_c = null;
        field_a = null;
        if (param0 != 109) {
          return;
        }
        field_e = null;
    }

    static {
        field_a = new int[8192];
        field_b = "Just play";
        field_e = new int[8192];
        field_c = "Click";
        field_d = false;
    }
}
