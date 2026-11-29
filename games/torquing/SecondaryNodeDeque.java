/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    static int[] field_c;
    static String field_b;
    DualLinkNode sentinel;
    static int field_d;

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        int var1 = -71 / ((param0 - 70) / 43);
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    final void addLast(DualLinkNode param0, byte param1) {
        try {
          if (param0.field_j != null) {
            param0.unlinkSecondary(0);
          }
          param0.field_p = this.sentinel;
          param0.field_j = this.sentinel.field_j;
          param0.field_j.field_p = param0;
          if (param1 >= -13) {
            field_b = (String) null;
          }
          param0.field_p.field_j = param0;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "lj.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void removeClientSampleStream(PcmSampleStream param0, byte param1) {
        synchronized (Torquing.field_v) {
          int var3 = 127 / ((17 - param1) / 41);
          Torquing.field_v.field_r.removeChildStream(param0);
        }
    }

    final static String decodeCp1252(byte[] param0, boolean param1) {
        RuntimeException var2 = null;
        String stackIn_2_0 = null;
        String stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            stackIn_4_0 = GameApplet.decodeCp1252String(param0.length, true, 0, param0);
            return stackIn_4_0;
          }
          stackIn_2_0 = (String) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("lj.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final DualLinkNode removeFirst(int param0) {
        DualLinkNode var2 = this.sentinel.field_p;
        if (param0 != 4) {
          this.removeFirst(121);
          if (var2 != this.sentinel) {
            var2.unlinkSecondary(0);
            return var2;
          }
          return null;
        }
        if (var2 != this.sentinel) {
          var2.unlinkSecondary(0);
          return var2;
        }
        return null;
    }

    private SecondaryNodeDeque() throws Throwable {
        throw new Error();
    }

    static {
        field_c = new int[4];
        field_b = "LEVEL:";
    }
}
