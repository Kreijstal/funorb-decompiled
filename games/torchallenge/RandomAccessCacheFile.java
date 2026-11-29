/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class RandomAccessCacheFile {
    private RandomAccessFile field_b;
    static int[] field_h;
    static int field_g;
    static int field_c;
    private long field_d;
    static int field_e;
    private long field_f;
    static String field_a;

    final static void showBlankLoginForm(byte param0) {
        if (param0 != 116) {
          RandomAccessCacheFile.sleepIgnoringInterrupts(80, -112L);
        }
        String var2 = (String) null;
        DropTargetWidgetContainer.replaceLoginPanel((String) null, -54, "");
    }

    final long length(boolean param0) throws IOException {
        if (!param0) {
          return 65L;
        }
        return this.field_b.length();
    }

    final int read(int param0, int param1, boolean param2, byte[] param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        int stackIn_2_0 = 0;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_b.read(param3, param0, param1);
          if (param2) {
            stackIn_2_0 = 117;
            return stackIn_2_0;
          }
          if (var5_int > 0) {
            this.field_d = this.field_d + (long)var5_int;
          }
          stackIn_6_0 = var5_int;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("nd.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final void seek(long param0, boolean param1) throws IOException {
        if (param1) {
          field_e = -116;
        }
        this.field_b.seek(param0);
        this.field_d = param0;
    }

    final static void sleepIgnoringInterrupts(int param0, long param1) {
        try {
          Throwable decompiledCaughtException = null;
          InterruptedException var3 = null;
          if (param0 < 113) {
            return;
          }
          try {
            Thread.sleep(param1);
          } catch (java.lang.InterruptedException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (InterruptedException) (Object) decompiledCaughtException;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void close(byte param0) throws IOException {
        if (this.field_b != null) {
          this.field_b.close();
          this.field_b = null;
        }
        if (param0 != 47) {
          RandomAccessCacheFile.clearStaticReferences(-44);
        }
    }

    protected final void finalize() throws Throwable {
        if (this.field_b != null) {
          System.out.println("");
          this.close((byte) 47);
        }
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 0) {
          field_a = (String) null;
        }
        field_a = null;
        field_h = null;
    }

    RandomAccessCacheFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param0.length() > param2) {
            param0.delete();
          }
          this.field_b = new RandomAccessFile(param0, param1);
          this.field_f = param2;
          this.field_d = 0L;
          var5_int = this.field_b.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_b.seek(0L);
            this.field_b.write(var5_int);
          }
          this.field_b.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "nd.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    final static void submitDisplayName(boolean param0, String param1) {
        try {
          TowerLevelSession.setPendingDisplayName(param1, 10);
          if (!param0) {
            field_a = (String) null;
          }
          ReflectionCheckRequest.showLoginProgressDialog((byte) -116, FrameTimingAndBossAssets.field_c, false);
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "nd.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void write(byte[] param0, int param1, int param2, byte param3) throws IOException {
        if (this.field_f < (long)param2 + this.field_d) {
          this.field_b.seek(this.field_f);
          this.field_b.write(1);
          throw new EOFException();
        }
        if (param3 != -59) {
          return;
        }
        try {
          this.field_b.write(param0, param1, param2);
          this.field_d = this.field_d + (long)param2;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "nd.H(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void drawPulsingProjectileGlow(int param0, int param1, int param2) {
        int var8 = 0;
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var9 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var5Lifetime1;
        int var5Lifetime2;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          var3_int = 32 + param1;
          var4 = 32 + param2;
          if (null == LevelEntity.field_A) {
            LevelEntity.field_A = new int[256];
            for (var5 = 0; var5 < 256; var5++) {
              LevelEntity.field_A[var5] = var5 * 65793;
            }
          }
          var5Lifetime1 = 0;
          var5Lifetime2 = 28 + (32 - CheckboxWidget.field_S) / 8;
          SoftwareRasterizer.addRadialGlow(32 + var3_int << 4, 32 + var4 << 4, var5Lifetime2 << 4, 255, LevelEntity.field_A);
          if (param0 != -996593372) {
            return;
          }
          for (var8 = 0; var8 < 10; var8++) {
            var6 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 2 * var5Lifetime2);
            var7 = SoundEffectPlayback.nextGameRandomInt((byte) 57, 2 * var5Lifetime2);
            SoftwareRasterizer.addRadialGlow(var6 + (-var5Lifetime2 + var3_int + 32) << 4, var7 - var5Lifetime2 + (32 + var4) << 4, 64, 128, LevelEntity.field_A);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "nd.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static TriangleMesh decodeLogoMesh(IsaacPacketBuffer param0, byte param1) {
        int var7 = 0;
        TriangleMesh stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        TriangleMesh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = TorChallenge.field_F ? 1 : 0;
        try {
          var2_int = param0.readBits(8, -97);
          if (0 < var2_int) {
            throw new IllegalStateException("" + var2_int);
          }
          if (param1 != -25) {
            RandomAccessCacheFile.sleepIgnoringInterrupts(-79, 91L);
          }
          var3 = SocketArchiveNetworkClient.readBooleanBit(param0, (byte) 117) ? 1 : 0;
          var4 = SocketArchiveNetworkClient.readBooleanBit(param0, (byte) 116) ? 1 : 0;
          var5 = new TriangleMesh();
          var5.field_d = (short)param0.readBits(16, param1 + 144);
          var5.field_g = DebouncedFieldValidator.readPackedShortArray(param0, -119, var5.field_g, 16);
          var5.field_t = DebouncedFieldValidator.readPackedShortArray(param0, -103, var5.field_t, 16);
          var5.field_q = DebouncedFieldValidator.readPackedShortArray(param0, -101, var5.field_q, 16);
          var5.field_x = (short)param0.readBits(16, -39);
          var5.field_i = DebouncedFieldValidator.readPackedShortArray(param0, -95, var5.field_i, 16);
          var5.field_w = DebouncedFieldValidator.readPackedShortArray(param0, param1 ^ 127, var5.field_w, 16);
          var5.field_F = DebouncedFieldValidator.readPackedShortArray(param0, -126, var5.field_F, 16);
          if (var3 != 0) {
            var5.field_c = (short)param0.readBits(16, 117);
            var5.field_L = DebouncedFieldValidator.readPackedShortArray(param0, -118, var5.field_L, 16);
            var5.field_r = DebouncedFieldValidator.readPackedShortArray(param0, -122, var5.field_r, 16);
            var5.field_D = DebouncedFieldValidator.readPackedShortArray(param0, -121, var5.field_D, 16);
            var5.field_f = DebouncedFieldValidator.readPackedShortArray(param0, -97, var5.field_f, 16);
            var5.field_k = DebouncedFieldValidator.readPackedShortArray(param0, -100, var5.field_k, 16);
            var5.field_G = DebouncedFieldValidator.readPackedShortArray(param0, -104, var5.field_G, 16);
          }
          if (var4 != 0) {
            param0.readBits(16, -26);
            var5.field_I = DebouncedFieldValidator.readPackedShortArray(param0, -102, var5.field_I, 16);
            var5.field_H = DebouncedFieldValidator.readPackedShortArray(param0, param1 ^ 105, var5.field_H, 16);
            var5.field_m = DebouncedFieldValidator.readPackedShortArray(param0, -111, var5.field_m, 16);
            var5.field_n = DebouncedFieldValidator.readPackedShortArray(param0, -123, var5.field_n, 16);
            var5.field_j = DebouncedFieldValidator.readPackedShortArray(param0, -95, var5.field_j, 16);
          }
          if (SocketArchiveNetworkClient.readBooleanBit(param0, (byte) 121)) {
            var5.field_M = DebouncedFieldValidator.readPackedShortArray(param0, -92, var5.field_M, 16);
          }
          if (SocketArchiveNetworkClient.readBooleanBit(param0, (byte) 107)) {
            var5.field_z = AchievementAndSavedProgressSupport.readPackedByteArray(param1 + 24, var5.field_z, 16, param0);
            var6 = 0;
            for (var7 = 0; var7 < var5.field_z.length; var7++) {
              if ((var5.field_z[var7] & 255) > var6) {
                var6 = 255 & var5.field_z[var7];
              }
            }
            if (0 == var6) {
              var5.field_z = null;
            } else {
              var5.field_s = (byte)(1 + var6);
            }
          }
          stackIn_24_0 = var5;
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_27_0 = var2;
          stackIn_27_1 = new StringBuilder().append("nd.D(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_e = 0;
        field_h = new int[]{32, 2048, 131072, 8388608, 536870912, 8};
        field_a = "Create a free Account";
    }
}
