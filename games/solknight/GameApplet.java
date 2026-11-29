/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameApplet extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    boolean field_c;
    static int field_h;
    static Sprite field_j;
    static Sprite[] field_f;
    static int field_i;
    public static boolean field_l;
    public static boolean field_g;
    public static boolean field_d;
    public static int field_k;
    public static boolean field_a;
    public static boolean field_b;
    public static int field_e;

    abstract void updateClient(int param0);

    abstract void clearClientResources(byte param0);

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == AppletInputAndLoginRandomState.field_l &&
            !MusicPatch.field_m) {
            DialogMessagePane.field_G = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1) + 4000L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dh.stop()");
        }
    }

    private final void processClientTick(byte param0) {
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        Object var6 = null;
        try {
          var2_long = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          var4 = FrameHistoryAndPlayfieldResources.field_d[SecondaryNodeDequeIterator.field_f];
          FrameHistoryAndPlayfieldResources.field_d[SecondaryNodeDequeIterator.field_f] = var2_long;
          if (var4 != 0L &&
            var2_long <= var4) {
          }
          SecondaryNodeDequeIterator.field_f = 31 & SecondaryNodeDequeIterator.field_f + 1;
          if (param0 <= 68) {
            return;
          }
          var6 = this;
          synchronized (var6) {
            DialogPhaseAndAppletAudioState.field_b = AppletSessionAndPoolState.field_b;
          }
          this.updateClient(-27);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var2), "dh.C(" + param0 + ')');
        }
    }

    final void showErrorPage(String param0, int param1) {
        try {
          Throwable throwable = null;
          Exception exception = null;
          RuntimeException runtimeException = null;
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (this.field_c) {
              return;
            }
            this.field_c = true;
            System.out.println("error_game_" + param0);
            try {
              JavaScriptBridge.callWithoutArguments(ContactListEntry.getActiveApplet(99), "loggedout", (byte) 127);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              throwable = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param0 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
            if (param1 != -1) {
              field_f = (Sprite[]) null;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            runtimeException = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_16_0 = runtimeException;
            stackIn_16_1 = new StringBuilder().append("dh.A(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void disposeClient(int param0);

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletInputAndLoginRandomState.field_l == this &&
            !MusicPatch.field_m) {
            DialogMessagePane.field_G = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
            ModalDialogHost.sleepMillis((byte) 125, 5000L);
            CachedArchiveSource.field_l = null;
            this.shutdownApplet(false, true);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dh.destroy()");
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          StandardContentDialog.field_jb = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("dh.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void initializeClient(int param0);

    private final void shutdownApplet(boolean param0, boolean param1) {
        Exception exception = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Throwable var3_ref = null;
        try {
          var3 = this;
          synchronized (var3) {
            if (MusicPatch.field_m) {
              return;
            }
            MusicPatch.field_m = param1;
          }
          if (null != StandardContentDialog.field_jb) {
            StandardContentDialog.field_jb.destroy();
          }
          try {
            this.disposeClient(-1);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (null != EmailFormatValidator.field_q) {
            try {
              EmailFormatValidator.field_q.removeFocusListener((java.awt.event.FocusListener) (this));
              EmailFormatValidator.field_q.getParent().remove((java.awt.Component) ((Object) EmailFormatValidator.field_q));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (DialogPhaseAndAppletAudioState.field_c != null) {
            try {
              DialogPhaseAndAppletAudioState.field_c.shutdown((byte) 29);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources((byte) -104);
          if (QuickChatPhraseLoader.field_a != null) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              var3_ref = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dh.F(" + param0 + ',' + param1 + ')');
        }
    }

    public final void start() {
        if (AppletInputAndLoginRandomState.field_l != this ||
          MusicPatch.field_m) {
          return;
        }
        try {
          DialogMessagePane.field_G = 0L;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dh.start()");
        }
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.net.URL stackIn_10_0 = null;
        java.net.URL stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (QuickChatPhraseLoader.field_a != null) {
            stackIn_4_0 = null;
            return (java.net.URL) (stackIn_4_0);
          }
          if (StandardContentDialog.field_jb != null &&
            StandardContentDialog.field_jb != this) {
            stackIn_10_0 = StandardContentDialog.field_jb.getDocumentBase();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getDocumentBase();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "dh.getDocumentBase()");
        }
    }

    final static long getElapsedClientMillis(int param0) {
        RuntimeException var1 = null;
        long stackIn_4_0 = 0L;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            field_f = (Sprite[]) null;
          }
          stackIn_4_0 = -DiskArchiveRequest.field_y + ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(param0 ^ -2);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "dh.P(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("dh.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public abstract void init();

    protected GameApplet() {
        this.field_c = false;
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
          stackIn_5_1 = new StringBuilder().append("dh.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    public final void run() {
        try {
          boolean stackIn_68_0 = false;
          int stackIn_80_0 = 0;
          int stackIn_80_1 = 0;
          int stackIn_99_0 = 0;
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
          var5 = SolKnight.field_L ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_a) {
                var1 = PlatformTaskDispatcher.field_a.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_x;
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
                    this.showErrorPage("wrongjava", -1);
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var3 < var2.length()) {
                      stackIn_68_0 = ButtonFrameRenderer.isAsciiDigit(var2.charAt(var3), (byte) -124);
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
                      if (DualLinkNode.isDecimalInteger(30418, (CharSequence) ((Object) var4)) &&
                        !(UsernameLoginCredentials.parseSignedDecimalInt((CharSequence) ((Object) var4), 6054) >= 10)) {
                        this.showErrorPage("wrongjava", -1);
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (PlatformTaskDispatcher.field_x != null))) {
                stackIn_68_0 = PlatformTaskDispatcher.field_x.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_68_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_x.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_x.charAt(var1_int);
                    stackIn_80_0 = var3;
                    stackIn_80_1 = 48;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_80_0 >= stackIn_80_1 &&
                      var3 <= 57)) {
                      var2_int = 10 * var2_int - (-var3 + 48);
                      var1_int++;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_80_0 = 5;
                    stackIn_80_1 = var2_int;
                  }
                  if (stackIn_80_0 > stackIn_80_1) {
                    break;
                  }
                  LoginFieldRenderer.field_u = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = AppletInputAndLoginRandomState.field_l;
                if (null != StandardContentDialog.field_jb) {
                  var1 = StandardContentDialog.field_jb;
                }
                var2_ref = PlatformTaskDispatcher.field_e;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                RadialSelectorWidget.recordMaximumHeapMegabytes(4);
                this.rebuildGameCanvas(true);
                Bzip2State.field_e = IntrusiveDeque.createAwtRasterBuffer(DualLinkNode.field_h, BitCountAndViewportState.field_d, (byte) -35, (java.awt.Component) ((Object) EmailFormatValidator.field_q));
                this.initializeClient(-31680);
                GameAssetsAndFrameTimerState.field_e = MidiNoteMask.createFrameTimer(-1);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (0L != DialogMessagePane.field_G) {
                    stackIn_99_0 = compareLongs(DialogMessagePane.field_G, ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_99_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    FrameTimingAndPopupResources.field_b = GameAssetsAndFrameTimerState.field_e.waitAndCountTicks(0, KeyQueueAndTickInterval.field_a);
                    stackIn_99_0 = 0;
                  }
                  var3 = stackIn_99_0;
                  do {
                    if (!(var3 < FrameTimingAndPopupResources.field_b)) {
                      this.renderAppletFrame((byte) -99);
                      InputFieldPainterAndLoginFactory.postAwtWakeupEvent(DialogPhaseAndAppletAudioState.field_c, EmailFormatValidator.field_q, (byte) -80);
                      break;
                    }
                    this.processClientTick((byte) 123);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ThreePieceFrameSprites.reportClientError((Throwable) (var1), (String) null, 1);
              this.showErrorPage("crash", -1);
            }
            this.shutdownApplet(true, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw MusicPatch.wrapClientException((Throwable) (var1), "dh.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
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
          if (QuickChatPhraseLoader.field_a != null) {
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (null != StandardContentDialog.field_jb &&
            StandardContentDialog.field_jb != this) {
            stackIn_10_0 = StandardContentDialog.field_jb.getParameter(param0);
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getParameter(param0);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("dh.getParameter(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        java.awt.Rectangle var2 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (this == AppletInputAndLoginRandomState.field_l &&
            !MusicPatch.field_m) {
            AppletFocusAndLocalizedStatus.field_b = true;
            if (LoginFieldRenderer.field_u &&
              1000L < -ClientRequestAndFrameState.field_s + ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1)) {
              var2 = param0.getClipBounds();
              if (null != var2) {
                if (var2.width < UiWidget.field_l) {
                  return;
                }
                if (var2.height < IndexedSpriteState.field_c) {
                  return;
                }
              }
              BitPacketBuffer.field_p = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_21_0 = var2_ref;
          stackIn_21_1 = new StringBuilder().append("dh.paint(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final static void configureGameAudio(MidiPcmStream param0, java.awt.Component param1, boolean param2, byte param3, int param4, PlatformTaskDispatcher param5) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -40) {
            return;
          }
          AudioSetupAndPasswordText.initializeGameAudioOutputs(param5, param2, param4, 1024, param1, param0, false, param4);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("dh.L(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    final synchronized void rebuildGameCanvas(boolean param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = SolKnight.field_L ? 1 : 0;
        try {
          if (EmailFormatValidator.field_q != null) {
            EmailFormatValidator.field_q.removeFocusListener((java.awt.event.FocusListener) (this));
            EmailFormatValidator.field_q.getParent().setBackground(java.awt.Color.black);
            EmailFormatValidator.field_q.getParent().remove((java.awt.Component) ((Object) EmailFormatValidator.field_q));
          }
          boolean decompiledFrameRemainder0 = true;
          if (null == LoginFieldRenderer.field_w) {
            if (QuickChatPhraseLoader.field_a != null) {
              var2 = QuickChatPhraseLoader.field_a;
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (StandardContentDialog.field_jb == null) {
                var2 = AppletInputAndLoginRandomState.field_l;
                if (var4 != 0) {
                  var2 = StandardContentDialog.field_jb;
                  var2 = LoginFieldRenderer.field_w;
                }
              } else {
                var2 = StandardContentDialog.field_jb;
                if (var4 != 0) {
                  var2 = LoginFieldRenderer.field_w;
                }
              }
            }
          } else {
            var2 = LoginFieldRenderer.field_w;
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          EmailFormatValidator.field_q = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) EmailFormatValidator.field_q));
          EmailFormatValidator.field_q.setSize(DualLinkNode.field_h, BitCountAndViewportState.field_d);
          EmailFormatValidator.field_q.setVisible(true);
          boolean decompiledSharedTail0 = (QuickChatPhraseLoader.field_a == var2);
          if (!decompiledSharedTail0) {
            EmailFormatValidator.field_q.setLocation(AppletInputAndLoginRandomState.field_j, IntrusiveDeque.field_g);
            decompiledSharedTail0 = (var4 != 0);
          }
          if (decompiledSharedTail0) {
            var3 = QuickChatPhraseLoader.field_a.getInsets();
            EmailFormatValidator.field_q.setLocation(var3.left + AppletInputAndLoginRandomState.field_j, IntrusiveDeque.field_g + var3.top);
          }
          EmailFormatValidator.field_q.addFocusListener((java.awt.event.FocusListener) (this));
          EmailFormatValidator.field_q.requestFocus();
          DialogPhaseAndAppletAudioState.field_b = param0;
          AppletSessionAndPoolState.field_b = true;
          AppletFocusAndLocalizedStatus.field_b = true;
          BitPacketBuffer.field_p = false;
          ClientRequestAndFrameState.field_s = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) (var2), "dh.E(" + param0 + ')');
        }
    }

    private final void renderAppletFrame(byte param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        RuntimeException decompiledCaughtException = null;
        java.awt.Insets var6 = null;
        try {
          if (param0 != -99) {
            return;
          }
          var2_long = ClientClockAndMusicLoadingText.correctedCurrentTimeMillis(1);
          var4 = AccountFeedbackAndFrameHistory.field_c[RegistrationTextAndFrameState.field_f];
          AccountFeedbackAndFrameHistory.field_c[RegistrationTextAndFrameState.field_f] = var2_long;
          if (var4 != 0L &&
            var2_long <= var4) {
          }
          RegistrationTextAndFrameState.field_f = 1 + RegistrationTextAndFrameState.field_f & 31;
          fieldTemp$1 = EmailLoginCredentials.field_e;
          EmailLoginCredentials.field_e = EmailLoginCredentials.field_e + 1;
          if (fieldTemp$1 > 50) {
            AppletFocusAndLocalizedStatus.field_b = true;
            EmailLoginCredentials.field_e = EmailLoginCredentials.field_e - 50;
            EmailFormatValidator.field_q.setSize(DualLinkNode.field_h, BitCountAndViewportState.field_d);
            EmailFormatValidator.field_q.setVisible(true);
            boolean decompiledSharedTail0 = (null != QuickChatPhraseLoader.field_a &&
              null == LoginFieldRenderer.field_w);
            if (!decompiledSharedTail0) {
              EmailFormatValidator.field_q.setLocation(AppletInputAndLoginRandomState.field_j, IntrusiveDeque.field_g);
              decompiledSharedTail0 = (SolKnight.field_L);
            }
            if (decompiledSharedTail0) {
              var6 = QuickChatPhraseLoader.field_a.getInsets();
              EmailFormatValidator.field_q.setLocation(var6.left + AppletInputAndLoginRandomState.field_j, IntrusiveDeque.field_g + var6.top);
            }
          }
          this.renderClientFrame(param0 ^ 11538);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dh.B(" + param0 + ')');
        }
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    final static void acceptCountryListResponse(String param0, boolean param1) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            GameApplet.clearAppletSupportReferences((byte) 96);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("dh.O(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != QuickChatPhraseLoader.field_a) {
          return null;
        }
        if (StandardContentDialog.field_jb != null &&
          StandardContentDialog.field_jb != this) {
          return StandardContentDialog.field_jb.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AppletSessionAndPoolState.field_b = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("dh.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public static void clearAppletSupportReferences(byte param0) {
        field_j = null;
        if (param0 != -41) {
          return;
        }
        try {
          field_f = null;
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "dh.I(" + param0 + ')');
        }
    }

    abstract void renderClientFrame(int param0);

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AppletSessionAndPoolState.field_b = true;
          AppletFocusAndLocalizedStatus.field_b = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("dh.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void startApplet(byte param0, String param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_26_0 = null;
          StringBuilder stackIn_26_1 = null;
          String stackIn_27_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          var9 = SolKnight.field_L ? 1 : 0;
          try {
            try {
              if (AppletInputAndLoginRandomState.field_l != null) {
                ByteStorage.field_c = ByteStorage.field_c + 1;
                if (ByteStorage.field_c >= 3) {
                  this.showErrorPage("alreadyloaded", -1);
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              if (param0 <= 62) {
                field_j = (Sprite) null;
              }
              DualLinkNode.field_h = param2;
              UiWidget.field_l = param2;
              AppletInputAndLoginRandomState.field_l = this;
              AppletInputAndLoginRandomState.field_j = 0;
              BitCountAndViewportState.field_d = param5;
              IndexedSpriteState.field_c = param5;
              LabeledWidgetContainer.field_J = param6;
              IntrusiveDeque.field_g = 0;
              SecondaryNodeDeque.field_c = ContactListEntry.getActiveApplet(-33);
              dupTemp$0 = new PlatformTaskDispatcher(param3, param1, param4, true);
              DialogPhaseAndAppletAudioState.field_c = dupTemp$0;
              CachedArchiveSource.field_l = dupTemp$0;
              var8 = DialogPhaseAndAppletAudioState.field_c.requestThreadStart(1, -95, (Runnable) (this));
              while (true) {
                if (var8.status == 0) {
                  ModalDialogHost.sleepMillis((byte) 114, 10L);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              ThreePieceFrameSprites.reportClientError(var8_ref, (String) null, 1);
              this.showErrorPage("crash", -1);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_26_0 = var8_ref2;
            stackIn_26_1 = new StringBuilder().append("dh.J(").append(param0).append(',');
            if (param1 == null) {
              stackIn_27_2 = "null";
            } else {
              stackIn_27_2 = "{...}";
            }
            throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_26_0), ((StringBuilder) (Object) stackIn_26_1).append(stackIn_27_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_8_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != QuickChatPhraseLoader.field_a) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (null != StandardContentDialog.field_jb &&
            StandardContentDialog.field_jb != this) {
            stackIn_8_0 = StandardContentDialog.field_jb.getAppletContext();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getAppletContext();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1), "dh.getAppletContext()");
        }
    }

    static {
        field_i = 4;
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
