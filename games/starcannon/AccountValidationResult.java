/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountValidationResult {
    private String field_i;
    static byte[] field_m;
    static int field_e;
    private boolean field_f;
    static PasswordRuleResultAndLinePainter field_b;
    private boolean field_k;
    static String field_g;
    static String field_l;
    static String field_c;
    static int field_h;
    static int field_j;
    static int field_a;
    static String field_d;

    final static boolean decodeArchivedSpriteSheet(byte param0, int param1, int param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        byte[] var5 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 52 / ((15 - param0) / 60);
          var5 = param3.getFile(param1, true, param2);
          if (var5 == null) {
            return false;
          }
          DelegatingCanvas.decodeIndexedSpriteSheet(var5, 0);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("qb.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final void recordValidationResponse(boolean param0, boolean param1) {
        if (param1) {
          return;
        }
        this.field_k = true;
        this.field_f = param0 ? true : false;
    }

    final String getValidatedIdentifier(byte param0) {
        if (param0 != 2) {
          this.field_i = (String) null;
          return this.field_i;
        }
        return this.field_i;
    }

    final static void resetAccountFlowState(int param0) {
        ModalDialogHost.field_x = false;
        LoginCredentialType.field_c = false;
        GraphicsAndResumeMenuLabels.setAccountDialogResult(param0, 0);
        AlphaWidgetContainer.field_x = AlternateUsernameLoginCredentials.field_k;
        DualLinkNode.field_k = AlternateUsernameLoginCredentials.field_k;
    }

    public static void resetStaticState(int param0) {
        field_g = null;
        if (param0 < -49) {
          field_b = null;
          field_m = null;
          field_c = null;
          field_l = null;
          field_d = null;
          return;
        }
        field_j = 100;
        field_b = null;
        field_m = null;
        field_c = null;
        field_l = null;
        field_d = null;
    }

    final boolean hasValidationResponse(boolean param0) {
        if (param0) {
          return false;
        }
        return this.field_k;
    }

    final boolean isValidationAccepted(byte param0) {
        int var2 = 14 % ((param0 + 8) / 44);
        return this.field_f;
    }

    final static FrameTimer createGameClock(boolean param0) {
        if (!param0) {
          return (FrameTimer) null;
        }
        return (FrameTimer) ((Object) new NanoFrameTimer());
    }

    AccountValidationResult(String param0) {
        this.field_f = false;
        this.field_k = false;
        try {
          this.field_i = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "qb.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = 0;
        field_b = new PasswordRuleResultAndLinePainter();
        field_c = "Not yet achieved";
        field_d = "This entry doesn't match";
        field_l = "Discard";
    }
}
