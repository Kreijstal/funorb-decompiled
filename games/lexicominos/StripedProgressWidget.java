/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private int field_x;
    static RgbSprite[] field_A;
    private int field_E;
    private int field_y;
    int field_K;
    private RgbSprite field_z;
    private RgbSprite[] field_F;
    static String field_L;
    private int field_C;
    static String field_B;
    private RgbSprite field_D;
    private int field_M;
    private int field_I;
    boolean field_G;
    private RgbSprite field_H;

    private final RgbSprite createStripeTexture(int param0, int param1, byte param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = Lexicominos.field_L ? 1 : 0;
        RgbSprite var14 = new RgbSprite(this.field_I * 2, this.field_v);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        ClientRuntimeException.pushSpriteRasterTarget(var14, 6);
        int var5 = this.field_v >> 1;
        if (param2 > -38) {
          return (RgbSprite) null;
        }
        for (var6 = 0; this.field_v > var6; var6++) {
          var7 = (var6 >> 1) * (2 * this.field_I - 1) % (2 * this.field_I);
          var8 = 16711935 & param1;
          var9 = param1 & 65280;
          var10 = -var5 + var6;
          var11 = 128 + (int)(Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5 * 128.0);
          var12 = var11 < 256 ? (var8 * var11 & -16711936 | var9 * var11 & 16711680) >>> 8 : var8 | var9;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_I, var12);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_I * 2, var6, this.field_I, var12);
          var9Lifetime1 = param0 & 65280;
          var8Lifetime1 = param0 & 16711935;
          var12Lifetime1 = var11 >= 256 ? var9Lifetime1 | var8Lifetime1 : (16711680 & var11 * var9Lifetime1 | -16711936 & var8Lifetime1 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(this.field_I + var7, var6, this.field_I, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(-this.field_I + var7, var6, this.field_I, var12Lifetime1);
        }
        ReflectionCheckRequest.popRasterState(-22949);
        return var14;
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_E = param0;
        this.field_C = (16711422 & param0) >> 1;
        this.field_M = (16711422 & param1) >> 1;
        if (param2 <= 68) {
          this.field_H = (RgbSprite) null;
        }
        this.field_x = param1;
        this.refreshTextures(-90);
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, param5 >> 1 & 8355711, param6 >> 1 & 8355711);
    }

    private final RgbSprite createCapMask(boolean param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = Lexicominos.field_L ? 1 : 0;
        int var2 = this.field_v >> 1;
        RgbSprite var3 = new RgbSprite(var2, this.field_v);
        ClientRuntimeException.pushSpriteRasterTarget(var3, 6);
        for (var4 = 0; var4 < this.field_v; var4++) {
          for (var5 = 0; var2 > var5; var5++) {
            var6 = (double)var5 * (double)var5 / (double)((this.field_v - var4) * var4);
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(1.0 - var6);
              var8 = 1.0 <= var6 ? 255 : (int)(var6 * 255.0);
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 16 | (var8 << 8 | var8));
          }
        }
        ReflectionCheckRequest.popRasterState(-22949);
        if (param0) {
          UiWidget var10 = (UiWidget) null;
          this.updatePointer((byte) 4, (UiWidget) null, -98, 94);
        }
        return var3;
    }

    public static void clearBytePoolAndTextReferences(int param0) {
        if (param0 != 344066273) {
          String var2 = (String) null;
          StripedProgressWidget.matchesLocalDisplayName((String) null, 98);
        }
        field_L = null;
        field_B = null;
        field_A = null;
    }

    final void updatePointer(byte param0, UiWidget param1, int param2, int param3) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_G) {
            this.field_y = this.field_y + 1;
            if (this.field_y > 2 * this.field_I) {
              this.field_y = this.field_y - 2 * this.field_I;
            }
          }
          if (param0 != -119) {
            this.setColours(94, -94, -98);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("md.FA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean matchesLocalDisplayName(String param0, int param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 > -86) {
            StripedProgressWidget.clearBytePoolAndTextReferences(-86);
          }
          var3 = (CharSequence) ((Object) param0);
          stackIn_3_0 = MusicPatchNode.field_t.equals(ProxyAuthenticationRequiredException.normalizeAccountName(var3, (byte) -48));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("md.G(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawWidget(byte param0, int param1, int param2, int param3) {
        if (param3 != 0) {
          return;
        }
        int var5 = this.field_t + param2;
        int var6 = param1 + this.field_o;
        this.drawStripeTexture(this.field_F[0], var6, 16711935, var5);
        if (this.field_K < 65536) {
          DualLinkNode.pushIntersectedClip(var5 + this.field_j, var6, var5 + (this.field_K * this.field_j >> 16), var6 + this.field_v, false);
          this.drawStripeTexture(this.field_F[1], var6, param0 + 16712050, var5);
          ReflectionCheckRequest.popRasterState(param0 ^ 22998);
        }
        if (param0 != -115) {
          this.setColours(-108, -108, -95);
        }
    }

    private final void refreshTextures(int param0) {
        RgbSprite discarded$0 = null;
        this.field_F = new RgbSprite[]{this.createStripeTexture(this.field_E, this.field_x, (byte) -50), this.createStripeTexture(this.field_C, this.field_M, (byte) -98)};
        if (param0 >= -59) {
          discarded$0 = this.createCapMask(false);
        }
        this.field_H = this.createCapMask(false);
        this.field_z = this.field_H.copyMirroredHorizontally();
        this.field_D = new RgbSprite(this.field_v >> 1, this.field_v);
    }

    final void setBounds(int param0, int param1, boolean param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshTextures(-72);
    }

    private final void drawStripeTexture(RgbSprite param0, int param1, int param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var8 = 0;
        var8 = Lexicominos.field_L ? 1 : 0;
        try {
          var5_int = param3 + this.field_j;
          DualLinkNode.pushIntersectedClip(-this.field_H.field_p + var5_int, param1, this.field_H.field_p + param3, this.field_v + param1, false);
          for (var6 = -this.field_y + param3; var5_int > var6; var6 = var6 + param0.field_p) {
            param0.draw(var6, param1);
          }
          ReflectionCheckRequest.popRasterState(-22949);
          if (SoftwareRasterizer.field_g <= param3 + this.field_H.field_p) {
            ClientRuntimeException.pushSpriteRasterTarget(this.field_D, param2 - 16711929);
            param0.draw(-this.field_y, 0);
            param0.draw(-this.field_y + 2 * this.field_I, 0);
            this.field_z.drawMultiply(0, 0);
            ReflectionCheckRequest.popRasterState(-22949);
            this.field_D.draw(param3, param1);
          }
          if (SoftwareRasterizer.field_e >= var5_int - this.field_H.field_p) {
            ClientRuntimeException.pushSpriteRasterTarget(this.field_D, 6);
            for (var7 = this.field_j - this.field_H.field_p + this.field_y; 2 * this.field_I < var7; var7 = var7 - 2 * this.field_I) {
            }
            param0.draw(-var7, 0);
            param0.draw(2 * this.field_I - var7, 0);
            this.field_H.drawMultiply(0, 0);
            ReflectionCheckRequest.popRasterState(-22949);
            this.field_D.draw(var5_int - this.field_H.field_p, param1);
          }
          if (param2 != 16711935) {
            this.field_K = -126;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("md.F(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_x = param5;
        this.field_E = param6;
        this.field_C = param8;
        this.field_I = param4;
        this.field_M = param7;
        this.setBounds(param3, param2, true, param1, param0);
    }

    static {
        field_B = "Reload game";
        field_L = "LONGER";
    }
}
