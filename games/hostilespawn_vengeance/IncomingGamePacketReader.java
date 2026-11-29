/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IncomingGamePacketReader {
    static ResourceArchive field_a;
    static RgbSprite field_b;

    public static void clearStaticReferences(byte param0) {
        if (param0 != 69) {
          field_b = (RgbSprite) null;
        }
        field_a = null;
        field_b = null;
    }

    final static boolean pollIncomingGamePacket(int param0, int[] param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_40_0 = null;
        StringBuilder stackIn_40_1 = null;
        String stackIn_41_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedPacket var4_ref_ei = null;
        int var4 = 0;
        DelayedPacket var5 = null;
        int var7 = 0;
        var7 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (MouseInput.field_d != HuffmanDecoder.field_a) {
            return false;
          }
          var2_long = CorrectedClientClock.correctedCurrentTimeMillis((byte) 80);
          if (LoginCredentialKind.field_b != 0 &&
            GamePacketOpcodeAndMissionText.field_a < 0) {
            var4_ref_ei = (DelayedPacket) (Bzip2State.field_u.beginForward(-69));
            if (var4_ref_ei != null &&
              var4_ref_ei.field_j < var2_long) {
              var4_ref_ei.unlink(-115);
              PendingScoreSubmission.field_q = var4_ref_ei.field_r.length;
              AsyncUrlDownload.field_g.field_i = 0;
              for (var5_int = 0; var5_int < PendingScoreSubmission.field_q; var5_int++) {
                AsyncUrlDownload.field_g.field_n[var5_int] = var4_ref_ei.field_r[var5_int];
              }
              DebouncedFieldValidator.field_f = ArchiveRequest.field_u;
              ArchiveRequest.field_u = PendingIntegerRecordUpdate.field_o;
              PendingIntegerRecordUpdate.field_o = ImageProducerRasterBuffer.field_k;
              ImageProducerRasterBuffer.field_k = var4_ref_ei.field_s;
              return true;
            }
          }
          if (param0 != 23278) {
            return true;
          }
          while (true) {
            if (GamePacketOpcodeAndMissionText.field_a < 0) {
              AsyncUrlDownload.field_g.field_i = 0;
              if (!GameMenuController.readPendingGameSocketBytes((byte) 33, 1)) {
                return false;
              }
              GamePacketOpcodeAndMissionText.field_a = AsyncUrlDownload.field_g.readCipheredByte(param0 - 23214);
              AsyncUrlDownload.field_g.field_i = 0;
              PendingScoreSubmission.field_q = param1[GamePacketOpcodeAndMissionText.field_a];
            }
            if (!ClientAwtAndPacketSupport.readPendingGamePacketPayload(13372)) {
              return false;
            }
            if (LoginCredentialKind.field_b == 0) {
              DebouncedFieldValidator.field_f = ArchiveRequest.field_u;
              ArchiveRequest.field_u = PendingIntegerRecordUpdate.field_o;
              PendingIntegerRecordUpdate.field_o = ImageProducerRasterBuffer.field_k;
              ImageProducerRasterBuffer.field_k = GamePacketOpcodeAndMissionText.field_a;
              GamePacketOpcodeAndMissionText.field_a = -1;
              return true;
            }
            var4 = LoginCredentialKind.field_b;
            if (RasterAndKeyboardOperations.field_a != 0.0) {
              var4 = (int)((double)var4 + AccountNameAndMenuSupport.field_b.nextGaussian() * RasterAndKeyboardOperations.field_a);
              if (0 > var4) {
                var4 = 0;
              }
            }
            var5 = new DelayedPacket(var2_long + (long)var4, GamePacketOpcodeAndMissionText.field_a, new byte[PendingScoreSubmission.field_q]);
            for (var6 = 0; PendingScoreSubmission.field_q > var6; var6++) {
              var5.field_r[var6] = AsyncUrlDownload.field_g.field_n[var6];
            }
            Bzip2State.field_u.addLast(var5, 111);
            GamePacketOpcodeAndMissionText.field_a = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_40_0 = var2;
          stackIn_40_1 = new StringBuilder().append("wd.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_41_2 = "null";
          } else {
            stackIn_41_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_40_0), ((StringBuilder) (Object) stackIn_40_1).append(stackIn_41_2).append(')').toString());
        }
    }

    static {
    }
}
