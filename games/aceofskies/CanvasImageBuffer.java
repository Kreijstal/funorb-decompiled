/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CanvasImageBuffer extends IntrusiveNode {
    int[] field_e;
    static String[] classicWaveMessages;
    int field_h;
    int field_g;

    final static AccountServiceResult pollAccountCreationResult(int param0) {
        if (DiskCacheWorker.field_h == FullscreenUnavailableAndAccountState.field_k) {
          throw new IllegalStateException();
        }
        int var1 = 35 % ((23 - param0) / 61);
        if (LogoIntroAndResourceState.field_j == FullscreenUnavailableAndAccountState.field_k) {
          FullscreenUnavailableAndAccountState.field_k = DiskCacheWorker.field_h;
          return AccountResultAndClientResetState.field_c;
        }
        return null;
    }

    abstract void drawCanvasImageRegion(int param0, int param1, int param2, int param3, int param4, java.awt.Graphics param5, int param6, int param7);

    abstract void initializeCanvasImage(int param0, int param1, java.awt.Canvas param2, int param3);

    public static void clearStaticReferences(int param0) {
        if (param0 != 6259) {
          classicWaveMessages = (String[]) null;
          classicWaveMessages = null;
          return;
        }
        classicWaveMessages = null;
    }

    CanvasImageBuffer() {
    }

    static {
        classicWaveMessages = new String[]{"We'll give these rotters what for!", "Nothing you can't deal with, eh?", "Look out - they've sent in one of their hot shots!", "You've made them angry now!", "That's the biggest plane I've ever seen!", "Look sharp - they've sent in some more crack shots.", "They really are going all out...", "I'm sure they'll run out of steam soon...", "My word, that's the fastest plane I've ever seen!", "Looks like they have more of those gunships.", "There's another of those new planes!", "They've got extra munitions from somewhere!", "Looks like they've been busy in the factories.", "There's something squiffy on the radar...", "Look sharp, the big boys are here!", "There's that radar glitch again.", "Something strange is happening on the radar...", "What's going on out there? ", "By crikey they're fast!", "They're sending in the big guns now!", "WHAT IN THE BLUE BLAZES IS THAT?"};
    }
}
