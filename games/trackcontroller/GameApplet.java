/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameApplet extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static PlatformTaskDispatcher field_f;
    static StandardContentDialog field_g;
    boolean field_e;
    static boolean field_k;
    static BitmapFont field_c;
    static String field_m;
    public static int field_j;
    public static int field_b;
    public static boolean field_l;
    public static boolean field_d;
    public static boolean field_i;
    public static boolean field_h;
    public static boolean field_a;

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        java.applet.AppletContext stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (TrackTileSprites.field_s != null) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (null != ChatMessageRecord.field_c &&
            ChatMessageRecord.field_c != this) {
            stackIn_10_0 = ChatMessageRecord.field_c.getAppletContext();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getAppletContext();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "re.getAppletContext()");
        }
    }

    abstract void drawFrame(int param0);

    public abstract void init();

    final static Sprite[] createCenterOnlyFrameSprites(byte param0, int param1) {
        Sprite[] var2 = null;
        RuntimeException var2_ref = null;
        Sprite[] stackIn_4_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new Sprite[9];
          var2[4] = NodeHashTableIterator.createSolidSquareSprite(param1, 64, (byte) 117);
          if (param0 <= 115) {
            GameApplet.createCenterOnlyFrameSprites((byte) -81, -92);
          }
          stackIn_4_0 = var2;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var2_ref), "re.MA(" + param0 + ',' + param1 + ')');
        }
    }

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletEventSupport.field_c == this &&
            !OverlayAndSoundEffectState.field_a) {
            DebouncedFieldValidator.field_a = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
            MidiInstrumentNoteUsage.sleepMillis(5000L, false);
            field_f = null;
            this.shutdownApplet(-121, false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "re.destroy()");
        }
    }

    public final void windowClosed(java.awt.event.WindowEvent param0) {
    }

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ChatMessageRecord.field_c = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("re.provideLoaderApplet(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final static String getAccountNameForValidation(int param0) {
        RuntimeException var1 = null;
        String stackIn_2_0 = null;
        String stackIn_8_0 = null;
        String stackIn_13_0 = null;
        String stackIn_15_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (IntHashTable.field_b == IndexedSpriteState.field_h) {
            stackIn_2_0 = TextHotspotBounds.field_l;
            return stackIn_2_0;
          }
          if (param0 != 6) {
            GameApplet.getSessionMenuWidth(-74);
          }
          if (!LabeledWidgetContainer.field_Q.hasValidationResponse((byte) 114)) {
            stackIn_8_0 = LabeledWidgetContainer.field_Q.getRequestedName((byte) 63);
            return stackIn_8_0;
          }
          if (IntHashTable.field_b == ProgressDialog.field_X) {
            stackIn_13_0 = LabeledWidgetContainer.field_Q.getRequestedName((byte) 63);
            return stackIn_13_0;
          }
          stackIn_15_0 = ChatHistoryUpdates.field_c;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "re.HA(" + param0 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AchievementAndResultResources.field_b = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("re.focusLost(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final synchronized void replaceGameCanvas(int param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          if (QuickChatPhraseCache.field_f != null) {
            QuickChatPhraseCache.field_f.removeFocusListener((java.awt.event.FocusListener) (this));
            QuickChatPhraseCache.field_f.getParent().setBackground(java.awt.Color.black);
            QuickChatPhraseCache.field_f.getParent().remove((java.awt.Component) ((Object) QuickChatPhraseCache.field_f));
          }
          boolean decompiledFrameRemainder0 = true;
          if (GuestPlayConfirmationForm.field_H != null) {
            var2 = GuestPlayConfirmationForm.field_H;
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (null == TrackTileSprites.field_s) {
              if (ChatMessageRecord.field_c == null) {
                var2 = AppletEventSupport.field_c;
                if (var4 != 0) {
                  var2 = ChatMessageRecord.field_c;
                  var2 = TrackTileSprites.field_s;
                }
              } else {
                var2 = ChatMessageRecord.field_c;
                if (var4 != 0) {
                  var2 = TrackTileSprites.field_s;
                }
              }
            } else {
              var2 = TrackTileSprites.field_s;
            }
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          QuickChatPhraseCache.field_f = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) QuickChatPhraseCache.field_f));
          QuickChatPhraseCache.field_f.setSize(AccountCreationResultPanel.field_pb, AccountCreationAndLoadingSupport.field_b);
          QuickChatPhraseCache.field_f.setVisible(true);
          if (param0 >= -54) {
            return;
          }
          boolean decompiledSharedTail0 = (var2 == TrackTileSprites.field_s);
          if (!decompiledSharedTail0) {
            QuickChatPhraseCache.field_f.setLocation(DualLinkNode.field_i, ActiveLevel.field_P);
            decompiledSharedTail0 = (var4 != 0);
          }
          if (decompiledSharedTail0) {
            var3 = TrackTileSprites.field_s.getInsets();
            QuickChatPhraseCache.field_f.setLocation(var3.left + DualLinkNode.field_i, ActiveLevel.field_P + var3.top);
          }
          QuickChatPhraseCache.field_f.addFocusListener((java.awt.event.FocusListener) (this));
          QuickChatPhraseCache.field_f.requestFocus();
          EditableTextField.field_M = true;
          AchievementAndResultResources.field_b = true;
          WeightedObjectCacheEntry.field_q = true;
          RotatedTrackSpriteFrames.field_c = false;
          SecondaryNodeDeque.field_c = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) (var2), "re.LA(" + param0 + ')');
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
          stackIn_5_1 = new StringBuilder().append("re.windowClosing(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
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
          stackIn_5_1 = new StringBuilder().append("re.update(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    final void showErrorPage(String param0, byte param1) {
        try {
          RuntimeException stackIn_14_0 = null;
          StringBuilder stackIn_14_1 = null;
          String stackIn_15_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_e) {
              return;
            }
            this.field_e = true;
            System.out.println("error_game_" + param0);
            try {
              JavaScriptBridge.callWithoutArguments((byte) -7, "loggedout", CachedArchiveSource.getActiveApplet((byte) 77));
              if (param1 != 100) {
                this.getAppletContext();
              }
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
            stackIn_14_0 = var3_ref2;
            stackIn_14_1 = new StringBuilder().append("re.PA(");
            if (param0 == null) {
              stackIn_15_2 = "null";
            } else {
              stackIn_15_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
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
          if (AppletEventSupport.field_c == this &&
            !OverlayAndSoundEffectState.field_a) {
            WeightedObjectCacheEntry.field_q = true;
            if (ButtonWidget.field_F &&
              -SecondaryNodeDeque.field_c + ChatHistoryUpdates.correctedCurrentTimeMillis(false) > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (GamePacketAndLoginState.field_b > var2.width) {
                  return;
                }
                if (var2.height < GameScreenMenuLayout.field_g) {
                  return;
                }
              }
              RotatedTrackSpriteFrames.field_c = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_23_0 = var2_ref;
          stackIn_23_1 = new StringBuilder().append("re.paint(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final boolean allowAppletStartup(byte param0) {
        return true;
    }

    final static int getSessionMenuWidth(int param0) {
        RuntimeException var1 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 48) {
            field_c = (BitmapFont) null;
          }
          stackIn_4_0 = -DisplayNameSelectionPanel.field_D + MenuSelectionState.field_b;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "re.SA(" + param0 + ')');
        }
    }

    public final void stop() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == AppletEventSupport.field_c &&
            !OverlayAndSoundEffectState.field_a) {
            DebouncedFieldValidator.field_a = 4000L + ChatHistoryUpdates.correctedCurrentTimeMillis(false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "re.stop()");
        }
    }

    abstract void shutdown(int param0);

    public final void start() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AppletEventSupport.field_c == this &&
            !OverlayAndSoundEffectState.field_a) {
            DebouncedFieldValidator.field_a = 0L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "re.start()");
        }
    }

    protected GameApplet() {
        this.field_e = false;
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          AchievementAndResultResources.field_b = true;
          WeightedObjectCacheEntry.field_q = true;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_5_0 = runtimeException;
          stackIn_5_1 = new StringBuilder().append("re.focusGained(");
          if (param0 == null) {
            stackIn_6_2 = "null";
          } else {
            stackIn_6_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void run() {
        try {
          boolean stackIn_64_0 = false;
          int stackIn_80_0 = 0;
          int stackIn_80_1 = 0;
          int stackIn_97_0 = 0;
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
          var5 = TrackController.field_F ? 1 : 0;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (null != PlatformTaskDispatcher.field_e) {
                var1 = PlatformTaskDispatcher.field_e.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  -1 != ((String) (var1)).indexOf("apple")) {
                  var2 = PlatformTaskDispatcher.field_g;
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
                    this.showErrorPage("wrongjava", (byte) 100);
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_64_0 = ConfirmedEmailAvailabilityValidator.isAsciiDigit(-123, var2.charAt(var3));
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
                      if (AsyncUrlDownload.isDecimalInteger(false, (CharSequence) ((Object) var4)) &&
                        !(InboundPacketAndTextSupport.parseDecimalInteger((CharSequence) ((Object) var4), 10) >= 10)) {
                        this.showErrorPage("wrongjava", (byte) 100);
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (null != PlatformTaskDispatcher.field_g))) {
                stackIn_64_0 = PlatformTaskDispatcher.field_g.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_64_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (PlatformTaskDispatcher.field_g.length() > var1_int) {
                    var3 = PlatformTaskDispatcher.field_g.charAt(var1_int);
                    stackIn_80_0 = -49;
                    stackIn_80_1 = ~var3;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_80_0 >= stackIn_80_1 && (57 >= var3 ||
                      var5 != 0))) {
                      var1_int++;
                      var2_int = var2_int * 10 - 48 + var3;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_80_0 = ~var2_int;
                    stackIn_80_1 = -6;
                  }
                  if (stackIn_80_0 > stackIn_80_1) {
                    break;
                  }
                  ButtonWidget.field_F = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = AppletEventSupport.field_c;
                if (ChatMessageRecord.field_c != null) {
                  var1 = ChatMessageRecord.field_c;
                }
                var2_ref = PlatformTaskDispatcher.field_m;
                if (null != var2_ref) {
                  try {
                    var2_ref.invoke(var1, new Object[]{Boolean.TRUE});
                  } catch (java.lang.Throwable decompiledCaughtParameter0) {
                    decompiledCaughtException = decompiledCaughtParameter0;
                    var3_ref_Throwable = decompiledCaughtException;
                  }
                }
                RandomAccessCacheFile.recordMaximumHeapMegabytes((byte) 46);
                this.replaceGameCanvas(-121);
                ClientRasterAndDialogState.field_b = EmailAndRasterSupport.createComponentRasterBuffer(AccountCreationResultPanel.field_pb, true, AccountCreationAndLoadingSupport.field_b, (java.awt.Component) ((Object) QuickChatPhraseCache.field_f));
                this.initialise((byte) 122);
                MidiInstrumentNoteUsage.field_i = SliderWidget.createGameClock(-17514);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (0L != DebouncedFieldValidator.field_a) {
                    stackIn_97_0 = compareLongs(DebouncedFieldValidator.field_a, ChatHistoryUpdates.correctedCurrentTimeMillis(false));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_97_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    DebouncedFieldValidator.field_f = MidiInstrumentNoteUsage.field_i.waitAndCountTicks((byte) 120, GameServiceMode.field_f);
                    stackIn_97_0 = 0;
                  }
                  var3 = stackIn_97_0;
                  do {
                    if (!(DebouncedFieldValidator.field_f > var3)) {
                      this.renderAppletFrame(57);
                      AppletEventSupport.postAwtWakeupEvent(QuickChatPhraseCache.field_f, (byte) -127, ClientPlatformState.field_c);
                      break;
                    }
                    this.processClientTick(8865);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              WeightedObjectCache.reportClientError((Throwable) (var1), 0, (String) null);
              this.showErrorPage("crash", (byte) 100);
            }
            this.shutdownApplet(-122, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw LevelGrid.toClientException((Throwable) (var1), "re.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    final static void printClientError(byte param0, String param1) {
        if (param0 != 53) {
          GameApplet.printClientError((byte) 113, (String) null);
        }
        System.out.println("Error: " + AchievementIconResources.replaceSubstring(param1, (byte) -82, "\n", "%0a"));
    }

    abstract void clearStatics(int param0);

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public static void clearGameAppletReferences(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 > -70) {
            field_k = true;
          }
          field_c = null;
          field_g = null;
          field_m = null;
          field_f = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "re.QA(" + param0 + ')');
        }
    }

    abstract void initialise(byte param0);

    private final void processClientTick(int param0) {
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        Object var6 = null;
        try {
          var2_long = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
          var4 = FrameTimingAndBoardControlState.field_g[RegistrationAgreementPane.field_G];
          FrameTimingAndBoardControlState.field_g[RegistrationAgreementPane.field_G] = var2_long;
          if (param0 != 8865) {
            this.focusLost((java.awt.event.FocusEvent) null);
          }
          RegistrationAgreementPane.field_G = 1 + RegistrationAgreementPane.field_G & 31;
          if (var4 != 0L &&
            var2_long <= var4) {
          }
          var6 = this;
          synchronized (var6) {
            EditableTextField.field_M = AchievementAndResultResources.field_b;
          }
          this.updateClient(false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "re.RA(" + param0 + ')');
        }
    }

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
          if (null != TrackTileSprites.field_s) {
            stackIn_4_0 = null;
            return (String) (stackIn_4_0);
          }
          if (ChatMessageRecord.field_c != null &&
            this != ChatMessageRecord.field_c) {
            stackIn_12_0 = ChatMessageRecord.field_c.getParameter(param0);
            return stackIn_12_0;
          }
          stackIn_14_0 = super.getParameter(param0);
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_18_0 = var2;
          stackIn_18_1 = new StringBuilder().append("re.getParameter(");
          if (param0 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_10_0 = null;
        java.net.URL stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (TrackTileSprites.field_s != null) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (ChatMessageRecord.field_c != null &&
            this != ChatMessageRecord.field_c) {
            stackIn_10_0 = ChatMessageRecord.field_c.getDocumentBase();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getDocumentBase();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "re.getDocumentBase()");
        }
    }

    final void startApplet(int param0, int param1, int param2, String param3, int param4, int param5, int param6) {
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
          var9 = TrackController.field_F ? 1 : 0;
          try {
            try {
              if (null != AppletEventSupport.field_c) {
                MenuSelectionState.field_g = MenuSelectionState.field_g + 1;
                if (3 > MenuSelectionState.field_g) {
                  this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                  return;
                }
                this.showErrorPage("alreadyloaded", (byte) 100);
                return;
              }
              if (param6 != 10) {
                this.run();
              }
              AppletEventSupport.field_c = this;
              AccountCreationResultPanel.field_pb = param4;
              GamePacketAndLoginState.field_b = param4;
              GameKeyHandler.field_a = param2;
              ActiveLevel.field_P = 0;
              DualLinkNode.field_i = 0;
              AccountCreationAndLoadingSupport.field_b = param5;
              GameScreenMenuLayout.field_g = param5;
              AppletAndRankingState.field_b = CachedArchiveSource.getActiveApplet((byte) 77);
              dupTemp$0 = new PlatformTaskDispatcher(param0, param3, param1, true);
              ClientPlatformState.field_c = dupTemp$0;
              field_f = dupTemp$0;
              var8 = ClientPlatformState.field_c.requestThreadStart(1, (Runnable) (this), 64);
              while (true) {
                if (var8.status == 0) {
                  MidiInstrumentNoteUsage.sleepMillis(10L, false);
                  if (var9 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              WeightedObjectCache.reportClientError(var8_ref, 0, (String) null);
              this.showErrorPage("crash", (byte) 100);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_24_0 = var8_ref2;
            stackIn_24_1 = new StringBuilder().append("re.KA(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
            if (param3 == null) {
              stackIn_25_2 = "null";
            } else {
              stackIn_25_2 = "{...}";
            }
            throw LevelGrid.toClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != TrackTileSprites.field_s) {
          return null;
        }
        if (ChatMessageRecord.field_c != null &&
          this != ChatMessageRecord.field_c) {
          return ChatMessageRecord.field_c.getCodeBase();
        }
        return super.getCodeBase();
    }

    private final void renderAppletFrame(int param0) {
        int fieldTemp$1 = 0;
        RuntimeException runtimeException = null;
        long var2_long = 0L;
        long var4 = 0L;
        int var6_int = 0;
        RuntimeException decompiledCaughtException = null;
        java.awt.Insets var6 = null;
        try {
          var2_long = ChatHistoryUpdates.correctedCurrentTimeMillis(false);
          var4 = BufferedSocket.field_a[FrameTimingAndBoardControlState.field_f];
          BufferedSocket.field_a[FrameTimingAndBoardControlState.field_f] = var2_long;
          if (param0 != 57) {
            field_g = (StandardContentDialog) null;
          }
          FrameTimingAndBoardControlState.field_f = FrameTimingAndBoardControlState.field_f + 1 & 31;
          if (var4 != 0L &&
            var2_long > var4) {
            var6_int = (int)(-var4 + var2_long);
            PendingProgressSubmission.field_p = (32000 + (var6_int >> 1)) / var6_int;
          }
          fieldTemp$1 = ViewportSizingController.field_g;
          ViewportSizingController.field_g = ViewportSizingController.field_g + 1;
          if (50 < fieldTemp$1) {
            WeightedObjectCacheEntry.field_q = true;
            ViewportSizingController.field_g = ViewportSizingController.field_g - 50;
            QuickChatPhraseCache.field_f.setSize(AccountCreationResultPanel.field_pb, AccountCreationAndLoadingSupport.field_b);
            QuickChatPhraseCache.field_f.setVisible(true);
            if (null != TrackTileSprites.field_s &&
              GuestPlayConfirmationForm.field_H == null) {
              var6 = TrackTileSprites.field_s.getInsets();
              QuickChatPhraseCache.field_f.setLocation(DualLinkNode.field_i + var6.left, ActiveLevel.field_P + var6.top);
              if (TrackController.field_F) {
                QuickChatPhraseCache.field_f.setLocation(DualLinkNode.field_i, ActiveLevel.field_P);
              }
            } else {
              QuickChatPhraseCache.field_f.setLocation(DualLinkNode.field_i, ActiveLevel.field_P);
            }
          }
          this.drawFrame(160);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "re.IA(" + param0 + ')');
        }
    }

    private final void shutdownApplet(int param0, boolean param1) {
        Exception exception = null;
        Throwable throwable = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        try {
          var3 = this;
          synchronized (var3) {
            if (OverlayAndSoundEffectState.field_a) {
              return;
            }
            OverlayAndSoundEffectState.field_a = true;
          }
          if (param0 >= -113) {
            this.run();
          }
          if (null != ChatMessageRecord.field_c) {
            ChatMessageRecord.field_c.destroy();
          }
          try {
            this.shutdown(-24452);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (QuickChatPhraseCache.field_f != null) {
            try {
              QuickChatPhraseCache.field_f.removeFocusListener((java.awt.event.FocusListener) (this));
              QuickChatPhraseCache.field_f.getParent().remove((java.awt.Component) ((Object) QuickChatPhraseCache.field_f));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (ClientPlatformState.field_c != null) {
            try {
              ClientPlatformState.field_c.shutdown((byte) -126);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.clearStatics(105);
          if (null != TrackTileSprites.field_s) {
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
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "re.JA(" + param0 + ',' + param1 + ')');
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    abstract void updateClient(boolean param0);

    static {
        field_k = false;
        field_m = "Email: ";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
