/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpaqueRidgedNoiseVolume extends RidgedNoiseVolume {
    private byte[] field_w;
    static long field_v;

    final static byte[] loadNamedInterfaceTextBytes(int param0, String param1) {
        String stackIn_7_2 = null;
        try {
          if (param0 != 4688) {
            String var3 = (String) null;
            OpaqueRidgedNoiseVolume.loadNamedInterfaceTextBytes(-91, (String) null);
          }
          byte[] stackIn_3_0 = ClientTimingAndSocketCleanupState.field_f.getFileByName("", (byte) -71, param1);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("lr.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    OpaqueRidgedNoiseVolume() {
        super(8, 5, 8, 8, 2, 0.10000000149011612f, 0.550000011920929f, 3.0f);
    }

    final void writeRidgedNoiseSample(int param0, int param1, byte param2) {
        int var4 = 2 * param0;
        int incrementValue$0 = var4;
        var4++;
        this.field_w[incrementValue$0] = (byte)-1;
        int var5 = 255 & param2;
        this.field_w[var4] = (byte)(var5 * 3 >> 5);
        if (param1 == -1) {
          return;
        }
        field_v = 21L;
    }

    final byte[] buildOpaqueRidgedVolume(int param0, int param1, byte param2, int param3) {
        this.field_w = new byte[2 * param3 * param0 * param1];
        if (param2 == -120) {
          this.generateNoiseVolume(true, param3, param0, param1);
          return this.field_w;
        }
        return (byte[]) null;
    }

    static {
    }
}
