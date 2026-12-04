/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OhNoAnimation extends EventAnimation {
    static AccountRequestState field_w;
    private OhNoEvent field_v;

    private final void applyOhNoImpact(int param0) {
        SpecialMoveDefinition var4 = (SpecialMoveDefinition) (CreaturePartAnimationReference.findMoveDefinitionById(103, this.field_v.moveId));
        var4 = var4;
        this.field_v.creature.resolveCreature(19, this.screen.field_h);
        this.field_v.getEmptyOhNoAreaPattern((byte) 2);
        ColoredTilePulseEffect discarded$2 = new ColoredTilePulseEffect(this.screen, this.field_v.field_q, this.field_v.field_r, ProceduralTextureMetadata.field_e[var4.field_q].field_a);
        this.field_v.apply(this.screen.field_h, false);
        if (param0 == -1) {
          return;
        }
        OhNoAnimation.releaseStatics(80);
    }

    OhNoAnimation(BattleScreen param0, OhNoEvent param1) {
        super(param0, param1);
        try {
          this.field_v = param1;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ki.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isFinished(byte param0) {
        int fieldTemp$0 = this.field_l - 1;
        this.field_l = this.field_l - 1;
        if (fieldTemp$0 < 0) {
          int var2 = -41 % ((71 - param0) / 47);
          this.checkOhNoAnimationGuard(-26);
          return true;
        }
        if (this.field_l == 25) {
          this.applyOhNoImpact(-1);
          return false;
        }
        return false;
    }

    final static void closeQuickChatMenu(int param0) {
        MoveOrder.field_k = false;
        if (UpdateConnectionMessages.field_d != null) {
          UpdateConnectionMessages.field_d.closeQuickChatSubmenus((byte) -118);
          if (param0 == -26) {
            if (ChatComposerState.field_d != 0) {
              ClamsEvent.resetChatInputMode(param0 - 96);
            }
            FullHealAnimation.field_x = 0;
            return;
          }
          return;
        }
        if (param0 == -26) {
          if (ChatComposerState.field_d != 0) {
            ClamsEvent.resetChatInputMode(param0 - 96);
          }
          FullHealAnimation.field_x = 0;
          return;
        }
    }

    private final void checkOhNoAnimationGuard(int param0) {
        if (param0 != -26) {
          this.field_v = (OhNoEvent) null;
        }
    }

    public static void releaseStatics(int param0) {
        field_w = null;
        if (param0 != -1) {
          field_w = (AccountRequestState) null;
        }
    }

    static {
        field_w = new AccountRequestState();
    }
}
