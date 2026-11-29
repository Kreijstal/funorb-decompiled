/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiWidget {
    private int field_y;
    int field_L;
    static String field_B;
    private int field_x;
    static String field_D;
    private int field_I;
    private int field_J;
    private int field_A;
    private Sprite field_G;
    static int field_F;
    boolean field_M;
    private Sprite field_H;
    private Sprite field_E;
    private int field_z;
    private Sprite[] field_C;

    public static void clearProgressWidgetStatics(boolean param0) {
        if (param0) {
          StripedProgressWidget.getCurrentAccountIdentifier(-16);
        }
        field_B = null;
        field_D = null;
    }

    private final void refreshTextures(int param0) {
        this.field_C = new Sprite[]{this.createStripeTexture(this.field_J, this.field_I, (byte) 49), this.createStripeTexture(this.field_y, this.field_z, (byte) 49)};
        this.field_E = this.createCapMask(false);
        if (param0 != -917474783) {
          StripedProgressWidget.getCurrentAccountIdentifier(84);
        }
        this.field_H = this.field_E.copyMirroredHorizontally();
        this.field_G = new Sprite(this.height >> 1, this.height);
    }

    final static String replaceCharacter(String param0, char param1, String param2, int param3) {
        StringBuilder discarded$2 = null;
        StringBuilder discarded$0 = null;
        StringBuilder discarded$1 = null;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        int var12 = 0;
        String stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        StringBuilder var9 = null;
        int var10 = 0;
        int var11 = 0;
        var12 = Torquing.field_u;
        try {
          var4_int = param0.length();
          var5 = param2.length();
          var6 = var4_int;
          var7 = -1 + var5;
          var8 = -94 / ((-7 - param3) / 41);
          if (var7 != 0) {
            var9_int = 0;
            while (true) {
              var9_int = param0.indexOf((int) param1, var9_int);
              if (var9_int < 0) {
                break;
              }
              var6 = var6 + var7;
              var9_int++;
            }
          }
          var9 = new StringBuilder(var6);
          var10 = 0;
          while (true) {
            var11 = param0.indexOf((int) param1, var10);
            if (var11 < 0) {
              discarded$2 = var9.append(param0.substring(var10));
              stackIn_11_0 = var9.toString();
              return stackIn_11_0;
            }
            discarded$0 = var9.append(param0.substring(var10, var11));
            var10 = var11 + 1;
            discarded$1 = var9.append(param2);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("kf.G(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    private final Sprite createStripeTexture(int param0, int param1, byte param2) {
        int var6 = 0;
        int var5;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        Sprite var14;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        var13 = Torquing.field_u;
        var14 = new Sprite(this.field_A * 2, this.height);
        GzipDecompressor.pushSpriteRasterTarget((byte) -116, var14);
        var5 = this.height >> 1;
        for (var6 = 0; this.height > var6; var6++) {
          var7 = (var6 >> 1) * (2 * this.field_A - 1) % (2 * this.field_A);
          var8 = 16711935 & param0;
          var9 = 65280 & param0;
          var10 = var6 - var5;
          var11 = (int)(128.0 * (Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5)) + 128;
          if (var11 < 256) {
            stackIn_7_0 = (-16711936 & var11 * var8 | var11 * var9 & 16711680) >>> 8;
          } else {
            stackIn_7_0 = var9 | var8;
          }
          var12 = stackIn_7_0;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_A, var12);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_A * 2, var6, this.field_A, var12);
          var8Lifetime1 = 16711935 & param1;
          var9Lifetime1 = 65280 & param1;
          if (256 <= var11) {
            stackIn_10_0 = var8Lifetime1 | var9Lifetime1;
          } else {
            stackIn_10_0 = (var11 * var8Lifetime1 & -16711936 | 16711680 & var9Lifetime1 * var11) >>> 8;
          }
          var12Lifetime1 = stackIn_10_0;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_A, var6, this.field_A, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_A, var6, this.field_A, var12Lifetime1);
        }
        if (param2 != 49) {
          this.setColours(-42, -27, (byte) -8);
        }
        RasterStateSupport.popRasterState(127);
        return var14;
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, 8355711 & param5 >> 1, 8355711 & param6 >> 1);
    }

    final static void resendArchiveFileKeyRequests(int param0, int param1) {
        int var3 = 0;
        String var4 = null;
        ArchiveFileKeyRequest var5 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = Torquing.field_u;
        try {
          var5 = (ArchiveFileKeyRequest) (ContactRosterEntry.field_nb.beginBackward(0));
          while (var5 != null) {
            ArchiveConnectionProgress.sendArchiveFileKeyRequest(var5, true, param0);
            var5 = (ArchiveFileKeyRequest) (ContactRosterEntry.field_nb.nextBackward(-24059));
          }
          if (param1 != -8190) {
            var4 = (String) null;
            StripedProgressWidget.replaceCharacter((String) null, 'ￕ', (String) null, 48);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2), "kf.F(" + param0 + ',' + param1 + ')');
        }
    }

    final void setBounds(byte param0, int param1, int param2, int param3, int param4) {
        int var6 = -126 / ((66 - param0) / 57);
        super.setBounds((byte) 125, param1, param2, param3, param4);
        this.refreshTextures(-917474783);
    }

    private final Sprite createCapMask(boolean param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = Torquing.field_u;
        int var2 = this.height >> 1;
        Sprite var3 = new Sprite(var2, this.height);
        GzipDecompressor.pushSpriteRasterTarget((byte) 81, var3);
        for (var4 = 0; var4 < this.height; var4++) {
          for (var5 = 0; var2 > var5; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (this.height - var4));
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(-var6 + 1.0);
              var8 = 1.0 <= var6 ? 255 : (int)(var6 * 255.0);
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 16 | (var8 | var8 << 8));
          }
        }
        if (param0) {
          this.drawWidget(74, (byte) 84, -119, 72);
        }
        RasterStateSupport.popRasterState(126);
        return var3;
    }

    final static String getCurrentAccountIdentifier(int param0) {
        String var1 = "";
        if (param0 != 17241) {
          field_D = (String) null;
        }
        if (TextureMetadata.field_k != null) {
          var1 = TextureMetadata.field_k.getAccountIdentifier(-116);
        }
        if (0 == var1.length()) {
          var1 = ThresholdTextureOperation.getLoggedInDisplayName(true);
        }
        if (var1.length() == 0) {
          var1 = field_B;
        }
        return var1;
    }

    private final void drawStripeTexture(int param0, Sprite param1, byte param2, int param3) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Torquing.field_u;
        try {
          var5_int = param0 + this.width;
          DialWidgetRenderer.pushClippedRasterState(var5_int - this.field_E.field_s, param0 + this.field_E.field_s, this.height + param3, param3, (byte) -99);
          var6 = param0 - this.field_x;
          if (param2 <= 105) {
            this.field_C = (Sprite[]) null;
          }
          while (var5_int > var6) {
            param1.draw(var6, param3);
            var6 = var6 + param1.field_s;
          }
          RasterStateSupport.popRasterState(124);
          if (param0 + this.field_E.field_s >= SoftwareRasterizer.field_k) {
            GzipDecompressor.pushSpriteRasterTarget((byte) -119, this.field_G);
            param1.draw(-this.field_x, 0);
            param1.draw(-this.field_x + 2 * this.field_A, 0);
            this.field_H.drawMultiply(0, 0);
            RasterStateSupport.popRasterState(124);
            this.field_G.draw(param0, param3);
          }
          if (var5_int - this.field_E.field_s <= SoftwareRasterizer.field_a) {
            GzipDecompressor.pushSpriteRasterTarget((byte) 119, this.field_G);
            for (var7 = -this.field_E.field_s + this.width + this.field_x; var7 > 2 * this.field_A; var7 = var7 - 2 * this.field_A) {
            }
            param1.draw(-var7, 0);
            param1.draw(2 * this.field_A - var7, 0);
            this.field_E.drawMultiply(0, 0);
            RasterStateSupport.popRasterState(125);
            this.field_G.draw(-this.field_E.field_s + var5_int, param3);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("kf.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final void setColours(int param0, int param1, byte param2) {
        this.field_y = 8355711 & param1 >> 1;
        this.field_I = param0;
        if (param2 != 125) {
          this.field_G = (Sprite) null;
        }
        this.field_J = param1;
        this.field_z = (param0 & 16711422) >> 1;
        this.refreshTextures(-917474783);
    }

    final static void showLoginWithRememberedAddress(byte param0) {
        String var2 = (String) null;
        TextLayout.replaceLoginPanel((String) null, -32082, ContactCandidateSupport.field_a);
        if (param0 >= -45) {
          field_D = (String) null;
        }
    }

    final void drawWidget(int param0, byte param1, int param2, int param3) {
        if (param0 != 0) {
          return;
        }
        if (param1 > -7) {
          this.field_x = -1;
        }
        int var5 = this.x + param3;
        int var6 = this.y + param2;
        this.drawStripeTexture(var5, this.field_C[0], (byte) 125, var6);
        if (this.field_L < 65536) {
          DialWidgetRenderer.pushClippedRasterState(this.width + var5, var5 + (this.width * this.field_L >> 16), this.height + var6, var6, (byte) -98);
          this.drawStripeTexture(var5, this.field_C[1], (byte) 124, var6);
          RasterStateSupport.popRasterState(125);
        }
    }

    final void updatePointer(int param0, UiWidget param1, int param2, int param3) {
        int var5_int = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          var5_int = -100 % ((param0 + 28) / 43);
          if (this.field_M) {
            this.field_x = this.field_x + 1;
            if (this.field_x > 2 * this.field_A) {
              this.field_x = this.field_x - this.field_A * 2;
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("kf.P(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_z = param8;
        this.field_J = param5;
        this.field_A = param4;
        this.field_I = param6;
        this.field_y = param7;
        this.setBounds((byte) -122, param0, param1, param3, param2);
    }

    static {
        field_B = "Player";
        field_D = "Unpacking levels";
    }
}
