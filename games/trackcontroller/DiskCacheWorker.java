/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DiskCacheWorker implements Runnable {
    static int field_b;
    private SecondaryNodeQueueWithCursor field_f;
    static BufferedCacheFile field_c;
    private boolean field_g;
    static int[] field_d;
    int field_a;
    private Thread field_e;

    final DiskArchiveRequest requestRead(boolean param0, int param1, DiskArchiveStore param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        String var5 = null;
        DiskArchiveRequest stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_A = param2;
          var4.field_m = (long)param1;
          var4.field_y = 3;
          if (!param0) {
            var5 = (String) null;
            DiskCacheWorker.containsNonAsciiAlphanumeric((String) null, (byte) -25);
          }
          var4.field_q = false;
          this.enqueue(false, var4);
          stackIn_3_0 = var4;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = decompiledCaughtException;
          stackIn_6_0 = var4_ref;
          stackIn_6_1 = new StringBuilder().append("sd.C(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static PendingHighscoreSubmission queueScoreSubmission(int param0, int param1, int param2, int param3, boolean param4, int param5, int param6, int[] param7, int param8) {
        PendingHighscoreSubmission var9 = null;
        RuntimeException var9_ref = null;
        PendingHighscoreSubmission stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param4) {
            DiskCacheWorker.resetStaticState((byte) 126);
          }
          var9 = new PendingHighscoreSubmission(param3, param2, param5, param6, param0, param8, param7);
          ImageProducerRasterBuffer.field_e.addLast((byte) -114, var9);
          LeaderboardRequestAndAccountSupport.writeScoreSubmissionPacket(param1, var9, (byte) 125);
          stackIn_3_0 = var9;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var9_ref = decompiledCaughtException;
          stackIn_6_0 = var9_ref;
          stackIn_6_1 = new StringBuilder().append("sd.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param8).append(')').toString());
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
          var5 = TrackController.field_F ? 1 : 0;
          while (!this.field_g) {
            var2 = this.field_f;
            synchronized (var2) {
              var7 = (DiskArchiveRequest) (this.field_f.removeFirst(-58));
              if (var7 == null) {
                try {
                  this.field_f.wait();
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
              if (var7.field_y == 2) {
                var7.field_A.write(-1023648016, (int)var7.field_m, var7.field_z, var7.field_z.length);
                var7.field_w = false;
              } else {
                if (var7.field_y == 3) {
                  var7.field_z = var7.field_A.read((byte) -95, (int)var7.field_m);
                  var7.field_w = false;
                } else {
                  var7.field_w = false;
                }
              }
            } catch (java.lang.Exception decompiledCaughtParameter1) {
              decompiledCaughtException = decompiledCaughtParameter1;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var6 = (String) null;
              WeightedObjectCache.reportClientError((Throwable) ((Object) var2_ref), 0, (String) null);
              var7.field_w = false;
            }
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final DiskArchiveRequest requestWrite(int param0, byte[] param1, DiskArchiveStore param2, byte param3) {
        DiskArchiveRequest var5 = null;
        RuntimeException var5_ref = null;
        DiskArchiveRequest stackIn_2_0 = null;
        DiskArchiveRequest stackIn_4_0 = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = new DiskArchiveRequest();
          var5.field_A = param2;
          var5.field_z = param1;
          if (param3 < 75) {
            stackIn_2_0 = (DiskArchiveRequest) null;
            return stackIn_2_0;
          }
          var5.field_q = false;
          var5.field_m = (long)param0;
          var5.field_y = 2;
          this.enqueue(false, var5);
          stackIn_4_0 = var5;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_7_0 = var5_ref;
          stackIn_7_1 = new StringBuilder().append("sd.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param3).append(')').toString());
        }
    }

    final void shutdown(int param0) {
        try {
          this.field_g = true;
          synchronized (this.field_f) {
            this.field_f.notifyAll();
          }
          try {
            this.field_e.join();
            int var2_int = -87 / ((-47 - param0) / 50);
          } catch (InterruptedException interruptedException) {
          }
          this.field_e = null;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void enqueue(boolean param0, DiskArchiveRequest param1) {
        DiskArchiveStore var5 = null;
        SecondaryNodeQueueWithCursor stackIn_3_0 = null;
        DiskArchiveRequest stackIn_3_1 = null;
        boolean stackIn_4_2 = false;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        Throwable decompiledCaughtException = null;
        Object var3 = null;
        RuntimeException var3_ref = null;
        try {
          var3 = this.field_f;
          synchronized (var3) {
            stackIn_3_0 = this.field_f;
            stackIn_3_1 = (DiskArchiveRequest) (param1);
            stackIn_4_2 = !(param0);
            ((SecondaryNodeQueueWithCursor) (Object) stackIn_3_0).addLast(stackIn_3_1, stackIn_4_2);
            this.field_a = this.field_a + 1;
            this.field_f.notifyAll();
            if (param0) {
              var5 = (DiskArchiveStore) null;
              this.requestRead(true, -108, (DiskArchiveStore) null);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_13_0 = var3_ref;
          stackIn_13_1 = new StringBuilder().append("sd.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final DiskArchiveRequest readNow(byte param0, int param1, DiskArchiveStore param2) {
        DiskArchiveRequest var4 = null;
        RuntimeException var4_ref = null;
        Object var5 = null;
        int var6 = 0;
        DiskArchiveRequest var7 = null;
        int var9 = 0;
        DiskArchiveRequest stackIn_9_0 = null;
        DiskArchiveRequest stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        Throwable decompiledCaughtException = null;
        var9 = TrackController.field_F ? 1 : 0;
        try {
          var4 = new DiskArchiveRequest();
          var4.field_y = 1;
          var5 = this.field_f;
          synchronized (var5) {
            var6 = -96 / ((-57 - param0) / 47);
            var7 = (DiskArchiveRequest) (this.field_f.beginQueueTraversal(48));
            while (var7 != null) {
              if (var7.field_m == (long)param1 &&
                var7.field_A == param2 &&
                var7.field_y == 2) {
                var4.field_z = var7.field_z;
                var4.field_w = false;
                stackIn_9_0 = var4;
                return stackIn_9_0;
              }
              var7 = (DiskArchiveRequest) (this.field_f.nextQueuedNode((byte) 77));
            }
          }
          var4.field_z = param2.read((byte) -123, param1);
          var4.field_w = false;
          var4.field_q = true;
          stackIn_16_0 = var4;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_19_0 = var4_ref;
          stackIn_19_1 = new StringBuilder().append("sd.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final static boolean containsNonAsciiAlphanumeric(String param0, byte param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = TrackController.field_F ? 1 : 0;
        try {
          if (param1 < 60) {
            field_c = (BufferedCacheFile) null;
          }
          for (var2_int = 0; var2_int < param0.length(); var2_int++) {
            var3 = param0.charAt(var2_int);
            if (!SecondaryNodeDeque.isAsciiLetter((char) var3, 122) &&
              !ConfirmedEmailAvailabilityValidator.isAsciiDigit(-124, (char) var3)) {
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("sd.H(");
          if (param0 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void resetStaticState(byte param0) {
        if (param0 >= -76) {
          field_b = -14;
        }
        field_d = null;
        field_c = null;
    }

    DiskCacheWorker(PlatformTaskDispatcher param0) {
        PlatformTask var2 = null;
        this.field_f = new SecondaryNodeQueueWithCursor();
        this.field_a = 0;
        this.field_g = false;
        try {
          var2 = param0.requestThreadStart(5, (Runnable) (this), 94);
          while (var2.status == 0) {
            MidiInstrumentNoteUsage.sleepMillis(10L, false);
          }
          if (var2.status == 2) {
            throw new RuntimeException();
          }
          this.field_e = (Thread) (var2.result);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "sd.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_d = new int[8192];
    }
}
