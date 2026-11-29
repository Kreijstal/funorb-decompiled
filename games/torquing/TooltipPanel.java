/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TooltipPanel {
    int field_o;
    int field_m;
    static int field_g;
    static String[] field_q;
    private int field_f;
    private int[] field_u;
    static int field_c;
    static int field_p;
    static ResourceArchive field_l;
    IndexedSprite field_e;
    static String field_t;
    BitmapFont field_b;
    static int[] field_r;
    private Sprite[] field_a;
    private String[] field_h;
    private String[][] field_i;
    int field_k;
    private int field_s;
    int field_d;
    static byte[] field_n;
    int field_j;

    final boolean appendCenteredText(boolean param0, String param1) {
        int var10 = 0;
        int fieldTemp$0 = 0;
        int stackIn_8_0 = 0;
        int stackIn_18_0 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String[] var9 = null;
        String var11 = null;
        int var12 = 0;
        Sprite[] var13 = null;
        String[][] var14 = null;
        String[] var15 = null;
        int[] var16 = null;
        int var17 = 0;
        int[] var18 = null;
        int[] var19 = null;
        var17 = Torquing.field_u;
        try {
          var3_int = this.field_u[this.field_f];
          var4 = 0;
          var5 = this.wrapTextAroundArtwork(0, var3_int, param1, 0);
          var6 = var5.length;
          if (param0) {
            this.justifyPanelContents(96);
          }
          var7 = var6 * this.field_s;
          if (var7 > var4) {
            var4 = var7;
          }
          stackIn_8_0 = (this.field_k < var3_int + var4) ? 0 : 1;
          var8 = stackIn_8_0;
          if (var8 != 0) {
            this.field_h[this.field_f] = param1;
            var9 = var5;
            for (var10 = 0; var9.length > var10; var10++) {
              var11 = var9[var10];
              var12 = (this.availableTextWidth(this.field_u[this.field_f], this.field_b.field_x + 4) - this.field_b.stringWidth(var11)) / 2;
              this.field_a[this.field_f] = new Sprite(var12, 0);
              if (this.field_h[this.field_f] != param1) {
                this.field_h[this.field_f] = null;
              }
              fieldTemp$0 = this.field_f;
              this.field_f = this.field_f + 1;
              this.field_i[fieldTemp$0] = new String[]{var11};
              if (this.field_u.length == this.field_f) {
                var13 = new Sprite[this.field_f + 4];
                ArrayBlockSupport.copyObjectRange(this.field_a, 0, var13, 0, this.field_f);
                this.field_a = var13;
                var14 = new String[this.field_f + 4][];
                ArrayBlockSupport.copyObjectRange(this.field_i, 0, var14, 0, this.field_f);
                this.field_i = var14;
                var15 = new String[this.field_f + 4];
                ArrayBlockSupport.copyObjectRange(this.field_h, 0, var15, 0, this.field_f);
                this.field_h = var15;
                var19 = new int[this.field_f + 4];
                var18 = var19;
                var16 = var18;
                ArrayBlockSupport.copyIntRange(this.field_u, 0, var19, 0, this.field_f);
                this.field_u = var16;
              }
              this.field_u[this.field_f] = this.field_s + var3_int;
              var3_int = this.field_u[this.field_f];
            }
          }
          stackIn_18_0 = var8;
          return stackIn_18_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("uf.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void justifyPanelContents(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        String[] var10;
        int var10_int;
        int var11;
        String[] var12;
        int var13;
        int var14;
        int var15;
        String[] var16;
        Sprite var17;
        Sprite var18;
        Sprite[] var19;
        Sprite var20;
        int var5Lifetime1;
        int var11Lifetime1;
        Sprite var17Lifetime1;
        int var8Lifetime1;
        var15 = Torquing.field_u;
        if (this.field_h == null) {
          return;
        }
        var2 = this.field_u[this.field_f];
        var3 = this.field_k - var2;
        var4 = param0;
        for (var5 = 0; this.field_f > var5; var5++) {
          if (null != this.field_a[var5] &&
            this.field_a[var5].field_t == 0 &&
            null != this.field_h[var5] &&
            this.field_h[var5].length() == 0) {
            var4 = var4 + this.field_a[var5].field_s;
          }
        }
        if (var4 == 0) {
          var4 = 1;
        }
        if (var3 >= 0) {
          var5Lifetime1 = 0;
          while (var5Lifetime1 < 3) {
            var6 = 0;
            var7 = 0;
            for (var8 = 0; var8 < this.field_f; var8++) {
              var18 = this.field_a[var8];
              if (var18 != null &&
                0 == var18.field_t &&
                0 == this.field_i[var8].length) {
                var7 = var7 + var3 * var18.field_s / var4;
                var6 = var6 + (var18.field_s * var3 / var4 + var18.field_u);
              } else {
                if (null != this.field_h[var8]) {
                  var10_int = 0;
                  if (var18 != null) {
                    var10_int = var18.field_u;
                  }
                  var11 = 0;
                  if (var18 != null) {
                    var11 = var18.field_s;
                  }
                  var16 = this.wrapTextAroundArtwork(param0 + 0, var2, this.field_h[var8], var11);
                  var12 = var16;
                  var13 = var16.length;
                  var14 = this.field_s * var13;
                  if (var10_int < var14) {
                    var10_int = var14;
                  }
                  var6 = var6 + var10_int;
                }
              }
            }
            if (this.field_k < var6) {
              var3 = -var6 + (this.field_k + var7);
              var5Lifetime1++;
              continue;
            }
            var8Lifetime1 = this.field_f;
            var19 = this.field_a;
            this.field_f = 0;
            this.field_a = new Sprite[var8Lifetime1];
            var10 = this.field_h;
            this.field_h = new String[var8Lifetime1];
            this.field_u = new int[var8Lifetime1];
            this.field_i = new String[var8Lifetime1][];
            for (var11Lifetime1 = 0; var11Lifetime1 < var8Lifetime1; var11Lifetime1++) {
              var17 = var19[var11Lifetime1];
              var20 = var17;
              if (var20 != null &&
                var20.field_t == 0 &&
                var10[var11Lifetime1] != null &&
                0 == var10[var11Lifetime1].length()) {
                var20.field_u = var20.field_u + var20.field_s * var3 / var4;
                var20.field_w = 0;
                this.appendImageAndText(var20, var10[var11Lifetime1], param0 ^ 250);
              } else {
                if (var10[var11Lifetime1] != null) {
                  if (var20 != null &&
                    var20.field_u == 0) {
                    this.appendCenteredText(false, var10[var11Lifetime1]);
                  } else {
                    var17Lifetime1 = var20;
                    this.appendImageAndText(var17Lifetime1, var10[var11Lifetime1], 250);
                  }
                }
              }
            }
            break;
          }
        }
        this.finishPanelLayout(111);
        return;
    }

    private final String[] wrapTextAroundArtwork(int param0, int param1, String param2, int param3) {
        int var6_int = 0;
        int var9 = 0;
        int[] var5 = null;
        RuntimeException var5_ref = null;
        String[] var6 = null;
        int var7 = 0;
        String[] var8 = null;
        int var10 = 0;
        int[] var11 = null;
        String[] stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var10 = Torquing.field_u;
        try {
          var11 = new int[16];
          var5 = var11;
          for (var6_int = param0; var6_int < var11.length; var6_int++) {
            var11[var6_int] = -param3 + this.availableTextWidth(param1, this.field_b.field_x + 4);
            param1 = param1 + this.field_s;
          }
          var6 = new String[16];
          var7 = this.field_b.wrapText(param2, var11, var6);
          var8 = new String[var7];
          for (var9 = 0; var9 < var7; var9++) {
            var8[var9] = var6[var9];
          }
          stackIn_8_0 = var8;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_11_0 = var5_ref;
          stackIn_11_1 = new StringBuilder().append("uf.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(')').toString());
        }
    }

    final void addFlexibleVerticalSpace(byte param0, int param1) {
        this.appendImageAndText(new Sprite(param1, 0), "", 250);
        int var3 = 65 / ((37 - param0) / 44);
    }

    final static void readArchiveFileKeyResponse(int param0) {
        ArchiveFileKeyRequest var1 = (ArchiveFileKeyRequest) (ContactRosterEntry.field_nb.beginBackward(0));
        if (var1 == null) {
          TrackerModuleArchiveAccess.closeAccountSocket(true);
          return;
        }
        IsaacPacketBuffer var2 = ScaledVectorShape.field_d;
        if (param0 >= -104) {
          TooltipPanel.clearStaticReferences(45);
        }
        var1.field_j = new int[]{var2.readInt((byte) -71), var2.readInt((byte) -36), var2.readInt((byte) -100), var2.readInt((byte) -75)};
        var1.unlink(0);
    }

    private final int availableTextWidth(int param0, int param1) {
        int var7 = 0;
        int var11 = 0;
        int incrementValue$0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var8;
        int var9;
        int var10;
        var3 = this.field_m;
        if (this.field_e != null) {
          var4 = this.field_o + this.field_e.field_a;
          var5 = this.field_d + this.field_e.field_g;
          var6 = this.field_e.field_c;
          for (var7 = 0; var7 < param1; var7++) {
            if (param0 + var7 >= var5 &&
              param0 + var7 < var5 + this.field_e.field_d) {
              var8 = -var4;
              if (var8 < 0) {
                var8 = 0;
              }
              var9 = var3 - var4;
              if (var9 > var6) {
                var9 = var6;
              }
              var10 = var8 + var6 * (param0 + var7 - var5);
              for (var11 = var8; var11 < var9; var11++) {
                incrementValue$0 = var10;
                var10++;
                if (this.field_e.field_l[incrementValue$0] != 0) {
                  var3 = var4 + var11;
                  break;
                }
              }
            }
          }
        }
        return var3 - 4;
    }

    final int getContentHeight(boolean param0) {
        if (param0) {
          field_g = -107;
        }
        return this.field_u[this.field_f];
    }

    final boolean appendImageAndText(Sprite param0, String param1, int param2) {
        int fieldTemp$0 = 0;
        int stackIn_13_0 = 0;
        int stackIn_20_0 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        String[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        Sprite[] var11 = null;
        String[][] var12 = null;
        String[] var13 = null;
        int[] var14 = null;
        int[] var15 = null;
        int[] var16 = null;
        try {
          var4_int = this.field_u[this.field_f];
          var5 = 0;
          if (param2 != 250) {
            field_t = (String) null;
          }
          if (param0 != null) {
            var5 = param0.field_u;
          }
          var6 = 0;
          if (param0 != null) {
            var6 = param0.field_w;
          }
          var7 = this.wrapTextAroundArtwork(0, var4_int, param1, var6);
          var8 = var7.length;
          var9 = var8 * this.field_s;
          if (var5 < var9) {
            var5 = var9;
          }
          stackIn_13_0 = (this.field_k < var5 + var4_int) ? 0 : 1;
          var10 = stackIn_13_0;
          if (var10 != 0) {
            this.field_a[this.field_f] = param0;
            this.field_i[this.field_f] = var7;
            fieldTemp$0 = this.field_f;
            this.field_f = this.field_f + 1;
            this.field_h[fieldTemp$0] = param1;
            if (this.field_f == this.field_u.length) {
              var11 = new Sprite[4 + this.field_f];
              ArrayBlockSupport.copyObjectRange(this.field_a, 0, var11, 0, this.field_f);
              this.field_a = var11;
              var12 = new String[this.field_f + 4][];
              ArrayBlockSupport.copyObjectRange(this.field_i, 0, var12, 0, this.field_f);
              this.field_i = var12;
              var13 = new String[this.field_f + 4];
              ArrayBlockSupport.copyObjectRange(this.field_h, 0, var13, 0, this.field_f);
              this.field_h = var13;
              var16 = new int[this.field_f + 4];
              var15 = var16;
              var14 = var15;
              ArrayBlockSupport.copyIntRange(this.field_u, 0, var16, 0, this.field_f);
              this.field_u = var14;
            }
            this.field_u[this.field_f] = var5 + var4_int;
          }
          stackIn_20_0 = var10;
          return stackIn_20_0 != 0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_23_0 = var4;
          stackIn_23_1 = new StringBuilder().append("uf.J(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(')').toString());
        }
    }

    final void addVerticalSpace(int param0, int param1, int param2) {
        int var5 = -56 % ((param2 - 32) / 52);
        Sprite var4 = new Sprite(param0, 0);
        var4.field_u = param1;
        this.appendImageAndText(var4, "", 250);
    }

    final void drawPanel(int param0, int param1, int param2) {
        int var4 = 0;
        int var9 = 0;
        Sprite var5;
        int var6;
        int var7;
        String[] var8;
        int var10;
        var10 = Torquing.field_u;
        if (SoftwareRasterizer.field_a > param0 &&
          this.field_m + param0 >= SoftwareRasterizer.field_k &&
          SoftwareRasterizer.field_h > param2 &&
          SoftwareRasterizer.field_c <= param2 + this.field_k) {
          if (param1 >= -59) {
            return;
          }
          for (var4 = 0; var4 < this.field_f; var4++) {
            var5 = this.field_a[var4];
            var6 = 0;
            if (var5 != null) {
              var5.draw(param0, this.field_u[var4] + param2);
              var6 = var5.field_s;
            }
            var7 = this.field_u[var4] + (param2 + this.field_b.field_x);
            var8 = this.field_i[var4];
            for (var9 = 0; var9 < var8.length; var9++) {
              this.field_b.drawString(var8[var9], param0 + var6, var7, this.field_j, -1);
              var7 = var7 + this.field_s;
            }
          }
          return;
        }
    }

    final void finishPanelLayout(int param0) {
        this.field_u[this.field_f] = this.field_k;
        this.field_h = null;
        if (param0 < 27) {
          this.drawPanel(-110, 27, 74);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_t = null;
        if (param0 != 3) {
          return;
        }
        field_r = null;
        field_n = null;
        field_l = null;
        field_q = null;
    }

    TooltipPanel(BitmapFont param0, int param1, int param2, int param3, IndexedSprite param4, int param5, int param6) {
        try {
          this.field_b = param0;
          this.field_k = param3;
          this.field_a = new Sprite[8];
          this.field_j = param1;
          this.field_e = param4;
          this.field_d = param6;
          this.field_s = param0.field_x + (param0.field_x >> 1);
          this.field_h = new String[8];
          this.field_i = new String[8][];
          this.field_u = new int[8];
          this.field_m = param2;
          this.field_f = 0;
          this.field_o = param5;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "uf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_g = 250;
        field_r = new int[8192];
        field_t = "Not yet achieved";
    }
}
