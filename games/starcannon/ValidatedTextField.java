/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidatedTextField extends EditableTextField implements FieldValidatorProvider {
    private int field_K;
    private FieldValidator field_L;

    public final FieldValidator getFieldValidator(boolean param0) {
        if (param0) {
          return (FieldValidator) null;
        }
        return this.field_L;
    }

    ValidatedTextField(String param0, WidgetEventListener param1, int param2) {
        super(param0, param1, param2);
    }

    final static void reopenLoginWithPreviousIdentifier(byte param0) {
        int var1 = -66 / ((param0 - 23) / 56);
        String var2 = (String) null;
        LoginDialogAndElapsedTime.replaceLoginDialog((String) null, LoginAccountCreationResources.field_c, (byte) 92);
    }

    final String getTooltipText(int param0) {
        if (!this.field_h) {
          return null;
        }
        if (this.field_p == null) {
          return null;
        }
        PendingRankingTableRequest.setTooltipAnchor(PowerupGuideAndOverlaySupport.field_c, AgeAndAchievementMenuResources.field_d - this.field_K + this.field_i, 1);
        if (param0 != 12606) {
          return (String) null;
        }
        return this.field_p;
    }

    final static void onClientServicesInitialized(int param0) {
        if (param0 <= 65) {
          ValidatedTextField.onClientServicesInitialized(69);
        }
    }

    final void notifyTextChanged(boolean param0) {
        super.notifyTextChanged(param0);
        if (null != this.field_L) {
          this.field_L.recordInputChange((byte) 58);
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, int param3) {
        if (param0 < 27) {
          return;
        }
        try {
          super.updatePointer(90, param1, param2, param3);
          this.field_K = -param1 + AgeAndAchievementMenuResources.field_d - this.field_s;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ng.U(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void compactFaceDepthBuckets(int param0) {
        int var2 = 0;
        int var1_int = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = StarCannon.field_A;
        try {
          var1_int = MediumDifficultyPromptAndScratchBuffer.field_a[0];
          for (var2 = param0; var2 < MediumDifficultyPromptAndScratchBuffer.field_a.length; var2++) {
            var3 = MediumDifficultyPromptAndScratchBuffer.field_a[var2];
            ArrayBlockSupport.copyIntRange(IntrusiveNodeHashTable.field_d, var2 << 4, IntrusiveNodeHashTable.field_d, var1_int, var3);
            var1_int = var1_int + var3;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "ng.P(" + param0 + ')');
        }
    }

    final void setFieldValidator(FieldValidator param0, int param1) {
        try {
          this.field_L = param0;
          if (param1 != 0) {
            FieldValidator var4 = (FieldValidator) null;
            this.setFieldValidator((FieldValidator) null, 118);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ng.S(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static PasswordRuleResultAndLinePainter validateEmailAddress(byte param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        String var4 = null;
        PasswordRuleResultAndLinePainter var5 = null;
        PasswordRuleResultAndLinePainter stackIn_4_0 = null;
        PasswordRuleResultAndLinePainter stackIn_7_0 = null;
        PasswordRuleResultAndLinePainter stackIn_10_0 = null;
        PasswordRuleResultAndLinePainter stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != null &&
            param1.length() != 0) {
            if (param0 < 94) {
              stackIn_7_0 = (PasswordRuleResultAndLinePainter) null;
              return stackIn_7_0;
            }
            var2_int = param1.indexOf('@');
            if (var2_int == -1) {
              stackIn_10_0 = AccountValidationResult.field_b;
              return stackIn_10_0;
            }
            var3 = param1.substring(0, var2_int);
            var4 = param1.substring(var2_int + 1);
            var5 = DequeWidgetContainer.validateEmailLocalPart((byte) 63, var3);
            if (var5 == null) {
              return HuffmanDecoder.validateEmailDomain(var4, 112);
            }
            stackIn_14_0 = var5;
            return stackIn_14_0;
          }
          stackIn_4_0 = DiskArchiveRequest.field_x;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("ng.Q(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    static {
    }
}
