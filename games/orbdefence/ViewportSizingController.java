/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ViewportSizingController {
    private int field_v;
    private float field_s;
    private int field_b;
    private boolean field_l;
    private ViewportResizeListener field_q;
    private int field_c;
    private int field_e;
    private int field_u;
    private int field_a;
    private int field_h;
    static ChatMessage[] field_d;
    static int[] field_j;
    private int field_g;
    private int field_n;
    private int field_f;
    private int field_i;
    private int field_p;
    private int field_k;
    static String[] field_r;
    static int[] field_t;
    private int field_m;
    private int field_o;

    final FullscreenFocusCanvas enterFullscreen(int param0) {
        this.field_a = GameSocketAndNoticeTextSupport.field_e;
        this.field_h = RichTextLayout.field_k;
        this.field_q.resizeViewport((byte) 14, this.field_c, this.field_f);
        int var2 = -96 / ((-34 - param0) / 57);
        WhirlpoolHasher.field_a = false;
        FullscreenFocusCanvas var3 = StartupMesh.createFullscreenCanvas(this.field_c, (byte) 77, 0, 0, SpriteDecodeOffsetsAndPlatformState.field_c, this.field_f);
        if (var3 == null) {
          this.restoreWindowedSize((byte) -91);
        }
        return var3;
    }

    final static void showLoginPanel(int param0) {
        String var1 = null;
        if (RasterStateSnapshot.field_j) {
          if (ResourceOrb.field_q != null) {
            ResourceOrb.field_q.closeDialog(4210752);
          }
          int var2 = -45 / ((26 - param0) / 52);
          var1 = GameReadinessSupport.getCurrentAccountIdentifier((byte) -127);
          AccountCreationResultPanel.field_ib = new LoginPanel(var1, (String) null, true, false, false);
          AccountModalState.field_d.showDialog((byte) 74, (UiWidget) (AchievementNotification.field_j));
          AchievementNotification.field_j.replaceContent(false, AccountCreationResultPanel.field_ib);
          AchievementNotification.field_j.finishResize(0);
          return;
        }
        throw new IllegalStateException();
    }

    final static byte[] loadGameTextBytes(int param0, String param1) {
        RuntimeException var2 = null;
        AccountLookupText var3 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 1) {
            var3 = (AccountLookupText) null;
            ViewportSizingController.pollLoginOrRegistration(91, -71, (AccountLookupText) null, (String) null, (AccountLookupText) null, true, -102);
          }
          stackIn_3_0 = ProxySocketConnector.field_d.getFileByName(param1, 1, "");
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("jk.K(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void writeServiceRequestPacket(int param0, PendingServiceRequest param1, boolean param2) {
        BitPacketBuffer var5 = null;
        int var4 = 0;
        try {
          var5 = GameOutputPacketState.field_b;
          var5.writeCipheredByte(param0, -98);
          var5.position = var5.position + 1;
          var4 = var5.position;
          var5.writeByte(1, -75);
          if (param1.field_l == null) {
            var5.writeByte(0, -128);
          } else {
            var5.writeByte(param1.field_l.length, -32);
            var5.writeBytes(0, param1.field_l.length, (byte) -11, param1.field_l);
          }
          var5.appendCrc32(-18951, var4);
          if (param2) {
            field_j = (int[]) null;
          }
          var5.position = var5.position - 4;
          param1.field_f = var5.readInt(0);
          var5.backpatchByteLength((byte) 113, var5.position - var4);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "jk.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final void updateViewport(byte param0) {
        if (null != PacketBuffer.field_k) {
          return;
        }
        if (!(0 < StartupMeshAndSettingsSupport.field_b)) {
          this.field_l = false;
        }
        if (this.field_l) {
        } else {
          if (this.field_n > RichTextLayout.field_k) {
            PasswordValidator.field_r = (-RichTextLayout.field_k + this.field_n) / 2;
          } else {
            if (this.field_n > 0) {
              PasswordValidator.field_r = 0;
            }
          }
          if (RichTextLayout.field_k != this.field_e ||
            this.field_b != GameSocketAndNoticeTextSupport.field_e) {
            this.field_q.resizeViewport((byte) 46, this.field_b, this.field_e);
          }
          return;
        }
        int fieldTemp$0 = this.field_m - 1;
        this.field_m = this.field_m - 1;
        if (fieldTemp$0 > 0) {
          return;
        }
        this.field_m = this.field_v;
        if (this.field_o <= PacketBuffer.field_f) {
          this.applyAdaptiveSize((byte) 98);
          int var2 = -52 / ((22 - param0) / 52);
          return;
        }
        this.field_l = false;
    }

    final static void setDrawingCenter(int param0, int param1, int param2) {
        ClientInputAndNoticeResources.field_c = param1;
        if (param2 != 249) {
          PendingServiceRequest var4 = (PendingServiceRequest) null;
          ViewportSizingController.writeServiceRequestPacket(-96, (PendingServiceRequest) null, false);
        }
        WidgetStyleProperties.field_T = param0;
    }

    public static void clearStaticReferences(byte param0) {
        field_d = null;
        if (param0 != 65) {
          return;
        }
        field_t = null;
        field_r = null;
        field_j = null;
    }

    final static int pollLoginOrRegistration(int param0, int param1, AccountLookupText param2, String param3, AccountLookupText param4, boolean param5, int param6) {
        int var12 = 0;
        int stackIn_8_0 = 0;
        PacketBuffer stackIn_20_0 = null;
        boolean stackIn_20_1 = false;
        String stackIn_21_2 = null;
        PacketBuffer stackIn_23_0 = null;
        boolean stackIn_23_1 = false;
        String stackIn_24_2 = null;
        int stackIn_36_0 = 0;
        int stackIn_44_0 = 0;
        int stackIn_54_0 = 0;
        int stackIn_62_0 = 0;
        int stackIn_65_0 = 0;
        RuntimeException stackIn_68_0 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        StringBuilder stackIn_71_1 = null;
        String stackIn_72_2 = null;
        StringBuilder stackIn_74_1 = null;
        String stackIn_75_2 = null;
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
        var13 = OrbDefence.field_D ? 1 : 0;
        try {
          var14 = param4.getLookupText(true);
          var11_ref_String = var14;
          var11_ref_StringLifetime1 = var14;
          if (param6 != -23739) {
            field_d = (ChatMessage[]) null;
          }
          var8 = param2.getLookupText(true);
          var11_ref_StringLifetime2 = var8;
          var11_ref_StringLifetime3 = var8;
          if (null == GameSocketState.field_d &&
            !FramedTextPainter.pollGameSocketConnection(false, param6 ^ 23694)) {
            stackIn_8_0 = -1;
            return stackIn_8_0;
          }
          if (ModalDialogHost.field_E == ProgressMessageDialog.field_bb) {
            GameOutputPacketState.field_b.position = 0;
            CrossCheckboxPainter.field_h = null;
            if (param3 == null) {
              CredentialPacketBuffer.field_c.position = 0;
              CredentialPacketBuffer.field_c.writeInt(GameConnectionPhase.field_f.nextInt(), -1);
              CredentialPacketBuffer.field_c.writeInt(GameConnectionPhase.field_f.nextInt(), -1);
              stackIn_20_0 = CredentialPacketBuffer.field_c;
              stackIn_20_1 = false;
              if (!param4.shouldIncludeText(-125)) {
                stackIn_21_2 = "";
              } else {
                stackIn_21_2 = var14;
              }
              ((PacketBuffer) (Object) stackIn_20_0).writePrefixedString(stackIn_20_1, stackIn_21_2);
              stackIn_23_0 = CredentialPacketBuffer.field_c;
              stackIn_23_1 = false;
              if (!param2.shouldIncludeText(-111)) {
                stackIn_24_2 = "";
              } else {
                stackIn_24_2 = var8;
              }
              ((PacketBuffer) (Object) stackIn_23_0).writePrefixedString(stackIn_23_1, stackIn_24_2);
              GameOutputPacketState.field_b.writeByte(16, -15);
              GameOutputPacketState.field_b.position = GameOutputPacketState.field_b.position + 1;
              var9 = GameOutputPacketState.field_b.position;
              TilePathMinHeap.writeEncryptedCredentialPayload(GameOutputPacketState.field_b, StandardContentDialog.field_W, 0, GameMenuState.field_ab, CredentialPacketBuffer.field_c);
              GameOutputPacketState.field_b.backpatchByteLength((byte) 123, GameOutputPacketState.field_b.position - var9);
            } else {
              var9 = 0;
              if (param5) {
                var9 = var9 | 1;
              }
              CredentialPacketBuffer.field_c.position = 0;
              CredentialPacketBuffer.field_c.writeInt(GameConnectionPhase.field_f.nextInt(), param6 ^ 23738);
              CredentialPacketBuffer.field_c.writeInt(GameConnectionPhase.field_f.nextInt(), -1);
              CredentialPacketBuffer.field_c.writePrefixedString(false, var14);
              CredentialPacketBuffer.field_c.writePrefixedString(false, var8);
              var15 = (CharSequence) ((Object) param3);
              CredentialPacketBuffer.field_c.writePrefixedString(false, DebouncedFieldValidator.normalizeAsciiAccountIdentifier(var15, 122));
              CredentialPacketBuffer.field_c.writeShort((byte) -60, param1);
              CredentialPacketBuffer.field_c.writeByte(param0, -60);
              CredentialPacketBuffer.field_c.writeByte(var9, param6 ^ 23799);
              GameOutputPacketState.field_b.writeByte(18, -126);
              GameOutputPacketState.field_b.position = GameOutputPacketState.field_b.position + 2;
              var10 = GameOutputPacketState.field_b.position;
              var11_ref_StringLifetime4 = StartupMeshAndSettingsSupport.readSavedAppletSettings((byte) -41, AsyncUrlDownload.getActiveApplet((byte) -120));
              if (var11_ref_StringLifetime4 == null) {
                var11_ref_StringLifetime4 = "";
              }
              GameOutputPacketState.field_b.writeString(var11_ref_StringLifetime4, -6528);
              TilePathMinHeap.writeEncryptedCredentialPayload(GameOutputPacketState.field_b, StandardContentDialog.field_W, 0, GameMenuState.field_ab, CredentialPacketBuffer.field_c);
              GameOutputPacketState.field_b.backpatchShortLength(-var10 + GameOutputPacketState.field_b.position, -2);
            }
            ClientNetworkPump.flushOutgoingGamePackets(-1, -1);
            ProgressMessageDialog.field_bb = FullscreenFocusCanvas.field_f;
          }
          if (ProgressMessageDialog.field_bb == FullscreenFocusCanvas.field_f &&
            AccountRequestState.tryReadIncomingBytes(true, 1)) {
            var9Lifetime1 = NetworkArchiveRequest.field_t.readUnsignedByte((byte) 90);
            NetworkArchiveRequest.field_t.position = 0;
            if (var9Lifetime1 >= 100 &&
              var9Lifetime1 <= 105) {
              SoundCache.field_e = new String[var9Lifetime1 - 100];
              ProgressMessageDialog.field_bb = ClientInputAndNoticeResources.field_h;
            } else {
              if (var9Lifetime1 == 248) {
                LockedLevelAndStartupSupport.setAppletStartupMarker(AsyncUrlDownload.getActiveApplet((byte) -120), (byte) 54);
                ValidationStatusWidget.field_Y = RegistrationAgreementPane.field_C;
                GameSocketAndNoticeTextSupport.closeGameSocket(param6 + 23856);
                FullscreenFocusCanvas.field_a = false;
                stackIn_36_0 = var9Lifetime1;
                return stackIn_36_0;
              }
              if (var9Lifetime1 != 99) {
                GameAppletShell.field_c = -1;
                ProgressMessageDialog.field_bb = DefenceGameView.field_w;
                CircularSliderPainter.field_l = var9Lifetime1;
              } else {
                AccountRequestState.tryReadIncomingBytes(true, TickSliderWidget.getAccountNameCheckReplyLength((byte) 123));
                CrossCheckboxPainter.field_h = new Boolean(IntHashTable.readBooleanByte(NetworkArchiveRequest.field_t, true));
                NetworkArchiveRequest.field_t.position = 0;
              }
            }
          }
          if (ProgressMessageDialog.field_bb == ClientInputAndNoticeResources.field_h) {
            var9Lifetime2 = 2;
            if (AccountRequestState.tryReadIncomingBytes(true, var9Lifetime2)) {
              var10Lifetime1 = NetworkArchiveRequest.field_t.readUnsignedShort(98203176);
              NetworkArchiveRequest.field_t.position = 0;
              if (AccountRequestState.tryReadIncomingBytes(true, var10Lifetime1)) {
                var11 = SoundCache.field_e.length;
                for (var12 = 0; var11 > var12; var12++) {
                  SoundCache.field_e[var12] = NetworkArchiveRequest.field_t.readPrefixedString(ChatAndAccountNameSupport.bitwiseXor(param6, -23760));
                }
                GameSocketAndNoticeTextSupport.closeGameSocket(108);
                FullscreenFocusCanvas.field_a = false;
                stackIn_44_0 = 100 + var11;
                return stackIn_44_0;
              }
            }
          }
          if (ProgressMessageDialog.field_bb == DefenceGameView.field_w &&
            GamePacketAndEffectsSupport.hasCompleteIncomingPacket(-68)) {
            if (CircularSliderPainter.field_l == 255) {
              var9_ref_String = NetworkArchiveRequest.field_t.readNullableString(-1);
              if (var9_ref_String != null) {
                Turret.writeAppletSettingsCookie(AsyncUrlDownload.getActiveApplet((byte) -120), false, var9_ref_String);
              }
            } else {
              ValidationStatusWidget.field_Y = NetworkArchiveRequest.field_t.readString(2);
            }
            GameSocketAndNoticeTextSupport.closeGameSocket(126);
            FullscreenFocusCanvas.field_a = false;
            stackIn_54_0 = CircularSliderPainter.field_l;
            return stackIn_54_0;
          }
          if (null == GameSocketState.field_d) {
            if (FullscreenFocusCanvas.field_a) {
              if (30000L < TextLineMetrics.getGameConnectionElapsedMillis(-1)) {
                ValidationStatusWidget.field_Y = AccountLookupText.field_c;
              } else {
                ValidationStatusWidget.field_Y = BufferedRandomAccessFile.field_j;
              }
              FullscreenFocusCanvas.field_a = false;
              stackIn_62_0 = 249;
              return stackIn_62_0;
            }
            var9Lifetime3 = PasswordTextPainter.field_v;
            PasswordTextPainter.field_v = StatefulWidgetPainter.field_x;
            StatefulWidgetPainter.field_x = var9Lifetime3;
            FullscreenFocusCanvas.field_a = true;
          }
          stackIn_65_0 = -1;
          return stackIn_65_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_68_0 = var7;
          stackIn_68_1 = new StringBuilder().append("jk.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          stackIn_71_1 = ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',');
          if (param3 == null) {
            stackIn_72_2 = "null";
          } else {
            stackIn_72_2 = "{...}";
          }
          stackIn_74_1 = ((StringBuilder) (Object) stackIn_71_1).append(stackIn_72_2).append(',');
          if (param4 == null) {
            stackIn_75_2 = "null";
          } else {
            stackIn_75_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_68_0), ((StringBuilder) (Object) stackIn_74_1).append(stackIn_75_2).append(',').append(param5).append(',').append(param6).append(')').toString());
        }
    }

    final void setRequestedSize(int param0, int param1, int param2) {
        this.field_u = param1;
        if (param0 != 14592) {
          field_r = (String[]) null;
        }
        this.field_n = param2;
    }

    final boolean canUseAdaptiveSize(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 <= 28) {
          field_r = (String[]) null;
        }
        stackIn_6_0 = (PacketBuffer.field_f >= this.field_o) && (0 < StartupMeshAndSettingsSupport.field_b);
        return stackIn_6_0;
    }

    private final void applyAdaptiveSize(byte param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = OrbDefence.field_D ? 1 : 0;
        var2 = this.field_n;
        if (param0 < 50) {
          this.field_n = 104;
        }
        var3 = this.field_u;
        if (!this.canUseAdaptiveSize(120)) {
          this.field_l = false;
          return;
        }
        if (var3 > this.field_i) {
          var3 = this.field_i;
        } else {
          if (var3 < this.field_k) {
            var3 = this.field_k;
          }
        }
        if (var2 <= this.field_g) {
          if (var2 < this.field_p) {
            var2 = this.field_p;
          }
        } else {
          var2 = this.field_g;
        }
        if (0.0f < this.field_s) {
          var4 = (int)(this.field_s * (float)var3 + 0.5f);
          if (var2 >= var4) {
            if (var4 < var2) {
              var2 = var4;
            }
          } else {
            var3 = (int)((float)var2 / this.field_s);
          }
        }
        if (RichTextLayout.field_k != var2 ||
          var3 != GameSocketAndNoticeTextSupport.field_e) {
          this.field_q.resizeViewport((byte) 53, var3, var2);
        }
        if (this.field_n > 0) {
          PasswordValidator.field_r = (this.field_n - RichTextLayout.field_k) / 2;
        }
    }

    final void restoreWindowedSize(byte param0) {
        this.field_q.resizeViewport((byte) 105, this.field_a, this.field_h);
        if (param0 >= -54) {
          this.field_c = 116;
        }
    }

    private ViewportSizingController() throws Throwable {
        throw new Error();
    }

    static {
        field_t = new int[8192];
        field_r = new String[]{"Waiting for text", "Warte auf Text", "En attente du texte", "Aguardando textos", "Op tekst wachten", "Esperando a texto"};
    }
}
