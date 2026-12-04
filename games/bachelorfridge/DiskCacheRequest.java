/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheRequest extends ArchiveRequest {
    SectorCacheStore field_w;
    int field_v;
    static LoginIdentifierType field_u;
    static UiComponent[] field_s;
    static boolean field_x;
    byte[] field_t;

    final byte[] getData(byte param0) {
        if (this.field_n) {
          throw new RuntimeException();
        }
        if (param0 == -65) {
          return this.field_t;
        }
        this.field_v = 0;
        return this.field_t;
    }

    public static void releaseStatics(int param0) {
        field_s = null;
        field_u = null;
        int var1 = -13 / ((40 - param0) / 62);
    }

    final int getProgressPercent(int param0) {
        if (param0 != -6298) {
          return 65;
        }
        if (this.field_n) {
          return 0;
        }
        return 100;
    }

    DiskCacheRequest() {
    }

    static {
        field_u = new LoginIdentifierType("email");
    }
}
