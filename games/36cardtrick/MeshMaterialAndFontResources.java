/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MeshMaterialAndFontResources {
    static String field_c;
    static java.awt.Font field_a;
    static int field_b;

    public static void clearDeclaredStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        if (param0 < 107) {
          MeshMaterialAndFontResources.playIndexedSoundEffectWithIntGuard(65, -66, -69);
        }
    }

    final static MeshMaterial[] readMeshMaterials(int param0, BitPacketBuffer param1) {
        MeshMaterial[] stackIn_12_0 = null;
        RuntimeException stackIn_15_0 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        MeshMaterial[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        MeshMaterial var7_ref_ha = null;
        int var8 = 0;
        var8 = Main.field_T;
        try {
          var2_int = param1.readBits(8, -1);
          if (var2_int > 0) {
            return null;
          }
          var3 = param1.readBits(12, -1);
          var4 = new MeshMaterial[var3];
          var5 = 0;
          var6 = -40 % ((12 - param0) / 38);
          while (var3 > var5) {
            if (!TextLineMetrics.readBooleanBit((byte) -78, param1)) {
              var7 = param1.readBits(AccountNameAvailabilityValidator.signedBitLength(-27571, -1 + var5), -1);
              var4[var5] = var4[var7];
            } else {
              var7_ref_ha = new MeshMaterial();
              param1.readBits(24, -1);
              param1.readBits(24, -1);
              var7_ref_ha.field_b = param1.readBits(24, -1);
              param1.readBits(9, -1);
              param1.readBits(12, -1);
              param1.readBits(12, -1);
              param1.readBits(12, -1);
              var4[var5] = var7_ref_ha;
            }
            var5++;
          }
          stackIn_12_0 = var4;
          return stackIn_12_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_15_0 = var2;
          stackIn_15_1 = new StringBuilder().append("hk.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_15_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    final static void playIndexedSoundEffect(byte param0, int param1, int param2) {
        ValidationStatusIcon.playDelayedSoundAtRate(param2, BufferedSocket.field_c[param1], CommonUiResources.field_c[param1], 804);
        if (param0 <= 121) {
          BitPacketBuffer var4 = (BitPacketBuffer) null;
          MeshMaterialAndFontResources.readMeshMaterials(-7, (BitPacketBuffer) null);
        }
    }

    static {
        field_c = "Confirm Password: ";
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static void playIndexedSoundEffectWithIntGuard(int param0, int param1, int param2) {
        ValidationStatusIcon.playDelayedSoundAtRate(param2, BufferedSocket.field_c[param1], CommonUiResources.field_c[param1], 804);
        if (param0 <= 121) {
          BitPacketBuffer var4 = (BitPacketBuffer) null;
          MeshMaterialAndFontResources.readMeshMaterials(-7, (BitPacketBuffer) null);
        }
    }
}
