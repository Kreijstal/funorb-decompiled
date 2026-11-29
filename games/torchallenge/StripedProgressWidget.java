/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiComponent {
    int field_A;
    private int field_F;
    private Sprite[] field_B;
    private int field_J;
    private int field_D;
    static QuickChatFieldType field_C;
    private Sprite field_O;
    private Sprite field_N;
    private int field_Q;
    private Sprite field_E;
    private int field_I;
    boolean field_L;
    static int[] field_K;
    static boolean field_P;
    private int field_H;
    static BitmapFont field_G;

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 <= 114) {
          return;
        }
        field_G = null;
        field_K = null;
        field_C = null;
    }

    final static void resendPendingSavedGamePackets(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        SavedGameUpdate var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = TorChallenge.field_F ? 1 : 0;
        try {
          var4 = (SavedGameUpdate) (FullscreenStatusDialog.field_cb.first((byte) -43));
          while (var4 != null) {
            LoadingStatusAndSavePackets.writeSaveGameUpdatePacket((byte) 61, param1, var4);
            var4 = (SavedGameUpdate) (FullscreenStatusDialog.field_cb.next(param0 + 26175));
          }
          if (param0 != -26445) {
            field_G = (BitmapFont) null;
          }
          var2 = StatefulWidgetStyle.field_w.first((byte) 111);
          while (var2 != null) {
            EmailLoginCredentials.writeLoadSavedGameRequest(param1, -117);
            var2 = StatefulWidgetStyle.field_w.next(-270);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2_ref), "ek.C(" + param0 + ',' + param1 + ')');
        }
    }

    final void setBounds(byte param0, int param1, int param2, int param3, int param4) {
        if (param0 <= 100) {
          this.field_D = 71;
        }
        super.setBounds((byte) 108, param1, param2, param3, param4);
        this.refreshTextures(483);
    }

    private final void drawStripeTexture(int param0, int param1, Sprite param2, int param3) {
        int var6 = 0;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var7 = 0;
        int var8 = 0;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var5_int = param0 + this.field_p;
          DefaultTextWidgetRenderer.pushIntersectedRasterClip(this.field_l + param3, this.field_O.storedWidth + param0, param3, -this.field_O.storedWidth + var5_int, param1 - 13469);
          for (var6 = param0 - this.field_F; var6 < var5_int; var6 = var6 + param2.storedWidth) {
            param2.drawTransparent(var6, param3);
          }
          if (param1 != 13470) {
            this.field_F = -127;
          }
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
          if (SoftwareRasterizer.field_a <= this.field_O.storedWidth + param0) {
            FullscreenFocusCanvas.pushSpriteRasterTarget(-86, this.field_E);
            param2.drawTransparent(-this.field_F, 0);
            param2.drawTransparent(-this.field_F + this.field_Q * 2, 0);
            this.field_N.drawMultiply(0, 0);
            RasterStateAndInterfaceResources.popRasterState((byte) -9);
            this.field_E.drawTransparent(param0, param3);
          }
          if (SoftwareRasterizer.field_c >= -this.field_O.storedWidth + var5_int) {
            FullscreenFocusCanvas.pushSpriteRasterTarget(param1 - 13345, this.field_E);
            for (var7 = this.field_F + (this.field_p - this.field_O.storedWidth); 2 * this.field_Q < var7; var7 = var7 - this.field_Q * 2) {
            }
            param2.drawTransparent(-var7, 0);
            param2.drawTransparent(2 * this.field_Q - var7, 0);
            this.field_O.drawMultiply(0, 0);
            RasterStateAndInterfaceResources.popRasterState((byte) -9);
            this.field_E.drawTransparent(-this.field_O.storedWidth + var5_int, param3);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_17_0 = var5;
          stackIn_17_1 = new StringBuilder().append("ek.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param3).append(')').toString());
        }
    }

    private final Sprite createCapMask(int param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = TorChallenge.field_F ? 1 : 0;
        int var2 = this.field_l >> 1;
        Sprite var3 = new Sprite(var2, this.field_l);
        FullscreenFocusCanvas.pushSpriteRasterTarget(param0 + 120, var3);
        if (param0 != 1) {
          this.field_O = (Sprite) null;
        }
        for (var4 = 0; var4 < this.field_l; var4++) {
          for (var5 = 0; var5 < var2; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (-var4 + this.field_l));
            var8 = 1;
            if (1.0 > var6) {
              var6 = Math.sqrt(-var6 + 1.0);
              var8 = !(var6 >= 1.0) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 16 | (var8 | var8 << 8));
          }
        }
        RasterStateAndInterfaceResources.popRasterState((byte) -9);
        return var3;
    }

    final void setColours(int param0, int param1, int param2) {
        this.field_J = param1 >> 1 & 8355711;
        this.field_D = param1;
        if (param0 != 23927) {
          this.field_I = 76;
        }
        this.field_H = param2;
        this.field_I = (16711422 & param2) >> 1;
        this.refreshTextures(param0 - 23444);
    }

    final void updatePointer(UiComponent param0, int param1, byte param2, int param3) {
        Sprite discarded$1 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (this.field_L) {
            this.field_F = this.field_F + 1;
            if (2 * this.field_Q < this.field_F) {
              this.field_F = this.field_F - 2 * this.field_Q;
            }
          }
          if (param2 > -97) {
            discarded$1 = this.createCapMask(67);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_8_0 = var5;
          stackIn_8_1 = new StringBuilder().append("ek.U(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static byte[] copyBytes(byte[] param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        byte[] var3 = null;
        byte[] stackIn_2_0 = null;
        byte[] stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = param0.length;
          var3 = new byte[var2_int];
          ArrayBlockSupport.copyByteRange(param0, 0, var3, 0, var2_int);
          if (param1 < -37) {
            stackIn_4_0 = var3;
            return stackIn_4_0;
          }
          stackIn_2_0 = (byte[]) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_7_0 = var2;
          stackIn_7_1 = new StringBuilder().append("ek.J(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void queueOfflinePlayOrReloadAction(int param0) {
        if (param0 != 1) {
          field_C = (QuickChatFieldType) null;
        }
        TextFieldFrameRenderer.setPendingAccountDialogAction(true, 4);
    }

    final static void reloadAppletPage(byte param0, java.applet.Applet param1) {
        try {
          int var2_int = 0;
          String var3 = null;
          int var4 = 0;
          String var5 = null;
          java.net.URL var6 = null;
          var2_int = -69 % ((param0 + 1) / 44);
          try {
            var3 = param1.getDocumentBase().getFile();
            var4 = var3.indexOf('?');
            var5 = "reload.ws";
            if (0 <= var4) {
              var5 = var5 + var3.substring(var4);
            }
            var6 = new java.net.URL(param1.getCodeBase(), var5);
            param1.getAppletContext().showDocument(CheckboxRenderer.applySessionOverridesToUrl(var6, -1, param1), "_self");
          } catch (Exception exception) {
            exception.printStackTrace();
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void refreshTextures(int param0) {
        this.field_B = new Sprite[]{this.createStripeTexture(false, this.field_H, this.field_D), this.createStripeTexture(false, this.field_I, this.field_J)};
        this.field_O = this.createCapMask(param0 ^ 482);
        this.field_N = this.field_O.copyMirroredHorizontally();
        if (param0 != 483) {
          Sprite var3 = (Sprite) null;
          this.drawStripeTexture(-14, 14, (Sprite) null, 57);
        }
        this.field_E = new Sprite(this.field_l >> 1, this.field_l);
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        if (0 != param3) {
          return;
        }
        int var5 = param1 + this.field_m;
        int var6 = param0 + this.field_i;
        if (param2) {
          return;
        }
        this.drawStripeTexture(var5, 13470, this.field_B[0], var6);
        if (this.field_A < 65536) {
          DefaultTextWidgetRenderer.pushIntersectedRasterClip(var6 + this.field_l, var5 + (this.field_p * this.field_A >> 16), var6, var5 + this.field_p, 1);
          this.drawStripeTexture(var5, 13470, this.field_B[1], var6);
          RasterStateAndInterfaceResources.popRasterState((byte) -9);
        }
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_J = param7;
        this.field_Q = param4;
        this.field_D = param5;
        this.field_H = param6;
        this.field_I = param8;
        this.setBounds((byte) 127, param0, param3, param2, param1);
    }

    private final Sprite createStripeTexture(boolean param0, int param1, int param2) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = TorChallenge.field_F ? 1 : 0;
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        if (param0) {
          return (Sprite) null;
        }
        Sprite var14 = new Sprite(this.field_Q * 2, this.field_l);
        FullscreenFocusCanvas.pushSpriteRasterTarget(-126, var14);
        int var5 = this.field_l >> 1;
        for (var6 = 0; this.field_l > var6; var6++) {
          var7 = (-1 + this.field_Q * 2) * (var6 >> 1) % (2 * this.field_Q);
          var8 = 16711935 & param2;
          var9 = param2 & 65280;
          var10 = -var5 + var6;
          var11 = 128 + (int)(Math.sqrt((double)(var5 * var5 - var10 * var10)) / (double)var5 * 128.0);
          var12 = var11 >= 256 ? var9 | var8 : (-16711936 & var11 * var8 | 16711680 & var9 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_Q, var12);
          var9Lifetime1 = param1 & 65280;
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_Q * 2, var6, this.field_Q, var12);
          var8Lifetime1 = 16711935 & param1;
          var12Lifetime1 = 256 > var11 ? (var11 * var9Lifetime1 & 16711680 | -16711936 & var8Lifetime1 * var11) >>> 8 : var9Lifetime1 | var8Lifetime1;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_Q, var6, this.field_Q, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_Q, var6, this.field_Q, var12Lifetime1);
        }
        RasterStateAndInterfaceResources.popRasterState((byte) -9);
        return var14;
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, (16711422 & param5) >> 1, (param6 & 16711422) >> 1);
    }

    static {
        field_C = new QuickChatFieldType(8, 0, 4, 1);
        field_K = new int[8192];
        field_P = false;
    }
}
