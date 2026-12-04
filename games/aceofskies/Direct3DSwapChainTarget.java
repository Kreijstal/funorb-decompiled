/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Direct3DSwapChainTarget {
    private jagdx.IDirect3DSurface field_a;
    private jagdx.IDirect3DSwapChain field_b;
    private jagdx.IDirect3DSurface field_c;

    final boolean hasSwapChain(boolean param0) {
        if (param0) {
          return false;
        }
        return this.field_b != null ? true : false;
    }

    final void releaseSwapChainAndSurfaces(byte param0) {
        int var2 = 96 / ((param0 + 21) / 54);
        if (null != this.field_a) {
          this.field_a.getComObjectAddress(1618);
          this.field_a = null;
        }
        if (this.field_c != null) {
          this.field_c.getComObjectAddress(1618);
          this.field_c = null;
        }
        if (this.field_b == null) {
          return;
        }
        this.field_b.getComObjectAddress(1618);
        this.field_b = null;
    }

    final void attachSwapChainAndSurface(jagdx.IDirect3DSurface param0, jagdx.IDirect3DSwapChain param1, int param2) {
        this.field_b = param1;
        this.field_c = param0;
        this.field_a = this.field_b.getBackBuffer(0, param2);
    }

    final int presentSwapChain(int param0, int param1) {
        if (param1 > -77) {
          return -97;
        }
        return this.field_b.Present(param0);
    }

    Direct3DSwapChainTarget(jagdx.IDirect3DSwapChain param0, jagdx.IDirect3DSurface param1) {
        this.attachSwapChainAndSurface(param1, param0, 0);
    }
}
