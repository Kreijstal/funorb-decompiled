/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginDialogAndPreviewState {
    static IntrusiveDeque field_b;
    static IntrusiveDeque field_c;
    static String field_a;

    public static void clearLoginDialogReferences(byte param0) {
        field_b = null;
        field_a = null;
        field_c = null;
        if (param0 >= -4) {
          String var2 = (String) null;
          LoginDialogAndPreviewState.showLoginDialogWithIntGuard(true, 37, false, (String) null);
        }
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    final static void showLoginDialog(boolean param0, byte param1, boolean param2, String param3) {
        try {
          if (param1 != 98) {
            LoginDialogAndPreviewState.clearLoginDialogReferences((byte) 46);
          }
          RememberedLoginMethod.resetAccountFlowState(param1 ^ -99);
          VineParticle.field_j.closeAllDialogs(param1 ^ 25);
          NoticeAndStartupArtwork.field_e = new LoginPanel(IndexedSpriteState.field_b, (String) null, LoginCredentialKind.field_a, param0, param2);
          StripedProgressWidget.field_C = new StandardContentDialog(VineParticle.field_j, NoticeAndStartupArtwork.field_e);
          VineParticle.field_j.showDialog((byte) -101, StripedProgressWidget.field_C);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "bd.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean hasLoginOrGameSocket(int param0) {
        if (param0 != 25951) {
          return true;
        }
        if (null == IsaacRandom.field_g) {
          return false;
        }
        if (TooltipAndWidgetTheme.field_h.canReadLoginReplyOrGamePackets(param0 - 25949)) {
          return true;
        }
        return false;
    }

    static {
        field_b = new IntrusiveDeque();
        field_c = new IntrusiveDeque();
        field_a = "Unpacking sound effects";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void showLoginDialogWithIntGuard(boolean param0, int param1, boolean param2, String param3) {
        try {
          if (param1 != 98) {
            LoginDialogAndPreviewState.clearLoginDialogReferences((byte) 46);
          }
          RememberedLoginMethod.resetAccountFlowState(param1 ^ -99);
          VineParticle.field_j.closeAllDialogs(param1 ^ 25);
          NoticeAndStartupArtwork.field_e = new LoginPanel(IndexedSpriteState.field_b, (String) null, LoginCredentialKind.field_a, param0, param2);
          StripedProgressWidget.field_C = new StandardContentDialog(VineParticle.field_j, NoticeAndStartupArtwork.field_e);
          VineParticle.field_j.showDialog((byte) -101, StripedProgressWidget.field_C);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "bd.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }
}
