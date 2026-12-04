/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableDualLinkDeque implements Iterable {
    DualLinkNode field_c;
    private DualLinkNode field_b;
    static int[] field_a;

    final static boolean hasVertexFlag16AndLayoutFlag2048(boolean param0, int param1, int param2) {
        if (param0) {
          return SingleChildWidgetContainer.hasVertexFlag16(-7493, param1, param2) & BufferElementType.hasVertexLayoutFlag2048(param2, param1, (byte) 70);
        }
        IterableDualLinkDeque.hasVertexFlag16AndLayoutFlag2048(true, -18, 122);
        return SingleChildWidgetContainer.hasVertexFlag16(-7493, param1, param2) & BufferElementType.hasVertexLayoutFlag2048(param2, param1, (byte) 70);
    }

    final void addLast(DualLinkNode param0, byte param1) {
        try {
          if (null != param0.previousSecondaryNode) {
            param0.unlinkSecondaryNode(-114);
          }
          param0.nextSecondaryNode = this.field_c;
          param0.previousSecondaryNode = this.field_c.previousSecondaryNode;
          param0.previousSecondaryNode.nextSecondaryNode = param0;
          int var3_int = 43 % ((-3 - param1) / 51);
          param0.nextSecondaryNode.previousSecondaryNode = param0;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "hs.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -127) {
          return;
        }
        field_a = null;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new DualLinkDequeIterator(this));
    }

    final DualLinkNode nextForward(boolean param0) {
        DualLinkNode var2 = this.field_b;
        if (var2 == this.field_c) {
          this.field_b = null;
          return null;
        }
        this.field_b = var2.nextSecondaryNode;
        if (param0) {
          return var2;
        }
        return (DualLinkNode) null;
    }

    private final DualLinkNode beginForwardAt(DualLinkNode param0, int param1) {
        DualLinkNode var3 = null;
        String stackIn_14_2 = null;
        try {
          if (param1 != 128) {
            this.field_c = (DualLinkNode) null;
          }
          if (param0 != null) {
            var3 = param0;
          } else {
            var3 = this.field_c.nextSecondaryNode;
          }
          if (this.field_c == var3) {
            this.field_b = null;
            Object stackIn_8_0 = null;
            return (DualLinkNode) (stackIn_8_0);
          }
          this.field_b = var3.nextSecondaryNode;
          DualLinkNode stackIn_10_0 = var3;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3_ref = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var3_ref;
          StringBuilder stackIn_13_1 = new StringBuilder().append("hs.B(");
          if (param0 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param1).append(')').toString());
        }
    }

    final DualLinkNode first(int param0) {
        int var2 = -23 / ((param0 + 5) / 45);
        return this.beginForwardAt((DualLinkNode) null, 128);
    }

    final DualLinkNode removeFirst(boolean param0) {
        DualLinkNode var2 = this.field_c.nextSecondaryNode;
        if (var2 == this.field_c) {
          return null;
        }
        var2.unlinkSecondaryNode(-119);
        if (!param0) {
          return var2;
        }
        return (DualLinkNode) null;
    }

    IterableDualLinkDeque() {
        this.field_c = new DualLinkNode();
        this.field_c.nextSecondaryNode = this.field_c;
        this.field_c.previousSecondaryNode = this.field_c;
    }

    static {
        field_a = new int[128];
    }
}
