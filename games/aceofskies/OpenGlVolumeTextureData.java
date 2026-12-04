/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class OpenGlVolumeTextureData {
    static String field_e;
    static PcmSample[][] field_b;
    static AccountValidationOutcome field_a;
    static DisplayNameSelectionPanel field_f;
    static String field_c;
    static int field_d;

    public static void clearStaticReferences(byte param0) {
        int var1 = 16 % ((15 - param0) / 50);
        field_c = null;
        field_e = null;
        field_a = null;
        field_b = (PcmSample[][]) null;
        field_f = null;
    }

    final static void initializeOpenGlVolumeTextureData(int param0) {
        if (OpenGlRenderer.field_r == null) {
          OpaqueRidgedNoiseVolume var1 = new OpaqueRidgedNoiseVolume();
          byte[] var3 = var1.buildOpaqueRidgedVolume(128, 128, (byte) -120, 16);
          OpenGlRenderer.field_r = RendererPointLight.storeByteArray(false, -137, var3);
        }
        if (param0 <= -50) {
          if (null == RidgedNoiseVolume.field_l) {
            HardwareTurbulenceVolume var1_ref = new HardwareTurbulenceVolume();
            byte[] var4 = var1_ref.buildPackedTurbulenceVolume(128, 16, 128, (byte) 118);
            RidgedNoiseVolume.field_l = RendererPointLight.storeByteArray(false, -137, var4);
          }
          return;
        }
        field_e = (String) null;
        if (null == RidgedNoiseVolume.field_l) {
          HardwareTurbulenceVolume var1_refLifetime1 = new HardwareTurbulenceVolume();
          byte[] var4Lifetime1 = var1_refLifetime1.buildPackedTurbulenceVolume(128, 16, 128, (byte) 118);
          RidgedNoiseVolume.field_l = RendererPointLight.storeByteArray(false, -137, var4Lifetime1);
        }
    }

    final static boolean isCurrentPlayerName(String displayName, byte obfuscationGuard) {
        String stackIn_7_2 = null;
        try {
          if (obfuscationGuard != -6) {
            field_c = (String) null;
          }
          CharSequence var3 = (CharSequence) ((Object) displayName);
          boolean stackIn_3_0 = HardwareUnlitEffect.normalizedPlayerName.equals(RendererContextState.normalizePlayerName(127, var3));
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var2 = decompiledCaughtException;
          RuntimeException stackIn_6_0 = var2;
          StringBuilder stackIn_6_1 = new StringBuilder().append("fd.A(");
          if (displayName == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(obfuscationGuard).append(')').toString());
        }
    }

    final static int integerPower(int param0, int param1, int param2) {
        int var4 = AceOfSkies.obfuscationControl ? 1 : 0;
        try {
          int var3_int = 1;
          while (param2 > 1) {
            if ((param2 & 1) != 0) {
              var3_int = var3_int * param1;
            }
            param1 = param1 * param1;
            param2 = param2 >> 1;
          }
          if (param2 != param0) {
            int stackIn_12_0 = var3_int;
            return stackIn_12_0;
          }
          int stackIn_10_0 = var3_int * param1;
          return stackIn_10_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          RuntimeException decompiledCaughtException = decompiledCaughtParameter0;
          RuntimeException var3 = decompiledCaughtException;
          throw PcmOutputWorker.wrapClientException((Throwable) ((Object) var3), "fd.B(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_e = "Please check if address is correct";
        field_a = new AccountValidationOutcome();
        field_c = "Score";
    }
}
