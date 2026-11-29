/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    private DualLinkNode field_h;
    static Sprite field_b;
    private SecondaryNodeDeque field_c;
    private DualLinkNode field_f;
    static boolean field_a;
    static String[] field_g;
    static int[] field_d;
    static int field_e;

    public final void remove() {
        if (this.field_h == null) {
          throw new IllegalStateException();
        }
        this.field_h.unlinkSecondary(7847);
        this.field_h = null;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_b = null;
        if (param0 != 127) {
          field_b = (Sprite) null;
          field_g = null;
          return;
        }
        field_g = null;
    }

    public final Object next() {
        Object var1 = this.field_f;
        if (var1 == this.field_c.sentinel) {
          var1 = null;
          this.field_f = null;
        } else {
          this.field_f = ((DualLinkNode) (var1)).field_g;
        }
        this.field_h = (DualLinkNode) (var1);
        return var1;
    }

    public final boolean hasNext() {
        return this.field_c.sentinel != this.field_f;
    }

    final static String getVisibleTooltipText(byte param0) {
        if (ClientRasterAndVectorSupport.field_b) {
          if (param0 > -125) {
            return (String) null;
          }
          return null;
        }
        if (AccountServiceResult.field_e > ByteStorage.field_a) {
          if (param0 > -125) {
            return (String) null;
          }
          return null;
        }
        if (BufferedSocket.field_a + AccountServiceResult.field_e > ByteStorage.field_a) {
          return ClientClockAndRandomSupport.field_b;
        }
        if (param0 > -125) {
          return (String) null;
        }
        return null;
    }

    final static void blendHalfRgbGradientSpan(int param0, int param1, int param2, int[] param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        int[] var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int[] var17 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var10_ref = null;
        var16 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param5 != -23487) {
            field_b = (Sprite) null;
          }
          while (true) {
            param1--;
            if (param1 < 0) {
              return;
            }
            var17 = param3;
            var10 = var17;
            var11 = param0;
            var12 = param9;
            var13 = param8;
            var14 = param6;
            var15 = var17[var11] >> 1 & 8355711;
            var10[var11] = BufferedRandomAccessFile.bitwiseAnd(var14 >> 17, 255) + BufferedRandomAccessFile.bitwiseAnd(var13 >> 9, 65280) + BufferedRandomAccessFile.bitwiseAnd(16711680, var12 >> 1) + var15;
            param9 = param9 + param4;
            param0++;
            param6 = param6 + param2;
            param8 = param8 + param7;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_8_0 = var10_ref;
          stackIn_8_1 = new StringBuilder().append("nd.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        this.field_h = null;
        try {
          this.field_c = param0;
          this.field_h = null;
          this.field_f = this.field_c.sentinel.field_g;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "nd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new Sprite(36, 36);
        field_d = new int[]{0, 1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, 1073741823, 2147483647, -1};
    }
}
