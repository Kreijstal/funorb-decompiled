/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MatchingFieldValidator extends TextFieldValidator {
    static int field_p;
    static Sprite field_m;
    static Sprite field_l;
    private EditableTextField field_q;
    static LoginCredentialKind field_o;
    static String field_k;
    static String field_n;

    final static void writeHighscoreSubmissionPacket(int param0, PendingHighscoreSubmission param1, byte param2) {
        CipheredBitPacketBuffer var7 = null;
        CipheredBitPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = stellarshard.field_B;
        try {
          var7 = StandardContentDialog.field_fb;
          var8 = var7;
          var8.writeCipheredByte(param0, 950);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(false, 1);
          var8.writeShort(param1.field_u, -123);
          var8.writeShort(param1.field_s, -123);
          var8.writeShort(param1.field_q, -118);
          var8.writeInt(0, param1.field_l);
          var8.writeInt(0, param1.field_p);
          var8.writeInt(0, param1.field_t);
          var8.writeInt(0, param1.field_n);
          var8.writeByte(false, param1.field_m.length);
          for (var5 = 0; param1.field_m.length > var5; var5++) {
            var7.writeInt(0, param1.field_m[var5]);
          }
          if (param2 != 80) {
            MatchingFieldValidator.clearCurrentGameState((byte) 58);
          }
          var8.appendCrc32(var4, (byte) -3);
          var8.backpatchByteLength(-var4 + var8.position, (byte) -124);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ea.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static int getClientTickRate(byte param0) {
        int var1 = -76 % ((param0 - 48) / 43);
        return (int)(1000000000L / NetworkArchiveRequest.field_B);
    }

    final String getValidationMessage(byte param0, String param1) {
        FieldValidator var3 = null;
        int var3_int = 0;
        RuntimeException var3_ref = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        String stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_q instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_q)).getFieldValidator((byte) 54);
            if (var3 != null) {
              if (var3.getValidationStatus(-28036) == AccountTextCharacterCheck.field_c &&
                !param1.equals(this.field_q.field_m)) {
                stackIn_8_0 = PasswordValidator.field_o;
                return stackIn_8_0;
              }
              stackIn_10_0 = var3.getValidationMessage(-22773);
              return stackIn_10_0;
            }
          }
          var3_int = -99 / ((20 - param0) / 40);
          if (param1.equals(this.field_q.field_m)) {
            return null;
          }
          stackIn_14_0 = PasswordValidator.field_o;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("ea.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    public static void clearHighscoreSupportReferences(byte param0) {
        field_n = null;
        field_o = null;
        field_m = null;
        field_k = null;
        if (param0 != 117) {
          MatchingFieldValidator.getClientTickRate((byte) 34);
        }
        field_l = null;
    }

    final static void clearCurrentGameState(byte param0) {
        int var1_int = 0;
        int var2 = stellarshard.field_B;
        int var1_intLifetime1;
        int var1_intLifetime2;
        try {
          EmailFormatValidator.field_k = EmailFormatValidator.field_k - MembershipOfferArtwork.field_c;
          MembershipOfferArtwork.field_c = 0;
          if (param0 < 79) {
            MatchingFieldValidator.clearHighscoreSupportReferences((byte) 66);
          }
          for (var1_int = 0; 1000 > var1_int; var1_int++) {
            DisplayMode.entities[var1_int] = null;
          }
          for (var1_intLifetime1 = 0; var1_intLifetime1 < 3000; var1_intLifetime1++) {
            QuickChatPhraseLoader.field_b[var1_intLifetime1] = null;
          }
          for (var1_intLifetime2 = 0; var1_intLifetime2 < 1000; var1_intLifetime2++) {
            EmailLoginCredentials.field_e[var1_intLifetime2] = null;
          }
          ClientInputTiming.field_b = 0;
          TooltipState.field_e = -1;
          StripedProgressWidget.field_H = 0;
          DualLinkDequeIterator.field_i = false;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ea.B(" + param0 + ')');
        }
    }

    final OverlayUiTheme getValidationStatus(byte param0, String param1) {
        FieldValidator var3 = null;
        RuntimeException var3_ref = null;
        OverlayUiTheme stackIn_5_0 = null;
        OverlayUiTheme stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_q instanceof FieldValidatorProvider) {
            var3 = ((FieldValidatorProvider) ((Object) this.field_q)).getFieldValidator((byte) 30);
            if (var3 != null &&
              var3.getValidationStatus(-28036) != AccountTextCharacterCheck.field_c) {
              stackIn_5_0 = GameFontResources.field_c;
              return stackIn_5_0;
            }
          }
          if (param0 < 10) {
            MatchingFieldValidator.clearHighscoreSupportReferences((byte) 85);
          }
          if (param1.equals(this.field_q.field_m)) {
            stackIn_11_0 = AccountTextCharacterCheck.field_c;
          } else {
            stackIn_11_0 = GameFontResources.field_c;
          }
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("ea.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    MatchingFieldValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        try {
          this.field_q = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ea.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_o = new LoginCredentialKind(2);
        field_k = "Unpacking models";
        field_n = "Data server full or too many connections from your address. Please try again in a few minutes.";
    }
}
