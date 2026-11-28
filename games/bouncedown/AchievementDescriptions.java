/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementDescriptions {
    static int field_b;
    static String[] field_a;

    final static String getLoginNameForAccountFlow(int param0) {
        if (param0 > -97) {
          return (String) null;
        }
        if (MultiplayerLeaderboardRequest.field_g == DialWidget.field_B) {
          return RegistrationAgreementPane.field_z;
        }
        if (!ViewportSizingController.field_k.isComplete(1000)) {
          return ViewportSizingController.field_k.getName((byte) -53);
        }
        if (RichTextWidget.field_F == MultiplayerLeaderboardRequest.field_g) {
          return ViewportSizingController.field_k.getName((byte) -116);
        }
        return ArchiveLoadProgress.field_b;
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 25) {
          field_a = (String[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = new String[]{"Gain 1000 points in challenge mode", "Gain 2500 points in challenge mode", "Gain 4000 points in challenge mode", "Hit five bouncy platforms in a row in challenge mode", "Hit five disappearing platforms in a row in challenge mode", "Gain 1000 points while enlarged in challenge mode", "Gain 1000 points while shrunk in challenge mode", "Gain 1000 points while spiky in challenge mode", "Achieve all of Splassive, Spliny and Splikey Splat in challenge mode", "Gain 5000 points in one player mode during halloween"};
    }
}
