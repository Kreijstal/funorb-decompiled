/*
 * Decompiled by CFR-JS 0.4.0.
 */
class RidgedNoiseVolume extends FixedPointNoiseVolumeGenerator {
    static RenderSprite coinSprite;
    private int field_o;
    private int field_r;
    private int field_t;
    static Object field_l;
    private int field_n;
    static int[] field_j;
    private byte[] field_s;
    private int field_p;
    private int field_u;
    private int field_m;
    private int field_q;

    public static void clearStaticReferences(byte param0) {
        if (param0 > -18) {
          return;
        }
        field_l = null;
        field_j = null;
        coinSprite = null;
    }

    final void finishNoiseVoxel(int param0) {
        this.field_p = this.field_r;
        this.field_t = this.field_t >> 4;
        if (this.field_t < 0) {
          this.field_t = 0;
          int fieldTemp$0 = this.field_u;
          this.field_u = this.field_u + 1;
          this.writeRidgedNoiseSample(fieldTemp$0, param0 - 1, (byte)this.field_t);
          this.field_t = param0;
          return;
        }
        if (this.field_t > 255) {
          this.field_t = 255;
          int fieldTemp$1 = this.field_u;
          this.field_u = this.field_u + 1;
          this.writeRidgedNoiseSample(fieldTemp$1, param0 - 1, (byte)this.field_t);
          this.field_t = param0;
          return;
        }
        int fieldTemp$2 = this.field_u;
        this.field_u = this.field_u + 1;
        this.writeRidgedNoiseSample(fieldTemp$2, param0 - 1, (byte)this.field_t);
        this.field_t = param0;
    }

    void writeRidgedNoiseSample(int param0, int param1, byte param2) {
        this.field_s[param0] = (byte)param2;
        if (param1 != -1) {
          this.field_o = 29;
        }
    }

    final void resetVolumeOutput(int param0) {
        this.field_u = 0;
        if (param0 != -30042) {
          return;
        }
        this.field_t = 0;
    }

    final void accumulateNoiseOctave(int param0, int param1, byte param2) {
        int stackIn_6_1 = 0;
        int stackIn_13_1 = 0;
        int stackIn_20_1 = 0;
        int stackIn_27_1 = 0;
        int var5 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (param0 == 0) {
          if (param1 >= 0) {
            stackIn_27_1 = param1;
          } else {
            stackIn_27_1 = -param1;
          }
          this.field_n = -stackIn_27_1 + this.field_m;
          this.field_q = 4096;
          this.field_n = this.field_n * this.field_n >> 12;
          this.field_t = this.field_n;
        } else {
          this.field_q = this.field_n * this.field_o >> 12;
          if (this.field_q < 0) {
            this.field_q = 0;
            if (param1 >= 0) {
              stackIn_20_1 = param1;
            } else {
              stackIn_20_1 = -param1;
            }
            this.field_n = -stackIn_20_1 + this.field_m;
          } else if (this.field_q <= 4096) {
            if (param1 >= 0) {
              stackIn_6_1 = param1;
            } else {
              stackIn_6_1 = -param1;
            }
            this.field_n = -stackIn_6_1 + this.field_m;
          } else {
            this.field_q = 4096;
            if (param1 >= 0) {
              stackIn_13_1 = param1;
            } else {
              stackIn_13_1 = -param1;
            }
            this.field_n = -stackIn_13_1 + this.field_m;
          }
          this.field_n = this.field_n * this.field_n >> 12;
          this.field_n = this.field_q * this.field_n >> 12;
          this.field_t = this.field_t + (this.field_p * this.field_n >> 12);
          this.field_p = this.field_p * this.field_r >> 12;
        }
        if (param2 >= 107) {
          return;
        }
        RidgedNoiseVolume.clearStaticReferences((byte) -61);
    }

    final static void applyPackedChatFilters(int param0, int param1) {
        TickScaleInputWidget.field_z = param0 >> 4 & 3;
        if (TickScaleInputWidget.field_z > param1) {
          TickScaleInputWidget.field_z = 2;
        }
        OpenGlVolumeTextureData.field_d = (15 & param0) >> 2;
        if (OpenGlVolumeTextureData.field_d > 2) {
          OpenGlVolumeTextureData.field_d = 2;
        }
        AccountDialogInputState.field_a = param0 & 3;
        if (AccountDialogInputState.field_a > 2) {
          AccountDialogInputState.field_a = 2;
        }
    }

    RidgedNoiseVolume(int param0, int param1, int param2, int param3, int param4, float param5, float param6, float param7) {
        super(param0, param1, param2, param3, param4);
        this.field_m = (int)(param6 * 4096.0f);
        this.field_o = (int)(param7 * 4096.0f);
        int dupTemp$0 = (int)(4096.0 * Math.pow(0.5, (double)(-param5)));
        this.field_r = dupTemp$0;
        this.field_p = dupTemp$0;
    }

    static {
    }
}
