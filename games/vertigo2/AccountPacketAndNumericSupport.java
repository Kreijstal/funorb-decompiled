/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountPacketAndNumericSupport {
    static int[] field_g;
    static String field_c;
    Archive field_i;
    String field_a;
    String field_e;
    static int field_d;
    String field_f;
    static ArgbSprite field_h;
    int field_b;

    final static void writeEncryptedAccountPayload(java.math.BigInteger param0, java.math.BigInteger param1, byte[] param2, int param3, int param4, byte param5, PacketBuffer param6) {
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
        int var11 = 0;
        int[] var12 = null;
        int[] var13 = null;
        int var9Lifetime1;
        var10 = Vertigo2.field_L ? 1 : 0;
        try {
          var7_int = FaceNormal.alignLengthToEightBytes(param4, param5 - 25412);
          if (null == ModalDialogHost.field_O) {
            ModalDialogHost.field_O = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = ModalDialogHost.field_O.nextInt();
          }
          if (param5 != 63) {
            field_g = (int[]) null;
          }
          if (null == LobbyPreviewResources.field_b ||
            !(LobbyPreviewResources.field_b.payload.length >= var7_int)) {
            LobbyPreviewResources.field_b = new PacketBuffer(var7_int);
          }
          LobbyPreviewResources.field_b.position = 0;
          LobbyPreviewResources.field_b.writeBytes(param3, param5 ^ -10149, param2, param4);
          LobbyPreviewResources.field_b.padWithZerosToPosition(var7_int, 2);
          LobbyPreviewResources.field_b.encryptXtea(var13, -12257);
          if (null == QuickChatAndRotationSupport.field_b ||
            !(100 <= QuickChatAndRotationSupport.field_b.payload.length)) {
            QuickChatAndRotationSupport.field_b = new PacketBuffer(100);
          }
          QuickChatAndRotationSupport.field_b.position = 0;
          QuickChatAndRotationSupport.field_b.writeByte(10, 79);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            QuickChatAndRotationSupport.field_b.writeInt(var13[var11], 0);
            var11++;
          }
          QuickChatAndRotationSupport.field_b.writeShort(param4, param5 - 1846);
          QuickChatAndRotationSupport.field_b.writeRsaBlock(param0, param1, 9157);
          param6.writeBytes(0, -10140, QuickChatAndRotationSupport.field_b.payload, QuickChatAndRotationSupport.field_b.position);
          param6.writeBytes(0, param5 - 10203, LobbyPreviewResources.field_b.payload, LobbyPreviewResources.field_b.position);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("qp.C(");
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
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param2 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',');
          if (param6 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(')').toString());
        }
    }

    final static int roundUpPowerOfTwo(int param0, int param1) {
        param0--;
        if (param1 < 47) {
          AccountPacketAndNumericSupport.roundUpPowerOfTwo(-86, 78);
        }
        param0 = param0 | param0 >>> 1;
        param0 = param0 | param0 >>> 2;
        param0 = param0 | param0 >>> 4;
        param0 = param0 | param0 >>> 8;
        param0 = param0 | param0 >>> 16;
        return param0 + 1;
    }

    public static void clearSharedCacheAndText(int param0) {
        field_g = null;
        field_c = null;
        if (param0 != -19721) {
          AccountPacketAndNumericSupport.roundUpPowerOfTwo(52, -56);
        }
        field_h = null;
    }

    private AccountPacketAndNumericSupport() throws Throwable {
        throw new Error();
    }

    static {
        field_c = "Sorry, you were removed from the game you were in. This can happen if you are disconnected for too long or if the server is updated.";
    }
}
