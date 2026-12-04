/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SelectiveColorScaleTextureFilter extends TextureOperator {
    static String field_G;
    private int field_E;
    static ProgressDialog field_F;
    private int field_D;
    static String field_y;
    private int field_C;
    private int field_B;
    private int[] field_z;

    final int[][] getColorRow(int param0, int param1) {
        int var11 = 0;
        int[][] var3;
        int[] var8;
        int[] var9;
        int[] var10;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int[][] var17;
        int[][] var19;
        int[] var21;
        int[] var24;
        int[] var25;
        int[][] var27;
        int[] var29;
        int[] var32;
        int[] var33;
        int[][] var38;
        int[] var39;
        int[] var40;
        int[] var41;
        int[] var29Lifetime1;
        int[] var32Lifetime1;
        int[] var40Lifetime1;
        int[] var41Lifetime1;
        int[] var29Lifetime1Lifetime1;
        int[] var32Lifetime1Lifetime1;
        int[] var32Lifetime1Lifetime2;
        int[] var40Lifetime1Lifetime1;
        int[] var41Lifetime1Lifetime1;
        var16 = Vertigo2.field_L ? 1 : 0;
        var27 = this.field_v.getColorRow(param1, param0 ^ 3778);
        var19 = var27;
        var17 = var19;
        var3 = var17;
        if (this.field_v.field_c) {
          var38 = this.getInputColorRow(0, 3, param1);
          var39 = var38[0];
          var40 = var38[1];
          var41 = var38[2];
          var29 = var27[0];
          var21 = var29;
          var8 = var21;
          var32 = var27[1];
          var24 = var32;
          var9 = var24;
          var33 = var27[2];
          var25 = var33;
          var10 = var25;
          for (var11 = 0; StripedProgressWidget.field_M > var11; var11++) {
            var13 = var39[var11];
            var12 = -this.field_z[0] + var13;
            if (var12 < 0) {
              var29Lifetime1 = var27[0];
              var32Lifetime1 = var27[1];
              var40Lifetime1 = var38[1];
              var41Lifetime1 = var38[2];
              var12 = -var12;
            }
            var29Lifetime1Lifetime1 = var27[0];
            var32Lifetime1Lifetime1 = var27[1];
            var40Lifetime1Lifetime1 = var38[1];
            var41Lifetime1Lifetime1 = var38[2];
            if (var12 <= this.field_B) {
              var29Lifetime1Lifetime1 = var27[0];
              var32Lifetime1Lifetime2 = var27[1];
              var40Lifetime1Lifetime1 = var38[1];
              var41Lifetime1Lifetime1 = var38[2];
              var14 = var40Lifetime1Lifetime1[var11];
              var12 = -this.field_z[1] + var14;
              if (var12 < 0) {
                var12 = -var12;
              }
              if (var12 > this.field_B) {
                var29Lifetime1Lifetime1[var11] = var13;
                var32Lifetime1Lifetime2[var11] = var14;
                var10[var11] = var41Lifetime1Lifetime1[var11];
              } else {
                var15 = var41Lifetime1Lifetime1[var11];
                var12 = var15 - this.field_z[2];
                if (0 > var12) {
                  var12 = -var12;
                }
                if (var12 > this.field_B) {
                  var29Lifetime1Lifetime1[var11] = var13;
                  var32Lifetime1Lifetime2[var11] = var14;
                  var33[var11] = var15;
                } else {
                  var8[var11] = var13 * this.field_E >> 12;
                  var9[var11] = this.field_C * var14 >> 12;
                  var10[var11] = var15 * this.field_D >> 12;
                }
              }
            } else {
              var29Lifetime1Lifetime1[var11] = var13;
              var9[var11] = var40Lifetime1Lifetime1[var11];
              var10[var11] = var41Lifetime1Lifetime1[var11];
            }
          }
        }
        if (param0 == -3780) {
          return var3;
        }
        return (int[][]) null;
    }

    final void decodeTextureParameter(byte param0, int param1, PacketBuffer param2) {
        int var5 = 0;
        int var6 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        var6 = Vertigo2.field_L ? 1 : 0;
        try {
          var5 = param1;
          if (var5 == 0) {
            this.field_B = param2.readUnsignedShort((byte) -11);
          } else {
            if (1 == var5) {
              this.field_D = param2.readUnsignedShort((byte) -11);
            } else {
              if (var5 != 2) {
                if (var5 == 3) {
                  this.field_E = param2.readUnsignedShort((byte) -11);
                } else {
                  if (var5 == 4) {
                    var4_int = param2.readUnsignedMedium(0);
                    this.field_z[2] = PlayerContextMenu.bitwiseAnd(var4_int >> 12, 0);
                    this.field_z[1] = PlayerContextMenu.bitwiseAnd(var4_int >> 4, 4080);
                    this.field_z[0] = PlayerContextMenu.bitwiseAnd(16711680, var4_int) << 4;
                  }
                }
              } else {
                this.field_C = param2.readUnsignedShort((byte) -11);
              }
            }
          }
          if (param0 != 110) {
            this.field_z = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_18_0 = var4;
          stackIn_18_1 = new StringBuilder().append("bb.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public SelectiveColorScaleTextureFilter() {
        super(1, false);
        this.field_D = 4096;
        this.field_E = 4096;
        this.field_C = 4096;
        this.field_B = 409;
        this.field_z = new int[3];
    }

    public static void clearStaticReferences(byte param0) {
        field_G = null;
        field_F = null;
        field_y = null;
        if (param0 != 76) {
          field_F = (ProgressDialog) null;
        }
    }

    final static void handleIncomingChatMessage(boolean param0, ChatMessage param1) {
        int var2_int = 0;
        ChatMessage var3 = null;
        int var4 = Vertigo2.field_L ? 1 : 0;
        if (null == param1.field_d) {
          return;
        }
        if (param1.field_o != 0 ||
          param1.field_m != 0) {
          for (var2_int = 0; var2_int < MultiplayerLobbyState.field_d; var2_int++) {
            var3 = RetryAndFullscreenState.field_l[var2_int];
            if (var3.field_s == 2 &&
              param1.field_o == var3.field_o &&
              param1.field_m == var3.field_m) {
              return;
            }
          }
        }
        if (null != param1.field_f) {
          QuickChatCategoryArchive.field_d = param1.field_a;
          TickMarkSliderStyle.field_b = param1.field_s;
          DelegatingCanvas.field_a = param1.field_b;
          ProgressMessageDialog.field_lb = param1.field_f;
        }
        if (param0) {
          return;
        }
        try {
          ChatHistoryAndClientUi.appendBoundedChatHistory(param1, 640);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "bb.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_y = "Previous";
        field_G = "Waiting for animations";
    }
}
