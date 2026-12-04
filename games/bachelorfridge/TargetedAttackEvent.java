/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TargetedAttackEvent extends AttackEvent {
    static FirstDecodedSpriteFactory field_x;
    boolean field_t;
    static String field_v;
    static String field_u;
    int field_w;

    TargetedAttackEvent(int param0, CreatureRef param1, int param2, int param3, boolean param4, boolean param5, boolean param6, boolean param7) {
        super(param0, param1, param2, param3, param4, param5, param6);
        try {
          this.field_w = param3;
          this.field_t = param7 ? true : false;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hba.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    TargetedAttackEvent(int param0, PacketBuffer param1) {
        super(param0, param1);
        try {
          if (!this.field_n) {
            this.field_t = 0 != (128 & param1.readUnsignedByte(16711935)) ? true : false;
          }
          this.field_w = param1.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hba.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void apply(BattleState param0, boolean param1) {
        BattleCreature var3 = this.creature.resolveCreature(11, param0);
        if (this.field_r ||
          this.field_n ||
          this.field_t) {
          var3.applyMoveCooldown(this.moveId, (byte) -115);
          return;
        }
        try {
          var3.moveInDirection(param1, this.field_w, this.field_q);
          super.apply(param0, false);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hba.K(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void loadSharedStatisticsPanelAssets(boolean param0, ResourceArchive param1) {
        IndexedSprite[] var10 = null;
        IndexedSprite dupTemp$0 = null;
        IndexedSprite[] var11 = null;
        IndexedSprite[] var4 = null;
        int var5_int = 0;
        IndexedSprite[] var12 = null;
        IndexedSprite[] var5 = null;
        Sprite[] var6 = null;
        Sprite[] var7 = null;
        Sprite[] var8 = null;
        int var6_int = 0;
        int var9 = BachelorFridge.field_y;
        IndexedSprite[] var5Lifetime1;
        int var6_intLifetime1;
        int var6_intLifetime2;
        int var6_intLifetime3;
        int var6_intLifetime4;
        int var6_intLifetime5;
        int var6_intLifetime6;
        try {
          System.gc();
          MiniCreatureStatsPanel.field_h = FullHealEvent.loadFirstColorSpriteByName("mini_stat_bg", param1, "basic", (byte) -35);
          MassPoisonSpecial.field_s = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param1, -93, "stats_tabs");
          FullHealEvent.loadFirstColorSpriteByName("splat_stat", param1, "basic", (byte) 105);
          DreamsEvent.field_r = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "stars");
          DiveBomberAnimation.expandSpriteFramesToFullSize(DreamsEvent.field_r, 122);
          GasCloudEvent.field_q = FullHealEvent.loadFirstColorSpriteByName("options_slime_b", param1, "basic", (byte) -15);
          ShieldAnimation.field_w = FullHealEvent.loadFirstColorSpriteByName("chat_splat", param1, "basic", (byte) -75);
          TileTargetIndicator.field_g = FullHealEvent.loadFirstColorSpriteByName("clock_splat", param1, "basic", (byte) 121);
          ShuffleSpecial.field_r = FullHealEvent.loadFirstColorSpriteByName("top_bar", param1, "basic", (byte) 70);
          ScavengerAnimation.field_w = FullHealEvent.loadFirstColorSpriteByName("bottom_bar", param1, "basic", (byte) 86);
          FullHealAnimation.field_C = FullHealEvent.loadFirstColorSpriteByName("bubble_number", param1, "basic", (byte) 100);
          SauceOfFlameEvent.field_t = FullHealEvent.loadFirstColorSpriteByName("end_button", param1, "basic", (byte) 87);
          ShieldSpecial.field_s = FullHealEvent.loadFirstColorSpriteByName("end_button_held", param1, "basic", (byte) -122);
          LoginIdentifierType.loadNineSliceTilesWithFullEdges("basic_frame", param1, -84, "basic");
          WidgetStyle.field_w = LoginIdentifierType.loadNineSliceTilesWithFullEdges("button_frame", param1, 87, "basic");
          RageSpecial.field_p = LoginIdentifierType.loadNineSliceTilesWithFullEdges("button_frame_hover", param1, -115, "basic");
          BattleState.field_I = LoginIdentifierType.loadNineSliceTilesWithFullEdges("button_frame_pressed", param1, 74, "basic");
          AccountRequestField.field_b = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "move_icons");
          CreatureFeedingTutorialLesson.field_l = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "icon_frames");
          AlphaWidgetContainer.field_D = AccountRequestField.field_b;
          TextureEllipse.field_j = new Sprite(16, 16);
          TextureEllipse.field_j.bindAsRenderTarget();
          AccountRequestField.field_b[2].drawHalfSize(0, 0);
          ProgressDialog.field_U.setAsRasterTarget((byte) -45);
          AppletPopupFrameState.field_m = new Sprite[4][];
          AppletPopupFrameState.field_m[0] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "powerup_hp");
          AppletPopupFrameState.field_m[1] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "powerup_speed");
          AppletPopupFrameState.field_m[2] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "powerup_attack");
          AppletPopupFrameState.field_m[3] = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "powerup_special");
          ResizableModalDialog.field_M = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "status_icons");
          DefaultWidgetRenderer.field_h = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "doughnut", param1)[0];
          var10 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "special_tiles_ones", param1);
          ChangeCreatureStatOrHealthEffect.field_i = new IndexedSprite[3];
          dupTemp$0 = var10[6];
          HuffmanCodec.field_b = dupTemp$0;
          LabeledWidgetContainer.field_K = dupTemp$0;
          MenuAndFriendRemovalState.field_a = var10[4];
          HuffmanCodec.field_a = var10[15];
          ProxyAuthenticationRequiredException.field_a = var10[3];
          CreatureFoodSlotEntry.field_j = new IndexedSprite[]{var10[13], var10[14]};
          FoodDefinitionTableState.field_f = var10[5];
          ThreePieceButtonRenderer.field_u = var10[0];
          FridgeFoodListTile.field_vb = var10[1];
          ChangeCreatureStatOrHealthEffect.field_i[0] = var10[17];
          ChangeCreatureStatOrHealthEffect.field_i[2] = var10[19];
          ChangeCreatureStatOrHealthEffect.field_i[1] = var10[18];
          BagAndTileDropSprites.field_c = new IndexedSprite[]{var10[23], var10[24], var10[25]};
          LobbyEntryStyleAndIconState.field_b = new IndexedSprite[]{var10[26], var10[27], var10[28]};
          ReportAbuseLabelAndAssets.field_c = var10[29];
          FridgeFoodItem.field_i = var10[32];
          MusicPatch.field_g = new IndexedSprite[][]{new IndexedSprite[]{var10[34], var10[35]}, new IndexedSprite[]{var10[36], var10[37]}, new IndexedSprite[]{var10[38], var10[39]}};
          FreezerAssetLoader.field_l = var10[33];
          LoginLabelAndSoundState.field_a = var10[31];
          Object var2 = null;
          var11 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "special_tiles_twos", param1);
          ClientSurfaceAndLobbyLabels.field_f = var11[0];
          ConfirmedEmailAvailabilityValidator.field_h = var11[1];
          StripedProgressWidget.field_F = var11[2];
          StripedProgressWidget.field_F.flipVertically();
          DelegatingCanvas.field_c = var11[3];
          QuickChatMenu.field_wb = var11[5];
          BuffVendorAnimation.field_C = var11[4];
          KaleidoscopeOperator.field_k = new Sprite(256, 256);
          KaleidoscopeOperator.field_k.bindAsRenderTarget();
          var11[6].draw(0, 0);
          var11[7].draw(128, 0);
          ProgressDialog.field_U.setAsRasterTarget((byte) 119);
          CreatureDetailsPanel.field_g = var11[8];
          LobbyOptionAndEffectSprites.field_b = new IndexedSprite[5];
          LobbyOptionAndEffectSprites.field_b[4] = var11[13];
          LobbyOptionAndEffectSprites.field_b[1] = var11[10];
          LobbyOptionAndEffectSprites.field_b[2] = var11[11];
          LobbyOptionAndEffectSprites.field_b[3] = var11[12];
          LobbyOptionAndEffectSprites.field_b[0] = var11[9];
          FoodListSelectionState.field_b = new IndexedSprite[3];
          FoodListSelectionState.field_b[2] = var11[16];
          FoodListSelectionState.field_b[1] = var11[15];
          FoodListSelectionState.field_b[0] = var11[14];
          Object var3 = null;
          TextLineMetrics.field_b = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "snowflakes");
          QuickChatParameterType.field_b = BagpipeSpecial.loadFirstIndexedSpriteByName(param1, -1, "basic", "cat_head");
          PacketBuffer.field_f = BagpipeSpecial.loadFirstIndexedSpriteByName(param1, -1, "basic", "cat_eyes");
          IterableDualLinkDeque.field_d = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "cat_paw", param1);
          FixedCapacityNodeCache.field_f = BagpipeSpecial.loadFirstIndexedSpriteByName(param1, -1, "basic", "cat_leg");
          var4 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "fish", param1);
          SauceOfFlameAnimation.field_v = new IndexedSprite[3][3];
          if (!param0) {
            field_u = (String) null;
          }
          for (var5_int = 0; var5_int < 3; var5_int++) {
            for (var6_int = 0; var6_int < 3; var6_int++) {
              SauceOfFlameAnimation.field_v[var5_int][var6_int] = var4[3 * var5_int + var6_int];
            }
          }
          EmailUpdateMessages.field_a = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "spinners");
          var12 = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "milk_jam", param1);
          var5 = var12;
          CreatureActionPanelState.field_l = new IndexedSprite[7];
          for (var6_intLifetime1 = 0; var6_intLifetime1 < 7; var6_intLifetime1++) {
            CreatureActionPanelState.field_l[var6_intLifetime1] = var12[var6_intLifetime1];
          }
          DebouncedFieldValidator.field_b = new IndexedSprite[7];
          for (var6_intLifetime2 = 0; var6_intLifetime2 < 7; var6_intLifetime2++) {
            DebouncedFieldValidator.field_b[var6_intLifetime2] = var5[7 + var6_intLifetime2];
          }
          FoodCategoryAndSoundBarAssets.field_a = CubicBezierCurve.loadRgbSpriteFramesByName("basic", "box_shadows", param1, -42);
          var5Lifetime1 = null;
          BoxShadowSpriteState.field_a = new Sprite[FoodCategoryAndSoundBarAssets.field_a.length];
          for (var6_intLifetime3 = 0; var6_intLifetime3 < FoodCategoryAndSoundBarAssets.field_a.length; var6_intLifetime3++) {
            BoxShadowSpriteState.field_a[var6_intLifetime3] = FoodCategoryAndSoundBarAssets.field_a[var6_intLifetime3].copyFlippedHorizontal();
          }
          GrayscaleOperator.field_k = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "win_takenhold", param1);
          DisableMoveSlotEffect.field_j = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "win_ctf", param1);
          IncomingAnimation.field_v = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "fly_small", param1);
          MatchingFieldValidator.field_k = new IndexedSprite[2];
          for (var6_intLifetime4 = 0; var6_intLifetime4 < IncomingAnimation.field_v.length; var6_intLifetime4++) {
            MatchingFieldValidator.field_k[var6_intLifetime4] = IncomingAnimation.field_v[var6_intLifetime4].copyFlippedHorizontal();
          }
          SleepAnimation.field_y = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "maggot_small", param1);
          PlayerContextMenu.field_h = new IndexedSprite[SleepAnimation.field_y.length];
          for (var6_intLifetime5 = 0; var6_intLifetime5 < SleepAnimation.field_y.length; var6_intLifetime5++) {
            PlayerContextMenu.field_h[var6_intLifetime5] = SleepAnimation.field_y[var6_intLifetime5].copyFlippedHorizontal();
          }
          SetFriendlyEffect.field_k = FullHealEvent.loadFirstColorSpriteByName("target", param1, "basic", (byte) -124);
          FontColorPalette.field_b = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "select_drop");
          BacteriumFoodContactAnimation.field_j = new Sprite[FontColorPalette.field_b.length];
          for (var6_intLifetime6 = 0; FontColorPalette.field_b.length > var6_intLifetime6; var6_intLifetime6++) {
            BacteriumFoodContactAnimation.field_j[var6_intLifetime6] = (Sprite) ((Object) ((ArgbSprite) (FontColorPalette.field_b[var6_intLifetime6])).copyArgb());
            BacteriumFoodContactAnimation.field_j[var6_intLifetime6].flipHorizontal();
            GasCloudEvent.trimTransparentSpriteBorders((byte) -92, BacteriumFoodContactAnimation.field_j[var6_intLifetime6]);
          }
          OrbitingCreatureHighlight.field_g = FullHealEvent.loadFirstColorSpriteByName("hp_meter", param1, "basic", (byte) -11);
          FridgeRoutePlanner.field_k = FullHealEvent.loadFirstColorSpriteByName("status_frame", param1, "basic", (byte) 64);
          ShieldAnimation.field_v = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param1, -64, "char_select_bg");
          StickyAnimation.field_x = FullHealEvent.loadFirstColorSpriteByName("selected_dot", param1, "basic", (byte) 110);
          SnowAnimation.field_y = FullHealEvent.loadFirstColorSpriteByName("creatureviewer_button", param1, "basic", (byte) 103);
          HomingMissileEvent.field_s = FullHealEvent.loadFirstColorSpriteByName("stamina", param1, "basic", (byte) 66);
          GzipDecompressor.field_b = FullHealEvent.loadFirstColorSpriteByName("speed", param1, "basic", (byte) 81);
          FisticuffsModeAssets.field_a = FullHealEvent.loadFirstColorSpriteByName("fisticuffs", param1, "basic", (byte) 67);
          DualLinkDeque.field_b = FullHealEvent.loadFirstColorSpriteByName("flingstuff", param1, "basic", (byte) 69);
          OneAnimation.field_E = FullHealEvent.loadFirstColorSpriteByName("action_bg", param1, "basic", (byte) 117);
          LoginPanel.field_C = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param1, 76, "move_phase");
          PetAttackAnimation.field_y = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param1, 103, "action_phase");
          InvincibleEvent.field_r = BoardMessagePanel.loadFirstRgbSpriteByName("basic", param1, -85, "suddendeath");
          BoardTileShadowSprites.field_a = RageSpecial.loadIndexedSpriteFramesByName(29611, "basic", "tiles_shadows", param1);
          CurryArenaTheme.field_g = FullHealEvent.loadFirstColorSpriteByName("skull", param1, "basic", (byte) 117);
          GameStartedAndIgnoreListState.field_d = new Sprite[9];
          var6 = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "arena_objects_1");
          var7 = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "arena_objects_2");
          var8 = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "arena_objects_3");
          GameStartedAndIgnoreListState.field_d[0] = (Sprite) ((Object) ((ArgbSprite) (var6[0])).copyArgb());
          GameStartedAndIgnoreListState.field_d[1] = (Sprite) ((Object) ((ArgbSprite) (var6[1])).copyArgb());
          GameStartedAndIgnoreListState.field_d[2] = (Sprite) ((Object) ((ArgbSprite) (var6[2])).copyArgb());
          GameStartedAndIgnoreListState.field_d[3] = (Sprite) ((Object) ((ArgbSprite) (var6[3])).copyArgb());
          GameStartedAndIgnoreListState.field_d[4] = (Sprite) ((Object) ((ArgbSprite) (var6[4])).copyArgb());
          GameStartedAndIgnoreListState.field_d[5] = (Sprite) ((Object) ((ArgbSprite) (var6[5])).copyArgb());
          GameStartedAndIgnoreListState.field_d[6] = (Sprite) ((Object) ((ArgbSprite) (var7[0])).copyArgb());
          GameStartedAndIgnoreListState.field_d[7] = (Sprite) ((Object) ((ArgbSprite) (var7[1])).copyArgb());
          GameStartedAndIgnoreListState.field_d[8] = (Sprite) ((Object) ((ArgbSprite) (var8[0])).copyArgb());
          RisingBeamAnimation.field_f = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "combat_dummy");
          CartoonExplosionSprites.field_d = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "toonsplosion");
          QuarterWaveTrigTable.field_f = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "v_particles");
          LoginCredentials.field_a = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "p_particles");
          TutorialLesson.field_b = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "goo_particles");
          NormalMapOperator.field_l = ArenaTileAndRatedAccessState.loadColorSpriteFramesByName(param1, -8845, "basic", "heal_particles");
          MusicPatchEnvelope.field_m = FullHealEvent.loadFirstColorSpriteByName("swipe", param1, "basic", (byte) 78);
          OneSpecial.field_r = (Sprite) ((Object) ((ArgbSprite) (MusicPatchEnvelope.field_m)).copyArgb());
          OneSpecial.field_r.flipHorizontal();
          FullHealEvent.loadFirstColorSpriteByName("hit_star", param1, "basic", (byte) -23);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hba.G(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        try {
          super.writeEventData((byte) -38, param1);
          if (!this.field_n) {
            param1.writeByte(this.field_t ? 128 : 0, 0);
          }
          if (param0 >= -12) {
            field_x = (FirstDecodedSpriteFactory) null;
          }
          param1.writeByte(this.field_w, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "hba.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_x = null;
        field_u = null;
        field_v = null;
        if (param0 != 92) {
          TargetedAttackEvent.clearStaticReferences((byte) -83);
        }
    }

    final static void fillRasterSpan(int param0, int param1, int[] param2, int param3, int param4) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = BachelorFridge.field_y;
        try {
          param1--;
          param4--;
          var5_int = param4 - param3;
          while (param1 < var5_int) {
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
            param1++;
            param2[param1] = param0;
          }
          while (param1 < param4) {
            param1++;
            param2[param1] = param0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("hba.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        AnimationNode stackIn_2_0 = null;
        TargetedAttackAnimation stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 == 5) {
            stackIn_4_0 = new TargetedAttackAnimation(param1, this);
            return (AnimationNode) ((Object) stackIn_4_0);
          }
          stackIn_2_0 = (AnimationNode) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hba.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(')').toString());
        }
    }

    final static EventEffect decodeMoveCreatureToTileEffect(int param0, PacketBuffer param1) {
        CreatureRef var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        MoveCreatureEffect stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = CreatureReferenceAndRemovalState.readPackedCreatureReference(param1, (byte) 119);
          var3 = param1.readUnsignedByte(16711935);
          var4 = param1.readUnsignedByte(16711935);
          var5 = 75 % ((63 - param0) / 58);
          stackIn_1_0 = new MoveCreatureEffect(var2, var3, var4);
          return (EventEffect) ((Object) stackIn_1_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_4_0 = var2_ref;
          stackIn_4_1 = new StringBuilder().append("hba.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(')').toString());
        }
    }

    final static void initializeMoveTypeNameIndex(int param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = BachelorFridge.field_y;
        try {
          PizzaArenaTheme.field_i = new IntrusiveNodeHashTable(4);
          for (var1_int = 0; CreaturePoseAnimation.field_k.length > var1_int; var1_int++) {
            PizzaArenaTheme.field_i.put((long)CreaturePoseAnimation.field_k[var1_int].toLowerCase().hashCode(), (byte) 69, new IntegerValueNode(var1_int));
          }
          if (param0 != 7) {
            field_v = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "hba.B(" + param0 + ')');
        }
    }

    static {
        field_x = new FirstDecodedSpriteFactory();
        field_v = "Add <%0> to ignore list";
        field_u = "No options available";
    }
}
