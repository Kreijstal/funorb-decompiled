/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class NetworkGameClient extends GameAppletShell {
    private int field_r;
    String field_p;
    private int field_q;
    static KeyboardInput field_C;
    private int field_z;
    private boolean field_u;
    private int field_F;
    static boolean field_E;
    private int field_x;
    private boolean field_s;
    private long field_A;
    static MultiStateSpriteButton field_y;
    private boolean field_v;
    private int field_w;
    static RgbSprite field_D;
    static int[] field_B;
    static String field_t;

    private final void readAppletParameters(String param0, int param1, boolean param2, int param3, int param4) {
        boolean stackIn_10_1 = false;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var6 = null;
        RuntimeException var6_ref = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        String var10 = null;
        String var11 = null;
        try {
          try {
            if (!this.allowAppletStartup(-126)) {
              return;
            }
            this.field_p = this.getCodeBase().getHost();
            var11 = this.field_p.toLowerCase();
            if (!param2) {
              return;
            }
            stackIn_10_1 = (var11.equals("jagex.com")) || (var11.endsWith(".jagex.com"));
            this.field_u = stackIn_10_1;
            this.field_z = Integer.parseInt(this.getParameter("gameport1"));
            this.field_F = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_r = Integer.parseInt(var7);
            }
            this.field_w = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_A = Long.parseLong(this.getParameter("instanceid"));
            this.field_s = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_x = Integer.parseInt(var8);
            }
            if (this.field_x >= 5) {
              this.field_x = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_q = Integer.parseInt(var9);
            }
            DungeonBuilderInterfaceSupport.field_d = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet(32, (byte) 107, param0, param4, param1, param3, this.field_w);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            LogoMeshMaterial.reportClientError((Throwable) ((Object) var6), 1, (String) null);
            this.showErrorPage((byte) -112, "crash");
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var6_ref;
          stackIn_27_1 = new StringBuilder().append("in.Q(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final void updateLoginFlow(byte param0) {
        int discarded$0 = 0;
        int discarded$1 = 0;
        boolean stackIn_4_1 = false;
        boolean stackIn_5_2 = false;
        int var3;
        var3 = DungeonAssault.field_K;
        if (param0 != 2) {
          return;
        }
        if (!AccountServiceResult.isClientAndArchiveStartupReady(22084)) {
          if (CheckboxRenderer.field_c >= 10) {
            if (!TextLayout.hasStartupLogoAnimationFinished(true)) {
              SecondaryNodeDeque.advanceStartupLogoFrame(-128);
            } else {
              if (AccountNameAvailabilityValidator.field_n != 0) {
                AccountCreationFlow.processAccountDialogInput(CombatState.field_r, param0 + 119);
              } else {
                discarded$0 = this.processAccountUiActions(false, false, false);
              }
            }
          }
        } else {
          stackIn_4_1 = false;
          stackIn_5_2 = (null != RegistrationAgreementPane.field_R);
          discarded$1 = this.processAccountUiActions(stackIn_4_1, stackIn_5_2, false);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_C = null;
        field_t = null;
        field_D = null;
        field_y = null;
        field_B = null;
        if (param0 != -1) {
          NetworkGameClient.clearStaticReferences(-36);
        }
    }

    final static int countSetBits(int param0, int param1) {
        param0 = (1431655765 & param0 >>> 1) + (param0 & 1431655765);
        if (param1 != 8) {
          NetworkGameClient.clearStaticReferences(-51);
        }
        param0 = (param0 >>> 2 & -1288490189) + (param0 & 858993459);
        param0 = param0 + (param0 >>> 4) & 252645135;
        param0 = param0 + (param0 >>> 8);
        param0 = param0 + (param0 >>> 16);
        return 255 & param0;
    }

    final int pollAccountUiActions(byte param0, boolean param1) {
        int discarded$0 = 0;
        if (param0 != 82) {
          discarded$0 = this.attemptReconnect(12);
        }
        return this.processAccountUiActions(false, param1, true);
    }

    final void initializeFramework(boolean param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        IncomingGamePacketState.field_d = this.field_x;
        MenuSelectionInput.selectLocalizedLoadingText(IncomingGamePacketState.field_d, -5);
        IntrusiveDequeCursor.initializeClientConnectionState(param1, 5000, this.field_A, this.field_z, this.field_p, this.field_w, IncomingGamePacketState.field_d, this.field_F, this.field_r, this.field_s, param6, param0, (byte) -27, SavedRasterState.field_A);
        StateStyledWidget.initializeArchiveServices(this.field_r, this.field_F, -69, this.field_z, this.field_p, IncomingGamePacketState.field_d, this.field_w, param1, SavedRasterState.field_A);
        MeshPriorityBucketSupport.initializePunctuationKeyMappings(param6 ^ 5031);
        ViewportSizingController.field_j = RaidRankingsRequest.createMouseWheelInput((byte) 109);
        GzipDecompressor.attachCanvasInputListeners(AwtRasterBuffer.field_h, (byte) -126);
        MouseInput.field_a = param5;
        StartupArchiveIndex.field_a = param7;
        RichTextWidget.field_P = param2;
        RaidRankingsRequest.field_m = param3;
        GameSocketState.field_h = param4;
        this.initializePacketLengths((byte) 68);
        UsernameLoginCredentials.checkStartupGuard((byte) -110);
    }

    final int reconnectAndResendRequests(byte param0) {
        int discarded$0 = 0;
        int var2 = this.attemptReconnect(11);
        if (param0 < 86) {
          discarded$0 = this.attemptReconnect(-68);
        }
        if (var2 == 0 ||
          var2 == 1) {
          if (CombatState.field_w[1]) {
            DungeonBuilderInterfaceSupport.resendQueuedGameServiceRequests(2, (byte) -50);
          }
          if (CombatState.field_w[2]) {
            ScaledAnimationFrameCache.resendPendingHighscoreRequests((byte) -93, 3);
          }
          if (CombatState.field_w[3]) {
            DirectByteStorage.resendPendingAchievementRequests((byte) 127, 4);
          }
          if (CombatState.field_w[4]) {
            ProgressRequestSupport.resendPendingProgressRequests(true, 5);
          }
          if (CombatState.field_w[5]) {
            WhirlpoolHasher.resendQueuedBinaryServiceRequests(8, 6);
          }
          if (CombatState.field_w[6]) {
            CrossfadingMidiPcmStream.resendRaidRankingsLookups(7, (byte) -112);
          }
          if (CombatState.field_w[8]) {
            RaiderSelectionWidget.initializeReflectionRequestQueue(-59);
          }
        }
        return var2;
    }

    private final void initializePacketLengths(byte param0) {
        CachedResourceArchiveFactory.field_c[2] = -2;
        CachedResourceArchiveFactory.field_c[13] = -1;
        CachedResourceArchiveFactory.field_c[5] = -1;
        CachedResourceArchiveFactory.field_c[7] = -1;
        CachedResourceArchiveFactory.field_c[11] = -1;
        CachedResourceArchiveFactory.field_c[10] = -1;
        CachedResourceArchiveFactory.field_c[12] = -1;
        CachedResourceArchiveFactory.field_c[16] = -1;
        CachedResourceArchiveFactory.field_c[1] = 16;
        CachedResourceArchiveFactory.field_c[9] = -1;
        CachedResourceArchiveFactory.field_c[18] = 1;
        if (param0 != 68) {
          this.field_A = -61L;
        }
        CachedResourceArchiveFactory.field_c[17] = -1;
        CachedResourceArchiveFactory.field_c[8] = -2;
        CachedResourceArchiveFactory.field_c[6] = -2;
        CachedResourceArchiveFactory.field_c[3] = -1;
        CachedResourceArchiveFactory.field_c[4] = -1;
    }

    final static void drawClippedDottedRectangle(int param0, int param1, int param2, int param3, int param4) {
        int stackIn_4_0 = 0;
        int stackIn_7_0 = 0;
        int stackIn_10_0 = 0;
        int stackIn_13_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        int var12Lifetime3;
        var13 = DungeonAssault.field_K;
        try {
          var5_int = param2 + param0;
          var6 = param3 + param1;
          if (SoftwareRasterizer.field_j >= param0) {
            stackIn_4_0 = SoftwareRasterizer.field_j;
          } else {
            stackIn_4_0 = param0;
          }
          var7 = stackIn_4_0;
          if (param3 > SoftwareRasterizer.field_f) {
            stackIn_7_0 = param3;
          } else {
            stackIn_7_0 = SoftwareRasterizer.field_f;
          }
          var8 = stackIn_7_0;
          if (SoftwareRasterizer.field_h > var5_int) {
            stackIn_10_0 = var5_int;
          } else {
            stackIn_10_0 = SoftwareRasterizer.field_h;
          }
          var9 = stackIn_10_0;
          if (var6 >= SoftwareRasterizer.field_e) {
            stackIn_13_0 = SoftwareRasterizer.field_e;
          } else {
            stackIn_13_0 = var6;
          }
          var10 = stackIn_13_0;
          if (SoftwareRasterizer.field_j <= param0 &&
            SoftwareRasterizer.field_h > param0) {
            var11 = var8 * SoftwareRasterizer.field_i + param0;
            var12 = var10 + (1 - var8) >> 1;
            while (true) {
              var12--;
              if (0 > var12) {
                break;
              }
              SoftwareRasterizer.field_b[var11] = 16777215;
              var11 = var11 + 2 * SoftwareRasterizer.field_i;
            }
          }
          if (param4 != 1) {
            return;
          }
          if (SoftwareRasterizer.field_f <= param3 &&
            SoftwareRasterizer.field_e > var6) {
            var11Lifetime1 = param3 * SoftwareRasterizer.field_i + var7;
            var12Lifetime1 = -var7 + 1 + var9 >> 1;
            while (true) {
              var12Lifetime1--;
              if (var12Lifetime1 < 0) {
                break;
              }
              SoftwareRasterizer.field_b[var11Lifetime1] = 16777215;
              var11Lifetime1 += 2;
            }
          }
          if (SoftwareRasterizer.field_j <= var5_int &&
            var5_int < SoftwareRasterizer.field_h) {
            var11Lifetime2 = (var8 + (1 & var5_int - param0)) * SoftwareRasterizer.field_i + var5_int;
            var12Lifetime2 = var10 + 1 - var8 >> 1;
            while (true) {
              var12Lifetime2--;
              if (var12Lifetime2 < 0) {
                break;
              }
              SoftwareRasterizer.field_b[var11Lifetime2] = 16777215;
              var11Lifetime2 = var11Lifetime2 + 2 * SoftwareRasterizer.field_i;
            }
          }
          if (SoftwareRasterizer.field_f <= param3 &&
            SoftwareRasterizer.field_e > var6) {
            var11Lifetime3 = var7 + var6 * SoftwareRasterizer.field_i + (-param3 + var6 & 1);
            var12Lifetime3 = -var7 + (var9 + 1) >> 1;
            while (true) {
              var12Lifetime3--;
              if (var12Lifetime3 < 0) {
                return;
              }
              SoftwareRasterizer.field_b[var11Lifetime3] = 16777215;
              var11Lifetime3 += 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) var5), "in.FA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    final void dispatchCommonPacket(boolean param0) {
        boolean stackIn_32_0 = false;
        int var2;
        ChatMessage var3;
        int var4;
        var4 = DungeonAssault.field_K;
        var2 = IncomingGamePacketState.field_c;
        if (var2 < 64 &&
          CombatState.field_w[var2]) {
          if (!param0) {
            this.field_s = false;
          }
          if (0 == var2) {
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              HighscoreServiceReplies.handleHighscoreServiceReply(30592);
            } else {
              if (var2 != 3) {
                if (var2 != 4) {
                  if (var2 != 5) {
                    if (6 == var2) {
                      GlowingOrbAnimation.handleRaidRankingsLookupReply(19664);
                    } else {
                      if (var2 != 7) {
                        if (var2 != 8) {
                          if (var2 != 16) {
                            if (var2 != 11 &&
                              var2 != 12) {
                              if (var2 == 13) {
                                SaveChangesDialog.handleContactListUpdate((byte) 123);
                                return;
                              }
                              if (17 == var2) {
                                this.handleOpenUrlPacket(-28859);
                                return;
                              }
                              if (18 == var2) {
                                HostedAppletResources.readLoginFlagResetPacket(16777215);
                                return;
                              }
                              LogoMeshMaterial.reportClientError((Throwable) null, 1, "MGS1: " + ResizableModalDialog.formatGamePacketDiagnostics(192));
                              AsyncUrlDownload.closeGameSocket(124);
                              return;
                            }
                            stackIn_32_0 = (var2 == 12);
                            var3 = DungeonLocalizationResources.decodeChatMessage(stackIn_32_0, (byte) 118);
                            ClientSocialListSupport.appendUniqueChatMessage(var3, (byte) 116);
                          } else {
                            RaiderRecruitmentScreen.readLocalDisplayNamePacket((byte) 59);
                          }
                        } else {
                          Raider.queueReflectionCheck(-5, IntHashTable.field_c, SavedRasterState.field_A, AchievementDisplayState.field_b);
                        }
                      } else {
                        this.readSessionCookieUpdate(8);
                      }
                    }
                  } else {
                    EditableTextField.handleBinaryServiceReply(-5705);
                  }
                } else {
                  BufferedRandomAccessFile.handleProgressServiceReply(!param0);
                }
              } else {
                DungeonConfirmationDialog.handleAchievementServiceReply(126);
              }
            }
          } else {
            IndexedParticleEmitter.consumeGameServiceReply(72);
          }
          return;
        }
        LogoMeshMaterial.reportClientError((Throwable) null, 1, "MGS2: " + ResizableModalDialog.formatGamePacketDiagnostics(192));
        AsyncUrlDownload.closeGameSocket(-48);
    }

    private final void handleOpenUrlPacket(int param0) {
        if (param0 != -28859) {
          this.reconnectAndResendRequests((byte) 39);
        }
        int var2 = IntHashTable.field_c.readUnsignedByte(true);
        int var3 = (var2 & 1) != 0 ? 1 : 0;
        int var4 = AchievementDisplayState.field_b - 1;
        byte[] var5 = new byte[var4];
        IntHashTable.field_c.readCipheredBytes(0, (byte) 95, var4, var5);
        ReflectionCheckRequest.openExternalUrl((byte) 121, var3 != 0, DebouncedFieldValidator.getActiveApplet(true), IntrusiveDequeCursor.decodeCp1252Bytes(var5, false));
    }

    private final int processAccountUiActions(boolean param0, boolean param1, boolean param2) {
        try {
          int discarded$0 = 0;
          boolean stackIn_7_0 = false;
          LoginIdentifier stackIn_7_1 = null;
          boolean stackIn_8_2 = false;
          int stackIn_47_0 = 0;
          boolean stackIn_48_1 = false;
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5_int = 0;
          Exception var5 = null;
          String var7 = null;
          int var8 = 0;
          String var9 = null;
          String var10 = null;
          Boolean var11 = null;
          PacketBuffer var12 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = DungeonAssault.field_K;
          if (param0) {
            discarded$0 = this.processAccountUiActions(false, false, false);
          }
          var4 = DungeonSoundEffectPlayback.getAccountOverlayMode(16711680, IncomingGamePacketState.field_d, param1, CombatState.field_r);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            stackIn_7_0 = param0;
            stackIn_7_1 = SectorCacheStore.getRememberedAccountIdentifier((byte) -120);
            stackIn_8_2 = (param0) ? false : true;
            var5_int = TriangleMesh.pollAccountIdentifierValidation(stackIn_7_0, stackIn_7_1, MembershipBenefitsResources.getAccountEmailIdentifier(stackIn_8_2));
            if (-1 != var5_int) {
              AccountNameResponses.handleAccountNameResponse(SocketArchiveNetworkClient.field_v, DungeonMaskArtwork.field_c, var5_int, -15);
              DungeonMaskArtwork.field_c = null;
              SocketArchiveNetworkClient.field_v = null;
            }
            var11 = WidgetTransitionPhase.takeAccountEmailValidationResult((byte) 92);
            if (var11 != null) {
              ColoredTextLineSupport.applyAccountEmailValidationResult(-99, var11.booleanValue());
            }
          }
          if (var4 == 2) {
            var5_intLifetime1 = EmailFormatValidator.pollAccountCreationRequest(this.field_q, TutorialScrollResources.getAccountRegistrationAge(-87), SocketArchiveNetworkClient.hasOptedInToAccountEmails((byte) -73), NetworkArchiveRequest.getActiveAccountPassword(7142), EmailLoginCredentials.getAccountUsername(-29455), 57, DiskArchiveRequest.getAccountEmailInput((byte) 57));
            if (-1 != var5_intLifetime1) {
              FrameTimer.handleAccountCreationResponse(var5_intLifetime1, 29120, DungeonMaskArtwork.field_c, SocketArchiveNetworkClient.field_v);
              SocketArchiveNetworkClient.field_v = null;
              DungeonMaskArtwork.field_c = null;
            }
          }
          if (3 == var4) {
            if (DungeonProfileState.field_c != -1 &&
              DungeonProfileState.field_c != 0) {
              DungeonProfileState.field_c = -1;
              DungeonTooltip.resetArchiveConnectionCounters((byte) -54);
            }
            if (param2) {
              DefaultTextWidgetRenderer.field_c = false;
            } else {
              var5_intLifetime2 = RichTextWidget.pollGameLoginHandshake(this.field_u, NetworkArchiveRequest.getActiveAccountPassword(7142), 106, this.field_q, false, EmailLoginCredentials.getAccountUsername(-29455));
              if (var5_intLifetime2 != -1) {
                if (var5_intLifetime2 == 0) {
                  IntrusiveNode.field_g = MusicPatchPcmStream.field_s;
                  ArchiveLoadStep.finishLoginProgressDialog((byte) -97);
                  AccountNameAvailabilityValidator.field_n = 10;
                  AsyncUrlDownload.field_l = false;
                } else {
                  QuickChatPhraseDefinition.handleGameLoginResult(var5_intLifetime2, true, SocketArchiveNetworkClient.field_v);
                  SocketArchiveNetworkClient.field_v = null;
                }
              }
            }
          }
          if (4 == var4) {
            if (!DungeonPreviewSelection.field_g) {
              AsyncUrlDownload.field_l = true;
              AccountNameAvailabilityValidator.field_n = 10;
            } else {
              VerticalScrollbar.clearAppletSessionAndReload(5189, DebouncedFieldValidator.getActiveApplet(true));
            }
          }
          if (var4 == 5) {
            WeightedLruCache.openQuitPage((byte) -37, DebouncedFieldValidator.getActiveApplet(true));
          }
          if (6 == var4 &&
            MenuTextAndBackdropSupport.field_b) {
            AccountNameAvailabilityValidator.field_n = 10;
          }
          if (var4 == 7) {
            AppletSessionContext.openServerListPage(123, DebouncedFieldValidator.getActiveApplet(true));
          }
          if (8 == var4) {
            stackIn_47_0 = 5189;
            stackIn_48_1 = (param0) ? false : true;
            VerticalScrollbar.clearAppletSessionAndReload(stackIn_47_0, DebouncedFieldValidator.getActiveApplet(stackIn_48_1));
          }
          if (9 == var4) {
            ArchiveChecksumSupport.openSupportPage(DebouncedFieldValidator.getActiveApplet(true), false);
          }
          if (10 == var4) {
            DungeonRoomType.field_B.writeCipheredByte((byte) -90, 17);
          }
          if (var4 == 11) {
            RaidPartySelectionDialog.reloadAppletPage(84, DebouncedFieldValidator.getActiveApplet(true));
          }
          if (var4 == 12) {
            ReflectionCheckRequest.openAppletRelativeUrl(DeferredGamePacket.getRequestedPolicyPage(-21), DebouncedFieldValidator.getActiveApplet(true), (byte) 94);
          }
          if (13 == var4) {
            try {
              if (null == LoginCredentials.field_i) {
                LoginCredentials.field_i = new AsyncUrlDownload(SavedRasterState.field_A, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (LoginCredentials.field_i.pollDownloadCompletion(34)) {
                var12 = LoginCredentials.field_i.getDownloadedPacket(3);
                if (var12 == null) {
                  var9 = (String) null;
                  AccountRegistrationPanel.handleCountryListDownload(15, (String) null);
                } else {
                  var7 = MidiNoteMask.decodeCp1252String((byte) -24, var12.payload, var12.position, 0);
                  AccountRegistrationPanel.handleCountryListDownload(15, var7);
                }
                LoginCredentials.field_i = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              LogoMeshMaterial.reportClientError((Throwable) ((Object) var5), 1, "S1");
              var10 = (String) null;
              AccountRegistrationPanel.handleCountryListDownload(15, (String) null);
              LoginCredentials.field_i = null;
            }
          }
          if (var4 == 15) {
            AccountNameAvailabilityValidator.field_n = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (17 != var4) {
            return 0;
          }
          return 2;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void readSessionCookieUpdate(int param0) {
        if (param0 != 8) {
          return;
        }
        String var2 = WeightedLruCache.readIncomingString(-96);
        LogoMeshMaterial.writeAppletSessionCookie(DebouncedFieldValidator.getActiveApplet(true), 31500, var2);
    }

    final void startWithDefaultSize(int param0, String param1, int param2) {
        if (param2 != 0) {
          return;
        }
        try {
          this.readAppletParameters(param1, 640, true, param0, 480);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "in.W(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    protected NetworkGameClient() {
    }

    final void serviceFramework(boolean param0, byte param1) {
        int stackIn_26_0 = 0;
        int stackIn_102_0 = 0;
        boolean stackIn_103_1 = false;
        String stackIn_105_2 = null;
        boolean stackIn_106_3;
        int stackIn_135_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = DungeonAssault.field_K;
        if (null != CachedSpriteReference.field_c) {
          if (RegistrationAgreementPane.field_R == null) {
            var6 = DisplayNameValidationSupport.getActiveCanvasHost(0);
            var4 = var6.getSize();
            CachedSpriteReference.field_c.setRequestedSize(var4.height, true, var4.width);
          }
          CachedSpriteReference.field_c.updateViewport(6731);
        }
        GrowableIntArray.consumeKeyboardQueue(94);
        SocialListConnectionState.snapshotPointerInput(param1 + 74);
        if (param1 != -74) {
          this.field_q = -128;
        }
        if (!DeferredGamePacket.shouldDrawStartupScreen((byte) -116) &&
          AccountNameAvailabilityValidator.field_n != 11) {
          RoomConstructionOptionWidget.processLoadingDialogInput(-30208);
        }
        if (ViewportSizingController.field_j != null) {
          CombatState.field_r = ViewportSizingController.field_j.pollRotation(6);
        }
        if (SecondaryNodeDeque.hasAuthenticatedGameSocket((byte) -120)) {
          var3 = 1200 * WeightedLruCache.getClientTicksPerSecond(1);
          if (this.field_v ||
            !(DungeonGridDimensions.getKeyboardIdleTicks((byte) 31) <= var3) &&
            !(var3 >= ClientScreenTransitionState.getMouseIdleTicks((byte) 106))) {
            this.field_v = false;
            AsyncUrlDownload.closeGameSocket(122);
            TextLayout.showLoginAfterConnectionReset(param1 + 73);
            QuickChatPhraseDefinition.handleGameLoginResult(2, true, ResizableModalDialog.field_V);
            DelegatingCanvas.checkLoginNoticeGuard((byte) -105);
            DefaultTextWidgetRenderer.field_c = true;
            EmailValidationError.field_a = 15000L + DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
          }
        }
        if (DungeonProfileState.field_c == -1 ||
          DungeonProfileState.field_c == 0) {
          stackIn_26_0 = (DungeonProfileState.field_c != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_26_0;
          DungeonProfileState.field_c = MainMenuTitleArtwork.pollStartupArchiveNetwork((byte) 70);
          if (var3Lifetime1 != 0 &&
            0 == DungeonProfileState.field_c &&
            11 == AccountNameAvailabilityValidator.field_n &&
            !ClientSceneResources.canAttemptAutomaticReconnect(param1 - 7)) {
            ArchiveLoadStep.finishLoginProgressDialog((byte) -97);
          }
          if (DungeonProfileState.field_c != -1 &&
            DungeonProfileState.field_c != 0) {
            EmailValidationError.field_a = 15000L + DungeonAssetInitialization.correctedCurrentTimeMillis(param1 ^ 2526);
          }
        }
        if (-1 != DungeonProfileState.field_c &&
          DungeonProfileState.field_c != 0) {
          if (10 <= CheckboxRenderer.field_c) {
            if (AccountNameAvailabilityValidator.field_n >= 10) {
              TextLayout.showLoginAfterConnectionReset(param1 + 73);
              if (3 != DungeonProfileState.field_c) {
                if (DungeonProfileState.field_c == 4) {
                  QuickChatPhraseDefinition.handleGameLoginResult(256, true, OverheadDungeonViewport.field_e);
                } else {
                  if (DungeonProfileState.field_c == 2) {
                    QuickChatPhraseDefinition.handleGameLoginResult(256, true, ChatHistory.field_b);
                  } else {
                    if (DungeonProfileState.field_c != 5) {
                      QuickChatPhraseDefinition.handleGameLoginResult(256, true, ClientException.field_b);
                    } else {
                      QuickChatPhraseDefinition.handleGameLoginResult(5, true, ScrollableWidgetContainer.field_W);
                    }
                  }
                }
              } else {
                QuickChatPhraseDefinition.handleGameLoginResult(256, true, InteractiveWidget.field_D);
              }
              DefaultTextWidgetRenderer.field_c = true;
            }
          } else {
            if (3 == DungeonProfileState.field_c) {
              this.showErrorPage((byte) -112, "js5crc");
            } else {
              if (DungeonProfileState.field_c == 4) {
                this.showErrorPage((byte) -112, "js5io");
              } else {
                if (2 != DungeonProfileState.field_c) {
                  if (DungeonProfileState.field_c != 5) {
                    this.showErrorPage((byte) -112, "js5connect");
                  } else {
                    this.showErrorPage((byte) -112, "outofdate");
                  }
                } else {
                  this.showErrorPage((byte) -112, "js5connect_full");
                }
              }
            }
          }
        }
        if ((DungeonProfileState.field_c != -1 &&
          0 != DungeonProfileState.field_c ||
          ClientSceneResources.canAttemptAutomaticReconnect(param1 - 43)) &&
          DungeonAssetInitialization.correctedCurrentTimeMillis(param1 - 2382) >= EmailValidationError.field_a) {
          DefaultTextWidgetRenderer.field_c = false;
          if (DungeonProfileState.field_c != -1 &&
            0 != DungeonProfileState.field_c) {
            DungeonProfileState.field_c = -1;
            DungeonTooltip.resetArchiveConnectionCounters((byte) -124);
          }
        }
        if (DungeonProfileState.field_c == 0 &&
          !ClientSceneResources.canAttemptAutomaticReconnect(-125)) {
          RaiderTypeImageButton.field_O = false;
        }
        if (0 == CheckboxRenderer.field_c &&
          SectorCacheStore.pollStartupArchiveLoads(255)) {
          CheckboxRenderer.field_c = 1;
        }
        if (CheckboxRenderer.field_c == 1) {
          if (IncomingGamePacketState.field_d != 0) {
            GuestPlayConfirmationForm.field_U = MidiNoteMask.openStandardResourceArchive(MouseInput.field_a, (byte) 34);
          }
          InstructionsScreen.field_u = RaidPartySelectionState.openStartupResourceArchive(false, true, StartupArchiveIndex.field_a, (byte) -31, 1);
          GameAppletShell.field_b = RaidPartySelectionState.openStartupResourceArchive(false, true, RaidRankingsRequest.field_m, (byte) -31, 1);
          DungeonGridDimensions.field_b = RaidPartySelectionState.openStartupResourceArchive(false, true, GameSocketState.field_h, (byte) -31, 1);
          CheckboxRenderer.field_c = 2;
          DungeonRoomDefinitions.field_c = GameAppletShell.field_b;
          StripedProgressWidget.field_I = InstructionsScreen.field_u;
        }
        if (CheckboxRenderer.field_c == 2) {
          if (null != GuestPlayConfirmationForm.field_U &&
            GuestPlayConfirmationForm.field_U.ensureIndexLoaded(param1 - 14280)) {
            if (GuestPlayConfirmationForm.field_U.hasGroupName("", param1 ^ -74)) {
              if (GuestPlayConfirmationForm.field_U.tryLoadGroupByName(false, "")) {
                ValidationStatusIcon.loadSharedInterfaceText(param1 ^ 27014, GuestPlayConfirmationForm.field_U);
                GuestPlayConfirmationForm.field_U = null;
                QuickChatPhraseDefinition.resetFrameTimingHistory(0);
              }
            } else {
              GuestPlayConfirmationForm.field_U = null;
            }
          }
          if (GuestPlayConfirmationForm.field_U == null) {
            CheckboxRenderer.field_c = 3;
          }
        }
        if (CheckboxRenderer.field_c == 3 &&
          DelegatingCanvas.areStartupUiAssetsReady(GameAppletShell.field_b, DungeonGridDimensions.field_b, (byte) 61, InstructionsScreen.field_u) &&
          ScaledAnimationFrameCache.tryLoadAllArchiveGroups(-43, DungeonGridDimensions.field_b)) {
          ClientSocialListSupport.clearSharedFrameReferences(false);
          MenuFrameState.checkMenuInitializationGuard(112);
          IsometricDungeonViewport.field_e = RenownRankingsScreen.field_t;
          MenuTextAndBackdropSupport.field_b = false;
          RaiderDefinition.initializeGameUiAssets(param1 ^ -8099, InstructionsScreen.field_u, DungeonGridDimensions.field_b, DungeonPreviewSelection.field_g, GameAppletShell.field_b);
          if (DungeonWidgetContainer.field_D ||
            null != DungeonMusicAndMenuResources.field_d) {
            stackIn_102_0 = 8192;
            stackIn_103_1 = !(DungeonWidgetContainer.field_D);
            stackIn_105_2 = DungeonMusicAndMenuResources.field_d;
            stackIn_106_3 = !(DungeonWidgetContainer.field_D);
            BufferedRandomAccessFile.openAccountLoginDialog(stackIn_102_0, stackIn_103_1, stackIn_105_2, stackIn_106_3);
          }
          if (DungeonBuilderInterfaceSupport.field_d) {
            DungeonAssetInitialization.openLoadingProgressOverlay(4);
          }
          if (ArchiveSourceManager.field_c == null) {
            ArchiveSourceManager.field_c = WidgetTransitionPhase.getGlobalAudioMixer((byte) 127);
            DualLinkHashTable.field_g = EmailValidationError.getEffectAudioBufferSize((byte) -97);
          }
          ResourceArchive.initializeLogoAnimation((byte) -96, DungeonGridDimensions.field_b, ArchiveSourceManager.field_c, DualLinkHashTable.field_g);
          DungeonGridDimensions.field_b = null;
          InstructionsScreen.field_u = null;
          GameAppletShell.field_b = null;
          DungeonRoomPreviewState.checkAppletUsernameParameter((java.applet.Applet) (this), (byte) 89);
          QuickChatPhraseDefinition.resetFrameTimingHistory(0);
          CheckboxRenderer.field_c = 10;
        }
        if (CheckboxRenderer.field_c == 10) {
          if (IncomingGamePacketState.field_d != 0) {
            PacketBuffer.field_k = MidiNoteMask.openStandardResourceArchive(RichTextWidget.field_P, (byte) 34);
          }
          CheckboxRenderer.field_c = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (CheckboxRenderer.field_c == 11) {
          if (null != PacketBuffer.field_k && (!PacketBuffer.field_k.ensureIndexLoaded(-14354) ||
            !PacketBuffer.field_k.tryLoadAllGroups((byte) 59))) {
            SocketArchiveNetworkClient.setLoadingStatus(10, 0.0f, MasteryOrbWidget.formatArchiveLoadingStatus(DisplayMode.field_c, PacketBuffer.field_k, PacketBuffer.field_r, (byte) -125));
            decompiledFrameRemainder0 = false;
          }
          else {
            DungeonPreviewSelection.field_i = true;
            CheckboxRenderer.field_c = 12;
          }
        }
        if (CheckboxRenderer.field_c == 12 &&
          !DungeonPreviewSelection.field_i) {
          CheckboxRenderer.field_c = 13;
        }
        if (CheckboxRenderer.field_c == 13) {
          var3Lifetime2 = 1;
          if (MatchingFieldValidator.field_s != null) {
            stackIn_135_0 = (!MatchingFieldValidator.field_s.pollRequiredArchives(false)) ? 0 : 1;
            var3Lifetime2 = stackIn_135_0;
            SocketArchiveNetworkClient.setLoadingStatus(10, MatchingFieldValidator.field_s.field_j, MatchingFieldValidator.field_s.field_b);
          }
          if (var3Lifetime2 != 0) {
            CheckboxRenderer.field_c = 20;
          }
        }
        if (!param0 &&
          FixedPointVector3.field_a) {
          VerticalScrollbar.detachCanvasInputListeners(AwtRasterBuffer.field_h, -32);
          this.recreateGameCanvas((byte) 121);
          GzipDecompressor.attachCanvasInputListeners(AwtRasterBuffer.field_h, (byte) -124);
        }
        if (CombatState.field_w[8]) {
          GameRequestBuffers.sendReadyReflectionCheckReplies(12841);
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        if (param0 != 11) {
          return 24;
        }
        if (this.field_i) {
          return -1;
        }
        if (!ClientSceneResources.canAttemptAutomaticReconnect(-118)) {
          return -1;
        }
        if (DefaultTextWidgetRenderer.field_c) {
          return -1;
        }
        var2 = RichTextWidget.pollGameLoginHandshake(this.field_u, NetworkArchiveRequest.getActiveAccountPassword(7142), 116, this.field_q, true, EmailLoginCredentials.getAccountUsername(-29455));
        if (var2 == -1) {
          return -1;
        }
        if (0 != var2 &&
          var2 != 1) {
          if (!EditableTextField.field_P) {
            this.showErrorPage((byte) -112, "reconnect");
          }
          TextLayout.showLoginAfterConnectionReset(-1);
          QuickChatPhraseDefinition.handleGameLoginResult(var2, true, SocketArchiveNetworkClient.field_v);
          DefaultTextWidgetRenderer.field_c = true;
          EmailValidationError.field_a = 15000L + DungeonAssetInitialization.correctedCurrentTimeMillis(-2456);
          return var2;
        }
        if (AccountNameAvailabilityValidator.field_n == 11 &&
          DungeonProfileState.field_c == 0) {
          ArchiveLoadStep.finishLoginProgressDialog((byte) -97);
        }
        return var2;
    }

    final void enableDefaultPacketHandlers(boolean param0, byte param1) {
        CombatState.field_w[16] = true;
        if (param1 >= -33) {
          this.field_F = 36;
        }
        CombatState.field_w[7] = true;
        CombatState.field_w[18] = true;
        CombatState.field_w[3] = true;
        CombatState.field_w[8] = param0;
        CombatState.field_w[17] = true;
        CombatState.field_w[0] = true;
    }

    static {
        field_C = new KeyboardInput();
        field_B = new int[]{2, 13, 14, 8, 28, 7, 11};
        field_t = "Nimble even by the standards of his dexterous race, the saurus slink can dodge traps and attacks with equal ease.";
    }
}
