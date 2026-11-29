/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class AsyncUrlDownload implements Runnable {
    private int field_c;
    static boolean field_b;
    private PlatformTask field_j;
    private DataInputStream field_i;
    private PlatformTask field_g;
    private PlatformTask field_a;
    private java.net.URL field_f;
    static boolean field_e;
    private PlatformTaskDispatcher field_d;
    private PacketBuffer field_h;

    protected final void finalize() {
        if (null != this.field_g) {
          if (this.field_g.result != null) {
            try {
              ((DataInputStream) (this.field_g.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_g = null;
        }
        if (null != this.field_a) {
          if (this.field_a.result != null) {
            try {
              ((java.net.Socket) (this.field_a.result)).close();
            } catch (Exception exception) {
            }
          }
          this.field_a = null;
        }
        if (null != this.field_i) {
          try {
            this.field_i.close();
          } catch (Exception exception) {
          }
          this.field_i = null;
        }
        this.field_j = null;
    }

    public final void run() {
        try {
          int var1_int = 0;
          Object var1 = null;
          Throwable var2 = null;
          int var4 = 0;
          Throwable decompiledCaughtException = null;
          Object var2_ref = null;
          var4 = stellarshard.field_B;
          try {
            while (this.field_h.position < this.field_h.payload.length) {
              var1_int = this.field_i.read(this.field_h.payload, this.field_h.position, this.field_h.payload.length - this.field_h.position);
              if (var1_int >= 0) {
                this.field_h.position = this.field_h.position + var1_int;
                continue;
              }
              break;
            }
            if (this.field_h.position == this.field_h.payload.length) {
              throw AsyncUrlDownload.<RuntimeException>throwUnchecked(new Exception("HG1: " + this.field_h.payload.length + " " + this.field_f));
            }
            var1 = this;
            synchronized (var1) {
              this.finalize();
              this.field_c = 3;
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var1 = (Exception) (Object) decompiledCaughtException;
            var2_ref = this;
            synchronized (var2_ref) {
              this.finalize();
              this.field_c = this.field_c + 1;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static java.awt.Container getWindowedGameContainer(boolean param0) {
        if (!param0) {
          AsyncUrlDownload.getWindowedGameContainer(true);
        }
        if (DualLinkNode.field_q != null) {
          return (java.awt.Container) ((Object) DualLinkNode.field_q);
        }
        return (java.awt.Container) ((Object) EmailLoginCredentials.getActiveApplet((byte) -112));
    }

    final synchronized boolean pollDownloadCompletion(int param0) {
        Throwable decompiledCaughtException = null;
        IOException var2 = null;
        OutputStream var3 = null;
        java.net.Socket var4 = null;
        CharSequence var5 = null;
        if (this.field_c >= 2) {
          return true;
        }
        if (this.field_c == 0) {
          if (null == this.field_g) {
            this.field_g = this.field_d.requestUrlStream(5284, this.field_f);
          }
          if (this.field_g.status == 0) {
            return false;
          }
          if (this.field_g.status != 1) {
            this.field_c = this.field_c + 1;
            this.field_g = null;
            return false;
          }
        }
        if (param0 != 14709) {
          this.finalize();
        }
        if (this.field_c == 1) {
          if (null == this.field_a) {
            this.field_a = this.field_d.requestDirectSocket(this.field_f.getHost(), (byte) 34, 443);
          }
          if (this.field_a.status == 0) {
            return false;
          }
          if (1 != this.field_a.status) {
            this.field_c = this.field_c + 1;
            this.field_a = null;
            return false;
          }
        }
        if (this.field_i == null) {
          try {
            if (0 == this.field_c) {
              this.field_i = (DataInputStream) (this.field_g.result);
            }
            if (this.field_c == 1) {
              var4 = (java.net.Socket) (this.field_a.result);
              var4.setSoTimeout(10000);
              var3 = var4.getOutputStream();
              var3.write(17);
              var5 = (CharSequence) ((Object) ("JAGGRAB " + this.field_f.getFile() + "\n\n"));
              var3.write(PendingProgressSubmission.encodeCp1252Bytes(var5, -20650));
              this.field_i = new DataInputStream(var4.getInputStream());
            }
            this.field_h.position = 0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (IOException) (Object) decompiledCaughtException;
            this.finalize();
            this.field_c = this.field_c + 1;
          }
        }
        if (this.field_j == null) {
          this.field_j = this.field_d.requestThreadStart((Runnable) (this), 5, 0);
        }
        if (this.field_j.status == 0) {
          return false;
        }
        if (this.field_j.status == 1) {
          return false;
        }
        this.finalize();
        this.field_c = this.field_c + 1;
        return false;
    }

    final PacketBuffer getResponseBuffer(int param0) {
        if (~this.field_c == param0) {
          return this.field_h;
        }
        return null;
    }

    final static void handleAchievementAndProgressReply(byte param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PendingProgressQuery var4 = null;
        int var4_int = 0;
        int var5 = 0;
        AchievementUnlockRequest var5_ref_fk = null;
        int[] var6 = null;
        int var8 = 0;
        CipheredBitPacketBuffer var10 = null;
        int[] var11 = null;
        int[] var12 = null;
        var8 = stellarshard.field_B;
        try {
          boolean decompiledFrameRemainder0 = true;
          var10 = EditableTextField.field_N;
          var2 = var10.readUnsignedByte(4);
          var3 = var10.readUnsignedByte(4);
          if (var2 == 0) {
            var4 = (PendingProgressQuery) (ResourceArchive.field_b.beginForward(-79));
            if (var4 == null) {
              IntrusiveDeque.closeGameSocket(-2290);
              return;
            }
            var5 = -var10.position + GamePacketState.field_b;
            var12 = var4.field_s;
            var11 = var12;
            var6 = var11;
            if (var5 > var12.length << 2) {
              var5 = var12.length << 2;
            }
            for (var7 = 0; var7 < var5; var7++) {
              var6[var7 >> 2] = var6[var7 >> 2] + (var10.readUnsignedByte(4) << DirectByteStorage.bitwiseAnd(768, var7 << 8));
            }
            var4.field_m = true;
            var4.unlink(20);
          } else {
            if (var2 == 1) {
              var4_int = var10.readSignedSmart(-64);
              var5_ref_fk = (AchievementUnlockRequest) (MenuRowController.field_c.beginForward(-93));
              while (var5_ref_fk != null) {
                if (var3 != var5_ref_fk.field_l ||
                  var5_ref_fk.field_p != var4_int) {
                  var5_ref_fk = (AchievementUnlockRequest) (MenuRowController.field_c.nextForward((byte) 72));
                  continue;
                }
                break;
              }
              if (var5_ref_fk == null) {
                IntrusiveDeque.closeGameSocket(-2290);
                return;
              }
              var5_ref_fk.unlink(20);
              decompiledFrameRemainder0 = false;
            }
            else {
              GameEntity.reportClientError(-115, "LR1: " + LoginMethodPreference.formatInboundPacketDebug((byte) -96), (Throwable) null);
              IntrusiveDeque.closeGameSocket(-2290);
            }
          }
          if (param0 >= -41) {
            AsyncUrlDownload.handleAchievementAndProgressReply((byte) -96);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var1), "v.B(" + param0 + ')');
        }
    }

    AsyncUrlDownload(PlatformTaskDispatcher param0, java.net.URL param1, int param2) {
        try {
          this.field_d = param0;
          this.field_f = param1;
          this.field_h = new PacketBuffer(param2);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "v.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_b = false;
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable throwable) throws T {
        throw (T) throwable;
    }
}
