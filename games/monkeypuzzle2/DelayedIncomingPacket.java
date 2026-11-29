/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedIncomingPacket extends IntrusiveNode {
    static Sprite[][][] field_f;
    int field_g;
    byte[] field_h;
    long field_e;

    final static boolean computeLineIntersection(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8) {
        int var9 = -((param2 - param3) * (param5 - param0)) + (param1 - param8) * (-param6 + param7);
        if (0 == var9) {
          return false;
        }
        int var10 = -(param6 * param2) + param7 * param3;
        int var11 = -param6 + param7;
        int var12 = param2 - param3;
        int var13 = param8 * param5 - param0 * param1;
        int var14 = -param0 + param5;
        int var15 = -param8 + param1;
        if (param4 != -5425) {
          field_f = (Sprite[][][]) null;
        }
        AppletAndLocalizedTextSupport.field_a = (var10 * var14 - var11 * var13) / var9;
        GameMenuAndGuestPlaySupport.field_b = (-(var12 * var13) + var10 * var15) / var9;
        return true;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        if (param0 != -19931) {
          field_f = (Sprite[][][]) null;
        }
        field_f = (Sprite[][][]) null;
    }

    final static void initializeVinePhysics(byte param0) {
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var1_intLifetime1;
        int var2Lifetime1;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          for (var1_int = 0; var1_int < 17; var1_int++) {
            HuffmanDecoder.field_d[var1_int] = new VineParticle(320.0f, (float)(-(var1_int * 2) + 0));
          }
          var1_intLifetime1 = -117 % ((-69 - param0) / 44);
          for (var2 = 1; var2 < 17; var2++) {
            AccountNameAvailabilityValidator.field_n[var2 - 1] = new VineDistanceConstraint(HuffmanDecoder.field_d[-1 + var2], HuffmanDecoder.field_d[var2], 30.0f);
          }
          var2Lifetime1 = 16;
          var3 = 1;
          while (var2Lifetime1 < 32) {
            AccountNameAvailabilityValidator.field_n[var2Lifetime1] = new VineDistanceConstraint(HuffmanDecoder.field_d[var3], 240.0f, (float)(var3 * 30), 2.0f);
            var3++;
            var2Lifetime1++;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "nh.D(" + param0 + ')');
        }
    }

    final static void tickVinePhysics(byte param0) {
        float[] dupTemp$0 = null;
        int var5 = 0;
        int stackIn_9_0 = 0;
        int stackIn_12_0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var6 = 0;
        int var1_intLifetime1;
        int var2Lifetime1;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          var1_int = 37 % ((45 - param0) / 61);
          for (var2 = 1; var2 < 17; var2++) {
            HuffmanDecoder.field_d[var2].field_f[0] = 0.0f;
            dupTemp$0 = HuffmanDecoder.field_d[var2].field_f;
            dupTemp$0[1] = dupTemp$0[1] + 8.0f;
            HuffmanDecoder.field_d[var2].integratePosition(-85);
          }
          for (var1_intLifetime1 = 0; 3 > var1_intLifetime1; var1_intLifetime1++) {
            stackIn_9_0 = ((1 & var1_intLifetime1) == 0) ? 15 : 0;
            var2Lifetime1 = stackIn_9_0;
            stackIn_12_0 = ((1 & var1_intLifetime1) != 0) ? 16 : -1;
            var3 = stackIn_12_0;
            stackIn_15_0 = ((1 & var1_intLifetime1) == 0) ? -1 : 1;
            var4 = stackIn_15_0;
            for (var5 = var2Lifetime1; var3 != var5; var5 = var5 + var4) {
              AccountNameAvailabilityValidator.field_n[var5].satisfyDistanceConstraint((byte) 122);
            }
          }
          HuffmanDecoder.field_d[0].field_e[1] = 0.0f;
          HuffmanDecoder.field_d[0].field_e[0] = 240.0f;
          HuffmanDecoder.field_d[0].field_i[0] = 240.0f;
          HuffmanDecoder.field_d[0].field_i[1] = 0.0f;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var1), "nh.E(" + param0 + ')');
        }
    }

    DelayedIncomingPacket(long param0, int param1, byte[] param2) {
        try {
          this.field_e = param0;
          this.field_g = param1;
          this.field_h = param2;
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "nh.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void setAppletStartupMarker(byte param0, java.applet.Applet param1) {
        String var2 = null;
        String var3 = null;
        long var4 = 0L;
        try {
          DropTargetWidgetContainer.field_I = true;
          var2 = "tuhstatbut";
          var3 = "rvnadlm";
          if (param0 <= 30) {
            field_f = (Sprite[][][]) null;
          }
          var4 = -1L;
          VineParticle.writeBrowserCookie(var2, param1, var3, -26372, var4);
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "nh.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_f = new Sprite[2][5][];
    }
}
