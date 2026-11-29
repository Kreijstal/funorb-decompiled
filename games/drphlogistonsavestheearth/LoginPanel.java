/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPanel extends DequeWidgetContainer implements TextFieldListener, WidgetActivationListener {
    private InteractiveWidget field_P;
    static int field_N;
    private InteractiveWidget field_S;
    private EditableTextField field_L;
    private String field_J;
    static int[] field_Q;
    static int field_R;
    static IndexedSprite[] field_O;
    private boolean field_U;
    private InteractiveWidget field_K;
    private boolean field_V;
    private boolean field_T;
    private EditableTextField field_M;

    public final void onTextSubmitted(EditableTextField param0, byte param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 != 83) {
            return;
          }
          if (param0 == this.field_L) {
            this.field_M.takeFocus(false, (UiWidget) (this));
          }
          if (param0 == this.field_M) {
            this.submitLogin((byte) -121);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_10_0 = var3;
          stackIn_10_1 = new StringBuilder().append("wa.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearLoginPanelReferences(int param0) {
        field_Q = null;
        if (param0 != -11179) {
          LoginPanel.updateMembershipSlidesWithIntGuard(75, false);
        }
        field_O = null;
    }

    private final void submitLogin(byte param0) {
        if (AwtRasterBuffer.canSubmitLoginWithoutBothFields(-1) ||
          !(0 >= this.field_L.field_p.length()) &&
          !(this.field_M.field_p.length() <= 0)) {
          AccountFormSupport.submitLoginFields(param0 ^ 32, this.field_L.field_p, this.field_M.field_p);
        }
        if (param0 != -121) {
          this.submitLogin((byte) -63);
        }
    }

    final void clearCredentials(int param0) {
        if (param0 != 134) {
          this.field_P = (InteractiveWidget) null;
        }
        this.field_L.clearText((byte) 88);
        this.field_M.clearText((byte) 88);
    }

    public final void onTextChanged(boolean param0, EditableTextField param1) {
        try {
          if (!param0) {
            field_O = (IndexedSprite[]) null;
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "wa.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final String getAccountIdentifier(boolean param0) {
        if (param0) {
          this.submitLogin((byte) 79);
        }
        if (null == this.field_L.field_p) {
          return "";
        }
        return this.field_L.field_p;
    }

    final static void openExternalUrl(String param0, boolean param1, java.applet.Applet param2, byte param3) {
        try {
          RuntimeException stackIn_12_0 = null;
          StringBuilder stackIn_12_1 = null;
          String stackIn_13_2 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          java.net.MalformedURLException var4 = null;
          RuntimeException var4_ref = null;
          try {
            if (param3 != 9) {
              LoginPanel.applyOverlaySpacingGuard((byte) 5);
            }
            if (PlatformTaskDispatcher.field_r.startsWith("win") &&
              AccountServiceResult.openHttpUrlOnWindows(param0, 0)) {
              return;
            }
            try {
              param2.getAppletContext().showDocument(new java.net.URL(param0), "_blank");
            } catch (java.net.MalformedURLException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = (java.net.MalformedURLException) (Object) decompiledCaughtException;
              ArchiveNetworkClient.reportClientError((Throwable) null, "MGR1: " + param0, 10);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var4_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_12_0 = var4_ref;
            stackIn_12_1 = new StringBuilder().append("wa.H(");
            if (param0 == null) {
              stackIn_13_2 = "null";
            } else {
              stackIn_13_2 = "{...}";
            }
            stackIn_15_1 = ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param3).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        if (null != this.field_J) {
          DualLinkNode.field_i.drawParagraph(this.field_J, 20 + (param0 + this.field_o), this.field_m + (param3 + 15), this.field_w - 40, this.field_k, 16777215, -1, 1, 0, DualLinkNode.field_i.field_x);
        }
        if (null != this.field_K) {
          SoftwareRasterizer.drawHorizontalLine(10 + param0, param3 + 134, -20 + this.field_w, 4210752);
        }
        super.drawWidget(param0, param1, param2, param3);
    }

    LoginPanel(String param0, String param1, boolean param2, boolean param3, boolean param4) {
        super(0, 0, 310, 190, (WidgetRenderer) null);
        LabeledWidgetContainer dupTemp$0 = null;
        LabeledWidgetContainer dupTemp$1 = null;
        boolean stackIn_4_1 = false;
        boolean stackIn_7_1 = false;
        boolean stackIn_10_1 = false;
        InteractiveWidget stackIn_18_1 = null;
        InteractiveWidget stackIn_18_2 = null;
        InteractiveWidget stackIn_19_1 = null;
        InteractiveWidget stackIn_19_2 = null;
        String stackIn_19_3 = null;
        RuntimeException stackIn_59_0 = null;
        StringBuilder stackIn_59_1 = null;
        String stackIn_60_2 = null;
        StringBuilder stackIn_62_1 = null;
        String stackIn_63_2 = null;
        RuntimeException decompiledCaughtException = null;
        TextButtonPainter var6 = null;
        RuntimeException var6_ref = null;
        BitmapFont var7 = null;
        String var8 = null;
        LoginMethod var9 = null;
        LabeledWidgetContainer var12 = null;
        LabeledWidgetContainer var13 = null;
        try {
          stackIn_4_1 = (param3);
          this.field_V = stackIn_4_1;
          this.field_J = param1;
          stackIn_7_1 = (param2);
          this.field_T = stackIn_7_1;
          stackIn_10_1 = (param4);
          this.field_U = stackIn_10_1;
          if (this.field_T && (this.field_V ||
            this.field_U)) {
            throw new IllegalStateException();
          }
          this.field_L = (EditableTextField) ((Object) new ValidatedTextField(param0, (WidgetEventListener) (this), 100));
          this.field_M = (EditableTextField) ((Object) new ValidatedTextField("", (WidgetEventListener) (this), 20));
          if (!this.field_T) {
            this.field_S = new InteractiveWidget(RankingAndProgressState.field_b, (WidgetEventListener) null);
            stackIn_18_1 = null;
            stackIn_18_2 = null;
            if (!this.field_U) {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = GameProgressQuery.field_m;
            } else {
              stackIn_19_1 = null;
              stackIn_19_2 = null;
              stackIn_19_3 = TrackedSoundEffect.field_m;
            }
            this.field_P = new InteractiveWidget(stackIn_19_3, (WidgetEventListener) null);
            if (this.field_V) {
              this.field_K = new InteractiveWidget(QuickChatPhrase.field_v, (WidgetEventListener) (this));
            }
          } else {
            this.field_S = new InteractiveWidget(DrPhlogistonSavesTheEarth.field_E, (WidgetEventListener) null);
            this.field_P = new InteractiveWidget(ProxyAuthenticationRequiredException.field_d, (WidgetEventListener) null);
            this.field_L.field_E = false;
          }
          this.field_L.field_l = (WidgetRenderer) ((Object) new BeveledTextFieldPainter(10000536));
          this.field_M.field_l = (WidgetRenderer) ((Object) new MaskedTextFieldPainter(10000536));
          var6 = new TextButtonPainter();
          this.field_S.field_l = (WidgetRenderer) ((Object) var6);
          if (null != this.field_P) {
            this.field_P.field_l = (WidgetRenderer) ((Object) var6);
          }
          this.field_L.field_v = LevelActor.field_x;
          if (this.field_K != null) {
            this.field_K.field_l = (WidgetRenderer) ((Object) var6);
          }
          if (null != this.field_K) {
            this.field_K.field_v = QuickChatPhrase.field_w;
          }
          if (!this.field_T) {
            if (!this.field_U) {
              this.field_P.field_l = (WidgetRenderer) ((Object) new HyperlinkPainter());
            } else {
              this.field_P.field_v = AccountRegistrationPanel.field_X;
              this.field_P.field_l = (WidgetRenderer) ((Object) new HyperlinkPainter());
            }
          } else {
            this.field_P.field_v = ProxySocketConnector.field_l;
          }
          this.field_m = 15;
          var7 = DualLinkNode.field_i;
          if (this.field_J != null) {
            this.field_m = this.field_m + (var7.textHeight(this.field_J, -40 + this.field_w, var7.field_x) + 5);
          }
          var8 = IndexedSpriteFrameLoader.field_b;
          var9 = SecondaryNodeDeque.readRememberedLoginMethod(AppletAccess.getActiveApplet(-117), (byte) -87);
          if (var9 == Cp1252TextSupport.field_d) {
            var8 = RankingAndProgressState.field_c;
          } else {
            if (var9 == ProxySocketConnector.field_q) {
              var8 = NineSliceFrame.field_b;
            }
          }
          dupTemp$0 = new LabeledWidgetContainer(10, this.field_m, this.field_w - 20, 25, this.field_L, false, 80, 3, var7, 16777215, var8);
          var12 = dupTemp$0;
          this.addChild(dupTemp$0, (byte) 53);
          this.field_m = this.field_m + (((UiWidget) ((Object) var12)).field_k + 5);
          dupTemp$1 = new LabeledWidgetContainer(10, this.field_m, -20 + this.field_w, 25, this.field_M, false, 80, 3, var7, 16777215, IntHashTable.field_a);
          var13 = dupTemp$1;
          this.addChild(dupTemp$1, (byte) 77);
          this.field_m = this.field_m + (((UiWidget) ((Object) var13)).field_k + 5);
          this.field_S.field_u = (WidgetEventListener) (this);
          if (this.field_K != null) {
            this.field_K.field_u = (WidgetEventListener) (this);
          }
          if (this.field_P != null) {
            this.field_P.field_u = (WidgetEventListener) (this);
          }
          if (null != this.field_K) {
            this.field_S.setBounds(this.field_m, 30, 85, 16535, -95 + this.field_w);
            this.field_m = this.field_m + 60;
          } else {
            this.field_S.setBounds(this.field_m, 30, 8, 16535, -16 + this.field_w);
            this.field_m = this.field_m + 35;
          }
          if (this.field_K != null) {
            this.field_K.setBounds(this.field_m, 30, 8, 16535, -6 + (this.field_w - 10));
            this.field_m = this.field_m + 35;
          }
          if (this.field_P != null) {
            if (!this.field_T &&
              !this.field_U) {
              this.field_P.setBounds(this.field_m, 20, 8, 16535, 40);
              this.field_m = this.field_m + 25;
            } else {
              this.field_P.setBounds(this.field_m, 30, 8, 16535, -6 + (this.field_w - 10));
              this.field_m = this.field_m + 35;
            }
          }
          this.setBounds(0, 3 + this.field_m, 0, 16535, this.field_w);
          this.addChild(this.field_S, (byte) 89);
          if (null != this.field_K) {
            this.addChild(this.field_K, (byte) 90);
          }
          if (this.field_P != null) {
            this.addChild(this.field_P, (byte) 54);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_59_0 = var6_ref;
          stackIn_59_1 = new StringBuilder().append("wa.<init>(");
          if (param0 == null) {
            stackIn_60_2 = "null";
          } else {
            stackIn_60_2 = "{...}";
          }
          stackIn_62_1 = ((StringBuilder) (Object) stackIn_59_1).append(stackIn_60_2).append(',');
          if (param1 == null) {
            stackIn_63_2 = "null";
          } else {
            stackIn_63_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_59_0), ((StringBuilder) (Object) stackIn_62_1).append(stackIn_63_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final boolean handleKey(int param0, char param1, UiWidget param2, int param3) {
        RuntimeException var5 = null;
        boolean stackIn_9_0 = false;
        boolean stackIn_13_0 = false;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (super.handleKey(param0, param1, param2, 72)) {
            return true;
          }
          if (param3 <= 63) {
            this.field_S = (InteractiveWidget) null;
          }
          if (param0 == 98) {
            stackIn_9_0 = this.focusPreviousChild(param2, 65535);
            return stackIn_9_0;
          }
          if (99 != param0) {
            return false;
          }
          stackIn_13_0 = this.focusNextChild(param2, (byte) 98);
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_16_0 = var5;
          stackIn_16_1 = new StringBuilder().append("wa.BA(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param3).append(')').toString());
        }
    }

    public final void onWidgetActivated(int param0, int param1, boolean param2, InteractiveWidget param3, int param4) {
        int var7 = 0;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var6 = null;
        java.applet.Applet var8 = null;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          if (this.field_S != param3) {
            if (param3 == this.field_K) {
              IsaacRandom.showAccountCreationForm(!param2);
            } else {
              if (this.field_P == param3) {
                if (this.field_T) {
                  AppletSessionSupport.requestAlternateLoginAction(param2);
                } else {
                  if (this.field_U) {
                    LevelProjectile.showAlternateAccountPanel((byte) 89);
                  } else {
                    GuestSessionSupport.requestGuestLogin((byte) 75);
                  }
                }
              }
            }
          } else {
            this.submitLogin((byte) -121);
          }
          if (!param2) {
            var8 = (java.applet.Applet) null;
            LoginPanel.openExternalUrl((String) null, true, (java.applet.Applet) null, (byte) -7);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_20_0 = var6;
          stackIn_20_1 = new StringBuilder().append("wa.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param4).append(')').toString());
        }
    }

    final static void applyOverlaySpacingGuard(byte param0) {
        if (param0 != -43) {
          field_R = -56;
        }
    }

    final static int updateMembershipSlides(byte param0, boolean param1) {
        int stackIn_62_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_75_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          MatchingFieldValidator.field_w = MatchingFieldValidator.field_w + 65536;
          while (65536 <= ProgressPacketAndFixedPointSupport.multiplyFixedPoint16(false, MatchingFieldValidator.field_w, StrongCacheEntry.field_G)) {
            ModalDialogHost.field_L = ModalDialogHost.field_L + 1;
            MatchingFieldValidator.field_w = MatchingFieldValidator.field_w - StrongCacheEntry.field_G;
          }
          var2_int = -1;
          if (null != ClientException.field_e) {
            var2_int = ClientException.field_e.length;
          } else {
            if (ByteStorage.field_c != null) {
              var2_int = ByteStorage.field_c.length;
            }
          }
          var3 = -10 / ((param0 + 62) / 33);
          if (var2_int != -1) {
            boolean decompiledFrameRemainder0 = true;
            if (StrongCacheEntry.field_D > InterfaceThemeAndRosterSupport.field_b) {
              InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b + 1;
              if (StrongCacheEntry.field_F < InterfaceThemeAndRosterSupport.field_b && (null == ClientException.field_e ||
                null == ClientException.field_e[MusicPatch.field_k])) {
                InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (StrongCacheEntry.field_D <= InterfaceThemeAndRosterSupport.field_b &&
                  ClientException.field_e[(1 + MusicPatch.field_k) % var2_int] == null) {
                  InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b - 1;
                }
              }
            }
            if (StrongCacheEntry.field_D <= InterfaceThemeAndRosterSupport.field_b) {
              ModalDialog.field_L = MusicPatch.field_k;
              if (!TextButtonPainter.field_B) {
                MusicPatch.field_k = MusicPatch.field_k - 1;
                if (MusicPatch.field_k < 0) {
                  MusicPatch.field_k = MusicPatch.field_k + var2_int;
                }
              } else {
                MusicPatch.field_k = MusicPatch.field_k + 1;
                if (MusicPatch.field_k >= var2_int) {
                  MusicPatch.field_k = MusicPatch.field_k - var2_int;
                }
              }
              InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b - StrongCacheEntry.field_D;
            }
            if (InterfaceThemeAndRosterSupport.field_b > StrongCacheEntry.field_F) {
              TextButtonPainter.field_B = true;
            }
          }
          if (ByteArrayPoolSupport.field_c != null) {
            var4 = 357 - ByteArrayPoolSupport.field_c.field_C / 2;
            var5 = 0;
            if (LevelArchiveSupport.field_f != 0 &&
              var4 < RegistrationAgreementPane.field_R &&
              RegistrationAgreementPane.field_R < var4 + ByteArrayPoolSupport.field_c.field_w) {
              if (FullscreenStatusDialog.field_gb > -ByteArrayPoolSupport.field_c.field_y + 269 &&
                FullscreenStatusDialog.field_gb < 269) {
                TextButtonPainter.field_B = false;
                var5 = 1;
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_D;
              }
              if (FullscreenStatusDialog.field_gb > 586 &&
                FullscreenStatusDialog.field_gb < ByteArrayPoolSupport.field_c.field_y + 586) {
                var5 = 1;
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_D;
                TextButtonPainter.field_B = true;
              }
            }
            if (var5 == 0 &&
              StrongCacheEntry.field_F < InterfaceThemeAndRosterSupport.field_b &&
              ClientPreferencesSupport.field_g > var4 &&
              ClientPreferencesSupport.field_g < var4 + ByteArrayPoolSupport.field_c.field_w) {
              if (-ByteArrayPoolSupport.field_c.field_y + 269 < ParticleTrail.field_c &&
                ParticleTrail.field_c < 269) {
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_F;
              }
              if (ParticleTrail.field_c > 586 &&
                ByteArrayPoolSupport.field_c.field_y + 586 > ParticleTrail.field_c) {
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_F;
              }
            }
          }
          if (param1) {
            ArchiveRequest.field_w.updatePointerSelection(0, DelegatingCanvas.findMembershipButtonAtPoint(ClientPreferencesSupport.field_g, -13412, ParticleTrail.field_c), DelegatingCanvas.findMembershipButtonAtPoint(RegistrationAgreementPane.field_R, -13412, FullscreenStatusDialog.field_gb));
            if (ArchiveRequest.field_w.isClickOrConfirmRequested((byte) -82)) {
              if (ArchiveRequest.field_w.field_f == 0) {
                stackIn_62_0 = 3;
                return stackIn_62_0;
              }
              if (1 == ArchiveRequest.field_w.field_f) {
                stackIn_65_0 = 2;
                return stackIn_65_0;
              }
            }
            while (ClientFrameQueues.pollKeyboardEvent(83)) {
              ArchiveRequest.field_w.handleArrowNavigation(0, (byte) 123);
              if (ArchiveRequest.field_w.isClickOrConfirmRequested((byte) -82)) {
                if (ArchiveRequest.field_w.field_f == 0) {
                  stackIn_72_0 = 3;
                  return stackIn_72_0;
                }
                if (ArchiveRequest.field_w.field_f == 1) {
                  stackIn_75_0 = 1;
                  return stackIn_75_0;
                }
              }
              if (AchievementArtwork.field_c != 13) {
                continue;
              }
              stackIn_79_0 = 1;
              return stackIn_79_0;
            }
          }
          stackIn_81_0 = 0;
          return stackIn_81_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "wa.E(" + param0 + ',' + param1 + ')');
        }
    }

    final void setAccountAndClearPassword(byte param0, String param1) {
        EditableTextField var3 = null;
        String var4 = null;
        try {
          if (param0 < 24) {
            this.field_M = (EditableTextField) null;
          }
          var3 = this.field_L;
          var4 = param1;
          var3.setText(false, var4, -19116);
          this.field_M.clearText((byte) 88);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "wa.P(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_Q = new int[75];
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static int updateMembershipSlidesWithIntGuard(int param0, boolean param1) {
        int stackIn_62_0 = 0;
        int stackIn_65_0 = 0;
        int stackIn_72_0 = 0;
        int stackIn_75_0 = 0;
        int stackIn_79_0 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          MatchingFieldValidator.field_w = MatchingFieldValidator.field_w + 65536;
          while (65536 <= ProgressPacketAndFixedPointSupport.multiplyFixedPoint16(false, MatchingFieldValidator.field_w, StrongCacheEntry.field_G)) {
            ModalDialogHost.field_L = ModalDialogHost.field_L + 1;
            MatchingFieldValidator.field_w = MatchingFieldValidator.field_w - StrongCacheEntry.field_G;
          }
          var2_int = -1;
          if (null != ClientException.field_e) {
            var2_int = ClientException.field_e.length;
          } else {
            if (ByteStorage.field_c != null) {
              var2_int = ByteStorage.field_c.length;
            }
          }
          var3 = -10 / ((param0 + 62) / 33);
          if (var2_int != -1) {
            boolean decompiledFrameRemainder0 = true;
            if (StrongCacheEntry.field_D > InterfaceThemeAndRosterSupport.field_b) {
              InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b + 1;
              if (StrongCacheEntry.field_F < InterfaceThemeAndRosterSupport.field_b && (null == ClientException.field_e ||
                null == ClientException.field_e[MusicPatch.field_k])) {
                InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b - 1;
                decompiledFrameRemainder0 = false;
              }
              else {
                if (StrongCacheEntry.field_D <= InterfaceThemeAndRosterSupport.field_b &&
                  ClientException.field_e[(1 + MusicPatch.field_k) % var2_int] == null) {
                  InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b - 1;
                }
              }
            }
            if (StrongCacheEntry.field_D <= InterfaceThemeAndRosterSupport.field_b) {
              ModalDialog.field_L = MusicPatch.field_k;
              if (!TextButtonPainter.field_B) {
                MusicPatch.field_k = MusicPatch.field_k - 1;
                if (MusicPatch.field_k < 0) {
                  MusicPatch.field_k = MusicPatch.field_k + var2_int;
                }
              } else {
                MusicPatch.field_k = MusicPatch.field_k + 1;
                if (MusicPatch.field_k >= var2_int) {
                  MusicPatch.field_k = MusicPatch.field_k - var2_int;
                }
              }
              InterfaceThemeAndRosterSupport.field_b = InterfaceThemeAndRosterSupport.field_b - StrongCacheEntry.field_D;
            }
            if (InterfaceThemeAndRosterSupport.field_b > StrongCacheEntry.field_F) {
              TextButtonPainter.field_B = true;
            }
          }
          if (ByteArrayPoolSupport.field_c != null) {
            var4 = 357 - ByteArrayPoolSupport.field_c.field_C / 2;
            var5 = 0;
            if (LevelArchiveSupport.field_f != 0 &&
              var4 < RegistrationAgreementPane.field_R &&
              RegistrationAgreementPane.field_R < var4 + ByteArrayPoolSupport.field_c.field_w) {
              if (FullscreenStatusDialog.field_gb > -ByteArrayPoolSupport.field_c.field_y + 269 &&
                FullscreenStatusDialog.field_gb < 269) {
                TextButtonPainter.field_B = false;
                var5 = 1;
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_D;
              }
              if (FullscreenStatusDialog.field_gb > 586 &&
                FullscreenStatusDialog.field_gb < ByteArrayPoolSupport.field_c.field_y + 586) {
                var5 = 1;
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_D;
                TextButtonPainter.field_B = true;
              }
            }
            if (var5 == 0 &&
              StrongCacheEntry.field_F < InterfaceThemeAndRosterSupport.field_b &&
              ClientPreferencesSupport.field_g > var4 &&
              ClientPreferencesSupport.field_g < var4 + ByteArrayPoolSupport.field_c.field_w) {
              if (-ByteArrayPoolSupport.field_c.field_y + 269 < ParticleTrail.field_c &&
                ParticleTrail.field_c < 269) {
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_F;
              }
              if (ParticleTrail.field_c > 586 &&
                ByteArrayPoolSupport.field_c.field_y + 586 > ParticleTrail.field_c) {
                InterfaceThemeAndRosterSupport.field_b = StrongCacheEntry.field_F;
              }
            }
          }
          if (param1) {
            ArchiveRequest.field_w.updatePointerSelection(0, DelegatingCanvas.findMembershipButtonAtPoint(ClientPreferencesSupport.field_g, -13412, ParticleTrail.field_c), DelegatingCanvas.findMembershipButtonAtPoint(RegistrationAgreementPane.field_R, -13412, FullscreenStatusDialog.field_gb));
            if (ArchiveRequest.field_w.isClickOrConfirmRequested((byte) -82)) {
              if (ArchiveRequest.field_w.field_f == 0) {
                stackIn_62_0 = 3;
                return stackIn_62_0;
              }
              if (1 == ArchiveRequest.field_w.field_f) {
                stackIn_65_0 = 2;
                return stackIn_65_0;
              }
            }
            while (ClientFrameQueues.pollKeyboardEvent(83)) {
              ArchiveRequest.field_w.handleArrowNavigation(0, (byte) 123);
              if (ArchiveRequest.field_w.isClickOrConfirmRequested((byte) -82)) {
                if (ArchiveRequest.field_w.field_f == 0) {
                  stackIn_72_0 = 3;
                  return stackIn_72_0;
                }
                if (ArchiveRequest.field_w.field_f == 1) {
                  stackIn_75_0 = 1;
                  return stackIn_75_0;
                }
              }
              if (AchievementArtwork.field_c != 13) {
                continue;
              }
              stackIn_79_0 = 1;
              return stackIn_79_0;
            }
          }
          stackIn_81_0 = 0;
          return stackIn_81_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var2), "wa.E(" + param0 + ',' + param1 + ')');
        }
    }
}
