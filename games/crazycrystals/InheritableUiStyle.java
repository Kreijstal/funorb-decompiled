/*
 * Decompiled by CFR-JS 0.4.0.
 */
class InheritableUiStyle extends SharedExplosionResources {
    private RgbSprite[] field_T;
    private boolean field_X;
    private int field_N;
    private RgbSprite[] field_P;
    private int field_W;
    private String field_E;
    private int field_H;
    static boolean field_t;
    private int field_z;
    private RgbSprite field_U;
    private int field_s;
    private int field_Z;
    static ResourceArchive field_ab;
    private int field_q;
    private int field_F;
    private RgbSprite field_J;
    private int field_M;
    private boolean field_B;
    private RgbSprite[] field_O;
    private int field_x;
    private boolean field_p;
    private boolean field_R;
    private RgbSprite field_C;
    private RgbSprite field_S;
    private int field_I;
    private RgbSprite[] field_w;
    private boolean field_G;
    private int field_u;
    private int field_A;
    private int field_y;
    private RgbSprite field_K;
    private RgbSprite[] field_Y;
    private int field_V;
    private String field_v;
    private int field_D;
    private BitmapFont field_r;
    private int field_L;
    private boolean field_o;
    private int field_Q;

    public static void clearStaticReferences(byte param0) {
        field_ab = null;
        int var1 = -13 % ((-22 - param0) / 36);
    }

    private final void mergeDefinedPropertiesFrom(InheritableUiStyle param0, int param1) {
        RuntimeException stackIn_102_0 = null;
        StringBuilder stackIn_102_1 = null;
        String stackIn_103_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != null) {
            if (null != param0.field_E) {
              this.field_E = param0.field_E;
            }
            if (param0.field_V != -2147483648) {
              this.field_V = param0.field_V;
            }
            if (param0.field_z != -2147483648) {
              this.field_z = param0.field_z;
            }
            if (param0.field_P != null) {
              this.field_P = param0.field_P;
            }
            if (null != param0.field_C) {
              this.field_C = param0.field_C;
            }
            if (!param0.field_R) {
              this.field_R = param0.field_R;
            }
            if (param0.field_F != -2147483648) {
              this.field_F = param0.field_F;
            }
            if (param0.field_X) {
              this.field_X = param0.field_X;
            }
            if (param0.field_u != 0) {
              this.field_u = param0.field_u;
            }
            if (param0.field_y >= 0) {
              this.field_y = param0.field_y;
            }
            if (0 != param0.field_A) {
              this.field_A = param0.field_A;
            }
            if (null != param0.field_J) {
              this.field_J = param0.field_J;
            }
            if (-2147483648 != param0.field_Z) {
              this.field_Z = param0.field_Z;
            }
            if (0 <= param0.field_s) {
              this.field_s = param0.field_s;
            }
            if (param0.field_T != null) {
              this.field_T = param0.field_T;
            }
            if (param0.field_o) {
              this.field_o = param0.field_o;
            }
            if (param0.field_S != null) {
              this.field_S = param0.field_S;
            }
            if (param0.field_K != null) {
              this.field_K = param0.field_K;
            }
            if (param0.field_p) {
              this.field_p = param0.field_p;
            }
            if (param0.field_U != null) {
              this.field_U = param0.field_U;
            }
            if (param0.field_r != null) {
              this.field_r = param0.field_r;
            }
            if (param0.field_B) {
              this.field_B = param0.field_B;
            }
            if (null != param0.field_Y) {
              this.field_Y = param0.field_Y;
            }
            if (param0.field_G) {
              this.field_G = param0.field_G;
            }
            if (param0.field_W != 0) {
              this.field_W = param0.field_W;
            }
            if (-2147483648 != param0.field_N) {
              this.field_N = param0.field_N;
            }
            if (param0.field_I != 0) {
              this.field_I = param0.field_I;
            }
            if (param0.field_q != 256) {
              this.field_q = param0.field_q;
            }
            if (param0.field_Q >= 0) {
              this.field_Q = param0.field_Q;
            }
            if (null != param0.field_w) {
              this.field_w = param0.field_w;
            }
            if (param0.field_L != 0) {
              this.field_L = param0.field_L;
            }
            if (param0.field_M != 0) {
              this.field_M = param0.field_M;
            }
            if (param0.field_H >= 0) {
              this.field_H = param0.field_H;
            }
            if (param0.field_D != -2147483648) {
              this.field_D = param0.field_D;
            }
            if (param0.field_v != null) {
              this.field_v = param0.field_v;
            }
            if (param0.field_x != 0) {
              this.field_x = param0.field_x;
            }
            if (null != param0.field_O) {
              this.field_O = param0.field_O;
            }
          }
          if (param1 != 2147483647) {
            InheritableUiStyle.clearStaticReferences((byte) 15);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_102_0 = var3;
          stackIn_102_1 = new StringBuilder().append("dj.J(");
          if (param0 == null) {
            stackIn_103_2 = "null";
          } else {
            stackIn_103_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_102_0), ((StringBuilder) (Object) stackIn_102_1).append(stackIn_103_2).append(',').append(param1).append(')').toString());
        }
    }

    InheritableUiStyle(long param0, InheritableUiStyle param1) {
        this(param0, param1, 0, 0, 0, 0, (String) null);
    }

    private InheritableUiStyle(long param0, InheritableUiStyle param1, int param2, int param3, int param4, int param5, String param6) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_N = -2147483648;
        this.field_z = -2147483648;
        this.field_F = -2147483648;
        this.field_R = true;
        this.field_s = -1;
        this.field_B = false;
        this.field_Z = -2147483648;
        this.field_V = -2147483648;
        this.field_H = -1;
        this.field_y = -1;
        this.field_D = -2147483648;
        this.field_q = 256;
        this.field_Q = -1;
        try {
          this.field_e = param0;
          this.mergeDefinedPropertiesFrom(param1, 2147483647);
          if (param6 != null) {
            this.field_v = param6;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("dj.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
        field_t = false;
    }
}
