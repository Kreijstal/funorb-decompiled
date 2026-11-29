/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameKeyHandler implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static String field_b;
    static String field_f;
    static int field_a;
    static int[] field_e;
    static String field_c;
    static int field_d;

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3Lifetime1;
        try {
          if (null == RichTextLayout.field_o) {
            return;
          }
          SecondaryNodeQueueWithCursor.field_f = 0;
          var2_int = param0.getKeyCode();
          if (0 <= var2_int &&
            KeyCodeAndFontSupport.field_c.length > var2_int) {
            var2_int = KeyCodeAndFontSupport.field_c[var2_int];
            if ((var2_int & 128) != 0) {
              var2_int = -1;
            }
          } else {
            var2_int = -1;
          }
          if (GameScreen.keyQueueWrite >= 0 &&
            var2_int >= 0) {
            LoginAndAchievementPackets.keyQueue[GameScreen.keyQueueWrite] = var2_int;
            GameScreen.keyQueueWrite = GameScreen.keyQueueWrite + 1 & 127;
            if (WeightedObjectCache.keyQueueRead == GameScreen.keyQueueWrite) {
              GameScreen.keyQueueWrite = -1;
            }
          }
          if (var2_int >= 0) {
            var3 = ActiveLevel.field_V + 1 & 127;
            if (field_d != var3) {
              DropTargetWidgetContainer.field_K[ActiveLevel.field_V] = var2_int;
              AsyncRequest.field_o[ActiveLevel.field_V] = (char)0;
              ActiveLevel.field_V = var3;
            }
          }
          var3Lifetime1 = param0.getModifiers();
          if ((var3Lifetime1 & 10) == 0 &&
            85 != var2_int &&
            10 != var2_int) {
            return;
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("lj.keyPressed(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (RichTextLayout.field_o != null) {
            SecondaryNodeQueueWithCursor.field_f = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              KeyCodeAndFontSupport.field_c.length > var2_int) {
              var2_int = -129 & KeyCodeAndFontSupport.field_c[var2_int];
            } else {
              var2_int = -1;
            }
            if (GameScreen.keyQueueWrite >= 0 &&
              0 <= var2_int) {
              LoginAndAchievementPackets.keyQueue[GameScreen.keyQueueWrite] = ~var2_int;
              GameScreen.keyQueueWrite = 1 + GameScreen.keyQueueWrite & 127;
              if (GameScreen.keyQueueWrite == WeightedObjectCache.keyQueueRead) {
                GameScreen.keyQueueWrite = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_15_0 = runtimeException;
          stackIn_15_1 = new StringBuilder().append("lj.keyReleased(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 > 91) {
          field_f = null;
          field_b = null;
          field_e = null;
          field_c = null;
          return;
        }
        field_e = (int[]) null;
        field_f = null;
        field_b = null;
        field_e = null;
        field_c = null;
    }

    final static void insertNodeBefore(IntrusiveNode param0, IntrusiveNode param1, int param2) {
        try {
          if (null != param1.previous) {
            param1.unlink(-91);
          }
          if (param2 > -124) {
            field_a = -44;
          }
          param1.next = param0;
          param1.previous = param0.previous;
          param1.previous.next = param1;
          param1.next.previous = param1;
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "lj.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static void closeGameSocket(byte param0) {
        if (param0 >= 111) {
          if (CanvasInputAndProgressSupport.field_i != null) {
            CanvasInputAndProgressSupport.field_i.close(16777215);
            CanvasInputAndProgressSupport.field_i = null;
          }
          return;
        }
        GameKeyHandler.clearStaticReferences(-39);
        if (CanvasInputAndProgressSupport.field_i != null) {
          CanvasInputAndProgressSupport.field_i.close(16777215);
          CanvasInputAndProgressSupport.field_i = null;
        }
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (RichTextLayout.field_o != null) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 &&
              var2_int != 65535 &&
              NameSuggestionsPanel.isSupportedCp1252KeyCharacter(-92, (char) var2_int)) {
              var3 = 1 + ActiveLevel.field_V & 127;
              if (field_d != var3) {
                DropTargetWidgetContainer.field_K[ActiveLevel.field_V] = -1;
                AsyncRequest.field_o[ActiveLevel.field_V] = (char)var2_int;
                ActiveLevel.field_V = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "lj.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (null == RichTextLayout.field_o) {
            return;
          }
          GameScreen.keyQueueWrite = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("lj.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    static {
        int var1 = 0;
        int var2 = 0;
        int var0;
        field_b = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_f = "You cannot play this level yet. Create a free account to store your progress. If you have an account, log in to start at any level you've reached.";
        field_e = new int[256];
        field_c = "Please send me news and updates (I can unsubscribe at any time)";
        field_d = 0;
        for (var1 = 0; var1 < 256; var1++) {
          var0 = var1;
          for (var2 = 0; 8 > var2; var2++) {
            if (1 != (1 & var0)) {
              var0 = var0 >>> 1;
            } else {
              var0 = var0 >>> 1 ^ -306674912;
            }
          }
          field_e[var1] = var0;
        }
    }
}
