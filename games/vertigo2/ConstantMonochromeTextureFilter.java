/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ConstantMonochromeTextureFilter extends TextureOperator {
    static int field_D;
    static int[] field_B;
    static java.math.BigInteger field_E;
    private int field_y;
    static String field_z;
    static int field_C;
    static String field_A;

    final int[] getMonochromeRow(int param0, int param1) {
        int[] var4 = this.field_x.getMonochromeRow(param0, (byte) 59);
        int[] var3 = var4;
        if (this.field_x.field_i) {
          ArrayBlockSupport.fillInts(var4, 0, StripedProgressWidget.field_M, this.field_y);
        }
        if (param1 <= 91) {
          return (int[]) null;
        }
        return var4;
    }

    public ConstantMonochromeTextureFilter() {
        this(4096);
    }

    final static int decodeGameDebugShortcut(int param0) {
        int var1_int = 0;
        int stackIn_4_0 = 0;
        boolean stackIn_9_0 = false;
        int stackIn_28_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_42_0 = 0;
        int stackIn_49_0 = 0;
        int stackIn_54_0 = 0;
        int stackIn_62_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3Lifetime1;
        int var5Lifetime1;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          if (DebouncedFieldValidator.field_f == 13) {
            stackIn_4_0 = -1;
            return stackIn_4_0;
          }
          if (NetworkArchiveRequest.field_C == DebouncedFieldValidator.field_f) {
            stackIn_9_0 = !(AlphaWidgetContainer.field_H);
            AlphaWidgetContainer.field_H = stackIn_9_0;
          }
          for (var1_int = 0; var1_int < MusicPatch.field_o.length; var1_int++) {
            if (~MusicPatch.field_o[var1_int] == ~DebouncedFieldValidator.field_f) {
              var2 = 0;
              var3 = MusicPatch.field_x[var1_int];
              if (var3 != 2) {
                if (var3 != 1) {
                  if (var3 == 3) {
                    if (UiPanel.field_eb[86]) {
                      stackIn_42_0 = (UiPanel.field_eb[82]) ? 1 : 0;
                    } else {
                      stackIn_42_0 = 0;
                    }
                    var2 = stackIn_42_0;
                  } else {
                    if (0 == var3) {
                      if (!UiPanel.field_eb[86]) {
                        stackIn_49_0 = (!UiPanel.field_eb[82]) ? 1 : 0;
                      } else {
                        stackIn_49_0 = 0;
                      }
                      var2 = stackIn_49_0;
                    }
                  }
                } else {
                  if (!UiPanel.field_eb[86]) {
                    stackIn_35_0 = (UiPanel.field_eb[82]) ? 1 : 0;
                  } else {
                    stackIn_35_0 = 0;
                  }
                  var2 = stackIn_35_0;
                }
              } else {
                if (UiPanel.field_eb[86]) {
                  stackIn_28_0 = (!UiPanel.field_eb[82]) ? 1 : 0;
                } else {
                  stackIn_28_0 = 0;
                }
                var2 = stackIn_28_0;
              }
              if (var2 != 0) {
                var3Lifetime1 = var1_int / 12;
                var4 = -(var3Lifetime1 * 12) + var1_int;
                if (-8 + DebouncedFieldValidator.field_f >= 0) {
                  var5 = var4 - 8 + 5 * var3Lifetime1;
                  SpriteState.field_w[1][var5] = true;
                  stackIn_54_0 = var5;
                  return stackIn_54_0;
                }
                var5Lifetime1 = 7 * var3Lifetime1 + var4;
                AnimationSkeleton.field_s = AnimationSkeleton.field_s ^ 1 << var5Lifetime1;
                if (SpriteState.field_w[0].length > var5Lifetime1) {
                  SpriteState.field_w[0][var5Lifetime1] = true;
                }
              }
            }
          }
          if (param0 != 1) {
            ConstantMonochromeTextureFilter.clearStaticReferences(-4);
          }
          stackIn_62_0 = -1;
          return stackIn_62_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var1), "lp.A(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_z = null;
        field_E = null;
        field_B = null;
        field_A = null;
        if (param0 != 86) {
          field_E = (java.math.BigInteger) null;
        }
    }

    private ConstantMonochromeTextureFilter(int param0) {
        super(0, true);
        this.field_y = 4096;
        this.field_y = param0;
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        int var4_int = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param0 != 110) {
            return;
          }
          var4_int = param1;
          if (var4_int == 0) {
            this.field_y = (param2.readUnsignedByte(-11) << 12) / 255;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("lp.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_B = new int[]{1, 4, 2, 8};
        field_z = "<%0>/<%1>";
        field_E = new java.math.BigInteger("65537");
        field_A = "<col=DE9200>Cooperate</col>";
    }
}
