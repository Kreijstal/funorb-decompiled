/*
 * Decompiled by CFR-JS 0.4.0.
 */
abstract class ByteStorage {
    static PacketBuffer field_c;
    static boolean field_g;
    static volatile int field_f;
    static boolean field_e;
    static String field_d;
    static int[] field_a;
    static String field_b;

    abstract void setBytes(byte param0, byte[] param1);

    public static void clearStaticReferences(int param0) {
        field_d = null;
        field_a = null;
        field_b = null;
        if (param0 != 0) {
          return;
        }
        field_c = null;
    }

    abstract byte[] getBytes(int param0);

    final static boolean beginAccountCreation(int param0, String param1, boolean param2, AccountRegistrationPanel param3, String param4, String param5, int param6) {
        RuntimeException var7 = null;
        AccountCreationResultPanel var8 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (PendingAccountFormState.field_a != ModalDialog.field_Q) {
            return false;
          }
          if (param0 != 30692) {
            return true;
          }
          var8 = new AccountCreationResultPanel(TunnelCamera.field_Z, param3);
          TunnelCamera.field_Z.showDialog(var8, 0);
          if (TextFieldValidator.isAppletStartupMarkerSet(109)) {
            var8.showAccountCreationConnectionFailure(param0 - 30583);
            return true;
          }
          AccountNameDecodingSupport.field_d = param2;
          NineSliceFrame.field_d = null;
          ModalDialog.field_Q = ValidatedTextField.field_fb;
          BossShip.field_Ob = param6;
          UiTheme.field_n = param4;
          EnemyFighter.field_Jb = param1;
          GameMenuDialog.field_o = param5;
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_14_0 = var7;
          stackIn_14_1 = new StringBuilder().append("qf.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param4 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',');
          if (param5 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw TextLineMetrics.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param6).append(')').toString());
        }
    }

    static {
        field_f = 0;
        field_c = new PacketBuffer(256);
        field_a = new int[8192];
        field_d = "Loading fonts";
        field_b = "You already have the charge cannon";
    }
}
