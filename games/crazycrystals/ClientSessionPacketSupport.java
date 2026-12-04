/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientSessionPacketSupport {
    static QuickChatParameterType field_g;
    static String[] field_a;
    static String field_f;
    static RgbSprite field_b;
    static int[] field_c;
    static int field_d;
    static AsyncUrlDownload field_e;

    final static boolean isGameServiceReady(int param0) {
        if (param0 != 100) {
          return false;
        }
        if (null == NameCheckAndPixelEffects.field_f) {
          return false;
        }
        if (!NameCheckAndPixelEffects.field_f.canUseAdaptiveSize(true)) {
          return false;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_e = null;
        field_b = null;
        field_f = null;
        field_c = null;
        field_g = null;
        field_a = null;
        if (param0 >= -70) {
          ClientSessionPacketSupport.isGameServiceReady(110);
        }
    }

    final static void writeHybridEncryptedPayload(int param0, PacketBuffer param1, byte[] param2, java.math.BigInteger param3, int param4, java.math.BigInteger param5, int param6) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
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
        var10 = CrazyCrystals.field_B;
        try {
          var7_int = NetworkGameClient.alignLengthToEightBytes((byte) -113, param4);
          if (null == OffsetEntityTile.field_s) {
            OffsetEntityTile.field_s = new java.security.SecureRandom();
          }
          var13 = new int[param6];
          var12 = var13;
          var8 = var12;
          for (var9 = 0; 4 > var9; var9++) {
            var8[var9] = OffsetEntityTile.field_s.nextInt();
          }
          if (null == LevelCompleteEntrancePhase.field_e ||
            !(LevelCompleteEntrancePhase.field_e.payload.length >= var7_int)) {
            LevelCompleteEntrancePhase.field_e = new PacketBuffer(var7_int);
          }
          LevelCompleteEntrancePhase.field_e.position = 0;
          LevelCompleteEntrancePhase.field_e.writeBytes(param0, param4, 97, param2);
          LevelCompleteEntrancePhase.field_e.padZerosTo((byte) 105, var7_int);
          LevelCompleteEntrancePhase.field_e.encryptXtea(-268435456, var13);
          if (LevelCompleteEntrancePhase.field_g == null ||
            !(LevelCompleteEntrancePhase.field_g.payload.length >= 100)) {
            LevelCompleteEntrancePhase.field_g = new PacketBuffer(100);
          }
          LevelCompleteEntrancePhase.field_g.position = 0;
          LevelCompleteEntrancePhase.field_g.writeByte(true, 10);
          var11 = 0;
          var9Lifetime1 = var11;
          while (var11 < 4) {
            LevelCompleteEntrancePhase.field_g.writeInt(var13[var11], -16384);
            var11++;
          }
          LevelCompleteEntrancePhase.field_g.writeShort(-161478600, param4);
          LevelCompleteEntrancePhase.field_g.applyRsa(param5, param6 - 4, param3);
          param1.writeBytes(0, LevelCompleteEntrancePhase.field_g.position, 90, LevelCompleteEntrancePhase.field_g.payload);
          param1.writeBytes(0, LevelCompleteEntrancePhase.field_e.position, 112, LevelCompleteEntrancePhase.field_e.payload);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_22_0 = var7;
          stackIn_22_1 = new StringBuilder().append("jl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',');
          if (param3 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param6).append(')').toString());
        }
    }

    final static void storeReceivedClientSeed(int param0) {
        try {
          Exception var1 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          if (SaveResultsAndMembershipSupport.field_e != null) {
            try {
              SaveResultsAndMembershipSupport.field_e.seek(0L, -1);
              SaveResultsAndMembershipSupport.field_e.write(126, ConfirmedEmailAvailabilityValidator.field_n.payload, ConfirmedEmailAvailabilityValidator.field_n.position, 24);
              decompiledRegionSelector0 = 0;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              decompiledRegionSelector0 = 1;
            }
            if (decompiledRegionSelector0 == 0) {
              ConfirmedEmailAvailabilityValidator.field_n.position = ConfirmedEmailAvailabilityValidator.field_n.position + 24;
              if (param0 <= 26) {
                field_b = (RgbSprite) null;
              }
              return;
            }
          }
          ConfirmedEmailAvailabilityValidator.field_n.position = ConfirmedEmailAvailabilityValidator.field_n.position + 24;
          if (param0 > 26) {
            return;
          }
          field_b = (RgbSprite) null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_g = new QuickChatParameterType(6, 0, 4, 2);
        field_f = "Waiting for music";
        field_c = new int[]{5, 70, 12, 5, 25};
    }
}
