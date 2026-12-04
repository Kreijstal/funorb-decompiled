/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartFloodEffect extends EventEffect {
    public StartFloodEffect() {
    }

    final void write(PacketBuffer param0, byte param1) {
        try {
          super.write(param0, (byte) -57);
          int var3_int = -49 % ((34 - param1) / 58);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tfa.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static boolean hasUniformCharacters(int param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        int var5 = 0;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = BachelorFridge.field_y;
        try {
          var2_int = param1.charAt(0);
          for (var3 = 1; var3 < param1.length(); var3++) {
            if (~var2_int != ~param1.charAt(var3)) {
              return false;
            }
          }
          var4 = -97 % ((param0 + 55) / 36);
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_12_0 = var2;
          stackIn_12_1 = new StringBuilder().append("tfa.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void openMenuOverlayPage(int param0, int param1, boolean param2) {
        int stackIn_53_0 = 0;
        int stackIn_56_0 = 0;
        String[] stackIn_63_0 = null;
        int stackIn_63_1 = 0;
        String stackIn_64_2 = null;
        String[] stackIn_69_0 = null;
        int stackIn_69_1 = 0;
        String stackIn_70_2 = null;
        boolean stackIn_91_0 = false;
        int stackIn_116_0 = 0;
        int stackIn_117_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = BachelorFridge.field_y;
        try {
          BoardChangeAnimation.field_j = param0;
          if (param1 != 1) {
            return;
          }
          LobbyConnectionMessages.field_n = true;
          if (BoardChangeAnimation.field_j == 0) {
            var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, ChatInputPrompt.field_wb, CreaturePoseAnimation.field_o, -125);
            var4 = var3_int + 3;
            LobbyConnectionMessages.field_l = new int[var4];
            SingleButtonNoticeDialog.field_h = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              LobbyConnectionMessages.field_l[var5] = -1;
            }
            FridgePlayerProfile.field_l = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              SingleButtonNoticeDialog.field_h[var5] = LobbyInvitationMessages.field_a[var5];
            }
            SingleButtonNoticeDialog.field_h[-3 + var4] = "";
            SingleButtonNoticeDialog.field_h[-2 + var4] = IsaacRandom.field_h;
            LobbyConnectionMessages.field_l[var4 - 2] = 0;
            FridgePlayerProfile.field_l[0] = 4;
            SingleButtonNoticeDialog.field_h[-1 + var4] = EmailUpdateMessages.field_d;
            LobbyConnectionMessages.field_l[-1 + var4] = 1;
            FridgePlayerProfile.field_l[1] = 5;
          } else if (BoardChangeAnimation.field_j == 1) {
            var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, ChatInputPrompt.field_wb, CreaturePoseAnimation.field_o, 125);
            var4 = var3_int + 2;
            LobbyConnectionMessages.field_l = new int[var4];
            SingleButtonNoticeDialog.field_h = new String[var4];
            for (var5 = 0; var5 < var4; var5++) {
              LobbyConnectionMessages.field_l[var5] = -1;
            }
            FridgePlayerProfile.field_l = new int[1];
            for (var5 = 0; var5 < var3_int; var5++) {
              SingleButtonNoticeDialog.field_h[var5] = LobbyInvitationMessages.field_a[var5];
            }
            SingleButtonNoticeDialog.field_h[-2 + var4] = "";
            SingleButtonNoticeDialog.field_h[-1 + var4] = EmailUpdateMessages.field_d;
            LobbyConnectionMessages.field_l[-1 + var4] = 0;
            FridgePlayerProfile.field_l[0] = 5;
          } else if (2 != BoardChangeAnimation.field_j) {
            if (BoardChangeAnimation.field_j == 3) {
              if (!DiveBomberEvent.field_r.privilegedTasksEnabled) {
                var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, LineNoiseOperator.field_l, CreaturePoseAnimation.field_o, -10);
              } else {
                var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, EliminatePlayerChange.field_o, CreaturePoseAnimation.field_o, -5);
              }
              var4 = var3_int + 2;
              LobbyConnectionMessages.field_l = new int[var4];
              SingleButtonNoticeDialog.field_h = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                LobbyConnectionMessages.field_l[var5] = -1;
              }
              FridgePlayerProfile.field_l = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                SingleButtonNoticeDialog.field_h[var5] = LobbyInvitationMessages.field_a[var5];
              }
              SingleButtonNoticeDialog.field_h[var4 - 2] = "";
              SingleButtonNoticeDialog.field_h[-1 + var4] = EmailUpdateMessages.field_d;
              LobbyConnectionMessages.field_l[var4 - 1] = 0;
              FridgePlayerProfile.field_l[0] = 5;
            } else if (BoardChangeAnimation.field_j == 4) {
              var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, PlaceCreatureEffect.field_k, CreaturePoseAnimation.field_o, 2);
              var4 = var3_int + 2;
              SingleButtonNoticeDialog.field_h = new String[var4];
              LobbyConnectionMessages.field_l = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                LobbyConnectionMessages.field_l[var5] = -1;
              }
              FridgePlayerProfile.field_l = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                SingleButtonNoticeDialog.field_h[var5] = LobbyInvitationMessages.field_a[var5];
              }
              SingleButtonNoticeDialog.field_h[var4 - 2] = "";
              SingleButtonNoticeDialog.field_h[-1 + var4] = EmailUpdateMessages.field_d;
              LobbyConnectionMessages.field_l[-1 + var4] = 0;
              FridgePlayerProfile.field_l[0] = 5;
            } else {
              if (BoardChangeAnimation.field_j != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, BoxBlurOperator.field_l, CreaturePoseAnimation.field_o, -126);
              var4 = var3_int + 3;
              LobbyConnectionMessages.field_l = new int[var4];
              SingleButtonNoticeDialog.field_h = new String[var4];
              for (var5 = 0; var5 < var4; var5++) {
                LobbyConnectionMessages.field_l[var5] = -1;
              }
              FridgePlayerProfile.field_l = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                SingleButtonNoticeDialog.field_h[var5] = LobbyInvitationMessages.field_a[var5];
              }
              SingleButtonNoticeDialog.field_h[var4 - 3] = "";
              SingleButtonNoticeDialog.field_h[var4 - 2] = DiveBomberSpecial.field_p;
              LobbyConnectionMessages.field_l[-2 + var4] = 0;
              FridgePlayerProfile.field_l[0] = 3;
              SingleButtonNoticeDialog.field_h[-1 + var4] = EmailUpdateMessages.field_d;
              LobbyConnectionMessages.field_l[-1 + var4] = 1;
              FridgePlayerProfile.field_l[1] = 5;
            }
          } else {
            var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{"<br><%0><br>"}, TextLayout.field_b), CreaturePoseAnimation.field_o, param1 ^ 126);
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(LobbyInvitationMessages.field_a[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            GasCloudSpecial.field_p = new String[var4];
            ArrayOperations.copy(LobbyInvitationMessages.field_a, 0, GasCloudSpecial.field_p, 0, var4);
            LoginPacketKind.field_a = new String[var3_int - var4 - 1];
            ArrayOperations.copy(LobbyInvitationMessages.field_a, var4 + 1, LoginPacketKind.field_a, 0, var3_int - var4 - 1);
            var3_int = DirectionalCreatureParticleSweep.wrapOverlayText(LobbyInvitationMessages.field_a, FullHealEvent.field_s, FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{"<br><%0><br>"}, BattleResultsTutorialLesson.field_l), CreaturePoseAnimation.field_o, -54);
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(LobbyInvitationMessages.field_a[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            SmallFoodCategoryIcons.field_a = new String[var4];
            ArrayOperations.copy(LobbyInvitationMessages.field_a, 0, SmallFoodCategoryIcons.field_a, 0, var4);
            SectorCacheStore.field_b = new String[-1 - var4 + var3_int];
            ArrayOperations.copy(LobbyInvitationMessages.field_a, 1 + var4, SectorCacheStore.field_b, 0, -1 + var3_int - var4);
            if (GasCloudSpecial.field_p.length >= SmallFoodCategoryIcons.field_a.length) {
              stackIn_53_0 = GasCloudSpecial.field_p.length;
            } else {
              stackIn_53_0 = SmallFoodCategoryIcons.field_a.length;
            }
            var5 = stackIn_53_0;
            if (LoginPacketKind.field_a.length >= SectorCacheStore.field_b.length) {
              stackIn_56_0 = LoginPacketKind.field_a.length;
            } else {
              stackIn_56_0 = SectorCacheStore.field_b.length;
            }
            var6 = stackIn_56_0;
            var7 = var6 + 7 + var5;
            SingleButtonNoticeDialog.field_h = new String[var7];
            LobbyConnectionMessages.field_l = new int[var7];
            for (var8 = 0; var8 < var7; var8++) {
              LobbyConnectionMessages.field_l[var8] = -1;
            }
            SingleButtonNoticeDialog.field_h[0] = AirstrikeEvent.field_s;
            LobbyConnectionMessages.field_l[1] = 0;
            SingleButtonNoticeDialog.field_h[1] = StampedeSpecial.field_r;
            FridgePlayerProfile.field_l = new int[2];
            SingleButtonNoticeDialog.field_h[2] = BattleUpdate.field_g;
            FridgePlayerProfile.field_l[0] = 5;
            SingleButtonNoticeDialog.field_h[5] = "";
            LobbyConnectionMessages.field_l[3] = 1;
            SingleButtonNoticeDialog.field_h[4] = GameAppletShell.field_e;
            FridgePlayerProfile.field_l[1] = 2;
            SingleButtonNoticeDialog.field_h[3] = LoginIdentifierType.field_b;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_63_0 = SingleButtonNoticeDialog.field_h;
              stackIn_63_1 = var8Lifetime2 + 6;
              if (-var5 + var8Lifetime2 + SmallFoodCategoryIcons.field_a.length >= 0) {
                stackIn_64_2 = SmallFoodCategoryIcons.field_a[SmallFoodCategoryIcons.field_a.length + (var8Lifetime2 - var5)];
              } else {
                stackIn_64_2 = "";
              }
              stackIn_63_0[stackIn_63_1] = stackIn_64_2;
            }
            SingleButtonNoticeDialog.field_h[6 + var5] = null;
            LobbyConnectionMessages.field_l[6 + var5] = -2;
            for (var8Lifetime3 = 0; var8Lifetime3 < var6; var8Lifetime3++) {
              stackIn_69_0 = SingleButtonNoticeDialog.field_h;
              stackIn_69_1 = var8Lifetime3 + 7 + var5;
              if (SectorCacheStore.field_b.length > var8Lifetime3) {
                stackIn_70_2 = SectorCacheStore.field_b[var8Lifetime3];
              } else {
                stackIn_70_2 = "";
              }
              stackIn_69_0[stackIn_69_1] = stackIn_70_2;
            }
            LoginPanel.field_P = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          }
          ShoppingBagTutorialLesson.field_o.field_e = FridgePlayerProfile.field_l.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; SingleButtonNoticeDialog.field_h.length > var4Lifetime1; var4Lifetime1++) {
            stackIn_91_0 = !(LobbyConnectionMessages.field_l[var4Lifetime1] < 0);
            var5Lifetime1 = FreezerPadlockSprite.measureMenuTextWidth(stackIn_91_0, -54, SingleButtonNoticeDialog.field_h[var4Lifetime1]);
            if (var5Lifetime1 > var3_intLifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (BoardChangeAnimation.field_j == 2) {
            var10 = GasCloudSpecial.field_p;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var5Lifetime2 < var10.length; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = FreezerPadlockSprite.measureMenuTextWidth(false, -46, var11);
              if (var3_intLifetime1 < var7Lifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = LoginPacketKind.field_a;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = FreezerPadlockSprite.measureMenuTextWidth(false, -120, var12);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          RaiseSpecial.field_p = CreatureBounceAnimation.field_k - (var3_intLifetime1 >> 1);
          EdgeDetectOperator.field_l = (PasswordEmailWarningState.field_d + BagAndTileDropSprites.field_d << 1) * ShoppingBagTutorialLesson.field_o.field_e;
          TextureCubicCurve.field_i = var3_intLifetime1 + CreatureBounceAnimation.field_k - (var3_intLifetime1 >> 1);
          for (var4Lifetime2 = 0; SingleButtonNoticeDialog.field_h.length > var4Lifetime2; var4Lifetime2++) {
            stackIn_116_0 = EdgeDetectOperator.field_l;
            if (LobbyConnectionMessages.field_l[var4Lifetime2] < 0) {
              stackIn_117_1 = FlyAnimation.field_z;
            } else {
              stackIn_117_1 = DialogMessagePane.field_D;
            }
            EdgeDetectOperator.field_l = stackIn_116_0 + stackIn_117_1;
          }
          HailSpecial.field_s = BoundedRandomAccessFile.field_c - (EdgeDetectOperator.field_l >> 1);
          PassiveMoveDefinition.field_m = new int[SingleButtonNoticeDialog.field_h.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = HailSpecial.field_s;
          while (SingleButtonNoticeDialog.field_h.length > var4Lifetime3) {
            var6Lifetime1 = LobbyConnectionMessages.field_l[var4Lifetime3];
            if (0 > var6Lifetime1) {
              var5Lifetime3 = var5Lifetime3 + FlyAnimation.field_z;
            } else {
              var7Lifetime2 = FreezerPadlockSprite.measureMenuTextWidth(true, -84, SingleButtonNoticeDialog.field_h[var4Lifetime3]);
              var5Lifetime3 = var5Lifetime3 + BagAndTileDropSprites.field_d;
              var8Lifetime1 = CreatureBounceAnimation.field_k - (var7Lifetime2 >> 1);
              PassiveMoveDefinition.field_m[var4Lifetime3] = new int[4];
              PassiveMoveDefinition.field_m[var4Lifetime3][0] = -CreatureSpriteParticleEmitter.field_k + var8Lifetime1;
              PassiveMoveDefinition.field_m[var4Lifetime3][1] = var5Lifetime3;
              PassiveMoveDefinition.field_m[var4Lifetime3][2] = var7Lifetime2 + (CreatureSpriteParticleEmitter.field_k << 1);
              PassiveMoveDefinition.field_m[var4Lifetime3][3] = (PasswordEmailWarningState.field_d << 1) + DialogMessagePane.field_D;
              var5Lifetime3 = var5Lifetime3 + (DialogMessagePane.field_D + BagAndTileDropSprites.field_d + (PasswordEmailWarningState.field_d << 1));
            }
            var4Lifetime3++;
          }
          if (2 == BoardChangeAnimation.field_j) {
            ShoppingBagTutorialLesson.field_o.initializeMenuSelection(param2, 46, -1, -1);
          } else {
            ShoppingBagTutorialLesson.field_o.initializeMenuSelection(param2, 90, SetFriendlyEffect.findMenuOptionAtPoint(CreatureProfileDialog.field_p, PointerYAndBoardTileState.field_m, param1 ^ -128), 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var3), "tfa.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void apply(BattleCreature param0, BattleState param1, int param2) {
        try {
          param1.field_l = true;
          if (param2 != 12) {
            String var5 = (String) null;
            StartFloodEffect.hasUniformCharacters(-11, (String) null);
          }
          param1.field_F = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "tfa.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
    }
}
