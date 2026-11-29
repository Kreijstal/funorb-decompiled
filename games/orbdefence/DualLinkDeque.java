/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DualLinkDeque implements Iterable {
    static RgbSprite field_c;
    static RgbSprite field_b;
    DualLinkNode field_a;

    public static void clearStaticReferences(boolean param0) {
        field_c = null;
        field_b = null;
        if (!param0) {
          field_b = (RgbSprite) null;
        }
    }

    final static boolean isConnectionLostLoginMode(int param0) {
        if (param0 != 14388) {
          DualLinkDeque.isConnectionLostLoginMode(106);
          return RasterStateSnapshot.field_j;
        }
        return RasterStateSnapshot.field_j;
    }

    final void addLast(DualLinkNode param0, int param1) {
        try {
          if (param1 != 21693) {
            DualLinkDeque.isConnectionLostLoginMode(92);
          }
          if (param0.field_g != null) {
            param0.unlinkSecondary(-1);
          }
          param0.field_f = this.field_a;
          param0.field_g = this.field_a.field_g;
          param0.field_g.field_f = param0;
          param0.field_f.field_g = param0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "qe.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new DualLinkDequeIterator(this));
    }

    final DualLinkNode removeFirst(int param0) {
        int var2 = 13 % ((21 - param0) / 47);
        DualLinkNode var3 = this.field_a.field_f;
        if (this.field_a != var3) {
          var3.unlinkSecondary(-1);
          return var3;
        }
        return null;
    }

    private DualLinkDeque() throws Throwable {
        throw new Error();
    }

    static {
    }
}
