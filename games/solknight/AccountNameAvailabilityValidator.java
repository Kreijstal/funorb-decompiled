/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    private String checkedName;
    private boolean nameAvailable;

    final static void initializeAccountChoiceSelection(int param0, boolean param1) {
        AccountMenuPainter.field_h = 0;
        NameSuggestionsPanel.field_L = 0;
        ArchiveSource.field_a = 0;
        HighscoreMenuResources.field_e = RegistrationTextAndFrameState.field_e;
        GameKeyHandler.field_b = new AccountServiceAndBytePoolSupport(2);
        GameKeyHandler.field_b.resetSelectionMode(param1, -1, BufferedSocket.hitTestAccountChoices(BufferedSocket.field_m, PacketBuffer.field_j, param0), param0 + 121);
    }

    final String getValidationMessage(String param0, boolean param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        String var5 = null;
        CharSequence var6 = null;
        String stackIn_5_0 = null;
        Object stackIn_11_0 = null;
        String stackIn_15_0 = null;
        String stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            var5 = (String) null;
            this.getValidationMessage((String) null, true);
          }
          var6 = (CharSequence) ((Object) param0);
          var3 = TextLabelFramePainter.getAccountNameValidationError(var6, 0);
          if (var3 != null) {
            stackIn_5_0 = var3;
            return stackIn_5_0;
          }
          if (!param0.equals(this.checkedName)) {
            var4 = PacketBuffer.pollAccountNameCheck(param0, (byte) 122);
            if (var4 == null) {
              return null;
            }
            if (null != var4.message) {
              stackIn_11_0 = null;
              return (String) (stackIn_11_0);
            }
            this.nameAvailable = var4.success;
            this.checkedName = param0;
          }
          if (this.nameAvailable) {
            stackIn_17_0 = Bzip2State.field_o;
            return stackIn_17_0;
          }
          stackIn_15_0 = EmailValidationError.field_d;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_20_0 = var3_ref;
          stackIn_20_1 = new StringBuilder().append("df.K(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final void invalidateCheckedName(boolean param0) {
        this.checkedName = null;
        if (!param0) {
          String var3 = (String) null;
          this.getValidationMessage((String) null, true);
        }
    }

    final static void resetTooltipState(int param0) {
        MenuSelectionAndLevelParameters.field_c = -1;
        StandardContentDialog.field_ib = null;
        SpriteBackedWidgetStyle.field_a = param0;
        AppletSessionAndPoolState.field_d = 0;
        NetworkGameClient.field_u = false;
    }

    final AccountFeedbackAndFrameHistory getValidationStatus(String param0, byte param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        String var4 = null;
        CharSequence var5 = null;
        AccountFeedbackAndFrameHistory stackIn_2_0 = null;
        AccountFeedbackAndFrameHistory stackIn_8_0 = null;
        AccountFeedbackAndFrameHistory stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = (CharSequence) ((Object) param0);
          if (!UiWidget.isValidDisplayNameCandidate(111, var5)) {
            stackIn_2_0 = NameValidationAndGameOverResources.field_f;
            return stackIn_2_0;
          }
          if (!param0.equals(this.checkedName)) {
            var3 = PacketBuffer.pollAccountNameCheck(param0, (byte) 100);
            if (var3 != null &&
              var3.message == null) {
              this.checkedName = param0;
              this.nameAvailable = var3.success;
            } else {
              stackIn_8_0 = SpriteState.field_u;
              return stackIn_8_0;
            }
          }
          if (param1 > -109) {
            var4 = (String) null;
            this.getValidationMessage((String) null, true);
          }
          if (!this.nameAvailable) {
            stackIn_15_0 = NameValidationAndGameOverResources.field_f;
          } else {
            stackIn_15_0 = IndexedSpriteState.field_g;
          }
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("df.J(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(')').toString());
        }
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    static {
    }
}
