/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayModeEnumerator implements com.ms.directX.IEnumModesCallback {
    private static int[] field_a;
    private com.ms.directX.DirectDraw field_b;
    private static int field_c;

    public final void callbackEnumModes(com.ms.directX.DDSurfaceDesc param0, com.ms.com.IUnknown param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        if (field_a == null) {
          field_c = field_c + 4;
        } else {
          fieldTemp$0 = field_c;
          field_c = field_c + 1;
          field_a[fieldTemp$0] = param0.width;
          fieldTemp$1 = field_c;
          field_c = field_c + 1;
          field_a[fieldTemp$1] = param0.height;
          fieldTemp$2 = field_c;
          field_c = field_c + 1;
          field_a[fieldTemp$2] = param0.rgbBitCount;
          fieldTemp$3 = field_c;
          field_c = field_c + 1;
          field_a[fieldTemp$3] = param0.refreshRate;
        }
    }

    final void restoreWindowedDisplayMode(java.awt.Frame param0, int param1) {
        this.field_b.restoreDisplayMode();
        if (param1 != 0) {
          return;
        }
        this.field_b.setCooperativeLevel((java.awt.Component) ((Object) param0), 8);
    }

    final void enterExclusiveFullscreen(int param0, int param1, byte param2, int param3, int param4, java.awt.Frame param5) {
        com.ms.awt.WComponentPeer var7 = null;
        int var8 = 0;
        com.ms.awt.WComponentPeer var7Lifetime1;
        int var8Lifetime1;
        param5.setVisible(true);
        if (param2 == -70) {
          var7 = (com.ms.awt.WComponentPeer) null;
          var8 = var7.getHwnd();
          com.ms.win32.User32.SetWindowLong(var8, -16, -2147483648);
          com.ms.win32.User32.SetWindowLong(var8, -20, 8);
          this.field_b.setCooperativeLevel((java.awt.Component) ((Object) param5), 17);
          this.field_b.setDisplayMode(param0, param4, param3, param1, 0);
          param5.setBounds(0, 0, param0, param4);
          param5.toFront();
          param5.requestFocus();
          return;
        }
        field_c = -32;
        var7Lifetime1 = (com.ms.awt.WComponentPeer) null;
        var8Lifetime1 = var7Lifetime1.getHwnd();
        com.ms.win32.User32.SetWindowLong(var8Lifetime1, -16, -2147483648);
        com.ms.win32.User32.SetWindowLong(var8Lifetime1, -20, 8);
        this.field_b.setCooperativeLevel((java.awt.Component) ((Object) param5), 17);
        this.field_b.setDisplayMode(param0, param4, param3, param1, 0);
        param5.setBounds(0, 0, param0, param4);
        param5.toFront();
        param5.requestFocus();
    }

    final int[] listDisplayModes(byte param0) {
        int[] var3 = null;
        this.field_b.enumDisplayModes(0, (com.ms.directX.DDSurfaceDesc) null, (com.ms.com.IUnknown) null, (com.ms.directX.IEnumModesCallback) (this));
        field_a = new int[field_c];
        field_c = 0;
        if (param0 < -25) {
          this.field_b.enumDisplayModes(0, (com.ms.directX.DDSurfaceDesc) null, (com.ms.com.IUnknown) null, (com.ms.directX.IEnumModesCallback) (this));
          var3 = field_a;
          int[] var2 = var3;
          field_c = 0;
          field_a = null;
          return var3;
        }
        return (int[]) null;
    }

    public DisplayModeEnumerator() {
        this.field_b = new com.ms.directX.DirectDraw();
        this.field_b.initialize((com.ms.com._Guid) null);
    }
}
