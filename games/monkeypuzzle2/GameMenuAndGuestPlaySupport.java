/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuAndGuestPlaySupport {
    static TooltipAndWidgetTheme field_f;
    static IntrusiveDeque field_a;
    static boolean field_e;
    static boolean field_d;
    static int[] field_c;
    static int field_b;

    final static boolean isGuestPlay(boolean param0) {
        if (param0) {
          GameMenuAndGuestPlaySupport.queueGuestPlayAction(-101);
          return ProgressMessageDialog.field_db;
        }
        return ProgressMessageDialog.field_db;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_a = null;
        field_f = null;
        int var1 = -60 / ((76 - param0) / 41);
    }

    final static boolean isAccountNameSeparator(int param0, char param1) {
        if (param0 >= -38) {
          GameMenuAndGuestPlaySupport.initializeMenuLabels(90);
          if (param1 == 160) {
            return true;
          }
          if (param1 == 32) {
            return true;
          }
          if (param1 == 95) {
            return true;
          }
          if (45 != param1) {
            return false;
          }
          return true;
        }
        if (param1 == 160) {
          return true;
        }
        if (param1 == 32) {
          return true;
        }
        if (param1 == 95) {
          return true;
        }
        if (45 != param1) {
          return false;
        }
        return true;
    }

    final static void initializeMenuLabels(int param0) {
        SceneDistortionAndSpriteSupport.field_a = new String[20];
        SceneDistortionAndSpriteSupport.field_a[10] = AccountIdCredentials.field_e;
        SceneDistortionAndSpriteSupport.field_a[12] = DualLinkNodeDeque.field_f;
        SceneDistortionAndSpriteSupport.field_a[2] = AccountRequestState.field_b;
        SceneDistortionAndSpriteSupport.field_a[0] = HighscoreSubmissionAndStartupSupport.field_b;
        SceneDistortionAndSpriteSupport.field_a[4] = ValidationStatusIcon.field_F;
        SceneDistortionAndSpriteSupport.field_a[13] = AccountNameAvailabilityValidator.field_t;
        SceneDistortionAndSpriteSupport.field_a[11] = ArchiveLoadStage.field_a;
        SceneDistortionAndSpriteSupport.field_a[5] = ClientNoticeAndLevelHeaderSupport.field_c;
        SceneDistortionAndSpriteSupport.field_a[14] = NineSliceFrame.field_b;
        SceneDistortionAndSpriteSupport.field_a[6] = ShortValueWriteRequest.field_n;
        SceneDistortionAndSpriteSupport.field_a[15] = SharedInterfaceAssets.field_a;
        if (param0 == -29387) {
          SceneDistortionAndSpriteSupport.field_a[3] = DiscreteSliderWidget.field_E;
          SceneDistortionAndSpriteSupport.field_a[1] = StartupLogoAndLoginSupport.field_a;
          SceneDistortionAndSpriteSupport.field_a[8] = AccountRegistrationPanel.field_B[1];
          SceneDistortionAndSpriteSupport.field_a[17] = SignInPromptTextSupport.field_c;
          SceneDistortionAndSpriteSupport.field_a[19] = PasswordPolicySupport.field_a;
          SceneDistortionAndSpriteSupport.field_a[7] = AccountRegistrationPanel.field_B[0];
          SceneDistortionAndSpriteSupport.field_a[18] = PreviousPageTextSupport.field_a;
          SceneDistortionAndSpriteSupport.field_a[16] = HuffmanDecoder.field_c;
          SceneDistortionAndSpriteSupport.field_a[9] = AccountRegistrationPanel.field_B[2];
          return;
        }
        field_e = true;
        SceneDistortionAndSpriteSupport.field_a[3] = DiscreteSliderWidget.field_E;
        SceneDistortionAndSpriteSupport.field_a[1] = StartupLogoAndLoginSupport.field_a;
        SceneDistortionAndSpriteSupport.field_a[8] = AccountRegistrationPanel.field_B[1];
        SceneDistortionAndSpriteSupport.field_a[17] = SignInPromptTextSupport.field_c;
        SceneDistortionAndSpriteSupport.field_a[19] = PasswordPolicySupport.field_a;
        SceneDistortionAndSpriteSupport.field_a[7] = AccountRegistrationPanel.field_B[0];
        SceneDistortionAndSpriteSupport.field_a[18] = PreviousPageTextSupport.field_a;
        SceneDistortionAndSpriteSupport.field_a[16] = HuffmanDecoder.field_c;
        SceneDistortionAndSpriteSupport.field_a[9] = AccountRegistrationPanel.field_B[2];
    }

    final static void queueGuestPlayAction(int param0) {
        if (param0 != 15376) {
          GameMenuAndGuestPlaySupport.isAccountNameSeparator(-54, '>');
          MouseInputHandler.queueAccountDialogAction(4, true);
          return;
        }
        MouseInputHandler.queueAccountDialogAction(4, true);
    }

    static {
        field_e = false;
        field_d = false;
        field_c = new int[256];
        field_a = new IntrusiveDeque();
    }
}
