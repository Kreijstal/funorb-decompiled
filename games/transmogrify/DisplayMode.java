/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DisplayMode {
    static String field_c;
    int field_a;
    int field_b;
    int field_e;
    int field_d;

    final static void writeQueuedPayloadPacket(int param0, QueuedPayloadRequest param1, int param2) {
        BitPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = LoginPanel.field_D;
          BitPacketBuffer var3 = var6;
          var6.writeCipheredByte(false, param0);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(6389, 1);
          if (null != param1.field_k) {
            var6.writeByte(6389, param1.field_k.length);
            var6.writeBytes((byte) -65, param1.field_k, param1.field_k.length, 0);
          } else {
            var6.writeByte(6389, 0);
          }
          var6.appendCrc32(var4, param2 ^ -1323322296);
          if (param2 != 0) {
            QueuedPayloadRequest var5 = (QueuedPayloadRequest) null;
            DisplayMode.writeQueuedPayloadPacket(-41, (QueuedPayloadRequest) null, 68);
          }
          var6.position = var6.position - 4;
          param1.field_j = var6.readInt((byte) -121);
          var6.backpatchByteLength((byte) -42, -var4 + var6.position);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "nb.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -24 % ((param0 + 46) / 43);
        field_c = null;
    }

    final static SoftwareMesh decodeLogoMesh(boolean param0, BitPacketBuffer param1) {
        int var7 = 0;
        SoftwareMesh stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        SoftwareMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var2_int = param1.readBits(8, 1522829539);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          if (!param0) {
            field_c = (String) null;
          }
          var3 = NodeHashTableIterator.readBooleanBit(-1, param1) ? 1 : 0;
          var4 = NodeHashTableIterator.readBooleanBit(-1, param1) ? 1 : 0;
          var5 = new SoftwareMesh();
          var5.field_M = (short)param1.readBits(16, 1522829539);
          var5.field_v = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_v, 256, 16, param1);
          var5.field_d = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_d, 256, 16, param1);
          var5.field_B = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_B, 256, 16, param1);
          var5.field_C = (short)param1.readBits(16, 1522829539);
          var5.field_o = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_o, 256, 16, param1);
          var5.field_s = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_s, 256, 16, param1);
          var5.field_G = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_G, 256, 16, param1);
          if (var3 != 0) {
            var5.field_l = (short)param1.readBits(16, 1522829539);
            var5.field_e = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_e, 256, 16, param1);
            var5.field_F = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_F, 256, 16, param1);
            var5.field_L = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_L, 256, 16, param1);
            var5.field_b = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_b, 256, 16, param1);
            var5.field_n = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_n, 256, 16, param1);
            var5.field_J = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_J, 256, 16, param1);
          }
          if (var4 != 0) {
            param1.readBits(16, 1522829539);
            var5.field_N = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_N, 256, 16, param1);
            var5.field_H = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_H, 256, 16, param1);
            var5.field_h = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_h, 256, 16, param1);
            var5.field_A = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_A, 256, 16, param1);
            var5.field_r = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_r, 256, 16, param1);
          }
          if (NodeHashTableIterator.readBooleanBit(-1, param1)) {
            var5.field_f = AccountInputAndLoginState.readDeltaEncodedShortArray(var5.field_f, 256, 16, param1);
          }
          if (NodeHashTableIterator.readBooleanBit(-1, param1)) {
            var5.field_y = ByteStorage.readDeltaEncodedByteArray(-39, param1, var5.field_y, 16);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_y.length; var7++) {
              if (var6 < (var5.field_y[var7] & 255)) {
                var6 = var5.field_y[var7] & 255;
              }
            }
            if (0 != var6) {
              var5.field_w = (byte)(var6 + 1);
            } else {
              var5.field_y = null;
            }
          }
          stackIn_24_0 = var5;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("nb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    static {
        field_c = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
    }
}
