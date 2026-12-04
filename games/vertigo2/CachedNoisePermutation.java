/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CachedNoisePermutation extends DualLinkNode {
    static int field_x;
    static String field_u;
    byte[] field_t;
    static String[] field_w;
    static String field_v;

    final static void configureLoginEndpoint(String param0, boolean param1, boolean param2, String param3) {
        try {
          ArchiveIndex.field_u = param3;
          SecondaryNodeHashTable.field_e = param0;
          SecondaryNodeHashTable.showLoginProgressDialog(31820, param1, LobbyAndLoginResources.field_a);
          if (!param2) {
            CachedNoisePermutation.clearLoginAndPlayTimeResources(-35);
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "km.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearLoginAndPlayTimeResources(int param0) {
        field_w = null;
        field_u = null;
        if (param0 < 7) {
          CachedNoisePermutation.layoutSlidingLobbyPanels(119);
          field_v = null;
          return;
        }
        field_v = null;
    }

    CachedNoisePermutation(byte[] param0) {
        try {
          this.field_t = param0;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "km.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void layoutSlidingLobbyPanels(int param0) {
        int var1 = (DraggableWidgetContainer.field_G - 640) / 2;
        int var2 = GameOptionUnlockResources.field_b * GameOptionUnlockResources.field_b;
        int var3 = var2 - ArchiveRequest.field_y * ArchiveRequest.field_y;
        LobbyLayoutAndPacketState.field_h.setBoundsAndResetScroll(param0 - 100, 199, SoftwareRasterizer.field_j - 214, 90, -(var3 * 199 / var2) + var1);
        QuickChatCategoryDefinition.field_A.setBoundsAndResetScroll(80, 438, -124 + SoftwareRasterizer.field_j, 0, 438 * var3 / var2 + (var1 + param0));
    }

    static {
        field_x = 500;
        field_u = "Play time:";
        field_w = new String[]{"&***", "none", "can", "pole", "explain", "goblin", "oak", "jungle", "ensure", "pond", "shine", "groom", "dolphin", "sud", "nile", "softy", "stoop", "helmet", "tom", "bolter", "cloudy", "bap", "buzz", "napkin", "wave", "qed", "style", "judo", "tummy", "fable", "zebra", "vote", "harpy", "puma", "haze", "ginger", "squelch", "threat", "hunting", "sid", "clan", "misty", "ribbon", "daisy", "crown", "candy", "timber", "group", "grail", "burnt", "untidy"};
        field_v = "You need to choose a name before you can log in. This is the name that will be displayed to other players.";
    }
}
