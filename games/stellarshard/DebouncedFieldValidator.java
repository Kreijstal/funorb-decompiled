/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static String field_b;
    private long field_c;
    static int field_a;
    static PlatformTaskDispatcher field_d;

    public final OverlayUiTheme getValidationStatus(int param0) {
        if (this.hasMissingInput((byte) 28)) {
          return AccountDialogState.field_a;
        }
        if (param0 != -28036) {
          return (OverlayUiTheme) null;
        }
        if (350L + this.field_c <= ClientClock.correctedCurrentTimeMillis((byte) -98)) {
          return this.evaluateValidationStatus((byte) -119);
        }
        return HighscoreResponseHandler.field_c;
    }

    abstract String evaluateValidationMessage(byte param0);

    public static void clearMessageAndPlatformReferences(byte param0) {
        if (param0 != 37) {
          DebouncedFieldValidator.resendAchievementAndProgressRequests(-25, 74);
          field_b = null;
          field_d = null;
          return;
        }
        field_b = null;
        field_d = null;
    }

    abstract OverlayUiTheme evaluateValidationStatus(byte param0);

    public final void recordInputChange(int param0) {
        this.field_c = ClientClock.correctedCurrentTimeMillis((byte) -98);
        if (param0 >= -81) {
          this.getValidationMessage(-83);
        }
    }

    final static void drawCenteredGameStatusBanner(String param0, int param1, int param2, boolean param3, int param4, int param5, int param6) {
        int var8_int = 0;
        String var8 = null;
        int var9 = stellarshard.field_B;
        param6 += 24;
        int var7_int = 48 + FaceNormal.field_f.stringWidth(AppletPageLauncher.field_b) + ChatMessage.field_f[param1];
        if (!(FaceNormal.field_f.stringWidth(param0) <= -ChatMessage.field_f[param1] + (var7_int - 48))) {
          var7_int = 48 + (FaceNormal.field_f.stringWidth(param0) + ChatMessage.field_f[param1]);
        }
        AchievementNotification.field_n[0].draw(param4 - var7_int / 2, -(AchievementNotification.field_n[0].field_x / 2) + (2 + param6) + (-(FaceNormal.field_f.field_N / 2) + 2));
        SoftwareRasterizer.setClip(-(var7_int / 2) + (param4 + AchievementNotification.field_n[0].field_w), 0, -AchievementNotification.field_n[2].field_w + param4 + var7_int / 2, 480);
        for (var8_int = AchievementNotification.field_n[0].field_w + param4 - var7_int / 2; -AchievementNotification.field_n[2].field_w + var7_int / 2 + param4 > var8_int; var8_int = var8_int + AchievementNotification.field_n[1].field_w) {
          AchievementNotification.field_n[1].draw(var8_int, 2 + (2 + param6) + (-(FaceNormal.field_f.field_N / 2) - AchievementNotification.field_n[0].field_x / 2));
        }
        SoftwareRasterizer.resetClip();
        AchievementNotification.field_n[2].draw(-AchievementNotification.field_n[2].field_w + (param4 + var7_int / 2), 2 + (param6 - (-2 + FaceNormal.field_f.field_N / 2)) - AchievementNotification.field_n[0].field_x / 2);
        if (!(ChatMessage.field_f[param1] <= 0)) {
          SoftwareRasterizer.addRadialGlow(param4 - (var7_int / 2 - 12) << 4, param6 + 2 - (FaceNormal.field_f.field_N / 2 - 2) << 4, 512, ChatMessage.field_f[param1] * 4, ModalDialogHost.field_I);
          SoftwareRasterizer.addRadialGlow(-14 + (var7_int / 2 + param4) << 4, -(FaceNormal.field_f.field_N / 2) + 2 + param6 + 2 << 4, 512, ChatMessage.field_f[param1] * 4, ModalDialogHost.field_I);
          SoftwareRasterizer.addRadialGlow(param4 - (var7_int / 2 - 12) << 4, -(FaceNormal.field_f.field_N / 2) + (2 + param6 + 2) << 4, 256, ChatMessage.field_f[param1] * 2, ModalDialogHost.field_B);
          SoftwareRasterizer.addRadialGlow(-14 + (var7_int / 2 + param4) << 4, 2 - FaceNormal.field_f.field_N / 2 + (2 + param6) << 4, 256, ChatMessage.field_f[param1] * 2, ModalDialogHost.field_B);
        }
        if (param3) {
          return;
        }
        try {
          var8 = IterableNodeHashTable.replaceAllLiteral(param0, "<col", "<", -101);
          FaceNormal.field_f.drawCentred(var8, -1 + param4, param6, 0, -1);
          FaceNormal.field_f.drawCentred(var8, 1 + param4, param6, 0, -1);
          FaceNormal.field_f.drawCentred(var8, param4 + 1, -1 + param6, 0, -1);
          FaceNormal.field_f.drawCentred(var8, 1 + param4, param6 + 1, 0, -1);
          FaceNormal.field_f.drawCentred(param0, param4, param6, param5, param2);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ic.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public final String getValidationMessage(int param0) {
        if (param0 != -22773) {
          this.evaluateValidationStatus((byte) -69);
          if (this.hasMissingInput((byte) 79)) {
            return null;
          }
          if (ClientClock.correctedCurrentTimeMillis((byte) -98) >= (this.field_c + 350L)) {
            return this.evaluateValidationMessage((byte) 36);
          }
          return null;
        }
        if (this.hasMissingInput((byte) 79)) {
          return null;
        }
        if (ClientClock.correctedCurrentTimeMillis((byte) -98) >= (this.field_c + 350L)) {
          return this.evaluateValidationMessage((byte) 36);
        }
        return null;
    }

    final static void resendAchievementAndProgressRequests(int param0, int param1) {
        int var3 = 0;
        AchievementUnlockRequest var4 = null;
        PendingProgressQuery var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = stellarshard.field_B;
        try {
          var4 = (AchievementUnlockRequest) (MenuRowController.field_c.beginForward(-88));
          while (var4 != null) {
            LoginHandshakeStage.writeAchievementUnlockPacket(param0, var4, 1);
            var4 = (AchievementUnlockRequest) (MenuRowController.field_c.nextForward((byte) 106));
          }
          if (param1 < 30) {
            return;
          }
          var5 = (PendingProgressQuery) (ResourceArchive.field_b.beginForward(-110));
          while (var5 != null) {
            LabeledWidgetContainer.writeProgressQueryPacket(param0, var5, false);
            var5 = (PendingProgressQuery) (ResourceArchive.field_b.nextForward((byte) 87));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "ic.J(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_b = "Suggested names: ";
    }
}
