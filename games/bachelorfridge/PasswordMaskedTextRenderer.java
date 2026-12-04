/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PasswordMaskedTextRenderer extends StandardTextFieldPainter {
    static boolean field_v;
    static InputValidationResult field_u;

    public static void releaseStatics(int param0) {
        int var1 = -70 / ((60 - param0) / 47);
        field_u = null;
    }

    PasswordMaskedTextRenderer(int param0) {
        this(InterfaceFontState.field_a, param0);
    }

    final String resolveDisplayText(UiWidget param0, int param1) {
        RuntimeException var3 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 1) {
            PasswordMaskedTextRenderer.releaseStatics(35);
          }
          stackIn_3_0 = FridgeFoodListTile.buildCharacterFilledString(param0.text.length(), param1 + 82, '*');
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("cm.K(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void positionStartupPanel(int param0, byte param1) {
        int var2 = 0;
        int var3 = 0;
        BattleSessionController.field_f = param0;
        if (FridgeInterface.field_b != FishRainSpecial.field_t) {
          var2 = FridgeInterface.field_b * FridgeInterface.field_b;
          var3 = var2 - FishRainSpecial.field_t * FishRainSpecial.field_t;
          param0 = param0 + (QuickChatPhraseDefinition.field_p - param0) * var3 / var2;
        }
        SoundCache.field_a.setBounds(120, 31407, 640, ChargeAttackEvent.field_t, param0);
        if (param1 == -111) {
          ActorAnimation.layoutQuickChatOverlay(5, AxisScrollbar.field_Bb, 115, -24 + QuickChatPhraseDefinition.field_p, LobbyTabPanel.field_d, 0, 640);
          return;
        }
        PasswordMaskedTextRenderer.releaseStatics(27);
        ActorAnimation.layoutQuickChatOverlay(5, AxisScrollbar.field_Bb, 115, -24 + QuickChatPhraseDefinition.field_p, LobbyTabPanel.field_d, 0, 640);
    }

    final static void setMenuItemTextColors(int param0, int param1, int param2, int param3) {
        int var4 = 103 % ((45 - param3) / 59);
        ScavengerSpecial.field_v = param2;
        QuickChatPhraseArchive.field_f = param0;
        NanoGameClock.field_c = param1;
    }

    private PasswordMaskedTextRenderer(BitmapFont param0, int param1) {
        super(param0, param1);
    }

    static {
        field_v = true;
        field_u = new InputValidationResult();
    }
}
