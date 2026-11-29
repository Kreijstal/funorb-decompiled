/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatParameterType {
    static SoundCache field_e;
    int field_c;
    static FieldValidationStatus field_d;
    int field_b;
    static RgbSprite field_a;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void updateAmbientSoundLoops(int param0, WorldEntity param1, int param2) {
        int var4 = 0;
        AmbientSoundLoop[] var3 = null;
        AmbientSoundLoop var5 = null;
        int var6 = 0;
        WorldEntity var7 = null;
        AmbientSoundLoop[] var8 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        var6 = HostileSpawn.field_I ? 1 : 0;
        try {
          if (param2 != 18459) {
            var7 = (WorldEntity) null;
            QuickChatParameterType.updateAmbientSoundLoops(78, (WorldEntity) null, -25);
          }
          var8 = DirectByteStorage.field_g;
          var3 = var8;
          for (var4 = 0; var4 < var8.length; var4++) {
            var5 = var8[var4];
            var5.updateTargetVolume(param0, 576, param1);
            var5.updateLoopPlayback(61);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("nd.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_d = null;
        field_a = null;
        if (param0 != 30401) {
          field_d = (FieldValidationStatus) null;
        }
    }

    final static EmailAvailabilityRequest getOrStartEmailAvailabilityRequest(int param0, String param1) {
        RuntimeException var2 = null;
        EmailAvailabilityRequest stackIn_6_0 = null;
        EmailAvailabilityRequest stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (KerrusDebriefAndSceneryResources.field_a.isComplete((byte) -16) &&
            !param1.equals(KerrusDebriefAndSceneryResources.field_a.getEmailAddress((byte) -34))) {
            KerrusDebriefAndSceneryResources.field_a = StandardContentDialog.createEmailAvailabilityRequest(false, param1);
          }
          if (param0 == 3888) {
            stackIn_8_0 = KerrusDebriefAndSceneryResources.field_a;
            return stackIn_8_0;
          }
          stackIn_6_0 = (EmailAvailabilityRequest) null;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_11_0 = var2;
          stackIn_11_1 = new StringBuilder().append("nd.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    QuickChatParameterType(int param0, int param1, int param2, int param3) {
        this.field_b = param3;
        this.field_c = param0;
    }

    static {
        field_d = new FieldValidationStatus();
    }
}
