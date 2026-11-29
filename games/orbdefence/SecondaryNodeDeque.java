/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SecondaryNodeDeque {
    static DefenceGameView field_f;
    private DualLinkNode field_b;
    static String field_d;
    static boolean field_a;
    static RgbSprite[] field_e;
    private DualLinkNode field_c;

    final DualLinkNode nextForward(int param0) {
        DualLinkNode var2 = this.field_c;
        if (var2 == this.field_b) {
          this.field_c = null;
          return null;
        }
        this.field_c = var2.field_f;
        if (param0 == 0) {
          return var2;
        }
        return (DualLinkNode) null;
    }

    final int size(byte param0) {
        int var2 = 0;
        DualLinkNode var3 = null;
        int var4 = OrbDefence.field_D ? 1 : 0;
        if (param0 == -4) {
          var2 = 0;
          var3 = this.field_b.field_f;
          while (var3 != this.field_b) {
            var3 = var3.field_f;
            var2++;
          }
          return var2;
        }
        return -79;
    }

    final void addLast(int param0, DualLinkNode param1) {
        RuntimeException var3 = null;
        DualLinkNode var4 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != param1.field_g) {
            param1.unlinkSecondary(-1);
          }
          param1.field_g = this.field_b.field_g;
          param1.field_f = this.field_b;
          param1.field_g.field_f = param1;
          param1.field_f.field_g = param1;
          if (param0 < -39) {
            return;
          }
          var4 = (DualLinkNode) null;
          this.addLast(-33, (DualLinkNode) null);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("il.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void queueAccountDialogAction(int param0, int param1) {
        if (param1 != 0) {
          return;
        }
        MidiNoteMask.field_g = param0;
    }

    public static void resetStaticState(int param0) {
        field_e = null;
        field_f = null;
        field_d = null;
        if (param0 != 0) {
          field_a = false;
        }
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 != 30664) {
          this.nextForward(40);
          var2 = this.field_b.field_f;
          if (this.field_b != var2) {
            var2.unlinkSecondary(param0 ^ -30665);
            return var2;
          }
          return null;
        }
        var2Lifetime1 = this.field_b.field_f;
        if (this.field_b != var2Lifetime1) {
          var2Lifetime1.unlinkSecondary(param0 ^ -30665);
          return var2Lifetime1;
        }
        return null;
    }

    public SecondaryNodeDeque() {
        this.field_b = new DualLinkNode();
        this.field_b.field_g = this.field_b;
        this.field_b.field_f = this.field_b;
    }

    final DualLinkNode beginForward(byte param0) {
        DualLinkNode var2 = null;
        DualLinkNode var2Lifetime1;
        if (param0 != 46) {
          DualLinkNode var3 = (DualLinkNode) null;
          this.addLast(49, (DualLinkNode) null);
          var2 = this.field_b.field_f;
          if (var2 != this.field_b) {
            this.field_c = var2.field_f;
            return var2;
          }
          this.field_c = null;
          return null;
        }
        var2Lifetime1 = this.field_b.field_f;
        if (var2Lifetime1 != this.field_b) {
          this.field_c = var2Lifetime1.field_f;
          return var2Lifetime1;
        }
        this.field_c = null;
        return null;
    }

    static {
        field_d = "Return to game";
    }
}
