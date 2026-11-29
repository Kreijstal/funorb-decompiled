/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingProgressQuery extends IntrusiveNode {
    static Sprite field_n;
    static int field_q;
    static int field_k;
    int[] field_s;
    static LoginPanel field_r;
    boolean field_m;
    static int field_l;
    static int field_o;
    int field_p;

    final static void drawTintedThreePieceFrame(int param0, int param1, int param2, int param3, Sprite[] param4, int param5) {
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        var11 = stellarshard.field_B;
        try {
          if (param4 != null &&
            0 < param2) {
            var6_int = param4[0].field_w;
            var7 = param4[2].field_w;
            var8 = param4[1].field_w;
            param4[0].drawTintedGray(param5, param3, param1);
            param4[2].drawTintedGray(-var7 + param2 + param5, param3, param1);
            SoftwareRasterizer.saveClip(ProxySocketConnectorFactory.field_b);
            SoftwareRasterizer.intersectClip(var6_int + param5, param3, param2 + param5 - var7, param4[1].field_x + param3);
            var9 = var6_int + param5;
            var10 = -var7 + (param5 + param2);
            for (param5 = var9; var10 > param5; param5 = param5 + var8) {
              param4[1].drawTintedGray(param5, param3, param1);
            }
            if (param0 > -38) {
              field_o = -74;
            }
            SoftwareRasterizer.restoreClip(ProxySocketConnectorFactory.field_b);
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_13_0 = var6;
          stackIn_13_1 = new StringBuilder().append("af.B(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw SavedRasterState.wrapClientException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param5).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = 82 % ((param0 - 8) / 41);
        field_r = null;
        field_n = null;
    }

    final static void drawDialogLayers(boolean param0, byte param1) {
        if (param1 >= -41) {
          PendingProgressQuery.drawDialogLayers(true, (byte) 62);
          IsaacRandom.field_d.drawAllLayers(0, 0, 0);
          return;
        }
        IsaacRandom.field_d.drawAllLayers(0, 0, 0);
    }

    final static int findGameTabAt(int param0, int param1, int param2) {
        if (ModalDialog.field_F == null) {
          return -1;
        }
        if (param0 == 1) {
          if (param1 >= CachedArchiveSource.field_y &&
            param1 < ModalDialog.field_F.field_v + CachedArchiveSource.field_y &&
            RasterBuffer.field_a <= param2 &&
            RasterBuffer.field_a + ModalDialog.field_F.field_y > param2) {
            return 0;
          }
        } else {
          field_l = 68;
          if (param1 < CachedArchiveSource.field_y) {
            if (param1 < FlightControlTextAndShipSprites.field_a) {
              return -1;
            }
            if (param1 >= ModalDialog.field_F.field_v + FlightControlTextAndShipSprites.field_a) {
              return -1;
            }
            if (param2 < field_l) {
              return -1;
            }
            if (ModalDialog.field_F.field_y + field_l <= param2) {
              return -1;
            }
            return 1;
          }
          if (param1 >= ModalDialog.field_F.field_v + CachedArchiveSource.field_y) {
            if (param1 < FlightControlTextAndShipSprites.field_a) {
              return -1;
            }
            if (param1 >= ModalDialog.field_F.field_v + FlightControlTextAndShipSprites.field_a) {
              return -1;
            }
            if (param2 < field_l) {
              return -1;
            }
            if (ModalDialog.field_F.field_y + field_l <= param2) {
              return -1;
            }
            return 1;
          }
          if (RasterBuffer.field_a <= param2 &&
            RasterBuffer.field_a + ModalDialog.field_F.field_y > param2) {
            return 0;
          }
        }
        if (param1 < FlightControlTextAndShipSprites.field_a) {
          return -1;
        }
        if (param1 >= ModalDialog.field_F.field_v + FlightControlTextAndShipSprites.field_a) {
          return -1;
        }
        if (param2 < field_l) {
          return -1;
        }
        if (ModalDialog.field_F.field_y + field_l > param2) {
          return 1;
        }
        return -1;
    }

    PendingProgressQuery() {
    }

    static {
    }
}
