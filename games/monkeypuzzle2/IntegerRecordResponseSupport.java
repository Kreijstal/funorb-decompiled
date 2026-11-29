/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntegerRecordResponseSupport {
    static String field_a;

    public static void clearStaticReferences(int param0) {
        int var1 = 112 / ((param0 - 69) / 54);
        field_a = null;
    }

    final static void storeReceivedClientSeed(int param0) {
        try {
          Exception var1 = null;
          Throwable decompiledCaughtException = null;
          if (null != MonkeyPuzzleGame.field_D) {
            try {
              MonkeyPuzzleGame.field_D.seek((byte) 89, 0L);
              MonkeyPuzzleGame.field_D.write(MonkeyPuzzle2.field_D.payload, MonkeyPuzzle2.field_D.position, (byte) 34, 24);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var1 = (Exception) (Object) decompiledCaughtException;
              MonkeyPuzzle2.field_D.position = MonkeyPuzzle2.field_D.position + 24;
              if (param0 == -594181854) {
                return;
              }
              IntegerRecordResponseSupport.storeReceivedClientSeed(-122);
              return;
            }
          }
          MonkeyPuzzle2.field_D.position = MonkeyPuzzle2.field_D.position + 24;
          if (param0 != -594181854) {
            IntegerRecordResponseSupport.storeReceivedClientSeed(-122);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void handleIntegerRecordResponse(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        PendingIntegerArrayRead var4_ref_bk = null;
        PendingIntegerRecordWrite var5 = null;
        int var5_int = 0;
        int[] var6 = null;
        int var8 = 0;
        GamePacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param0 != 8) {
            return;
          }
          var10 = MonkeyPuzzle2.field_D;
          var2 = var10.readUnsignedByte((byte) 114);
          var3 = var10.readUnsignedByte((byte) 114);
          if (0 == var2) {
            var4_ref_bk = (PendingIntegerArrayRead) (VineParticle.field_k.beginBackward((byte) -117));
            if (var4_ref_bk == null) {
              PacketBuffer.closeGameSocket(-1);
              return;
            }
            var5_int = -var10.position + TextAccountCredentials.field_f;
            var12 = var4_ref_bk.field_g;
            var11 = var12;
            var6 = var11;
            if (var12.length << 2 < var5_int) {
              var5_int = var12.length << 2;
            }
            for (var7 = 0; var5_int > var7; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var10.readUnsignedByte((byte) 114) << BufferedRandomAccessFile.bitwiseAnd(var7 << 8, 768));
            }
            var4_ref_bk.unlink(-19822);
            return;
          }
          if (1 != var2) {
            GameMenuPage.reportClientError("LR1: " + IndexedSpriteState.formatIncomingPacketDiagnostic((byte) -128), (byte) 118, (Throwable) null);
            PacketBuffer.closeGameSocket(-1);
            return;
          }
          var4 = var10.readSignedSmart(-129);
          var5 = (PendingIntegerRecordWrite) (ProgressMarkerRequest.field_l.beginBackward((byte) -117));
          while (var5 != null) {
            if (var5.field_e != var3 ||
              var5.field_f != var4) {
              var5 = (PendingIntegerRecordWrite) (ProgressMarkerRequest.field_l.nextBackward((byte) 63));
              continue;
            }
            break;
          }
          if (var5 != null) {
            var5.unlink(param0 - 19830);
            return;
          }
          PacketBuffer.closeGameSocket(-1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "gd.A(" + param0 + ')');
        }
    }

    static {
        field_a = "Unpacking graphics";
    }
}
