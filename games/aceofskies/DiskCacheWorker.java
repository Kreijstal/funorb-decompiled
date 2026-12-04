/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    static String field_a;
    private SecondaryNodeDeque field_f;
    static String field_k;
    static String field_b;
    static AccountRequestState field_h;
    static String field_i;
    static IndexedSprite[] field_e;
    private boolean field_j;
    int field_d;
    static int[] field_g;
    private Thread field_c;

    final DiskArchiveRequest requestWrite(byte[] param0, SectorCacheStore param1, boolean param2, int param3) {
        String stackIn_7_2 = null;
        String stackIn_10_2 = null;
        try {
          DiskArchiveRequest var5 = new DiskArchiveRequest();
          var5.secondaryKey = (long)param3;
          var5.field_u = param0;
          var5.field_v = 2;
          var5.field_x = param1;
          var5.field_q = false;
          if (!param2) {
            DiskCacheWorker.clearDiskCacheWorkerSharedReferences(-85);
          }
          this.enqueue((byte) -88, var5);
          DiskArchiveRequest stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5_ref = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var5_ref;
          StringBuilder stackIn_6_1 = new StringBuilder().append("dk.A(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          StringBuilder stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final DiskArchiveRequest readNow(SectorCacheStore param0, byte param1, int param2) {
        String stackIn_22_2 = null;
        int var8 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param1 <= 53) {
            this.field_j = false;
          }
          DiskArchiveRequest var4 = new DiskArchiveRequest();
          var4.field_v = 1;
          Object var5 = this.field_f;
          synchronized (var5) {
            DiskArchiveRequest var6 = (DiskArchiveRequest) (this.field_f.beginForward((byte) 52));
            while (var6 != null) {
              if (var6.secondaryKey == (long)param2 &&
                param0 == var6.field_x &&
                var6.field_v == 2) {
                var4.field_p = false;
                var4.field_u = var6.field_u;
                DiskArchiveRequest stackIn_11_0 = var4;
                return stackIn_11_0;
              }
              var6 = (DiskArchiveRequest) (this.field_f.nextForward(31542));
            }
          }
          var4.field_u = param0.read(param2, 255);
          var4.field_q = true;
          var4.field_p = false;
          DiskArchiveRequest stackIn_18_0 = var4;
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          RuntimeException stackIn_21_0 = var4_ref;
          StringBuilder stackIn_21_1 = new StringBuilder().append("dk.C(");
          if (param0 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDiskCacheWorkerSharedReferences(int param0) {
        if (param0 == -4) {
          field_h = null;
          field_e = null;
          field_a = null;
          field_k = null;
          field_i = null;
          field_g = null;
          field_b = null;
          return;
        }
        DiskCacheWorker.hasAnyFlagInMask22(-105, 77, (byte) -91);
        field_h = null;
        field_e = null;
        field_a = null;
        field_k = null;
        field_i = null;
        field_g = null;
        field_b = null;
    }

    public final void run() {
        try {
          DiskArchiveRequest var7 = null;
          boolean decompiledRegionSelector0 = false;
          boolean decompiledRegionSelector1 = false;
          Throwable decompiledCaughtException = null;
          int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
          while (!this.field_j) {
            Object var2 = this.field_f;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_f.removeFirst(-18520));
              if (var7 == null) {
                try {
                  this.field_f.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  InterruptedException interruptedException = (InterruptedException) (Object) decompiledCaughtException;
                }
                decompiledRegionSelector0 = false;
              } else {
                this.field_d = this.field_d - 1;
                decompiledRegionSelector0 = true;
              }
            }
            if (!decompiledRegionSelector0) {
              continue;
            }
            try {
              boolean decompiledFrameRemainder0 = true;
              if (2 == var7.field_v) {
                var7.field_x.write(var7.field_u.length, 255, (int)var7.secondaryKey, var7.field_u);
                var7.field_p = false;
              } else if (var7.field_v == 3) {
                var7.field_u = var7.field_x.read((int)var7.secondaryKey, 255);
                decompiledRegionSelector1 = true;
                decompiledFrameRemainder0 = false;
              } else {
                var7.field_p = false;
              }
              if (decompiledFrameRemainder0) {
                decompiledRegionSelector1 = false;
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              Exception var2_ref = (Exception) (Object) decompiledCaughtException;
              String var6 = (String) null;
              ClientErrorAndReconnectState.reportClientException((String) null, (byte) -52, (Throwable) ((Object) var2_ref));
              decompiledRegionSelector1 = true;
            }
            if (!decompiledRegionSelector1) {
              continue;
            }
            var7.field_p = false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void shutdown(byte param0) {
        try {
          this.field_j = true;
          synchronized (this.field_f) {
            this.field_f.notifyAll();
          }
          if (param0 != -85) {
            field_k = (String) null;
          }
          try {
            this.field_c.join();
          } catch (InterruptedException interruptedException) {
          }
          this.field_c = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static boolean hasAnyFlagInMask22(int param0, int param1, byte param2) {
        if (param2 == -84) {
          return 0 != (param0 & 34) ? true : false;
        }
        field_a = (String) null;
        return 0 != (param0 & 34) ? true : false;
    }

    final DiskArchiveRequest requestRead(byte param0, SectorCacheStore param1, int param2) {
        String stackIn_7_2 = null;
        try {
          DiskArchiveRequest var4 = new DiskArchiveRequest();
          if (param0 != 95) {
            SectorCacheStore var5 = (SectorCacheStore) null;
            this.requestRead((byte) -41, (SectorCacheStore) null, 82);
          }
          var4.field_v = 3;
          var4.field_q = false;
          var4.secondaryKey = (long)param2;
          var4.field_x = param1;
          this.enqueue((byte) -76, var4);
          DiskArchiveRequest stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4_ref = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var4_ref;
          StringBuilder stackIn_6_1 = new StringBuilder().append("dk.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    DiskCacheWorker(SystemTaskService param0) {
        this.field_f = new SecondaryNodeDeque();
        this.field_j = false;
        this.field_d = 0;
        try {
          SystemTask var2 = param0.requestThreadStart(5, 1048576, (Runnable) (this));
          while (var2.status == 0) {
            IntrusiveNode.sleepMillis(10L, false);
          }
          if (var2.status == 2) {
            throw new RuntimeException();
          }
          this.field_c = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "dk.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    private final void enqueue(byte param0, DiskArchiveRequest param1) {
        Object var3 = null;
        Throwable var4 = null;
        String stackIn_12_2 = null;
        try {
          var3 = this.field_f;
          synchronized (var3) {
            this.field_f.addLast(2, param1);
            this.field_d = this.field_d + 1;
            if (param0 > -55) {
              return;
            }
            this.field_f.notifyAll();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          Throwable decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (RuntimeException) (Object) decompiledCaughtException;
          Object stackIn_11_0 = var3;
          StringBuilder stackIn_11_1 = new StringBuilder().append("dk.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) (stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    static {
        field_b = "Fullscreen";
        field_a = "to keep fullscreen or";
        field_k = "Name is available";
        field_i = "Email address is unavailable";
        field_g = new int[8192];
        field_h = new AccountRequestState();
    }
}
