/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PieceAxisMotion {
    static IntrusiveDeque field_h;
    int field_b;
    static float field_g;
    int field_f;
    int field_a;
    private int field_d;
    private int field_e;
    int field_c;

    final static void reverseDequeOrder(boolean param0, IntrusiveDeque param1) {
        IntrusiveNode var2 = null;
        RuntimeException var2_ref = null;
        IntrusiveNode var3 = null;
        int var4 = 0;
        IntrusiveDeque var5 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = Lexicominos.field_L ? 1 : 0;
        try {
          var2 = param1.sentinel;
          do {
            var3 = var2.next;
            var2.previous = var3;
            var2 = var3;
          } while (var2 != param1.sentinel);
          var2 = param1.sentinel;
          do {
            var3 = var2.previous;
            var3.next = var2;
            var2 = var3;
          } while (param1.sentinel != var2);
          if (!param0) {
            return;
          }
          var5 = (IntrusiveDeque) null;
          PieceAxisMotion.reverseDequeOrder(true, (IntrusiveDeque) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_10_0 = var2_ref;
          stackIn_10_1 = new StringBuilder().append("tl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearMotionSupportReference(int param0) {
        field_h = null;
        if (param0 != 3) {
          IntrusiveDeque var2 = (IntrusiveDeque) null;
          PieceAxisMotion.reverseDequeOrder(false, (IntrusiveDeque) null);
        }
    }

    final int getAcceleratedMotionStep(byte param0, int param1) {
        int stackIn_4_0 = 0;
        int stackIn_21_0 = 0;
        int var3;
        int var4;
        int var3Lifetime1;
        var4 = Lexicominos.field_L ? 1 : 0;
        if (this.field_e == ClientTimingSupport.signum(param1, 47)) {
          this.field_d = this.field_d + 1;
          stackIn_4_0 = (20 < this.field_d) ? 3 : 1;
          var3 = stackIn_4_0 * param1;
          if (var3 > this.field_f / PendingPayloadRequest.field_j) {
            var3 = this.field_f / PendingPayloadRequest.field_j;
          } else {
            if (var3 < -this.field_f / PendingPayloadRequest.field_j) {
              var3 = -this.field_f / PendingPayloadRequest.field_j;
            }
          }
          if (param0 > 100) {
            return var3;
          }
          this.field_e = -94;
          return var3;
        }
        this.field_e = ClientTimingSupport.signum(param1, 47);
        this.field_d = 1;
        stackIn_21_0 = (20 < this.field_d) ? 3 : 1;
        var3Lifetime1 = stackIn_21_0 * param1;
        if (var3Lifetime1 > this.field_f / PendingPayloadRequest.field_j) {
          var3Lifetime1 = this.field_f / PendingPayloadRequest.field_j;
        } else {
          if (var3Lifetime1 < -this.field_f / PendingPayloadRequest.field_j) {
            var3Lifetime1 = -this.field_f / PendingPayloadRequest.field_j;
          }
        }
        if (param0 > 100) {
          return var3Lifetime1;
        }
        this.field_e = -94;
        return var3Lifetime1;
    }

    final int getScaledMotionOffset(byte param0) {
        if (param0 != -123) {
          return -123;
        }
        return this.field_c * this.field_b / this.field_f;
    }

    PieceAxisMotion(int param0, int param1) {
        this.field_f = param0;
        this.field_b = param1;
    }

    static {
        field_h = new IntrusiveDeque();
    }
}
