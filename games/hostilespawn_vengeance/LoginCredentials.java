/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class LoginCredentials {
    static int field_a;
    static RgbSprite field_b;
    static int field_c;
    static int field_d;

    public static void clearSharedSprite(int param0) {
        if (param0 == 1) {
          field_b = null;
          return;
        }
        ResourceArchive var2 = (ResourceArchive) null;
        LoginCredentials.areStartupUiAssetsReady((ResourceArchive) null, (ResourceArchive) null, (ResourceArchive) null, 106);
        field_b = null;
    }

    final static boolean areStartupUiAssetsReady(ResourceArchive param0, ResourceArchive param1, ResourceArchive param2, int param3) {
        RuntimeException var4 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!param2.ensureIndexLoaded(-15879)) {
            return false;
          }
          if (!param2.tryLoadGroupByName(param3 ^ -8088, "commonui")) {
            return false;
          }
          if (param3 != 0) {
            LoginCredentials.clearSharedSprite(-34);
          }
          if (param1.ensureIndexLoaded(-15879) &&
            param1.tryLoadGroupByName(-8088, "commonui")) {
            if (param0.ensureIndexLoaded(param3 - 15879) &&
              param0.tryLoadGroupByName(-8088, "button.gif")) {
              return true;
            }
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_19_0 = var4;
          stackIn_19_1 = new StringBuilder().append("ca.K(");
          if (param0 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          stackIn_22_1 = ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(',');
          if (param1 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          stackIn_25_1 = ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',');
          if (param2 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void startScriptedPlayerSequence(double param0, int param1, double param2, boolean param3, int param4) {
        if (param3) {
          WeightedObjectCache.field_b = 0;
          MidiNoteMask.field_i = param2;
          ClientLookupTables.field_d = WeightedObjectCache.field_i;
          PacketBuffer.field_h = param0;
          DialogMessagePane.field_N = param4;
          RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[23], 100, ValidationStatusIcon.field_O);
          HostileSpawn.field_F = 1 == param1 ? true : false;
          return;
        }
        LoginCredentials.startScriptedPlayerSequence(-0.43438423387122027, 123, -0.7999001328488745, true, -39);
        WeightedObjectCache.field_b = 0;
        MidiNoteMask.field_i = param2;
        ClientLookupTables.field_d = WeightedObjectCache.field_i;
        PacketBuffer.field_h = param0;
        DialogMessagePane.field_N = param4;
        RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[23], 100, ValidationStatusIcon.field_O);
        HostileSpawn.field_F = 1 == param1 ? true : false;
    }

    abstract void writeCredentials(PacketBuffer param0, int param1);

    abstract LoginCredentialKind getCredentialKind(boolean param0);

    static {
        field_c = 0;
        field_d = 64;
    }
}
