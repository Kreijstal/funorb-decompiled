/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailLoginCredentials extends LoginCredentials {
    static IntrusiveDeque field_i;
    private String field_d;
    static String field_g;
    private String field_h;
    static String field_j;
    static boolean field_f;
    static ScorePopup[] field_e;

    final static void advanceStartupLogoAnimation(int param0) {
        if (StartupUiState.field_d == 0 - StatefulSpriteWidgetRenderer.field_p) {
          StartupUiState.field_d = StartupUiState.field_d + 1;
          if (param0 == 250) {
            return;
          }
          field_f = true;
          return;
        }
        if (-StatefulSpriteWidgetRenderer.field_p + 250 != StartupUiState.field_d) {
          StartupUiState.field_d = StartupUiState.field_d + 1;
          if (param0 == 250) {
            return;
          }
          field_f = true;
          return;
        }
        StartupUiState.field_d = StartupUiState.field_d + 1;
        if (param0 == 250) {
          return;
        }
        field_f = true;
    }

    final static void queueAchievementUnlock(AchievementUnlockRequest param0, int param1, int param2) {
        if (param1 <= 1) {
          return;
        }
        try {
          MenuRowController.field_c.addLast(-45, param0);
          LoginHandshakeStage.writeAchievementUnlockPacket(param2, param0, 1);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hf.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void writeCredentials(int param0, PacketBuffer param1) {
        try {
          param1.writePrefixedString(102, this.field_h);
          param1.writeBase38String(false, this.field_d);
          if (param0 != 95) {
            field_j = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hf.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static java.applet.Applet getActiveApplet(byte param0) {
        if (GameApplet.field_c != null) {
          return GameApplet.field_c;
        }
        if (param0 > -2) {
          field_i = (IntrusiveDeque) null;
          return (java.applet.Applet) ((Object) ProxySocketConnector.field_j);
        }
        return (java.applet.Applet) ((Object) ProxySocketConnector.field_j);
    }

    public static void clearEmailCredentialSupportReferences(int param0) {
        if (param0 == -27159) {
          field_j = null;
          field_e = null;
          field_i = null;
          field_g = null;
          return;
        }
        EmailLoginCredentials.advanceStartupLogoAnimation(-14);
        field_j = null;
        field_e = null;
        field_i = null;
        field_g = null;
    }

    final LoginCredentialKind getCredentialKind(int param0) {
        if (param0 != 160) {
          EmailLoginCredentials.advanceStartupLogoAnimation(76);
          return WidgetThemeAndTooltipStyle.field_s;
        }
        return WidgetThemeAndTooltipStyle.field_s;
    }

    EmailLoginCredentials(String param0, String param1) {
        try {
          this.field_h = param0;
          this.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "hf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean rankingRowPrecedes(int param0, boolean param1, int param2, byte param3) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        if (param1) {
          if (GuestPlayConfirmationForm.field_B[param0] > GuestPlayConfirmationForm.field_B[param2]) {
            return true;
          }
          if (GuestPlayConfirmationForm.field_B[param2] > GuestPlayConfirmationForm.field_B[param0]) {
            return false;
          }
          if (ArchiveSourceManager.field_h[param0] > ArchiveSourceManager.field_h[param2]) {
            return true;
          }
          if (ArchiveSourceManager.field_h[param2] > ArchiveSourceManager.field_h[param0]) {
            return false;
          }
          var4 = PcmOutputWorker.field_g[param2] + AccountValidationStatus.field_e[param2] + ArchiveLoadStep.field_f[param2];
          if (param3 == 41) {
            var5 = ArchiveLoadStep.field_f[param0] + PcmOutputWorker.field_g[param0] + AccountValidationStatus.field_e[param0];
            if (var5 > var4) {
              return true;
            }
            if (var5 < var4) {
              return false;
            }
            return !(param0 <= param2);
          }
          EmailLoginCredentials.clearEmailCredentialSupportReferences(-31);
          var5Lifetime3 = ArchiveLoadStep.field_f[param0] + PcmOutputWorker.field_g[param0] + AccountValidationStatus.field_e[param0];
          if (var5Lifetime3 > var4) {
            return true;
          }
          if (var5Lifetime3 < var4) {
            return false;
          }
          return !(param0 <= param2);
        }
        if (ArchiveSourceManager.field_h[param0] > ArchiveSourceManager.field_h[param2]) {
          return true;
        }
        if (ArchiveSourceManager.field_h[param0] < ArchiveSourceManager.field_h[param2]) {
          return false;
        }
        if (GuestPlayConfirmationForm.field_B[param0] > GuestPlayConfirmationForm.field_B[param2]) {
          return true;
        }
        if (GuestPlayConfirmationForm.field_B[param2] > GuestPlayConfirmationForm.field_B[param0]) {
          return false;
        }
        var4Lifetime1 = PcmOutputWorker.field_g[param2] + AccountValidationStatus.field_e[param2] + ArchiveLoadStep.field_f[param2];
        if (param3 == 41) {
          var5Lifetime1 = ArchiveLoadStep.field_f[param0] + PcmOutputWorker.field_g[param0] + AccountValidationStatus.field_e[param0];
          if (var5Lifetime1 > var4Lifetime1) {
            return true;
          }
          if (var5Lifetime1 < var4Lifetime1) {
            return false;
          }
          return !(param0 <= param2);
        }
        EmailLoginCredentials.clearEmailCredentialSupportReferences(-31);
        var5Lifetime2 = ArchiveLoadStep.field_f[param0] + PcmOutputWorker.field_g[param0] + AccountValidationStatus.field_e[param0];
        if (var5Lifetime2 > var4Lifetime1) {
          return true;
        }
        if (var5Lifetime2 < var4Lifetime1) {
          return false;
        }
        if (param0 <= param2) {
          return false;
        }
        return true;
    }

    static {
        field_g = "Game ending in ";
        field_j = null;
        field_i = new IntrusiveDeque();
        field_e = new ScorePopup[1000];
    }
}
