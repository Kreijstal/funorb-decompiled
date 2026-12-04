/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginIdentifierAndAudioState {
    static SavedGameEntry[] field_b;
    static String field_a;

    final static String getCurrentLoginEmailAddress(boolean param0) {
        if (AccountCreationResultPanel.field_fb == FullscreenUnavailableAndAccountState.field_k) {
          return FixedFunctionOpenGlTexture.field_e;
        }
        if (!ModalDialog.field_x.isEmailAvailabilityCheckComplete(false)) {
          return ModalDialog.field_x.getEmailAddress(2);
        }
        if (!param0) {
          LoginIdentifierAndAudioState.setMusicVolume((byte) -55, 101);
          if (AccountCreationResultPanel.field_fb == OpenGlEffectTextureData.field_c) {
            return ModalDialog.field_x.getEmailAddress(2);
          }
          return ContactUpdatesAndLoginState.field_a;
        }
        if (AccountCreationResultPanel.field_fb == OpenGlEffectTextureData.field_c) {
          return ModalDialog.field_x.getEmailAddress(2);
        }
        return ContactUpdatesAndLoginState.field_a;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        int var1 = 101 % ((-44 - param0) / 35);
    }

    final static void setMusicVolume(byte param0, int param1) {
        RendererManager.field_c = param1;
        if (SoftwareViewportPanel.field_d != null) {
          SoftwareViewportPanel.field_d.setMasterVolume(param1, false);
        }
        if (param0 == 43) {
          if (null != DualLinkNode.field_e) {
            DualLinkNode.field_e.setVolume((byte) 125, param1);
          }
          return;
        }
    }

    static {
        field_a = "Next";
    }
}
