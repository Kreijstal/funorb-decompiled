/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameKeyHandler implements java.awt.event.KeyListener, java.awt.event.FocusListener {
    static int field_c;
    static BitmapFont field_b;
    static int[] field_a;

    public final synchronized void keyReleased(java.awt.event.KeyEvent param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (ArchiveIndex.field_n != null) {
            MenuTheme.field_a = 0;
            var2_int = param0.getKeyCode();
            if (var2_int >= 0 &&
              SocketArchiveNetworkClient.field_w.length > var2_int) {
              var2_int = SocketArchiveNetworkClient.field_w[var2_int] & -129;
            } else {
              var2_int = -1;
            }
            if (TileRack.field_b >= 0 &&
              var2_int >= 0) {
              SpriteState.field_p[TileRack.field_b] = ~var2_int;
              TileRack.field_b = 127 & TileRack.field_b + 1;
              if (DisplayNameValidationCallback.field_a == TileRack.field_b) {
                TileRack.field_b = -1;
              }
            }
          }
          param0.consume();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_14_0 = runtimeException;
          stackIn_14_1 = new StringBuilder().append("ce.keyReleased(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(')').toString());
        }
    }

    final static boolean tryReadVariableLengthGamePacket(int param0) {
        if (param0 != 0) {
          GameKeyHandler.clearStaticReferences((byte) 110);
        }
        if (-1 == DisplayNameAndMenuLayout.field_a) {
          if (!TextLayout.tryReadGameConnectionBytes(1, 0)) {
            return false;
          }
          DisplayNameAndMenuLayout.field_a = WordLanguage.field_l.readUnsignedByte((byte) 34);
          WordLanguage.field_l.position = 0;
        }
        if (DisplayNameAndMenuLayout.field_a != -2) {
          return TextLayout.tryReadGameConnectionBytes(DisplayNameAndMenuLayout.field_a, param0 ^ 0);
        }
        if (!TextLayout.tryReadGameConnectionBytes(2, 0)) {
          return false;
        }
        DisplayNameAndMenuLayout.field_a = WordLanguage.field_l.readUnsignedShort((byte) -85);
        WordLanguage.field_l.position = 0;
        return TextLayout.tryReadGameConnectionBytes(DisplayNameAndMenuLayout.field_a, param0 ^ 0);
    }

    public final synchronized void focusLost(java.awt.event.FocusEvent param0) {
        try {
          if (ArchiveIndex.field_n != null) {
            TileRack.field_b = -1;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ce.focusLost(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void keyTyped(java.awt.event.KeyEvent param0) {
        int var2_int = 0;
        int var3 = 0;
        try {
          if (null != ArchiveIndex.field_n) {
            var2_int = param0.getKeyChar();
            if (var2_int != 0 && 65535 != var2_int &&
              ArchiveIndex.isSupportedCp1252KeyCharacter(-9904, (char) var2_int)) {
              var3 = 127 & ArchiveSourceManager.field_i + 1;
              if (PasswordValidator.field_l != var3) {
                GrowableIntArray.field_c[ArchiveSourceManager.field_i] = -1;
                DirectByteStorage.field_h[ArchiveSourceManager.field_i] = (char)var2_int;
                ArchiveSourceManager.field_i = var3;
              }
            }
          }
          param0.consume();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "ce.keyTyped(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    public final void focusGained(java.awt.event.FocusEvent param0) {
    }

    public final synchronized void keyPressed(java.awt.event.KeyEvent param0) {
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var3Lifetime1;
        try {
          if (ArchiveIndex.field_n != null) {
            MenuTheme.field_a = 0;
            var2_int = param0.getKeyCode();
            if (0 <= var2_int &&
              SocketArchiveNetworkClient.field_w.length > var2_int) {
              var2_int = SocketArchiveNetworkClient.field_w[var2_int];
              if (0 != (128 & var2_int)) {
                var2_int = -1;
              }
            } else {
              var2_int = -1;
            }
            if (TileRack.field_b >= 0 &&
              var2_int >= 0) {
              SpriteState.field_p[TileRack.field_b] = var2_int;
              TileRack.field_b = TileRack.field_b + 1 & 127;
              if (TileRack.field_b == DisplayNameValidationCallback.field_a) {
                TileRack.field_b = -1;
              }
            }
            if (var2_int >= 0) {
              var3 = 1 + ArchiveSourceManager.field_i & 127;
              if (PasswordValidator.field_l != var3) {
                GrowableIntArray.field_c[ArchiveSourceManager.field_i] = var2_int;
                DirectByteStorage.field_h[ArchiveSourceManager.field_i] = (char)0;
                ArchiveSourceManager.field_i = var3;
              }
            }
            var3Lifetime1 = param0.getModifiers();
            if ((var3Lifetime1 & 10) != 0) {
              param0.consume();
              return;
            }
            if (var2_int == 85) {
              param0.consume();
              return;
            }
            if (var2_int == 10) {
              param0.consume();
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_28_0 = var2;
          stackIn_28_1 = new StringBuilder().append("ce.keyPressed(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != -127) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_c = 0;
    }
}
