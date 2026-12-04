/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareTurbulenceVolume extends TurbulenceNoiseVolume {
    static String field_r;
    static int field_s;
    private byte[] field_q;

    final void writeTurbulenceSample(int param0, int param1, byte param2) {
        param2 = (byte)(127 + (127 & param2 >> 1));
        if (param0 == 255) {
          int var4 = param1 * 2;
          int incrementValue$0 = var4;
          var4++;
          this.field_q[incrementValue$0] = (byte)param2;
          this.field_q[var4] = (byte)param2;
          return;
        }
        field_r = (String) null;
        int var4Lifetime1 = param1 * 2;
        int incrementValue$1 = var4Lifetime1;
        var4Lifetime1++;
        this.field_q[incrementValue$1] = (byte)param2;
        this.field_q[var4Lifetime1] = (byte)param2;
    }

    HardwareTurbulenceVolume() {
        super(12, 5, 16, 2, 2, 0.44999998807907104f);
    }

    public static void clearStaticReferences(byte param0) {
        field_r = null;
        if (param0 != -27) {
          HardwareTurbulenceVolume.clearStaticReferences((byte) 54);
        }
    }

    final byte[] buildPackedTurbulenceVolume(int param0, int param1, int param2, byte param3) {
        this.field_q = new byte[param0 * (param2 * param1) * 2];
        this.generateNoiseVolume(true, param1, param0, param2);
        int var5 = 29 / ((60 - param3) / 42);
        return this.field_q;
    }

    static {
        field_r = "Email (Login):";
    }
}
