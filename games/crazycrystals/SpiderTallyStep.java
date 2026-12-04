/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class SpiderTallyStep extends TileScoreTallyStep {
    static boolean field_h;
    static PcmSample field_i;
    static PlatformTaskDispatcher field_g;
    static int field_f;

    final int getPlayerTallyItemCount(int param0, int param1) {
        if (param0 == 1843275042) {
          return PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_d;
        }
        String var4 = (String) null;
        SpiderTallyStep.validateEmailDomain(false, (String) null);
        return PlayerResultState.field_a[LaserBeamTile.field_n[param1]].field_d;
    }

    final static EmailValidationError validateEmailDomain(boolean param0, String param1) {
        int var2_int = 0;
        RuntimeException var2 = null;
        String[] var3 = null;
        String[] var4 = null;
        int var5 = 0;
        String var6 = null;
        EmailValidationError var7 = null;
        int var8 = 0;
        EmailValidationError stackIn_3_0 = null;
        EmailValidationError stackIn_8_0 = null;
        EmailValidationError stackIn_12_0 = null;
        EmailValidationError stackIn_17_0 = null;
        EmailValidationError stackIn_20_0 = null;
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        var8 = CrazyCrystals.field_B;
        try {
          var2_int = param1.length();
          if (var2_int == 0) {
            stackIn_3_0 = LaserBeamTile.field_m;
            return stackIn_3_0;
          }
          if (!param0) {
            field_h = false;
          }
          if (var2_int > 255) {
            stackIn_8_0 = ScoreModifierTallyStep.field_d;
            return stackIn_8_0;
          }
          var3 = MenuControl.splitOnCharacter(param1, (byte) -76, '.');
          if (var3.length < 2) {
            stackIn_12_0 = LaserBeamTile.field_m;
            return stackIn_12_0;
          }
          var4 = var3;
          var5 = 0;
          while (true) {
            if (var4.length <= var5) {
              stackIn_20_0 = BallCountStep.validateEmailTopLevelDomain((byte) 46, var3[var3.length - 1]);
              return stackIn_20_0;
            }
            var6 = var4[var5];
            var7 = ServicePayloadRequest.validateEmailDomainLabel((byte) -44, var6);
            if (var7 == null) {
              var5++;
              continue;
            }
            break;
          }
          stackIn_17_0 = var7;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_23_0 = var2;
          stackIn_23_1 = new StringBuilder().append("rd.R(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    public static void resetStaticState(boolean param0) {
        field_i = null;
        if (!param0) {
          field_f = -104;
          field_g = null;
          return;
        }
        field_g = null;
    }

    final int getTallyStepDelay(byte param0, boolean param1) {
        if (param0 > -53) {
          return 1;
        }
        return 16;
    }

    SpiderTallyStep() {
    }

    final static MeshMaterial[] decodeLogoMaterialTable(CipherPacketBuffer param0, int param1) {
        int var5 = 0;
        MeshMaterial[] stackIn_14_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        MeshMaterial[] var4 = null;
        MeshMaterial var6 = null;
        int var6_int = 0;
        int var7 = 0;
        var7 = CrazyCrystals.field_B;
        try {
          var2_int = param0.readBits((byte) -125, 8);
          if (0 < var2_int) {
            return null;
          }
          var3 = param0.readBits((byte) -62, 12);
          var4 = new MeshMaterial[var3];
          for (var5 = 0; var3 > var5; var5++) {
            if (BallClearingBonus.readBooleanBit(1, param0)) {
              var6 = new MeshMaterial();
              param0.readBits((byte) -56, 24);
              param0.readBits((byte) -103, 24);
              var6.field_b = param0.readBits((byte) -95, 24);
              param0.readBits((byte) -98, 9);
              param0.readBits((byte) -114, 12);
              param0.readBits((byte) -87, 12);
              param0.readBits((byte) -70, 12);
              var4[var5] = var6;
            } else {
              var6_int = param0.readBits((byte) -61, SharedExplosionResources.measureIntegerBitLength(-1 + var5, (byte) 62));
              var4[var5] = var4[var6_int];
            }
          }
          if (param1 > -80) {
            field_i = (PcmSample) null;
          }
          stackIn_14_0 = var4;
          return stackIn_14_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_17_0 = var2;
          stackIn_17_1 = new StringBuilder().append("rd.K(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(')').toString());
        }
    }

    static {
        field_h = false;
    }
}
