/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    static int field_z;
    static HighscoreAndBackdropResources field_y;
    static Sprite[] field_B;
    static int field_C;
    static volatile int field_D;
    int field_w;
    static AccountRequestState field_x;
    static Sprite[] field_A;

    static long bitwiseOr(long param0, long param1) {
        return param0 | param1;
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        if (param0 != 0) {
          return;
        }
        if (null == this.field_t) {
          return;
        }
        if (this.field_w == 0) {
          return;
        }
        if (this.field_w == 256) {
          this.field_t.drawWidget(param0, param1 + this.field_s, (byte) 49, param3 + this.field_j);
          return;
        }
        Sprite var6 = new Sprite(this.field_t.field_i, this.field_t.field_f);
        ScoreSubmissionAndVictoryText.pushSpriteRasterTarget(var6, 26095);
        this.field_t.drawWidget(param0, 0, param2, 0);
        AchievementUnlockNotice.popRasterTarget(-110);
        var6.drawWithOpacity(this.field_s + param1, this.field_j + param3, this.field_w);
    }

    public static void clearAccountUiReferences(int param0) {
        field_y = null;
        field_x = null;
        if (param0 == 24288) {
          field_A = null;
          field_B = null;
          return;
        }
        String[] var2 = (String[]) null;
        AlphaWidgetContainer.applyAccountValidationReply(-11, (String) null, (String[]) null, -43);
        field_A = null;
        field_B = null;
    }

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_s, param0.field_j, param0.field_i, param0.field_f, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(0, this.field_i, (byte) 117, this.field_f, 0);
          this.field_w = 256;
          this.field_t = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ie.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void applyAccountValidationReply(int param0, String param1, String[] param2, int param3) {
        String[] var4 = null;
        RuntimeException var4_ref = null;
        String[] var5 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          field_x = LoginCredentialType.field_f;
          if (param0 > -99) {
            AlphaWidgetContainer.clearStaticReferences(-121);
          }
          if (param3 == 255) {
            stackIn_6_0 = !(AccountValidationResult.field_a >= 13);
            CanvasAndAudioSetup.field_a = ConfirmedEmailAvailabilityValidator.createAccountSuccessResult(stackIn_6_0, false);
            var5 = (String[]) null;
            IntHashTable.publishAccountNameSuggestions((byte) -12, (String[]) null);
            return;
          }
          if (param3 >= 100 &&
            param3 <= 105) {
            var4 = param2;
            IntHashTable.publishAccountNameSuggestions((byte) -12, var4);
            CanvasAndAudioSetup.field_a = ClientErrorReportingAndSignupText.createAccountSuggestionsResult(param2, 0);
            return;
          }
          CanvasAndAudioSetup.field_a = ChatRecordAndNameSuggestionText.createAccountErrorResult(param1, param3, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_14_0 = var4_ref;
          stackIn_14_1 = new StringBuilder().append("ie.LA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void clearStaticReferences(int param0) {
        if (param0 != -1) {
          field_y = (HighscoreAndBackdropResources) null;
        }
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_w = 256;
    }

    static {
        field_D = 0;
        field_C = 0;
    }
}
