/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshFacePriorityScratch {
    static int[] field_a;

    final static void setMenuAnchorCoordinates(int param0, boolean param1, int param2) {
        FridgeCreature.field_w = param0;
        if (!param1) {
          MeshFacePriorityScratch.releaseStatics((byte) -12);
          ByteArrayPoolSupport.field_a = param2;
          return;
        }
        ByteArrayPoolSupport.field_a = param2;
    }

    public static void releaseStatics(byte param0) {
        if (param0 <= 124) {
          field_a = (int[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    static {
        field_a = new int[128];
    }
}
