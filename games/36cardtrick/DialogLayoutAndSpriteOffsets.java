/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogLayoutAndSpriteOffsets {
    static int field_d;
    static int[] field_b;
    static ClientProtocolPhase field_a;
    static long field_f;
    static int[] field_e;
    static int[] field_c;

    final static boolean canUseAdaptiveViewportSize(boolean param0) {
        if (param0) {
          DialogLayoutAndSpriteOffsets.canUseAdaptiveViewportSize(false);
          if (DropTargetWidgetContainer.field_A == null) {
            return false;
          }
          if (DropTargetWidgetContainer.field_A.canUseAdaptiveSize(true)) {
            return true;
          }
          return false;
        }
        if (DropTargetWidgetContainer.field_A == null) {
          return false;
        }
        if (DropTargetWidgetContainer.field_A.canUseAdaptiveSize(true)) {
          return true;
        }
        return false;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        if (param0 != 480) {
          return;
        }
        field_c = null;
        field_e = null;
    }

    static {
        field_d = 480;
        field_e = new int[4];
        field_a = new ClientProtocolPhase();
    }
}
