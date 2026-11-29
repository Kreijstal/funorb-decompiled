/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveContainerSupport {
    static String field_b;
    static String field_c;
    static String field_a;
    static byte[][][] field_d;

    final static void sendAchievementProgressUpdate(int param0, AchievementProgressUpdate param1, int param2) {
        IsaacPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = OutgoingPacketState.field_d;
          var5.writeCipheredOpcode(param2 ^ 117, param0);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(90, param2);
          var5.writeByte(90, param1.field_p);
          var5.writeByte(90, param1.field_m);
          var5.writeInt((byte) 60, param1.field_l);
          var5.writeInt((byte) 60, param1.field_k);
          var5.writeInt((byte) 60, param1.field_q);
          var5.writeInt((byte) 60, param1.field_n);
          var5.appendCrc32(var4, true);
          var5.backpatchByteLength((byte) 48, var5.position - var4);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "l.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static LevelObject createLevelObject(int param0, int param1, int param2, byte param3, int param4, int param5) {
        int var6 = 0;
        if (param3 == 83) {
          if (param2 == 0) {
            var6 = param1;
            if (1 == var6) {
              param2 = 1000;
            }
          }
          return new LevelObject(param0, param5, param4, param1, param2);
        }
        return (LevelObject) null;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = (byte[][][]) null;
        int var1 = 124 % ((17 - param0) / 51);
        field_a = null;
        field_c = null;
        field_b = null;
    }

    final static byte[] decompressArchiveContainer(int param0, byte[] param1) {
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5_int = 0;
        byte[] var5 = null;
        byte[] var6 = null;
        PacketBuffer var9 = null;
        byte[] var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        byte[] stackIn_19_0 = null;
        byte[] stackIn_21_0 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        Throwable decompiledCaughtException = null;
        Object var7 = null;
        try {
          var9 = new PacketBuffer(param1);
          var3 = var9.readUnsignedByte((byte) -101);
          var4 = var9.readInt((byte) -102);
          if (param0 <= var4 && (0 == CombineTextureOperation.field_v ||
            !(var4 > CombineTextureOperation.field_v))) {
            if (0 == var3) {
              var13 = new byte[var4];
              var11 = var13;
              var5 = var11;
              var9.readBytes(48, var4, var13, 0);
              stackIn_21_0 = var5;
              return stackIn_21_0;
            }
            var5_int = var9.readInt((byte) -108);
            if (var5_int >= 0 && (CombineTextureOperation.field_v == 0 ||
              !(var5_int > CombineTextureOperation.field_v))) {
              var12 = new byte[var5_int];
              var10 = var12;
              var6 = var10;
              if (var3 == 1) {
                Bzip2Decompressor.decompress(var12, var5_int, param1, var4, 9);
              } else {
                var7 = SecondaryNodeDequeIterator.field_d;
                synchronized (var7) {
                  SecondaryNodeDequeIterator.field_d.decompress((byte) -67, var9, var12);
                }
              }
              stackIn_19_0 = var6;
              return stackIn_19_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("l.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static void sendChecksummedPayload(ChecksummedPayloadRequest param0, int param1, int param2) {
        IsaacPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = OutgoingPacketState.field_d;
          IsaacPacketBuffer var3 = var5;
          var5.writeCipheredOpcode(127, param1);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(90, param2);
          if (param0.field_j != null) {
            var5.writeByte(90, param0.field_j.length);
            var5.writeBytes(param0.field_j.length, 0, param0.field_j, (byte) -58);
          } else {
            var5.writeByte(90, 0);
          }
          var5.appendCrc32(var4, true);
          var5.position = var5.position - 4;
          param0.field_k = var5.readInt((byte) -88);
          var5.backpatchByteLength((byte) 48, -var4 + var5.position);
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "l.D(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static boolean containsPointInRectangle(int param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        if (param2 != 23273) {
          return true;
        }
        if (param3 < param5) {
          return false;
        }
        if (param4 + param5 <= param3) {
          return false;
        }
        if (param6 > param1) {
          return false;
        }
        if (param1 < param0 + param6) {
          return true;
        }
        return false;
    }

    static {
        field_c = "Loading fonts";
        field_a = "GRAPHICS: ";
        field_b = "Updates will sent to the email address you've given";
    }
}
