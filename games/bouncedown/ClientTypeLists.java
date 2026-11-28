/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientTypeLists {
    static String field_a;
    static RgbSprite field_b;
    static int field_c;

    final static LoginMethodPreference[] listLoginMethodPreferences(int param0) {
        if (param0 == 27579) {
          return new LoginMethodPreference[]{EmailFormatValidator.field_k, LeaderboardPlayerRecord.field_g, DualLinkNode.field_k};
        }
        return (LoginMethodPreference[]) null;
    }

    final static QuickChatCommandType[] listQuickChatCommandTypes(boolean param0) {
        if (param0) {
          return new QuickChatCommandType[]{LoginFlowState.field_c, NameCheckRequest.field_c, SocialListEntry.field_pb, BouncedownMenu.field_f, TextLineMetrics.field_e, LogoMesh.field_M, UsernameLoginCredentials.field_d, DialogTransitionSupport.field_c, LobbyReconnectController.field_e, LoginFlowState.field_b, AgeValidator.field_j, PasswordValidator.field_p, SecondaryNodeDeque.field_b, DialWidget.field_C};
        }
        ClientTypeLists.listQuickChatCommandTypes(true);
        return new QuickChatCommandType[]{LoginFlowState.field_c, NameCheckRequest.field_c, SocialListEntry.field_pb, BouncedownMenu.field_f, TextLineMetrics.field_e, LogoMesh.field_M, UsernameLoginCredentials.field_d, DialogTransitionSupport.field_c, LobbyReconnectController.field_e, LoginFlowState.field_b, AgeValidator.field_j, PasswordValidator.field_p, SecondaryNodeDeque.field_b, DialWidget.field_C};
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= -69) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    static int bitwiseOr(int param0, int param1) {
        return param0 | param1;
    }

    static {
        field_a = "Create your own free Jagex account";
        field_c = 0;
    }
}
