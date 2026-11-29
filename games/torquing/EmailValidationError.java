/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class EmailValidationError {
    static int field_f;
    static IntrusiveDeque field_a;
    static int field_d;
    static int[] field_b;
    static ResourceArchive field_c;
    static int field_e;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void sendHighscoreSubmission(HighscoreSubmission param0, int param1, int param2) {
        IsaacPacketBuffer var7 = null;
        IsaacPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = Torquing.field_u;
        try {
          var7 = OutgoingPacketState.field_d;
          var8 = var7;
          var8.writeCipheredOpcode(91, param2);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(90, param1);
          var8.writeShort(param0.field_q, 118);
          var8.writeShort(param0.field_n, param1 ^ 58);
          var8.writeShort(param0.field_m, 88);
          var8.writeInt((byte) 60, param0.field_p);
          var8.writeInt((byte) 60, param0.field_r);
          var8.writeInt((byte) 60, param0.field_o);
          var8.writeInt((byte) 60, param0.field_j);
          var8.writeByte(90, param0.field_k.length);
          for (var5 = 0; var5 < param0.field_k.length; var5++) {
            var7.writeInt((byte) 60, param0.field_k[var5]);
          }
          var8.appendCrc32(var4, true);
          var8.backpatchByteLength((byte) 48, var8.position - var4);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "bp.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (param0) {
          return;
        }
        field_a = null;
        field_c = null;
    }

    final static void pushRasterState(byte param0) {
        RasterState var1 = (RasterState) (ThemedButtonRenderer.field_t.removeFirst((byte) -77));
        if (param0 >= -42) {
          EmailValidationError.clearStaticReferences(false);
        }
        if (var1 == null) {
          var1 = new RasterState();
        }
        var1.captureRasterState(SoftwareRasterizer.field_e, SoftwareRasterizer.field_c, SoftwareRasterizer.field_h, SoftwareRasterizer.field_d, SoftwareRasterizer.field_j, SoftwareRasterizer.field_a, SoftwareRasterizer.field_k, 17830);
        RasterStateStack.field_a.addFirst((byte) 54, var1);
    }

    static {
        field_a = new IntrusiveDeque();
        field_d = 4;
        field_b = new int[]{28, 28, 112, 397, 421, 0, 156, 156, 156, 156, 56, 156};
    }
}
