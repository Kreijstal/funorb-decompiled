/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private java.net.URL field_h;
    static QuickChatPhraseRepository field_b;
    private PlatformTask field_d;
    private PlatformTask field_j;
    static String[][] field_i;
    private PlatformTaskDispatcher field_f;
    private PlatformTask field_e;
    private int field_c;
    private DataInputStream field_a;
    private PacketBuffer field_g;

    public final void run() {
        try {
          int var1_int = 0;
          Object var1 = null;
          Object var2 = null;
          Throwable var3 = null;
          int var4 = 0;
          Throwable decompiledCaughtException = null;
          var4 = MinerDisturbance.field_ab;
          try {
            while (this.field_g.position < this.field_g.payload.length) {
              var1_int = this.field_a.read(this.field_g.payload, this.field_g.position, this.field_g.payload.length - this.field_g.position);
              if (var1_int >= 0) {
                this.field_g.position = this.field_g.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_g.payload.length == this.field_g.position) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_g.payload.length + " " + this.field_h));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_c = 3;
            }
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2 = this;
            synchronized (var2) {
              this.finalize();
              this.field_c = this.field_c + 1;
            }
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    protected final void finalize() {
        if (this.field_d != null) {
          if (null != this.field_d.result) {
            try {
              ((DataInputStream) (this.field_d.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_d = null;
        }
        if (this.field_e != null) {
          if (null != this.field_e.result) {
            try {
              ((java.net.Socket) (this.field_e.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_e = null;
        }
        if (this.field_a != null) {
          try {
            this.field_a.close();
          } catch (Exception exception) {
          }
          this.field_a = null;
        }
        this.field_j = null;
    }

    final synchronized boolean pollDownloadCompletion(byte param0) {
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (param0 < 47) {
          field_i = (String[][]) null;
        }
        if (this.field_c >= 2) {
          return true;
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_c == 0) {
          if (null == this.field_d) {
            this.field_d = this.field_f.requestUrlStream((byte) -83, this.field_h);
          }
          if (this.field_d.status == 0) {
            return false;
          }
          if (this.field_d.status != 1) {
            this.field_d = null;
            decompiledFrameRemainder0 = false;
          }
        }
        if (decompiledFrameRemainder0) {
          if (1 == this.field_c) {
            if (null == this.field_e) {
              this.field_e = this.field_f.requestDirectSocket(this.field_h.getHost(), 443, (byte) 15);
            }
            if (0 == this.field_e.status) {
              return false;
            }
            if (this.field_e.status != 1) {
              this.field_c = this.field_c + 1;
              this.field_e = null;
              return false;
            }
          }
          if (null == this.field_a) {
            try {
              if (this.field_c == 0) {
                this.field_a = (DataInputStream) (this.field_d.result);
              }
              if (this.field_c == 1) {
                var4 = (java.net.Socket) (this.field_e.result);
                var4.setSoTimeout(10000);
                var3 = var4.getOutputStream();
                var3.write(17);
                var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_h.getFile() + "\n\n"));
                var3.write(ProxySocketConnector.encodeCp1252Bytes(false, var5));
                this.field_a = new DataInputStream(var4.getInputStream());
              }
              this.field_g.position = 0;
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              this.finalize();
              this.field_c = this.field_c + 1;
            }
          }
          if (this.field_j == null) {
            this.field_j = this.field_f.requestThreadStart((Runnable) (this), (byte) 1, 5);
          }
          if (this.field_j.status == 0) {
            return false;
          }
          if (1 == this.field_j.status) {
            return false;
          }
          this.finalize();
        }
        this.field_c = this.field_c + 1;
        return false;
    }

    final PacketBuffer getDownloadedResponse(int param0) {
        if (param0 != 0) {
          this.getDownloadedResponse(23);
          if (this.field_c == 3) {
            return this.field_g;
          }
          return null;
        }
        if (this.field_c == 3) {
          return this.field_g;
        }
        return null;
    }

    public static void clearStaticReferences(boolean param0) {
        field_i = (String[][]) null;
        field_b = null;
        if (param0) {
          AsyncUrlDownload.clearStaticReferences(false);
        }
    }

    final static void setMineEditorFont(int param0, BitmapFont param1) {
        try {
          if (param0 != -673) {
            field_b = (QuickChatPhraseRepository) null;
          }
          TintedButtonRenderer.field_A = param1;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lf.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_h = param1;
          this.field_f = param0;
          this.field_g = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "lf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_i = new String[][]{new String[]{"See the ore stuck in the boulder? The quickest way to obtain it would be to plant an explosive next to the boulder. Press <img=19> to drop explosives or <img=21> to fire the rock blaster."}};
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
