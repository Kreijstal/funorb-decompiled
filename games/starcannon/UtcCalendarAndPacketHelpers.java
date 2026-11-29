/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class UtcCalendarAndPacketHelpers {
    static Calendar field_b;
    static int field_d;
    static int field_c;
    static Sprite[] field_a;

    final static String readHuffmanCompressedText(PacketBuffer param0, int param1, int param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        String var5 = null;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var3_int = param0.readUnsignedSmart(param2 + 128);
            if (var3_int > param1) {
              var3_int = param1;
            }
            var4 = new byte[var3_int];
            param0.position = param0.position + GraphicsAndResumeMenuLabels.field_a.decompressHuffman((byte) 125, param0.payload, var3_int, var4, param0.position, 0);
            var5 = ReflectionCheckRequest.decodeCp1252String(param2, param2 ^ 71, var4, var3_int);
            stackIn_3_0 = var5;
            return stackIn_3_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_5_0 = "Cabbage";
            return stackIn_5_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_8_0 = var3_ref;
          stackIn_8_1 = new StringBuilder().append("ha.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static boolean isPlatformFullscreenAvailable(int param0, PlatformTaskDispatcher param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 78) {
            field_d = -23;
          }
          stackIn_3_0 = param1.isFullscreenAvailable((byte) -68);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ha.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 > -53) {
          field_a = (Sprite[]) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    final static void writeShortValueRequest(int param0, int param1, ReflectionReplyAndUiResources param2) {
        BitPacketBuffer var3 = null;
        if (param1 <= 40) {
          return;
        }
        try {
          var3 = PlayfieldEffect.field_b;
          var3.writeCipheredByte((byte) 38, param0);
          var3.writeByte(param2.field_k, -110);
          var3.writeShort(param2.field_l, -306);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ha.A(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
    }
}
