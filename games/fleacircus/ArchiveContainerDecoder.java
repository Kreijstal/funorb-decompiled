/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ArchiveContainerDecoder {
    static QuickChatParameterType field_b;
    static String field_d;
    static String field_e;
    static RgbSprite field_c;
    static int field_f;
    static String field_a;

    final static void writeLoginEncryptionBlock(java.math.BigInteger param0, int param1, int param2, byte[] param3, PacketBuffer param4, java.math.BigInteger param5, byte param6) {
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        StringBuilder stackIn_33_1 = null;
        String stackIn_34_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = fleas.field_A ? 1 : 0;
        try {
          var7_int = GameAppletSupport.alignLengthToEightBytes(param6 ^ 104, param1);
          if (null == CheckboxWidget.field_N) {
            CheckboxWidget.field_N = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          if (param6 != -60) {
            return;
          }
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = CheckboxWidget.field_N.nextInt();
          }
          if (null == TintedButtonPainter.field_x ||
            !(var7_int <= TintedButtonPainter.field_x.payload.length)) {
            TintedButtonPainter.field_x = new PacketBuffer(var7_int);
          }
          TintedButtonPainter.field_x.position = 0;
          TintedButtonPainter.field_x.writeBytes(param3, param1, param2, 0);
          TintedButtonPainter.field_x.padZerosTo(var7_int, 0);
          TintedButtonPainter.field_x.encryptXtea(0, var13);
          if (fleas.field_B == null ||
            !(100 <= fleas.field_B.payload.length)) {
            fleas.field_B = new PacketBuffer(100);
          }
          fleas.field_B.position = 0;
          fleas.field_B.writeByte(param6 + 49, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            fleas.field_B.writeInt(var13[var11], (byte) -15);
            var11++;
          }
          fleas.field_B.writeShort((byte) -49, param1);
          fleas.field_B.applyRsa(param0, param5, 127);
          param4.writeBytes(fleas.field_B.payload, fleas.field_B.position, 0, 0);
          param4.writeBytes(TintedButtonPainter.field_x.payload, TintedButtonPainter.field_x.position, 0, param6 + 60);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_24_0 = var7;
          stackIn_24_1 = new StringBuilder().append("qi.C(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          stackIn_27_1 = ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param4 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          stackIn_33_1 = ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',');
          if (param5 == null) {
            stackIn_34_2 = "null";
          } else {
            stackIn_34_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_33_1).append(stackIn_34_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 >= -105) {
          return;
        }
        field_e = null;
        field_a = null;
        field_c = null;
        field_b = null;
    }

    final static byte[] decompressArchiveContainer(byte[] param0, int param1) {
        byte[] stackIn_21_0 = null;
        byte[] stackIn_23_0 = null;
        RuntimeException stackIn_26_0 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        byte[] var5 = null;
        int var5_int = 0;
        byte[] var6 = null;
        Object var7 = null;
        byte[] var9 = null;
        PacketBuffer var10 = null;
        byte[] var11 = null;
        byte[] var12 = null;
        byte[] var13 = null;
        byte[] var14 = null;
        try {
          if (param1 != -22518) {
            var9 = (byte[]) null;
            ArchiveContainerDecoder.decompressArchiveContainer((byte[]) null, -34);
          }
          var10 = new PacketBuffer(param0);
          var3 = var10.readUnsignedByte(false);
          var4 = var10.readInt((byte) 123);
          if (0 <= var4 && (0 == CorrectedClock.field_b ||
            !(var4 > CorrectedClock.field_b))) {
            if (var3 == 0) {
              var14 = new byte[var4];
              var12 = var14;
              var5 = var12;
              var10.readBytes(var14, 0, -126, var4);
              stackIn_23_0 = var5;
              return stackIn_23_0;
            }
            var5_int = var10.readInt((byte) 126);
            if (0 <= var5_int && (CorrectedClock.field_b == 0 ||
              !(CorrectedClock.field_b < var5_int))) {
              var13 = new byte[var5_int];
              var11 = var13;
              var6 = var11;
              if (var3 == 1) {
                Bzip2Decompressor.decompress(var13, var5_int, param0, var4, 9);
              } else {
                var7 = TerrainBackdropSprites.field_c;
                synchronized (var7) {
                  TerrainBackdropSprites.field_c.decompress((byte) -126, var13, var10);
                }
              }
              stackIn_21_0 = var6;
              return stackIn_21_0;
            }
            throw new RuntimeException();
          }
          throw new RuntimeException();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_26_0 = var2;
          stackIn_26_1 = new StringBuilder().append("qi.B(");
          if (param0 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_e = "Service unavailable";
        field_a = "Friends can be added in multiplayer<nbsp>games";
        field_b = new QuickChatParameterType(8, 0, 4, 1);
    }
}
