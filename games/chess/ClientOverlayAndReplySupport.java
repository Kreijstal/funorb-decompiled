/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientOverlayAndReplySupport {
    static LobbyWidget field_f;
    static SoftwareModelMesh[] field_c;
    static BinaryBitmapFont field_d;
    static BinaryBitmapFont field_b;
    static ResourceArchive field_e;
    static BufferedSocket field_a;

    final static void sendReadyReflectionCheckReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = Chess.field_G;
        try {
          if (param0 != 8) {
            field_e = (ResourceArchive) null;
          }
          var1 = EditableTextField.field_U;
          while (LobbyWidget.isFirstReflectionCheckReady(param0 + 2147483639)) {
            var1.writeCipheredByte(8, -65);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            ChessScreenTransitionSupport.writeReflectionCheckResults(var1, (byte) 67);
            EditableTextField.field_U.backpatchByteLength(var1.position - var2, -1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1_ref), "jj.C(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        if (param0 != 7) {
          return;
        }
        field_c = null;
        field_a = null;
        field_e = null;
        field_b = null;
        field_d = null;
    }

    final static boolean isQuickChatOverlayOpen(int param0) {
        if (param0 != 7) {
          field_c = (SoftwareModelMesh[]) null;
          if (ChessReplayButton.field_x == null) {
            return MusicVolumeAndChatState.field_c ? true : false;
          }
          return true;
        }
        if (ChessReplayButton.field_x != null) {
          return true;
        }
        if (!MusicVolumeAndChatState.field_c) {
          return false;
        }
        return true;
    }

    final static boolean canUseAdaptiveDisplaySize(int param0) {
        int var1 = -103 / ((75 - param0) / 42);
        if (ProgressDialog.field_gb == null) {
          return false;
        }
        if (ProgressDialog.field_gb.canUseAdaptiveSize(-1)) {
          return true;
        }
        return false;
    }

    static {
        field_c = new SoftwareModelMesh[7];
    }
}
