/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class stellarshard extends NetworkGameClient implements TextureProvider {
    private int field_M;
    private int field_O;
    private Quaternion field_H;
    private int[] field_P;
    static int field_T;
    private int[] field_N;
    private int field_R;
    private int field_J;
    static LoginHandshakeStage field_E;
    private Sprite field_F;
    private int[] field_S;
    static int[] field_U;
    private Sprite field_G;
    private int field_I;
    private int field_Q;
    static String[] field_L;
    static boolean field_K;
    public static int field_B;

    public static void clearGameResourceReferences(int param0) {
        field_U = null;
        if (param0 != 50) {
          return;
        }
        try {
          field_L = null;
          field_E = null;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "stellarshard.DB(" + param0 + ')');
        }
    }

    public final int getAverageTextureColor(int param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 16711680) {
            this.drawProjectedSpaceBackground(2);
          }
          stackIn_4_0 = 16711680;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "stellarshard.D(" + param0 + ',' + param1 + ')');
        }
    }

    public final int[] getTexturePixels(boolean param0, int param1, float param2) {
        RuntimeException var4 = null;
        int[] stackIn_2_0 = null;
        int[] stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            stackIn_4_0 = StarfieldTiles.field_a[param1].field_z;
            return stackIn_4_0;
          }
          stackIn_2_0 = (int[]) null;
          return stackIn_2_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var4), "stellarshard.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    public final boolean isTextureSize64(int param0, int param1) {
        RuntimeException var3 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 7152) {
            this.field_H = (Quaternion) null;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "stellarshard.A(" + param0 + ',' + param1 + ')');
        }
    }

    private final void finishCurrentRun(byte param0) {
        int var2_int = 0;
        boolean stackIn_20_0 = false;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (0 == MembershipOfferArtwork.field_c &&
            0 == ProxyAuthenticationRequiredException.field_a &&
            ResourceDataSupport.field_a.isEmpty(0)) {
            AlphaWidgetContainer.field_D = true;
          }
          boolean decompiledSharedTail0 = !(!DualLinkNode.isStandaloneMode(-1));
          if (!decompiledSharedTail0) {
            this.requestScoreSubmission(127, MembershipOfferArtwork.field_c);
            ReflectionCheckQueue.field_d = false;
            TooltipUpdater.field_a = TooltipUpdater.field_a + MembershipOfferArtwork.field_c;
            if (ProxyAuthenticationRequiredException.field_a > 0) {
              ReflectionCheckQueue.field_d = true;
            }
            stackIn_20_0 = !(PendingClientRecord.field_k <= 0);
            AlphaWidgetContainer.field_D = stackIn_20_0;
            MembershipOfferArtwork.field_c = 0;
            decompiledSharedTail0 = (field_B != 0);
          }
          if (decompiledSharedTail0) {
            IsaacRandom.field_j = new LevelScreen(this);
            if (!(MembershipOfferArtwork.field_c <= 0) ||
              !(0 >= ProxyAuthenticationRequiredException.field_a) ||
              !ResourceDataSupport.field_a.isEmpty(0)) {
              ProxyAuthenticationRequiredException.field_c = 5;
            }
          }
          DualLinkDequeIterator.field_i = false;
          TextLinkRenderer.resetTitleAnimation(16);
          StripedProgressWidget.field_H = 0;
          var2_int = -73 % ((param0 - 31) / 34);
          if (MouseWheelInput.field_e) {
            TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[19], 100, SessionInputState.field_h * 2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.BB(" + param0 + ')');
        }
    }

    private final void playRandomAmbientSound(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        try {
          if (SessionInputState.isSessionFlagSet(-12663, 0) &&
            0.004 > Math.random()) {
            var2_int = (int)(9.0 * Math.random()) + 42;
            if (MouseWheelInput.field_e) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[var2_int], 50 + (int)(Math.random() * 50.0), 2 * SessionInputState.field_h);
            }
          }
          if (param0 != 50) {
            field_E = (LoginHandshakeStage) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.VA(" + param0 + ')');
        }
    }

    public final boolean hasTexture(int param0, byte param1) {
        RuntimeException var3 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 < 65) {
            this.loadPendingGameResources(false, (byte) 48);
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "stellarshard.E(" + param0 + ',' + param1 + ')');
        }
    }

    private final void drawProjectedSpaceBackground(int param0) {
        RuntimeException runtimeException = null;
        double var2_double = 0.0;
        double var4 = 0.0;
        double var6 = 0.0;
        double var8 = 0.0;
        double var10 = 0.0;
        double var12 = 0.0;
        double var14 = 0.0;
        double var16 = 0.0;
        double var18 = 0.0;
        int var20 = 0;
        int[] var21 = null;
        int[] var22 = null;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        int var27 = 0;
        double var28_double = 0.0;
        int var28 = 0;
        int var29 = 0;
        double var30_double = 0.0;
        int var30 = 0;
        int var31 = 0;
        double var32_double = 0.0;
        int var32 = 0;
        double var34 = 0.0;
        double var36 = 0.0;
        double var38 = 0.0;
        double var40 = 0.0;
        int var42 = 0;
        int stackIn_6_0 = 0;
        int stackIn_16_0 = 0;
        int stackIn_16_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var27Lifetime1;
        int var30Lifetime1;
        int var31Lifetime1;
        int var32Lifetime1;
        var42 = field_B;
        try {
          TriangleRasterizer.useRasterClip();
          this.field_H.writeRotationMatrix(LoginCredentials.field_a, 8);
          var2_double = LoginCredentials.field_a[3];
          var4 = LoginCredentials.field_a[4];
          if (param0 <= 15) {
            field_T = -66;
          }
          var6 = LoginCredentials.field_a[5];
          var8 = LoginCredentials.field_a[6];
          var10 = LoginCredentials.field_a[7];
          var12 = LoginCredentials.field_a[8];
          var14 = LoginCredentials.field_a[9];
          var16 = LoginCredentials.field_a[10];
          var18 = LoginCredentials.field_a[11];
          var20 = 0;
          scanLoop1: while (true) {
            stackIn_6_0 = -7;
            if (stackIn_6_0 < ~var20) {
              var21 = EmailDomainLabelValidator.field_b[var20];
              var22 = ProxySocketConnectorFactory.field_d[var20];
              var23 = AccountCreationActions.field_e[var20];
              var24 = LoginHandshakeStage.field_a[var20];
              var25 = DiskArchiveRequest.field_F[var20];
              var26 = AccountTextCharacterCheck.field_a[var20];
              if (var42 != 0) {
                return;
              }
              var27 = 0;
              while (var27 < 25) {
                var28_double = ChatMessage.field_l[var27] * (double)this.field_P[var25] + ((double)this.field_P[var24] * ChatMessage.field_e[var27] + (double)this.field_P[var23] * ChatMessage.field_b[var27]) + (double)this.field_P[var26] * ChatMessage.field_h[var27];
                var30_double = ChatMessage.field_h[var27] * (double)this.field_N[var26] + (ChatMessage.field_b[var27] * (double)this.field_N[var23] + (double)this.field_N[var24] * ChatMessage.field_e[var27] + ChatMessage.field_l[var27] * (double)this.field_N[var25]);
                var32_double = ChatMessage.field_l[var27] * (double)this.field_S[var25] + (ChatMessage.field_e[var27] * (double)this.field_S[var24] + ChatMessage.field_b[var27] * (double)this.field_S[var23]) + ChatMessage.field_h[var27] * (double)this.field_S[var26];
                var34 = 384.0 / Math.sqrt(var32_double * var32_double + (var28_double * var28_double + var30_double * var30_double));
                var36 = var34 * var28_double;
                var38 = var34 * var30_double;
                var40 = var32_double * var34;
                HighscorePlayerInfo.field_c[var27] = (int)(var40 * var14 + (var38 * (var8 * 1.0 + -var2_double * 0.0) + (var8 * 0.0 + 1.0 * var2_double) * var36));
                PrimaryContactEntry.field_qb[var27] = (int)((var10 * 0.0 + var4 * 1.0) * var36 + (0.0 * -var4 + var10 * 1.0) * var38 + var40 * var16);
                AccountRequestState.field_a[var27] = (int)((var38 * (1.0 * var12 + -var6 * 0.0) + var36 * (var6 * 1.0 + 0.0 * var12) + var18 * var40) * 0.8);
                var27++;
              }
              var27Lifetime1 = 0;
              scanLoop2: while (true) {
                stackIn_16_0 = ~var27Lifetime1;
                stackIn_16_1 = -5;
                if (stackIn_16_0 > stackIn_16_1) {
                  stackIn_6_0 = 0;
                  var28 = stackIn_6_0;
                  while (var28 < 4) {
                    var29 = 4 * var28 + var27Lifetime1;
                    stackIn_16_0 = -3;
                    stackIn_16_1 = ~var20;
                    if (stackIn_16_0 == stackIn_16_1 ||
                      4 == var20) {
                      var29 += 16;
                    }
                    if (var20 == 0) {
                      var29 += 32;
                    }
                    if (var20 == 1) {
                      var29 += 48;
                    }
                    var30 = 5 * var28 + var27Lifetime1;
                    var31 = var28 * 5 + (var27Lifetime1 + 1);
                    var32 = 1 + var27Lifetime1 + 5 * (1 + var28);
                    ClippedTriangleRenderer.computeTriangleTextureBasis(HighscorePlayerInfo.field_c, PrimaryContactEntry.field_qb, AccountRequestState.field_a, var32, var30, var31, var21, var22, var26, var23, var24);
                    ClippedTriangleRenderer.projectAndDrawTriangle(0, 2, var29, HighscorePlayerInfo.field_c, PrimaryContactEntry.field_qb, AccountRequestState.field_a, var32, var30, var31, 128, 128, 128);
                    var30Lifetime1 = var27Lifetime1 + 5 * var28;
                    var32Lifetime1 = (1 + var28) * 5 + var27Lifetime1;
                    var31Lifetime1 = (1 + var28) * 5 + (var27Lifetime1 + 1);
                    ClippedTriangleRenderer.computeTriangleTextureBasis(HighscorePlayerInfo.field_c, PrimaryContactEntry.field_qb, AccountRequestState.field_a, var32Lifetime1, var30Lifetime1, var31Lifetime1, var21, var22, var25, var23, var26);
                    ClippedTriangleRenderer.projectAndDrawTriangle(0, 2, var29, HighscorePlayerInfo.field_c, PrimaryContactEntry.field_qb, AccountRequestState.field_a, var32Lifetime1, var30Lifetime1, var31Lifetime1, 128, 128, 128);
                    var28++;
                  }
                  var27Lifetime1++;
                  continue scanLoop2;
                }
                break;
              }
              var20++;
              continue scanLoop1;
            }
            break;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "stellarshard.IB(" + param0 + ')');
        }
    }

    final void updateClient(int param0) {
        int stackIn_6_1 = 0;
        boolean stackIn_7_2 = false;
        int stackIn_81_1 = 0;
        boolean stackIn_82_2 = false;
        RuntimeException decompiledCaughtException = null;
        PendingProgressSubmission var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var3 = 0;
        var3 = field_B;
        try {
          if (param0 < 21) {
            return;
          }
          GameApplet.field_h.serviceOutput();
          PacketBuffer.field_m.serviceOutput();
          stackIn_6_1 = 119;
          stackIn_7_2 = (DualLinkDequeIterator.field_e != null);
          this.serviceFramework(stackIn_6_1, stackIn_7_2);
          if (MenuSelectionState.field_h) {
            this.openGameArchivesAndLoadText(122);
            MenuSelectionState.field_h = false;
          }
          if (DualLinkDequeIterator.field_e != null &&
            DualLinkDequeIterator.field_e.focusLost) {
            SessionDisplaySettings.refreshActiveSessionMenu(4);
            CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
            DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -57);
            MenuSelectionState.field_j.requestFocus();
            DualLinkDequeIterator.field_e = null;
          }
          if (ByteArrayPoolSupport.shouldContinueClientStartup(122)) {
            this.updateStartupAndAccountUi(-11);
            if (!IntHashTable.isMainUiReady(25424)) {
              return;
            }
            this.loadPendingGameResources(false, (byte) -81);
            if (var3 == 0) {
              return;
            }
          }
          if (PrimaryContactEntry.field_mb) {
            if (PrimaryContactEntry.isSessionMenuActive((byte) -21)) {
              this.enterFullscreen((byte) -124);
            }
            PrimaryContactEntry.field_mb = false;
          }
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted0 = true;
          if (EmailLoginCredentials.field_f) {
            if ((MouseHandler.field_g != null) &&
              (decompiledFrameRemainder0 = !(!MouseHandler.field_g.field_n))) {
              ProxyAuthenticationRequiredException.field_a = ProxyAuthenticationRequiredException.field_a & ~MouseHandler.field_g.field_m[0];
              ScorePopup.field_d = ScorePopup.field_d | MouseHandler.field_g.field_m[0];
              MouseHandler.field_g = null;
              if (IsaacRandom.field_j != null &&
                ProxyAuthenticationRequiredException.field_a == 0) {
                ReflectionCheckQueue.field_d = false;
              }
              DelegatingCanvas.refreshLoginAndProgressDialogs((byte) 109);
              var2 = (PendingProgressSubmission) (GamePacketState.field_c.beginForward(-91));
              while (var2 != null) {
                StatefulSpriteWidgetRenderer.requeueProgressSubmission(var2, 4, false);
                var2 = (PendingProgressSubmission) (GamePacketState.field_c.nextForward((byte) -128));
                if (var3 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted0) {
                decompiledFrameRemainder0 = (var3 != 0);
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted0)) {
              if ((null != IntrusiveNode.field_f) &&
                (decompiledFrameRemainder0 = !(!IntrusiveNode.field_f.field_m))) {
                if (DropTargetWidgetContainer.field_A < IntrusiveNode.field_f.field_s[0]) {
                  DropTargetWidgetContainer.field_A = IntrusiveNode.field_f.field_s[0];
                }
                IntrusiveNode.field_f = null;
                decompiledFrameRemainder0 = (var3 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (!PrimaryContactEntry.isSessionMenuActive((byte) -21)) {
                  if (QuickChatPhraseLoader.checkGameReconnectWindow(113)) {
                    stackIn_81_1 = 0;
                    stackIn_82_2 = (null != DualLinkDequeIterator.field_e);
                    var2_int = AlphaWidgetContainer.pollAccountMenuActions((NetworkGameClient) (this), stackIn_81_1, stackIn_82_2);
                    switch (var2_int) {
                      case 1:
                        if (null == DualLinkDequeIterator.field_e) {
                          break;
                        }
                        CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                        DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -71);
                        DualLinkDequeIterator.field_e = null;
                        MenuSelectionState.field_j.requestFocus();
                      default:
                        break;
                      case 2364824:
                        Base37DisplayNameDecoder.checkReservedMenuActionGuard(-5);
                        if (var3 == 0) {
                          break;
                        }
                      case 2:
                        if (null != DualLinkDequeIterator.field_e) {
                          CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                          DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -15);
                          DualLinkDequeIterator.field_e = null;
                          MenuSelectionState.field_j.requestFocus();
                        }
                        SliderRenderer.openQuitPage(false, EmailLoginCredentials.getActiveApplet((byte) -84));
                        break;
                    }
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    this.tickGameplayAndMenus(true);
                    decompiledFrameRemainder0 = (var3 != 0);
                  }
                }
                if (decompiledFrameRemainder0) {
                  var2_int = ChatHistory.pollSessionMenuSelection((byte) -61);
                  if (var2_int == 2 &&
                    DualLinkDequeIterator.field_e != null) {
                    CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
                    DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -15);
                    DualLinkDequeIterator.field_e = null;
                    MenuSelectionState.field_j.requestFocus();
                  }
                  if (var2_int == 3) {
                    this.enterFullscreen((byte) -110);
                  }
                  if (4 == var2_int) {
                    SocketArchiveNetworkClient.initializeStandaloneSession(-128);
                    PrimaryContactEntry.field_mb = true;
                  }
                  if (var3 != 0) {
                    this.loadPendingGameResources(true, (byte) -111);
                  }
                }
              }
            }
          } else {
            this.loadPendingGameResources(true, (byte) -111);
          }
          do {
            if (!BufferedSocket.pollIncomingGamePacket((byte) 73, ByteStorage.field_e)) {
              GamePacketState.flushGamePackets((byte) 85, 0);
              break;
            }
            this.dispatchCommonPacket(6476);
          } while (var3 == 0);
          if (!PasswordFieldRenderer.canAttemptLogin(32525)) {
            return;
          }
          var2_int = this.reconnectAndResendRequests(-16028);
          if (2 != var2_int) {
            return;
          }
          MusicTrackDefinition.requestAccountUiRefresh(true, 0, 8, 240, 320, 8, 0, (Sprite[]) null, (Sprite[]) null, FaceNormal.field_f.field_N, 0, GameFontResources.field_a.field_N, GameFontResources.field_a, FaceNormal.field_f);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "stellarshard.LA(" + param0 + ')');
        }
    }

    final void requestScoreSubmission(int param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0 <= 125) {
            this.enterFullscreen((byte) -28);
          }
          if (ClientRecordNode.field_u == null) {
            if (param1 > 0 &&
              !TooltipState.field_c &&
              !DualLinkNode.isStandaloneMode(-1)) {
              GamePacketState.field_a = param1;
              ClientRecordNode.field_u = CheckboxRenderer.queueAndSendHighscoreSubmission(5, IntrusiveNode.field_i, TooltipUpdater.field_a, WidgetStyleProperties.field_gb, 3, new int[]{param1}, 65530, 0, EmailFormatValidator.field_k);
              if (field_B == 0) {
                return;
              }
            }
            GamePacketState.field_a = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "stellarshard.AB(" + param0 + ',' + param1 + ')');
        }
    }

    final void initializeClient(boolean param0) {
        int stackIn_33_0 = 0;
        int stackIn_35_0 = 0;
        int stackIn_35_1 = 0;
        int stackIn_62_0 = 0;
        int stackIn_62_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int[] var3 = null;
        int[] var4 = null;
        int var5 = 0;
        float var6_float = 0.0f;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        int[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        var12 = field_B;
        try {
          this.initializeFramework(8, 0, 10, 6, false, 10, (byte) -7, 9);
          TriangleRasterizer.rebuildPaletteWithGamma(0.800000011920929f);
          TriangleRasterizer.useRasterClip();
          TriangleRasterizer.field_f = false;
          HighscoreResponseHandler.field_e = new int[256];
          var2 = new int[256];
          var3 = new int[256];
          var4 = new int[256];
          var5 = 0;
          do {
            if (!(var5 < HighscoreResponseHandler.field_e.length)) {
              this.field_H = new Quaternion();
              GameConnectionSetup.field_a.setAxisAngle(1.0, 0.0, 0.0, (byte) -20, 1.0);
              this.field_H.multiplyBy(GameConnectionSetup.field_a, 19);
              GameConnectionSetup.field_a.setAxisAngle(0.0, 0.0, 1.0, (byte) -20, 0.5);
              this.field_H.multiplyBy(GameConnectionSetup.field_a, 103);
              MatchingFieldValidator.field_m = new Sprite(80, 160);
              MatchingFieldValidator.field_m.bindAsRenderTarget();
              var5 = 0;
              break;
            }
            HighscoreResponseHandler.field_e[var5] = 65793 * var5;
            var2[var5] = var5 * 256;
            var3[var5] = var5 * 1;
            var4[var5] = 65536 * var5;
            var5++;
          } while (var12 == 0);
          var6_float = 0.0f;
          do {
            if (!(20.0f > var6_float)) {
              var6_float = 20.0f;
              break;
            }
            var5 = (int)(-((-var6_float + 20.0f) * (-var6_float + 20.0f) / 20.0f) + 40.0f);
            SoftwareRasterizer.fillCircle(40, (int)(-(var6_float * 2.0f) + 120.0f), var5, (int)(Math.random() * 16.0) * 1052688 | 1);
            var6_float = (float)((double)var6_float + 0.1);
          } while (var12 == 0);
          do {
            if (!(var6_float <= 40.0f)) {
              RichTextLayout.field_h.setAsRasterTarget((byte) -107);
              ModalDialogHost.field_D = new Sprite[12];
              AchievementUnlockRequest.field_k = new int[48];
              break;
            }
            var5 = (int)(40.0f - (var6_float - 20.0f) * (var6_float - 20.0f) / 20.0f);
            SoftwareRasterizer.fillCircle(40, (int)(120.0f - var6_float * 2.0f), var5, 1 | (int)(16.0 * Math.random()) * 1052688);
            var6_float = (float)((double)var6_float + 0.1);
          } while (var12 == 0);
          var5 = 0;
          scanLoop1: while (true) {
            if (var5 < 12) {
              AchievementUnlockRequest.field_k[0 + var5 * 4] = (int)(640.0 * Math.random()) << 4;
              AchievementUnlockRequest.field_k[var5 * 4 + 1] = (int)(Math.random() * 480.0) << 4;
              AchievementUnlockRequest.field_k[2 + var5 * 4] = (int)(33.0 * Math.random() - 16.0);
              AchievementUnlockRequest.field_k[3 + 4 * var5] = (int)(33.0 * Math.random() - 16.0);
              ModalDialogHost.field_D[var5] = new Sprite(256, 256);
              ModalDialogHost.field_D[var5].bindAsRenderTarget();
              stackIn_33_0 = 0;
              if (var12 != 0) {
                break scanLoop1;
              }
              var6 = stackIn_33_0;
              while (var6 < 4) {
                var7 = (int)(64.0 * Math.random() + 64.0);
                var8 = (int)(Math.random() * (double)((128 - var7) * 2) + (double)var7);
                var9_int = (int)(Math.random() * (double)(2 * (-var7 + 128)) + (double)var7);
                SoftwareRasterizer.addRadialGlow(var8 << 4, var9_int << 4, var7 << 4, -var7 + 128, HighscoreResponseHandler.field_e);
                var6++;
              }
              var5++;
              continue scanLoop1;
            }
            PasswordValidator.field_k = new Sprite(640, 480);
            PasswordValidator.field_k.bindAsRenderTarget();
            stackIn_33_0 = 0;
            break;
          }
          var5 = stackIn_33_0;
          while (true) {
            stackIn_35_0 = ~var5;
            stackIn_35_1 = -257;
            if (stackIn_35_0 > stackIn_35_1) {
              var6Lifetime1 = (int)(Math.random() * 112.0 + 16.0);
              var7Lifetime1 = (int)(640.0 * Math.random() - (double)var6Lifetime1);
              var8Lifetime1 = (int)(480.0 * Math.random() - (double)var6Lifetime1);
              var9 = HighscoreResponseHandler.field_e;
              var10 = (int)(4.0 * Math.random());
              stackIn_62_0 = 1;
              stackIn_62_1 = var10;
              if (var12 == 0) {
                if (stackIn_62_0 == stackIn_62_1) {
                  var9 = var2;
                }
                if (var10 == 2) {
                  var9 = var3;
                }
                if (var10 == 3) {
                  var9 = var4;
                }
                var11 = 0;
                while (4 > var11) {
                  SoftwareRasterizer.addRadialGlow(var7Lifetime1 << 4, var8Lifetime1 << 4, var6Lifetime1 << 4, -var6Lifetime1 + 128, var9);
                  stackIn_35_0 = 0;
                  stackIn_35_1 = var11;
                  if (stackIn_35_0 == stackIn_35_1) {
                    var7Lifetime1 += 640;
                  }
                  if (1 == var11) {
                    var8Lifetime1 += 480;
                  }
                  if (var11 == 2) {
                    var7Lifetime1 -= 640;
                  }
                  var11++;
                }
                var5++;
                continue;
              }
            } else {
              RichTextLayout.field_h.setAsRasterTarget((byte) -107);
              stackIn_62_0 = 22050;
              stackIn_62_1 = 0;
            }
            AudioMixer.configureAudio(stackIn_62_0, stackIn_62_1 != 0, 10);
            GameApplet.field_h = AudioMixer.createOutput(DebouncedFieldValidator.field_d, (java.awt.Component) ((Object) MenuSelectionState.field_j), 0, 512);
            PacketBuffer.field_m = AudioMixer.createOutput(DebouncedFieldValidator.field_d, (java.awt.Component) ((Object) MenuSelectionState.field_j), 1, 22050);
            TextLinkRenderer.field_c = new PcmStreamMixer();
            ChatMessage.field_o = new PcmStreamMixer();
            GameApplet.field_h.setRootStream(TextLinkRenderer.field_c);
            PacketBuffer.field_m.setRootStream(ChatMessage.field_o);
            MouseWheelInput.field_e = param0;
            DualLinkDequeIterator.field_i = false;
            MeshFaceMaterial.field_c = 0;
            SessionDisplaySettings.field_a = 16777215;
            LabeledWidgetContainer.field_D = 255;
            SecondaryNodeQueue.field_c = 0;
            AccountCreationResultPanel.field_pb = 512;
            TextLinkRenderer.resetTitleAnimation(16);
            StatefulSpriteWidgetRenderer.field_r = 0;
            GameTickState.level = 0;
            TriangleRasterizer.setTextureProvider((TextureProvider) (this));
            this.configureOptionalPacketHandlers(true, -113, false, false, true);
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "stellarshard.GA(" + param0 + ')');
        }
    }

    final void startNewRun(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          DisplayMode.entities[ValidatedTextField.findFreeGameEntitySlot((byte) 63)] = new GameEntity(-1);
          GamePacketState.field_a = 0;
          ClientRecordNode.field_u = null;
          TooltipUpdater.field_a = TooltipUpdater.field_a + MembershipOfferArtwork.field_c;
          DualLinkDequeIterator.field_i = true;
          if (GameTickState.level > 10) {
            TooltipState.field_e = 0;
          }
          if (param0 != 127) {
            this.initializeClient(false);
          }
          ArchiveSourceManager.field_e = 0;
          PendingRankingListRequest.field_p = 0;
          StripedProgressWidget.field_H = 3;
          MembershipOfferArtwork.field_c = 0;
          RegistrationAgreementPane.field_K = 0;
          ClientInputTiming.field_b = 250;
          AccountDialogState.field_b = 0;
          LoginCredentialKind.field_d = 0;
          this.field_R = 255;
          Bzip2State.field_t = GameTickState.level;
          StripedProgressWidget.field_A = 0;
          ResizableModalDialog.field_K = 0;
          ScorePopup.field_b = 0;
          if (GameTickState.level > 20) {
            TooltipState.field_e = 2;
          }
          if (GameTickState.level > 30) {
            TooltipState.field_e = 1;
          }
          AppletPageLauncher.field_c = 0;
          ArchiveIndex.field_d = ArchiveIndex.field_d - 1;
          if (GameTickState.level > 40) {
            TooltipState.field_e = 3;
          }
          AccountServiceResult.field_h = 0;
          MembershipPreviewState.field_a = GameTickState.level;
          EmailDomainLabelValidator.field_a = 0;
          PendingRankingTableRequest.field_p = PendingRankingTableRequest.field_p - NineSliceRenderer.field_b;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.HB(" + param0 + ')');
        }
    }

    private final void tickGameplayAndMenus(boolean param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        GameEntity dupTemp$2 = null;
        GameEntity dupTemp$3 = null;
        GameEntity dupTemp$4 = null;
        GameEntity dupTemp$5 = null;
        GameEntity dupTemp$6 = null;
        GameEntity dupTemp$7 = null;
        GameEntity dupTemp$8 = null;
        GameEntity dupTemp$9 = null;
        GameEntity dupTemp$10 = null;
        GameEntity dupTemp$11 = null;
        GameEntity dupTemp$12 = null;
        int fieldTemp$13 = 0;
        int fieldTemp$14 = 0;
        int fieldTemp$15 = 0;
        GameEntity dupTemp$16 = null;
        int fieldTemp$17 = 0;
        int fieldTemp$18 = 0;
        int fieldTemp$19 = 0;
        int stackIn_134_0 = 0;
        int stackIn_134_1 = 0;
        int stackIn_176_0 = 0;
        int stackIn_176_1 = 0;
        int stackIn_191_0 = 0;
        int stackIn_191_1 = 0;
        int stackIn_205_0 = 0;
        int stackIn_205_1 = 0;
        int stackIn_225_0 = 0;
        int stackIn_225_1 = 0;
        int stackIn_270_0 = 0;
        int stackIn_270_1 = 0;
        int stackIn_368_0 = 0;
        int stackIn_369_1 = 0;
        GameEntity stackIn_415_0 = null;
        double stackIn_415_1 = 0.0;
        double stackIn_415_2 = 0.0;
        double stackIn_416_3 = 0.0;
        GameEntity stackIn_419_0 = null;
        double stackIn_419_1 = 0.0;
        double stackIn_419_2 = 0.0;
        double stackIn_420_3 = 0.0;
        ProjectileAndImpactEffect stackIn_440_0 = null;
        ProjectileAndImpactEffect stackIn_440_1 = null;
        ProjectileAndImpactEffect stackIn_441_0 = null;
        ProjectileAndImpactEffect stackIn_441_1 = null;
        int stackIn_441_2 = 0;
        ProjectileAndImpactEffect stackIn_454_0 = null;
        ProjectileAndImpactEffect stackIn_454_1 = null;
        ProjectileAndImpactEffect stackIn_455_0 = null;
        ProjectileAndImpactEffect stackIn_455_1 = null;
        int stackIn_455_2 = 0;
        PcmSampleStream stackIn_484_0 = null;
        int stackIn_484_1 = 0;
        int stackIn_485_2 = 0;
        PcmSampleStream stackIn_491_0 = null;
        int stackIn_491_1 = 0;
        int stackIn_492_2 = 0;
        int stackIn_503_0 = 0;
        int stackIn_529_0 = 0;
        int stackIn_919_0 = 0;
        int stackIn_919_1 = 0;
        int stackIn_930_0 = 0;
        int stackIn_930_1 = 0;
        int stackIn_981_0 = 0;
        int stackIn_993_0 = 0;
        int stackIn_993_1 = 0;
        boolean stackIn_1012_0 = false;
        int stackIn_1026_0 = 0;
        GameEntity stackIn_1090_0 = null;
        int stackIn_1097_0 = 0;
        int stackIn_1168_0 = 0;
        int stackIn_1168_1 = 0;
        Object stackIn_1217_0 = null;
        ProjectileAndImpactEffect stackIn_1217_1 = null;
        ProjectileAndImpactEffect stackIn_1220_0 = null;
        Object stackIn_1258_0 = null;
        Object stackIn_1305_0 = null;
        LevelScreen stackIn_1305_1 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        Quaternion var2 = null;
        ProjectileAndImpactEffect var2_ref = null;
        RuntimeException var2_ref2 = null;
        Quaternion var3_ref_pi = null;
        int var3 = 0;
        ProjectileAndImpactEffect var4_ref_vl = null;
        int var4 = 0;
        int var5 = 0;
        double var5_double = 0.0;
        GameEntity var6_ref_qe = null;
        int var6 = 0;
        double var6_double = 0.0;
        int var7 = 0;
        Object var8 = null;
        int var9 = 0;
        GameEntity var10 = null;
        int var11 = 0;
        int var12 = 0;
        double var13 = 0.0;
        int var15 = 0;
        ProjectileAndImpactEffect var2_refLifetime1;
        ProjectileAndImpactEffect var4_ref_vlLifetime1;
        ProjectileAndImpactEffect var2_refLifetime2;
        ProjectileAndImpactEffect var4_ref_vlLifetime2;
        ProjectileAndImpactEffect var4_ref_vlLifetime1Lifetime1;
        int stackIn_919_0Lifetime1;
        int stackIn_919_1Lifetime1;
        int stackIn_930_0Lifetime1;
        int stackIn_930_1Lifetime1;
        int stackIn_981_0Lifetime1;
        int stackIn_993_0Lifetime1;
        int stackIn_993_1Lifetime1;
        boolean stackIn_1012_0Lifetime1;
        int stackIn_1168_0Lifetime1;
        int stackIn_1168_1Lifetime1;
        double var5_doubleLifetime1;
        int var9Lifetime1;
        int stackIn_981_0Lifetime2;
        double var5_doubleLifetime1Lifetime1;
        var15 = field_B;
        try {
          if (StartupUiState.field_e != this.field_Q ||
            KeyHandler.field_a != this.field_O ||
            0 != ClientInputTiming.field_c) {
            this.field_Q = StartupUiState.field_e;
            AsyncUrlDownload.field_e = true;
            this.field_O = KeyHandler.field_a;
            StrongObjectCacheEntry.field_F = -1;
          }
          if (WidgetStyleProperties.field_jb[98]) {
            StrongObjectCacheEntry.field_F = 0;
            AsyncUrlDownload.field_e = false;
          }
          if (WidgetStyleProperties.field_jb[99]) {
            StrongObjectCacheEntry.field_F = 1;
            AsyncUrlDownload.field_e = false;
          }
          ArchiveRequest.field_s = ArchiveRequest.field_s + 1;
          if (WidgetStyleProperties.field_jb[84]) {
            AsyncUrlDownload.field_e = false;
          }
          EmailFormatValidator.field_k = EmailFormatValidator.field_k + 1;
          AccountTextCharacterCheck.field_f = AccountTextCharacterCheck.field_f - 1;
          PendingRankingTableRequest.field_p = PendingRankingTableRequest.field_p + 1;
          if (10 < ArchiveRequest.field_s) {
            ArchiveRequest.field_s = 0;
          }
          if (GameTickState.level > 1 &&
            this.field_J > 0) {
            this.field_J = this.field_J - 1;
          }
          TooltipUpdater.field_a = TooltipUpdater.field_a + 1;
          if (0 != ClientInputTiming.field_c) {
            EmailFormatValidator.field_k = EmailFormatValidator.field_k - IntrusiveNode.field_i;
            WidgetStyleProperties.field_gb = WidgetStyleProperties.field_gb + 1;
            PendingRankingTableRequest.field_p = PendingRankingTableRequest.field_p + ArchiveIndex.field_d;
            NineSliceRenderer.field_b = NineSliceRenderer.field_b + 1;
          }
          if (null != EmailLoginCredentials.field_i.beginForward(-97)) {
            fieldTemp$0 = this.field_I + 1;
            this.field_I = this.field_I + 1;
            if (fieldTemp$0 == 335) {
              this.field_I = 0;
              EmailLoginCredentials.field_i.removeFirst((byte) -35);
            }
          }
          if (PendingProgressQuery.field_o > 0) {
            PendingProgressQuery.field_o = PendingProgressQuery.field_o - 1;
          }
          if (0 < ProxySocketConnectorFactory.field_a) {
            ProxySocketConnectorFactory.field_a = ProxySocketConnectorFactory.field_a - 1;
          }
          fieldTemp$1 = IndexedSpriteSheetLoader.field_c;
          IndexedSpriteSheetLoader.field_c = IndexedSpriteSheetLoader.field_c + 1;
          if (fieldTemp$1 > GameFontResources.field_a.stringWidth(RegistrationAgreementPane.field_C)) {
            IndexedSpriteSheetLoader.field_c = IndexedSpriteSheetLoader.field_c - GameFontResources.field_a.stringWidth(RegistrationAgreementPane.field_C) * 2;
          }
          if (0 < this.field_R) {
            this.field_R = this.field_R / 2;
          }
          if (this.field_R > 0) {
            this.field_R = this.field_R - 1;
          }
          if (null != IsaacRandom.field_j) {
            if (!DualLinkDequeIterator.field_i) {
              GameConnectionSetup.field_a.setAxisAngle(1.0, 0.0, 0.0, (byte) -20, 0.001);
              this.field_H.multiplyBy(GameConnectionSetup.field_a, -127);
              GameConnectionSetup.field_a.setAxisAngle(0.0, 0.0, 1.0, (byte) -20, 0.0005);
              this.field_H.multiplyBy(GameConnectionSetup.field_a, -125);
            }
            if (null != ObjectCacheEntry.field_r &&
              ProxySocketConnectorFactory.field_a <= 0) {
              ProxySocketConnectorFactory.field_a = 25;
              ObjectCacheEntry.field_r.rampScaledVolume(25, 0);
            }
            if (ProxyAuthenticationRequiredException.field_c == 8) {
              var2_int = NineSliceFrame.updateMembershipSlides((byte) -115, true);
              if (3 == var2_int) {
                MenuSelectionState.openSubscriptionPage(EmailLoginCredentials.getActiveApplet((byte) -68), (byte) -30);
              }
              if (var2_int == 1) {
                IsaacRandom.field_j.field_l = 0;
                ProxyAuthenticationRequiredException.field_c = 0;
                return;
              }
              if (var2_int == 2) {
                ProxyAuthenticationRequiredException.field_c = 0;
                IsaacRandom.field_j.field_l = -1;
                return;
              }
            }
            if (ProxyAuthenticationRequiredException.field_c == 3 &&
              ClientInputTiming.field_c == 1 &&
              IsaacRandom.field_j.field_r != -1) {
              if (IsaacRandom.field_j.field_u != IsaacRandom.field_j.field_r) {
                IsaacRandom.field_j.field_u = IsaacRandom.field_j.field_r;
                if (var15 != 0) {
                  IsaacRandom.field_j.field_u = -1;
                }
              } else {
                IsaacRandom.field_j.field_u = -1;
              }
            }
            if (GameTickState.level <= IsaacRandom.field_j.field_t) {
              if (4 == ProxyAuthenticationRequiredException.field_c) {
                IsaacRandom.field_j.field_p = IsaacRandom.field_j.field_p + 1;
                if (IsaacRandom.field_j.field_p > 50) {
                  IsaacRandom.field_j.field_p = IsaacRandom.field_j.field_p - 50;
                  IsaacRandom.field_j.field_s = IsaacRandom.field_j.field_s - 1;
                }
                if (!(IsaacRandom.field_j.field_s > 0)) {
                  ClientInputTiming.field_d = null;
                  ProxyAuthenticationRequiredException.field_c = 2;
                  IsaacRandom.field_j.field_l = 9;
                  if (ProxyAuthenticationRequiredException.field_a > 0) {
                    ProxyAuthenticationRequiredException.field_c = 3;
                  }
                  StartupLogoMesh.field_L = 256;
                  if (var15 != 0) {
                    IsaacRandom.field_j.field_p = IsaacRandom.field_j.field_p + 1;
                    if (10 < IsaacRandom.field_j.field_p) {
                      IsaacRandom.field_j.field_t = IsaacRandom.field_j.field_t + 1;
                      IsaacRandom.field_j.field_p = IsaacRandom.field_j.field_p - 10;
                    }
                  }
                }
              }
            } else {
              IsaacRandom.field_j.field_p = IsaacRandom.field_j.field_p + 1;
              if (10 < IsaacRandom.field_j.field_p) {
                IsaacRandom.field_j.field_t = IsaacRandom.field_j.field_t + 1;
                IsaacRandom.field_j.field_p = IsaacRandom.field_j.field_p - 10;
              }
            }
            if (ProxyAuthenticationRequiredException.field_c == 0) {
              var2_int = 0;
              while (true) {
                if (var2_int < 9) {
                  stackIn_134_0 = IsaacRandom.field_j.field_l;
                  stackIn_134_1 = var2_int;
                  if (var15 == 0) {
                    if (stackIn_134_0 == stackIn_134_1) {
                      ChatMessage.field_f[var2_int] = ChatMessage.field_f[var2_int] * 15 + 64 >> 4;
                    } else {
                      ChatMessage.field_f[var2_int] = 0 + ChatMessage.field_f[var2_int] * 15 >> 4;
                    }
                    var2_int++;
                    continue;
                  }
                } else {
                  stackIn_134_0 = -3;
                  stackIn_134_1 = ~NetworkArchiveRequest.field_D;
                }
                if (stackIn_134_0 < stackIn_134_1) {
                  break;
                }
                if (WidgetStyleProperties.field_jb[16]) {
                  this.field_H.w = 1.0;
                  var2 = this.field_H;
                  var3_ref_pi = this.field_H;
                  this.field_H.y = 0.0;
                  var2.x = 0.0;
                  var3_ref_pi.z = 0.0;
                }
                if (WidgetStyleProperties.field_jb[17]) {
                  this.field_H.w = 0.1513824462890625;
                  this.field_H.z = -0.939178466796875;
                  this.field_H.y = -0.258941650390625;
                  this.field_H.x = -0.949249267578125;
                }
                if (WidgetStyleProperties.field_jb[18]) {
                  this.field_H.z = -0.0067138671875;
                  this.field_H.y = -0.82244873046875;
                  this.field_H.w = 0.13287353515625;
                  this.field_H.x = -0.552978515625;
                }
                if (WidgetStyleProperties.field_jb[19]) {
                  this.field_H.x = -0.846764809241;
                  this.field_H.w = 0.26812744140625;
                  this.field_H.y = 0.4404144287109375;
                  this.field_H.z = 0.130889892578125;
                }
                if (WidgetStyleProperties.field_jb[20]) {
                  this.field_H.w = 0.7213134765625;
                  this.field_H.z = 0.5408782958984375;
                  this.field_H.y = -0.334014892578125;
                  this.field_H.x = 0.2748870849609375;
                }
                if (!WidgetStyleProperties.field_jb[21]) {
                  break;
                }
                this.field_H.x = -0.5489211794018304;
                this.field_H.y = -0.49565616706475396;
                this.field_H.w = -0.6729829114278874;
                this.field_H.z = -0.010222709116862912;
                break;
              }
            }
            boolean decompiledFrameCompleted16 = true;
            if (ProxyAuthenticationRequiredException.field_c == 4) {
              var2_int = 8;
              while (var2_int < 9) {
                stackIn_176_0 = var2_int;
                stackIn_176_1 = IsaacRandom.field_j.field_l;
                if (var15 != 0) {
                  decompiledFrameCompleted16 = false;
                  break;
                }
                if (stackIn_176_0 != stackIn_176_1) {
                  ChatMessage.field_f[var2_int] = 0 + 15 * ChatMessage.field_f[var2_int] >> 4;
                } else {
                  ChatMessage.field_f[var2_int] = 64 + ChatMessage.field_f[var2_int] * 15 >> 4;
                }
                var2_int++;
              }
            }
            if (decompiledFrameCompleted16) {
              stackIn_176_0 = ~ProxyAuthenticationRequiredException.field_c;
              stackIn_176_1 = -2;
            }
            boolean decompiledFrameCompleted15 = true;
            if (stackIn_176_0 == stackIn_176_1) {
              var2_int = 9;
              while (var2_int < 10) {
                stackIn_191_0 = ~var2_int;
                stackIn_191_1 = ~IsaacRandom.field_j.field_l;
                if (var15 != 0) {
                  decompiledFrameCompleted15 = false;
                  break;
                }
                if (stackIn_191_0 != stackIn_191_1) {
                  ChatMessage.field_f[var2_int] = ChatMessage.field_f[var2_int] * 15 - 0 >> 4;
                } else {
                  ChatMessage.field_f[var2_int] = 64 + ChatMessage.field_f[var2_int] * 15 >> 4;
                }
                var2_int++;
              }
            }
            if (decompiledFrameCompleted15) {
              stackIn_191_0 = 2;
              stackIn_191_1 = ProxyAuthenticationRequiredException.field_c;
            }
            boolean decompiledFrameCompleted14 = true;
            if (stackIn_191_0 == stackIn_191_1) {
              var2_int = 8;
              var3 = var2_int;
              while (10 > var3) {
                stackIn_205_0 = ~IsaacRandom.field_j.field_l;
                stackIn_205_1 = ~var3;
                if (var15 != 0) {
                  decompiledFrameCompleted14 = false;
                  break;
                }
                if (stackIn_205_0 != stackIn_205_1) {
                  ChatMessage.field_f[var3] = 0 + 15 * ChatMessage.field_f[var3] >> 4;
                } else {
                  ChatMessage.field_f[var3] = ChatMessage.field_f[var3] * 15 + 64 >> 4;
                }
                var3++;
              }
            }
            if (decompiledFrameCompleted14) {
              stackIn_205_0 = ~ProxyAuthenticationRequiredException.field_c;
              stackIn_205_1 = -4;
            }
            boolean decompiledFrameCompleted13 = true;
            if (stackIn_205_0 == stackIn_205_1) {
              var2_int = 8;
              if (!DualLinkNode.isStandaloneMode(-1) &&
                !ReflectionCheckQueue.field_d) {
                var2_int = 9;
              }
              var3 = var2_int;
              while (var3 < 10) {
                stackIn_225_0 = IsaacRandom.field_j.field_l;
                stackIn_225_1 = var3;
                if (var15 != 0) {
                  decompiledFrameCompleted13 = false;
                  break;
                }
                if (stackIn_225_0 == stackIn_225_1) {
                  ChatMessage.field_f[var3] = 15 * ChatMessage.field_f[var3] + 64 >> 4;
                } else {
                  ChatMessage.field_f[var3] = 15 * ChatMessage.field_f[var3] + 0 >> 4;
                }
                var3++;
              }
            }
            if (decompiledFrameCompleted13) {
              stackIn_225_0 = 0;
              stackIn_225_1 = StartupLogoMesh.field_L;
            }
            if (stackIn_225_0 < stackIn_225_1) {
              StartupLogoMesh.field_L = StartupLogoMesh.field_L / 2;
            }
            if (StartupLogoMesh.field_L > 0) {
              StartupLogoMesh.field_L = StartupLogoMesh.field_L - 1;
            }
          }
          if (null != IsaacRandom.field_j &&
            DualLinkDequeIterator.field_i) {
            boolean decompiledNaturalLoopExit1 = false;
            while (!(decompiledNaturalLoopExit1 = (!PcmResampler.pollKeyboardEvent(103)))) {
              stackIn_270_0 = SectorCacheStore.field_f;
              stackIn_270_1 = 13;
              if (var15 == 0) {
                if (stackIn_270_0 == stackIn_270_1 &&
                  ProxyAuthenticationRequiredException.field_c == 0) {
                  IsaacRandom.field_j = null;
                }
                if (IsaacRandom.field_j != null &&
                  SectorCacheStore.field_f == 13 && (ProxyAuthenticationRequiredException.field_c == 2 ||
                  ProxyAuthenticationRequiredException.field_c == 1 ||
                  ProxyAuthenticationRequiredException.field_c == 3)) {
                  StartupLogoMesh.field_L = 256;
                  ProxyAuthenticationRequiredException.field_c = 0;
                  ClientInputTiming.field_d = null;
                  continue;
                }
                if (null == IsaacRandom.field_j) {
                  continue;
                }
                IsaacRandom.field_j.handleMenuKeyboardInput(8);
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit1) {
              if (IsaacRandom.field_j == null) {
                return;
              }
              stackIn_270_0 = -4;
              stackIn_270_1 = ~ProxyAuthenticationRequiredException.field_c;
            }
            if (stackIn_270_0 == stackIn_270_1) {
            }
            if (ProxyAuthenticationRequiredException.field_c == 2) {
            }
            if (ProxyAuthenticationRequiredException.field_c == 1) {
            }
            IsaacRandom.field_j.updateMenuPointerSelection(true);
            return;
          }
          if (0 < InteractiveWidget.field_D) {
            InteractiveWidget.field_D = InteractiveWidget.field_D - 6;
          }
          if (0 == MeshFaceMaterial.field_c) {
            AccountCreationResultPanel.field_pb = AccountCreationResultPanel.field_pb - 8;
            if (AccountCreationResultPanel.field_pb <= 0) {
              MeshFaceMaterial.field_c = 1;
              AccountCreationResultPanel.field_pb = 0;
              if (MouseWheelInput.field_e) {
                TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[36], 100, SessionInputState.field_h * 2);
              }
            }
          }
          if (MeshFaceMaterial.field_c == 1) {
            AccountCreationResultPanel.field_pb = AccountCreationResultPanel.field_pb + 1;
            if (AccountCreationResultPanel.field_pb >= 36) {
              AccountCreationResultPanel.field_pb = 0;
              MeshFaceMaterial.field_c = 2;
            }
          }
          if (2 == MeshFaceMaterial.field_c) {
            AccountCreationResultPanel.field_pb = AccountCreationResultPanel.field_pb + 1;
            if (AccountCreationResultPanel.field_pb >= 30) {
              MeshFaceMaterial.field_c = 3;
              AccountCreationResultPanel.field_pb = 0;
            }
          }
          if (MeshFaceMaterial.field_c == 3) {
            AccountCreationResultPanel.field_pb = AccountCreationResultPanel.field_pb + 1;
            if (1 == AccountCreationResultPanel.field_pb &&
              MouseWheelInput.field_e &&
              !DualLinkDequeIterator.field_i) {
              TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[37], 100, SessionInputState.field_h * 2);
            }
            if (AccountCreationResultPanel.field_pb > 250) {
              AccountCreationResultPanel.field_pb = 0;
              MeshFaceMaterial.field_c = 2;
            }
          }
          if (~SecondaryNodeQueue.field_c != ~SessionDisplaySettings.field_a) {
            LabeledWidgetContainer.field_D = LabeledWidgetContainer.field_D - 1;
            if (LabeledWidgetContainer.field_D <= 0) {
              LabeledWidgetContainer.field_D = 255;
              SessionDisplaySettings.field_a = SecondaryNodeQueue.field_c;
            }
          }
          SecondaryNodeQueue.field_c = GameTickState.level % 7 * 6912 + GameTickState.level % 10 * 19 + 851968 * (GameTickState.level % 14);
          if (!DualLinkDequeIterator.field_i) {
            SecondaryNodeQueue.field_c = 858899;
          }
          if (StripedProgressWidget.field_H == 1) {
            if (DisplayMode.entities[0].field_g < 1) {
              dupTemp$2 = DisplayMode.entities[0];
              dupTemp$2.field_g = dupTemp$2.field_g + 1;
              ClientInputTiming.field_b = ClientInputTiming.field_b - 1;
            }
            if (0 >= ClientInputTiming.field_b) {
              StripedProgressWidget.field_H = 0;
            }
          }
          if (StripedProgressWidget.field_H == 2) {
            ClientInputTiming.field_b = ClientInputTiming.field_b - 1;
            if (0 >= ClientInputTiming.field_b) {
              ClientInputTiming.field_b = 5;
              StripedProgressWidget.field_H = 1;
            }
          }
          if (StripedProgressWidget.field_H == 3) {
            ClientInputTiming.field_b = ClientInputTiming.field_b - 1;
            if (ClientInputTiming.field_b <= 0) {
              ClientInputTiming.field_b = 5;
              StripedProgressWidget.field_H = 1;
            }
          }
          if (96 > StatefulSpriteWidgetRenderer.field_r) {
            StatefulSpriteWidgetRenderer.field_r = StatefulSpriteWidgetRenderer.field_r + 1;
          }
          if (StripedProgressWidget.field_H == 4) {
            ClientInputTiming.field_b = ClientInputTiming.field_b - 1;
            if (0 >= ClientInputTiming.field_b) {
              ClientInputTiming.field_b = 5;
              StripedProgressWidget.field_H = 1;
            }
          }
          if (null == DisplayMode.entities[0] ||
            DisplayMode.entities[0].kind != -1) {
            stackIn_368_0 = 0;
            if (DualLinkDequeIterator.field_i) {
              stackIn_369_1 = 0;
            } else {
              stackIn_369_1 = 1;
            }
            if (stackIn_368_0 == stackIn_369_1) {
              this.finishCurrentRun((byte) -69);
            }
          }
          boolean decompiledFrameCompleted3 = true;
          boolean decompiledFrameCompleted2 = true;
          boolean decompiledFrameRemainder17 = true;
          boolean decompiledFrameCompleted4 = true;
          boolean decompiledFrameCompleted5 = true;
          boolean decompiledFrameCompleted1 = true;
          boolean decompiledFrameRemainder20 = true;
          boolean decompiledFrameCompleted7 = true;
          boolean decompiledFrameCompleted6 = true;
          if (DualLinkDequeIterator.field_i) {
            boolean decompiledFrameRemainder16 = true;
            boolean decompiledFrameCompleted10 = true;
            boolean decompiledFrameRemainder15 = true;
            boolean decompiledFrameCompleted12 = true;
            boolean decompiledFrameCompleted11 = true;
            if ((!WidgetStyleProperties.field_jb[98] &&
              4 != StripedProgressWidget.field_H ||
              !(DisplayMode.entities[0].field_g > 0)) &&
              (decompiledFrameRemainder15 = !(!WidgetStyleProperties.field_jb[99])) &&
              (decompiledFrameRemainder15 = !(0 >= DisplayMode.entities[0].field_g))) {
              dupTemp$3 = DisplayMode.entities[0];
              dupTemp$3.velocityY = dupTemp$3.velocityY + 0.05 * Math.cos(2.0 * ((double)DisplayMode.entities[0].heading * 3.141592653589793) / 256.0);
              dupTemp$4 = DisplayMode.entities[0];
              dupTemp$4.velocityX = dupTemp$4.velocityX + 0.05 * Math.sin(2.0 * (3.141592653589793 * (double)DisplayMode.entities[0].heading) / 256.0);
              if (MouseWheelInput.field_e &&
                ProxySocketConnectorFactory.field_a <= 0) {
                TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[0], 100, SessionInputState.field_h / 4);
                ProxySocketConnectorFactory.field_a = 5;
              }
              var2_int = 3;
              var3 = 5;
              var5 = 0;
              while (true) {
                if (var2_int > var5) {
                  var4_ref_vl = new ProjectileAndImpactEffect(1, DisplayMode.entities[0]);
                  var4_ref_vl.field_q = 16711680;
                  var4_ref_vl.field_j = var4_ref_vl.field_j + Math.sin(2.0 * (((double)(96 + DisplayMode.entities[0].heading) + 2.0 * ((double)var3 * Math.random()) - (double)var3) * 3.141592653589793) / 256.0) * 2.0;
                  var4_ref_vl.field_a = var4_ref_vl.field_a + 2.0 * Math.cos(2.0 * (((double)(-var3) + ((double)(-32 + (DisplayMode.entities[0].heading + 128)) + 2.0 * ((double)var3 * Math.random()))) * 3.141592653589793) / 256.0);
                  var4_ref_vl.field_c = var4_ref_vl.field_j * 4.0 + DisplayMode.entities[0].x;
                  var4_ref_vl.field_k = DisplayMode.entities[0].y + var4_ref_vl.field_a * 4.0;
                  var4_ref_vl.field_a = var4_ref_vl.field_a + DisplayMode.entities[0].velocityY;
                  var4_ref_vl.field_j = var4_ref_vl.field_j + DisplayMode.entities[0].velocityX;
                  QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-71)] = var4_ref_vl;
                  var5++;
                  if (var15 == 0) {
                    continue;
                  }
                } else {
                  var5 = 0;
                }
                break;
              }
              while (var2_int > var5) {
                var4_ref_vlLifetime2 = new ProjectileAndImpactEffect(1, DisplayMode.entities[0]);
                var4_ref_vlLifetime2.field_q = 16711680;
                var4_ref_vlLifetime2.field_j = var4_ref_vlLifetime2.field_j + 2.0 * Math.sin(2.0 * (3.141592653589793 * ((double)(32 + DisplayMode.entities[0].heading + 128) + 2.0 * ((double)var3 * Math.random()) - (double)var3)) / 256.0);
                var4_ref_vlLifetime2.field_a = var4_ref_vlLifetime2.field_a + 2.0 * Math.cos(((double)(32 + (DisplayMode.entities[0].heading + 128)) + (double)var3 * Math.random() * 2.0 - (double)var3) * 3.141592653589793 * 2.0 / 256.0);
                var4_ref_vlLifetime2.field_c = var4_ref_vlLifetime2.field_j * 4.0 + DisplayMode.entities[0].x;
                var4_ref_vlLifetime2.field_k = 4.0 * var4_ref_vlLifetime2.field_a + DisplayMode.entities[0].y;
                var4_ref_vlLifetime2.field_j = var4_ref_vlLifetime2.field_j + DisplayMode.entities[0].velocityX;
                var4_ref_vlLifetime2.field_a = var4_ref_vlLifetime2.field_a + DisplayMode.entities[0].velocityY;
                QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-53)] = var4_ref_vlLifetime2;
                var5++;
                if (var15 != 0) {
                  decompiledFrameCompleted12 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted12) {
                decompiledFrameRemainder15 = (var15 != 0);
              }
            }
            if ((decompiledFrameRemainder15) &&
              (decompiledFrameCompleted12)) {
              dupTemp$5 = DisplayMode.entities[0];
              stackIn_415_0 = dupTemp$5;
              stackIn_415_1 = dupTemp$5.velocityY;
              stackIn_415_2 = Math.cos(2.0 * (3.141592653589793 * (double)DisplayMode.entities[0].heading) / 256.0);
              if (8 != TooltipState.field_e) {
                stackIn_416_3 = 0.1;
              } else {
                stackIn_416_3 = 0.15;
              }
              stackIn_415_0.velocityY = stackIn_415_1 - stackIn_415_2 * stackIn_416_3;
              dupTemp$6 = DisplayMode.entities[0];
              stackIn_419_0 = dupTemp$6;
              stackIn_419_1 = dupTemp$6.velocityX;
              stackIn_419_2 = Math.sin(2.0 * (3.141592653589793 * (double)DisplayMode.entities[0].heading) / 256.0);
              if (TooltipState.field_e == 8) {
                stackIn_420_3 = 0.15;
              } else {
                stackIn_420_3 = 0.1;
              }
              stackIn_419_0.velocityX = stackIn_419_1 - stackIn_419_2 * stackIn_420_3;
              if (StripedProgressWidget.field_H == 4) {
                dupTemp$7 = DisplayMode.entities[0];
                dupTemp$7.velocityY = dupTemp$7.velocityY - 0.1 * Math.cos(3.141592653589793 * (double)DisplayMode.entities[0].heading * 2.0 / 256.0);
                dupTemp$8 = DisplayMode.entities[0];
                dupTemp$8.velocityX = dupTemp$8.velocityX - 0.1 * Math.sin((double)DisplayMode.entities[0].heading * 3.141592653589793 * 2.0 / 256.0);
                if (MouseWheelInput.field_e &&
                  ProxySocketConnectorFactory.field_a <= 0) {
                  TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[35], 100, SessionInputState.field_h / 2);
                  ProxySocketConnectorFactory.field_a = 7;
                }
              }
              var2_int = 3;
              var3 = 5;
              if (StripedProgressWidget.field_H == 4) {
                var3 = 10;
                var2_int = 6;
              }
              var5 = 0;
              while (var5 < var2_int) {
                if (var15 != 0) {
                  decompiledFrameCompleted11 = false;
                  break;
                }
                stackIn_440_0 = null;
                stackIn_440_1 = null;
                if (StripedProgressWidget.field_H != 4) {
                  stackIn_441_0 = null;
                  stackIn_441_1 = null;
                  stackIn_441_2 = 1;
                } else {
                  stackIn_441_0 = null;
                  stackIn_441_1 = null;
                  stackIn_441_2 = 4;
                }
                var4_ref_vlLifetime1 = new ProjectileAndImpactEffect(stackIn_441_2, DisplayMode.entities[0]);
                var4_ref_vlLifetime1.field_q = 16711680;
                if (StripedProgressWidget.field_H == 4) {
                  var4_ref_vlLifetime1.field_q = 16776960;
                  var4_ref_vlLifetime1.field_p = 10;
                }
                var4_ref_vlLifetime1.field_j = var4_ref_vlLifetime1.field_j + 4.0 * Math.sin(((double)(-var3) + ((double)DisplayMode.entities[0].heading + Math.random() * (double)var3 * 2.0)) * 3.141592653589793 * 2.0 / 256.0);
                var4_ref_vlLifetime1.field_a = var4_ref_vlLifetime1.field_a + 4.0 * Math.cos(2.0 * (((double)(-var3) + ((double)DisplayMode.entities[0].heading + (double)var3 * Math.random() * 2.0)) * 3.141592653589793) / 256.0);
                var4_ref_vlLifetime1.field_c = var4_ref_vlLifetime1.field_j * 4.0 + DisplayMode.entities[0].x;
                var4_ref_vlLifetime1.field_k = var4_ref_vlLifetime1.field_a * 4.0 + DisplayMode.entities[0].y;
                var4_ref_vlLifetime1.field_a = var4_ref_vlLifetime1.field_a + DisplayMode.entities[0].velocityY;
                var4_ref_vlLifetime1.field_j = var4_ref_vlLifetime1.field_j + DisplayMode.entities[0].velocityX;
                QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-87)] = var4_ref_vlLifetime1;
                var5++;
              }
              if ((decompiledFrameCompleted11) &&
                (4 == StripedProgressWidget.field_H)) {
                var5 = 4 * (ClientInputTiming.field_b % 8);
                while (var5 < 256) {
                  if (var15 != 0) {
                    decompiledFrameCompleted10 = false;
                    break;
                  }
                  stackIn_454_0 = null;
                  stackIn_454_1 = null;
                  if (StripedProgressWidget.field_H == 4) {
                    stackIn_455_0 = null;
                    stackIn_455_1 = null;
                    stackIn_455_2 = 4;
                  } else {
                    stackIn_455_0 = null;
                    stackIn_455_1 = null;
                    stackIn_455_2 = 1;
                  }
                  var4_ref_vlLifetime1Lifetime1 = new ProjectileAndImpactEffect(stackIn_455_2, DisplayMode.entities[0]);
                  var4_ref_vlLifetime1Lifetime1.field_q = 16711680;
                  if (StripedProgressWidget.field_H == 4) {
                    var4_ref_vlLifetime1Lifetime1.field_p = 10;
                    var4_ref_vlLifetime1Lifetime1.field_q = 16776960;
                  }
                  var4_ref_vlLifetime1Lifetime1.field_j = var4_ref_vlLifetime1Lifetime1.field_j + 2.0 * Math.sin(2.0 * (3.141592653589793 * (double)(DisplayMode.entities[0].heading + var5)) / 256.0);
                  var4_ref_vlLifetime1Lifetime1.field_a = var4_ref_vlLifetime1Lifetime1.field_a + Math.cos(2.0 * ((double)(var5 + DisplayMode.entities[0].heading) * 3.141592653589793) / 256.0) * 2.0;
                  var4_ref_vlLifetime1Lifetime1.field_a = var4_ref_vlLifetime1Lifetime1.field_a + DisplayMode.entities[0].velocityY * 0.8;
                  var4_ref_vlLifetime1Lifetime1.field_j = var4_ref_vlLifetime1Lifetime1.field_j + DisplayMode.entities[0].velocityX * 0.8;
                  var4_ref_vlLifetime1Lifetime1.field_c = DisplayMode.entities[0].x;
                  var4_ref_vlLifetime1Lifetime1.field_k = DisplayMode.entities[0].y;
                  QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-67)] = var4_ref_vlLifetime1Lifetime1;
                  var5 += 32;
                }
              }
            }
            if ((decompiledFrameCompleted10) && (!WidgetStyleProperties.field_jb[98] &&
              !WidgetStyleProperties.field_jb[99] &&
              0 < DisplayMode.entities[0].field_g)) {
              dupTemp$9 = DisplayMode.entities[0];
              dupTemp$9.velocityX = dupTemp$9.velocityX * 0.99;
              dupTemp$10 = DisplayMode.entities[0];
              dupTemp$10.velocityY = dupTemp$10.velocityY * 0.99;
              decompiledFrameRemainder16 = (ObjectCacheEntry.field_r != null);
              if ((decompiledFrameRemainder16) &&
                (decompiledFrameRemainder16 = !(0 > ProxySocketConnectorFactory.field_a))) {
                ProxySocketConnectorFactory.field_a = -1;
                ObjectCacheEntry.field_r.rampScaledVolume(25, 0);
                decompiledFrameRemainder16 = (var15 != 0);
              }
            }
            if (decompiledFrameRemainder16) {
              if (null != ObjectCacheEntry.field_r) {
                if (!(0 < ProxySocketConnectorFactory.field_a)) {
                  ProxySocketConnectorFactory.field_a = 10;
                  stackIn_484_0 = ObjectCacheEntry.field_r;
                  stackIn_484_1 = 10;
                  if (MouseWheelInput.field_e) {
                    stackIn_485_2 = SessionInputState.field_h / 2;
                  } else {
                    stackIn_485_2 = 0;
                  }
                  ((PcmSampleStream) (Object) stackIn_484_0).rampScaledVolume(stackIn_484_1, stackIn_485_2);
                  if (var15 != 0) {
                    ObjectCacheEntry.field_r = PcmSampleStream.createForPlaybackRate(DualLinkHashTable.field_e[0], 100, 0);
                    ObjectCacheEntry.field_r.setLoopCount(-1);
                    TextLinkRenderer.field_c.addChildStream(ObjectCacheEntry.field_r);
                    stackIn_491_0 = ObjectCacheEntry.field_r;
                    stackIn_491_1 = 10;
                    if (MouseWheelInput.field_e) {
                      stackIn_492_2 = SessionInputState.field_h / 2;
                    } else {
                      stackIn_492_2 = 0;
                    }
                    ((PcmSampleStream) (Object) stackIn_491_0).rampScaledVolume(stackIn_491_1, stackIn_492_2);
                  }
                }
              } else {
                ObjectCacheEntry.field_r = PcmSampleStream.createForPlaybackRate(DualLinkHashTable.field_e[0], 100, 0);
                ObjectCacheEntry.field_r.setLoopCount(-1);
                TextLinkRenderer.field_c.addChildStream(ObjectCacheEntry.field_r);
                stackIn_491_0 = ObjectCacheEntry.field_r;
                stackIn_491_1 = 10;
                if (MouseWheelInput.field_e) {
                  stackIn_492_2 = SessionInputState.field_h / 2;
                } else {
                  stackIn_492_2 = 0;
                }
                ((PcmSampleStream) (Object) stackIn_491_0).rampScaledVolume(stackIn_491_1, stackIn_492_2);
              }
            }
            dupTemp$11 = DisplayMode.entities[0];
            dupTemp$11.velocityY = dupTemp$11.velocityY * 0.99;
            if (WidgetStyleProperties.field_jb[97] &&
              DisplayMode.entities[0].field_g > 0) {
              stackIn_503_0 = (8 != TooltipState.field_e) ? -75 : -150;
              var2_int = stackIn_503_0;
              if (this.field_M > var2_int / 3) {
                this.field_M = var2_int / 3;
              }
              if (var2_int < this.field_M) {
                this.field_M = this.field_M - 6;
              }
              if (var15 != 0 &&
                this.field_M < 0) {
                this.field_M = this.field_M + 5;
                if (0 < this.field_M) {
                  this.field_M = 0;
                }
              }
            } else {
              if (this.field_M < 0) {
                this.field_M = this.field_M + 5;
                if (0 < this.field_M) {
                  this.field_M = 0;
                }
              }
            }
            dupTemp$12 = DisplayMode.entities[0];
            dupTemp$12.velocityX = dupTemp$12.velocityX * 0.99;
            if (WidgetStyleProperties.field_jb[96] &&
              DisplayMode.entities[0].field_g > 0) {
              stackIn_529_0 = (TooltipState.field_e != 8) ? 75 : 150;
              var2_int = stackIn_529_0;
              if ((var2_int / 3) > this.field_M) {
                this.field_M = var2_int / 3;
              }
              if (this.field_M < var2_int) {
                this.field_M = this.field_M + 6;
              }
              if (var15 != 0 &&
                this.field_M > 0) {
                this.field_M = this.field_M - 5;
                if (this.field_M < 0) {
                  this.field_M = 0;
                }
              }
            } else {
              if (this.field_M > 0) {
                this.field_M = this.field_M - 5;
                if (this.field_M < 0) {
                  this.field_M = 0;
                }
              }
            }
            DisplayMode.entities[0].field_j = this.field_M;
            if ((!WidgetStyleProperties.field_jb[83] &&
              !WidgetStyleProperties.field_jb[82]) &&
              (decompiledFrameRemainder20 = (10 == TooltipState.field_e))) {
              decompiledFrameRemainder20 = !(DisplayMode.entities[0].field_i >= 0);
            }
            if (decompiledFrameRemainder20) {
              if (0 < DisplayMode.entities[0].field_g) {
                regionExit1: {
                  boolean decompiledFrameRemainder14 = true;
                  boolean decompiledFrameRemainder13 = true;
                  boolean decompiledFrameRemainder12 = true;
                  boolean decompiledFrameRemainder11 = true;
                  boolean decompiledFrameRemainder10 = true;
                  boolean decompiledFrameRemainder9 = true;
                  boolean decompiledFrameRemainder8 = true;
                  boolean decompiledFrameRemainder7 = true;
                  boolean decompiledFrameRemainder6 = true;
                  boolean decompiledFrameRemainder5 = true;
                  boolean decompiledFrameRemainder4 = true;
                  var2_int = TooltipState.field_e;
                  if ((var2_int != -1) &&
                    (decompiledFrameRemainder4 = (var2_int != 0)) &&
                    (decompiledFrameRemainder5 = (var2_int != 1 ||
                    var15 != 0)) &&
                    (decompiledFrameRemainder6 = (2 != var2_int)) &&
                    (decompiledFrameRemainder7 = (3 != var2_int ||
                    var15 != 0)) &&
                    (decompiledFrameRemainder8 = (4 != var2_int)) &&
                    (decompiledFrameRemainder9 = (var2_int != 5)) &&
                    (decompiledFrameRemainder10 = (var2_int != 6)) &&
                    (decompiledFrameRemainder11 = (var2_int != 7)) &&
                    (decompiledFrameRemainder12 = (var2_int != 8 ||
                    var15 != 0)) &&
                    (decompiledFrameRemainder13 = (var2_int != 9))) {
                    if (var2_int != 10) {
                      break regionExit1;
                    }
                    decompiledFrameRemainder14 = (var15 != 0);
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9) &&
                    (decompiledFrameRemainder8) &&
                    (decompiledFrameRemainder7) &&
                    (decompiledFrameRemainder6) &&
                    (decompiledFrameRemainder5) &&
                    (decompiledFrameRemainder4)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (DisplayMode.entities[0].field_i > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[27], 100, 2 * SessionInputState.field_h);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9) &&
                    (decompiledFrameRemainder8) &&
                    (decompiledFrameRemainder7) &&
                    (decompiledFrameRemainder6) &&
                    (decompiledFrameRemainder5)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (0 < DisplayMode.entities[0].field_i) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[38], 100, SessionInputState.field_h * 2);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9) &&
                    (decompiledFrameRemainder8) &&
                    (decompiledFrameRemainder7) &&
                    (decompiledFrameRemainder6)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (DisplayMode.entities[0].field_i > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[33], 100, SessionInputState.field_h * 2);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9) &&
                    (decompiledFrameRemainder8) &&
                    (decompiledFrameRemainder7)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (DisplayMode.entities[0].field_i > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[1], 100, SessionInputState.field_h * 2);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9) &&
                    (decompiledFrameRemainder8)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (DisplayMode.entities[0].field_i > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[21], 100, 2 * SessionInputState.field_h);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10) &&
                    (decompiledFrameRemainder9)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (0 < PendingProgressQuery.field_o) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[24], 100, 2 * SessionInputState.field_h);
                    PendingProgressQuery.field_o = 3;
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11) &&
                    (decompiledFrameRemainder10)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (0 < DisplayMode.entities[0].field_i) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[39], 100, SessionInputState.field_h * 2);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12) &&
                    (decompiledFrameRemainder11)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (DisplayMode.entities[0].field_i > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[22], 100, 2 * SessionInputState.field_h);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13) &&
                    (decompiledFrameRemainder12)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (DisplayMode.entities[0].field_i > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[34], 100, 2 * SessionInputState.field_h);
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if ((decompiledFrameRemainder14) &&
                    (decompiledFrameRemainder13)) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (PendingProgressQuery.field_o > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[20], 100, SessionInputState.field_h * 2);
                    PendingProgressQuery.field_o = (int)(Math.random() * 10.0) + 15;
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if (decompiledFrameRemainder14) {
                    if (!MouseWheelInput.field_e) {
                      break regionExit1;
                    }
                    if (PendingProgressQuery.field_o > 0) {
                      break regionExit1;
                    }
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[7], 100, 2 * SessionInputState.field_h);
                    PendingProgressQuery.field_o = 5;
                    if (var15 == 0) {
                      break regionExit1;
                    }
                  }
                  if (MouseWheelInput.field_e &&
                    DisplayMode.entities[0].field_i == -1) {
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[25], 100, SessionInputState.field_h * 2);
                  }
                }
                if (DisplayMode.entities[0].field_i <= 0) {
                  boolean decompiledFrameRemainder3 = true;
                  var4 = TooltipState.field_e;
                  if (var4 != -1 ||
                    var15 != 0) {
                    boolean decompiledFrameCompleted9 = true;
                    boolean decompiledFrameCompleted8 = true;
                    if (var4 == 0) {
                      fieldTemp$13 = AccountRegistrationPanel.field_F + 1;
                      AccountRegistrationPanel.field_F = AccountRegistrationPanel.field_F + 1;
                      if (fieldTemp$13 > 1) {
                        AccountRegistrationPanel.field_F = 0;
                      }
                      DisplayMode.entities[0].field_i = 10;
                      var4 = -4;
                      while (var4 <= 4) {
                        var2_ref = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                        var2_ref.field_j = var2_ref.field_j - Math.sin(2.0 * ((double)(DisplayMode.entities[0].heading + 1 * var4) * 3.141592653589793) / 256.0) * 8.0;
                        var2_ref.field_a = var2_ref.field_a - Math.cos(3.141592653589793 * (double)(1 * var4 + DisplayMode.entities[0].heading) * 2.0 / 256.0) * 8.0;
                        var2_ref.field_k = -((double)var4 * var2_ref.field_j / 4.0) + (DisplayMode.entities[0].y + 2.0 * var2_ref.field_a);
                        var2_ref.field_c = var2_ref.field_a * (double)var4 / 4.0 + (DisplayMode.entities[0].x + 2.0 * var2_ref.field_j);
                        var2_ref.field_q = 255;
                        var2_ref.field_a = var2_ref.field_a + DisplayMode.entities[0].velocityY;
                        var2_ref.field_n = TooltipState.field_e;
                        var2_ref.field_p = 2;
                        var2_ref.field_j = var2_ref.field_j + DisplayMode.entities[0].velocityX;
                        stackIn_993_0 = ~var4;
                        stackIn_993_1 = -1;
                        if (var15 != 0) {
                          decompiledFrameCompleted9 = false;
                          break;
                        }
                        if (stackIn_993_0 == stackIn_993_1 &&
                          AccountRegistrationPanel.field_F == 0 ||
                          var4 != 0 &&
                          1 == AccountRegistrationPanel.field_F) {
                          var2_ref.field_q = 8421631;
                        }
                        QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-109)] = var2_ref;
                        var4 += 4;
                      }
                      decompiledFrameRemainder20 = !(decompiledFrameCompleted9);
                    }
                    if ((decompiledFrameRemainder20) &&
                      (decompiledFrameCompleted9)) {
                      if (var4 == 1) {
                        fieldTemp$14 = AccountRegistrationPanel.field_F + 1;
                        AccountRegistrationPanel.field_F = AccountRegistrationPanel.field_F + 1;
                        if (fieldTemp$14 > 1) {
                          AccountRegistrationPanel.field_F = 0;
                        }
                        DisplayMode.entities[0].field_i = 5;
                        var4 = -3;
                        while (var4 <= 3) {
                          var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                          var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin(2.0 * (3.141592653589793 * (double)(DisplayMode.entities[0].heading + var4)) / 256.0) * 6.0;
                          var2_refLifetime2.field_a = var2_refLifetime2.field_a - 6.0 * Math.cos((double)(DisplayMode.entities[0].heading + var4) * 3.141592653589793 * 2.0 / 256.0);
                          var2_refLifetime2.field_k = DisplayMode.entities[0].y + var2_refLifetime2.field_a * 4.0 - (double)var4 * var2_refLifetime2.field_j / 2.0;
                          var2_refLifetime2.field_c = var2_refLifetime2.field_a * (double)var4 / 2.0 + (var2_refLifetime2.field_j * 4.0 + DisplayMode.entities[0].x);
                          var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX;
                          var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY;
                          var2_refLifetime2.field_p = 1;
                          QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-91)] = var2_refLifetime2;
                          var2_refLifetime2.field_q = 16728128;
                          var2_refLifetime2.field_n = TooltipState.field_e;
                          stackIn_993_0 = ~Math.abs(var4);
                          stackIn_993_1 = -2;
                          if (var15 != 0) {
                            decompiledFrameCompleted8 = false;
                            break;
                          }
                          if (stackIn_993_0 >= stackIn_993_1 &&
                            AccountRegistrationPanel.field_F == 0 ||
                            !(Math.abs(var4) <= 1) &&
                            AccountRegistrationPanel.field_F == 1) {
                            var2_refLifetime2.field_q = 16760896;
                          }
                          var4 += 2;
                        }
                        decompiledFrameRemainder20 = !(decompiledFrameCompleted8);
                      }
                      if ((decompiledFrameRemainder20) &&
                        (decompiledFrameCompleted8)) {
                        if (var4 == 2 &&
                          var15 == 0) {
                          DisplayMode.entities[0].field_i = 6;
                          fieldTemp$15 = AccountRegistrationPanel.field_F + 1;
                          AccountRegistrationPanel.field_F = AccountRegistrationPanel.field_F + 1;
                          if (fieldTemp$15 > 3) {
                            AccountRegistrationPanel.field_F = 0;
                          }
                          var4 = -1;
                          while (var4 <= 1) {
                            var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                            stackIn_981_0 = ~var4;
                            if (stackIn_981_0 == 0) {
                              AccountRegistrationPanel.field_F = 3 - AccountRegistrationPanel.field_F;
                            }
                            var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin(3.141592653589793 * (double)(DisplayMode.entities[0].heading + 4 * (1 + AccountRegistrationPanel.field_F) * var4) * 2.0 / 256.0) * 6.0;
                            var2_refLifetime2.field_a = var2_refLifetime2.field_a - Math.cos((double)(DisplayMode.entities[0].heading + (AccountRegistrationPanel.field_F + 1) * (var4 * 4)) * 3.141592653589793 * 2.0 / 256.0) * 6.0;
                            var2_refLifetime2.field_c = var2_refLifetime2.field_j * 3.0 + DisplayMode.entities[0].x;
                            if (var4 == -1) {
                              AccountRegistrationPanel.field_F = -AccountRegistrationPanel.field_F + 3;
                            }
                            var2_refLifetime2.field_k = DisplayMode.entities[0].y + var2_refLifetime2.field_a * 3.0;
                            var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX;
                            var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY;
                            var2_refLifetime2.field_q = 255;
                            var2_refLifetime2.field_p = 4;
                            var2_refLifetime2.field_n = TooltipState.field_e;
                            if (var4 == 0 &&
                              0 == AccountRegistrationPanel.field_F % 2 ||
                              var4 != 0 &&
                              AccountRegistrationPanel.field_F % 2 == 1) {
                              var2_refLifetime2.field_q = 8421631;
                            }
                            QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-51)] = var2_refLifetime2;
                            var4 += 2;
                          }
                          decompiledFrameRemainder20 = false;
                        }
                        else {
                          if (3 == var4 &&
                            var15 == 0) {
                            DisplayMode.entities[0].field_i = 10;
                            var4 = -3;
                            while (var4 <= 3) {
                              var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                              var5_double = 5.0;
                              stackIn_993_0 = ~Math.abs(var4);
                              stackIn_993_1 = -4;
                              if (stackIn_993_0 == stackIn_993_1) {
                                var5_double = 4.5;
                              }
                              if (2 == Math.abs(var4)) {
                                var5_double = 4.8;
                              }
                              var2_refLifetime2.field_j = var2_refLifetime2.field_j - var5_double * Math.sin((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793 * 2.0 / 256.0);
                              var2_refLifetime2.field_a = var2_refLifetime2.field_a - var5_double * Math.cos((double)(DisplayMode.entities[0].heading + var4) * 3.141592653589793 * 2.0 / 256.0);
                              var2_refLifetime2.field_k = var2_refLifetime2.field_a * 4.0 + DisplayMode.entities[0].y;
                              var2_refLifetime2.field_c = DisplayMode.entities[0].x + var2_refLifetime2.field_j * 4.0;
                              var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY / 5.0;
                              var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX / 5.0;
                              var2_refLifetime2.field_q = 16711680;
                              var2_refLifetime2.field_d = 16744576;
                              var2_refLifetime2.field_p = 3;
                              if (2 == Math.abs(var4)) {
                                var2_refLifetime2.field_q = 16711680;
                                var2_refLifetime2.field_d = 16760960;
                              }
                              if (Math.abs(var4) == 1) {
                                var2_refLifetime2.field_q = 16711680;
                                var2_refLifetime2.field_d = 16777088;
                              }
                              if (Math.abs(var4) == 0) {
                                var2_refLifetime2.field_q = 16711680;
                                var2_refLifetime2.field_d = 16777088;
                              }
                              QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-67)] = var2_refLifetime2;
                              var2_refLifetime2.field_n = TooltipState.field_e;
                              var2_refLifetime2.field_l = 5;
                              var4++;
                            }
                            decompiledFrameRemainder20 = false;
                          }
                          else {
                            if (var4 == 4 &&
                              var15 == 0) {
                              DisplayMode.entities[0].field_i = 0;
                              var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                              var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin(2.0 * (3.141592653589793 * (double)DisplayMode.entities[0].heading) / 256.0) * 8.0;
                              var2_refLifetime2.field_a = var2_refLifetime2.field_a - Math.cos((double)DisplayMode.entities[0].heading * 3.141592653589793 * 2.0 / 256.0) * 8.0;
                              var2_refLifetime2.field_q = 12422335;
                              var2_refLifetime2.field_m = 2;
                              var2_refLifetime2.field_k = var2_refLifetime2.field_a * 2.0 + DisplayMode.entities[0].y;
                              var2_refLifetime2.field_d = 9578383;
                              var2_refLifetime2.field_c = 2.0 * var2_refLifetime2.field_j + DisplayMode.entities[0].x;
                              var2_refLifetime2.field_l = 1000;
                              var2_refLifetime2.field_p = 1;
                              var4 = RankingRequestState.findFreeParticleSlot(-36);
                              if (var4 != -1) {
                                QuickChatPhraseLoader.field_b[var4] = var2_refLifetime2;
                              }
                              var2_refLifetime2.field_n = TooltipState.field_e;
                              decompiledFrameRemainder20 = false;
                            }
                            else {
                              if (5 == var4 &&
                                var15 == 0) {
                                DisplayMode.entities[0].field_i = 35;
                                var4 = -30;
                                while (30 >= var4) {
                                  var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                  var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin(3.141592653589793 * (double)(var4 + DisplayMode.entities[0].heading) * 2.0 / 256.0) * 4.0;
                                  var2_refLifetime2.field_a = var2_refLifetime2.field_a - 4.0 * Math.cos((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793 * 2.0 / 256.0);
                                  var2_refLifetime2.field_c = DisplayMode.entities[0].x + var2_refLifetime2.field_j * 4.0;
                                  var2_refLifetime2.field_k = DisplayMode.entities[0].y + 4.0 * var2_refLifetime2.field_a;
                                  var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX;
                                  var2_refLifetime2.field_p = 1;
                                  var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY;
                                  var2_refLifetime2.field_q = 65280 + (Math.abs(var4) * 255 / 30 << 16 & 16771312);
                                  QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-54)] = var2_refLifetime2;
                                  var2_refLifetime2.field_n = TooltipState.field_e;
                                  var4++;
                                }
                                decompiledFrameRemainder20 = false;
                              }
                              else {
                                if (6 == var4) {
                                  DisplayMode.entities[0].field_i = 5;
                                  var4 = -10;
                                  while (var4 <= 10) {
                                    var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                    var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793 * 2.0 / 256.0) * 6.0;
                                    var2_refLifetime2.field_a = var2_refLifetime2.field_a - 6.0 * Math.cos(2.0 * ((double)(DisplayMode.entities[0].heading + var4) * 3.141592653589793) / 256.0);
                                    var2_refLifetime2.field_c = var2_refLifetime2.field_j * 4.0 + DisplayMode.entities[0].x;
                                    var2_refLifetime2.field_k = DisplayMode.entities[0].y + var2_refLifetime2.field_a * 4.0;
                                    var2_refLifetime2.field_p = 1;
                                    var2_refLifetime2.field_d = 65535;
                                    var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY;
                                    var2_refLifetime2.field_q = 16776960;
                                    var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX;
                                    QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-113)] = var2_refLifetime2;
                                    var2_refLifetime2.field_n = TooltipState.field_e;
                                    var4 += 4;
                                    if (var15 != 0) {
                                      decompiledFrameCompleted7 = false;
                                      break;
                                    }
                                  }
                                  decompiledFrameRemainder20 = !(decompiledFrameCompleted7);
                                }
                                if ((decompiledFrameRemainder20) &&
                                  (decompiledFrameCompleted7)) {
                                  if (var4 == 7 &&
                                    var15 == 0) {
                                    DisplayMode.entities[0].field_i = 10;
                                    var4 = -11;
                                    while (var4 <= -9) {
                                      var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                      var5_doubleLifetime1 = 5.0;
                                      stackIn_919_0 = 3;
                                      stackIn_919_1 = Math.abs(var4 + 10);
                                      if (stackIn_919_0 == stackIn_919_1) {
                                        var5_doubleLifetime1 = 4.5;
                                      }
                                      if (2 == Math.abs(var4 + 10)) {
                                        var5_doubleLifetime1 = 4.8;
                                      }
                                      var2_refLifetime2.field_j = var2_refLifetime2.field_j - var5_doubleLifetime1 * Math.sin(2.0 * ((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793) / 256.0);
                                      var2_refLifetime2.field_a = var2_refLifetime2.field_a - var5_doubleLifetime1 * Math.cos(2.0 * (3.141592653589793 * (double)(var4 + DisplayMode.entities[0].heading)) / 256.0);
                                      var2_refLifetime2.field_c = DisplayMode.entities[0].x + 4.0 * var2_refLifetime2.field_j;
                                      var2_refLifetime2.field_k = DisplayMode.entities[0].y + var2_refLifetime2.field_a * 4.0;
                                      var2_refLifetime2.field_l = 5;
                                      var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY / 5.0;
                                      var2_refLifetime2.field_d = 8454143;
                                      var2_refLifetime2.field_q = 255;
                                      var2_refLifetime2.field_p = 2;
                                      var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX / 5.0;
                                      QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-71)] = var2_refLifetime2;
                                      var2_refLifetime2.field_n = TooltipState.field_e;
                                      var4++;
                                    }
                                    var4 = -3;
                                    while (true) {
                                      stackIn_919_0Lifetime1 = var4;
                                      stackIn_919_1Lifetime1 = 3;
                                      if (stackIn_919_0Lifetime1 > stackIn_919_1Lifetime1) {
                                        break;
                                      }
                                      var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                      var5_doubleLifetime1 = 5.0;
                                      stackIn_930_0 = ~Math.abs(var4);
                                      stackIn_930_1 = -4;
                                      if (stackIn_930_0 == stackIn_930_1) {
                                        var5_doubleLifetime1 = 4.5;
                                      }
                                      if (Math.abs(var4) == 2) {
                                        var5_doubleLifetime1 = 4.8;
                                      }
                                      var2_refLifetime2.field_j = var2_refLifetime2.field_j - var5_doubleLifetime1 * Math.sin(3.141592653589793 * (double)(var4 + DisplayMode.entities[0].heading) * 2.0 / 256.0);
                                      var2_refLifetime2.field_a = var2_refLifetime2.field_a - var5_doubleLifetime1 * Math.cos(2.0 * (3.141592653589793 * (double)(var4 + DisplayMode.entities[0].heading)) / 256.0);
                                      var2_refLifetime2.field_c = var2_refLifetime2.field_j * 4.0 + DisplayMode.entities[0].x;
                                      var2_refLifetime2.field_k = var2_refLifetime2.field_a * 4.0 + DisplayMode.entities[0].y;
                                      var2_refLifetime2.field_p = 3;
                                      var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY / 5.0;
                                      var2_refLifetime2.field_q = 49407;
                                      var2_refLifetime2.field_d = 8454143;
                                      var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX / 5.0;
                                      QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-40)] = var2_refLifetime2;
                                      var2_refLifetime2.field_n = TooltipState.field_e;
                                      var2_refLifetime2.field_l = 5;
                                      var4++;
                                    }
                                    var4 = 9;
                                    while (true) {
                                      stackIn_930_0Lifetime1 = ~var4;
                                      stackIn_930_1Lifetime1 = -12;
                                      if (stackIn_930_0Lifetime1 < stackIn_930_1Lifetime1) {
                                        break;
                                      }
                                      var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                      var5_doubleLifetime1 = 5.0;
                                      stackIn_993_0 = Math.abs(var4 - 10);
                                      stackIn_993_1 = 3;
                                      if (stackIn_993_0 == stackIn_993_1) {
                                        var5_doubleLifetime1 = 4.5;
                                      }
                                      if (Math.abs(var4 - 10) == 2) {
                                        var5_doubleLifetime1 = 4.8;
                                      }
                                      var2_refLifetime2.field_j = var2_refLifetime2.field_j - var5_doubleLifetime1 * Math.sin(2.0 * (3.141592653589793 * (double)(var4 + DisplayMode.entities[0].heading)) / 256.0);
                                      var2_refLifetime2.field_a = var2_refLifetime2.field_a - Math.cos(2.0 * ((double)(DisplayMode.entities[0].heading + var4) * 3.141592653589793) / 256.0) * var5_doubleLifetime1;
                                      var2_refLifetime2.field_k = 4.0 * var2_refLifetime2.field_a + DisplayMode.entities[0].y;
                                      var2_refLifetime2.field_c = DisplayMode.entities[0].x + 4.0 * var2_refLifetime2.field_j;
                                      var2_refLifetime2.field_q = 255;
                                      var2_refLifetime2.field_p = 2;
                                      var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX / 5.0;
                                      var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY / 5.0;
                                      var2_refLifetime2.field_d = 8454143;
                                      QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-112)] = var2_refLifetime2;
                                      var2_refLifetime2.field_n = TooltipState.field_e;
                                      var2_refLifetime2.field_l = 5;
                                      var4++;
                                    }
                                    decompiledFrameRemainder20 = false;
                                  }
                                  else {
                                    if (var4 == 8 &&
                                      var15 == 0) {
                                      DisplayMode.entities[0].field_i = 1;
                                      var4 = 0;
                                      while (10 > var4) {
                                        var5_doubleLifetime1Lifetime1 = -8.0 + Math.random() * 17.0;
                                        var2_refLifetime2 = new ProjectileAndImpactEffect(4, DisplayMode.entities[0]);
                                        var2_refLifetime2.field_q = 16776960;
                                        var2_refLifetime2.field_j = var2_refLifetime2.field_j - 5.0 * Math.sin(2.0 * (3.141592653589793 * (var5_doubleLifetime1Lifetime1 + (double)DisplayMode.entities[0].heading)) / 256.0);
                                        var2_refLifetime2.field_a = var2_refLifetime2.field_a - 5.0 * Math.cos(2.0 * (((double)DisplayMode.entities[0].heading + var5_doubleLifetime1Lifetime1) * 3.141592653589793) / 256.0);
                                        var2_refLifetime2.field_c = var2_refLifetime2.field_j * 3.0 + DisplayMode.entities[0].x;
                                        var2_refLifetime2.field_k = DisplayMode.entities[0].y + var2_refLifetime2.field_a * 3.0;
                                        var2_refLifetime2.field_j = var2_refLifetime2.field_j + DisplayMode.entities[0].velocityX;
                                        var2_refLifetime2.field_p = 2;
                                        var2_refLifetime2.field_m = 1;
                                        var2_refLifetime2.field_a = var2_refLifetime2.field_a + DisplayMode.entities[0].velocityY;
                                        QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-80)] = var2_refLifetime2;
                                        var4++;
                                      }
                                      decompiledFrameRemainder20 = false;
                                    }
                                    else {
                                      if (var4 == 9) {
                                        DisplayMode.entities[0].field_i = 1;
                                        var4 = -2;
                                        while (var4 <= 2) {
                                          var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                          var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin(2.0 * ((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793) / 256.0) * 2.0;
                                          var2_refLifetime2.field_a = var2_refLifetime2.field_a - Math.cos(2.0 * (3.141592653589793 * (double)(DisplayMode.entities[0].heading + var4)) / 256.0) * 2.0;
                                          var2_refLifetime2.field_m = 2;
                                          var2_refLifetime2.field_q = 16711680;
                                          var2_refLifetime2.field_d = 16776960;
                                          var2_refLifetime2.field_k = 8.0 * var2_refLifetime2.field_a + DisplayMode.entities[0].y;
                                          var2_refLifetime2.field_p = 1;
                                          var2_refLifetime2.field_c = 8.0 * var2_refLifetime2.field_j + DisplayMode.entities[0].x;
                                          QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-70)] = var2_refLifetime2;
                                          var2_refLifetime2.field_l = 1001;
                                          var2_refLifetime2.field_n = TooltipState.field_e;
                                          var4 += 4;
                                          if (var15 != 0) {
                                            decompiledFrameCompleted6 = false;
                                            break;
                                          }
                                        }
                                        decompiledFrameRemainder20 = !(decompiledFrameCompleted6);
                                      }
                                      if (((decompiledFrameRemainder20) && (decompiledFrameCompleted6)) &&
                                        (decompiledFrameRemainder20 = (10 == var4)) &&
                                        (decompiledFrameRemainder3 = (var15 == 0))) {
                                        dupTemp$16 = DisplayMode.entities[0];
                                        dupTemp$16.field_i = dupTemp$16.field_i - 1;
                                        if (DisplayMode.entities[0].field_i <= -25) {
                                          DisplayMode.entities[0].field_i = 10;
                                        }
                                        var3 = -DisplayMode.entities[0].field_i;
                                        if (15 < var3) {
                                          var3 = -var3 + 25;
                                        }
                                        if (var3 > 10) {
                                          var3 = 10;
                                        }
                                        if (var3 < 1) {
                                          var3 = 1;
                                        }
                                        var4 = -1;
                                        while (var4 <= 1) {
                                          var2_refLifetime2 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                                          var2_refLifetime2.field_j = var2_refLifetime2.field_j - Math.sin(2.0 * (3.141592653589793 * (double)(DisplayMode.entities[0].heading + 0 * var4)) / 256.0) * 8.0;
                                          var2_refLifetime2.field_a = var2_refLifetime2.field_a - Math.cos(2.0 * (3.141592653589793 * (double)(DisplayMode.entities[0].heading + var4 * 0)) / 256.0) * 8.0;
                                          var2_refLifetime2.field_m = 2;
                                          var2_refLifetime2.field_p = var3;
                                          var2_refLifetime2.field_q = 65535;
                                          var2_refLifetime2.field_d = 16777215;
                                          var2_refLifetime2.field_c = (double)var4 * var2_refLifetime2.field_a * (double)var3 / 10.0 + (var2_refLifetime2.field_j * 2.0 + DisplayMode.entities[0].x);
                                          var2_refLifetime2.field_k = DisplayMode.entities[0].y + var2_refLifetime2.field_a * 2.0 - var2_refLifetime2.field_j * (double)var4 * (double)var3 / 10.0;
                                          QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-75)] = var2_refLifetime2;
                                          var2_refLifetime2.field_l = 6;
                                          var2_refLifetime2.field_n = TooltipState.field_e;
                                          stackIn_981_0Lifetime2 = var4;
                                          if (stackIn_981_0Lifetime2 != 0) {
                                            var2_refLifetime2.field_n = 11;
                                          }
                                          var4++;
                                        }
                                        decompiledFrameRemainder20 = false;
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                    if ((decompiledFrameRemainder20) &&
                      (decompiledFrameRemainder3) &&
                      (decompiledFrameCompleted7) &&
                      (decompiledFrameCompleted6)) {
                      while (true) {
                        if (stackIn_993_0 == stackIn_993_1 &&
                          NetworkArchiveRequest.field_D >= 2) {
                          TooltipState.field_e = TooltipState.field_e + 1;
                          TooltipState.field_c = true;
                          if (TooltipState.field_e > 10) {
                            TooltipState.field_e = -1;
                          }
                        }
                        if (41 == SectorCacheStore.field_f &&
                          NetworkArchiveRequest.field_D >= 2) {
                          stackIn_1012_0 = !(KeyCodeMap.field_b);
                          KeyCodeMap.field_b = stackIn_1012_0;
                        }
                        if (SectorCacheStore.field_f == 48 &&
                          NetworkArchiveRequest.field_D >= 2) {
                          AchievementRecorder.recordAchievementEarned(255, 0, 1);
                        }
                        if (SectorCacheStore.field_f == 13) {
                          decompiledFrameCompleted5 = false;
                          break;
                        }
                        if (!PcmResampler.pollKeyboardEvent(89)) {
                          decompiledFrameCompleted4 = false;
                          break;
                        }
                        stackIn_1026_0 = ~SectorCacheStore.field_f;
                        if (var15 != 0) {
                          decompiledFrameCompleted3 = false;
                          break;
                        }
                        stackIn_993_0 = stackIn_1026_0;
                        stackIn_993_1 = -34;
                      }
                    }
                  }
                  if ((decompiledFrameRemainder20) &&
                    (decompiledFrameCompleted7) &&
                    (decompiledFrameCompleted6) &&
                    (decompiledFrameCompleted5) &&
                    (decompiledFrameCompleted4) &&
                    (decompiledFrameCompleted3)) {
                    fieldTemp$17 = AccountRegistrationPanel.field_F + 1;
                    AccountRegistrationPanel.field_F = AccountRegistrationPanel.field_F + 1;
                    if (fieldTemp$17 > 4) {
                      AccountRegistrationPanel.field_F = 0;
                    }
                    DisplayMode.entities[0].field_i = 5;
                    var4 = AccountRegistrationPanel.field_F - 1;
                    if (var4 == 2) {
                      var4 = 0;
                    }
                    if (var4 == 3) {
                      var4 = -1;
                    }
                    var2_refLifetime1 = new ProjectileAndImpactEffect(0, DisplayMode.entities[0]);
                    var2_refLifetime1.field_j = var2_refLifetime1.field_j - Math.sin(2.0 * ((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793) / 256.0) * 8.0;
                    var2_refLifetime1.field_a = var2_refLifetime1.field_a - Math.cos((double)(var4 + DisplayMode.entities[0].heading) * 3.141592653589793 * 2.0 / 256.0) * 8.0;
                    var2_refLifetime1.field_k = var2_refLifetime1.field_a * 2.0 + DisplayMode.entities[0].y;
                    var2_refLifetime1.field_c = DisplayMode.entities[0].x + var2_refLifetime1.field_j * 2.0;
                    var2_refLifetime1.field_q = 255;
                    var2_refLifetime1.field_p = 1;
                    var2_refLifetime1.field_n = TooltipState.field_e;
                    var2_refLifetime1.field_j = var2_refLifetime1.field_j + DisplayMode.entities[0].velocityX;
                    var2_refLifetime1.field_a = var2_refLifetime1.field_a + DisplayMode.entities[0].velocityY;
                    if (0 == var4) {
                      var2_refLifetime1.field_q = 8421631;
                      var2_refLifetime1.field_p = 2;
                    }
                    QuickChatPhraseLoader.field_b[RankingRequestState.findFreeParticleSlot(-27)] = var2_refLifetime1;
                  }
                }
              }
            }
          }
          if ((decompiledFrameCompleted5) &&
            (decompiledFrameCompleted4) &&
            (decompiledFrameCompleted3)) {
            stackIn_981_0Lifetime1 = DualLinkDequeIterator.field_i ? 1 : 0;
            decompiledFrameRemainder17 = (stackIn_981_0Lifetime1 != 0);
            if ((decompiledFrameRemainder17) &&
              (decompiledFrameRemainder17 = (IsaacRandom.field_j == null))) {
              while (PcmResampler.pollKeyboardEvent(89)) {
                stackIn_1026_0 = ~SectorCacheStore.field_f;
                if (var15 != 0) {
                  decompiledFrameCompleted2 = false;
                  break;
                }
                stackIn_993_0Lifetime1 = stackIn_1026_0;
                stackIn_993_1Lifetime1 = -34;
                if (stackIn_993_0Lifetime1 == stackIn_993_1Lifetime1 &&
                  NetworkArchiveRequest.field_D >= 2) {
                  TooltipState.field_e = TooltipState.field_e + 1;
                  TooltipState.field_c = true;
                  if (TooltipState.field_e > 10) {
                    TooltipState.field_e = -1;
                  }
                }
                if (41 == SectorCacheStore.field_f &&
                  NetworkArchiveRequest.field_D >= 2) {
                  stackIn_1012_0Lifetime1 = !(KeyCodeMap.field_b);
                  KeyCodeMap.field_b = stackIn_1012_0Lifetime1;
                }
                if (SectorCacheStore.field_f == 48 &&
                  NetworkArchiveRequest.field_D >= 2) {
                  AchievementRecorder.recordAchievementEarned(255, 0, 1);
                }
                if (SectorCacheStore.field_f == 13) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted2) {
                decompiledFrameRemainder17 = !(decompiledFrameCompleted1);
              }
            }
          }
          if ((decompiledFrameRemainder17) &&
            (decompiledFrameCompleted4) &&
            (decompiledFrameCompleted3) &&
            (decompiledFrameCompleted2)) {
            IsaacRandom.field_j = new LevelScreen(this);
            ProxyAuthenticationRequiredException.field_c = 0;
            return;
          }
          if ((decompiledFrameCompleted3) &&
            (decompiledFrameCompleted2)) {
            this.playRandomAmbientSound(50);
            stackIn_1026_0 = 0;
          }
          var2_int = stackIn_1026_0;
          var3 = 0;
          var4 = 0;
          var5 = 0;
          scanLoop2: while (true) {
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameRemainder19 = true;
            boolean decompiledFrameRemainder1 = true;
            if (var5 < 1000) {
              stackIn_1090_0 = DisplayMode.entities[var5];
              if (var15 == 0) {
                if (stackIn_1090_0 != null &&
                  14 == DisplayMode.entities[var5].kind &&
                  var5 < 999 && (null == DisplayMode.entities[1 + var5] ||
                  DisplayMode.entities[1 + var5].kind != 14)) {
                  var6_ref_qe = DisplayMode.entities[var5];
                  DisplayMode.entities[var5] = DisplayMode.entities[1 + var5];
                  DisplayMode.entities[1 + var5] = var6_ref_qe;
                }
                if (DisplayMode.entities[var5] != null) {
                  if (DisplayMode.entities[var5].kind != -1) {
                    if (DisplayMode.entities[var5].kind != 11) {
                      var4++;
                      if (1 == DisplayMode.entities[var5].kind) {
                        var4 += 2;
                      }
                      if (DisplayMode.entities[var5].kind == 5) {
                        var4 += 2;
                      }
                      if (3 == DisplayMode.entities[var5].kind) {
                        var4 += 2;
                      }
                      if (7 == DisplayMode.entities[var5].kind) {
                        var4 += 4;
                      }
                      if (6 == DisplayMode.entities[var5].kind) {
                        var4 += 4;
                      }
                      if (DisplayMode.entities[var5].kind == 14) {
                        var4 += 20;
                      }
                    }
                  } else {
                    var2_int = (int)DisplayMode.entities[var5].x;
                    var3 = (int)DisplayMode.entities[var5].y;
                  }
                  DisplayMode.entities[var5] = DisplayMode.entities[var5].tickEntity(-95);
                }
                var5++;
                continue;
              }
            } else {
              decompiledFrameRemainder2 = !(!DualLinkDequeIterator.field_i);
              if (((decompiledFrameRemainder2) &&
                (decompiledFrameRemainder2 = !(!SessionInputState.isSessionFlagSet(-12663, 0)))) &&
                (decompiledFrameRemainder1 = (null != DisplayMode.entities[0])) &&
                (decompiledFrameRemainder1 = (DisplayMode.entities[0].kind == -1))) {
                stackIn_1090_0 = DisplayMode.entities[0];
              }
            }
            if ((decompiledFrameRemainder2) && (decompiledFrameRemainder1) && (stackIn_1090_0.field_g <= 0 &&
              0 == StripedProgressWidget.field_H)) {
              stackIn_1097_0 = 1;
              decompiledFrameRemainder19 = false;
            }
            if ((decompiledFrameRemainder19) &&
              (decompiledFrameRemainder2)) {
              stackIn_1097_0 = 0;
            }
            if (decompiledFrameRemainder2) {
              var5 = stackIn_1097_0;
              if (var5 == 0) {
                SessionInputState.field_c = SessionInputState.field_c - 1;
                if (SessionInputState.field_c < 0) {
                  var6 = ClientInputTiming.field_b;
                  if (var6 > 5) {
                    var6 = 5;
                  }
                  SessionInputState.field_c = 25 + var6 * 25;
                  var7 = 160 - var6 * 32;
                  if (var7 > 0 &&
                    MouseWheelInput.field_e) {
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[46], var7, SessionInputState.field_h * 6);
                  }
                }
              }
              AppletPageLauncher.field_c = AppletPageLauncher.field_c + 1;
              var6_double = 1.7976931348623157e+308;
              var8 = null;
              var9 = 0;
              while (var9 < 1000) {
                var10 = DisplayMode.entities[var9];
                if (var15 != 0) {
                  break scanLoop2;
                }
                if (var10 != null &&
                  var10.kind != -1 &&
                  var10.isSpecialPickup((byte) -102)) {
                  var11 = -(int)var10.x + var2_int;
                  var12 = var3 - (int)var10.y;
                  var13 = Math.sqrt((double)(var12 * var12 + var11 * var11));
                  if (var13 < var6_double) {
                    var6_double = var13;
                    var8 = var10;
                  }
                }
                var9++;
              }
              if (null != var8) {
                var9Lifetime1 = 128;
                if (var6_double > 0.0) {
                  var9Lifetime1 = (int)(2560.0 / var6_double);
                }
                if (var9Lifetime1 > 128) {
                  var9Lifetime1 = 128;
                }
                EmailDomainLabelValidator.field_a = EmailDomainLabelValidator.field_a + var9Lifetime1;
                if (!(256 >= EmailDomainLabelValidator.field_a)) {
                  if (MouseWheelInput.field_e) {
                    TextLinkRenderer.field_c.playSample(DualLinkHashTable.field_e[13], var9Lifetime1, SessionInputState.field_h * 64 / 50);
                  }
                  EmailDomainLabelValidator.field_a = 0;
                }
              }
            }
            ArchiveNetworkClient.field_b = ArchiveNetworkClient.field_b - var2_int;
            MembershipOfferUi.field_b = MembershipOfferUi.field_b - var3;
            GameConnectionSetup.field_a.setAxisAngle(1.0, 0.0, 0.0, (byte) -20, 0.001 * (double)var3);
            this.field_H.multiplyBy(GameConnectionSetup.field_a, -125);
            GameConnectionSetup.field_a.setAxisAngle(0.0, 0.0, 1.0, (byte) -20, 0.001 * (double)(-var2_int));
            this.field_H.multiplyBy(GameConnectionSetup.field_a, -126);
            var5 = 0;
            break;
          }
          var6 = 0;
          scanLoop3: while (true) {
            regionExit4: {
              boolean decompiledFrameRemainder21 = true;
              boolean decompiledFrameCompleted0 = true;
              boolean decompiledFrameRemainder18 = true;
              if (var6 < 12) {
                AchievementUnlockRequest.field_k[var5] = AchievementUnlockRequest.field_k[var5] + (-(var2_int << 4) + AchievementUnlockRequest.field_k[var5 + 2]);
                AchievementUnlockRequest.field_k[1 + var5] = AchievementUnlockRequest.field_k[1 + var5] + (AchievementUnlockRequest.field_k[var5 + 3] - (var3 << 4));
                stackIn_1168_0 = AchievementUnlockRequest.field_k[var5];
                stackIn_1168_1 = -2048;
                if (var15 != 0) {
                  if (stackIn_1168_0 < stackIn_1168_1) {
                    stackIn_1220_0 = QuickChatPhraseLoader.field_b[var5];
                    decompiledFrameRemainder18 = false;
                  }
                  decompiledFrameRemainder21 = !(decompiledFrameRemainder18);
                }
                if ((decompiledFrameRemainder21) &&
                  (decompiledFrameRemainder18)) {
                  if (stackIn_1168_0 < stackIn_1168_1) {
                    AchievementUnlockRequest.field_k[var5] = AchievementUnlockRequest.field_k[var5] + 14336;
                  }
                  if (AchievementUnlockRequest.field_k[var5] > 12288) {
                    AchievementUnlockRequest.field_k[var5] = AchievementUnlockRequest.field_k[var5] - 14336;
                  }
                  if (AchievementUnlockRequest.field_k[1 + var5] < -2048) {
                    AchievementUnlockRequest.field_k[1 + var5] = AchievementUnlockRequest.field_k[1 + var5] + 11776;
                  }
                  if (AchievementUnlockRequest.field_k[1 + var5] > 9728) {
                    AchievementUnlockRequest.field_k[var5 + 1] = AchievementUnlockRequest.field_k[var5 + 1] - 11776;
                  }
                  var5 += 4;
                  var6++;
                  continue;
                }
              }
              if ((decompiledFrameRemainder21) &&
                (decompiledFrameRemainder18)) {
                var5 = 0;
                while (true) {
                  stackIn_1168_0Lifetime1 = var5;
                  stackIn_1168_1Lifetime1 = 3000;
                  if (stackIn_1168_0Lifetime1 >= stackIn_1168_1Lifetime1) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  stackIn_1220_0 = QuickChatPhraseLoader.field_b[var5];
                  if (var15 != 0) {
                    break;
                  }
                  if (stackIn_1220_0 != null &&
                    5 == QuickChatPhraseLoader.field_b[var5].field_f) {
                    QuickChatPhraseLoader.field_b[var5] = null;
                  }
                  var5++;
                }
              }
              if ((decompiledFrameRemainder21) &&
                (decompiledFrameCompleted0)) {
                while (true) {
                  ((ProjectileAndImpactEffect) (Object) stackIn_1220_0).offsetForCameraScroll(var3, var2_int, param0);
                  do {
                    var5++;
                    if (var15 != 0) {
                      break regionExit4;
                    }
                    if (var5 >= 3000) {
                      break regionExit4;
                    }
                    stackIn_1258_0 = null;
                    stackIn_1217_0 = stackIn_1258_0;
                    stackIn_1217_1 = QuickChatPhraseLoader.field_b[var5];
                  } while (stackIn_1217_0 == stackIn_1217_1);
                  stackIn_1220_0 = QuickChatPhraseLoader.field_b[var5];
                }
              }
              var5 = 0;
              while (3000 > var5) {
                stackIn_1217_0 = null;
                stackIn_1217_1 = QuickChatPhraseLoader.field_b[var5];
                if (var15 != 0) {
                  while (true) {
                    if (stackIn_1217_0 != stackIn_1217_1) {
                      stackIn_1220_0 = QuickChatPhraseLoader.field_b[var5];
                      ((ProjectileAndImpactEffect) (Object) stackIn_1220_0).offsetForCameraScroll(var3, var2_int, param0);
                    }
                    var5++;
                    break regionExit4;
                  }
                }
                if (stackIn_1217_0 != stackIn_1217_1) {
                  QuickChatPhraseLoader.field_b[var5] = QuickChatPhraseLoader.field_b[var5].tickProjectileEffect((byte) -126);
                }
                var5++;
                if (var15 == 0) {
                  continue;
                }
                break;
              }
              IndexedSpriteState.field_j = 0;
              var5 = 0;
              while (var5 < 1000) {
                stackIn_1258_0 = null;
                if (var15 != 0) {
                  break scanLoop3;
                }
                if (stackIn_1258_0 != EmailLoginCredentials.field_e[var5]) {
                  EmailLoginCredentials.field_e[var5] = EmailLoginCredentials.field_e[var5].update(0);
                  IndexedSpriteState.field_j = IndexedSpriteState.field_j + 1;
                }
                var5++;
              }
              var5 = 0;
              while (var5 < 1000) {
                stackIn_1258_0 = null;
                if (var15 != 0) {
                  break scanLoop3;
                }
                if (stackIn_1258_0 != DisplayMode.entities[var5]) {
                  DisplayMode.entities[var5].offsetForCameraScroll((byte) -110, var2_int, var3);
                }
                var5++;
              }
              if (!param0) {
                return;
              }
              var5 = 0;
              while (var5 < 3000) {
                stackIn_1258_0 = null;
                if (var15 != 0) {
                  break scanLoop3;
                }
                stackIn_1217_0 = stackIn_1258_0;
                stackIn_1217_1 = QuickChatPhraseLoader.field_b[var5];
                if (stackIn_1217_0 != stackIn_1217_1) {
                  stackIn_1220_0 = QuickChatPhraseLoader.field_b[var5];
                  ((ProjectileAndImpactEffect) (Object) stackIn_1220_0).offsetForCameraScroll(var3, var2_int, param0);
                }
                var5++;
              }
            }
            if (GameTickState.level >= 10 &&
              PendingClientRecord.field_k <= 0 &&
              DualLinkDequeIterator.field_i) {
              StripedProgressWidget.field_A = StripedProgressWidget.field_A - 1;
              if (StripedProgressWidget.field_A <= 0) {
                DisplayMode.entities[0] = null;
                this.finishCurrentRun((byte) 97);
              }
            }
            if (50 == GameTickState.level &&
              StripedProgressWidget.field_A > 0) {
              StripedProgressWidget.field_A = StripedProgressWidget.field_A - 1;
              if (StripedProgressWidget.field_A <= 0) {
                DisplayMode.entities[0] = null;
                this.finishCurrentRun((byte) 121);
              }
            }
            if (GameTickState.level >= var4 && (!(GameTickState.level >= 10) ||
              !(PendingClientRecord.field_k <= 0)) && IsaacRandom.field_j == null) {
              this.advanceWave(3);
            }
            stackIn_1258_0 = null;
            break;
          }
          boolean decompiledFrameRemainder0 = true;
          if (stackIn_1258_0 == IsaacRandom.field_j ||
            DualLinkDequeIterator.field_i) {
            if (!DualLinkDequeIterator.field_i) {
              if (MeshFaceMaterial.field_c <= 1 &&
                StartupUiState.field_a) {
                return;
              }
              IsaacRandom.field_j = new LevelScreen(this);
              if (!StartupUiState.field_a) {
                ProxyAuthenticationRequiredException.field_c = 4;
                IsaacRandom.field_j.field_l = 8;
              }
              StartupUiState.field_a = false;
              decompiledFrameRemainder0 = (var15 == 0);
            }
            if (decompiledFrameRemainder0) {
              return;
            }
          }
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!PcmResampler.pollKeyboardEvent(79)))) {
            stackIn_1305_0 = null;
            stackIn_1305_1 = IsaacRandom.field_j;
            if (var15 == 0) {
              if (stackIn_1305_0 != stackIn_1305_1 &&
                SectorCacheStore.field_f == 13 && (ProxyAuthenticationRequiredException.field_c == 2 ||
                ProxyAuthenticationRequiredException.field_c == 1 ||
                ProxyAuthenticationRequiredException.field_c == 3)) {
                StartupLogoMesh.field_L = 256;
                ProxyAuthenticationRequiredException.field_c = 0;
                continue;
              }
              if (IsaacRandom.field_j == null) {
                continue;
              }
              IsaacRandom.field_j.handleMenuKeyboardInput(8);
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_1305_0 = null;
            stackIn_1305_1 = IsaacRandom.field_j;
          }
          if (stackIn_1305_0 != stackIn_1305_1) {
            if (ProxyAuthenticationRequiredException.field_c == 1 &&
              this.field_Q >= 612 &&
              628 > this.field_Q &&
              this.field_O >= 176 &&
              this.field_O < 192 &&
              ClientInputTiming.field_c == 1) {
              StartupLogoMesh.field_L = 256;
              ProxyAuthenticationRequiredException.field_c = 0;
            }
            if (ProxyAuthenticationRequiredException.field_c == 2) {
              if (this.field_Q >= 496 &&
                512 > this.field_Q &&
                208 <= this.field_O &&
                this.field_O < 224 &&
                ClientInputTiming.field_c == 1) {
                ProxyAuthenticationRequiredException.field_c = 0;
                ClientInputTiming.field_d = null;
                StartupLogoMesh.field_L = 256;
              }
              if (this.field_Q >= 248 &&
                this.field_Q <= 264 &&
                460 <= this.field_O &&
                this.field_O <= 484 &&
                1 == ClientInputTiming.field_c) {
                fieldTemp$18 = WidgetStyleProperties.field_X - 1;
                WidgetStyleProperties.field_X = WidgetStyleProperties.field_X - 1;
                if (fieldTemp$18 < 0) {
                  WidgetStyleProperties.field_X = WidgetStyleProperties.field_X + 3;
                }
              }
              if (this.field_Q >= 376 &&
                this.field_Q <= 392 &&
                460 <= this.field_O &&
                this.field_O <= 484 &&
                ClientInputTiming.field_c == 1) {
                fieldTemp$19 = WidgetStyleProperties.field_X + 1;
                WidgetStyleProperties.field_X = WidgetStyleProperties.field_X + 1;
                if (fieldTemp$19 >= 3) {
                  WidgetStyleProperties.field_X = WidgetStyleProperties.field_X - 3;
                }
              }
            }
            if (3 == ProxyAuthenticationRequiredException.field_c &&
              this.field_Q >= 496 &&
              this.field_Q < 512 &&
              208 <= this.field_O &&
              this.field_O < 224 &&
              ClientInputTiming.field_c == 1) {
              ProxyAuthenticationRequiredException.field_c = 0;
              StartupLogoMesh.field_L = 256;
              if (ReflectionCheckQueue.field_d) {
                ProxyAuthenticationRequiredException.field_c = 2;
                ReflectionCheckQueue.field_d = false;
              }
            }
            IsaacRandom.field_j.updateMenuPointerSelection(true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref2), "stellarshard.CB(" + param0 + ')');
        }
    }

    final static String getDiscardResultsSuffix(boolean param0, boolean param1, int param2, boolean param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String stackIn_13_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 0;
          if (param1) {
            var4_int += 4;
          }
          if (param2 != 6) {
            field_T = 20;
          }
          if (param0) {
            var4_int += 2;
          }
          if (param3) {
            var4_int++;
          }
          stackIn_13_0 = ImageProducerRasterBuffer.field_h[var4_int];
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var4), "stellarshard.EB(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void disposeClient(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != DualLinkDequeIterator.field_e) {
            CheckboxWidget.detachCanvasInputListeners(-26621, DualLinkDequeIterator.field_e);
            DualLinkDequeIterator.field_e.exitFullscreen(DebouncedFieldValidator.field_d, -101);
            DualLinkDequeIterator.field_e = null;
            MenuSelectionState.field_j.requestFocus();
          }
          if (null != GameApplet.field_h) {
            GameApplet.field_h.dispose();
          }
          if (param0 <= 47) {
            return;
          }
          if (null != PacketBuffer.field_m) {
            PacketBuffer.field_m.dispose();
          }
          ClientShutdown.shutdownGameConnectionAndInput(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.FA(" + param0 + ')');
        }
    }

    final void clearClientResources(byte param0) {
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var3 = field_B;
        try {
          stellarshard.clearGameResourceReferences(50);
          StartupUiState.clearStartupUiSupportReferences(-78);
          KeyHandler.clearStaticReferences(-1);
          GameSocketState.resetStaticState(30063);
          ClientProtocolSupport.resetStaticState((byte) -84);
          NetworkGameClient.clearStaticReferences(-12);
          ClientException.clearStaticReferences((byte) -107);
          GameApplet.clearAppletStaticReferences(-53);
          MouseHandler.clearStaticReferences((byte) -20);
          MouseWheelInput.clearStaticReferences(31147);
          SoftwareRasterizer.clearStaticReferences();
          ResourceArchive.releaseStaticDeque(30300);
          ClientShutdown.resetStaticState(param0 ^ 6079);
          FixedPointMath.clearStaticReferences((byte) -93);
          PacketBuffer.clearStaticReferences((byte) -14);
          ClientClock.clearStaticReferences(38858);
          MembershipOfferArtwork.clearStaticReferences((byte) -84);
          AchievementRecorder.clearStaticReferences(121);
          ArchiveGroupLoadingStatus.resetStaticState(true);
          AccountCreationActions.clearAccountCreationSupportReferences((byte) 104);
          LocalizedTextAndPacketSupport.clearStaticReferences(false);
          GameFontResources.clearStaticReferences((byte) -69);
          KeyCodeMap.clearStaticReferences((byte) -41);
          ChatMessage.clearChatSupportReferences(param0 ^ 49);
          Base37DisplayNameDecoder.clearStaticReferences(0);
          NineSliceRenderer.clearStaticReferences(param0 + 30);
          KeyboardMappingSupport.clearKeyboardMappingReferences(false);
          AccountDialogState.clearStaticReferences(false);
          FrameTimer.clearStaticReferences(-1);
          RasterBuffer.clearRasterBufferSupportReference((byte) 82);
          ArchiveLoadingProgress.clearStaticReferences((byte) 59);
          FullscreenFocusCanvas.clearStaticReferences((byte) 88);
          ViewportSizingController.clearStaticReferences(0);
          ProjectileAndImpactEffect.clearStaticReferences(-118);
          IndexedSpriteSheetDecoder.clearStaticReferences(false);
          IntrusiveDeque.clearStaticReferences(true);
          MusicTrackDefinition.clearTrackSupportReferences(param0 + 19045);
          TrackerModulePlayer.clearStaticReferences();
          AudioMixer.clearStaticReferences();
          EmailDomainLabelValidator.resetStaticState((byte) 126);
          IntrusiveNode.resetStaticState((byte) -127);
          ArchiveNetworkClient.clearMembershipAndRequestSupportReferences(-2918);
          DiskCacheWorker.clearStaticReferences(true);
          ArchiveSourceManager.resetStaticState((byte) 48);
          BufferedSocket.clearStaticReferences((byte) 89);
          AchievementNotification.clearAchievementSupportReferences(-15917);
          CipheredBitPacketBuffer.clearStaticReferences(param0 + 244);
          SessionInputState.clearSessionInputReferences((byte) 96);
          TriangleRasterizer.clearStaticReferences();
          SpriteState.resetStaticState(-28692);
          DualLinkNode.clearStaticReferences((byte) -31);
          MouseHandlerCleanup.clearStaticReferences(-14755);
          PcmOutputWorker.clearStaticReferences(-15967);
          AppletPageLauncher.clearStaticReferences(-118);
          BitmapFont.clearStaticReferences();
          RankingRowSorter.clearStaticReferences(4);
          IndexedSpriteSheetLoader.resetStaticState(2);
          MenuSelectionState.clearStaticReferences(54);
          HighscoreResponseHandler.clearStaticReferences((byte) 5);
          StartupFrameResources.clearStaticReferences((byte) 98);
          LoginCredentialsFactory.resetStaticState((byte) 45);
          ModalDialogHost.clearStaticReferences((byte) 77);
          AccountCreationResultPanel.clearStaticReferences(true);
          StandardContentDialog.clearDeclaredStaticReferences(7694);
          ProgressMessageDialog.clearDialogByteCache(-121);
          AccountRegistrationPanel.clearLoginFormOrReopenDefault(120);
          GuestPlayConfirmationForm.clearStaticReferences((byte) 9);
          LoginPanel.clearStaticReferences(param0 ^ -16);
          DisplayNameSelectionPanel.clearStaticReferences(120);
          LoginIdentifier.clearStaticReferences(param0 ^ 36);
          WidgetThemeAndTooltipStyle.clearStaticReferences(param0 ^ -21153);
          AccountTextCharacterCheck.clearStaticReferences(param0 ^ 69);
          ArchiveIndex.clearStaticReferences((byte) -16);
          GzipDecompressor.clearStaticReferences(-127);
          ArchiveProvider.clearStaticReferences(param0 + 227);
          PcmResampler.clearStaticReferences(param0 - 15392);
          SynthesizerVoice.clearStaticReferences();
          VorbisSample.clearStaticReferences();
          VorbisFloor.clearStaticReferences();
          SoundCache.resetStaticState(param0 + 129);
          IndexedSpriteLoader.clearStaticReferences((byte) 86);
          ResourceDataSupport.clearStaticReferences(param0 + 22);
          FaceNormal.clearStaticReferences(0);
          VertexNormal.clearStaticReferences((byte) 52);
          IndexedSpriteState.clearEntityAndLoginReferences(1);
          MembershipOfferBackdrop.clearStaticReferences(-9746);
          ClientRecordNode.clearStaticReferences(0);
          MembershipOfferUi.clearStaticReferences((byte) -86);
          MembershipPriceOverlay.clearStaticReferences(-126);
          MenuRowController.clearStaticReferences(0);
          AccountFlowDefaults.clearStaticReferences((byte) -30);
          if (param0 != -128) {
            this.enterFullscreen((byte) 47);
          }
          StarfieldTiles.clearStaticReferences(119);
          GamePacketState.clearStaticReferences((byte) -99);
          FullscreenFrameFactory.clearStaticReferences(0);
          LoginCredentialKind.clearStaticReferences((byte) -50);
          LoginCredentials.clearStaticReferences(true);
          DisplayMode.clearGameEntitySupportReferences(-3323);
          ClippedTriangleRenderer.clearStaticReferences();
          ChatHistory.clearStaticReferences(94);
          MembershipScreenshotPreview.clearStaticReferences(true);
          SocketArchiveNetworkClient.clearStaticReferences((byte) 92);
          SecondaryNodeQueue.clearStaticReferences(param0 + 128);
          NetworkArchiveRequest.clearStaticReferences(param0 ^ -15);
          DiskArchiveRequest.clearStaticReferences(param0 + 186);
          CachedArchiveSource.clearStaticReferences(true);
          BoundedRandomAccessFile.clearRankingAndRenderReferences((byte) 37);
          MeshDepthBuckets.clearDepthBucketSupportReferences(param0 + 26);
          ArchiveRequest.clearOverlayAndMeshScratchReferences(param0 + 16512);
          IsaacRandom.clearStaticReferences(124);
          AppletUrlContext.clearStaticReferences((byte) 0);
          AccountUiStep.clearStaticReferences(4);
          DefaultTextWidgetRenderer.clearStaticReferences(param0 + 1392322593);
          MeshFaceMaterial.clearMaterialSupportReferences(-1);
          StartupLogoMesh.clearLogoMeshSupportReferences((byte) -11);
          RepeatedCharacterCheck.clearStaticReferences(43);
          SessionDisplaySettings.clearStaticReferences(false);
          CookieMonthNames.clearStaticReferences((byte) -60);
          RankingRequestState.clearStaticReferences(-89);
          AppletStartupMarker.clearStaticReferences((byte) 77);
          WidgetStyleProperties.clearDeclaredStaticReferences(-16412);
          DualLinkHashTable.clearStaticReferences((byte) 105);
          DelegatingCanvas.clearStaticReferences((byte) -92);
          TooltipState.clearStaticReferences(186);
          IntHashTable.clearIntHashTableSupportReferences((byte) 104);
          ByteStorage.clearResourceSupportReferences(64);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.clearStaticReferences(true);
          PendingReflectionCheck.clearStaticReferences((byte) 122);
          ProxySocketConnectorFactory.clearStaticReferences((byte) 78);
          CheckboxRenderer.clearStaticReferences(false);
          StatefulSpriteWidgetRenderer.clearDeclaredStaticReferences(-64);
          DialRenderer.clearStaticReferences(25434);
          SliderRenderer.clearStaticReferences(11324);
          TextLayout.clearDeclaredStaticReferences((byte) 112);
          UiWidget.clearWidgetSpriteReference(true);
          InteractiveWidget.clearDeclaredStaticReferences(-8278);
          SingleChildWidgetContainer.clearStaticReferences(32);
          ModalDialog.clearStaticReferences((byte) -29);
          WidgetContainer.clearContainerSupportReferences((byte) 109);
          IntrusiveDequeCursor.clearStaticReferences(param0 ^ -72);
          MembershipPreviewState.clearMembershipPreviewReferences((byte) 84);
          ReflectionCheckQueue.clearStaticReferences(0);
          MenuAndResultText.clearStaticReferences((byte) -56);
          QuickChatPhrase.clearDeclaredStaticReferences((byte) 11);
          FlightControlTextAndShipSprites.clearStaticReferences(-118);
          QuickChatPhraseLoader.clearStaticReferences((byte) 31);
          WeightedObjectCache.clearWeightedCacheReferences(0);
          RadixParsingSupport.clearStaticReferences(17913);
          HuffmanTextDecoder.clearHuffmanSupportReferences(-26269);
          LoginInterfaceSupport.clearStaticReferences(param0 ^ -126);
          FrameTimingHistory.resetStaticState((byte) 125);
          SocketConnector.clearStaticReferences((byte) 64);
          NanoFrameTimer.clearFrameTimerSupportReferences(23805);
          ImageProducerRasterBuffer.clearStaticReferences(2188);
          SoftwareModelMesh.clearStaticReferences();
          ClientInputTiming.clearStaticReferences((byte) 125);
          WhirlpoolHasher.clearStaticReferences((byte) 116);
          ValidatedTextField.clearStaticReferences(0);
          EditableTextField.clearInboundPacketBuffer(122);
          ContentTransitionDialog.clearStaticReferences(115);
          StripedProgressWidget.clearStaticReferences(true);
          NameSuggestionsPanel.clearStaticReferences(160);
          RichTextWidget.clearStaticReferences(true);
          ValidationStatusIcon.clearStaticReferences((byte) 25);
          ValidationStatusWidget.clearStaticReferences((byte) 122);
          CheckboxWidget.clearStaticReferences(-94);
          TextFieldValidator.clearStaticReferences(67);
          ClientFrameRateSupport.clearStaticReferences((byte) 101);
          RegistrationAgreementPane.clearStaticReferences((byte) 23);
          RadialSelectorWidget.clearStaticReferences(param0 ^ -128);
          SliderWidget.clearStaticReferences((byte) 105);
          SoundFilter.clearStaticReferences();
          GameConnectionSetup.clearStaticReferences(-29297);
          RichTextLayout.clearStaticReferences((byte) 117);
          DirectByteStorage.clearBottomFrameSprites(-17002);
          GrowableIntArray.resetStaticState(true);
          DraggableWidgetContainer.clearDeclaredStaticReferences(80);
          DropTargetWidgetContainer.clearStaticReferences((byte) -120);
          QuickChatParameterType.clearStaticReferences((byte) 89);
          IterableNodeHashTable.resetStaticState(-1);
          DualLinkDeque.clearStaticReferences((byte) -117);
          ObjectCacheEntry.clearDeclaredStaticReferences((byte) -66);
          StrongObjectCacheEntry.clearStaticReferences(param0 + 13566);
          ProxySocketConnector.clearDeclaredStaticReferences((byte) 55);
          AccountDialogInput.clearStaticReferences((byte) -17);
          NodeHashTableIterator.clearStaticReferences((byte) 3);
          DualLinkDequeIterator.clearNameAndMenuSupportReferences(false);
          PendingRankingRequest.clearStaticReferences(540);
          SpriteButtonRenderer.resetStaticState(true);
          TextLinkRenderer.clearLinkRendererSupportReferences(512);
          TextFieldRenderer.clearDeclaredStaticReferences(-7392);
          PasswordFieldRenderer.resetStaticState(param0 ^ 5634);
          IconCheckboxRenderer.clearStaticReferences((byte) 63);
          AlphaWidgetContainer.clearDeclaredStaticReferences(-80);
          PendingRankingTableRequest.clearStaticReferences(false);
          PendingHighscoreSubmission.clearHighscoreSubmissionReferences(65535);
          HighscorePlayerInfo.clearStaticReferences((byte) 43);
          PrimaryContactEntry.releaseDeclaredStaticReferences(-30900);
          PendingRankingListRequest.clearStaticReferences(true);
          ArchiveLoadStep.clearStaticReferences(-1);
          PendingProgressReply.clearStaticReferences((byte) -82);
          PendingProgressSubmission.clearProgressSubmissionReferences((byte) -106);
          PendingProgressQuery.clearStaticReferences(54);
          AchievementUnlockRequest.clearStaticReferences(param0 ^ -24024);
          AccountRequestState.releaseStatics(-8749);
          AccountServiceResult.resetStaticState((byte) -102);
          AccountNameValidationResult.clearStaticReferences(-127);
          LoginHandshakeStage.clearStaticReferences(-116);
          DelayedInboundPacket.clearPacketSupportReferences(false);
          DialogMessagePane.clearStaticReferences(false);
          LoginMethodPreference.clearStaticReferences((byte) -120);
          Base37LoginCredentials.clearStaticReferences(245);
          EmailLoginCredentials.clearEmailCredentialSupportReferences(-27159);
          SavedRasterState.clearStaticReferences((byte) 6);
          PendingClientRecord.clearStaticReferences((byte) -64);
          PendingByteArrayRequest.clearByteArrayRequestSupportReferences(param0 ^ 63);
          TextLineMetrics.clearStaticReferences(0);
          AccountNameAvailabilityValidator.clearStaticReferences(false);
          PasswordValidator.clearDeclaredStaticReferences(3988);
          EmailFormatValidator.clearRetryLabelReference(21403);
          ConfirmedEmailAvailabilityValidator.clearStaticReferences(false);
          AgeValidator.clearStaticReferences((byte) -61);
          MatchingFieldValidator.clearHighscoreSupportReferences((byte) 117);
          AccountPasswordRules.clearPasswordSupportReferences((byte) -83);
          TextHotspotBounds.clearStaticReferences((byte) -121);
          OverlayUiTheme.clearStaticReferences(param0 - 26686);
          DebouncedFieldValidator.clearMessageAndPlatformReferences((byte) 37);
          AccountValidationStatus.clearStaticReferences(param0 ^ 61);
          this.field_G = null;
          this.field_H = null;
          this.field_S = null;
          this.field_C = null;
          this.field_N = null;
          this.field_P = null;
          this.field_F = null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.IA(" + param0 + ')');
        }
        if (var3 != 0) {
          var4 = GameApplet.field_m;
          var4++;
          GameApplet.field_m = var4;
        }
    }

    private final void loadPendingGameResources(boolean param0, byte param1) {
        int stackIn_177_0 = 0;
        int stackIn_177_1 = 0;
        int stackIn_202_0 = 0;
        int stackIn_226_0 = 0;
        int stackIn_236_0 = 0;
        int stackIn_261_0 = 0;
        int stackIn_261_1 = 0;
        int stackIn_275_0 = 0;
        RuntimeException decompiledCaughtException = null;
        Object var3 = null;
        Sprite[] var4 = null;
        int var4_int = 0;
        IndexedSprite[] var4_array = null;
        Sprite var4_ref = null;
        SoundCache var4_ref2 = null;
        int var5 = 0;
        int[] var5_ref_int__ = null;
        int var6_int = 0;
        Object var6 = null;
        MeshData var7 = null;
        Sprite var7_ref = null;
        int var8_int = 0;
        int[] var8 = null;
        int var9 = 0;
        PerspectiveModel var10_ref_bj = null;
        int var10 = 0;
        int var11 = 0;
        int stackIn_261_0Lifetime1;
        int stackIn_261_1Lifetime1;
        int var4_intLifetime1;
        int var6_intLifetime1;
        int var4_intLifetime1Lifetime1;
        var11 = field_B;
        try {
          TooltipUpdater.checkCleanupGuard((byte) -70);
          if (param0) {
            GameConnectionSetup.processStartupAccountDialogInput(116, SessionDisplaySettings.field_b);
          }
          if (StarfieldTiles.field_b != null) {
            if (QuickChatPhraseLoader.field_a.ensureIndexLoaded((byte) -36) &&
              QuickChatPhraseLoader.field_a.tryLoadAllGroups((byte) -111)) {
              if (StarfieldTiles.field_b.ensureIndexLoaded((byte) -36) &&
                StarfieldTiles.field_b.tryLoadAllGroups((byte) -111)) {
                if (PacketBuffer.field_n.ensureIndexLoaded((byte) -36) &&
                  PacketBuffer.field_n.tryLoadAllGroups((byte) -111)) {
                  if (LoginMethodPreference.field_a.ensureIndexLoaded((byte) -36) &&
                    LoginMethodPreference.field_a.tryLoadAllGroups((byte) -111)) {
                    if (IndexedSpriteLoader.field_a.ensureIndexLoaded((byte) -36) &&
                      IndexedSpriteLoader.field_a.tryLoadGroupByName("basic", (byte) -109)) {
                      if (MouseHandler.field_d.ensureIndexLoaded((byte) -36) &&
                        MouseHandler.field_d.tryLoadAllGroups((byte) -111)) {
                        if (AchievementNotification.field_m.ensureIndexLoaded((byte) -36) &&
                          AchievementNotification.field_m.tryLoadAllGroups((byte) -111)) {
                          AccountPasswordRules.setStartupProgress((byte) -72, 70.0f, MembershipOfferBackdrop.field_b);
                          if (!param0) {
                            return;
                          }
                          DelegatingCanvas.refreshLoginAndProgressDialogs((byte) 109);
                          this.renderClientFrame(-20880);
                          var3 = new PcmResampler(22050, AudioMixer.field_m);
                          if (!SessionInputState.isSessionFlagSet(-12663, 0)) {
                            DualLinkHashTable.field_e = new PcmSample[41];
                            if (var11 != 0) {
                              DualLinkHashTable.field_e = new PcmSample[61];
                            }
                          } else {
                            DualLinkHashTable.field_e = new PcmSample[61];
                          }
                          DualLinkHashTable.field_e[0] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "afterburner").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[1] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "bounce-gun").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[2] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "collision_asteroid").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[3] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "collision_ice").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[4] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "collision_iron").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[5] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "combined-homer_loop_1000ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[6] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "combined-shooter_loop_1000ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[7] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "dual-laser_loop_100ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[8] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "enemy_shoot").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[9] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_asteroid_large").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[10] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_asteroid_medium").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[11] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_asteroid_small").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[12] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_enemy").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[13] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_ice_large").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[14] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_ice_medium").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[15] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_ice_small").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[16] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_iron_large").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[17] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_iron_medium").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[18] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_iron_small").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[19] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "explosion_player").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[20] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "flame-cannon_loop_300-500ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[21] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "heavy-cannon").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[22] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "hex-cannon_70ms_loop").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[23] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "homing_loop_200ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[24] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "laser_70ms_loop").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[25] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "mega-laser_loop_500ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[26] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "mine_loop_200ms").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[27] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "narrowgun").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[28] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "nuke_explosion").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[29] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "powerup_invulnerability").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[30] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "powerup_phase_shield").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[31] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "powerup_shield").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[32] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "powerup_weapon").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[33] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "quad-cannon").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[34] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "super-cannon").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[35] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "thruster").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[36] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "title_explosion").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[37] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "title_shinesound").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[38] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "trigun").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[39] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "wavegun").toPcmSample().resample((PcmResampler) (var3));
                          DualLinkHashTable.field_e[40] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "hit").toPcmSample().resample((PcmResampler) (var3));
                          if (SessionInputState.isSessionFlagSet(-12663, 0)) {
                            DualLinkHashTable.field_e[41] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "collect_ghost").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[42] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "eerie_creak1").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[43] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "eerie_creak2").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[44] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "eerie_creak3").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[45] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "eerie_creak4").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[46] = VorbisSample.loadByName(StarfieldTiles.field_b, "", "heartbeat").decodeAllToPcm().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[47] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "howling1").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[48] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "howling2").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[49] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "howling3").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[50] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "howling4").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[51] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "static2").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[52] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "static3").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[53] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "static4").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[54] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "trans1").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[55] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "trans2").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[56] = SynthesizedSoundEffect.loadByName(QuickChatPhraseLoader.field_a, "", "trans3").toPcmSample().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[57] = VorbisSample.loadByName(StarfieldTiles.field_b, "", "cyber_laugh1").decodeAllToPcm().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[58] = VorbisSample.loadByName(StarfieldTiles.field_b, "", "cyber_laugh2").decodeAllToPcm().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[59] = VorbisSample.loadByName(StarfieldTiles.field_b, "", "cyber_laugh4").decodeAllToPcm().resample((PcmResampler) (var3));
                            DualLinkHashTable.field_e[60] = VorbisSample.loadByName(StarfieldTiles.field_b, "", "cyber_laugh5_rev").decodeAllToPcm().resample((PcmResampler) (var3));
                          }
                          var4_ref2 = new SoundCache(QuickChatPhraseLoader.field_a, StarfieldTiles.field_b);
                          QuickChatPhraseLoader.field_a = null;
                          StarfieldTiles.field_b = null;
                          if (SessionInputState.isSessionFlagSet(-12663, 0)) {
                            FullscreenFrameFactory.field_a = LevelScreen.loadTrackerModuleByName(576, var4_ref2, "music/Stellar_Shard_Halloween", PacketBuffer.field_n, "");
                            if (var11 != 0) {
                              FullscreenFrameFactory.field_a = LevelScreen.loadTrackerModuleByName(576, var4_ref2, "music/Stellar_Shard_ingame", PacketBuffer.field_n, "");
                            }
                          } else {
                            FullscreenFrameFactory.field_a = LevelScreen.loadTrackerModuleByName(576, var4_ref2, "music/Stellar_Shard_ingame", PacketBuffer.field_n, "");
                          }
                          PacketBuffer.field_n = null;
                          RichTextWidget.resetFrameTimingHistory(-33);
                          return;
                        }
                        AccountPasswordRules.setStartupProgress((byte) -115, 60.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("", PendingProgressReply.field_o, AchievementNotification.field_m, (byte) 51, DisplayNameSelectionPanel.field_B));
                        return;
                      }
                      AccountPasswordRules.setStartupProgress((byte) -105, 50.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("", IndexedSpriteSheetDecoder.field_c, MouseHandler.field_d, (byte) 51, PendingByteArrayRequest.field_l));
                      return;
                    }
                    AccountPasswordRules.setStartupProgress((byte) -96, 40.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("basic", AccountTextCharacterCheck.field_e, IndexedSpriteLoader.field_a, (byte) 51, LoginIdentifier.field_e));
                    return;
                  }
                  AccountPasswordRules.setStartupProgress((byte) -89, 30.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("", AccountTextCharacterCheck.field_e, LoginMethodPreference.field_a, (byte) 51, LoginIdentifier.field_e));
                  return;
                }
                AccountPasswordRules.setStartupProgress((byte) -63, 20.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("", PcmResampler.field_f, PacketBuffer.field_n, (byte) 51, MenuSelectionState.field_e));
                return;
              }
              AccountPasswordRules.setStartupProgress((byte) -90, 10.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("", PcmResampler.field_f, StarfieldTiles.field_b, (byte) 51, MenuSelectionState.field_e));
              return;
            }
            AccountPasswordRules.setStartupProgress((byte) -71, 8.0f, ArchiveGroupLoadingStatus.formatArchiveGroupLoadingProgress("", SavedRasterState.field_o, QuickChatPhraseLoader.field_a, (byte) 51, WidgetThemeAndTooltipStyle.field_k));
            return;
          }
          if (LoginMethodPreference.field_a == null) {
            AccountPasswordRules.setStartupProgress((byte) -60, 100.0f, MembershipOfferBackdrop.field_b);
            this.renderClientFrame(-20880);
            PendingProgressSubmission.field_k = 16777215;
            NameSuggestionsPanel.field_G = 10742263;
            if (param1 >= -60) {
              this.getAverageTextureColor(70, -17);
            }
            DialogMessagePane.field_L = MouseWheelInput.field_c;
            AccountTextCharacterCheck.field_b = 5883647;
            ClientFrameRateSupport.setTargetFrameRate(50, 11236);
            ConfirmedEmailAvailabilityValidator.configureMembershipSlideshowTiming(50, (byte) 63);
            MouseWheelInput.field_c = new TrackerModulePlayer(FullscreenFrameFactory.field_a);
            if (DialogMessagePane.field_L != null) {
              ChatMessage.field_o.removeOwnedListener(DialogMessagePane.field_L);
              DialogMessagePane.field_L.resetWhileDetached();
              ChatMessage.field_o.addListener(DialogMessagePane.field_L);
            }
            DialogMessagePane.field_L = MouseWheelInput.field_c;
            ChatMessage.field_o.addListener(DialogMessagePane.field_L);
            DialogMessagePane.field_L.setMasterVolume(IterableNodeHashTable.field_c / 2);
            if (!DualLinkNode.isStandaloneMode(-1)) {
              MouseHandler.field_g = StartupAndAchievementQueries.queueAchievementQuery(-5094, 4);
              MeshFaceMaterial.queueSingleValueProgressQuery(-124);
            }
            EmailLoginCredentials.field_f = true;
            RichTextWidget.resetFrameTimingHistory(-33);
            return;
          }
          if (null == FlightControlTextAndShipSprites.field_d[0]) {
            AccountPasswordRules.setStartupProgress((byte) -127, 75.0f, MatchingFieldValidator.field_k);
            this.renderClientFrame(-20880);
            MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "space", "", (byte) 42);
            MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "nebula", "", (byte) 73);
            MeshFaceMaterial.field_e = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 83, LoginMethodPreference.field_a, "achievements_lrg");
            StandardContentDialog.field_hb = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) -88, LoginMethodPreference.field_a, "explosion");
            PendingRankingTableRequest.field_l = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 107, LoginMethodPreference.field_a, "titlepics");
            HighscorePlayerInfo.field_g = MenuSelectionState.loadNamedRgbSprite(IndexedSpriteLoader.field_a, "unachieved", "basic", (byte) 106);
            FrameTimingHistory.field_a = MenuSelectionState.loadNamedRgbSprite(IndexedSpriteLoader.field_a, "locked", "basic", (byte) 60);
            PendingProgressQuery.field_n = MenuSelectionState.loadNamedRgbSprite(IndexedSpriteLoader.field_a, "orbcoin", "basic", (byte) 111);
            var4 = new Sprite[16];
            var4 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 85, LoginMethodPreference.field_a, "powerups");
            var5 = 0;
            do {
              if (16 <= var5) {
                var5 = 0;
                break;
              }
              var3 = new Sprite(96, 96);
              ((Sprite) (var3)).bindAsRenderTarget();
              var4[var5].drawRotated(48, 48, 0, 4096);
              TooltipState.field_g[var5] = (Sprite) (var3);
              var5++;
            } while (var11 == 0);
            while (64 > var5) {
              FlightControlTextAndShipSprites.field_d[var5] = new Sprite(96, 96);
              var5++;
              if (var11 != 0) {
                return;
              }
            }
            RichTextLayout.field_h.setAsRasterTarget((byte) -107);
            OverlayUiTheme.field_c = 0;
            RichTextWidget.resetFrameTimingHistory(-33);
            return;
          }
          if (OverlayUiTheme.field_c < 16) {
            AccountPasswordRules.setStartupProgress((byte) -47, (float)(80 + OverlayUiTheme.field_c), MatchingFieldValidator.field_k);
            this.renderClientFrame(-20880);
            var3 = null;
            var4_int = 0;
            if (0 == OverlayUiTheme.field_c) {
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_craters_2");
              var4_int = 0;
            }
            var5 = 1500;
            if (1 == OverlayUiTheme.field_c) {
              var4_int = 1;
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_craters_3");
            }
            if (2 == OverlayUiTheme.field_c) {
              var4_int = 0;
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_iron_2");
            }
            if (3 == OverlayUiTheme.field_c) {
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_iron_3");
              var4_int = 1;
            }
            if (OverlayUiTheme.field_c == 4) {
              var4_int = 0;
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_ice_2");
            }
            if (5 == OverlayUiTheme.field_c) {
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_ice_3");
              var4_int = 1;
            }
            if (OverlayUiTheme.field_c == 6) {
              var4_int = 1;
              var5 = 2000;
              var3 = MeshData.load(AchievementNotification.field_m, "", "shooter_hub");
            }
            if (OverlayUiTheme.field_c == 7) {
              var5 = 2000;
              var3 = MeshData.load(AchievementNotification.field_m, "", "homer_hub");
              var4_int = 1;
            }
            if (OverlayUiTheme.field_c == 8) {
              var5 = 2500;
              var4_int = 2;
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_craters_1");
            }
            if (OverlayUiTheme.field_c == 9) {
              var4_int = 2;
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_iron_1");
              var5 = 2500;
            }
            if (OverlayUiTheme.field_c == 10) {
              var5 = 2500;
              var3 = MeshData.load(AchievementNotification.field_m, "", "asteroid_ice_1");
              var4_int = 2;
            }
            if (OverlayUiTheme.field_c == 11) {
              var3 = MeshData.load(AchievementNotification.field_m, "", "player");
              var4_int = 3;
              MeshDepthBuckets.field_b = (MeshData) (var3);
            }
            if (12 == OverlayUiTheme.field_c) {
              var3 = MeshData.load(AchievementNotification.field_m, "", "shooter");
              var4_int = 4;
              var5 = 2000;
            }
            if (13 == OverlayUiTheme.field_c) {
              var5 = 2000;
              var3 = MeshData.load(AchievementNotification.field_m, "", "homer");
              var4_int = 2;
            }
            if (OverlayUiTheme.field_c == 14) {
              var5 = 2500;
              var3 = MeshData.load(AchievementNotification.field_m, "", "gravity_well");
              var4_int = 4;
            }
            if (OverlayUiTheme.field_c == 15) {
              var5 = 2500;
              var3 = MeshData.load(AchievementNotification.field_m, "", "spinner");
              var4_int = 4;
            }
            var6_int = 0;
            boolean decompiledNaturalLoopExit2 = false;
            while (!(decompiledNaturalLoopExit2 = (var6_int >= 128))) {
              var7 = new MeshData((MeshData) (var3), false, false, false, false);
              var8_int = (int)(65536.0 * Math.cos(3.141592653589793 * (double)var6_int / 64.0));
              var9 = (int)(65536.0 * Math.sin((double)var6_int * 3.141592653589793 / 64.0));
              stackIn_177_0 = -4;
              stackIn_177_1 = ~var4_int;
              if (var11 == 0) {
                if (stackIn_177_0 >= stackIn_177_1) {
                  var7.transformVertices(new int[]{0, 0, 0, -65536, 0, 0, 0, -65536, 0, 0, 0, 65536});
                  var7.transformVertices(new int[]{0, 0, 0, 65536, 0, 0, 0, 0, -65536, 0, 65536, 0});
                }
                var7.transformVertices(new int[]{0, 0, 0, var8_int, -var9, 0, var9, var8_int, 0, 0, 0, 65536});
                if (var4_int < 3) {
                  var7.transformVertices(new int[]{0, 0, 0, var8_int, 0, -var9, 0, 65536, 0, var9, 0, var8_int});
                  var7.transformVertices(new int[]{0, 0, 0, 65536, 0, 0, 0, var8_int, -var9, 0, var9, var8_int});
                }
                var10_ref_bj = var7.createModel(128, 341, 50, 50, -50);
                if (1 == var4_int) {
                  MouseWheelInput.field_d[OverlayUiTheme.field_c][var6_int] = new Sprite(96, 96);
                  MouseWheelInput.field_d[OverlayUiTheme.field_c][var6_int].bindAsRenderTarget();
                  SoftwareRasterizer.fillRectangle(0, 0, 96, 96, 0);
                  TriangleRasterizer.useRasterClip();
                  var10_ref_bj.drawPerspective(0, 0, 0, 0, 0, 0, var5, -1L);
                  MouseWheelInput.field_d[OverlayUiTheme.field_c][var6_int].trimTransparentBorders();
                }
                if (0 == var4_int) {
                  MouseWheelInput.field_d[OverlayUiTheme.field_c][var6_int] = new Sprite(96, 96);
                  MouseWheelInput.field_d[OverlayUiTheme.field_c][var6_int].bindAsRenderTarget();
                  SoftwareRasterizer.fillRectangle(0, 0, 96, 96, 0);
                  TriangleRasterizer.useRasterClip();
                  var10_ref_bj.drawPerspective(0, 0, 0, 0, 0, 0, var5, -1L);
                  MouseWheelInput.field_d[OverlayUiTheme.field_c][var6_int].trimTransparentBorders();
                }
                if (var4_int == 2 ||
                  var4_int == 4) {
                  AccountPasswordRules.field_a[OverlayUiTheme.field_c - 8][var6_int >> 2] = new Sprite(96, 96);
                  AccountPasswordRules.field_a[-8 + OverlayUiTheme.field_c][var6_int >> 2].bindAsRenderTarget();
                  SoftwareRasterizer.fillRectangle(0, 0, 96, 96, 0);
                  TriangleRasterizer.useRasterClip();
                  var10_ref_bj.drawPerspective(0, 0, 0, 0, 0, 0, var5, -1L);
                  AccountPasswordRules.field_a[-8 + OverlayUiTheme.field_c][var6_int >> 2].trimTransparentBorders();
                }
                if (var4_int == 3) {
                  FlightControlTextAndShipSprites.field_d[var6_int >> 1] = new Sprite(96, 96);
                  FlightControlTextAndShipSprites.field_d[var6_int >> 1].bindAsRenderTarget();
                  SoftwareRasterizer.fillRectangle(0, 0, 96, 96, 0);
                  TriangleRasterizer.useRasterClip();
                  var10_ref_bj.drawPerspective(0, 0, 0, 0, 0, 0, 2500, -1L);
                  FlightControlTextAndShipSprites.field_d[var6_int >> 1].trimTransparentBorders();
                }
                var6_int++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit2) {
              RichTextLayout.field_h.setAsRasterTarget((byte) -107);
              stackIn_177_0 = ~OverlayUiTheme.field_c;
              stackIn_177_1 = -16;
            }
            if (stackIn_177_0 == stackIn_177_1) {
              AchievementNotification.field_n = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 87, LoginMethodPreference.field_a, "bar");
              AchievementNotification.field_m = null;
            }
            OverlayUiTheme.field_c = OverlayUiTheme.field_c + 1;
            RichTextWidget.resetFrameTimingHistory(-33);
            return;
          }
          if (null == FaceNormal.field_f) {
            AccountPasswordRules.setStartupProgress((byte) -53, 98.0f, LoginCredentialKind.field_g);
            this.renderClientFrame(-20880);
            BufferedSocket.field_k = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 98, LoginMethodPreference.field_a, "slider");
            RadialSelectorWidget.field_P = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 124, LoginMethodPreference.field_a, "frame");
            RadialSelectorWidget.field_P[4] = null;
            CachedArchiveSource.field_s = MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "stel", "", (byte) 107);
            ValidatedTextField.field_R = MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "lar", "", (byte) 93);
            AppletStartupMarker.field_b = MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "central_iceblock", "", (byte) 81);
            AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) -32, LoginMethodPreference.field_a, "menu");
            MeshDepthBuckets.field_a = new Sprite[12];
            var3 = null;
            var4_intLifetime1 = 0;
            boolean decompiledNaturalLoopExit1 = false;
            while (!(decompiledNaturalLoopExit1 = (var4_intLifetime1 >= 12))) {
              stackIn_202_0 = var4_intLifetime1;
              if (var11 == 0) {
                if (stackIn_202_0 == 0) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 94, LoginMethodPreference.field_a, "anim_shatter");
                }
                if (3 == var4_intLifetime1) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 103, LoginMethodPreference.field_a, "anim_shatter2");
                }
                if (var4_intLifetime1 == 6) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) -72, LoginMethodPreference.field_a, "anim_shatter3");
                }
                if (var4_intLifetime1 == 9) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 119, LoginMethodPreference.field_a, "anim_shatter4");
                }
                MeshDepthBuckets.field_a[var4_intLifetime1 - 0] = (Sprite) (((Object[]) (var3))[0]);
                MeshDepthBuckets.field_a[var4_intLifetime1 + 1] = (Sprite) (((Object[]) (var3))[1]);
                MeshDepthBuckets.field_a[2 + var4_intLifetime1] = (Sprite) (((Object[]) (var3))[2]);
                MeshDepthBuckets.field_a[var4_intLifetime1 + 0].trimTransparentBorders();
                MeshDepthBuckets.field_a[1 + var4_intLifetime1].trimTransparentBorders();
                MeshDepthBuckets.field_a[2 + var4_intLifetime1].trimTransparentBorders();
                var4_intLifetime1 += 3;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit1) {
              DelayedInboundPacket.field_k = new Sprite[15];
              stackIn_202_0 = 0;
            }
            var4_intLifetime1Lifetime1 = stackIn_202_0;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (var4_intLifetime1Lifetime1 >= 15))) {
              stackIn_226_0 = var4_intLifetime1Lifetime1;
              if (var11 == 0) {
                if (stackIn_226_0 == 0) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 121, LoginMethodPreference.field_a, "anim_shine");
                }
                if (var4_intLifetime1Lifetime1 == 3) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 118, LoginMethodPreference.field_a, "anim_shine2");
                }
                if (6 == var4_intLifetime1Lifetime1) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 110, LoginMethodPreference.field_a, "anim_shine3");
                }
                if (9 == var4_intLifetime1Lifetime1) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 83, LoginMethodPreference.field_a, "anim_shine4");
                }
                if (var4_intLifetime1Lifetime1 == 12) {
                  var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) -25, LoginMethodPreference.field_a, "anim_shine5");
                }
                DelayedInboundPacket.field_k[var4_intLifetime1Lifetime1 + 0] = (Sprite) (((Object[]) (var3))[0]);
                DelayedInboundPacket.field_k[1 + var4_intLifetime1Lifetime1] = (Sprite) (((Object[]) (var3))[1]);
                DelayedInboundPacket.field_k[2 + var4_intLifetime1Lifetime1] = (Sprite) (((Object[]) (var3))[2]);
                DelayedInboundPacket.field_k[0 + var4_intLifetime1Lifetime1].trimTransparentBorders();
                DelayedInboundPacket.field_k[1 + var4_intLifetime1Lifetime1].trimTransparentBorders();
                DelayedInboundPacket.field_k[2 + var4_intLifetime1Lifetime1].trimTransparentBorders();
                var4_intLifetime1Lifetime1 += 3;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "title", "", (byte) 119);
              GameFontResources.field_a = EditableTextField.loadNamedCoverageBitmapFont("", "b12", LoginMethodPreference.field_a, -115, MouseHandler.field_d);
              stackIn_226_0 = 7;
            }
            var4_array = new IndexedSprite[stackIn_226_0];
            var5_ref_int__ = new int[7];
            var6_intLifetime1 = 0;
            while (var6_intLifetime1 < 7) {
              var5_ref_int__[var6_intLifetime1] = 12;
              var6_intLifetime1++;
              if (var11 != 0) {
                return;
              }
            }
            var4_array[0] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_up", LoginMethodPreference.field_a, (byte) -90, "");
            var4_array[1] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_space", LoginMethodPreference.field_a, (byte) -74, "");
            var4_array[2] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_ctrl", LoginMethodPreference.field_a, (byte) -123, "");
            var4_array[3] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_esc", LoginMethodPreference.field_a, (byte) 127, "");
            var4_array[4] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_left", LoginMethodPreference.field_a, (byte) -82, "");
            var4_array[5] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_right", LoginMethodPreference.field_a, (byte) -116, "");
            var4_array[6] = DiskArchiveRequest.loadNamedIndexedSprite("keyboard_down", LoginMethodPreference.field_a, (byte) 126, "");
            GameFontResources.field_a.setInlineSprites(var4_array, var5_ref_int__);
            FaceNormal.field_f = EditableTextField.loadNamedCoverageBitmapFont("", "b122", LoginMethodPreference.field_a, -117, MouseHandler.field_d);
            RichTextWidget.resetFrameTimingHistory(-33);
            return;
          }
          AccountPasswordRules.setStartupProgress((byte) -65, 99.0f, LoginCredentialKind.field_g);
          this.renderClientFrame(-20880);
          var3 = AccountServiceResult.loadNamedRgbSpriteFrames("", (byte) 80, LoginMethodPreference.field_a, "screenshots");
          ScorePopup.configureMembershipOfferArtwork(MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "mbfg", "", (byte) 104), (byte) 60, "Stellar Shard");
          NodeHashTableIterator.setMembershipSmallLogo(-8039, MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "smalllogo", "", (byte) 124));
          MembershipOfferArtwork.configureMembershipPriceBadge(8, 129, 1500, 0, MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, "mbpb", "", (byte) 124), 40, 134, 97, 0);
          MembershipPreviewState.setMembershipSlideshowSprites(118, (Sprite[]) (var3));
          SpriteState.field_u = null;
          ArchiveNetworkClient.configureMembershipOffers(192, GameConnectionSetup.field_c, 0, (java.applet.Applet) (this), -1, 16777215);
          var4_ref = new Sprite(128, 128);
          StarfieldTiles.field_a = new Sprite[64];
          var5 = 0;
          while (true) {
            stackIn_236_0 = ~var5;
            boolean decompiledFrameRemainder0 = true;
            if (stackIn_236_0 > -5) {
              var6 = null;
              stackIn_275_0 = var5;
              decompiledFrameRemainder0 = (var11 == 0);
              if (decompiledFrameRemainder0) {
                if (stackIn_275_0 == 0) {
                  var6 = "stars2";
                }
                if (var5 == 1) {
                  var6 = "stars3";
                }
                if (var5 == 2) {
                  var6 = "stars0";
                }
                if (3 == var5) {
                  var6 = "stars1";
                }
                var7_ref = StartupLogoMesh.decodePalettePackedSprite(MenuSelectionState.loadNamedRgbSprite(LoginMethodPreference.field_a, (String) (var6), "", (byte) 42), (byte) -42, true);
                var7_ref.bindAsRenderTarget();
                SoftwareRasterizer.blurRectangle(1, 1, 0, 0, 496, 496);
                var8 = SoftwareRasterizer.field_a;
                var9 = 0;
                scanLoop1: while (true) {
                  if (var8.length > var9) {
                    stackIn_261_0 = ~var8[var9];
                    stackIn_261_1 = -1;
                    if (stackIn_261_0 == stackIn_261_1) {
                      var8[var9] = 1;
                    }
                    var9++;
                    continue;
                  }
                  var9 = 0;
                  while (true) {
                    stackIn_261_0Lifetime1 = ~var9;
                    stackIn_261_1Lifetime1 = -5;
                    if (stackIn_261_0Lifetime1 <= stackIn_261_1Lifetime1) {
                      break scanLoop1;
                    }
                    stackIn_236_0 = 0;
                    var10 = stackIn_236_0;
                    while (var10 < 4) {
                      var4_ref.bindAsRenderTarget();
                      SoftwareRasterizer.setClip(2, 2, 126, 126);
                      var7_ref.draw(2 + -var9 * 124, -var10 * 124 + 2);
                      SoftwareRasterizer.setClip(0, 2, 1, 126);
                      var4_ref.draw(-2, 0);
                      SoftwareRasterizer.setClip(1, 2, 2, 126);
                      var4_ref.draw(-1, 0);
                      SoftwareRasterizer.setClip(127, 2, 128, 126);
                      var4_ref.draw(2, 0);
                      SoftwareRasterizer.setClip(126, 2, 127, 126);
                      var4_ref.draw(1, 0);
                      SoftwareRasterizer.setClip(0, 0, 128, 1);
                      var4_ref.draw(0, -2);
                      SoftwareRasterizer.setClip(0, 1, 128, 2);
                      var4_ref.draw(0, -1);
                      SoftwareRasterizer.setClip(0, 127, 128, 128);
                      var4_ref.draw(0, 2);
                      SoftwareRasterizer.setClip(0, 126, 128, 127);
                      var4_ref.draw(0, 1);
                      StarfieldTiles.field_a[var9 + var10 * 4 + var5 * 16] = var4_ref.copy();
                      var10++;
                    }
                    var9++;
                  }

                }
                RichTextLayout.field_h.setAsRasterTarget((byte) -107);
                var5++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              MouseHandler.field_d = null;
              LoginMethodPreference.field_a = null;
              stackIn_275_0 = -33;
            }
            RichTextWidget.resetFrameTimingHistory(stackIn_275_0);
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) (var3), "stellarshard.UA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void advanceWave(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int fieldTemp$2 = 0;
        int fieldTemp$3 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        int[] var2 = null;
        RuntimeException var2_ref = null;
        AchievementUnlockRequest var3_ref_fk = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = field_B;
        try {
          field_U[8] = field_U[8] + 1;
          if (5 < field_U[8]) {
            field_U[8] = 5;
          }
          TooltipUpdater.field_a = TooltipUpdater.field_a + WidgetStyleProperties.field_gb;
          IntrusiveNode.field_i = IntrusiveNode.field_i + 1;
          AccountTextCharacterCheck.field_f = AccountTextCharacterCheck.field_f - 127;
          PendingRankingTableRequest.field_p = PendingRankingTableRequest.field_p + 127;
          if (7 == TooltipState.field_e) {
            fieldTemp$0 = ArchiveSourceManager.field_e;
            ArchiveSourceManager.field_e = ArchiveSourceManager.field_e + 1;
            if (fieldTemp$0 == 5) {
              AchievementRecorder.recordAchievementEarned(255, 0, 1);
            }
          }
          if (TooltipState.field_e == 8) {
            fieldTemp$1 = AccountDialogState.field_b;
            AccountDialogState.field_b = AccountDialogState.field_b + 1;
            if (fieldTemp$1 == 5) {
              AchievementRecorder.recordAchievementEarned(253, 2, 1);
            }
          }
          if (TooltipState.field_e == 9) {
            fieldTemp$2 = RegistrationAgreementPane.field_K;
            RegistrationAgreementPane.field_K = RegistrationAgreementPane.field_K + 1;
            if (fieldTemp$2 == 5) {
              AchievementRecorder.recordAchievementEarned(252, 3, 1);
            }
          }
          if (TooltipState.field_e == 10) {
            fieldTemp$3 = LoginCredentialKind.field_d;
            LoginCredentialKind.field_d = LoginCredentialKind.field_d + 1;
            if (fieldTemp$3 == 5) {
              AchievementRecorder.recordAchievementEarned(251, 4, 1);
            }
          }
          GameTickState.level = GameTickState.level + 1;
          if (TooltipState.field_e == -1) {
            field_U[0] = 5;
          }
          if (GameTickState.level > (-1 + Bzip2State.field_t)) {
            var2_int = DropTargetWidgetContainer.field_A;
            DropTargetWidgetContainer.field_A = Math.max(GameTickState.level, DropTargetWidgetContainer.field_A);
            if (DropTargetWidgetContainer.field_A > 50) {
              DropTargetWidgetContainer.field_A = 50;
            }
            var3_ref_fk = new AchievementUnlockRequest(0, -1 + GameTickState.level, 0, 0, 0, 0);
            if (!DualLinkNode.isStandaloneMode(-1)) {
              EmailLoginCredentials.queueAchievementUnlock(var3_ref_fk, 89, 5);
              if (var5 != 0) {
                ResourceDataSupport.field_a.addLast(-113, var3_ref_fk);
                DropTargetWidgetContainer.field_A = var2_int;
              }
            } else {
              ResourceDataSupport.field_a.addLast(-113, var3_ref_fk);
              DropTargetWidgetContainer.field_A = var2_int;
            }
          }
          if (10 <= GameTickState.level &&
            StripedProgressWidget.field_A <= 0 &&
            PendingClientRecord.field_k <= 0 &&
            DualLinkDequeIterator.field_i) {
            StripedProgressWidget.field_A = 1500;
          }
          if (null == this.field_F) {
            this.field_F = new Sprite(640, 480);
          }
          if (GameTickState.level > 50) {
            GameTickState.level = 50;
            if (StripedProgressWidget.field_A <= 0) {
              StripedProgressWidget.field_A = 1500;
            }
          }
          if (GameTickState.level == 1) {
            this.field_J = 100;
          }
          if (10 == GameTickState.level &&
            PendingHighscoreSubmission.field_r) {
            AchievementRecorder.recordAchievementEarned(249, 6, 1);
          }
          if (GameTickState.level == 20 &&
            PendingHighscoreSubmission.field_r) {
            AchievementRecorder.recordAchievementEarned(248, 7, 1);
          }
          if (GameTickState.level == 10 &&
            field_K) {
            AchievementRecorder.recordAchievementEarned(247, 8, 1);
          }
          if (30 == GameTickState.level &&
            field_K) {
            AchievementRecorder.recordAchievementEarned(246, 9, 1);
          }
          if (GameTickState.level == 50 &&
            field_K) {
            AchievementRecorder.recordAchievementEarned(245, 10, param0 - 2);
          }
          var2 = new int[16];
          if (GameTickState.level == 1) {
            var2[1] = 4;
          }
          if (2 == GameTickState.level) {
            var2[1] = 6;
          }
          if (GameTickState.level == param0) {
            var2[1] = 4;
            var2[3] = 4;
          }
          if (GameTickState.level == 6) {
            var2[5] = 6;
          }
          if (GameTickState.level == 4) {
            var2[13] = 2;
            var2[1] = 8;
          }
          if (GameTickState.level == 5) {
            var2[12] = 2;
            var2[3] = 8;
          }
          if (GameTickState.level == 8) {
            var2[5] = 8;
            var2[7] = 1;
          }
          if (GameTickState.level == 7) {
            var2[15] = 2;
            var2[1] = 10;
          }
          if (GameTickState.level == 9) {
            var2[6] = 1;
            var2[3] = 8;
          }
          if (GameTickState.level == 10) {
            var2[14] = 1;
            var2[1] = 5;
          }
          if (10 < GameTickState.level) {
            if (GameTickState.level % 10 == 1) {
              var2[1] = GameTickState.level / 2 + 5;
            }
            if (4 == GameTickState.level % 10) {
              var2[15] = GameTickState.level / 10 + 1;
              var2[5] = GameTickState.level / 3 + 5;
            }
            if (3 == GameTickState.level % 10) {
              var2[12] = GameTickState.level / 5;
              var2[3] = 5 + GameTickState.level / 3;
            }
            if (GameTickState.level % 10 == 2) {
              var2[1] = 5 + GameTickState.level / 3;
              var2[13] = GameTickState.level / 5;
            }
            if (GameTickState.level % 10 == 5) {
              var2[1] = GameTickState.level / 4 + 3;
              var2[14] = 1;
            }
            if (GameTickState.level % 10 == 7) {
              var2[6] = GameTickState.level / 10;
              var2[5] = GameTickState.level / 3 + 5;
              var2[12] = GameTickState.level / 5;
            }
            if (6 == GameTickState.level % 10) {
              var2[7] = GameTickState.level / 10;
              var2[13] = GameTickState.level / 5;
              var2[3] = GameTickState.level / 3 + 5;
            }
            if (8 == GameTickState.level % 10) {
              var2[15] = GameTickState.level / 6;
              var2[1] = GameTickState.level / 4 + 3;
            }
            if (GameTickState.level % 10 == 9) {
              var2[3] = GameTickState.level / 6;
              var2[1] = GameTickState.level / 6;
              var2[5] = GameTickState.level / 6;
            }
            if (GameTickState.level == 20) {
              var2[14] = 1;
              var2[7] = 10;
            }
            if (GameTickState.level == 30) {
              var2[14] = 2;
              var2[6] = 10;
            }
            if (GameTickState.level == 40) {
              var2[14] = 4;
              var2[6] = 5;
              var2[7] = 5;
              var2[15] = 5;
            }
            if (GameTickState.level == 50) {
              var2[14] = GameTickState.level / 5;
            }
            if (GameTickState.level % 10 == 0 &&
              GameTickState.level > 50) {
              var2[14] = GameTickState.level / 5;
            }
          }
          var3 = 0;
          while (var3 < 16) {
            if (var5 != 0) {
              return;
            }
            var4 = 0;
            while (var4 < var2[var3]) {
              DisplayMode.entities[ValidatedTextField.findFreeGameEntitySlot((byte) 63)] = new GameEntity(var3);
              var4++;
            }
            var3++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "stellarshard.FB(" + param0 + ')');
        }
    }

    final void enterFullscreen(byte param0) {
        int stackIn_24_0 = 0;
        int stackIn_24_1 = 0;
        int stackIn_24_2 = 0;
        int stackIn_25_3;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 >= -107) {
            this.field_H = (Quaternion) null;
          }
          if (PendingClientRecord.field_k > 0 &&
            ArchiveIndex.isPlatformFullscreenAvailable(DebouncedFieldValidator.field_d, (byte) 115)) {
            DualLinkDequeIterator.field_e = AccountValidationStatus.createFullscreenCanvas(0, -107, 480, DebouncedFieldValidator.field_d, 640, 0);
            if (null != DualLinkDequeIterator.field_e) {
              StripedProgressWidget.attachCanvasInputListeners(DualLinkDequeIterator.field_e, (byte) 121);
            }
          }
          stackIn_24_0 = GameFontResources.field_a.field_N;
          stackIn_24_1 = 0;
          stackIn_24_2 = FaceNormal.field_f.field_N;
          if (DualLinkNode.isStandaloneMode(-1)) {
            stackIn_25_3 = 0;
          } else {
            if (PendingClientRecord.field_k <= 0) {
              stackIn_25_3 = 1;
            } else {
              if (null == DualLinkDequeIterator.field_e) {
                stackIn_25_3 = 3;
              } else {
                stackIn_25_3 = 2;
              }
            }
          }
          DialogMessagePane.configureSessionMenuThemeFromSprites(stackIn_24_0, stackIn_24_1, stackIn_24_2, stackIn_25_3, (Sprite[]) null, 320, GameFontResources.field_a, 8, (Sprite[]) null, 8, 8 + GameFontResources.field_a.field_N, FaceNormal.field_f.field_N, 260, true, 240, FaceNormal.field_f);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.WA(" + param0 + ')');
        }
    }

    static long bitwiseAnd(long param0, long param1) {
        long stackIn_1_0 = 0L;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          stackIn_1_0 = param0 & param1;
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var4), "stellarshard.JB(" + param0 + ',' + param1 + ')');
        }
    }

    final void renderClientFrame(int param0) {
        int incrementValue$0 = 0;
        Object stackIn_5_0 = null;
        Object stackIn_11_0 = null;
        int stackIn_11_1 = 0;
        boolean stackIn_12_2 = false;
        Object stackIn_126_0 = null;
        int stackIn_133_0 = 0;
        int stackIn_133_1 = 0;
        int stackIn_141_0 = 0;
        int stackIn_145_0 = 0;
        int stackIn_174_0 = 0;
        int stackIn_174_1 = 0;
        int stackIn_258_0 = 0;
        int stackIn_258_1 = 0;
        int stackIn_438_0 = 0;
        int stackIn_438_1 = 0;
        int stackIn_447_0 = 0;
        int stackIn_447_1 = 0;
        boolean stackIn_511_0 = false;
        Object stackIn_516_0 = null;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5_int = 0;
        String var5 = null;
        int var6_int = 0;
        String var6 = null;
        AchievementNotification var6_ref = null;
        int var7 = 0;
        Object var7_ref = null;
        int var8 = 0;
        int var9 = 0;
        int var10_int = 0;
        Object var10 = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        Object stackIn_126_0Lifetime1;
        String var5Lifetime1;
        String var6Lifetime1;
        String var6Lifetime2;
        String var5Lifetime2;
        String var5Lifetime3;
        String var5Lifetime4;
        int stackIn_174_0Lifetime1;
        int stackIn_174_1Lifetime1;
        int stackIn_438_0Lifetime1;
        int stackIn_438_1Lifetime1;
        int var6_intLifetime1;
        int var6_intLifetime2;
        int var6_intLifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var10_intLifetime1;
        int var18Lifetime1;
        int var7Lifetime1Lifetime1;
        int var9Lifetime3Lifetime1;
        var20 = field_B;
        try {
          if (DualLinkDequeIterator.field_e != null) {
            stackIn_5_0 = DualLinkDequeIterator.field_e;
          } else {
            stackIn_5_0 = MenuSelectionState.field_j;
          }
          var2 = stackIn_5_0;
          if (ByteArrayPoolSupport.shouldContinueClientStartup(93)) {
            stackIn_11_0 = var2;
            stackIn_11_1 = -11;
            if (DualLinkDequeIterator.field_e != null) {
              stackIn_12_2 = true;
            } else {
              stackIn_12_2 = LoginCredentialKind.field_b;
            }
            ClientProtocolSupport.drawStartupFrame((java.awt.Canvas) (stackIn_11_0), stackIn_11_1, stackIn_12_2);
            return;
          }
          if (!EmailLoginCredentials.field_f) {
            ByteStorage.drawStartupProgressToCanvas((java.awt.Canvas) (var2), -113);
            return;
          }
          if (null != MouseHandler.field_g) {
            ByteStorage.drawStartupProgressToCanvas((java.awt.Canvas) (var2), -101);
            return;
          }
          if (null != IntrusiveNode.field_f) {
            ByteStorage.drawStartupProgressToCanvas((java.awt.Canvas) (var2), -99);
            return;
          }
          boolean decompiledFrameCompleted6 = true;
          if (null != this.field_F) {
            var3 = 0;
            var4 = -this.field_F.field_z.length;
            while (var4 < 0) {
              incrementValue$0 = var3;
              var3++;
              this.field_F.field_z[incrementValue$0] = RichTextLayout.field_h.field_e[incrementValue$0];
              var4++;
              if (var20 != 0) {
                decompiledFrameCompleted6 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted6) && (null == IsaacRandom.field_j &&
            !DualLinkDequeIterator.field_i && (!(MeshFaceMaterial.field_c <= 1) ||
            !StartupUiState.field_a))) {
            IsaacRandom.field_j = new LevelScreen(this);
            if (!StartupUiState.field_a) {
              ProxyAuthenticationRequiredException.field_c = 4;
              IsaacRandom.field_j.field_l = 8;
            }
            StartupUiState.field_a = false;
          }
          if (0 > ArchiveNetworkClient.field_b) {
            ArchiveNetworkClient.field_b = ArchiveNetworkClient.field_b + 640;
          }
          if (0 > MembershipOfferUi.field_b) {
            MembershipOfferUi.field_b = MembershipOfferUi.field_b + 480;
          }
          if (ArchiveNetworkClient.field_b >= 640) {
            ArchiveNetworkClient.field_b = ArchiveNetworkClient.field_b - 640;
          }
          if (MembershipOfferUi.field_b >= 480) {
            MembershipOfferUi.field_b = MembershipOfferUi.field_b - 480;
          }
          this.drawProjectedSpaceBackground(param0 ^ -20914);
          if (null != this.field_F &&
            DiskArchiveRequest.field_I > 0 &&
            IsaacRandom.field_j == null) {
            this.field_F.drawWithOpacity(0, 0, 5 * DiskArchiveRequest.field_I);
            if (!DualLinkDequeIterator.field_i) {
              DiskArchiveRequest.field_I = DiskArchiveRequest.field_I - 1;
            }
          }
          var3 = 0;
          if (param0 != -20880) {
            stellarshard.getDiscardResultsSuffix(true, false, -57, true);
          }
          var4 = 0;
          do {
            if (var4 >= 12) {
              var3 = 0;
              break;
            }
            ModalDialogHost.field_D[var4].drawAdditive((AchievementUnlockRequest.field_k[var3] >> 4) - 128, (AchievementUnlockRequest.field_k[var3 + 1] >> 4) - 128, 128 - DiskArchiveRequest.field_I * 2);
            var3 += 8;
            var4 += 2;
          } while (var20 == 0);
          scanLoop1: while (true) {
            boolean decompiledFrameCompleted5 = true;
            if (var3 < 1000) {
              stackIn_126_0 = null;
              if (var20 != 0) {
                while (true) {
                  if (stackIn_126_0 != EmailLoginCredentials.field_e[var3]) {
                    EmailLoginCredentials.field_e[var3].drawScoreOrPickupLabel(true);
                  }
                  var3++;
                  decompiledFrameCompleted5 = false;
                  break;
                }
              }
              if (decompiledFrameCompleted5) {
                if (stackIn_126_0 != DisplayMode.entities[var3] &&
                  DisplayMode.entities[var3].kind != 14 &&
                  !DisplayMode.entities[var3].isSpecialPickup((byte) -96)) {
                  DisplayMode.entities[var3].drawEntity(106);
                }
                var3++;
                if (var20 == 0) {
                  continue;
                }
              }
            }
            if (decompiledFrameCompleted5) {
              if (this.field_G != null) {
                this.field_G.bindAsRenderTarget();
                SoftwareRasterizer.fillRectangle(0, 0, 640, 480, 0);
                RichTextLayout.field_h.setAsRasterTarget((byte) -107);
                if (var20 != 0) {
                  this.field_G = new Sprite(640, 480);
                }
              } else {
                this.field_G = new Sprite(640, 480);
              }
              var3 = 0;
              boolean decompiledNaturalLoopExit0 = false;
              while (!(decompiledNaturalLoopExit0 = (var3 >= 3000))) {
                if (var20 == 0) {
                  if (QuickChatPhraseLoader.field_b[var3] != null) {
                    QuickChatPhraseLoader.field_b[var3].drawProjectileEffect(-57, this.field_G);
                  }
                  var3++;
                  continue;
                }
                break;
              }
              if (decompiledNaturalLoopExit0) {
                var3 = 0;
              }
              while (1000 > var3) {
                if (var20 != 0) {
                  break scanLoop1;
                }
                stackIn_126_0Lifetime1 = null;
                if (stackIn_126_0Lifetime1 != EmailLoginCredentials.field_e[var3]) {
                  EmailLoginCredentials.field_e[var3].drawScoreOrPickupLabel(true);
                }
                var3++;
              }
            }
            var3 = 0;
            var3 = var3 + this.field_G.field_t;
            break;
          }
          var5_int = 0;
          while (true) {
            stackIn_133_0 = this.field_G.field_y;
            stackIn_133_1 = var5_int;
            boolean decompiledFrameRemainder0 = true;
            boolean decompiledFrameCompleted4 = true;
            boolean decompiledFrameRemainder1 = true;
            if (stackIn_133_0 > stackIn_133_1) {
              var6_int = var3;
              var7 = var5_int * this.field_G.field_v;
              stackIn_174_0 = ~var6_int;
              stackIn_174_1 = -1;
              if (var20 != 0) {
                decompiledFrameRemainder0 = !(stackIn_174_0 > stackIn_174_1);
                decompiledFrameRemainder1 = !(decompiledFrameRemainder0);
              }
              if ((decompiledFrameRemainder1) &&
                (decompiledFrameRemainder0)) {
                if (stackIn_174_0 > stackIn_174_1) {
                  stackIn_141_0 = -var6_int;
                } else {
                  stackIn_141_0 = 0;
                }
                var8 = stackIn_141_0;
                if (this.field_G.field_v + var6_int <= 640) {
                  stackIn_145_0 = this.field_G.field_v;
                } else {
                  stackIn_145_0 = 640 - var6_int;
                }
                var9 = stackIn_145_0;
                var10_int = var8;
                while (var10_int < var9) {
                  var4 = this.field_G.field_z[var7 + var10_int];
                  stackIn_133_0 = -1;
                  stackIn_133_1 = ~var4;
                  if (stackIn_133_0 > stackIn_133_1) {
                    if (var4 > 0 &&
                      var4 <= 96) {
                      this.field_G.field_z[var7 + var10_int] = var4 * 255 / 96 << 16;
                    }
                    if (var4 > 96 &&
                      var4 < 160) {
                      this.field_G.field_z[var7 + var10_int] = 16711680 + ((-24480 + 255 * var4) / 64 << 8);
                    }
                    if (160 <= var4 &&
                      var4 < 255) {
                      this.field_G.field_z[var10_int + var7] = 255 * (-160 + var4) / 95 + 16776960;
                    }
                  }
                  var10_int++;
                }
                var5_int++;
                continue;
              }
            }
            if ((decompiledFrameRemainder1) &&
              (decompiledFrameRemainder0)) {
              this.field_G.drawAdditive(0, 0, 255);
              var5_int = 0;
              while (true) {
                stackIn_174_0Lifetime1 = 1000;
                stackIn_174_1Lifetime1 = var5_int;
                if (stackIn_174_0Lifetime1 <= stackIn_174_1Lifetime1) {
                  break;
                }
                if (var20 != 0) {
                  decompiledFrameCompleted4 = false;
                  break;
                }
                if (DisplayMode.entities[var5_int] != null && (14 == DisplayMode.entities[var5_int].kind ||
                  DisplayMode.entities[var5_int].isSpecialPickup((byte) -83))) {
                  DisplayMode.entities[var5_int].drawEntity(122);
                }
                var5_int++;
              }
            }
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameCompleted4)) {
              var5_int = 4;
            }
            var6_intLifetime1 = 1;
            while (true) {
              if (var6_intLifetime1 < 12) {
                ModalDialogHost.field_D[var6_intLifetime1].drawAdditive(-128 + (AchievementUnlockRequest.field_k[var5_int] >> 4), -128 + (AchievementUnlockRequest.field_k[1 + var5_int] >> 4), -(DiskArchiveRequest.field_I * 2) + 128);
                var5_int += 8;
                var6_intLifetime1 += 2;
                if (var20 == 0) {
                  continue;
                }
              } else {
                if (SessionInputState.isSessionFlagSet(param0 ^ 24825, 0) &&
                  DualLinkDequeIterator.field_i) {
                  if (EmailDomainLabelValidator.field_a > 0 &&
                    128 > EmailDomainLabelValidator.field_a) {
                    SoftwareRasterizer.fillCircle(10, 330, 4, 16711680);
                  }
                  if (EmailDomainLabelValidator.field_a > 0 &&
                    EmailDomainLabelValidator.field_a < 128) {
                    GameFontResources.field_a.drawString(CheckboxWidget.field_F, 20, 335, 16711680, -1);
                  }
                  var5_int = AppletPageLauncher.field_c;
                  var6_intLifetime1 = 100;
                  if (AccountServiceResult.field_h > 0 &&
                    var6_intLifetime1 >= var5_int) {
                    var7Lifetime1 = 32;
                    var8Lifetime1 = var7Lifetime1 >> 1;
                    if (16 <= var5_int) {
                      if ((-64 + var6_intLifetime1) < var5_int) {
                        var7Lifetime1Lifetime1 = -var5_int + var6_intLifetime1;
                        if (var20 != 0) {
                          var7Lifetime1Lifetime1 = var5_int * 4;
                        }
                      }
                    } else {
                      var7Lifetime1Lifetime1 = var5_int * 4;
                    }
                    var9Lifetime1 = (int)((Math.exp((double)((float)(-var5_int) / 20.0f)) - Math.exp((double)((float)(-var6_intLifetime1) / 20.0f))) * 200.0);
                    TextHotspotBounds.addRadialGlowClippedSpans(320, 2 * var5_int, var8Lifetime1, 240, false, var9Lifetime1, 256, 1);
                  }
                }
              }
              break;
            }
            if (DualLinkDequeIterator.field_i) {
              var5_int = 148;
              SoftwareRasterizer.fillRectangleAlpha(1, 351, var5_int, 128, 65280, 64);
              SoftwareRasterizer.setClip(2, 352, var5_int - 1, 478);
              var6_intLifetime2 = 0;
              while (true) {
                if (1000 > var6_intLifetime2) {
                  if (var20 == 0) {
                    if (DisplayMode.entities[var6_intLifetime2] != null) {
                      DisplayMode.entities[var6_intLifetime2].drawMinimapMarker(false);
                    }
                    var6_intLifetime2++;
                    continue;
                  }
                } else {
                  SoftwareRasterizer.resetClip();
                }
                break;
              }
              var6 = AccountValidationStatus.field_i;
              if (!EmailLoginCredentials.field_i.isEmpty(0)) {
                var6 = MembershipOfferArtwork.field_a;
              }
              boolean decompiledFrameCompleted3 = true;
              var7Lifetime2 = GameFontResources.field_a.stringWidth(var6) + 10;
              SoftwareRasterizer.drawRoundedRectangleOutline(0, 350, var5_int + 2, 130, 4, 0);
              SoftwareRasterizer.fillRoundedRectangle(-(var7Lifetime2 / 2) + var5_int / 2 - 3, 341, 6 + var7Lifetime2, 21, 10, 0);
              SoftwareRasterizer.drawRoundedRectangleOutline(1, 351, var5_int, 128, 3, 8421504);
              SoftwareRasterizer.drawRoundedRectangleOutline(2, 352, var5_int - 2, 126, 2, 8421504);
              SoftwareRasterizer.drawHorizontalLine(3, 351, var5_int - 5, 16777215);
              SoftwareRasterizer.drawVerticalLine(1, 353, 123, 16777215);
              SoftwareRasterizer.drawHorizontalLine(4, 478, var5_int - 1 - 4, 4210752);
              SoftwareRasterizer.drawVerticalLine(-1 + var5_int + 1, 354, 123, 4210752);
              SoftwareRasterizer.drawRoundedRectangleOutline(3, 353, -4 + var5_int, 124, 1, 0);
              SoftwareRasterizer.fillRoundedRectangle(-2 - var7Lifetime2 / 2 + var5_int / 2, 342, 4 + var7Lifetime2, 19, 9, 8421504);
              SoftwareRasterizer.drawRoundedRectangleOutline(-2 - var7Lifetime2 / 2 + var5_int / 2, 342, var7Lifetime2 + 4, 19, 9, 16777215);
              SoftwareRasterizer.setClip(-(var7Lifetime2 / 2) + var5_int / 2 - 2, 350, 8 + var5_int / 2 + var7Lifetime2 / 2 - 2, 361);
              SoftwareRasterizer.drawRoundedRectangleOutline(-(var7Lifetime2 / 2) + var5_int / 2 - 2, 342, 4 + var7Lifetime2, 19, 9, 4210752);
              SoftwareRasterizer.resetClip();
              if (var7Lifetime2 < 100) {
                var8Lifetime2 = 0;
                while (var8Lifetime2 < 15) {
                  var9Lifetime2 = (int)(5.0 + Math.cos(3.14 * (double)var8Lifetime2 / 20.0) * 5.0);
                  stackIn_258_0 = ~var9Lifetime2;
                  stackIn_258_1 = -10;
                  if (var20 != 0) {
                    decompiledFrameCompleted3 = false;
                    break;
                  }
                  if (stackIn_258_0 < stackIn_258_1) {
                    var9Lifetime2 = 9;
                  }
                  SoftwareRasterizer.drawVerticalLine(var5_int / 2 + (4 + -var7Lifetime2 / 2) - var8Lifetime2, -var9Lifetime2 + 351, var9Lifetime2 * 2, 8421504);
                  SoftwareRasterizer.drawVerticalLine(-var7Lifetime2 / 2 - var8Lifetime2 - (-4 - var5_int / 2), 1 + (351 - var9Lifetime2), 1, 16777215);
                  SoftwareRasterizer.drawVerticalLine(4 + (-var8Lifetime2 + (-var7Lifetime2 / 2 + var5_int / 2)), 351 - var9Lifetime2, 1, 0);
                  SoftwareRasterizer.drawVerticalLine(var5_int / 2 + (-var7Lifetime2 / 2 + (-var8Lifetime2 + 4)), 351 + (var9Lifetime2 - 1), 1, 4210752);
                  SoftwareRasterizer.drawVerticalLine(var5_int / 2 + (-var7Lifetime2 / 2 - var8Lifetime2 + 4), var9Lifetime2 + 351, 1, 0);
                  SoftwareRasterizer.drawVerticalLine(var8Lifetime2 - -var7Lifetime2 / 2 - (4 - var5_int / 2), -var9Lifetime2 + 351, 2 * var9Lifetime2, 8421504);
                  SoftwareRasterizer.drawVerticalLine(var5_int / 2 - 4 - (-var8Lifetime2 + -var7Lifetime2 / 2), 1 - var9Lifetime2 + 351, 1, 16777215);
                  SoftwareRasterizer.drawVerticalLine(-4 + (-(-var7Lifetime2 / 2) - (-var8Lifetime2 - var5_int / 2)), -var9Lifetime2 + 351, 1, 0);
                  SoftwareRasterizer.drawVerticalLine(var5_int / 2 - (4 - var8Lifetime2) - -var7Lifetime2 / 2, 351 - (-var9Lifetime2 + 1), 1, 4210752);
                  SoftwareRasterizer.drawVerticalLine(var5_int / 2 + var8Lifetime2 - (-var7Lifetime2 / 2 + 4), 351 + var9Lifetime2, 1, 0);
                  var8Lifetime2++;
                }
              }
              if (decompiledFrameCompleted3) {
                stackIn_258_0 = var5_int / 2 - var7Lifetime2 / 2;
                stackIn_258_1 = 344;
              }
              SoftwareRasterizer.fillRoundedRectangle(stackIn_258_0, stackIn_258_1, var7Lifetime2, 15, 7, 0);
              GameFontResources.field_a.drawCentred(var6, 1 + (var5_int / 2 - 1), 355, 0, -1);
              GameFontResources.field_a.drawCentred(var6, -1 + (1 + var5_int / 2), 357, 0, -1);
              GameFontResources.field_a.drawCentred(var6, -1 + var5_int / 2, 356, 0, -1);
              GameFontResources.field_a.drawCentred(var6, -1 + (var5_int / 2 + 2), 356, 0, -1);
              GameFontResources.field_a.drawCentred(var6, 1 + (var5_int / 2 - 1), 356, 16777215, -1);
            }
            if (!DualLinkDequeIterator.field_i && (IsaacRandom.field_j == null ||
              ProxyAuthenticationRequiredException.field_c != 8 &&
              ProxyAuthenticationRequiredException.field_c != 1 &&
              ProxyAuthenticationRequiredException.field_c != 3 &&
              ProxyAuthenticationRequiredException.field_c != 2)) {
              if (MeshFaceMaterial.field_c == 0 &&
                MeshDepthBuckets.field_a == null) {
                ValidatedTextField.field_R = null;
                MeshFaceMaterial.field_c = 2;
                AccountCreationResultPanel.field_pb = 0;
                AppletStartupMarker.field_b = null;
                CachedArchiveSource.field_s = null;
              }
              if (0 == MeshFaceMaterial.field_c) {
                AppletStartupMarker.field_b.drawRotatedScaledSprite(0, 128, 310, (byte) -120, 90);
                CachedArchiveSource.field_s.drawRotatedScaledSprite(0, 128, -AccountCreationResultPanel.field_pb + 320 - 10, (byte) -124, 90);
                ValidatedTextField.field_R.drawRotatedScaledSprite(0, 128, 310 + AccountCreationResultPanel.field_pb, (byte) -119, 90);
              }
              if (MeshFaceMaterial.field_c == 1) {
                MeshDepthBuckets.field_a[AccountCreationResultPanel.field_pb / 3].drawRotatedScaledSprite(0, 128, 310, (byte) 82, 90);
              }
              if (MeshFaceMaterial.field_c == 2) {
                MeshDepthBuckets.field_a = null;
                DelayedInboundPacket.field_k[0].drawRotatedScaledSprite(0, 128, 310, (byte) -120, 90);
                DelayedInboundPacket.field_k[AccountCreationResultPanel.field_pb / 2].drawRotatedScaledSprite(0, 128, 310, (byte) 37, 90);
              }
              if (MeshFaceMaterial.field_c == 3) {
                DelayedInboundPacket.field_k[0].drawRotatedScaledSprite(0, 128, 310, (byte) 54, 90);
              }
            }
            if (DualLinkDequeIterator.field_i) {
              var5 = LoginCredentialsFactory.substituteIndexedPlaceholders(DialRenderer.field_d, 0, new String[]{"" + GameTickState.level});
              var6_intLifetime3 = ChatMessage.field_f[0];
              ChatMessage.field_f[0] = GameTickState.level * 64 / 50;
              if (ChatMessage.field_f[0] > 63) {
                ChatMessage.field_f[0] = 63;
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(var5, 0, -1, false, 480, 16777215, 0);
              ChatMessage.field_f[0] = 64 * MembershipOfferArtwork.field_c / 250000;
              var5Lifetime2 = FrameTimingHistory.field_f + MembershipOfferArtwork.field_c;
              if (ChatMessage.field_f[0] > 63) {
                ChatMessage.field_f[0] = 63;
              }
              DebouncedFieldValidator.drawCenteredGameStatusBanner(var5Lifetime2, 0, -1, false, 160, 16777215, 0);
              var5Lifetime3 = CheckboxRenderer.field_f;
              var7_ref = null;
              var8Lifetime3 = TooltipState.field_e;
              if (0 == TooltipState.field_e) {
                var7_ref = ModalDialogHost.field_A;
              }
              if (TooltipState.field_e == 1) {
                var7_ref = AppletPageLauncher.field_a;
              }
              if (TooltipState.field_e == 2) {
                var7_ref = PacketBuffer.field_l;
              }
              if (3 == TooltipState.field_e) {
                var7_ref = PendingProgressReply.field_l;
              }
              if (4 == TooltipState.field_e) {
                var7_ref = AccountDialogInput.field_e;
              }
              if (TooltipState.field_e == 5) {
                var7_ref = SocketConnector.field_f;
              }
              if (TooltipState.field_e == 6) {
                var7_ref = PcmResampler.field_h;
              }
              if (TooltipState.field_e == 7) {
                var7_ref = WhirlpoolHasher.field_e;
              }
              if (TooltipState.field_e == 8) {
                var7_ref = SliderWidget.field_O;
                var8Lifetime3 += 5;
              }
              if (TooltipState.field_e == 9) {
                var7_ref = TextHotspotBounds.field_k;
                var8Lifetime3 += 5;
              }
              if (10 == TooltipState.field_e) {
                var8Lifetime3 += 5;
                var7_ref = AccountPasswordRules.field_b;
              }
              if (var7_ref != null) {
                var7_ref = ((String) (var7_ref)).toUpperCase();
                var9Lifetime3 = GameFontResources.field_a.stringWidth((String) (var7_ref)) + 40;
                var10_intLifetime1 = 307;
                SoftwareRasterizer.fillRoundedRectangle(-20 + var10_intLifetime1, 427, 42, 42, 20, 0);
                SoftwareRasterizer.fillRoundedRectangle(-2 + var10_intLifetime1 - var9Lifetime3, 435, var9Lifetime3 + 4 + 19, 26, 12, 0);
                SoftwareRasterizer.fillRoundedRectangle(var10_intLifetime1 - var9Lifetime3, 437, 19 + var9Lifetime3, 22, 10, 11186350);
                SoftwareRasterizer.fillRoundedRectangle(var10_intLifetime1 - 18, 429, 38, 38, 18, 11186350);
                SoftwareRasterizer.addRadialGlow(var10_intLifetime1 - 20 << 4, 7152, 200, 100, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.addRadialGlow(var10_intLifetime1 + 10 - var9Lifetime3 << 4, 7152, 200, 150, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.addRadialGlow(-var9Lifetime3 + var10_intLifetime1 + 40 << 4, 7152, 200, 150, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.addRadialGlow(var10_intLifetime1 + 10 << 4, 7152, 200, 200, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.fillRoundedRectangle(-var9Lifetime3 + 2 + var10_intLifetime1, 439, 21 - (-var9Lifetime3 - 96) - 140, 18, 8, 0);
                GameFontResources.field_a.drawRightAligned((String) (var7_ref), -63 + var10_intLifetime1 + 33, 453, 16777215, -1);
                SoftwareRasterizer.fillRoundedRectangleAlpha(var10_intLifetime1 - 15, 432, 32, 32, 14, 0, 192);
                TooltipState.field_g[var8Lifetime3].draw(var10_intLifetime1 + 33 - 80, 400);
              }
              var9Lifetime3Lifetime1 = 250;
              var10 = null;
              var11 = -1;
              if (StripedProgressWidget.field_H == 1) {
                var10 = LoginInterfaceSupport.field_a;
                var11 = 8;
              }
              if (2 == StripedProgressWidget.field_H) {
                var10 = CipheredBitPacketBuffer.field_x;
                var11 = 10;
              }
              if (3 == StripedProgressWidget.field_H) {
                var11 = 11;
                var10 = IndexedSpriteLoader.field_c;
              }
              if (4 == StripedProgressWidget.field_H) {
                var11 = 12;
                var10 = ClientException.field_e;
              }
              if (null != var10) {
                var10 = ((String) (var10)).toUpperCase();
                var12 = 40 + GameFontResources.field_a.stringWidth((String) (var10));
                var13 = 100;
                var9Lifetime3Lifetime1 += 250;
                SoftwareRasterizer.fillRoundedRectangle(var9Lifetime3Lifetime1 - 20 - 1, 427, 42, 42, 20, 0);
                SoftwareRasterizer.fillRoundedRectangle(-2 - var12 + var9Lifetime3Lifetime1, 435, 21 - (-4 - var12), 26, 12, 0);
                if (0 < var13) {
                  SoftwareRasterizer.fillRoundedRectangle(var9Lifetime3Lifetime1 - 2, 435, 4 + var13 + 21, 26, 12, 0);
                }
                SoftwareRasterizer.fillRoundedRectangle(var9Lifetime3Lifetime1 - var12, 437, 21 + var12, 22, 10, 11186350);
                if (var13 > 0) {
                  SoftwareRasterizer.fillRoundedRectangle(var9Lifetime3Lifetime1, 437, var13 + 21, 22, 10, 11186350);
                }
                SoftwareRasterizer.fillRoundedRectangle(-1 + (-18 + var9Lifetime3Lifetime1), 429, 38, 38, 18, 11186350);
                SoftwareRasterizer.addRadialGlow(-20 + var9Lifetime3Lifetime1 << 4, 7152, 200, 100, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.addRadialGlow(var9Lifetime3Lifetime1 + 10 << 4, 7152, 200, 150, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.addRadialGlow(40 + (-var12 + var9Lifetime3Lifetime1) << 4, 7152, 200, 150, HighscoreResponseHandler.field_e);
                SoftwareRasterizer.addRadialGlow(-var12 - (-20 - var9Lifetime3Lifetime1) << 4, 7152, 200, 200, HighscoreResponseHandler.field_e);
                if (0 < var13) {
                  SoftwareRasterizer.addRadialGlow(var13 + var9Lifetime3Lifetime1 << 4, 7152, 200, 200, HighscoreResponseHandler.field_e);
                }
                boolean decompiledFrameCompleted2 = true;
                boolean decompiledFrameCompleted0 = true;
                boolean decompiledFrameCompleted1 = true;
                SoftwareRasterizer.fillRoundedRectangle(var9Lifetime3Lifetime1 + 2 - var12, 439, -119 + var12 + 96, 18, 8, 0);
                if (var13 > 0) {
                  var14 = 0;
                  var15 = 0;
                  if (2 == StripedProgressWidget.field_H) {
                    if (ClientInputTiming.field_b > 500) {
                      ClientInputTiming.field_b = 500;
                    }
                    var14 = 8421504;
                    var15 = ClientInputTiming.field_b * 20 / 500;
                    if (ClientInputTiming.field_b < 250) {
                      var14 = 327680 * (ClientInputTiming.field_b % 50);
                    }
                  }
                  if (StripedProgressWidget.field_H == 3) {
                    if (ClientInputTiming.field_b > 1500) {
                      ClientInputTiming.field_b = 1500;
                    }
                    var15 = 20 * ClientInputTiming.field_b / 1500;
                    var14 = 16777215;
                    if (ClientInputTiming.field_b < 250) {
                      var14 = ClientInputTiming.field_b % 50 * 327680;
                    }
                  }
                  if (StripedProgressWidget.field_H == 4) {
                    if (500 < ClientInputTiming.field_b) {
                      ClientInputTiming.field_b = 500;
                    }
                    var14 = 16776960;
                    var15 = ClientInputTiming.field_b * 20 / 500;
                    if (ClientInputTiming.field_b < 250) {
                      var14 = ClientInputTiming.field_b % 50 * 327680;
                    }
                  }
                  if (StripedProgressWidget.field_H == 1) {
                    if (ClientInputTiming.field_b == 5) {
                      var14 = 16777215;
                    }
                    var15 = ClientInputTiming.field_b * 4;
                    if (ClientInputTiming.field_b == 4) {
                      var14 = 8454143;
                    }
                    if (ClientInputTiming.field_b == 3) {
                      var14 = 8421631;
                    }
                    if (ClientInputTiming.field_b == 2) {
                      var14 = 16744703;
                    }
                    if (ClientInputTiming.field_b == 1) {
                      var14 = 16744576;
                    }
                  }
                  var16 = 20 + (2 + var9Lifetime3Lifetime1);
                  var17 = 439;
                  SoftwareRasterizer.fillRoundedRectangle(var16, var17, -3 + var13, 18, 8, (var14 & 16711422) >> 1);
                  if (3 == StripedProgressWidget.field_H) {
                    SoftwareRasterizer.drawRoundedRectangleOutline(var16, var17, -3 + var13, 18, 8, var14);
                    if (var20 != 0) {
                      SoftwareRasterizer.drawRoundedRectangleOutline(var16, var17, var13 - 3, 18, 8, 4144959 & var14 >> 2);
                    }
                  } else {
                    SoftwareRasterizer.drawRoundedRectangleOutline(var16, var17, var13 - 3, 18, 8, 4144959 & var14 >> 2);
                  }
                  var16 = var16 << 4;
                  var17 = var17 << 4;
                  var19 = 0;
                  while (var19 < var15) {
                    var18 = (ArchiveRequest.field_s + var19) % 10;
                    stackIn_438_0 = ~var18;
                    stackIn_438_1 = -6;
                    if (var20 != 0) {
                      if (stackIn_438_0 > stackIn_438_1) {
                        var18 = (var19 + ArchiveRequest.field_s) % 10;
                        stackIn_447_0 = ~var18;
                        stackIn_447_1 = -6;
                        decompiledFrameCompleted2 = false;
                        break;
                      }
                      decompiledFrameCompleted1 = false;
                      break;
                    }
                    if (stackIn_438_0 < stackIn_438_1) {
                      var18 = 10 - var18;
                    }
                    if (StripedProgressWidget.field_H == 2) {
                      SoftwareRasterizer.addRadialGlow((var13 - 35) * (10 * var19) / 10 + (136 + var16), (var18 << 2) + (136 + var17), -var18 + 9 << 4, 50, HighscoreResponseHandler.field_e);
                    } else {
                      SoftwareRasterizer.addRadialGlow((var13 - 35) * (var18 + var19 * 10) / 10 + var16 + 136, 136 + var17, 144, 50, HighscoreResponseHandler.field_e);
                    }
                    var19++;
                  }
                  if ((decompiledFrameCompleted2) &&
                    (decompiledFrameCompleted1)) {
                    var19 += 2;
                    while (true) {
                      stackIn_438_0Lifetime1 = ~var19;
                      stackIn_438_1Lifetime1 = -21;
                      if (stackIn_438_0Lifetime1 <= stackIn_438_1Lifetime1) {
                        break;
                      }
                      var18Lifetime1 = (var19 + ArchiveRequest.field_s) % 10;
                      stackIn_447_0 = ~var18Lifetime1;
                      stackIn_447_1 = -6;
                      if (var20 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_447_0 >= stackIn_447_1) {
                        var18Lifetime1 = 10 - var18Lifetime1;
                      }
                      SoftwareRasterizer.fillCircleAlpha((var18Lifetime1 + var19 * 10) * (var13 - 35) / 10 + var16 + 136 >> 4, 136 + var17 >> 4, 9, 0, 32);
                      SoftwareRasterizer.fillCircleAlpha((var13 - 35) * (var18Lifetime1 + var19 * 10) / 10 + (var16 + 136) >> 4, var17 + 136 >> 4, 7, 0, 32);
                      SoftwareRasterizer.fillCircleAlpha(136 + var16 + (var13 - 35) * (var18Lifetime1 + var19 * 10) / 10 >> 4, var17 + 136 >> 4, 5, 0, 32);
                      var19++;
                    }
                  }
                }
                if ((decompiledFrameCompleted2) &&
                  (decompiledFrameCompleted0)) {
                  var9Lifetime3Lifetime1 -= 48;
                  stackIn_447_0 = var9Lifetime3Lifetime1 + 32;
                  stackIn_447_1 = 432;
                }
                SoftwareRasterizer.fillRoundedRectangleAlpha(stackIn_447_0, stackIn_447_1, 32, 32, 14, 0, 192);
                TooltipState.field_g[var11].draw(var9Lifetime3Lifetime1, 400);
                GameFontResources.field_a.drawRightAligned((String) (var10), 18 + var9Lifetime3Lifetime1, 453, 16777215, -1);
              }
              ChatMessage.field_f[0] = var6_intLifetime3;
              if (this.field_J > 0) {
                var5Lifetime4 = DualLinkNode.field_k;
              }
            }
            if (InteractiveWidget.field_D > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16777215, InteractiveWidget.field_D);
            }
            SoftwareRasterizer.drawRectangleOutlineAlpha(0, 0, 640, 480, 0, 192);
            SoftwareRasterizer.drawRectangleOutlineAlpha(1, 1, 638, 478, 0, 128);
            SoftwareRasterizer.drawRectangleOutlineAlpha(2, 2, 636, 476, 0, 64);
            if (IsaacRandom.field_j != null) {
              IsaacRandom.field_j.drawMenu((byte) 85);
            }
            if (this.field_R > 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16777215, this.field_R);
            }
            if (StripedProgressWidget.field_A > 0 &&
              DualLinkDequeIterator.field_i &&
              PendingClientRecord.field_k <= 0) {
              var6Lifetime1 = HuffmanTextDecoder.field_i + StripedProgressWidget.field_A / 50 + ConfirmedEmailAvailabilityValidator.field_o;
              FaceNormal.field_f.drawParagraph(var6Lifetime1, 32, -FaceNormal.field_f.field_N + 68, 575, 480, 0, 0, 1, 0, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var6Lifetime1, 32, 68 - FaceNormal.field_f.field_N, 576, 479, 0, 0, 1, 0, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var6Lifetime1, 32, -FaceNormal.field_f.field_N + 68, 576, 480, 16777215, -1, 1, 0, FaceNormal.field_f.field_N);
            }
            if (StripedProgressWidget.field_A > 0 &&
              DualLinkDequeIterator.field_i &&
              GameTickState.level >= 50) {
              var6Lifetime2 = TextFieldValidator.field_g + EmailLoginCredentials.field_g + StripedProgressWidget.field_A / 50 + ConfirmedEmailAvailabilityValidator.field_o;
              FaceNormal.field_f.drawParagraph(var6Lifetime2, 32, 68 - FaceNormal.field_f.field_N, 575, 480, 0, 0, 1, 0, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var6Lifetime2, 32, -FaceNormal.field_f.field_N + 68, 576, 479, 0, 0, 1, 0, FaceNormal.field_f.field_N);
              FaceNormal.field_f.drawParagraph(var6Lifetime2, 32, -FaceNormal.field_f.field_N + 68, 576, 480, 16777215, -1, 1, 0, FaceNormal.field_f.field_N);
            }
            var6_ref = (AchievementNotification) (EmailLoginCredentials.field_i.beginForward(-119));
            if (null != var6_ref) {
              var7Lifetime3 = this.field_I;
              if (var7Lifetime3 < 80) {
                var8Lifetime4 = 255 * var7Lifetime3 / 80;
                if (var20 != 0) {
                  if (var7Lifetime3 >= 230) {
                    var8Lifetime4 = (310 - var7Lifetime3) * 255 / 80;
                    var8Lifetime4 = 255;
                  } else {
                    var8Lifetime4 = 255;
                  }
                }
              } else {
                if (var7Lifetime3 >= 230) {
                  var8Lifetime4 = (310 - var7Lifetime3) * 255 / 80;
                  if (var20 != 0) {
                    var8Lifetime4 = 255;
                  }
                } else {
                  var8Lifetime4 = 255;
                }
              }
              var9Lifetime4 = 148;
              if (var8Lifetime4 < 0) {
                var8Lifetime4 = 0;
              }
              SoftwareRasterizer.fillRectangleAlpha(4, 353, -6 + var9Lifetime4, 123, 0, var8Lifetime4);
              if (var8Lifetime4 == 255) {
                MeshFaceMaterial.field_e[var6_ref.field_o].drawDownscaledAreaAveraged(-24 + var9Lifetime4 / 2, 369, 48, 48);
                GameFontResources.field_a.drawParagraph(NanoFrameTimer.field_e[var6_ref.field_o], 8, 425, var9Lifetime4 - 16, 56, 65535, -1, 1, 1, GameFontResources.field_a.field_N);
              }
              var5Lifetime1 = MembershipOfferArtwork.field_a;
              GameFontResources.field_a.drawCentred(var5Lifetime1, var9Lifetime4 / 2 + 1, 355, 0, -1);
              GameFontResources.field_a.drawCentred(var5Lifetime1, 1 + var9Lifetime4 / 2, 357, 0, -1);
              GameFontResources.field_a.drawCentred(var5Lifetime1, var9Lifetime4 / 2, 356, 0, -1);
              GameFontResources.field_a.drawCentred(var5Lifetime1, var9Lifetime4 / 2 + 2, 356, 0, -1);
              GameFontResources.field_a.drawCentred(var5Lifetime1, var9Lifetime4 / 2 + 1, 356, 16777215, -1);
            }
            if (PrimaryContactEntry.isSessionMenuActive((byte) -21)) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
              SoftwareRasterizer.fillRectangle(-(AccountFlowDefaults.getSessionMenuWidth((byte) 126) / 2) + 320 - 19, -16 - BoundedRandomAccessFile.getSessionMenuHeight((byte) -114) / 2 + 240 - 5, AccountFlowDefaults.getSessionMenuWidth((byte) 125) + 6 + 32, BoundedRandomAccessFile.getSessionMenuHeight((byte) 121) + 10 + 32, 0);
              IsaacRandom.configureAndDrawSessionMenuFrame(28, 256, 28, RadialSelectorWidget.field_P);
            }
            if (KeyCodeMap.field_b) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 150, 480, 0, 64);
              SoftwareRasterizer.drawRectangleOutline(0, 0, 150, 480, 16777215);
            }
            if (DefaultTextWidgetRenderer.startReconnectWindow(param0 ^ 20876) &&
              !PrimaryContactEntry.isSessionMenuActive((byte) -21)) {
              if (null != DualLinkDequeIterator.field_e) {
                stackIn_511_0 = true;
              } else {
                stackIn_511_0 = LoginCredentialKind.field_b;
              }
              ProxySocketConnector.drawDimmedDialogLayers(stackIn_511_0, -102);
            }
            if (null == DualLinkDequeIterator.field_e) {
              stackIn_516_0 = MenuSelectionState.field_j;
            } else {
              stackIn_516_0 = DualLinkDequeIterator.field_e;
            }
            RichTextLayout.drawRasterToCanvas((java.awt.Canvas) (stackIn_516_0), 0, 0, (byte) -73);
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2_ref), "stellarshard.TA(" + param0 + ')');
        }
    }

    public final int getTextureAlphaMode(byte param0, int param1) {
        RuntimeException var3 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -77) {
            this.clearClientResources((byte) -68);
          }
          stackIn_4_0 = 0;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var3), "stellarshard.C(" + param0 + ',' + param1 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize(11, true, "stellarshard");
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "stellarshard.init()");
        }
    }

    public stellarshard() {
        this.field_P = new int[]{384, 384, -384, -384, 384, 384, -384, -384};
        this.field_N = new int[]{384, -384, -384, 384, 384, -384, -384, 384};
        this.field_S = new int[]{384, 384, 384, 384, -384, -384, -384, -384};
        this.field_I = 0;
    }

    private final void openGameArchivesAndLoadText(int param0) {
        int var2_int = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (null != StrongObjectCacheEntry.field_G) {
            PendingByteArrayRequest.loadLocalizedGameText(StrongObjectCacheEntry.field_G, 26949);
            StrongObjectCacheEntry.field_G = null;
            RichTextWidget.resetFrameTimingHistory(-33);
          }
          LoginMethodPreference.field_a = ContentTransitionDialog.openStartupArchive(1, 1);
          QuickChatPhraseLoader.field_a = ContentTransitionDialog.openStartupArchive(1, 2);
          var2_int = 122 / ((-3 - param0) / 34);
          StarfieldTiles.field_b = ContentTransitionDialog.openStartupArchive(1, 3);
          PacketBuffer.field_n = ContentTransitionDialog.openStartupArchive(1, 4);
          MouseHandler.field_d = ContentTransitionDialog.openStartupArchive(1, 5);
          AchievementNotification.field_m = ContentTransitionDialog.openStartupArchive(1, 7);
          AccountCreationResultPanel.setMembershipResourceArchives(SpriteState.field_u, IndexedSpriteLoader.field_a, (byte) 118);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "stellarshard.GB(" + param0 + ')');
        }
    }

    static {
        field_U = new int[16];
        field_E = new LoginHandshakeStage();
    }
}
