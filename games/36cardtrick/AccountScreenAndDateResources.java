/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountScreenAndDateResources {
    static QuickChatDynamicCommand field_d;
    static String[] field_b;
    static String field_a;
    static int field_c;

    final static void openLoginDialogWithoutPrefill(boolean param0, byte param1, boolean param2) {
        LoginAndMenuTextResources.openLoginDialog((String) null, param1 ^ -1026, param0, param2);
        if (param1 != -2) {
          field_d = (QuickChatDynamicCommand) null;
        }
    }

    final static void writeClientHandshakePreamble(PacketBuffer param0, boolean param1, int param2, int param3, int param4) {
        try {
          param0.writeByte(-9469, 12);
          param0.writeShort(17, 26040);
          if (param1) {
            field_d = (QuickChatDynamicCommand) null;
          }
          param0.writeShort(param3, 26040);
          param0.writeShort(param2, 26040);
          param0.writeByte(-9469, param4);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "nf.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ')');
        }
    }

    public static void resetStaticState(int param0) {
        field_d = null;
        if (param0 != 17) {
          field_c = -8;
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    static {
        field_d = new QuickChatDynamicCommand(8, 0, 4, 1);
        field_b = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_a = "Names can only contain letters, numbers, spaces and underscores";
    }
}
