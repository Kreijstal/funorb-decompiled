/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class HardwareQuadBuffers {
    private HardwareVertexBuffer field_d;
    static byte[][][] field_c;
    private HardwareVertexBuffer field_a;
    static String field_b;
    private HardwareIndexBuffer field_e;

    final void allocateDynamicQuadVertices(HardwareRenderer param0, int param1) {
        try {
          this.field_d.allocateVertexBuffer(24, -116, 786336);
          if (param1 != 0) {
            this.field_e = (HardwareIndexBuffer) null;
          }
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "lm.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static String replaceCharacter(char param0, int param1, String param2, String param3) {
        String stackIn_14_2 = null;
        String stackIn_17_2 = null;
        int var12 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var5 = -14 / ((param1 + 78) / 42);
          int var4_int = param2.length();
          int var6 = param3.length();
          int var7 = var4_int;
          int var8 = var6 - 1;
          if (var8 != 0) {
            int var9_int = 0;
            while (true) {
              var9_int = param2.indexOf((int) param0, var9_int);
              if (0 > var9_int) {
                break;
              }
              var9_int++;
              var7 = var7 + var8;
            }
          }
          StringBuilder var9 = new StringBuilder(var7);
          int var10 = 0;
          while (true) {
            int var11 = param2.indexOf((int) param0, var10);
            if (var11 < 0) {
              StringBuilder discarded$3 = var9.append(param2.substring(var10));
              String stackIn_10_0 = var9.toString();
              return stackIn_10_0;
            }
            StringBuilder discarded$4 = var9.append(param2.substring(var10, var11));
            var10 = var11 + 1;
            StringBuilder discarded$5 = var9.append(param3);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var4 = decompiledCaughtException;
          RuntimeException stackIn_13_0 = var4;
          StringBuilder stackIn_13_1 = new StringBuilder().append("lm.E(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          StringBuilder stackIn_16_1 = ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',');
          if (param3 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(')').toString());
        }
    }

    final static void switchMidiScoreAtFullVolume(int param0, MusicTrack param1, boolean param2, byte param3) {
        try {
          int var4_int = 65 / ((56 - param3) / 36);
          DualLinkNode.field_e.switchTrack((byte) -62, param0, !param2 ? true : false, 256, param1, 1000000);
        } catch (RuntimeException runtimeException) {
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) runtimeException), "lm.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -8192) {
          HardwareQuadBuffers.clearStaticReferences(63);
          field_b = null;
          field_c = (byte[][][]) null;
          return;
        }
        field_b = null;
        field_c = (byte[][][]) null;
    }

    final void releaseDynamicQuadVertices(int param0) {
        this.field_d.releaseBuffer(4665);
        if (param0 < 120) {
          MusicTrack var3 = (MusicTrack) null;
          HardwareQuadBuffers.switchMidiScoreAtFullVolume(-96, (MusicTrack) null, true, (byte) 114);
        }
    }

    HardwareQuadBuffers(HardwareRenderer param0) {
        int var4_int = 0;
        int var5 = 0;
        String stackIn_24_2 = null;
        int var5Lifetime1;
        try {
          param0.createVertexLayout(new PackedVertexAttributeLayout[]{new PackedVertexAttributeLayout(new VertexAttributeFormat[]{VertexAttributeFormat.field_b, VertexAttributeFormat.field_c, VertexAttributeFormat.field_j}), new PackedVertexAttributeLayout(VertexAttributeFormat.field_m)}, -127);
          this.field_d = param0.createVertexBuffer(true, (byte) 101);
          this.field_a = param0.createVertexBuffer(false, (byte) 81);
          this.field_a.allocateVertexBuffer(12, -126, 393168);
          this.field_e = param0.createIndexBuffer(false, 8762);
          this.field_e.ensureBufferCapacity(-12880, 49146);
          jaclib.memory.Buffer var7 = this.field_e.lockIndexBuffer(true, 32570);
          if (var7 != null) {
            jaclib.memory.Stream var8 = param0.getBufferWriteStream(86, var7);
            if (!jaclib.memory.Stream.isNativeBigEndian()) {
              for (var4_int = 0; var4_int < 8191; var4_int++) {
                var5 = 4 * var4_int;
                var8.writeShortLittleEndian(var5);
                var8.writeShortLittleEndian(1 + var5);
                var8.writeShortLittleEndian(var5 + 2);
                var8.writeShortLittleEndian(var5 + 2);
                var8.writeShortLittleEndian(var5 + 3);
                var8.writeShortLittleEndian(var5);
              }
            } else {
              for (var4_int = 0; 8191 > var4_int; var4_int++) {
                var5 = 4 * var4_int;
                var8.writeShortBigEndian(var5);
                var8.writeShortBigEndian(1 + var5);
                var8.writeShortBigEndian(2 + var5);
                var8.writeShortBigEndian(2 + var5);
                var8.writeShortBigEndian(var5 + 3);
                var8.writeShortBigEndian(var5);
              }
            }
            var8.flush();
            this.field_e.unlockIndexBuffer((byte) 33);
          }
          jaclib.memory.Buffer var9 = this.field_a.lockVertexBuffer(true, (byte) -87);
          if (var9 == null) {
            return;
          }
          jaclib.memory.Stream var4 = param0.getBufferWriteStream(-115, var9);
          if (jaclib.memory.Stream.isNativeBigEndian()) {
            for (var5Lifetime1 = 0; 8191 > var5Lifetime1; var5Lifetime1++) {
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(-1.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(-1.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(-1.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(0.0f);
              var4.writeFloatBigEndian(-1.0f);
              var4.writeFloatBigEndian(0.0f);
            }
          } else {
            for (var5Lifetime1 = 0; var5Lifetime1 < 8191; var5Lifetime1++) {
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(-1.0f);
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(-1.0f);
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(-1.0f);
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(0.0f);
              var4.writeFloatLittleEndian(-1.0f);
              var4.writeFloatLittleEndian(0.0f);
            }
          }
          var4.flush();
          this.field_a.unlockVertexBuffer((byte) -60);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_23_0 = var2;
          StringBuilder stackIn_23_1 = new StringBuilder().append("lm.<init>(");
          if (param0 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    static {
        field_b = "Loading graphics";
    }
}
