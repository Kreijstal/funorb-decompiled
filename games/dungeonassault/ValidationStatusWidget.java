/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ValidationStatusWidget extends RichTextWidget {
    static String field_Y;
    static String field_U;
    private String field_Z;
    private RgbSprite field_V;
    static RgbSprite field_W;
    private FieldValidator field_T;
    static RgbSprite field_I;
    private int field_X;

    final String getTooltipText(byte param0) {
        if (param0 >= 3) {
          return null;
        }
        UiWidget var3 = (UiWidget) null;
        this.takeFocus(25, (UiWidget) null);
        return null;
    }

    final boolean takeFocus(int param0, UiWidget param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 34) {
            return false;
          }
          field_U = (String) null;
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("tn.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static String toSentenceCase(byte param0, String param1) {
        int var4 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        char[] var3 = null;
        int var5 = 0;
        int var6 = 0;
        String stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = DungeonAssault.field_K;
        try {
          if (param0 >= -18) {
            field_W = (RgbSprite) null;
          }
          var2_int = param1.length();
          var3 = new char[var2_int];
          for (var4 = 0; var4 < var2_int; var4++) {
            var5 = param1.charAt(var4);
            if (var4 == 0) {
              var5 = PlayerDungeonProfile.toDisplayTitleCase((char) var5, 80);
            } else {
              var5 = Character.toLowerCase((char) var5);
            }
            var3[var4] = (char)var5;
          }
          stackIn_10_0 = new String(var3);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_13_0 = var2;
          stackIn_13_1 = new StringBuilder().append("tn.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void updatePointer(int param0, int param1, UiWidget param2, boolean param3) {
        try {
          this.field_X = this.field_X + 1;
          super.updatePointer(param0, param1, param2, param3);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "tn.B(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ',' + param3 + ')');
        }
    }

    final static void resetAccountFlowState(int param0) {
        LoginIdentifier.field_b = false;
        MenuScreen.field_t = false;
        DungeonFrameDrawing.setClientOverlayStage(49, param0);
        SpriteAnimationPlayer.field_d = GameSocketState.field_e;
        WhirlpoolHasher.field_i = GameSocketState.field_e;
    }

    final static MultiStateSpriteButton createLabeledMenuButton(int param0, int param1, BitmapFont param2, RgbSprite param3, int param4, String param5) {
        int var10_int = 0;
        MultiStateSpriteButton stackIn_10_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        RgbSprite var8 = null;
        RgbSprite var9 = null;
        RgbSprite var10 = null;
        int var11 = 0;
        int var12 = 0;
        RgbSprite var13 = null;
        RgbSprite var14 = null;
        RgbSprite var15 = null;
        RgbSprite var16 = null;
        int var17 = 0;
        String var18 = null;
        var17 = DungeonAssault.field_K;
        try {
          NormalMappedRenderTargetStack.saveRenderTarget();
          var6_int = param2.stringWidth(param5);
          var7 = param2.field_E + param2.field_H;
          var8 = new RgbSprite(var6_int, var7);
          var8.bindAsRenderTarget();
          param2.drawString(param5, 0, param2.field_H, 16760960, -1);
          if (param4 > -36) {
            var18 = (String) null;
            ValidationStatusWidget.createLabeledMenuButton(9, 109, (BitmapFont) null, (RgbSprite) null, 59, (String) null);
          }
          var9 = ProceduralTextureGenerator.buildNoiseTexture(var6_int, var7, MasteryOrbTheme.field_c, 32, 32, 0.125);
          for (var10_int = 0; var9.field_B.length > var10_int; var10_int++) {
            if (0 == var8.field_B[var10_int]) {
              var9.field_B[var10_int] = 0;
            }
          }
          var10 = CheckboxWidget.createColoredSpriteOutline(16, var8, 16776960, (byte) 100);
          var11 = -var8.field_y + param3.field_y >> 1;
          var12 = param3.field_v - var8.field_v >> 1;
          var13 = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, var9);
          var14 = param3.copy();
          var14.bindAsRenderTarget();
          GrowableIntArray.drawClippedDarkeningMask(var12, var13, var11, (byte) 99);
          var9.draw(var11, var12);
          var14.makeTransparentPixelsOpaque();
          var15 = var14.copy();
          var15.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleAlpha(0, 0, param3.field_y, param3.field_v, 0, 160);
          var15.makeTransparentPixelsOpaque();
          var16 = param3.copy();
          var16.bindAsRenderTarget();
          CheckboxWidget.createColoredSpriteOutline(8, var8, 12690143, (byte) -59).drawAdditive(var11, var12, 32);
          var8.draw(var11, var12);
          var10.field_w = var10.field_w + var11;
          var10.field_A = var10.field_A + var12;
          NormalMappedRenderTargetStack.restoreRenderTarget();
          stackIn_10_0 = new MultiStateSpriteButton(var14, var15, var16, var10, param0, param1);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("tn.G(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    ValidationStatusWidget(FieldValidator param0, String param1, int param2, int param3, int param4, int param5) {
        super(param1, AccountNameResponses.getDefaultLabelRenderer((byte) 56));
        try {
          this.field_Z = param1;
          this.field_T = param0;
          this.setBounds(0, param4, param3, param2, param5);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "tn.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    public static void clearValidationStatusStatics(byte param0) {
        field_Y = null;
        field_W = null;
        if (param0 != -89) {
          String var2 = (String) null;
          ValidationStatusWidget.createLabeledMenuButton(-105, -33, (BitmapFont) null, (RgbSprite) null, -20, (String) null);
        }
        field_U = null;
        field_I = null;
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        String var5;
        FieldValidationState var6;
        TextWidgetRenderer var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        RgbSprite var14;
        RgbSprite var15;
        RgbSprite var16;
        FieldValidationState var6Lifetime1;
        regionExit1: {
          regionExit2: {
            regionExit3: {
              var13 = DungeonAssault.field_K;
              var6 = this.field_T.getValidationStatus((byte) -116);
              if (DecodedSpritePixelBuffers.field_s != var6 &&
                var6 != RaidEncounterDialog.field_A) {
                var5 = this.field_T.getValidationMessage(true);
                if (var5 == null) {
                  var5 = this.field_Z;
                  break regionExit3;
                }
                if (!var5.equals(this.field_w)) {
                  break regionExit2;
                }
                break regionExit1;
              }
              var5 = ProgressLookupRequest.field_k;
            }
            if (var5.equals(this.field_w)) {
              break regionExit1;
            }
          }
          this.field_w = var5;
          this.rebuildHotspotBounds((byte) 112);
        }
        super.drawWidget(param0, param1, param2, param3);
        var6Lifetime1 = this.field_T.getValidationStatus((byte) -110);
        var8 = (TextWidgetRenderer) ((Object) this.field_o);
        var9 = this.field_q + param1;
        var10 = var8.getTextOriginY((byte) 64, param3, (UiWidget) (this)) + (var8.getTextLayout(-2, (UiWidget) (this)).getLayoutHeight(263) >> 1);
        if (DecodedSpritePixelBuffers.field_s != var6Lifetime1 &&
          RaidEncounterDialog.field_A != var6Lifetime1) {
          if (var6Lifetime1 == VerticalScrollbar.field_J) {
            var15 = MembershipStartupResources.field_c[2];
            var15.drawAdditive(var9, var10 - (var15.field_v >> 1), 256);
          } else if (var6Lifetime1 == AwtRasterBuffer.field_d) {
            var16 = MembershipStartupResources.field_c[1];
            var16.drawAdditive(var9, var10 - (var16.field_v >> 1), 256);
          }
        } else {
          var14 = MembershipStartupResources.field_c[0];
          var11 = var14.field_E << 1;
          var12 = var14.field_G << 1;
          if (this.field_V != null &&
            var11 <= this.field_V.field_y &&
            var12 <= this.field_V.field_v) {
            UiWidget.pushSpriteRasterTarget(this.field_V, (byte) 38);
            SoftwareRasterizer.clearRaster();
          } else {
            this.field_V = new RgbSprite(var11, var12);
            UiWidget.pushSpriteRasterTarget(this.field_V, (byte) -79);
          }
          var14.drawRotatedAboutBilinear(112, 144, var14.field_E << 4, var14.field_G << 4, -this.field_X << 10, 4096);
          CachedArchiveSource.popRasterState(true);
          this.field_V.drawAdditive(var9 - (var14.field_E >> 1), -var14.field_G + var10, 256);
        }
    }

    final static void decodeIndexedSpriteSheet(int param0, byte[] param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_38_0 = 0;
        int stackIn_39_1 = 0;
        int stackIn_49_0 = 0;
        int stackIn_50_1 = 0;
        RuntimeException stackIn_55_0 = null;
        StringBuilder stackIn_55_1 = null;
        String stackIn_56_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        PacketBuffer var16 = null;
        PacketBuffer var17 = null;
        byte[] var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = DungeonAssault.field_K;
        try {
          var16 = new PacketBuffer(param1);
          var17 = var16;
          var17.position = -2 + param1.length;
          CheckboxRenderer.field_d = var17.readUnsignedShort(0);
          DialControlRenderer.field_k = new int[CheckboxRenderer.field_d];
          DecodedSpritePixelBuffers.field_q = new byte[CheckboxRenderer.field_d][];
          DisplayNameSelectionPanel.field_Q = new boolean[CheckboxRenderer.field_d];
          MusicPatchPcmStream.field_t = new int[CheckboxRenderer.field_d];
          if (param0 <= 59) {
            return;
          }
          ModalDialog.field_P = new byte[CheckboxRenderer.field_d][];
          DecodedSpriteMetrics.field_f = new int[CheckboxRenderer.field_d];
          RichTextLayout.field_g = new int[CheckboxRenderer.field_d];
          var17.position = -7 + (param1.length - CheckboxRenderer.field_d * 8);
          FindDragonDialog.field_x = var17.readUnsignedShort(0);
          DualLinkHashTable.field_i = var17.readUnsignedShort(0);
          var3 = 1 + (255 & var17.readUnsignedByte(true));
          for (var4 = 0; CheckboxRenderer.field_d > var4; var4++) {
            MusicPatchPcmStream.field_t[var4] = var16.readUnsignedShort(0);
          }
          for (var4Lifetime1 = 0; CheckboxRenderer.field_d > var4Lifetime1; var4Lifetime1++) {
            RichTextLayout.field_g[var4Lifetime1] = var17.readUnsignedShort(0);
          }
          for (var4Lifetime2 = 0; CheckboxRenderer.field_d > var4Lifetime2; var4Lifetime2++) {
            DecodedSpriteMetrics.field_f[var4Lifetime2] = var17.readUnsignedShort(0);
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < CheckboxRenderer.field_d; var4Lifetime3++) {
            DialControlRenderer.field_k[var4Lifetime3] = var17.readUnsignedShort(0);
          }
          var17.position = -(3 * var3) + (-4 + param1.length - 8 * CheckboxRenderer.field_d);
          CachedResourceArchiveFactory.field_b = new int[var3];
          for (var4Lifetime4 = 1; var4Lifetime4 < var3; var4Lifetime4++) {
            CachedResourceArchiveFactory.field_b[var4Lifetime4] = var17.readUnsignedMedium(-114);
            if (CachedResourceArchiveFactory.field_b[var4Lifetime4] == 0) {
              CachedResourceArchiveFactory.field_b[var4Lifetime4] = 1;
            }
          }
          var17.position = 0;
          for (var4Lifetime5 = 0; CheckboxRenderer.field_d > var4Lifetime5; var4Lifetime5++) {
            var5 = DecodedSpriteMetrics.field_f[var4Lifetime5];
            var6 = DialControlRenderer.field_k[var4Lifetime5];
            var7 = var5 * var6;
            var20 = new byte[var7];
            var18 = var20;
            var8 = var18;
            DecodedSpritePixelBuffers.field_q[var4Lifetime5] = var20;
            var21 = new byte[var7];
            var19 = var21;
            var9 = var19;
            ModalDialog.field_P[var4Lifetime5] = var21;
            var10 = 0;
            var11 = var17.readUnsignedByte(true);
            if (0 == (1 & var11)) {
              for (var12 = 0; var7 > var12; var12++) {
                var8[var12] = var17.readByte((byte) 2);
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var12 < var7; var12++) {
                  dupTemp$0 = var17.readByte((byte) 2);
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  stackIn_49_0 = var10;
                  if (var13 == -1) {
                    stackIn_50_1 = 0;
                  } else {
                    stackIn_50_1 = 1;
                  }
                  var10 = stackIn_49_0 | stackIn_50_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var12 + var5 * var13] = var17.readByte((byte) 2);
                }
              }
              if ((var11 & 2) != 0) {
                for (var12 = 0; var12 < var5; var12++) {
                  for (var13 = 0; var13 < var6; var13++) {
                    dupTemp$1 = var17.readByte((byte) 2);
                    var9[var5 * var13 + var12] = dupTemp$1;
                    var14 = dupTemp$1;
                    stackIn_38_0 = var10;
                    if (var14 == -1) {
                      stackIn_39_1 = 0;
                    } else {
                      stackIn_39_1 = 1;
                    }
                    var10 = stackIn_38_0 | stackIn_39_1;
                  }
                }
              }
            }
            DisplayNameSelectionPanel.field_Q[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_55_0 = var2;
          stackIn_55_1 = new StringBuilder().append("tn.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_56_2 = "null";
          } else {
            stackIn_56_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_55_0), ((StringBuilder) (Object) stackIn_55_1).append(stackIn_56_2).append(')').toString());
        }
    }

    static {
        field_U = "Cost";
        field_Y = "The reanimated corpses of previous failed raids; these four skeletons are well armed.<br><br>This monster will rise again when the party leaves the room, even if defeated.";
    }
}
