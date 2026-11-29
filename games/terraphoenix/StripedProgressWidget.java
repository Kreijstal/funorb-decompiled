/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private Sprite[] field_D;
    private int field_E;
    private int field_K;
    static String field_G;
    private int field_F;
    private int field_A;
    private int field_Q;
    static int field_L;
    static int field_N;
    private int field_B;
    static String field_H;
    private Sprite field_z;
    private Sprite field_C;
    int field_M;
    static String field_J;
    boolean field_P;
    private Sprite field_I;

    private final Sprite createCapMask(int param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = Terraphoenix.field_V;
        int var2 = this.height >> 1;
        Sprite var3 = new Sprite(var2, this.height);
        IntrusiveNodeHashTable.pushSpriteRenderTarget(1, var3);
        for (var4 = param0; var4 < this.height; var4++) {
          for (var5 = 0; var5 < var2; var5++) {
            var6 = (double)var5 * (double)var5 / (double)((this.height - var4) * var4);
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(1.0 - var6);
              var8 = !(1.0 <= var6) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 16 | (var8 | var8 << 8));
          }
        }
        MessageKeys.popRasterState(false);
        return var3;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        Sprite discarded$0 = null;
        if (param2 != 0) {
          return;
        }
        int var5 = param0 + this.x;
        int var6 = this.y + param3;
        if (param1 > -106) {
          discarded$0 = this.createStripeTexture(-89, -2, 111);
        }
        this.drawStripeTexture(this.field_D[0], var6, var5, -1);
        if (65536 > this.field_M) {
          TextFieldValidator.pushIntersectedRasterClip(var5 + this.width, var6, 16105, var6 + this.height, (this.field_M * this.width >> 16) + var5);
          this.drawStripeTexture(this.field_D[1], var6, var5, -1);
          MessageKeys.popRasterState(false);
        }
    }

    final void setBounds(int param0, byte param1, int param2, int param3, int param4) {
        super.setBounds(param0, (byte) 65, param2, param3, param4);
        this.refreshTextures((byte) 76);
        if (param1 < 45) {
          field_J = (String) null;
        }
    }

    private final Sprite createStripeTexture(int param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = Terraphoenix.field_V;
        Sprite var14 = new Sprite(2 * this.field_K, this.height);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        IntrusiveNodeHashTable.pushSpriteRenderTarget(1, var14);
        int var5 = this.height >> 1;
        if (param1 != -27888) {
          return (Sprite) null;
        }
        for (var6 = 0; this.height > var6; var6++) {
          var7 = (var6 >> 1) * (this.field_K * 2 - 1) % (this.field_K * 2);
          var8 = param0 & 16711935;
          var9 = param0 & 65280;
          var10 = var6 - var5;
          var11 = (int)(Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5 * 128.0) + 128;
          var12 = 256 <= var11 ? var9 | var8 : (-16711936 & var11 * var8 | 16711680 & var9 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_K, var12);
          var8Lifetime1 = 16711935 & param2;
          SoftwareRasterizer.drawHorizontalLine(-(2 * this.field_K) + var7, var6, this.field_K, var12);
          var9Lifetime1 = param2 & 65280;
          var12Lifetime1 = var11 < 256 ? (var8Lifetime1 * var11 & -16711936 | var9Lifetime1 * var11 & 16711680) >>> 8 : var8Lifetime1 | var9Lifetime1;
          SoftwareRasterizer.drawHorizontalLine(this.field_K + var7, var6, this.field_K, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_K, var6, this.field_K, var12Lifetime1);
        }
        MessageKeys.popRasterState(false);
        return var14;
    }

    private final void drawStripeTexture(Sprite param0, int param1, int param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var8 = 0;
        UiWidget var9 = null;
        var8 = Terraphoenix.field_V;
        try {
          if (param3 != -1) {
            var9 = (UiWidget) null;
            this.updatePointer((UiWidget) null, 26, 3, -111);
          }
          var5_int = this.width + param2;
          TextFieldValidator.pushIntersectedRasterClip(-this.field_C.field_r + var5_int, param1, 16105, param1 + this.height, this.field_C.field_r + param2);
          for (var6 = -this.field_A + param2; var6 < var5_int; var6 = var6 + param0.field_r) {
            param0.draw(var6, param1);
          }
          MessageKeys.popRasterState(false);
          if (SoftwareRasterizer.field_b <= param2 + this.field_C.field_r) {
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, this.field_I);
            param0.draw(-this.field_A, 0);
            param0.draw(2 * this.field_K - this.field_A, 0);
            this.field_z.drawMultiply(0, 0);
            MessageKeys.popRasterState(false);
            this.field_I.draw(param2, param1);
          }
          if (SoftwareRasterizer.field_f >= -this.field_C.field_r + var5_int) {
            IntrusiveNodeHashTable.pushSpriteRenderTarget(1, this.field_I);
            for (var7 = -this.field_C.field_r + (this.width + this.field_A); 2 * this.field_K < var7; var7 = var7 - 2 * this.field_K) {
            }
            param0.draw(-var7, 0);
            param0.draw(-var7 + this.field_K * 2, 0);
            this.field_C.drawMultiply(0, 0);
            MessageKeys.popRasterState(false);
            this.field_I.draw(-this.field_C.field_r + var5_int, param1);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("hm.RA(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static String normalizeDisplayName(byte param0, CharSequence param1) {
        int var7 = 0;
        StringBuilder discarded$0 = null;
        Object stackIn_3_0 = null;
        Object stackIn_16_0 = null;
        Object stackIn_27_0 = null;
        String stackIn_29_0 = null;
        RuntimeException stackIn_32_0 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        StringBuilder var6 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = Terraphoenix.field_V;
        try {
          if (param1 == null) {
            stackIn_3_0 = null;
            return (String) (stackIn_3_0);
          }
          var2_int = 0;
          var3 = param1.length();
          while (var2_int < var3) {
            if (TutorialController.isNameSeparator((byte) 114, param1.charAt(var2_int))) {
              var2_int++;
              continue;
            }
            break;
          }
          while (var3 > var2_int) {
            if (TutorialController.isNameSeparator((byte) 110, param1.charAt(-1 + var3))) {
              var3--;
              continue;
            }
            break;
          }
          var5 = 33 / ((-61 - param0) / 40);
          var4 = -var2_int + var3;
          if (var4 < 1) {
            return null;
          }
          if (var4 > 12) {
            stackIn_16_0 = null;
            return (String) (stackIn_16_0);
          }
          var6 = new StringBuilder(var4);
          for (var7 = var2_int; var3 > var7; var7++) {
            var8 = param1.charAt(var7);
            if (ClientScreenState.isAllowedDisplayNameCharacter((char) var8, (byte) 106)) {
              var9 = ModalDialog.normalizeAccountNameCharacter((char) var8, (byte) -128);
              if (0 != var9) {
                discarded$0 = var6.append((char) var9);
              }
            }
          }
          if (0 != var6.length()) {
            stackIn_29_0 = var6.toString();
            return stackIn_29_0;
          }
          stackIn_27_0 = null;
          return (String) (stackIn_27_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_32_0 = var2;
          stackIn_32_1 = new StringBuilder().append("hm.QA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_32_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_Q = param0;
        this.field_B = param2;
        if (param1 != -7062047) {
          Sprite var5 = (Sprite) null;
          this.drawStripeTexture((Sprite) null, 79, -24, 37);
        }
        this.field_E = 8355711 & param0 >> 1;
        this.field_F = param2 >> 1 & 8355711;
        this.refreshTextures((byte) -43);
    }

    public static void clearStaticReferences(boolean param0) {
        field_G = null;
        if (!param0) {
          return;
        }
        field_J = null;
        field_H = null;
    }

    final void updatePointer(UiWidget param0, int param1, int param2, int param3) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param3 < 25) {
            this.field_M = 79;
          }
          if (this.field_P) {
            this.field_A = this.field_A + 1;
            if (this.field_A > this.field_K * 2) {
              this.field_A = this.field_A - 2 * this.field_K;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("hm.B(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void refreshTextures(byte param0) {
        this.field_D = new Sprite[]{this.createStripeTexture(this.field_B, -27888, this.field_Q), this.createStripeTexture(this.field_F, -27888, this.field_E)};
        int var2 = -120 % ((12 - param0) / 40);
        this.field_C = this.createCapMask(0);
        this.field_z = this.field_C.copyMirroredHorizontally();
        this.field_I = new Sprite(this.height >> 1, this.height);
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, (param5 & 16711422) >> 1, (param6 & 16711422) >> 1);
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_B = param5;
        this.field_F = param7;
        this.field_K = param4;
        this.field_E = param8;
        this.field_Q = param6;
        this.setBounds(param1, (byte) 113, param2, param0, param3);
    }

    static {
        field_H = "    Your soldier";
        field_G = "Left click to throw grenade";
        field_J = "SUCCESS";
    }
}
