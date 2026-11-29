/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameApplet extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static MenuTheme field_i;
    boolean field_j;
    static int field_f;
    static String field_g;
    public static boolean field_b;
    public static int field_c;
    public static boolean field_h;
    public static int field_k;
    public static boolean field_a;
    public static boolean field_d;
    public static boolean field_e;

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    private final void processClientTick(byte param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        long var3 = 0L;
        long var5 = 0L;
        int var7_int = 0;
        Throwable decompiledCaughtException = null;
        Object var7 = null;
        try {
          var2_int = -41 / ((-5 - param0) / 36);
          var3 = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          var5 = ProgressMessageDialog.field_ib[FrameTimer.field_a];
          ProgressMessageDialog.field_ib[FrameTimer.field_a] = var3;
          if (var5 != 0L &&
            var3 > var5) {
            var7_int = (int)(-var5 + var3);
            LabeledWidgetContainer.field_y = (32000 + (var7_int >> 1)) / var7_int;
          }
          FrameTimer.field_a = 1 + FrameTimer.field_a & 31;
          var7 = this;
          synchronized (var7) {
            MouseWheelInput.field_b = ResizableModalDialog.field_M;
          }
          this.updateGame((byte) -111);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.V(" + param0 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ResizableModalDialog.field_M = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fa.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final boolean allowAppletStartup(byte param0) {
        return true;
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (DequeWidgetContainer.field_t != null) {
            stackIn_4_0 = null;
            return (java.applet.AppletContext) (stackIn_4_0);
          }
          if (null != ClientAppletAndStartupResources.field_f &&
            ClientAppletAndStartupResources.field_f != this) {
            stackIn_10_0 = ClientAppletAndStartupResources.field_f.getAppletContext();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getAppletContext();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "fa.getAppletContext()");
        }
    }

    public static void clearAppletStyleAndPasswordPrompt(int param0) {
        try {
          field_i = null;
          field_g = null;
          int var1_int = -65 / ((param0 + 30) / 46);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.P(" + param0 + ')');
        }
    }

    final static SoundPlaybackNode playSoundEffect(int param0, PcmSample param1, byte param2, int param3) {
        RuntimeException var4 = null;
        SoundPlaybackNode stackIn_4_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param2 <= 124) {
            GameApplet.playSoundEffect(-14, (PcmSample) null, (byte) -35, 21);
          }
          stackIn_4_0 = FullscreenAndSoundFactories.startSoundEffectPlayback(123, param3, 96, param1, param0);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("fa.U(").append(param0).append(',');
          if (param1 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    abstract void updateGame(byte param0);

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_8_0 = null;
        java.net.URL stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (DequeWidgetContainer.field_t != null) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (ClientAppletAndStartupResources.field_f != null &&
            ClientAppletAndStartupResources.field_f != this) {
            stackIn_8_0 = ClientAppletAndStartupResources.field_f.getDocumentBase();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getDocumentBase();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) var1), "fa.getDocumentBase()");
        }
    }

    final synchronized void recreateGameCanvas(boolean param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Transmogrify.field_A ? 1 : 0;
        try {
          if (null != AchievementNotice.field_k) {
            AchievementNotice.field_k.removeFocusListener((java.awt.event.FocusListener) (this));
            AchievementNotice.field_k.getParent().setBackground(java.awt.Color.black);
            AchievementNotice.field_k.getParent().remove((java.awt.Component) ((Object) AchievementNotice.field_k));
          }
          boolean decompiledFrameRemainder0 = true;
          if (WordLanguage.field_e != null) {
            var2 = WordLanguage.field_e;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (DequeWidgetContainer.field_t == null) {
              if (null == ClientAppletAndStartupResources.field_f) {
                var2 = CheckboxRenderer.field_f;
                if (var4 != 0) {
                  var2 = ClientAppletAndStartupResources.field_f;
                  var2 = DequeWidgetContainer.field_t;
                }
              } else {
                var2 = ClientAppletAndStartupResources.field_f;
                if (var4 != 0) {
                  var2 = DequeWidgetContainer.field_t;
                }
              }
            } else {
              var2 = DequeWidgetContainer.field_t;
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          AchievementNotice.field_k = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) AchievementNotice.field_k));
          AchievementNotice.field_k.setSize(SliderWidget.field_E, ModalDialog.field_x);
          AchievementNotice.field_k.setVisible(true);
          if (DequeWidgetContainer.field_t == var2) {
            var3 = DequeWidgetContainer.field_t.getInsets();
            AchievementNotice.field_k.setLocation(var3.left + AlphaWidgetContainer.field_D, var3.top + OverlayTextAndClientControls.field_a);
            if (var4 != 0) {
              AchievementNotice.field_k.setLocation(AlphaWidgetContainer.field_D, OverlayTextAndClientControls.field_a);
            }
          } else {
            AchievementNotice.field_k.setLocation(AlphaWidgetContainer.field_D, OverlayTextAndClientControls.field_a);
          }
          AchievementNotice.field_k.addFocusListener((java.awt.event.FocusListener) (this));
          AchievementNotice.field_k.requestFocus();
          MouseWheelInput.field_b = true;
          ResizableModalDialog.field_M = true;
          WidgetStyleNodeBase.field_l = true;
          TintedButtonSprites.field_c = param0;
          DisplayNameAndMenuLayout.field_b = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) (var2), "fa.N(" + param0 + ')');
        }
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    abstract void clearAppletStatics(int param0);

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (CheckboxRenderer.field_f == this &&
            !QueuedPayloadRequest.field_i) {
            AccountInputAndLoginState.field_b = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) + 4000L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.stop()");
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        java.awt.Rectangle var2 = null;
        RuntimeException var2_ref = null;
        try {
          if (this == CheckboxRenderer.field_f &&
            !QueuedPayloadRequest.field_i) {
            WidgetStyleNodeBase.field_l = true;
            if (NineSliceSpriteRenderer.field_a &&
              ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0) - DisplayNameAndMenuLayout.field_b > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (ClientExceptionFactory.field_b > var2.width) {
                  return;
                }
                if (ArchiveNetworkClient.field_j > var2.height) {
                  return;
                }
              }
              TintedButtonSprites.field_c = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_23_0 = var2_ref;
          stackIn_23_1 = new StringBuilder().append("fa.paint(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    private final void shutdownApplet(boolean param0, boolean param1) {
        Exception exception = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Object var3_ref = null;
        Throwable var3_ref2 = null;
        try {
          var3_ref = this;
          synchronized (var3_ref) {
            if (QueuedPayloadRequest.field_i) {
              return;
            }
            QueuedPayloadRequest.field_i = true;
          }
          if (ClientAppletAndStartupResources.field_f != null) {
            ClientAppletAndStartupResources.field_f.destroy();
          }
          try {
            this.releaseGameResources(0);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (AchievementNotice.field_k != null) {
            try {
              AchievementNotice.field_k.removeFocusListener((java.awt.event.FocusListener) (this));
              AchievementNotice.field_k.getParent().remove((java.awt.Component) ((Object) AchievementNotice.field_k));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (ClientClockAndArchiveSupport.field_b != null) {
            try {
              ClientClockAndArchiveSupport.field_b.shutdown((byte) -23);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (param0) {
            GameApplet.clearAppletStyleAndPasswordPrompt(-17);
          }
          this.clearAppletStatics(3);
          if (DequeWidgetContainer.field_t != null) {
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
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.O(" + param0 + ',' + param1 + ')');
        }
    }

    public final void start() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == CheckboxRenderer.field_f &&
            !QueuedPayloadRequest.field_i) {
            AccountInputAndLoginState.field_b = 0L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.start()");
        }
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
          stackIn_5_1 = new StringBuilder().append("fa.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ClientAppletAndStartupResources.field_f = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fa.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void renderFrame(int param0);

    private final void renderAppletFrame(int param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        java.awt.Insets var6 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        try {
          var2_long = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          var4 = CheckboxStyle.field_b[LoginMethod.field_b];
          CheckboxStyle.field_b[LoginMethod.field_b] = var2_long;
          LoginMethod.field_b = 31 & LoginMethod.field_b + 1;
          if (param0 != -58) {
            this.getAppletContext();
          }
          if (var4 != 0L &&
            var4 < var2_long) {
            var6_int = (int)(var2_long - var4);
            StartupLogoCompositor.field_a = ((var6_int >> 1) + 32000) / var6_int;
          }
          fieldTemp$1 = SectorCacheStore.field_a;
          SectorCacheStore.field_a = SectorCacheStore.field_a + 1;
          if (50 < fieldTemp$1) {
            WidgetStyleNodeBase.field_l = true;
            SectorCacheStore.field_a = SectorCacheStore.field_a - 50;
            AchievementNotice.field_k.setSize(SliderWidget.field_E, ModalDialog.field_x);
            AchievementNotice.field_k.setVisible(true);
            boolean decompiledSharedTail0 = (null != DequeWidgetContainer.field_t &&
              WordLanguage.field_e == null);
            if (!decompiledSharedTail0) {
              AchievementNotice.field_k.setLocation(AlphaWidgetContainer.field_D, OverlayTextAndClientControls.field_a);
              decompiledSharedTail0 = (Transmogrify.field_A);
            }
            if (decompiledSharedTail0) {
              var6 = DequeWidgetContainer.field_t.getInsets();
              AchievementNotice.field_k.setLocation(AlphaWidgetContainer.field_D + var6.left, var6.top + OverlayTextAndClientControls.field_a);
            }
          }
          this.renderFrame(15648);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.Q(" + param0 + ')');
        }
    }

    public abstract void init();

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != DequeWidgetContainer.field_t) {
          return null;
        }
        if (ClientAppletAndStartupResources.field_f != null &&
          this != ClientAppletAndStartupResources.field_f) {
          return ClientAppletAndStartupResources.field_f.getCodeBase();
        }
        return super.getCodeBase();
    }

    abstract void releaseGameResources(int param0);

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ResizableModalDialog.field_M = true;
          WidgetStyleNodeBase.field_l = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("fa.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void run() {
        try {
          boolean stackIn_70_0 = false;
          int stackIn_86_0 = 0;
          int stackIn_86_1 = 0;
          int stackIn_105_0 = 0;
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
          var5 = Transmogrify.field_A ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_w) {
                var1 = PlatformTaskDispatcher.field_w.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_c;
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
                    this.showErrorPage((byte) -127, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_70_0 = ByteStorage.isAsciiDigit(var2.charAt(var3), true);
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_70_0) {
                        var3++;
                        continue;
                      }
                      break;
                    }
                    if (decompiledFrameCompleted0) {
                      var4 = var2.substring(6, var3);
                      if (IntrusiveDeque.canParseDecimalInt((CharSequence) ((Object) var4), 110) &&
                        !(AccountAndGraphicsLoadingResources.parseDecimalInt(-97, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage((byte) -127, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_c))) {
                stackIn_70_0 = PlatformTaskDispatcher.field_c.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_70_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_c.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_c.charAt(var1_int);
                    stackIn_86_0 = ~var3;
                    stackIn_86_1 = -49;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_86_0 <= stackIn_86_1 && (var3 <= 57 ||
                      var5 != 0))) {
                      var1_int++;
                      var2_int = var3 - 48 + var2_int * 10;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_86_0 = 5;
                    stackIn_86_1 = var2_int;
                  }
                  if (stackIn_86_0 > stackIn_86_1) {
                    break;
                  }
                  NineSliceSpriteRenderer.field_a = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = CheckboxRenderer.field_f;
                if (null != ClientAppletAndStartupResources.field_f) {
                  var1 = ClientAppletAndStartupResources.field_f;
                }
                var2_ref = PlatformTaskDispatcher.field_x;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                SecondaryLinkHashTable.recordMaximumHeapMegabytes((byte) -124);
                this.recreateGameCanvas(false);
                DualLinkNode.field_k = GameScenarioRepository.createComponentRasterBuffer(4, (java.awt.Component) ((Object) AchievementNotice.field_k), ModalDialog.field_x, SliderWidget.field_E);
                this.initializeGame(-9);
                LeaderboardAndShuffleText.field_c = LabeledWidgetContainer.createAdaptiveFrameTimer(0);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (AccountInputAndLoginState.field_b != 0L) {
                    stackIn_105_0 = compareLongs(~AccountInputAndLoginState.field_b, ~ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_105_0 >= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    DebouncedFieldValidator.field_b = LeaderboardAndShuffleText.field_c.waitAndCountTicks((byte) -117, ImageProducerRasterBuffer.field_j);
                    stackIn_105_0 = 0;
                  }
                  var3 = stackIn_105_0;
                  do {
                    if (!(DebouncedFieldValidator.field_b > var3)) {
                      this.renderAppletFrame(-58);
                      IntHashTable.postAwtWakeupEvent(ClientClockAndArchiveSupport.field_b, AchievementNotice.field_k, -85);
                      break;
                    }
                    this.processClientTick((byte) -98);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ClientErrorReporter.reportClientError((Throwable) (var1), 1, (String) null);
              this.showErrorPage((byte) -113, "crash");
            }
            this.shutdownApplet(false, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionFactory.wrapClientException((Throwable) (var1), "fa.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    protected GameApplet() {
        this.field_j = false;
    }

    public final void destroy() {
        if (CheckboxRenderer.field_f != this ||
          QueuedPayloadRequest.field_i) {
          return;
        }
        try {
          AccountInputAndLoginState.field_b = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          NineSliceSpriteRenderer.sleepMillis(5000L, -120);
          StartupLogoRenderer.field_b = null;
          this.shutdownApplet(false, false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "fa.destroy()");
        }
    }

    final void showErrorPage(byte param0, String param1) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_j) {
              return;
            }
            this.field_j = true;
            System.out.println("error_game_" + param1);
            if (param0 >= -90) {
              field_i = (MenuTheme) null;
            }
            try {
              JavaScriptBridge.callWithoutArguments(AppletHostLookup.getActiveApplet(74), false, "loggedout");
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param1 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var3_ref = (Exception) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var3_ref2;
            stackIn_15_1 = new StringBuilder().append("fa.S(").append(param0).append(',');
            if (param1 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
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
          stackIn_5_1 = new StringBuilder().append("fa.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void initializeGame(int param0);

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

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
          if (DequeWidgetContainer.field_t != null) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (ClientAppletAndStartupResources.field_f != null &&
            this != ClientAppletAndStartupResources.field_f) {
            stackIn_10_0 = ClientAppletAndStartupResources.field_f.getParameter(param0);
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getParameter(param0);
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_16_0 = var2;
          stackIn_16_1 = new StringBuilder().append("fa.getParameter(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final void startApplet(byte param0, int param1, String param2, int param3, int param4, int param5, int param6) {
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
          var9 = Transmogrify.field_A ? 1 : 0;
          try {
            try {
              if (null != CheckboxRenderer.field_f) {
                WeekdayNamesAndMenuAssets.field_c = WeekdayNamesAndMenuAssets.field_c + 1;
                if (WeekdayNamesAndMenuAssets.field_c >= 3) {
                  this.showErrorPage((byte) -94, "alreadyloaded");
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              CheckboxRenderer.field_f = this;
              AlphaWidgetContainer.field_D = 0;
              OverlayTextAndClientControls.field_a = 0;
              ModalDialog.field_x = param1;
              ArchiveNetworkClient.field_j = param1;
              SliderWidget.field_E = param6;
              ClientExceptionFactory.field_b = param6;
              QueuedPayloadRequest.field_h = param3;
              Bzip2State.field_i = AppletHostLookup.getActiveApplet(108);
              dupTemp$0 = new PlatformTaskDispatcher(param5, param2, param4, true);
              ClientClockAndArchiveSupport.field_b = dupTemp$0;
              StartupLogoRenderer.field_b = dupTemp$0;
              var8 = ClientClockAndArchiveSupport.field_b.requestThreadStart((Runnable) (this), 1, 65535);
              if (param0 != 79) {
                return;
              }
              while (true) {
                if (var8.status == 0) {
                  NineSliceSpriteRenderer.sleepMillis(10L, -82);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              ClientErrorReporter.reportClientError(var8_ref, -124, (String) null);
              this.showErrorPage((byte) -108, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_24_0 = var8_ref2;
            stackIn_24_1 = new StringBuilder().append("fa.R(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_25_2 = "null";
            } else {
              stackIn_25_2 = "{...}";
            }
            throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    static {
        field_f = 1;
        field_g = "Enter a password for this account. Try to pick a strong password that can't easily be guessed.";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
