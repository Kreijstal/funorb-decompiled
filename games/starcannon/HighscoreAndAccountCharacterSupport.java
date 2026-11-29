/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreAndAccountCharacterSupport {
    static int[] field_a;

    final static void submitHighscoreForRun(int param0, int param1) {
        if (param1 != 23820) {
          return;
        }
        if (2 >= param0) {
          NameSuggestionsPanel.field_C = 0;
          return;
        }
        if (PowerupDescriptionsAndTypes.field_a) {
          NameSuggestionsPanel.field_C = 0;
          return;
        }
        if (!MouseInput.isOfflineMode(80)) {
          NameSuggestionsPanel.field_C = param0;
          StartupAndTriangleRenderingSupport.field_f = NetworkArchiveRequest.createAndQueueHighscoreSubmission(1, ScoreAndInputEventState.field_d, MenuScreen.field_d, (BitPacketBuffer.field_k << 2) + WhirlpoolHasher.field_l, new int[]{param0}, param1 - 23899, DialogFrameAndLogoTiming.field_e, 65534, 3);
          return;
        }
        NameSuggestionsPanel.field_C = 0;
    }

    final static boolean isAccountNameCharacter(byte param0, char param1) {
        if (Character.isISOControl(param1)) {
          return false;
        }
        if (AccountMenuAndOfferState.isAsciiLetterOrDigit(9476, param1)) {
          return true;
        }
        if (param0 != -121) {
          field_a = (int[]) null;
          if (param1 == 45) {
            return true;
          }
          if (param1 == 160) {
            return true;
          }
          if (32 == param1) {
            return true;
          }
          if (95 != param1) {
            return false;
          }
          return true;
        }
        if (param1 == 45) {
          return true;
        }
        if (param1 == 160) {
          return true;
        }
        if (32 == param1) {
          return true;
        }
        if (95 != param1) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 30334) {
          field_a = (int[]) null;
        }
    }

    static {
        field_a = new int[]{0, 39, 75, 103, 121, 128, 121, 103, 75, 39, 0, -39, -75, -103, -121, -128, -121, -103, -75, -39};
    }
}
