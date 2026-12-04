/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StatisticsBoundsAndArchiveErrors {
    static int field_a;

    final static String getAccountCredentialIdentifier(boolean param0) {
        if (!param0) {
          field_a = 2;
          if (StopFloodEffect.field_j == FridgeScreen.field_p) {
            return FullscreenStatusDialog.field_V;
          }
          if (StopFloodEffect.field_j == ReportAbusePanel.field_G) {
            return BagpipeAnimation.field_w;
          }
          if (DirectionalCreatureParticleSweep.field_m.hasValidationResponse(!param0 ? true : false)) {
            return IncomingSpecial.field_p;
          }
          return BagpipeAnimation.field_w;
        }
        if (StopFloodEffect.field_j == FridgeScreen.field_p) {
          return FullscreenStatusDialog.field_V;
        }
        if (StopFloodEffect.field_j == ReportAbusePanel.field_G) {
          return BagpipeAnimation.field_w;
        }
        if (DirectionalCreatureParticleSweep.field_m.hasValidationResponse(!param0 ? true : false)) {
          return IncomingSpecial.field_p;
        }
        return BagpipeAnimation.field_w;
    }

    final static void resetArchiveConnectionErrors(boolean param0) {
        HomingMissileAnimation.field_G.field_e = 0;
        HomingMissileAnimation.field_G.field_k = 0;
        if (param0) {
          StatisticsBoundsAndArchiveErrors.checkArchiveServiceSetupGuard(-59, 44);
        }
    }

    final static void checkArchiveServiceSetupGuard(int param0, int param1) {
        if (param0 != 0) {
          field_a = -53;
        }
    }

    static {
    }
}
