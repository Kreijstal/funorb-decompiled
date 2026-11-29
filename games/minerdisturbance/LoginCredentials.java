/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static String field_a;
    static int field_b;
    static String field_d;
    static boolean field_c;

    final static String getAccountIdentifierWithFallback(int param0) {
        String var1 = "";
        if (MidiPcmStream.field_D != null) {
          var1 = MidiPcmStream.field_D.getAccountIdentifier((byte) 117);
        }
        if (param0 > 74) {
          if (var1.length() == 0) {
            var1 = TextFieldValidator.getCachedAccountIdentifier((byte) -98);
          }
          if (var1.length() == 0) {
            var1 = RichTextLayout.field_r;
          }
          return var1;
        }
        LoginCredentials.createAccountSuccessResult(true, (byte) 38);
        if (var1.length() == 0) {
          var1 = TextFieldValidator.getCachedAccountIdentifier((byte) -98);
        }
        if (var1.length() == 0) {
          var1 = RichTextLayout.field_r;
        }
        return var1;
    }

    abstract LoginCredentialKind getCredentialKind(int param0);

    public static void resetStaticState(int param0) {
        field_a = null;
        field_d = null;
        if (param0 != 0) {
          field_c = false;
        }
    }

    abstract void writeCredentials(PacketBuffer param0, byte param1);

    final static AccountServiceResult createAccountSuccessResult(boolean param0, byte param1) {
        AccountServiceResult var2 = null;
        if (param1 == 105) {
          var2 = new AccountServiceResult(true);
          var2.field_i = param0 ? true : false;
          return var2;
        }
        return (AccountServiceResult) null;
    }

    final static void readAndNormalizeAccountIdentifier(byte param0) {
        CheckboxWidget.field_J = IncomingGamePacketState.field_a.readString(false);
        CharSequence var2 = (CharSequence) ((Object) CheckboxWidget.field_J);
        ClientTextSupport.field_b = LoginPanel.normalizeAccountName(-95, var2);
        if (param0 > -22) {
          LoginCredentials.createAccountSuccessResult(true, (byte) 100);
        }
    }

    static {
        field_a = "Rock blaster: Gun that fires explosives. Does not work underwater.";
        field_d = "Please check if address is correct";
        field_c = false;
    }
}
