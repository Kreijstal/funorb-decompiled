/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountServiceResult {
    boolean field_c;
    static ProgressMessageDialog field_d;
    static String field_h;
    static String field_f;
    static int field_g;
    static RgbSprite[] field_j;
    int statusCode;
    static String field_i;
    boolean success;
    String message;
    static PlatformTaskDispatcher field_k;
    String[] suggestions;

    final static void updateDisplayNameSuggestions(byte param0, String[] param1) {
        RuntimeException var2 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -112) {
            return;
          }
          if (RegistrationAndIntegerParsing.field_d != null) {
            RegistrationAndIntegerParsing.field_d.field_J.setNameSuggestions(param1, (byte) -118);
          }
          if (null == RegistrationAgreementPane.field_M) {
            return;
          }
          RegistrationAgreementPane.field_M.field_I.setNameSuggestions(param1, (byte) 127);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_10_0 = var2;
          stackIn_10_1 = new StringBuilder().append("jj.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(')').toString());
        }
    }

    final static double squaredWorldDistance(WorldObject param0, int param1, WorldObject param2) {
        double var3_double = 0.0;
        RuntimeException var3 = null;
        double var5 = 0.0;
        double stackIn_3_0 = 0.0;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var3_double = (double)(-param2.field_j.field_e) + ((double)param0.field_j.field_e + param0.field_l.field_f) - param2.field_l.field_f;
          var5 = (double)(-param2.field_j.field_g) + ((double)param0.field_j.field_g + param0.field_l.field_a) - param2.field_l.field_a;
          if (param1 != 1) {
            field_d = (ProgressMessageDialog) null;
          }
          stackIn_3_0 = var5 * var5 + var3_double * var3_double;
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("jj.C(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          stackIn_9_1 = ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final static void replaceEntityWithExplosion(int param0, WorldEntity param1) {
        try {
          if (PendingByteArrayRead.field_l == 1 &&
            ArchiveNetworkClient.tryAcquireSoundEffectCooldown((byte) 90)) {
            RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[17], 100, EncodedNameCredentials.field_i / 2);
          }
          AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_c = (double)(int)(Math.random() * 256.0);
          AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_j.copyCoordinatesFrom((byte) 46, param1.field_j);
          AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_l.copyFrom(param1.field_l, -28860);
          AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_e = 0;
          AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_h = 1;
          AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c].field_i = 12;
          LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
          CredentialPayloadWriter.applyNearbyPlayerKnockback((byte) 64, param1);
          LogoMeshMaterial.spawnRadialEffects(-1, param1.field_j, true, param0, param1.field_l, 31);
          param1.field_i = -1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "jj.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        int var1 = -8 % ((86 - param0) / 32);
        field_j = null;
        field_h = null;
        field_i = null;
        field_f = null;
        field_k = null;
        field_d = null;
    }

    AccountServiceResult(boolean param0) {
        this.success = param0 ? true : false;
    }

    static {
        field_g = 0;
        field_f = "Weapons will have no effect against that monster. I might be able to find another way to kill it...";
        field_i = "Logging in...";
        field_h = "The lift should be active now.";
    }
}
