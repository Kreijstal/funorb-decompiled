/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IntrusiveNodeHashTable implements Iterable {
    int field_i;
    static LoginPacketMethod field_a;
    IntrusiveNode[] field_j;
    static boolean field_k;
    private IntrusiveNode field_g;
    static int[] field_c;
    static RgbSprite[] field_h;
    static PrimaryNodeDeque field_e;
    static String field_b;
    static String field_d;
    static java.awt.Font field_f;

    final static int getOverlayMenuContentHeight(boolean param0) {
        if (!param0) {
          return -80;
        }
        return InputAndContactSupport.field_b;
    }

    final IntrusiveNode get(int param0, long param1) {
        IntrusiveNode var4;
        IntrusiveNode var5;
        int var6;
        var6 = Confined.field_J ? 1 : 0;
        var4 = this.field_j[(int)((long)(this.field_i - param0) & param1)];
        this.field_g = var4.field_h;
        while (true) {
          if (this.field_g == var4) {
            this.field_g = null;
            return null;
          }
          if (~param1 != ~this.field_g.field_i) {
            this.field_g = this.field_g.field_h;
            continue;
          }
          break;
        }
        var5 = this.field_g;
        this.field_g = this.field_g.field_h;
        return var5;
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_h = null;
        field_d = null;
        if (param0 <= -45) {
          field_f = null;
          field_a = null;
          field_e = null;
          return;
        }
    }

    final void put(IntrusiveNode param0, long param1, int param2) {
        IntrusiveNode var5 = null;
        try {
          if (null != param0.field_a) {
            param0.unlink(true);
          }
          var5 = this.field_j[(int)((long)(this.field_i + param2) & param1)];
          param0.field_h = var5;
          param0.field_a = var5.field_a;
          param0.field_a.field_h = param0;
          param0.field_h.field_a = param0;
          param0.field_i = param1;
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "gh.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final Iterator iterator() {
        return (Iterator) ((Object) new IntrusiveNodeHashTableIterator(this));
    }

    private IntrusiveNodeHashTable() throws Throwable {
        throw new Error();
    }

    static {
        field_c = new int[]{0, 64, 256, 128};
        field_a = new LoginPacketMethod(3);
        field_b = "Name";
        field_e = new PrimaryNodeDeque();
        field_d = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
    }
}
