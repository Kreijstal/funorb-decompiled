/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientContextException extends RuntimeException {
    static String field_e;
    static String field_b;
    static RgbSprite field_d;
    String field_a;
    static int field_c;
    Throwable field_g;
    static String field_f;

    final static boolean markTileAndTestBlocking(int param0, byte param1) {
        int var2 = 0;
        int var2Lifetime1;
        int var2Lifetime2;
        if (AccountSessionSnapshot.field_a.field_c[param0] == 2) {
          AccountSessionSnapshot.field_a.field_e[param0] = true;
          if (0 == AccountSessionSnapshot.field_a.field_f[param0]) {
            AccountSessionSnapshot.field_a.field_f[param0] = 2;
            return true;
          }
          return true;
        }
        if (MusicPatchEnvelope.field_k) {
          MusicPatchEnvelope.field_k = AccountSessionSnapshot.field_a.field_r[param0];
          var2 = -127 / ((param1 + 72) / 38);
          AccountSessionSnapshot.field_a.field_e[param0] = true;
          AccountSessionSnapshot.field_a.field_f[param0] = 2;
          return false;
        }
        if (!AccountSessionSnapshot.field_a.field_r[param0]) {
          MusicPatchEnvelope.field_k = AccountSessionSnapshot.field_a.field_r[param0];
          var2Lifetime1 = -127 / ((param1 + 72) / 38);
          AccountSessionSnapshot.field_a.field_e[param0] = true;
          AccountSessionSnapshot.field_a.field_f[param0] = 2;
          return false;
        }
        if (ResizableModalDialog.field_Z) {
          MusicPatchEnvelope.field_k = AccountSessionSnapshot.field_a.field_r[param0];
          var2Lifetime2 = -127 / ((param1 + 72) / 38);
          AccountSessionSnapshot.field_a.field_e[param0] = true;
          AccountSessionSnapshot.field_a.field_f[param0] = 2;
          return false;
        }
        return true;
    }

    final static boolean isMarkedTileNearPlayer(byte param0, GridPoint param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -123) {
            field_f = (String) null;
          }
          stackIn_3_0 = StartupProgressAndMeshMaterials.isMarkedTileNearPlayer(param1.getClampedTileIndex(-4), param1.field_g, -115, param1.field_e);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("kc.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    ClientContextException(Throwable param0, String param1) {
        this.field_g = param0;
        this.field_a = param1;
    }

    final static boolean containsTextOrReverse(String param0, boolean param1, String param2) {
        String var3 = null;
        boolean stackIn_14_0 = false;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (!param1) {
            field_f = (String) null;
          }
          var3 = MissionCheckpointState.reverseString(param2, 127);
          if (param0.indexOf(param2) == -1 &&
            param0.indexOf(var3) == -1) {
            stackIn_14_0 = (param0.startsWith(param2)) || (param0.startsWith(var3)) || (param0.endsWith(param2)) || (param0.endsWith(var3));
            return stackIn_14_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_17_0 = var3_ref;
          stackIn_17_1 = new StringBuilder().append("kc.D(");
          if (param0 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        if (param0 >= -70) {
          return;
        }
        field_e = null;
        field_d = null;
        field_f = null;
    }

    static {
        field_e = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_b = "Find your way back to the lift.";
        field_c = 0;
        field_f = "Create a free Account";
    }
}
