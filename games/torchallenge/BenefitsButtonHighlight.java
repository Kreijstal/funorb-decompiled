/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BenefitsButtonHighlight {
    static int[] field_c;
    static int field_b;
    static IntrusiveDeque field_e;
    static FullscreenNoticeType field_d;
    static int[] field_a;

    final static void drawBenefitsButtonWithHighlight(boolean param0, int param1, int param2, int param3) {
        int var4;
        int var4Lifetime1;
        int var4Lifetime1Lifetime1;
        BenefitsAndTileCollisionState.field_e.drawTransparent(param3, param2);
        if (param1 != 5106) {
          BenefitsButtonHighlight.drawBenefitsButtonWithHighlight(false, 10, 113, 16);
          if (!param0) {
            return;
          }
          var4 = 2 * (BenefitsAndTileCollisionState.field_h % BenefitsAndTileCollisionState.field_e.storedWidth);
          if (var4 >= BenefitsAndTileCollisionState.field_e.storedWidth) {
            var4 = BenefitsAndTileCollisionState.field_e.storedWidth - var4 + BenefitsAndTileCollisionState.field_e.storedWidth;
          }
          if (var4 < 10) {
            var4 = 10;
          } else {
            if (-40 + BenefitsAndTileCollisionState.field_e.storedWidth < var4) {
              var4 = BenefitsAndTileCollisionState.field_e.storedWidth - 40;
            }
          }
          TriangleMesh.drawClippedAdditiveOutline(80, var4, BenefitsAndTileCollisionState.field_e, param3, param2, 0, 30, 0, 65);
          return;
        }
        if (param0) {
          var4Lifetime1 = 2 * (BenefitsAndTileCollisionState.field_h % BenefitsAndTileCollisionState.field_e.storedWidth);
          if (var4Lifetime1 >= BenefitsAndTileCollisionState.field_e.storedWidth) {
            var4Lifetime1 = BenefitsAndTileCollisionState.field_e.storedWidth - var4Lifetime1 + BenefitsAndTileCollisionState.field_e.storedWidth;
          }
          if (var4Lifetime1 < 10) {
            var4Lifetime1 = 10;
            TriangleMesh.drawClippedAdditiveOutline(80, var4Lifetime1, BenefitsAndTileCollisionState.field_e, param3, param2, 0, 30, 0, 65);
            return;
          }
          if (-40 + BenefitsAndTileCollisionState.field_e.storedWidth >= var4Lifetime1) {
            TriangleMesh.drawClippedAdditiveOutline(80, var4Lifetime1, BenefitsAndTileCollisionState.field_e, param3, param2, 0, 30, 0, 65);
            return;
          }
          var4Lifetime1Lifetime1 = BenefitsAndTileCollisionState.field_e.storedWidth - 40;
          TriangleMesh.drawClippedAdditiveOutline(80, var4Lifetime1Lifetime1, BenefitsAndTileCollisionState.field_e, param3, param2, 0, 30, 0, 65);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 >= 113) {
          field_a = null;
          field_e = null;
          field_c = null;
          field_d = null;
          return;
        }
        field_e = (IntrusiveDeque) null;
        field_a = null;
        field_e = null;
        field_c = null;
        field_d = null;
    }

    static {
        field_c = new int[]{13, 11};
        field_e = new IntrusiveDeque();
        field_d = new FullscreenNoticeType();
        field_a = new int[8192];
    }
}
