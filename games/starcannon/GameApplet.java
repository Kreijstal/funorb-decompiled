/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameApplet extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    boolean field_b;
    static PacketBuffer field_d;
    static int field_c;
    public static boolean field_i;
    public static int field_f;
    public static boolean field_j;
    public static boolean field_e;
    public static boolean field_h;
    public static int field_g;
    public static boolean field_a;

    public final String getParameter(String param0) {
        RuntimeException var2 = null;
        Object stackIn_4_0 = null;
        String stackIn_10_0 = null;
        String stackIn_12_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != AppletWindowAndBenefitsState.field_d) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (SolidSpriteFactoryAndAppletState.field_f != null &&
            SolidSpriteFactoryAndAppletState.field_f != this) {
            stackIn_10_0 = SolidSpriteFactoryAndAppletState.field_f.getParameter(param0);
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getParameter(param0);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("th.getParameter(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    abstract void initializeClient(int param0);

    final void startApplet(byte param0, String param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_24_0 = null;
          StringBuilder stackIn_24_1 = null;
          String stackIn_25_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          var9 = StarCannon.field_A;
          try {
            try {
              if (null != AppletWindowAndBenefitsState.field_b) {
                AccountFeedbackMessages.field_c = AccountFeedbackMessages.field_c + 1;
                if (AccountFeedbackMessages.field_c < 3) {
                  this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                  return;
                }
                this.showErrorPage("alreadyloaded", false);
                return;
              }
              PasswordPatternChecks.field_a = 0;
              PowerOrbAndMembershipResources.field_f = param2;
              ProgressDialog.field_ab = 0;
              ArchiveNetworkClient.field_n = param5;
              StartupAssetLoadingSequence.field_b = param5;
              AppletWindowAndBenefitsState.field_b = this;
              DiskCacheWorker.field_d = param4;
              AccountServiceResult.field_i = param4;
              IterableNodeHashTable.field_b = DelayedPacketAndLoginHelpers.getActiveApplet(125);
              if (param0 <= 125) {
                this.paint((java.awt.Graphics) null);
              }
              dupTemp$0 = new PlatformTaskDispatcher(param3, param1, param6, true);
              LogoMeshAndSoftwareDrawing.field_e = dupTemp$0;
              LoginDialogAndElapsedTime.field_d = dupTemp$0;
              var8 = LogoMeshAndSoftwareDrawing.field_e.requestThreadStart(1, 105, (Runnable) (this));
              while (true) {
                if (var8.status == 0) {
                  DebouncedFieldValidator.sleepMillis(-125, 10L);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              ClientErrorReportingAndSignupText.reportClientError(var8_ref, (String) null, (byte) 126);
              this.showErrorPage("crash", false);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_24_0 = var8_ref2;
            stackIn_24_1 = new StringBuilder().append("th.G(").append(param0).append(',');
            if (param1 == null) {
              stackIn_25_2 = "null";
            } else {
              stackIn_25_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          WhirlpoolHasher.field_k = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("th.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void updateClient(int param0);

    final void showErrorPage(String param0, boolean param1) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_b) {
              return;
            }
            this.field_b = true;
            System.out.println("error_game_" + param0);
            try {
              JavaScriptBridge.callWithoutArguments(DelayedPacketAndLoginHelpers.getActiveApplet(104), "loggedout", true);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
            }
            if (param1) {
              GameApplet.clearAppletShellReferences(81);
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param0 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3_ref = (Exception) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = var3_ref2;
            stackIn_16_1 = new StringBuilder().append("th.F(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public abstract void init();

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final void run() {
        try {
          boolean stackIn_64_0 = false;
          int stackIn_79_0 = 0;
          int stackIn_79_1 = 0;
          int stackIn_98_0 = 0;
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
          var5 = StarCannon.field_A;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (PlatformTaskDispatcher.field_l != null) {
                var1 = PlatformTaskDispatcher.field_l.toLowerCase();
                if (-1 != ((String) (var1)).indexOf("sun") ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_o;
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
                    this.showErrorPage("wrongjava", false);
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var3 < var2.length()) {
                      stackIn_64_0 = GameTitleAndFullscreenText.isAsciiDigit(48, var2.charAt(var3));
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_64_0) {
                        var3++;
                        continue;
                      }
                      break;
                    }
                    if (decompiledFrameCompleted0) {
                      var4 = var2.substring(6, var3);
                      if (IntrusiveDequeIterator.isDecimalInteger(6, (CharSequence) ((Object) var4)) &&
                        !(AccountFeedbackMessages.parseSignedDecimalInt((CharSequence) ((Object) var4), 10) >= 10)) {
                        this.showErrorPage("wrongjava", false);
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_o))) {
                stackIn_64_0 = PlatformTaskDispatcher.field_o.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_64_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var1_int < PlatformTaskDispatcher.field_o.length()) {
                    var3 = PlatformTaskDispatcher.field_o.charAt(var1_int);
                    stackIn_79_0 = ~var3;
                    stackIn_79_1 = -49;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_79_0 <= stackIn_79_1 && (57 >= var3 ||
                      var5 != 0))) {
                      var2_int = 10 * var2_int + var3 - 48;
                      var1_int++;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_79_0 = 5;
                    stackIn_79_1 = var2_int;
                  }
                  if (stackIn_79_0 > stackIn_79_1) {
                    break;
                  }
                  FrameTimer.field_b = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = AppletWindowAndBenefitsState.field_b;
                if (SolidSpriteFactoryAndAppletState.field_f != null) {
                  var1 = SolidSpriteFactoryAndAppletState.field_f;
                }
                var2_ref = PlatformTaskDispatcher.field_p;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                WeightedCacheEntry.recordMaximumHeapMegabytes((byte) -6);
                this.replaceGameCanvas(-121);
                DisplayNameSelectionPanel.field_y = CanvasAndAudioSetup.createComponentRasterBuffer(ArchiveNetworkClient.field_n, (java.awt.Component) ((Object) DialogMessagePane.field_E), DiskCacheWorker.field_d, -21880);
                this.initializeClient(-108);
                WeaponInstructionsAndLoginMethod.field_d = AccountValidationResult.createGameClock(true);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (0L != SliderTrackRenderer.field_b) {
                    stackIn_98_0 = compareLongs(~ClientClockAndFramePresentation.correctedCurrentTimeMillis(72), ~SliderTrackRenderer.field_b);
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_98_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    WidgetThemeAndAccountAlphabet.field_k = WeaponInstructionsAndLoginMethod.field_d.waitAndCountTicks(GraphicsAndResumeMenuLabels.field_c, 109);
                    stackIn_98_0 = 0;
                  }
                  var3 = stackIn_98_0;
                  do {
                    if (!(WidgetThemeAndAccountAlphabet.field_k > var3)) {
                      this.renderAppletFrame((byte) -99);
                      EventQueueAndGameDataSupport.postAwtWakeupEvent(DialogMessagePane.field_E, -90, LogoMeshAndSoftwareDrawing.field_e);
                      break;
                    }
                    this.processClientTick((byte) 85);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ClientErrorReportingAndSignupText.reportClientError((Throwable) (var1), (String) null, (byte) 118);
              this.showErrorPage("crash", false);
            }
            this.shutdownApplet(22865, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) (var1), "th.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void renderClientFrame(byte param0);

    public final synchronized void paint(java.awt.Graphics param0) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        java.awt.Rectangle var2 = null;
        RuntimeException var2_ref = null;
        try {
          if (AppletWindowAndBenefitsState.field_b == this &&
            !NameSuggestionsPanel.field_E) {
            BossSpritesAndAccountHints.field_b = true;
            if (FrameTimer.field_b &&
              -TextLineMetrics.field_b + ClientClockAndFramePresentation.correctedCurrentTimeMillis(82) > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (var2.width < StartupAssetLoadingSequence.field_b) {
                  return;
                }
                if (var2.height < AccountServiceResult.field_i) {
                  return;
                }
              }
              RegistrationAgreementPane.field_E = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_27_0 = var2_ref;
          stackIn_27_1 = new StringBuilder().append("th.paint(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    private final void shutdownApplet(int param0, boolean param1) {
        Exception exception = null;
        Throwable throwable = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Object var3_ref = null;
        try {
          if (param0 != 22865) {
            return;
          }
          var3_ref = this;
          synchronized (var3_ref) {
            if (NameSuggestionsPanel.field_E) {
              return;
            }
            NameSuggestionsPanel.field_E = true;
          }
          if (SolidSpriteFactoryAndAppletState.field_f != null) {
            SolidSpriteFactoryAndAppletState.field_f.destroy();
          }
          try {
            this.disposeClient(-25109);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (DialogMessagePane.field_E != null) {
            try {
              DialogMessagePane.field_E.removeFocusListener((java.awt.event.FocusListener) (this));
              DialogMessagePane.field_E.getParent().remove((java.awt.Component) ((Object) DialogMessagePane.field_E));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (LogoMeshAndSoftwareDrawing.field_e != null) {
            try {
              LogoMeshAndSoftwareDrawing.field_e.shutdown(0);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources((byte) -127);
          if (null != AppletWindowAndBenefitsState.field_d) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              throwable = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "th.A(" + param0 + ',' + param1 + ')');
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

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
          stackIn_5_1 = new StringBuilder().append("th.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != AppletWindowAndBenefitsState.field_d) {
          return null;
        }
        if (null != SolidSpriteFactoryAndAppletState.field_f &&
          this != SolidSpriteFactoryAndAppletState.field_f) {
          return SolidSpriteFactoryAndAppletState.field_f.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    public static void clearAppletShellReferences(int param0) {
        try {
          field_d = null;
          if (param0 != 1719) {
            field_c = -109;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "th.H(" + param0 + ')');
        }
    }

    private final void renderAppletFrame(byte param0) {
        int fieldTemp$1 = 0;
        long var2_long = 0L;
        long var4 = 0L;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        java.awt.Insets var6 = null;
        try {
          if (param0 != -99) {
            this.updateClient(-40);
          }
          var2_long = ClientClockAndFramePresentation.correctedCurrentTimeMillis(param0 + 160);
          var4 = IsaacRandom.field_j[LoginDialogAndElapsedTime.field_b];
          IsaacRandom.field_j[LoginDialogAndElapsedTime.field_b] = var2_long;
          LoginDialogAndElapsedTime.field_b = 31 & LoginDialogAndElapsedTime.field_b + 1;
          if (var4 != 0L &&
            var2_long > var4) {
          }
          fieldTemp$1 = ResourceArchive.field_f;
          ResourceArchive.field_f = ResourceArchive.field_f + 1;
          if (fieldTemp$1 > 50) {
            ResourceArchive.field_f = ResourceArchive.field_f - 50;
            BossSpritesAndAccountHints.field_b = true;
            DialogMessagePane.field_E.setSize(ArchiveNetworkClient.field_n, DiskCacheWorker.field_d);
            DialogMessagePane.field_E.setVisible(true);
            if (AppletWindowAndBenefitsState.field_d != null &&
              null == WidgetThemeAndAccountAlphabet.field_i) {
              var6 = AppletWindowAndBenefitsState.field_d.getInsets();
              DialogMessagePane.field_E.setLocation(PasswordPatternChecks.field_a + var6.left, ProgressDialog.field_ab + var6.top);
              if (StarCannon.field_A != 0) {
                DialogMessagePane.field_E.setLocation(PasswordPatternChecks.field_a, ProgressDialog.field_ab);
              }
            } else {
              DialogMessagePane.field_E.setLocation(PasswordPatternChecks.field_a, ProgressDialog.field_ab);
            }
          }
          this.renderClientFrame((byte) 22);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var2), "th.M(" + param0 + ')');
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public final void start() {
        if (this != AppletWindowAndBenefitsState.field_b ||
          NameSuggestionsPanel.field_E) {
          return;
        }
        try {
          SliderTrackRenderer.field_b = 0L;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "th.start()");
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          WhirlpoolHasher.field_k = true;
          BossSpritesAndAccountHints.field_b = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("th.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final synchronized void replaceGameCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3_ref_java_awt_Insets = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = StarCannon.field_A;
        try {
          if (DialogMessagePane.field_E != null) {
            DialogMessagePane.field_E.removeFocusListener((java.awt.event.FocusListener) (this));
            DialogMessagePane.field_E.getParent().setBackground(java.awt.Color.black);
            DialogMessagePane.field_E.getParent().remove((java.awt.Component) ((Object) DialogMessagePane.field_E));
          }
          boolean decompiledFrameRemainder0 = true;
          if (WidgetThemeAndAccountAlphabet.field_i != null) {
            var2 = WidgetThemeAndAccountAlphabet.field_i;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null != AppletWindowAndBenefitsState.field_d) {
              var2 = AppletWindowAndBenefitsState.field_d;
              if (var4 != 0) {
                if (null != SolidSpriteFactoryAndAppletState.field_f) {
                  var2 = SolidSpriteFactoryAndAppletState.field_f;
                  var2 = AppletWindowAndBenefitsState.field_b;
                } else {
                  var2 = AppletWindowAndBenefitsState.field_b;
                }
              }
            } else {
              if (null != SolidSpriteFactoryAndAppletState.field_f) {
                var2 = SolidSpriteFactoryAndAppletState.field_f;
                if (var4 != 0) {
                  var2 = AppletWindowAndBenefitsState.field_b;
                }
              } else {
                var2 = AppletWindowAndBenefitsState.field_b;
              }
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          DialogMessagePane.field_E = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) DialogMessagePane.field_E));
          DialogMessagePane.field_E.setSize(ArchiveNetworkClient.field_n, DiskCacheWorker.field_d);
          DialogMessagePane.field_E.setVisible(true);
          if (AppletWindowAndBenefitsState.field_d == var2) {
            var3_ref_java_awt_Insets = AppletWindowAndBenefitsState.field_d.getInsets();
            DialogMessagePane.field_E.setLocation(PasswordPatternChecks.field_a + var3_ref_java_awt_Insets.left, var3_ref_java_awt_Insets.top + ProgressDialog.field_ab);
            if (var4 != 0) {
              DialogMessagePane.field_E.setLocation(PasswordPatternChecks.field_a, ProgressDialog.field_ab);
            }
          } else {
            DialogMessagePane.field_E.setLocation(PasswordPatternChecks.field_a, ProgressDialog.field_ab);
          }
          DialogMessagePane.field_E.addFocusListener((java.awt.event.FocusListener) (this));
          DialogMessagePane.field_E.requestFocus();
          WhirlpoolHasher.field_k = true;
          IntHashTable.field_d = true;
          BossSpritesAndAccountHints.field_b = true;
          RegistrationAgreementPane.field_E = false;
          var3 = -95 / ((param0 + 36) / 45);
          TextLineMetrics.field_b = ClientClockAndFramePresentation.correctedCurrentTimeMillis(63);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) (var2), "th.L(" + param0 + ')');
        }
    }

    abstract void clearClientResources(byte param0);

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_8_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletWindowAndBenefitsState.field_d != null) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (null != SolidSpriteFactoryAndAppletState.field_f &&
            SolidSpriteFactoryAndAppletState.field_f != this) {
            stackIn_8_0 = SolidSpriteFactoryAndAppletState.field_f.getAppletContext();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getAppletContext();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "th.getAppletContext()");
        }
    }

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    abstract void disposeClient(int param0);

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
          stackIn_5_1 = new StringBuilder().append("th.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_8_0 = null;
        java.net.URL stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != AppletWindowAndBenefitsState.field_d) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (SolidSpriteFactoryAndAppletState.field_f != null &&
            this != SolidSpriteFactoryAndAppletState.field_f) {
            stackIn_8_0 = SolidSpriteFactoryAndAppletState.field_f.getDocumentBase();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getDocumentBase();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "th.getDocumentBase()");
        }
    }

    public final void destroy() {
        if (AppletWindowAndBenefitsState.field_b != this ||
          NameSuggestionsPanel.field_E) {
          return;
        }
        try {
          SliderTrackRenderer.field_b = ClientClockAndFramePresentation.correctedCurrentTimeMillis(100);
          DebouncedFieldValidator.sleepMillis(-118, 5000L);
          LoginDialogAndElapsedTime.field_d = null;
          this.shutdownApplet(22865, false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "th.destroy()");
        }
    }

    public final void stop() {
        if (this != AppletWindowAndBenefitsState.field_b ||
          NameSuggestionsPanel.field_E) {
          return;
        }
        try {
          SliderTrackRenderer.field_b = ClientClockAndFramePresentation.correctedCurrentTimeMillis(111) + 4000L;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "th.stop()");
        }
    }

    protected GameApplet() {
        this.field_b = false;
    }

    private final void processClientTick(byte param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = ClientClockAndFramePresentation.correctedCurrentTimeMillis(56);
          if (param0 <= 40) {
            this.updateClient(29);
          }
          var4 = EmailLoginCredentials.field_g[RegistrationAgreementPane.field_D];
          EmailLoginCredentials.field_g[RegistrationAgreementPane.field_D] = var2_long;
          RegistrationAgreementPane.field_D = 31 & 1 + RegistrationAgreementPane.field_D;
          if (var4 != 0L &&
            var2_long > var4) {
          }
          var6 = this;
          synchronized (var6) {
            IntHashTable.field_d = WhirlpoolHasher.field_k;
          }
          this.updateClient(320);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "th.D(" + param0 + ')');
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SolidSpriteFactoryAndAppletState.field_f = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("th.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    static {
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
