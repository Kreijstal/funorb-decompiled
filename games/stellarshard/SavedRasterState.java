/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SavedRasterState extends IntrusiveNode {
    static String field_o;
    int[] field_p;
    int field_u;
    static LoginMethodPreference field_m;
    int field_q;
    int field_l;
    static BufferedRandomAccessFile field_s;
    int field_n;
    static int[] field_k;
    int field_t;
    int field_r;

    final static Sprite[] buildDecodedRgbSpriteFrames(boolean param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = stellarshard.field_B;
        Sprite[] var1 = new Sprite[DualLinkHashTable.field_b];
        if (param0) {
          return (Sprite[]) null;
        }
        for (var2 = 0; DualLinkHashTable.field_b > var2; var2++) {
          var3 = ArchiveLoadStep.field_b[var2] * ClientClock.field_d[var2];
          var4 = ClientClock.field_b[var2];
          var5 = new int[var3];
          for (var6 = 0; var6 < var3; var6++) {
            var5[var6] = ObjectCacheEntry.field_w[DirectByteStorage.bitwiseAnd((int) var4[var6], 255)];
          }
          var1[var2] = new Sprite(StripedProgressWidget.field_G, AccountCreationActions.field_b, ArchiveGroupLoadingStatus.field_c[var2], RasterBuffer.field_c[var2], ArchiveLoadStep.field_b[var2], ClientClock.field_d[var2], var5);
        }
        ResizableModalDialog.clearSpriteDecoderScratch((byte) -45);
        return var1;
    }

    final static boolean containsPointInRectangle(int param0, int param1, int param2, byte param3, int param4, int param5, int param6) {
        boolean stackIn_8_0 = false;
        if (param3 >= -68) {
          return false;
        }
        stackIn_8_0 = (param5 >= param1) && (param6 + param1 > param5) && (param0 >= param2) && (param2 + param4 > param0);
        return stackIn_8_0;
    }

    final static int approximateIntegerSquareRoot(byte param0, int param1) {
        if (65536L > (long)param1) {
          if (256L > (long)param1) {
            if (param1 >= 0) {
              return ClientClock.field_c[param1] >> 12;
            }
            if (param0 > -109) {
              SavedRasterState.containsPointInRectangle(-41, 68, -104, (byte) 100, -86, 92, 34);
            }
            return -1;
          }
          if ((long)param1 >= 4096L) {
            if ((long)param1 >= 16384L) {
              return ClientClock.field_c[param1 >> 8] >> 8;
            }
            return ClientClock.field_c[param1 >> 6] >> 9;
          }
          if ((long)param1 < 1024L) {
            return ClientClock.field_c[param1 >> 2] >> 11;
          }
          return ClientClock.field_c[param1 >> 4] >> 10;
        }
        if (16777216L <= (long)param1) {
          if (268435456L <= (long)param1) {
            if ((long)param1 >= 1073741824L) {
              return ClientClock.field_c[param1 >> 24];
            }
            return ClientClock.field_c[param1 >> 22] >> 1;
          }
          if ((long)param1 >= 67108864L) {
            return ClientClock.field_c[param1 >> 20] >> 2;
          }
          return ClientClock.field_c[param1 >> 18] >> 3;
        }
        if ((long)param1 < 1048576L) {
          if ((long)param1 >= 262144L) {
            return ClientClock.field_c[param1 >> 12] >> 6;
          }
          return ClientClock.field_c[param1 >> 10] >> 7;
        }
        if (4194304L > (long)param1) {
          return ClientClock.field_c[param1 >> 14] >> 5;
        }
        return ClientClock.field_c[param1 >> 16] >> 4;
    }

    final void captureRasterState(int param0, int param1, int param2, int param3, int[] param4, int param5, int param6, int param7) {
        this.field_u = param1;
        this.field_l = param7;
        this.field_r = param2;
        this.field_q = param6;
        this.field_p = param4;
        this.field_n = param5;
        if (param0 != 543992579) {
          return;
        }
        try {
          this.field_t = param3;
        } catch (RuntimeException runtimeException) {
          throw SavedRasterState.wrapClientException((Throwable) ((Object) runtimeException), "ma.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + (param4 != null ? "{...}" : "null") + ',' + param5 + ',' + param6 + ',' + param7 + ')');
        }
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = -80 % ((48 - param0) / 32);
        field_m = null;
        field_o = null;
        field_s = null;
        field_k = null;
    }

    SavedRasterState() {
    }

    final static ClientException wrapClientException(Throwable param0, String param1) {
        ClientException var2 = null;
        if (param0 instanceof ClientException) {
          var2 = (ClientException) ((Object) param0);
          var2.context = var2.context + ' ' + param1;
        } else {
          var2 = new ClientException(param0, param1);
        }
        return var2;
    }

    static {
        field_k = new int[8192];
        field_o = "Waiting for sound effects";
        field_m = new LoginMethodPreference("");
    }
}
