/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CreatureRemovalConfirmationDialog extends FramedMessageDialog {
    static String field_l;
    static PackedCreatureMesh[] field_i;
    static int field_k;
    boolean field_j;
    private FridgeCreature field_h;

    final static void initializeQuickChatWidgets(BitmapFont param0, ResourceArchive param1, int param2) {
        int var8 = 0;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        QuickChatCategoryDefinition var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var9 = 0;
        String var10 = null;
        Throwable var11 = null;
        Throwable var12 = null;
        BitmapFont var13 = null;
        int[] var17 = null;
        var9 = BachelorFridge.field_y;
        try {
          var3_int = SetMoveSlotCooldownEffect.field_k;
          QuickChatMenuRoot.field_a = new UiComponent(0L, (UiComponent) null);
          if (param1 == null) {
            var11 = (Throwable) null;
            SpiltMilkEvent.reportClientError(1, "QC1", (Throwable) null);
            return;
          }
          param1.field_g = false;
          param1.field_e = 0;
          QuickChatAndRetryState.field_l = new QuickChatCategoryArchive(var3_int, param1, param1);
          WrappedAngleInterpolator.field_h = new QuickChatPhraseArchive(var3_int, param1, param1, new FoodItemPacketAndAudioSupport());
          var4 = CurryArenaTheme.findDefaultQuickChatCategory(128);
          if (var4 == null) {
            var12 = (Throwable) null;
            SpiltMilkEvent.reportClientError(1, "QC2", (Throwable) null);
            return;
          }
          SuperSpeedAllSpecial.makeQuickChatPlaceholder(0, var4);
          var13 = (BitmapFont) null;
          SingleButtonNoticeDialog.field_k = RisingStatusIconEffect.createStyledLobbyButton(1513239, 1513239, 0, 1127256, 65793, 8947848, -24, (BitmapFont) null, 4020342, 2245737, 5138823, 65793, 65793);
          RestoreOriginalTileChange.field_p = RisingStatusIconEffect.createStyledLobbyButton(0, 0, 16764006, 0, 0, 0, -24, param0, 0, 0, 0, 0, 0);
          DirectionalCreatureParticleBurst.field_i = RisingStatusIconEffect.createStyledLobbyButton(0, 0, 16777215, 0, 0, 0, -24, param0, 0, 0, 0, 0, 0);
          var5 = SoftwareRasterizer.field_i;
          var6 = SoftwareRasterizer.field_c;
          var17 = SoftwareRasterizer.field_e;
          if (param2 > -53) {
            var10 = (String) null;
            CreatureRemovalConfirmationDialog.applyRequestedDisplayName((String) null, -16);
          }
          GameOptionValueList.field_a = new Sprite(10, 14);
          GameOptionValueList.field_a.bindAsRenderTarget();
          for (var8 = 2; 7 > var8; var8++) {
            SoftwareRasterizer.drawVerticalLine(var8, var8 + 1, 14 - (var8 << 1), 16777215);
          }
          SoftwareRasterizer.setTarget(var17, var5, var6);
          BattleResultsTutorialLesson.field_m = CreatureActor.buildQuickChatCategoryMenu(SingleButtonNoticeDialog.field_k, var4, RestoreOriginalTileChange.field_p, DirectionalCreatureParticleBurst.field_i, false);
          QuickChatMenuRoot.field_a.children = new IntrusiveDeque();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("gaa.B(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(')').toString());
        }
    }

    final static void initializeChatComposerWidgets(UiComponent param0, UiComponent param1, byte param2, UiComponent param3, UiComponent param4) {
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        String var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        String var7 = null;
        var6 = BachelorFridge.field_y;
        try {
          if (CreatureSpriteRenderer.field_C != null) {
            return;
          }
          CreatureSpriteRenderer.field_q = false;
          if (AlphaWidgetContainer.field_I) {
            var5 = CreatureStatusEffectEntry.field_h;
          } else {
            if (!ToggleBoxPainter.field_j) {
              var5 = FoodBasketWidgetState.field_a;
            } else {
              var5 = ContentTransitionDialog.field_eb;
            }
          }
          var7 = (String) null;
          EventEffect.setChatHeaderText(SlowAllAnimation.field_w, 5, var5, 0, (String) null);
          HailAnimation.field_A.field_G = (8355711 & BacteriumTimedPoseAnimation.field_l.field_G >> 1) + SlowAllAnimation.field_w - ((SlowAllAnimation.field_w & 16711422) >> 1);
          HailAnimation.field_A.field_ab = ((BacteriumTimedPoseAnimation.field_l.field_ab & 16711423) >> 1) - (8355711 & SlowAllAnimation.field_w >> 1) + SlowAllAnimation.field_w;
          HailAnimation.field_A.field_w = ((BacteriumTimedPoseAnimation.field_l.field_w & 16711423) >> 1) + (-((SlowAllAnimation.field_w & 16711423) >> 1) + SlowAllAnimation.field_w);
          CreatureSpriteRenderer.field_C = HailAnimation.field_A;
          EdgeDetectOperator.field_q = DisableSpecial.field_r;
          IconButtonMenuScreen.field_h = new UiComponent(0L, param4);
          FridgeFoodGroup.field_b = new UiComponent(0L, param3);
          RestoreOriginalTileChange.field_m = new UiComponent(0L, (UiComponent) null);
          BacteriumHorizontalStepAnimation.field_p = new UiComponent(0L, param1);
          HailAnimation.field_A = new UiComponent(0L, param0);
          HailAnimation.field_A.field_jb = PerlinNoiseOperator.field_r;
          BacteriumHorizontalStepAnimation.field_p.addChildComponent(-1, HailAnimation.field_A);
          if (param2 != 55) {
            field_k = -39;
          }
          DisableSpecial.field_r = new UiComponent(0L, EdgeDetectOperator.field_q);
          BacteriumHorizontalStepAnimation.field_p.addChildComponent(param2 ^ -56, DisableSpecial.field_r);
          BoardChangeAnimation.field_k = new UiComponent(0L, BacteriumTimedPoseAnimation.field_l, FlySpecial.field_s);
          ChangeCreatureStatOrHealthEffect.field_k = new UiComponent(0L, BacteriumTimedPoseAnimation.field_l);
          IconButtonMenuScreen.field_h.addChildComponent(param2 ^ -56, FridgeFoodGroup.field_b);
          IconButtonMenuScreen.field_h.addChildComponent(-1, RestoreOriginalTileChange.field_m);
          RestoreOriginalTileChange.field_m.addChildComponent(param2 ^ -56, BacteriumHorizontalStepAnimation.field_p);
          RestoreOriginalTileChange.field_m.addChildComponent(param2 ^ -56, BoardChangeAnimation.field_k);
          RestoreOriginalTileChange.field_m.addChildComponent(-1, ChangeCreatureStatOrHealthEffect.field_k);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_14_0 = var5_ref;
          stackIn_14_1 = new StringBuilder().append("gaa.F(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param4 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final static void applyRequestedDisplayName(String param0, int param1) {
        try {
          DirectionalCreatureSpriteReveal.setPendingDisplayName(param0, (byte) 92);
          HorizontalGradientOperator.showAccountPrompt(false, LoginBrowserState.field_m, false);
          if (param1 > -81) {
            String var3 = (String) null;
            CreatureRemovalConfirmationDialog.applyRequestedDisplayName((String) null, -56);
          }
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gaa.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    private final void addCreatureRemovalButtons(byte param0) {
        int var2 = 35 % ((15 - param0) / 49);
        this.field_a.children = null;
        this.addDialogButton(OneSpecial.field_s, 40, -4586, 72, 334, 260);
        this.addDialogButton(BananarangSpecial.field_s, 40, -4586, 72, 334, 366);
    }

    public static void clearCreatureDialogResources(int param0) {
        field_l = null;
        field_i = null;
        if (param0 != 350) {
          String var2 = (String) null;
          CreatureRemovalConfirmationDialog.applyRequestedDisplayName((String) null, -96);
        }
    }

    CreatureRemovalConfirmationDialog(int param0, int param1, int param2, int param3, boolean param4, FridgeCreature param5) {
        super(param0, param1, param2, param3, 0, (String) null);
        try {
          this.field_j = param4 ? true : false;
          this.field_h = param5;
          this.addCreatureRemovalButtons((byte) 82);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "gaa.<init>(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawCreatureRemovalConfirmation(int param0) {
        NoEffectSpecialEvent.field_r.draw(this.field_g, this.field_f);
        SoftwareRasterizer.fillRoundedRectangleAlpha(this.field_g + 40, this.field_f + 20, this.field_d - 110, this.field_c - 30, 20, 65793, 64);
        this.field_h.field_v.drawCreature(false, false, 2048, 2048, param0, -28, 256, 230, 150);
        if (this.field_j) {
          ColorizeOperator.drawOffsetParagraphLayers(1, 14, 300, 16777215, this.field_f + 10, 300, 65793, true, CreatureReferenceAndRemovalState.field_a, 0, this.field_g + 54);
          BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(284, (byte) -56, 310, 16777215, FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{this.field_h.field_g.field_o.field_h}, MultiplayerAccessMessages.field_o), 65793);
          EventAnimation.field_r.draw(244, 330);
          BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(356, (byte) -111, 298, !this.field_j ? 8421504 : 16777215, OneSpecial.field_s, 65793);
          EventAnimation.field_r.draw(350, 330);
          BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(356, (byte) -65, 402, 16777215, BananarangSpecial.field_s, 65793);
          return;
        }
        ColorizeOperator.drawOffsetParagraphLayers(1, 14, 300, 16777215, this.field_f + 16, 300, 65793, true, FishRainEvent.field_r, 0, this.field_g + 54);
        BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(284, (byte) -95, 310, 16777215, StartupUiAndReportTextState.field_a, 65793);
        EventAnimation.field_r.draw(244, 330);
        BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(356, (byte) -111, 298, !this.field_j ? 8421504 : 16777215, OneSpecial.field_s, 65793);
        EventAnimation.field_r.draw(350, 330);
        BacteriumVerticalStepAnimation.drawCenteredShadowedCaption(356, (byte) -65, 402, 16777215, BananarangSpecial.field_s, 65793);
    }

    static {
        field_l = "You";
    }
}
