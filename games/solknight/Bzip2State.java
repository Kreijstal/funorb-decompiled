/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    boolean[] field_u;
    int field_s;
    int[] field_j;
    int field_m;
    int field_E;
    int field_c;
    int[] field_h;
    int field_f;
    byte[] field_k;
    static String field_o;
    boolean[] field_J;
    int[][] field_y;
    int[][] field_b;
    static Sprite field_n;
    byte[][] field_D;
    static Sprite field_p;
    byte[] field_v;
    byte[] field_z;
    int field_C;
    int field_t;
    int field_w;
    byte[] field_A;
    static RasterBuffer field_e;
    int field_g;
    int field_K;
    int field_H;
    int field_l;
    int[] field_I;
    byte[] field_d;
    int field_q;
    int[] field_r;
    int[][] field_B;
    int field_F;
    int field_G;
    static int field_x;
    byte field_a;
    byte[] field_i;

    final static byte[] readLocalizedGameTextBytes(byte param0, String param1) {
        RuntimeException var2 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == -2) {
            stackIn_4_0 = TextArchiveAndMouseSupport.field_a.getFileByName(4, "", param1);
            return stackIn_4_0;
          }
          stackIn_2_0 = (byte[]) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("hj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static boolean isUsernameLookupPending(boolean param0) {
        if (!param0) {
          return false;
        }
        return ContentTransitionDialog.field_Z == PacketBuffer.field_i ? true : false;
    }

    public static void clearStaticReferences(byte param0) {
        field_n = null;
        field_o = null;
        if (param0 != -37) {
          return;
        }
        field_p = null;
        field_e = null;
    }

    final static DefaultTextWidgetRenderer getDefaultLabelRenderer(byte param0) {
        if (null == PendingAchievementNotice.field_i) {
          PendingAchievementNotice.field_i = new DefaultTextWidgetRenderer(SecondaryNodeHashTable.field_g, 20, 0, 0, 0, 11579568, -1, 0, 0, SecondaryNodeHashTable.field_g.field_F, -1, 2147483647, true);
          if (param0 >= -58) {
            field_e = (RasterBuffer) null;
            return PendingAchievementNotice.field_i;
          }
          return PendingAchievementNotice.field_i;
        }
        if (param0 < -58) {
          return PendingAchievementNotice.field_i;
        }
        field_e = (RasterBuffer) null;
        return PendingAchievementNotice.field_i;
    }

    Bzip2State() {
        this.field_j = new int[256];
        this.field_J = new boolean[256];
        this.field_y = new int[6][258];
        this.field_b = new int[6][258];
        this.field_u = new boolean[16];
        this.field_z = new byte[256];
        this.field_k = new byte[4096];
        this.field_A = new byte[18002];
        this.field_I = new int[257];
        this.field_h = new int[16];
        this.field_r = new int[6];
        this.field_w = 0;
        this.field_D = new byte[6][258];
        this.field_F = 0;
        this.field_i = new byte[18002];
        this.field_B = new int[6][258];
    }

    static {
        field_o = "Name is available";
    }
}
