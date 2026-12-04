/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadingStep {
    String field_b;
    static Sprite field_c;
    String field_f;
    int field_d;
    String field_a;
    ResourceArchive field_e;

    final static void drawClippedHorizontalLine(int param0, int param1, int param2, int param3, int param4) {
        if (param3 > 50) {
          if (DualLinkNode.field_l <= param1 &&
            param1 <= SnowAnimation.field_x) {
            param2 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param2, GreenCreatureParticleBurst.field_n, 0);
            param0 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param0, GreenCreatureParticleBurst.field_n, 0);
            ColorGradientOperator.drawVerticalRasterSpan(param2, param4, param1, 80, param0);
          }
          return;
        }
        ArchiveLoadingStep.drawClippedHorizontalLine(57, -68, -47, 62, 23);
        if (DualLinkNode.field_l <= param1 &&
          param1 <= SnowAnimation.field_x) {
          param2 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param2, GreenCreatureParticleBurst.field_n, 0);
          param0 = IntHashTable.clampToRange(SpriteTileOperator.field_q, param0, GreenCreatureParticleBurst.field_n, 0);
          ColorGradientOperator.drawVerticalRasterSpan(param2, param4, param1, 80, param0);
        }
    }

    public static void releaseStatics(int param0) {
        int var1 = 110 / ((param0 - 3) / 49);
        field_c = null;
    }

    private ArchiveLoadingStep() throws Throwable {
        throw new Error();
    }

    static {
    }
}
