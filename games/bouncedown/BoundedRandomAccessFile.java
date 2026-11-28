/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BoundedRandomAccessFile {
    static int field_a;
    private RandomAccessFile field_d;
    private long field_b;
    private long field_e;
    static int[] field_c;

    protected final void finalize() throws Throwable {
        if (this.field_d != null) {
          System.out.println("");
          this.close(1337);
        }
    }

    public static void clearStaticIntArray(int param0) {
        field_c = null;
        if (param0 < 73) {
          BoundedRandomAccessFile.getAccountAge(83);
        }
    }

    final void seek(long param0, int param1) throws IOException {
        if (param1 != 20663) {
          return;
        }
        this.field_d.seek(param0);
        this.field_b = param0;
    }

    final long length(int param0) throws IOException {
        if (param0 < 87) {
          this.field_b = -16L;
          return this.field_d.length();
        }
        return this.field_d.length();
    }

    final void close(int param0) throws IOException {
        if (param0 != 1337) {
          return;
        }
        if (this.field_d != null) {
          this.field_d.close();
          this.field_d = null;
        }
    }

    final void write(int param0, int param1, int param2, byte[] param3) throws IOException {
        if (this.field_e < ((long)param2 + this.field_b)) {
          this.field_d.seek(this.field_e);
          this.field_d.write(1);
          throw new EOFException();
        }
        this.field_d.write(param3, param1, param2);
        if (param0 != 1) {
          return;
        }
        try {
          this.field_b = this.field_b + (long)param2;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ok.F(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    final static int getAccountAge(int param0) {
        if (param0 != 1) {
          return 83;
        }
        return ClientInterfaceTextResources.field_a;
    }

    final static void checkAppletUsernameParameter(java.applet.Applet param0, int param1) {
        RuntimeException runtimeException = null;
        String var2 = null;
        CharSequence var3 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (SpriteGeometry.encodeBase37AccountName((byte) -22, var3) != 0L) {
              if (param1 >= -37) {
                BoundedRandomAccessFile.createBeveledPanelSprites(62, 7, 10, -75, 30);
              }
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_9_0 = runtimeException;
          stackIn_9_1 = new StringBuilder().append("ok.G(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(')').toString());
        }
    }

    final int read(byte[] param0, int param1, int param2, int param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_3_0 = 0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_d.read(param0, param2, param1);
          if (param3 > ~var5_int) {
            this.field_b = this.field_b + (long)var5_int;
          }
          stackIn_3_0 = var5_int;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_6_0 = var5;
          stackIn_6_1 = new StringBuilder().append("ok.E(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    BoundedRandomAccessFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param0.length() > param2) {
            param0.delete();
          }
          this.field_d = new RandomAccessFile(param0, param1);
          this.field_b = 0L;
          this.field_e = param2;
          var5_int = this.field_d.read();
          if (-1 != var5_int &&
            !param1.equals("r")) {
            this.field_d.seek(0L);
            this.field_d.write(var5_int);
          }
          this.field_d.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "ok.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static RgbSprite[] createBeveledPanelSprites(int param0, int param1, int param2, int param3, int param4) {
        if (param0 == 18938) {
          return LogoMesh.createNineSlicePanelSprites(param1, 1, param3, -7139, param4, 1, 3, param2, 1);
        }
        BoundedRandomAccessFile.pollGameServerConnection(false, 11);
        return LogoMesh.createNineSlicePanelSprites(param1, 1, param3, -7139, param4, 1, 3, param2, 1);
    }

    final static boolean pollGameServerConnection(boolean param0, int param1) {
        try {
          long dupTemp$1 = 0L;
          IOException var2 = null;
          CipherPacketBuffer var4 = null;
          CipherPacketBuffer var5 = null;
          int stackIn_13_0 = 0;
          Throwable decompiledCaughtException = null;
          if (null == StandardContentDialog.field_P) {
            StandardContentDialog.field_P = CheckboxStyle.field_c.requestDirectSocket(ResourceArchive.field_h, ArchiveProvider.field_b, 0);
          }
          if (StandardContentDialog.field_P.status == 0) {
            return false;
          }
          dupTemp$1 = ClientClock.correctedCurrentTimeMillis(73);
          RasterStateStack.field_e = dupTemp$1;
          EmailLoginCredentials.field_k = dupTemp$1;
          if (StandardContentDialog.field_P.status == 1) {
            try {
              NodeHashTableIterator.field_a = new BufferedSocket((java.net.Socket) (StandardContentDialog.field_P.result), CheckboxStyle.field_c);
              var4 = TaggedServerDataRequest.field_g;
              var5 = var4;
              ReflectionCheck.field_p.position = 0;
              stackIn_13_0 = (!param0) ? -1 : -2;
              SingleChildWidgetContainer.field_z = stackIn_13_0;
              SoundCache.field_f = stackIn_13_0;
              DebouncedFieldValidator.field_b = stackIn_13_0;
              CheckboxStyle.field_a = ClientException.field_c;
              var5.position = 0;
              AppletShell.writeConnectionHandshake(GraphicsLoadingStatus.field_b, 6, LeaderboardMenuState.field_a, ReflectionCheck.field_p, MenuOverlay.field_c);
              ByteArrayPoolSupport.flushGamePackets(-1, true);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              CheckboxStyle.field_a = ModalDialog.field_C;
              StandardContentDialog.field_P = null;
              if (param1 > 117) {
                return true;
              }
              BoundedRandomAccessFile.getAccountAge(70);
              return true;
            }
            StandardContentDialog.field_P = null;
            if (param1 <= 117) {
              BoundedRandomAccessFile.getAccountAge(70);
            }
            return true;
          }
          CheckboxStyle.field_a = ModalDialog.field_C;
          StandardContentDialog.field_P = null;
          if (param1 > 117) {
            return true;
          }
          BoundedRandomAccessFile.getAccountAge(70);
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
