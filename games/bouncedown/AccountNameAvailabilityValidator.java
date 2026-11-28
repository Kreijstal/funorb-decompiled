/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static int[] field_j;
    private String checkedName;
    static String field_l;
    private boolean nameAvailable;
    static String field_k;
    static int field_n;

    final static int getTickRate(int param0) {
        int var1 = 18 % ((3 - param0) / 57);
        return (int)(1000000000L / LabeledWidgetContainer.field_H);
    }

    final LoginPacketWriter getValidationStatus(String param0, byte param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        LoginPacketWriter stackIn_5_0 = null;
        LoginPacketWriter stackIn_12_0 = null;
        LoginPacketWriter stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 54) {
            this.nameAvailable = true;
          }
          var4 = (CharSequence) ((Object) param0);
          if (!DialWidget.hasValidDisplayName((byte) 73, var4)) {
            stackIn_5_0 = MeshMaterial.field_e;
            return stackIn_5_0;
          }
          if (!param0.equals(this.checkedName)) {
            var3 = LoginScreenController.pollAccountNameCheck(1059, param0);
            if (var3 != null &&
              var3.message == null) {
              this.nameAvailable = var3.success;
              this.checkedName = param0;
            } else {
              stackIn_12_0 = MenuSelectionInput.field_c;
              return stackIn_12_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_17_0 = LoginScreenData.field_a;
          } else {
            stackIn_17_0 = MeshMaterial.field_e;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("mg.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void clearFacePriorityOffsets(byte param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = Bounce.field_N;
        try {
          var5 = MeshFaceBucketState.field_a;
          var1 = var5;
          if (param0 != -121) {
            AccountNameAvailabilityValidator.clearFacePriorityOffsets((byte) -95);
          }
          var2 = 0;
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1_ref), "mg.E(" + param0 + ')');
        }
    }

    final static void openExternalUrl(boolean param0, java.applet.Applet param1, String param2, boolean param3) {
        try {
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          String var5 = null;
          RuntimeException stackIn_12_0 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (!param0) {
              var5 = (String) null;
              AccountNameAvailabilityValidator.loadGameTextBytes((byte) 33, (String) null);
            }
            if (PlatformTaskDispatcher.field_a.startsWith("win") &&
              DequeWidgetContainer.openWebUrlOnWindows(-29935, param2)) {
              return;
            }
            try {
              param1.getAppletContext().showDocument(new java.net.URL(param2), "_blank");
              return;
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              ValidatedTextField.reportClientError((Throwable) null, (byte) 100, "MGR1: " + param2);
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_12_0 = var4_ref;
            stackIn_12_1 = new StringBuilder().append("mg.R(").append(param0).append(',');
            if (param1 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
            if (param2 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final String getValidationMessage(String param0, byte param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        CharSequence var5 = null;
        String stackIn_2_0 = null;
        String stackIn_13_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = (CharSequence) ((Object) param0);
          var3 = ProgressDialog.getDisplayNameValidationError(var5, 8351);
          if (var3 != null) {
            stackIn_2_0 = var3;
            return stackIn_2_0;
          }
          if (!param0.equals(this.checkedName)) {
            var4 = LoginScreenController.pollAccountNameCheck(1059, param0);
            if (var4 == null) {
              return null;
            }
            if (null != var4.message) {
              return null;
            }
            this.checkedName = param0;
            this.nameAvailable = var4.success;
          }
          if (!this.nameAvailable) {
            stackIn_13_0 = SpriteGeometry.field_n;
            return stackIn_13_0;
          }
          if (param1 != -114) {
            AccountNameAvailabilityValidator.requestFullscreen(36);
          }
          stackIn_17_0 = QuickChatPhraseDefinition.field_q;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("mg.C(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_l = null;
        field_j = null;
        if (param0 != 0) {
          field_k = (String) null;
        }
    }

    final static byte[] loadGameTextBytes(byte param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 48) {
            field_l = (String) null;
          }
          stackIn_3_0 = InheritableRenderProperties.field_p.getFileByName("", param1, 16);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("mg.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void requestFullscreen(int param0) {
        ValidationStatusIcon.attemptFullscreen(640, true);
        if (param0 != 30432) {
          AccountNameAvailabilityValidator.clearFacePriorityOffsets((byte) -25);
        }
    }

    final void invalidateCheckedName(byte param0) {
        if (param0 >= -106) {
          return;
        }
        this.checkedName = null;
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    static {
        field_l = "Click";
        field_j = new int[4];
        field_k = "Waiting for fonts";
    }
}
