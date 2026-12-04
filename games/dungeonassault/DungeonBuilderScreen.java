/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonBuilderScreen extends DungeonAssaultScreen {
    private DungeonImageButton field_L;
    private ButtonSelectionGroup field_M;
    private TexturedTitleSprite field_E;
    private DungeonImageButton field_C;
    private DungeonImageButton field_A;
    private int field_z;
    private DungeonImageButton field_w;
    static String field_K;
    private int field_F;
    private DungeonViewport field_u;
    private DungeonImageButton field_P;
    private boolean field_s;
    static int[] field_x;
    private DungeonImageButton field_y;
    private DungeonImageButton field_t;
    private MultiStateSpriteButton field_Q;
    private RoomConstructionOptionWidget[] field_v;
    private MultiStateSpriteButton field_O;
    private RoomConstructionOptionWidget[] field_D;
    private ButtonSelectionGroup field_R;
    static String[] field_J;
    static RgbSprite[] field_G;
    private FlickeringFlameEffect field_N;
    private FlickeringFlameEffect field_I;
    static String field_r;
    private SpriteAnimationPlayer field_H;

    private final static RgbSprite[] scaleDungeonArtworkFrames(RgbSprite[] param0, int param1) {
        RgbSprite[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        RgbSprite var4 = null;
        int var6 = 0;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        RgbSprite var9 = null;
        RgbSprite var10 = null;
        RgbSprite[] stackIn_10_0 = null;
        RgbSprite[] stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = DungeonAssault.field_K;
        try {
          var2 = new RgbSprite[param0.length];
          NormalMappedRenderTargetStack.saveRenderTarget();
          var3 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (param0.length <= var3))) {
            var7 = param0[var3];
            var4 = var7;
            if (var6 == 0) {
              if (var4 != null) {
                var8 = new RgbSprite(27 * var7.field_E / 16, var7.field_G * 20 / 12);
                var8.bindAsRenderTarget();
                var4.drawScaled(-(var7.field_w * 27) / 16, -(var7.field_A * 27) / 16, var8.field_E, var8.field_G);
                var9 = var8;
                var10 = new RgbSprite(var9.field_E / 2, var9.field_G / 2);
                var10.bindAsRenderTarget();
                var9.drawRotated(var10.field_E / 2, var10.field_G / 2, 0, 2048);
                var10.field_A = var9.field_A * 27 >> 5;
                var4 = var10;
                var10.trimTransparentBorders();
                var2[var3] = var4;
              }
              var3++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            NormalMappedRenderTargetStack.restoreRenderTarget();
          }
          if (param1 == 400) {
            stackIn_12_0 = var2;
            return stackIn_12_0;
          }
          stackIn_10_0 = (RgbSprite[]) null;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_15_0 = var2_ref;
          stackIn_15_1 = new StringBuilder().append("p.K(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void refreshDungeonViewToggleSprites(DungeonImageButton param0, String param1, byte param2, String param3, String param4) {
        String stackIn_5_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        RgbSprite var8 = null;
        RgbSprite var9 = null;
        String var10 = null;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        try {
          if (param2 < 109) {
            this.refreshDungeonViewToggles((byte) -82);
          }
          NormalMappedRenderTargetStack.saveRenderTarget();
          var6_int = 130;
          var7 = DungeonOverviewScreen.field_v.field_H + DungeonOverviewScreen.field_v.field_E;
          var8 = new RgbSprite(var6_int, var7);
          var8.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(param4, 0, DungeonOverviewScreen.field_v.field_H, 12632256, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(param3, var6_int, DungeonOverviewScreen.field_v.field_H, 12632256, -1);
          var9 = new RgbSprite(var6_int, var7);
          var9.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(param4, 0, DungeonOverviewScreen.field_v.field_H, 12690143, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(param3, var6_int, DungeonOverviewScreen.field_v.field_H, 12690143, -1);
          if (!param0.field_B) {
            stackIn_5_0 = (String) (param3);
          } else {
            stackIn_5_0 = (String) (param1);
          }
          var10 = stackIn_5_0;
          var11 = new RgbSprite(var6_int, var7);
          var11.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(param4, 0, DungeonOverviewScreen.field_v.field_H, 16744448, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(var10, var6_int, DungeonOverviewScreen.field_v.field_H, 16744448, -1);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          var12 = CheckboxWidget.createColoredSpriteOutline(8, var9, 255, (byte) -13);
          var13 = CheckboxWidget.createColoredSpriteOutline(8, var11, 16711680, (byte) 78);
          param0.setButtonStateSprites(var11, var8, var13, var9, (byte) 126, var12);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("p.N(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param4 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    private final DungeonImageButton createDungeonViewToggle(String param0, String param1, int param2, int param3, int param4, String param5) {
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        RgbSprite var9 = null;
        RgbSprite var10 = null;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        DungeonImageButton stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          NormalMappedRenderTargetStack.saveRenderTarget();
          var7_int = 130;
          var8 = DungeonOverviewScreen.field_v.field_E + DungeonOverviewScreen.field_v.field_H;
          var9 = new RgbSprite(var7_int, var8);
          var9.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(param1, 0, DungeonOverviewScreen.field_v.field_H, 12632256, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(param0, var7_int, DungeonOverviewScreen.field_v.field_H, 12632256, param3);
          var10 = new RgbSprite(var7_int, var8);
          var10.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(param1, 0, DungeonOverviewScreen.field_v.field_H, 12690143, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(param0, var7_int, DungeonOverviewScreen.field_v.field_H, 12690143, -1);
          var11 = new RgbSprite(var7_int, var8);
          var11.bindAsRenderTarget();
          DungeonOverviewScreen.field_v.drawString(param1, 0, DungeonOverviewScreen.field_v.field_H, 16744448, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(param5, var7_int, DungeonOverviewScreen.field_v.field_H, 16744448, -1);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          var12 = CheckboxWidget.createColoredSpriteOutline(8, var10, 255, (byte) 92);
          var13 = CheckboxWidget.createColoredSpriteOutline(8, var11, 16711680, (byte) -8);
          stackIn_1_0 = new DungeonImageButton(var9, var10, var12, var11, var13, param2, (-var8 + 30 >> 1) + param4);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_4_0 = var7;
          stackIn_4_1 = new StringBuilder().append("p.R(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          stackIn_7_1 = ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    private final void populateAvailableRoomWidgets(byte param0) {
        int var2 = 0;
        int var3 = 0;
        DungeonRoomType var4 = null;
        RoomConstructionOptionWidget var5 = null;
        int var6 = 0;
        var6 = DungeonAssault.field_K;
        if (param0 != 26) {
          return;
        }
        this.field_v = new RoomConstructionOptionWidget[DungeonRoomDefinitions.field_i.length];
        var2 = 0;
        var3 = 0;
        while (var3 < DungeonRoomDefinitions.field_i.length) {
          var4 = DungeonRoomDefinitions.field_i[var3];
          if (var6 == 0) {
            if (var4 != null && var4.field_j != -1 && (0 != var4.field_g &&
              var4.field_z != null &&
              var4.field_i <= DungeonProfileState.field_d.field_m)) {
              var5 = new RoomConstructionOptionWidget(10, var2, var4);
              var2 = var2 + (var5.field_x + 10);
              this.field_v[var3] = var5;
              this.field_R.addButtonToGroup((DungeonImageButton) (var5), (byte) -20);
            }
            var3++;
            continue;
          }
          break;
        }
    }

    private final void drawBuilderDungeonRoom(int param0, int param1, byte param2, int param3) {
        PlayerDungeonProfile var5;
        int var6;
        RgbSprite var7_ref_cn;
        int var7;
        int var8;
        int var9;
        PlayerDungeonProfile var10;
        if (param2 < 126) {
          return;
        }
        var10 = DungeonProfileState.field_d;
        var5 = var10;
        var6 = var10.field_L[param3].field_a;
        if (DungeonRoomPreviewState.field_c[param3] != null) {
          var6 = DungeonRoomPreviewState.field_c[param3].field_a;
        }
        if (var6 != 0) {
          this.drawTintedDungeonRoomSprite(param1, 124, param3, -ClientSceneResources.field_a[var6].field_v + 56 + param0, ClientSceneResources.field_a[var6]);
          if (DungeonRoomDefinitions.field_i[var6].field_g == 2) {
            var7_ref_cn = AccountCreationResultPanel.getDungeonPieceSprite((byte) -70, var6);
            if (var7_ref_cn != null) {
              var8 = var7_ref_cn.field_E * 5 >> 3;
              var9 = var7_ref_cn.field_G * 5 >> 3;
              var7_ref_cn.drawScaled(param1 + (-var8 + 48 >> 1), 40 + param0 - var9, var8, var9);
            }
            if (DungeonAssault.field_K != 0) {
              var7 = 0;
              if (param3 % 7 != 0 &&
                DungeonProfileState.field_d.field_k.isBitSet(-1 + param3 - param3 / 7, (byte) 72)) {
                var7 = var7 | 1;
              }
              if (param3 % 7 != 6 &&
                DungeonProfileState.field_d.field_k.isBitSet(param3 - param3 / 7, (byte) 73)) {
                var7 = var7 | 2;
              }
              if (param3 > 6 &&
                DungeonProfileState.field_d.field_k.isBitSet(param3 + 35, (byte) 119)) {
                var7 = var7 | 4;
              }
              if (param3 < 42 &&
                DungeonProfileState.field_d.field_k.isBitSet(param3 + 42, (byte) 80)) {
                var7 = var7 | 8;
              }
              SecondaryNodeDequeIterator.field_m[var7].draw(param1, param0 + 12);
            }
          }
        } else {
          var7 = 0;
          if (param3 % 7 != 0 &&
            DungeonProfileState.field_d.field_k.isBitSet(-1 + param3 - param3 / 7, (byte) 72)) {
            var7 = var7 | 1;
          }
          if (param3 % 7 != 6 &&
            DungeonProfileState.field_d.field_k.isBitSet(param3 - param3 / 7, (byte) 73)) {
            var7 = var7 | 2;
          }
          if (param3 > 6 &&
            DungeonProfileState.field_d.field_k.isBitSet(param3 + 35, (byte) 119)) {
            var7 = var7 | 4;
          }
          if (param3 < 42 &&
            DungeonProfileState.field_d.field_k.isBitSet(param3 + 42, (byte) 80)) {
            var7 = var7 | 8;
          }
          SecondaryNodeDequeIterator.field_m[var7].draw(param1, param0 + 12);
        }
    }

    final void renderScreen(boolean param0) {
        int stackIn_60_0 = 0;
        int stackIn_60_1 = 0;
        Object var2 = null;
        Object var3 = null;
        DungeonWidget var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int[] var13 = null;
        int var14 = 0;
        int var15 = 0;
        ScreenPoint var16 = null;
        String var17 = null;
        int[] var18 = null;
        int[] var19 = null;
        int var5Lifetime1;
        int var5Lifetime2;
        int var11Lifetime1;
        var15 = DungeonAssault.field_K;
        super.renderScreen(param0);
        this.field_e.drawOpaque(0, 0);
        var2 = null;
        if (-1 != this.field_F) {
          var2 = DungeonRoomPreviewState.field_c[this.field_F];
          if (var2 == null) {
            var2 = DungeonProfileState.field_d.field_L[this.field_F];
          }
        }
        var3 = null;
        if (var2 == null) {
          if (this.field_R.field_l != null) {
            var3 = ((RoomConstructionOptionWidget) (this.field_R.field_l)).field_S;
          }
        } else {
          var3 = ((DungeonTileState) (var2)).field_h;
        }
        DungeonBuilderScreen.drawRoomDefinitionStatBars(200, 65, (DungeonRoomType) (var3));
        if (var2 != null) {
          DungeonBuilderScreen.drawDungeonTilePreview(488, 54, (DungeonTileState) (var2));
          if (var15 != 0) {
            DungeonBuilderScreen.drawFramedSpriteAnimation(488, 54, this.field_H, DialogMessagePane.field_V);
          }
        } else {
          DungeonBuilderScreen.drawFramedSpriteAnimation(488, 54, this.field_H, DialogMessagePane.field_V);
        }
        this.drawDungeonConstructionCosts(false, 484, 327);
        var4 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        do {
          if (var4 == null) {
            QuickChatParameterType.field_e.draw(187, 48);
            QuickChatParameterType.field_e.drawFlippedVertical(187, -QuickChatParameterType.field_e.field_b + 40);
            QuickChatParameterType.field_e.drawFlippedBothAxes(604 - QuickChatParameterType.field_e.field_d, 40 - QuickChatParameterType.field_e.field_b);
            ReflectionCheckRequest.field_m.draw(171, 382);
            ReflectionCheckRequest.field_m.drawFlippedHorizontal(580, 99);
            break;
          }
          var4.drawWidgetBackgroundAtOrigin(68);
          var4 = (DungeonWidget) (this.field_p.nextBackward(4));
        } while (var15 == 0);
        if (DungeonViewSettings.field_Lb) {
          this.field_u.drawDungeon((byte) -55);
          if (var15 != 0) {
            this.drawIsometricDungeonBuilderGrid(8, 80, 394);
          }
        } else {
          this.drawIsometricDungeonBuilderGrid(8, 80, 394);
        }
        if (null != this.field_b) {
          this.field_b.renderDialogBackgroundBuffer((byte) -91);
        }
        DungeonBuilderScreen.applyScreenLighting();
        this.field_q.drawTooltipTransition((byte) -61);
        boolean decompiledSharedTail0 = !(!DungeonViewSettings.field_Lb);
        if (!decompiledSharedTail0) {
          var5 = (int)((1.0 + Math.cos((double)((float)RaidActionResult.field_a / 20.0f))) * 128.0);
          PackedBitSet.field_c.drawAdditive(205, 83, 256);
          PackedBitSet.field_c.drawAdditive(205, 83, var5);
          if (this.field_w.field_B) {
            PacketBuffer.drawClippedTintedMask(95, 205, (byte) -95, LinearSliderRenderer.field_e, 16744448, 192);
          }
          decompiledSharedTail0 = (var15 != 0);
        }
        if (decompiledSharedTail0) {
          var5 = (int)(128.0 * (1.0 + Math.cos((double)((float)RaidActionResult.field_a / 20.0f))));
          PackedBitSet.field_c.drawAdditive(-(LinearSliderRenderer.field_e.field_y >> 1) + 356, -(LinearSliderRenderer.field_e.field_v >> 1) + 267, 256);
          PackedBitSet.field_c.drawAdditive(356 - (LinearSliderRenderer.field_e.field_y >> 1), 267 - (LinearSliderRenderer.field_e.field_v >> 1), var5);
          if (this.field_w.field_B) {
            PacketBuffer.drawClippedTintedMask(-(LinearSliderRenderer.field_e.field_v >> 1) + 265, -(LinearSliderRenderer.field_e.field_y >> 1) + 354, (byte) -86, LinearSliderRenderer.field_e, 16744448, 96);
          }
        }
        var4 = (DungeonWidget) (this.field_p.beginBackward(-24172));
        while (true) {
          if (var4 != null) {
            var4.drawWidgetAtHorizontalOffset(0);
            var4 = (DungeonWidget) (this.field_p.nextBackward(4));
            if (var15 == 0) {
              continue;
            }
          } else {
            if (this.field_F != -1 &&
              null != this.field_R.field_l) {
              var5Lifetime1 = 0;
              if (DungeonRoomPreviewState.field_c[this.field_F] == null) {
                if (null != DungeonProfileState.field_d.field_L[this.field_F]) {
                  var5Lifetime1 = DungeonProfileState.field_d.field_L[this.field_F].field_h.field_c >> 1;
                  if (var15 != 0) {
                    var5Lifetime1 = DungeonRoomPreviewState.field_c[this.field_F].field_h.field_c;
                  }
                }
              } else {
                var5Lifetime1 = DungeonRoomPreviewState.field_c[this.field_F].field_h.field_c;
              }
              if (var5Lifetime1 != 0) {
                var6 = this.field_F / 7;
                var7 = this.field_F % 7;
                var8 = 421 - (189 - (var7 + var6) * 27);
                var9 = 80 + 20 * (-var7 + (var6 + 7));
                if (DungeonViewSettings.field_Lb) {
                  var16 = this.field_u.getTileScreenPosition(this.field_F, -15390);
                  var8 = -1 + var16.field_f;
                  var9 = 7 + var16.field_b;
                }
                boolean decompiledFrameCompleted1 = true;
                if (RaidMusicPlayback.field_a != var5Lifetime1) {
                  var17 = "+" + var5Lifetime1 / 10;
                  var11 = DungeonOverviewScreen.field_v.stringWidth(var17);
                  var12 = DungeonOverviewScreen.field_v.field_E + DungeonOverviewScreen.field_v.field_H;
                  DialControlRenderer.field_a = new RgbSprite(var11, var12);
                  NormalMappedRenderTargetStack.pushColorRenderTarget(DialControlRenderer.field_a);
                  DungeonOverviewScreen.field_v.drawString(var17, 0, DungeonOverviewScreen.field_v.field_H, 16744512, -1);
                  NormalMappedRenderTargetStack.restoreRenderTarget();
                  ClientSceneResources.field_f = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 12, DialControlRenderer.field_a);
                  var19 = ClientSceneResources.field_f.field_B;
                  var18 = var19;
                  var13 = var18;
                  var14 = 0;
                  while (var14 < var19.length) {
                    var13[var14] = ChatMessageBuffer.bitwiseAnd(var19[var14], 255);
                    stackIn_60_0 = -1;
                    stackIn_60_1 = ~var19[var14];
                    if (var15 != 0) {
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                    if (stackIn_60_0 == stackIn_60_1) {
                      var19[var14] = 1;
                    }
                    var14++;
                  }
                  if (decompiledFrameCompleted1) {
                    RaidMusicPlayback.field_a = var5Lifetime1;
                  }
                }
                if (decompiledFrameCompleted1) {
                  stackIn_60_0 = var8;
                  stackIn_60_1 = DialControlRenderer.field_a.field_y >> 1;
                }
                var10 = stackIn_60_0 - stackIn_60_1;
                var11Lifetime1 = -DialControlRenderer.field_a.field_v + var9;
                GrowableIntArray.drawClippedDarkeningMask(var11Lifetime1, ClientSceneResources.field_f, var10, (byte) 99);
                DialControlRenderer.field_a.draw(var10, var11Lifetime1);
              }
            }
            this.field_N.advanceTorchFlame();
            this.field_I.advanceTorchFlame();
          }
          break;
        }
        boolean decompiledFrameCompleted0 = true;
        if (null != this.field_b) {
          var5Lifetime2 = 0;
          while (var5Lifetime2 < SoftwareRasterizer.field_b.length) {
            SoftwareRasterizer.field_b[var5Lifetime2] = ChatMessageBuffer.bitwiseAnd(SoftwareRasterizer.field_b[var5Lifetime2] >>> 2, 1061109567);
            var5Lifetime2++;
            if (var15 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
          }
          if (decompiledFrameCompleted0) {
            this.field_b.drawDialog(112);
          }
        }
        if (ByteArrayPoolSupport.field_g) {
          EmailValidationError.drawTutorialOverlay(0);
        }
        InsetIconLabelRenderer.drawHoveredTooltipOverlay((byte) 54);
        return;
    }

    final static void loadCommonUiSprites(ResourceArchive param0, int param1, ResourceArchive param2, ResourceArchive param3) {
        int stackIn_18_0 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var7 = null;
        int var8 = 0;
        int var9 = 0;
        IndexedSprite[] var10 = null;
        int var11_int = 0;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        int var13 = 0;
        IndexedSprite[] var14 = null;
        RgbSprite var15 = null;
        int[][] var16 = null;
        RgbSprite var17 = null;
        RgbSprite var18 = null;
        int[][] var19 = null;
        var13 = DungeonAssault.field_K;
        try {
          TutorialMessagePage.field_i = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(param3, "commonui", "frame_top", -62);
          RenownRankingEntry.field_l = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(param3, "commonui", "frame_bottom", -91);
          ArchiveLoadStep.field_e = InsetIconLabelRenderer.loadRgbSpriteByName(param3, "commonui", 11091, "jagex_logo_grey");
          SkinnedButtonRenderer.field_C = ByteArrayPoolSupport.loadOpaqueSpriteFramesByName(param3, "commonui", "button", -94);
          MembershipStartupResources.field_c = SingleChildWidgetContainer.loadRgbSpriteFramesByName("commonui", "validation", 0, param3);
          GameRequestBuffers.field_e = (BitmapFont) ((Object) MusicPatch.loadBitmapFontByName(param2, param3, "arezzo12", 0, "commonui"));
          MusicPatchNode.field_C = (BitmapFont) ((Object) MusicPatch.loadBitmapFontByName(param2, param3, "arezzo14", 0, "commonui"));
          IncomingGamePacketState.field_f = (BitmapFont) ((Object) MusicPatch.loadBitmapFontByName(param2, param3, "arezzo14bold", 0, "commonui"));
          var17 = new RgbSprite(param0.getFileByName("button.gif", "", (byte) -116), (java.awt.Component) ((Object) AwtRasterBuffer.field_h));
          AppletSessionContext.loadFirstIndexedSpriteByName((byte) -94, param3, "commonui", "dropdown");
          var5 = ArchiveProvider.loadIndexedSpriteFramesByName(15322, "screen_options", "commonui", param3);
          DungeonLocalizationResources.field_c = new IndexedSprite[4];
          QuickChatPhraseDefinition.field_v = new IndexedSprite[4];
          LoginDialogState.field_a = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{DungeonLocalizationResources.field_c, QuickChatPhraseDefinition.field_v, LoginDialogState.field_a};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_i;
          var8 = 1;
          do {
            if (var19.length <= var8) {
              var8 = var5[0].field_j[0];
              var19[2][var8] = 16777215;
              var19[1][var8] = 2394342;
              var19[3][var8] = 4767999;
              break;
            }
            var7[var8] = (int[]) ((Object) var19[0].clone());
            var8++;
          } while (var13 == 0);
          var9 = 0;
          scanLoop1: while (true) {
            if (var9 < 3) {
              var14 = var6[var9];
              var10 = var14;
              stackIn_18_0 = 0;
              if (var13 != 0) {
                break scanLoop1;
              }
              var11_int = stackIn_18_0;
              while (var11_int < var14.length) {
                var14[var11_int] = WidgetStyle.copyIndexedSpriteWithPalette(1, var5[var9], var19[var11_int]);
                var11_int++;
              }
              var9++;
              continue scanLoop1;
            }
            var9 = var17.field_v;
            ButtonGroupLink.pushRasterState(95);
            var17.bindAsRenderTarget();
            stackIn_18_0 = 0;
            break;
          }
          SoftwareRasterizer.grayscaleRectangle(stackIn_18_0, 0, SoftwareRasterizer.field_i, SoftwareRasterizer.field_c);
          var15 = new RgbSprite(var9, var9);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new RgbSprite(var9, var9);
          var11.bindAsRenderTarget();
          if (param1 < 2) {
            return;
          }
          var17.drawOpaque(-var17.field_y + var9, 0);
          var12 = new RgbSprite(var17.field_y - var9 * 2, var9);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9, 0);
          CachedArchiveSource.popRasterState(true);
          SkinnedButtonRenderer.field_C = new RgbSprite[]{var15, var12, var11};
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_24_0 = var4;
          stackIn_24_1 = new StringBuilder().append("p.Q(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param3 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(')').toString());
        }
    }

    final static AccountServiceResult createAccountErrorResult(int param0, String param1, int param2) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = new AccountServiceResult(false);
          var3.message = param1;
          if (param2 != -28323) {
            field_G = (RgbSprite[]) null;
          }
          var3.statusCode = param0;
          stackIn_3_0 = var3;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("p.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void drawDungeonConstructionCosts(boolean param0, int param1, int param2) {
        int var6 = 0;
        int var4 = param2 + (8 + ChatMessage.field_b.field_H);
        DungeonOverviewScreen.field_v.drawString(StrongCacheEntry.field_I, 7 + param1, var4, 16777215, -1);
        DungeonOverviewScreen.field_v.drawRightAligned(Integer.toString(DungeonProfileState.field_d.field_s / 10), 133 + param1, var4, 16777215, -1);
        int var5 = DungeonConstructionBudget.field_c <= 0 ? 0 : DungeonConstructionBudget.field_c / 10;
        var4 += 37;
        if (!param0) {
          var6 = DungeonProfileState.field_d.field_s < DungeonConstructionBudget.field_c ? 16711680 : 16777215;
          DungeonOverviewScreen.field_v.drawString(ConnectionStage.field_f, 7 + param1, var4, var6, -1);
          DungeonOverviewScreen.field_v.drawRightAligned(Integer.toString(var5), param1 + 133, var4, var6, -1);
          return;
        }
    }

    private final void updateHoveredDungeonRoom(int param0) {
        int discarded$0 = 0;
        DungeonTileState var2_ref_ai;
        int var2;
        DungeonRoomType var3;
        int var4;
        DungeonRoomType var5;
        var4 = DungeonAssault.field_K;
        this.field_F = -1;
        if (ByteArrayPoolSupport.field_g &&
          FieldValidationState.handleTutorialPanelInput((byte) -91)) {
          return;
        }
        if (super.dispatchModalOrPointerInput()) {
          return;
        }
        this.field_F = this.findDungeonTileAt(RaiderSelectionWidget.field_S, SpriteAnimation.field_h, 162);
        if (this.field_F != -1) {
          var2_ref_ai = DungeonRoomPreviewState.field_c[this.field_F];
          if (var2_ref_ai == null) {
            var2_ref_ai = DungeonProfileState.field_d.field_L[this.field_F];
          }
          if (var2_ref_ai != null) {
            if (var2_ref_ai != SpriteGeometry.field_x) {
              DefaultTextWidgetRenderer.field_r = (DungeonTooltip) ((Object) new RoomDetailsTooltip(var2_ref_ai.field_h));
              SpriteGeometry.field_x = var2_ref_ai;
            }
            BoundedRandomSupport.setCurrentTooltipContent(DefaultTextWidgetRenderer.field_r, 95);
          }
        }
        boolean decompiledFrameRemainder1 = true;
        if (this.field_Q == DefaultTextWidgetRenderer.field_s) {
          this.saveDungeonChanges(param0 + 1380862290);
          this.requestExitDungeonBuilder(true, (byte) -27);
          decompiledFrameRemainder1 = (var4 != 0);
        }
        if (decompiledFrameRemainder1) {
          if (this.field_O != DefaultTextWidgetRenderer.field_s) {
            if (this.field_L != DefaultTextWidgetRenderer.field_s) {
              if (DefaultTextWidgetRenderer.field_s == this.field_A) {
                this.sortRoomConstructionOptions((byte) -47, 0);
                decompiledFrameRemainder1 = (var4 != 0);
              }
              if (decompiledFrameRemainder1) {
                if (this.field_C != DefaultTextWidgetRenderer.field_s) {
                  if (DefaultTextWidgetRenderer.field_s == this.field_y) {
                    this.sortRoomConstructionOptions((byte) -88, 4);
                    decompiledFrameRemainder1 = (var4 != 0);
                  }
                  if (decompiledFrameRemainder1) {
                    if (this.field_P != DefaultTextWidgetRenderer.field_s) {
                      if (DefaultTextWidgetRenderer.field_s == this.field_w ||
                        this.field_t == DefaultTextWidgetRenderer.field_s) {
                        this.refreshDungeonViewToggles((byte) -121);
                        decompiledFrameRemainder1 = (var4 != 0);
                      }
                      if (decompiledFrameRemainder1) {
                        if ((!(DefaultTextWidgetRenderer.field_s instanceof RoomConstructionOptionWidget)) &&
                          (decompiledFrameRemainder1 = (0 != ClientTooltipState.field_d))) {
                          var2 = this.findDungeonTileAt(SoundCache.field_c, AchievementIconEntry.field_k, param0 + 1380862337);
                          if (var2 != -1 &&
                            var2 != 0 &&
                            var2 != 6 &&
                            var2 != 24 &&
                            var2 != 42 &&
                            var2 != 48) {
                            boolean decompiledFrameRemainder0 = true;
                            if ((ClientTooltipState.field_d != 1) &&
                              (decompiledFrameRemainder0 = (2 == ClientTooltipState.field_d))) {
                              if (null != DungeonRoomPreviewState.field_c[var2]) {
                                DungeonConstructionBudget.field_c = DungeonConstructionBudget.field_c - DungeonRoomPreviewState.field_c[var2].field_h.field_c;
                                if (DungeonProfileState.field_d.field_L[var2] != null) {
                                  DungeonConstructionBudget.field_c = DungeonConstructionBudget.field_c + (DungeonProfileState.field_d.field_L[var2].field_h.field_c >> 1);
                                }
                              }
                              DungeonRoomPreviewState.field_c[var2] = null;
                              this.field_H = null;
                              decompiledFrameRemainder0 = (var4 != 0);
                            }
                            if ((decompiledFrameRemainder0) &&
                              (this.field_R.field_l != null)) {
                              var3 = ((RoomConstructionOptionWidget) (this.field_R.field_l)).field_S;
                              if (DungeonRoomPreviewState.field_c[var2] == null ||
                                var3 != DungeonRoomPreviewState.field_c[var2].field_h) {
                                if (null != DungeonRoomPreviewState.field_c[var2]) {
                                  DungeonConstructionBudget.field_c = DungeonConstructionBudget.field_c - DungeonRoomPreviewState.field_c[var2].field_h.field_c;
                                  if ((var4 != 0) &&
                                    (DungeonProfileState.field_d.field_L[var2] != null)) {
                                    DungeonConstructionBudget.field_c = DungeonConstructionBudget.field_c - (DungeonProfileState.field_d.field_L[var2].field_h.field_c >> 1);
                                  }
                                } else {
                                  if (DungeonProfileState.field_d.field_L[var2] != null) {
                                    DungeonConstructionBudget.field_c = DungeonConstructionBudget.field_c - (DungeonProfileState.field_d.field_L[var2].field_h.field_c >> 1);
                                  }
                                }
                                DungeonRoomPreviewState.field_c[var2] = new DungeonTileState(var3.field_v);
                                if (null == DungeonRoomPreviewState.field_c[var2].field_c ||
                                  DungeonRoomPreviewState.field_c[var2].field_c.field_i != var3.field_d) {
                                  DungeonRoomPreviewState.field_c[var2].field_c = new SpriteAnimationPlayer(var3.field_d);
                                }
                                DungeonConstructionBudget.field_c = DungeonConstructionBudget.field_c + var3.field_c;
                                TriangleMesh.advanceTutorialForEvent(param0 ^ 1380875597, this.field_Q, 19);
                                if (var3.field_u != DungeonRoomPreviewState.field_c[var2].field_c.field_n) {
                                  if (null != var3.field_u) {
                                    DungeonRoomPreviewState.field_c[var2].field_c.startAnimation(ModalDialog.field_M, var3.field_u, -10872);
                                  }
                                  if (var3.field_a != null) {
                                    DungeonImageButton.playDungeonSoundEffect(64, var3.field_a);
                                  }
                                }
                              }
                            }
                            StandardContentDialog.initializeDungeonRoomAnimations((byte) 59);
                            this.updateSaveAffordability((byte) -118);
                          }
                          decompiledFrameRemainder1 = (var4 != 0);
                        }
                        if (decompiledFrameRemainder1) {
                          var5 = ((RoomConstructionOptionWidget) (DefaultTextWidgetRenderer.field_s)).field_S;
                          this.field_H = new SpriteAnimationPlayer(var5.field_d);
                          if (null != var5.field_u) {
                            this.field_H.startAnimation(ModalDialog.field_M, var5.field_u, -10872);
                          }
                          decompiledFrameRemainder1 = (var4 != 0);
                        }
                      }
                    }
                    if (decompiledFrameRemainder1) {
                      this.sortRoomConstructionOptions((byte) -52, 3);
                      if (var4 != 0) {
                        this.sortRoomConstructionOptions((byte) -82, 2);
                        this.sortRoomConstructionOptions((byte) -50, 1);
                        this.clearPendingRoomChanges((byte) -76);
                        this.requestExitDungeonBuilder(true, (byte) -11);
                      }
                    }
                  }
                } else {
                  this.sortRoomConstructionOptions((byte) -82, 2);
                  if (var4 != 0) {
                    this.sortRoomConstructionOptions((byte) -50, 1);
                    this.clearPendingRoomChanges((byte) -76);
                    this.requestExitDungeonBuilder(true, (byte) -11);
                  }
                }
              }
            } else {
              this.sortRoomConstructionOptions((byte) -50, 1);
              if (var4 != 0) {
                this.clearPendingRoomChanges((byte) -76);
                this.requestExitDungeonBuilder(true, (byte) -11);
              }
            }
          } else {
            this.clearPendingRoomChanges((byte) -76);
            this.requestExitDungeonBuilder(true, (byte) -11);
          }
        }
        if (param0 != -1380862175) {
          discarded$0 = this.findDungeonTileAt(-120, -24, -127);
        }
    }

    private final void sortRoomConstructionOptions(byte param0, int param1) {
        boolean stackIn_64_1 = false;
        int[] var3 = null;
        int var4 = 0;
        RoomConstructionOptionWidget[] var5 = null;
        int var6 = 0;
        RoomConstructionOptionWidget var7 = null;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        int[] var11 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        boolean decompiledFrameRemainder3 = true;
        boolean decompiledFrameCompleted1 = true;
        boolean decompiledFrameRemainder4 = true;
        boolean decompiledFrameCompleted5 = true;
        boolean decompiledFrameCompleted4 = true;
        boolean decompiledFrameCompleted3 = true;
        boolean decompiledFrameCompleted2 = true;
        boolean decompiledFrameRemainder2 = true;
        boolean decompiledFrameRemainder1 = true;
        boolean decompiledFrameRemainder0 = true;
        var8 = DungeonAssault.field_K;
        var11 = new int[DungeonRoomDefinitions.field_i.length];
        var10 = var11;
        var9 = var10;
        var3 = var9;
        var4 = param1;
        if ((0 != var4 ||
          var8 != 0) &&
          (decompiledFrameRemainder0 = (var4 != 1 ||
          var8 != 0)) &&
          (decompiledFrameRemainder1 = (var4 != 2)) &&
          (decompiledFrameRemainder2 = (3 != var4 ||
          var8 != 0))) {
          decompiledFrameRemainder4 = (4 == var4);
          if ((decompiledFrameRemainder4) &&
            (var8 == 0)) {
            var9 = var3;
            var11 = var10;
            var4 = 0;
            while (var11.length > var4) {
              if (DungeonRoomDefinitions.field_i[var4] != null) {
                var9[var4] = DungeonRoomDefinitions.field_i[var4].field_r;
              }
              var4++;
            }
            decompiledFrameRemainder4 = false;
          }
        }
        if ((decompiledFrameRemainder4) &&
          (decompiledFrameRemainder2) &&
          (decompiledFrameRemainder1) &&
          (decompiledFrameRemainder0)) {
          var9 = var3;
          var11 = var10;
          var4 = 0;
          while (var4 < var11.length) {
            if (var8 != 0) {
              decompiledFrameCompleted5 = false;
              break;
            }
            if (null != DungeonRoomDefinitions.field_i[var4]) {
              var9[var4] = DungeonRoomDefinitions.field_i[var4].field_c;
            }
            var4++;
          }
          if (decompiledFrameCompleted5) {
            decompiledFrameRemainder4 = (var8 != 0);
          }
        }
        if ((decompiledFrameRemainder4) &&
          (decompiledFrameRemainder2) &&
          (decompiledFrameRemainder1) &&
          (decompiledFrameCompleted5)) {
          var9 = var3;
          var11 = var10;
          var4 = 0;
          while (var11.length > var4) {
            if (var8 != 0) {
              decompiledFrameCompleted4 = false;
              break;
            }
            if (DungeonRoomDefinitions.field_i[var4] != null) {
              var9[var4] = DungeonRoomDefinitions.field_i[var4].field_A;
            }
            var4++;
          }
          if (decompiledFrameCompleted4) {
            decompiledFrameRemainder4 = (var8 != 0);
          }
        }
        if ((decompiledFrameRemainder4) &&
          (decompiledFrameRemainder2) &&
          (decompiledFrameCompleted5) &&
          (decompiledFrameCompleted4)) {
          var9 = var3;
          var11 = var10;
          var4 = 0;
          while (var11.length > var4) {
            if (var8 != 0) {
              decompiledFrameCompleted3 = false;
              break;
            }
            if (null != DungeonRoomDefinitions.field_i[var4]) {
              var9[var4] = DungeonRoomDefinitions.field_i[var4].field_k;
            }
            var4++;
          }
          if (decompiledFrameCompleted3) {
            decompiledFrameRemainder4 = (var8 != 0);
          }
        }
        if ((decompiledFrameRemainder4) &&
          (decompiledFrameCompleted5) &&
          (decompiledFrameCompleted4) &&
          (decompiledFrameCompleted3)) {
          var9 = var3;
          var11 = var10;
          var4Lifetime3 = 0;
          while (var4Lifetime3 < var11.length) {
            if (var8 != 0) {
              decompiledFrameCompleted2 = false;
              break;
            }
            if (DungeonRoomDefinitions.field_i[var4Lifetime3] != null) {
              var9[var4Lifetime3] = DungeonRoomDefinitions.field_i[var4Lifetime3].field_y;
            }
            var4Lifetime3++;
          }
          if ((decompiledFrameCompleted2) &&
            (var8 != 0)) {
            var4Lifetime3 = 0;
            while (var11.length > var4Lifetime3) {
              if (var8 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
              if (DungeonRoomDefinitions.field_i[var4Lifetime3] != null) {
                var9[var4Lifetime3] = DungeonRoomDefinitions.field_i[var4Lifetime3].field_r;
              }
              var4Lifetime3++;
            }
          }
        }
        if ((decompiledFrameCompleted1) &&
          (this.field_z != param1)) {
          this.field_s = false;
          decompiledFrameRemainder3 = (var8 != 0);
        }
        if (decompiledFrameRemainder3) {
          stackIn_64_1 = !(this.field_s);
          this.field_s = stackIn_64_1;
        }
        boolean decompiledFrameCompleted0 = true;
        this.field_z = param1;
        if (!this.field_s) {
          var4Lifetime1 = 0;
          while (var4Lifetime1 < var11.length) {
            var9[var4Lifetime1] = -var11[var4Lifetime1];
            var4Lifetime1++;
            if (var8 != 0) {
              decompiledFrameCompleted0 = false;
              break;
            }
          }
        }
        if ((decompiledFrameCompleted0) &&
          (this.field_v != null)) {
          this.field_D = (RoomConstructionOptionWidget[]) ((Object) this.field_v.clone());
          CurrentRaidView.sortObjectsByParallelKeys(this.field_D, -111, var11);
        }
        if (param0 >= -42) {
          this.field_R = (ButtonSelectionGroup) null;
        }
        ContentTransitionDialog.field_nb.field_J = null;
        ContentTransitionDialog.field_nb.scrollToTop(true);
        var4Lifetime2 = 0;
        var5 = this.field_D;
        var6 = 0;
        while (var6 < var5.length) {
          var7 = var5[var6];
          if (var8 == 0) {
            if (var7 != null) {
              ((DungeonImageButton) ((Object) var7)).moveWidgetTo(10, var4Lifetime2, (byte) 4);
              var4Lifetime2 = var4Lifetime2 + (8 + ((DungeonImageButton) ((Object) var7)).field_x);
              ContentTransitionDialog.field_nb.addChildWidget(var7, (byte) -48);
            }
            var6++;
            continue;
          }
          break;
        }
    }

    final void updateScreen(boolean param0) {
        int stackIn_18_0 = 0;
        DungeonTileState[] var2;
        int var3;
        DungeonTileState var4;
        int var5;
        DungeonTileState[] var6;
        SaveChangesDialog var7;
        DungeonTileState var8;
        DungeonTileState var9;
        int var3Lifetime1;
        var5 = DungeonAssault.field_K;
        super.updateScreen(param0);
        if (AccountNameAvailabilityValidator.field_s) {
          return;
        }
        if (!param0) {
          return;
        }
        while (true) {
          if (!ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
            if (null != this.field_b &&
              this.field_b.field_d) {
              var7 = (SaveChangesDialog) (this.field_b);
              if (!var7.field_u) {
                this.clearPendingRoomChanges((byte) -76);
                if (var5 != 0) {
                  this.saveDungeonChanges(65);
                }
              } else {
                this.saveDungeonChanges(65);
              }
              this.field_b.disposeDialogWidgets(-127);
              this.field_b = null;
              this.requestExitDungeonBuilder(true, (byte) -11);
            }
            this.updateHoveredDungeonRoom(-1380862175);
            stackIn_18_0 = ByteArrayPoolSupport.field_g ? 1 : 0;
            break;
          }
          stackIn_18_0 = ProgressUpdateRequest.field_t;
          if (var5 == 0) {
            if (stackIn_18_0 == 13) {
              this.requestExitDungeonBuilder(false, (byte) -94);
              continue;
            }
            super.handleScreenKeyPress();
            continue;
          }
          break;
        }
        if (stackIn_18_0 != 0) {
          ArchiveLoadStep.updateTutorialPanelPositionAndButtons(0);
        }
        if (this.field_H != null) {
          this.field_H.advanceAnimation((byte) 109, 20);
        }
        var6 = DungeonProfileState.field_d.field_L;
        var2 = var6;
        var3 = 0;
        while (true) {
          if (var3 >= var6.length) {
            var2 = DungeonRoomPreviewState.field_c;
            break;
          }
          var8 = var6[var3];
          if (var5 == 0) {
            if (var8 != null) {
              var8.field_c.advanceAnimation((byte) 109, 20);
            }
            var3++;
            continue;
          }
          break;
        }
        var3Lifetime1 = 0;
        while (var3Lifetime1 < var2.length) {
          var9 = var2[var3Lifetime1];
          var4 = var9;
          if (var5 == 0) {
            if (var4 != null) {
              var9.field_c.advanceAnimation((byte) 109, 20);
            }
            var3Lifetime1++;
            continue;
          }
          break;
        }
        return;
    }

    public static void clearStaticReferences(boolean param0) {
        field_r = null;
        field_G = null;
        field_K = null;
        field_x = null;
        field_J = null;
        if (!param0) {
          field_K = (String) null;
        }
    }

    private final void updateSaveAffordability(byte param0) {
        this.field_Q.field_w = DungeonProfileState.field_d.field_s >= DungeonConstructionBudget.field_c ? true : false;
        int var2 = -29 % ((-32 - param0) / 39);
    }

    private final int findDungeonTileAt(int param0, int param1, int param2) {
        if (this.field_u != null) {
          return this.field_u.getTileIndexAtPosition(param0, 19091, param1);
        }
        param1 -= 98;
        param0 -= 394;
        int var4 = ((189 + param0) * 3 + 560 - param1 * 4) / 162;
        int var5 = (3 * param0 + param1 * 4) / param2;
        if (var4 < 0) {
          return -1;
        }
        if (var5 < 0) {
          return -1;
        }
        if (var4 >= 7) {
          return -1;
        }
        if (var5 >= 7) {
          return -1;
        }
        return 7 * var5 + var4;
    }

    private final void clearPendingRoomChanges(byte param0) {
        int var2 = 0;
        int var3 = 0;
        var3 = DungeonAssault.field_K;
        var2 = 0;
        do {
          if (var2 >= 49) {
            DungeonConstructionBudget.field_c = 0;
            break;
          }
          DungeonRoomPreviewState.field_c[var2] = null;
          var2++;
        } while (var3 == 0);
        if (param0 != -76) {
          this.buildDungeonBuilderSprites(-63);
        }
        this.updateSaveAffordability((byte) 34);
        return;
    }

    private final void requestExitDungeonBuilder(boolean param0, byte param1) {
        int var3;
        String var4;
        int var5;
        String var6;
        var5 = DungeonAssault.field_K;
        var3 = 0;
        if (param1 > -3) {
          this.updateSaveAffordability((byte) 76);
        }
        scanLoop1: while (true) {
          if (var3 < 49) {
            if (var5 != 0) {
              break scanLoop1;
            }
            if (null == DungeonRoomPreviewState.field_c[var3] ||
              var5 != 0) {
              var3++;
              continue;
            }
          }
          if (var3 == 49) {
            if (!ScrollableWidgetContainer.isOfflineMode(true) &&
              !DungeonProfileState.field_d.field_H) {
              DungeonRoomType.field_B.writeCipheredByte((byte) -106, 58);
            }
            if (ByteArrayPoolSupport.field_g) {
              DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, 5, param0);
              return;
            }
            DungeonImageButton.switchDungeonScreen(RaidPresentationResources.field_Hb, 0, RaidPresentationResources.field_Hb, param0);
            return;
          }
          break;
        }
        var6 = CipherPacketBuffer.field_x;
        var4 = var6;
        if (!DungeonProfileState.field_d.field_H) {
          var4 = var6 + SecondaryNodeDeque.field_c;
        }
        this.field_b = (DungeonModalDialog) ((Object) new SaveChangesDialog(TextLinkRenderer.field_h, var4));
        return;
    }

    private final void refreshDungeonViewToggles(byte param0) {
        this.refreshDungeonViewToggleSprites(this.field_w, Bzip2State.field_k, (byte) 125, LayeredWidgetTreeNode.field_Kb, ProgressUpdateRequest.field_s);
        this.refreshDungeonViewToggleSprites(this.field_t, Bzip2State.field_k, (byte) 122, LayeredWidgetTreeNode.field_Kb, SoundEffect.field_d);
        if (param0 > -65) {
          this.releaseScreenResources();
        }
        if (DungeonViewSettings.field_Lb == this.field_t.field_B) {
          DungeonViewSettings.field_Lb = !this.field_t.field_B ? true : false;
          this.initializeDungeonBoardArtwork(14);
        }
    }

    private final void buildDungeonBuilderSprites(int param0) {
        StableScreenAssets.field_d = DungeonBuilderScreen.scaleDungeonArtworkFrames(AccountNameResponses.field_d, 400);
        ClientSceneResources.field_a = DungeonBuilderScreen.scaleDungeonArtworkFrames(SavedRasterState.field_r, 400);
        SecondaryNodeDequeIterator.field_m = DungeonBuilderScreen.scaleDungeonArtworkFrames(TextFieldRenderer.field_w, param0 - 2398);
        int var2 = 390;
        int var3 = 300;
        RoomDetailsTooltip.field_g = new RgbSprite(var2, var3);
        if (param0 != 2798) {
          this.field_N = (FlickeringFlameEffect) null;
        }
        NormalMappedRenderTargetStack.pushColorRenderTarget(RoomDetailsTooltip.field_g);
        ChatMessageBuffer.field_d.drawDownscaledAreaAveraged(0, 0, var2, var3);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    private final void initializeDungeonBuilderControls(int param0) {
        this.resetScreenWidgets();
        this.field_R = new ButtonSelectionGroup(true);
        this.field_M = new ButtonSelectionGroup(false);
        ContentTransitionDialog.field_nb = new ScrollableWidgetContainer(8, 90, 180, 382);
        this.field_Q = ValidationStatusWidget.createLabeledMenuButton(16, 12, IntrusiveNode.field_c, ClientSocialListSupport.field_i, param0 ^ -18245, MasteryOrbWidget.field_P);
        this.field_O = ValidationStatusWidget.createLabeledMenuButton(472, 12, IntrusiveNode.field_c, ClientSocialListSupport.field_i, param0 ^ -18248, MatchingFieldValidator.field_r.toUpperCase());
        this.field_A = ResizableModalDialog.createGroupedImageButton(24, 87, 66, BoundedRandomSupport.field_c, this.field_M);
        this.field_L = ResizableModalDialog.createGroupedImageButton(55, 96, 66, DungeonImageButton.field_E, this.field_M);
        this.field_C = ResizableModalDialog.createGroupedImageButton(86, 110, 66, DungeonConstructionBudget.field_b, this.field_M);
        this.field_P = ResizableModalDialog.createGroupedImageButton(117, 87, 66, DualLinkHashTable.field_c, this.field_M);
        this.field_y = ResizableModalDialog.createGroupedImageButton(148, 91, 66, DungeonAssetInitialization.field_f, this.field_M);
        this.field_p.addFirst(ContentTransitionDialog.field_nb, false);
        this.field_p.addFirst(this.field_Q, false);
        this.field_p.addFirst(this.field_O, false);
        this.field_p.addFirst(this.field_A, false);
        this.field_p.addFirst(this.field_L, false);
        this.field_p.addFirst(this.field_C, false);
        this.field_p.addFirst(this.field_P, false);
        this.field_p.addFirst(this.field_y, false);
        this.field_A.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{ValidationStatusWidget.field_U}, SocketArchiveNetworkClient.field_w, 30496)));
        this.field_L.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{SpriteFrameSkin.field_d}, SocketArchiveNetworkClient.field_w, param0 + 12257)));
        this.field_C.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{IntrusiveDequeCursor.field_c}, SocketArchiveNetworkClient.field_w, param0 + 12257)));
        this.field_P.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{BufferedSocket.field_a}, SocketArchiveNetworkClient.field_w, 30496)));
        this.field_y.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip(StandardContentDialog.substituteIndexedPlaceholders(new String[]{WeightedLruCache.field_f}, SocketArchiveNetworkClient.field_w, 30496)));
        this.field_O.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip((String) null, RaidRankingsRequest.field_o, ProgressMessageDialog.field_Lb));
        this.field_Q.field_n = (DungeonTooltip) ((Object) new PlainTextTooltip((String) null, IntroSequenceScreen.field_u, DraggableWidgetContainer.field_M));
        this.populateAvailableRoomWidgets((byte) 26);
        this.field_z = 0;
        this.field_s = false;
        this.field_M.selectButton(this.field_A, -256);
        this.sortRoomConstructionOptions((byte) -124, 0);
        this.field_w = this.createDungeonViewToggle(LayeredWidgetTreeNode.field_Kb, ProgressUpdateRequest.field_s, 491, param0 ^ -18240, 438, Bzip2State.field_k);
        this.field_w.field_B = true;
        this.field_p.addFirst(this.field_w, false);
        this.field_t = this.createDungeonViewToggle(LayeredWidgetTreeNode.field_Kb, SoundEffect.field_d, 491, -1, 401, Bzip2State.field_k);
        this.field_t.field_B = !DungeonViewSettings.field_Lb ? true : false;
        this.field_p.addFirst(this.field_t, false);
        if (param0 == 18239) {
          this.field_q = new AnimatedTooltipDisplay(186, 401, 288, 71);
          this.field_q.displayFormattedTooltipText(true, DungeonBuilderInterfaceSupport.field_c, (byte) 91, VolumeAdjustedMusicTrack.field_c, 16777215);
          return;
        }
    }

    private final void initializeDungeonBoardArtwork(int param0) {
        WhirlpoolHasher.field_a = new RgbSprite[4];
        WhirlpoolHasher.field_a[0] = DisplayNameAvailabilityCheck.createDungeonTileMask(32, param0, 14, 0, 14);
        WhirlpoolHasher.field_a[1] = DisplayNameAvailabilityCheck.createDungeonTileMask(32, 14, 0, 14, 14);
        WhirlpoolHasher.field_a[2] = DisplayNameAvailabilityCheck.createDungeonTileMask(IntrusiveDeque.bitwiseXor(param0, 46), 0, 14, 14, 14);
        WhirlpoolHasher.field_a[3] = DisplayNameAvailabilityCheck.createDungeonTileMask(32, 14, 14, 14, 0);
        if (!DungeonViewSettings.field_Lb) {
          WhirlpoolHasher.field_a = DungeonBuilderScreen.scaleDungeonArtworkFrames(ArchiveLoadQueue.projectIsometricSpriteFrames(WhirlpoolHasher.field_a, param0 - 14), 400);
        }
        if (DungeonViewSettings.field_Lb) {
          this.field_u = (DungeonViewport) ((Object) new OverheadDungeonViewport((DungeonRaidScreen) null, 350, 261));
          if (DungeonAssault.field_K != 0) {
            this.field_u = null;
          }
        } else {
          this.field_u = null;
        }
        StandardContentDialog.initializeDungeonRoomAnimations((byte) 59);
    }

    final void releaseScreenResources() {
        LinearSliderRenderer.field_e = null;
        StableScreenAssets.field_d = null;
        ClientSceneResources.field_a = null;
        SpriteGeometry.field_x = null;
        DialControlRenderer.field_a = null;
        ClientSceneResources.field_f = null;
        WhirlpoolHasher.field_a = null;
        PackedBitSet.field_c = null;
        RoomDetailsTooltip.field_g = null;
        SecondaryNodeDequeIterator.field_m = null;
        DefaultTextWidgetRenderer.field_r = null;
        ViewportSizingController.field_f = null;
        super.releaseScreenResources();
        System.gc();
    }

    private final void saveDungeonChanges(int param0) {
        int stackIn_23_0 = 0;
        int stackIn_23_1 = 0;
        int stackIn_56_0 = 0;
        int var2 = 0;
        int var3 = 0;
        int var2Lifetime1;
        var3 = DungeonAssault.field_K;
        if (param0 < 56) {
          this.drawIsometricDungeonBuilderGrid(-105, -4, 26);
        }
        if (DungeonProfileState.field_d.field_s >= DungeonConstructionBudget.field_c) {
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameCompleted2 = true;
          if (!ScrollableWidgetContainer.isOfflineMode(true)) {
            DungeonRoomType.field_B.writeCipheredByte((byte) -127, 57);
            var2 = 0;
            while (var2 < 49) {
              stackIn_23_0 = 0;
              stackIn_23_1 = var2;
              if (var3 == 0) {
                if (stackIn_23_0 != stackIn_23_1 &&
                  6 != var2 &&
                  var2 != 24 &&
                  var2 != 42 && var2 != 48) {
                  if (null != DungeonRoomPreviewState.field_c[var2]) {
                    DungeonRoomType.field_B.writeByte(6, DungeonRoomPreviewState.field_c[var2].field_a);
                  } else {
                    DungeonRoomType.field_B.writeByte(6, 0);
                  }
                }
                var2++;
                continue;
              }
              if (stackIn_23_0 <= stackIn_23_1) {
                decompiledFrameCompleted2 = false;
                break;
              }
              stackIn_56_0 = -1;
              decompiledFrameCompleted1 = false;
              break;
            }
          }
          if ((decompiledFrameCompleted2) &&
            (decompiledFrameCompleted1)) {
            if (DungeonConstructionBudget.field_c > 0) {
              DungeonProfileState.field_d.field_s = DungeonProfileState.field_d.field_s - DungeonConstructionBudget.field_c;
            }
            var2Lifetime1 = 0;
            while (49 > var2Lifetime1) {
              stackIn_56_0 = -1;
              if (var3 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              if (stackIn_56_0 != ~var2Lifetime1 &&
                var2Lifetime1 != 6 &&
                24 != var2Lifetime1 &&
                var2Lifetime1 != 42 && (var2Lifetime1 != 48 ||
                var3 != 0) && null != DungeonRoomPreviewState.field_c[var2Lifetime1]) {
                DungeonProfileState.field_d.field_L[var2Lifetime1] = new DungeonTileState(DungeonRoomPreviewState.field_c[var2Lifetime1].field_a);
                DungeonProfileState.field_d.field_L[var2Lifetime1].field_c = DungeonRoomPreviewState.field_c[var2Lifetime1].field_c;
                DungeonRoomPreviewState.field_c[var2Lifetime1] = null;
              }
              var2Lifetime1++;
            }
          }
          if ((decompiledFrameCompleted1) &&
            (decompiledFrameCompleted0)) {
            stackIn_56_0 = 0;
          }
          DungeonConstructionBudget.field_c = stackIn_56_0;
          this.updateSaveAffordability((byte) -91);
        }
    }

    private final void drawTintedDungeonRoomSprite(int param0, int param1, int param2, int param3, RgbSprite param4) {
        int stackIn_15_0 = 0;
        int stackIn_15_1 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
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
        int stackIn_15_0Lifetime1;
        int stackIn_15_1Lifetime1;
        var20 = DungeonAssault.field_K;
        try {
          var6_int = 256;
          if (0 == DungeonProfileState.field_d.field_L[param2].field_a) {
            var6_int = 128;
          }
          var7 = 10066329;
          var8 = var6_int * (192 + ((var7 & 16711680) >> 18)) / 255;
          var9 = (((var7 & 65280) >> 10) + 192) * var6_int / 255;
          var10 = (((var7 & 255) >> 2) + 192) * var6_int / 255;
          var11 = 0;
          var12 = (param4.field_A + param3) * SoftwareRasterizer.field_i + (param0 + param4.field_w);
          var13 = -param4.field_y + SoftwareRasterizer.field_i;
          var15 = -param4.field_v;
          if (param1 <= 54) {
            this.refreshDungeonViewToggleSprites((DungeonImageButton) null, (String) null, (byte) -123, (String) null, (String) null);
          }
          while (var15 < 0) {
            if (var20 != 0) {
              return;
            }
            var14 = -param4.field_y;
            while (var14 < 0) {
              var16 = param4.field_B[var11];
              stackIn_15_0 = 0;
              stackIn_15_1 = var16;
              if (stackIn_15_0 != stackIn_15_1) {
                var17 = var16 & 16711680;
                var18 = var16 & 65280;
                var19 = var16 & 255;
                var18 = var18 * var9;
                var17 = var17 * var8;
                var19 = var19 * var10;
                var16 = var17 & -16777216 | var18 & 16711680 | var19 & 65280;
                SoftwareRasterizer.field_b[var12] = var16 >>> 8;
              }
              var12++;
              var11++;
              var14++;
            }
            stackIn_15_0Lifetime1 = var12;
            stackIn_15_1Lifetime1 = var13;
            var12 = stackIn_15_0Lifetime1 + stackIn_15_1Lifetime1;
            var15++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_19_0 = var6;
          stackIn_19_1 = new StringBuilder().append("p.P(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    private final void drawIsometricDungeonBuilderGrid(int param0, int param1, int param2) {
        int stackIn_9_0 = 0;
        int stackIn_9_1 = 0;
        int stackIn_23_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_42_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_57_0 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        PlayerDungeonProfile var14 = null;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var10Lifetime2;
        int var11Lifetime2;
        int var12Lifetime2;
        int var10Lifetime1Lifetime1;
        int var11Lifetime1Lifetime1;
        int var12Lifetime1Lifetime1;
        var13 = DungeonAssault.field_K;
        RoomDetailsTooltip.field_g.draw(-(RoomDetailsTooltip.field_g.field_y >> 1) + param2 + 2, param1 + 12);
        var14 = DungeonProfileState.field_d;
        if (param0 != 8) {
          field_x = (int[]) null;
        }
        var5 = 0;
        do {
          if (var5 > 140) {
            var5 = 0;
            break;
          }
          SoftwareRasterizer.drawHorizontalLine(-(var5 * 4 / 3) + param2, var5 + 18 + param1, var5 * 8 / 3, 0);
          SoftwareRasterizer.drawHorizontalLine(param2 - var5 * 4 / 3, -var5 + 280 + param1 + 18, var5 * 8 / 3, 0);
          var5++;
        } while (var13 == 0);
        while (true) {
          stackIn_9_0 = var5;
          stackIn_9_1 = 7;
          if (stackIn_9_0 < stackIn_9_1) {
            var6 = param2 - (1 + var5) * 27;
            var7 = 20 * var5 + param1;
            var8 = 6 - var5;
            stackIn_40_0 = 0;
            if (var13 == 0) {
              var9 = stackIn_40_0;
              while (var9 < 1 + var5) {
                stackIn_9_0 = -1;
                stackIn_9_1 = ~var9;
                if (stackIn_9_0 == stackIn_9_1) {
                  if (0 != var8 &&
                    var8 != 6) {
                    this.drawTintedDungeonRoomSprite(var6, 92, var8, var7 + 4, StableScreenAssets.field_d[5]);
                  }
                } else {
                  var10 = var14.field_k.isBitSet(35 + var8, (byte) 109) ? 1 : 0;
                  var11 = 5;
                  if (var10 != 0) {
                    var12 = 0;
                    stackIn_23_0 = (var12 != 0) ? 1 : 3;
                    var11 = stackIn_23_0;
                  }
                  this.drawTintedDungeonRoomSprite(var6, 97, var8, 4 + var7, StableScreenAssets.field_d[var11]);
                }
                if (var5 == var9) {
                  if (var8 != 6 &&
                    var8 != 48) {
                    this.drawTintedDungeonRoomSprite(27 + var6, 119, var8, var7 + 4, StableScreenAssets.field_d[4]);
                  }
                } else {
                  var10Lifetime2 = var14.field_k.isBitSet(var8 - var8 / 7, (byte) 125) ? 1 : 0;
                  var11Lifetime2 = 4;
                  if (var10Lifetime2 != 0) {
                    var12Lifetime2 = 0;
                    stackIn_35_0 = (var12Lifetime2 != 0) ? 0 : 2;
                    var11Lifetime2 = stackIn_35_0;
                  }
                  this.drawTintedDungeonRoomSprite(27 + var6, 110, var8, 4 + var7, StableScreenAssets.field_d[var11Lifetime2]);
                }
                this.drawBuilderDungeonRoom(var7, var6, (byte) 127, var8);
                var6 += 54;
                var9++;
                var8 += 8;
              }
              var5++;
              continue;
            }
          } else {
            stackIn_40_0 = 7;
          }
          var5 = stackIn_40_0;
          while (true) {
            stackIn_42_0 = 13;
            if (stackIn_42_0 > var5) {
              var6Lifetime1 = -((13 - var5) * 27) + param2;
              var7Lifetime1 = param1 + var5 * 20;
              var8Lifetime1 = 7 * var5 - 42;
              if (var13 == 0) {
                var9Lifetime1 = 0;
                while (13 - var5 > var9Lifetime1) {
                  var10Lifetime1 = var14.field_k.isBitSet(var8Lifetime1 + 35, (byte) 86) ? 1 : 0;
                  var11Lifetime1 = 5;
                  stackIn_42_0 = var10Lifetime1;
                  if (stackIn_42_0 != 0) {
                    var12Lifetime1 = 0;
                    stackIn_51_0 = (var12Lifetime1 != 0) ? 1 : 3;
                    var11Lifetime1 = stackIn_51_0;
                  }
                  this.drawTintedDungeonRoomSprite(var6Lifetime1, 57, var8Lifetime1, 4 + var7Lifetime1, StableScreenAssets.field_d[var11Lifetime1]);
                  var10Lifetime1Lifetime1 = var14.field_k.isBitSet(var8Lifetime1 - var8Lifetime1 / 7, (byte) 110) ? 1 : 0;
                  var11Lifetime1Lifetime1 = 4;
                  if (var10Lifetime1Lifetime1 != 0) {
                    var12Lifetime1Lifetime1 = 0;
                    stackIn_57_0 = (var12Lifetime1Lifetime1 == 0) ? 2 : 0;
                    var11Lifetime1Lifetime1 = stackIn_57_0;
                  }
                  this.drawTintedDungeonRoomSprite(27 + var6Lifetime1, 124, var8Lifetime1, var7Lifetime1 + 4, StableScreenAssets.field_d[var11Lifetime1Lifetime1]);
                  this.drawBuilderDungeonRoom(var7Lifetime1, var6Lifetime1, (byte) 127, var8Lifetime1);
                  if (0 == var9Lifetime1) {
                    if (var8Lifetime1 != 0) {
                      if (42 != var8Lifetime1) {
                        StableScreenAssets.field_d[4].draw(var6Lifetime1, 20 + (4 + var7Lifetime1));
                        if (-var5 + 12 == var9Lifetime1 &&
                          42 != var8Lifetime1 &&
                          var8Lifetime1 != 48) {
                          StableScreenAssets.field_d[5].draw(27 + var6Lifetime1, 24 + var7Lifetime1);
                        }
                      } else {
                        if (-var5 + 12 == var9Lifetime1 &&
                          42 != var8Lifetime1 &&
                          var8Lifetime1 != 48) {
                          StableScreenAssets.field_d[5].draw(27 + var6Lifetime1, 24 + var7Lifetime1);
                        }
                      }
                    } else {
                      if (-var5 + 12 == var9Lifetime1 &&
                        42 != var8Lifetime1 &&
                        var8Lifetime1 != 48) {
                        StableScreenAssets.field_d[5].draw(27 + var6Lifetime1, 24 + var7Lifetime1);
                      }
                    }
                  } else {
                    if (-var5 + 12 == var9Lifetime1 &&
                      42 != var8Lifetime1 &&
                      var8Lifetime1 != 48) {
                      StableScreenAssets.field_d[5].draw(27 + var6Lifetime1, 24 + var7Lifetime1);
                    }
                  }
                  var8Lifetime1 += 8;
                  var6Lifetime1 += 54;
                  var9Lifetime1++;
                }
                var5++;
                continue;
              }
            }
            return;
          }
        }
    }

    final void initializeScreen(boolean param0) {
        super.initializeScreen(param0);
        RaidPartySelectionDialog.transitionMenuMusic((byte) 121, SaveChangesDialog.field_w);
        DungeonBuilderScreen.tintPanelWithRadialLight(this.field_e, 188, 48, 605, 400, 394, 220);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_e);
        DungeonBuilderScreen.blendFilledRectangleWithStoredAlpha(8, 46, 180, 427, 16777215, 32, 128);
        RaiderDefinition.drawTiledPanelBorder(false, 388, 15, true, 80);
        RaiderDefinition.drawTiledPanelBorder(false, 426, 617, true, 46);
        DungeonBuilderScreen.drawInsetPanelShadow(8, 47, 172, 425, 256, 32, 8, 128);
        DungeonBuilderScreen.drawInsetPanelShadow(8, 8, 172, 32, 256, 64, 4, 128);
        DungeonBuilderScreen.drawInsetPanelShadow(460, 8, 172, 32, 256, 64, 4, 128);
        DungeonBuilderScreen.drawInsetPanelShadow(188, 8, 264, 32, 256, 64, 4, 128);
        this.field_E.drawAt(12, 32, 320 - (this.field_E.field_i >> 1));
        SocialListConnectionState.drawUncappedVerticalFrameTrim(-116, 0, 480, 0);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(48, 180, 480, 0);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(-93, 605, 480, 48);
        DecodedSpriteMetrics.drawVerticalFrameTrim(32, 452, 8, 1, 2, 1);
        SocialListConnectionState.drawUncappedVerticalFrameTrim(-112, -MatchingFieldValidator.field_o.field_d + 640, 480, 0);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 0, (byte) 53);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, 40, (byte) 91);
        AwtRasterBuffer.drawHorizontalFrameTrim(0, 640, -PcmOutputWorker.field_e.field_b + 480, (byte) 102);
        DungeonBuilderScreen.drawRecessedPanelFrame(14, 55, 161, 36);
        DungeonBuilderScreen.blendFilledRectangleWithStoredAlpha(188, 55, 418, 83, 8421504, 128, 128);
        DungeonBuilderScreen.drawInsetPanelShadow(188, 55, 418, 83, 256, 64, 4, 32);
        DungeonBuilderScreen.blendHorizontalLineWithStoredAlpha(188, 55, 418, 11184810, 255, 128);
        DungeonBuilderScreen.blendHorizontalLineWithStoredAlpha(188, 137, 418, 11184810, 255, 128);
        DungeonBuilderScreen.blendFilledRectangleWithStoredAlpha(186, 400, 418, 87, 8421504, 32, 64);
        DungeonBuilderScreen.blendHorizontalLineWithStoredAlpha(186, 399, 418, 0, 255, 128);
        DungeonBuilderScreen.blendHorizontalLineWithStoredAlpha(186, 400, 418, 11184810, 255, 128);
        DungeonBuilderScreen.drawInsetPanelShadow(186, 402, 420, 70, 256, 64, 4, 32);
        DungeonBuilderScreen.drawRecessedPanelFrame(484, 327, 144, 30);
        DungeonBuilderScreen.drawRecessedPanelFrame(484, 364, 144, 30);
        DungeonBuilderScreen.drawRecessedPanelFrame(484, 401, 144, 30);
        DungeonBuilderScreen.drawRecessedPanelFrame(484, 438, 144, 30);
        NormalMappedRenderTargetStack.restoreRenderTarget();
        this.buildDungeonBuilderSprites(2798);
        DungeonConstructionBudget.field_c = 0;
        DungeonRoomPreviewState.field_c = new DungeonTileState[49];
        RaidMusicPlayback.field_a = -1;
        ArchiveLoadStep.clearDungeonAnimationFrameCaches((byte) 124);
        this.initializeDungeonBuilderControls(18239);
        this.initializeDungeonBoardArtwork(14);
        this.field_H = null;
        this.field_N = new FlickeringFlameEffect(204, 394, 80, 160, 16711680, 768, 249);
        this.field_I = new FlickeringFlameEffect(600, 111, 80, 160, 16711680, 768, 249);
        TriangleMesh.advanceTutorialForEvent(-13716, this.field_v[15], 18);
    }

    DungeonBuilderScreen() {
        this.field_E = new TexturedTitleSprite(IntrusiveNode.field_c, DungeonBuilderInterfaceSupport.field_c, RegistrationAgreementPane.field_M);
    }

    static {
        field_K = "Please wait...";
        field_x = new int[8192];
        field_J = new String[]{null, "Each <%raider> has four skills - <%attack>, <%defence>, <%dodge> and <%sneak> - displayed as bars above your party selection. Some raiders also possess a special ability."};
        field_r = "Raids: ";
    }
}
