/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private java.net.URL field_i;
    private PlatformTask field_d;
    static int field_e;
    private PlatformTask field_f;
    static FieldValidationResult field_b;
    private PlatformTask field_l;
    private PacketBuffer field_j;
    private DataInputStream field_c;
    private int field_a;
    static int field_h;
    private PlatformTaskDispatcher field_g;
    static RgbSprite field_k;

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (!param0) {
          AsyncUrlDownload.clearStaticReferences(true);
          field_k = null;
          return;
        }
        field_k = null;
    }

    protected final void finalize() {
        if (null != this.field_f) {
          if (this.field_f.result != null) {
            try {
              ((DataInputStream) (this.field_f.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_f = null;
        }
        if (null != this.field_l) {
          if (null != this.field_l.result) {
            try {
              ((java.net.Socket) (this.field_l.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_l = null;
        }
        if (null != this.field_c) {
          try {
            this.field_c.close();
          } catch (Exception exception) {
          }
          this.field_c = null;
        }
        this.field_d = null;
    }

    final synchronized boolean pollDownloadCompletion(int param0) {
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_a >= 2) {
          return true;
        }
        if (this.field_a == 0) {
          if (this.field_f == null) {
            this.field_f = this.field_g.requestUrlStream((byte) -49, this.field_i);
          }
          if (this.field_f.status == 0) {
            return false;
          }
          if (1 != this.field_f.status) {
            this.field_a = this.field_a + 1;
            this.field_f = null;
            return false;
          }
        }
        if (1 == this.field_a) {
          if (this.field_l == null) {
            this.field_l = this.field_g.requestDirectSocket(this.field_i.getHost(), false, 443);
          }
          if (this.field_l.status == 0) {
            return false;
          }
          if (this.field_l.status != 1) {
            this.field_a = this.field_a + 1;
            this.field_l = null;
            return false;
          }
        }
        if (null == this.field_c) {
          try {
            if (this.field_a == 0) {
              this.field_c = (DataInputStream) (this.field_f.result);
            }
            if (1 == this.field_a) {
              var4 = (java.net.Socket) (this.field_l.result);
              var4.setSoTimeout(10000);
              var3 = var4.getOutputStream();
              var3.write(17);
              var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_i.getFile() + "\n\n"));
              var3.write(QuickChatPhraseDefinition.encodeCp1252Bytes(var5, param0 ^ 17));
              this.field_c = new DataInputStream(var4.getInputStream());
            }
            this.field_j.position = 0;
            decompiledRegionSelector0 = 0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            this.finalize();
            this.field_a = this.field_a + 1;
            decompiledRegionSelector0 = 1;
          }
          if (decompiledRegionSelector0 == 0) {
            if (null == this.field_d) {
              this.field_d = this.field_g.requestThreadStart(5, true, (Runnable) (this));
            }
            if (0 == this.field_d.status) {
              return false;
            }
            if (param0 != 17) {
              field_k = (RgbSprite) null;
            }
            if (this.field_d.status == 1) {
              return false;
            }
            this.finalize();
            this.field_a = this.field_a + 1;
            return false;
          }
        }
        if (null == this.field_d) {
          this.field_d = this.field_g.requestThreadStart(5, true, (Runnable) (this));
        }
        if (0 == this.field_d.status) {
          return false;
        }
        if (param0 != 17) {
          field_k = (RgbSprite) null;
        }
        if (this.field_d.status != 1) {
          this.finalize();
          this.field_a = this.field_a + 1;
        }
        return false;
    }

    public final void run() {
        try {
          int var1_int = 0;
          Object var1 = null;
          Object var2 = null;
          Throwable var3 = null;
          int var4 = 0;
          Throwable decompiledCaughtException = null;
          var4 = Chess.field_G;
          try {
            while (this.field_j.position < this.field_j.data.length) {
              var1_int = this.field_c.read(this.field_j.data, this.field_j.position, this.field_j.data.length - this.field_j.position);
              if (var1_int >= 0) {
                this.field_j.position = this.field_j.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_j.data.length == this.field_j.position) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_j.data.length + " " + this.field_i));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_a = 3;
            }
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2 = this;
            synchronized (var2) {
              this.finalize();
              this.field_a = this.field_a + 1;
            }
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_g = param0;
          this.field_i = param1;
          this.field_j = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw SpriteGeometry.wrapClientException((Throwable) ((Object) runtimeException), "qk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final PacketBuffer getDownloadedResponse(int param0) {
        int var2 = -89 % ((-84 - param0) / 36);
        if (this.field_a == 3) {
          return this.field_j;
        }
        return null;
    }

    static {
        field_b = new FieldValidationResult();
        field_k = new RgbSprite(0, 0);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
