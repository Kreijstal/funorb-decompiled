/*
 * Decompiled by CFR-JS 0.4.0.
 */
class WidgetStyleProperties extends MineHintTimingNode {
    private int field_A;
    private Sprite[] field_gb;
    private boolean field_G;
    private Sprite field_S;
    private Sprite field_V;
    private Sprite[] field_M;
    private Sprite[] field_ib;
    private int field_R;
    private int field_w;
    private Sprite[] field_T;
    private int field_N;
    private boolean field_D;
    private int field_jb;
    private int field_K;
    private int field_O;
    private BitmapFont field_U;
    private int field_bb;
    private int field_db;
    private Sprite[] field_E;
    private int field_ab;
    private int field_eb;
    private String field_C;
    private int field_Y;
    private int field_Z;
    private boolean field_hb;
    private int field_y;
    private String field_L;
    private Sprite field_P;
    private int field_cb;
    private boolean field_lb;
    private Sprite field_I;
    private int field_x;
    private int field_z;
    private int field_X;
    private boolean field_fb;
    private boolean field_B;
    private Sprite field_Q;
    static LoginCredentialKind field_H;
    static String field_W;
    static String[] field_J;
    static int field_F;
    static boolean[] field_mb;
    static String[] field_kb;

    private final void applyDefinedStyleProperties(WidgetStyleProperties param0, int param1) {
        RuntimeException stackIn_103_0 = null;
        StringBuilder stackIn_103_1 = null;
        String stackIn_104_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 != null) {
            if (-2147483648 != param0.field_Z) {
              this.field_Z = param0.field_Z;
            }
            if (param0.field_O != 0) {
              this.field_O = param0.field_O;
            }
            if (null != param0.field_E) {
              this.field_E = param0.field_E;
            }
            if (null != param0.field_ib) {
              this.field_ib = param0.field_ib;
            }
            if (null != param0.field_P) {
              this.field_P = param0.field_P;
            }
            if (0 <= param0.field_z) {
              this.field_z = param0.field_z;
            }
            if (param0.field_A != 0) {
              this.field_A = param0.field_A;
            }
            if (null != param0.field_Q) {
              this.field_Q = param0.field_Q;
            }
            if (null != param0.field_T) {
              this.field_T = param0.field_T;
            }
            if (param0.field_eb != -2147483648) {
              this.field_eb = param0.field_eb;
            }
            if (null != param0.field_C) {
              this.field_C = param0.field_C;
            }
            if (param0.field_jb != -2147483648) {
              this.field_jb = param0.field_jb;
            }
            if (param0.field_lb) {
              this.field_lb = param0.field_lb;
            }
            if (null != param0.field_V) {
              this.field_V = param0.field_V;
            }
            if (null != param0.field_M) {
              this.field_M = param0.field_M;
            }
            if (param0.field_fb) {
              this.field_fb = param0.field_fb;
            }
            if (param0.field_Y != -2147483648) {
              this.field_Y = param0.field_Y;
            }
            if (param0.field_L != null) {
              this.field_L = param0.field_L;
            }
            if (param0.field_db != 0) {
              this.field_db = param0.field_db;
            }
            if (0 <= param0.field_R) {
              this.field_R = param0.field_R;
            }
            if (param0.field_gb != null) {
              this.field_gb = param0.field_gb;
            }
            if (param0.field_x != 256) {
              this.field_x = param0.field_x;
            }
            if (param0.field_K != -2147483648) {
              this.field_K = param0.field_K;
            }
            if (param0.field_U != null) {
              this.field_U = param0.field_U;
            }
            if (null != param0.field_S) {
              this.field_S = param0.field_S;
            }
            if (param0.field_bb != 0) {
              this.field_bb = param0.field_bb;
            }
            if (null != param0.field_I) {
              this.field_I = param0.field_I;
            }
            if (param0.field_D) {
              this.field_D = param0.field_D;
            }
            if (param0.field_X != -2147483648) {
              this.field_X = param0.field_X;
            }
            if (!param0.field_B) {
              this.field_B = param0.field_B;
            }
            if (param0.field_y >= 0) {
              this.field_y = param0.field_y;
            }
            if (param0.field_G) {
              this.field_G = param0.field_G;
            }
            if (param0.field_hb) {
              this.field_hb = param0.field_hb;
            }
            if (0 <= param0.field_N) {
              this.field_N = param0.field_N;
            }
            if (param0.field_w != 0) {
              this.field_w = param0.field_w;
            }
            if (param0.field_cb != 0) {
              this.field_cb = param0.field_cb;
            }
            if (param0.field_ab != 0) {
              this.field_ab = param0.field_ab;
            }
          }
          if (param1 != -1) {
            field_kb = (String[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_103_0 = var3;
          stackIn_103_1 = new StringBuilder().append("fd.G(");
          if (param0 == null) {
            stackIn_104_2 = "null";
          } else {
            stackIn_104_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_103_0), ((StringBuilder) (Object) stackIn_103_1).append(stackIn_104_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void returnFromAccountCreationToLogin(boolean param0) {
        String var1 = null;
        if (MusicPatchPcmStream.field_B) {
          if (LoginMethodPreference.field_h != null) {
            LoginMethodPreference.field_h.closeDialog(2121792);
          }
          var1 = LoginCredentials.getAccountIdentifierWithFallback(105);
          MidiPcmStream.field_D = new LoginPanel(var1, (String) null, param0, false, false);
          AccountDialogHostState.field_b.showDialog(1, ActiveDialogState.field_a);
          ActiveDialogState.field_a.replaceContent((byte) -127, (UiWidget) (MidiPcmStream.field_D));
          ActiveDialogState.field_a.finishResize(24619);
          return;
        }
        throw new IllegalStateException();
    }

    WidgetStyleProperties(long param0, WidgetStyleProperties param1) {
        this(param0, param1, 0, 0, 0, 0, (String) null);
    }

    final static void updateStartupLogoRotation(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = MinerDisturbance.field_ab;
        var2 = 0;
        var3 = LoadingProgressSupport.field_x;
        if (5 > var3) {
          var2 = 8192 * (var3 * var3) / 1100;
        } else {
          if (var3 < 105) {
            var2 = (16384 * var3 - 40960) / 220;
          } else {
            if (var3 < 120) {
              var3 = 120 - var3;
              var2 = 8192 - 8192 * (var3 * var3) / 3300;
            }
          }
        }
        var4 = 1;
        var5 = 0;
        if (3 == param1) {
          var4 = -1;
        }
        if (param1 == 1) {
          var5 = 1;
        }
        if (param1 == 4) {
          var4 = 1;
          var5 = 1;
        }
        if (param1 == 5) {
          var4 = -1;
          var5 = 1;
        }
        if (param1 == 6) {
          var4 = 1;
          var5 = -1;
        }
        if (param0 != 3300) {
          field_mb = (boolean[]) null;
        }
        if (param1 == 7 ||
          param1 == 8) {
          var5 = -1;
          var4 = -1;
        }
        if (11 == param1) {
          var4 = -1;
        }
        if (param1 == 12) {
          var5 = -1;
          var4 = -1;
        }
        if (param1 == 13) {
          var4 = 1;
          var5 = -1;
        }
        if (param1 == 14) {
          var4 = -1;
          var5 = 1;
        }
        if (param1 == 15) {
          var5 = 1;
          var4 = 1;
        }
        PlaceEffluviumOreEditorTool.field_d = MineDepthProfile.buildFixedPointRotationMatrix(var4 * var2, var5 * var2, 127);
    }

    public static void releaseDeclaredStaticReferences(int param0) {
        if (param0 != -257) {
          return;
        }
        field_W = null;
        field_H = null;
        field_kb = null;
        field_mb = null;
        field_J = null;
    }

    final static MineDepthProfile getMineDepthProfile(int param0, int param1, int param2) {
        if (DequeWidgetContainer.field_H[param0].length > param2) {
          if (param1 != -1) {
            WidgetStyleProperties.updateStartupLogoRotation(93, 0);
          }
          return DequeWidgetContainer.field_H[param0][param2];
        }
        return null;
    }

    private WidgetStyleProperties(long param0, WidgetStyleProperties param1, int param2, int param3, int param4, int param5, String param6) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_jb = -2147483648;
        this.field_R = -1;
        this.field_N = -1;
        this.field_D = false;
        this.field_y = -1;
        this.field_K = -2147483648;
        this.field_Y = -2147483648;
        this.field_Z = -2147483648;
        this.field_eb = -2147483648;
        this.field_x = 256;
        this.field_X = -2147483648;
        this.field_z = -1;
        this.field_B = true;
        try {
          this.field_d = param0;
          this.applyDefinedStyleProperties(param1, -1);
          if (param6 != null) {
            this.field_C = param6;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("fd.<init>(").append(param0).append(',');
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
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    static {
        field_H = new LoginCredentialKind(0);
        field_W = "Click on the top of the map to collapse or expand it.";
        field_F = 0;
        field_J = new String[16];
        field_mb = new boolean[21];
        field_mb[18] = true;
        field_mb[20] = true;
        field_mb[19] = true;
        field_mb[16] = true;
        field_mb[15] = true;
        field_mb[17] = true;
        field_kb = new String[]{"Chart your progress through the volcano on this magic map. Essential for those with an interest in getting out.", "Don't get lost, get this map! It will keep track of where you have been and make getting out a lot easier."};
    }
}
