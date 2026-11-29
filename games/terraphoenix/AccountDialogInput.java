/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountDialogInput {
    static String field_a;
    static int field_c;
    static java.security.SecureRandom field_b;
    static Sprite field_d;

    final static void updateAccountDialogInput(int param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Terraphoenix.field_V;
        try {
          if (!ProgressMessageDialog.hasOpenAccountDialog(param0 + 8187)) {
            if (null != ClientSharedState.field_b &&
              ClientSharedState.field_b.field_d) {
              SquadMemberProfile.exitFullscreen((byte) 82);
              RegistrationAgreementPane.field_J.showDialog((UiWidget) (new FullscreenStatusDialog(RegistrationAgreementPane.field_J, ProxySocketConnector.field_e)), (byte) -1);
            }
            return;
          }
          RegistrationAgreementPane.field_J.processPointerInput(true, ContactListEntry.field_Hb, ContactLookupAndConnectionTiming.field_g, 120);
          if (param0 != -8177) {
            AccountDialogInput.updateAccountDialogInput(87);
          }
          RegistrationAgreementPane.field_J.advanceDialogs((byte) 126);
          while (DefaultTextWidgetRenderer.pollKeyboardEvent(1)) {
            RegistrationAgreementPane.field_J.processKeyInput(KeyboardState.field_c, SectorCacheStore.field_g, (byte) -116);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "vk.C(" + param0 + ')');
        }
    }

    final static LoginMethodPreference readRememberedLoginMethod(boolean param0, java.applet.Applet param1) {
        int var4 = 0;
        String var2 = null;
        RuntimeException var2_ref = null;
        LoginMethodPreference[] var3 = null;
        LoginMethodPreference var5 = null;
        int var6 = 0;
        LoginMethodPreference stackIn_4_0 = null;
        LoginMethodPreference stackIn_10_0 = null;
        LoginMethodPreference stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Terraphoenix.field_V;
        try {
          var2 = CachedArchiveSource.getCookieValue(-119, "jagex-last-login-method", param1);
          if (var2 == null) {
            stackIn_4_0 = MusicPatchEnvelope.field_j;
            return stackIn_4_0;
          }
          var3 = AccountFormAndCountryList.getLoginMethodPreferences(param0);
          for (var4 = 0; var3.length > var4; var4++) {
            var5 = var3[var4];
            if (var5.matchesLoginMethod((byte) -126, var2)) {
              stackIn_10_0 = var5;
              return stackIn_10_0;
            }
          }
          stackIn_13_0 = MusicPatchEnvelope.field_j;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_16_0 = var2_ref;
          stackIn_16_1 = new StringBuilder().append("vk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 10417) {
          field_b = null;
          field_a = null;
          field_d = null;
          return;
        }
        field_b = (java.security.SecureRandom) null;
        field_b = null;
        field_a = null;
        field_d = null;
    }

    static {
        field_a = "UFO preparing to launch";
        field_c = 640;
    }
}
