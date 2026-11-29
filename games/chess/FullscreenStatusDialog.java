/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class FullscreenStatusDialog extends ResizableModalDialog implements WidgetActivationListener {
    static ArchiveSourceManager field_fb;
    static String field_db;
    private InteractiveWidget field_gb;
    static int field_bb;
    static String field_cb;
    static int[] field_eb;

    public final void onWidgetActivated(InteractiveWidget param0, int param1, int param2, int param3, int param4) {
        RuntimeException var6 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_gb == param0) {
            this.closeStatusNotice(true);
          }
          if (param4 == -24221) {
            return;
          }
          FullscreenStatusDialog.advanceLobbyPanelTransitions(true, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_9_0 = var6;
          stackIn_9_1 = new StringBuilder().append("ge.DA(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void advanceLobbyPanelTransitions(boolean param0, boolean param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        var3 = Chess.field_G;
        try {
          if (param0) {
            field_db = (String) null;
          }
          if (param1 ||
            null == LobbyScrollbar.field_Rb) {
            LobbyOverlayState.field_a = false;
          }
          if (param1) {
            if (MusicVolumeAndChatState.field_e > 0) {
              MusicVolumeAndChatState.field_e = MusicVolumeAndChatState.field_e - 1;
              return;
            }
            if (AccountServiceResult.field_c > 0) {
              AccountServiceResult.field_c = AccountServiceResult.field_c - 1;
              return;
            }
            if (AccountRequestState.field_c <= 0) {
              return;
            }
            AccountRequestState.field_c = AccountRequestState.field_c - 1;
            return;
          }
          if (LobbyScrollbar.field_Rb != null) {
            if (MusicVolumeAndChatState.field_e > 0) {
              MusicVolumeAndChatState.field_e = MusicVolumeAndChatState.field_e - 1;
              return;
            }
            if (AccountServiceResult.field_c > 0) {
              AccountServiceResult.field_c = AccountServiceResult.field_c - 1;
              return;
            }
            if (LoginCredentialType.field_b > AccountRequestState.field_c) {
              if (0 == AccountRequestState.field_c) {
                AccountServiceResult.initializeLobbyWidgetPanels(false, true);
              }
              AccountRequestState.field_c = AccountRequestState.field_c + 1;
              return;
            }
          } else {
            if (null != LobbySelectionState.field_d) {
              if (MusicVolumeAndChatState.field_e > 0) {
                MusicVolumeAndChatState.field_e = MusicVolumeAndChatState.field_e - 1;
                return;
              }
              if (0 < AccountRequestState.field_c) {
                AccountRequestState.field_c = AccountRequestState.field_c - 1;
                return;
              }
              if (AccountServiceResult.field_c < LoginCredentialType.field_b) {
                if (AccountServiceResult.field_c == 0) {
                  AccountServiceResult.initializeLobbyWidgetPanels(true, true);
                }
                AccountServiceResult.field_c = AccountServiceResult.field_c + 1;
                return;
              }
            } else {
              LobbyOverlayState.field_a = false;
              if (AccountServiceResult.field_c > 0) {
                AccountServiceResult.field_c = AccountServiceResult.field_c - 1;
                return;
              }
              if (0 < AccountRequestState.field_c) {
                AccountRequestState.field_c = AccountRequestState.field_c - 1;
                return;
              }
              if (LoginCredentialType.field_b > MusicVolumeAndChatState.field_e) {
                if (MusicVolumeAndChatState.field_e == 0) {
                  EmailFormatValidator.initializeLoginLobbyTabs((byte) -126);
                }
                MusicVolumeAndChatState.field_e = MusicVolumeAndChatState.field_e + 1;
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "ge.A(" + param0 + ',' + param1 + ')');
        }
    }

    public static void clearFullscreenAndArchiveReferences(int param0) {
        field_db = null;
        field_fb = null;
        field_cb = null;
        if (param0 != 0) {
          return;
        }
        try {
          field_eb = null;
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ge.H(" + param0 + ')');
        }
    }

    final static LeaderboardQuery getOrRequestLeaderboard(boolean param0, int param1, int param2, int param3) {
        Object var4 = null;
        LeaderboardQuery var4_ref = null;
        int var5 = 0;
        LeaderboardQuery stackIn_7_0 = null;
        LeaderboardQuery stackIn_11_0 = null;
        LeaderboardQuery stackIn_13_0 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4_ref2 = null;
        LeaderboardQuery var6 = null;
        LeaderboardQuery var4_refLifetime1;
        var4 = null;
        var5 = Chess.field_G;
        try {
          var4_ref = (LeaderboardQuery) (CheckboxWidgetRenderer.field_h.beginBackward(-18110));
          while (var4_ref != null) {
            if (var4_ref.field_q == param2) {
              stackIn_7_0 = var4_ref;
              return stackIn_7_0;
            }
            var4_ref = (LeaderboardQuery) (CheckboxWidgetRenderer.field_h.nextBackward((byte) -111));
          }
          var6 = new LeaderboardQuery();
          var4_refLifetime1 = var6;
          var6.field_u = param3;
          if (!param0) {
            stackIn_11_0 = (LeaderboardQuery) null;
            return stackIn_11_0;
          }
          var4_refLifetime1.field_q = param2;
          CheckboxWidgetRenderer.field_h.addFirst((IntrusiveNode) (var4_refLifetime1), (byte) 102);
          DisplayMode.writeLeaderboardQueryPacket(false, var4_refLifetime1, param1);
          stackIn_13_0 = var4_refLifetime1;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var4_ref2), "ge.F(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final InteractiveWidget createCloseButton(String param0, WidgetEventListener param1, int param2) {
        InteractiveWidget var4 = null;
        RuntimeException var4_ref = null;
        int var5 = 0;
        InteractiveWidget stackIn_1_0 = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        RuntimeException stackIn_10_0 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new InteractiveWidget(param0, param1);
          var4.field_n = (WidgetRenderer) ((Object) new AccountActionButtonRenderer());
          var5 = this.field_C - 6;
          this.field_C = this.field_C + 38;
          var4.setBounds(var5, 34, param2, -30 + this.field_y, 15);
          this.addChild(var4, 95);
          this.refreshLayout((byte) 112);
          stackIn_1_0 = var4;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_5_0 = var4_ref;
          stackIn_5_1 = new StringBuilder().append("ge.I(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          stackIn_9_0 = stackIn_5_0;
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(',');
          if (param1 == null) {
            stackIn_10_0 = stackIn_9_0;
            stackIn_10_2 = "null";
          } else {
            stackIn_10_0 = stackIn_5_0;
            stackIn_10_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    private final void closeStatusNotice(boolean param0) {
        if (!this.field_P) {
          return;
        }
        try {
          this.field_P = false;
          if (!param0) {
            FullscreenStatusDialog.advanceLobbyPanelTransitions(false, true);
          }
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "ge.J(" + param0 + ')');
        }
    }

    FullscreenStatusDialog(ModalDialogHost param0, FullscreenNoticeType param1) {
        super(param0, 200, 150);
        Object stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        Object stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        Object stackIn_20_0 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        Object var3 = null;
        String var5 = null;
        UiWidget var6 = null;
        UiWidget var7 = null;
        try {
          var3 = null;
          if (NoticeStyleAndSpriteSupport.field_a == param1) {
            var3 = Chess.field_D;
          } else {
            if (NanoFrameTimer.field_k == param1) {
              this.field_C = this.field_C + 10;
              var5 = NineSlicePanelSprites.field_c;
              if (!ClientOverlayAndReplySupport.canUseAdaptiveDisplaySize(124)) {
                var6 = new UiWidget(var5, (WidgetEventListener) null);
                var6.field_C = 80;
                var6.field_y = this.field_y;
                var6.field_r = 50;
                var6.field_u = 0;
                var6.field_n = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(ChatAndFontSupport.field_a, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
                this.addChild(var6, 95);
                this.field_gb = this.createCloseButton(MarkerSliderRenderer.field_m, (WidgetEventListener) (this), 30);
                return;
              }
              var3 = NineSlicePanelSprites.field_d;
              this.field_C = this.field_C + 20;
            } else {
              if (CacheEntry.field_t == param1) {
                this.field_C = this.field_C + 30;
                var3 = AccountCreationResultPanel.field_Gb;
              }
            }
          }
          var7 = new UiWidget((String) (var3), (WidgetEventListener) null);
          var7.field_C = 80;
          var7.field_y = this.field_y;
          var7.field_r = 50;
          var7.field_u = 0;
          var7.field_n = (WidgetRenderer) ((Object) new DefaultTextWidgetRenderer(ChatAndFontSupport.field_a, 10, 10, 0, 10, 16777215, -1, 1, 0, 16, 0, 0, true));
          this.addChild(var7, 95);
          this.field_gb = this.createCloseButton(MarkerSliderRenderer.field_m, (WidgetEventListener) (this), 30);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_15_0 = var3;
          stackIn_15_1 = new StringBuilder().append("ge.<init>(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          stackIn_19_0 = stackIn_15_0;
          stackIn_19_1 = ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',');
          if (param1 == null) {
            stackIn_20_0 = stackIn_19_0;
            stackIn_20_2 = "null";
          } else {
            stackIn_20_0 = stackIn_15_0;
            stackIn_20_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) (stackIn_20_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static void handleCountryListResponse(String param0, byte param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 <= 25) {
            FullscreenStatusDialog.clearFullscreenAndArchiveReferences(15);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("ge.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_cb = "Your game";
        field_eb = new int[1024];
        field_db = "Account created successfully!";
    }
}
