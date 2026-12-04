/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class AnimatedSpriteParticle extends BattleParticle {
    int field_s;
    static boolean field_r;
    static PalettedBitmapFont field_t;
    static int field_u;

    AnimatedSpriteParticle() {
        super(-DiveBomberAnimation.nextIntBelowBound(256, ParticleRandomAndLobbyLayoutState.field_a, -2147483648), 0, 0);
        this.setOpacityAndFadeRate(88, 128, -2);
        this.setVelocity(0, DiveBomberAnimation.nextIntBelowBound(64, ParticleRandomAndLobbyLayoutState.field_a, -2147483648) - 32, 0, -32 + DiveBomberAnimation.nextIntBelowBound(64, ParticleRandomAndLobbyLayoutState.field_a, -2147483648));
        this.setVerticalAcceleration(73, -2);
        this.field_s = DiveBomberAnimation.nextIntBelowBound(3, ParticleRandomAndLobbyLayoutState.field_a, -2147483648);
    }

    public static void resetStaticState(int param0) {
        field_t = null;
        if (param0 != 5910) {
          field_u = 59;
        }
    }

    static {
        field_r = false;
        field_u = 256;
    }
}
