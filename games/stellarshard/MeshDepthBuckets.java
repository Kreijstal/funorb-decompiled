/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshDepthBuckets {
    static String field_c;
    static Sprite[] field_a;
    static MeshData field_b;

    public static void clearDepthBucketSupportReferences(int param0) {
        field_c = null;
        field_b = null;
        if (param0 > -61) {
          return;
        }
        try {
          field_a = null;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "rh.B(" + param0 + ')');
        }
    }

    final static void bucketVisibleMeshFacesByDepth(boolean param0, StartupLogoMesh param1, byte param2, int param3, int param4) {
        byte dupTemp$0 = 0;
        boolean stackIn_13_0 = false;
        int stackIn_32_0 = 0;
        int stackIn_32_1 = 0;
        int stackIn_33_2 = 0;
        int stackIn_43_0 = 0;
        int stackIn_43_1 = 0;
        int stackIn_52_0 = 0;
        RuntimeException stackIn_68_0 = null;
        StringBuilder stackIn_68_1 = null;
        String stackIn_69_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_12_0;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int stackIn_43_0Lifetime1;
        int stackIn_43_1Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        int var10Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        var19 = stellarshard.field_B;
        try {
          if (param2 != -115) {
            MeshDepthBuckets.bucketVisibleMeshFacesByDepth(true, (StartupLogoMesh) null, (byte) 64, 68, 93);
          }
          var5_int = IntrusiveDequeCursor.bitLength((param4 - param3) * 3, 4);
          var6 = 3 * param3;
          var7 = -10 + var5_int;
          SecondaryNodeQueue.clearMeshFaceBucketCounts(false);
          if (0 < param1.field_N &&
            null != param1.field_g) {
            Base37LoginCredentials.clearMeshFaceDepthBuckets(-83);
          }
          StrongObjectCacheEntry.field_A = 0;
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (!(var8 < param1.field_C)))) {
            var9 = param1.field_l[var8];
            var10 = param1.field_z[var8];
            var11 = param1.field_m[var8];
            stackOut_12_0 = param0;
            stackIn_52_0 = stackOut_12_0 ? 1 : 0;
            stackIn_13_0 = stackOut_12_0;
            if (var19 == 0) {
              if (stackIn_13_0) {
                var12 = Base37LoginCredentials.field_d[var9];
                var13 = QuickChatPhrase.field_s[var9];
                var14 = Base37LoginCredentials.field_d[var10] - var12;
                var15 = Base37LoginCredentials.field_d[var11] - var12;
                var16 = -var13 + QuickChatPhrase.field_s[var10];
                var17 = -var13 + QuickChatPhrase.field_s[var11];
              }
              if (!stackIn_13_0 ||
                !(var17 * var14 - var16 * var15 >= 0)) {
                var12Lifetime1 = ContentTransitionDialog.field_P[var9];
                if (var12Lifetime1 != -2147483648) {
                  var13Lifetime1 = ContentTransitionDialog.field_P[var10];
                  if (var13Lifetime1 != -2147483648) {
                    var14 = ContentTransitionDialog.field_P[var11];
                    if (var14 != -2147483648) {
                      var15 = -var6 + (var14 + var12Lifetime1) + var13Lifetime1;
                      stackIn_32_0 = IntrusiveNode.field_h.length;
                      stackIn_32_1 = 1;
                      if (var7 < 0) {
                        stackIn_33_2 = var15 << -var7;
                      } else {
                        stackIn_33_2 = var15 >> var7;
                      }
                      var16 = stackIn_32_0 - (stackIn_32_1 + stackIn_33_2);
                      var17 = IntrusiveNode.field_h[var16];
                      while (true) {
                        if (var17 >> 4 != 0) {
                          var16--;
                          stackIn_43_0 = -1;
                          stackIn_43_1 = ~var16;
                          if (stackIn_43_0 < stackIn_43_1) {
                            System.err.println("Out of range!");
                            break;
                          }
                          var17 = IntrusiveNode.field_h[var16];
                          continue;
                        }
                        stackIn_43_0Lifetime1 = var16 << 4;
                        stackIn_43_1Lifetime1 = var17;
                        var18 = stackIn_43_0Lifetime1 + stackIn_43_1Lifetime1;
                        ArchiveRequest.field_z[var18] = var8;
                        IntrusiveNode.field_h[var16] = var17 + 1;
                        if (0 < param1.field_N &&
                          param1.field_g != null) {
                          dupTemp$0 = param1.field_g[var8];
                          AppletUrlContext.field_a[dupTemp$0] = AppletUrlContext.field_a[dupTemp$0] + 1;
                        }
                        StrongObjectCacheEntry.field_A = StrongObjectCacheEntry.field_A + 1;
                        break;
                      }
                    }
                  }
                }
              }
              var8++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_52_0 = 0;
          }
          if (stackIn_52_0 < param1.field_N &&
            param1.field_g != null) {
            var8Lifetime1 = 0;
            var9Lifetime1 = 0;
            while (!(AppletUrlContext.field_a.length <= var9Lifetime1)) {
              var10Lifetime1 = AppletUrlContext.field_a[var9Lifetime1];
              AppletUrlContext.field_a[var9Lifetime1] = var8Lifetime1;
              var8Lifetime1 = var8Lifetime1 + var10Lifetime1;
              var9Lifetime1++;
              if (var19 != 0) {
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_68_0 = var5;
          stackIn_68_1 = new StringBuilder().append("rh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_69_2 = "null";
          } else {
            stackIn_69_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_68_0), ((StringBuilder) (Object) stackIn_68_1).append(stackIn_69_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void setPendingAccountDialogAction(int param0, byte param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param1 != -72) {
            field_b = (MeshData) null;
          }
          ByteArrayPoolSupport.field_a = param0;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw SavedRasterState.wrapClientException((Throwable) ((Object) var2), "rh.A(" + param0 + ',' + param1 + ')');
        }
    }

    static {
        field_c = "Name is available";
    }
}
