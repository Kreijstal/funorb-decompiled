/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextFieldValidator extends DebouncedFieldValidator implements TextFieldListener {
    static java.security.SecureRandom field_k;
    private EditableTextField field_l;
    static String field_m;
    static int[] field_n;

    final static void drawAccountOverlay(boolean param0, byte param1) {
        if (param1 <= 55) {
          field_k = (java.security.SecureRandom) null;
        }
        MenuWidgetNode.drawOverlayScene(true, param0, (byte) 111);
    }

    abstract String getValidationMessage(byte param0, String param1);

    abstract FieldValidationStatus getValidationStatus(String param0, byte param1);

    public final void onTextChanged(EditableTextField param0, byte param1) {
        try {
          this.recordInputChange(true);
          int var3_int = 31 % ((-76 - param1) / 41);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "hi.U(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final FieldValidationStatus evaluateValidationStatus(int param0) {
        if (param0 != 11269) {
          return (FieldValidationStatus) null;
        }
        return this.getValidationStatus(this.field_l.field_n, (byte) 120);
    }

    final static void drawSpawnSpatterEffects(boolean param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        WorldObject var6 = null;
        int var8 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var7 = 0;
        var8 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0) {
            return;
          }
          var4 = PendingByteArrayRead.field_p.field_e + 24;
          var5 = PendingByteArrayRead.field_p.field_g;
          for (var1_int = 0; var1_int < LoginPanelAndScoreState.field_c; var1_int++) {
            var6 = AlphaWidgetContainer.field_F[var1_int];
            var3 = -var5 + (int)(((double)var6.field_j.field_g + var6.field_l.field_a) * 24.0);
            var2 = (int)(24.0 * ((double)var6.field_j.field_e + var6.field_l.field_f)) - var4;
            if (var2 >= -96 &&
              -96 <= var3 &&
              var2 <= 736 &&
              var3 <= 576 ||
              (var6.field_i == 5 ||
              var6.field_i == 24)) {
              var7 = var6.field_i;
              if (var7 == 36) {
                SpriteLoadingAndHighscoreSupport.drawFadingSpawnSpatter(var2, var3, 25, var6);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "hi.P(" + param0 + ')');
        }
    }

    TextFieldValidator(EditableTextField param0) {
        try {
          this.field_l = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "hi.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final boolean hasMissingInput(byte param0) {
        int var2;
        boolean stackIn_5_0 = false;
        var2 = 67 % ((param0 + 4) / 59);
        stackIn_5_0 = (null == this.field_l.field_n) || (0 == this.field_l.field_n.length());
        return stackIn_5_0;
    }

    public final void onTextSubmitted(EditableTextField param0, int param1) {
        try {
          int var3_int = 12 / ((param1 - 0) / 41);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "hi.T(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearValidatorStatics(int param0) {
        field_m = null;
        field_n = null;
        if (param0 != 24) {
          CharSequence var2 = (CharSequence) null;
          TextFieldValidator.parseDecimalInteger(27, (CharSequence) null);
        }
        field_k = null;
    }

    final static int parseDecimalInteger(int param0, CharSequence param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int stackIn_1_0 = 0;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -110 / ((27 - param0) / 54);
          stackIn_1_0 = RegistrationAndIntegerParsing.parseIntInRadix(10, true, -6514, param1);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("hi.N(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final String evaluateValidationMessage(byte param0) {
        int var2 = -73 % ((param0 + 51) / 49);
        return this.getValidationMessage((byte) 31, this.field_l.field_n);
    }

    static {
        field_m = "Damn! The rest of my weaponry and ammo are in the wreck. I'll have to make do with my trusty auto gun instead.";
    }
}
