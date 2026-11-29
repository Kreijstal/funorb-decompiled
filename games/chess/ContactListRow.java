/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContactListRow extends LobbyWidget {
    String field_Ob;
    LobbyWidget field_Eb;
    static long field_Pb;
    LobbyWidget field_Mb;
    String field_Fb;
    String field_Kb;
    static IntrusiveDeque field_Nb;
    String field_Lb;
    int field_Ib;
    LobbyWidget field_Jb;
    static String field_Qb;
    static int[] field_Hb;
    static int[] field_Gb;

    final static boolean isPointInsideRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param5 != 2) {
          field_Gb = (int[]) null;
          if (param6 < param1) {
            return false;
          }
          if (param6 >= param1 + param2) {
            return false;
          }
          if (param0 > param3) {
            return false;
          }
          if (param0 + param4 > param3) {
            return true;
          }
          return false;
        }
        if (param6 < param1) {
          return false;
        }
        if (param6 >= param1 + param2) {
          return false;
        }
        if (param0 > param3) {
          return false;
        }
        if (param0 + param4 > param3) {
          return true;
        }
        return false;
    }

    final static boolean isContactNamePromptOpen(int param0) {
        if (param0 <= -50) {
          return null != ContactRosterAndTextSupport.field_a ? true : false;
        }
        ContactListRow.isContactNamePromptOpen(-78);
        return null != ContactRosterAndTextSupport.field_a ? true : false;
    }

    ContactListRow() {
        super(0L, (LobbyWidget) null);
    }

    final static int pollAccountDialogAction(byte param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_14_0 = 0;
        int stackIn_17_0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = Chess.field_G;
        try {
          LobbyOverlayState.field_e.processPointerInput(-120, IndexedSpriteState.field_d, AwtRasterBuffer.field_h, true);
          LobbyOverlayState.field_e.advanceDialogs((byte) 70);
          while (MusicPatch.pollInputKeyEvent(param0 ^ -19010)) {
            LobbyOverlayState.field_e.processKeyInput(LobbyTabbedPanel.field_Ib, 57, AccountRequestText.field_a);
          }
          if (AccountOverlayLayout.field_a != -1) {
            var1_int = AccountOverlayLayout.field_a;
            ChessBoardState.setAccountDialogAction(false, -1);
            stackIn_7_0 = var1_int;
            return stackIn_7_0;
          }
          if (LobbyContextMenu.field_Nb) {
            stackIn_10_0 = 3;
            return stackIn_10_0;
          }
          if (MidiPcmStream.field_A == LobbyWidget.field_ub) {
            stackIn_14_0 = 1;
            return stackIn_14_0;
          }
          if (!LobbyMenuAndLeaderboardState.field_c.isNameCheckComplete((byte) 125)) {
            stackIn_17_0 = 1;
            return stackIn_17_0;
          }
          if (param0 != -76) {
            field_Nb = (IntrusiveDeque) null;
          }
          if (DelegatingCanvas.field_a != LobbyWidget.field_ub) {
            return -1;
          }
          stackIn_23_0 = 2;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "ve.B(" + param0 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_Qb = null;
        field_Gb = null;
        int var1 = -2 % ((param0 - 29) / 63);
        field_Nb = null;
        field_Hb = null;
    }

    static {
        field_Nb = new IntrusiveDeque();
        field_Gb = new int[8192];
        field_Qb = "Waiting for models";
        field_Hb = new int[16384];
    }
}
