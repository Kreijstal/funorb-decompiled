/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    static Sprite[] field_k;
    static IntrusiveNodeHashTable field_f;
    DualLinkNode secondaryNext;
    static String field_j;
    static int field_l;
    static String field_g;
    long secondaryKey;
    DualLinkNode secondaryPrevious;

    final void unlinkSecondary(int param0) {
        if (null == this.secondaryPrevious) {
          return;
        }
        this.secondaryPrevious.secondaryNext = this.secondaryNext;
        if (param0 == 0) {
          this.secondaryNext.secondaryPrevious = this.secondaryPrevious;
          this.secondaryPrevious = null;
          this.secondaryNext = null;
          return;
        }
    }

    public static void releaseStatics(byte param0) {
        field_j = null;
        field_k = null;
        field_g = null;
        if (param0 != 114) {
          return;
        }
        field_f = null;
    }

    final long getSecondaryKey(int param0) {
        if (param0 >= -97) {
          return 6L;
        }
        return this.secondaryKey;
    }

    final boolean isSecondaryLinked(int param0) {
        if (param0 != 0) {
          this.unlinkSecondary(115);
          if (this.secondaryPrevious != null) {
            return true;
          }
          return false;
        }
        if (this.secondaryPrevious != null) {
          return true;
        }
        return false;
    }

    final static EventEffect decodeRemoveDefeatedCreatureEffect(PacketBuffer param0, int param1) {
        CreatureRef var2 = null;
        RuntimeException var2_ref = null;
        RemoveDefeatedCreatureEffect stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != -4479) {
            field_l = 115;
          }
          var2 = CreatureReferenceAndRemovalState.readPackedCreatureReference(param0, (byte) 64);
          stackIn_3_0 = new RemoveDefeatedCreatureEffect(var2);
          return (EventEffect) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("eo.J(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void clearSocialLists(int param0) {
        DualLinkNode var1 = null;
        int var3 = BachelorFridge.field_y;
        DualLinkNode var1Lifetime1;
        try {
          ArenaIntroductionTutorialLesson.field_l = 0;
          StandardContentDialog.field_gb = null;
          SuperSpeedAnimation.field_v = 0;
          FridgeStainPlacement.field_j.clear(71);
          HazmatAnimation.field_v.clear(59);
          var1 = EquipmentRequirementAndFriendIndexState.field_m.beginIteration((byte) -73);
          while (var1 != null) {
            var1.unlinkSecondary(0);
            var1 = EquipmentRequirementAndFriendIndexState.field_m.next(-25177);
          }
          int var2 = -42 / ((param0 - 35) / 54);
          var1Lifetime1 = HomingMissileSpecial.field_s.beginIteration((byte) -73);
          while (var1Lifetime1 != null) {
            var1Lifetime1.unlinkSecondary(0);
            var1Lifetime1 = HomingMissileSpecial.field_s.next(-25177);
          }
          PasswordEmailWarningState.field_c = 0;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "eo.I(" + param0 + ')');
        }
    }

    final void setSecondaryKey(boolean param0, long param1) {
        if (null != this.secondaryPrevious) {
          throw new RuntimeException();
        }
        if (!param0) {
          return;
        }
        this.secondaryKey = param1;
    }

    protected DualLinkNode() {
    }

    static {
        field_l = 0;
        field_j = "Visit the Account Management section on the main site to view.";
        field_g = "Achieved";
    }
}
