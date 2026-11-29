/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoMeshMaterial {
    static AccountRequestState field_c;
    static String field_a;
    int field_e;
    static GameConnectionPhase field_b;
    static long field_d;

    final static int greatestCommonDivisor(int param0, int param1, int param2) {
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int stackIn_8_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_intLifetime1;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param2 != 0) {
            field_a = (String) null;
          }
          if (param1 > param0) {
            var3_int = param0;
            param0 = param1;
            param1 = var3_int;
          }
          while (0 != param1) {
            var3_intLifetime1 = param0 % param1;
            param0 = param1;
            param1 = var3_intLifetime1;
          }
          stackIn_8_0 = param0;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) var3), "ed.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void loadStartupLogoSound(ResourceArchive param0, int param1) {
        VorbisSample var2 = null;
        try {
          VorbisSample.decodeSetup(param0.getFileByName("", "headers.packvorbis", 30));
          if (param1 < 44) {
            LogoMeshMaterial.greatestCommonDivisor(-96, -76, 44);
          }
          var2 = VorbisSample.loadByName(param0, "jagex logo2.packvorbis", "");
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) runtimeException), "ed.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_b = null;
        if (param0) {
          field_a = (String) null;
          field_c = null;
          field_a = null;
          return;
        }
        field_c = null;
        field_a = null;
    }

    static {
        field_a = "Loading graphics";
        field_b = new GameConnectionPhase();
        field_d = 20000000L;
    }
}
