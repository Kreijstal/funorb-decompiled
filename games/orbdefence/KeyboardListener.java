/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class KeyboardListener implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static RgbSprite[] field_d;
    static int field_a;
    static int[] field_c;
    static byte[][] field_b;

    public static void resetStaticState(int param0) {
        field_d = null;
        field_b = (byte[][]) null;
        field_c = null;
        if (param0 < 9) {
          field_a = 6;
        }
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        RuntimeException var2 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ArchiveLoadStage.field_b == null) {
            return;
          }
          EmailFormatValidator.field_p = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("qh.focusLost(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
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
          if (ArchiveLoadStage.field_b != null) {
            ClientClockAndIntroState.field_c = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              WhirlpoolLookupTables.field_a.length > var2_int) {
              var2_int = WhirlpoolLookupTables.field_a[var2_int] & -129;
            } else {
              var2_int = -1;
            }
            if (EmailFormatValidator.field_p >= 0 &&
              var2_int >= 0) {
              BoundedRandomAccessFile.field_i[EmailFormatValidator.field_p] = ~var2_int;
              EmailFormatValidator.field_p = 1 + EmailFormatValidator.field_p & 127;
              if (DelegatingCanvas.field_b == EmailFormatValidator.field_p) {
                EmailFormatValidator.field_p = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_15_0 = runtimeException;
          stackIn_15_1 = new StringBuilder().append("qh.keyReleased(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        RuntimeException stackIn_24_0 = null;
        StringBuilder stackIn_24_1 = null;
        String stackIn_25_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (null != ArchiveLoadStage.field_b) {
            ClientClockAndIntroState.field_c = 0;
            var2_int = param0.getKeyCode();
            if (0 <= var2_int &&
              WhirlpoolLookupTables.field_a.length > var2_int) {
              var2_int = WhirlpoolLookupTables.field_a[var2_int];
              if ((var2_int & 128) != 0) {
                var2_int = -1;
              }
            } else {
              var2_int = -1;
            }
            if (EmailFormatValidator.field_p >= 0 &&
              var2_int >= 0) {
              BoundedRandomAccessFile.field_i[EmailFormatValidator.field_p] = var2_int;
              EmailFormatValidator.field_p = EmailFormatValidator.field_p + 1 & 127;
              if (DelegatingCanvas.field_b == EmailFormatValidator.field_p) {
                EmailFormatValidator.field_p = -1;
              }
            }
            if (var2_int >= 0) {
              var3 = 127 & 1 + KeyboardEventWriteCursor.field_a;
              if (var3 != ProxySocketConnector.field_g) {
                NanoFrameTimer.field_g[KeyboardEventWriteCursor.field_a] = var2_int;
                ByteStorage.field_b[KeyboardEventWriteCursor.field_a] = (char)0;
                KeyboardEventWriteCursor.field_a = var3;
              }
            }
            var3Lifetime1 = param0.getModifiers();
            if ((10 & var3Lifetime1) == 0 &&
              var2_int != 85 &&
              var2_int != 10) {
              return;
            }
            param0.consume();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_24_0 = var2;
          stackIn_24_1 = new StringBuilder().append("qh.keyPressed(");
          if (param0 == null) {
            stackIn_25_2 = "null";
          } else {
            stackIn_25_2 = "{...}";
          }
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) stackIn_24_0), ((StringBuilder) (Object) stackIn_24_1).append(stackIn_25_2).append(')').toString());
        }
    }

    final static String getAccountLookupIdentifier(int param0) {
        if (ParagraphTextPainter.field_g == PacketBuffer.field_m) {
          return ModalDialogHost.field_G;
        }
        if (!RichTextLayout.field_u.hasValidationResponse(false)) {
          return RichTextLayout.field_u.getCheckedName(-63);
        }
        int var1 = -5 % ((29 - param0) / 53);
        if (FriendLookupAndAwardSupport.field_c != PacketBuffer.field_m) {
          return RasterStateSnapshot.field_k;
        }
        return RichTextLayout.field_u.getCheckedName(-118);
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (ArchiveLoadStage.field_b != null) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 &&
              var2_int != 65535 &&
              ValidatedTextField.isSupportedCp1252KeyCharacter((char) var2_int, 0)) {
              var3 = 127 & 1 + KeyboardEventWriteCursor.field_a;
              if (var3 != ProxySocketConnector.field_g) {
                NanoFrameTimer.field_g[KeyboardEventWriteCursor.field_a] = -1;
                ByteStorage.field_b[KeyboardEventWriteCursor.field_a] = (char)var2_int;
                KeyboardEventWriteCursor.field_a = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "qh.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    final static int[] createAwardResultArray(int param0) {
        if (param0 != 8) {
          KeyboardListener.getAccountLookupIdentifier(122);
          return new int[8];
        }
        return new int[8];
    }

    static {
        field_c = new int[12];
        field_b = new byte[1000][];
        field_c[9] = 1;
        field_c[2] = 1;
        field_c[6] = 10;
        field_c[7] = 1;
        field_c[4] = 500;
        field_c[10] = 10;
        field_c[0] = 1;
        field_c[8] = 1;
        field_c[1] = 1;
        field_c[3] = 10;
        field_c[5] = 1;
        field_c[11] = 500;
    }
}
