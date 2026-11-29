/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TypeZeroEncodedNameCredentials extends EncodedNameCredentials {
    static RgbSprite field_p;

    TypeZeroEncodedNameCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final static void writeReadyReflectionReplies(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        CipherPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0 != 8) {
            field_p = (RgbSprite) null;
          }
          var1 = AccountRequestIdentifier.field_b;
          while (QuickChatPhraseArchive.isReflectionResponseReady(24501)) {
            var1.writeCipheredByte(19319, 8);
            fieldTemp$0 = var1.field_i + 1;
            var1.field_i = var1.field_i + 1;
            var2 = fieldTemp$0;
            AccountSessionSnapshot.writeReflectionCheckResponse(var1, (byte) -111);
            AccountRequestIdentifier.field_b.patchByteLength(-var2 + var1.field_i, -19720);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1_ref), "vk.D(" + param0 + ')');
        }
    }

    final LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          this.getCredentialKind(false);
          return GameMenuController.field_i;
        }
        return GameMenuController.field_i;
    }

    public static void clearStaticReferences(int param0) {
        field_p = null;
        int var1 = 117 / ((72 - param0) / 52);
    }

    static {
    }
}
