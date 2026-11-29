/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuLayout {
    static int field_d;
    static String field_g;
    static int[] field_e;
    static int[] field_b;
    static int[] field_i;
    static RgbSprite field_c;
    static int field_a;
    static int[] field_f;
    static IndexedSprite field_h;
    static int[][] field_j;
    private static String field_z;

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 == 8) {
          field_f = null;
          field_e = null;
          field_g = null;
          field_j = (int[][]) null;
          field_i = null;
          field_h = null;
          field_b = null;
          return;
        }
        GameMenuLayout.clearStaticReferences((byte) -79);
        field_f = null;
        field_e = null;
        field_g = null;
        field_j = (int[][]) null;
        field_i = null;
        field_h = null;
        field_b = null;
    }

    static {
        field_z = "ul.A(";
        field_e = new int[13];
        field_a = 0;
        field_i = new int[13];
        field_g = "Names can only contain letters, numbers, spaces and underscores";
        field_f = new int[13];
        field_b = new int[13];
        field_j = new int[13][];
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{0, 3, 18, 10, 11, 4, 19, 2, 12, 9}, 160, 195, 0, 465, 30, (byte) 126);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{1, 3, 10, 11, 19, 7}, 200, 200, 1, 540, 30, (byte) 122);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{13, 6}, 385, 200, 2, 520, 30, (byte) 125);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{6, 24}, 385, 275, 3, 540, 30, (byte) 121);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{13, 5}, 390, 200, 4, 455, 30, (byte) 120);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{13, 14}, 390, 200, 5, 540, 30, (byte) 124);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{16, 17}, 395, 225, 6, 540, 30, (byte) 124);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{17}, 395, 225, 7, 540, 30, (byte) 123);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{15}, 390, 200, 8, 540, 30, (byte) 119);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{13, 2, 5}, 390, 260, 9, 400, 30, (byte) 124);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{5, 13, 26, 27, 28, 29, 30, 31, 32, 33, 34}, 385, 200, 10, 450, 30, (byte) 123);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{}, 395, 200, 11, 540, 30, (byte) 125);
        AlphaWidgetContainer.defineMenuPageLayout(new int[]{13, 5}, 390, 200, 12, 455, 30, (byte) 119);
    }
}
