/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaiderSelectionWidget extends DungeonImageButton {
    static String field_Q;
    static String field_U;
    static String[] field_O;
    static int[] field_W;
    static ResourceArchive field_Z;
    private CombatState field_R;
    static RgbSprite field_T;
    Raider field_V;
    static int field_S;
    boolean field_Y;
    static String field_X;
    static String field_ab;
    static String[] field_P;

    final void drawWidget(int param0, int param1, int param2) {
        int var4;
        int var5;
        RgbSprite var7;
        int[] var11;
        if (!this.field_F) {
          return;
        }
        var4 = param0 + this.field_t;
        var5 = this.field_i + param2;
        if (this.field_R.canUseRaiderAbility(0, this.field_V)) {
          this.drawNoiseModulatedAdditiveSprite(var4, var5, this.field_z, (byte) 105);
        }
        if (this.field_R.field_u == this.field_V &&
          (6 & this.field_V.field_o) == 0) {
          this.drawNoiseModulatedAdditiveSprite(var4, var5, this.field_H, (byte) 112);
        }
        if (ProgressDialog.field_ob == this &&
          this.field_Y) {
          this.drawNoiseModulatedAdditiveSprite(var4, var5, this.field_I, (byte) -12);
        }
        if (param1 != 8187) {
          var7 = (RgbSprite) null;
          this.drawNoiseModulatedAdditiveSprite(-8, 106, (RgbSprite) null, (byte) 40);
        }
        var11 = new int[4];
        SoftwareRasterizer.saveClip(var11);
        SoftwareRasterizer.setClip(var4 + 5, 5 + var5, 40 + var4 - 5, 40 + var5 - 5);
        if (TextTemplateBinding.field_c != this.field_V.field_b.field_n) {
          this.field_V.field_b.drawAnimation(60, var5, (byte) 102, -10 + var4, 60);
        } else {
          this.field_V.field_b.drawAnimation(40, var5, (byte) 102, var4, 40);
        }
        SoftwareRasterizer.restoreClip(var11);
        if (this.field_V.field_i != null) {
          DungeonAssaultScreen.drawStatusIndicatorGrid(var4 + 38, -2 + (40 + var5), 2, this.field_V.field_i, this.field_V.field_i.length);
        }
        return;
    }

    final void drawWidgetBackground(int param0, int param1, byte param2) {
        int var4;
        int var5;
        int var6;
        if (!this.field_F) {
          return;
        }
        var4 = this.field_t + param0;
        var6 = 77 % ((41 - param2) / 61);
        var5 = param1 + this.field_i;
        if (0 != (4 & this.field_V.field_o)) {
          SoftwareRasterizer.fillRectangleAlpha(var4 + 5, var5 + 5, this.field_q - 10, this.field_x - 10, 16711680, 64);
        } else {
          if ((2 & this.field_V.field_o) != 0) {
            SoftwareRasterizer.fillRectangleAlpha(var4 + 5, 5 + var5, this.field_q - 10, -10 + this.field_x, 16776960, 64);
          }
        }
        SoftwareRasterizer.drawRectangleOutline(var4, var5, 40, 40, 0);
        SoftwareRasterizer.drawRectangleOutline(4 + var4, 4 + var5, 32, 32, 0);
        ClientSecureRandomState.drawBeveledPanelBorder(6, 32, (byte) 108, 4 + var4, 32, DialogMessagePane.field_S, 4 + var5);
    }

    final static RgbSprite[] buildSinglePixelFrameSprites(int param0, int param1, byte param2, int param3, int param4) {
        int var5 = 6 / ((param2 - 62) / 33);
        return RememberedLoginMethod.buildColoredNineSliceSprites(param0, 3, -102, param3, param4, 1, 1, param1, 1);
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != 16744448) {
          return;
        }
        field_ab = null;
        field_Z = null;
        field_U = null;
        field_W = null;
        field_O = null;
        field_X = null;
        field_T = null;
        field_P = null;
        field_Q = null;
    }

    final static void initializeReflectionRequestQueue(int param0) {
        RichTextLayout.field_k = new IntrusiveDeque();
        int var1 = -89 / ((param0 - 62) / 36);
    }

    RaiderSelectionWidget(CombatState param0, Raider param1, int param2, int param3) {
        super(param2, param3, 40, 40, 0);
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        try {
          this.field_V = param1;
          this.field_R = param0;
          var5_int = 20;
          var6 = 2 * var5_int + 40;
          var7 = 40 + var5_int * 2;
          NormalMappedRenderTargetStack.saveRenderTarget();
          this.field_I = this.createRadialGlowSprite(var6, var5_int, 16777088, 3, var7);
          this.field_z = this.createRadialGlowSprite(var6, var5_int, 8421631, 3, var7);
          this.field_H = this.createRadialGlowSprite(var6, var5_int, 16744448, 3, var7);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          this.field_Y = true;
          this.field_n = (DungeonTooltip) ((Object) new RaiderDetailsTooltip(this.field_R, this.field_V));
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "hj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static int blendRgbColors(byte param0, int param1, int param2, int param3) {
        int var4 = 16711935 & param3;
        param3 = param3 & 65280;
        int var5 = param1 & 16711935;
        param1 = param1 & 65280;
        var5 = var5 * param2;
        param3 = param3 * (-param2 + 256);
        var4 = var4 * (-param2 + 256);
        param1 = param1 * param2;
        var4 = var4 & -16711936;
        var5 = var5 & -16711936;
        if (param0 < 21) {
          RaiderSelectionWidget.buildSinglePixelFrameSprites(31, 105, (byte) -117, -94, 121);
        }
        param3 = param3 & 16711680;
        param1 = param1 & 16711680;
        return (param1 + param3 | var4 + var5) >>> 8;
    }

    private final RgbSprite createRadialGlowSprite(int param0, int param1, int param2, int param3, int param4) {
        int var9 = 0;
        int var10 = 0;
        int var7;
        int var8;
        float var11;
        int var12;
        int var13;
        RgbSprite var14;
        RgbSprite var15;
        var13 = DungeonAssault.field_K;
        var15 = new RgbSprite(param0, param4);
        var15.field_w = -param1;
        var15.field_A = -param1;
        var7 = param2 & 16711935;
        NormalMappedRenderTargetStack.pushColorRenderTarget(var15);
        var8 = param2 & 65280;
        for (var9 = 0; var9 < param4; var9++) {
          for (var10 = 0; param0 > var10; var10++) {
            var11 = -(float)Math.sqrt((double)((float)((var9 - (param4 >> 1)) * (var9 - (param4 >> 1)) + (-(param0 >> 1) + var10) * (var10 - (param0 >> 1))) / (float)(param0 * param0 / 4))) + 1.0f;
            var12 = (int)(512.0f * var11);
            if (var12 >= 0) {
              if (var12 > 256) {
                var12 = 256;
              }
              param2 = (var8 * var12 & 16711680 | -16711936 & var7 * var12) >>> 8;
              var15.field_B[param0 * var9 + var10] = param2;
            }
          }
        }
        NormalMappedRenderTargetStack.restoreRenderTarget();
        if (param3 != 3) {
          var14 = (RgbSprite) null;
          this.drawNoiseModulatedAdditiveSprite(38, 87, (RgbSprite) null, (byte) 84);
        }
        return var15;
    }

    private final void drawNoiseModulatedAdditiveSprite(int param0, int param1, RgbSprite param2, byte param3) {
        int var19 = 0;
        int var20 = 0;
        int var5_int = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var21 = 0;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        int var5_intLifetime1;
        int var12Lifetime1;
        int var12Lifetime2;
        var21 = DungeonAssault.field_K;
        try {
          var5_int = 0;
          var8 = -(param2.field_v >> 1);
          var14 = 0;
          var15 = param2.field_y;
          var16 = 0;
          if (param2.field_A + param1 < 0) {
            var16 = var16 - (param1 + param2.field_A);
          }
          var17 = param2.field_v;
          if (param2.field_w + (param0 + param2.field_y) > 640) {
            var15 = 640 - param0 - param2.field_w;
          }
          var18 = -98 % ((param3 - 53) / 48);
          if (param1 + param2.field_A + param2.field_v > 480) {
            var17 = -param1 + 480 - param2.field_A;
          }
          if (param0 + param2.field_w < 0) {
            var14 = var14 - (param0 + param2.field_w);
          }
          var15 = -var15 + var14;
          for (var19 = var16; var19 < var17; var19++) {
            var6 = param2.field_w + (param0 + (var14 + 640 * (param1 - (-var19 - param2.field_A))));
            var7 = var14 - (param2.field_y >> 1);
            var5_intLifetime1 = var19 * param2.field_y + var14;
            for (var20 = var15; var20 < 0; var20++) {
              var11 = 11 * RaiderTypeImageButton.calculateFixedPointAtan2(var7, var8, true) >> 6;
              var9 = (int)(128.0 * (1.0 + ProceduralTextureGenerator.sampleOctaveNoise2D(RaidActionResult.field_a + param2.hashCode(), var11, 0.0078125)));
              if (var9 > 0) {
                var10 = param2.field_B[var5_intLifetime1];
                if (var9 < 256) {
                  var12 = var9 * (16711935 & var10);
                  var10 = (var12 & -16711936) + (-var12 + var10 * var9 & 16711680) >>> 8;
                }
                var12Lifetime1 = SoftwareRasterizer.field_b[var6];
                var13 = var10 + var12Lifetime1;
                var10 = (16711935 & var10) + (var12Lifetime1 & 16711935);
                var12Lifetime2 = (16777472 & var10) + (65536 & -var10 + var13);
                SoftwareRasterizer.field_b[var6] = ClientSoundAndTextSupport.bitwiseOr(var13 - var12Lifetime2, var12Lifetime2 - (var12Lifetime2 >>> 8));
              }
              var7++;
              var5_intLifetime1++;
              var6++;
            }
            var8++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("hj.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_U = "Create your own free Jagex account";
        field_S = 0;
        field_O = new String[]{"Victory", "<%highlight>Your raider has sucessfully overcome <%lastroom></col>. After a room has been defeated, it will <%highlight>remain safe for the rest of the raid</col>. You can now move onwards, and change your party leader if you wish.<br><br><%command>Click on an accessible room (surrounded by an orange glow) to move on.</col>"};
        field_P = new String[]{"Glamour", "With the powers of illusion at her command, the <%0> is able to enchant a raider, causing them to glow brilliantly; any monster the raider encounters in the next room will be blinded and fight at a severe disadvantage. (Single use)"};
        field_ab = "Tempted by the promise of gold from the cities and wars of the humans in the west, the mercenary knight is a master swordsman, but lacks the patience to deal with traps.";
        field_X = "CONTINUE";
    }
}
