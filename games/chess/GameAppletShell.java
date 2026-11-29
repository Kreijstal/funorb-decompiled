/*
 * Decompiled by CFR-JS 0.4.0.
 */
public abstract class GameAppletShell extends java.applet.Applet implements Runnable, java.awt.event.FocusListener, java.awt.event.WindowListener {
    static int[] field_d;
    static IntrusiveDeque field_j;
    boolean field_g;
    static RgbSprite field_e;
    static String field_k;
    public static boolean field_b;
    public static int field_c;
    public static boolean field_l;
    public static int field_f;
    public static int field_a;
    public static boolean field_h;
    public static boolean field_i;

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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    public final void windowActivated(java.awt.event.WindowEvent param0) {
    }

    abstract void initializeGame(int param0);

    final static void writeChessAchievementSubmission(ChessAchievementSubmission param0, int param1, int param2) {
        RuntimeException runtimeException = null;
        BitPacketBuffer var3 = null;
        int var4 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3 = EditableTextField.field_U;
          var3.writeCipheredByte(param2, -65);
          var3.position = var3.position + 1;
          var4 = var3.position;
          var3.writeByte(1, (byte) -114);
          var3.writeByte(param0.field_q, (byte) 124);
          if (param1 != 15079) {
            field_d = (int[]) null;
          }
          var3.writeByte(param0.field_m, (byte) -90);
          var3.writeInt(param0.field_r, (byte) -81);
          var3.writeInt(param0.field_s, (byte) -81);
          var3.writeInt(param0.field_o, (byte) -81);
          var3.writeInt(param0.field_n, (byte) -81);
          var3.appendCrc32(var4, (byte) -126);
          var3.backpatchByteLength(var3.position - var4, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_8_0 = runtimeException;
          stackIn_8_1 = new StringBuilder().append("fa.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public abstract void init();

    public final static void provideLoaderApplet(java.applet.Applet param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          ChessBoardRenderer.field_B = param0;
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void renderFrame(boolean param0);

    public final synchronized void paint(java.awt.Graphics param0) {
        java.awt.Rectangle var2 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          if (BitPacketBuffer.field_w == this &&
            !ChessMenuAndNotationSupport.field_a) {
            WhirlpoolAndBrowserSupport.field_W = true;
            if (HighscoreAndSpriteSupport.field_l &&
              ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2) - GzipInflater.field_g > 1000L) {
              var2 = param0.getClipBounds();
              if (var2 != null) {
                if (LobbyActionAndBoardResources.field_c > var2.width) {
                  return;
                }
                if (PasswordFieldRenderer.field_H > var2.height) {
                  return;
                }
              }
              ArchiveLoadingTask.field_a = true;
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_25_0 = var2_ref;
          stackIn_25_1 = new StringBuilder().append("fa.paint(");
          if (param0 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SpriteDecodeAndDisplaySupport.field_f = true;
          WhirlpoolAndBrowserSupport.field_W = true;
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    abstract void prepareGameShutdown(byte param0);

    public final void windowClosed(java.awt.event.WindowEvent param0) {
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
    }

    final void showErrorPage(String param0, int param1) {
        try {
          RuntimeException stackIn_15_0 = null;
          StringBuilder stackIn_15_1 = null;
          String stackIn_16_2 = null;
          Throwable decompiledCaughtException = null;
          Throwable var3 = null;
          Exception var3_ref = null;
          RuntimeException var3_ref2 = null;
          try {
            if (this.field_g) {
              return;
            }
            this.field_g = true;
            System.out.println("error_game_" + param0);
            try {
              JavaScriptBridge.callWithoutArguments(true, "loggedout", ArrayWidgetContainer.getActiveApplet(81));
              if (param1 != -58) {
                GameAppletShell.clearAppletShellResources((byte) -79);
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
            stackIn_15_0 = var3_ref2;
            stackIn_15_1 = new StringBuilder().append("fa.I(");
            if (param0 == null) {
              stackIn_16_2 = "null";
            } else {
              stackIn_16_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void windowDeiconified(java.awt.event.WindowEvent param0) {
    }

    public final void windowOpened(java.awt.event.WindowEvent param0) {
    }

    public final void stop() {
        if (BitPacketBuffer.field_w != this ||
          ChessMenuAndNotationSupport.field_a) {
          return;
        }
        try {
          FieldValidationResult.field_b = 4000L + ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fa.stop()");
        }
    }

    public final void start() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == BitPacketBuffer.field_w &&
            !ChessMenuAndNotationSupport.field_a) {
            FieldValidationResult.field_b = 0L;
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fa.start()");
        }
    }

    public final java.net.URL getCodeBase() {
        RuntimeException var1;
        if (null != AccountAndLobbyOverlaySupport.field_a) {
          return null;
        }
        if (null != ChessBoardRenderer.field_B &&
          this != ChessBoardRenderer.field_B) {
          return ChessBoardRenderer.field_B.getCodeBase();
        }
        return super.getCodeBase();
    }

    final static LobbyChatMessage readLobbyChatMessage(int param0, boolean param1) {
        boolean stackIn_5_0 = false;
        int stackIn_15_0 = 0;
        int[] stackIn_39_0 = null;
        LobbyChatMessage stackIn_43_0 = null;
        Throwable decompiledCaughtException = null;
        BitPacketBuffer var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        QuickChatPhraseDefinition var6 = null;
        Exception var6_ref = null;
        int var7 = 0;
        var7 = Chess.field_G;
        try {
          var2 = GameConnectionStage.field_h;
          var3 = var2.readUnsignedByte(-118);
          stackIn_5_0 = ((128 & var3) != 0);
          LobbyActionPackets.field_c = stackIn_5_0;
          GameConnectionStage.field_b = var3 & 127;
          TextLineMetrics.field_a = var2.readUnsignedByte(-118);
          EmailSyntaxResult.field_e = var2.readLong((byte) 115);
          if (GameConnectionStage.field_b == 2) {
            AccountAndContactSupport.field_a = var2.readUnsignedShort(674914976);
            ClientClockAndDisplaySupport.field_a = var2.readUnsignedMedium(1389913160);
            if (var7 != 0) {
              AccountAndContactSupport.field_a = 0;
              ClientClockAndDisplaySupport.field_a = 0;
            }
          } else {
            AccountAndContactSupport.field_a = 0;
            ClientClockAndDisplaySupport.field_a = 0;
          }
          stackIn_15_0 = (var2.readUnsignedByte(-107) != 1) ? 0 : 1;
          var4 = stackIn_15_0;
          MusicVolumeAndChatState.field_a = var2.readString(param0 + param0);
          if (var4 == 0) {
            LobbyActionAndArchiveSupport.field_e = MusicVolumeAndChatState.field_a;
          }
          if (var4 != 0 ||
            var7 != 0) {
            LobbyActionAndArchiveSupport.field_e = var2.readString(0);
          }
          if (1 != GameConnectionStage.field_b &&
            GameConnectionStage.field_b != 4) {
            EditableTextField.field_M = 0;
            ArrayWidgetContainer.field_H = null;
            if (var7 != 0) {
              EditableTextField.field_M = var2.readUnsignedShort(674914976);
              ArrayWidgetContainer.field_H = var2.readString(0);
            }
          } else {
            EditableTextField.field_M = var2.readUnsignedShort(674914976);
            ArrayWidgetContainer.field_H = var2.readString(0);
          }
          if (!param1) {
            HuffmanCodec.field_g = LobbyContactSupport.readHuffmanCompressedText(var2, 80, (byte) 89);
            FieldValidationResult.field_d = null;
          }
          if (param1 ||
            var7 != 0) {
            var5 = var2.readUnsignedShort(674914976);
            try {
              var6 = ProxyAuthenticationRequiredException.field_b.getQuickChatPhraseDefinition((byte) 79, var5);
              HuffmanCodec.field_g = var6.getPhrasePreviewText((byte) -125);
              if (!LobbyActionAndArchiveSupport.field_e.equals(LobbyWidget.field_J)) {
                stackIn_39_0 = var6.field_u;
              } else {
                stackIn_39_0 = null;
              }
              FieldValidationResult.field_d = stackIn_39_0;
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var6_ref = (Exception) (Object) decompiledCaughtException;
              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) ((Object) var6_ref), (byte) -77, "CC1");
              FieldValidationResult.field_d = null;
              HuffmanCodec.field_g = null;
            }
          }
          stackIn_43_0 = new LobbyChatMessage(param1);
          return stackIn_43_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var2_ref = (RuntimeException) (Object) decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2_ref), "fa.K(" + param0 + ',' + param1 + ')');
        }
    }

    public final void windowIconified(java.awt.event.WindowEvent param0) {
    }

    public final void run() {
        try {
          boolean stackIn_64_0 = false;
          int stackIn_76_0 = 0;
          int stackIn_76_1 = 0;
          int stackIn_95_0 = 0;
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
          var5 = Chess.field_G;
          try {
            try {
              boolean decompiledFrameRemainder3 = true;
              boolean decompiledFrameRemainder2 = true;
              boolean decompiledFrameCompleted0 = true;
              if (PlatformTaskDispatcher.field_o != null) {
                var1 = PlatformTaskDispatcher.field_o.toLowerCase();
                if (((String) (var1)).indexOf("sun") != -1 ||
                  ((String) (var1)).indexOf("apple") != -1) {
                  var2 = PlatformTaskDispatcher.field_i;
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
                    this.showErrorPage("wrongjava", -58);
                    decompiledFrameRemainder3 = (var5 != 0);
                  }
                  if ((decompiledFrameRemainder3) &&
                    (var2.startsWith("1.6.0_"))) {
                    var3 = 6;
                    while (var2.length() > var3) {
                      stackIn_64_0 = QuickChatMenu.isAsciiDigit(-49, var2.charAt(var3));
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
                      if (ChatVisibilityAndAccountResultState.isDecimalInteger((byte) 88, (CharSequence) ((Object) var4)) &&
                        !(LogoMaterialRecord.parseDecimalInteger((CharSequence) ((Object) var4), 0) >= 10)) {
                        this.showErrorPage("wrongjava", -58);
                        decompiledFrameRemainder3 = (var5 != 0);
                      }
                    }
                  }
                }
              }
              if (((decompiledFrameRemainder3) && (decompiledFrameCompleted0)) &&
                (decompiledFrameRemainder2 = (PlatformTaskDispatcher.field_i != null))) {
                stackIn_64_0 = PlatformTaskDispatcher.field_i.startsWith("1.");
              }
              if ((decompiledFrameRemainder3) &&
                (decompiledFrameRemainder2) &&
                (stackIn_64_0)) {
                var1_int = 2;
                var2_int = 0;
                while (true) {
                  boolean decompiledFrameRemainder1 = true;
                  if (var1_int < PlatformTaskDispatcher.field_i.length()) {
                    var3 = PlatformTaskDispatcher.field_i.charAt(var1_int);
                    stackIn_76_0 = ~var3;
                    stackIn_76_1 = -49;
                    decompiledFrameRemainder1 = (var5 == 0);
                    if ((decompiledFrameRemainder1) && (stackIn_76_0 <= stackIn_76_1 &&
                      var3 <= 57)) {
                      var1_int++;
                      var2_int = var3 - 48 + var2_int * 10;
                      continue;
                    }
                  }
                  if (decompiledFrameRemainder1) {
                    stackIn_76_0 = ~var2_int;
                    stackIn_76_1 = -6;
                  }
                  if (stackIn_76_0 > stackIn_76_1) {
                    break;
                  }
                  HighscoreAndSpriteSupport.field_l = true;
                  break;
                }
              }
              if (decompiledFrameRemainder3) {
                var1 = BitPacketBuffer.field_w;
                if (null != ChessBoardRenderer.field_B) {
                  var1 = ChessBoardRenderer.field_B;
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
                LobbyInterfaceSupport.recordMaximumHeapMegabytes(75);
                this.recreateAppletCanvas((byte) 125);
                EncodedNameLoginCredentials.field_j = DualLinkDeque.createComponentRasterBuffer((java.awt.Component) ((Object) DirectByteStorage.field_h), (byte) -80, LogoMeshData.field_O, DisplayMode.field_c);
                this.initializeGame(2);
                WeightedLruCache.field_e = QuickChatPhraseDefinition.createStartupLogoScreen(-13154);
                do {
                  boolean decompiledFrameRemainder0 = true;
                  if (0L != FieldValidationResult.field_b) {
                    stackIn_95_0 = compareLongs(FieldValidationResult.field_b, ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2));
                    decompiledFrameRemainder0 = (var5 == 0);
                    if ((decompiledFrameRemainder0) &&
                      (stackIn_95_0 <= 0)) {
                      break;
                    }
                  }
                  if (decompiledFrameRemainder0) {
                    PasswordFieldRenderer.field_M = WeightedLruCache.field_e.waitAndCountTicks(DropTargetWidgetContainer.field_U, -102);
                    stackIn_95_0 = 0;
                  }
                  var3 = stackIn_95_0;
                  do {
                    if (!(PasswordFieldRenderer.field_M > var3)) {
                      this.renderAppletFrame((byte) 119);
                      ChessMatchStatsSubmission.postAwtWakeupEvent(MatchingFieldValidator.field_l, (byte) 111, DirectByteStorage.field_h);
                      break;
                    }
                    this.processClientTick(-120);
                    var3++;
                  } while (var5 == 0);
                } while (var5 == 0);
              }
            } catch (java.lang.Throwable decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var1 = decompiledCaughtException;
              ClientErrorAndIgnoreListSupport.reportClientError((Throwable) (var1), (byte) -77, (String) null);
              this.showErrorPage("crash", -58);
            }
            this.shutdownApplet((byte) 33, true);
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
            decompiledCaughtException = decompiledCaughtParameter2;
            var1 = (RuntimeException) (Object) decompiledCaughtException;
            throw SpriteGeometry.wrapClientException((Throwable) (var1), "fa.run()");
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    abstract void updateGameTick(byte param0);

    private final void processClientTick(int param0) {
        long var2_long = 0L;
        long var4 = 0L;
        Throwable decompiledCaughtException = null;
        RuntimeException var2 = null;
        Object var6 = null;
        try {
          var2_long = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          var4 = ContextMenuOverlayState.field_d[ChessScreenAndThemeSupport.field_b];
          ContextMenuOverlayState.field_d[ChessScreenAndThemeSupport.field_b] = var2_long;
          ChessScreenAndThemeSupport.field_b = ChessScreenAndThemeSupport.field_b + 1 & 31;
          if (param0 > -87) {
            return;
          }
          if (var4 != 0L &&
            var2_long <= var4) {
          }
          var6 = this;
          synchronized (var6) {
            TextFieldFrameRenderer.field_x = SpriteDecodeAndDisplaySupport.field_f;
          }
          this.updateGameTick((byte) 122);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = (RuntimeException) (Object) decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var2), "fa.J(" + param0 + ')');
        }
    }

    public final java.applet.AppletContext getAppletContext() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.applet.AppletContext stackIn_8_0 = null;
        java.applet.AppletContext stackIn_10_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AccountAndLobbyOverlaySupport.field_a != null) {
            stackIn_2_0 = null;
            return (java.applet.AppletContext) (stackIn_2_0);
          }
          if (null != ChessBoardRenderer.field_B &&
            ChessBoardRenderer.field_B != this) {
            stackIn_8_0 = ChessBoardRenderer.field_B.getAppletContext();
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getAppletContext();
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "fa.getAppletContext()");
        }
    }

    public final java.net.URL getDocumentBase() {
        RuntimeException var1 = null;
        Object stackIn_2_0 = null;
        java.net.URL stackIn_10_0 = null;
        java.net.URL stackIn_12_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (AccountAndLobbyOverlaySupport.field_a != null) {
            stackIn_2_0 = null;
            return (java.net.URL) (stackIn_2_0);
          }
          if (null != ChessBoardRenderer.field_B &&
            this != ChessBoardRenderer.field_B) {
            stackIn_10_0 = ChessBoardRenderer.field_B.getDocumentBase();
            return stackIn_10_0;
          }
          stackIn_12_0 = super.getDocumentBase();
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "fa.getDocumentBase()");
        }
    }

    private final void shutdownApplet(byte param0, boolean param1) {
        Exception exception = null;
        RuntimeException runtimeException = null;
        Object var3 = null;
        Throwable decompiledCaughtException = null;
        Throwable var3_ref = null;
        try {
          var3 = this;
          synchronized (var3) {
            if (ChessMenuAndNotationSupport.field_a) {
              return;
            }
            ChessMenuAndNotationSupport.field_a = true;
          }
          if (ChessBoardRenderer.field_B != null) {
            ChessBoardRenderer.field_B.destroy();
          }
          try {
            this.prepareGameShutdown((byte) 12);
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            exception = (Exception) (Object) decompiledCaughtException;
          }
          if (null != DirectByteStorage.field_h) {
            try {
              DirectByteStorage.field_h.removeFocusListener((java.awt.event.FocusListener) (this));
              DirectByteStorage.field_h.getParent().remove((java.awt.Component) ((Object) DirectByteStorage.field_h));
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          if (null != MatchingFieldValidator.field_l) {
            try {
              MatchingFieldValidator.field_l.shutdown(param0 - 33);
            } catch (java.lang.Exception decompiledCaughtParameter2) {
              decompiledCaughtException = decompiledCaughtParameter2;
              exception = (Exception) (Object) decompiledCaughtException;
            }
          }
          this.releaseGameResources((byte) 53);
          if (AccountAndLobbyOverlaySupport.field_a != null) {
            try {
              System.exit(0);
            } catch (java.lang.Throwable decompiledCaughtParameter3) {
              decompiledCaughtException = decompiledCaughtParameter3;
              var3_ref = decompiledCaughtException;
            }
          }
          System.out.println("Shutdown complete - clean:" + param1);
          if (param0 != 33) {
            field_d = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter4) {
          decompiledCaughtException = decompiledCaughtParameter4;
          runtimeException = (RuntimeException) (Object) decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fa.C(" + param0 + ',' + param1 + ')');
        }
    }

    abstract void releaseGameResources(byte param0);

    final void startApplet(int param0, int param1, String param2, int param3, int param4, int param5, int param6) {
        try {
          PlatformTaskDispatcher dupTemp$0 = null;
          RuntimeException stackIn_23_0 = null;
          StringBuilder stackIn_23_1 = null;
          String stackIn_24_2 = null;
          Throwable decompiledCaughtException = null;
          PlatformTask var8 = null;
          Throwable var8_ref = null;
          RuntimeException var8_ref2 = null;
          int var9 = 0;
          int var10 = 0;
          var10 = Chess.field_G;
          try {
            try {
              if (null != BitPacketBuffer.field_w) {
                NumericDateInputWidget.field_O = NumericDateInputWidget.field_O + 1;
                if (NumericDateInputWidget.field_O >= 3) {
                  this.showErrorPage("alreadyloaded", -58);
                  return;
                }
                this.getAppletContext().showDocument(this.getDocumentBase(), "_self");
                return;
              }
              DisplayMode.field_c = param5;
              LobbyActionAndBoardResources.field_c = param5;
              BitPacketBuffer.field_w = this;
              FramedTextWidgetRenderer.field_c = 0;
              ConfirmedEmailAvailabilityValidator.field_p = 0;
              AccountAndMenuSupport.field_a = param3;
              LogoMeshData.field_O = param0;
              PasswordFieldRenderer.field_H = param0;
              RegistrationAgreementPane.field_L = ArrayWidgetContainer.getActiveApplet(81);
              dupTemp$0 = new PlatformTaskDispatcher(param4, param2, param6, true);
              MatchingFieldValidator.field_l = dupTemp$0;
              ResourceArchive.field_g = dupTemp$0;
              var8 = MatchingFieldValidator.field_l.requestThreadStart(1, true, (Runnable) (this));
              var9 = 75 % ((-48 - param1) / 46);
              while (true) {
                if (var8.status == 0) {
                  AudioVolumeAndLobbyText.sleepMillis(10L, (byte) 62);
                  if (var10 == 0) {
                    continue;
                  }
                }
                break;
              }
            } catch (java.lang.Throwable decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var8_ref = decompiledCaughtException;
              ClientErrorAndIgnoreListSupport.reportClientError(var8_ref, (byte) -77, (String) null);
              this.showErrorPage("crash", -58);
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var8_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_23_0 = var8_ref2;
            stackIn_23_1 = new StringBuilder().append("fa.L(").append(param0).append(',').append(param1).append(',');
            if (param2 == null) {
              stackIn_24_2 = "null";
            } else {
              stackIn_24_2 = "{...}";
            }
            throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearAppletShellResources(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (param0 != -53) {
            field_k = (String) null;
          }
          field_d = null;
          field_e = null;
          field_k = null;
          field_j = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) var1), "fa.M(" + param0 + ')');
        }
    }

    public final void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_5_0 = null;
        StringBuilder stackIn_5_1 = null;
        String stackIn_6_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          SpriteDecodeAndDisplaySupport.field_f = false;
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
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_5_0), ((StringBuilder) (Object) stackIn_5_1).append(stackIn_6_2).append(')').toString());
        }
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
          var2_long = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          var4 = AwtRasterBuffer.field_f[AsyncUrlDownload.field_e];
          AwtRasterBuffer.field_f[AsyncUrlDownload.field_e] = var2_long;
          if (var4 != 0L &&
            var4 < var2_long) {
            var6_int = (int)(-var4 + var2_long);
            LobbyAndLogoSupport.field_a = ((var6_int >> 1) + 32000) / var6_int;
          }
          AsyncUrlDownload.field_e = AsyncUrlDownload.field_e + 1 & 31;
          fieldTemp$1 = MidiNoteMask.field_p;
          MidiNoteMask.field_p = MidiNoteMask.field_p + 1;
          if (50 < fieldTemp$1) {
            MidiNoteMask.field_p = MidiNoteMask.field_p - 50;
            WhirlpoolAndBrowserSupport.field_W = true;
            DirectByteStorage.field_h.setSize(DisplayMode.field_c, LogoMeshData.field_O);
            DirectByteStorage.field_h.setVisible(true);
            boolean decompiledSharedTail0 = (null != AccountAndLobbyOverlaySupport.field_a &&
              null == PasswordLoginCredentials.field_e);
            if (!decompiledSharedTail0) {
              DirectByteStorage.field_h.setLocation(ConfirmedEmailAvailabilityValidator.field_p, FramedTextWidgetRenderer.field_c);
              decompiledSharedTail0 = (Chess.field_G != 0);
            }
            if (decompiledSharedTail0) {
              var6 = AccountAndLobbyOverlaySupport.field_a.getInsets();
              DirectByteStorage.field_h.setLocation(var6.left + ConfirmedEmailAvailabilityValidator.field_p, var6.top + FramedTextWidgetRenderer.field_c);
            }
          }
          this.renderFrame(true);
          if (param0 < 116) {
            field_e = (RgbSprite) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fa.F(" + param0 + ')');
        }
    }

    public final void destroy() {
        RuntimeException runtimeException = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this == BitPacketBuffer.field_w &&
            !ChessMenuAndNotationSupport.field_a) {
            FieldValidationResult.field_b = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
            AudioVolumeAndLobbyText.sleepMillis(5000L, (byte) -92);
            ResourceArchive.field_g = null;
            this.shutdownApplet((byte) 33, false);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "fa.destroy()");
        }
    }

    public final void windowDeactivated(java.awt.event.WindowEvent param0) {
    }

    final synchronized void recreateAppletCanvas(byte param0) {
        Object var2 = null;
        java.awt.Insets var3 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        var4 = Chess.field_G;
        try {
          if (null != DirectByteStorage.field_h) {
            DirectByteStorage.field_h.removeFocusListener((java.awt.event.FocusListener) (this));
            DirectByteStorage.field_h.getParent().setBackground(java.awt.Color.black);
            DirectByteStorage.field_h.getParent().remove((java.awt.Component) ((Object) DirectByteStorage.field_h));
          }
          boolean decompiledFrameRemainder0 = true;
          if (PasswordLoginCredentials.field_e == null) {
            if (AccountAndLobbyOverlaySupport.field_a != null) {
              var2 = AccountAndLobbyOverlaySupport.field_a;
              decompiledFrameRemainder0 = (var4 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (null == ChessBoardRenderer.field_B) {
                var2 = BitPacketBuffer.field_w;
                if (var4 != 0) {
                  var2 = ChessBoardRenderer.field_B;
                  var2 = PasswordLoginCredentials.field_e;
                }
              } else {
                var2 = ChessBoardRenderer.field_B;
                if (var4 != 0) {
                  var2 = PasswordLoginCredentials.field_e;
                }
              }
            }
          } else {
            var2 = PasswordLoginCredentials.field_e;
          }
          ((java.awt.Container) (var2)).setLayout((java.awt.LayoutManager) null);
          DirectByteStorage.field_h = (java.awt.Canvas) ((Object) new DelegatingCanvas((java.awt.Component) (this)));
          ((java.awt.Container) (var2)).add((java.awt.Component) ((Object) DirectByteStorage.field_h));
          DirectByteStorage.field_h.setSize(DisplayMode.field_c, LogoMeshData.field_O);
          DirectByteStorage.field_h.setVisible(true);
          boolean decompiledSharedTail0 = (var2 == AccountAndLobbyOverlaySupport.field_a);
          if (!decompiledSharedTail0) {
            DirectByteStorage.field_h.setLocation(ConfirmedEmailAvailabilityValidator.field_p, FramedTextWidgetRenderer.field_c);
            decompiledSharedTail0 = (var4 != 0);
          }
          if (decompiledSharedTail0) {
            var3 = AccountAndLobbyOverlaySupport.field_a.getInsets();
            DirectByteStorage.field_h.setLocation(var3.left + ConfirmedEmailAvailabilityValidator.field_p, FramedTextWidgetRenderer.field_c + var3.top);
          }
          DirectByteStorage.field_h.addFocusListener((java.awt.event.FocusListener) (this));
          DirectByteStorage.field_h.requestFocus();
          TextFieldFrameRenderer.field_x = true;
          SpriteDecodeAndDisplaySupport.field_f = true;
          WhirlpoolAndBrowserSupport.field_W = true;
          ArchiveLoadingTask.field_a = false;
          GzipInflater.field_g = ClientClockAndDisplaySupport.correctedCurrentTimeMillis(2);
          if (param0 != 125) {
            field_k = (String) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SpriteGeometry.wrapClientException((Throwable) (var2), "fa.O(" + param0 + ')');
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
          if (AccountAndLobbyOverlaySupport.field_a != null) {
            stackIn_2_0 = null;
            return (String) (stackIn_2_0);
          }
          if (null != ChessBoardRenderer.field_B &&
            this != ChessBoardRenderer.field_B) {
            stackIn_8_0 = ChessBoardRenderer.field_B.getParameter(param0);
            return stackIn_8_0;
          }
          stackIn_10_0 = super.getParameter(param0);
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_14_0 = var2;
          stackIn_14_1 = new StringBuilder().append("fa.getParameter(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final boolean allowAppletStartup(int param0) {
        return true;
    }

    protected GameAppletShell() {
        this.field_g = false;
    }

    static {
        field_d = new int[4];
        field_j = new IntrusiveDeque();
        field_k = "Back";
    }

    private static int compareLongs(long left, long right) {
        return left < right ? -1 : (left == right ? 0 : 1);
    }
}
