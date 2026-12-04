/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MagnifierHoverSpriteState {
    static Sprite field_a;
    static UiComponent field_b;

    final static int countSetBits(boolean param0, int param1) {
        param1 = (param1 >>> 1 & 1431655765) + (1431655765 & param1);
        if (!param0) {
          param1 = (858993459 & param1) + (param1 >>> 2 & -214748365);
          param1 = param1 + (param1 >>> 4) & 252645135;
          param1 = param1 + (param1 >>> 8);
          param1 = param1 + (param1 >>> 16);
          return param1 & 255;
        }
        return -30;
    }

    public static void releaseStatics(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 != -101) {
          field_b = (UiComponent) null;
        }
    }

    final static BattleUpdate decodeEffectBatch(int param0, PacketBuffer param1) {
        RuntimeException var2 = null;
        EffectBatch stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 29428) {
            MagnifierHoverSpriteState.releaseStatics((byte) 60);
          }
          stackIn_3_0 = new EffectBatch(param1);
          return (BattleUpdate) ((Object) stackIn_3_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("rfa.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
    }
}
