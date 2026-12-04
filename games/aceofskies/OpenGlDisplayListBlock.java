/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlDisplayListBlock {
    static java.awt.Frame field_d;
    private int field_a;
    static volatile boolean field_b;
    static int field_c;

    final void callDisplayList(int param0, char param1) {
        jaggl.OpenGL.glCallList(this.field_a + param1);
        if (param0 != -23085) {
          this.beginDisplayList((byte) -107, -7);
        }
    }

    final void endDisplayList(boolean param0) {
        jaggl.OpenGL.glEndList();
        if (param0) {
          this.field_a = -37;
        }
    }

    final static boolean hasVertexLayoutFlag2048(int param0, int param1, int param2) {
        if (param1 == 2) {
          return (param2 & 2048) != 0 ? true : false;
        }
        field_c = 120;
        return (param2 & 2048) != 0 ? true : false;
    }

    final static void drawAccountOverlayLayers(boolean param0, int param1) {
        if (param1 != -32106) {
          return;
        }
        AgeValidator.field_f.drawAllLayers(0, 0, 0);
    }

    public static void clearDisplayListSharedReference(boolean param0) {
        field_d = null;
        if (!param0) {
          OpenGlDisplayListBlock.drawAccountOverlayLayers(false, 22);
        }
    }

    final static void registerInitialMenuScreen(boolean param0) {
        MonotonicClientClock.field_a = param0 ? true : false;
        GraphicsMemoryHeap.registerMenuLayout(34, new int[]{0, 19, 3, 22, 2, 14, 11}, 220, 210, 0, 430, (byte) -67);
        GlyphMask.menuScreens[0] = new MenuScreen(0);
    }

    final void beginDisplayList(byte param0, int param1) {
        jaggl.OpenGL.glNewList(param1 + this.field_a, 4864);
        int var3 = 89 / ((-23 - param0) / 54);
    }

    OpenGlDisplayListBlock(OpenGlRenderer param0, int param1) {
        try {
          this.field_a = jaggl.OpenGL.glGenLists(param1);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "si.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_b = false;
    }
}
