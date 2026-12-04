/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisableAnimation extends EventAnimation {
    static Sprite field_v;
    static LoginPacketKind field_x;
    private DisableEvent field_A;
    static Sprite field_y;
    static UiComponent field_z;
    static int field_w;

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          int var2 = -58 / ((71 - param0) / 47);
          this.checkDisableCompletionGuard((byte) -85);
          return true;
        }
        if (this.field_l != 25) {
          return false;
        }
        this.prepareDisableAnimationEffects((byte) -86);
        return false;
    }

    public static void releaseStatics(int param0) {
        field_z = null;
        field_v = null;
        field_x = null;
        int var1 = 11 % ((param0 - 66) / 32);
        field_y = null;
    }

    DisableAnimation(BattleScreen param0, DisableEvent param1) {
        super(param0, param1);
        try {
          this.field_A = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "bna.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static SocialContactListRow findFriendByName(int param0, String param1) {
        String var2 = null;
        SocialContactListRow var3 = null;
        String var4 = null;
        int var5 = 0;
        String var6 = null;
        CharSequence var7 = null;
        CharSequence var8 = null;
        Object stackIn_7_0 = null;
        Object stackIn_10_0 = null;
        SocialContactListRow stackIn_19_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var5 = BachelorFridge.field_y;
        try {
          if (null == EquipmentRequirementAndFriendIndexState.field_m) {
            return null;
          }
          if (param1 == null) {
            return null;
          }
          if (param1.length() == 0) {
            stackIn_7_0 = null;
            return (SocialContactListRow) (stackIn_7_0);
          }
          var7 = (CharSequence) ((Object) param1);
          var2 = HomingMissileSpecial.normalizePlayerName(0, var7);
          if (var2 == null) {
            stackIn_10_0 = null;
            return (SocialContactListRow) (stackIn_10_0);
          }
          if (param0 > -19) {
            var6 = (String) null;
            DisableAnimation.isPlayerIgnored((byte) -52, (String) null);
          }
          var3 = (SocialContactListRow) (EquipmentRequirementAndFriendIndexState.field_m.findFirstByKey((long)var2.hashCode(), (byte) -87));
          while (var3 != null) {
            var8 = (CharSequence) ((Object) var3.field_xb);
            var4 = HomingMissileSpecial.normalizePlayerName(0, var8);
            if (var4.equals(var2)) {
              stackIn_19_0 = var3;
              return stackIn_19_0;
            }
            var3 = (SocialContactListRow) (EquipmentRequirementAndFriendIndexState.field_m.findNextWithSameKey((byte) -31));
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("bna.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    private final void prepareDisableAnimationEffects(byte param0) {
        if (param0 < -69) {
          CurvePoint.prepareCreatureEffectApplications(-108, this.field_A, this.screen);
          return;
        }
        field_v = (Sprite) null;
        CurvePoint.prepareCreatureEffectApplications(-108, this.field_A, this.screen);
    }

    private final void checkDisableCompletionGuard(byte param0) {
        int var2 = -50 / ((13 - param0) / 40);
    }

    final static Sprite[] loadRgbSpriteGroup(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        Sprite[] stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!MidiNoteMask.decodeArchivedSpriteSheet(param0, param3, -30744, param1)) {
            return null;
          }
          if (param2 >= -20) {
            field_x = (LoginPacketKind) null;
          }
          stackIn_6_0 = BacteriumFoodContactAnimation.buildDecodedRgbSprites(22);
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_9_0 = var4;
          stackIn_9_1 = new StringBuilder().append("bna.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean isPlayerIgnored(byte param0, String param1) {
        RuntimeException var2 = null;
        String var3 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 5) {
            var3 = (String) null;
            DisableAnimation.findFriendByName(65, (String) null);
          }
          stackIn_5_0 = (null != MembershipBenefitsAssets.findIgnoredPlayerByName(param1, -125));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("bna.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    static {
        field_x = new LoginPacketKind(2);
    }
}
