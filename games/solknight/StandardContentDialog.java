/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StandardContentDialog extends ContentTransitionDialog {
    static String field_ib;
    static int field_gb;
    static java.applet.Applet field_jb;
    static String field_hb;

    StandardContentDialog(ModalDialogHost param0, UiWidget param1) {
        super(param0, param1, 33, 20, 30);
    }

    final void replaceContent(int param0, UiWidget param1) {
        try {
          if (param0 != -3399) {
            UiWidget var4 = (UiWidget) null;
            this.replaceContent(-9, (UiWidget) null);
          }
          super.replaceContent(param0 + 0, param1);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "s.NA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void discardDeclaredStaticReferences(int param0) {
        if (param0 != -1) {
          return;
        }
        field_ib = null;
        field_hb = null;
        field_jb = null;
    }

    final static String getLoginPrefillIdentifier(int param0) {
        String var1 = "";
        if (ClientException.field_a != null) {
          var1 = ClientException.field_a.getAccountIdentifier(-19569);
        }
        int var2 = -90 % ((param0 - 58) / 51);
        if (var1.length() == 0) {
          var1 = RegistrationAgreementPane.getRegistrationAgreementText((byte) 127);
        }
        if (var1.length() == 0) {
          var1 = ClientClockAndMusicLoadingText.field_a;
        }
        return var1;
    }

    final static void disposeAudioChannels(int param0) {
        if (null != RichTextWidget.field_P) {
          RichTextWidget.field_P.dispose();
        }
        if (param0 != 0) {
          StandardContentDialog.getLoginPrefillIdentifier(-8);
          if (null != StatefulWidgetTheme.field_r) {
            StatefulWidgetTheme.field_r.dispose();
            return;
          }
          return;
        }
        if (null == StatefulWidgetTheme.field_r) {
          return;
        }
        StatefulWidgetTheme.field_r.dispose();
    }

    static {
        field_gb = 0;
        field_ib = null;
    }
}
