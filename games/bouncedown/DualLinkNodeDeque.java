/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DualLinkNodeDeque {
    private DualLinkNode field_a;
    static DefaultTextWidgetRenderer field_e;
    static RgbSprite field_d;
    static String field_c;
    static int[] field_f;
    private DualLinkNode field_b;

    final static void resetTooltipState(int param0) {
        ClientTypeLists.field_c = 0;
        ContentTransitionDialog.field_Z = -1;
        FullscreenStatusDialog.field_P = false;
        if (param0 == 8192) {
          AsyncAssetDownload.field_b = -1;
          MeshFaceBucketState.field_b = null;
          return;
        }
        field_f = (int[]) null;
        AsyncAssetDownload.field_b = -1;
        MeshFaceBucketState.field_b = null;
    }

    final int size(byte param0) {
        DualLinkNode var3 = null;
        int var4 = Bounce.field_N;
        int var2 = 0;
        DualLinkNode var3Lifetime1;
        if (param0 == 12) {
          var3 = this.field_a.field_l;
          while (var3 != this.field_a) {
            var3 = var3.field_l;
            var2++;
          }
          return var2;
        }
        field_e = (DefaultTextWidgetRenderer) null;
        var3Lifetime1 = this.field_a.field_l;
        while (var3Lifetime1 != this.field_a) {
          var3Lifetime1 = var3Lifetime1.field_l;
          var2++;
        }
        return var2;
    }

    final DualLinkNode beginForward(int param0) {
        DualLinkNode var2 = this.field_a.field_l;
        if (param0 >= -74) {
          field_c = (String) null;
          if (var2 != this.field_a) {
            this.field_b = var2.field_l;
            return var2;
          }
          this.field_b = null;
          return null;
        }
        if (var2 != this.field_a) {
          this.field_b = var2.field_l;
          return var2;
        }
        this.field_b = null;
        return null;
    }

    final void addLast(byte param0, DualLinkNode param1) {
        if (param1.field_i != null) {
          param1.unlinkSecondary(92);
        }
        param1.field_l = this.field_a;
        param1.field_i = this.field_a.field_i;
        param1.field_i.field_l = param1;
        if (param0 != -78) {
          return;
        }
        try {
          param1.field_l.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ml.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = this.field_a.field_l;
        if (param0 != -1) {
          return (DualLinkNode) null;
        }
        if (this.field_a != var2) {
          var2.unlinkSecondary(param0 ^ -7);
          return var2;
        }
        return null;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_c = null;
        field_d = null;
        if (param0 != -1) {
          DualLinkNodeDeque.clearStaticReferences(53);
          field_e = null;
          return;
        }
        field_e = null;
    }

    final DualLinkNode nextForward(int param0) {
        DualLinkNode var2 = this.field_b;
        if (this.field_a == var2) {
          this.field_b = null;
          return null;
        }
        if (param0 == 0) {
          this.field_b = var2.field_l;
          return var2;
        }
        this.nextForward(96);
        this.field_b = var2.field_l;
        return var2;
    }

    public DualLinkNodeDeque() {
        this.field_a = new DualLinkNode();
        this.field_a.field_i = this.field_a;
        this.field_a.field_l = this.field_a;
    }

    static {
        field_c = "Confirm Password: ";
        field_f = new int[8192];
    }
}
