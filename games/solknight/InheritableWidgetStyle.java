/*
 * Decompiled by CFR-JS 0.4.0.
 */
class InheritableWidgetStyle extends ComboAndScoreRowState {
    private int field_E;
    private int field_K;
    private Sprite[] field_fb;
    private int field_p;
    private int field_q;
    private int field_G;
    private int field_V;
    private boolean field_bb;
    private int field_F;
    private int field_Q;
    private int field_R;
    private int field_v;
    private int field_y;
    private int field_r;
    private boolean field_M;
    private Sprite field_H;
    static ClientProtocolPhaseAndLevelState field_Y;
    private String field_O;
    private Sprite[] field_eb;
    private BitmapFont field_P;
    private Sprite field_N;
    private Sprite field_z;
    private Sprite field_D;
    private boolean field_Z;
    private int field_C;
    private boolean field_S;
    private Sprite[] field_T;
    private boolean field_A;
    static Sprite field_x;
    private Sprite[] field_X;
    private int field_cb;
    private int field_w;
    private boolean field_ab;
    static String field_I;
    static int field_s;
    private String field_L;
    private int field_B;
    private int field_J;
    private Sprite[] field_u;
    private int field_U;
    static int field_db;
    private Sprite field_W;
    static int field_t;

    private final void inheritDefinedStyleProperties(int param0, InheritableWidgetStyle param1) {
        RuntimeException stackIn_98_0 = null;
        StringBuilder stackIn_98_1 = null;
        String stackIn_99_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != 27759) {
            InheritableWidgetStyle.resetStaticState(100);
          }
          if (param1 != null) {
            if (!param1.field_Z) {
              this.field_Z = param1.field_Z;
            }
            if (null != param1.field_H) {
              this.field_H = param1.field_H;
            }
            if (param1.field_v != 0) {
              this.field_v = param1.field_v;
            }
            if (param1.field_G != -2147483648) {
              this.field_G = param1.field_G;
            }
            if (param1.field_ab) {
              this.field_ab = param1.field_ab;
            }
            if (param1.field_q >= 0) {
              this.field_q = param1.field_q;
            }
            if (null != param1.field_O) {
              this.field_O = param1.field_O;
            }
            if (param1.field_M) {
              this.field_M = param1.field_M;
            }
            if (null != param1.field_X) {
              this.field_X = param1.field_X;
            }
            if (param1.field_N != null) {
              this.field_N = param1.field_N;
            }
            if (0 != param1.field_F) {
              this.field_F = param1.field_F;
            }
            if (param1.field_p != 0) {
              this.field_p = param1.field_p;
            }
            if (0 != param1.field_E) {
              this.field_E = param1.field_E;
            }
            if (param1.field_w >= 0) {
              this.field_w = param1.field_w;
            }
            if (param1.field_bb) {
              this.field_bb = param1.field_bb;
            }
            if (param1.field_u != null) {
              this.field_u = param1.field_u;
            }
            if (null != param1.field_fb) {
              this.field_fb = param1.field_fb;
            }
            if (param1.field_cb != -2147483648) {
              this.field_cb = param1.field_cb;
            }
            if (null != param1.field_D) {
              this.field_D = param1.field_D;
            }
            if (param1.field_A) {
              this.field_A = param1.field_A;
            }
            if (param1.field_V != -2147483648) {
              this.field_V = param1.field_V;
            }
            if (param1.field_K != 0) {
              this.field_K = param1.field_K;
            }
            if (256 != param1.field_R) {
              this.field_R = param1.field_R;
            }
            if (param1.field_P != null) {
              this.field_P = param1.field_P;
            }
            if (param1.field_J >= 0) {
              this.field_J = param1.field_J;
            }
            if (param1.field_S) {
              this.field_S = param1.field_S;
            }
            if (param1.field_T != null) {
              this.field_T = param1.field_T;
            }
            if (param1.field_r >= 0) {
              this.field_r = param1.field_r;
            }
            if (param1.field_U != -2147483648) {
              this.field_U = param1.field_U;
            }
            if (param1.field_Q != 0) {
              this.field_Q = param1.field_Q;
            }
            if (param1.field_B != -2147483648) {
              this.field_B = param1.field_B;
            }
            if (param1.field_eb != null) {
              this.field_eb = param1.field_eb;
            }
            if (param1.field_z != null) {
              this.field_z = param1.field_z;
            }
            if (param1.field_C != -2147483648) {
              this.field_C = param1.field_C;
            }
            if (0 != param1.field_y) {
              this.field_y = param1.field_y;
            }
            if (null != param1.field_L) {
              this.field_L = param1.field_L;
            }
            if (null != param1.field_W) {
              this.field_W = param1.field_W;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_98_0 = var3;
          stackIn_98_1 = new StringBuilder().append("jj.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_99_2 = "null";
          } else {
            stackIn_99_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_98_0), ((StringBuilder) (Object) stackIn_98_1).append(stackIn_99_2).append(')').toString());
        }
    }

    InheritableWidgetStyle(long param0, InheritableWidgetStyle param1) {
        this(param0, param1, 0, 0, 0, 0, (String) null);
    }

    public static void resetStaticState(int param0) {
        field_I = null;
        if (param0 != 0) {
          field_db = -36;
        }
        field_x = null;
        field_Y = null;
    }

    private InheritableWidgetStyle(long param0, InheritableWidgetStyle param1, int param2, int param3, int param4, int param5, String param6) {
        this.field_G = -2147483648;
        this.field_r = -1;
        this.field_q = -1;
        this.field_ab = false;
        this.field_V = -2147483648;
        this.field_cb = -2147483648;
        this.field_Z = true;
        this.field_w = -1;
        this.field_B = -2147483648;
        this.field_R = 256;
        this.field_U = -2147483648;
        this.field_C = -2147483648;
        this.field_J = -1;
        try {
          this.key = param0;
          this.inheritDefinedStyleProperties(27759, param1);
          if (param6 != null) {
            this.field_L = param6;
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "jj.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + (param6 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_Y = new ClientProtocolPhaseAndLevelState();
        field_I = "FINAL SCORE: <%0>";
    }
}
