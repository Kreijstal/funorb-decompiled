/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static String field_p;
    private String checkedName;
    static String field_n;
    private boolean nameAvailable;
    static String[] field_r;
    static String field_q;

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final InputValidationStatus getValidationStatus(String param0, int param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        InputValidationStatus stackIn_5_0 = null;
        InputValidationStatus stackIn_12_0 = null;
        InputValidationStatus stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 0) {
            field_n = (String) null;
          }
          var4 = (CharSequence) ((Object) param0);
          if (!StrongCacheEntry.isValidDisplayName(var4, 112)) {
            stackIn_5_0 = FullscreenNoticeType.field_d;
            return stackIn_5_0;
          }
          if (!param0.equals(this.checkedName)) {
            var3 = AccountLoginDialogSupport.pollAccountNameCheck(true, param0);
            if (var3 != null &&
              var3.message == null) {
              this.checkedName = param0;
              this.nameAvailable = var3.success;
            } else {
              stackIn_12_0 = EquipmentInstance.field_b;
              return stackIn_12_0;
            }
          }
          if (!this.nameAvailable) {
            stackIn_17_0 = FullscreenNoticeType.field_d;
          } else {
            stackIn_17_0 = AppletAndClientServices.field_c;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("ia.C(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, int param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        String var4 = null;
        AccountServiceResult var5 = null;
        CharSequence var6 = null;
        String stackIn_2_0 = null;
        String stackIn_13_0 = null;
        String stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = -100 % ((26 - param1) / 56);
          var6 = (CharSequence) ((Object) param0);
          var4 = StatefulWidgetStyle.getDisplayNameValidationError(var6, (byte) -97);
          if (var4 != null) {
            stackIn_2_0 = var4;
            return stackIn_2_0;
          }
          if (!param0.equals(this.checkedName)) {
            var5 = AccountLoginDialogSupport.pollAccountNameCheck(true, param0);
            if (var5 == null) {
              return null;
            }
            if (var5.message != null) {
              return null;
            }
            this.checkedName = param0;
            this.nameAvailable = var5.success;
          }
          if (this.nameAvailable) {
            stackIn_15_0 = LoginPrefillAndInputSupport.field_e;
            return stackIn_15_0;
          }
          stackIn_13_0 = MatchingFieldValidator.field_m;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ia.B(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void drawRasterToCanvas(int param0, java.awt.Canvas param1, int param2, byte param3) {
        java.awt.Graphics var4 = null;
        Exception var4_ref = null;
        RuntimeException var4_ref2 = null;
        byte[] var5 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var4 = param1.getGraphics();
            DequeCursor.field_f.drawImage(param2, param0, var4, 101);
            if (param3 <= 103) {
              var5 = (byte[]) null;
              AccountNameAvailabilityValidator.writeEncryptedCredentialBlock(95, (PacketBuffer) null, (byte) 67, (java.math.BigInteger) null, (java.math.BigInteger) null, 39, (byte[]) null);
            }
            var4.dispose();
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var4_ref = (Exception) (Object) decompiledCaughtException;
            param1.repaint();
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var4_ref2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var4_ref2;
          stackIn_8_1 = new StringBuilder().append("ia.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void settleClientDialogs(byte param0) {
        if (AlphaWidgetContainer.field_I != null) {
          AlphaWidgetContainer.field_I.snapAndPruneDialogs((byte) -28);
          if (ProgressSubmission.field_n == null) {
            if (param0 >= 29) {
              ProxyAuthenticationRequiredException.resetTooltipState(107);
              return;
            }
            field_r = (String[]) null;
            ProxyAuthenticationRequiredException.resetTooltipState(107);
            return;
          }
          ProgressSubmission.field_n.freezeNormalProgressAnimation((byte) -81);
          if (param0 < 29) {
            field_r = (String[]) null;
            ProxyAuthenticationRequiredException.resetTooltipState(107);
            return;
          }
          ProxyAuthenticationRequiredException.resetTooltipState(107);
          return;
        }
        if (ProgressSubmission.field_n != null) {
          ProgressSubmission.field_n.freezeNormalProgressAnimation((byte) -81);
          if (param0 >= 29) {
            ProxyAuthenticationRequiredException.resetTooltipState(107);
            return;
          }
          field_r = (String[]) null;
          ProxyAuthenticationRequiredException.resetTooltipState(107);
          return;
        }
        if (param0 >= 29) {
          ProxyAuthenticationRequiredException.resetTooltipState(107);
          return;
        }
        field_r = (String[]) null;
        ProxyAuthenticationRequiredException.resetTooltipState(107);
    }

    final void invalidateCheckedName(int param0) {
        this.checkedName = null;
        if (param0 != -4328) {
          String var3 = (String) null;
          this.getValidationMessage((String) null, 24);
        }
    }

    final static void writeEncryptedCredentialBlock(int param0, PacketBuffer param1, byte param2, java.math.BigInteger param3, java.math.BigInteger param4, int param5, byte[] param6) {
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int[] var11 = null;
        int[] var12 = null;
        int var9Lifetime1;
        int var9Lifetime2;
        var10 = Terraphoenix.field_V;
        try {
          var7_int = ActionButtonStyle.alignLengthToEightBytes((byte) 122, param5);
          if (AccountDialogInput.field_b == null) {
            AccountDialogInput.field_b = new java.security.SecureRandom();
          }
          var12 = new int[4];
          var11 = var12;
          var8 = var11;
          for (var9 = 0; 4 > var9; var9++) {
            var8[var9] = AccountDialogInput.field_b.nextInt();
          }
          if (CredentialBufferState.field_b == null ||
            !(CredentialBufferState.field_b.payload.length >= var7_int)) {
            CredentialBufferState.field_b = new PacketBuffer(var7_int);
          }
          CredentialBufferState.field_b.position = 0;
          CredentialBufferState.field_b.writeBytes(-222449912, param6, param5, param0);
          CredentialBufferState.field_b.padZerosTo(var7_int, -2108648176);
          CredentialBufferState.field_b.xteaEncrypt(-6716, var12);
          if (null == SingleChildWidgetContainer.field_z ||
            !(100 <= SingleChildWidgetContainer.field_z.payload.length)) {
            SingleChildWidgetContainer.field_z = new PacketBuffer(100);
          }
          SingleChildWidgetContainer.field_z.position = 0;
          SingleChildWidgetContainer.field_z.writeByte(10, 92);
          for (var9Lifetime1 = 0; var9Lifetime1 < 4; var9Lifetime1++) {
            SingleChildWidgetContainer.field_z.writeInt(var12[var9Lifetime1], 8959);
          }
          SingleChildWidgetContainer.field_z.writeShort(-1564407352, param5);
          SingleChildWidgetContainer.field_z.rsaEncrypt(param4, (byte) -52, param3);
          param1.writeBytes(-222449912, SingleChildWidgetContainer.field_z.payload, SingleChildWidgetContainer.field_z.position, 0);
          var9Lifetime2 = 39 % ((param2 - 0) / 61);
          param1.writeBytes(-222449912, CredentialBufferState.field_b.payload, CredentialBufferState.field_b.position, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_21_0 = var7;
          stackIn_21_1 = new StringBuilder().append("ia.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param4 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static AccountServiceResult createAccountSuccessResult(int param0, boolean param1) {
        AccountServiceResult var2 = null;
        AccountServiceResult var2Lifetime1;
        if (param0 == 4) {
          var2 = new AccountServiceResult(true);
          var2.field_a = param1 ? true : false;
          return var2;
        }
        field_r = (String[]) null;
        var2Lifetime1 = new AccountServiceResult(true);
        var2Lifetime1.field_a = param1 ? true : false;
        return var2Lifetime1;
    }

    final static void writeCampaignSaveRequest(int param0, CampaignSaveRequest param1, int param2) {
        int var4 = 0;
        BitPacketBuffer var5 = TextFieldValidator.field_l;
        BitPacketBuffer var3 = var5;
        var5.writeCipheredByte(-17410, param0);
        var5.position = var5.position + 1;
        if (param2 > -51) {
          return;
        }
        try {
          var4 = var5.position;
          var5.writeByte(1, -114);
          if (param1.field_h != null) {
            var5.writeByte(param1.field_h.length, -108);
            var5.writeBytes(-222449912, param1.field_h, param1.field_h.length, 0);
          } else {
            var5.writeByte(0, -119);
          }
          var5.appendCrc32(var4, 8600);
          var5.position = var5.position - 4;
          param1.field_k = var5.readInt((byte) -107);
          var5.backpatchByteLength(var5.position - var4, -119);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "ia.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearClientPacketStatics(byte param0) {
        field_q = null;
        field_p = null;
        if (param0 == -48) {
          field_n = null;
          field_r = null;
          return;
        }
        byte[] var2 = (byte[]) null;
        AccountNameAvailabilityValidator.writeEncryptedCredentialBlock(-110, (PacketBuffer) null, (byte) 46, (java.math.BigInteger) null, (java.math.BigInteger) null, -122, (byte[]) null);
        field_n = null;
        field_r = null;
    }

    static {
        field_p = "(Including <%0>)";
        field_q = "Unpacking sound effects";
        field_n = "Exit Research Screen";
    }
}
