/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class CreatureStatusVisual extends IntrusiveNode {
    static GameConnectionPhase field_f;
    int field_h;
    static Sprite field_g;

    void drawStatusGroundLayer(int param0, int param1, byte param2) {
        if (param2 != -34) {
          CreatureStatusVisual.clearStaticReferences((byte) -81);
        }
    }

    final static FridgeScreen decodeSavedFridgeScreen(int param0, PacketBuffer param1) {
        FridgeScreen var2 = null;
        RuntimeException var2_ref = null;
        FridgeScreen stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 0) {
            CreatureStatusVisual.clearStaticReferences((byte) -1);
          }
          var2 = new FridgeScreen();
          var2.decodeSavedFridge((byte) -118, param1);
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("gca.M(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void updateChatPanelTransition(byte param0) {
        if (param0 == 124) {
          DamageEffect.layoutChatPanelTransition(false);
          MatchingFieldValidator.layoutSharedChatPanel(ClientException.field_b[0].field_n, AxisScrollbar.field_Bb, MultiplayerAccessMessages.field_l, LeaderboardRequestAndNoticeState.field_h, -103, TextureCubicCurve.field_j);
          return;
        }
        CreatureStatusVisual.clearStaticReferences((byte) -33);
        DamageEffect.layoutChatPanelTransition(false);
        MatchingFieldValidator.layoutSharedChatPanel(ClientException.field_b[0].field_n, AxisScrollbar.field_Bb, MultiplayerAccessMessages.field_l, LeaderboardRequestAndNoticeState.field_h, -103, TextureCubicCurve.field_j);
    }

    CreatureStatusVisual(int param0) {
        this.field_h = param0;
    }

    void drawStatusOverheadLayer(int param0, byte param1, int param2) {
        if (param1 <= 7) {
          field_f = (GameConnectionPhase) null;
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_g = null;
        field_f = null;
        if (param0 <= 102) {
          CreatureStatusVisual.clearStaticReferences((byte) 111);
        }
    }

    abstract boolean advanceStatusVisual(boolean param0, boolean param1);

    static {
        field_f = new GameConnectionPhase();
    }
}
