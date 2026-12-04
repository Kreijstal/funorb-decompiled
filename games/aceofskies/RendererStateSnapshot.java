/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RendererStateSnapshot {
    private int[] field_c;
    private int field_g;
    private int field_f;
    private int[] field_d;
    static boolean field_b;
    private long field_e;
    static SystemTaskService field_a;

    final void restoreRendererState(boolean param0, RendererContextState param1) {
        GraphicsRenderer var4 = param1.field_c;
        GraphicsRenderer var3 = var4;
        var4.setClip(this.field_c[0], this.field_c[1], this.field_c[2], this.field_c[3]);
        var4.setProjectionParameters(this.field_d[0], this.field_d[1], this.field_d[2], this.field_d[3]);
        var3.setDepthRange(this.field_f, this.field_g);
        if (!param0) {
          return;
        }
        try {
          param1.field_a = this.field_e;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "mj.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void captureRendererState(RendererContextState param0, boolean param1) {
        GraphicsRenderer var3 = param0.field_c;
        var3.getClip(this.field_c);
        this.field_d = var3.getProjectionParameters();
        if (param1) {
          return;
        }
        try {
          this.field_f = var3.getNearClipDistance();
          this.field_g = var3.getFarClipDistance();
          this.field_e = param0.field_a;
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "mj.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static int pollAccountCreation(String param0, int param1, int param2, String param3, boolean param4, String param5, int param6) {
        String stackIn_8_2 = null;
        String stackIn_11_2 = null;
        String stackIn_14_2 = null;
        try {
          LoginIdentifierInput var7 = new LoginIdentifierInput(param0);
          if (param1 != 3) {
            int stackIn_2_0 = 39;
            return stackIn_2_0;
          }
          LoginIdentifierInput var8 = new LoginIdentifierInput(param3);
          int stackIn_4_0 = HardwareAnimatedVolumeEffect.pollAccountRequest(var8, param2, param5, param4, param1 ^ -120, param6, var7);
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var7_ref = decompiledCaughtException;
          RuntimeException stackIn_7_0 = var7_ref;
          StringBuilder stackIn_7_1 = new StringBuilder().append("mj.C(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          StringBuilder stackIn_10_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          StringBuilder stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param6).append(')').toString());
        }
    }

    RendererStateSnapshot() {
        this.field_c = new int[4];
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 == 3) {
          return;
        }
        RendererStateSnapshot.clearStaticReferences(26);
    }

    final static void resendQueuedRankingQueries(byte param0, int param1) {
        int var3 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          FullscreenUnavailableAndAccountState var5 = (FullscreenUnavailableAndAccountState) (IntrusiveDequeCursor.field_b.first(268435455));
          if (param0 != 84) {
            String var4 = (String) null;
            RendererStateSnapshot.pollAccountCreation((String) null, 4, -49, (String) null, false, (String) null, 101);
          }
          while (var5 != null) {
            FlightGameAndAccountPacketState.writeRankingQuery(param1, (byte) -92, var5);
            var5 = (FullscreenUnavailableAndAccountState) (IntrusiveDequeCursor.field_b.next((byte) 103));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var2), "mj.A(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_b = false;
    }
}
