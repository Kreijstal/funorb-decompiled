/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    private boolean nameAvailable;
    static int field_l;
    static long[] field_o;
    static long[] field_n;
    private String checkedName;
    static long[][] field_k;
    static int field_j;

    final static int signedBitLength(int param0, int param1) {
        int var2;
        int var2Lifetime1;
        if (param1 == 0) {
          return 0;
        }
        if (param1 > 0) {
          var2 = 1;
          if (param1 > 65535) {
            param1 = param1 >> 16;
            var2 += 16;
          }
          if (param1 > 255) {
            var2 += 8;
            param1 = param1 >> 8;
          }
          if (param1 > 15) {
            param1 = param1 >> 4;
            var2 += 4;
          }
          if (param1 > 3) {
            var2 += 2;
            param1 = param1 >> 2;
          }
          if (param1 > 1) {
            param1 = param1 >> 1;
            var2++;
          }
          return var2;
        }
        var2Lifetime1 = 2;
        if (param1 < -65536) {
          var2Lifetime1 += 16;
          param1 = param1 >> 16;
        }
        if (param0 != -27571) {
          return 56;
        }
        if (param1 < -256) {
          var2Lifetime1 += 8;
          param1 = param1 >> 8;
        }
        if (param1 < -16) {
          param1 = param1 >> 4;
          var2Lifetime1 += 4;
        }
        if (param1 < -4) {
          param1 = param1 >> 2;
          var2Lifetime1 += 2;
        }
        if (param1 < -2) {
          var2Lifetime1++;
          param1 = param1 >> 1;
        }
        return var2Lifetime1;
    }

    public static void resetStaticState(int param0) {
        field_k = (long[][]) null;
        field_n = null;
        field_o = null;
        if (param0 != 0) {
          field_j = 77;
        }
    }

    final static void resetFrameTimingHistory(byte param0) {
        int var1_int = 0;
        int var2 = Main.field_T;
        int var1_intLifetime1;
        try {
          MouseInputHandler.field_b.resetTiming(-127);
          for (var1_int = 0; var1_int < 32; var1_int++) {
            LoginPanel.field_P[var1_int] = 0L;
          }
          var1_intLifetime1 = 0;
          if (param0 >= -5) {
            field_j = -80;
          }
          while (32 > var1_intLifetime1) {
            field_n[var1_intLifetime1] = 0L;
            var1_intLifetime1++;
          }
          QuickChatDynamicCommand.field_c = 0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "hj.J(" + param0 + ')');
        }
    }

    final static int measureMenuTextWidth(boolean param0, boolean param1, String param2) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            AccountNameAvailabilityValidator.resetStaticState(107);
          }
          if (!param1) {
            stackIn_6_0 = LoginAndMenuTextResources.field_a.stringWidth(param2);
            return stackIn_6_0;
          }
          stackIn_4_0 = NetworkGameClient.field_u.stringWidth(param2);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_9_0 = var3;
          stackIn_9_1 = new StringBuilder().append("hj.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final void invalidateCheckedName(int param0) {
        this.checkedName = null;
        if (param0 <= 70) {
          field_n = (long[]) null;
        }
    }

    final ValidationResultCode getValidationStatus(String param0, int param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        ValidationResultCode stackIn_3_0 = null;
        ValidationResultCode stackIn_12_0 = null;
        ValidationResultCode stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param0);
          if (!AppletSettings.isValidDisplayName(var4, (byte) 28)) {
            stackIn_3_0 = ArchiveProvider.field_b;
            return stackIn_3_0;
          }
          if (param1 >= -58) {
            AccountNameAvailabilityValidator.updateAccountDialogInput(-78, 71);
          }
          if (!param0.equals(this.checkedName)) {
            var3 = AccountResponseAndChatArchive.pollAccountNameCheck(-63, param0);
            if (var3 != null &&
              null == var3.message) {
              this.nameAvailable = var3.success;
              this.checkedName = param0;
            } else {
              stackIn_12_0 = SocketArchiveNetworkClient.field_n;
              return stackIn_12_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_17_0 = ClientFocusAndValidationState.field_e;
          } else {
            stackIn_17_0 = ArchiveProvider.field_b;
          }
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("hj.M(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final String getValidationMessage(String param0, boolean param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        CharSequence var5 = null;
        String stackIn_5_0 = null;
        String stackIn_15_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            this.nameAvailable = false;
          }
          var5 = (CharSequence) ((Object) param0);
          var3 = EditableTextField.getDisplayNameValidationError(var5, (byte) 36);
          if (var3 != null) {
            stackIn_5_0 = var3;
            return stackIn_5_0;
          }
          if (!param0.equals(this.checkedName)) {
            var4 = AccountResponseAndChatArchive.pollAccountNameCheck(-63, param0);
            if (var4 == null) {
              return null;
            }
            if (null != var4.message) {
              return null;
            }
            this.nameAvailable = var4.success;
            this.checkedName = param0;
          }
          if (this.nameAvailable) {
            stackIn_17_0 = QuickChatPhraseDefinition.field_k;
            return stackIn_17_0;
          }
          stackIn_15_0 = DialogMessagePane.field_K;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("hj.I(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void updateAccountDialogInput(int param0, int param1) {
        if (param0 != 2) {
          String var3 = (String) null;
          AccountNameAvailabilityValidator.measureMenuTextWidth(true, false, (String) null);
        }
        ByteArrayStore.pollAccountDialogInputResult((byte) 99);
    }

    static {
        int var1 = 0;
        long var2 = 0L;
        long var4 = 0L;
        long var6 = 0L;
        long var8 = 0L;
        long var10 = 0L;
        long var12 = 0L;
        int var14 = 0;
        IntrusiveDeque discarded$0 = new IntrusiveDeque();
        field_o = new long[11];
        field_n = new long[32];
        field_k = new long[8][256];
        int var0 = 0;
        while (var0 < 256) {
            var1 = "ᠣ웨螸ŏ㚦틵祯酒悼鮎ꌌ笵ᷠퟂ⹋﹗ᕷ㟥鿰䫚壉⤊놠殅뵝ჴ쬾է䆋Ᵹ闘ﯮ籦\udd17䞞쨭뼇굚茳挂ꩱ젙䧙守騦㊰햀뻍㑈ｺ遟⁨᪮둔錢擱猒䀈쏬\udba1贽需켫皂혛떯橐䗳ワ㽕ꋪ斺⿀\ude1c﵍鉵ڊ닦ฟ拔ꢖ暈╙葲㥌幸㢌톥댡鰞䏇ﰄ写洍﫟縤㮫츑轎럫㲁铷뤓ⳓ쐃噄義⪻셓\udc0b鵬ㅴ겉ᓡᘺ椉炶탭챂颤⡜".charAt(var0 / 2);
            var2 = (var0 & 1) != 0 ? (long)(255 & var1) : (long)(var1 >>> 8);
            var4 = var2 << 1;
            if (256L <= var4) {
                var4 = var4 ^ 285L;
            }
            var6 = var4 << 1;
            if (var6 >= 256L) {
                var6 = var6 ^ 285L;
            }
            var8 = var6 ^ var2;
            var10 = var6 << 1;
            if (var10 >= 256L) {
                var10 = var10 ^ 285L;
            }
            var12 = var10 ^ var2;
            field_k[0][var0] = ValidatedTextField.bitwiseOr(ValidatedTextField.bitwiseOr(var4 << 8, ValidatedTextField.bitwiseOr(ValidatedTextField.bitwiseOr(ValidatedTextField.bitwiseOr(var2 << 32, ValidatedTextField.bitwiseOr(ValidatedTextField.bitwiseOr(var2 << 48, var2 << 56), var6 << 40)), var10 << 24), var8 << 16)), var12);
            for (var14 = 1; var14 < 8; var14++) {
                field_k[var14][var0] = ValidatedTextField.bitwiseOr(field_k[var14 - 1][var0] << 56, field_k[-1 + var14][var0] >>> 8);
            }
            var0++;
        }
        field_o[0] = 0L;
        int var15 = 1;
        var0 = var15;
        while (var15 <= 10) {
            var1 = (var15 - 1) * 8;
            field_o[var15] = CardModelRenderer.bitwiseXor(CardModelRenderer.bitwiseXor(CardModelRenderer.bitwiseXor(UiFontTextWidgetRenderer.bitwiseAnd(field_k[5][5 + var1], 16711680L), CardModelRenderer.bitwiseXor(CardModelRenderer.bitwiseXor(CardModelRenderer.bitwiseXor(CardModelRenderer.bitwiseXor(UiFontTextWidgetRenderer.bitwiseAnd(71776119061217280L, field_k[1][1 + var1]), UiFontTextWidgetRenderer.bitwiseAnd(-72057594037927936L, field_k[0][var1])), UiFontTextWidgetRenderer.bitwiseAnd(field_k[2][2 + var1], 280375465082880L)), UiFontTextWidgetRenderer.bitwiseAnd(field_k[3][3 + var1], 1095216660480L)), UiFontTextWidgetRenderer.bitwiseAnd(field_k[4][var1 + 4], 4278190080L))), UiFontTextWidgetRenderer.bitwiseAnd(field_k[6][6 + var1], 65280L)), UiFontTextWidgetRenderer.bitwiseAnd(255L, field_k[7][7 + var1]));
            var15++;
        }
    }
}
