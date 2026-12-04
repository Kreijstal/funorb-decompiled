/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyPreviewResources {
    static String field_a;
    static PacketBuffer field_b;
    static Sprite[][] field_d;
    static int[] field_c;

    final static boolean isTwoPlayerRoom(int param0, int param1) {
        if (param0 == -3) {
          return param1 == 2 ? true : false;
        }
        field_a = (String) null;
        return param1 == 2 ? true : false;
    }

    final static void selectLevelHintText(int param0, byte param1) {
        ArchiveRequest.field_A = PendingConnectionRequest.field_u[param0];
        if (param1 != -84) {
          LobbyPreviewResources.resetLoginDialogSelection((byte) 115);
        }
    }

    final static void resetLoginDialogSelection(byte param0) {
        ArchiveNetworkClient.field_e = false;
        PacketBuffer.field_t = false;
        DialogMessagePane.setPendingAccountAction(-14, -1);
        if (param0 != -32) {
          return;
        }
        ContactNamePrompt.field_Hb = ScrollableListLayout.field_a;
        ArrayWidgetContainer.field_F = ScrollableListLayout.field_a;
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = (Sprite[][]) null;
        field_c = null;
        if (!param0) {
          field_a = null;
          field_b = null;
          return;
        }
        field_c = (int[]) null;
        field_a = null;
        field_b = null;
    }

    static {
        field_a = "Withdraw invitation to <%0> to join this game";
    }
}
