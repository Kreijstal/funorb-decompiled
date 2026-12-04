/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RoomPlayerListAndSpriteSupport {
    static String field_c;
    static int field_a;
    static AccountRegistrationPanel field_b;
    static ScrollableWidgetPane field_d;

    final static void configureNoticeFrameStyles(int param0, NineSliceFrame param1, int param2, int param3, int param4, NineSliceFrame param5) {
        try {
          WeightedCacheEntry.field_z = param3;
          MusicPatch.field_z = param4;
          MusicPatchEnvelope.field_l = param0;
          MusicPatchEnvelope.field_i = param5;
          StatefulWidgetRenderer.field_v = param1;
          if (param2 != 1516482162) {
            field_a = -77;
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "vd.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    final static void decodePlayerResultStatistics(PacketBuffer param0, int param1) {
        int var2_int = 0;
        int var2_intLifetime1;
        int var2_intLifetime2;
        try {
          ValidatedTextField.field_U = param0.readUnsignedShort((byte) -11) << 5;
          if (param1 != 11591) {
            NineSliceFrame var3 = (NineSliceFrame) null;
            RoomPlayerListAndSpriteSupport.configureNoticeFrameStyles(-51, (NineSliceFrame) null, 54, -38, -24, (NineSliceFrame) null);
          }
          var2_int = param0.readUnsignedByte(-11);
          DateInputWidget.field_E = (var2_int & 7) << 18;
          ValidatedTextField.field_U = ValidatedTextField.field_U + (var2_int >> 3);
          DateInputWidget.field_E = DateInputWidget.field_E + (param0.readUnsignedShort((byte) -11) << 2);
          var2_intLifetime1 = param0.readUnsignedByte(-11);
          DateInputWidget.field_E = DateInputWidget.field_E + (var2_intLifetime1 >> 6);
          DisplacementTextureFilter.field_z = (var2_intLifetime1 & 63) << 15;
          DisplacementTextureFilter.field_z = DisplacementTextureFilter.field_z + (param0.readUnsignedByte(-11) << 7);
          var2_intLifetime2 = param0.readUnsignedByte(-11);
          EditableTextField.field_P = var2_intLifetime2 << 16 & 65536;
          DisplacementTextureFilter.field_z = DisplacementTextureFilter.field_z + (var2_intLifetime2 >> 1);
          EditableTextField.field_P = EditableTextField.field_P + param0.readUnsignedShort((byte) -11);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "vd.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static Sprite[] createRgbSpritesFromDecodedSheet(byte param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = Vertigo2.field_L ? 1 : 0;
        Sprite[] var1 = new Sprite[RetryAndFullscreenState.field_m];
        if (param0 == 76) {
          for (var2 = 0; RetryAndFullscreenState.field_m > var2; var2++) {
            var3 = SpriteWidthsAndLobbySetup.field_c[var2] * CampaignScoreSubmission.field_w[var2];
            var4 = SlopeMagnitudeTextureFilter.field_y[var2];
            var5 = new int[var3];
            for (var6 = 0; var3 > var6; var6++) {
              var5[var6] = ChatHistoryAndClientUi.field_c[PlayerContextMenu.bitwiseAnd((int) var4[var6], 255)];
            }
            var1[var2] = new Sprite(BirthDateChatEnableForm.field_M, DisplayNameSuggestionSupport.field_c, LobbyLayoutAndPacketState.field_a[var2], SpriteOffsetsAndLobbyNotice.field_a[var2], SpriteWidthsAndLobbySetup.field_c[var2], CampaignScoreSubmission.field_w[var2], var5);
          }
          FixedCapacityNodeCache.clearDecodedSpriteScratch((byte) 60);
          return var1;
        }
        return (Sprite[]) null;
    }

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_c = null;
        int var1 = 1 / ((param0 + 56) / 56);
        field_b = null;
    }

    static {
        field_c = "Loading fonts";
    }
}
