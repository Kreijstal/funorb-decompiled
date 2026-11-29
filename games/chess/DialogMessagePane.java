/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DialogMessagePane extends DequeWidgetContainer implements WidgetActivationListener {
    private int[] field_K;
    private BitmapFont field_R;
    private InteractiveWidget[] field_S;
    static double field_L;
    static LobbyWidget field_M;
    private ProgressMessageDialog field_N;
    private String field_P;
    private int field_Q;
    static int field_O;
    static String field_T;

    private final void growActions(int param0, int param1) {
        int var5 = 0;
        int var6 = Chess.field_G;
        if (this.field_Q >= param1) {
          return;
        }
        InteractiveWidget[] var7 = new InteractiveWidget[param1];
        InteractiveWidget[] var3 = var7;
        int[] var4 = new int[param1];
        if (param0 == 2116) {
          for (var5 = 0; this.field_Q > var5; var5++) {
            var7[var5] = this.field_S[var5];
            var4[var5] = this.field_K[var5];
          }
          this.field_S = var3;
          this.field_Q = param1;
          this.field_K = var4;
          return;
        }
    }

    final void drawWidget(int param0, int param1, int param2, int param3) {
        super.drawWidget(param0, param1, -117, param3);
        this.field_R.drawParagraph(this.field_P, 14 + (param3 + this.field_u), param0 - (-this.field_r - 10), -28 + this.field_y, this.field_C, 16777215, -1, 0, 0, this.field_R.field_C);
        if (param2 >= -80) {
          this.field_S = (InteractiveWidget[]) null;
        }
    }

    final static void resetChatThrottleTimer(byte param0) {
        LobbyContextMenu.field_Jb = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
        DisplayNameSelectionPanel.field_K = 0;
        if (param0 != -120) {
          field_T = (String) null;
        }
    }

    public static void clearDialogMessageResources(int param0) {
        field_M = null;
        if (param0 <= 39) {
          DialogMessagePane.processFullscreenDialogInput((byte) -58);
          field_T = null;
          return;
        }
        field_T = null;
    }

    final InteractiveWidget addListenerButton(byte param0, WidgetEventListener param1, String param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_2_0 = null;
        InteractiveWidget stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param2, param1);
          var4.field_n = (WidgetRenderer) ((Object) new AccountActionButtonRenderer());
          if (param0 != -114) {
            stackIn_2_0 = (InteractiveWidget) null;
            return stackIn_2_0;
          }
          var5 = this.field_C - 2;
          this.setBounds(0, 34, 34 + this.field_C, this.field_y, 0);
          var4.setBounds(var5, 34, 30, -14 + this.field_y, 7);
          this.addChild(var4, 95);
          stackIn_4_0 = var4;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_7_0 = var4_ref;
          stackIn_7_1 = new StringBuilder().append("e.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static void layoutLoginInterface(byte param0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var1Lifetime1;
        int var2Lifetime1;
        int var3Lifetime1;
        PcmOutputWorker.field_d = SoftwareRasterizer.field_h;
        LogoMaterialRecord.field_c = SoftwareRasterizer.field_c;
        DelayedGamePacket.layoutAccountOverlayPanels(90);
        LoginPanel.field_W.layoutLobbyTabContents(ByteArrayPoolSupport.field_d.field_M, 0, 0, -2 + (ByteArrayPoolSupport.field_d.field_pb - 40), true);
        SoundCache.field_h.setWidgetBounds(0, PendingProgressSubmission.field_q.field_M, -2147483648, SoundCache.field_g, 0);
        if (param0 <= -124) {
          var1 = SoundCache.field_g + 2;
          ArrayWidgetContainer.field_G.setWidgetBounds(0, PendingProgressSubmission.field_q.field_M, -2147483648, PendingProgressSubmission.field_q.field_pb - (AccountSessionState.field_c ? var1 : 0), AccountSessionState.field_c ? var1 : 0);
          QuickChatPhraseDefinition.layoutLobbyContactPane(2);
          LobbyTableRow.field_cc.setWidgetBounds(0, ByteArrayPoolSupport.field_d.field_M, -2147483648, 40, ByteArrayPoolSupport.field_d.field_pb - 40);
          LobbyCheckbox.field_Hb.setWidgetBounds(0, AccountUiAndPackedDataSupport.field_c.field_M, -2147483648, 30, 0);
          LobbyActionAndArchiveSupport.field_a.setWidgetBounds(0, AccountUiAndPackedDataSupport.field_c.field_M, -2147483648, -42 + AccountUiAndPackedDataSupport.field_c.field_pb - 30, 30);
          LobbyActionPackets.field_d.setWidgetBounds(5, 68, -2147483648, 30, 5);
          FullscreenAndMenuSupport.field_b.setWidgetBounds(75, 78, -2147483648, 30, 5);
          LobbyRosterAndInterfaceSupport.field_g.setWidgetBounds(155, 48, -2147483648, 30, 5);
          NanoFrameTimer.field_l.setWidgetBounds(205, 48, -2147483648, 30, 5);
          var2 = !AccountSessionState.field_c ? 200 : 250;
          ChatVisibilityAndAccountResultState.field_c.setWidgetBounds(5 + var2, -var2 + 363, -2147483648, 30, 5);
          ChatAndSpriteState.field_i.setWidgetBounds(370, -5 + AccountUiAndPackedDataSupport.field_c.field_M - 370, -2147483648, 30, 5);
          LobbyWidget.field_zb.setScrollablePanelBounds(2, -5 + (LobbyActionAndArchiveSupport.field_a.field_pb - 37), 37, -3, LobbyAssetsAndRequests.field_e, 5, -5 + (-5 + LobbyActionAndArchiveSupport.field_a.field_M));
          var3 = (2 + AccountUiAndPackedDataSupport.field_c.field_M) / 2;
          ImageProducerRasterBuffer.field_l.setWidgetBounds(0, -2 + var3, -2147483648, 40, AccountUiAndPackedDataSupport.field_c.field_pb - 40);
          if (!AccountSessionState.field_c) {
            var3 = 0;
          }
          WidgetTextLinkRenderer.field_g.setWidgetBounds(var3, -var3 + AccountUiAndPackedDataSupport.field_c.field_M, -2147483648, 40, AccountUiAndPackedDataSupport.field_c.field_pb - 40);
          return;
        }
        field_M = (LobbyWidget) null;
        var1Lifetime1 = SoundCache.field_g + 2;
        ArrayWidgetContainer.field_G.setWidgetBounds(0, PendingProgressSubmission.field_q.field_M, -2147483648, PendingProgressSubmission.field_q.field_pb - (AccountSessionState.field_c ? var1Lifetime1 : 0), AccountSessionState.field_c ? var1Lifetime1 : 0);
        QuickChatPhraseDefinition.layoutLobbyContactPane(2);
        LobbyTableRow.field_cc.setWidgetBounds(0, ByteArrayPoolSupport.field_d.field_M, -2147483648, 40, ByteArrayPoolSupport.field_d.field_pb - 40);
        LobbyCheckbox.field_Hb.setWidgetBounds(0, AccountUiAndPackedDataSupport.field_c.field_M, -2147483648, 30, 0);
        LobbyActionAndArchiveSupport.field_a.setWidgetBounds(0, AccountUiAndPackedDataSupport.field_c.field_M, -2147483648, -42 + AccountUiAndPackedDataSupport.field_c.field_pb - 30, 30);
        LobbyActionPackets.field_d.setWidgetBounds(5, 68, -2147483648, 30, 5);
        FullscreenAndMenuSupport.field_b.setWidgetBounds(75, 78, -2147483648, 30, 5);
        LobbyRosterAndInterfaceSupport.field_g.setWidgetBounds(155, 48, -2147483648, 30, 5);
        NanoFrameTimer.field_l.setWidgetBounds(205, 48, -2147483648, 30, 5);
        var2Lifetime1 = !AccountSessionState.field_c ? 200 : 250;
        ChatVisibilityAndAccountResultState.field_c.setWidgetBounds(5 + var2Lifetime1, -var2Lifetime1 + 363, -2147483648, 30, 5);
        ChatAndSpriteState.field_i.setWidgetBounds(370, -5 + AccountUiAndPackedDataSupport.field_c.field_M - 370, -2147483648, 30, 5);
        LobbyWidget.field_zb.setScrollablePanelBounds(2, -5 + (LobbyActionAndArchiveSupport.field_a.field_pb - 37), 37, -3, LobbyAssetsAndRequests.field_e, 5, -5 + (-5 + LobbyActionAndArchiveSupport.field_a.field_M));
        var3Lifetime1 = (2 + AccountUiAndPackedDataSupport.field_c.field_M) / 2;
        ImageProducerRasterBuffer.field_l.setWidgetBounds(0, -2 + var3Lifetime1, -2147483648, 40, AccountUiAndPackedDataSupport.field_c.field_pb - 40);
        if (!AccountSessionState.field_c) {
          var3Lifetime1 = 0;
        }
        WidgetTextLinkRenderer.field_g.setWidgetBounds(var3Lifetime1, -var3Lifetime1 + AccountUiAndPackedDataSupport.field_c.field_M, -2147483648, 40, AccountUiAndPackedDataSupport.field_c.field_pb - 40);
    }

    final void addActionButton(int param0, int param1, String param2) {
        int var4_int = 0;
        try {
          if (param1 < 26) {
            this.field_N = (ProgressMessageDialog) null;
          }
          var4_int = this.field_Q;
          this.growActions(2116, var4_int + 1);
          this.field_S[var4_int] = this.addListenerButton((byte) -114, (WidgetEventListener) (this), param2);
          this.field_K[var4_int] = param0;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "e.F(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    DialogMessagePane(ProgressMessageDialog param0, BitmapFont param1, String param2) {
        super(0, 0, 288, 0, (WidgetRenderer) null);
        int var4_int = 0;
        this.field_Q = 0;
        try {
          this.field_N = param0;
          this.field_P = param2;
          this.field_R = param1;
          var4_int = this.field_P != null ? this.field_R.textHeight(this.field_P, 260, this.field_R.field_C) : 0;
          this.setBounds(0, 34, 22 + var4_int, 288, 0);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "e.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void processFullscreenDialogInput(byte param0) {
        int var2 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        var2 = Chess.field_G;
        try {
          if (!FieldValidationResult.hasActiveFullscreenDialog(110)) {
            if (StripedProgressWidget.field_R != null &&
              StripedProgressWidget.field_R.focusLost) {
              SpriteDecodeAndDisplaySupport.exitFullscreen(true);
              DropTargetWidgetContainer.field_V.showDialog(new FullscreenStatusDialog(DropTargetWidgetContainer.field_V, NanoFrameTimer.field_k), (byte) -86);
            }
            return;
          }
          DropTargetWidgetContainer.field_V.processPointerInput(-126, BufferedSocket.field_m, EmailFormatValidator.field_o, true);
          if (param0 < 109) {
            return;
          }
          DropTargetWidgetContainer.field_V.advanceDialogs((byte) 64);
          while (MusicPatch.pollInputKeyEvent(18954)) {
            DropTargetWidgetContainer.field_V.processKeyInput(LobbyTabbedPanel.field_Ib, -110, AccountRequestText.field_a);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "e.J(" + param0 + ')');
        }
    }

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = Chess.field_G;
        try {
          for (var6_int = 0; this.field_Q > var6_int; var6_int++) {
            if (param0 != this.field_S[var6_int]) {
              continue;
            }
            var7 = this.field_K[var6_int];
            if (var7 == -1) {
              this.field_N.closeDialog((byte) -114);
            } else {
              ChessBoardState.setAccountDialogAction(false, this.field_K[var6_int]);
            }
            break;
          }
          if (param4 == -24221) {
            return;
          }
          field_O = -87;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("e.DA(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    static {
        field_L = Math.atan2(1.0, 0.0);
        field_O = 480;
    }
}
