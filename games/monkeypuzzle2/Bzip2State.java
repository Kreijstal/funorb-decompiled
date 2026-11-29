/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class Bzip2State {
    int[] field_v;
    byte[] field_h;
    int field_F;
    byte[] field_b;
    byte[] field_l;
    int field_I;
    int field_p;
    int field_B;
    byte[][] field_C;
    int[][] field_k;
    int field_c;
    int field_g;
    int[][] field_a;
    int field_q;
    int field_n;
    boolean[] field_j;
    int field_z;
    byte[] field_G;
    byte[] field_d;
    static int field_f;
    int field_i;
    byte field_H;
    static int field_u;
    boolean[] field_o;
    byte[] field_y;
    int field_t;
    int[][] field_x;
    int field_w;
    int field_m;
    int[] field_s;
    int field_A;
    static Sprite[] field_D;
    int[] field_r;
    int field_E;
    int[] field_e;

    public static void resetStaticState(int param0) {
        field_D = null;
        if (param0 != 0) {
          field_f = -53;
        }
    }

    final static void reloadAppletPage(java.applet.Applet param0, int param1) {
        try {
          String var2 = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          int var3 = 0;
          String var4 = null;
          int var5 = 0;
          java.net.URL var6 = null;
          RuntimeException stackIn_8_0 = null;
          StringBuilder stackIn_8_1 = null;
          String stackIn_9_2 = null;
          Throwable decompiledCaughtException = null;
          String var4Lifetime1;
          String var4Lifetime2;
          try {
            try {
              var2 = param0.getDocumentBase().getFile();
              var4 = var2;
              var4Lifetime1 = var2;
              var3 = var2.indexOf('?');
              var5 = -55 / ((param1 + 23) / 46);
              var4Lifetime2 = "reload.ws";
              if (0 <= var3) {
                var4Lifetime2 = var4Lifetime2 + var2.substring(var3);
              }
              var6 = new java.net.URL(param0.getCodeBase(), var4Lifetime2);
              param0.getAppletContext().showDocument(NanoFrameTimer.applyAppletContextToNavigationUrl(param0, (byte) 97, var6), "_self");
              return;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
              return;
            }
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_8_0 = var2_ref2;
            stackIn_8_1 = new StringBuilder().append("l.B(");
            if (param0 == null) {
              stackIn_9_2 = "null";
            } else {
              stackIn_9_2 = "{...}";
            }
            throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    Bzip2State() {
        this.field_g = 0;
        this.field_C = new byte[6][258];
        this.field_b = new byte[256];
        this.field_a = new int[6][258];
        this.field_j = new boolean[256];
        this.field_d = new byte[18002];
        this.field_h = new byte[4096];
        this.field_o = new boolean[16];
        this.field_y = new byte[18002];
        this.field_n = 0;
        this.field_v = new int[16];
        this.field_x = new int[6][258];
        this.field_s = new int[256];
        this.field_r = new int[257];
        this.field_e = new int[6];
        this.field_k = new int[6][258];
    }

    static {
    }
}
