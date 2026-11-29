/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PcmOutputWorker implements Runnable {
    volatile AudioOutput[] field_g;
    PlatformTaskDispatcher field_c;
    static GameAppletShell field_h;
    static long field_f;
    static String field_e;
    volatile boolean field_b;
    static String field_a;
    static DraggableWidgetContainer field_d;
    volatile boolean field_i;

    final static int pollAccountServiceRequest(int param0, int param1, boolean param2, int param3, AccountTextInput param4, String param5, AccountTextInput param6) {
        int var12 = 0;
        int stackIn_6_0 = 0;
        PacketBuffer stackIn_12_0 = null;
        int stackIn_12_1 = 0;
        String stackIn_13_2 = null;
        PacketBuffer stackIn_15_0 = null;
        int stackIn_15_1 = 0;
        String stackIn_16_2 = null;
        int stackIn_35_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_53_0 = 0;
        int stackIn_61_0 = 0;
        int stackIn_64_0 = 0;
        RuntimeException stackIn_67_0 = null;
        StringBuilder stackIn_67_1 = null;
        String stackIn_68_2 = null;
        StringBuilder stackIn_70_1 = null;
        String stackIn_71_2 = null;
        StringBuilder stackIn_73_1 = null;
        String stackIn_74_2 = null;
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
        int var10Lifetime1;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        var13 = MinerDisturbance.field_ab;
        try {
          var14 = param6.getText((byte) 69);
          if (param1 > -34) {
            field_e = (String) null;
          }
          var8 = param4.getText((byte) 80);
          if (null == AwtRasterBuffer.field_i &&
            !AccountServiceResult.pollLoginSocketConnection(false, (byte) 38)) {
            stackIn_6_0 = -1;
            return stackIn_6_0;
          }
          if (GuestPlayConfirmationForm.field_Q == AchievementPopupEntry.field_p) {
            IsaacRandom.field_a = null;
            OutgoingGamePacketState.field_c.position = 0;
            if (param5 != null) {
              var9 = 0;
              LoginAndMineState.field_c.position = 0;
              if (param2) {
                var9 = var9 | 1;
              }
              LoginAndMineState.field_c.writeInt((byte) 106, ClientSocketRequestState.field_a.nextInt());
              LoginAndMineState.field_c.writeInt((byte) 96, ClientSocketRequestState.field_a.nextInt());
              LoginAndMineState.field_c.writePrefixedString(8, var14);
              LoginAndMineState.field_c.writePrefixedString(8, var8);
              var15 = (CharSequence) ((Object) param5);
              LoginAndMineState.field_c.writePrefixedString(8, PlaceEffluviumOreEditorTool.normalizeRegistrationPassword(732, var15));
              LoginAndMineState.field_c.writeShort((byte) 123, param3);
              LoginAndMineState.field_c.writeByte(param0, 25564);
              LoginAndMineState.field_c.writeByte(var9, 25564);
              OutgoingGamePacketState.field_c.writeByte(18, 25564);
              OutgoingGamePacketState.field_c.position = OutgoingGamePacketState.field_c.position + 2;
              var10 = OutgoingGamePacketState.field_c.position;
              var11_ref_String = MineHintAndSpriteState.readSavedAppletSettings(RichTextLayout.getActiveApplet(-104), true);
              if (var11_ref_String == null) {
                var11_ref_String = "";
              }
              OutgoingGamePacketState.field_c.writeString(23446, var11_ref_String);
              MatchingFieldValidator.writeEncryptedCredentialPayload(AccountConnectionResources.field_b, -121, LoginAndMineState.field_c, TitleMusicAndTextSupport.field_g, OutgoingGamePacketState.field_c);
              OutgoingGamePacketState.field_c.backpatchShortLength(-var10 + OutgoingGamePacketState.field_c.position, -506270856);
            } else {
              LoginAndMineState.field_c.position = 0;
              LoginAndMineState.field_c.writeInt((byte) 124, ClientSocketRequestState.field_a.nextInt());
              LoginAndMineState.field_c.writeInt((byte) 127, ClientSocketRequestState.field_a.nextInt());
              stackIn_12_0 = LoginAndMineState.field_c;
              stackIn_12_1 = 8;
              if (!param6.shouldSubmitText((byte) 112)) {
                stackIn_13_2 = "";
              } else {
                stackIn_13_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_12_0).writePrefixedString(stackIn_12_1, stackIn_13_2);
              stackIn_15_0 = LoginAndMineState.field_c;
              stackIn_15_1 = 8;
              if (param4.shouldSubmitText((byte) 88)) {
                stackIn_16_2 = var8;
              } else {
                stackIn_16_2 = "";
              }
              ((PacketBuffer) (Object) stackIn_15_0).writePrefixedString(stackIn_15_1, stackIn_16_2);
              OutgoingGamePacketState.field_c.writeByte(16, 25564);
              OutgoingGamePacketState.field_c.position = OutgoingGamePacketState.field_c.position + 1;
              var9 = OutgoingGamePacketState.field_c.position;
              MatchingFieldValidator.writeEncryptedCredentialPayload(AccountConnectionResources.field_b, -127, LoginAndMineState.field_c, TitleMusicAndTextSupport.field_g, OutgoingGamePacketState.field_c);
              OutgoingGamePacketState.field_c.backpatchByteLength(-1, OutgoingGamePacketState.field_c.position - var9);
            }
            ArchiveSourceManager.flushOutgoingPackets((byte) -114, -1);
            GuestPlayConfirmationForm.field_Q = DelayedGamePacket.field_r;
          }
          if (GuestPlayConfirmationForm.field_Q == DelayedGamePacket.field_r &&
            IntrusiveDeque.readIncomingBytes(0, 1)) {
            var9Lifetime1 = IncomingGamePacketState.field_a.readUnsignedByte((byte) -54);
            IncomingGamePacketState.field_a.position = 0;
            if (var9Lifetime1 >= 100 &&
              105 >= var9Lifetime1) {
              GuestPlayConfirmationForm.field_Q = DisplayNameSelectionPanel.field_M;
              FillOilEditorTool.field_i = new String[var9Lifetime1 - 100];
            } else {
              if (248 == var9Lifetime1) {
                SoundCache.setAppletStartupMarker((byte) -125, RichTextLayout.getActiveApplet(-99));
                TextLayout.field_g = HintAndKeyboardSupport.field_a;
                ClientConnectionSupport.closeGameConnection(-98);
                FrameTimer.field_c = false;
                stackIn_35_0 = var9Lifetime1;
                return stackIn_35_0;
              }
              if (var9Lifetime1 != 99) {
                PlaceRockEditorTool.field_d = -1;
                AlphaWidgetContainer.field_K = var9Lifetime1;
                GuestPlayConfirmationForm.field_Q = GrowableIntArray.field_l;
              } else {
                IntrusiveDeque.readIncomingBytes(0, PlaceBouldersEditorTool.getRegistrationStatusByteCount(-92));
                IsaacRandom.field_a = new Boolean(FullscreenStatusDialog.readBooleanByte(IncomingGamePacketState.field_a, -29320));
                IncomingGamePacketState.field_a.position = 0;
              }
            }
          }
          if (DisplayNameSelectionPanel.field_M == GuestPlayConfirmationForm.field_Q) {
            var9Lifetime2 = 2;
            if (IntrusiveDeque.readIncomingBytes(0, var9Lifetime2)) {
              var10Lifetime1 = IncomingGamePacketState.field_a.readUnsignedShort(-25);
              IncomingGamePacketState.field_a.position = 0;
              if (IntrusiveDeque.readIncomingBytes(0, var10Lifetime1)) {
                var11 = FillOilEditorTool.field_i.length;
                for (var12 = 0; var12 < var11; var12++) {
                  FillOilEditorTool.field_i[var12] = IncomingGamePacketState.field_a.readPrefixedString(-1);
                }
                ClientConnectionSupport.closeGameConnection(-34);
                FrameTimer.field_c = false;
                stackIn_44_0 = var11 + 100;
                return stackIn_44_0;
              }
            }
          }
          if (GuestPlayConfirmationForm.field_Q == GrowableIntArray.field_l &&
            IncomingGamePacketState.readPendingPacketPayload(-9319)) {
            if (AlphaWidgetContainer.field_K != 255) {
              TextLayout.field_g = IncomingGamePacketState.field_a.readString(false);
            } else {
              var9_ref_String = IncomingGamePacketState.field_a.readNullableString(81);
              if (var9_ref_String != null) {
                UnderlinedLinkRenderer.writeAppletSettingsCookie(RichTextLayout.getActiveApplet(-76), var9_ref_String, (byte) 115);
              }
            }
            ClientConnectionSupport.closeGameConnection(-82);
            FrameTimer.field_c = false;
            stackIn_53_0 = AlphaWidgetContainer.field_K;
            return stackIn_53_0;
          }
          if (AwtRasterBuffer.field_i == null) {
            if (FrameTimer.field_c) {
              if (ClientPlatformState.getConnectionElapsedMillis(-112) > 30000L) {
                TextLayout.field_g = StripedProgressWidget.field_K;
              } else {
                TextLayout.field_g = FullscreenFocusCanvas.field_a;
              }
              FrameTimer.field_c = false;
              stackIn_61_0 = 249;
              return stackIn_61_0;
            }
            var9Lifetime3 = SingleChildWidgetContainer.field_E;
            SingleChildWidgetContainer.field_E = ProxySocketConnector.field_h;
            FrameTimer.field_c = true;
            ProxySocketConnector.field_h = var9Lifetime3;
          }
          stackIn_64_0 = -1;
          return stackIn_64_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_67_0 = var7;
          stackIn_67_1 = new StringBuilder().append("j.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_68_2 = "null";
          } else {
            stackIn_68_2 = "{...}";
          }
          stackIn_70_1 = ((StringBuilder) (Object) stackIn_67_1).append(stackIn_68_2).append(',');
          if (param5 == null) {
            stackIn_71_2 = "null";
          } else {
            stackIn_71_2 = "{...}";
          }
          stackIn_73_1 = ((StringBuilder) (Object) stackIn_70_1).append(stackIn_71_2).append(',');
          if (param6 == null) {
            stackIn_74_2 = "null";
          } else {
            stackIn_74_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_67_0), ((StringBuilder) (Object) stackIn_73_1).append(stackIn_74_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_a = null;
        field_d = null;
        if (param0 < 55) {
          field_e = (String) null;
        }
    }

    public final void run() {
        int var1_int = 0;
        AudioOutput var2 = null;
        int var4 = MinerDisturbance.field_ab;
        this.field_i = true;
        try {
          while (!this.field_b) {
            for (var1_int = 0; var1_int < 2; var1_int++) {
              var2 = this.field_g[var1_int];
              if (var2 != null) {
                var2.serviceOutput();
              }
            }
            MineEntity.sleepMillis(10L, -10309);
            Object var5 = (Object) null;
            ContentTransitionDialog.postAwtWakeupEvent(-23765, this.field_c, (Object) null);
          }
        } catch (Exception exception) {
          String var6 = (String) null;
          MidiPcmStream.reportClientError((Throwable) ((Object) exception), 1, (String) null);
        } finally {
          this.field_i = false;
        }
    }

    final static int cosineFixed16At8192Angle(int param0, int param1) {
        int var2 = -13 % ((param1 - 7) / 38);
        param0 = param0 & 8191;
        if (param0 < 4096) {
          return 2048 > param0 ? IntrusiveDeque.field_g[2048 - param0] : -IntrusiveDeque.field_g[-2048 + param0];
        }
        return param0 >= 6144 ? IntrusiveDeque.field_g[param0 - 6144] : -IntrusiveDeque.field_g[6144 - param0];
    }

    final static boolean isDisplayNameLookupPending(byte param0) {
        if (param0 != -110) {
          field_a = (String) null;
        }
        return AwtRasterBuffer.field_e == AccountRequestState.field_h ? true : false;
    }

    PcmOutputWorker() {
        this.field_g = new AudioOutput[2];
        this.field_b = false;
        this.field_i = false;
    }

    static {
        field_h = null;
        field_e = "Mining map: Displays the map of the volcano.";
        field_a = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
    }
}
