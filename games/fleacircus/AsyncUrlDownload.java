/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private DataInputStream field_b;
    private int field_g;
    private java.net.URL field_c;
    private PlatformTask field_e;
    private PacketBuffer field_d;
    private PlatformTaskDispatcher field_f;
    private PlatformTask field_h;
    private PlatformTask field_a;

    final PacketBuffer getDownloadedResponse(int param0) {
        if (param0 < 83) {
          return (PacketBuffer) null;
        }
        if (this.field_g != 3) {
          return null;
        }
        return this.field_d;
    }

    final synchronized boolean pollDownloadCompletion(byte param0) {
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_g >= 2) {
          return true;
        }
        if (this.field_g == 0) {
          if (this.field_h == null) {
            this.field_h = this.field_f.requestUrlStream(this.field_c, -34);
          }
          if (this.field_h.status == 0) {
            return false;
          }
          if (1 != this.field_h.status) {
            this.field_h = null;
            this.field_g = this.field_g + 1;
            return false;
          }
        }
        if (param0 <= 41) {
          this.field_c = (java.net.URL) null;
        }
        if (1 == this.field_g) {
          if (null == this.field_e) {
            this.field_e = this.field_f.requestDirectSocket(443, (byte) 32, this.field_c.getHost());
          }
          if (0 == this.field_e.status) {
            return false;
          }
          if (this.field_e.status != 1) {
            this.field_e = null;
            this.field_g = this.field_g + 1;
            return false;
          }
        }
        if (this.field_b == null) {
          try {
            if (this.field_g == 0) {
              this.field_b = (DataInputStream) (this.field_h.result);
            }
            if (1 == this.field_g) {
              var4 = (java.net.Socket) (this.field_e.result);
              var4.setSoTimeout(10000);
              var3 = var4.getOutputStream();
              var3.write(17);
              var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_c.getFile() + "\n\n"));
              var3.write(AppletSettingsSupport.encodeCp1252Bytes(-18428, var5));
              this.field_b = new DataInputStream(var4.getInputStream());
            }
            this.field_d.position = 0;
            decompiledRegionSelector0 = 0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            this.finalize();
            this.field_g = this.field_g + 1;
            decompiledRegionSelector0 = 1;
          }
          if (decompiledRegionSelector0 == 0) {
            if (this.field_a == null) {
              this.field_a = this.field_f.requestThreadStart(4532, (Runnable) (this), 5);
            }
            if (this.field_a.status == 0) {
              return false;
            }
            if (this.field_a.status == 1) {
              return false;
            }
            this.finalize();
            this.field_g = this.field_g + 1;
            return false;
          }
        }
        if (this.field_a == null) {
          this.field_a = this.field_f.requestThreadStart(4532, (Runnable) (this), 5);
        }
        if (this.field_a.status == 0) {
          return false;
        }
        if (this.field_a.status != 1) {
          this.finalize();
          this.field_g = this.field_g + 1;
        }
        return false;
    }

    final static void printClientError(int param0, String param1) {
        if (param0 != 0) {
          return;
        }
        System.out.println("Error: " + CurrentLevelState.replaceAllOccurrences("%0a", param1, "\n", (byte) -66));
    }

    final static void clearMeshDepthBucketCounts(byte param0) {
        int[] var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        String var5 = null;
        int[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        var4 = fleas.field_A ? 1 : 0;
        try {
          var6 = LoginProtocolState.field_c;
          var1 = var6;
          var2 = 0;
          var3 = var6.length;
          if (param0 > -75) {
            var5 = (String) null;
            AsyncUrlDownload.printClientError(-77, (String) null);
          }
          while (var3 > var2) {
            var1[var2++] = 0;
            var1[var2++] = 0;
            var1[var2++] = 0;
            var1[var2++] = 0;
            var1[var2++] = 0;
            var1[var2++] = 0;
            var1[var2++] = 0;
            var1[var2++] = 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var1_ref), "sk.D(" + param0 + ')');
        }
    }

    public final void run() {
        try {
          int var1_int = 0;
          Object var1 = null;
          Object var2 = null;
          Throwable var3 = null;
          int var4 = 0;
          Throwable decompiledCaughtException = null;
          var4 = fleas.field_A ? 1 : 0;
          try {
            while (this.field_d.position < this.field_d.payload.length) {
              var1_int = this.field_b.read(this.field_d.payload, this.field_d.position, -this.field_d.position + this.field_d.payload.length);
              if (0 <= var1_int) {
                this.field_d.position = this.field_d.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_d.position == this.field_d.payload.length) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_d.payload.length + " " + this.field_c));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_g = 3;
            }
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2 = this;
            synchronized (var2) {
              this.finalize();
              this.field_g = this.field_g + 1;
            }
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static java.awt.Container getActiveFrameOrAppletContainer(byte param0) {
        if (WeightedCacheEntry.field_t != null) {
          return (java.awt.Container) ((Object) WeightedCacheEntry.field_t);
        }
        if (param0 <= 19) {
          return (java.awt.Container) null;
        }
        return (java.awt.Container) ((Object) BoundedRandomAccessFile.getApplet((byte) -117));
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_f = param0;
          this.field_c = param1;
          this.field_d = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "sk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void configureNoticeChoiceFrames(int param0, NineSliceFrame param1, int param2, int param3, NineSliceFrame param4, int param5) {
        GrowableIntArray.field_c = param5;
        if (param3 != 443) {
          return;
        }
        try {
          AccountRequestState.field_c = param2;
          FleaHorizontalMotionState.field_h = param0;
          FleaPositionState.field_b = param1;
          MembershipAssets.field_a = param4;
        } catch (RuntimeException runtimeException) {
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) runtimeException), "sk.F(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ')');
        }
    }

    protected final void finalize() {
        if (null != this.field_h) {
          if (this.field_h.result != null) {
            try {
              ((DataInputStream) (this.field_h.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_h = null;
        }
        if (this.field_e != null) {
          if (this.field_e.result != null) {
            try {
              ((java.net.Socket) (this.field_e.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_e = null;
        }
        if (null != this.field_b) {
          try {
            this.field_b.close();
          } catch (Exception exception) {
          }
          this.field_b = null;
        }
        this.field_a = null;
    }

    static {
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
