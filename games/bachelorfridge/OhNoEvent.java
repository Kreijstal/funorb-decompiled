/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OhNoEvent extends SpecialEvent {
    int field_r;
    int field_q;
    static int field_s;

    OhNoEvent(int param0, CreatureRef param1) {
        super(param0, param1);
    }

    final int[][] getEmptyOhNoAreaPattern(byte param0) {
        if (param0 != 2) {
          OhNoEvent.clearBattleDialogResources(-82);
          return (int[][]) null;
        }
        return (int[][]) null;
    }

    final static void clearBattleDialogResources(int param0) {
        CreatureFoodSlotEntry.field_j = null;
        ConfirmedEmailAvailabilityValidator.field_h = null;
        TextLineMetrics.field_b = null;
        SetFriendlyEffect.field_k = null;
        FoodCategoryAndSoundBarAssets.field_a = null;
        QuickChatParameterType.field_b = null;
        GrayscaleOperator.field_k = null;
        LabeledWidgetContainer.field_K = null;
        LoginCredentials.field_a = null;
        SnowAnimation.field_y = null;
        RageSpecial.field_p = null;
        FridgeFoodListTile.field_vb = null;
        LobbyEntryStyleAndIconState.field_b = null;
        ClientSurfaceAndLobbyLabels.field_f = null;
        LobbyOptionAndEffectSprites.field_b = null;
        AccountRequestField.field_b = null;
        DreamsEvent.field_r = null;
        HuffmanCodec.field_a = null;
        AlphaWidgetContainer.field_D = null;
        FoodListSelectionState.field_b = null;
        DefaultWidgetRenderer.field_h = null;
        BuffVendorAnimation.field_C = null;
        PlayerContextMenu.field_h = null;
        CreatureFeedingTutorialLesson.field_l = null;
        PacketBuffer.field_f = null;
        BattleState.field_I = null;
        LoginLabelAndSoundState.field_a = null;
        if (null != ActiveBattleScreenState.field_c) {
          ActiveBattleScreenState.field_c.field_s.field_k = null;
        }
        ReportRulesAndMenuArtworkState.field_m = null;
        TutorialLesson.field_b = null;
        MatchingFieldValidator.field_k = null;
        ShieldAnimation.field_v = null;
        TextureEllipse.field_j = null;
        ResizableModalDialog.field_M = null;
        AppletPopupFrameState.field_m = (Sprite[][]) null;
        FontColorPalette.field_b = null;
        StickyAnimation.field_x = null;
        WidgetStyle.field_w = null;
        IncomingAnimation.field_v = null;
        MusicPatchEnvelope.field_m = null;
        GasCloudEvent.field_q = null;
        KaleidoscopeOperator.field_k = null;
        FridgeRoutePlanner.field_k = null;
        FridgeViewProgressState.field_b = null;
        MenuAndFriendRemovalState.field_a = null;
        StripedProgressWidget.field_F = null;
        OrbitingCreatureHighlight.field_g = null;
        QuickChatMenu.field_wb = null;
        ProxyAuthenticationRequiredException.field_a = null;
        DebouncedFieldValidator.field_b = null;
        NormalMapOperator.field_l = null;
        CreatureDetailsPanel.field_g = null;
        BagAndTileDropSprites.field_c = null;
        ThreePieceButtonRenderer.field_u = null;
        MusicPatch.field_g = (IndexedSprite[][]) null;
        DisableMoveSlotEffect.field_j = null;
        ChangeCreatureStatOrHealthEffect.field_i = null;
        FridgeFoodItem.field_i = null;
        FixedCapacityNodeCache.field_f = null;
        BoxShadowSpriteState.field_a = null;
        SauceOfFlameAnimation.field_v = (IndexedSprite[][]) null;
        QuarterWaveTrigTable.field_f = null;
        MiniCreatureStatsPanel.field_h = null;
        IterableDualLinkDeque.field_d = null;
        SleepAnimation.field_y = null;
        RisingBeamAnimation.field_f = null;
        BoardTileShadowSprites.field_a = null;
        if (param0 == 34) {
          DelegatingCanvas.field_c = null;
          FreezerAssetLoader.field_l = null;
          CurryArenaTheme.field_g = null;
          CreatureActionPanelState.field_l = null;
          FoodDefinitionTableState.field_f = null;
          ReportAbuseLabelAndAssets.field_c = null;
          HuffmanCodec.field_b = null;
          Runtime.getRuntime().gc();
          return;
        }
        PacketBuffer var2 = (PacketBuffer) null;
        OhNoEvent.decodeClearTileFlagEffect((byte) 59, (PacketBuffer) null);
        DelegatingCanvas.field_c = null;
        FreezerAssetLoader.field_l = null;
        CurryArenaTheme.field_g = null;
        CreatureActionPanelState.field_l = null;
        FoodDefinitionTableState.field_f = null;
        ReportAbuseLabelAndAssets.field_c = null;
        HuffmanCodec.field_b = null;
        Runtime.getRuntime().gc();
    }

    final AnimationNode createAnimation(int param0, BattleScreen param1) {
        RuntimeException var3 = null;
        BattleState var4 = null;
        OhNoAnimation stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            var4 = (BattleState) null;
            this.applySpecialEvent((BattleState) null, 123);
          }
          stackIn_3_0 = new OhNoAnimation(param1, this);
          return (AnimationNode) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("iba.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static EventEffect decodeClearTileFlagEffect(byte param0, PacketBuffer param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        ClearTileFlagEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -101) {
            OhNoEvent.clearBattleDialogResources(107);
          }
          var2_int = param1.readUnsignedByte(16711935);
          var3 = param1.readUnsignedByte(16711935);
          stackIn_3_0 = new ClearTileFlagEffect(var2_int, var3);
          return (EventEffect) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("iba.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    OhNoEvent(PacketBuffer param0) {
        super(param0);
        int var2_int = 0;
        try {
          this.moveId = param0.readUnsignedShort((byte) 103);
          this.effects = new IntrusiveDeque();
          var2_int = param0.readUnsignedByte(16711935);
          while (true) {
            var2_int--;
            if (var2_int < 0) {
              break;
            }
            this.effects.addLast(TBomberAnimation.decodeBattleEffect((byte) 102, param0), true);
          }
          this.field_q = param0.readUnsignedByte(16711935);
          this.field_r = param0.readUnsignedByte(16711935);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iba.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final void applySpecialEvent(BattleState param0, int param1) {
        try {
          this.creature.resolveCreature(91, param0);
          param0.setTerrain((byte) -85, 34, this.field_q, this.field_r);
          int var3_int = -88 % ((param1 - 12) / 35);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iba.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void writeEventData(byte param0, PacketBuffer param1) {
        super.writeEventData((byte) -62, param1);
        param1.writeByte(this.field_q, 0);
        if (param0 >= -12) {
          return;
        }
        try {
          param1.writeByte(this.field_r, 0);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "iba.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
