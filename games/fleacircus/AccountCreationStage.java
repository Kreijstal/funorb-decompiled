/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountCreationStage {
    static IntrusiveDeque field_d;
    static int field_e;
    static int field_c;
    static String field_g;
    static int field_f;
    static StandardContentDialog field_a;
    static String[] field_b;

    final static void writeHighscoreTableRequest(int param0, HighscoreTableRequest param1, int param2) {
        BitPacketBuffer var3 = OutgoingPacketState.field_b;
        var3.writeCipheredByte(8, param2);
        if (param0 != -14722) {
          return;
        }
        try {
          var3.writeByte(-11, 5);
          var3.writeByte(-11, 0);
          var3.writeShort((byte) 112, param1.field_k);
          var3.writeByte(-11, param1.field_q);
          var3.writeByte(-11, param1.field_t);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "ak.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static String formatPacketDiagnostic(boolean param0) {
        int var2 = 0;
        String var7 = null;
        int var3 = 0;
        int var4 = 0;
        String var8 = null;
        int var5 = fleas.field_A ? 1 : 0;
        if (!param0) {
          field_d = (IntrusiveDeque) null;
        }
        String var6 = "(" + IntrusiveNodeHashTable.field_j + " " + EmailLoginCredentials.field_k + " " + GuestProgressText.field_a + ") " + CanvasRasterSupport.field_a;
        String var1 = var6;
        if (SoundEffectPlayback.field_l > 0) {
          var1 = var6 + ":";
          for (var2 = 0; SoundEffectPlayback.field_l > var2; var2++) {
            var7 = var1 + ' ';
            var3 = 255 & AccountRequestState.field_a.payload[var2];
            var4 = var3 >> 4;
            if (var4 >= 10) {
              var4 += 55;
            } else {
              var4 += 48;
            }
            var3 = var3 & 15;
            var8 = var7 + (char)var4;
            if (var3 < 10) {
              var3 += 48;
            } else {
              var3 += 55;
            }
            var1 = var8 + (char)var3;
          }
        }
        return var1;
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (param0) {
          return;
        }
        field_g = null;
        field_d = null;
        field_a = null;
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    final static boolean isAsciiLetter(char param0, byte param1) {
        boolean stackIn_10_0 = false;
        if (param1 != 67) {
          field_b = (String[]) null;
        }
        stackIn_10_0 = ((!(param0 < 65) &&
          !(param0 > 90)) ||
          (!(param0 < 97) &&
          !(param0 > 122)));
        return stackIn_10_0;
    }

    final static int pollAccountServiceHandshake(int param0, int param1, boolean param2, LoginHandshakeValue param3, int param4, String param5, LoginHandshakeValue param6) {
        int var12 = 0;
        int stackIn_5_0 = 0;
        PacketBuffer stackIn_18_0 = null;
        String stackIn_19_1 = null;
        PacketBuffer stackIn_21_0 = null;
        String stackIn_22_1 = null;
        int stackIn_35_0 = 0;
        int stackIn_46_0 = 0;
        int stackIn_57_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_68_0 = 0;
        RuntimeException stackIn_71_0 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_74_1 = null;
        String stackIn_75_2 = null;
        StringBuilder stackIn_77_1 = null;
        String stackIn_78_2 = null;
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
        var13 = fleas.field_A ? 1 : 0;
        try {
          var14 = param3.getText(param1 ^ -15051);
          var11_ref_String = var14;
          var11_ref_StringLifetime1 = var14;
          var8 = param6.getText(-127);
          var11_ref_StringLifetime2 = var8;
          var11_ref_StringLifetime3 = var8;
          if (null == ChatMessage.field_h &&
            !GrowableIntArray.pollLoginSocketConnection(false, false)) {
            stackIn_5_0 = -1;
            return stackIn_5_0;
          }
          if (param1 != 15021) {
            field_c = -74;
          }
          if (ResourceArchive.field_k == MarkerSlider.field_O) {
            InteractiveWidget.field_A = null;
            OutgoingPacketState.field_b.position = 0;
            if (param5 == null) {
              LoginBufferState.field_i.position = 0;
              LoginBufferState.field_i.writeInt(ResizableModalDialog.field_R.nextInt(), (byte) -102);
              LoginBufferState.field_i.writeInt(ResizableModalDialog.field_R.nextInt(), (byte) -98);
              stackIn_18_0 = LoginBufferState.field_i;
              if (!param3.shouldIncludeInHandshake(47)) {
                stackIn_19_1 = "";
              } else {
                stackIn_19_1 = var14;
              }
              ((PacketBuffer) (Object) stackIn_18_0).writePrefixedString(stackIn_19_1, (byte) -109);
              stackIn_21_0 = LoginBufferState.field_i;
              if (!param6.shouldIncludeInHandshake(42)) {
                stackIn_22_1 = "";
              } else {
                stackIn_22_1 = var8;
              }
              ((PacketBuffer) (Object) stackIn_21_0).writePrefixedString(stackIn_22_1, (byte) -124);
              OutgoingPacketState.field_b.writeByte(-11, 16);
              OutgoingPacketState.field_b.position = OutgoingPacketState.field_b.position + 1;
              var9 = OutgoingPacketState.field_b.position;
              CachedArchiveSource.writeEncryptedLoginPayload(LoginRsaModulus.field_c, -120, LoginBufferState.field_i, OutgoingPacketState.field_b, MusicPatchEnvelope.field_k);
              OutgoingPacketState.field_b.backpatchByteLength((byte) -31, OutgoingPacketState.field_b.position - var9);
            } else {
              var9 = 0;
              LoginBufferState.field_i.position = 0;
              if (param2) {
                var9 = var9 | 1;
              }
              LoginBufferState.field_i.writeInt(ResizableModalDialog.field_R.nextInt(), (byte) -63);
              LoginBufferState.field_i.writeInt(ResizableModalDialog.field_R.nextInt(), (byte) -15);
              LoginBufferState.field_i.writePrefixedString(var14, (byte) 61);
              LoginBufferState.field_i.writePrefixedString(var8, (byte) -113);
              var15 = (CharSequence) ((Object) param5);
              LoginBufferState.field_i.writePrefixedString(LevelProgressRequests.normalizeAsciiAccountIdentifier(var15, (byte) -76), (byte) 75);
              LoginBufferState.field_i.writeShort((byte) 111, param4);
              LoginBufferState.field_i.writeByte(param1 - 15032, param0);
              LoginBufferState.field_i.writeByte(-11, var9);
              OutgoingPacketState.field_b.writeByte(-11, 18);
              OutgoingPacketState.field_b.position = OutgoingPacketState.field_b.position + 2;
              var10 = OutgoingPacketState.field_b.position;
              var11_ref_StringLifetime4 = ArchiveNetworkClient.readSavedAppletSettings(0, BoundedRandomAccessFile.getApplet((byte) -62));
              if (var11_ref_StringLifetime4 == null) {
                var11_ref_StringLifetime4 = "";
              }
              OutgoingPacketState.field_b.writeString(param1 - 15147, var11_ref_StringLifetime4);
              CachedArchiveSource.writeEncryptedLoginPayload(LoginRsaModulus.field_c, -126, LoginBufferState.field_i, OutgoingPacketState.field_b, MusicPatchEnvelope.field_k);
              OutgoingPacketState.field_b.backpatchShortLength((byte) 121, -var10 + OutgoingPacketState.field_b.position);
            }
            SingleChildWidgetContainer.flushOutgoingGamePackets((byte) 41, -1);
            ResourceArchive.field_k = GouraudSpanRenderer.field_c;
          }
          if (ResourceArchive.field_k == GouraudSpanRenderer.field_c &&
            ArchiveProvider.ensureIncomingBytes(1, true)) {
            var9Lifetime1 = AccountRequestState.field_a.readUnsignedByte(false);
            AccountRequestState.field_a.position = 0;
            if (100 <= var9Lifetime1 &&
              var9Lifetime1 <= 105) {
              ResourceArchive.field_k = StartupAudioTiming.field_b;
              ArchiveLoadStep.field_e = new String[var9Lifetime1 - 100];
            } else {
              if (248 == var9Lifetime1) {
                ImageProducerRasterBuffer.setAppletStartupMarker(14, BoundedRandomAccessFile.getApplet((byte) -80));
                QuickChatParameterType.field_a = ArchiveIndex.field_q;
                BufferedRandomAccessFile.closeGameSocket(-28354);
                OutlinedTextPainter.field_q = false;
                stackIn_35_0 = var9Lifetime1;
                return stackIn_35_0;
              }
              if (var9Lifetime1 != 99) {
                ResourceArchive.field_k = MouseXState.field_b;
                SoundEffectPlayback.field_l = -1;
                CanvasRasterSupport.field_a = var9Lifetime1;
              } else {
                ArchiveProvider.ensureIncomingBytes(IndexedSpriteState.getNameCheckReplyLength(param1 ^ 15059), true);
                InteractiveWidget.field_A = new Boolean(LoginBufferState.readBooleanByte(AccountRequestState.field_a, 16448));
                AccountRequestState.field_a.position = 0;
              }
            }
          }
          if (StartupAudioTiming.field_b == ResourceArchive.field_k) {
            var9Lifetime2 = 2;
            if (ArchiveProvider.ensureIncomingBytes(var9Lifetime2, true)) {
              var10Lifetime1 = AccountRequestState.field_a.readUnsignedShort((byte) -111);
              AccountRequestState.field_a.position = 0;
              if (ArchiveProvider.ensureIncomingBytes(var10Lifetime1, true)) {
                var11 = ArchiveLoadStep.field_e.length;
                for (var12 = 0; var12 < var11; var12++) {
                  ArchiveLoadStep.field_e[var12] = AccountRequestState.field_a.readPrefixedString(-84);
                }
                BufferedRandomAccessFile.closeGameSocket(-28354);
                OutlinedTextPainter.field_q = false;
                stackIn_46_0 = 100 + var11;
                return stackIn_46_0;
              }
            }
          }
          if (ResourceArchive.field_k == MouseXState.field_b &&
            ByteArrayPoolSupport.hasCompleteIncomingPacket(param1 - 14911)) {
            if (CanvasRasterSupport.field_a != 255) {
              QuickChatParameterType.field_a = AccountRequestState.field_a.readString(param1 - 15021);
            } else {
              var9_ref_String = AccountRequestState.field_a.readNullableString((byte) -115);
              if (var9_ref_String != null) {
                AppletSettingsSupport.writeAppletSettingsCookie(376, BoundedRandomAccessFile.getApplet((byte) -93), var9_ref_String);
              }
            }
            BufferedRandomAccessFile.closeGameSocket(param1 ^ -21613);
            OutlinedTextPainter.field_q = false;
            stackIn_57_0 = CanvasRasterSupport.field_a;
            return stackIn_57_0;
          }
          if (ChatMessage.field_h == null) {
            if (OutlinedTextPainter.field_q) {
              if (ContextualRuntimeException.getGameConnectionElapsedMillis(param1 ^ 15050) <= 30000L) {
                QuickChatParameterType.field_a = FramedCheckboxPainter.field_d;
              } else {
                QuickChatParameterType.field_a = FadingTooltip.field_B;
              }
              OutlinedTextPainter.field_q = false;
              stackIn_65_0 = 249;
              return stackIn_65_0;
            }
            var9Lifetime3 = CanvasRasterSupport.field_b;
            CanvasRasterSupport.field_b = Cp1252TextDecoder.field_d;
            Cp1252TextDecoder.field_d = var9Lifetime3;
            OutlinedTextPainter.field_q = true;
          }
          stackIn_68_0 = -1;
          return stackIn_68_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_71_0 = var7;
          stackIn_71_1 = new StringBuilder().append("ak.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          stackIn_77_1 = ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',');
          if (param6 == null) {
            stackIn_78_2 = "null";
          } else {
            stackIn_78_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_71_0), ((StringBuilder) (Object) stackIn_77_1).append(stackIn_78_2).append(')').toString());
        }
    }

    final static void beginGuestPlayWithProgressDialog(int param0) {
        FullscreenStatusDialog.showLoadingProgressDialog(-125);
        CachedArchiveSource.queueAccountInterfaceAction((byte) -105, 4);
        if (param0 <= 37) {
          AccountCreationStage.beginGuestPlayWithProgressDialog(50);
        }
    }

    static {
        field_d = new IntrusiveDeque();
        field_e = 0;
        field_g = "<%0>Wall:<%1> Fleas can walk on these, but can't climb up the sides.";
        field_c = 0;
        field_b = new String[]{"All other member expansions", "Loads more Achievements", "Full community features"};
    }
}
