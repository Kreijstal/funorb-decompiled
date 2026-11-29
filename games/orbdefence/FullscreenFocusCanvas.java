/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    static String field_g;
    static GameConnectionPhase field_f;
    static long field_h;
    java.awt.Frame field_c;
    volatile boolean field_e;
    static boolean field_a;
    static String[] field_d;
    static RgbSprite[] field_b;

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final void paint(java.awt.Graphics param0) {
    }

    final void exitFullscreenAndDisposeFrame(PlatformTaskDispatcher param0, int param1) {
        try {
          if (param1 > -85) {
            PcmSample var4 = (PcmSample) null;
            FullscreenFocusCanvas.playSoundEffectAtRate(7, (PcmSample) null, 115);
          }
          GrowableIntArray.exitFullscreenAndDisposeFrame(param0, this.field_c, -23144);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ea.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final void update(java.awt.Graphics param0) {
    }

    final static TrackedSoundEffect playSoundEffectAtRate(int param0, PcmSample param1, int param2) {
        RuntimeException var3 = null;
        TrackedSoundEffect stackIn_2_0 = null;
        TrackedSoundEffect stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > 8) {
            stackIn_4_0 = MusicPatch.registerSoundEffectStream(RawPcmStream.createForPlaybackRate(param1, 100, param2), -129);
            return stackIn_4_0;
          }
          stackIn_2_0 = (TrackedSoundEffect) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("ea.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_b = null;
        field_g = null;
        field_d = null;
        if (param0 != 29967) {
          field_f = (GameConnectionPhase) null;
        }
    }

    FullscreenFocusCanvas() {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.field_e = true;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ea.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = "OVER <%0>";
        field_f = new GameConnectionPhase();
    }
}
