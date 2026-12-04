/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyAcceptActionState extends IntrusiveNode {
    static UiComponent field_g;
    int field_j;
    static String field_i;
    static int field_h;
    int field_f;

    public static void releaseStatics(int param0) {
        field_i = null;
        field_g = null;
        if (param0 > -21) {
          field_g = (UiComponent) null;
        }
    }

    final static String getDisplayNameCharacterError(boolean param0, CharSequence param1, int param2) {
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        String stackIn_4_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var5 = BachelorFridge.field_y;
        try {
          var3 = SuperSpeedAllEvent.getDisplayNameFormatError(param1, param0, (byte) -53);
          if (var3 != null) {
            stackIn_4_0 = var3;
            return stackIn_4_0;
          }
          var4 = param2;
          while (true) {
            if (param1.length() <= var4) {
              return null;
            }
            if (BacteriumBubbleAnimation.isAllowedDisplayNameCharacter((byte) 118, param1.charAt(var4))) {
              var4++;
              continue;
            }
            break;
          }
          stackIn_10_0 = TileEffectAnimation.field_k;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_15_0 = var3_ref;
          stackIn_15_1 = new StringBuilder().append("mc.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param2).append(')').toString());
        }
    }

    LobbyAcceptActionState(int param0, int param1) {
        this.field_f = param0;
        this.field_j = param1;
    }

    static {
        field_i = "Accept";
        field_h = 0;
    }
}
