/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResourceLoadingStep {
    static boolean[] field_f;
    static String field_d;
    static int field_k;
    ResourceArchive field_b;
    static ClientConnectionPhase field_c;
    String field_e;
    String field_h;
    int field_l;
    String field_g;
    static boolean field_i;
    static FullscreenNoticeType field_a;
    static IndexedSprite[] field_j;

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_j = null;
        field_c = null;
        field_d = null;
        if (param0 == -60) {
          field_a = null;
          return;
        }
        field_a = (FullscreenNoticeType) null;
        field_a = null;
    }

    private ResourceLoadingStep() throws Throwable {
        throw new Error();
    }

    static {
        field_d = "Level ";
        field_k = 0;
        field_f = new boolean[]{true, false, false, false, false, true, true, false, false, false, true, false, false, false, false, false, true, false, false, false, false, false, false, true, false, false, true, true, true, true};
        field_c = new ClientConnectionPhase();
        field_a = new FullscreenNoticeType();
    }
}
