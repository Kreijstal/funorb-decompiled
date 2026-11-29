/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private DualLinkNode nextNode;
    static int field_a;
    static int field_d;
    private SecondaryNodeDeque deque;
    private DualLinkNode lastReturned;
    static Sprite field_b;

    public final void remove() {
        if (null == this.lastReturned) {
          throw new IllegalStateException();
        }
        this.lastReturned.unlinkSecondary((byte) -93);
        this.lastReturned = null;
    }

    final static void configureAnimationTimingScale(int param0, int param1) {
        IntrusiveNodeHashTable.field_i = param0 * 400 / 150;
        if (param1 == -20451) {
          IntrusiveNodeHashTable.field_g = 100 * param0 / 150;
          IntrusiveNodeHashTable.field_d = (param0 << 16) / 150;
          return;
        }
        SecondaryNodeDequeIterator.clearStaticReferences(96);
        IntrusiveNodeHashTable.field_g = 100 * param0 / 150;
        IntrusiveNodeHashTable.field_d = (param0 << 16) / 150;
    }

    public final boolean hasNext() {
        return this.deque.sentinel != this.nextNode;
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.lastReturned = null;
        try {
          this.deque = param0;
          this.nextNode = this.deque.sentinel.field_t;
          this.lastReturned = null;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "bc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -31 / ((-15 - param0) / 48);
        field_b = null;
    }

    public final Object next() {
        Object var1 = this.nextNode;
        if (this.deque.sentinel == var1) {
          var1 = null;
          this.nextNode = null;
        } else {
          this.nextNode = ((DualLinkNode) (var1)).field_t;
        }
        this.lastReturned = (DualLinkNode) (var1);
        return var1;
    }

    static {
    }
}
