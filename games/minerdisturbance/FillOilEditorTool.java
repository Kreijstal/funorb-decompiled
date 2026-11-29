/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FillOilEditorTool implements MineEditorAction {
    static String field_e;
    static EmailValidationError field_f;
    static Sprite field_c;
    static String[][] field_b;
    static String[] field_h;
    static int field_g;
    static Sprite[] field_a;
    static String field_d;
    static String[] field_i;

    public final String getEditorActionLabel(byte param0) {
        int var2 = -60 / ((param0 + 33) / 62);
        return "Fill Cell Oil";
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_f = null;
        field_b = (String[][]) null;
        if (param0 == 3) {
          field_i = null;
          field_d = null;
          field_e = null;
          field_h = null;
          return;
        }
        field_i = (String[]) null;
        field_i = null;
        field_d = null;
        field_e = null;
        field_h = null;
    }

    final static void prepareGameDialogsForSessionTransition(int param0) {
        if (param0 > -113) {
          FillOilEditorTool.prepareGameDialogsForSessionTransition(-8);
          SessionTransitionSupport.prepareDialogsForSessionTransition(-9);
          return;
        }
        SessionTransitionSupport.prepareDialogsForSessionTransition(-9);
    }

    public final void activateEditorAction(boolean param0) {
        if (param0) {
          field_d = (String) null;
          AccountTextSupport.field_e = 3;
          PlaceGoldOreEditorTool.field_a = 3;
          return;
        }
        AccountTextSupport.field_e = 3;
        PlaceGoldOreEditorTool.field_a = 3;
    }

    final static void createMembershipExpansionPanel(int param0, IndexedSprite[] param1) {
        try {
          ExpansionPanelState.field_a = new MembershipExpansionPanel(GzipDecompressor.field_b, HighscoreRequest.field_o, param1, new String[]{HighscoreSubmissionQueue.field_b, MineAchievementDescriptions.field_d, IndexedSpriteState.field_c, DefaultTextWidgetRenderer.field_g, SoundEffectPlayback.field_r, MusicPatch.field_u, SpriteAndAccountValidationState.field_b});
          if (param0 != 3) {
            field_i = (String[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "vh.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = "Creating your account";
        field_b = new String[][]{null, new String[]{"Oil: The black stuff's oil. Watch out! It's harder to swim through than water, and burns if exposed to flame."}};
        field_h = new String[]{"The torch lights up dark areas in the volcano and can let you see through to hidden areas. It doesn't work well underwater, though.", "Illuminate the Super Volcano and peer through to hidden areas. It doesn't work well underwater, though."};
        field_f = new EmailValidationError();
        field_d = "Names cannot start or end with space or underscore";
    }
}
