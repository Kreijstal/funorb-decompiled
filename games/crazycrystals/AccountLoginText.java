/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountLoginText {
    static QuickChatParameterType field_a;
    static int[] field_b;
    static String field_c;

    final static void advanceStartupLogoFrame(byte param0) {
        if (0 - AccountCreationAndBoardSupport.field_a == ClientTextEncoding.field_c) {
          if (param0 == -82) {
            ClientTextEncoding.field_c = ClientTextEncoding.field_c + 1;
            return;
          }
          return;
        }
        if (250 - AccountCreationAndBoardSupport.field_a != ClientTextEncoding.field_c) {
          if (param0 == -82) {
            ClientTextEncoding.field_c = ClientTextEncoding.field_c + 1;
            return;
          }
          return;
        }
        if (param0 == -82) {
          ClientTextEncoding.field_c = ClientTextEncoding.field_c + 1;
          return;
        }
    }

    final static String getLoginTextForAccountFlow(byte param0) {
        if (param0 != -29) {
          AccountLoginText.getLoginTextForAccountFlow((byte) 15);
          if (AccountCreationAndBoardSupport.field_c == ResultScenePhase.field_b) {
            return SparkBurstTileOverlay.field_x;
          }
          if (ResultScenePhase.field_b == AccountNameCheckStatus.field_b) {
            return NameCheckAndPixelEffects.field_h;
          }
          if (!RadialSelectorRenderer.field_e.isComplete(-82)) {
            return NameCheckAndPixelEffects.field_h;
          }
          return DialogMessagePane.field_G;
        }
        if (AccountCreationAndBoardSupport.field_c == ResultScenePhase.field_b) {
          return SparkBurstTileOverlay.field_x;
        }
        if (ResultScenePhase.field_b == AccountNameCheckStatus.field_b) {
          return NameCheckAndPixelEffects.field_h;
        }
        if (!RadialSelectorRenderer.field_e.isComplete(-82)) {
          return NameCheckAndPixelEffects.field_h;
        }
        return DialogMessagePane.field_G;
    }

    final static String getPrefilledLoginName(byte param0) {
        int var2 = -3 / ((param0 - 52) / 52);
        String var1 = "";
        if (null != GameConnectionStage.field_b) {
          var1 = GameConnectionStage.field_b.getAccountIdentifier(-1);
        }
        if (0 == var1.length()) {
          var1 = IsaacRandom.getLoggedInDisplayName((byte) 89);
        }
        if (var1.length() == 0) {
          var1 = StandardContentDialog.field_eb;
        }
        return var1;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 8877) {
          field_a = (QuickChatParameterType) null;
          field_b = null;
          field_c = null;
          return;
        }
        field_b = null;
        field_c = null;
    }

    static {
        field_b = new int[8192];
        field_a = new QuickChatParameterType(12, 0, 1, 0);
        field_c = "Names can only contain letters, numbers, spaces and underscores";
    }
}
