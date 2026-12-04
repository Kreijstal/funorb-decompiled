/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LineNoiseOperator extends TextureOperator {
    static String field_l;
    static String field_p;
    private int field_o;
    private int field_n;
    private int field_r;
    private int field_q;
    static String field_m;
    private int field_k;

    final static void openChatFilterMenu(int param0, UiComponent param1, byte param2) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        PlayerContextMenu var11 = null;
        String var12 = null;
        Sprite var13 = null;
        PlayerContextMenu var14 = null;
        String var15 = null;
        Sprite var16 = null;
        PlayerContextMenu var17 = null;
        String var18 = null;
        Sprite var19 = null;
        PlayerContextMenu var20 = null;
        String var21 = null;
        Sprite var22 = null;
        PlayerContextMenu var23 = null;
        String var24 = null;
        Sprite var25 = null;
        PlayerContextMenu var26 = null;
        String var27 = null;
        Sprite var28 = null;
        PlayerContextMenu var29 = null;
        String var30 = null;
        Sprite var31 = null;
        PlayerContextMenu var32 = null;
        String var33 = null;
        Sprite var34 = null;
        PlayerContextMenu var35 = null;
        String var36 = null;
        Sprite var37 = null;
        PlayerContextMenu var38 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        Sprite var22Lifetime1;
        Sprite var31Lifetime1;
        Sprite var31Lifetime2;
        Sprite var22Lifetime2;
        Sprite var22Lifetime3;
        Sprite var22Lifetime4;
        Sprite var22Lifetime5;
        Sprite var22Lifetime6;
        Sprite var31Lifetime3;
        Sprite var31Lifetime4;
        Sprite var31Lifetime1Lifetime1;
        Sprite var31Lifetime1Lifetime2;
        Sprite var31Lifetime1Lifetime3;
        Sprite var31Lifetime1Lifetime4;
        Sprite var31Lifetime1Lifetime5;
        try {
          SleepEvent.openPlayerContextMenu(-1, (int[]) null, 0L, (String) null, (String) null, param0, -114, (VerticalScrollPane) null, param1);
          if (param0 == 0) {
            var11 = NetworkGameClient.field_u;
            var13 = ClientException.field_b[0];
            var22 = var13;
            var31 = var22;
            var22Lifetime2 = var13;
            var12 = MonochromeRowCache.field_e;
            var11.field_a.addIconAction((byte) 62, var12, var13, 11);
            var14 = NetworkGameClient.field_u;
            var16 = ClientException.field_b[1];
            var22Lifetime3 = var16;
            var31Lifetime3 = var22Lifetime3;
            var22Lifetime4 = var16;
            var15 = GameOptionButton.field_wb;
            var14.field_a.addIconAction((byte) 119, var15, var16, 12);
            var17 = NetworkGameClient.field_u;
            var19 = ClientException.field_b[2];
            var22Lifetime5 = var19;
            var31Lifetime4 = var22Lifetime5;
            var22Lifetime6 = var19;
            var18 = BirthDateChatEnableForm.field_D;
            var17.field_a.addIconAction((byte) 31, var18, var19, 13);
          }
          if (param0 == 1) {
            var20 = NetworkGameClient.field_u;
            var22Lifetime1 = ClientException.field_b[0];
            var31Lifetime1 = var22Lifetime1;
            var31Lifetime1Lifetime1 = var22Lifetime1;
            var21 = IntrusiveDeque.field_f;
            var20.field_a.addIconAction((byte) 118, var21, var22Lifetime1, 11);
            var23 = NetworkGameClient.field_u;
            var25 = ClientException.field_b[1];
            var31Lifetime1Lifetime2 = var25;
            var31Lifetime1Lifetime3 = var25;
            var24 = GameChatAndStarterMenuState.field_n;
            var23.field_a.addIconAction((byte) 116, var24, var25, 12);
            var26 = NetworkGameClient.field_u;
            var28 = ClientException.field_b[2];
            var31Lifetime1Lifetime4 = var28;
            var31Lifetime1Lifetime5 = var28;
            var27 = GasCloudAnimation.field_B;
            var26.field_a.addIconAction((byte) 49, var27, var28, 13);
          }
          if (param0 == 2) {
            var29 = NetworkGameClient.field_u;
            var31Lifetime2 = ClientException.field_b[0];
            var30 = DateInputWidget.field_H;
            var29.field_a.addIconAction((byte) 69, var30, var31Lifetime2, 11);
            var32 = NetworkGameClient.field_u;
            var34 = ClientException.field_b[1];
            var33 = AttackUpAllEvent.field_t;
            var32.field_a.addIconAction((byte) 59, var33, var34, 12);
            var35 = NetworkGameClient.field_u;
            var37 = ClientException.field_b[2];
            var36 = CreatureFoodSlotEntry.field_f;
            var35.field_a.addIconAction((byte) 122, var36, var37, 13);
          }
          var38 = NetworkGameClient.field_u;
          var4 = param1.field_D;
          var5 = param1.field_M;
          var6 = param1.field_sb;
          var7 = param1.field_p;
          var38.field_a.layoutActionMenu(var6, false, var4, var7, var5);
          if (param2 != 124) {
            field_p = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_13_0 = var3;
          stackIn_13_1 = new StringBuilder().append("qca.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(')').toString());
        }
    }

    final static PalettedBitmapFont buildRoundedOutlinePalettedFont(byte[] param0, int param1, boolean param2, IndexedSprite[] param3, int param4, int param5) {
        int var16_int = 0;
        byte[] array$0 = null;
        int var26 = 0;
        int incrementValue$2 = 0;
        PalettedBitmapFont stackIn_29_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        StringBuilder stackIn_35_1 = null;
        String stackIn_36_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var6 = null;
        RuntimeException var6_ref = null;
        int[] var7 = null;
        int[] var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        byte[][] var11 = null;
        int var13 = 0;
        int var14 = 0;
        PalettedBitmapFont var16 = null;
        byte[] var17 = null;
        byte[] var18 = null;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var27 = 0;
        int[] var29 = null;
        int[] var30 = null;
        int[] var31 = null;
        int[] var32 = null;
        byte[][] var33 = null;
        int[] var36 = null;
        int[] var37 = null;
        int[] var38 = null;
        int[] var39 = null;
        byte[][] var40 = null;
        int[] var44 = null;
        int[] var45 = null;
        int var23Lifetime1;
        int var24Lifetime1;
        int var24Lifetime2;
        int var25Lifetime1;
        var27 = BachelorFridge.field_y;
        try {
          if (param3.length != 256) {
            throw new IllegalArgumentException();
          }
          var38 = new int[256];
          var31 = var38;
          var6 = var31;
          var39 = new int[256];
          var32 = var39;
          var7 = var32;
          var36 = new int[256];
          var29 = var36;
          var8 = var29;
          var37 = new int[256];
          var30 = var37;
          var9 = var30;
          var10 = new int[]{0, param5, param4};
          var40 = new byte[256][];
          var33 = var40;
          var11 = var33;
          var45 = SoftwareRasterizer.field_e;
          var13 = SoftwareRasterizer.field_i;
          var14 = SoftwareRasterizer.field_c;
          if (param2) {
            field_m = (String) null;
          }
          var44 = new int[4];
          SoftwareRasterizer.saveClip(var44);
          for (var16_int = 0; var16_int < 256; var16_int++) {
            var6[var16_int] = param3[var16_int].field_f - param1;
            var7[var16_int] = param3[var16_int].field_c - param1;
            var8[var16_int] = param3[var16_int].field_d + (param1 << 1);
            var9[var16_int] = (param1 << 1) + param3[var16_int].field_e;
            array$0 = new byte[var36[var16_int] * var37[var16_int]];
            var11[var16_int] = array$0;
            var17 = array$0;
            var18 = param3[var16_int].field_g;
            var19 = param3[var16_int].field_d;
            var20 = param3[var16_int].field_e;
            var21 = var36[var16_int];
            var22 = var21 - var19;
            SoftwareRasterizer.setTarget(new int[var36[var16_int] * var37[var16_int]], var36[var16_int], var37[var16_int]);
            var23 = 0;
            for (var24 = 0; var24 < var20; var24++) {
              for (var25 = 0; var25 < var19; var25++) {
                if (var18[var23++] != 0) {
                  SoftwareRasterizer.fillCircle(var25 + param1, param1 + var24, param1, 2);
                }
              }
            }
            var23Lifetime1 = 0;
            for (var24Lifetime1 = 0; var17.length > var24Lifetime1; var24Lifetime1++) {
              var17[var24Lifetime1] = (byte)SoftwareRasterizer.field_e[var24Lifetime1];
            }
            var24Lifetime2 = param1 * (1 + var36[var16_int]);
            for (var25Lifetime1 = 0; var25Lifetime1 < var20; var25Lifetime1++) {
              for (var26 = 0; var26 < var19; var26++) {
                if (var18[var23Lifetime1++] != 0) {
                  incrementValue$2 = var24Lifetime2;
                  var24Lifetime2++;
                  var17[incrementValue$2] = (byte) 1;
                } else {
                  var24Lifetime2++;
                }
              }
              var24Lifetime2 = var24Lifetime2 + var22;
            }
          }
          var16 = new PalettedBitmapFont(param0, var38, var39, var36, var37, var10, var40);
          var16.field_v = var16.field_v - param1;
          var16.field_B = var16.field_B - param1;
          var16.field_u = var16.field_u - param1;
          SoftwareRasterizer.setTarget(var45, var13, var14);
          SoftwareRasterizer.restoreClip(var44);
          stackIn_29_0 = var16;
          return stackIn_29_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_32_0 = var6_ref;
          stackIn_32_1 = new StringBuilder().append("qca.D(");
          if (param0 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          stackIn_35_1 = ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_36_2 = "null";
          } else {
            stackIn_36_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_35_1).append(stackIn_36_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final void decodeParameter(byte param0, PacketBuffer param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = BachelorFridge.field_y;
        try {
          var4_int = param2;
          if (var4_int != 0) {
            if (1 == var4_int) {
              this.field_n = param1.readUnsignedShort((byte) 66);
            } else {
              if (var4_int != 2) {
                if (var4_int != 3) {
                  if (4 == var4_int) {
                    this.field_r = param1.readUnsignedShort((byte) 53);
                  }
                } else {
                  this.field_q = param1.readUnsignedShort((byte) 59);
                }
              } else {
                this.field_o = param1.readUnsignedByte(16711935);
              }
            }
          } else {
            this.field_k = param1.readUnsignedByte(16711935);
          }
          if (param0 != -71) {
            this.field_k = 20;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_20_0 = var4;
          stackIn_20_1 = new StringBuilder().append("qca.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param2).append(')').toString());
        }
    }

    final static UiComponent getLobbyContentWidget(int param0) {
        if (param0 != -117485887) {
          field_l = (String) null;
        }
        return RageAnimation.field_w.field_wb;
    }

    public LineNoiseOperator() {
        super(0, true);
        this.field_o = 16;
        this.field_n = 2000;
        this.field_q = 0;
        this.field_r = 4096;
        this.field_k = 0;
    }

    public static void releaseStatics(int param0) {
        field_m = null;
        field_l = null;
        if (param0 > -86) {
          return;
        }
        field_p = null;
    }

    final void finishDecoding(byte param0) {
        if (param0 != -68) {
          this.getMonochromeRow(-111, 60);
        }
        QuickChatLobbyMessages.initializeTextureSineAndCosineTables(4231);
    }

    final int[] getMonochromeRow(int param0, int param1) {
        int var7 = 0;
        int var23 = 0;
        int stackIn_9_0 = 0;
        int stackIn_21_0 = 0;
        int stackIn_30_0 = 0;
        int[] var3;
        int var4;
        Random var6;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var24;
        int var25;
        int var26;
        int var27;
        UiComponent var28;
        int[][] var32;
        int var16Lifetime1;
        int var16Lifetime2;
        int var17Lifetime1;
        int var17Lifetime2;
        var27 = BachelorFridge.field_y;
        if (param1 != 0) {
          var28 = (UiComponent) null;
          LineNoiseOperator.openChatFilterMenu(90, (UiComponent) null, (byte) -84);
        }
        var3 = this.field_j.getMonochromeRow(param0, -1);
        if (this.field_j.field_m) {
          var4 = this.field_r >> 1;
          var32 = this.field_j.getAllMonochromeRows(false);
          var6 = new Random((long)this.field_k);
          for (var7 = 0; var7 < this.field_n; var7++) {
            if (this.field_r <= 0) {
              stackIn_9_0 = this.field_q;
            } else {
              stackIn_9_0 = this.field_q + (DiveBomberAnimation.nextIntBelowBound(this.field_r, var6, -2147483648) - var4);
            }
            var8 = stackIn_9_0;
            var8 = var8 >> 4 & 255;
            var9 = DiveBomberAnimation.nextIntBelowBound(AccountRequestField.field_d, var6, -2147483648);
            var10 = DiveBomberAnimation.nextIntBelowBound(IconButtonMenuScreen.field_g, var6, param1 + -2147483648);
            var11 = var9 + (ResizableModalDialog.field_R[var8] * this.field_o >> 12);
            var12 = var10 + (this.field_o * BananarangAnimation.field_z[var8] >> 12);
            var13 = var12 - var10;
            var14 = var11 - var9;
            if (0 != var14 ||
              var13 != 0) {
              if (var13 < 0) {
                var13 = -var13;
              }
              if (0 > var14) {
                var14 = -var14;
              }
              stackIn_21_0 = (var14 >= var13) ? 0 : 1;
              var15 = stackIn_21_0;
              if (var15 != 0) {
                var16 = var9;
                var9 = var10;
                var17 = var11;
                var11 = var12;
                var10 = var16;
                var12 = var17;
              }
              if (var9 > var11) {
                var16Lifetime1 = var9;
                var9 = var11;
                var17Lifetime1 = var10;
                var11 = var16Lifetime1;
                var10 = var12;
                var12 = var17Lifetime1;
              }
              var16Lifetime2 = var10;
              var17Lifetime2 = var11 - var9;
              var18 = -var10 + var12;
              var19 = -var17Lifetime2 / 2;
              var20 = 2048 / var17Lifetime2;
              var21 = -(DiveBomberAnimation.nextIntBelowBound(4096, var6, -2147483648) >> 2) + 1024;
              stackIn_30_0 = (var10 >= var12) ? -1 : 1;
              var22 = stackIn_30_0;
              if (var18 < 0) {
                var18 = -var18;
              }
              for (var23 = var9; var23 < var11; var23++) {
                var24 = 1024 + var21 + var20 * (var23 - var9);
                var25 = DetonateTimedTileChange.field_r & var23;
                var26 = var16Lifetime2 & FridgeFoodItem.field_r;
                if (var15 != 0) {
                  var32[var26][var25] = var24;
                } else {
                  var32[var25][var26] = var24;
                }
                var19 = var19 + var18;
                if (var19 > 0) {
                  var16Lifetime2 = var16Lifetime2 + var22;
                  var19 = -var17Lifetime2 + var19;
                }
              }
            }
          }
        }
        return var3;
    }

    static {
        field_p = "Welcome to Bachelor Fridge. In this game you breed creatures from food, and let them fight for supremacy (and cash) in the arena game. <br><col=BBFF00> Next</col>";
        field_l = "Unfortunately your configuration doesn't support fullscreen mode. You could try restarting your browser and using the signed applet.";
        field_m = "Click or press F10 to open Quick Chat";
    }
}
