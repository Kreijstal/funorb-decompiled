/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameApplet extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static GameScreen[] screens;
    static String field_a;
    static boolean field_p;
    static int field_o;
    private static int field_j;
    static int[] field_e;
    static AccountRegistrationPanel field_n;
    static BitmapFont field_f;
    boolean field_g;
    public static int field_k;
    public static boolean field_l;
    public static boolean field_d;
    public static boolean field_b;
    public static int field_c;
    public static boolean field_m;
    public static boolean field_h;

    final synchronized void recreateGameCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = TorChallenge.field_F ? 1 : 0;
        try {
          if (param0 >= -61) {
            field_o = -101;
          }
          if (LabeledWidgetContainer.field_P != null) {
            LabeledWidgetContainer.field_P.removeFocusListener((java.awt.event.FocusListener) (this));
            LabeledWidgetContainer.field_P.getParent().setBackground(java.awt.Color.black);
            LabeledWidgetContainer.field_P.getParent().remove((java.awt.Component) ((Object) LabeledWidgetContainer.field_P));
          }
          boolean decompiledFrameRemainder0 = true;
          if (null == FrameTimingAndBossAssets.field_d) {
            if (AppletAndFullscreenState.field_b != null) {
              var2 = AppletAndFullscreenState.field_b;
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (AccountAndRankingSupport.field_g != null) {
                var2 = AccountAndRankingSupport.field_g;
                if (var4 != 0) {
                  var2 = GameKeyHandler.field_c;
                  var2 = FrameTimingAndBossAssets.field_d;
                }
              } else {
                var2 = GameKeyHandler.field_c;
                if (var4 != 0) {
                  var2 = FrameTimingAndBossAssets.field_d;
                }
              }
            }
          } else {
            var2 = FrameTimingAndBossAssets.field_d;
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          LabeledWidgetContainer.field_P = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) LabeledWidgetContainer.field_P));
          LabeledWidgetContainer.field_P.setSize(LoopingSoundAndInputSupport.field_c, SocketArchiveNetworkClient.field_v);
          LabeledWidgetContainer.field_P.setVisible(true);
          if (var2 == AppletAndFullscreenState.field_b) {
            var3 = AppletAndFullscreenState.field_b.getInsets();
            LabeledWidgetContainer.field_P.setLocation(TowerSceneRenderer.field_g + var3.left, DefaultTextWidgetRenderer.field_d + var3.top);
            if (var4 != 0) {
              LabeledWidgetContainer.field_P.setLocation(TowerSceneRenderer.field_g, DefaultTextWidgetRenderer.field_d);
            }
          } else {
            LabeledWidgetContainer.field_P.setLocation(TowerSceneRenderer.field_g, DefaultTextWidgetRenderer.field_d);
          }
          LabeledWidgetContainer.field_P.addFocusListener((java.awt.event.FocusListener) (this));
          LabeledWidgetContainer.field_P.requestFocus();
          LoadingDialogAndSpriteEffects.field_a = true;
          GrowableIntArray.field_d = true;
          WeightedLruCache.field_f = true;
          LoadingStatusAndSavePackets.field_c = false;
          CheckboxWidget.field_R = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) (var2), "ug.V(" + param0 + ')');
        }
    }

    final static void onGameSocketIdleTimeout(int param0) {
        try {
          if (param0 != -13) {
            GameApplet.blendHalfRgbScanline(-72, (byte) 117, (int[]) null, -82, -38, 20, -70, -121, 2, -97);
          }
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.U(" + param0 + ')');
        }
    }

    public final void run() {
        try {
          boolean stackIn_68_0 = false;
          int stackIn_81_0 = 0;
          int stackIn_81_1 = 0;
          int stackIn_100_0 = 0;
          Throwable decompiledCaughtException = null;
          Object var1 = null;
          int var1_int = 0;
          String var2 = null;
          int var2_int = 0;
          java.lang.reflect.Method var2_ref = null;
          int var3 = 0;
          Throwable var3_ref_Throwable = null;
          String var4 = null;
          int var5 = 0;
          var5 = TorChallenge.field_F ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_j) {
                var1 = PlatformTaskDispatcher.field_j.toLowerCase();
                if (-1 != ((String) (var1)).indexOf("sun") ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_n;
                  if (var2.equals("1.1") ||
                    var2.startsWith("1.1.") ||
                    var2.equals("1.2") ||
                    var2.startsWith("1.2.") ||
                    var2.equals("1.3") ||
                    var2.startsWith("1.3.") ||
                    var2.equals("1.4") ||
                    var2.startsWith("1.4.") ||
                    var2.equals("1.5") ||
                    var2.startsWith("1.5.") ||
                    var2.equals("1.6.0")) {
                    this.redirectToErrorPage((byte) -126, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_68_0 = PointerAndTowerProjectionSupport.isAsciiDigit(var2.charAt(var3), true);
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_68_0) {
                        var3++;
                        continue;
                      }
                      break;
                    }
                    if (decompiledFrameCompleted0) {
                      var4 = var2.substring(6, var3);
                      if (Bzip2State.isDecimalInteger((byte) -117, (CharSequence) ((Object) var4)) &&
                        !(RegistrationAgreementPane.parseSignedDecimalInt((CharSequence) ((Object) var4), (byte) -85) >= 10)) {
                        this.redirectToErrorPage((byte) -116, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_n))) {
                stackIn_68_0 = PlatformTaskDispatcher.field_n.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_68_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var1_int < PlatformTaskDispatcher.field_n.length()) {
                    var3 = PlatformTaskDispatcher.field_n.charAt(var1_int);
                    stackIn_81_0 = 48;
                    stackIn_81_1 = var3;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_81_0 <= stackIn_81_1 &&
                      var3 <= 57)) {
                      var1_int++;
                      var2_int = -48 + var3 + 10 * var2_int;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_81_0 = ~var2_int;
                    stackIn_81_1 = -6;
                  }
                  if (stackIn_81_0 > stackIn_81_1) {
                    break;
                  }
                  TowerProjectionSetup.field_h = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = GameKeyHandler.field_c;
                if (null != AccountAndRankingSupport.field_g) {
                  var1 = AccountAndRankingSupport.field_g;
                }
                var2_ref = PlatformTaskDispatcher.field_o;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                AccountServiceResult.recordMaximumHeapMegabytes((byte) 88);
                this.recreateGameCanvas(-87);
                SectorCacheStore.field_f = TooltipAndWidgetTheme.createComponentRasterBuffer(SocketArchiveNetworkClient.field_v, (java.awt.Component) ((Object) LabeledWidgetContainer.field_P), -124, LoopingSoundAndInputSupport.field_c);
                this.initializeGame(-117);
                ClientClockAndInterfaceSupport.field_b = LoginAndClientSupport.createGameClock(true);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (PreviewAndSpriteDecodeState.field_a != 0L) {
                    stackIn_100_0 = compareLongs(~PreviewAndSpriteDecodeState.field_a, ~ClientTimingAndPlayback.correctedCurrentTimeMillis(256));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_100_0 >= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    QuickChatFieldType.field_g = ClientClockAndInterfaceSupport.field_b.waitAndCountTicks((byte) -12, LevelSelectionAndSoundState.field_i);
                    stackIn_100_0 = 0;
                  }
                  var3 = stackIn_100_0;
                  do {
                    if (!(QuickChatFieldType.field_g > var3)) {
                      this.runFrame(-30261);
                      GzipDecoder.postEventQueueWakeup(119, ArchiveRequest.field_u, LabeledWidgetContainer.field_P);
                      break;
                    }
                    this.runTick(126);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              WhirlpoolHasher.reportClientError((String) null, (Throwable) (var1), (byte) -128);
              this.redirectToErrorPage((byte) -127, "crash");
            }
            this.shutdownApplet(0, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw LocalizedClientText.wrapException((Throwable) (var1), "ug.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void runFrame(int param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        long var4 = 0L;
        int var6_int = 0;
        java.awt.Insets var6 = null;
        try {
          var2_long = ClientTimingAndPlayback.correctedCurrentTimeMillis(param0 + 30517);
          var4 = LevelSelectionAndSoundState.field_l[FrameTimingAndBossAssets.field_e];
          LevelSelectionAndSoundState.field_l[FrameTimingAndBossAssets.field_e] = var2_long;
          if (param0 != -30261) {
            field_j = 67;
          }
          FrameTimingAndBossAssets.field_e = FrameTimingAndBossAssets.field_e + 1 & 31;
          if (var4 != 0L &&
            var2_long > var4) {
            var6_int = (int)(-var4 + var2_long);
            WhirlpoolAndBrowserSupport.field_e = ((var6_int >> 1) + 32000) / var6_int;
          }
          fieldTemp$0 = TextLayout.field_c;
          TextLayout.field_c = TextLayout.field_c + 1;
          if (fieldTemp$0 > 50) {
            WeightedLruCache.field_f = true;
            TextLayout.field_c = TextLayout.field_c - 50;
            LabeledWidgetContainer.field_P.setSize(LoopingSoundAndInputSupport.field_c, SocketArchiveNetworkClient.field_v);
            LabeledWidgetContainer.field_P.setVisible(true);
            if (null != AppletAndFullscreenState.field_b &&
              FrameTimingAndBossAssets.field_d == null) {
              var6 = AppletAndFullscreenState.field_b.getInsets();
              LabeledWidgetContainer.field_P.setLocation(var6.left + TowerSceneRenderer.field_g, DefaultTextWidgetRenderer.field_d + var6.top);
              if (TorChallenge.field_F) {
                LabeledWidgetContainer.field_P.setLocation(TowerSceneRenderer.field_g, DefaultTextWidgetRenderer.field_d);
              }
            } else {
              LabeledWidgetContainer.field_P.setLocation(TowerSceneRenderer.field_g, DefaultTextWidgetRenderer.field_d);
            }
          }
          this.drawFrame(param0 ^ -26805);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var2), "ug.R(" + param0 + ')');
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        java.awt.Rectangle var2 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (this == GameKeyHandler.field_c &&
            !StandardContentDialog.field_rb) {
            WeightedLruCache.field_f = true;
            if (TowerProjectionSetup.field_h &&
              -CheckboxWidget.field_R + ClientTimingAndPlayback.correctedCurrentTimeMillis(256) > 1000L) {
              var2 = param0.getClipBounds();
              if (null != var2) {
                if (var2.width < SavedRasterState.field_r) {
                  return;
                }
                if (var2.height < LevelResultSubmission.field_i) {
                  return;
                }
              }
              LoadingStatusAndSavePackets.field_c = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_25_0 = var2_ref;
          stackIn_25_1 = new StringBuilder().append("ug.paint(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    final static void decodeStartupLogoAudio(int param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          VorbisSample.decodeSetup(param1.getFileByName(-2, "", "headers.packvorbis"));
          if (param0 != 0) {
            screens = (GameScreen[]) null;
          }
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("ug.W(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(')').toString());
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AccountAndRankingSupport.field_g = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ug.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_8_0 = null;
        java.net.URL stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != AppletAndFullscreenState.field_b) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (AccountAndRankingSupport.field_g != null &&
            AccountAndRankingSupport.field_g != this) {
            stackIn_8_0 = AccountAndRankingSupport.field_g.getDocumentBase();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getDocumentBase();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "ug.getDocumentBase()");
        }
    }

    abstract void disposeClient(int param0);

    final void redirectToErrorPage(byte param0, String param1) {
        try {
          Throwable throwable = null;
          Exception exception = null;
          RuntimeException runtimeException = null;
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (this.field_g) {
              return;
            }
            this.field_g = true;
            System.out.println("error_game_" + param1);
            try {
              JavaScriptBridge.callWithoutArguments("loggedout", AppletAndFullscreenState.getActiveApplet(12476), 20511);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              throwable = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param1 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
            if (param0 > -98) {
              this.tickGame((byte) 48);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = runtimeException;
            stackIn_16_1 = new StringBuilder().append("ug.AA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void tickGame(byte param0);

    abstract void drawFrame(int param0);

    public abstract void init();

    abstract void clearClientResources(byte param0);

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LoadingDialogAndSpriteEffects.field_a = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ug.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void startApplet(int param0, String param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_21_0 = null;
          StringBuilder stackIn_21_1 = null;
          String stackIn_22_2 = null;
          Throwable decompiledCaughtException = null;
          int var8_int = 0;
          Throwable var8 = null;
          RuntimeException var8_ref = null;
          PlatformTask var9 = null;
          int var10 = 0;
          var10 = TorChallenge.field_F ? 1 : 0;
          try {
            try {
              if (GameKeyHandler.field_c != null) {
                GuestPlayConfirmationForm.field_J = GuestPlayConfirmationForm.field_J + 1;
                if (GuestPlayConfirmationForm.field_J < 3) {
                  this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                  return;
                }
                this.redirectToErrorPage((byte) -127, "alreadyloaded");
                return;
              }
              TowerSceneRenderer.field_g = 0;
              HighscoreQuery.field_k = param5;
              SocketArchiveNetworkClient.field_v = param0;
              LevelResultSubmission.field_i = param0;
              LoopingSoundAndInputSupport.field_c = param3;
              SavedRasterState.field_r = param3;
              var8_int = 111 / ((-79 - param2) / 46);
              GameKeyHandler.field_c = this;
              DefaultTextWidgetRenderer.field_d = 0;
              NameSuggestionsPanel.field_O = AppletAndFullscreenState.getActiveApplet(12476);
              dupTemp$0 = new PlatformTaskDispatcher(param4, param1, param6, true);
              ArchiveRequest.field_u = dupTemp$0;
              SoundCache.field_a = dupTemp$0;
              var9 = ArchiveRequest.field_u.requestThread((Runnable) (this), true, 1);
              while (true) {
                if (var9.status == 0) {
                  LoadingDialogAndSpriteEffects.sleepMillis(-123, 10L);
                  if (var10 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8 = decompiledCaughtException;
              WhirlpoolHasher.reportClientError((String) null, var8, (byte) -69);
              this.redirectToErrorPage((byte) -124, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_21_0 = var8_ref;
            stackIn_21_1 = new StringBuilder().append("ug.BA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_22_2 = "null";
            } else {
              stackIn_22_2 = "{...}";
            }
            throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void runTick(int param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        int var6 = 0;
        Throwable decompiledCaughtException = null;
        Object var7 = null;
        try {
          var2_long = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          var4 = PasswordFieldRenderer.field_A[field_j];
          PasswordFieldRenderer.field_A[field_j] = var2_long;
          var6 = -48 % ((param0 - 82) / 42);
          field_j = field_j + 1 & 31;
          if (0L != var4 &&
            var4 < var2_long) {
          }
          var7 = this;
          synchronized (var7) {
            GrowableIntArray.field_d = LoadingDialogAndSpriteEffects.field_a;
          }
          this.tickGame((byte) 119);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.S(" + param0 + ')');
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    abstract void initializeGame(int param0);

    public final void update(java.awt.Graphics param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.paint(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ug.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final boolean allowAppletStartup(byte param0) {
        return true;
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        java.applet.AppletContext stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletAndFullscreenState.field_b != null) {
            stackIn_4_0 = null;
            return (java.applet.AppletContext) (stackIn_4_0);
          }
          if (AccountAndRankingSupport.field_g != null &&
            this != AccountAndRankingSupport.field_g) {
            stackIn_12_0 = AccountAndRankingSupport.field_g.getAppletContext();
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getAppletContext();
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var1), "ug.getAppletContext()");
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (AppletAndFullscreenState.field_b != null) {
          return null;
        }
        if (null != AccountAndRankingSupport.field_g &&
          this != AccountAndRankingSupport.field_g) {
          return AccountAndRankingSupport.field_g.getCodeBase();
        }
        return super.getCodeBase();
    }

    private final void shutdownApplet(int param0, boolean param1) {
        Exception exception = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Object var3_ref = null;
        Throwable var3_ref2 = null;
        try {
          var3_ref = this;
          synchronized (var3_ref) {
            if (StandardContentDialog.field_rb) {
              return;
            }
            StandardContentDialog.field_rb = true;
          }
          if (AccountAndRankingSupport.field_g != null) {
            AccountAndRankingSupport.field_g.destroy();
          }
          if (param0 != 0) {
            field_p = true;
          }
          try {
            this.disposeClient(55);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (null != LabeledWidgetContainer.field_P) {
            try {
              LabeledWidgetContainer.field_P.removeFocusListener((java.awt.event.FocusListener) (this));
              LabeledWidgetContainer.field_P.getParent().remove((java.awt.Component) ((Object) LabeledWidgetContainer.field_P));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (ArchiveRequest.field_u != null) {
            try {
              ArchiveRequest.field_u.shutdown(true);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources((byte) 114);
          if (null != AppletAndFullscreenState.field_b) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              var3_ref2 = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.EA(" + param0 + ',' + param1 + ')');
        }
    }

    final static void blendHalfRgbScanline(int param0, byte param1, int[] param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int[] var10 = null;
        RuntimeException var10_ref = null;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        var16 = TorChallenge.field_F ? 1 : 0;
        try {
          while (true) {
            param5--;
            if (param5 >= 0) {
              var10 = param2;
              var11 = param6;
              var12 = param8;
              var13 = param0;
              var14 = param9;
              var15 = var10[var11] >> 1 & 8355711;
              var10[var11] = var15 + SavedProgressAndConnectionStatus.bitwiseAnd(var14 >> 17, 255) + ((SavedProgressAndConnectionStatus.bitwiseAnd(var12, 33423361) >> 1) + SavedProgressAndConnectionStatus.bitwiseAnd(var13 >> 9, 65280));
              param8 = param8 + param3;
              param0 = param0 + param4;
              param9 = param9 + param7;
              param6++;
              if (var16 != 0) {
                return;
              }
              continue;
            }
            break;
          }
          if (param1 >= -26) {
            GameApplet.decodeStartupLogoAudio(-77, (ResourceArchive) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var10_ref = decompiledCaughtException;
          stackIn_13_0 = var10_ref;
          stackIn_13_1 = new StringBuilder().append("ug.Q(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',').append(param7).append(',').append(param8).append(',').append(param9).append(')').toString());
        }
    }

    public final void windowClosing(java.awt.event.WindowEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          this.destroy();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ug.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final String getParameter(String param0) {
        RuntimeException var2 = null;
        Object stackIn_2_0 = null;
        String stackIn_10_0 = null;
        String stackIn_12_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletAndFullscreenState.field_b != null) {
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (null != AccountAndRankingSupport.field_g &&
            this != AccountAndRankingSupport.field_g) {
            stackIn_10_0 = AccountAndRankingSupport.field_g.getParameter(param0);
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getParameter(param0);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("ug.getParameter(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public final void start() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (GameKeyHandler.field_c == this &&
            !StandardContentDialog.field_rb) {
            PreviewAndSpriteDecodeState.field_a = 0L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.start()");
        }
    }

    public static void clearAppletShellReferences(byte param0) {
        field_n = null;
        field_f = null;
        field_a = null;
        field_e = null;
        if (param0 != -57) {
          return;
        }
        try {
          screens = null;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.DA(" + param0 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LoadingDialogAndSpriteEffects.field_a = true;
          WeightedLruCache.field_f = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ug.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == GameKeyHandler.field_c &&
            !StandardContentDialog.field_rb) {
            PreviewAndSpriteDecodeState.field_a = ClientTimingAndPlayback.correctedCurrentTimeMillis(256) + 4000L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.stop()");
        }
    }

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (GameKeyHandler.field_c == this &&
            !StandardContentDialog.field_rb) {
            PreviewAndSpriteDecodeState.field_a = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
            LoadingDialogAndSpriteEffects.sleepMillis(79, 5000L);
            SoundCache.field_a = null;
            this.shutdownApplet(0, false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "ug.destroy()");
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    final static String getAccountNameStructureError(CharSequence param0, boolean param1, int param2) {
        String stackIn_5_0 = null;
        String stackIn_13_0 = null;
        String stackIn_21_0 = null;
        String stackIn_29_0 = null;
        boolean stackIn_33_0 = false;
        String stackIn_46_0 = null;
        int stackIn_49_0 = 0;
        String stackIn_52_0 = null;
        Object stackIn_54_0 = null;
        RuntimeException stackIn_58_0 = null;
        StringBuilder stackIn_58_1 = null;
        String stackIn_59_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_32_0;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          if (null == param0) {
            stackIn_5_0 = BenefitsAndLoginState.field_b;
            return stackIn_5_0;
          }
          var3_int = param0.length();
          var4 = -5 / ((5 - param2) / 53);
          if (var3_int >= 1 &&
            var3_int <= 12) {
            var5 = EmailFormatValidator.normalizeAccountName(param0, (byte) 21);
            if (var5 != null &&
              var5.length() >= 1) {
              if (!SecondaryNodeDeque.isAccountNameSeparator(95, var5.charAt(0)) &&
                !SecondaryNodeDeque.isAccountNameSeparator(95, var5.charAt(var5.length() - 1))) {
                var6 = 0;
                var7 = 0;
                boolean decompiledNaturalLoopExit0 = false;
                while (!(decompiledNaturalLoopExit0 = (!(param0.length() > var7)))) {
                  var8 = param0.charAt(var7);
                  stackOut_32_0 = SecondaryNodeDeque.isAccountNameSeparator(95, (char) var8);
                  stackIn_49_0 = stackOut_32_0 ? 1 : 0;
                  stackIn_33_0 = stackOut_32_0;
                  if (var9 == 0) {
                    if (!stackIn_33_0) {
                      var6 = 0;
                    } else {
                      var6++;
                    }
                    if (var6 >= 2 &&
                      !param1) {
                      stackIn_46_0 = LoginAndHighscoreState.field_b;
                      return stackIn_46_0;
                    }
                    var7++;
                    continue;
                  }
                  break;
                }
                if (decompiledNaturalLoopExit0) {
                  stackIn_49_0 = var6;
                }
                if (stackIn_49_0 > 0) {
                  stackIn_52_0 = InteractiveWidget.field_E;
                  return stackIn_52_0;
                }
                stackIn_54_0 = null;
                return (String) (stackIn_54_0);
              }
              stackIn_29_0 = InteractiveWidget.field_E;
              return stackIn_29_0;
            }
            stackIn_21_0 = BenefitsAndLoginState.field_b;
            return stackIn_21_0;
          }
          stackIn_13_0 = BenefitsAndLoginState.field_b;
          return stackIn_13_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_58_0 = var3;
          stackIn_58_1 = new StringBuilder().append("ug.CA(");
          if (param0 == null) {
            stackIn_59_2 = "null";
          } else {
            stackIn_59_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_58_0), ((StringBuilder) (Object) stackIn_58_1).append(stackIn_59_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    protected GameApplet() {
        this.field_g = false;
    }

    static {
        field_a = "Connection lost. <%0>";
        field_p = false;
        field_o = 0;
        screens = new GameScreen[16];
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
