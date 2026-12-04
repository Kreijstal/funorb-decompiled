/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryIntrusiveDeque {
    static int field_c;
    private DualLinkNode field_a;
    static int field_d;
    private DualLinkNode field_b;
    static int field_e;
    static byte[] field_f;

    final DualLinkNode nextForward(int param0) {
        DualLinkNode var2 = this.field_b;
        if (var2 == this.field_a) {
          this.field_b = null;
          return null;
        }
        this.field_b = var2.field_j;
        if (param0 > 82) {
          return var2;
        }
        SecondaryIntrusiveDeque.clearStaticReferences(44);
        return var2;
    }

    final int countWithOffset(int param0) {
        int var4 = CrazyCrystals.field_B;
        int var2 = param0;
        DualLinkNode var3 = this.field_a.field_j;
        while (var3 != this.field_a) {
          var3 = var3.field_j;
          var2++;
        }
        return var2;
    }

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final void addLast(byte param0, DualLinkNode param1) {
        if (param1.field_g != null) {
          param1.unlinkSecondary(1);
        }
        param1.field_g = this.field_a.field_g;
        param1.field_j = this.field_a;
        if (param0 < 69) {
          return;
        }
        try {
          param1.field_g.field_j = param1;
          param1.field_j.field_g = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "km.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static boolean isAccountNameValidationPending(byte param0) {
        if (param0 >= -95) {
          return true;
        }
        return !RadialSelectorRenderer.field_e.isComplete(-45) ? true : false;
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 != -4425) {
          this.field_a = (DualLinkNode) null;
          var2 = this.field_a.field_j;
          if (this.field_a != var2) {
            var2.unlinkSecondary(1);
            return var2;
          }
          return null;
        }
        var2Lifetime1 = this.field_a.field_j;
        if (this.field_a != var2Lifetime1) {
          var2Lifetime1.unlinkSecondary(1);
          return var2Lifetime1;
        }
        return null;
    }

    final DualLinkNode beginForward(int param0) {
        DualLinkNode var2 = this.field_a.field_j;
        if (this.field_a == var2) {
          this.field_b = null;
          return null;
        }
        if (param0 > 106) {
          this.field_b = var2.field_j;
          return var2;
        }
        this.field_b = (DualLinkNode) null;
        this.field_b = var2.field_j;
        return var2;
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        if (param0 != 0) {
          field_f = (byte[]) null;
        }
    }

    public SecondaryIntrusiveDeque() {
        this.field_a = new DualLinkNode();
        this.field_a.field_j = this.field_a;
        this.field_a.field_g = this.field_a;
    }

    static {
    }
}
