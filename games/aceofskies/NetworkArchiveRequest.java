/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NetworkArchiveRequest extends ArchiveRequest {
    int field_x;
    static String[] field_v;
    byte field_z;
    static ModelMeshGeometry[] field_y;
    static int field_w;
    PacketBuffer field_u;

    final byte[] getData(boolean param0) {
        if (!param0) {
          return (byte[]) null;
        }
        if (this.field_p) {
          throw new RuntimeException();
        }
        if (this.field_u.position >= -this.field_z + this.field_u.payload.length) {
          return this.field_u.payload;
        }
        throw new RuntimeException();
    }

    public static void clearStaticReferences(byte param0) {
        field_v = null;
        field_y = null;
        if (param0 <= 74) {
          NetworkArchiveRequest.clearStaticReferences((byte) -48);
        }
    }

    final int getProgressPercent(int param0) {
        if (null == this.field_u) {
          return 0;
        }
        if (param0 == 21513) {
          return 100 * this.field_u.position / (this.field_u.payload.length - this.field_z);
        }
        return 115;
    }

    NetworkArchiveRequest() {
    }

    static {
        field_w = 480;
    }
}
