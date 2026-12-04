/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class ProxyAuthenticationRequiredException extends IOException {
    static int field_c;
    static PcmSample field_b;
    static String field_a;
    static int field_d;

    ProxyAuthenticationRequiredException(String param0) {
        super(param0);
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (!param0) {
          return;
        }
        field_a = null;
    }

    final static void updateTutorialHintOpacity(int param0) {
        int var1_int = 0;
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = CrazyCrystals.field_B;
        try {
          for (var1_int = 0; var1_int < CipherPacketBuffer.field_k.length; var1_int++) {
            if (~field_c == ~var1_int) {
              if (CipherPacketBuffer.field_k[var1_int] < 32) {
                CipherPacketBuffer.field_k[var1_int] = CipherPacketBuffer.field_k[var1_int] + 1;
              }
            } else {
              if (CipherPacketBuffer.field_k[var1_int] > 0) {
                CipherPacketBuffer.field_k[var1_int] = CipherPacketBuffer.field_k[var1_int] - 1;
              }
            }
          }
          if (param0 < 15) {
            ProxyAuthenticationRequiredException.clearStaticReferences(false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "va.A(" + param0 + ')');
        }
    }

    final static int lookupFixedPointCosine(int param0, int param1) {
        if (param0 != 2047) {
          ProxyAuthenticationRequiredException.updateTutorialHintOpacity(11);
        }
        return RasterViewport.field_c[2047 & param1];
    }

    static {
        field_a = "You have 1 unread message!";
    }
}
