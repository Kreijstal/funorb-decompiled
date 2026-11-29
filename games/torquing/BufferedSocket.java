/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class BufferedSocket implements Runnable {
    private java.net.Socket field_b;
    private boolean field_c;
    private boolean field_h;
    private PlatformTask field_k;
    static ArchiveSourceManager field_n;
    private int field_l;
    private PlatformTaskDispatcher field_g;
    private InputStream field_f;
    private int field_m;
    private int field_a;
    private OutputStream field_e;
    static int[] field_j;
    static int[] field_i;
    private byte[] field_d;

    final void checkWriteError(int param0) throws IOException {
        if (param0 != 22685) {
          PlatformTaskDispatcher var3 = (PlatformTaskDispatcher) null;
          BufferedSocket.enumerateDisplayModes((PlatformTaskDispatcher) null, -81);
        }
        if (this.field_c) {
          return;
        }
        if (this.field_h) {
          this.field_h = false;
          throw new IOException();
        }
    }

    final void close(boolean param0) {
        try {
          int var4 = 0;
          var4 = Torquing.field_u;
          if (this.field_c) {
            return;
          }
          synchronized (this) {
            this.field_c = param0 ? true : false;
            this.notifyAll();
          }
          if (null != this.field_k) {
            while (this.field_k.status == 0) {
              ValidationStatusIcon.sleepMillis(1976, 1L);
            }
            if (this.field_k.status == 1) {
              try {
                ((Thread) (this.field_k.result)).join();
              } catch (InterruptedException interruptedException) {
              }
            }
          }
          this.field_k = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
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
          var6 = Torquing.field_u;
          try {
            while (true) {
              var3 = this;
              synchronized (var3) {
                boolean decompiledFrameRemainder0 = true;
                if (this.field_a == this.field_m) {
                  if (this.field_c) {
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
                  if (this.field_a >= this.field_m) {
                    var1_int = this.field_a - this.field_m;
                  } else {
                    var1_int = this.field_l - this.field_m;
                  }
                  var2 = this.field_m;
                  decompiledRegionSelector0 = 1;
                }
              }
              if (decompiledRegionSelector0 == 0) {
                try {
                  if (null != this.field_f) {
                    this.field_f.close();
                  }
                  if (null != this.field_e) {
                    this.field_e.close();
                  }
                  if (this.field_b != null) {
                    this.field_b.close();
                  }
                } catch (java.io.IOException decompiledCaughtParameter1) {
                  decompiledCaughtException = decompiledCaughtParameter1;
                  var1 = (IOException) (Object) decompiledCaughtException;
                }
                this.field_d = null;
                break;
              }
              if (var1_int <= 0) {
                continue;
              }
              try {
                this.field_e.write(this.field_d, var2, var1_int);
              } catch (java.io.IOException decompiledCaughtParameter2) {
                decompiledCaughtException = decompiledCaughtParameter2;
                var3_ref = (IOException) (Object) decompiledCaughtException;
                this.field_h = true;
              }
              this.field_m = (var1_int + this.field_m) % this.field_l;
              try {
                if (this.field_m == this.field_a) {
                  this.field_e.flush();
                }
              } catch (java.io.IOException decompiledCaughtParameter3) {
                decompiledCaughtException = decompiledCaughtParameter3;
                var3_ref = (IOException) (Object) decompiledCaughtException;
                this.field_h = true;
              }
            }
          } catch (java.lang.Exception decompiledCaughtParameter4) {
            decompiledCaughtException = decompiledCaughtParameter4;
            var1_ref = (Exception) (Object) decompiledCaughtException;
            var7 = (String) null;
            ArchiveClientState.reportClientError((String) null, (Throwable) ((Object) var1_ref), -9958);
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void enqueueWrite(int param0, byte[] param1, byte param2, int param3) throws IOException {
        int var6 = 0;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        Throwable decompiledCaughtException = null;
        Object var5 = null;
        int var5_int = 0;
        RuntimeException var5_ref = null;
        int var8 = 0;
        var8 = Torquing.field_u;
        try {
          if (this.field_c) {
            return;
          }
          if (this.field_h) {
            this.field_h = false;
            throw new IOException();
          }
          if (this.field_d == null) {
            this.field_d = new byte[this.field_l];
          }
          var5 = this;
          synchronized (var5) {
            for (var6 = 0; var6 < param3; var6++) {
              this.field_d[this.field_a] = param1[var6 + param0];
              this.field_a = (this.field_a + 1) % this.field_l;
              if (~this.field_a == ~((this.field_m + (this.field_l - 100)) % this.field_l)) {
                throw new IOException();
              }
            }
            if (this.field_k == null) {
              this.field_k = this.field_g.requestThreadStart((byte) -90, 3, (Runnable) (this));
            }
            this.notifyAll();
          }
          var5_int = 44 / ((param2 + 55) / 42);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_28_0 = var5_ref;
          stackIn_28_1 = new StringBuilder().append("no.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static void initializeIntroTransitionPositions(int param0) {
        if (IntroAnimationState.field_b) {
          return;
        }
        AccountNameCharacterRules.field_e = VertexMesh.field_l.field_r;
        AlphaWidgetContainer.field_F.field_d = AlphaWidgetContainer.field_F.field_d - VertexMesh.field_l.field_r;
        AlphaWidgetContainer.field_F.field_c = AlphaWidgetContainer.field_F.field_c - VertexMesh.field_l.field_v;
        MandelbrotTextureOperation.field_s = VertexMesh.field_l.field_v;
        VertexMesh.field_l.field_r = 0;
        Sprite var4 = VertexMesh.field_l;
        Sprite var5 = var4;
        VertexMesh.field_l.field_u = VertexMesh.field_l.field_t;
        VertexMesh.field_l.field_w = VertexMesh.field_l.field_s;
        ValidationStatusIcon.field_E = -200;
        var5.field_v = 0;
        AccountNameCharacterRules.field_c = (MandelbrotTextureOperation.field_s - ValidationStatusIcon.field_E) / 35;
        ToneCurveTextureOperation.field_v = ResourceArchive.field_j.field_r + ResourceArchive.field_j.field_t / 2;
        if (param0 > -68) {
          return;
        }
        ScaledRectangle.field_g = 63664;
        UnderlinedTextRenderer.field_a = ResourceArchive.field_j.field_s / 2 + ResourceArchive.field_j.field_v;
        Sprite var2 = ResourceArchive.field_j;
        ResourceArchive.field_j.field_r = 0;
        ResourceArchive.field_j.field_w = ResourceArchive.field_j.field_s;
        ResourceArchive.field_j.field_u = ResourceArchive.field_j.field_t;
        ArchiveClientState.field_e = -ContactImpulseSolver.field_b.field_c + 640;
        var2.field_v = 0;
        FullscreenFocusCanvas.field_a = ArchiveClientState.field_e / 30;
    }

    final static boolean pollPacketBytes(int param0, int param1) {
        try {
          int var2_int = 0;
          Throwable decompiledCaughtException = null;
          IOException var2 = null;
          if (param0 <= ScaledVectorShape.field_d.position) {
            return true;
          }
          if (CrossedWaveMaskTextureOperation.field_E == null) {
            return false;
          }
          try {
            if (param1 != 0) {
              BufferedSocket.initializeIntroTransitionPositions(-9);
            }
            var2_int = CrossedWaveMaskTextureOperation.field_E.availableBytes(-85);
            if (var2_int > 0) {
              if (var2_int > param0 - ScaledVectorShape.field_d.position) {
                var2_int = param0 - ScaledVectorShape.field_d.position;
              }
              CrossedWaveMaskTextureOperation.field_E.readFully(var2_int, ScaledVectorShape.field_d.position, ScaledVectorShape.field_d.payload, (byte) -74);
              RichTextWidget.field_C = ClientClock.correctedCurrentTimeMillis(~param1);
              ScaledVectorShape.field_d.position = ScaledVectorShape.field_d.position + var2_int;
              if (param0 > ScaledVectorShape.field_d.position) {
                return false;
              }
              ScaledVectorShape.field_d.position = 0;
              return true;
            }
            if (var2_int < 0) {
              TrackerModuleArchiveAccess.closeAccountSocket(true);
            } else {
              if (TiledSpriteTextureOperation.getAccountRequestElapsedMillis((byte) -76) <= 30000L) {
                return false;
              }
              TrackerModuleArchiveAccess.closeAccountSocket(true);
            }
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            TrackerModuleArchiveAccess.closeAccountSocket(true);
          }
          return false;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int readByteOrEof(int param0) throws IOException {
        if (this.field_c) {
          return 0;
        }
        if (param0 != 0) {
          field_j = (int[]) null;
        }
        return this.field_f.read();
    }

    final void readFully(int param0, int param1, byte[] param2, byte param3) throws IOException {
        int var5_int = 0;
        int var6 = 0;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5 = null;
        var6 = Torquing.field_u;
        try {
          if (this.field_c) {
            return;
          }
          while (0 < param0) {
            var5_int = this.field_f.read(param2, param1, param0);
            if (var5_int <= 0) {
              throw new EOFException();
            }
            param0 = param0 - var5_int;
            param1 = param1 + var5_int;
          }
          if (param3 != -74) {
            this.field_f = (InputStream) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_13_0 = var5;
          stackIn_13_1 = new StringBuilder().append("no.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param3).append(')').toString());
        }
    }

    final static DisplayMode[] enumerateDisplayModes(PlatformTaskDispatcher param0, int param1) {
        int var5 = 0;
        DisplayMode[] stackIn_3_0 = null;
        DisplayMode[] stackIn_12_0 = null;
        DisplayMode[] stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int[] var3 = null;
        DisplayMode[] var4 = null;
        DisplayMode var6 = null;
        int var7 = 0;
        PlatformTask var8 = null;
        int[] var9 = null;
        int[] var10 = null;
        var7 = Torquing.field_u;
        try {
          if (!param0.isFullscreenAvailable((byte) 13)) {
            stackIn_3_0 = new DisplayMode[]{};
            return stackIn_3_0;
          }
          if (param1 > -10) {
            BufferedSocket.getDefaultTextWidgetRenderer(false);
          }
          var8 = param0.requestDisplayModes(100);
          while (var8.status == 0) {
            ValidationStatusIcon.sleepMillis(1976, 10L);
          }
          if (2 == var8.status) {
            stackIn_12_0 = new DisplayMode[]{};
            return stackIn_12_0;
          }
          var10 = (int[]) (var8.result);
          var9 = var10;
          var3 = var9;
          var4 = new DisplayMode[var10.length >> 2];
          for (var5 = 0; var4.length > var5; var5++) {
            var6 = new DisplayMode();
            var4[var5] = var6;
            var6.field_d = var3[var5 << 2];
            var6.field_c = var3[(var5 << 2) + 1];
            var6.field_b = var3[2 + (var5 << 2)];
            var6.field_e = var3[(var5 << 2) + 3];
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_20_0 = var2;
          stackIn_20_1 = new StringBuilder().append("no.C(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(')').toString());
        }
    }

    final int availableBytes(int param0) throws IOException {
        if (param0 >= -68) {
          field_j = (int[]) null;
        }
        if (this.field_c) {
          return 0;
        }
        return this.field_f.available();
    }

    protected final void finalize() {
        this.close(true);
    }

    BufferedSocket(java.net.Socket param0, PlatformTaskDispatcher param1) throws IOException {
        this(param0, param1, 5000);
    }

    final static DefaultTextWidgetRenderer getDefaultTextWidgetRenderer(boolean param0) {
        if (!param0) {
          field_j = (int[]) null;
        }
        if (LevelRun.field_f == null) {
          LevelRun.field_f = new DefaultTextWidgetRenderer(ProgressDialog.field_R, 20, 0, 0, 0, 11579568, -1, 0, 0, ProgressDialog.field_R.field_x, -1, 2147483647, true);
        }
        return LevelRun.field_f;
    }

    public static void clearStaticReferences(int param0) {
        field_i = null;
        field_n = null;
        if (param0 != 0) {
          field_i = (int[]) null;
        }
        field_j = null;
    }

    private BufferedSocket(java.net.Socket param0, PlatformTaskDispatcher param1, int param2) throws IOException {
        this.field_a = 0;
        this.field_m = 0;
        this.field_h = false;
        this.field_c = false;
        try {
          this.field_g = param1;
          this.field_b = param0;
          this.field_b.setSoTimeout(30000);
          this.field_b.setTcpNoDelay(true);
          this.field_f = this.field_b.getInputStream();
          this.field_e = this.field_b.getOutputStream();
          this.field_l = param2;
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "no.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_j = new int[8192];
        field_i = new int[128];
    }
}
