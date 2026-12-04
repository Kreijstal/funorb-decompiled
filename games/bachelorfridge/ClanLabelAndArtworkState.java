/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClanLabelAndArtworkState {
    static Sprite field_a;
    static int field_b;
    static String field_c;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 >= -4) {
          ClanLabelAndArtworkState.clearStaticReferences((byte) 37);
          field_a = null;
          return;
        }
        field_a = null;
    }

    static int bitwiseXor(int param0, int param1) {
        return param0 ^ param1;
    }

    final static boolean hasActiveLoginSocket(byte param0) {
        if (param0 != 99) {
          field_c = (String) null;
          if (null == GameSocketState.field_b) {
            return false;
          }
          if (ColorRowCache.field_a.hasSentLoginPacket(23716)) {
            return true;
          }
          return false;
        }
        if (null == GameSocketState.field_b) {
          return false;
        }
        if (ColorRowCache.field_a.hasSentLoginPacket(23716)) {
          return true;
        }
        return false;
    }

    final static boolean isCreatureCatalogFlagEnabled(int param0, int param1) {
        String var2 = null;
        String var2Lifetime1;
        if (param0 != 28427) {
          ClanLabelAndArtworkState.clearStaticReferences((byte) -113);
          var2 = TextInputWidget.field_E[param1][17];
          var2 = var2.trim();
          var2 = var2.toLowerCase();
          if (!var2.equals("yes")) {
            return false;
          }
          return true;
        }
        var2Lifetime1 = TextInputWidget.field_E[param1][17];
        var2Lifetime1 = var2Lifetime1.trim();
        var2Lifetime1 = var2Lifetime1.toLowerCase();
        if (!var2Lifetime1.equals("yes")) {
          return false;
        }
        return true;
    }

    static {
        field_b = 0;
        field_c = "RuneScape clan";
    }
}
