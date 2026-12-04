/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginRetryGate extends LobbySpectateAndArchiveState {
    static UiComponent field_l;
    static UiComponent field_m;

    public static void releaseStatics(int param0) {
        field_l = null;
        if (param0 > -88) {
          field_l = (UiComponent) null;
          field_m = null;
          return;
        }
        field_m = null;
    }

    final static boolean isLoginRetryDeferred(int param0) {
        if (param0 <= 44) {
          LoginRetryGate.isLoginRetryDeferred(-66);
          if (20 > SuperSpeedAllEvent.field_r) {
            return true;
          }
          if (!CubicBezierCurve.canAccessAccountMenu((byte) 110)) {
            return true;
          }
          if (ChargeAttackAnimation.field_o <= 0) {
            return false;
          }
          if (!FullHealAnimation.canEnterReconnectFlow(37)) {
            return true;
          }
          return false;
        }
        if (20 > SuperSpeedAllEvent.field_r) {
          return true;
        }
        if (!CubicBezierCurve.canAccessAccountMenu((byte) 110)) {
          return true;
        }
        if (ChargeAttackAnimation.field_o <= 0) {
          return false;
        }
        if (!FullHealAnimation.canEnterReconnectFlow(37)) {
          return true;
        }
        return false;
    }

    static {
    }
}
