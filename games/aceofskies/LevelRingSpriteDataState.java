/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LevelRingSpriteDataState {
    static SpriteData[] levelRingSpriteData;

    final static float interpolateNoiseSample(float param0, int param1, float param2, float param3) {
        if (param1 == 26921) {
          return param3 + (param2 - param3) * param0;
        }
        levelRingSpriteData = (SpriteData[]) null;
        return param3 + (param2 - param3) * param0;
    }

    public static void clearStaticReferences(int param0) {
        levelRingSpriteData = null;
        if (param0 != 2483) {
          LevelRingSpriteDataState.clearStaticReferences(-91);
        }
    }

    static {
    }
}
