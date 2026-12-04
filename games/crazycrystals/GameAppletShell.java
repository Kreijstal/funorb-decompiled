/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameAppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    boolean field_b;
    static String field_k;
    static String field_f;
    static String field_j;
    public static int field_e;
    public static int field_d;
    public static boolean field_g;
    public static int field_c;
    public static int field_a;
    public static boolean field_h;
    public static boolean field_i;

    public final void start() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (BoundedRandomAccessFile.field_h == this &&
            !StartupUiState.field_g) {
            FirstCrystalRevealStep.field_j = 0L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.start()");
        }
    }

    public final void run() {
        try {
          boolean stackIn_66_0 = false;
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
          var5 = CrazyCrystals.field_B;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (PlatformTaskDispatcher.field_e != null) {
                var1 = PlatformTaskDispatcher.field_e.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  -1 != ((String) (var1)).indexOf("apple")) {
                  var2 = PlatformTaskDispatcher.field_m;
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
                    this.showErrorPage(0, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_66_0 = SpiderSpritesAndMenuText.isAsciiDigit(var2.charAt(var3), 48);
                      if (var5 != 0) {
                        decompiledFrameCompleted0 = false;
                        break;
                      }
                      if (stackIn_66_0) {
                        var3++;
                        continue;
                      }
                      break;
                    }
                    if (decompiledFrameCompleted0) {
                      var4 = var2.substring(6, var3);
                      if (StickyBall.isDecimalInteger((CharSequence) ((Object) var4), (byte) -123) &&
                        !(SpiderCountStep.parseDecimalInteger(100, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage(0, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_m))) {
                stackIn_66_0 = PlatformTaskDispatcher.field_m.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_66_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_m.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_m.charAt(var1_int);
                    stackIn_81_0 = 48;
                    stackIn_81_1 = var3;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_81_0 <= stackIn_81_1 && (57 >= var3 ||
                      var5 != 0))) {
                      var2_int = 10 * var2_int - 48 + var3;
                      var1_int++;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_81_0 = var2_int;
                    stackIn_81_1 = 5;
                  }
                  if (stackIn_81_0 < stackIn_81_1) {
                    break;
                  }
                  DialogMessagePane.field_H = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = BoundedRandomAccessFile.field_h;
                if (null != ImageProducerRasterBuffer.field_i) {
                  var1 = ImageProducerRasterBuffer.field_i;
                }
                var2_ref = PlatformTaskDispatcher.field_l;
                if (var2_ref != null) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                AccountCreationAndBoardSupport.recordMaximumHeapMegabytes(24536);
                this.recreateGameCanvas(-42);
                MusicPatch.field_o = DraggableWidgetContainer.createComponentRasterBuffer(SocketArchiveNetworkClient.field_r, 6641, (java.awt.Component) ((Object) DialogMessagePane.field_D), AccountFormValue.field_f);
                this.initializeClient((byte) -82);
                MouseWheelInput.field_h = ClientTextEncoding.createNanoFrameTimer(27801);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (0L != FirstCrystalRevealStep.field_j) {
                    stackIn_100_0 = compareLongs(FirstCrystalRevealStep.field_j, ClientClockSupport.correctedCurrentTimeMillis((byte) -120));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_100_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    LevelMusicCatalog.field_a = MouseWheelInput.field_h.waitAndCountTicks(NanoFrameTimer.field_k, -1);
                    stackIn_100_0 = 0;
                  }
                  var3 = stackIn_100_0;
                  do {
                    if (!(var3 < LevelMusicCatalog.field_a)) {
                      this.renderAppletFrame((byte) 122);
                      WhirlpoolLookupTables.postAwtWakeupEvent(DialogMessagePane.field_D, ResultScene.field_a, true);
                      break;
                    }
                    this.processClientTick(2648);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ClientErrorReporter.reportClientError((Throwable) (var1), (String) null, 21862);
              this.showErrorPage(0, "crash");
            }
            this.shutdownApplet(false, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw ClientExceptionSupport.wrapClientException((Throwable) (var1), "wa.run()");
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
        String stackIn_8_0 = null;
        String stackIn_10_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (MenuOverlay.field_d != null) {
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (null != ImageProducerRasterBuffer.field_i &&
            ImageProducerRasterBuffer.field_i != this) {
            stackIn_8_0 = ImageProducerRasterBuffer.field_i.getParameter(param0);
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getParameter(param0);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("wa.getParameter(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    private final void processClientTick(int param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = ClientClockSupport.correctedCurrentTimeMillis((byte) 88);
          if (param0 != 2648) {
            field_k = (String) null;
          }
          var4 = IntHashTable.field_a[HighScoreTableRequest.field_m];
          IntHashTable.field_a[HighScoreTableRequest.field_m] = var2_long;
          HighScoreTableRequest.field_m = 31 & HighScoreTableRequest.field_m + 1;
          if (var4 != 0L &&
            var2_long > var4) {
          }
          var6 = this;
          synchronized (var6) {
            LoginMethodToken.field_d = OffsetEntityTile.field_t;
          }
          this.updateClient(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.B(" + param0 + ')');
        }
    }

    private final void renderAppletFrame(byte param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        java.awt.Insets var6 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        try {
          var2_long = ClientClockSupport.correctedCurrentTimeMillis((byte) 125);
          var4 = SpriteGeometry.field_p[NameCheckAndPixelEffects.field_c];
          SpriteGeometry.field_p[NameCheckAndPixelEffects.field_c] = var2_long;
          if (var4 != 0L &&
            var4 < var2_long) {
            var6_int = (int)(-var4 + var2_long);
            PauseMenu.field_j = (32000 + (var6_int >> 1)) / var6_int;
          }
          NameCheckAndPixelEffects.field_c = NameCheckAndPixelEffects.field_c + 1 & 31;
          fieldTemp$1 = ProxySocketConnector.field_h;
          ProxySocketConnector.field_h = ProxySocketConnector.field_h + 1;
          if (fieldTemp$1 > 50) {
            DisplayMode.field_f = true;
            ProxySocketConnector.field_h = ProxySocketConnector.field_h - 50;
            DialogMessagePane.field_D.setSize(SocketArchiveNetworkClient.field_r, AccountFormValue.field_f);
            DialogMessagePane.field_D.setVisible(true);
            if (MenuOverlay.field_d != null &&
              null == LoginPanel.field_F) {
              var6 = MenuOverlay.field_d.getInsets();
              DialogMessagePane.field_D.setLocation(DecodedSpritePixels.field_a + var6.left, RasterClipSnapshot.field_e + var6.top);
              if (CrazyCrystals.field_B != 0) {
                DialogMessagePane.field_D.setLocation(DecodedSpritePixels.field_a, RasterClipSnapshot.field_e);
              }
            } else {
              DialogMessagePane.field_D.setLocation(DecodedSpritePixels.field_a, RasterClipSnapshot.field_e);
            }
          }
          if (param0 != 122) {
            field_f = (String) null;
          }
          this.renderClientFrame(-123);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.E(" + param0 + ')');
        }
    }

    abstract void initializeClient(byte param0);

    final void showErrorPage(int param0, String param1) {
        try {
          RuntimeException stackIn_14_0 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_b) {
              return;
            }
            this.field_b = true;
            System.out.println("error_game_" + param1);
            try {
              JavaScriptBridge.callWithoutArguments(FirstTryBonus.getActiveApplet((byte) -20), "loggedout", 28);
              if (param0 != 0) {
                this.field_b = false;
              }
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
            stackIn_14_0 = var3_ref2;
            stackIn_14_1 = new StringBuilder().append("wa.G(").append(param0).append(',');
            if (param1 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void disposeClient(int param0);

    abstract void clearClientResources(byte param0);

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    abstract void renderClientFrame(int param0);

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
            if (param0) {
              return;
            }
            if (StartupUiState.field_g) {
              return;
            }
            StartupUiState.field_g = true;
          }
          if (ImageProducerRasterBuffer.field_i != null) {
            ImageProducerRasterBuffer.field_i.destroy();
          }
          try {
            this.disposeClient(241);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (null != DialogMessagePane.field_D) {
            try {
              DialogMessagePane.field_D.removeFocusListener((java.awt.event.FocusListener) (this));
              DialogMessagePane.field_D.getParent().remove((java.awt.Component) ((Object) DialogMessagePane.field_D));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (ResultScene.field_a != null) {
            try {
              ResultScene.field_a.shutdown(113);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources((byte) 89);
          if (MenuOverlay.field_d != null) {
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
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.K(" + param0 + ',' + param1 + ')');
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    final synchronized void recreateGameCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = CrazyCrystals.field_B;
        try {
          if (null != DialogMessagePane.field_D) {
            DialogMessagePane.field_D.removeFocusListener((java.awt.event.FocusListener) (this));
            DialogMessagePane.field_D.getParent().setBackground(java.awt.Color.black);
            DialogMessagePane.field_D.getParent().remove((java.awt.Component) ((Object) DialogMessagePane.field_D));
          }
          boolean decompiledFrameRemainder0 = true;
          if (null != LoginPanel.field_F) {
            var2 = LoginPanel.field_F;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null == MenuOverlay.field_d) {
              if (null == ImageProducerRasterBuffer.field_i) {
                var2 = BoundedRandomAccessFile.field_h;
                if (var4 != 0) {
                  var2 = ImageProducerRasterBuffer.field_i;
                  var2 = MenuOverlay.field_d;
                }
              } else {
                var2 = ImageProducerRasterBuffer.field_i;
                if (var4 != 0) {
                  var2 = MenuOverlay.field_d;
                }
              }
            } else {
              var2 = MenuOverlay.field_d;
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          DialogMessagePane.field_D = (java.awt.Canvas) ((Object) new GameCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) DialogMessagePane.field_D));
          DialogMessagePane.field_D.setSize(SocketArchiveNetworkClient.field_r, AccountFormValue.field_f);
          if (param0 >= -38) {
            return;
          }
          DialogMessagePane.field_D.setVisible(true);
          if (var2 == MenuOverlay.field_d) {
            var3 = MenuOverlay.field_d.getInsets();
            DialogMessagePane.field_D.setLocation(var3.left + DecodedSpritePixels.field_a, RasterClipSnapshot.field_e + var3.top);
            if (var4 != 0) {
              DialogMessagePane.field_D.setLocation(DecodedSpritePixels.field_a, RasterClipSnapshot.field_e);
            }
          } else {
            DialogMessagePane.field_D.setLocation(DecodedSpritePixels.field_a, RasterClipSnapshot.field_e);
          }
          DialogMessagePane.field_D.addFocusListener((java.awt.event.FocusListener) (this));
          DialogMessagePane.field_D.requestFocus();
          LoginMethodToken.field_d = true;
          OffsetEntityTile.field_t = true;
          DisplayMode.field_f = true;
          PlayerElectrocutionAnimation.field_f = false;
          SharedExplosionResources.field_m = ClientClockSupport.correctedCurrentTimeMillis((byte) 95);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) (var2), "wa.D(" + param0 + ')');
        }
    }

    public final void destroy() {
        if (this != BoundedRandomAccessFile.field_h ||
          StartupUiState.field_g) {
          return;
        }
        try {
          FirstCrystalRevealStep.field_j = ClientClockSupport.correctedCurrentTimeMillis((byte) 119);
          SpiderClearingBonus.sleepMillis(true, 5000L);
          SpiderTallyStep.field_g = null;
          this.shutdownApplet(false, false);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.destroy()");
        }
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        java.awt.Rectangle var2 = null;
        RuntimeException var2_ref = null;
        try {
          if (this == BoundedRandomAccessFile.field_h &&
            !StartupUiState.field_g) {
            DisplayMode.field_f = true;
            if (DialogMessagePane.field_H &&
              -SharedExplosionResources.field_m + ClientClockSupport.correctedCurrentTimeMillis((byte) -23) > 1000L) {
              var2 = param0.getClipBounds();
              if (null != var2) {
                if (MouseWheelInput.field_c > var2.width) {
                  return;
                }
                if (var2.height < SecondaryNodeDequeIterator.field_b) {
                  return;
                }
              }
              PlayerElectrocutionAnimation.field_f = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_23_0 = var2_ref;
          stackIn_23_1 = new StringBuilder().append("wa.paint(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public abstract void init();

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          OffsetEntityTile.field_t = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("wa.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == BoundedRandomAccessFile.field_h &&
            !StartupUiState.field_g) {
            FirstCrystalRevealStep.field_j = ClientClockSupport.correctedCurrentTimeMillis((byte) -9) + 4000L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "wa.stop()");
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
          stackIn_5_1 = new StringBuilder().append("wa.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void startApplet(byte param0, int param1, int param2, String param3, int param4, int param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_25_0 = null;
          StringBuilder stackIn_25_1 = null;
          String stackIn_26_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          var9 = CrazyCrystals.field_B;
          try {
            try {
              if (BoundedRandomAccessFile.field_h != null) {
                TileInspectionEntry.field_e = TileInspectionEntry.field_e + 1;
                if (3 <= TileInspectionEntry.field_e) {
                  this.showErrorPage(0, "alreadyloaded");
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              AccountErrorAndReportState.field_e = param4;
              RasterClipSnapshot.field_e = 0;
              DecodedSpritePixels.field_a = 0;
              BoundedRandomAccessFile.field_h = this;
              if (param0 != 118) {
                return;
              }
              AccountFormValue.field_f = param5;
              SecondaryNodeDequeIterator.field_b = param5;
              SocketArchiveNetworkClient.field_r = param6;
              MouseWheelInput.field_c = param6;
              WallTile.field_w = FirstTryBonus.getActiveApplet((byte) -20);
              dupTemp$0 = new PlatformTaskDispatcher(param1, param3, param2, true);
              ResultScene.field_a = dupTemp$0;
              SpiderTallyStep.field_g = dupTemp$0;
              var8 = ResultScene.field_a.requestThreadStart((Runnable) (this), 2, 1);
              while (true) {
                if (0 == var8.status) {
                  SpiderClearingBonus.sleepMillis(true, 10L);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              ClientErrorReporter.reportClientError(var8_ref, (String) null, 21862);
              this.showErrorPage(0, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_25_0 = var8_ref2;
            stackIn_25_1 = new StringBuilder().append("wa.M(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_26_2 = "null";
            } else {
              stackIn_26_2 = "{...}";
            }
            throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    protected GameAppletShell() {
        this.field_b = false;
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    abstract void updateClient(boolean param0);

    public static void clearAppletShellSharedReferences(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          field_k = null;
          field_j = null;
          if (param0 != 5) {
            field_k = (String) null;
          }
          field_f = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "wa.C(" + param0 + ')');
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (MenuOverlay.field_d != null) {
          return null;
        }
        if (null != ImageProducerRasterBuffer.field_i &&
          ImageProducerRasterBuffer.field_i != this) {
          return ImageProducerRasterBuffer.field_i.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ImageProducerRasterBuffer.field_i = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("wa.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          OffsetEntityTile.field_t = true;
          DisplayMode.field_f = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("wa.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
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
          stackIn_5_1 = new StringBuilder().append("wa.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        java.applet.AppletContext stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != MenuOverlay.field_d) {
            stackIn_4_0 = null;
            return (java.applet.AppletContext) (stackIn_4_0);
          }
          if (ImageProducerRasterBuffer.field_i != null &&
            ImageProducerRasterBuffer.field_i != this) {
            stackIn_12_0 = ImageProducerRasterBuffer.field_i.getAppletContext();
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getAppletContext();
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "wa.getAppletContext()");
        }
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.net.URL stackIn_12_0 = null;
        java.net.URL stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (MenuOverlay.field_d != null) {
            stackIn_4_0 = null;
            return (java.net.URL) (stackIn_4_0);
          }
          if (ImageProducerRasterBuffer.field_i != null &&
            ImageProducerRasterBuffer.field_i != this) {
            stackIn_12_0 = ImageProducerRasterBuffer.field_i.getDocumentBase();
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getDocumentBase();
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) var1), "wa.getDocumentBase()");
        }
    }

    static {
        field_k = "Cancel";
        field_j = "This hole has been filled.<br>You may pass.";
        field_f = "Think before you leap. Which wall are these balls following?";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
