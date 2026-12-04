/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FirstDecodedSpriteFactory {
    final static Sprite buildFirstDecodedColorSprite(byte param0) {
        int var5 = BachelorFridge.field_y;
        int var1 = ArrayWidgetContainer.field_A[0] * InsanoSauceSpecial.field_s[0];
        byte[] var6 = BananarangAnimation.field_P[0];
        byte[] var2 = var6;
        int[] var3 = new int[var1];
        int var4_int = 0;
        if (param0 != 98) {
          return (Sprite) null;
        }
        while (var1 > var4_int) {
          var3[var4_int] = LoginIdentifierType.field_f[MissileLaunchTileReveal.bitwiseAnd(255, (int) var6[var4_int])];
          var4_int++;
        }
        Sprite var4 = new Sprite(LobbyRosterPanel.field_Bb, MassPoisonEvent.field_r, MartyrDefeatAnimation.field_j[0], AirstrikeAnimation.field_D[0], ArrayWidgetContainer.field_A[0], InsanoSauceSpecial.field_s[0], var3);
        CreaturePartAnimationReference.releaseStatics(-18073);
        return var4;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
    }
}
