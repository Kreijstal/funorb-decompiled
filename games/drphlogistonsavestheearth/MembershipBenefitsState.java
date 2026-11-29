/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsState {
    static String[] field_d;
    static String field_e;
    static int field_a;
    static IndexedSprite[] field_b;
    static int field_c;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        if (param0 != -27770) {
          return;
        }
        field_e = null;
    }

    final static void setMembershipBenefitsArchives(ResourceArchive param0, int param1, ResourceArchive param2) {
        try {
          if (param1 != 255) {
            field_b = (IndexedSprite[]) null;
          }
          ArchiveContainerDecoder.field_a = param2;
          ResourceLoadingProgress.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "gd.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new String[255];
        field_e = "Alternatively, click";
    }
}
