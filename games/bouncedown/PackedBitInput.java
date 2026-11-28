/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PackedBitInput {
    static RgbSprite field_a;

    final static boolean readBooleanBit(int param0, CipherPacketBuffer param1) {
        RuntimeException var2 = null;
        CipherPacketBuffer var3 = null;
        boolean stackIn_5_0 = false;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= 24) {
            var3 = (CipherPacketBuffer) null;
            PackedBitInput.readBooleanBit(-18, (CipherPacketBuffer) null);
          }
          stackIn_5_0 = (1 == param1.readBits(7, 1));
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_8_0 = var2;
          stackIn_8_1 = new StringBuilder().append("re.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    final static void enqueueAchievementSubmission(byte param0, AchievementSubmission param1, int param2) {
        try {
          if (param0 != 109) {
            field_a = (RgbSprite) null;
          }
          IntrusiveNodeHashTable.field_d.addLast(1, param1);
          NameCheckRequest.writeAchievementSubmission(param1, param2, -22762);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "re.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        if (param0) {
          return;
        }
        field_a = null;
    }

    static {
    }
}
