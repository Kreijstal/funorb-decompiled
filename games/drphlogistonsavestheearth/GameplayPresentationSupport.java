/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameplayPresentationSupport {
    static BitmapFont field_a;
    static int[][] field_f;
    static boolean[] field_c;
    static String field_i;
    static RgbSprite field_d;
    static int field_b;
    static IndexedSprite[] field_h;
    static IndexedSprite field_e;
    static IndexedSprite field_g;

    final static void openGuestLoginDialog(int param0) {
        if (!LevelProjectile.field_G) {
          throw new IllegalStateException();
        }
        if (param0 == 8227) {
          ValidationStatusIcon.field_M = true;
          AccountRequestState.openLoginDialog(param0 ^ 8258, true);
          ClientDisplaySupport.field_b = 0;
          return;
        }
        field_c = (boolean[]) null;
        ValidationStatusIcon.field_M = true;
        AccountRequestState.openLoginDialog(param0 ^ 8258, true);
        ClientDisplaySupport.field_b = 0;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        if (param0 <= -89) {
          field_c = null;
          field_a = null;
          field_h = null;
          field_f = (int[][]) null;
          field_e = null;
          field_d = null;
          field_g = null;
          return;
        }
        field_f = (int[][]) null;
        field_c = null;
        field_a = null;
        field_h = null;
        field_f = (int[][]) null;
        field_e = null;
        field_d = null;
        field_g = null;
    }

    static {
        field_e = null;
        field_c = new boolean[]{true, false, false, false, false, false, true, false, false, false, false, false, true, true, true, false, false, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, false, false, false, false, false, false, true, true, true, false, false, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true, true};
    }
}
