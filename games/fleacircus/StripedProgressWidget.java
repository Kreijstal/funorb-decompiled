/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StripedProgressWidget extends UiComponent {
    static IntrusiveDeque field_O;
    int field_I;
    private int field_N;
    private RgbSprite[] field_E;
    private RgbSprite field_F;
    private int field_B;
    private int field_L;
    private int field_K;
    private int field_C;
    private RgbSprite field_P;
    static BeveledMenuButton field_D;
    static volatile int field_J;
    private int field_G;
    static QuickChatParameterType field_A;
    private RgbSprite field_M;
    static BitmapFont field_Q;
    boolean field_H;

    private final RgbSprite createStripeTexture(int param0, int param1, int param2) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var6 = 0;
        int var13 = fleas.field_A ? 1 : 0;
        RgbSprite var14 = new RgbSprite(this.field_N * 2, this.field_j);
        int var8Lifetime1;
        int var9Lifetime1;
        int var12Lifetime1;
        int var6Lifetime1;
        TextFieldValidator.pushSpriteRasterTarget(var14, 45);
        int var5 = this.field_j >> 1;
        for (var6 = 0; this.field_j > var6; var6++) {
          var7 = (this.field_N * 2 - 1) * (var6 >> 1) % (2 * this.field_N);
          var8 = 16711935 & param1;
          var9 = param1 & 65280;
          var10 = var6 - var5;
          var11 = 128 + (int)(Math.sqrt((double)(-(var10 * var10) + var5 * var5)) / (double)var5 * 128.0);
          var12 = var11 >= 256 ? var9 | var8 : (16711680 & var11 * var9 | -16711936 & var8 * var11) >>> 8;
          SoftwareRasterizer.drawHorizontalLine(var7, var6, this.field_N, var12);
          var8Lifetime1 = 16711935 & param0;
          var9Lifetime1 = param0 & 65280;
          SoftwareRasterizer.drawHorizontalLine(var7 - this.field_N * 2, var6, this.field_N, var12);
          var12Lifetime1 = 256 > var11 ? (16711680 & var9Lifetime1 * var11 | var8Lifetime1 * var11 & -16711936) >>> 8 : var9Lifetime1 | var8Lifetime1;
          SoftwareRasterizer.drawHorizontalLine(var7 + this.field_N, var6, this.field_N, var12Lifetime1);
          SoftwareRasterizer.drawHorizontalLine(-this.field_N + var7, var6, this.field_N, var12Lifetime1);
        }
        AwardListRequest.restoreSavedRasterState(-121);
        var6Lifetime1 = 83 % ((9 - param2) / 48);
        return var14;
    }

    final static void requestAccountLegalPage(int param0, String param1) {
        ReflectionCheckRequest.field_m = param1;
        if (param0 != -15493) {
          return;
        }
        try {
          CachedArchiveSource.queueAccountInterfaceAction((byte) -105, 12);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "lk.HA(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void updatePointer(int param0, int param1, UiComponent param2, byte param3) {
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        try {
          if (param3 > -85) {
            return;
          }
          if (this.field_H) {
            this.field_B = this.field_B + 1;
            if (this.field_N * 2 < this.field_B) {
              this.field_B = this.field_B - this.field_N * 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("lk.I(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(')').toString());
        }
    }

    final static LoginCredentials createLoginCredentials(String param0, boolean param1, byte param2, String param3) {
        long var4_long = 0L;
        RuntimeException var4 = null;
        Object var6 = null;
        String var7 = null;
        CharSequence var8 = null;
        LoginCredentials stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_long = 0L;
          if (param2 != -35) {
            var7 = (String) null;
            StripedProgressWidget.requestAccountLegalPage(63, (String) null);
          }
          var6 = null;
          if (param3.indexOf('@') != -1) {
            var6 = param3;
          } else {
            var8 = (CharSequence) ((Object) param3);
            var4_long = LoginCredentialType.encodeBase37AccountName(var8, (byte) -126);
          }
          stackIn_6_0 = TextFieldValidator.createCredentialsForLoginType(param1, var4_long, (byte) 84, (String) (var6), param0);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("lk.AA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, boolean param2, int param3) {
        if (0 != param3) {
          return;
        }
        if (!param2) {
          return;
        }
        int var5 = param1 + this.field_y;
        int var6 = this.field_z + param0;
        this.drawStripeTexture(this.field_E[0], var6, 0, var5);
        if (this.field_I < 65536) {
          TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -52, var5 + this.field_u, var5 + (this.field_u * this.field_I >> 16), var6 + this.field_j, var6);
          this.drawStripeTexture(this.field_E[1], var6, 0, var5);
          AwardListRequest.restoreSavedRasterState(-68);
        }
    }

    final static int pollNoticeMenuAction(int param0) {
        int stackIn_12_0 = 0;
        int stackIn_28_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        int var6 = 0;
        int var7 = 0;
        var7 = fleas.field_A ? 1 : 0;
        try {
          var1_int = 0;
          var2 = 0;
          while (SecondaryNodeDeque.pollKeyboardEvent(-113)) {
            TutorialAndNoticeDrawing.field_a.handleVerticalNavigation(0);
            if (TutorialAndNoticeDrawing.field_a.isActivationRequested(-66)) {
              var1_int = 1;
            }
            if (FireworkParticle.field_a != 13) {
              continue;
            }
            var2 = 1;
          }
          TutorialAndNoticeDrawing.field_a.updatePointerSelection(105, AccountDialogSupport.findNoticeOptionAt(GameAudioResources.field_d, EmailValidationError.field_e, 96), AccountDialogSupport.findNoticeOptionAt(WeightedLruCache.field_f, LoginCredentials.field_b, 115));
          if (TutorialAndNoticeDrawing.field_a.isActivationRequested(-46)) {
            var1_int = 1;
          }
          if (param0 != 10999) {
            stackIn_12_0 = 108;
            return stackIn_12_0;
          }
          var3 = 0;
          if (var1_int != 0 &&
            TutorialAndNoticeDrawing.field_a.field_k >= 0) {
            var3 = ProxyAuthenticationRequiredException.field_e[TutorialAndNoticeDrawing.field_a.field_k];
            if (var3 == 2 ||
              var3 == 5) {
              RadialSelectorWidget.dismissGameNoticeOverlay(124);
            }
          } else {
            if (var2 != 0 &&
              IntrusiveDeque.field_a != 2) {
              RadialSelectorWidget.dismissGameNoticeOverlay(-109);
            }
          }
          if (var3 == 0 &&
            2 == IntrusiveDeque.field_a) {
            var4 = -LoginBufferState.field_h + CorrectedClock.correctedCurrentTimeMillis((byte) -38);
            var6 = (int)((-var4 + 10999L) / 1000L);
            if (var6 <= 0) {
              GameAppletSupport.showClientNotice(5, 1, true);
              var3 = 2;
            }
          }
          stackIn_28_0 = var3;
          return stackIn_28_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "lk.EA(" + param0 + ')');
        }
    }

    private final RgbSprite createCapMask(byte param0) {
        int var4 = 0;
        int var5 = 0;
        double var6 = 0.0;
        int var8 = 0;
        int var9 = fleas.field_A ? 1 : 0;
        int var2 = this.field_j >> 1;
        RgbSprite var3 = new RgbSprite(var2, this.field_j);
        TextFieldValidator.pushSpriteRasterTarget(var3, 45);
        if (param0 != -15) {
          field_D = (BeveledMenuButton) null;
        }
        for (var4 = 0; this.field_j > var4; var4++) {
          for (var5 = 0; var5 < var2; var5++) {
            var6 = (double)var5 * (double)var5 / (double)(var4 * (-var4 + this.field_j));
            var8 = 1;
            if (var6 < 1.0) {
              var6 = Math.sqrt(1.0 - var6);
              var8 = !(1.0 <= var6) ? (int)(255.0 * var6) : 255;
            }
            SoftwareRasterizer.setPixel(var5, var4, var8 << 8 | var8 | var8 << 16);
          }
        }
        AwardListRequest.restoreSavedRasterState(-106);
        return var3;
    }

    StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        this(param0, param1, param2, param3, param4, param5, param6, 8355711 & param5 >> 1, (16711422 & param6) >> 1);
    }

    final void setBounds(int param0, int param1, int param2, int param3, int param4) {
        super.setBounds(param0, param1, param2, param3, param4);
        this.refreshTextures(124);
    }

    private final void drawStripeTexture(RgbSprite param0, int param1, int param2, int param3) {
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = fleas.field_A ? 1 : 0;
        try {
          var5_int = this.field_u + param3;
          TextHotspotBounds.saveRasterStateAndIntersectClip((byte) -52, var5_int - this.field_P.field_w, param3 + this.field_P.field_w, param1 + this.field_j, param1);
          var6 = -this.field_B + param3;
          if (param2 != 0) {
            field_A = (QuickChatParameterType) null;
          }
          while (var5_int > var6) {
            param0.draw(var6, param1);
            var6 = var6 + param0.field_w;
          }
          AwardListRequest.restoreSavedRasterState(param2 ^ -81);
          if (SoftwareRasterizer.field_l <= this.field_P.field_w + param3) {
            TextFieldValidator.pushSpriteRasterTarget(this.field_M, 45);
            param0.draw(-this.field_B, 0);
            param0.draw(this.field_N * 2 - this.field_B, 0);
            this.field_F.drawMultiply(0, 0);
            AwardListRequest.restoreSavedRasterState(-70);
            this.field_M.draw(param3, param1);
          }
          if (var5_int - this.field_P.field_w <= SoftwareRasterizer.field_h) {
            TextFieldValidator.pushSpriteRasterTarget(this.field_M, 45);
            for (var7 = this.field_B + (-this.field_P.field_w + this.field_u); var7 > this.field_N * 2; var7 = var7 - 2 * this.field_N) {
            }
            param0.draw(-var7, 0);
            param0.draw(-var7 + this.field_N * 2, 0);
            this.field_P.drawMultiply(0, 0);
            AwardListRequest.restoreSavedRasterState(-79);
            this.field_M.draw(-this.field_P.field_w + var5_int, param1);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_15_0 = var5;
          stackIn_15_1 = new StringBuilder().append("lk.JA(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isConnectionAllowed(int param0) {
        int var1 = 2 / ((param0 + 62) / 39);
        return true;
    }

    public static void clearStaticReferences(boolean param0) {
        field_O = null;
        field_D = null;
        field_Q = null;
        field_A = null;
        if (!param0) {
          StripedProgressWidget.clearStaticReferences(true);
        }
    }

    final static void advanceStartupLogoTick(byte param0) {
        if (BeveledMenuButton.field_z != 0 - SecondaryNodeDeque.field_c &&
          BeveledMenuButton.field_z != -SecondaryNodeDeque.field_c + 250) {
        }
        if (param0 != 35) {
          field_J = -59;
        }
        BeveledMenuButton.field_z = BeveledMenuButton.field_z + 1;
    }

    private final void refreshTextures(int param0) {
        if (param0 < 116) {
          return;
        }
        this.field_E = new RgbSprite[]{this.createStripeTexture(this.field_G, this.field_C, -117), this.createStripeTexture(this.field_L, this.field_K, 118)};
        this.field_P = this.createCapMask((byte) -15);
        this.field_F = this.field_P.copyMirroredHorizontally();
        this.field_M = new RgbSprite(this.field_j >> 1, this.field_j);
    }

    final static boolean shouldPollGameLogin(int param0) {
        boolean stackIn_7_0 = false;
        if (param0 != 10) {
          StripedProgressWidget.pollNoticeMenuAction(67);
        }
        stackIn_7_0 = (10 <= HighscoreSubmission.field_t) && (!PcmResampler.field_f) && (!DiskArchiveRequest.isGameSessionConnected(32391));
        return stackIn_7_0;
    }

    final void setColours(byte param0, int param1, int param2) {
        this.field_L = (param1 & 16711422) >> 1;
        this.field_G = param1;
        this.field_C = param2;
        this.field_K = 8355711 & param2 >> 1;
        if (param0 <= 77) {
          StripedProgressWidget.clearStaticReferences(false);
        }
        this.refreshTextures(119);
    }

    private StripedProgressWidget(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        this.field_L = param8;
        this.field_C = param5;
        this.field_G = param6;
        this.field_K = param7;
        this.field_N = param4;
        this.setBounds(param0, param2, param1, param3, 80);
    }

    static {
        field_O = new IntrusiveDeque();
        field_J = 0;
        field_A = new QuickChatParameterType(6, 0, 4, 2);
    }
}
