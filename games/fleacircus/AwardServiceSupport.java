/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AwardServiceSupport {
    static String field_c;
    static IntrusiveDeque field_e;
    static String field_a;
    static int field_b;
    static int[] field_d;

    final static void handleAwardServiceResponse(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var10 = null;
        int[] var11 = null;
        AchievementUnlockRequest var12 = null;
        BitPacketBuffer var13 = null;
        AwardListRequest var14 = null;
        int[] var15 = null;
        Object var16 = null;
        AwardListRequest var16_ref = null;
        int[] var17 = null;
        var16 = null;
        var8 = fleas.field_A ? 1 : 0;
        try {
          var13 = AccountRequestState.field_a;
          if (param0 != -36) {
            field_c = (String) null;
          }
          var2 = var13.readUnsignedByte(false);
          if (var2 == 0) {
            var11 = ContextualRuntimeException.createAwardResultArray((byte) -112);
            var17 = var11;
            var15 = var17;
            var3 = var15;
            var10 = var11;
            var4 = var10;
            var5 = var13;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(false);
            for (var7 = 0; var6 > var7; var7++) {
              var10[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) -114);
            }
            var16_ref = (AwardListRequest) (EmailLoginCredentials.field_i.beginForward((byte) 47));
            if (var16_ref == null) {
              BufferedRandomAccessFile.closeGameSocket(-28354);
              return;
            }
            var16_ref.field_n = true;
            var16_ref.field_k = var17[0];
            var16_ref.field_i = var3;
            var16_ref.unlink(-1);
            return;
          }
          if (var2 == 1) {
            var12 = (AchievementUnlockRequest) (SecondaryNodeQueue.field_e.beginForward((byte) 47));
            if (var12 != null) {
              var12.unlink(-1);
              return;
            }
            BufferedRandomAccessFile.closeGameSocket(param0 ^ 28386);
            return;
          }
          if (var2 != 2) {
            OutgoingPacketState.reportClientError("A1: " + AccountCreationStage.formatPacketDiagnostic(true), (Throwable) null, 0);
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          var14 = (AwardListRequest) (EmailLoginCredentials.field_i.beginForward((byte) 47));
          if (var14 == null) {
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          var14.field_i = ContextualRuntimeException.createAwardResultArray((byte) -121);
          var14.field_n = true;
          var14.field_k = var14.field_i[0];
          var14.unlink(-1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "cl.A(" + param0 + ')');
        }
    }

    public static void clearAwardServiceStaticReferences(int param0) {
        if (param0 == -2) {
          field_d = null;
          field_a = null;
          field_c = null;
          field_e = null;
          return;
        }
        AwardServiceSupport.handleAwardServiceResponse((byte) -43);
        field_d = null;
        field_a = null;
        field_c = null;
        field_e = null;
    }

    static {
        field_c = "They cannot be directly removed, so be careful where you put them!";
        field_d = new int[40];
        field_b = -1;
    }
}
