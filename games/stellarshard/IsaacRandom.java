/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class IsaacRandom {
    private int field_f;
    static Sprite field_e;
    static int field_a;
    static LevelScreen field_j;
    private int field_c;
    private int field_b;
    private int field_i;
    private int[] field_h;
    static ModalDialogHost field_d;
    private int[] field_g;

    final static void configureAndDrawSessionMenuFrame(int param0, int param1, int param2, Sprite[] param3) {
        try {
          HighscoreResponseHandler.field_a = new NineSliceFrame(param3);
          DirectByteStorage.field_h = param2;
          if (param1 != 256) {
            IsaacRandom.createCachedResourceArchive(67, 84, 117, false, true, true);
          }
          PacketBuffer.field_q = param0;
          ResourceDataSupport.drawSessionMenuFrameAndOptions(0);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "na.A(" + param0 + ',' + param1 + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    private final void generateResults(int param0) {
        int dupTemp$1 = 0;
        int dupTemp$2 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        var5 = stellarshard.field_B;
        int fieldTemp$0 = this.field_c + 1;
        this.field_c = this.field_c + 1;
        this.field_i = this.field_i + fieldTemp$0;
        var2 = 0;
        if (param0 < 113) {
          this.generateResults(20);
        }
        while (var2 < 256) {
          var3 = this.field_g[var2];
          if (0 != (2 & var2)) {
            if ((var2 & 1) == 0) {
              this.field_f = this.field_f ^ this.field_f << 2;
            } else {
              this.field_f = this.field_f ^ this.field_f >>> 16;
            }
          } else {
            if (0 == (1 & var2)) {
              this.field_f = this.field_f ^ this.field_f << 13;
            } else {
              this.field_f = this.field_f ^ this.field_f >>> 6;
            }
          }
          this.field_f = this.field_f + this.field_g[128 + var2 & 255];
          dupTemp$1 = this.field_f + this.field_g[DirectByteStorage.bitwiseAnd(var3 >> 2, 255)] + this.field_i;
          var4 = dupTemp$1;
          this.field_g[var2] = dupTemp$1;
          dupTemp$2 = var3 + this.field_g[DirectByteStorage.bitwiseAnd(1020, var4 >> 8) >> 2];
          this.field_i = dupTemp$2;
          this.field_h[var2] = dupTemp$2;
          var2++;
        }
    }

    private final void initializeState(int param0) {
        int var2 = 0;
        int var11 = stellarshard.field_B;
        int var4 = -1640531527;
        int var10 = -1640531527;
        int var3 = -1640531527;
        int var5 = -1640531527;
        int var9 = -1640531527;
        int var8 = -1640531527;
        int var2Lifetime1;
        int var2Lifetime2;
        if (param0 != 1301311304) {
          field_a = -6;
        }
        int var6 = -1640531527;
        int var7 = -1640531527;
        for (var2 = 0; var2 < 4; var2++) {
          var3 = var3 ^ var4 << 11;
          var6 = var6 + var3;
          var4 = var4 + var5;
          var4 = var4 ^ var5 >>> 2;
          var7 = var7 + var4;
          var5 = var5 + var6;
          var5 = var5 ^ var6 << 8;
          var6 = var6 + var7;
          var8 = var8 + var5;
          var6 = var6 ^ var7 >>> 16;
          var7 = var7 + var8;
          var9 = var9 + var6;
          var7 = var7 ^ var8 << 10;
          var10 = var10 + var7;
          var8 = var8 + var9;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var10 = var10 + var3;
          var4 = var4 + var9;
          var10 = var10 ^ var3 >>> 9;
          var5 = var5 + var10;
          var3 = var3 + var4;
        }
        for (var2Lifetime1 = 0; var2Lifetime1 < 256; var2Lifetime1 += 8) {
          var4 = var4 + this.field_h[var2Lifetime1 + 1];
          var7 = var7 + this.field_h[var2Lifetime1 + 4];
          var10 = var10 + this.field_h[var2Lifetime1 + 7];
          var8 = var8 + this.field_h[5 + var2Lifetime1];
          var6 = var6 + this.field_h[var2Lifetime1 + 3];
          var9 = var9 + this.field_h[6 + var2Lifetime1];
          var5 = var5 + this.field_h[2 + var2Lifetime1];
          var3 = var3 + this.field_h[var2Lifetime1];
          var3 = var3 ^ var4 << 11;
          var4 = var4 + var5;
          var6 = var6 + var3;
          var4 = var4 ^ var5 >>> 2;
          var5 = var5 + var6;
          var7 = var7 + var4;
          var5 = var5 ^ var6 << 8;
          var6 = var6 + var7;
          var8 = var8 + var5;
          var6 = var6 ^ var7 >>> 16;
          var9 = var9 + var6;
          var7 = var7 + var8;
          var7 = var7 ^ var8 << 10;
          var8 = var8 + var9;
          var10 = var10 + var7;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var10 = var10 + var3;
          var4 = var4 + var9;
          var10 = var10 ^ var3 >>> 9;
          var3 = var3 + var4;
          var5 = var5 + var10;
          this.field_g[var2Lifetime1] = var3;
          this.field_g[1 + var2Lifetime1] = var4;
          this.field_g[var2Lifetime1 + 2] = var5;
          this.field_g[3 + var2Lifetime1] = var6;
          this.field_g[4 + var2Lifetime1] = var7;
          this.field_g[var2Lifetime1 + 5] = var8;
          this.field_g[6 + var2Lifetime1] = var9;
          this.field_g[var2Lifetime1 + 7] = var10;
        }
        for (var2Lifetime2 = 0; var2Lifetime2 < 256; var2Lifetime2 += 8) {
          var7 = var7 + this.field_g[4 + var2Lifetime2];
          var10 = var10 + this.field_g[var2Lifetime2 + 7];
          var4 = var4 + this.field_g[var2Lifetime2 + 1];
          var8 = var8 + this.field_g[5 + var2Lifetime2];
          var3 = var3 + this.field_g[var2Lifetime2];
          var9 = var9 + this.field_g[var2Lifetime2 + 6];
          var5 = var5 + this.field_g[var2Lifetime2 + 2];
          var6 = var6 + this.field_g[3 + var2Lifetime2];
          var3 = var3 ^ var4 << 11;
          var6 = var6 + var3;
          var4 = var4 + var5;
          var4 = var4 ^ var5 >>> 2;
          var7 = var7 + var4;
          var5 = var5 + var6;
          var5 = var5 ^ var6 << 8;
          var6 = var6 + var7;
          var8 = var8 + var5;
          var6 = var6 ^ var7 >>> 16;
          var7 = var7 + var8;
          var9 = var9 + var6;
          var7 = var7 ^ var8 << 10;
          var10 = var10 + var7;
          var8 = var8 + var9;
          var8 = var8 ^ var9 >>> 4;
          var3 = var3 + var8;
          var9 = var9 + var10;
          var9 = var9 ^ var10 << 8;
          var10 = var10 + var3;
          var4 = var4 + var9;
          var10 = var10 ^ var3 >>> 9;
          var5 = var5 + var10;
          var3 = var3 + var4;
          this.field_g[var2Lifetime2] = var3;
          this.field_g[1 + var2Lifetime2] = var4;
          this.field_g[2 + var2Lifetime2] = var5;
          this.field_g[3 + var2Lifetime2] = var6;
          this.field_g[var2Lifetime2 + 4] = var7;
          this.field_g[5 + var2Lifetime2] = var8;
          this.field_g[6 + var2Lifetime2] = var9;
          this.field_g[var2Lifetime2 + 7] = var10;
        }
        this.generateResults(116);
        this.field_b = 256;
    }

    final static ResourceArchive createCachedResourceArchive(int param0, int param1, int param2, boolean param3, boolean param4, boolean param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          ResourceArchive stackIn_16_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            if (null != DelayedInboundPacket.field_p.field_f) {
              SavedRasterState.field_s = new BufferedRandomAccessFile(DelayedInboundPacket.field_p.field_f, 5200, 0);
              DelayedInboundPacket.field_p.field_f = null;
              var6 = new SectorCacheStore(255, SavedRasterState.field_s, new BufferedRandomAccessFile(DelayedInboundPacket.field_p.field_d, 12000, 0), 2097152);
            }
            var7 = null;
            if (null != SavedRasterState.field_s) {
              if (SliderRenderer.field_d == null) {
                SliderRenderer.field_d = new BufferedRandomAccessFile[DelayedInboundPacket.field_p.field_l.length];
              }
              if (null == SliderRenderer.field_d[param2]) {
                SliderRenderer.field_d[param2] = new BufferedRandomAccessFile(DelayedInboundPacket.field_p.field_l[param2], 12000, 0);
                DelayedInboundPacket.field_p.field_l[param2] = null;
              }
              var7 = new SectorCacheStore(param2, SavedRasterState.field_s, SliderRenderer.field_d[param2], 2097152);
            }
            if (param1 != 255) {
              field_e = (Sprite) null;
            }
            var8 = RadixParsingSupport.field_c.getOrCreateArchiveSource(64, (SectorCacheStore) (var7), (SectorCacheStore) (var6), param4, param2);
            if (param3) {
              var8.prefetchAllGroups(2);
            }
            stackIn_16_0 = new ResourceArchive(var8, param5, param0);
            return stackIn_16_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int nextInt(int param0) {
        if (param0 != -609392408) {
          this.initializeState(22);
        }
        if (this.field_b == 0) {
          this.generateResults(120);
          this.field_b = 256;
        }
        int fieldTemp$0 = this.field_b - 1;
        this.field_b = this.field_b - 1;
        return this.field_h[fieldTemp$0];
    }

    public static void clearStaticReferences(int param0) {
        field_j = null;
        field_d = null;
        field_e = null;
        int var1 = -42 / ((61 - param0) / 60);
    }

    IsaacRandom(int[] param0) {
        int var2_int = 0;
        try {
          this.field_g = new int[256];
          this.field_h = new int[256];
          for (var2_int = 0; param0.length > var2_int; var2_int++) {
            this.field_h[var2_int] = param0[var2_int];
          }
          this.initializeState(1301311304);
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "na.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
    }
}
