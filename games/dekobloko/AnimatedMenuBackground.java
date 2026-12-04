/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AnimatedMenuBackground {
    static SceneWidget sceneWidgetState0076;
    static String stringState0334;
    static java.awt.Image imageState0002;

    public static void clearStaticReferences(int integerArgument1) {
        int integerLocal1 = 67 % ((integerArgument1 + 1) / 55);
        stringState0334 = null;
        imageState0002 = null;
        sceneWidgetState0076 = null;
    }

    final static void drawAnimatedMenuBackground(int integerArgument1, int integerArgument2, int integerArgument3, boolean booleanArgument4) {
        PlayerMenuAndTooltipSupport.drawAnimatedMenuGradient(integerArgument2, -67, integerArgument3, integerArgument1);
        EmailLoginCredentials.drawFadedMenuBackdropSprite(integerArgument3, -299374302, integerArgument1, integerArgument2);
        MenuEffectsAndRankingRequests.drawMenuRadialParticles(integerArgument2, integerArgument1, booleanArgument4, integerArgument3);
        if (ComponentContainer.renderingSupport007State0006 != null) {
          StartupArchiveLoadStep.drawAccountProgressRibbon(true);
        }
    }

    static {
        stringState0334 = "Invite <%0> to this game";
    }
}
