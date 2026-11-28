/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static byte[][] field_a;
    static int field_b;
    static Sprite[] field_h;
    static int field_g;
    DualLinkNode sentinel;
    static String field_c;
    static String field_f;
    static Sprite field_d;
    static String field_i;

    final DualLinkNode removeFirst(boolean param0) {
        DualLinkNode var2 = this.sentinel.field_h;
        if (this.sentinel == var2) {
          return null;
        }
        if (!param0) {
          var2.unlinkSecondary((byte) -74);
          return var2;
        }
        DualLinkNode var3 = (DualLinkNode) null;
        this.addLast(true, (DualLinkNode) null);
        var2.unlinkSecondary((byte) -74);
        return var2;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_h = null;
        field_f = null;
        field_a = (byte[][]) null;
        field_i = null;
        if (param0 == 17205) {
          field_d = null;
          return;
        }
        field_h = (Sprite[]) null;
        field_d = null;
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    final void addLast(boolean param0, DualLinkNode param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != param1.field_g) {
            param1.unlinkSecondary((byte) -116);
          }
          param1.field_g = this.sentinel.field_g;
          param1.field_h = this.sentinel;
          param1.field_g.field_h = param1;
          param1.field_h.field_g = param1;
          if (!param0) {
            return;
          }
          this.removeFirst(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("pf.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    static {
        field_a = new byte[1000][];
        field_g = -2147483648;
        field_f = "Sound: ";
        field_c = "Email: ";
        field_i = "Confirm Email:";
    }
}
