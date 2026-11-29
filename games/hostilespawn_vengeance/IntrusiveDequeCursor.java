/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntrusiveDequeCursor {
    static String field_b;
    private IntrusiveDeque field_c;
    private IntrusiveNode field_a;
    static String field_d;

    final IntrusiveNode beginForwardAt(IntrusiveNode param0, boolean param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        IntrusiveNode stackIn_2_0 = null;
        Object stackIn_9_0 = null;
        IntrusiveNode stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1) {
            stackIn_2_0 = (IntrusiveNode) null;
            return stackIn_2_0;
          }
          if (param0 == null) {
            var3 = this.field_c.sentinel.field_g;
          } else {
            var3 = param0;
          }
          if (this.field_c.sentinel == var3) {
            this.field_a = null;
            stackIn_9_0 = null;
            return (IntrusiveNode) (stackIn_9_0);
          }
          this.field_a = var3.field_g;
          stackIn_11_0 = var3;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_14_0 = var3_ref;
          stackIn_14_1 = new StringBuilder().append("fl.A(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(byte param0) {
        if (param0 >= -25) {
          return;
        }
        field_b = null;
        field_d = null;
    }

    final static int getPlayerRankIndex(int param0) {
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int stackIn_4_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        var2 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (ArchiveSourceManager.field_i < 50) {
            stackIn_4_0 = 0;
            return stackIn_4_0;
          }
          if (param0 >= -60) {
            IntrusiveDequeCursor.clearStaticReferences((byte) 15);
          }
          var1_int = 1;
          while (true) {
            if (TextLineMetrics.field_g.length <= var1_int) {
              stackIn_14_0 = TextLineMetrics.field_g.length - 1;
              return stackIn_14_0;
            }
            if (TextLineMetrics.field_g[var1_int] <= InvasionMissionScript.field_s) {
              var1_int++;
              continue;
            }
            break;
          }
          stackIn_11_0 = -1 + var1_int;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "fl.H(" + param0 + ')');
        }
    }

    final IntrusiveNode nextBackward(boolean param0) {
        IntrusiveNode var2 = this.field_a;
        if (this.field_c.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        if (!param0) {
          this.field_a = var2.field_f;
          return var2;
        }
        field_b = (String) null;
        this.field_a = var2.field_f;
        return var2;
    }

    final IntrusiveNode beginBackward(int param0) {
        if (param0 != 0) {
          return (IntrusiveNode) null;
        }
        IntrusiveNode var2 = this.field_c.sentinel.field_f;
        if (var2 == this.field_c.sentinel) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.field_f;
        return var2;
    }

    final IntrusiveNode beginBackwardAt(int param0, IntrusiveNode param1) {
        IntrusiveNode var3 = null;
        RuntimeException var3_ref = null;
        Object stackIn_7_0 = null;
        IntrusiveNode stackIn_9_0 = null;
        RuntimeException stackIn_12_0 = null;
        StringBuilder stackIn_12_1 = null;
        String stackIn_13_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            this.field_a = (IntrusiveNode) null;
          }
          if (param1 == null) {
            var3 = this.field_c.sentinel.field_f;
          } else {
            var3 = param1;
          }
          if (this.field_c.sentinel != var3) {
            this.field_a = var3.field_f;
            stackIn_9_0 = var3;
            return stackIn_9_0;
          }
          this.field_a = null;
          stackIn_7_0 = null;
          return (IntrusiveNode) (stackIn_7_0);
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_12_0 = var3_ref;
          stackIn_12_1 = new StringBuilder().append("fl.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_13_2 = "null";
          } else {
            stackIn_13_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_12_0), ((StringBuilder) (Object) stackIn_12_1).append(stackIn_13_2).append(')').toString());
        }
    }

    final IntrusiveNode nextForward(int param0) {
        IntrusiveNode var2 = this.field_a;
        if (var2 == this.field_c.sentinel) {
          this.field_a = null;
          return null;
        }
        if (param0 == 0) {
          this.field_a = var2.field_g;
          return var2;
        }
        field_d = (String) null;
        this.field_a = var2.field_g;
        return var2;
    }

    IntrusiveDequeCursor(IntrusiveDeque param0) {
        try {
          this.field_c = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "fl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final IntrusiveNode beginForward(int param0) {
        IntrusiveNode var2 = this.field_c.sentinel.field_g;
        if (this.field_c.sentinel == var2) {
          this.field_a = null;
          return null;
        }
        if (param0 == 1) {
          this.field_a = var2.field_g;
          return var2;
        }
        return (IntrusiveNode) null;
    }

    static {
        field_d = "Error connecting to server. Please try using a different server.";
    }
}
