/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NativeResourceNodeBase extends DualLinkNode {
    static String field_o;
    static int field_n;

    public static void clearNativeResourceNodeSharedText(int param0) {
        field_o = null;
        if (param0 != 27354) {
          NativeResourceNodeBase.decreaseSoundEffectsVolume(-50);
        }
    }

    protected NativeResourceNodeBase() {
    }

    final static void decreaseSoundEffectsVolume(int param0) {
        if (param0 != -14598) {
          return;
        }
        if (32 >= ScorchSpriteDataState.field_a) {
          FixedFunctionOpenGlTexture.setSoundEffectVolume(0, (byte) 28);
          return;
        }
        int var1 = ScorchSpriteDataState.field_a % 32;
        if (var1 == 0) {
          var1 = 32;
        }
        FixedFunctionOpenGlTexture.setSoundEffectVolume(-var1 + ScorchSpriteDataState.field_a, (byte) -127);
    }

    static {
        field_o = "Suggested names: ";
    }
}
