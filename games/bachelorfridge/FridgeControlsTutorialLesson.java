/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FridgeControlsTutorialLesson extends TutorialLesson {
    static ResourceArchive field_l;

    final static boolean handleInterfaceKeyPress(int param0, int param1, boolean param2, int param3) {
        if (null != NetworkGameClient.field_u &&
          NetworkGameClient.field_u.isPlayerContextMenuOpen(true)) {
          MembershipBenefitsAssets.dismissActiveChatContextMenu(-87);
          return true;
        }
        if (null != HslAdjustOperator.field_n &&
          HslAdjustOperator.field_n.cancelOnEscape((byte) -116)) {
          HslAdjustOperator.field_n = null;
          MembershipBenefitsAssets.dismissActiveChatContextMenu(96);
          return true;
        }
        if (SuperSpeedAllEvent.handleContactPromptKey(2)) {
          return true;
        }
        if (WidgetRenderStyle.dispatchActiveWidgetInput(param1, param0, param3, param2)) {
          return true;
        }
        return false;
    }

    public static void releaseStatics(int param0) {
        field_l = null;
        if (param0 != 10046) {
          field_l = (ResourceArchive) null;
        }
    }

    FridgeControlsTutorialLesson() {
        super(false, new String[]{PasswordValidator.field_h, WeaveOperator.field_n, WeaveOperator.field_m, WidgetTheme.field_g, MatchStatisticsAccumulator.field_h, TeleportSpecial.field_p}, BoardChange.field_h);
        this.field_c = new int[][]{new int[]{180, 20}, new int[]{110, 190}, new int[]{70, 30}, new int[]{190, 310}, new int[]{30, 90}, new int[]{160, 350}, new int[]{200, 190}};
    }

    final void handleTutorialEvent(int param0, byte param1) {
        int var4;
        var4 = BachelorFridge.field_y;
        if (param0 != 1) {
          if (param0 != 2) {
            if (param0 != 3) {
              if (param0 == 4) {
                this.field_a = 4;
                this.recordTutorialStep(1);
                this.showTutorialTip(94);
              } else {
                if (param0 != 5) {
                  if (param0 == 6) {
                    this.field_a = 6;
                    this.recordTutorialStep(param1 - 72);
                    this.showTutorialTip(116);
                  } else {
                    if (34 == param0 &&
                      this.isLessonComplete((byte) 95)) {
                      ShieldSpecial.advanceFridgeTutorialLesson(23621);
                    }
                  }
                } else {
                  this.field_a = 5;
                  this.recordTutorialStep(1);
                  this.showTutorialTip(74);
                }
              }
            } else {
              this.field_a = 3;
              this.recordTutorialStep(1);
              this.showTutorialTip(param1 + 17);
            }
          } else {
            this.field_a = 2;
            this.recordTutorialStep(1);
            this.showTutorialTip(70);
          }
        } else {
          this.field_a = 1;
          this.recordTutorialStep(1);
          this.showTutorialTip(param1 ^ 39);
        }
        if (param1 != 73) {
          FridgeControlsTutorialLesson.updateIgnoreListPanel(false, 111, 23);
        }
    }

    final static void updateIgnoreListPanel(boolean param0, int param1, int param2) {
        VerticalScrollPane stackIn_3_0;
        int stackIn_3_1;
        int stackIn_3_2;
        int stackIn_3_3;
        boolean stackIn_4_4 = false;
        UiComponent stackIn_20_0 = null;
        String stackIn_21_1 = null;
        int stackIn_24_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        IntrusiveDeque var4 = null;
        int var5 = 0;
        Object var6 = null;
        SocialContactListRow var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        String var14_ref_String = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        PlayerContextMenu var17 = null;
        PlayerContextMenu var18 = null;
        var16 = BachelorFridge.field_y;
        try {
          stackIn_3_0 = RageAnimation.field_w.field_xb;
          stackIn_3_1 = 2 + LeaderboardRequestAndNoticeState.field_h;
          stackIn_3_2 = 2;
          stackIn_3_3 = (6 + 3 * LeaderboardRequestAndNoticeState.field_h) * param1;
          stackIn_4_4 = (RageAnimation.field_w.field_xb == QuickChatAndRetryState.field_m);
          var3_int = ((VerticalScrollPane) (Object) stackIn_3_0).handleVerticalScrollInput(stackIn_3_1, stackIn_3_2, stackIn_3_3, stackIn_4_4, param0, true) ? 1 : 0;
          var4 = RageAnimation.field_w.field_wb.children;
          var5 = -98 / ((-4 - param2) / 42);
          if (2 != PasswordEmailWarningState.field_c &&
            PasswordEmailWarningState.field_c != 1) {
            RageAnimation.field_w.field_u = false;
            RageAnimation.field_w.field_xb.field_wb.field_Z = LobbyPlayerEntry.field_Ab;
            MouseInputHandler.resetChildWidgetInputState((byte) -126, RageAnimation.field_w.field_wb);
            return;
          }
          RageAnimation.field_w.field_u = true;
          RageAnimation.field_w.field_xb.field_wb.field_Z = null;
          var6 = null;
          var7 = (SocialContactListRow) (var4.beginForward((byte) 90));
          while (var7 != null) {
            var8 = 0;
            if (var7.children == null) {
              var7.field_Db = new UiComponent(0L, ClientException.field_c);
              var7.addChildComponent(-1, var7.field_Db);
              var7.field_zb = new UiComponent(0L, ClientException.field_c);
              var7.addChildComponent(-1, var7.field_zb);
              var7.markChildComponentsDirty((byte) 116);
              var8 = 1;
            }
            var7.field_sb = RageAnimation.field_w.field_wb.field_sb;
            var7.field_Db.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, var7.field_sb, 0, 0);
            var9 = 0;
            if (var7.field_Ab != null &&
              !var7.field_Ab.equals("")) {
              var7.field_zb.field_v = TeleportAnimation.field_x;
              var7.field_zb.field_ab = 16737894;
              var7.field_zb.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, TeleportAnimation.field_x.field_n + 3, 0, 0);
              var9 = 1;
            }
            var10 = 0;
            var11 = var7.field_sb;
            if (var9 != 0) {
              var10 = 3 + TeleportAnimation.field_x.field_n;
              var11 = var11 - var10;
            }
            stackIn_20_0 = var7.field_Db;
            if (var11 > 0) {
              stackIn_21_1 = BitmapFont.truncateWithEllipsis(var7.field_Db.field_jb, var7.field_xb, var11);
            } else {
              stackIn_21_1 = var7.field_xb;
            }
            stackIn_20_0.field_Z = stackIn_21_1;
            stackIn_24_0 = (var7.field_Db.field_Z.equals(var7.field_xb)) ? 0 : 1;
            var12 = stackIn_24_0;
            var7.field_Db.setBounds(LeaderboardRequestAndNoticeState.field_h, 31407, var11, var10, 0);
            if (var3_int == 0) {
              var7.field_hb = LeaderboardRequestAndNoticeState.field_h - var7.field_p;
            }
            if (var8 != 0) {
              RageAnimation.field_w.field_wb.positionComponentBelow(false, var7, (UiComponent) (var6), 2);
            }
            if (null != var7.field_zb &&
              var7.field_zb.field_T) {
              MusicPatchPcmStream.field_m = var7.field_Ab;
            } else {
              if (var7.field_Db.field_T &&
                var12 != 0) {
                MusicPatchPcmStream.field_m = var7.field_xb;
              }
            }
            if (var7.field_R != 0) {
              SleepEvent.openPlayerContextMenu(-1, (int[]) null, 0L, var7.field_xb, var7.field_Cb, -1, -113, RageAnimation.field_w.field_xb, var7);
              var17 = NetworkGameClient.field_u;
              var14_ref_String = SleepEvent.field_r;
              var17.field_a.addTextAction(var14_ref_String, true, 7);
              var18 = NetworkGameClient.field_u;
              var14 = PointerXState.field_a;
              var15 = QuickChatCategoryDefinition.field_r;
              var18.field_a.layoutActionMenu(0, false, var14, 0, var15);
            }
            var6 = var7;
            var7 = (SocialContactListRow) (var4.nextForward(0));
          }
          if (RageAnimation.field_w.field_Ab.field_R != 0) {
            RefreshingSpecial.field_p = new ChatInputPrompt(RageAnimation.field_w.field_Ab.field_D, RageAnimation.field_w.field_Ab.field_M, RageAnimation.field_w.field_Ab.field_sb, RageAnimation.field_w.field_Ab.field_p, SuperSpeedAllSpecial.field_p, PendingFoodItemCount.field_i, CreatureArtworkAndCatalogState.field_m, CreatureArtworkAndCatalogState.field_m);
            GzipDecompressor.field_f = 2;
          }
          if (RageAnimation.field_w.field_yb.field_R == 0) {
            return;
          }
          RefreshingSpecial.field_p = new ChatInputPrompt(RageAnimation.field_w.field_yb.field_D, RageAnimation.field_w.field_yb.field_M, RageAnimation.field_w.field_yb.field_sb, RageAnimation.field_w.field_yb.field_p, TextureSampleOperator.field_p, PendingFoodItemCount.field_i, CreatureArtworkAndCatalogState.field_m, CreatureArtworkAndCatalogState.field_m);
          GzipDecompressor.field_f = 3;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "wb.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static EventEffect decodeStartFloodEffect(PacketBuffer param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        StartFloodEffect stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -61 / ((param1 - 52) / 43);
          stackIn_1_0 = new StartFloodEffect();
          return (EventEffect) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("wb.A(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static boolean matchesLocalPlayerName(byte param0, String param1) {
        RuntimeException var2 = null;
        CharSequence var3 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 52) {
            field_l = (ResourceArchive) null;
          }
          var3 = (CharSequence) ((Object) param1);
          stackIn_3_0 = JaggrabDownloader.field_a.equals(HomingMissileSpecial.normalizePlayerName(param0 ^ 52, var3));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("wb.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static TextureOperator decodeTextureOperator(PacketBuffer param0, int param1) {
        int var5 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        TextureOperator var3 = null;
        int var4 = 0;
        int var6 = 0;
        int var7 = 0;
        TextureOperator stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var7 = BachelorFridge.field_y;
        try {
          if (param1 <= 45) {
            FridgeControlsTutorialLesson.updateIgnoreListPanel(false, -57, -18);
          }
          param0.readUnsignedByte(16711935);
          var2_int = param0.readUnsignedByte(16711935);
          var3 = RatedMatchSetupPanel.createTextureOperator(-16, var2_int);
          var3.field_i = param0.readUnsignedByte(16711935);
          var4 = param0.readUnsignedByte(16711935);
          for (var5 = 0; var4 > var5; var5++) {
            var6 = param0.readUnsignedByte(16711935);
            var3.decodeParameter((byte) -71, param0, var6);
          }
          var3.finishDecoding((byte) -68);
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("wb.F(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    final void drawTutorialHighlights(byte param0) {
        int var2 = (int)((-Math.cos((double)(ResourceArchive.field_b * 4) * 3.141592653589793 / 200.0) + 1.0) * 32.0);
        if (0 == (this.field_e & 2)) {
          WelcomeTutorialLesson.field_n.drawWithOpacity(520, 12, var2);
        }
        if ((4 & this.field_e) == 0) {
          CrossedSineBandsOperator.field_s.drawWithOpacity(419, 149, var2);
        }
        if ((this.field_e & 8) == 0) {
          GreenTileParticleEffect.field_i.drawWithOpacity(419, 42, var2);
        }
        if ((this.field_e & 16) == 0) {
          TextureCubicCurve.field_l.drawWithOpacity(522, 318, var2);
        }
        if (param0 <= 103) {
          FridgeControlsTutorialLesson.handleInterfaceKeyPress(-31, 72, false, 62);
        }
        if ((this.field_e & 32) == 0) {
          ColorGradientOperator.field_m.drawWithOpacity(10, 7, var2);
        }
        if ((this.field_e & 64) == 0) {
          NoEffectSpecialEvent.field_q.drawWithOpacity(36, 330, var2);
        }
    }

    static {
    }
}
