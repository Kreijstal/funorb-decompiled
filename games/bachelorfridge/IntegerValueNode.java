/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntegerValueNode extends IntrusiveNode {
    int field_h;
    static int[] field_i;
    static String field_g;
    static InputValidationResult field_f;

    final static void updateTooltipState(int param0, String param1) {
        int stackIn_19_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = BachelorFridge.field_y;
        try {
          if (param0 >= -87) {
            IntegerValueNode.releaseStatics(-69);
          }
          if (CreatureActionPanelState.field_n == -1 &&
            StripeOperator.field_o == -1) {
            CreatureActionPanelState.field_n = CreatureProfileDialog.field_p;
            StripeOperator.field_o = PointerYAndBoardTileState.field_m;
          }
          boolean decompiledFrameRemainder0 = true;
          MoveEvent.field_o = MoveEvent.field_o + 1;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(LoginCredentialsAndAppletState.field_g));
          } else {
            decompiledFrameRemainder0 = (null == LoginCredentialsAndAppletState.field_g);
          }
          if (decompiledFrameRemainder0) {
            if (!AnimatedSpriteParticle.field_r) {
              if (BacteriumAnimation.field_i <= MoveEvent.field_o) {
                stackIn_19_0 = (BacteriumAnimation.field_i + MoveDefinition.field_i > MoveEvent.field_o) ? 1 : 0;
              } else {
                stackIn_19_0 = 0;
              }
            } else {
              stackIn_19_0 = 0;
            }
            var2_int = stackIn_19_0;
            if (param1 == null) {
              MoveEvent.field_o = 0;
            } else {
              if (AnimatedSpriteParticle.field_r) {
                MoveEvent.field_o = BacteriumAnimation.field_i;
              } else {
                if (var2_int != 0) {
                  MoveEvent.field_o = BacteriumAnimation.field_i;
                } else {
                  MoveEvent.field_o = 0;
                }
              }
            }
            if (param1 != null) {
              AnimatedSpriteParticle.field_r = false;
            } else {
              if (var2_int != 0) {
                AnimatedSpriteParticle.field_r = true;
              }
            }
            SuperSpeedEvent.field_s = CreatureActionPanelState.field_n;
            IntrusiveDeque.field_b = StripeOperator.field_o;
          }
          LoginCredentialsAndAppletState.field_g = param1;
          if (!AnimatedSpriteParticle.field_r &&
            BacteriumAnimation.field_i > MoveEvent.field_o &&
            MissileLaunchTileReveal.field_f) {
            SuperSpeedEvent.field_s = CreatureActionPanelState.field_n;
            MoveEvent.field_o = 0;
            IntrusiveDeque.field_b = StripeOperator.field_o;
          }
          CreatureActionPanelState.field_n = -1;
          StripeOperator.field_o = -1;
          if (AnimatedSpriteParticle.field_r &&
            MoveEvent.field_o == CrossedSineBandsOperator.field_o) {
            MoveEvent.field_o = 0;
            AnimatedSpriteParticle.field_r = false;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("ji.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
    }

    IntegerValueNode(int param0) {
        this.field_h = param0;
    }

    final static void refreshLobbyInputWidgets(boolean param0, int param1) {
        if (param1 >= 40) {
          ChatComposerAndPacketNode.refreshChatComposer(true, param0);
          StripeOperator.updateTransientLobbyWidgets((byte) -91, param0);
          return;
        }
        field_f = (InputValidationResult) null;
        ChatComposerAndPacketNode.refreshChatComposer(true, param0);
        StripeOperator.updateTransientLobbyWidgets((byte) -91, param0);
    }

    public static void releaseStatics(int param0) {
        field_f = null;
        field_g = null;
        if (param0 < 10) {
          IntegerValueNode.releaseStatics(111);
          field_i = null;
          return;
        }
        field_i = null;
    }

    static {
        field_g = "Username: ";
        field_i = new int[8192];
        field_f = new InputValidationResult();
    }
}
