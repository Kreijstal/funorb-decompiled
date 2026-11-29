/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginRequestBuilder {
    static int[] field_c;
    static SoundCache field_a;
    static NineSliceSprite field_b;

    final static void buildLoginRequest(LoginCredentials param0, int param1, boolean param2, int param3, boolean param4) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          TextureSampleOperation.field_s[0] = AudioService.field_d.nextInt();
          TextureSampleOperation.field_s[1] = AudioService.field_d.nextInt();
          ContactImpulseSolver.field_c.position = 0;
          TextureSampleOperation.field_s[2] = (int)(PasswordValidator.field_l >> 32);
          TextureSampleOperation.field_s[3] = (int)PasswordValidator.field_l;
          ContactImpulseSolver.field_c.writeInt((byte) 60, TextureSampleOperation.field_s[0]);
          ContactImpulseSolver.field_c.writeInt((byte) 60, TextureSampleOperation.field_s[1]);
          ContactImpulseSolver.field_c.writeInt((byte) 60, TextureSampleOperation.field_s[2]);
          ContactImpulseSolver.field_c.writeInt((byte) 60, TextureSampleOperation.field_s[3]);
          ClientException.appendCachedClientSeed(ContactImpulseSolver.field_c, 24);
          ContactImpulseSolver.field_c.writeShort(param1, 103);
          param0.writeToLoginBuffer(ContactImpulseSolver.field_c, (byte) -71);
          OutgoingPacketState.field_d.position = 0;
          if (param2) {
            OutgoingPacketState.field_d.writeByte(90, 18);
          } else {
            OutgoingPacketState.field_d.writeByte(90, 16);
          }
          OutgoingPacketState.field_d.position = OutgoingPacketState.field_d.position + 2;
          var5_int = OutgoingPacketState.field_d.position;
          if (param3 <= 6) {
            LoginRequestBuilder.setAccountFormAppletMarker((byte) 2);
          }
          OutgoingPacketState.field_d.writeInt((byte) 60, PerlinNoiseTextureOperation.field_w);
          OutgoingPacketState.field_d.writeLong(78, MouseInputHandler.field_f);
          var6 = 0;
          if (SocketConnector.field_b) {
            var6 = var6 | 1;
          }
          if (MaskBlendTextureOperation.field_t) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (null != NormalMapTextureOperation.field_u) {
            var6 = var6 | 16;
          }
          OutgoingPacketState.field_d.writeByte(90, var6);
          var7 = RichTextWidget.readSavedAppletSettings(-124, AppletContextSupport.getCurrentApplet(9));
          if (var7 == null) {
            var7 = "";
          }
          OutgoingPacketState.field_d.writeString((byte) 4, var7);
          if (null != NormalMapTextureOperation.field_u) {
            OutgoingPacketState.field_d.writePrefixedString(NormalMapTextureOperation.field_u, (byte) -72);
          }
          CheckboxWidget.writeEncryptedLoginPayload(ContactImpulseSolver.field_c, FullscreenOverlayInput.field_a, OutgoingPacketState.field_d, RgbSpriteFrameLoader.field_b, -4);
          OutgoingPacketState.field_d.backpatchShortLength(OutgoingPacketState.field_d.position - var5_int, 400369768);
          DropTargetWidgetContainer.flushOutgoingClientPackets((byte) -95, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_25_0 = var5;
          stackIn_25_1 = new StringBuilder().append("id.C(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void setAccountFormAppletMarker(byte param0) {
        ContactRosterEntry.setAppletStartupMarker(AppletContextSupport.getCurrentApplet(9), (byte) -50);
        if (param0 != 57) {
          LoginRequestBuilder.setAccountFormAppletMarker((byte) -1);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_c = null;
        int var1 = -10 % ((param0 + 17) / 54);
        field_a = null;
    }

    static {
    }
}
