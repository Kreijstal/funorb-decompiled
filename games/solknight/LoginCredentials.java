/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    abstract void writeCredentials(int param0, PacketBuffer param1);

    final static void selectLocalizedLoadingMessages(byte param0, int param1) {
        TextLayout.field_b = AccountResponseAndMenuMessages.field_j[param1];
        if (param0 < 25) {
          return;
        }
        AppletFocusAndLocalizedStatus.field_a = StartupMessagesAndFaceOrdering.field_a[param1];
        InsetInputFieldRenderer.field_r = ValidatedTextField.field_W[param1];
    }

    abstract LoginCredentialType getCredentialType(int param0);

    final static void requestReconnectProgressView(int param0, byte param1, BitmapFont param2, int param3, int param4, Sprite[] param5, int param6, int param7, int param8, BitmapFont param9, Sprite[] param10, int param11, int param12, int param13) {
        if (param1 != -93) {
          return;
        }
        try {
          AccountServiceAndBytePoolSupport.enterReconnectProgressState(false);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "aa.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + (param10 != null ? "{...}" : "null") + ',' + param11 + ',' + param12 + ',' + param13 + ')');
        }
    }

    static {
    }
}
