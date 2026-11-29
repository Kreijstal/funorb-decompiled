/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PackedTrackCellDirection extends IntrusiveNode {
    static EmailValidationResult field_j;
    static GameServiceMode field_m;
    int field_l;
    static String field_k;
    static boolean field_i;

    final static void replaceContentWithLoginForm(String param0, byte param1, String param2) {
        try {
          if (GamePacketAndLoginState.field_a != null) {
            GamePacketAndLoginState.field_a.closeDialog(20252);
          }
          LevelView.field_y = new LoginPanel(param0, param2, false, true, true);
          int var3_int = -95 / ((param1 + 25) / 60);
          GameApplet.field_g.replaceContent(LevelView.field_y, -120);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "oc.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static AccountServiceResult createAccountSuccessResult(boolean param0, int param1) {
        AccountServiceResult var2 = null;
        AccountServiceResult var2Lifetime1;
        if (param1 == -21017) {
          var2 = new AccountServiceResult(true);
          var2.field_f = param0 ? true : false;
          return var2;
        }
        PackedTrackCellDirection.clearStaticReferences((byte) -68);
        var2Lifetime1 = new AccountServiceResult(true);
        var2Lifetime1.field_f = param0 ? true : false;
        return var2Lifetime1;
    }

    PackedTrackCellDirection(int param0) {
        this.field_l = param0;
    }

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        if (param0 != -63) {
          field_k = (String) null;
          field_j = null;
          field_m = null;
          return;
        }
        field_j = null;
        field_m = null;
    }

    static {
        field_j = new EmailValidationResult();
        field_m = new GameServiceMode();
        field_k = "We closed the connection because the game was left unattended for 20 minutes. Please feel free to reconnect immediately if you are there.";
    }
}
