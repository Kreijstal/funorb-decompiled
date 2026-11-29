/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    static int field_b;
    static NineSliceSpriteRenderer field_f;
    private SecondaryLinkDeque field_c;
    private Thread field_a;
    int field_e;
    private boolean field_d;

    final DiskArchiveRequest requestRead(int param0, SectorCacheStore param1, byte param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_p = false;
          var4.field_C = param1;
          var4.field_z = 3;
          var4.field_j = (long)param0;
          if (param2 != 67) {
            this.field_c = (SecondaryLinkDeque) null;
          }
          this.enqueue(param2 - 4641, var4);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("cd.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param2).append(')').toString());
        }
    }

    final void shutdown(int param0) {
        try {
          this.field_d = true;
          synchronized (this.field_c) {
            this.field_c.notifyAll();
          }
          if (param0 != -20444) {
            return;
          }
          try {
            this.field_a.join();
          } catch (InterruptedException interruptedException) {
          }
          this.field_a = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final static Sprite createSolidSquareSprite(int param0, int param1, byte param2) {
        int var4 = 0;
        int var5 = Transmogrify.field_A ? 1 : 0;
        Sprite var6 = new Sprite(param1, param1);
        Sprite var3 = var6;
        if (param2 >= -18) {
          DiskCacheWorker.getAccountLoginStatusMessage(92);
        }
        for (var4 = 0; var4 < var3.field_w.length; var4++) {
          var6.field_w[var4] = param0;
        }
        return var3;
    }

    private final void enqueue(int param0, DiskArchiveRequest param1) {
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        Throwable decompiledCaughtException = null;
        Object var3 = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_c;
          synchronized (var3) {
            this.field_c.addLast((byte) -128, param1);
            this.field_e = this.field_e + 1;
            this.field_c.notifyAll();
          }
          if (param0 != -4574) {
            DiskCacheWorker.createSolidSquareSprite(3, 60, (byte) 39);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("cd.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 < 5) {
          DiskCacheWorker.clearStaticReferences(-105);
        }
        field_f = null;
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
          var5.field_j = (long)param3;
          if (param2 > -76) {
            field_f = (NineSliceSpriteRenderer) null;
          }
          var5.field_C = param0;
          var5.field_p = false;
          var5.field_z = 2;
          var5.field_B = param1;
          this.enqueue(-4574, var5);
          stackIn_3_0 = var5;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_6_0 = var5_ref;
          stackIn_6_1 = new StringBuilder().append("cd.H(");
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
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final DiskArchiveRequest readNow(SectorCacheStore param0, int param1, boolean param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        Object var5 = null;
        DiskArchiveRequest var6 = null;
        int var8 = 0;
        DiskArchiveRequest stackIn_9_0 = null;
        DiskArchiveRequest stackIn_17_0 = null;
        boolean stackIn_18_1 = false;
        DiskArchiveRequest stackIn_19_0 = null;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        Throwable decompiledCaughtException = null;
        var8 = Transmogrify.field_A ? 1 : 0;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_z = 1;
          var5 = this.field_c;
          synchronized (var5) {
            var6 = (DiskArchiveRequest) (this.field_c.beginForward((byte) 114));
            while (var6 != null) {
              if (~var6.field_j == ~(long)param1 &&
                param0 == var6.field_C &&
                var6.field_z == 2) {
                var4.field_B = var6.field_B;
                var4.field_m = false;
                stackIn_9_0 = var4;
                return stackIn_9_0;
              }
              var6 = (DiskArchiveRequest) (this.field_c.nextForward(108));
            }
          }
          var4.field_B = param0.read(-88, param1);
          var4.field_m = false;
          stackIn_17_0 = var4;
          stackIn_18_1 = (param2);
          stackIn_17_0.field_p = stackIn_18_1;
          stackIn_19_0 = var4;
          return stackIn_19_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_22_0 = var4_ref;
          stackIn_22_1 = new StringBuilder().append("cd.A(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    final static String getAccountLoginStatusMessage(int param0) {
        int var1 = -99 / ((-15 - param0) / 46);
        if (ArchiveRequest.field_v == DisplayNameAndTextResources.field_d) {
          return LoginCredentials.field_g;
        }
        if (IntHashTable.field_a == DisplayNameAndTextResources.field_d) {
          return RichTextLayout.field_g;
        }
        if (!CacheEntry.field_l.hasValidationResult(-26753)) {
          return RichTextLayout.field_g;
        }
        return ValidationStatusWidget.field_F;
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
          var5 = Transmogrify.field_A ? 1 : 0;
          while (!this.field_d) {
            var2 = this.field_c;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_c.removeFirst(-31914));
              if (var7 == null) {
                try {
                  this.field_c.wait();
                } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
                  decompiledCaughtException = decompiledCaughtParameter0;
                  interruptedException = (InterruptedException) (Object) decompiledCaughtException;
                }
                decompiledRegionSelector0 = 0;
              } else {
                this.field_e = this.field_e - 1;
                decompiledRegionSelector0 = 1;
              }
            }
            if (decompiledRegionSelector0 == 0) {
              continue;
            }
            try {
              boolean decompiledFrameRemainder0 = true;
              if (var7.field_z == 2) {
                var7.field_C.write(true, (int)var7.field_j, var7.field_B, var7.field_B.length);
                var7.field_m = false;
              } else {
                if (3 != var7.field_z) {
                  decompiledRegionSelector1 = 0;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  var7.field_B = var7.field_C.read(-80, (int)var7.field_j);
                  var7.field_m = false;
                }
              }
              if (decompiledFrameRemainder0) {
                decompiledRegionSelector1 = 1;
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var6 = (String) null;
              ClientErrorReporter.reportClientError((Throwable) ((Object) var2_ref), 100, (String) null);
              decompiledRegionSelector1 = 0;
            }
            if (decompiledRegionSelector1 != 0) {
              continue;
            }
            var7.field_m = false;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    DiskCacheWorker(PlatformTaskDispatcher param0) {
        PlatformTask var2 = null;
        this.field_c = new SecondaryLinkDeque();
        this.field_d = false;
        this.field_e = 0;
        try {
          var2 = param0.requestThreadStart((Runnable) (this), 5, 65535);
          while (var2.status == 0) {
            NineSliceSpriteRenderer.sleepMillis(10L, -95);
          }
          if (var2.status == 2) {
            throw new RuntimeException();
          }
          this.field_a = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapClientException((Throwable) ((Object) runtimeException), "cd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = 640;
    }
}
