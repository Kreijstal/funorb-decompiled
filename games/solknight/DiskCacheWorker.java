/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    static java.awt.Color field_e;
    private ArchiveRequestDeque field_d;
    private Thread field_c;
    int field_a;
    private boolean field_b;

    public static void clearStaticReferences(int param0) {
        field_e = null;
        if (param0 == 3) {
          return;
        }
        field_e = (java.awt.Color) null;
    }

    final DiskArchiveRequest requestWrite(int param0, int param1, SectorCacheStore param2, byte[] param3) {
        DiskArchiveRequest var5 = null;
        RuntimeException var5_ref = null;
        byte[] var6 = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = new DiskArchiveRequest();
          var5.field_u = param3;
          var5.secondaryKey = (long)param1;
          if (param0 < 45) {
            var6 = (byte[]) null;
            this.requestWrite(113, 43, (SectorCacheStore) null, (byte[]) null);
          }
          var5.field_w = 2;
          var5.field_r = false;
          var5.field_x = param2;
          this.enqueue((byte) -87, var5);
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("ae.F(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final DiskArchiveRequest readNow(SectorCacheStore param0, int param1, int param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        Object var5 = null;
        Object var5_ref = null;
        DiskArchiveRequest var6 = null;
        int var8 = 0;
        DiskArchiveRequest stackIn_4_0 = null;
        DiskArchiveRequest stackIn_10_0 = null;
        DiskArchiveRequest stackIn_17_0 = null;
        RuntimeException stackIn_20_0 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        Throwable decompiledCaughtException = null;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_w = 1;
          var5_ref = this.field_d;
          synchronized (var5_ref) {
            var6 = (DiskArchiveRequest) (this.field_d.nextBackward(125));
            if (param2 > -100) {
              stackIn_4_0 = (DiskArchiveRequest) null;
              return stackIn_4_0;
            }
            while (var6 != null) {
              if (~(long)param1 == ~var6.secondaryKey &&
                param0 == var6.field_x &&
                var6.field_w == 2) {
                var4.field_u = var6.field_u;
                var4.field_m = false;
                stackIn_10_0 = var4;
                return stackIn_10_0;
              }
              var6 = (DiskArchiveRequest) (this.field_d.nextIterationNode(-1));
            }
          }
          var4.field_u = param0.read(-925871512, param1);
          var4.field_r = true;
          var4.field_m = false;
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_20_0 = var4_ref;
          stackIn_20_1 = new StringBuilder().append("ae.B(");
          if (param0 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_20_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final void shutdown(int param0) {
        try {
          DiskArchiveRequest var4 = null;
          if (param0 != 5) {
            var4 = (DiskArchiveRequest) null;
            this.enqueue((byte) -127, (DiskArchiveRequest) null);
          }
          this.field_b = true;
          synchronized (this.field_d) {
            this.field_d.notifyAll();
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

    private final void enqueue(byte param0, DiskArchiveRequest param1) {
        Object var3 = null;
        Throwable var4 = null;
        Object stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          var3 = this.field_d;
          synchronized (var3) {
            this.field_d.addFirst(param1, 0);
            if (param0 >= -79) {
              return;
            }
            this.field_a = this.field_a + 1;
            this.field_d.notifyAll();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_11_0 = var3;
          stackIn_11_1 = new StringBuilder().append("ae.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) (stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final DiskArchiveRequest requestRead(int param0, SectorCacheStore param1, int param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new DiskArchiveRequest();
          if (param0 > -56) {
            this.run();
          }
          var4.field_w = 3;
          var4.field_x = param1;
          var4.field_r = false;
          var4.secondaryKey = (long)param2;
          this.enqueue((byte) -94, var4);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("ae.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    public final void run() {
        try {
          InterruptedException interruptedException = null;
          Object var2 = null;
          int var5 = 0;
          DiskArchiveRequest var7 = null;
          int decompiledRegionSelector0 = 0;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          String var6 = null;
          var5 = SolKnight.field_L ? 1 : 0;
          while (!this.field_b) {
            var2 = this.field_d;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_d.removeTailNode(0));
              if (var7 == null) {
                try {
                  this.field_d.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  interruptedException = (InterruptedException) (Object) decompiledCaughtException;
                }
                decompiledRegionSelector0 = 0;
              } else {
                this.field_a = this.field_a - 1;
                decompiledRegionSelector0 = 1;
              }
            }
            if (decompiledRegionSelector0 == 0) {
              continue;
            }
            try {
              if (var7.field_w == 2) {
                var7.field_x.write((byte) -46, (int)var7.secondaryKey, var7.field_u, var7.field_u.length);
                var7.field_m = false;
              } else {
                if (3 == var7.field_w) {
                  var7.field_u = var7.field_x.read(-925871512, (int)var7.secondaryKey);
                  var7.field_m = false;
                } else {
                  var7.field_m = false;
                }
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var6 = (String) null;
              ThreePieceFrameSprites.reportClientError((Throwable) ((Object) var2_ref), (String) null, 1);
              var7.field_m = false;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static void loadStartupLogoJingle(int param0, Archive param1) {
        VorbisSample var2 = null;
        try {
          if (param0 != 26197) {
            field_e = (java.awt.Color) null;
          }
          VorbisSample.decodeSetup(param1.getFileByName(param0 ^ 26193, "headers.packvorbis", ""));
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ae.E(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    DiskCacheWorker(PlatformTaskDispatcher param0) {
        PlatformTask var2 = null;
        this.field_d = new ArchiveRequestDeque();
        this.field_b = false;
        this.field_a = 0;
        try {
          var2 = param0.requestThreadStart(5, -51, (Runnable) (this));
          while (var2.status == 0) {
            ModalDialogHost.sleepMillis((byte) 90, 10L);
          }
          if (2 == var2.status) {
            throw new RuntimeException();
          }
          this.field_c = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ae.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_e = new java.awt.Color(10040319);
    }
}
