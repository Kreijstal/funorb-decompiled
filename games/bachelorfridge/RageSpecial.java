/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RageSpecial extends SpecialOrder {
    static Sprite[] field_p;
    static String field_q;

    final static IndexedSprite[] loadIndexedSpriteFramesByName(int param0, String param1, String param2, ResourceArchive param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        ResourceArchive var6 = null;
        IndexedSprite[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = param3.getGroupId(param1, false);
          var5 = param3.getFileId((byte) 6, var4_int, param2);
          if (param0 != 29611) {
            var6 = (ResourceArchive) null;
            RageSpecial.loadIndexedSpriteFramesByName(39, (String) null, (String) null, (ResourceArchive) null);
          }
          stackIn_3_0 = CurryArenaTheme.loadIndexedSpriteGroup(-7726, param3, var5, var4_int);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_6_0 = var4;
          stackIn_6_1 = new StringBuilder().append("bla.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param3 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final static void configureMembershipChoiceFrames(int param0, Sprite[] param1, byte param2, int param3) {
        DraggableWidgetContainer.field_I = new InterfaceFrameSprites(param1);
        TransformedCreatureSpriteBank.field_j = param0;
        if (param2 != 15) {
          return;
        }
        try {
          LabeledWidgetContainer.field_I = param3;
          EmailFormatValidator.drawDateSelectorMenu((byte) 122);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bla.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final CreatureEvent createEvent(BattleState param0, int param1) {
        BattleCreature var3 = null;
        RuntimeException var3_ref = null;
        BattleCreature var4 = null;
        RageEvent var5 = null;
        Sprite[] var6 = null;
        NoEffectSpecialEvent stackIn_6_0 = null;
        RageEvent stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 3) {
            var6 = (Sprite[]) null;
            RageSpecial.configureMembershipChoiceFrames(57, (Sprite[]) null, (byte) 36, -19);
          }
          var3 = this.creature.resolveCreature(62, param0);
          var4 = this.field_j.resolveCreature(116, param0);
          if (var4 != null &&
            !var4.isDown(-77)) {
            var5 = new RageEvent(this.moveId, new CreatureRef(var3), this.field_j);
            var5.effects.addLast(new DamageEffect(new CreatureRef(var4), false, 1, 0, 42), true);
            stackIn_8_0 = var5;
            return (CreatureEvent) ((Object) stackIn_8_0);
          }
          stackIn_6_0 = new NoEffectSpecialEvent(new CreatureRef(var3));
          return (CreatureEvent) ((Object) stackIn_6_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("bla.A(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param1).append(')').toString());
        }
    }

    RageSpecial(int param0, BattleCreature param1, CreatureRef param2) {
        super(param0, param1);
        try {
          this.field_j = param2;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bla.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearRageEffectSharedAssets(int param0) {
        field_p = null;
        if (param0 == 42) {
          field_q = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        RageSpecial.loadIndexedSpriteFramesByName(30, (String) null, (String) null, (ResourceArchive) null);
        field_q = null;
    }

    final static void initializeReportReasonLabels(byte param0) {
        TutorialLesson.field_k = new String[FlyEvent.field_v];
        TutorialLesson.field_k[7] = BuffVendorEvent.field_q;
        TutorialLesson.field_k[18] = FridgeInterface.field_r;
        TutorialLesson.field_k[6] = ProceduralTextureGraph.field_p;
        TutorialLesson.field_k[19] = HailSpecial.field_q;
        TutorialLesson.field_k[16] = PetAttackEvent.field_q;
        TutorialLesson.field_k[param0] = FloodAnimation.field_y;
        TutorialLesson.field_k[9] = ArenaIntroductionTutorialLesson.field_o;
        TutorialLesson.field_k[17] = GzipDecompressor.field_c;
        TutorialLesson.field_k[11] = RaiseSpecial.field_r;
        TutorialLesson.field_k[21] = StartupUiAndReportTextState.field_d;
        TutorialLesson.field_k[20] = DisableSpecial.field_q;
        TutorialLesson.field_k[5] = CranberryEvent.field_r;
        TutorialLesson.field_k[4] = ByteStorage.field_a;
        TutorialLesson.field_k[15] = FridgeFoodGroup.field_e;
    }

    static {
        field_q = "Your rating is <%0>";
    }
}
