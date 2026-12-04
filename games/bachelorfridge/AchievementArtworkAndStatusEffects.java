/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementArtworkAndStatusEffects {
    static Sprite[] field_b;
    static Sprite[] field_a;

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 != 16) {
          AchievementArtworkAndStatusEffects.clearStaticReferences((byte) 115);
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void registerStatusEffectDefinitions(int param0) {
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 0);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 1);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 2);
        SpriteState.registerStatusEffectDefinition(0, (byte) -127, 3);
        SpriteState.registerStatusEffectDefinition(21, (byte) -126, 4);
        SpriteState.registerStatusEffectDefinition(20, (byte) -127, 5);
        SpriteState.registerStatusEffectDefinition(22, (byte) -128, 6);
        SpriteState.registerStatusEffectDefinition(23, (byte) -127, 7);
        SpriteState.registerStatusEffectDefinition(param0, (byte) -127, 8);
        SpriteState.registerStatusEffectDefinition(13, (byte) -127, 9);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 10);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 11);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -126, 12);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 13);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 14);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 15);
        SpriteState.registerStatusEffectDefinition(21, (byte) -127, 16);
        SpriteState.registerStatusEffectDefinition(20, (byte) -126, 17);
        SpriteState.registerStatusEffectDefinition(22, (byte) -126, 18);
        SpriteState.registerStatusEffectDefinition(23, (byte) -128, 19);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 20);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -126, 21);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 22);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -126, 23);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 24);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 25);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 26);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -126, 27);
        SpriteState.registerStatusEffectDefinition(1, (byte) -127, 28);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -126, 29);
        SpriteState.registerStatusEffectDefinition(2, (byte) -128, 30);
        SpriteState.registerStatusEffectDefinition(3, (byte) -126, 31);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 32);
        SpriteState.registerStatusEffectDefinition(4, (byte) -127, 33);
        SpriteState.registerStatusEffectDefinition(5, (byte) -127, 34);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 35);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 36);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 37);
        SpriteState.registerStatusEffectDefinition(6, (byte) -128, 38);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 39);
        SpriteState.registerStatusEffectDefinition(7, (byte) -126, 40);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 41);
        SpriteState.registerStatusEffectDefinition(8, (byte) -128, 42);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 43);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 44);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 45);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 46);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 47);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 48);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 49);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -128, 50);
        SpriteState.registerStatusEffectDefinition(10, (byte) -126, 51);
        SpriteState.registerStatusEffectDefinition(11, (byte) -126, 52);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -127, 53);
        SpriteState.registerStatusEffectDefinition(-1, (byte) -126, 54);
    }

    static {
    }
}
