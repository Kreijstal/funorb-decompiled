/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ContextualRuntimeException extends RuntimeException {
    String field_f;
    static volatile boolean field_h;
    static String field_a;
    static int[] field_b;
    static String field_d;
    static int[] field_c;
    static RgbSprite[] field_g;
    Throwable field_e;

    final static long getGameConnectionElapsedMillis(int param0) {
        if (param0 <= 86) {
          field_a = (String) null;
          return CorrectedClock.correctedCurrentTimeMillis((byte) -35) - LoginTimingState.field_d;
        }
        return CorrectedClock.correctedCurrentTimeMillis((byte) -35) - LoginTimingState.field_d;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_g = null;
        int var1 = 112 % ((param0 - 13) / 62);
        field_c = null;
        field_a = null;
        field_b = null;
    }

    final static int[] createAwardResultArray(byte param0) {
        if (param0 > -109) {
          ContextualRuntimeException.increaseSoundEffectVolume(7);
          return new int[8];
        }
        return new int[8];
    }

    final static void increaseSoundEffectVolume(int param0) {
        int var1 = 0;
        if (224 <= ByteArrayPoolSupport.field_d) {
          AwardListRequest.setSoundEffectVolume(true, 256);
        } else {
          var1 = ByteArrayPoolSupport.field_d % 32;
          AwardListRequest.setSoundEffectVolume(true, -var1 + (ByteArrayPoolSupport.field_d + 32));
        }
        if (param0 == -32) {
          return;
        }
        ContextualRuntimeException.createAwardResultArray((byte) 30);
    }

    final static int countSetBits(int param0, int param1) {
        param0 = ((param0 & -1431655766) >>> 1) + (param0 & 1431655765);
        int var2 = -97 % ((-51 - param1) / 42);
        param0 = (858993459 & param0) + ((-858993457 & param0) >>> 2);
        param0 = param0 + (param0 >>> 4) & 252645135;
        param0 = param0 + (param0 >>> 8);
        param0 = param0 + (param0 >>> 16);
        return 255 & param0;
    }

    ContextualRuntimeException(Throwable param0, String param1) {
        this.field_e = param0;
        this.field_f = param1;
    }

    static {
        field_a = "Please enter your age in years";
        field_h = false;
        field_d = "Members' Benefits";
        field_c = new int[8192];
    }
}
