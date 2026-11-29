/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    int field_C;
    int field_y;
    int field_p;
    PcmSample field_H;
    int field_o;
    int field_v;
    static String field_I;
    int field_t;
    int field_n;
    static ChessBoardRenderer field_w;
    int field_F;
    int field_k;
    static GameConnectionStage field_m;
    int field_D;
    int field_J;
    static int field_r;
    int field_B;
    int field_E;
    PcmSampleStream field_j;
    int field_x;
    int field_z;
    static String field_l;
    static int field_u;
    int field_s;
    int field_A;
    MusicPatch field_q;
    MusicPatchEnvelope field_K;
    static String field_G;

    final void releaseReferences(byte param0) {
        if (param0 >= 59) {
          this.field_H = null;
          this.field_j = null;
          this.field_q = null;
          this.field_K = null;
          return;
        }
        field_l = (String) null;
        this.field_H = null;
        this.field_j = null;
        this.field_q = null;
        this.field_K = null;
    }

    final static int getClientTicksPerSecond(int param0) {
        if (param0 == -31137) {
          return (int)(1000000000L / DropTargetWidgetContainer.field_U);
        }
        String var2 = (String) null;
        MusicPatchNode.matchesLocalDisplayName((byte) 82, (String) null);
        return (int)(1000000000L / DropTargetWidgetContainer.field_U);
    }

    final static boolean matchesLocalDisplayName(byte param0, String param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_4_0 = false;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 13) {
            return false;
          }
          var3 = (CharSequence) ((Object) param1);
          stackIn_4_0 = NetworkArchiveRequest.field_A.equals(DualLinkDeque.normalizeDisplayName(var3, param0 - 15));
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("qd.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static int getContextMenuContentWidth(boolean param0) {
        if (param0) {
          field_I = (String) null;
          return DelayedGamePacket.field_o - LobbyOutputAndQuickChatSupport.field_g;
        }
        return DelayedGamePacket.field_o - LobbyOutputAndQuickChatSupport.field_g;
    }

    public static void clearMusicNodeAndMenuReferences(int param0) {
        field_m = null;
        if (param0 == 27265) {
          field_I = null;
          field_G = null;
          field_l = null;
          field_w = null;
          return;
        }
        MusicPatchNode.getContextMenuContentWidth(true);
        field_I = null;
        field_G = null;
        field_l = null;
        field_w = null;
    }

    final static void showAccountProgressDialog(int param0, String param1, boolean param2) {
        StartupProgressSupport.field_e = param2;
        if (param0 != -1845) {
          return;
        }
        try {
          LobbyContextMenu.field_Nb = true;
          ArchiveProvider.field_d = new ProgressMessageDialog(LobbyOverlayState.field_e, GameConnectionStage.field_a, param1, SecondaryNodeHashTable.field_g, StartupProgressSupport.field_e);
          LobbyOverlayState.field_e.showDialog(ArchiveProvider.field_d, (byte) -27);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "qd.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    MusicPatchNode() {
    }

    static {
        field_w = null;
        field_I = "Play the game without logging in just yet";
        field_l = "You must play 1 more rated game before playing with the current options.";
        field_G = "Please wait while we search.<br>Games usually start within a minute, provided the server is busy enough.<br><br>The longer you are forced to wait, the earlier in the list of players you are likely to appear.<br><br>If the game doesn't start, click 'Cancel' and then try choosing 'Don't mind' for more options or switching to a busier lobby.";
        field_m = new GameConnectionStage();
    }
}
