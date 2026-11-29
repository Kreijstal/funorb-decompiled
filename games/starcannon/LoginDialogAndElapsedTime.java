/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginDialogAndElapsedTime {
    static PlatformTaskDispatcher field_d;
    static int field_a;
    static String[] field_c;
    static int field_b;

    final static void replaceLoginDialog(String param0, String param1, byte param2) {
        try {
          if (null != StripedProgressWidget.field_G) {
            StripedProgressWidget.field_G.closeDialog(-104);
          }
          EmailValidationAndDialogState.field_c = new LoginPanel(param1, param0, false, true, true);
          if (param2 != 92) {
            String var4 = (String) null;
            LoginDialogAndElapsedTime.replaceLoginDialog((String) null, (String) null, (byte) 89);
          }
          CachedArchiveSource.field_h.replaceContent(20317, EmailValidationAndDialogState.field_c);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "kg.D(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static long getElapsedStartupMillis(byte param0) {
        if (param0 == -71) {
          return ClientClockAndFramePresentation.correctedCurrentTimeMillis(param0 + 150) - ArchiveRequest.field_p;
        }
        String var2 = (String) null;
        LoginDialogAndElapsedTime.replaceLoginDialog((String) null, (String) null, (byte) 108);
        return ClientClockAndFramePresentation.correctedCurrentTimeMillis(param0 + 150) - ArchiveRequest.field_p;
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        field_d = null;
        if (param0 < 83) {
          LoginDialogAndElapsedTime.clearStaticReferences((byte) -5);
        }
    }

    final static void initializeStartupLogo(PcmStreamMixer param0, int param1, int param2, ResourceArchive param3) {
        try {
          EmailFormatValidator.field_k = GameTitleAndFullscreenText.getConfiguredTickRate(-43) * param2 / 1000;
          ArchiveConnectionAndLogoAudioSupport.loadLogoSound((byte) 115, param3);
          LogoMeshAndSoftwareDrawing.loadStartupLogoMeshes(param3, (byte) 124);
          StandardContentDialog.loadStartupLogoFinalFrame(false, param3);
          WeaponInstructionsAndLoginMethod.initializeLogoRasterization((byte) -68);
          FrameTimer.renderStartupLogoGlow((byte) -96);
          AccountValidationResult.field_h = -EmailFormatValidator.field_k + param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "kg.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_c = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_a = 0;
    }
}
