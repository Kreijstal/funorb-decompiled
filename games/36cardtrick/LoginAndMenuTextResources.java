/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginAndMenuTextResources {
    static int[] field_c;
    static BitmapFont field_a;
    static String field_b;

    final static void openLoginDialog(String param0, int param1, boolean param2, boolean param3) {
        try {
          ModalDialogHost.resetAccountUiFlow(-23687);
          if (param1 != 1024) {
            LoginAndMenuTextResources.clearStaticReferences(-72);
          }
          DialogAndTextResources.field_c.closeAllDialogs(126);
          LoginDialogState.field_a = new LoginPanel(StripedProgressWidget.field_y, (String) null, DirectByteArrayStore.field_e, param2, param3);
          IntrusiveNodeHashTable.field_h = new StandardContentDialog(DialogAndTextResources.field_c, LoginDialogState.field_a);
          DialogAndTextResources.field_c.showDialog(IntrusiveNodeHashTable.field_h, (byte) -34);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "mb.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void applyDefaultAccountUiTheme(int param0, int param1, RgbSprite[] param2, boolean param3, int param4, int param5, RgbSprite[] param6, int param7, int param8, int param9, int param10, BitmapFont param11) {
        try {
          AccountUiSupport.configureAccountUiTheme(param5, param0, param0, param7, param2, param8, param10, param1, param9, param11, param6, param10, true, param3, param11);
          if (param4 != 9414) {
            field_c = (int[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "mb.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ',' + param7 + ',' + param8 + ',' + param9 + ',' + param10 + ',' + (param11 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 == 1024) {
          field_a = null;
          field_b = null;
          field_c = null;
          return;
        }
        field_b = (String) null;
        field_a = null;
        field_b = null;
        field_c = null;
    }

    static {
        field_c = new int[1024];
        field_b = "Confirm Email:";
    }
}
