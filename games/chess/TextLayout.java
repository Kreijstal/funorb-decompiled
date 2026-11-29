/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class TextLayout {
    static volatile int field_b;
    TextLineMetrics[] field_a;
    static RgbSprite[][] field_d;
    static int field_e;
    static String field_c;

    final int getLineIndexForTextOffset(byte param0, int param1) {
        int var4 = 0;
        TextLineMetrics var5 = null;
        int var6 = Chess.field_G;
        int var3 = -75 % ((param0 - 15) / 43);
        for (var4 = 0; this.field_a.length > var4; var4++) {
          var5 = this.field_a[var4];
          if (var5.field_i.length > param1) {
            return var4;
          }
          param1 = param1 - (var5.field_i.length - 1);
        }
        return this.field_a.length;
    }

    final int getMaxLineRightX(byte param0) {
        int var4 = 0;
        int var2;
        TextLineMetrics[] var3;
        TextLineMetrics var5;
        int var7;
        int var6;
        var7 = Chess.field_G;
        var2 = -1;
        if (param0 != -24) {
          this.getXForTextOffset(87, -122);
        }
        if (null != this.field_a) {
          var3 = this.field_a;
          for (var4 = 0; var3.length > var4; var4++) {
            var5 = var3[var4];
            if (var5 != null) {
              var6 = var5.getRightX(false);
              if (var2 < var6) {
                var2 = var6;
              }
            }
          }
        }
        return var2;
    }

    final int getLayoutHeight(byte param0) {
        int stackIn_6_0 = 0;
        if (param0 != 34) {
          return -28;
        }
        if (this.field_a != null &&
          this.field_a.length > 0) {
          stackIn_6_0 = -this.field_a[0].field_d + this.field_a[-1 + this.field_a.length].field_e;
        } else {
          stackIn_6_0 = 0;
        }
        return stackIn_6_0;
    }

    final int computeJustificationStep(int param0, boolean param1, String param2, int param3) {
        int var8 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_21_0 = 0;
        int stackIn_23_0 = 0;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var10 = Chess.field_G;
        try {
          var5_int = 0;
          if (!param1) {
            field_e = 17;
          }
          var6 = 0;
          var7 = param2.length();
          for (var8 = 0; var8 < var7; var8++) {
            var9 = param2.charAt(var8);
            if (var9 != 60) {
              if (var9 == 62) {
                var6 = 0;
              } else {
                if (var6 == 0 &&
                  var9 == 32) {
                  var5_int++;
                }
              }
            } else {
              var6 = 1;
            }
          }
          if (0 < var5_int) {
            stackIn_21_0 = (param3 - param0 << 8) / var5_int;
            return stackIn_21_0;
          }
          stackIn_23_0 = 0;
          return stackIn_23_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_26_0 = var5;
          stackIn_26_1 = new StringBuilder().append("ub.L(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isLobbySocketAuthenticated(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 != 21549) {
          return true;
        }
        stackIn_6_0 = (null != ArchiveIndex.field_a) && (ConnectionStageAndAccountUiSupport.field_f == NodeHashTableIterator.field_e);
        return stackIn_6_0;
    }

    final int getXForTextOffset(int param0, int param1) {
        int var4 = 0;
        TextLineMetrics var5 = null;
        int var6 = Chess.field_G;
        if (param0 != -5940) {
          field_b = 126;
        }
        TextLineMetrics[] var7 = this.field_a;
        TextLineMetrics[] var3 = var7;
        for (var4 = 0; var4 < var7.length; var4++) {
          var5 = var7[var4];
          if (!(var5.field_i.length <= param1)) {
            return var5.field_i[param1];
          }
          param1 = param1 - (-1 + var5.field_i.length);
        }
        return 0;
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        field_c = null;
        int var1 = -92 / ((-17 - param0) / 43);
        field_d = (RgbSprite[][]) null;
    }

    final int getTextOffsetAt(int param0, int param1, int param2) {
        int var5 = 0;
        int var4;
        TextLineMetrics var6;
        int var7;
        int var8;
        var8 = Chess.field_G;
        if (this.field_a != null &&
          this.field_a.length != 0 &&
          param0 >= this.field_a[0].field_d) {
          if (this.field_a[this.field_a.length - 1].field_e < param0) {
            return -1;
          }
          if (this.field_a.length == 1) {
            return this.field_a[0].findNearestCharacterIndex(param2, -1);
          }
          if (param1 <= 3) {
            TextLayout.clearDeclaredStaticReferences((byte) 76);
          }
          var4 = 0;
          for (var5 = 0; var5 < this.field_a.length; var5++) {
            var6 = this.field_a[var5];
            if (param0 >= var6.field_d &&
              var6.field_e >= param0) {
              var7 = var6.findNearestCharacterIndex(param2, -1);
              if (var7 == -1) {
                return -1;
              }
              return var7 + var4;
            }
            var4 = var4 + (-1 + var6.field_i.length);
          }
          return -1;
        }
        return -1;
    }

    static {
        field_b = 0;
        field_d = new RgbSprite[2][7];
        field_c = "Accept <%0> into this game";
    }
}
