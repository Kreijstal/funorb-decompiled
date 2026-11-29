/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private PlatformTask field_k;
    static ReceivedChatMessage[] field_i;
    static Sprite[] field_m;
    private PlatformTask field_g;
    private PlatformTask field_n;
    static IndexedSprite[] field_o;
    static int field_f;
    static Sprite[][] field_e;
    private PlatformTaskDispatcher field_b;
    private java.net.URL field_h;
    static String[][] field_c;
    private PacketBuffer field_d;
    private DataInputStream field_a;
    static int[] field_l;
    private int field_p;
    static int field_j;

    protected final void finalize() {
        if (this.field_k != null) {
          if (null != this.field_k.result) {
            try {
              ((DataInputStream) (this.field_k.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_k = null;
        }
        if (null != this.field_g) {
          if (null != this.field_g.result) {
            try {
              ((java.net.Socket) (this.field_g.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_g = null;
        }
        if (this.field_a != null) {
          try {
            this.field_a.close();
          } catch (Exception exception) {
          }
          this.field_a = null;
        }
        this.field_n = null;
    }

    final static SoundEffectPlayback registerSoundEffectStream(RawPcmStream param0, int param1) {
        SoundEffectPlayback var2 = null;
        RuntimeException var2_ref = null;
        SoundEffectPlayback stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2 = new SoundEffectPlayback(param0, param0);
          BenefitsButtonHighlight.field_e.addLast(var2, param1 - 6300);
          if (param1 != 6222) {
            AsyncUrlDownload.hasOpenGameDialog(false);
          }
          GameKeyHandler.field_a.addSubstream(param0);
          stackIn_3_0 = var2;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_6_0 = var2_ref;
          stackIn_6_1 = new StringBuilder().append("we.B(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(')').toString());
        }
    }

    final synchronized boolean pollDownloadCompletion(boolean param0) {
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_p >= 2) {
          return true;
        }
        if (0 == this.field_p) {
          if (null == this.field_k) {
            this.field_k = this.field_b.requestUrl(this.field_h, -125);
          }
          if (this.field_k.status == 0) {
            return false;
          }
          if (this.field_k.status != 1) {
            this.field_k = null;
            this.field_p = this.field_p + 1;
            return false;
          }
        }
        if (this.field_p == 1) {
          if (this.field_g == null) {
            this.field_g = this.field_b.requestSocket(443, this.field_h.getHost(), 431890200);
          }
          if (0 == this.field_g.status) {
            return false;
          }
          if (this.field_g.status != 1) {
            this.field_p = this.field_p + 1;
            this.field_g = null;
            return false;
          }
        }
        if (null == this.field_a) {
          try {
            if (this.field_p == 0) {
              this.field_a = (DataInputStream) (this.field_k.result);
            }
            if (this.field_p == 1) {
              var4 = (java.net.Socket) (this.field_g.result);
              var4.setSoTimeout(10000);
              var3 = var4.getOutputStream();
              var3.write(17);
              var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_h.getFile() + "\n\n"));
              var3.write(GameProgressAndPlayerNameSupport.encodeCp1252Bytes(var5, 353));
              this.field_a = new DataInputStream(var4.getInputStream());
            }
            this.field_d.position = 0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            this.finalize();
            this.field_p = this.field_p + 1;
          }
        }
        if (null == this.field_n) {
          this.field_n = this.field_b.requestThread((Runnable) (this), true, 5);
        }
        if (this.field_n.status == 0) {
          return false;
        }
        if (this.field_n.status != 1) {
          this.finalize();
          this.field_p = this.field_p + 1;
        }
        if (!param0) {
          return true;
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
          var4 = TorChallenge.field_F ? 1 : 0;
          try {
            while (this.field_d.position < this.field_d.payload.length) {
              var1_int = this.field_a.read(this.field_d.payload, this.field_d.position, -this.field_d.position + this.field_d.payload.length);
              if (var1_int >= 0) {
                this.field_d.position = this.field_d.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_d.position == this.field_d.payload.length) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_d.payload.length + " " + this.field_h));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_p = 3;
            }
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2 = this;
            synchronized (var2) {
              this.finalize();
              this.field_p = this.field_p + 1;
            }
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean hasOpenGameDialog(boolean param0) {
        if (param0) {
          AsyncUrlDownload.hasOpenGameDialog(false);
          if (TorChallenge.field_H == null) {
            return false;
          }
          if (TorChallenge.field_H.getTopOpenDialog((byte) 123) != null) {
            return true;
          }
          return false;
        }
        if (TorChallenge.field_H == null) {
          return false;
        }
        if (TorChallenge.field_H.getTopOpenDialog((byte) 123) != null) {
          return true;
        }
        return false;
    }

    final static int computeBrakeDistance(int param0, int param1, int param2) {
        int var3 = -60 % ((-25 - param2) / 38);
        int var4 = 0;
        var4 = (-((param0 + 1) * param0) + param1 * (1 + param1)) / (2 * param0);
        return var4;
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_h = param1;
          this.field_b = param0;
          this.field_d = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "we.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final PacketBuffer getDownloadedResponse(int param0) {
        if (3 == this.field_p) {
          return this.field_d;
        }
        int var2 = -78 % ((param0 - 79) / 33);
        return null;
    }

    public static void clearChatPreviewAndMenuReferences(int param0) {
        field_l = null;
        field_m = null;
        if (param0 == 25910) {
          field_e = (Sprite[][]) null;
          field_i = null;
          field_c = (String[][]) null;
          field_o = null;
          return;
        }
        AsyncUrlDownload.hasOpenGameDialog(true);
        field_e = (Sprite[][]) null;
        field_i = null;
        field_c = (String[][]) null;
        field_o = null;
    }

    static {
        field_e = new Sprite[6][2];
        field_l = new int[]{0, 1, 4, 1, 1, 1, 1, 1};
        field_f = 0;
        field_j = -1;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
