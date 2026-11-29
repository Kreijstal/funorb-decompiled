/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IterableNodeHashTable implements Iterable {
    int field_d;
    static String field_c;
    static int[] field_e;
    static boolean[] field_a;
    private IntrusiveNode field_f;
    IntrusiveNode[] field_b;

    final static int alignLengthToEightBytes(int param0, int param1) {
        int var2 = 0;
        if ((param0 & param1) != 0) {
          var2 = -(param0 & 7) + 8;
        }
        int var3 = param0 + var2;
        return var3;
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new NodeHashTableIterator(this));
    }

    final static void clearConnectionFlagAndReadByte(int param0) {
        StandardContentDialog.field_Z = false;
        if (param0 > 110) {
          NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
          return;
        }
        IterableNodeHashTable.alignLengthToEightBytes(28, 69);
        NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_a = null;
        if (param0 != -1) {
          field_e = (int[]) null;
          field_e = null;
          return;
        }
        field_e = null;
    }

    final void put(IntrusiveNode param0, int param1, long param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param0.field_c) {
            param0.unlink(57);
          }
          var5 = this.field_b[(int)((long)(-1 + this.field_d) & param2)];
          param0.field_c = var5.field_c;
          if (param1 >= -122) {
            field_e = (int[]) null;
          }
          param0.field_e = var5;
          param0.field_c.field_e = param0;
          param0.field_e.field_c = param0;
          param0.field_d = param2;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "ek.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final IntrusiveNode get(long param0, int param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        var6 = OrbDefence.field_D ? 1 : 0;
        var4 = this.field_b[(int)((long)(param1 + this.field_d) & param0)];
        this.field_f = var4.field_e;
        while (true) {
          if (this.field_f == var4) {
            this.field_f = null;
            return null;
          }
          if (this.field_f.field_d != param0) {
            this.field_f = this.field_f.field_e;
            continue;
          }
          break;
        }
        var5 = this.field_f;
        this.field_f = this.field_f.field_e;
        return var5;
    }

    private IterableNodeHashTable() throws Throwable {
        throw new Error();
    }

    final static void runStartupConnectionGuard(int param0) {
        if (param0 > -58) {
          IterableNodeHashTable.clearConnectionFlagAndReadByte(126);
        }
    }

    static {
        field_c = "Unpacking graphics";
        field_e = new int[9];
        field_a = new boolean[112];
    }
}
