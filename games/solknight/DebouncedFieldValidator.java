/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    static String field_a;
    static String field_b;
    private long field_c;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_b = null;
        if (param0 != 350) {
          field_a = (String) null;
        }
    }

    public final void recordInputChange(byte param0) {
        this.field_c = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
        if (param0 != -127) {
          field_a = (String) null;
        }
    }

    abstract AccountFeedbackAndFrameHistory evaluateValidationStatus(byte param0);

    public final String getValidationMessage(int param0) {
        if (this.hasMissingInput(109)) {
          return null;
        }
        if (param0 >= -66) {
          this.field_c = -47L;
          if (350L + this.field_c <= ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1)) {
            return this.evaluateValidationMessage(8192);
          }
          return null;
        }
        if (350L + this.field_c <= ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1)) {
          return this.evaluateValidationMessage(8192);
        }
        return null;
    }

    abstract String evaluateValidationMessage(int param0);

    final static void openAccountRegistrationPanel(int param0) {
        RegistrationAndAchievementState.field_d = new AccountRegistrationPanel();
        if (param0 == 350) {
          ContentTransitionDialog.field_cb.replaceContent(-3399, RegistrationAndAchievementState.field_d);
          return;
        }
        DebouncedFieldValidator.isGameSessionConnected((byte) -49);
        ContentTransitionDialog.field_cb.replaceContent(-3399, RegistrationAndAchievementState.field_d);
    }

    public final AccountFeedbackAndFrameHistory getValidationStatus(int param0) {
        if (this.hasMissingInput(param0 + 9480)) {
          return RegistrationAndSoundStatusText.field_b;
        }
        if (ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1) < this.field_c + 350L) {
          return MusicPatchNode.field_E;
        }
        if (param0 == -9362) {
          return this.evaluateValidationStatus((byte) -103);
        }
        return (AccountFeedbackAndFrameHistory) null;
    }

    final static boolean isGameSessionConnected(byte param0) {
        if (param0 >= -41) {
          return false;
        }
        if (MouseWheelInput.field_d == null) {
          return false;
        }
        if (InheritableWidgetStyle.field_Y != AccountRequestState.field_e) {
          return false;
        }
        return true;
    }

    static {
        field_a = "This password is part of your Player Name, and would be easy to guess";
        field_b = "Level complete";
    }
}
