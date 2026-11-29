/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlternateUsernameLoginCredentials extends UsernameLoginCredentials {
    static IntrusiveDeque field_h;
    static String field_i;
    static String field_f;
    static AccountServiceResult field_j;
    static int field_g;

    final LoginCredentialType getCredentialType(int param0) {
        if (param0 < 30) {
          field_h = (IntrusiveDeque) null;
        }
        return FullscreenAndAccountMenuResources.field_a;
    }

    final static int advanceAccountChangeHandshake(int param0, int param1, boolean param2, String param3, LoginIdentifier param4, LoginIdentifier param5, int param6) {
        int var12 = 0;
        int stackIn_6_0 = 0;
        PacketBuffer stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        String stackIn_12_2 = null;
        PacketBuffer stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        String stackIn_15_2 = null;
        int stackIn_32_0 = 0;
        int stackIn_41_0 = 0;
        int stackIn_50_0 = 0;
        int stackIn_58_0 = 0;
        int stackIn_60_0 = 0;
        RuntimeException stackIn_63_0 = null;
        StringBuilder stackIn_63_1 = null;
        String stackIn_64_2 = null;
        StringBuilder stackIn_66_1 = null;
        String stackIn_67_2 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        String var8 = null;
        int var9 = 0;
        String var9_ref_String = null;
        int var10 = 0;
        String var11_ref_String = null;
        int var11 = 0;
        int var13 = 0;
        String var14 = null;
        CharSequence var15 = null;
        String var11_ref_StringLifetime1;
        String var11_ref_StringLifetime2;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = SolKnight.field_L ? 1 : 0;
        try {
          var14 = param5.getIdentifierText(91);
          if (param6 != -21760) {
            AlternateUsernameLoginCredentials.clearAlternateLoginReferences(122);
          }
          var8 = param4.getIdentifierText(param6 + 21819);
          var11_ref_String = var8;
          var11_ref_StringLifetime1 = var8;
          if (MouseWheelInput.field_d == null &&
            !SaveResultsPromptAndUiResources.pollAccountSocketConnection(false, (byte) -37)) {
            stackIn_6_0 = -1;
            return stackIn_6_0;
          }
          if (PendingScoreSubmission.field_i == AccountRequestState.field_e) {
            NodeHashTableIterator.field_b = null;
            OutgoingPacketAndAccountPromptState.field_c.position = 0;
            if (param3 != null) {
              var9 = 0;
              NetworkArchiveRequest.field_z.position = 0;
              if (param2) {
                var9 = var9 | 1;
              }
              NetworkArchiveRequest.field_z.writeInt(AppletInputAndLoginRandomState.field_i.nextInt(), false);
              NetworkArchiveRequest.field_z.writeInt(AppletInputAndLoginRandomState.field_i.nextInt(), false);
              NetworkArchiveRequest.field_z.writePrefixedString(-1955895016, var14);
              NetworkArchiveRequest.field_z.writePrefixedString(param6 - 1955873256, var8);
              var15 = (CharSequence) ((Object) param3);
              NetworkArchiveRequest.field_z.writePrefixedString(-1955895016, NameSuggestionAndMenuLayoutState.normalizePasswordText(var15, true));
              NetworkArchiveRequest.field_z.writeShort(true, param1);
              NetworkArchiveRequest.field_z.writeByte(-112, param0);
              NetworkArchiveRequest.field_z.writeByte(105, var9);
              OutgoingPacketAndAccountPromptState.field_c.writeByte(-112, 18);
              OutgoingPacketAndAccountPromptState.field_c.position = OutgoingPacketAndAccountPromptState.field_c.position + 2;
              var10 = OutgoingPacketAndAccountPromptState.field_c.position;
              var11_ref_StringLifetime2 = AccountLinkButton.readSavedAppletSettings(false, ContactListEntry.getActiveApplet(-79));
              if (var11_ref_StringLifetime2 == null) {
                var11_ref_StringLifetime2 = "";
              }
              OutgoingPacketAndAccountPromptState.field_c.writeString(var11_ref_StringLifetime2, 0);
              PooledRasterState.writeEncryptedCredentialPayload(NetworkArchiveRequest.field_z, OutgoingPacketAndAccountPromptState.field_c, (byte) 76, IntrusiveDeque.field_d, ConfirmedEmailAvailabilityValidator.field_p);
              OutgoingPacketAndAccountPromptState.field_c.backpatchShortLength(OutgoingPacketAndAccountPromptState.field_c.position - var10, true);
            } else {
              NetworkArchiveRequest.field_z.position = 0;
              NetworkArchiveRequest.field_z.writeInt(AppletInputAndLoginRandomState.field_i.nextInt(), false);
              NetworkArchiveRequest.field_z.writeInt(AppletInputAndLoginRandomState.field_i.nextInt(), false);
              stackIn_11_0 = NetworkArchiveRequest.field_z;
              stackIn_11_1 = -1955895016;
              if (param5.usesEmailIdentifier(true)) {
                stackIn_12_2 = var14;
              } else {
                stackIn_12_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_11_0).writePrefixedString(stackIn_11_1, stackIn_12_2);
              stackIn_14_0 = NetworkArchiveRequest.field_z;
              stackIn_14_1 = -1955895016;
              if (param4.usesEmailIdentifier(true)) {
                stackIn_15_2 = var8;
              } else {
                stackIn_15_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_14_0).writePrefixedString(stackIn_14_1, stackIn_15_2);
              OutgoingPacketAndAccountPromptState.field_c.writeByte(-110, 16);
              OutgoingPacketAndAccountPromptState.field_c.position = OutgoingPacketAndAccountPromptState.field_c.position + 1;
              var9 = OutgoingPacketAndAccountPromptState.field_c.position;
              PooledRasterState.writeEncryptedCredentialPayload(NetworkArchiveRequest.field_z, OutgoingPacketAndAccountPromptState.field_c, (byte) 75, IntrusiveDeque.field_d, ConfirmedEmailAvailabilityValidator.field_p);
              OutgoingPacketAndAccountPromptState.field_c.backpatchByteLength(param6 + 21761, OutgoingPacketAndAccountPromptState.field_c.position - var9);
            }
            AccountFeedbackAndFrameHistory.flushOutgoingPackets(0, -1);
            AccountRequestState.field_e = AccountResponseAndMenuMessages.field_l;
          }
          if (AccountRequestState.field_e == AccountResponseAndMenuMessages.field_l &&
            SpriteBackedWidgetStyle.fillIncomingPacketBuffer(param6 ^ -21696, 1)) {
            var9Lifetime1 = AlphaWidgetContainer.field_N.readUnsignedByte(255);
            AlphaWidgetContainer.field_N.position = 0;
            if (100 <= var9Lifetime1 &&
              var9Lifetime1 <= 105) {
              AccountRequestState.field_e = KeyQueueAndTickInterval.field_e;
              LabeledWidgetContainer.field_O = new String[var9Lifetime1 - 100];
            } else {
              if (var9Lifetime1 == 248) {
                LoginCredentialType.setAppletStartupMarker(ContactListEntry.getActiveApplet(-103), (byte) -79);
                DiskArchiveRequest.field_v = WhirlpoolHasher.field_j;
                ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
                ClientClockAndMusicLoadingText.field_c = false;
                stackIn_32_0 = var9Lifetime1;
                return stackIn_32_0;
              }
              if (var9Lifetime1 != 99) {
                AlphaWidgetContainer.field_O = -1;
                ComboAndFullscreenStatusState.field_h = var9Lifetime1;
                AccountRequestState.field_e = AccountRequestPhaseState.field_a;
              } else {
                SpriteBackedWidgetStyle.fillIncomingPacketBuffer(54, ArchiveRequest.getAccountReplyFlagLength(-9917));
                NodeHashTableIterator.field_b = new Boolean(DialogMessagePane.readBooleanByte(AlphaWidgetContainer.field_N, -2));
                AlphaWidgetContainer.field_N.position = 0;
              }
            }
          }
          if (KeyQueueAndTickInterval.field_e == AccountRequestState.field_e) {
            var9Lifetime2 = 2;
            if (SpriteBackedWidgetStyle.fillIncomingPacketBuffer(110, var9Lifetime2)) {
              var10Lifetime1 = AlphaWidgetContainer.field_N.readUnsignedShort(-121);
              AlphaWidgetContainer.field_N.position = 0;
              if (SpriteBackedWidgetStyle.fillIncomingPacketBuffer(82, var10Lifetime1)) {
                var11 = LabeledWidgetContainer.field_O.length;
                for (var12 = 0; var11 > var12; var12++) {
                  LabeledWidgetContainer.field_O[var12] = AlphaWidgetContainer.field_N.readPrefixedString(false);
                }
                ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
                ClientClockAndMusicLoadingText.field_c = false;
                stackIn_41_0 = 100 + var11;
                return stackIn_41_0;
              }
            }
          }
          if (AccountRequestPhaseState.field_a == AccountRequestState.field_e &&
            IntrusiveNodeHashTable.readIncomingPacketLength((byte) 125)) {
            if (ComboAndFullscreenStatusState.field_h != 255) {
              DiskArchiveRequest.field_v = AlphaWidgetContainer.field_N.readString(15);
            } else {
              var9_ref_String = AlphaWidgetContainer.field_N.readNullableString(86);
              if (var9_ref_String != null) {
                MouseInputHandler.writeAppletSettingsCookie(ContactListEntry.getActiveApplet(param6 + 21721), var9_ref_String, 13536);
              }
            }
            ClientClockAndMusicLoadingText.closeActiveGameConnection(false);
            ClientClockAndMusicLoadingText.field_c = false;
            stackIn_50_0 = ComboAndFullscreenStatusState.field_h;
            return stackIn_50_0;
          }
          if (MouseWheelInput.field_d == null) {
            if (ClientClockAndMusicLoadingText.field_c) {
              if (30000L < GameApplet.getElapsedClientMillis(-1)) {
                DiskArchiveRequest.field_v = UsernameLoginCredentials.field_d;
              } else {
                DiskArchiveRequest.field_v = AgeValidator.field_j;
              }
              ClientClockAndMusicLoadingText.field_c = false;
              stackIn_58_0 = 249;
              return stackIn_58_0;
            }
            var9Lifetime3 = ContactListEntry.field_kb;
            ContactListEntry.field_kb = WidgetContainer.field_C;
            ClientClockAndMusicLoadingText.field_c = true;
            WidgetContainer.field_C = var9Lifetime3;
          }
          stackIn_60_0 = -1;
          return stackIn_60_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_63_0 = var7;
          stackIn_63_1 = new StringBuilder().append("vb.H(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_64_2 = "null";
          } else {
            stackIn_64_2 = "{...}";
          }
          stackIn_66_1 = ((StringBuilder) (Object) stackIn_63_1).append(stackIn_64_2).append(',');
          if (param4 == null) {
            stackIn_67_2 = "null";
          } else {
            stackIn_67_2 = "{...}";
          }
          stackIn_69_1 = ((StringBuilder) (Object) stackIn_66_1).append(stackIn_67_2).append(',');
          if (param5 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_63_0), ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param6).append(')').toString());
        }
    }

    public static void clearAlternateLoginReferences(int param0) {
        field_i = null;
        if (param0 != 20364) {
          LoginIdentifier var2 = (LoginIdentifier) null;
          AlternateUsernameLoginCredentials.advanceAccountChangeHandshake(-57, -128, false, (String) null, (LoginIdentifier) null, (LoginIdentifier) null, 106);
        }
        field_h = null;
        field_j = null;
        field_f = null;
    }

    final static int getPopupMenuHeight(byte param0) {
        int var1 = 12 / ((param0 + 11) / 48);
        return WeightedObjectCache.field_d;
    }

    AlternateUsernameLoginCredentials(long param0, String param1) {
        super(param0, param1);
    }

    final static Sprite[] createDecodedRgbOrArgbSprites(int param0) {
        int var2 = 0;
        int var6 = 0;
        int var7 = 0;
        Sprite[] var1;
        int var3;
        byte[] var5;
        int[] var6_ref_int__;
        int var8;
        byte[] var9;
        int[] var10;
        byte[] var12;
        int[] var13;
        byte[] var16;
        int[] var17;
        byte[] var21;
        int[] var22;
        var8 = SolKnight.field_L ? 1 : 0;
        var1 = new Sprite[NameSuggestionAndLockedAchievementResources.field_c];
        if (param0 != 255) {
          AlternateUsernameLoginCredentials.createDecodedRgbOrArgbSprites(64);
        }
        for (var2 = 0; var2 < NameSuggestionAndLockedAchievementResources.field_c; var2++) {
          var3 = DisplayMode.field_b[var2] * NameSuggestionAndMenuLayoutState.field_l[var2];
          var21 = ConnectionLostAndAchievementResources.field_c[var2];
          if (!NameValidationAndGameOverResources.field_e[var2]) {
            var10 = new int[var3];
            var22 = var10;
            for (var6 = 0; var6 < var3; var6++) {
              var10[var6] = GuestPlayConfirmationForm.field_H[WhirlpoolHasher.bitwiseAnd((int) var21[var6], 255)];
            }
            var1[var2] = new Sprite(MouseInputHandler.field_a, AccountMenuPainter.field_e, IndexedSpriteState.field_h[var2], AccountFeedbackAndFrameHistory.field_d[var2], NameSuggestionAndMenuLayoutState.field_l[var2], DisplayMode.field_b[var2], var22);
          } else {
            var16 = InsetInputFieldRenderer.field_s[var2];
            var12 = var16;
            var9 = var12;
            var5 = var9;
            var17 = new int[var3];
            var13 = var17;
            var6_ref_int__ = var13;
            for (var7 = 0; var7 < var3; var7++) {
              var6_ref_int__[var7] = ProxySocketConnector.bitwiseOr(GuestPlayConfirmationForm.field_H[WhirlpoolHasher.bitwiseAnd((int) var21[var7], 255)], WhirlpoolHasher.bitwiseAnd((int) var16[var7], 255) << 24);
            }
            var1[var2] = (Sprite) ((Object) new ArgbSprite(MouseInputHandler.field_a, AccountMenuPainter.field_e, IndexedSpriteState.field_h[var2], AccountFeedbackAndFrameHistory.field_d[var2], NameSuggestionAndMenuLayoutState.field_l[var2], DisplayMode.field_b[var2], var17));
          }
        }
        FullscreenAndAccountMenuResources.clearSpriteDecodeBuffers((byte) -97);
        return var1;
    }

    static {
        field_i = "Loading graphics";
        field_f = "Sound: ";
    }
}
