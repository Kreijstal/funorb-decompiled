/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HighscoreSubmissionQueue {
    static int field_b;
    static IntrusiveDeque field_a;
    static String field_c;

    final static void writeHybridEncryptedPayload(java.math.BigInteger param0, int param1, byte[] param2, PacketBuffer param3, int param4, java.math.BigInteger param5, int param6) {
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
        var10 = DungeonAssault.field_K;
        try {
          var7_int = ArchiveLoadQueue.alignLengthToEightBytes(param1, 18605);
          if (ClientSecureRandomState.field_g == null) {
            ClientSecureRandomState.field_g = new java.security.SecureRandom();
          }
          var13 = new int[4];
          var12 = var13;
          var8 = var12;
          if (param4 != 5471) {
            field_a = (IntrusiveDeque) null;
          }
          for (var9 = 0; var9 < 4; var9++) {
            var8[var9] = ClientSecureRandomState.field_g.nextInt();
          }
          if (null == IntrusiveNodeHashTable.field_b ||
            !(IntrusiveNodeHashTable.field_b.payload.length >= var7_int)) {
            IntrusiveNodeHashTable.field_b = new PacketBuffer(var7_int);
          }
          IntrusiveNodeHashTable.field_b.position = 0;
          IntrusiveNodeHashTable.field_b.writeBytes(param2, 1, param1, param6);
          IntrusiveNodeHashTable.field_b.padWithZeros(param4 - 5468, var7_int);
          IntrusiveNodeHashTable.field_b.encryptXtea(var13, true);
          if (RaidMusicPlayback.field_d == null ||
            !(RaidMusicPlayback.field_d.payload.length >= 100)) {
            RaidMusicPlayback.field_d = new PacketBuffer(100);
          }
          RaidMusicPlayback.field_d.position = 0;
          RaidMusicPlayback.field_d.writeByte(6, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            RaidMusicPlayback.field_d.writeInt((byte) 63, var13[var11]);
            var11++;
          }
          RaidMusicPlayback.field_d.writeShort(param1, param4 ^ -5422);
          RaidMusicPlayback.field_d.applyRsa(param0, 2, param5);
          param3.writeBytes(RaidMusicPlayback.field_d.payload, 1, RaidMusicPlayback.field_d.position, 0);
          param3.writeBytes(IntrusiveNodeHashTable.field_b.payload, param4 ^ 5470, IntrusiveNodeHashTable.field_b.position, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_23_0 = var7;
          stackIn_23_1 = new StringBuilder().append("cb.A(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          stackIn_26_1 = ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_27_2 = "null";
          } else {
            stackIn_27_2 = "{...}";
          }
          stackIn_29_1 = ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',');
          if (param3 == null) {
            stackIn_30_2 = "null";
          } else {
            stackIn_30_2 = "{...}";
          }
          stackIn_32_1 = ((StringBuilder) (Object) stackIn_29_1).append(stackIn_30_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_33_2 = "null";
          } else {
            stackIn_33_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_32_1).append(stackIn_33_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 27525) {
          field_c = (String) null;
        }
        field_c = null;
    }

    static {
        field_a = new IntrusiveDeque();
        field_c = "Rot Worms";
    }
}
