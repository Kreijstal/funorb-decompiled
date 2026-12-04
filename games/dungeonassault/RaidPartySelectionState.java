/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidPartySelectionState {
    static RgbSprite field_d;
    static boolean[] field_c;
    static String field_a;
    static String[] field_e;
    static String field_b;

    final static QuickChatParameterType findQuickChatParameterType(int param0, int param1) {
        int var3 = 0;
        QuickChatParameterType[] var2;
        int var4;
        QuickChatParameterType[] var5;
        var4 = DungeonAssault.field_K;
        if (param0 <= 75) {
          RaidPartySelectionState.getMenuChoiceWidth(12, 55, 102);
        }
        var5 = QuickChatParameterType.listQuickChatParameterTypes(65280);
        var2 = var5;
        for (var3 = 0; var3 < var5.length; var3++) {
          if (param1 == var5[var3].field_b) {
            return var5[var3];
          }
        }
        return null;
    }

    final static ResourceArchive openStartupResourceArchive(boolean param0, boolean param1, int param2, byte param3, int param4) {
        if (param3 != -31) {
          field_e = (String[]) null;
        }
        return CachedResourceArchiveFactory.createCachedResourceArchive(param0, param4, param1, param2, 27847, false);
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          RaidPartySelectionState.getMenuChoiceWidth(-11, -87, -69);
        }
        field_a = null;
        field_e = null;
        field_c = null;
        field_d = null;
        field_b = null;
    }

    final static int getMenuChoiceWidth(int param0, int param1, int param2) {
        int var3 = TextLineMetrics.field_f[param2][param0];
        if (param1 != 380) {
          RaidPartySelectionState.openStartupResourceArchive(false, false, 41, (byte) -8, 52);
        }
        if (SocialListConnectionState.isSpecialMenuOption(param1 ^ 280, var3)) {
          return 380;
        }
        return TextLineMetrics.field_j[param2];
    }

    static {
        field_a = "Creating your account";
        field_b = "This password contains your Player Name, and would be easy to guess";
        field_e = new String[]{null, "This is the <%highlight>Dragons of Renown</col> table. It shows a list of all the players in the realm of Dungaria, sorted by their Renown. You can choose to start a raid against any of these players.<br><br><%command>Scroll through the list and examine your potential targets.</col>"};
    }
}
