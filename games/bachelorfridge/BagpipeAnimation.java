/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BagpipeAnimation extends EventAnimation {
    static Sprite field_x;
    private BagpipeEvent field_v;
    static UiComponent field_y;
    static String field_w;

    private final void checkSharedInterfaceSetupGuard(int param0) {
        if (param0 < 75) {
          BagpipeAnimation.configureSharedInterfaceResources((byte[]) null, (int[]) null, (byte[]) null, (IndexedSprite[]) null, 91, (int[]) null, true, (ResourceArchive) null, (Sprite[][]) null, (String[][]) null, 21, (String[]) null, 37, (ResourceArchive) null, (String[]) null, (Sprite[][]) null, (ResourceArchive) null, (String[][]) null, 2);
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 == -3) {
          field_y = null;
          field_x = null;
          field_w = null;
          return;
        }
        BagpipeAnimation.clearStaticReferences((byte) -54);
        field_y = null;
        field_x = null;
        field_w = null;
    }

    final static void configureSharedInterfaceResources(byte[] param0, int[] param1, byte[] param2, IndexedSprite[] param3, int param4, int[] param5, boolean param6, ResourceArchive param7, Sprite[][] param8, String[][] param9, int param10, String[] param11, int param12, ResourceArchive param13, String[] param14, Sprite[][] param15, ResourceArchive param16, String[][] param17, int param18) {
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
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        StringBuilder stackIn_36_1 = null;
        String stackIn_37_2 = null;
        StringBuilder stackIn_39_1 = null;
        String stackIn_40_2 = null;
        StringBuilder stackIn_42_1 = null;
        String stackIn_43_2 = null;
        StringBuilder stackIn_45_1 = null;
        String stackIn_46_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var19 = null;
        String[] var20 = null;
        try {
          if (param18 != 22914) {
            return;
          }
          var20 = (String[]) null;
          LobbyInterfaceBootstrap.initializeLobbyInterface(param3, 1, param7, param9, (String[]) null, param17, param6, param15, param14, false, param13, param5, param12, param0, param1, param11, param16, param8, param2, param10);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var19 = decompiledCaughtException;
          stackIn_6_0 = var19;
          stackIn_6_1 = new StringBuilder().append("vh.C(");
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
          stackIn_12_1 = ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',');
          if (param2 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',');
          if (param3 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_18_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          stackIn_21_1 = ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          stackIn_24_1 = ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',');
          if (param8 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',');
          if (param9 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param10).append(',');
          if (param11 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param12).append(',');
          if (param13 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          stackIn_36_1 = ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',');
          if (param14 == null) {
            stackIn_37_2 = "null";
          } else {
            stackIn_37_2 = "{...}";
          }
          stackIn_39_1 = ((StringBuilder) (Object) stackIn_36_1).append(stackIn_37_2).append(',');
          if (param15 == null) {
            stackIn_40_2 = "null";
          } else {
            stackIn_40_2 = "{...}";
          }
          stackIn_42_1 = ((StringBuilder) (Object) stackIn_39_1).append(stackIn_40_2).append(',');
          if (param16 == null) {
            stackIn_43_2 = "null";
          } else {
            stackIn_43_2 = "{...}";
          }
          stackIn_45_1 = ((StringBuilder) (Object) stackIn_42_1).append(stackIn_43_2).append(',');
          if (param17 == null) {
            stackIn_46_2 = "null";
          } else {
            stackIn_46_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_45_1).append(stackIn_46_2).append(',').append(param18).append(')').toString());
        }
    }

    private final void applyBagpipeEffects(int param0) {
        CreatureActor var8 = null;
        CreatureActor var9 = null;
        CreatureActor var11 = null;
        int var6 = BachelorFridge.field_y;
        BattleCreature var7 = this.field_v.creature.resolveCreature(77, this.screen.field_h);
        if (var7.isDown(111)) {
          return;
        }
        DamageEffect var3 = (DamageEffect) (this.field_v.effects.beginForward((byte) 90));
        CreaturePartAnimationReference.findMoveDefinitionById(param0 + 88, this.field_v.moveId);
        if (param0 != 0) {
          BagpipeAnimation.configureSharedInterfaceResources((byte[]) null, (int[]) null, (byte[]) null, (IndexedSprite[]) null, -84, (int[]) null, true, (ResourceArchive) null, (Sprite[][]) null, (String[][]) null, 83, (String[]) null, 45, (ResourceArchive) null, (String[]) null, (Sprite[][]) null, (ResourceArchive) null, (String[][]) null, -71);
        } else {
          var8 = this.field_v.creature.resolveCreatureView(-27449, this.screen);
          this.screen.field_fb.addLast(new CreatureSpriteParticleEmitter(this.screen, var8), true);
          while (var3 != null) {
            var3.apply(var7, this.screen.field_h, 12);
            var9 = var3.target.resolveCreatureView(-27449, this.screen);
            var9.playAnimation(~param0, 6);
            var9.queueFloatingCreatureText(24831, 17, CreatureStatusEffectEntry.field_g[40]);
            var3 = (DamageEffect) (this.field_v.effects.nextForward(param0 ^ 0));
          }
          return;
        }
        CreatureActor var10 = this.field_v.creature.resolveCreatureView(-27449, this.screen);
        this.screen.field_fb.addLast(new CreatureSpriteParticleEmitter(this.screen, var10), true);
        while (var3 != null) {
          var3.apply(var7, this.screen.field_h, 12);
          var11 = var3.target.resolveCreatureView(-27449, this.screen);
          var11.playAnimation(~param0, 6);
          var11.queueFloatingCreatureText(24831, 17, CreatureStatusEffectEntry.field_g[40]);
          var3 = (DamageEffect) (this.field_v.effects.nextForward(param0 ^ 0));
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          int var2 = 59 / ((param0 - 71) / 47);
          this.checkSharedInterfaceSetupGuard(93);
          return true;
        }
        if (25 == this.field_l) {
          MusicPatchPcmStream.playBattleSampleWithGain(192, -1, 5);
          this.applyBagpipeEffects(0);
          return false;
        }
        return false;
    }

    final static void initializeMembershipOffer(int param0, String[] param1, int param2, int param3, int param4, java.applet.Applet param5) {
        int var7 = 0;
        String var6 = null;
        int var8 = 0;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6_ref = null;
        var8 = BachelorFridge.field_y;
        try {
          RageEvent.field_q = param5.getParameter("overxgames");
          if (RageEvent.field_q == null) {
            RageEvent.field_q = "0";
          }
          SpecialOrder.field_l = param5.getParameter("overxachievements");
          if (null == SpecialOrder.field_l) {
            SpecialOrder.field_l = "0";
          }
          var6 = param5.getParameter("currency");
          if (var6 == null) {
            SuperSpeedAllEvent.field_q = 2;
          } else {
            if (!ValidatedTextField.canParseDecimalInt((byte) 127, (CharSequence) ((Object) var6))) {
              SuperSpeedAllEvent.field_q = 2;
            } else {
              SuperSpeedAllEvent.field_q = CreatureTableEntry.parseDecimalInt((byte) 47, (CharSequence) ((Object) var6));
            }
          }
          MembershipAccentColorState.field_o = param3;
          ShoppingBagTutorialLesson.field_q = param2;
          BuffVendorSpecial.field_q = param0;
          ActorAnimation.field_m = new Sprite[param1.length];
          for (var7 = param4; param1.length > var7; var7++) {
            ActorAnimation.field_m[var7] = new Sprite(317, 34);
          }
          MeshObject.field_b = param1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_19_0 = var6_ref;
          stackIn_19_1 = new StringBuilder().append("vh.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(')').toString());
        }
    }

    BagpipeAnimation(BattleScreen param0, BagpipeEvent param1) {
        super(param0, param1);
        try {
          this.field_v = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vh.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
