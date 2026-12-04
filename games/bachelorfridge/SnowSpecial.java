/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SnowSpecial extends SpecialOrder {
    SnowSpecial(int param0, BattleCreature param1, int param2, int param3) {
        super(param0, param1);
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.field_n = param3;
          this.field_k = param2;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("rd.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static int[] readFoodInventoryCounts(boolean param0, PacketBuffer param1) {
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[] stackIn_3_0 = null;
        int[] stackIn_10_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = BachelorFridge.field_y;
        try {
          var2 = new int[50];
          var3 = param1.readUnsignedByte(16711935);
          var4 = 0;
          if (!param0) {
            stackIn_3_0 = (int[]) null;
            return stackIn_3_0;
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var3 <= var4))) {
            stackIn_10_0 = var2;
            if (var5 == 0) {
              stackIn_10_0[param1.readUnsignedByte(16711935)] = param1.readUnsignedByte(16711935);
              var4++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_10_0 = var2;
          }
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_14_0 = var2_ref;
          stackIn_14_1 = new StringBuilder().append("rd.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        SnowEvent var4 = null;
        SnowEvent stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.creature.resolveCreature(param1 + 63, param0);
          var4 = new SnowEvent(this.moveId, new CreatureRef(var3));
          var4.field_r = this.field_k;
          var4.field_s = this.field_n;
          var4.effects.addLast(new SnowEffect(), true);
          if (param1 != 3) {
            SnowSpecial.readFriendListUpdate((byte) 77);
          }
          stackIn_4_0 = var4;
          return (CreatureEvent) ((Object) stackIn_4_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("rd.A(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void readFriendListUpdate(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_11_0 = 0;
        boolean stackIn_50_0 = false;
        int stackIn_60_0 = 0;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_49_0;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3_int = 0;
        Object var3 = null;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        SocialContactListRow var6 = null;
        String var7 = null;
        SocialContactListRow var7_ref = null;
        String var8 = null;
        int var9 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        String var5Lifetime1;
        SocialContactListRow var6Lifetime1;
        var9 = BachelorFridge.field_y;
        try {
          var1 = BrickPatternOperator.field_m;
          var2 = var1.readUnsignedByte(param0 + 16712046);
          if (var2 == 0) {
            if (HomingMissileSpecial.field_s == null) {
              HomingMissileSpecial.field_s = new DualLinkNodeHashTable(128);
              ArenaIntroductionTutorialLesson.field_l = 0;
            }
            stackIn_11_0 = (var1.readUnsignedByte(param0 + 16712046) != 1) ? 0 : 1;
            var3_int = stackIn_11_0;
            var4_ref_String = var1.readString(83);
            if (var3_int != 0) {
              var5 = var1.readString(43);
            }
            if (var3_int == 0 ||
              var9 != 0) {
              var5 = var4_ref_String;
            }
            var6 = MembershipBenefitsAssets.findIgnoredPlayerByName(var4_ref_String, -118);
            var7 = var1.readString(param0 + 157);
            var8 = HomingMissileSpecial.normalizePlayerName(0, (CharSequence) ((Object) var4_ref_String));
            if (var8 == null) {
              var8 = var4_ref_String;
            }
            if (null == var6) {
              var6 = MembershipBenefitsAssets.findIgnoredPlayerByName(var7, -124);
              if (null != var6) {
                HomingMissileSpecial.field_s.put(var6, 91, (long)var8.hashCode());
              }
            }
            if (null == var6) {
              var6 = new SocialContactListRow();
              HomingMissileSpecial.field_s.put(var6, 91, (long)var8.hashCode());
              fieldTemp$0 = ArenaIntroductionTutorialLesson.field_l;
              ArenaIntroductionTutorialLesson.field_l = ArenaIntroductionTutorialLesson.field_l + 1;
              var6.field_wb = fieldTemp$0;
              HazmatAnimation.field_v.addLast(var6, true);
            }
            var6.field_xb = var4_ref_String;
            var6.field_Cb = var5;
            var6.field_Ab = var7;
            return;
          }
          if (1 != var2) {
            if (var2 == 2) {
              if (PasswordEmailWarningState.field_c == 1) {
                PasswordEmailWarningState.field_c = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (PasswordEmailWarningState.field_c == 2) {
                PasswordEmailWarningState.field_c = 1;
              }
              return;
            }
            if (var2 != 4) {
              SpiltMilkEvent.reportClientError(1, "F1: " + CreatureFeedingTutorialLesson.formatIncomingPacketDiagnostics((byte) -89), (Throwable) null);
              GameStartedAndIgnoreListState.closeAccountTransport((byte) -122);
              return;
            }
            PasswordEmailWarningState.field_c = 1;
            var3 = var1.readString(52);
            StandardContentDialog.field_gb = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(param0 ^ -16711826);
            FullscreenStatusDialog.unpackChatFilterSettings(param0 ^ -109, var4);
            return;
          }
          if (EquipmentRequirementAndFriendIndexState.field_m == null) {
            EquipmentRequirementAndFriendIndexState.field_m = new DualLinkNodeHashTable(128);
            SuperSpeedAnimation.field_v = 0;
          }
          var3Lifetime1 = var1.readString(79);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(param0 ^ -40);
          var5Lifetime1 = var1.readString(-94);
          var6Lifetime1 = DisableAnimation.findFriendByName(-51, var4_ref_StringLifetime1);
          if (var6Lifetime1 == null) {
            var6Lifetime1 = DisableAnimation.findFriendByName(-102, var5Lifetime1);
            if (var6Lifetime1 != null) {
              EquipmentRequirementAndFriendIndexState.field_m.put(var6Lifetime1, 91, (long)HomingMissileSpecial.normalizePlayerName(0, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode());
            }
          }
          if (var6Lifetime1 == null) {
            var6Lifetime1 = new SocialContactListRow();
            EquipmentRequirementAndFriendIndexState.field_m.put(var6Lifetime1, param0 ^ -54, (long)HomingMissileSpecial.normalizePlayerName(0, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode());
            fieldTemp$1 = SuperSpeedAnimation.field_v;
            SuperSpeedAnimation.field_v = SuperSpeedAnimation.field_v + 1;
            var6Lifetime1.field_wb = fieldTemp$1;
            FridgeStainPlacement.field_j.addLast(var6Lifetime1, true);
          }
          if (null != var3Lifetime1) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6Lifetime1.field_vb = (String) (var3Lifetime1);
          var6Lifetime1.field_Ab = var5Lifetime1;
          var6Lifetime1.field_xb = var4_ref_StringLifetime1;
          var6Lifetime1.unlink(false);
          var7_ref = (SocialContactListRow) (FridgeStainPlacement.field_j.beginForward((byte) 90));
          scanLoop1: while (true) {
            if (var7_ref != null) {
              stackOut_49_0 = DropTargetWidgetContainer.contactSortsAfter(param0 ^ -29797, var7_ref, var6Lifetime1);
              stackIn_60_0 = stackOut_49_0 ? 1 : 0;
              stackIn_50_0 = stackOut_49_0;
              if (var9 != 0) {
                break scanLoop1;
              }
              if (stackIn_50_0) {
                var7_ref = (SocialContactListRow) (FridgeStainPlacement.field_j.nextForward(0));
                continue;
              }
            }
            if (var7_ref == null) {
              FridgeStainPlacement.field_j.addLast(var6Lifetime1, true);
              if (var9 == 0) {
                return;
              }
            }
            stackIn_60_0 = -74;
            break;
          }
          RageAnimation.insertAdjacentNodeWithIntGuard(stackIn_60_0, var7_ref, var6Lifetime1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "rd.C(" + param0 + ')');
        }
    }

    static {
    }
}
