/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClock {
    static String field_a;

    final static void resetAccountFlowState(int param0) {
        LocalizedTextFormatter.field_a = false;
        if (param0 > 28) {
          AccountFlowState.field_c = false;
          TextureSampleOperation.setPendingAccountAction(128, -1);
          Model.field_o = MonochromeRowCache.field_h;
          RankingRequestQueue.field_a = MonochromeRowCache.field_h;
          return;
        }
        field_a = (String) null;
        AccountFlowState.field_c = false;
        TextureSampleOperation.setPendingAccountAction(128, -1);
        Model.field_o = MonochromeRowCache.field_h;
        RankingRequestQueue.field_a = MonochromeRowCache.field_h;
    }

    final static void resendLevelProgressRequests(byte param0, int param1) {
        int var3 = 0;
        int var4 = 0;
        LevelCompletionUpdate var5 = null;
        IntArrayReadRequest var6 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        var4 = Torquing.field_u;
        try {
          var5 = (LevelCompletionUpdate) (ToneCurveTextureOperation.field_z.beginBackward(0));
          while (var5 != null) {
            LongArrayPoolEntry.sendLevelCompletionUpdate(32, param1, var5);
            var5 = (LevelCompletionUpdate) (ToneCurveTextureOperation.field_z.nextBackward(-24059));
          }
          var3 = -31 % ((-90 - param0) / 35);
          var6 = (IntArrayReadRequest) (LevelProgressRequestState.field_s.beginBackward(0));
          while (var6 != null) {
            RadialSelectorWidget.sendLevelProgressQuery(var6, (byte) 125, param1);
            var6 = (IntArrayReadRequest) (LevelProgressRequestState.field_s.nextBackward(-24059));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var2), "km.A(" + param0 + ',' + param1 + ')');
        }
    }

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        long var1 = System.currentTimeMillis();
        if (var1 < Bzip2State.field_p) {
          ResourceArchive.field_g = ResourceArchive.field_g + (-var1 + Bzip2State.field_p);
          if (param0 == -1) {
            Bzip2State.field_p = var1;
            return var1 + ResourceArchive.field_g;
          }
          return -53L;
        }
        if (param0 == -1) {
          Bzip2State.field_p = var1;
          return var1 + ResourceArchive.field_g;
        }
        return -53L;
    }

    public static void clearStaticReferences(byte param0) {
        int var1 = 104 % ((param0 + 46) / 40);
        field_a = null;
    }

    static {
        field_a = "By clicking Create, you agree to the <%0><hotspot=0>Terms of Use</hotspot><%1> and <%0><hotspot=1>Privacy Policy</hotspot><%1>.";
    }
}
