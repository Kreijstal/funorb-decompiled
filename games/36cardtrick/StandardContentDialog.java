/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static volatile long field_jb;
    static int field_kb;

    final void replaceContent(UiWidget param0, byte param1) {
        try {
          super.replaceContent(param0, (byte) 54);
          if (param1 < 28) {
            field_jb = 54L;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ej.J(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static int getCommonUiLoadPercent(int param0) {
        if (DequeWidgetContainer.field_A < 2) {
          return 0;
        }
        if (0 != EditableTextField.field_I) {
          if (null != AccountNameValidationResult.field_a) {
            if (!AccountNameValidationResult.field_a.ensureIndexLoaded(4)) {
              return 14;
            }
            if (!AccountNameValidationResult.field_a.hasGroupName(0, "")) {
              return 29;
            }
            if (!AccountNameValidationResult.field_a.tryLoadGroupByName(4, "")) {
              return 29;
            }
          }
          if (!AccountRequestText.field_c.ensureIndexLoaded(4)) {
            return 43;
          }
          if (!AccountRequestText.field_c.tryLoadGroupByName(4, "commonui")) {
            return 57;
          }
          if (!ContactListEntry.field_db.ensureIndexLoaded(4)) {
            return 71;
          }
          if (!ContactListEntry.field_db.tryLoadGroupByName(4, "commonui")) {
            return 80;
          }
          if (!ValidationResultCode.field_a.ensureIndexLoaded(4)) {
            return 82;
          }
          if (!ValidationResultCode.field_a.tryLoadAllGroups((byte) 32)) {
            return 86;
          }
        } else {
          if (!AccountRequestText.field_c.ensureIndexLoaded(4)) {
            return 20;
          }
          if (!AccountRequestText.field_c.tryLoadGroupByName(4, "commonui")) {
            return 40;
          }
          if (!ContactListEntry.field_db.ensureIndexLoaded(param0 ^ -6549)) {
            return 50;
          }
          if (!ContactListEntry.field_db.tryLoadGroupByName(4, "commonui")) {
            return 60;
          }
          if (!ValidationResultCode.field_a.ensureIndexLoaded(4)) {
            return 70;
          }
          if (!ValidationResultCode.field_a.tryLoadAllGroups((byte) 109)) {
            return 80;
          }
        }
        if (param0 == -6545) {
          return 100;
        }
        return 97;
    }

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final static java.awt.Frame tryEnterFullscreenMode(int param0, int param1, PlatformTaskDispatcher param2, int param3, int param4, int param5) {
        int var8 = 0;
        Object stackIn_29_0 = null;
        Object stackIn_39_0 = null;
        java.awt.Frame stackIn_43_0 = null;
        RuntimeException stackIn_46_0 = null;
        StringBuilder stackIn_46_1 = null;
        String stackIn_47_2 = null;
        RuntimeException decompiledCaughtException = null;
        DisplayMode[] var6 = null;
        RuntimeException var6_ref = null;
        int var7_int = 0;
        java.awt.Frame var7 = null;
        int var9 = 0;
        DisplayMode[] var10 = null;
        PlatformTask var11 = null;
        var9 = Main.field_T;
        try {
          if (!param2.isFullscreenAvailable((byte) -124)) {
            return null;
          }
          if (0 == param4) {
            var10 = ArchiveLoadProgress.enumerateDisplayModes(-2, param2);
            var6 = var10;
            if (var6 == null) {
              return null;
            }
            var7_int = 0;
            for (var8 = 0; var8 < var10.length; var8++) {
              if (var10[var8].field_b == param3 &&
                param5 == var10[var8].field_a && ((param0 == 0 ||
                param0 == var10[var8].field_c) &&
                (var7_int == 0 ||
                !(var10[var8].field_d <= param4)))) {
                var7_int = 1;
                param4 = var10[var8].field_d;
              }
            }
            if (var7_int == 0) {
              stackIn_29_0 = null;
              return (java.awt.Frame) (stackIn_29_0);
            }
          }
          var11 = param2.requestFullscreenEnter(param4, param5, param0, (byte) -30, param3);
          while (var11.status == 0) {
            BoundedRandomAccessFile.sleepMillis((byte) -121, 10L);
          }
          var7 = (java.awt.Frame) (var11.result);
          if (var7 == null) {
            return null;
          }
          if (var11.status == 2) {
            UiFontTextWidgetRenderer.exitFullscreenFrame(false, param2, var7);
            stackIn_39_0 = null;
            return (java.awt.Frame) (stackIn_39_0);
          }
          if (param1 != -3428) {
            field_kb = -115;
          }
          stackIn_43_0 = var7;
          return stackIn_43_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_46_0 = var6_ref;
          stackIn_46_1 = new StringBuilder().append("ej.EB(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_47_2 = "null";
          } else {
            stackIn_47_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_46_0), ((StringBuilder) (Object) stackIn_46_1).append(stackIn_47_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static void showLoginProgressForCredentials(byte param0, String param1, String param2, boolean param3) {
        try {
          StripedProgressWidget.field_y = param1;
          QuickChatPhraseLoader.field_a = param2;
          CommonUiResources.showAccountProgressDialog(InheritableRenderProperties.field_q, param3, 16777215);
          if (param0 > -112) {
            String var5 = (String) null;
            StandardContentDialog.showLoginProgressForCredentials((byte) -128, (String) null, (String) null, false);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "ej.DB(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void drawAccountDialogBackdrop(boolean param0, byte param1, boolean param2) {
        if (param1 != 55) {
          return;
        }
        if (!param0) {
          SoftwareRasterizer.clearRaster();
        } else {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_l, SoftwareRasterizer.field_g, 0, 192);
        }
        PcmOutputWorker.drawAccountDialogLayers(param0, param1 + 62);
    }

    static {
        field_jb = 0L;
    }
}
