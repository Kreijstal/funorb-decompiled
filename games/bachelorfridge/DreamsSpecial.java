/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DreamsSpecial extends SpecialOrder {
    static int field_p;
    static int field_q;

    final static void configureInterfaceTheme(InterfaceFrameSprites param0, BitmapFont param1, int param2, InterfaceFrameSprites param3, int param4, int param5, int param6, int param7, boolean param8, int param9, int param10, BitmapFont param11, InterfaceFrameSprites param12, int param13, int param14, int param15, int param16, int param17, int param18, int param19, int param20) {
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var21 = null;
        try {
          LobbyEntryStyleAndIconState.configureTooltipFontsAndLayout(param19, false, param11, param1);
          if (!param8) {
            field_p = -92;
          }
          StampedeSpecial.configureOverlayTextColors(param7, param10, 3, param9, param17);
          FoodBasketItemList.setTooltipAnchor(param15, param2, (byte) -115);
          ShieldAnimation.configureOverlayFrames(param0, param3, param18, param4, param13, (byte) 85);
          EmailLoginLabelState.configureMenuFrame((byte) -50, param5, param6, param12);
          MoveInfoPanel.setListEntryColors(param20, param16, param14, 116);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var21 = decompiledCaughtException;
          stackIn_6_0 = var21;
          stackIn_6_1 = new StringBuilder().append("tha.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param12 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param13).append(',').append(param14).append(',').append(param15).append(',').append(param16).append(',').append(param17).append(',').append(param18).append(',').append(param19).append(',').append(param20).append(')').toString());
        }
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        DreamsEvent var4 = null;
        DreamsEvent stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = this.creature.resolveCreature(31, param0);
          var4 = new DreamsEvent(this.moveId, new CreatureRef(var3));
          var4.effects.addLast(new DamageEffect(new CreatureRef(var3), false, 1, 0, 44), true);
          if (param1 != 3) {
            field_p = 12;
          }
          stackIn_3_0 = var4;
          return (CreatureEvent) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_6_0 = var3_ref;
          stackIn_6_1 = new StringBuilder().append("tha.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    DreamsSpecial(int param0, BattleCreature param1) {
        super(param0, param1);
    }

    final static String removeIgnoredPlayer(int param0, String param1, String param2, int param3) {
        RuntimeException var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        SocialContactListRow var7 = null;
        CharSequence var8 = null;
        String stackIn_3_0 = null;
        String stackIn_6_0 = null;
        String stackIn_10_0 = null;
        Object stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var8 = (CharSequence) ((Object) param1);
          if (!HazmatSpecial.isValidDisplayName(0, var8)) {
            stackIn_3_0 = CreatureProfileDialog.field_f;
            return stackIn_3_0;
          }
          if (PasswordEmailWarningState.field_c != param0) {
            stackIn_6_0 = BattleParticle.field_n;
            return stackIn_6_0;
          }
          var7 = MembershipBenefitsAssets.findIgnoredPlayerByName(param2, -112);
          if (var7 == null) {
            stackIn_10_0 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{param2}, GameStartedAndIgnoreListState.field_e);
            return stackIn_10_0;
          }
          var7.unlink(false);
          var7.unlinkSecondary(0);
          ArenaIntroductionTutorialLesson.field_l = ArenaIntroductionTutorialLesson.field_l - 1;
          var5 = StandardContentDialog.field_fb;
          var5.writeCipheredByte(param3, (byte) 99);
          var5.position = var5.position + 1;
          var6 = var5.position;
          var5.writeByte(3, 0);
          var5.writeString((byte) -50, param1);
          var5.writeLengthByte((byte) 104, -var6 + var5.position);
          stackIn_12_0 = null;
          return (String) (stackIn_12_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_15_0 = var4;
          stackIn_15_1 = new StringBuilder().append("tha.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param2 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param3).append(')').toString());
        }
    }

    static {
    }
}
