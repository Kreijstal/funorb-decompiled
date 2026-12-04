/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareRendererNativeHeap extends GraphicsMemoryHeap {
    jaclib.memory.heap.NativeHeap field_h;
    static SecondaryKeyHashTable field_g;
    static int[] field_i;
    static String[] field_f;
    static int[] field_e;

    final static boolean isSessionOverlayVisible(boolean param0) {
        if (!param0) {
          return true;
        }
        return OpenGlRenderbuffer.field_r;
    }

    HardwareRendererNativeHeap(int param0) {
        this.field_h = new jaclib.memory.heap.NativeHeap(param0);
    }

    final void closeHardwareRendererHeap(int param0) {
        this.field_h.deallocate();
        if (param0 <= 124) {
          HardwareRendererNativeHeap.clearNativeHeapSharedReferences(-62);
        }
    }

    public static void clearNativeHeapSharedReferences(int param0) {
        field_g = null;
        field_i = null;
        field_f = null;
        if (param0 != -12085) {
          HardwareRendererNativeHeap.isSessionOverlayVisible(false);
          field_e = null;
          return;
        }
        field_e = null;
    }

    static {
        field_i = new int[1024];
        field_f = new String[]{"By rating", "By win percentage"};
        field_e = new int[]{-1, -1, -1, -1, -1, -1, 70, -1, -1, -1, 70, 150, -1, -1, -1, -1, -1, -1, -1, -1, 30, 30};
    }
}
