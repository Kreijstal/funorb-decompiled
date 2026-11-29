/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskArchiveRequest extends ArchiveRequest {
    byte[] field_p;
    SectorCacheStore field_t;
    static EmailValidationError field_s;
    static int[] field_u;
    int field_q;
    static int[] field_v;
    static ModalDialogHost field_o;
    static int field_r;

    final byte[] getData(int param0) {
        if (this.field_j) {
          throw new RuntimeException();
        }
        int var2 = -15 / ((25 - param0) / 41);
        return this.field_p;
    }

    final static ChatMessage readChatMessage(boolean param0, int param1) {
        boolean stackIn_3_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_25_0 = null;
        Throwable decompiledCaughtException = null;
        GamePacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        GamePacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = MonkeyPuzzle2.field_F ? 1 : 0;
        var8 = MonkeyPuzzle2.field_D;
        var2 = var8;
        var3 = var8.readUnsignedByte((byte) 114);
        stackIn_3_0 = ((128 & var3) != 0);
        DisplayMode.field_j = stackIn_3_0;
        ArchiveConnectionSupport.field_c = var3 & 127;
        if (param1 != 0) {
          DiskArchiveRequest.getRememberedLoginMethods(78);
        }
        PcmResampler.field_c = var8.readUnsignedByte((byte) 114);
        NetworkGameClient.field_z = var8.readLong(66);
        if (2 == ArchiveConnectionSupport.field_c) {
          AccountNameEncodingAndStartupState.field_b = var8.readUnsignedShort(param1 + 17277);
          ArchiveSourceManager.field_b = var8.readUnsignedMedium((byte) 115);
        } else {
          AccountNameEncodingAndStartupState.field_b = 0;
          ArchiveSourceManager.field_b = 0;
        }
        stackIn_11_0 = (var8.readUnsignedByte((byte) 114) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        UnderlinedLinkPainter.field_h = var8.readString(-1);
        if (var4 != 0) {
          ReflectionCheckRequest.field_h = var8.readString(-1);
        } else {
          ReflectionCheckRequest.field_h = UnderlinedLinkPainter.field_h;
        }
        if (ArchiveConnectionSupport.field_c == 1) {
          var8.readUnsignedShort(17277);
          var8.readString(-1);
        } else {
          if (ArchiveConnectionSupport.field_c == 4) {
            var8.readUnsignedShort(17277);
            var8.readString(-1);
          }
        }
        if (!param0) {
          AwtRasterBuffer.field_h = CompressedChatTextSupport.readHuffmanCompressedText((byte) 90, var8, 80);
          QuickChatPhraseArchive.field_e = null;
          return new ChatMessage(param0);
        }
        var5 = var8.readUnsignedShort(17277);
        try {
          var9 = GzipDecompressor.field_a.getPhrase(var5, param1 ^ -32769);
          AwtRasterBuffer.field_h = var9.getPhrasePreviewText((byte) -54);
          if (!ReflectionCheckRequest.field_h.equals(HighscoreAndMeshSupport.field_e)) {
            stackIn_25_0 = var9.field_q;
          } else {
            stackIn_25_0 = null;
          }
          QuickChatPhraseArchive.field_e = stackIn_25_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          GameMenuPage.reportClientError("CC1", (byte) 123, (Throwable) ((Object) var6));
          AwtRasterBuffer.field_h = null;
          QuickChatPhraseArchive.field_e = null;
          return new ChatMessage(param0);
        }
        return new ChatMessage(param0);
    }

    final static RememberedLoginMethod[] getRememberedLoginMethods(int param0) {
        if (param0 == 0) {
          return new RememberedLoginMethod[]{ViewportSizingController.field_l, ArchiveRetryAndInputState.field_d, RasterStateSnapshot.field_k};
        }
        field_v = (int[]) null;
        return new RememberedLoginMethod[]{ViewportSizingController.field_l, ArchiveRetryAndInputState.field_d, RasterStateSnapshot.field_k};
    }

    public static void clearClientResourceStatics(byte param0) {
        if (param0 == 20) {
          field_v = null;
          field_s = null;
          field_o = null;
          field_u = null;
          return;
        }
        DiskArchiveRequest.getRememberedLoginMethods(-27);
        field_v = null;
        field_s = null;
        field_o = null;
        field_u = null;
    }

    final int getProgressPercent(boolean param0) {
        if (!param0) {
          DiskArchiveRequest.getRememberedLoginMethods(-82);
          if (!this.field_j) {
            return 100;
          }
          return 0;
        }
        if (!this.field_j) {
          return 100;
        }
        return 0;
    }

    DiskArchiveRequest() {
    }

    static {
        field_u = new int[4];
        field_v = new int[5];
        field_s = new EmailValidationError();
        field_r = 0;
    }
}
