/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameAppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static String field_e;
    static String field_f;
    boolean field_g;
    public static int field_a;
    public static boolean field_i;
    public static boolean field_j;
    public static int field_h;
    public static int field_d;
    public static int field_b;
    public static boolean field_c;

    private final void shutdown(int param0, boolean param1) {
        Exception exception = null;
        Throwable throwable = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        try {
          var3 = this;
          synchronized (var3) {
            if (NameSuggestionsPanel.field_H) {
              return;
            }
            NameSuggestionsPanel.field_H = true;
          }
          if (null != LoginCredentialsAndAppletState.field_f) {
            LoginCredentialsAndAppletState.field_f.destroy();
          }
          try {
            this.onShutdown(76);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (param0 != 0) {
            this.onShutdown(-15);
          }
          if (TBomberAnimation.field_y != null) {
            try {
              TBomberAnimation.field_y.removeFocusListener((java.awt.event.FocusListener) (this));
              TBomberAnimation.field_y.getParent().remove((java.awt.Component) ((Object) TBomberAnimation.field_y));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (null != DiveBomberEvent.field_r) {
            try {
              DiveBomberEvent.field_r.shutdown(94);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.releaseGame(84);
          if (null != RemoveDefeatedCreatureEffect.field_j) {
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
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.RA(" + param0 + ',' + param1 + ')');
        }
    }

    abstract void releaseGame(int param0);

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
          var5 = BachelorFridge.field_y;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_g) {
                var1 = PlatformTaskDispatcher.field_g.toLowerCase();
                if (-1 != ((String) (var1)).indexOf("sun") ||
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
                    this.showErrorPage("wrongjava", (byte) -48);
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var3 < var2.length()) {
                      stackIn_64_0 = MiniCreatureStatsPanel.isAsciiDigit(var2.charAt(var3), 48);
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
                      if (ValidatedTextField.canParseDecimalInt((byte) 114, (CharSequence) ((Object) var4)) &&
                        !(CreatureTableEntry.parseDecimalInt((byte) 47, (CharSequence) ((Object) var4)) >= 10)) {
                        this.showErrorPage("wrongjava", (byte) -48);
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_c))) {
                stackIn_64_0 = PlatformTaskDispatcher.field_c.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_64_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var1_int < PlatformTaskDispatcher.field_c.length()) {
                    var3 = PlatformTaskDispatcher.field_c.charAt(var1_int);
                    stackIn_79_0 = ~var3;
                    stackIn_79_1 = -49;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_79_0 <= stackIn_79_1 && (var3 <= 57 ||
                      var5 != 0))) {
                      var2_int = var3 - (48 - 10 * var2_int);
                      var1_int++;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_79_0 = -6;
                    stackIn_79_1 = ~var2_int;
                  }
                  if (stackIn_79_0 < stackIn_79_1) {
                    break;
                  }
                  MembershipAccentColorState.field_n = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = DropTargetWidgetContainer.field_C;
                if (LoginCredentialsAndAppletState.field_f != null) {
                  var1 = LoginCredentialsAndAppletState.field_f;
                }
                var2_ref = PlatformTaskDispatcher.field_m;
                if (var2_ref != null) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                MonochromeRowCache.recordMaximumHeapMegabytes((byte) -21);
                this.createCanvas(50);
                ProgressDialog.field_U = GasCloudEvent.createComponentRasterBuffer(MissileLaunchTileReveal.field_j, MouseInputHandler.field_b, (java.awt.Component) ((Object) TBomberAnimation.field_y), 29548);
                this.initialize((byte) 91);
                FreezerAssetLoader.field_m = StartupUiAndReportTextState.createNanoGameClock(-4127);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (0L != ResizableModalDialog.field_K) {
                    stackIn_98_0 = compareLongs(ResizableModalDialog.field_K, MonotonicClientClock.correctedCurrentTimeMillis((byte) 73));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_98_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    DiskCacheWorker.field_f = FreezerAssetLoader.field_m.waitAndCountTicks((byte) 109, TextureEllipse.field_h);
                    stackIn_98_0 = 0;
                  }
                  var3 = stackIn_98_0;
                  do {
                    if (!(DiskCacheWorker.field_f > var3)) {
                      this.renderFrame(-2100834399);
                      MultiplayerAccessMessages.postAwtWakeupEvent(DiveBomberEvent.field_r, false, TBomberAnimation.field_y);
                      break;
                    }
                    this.tickOnce(-84);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              SpiltMilkEvent.reportClientError(1, (String) null, (Throwable) (var1));
              this.showErrorPage("crash", (byte) -48);
            }
            this.shutdown(0, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw VerticalGradientOperator.wrapException((Throwable) (var1), "ck.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void startApplet(String param0, int param1, int param2, byte param3, int param4, int param5, int param6) {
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
          var10 = BachelorFridge.field_y;
          try {
            try {
              if (DropTargetWidgetContainer.field_C != null) {
                VerticalGradientOperator.field_k = VerticalGradientOperator.field_k + 1;
                if (VerticalGradientOperator.field_k < 3) {
                  this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                  return;
                }
                this.showErrorPage("alreadyloaded", (byte) -48);
                return;
              }
              MissileLaunchTileReveal.field_j = param4;
              ArchiveSourceManager.field_h = param4;
              ClientCanvasLayoutState.field_d = 0;
              QuickChatPhraseArchive.field_g = 0;
              EliminatePlayerChange.field_p = param1;
              MouseInputHandler.field_b = param6;
              DreamsSpecial.field_q = param6;
              DropTargetWidgetContainer.field_C = this;
              BoxBlurOperator.field_m = CreatureFeedingTutorialLesson.getActiveClientApplet(-31768);
              var8_int = -118 / ((35 - param3) / 54);
              dupTemp$0 = new PlatformTaskDispatcher(param2, param0, param5, true);
              DiveBomberEvent.field_r = dupTemp$0;
              BufferedCacheFile.field_d = dupTemp$0;
              var9 = DiveBomberEvent.field_r.requestThreadStart((Runnable) (this), 2, 1);
              while (true) {
                if (var9.status == 0) {
                  DisplayNameSelectionPanel.sleepMillis(false, 10L);
                  if (var10 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8 = decompiledCaughtException;
              SpiltMilkEvent.reportClientError(1, (String) null, var8);
              this.showErrorPage("crash", (byte) -48);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_21_0 = var8_ref;
            stackIn_21_1 = new StringBuilder().append("ck.UA(");
            if (param0 == null) {
              stackIn_22_2 = "null";
            } else {
              stackIn_22_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void stop() {
        if (DropTargetWidgetContainer.field_C != this ||
          NameSuggestionsPanel.field_H) {
          return;
        }
        try {
          ResizableModalDialog.field_K = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) + 4000L;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.stop()");
        }
    }

    abstract void update(byte param0);

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_10_0 = null;
        java.net.URL stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (RemoveDefeatedCreatureEffect.field_j != null) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (null != LoginCredentialsAndAppletState.field_f &&
            this != LoginCredentialsAndAppletState.field_f) {
            stackIn_10_0 = LoginCredentialsAndAppletState.field_f.getDocumentBase();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getDocumentBase();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "ck.getDocumentBase()");
        }
    }

    final boolean allowAppletStartup(byte param0) {
        return true;
    }

    final void showErrorPage(String param0, byte param1) {
        try {
          RuntimeException stackIn_16_0 = null;
          StringBuilder stackIn_16_1 = null;
          String stackIn_17_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_g) {
              return;
            }
            this.field_g = true;
            if (param1 != -48) {
              return;
            }
            System.out.println("error_game_" + param0);
            try {
              JavaScriptBridge.callWithoutArguments(CreatureFeedingTutorialLesson.getActiveClientApplet(param1 ^ 31800), "loggedout", (byte) 64);
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var3 = decompiledCaughtException;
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
            stackIn_16_1 = new StringBuilder().append("ck.TA(");
            if (param0 == null) {
              stackIn_17_2 = "null";
            } else {
              stackIn_17_2 = "{...}";
            }
            throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void onShutdown(int param0);

    abstract void draw(byte param0);

    public final String getParameter(String param0) {
        RuntimeException var2 = null;
        Object stackIn_4_0 = null;
        String stackIn_12_0 = null;
        String stackIn_14_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (RemoveDefeatedCreatureEffect.field_j != null) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (LoginCredentialsAndAppletState.field_f != null &&
            this != LoginCredentialsAndAppletState.field_f) {
            stackIn_12_0 = LoginCredentialsAndAppletState.field_f.getParameter(param0);
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getParameter(param0);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("ck.getParameter(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public static void clearAppletStrings(int param0) {
        if (param0 != -12132) {
          return;
        }
        try {
          field_e = null;
          field_f = null;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.SA(" + param0 + ')');
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final synchronized void paint(java.awt.Graphics param0) {
        java.awt.Rectangle var2 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (this == DropTargetWidgetContainer.field_C &&
            !NameSuggestionsPanel.field_H) {
            ValidationStatusWidget.field_K = true;
            if (MembershipAccentColorState.field_n &&
              -PointerYAndBoardTileState.field_l + MonotonicClientClock.correctedCurrentTimeMillis((byte) 73) > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (var2.width < ArchiveSourceManager.field_h) {
                  return;
                }
                if (DreamsSpecial.field_q > var2.height) {
                  return;
                }
              }
              StackedReportNoticeWidget.field_vb = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_21_0 = var2_ref;
          stackIn_21_1 = new StringBuilder().append("ck.paint(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    private final void tickOnce(int param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          var4 = BananarangAnimation.field_C[BacteriumVerticalStepAnimation.field_j];
          BananarangAnimation.field_C[BacteriumVerticalStepAnimation.field_j] = var2_long;
          BacteriumVerticalStepAnimation.field_j = 1 + BacteriumVerticalStepAnimation.field_j & 31;
          if (var4 != 0L &&
            var4 < var2_long) {
          }
          var6 = this;
          synchronized (var6) {
            if (param0 > -47) {
              this.stop();
            }
            SetMoveSlotCooldownEffect.field_i = BoardChangeAnimation.field_l;
          }
          this.update((byte) 120);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.PA(" + param0 + ')');
        }
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_4_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (RemoveDefeatedCreatureEffect.field_j != null) {
            stackIn_4_0 = null;
            return (java.applet.AppletContext) (stackIn_4_0);
          }
          if (null != LoginCredentialsAndAppletState.field_f &&
            this != LoginCredentialsAndAppletState.field_f) {
            stackIn_10_0 = LoginCredentialsAndAppletState.field_f.getAppletContext();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getAppletContext();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1), "ck.getAppletContext()");
        }
    }

    final synchronized void createCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = BachelorFridge.field_y;
        try {
          if (TBomberAnimation.field_y != null) {
            TBomberAnimation.field_y.removeFocusListener((java.awt.event.FocusListener) (this));
            TBomberAnimation.field_y.getParent().setBackground(java.awt.Color.black);
            TBomberAnimation.field_y.getParent().remove((java.awt.Component) ((Object) TBomberAnimation.field_y));
          }
          boolean decompiledFrameRemainder0 = true;
          if (AppletPopupFrameState.field_n != null) {
            var2 = AppletPopupFrameState.field_n;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (RemoveDefeatedCreatureEffect.field_j == null) {
              if (null != LoginCredentialsAndAppletState.field_f) {
                var2 = LoginCredentialsAndAppletState.field_f;
                if (var4 != 0) {
                  var2 = DropTargetWidgetContainer.field_C;
                  var2 = RemoveDefeatedCreatureEffect.field_j;
                }
              } else {
                var2 = DropTargetWidgetContainer.field_C;
                if (var4 != 0) {
                  var2 = RemoveDefeatedCreatureEffect.field_j;
                }
              }
            } else {
              var2 = RemoveDefeatedCreatureEffect.field_j;
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          TBomberAnimation.field_y = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) TBomberAnimation.field_y));
          TBomberAnimation.field_y.setSize(MissileLaunchTileReveal.field_j, MouseInputHandler.field_b);
          TBomberAnimation.field_y.setVisible(true);
          boolean decompiledSharedTail0 = (var2 == RemoveDefeatedCreatureEffect.field_j);
          if (!decompiledSharedTail0) {
            TBomberAnimation.field_y.setLocation(ClientCanvasLayoutState.field_d, QuickChatPhraseArchive.field_g);
            decompiledSharedTail0 = (var4 != 0);
          }
          if (decompiledSharedTail0) {
            var3 = RemoveDefeatedCreatureEffect.field_j.getInsets();
            TBomberAnimation.field_y.setLocation(var3.left + ClientCanvasLayoutState.field_d, var3.top + QuickChatPhraseArchive.field_g);
          }
          TBomberAnimation.field_y.addFocusListener((java.awt.event.FocusListener) (this));
          TBomberAnimation.field_y.requestFocus();
          if (param0 < 2) {
            field_e = (String) null;
          }
          BoardChangeAnimation.field_l = true;
          SetMoveSlotCooldownEffect.field_i = true;
          ValidationStatusWidget.field_K = true;
          StackedReportNoticeWidget.field_vb = false;
          PointerYAndBoardTileState.field_l = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) (var2), "ck.VA(" + param0 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          BoardChangeAnimation.field_l = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ck.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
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
          stackIn_5_1 = new StringBuilder().append("ck.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          LoginCredentialsAndAppletState.field_f = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ck.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void destroy() {
        if (DropTargetWidgetContainer.field_C != this ||
          NameSuggestionsPanel.field_H) {
          return;
        }
        try {
          ResizableModalDialog.field_K = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          DisplayNameSelectionPanel.sleepMillis(false, 5000L);
          BufferedCacheFile.field_d = null;
          this.shutdown(0, false);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.destroy()");
        }
    }

    public final void start() {
        if (DropTargetWidgetContainer.field_C != this ||
          NameSuggestionsPanel.field_H) {
          return;
        }
        try {
          ResizableModalDialog.field_K = 0L;
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.start()");
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    public abstract void init();

    abstract void initialize(byte param0);

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (RemoveDefeatedCreatureEffect.field_j != null) {
          return null;
        }
        if (LoginCredentialsAndAppletState.field_f != null &&
          this != LoginCredentialsAndAppletState.field_f) {
          return LoginCredentialsAndAppletState.field_f.getCodeBase();
        }
        return super.getCodeBase();
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          BoardChangeAnimation.field_l = true;
          ValidationStatusWidget.field_K = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("ck.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    private final void renderFrame(int param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        java.awt.Insets var6 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        try {
          var2_long = MonotonicClientClock.correctedCurrentTimeMillis((byte) 73);
          var4 = SectorCacheStore.field_d[FrameTimeHistoryCursor.field_a];
          SectorCacheStore.field_d[FrameTimeHistoryCursor.field_a] = var2_long;
          FrameTimeHistoryCursor.field_a = 31 & 1 + FrameTimeHistoryCursor.field_a;
          if (var4 != 0L &&
            var4 < var2_long) {
            var6_int = (int)(var2_long - var4);
            MonochromeRowCache.field_i = ((var6_int >> 1) + 32000) / var6_int;
          }
          fieldTemp$1 = QuickChatCategoryDefinition.field_v;
          QuickChatCategoryDefinition.field_v = QuickChatCategoryDefinition.field_v + 1;
          if (fieldTemp$1 > 50) {
            ValidationStatusWidget.field_K = true;
            QuickChatCategoryDefinition.field_v = QuickChatCategoryDefinition.field_v - 50;
            TBomberAnimation.field_y.setSize(MissileLaunchTileReveal.field_j, MouseInputHandler.field_b);
            TBomberAnimation.field_y.setVisible(true);
            if (RemoveDefeatedCreatureEffect.field_j != null &&
              AppletPopupFrameState.field_n == null) {
              var6 = RemoveDefeatedCreatureEffect.field_j.getInsets();
              TBomberAnimation.field_y.setLocation(var6.left + ClientCanvasLayoutState.field_d, QuickChatPhraseArchive.field_g + var6.top);
              if (BachelorFridge.field_y != 0) {
                TBomberAnimation.field_y.setLocation(ClientCanvasLayoutState.field_d, QuickChatPhraseArchive.field_g);
              }
            } else {
              TBomberAnimation.field_y.setLocation(ClientCanvasLayoutState.field_d, QuickChatPhraseArchive.field_g);
            }
          }
          this.draw((byte) 32);
          if (param0 != -2100834399) {
            this.windowDeactivated((java.awt.event.WindowEvent) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "ck.OA(" + param0 + ')');
        }
    }

    protected GameAppletShell() {
        this.field_g = false;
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
          stackIn_5_1 = new StringBuilder().append("ck.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    static {
        field_e = "to return to the normal view.";
        field_f = "Sorry, you were removed from the game you were in. This can happen if you are disconnected for too long or if the server is updated.";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
