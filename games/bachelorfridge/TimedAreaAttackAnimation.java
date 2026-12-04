/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TimedAreaAttackAnimation extends CreatureAttackAnimation {
    private int field_q;
    static ClientSurfaceAndLobbyLabels field_x;
    static byte[][][] field_o;
    static IndexedSprite[] field_r;
    static long field_v;
    static String field_u;
    static String field_t;
    static boolean field_w;
    static boolean field_s;
    static String field_p;

    public static void releaseStatics(byte param0) {
        field_r = null;
        field_t = null;
        field_p = null;
        field_o = (byte[][][]) null;
        if (param0 <= -82) {
          field_u = null;
          field_x = null;
          return;
        }
        TimedAreaAttackAnimation.updateQuickChatOverlayInput(117, -79, -10, false);
        field_u = null;
        field_x = null;
    }

    final void restoreTargetRestingPoses(int param0) {
        EventEffect var2 = null;
        CreatureActor var3 = null;
        int var4 = BachelorFridge.field_y;
        if (param0 != ~this.field_k.field_p) {
          var2 = (EventEffect) (this.field_k.field_o.beginForward((byte) 90));
          while (var2 != null) {
            if (var2.target != null) {
              var3 = var2.target.resolveCreatureView(-27449, this.field_l);
              if (var3.field_f.field_u.field_e) {
                var3.restoreCreatureRestingPose(false);
              }
            }
            var2 = (EventEffect) (this.field_k.field_o.nextForward(0));
          }
          return;
        }
    }

    TimedAreaAttackAnimation(BattleScreen param0, AttackEvent param1) {
        super(param0, param1);
        try {
          this.field_q = 64;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "vla.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isFinished(byte param0) {
        Object var6 = null;
        BasicMoveDefinition var6_ref = (BasicMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(-69, this.field_k.moveId));
        BattleCreature var3 = this.field_k.creature.resolveCreature(125, this.field_l.field_h);
        CreatureActor var4 = this.field_k.creature.resolveCreatureView(-27449, this.field_l);
        this.field_l.field_s.centerBoardOnTile((byte) -57, var3.tileY, var3.tileX);
        if (var3.isDown(91)) {
          return true;
        }
        int var5 = -90 % ((71 - param0) / 47);
        int fieldTemp$0 = this.field_q - 1;
        this.field_q = this.field_q - 1;
        if (0 <= fieldTemp$0) {
          if (this.field_q == 25) {
            this.applyAttackVisualEffects((byte) -86);
            CreatureProfileDialog.playMoveSound(var6_ref.field_n, -114);
            if (15 != this.field_q) {
              if (this.field_q < 25) {
                this.restoreTargetRestingPoses(-32);
              }
              if (this.field_q != 63) {
                return false;
              }
              if (this.field_k.isAttackAnimationComplete((byte) -90)) {
                return false;
              }
              var4.playAnimation(-1, var6_ref.field_o);
              return false;
            }
            if (!this.field_k.isAttackAnimationComplete((byte) -75)) {
              this.highlightAttackArea(-76);
            }
            if (this.field_q < 25) {
              this.restoreTargetRestingPoses(-32);
            }
            if (this.field_q != 63) {
              return false;
            }
            if (!this.field_k.isAttackAnimationComplete((byte) -90)) {
              var4.playAnimation(-1, var6_ref.field_o);
              return false;
            }
            return false;
          }
          if (15 == this.field_q) {
            if (this.field_k.isAttackAnimationComplete((byte) -75)) {
              if (this.field_q < 25) {
                this.restoreTargetRestingPoses(-32);
              }
              if (this.field_q == 63 &&
                !this.field_k.isAttackAnimationComplete((byte) -90)) {
                var4.playAnimation(-1, var6_ref.field_o);
                return false;
              }
              return false;
            }
            this.highlightAttackArea(-76);
          }
          if (this.field_q < 25) {
            this.restoreTargetRestingPoses(-32);
          }
          if (this.field_q == 63 &&
            !this.field_k.isAttackAnimationComplete((byte) -90)) {
            var4.playAnimation(-1, var6_ref.field_o);
            return false;
          }
          return false;
        }
        this.finishAttackAnimation(88);
        return true;
    }

    final static int getPcmSampleDurationTicks(int param0, PcmSample param1) {
        RuntimeException var2 = null;
        int stackIn_2_0 = 0;
        int stackIn_6_0 = 0;
        int stackIn_8_0 = 0;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -64) {
            stackIn_2_0 = -77;
            return stackIn_2_0;
          }
          if (param1 == null) {
            stackIn_6_0 = 0;
            return stackIn_6_0;
          }
          stackIn_8_0 = 50 * param1.field_i.length / AudioOutput.field_j;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("vla.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final static void updateQuickChatOverlayInput(int param0, int param1, int param2, boolean param3) {
        int var4;
        int var5;
        int var4Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        if (param0 == 5) {
          if (!MoveOrder.field_k) {
            return;
          }
          QuickChatMenuRoot.field_a.updateComponentTreeInput(19842, param3);
          var4 = UpdateConnectionMessages.field_d.hasPressedMenuEntry(-16360) ? 1 : 0;
          if (FoodListSelectionState.field_c != 0 &&
            var4 == 0) {
            BoardChangeBatch.closeQuickChatIfOpen(-1);
            param3 = false;
          }
          if (param3) {
            UpdateConnectionMessages.field_d.updateQuickChatMenu(param2, 30091, param1);
          }
          if (var4 != 0) {
            QuickChatMenuRoot.field_a.updateComponentTreeInput(19842, param3);
          }
          var5 = UpdateConnectionMessages.field_d.getOpenMenuWidth(false) + UpdateConnectionMessages.field_d.field_D;
          if (var5 > 640) {
            FullHealAnimation.field_x = FullHealAnimation.field_x + 5;
            return;
          }
          if (var5 < 635 &&
            FullHealAnimation.field_x > 0) {
            FullHealAnimation.field_x = FullHealAnimation.field_x - 5;
            return;
          }
          return;
        }
        TimedAreaAttackAnimation.releaseStatics((byte) -87);
        if (!MoveOrder.field_k) {
          return;
        }
        QuickChatMenuRoot.field_a.updateComponentTreeInput(19842, param3);
        var4Lifetime1 = UpdateConnectionMessages.field_d.hasPressedMenuEntry(-16360) ? 1 : 0;
        if (FoodListSelectionState.field_c != 0 &&
          var4Lifetime1 == 0) {
          BoardChangeBatch.closeQuickChatIfOpen(-1);
          param3 = false;
        }
        if (!param3) {
          if (var4Lifetime1 != 0) {
            QuickChatMenuRoot.field_a.updateComponentTreeInput(19842, param3);
            var5Lifetime1 = UpdateConnectionMessages.field_d.getOpenMenuWidth(false) + UpdateConnectionMessages.field_d.field_D;
            if (var5Lifetime1 > 640) {
              FullHealAnimation.field_x = FullHealAnimation.field_x + 5;
            } else {
              if (var5Lifetime1 < 635 &&
                FullHealAnimation.field_x > 0) {
                FullHealAnimation.field_x = FullHealAnimation.field_x - 5;
              }
            }
            return;
          }
        } else {
          UpdateConnectionMessages.field_d.updateQuickChatMenu(param2, 30091, param1);
          if (var4Lifetime1 != 0) {
            QuickChatMenuRoot.field_a.updateComponentTreeInput(19842, param3);
          }
        }
        var5Lifetime2 = UpdateConnectionMessages.field_d.getOpenMenuWidth(false) + UpdateConnectionMessages.field_d.field_D;
        if (var5Lifetime2 > 640) {
          FullHealAnimation.field_x = FullHealAnimation.field_x + 5;
          return;
        }
        if (var5Lifetime2 >= 635) {
          return;
        }
        if (FullHealAnimation.field_x <= 0) {
          return;
        }
        FullHealAnimation.field_x = FullHealAnimation.field_x - 5;
    }

    static {
        field_t = "Inviting <%0>";
        field_p = "<%0> turns remaining";
        field_u = "<col=0></col>£<%0>";
    }
}
