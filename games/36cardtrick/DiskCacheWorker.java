/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    static FullscreenFocusCanvas field_a;
    private SecondaryLinkDeque field_e;
    int field_b;
    private Thread field_d;
    private boolean field_c;

    final static void readAchievementSubmissionReplies(int param0) {
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        PendingAchievementAcknowledgement var4_ref_rh = null;
        int var4 = 0;
        Object var5 = null;
        int var6 = 0;
        PendingAchievementDataRequest var8 = null;
        BitPacketBuffer var9 = null;
        byte[] var13 = null;
        RuntimeException decompiledCaughtException = null;
        var6 = Main.field_T;
        try {
          if (param0 > -122) {
            return;
          }
          var9 = EmailFormatValidator.field_j;
          var2 = var9.readUnsignedByte(-128);
          if (var2 == 0) {
            var8 = (PendingAchievementDataRequest) (CheckboxWidget.field_G.beginForward((byte) 74));
            if (var8 == null) {
              GameConnectionCleanup.closeGameConnection((byte) -128);
              return;
            }
            var4 = var9.readUnsignedByte(24);
            if (var4 != 0) {
              var13 = new byte[var4];
              var9.readBytes(121, var13, 0, var4);
            } else {
              var5 = null;
            }
            var9.position = var9.position + 4;
            if (var9.verifyCrc32(-1)) {
              var8.unlink(96);
              return;
            }
            GameConnectionCleanup.closeGameConnection((byte) -125);
            return;
          }
          if (var2 != 1) {
            DebouncedFieldValidator.reportClientError((Throwable) null, (byte) 41, "A1: " + TooltipStyle.formatIncomingPacketDiagnostics((byte) 92));
            GameConnectionCleanup.closeGameConnection((byte) -126);
            return;
          }
          var3 = var9.readInt((byte) 124);
          var4_ref_rh = (PendingAchievementAcknowledgement) (QuickChatDynamicCommand.field_e.beginForward((byte) 74));
          while (var4_ref_rh != null) {
            if (var4_ref_rh.field_i != var3) {
              var4_ref_rh = (PendingAchievementAcknowledgement) (QuickChatDynamicCommand.field_e.nextForward((byte) -120));
              continue;
            }
            break;
          }
          if (var4_ref_rh == null) {
            GameConnectionCleanup.closeGameConnection((byte) -128);
            return;
          }
          var4_ref_rh.unlink(122);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "gj.E(" + param0 + ')');
        }
    }

    final DiskArchiveRequest requestRead(int param0, int param1, SectorCacheStore param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_o = false;
          var4.field_s = 3;
          var4.field_j = (long)param0;
          var4.field_v = param2;
          this.enqueue(0, var4);
          if (param1 != -3) {
            this.field_d = (Thread) null;
          }
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("gj.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final void shutdown(int param0) {
        try {
          InterruptedException var2 = null;
          Throwable decompiledCaughtException = null;
          Object var2_ref = null;
          this.field_c = true;
          var2_ref = this.field_e;
          synchronized (var2_ref) {
            this.field_e.notifyAll();
          }
          try {
            this.field_d.join();
            if (param0 < 72) {
              this.field_d = (Thread) null;
              this.field_d = null;
              return;
            }
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var2 = (InterruptedException) (Object) decompiledCaughtException;
          }
          this.field_d = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public final void run() {
        try {
          InterruptedException interruptedException = null;
          Object var2 = null;
          int var5 = 0;
          DiskArchiveRequest var7 = null;
          int decompiledRegionSelector0 = 0;
          int decompiledRegionSelector1 = 0;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          String var6 = null;
          var5 = Main.field_T;
          while (!this.field_c) {
            var2 = this.field_e;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_e.removeFirst(30));
              if (var7 == null) {
                try {
                  this.field_e.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  interruptedException = (InterruptedException) (Object) decompiledCaughtException;
                }
                decompiledRegionSelector0 = 0;
              } else {
                this.field_b = this.field_b - 1;
                decompiledRegionSelector0 = 1;
              }
            }
            if (decompiledRegionSelector0 == 0) {
              continue;
            }
            try {
              boolean decompiledFrameRemainder0 = true;
              if (2 != var7.field_s) {
                if (var7.field_s != 3) {
                  decompiledRegionSelector1 = 1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  var7.field_r = var7.field_v.read((byte) 19, (int)var7.field_j);
                  var7.field_n = false;
                }
              } else {
                var7.field_v.write(var7.field_r, 111, var7.field_r.length, (int)var7.field_j);
                var7.field_n = false;
              }
              if (decompiledFrameRemainder0) {
                decompiledRegionSelector1 = 0;
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var6 = (String) null;
              DebouncedFieldValidator.reportClientError((Throwable) ((Object) var2_ref), (byte) 119, (String) null);
              decompiledRegionSelector1 = 1;
            }
            if (decompiledRegionSelector1 == 0) {
              continue;
            }
            var7.field_n = false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final DiskArchiveRequest requestWrite(SectorCacheStore param0, byte[] param1, int param2, int param3) {
        DiskArchiveRequest var5 = null;
        RuntimeException var5_ref = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = new DiskArchiveRequest();
          var5.field_j = (long)param2;
          if (param3 != -23167) {
            this.field_e = (SecondaryLinkDeque) null;
          }
          var5.field_r = param1;
          var5.field_v = param0;
          var5.field_s = 2;
          var5.field_o = false;
          this.enqueue(0, var5);
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("gj.D(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final void enqueue(int param0, DiskArchiveRequest param1) {
        synchronized (this.field_e) {
          this.field_e.addLast((byte) -108, param1);
          if (param0 != 0) {
            this.field_d = (Thread) null;
          }
          this.field_b = this.field_b + 1;
          this.field_e.notifyAll();
        }
    }

    final DiskArchiveRequest readNow(int param0, SectorCacheStore param1, int param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        Object var5 = null;
        DiskArchiveRequest var6 = null;
        int var8 = 0;
        DiskArchiveRequest stackIn_8_0 = null;
        DiskArchiveRequest stackIn_15_0 = null;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        Throwable decompiledCaughtException = null;
        var8 = Main.field_T;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_s = param0;
          var5 = this.field_e;
          synchronized (var5) {
            var6 = (DiskArchiveRequest) (this.field_e.beginForward((byte) -114));
            while (var6 != null) {
              if (~var6.field_j == ~(long)param2 &&
                param1 == var6.field_v &&
                var6.field_s == 2) {
                var4.field_n = false;
                var4.field_r = var6.field_r;
                stackIn_8_0 = var4;
                return stackIn_8_0;
              }
              var6 = (DiskArchiveRequest) (this.field_e.nextForward((byte) -122));
            }
          }
          var4.field_r = param1.read((byte) 19, param2);
          var4.field_o = true;
          var4.field_n = false;
          stackIn_15_0 = var4;
          return stackIn_15_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_18_0 = var4_ref;
          stackIn_18_1 = new StringBuilder().append("gj.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 != 14) {
          field_a = (FullscreenFocusCanvas) null;
          field_a = null;
          return;
        }
        field_a = null;
    }

    DiskCacheWorker(PlatformTaskDispatcher param0) {
        PlatformTask var2 = null;
        this.field_e = new SecondaryLinkDeque();
        this.field_b = 0;
        this.field_c = false;
        try {
          var2 = param0.requestThreadStart(0, 5, (Runnable) (this));
          while (0 == var2.status) {
            BoundedRandomAccessFile.sleepMillis((byte) -112, 10L);
          }
          if (var2.status == 2) {
            throw new RuntimeException();
          }
          this.field_d = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "gj.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
