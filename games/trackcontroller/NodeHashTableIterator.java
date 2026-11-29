/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class NodeHashTableIterator implements Iterator {
    static int field_c;
    private IterableNodeHashTable field_a;
    static String field_f;
    private int field_b;
    private IntrusiveNode field_d;
    private IntrusiveNode field_g;
    static int field_e;

    public final boolean hasNext() {
        int fieldTemp$0 = 0;
        int var2;
        var2 = TrackController.field_F ? 1 : 0;
        if (this.field_g != this.field_a.field_c[this.field_b - 1]) {
          return true;
        }
        while (true) {
          if (this.field_a.field_a <= this.field_b) {
            return false;
          }
          fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          if (this.field_a.field_c[fieldTemp$0].next == this.field_a.field_c[-1 + this.field_b]) {
            this.field_g = this.field_a.field_c[this.field_b - 1];
            continue;
          }
          break;
        }
        this.field_g = this.field_a.field_c[-1 + this.field_b].next;
        return true;
    }

    public final void remove() {
        if (null == this.field_d) {
          throw new IllegalStateException();
        }
        this.field_d.unlink(-98);
        this.field_d = null;
    }

    final static void writeEncryptedCredentialPayload(java.math.BigInteger param0, PacketBuffer param1, java.math.BigInteger param2, int param3, PacketBuffer param4) {
        try {
          MidiVoice.writeEncryptedCredentialBlock(param2, param0, param4.position, param4.payload, param3, (byte) 77, param1);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ee.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ')');
        }
    }

    private final void reset(byte param0) {
        this.field_g = this.field_a.field_c[0].next;
        this.field_b = 1;
        this.field_d = null;
        int var2 = 80 / ((param0 - 7) / 59);
    }

    public final Object next() {
        int fieldTemp$0 = 0;
        int var2;
        IntrusiveNode var3;
        IntrusiveNode var4;
        var2 = TrackController.field_F ? 1 : 0;
        if (this.field_g != this.field_a.field_c[-1 + this.field_b]) {
          var4 = this.field_g;
          this.field_g = var4.next;
          this.field_d = var4;
          return var4;
        }
        do {
          if (this.field_b >= this.field_a.field_a) {
            return null;
          }
          fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          var3 = this.field_a.field_c[fieldTemp$0].next;
        } while (var3 == this.field_a.field_c[-1 + this.field_b]);
        this.field_g = var3.next;
        this.field_d = var3;
        return var3;
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, byte param2) {
        int var6 = TrackController.field_F ? 1 : 0;
        Sprite var7 = new Sprite(param1, param1);
        Sprite var3 = var7;
        int var4 = 0;
        int var5 = -14 / ((param2 - 55) / 41);
        while (var3.pixels.length > var4) {
          var7.pixels[var4] = param0;
          var4++;
        }
        return var3;
    }

    NodeHashTableIterator(IterableNodeHashTable param0) {
        this.field_d = null;
        try {
          this.field_a = param0;
          this.reset((byte) 73);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "ee.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearConnectionPromptReference(int param0) {
        if (param0 == 31399) {
          field_f = null;
          return;
        }
        PacketBuffer var2 = (PacketBuffer) null;
        NodeHashTableIterator.writeEncryptedCredentialPayload((java.math.BigInteger) null, (PacketBuffer) null, (java.math.BigInteger) null, -9, (PacketBuffer) null);
        field_f = null;
    }

    static {
        field_e = 0;
    }
}
