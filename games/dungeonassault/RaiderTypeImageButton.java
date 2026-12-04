/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaiderTypeImageButton extends DungeonImageButton {
    static QuickChatParameterType field_U;
    static SoundEffect[] field_T;
    static int field_P;
    static String field_S;
    RaiderDefinition field_Q;
    static boolean field_O;
    static String field_R;

    final static int calculateFixedPointAtan2(int param0, int param1, boolean param2) {
        if (!param2) {
          return 117;
        }
        if (param0 == 0) {
          if (0 == param1) {
            return 0;
          }
          if (param1 < 0) {
            return -2048;
          }
          return 2048;
        }
        if (param0 < 0) {
          if (0 == param1) {
            return 4096;
          }
          if (param1 >= 0) {
            return -DungeonLocalizationResources.measureFirstQuadrantAngle(-81, -param0, param1) + 4096;
          }
          return DungeonLocalizationResources.measureFirstQuadrantAngle(-89, -param0, -param1) - 4096;
        }
        if (0 == param1) {
          return 0;
        }
        if (param1 >= 0) {
          return DungeonLocalizationResources.measureFirstQuadrantAngle(-103, param0, param1);
        }
        return -DungeonLocalizationResources.measureFirstQuadrantAngle(-120, param0, -param1);
    }

    RaiderTypeImageButton(int param0, int param1, RaiderDefinition param2) {
        super(param0, param1, 0, 0, 0);
        int stackIn_7_0 = 0;
        int stackIn_13_0 = 0;
        BinaryBitmapFont stackIn_17_0 = null;
        String stackIn_17_1 = null;
        int stackIn_18_2 = 0;
        int stackIn_20_3;
        int stackIn_21_4;
        RuntimeException stackIn_33_0 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        String[] var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        int var14 = 0;
        int var15 = 0;
        RgbSprite var16 = null;
        RgbSprite var17 = null;
        String var19 = null;
        int var15Lifetime1;
        try {
          this.field_Q = param2;
          var19 = this.field_Q.field_F;
          var4 = var19;
          var5 = DungeonGridDimensions.getAdjustedRaiderRecruitmentCost(this.field_Q, 918);
          var6 = DialControlRenderer.wrapTextToWidthLimits(var19, new int[]{140, 88}, -78, DungeonOverviewScreen.field_v);
          var7 = var6.length * DungeonOverviewScreen.field_v.field_H + ChatMessage.field_b.field_H + 42;
          if (0 >= StrongCacheEntry.field_G) {
            stackIn_7_0 = (0 != (1 & this.field_Q.field_x)) ? 1 : 0;
          } else {
            stackIn_7_0 = 0;
          }
          var8 = stackIn_7_0;
          if (0 == DungeonProfileState.field_d.field_e) {
            stackIn_13_0 = (0 != (this.field_Q.field_x & 2)) ? 1 : 0;
          } else {
            stackIn_13_0 = 0;
          }
          var9 = stackIn_13_0;
          var10 = var8 | var9;
          var11 = new RgbSprite(140, var7);
          var12 = new RgbSprite(140, var7);
          var13 = new RgbSprite(140, var7);
          NormalMappedRenderTargetStack.pushColorRenderTarget(var11);
          SoftwareRasterizer.clearRaster();
          var14 = 0;
          for (var15 = 0; var6.length > var15; var15++) {
            var14 = var14 + ChatMessage.field_b.field_H;
            stackIn_17_0 = ChatMessage.field_b;
            stackIn_17_1 = var6[var15];
            if (var15 != 0) {
              stackIn_18_2 = ChatMessage.field_b.field_H;
            } else {
              stackIn_18_2 = 0;
            }
            stackIn_20_3 = var14;
            if (var10 == 0) {
              stackIn_21_4 = 16760832;
            } else {
              stackIn_21_4 = 8421504;
            }
            ((BinaryBitmapFont) (Object) stackIn_17_0).drawString(stackIn_17_1, stackIn_18_2, stackIn_20_3, stackIn_21_4, -1);
          }
          var14 = var14 + (ChatMessage.field_b.field_H + 2);
          if (var8 == 0) {
            if (var9 == 0) {
              ChatMessage.field_b.drawString(StandardContentDialog.substituteIndexedPlaceholders(new String[]{Integer.toString(var5 / 10)}, OverlayActionState.field_a, 30496), 52, var14, 12632256, -1);
            } else {
              ChatMessage.field_b.drawString(MatchingFieldValidator.field_q, 52, var14, 16711680, -1);
            }
          } else {
            ChatMessage.field_b.drawString(LoginPanel.field_T, 52, var14, 16711680, -1);
          }
          var14 += 4;
          var12.bindAsRenderTarget();
          var15Lifetime1 = -45 + var7;
          SoftwareRasterizer.clearRaster();
          var11.drawSilhouette(0, 0, 16744448);
          DisplayNameSelectionPanel.drawRaiderBaseStatLabels(52, this.field_Q, 95, 16744448, var14);
          ClientSecureRandomState.drawBeveledPanelBorder(8, 40, (byte) 108, 2, 40, DialogMessagePane.field_S, var15Lifetime1);
          var13.bindAsRenderTarget();
          SoftwareRasterizer.clearRaster();
          var11.drawSilhouette(0, 0, 12690143);
          DisplayNameSelectionPanel.drawRaiderBaseStatLabels(52, this.field_Q, 118, 10449103, var14);
          ClientSecureRandomState.drawBeveledPanelBorder(8, 40, (byte) 108, 2, 40, DialogMessagePane.field_S, var15Lifetime1);
          var11.bindAsRenderTarget();
          DisplayNameSelectionPanel.drawRaiderBaseStatLabels(52, this.field_Q, 115, 12632256, var14);
          ClientSecureRandomState.drawBeveledPanelBorder(8, 40, (byte) 108, 2, 40, DialogMessagePane.field_S, var15Lifetime1);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          var16 = CheckboxWidget.createColoredSpriteOutline(16, var12, 255, (byte) 99);
          var17 = CheckboxWidget.createColoredSpriteOutline(16, var12, 16711680, (byte) -128);
          this.setButtonStateSprites(var12, var11, var17, var13, (byte) 106, var16);
          this.field_n = (DungeonTooltip) ((Object) new RaiderDetailsTooltip(this.field_Q));
          if (var10 == 0) {
            return;
          }
          this.field_w = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_33_0 = var4_ref;
          stackIn_33_1 = new StringBuilder().append("u.<init>(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_33_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(')').toString());
        }
    }

    final static void updateRaiderRosterAnimations(int param0, PlayerDungeonProfile param1) {
        int var2_int = 0;
        SpriteAnimation var3 = null;
        int var4 = 0;
        SpriteAnimation stackIn_15_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = DungeonAssault.field_K;
        try {
          if (SocketConnector.field_i == null) {
            SocketConnector.field_i = new Raider[8];
          }
          if (param0 != 1) {
            return;
          }
          for (var2_int = 0; 8 > var2_int; var2_int++) {
            if (param1 == null ||
              SocketConnector.field_i[var2_int] == param1.field_a[var2_int]) {
              SocketConnector.field_i[var2_int] = DungeonProfileState.field_d.field_a[var2_int];
              if (null != SocketConnector.field_i[var2_int]) {
                if (255 != SocketConnector.field_i[var2_int].field_p) {
                  stackIn_15_0 = SocketConnector.field_i[var2_int].field_n.field_e;
                } else {
                  stackIn_15_0 = TextTemplateBinding.field_c;
                }
                var3 = stackIn_15_0;
                SocketConnector.field_i[var2_int].field_b = new SpriteAnimationPlayer(var3);
              }
            }
          }
          NodeHashTableIterator.recalculateRaiderRecruitmentCost((byte) -36);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_22_0 = var2;
          stackIn_22_1 = new StringBuilder().append("u.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    final void drawWidget(int param0, int param1, int param2) {
        int var4 = -3 + this.field_t + param0;
        int var5 = -3 + (param2 + this.field_i);
        int var6 = this.field_q + var4 + 5;
        int var7 = this.field_x + var5 + 5;
        if (var4 > SoftwareRasterizer.field_h) {
          return;
        }
        if (SoftwareRasterizer.field_e < var5) {
          return;
        }
        if (SoftwareRasterizer.field_j > var6) {
          return;
        }
        if (SoftwareRasterizer.field_f > var7) {
          return;
        }
        SoftwareRasterizer.fillRectangleAlpha(var4, var5, 5 + this.field_q, this.field_x + 5, 0, 128);
        super.drawWidget(param0, param1, param2);
        RgbSprite var13 = null == this.field_Q.field_e ? null : this.field_Q.field_e.getScaledAnimationFrame(40, 0, 40, 0);
        RgbSprite var8 = var13;
        int var9 = this.field_x + var5 - 2 - 40;
        int var10 = 5 + var4;
        if (var13 != null) {
          var13.drawOpaque(var10, var9);
          return;
        }
        SoftwareRasterizer.fillRectangle(var10, var9, 32, 32, 0);
    }

    final static String formatColoredPlayerTitleToWidth(BitmapFont param0, byte param1, String param2, int param3, int param4, int param5) {
        int var6_int = 0;
        RuntimeException var6 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var6_int = 106 % ((-21 - param1) / 43);
          stackIn_1_0 = GuestPlayConfirmationForm.truncateTextWithEllipsis(param5, param0, StateStyledWidget.formatColoredPlayerTitle(param4, (byte) -109, param3, param2), 0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_4_0 = var6;
          stackIn_4_1 = new StringBuilder().append("u.C(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_R = null;
        field_S = null;
        field_T = null;
        int var1 = 52 / ((param0 - 30) / 54);
        field_U = null;
    }

    static {
        field_S = "<col=8B1717>Disarm</col>";
        field_U = new QuickChatParameterType(7, 0, 1, 1);
        field_R = "Monster attacks.";
    }
}
