/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class DualLinkDequeIterator implements Iterator {
    static QuickChatParameterType field_f;
    private DualLinkDeque field_g;
    private DualLinkNode field_c;
    static int field_h;
    static int field_b;
    static int field_a;
    private DualLinkNode field_i;
    static int field_d;
    static int field_e;
    static int field_j;

    public final Object next() {
        Object var1 = this.field_i;
        if (var1 != this.field_g.field_a) {
          this.field_i = ((DualLinkNode) (var1)).field_f;
        } else {
          this.field_i = null;
          var1 = null;
        }
        this.field_c = (DualLinkNode) (var1);
        return var1;
    }

    public final boolean hasNext() {
        return this.field_i != this.field_g.field_a;
    }

    final static void writeLookupUpdateRequest(int param0, PendingLookupUpdate param1, int param2) {
        BitPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = GameOutputPacketState.field_b;
          var6.writeCipheredByte(param2, 112);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(1, param0 ^ 30243);
          var6.writeByte(param1.field_j, -8);
          var6.writeSignedSmart(-1, param1.field_i);
          var6.writeInt(param1.field_g, -1);
          var6.writeInt(param1.field_l, param0 + 30328);
          if (param0 != -30329) {
            String var5 = (String) null;
            DualLinkDequeIterator.queueAccountPageAction((String) null, -82);
          }
          var6.writeInt(param1.field_f, -1);
          var6.writeInt(param1.field_n, -1);
          var6.appendCrc32(-18951, var4);
          var6.backpatchByteLength((byte) -69, -var4 + var6.position);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ol.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void queueAccountPageAction(String param0, int param1) {
        try {
          GrowableIntArray.field_a = param0;
          SecondaryNodeDeque.queueAccountDialogAction(12, param1 ^ param1);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ol.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void resetStaticState(boolean param0) {
        field_f = null;
        if (param0) {
          field_h = -20;
        }
    }

    DualLinkDequeIterator(DualLinkDeque param0) {
        this.field_c = null;
        try {
          this.field_g = param0;
          this.field_c = null;
          this.field_i = this.field_g.field_a.field_f;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ol.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void remove() {
        if (this.field_c == null) {
          throw new IllegalStateException();
        }
        this.field_c.unlinkSecondary(-1);
        this.field_c = null;
    }

    static {
        field_f = new QuickChatParameterType(12, 0, 1, 0);
        field_e = 8;
        field_d = 2 * field_e;
        field_a = field_e / 2;
        field_j = 500;
    }
}
