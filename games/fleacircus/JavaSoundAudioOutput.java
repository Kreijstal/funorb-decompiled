/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class JavaSoundAudioOutput extends AudioOutput {
    private byte[] field_w;
    private javax.sound.sampled.AudioFormat field_y;
    private int field_z;
    private boolean field_x;
    private javax.sound.sampled.SourceDataLine field_v;
    private static String field_A;

    final void closeDevice() {
        if (this.field_v != null) {
          this.field_v.close();
          this.field_v = null;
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
          this.field_w[var2 * 2] = (byte)(var3 >> 8);
          this.field_w[var2 * 2 + 1] = (byte)(var3 >> 16);
        }
        this.field_v.write(this.field_w, 0, var1 << 1);
    }

    final int getQueuedFrames() {
        return this.field_z - (this.field_v.available() >> (field_h ? 2 : 1));
    }

    JavaSoundAudioOutput() {
        this.field_x = false;
    }

    final void initializeDevice(java.awt.Component param0) {
        int var4 = 0;
        javax.sound.sampled.Mixer.Info[] var2;
        javax.sound.sampled.Mixer.Info[] var3;
        javax.sound.sampled.Mixer.Info var5;
        Object stackIn_17_0;
        javax.sound.sampled.AudioFormat stackIn_17_1;
        javax.sound.sampled.AudioFormat stackIn_17_2;
        float stackIn_17_3;
        int stackIn_17_4;
        javax.sound.sampled.AudioFormat stackIn_18_1 = null;
        javax.sound.sampled.AudioFormat stackIn_18_2 = null;
        int stackIn_18_5 = 0;
        int stackIn_20_1 = 0;
        int stackIn_21_2 = 0;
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
        stackIn_17_0 = this;
        stackIn_17_1 = null;
        stackIn_17_2 = null;
        stackIn_17_3 = (float)field_a;
        stackIn_17_4 = 16;
        if (!field_h) {
          stackIn_18_1 = null;
          stackIn_18_2 = null;
          stackIn_18_5 = 1;
        } else {
          stackIn_18_1 = null;
          stackIn_18_2 = null;
          stackIn_18_5 = 2;
        }
        this.field_y = new javax.sound.sampled.AudioFormat(stackIn_17_3, stackIn_17_4, stackIn_18_5, true, false);
        stackIn_20_1 = 256;
        if (!field_h) {
          stackIn_21_2 = 1;
        } else {
          stackIn_21_2 = 2;
        }
        this.field_w = new byte[stackIn_20_1 << stackIn_21_2];
    }

    final void openDevice(int param0) throws javax.sound.sampled.LineUnavailableException {
        javax.sound.sampled.DataLine.Info var2 = null;
        try {
          var2 = new javax.sound.sampled.DataLine.Info(javax.sound.sampled.SourceDataLine.class, this.field_y, param0 << (field_h ? 2 : 1));
          this.field_v = (javax.sound.sampled.SourceDataLine) ((Object) javax.sound.sampled.AudioSystem.getLine((javax.sound.sampled.Line.Info) ((Object) var2)));
          this.field_v.open();
          this.field_v.start();
          this.field_z = param0;
        } catch (javax.sound.sampled.LineUnavailableException lineUnavailableException) {
          if (ContextualRuntimeException.countSetBits(param0, -122) != 1) {
            this.openDevice(SecondaryNodeQueue.roundUpPowerOfTwo(true, param0));
            return;
          }
          this.field_v = null;
          throw lineUnavailableException;
        }
    }

    final void flushDevice() throws javax.sound.sampled.LineUnavailableException {
        javax.sound.sampled.DataLine.Info var1 = null;
        this.field_v.flush();
        if (this.field_x) {
          this.field_v.close();
          this.field_v = null;
          var1 = new javax.sound.sampled.DataLine.Info(javax.sound.sampled.SourceDataLine.class, this.field_y, this.field_z << (field_h ? 2 : 1));
          this.field_v = (javax.sound.sampled.SourceDataLine) ((Object) javax.sound.sampled.AudioSystem.getLine((javax.sound.sampled.Line.Info) ((Object) var1)));
          this.field_v.open();
          this.field_v.start();
        }
    }

    static {
        field_A = "soundmax";
    }
}
