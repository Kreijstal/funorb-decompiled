/*
 * Decompiled by CFR-JS 0.4.0.
 */
class LobbyAndChatMessages {
    static String field_b;
    static String field_d;
    static String field_c;
    static IntrusiveDeque field_h;
    static String field_e;
    static String field_i;
    static String field_g;
    static String field_a;
    static String field_f;

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        field_d = null;
        field_b = null;
        field_g = null;
        if (param0 > 84) {
          field_i = null;
          field_e = null;
          field_h = null;
          field_f = null;
          return;
        }
    }

    final static void drawNamedGameOverlayStrips(boolean param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          var1_int = 55;
          var2 = 0;
          if (!param0) {
            LobbyAndChatMessages.clearStaticReferences(38);
          }
          while (ArchiveRequest.field_A.length > var2) {
            var3 = ArchiveNetworkClient.field_c.stringWidth(ArchiveRequest.field_A[var2]);
            FullscreenFocusCanvas.drawTiledHeaderStrip(false, -var3 + 620, var3, var1_int);
            ArchiveNetworkClient.field_c.drawString(ArchiveRequest.field_A[var2], -var3 + 620, -2 + var1_int + (ArchiveNetworkClient.field_c.field_D + 30) / 2, 16777215, -1);
            var1_int += 50;
            var2++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "mo.G(" + param0 + ')');
        }
    }

    static {
        field_d = "Hide private chat and appear offline to friends";
        field_e = "Join";
        field_c = "<%0> wants to draw.";
        field_b = "Fullscreen";
        field_i = "Show lobby chat from my friends";
        field_g = "Searching for opponents";
        field_h = new IntrusiveDeque();
        field_a = "Names cannot contain consecutive spaces";
        field_f = "Total Time <%0>";
    }
}
