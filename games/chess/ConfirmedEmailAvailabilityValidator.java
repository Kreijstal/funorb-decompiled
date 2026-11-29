/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConfirmedEmailAvailabilityValidator extends TextFieldValidator {
    static int field_p;
    private boolean field_o;
    static int[] field_n;
    private MatchingFieldValidator field_q;
    static String[] field_m;
    private String field_l;

    public static void clearStaticReferences(boolean param0) {
        field_m = null;
        if (!param0) {
          return;
        }
        field_n = null;
    }

    final static void updateRematchMenuLabel(int param0) {
        int var2 = Chess.field_G;
        if (param0 <= -9) {
          if (MatchingFieldValidator.field_p.field_m) {
            if ((1 << MatchingFieldValidator.field_p.field_a & MatchingFieldValidator.field_p.field_B.field_c) != 0) {
              ModalDialogHost.field_R[36] = QuickChatPhraseDefinition.field_w;
              return;
            }
            if (MatchingFieldValidator.field_p.field_B.field_c != 0) {
              ModalDialogHost.field_R[36] = ChessPieceAndFontSupport.field_e;
              return;
            }
            if ((MatchingFieldValidator.field_p.field_A | 1 << MatchingFieldValidator.field_p.field_a) == -1 + (1 << MatchingFieldValidator.field_p.field_B.field_h)) {
              ModalDialogHost.field_R[36] = IntrusiveDeque.field_c;
              return;
            }
            ModalDialogHost.field_R[36] = PasswordFieldRenderer.field_J;
            return;
          }
          if ((MatchingFieldValidator.field_p.field_B.field_c & 1 << MatchingFieldValidator.field_p.field_a) != 0) {
            ModalDialogHost.field_R[36] = LobbyOverlayState.field_d;
            return;
          }
          if (MatchingFieldValidator.field_p.field_B.field_c != 0) {
            ModalDialogHost.field_R[36] = LobbySessionSupport.field_d;
            return;
          }
          if ((1 << MatchingFieldValidator.field_p.field_B.field_h) - 1 == (MatchingFieldValidator.field_p.field_A | 1 << MatchingFieldValidator.field_p.field_a)) {
            ModalDialogHost.field_R[36] = LobbyOutputAndQuickChatSupport.field_h;
            return;
          }
          ModalDialogHost.field_R[36] = WhirlpoolAndBrowserSupport.field_U;
          return;
        }
        ConfirmedEmailAvailabilityValidator.clearStaticReferences(false);
        if (MatchingFieldValidator.field_p.field_m) {
          if ((1 << MatchingFieldValidator.field_p.field_a & MatchingFieldValidator.field_p.field_B.field_c) != 0) {
            ModalDialogHost.field_R[36] = QuickChatPhraseDefinition.field_w;
            return;
          }
          if (MatchingFieldValidator.field_p.field_B.field_c != 0) {
            ModalDialogHost.field_R[36] = ChessPieceAndFontSupport.field_e;
            return;
          }
          if ((MatchingFieldValidator.field_p.field_A | 1 << MatchingFieldValidator.field_p.field_a) == -1 + (1 << MatchingFieldValidator.field_p.field_B.field_h)) {
            ModalDialogHost.field_R[36] = IntrusiveDeque.field_c;
            return;
          }
          ModalDialogHost.field_R[36] = PasswordFieldRenderer.field_J;
          return;
        }
        if ((MatchingFieldValidator.field_p.field_B.field_c & 1 << MatchingFieldValidator.field_p.field_a) != 0) {
          ModalDialogHost.field_R[36] = LobbyOverlayState.field_d;
          return;
        }
        if (MatchingFieldValidator.field_p.field_B.field_c != 0) {
          ModalDialogHost.field_R[36] = LobbySessionSupport.field_d;
          return;
        }
        if ((1 << MatchingFieldValidator.field_p.field_B.field_h) - 1 == (MatchingFieldValidator.field_p.field_A | 1 << MatchingFieldValidator.field_p.field_a)) {
          ModalDialogHost.field_R[36] = LobbyOutputAndQuickChatSupport.field_h;
          return;
        }
        ModalDialogHost.field_R[36] = WhirlpoolAndBrowserSupport.field_U;
    }

    final static void returnToLoginScreen(int param0) {
        if (param0 != 12082) {
          return;
        }
        if (!DualLinkDeque.field_b) {
          throw new IllegalStateException();
        }
        LobbyOutputAndQuickChatSupport.field_e = true;
        AccountCheckboxRenderer.openLoginDialogWithBackButton(true, -125);
        StripedProgressWidget.field_Q = 0;
    }

    final String getValidationMessage(String param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_2_0 = null;
        String stackIn_5_0 = null;
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_q.getValidationStatus((byte) -114, param0) == AsyncUrlDownload.field_b) {
            stackIn_2_0 = this.field_q.getValidationMessage(param0, -9316);
            return stackIn_2_0;
          }
          if (param1 != -9316) {
            stackIn_5_0 = (String) null;
            return stackIn_5_0;
          }
          if (this.getValidationStatus((byte) -117, param0) != AsyncUrlDownload.field_b) {
            stackIn_10_0 = LobbyAndLogoSupport.field_c;
            return stackIn_10_0;
          }
          stackIn_8_0 = WeightedLruCache.field_h;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("db.D(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final FieldValidationResult getValidationStatus(byte param0, String param1) {
        int var3_int = 0;
        RuntimeException var3 = null;
        AccountNameCheck var4 = null;
        FieldValidationResult stackIn_3_0 = null;
        FieldValidationResult stackIn_8_0 = null;
        FieldValidationResult stackIn_13_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_int = 28 / ((-49 - param0) / 62);
          if (this.field_q.getValidationStatus((byte) -116, param1) == AsyncUrlDownload.field_b) {
            stackIn_3_0 = AsyncUrlDownload.field_b;
            return stackIn_3_0;
          }
          if (!param1.equals(this.field_l)) {
            var4 = AccountAndContactSupport.getOrRequestAccountNameCheck(26447, param1);
            if (!var4.isNameCheckComplete((byte) 123)) {
              stackIn_8_0 = MouseWheelInput.field_d;
              return stackIn_8_0;
            }
            this.field_l = param1;
            this.field_o = var4.getNameCheckResult(-79);
          }
          if (!this.field_o) {
            stackIn_13_0 = AsyncUrlDownload.field_b;
          } else {
            stackIn_13_0 = ProxyAuthenticationRequiredException.field_a;
          }
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("db.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void writeCancelTableAction(int param0, int param1, int param2) {
        BitPacketBuffer var3 = EditableTextField.field_U;
        var3.writeCipheredByte(param0, -83);
        var3.writeByte(3, (byte) 83);
        var3.writeByte(9, (byte) 103);
        if (param2 == 28113) {
          var3.writeShort(param1, 113);
          return;
        }
    }

    final static LobbyWidget getLobbyTableListWidget(int param0) {
        if (param0 != -1) {
          ConfirmedEmailAvailabilityValidator.writeCancelTableAction(33, 69, -51);
          return RichTextWidget.field_S.field_Kb;
        }
        return RichTextWidget.field_S.field_Kb;
    }

    ConfirmedEmailAvailabilityValidator(EditableTextField param0, EditableTextField param1) {
        super(param0);
        this.field_o = false;
        this.field_l = "";
        try {
          this.field_q = new MatchingFieldValidator(param0, param1);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "db.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_p = 0;
        field_n = new int[8192];
    }
}
