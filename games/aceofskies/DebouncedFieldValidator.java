/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class DebouncedFieldValidator implements FieldValidator {
    private long field_a;
    static String field_b;

    public final String getValidationMessage(boolean param0) {
        if (!param0) {
          String var3 = (String) null;
          DebouncedFieldValidator.handleLoginResponseCode(-62, -108, (String) null);
          if (this.hasMissingInput(26921)) {
            return null;
          }
          if (MonotonicClientClock.correctedCurrentTimeMillis(-104) >= this.field_a + 350L) {
            return this.evaluateValidationMessage(8192);
          }
          return null;
        }
        if (this.hasMissingInput(26921)) {
          return null;
        }
        if (MonotonicClientClock.correctedCurrentTimeMillis(-104) >= this.field_a + 350L) {
          return this.evaluateValidationMessage(8192);
        }
        return null;
    }

    abstract AccountValidationOutcome evaluateValidationStatus(int param0);

    public final void recordInputChange(byte param0) {
        if (param0 <= 62) {
          this.evaluateValidationMessage(-122);
          this.field_a = MonotonicClientClock.correctedCurrentTimeMillis(-74);
          return;
        }
        this.field_a = MonotonicClientClock.correctedCurrentTimeMillis(-74);
    }

    abstract String evaluateValidationMessage(int param0);

    public final AccountValidationOutcome getValidationStatus(boolean param0) {
        if (this.hasMissingInput(26921)) {
          return GameAppletShell.field_o;
        }
        if (!param0) {
          this.recordInputChange((byte) 120);
          if (!(MonotonicClientClock.correctedCurrentTimeMillis(-113) >= (this.field_a + 350L))) {
            return HardwareOpenGlRenderer.field_Pc;
          }
          return this.evaluateValidationStatus(0);
        }
        if (!(MonotonicClientClock.correctedCurrentTimeMillis(-113) >= (this.field_a + 350L))) {
          return HardwareOpenGlRenderer.field_Pc;
        }
        return this.evaluateValidationStatus(0);
    }

    public static void clearDebouncedValidatorMessage(byte param0) {
        field_b = null;
        if (param0 != -90) {
          String var2 = (String) null;
          DebouncedFieldValidator.handleLoginResponseCode(0, -79, (String) null);
        }
    }

    final static void handleLoginResponseCode(int param0, int param1, String param2) {
        try {
          int var3_int = 101 % ((65 - param0) / 43);
          IntKeyLookup.field_a = false;
          StripedProgressWidget.field_t = false;
          if (InstrumentPatch.field_m != null &&
            InstrumentPatch.field_m.field_z) {
            if (param1 != 8) {
            } else {
              if (!TextureCoordinateGenerationMode.field_a) {
                param2 = EmailAvailabilityRequest.field_e;
              } else {
                param2 = QuickChatPhraseDefinition.field_p;
              }
              param1 = 2;
              OpenGlMaterialEffectManager.field_b.setAccountAndClearPassword(ContactUpdatesAndLoginState.field_a, 122);
            }
            boolean var4 = true;
            if (10 == param1) {
              InstructionsAndAccountPromptText.showDisplayNameForm(10);
              var4 = false;
            }
            if (var4) {
              if (IntKeyLookup.field_a) {
                param2 = TextSubstitutionAndClockState.substituteIndexedPlaceholders(LabeledWidgetContainer.field_v, 107, new String[]{param2});
              }
              if (HardwareTextureFallbackEffect.field_f) {
                param2 = FramedTextFieldPainter.field_n;
              }
              InstrumentPatch.field_m.showResult((byte) -117, param1, param2);
            }
            if (256 != param1) {
              if (10 == param1) {
                return;
              }
              if (!TextureCoordinateGenerationMode.field_a) {
                OpenGlMaterialEffectManager.field_b.clearCredentials(310);
                return;
              }
            }
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "li.I(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = "to return to the normal view.";
    }
}
