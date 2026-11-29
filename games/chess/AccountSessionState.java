/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountSessionState {
    static ResourceArchive field_d;
    static String field_a;
    static boolean field_c;
    static LobbyWidget field_b;
    static LobbyWidget field_e;

    final static void resetAccountDialogState(byte param0) {
        SecondaryNodeHashTable.field_g = false;
        LobbyContextMenu.field_Nb = false;
        ChessBoardState.setAccountDialogAction(false, -1);
        DelegatingCanvas.field_a = DropTargetWidgetContainer.field_T;
        MidiPcmStream.field_A = DropTargetWidgetContainer.field_T;
        if (param0 <= 30) {
          field_a = (String) null;
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_a = null;
        if (param0 >= -29) {
          return;
        }
        field_b = null;
        field_d = null;
    }

    final static void setAppletStartupMarker(java.applet.Applet param0, byte param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        if (param1 != -12) {
          return;
        }
        try {
          NumericDateInputWidget.field_U = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          var4 = -1L;
          TextFieldValidator.writeBrowserCookie(var3, 11440, param0, var4, var2);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "bo.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_a = "<%0> wants to draw.";
        field_c = true;
    }
}
