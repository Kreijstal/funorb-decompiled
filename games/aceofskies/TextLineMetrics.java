/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TextLineMetrics {
    int field_d;
    static FullscreenNoticeType field_k;
    static String field_j;
    int[] field_h;
    int field_f;
    static int field_c;
    static RenderSprite[] scorchSprites;
    static long field_e;
    static int returnMenuId;
    static String field_a;
    static String field_g;

    public static void clearTextLineMetricsSharedReferences(int param0) {
        field_a = null;
        if (param0 != -13392) {
          TextLineMetrics.drawClippedDottedRectangle(24, -31, -7, 40, 82);
        }
        field_j = null;
        field_g = null;
        scorchSprites = null;
        field_k = null;
    }

    final int findNearestCharacterIndex(boolean param0, int param1) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        if (this.field_h == null) {
          return 0;
        }
        if (this.field_h.length == 0) {
          return 0;
        }
        for (int var3 = 1; var3 < this.field_h.length; var3++) {
          if (param1 < this.field_h[var3] + this.field_h[var3 - 1] >> 1) {
            return -1 + var3;
          }
        }
        if (!param0) {
          this.field_d = -22;
        }
        return -1 + this.field_h.length;
    }

    final int getRightX(boolean param0) {
        int stackIn_7_0 = 0;
        if (!param0) {
          return -8;
        }
        if (this.field_h != null &&
          0 != this.field_h.length) {
          stackIn_7_0 = this.field_h[-1 + this.field_h.length];
        } else {
          stackIn_7_0 = 0;
        }
        return stackIn_7_0;
    }

    final static void drawClippedDottedRectangle(int param0, int param1, int param2, int param3, int param4) {
        int stackIn_6_0 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        int var13 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          if (param4 <= 109) {
            TextLineMetrics.drawClippedDottedRectangle(23, -77, 74, -119, -5);
          }
          int var5_int = param3 + param2;
          int var6 = param0 + param1;
          if (param3 > SoftwareRasterizer.clipLeft) {
            stackIn_6_0 = param3;
          } else {
            stackIn_6_0 = SoftwareRasterizer.clipLeft;
          }
          int var7 = stackIn_6_0;
          if (param0 <= SoftwareRasterizer.clipTop) {
            stackIn_9_0 = SoftwareRasterizer.clipTop;
          } else {
            stackIn_9_0 = param0;
          }
          int var8 = stackIn_9_0;
          if (var5_int >= SoftwareRasterizer.clipRight) {
            stackIn_12_0 = SoftwareRasterizer.clipRight;
          } else {
            stackIn_12_0 = var5_int;
          }
          int var9 = stackIn_12_0;
          if (var6 < SoftwareRasterizer.clipBottom) {
            stackIn_15_0 = var6;
          } else {
            stackIn_15_0 = SoftwareRasterizer.clipBottom;
          }
          int var10 = stackIn_15_0;
          if (SoftwareRasterizer.clipLeft <= param3 &&
            SoftwareRasterizer.clipRight > param3) {
            int var11 = param3 + SoftwareRasterizer.stride * var8;
            int var12 = -var8 + var10 + 1 >> 1;
            while (true) {
              var12--;
              if (0 > var12) {
                break;
              }
              SoftwareRasterizer.framebuffer[var11] = 16777215;
              var11 = var11 + 2 * SoftwareRasterizer.stride;
            }
          }
          if (param0 >= SoftwareRasterizer.clipTop &&
            var6 < SoftwareRasterizer.clipBottom) {
            int var11Lifetime1 = SoftwareRasterizer.stride * param0 + var7;
            int var12Lifetime1 = -var7 + (var9 + 1) >> 1;
            while (true) {
              var12Lifetime1--;
              if (0 > var12Lifetime1) {
                break;
              }
              SoftwareRasterizer.framebuffer[var11Lifetime1] = 16777215;
              var11Lifetime1 += 2;
            }
          }
          if (var5_int >= SoftwareRasterizer.clipLeft &&
            SoftwareRasterizer.clipRight > var5_int) {
            int var11Lifetime2 = ((1 & -param3 + var5_int) + var8) * SoftwareRasterizer.stride + var5_int;
            int var12Lifetime2 = -var8 + (var10 + 1) >> 1;
            while (true) {
              var12Lifetime2--;
              if (var12Lifetime2 < 0) {
                break;
              }
              SoftwareRasterizer.framebuffer[var11Lifetime2] = 16777215;
              var11Lifetime2 = var11Lifetime2 + SoftwareRasterizer.stride * 2;
            }
          }
          if (SoftwareRasterizer.clipTop <= param0) {
            if (SoftwareRasterizer.clipBottom <= var6) {
              return;
            }
            int var11Lifetime3 = var7 + (var6 * SoftwareRasterizer.stride + (-param0 + var6 & 1));
            int var12Lifetime3 = -var7 + 1 + var9 >> 1;
            while (true) {
              var12Lifetime3--;
              if (0 > var12Lifetime3) {
                break;
              }
              SoftwareRasterizer.framebuffer[var11Lifetime3] = 16777215;
              var11Lifetime3 += 2;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var5 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var5), "co.D(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    TextLineMetrics(int param0, int param1, int param2) {
        this.field_d = param1;
        this.field_f = param0;
        this.field_h = new int[param2 + 1];
    }

    static {
        field_j = "Waiting for graphics";
        field_k = new FullscreenNoticeType();
        field_a = "Passwords must be between 5 and 20 characters long";
        returnMenuId = 0;
    }
}
