/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginCipherSeedState {
    static int[] field_a;

    final static void applyScaledAudioVolume(byte param0) {
        SoundLoadingAndRankingState.setMusicPlaybackVolume((byte) 98, MenuPainterAndWeaponResources.field_l * RadialSelectorWidget.field_K >> 8);
        if (param0 >= -114) {
          LoginCipherSeedState.applyScaledAudioVolume((byte) 111);
        }
    }

    public static void clearLoginCipherSeedReference(int param0) {
        field_a = null;
        if (param0 != 4) {
          LoginCipherSeedState.applyScaledAudioVolume((byte) -107);
        }
    }

    static {
        field_a = new int[4];
    }
}
