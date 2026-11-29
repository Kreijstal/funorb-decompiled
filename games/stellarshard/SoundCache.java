/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SoundCache {
    static boolean field_a;
    static long field_h;
    private IntrusiveNodeHashTable field_e;
    static String field_g;
    static String field_c;
    private ResourceArchive field_b;
    private ResourceArchive field_d;
    private IntrusiveNodeHashTable field_f;

    final PcmSample getMusicSampleByGroup(byte param0, int param1, int param2) {
        int var4 = -50 % ((param0 + 10) / 50);
        return this.loadMusicSample(param1, param2, (int[]) null, 1);
    }

    final static void checkSoundCacheStartupGuard(boolean param0) {
        if (param0) {
          field_h = 59L;
        }
    }

    final static int pollAccountCreationOrNameCheck(int param0, boolean param1, LoginIdentifier param2, String param3, int param4, LoginIdentifier param5, boolean param6) {
        int var12 = 0;
        int stackIn_3_0 = 0;
        int stackIn_8_0 = 0;
        PacketBuffer stackIn_14_0 = null;
        int stackIn_14_1 = 0;
        String stackIn_15_2 = null;
        PacketBuffer stackIn_17_0 = null;
        int stackIn_17_1 = 0;
        String stackIn_18_2 = null;
        int stackIn_33_0 = 0;
        int stackIn_45_0 = 0;
        int stackIn_55_0 = 0;
        int stackIn_63_0 = 0;
        int stackIn_66_0 = 0;
        RuntimeException stackIn_69_0 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        StringBuilder stackIn_72_1 = null;
        String stackIn_73_2 = null;
        StringBuilder stackIn_75_1 = null;
        String stackIn_76_2 = null;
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
        String var11_ref_StringLifetime3;
        String var11_ref_StringLifetime4;
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = stellarshard.field_B;
        try {
          if (param6) {
            stackIn_3_0 = 110;
            return stackIn_3_0;
          }
          var14 = param2.getIdentifier((byte) 125);
          var11_ref_String = var14;
          var11_ref_StringLifetime1 = var14;
          var8 = param5.getIdentifier((byte) -22);
          var11_ref_StringLifetime2 = var8;
          var11_ref_StringLifetime3 = var8;
          if (null == GameSocketState.field_b &&
            !Base37LoginCredentials.pollGameConnectionRequest(-1, false)) {
            stackIn_8_0 = -1;
            return stackIn_8_0;
          }
          if (GzipDecompressor.field_d == AlphaWidgetContainer.field_C) {
            StandardContentDialog.field_fb.position = 0;
            SliderWidget.field_M = null;
            if (param3 != null) {
              var9 = 0;
              if (param1) {
                var9 = var9 | 1;
              }
              AccountRequestState.field_c.position = 0;
              AccountRequestState.field_c.writeInt(0, ValidatedTextField.field_P.nextInt());
              AccountRequestState.field_c.writeInt(0, ValidatedTextField.field_P.nextInt());
              AccountRequestState.field_c.writePrefixedString(-104, var14);
              AccountRequestState.field_c.writePrefixedString(-106, var8);
              var15 = (CharSequence) ((Object) param3);
              AccountRequestState.field_c.writePrefixedString(-117, IntrusiveNode.normalizeLegacyAccountIdentifier(var15, param6));
              AccountRequestState.field_c.writeShort(param0, -127);
              AccountRequestState.field_c.writeByte(false, param4);
              AccountRequestState.field_c.writeByte(false, var9);
              StandardContentDialog.field_fb.writeByte(false, 18);
              StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 2;
              var10 = StandardContentDialog.field_fb.position;
              var11_ref_StringLifetime4 = HuffmanTextDecoder.readSavedAppletSettings(0, EmailLoginCredentials.getActiveApplet((byte) -118));
              if (var11_ref_StringLifetime4 == null) {
                var11_ref_StringLifetime4 = "";
              }
              StandardContentDialog.field_fb.writeString(var11_ref_StringLifetime4, -9799);
              CipheredBitPacketBuffer.writeEncryptedLoginPayload(ArchiveLoadingProgress.field_l, StandardContentDialog.field_fb, AccountRequestState.field_c, -105, PendingRankingRequest.field_o);
              StandardContentDialog.field_fb.backpatchShortLength(-1, -var10 + StandardContentDialog.field_fb.position);
            } else {
              AccountRequestState.field_c.position = 0;
              AccountRequestState.field_c.writeInt(0, ValidatedTextField.field_P.nextInt());
              AccountRequestState.field_c.writeInt(0, ValidatedTextField.field_P.nextInt());
              stackIn_14_0 = AccountRequestState.field_c;
              stackIn_14_1 = 96;
              if (!param2.shouldIncludeIdentifierInRequest(5)) {
                stackIn_15_2 = "";
              } else {
                stackIn_15_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_14_0).writePrefixedString(stackIn_14_1, stackIn_15_2);
              stackIn_17_0 = AccountRequestState.field_c;
              stackIn_17_1 = 126;
              if (!param5.shouldIncludeIdentifierInRequest(5)) {
                stackIn_18_2 = "";
              } else {
                stackIn_18_2 = var8;
              }
              ((PacketBuffer) (Object) stackIn_17_0).writePrefixedString(stackIn_17_1, stackIn_18_2);
              StandardContentDialog.field_fb.writeByte(false, 16);
              StandardContentDialog.field_fb.position = StandardContentDialog.field_fb.position + 1;
              var9 = StandardContentDialog.field_fb.position;
              CipheredBitPacketBuffer.writeEncryptedLoginPayload(ArchiveLoadingProgress.field_l, StandardContentDialog.field_fb, AccountRequestState.field_c, -121, PendingRankingRequest.field_o);
              StandardContentDialog.field_fb.backpatchByteLength(StandardContentDialog.field_fb.position - var9, (byte) -94);
            }
            GamePacketState.flushGamePackets((byte) -108, -1);
            GzipDecompressor.field_d = ByteStorage.field_d;
          }
          if (GzipDecompressor.field_d == ByteStorage.field_d &&
            GameEntity.readPendingGameSocketBytes(64, 1)) {
            var9Lifetime1 = EditableTextField.field_N.readUnsignedByte(4);
            EditableTextField.field_N.position = 0;
            if (var9Lifetime1 >= 100 &&
              105 >= var9Lifetime1) {
              IndexedSpriteLoader.field_b = new String[-100 + var9Lifetime1];
              GzipDecompressor.field_d = stellarshard.field_E;
            } else {
              if (var9Lifetime1 == 248) {
                AppletStartupMarker.setAppletStartupMarker(EmailLoginCredentials.getActiveApplet((byte) -64), false);
                NodeHashTableIterator.field_a = StandardContentDialog.field_eb;
                IntrusiveDeque.closeGameSocket(-2290);
                PendingRankingListRequest.field_u = false;
                stackIn_33_0 = var9Lifetime1;
                return stackIn_33_0;
              }
              if (var9Lifetime1 == 99) {
                GameEntity.readPendingGameSocketBytes(64, IntrusiveDequeCursor.getAccountReplyHeaderLength(1));
                SliderWidget.field_M = new Boolean(LoginCredentialsFactory.readBooleanByte(EditableTextField.field_N, 31184));
                EditableTextField.field_N.position = 0;
              } else {
                GzipDecompressor.field_d = DualLinkDeque.field_c;
                TextHotspotBounds.field_t = var9Lifetime1;
                GamePacketState.field_b = -1;
              }
            }
          }
          if (GzipDecompressor.field_d == stellarshard.field_E) {
            var9Lifetime2 = 2;
            if (GameEntity.readPendingGameSocketBytes(64, var9Lifetime2)) {
              var10Lifetime1 = EditableTextField.field_N.readUnsignedShort((byte) 74);
              EditableTextField.field_N.position = 0;
              if (GameEntity.readPendingGameSocketBytes(64, var10Lifetime1)) {
                var11 = IndexedSpriteLoader.field_b.length;
                for (var12 = 0; var12 < var11; var12++) {
                  IndexedSpriteLoader.field_b[var12] = EditableTextField.field_N.readPrefixedString((byte) 94);
                }
                IntrusiveDeque.closeGameSocket(-2290);
                PendingRankingListRequest.field_u = false;
                stackIn_45_0 = var11 + 100;
                return stackIn_45_0;
              }
            }
          }
          if (GzipDecompressor.field_d == DualLinkDeque.field_c &&
            ValidationStatusWidget.pollLengthPrefixedGamePacket((byte) 123)) {
            if (TextHotspotBounds.field_t == 255) {
              var9_ref_String = EditableTextField.field_N.readNullableString(0);
              if (var9_ref_String != null) {
                AccountUiStep.writeAppletSettingsCookie(false, EmailLoginCredentials.getActiveApplet((byte) -101), var9_ref_String);
              }
            } else {
              NodeHashTableIterator.field_a = EditableTextField.field_N.readString((byte) 96);
            }
            IntrusiveDeque.closeGameSocket(-2290);
            PendingRankingListRequest.field_u = false;
            stackIn_55_0 = TextHotspotBounds.field_t;
            return stackIn_55_0;
          }
          if (null == GameSocketState.field_b) {
            if (PendingRankingListRequest.field_u) {
              if (MembershipOfferUi.getLoginElapsedMillis(127) > 30000L) {
                NodeHashTableIterator.field_a = AchievementRecorder.field_a;
              } else {
                NodeHashTableIterator.field_a = AccountValidationStatus.field_h;
              }
              PendingRankingListRequest.field_u = false;
              stackIn_63_0 = 249;
              return stackIn_63_0;
            }
            var9Lifetime3 = GamePacketState.field_d;
            GamePacketState.field_d = AccountCreationActions.field_a;
            PendingRankingListRequest.field_u = true;
            AccountCreationActions.field_a = var9Lifetime3;
          }
          stackIn_66_0 = -1;
          return stackIn_66_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_69_0 = var7;
          stackIn_69_1 = new StringBuilder().append("gk.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          stackIn_72_1 = ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',');
          if (param3 == null) {
            stackIn_73_2 = "null";
          } else {
            stackIn_73_2 = "{...}";
          }
          stackIn_75_1 = ((StringBuilder) (Object) stackIn_72_1).append(stackIn_73_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_76_2 = "null";
          } else {
            stackIn_76_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_69_0), ((StringBuilder) (Object) stackIn_75_1).append(stackIn_76_2).append(',').append(param6).append(')').toString());
        }
    }

    private final PcmSample loadSoundEffect(int param0, int[] param1, int param2, int param3) {
        PcmSample discarded$1 = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        SynthesizedSoundEffect var9 = null;
        int[] var10 = null;
        PcmSample var11 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        Object stackIn_11_0 = null;
        PcmSample stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = ((param0 & -2147479553) << 4 | param0 >>> 12) ^ param3;
          var5_int = var5_int | param0 << 16;
          var6 = (long)var5_int;
          var8 = (PcmSample) (this.field_f.findByKey(var6, 74));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param1 != null &&
            param1[0] <= 0) {
            stackIn_6_0 = null;
            return (PcmSample) (stackIn_6_0);
          }
          var9 = SynthesizedSoundEffect.load(this.field_b, param0, param3);
          if (param2 != -26190) {
            var10 = (int[]) null;
            discarded$1 = this.loadSoundEffect(-19, (int[]) null, -4, 9);
          }
          if (var9 == null) {
            stackIn_11_0 = null;
            return (PcmSample) (stackIn_11_0);
          }
          var11 = var9.toPcmSample();
          var8Lifetime1 = var11;
          this.field_f.put(var8Lifetime1, var6, 1);
          if (param1 != null) {
            param1[0] = param1[0] - var11.field_n.length;
          }
          stackIn_15_0 = var8Lifetime1;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_18_0 = var5;
          stackIn_18_1 = new StringBuilder().append("gk.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void resetStaticState(int param0) {
        field_g = null;
        if (param0 != 1) {
          field_h = 62L;
        }
        field_c = null;
    }

    private final PcmSample loadMusicSample(int param0, int param1, int[] param2, int param3) {
        int var5_int = 0;
        RuntimeException var5 = null;
        long var6 = 0L;
        PcmSample var8 = null;
        VorbisSample var9 = null;
        PcmSample stackIn_2_0 = null;
        Object stackIn_6_0 = null;
        Object stackIn_11_0 = null;
        PcmSample stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        PcmSample var8Lifetime1;
        try {
          var5_int = param0 ^ (param1 >>> 12 | 65523 & param1 << 4);
          var5_int = var5_int | param1 << 16;
          var6 = (long)var5_int ^ 4294967296L;
          var8 = (PcmSample) (this.field_f.findByKey(var6, -105));
          if (var8 != null) {
            stackIn_2_0 = var8;
            return stackIn_2_0;
          }
          if (param2 != null &&
            0 >= param2[0]) {
            stackIn_6_0 = null;
            return (PcmSample) (stackIn_6_0);
          }
          var9 = (VorbisSample) (this.field_e.findByKey(var6, param3 ^ -125));
          if (var9 == null) {
            var9 = VorbisSample.load(this.field_d, param1, param0);
            if (var9 == null) {
              stackIn_11_0 = null;
              return (PcmSample) (stackIn_11_0);
            }
            this.field_e.put(var9, var6, param3 + 0);
          }
          var8Lifetime1 = var9.decodeToPcm(param2);
          if (var8Lifetime1 == null) {
            return null;
          }
          var9.unlink(20);
          this.field_f.put(var8Lifetime1, var6, param3);
          stackIn_17_0 = var8Lifetime1;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_20_0 = var5;
          stackIn_20_1 = new StringBuilder().append("gk.D(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(')').toString());
        }
    }

    final PcmSample getSoundEffectByGroup(int param0, int param1, boolean param2) {
        PcmSample discarded$0 = null;
        if (param2) {
          int[] var5 = (int[]) null;
          discarded$0 = this.loadSoundEffect(-93, (int[]) null, 110, 16);
        }
        return this.loadSoundEffect(param0, (int[]) null, -26190, param1);
    }

    SoundCache(ResourceArchive param0, ResourceArchive param1) {
        this.field_e = new IntrusiveNodeHashTable(256);
        this.field_f = new IntrusiveNodeHashTable(256);
        try {
          this.field_b = param0;
          this.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "gk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = "Create a free Account";
        field_h = 0L;
    }
}
