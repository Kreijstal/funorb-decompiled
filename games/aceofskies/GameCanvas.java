/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameCanvas extends java.awt.Canvas {
    static BlendFactorAndModelDecodeSupport field_b;
    static double field_c;
    static InstructionsCaptionAndCounter[] field_a;
    private java.awt.Component field_d;

    public final void paint(java.awt.Graphics param0) {
        try {
          this.field_d.paint(param0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gj.paint(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static void submitLoginDisplayName(boolean param0, String param1) {
        try {
          TextureFilter.setPendingLoginDisplayName(-1, param1);
          if (!param0) {
            String var3 = (String) null;
            GameCanvas.submitLoginDisplayName(true, (String) null);
          }
          OpenGlBuffer.showLoginProgressDialog(AffineTransform3D.field_o, false, (byte) 82);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gj.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void resetStaticState(boolean param0) {
        field_b = null;
        field_a = null;
        if (!param0) {
          field_c = 1.248002014940651;
        }
    }

    public final void update(java.awt.Graphics param0) {
        try {
          this.field_d.update(param0);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gj.update(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    GameCanvas(java.awt.Component param0) {
        try {
          this.field_d = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "gj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new BlendFactorAndModelDecodeSupport();
        field_c = Math.atan2(1.0, 0.0);
    }
}
