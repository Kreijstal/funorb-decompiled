/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeQueue {
    static String field_a;
    static int field_c;
    static long field_b;
    private DualLinkNode field_d;
    static AccountNameValidationResult field_f;
    private DualLinkNode field_g;
    static String field_e;

    final int size(byte param0) {
        int var4 = stellarshard.field_B;
        int var2 = 0;
        DualLinkNode var3 = this.field_d.field_m;
        if (param0 != -7) {
          field_c = -85;
          while (this.field_d != var3) {
            var2++;
            var3 = var3.field_m;
          }
          return var2;
        }
        while (this.field_d != var3) {
          var2++;
          var3 = var3.field_m;
        }
        return var2;
    }

    final DualLinkNode removeFirst(byte param0) {
        DualLinkNode var2 = this.field_d.field_m;
        if (param0 < 57) {
          field_e = (String) null;
          if (var2 != this.field_d) {
            var2.unlinkSecondary((byte) 36);
            return var2;
          }
          return null;
        }
        if (var2 != this.field_d) {
          var2.unlinkSecondary((byte) 36);
          return var2;
        }
        return null;
    }

    final void addLast(byte param0, DualLinkNode param1) {
        try {
          if (param1.field_l != null) {
            param1.unlinkSecondary((byte) 36);
          }
          param1.field_l = this.field_d.field_l;
          param1.field_m = this.field_d;
          if (param0 < 122) {
            this.next(-109);
          }
          param1.field_l.field_m = param1;
          param1.field_m.field_l = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "al.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_a = null;
        if (param0 != 0) {
          return;
        }
        field_e = null;
    }

    final DualLinkNode next(int param0) {
        if (param0 > -94) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.field_g;
        if (var2 != this.field_d) {
          this.field_g = var2.field_m;
          return var2;
        }
        this.field_g = null;
        return null;
    }

    final static void clearMeshFaceBucketCounts(boolean param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int[] var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = stellarshard.field_B;
        try {
          var5 = IntrusiveNode.field_h;
          var1 = var5;
          var2 = 0;
          if (param0) {
            field_e = (String) null;
          }
          var3 = var5.length;
          while (var3 > var2) {
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
            var5[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1_ref), "al.G(" + param0 + ')');
        }
    }

    final DualLinkNode first(boolean param0) {
        DualLinkNode var2 = this.field_d.field_m;
        if (var2 == this.field_d) {
          this.field_g = null;
          return null;
        }
        if (!param0) {
          this.field_g = var2.field_m;
          return var2;
        }
        return (DualLinkNode) null;
    }

    public SecondaryNodeQueue() {
        this.field_d = new DualLinkNode();
        this.field_d.field_l = this.field_d;
        this.field_d.field_m = this.field_d;
    }

    static {
        field_a = "CRC mismatch - unable to get a valid download. Please check any firewall/antivirus/filtering software.";
        field_e = "Username: ";
    }
}
