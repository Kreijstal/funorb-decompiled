/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoadingScreenState {
    static int field_a;
    static int[] field_b;
    static int field_d;
    static String field_e;
    static int field_c;
    static String field_f;

    final static void drawLoadingFrameToCanvas(int param0, java.awt.Canvas param1) {
        try {
          if (11 == HighScoreSubmission.field_s) {
            KeyRevealStep.handleLoginLoadingFrame((byte) 95);
          }
          StartupRasterAndLoginSupport.drawStartupProgressDialog(WallTile.field_p, AnimatedScoreTallyPhase.field_i, (byte) -41, BallTallyStep.field_f);
          EmailLoginCredentials.drawRasterToCanvas(param1, param0, 0, 4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "to.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 >= -51) {
          return;
        }
        field_f = null;
        field_e = null;
    }

    static {
        field_a = 0;
        field_b = new int[128];
        field_e = "Username: ";
    }
}
