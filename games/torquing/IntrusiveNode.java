/*
 * Decompiled by CFR-JS 0.4.0.
 */
class IntrusiveNode {
    IntrusiveNode next;
    static String field_i;
    long key;
    static AccountConnectionPhase field_c;
    static int field_g;
    IntrusiveNode previous;
    static int field_d;
    static int[] field_b;
    static MeshVertexCapacitySupport field_a;

    final static void writeUpdateHandshakeHeader(int param0, int param1, int param2, PacketBuffer param3, int param4) {
        try {
          param3.writeByte(90, 12);
          param3.writeShort(17, 124);
          param3.writeShort(param2, 120);
          param3.writeShort(param4, 71);
          param3.writeByte(90, param0);
          if (param1 <= 94) {
            PacketBuffer var6 = (PacketBuffer) null;
            IntrusiveNode.writeUpdateHandshakeHeader(-127, 58, -29, (PacketBuffer) null, -68);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "q.GB(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ')');
        }
    }

    final void unlink(int obfuscationGuard) {
        if (null == this.next) {
          return;
        }
        if (obfuscationGuard == 0) {
          this.next.previous = this.previous;
          this.previous.next = this.next;
          this.next = null;
          this.previous = null;
          return;
        }
        this.previous = (IntrusiveNode) null;
        this.next.previous = this.previous;
        this.previous.next = this.next;
        this.next = null;
        this.previous = null;
    }

    final boolean isLinked(int param0) {
        if (this.next == null) {
          return false;
        }
        if (param0 != 17) {
          return true;
        }
        return true;
    }

    public static void clearIntrusiveNodeStatics(byte param0) {
        field_b = null;
        field_i = null;
        field_c = null;
        field_a = null;
        if (param0 != 92) {
          PacketBuffer var2 = (PacketBuffer) null;
          IntrusiveNode.writeUpdateHandshakeHeader(81, 94, -8, (PacketBuffer) null, -107);
        }
    }

    static {
        field_i = "<col=2>No animals were harmed in the making of this game.</col>";
        field_g = 0;
        field_d = 0;
        field_c = new AccountConnectionPhase();
        field_a = new MeshVertexCapacitySupport();
    }
}
