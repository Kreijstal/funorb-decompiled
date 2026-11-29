/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StartupAudioAndSamplePlayback {
    static NineSliceFrame field_c;
    static ResourceArchive field_a;
    static String field_b;
    static int field_e;
    static int field_d;
    static String field_f;

    final static void preloadStartupLogoAudio(boolean param0, ResourceArchive param1) {
        VorbisSample var2 = null;
        try {
          VorbisSample.decodeSetup(param1.getFileByName("", "headers.packvorbis", 0));
          var2 = VorbisSample.loadByName(param1, "jagex logo2.packvorbis", "");
          if (!param0) {
            field_a = (ResourceArchive) null;
          }
          var2.decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "tk.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static int greatestCommonDivisor(int param0, byte param1, int param2) {
        int var3_int = 0;
        int var4 = 0;
        int stackIn_10_0 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param0 <= param2) {
            while (param0 != 0) {
              var3_int = param2 % param0;
              param2 = param0;
              param0 = var3_int;
            }
          } else {
            var3_int = param2;
            param2 = param0;
            param0 = var3_int;
            while (param0 != 0) {
              var3_int = param2 % param0;
              param2 = param0;
              param0 = var3_int;
            }
          }
          if (param1 != 44) {
            field_f = (String) null;
          }
          stackIn_10_0 = param2;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var3), "tk.A(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void playSoundEffect(int param0, PcmSample[] param1, int param2, boolean param3) {
        try {
          if (!param3) {
            field_d = 29;
          }
          FullscreenStatusDialog.playSoundSampleVariant(EncodedNameCredentials.field_i, (byte) 51, param2, param1, param0);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "tk.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = null;
        field_b = null;
        field_a = null;
        int var1 = 124 / ((param0 + 61) / 61);
        field_f = null;
    }

    static {
        field_b = "<col=ffffff>Flamethrower</col><br>The flamethrower is highly effective against larger organic targets, but burns fuel fast. It is best used as a back-up weapon in tight situations.";
        field_f = "The left and right mouse buttons fire the marine's primary and secondary weapons, respectively.";
    }
}
