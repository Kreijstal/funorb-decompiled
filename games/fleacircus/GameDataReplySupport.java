/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameDataReplySupport {
    static int field_d;
    static IndexedSprite field_c;
    static int[] field_a;
    static String[] field_b;

    final static String getDisplayNameCandidateError(CharSequence param0, boolean param1) {
        RuntimeException var2 = null;
        String stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param1) {
            GameDataReplySupport.handleBinarySubmissionResponse(false);
          }
          stackIn_3_0 = DefaultTextWidgetRenderer.getDisplayNameValidationError(param0, false, 0);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("q.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final static ResourceArchive openGameResourceArchive(int param0, int param1) {
        if (param0 != 8192) {
          return (ResourceArchive) null;
        }
        return WeightedLruCache.openCachedResourceArchive(false, param1, false, 1, true, param0 - 8191);
    }

    final static void handleBinarySubmissionResponse(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        PendingBinarySubmission var4_ref_oa = null;
        Object var5 = null;
        int var6 = 0;
        PendingGameDataQuery var9 = null;
        BitPacketBuffer var10 = null;
        byte[] var14 = null;
        var6 = fleas.field_A ? 1 : 0;
        try {
          var10 = AccountRequestState.field_a;
          if (!param0) {
            field_c = (IndexedSprite) null;
          }
          var2 = var10.readUnsignedByte(false);
          if (var2 == 0) {
            var9 = (PendingGameDataQuery) (ByteStorage.field_a.beginForward((byte) 47));
            if (var9 == null) {
              BufferedRandomAccessFile.closeGameSocket(-28354);
              return;
            }
            var4 = var10.readUnsignedByte(false);
            if (var4 != 0) {
              var14 = new byte[var4];
              var10.readBytes(var14, 0, -88, var4);
            } else {
              var5 = null;
            }
            var10.position = var10.position + 4;
            if (var10.verifyCrc32(-124)) {
              var9.unlink(-1);
              return;
            }
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          if (1 != var2) {
            OutgoingPacketState.reportClientError("A1: " + AccountCreationStage.formatPacketDiagnostic(true), (Throwable) null, 0);
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          var3 = var10.readInt((byte) 122);
          var4_ref_oa = (PendingBinarySubmission) (GameLoginRequestState.field_d.beginForward((byte) 47));
          while (var4_ref_oa != null) {
            if (var3 != var4_ref_oa.field_i) {
              var4_ref_oa = (PendingBinarySubmission) (GameLoginRequestState.field_d.nextForward((byte) -105));
              continue;
            }
            break;
          }
          if (var4_ref_oa == null) {
            BufferedRandomAccessFile.closeGameSocket(-28354);
            return;
          }
          var4_ref_oa.unlink(-1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1), "q.D(" + param0 + ')');
        }
    }

    public static void clearGameDataSupportReferences(byte param0) {
        field_b = null;
        field_a = null;
        if (param0 != -127) {
          GameDataReplySupport.openGameResourceArchive(30, 25);
          field_c = null;
          return;
        }
        field_c = null;
    }

    static {
        field_a = new int[8192];
        field_b = new String[]{"All scores", "My scores", "Best each"};
    }
}
