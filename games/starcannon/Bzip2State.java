/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int field_s;
    int[][] field_d;
    byte[] field_m;
    int field_x;
    static String field_v;
    int[] field_F;
    int field_t;
    int field_z;
    int[][] field_p;
    int field_l;
    static int field_a;
    int field_j;
    int field_E;
    int field_c;
    int[] field_u;
    boolean[] field_y;
    byte[] field_I;
    static ResourceArchive field_k;
    byte[] field_D;
    int[] field_n;
    int field_g;
    byte[] field_G;
    byte[][] field_B;
    byte[] field_q;
    byte field_H;
    byte[] field_f;
    int field_o;
    int field_i;
    boolean[] field_C;
    int[] field_e;
    int field_r;
    int[][] field_w;
    int field_b;
    int field_A;
    int field_h;

    final static int multiplyFixed16(int param0, int param1, byte param2) {
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (param2 <= -38) {
          var3 = param0 >> 16;
          var4 = param0 & 65535;
          var5 = param1 >> 16;
          var6 = 65535 & param1;
          return (var4 * var6 >> 16) + (var4 * var5 + param1 * var3);
        }
        Bzip2State.clearStaticReferences(-8);
        var3Lifetime1 = param0 >> 16;
        var4Lifetime1 = param0 & 65535;
        var5Lifetime1 = param1 >> 16;
        var6Lifetime1 = 65535 & param1;
        return (var4Lifetime1 * var6Lifetime1 >> 16) + (var4Lifetime1 * var5Lifetime1 + param1 * var3Lifetime1);
    }

    public static void clearStaticReferences(int param0) {
        field_k = null;
        field_v = null;
        if (param0 != -4918) {
          field_v = (String) null;
        }
    }

    final static boolean pollLengthPrefixedPacket(boolean param0) {
        if (param0) {
          return true;
        }
        if (SpriteBackedWidgetStyle.field_g == -1) {
          if (!NetworkGameClient.pollIncomingPacketBytes(126, 1)) {
            return false;
          }
          SpriteBackedWidgetStyle.field_g = RichTextLayout.field_p.readUnsignedByte(7909);
          RichTextLayout.field_p.position = 0;
        }
        if (-2 != SpriteBackedWidgetStyle.field_g) {
          return NetworkGameClient.pollIncomingPacketBytes(125, SpriteBackedWidgetStyle.field_g);
        }
        if (NetworkGameClient.pollIncomingPacketBytes(125, 2)) {
          SpriteBackedWidgetStyle.field_g = RichTextLayout.field_p.readUnsignedShort(-1174051992);
          RichTextLayout.field_p.position = 0;
          return NetworkGameClient.pollIncomingPacketBytes(125, SpriteBackedWidgetStyle.field_g);
        }
        return false;
    }

    Bzip2State() {
        this.field_p = new int[6][258];
        this.field_I = new byte[256];
        this.field_u = new int[16];
        this.field_F = new int[6];
        this.field_j = 0;
        this.field_C = new boolean[256];
        this.field_f = new byte[18002];
        this.field_n = new int[257];
        this.field_B = new byte[6][258];
        this.field_D = new byte[4096];
        this.field_r = 0;
        this.field_e = new int[256];
        this.field_q = new byte[18002];
        this.field_d = new int[6][258];
        this.field_y = new boolean[16];
        this.field_w = new int[6][258];
    }

    static {
        field_v = "Go Back";
        field_a = 0;
    }
}
