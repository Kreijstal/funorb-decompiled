/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDeque implements Iterable {
    DualLinkNode sentinel;
    static int field_a;
    static String field_d;
    static String field_c;

    public final Iterator iterator() {
        return (Iterator) ((Object) new SecondaryNodeDequeIterator(this));
    }

    final DualLinkNode removeLast(int param0) {
        DualLinkNode var2 = this.sentinel.secondaryPrevious;
        if (param0 >= -3) {
          return (DualLinkNode) null;
        }
        if (var2 != this.sentinel) {
          var2.unlinkSecondary(-120);
          return var2;
        }
        return null;
    }

    public static void clearStaticReferences(boolean param0) {
        field_d = null;
        if (!param0) {
          return;
        }
        field_c = null;
    }

    final void addFirst(byte param0, DualLinkNode param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1.secondaryNext != null) {
            param1.unlinkSecondary(-120);
          }
          param1.secondaryPrevious = this.sentinel;
          param1.secondaryNext = this.sentinel.secondaryNext;
          param1.secondaryNext.secondaryPrevious = param1;
          param1.secondaryPrevious.secondaryNext = param1;
          if (param0 >= 7) {
            return;
          }
          this.iterator();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("sr.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    SecondaryNodeDeque() {
        this.sentinel = new DualLinkNode();
        this.sentinel.secondaryPrevious = this.sentinel;
        this.sentinel.secondaryNext = this.sentinel;
    }

    static {
        field_d = "Please check if address is correct";
        field_c = "game over";
    }
}
