/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private DualLinkNode lastReturned;
    private SecondaryNodeDeque deque;
    private DualLinkNode nextNode;
    static int field_e;
    static boolean field_a;

    public final void remove() {
        if (null == this.lastReturned) {
          throw new IllegalStateException();
        }
        this.lastReturned.unlinkSecondary(12);
        this.lastReturned = null;
    }

    public final Object next() {
        Object var1 = this.nextNode;
        if (var1 == this.deque.sentinel) {
          this.nextNode = null;
          var1 = null;
        } else {
          this.nextNode = ((DualLinkNode) (var1)).secondaryNext;
        }
        this.lastReturned = (DualLinkNode) (var1);
        return var1;
    }

    public final boolean hasNext() {
        return this.nextNode != this.deque.sentinel;
    }

    final static void beginLoginWithCreatedAccount(byte param0) {
        int var1 = 54 / ((param0 - 58) / 42);
        StandardContentDialog.showLoginProgressForCredentials((byte) -118, MenuSelectionState.field_c, PlayerNameAndInterfaceText.field_b, true);
        AchievementQueueAndOverlayResources.field_g = true;
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.lastReturned = null;
        try {
          this.deque = param0;
          this.nextNode = this.deque.sentinel.secondaryNext;
          this.lastReturned = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "rg.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = -2147483648;
        field_a = true;
    }
}
