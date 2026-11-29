/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientAppletAndStartupResources {
    static java.applet.Applet field_f;
    static String field_e;
    static java.security.SecureRandom field_a;
    static String field_d;
    static int[] field_b;
    static String field_c;

    final static boolean isAcceptedTextInputCharacter(char param0, int param1) {
        if (32 <= param0) {
          if (param0 <= 126) {
            return true;
          }
          if (param0 >= param1 &&
            255 >= param0) {
            return true;
          }
          if (param0 != 8364 &&
            param0 != 338 &&
            param0 != 8212 &&
            param0 != 339) {
            if (376 != param0) {
              return false;
            }
            return true;
          }
          return true;
        }
        if (param0 >= param1) {
          if (255 >= param0) {
            return true;
          }
          if (param0 != 8364 &&
            param0 != 338 &&
            param0 != 8212 &&
            param0 != 339) {
            if (376 != param0) {
              return false;
            }
            return true;
          }
          return true;
        }
        if (param0 == 8364) {
          return true;
        }
        if (param0 == 338) {
          return true;
        }
        if (param0 == 8212) {
          return true;
        }
        if (param0 == 339) {
          return true;
        }
        if (376 != param0) {
          return false;
        }
        return true;
    }

    final static void resetOverlayModeResources(boolean param0) {
        LoadingCanvasPresenter.field_i = null;
        MusicPatchPcmStream.field_n = param0 ? true : false;
        LanguageLoadingAndAchievementSupport.field_a = null;
        LeaderboardAndShuffleText.field_d = null;
        AlternateUsernameLoginCredentials.field_p = null;
    }

    final static boolean isFullscreenStatusSessionConnected(boolean param0) {
        if (!param0) {
          field_c = (String) null;
          if (null == LoginCredentialType.field_b) {
            return false;
          }
          if (InteractiveWidget.field_z == FullscreenStatusDialog.field_Q) {
            return true;
          }
          return false;
        }
        if (null == LoginCredentialType.field_b) {
          return false;
        }
        if (InteractiveWidget.field_z == FullscreenStatusDialog.field_Q) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(boolean param0) {
        field_f = null;
        if (param0) {
          field_d = null;
          field_e = null;
          field_b = null;
          field_a = null;
          field_c = null;
          return;
        }
        field_e = (String) null;
        field_d = null;
        field_e = null;
        field_b = null;
        field_a = null;
        field_c = null;
    }

    static {
        field_e = "End Tutorial";
        field_d = "Waiting for music";
        field_b = new int[16384];
        field_c = "Loading fonts";
    }
}
