/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    static IntrusiveDeque field_x;
    private EditableTextField field_r;
    static IndexedSprite[] field_p;
    static int field_w;
    static String[] field_q;
    static IndexedSprite[] field_s;
    static int field_u;
    static IndexedSprite field_v;
    static int field_t;

    final TextValidationStatus getValidationStatus(int param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        TextValidationStatus stackIn_4_0 = null;
        TextValidationStatus stackIn_7_0 = null;
        TextValidationStatus stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_r instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_r)).getFieldValidator((byte) 87);
            if (var3 != null &&
              var3.getValidationStatus(-12317) != ArchiveContainerDecoder.field_e) {
              stackIn_4_0 = LoginCredentials.field_b;
              return stackIn_4_0;
            }
          }
          if (param0 != 8192) {
            stackIn_7_0 = (TextValidationStatus) null;
            return stackIn_7_0;
          }
          if (!param1.equals(this.field_r.field_p)) {
            stackIn_11_0 = LoginCredentials.field_b;
          } else {
            stackIn_11_0 = ArchiveContainerDecoder.field_e;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("nf.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        try {
          this.field_r = param1;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "nf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getKeyboardIdleTicks(boolean param0) {
        if (param0) {
          field_x = (IntrusiveDeque) null;
          return ClientInputAndLoginState.field_c;
        }
        return ClientInputAndLoginState.field_c;
    }

    final static String getCurrentEmailIdentifier(byte param0) {
        if (SocialContact.field_ub == TextHotspotBounds.field_q) {
          return HighscoreSubmissionRequest.field_q;
        }
        if (!PowerUpPickup.field_f.isAvailabilityCheckComplete(false)) {
          return PowerUpPickup.field_f.getEmailAddress((byte) -58);
        }
        if (SocialContact.field_ub == PendingReflectionCheck.field_h) {
          return PowerUpPickup.field_f.getEmailAddress((byte) -58);
        }
        if (param0 >= 125) {
          return IntHashTable.field_c;
        }
        field_x = (IntrusiveDeque) null;
        return IntHashTable.field_c;
    }

    final String getValidationMessage(byte param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        String stackIn_11_0 = null;
        Object stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_r instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_r)).getFieldValidator((byte) 74);
            if (var3 != null) {
              if (var3.getValidationStatus(-12317) == ArchiveContainerDecoder.field_e &&
                !param1.equals(this.field_r.field_p)) {
                stackIn_6_0 = RegistrationAgreementPane.field_N;
                return stackIn_6_0;
              }
              stackIn_8_0 = var3.getValidationMessage(-16034);
              return stackIn_8_0;
            }
          }
          if (!param1.equals(this.field_r.field_p)) {
            stackIn_11_0 = RegistrationAgreementPane.field_N;
            return stackIn_11_0;
          }
          if (param0 >= 47) {
            return null;
          }
          MatchingFieldValidator.clearMenuAndContactResources((byte) -95);
          stackIn_15_0 = null;
          return (String) (stackIn_15_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_18_0 = var3_ref;
          stackIn_18_1 = new StringBuilder().append("nf.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public static void clearMenuAndContactResources(byte param0) {
        field_s = null;
        field_x = null;
        if (param0 == -95) {
          field_p = null;
          field_v = null;
          field_q = null;
          return;
        }
        MatchingFieldValidator.getAppletContainer(true);
        field_p = null;
        field_v = null;
        field_q = null;
    }

    final static java.awt.Container getAppletContainer(boolean param0) {
        if (param0) {
          field_v = (IndexedSprite) null;
          if (null == ClientConnectionPhase.field_a) {
            return (java.awt.Container) ((Object) AppletAccess.getActiveApplet(119));
          }
          return (java.awt.Container) ((Object) ClientConnectionPhase.field_a);
        }
        if (null == ClientConnectionPhase.field_a) {
          return (java.awt.Container) ((Object) AppletAccess.getActiveApplet(119));
        }
        return (java.awt.Container) ((Object) ClientConnectionPhase.field_a);
    }

    static {
        field_w = 0;
        field_x = new IntrusiveDeque();
        field_q = new String[]{"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
    }
}
