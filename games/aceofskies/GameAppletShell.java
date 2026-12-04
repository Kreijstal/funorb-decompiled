/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameAppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static AccountValidationOutcome field_o;
    static AccountServiceResult field_l;
    boolean field_e;
    public static int field_a;
    public static boolean field_i;
    public static boolean field_h;
    public static boolean field_g;
    public static boolean field_k;
    public static boolean field_d;
    public static boolean field_j;
    public static int field_b;
    public static int field_c;
    public static boolean field_n;
    public static boolean field_m;
    public static boolean field_p;
    public static int field_f;

    public final void stop() {
        if (BufferedRandomAccessFile.field_f != this ||
          RenderEffect.field_c) {
          return;
        }
        try {
          SoftwareFramebuffer.field_g = 4000L + MonotonicClientClock.correctedCurrentTimeMillis(-61);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "vb.stop()");
        }
    }

    abstract void renderGame(int obfuscationGuard);

    final synchronized void replaceAppletCanvas(int param0) {
        Object var2 = null;
        boolean var4 = (AceOfSkies.obfuscationControl);
        try {
          if (null != OpenGlFoamWaterReflectionEffect.field_f) {
            OpenGlFoamWaterReflectionEffect.field_f.removeFocusListener((java.awt.event.FocusListener) (this));
            OpenGlFoamWaterReflectionEffect.field_f.getParent().setBackground(java.awt.Color.black);
            OpenGlFoamWaterReflectionEffect.field_f.getParent().remove((java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f));
          }
          boolean decompiledFrameRemainder0 = true;
          if (DirectByteStorage.field_f != null) {
            var2 = DirectByteStorage.field_f;
            decompiledFrameRemainder0 = ((var4));
          }
          if (decompiledFrameRemainder0) {
            if (null != OpenGlDisplayListBlock.field_d) {
              var2 = OpenGlDisplayListBlock.field_d;
              if (var4) {
                if (CurrentAppletReference.field_a == null) {
                  var2 = BufferedRandomAccessFile.field_f;
                  var2 = CurrentAppletReference.field_a;
                } else {
                  var2 = CurrentAppletReference.field_a;
                }
              }
            } else if (CurrentAppletReference.field_a == null) {
              var2 = BufferedRandomAccessFile.field_f;
              if (var4) {
                var2 = CurrentAppletReference.field_a;
              }
            } else {
              var2 = CurrentAppletReference.field_a;
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          OpenGlFoamWaterReflectionEffect.field_f = (java.awt.Canvas) ((Object) new GameCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f));
          OpenGlFoamWaterReflectionEffect.field_f.setSize(GuestPlayPromptState.field_b, ArchiveIndex.field_h);
          OpenGlFoamWaterReflectionEffect.field_f.setVisible(true);
          boolean decompiledSharedTail0 = (OpenGlDisplayListBlock.field_d == var2);
          if (!decompiledSharedTail0) {
            OpenGlFoamWaterReflectionEffect.field_f.setLocation(OpenGlFoamWaterReflectionEffect.field_g, CrossfadingMidiPcmStream.field_x);
            decompiledSharedTail0 = ((var4));
          }
          if (decompiledSharedTail0) {
            java.awt.Insets var3 = OpenGlDisplayListBlock.field_d.getInsets();
            OpenGlFoamWaterReflectionEffect.field_f.setLocation(OpenGlFoamWaterReflectionEffect.field_g + var3.left, var3.top + CrossfadingMidiPcmStream.field_x);
          }
          OpenGlFoamWaterReflectionEffect.field_f.addFocusListener((java.awt.event.FocusListener) (this));
          OpenGlFoamWaterReflectionEffect.field_f.requestFocus();
          CloudSpriteAndClientFlagState.field_a = true;
          OpenGlRendererNativeHeap.field_e = true;
          AceOfSkies.field_J = true;
          if (param0 != -14829) {
            this.windowDeiconified((java.awt.event.WindowEvent) null);
          }
          TextureProviderBase.field_c = false;
          SoftwareViewportPanel.field_b = MonotonicClientClock.correctedCurrentTimeMillis(param0 + 14763);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) (var2), "vb.MA(" + param0 + ')');
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        String stackIn_6_2 = null;
        try {
          CurrentAppletReference.field_a = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_5_0 = runtimeException;
          StringBuilder stackIn_5_1 = new StringBuilder().append("vb.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        String stackIn_26_2 = null;
        try {
          if (BufferedRandomAccessFile.field_f == this &&
            !RenderEffect.field_c) {
            AceOfSkies.field_J = true;
            if (VertexAttributeFormat.field_p &&
              -SoftwareViewportPanel.field_b + MonotonicClientClock.correctedCurrentTimeMillis(-67) > 1000L) {
              java.awt.Rectangle var2 = param0.getClipBounds();
              if (var2 != null) {
                if (SoftwareScanlineMask.field_e > var2.width) {
                  return;
                }
                if (ReflectionAndCountryListState.field_b > var2.height) {
                  return;
                }
              }
              TextureProviderBase.field_c = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2_ref = decompiledCaughtException;
          RuntimeException stackIn_25_0 = var2_ref;
          StringBuilder stackIn_25_1 = new StringBuilder().append("vb.paint(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public static void clearAppletSharedReferences(byte param0) {
        try {
          field_o = null;
          int var1_int = -69 % ((18 - param0) / 42);
          field_l = null;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "vb.PA(" + param0 + ')');
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public abstract void init();

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final String getParameter(String param0) {
        String stackIn_19_2 = null;
        try {
          if (OpenGlDisplayListBlock.field_d != null) {
            Object stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (null != CurrentAppletReference.field_a &&
            CurrentAppletReference.field_a != this) {
            String stackIn_12_0 = CurrentAppletReference.field_a.getParameter(param0);
            return stackIn_12_0;
          }
          String stackIn_14_0 = super.getParameter(param0);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_18_0 = var2;
          StringBuilder stackIn_18_1 = new StringBuilder().append("vb.getParameter(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    final static void readLocalDisplayNamePacket(boolean param0) {
        try {
          if (!param0) {
            field_o = (AccountValidationOutcome) null;
          }
          PasswordEmailWarningState.playerDisplayName = IntKeyLookup.incomingPacket.readNullTerminatedText(-17883);
          HardwareUnlitEffect.normalizedPlayerName = RendererContextState.normalizePlayerName(125, (CharSequence) ((Object) PasswordEmailWarningState.playerDisplayName));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "vb.OA(" + param0 + ')');
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    abstract void initializeClient(int obfuscationGuard);

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != OpenGlDisplayListBlock.field_d) {
          return null;
        }
        if (CurrentAppletReference.field_a != null &&
          this != CurrentAppletReference.field_a) {
          return CurrentAppletReference.field_a.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final java.applet.AppletContext getAppletContext() {
        try {
          if (OpenGlDisplayListBlock.field_d != null) {
            Object stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (CurrentAppletReference.field_a != null &&
            this != CurrentAppletReference.field_a) {
            java.applet.AppletContext stackIn_10_0 = CurrentAppletReference.field_a.getAppletContext();
            return stackIn_10_0;
          }
          java.applet.AppletContext stackIn_12_0 = super.getAppletContext();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "vb.getAppletContext()");
        }
    }

    private final void renderAppletFrame(byte param0) {
        try {
          int var2_int = 116 % ((36 - param0) / 48);
          long var3 = MonotonicClientClock.correctedCurrentTimeMillis(-86);
          long var5 = PcmOutputWorker.field_b[LoginPanel.field_A];
          PcmOutputWorker.field_b[LoginPanel.field_A] = var3;
          LoginPanel.field_A = 31 & LoginPanel.field_A + 1;
          if (var5 != 0L &&
            var3 > var5) {
            int var7_int = (int)(-var5 + var3);
            OpenGlNormalCubeMapEffect.field_f = (32000 + (var7_int >> 1)) / var7_int;
          }
          int fieldTemp$0 = LoginCaptionsAndSpriteLoader.field_g;
          LoginCaptionsAndSpriteLoader.field_g = LoginCaptionsAndSpriteLoader.field_g + 1;
          if (fieldTemp$0 > 50) {
            AceOfSkies.field_J = true;
            LoginCaptionsAndSpriteLoader.field_g = LoginCaptionsAndSpriteLoader.field_g - 50;
            OpenGlFoamWaterReflectionEffect.field_f.setSize(GuestPlayPromptState.field_b, ArchiveIndex.field_h);
            OpenGlFoamWaterReflectionEffect.field_f.setVisible(true);
            if (null != OpenGlDisplayListBlock.field_d &&
              null == DirectByteStorage.field_f) {
              java.awt.Insets var7 = OpenGlDisplayListBlock.field_d.getInsets();
              OpenGlFoamWaterReflectionEffect.field_f.setLocation(OpenGlFoamWaterReflectionEffect.field_g + var7.left, var7.top + CrossfadingMidiPcmStream.field_x);
              if (AceOfSkies.obfuscationControl) {
                OpenGlFoamWaterReflectionEffect.field_f.setLocation(OpenGlFoamWaterReflectionEffect.field_g, CrossfadingMidiPcmStream.field_x);
              }
            } else {
              OpenGlFoamWaterReflectionEffect.field_f.setLocation(OpenGlFoamWaterReflectionEffect.field_g, CrossfadingMidiPcmStream.field_x);
            }
          }
          this.renderGame(150);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "vb.KA(" + param0 + ')');
        }
    }

    private final void shutdownApplet(boolean param0, byte param1) {
        Exception exception = null;
        Throwable decompiledCaughtException = null;
        try {
          Object var3 = this;
          synchronized (var3) {
            if (RenderEffect.field_c) {
              return;
            }
            RenderEffect.field_c = true;
          }
          if (null != CurrentAppletReference.field_a) {
            CurrentAppletReference.field_a.destroy();
          }
          try {
            this.shutdownClient(-123);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (null != OpenGlFoamWaterReflectionEffect.field_f) {
            try {
              OpenGlFoamWaterReflectionEffect.field_f.removeFocusListener((java.awt.event.FocusListener) (this));
              OpenGlFoamWaterReflectionEffect.field_f.getParent().remove((java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (AccountValidationOutcome.field_b != null) {
            try {
              AccountValidationOutcome.field_b.shutdown(-115);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.releaseClientStatics(19469);
          if (OpenGlDisplayListBlock.field_d != null) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              Throwable throwable = decompiledCaughtException;
            }
          }
          int var3_int = -103 / ((-36 - param1) / 54);
          System.out.println("Shutdown complete - clean:" + param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          RuntimeException runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "vb.QA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void processClientTick(byte param0) {
        try {
          int var2_int = 20 % ((param0 - 13) / 40);
          long var3 = MonotonicClientClock.correctedCurrentTimeMillis(-69);
          long var5 = SoundCache.field_c[FullscreenTimeoutNoticeState.field_a];
          SoundCache.field_c[FullscreenTimeoutNoticeState.field_a] = var3;
          if (var5 != 0L &&
            var3 <= var5) {
          }
          FullscreenTimeoutNoticeState.field_a = 31 & FullscreenTimeoutNoticeState.field_a + 1;
          Object var7 = this;
          synchronized (var7) {
            OpenGlRendererNativeHeap.field_e = CloudSpriteAndClientFlagState.field_a;
          }
          this.updateClient(5883);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "vb.RA(" + param0 + ')');
        }
    }

    public final void windowClosing(java.awt.event.WindowEvent param0) {
        String stackIn_6_2 = null;
        try {
          this.destroy();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_5_0 = runtimeException;
          StringBuilder stackIn_5_1 = new StringBuilder().append("vb.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void showErrorPage(int param0, String param1) {
        try {
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          try {
            if (this.field_e) {
              return;
            }
            this.field_e = true;
            System.out.println("error_game_" + param1);
            try {
              if (param0 >= -102) {
                field_l = (AccountServiceResult) null;
              }
              JavaScriptBridge.callWithoutArguments("loggedout", (byte) -108, EditableTextField.getActiveApplet(107));
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Throwable var3 = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param1 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              Exception var3_ref = (Exception) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            RuntimeException var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_16_0 = var3_ref2;
            StringBuilder stackIn_16_1 = new StringBuilder().append("vb.LA(").append(param0).append(',');
            if (param1 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    public final void destroy() {
        if (this != BufferedRandomAccessFile.field_f ||
          RenderEffect.field_c) {
          return;
        }
        try {
          SoftwareFramebuffer.field_g = MonotonicClientClock.correctedCurrentTimeMillis(-96);
          IntrusiveNode.sleepMillis(5000L, false);
          RendererStateSnapshot.field_a = null;
          this.shutdownApplet(false, (byte) 29);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "vb.destroy()");
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    public final void start() {
        if (this != BufferedRandomAccessFile.field_f ||
          RenderEffect.field_c) {
          return;
        }
        try {
          SoftwareFramebuffer.field_g = 0L;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "vb.start()");
        }
    }

    public final java.net.URL getDocumentBase() {
        try {
          if (null != OpenGlDisplayListBlock.field_d) {
            Object stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (CurrentAppletReference.field_a != null &&
            this != CurrentAppletReference.field_a) {
            java.net.URL stackIn_8_0 = CurrentAppletReference.field_a.getDocumentBase();
            return stackIn_8_0;
          }
          java.net.URL stackIn_10_0 = super.getDocumentBase();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var1 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var1), "vb.getDocumentBase()");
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
          int var3 = 0;
          boolean var5 = (AceOfSkies.obfuscationControl);
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (SystemTaskService.field_o != null) {
                var1 = SystemTaskService.field_o.toLowerCase();
                if (-1 != ((String) (var1)).indexOf("sun") ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  String var2 = SystemTaskService.field_l;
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
                    this.showErrorPage(-119, "wrongjava");
                    decompiledFrameRemainder3 = ((var5));
                  }
                  if (decompiledFrameRemainder3 &&
                    var2.startsWith("1.6.0_")) {
                    var3 = 6;
                    while (var3 < var2.length()) {
                      stackIn_68_0 = HardwareNormalCubeMapEffect.isAsciiDigit(var2.charAt(var3), (byte) -2);
                      if (var5) {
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
                      String var4 = var2.substring(6, var3);
                      if (CancelCaptionAndSpriteAssets.isValidDecimalInteger(10, (CharSequence) ((Object) var4)) &&
                        !(GuestPlayPromptState.parseDecimalInteger((CharSequence) ((Object) var4), (byte) 38) >= 10)) {
                        this.showErrorPage(-111, "wrongjava");
                        decompiledFrameRemainder3 = ((var5));
                      }
                    }
                  }
                }
              }
              if (decompiledFrameRemainder3 && decompiledFrameCompleted0 &&
                (decompiledFrameRemainder2 = (SystemTaskService.field_l != null))) {
                stackIn_68_0 = SystemTaskService.field_l.startsWith("1.");
              }
              if (decompiledFrameRemainder3 &&
                decompiledFrameRemainder2 &&
                stackIn_68_0) {
                int var1_int = 2;
                int var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var1_int < SystemTaskService.field_l.length()) {
                    var3 = SystemTaskService.field_l.charAt(var1_int);
                    stackIn_81_0 = -49;
                    stackIn_81_1 = ~var3;
                    decompiledFrameRemainder1 = ((!(var5)));
                    if (decompiledFrameRemainder1 && (stackIn_81_0 >= stackIn_81_1 &&
                      57 >= var3)) {
                      var2_int = -48 - (-var3 - var2_int * 10);
                      var1_int++;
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
                  VertexAttributeFormat.field_p = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = BufferedRandomAccessFile.field_f;
                if (null != CurrentAppletReference.field_a) {
                  var1 = CurrentAppletReference.field_a;
                }
                java.lang.reflect.Method var2_ref = SystemTaskService.field_e;
                if (var2_ref != null) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    Throwable var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                OpenGlCubeTexture.recordMaximumHeapMegabytes(34069);
                this.replaceAppletCanvas(-14829);
                ContactListEntry.field_fb = TurbulenceNoiseVolume.createMouseWheelHandler((java.awt.Component) ((Object) OpenGlFoamWaterReflectionEffect.field_f), true, ArchiveIndex.field_h, GuestPlayPromptState.field_b);
                this.initializeClient(28060);
                OpenGlShaderProgram.field_c = OpenGlAnimatedDepthTextureEffect.createNanoFrameTimer(8194);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (SoftwareFramebuffer.field_g != 0L) {
                    stackIn_100_0 = compareLongs(MonotonicClientClock.correctedCurrentTimeMillis(-125), SoftwareFramebuffer.field_g);
                    decompiledFrameRemainder0 = ((!(var5)));
                    if (decompiledFrameRemainder0 &&
                      stackIn_100_0 >= 0) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    Bullet.field_g = OpenGlShaderProgram.field_c.waitAndCountTicks(AccountResultAndClientResetState.field_b, (byte) -18);
                    stackIn_100_0 = 0;
                  }
                  var3 = stackIn_100_0;
                  do {
                    if (!(Bullet.field_g > var3)) {
                      this.renderAppletFrame((byte) 118);
                      PacketBuffer.postDummyActionEvent(-116, OpenGlFoamWaterReflectionEffect.field_f, AccountValidationOutcome.field_b);
                      break;
                    }
                    this.processClientTick((byte) 111);
                    var3++;
                  } while (!var5);
                } while (!var5);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ClientErrorAndReconnectState.reportClientException((String) null, (byte) -52, (Throwable) (var1));
              this.showErrorPage(-107, "crash");
            }
            this.shutdownApplet(true, (byte) 82);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw PcmOutputWorker.wrapClientException((Throwable) (var1), "vb.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void update(java.awt.Graphics param0) {
        String stackIn_6_2 = null;
        try {
          this.paint(param0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_5_0 = runtimeException;
          StringBuilder stackIn_5_1 = new StringBuilder().append("vb.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        String stackIn_6_2 = null;
        try {
          CloudSpriteAndClientFlagState.field_a = true;
          AceOfSkies.field_J = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_5_0 = runtimeException;
          StringBuilder stackIn_5_1 = new StringBuilder().append("vb.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void shutdownClient(int obfuscationGuard);

    abstract void releaseClientStatics(int obfuscationGuard);

    abstract void updateClient(int obfuscationGuard);

    final boolean allowAppletStartup(boolean param0) {
        return true;
    }

    final void startApplet(int param0, int param1, int param2, String param3, int param4, int param5, int param6) {
        try {
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          boolean var9 = (AceOfSkies.obfuscationControl);
          try {
            try {
              if (null != BufferedRandomAccessFile.field_f) {
                LoginIdentifierInput.field_b = LoginIdentifierInput.field_b + 1;
                if (LoginIdentifierInput.field_b >= 3) {
                  this.showErrorPage(-110, "alreadyloaded");
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              GameKeyHandler.field_c = param4;
              ArchiveIndex.field_h = param5;
              ReflectionAndCountryListState.field_b = param5;
              BufferedRandomAccessFile.field_f = this;
              GuestPlayPromptState.field_b = param0;
              SoftwareScanlineMask.field_e = param0;
              OpenGlFoamWaterReflectionEffect.field_g = param1;
              CrossfadingMidiPcmStream.field_x = 0;
              ClientInputSnapshot.field_c = EditableTextField.getActiveApplet(124);
              SystemTaskService dupTemp$0 = new SystemTaskService(param6, param3, param2, true);
              AccountValidationOutcome.field_b = dupTemp$0;
              RendererStateSnapshot.field_a = dupTemp$0;
              SystemTask var8 = AccountValidationOutcome.field_b.requestThreadStart(1, 1048576, (Runnable) (this));
              while (true) {
                if (var8.status == 0) {
                  IntrusiveNode.sleepMillis(10L, false);
                  if (!var9) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              Throwable var8_ref = decompiledCaughtException;
              ClientErrorAndReconnectState.reportClientException((String) null, (byte) -52, var8_ref);
              this.showErrorPage(param1 ^ -119, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            RuntimeException var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            RuntimeException stackIn_23_0 = var8_ref2;
            StringBuilder stackIn_23_1 = new StringBuilder().append("vb.NA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        String stackIn_6_2 = null;
        try {
          CloudSpriteAndClientFlagState.field_a = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException runtimeException = decompiledCaughtException;
          RuntimeException stackIn_5_0 = runtimeException;
          StringBuilder stackIn_5_1 = new StringBuilder().append("vb.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    protected GameAppletShell() {
        this.field_e = false;
    }

    static {
        field_o = new AccountValidationOutcome();
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
