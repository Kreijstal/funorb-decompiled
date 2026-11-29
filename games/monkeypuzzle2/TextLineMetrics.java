/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    static double field_b;
    int[] field_c;
    int field_f;
    int field_a;
    static String field_d;
    static String field_e;

    final int getRightX(int param0) {
        int stackIn_7_0 = 0;
        if (param0 != -1) {
          return 65;
        }
        if (this.field_c != null &&
          0 != this.field_c.length) {
          stackIn_7_0 = this.field_c[this.field_c.length - 1];
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    final static void playCoconutHitSound(int param0) {
        if (ClientNoticeAndMenuTransitions.field_a != null &&
          !ClientNoticeAndMenuTransitions.field_a.isSamplePositionOutOfRange()) {
          return;
        }
        ClientNoticeAndMenuTransitions.field_a = PcmSampleStream.createForPlaybackRate(AchievementNoticeAndErrorSupport.field_h[5], 100, 96);
        int var1 = 39 / ((param0 + 87) / 39);
        FieldValidationState.queueSoundSamplePlayback((byte) 125, ClientNoticeAndMenuTransitions.field_a);
    }

    final int findNearestCharacterIndex(int param0, int param1) {
        int var3 = 0;
        int var4;
        byte[] var5;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (null != this.field_c &&
          this.field_c.length != 0) {
          for (var3 = 1; this.field_c.length > var3; var3++) {
            if (this.field_c[var3 - 1] + this.field_c[var3] >> 1 > param1) {
              return -1 + var3;
            }
          }
          if (param0 != 0) {
            var5 = (byte[]) null;
            TextLineMetrics.decodeCp1252Bytes((byte[]) null, (byte) 88);
          }
          return this.field_c.length - 1;
        }
        return 0;
    }

    public static void clearStaticReferences(boolean param0) {
        if (!param0) {
          return;
        }
        field_d = null;
        field_e = null;
    }

    final static void writeEncryptedAccountPayload(PacketBuffer param0, java.math.BigInteger param1, int param2, int param3, int param4, java.math.BigInteger param5, byte[] param6) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        StringBuilder stackIn_26_1 = null;
        String stackIn_27_2 = null;
        StringBuilder stackIn_29_1 = null;
        String stackIn_30_2 = null;
        StringBuilder stackIn_32_1 = null;
        String stackIn_33_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int[] var8 = null;
        int var9 = 0;
        int var10 = 0;
        byte[] var11 = null;
        int var12 = 0;
        int[] var13 = null;
        int[] var14 = null;
        int var9Lifetime1;
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var7_int = MenuAndReconnectSupport.alignLengthToEightBytes(105, param4);
          if (LabeledCheckboxPainter.field_b == null) {
            LabeledCheckboxPainter.field_b = new java.security.SecureRandom();
          }
          var14 = new int[4];
          var13 = var14;
          var8 = var13;
          for (var9 = 0; 4 > var9; var9++) {
            var8[var9] = LabeledCheckboxPainter.field_b.nextInt();
          }
          if (SingleChildWidgetContainer.field_z == null ||
            !(var7_int <= SingleChildWidgetContainer.field_z.payload.length)) {
            SingleChildWidgetContainer.field_z = new PacketBuffer(var7_int);
          }
          SingleChildWidgetContainer.field_z.position = 0;
          SingleChildWidgetContainer.field_z.writeBytes(param6, param4, -2, param3);
          SingleChildWidgetContainer.field_z.padZerosTo(true, var7_int);
          SingleChildWidgetContainer.field_z.encryptXtea(30350, var14);
          if (null == MonkeyPuzzle2.field_A ||
            !(MonkeyPuzzle2.field_A.payload.length >= 100)) {
            MonkeyPuzzle2.field_A = new PacketBuffer(100);
          }
          MonkeyPuzzle2.field_A.position = 0;
          MonkeyPuzzle2.field_A.writeByte(10, -49152);
          var12 = 0;
          var9Lifetime1 = var12;
          while (var12 < 4) {
            MonkeyPuzzle2.field_A.writeInt(-803539344, var14[var12]);
            var12++;
          }
          if (param2 >= -76) {
            var11 = (byte[]) null;
            TextLineMetrics.writeEncryptedAccountPayload((PacketBuffer) null, (java.math.BigInteger) null, 116, -40, -47, (java.math.BigInteger) null, (byte[]) null);
          }
          MonkeyPuzzle2.field_A.writeShort(param4, 83);
          MonkeyPuzzle2.field_A.applyRsa((byte) -127, param1, param5);
          param0.writeBytes(MonkeyPuzzle2.field_A.payload, MonkeyPuzzle2.field_A.position, -2, 0);
          param0.writeBytes(SingleChildWidgetContainer.field_z.payload, SingleChildWidgetContainer.field_z.position, -2, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("be.B(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',');
          if (param1 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',');
          if (param6 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final static String decodeCp1252Bytes(byte[] param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String stackIn_1_0 = null;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -122 % ((18 - param1) / 45);
          stackIn_1_0 = ArchiveShutdownAndResponseSupport.decodeCp1252String(param0, param0.length, 94, 0);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("be.D(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static ResourceArchive openConfiguredResourceArchive(boolean param0, boolean param1, int param2, int param3, boolean param4) {
        if (param2 != 13271) {
          byte[] var6 = (byte[]) null;
          TextLineMetrics.writeEncryptedAccountPayload((PacketBuffer) null, (java.math.BigInteger) null, -19, 70, -21, (java.math.BigInteger) null, (byte[]) null);
        }
        return CheckboxWidget.openCachedResourceArchive(false, param3, param4, param1, !param0 ? 0 : 1, 50);
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_a = param0;
        this.field_c = new int[1 + param2];
        this.field_f = param1;
    }

    static {
        field_b = Math.atan2(0.0, 1.0);
        field_e = "Email (Login):";
    }
}
