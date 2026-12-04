/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ButtonGroupLink extends IntrusiveNode {
    DungeonImageButton field_m;
    static int[] field_k;
    static RgbSprite field_l;
    static RgbSprite field_i;
    static String field_n;
    static String[] field_j;

    ButtonGroupLink(DungeonImageButton param0) {
        try {
          this.field_m = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ie.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void pushRasterState(int param0) {
        SavedRasterState var1 = null;
        SavedRasterState var1Lifetime1;
        if (param0 >= 89) {
          var1 = (SavedRasterState) (LoginIdentifier.field_g.removeFirst(0));
          if (var1 == null) {
            var1 = new SavedRasterState();
          }
          var1.captureRasterState(SoftwareRasterizer.field_c, SoftwareRasterizer.field_e, SoftwareRasterizer.field_j, SoftwareRasterizer.field_f, SoftwareRasterizer.field_h, SoftwareRasterizer.field_i, false, SoftwareRasterizer.field_b);
          SecondaryNodeDequeIterator.field_e.addFirst(var1, false);
          return;
        }
        field_l = (RgbSprite) null;
        var1Lifetime1 = (SavedRasterState) (LoginIdentifier.field_g.removeFirst(0));
        if (var1Lifetime1 == null) {
          var1Lifetime1 = new SavedRasterState();
        }
        var1Lifetime1.captureRasterState(SoftwareRasterizer.field_c, SoftwareRasterizer.field_e, SoftwareRasterizer.field_j, SoftwareRasterizer.field_f, SoftwareRasterizer.field_h, SoftwareRasterizer.field_i, false, SoftwareRasterizer.field_b);
        SecondaryNodeDequeIterator.field_e.addFirst(var1Lifetime1, false);
    }

    public static void clearButtonGroupLinkStatics(int param0) {
        field_j = null;
        field_i = null;
        field_n = null;
        field_k = null;
        field_l = null;
        if (param0 >= -33) {
          ButtonGroupLink.pushRasterState(54);
        }
    }

    static {
        field_k = new int[8192];
        field_l = new RgbSprite(270, 70);
        field_n = "Unknown";
        field_j = new String[]{"Introduction", "Story", "Renown", "Raiders", "Dungeon Rooms", "Finding Dungeons", "Raiding Dungeons", "Building Dungeons"};
    }
}
