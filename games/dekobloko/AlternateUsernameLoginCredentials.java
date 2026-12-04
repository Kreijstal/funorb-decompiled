/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateUsernameLoginCredentials extends UsernameLoginCredentials {
    static String stringState0436;
    static String stringState0437;
    static int integerState0595;
    static RawSound rawSoundState0018;
    static IconLabelWidget[][] sceneWidgetPart009ArrayArrayState0001;
    static int integerState0596;
    static volatile int integerState0597;
    static float[] floatArrayState0002;

    final static SceneWidget getCurrentGamePlayerRowsWidget(int integerArgument1) {
        if (integerArgument1 != 5) {
          return (SceneWidget) null;
        }
        return ValidationStatus.sceneWidgetPart008State0006.sceneWidgetState0090;
    }

    final static void sendCurrentLobbyGameOptionUpdate(int integerArgument1, int integerArgument2) {
        int integerLocal1 = 0;
        CipherPacketBuffer cipherPacketBufferLocal2 = SocketFactory.cipherPacketBufferState0002;
        int integerLocal3;
        cipherPacketBufferLocal2.writeCipheredByte(integerArgument1, -4);
        cipherPacketBufferLocal2.position = cipherPacketBufferLocal2.position + 1;
        int integerLocal4 = cipherPacketBufferLocal2.position;
        cipherPacketBufferLocal2.writeByte(true, 5);
        cipherPacketBufferLocal2.writeByte(true, AccountValidationResult.sceneWidgetPart013State0001.integerState0840);
        if (integerArgument2 == 1850462342) {
          integerLocal1 = (AccountValidationResult.sceneWidgetPart013State0001.integerState0845 << 6) + AccountValidationResult.sceneWidgetPart013State0001.integerState0842;
          cipherPacketBufferLocal2.writeByte(true, integerLocal1);
          cipherPacketBufferLocal2.writeBytes(false, AccountValidationResult.sceneWidgetPart013State0001.byteArrayState0032.length, AccountValidationResult.sceneWidgetPart013State0001.byteArrayState0032, 0);
          cipherPacketBufferLocal2.writeLengthByte(cipherPacketBufferLocal2.position - integerLocal4, true);
          return;
        }
        AlternateUsernameLoginCredentials.clearLobbyOptionControlReferences(-25);
        integerLocal3 = (AccountValidationResult.sceneWidgetPart013State0001.integerState0845 << 6) + AccountValidationResult.sceneWidgetPart013State0001.integerState0842;
        cipherPacketBufferLocal2.writeByte(true, integerLocal3);
        cipherPacketBufferLocal2.writeBytes(false, AccountValidationResult.sceneWidgetPart013State0001.byteArrayState0032.length, AccountValidationResult.sceneWidgetPart013State0001.byteArrayState0032, 0);
        cipherPacketBufferLocal2.writeLengthByte(cipherPacketBufferLocal2.position - integerLocal4, true);
    }

    public static void clearLobbyOptionControlReferences(int integerArgument1) {
        if (integerArgument1 == -30349) {
          stringState0437 = null;
          rawSoundState0018 = null;
          floatArrayState0002 = null;
          stringState0436 = null;
          sceneWidgetPart009ArrayArrayState0001 = (IconLabelWidget[][]) null;
          return;
        }
        AlternateUsernameLoginCredentials.sendCurrentLobbyGameOptionUpdate(99, -109);
        stringState0437 = null;
        rawSoundState0018 = null;
        floatArrayState0002 = null;
        stringState0436 = null;
        sceneWidgetPart009ArrayArrayState0001 = (IconLabelWidget[][]) null;
    }

    AlternateUsernameLoginCredentials(long longArgument1, String stringArgument2) {
        super(longArgument1, stringArgument2);
    }

    final LoginCredentialKind getLoginCredentialKind(int integerArgument1) {
        if (integerArgument1 != 18) {
          return (LoginCredentialKind) null;
        }
        return AccountFormSupport.mixedSupport048State0001;
    }

    static {
        stringState0437 = "Stage:";
        stringState0436 = "Waiting for backgrounds";
        floatArrayState0002 = new float[8];
        integerState0597 = 0;
    }
}
