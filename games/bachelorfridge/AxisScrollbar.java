/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AxisScrollbar extends UiComponent {
    private UiComponent field_Fb;
    private int field_Ab;
    private UiComponent field_zb;
    private boolean field_vb;
    static Sprite field_xb;
    private UiComponent field_Eb;
    private UiComponent field_wb;
    private UiComponent field_Gb;
    private static int[] field_Hb;
    private UiComponent field_Cb;
    static int field_Bb;
    static Sprite[] field_Db;
    static String field_yb;
    static String field_Ib;

    final boolean pollPageBackwardTrack(int param0) {
        if (this.field_Cb.field_R != 0) {
          this.field_Ab = 20;
          return true;
        }
        if (this.field_Cb.field_ib != param0) {
          if (this.field_Ab > 0) {
            this.field_Ab = this.field_Ab - 1;
          }
          if (this.field_Ab == 0) {
            if (PointerYAndBoardTileState.field_m >= this.field_wb.field_M + this.field_wb.field_I) {
              return false;
            }
            this.field_Ab = 3;
            return true;
          }
        }
        return false;
    }

    final int getHorizontalContentOffset(int param0, boolean param1, int param2, int param3) {
        int var5;
        int var6;
        int var7;
        int var8;
        var5 = 0;
        var6 = this.field_zb.field_sb - this.field_wb.field_sb;
        if (var6 > 0) {
          var7 = this.field_wb.field_kb;
          var8 = param3 - param2;
          var5 = (var7 * var8 + var6 / 2) / var6;
        }
        if (!param1) {
          if (var5 > param3 - param2) {
            var5 = param3 - param2;
          }
          if (var5 < 0) {
            var5 = 0;
          }
        } else {
          if (0 > var5) {
            var5 = 0;
          }
          if (-param2 + param3 < var5) {
            var5 = param3 - param2;
          }
        }
        if (param0 <= -27) {
          return var5;
        }
        return 124;
    }

    private final void layoutHorizontalTrack(int param0, int param1, int param2, byte param3) {
        UiComponent stackIn_17_0 = null;
        UiComponent stackIn_17_1 = null;
        UiComponent stackIn_17_2 = null;
        boolean stackIn_18_3 = false;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var14;
        UiComponent var15;
        UiComponent var16;
        UiComponent var17;
        UiComponent var18;
        UiComponent var19;
        UiComponent var20;
        var14 = BachelorFridge.field_y;
        if (this.field_sb >= this.field_p * 2) {
          var5 = this.field_p;
          var6 = this.field_sb - this.field_p;
        } else {
          var6 = this.field_sb / 2;
          var5 = this.field_sb / 2;
        }
        var7 = -var5 + var6;
        var8 = var7;
        if (param1 < param0) {
          var8 = var8 * param1 / param0;
          if (var8 < this.field_p) {
            var8 = this.field_p;
          }
          if (var8 > var7) {
            var8 = var7;
          }
        } else {
          var7 = 0;
        }
        var9 = -param1 + param0;
        var10 = -var8 + var7;
        var11 = 0;
        if (var9 > 0) {
          var11 = (var9 / 2 + var10 * param2) / var9;
        }
        var12 = var11 + var8 / 2;
        var15 = this.field_Fb;
        var15.field_kb = 0;
        var15.field_rb = 0;
        var15.field_sb = var5;
        var15.field_p = this.field_p;
        var16 = this.field_Eb;
        var16.field_kb = var6;
        if (param3 >= -2) {
          this.field_vb = true;
        }
        var16.field_p = this.field_p;
        var16.field_rb = 0;
        var16.field_sb = -var6 + this.field_sb;
        var17 = this.field_zb;
        var17.field_kb = var5;
        var17.field_sb = var7;
        var17.field_rb = 0;
        var17.field_p = this.field_p;
        var18 = this.field_Cb;
        var18.field_kb = 0;
        var18.field_p = this.field_p;
        var18.field_rb = 0;
        var18.field_sb = var12;
        var19 = this.field_Gb;
        var19.field_p = this.field_p;
        var19.field_kb = var12;
        var19.field_rb = 0;
        var19.field_sb = var7 - var12;
        var20 = this.field_wb;
        var20.field_kb = var11;
        stackIn_17_0 = this.field_Fb;
        stackIn_17_1 = this.field_Eb;
        stackIn_17_2 = this.field_zb;
        stackIn_18_3 = (param1 >= param0) ? false : true;
        stackIn_17_2.field_u = stackIn_18_3;
        stackIn_17_1.field_u = stackIn_18_3;
        stackIn_17_0.field_u = stackIn_18_3;
        var20.field_p = this.field_p;
        var20.field_rb = 0;
        var20.field_sb = var8;
    }

    AxisScrollbar(String param0, UiComponent param1, Sprite param2, Sprite param3, UiComponent param4, UiComponent param5, boolean param6) {
        this(NoEffectSpecialEvent.hashText31((byte) 8, (CharSequence) ((Object) param0)), param1, param2, param3, param4, param5, param6);
    }

    final boolean isThumbHeld(byte param0) {
        if (param0 >= -117) {
          return false;
        }
        return 0 != this.field_wb.field_ib ? true : false;
    }

    final void layoutTrackForOrientation(int param0, int param1, int param2, byte param3) {
        if (!this.field_vb) {
          this.layoutHorizontalTrack(param0, param2, param1, (byte) -32);
        } else {
          this.layoutVerticalTrack(param0, param2, true, param1);
        }
        if (param3 != -117) {
          field_Hb = (int[]) null;
        }
    }

    public static void releaseStatics(int param0) {
        field_Db = null;
        if (param0 != 2) {
          AxisScrollbar.releaseStatics(-103);
        }
        field_Ib = null;
        field_yb = null;
        field_xb = null;
        field_Hb = null;
    }

    private AxisScrollbar(long param0, UiComponent param1, Sprite param2, Sprite param3, UiComponent param4, UiComponent param5, boolean param6) {
        this(param0, param1, param1, param4, param5, param6);
        try {
          this.field_Fb.field_v = param2;
          this.field_Eb.field_v = param3;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gba.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ',' + (param4 != null ? "{...}" : "null") + ',' + (param5 != null ? "{...}" : "null") + ',' + param6 + ')');
        }
    }

    AxisScrollbar(long param0, AxisScrollbar param1, boolean param2) {
        this(param0, param1.field_Fb, param1.field_Eb, param1.field_Cb, param1.field_wb, param2);
    }

    final boolean pollPageForwardTrack(int param0) {
        if (this.field_Gb.field_R != param0) {
          this.field_Ab = 20;
          return true;
        }
        if (0 != this.field_Gb.field_ib) {
          if (this.field_Ab > 0) {
            this.field_Ab = this.field_Ab - 1;
          }
          if (this.field_Ab == 0) {
            if (PointerYAndBoardTileState.field_m < this.field_wb.field_p + (this.field_wb.field_M + this.field_wb.field_I) + this.field_wb.field_hb) {
              return false;
            }
            this.field_Ab = 3;
            return true;
          }
        }
        return false;
    }

    final boolean pollBackwardArrow(int param0) {
        if (this.field_Fb.field_R != 0) {
          this.field_Ab = 20;
          return true;
        }
        if (this.field_Fb.field_ib != 0) {
          if (this.field_Ab > 0) {
            this.field_Ab = this.field_Ab - 1;
          }
          if (this.field_Ab == 0) {
            this.field_Ab = 3;
            return true;
          }
        }
        if (param0 != 25910) {
          this.field_Cb = (UiComponent) null;
          return false;
        }
        return false;
    }

    final boolean pollForwardArrow(boolean param0) {
        if (this.field_Eb.field_R != 0) {
          this.field_Ab = 20;
          return true;
        }
        if (param0) {
          this.pollPageBackwardTrack(-108);
        }
        if (this.field_Eb.field_ib != 0) {
          if (this.field_Ab > 0) {
            this.field_Ab = this.field_Ab - 1;
          }
          if (0 == this.field_Ab) {
            this.field_Ab = 3;
            return true;
          }
        }
        return false;
    }

    private final void layoutVerticalTrack(int param0, int param1, boolean param2, int param3) {
        UiComponent stackIn_17_0 = null;
        UiComponent stackIn_17_1 = null;
        UiComponent stackIn_17_2 = null;
        boolean stackIn_18_3 = false;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var14;
        UiComponent var15;
        UiComponent var16;
        UiComponent var17;
        UiComponent var18;
        UiComponent var19;
        UiComponent var20;
        var14 = BachelorFridge.field_y;
        if (2 * this.field_sb > this.field_p) {
          var6 = this.field_p / 2;
          var5 = this.field_p / 2;
        } else {
          var6 = -this.field_sb + this.field_p;
          var5 = this.field_sb;
        }
        var7 = var6 - var5;
        var8 = var7;
        if (param0 <= param1) {
          var7 = 0;
        } else {
          var8 = var8 * param1 / param0;
          if (this.field_sb > var8) {
            var8 = this.field_sb;
          }
          if (var7 < var8) {
            var8 = var7;
          }
        }
        var9 = param0 - param1;
        var10 = var7 - var8;
        var11 = 0;
        if (var9 > 0) {
          var11 = (var9 / 2 + var10 * param3) / var9;
        }
        var12 = var8 / 2 + var11;
        var15 = this.field_Fb;
        var15.field_p = var5;
        var15.field_kb = 0;
        var15.field_rb = 0;
        var15.field_sb = this.field_sb;
        var16 = this.field_Eb;
        var16.field_kb = 0;
        var16.field_p = this.field_p - var6;
        var16.field_sb = this.field_sb;
        var16.field_rb = var6;
        var17 = this.field_zb;
        var17.field_sb = this.field_sb;
        var17.field_rb = var5;
        var17.field_kb = 0;
        if (!param2) {
          this.field_vb = true;
        }
        var17.field_p = var7;
        var18 = this.field_Cb;
        var18.field_kb = 0;
        var18.field_sb = this.field_sb;
        var18.field_p = var12;
        var18.field_rb = 0;
        var19 = this.field_Gb;
        var19.field_sb = this.field_sb;
        var19.field_kb = 0;
        var19.field_p = -var12 + var7;
        var19.field_rb = var12;
        var20 = this.field_wb;
        var20.field_p = var8;
        var20.field_rb = var11;
        var20.field_sb = this.field_sb;
        stackIn_17_0 = this.field_Fb;
        stackIn_17_1 = this.field_Eb;
        stackIn_17_2 = this.field_zb;
        stackIn_18_3 = (param0 <= param1) ? false : true;
        stackIn_17_2.field_u = stackIn_18_3;
        stackIn_17_1.field_u = stackIn_18_3;
        stackIn_17_0.field_u = stackIn_18_3;
        var20.field_kb = 0;
    }

    private AxisScrollbar(long param0, UiComponent param1, UiComponent param2, UiComponent param3, UiComponent param4, boolean param5) {
        super(param0, (UiComponent) null);
        boolean stackIn_4_1 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        UiComponent var10 = null;
        UiComponent var11 = null;
        try {
          stackIn_4_1 = (param5);
          this.field_vb = stackIn_4_1;
          this.field_Fb = new UiComponent(0L, param1);
          this.field_Eb = new UiComponent(0L, param2);
          this.addChildComponent(-1, this.field_Fb);
          this.addChildComponent(-1, this.field_Eb);
          this.field_zb = new UiComponent(0L, (UiComponent) null);
          this.addChildComponent(-1, this.field_zb);
          this.field_Cb = new UiComponent(0L, param3);
          this.field_Gb = new UiComponent(0L, param3);
          var10 = this.field_Cb;
          var11 = var10;
          this.field_Gb.field_qb = true;
          var11.field_qb = true;
          this.field_zb.addChildComponent(-1, this.field_Cb);
          this.field_zb.addChildComponent(-1, this.field_Gb);
          this.field_wb = new UiComponent(0L, param4);
          this.field_wb.field_ub = true;
          this.field_zb.addChildComponent(-1, this.field_wb);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_8_0 = var8;
          stackIn_8_1 = new StringBuilder().append("gba.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param3 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param4 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param5).append(')').toString());
        }
    }

    final int getVerticalContentOffset(boolean param0, byte param1, int param2, int param3) {
        int var5;
        int var6;
        int var7;
        int var8;
        var5 = 0;
        var6 = -this.field_wb.field_p + this.field_zb.field_p;
        if (var6 > 0) {
          var7 = this.field_wb.field_rb;
          var8 = -param2 + param3;
          var5 = (var8 * var7 + var6 / 2) / var6;
        }
        if (param0) {
          if (var5 < 0) {
            var5 = 0;
          }
          if (-param2 + param3 < var5) {
            var5 = param3 - param2;
          }
        } else {
          if (param3 - param2 < var5) {
            var5 = param3 - param2;
          }
          if (0 > var5) {
            var5 = 0;
          }
        }
        if (param1 < 15) {
          field_xb = (Sprite) null;
        }
        return var5;
    }

    static {
        int var0 = 0;
        long var4 = 0L;
        long var6 = 0L;
        int var2 = 0;
        int var3 = 0;
        int var1 = 0;
        field_Hb = new int[98304];
        for (var0 = 92682; 46341 <= var0; var0--) {
          var4 = (long)(-1 + (var0 << 1));
          var6 = (long)(1 + (var0 << 1));
          var2 = (int)((var4 * var4 >> 18) - 32768L);
          var3 = (int)((var6 * var6 >> 18) - 32768L);
          if (var3 >= field_Hb.length) {
            var3 = field_Hb.length - 1;
          }
          for (var1 = 0 <= var2 ? var2 : 0; var1 <= var3; var1++) {
            field_Hb[var1] = var0;
          }
        }
        field_Ib = "Please log in to access this feature.";
    }
}
