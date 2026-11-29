/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MandelbrotTextureOperation extends TextureOperation {
    static String[] field_u;
    private int field_w;
    static int field_y;
    private int field_t;
    static int field_s;
    private int field_z;
    static StandardContentDialog field_x;
    private int field_v;

    final static AccountIdentifierState getRegistrationLoginIdentifier(boolean param0) {
        if (param0) {
          MandelbrotTextureOperation.clearStaticReferences(48);
        }
        String var1 = AccountRegistrationPanel.getLoginIdentifierText(20);
        if (var1 != null &&
          0 <= var1.indexOf('@')) {
          var1 = "";
        }
        return new AccountIdentifierState(AccountRegistrationPanel.getLoginIdentifierText(20), DialogHostState.isValidatingAccountName(true));
    }

    final static void expandSpriteOutline(int param0, boolean param1, Sprite param2, int param3, int param4, int param5, int param6, int param7) {
        int var16 = 0;
        int var17 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var8 = null;
        int var10 = 0;
        int var11 = 0;
        int var13 = 0;
        int var14 = 0;
        int[] var15 = null;
        int var18 = 0;
        int var19 = 0;
        Sprite var21 = null;
        int[] var22 = null;
        int[] var25 = null;
        int[] var29 = null;
        int[] var30 = null;
        var19 = Torquing.field_u;
        try {
          if (SoftwareRasterizer.field_k > param0) {
            param4 = param4 - (SoftwareRasterizer.field_k - param0);
            param0 = SoftwareRasterizer.field_k;
          }
          if (param0 + param4 > SoftwareRasterizer.field_a) {
            param4 = SoftwareRasterizer.field_a - param0;
          }
          if (param6 < SoftwareRasterizer.field_c) {
            param3 = param3 - (-param6 + SoftwareRasterizer.field_c);
            param6 = SoftwareRasterizer.field_c;
          }
          if (SoftwareRasterizer.field_h < param3 + param6) {
            param3 = -param6 + SoftwareRasterizer.field_h;
          }
          if (param4 > 0 &&
            param3 > 0) {
            var21 = param2.copy();
            var30 = SoftwareRasterizer.field_e;
            var10 = SoftwareRasterizer.field_j;
            var11 = SoftwareRasterizer.field_d;
            var29 = new int[4];
            SoftwareRasterizer.saveClip(var29);
            param2.bindAsRenderTarget();
            if (param1) {
              MandelbrotTextureOperation.clearStaticReferences(-75);
            }
            SoftwareRasterizer.intersectClip(var29[0], var29[1], var29[2], var29[3]);
            var13 = param2.field_s * param6 + param0;
            var14 = param2.field_s - param4;
            var25 = var21.field_y;
            var22 = var25;
            var15 = var22;
            for (var16 = param6; var16 < param6 + param3; var16++) {
              for (var17 = param0; param0 + param4 > var17; var17++) {
                var18 = var25[var13];
                if (var18 != 0 && (var17 > 0 &&
                  var15[-1 + var13] == 0 ||
                  var16 > 0 &&
                  var15[-param2.field_s + var13] == 0 ||
                  var17 < -1 + param2.field_s &&
                  var15[1 + var13] == 0 ||
                  !(-1 + param2.field_t <= var16) &&
                  0 == var15[var13 + param2.field_s])) {
                  SoftwareRasterizer.fillCircle(var17, var16, param7, param5);
                }
                var13++;
              }
              var13 = var13 + var14;
            }
            var21.draw(-param2.field_v, -param2.field_r);
            SoftwareRasterizer.setRasterBuffer(var30, var10, var11);
            SoftwareRasterizer.restoreClip(var29);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var8 = decompiledCaughtException;
          stackIn_43_0 = var8;
          stackIn_43_1 = new StringBuilder().append("hb.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    public MandelbrotTextureOperation() {
        super(0, true);
        this.field_t = 0;
        this.field_w = 20;
        this.field_z = 1365;
        this.field_v = 0;
    }

    final static void appendRankingWorkspaceRow(int param0, int param1, boolean param2, int param3, int param4, int param5) {
        SecondaryNodeHashTable.field_a[PlayerBall.field_o] = param5;
        AppletHostSupport.field_g[PlayerBall.field_o] = PlayerBall.field_o;
        AccountNameAvailabilityValidator.field_o[PlayerBall.field_o] = param0;
        if (param0 > ActiveSampleStreamNode.field_l) {
          ShapeRasterState.field_g = param0;
        }
        if (param0 < ClientException.field_c) {
          SecondaryNodeDeque.field_d = param0;
        }
        NormalMapTextureOperation.field_y[PlayerBall.field_o] = param1;
        MenuScreenState.field_d[PlayerBall.field_o] = param4;
        NameSuggestionsPanel.field_F[PlayerBall.field_o] = param3;
        int var6 = param1 + param4 + param3;
        int var7 = var6 != 0 ? 1000 * param1 / var6 : 0;
        ClientPresentationSupport.field_a[PlayerBall.field_o] = var7;
        if (param2) {
          field_s = 26;
        }
        if (!(var7 <= ShapeRasterState.field_g)) {
          ShapeRasterState.field_g = var7;
        }
        if (var7 < SecondaryNodeDeque.field_d) {
          SecondaryNodeDeque.field_d = var7;
        }
        PlayerBall.field_o = PlayerBall.field_o + 1;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -799778388) {
          return;
        }
        field_x = null;
        field_u = null;
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        int var4 = 0;
        int[] stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        int stackIn_12_2 = 0;
        int[] var3;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int[] var15;
        var14 = Torquing.field_u;
        var15 = this.field_l.getRow(param1, 25657);
        var3 = var15;
        if (param0 <= 86) {
          field_s = 59;
        }
        if (this.field_l.field_b) {
          for (var4 = 0; AccountValidationSupport.field_c > var4; var4++) {
            var5 = (IntrusiveNode.field_b[var4] << 12) / this.field_z + this.field_v;
            var6 = (ByteStorage.field_a[param1] << 12) / this.field_z + this.field_t;
            var7 = var5;
            var8 = var6;
            var9 = var5;
            var10 = var6;
            var11 = var5 * var5 >> 12;
            var12 = var6 * var6 >> 12;
            var13 = 0;
            while (var11 + var12 < 16384) {
              if (this.field_w > var13) {
                var10 = var8 + 2 * (var9 * var10 >> 12);
                var9 = var11 - var12 + var7;
                var12 = var10 * var10 >> 12;
                var11 = var9 * var9 >> 12;
                var13++;
                continue;
              }
              break;
            }
            stackIn_11_0 = var15;
            stackIn_11_1 = var4;
            if (-1 + this.field_w > var13) {
              stackIn_12_2 = (var13 << 12) / this.field_w;
            } else {
              stackIn_12_2 = 0;
            }
            stackIn_11_0[stackIn_11_1] = stackIn_12_2;
          }
        }
        return var15;
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        int var4_int = 0;
        int var5 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        var5 = Torquing.field_u;
        try {
          if (param1 != 35) {
            field_x = (StandardContentDialog) null;
          }
          var4_int = param2;
          if (0 == var4_int) {
            this.field_z = param0.readUnsignedShort(7088);
          } else {
            if (var4_int == 1) {
              this.field_w = param0.readUnsignedShort(param1 ^ 7059);
            } else {
              if (var4_int != 2) {
                if (var4_int == 3) {
                  this.field_t = param0.readUnsignedShort(7088);
                }
              } else {
                this.field_v = param0.readUnsignedShort(7088);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_16_0 = var4;
          stackIn_16_1 = new StringBuilder().append("hb.H(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    static {
        field_u = new String[25];
        field_y = 0;
    }
}
