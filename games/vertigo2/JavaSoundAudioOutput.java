/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class JavaSoundAudioOutput extends AudioOutput {
    private boolean field_x;
    private byte[] field_y;
    private javax.sound.sampled.AudioFormat field_v;
    private int field_w;
    private javax.sound.sampled.SourceDataLine field_z;
    private static String field_A;

    final int getQueuedFrames() {
        return this.field_w - (this.field_z.available() >> (field_h ? 2 : 1));
    }

    final void closeDevice() {
        if (this.field_z != null) {
          this.field_z.close();
          this.field_z = null;
        }
    }

    final void writeMixBlock() {
        int var2 = 0;
        int var3 = 0;
        int var1 = 256;
        if (field_h) {
          var1 = var1 << 1;
        }
        for (var2 = 0; var2 < var1; var2++) {
          var3 = this.field_i[var2];
          if ((var3 + 8388608 & -16777216) != 0) {
            var3 = 8388607 ^ var3 >> 31;
          }
          this.field_y[var2 * 2] = (byte)(var3 >> 8);
          this.field_y[var2 * 2 + 1] = (byte)(var3 >> 16);
        }
        this.field_z.write(this.field_y, 0, var1 << 1);
    }

    JavaSoundAudioOutput() {
        this.field_x = false;
    }

    final void flushDevice() throws javax.sound.sampled.LineUnavailableException {
        javax.sound.sampled.DataLine.Info var1 = null;
        this.field_z.flush();
        if (this.field_x) {
          this.field_z.close();
          this.field_z = null;
          var1 = new javax.sound.sampled.DataLine.Info(javax.sound.sampled.SourceDataLine.class, this.field_v, this.field_w << (field_h ? 2 : 1));
          this.field_z = (javax.sound.sampled.SourceDataLine) ((Object) javax.sound.sampled.AudioSystem.getLine((javax.sound.sampled.Line.Info) ((Object) var1)));
          this.field_z.open();
          this.field_z.start();
        }
    }

    final void openDevice(int param0) throws javax.sound.sampled.LineUnavailableException {
        javax.sound.sampled.DataLine.Info var2 = null;
        try {
          var2 = new javax.sound.sampled.DataLine.Info(javax.sound.sampled.SourceDataLine.class, this.field_v, param0 << (field_h ? 2 : 1));
          this.field_z = (javax.sound.sampled.SourceDataLine) ((Object) javax.sound.sampled.AudioSystem.getLine((javax.sound.sampled.Line.Info) ((Object) var2)));
          this.field_z.open();
          this.field_z.start();
          this.field_w = param0;
        } catch (javax.sound.sampled.LineUnavailableException lineUnavailableException) {
          if (FixedPointTrigAndRasterSupport.countSetBits(param0, (byte) -64) != 1) {
            this.openDevice(AccountPacketAndNumericSupport.roundUpPowerOfTwo(param0, 118));
            return;
          }
          this.field_z = null;
          throw lineUnavailableException;
        }
    }

    final void initializeDevice(java.awt.Component param0) {
        int var4 = 0;
        javax.sound.sampled.Mixer.Info[] var2;
        javax.sound.sampled.Mixer.Info[] var3;
        javax.sound.sampled.Mixer.Info var5;
        Object stackIn_16_0;
        javax.sound.sampled.AudioFormat stackIn_16_1;
        javax.sound.sampled.AudioFormat stackIn_16_2;
        float stackIn_16_3;
        int stackIn_16_4;
        javax.sound.sampled.AudioFormat stackIn_17_1 = null;
        javax.sound.sampled.AudioFormat stackIn_17_2 = null;
        int stackIn_17_5 = 0;
        int stackIn_19_1 = 0;
        int stackIn_20_2 = 0;
        String var6;
        var2 = javax.sound.sampled.AudioSystem.getMixerInfo();
        if (var2 != null) {
          var3 = var2;
          for (var4 = 0; var4 < var3.length; var4++) {
            var5 = var3[var4];
            if (var5 != null) {
              var6 = var5.getName();
              if (var6 != null &&
                var6.toLowerCase().indexOf(field_A) >= 0) {
                this.field_x = true;
              }
            }
          }
        }
        stackIn_16_0 = this;
        stackIn_16_1 = null;
        stackIn_16_2 = null;
        stackIn_16_3 = (float)field_u;
        stackIn_16_4 = 16;
        if (!field_h) {
          stackIn_17_1 = null;
          stackIn_17_2 = null;
          stackIn_17_5 = 1;
        } else {
          stackIn_17_1 = null;
          stackIn_17_2 = null;
          stackIn_17_5 = 2;
        }
        this.field_v = new javax.sound.sampled.AudioFormat(stackIn_16_3, stackIn_16_4, stackIn_17_5, true, false);
        stackIn_19_1 = 256;
        if (!field_h) {
          stackIn_20_2 = 1;
        } else {
          stackIn_20_2 = 2;
        }
        this.field_y = new byte[stackIn_19_1 << stackIn_20_2];
    }

    static {
        field_A = "soundmax";
    }
}
