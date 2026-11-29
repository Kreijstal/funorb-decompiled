/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveLoadStage {
    static Sprite field_h;
    String field_f;
    ResourceArchive field_a;
    static Sprite[] field_b;
    int field_g;
    String field_c;
    static ResourceArchive field_d;
    String field_e;

    public static void clearStaticReferences(int param0) {
        if (param0 == -28607) {
          field_h = null;
          field_d = null;
          field_b = null;
          return;
        }
        ArchiveLoadStage.clearStaticReferences(-86);
        field_h = null;
        field_d = null;
        field_b = null;
    }

    private ArchiveLoadStage() throws Throwable {
        throw new Error();
    }

    static {
    }
}
