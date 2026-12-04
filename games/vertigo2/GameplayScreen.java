/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameplayScreen {
    private int field_N;
    private IntrusiveDeque field_z;
    private PlayerState[][] field_K;
    boolean field_i;
    static UiPanel field_l;
    private boolean[] field_p;
    private long field_j;
    private int field_x;
    private LevelSimulation field_m;
    int field_s;
    private int field_k;
    private int[] field_q;
    private boolean field_A;
    private int[] field_L;
    private int field_v;
    private int field_y;
    static String field_O;
    private int field_M;
    static String field_d;
    private Sprite field_b;
    static String field_e;
    private boolean field_g;
    private LevelRenderer field_G;
    MatchSession field_D;
    private int field_u;
    private int field_t;
    private boolean field_o;
    private float field_I;
    private int field_C;
    static int field_f;
    private float field_E;
    private OutgoingPlayerInputQueue field_a;
    private boolean field_w;
    private int field_r;
    int field_h;
    private boolean[] field_F;
    int field_B;
    private int field_J;
    private boolean field_c;
    private int field_n;
    private int field_H;

    private final void queueAchievementAward(int param0, int param1, int param2) {
        RuntimeException runtimeException = null;
        int var4_int = 0;
        int var5 = 0;
        int var6 = 0;
        int stackIn_17_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 1220) {
            return;
          }
          var4_int = 1 << param1;
          if ((TextFieldStyle.field_z & var4_int) != 0) {
            return;
          }
          TextFieldStyle.field_z = TextFieldStyle.field_z | var4_int;
          var5 = param1;
          if (LobbyAndRasterUtilities.field_d != null &&
            LobbyAndRasterUtilities.field_d.field_B >= 0 &&
            null == AccountCreationResultPanel.field_pb) {
            stackIn_17_0 = ((1 << var5 & RectangleTexturePrimitive.field_j) == 0) ? 0 : 1;
            var6 = stackIn_17_0;
            if (var6 == 0) {
              RectangleTexturePrimitive.field_j = RectangleTexturePrimitive.field_j | 1 << var5;
              AccountCreationSupport.field_b = AccountCreationSupport.field_b - (1 << var5);
            }
          }
          TextureDrawingPrimitive.field_e = TextureDrawingPrimitive.field_e | var4_int;
          LevelRenderable.field_b.addFirst(new QueuedPlayerSlot(param1), false);
          if (!this.field_c) {
            ProgressDialog.field_eb.addFirst(new CampaignProgressUpdate(param1, param2, RectangleTexturePrimitive.field_j, AccountCreationSupport.field_b, GrowableIntArray.field_j, RasterSpanAndClientResources.field_c), false);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "tr.M(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void sendTimeAttackCompletion(int param0, int param1) {
        try {
          LobbyRoom.field_Wb.writeCipheredByte(64, 122);
          LobbyRoom.field_Wb.writeByte(22, 119);
          LobbyRoom.field_Wb.writeByte(1, -98);
          LobbyRoom.field_Wb.writeByte(param0, param1 + 24174);
          LobbyRoom.field_Wb.writeInt(this.field_D.field_l[this.field_B].field_H, param1 ^ param1);
          LobbyRoom.field_Wb.writeInt(ClientWidgetTheme.field_e, param1 ^ -24066);
          LobbyRoom.field_Wb.writeInt(RichTextLayout.field_l, param1 + 24066);
          LobbyRoom.field_Wb.writeInt(ChatPanelTransitionState.field_b, param1 ^ -24066);
          LobbyRoom.field_Wb.writeInt(MatchSession.field_k, 0);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "tr.J(" + param0 + ',' + param1 + ')');
        }
    }

    final void sendRematchRequest(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != -27588) {
            this.resetAvatarEffects(-118);
          }
          if (!this.field_o) {
            throw new IllegalStateException();
          }
          LobbyRoom.field_Wb.writeCipheredByte(61, param0 + 27710);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "tr.N(" + param0 + ')');
        }
    }

    final void sendResignRequest(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (!this.field_o) {
            throw new IllegalStateException();
          }
          LobbyRoom.field_Wb.writeCipheredByte(60, 123);
          if (!param0) {
            this.resetAvatarEffects(113);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "tr.P(" + param0 + ')');
        }
    }

    public static void clearGameplayScreenResources(boolean param0) {
        field_l = null;
        field_O = null;
        field_d = null;
        if (param0) {
          return;
        }
        try {
          field_e = null;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "tr.L(" + param0 + ')');
        }
    }

    final void updateGameplayInputAndSimulation(boolean param0, boolean param1) {
        LevelRenderer stackIn_469_0 = null;
        LevelSimulation stackIn_469_1 = null;
        int stackIn_469_2 = 0;
        boolean stackIn_472_3 = false;
        OutgoingPlayerInputQueue stackIn_537_0 = null;
        boolean stackIn_538_1 = false;
        boolean stackIn_607_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        long var5_long = 0L;
        int var6 = 0;
        long var7_long = 0L;
        int var7 = 0;
        long var9 = 0L;
        float var11 = 0.0f;
        int var12 = 0;
        var12 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_B >= 0) {
            var3_int = this.field_o ? 1 : 0;
            var4 = this.field_D.field_l[this.field_B].field_W;
            if (var3_int != 0) {
              var4 = 0;
            }
            if (!LobbyAndRasterUtilities.field_d.field_c ||
              var12 != 0) {
              var5 = (DebouncedFieldValidator.field_f ^ LobbyAndRasterUtilities.field_d.field_s) % 8;
              switch (var5) {
                case 0:
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h - 1;
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u + ProxySocketConnector.field_e;
                  break;
                case 1:
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u + AccountNameLoginRequest.field_h;
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e - 1;
                  break;
                case 3:
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u - AccountNameLoginRequest.field_h;
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e + 1;
                  break;
                case 6:
                  RichTextWidget.field_R = RichTextWidget.field_R - ProxySocketConnector.field_e;
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h - 1;
                default:
                  break;
                case 7:
                  RichTextWidget.field_R = RichTextWidget.field_R - AccountNameLoginRequest.field_h;
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e - 1;
                  if (var12 == 0) {
                    break;
                  }
                case 5:
                  RichTextWidget.field_R = RichTextWidget.field_R + AccountNameLoginRequest.field_h;
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e + 1;
                  if (var12 == 0) {
                    break;
                  }
                case 4:
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h + 1;
                  RichTextWidget.field_R = RichTextWidget.field_R + ProxySocketConnector.field_e;
                  if (var12 == 0) {
                    break;
                  }
                case 2:
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u - ProxySocketConnector.field_e;
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h + 1;
                  break;
              }
              var5 = (LobbyAndRasterUtilities.field_d.field_s ^ DebouncedFieldValidator.field_f + var4) % 5;
              switch (var5) {
                default:
                  break;
                case 4:
                  GrowableIntArray.field_j = GrowableIntArray.field_j - 1;
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b - RasterSpanAndClientResources.field_c;
                  if (var12 == 0) {
                    break;
                  }
                case 3:
                  GrowableIntArray.field_j = GrowableIntArray.field_j + 1;
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b + RasterSpanAndClientResources.field_c;
                  if (var12 == 0) {
                    break;
                  }
                case 2:
                  RasterSpanAndClientResources.field_c = RasterSpanAndClientResources.field_c - 1;
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b - GrowableIntArray.field_j;
                  if (var12 == 0) {
                    break;
                  }
                case 1:
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b + GrowableIntArray.field_j;
                  RasterSpanAndClientResources.field_c = RasterSpanAndClientResources.field_c + 1;
                  if (var12 == 0) {
                    break;
                  }
                case 0:
                  RectangleTexturePrimitive.field_j = RectangleTexturePrimitive.field_j | RasterSpanAndClientResources.field_c + AccountCreationSupport.field_b << 17;
                  break;
              }
              var5 = (ClientRuntimeState.field_u + DebouncedFieldValidator.field_f * ProxySocketConnector.field_e) % 8;
              switch (var5) {
                case 2:
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + LobbyLayoutAndPacketState.field_g;
                  BirthDateValidator.field_k = BirthDateValidator.field_k + 1;
                  break;
                case 3:
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g + 1;
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + BirthDateValidator.field_k;
                  break;
                case 4:
                  BirthDateValidator.field_k = BirthDateValidator.field_k + 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + LobbyLayoutAndPacketState.field_g;
                default:
                  break;
                case 7:
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g - 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c - BirthDateValidator.field_k;
                  if (var12 == 0) {
                    break;
                  }
                case 6:
                  BirthDateValidator.field_k = BirthDateValidator.field_k - 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c - LobbyLayoutAndPacketState.field_g;
                  if (var12 == 0) {
                    break;
                  }
                case 5:
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + BirthDateValidator.field_k;
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g + 1;
                  if (var12 == 0) {
                    break;
                  }
                case 1:
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B - BirthDateValidator.field_k;
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g - 1;
                  if (var12 == 0) {
                    break;
                  }
                case 0:
                  BirthDateValidator.field_k = BirthDateValidator.field_k - 1;
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B - LobbyLayoutAndPacketState.field_g;
                  break;
              }
              switch (var5) {
                case 1:
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e - RichTextLayout.field_l;
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b - 1;
                  if (var12 == 0) {
                    break;
                  }
                  break;
                case 2:
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e + ChatPanelTransitionState.field_b;
                  RichTextLayout.field_l = RichTextLayout.field_l + 1;
                  if (var12 == 0) {
                    break;
                  }
                  break;
                case 3:
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b + 1;
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e + RichTextLayout.field_l;
                  if (var12 == 0) {
                    break;
                  }
                  break;
                case 5:
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b + 1;
                  MatchSession.field_k = MatchSession.field_k + RichTextLayout.field_l;
                  if (var12 == 0) {
                    break;
                  }
                default:
                  break;
                case 7:
                  MatchSession.field_k = MatchSession.field_k - RichTextLayout.field_l;
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b - 1;
                  if (var12 == 0) {
                    break;
                  }
                case 6:
                  MatchSession.field_k = MatchSession.field_k - ChatPanelTransitionState.field_b;
                  RichTextLayout.field_l = RichTextLayout.field_l - 1;
                  if (var12 == 0) {
                    break;
                  }
                case 4:
                  MatchSession.field_k = MatchSession.field_k + ChatPanelTransitionState.field_b;
                  RichTextLayout.field_l = RichTextLayout.field_l + 1;
                  if (var12 == 0) {
                    break;
                  }
                case 0:
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e - ChatPanelTransitionState.field_b;
                  RichTextLayout.field_l = RichTextLayout.field_l - 1;
                  break;
              }
            }
          }
          if (this.field_D.field_r.getSimulationPhase(9979) == 0 &&
            this.field_D.field_r.field_n < 100) {
            LinearRemapTextureFilter.playClientMusicTrack(MatchingFieldValidator.field_o, false, 4);
          }
          var3_int = this.field_D.getLevelIndex(-6133);
          if (null == GameMenuScreen.field_e &&
            this.field_D.field_r.getSimulationPhase(9979) == 1) {
            LinearRemapTextureFilter.playClientMusicTrack(WeaveTextureFilter.field_B[var3_int % WeaveTextureFilter.field_B.length], false, 4);
          }
          this.field_s = this.field_s - 1;
          if (this.field_s == 0) {
            this.field_y = this.field_y + (this.field_D.field_q - this.field_N);
            this.field_s = 50;
            this.field_J = this.field_J + 1;
            this.field_N = this.field_D.field_q;
          }
          boolean decompiledFrameCompleted0 = true;
          if (this.field_o) {
            boolean decompiledFrameRemainder2 = true;
            var4 = -this.field_M + this.field_u;
            if ((!(this.field_z.size(true) > 0) ||
              var4 < 10) &&
              (decompiledFrameRemainder2 = !(3 >= this.field_z.size(true)))) {
              while (!(this.field_z.size(true) <= 3)) {
                this.applyMatchInputBatch((IncomingPlayerInputBatch) (this.field_z.removeLast((byte) -43)), (byte) 11);
                if (var12 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              decompiledFrameRemainder2 = !(decompiledFrameCompleted0);
            }
            if ((decompiledFrameRemainder2) &&
              (decompiledFrameCompleted0)) {
              this.applyMatchInputBatch((IncomingPlayerInputBatch) (this.field_z.removeLast((byte) -43)), (byte) 11);
            }
            if (decompiledFrameCompleted0) {
              boolean decompiledFrameRemainder1 = true;
              var5_long = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(100);
              var7_long = var5_long - this.field_j;
              var9 = (long)(-400 + 20 * var4);
              if (var9 < var7_long) {
                this.field_E = this.field_E + 0.009999999776482582f;
              }
              if (!(var9 < var7_long) ||
                var12 != 0) {
                if (var9 <= var7_long) {
                  if (this.field_E < 1.0f) {
                    this.field_E = this.field_E + 0.009999999776482582f;
                    decompiledFrameRemainder1 = (var12 != 0);
                  }
                  if ((decompiledFrameRemainder1) &&
                    (this.field_E > 1.0f)) {
                    this.field_E = this.field_E - 0.009999999776482582f;
                    if (var12 != 0) {
                      this.field_E = this.field_E - 0.009999999776482582f;
                    }
                  }
                } else {
                  this.field_E = this.field_E - 0.009999999776482582f;
                }
              }
              var11 = -1.0f + this.field_E;
              if (var11 * var11 <= 0.00009999999747378752f) {
                this.field_E = 1.0f;
              }
              if (this.field_E > 5.0f) {
                this.field_E = 5.0f;
              }
              if (this.field_E < 0.009999999776482582f) {
                this.field_E = 0.009999999776482582f;
              }
              if (var12 != 0) {
                this.field_E = 1.0f;
              }
            }
          } else {
            this.field_E = 1.0f;
          }
          if (decompiledFrameCompleted0) {
            this.field_I = this.field_I + this.field_E;
            var4 = 0;
          }
          if (!param1) {
            this.applyNetworkSimulationSnapshot((BitPacketBuffer) null, 48);
          }
          if (param0) {
            if (this.field_o &&
              MouseWheelInput.field_a) {
            }
            if (!ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 43) &&
              MouseClickAndLobbyFrameState.field_c == 1 &&
              this.field_B >= 0) {
              var5 = this.field_o ? 1 : 0;
              var6 = this.field_D.field_l[this.field_B].field_W;
              if (var5 != 0) {
                var6 = 0;
              }
              if (!LobbyAndRasterUtilities.field_d.field_c) {
                var7 = (LobbyAndRasterUtilities.field_d.field_s ^ DebouncedFieldValidator.field_f) % 8;
                switch (var7) {
                  case 3:
                    ClientRuntimeState.field_u = ClientRuntimeState.field_u - AccountNameLoginRequest.field_h;
                    ProxySocketConnector.field_e = ProxySocketConnector.field_e + 1;
                    break;
                  case 4:
                    AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h + 1;
                    RichTextWidget.field_R = RichTextWidget.field_R + ProxySocketConnector.field_e;
                    break;
                  case 6:
                    RichTextWidget.field_R = RichTextWidget.field_R - ProxySocketConnector.field_e;
                    AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h - 1;
                  default:
                    break;
                  case 7:
                    RichTextWidget.field_R = RichTextWidget.field_R - AccountNameLoginRequest.field_h;
                    ProxySocketConnector.field_e = ProxySocketConnector.field_e - 1;
                    if (var12 == 0) {
                      break;
                    }
                  case 5:
                    RichTextWidget.field_R = RichTextWidget.field_R + AccountNameLoginRequest.field_h;
                    ProxySocketConnector.field_e = ProxySocketConnector.field_e + 1;
                    if (var12 == 0) {
                      break;
                    }
                  case 2:
                    AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h + 1;
                    ClientRuntimeState.field_u = ClientRuntimeState.field_u - ProxySocketConnector.field_e;
                    if (var12 == 0) {
                      break;
                    }
                  case 1:
                    ClientRuntimeState.field_u = ClientRuntimeState.field_u + AccountNameLoginRequest.field_h;
                    ProxySocketConnector.field_e = ProxySocketConnector.field_e - 1;
                    if (var12 == 0) {
                      break;
                    }
                  case 0:
                    AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h - 1;
                    ClientRuntimeState.field_u = ClientRuntimeState.field_u + ProxySocketConnector.field_e;
                    break;
                }
                var7 = (LobbyAndRasterUtilities.field_d.field_s ^ var6 + DebouncedFieldValidator.field_f) % 5;
                switch (var7) {
                  case 0:
                    RectangleTexturePrimitive.field_j = RectangleTexturePrimitive.field_j | AccountCreationSupport.field_b + RasterSpanAndClientResources.field_c << 17;
                    break;
                  case 2:
                    AccountCreationSupport.field_b = AccountCreationSupport.field_b - GrowableIntArray.field_j;
                    RasterSpanAndClientResources.field_c = RasterSpanAndClientResources.field_c - 1;
                    break;
                  case 3:
                    AccountCreationSupport.field_b = AccountCreationSupport.field_b + RasterSpanAndClientResources.field_c;
                    GrowableIntArray.field_j = GrowableIntArray.field_j + 1;
                  default:
                    break;
                  case 4:
                    AccountCreationSupport.field_b = AccountCreationSupport.field_b - RasterSpanAndClientResources.field_c;
                    GrowableIntArray.field_j = GrowableIntArray.field_j - 1;
                    if (var12 == 0) {
                      break;
                    }
                  case 1:
                    RasterSpanAndClientResources.field_c = RasterSpanAndClientResources.field_c + 1;
                    AccountCreationSupport.field_b = AccountCreationSupport.field_b + GrowableIntArray.field_j;
                    break;
                }
                var7 = (ClientRuntimeState.field_u + DebouncedFieldValidator.field_f * ProxySocketConnector.field_e) % 8;
                switch (var7) {
                  case 2:
                    BirthDateValidator.field_k = BirthDateValidator.field_k + 1;
                    RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + LobbyLayoutAndPacketState.field_g;
                    break;
                  case 3:
                    LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g + 1;
                    RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + BirthDateValidator.field_k;
                    break;
                  case 5:
                    LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g + 1;
                    AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + BirthDateValidator.field_k;
                    break;
                  case 6:
                    BirthDateValidator.field_k = BirthDateValidator.field_k - 1;
                    AudioAndDisplayState.field_c = AudioAndDisplayState.field_c - LobbyLayoutAndPacketState.field_g;
                  default:
                    break;
                  case 7:
                    LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g - 1;
                    AudioAndDisplayState.field_c = AudioAndDisplayState.field_c - BirthDateValidator.field_k;
                    if (var12 == 0) {
                      break;
                    }
                  case 4:
                    BirthDateValidator.field_k = BirthDateValidator.field_k + 1;
                    AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + LobbyLayoutAndPacketState.field_g;
                    if (var12 == 0) {
                      break;
                    }
                  case 1:
                    LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g - 1;
                    RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B - BirthDateValidator.field_k;
                    if (var12 == 0) {
                      break;
                    }
                  case 0:
                    RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B - LobbyLayoutAndPacketState.field_g;
                    BirthDateValidator.field_k = BirthDateValidator.field_k - 1;
                    break;
                }
                switch (var7) {
                  case 0:
                    ClientWidgetTheme.field_e = ClientWidgetTheme.field_e - ChatPanelTransitionState.field_b;
                    RichTextLayout.field_l = RichTextLayout.field_l - 1;
                    if (var12 == 0) {
                      break;
                    }
                    break;
                  case 5:
                    ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b + 1;
                    MatchSession.field_k = MatchSession.field_k + RichTextLayout.field_l;
                    if (var12 == 0) {
                      break;
                    }
                    break;
                  case 6:
                    RichTextLayout.field_l = RichTextLayout.field_l - 1;
                    MatchSession.field_k = MatchSession.field_k - ChatPanelTransitionState.field_b;
                    if (var12 == 0) {
                      break;
                    }
                  default:
                    break;
                  case 7:
                    MatchSession.field_k = MatchSession.field_k - RichTextLayout.field_l;
                    ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b - 1;
                    if (var12 == 0) {
                      break;
                    }
                  case 4:
                    MatchSession.field_k = MatchSession.field_k + ChatPanelTransitionState.field_b;
                    RichTextLayout.field_l = RichTextLayout.field_l + 1;
                    if (var12 == 0) {
                      break;
                    }
                  case 3:
                    ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b + 1;
                    ClientWidgetTheme.field_e = ClientWidgetTheme.field_e + RichTextLayout.field_l;
                    if (var12 == 0) {
                      break;
                    }
                  case 2:
                    RichTextLayout.field_l = RichTextLayout.field_l + 1;
                    ClientWidgetTheme.field_e = ClientWidgetTheme.field_e + ChatPanelTransitionState.field_b;
                    if (var12 == 0) {
                      break;
                    }
                  case 1:
                    ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b - 1;
                    ClientWidgetTheme.field_e = ClientWidgetTheme.field_e - RichTextLayout.field_l;
                    break;
                }
              }
            }
            var5 = 0;
            if (this.field_o) {
              if ((!MouseWheelInput.field_a) &&
                (!ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 49))) {
                var6 = this.field_G.getRequestedCameraHeading((byte) -126);
                if (UiPanel.field_eb[LeaderboardRequest.field_y] ||
                  UiPanel.field_eb[LevelRenderer.field_t]) {
                  var5 = var5 | ConstantMonochromeTextureFilter.field_B[(var6 + 0) % 4];
                }
                if (UiPanel.field_eb[StandardContentDialog.field_gb] ||
                  UiPanel.field_eb[ScrollableWidgetPane.field_Mb]) {
                  var5 = var5 | ConstantMonochromeTextureFilter.field_B[(var6 + 2) % 4];
                }
                if (UiPanel.field_eb[QuickChatPhraseDefinition.field_u] ||
                  UiPanel.field_eb[RichTextWidget.field_O]) {
                  var5 = var5 | ConstantMonochromeTextureFilter.field_B[(5 + var6) % 4];
                }
                if (UiPanel.field_eb[DiskCacheWorker.field_g] ||
                  UiPanel.field_eb[MandelbrotTextureFilter.field_E]) {
                  var5 = var5 | ConstantMonochromeTextureFilter.field_B[(var6 + 3) % 4];
                }
              }
            } else {
              var6 = this.field_G.getRequestedCameraHeading((byte) -126);
              if (UiPanel.field_eb[LeaderboardRequest.field_y] ||
                UiPanel.field_eb[LevelRenderer.field_t]) {
                var5 = var5 | ConstantMonochromeTextureFilter.field_B[(var6 + 0) % 4];
              }
              if (UiPanel.field_eb[StandardContentDialog.field_gb] ||
                UiPanel.field_eb[ScrollableWidgetPane.field_Mb]) {
                var5 = var5 | ConstantMonochromeTextureFilter.field_B[(var6 + 2) % 4];
              }
              if (UiPanel.field_eb[QuickChatPhraseDefinition.field_u] ||
                UiPanel.field_eb[RichTextWidget.field_O]) {
                var5 = var5 | ConstantMonochromeTextureFilter.field_B[(5 + var6) % 4];
              }
              if (UiPanel.field_eb[DiskCacheWorker.field_g] ||
                UiPanel.field_eb[MandelbrotTextureFilter.field_E]) {
                var5 = var5 | ConstantMonochromeTextureFilter.field_B[(var6 + 3) % 4];
              }
            }
            var4 = this.field_C | var5 << 2;
          }
          boolean decompiledFrameRemainder3 = true;
          stackIn_469_0 = this.field_G;
          stackIn_469_1 = this.field_m;
          stackIn_469_2 = -120;
          if (this.field_o && (MouseWheelInput.field_a ||
            ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 65))) {
            stackIn_472_3 = false;
            decompiledFrameRemainder3 = false;
          }
          else {
            stackIn_472_3 = true;
          }
          ((LevelRenderer) (Object) stackIn_469_0).advanceMatchRenderState(stackIn_469_1, (byte) stackIn_469_2, stackIn_472_3, this.field_n);
          if (!this.field_D.field_r.isLevelActive(17940)) {
            var4 = 0;
          }
          boolean decompiledFrameRemainder0 = true;
          if (!this.field_o) {
            this.field_C = 0;
            if (this.field_w &&
              TextureDrawingPrimitive.getKeyboardIdleTicks((byte) 29) < 10 &&
              this.field_D.field_r.field_n > 100 &&
              this.field_D.field_r.getSimulationPhase(9979) == 1) {
              this.field_w = false;
            }
            this.field_L[this.field_B] = var4;
            var5 = var3_int;
            this.field_D.tickMatch(this.field_L, 20, this.field_F);
            var3_int = this.field_D.getLevelIndex(-6133);
            if (var5 != var3_int &&
              var3_int < 10) {
              this.field_w = true;
              LobbyPreviewResources.selectLevelHintText(var3_int, (byte) -84);
            }
            if (this.field_D.field_j == 0) {
              switch (var3_int) {
                case 10:
                  this.queueAchievementAward(1220, 0, 255);
                  break;
                case 20:
                  this.queueAchievementAward(1220, 2, 253);
                  break;
                case 30:
                  this.queueAchievementAward(1220, 4, 251);
                  break;
                case 40:
                  this.queueAchievementAward(1220, 6, 249);
                  break;
                case 50:
                  this.queueAchievementAward(1220, 8, 247);
                  break;
                default:
                  break;
              }
            }
            if (this.field_D.hasReachedLevelLimit(-3317)) {
              if (this.field_D.field_j != 3) {
                LobbyAndRasterUtilities.field_d.leaveGameAndSelectResultsScreen(2, false);
                SpriteSheetDecoder.field_d = false;
                AnimatedMenuBackdrop.field_c = true;
                if (var12 != 0) {
                  MaskBlendTextureFilter.requestGameMenuTransition((byte) -78, true, LevelRenderer.field_n, 20);
                }
              } else {
                MaskBlendTextureFilter.requestGameMenuTransition((byte) -78, true, LevelRenderer.field_n, 20);
              }
            }
            decompiledFrameRemainder0 = (var12 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (this.field_B >= 0) {
              stackIn_537_0 = this.field_a;
              stackIn_538_1 = !(param1);
              ((OutgoingPlayerInputQueue) (Object) stackIn_537_0).writeQueuedInputBatches(stackIn_538_1);
            }
            scanLoop1: while (true) {
              if (this.field_I >= 1.0f) {
                this.field_u = this.field_u + 1;
                this.field_I = this.field_I - 1.0f;
                if (var12 == 0) {
                  continue;
                }
              } else {
                if (this.field_B < 0) {
                  break scanLoop1;
                }
              }
              this.field_a.recordTickInput(this.field_u, var4, 7829367);
              break;
            }
            this.field_C = 0;
          }
          if (this.field_o) {
            IncomingGamePacketReader.field_p = BrickPatternTextureFilter.field_D;
            if (!RetryAndFullscreenState.field_o) {
              if (1 < ModelAnimationPlayer.field_g) {
                IncomingGamePacketReader.field_p = Vertigo2.substituteIndexedPlaceholders(new String[]{Integer.toString(ModelAnimationPlayer.field_g)}, RadialSelectorWidget.field_P, -127);
                if (var12 != 0) {
                  if (ModelAnimationPlayer.field_g == 1) {
                    IncomingGamePacketReader.field_p = ChatPanelTransitionState.field_c;
                    IncomingGamePacketReader.field_p = LevelSelectionList.field_q;
                  } else {
                    IncomingGamePacketReader.field_p = LevelSelectionList.field_q;
                  }
                }
              } else {
                if (ModelAnimationPlayer.field_g == 1) {
                  IncomingGamePacketReader.field_p = ChatPanelTransitionState.field_c;
                  if (var12 != 0) {
                    IncomingGamePacketReader.field_p = LevelSelectionList.field_q;
                  }
                } else {
                  IncomingGamePacketReader.field_p = LevelSelectionList.field_q;
                }
              }
            }
            var5 = ArchiveNetworkClient.field_c.stringWidth(IncomingGamePacketReader.field_p);
            QuickChatHelpPanel.field_Nb = QuickChatHelpPanel.field_Nb + ((float)var5 - QuickChatHelpPanel.field_Nb) * 0.05000000074505806f;
          }
          if (!this.field_o ||
            !param0 ||
            ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 86) ||
            MouseWheelInput.field_a &&
            0 <= this.field_B) {
            AudioAndDisplayState.field_g = false;
            if (var12 == 0) {
              return;
            }
          }
          AudioAndDisplayState.field_g = false;
          var5 = ValidationStatusWidget.field_W.field_t;
          if (PacketBuffer.field_n >= 0 &&
            (float)PacketBuffer.field_n < QuickChatHelpPanel.field_Nb * 2.0f &&
            MenuProjectionAndPointerState.field_d >= (-4 - var5 + DialWidgetStyle.field_c.field_C) &&
            MenuProjectionAndPointerState.field_d < -4 + DialWidgetStyle.field_c.field_C) {
            AudioAndDisplayState.field_g = true;
          }
          if (1 == MouseClickAndLobbyFrameState.field_c &&
            AudioAndDisplayState.field_g) {
            stackIn_607_0 = !(RetryAndFullscreenState.field_o);
            RetryAndFullscreenState.field_o = stackIn_607_0;
            if (RetryAndFullscreenState.field_o) {
              ModelAnimationPlayer.field_g = 0;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "tr.B(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawLevelHintOverlay(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        String var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var4Lifetime1;
        try {
          var2_int = this.field_D.getLevelIndex(-6133);
          if (ValidationStatusWidget.field_U.length > var2_int &&
            this.field_D.field_j == 0) {
            if (this.field_w) {
              var3 = ValidationStatusWidget.field_U[var2_int];
              var4 = 320;
              var5 = ArchiveNetworkClient.field_c.textHeight(var3, var4, 0);
              var6 = 20;
              var7 = 20;
              var8 = 170;
              MusicPatchPcmStream.drawTranslucentDialogFrame(30 + var5 + 2 * var7, var4 + var6 * 2, var8 - var7, -(var4 / 2) + 320 - var6, -62, 150);
              ArchiveNetworkClient.field_c.drawParagraph(var3, 320 - var4 / 2, var8, var4, var5, 16777215, -1, 1, 1, 0);
              var8 = var8 + (var7 / 2 + var5);
              SoftwareRasterizer.drawHorizontalLine(320 - (var4 - 30) / 2, var8, var4 - 30, 5921370);
              if (this.field_D.field_r.field_n >= 100 &&
                1 == this.field_D.field_r.getSimulationPhase(9979)) {
                var8 += 5;
                var4Lifetime1 = DefaultTextWidgetRenderer.field_s.measureTextWidth(1, LevelRenderable.field_a);
                DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(LevelRenderable.field_a, 16777215, -1, 320, var8 + DefaultTextWidgetRenderer.field_s.field_k, 2);
              }
            }
            if (this.field_D.field_r.getSimulationPhase(9979) == 1) {
              LobbyAndChatMessages.drawNamedGameOverlayStrips(true);
            }
          }
          if (param0 <= 45) {
            this.field_c = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "tr.A(" + param0 + ')');
        }
    }

    final void sendDrawOfferAction(int param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (!this.field_o) {
            throw new IllegalStateException();
          }
          LobbyRoom.field_Wb.writeCipheredByte(59, 119);
          var2_int = -114 / ((45 - param0) / 43);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "tr.O(" + param0 + ')');
        }
    }

    final void resetAvatarEffects(int param0) {
        try {
          this.field_G.resetAvatarAndBlastEffects((byte) 122);
          if (param0 > -62) {
            this.field_C = 108;
          }
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "tr.D(" + param0 + ')');
        }
    }

    private final void queueCurrentLevelScore(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (LobbyRoom.field_Xb == null &&
            this.field_D.field_l[this.field_B].field_W > 0 &&
            !this.field_c) {
            LobbyRoom.field_Xb = new CampaignScoreSubmission(0, 65535, ClientRuntimeState.field_u, RichTextWidget.field_R, ProxySocketConnector.field_e, AccountNameLoginRequest.field_h, new int[]{this.field_D.field_l[this.field_B].field_W});
            if (!QuickChatMenuBuilder.isGuestMode(49)) {
              CachedMaterialTextureSource.storeAndSubmitHighscore(3, -22754, LobbyRoom.field_Xb);
            }
          }
          if (param0 != 0) {
            this.field_a = (OutgoingPlayerInputQueue) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "tr.E(" + param0 + ')');
        }
    }

    final void setPendingSimulationTicks(int param0, int param1) {
        if (param0 != 16) {
          return;
        }
        try {
          this.field_r = param1;
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "tr.K(" + param0 + ',' + param1 + ')');
        }
    }

    final void leaveGameAndSelectResultsScreen(int param0, boolean param1) {
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var3_intLifetime1;
        int var3_intLifetime2;
        int var3_intLifetime3;
        var4 = Vertigo2.field_L ? 1 : 0;
        try {
          if (param0 != 2) {
            return;
          }
          if (!this.field_o) {
            if (this.field_D.field_j == 0) {
              this.queueCurrentLevelScore(0);
            }
            if (!QuickChatMenuBuilder.isGuestMode(49)) {
              if (TextureDrawingPrimitive.field_e == 0) {
                if (LobbyRoom.field_Xb != null) {
                  var3_int = param1 ? 1 : 0;
                  MaskBlendTextureFilter.requestGameMenuTransition((byte) -113, var3_int != 0, LevelRenderer.field_n, 5);
                  if (var4 == 0) {
                    return;
                  }
                }
                if (IncomingGamePacketReader.field_n == null) {
                  var3_int = param1 ? 1 : 0;
                  MaskBlendTextureFilter.requestGameMenuTransition((byte) -85, var3_int != 0, LevelRenderer.field_n, 0);
                  if (var4 == 0) {
                    return;
                  }
                }
                var3_int = param1 ? 1 : 0;
                MaskBlendTextureFilter.requestGameMenuTransition((byte) -100, var3_int != 0, LevelRenderer.field_n, 19);
                if (var4 == 0) {
                  return;
                }
              }
              var3_intLifetime3 = param1 ? 1 : 0;
              MaskBlendTextureFilter.requestGameMenuTransition((byte) -53, var3_intLifetime3 != 0, LevelRenderer.field_n, 9);
              if (var4 == 0) {
                return;
              }
            }
            if (TextureDrawingPrimitive.field_e != 0 ||
              LobbyRoom.field_Xb != null ||
              AnimationSkeleton.field_y != null ||
              null != IncomingGamePacketReader.field_n) {
              var3_intLifetime1 = param1 ? 1 : 0;
              MaskBlendTextureFilter.requestGameMenuTransition((byte) 100, var3_intLifetime1 != 0, LevelRenderer.field_n, 10);
              if (var4 == 0) {
                return;
              }
            }
            var3_intLifetime2 = param1 ? 1 : 0;
            MaskBlendTextureFilter.requestGameMenuTransition((byte) 121, var3_intLifetime2 != 0, LevelRenderer.field_n, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3), "tr.G(" + param0 + ',' + param1 + ')');
        }
    }

    private final void applyMatchInputBatch(IncomingPlayerInputBatch param0, byte param1) {
        int fieldTemp$0 = 0;
        int stackIn_48_0 = 0;
        RuntimeException stackIn_65_0 = null;
        StringBuilder stackIn_65_1 = null;
        String stackIn_66_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        var5 = Vertigo2.field_L ? 1 : 0;
        try {
          if (10 < this.field_H) {
            this.field_H = 0;
            this.field_x = 0;
          }
          if (param1 != 11) {
            return;
          }
          var3_int = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var3_int >= 10))) {
            param0.readNextPlayerInputs(this.field_F, this.field_L, 32);
            fieldTemp$0 = this.field_r - 1;
            this.field_r = this.field_r - 1;
            stackIn_48_0 = fieldTemp$0;
            if (var5 == 0) {
              if (stackIn_48_0 < 0) {
                if (this.field_g &&
                  var3_int == 9 &&
                  param0.field_z != this.field_D.field_r.computeSimulationChecksum(param1 ^ 116)) {
                  HorizontalGradientTextureFilter.flushGamePacketsAndSendKeepalive(param1 + 77, 0);
                  TileTextureFilter.closeGameServiceSocket((byte) -79);
                }
                if (this.field_B >= 0 &&
                  this.field_F[this.field_B]) {
                  this.field_x = this.field_x + 1;
                }
                this.field_D.tickMatch(this.field_L, param1 ^ 31, this.field_F);
                if (this.field_B >= 0 &&
                  this.field_D.field_j == 1 &&
                  15 <= this.field_D.getLevelIndex(-6133) - (this.field_D.field_i ^ 4012)) {
                  this.queueAchievementAward(param1 ^ 1231, 10, 245);
                }
                var4 = 0;
                while (!(this.field_D.field_l.length <= var4)) {
                  this.field_K[var3_int][var4].copyPlayerStateFrom(this.field_D.field_r.field_f[var4], 16777215);
                  var4++;
                }
              }
              var3_int++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            this.field_H = this.field_H + 1;
            stackIn_48_0 = 0;
          }
          if (stackIn_48_0 <= this.field_B) {
            if (param0.hasPlayerInputAcknowledgment(false, this.field_B)) {
              this.field_k = this.field_a.acknowledgeInputSequence((byte) -17, param0.getPlayerAcknowledgedSequence(this.field_B, -96));
              this.field_M = 10 + this.field_k + (param0.getPlayerInputTickAdjustment((byte) 76, this.field_B) - 1);
              this.field_j = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param1 ^ 52);
              if (var5 != 0) {
                this.field_M = this.field_M + (param0.getPlayerInputTickAdjustment((byte) 76, this.field_B) - 1);
                this.field_j = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param1 + 83);
                this.field_M = this.field_M + 10;
              }
            } else {
              this.field_M = this.field_M + (param0.getPlayerInputTickAdjustment((byte) 76, this.field_B) - 1);
              if (var5 != 0) {
                this.field_j = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param1 + 83);
                this.field_M = this.field_M + 10;
              }
            }
          } else {
            this.field_j = SpriteArchiveAndClientClock.correctedCurrentTimeMillis(param1 + 83);
            this.field_M = this.field_M + 10;
          }
          this.field_t = 0;
          this.field_g = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_65_0 = var3;
          stackIn_65_1 = new StringBuilder().append("tr.C(");
          if (param0 == null) {
            stackIn_66_2 = "null";
          } else {
            stackIn_66_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_65_0), ((StringBuilder) (Object) stackIn_65_1).append(stackIn_66_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void checkGameplayNoticeThemeGuard(int param0, int param1, NineSliceFrame param2, int param3) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -25220) {
            field_O = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("tr.R(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param3).append(')').toString());
        }
    }

    final void handleGameplayKeyEvent(byte param0) {
        PlayerState dupTemp$0 = null;
        boolean stackIn_214_0 = false;
        int stackIn_235_0 = 0;
        int stackIn_235_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        float var2_float = 0.0f;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        var8 = Vertigo2.field_L ? 1 : 0;
        try {
          if (this.field_B >= 0) {
            var2_int = this.field_o ? 1 : 0;
            var3 = this.field_D.field_l[this.field_B].field_W;
            if (var2_int != 0) {
              var3 = 0;
            }
            if (!LobbyAndRasterUtilities.field_d.field_c) {
              var4 = (LobbyAndRasterUtilities.field_d.field_s ^ DebouncedFieldValidator.field_f) % 8;
              switch (var4) {
                case 2:
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u - ProxySocketConnector.field_e;
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h + 1;
                default:
                  break;
                case 7:
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e - 1;
                  RichTextWidget.field_R = RichTextWidget.field_R - AccountNameLoginRequest.field_h;
                  if (var8 == 0) {
                    break;
                  }
                case 6:
                  RichTextWidget.field_R = RichTextWidget.field_R - ProxySocketConnector.field_e;
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h - 1;
                  if (var8 == 0) {
                    break;
                  }
                case 5:
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e + 1;
                  RichTextWidget.field_R = RichTextWidget.field_R + AccountNameLoginRequest.field_h;
                  if (var8 == 0) {
                    break;
                  }
                case 4:
                  RichTextWidget.field_R = RichTextWidget.field_R + ProxySocketConnector.field_e;
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h + 1;
                  if (var8 == 0) {
                    break;
                  }
                case 3:
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e + 1;
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u - AccountNameLoginRequest.field_h;
                  if (var8 == 0) {
                    break;
                  }
                case 1:
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u + AccountNameLoginRequest.field_h;
                  ProxySocketConnector.field_e = ProxySocketConnector.field_e - 1;
                  if (var8 == 0) {
                    break;
                  }
                case 0:
                  AccountNameLoginRequest.field_h = AccountNameLoginRequest.field_h - 1;
                  ClientRuntimeState.field_u = ClientRuntimeState.field_u + ProxySocketConnector.field_e;
                  break;
              }
              var4 = (LobbyAndRasterUtilities.field_d.field_s ^ DebouncedFieldValidator.field_f + var3) % 5;
              switch (var4) {
                case 1:
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b + GrowableIntArray.field_j;
                  RasterSpanAndClientResources.field_c = RasterSpanAndClientResources.field_c + 1;
                  break;
                case 2:
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b - GrowableIntArray.field_j;
                  RasterSpanAndClientResources.field_c = RasterSpanAndClientResources.field_c - 1;
                  break;
                case 3:
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b + RasterSpanAndClientResources.field_c;
                  GrowableIntArray.field_j = GrowableIntArray.field_j + 1;
                default:
                  break;
                case 4:
                  GrowableIntArray.field_j = GrowableIntArray.field_j - 1;
                  AccountCreationSupport.field_b = AccountCreationSupport.field_b - RasterSpanAndClientResources.field_c;
                  if (var8 == 0) {
                    break;
                  }
                case 0:
                  RectangleTexturePrimitive.field_j = RectangleTexturePrimitive.field_j | RasterSpanAndClientResources.field_c + AccountCreationSupport.field_b << 17;
                  break;
              }
              var4 = (ClientRuntimeState.field_u + ProxySocketConnector.field_e * DebouncedFieldValidator.field_f) % 8;
              switch (var4) {
                case 2:
                  BirthDateValidator.field_k = BirthDateValidator.field_k + 1;
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + LobbyLayoutAndPacketState.field_g;
                  break;
                case 6:
                  BirthDateValidator.field_k = BirthDateValidator.field_k - 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c - LobbyLayoutAndPacketState.field_g;
                default:
                  break;
                case 7:
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g - 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c - BirthDateValidator.field_k;
                  if (var8 == 0) {
                    break;
                  }
                case 5:
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g + 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + BirthDateValidator.field_k;
                  if (var8 == 0) {
                    break;
                  }
                case 4:
                  BirthDateValidator.field_k = BirthDateValidator.field_k + 1;
                  AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + LobbyLayoutAndPacketState.field_g;
                  if (var8 == 0) {
                    break;
                  }
                case 3:
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + BirthDateValidator.field_k;
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g + 1;
                  if (var8 == 0) {
                    break;
                  }
                case 1:
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B - BirthDateValidator.field_k;
                  LobbyLayoutAndPacketState.field_g = LobbyLayoutAndPacketState.field_g - 1;
                  if (var8 == 0) {
                    break;
                  }
                case 0:
                  BirthDateValidator.field_k = BirthDateValidator.field_k - 1;
                  RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B - LobbyLayoutAndPacketState.field_g;
                  break;
              }
              switch (var4) {
                case 1:
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e - RichTextLayout.field_l;
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b - 1;
                  if (var8 == 0) {
                    break;
                  }
                  break;
                case 2:
                  RichTextLayout.field_l = RichTextLayout.field_l + 1;
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e + ChatPanelTransitionState.field_b;
                  if (var8 == 0) {
                    break;
                  }
                  break;
                case 3:
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b + 1;
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e + RichTextLayout.field_l;
                  if (var8 == 0) {
                    break;
                  }
                  break;
                case 4:
                  RichTextLayout.field_l = RichTextLayout.field_l + 1;
                  MatchSession.field_k = MatchSession.field_k + ChatPanelTransitionState.field_b;
                  if (var8 == 0) {
                    break;
                  }
                  break;
                case 5:
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b + 1;
                  MatchSession.field_k = MatchSession.field_k + RichTextLayout.field_l;
                  if (var8 == 0) {
                    break;
                  }
                default:
                  break;
                case 7:
                  MatchSession.field_k = MatchSession.field_k - RichTextLayout.field_l;
                  ChatPanelTransitionState.field_b = ChatPanelTransitionState.field_b - 1;
                  if (var8 == 0) {
                    break;
                  }
                case 6:
                  RichTextLayout.field_l = RichTextLayout.field_l - 1;
                  MatchSession.field_k = MatchSession.field_k - ChatPanelTransitionState.field_b;
                  if (var8 == 0) {
                    break;
                  }
                case 0:
                  ClientWidgetTheme.field_e = ClientWidgetTheme.field_e - ChatPanelTransitionState.field_b;
                  RichTextLayout.field_l = RichTextLayout.field_l - 1;
                  break;
              }
            }
          }
          if (DebouncedFieldValidator.field_f == 13) {
            var2_int = 1;
            if (this.field_D.field_r.field_w == 0 && (this.field_D.field_r.getSimulationPhase(9979) == 3 ||
              4 == this.field_D.field_r.getSimulationPhase(param0 ^ 9864))) {
              var2_int = 0;
            }
            boolean decompiledFrameRemainder4 = true;
            var3 = 1;
            if (this.field_o) {
              if (this.field_B < 0) {
                var3 = 4;
                decompiledFrameRemainder4 = (var8 != 0);
              }
              if (decompiledFrameRemainder4) {
                if (this.field_D.field_a) {
                  var3 = 3;
                  if (var8 != 0) {
                    if (1 == this.field_D.field_j) {
                      var3 = 22;
                      var3 = 2;
                    } else {
                      var3 = 2;
                    }
                  }
                } else {
                  if (1 == this.field_D.field_j) {
                    var3 = 22;
                    if (var8 != 0) {
                      var3 = 2;
                    }
                  } else {
                    var3 = 2;
                  }
                }
              }
            }
            if (var2_int != 0) {
              var4 = var3;
              MaskBlendTextureFilter.requestGameMenuTransition((byte) 36, false, LevelRenderer.field_n, var4);
              return;
            }
          }
          regionExit1: {
            if (!this.field_o &&
              TextureOperator.field_r > 0) {
              FullscreenAndNameEntrySupport.field_b = FullscreenAndNameEntrySupport.field_b.substring(1) + TextureOperator.field_r;
              if (FullscreenAndNameEntrySupport.field_b.equalsIgnoreCase("noir")) {
                stackIn_214_0 = !(ClientRuntimeState.field_r);
                ClientRuntimeState.field_r = stackIn_214_0;
                var2_float = 1.399999976158142f;
                TriangleRasterizer.rebuildPaletteWithGamma(var2_float);
                if (ClientRuntimeState.field_r) {
                  var3 = 0;
                  scanLoop2: while (true) {
                    if (TriangleRasterizer.field_c.length > var3) {
                      var4 = (TriangleRasterizer.field_c[var3] & 16711680) >> 16;
                      var5 = (65280 & TriangleRasterizer.field_c[var3]) >> 8;
                      var6 = TriangleRasterizer.field_c[var3] & 255;
                      var7 = (var5 + (var6 + var4)) / 3;
                      stackIn_235_0 = var7;
                      stackIn_235_1 = 79;
                      if (var8 != 0) {
                        if (stackIn_235_0 > stackIn_235_1) {
                          ArrayBlockSupport.copyIntRange(TriangleRasterizer.field_c, 0, Vertigo2.field_J[var3], 0, TriangleRasterizer.field_c.length);
                          var3++;
                          break regionExit1;
                        }
                        break scanLoop2;
                      }
                      if (stackIn_235_0 < stackIn_235_1) {
                        TriangleRasterizer.field_c[var3] = 0;
                      } else if (var7 < 90) {
                        TriangleRasterizer.field_c[var3] = PasswordFieldStyle.bitwiseOr(var7, PasswordFieldStyle.bitwiseOr(var7 << 8, var7 << 16));
                      } else {
                        TriangleRasterizer.field_c[var3] = 16777215;
                      }
                      var3++;
                      continue;
                    }
                    var3 = 0;
                    while (true) {
                      stackIn_235_0 = ~var3;
                      stackIn_235_1 = ~Vertigo2.field_J.length;
                      if (stackIn_235_0 <= stackIn_235_1) {
                        break;
                      }
                      ArrayBlockSupport.copyIntRange(TriangleRasterizer.field_c, 0, Vertigo2.field_J[var3], 0, TriangleRasterizer.field_c.length);
                      var3++;
                      if (var8 != 0) {
                        break regionExit1;
                      }
                    }
                    break;
                  }
                  if (var8 != 0) {
                    ColorImageRowEntry.buildRendererBrightnessPalettes(false);
                  }
                } else {
                  ColorImageRowEntry.buildRendererBrightnessPalettes(false);
                }
              }
            }
          }
          if (this.field_B < 0 &&
            1 == this.field_D.field_r.getSimulationPhase(9979)) {
            if (LeaderboardRequest.field_y == DebouncedFieldValidator.field_f &&
              !RetryAndFullscreenState.field_o ||
              LevelRenderer.field_t == DebouncedFieldValidator.field_f) {
              if (!this.field_G.isFocusTransitionActive(true)) {
                var2_int = this.field_n;
                this.field_n = this.field_n - 1;
                if (this.field_n < 0) {
                  this.field_n = -1 + this.field_D.field_l.length;
                }
                this.field_G.startFocusTransition((byte) -17, var2_int, this.field_n);
                if ((var8 != 0) && ((StandardContentDialog.field_gb == DebouncedFieldValidator.field_f &&
                  !RetryAndFullscreenState.field_o ||
                  DebouncedFieldValidator.field_f == ScrollableWidgetPane.field_Mb) && !this.field_G.isFocusTransitionActive(true))) {
                  var2_int = this.field_n;
                  this.field_n = this.field_n + 1;
                  if (this.field_n >= this.field_D.field_l.length) {
                    this.field_n = 0;
                  }
                  this.field_G.startFocusTransition((byte) -17, var2_int, this.field_n);
                }
              }
            } else {
              if ((StandardContentDialog.field_gb == DebouncedFieldValidator.field_f &&
                !RetryAndFullscreenState.field_o ||
                DebouncedFieldValidator.field_f == ScrollableWidgetPane.field_Mb) && !this.field_G.isFocusTransitionActive(true)) {
                var2_int = this.field_n;
                this.field_n = this.field_n + 1;
                if (this.field_n >= this.field_D.field_l.length) {
                  this.field_n = 0;
                }
                this.field_G.startFocusTransition((byte) -17, var2_int, this.field_n);
              }
            }
          }
          if (this.field_o && (RetryAndFullscreenState.field_o ||
            0 <= this.field_B)) {
            if ((!(0 > this.field_B)) &&
              (!MouseWheelInput.field_a) &&
              (!ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 123))) {
              if (~ChatMessage.field_c == ~DebouncedFieldValidator.field_f ||
                NineSliceRenderer.field_b == DebouncedFieldValidator.field_f) {
                this.field_G.rotateCameraLeft(15481);
              }
              if (QuickChatParameterType.field_a == DebouncedFieldValidator.field_f ||
                ~HslAdjustmentTextureFilter.field_y == ~DebouncedFieldValidator.field_f) {
                this.field_G.rotateCameraRight((byte) 119);
              }
            }
          } else {
            if (~ChatMessage.field_c == ~DebouncedFieldValidator.field_f ||
              NineSliceRenderer.field_b == DebouncedFieldValidator.field_f) {
              this.field_G.rotateCameraLeft(15481);
            }
            if (QuickChatParameterType.field_a == DebouncedFieldValidator.field_f ||
              ~HslAdjustmentTextureFilter.field_y == ~DebouncedFieldValidator.field_f) {
              this.field_G.rotateCameraRight((byte) 119);
            }
          }
          if (this.field_o && (MouseWheelInput.field_a ||
            ChatPacketAndOverlaySupport.hasActiveChatOverlay((byte) 96))) {
            return;
          }
          if (param0 != 115) {
            return;
          }
          if (AccountServiceResult.field_k == DebouncedFieldValidator.field_f ||
            ~AgeValidator.field_n == ~DebouncedFieldValidator.field_f) {
            this.field_C = this.field_C | 2;
          }
          if (DebouncedFieldValidator.field_f == TextLayout.field_i ||
            ~PasswordFieldStyle.field_B == ~DebouncedFieldValidator.field_f) {
            this.field_C = this.field_C | 1;
          }
          if (~DebouncedFieldValidator.field_f == ~StandardContentDialog.field_fb) {
            this.field_D.requestLevelRestore(-4);
          }
          if (this.field_A &&
            DebouncedFieldValidator.field_f == 59 &&
            this.field_D.field_j == 3) {
            ChatPanelTransitionState.field_b = 0;
            ClientWidgetTheme.field_e = 0;
            MatchSession.field_k = 0;
            RichTextLayout.field_l = 0;
            ByteStorage.setCurrentLevelResult(this.field_D.field_e, this.field_D.field_l[0].field_H, true);
            MaskBlendTextureFilter.requestGameMenuTransition((byte) -66, false, LevelRenderer.field_n, 20);
          }
          if (this.field_A) {
            regionExit3: {
              regionExit4: {
                regionExit5: {
                  regionExit6: {
                    boolean decompiledFrameRemainder3 = true;
                    boolean decompiledFrameRemainder2 = true;
                    boolean decompiledFrameRemainder1 = true;
                    boolean decompiledFrameRemainder0 = true;
                    var2_int = ConstantMonochromeTextureFilter.decodeGameDebugShortcut(param0 - 114);
                    var3 = var2_int;
                    if (0 == var3 &&
                      var8 == 0) {
                      this.field_D.advanceOrReloadLevel(30113, false);
                      return;
                    } else {
                      if ((1 != var3) &&
                        (decompiledFrameRemainder0 = (var3 != 2 ||
                        var8 != 0)) &&
                        (decompiledFrameRemainder1 = (var3 != 3 ||
                        var8 != 0)) &&
                        (decompiledFrameRemainder2 = (var3 != 4 ||
                        var8 != 0)) &&
                        (decompiledFrameRemainder3 = (var3 != 5 ||
                        var8 != 0))) {
                        switch (var3) {
                          case 6:
                            break regionExit6;
                          case 7:
                            break regionExit5;
                          case 8:
                            break regionExit4;
                          case 9:
                            break regionExit3;
                          default:
                            return;
                        }
                      }
                    }
                    if ((decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2) &&
                      (decompiledFrameRemainder1) &&
                      (decompiledFrameRemainder0)) {
                      if (this.field_o) {
                        return;
                      }
                      this.field_D.field_l[this.field_B].addJetpackCharge((byte) -89);
                      if (var8 == 0) {
                        return;
                      }
                    }
                    if ((decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2) &&
                      (decompiledFrameRemainder1)) {
                      if (this.field_o) {
                        return;
                      }
                      this.field_D.field_l[this.field_B].addLife((byte) 4);
                      if (var8 == 0) {
                        return;
                      }
                    }
                    if ((decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2)) {
                      if (this.field_o) {
                        return;
                      }
                      dupTemp$0 = this.field_D.field_l[this.field_B];
                      dupTemp$0.field_g = dupTemp$0.field_g + 1;
                      if (var8 == 0) {
                        return;
                      }
                    }
                    if (decompiledFrameRemainder3) {
                      MouseSnapshotSupport.toggleDebugAnimationOverride((byte) -68);
                      if (var8 == 0) {
                        return;
                      }
                    }
                    ContextMenuWidget.resetDebugAnimationOverride((byte) -40);
                    if (var8 == 0) {
                      return;
                    }
                  }
                  GrayscaleAverageTextureFilter.configurePacketDelaySimulation(param0 + 5, 20, 300);
                  if (var8 == 0) {
                    return;
                  }
                }
                ArchiveNetworkClient.configureDirectionalPacketDelays(param0 ^ -116, 0, 0, MouseWheelInput.field_e, PlayerState.field_S);
                if (var8 == 0) {
                  return;
                }
              }
              DefaultTextWidgetRenderer.setTargetFrameRate(20, (byte) 125);
              if (var8 == 0) {
                return;
              }
            }
            DefaultTextWidgetRenderer.setTargetFrameRate(50, (byte) 124);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "tr.I(" + param0 + ')');
        }
    }

    final void applyNetworkSimulationSnapshot(BitPacketBuffer param0, int param1) {
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          this.field_D.applySimulationSnapshot(param0, (byte) 102);
          if (param1 < 99) {
            this.sendTimeAttackCompletion(-118, -59);
          }
          this.field_g = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("tr.H(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final void enqueueMatchInputBatch(int param0, IncomingPlayerInputBatch param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 <= -this.field_M + this.field_u &&
            this.field_z.isEmpty(false)) {
            this.applyMatchInputBatch(param1, (byte) 11);
            return;
          }
          this.field_z.addFirst(param1, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_13_0 = runtimeException;
          stackIn_13_1 = new StringBuilder().append("tr.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final void advancePredictedSimulation(boolean param0, byte param1) {
        boolean stackIn_37_0 = false;
        int stackIn_46_0 = 0;
        int stackIn_46_1 = 0;
        int stackIn_74_0 = 0;
        int stackIn_74_1 = 0;
        int stackIn_78_0 = 0;
        int stackIn_163_0 = 0;
        int stackIn_163_1 = 0;
        int stackIn_167_0 = 0;
        int stackIn_171_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        MovingLevelTile[] var3 = null;
        RuntimeException var3_ref = null;
        int var4_int = 0;
        MovingLevelTile[] var4 = null;
        int var5 = 0;
        PlayerState var6_ref_wo = null;
        int var6 = 0;
        int var7_int = 0;
        PlayerState var7 = null;
        int var8 = 0;
        String var8_ref_String = null;
        MovingLevelTile var9_ref_rn = null;
        int var9 = 0;
        MovingLevelTile var10_ref_rn = null;
        int var10 = 0;
        int var11_int = 0;
        Runtime var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var4_intLifetime1;
        int var7_intLifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11_intLifetime1;
        int var7_intLifetime1Lifetime1;
        int var8Lifetime2Lifetime1;
        var14 = Vertigo2.field_L ? 1 : 0;
        try {
          if (!SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 512)) {
            this.field_m.copySimulationStateFrom(false, this.field_D.field_r);
          }
          boolean decompiledFrameCompleted1 = true;
          if (!SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 64)) {
            var3_int = 0;
            do {
              if (var3_int >= this.field_q.length) {
                var3_int = this.field_M;
                break;
              }
              this.field_q[var3_int] = 0;
              var3_int++;
            } while (var14 == 0);
            while (this.field_u > var3_int) {
              stackIn_37_0 = SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 512);
              if (var14 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
              if (stackIn_37_0) {
                break;
              }
              if (this.field_B >= 0) {
                var4_int = this.field_a.getInputBitsForTick(true, var3_int);
                if (var4_int == -1 &&
                  this.field_B >= 0 &&
                  var14 == 0) {
                  break;
                }
                this.field_q[this.field_B] = var4_int;
              }
              var4_intLifetime1 = 0;
              if (this.field_v < var3_int) {
                this.field_v = var3_int;
                var4_intLifetime1 = 1;
              }
              this.field_m.tickLevel(false, this.field_p, 128, this.field_q, var4_intLifetime1 != 0);
              var3_int++;
            }
          }
          if (decompiledFrameCompleted1) {
            stackIn_37_0 = this.field_o;
          }
          if (stackIn_37_0 &&
            1 == this.field_m.getSimulationPhase(param1 ^ -9953)) {
            var3_int = this.field_t;
            if (var3_int >= 10) {
              var3_int = 9;
            }
            this.field_m.copyOtherPlayerStates(this.field_K[var3_int], this.field_B, param1 - 22719);
          }
          var3 = this.field_D.field_r.getLevelObjects(9384);
          var4 = this.field_m.getLevelObjects(param1 ^ -9396);
          var5 = 0;
          while (true) {
            stackIn_46_0 = this.field_D.field_l.length;
            stackIn_46_1 = var5;
            if (stackIn_46_0 > stackIn_46_1) {
              stackIn_74_0 = ~var5;
              stackIn_74_1 = ~this.field_B;
              if (var14 == 0) {
                if (stackIn_74_0 != stackIn_74_1) {
                  var6_ref_wo = this.field_D.field_l[var5];
                  var7_int = 0;
                  while (var7_int < 9) {
                    var8 = var6_ref_wo.field_P[var7_int];
                    stackIn_46_0 = ~var8;
                    stackIn_46_1 = -1;
                    if (stackIn_46_0 <= stackIn_46_1 &&
                      var8 < var4.length) {
                      var9_ref_rn = var3[var8];
                      if (var9_ref_rn != null) {
                        var10_ref_rn = var4[var8];
                        if (var10_ref_rn != null) {
                          var11_int = -var9_ref_rn.field_l + var6_ref_wo.field_E;
                          var12 = -var9_ref_rn.field_g + var6_ref_wo.field_y;
                          var13 = -var9_ref_rn.field_s + var6_ref_wo.field_k;
                          this.field_m.field_f[var5].field_E = var11_int + var10_ref_rn.field_l;
                          this.field_m.field_f[var5].field_y = var12 + var10_ref_rn.field_g;
                          this.field_m.field_f[var5].field_k = var10_ref_rn.field_s + var13;
                          break;
                        }
                      }
                    }
                    var7_int++;
                  }
                }
                var5++;
                continue;
              }
            } else {
              stackIn_74_0 = CheckboxLabelStyle.field_h[this.field_D.field_j].length;
              stackIn_74_1 = this.field_D.field_e + this.field_D.field_c;
            }
            if (stackIn_74_0 <= stackIn_74_1) {
              stackIn_78_0 = CheckboxLabelStyle.field_h[this.field_D.field_j].length;
            } else {
              stackIn_78_0 = this.field_D.field_e + this.field_D.field_c;
            }
            var5 = stackIn_78_0;
            var6 = this.field_D.getLevelIndex(-6133);
            this.field_G.drawMatchFrame(this.field_B, -this.field_D.field_e + var5, 1 + (-this.field_D.field_e + var6), true, this.field_m, this.field_D.field_f, this.field_D.field_g, var6, this.field_n);
            this.field_t = this.field_t + 1;
            if (param1 != -28) {
              this.field_J = -79;
            }
            if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 128)) {
              if (this.field_b == null) {
                this.field_b = new Sprite(640, 480);
              }
              this.field_b.bindAsRenderTarget();
              this.field_G.drawMatchFrame(this.field_B, -this.field_D.field_e + var5, 1 + (var6 - this.field_D.field_e), true, this.field_D.field_r, this.field_D.field_f, this.field_D.field_g, var6, this.field_n);
              TextLayout.field_g.setAsRasterTarget(-125);
              this.field_b.drawAdditive(0, 0, 128);
            }
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameRemainder3 = true;
            boolean decompiledFrameRemainder1 = true;
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted0 = true;
            if (this.field_o) {
              var7_intLifetime1 = 0;
              while (!(this.field_D.field_z <= var7_intLifetime1)) {
                stackIn_163_0 = ~var7_intLifetime1;
                stackIn_163_1 = ~this.field_B;
                if (var14 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                boolean decompiledFrameRemainder4 = true;
                if (stackIn_163_0 != stackIn_163_1) {
                  var8_ref_String = this.field_D.field_w[var7_intLifetime1];
                  if (0 != (1 << var7_intLifetime1 & this.field_h)) {
                    if ((1 << var7_intLifetime1 & this.field_D.field_u) != 0) {
                      var8_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{var8_ref_String}, GameShell.field_m, 121);
                    } else {
                      var8_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{var8_ref_String}, ColorImageRowEntry.field_p, -115);
                    }
                  } else if (0 == (1 << var7_intLifetime1 & this.field_D.field_t)) {
                    if ((1 << var7_intLifetime1 & this.field_D.field_u) != 0) {
                      var8_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{var8_ref_String}, LobbyLayoutAndPacketState.field_e, param1 ^ -109);
                    } else {
                      decompiledFrameRemainder4 = !(this.field_D.field_a);
                      if ((decompiledFrameRemainder4) &&
                        (decompiledFrameRemainder4 = (0 != (this.field_D.field_d & 1 << var7_intLifetime1) ||
                        var14 != 0))) {
                        var8_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{var8_ref_String}, LobbyAndChatMessages.field_c, -120);
                      }
                    }
                  } else if (this.field_i) {
                    var8_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{var8_ref_String}, GameOptionsAndLoadingMessages.field_d, param1 ^ 19);
                  } else {
                    var8_ref_String = Vertigo2.substituteIndexedPlaceholders(new String[]{var8_ref_String}, LobbyAndLoginResources.field_e, 9);
                  }
                } else if ((1 << var7_intLifetime1 & this.field_D.field_t) != 0) {
                  if (this.field_i) {
                    var8_ref_String = RegistrationAgreementPane.field_H;
                  } else {
                    var8_ref_String = LinearRemapTextureFilter.field_A;
                  }
                } else if (0 == (1 << var7_intLifetime1 & this.field_D.field_u)) {
                  decompiledFrameRemainder4 = !(this.field_D.field_a);
                  if ((decompiledFrameRemainder4) &&
                    (decompiledFrameRemainder4 = (0 != (this.field_D.field_d & 1 << var7_intLifetime1) ||
                    var14 != 0))) {
                    var8_ref_String = EllipsePrimitiveDecoder.field_b;
                  }
                } else {
                  var8_ref_String = ResignationAndConnectionState.field_c;
                }
                if (decompiledFrameRemainder4) {
                  DefaultTextWidgetRenderer.field_s.renderRightAlignedText(616, param1 ^ 65, 16777215, var7_intLifetime1 * 14 + 140, -1, var8_ref_String);
                }
                var7_intLifetime1++;
              }
            }
            if (decompiledFrameCompleted0) {
              if (param0) {
                this.drawLevelHintOverlay(param1 ^ -112);
              }
              decompiledFrameRemainder2 = (this.field_o);
              if ((decompiledFrameRemainder2) &&
                (decompiledFrameRemainder0 = (!(AudioAndDisplayState.field_g) ||
                !(param0))) &&
                (decompiledFrameRemainder1 = !(ModelAnimationPlayer.field_g <= 0))) {
                stackIn_163_0 = ~(ProxyAuthenticationRequiredException.field_f % 40);
                stackIn_163_1 = -21;
              }
            }
            if ((decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1) &&
              (decompiledFrameRemainder0)) {
              decompiledFrameRemainder1 = !(stackIn_163_0 <= stackIn_163_1);
            }
            if ((decompiledFrameRemainder2) &&
              (decompiledFrameRemainder1)) {
              stackIn_167_0 = 1;
              decompiledFrameRemainder3 = false;
            }
            if ((decompiledFrameRemainder3) &&
              (decompiledFrameRemainder2)) {
              stackIn_167_0 = 0;
            }
            if (decompiledFrameRemainder2) {
              var7_intLifetime1Lifetime1 = stackIn_167_0;
              var8Lifetime1 = 15;
              var9 = var8Lifetime1 * 2 + (int)QuickChatHelpPanel.field_Nb;
              var10 = var8Lifetime1 * 2 + ArchiveNetworkClient.field_c.field_z;
              DefaultTextWidgetRenderer.field_s.compositePendingTextOverlay(93);
              FullscreenFocusCanvas.drawTiledHeaderStrip(false, 25, var9, 3 + DialWidgetStyle.field_c.field_C - var10);
              stackIn_171_0 = (var7_intLifetime1Lifetime1 != 0) ? 14586368 : 16777215;
              var11_intLifetime1 = stackIn_171_0;
              DefaultTextWidgetRenderer.field_s.renderTextAlignedByWidthDivisor(IncomingGamePacketReader.field_p, var11_intLifetime1, -1, var8Lifetime1 + ((int)QuickChatHelpPanel.field_Nb / 2 + 25), DialWidgetStyle.field_c.field_C - var8Lifetime1, 2);
            }
            var7 = this.field_D.field_l[this.field_n];
            if (null != DefaultTextWidgetRenderer.field_s &&
              0 <= this.field_n &&
              var7 != null) {
              var8Lifetime2 = 20;
              var9Lifetime1 = 16;
              var10Lifetime1 = 440;
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 1)) {
                ArchiveNetworkClient.field_c.drawRightAligned("Position:", var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var7.field_E), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var7.field_y), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var7.field_k), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
              }
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 2)) {
                ArchiveNetworkClient.field_c.drawRightAligned("Current Cell:", var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var7.field_E / 128), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var7.field_y / 128), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(var7.field_k / 240), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
              }
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 4)) {
                ArchiveNetworkClient.field_c.drawRightAligned("FPS:", var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned(Integer.toString(IntrusiveNode.field_d), var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
              }
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 8)) {
                ArchiveNetworkClient.field_c.drawRightAligned("Memory:", var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                var11 = Runtime.getRuntime();
                ArchiveNetworkClient.field_c.drawRightAligned("Total: " + var11.totalMemory() / 1000L, var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("Used: " + var11.freeMemory() / 1000L, var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
              }
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 16)) {
                ArchiveNetworkClient.field_c.drawRightAligned("Predictions:", var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("Predicitons per frame: " + (this.field_u - this.field_M), var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("Keys Out Packets: " + this.field_a.getPendingInputBatchCount(16777215), var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                if (this.field_J > 0) {
                  ArchiveNetworkClient.field_c.drawRightAligned("Auth Updates/Sec: " + this.field_y / this.field_J, var10Lifetime1, var8Lifetime2, 65280, -1);
                }
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                if (0 < this.field_z.size(true)) {
                  ArchiveNetworkClient.field_c.drawRightAligned("Auth Packets delayed: " + this.field_z.size(true), var10Lifetime1, var8Lifetime2, 65280, -1);
                }
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("Gameupdates per tic: " + (int)(0.5f + this.field_E), var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                if (this.field_H > 0) {
                  ArchiveNetworkClient.field_c.drawRightAligned("Avg Dont updates: " + this.field_x / this.field_H, var10Lifetime1, var8Lifetime2, 65280, -1);
                }
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
              }
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 256)) {
                ArchiveNetworkClient.field_c.drawRightAligned("Player Details:", var10Lifetime1, var8Lifetime2, 16777215, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("Fall: " + var7.getVerticalVelocity((byte) -128), var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("vx: " + var7.field_c, var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("vx: " + var7.field_O, var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("On Block: " + var7.field_z, var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
                ArchiveNetworkClient.field_c.drawRightAligned("Stuck: " + var7.field_N, var10Lifetime1, var8Lifetime2, 65280, -1);
                var8Lifetime2 = var8Lifetime2 + var9Lifetime1;
              }
              var8Lifetime2Lifetime1 = 480;
              if (SpriteLookupAndChatRateLimit.isDebugControlEnabled((byte) 126, 32)) {
                this.field_a.drawInputQueueDiagnostics(this.field_M, 20, (byte) 51, var8Lifetime2Lifetime1, 30);
              }
            }
            DefaultTextWidgetRenderer.drawKeyboardHelpOverlay(127);
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var3_ref), "tr.Q(" + param0 + ',' + param1 + ')');
        }
    }

    GameplayScreen(boolean param0, String[] param1, int param2, boolean param3, int param4, int param5, int param6, int param7) {
        boolean stackIn_4_1 = false;
        PlayerState[] stackIn_33_0;
        int stackIn_33_1;
        PlayerState stackIn_33_2;
        PlayerState stackIn_33_3;
        int stackIn_33_4;
        boolean stackIn_33_5;
        int stackIn_33_6;
        boolean stackIn_33_7;
        PlayerState stackIn_34_2 = null;
        PlayerState stackIn_34_3 = null;
        boolean stackIn_34_8 = false;
        int stackIn_37_0 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var9_int = 0;
        RuntimeException var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        var14 = Vertigo2.field_L ? 1 : 0;
        this.field_I = 0.0f;
        this.field_c = false;
        this.field_E = 1.0f;
        try {
          this.field_o = param0;
          this.field_i = param3;
          stackIn_4_1 = !(2 > HashNoiseTextureFilter.field_z);
          this.field_A = stackIn_4_1;
          this.field_B = param2;
          TextureDrawingPrimitive.field_e = 0;
          RectangleTexturePrimitive.field_j = 0;
          AudioAndDisplayState.field_c = 2035;
          RangeMaskTextureFilter.field_B = 43310;
          RasterSpanAndClientResources.field_c = 126;
          GrowableIntArray.field_j = 8522;
          AccountCreationSupport.field_b = 42354;
          MatchSession.field_k = 1986;
          ClientWidgetTheme.field_e = 1951;
          RichTextLayout.field_l = 1954;
          ChatPanelTransitionState.field_b = 1982;
          ProxySocketConnector.field_e = 5180;
          RichTextWidget.field_R = 617;
          AccountNameLoginRequest.field_h = 9170;
          ClientRuntimeState.field_u = 8768;
          BirthDateValidator.field_k = 2127;
          LobbyLayoutAndPacketState.field_g = 1220;
          var9_int = DiskCacheWorker.field_l;
          DiskCacheWorker.field_l = 0;
          var10 = var9_int;
          var11 = ProxyAuthenticationRequiredException.field_f % 4;
          var12 = (-DiskCacheWorker.field_l + var10) * 4;
          DiskCacheWorker.field_l = var10;
          switch (var11) {
            case 1:
              var13 = var12 / 3;
              AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + var13;
              RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + (var12 - var13);
            default:
              break;
            case 3:
              AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + var12;
              if (var14 == 0) {
                break;
              }
            case 2:
              RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + var12;
              if (var14 == 0) {
                break;
              }
            case 0:
              var13 = var12 / 2;
              AudioAndDisplayState.field_c = AudioAndDisplayState.field_c + (var12 - var13);
              RangeMaskTextureFilter.field_B = RangeMaskTextureFilter.field_B + var13;
              break;
          }
          this.field_D = new MatchSession(param1, this.field_B, param4, param5, param6, param7, false, param3);
          this.field_m = this.field_D.copyLevelSimulation((byte) -116);
          this.field_G = new LevelRenderer(param4, this.field_D.field_l.length, param1);
          var9_int = param1.length;
          this.field_a = new OutgoingPlayerInputQueue(this.field_B, var9_int);
          this.field_K = new PlayerState[10][var9_int];
          this.field_p = new boolean[var9_int];
          this.field_q = new int[var9_int];
          this.field_F = new boolean[var9_int];
          this.field_L = new int[var9_int];
          var10 = 0;
          while (true) {
            if (var10 < var9_int) {
              stackIn_37_0 = 0;
              if (var14 == 0) {
                var11 = stackIn_37_0;
                while (10 > var11) {
                  stackIn_33_0 = this.field_K[var11];
                  stackIn_33_1 = var10;
                  stackIn_33_2 = null;
                  stackIn_33_3 = null;
                  stackIn_33_4 = this.field_D.field_l[var10].field_l;
                  stackIn_33_5 = false;
                  stackIn_33_6 = var10;
                  stackIn_33_7 = this.field_o;
                  if (param4 != 2) {
                    stackIn_34_2 = null;
                    stackIn_34_3 = null;
                    stackIn_34_8 = false;
                  } else {
                    stackIn_34_2 = null;
                    stackIn_34_3 = null;
                    stackIn_34_8 = true;
                  }
                  stackIn_33_0[stackIn_33_1] = new PlayerState(stackIn_33_4, stackIn_33_5, stackIn_33_6, stackIn_33_7, stackIn_34_8, true);
                  var11++;
                }
                var10++;
                continue;
              }
            } else {
              stackIn_37_0 = -1;
            }
            break;
          }
          if (stackIn_37_0 >= ~this.field_B) {
            this.field_n = this.field_B;
          }
          this.field_s = 50;
          if (param4 == 0 &&
            param6 < 10) {
            this.field_w = true;
            LobbyPreviewResources.selectLevelHintText(param6, (byte) -84);
          }
          this.field_z = new IntrusiveDeque();
          this.field_g = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9 = decompiledCaughtException;
          stackIn_53_0 = var9;
          stackIn_53_1 = new StringBuilder().append("tr.<init>(").append(param0).append(',');
          if (param1 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(')').toString());
        }
    }

    static {
        field_e = "<col=DE9200>Compete</col>";
        field_d = "This game option is only available to members.";
        field_O = "Friends can be added in multiplayer<nbsp>games";
    }
}
