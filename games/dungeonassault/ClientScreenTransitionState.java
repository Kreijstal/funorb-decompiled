/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientScreenTransitionState {
    static String field_a;
    static int field_b;

    static long bitwiseXor(long param0, long param1) {
        return param0 ^ param1;
    }

    final static void checkMenuThemeGuard(int param0, SpriteFrameSkin param1, int param2, int param3) {
        try {
          int var4_int = 6 % ((36 - param3) / 44);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "mn.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_a = null;
        if (param0 < 13) {
          field_a = (String) null;
        }
    }

    final static int getMouseIdleTicks(byte param0) {
        int var1 = -123 / ((param0 - 62) / 34);
        return RaiderDetailsTooltip.field_m;
    }

    static {
        field_a = "Members";
    }
}
