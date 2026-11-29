/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameAppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static int field_c;
    static java.awt.Canvas field_f;
    static ResourceArchive field_d;
    static long field_l;
    boolean field_h;
    static volatile boolean field_m;
    public static boolean field_e;
    public static int field_b;
    public static boolean field_j;
    public static boolean field_i;
    public static boolean field_a;
    public static int field_g;
    public static int field_k;

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    final void showErrorPage(int param0, String param1) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          int var3_int = 0;
          RuntimeException var3 = null;
          Throwable var4 = null;
          Exception var4_ref = null;
          try {
            var3_int = -119 / ((54 - param0) / 44);
            if (this.field_h) {
              return;
            }
            this.field_h = true;
            System.out.println("error_game_" + param1);
            try {
              JavaScriptBridge.callWithoutArguments(-31183, "loggedout", AsyncUrlDownload.getActiveApplet((byte) -120));
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var4 = decompiledCaughtException;
            }
            try {
              this.getAppletContext().showDocument(new java.net.URL(this.getCodeBase(), "error_game_" + param1 + ".ws"), "_top");
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var4_ref = (Exception) (Object) decompiledCaughtException;
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var3 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_15_0 = var3;
            stackIn_15_1 = new StringBuilder().append("tf.M(").append(param0).append(',');
            if (param1 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          PendingValueRequest.field_j = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("tf.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != LabeledWidgetContainer.field_J) {
          return null;
        }
        if (PendingValueRequest.field_j != null &&
          PendingValueRequest.field_j != this) {
          return PendingValueRequest.field_j.getCodeBase();
        }
        return super.getCodeBase();
    }

    abstract void initializeClient(byte param0);

    public final void run() {
        try {
          boolean stackIn_68_0 = false;
          int stackIn_81_0 = 0;
          int stackIn_81_1 = 0;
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
          var5 = OrbDefence.field_D ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (PlatformTaskDispatcher.field_s != null) {
                var1 = PlatformTaskDispatcher.field_s.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_j;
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
                    this.showErrorPage(-22, "wrongjava");
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var3 < var2.length()) {
                      stackIn_68_0 = GuestPlayConfirmationForm.isAsciiDigit(-20625, var2.charAt(var3));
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
                      if (SpriteGeometry.isDecimalInteger(10, (CharSequence) ((Object) var4)) &&
                        !(GameSocketAndNoticeTextSupport.parseDecimalInt(115, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage(7, "wrongjava");
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (PlatformTaskDispatcher.field_j != null))) {
                stackIn_68_0 = PlatformTaskDispatcher.field_j.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_68_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_j.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_j.charAt(var1_int);
                    stackIn_81_0 = var3;
                    stackIn_81_1 = 48;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_81_0 >= stackIn_81_1 &&
                      var3 <= 57)) {
                      var1_int++;
                      var2_int = -48 - (-var3 - 10 * var2_int);
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_81_0 = 5;
                    stackIn_81_1 = var2_int;
                  }
                  if (stackIn_81_0 > stackIn_81_1) {
                    break;
                  }
                  PendingRankingRequest.field_g = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = AppletRuntimeState.field_b;
                if (null != PendingValueRequest.field_j) {
                  var1 = PendingValueRequest.field_j;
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
                MenuSelectionInput.detectMaximumHeapMiB(117);
                this.recreateGameCanvas(53);
                BufferedSocket.field_a = ProxyAuthenticationRequiredException.createComponentRasterBuffer(RichTextLayout.field_k, (java.awt.Component) ((Object) field_f), GameSocketAndNoticeTextSupport.field_e, false);
                this.initializeClient((byte) -69);
                ArchiveNetworkClient.field_g = FrameClockAndArchiveSupport.createFrameClock(65280);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (DefaultTextWidgetRenderer.field_o != 0L) {
                    stackIn_98_0 = compareLongs(ClientClockAndIntroState.correctedCurrentTimeMillis(-117), DefaultTextWidgetRenderer.field_o);
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_98_0 >= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    FullscreenAndDialogSupport.field_c = ArchiveNetworkClient.field_g.waitAndCountTicks(0, WhirlpoolHasher.field_j);
                    stackIn_98_0 = 0;
                  }
                  var3 = stackIn_98_0;
                  do {
                    if (!(FullscreenAndDialogSupport.field_c > var3)) {
                      this.renderAppletFrame((byte) -126);
                      LoginFormAndWidgetSupport.postAwtWakeupEvent(field_f, 50, SpriteDecodeOffsetsAndPlatformState.field_c);
                      break;
                    }
                    this.processClientTick(0);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              MouseWheelInput.reportClientError((byte) -13, (Throwable) (var1), (String) null);
              this.showErrorPage(-25, "crash");
            }
            this.shutdownApplet(0, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw DraggableWidgetContainer.wrapClientException((Throwable) (var1), "tf.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != LabeledWidgetContainer.field_J) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (PendingValueRequest.field_j != null &&
            PendingValueRequest.field_j != this) {
            stackIn_10_0 = PendingValueRequest.field_j.getAppletContext();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getAppletContext();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "tf.getAppletContext()");
        }
    }

    final static void openServerListPage(java.applet.Applet param0, int param1) {
        try {
          java.net.URL var2 = null;
          RuntimeException stackIn_9_0 = null;
          StringBuilder stackIn_9_1 = null;
          String stackIn_10_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              var2 = new java.net.URL(param0.getCodeBase(), "toserverlist.ws");
              param0.getAppletContext().showDocument(DefenceRun.applyAppletSessionSettingsToUrl(param0, var2, param1 + 6345), "_top");
              if (param1 != -6407) {
                field_l = 20L;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_9_0 = var2_ref2;
            stackIn_9_1 = new StringBuilder().append("tf.P(");
            if (param0 == null) {
              stackIn_10_2 = "null";
            } else {
              stackIn_10_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    abstract void updateClient(byte param0);

    private final void shutdownApplet(int param0, boolean param1) {
        Exception exception = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Object var3_ref = null;
        Throwable var3_ref2 = null;
        RuntimeException var3_ref3 = null;
        try {
          var3_ref = this;
          synchronized (var3_ref) {
            if (RichTextWidget.field_G) {
              return;
            }
            RichTextWidget.field_G = true;
          }
          if (PendingValueRequest.field_j != null) {
            PendingValueRequest.field_j.destroy();
          }
          try {
            this.disposeClient(176400);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (field_f != null) {
            try {
              field_f.removeFocusListener((java.awt.event.FocusListener) (this));
              field_f.getParent().remove((java.awt.Component) ((Object) field_f));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (null != SpriteDecodeOffsetsAndPlatformState.field_c) {
            try {
              SpriteDecodeOffsetsAndPlatformState.field_c.shutdown(20647);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearClientResources(true);
          if (param0 != 0) {
            return;
          }
          if (null != LabeledWidgetContainer.field_J) {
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
          var3_ref3 = (RuntimeException) (Object) decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var3_ref3), "tf.S(" + param0 + ',' + param1 + ')');
        }
    }

    public final void destroy() {
        if (this != AppletRuntimeState.field_b ||
          RichTextWidget.field_G) {
          return;
        }
        try {
          DefaultTextWidgetRenderer.field_o = ClientClockAndIntroState.correctedCurrentTimeMillis(126);
          LookupResponseEntry.sleepMillis(5000L, 101);
          RememberedLoginMethod.field_e = null;
          this.shutdownApplet(0, false);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tf.destroy()");
        }
    }

    abstract void renderClientFrame(byte param0);

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SocialContactEntry.field_cb = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("tf.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void clearClientResources(boolean param0);

    public final void windowActivated(java.awt.event.WindowEvent param0) {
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
          if (LabeledWidgetContainer.field_J != null) {
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (PendingValueRequest.field_j != null &&
            PendingValueRequest.field_j != this) {
            stackIn_8_0 = PendingValueRequest.field_j.getParameter(param0);
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getParameter(param0);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("tf.getParameter(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    abstract void disposeClient(int param0);

    public static void clearAppletCanvasReferences(int param0) {
        try {
          field_d = null;
          field_f = null;
          if (param0 != 13695) {
            GameAppletShell.clearAppletCanvasReferences(46);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tf.R(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("tf.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    private final void processClientTick(int param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = ClientClockAndIntroState.correctedCurrentTimeMillis(-61);
          var4 = PendingLookupUpdate.field_o[MidiNoteMask.field_i];
          PendingLookupUpdate.field_o[MidiNoteMask.field_i] = var2_long;
          if ((long)param0 != var4 &&
            var2_long <= var4) {
          }
          MidiNoteMask.field_i = MidiNoteMask.field_i + 1 & 31;
          var6 = this;
          synchronized (var6) {
            EmailFormatValidator.field_o = SocialContactEntry.field_cb;
          }
          this.updateClient((byte) 97);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tf.N(" + param0 + ')');
        }
    }

    final void startApplet(int param0, int param1, int param2, int param3, int param4, String param5, int param6) {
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
          var9 = OrbDefence.field_D ? 1 : 0;
          try {
            try {
              if (AppletRuntimeState.field_b != null) {
                ProgressMessageDialog.field_Z = ProgressMessageDialog.field_Z + 1;
                if (3 <= ProgressMessageDialog.field_Z) {
                  this.showErrorPage(100, "alreadyloaded");
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              LoadingDialogSupport.field_a = 0;
              RichTextLayout.field_k = param3;
              ProxySocketConnector.field_j = param3;
              AppletRuntimeState.field_b = this;
              if (param0 != -10291) {
                return;
              }
              SharedInterfaceResources.field_d = param1;
              PasswordValidator.field_r = 0;
              GameSocketAndNoticeTextSupport.field_e = param4;
              NetworkGameClient.field_u = param4;
              TilePathMinHeap.field_f = AsyncUrlDownload.getActiveApplet((byte) -120);
              dupTemp$0 = new PlatformTaskDispatcher(param6, param5, param2, true);
              SpriteDecodeOffsetsAndPlatformState.field_c = dupTemp$0;
              RememberedLoginMethod.field_e = dupTemp$0;
              var8 = SpriteDecodeOffsetsAndPlatformState.field_c.requestThreadStart(314572800, 1, (Runnable) (this));
              while (true) {
                if (var8.status == 0) {
                  LookupResponseEntry.sleepMillis(10L, param0 + 10411);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              MouseWheelInput.reportClientError((byte) -13, var8_ref, (String) null);
              this.showErrorPage(124, "crash");
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_25_0 = var8_ref2;
            stackIn_25_1 = new StringBuilder().append("tf.O(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',');
            if (param5 == null) {
              stackIn_26_2 = "null";
            } else {
              stackIn_26_2 = "{...}";
            }
            throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void stop() {
        if (this != AppletRuntimeState.field_b ||
          RichTextWidget.field_G) {
          return;
        }
        try {
          DefaultTextWidgetRenderer.field_o = 4000L + ClientClockAndIntroState.correctedCurrentTimeMillis(-51);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tf.stop()");
        }
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    private final void renderAppletFrame(byte param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        int var6_int = 0;
        java.awt.Insets var6 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_long = ClientClockAndIntroState.correctedCurrentTimeMillis(124);
          var4 = ArchiveProvider.field_b[CircularSliderPainter.field_f];
          ArchiveProvider.field_b[CircularSliderPainter.field_f] = var2_long;
          if (var4 != 0L &&
            var2_long > var4) {
            var6_int = (int)(-var4 + var2_long);
            ReflectionCheckRequest.field_f = (32000 + (var6_int >> 1)) / var6_int;
          }
          CircularSliderPainter.field_f = 31 & 1 + CircularSliderPainter.field_f;
          fieldTemp$1 = DualLinkDequeIterator.field_j;
          DualLinkDequeIterator.field_j = DualLinkDequeIterator.field_j + 1;
          if (50 < fieldTemp$1) {
            EmailLoginCredentials.field_c = true;
            DualLinkDequeIterator.field_j = DualLinkDequeIterator.field_j - 50;
            field_f.setSize(RichTextLayout.field_k, GameSocketAndNoticeTextSupport.field_e);
            field_f.setVisible(true);
            boolean decompiledSharedTail0 = (null != LabeledWidgetContainer.field_J &&
              IntrusiveNodeHashTable.field_b == null);
            if (!decompiledSharedTail0) {
              field_f.setLocation(PasswordValidator.field_r, LoadingDialogSupport.field_a);
              decompiledSharedTail0 = (OrbDefence.field_D);
            }
            if (decompiledSharedTail0) {
              var6 = LabeledWidgetContainer.field_J.getInsets();
              field_f.setLocation(PasswordValidator.field_r + var6.left, var6.top + LoadingDialogSupport.field_a);
            }
          }
          this.renderClientFrame((byte) -114);
          if (param0 >= -83) {
            field_l = -117L;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tf.T(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("tf.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public abstract void init();

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    protected GameAppletShell() {
        this.field_h = false;
    }

    public final void start() {
        if (AppletRuntimeState.field_b != this ||
          RichTextWidget.field_G) {
          return;
        }
        try {
          DefaultTextWidgetRenderer.field_o = 0L;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "tf.start()");
        }
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        java.awt.Rectangle var2 = null;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (this == AppletRuntimeState.field_b &&
            !RichTextWidget.field_G) {
            EmailLoginCredentials.field_c = true;
            if (PendingRankingRequest.field_g &&
              ClientClockAndIntroState.correctedCurrentTimeMillis(123) - SavedAchievementRequest.field_j > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (var2.width < ProxySocketConnector.field_j) {
                  return;
                }
                if (NetworkGameClient.field_u > var2.height) {
                  return;
                }
              }
              WhirlpoolHasher.field_a = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_24_0 = var2_ref;
          stackIn_24_1 = new StringBuilder().append("tf.paint(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final synchronized void recreateGameCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = OrbDefence.field_D ? 1 : 0;
        try {
          if (null != field_f) {
            field_f.removeFocusListener((java.awt.event.FocusListener) (this));
            field_f.getParent().setBackground(java.awt.Color.black);
            field_f.getParent().remove((java.awt.Component) ((Object) field_f));
          }
          boolean decompiledFrameRemainder0 = true;
          if (IntrusiveNodeHashTable.field_b != null) {
            var2 = IntrusiveNodeHashTable.field_b;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null != LabeledWidgetContainer.field_J) {
              var2 = LabeledWidgetContainer.field_J;
              if (var4 != 0) {
                if (null != PendingValueRequest.field_j) {
                  var2 = PendingValueRequest.field_j;
                  var2 = AppletRuntimeState.field_b;
                } else {
                  var2 = AppletRuntimeState.field_b;
                }
              }
            } else {
              if (null != PendingValueRequest.field_j) {
                var2 = PendingValueRequest.field_j;
                if (var4 != 0) {
                  var2 = AppletRuntimeState.field_b;
                }
              } else {
                var2 = AppletRuntimeState.field_b;
              }
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          field_f = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          if (param0 < 40) {
            field_c = -118;
          }
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) field_f));
          field_f.setSize(RichTextLayout.field_k, GameSocketAndNoticeTextSupport.field_e);
          field_f.setVisible(true);
          if (var2 == LabeledWidgetContainer.field_J) {
            var3 = LabeledWidgetContainer.field_J.getInsets();
            field_f.setLocation(PasswordValidator.field_r + var3.left, LoadingDialogSupport.field_a + var3.top);
            if (var4 != 0) {
              field_f.setLocation(PasswordValidator.field_r, LoadingDialogSupport.field_a);
            }
          } else {
            field_f.setLocation(PasswordValidator.field_r, LoadingDialogSupport.field_a);
          }
          field_f.addFocusListener((java.awt.event.FocusListener) (this));
          field_f.requestFocus();
          SocialContactEntry.field_cb = true;
          EmailFormatValidator.field_o = true;
          EmailLoginCredentials.field_c = true;
          WhirlpoolHasher.field_a = false;
          SavedAchievementRequest.field_j = ClientClockAndIntroState.correctedCurrentTimeMillis(107);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) (var2), "tf.Q(" + param0 + ')');
        }
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.net.URL stackIn_12_0 = null;
        java.net.URL stackIn_14_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null != LabeledWidgetContainer.field_J) {
            stackIn_4_0 = null;
            return (java.net.URL) (stackIn_4_0);
          }
          if (null != PendingValueRequest.field_j &&
            this != PendingValueRequest.field_j) {
            stackIn_12_0 = PendingValueRequest.field_j.getDocumentBase();
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getDocumentBase();
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) var1), "tf.getDocumentBase()");
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SocialContactEntry.field_cb = true;
          EmailLoginCredentials.field_c = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("tf.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    static {
        field_m = false;
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
