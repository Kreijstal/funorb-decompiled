/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class IntrusiveNodeHashTableIterator implements Iterator {
    private IntrusiveNode field_c;
    static ResourceArchive field_f;
    static String field_d;
    private IntrusiveNode field_e;
    private int field_b;
    private IntrusiveNodeHashTable field_a;

    final static void applyDisplayBrightness(byte param0) {
        TriangleRasterizer.setRandomizedGamma(ProgressAndSpriteArchiveSupport.getDisplayGamma(true));
        if (param0 >= -104) {
          IntrusiveNodeHashTableIterator.clearStaticReferences((byte) -125);
          Quaternion.field_h = 512;
          return;
        }
        Quaternion.field_h = 512;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        int var1 = -23 % ((-24 - param0) / 53);
        field_f = null;
    }

    public final void remove() {
        if (null == this.field_c) {
          throw new IllegalStateException();
        }
        this.field_c.unlink(true);
        this.field_c = null;
    }

    public final boolean hasNext() {
        int fieldTemp$0 = 0;
        int var2;
        var2 = Confined.field_J ? 1 : 0;
        if (this.field_e != this.field_a.field_j[-1 + this.field_b]) {
          return true;
        }
        while (this.field_a.field_i > this.field_b) {
          fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          if (this.field_a.field_j[fieldTemp$0].field_h != this.field_a.field_j[-1 + this.field_b]) {
            this.field_e = this.field_a.field_j[this.field_b - 1].field_h;
            return true;
          }
          this.field_e = this.field_a.field_j[-1 + this.field_b];
        }
        return false;
    }

    private final void reset(int param0) {
        this.field_c = null;
        this.field_e = this.field_a.field_j[0].field_h;
        this.field_b = param0;
    }

    IntrusiveNodeHashTableIterator(IntrusiveNodeHashTable param0) {
        this.field_c = null;
        try {
          this.field_a = param0;
          this.reset(1);
        } catch (RuntimeException runtimeException) {
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) runtimeException), "o.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final Object next() {
        int fieldTemp$0 = 0;
        IntrusiveNode var1;
        int var2;
        var2 = Confined.field_J ? 1 : 0;
        if (this.field_a.field_j[-1 + this.field_b] != this.field_e) {
          var1 = this.field_e;
          this.field_c = var1;
          this.field_e = var1.field_h;
          return var1;
        }
        do {
          if (this.field_a.field_i <= this.field_b) {
            return null;
          }
          fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          var1 = this.field_a.field_j[fieldTemp$0].field_h;
        } while (this.field_a.field_j[this.field_b - 1] == var1);
        this.field_e = var1.field_h;
        this.field_c = var1;
        return var1;
    }

    static {
        field_d = "Log in";
    }
}
