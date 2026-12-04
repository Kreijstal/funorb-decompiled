/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LobbyPlayerPanelAndNoiseState {
    static int field_b;
    static LobbyRosterPanel field_a;
    static MusicTrack field_c;

    public static void releaseStatics(int param0) {
        field_c = null;
        field_a = null;
        int var1 = -16 / ((param0 - 16) / 44);
    }

    final static void blendPixelIntoRaster(int param0, int param1, int param2, int param3, int param4) {
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int incrementValue$0 = 0;
        if (param2 >= 0) {
          if (param2 >= SoftwareRasterizer.field_i ||
            param1 < 0 ||
            SoftwareRasterizer.field_c <= param1) {
            return;
          }
          if (param3 != -1) {
            field_c = (MusicTrack) null;
          }
          var5 = param0 * (param4 >>> 24) >> 8;
          var6 = 256 - var5;
          var7 = SoftwareRasterizer.field_i * param1 + param2;
          var8 = param4;
          var9 = SoftwareRasterizer.field_e[var7];
          incrementValue$0 = var7;
          var7++;
          SoftwareRasterizer.field_e[incrementValue$0] = MissileLaunchTileReveal.bitwiseAnd(MissileLaunchTileReveal.bitwiseAnd(var9, 16711935) * var6 + MissileLaunchTileReveal.bitwiseAnd(16711935, var8) * var5, -16711936) + MissileLaunchTileReveal.bitwiseAnd(16711680, var5 * MissileLaunchTileReveal.bitwiseAnd(var8, 65280) + MissileLaunchTileReveal.bitwiseAnd(65280, var9) * var6) >>> 8;
          return;
        }
    }

    final static byte[] getNoisePermutationTable(int param0, int param1) {
        NoisePermutationCacheEntry var2;
        byte[] var3;
        Random var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        byte[] var10;
        byte[] var11;
        int var5Lifetime1;
        var9 = BachelorFridge.field_y;
        if (param1 >= -82) {
          return (byte[]) null;
        }
        var2 = (NoisePermutationCacheEntry) (FridgeFoodItem.field_o.getCachedNode(118, (long)param0));
        if (var2 == null) {
          var11 = new byte[512];
          var10 = var11;
          var3 = var10;
          var4 = new Random((long)param0);
          for (var5 = 0; var5 < 255; var5++) {
            var3[var5] = (byte)var5;
          }
          for (var5Lifetime1 = 0; 255 > var5Lifetime1; var5Lifetime1++) {
            var6 = -var5Lifetime1 + 255;
            var7 = DiveBomberAnimation.nextIntBelowBound(var6, var4, -2147483648);
            var8 = var11[var7];
            var3[var7] = var11[var6];
            var3[511 - var5Lifetime1] = (byte) var8;
            var3[var6] = (byte) var8;
          }
          var2 = new NoisePermutationCacheEntry(var11);
          FridgeFoodItem.field_o.cacheNode(var2, (long)param0, 83);
        }
        return var2.field_n;
    }

    final static void updateFridgeProfileAvailabilityFlags(FridgePlayerProfile param0, byte param1) {
        int[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int[] var6 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3Lifetime1;
        var5 = BachelorFridge.field_y;
        try {
          GasCloudEvent.field_u = false;
          if (param0 != null &&
            null != param0.field_f) {
            var6 = param0.field_f;
            var2 = var6;
            for (var3 = 0; var6.length > var3; var3++) {
              var4 = var6[var3];
              if (var4 != 0) {
                GasCloudEvent.field_u = true;
                return;
              }
            }
            var3Lifetime1 = -119 % ((-12 - param1) / 50);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_16_0 = var2_ref;
          stackIn_16_1 = new StringBuilder().append("rba.D(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
    }
}
