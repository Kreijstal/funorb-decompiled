/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BufferedSocket implements Runnable {
    private int field_o;
    private boolean field_i;
    private PlatformTask field_b;
    private int field_n;
    private OutputStream field_k;
    static java.awt.Color field_a;
    private byte[] field_h;
    private boolean field_e;
    private PlatformTaskDispatcher field_c;
    private int field_g;
    private java.net.Socket field_m;
    private InputStream field_d;
    static String field_f;
    static int[] field_j;
    static volatile int field_l;

    final void enqueueWrite(byte param0, byte[] param1, int param2, int param3) throws IOException {
        int var6 = 0;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        Object var5 = null;
        RuntimeException var5_ref = null;
        int var8 = 0;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          if (this.field_e) {
            return;
          }
          if (this.field_i) {
            this.field_i = false;
            throw new IOException();
          }
          if (null == this.field_h) {
            this.field_h = new byte[this.field_o];
          }
          var5 = this;
          synchronized (var5) {
            if (param0 != 9) {
              this.run();
            }
            for (var6 = 0; param2 > var6; var6++) {
              this.field_h[this.field_g] = param1[var6 + param3];
              this.field_g = (this.field_g + 1) % this.field_o;
              if ((this.field_o + (this.field_n - 100)) % this.field_o == this.field_g) {
                throw new IOException();
              }
            }
            if (null == this.field_b) {
              this.field_b = this.field_c.requestThreadStart((Runnable) (this), 3, 65535);
            }
            this.notifyAll();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var5_ref;
          stackIn_27_1 = new StringBuilder().append("gj.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_f = null;
        field_a = null;
        field_j = null;
        if (param0 > -69) {
          field_f = (String) null;
        }
    }

    BufferedSocket(java.net.Socket param0, PlatformTaskDispatcher param1) throws IOException {
        this(param0, param1, 5000);
    }

    final void close(boolean param0) {
        try {
          int var4 = 0;
          var4 = Transmogrify.field_A ? 1 : 0;
          if (this.field_e) {
            return;
          }
          synchronized (this) {
            this.field_e = param0 ? true : false;
            this.notifyAll();
          }
          if (null != this.field_b) {
            while (0 == this.field_b.status) {
              NineSliceSpriteRenderer.sleepMillis(1L, -94);
            }
            if (this.field_b.status == 1) {
              try {
                ((Thread) (this.field_b.result)).join();
              } catch (InterruptedException interruptedException) {
              }
            }
          }
          this.field_b = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static int scoreNovelTextSubstrings(byte param0, String param1, boolean param2) {
        int var10_int = 0;
        StringBuilder discarded$0 = null;
        int stackIn_6_0 = 0;
        int stackIn_25_0 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        long var8 = 0L;
        Object var10 = null;
        int var11 = 0;
        char[] var15 = null;
        var11 = Transmogrify.field_A ? 1 : 0;
        try {
          var3_int = 0;
          var15 = param1.toCharArray();
          var5 = -108 % ((param0 - 46) / 49);
          var6 = 0;
          while (true) {
            if (var6 >= param1.length()) {
              stackIn_25_0 = AccountNameAvailabilityValidator.field_n[-var3_int + param1.length()];
              return stackIn_25_0;
            }
            if (var3_int > 2) {
              stackIn_6_0 = var3_int + 1;
            } else {
              stackIn_6_0 = 3;
            }
            var7 = stackIn_6_0 + var6;
            {
              while (!(param1.length() < var7)) {
                var8 = 0L;
                for (var10_int = var6; var10_int < var7; var10_int++) {
                  var8 = -var8 + (var8 << 5) + (long)(255 & var15[var10_int]);
                }
                var10 = EmailLoginCredentials.field_n.findFirstByKey(-126, var8);
                scanLoop1: while (true) {
                  if (var10 != null) {
                    if (param1 != var10) {
                      ByteStorage.field_b.setLength(0);
                      discarded$0 = ByteStorage.field_b.append(param1.substring(var6, var7));
                      if (-1 != ((String) (var10)).indexOf(ByteStorage.field_b.toString())) {
                        var3_int = var7 - var6;
                        break scanLoop1;
                      }
                    }
                    var10 = EmailLoginCredentials.field_n.findNextByKey(-1);
                    continue;
                  }
                  break;
                }
                if (param2) {
                  EmailLoginCredentials.field_n.put(param1, (byte) 26, var8);
                  if (null == EmailLoginCredentials.field_n.findFirstByKey(-128, var8)) {
                    throw new IllegalStateException();
                  }
                }
                var7++;
              }
              {
                var6++;
              }
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_28_0 = var3;
          stackIn_28_1 = new StringBuilder().append("gj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param2).append(')').toString());
        }
    }

    final void readFully(int param0, int param1, byte[] param2, int param3) throws IOException {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Transmogrify.field_A ? 1 : 0;
        try {
          if (param3 != 5768) {
            return;
          }
          if (this.field_e) {
            return;
          }
          while (param1 > 0) {
            var5_int = this.field_d.read(param2, param0, param1);
            if (var5_int <= 0) {
              throw new EOFException();
            }
            param0 = param0 + var5_int;
            param1 = param1 - var5_int;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("gj.J(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void writeQueuedServiceRequest(byte param0, QueuedServiceRequest param1, int param2) {
        BitPacketBuffer var3 = LoginPanel.field_D;
        var3.writeCipheredByte(false, param2);
        var3.writeByte(param0 + 6306, param1.field_g);
        if (param0 != 83) {
          return;
        }
        try {
          var3.writeShort(param1.field_h, -159688920);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "gj.N(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void pollAccountDialogInput(boolean param0, int param1) {
        IntrusiveNode.pollLoginDialogActionCode(-1);
        if (!param0) {
          BufferedSocket.clearStaticReferences(-59);
        }
    }

    final static EmailValidationError validateEmailDomainLabel(int param0, String param1) {
        int var3 = 0;
        int var2_int = 0;
        int var4 = 0;
        int var5 = 0;
        EmailValidationError stackIn_4_0 = null;
        EmailValidationError stackIn_7_0 = null;
        EmailValidationError stackIn_17_0 = null;
        EmailValidationError stackIn_20_0 = null;
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var5 = Transmogrify.field_A ? 1 : 0;
        try {
          var2_int = param1.length();
          if (var2_int == param0) {
            stackIn_4_0 = UpdateServerConnector.field_a;
            return stackIn_4_0;
          }
          if (var2_int > 63) {
            stackIn_7_0 = StartupMenuSupport.field_d;
            return stackIn_7_0;
          }
          for (var3 = 0; var3 < var2_int; var3++) {
            var4 = param1.charAt(var3);
            if (var4 == 45) {
              if (var3 == 0 ||
                var2_int - 1 == var3) {
                stackIn_17_0 = ValidatedTextField.field_N;
                return stackIn_17_0;
              }
            } else {
              if (AccountNameAvailabilityValidator.field_o.indexOf(var4) == -1) {
                stackIn_20_0 = ValidatedTextField.field_N;
                return stackIn_20_0;
              }
            }
          }
          return null;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_25_0 = var2;
          stackIn_25_1 = new StringBuilder().append("gj.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(')').toString());
        }
    }

    final static void clearCachedAccountImages(int param0) {
        if (param0 != 0) {
          String var2 = (String) null;
          BufferedSocket.scoreNovelTextSubstrings((byte) -24, (String) null, true);
        }
        AppletHostLookup.field_a = null;
        OverlayFontSetup.field_c = null;
    }

    final void checkWriteError(int param0) throws IOException {
        int var2 = -36 / ((param0 - 16) / 54);
        if (this.field_e) {
          return;
        }
        if (this.field_i) {
          this.field_i = false;
          throw new IOException();
        }
    }

    public final void run() {
        try {
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          int var1_int = 0;
          IOException var1 = null;
          Exception var1_ref = null;
          int var2 = 0;
          Object var3 = null;
          IOException var3_ref = null;
          InterruptedException var4 = null;
          int var6 = 0;
          String var7 = null;
          var6 = Transmogrify.field_A ? 1 : 0;
          try {
            while (true) {
              var3 = this;
              synchronized (var3) {
                boolean decompiledFrameRemainder0 = true;
                if (this.field_g == this.field_n) {
                  if (this.field_e) {
                    decompiledRegionSelector0 = 0;
                    decompiledFrameRemainder0 = false;
                  }
                  else {
                    try {
                      this.wait();
                    } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                      decompiledCaughtException = decompiledCaughtParameter0;
                      var4 = (InterruptedException) (Object) decompiledCaughtException;
                    }
                  }
                }
                if (decompiledFrameRemainder0) {
                  var2 = this.field_n;
                  if (this.field_n <= this.field_g) {
                    var1_int = this.field_g - this.field_n;
                  } else {
                    var1_int = this.field_o - this.field_n;
                  }
                  decompiledRegionSelector0 = 1;
                }
              }
              if (decompiledRegionSelector0 == 0) {
                try {
                  if (this.field_d != null) {
                    this.field_d.close();
                  }
                  if (null != this.field_k) {
                    this.field_k.close();
                  }
                  if (null != this.field_m) {
                    this.field_m.close();
                  }
                } catch (java.io.IOException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var1 = (IOException) (Object) decompiledCaughtException;
                }
                this.field_h = null;
                break;
              }
              if (var1_int <= 0) {
                continue;
              }
              try {
                this.field_k.write(this.field_h, var2, var1_int);
              } catch (java.io.IOException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var3_ref = (IOException) (Object) decompiledCaughtException;
                this.field_i = true;
              }
              this.field_n = (var1_int + this.field_n) % this.field_o;
              try {
                if (this.field_n == this.field_g) {
                  this.field_k.flush();
                }
              } catch (java.io.IOException decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var3_ref = (IOException) (Object) decompiledCaughtException;
                this.field_i = true;
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter4) {
            decompiledCaughtException = decompiledCaughtParameter4;
            var1_ref = (Exception) (Object) decompiledCaughtException;
            var7 = (String) null;
            ClientErrorReporter.reportClientError((Throwable) ((Object) var1_ref), 28, (String) null);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int readByteOrEof(int param0) throws IOException {
        if (this.field_e) {
          return 0;
        }
        if (param0 != 1) {
          return 119;
        }
        return this.field_d.read();
    }

    final static String getRememberedAccountName(int param0) {
        if (param0 > -100) {
          BufferedSocket.pollAccountDialogInput(false, 74);
        }
        if (NodeHashTableIterator.field_a == null) {
          return "";
        }
        return NodeHashTableIterator.field_a;
    }

    final static boolean pollIncomingGamePacket(int[] param0, byte param1) {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_37_0 = null;
        StringBuilder stackIn_37_1 = null;
        String stackIn_38_2 = null;
        RuntimeException decompiledCaughtException = null;
        long var2_long = 0L;
        RuntimeException var2 = null;
        DelayedGamePacket var4_ref_b = null;
        int var4 = 0;
        DelayedGamePacket var5 = null;
        int var7 = 0;
        var7 = Transmogrify.field_A ? 1 : 0;
        try {
          if (FullscreenStatusDialog.field_Q != InteractiveWidget.field_z) {
            return false;
          }
          var2_long = ClientClockAndArchiveSupport.correctedCurrentTimeMillis(0);
          if (AccountAndGraphicsLoadingResources.field_a != 0 &&
            AgeValidator.field_k < 0) {
            var4_ref_b = (DelayedGamePacket) (RichTextWidget.field_C.beginForward((byte) -95));
            if (var4_ref_b != null &&
              var4_ref_b.field_g < var2_long) {
              var4_ref_b.unlink(5);
              DisplayNameAndMenuLayout.field_a = var4_ref_b.field_h.length;
              WordLanguage.field_l.position = 0;
              for (var5_int = 0; DisplayNameAndMenuLayout.field_a > var5_int; var5_int++) {
                WordLanguage.field_l.payload[var5_int] = var4_ref_b.field_h[var5_int];
              }
              AlternateUsernameLoginCredentials.field_t = WordLanguage.field_k;
              WordLanguage.field_k = FullscreenFocusCanvas.field_a;
              FullscreenFocusCanvas.field_a = DebouncedFieldValidator.field_e;
              DebouncedFieldValidator.field_e = var4_ref_b.field_j;
              return true;
            }
          }
          if (param1 <= 83) {
            field_f = (String) null;
          }
          while (true) {
            if (0 > AgeValidator.field_k) {
              WordLanguage.field_l.position = 0;
              if (!TextLayout.tryReadGameConnectionBytes(1, 0)) {
                return false;
              }
              AgeValidator.field_k = WordLanguage.field_l.readCipheredByte(-12135);
              WordLanguage.field_l.position = 0;
              DisplayNameAndMenuLayout.field_a = param0[AgeValidator.field_k];
            }
            if (!GameKeyHandler.tryReadVariableLengthGamePacket(0)) {
              return false;
            }
            if (AccountAndGraphicsLoadingResources.field_a == 0) {
              AlternateUsernameLoginCredentials.field_t = WordLanguage.field_k;
              WordLanguage.field_k = FullscreenFocusCanvas.field_a;
              FullscreenFocusCanvas.field_a = DebouncedFieldValidator.field_e;
              DebouncedFieldValidator.field_e = AgeValidator.field_k;
              AgeValidator.field_k = -1;
              return true;
            }
            var4 = AccountAndGraphicsLoadingResources.field_a;
            if (InteractiveWidget.field_x != 0.0) {
              var4 = (int)((double)var4 + ClientErrorReporter.field_c.nextGaussian() * InteractiveWidget.field_x);
              if (0 > var4) {
                var4 = 0;
              }
            }
            var5 = new DelayedGamePacket((long)var4 + var2_long, AgeValidator.field_k, new byte[DisplayNameAndMenuLayout.field_a]);
            for (var6 = 0; DisplayNameAndMenuLayout.field_a > var6; var6++) {
              var5.field_h[var6] = WordLanguage.field_l.payload[var6];
            }
            RichTextWidget.field_C.addLast(var5, -100);
            AgeValidator.field_k = -1;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_37_0 = var2;
          stackIn_37_1 = new StringBuilder().append("gj.L(");
          if (param0 == null) {
            stackIn_38_2 = "null";
          } else {
            stackIn_38_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_37_0), ((StringBuilder) (Object) stackIn_37_1).append(stackIn_38_2).append(',').append(param1).append(')').toString());
        }
    }

    protected final void finalize() {
        this.close(true);
    }

    final int availableBytes(byte param0) throws IOException {
        if (this.field_e) {
          return 0;
        }
        int var2 = -83 / ((-62 - param0) / 36);
        return this.field_d.available();
    }

    private BufferedSocket(java.net.Socket param0, PlatformTaskDispatcher param1, int param2) throws IOException {
        this.field_i = false;
        this.field_n = 0;
        this.field_e = false;
        this.field_g = 0;
        try {
          this.field_c = param1;
          this.field_m = param0;
          this.field_m.setSoTimeout(30000);
          this.field_m.setTcpNoDelay(true);
          this.field_d = this.field_m.getInputStream();
          this.field_k = this.field_m.getOutputStream();
          this.field_o = param2;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "gj.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_f = "Orb points: <%0>";
        field_a = new java.awt.Color(10040319);
        field_l = 0;
    }
}
