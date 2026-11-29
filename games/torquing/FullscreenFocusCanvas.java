/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenFocusCanvas extends java.awt.Canvas implements java.awt.event.FocusListener {
    volatile boolean focusLost;
    static String[] field_e;
    static PlatformTaskDispatcher field_f;
    java.awt.Frame fullscreenFrame;
    static int field_a;
    static boolean field_c;

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static void drawVolumeSliderTrack(int param0, byte param1, int param2, int param3, int param4) {
        SoftwareRasterizer.drawHorizontalLine(5 + param0, 7 + param3, 157, param4);
        SoftwareRasterizer.drawHorizontalLine(162 + param0, 8 + param3, 2, param4);
        SoftwareRasterizer.drawVerticalLine(param0 + 163, 9 + param3, 2, param4);
        SoftwareRasterizer.drawHorizontalLine(4 + param0, param3 + 11, 159, param4);
        SoftwareRasterizer.drawVerticalLine(3 + param0, 9 + param3, 2, param4);
        SoftwareRasterizer.drawHorizontalLine(param0 + 4, 8 + param3, 1, param4);
        if (param1 <= -124) {
          SoftwareRasterizer.drawHorizontalLine(param0 + 5, param3 + 8, 157, param2);
          SoftwareRasterizer.drawHorizontalLine(param0 + 4, 9 + param3, 159, param2);
          SoftwareRasterizer.drawHorizontalLine(4 + param0, 10 + param3, 159, param2);
          return;
        }
        field_f = (PlatformTaskDispatcher) null;
        SoftwareRasterizer.drawHorizontalLine(param0 + 5, param3 + 8, 157, param2);
        SoftwareRasterizer.drawHorizontalLine(param0 + 4, 9 + param3, 159, param2);
        SoftwareRasterizer.drawHorizontalLine(4 + param0, 10 + param3, 159, param2);
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        try {
          this.focusLost = true;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pp.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void paint(java.awt.Graphics param0) {
    }

    final void exitFullscreen(PlatformTaskDispatcher param0, int param1) {
        try {
          ColorCacheRow.exitFullscreenFrame(-119, this.fullscreenFrame, param0);
          if (param1 != 159) {
            java.awt.event.FocusEvent var4 = (java.awt.event.FocusEvent) null;
            this.focusGained((java.awt.event.FocusEvent) null);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "pp.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String getSaveResultsSignInPrompt(boolean param0, boolean param1, int param2, boolean param3) {
        int var4;
        var4 = 0;
        if (param1) {
          var4 += 4;
        }
        if (param2 != 2) {
          field_a = -28;
        }
        if (param0) {
          var4 += 2;
        }
        if (!param3) {
          return TriangleContactSupport.field_m[var4];
        }
        var4++;
        return TriangleContactSupport.field_m[var4];
    }

    public final void update(java.awt.Graphics param0) {
    }

    public static void resetStaticState(int param0) {
        field_f = null;
        field_e = null;
        if (param0 != 4) {
          field_c = false;
        }
    }

    FullscreenFocusCanvas() {
    }

    final static void onReconnectStarted(boolean param0) {
        if (param0) {
          FullscreenFocusCanvas.onReconnectStarted(false);
        }
    }

    static {
        field_e = new String[]{"Connection lost - attempting to reconnect", "Connection lost - attempting to reconnect.", "Connection lost - attempting to reconnect..", "Connection lost - attempting to reconnect..."};
        field_c = true;
    }
}
