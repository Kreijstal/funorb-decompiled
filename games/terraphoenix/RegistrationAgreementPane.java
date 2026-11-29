/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RegistrationAgreementPane extends WidgetContainer implements TextHotspotListener, WidgetActivationListener {
    private InteractiveWidget field_G;
    static ModalDialogHost field_J;
    static String field_I;
    private AccountCreationResultPanel field_H;
    private RichTextWidget field_F;

    RegistrationAgreementPane(AccountCreationResultPanel param0) {
        super(0, 0, 288, 0, (WidgetActionListener) null);
        String var7 = null;
        int var3 = 0;
        DefaultTextWidgetRenderer var4 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          this.field_H = param0;
          this.field_G = new InteractiveWidget(DialogFadePhase.field_e, (WidgetEventListener) null);
          this.field_G.listener = (WidgetActionListener) ((Object) new ActionButtonStyle());
          var7 = MessageKeys.substituteIndexedPlaceholders(new String[]{this.getAgreementLinkOpeningTag((byte) -69), this.getAgreementLinkClosingTag(false)}, -1, ArchiveRequest.field_y);
          var3 = 20;
          var4 = new DefaultTextWidgetRenderer(WeightedObjectCache.field_e, 0, 0, 0, 0, 16777215, -1, 3, 0, WeightedObjectCache.field_e.field_s, -1, 2147483647, true);
          this.field_F = new RichTextWidget(var7, var4);
          this.field_F.field_x = "";
          this.field_F.setHotspotTooltip(0, AccountConnectionState.field_b, (byte) 126);
          this.field_F.setHotspotTooltip(1, AccountConnectionState.field_b, (byte) 25);
          this.field_F.field_r = (WidgetEventListener) (this);
          this.field_F.width = -40 + this.width;
          this.field_F.setTextBounds(var3, -96, 26, -40 + this.width);
          var3 = var3 + (15 + this.field_F.height);
          this.addChild((byte) 95, this.field_F);
          var5 = 4;
          var6 = 200;
          this.field_G.setBounds(var3, (byte) 46, var6, 300 - var6 >> 1, 40);
          this.field_G.field_r = (WidgetEventListener) (this);
          this.addChild((byte) 95, this.field_G);
          this.setBounds(0, (byte) 64, 300, 0, var5 + (var3 + 55));
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "cl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final String getAgreementLinkOpeningTag(byte param0) {
        int var2 = -98 / ((param0 - 56) / 33);
        return "<u=2164A2><col=2164A2>";
    }

    public static void clearClientDialogStatics(byte param0) {
        field_I = null;
        field_J = null;
        if (param0 <= 110) {
          Sprite var2 = (Sprite) null;
          RegistrationAgreementPane.drawSpriteWithHorizontalOpacityGradient(-65, 31, (byte) -36, (Sprite) null, -121, -18);
        }
    }

    public final void onTextHotspotActivated(byte param0, RichTextWidget param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Terraphoenix.field_V;
        try {
          var5_int = -51 / ((param0 + 10) / 40);
          if (param3 == 0) {
            TextLayout.selectLegalDocument((byte) -29, "terms.ws");
          } else {
            if (1 != param3) {
              if (param3 == 2) {
                TextLayout.selectLegalDocument((byte) -29, "conduct.ws");
              }
            } else {
              TextLayout.selectLegalDocument((byte) -29, "privacy.ws");
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("cl.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static AchievementUpdateRequest queueAndSendAchievementUpdate(int param0, int param1, int param2, int param3, int param4, int param5, int param6, byte param7) {
        if (param7 != 43) {
          Sprite var9 = (Sprite) null;
          RegistrationAgreementPane.drawSpriteWithHorizontalOpacityGradient(-72, 87, (byte) 30, (Sprite) null, -31, 97);
        }
        AchievementUpdateRequest var8 = new AchievementUpdateRequest(param3, param6, param1, param4, param2, param5);
        ActionButtonStyle.field_s.addFirst(var8, -16611);
        ClientStartupAndLoginServices.writeAchievementUpdate(param0, var8, (byte) -7);
        return var8;
    }

    private final String getAgreementLinkClosingTag(boolean param0) {
        if (param0) {
          RegistrationAgreementPane.clearClientDialogStatics((byte) -109);
        }
        return "</col></u>";
    }

    final boolean handleKey(char param0, UiWidget param1, int param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_6_0 = false;
        boolean stackIn_10_0 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, param3)) {
            return true;
          }
          if (param3 == 98) {
            stackIn_6_0 = this.focusPreviousChild(48, param1);
            return stackIn_6_0;
          }
          if (param3 != 99) {
            return false;
          }
          stackIn_10_0 = this.focusNextChild(param1, (byte) 92);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("cl.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void drawSpriteWithHorizontalOpacityGradient(int param0, int param1, byte param2, Sprite param3, int param4, int param5) {
        int incrementValue$0 = 0;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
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
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var15Lifetime1;
        int var15Lifetime2;
        int var15Lifetime3;
        var21 = Terraphoenix.field_V;
        try {
          var6_int = (-param0 + param5 << 8) / param3.field_q;
          var7 = (param0 << 8) + var6_int * param3.field_p;
          param4 = param4 + param3.field_v;
          param1 = param1 + param3.field_p;
          var8 = param4 * SoftwareRasterizer.field_k + param1;
          var9 = 0;
          var10 = param3.field_t;
          var11 = param3.field_r;
          var12 = -var11 + SoftwareRasterizer.field_k;
          var13 = 9 / ((param2 - 24) / 56);
          if (SoftwareRasterizer.field_d > param4) {
            var15 = SoftwareRasterizer.field_d - param4;
            var9 = var9 + var15 * var11;
            var8 = var8 + SoftwareRasterizer.field_k * var15;
            var10 = var10 - var15;
            param4 = SoftwareRasterizer.field_d;
          }
          var14 = 0;
          if (SoftwareRasterizer.field_b > param1) {
            var15Lifetime1 = -param1 + SoftwareRasterizer.field_b;
            var9 = var9 + var15Lifetime1;
            var12 = var12 + var15Lifetime1;
            param1 = SoftwareRasterizer.field_b;
            var7 = var7 + var15Lifetime1 * var6_int;
            var8 = var8 + var15Lifetime1;
            var11 = var11 - var15Lifetime1;
            var14 = var14 + var15Lifetime1;
          }
          if (param4 + var10 > SoftwareRasterizer.field_c) {
            var10 = var10 - (-SoftwareRasterizer.field_c + (param4 + var10));
          }
          if (SoftwareRasterizer.field_f < var11 + param1) {
            var15Lifetime2 = -SoftwareRasterizer.field_f + param1 + var11;
            var11 = var11 - var15Lifetime2;
            var12 = var12 + var15Lifetime2;
            var14 = var14 + var15Lifetime2;
          }
          if (0 < var11 &&
            var10 > 0) {
            for (param4 = -var10; param4 < 0; param4++) {
              var15Lifetime3 = var7;
              for (param1 = -var11; param1 < 0; param1++) {
                var16 = var15Lifetime3 >> 8;
                var15Lifetime3 = var15Lifetime3 + var6_int;
                var17 = -var16 + 256;
                if (var16 >= 0) {
                  incrementValue$0 = var9;
                  var9++;
                  var18 = param3.pixels[incrementValue$0];
                  if (var18 != 0) {
                    if (var16 > 255) {
                      SoftwareRasterizer.field_i[var8] = var18;
                    } else {
                      var19 = SoftwareRasterizer.field_i[var8];
                      var20 = 16711935 & (var19 & 16711935) * var17 + (var18 & 16711935) * var16 >> 8;
                      SoftwareRasterizer.field_i[var8] = var20 + AppletAndClientServices.bitwiseAnd(AppletAndClientServices.bitwiseAnd(65280, var19) * var17 + AppletAndClientServices.bitwiseAnd(65280, var18) * var16 >> 8, 65280);
                    }
                  }
                  var8++;
                } else {
                  var9++;
                  var8++;
                }
              }
              var9 = var9 + var14;
              var8 = var8 + var12;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_31_0 = var6;
          stackIn_31_1 = new StringBuilder().append("cl.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        try {
          if (this.field_G == param0) {
            CampaignDataRequest.resumeAccountCreation((byte) 114);
            this.field_H.closeDialog((byte) -126);
          }
          int var6_int = 15 / ((param4 + 5) / 57);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "cl.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    static {
        field_I = "Error connecting to server. Please try using a different server.";
    }
}
