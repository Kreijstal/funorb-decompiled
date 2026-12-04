/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class JaggrabClient implements Runnable {
    private java.net.URL field_g;
    private DataInputStream field_k;
    static ModalDialogHost field_d;
    private AsyncRequest field_c;
    private PlatformTaskDispatcher field_i;
    private AsyncRequest field_h;
    private int field_e;
    private PacketBuffer field_j;
    static int[] field_b;
    private AsyncRequest field_a;
    static Model[] field_f;

    final static boolean canParseDecimalInt(CharSequence param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        boolean stackIn_1_0 = false;
        RuntimeException stackIn_4_0 = null;
        StringBuilder stackIn_4_1 = null;
        String stackIn_5_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var2_int = -68 % ((param1 - 30) / 50);
          stackIn_1_0 = ChatMessage.canParseIntInRadix(10, true, param0, -128);
          return stackIn_1_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_4_0 = var2;
          stackIn_4_1 = new StringBuilder().append("qb.E(");
          if (param0 == null) {
            stackIn_5_2 = "null";
          } else {
            stackIn_5_2 = "{...}";
          }
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) stackIn_4_0), ((StringBuilder) (Object) stackIn_4_1).append(stackIn_5_2).append(',').append(param1).append(')').toString());
        }
    }

    final static int pollLoginPanelAction(int param0, int param1, boolean param2, int param3) {
        if (param3 != 10000) {
          CharSequence var5 = (CharSequence) null;
          JaggrabClient.canParseDecimalInt((CharSequence) null, -15);
          return TextHotspotBounds.updateLoginPanelAndPollAction(1);
        }
        return TextHotspotBounds.updateLoginPanelAndPollAction(1);
    }

    protected final void finalize() {
        if (null != this.field_a) {
          if (this.field_a.result != null) {
            try {
              ((DataInputStream) (this.field_a.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_a = null;
        }
        if (null != this.field_h) {
          if (this.field_h.result != null) {
            try {
              ((java.net.Socket) (this.field_h.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_h = null;
        }
        if (null != this.field_k) {
          try {
            this.field_k.close();
          } catch (Exception exception) {
          }
          this.field_k = null;
        }
        this.field_c = null;
    }

    final PacketBuffer getDownloadedPacket(int param0) {
        if (~this.field_e != param0) {
          return null;
        }
        return this.field_j;
    }

    final synchronized boolean pollDownloadCompletion(int param0) {
        int decompiledRegionSelector0 = 0;
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_e >= 2) {
          return true;
        }
        if (~this.field_e == param0) {
          if (this.field_a == null) {
            this.field_a = this.field_i.requestUrlStream(-90, this.field_g);
          }
          if (this.field_a.status == 0) {
            return false;
          }
          if (this.field_a.status != 1) {
            this.field_a = null;
            this.field_e = this.field_e + 1;
            return false;
          }
        }
        if (this.field_e == 1) {
          if (null == this.field_h) {
            this.field_h = this.field_i.requestSocket(-82, 443, this.field_g.getHost());
          }
          if (this.field_h.status == 0) {
            return false;
          }
          if (this.field_h.status != 1) {
            this.field_e = this.field_e + 1;
            this.field_h = null;
            return false;
          }
        }
        if (null == this.field_k) {
          try {
            if (this.field_e == 0) {
              this.field_k = (DataInputStream) (this.field_a.result);
            }
            if (1 == this.field_e) {
              var4 = (java.net.Socket) (this.field_h.result);
              var4.setSoTimeout(10000);
              var3 = var4.getOutputStream();
              var3.write(17);
              var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_g.getFile() + "\n\n"));
              var3.write(PlayerInputBatch.encodeCp1252Bytes(var5, -711));
              this.field_k = new DataInputStream(var4.getInputStream());
            }
            this.field_j.position = 0;
            decompiledRegionSelector0 = 0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            this.finalize();
            this.field_e = this.field_e + 1;
            decompiledRegionSelector0 = 1;
          }
          if (decompiledRegionSelector0 == 0) {
            if (null == this.field_c) {
              this.field_c = this.field_i.startThread(5, (Runnable) (this), ~param0);
            }
            if (0 == this.field_c.status) {
              return false;
            }
            if (this.field_c.status == 1) {
              return false;
            }
            this.finalize();
            this.field_e = this.field_e + 1;
            return false;
          }
        }
        if (null == this.field_c) {
          this.field_c = this.field_i.startThread(5, (Runnable) (this), ~param0);
        }
        if (0 == this.field_c.status) {
          return false;
        }
        if (this.field_c.status != 1) {
          this.finalize();
          this.field_e = this.field_e + 1;
        }
        return false;
    }

    public static void clearSharedLayoutTables(byte param0) {
        field_b = null;
        if (param0 == -3) {
          field_d = null;
          field_f = null;
          return;
        }
        JaggrabClient.pollLoginPanelAction(73, 2, true, 112);
        field_d = null;
        field_f = null;
    }

    final static void sortMatchResultBreakdowns(int param0, int param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = Vertigo2.field_L ? 1 : 0;
        try {
          ProgressMessageDialog.sortRankingRowIndices(BlastEffectRenderer.field_i, 811497217, param0, QuickChatPhraseDefinition.field_x, FrameTimer.field_b, 0, true);
          if (param1 != 2) {
            field_f = (Model[]) null;
          }
          for (var2_int = 0; BlastEffectRenderer.field_i > var2_int; var2_int++) {
            DropTargetWidgetContainer.field_I[var2_int + param0] = var2_int;
          }
          ProgressMessageDialog.sortRankingRowIndices(BlastEffectRenderer.field_i + param0, 811497217, param0 + param0, RangeMaskTextureFilter.field_y, SoundCache.field_d, param0, false);
          if (BlastEffectRenderer.field_i <= param0) {
            return;
          }
          BlastEffectRenderer.field_i = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) var2), "qb.A(" + param0 + ',' + param1 + ')');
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
          var4 = Vertigo2.field_L ? 1 : 0;
          try {
            while (this.field_j.payload.length > this.field_j.position) {
              var1_int = this.field_k.read(this.field_j.payload, this.field_j.position, this.field_j.payload.length - this.field_j.position);
              if (0 <= var1_int) {
                this.field_j.position = this.field_j.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_j.position == this.field_j.payload.length) {
              throw JaggrabClient.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_j.payload.length + " " + this.field_g));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_e = 3;
            }
            return;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2 = this;
            synchronized (var2) {
              this.finalize();
              this.field_e = this.field_e + 1;
            }
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    JaggrabClient(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_i = param0;
          this.field_g = param1;
          this.field_j = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "qb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_f = new Model[2];
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
