/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginFormResources {
    static boolean field_a;
    static String[] field_d;
    static LoginPanel field_c;
    static String field_e;
    static int field_b;

    public static void clearLoginFormResources(int param0) {
        field_d = null;
        field_e = null;
        field_c = null;
        if (param0 != 3) {
          RgbSprite[] var2 = (RgbSprite[]) null;
          LoginFormResources.enterLobbyFromStartup(-114, (RgbSprite[]) null, -39, 70, 118, -53, -38, 23, -5, (BitmapFont) null, (BitmapFont) null, (RgbSprite[]) null, 94, -108);
        }
    }

    final static void enterLobbyFromStartup(int param0, RgbSprite[] param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, BitmapFont param9, BitmapFont param10, RgbSprite[] param11, int param12, int param13) {
        try {
          if (param7 != 3) {
            field_a = true;
          }
          LobbyReconnectController.returnToLobby(2);
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vk.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + param7 + ',' + param8 + ',' + (param9 != null ? "{...}" : "null") + ',' + (param10 != null ? "{...}" : "null") + ',' + (param11 != null ? "{...}" : "null") + ',' + param12 + ',' + param13 + ')');
        }
    }

    static {
        field_d = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        field_b = 3;
        field_e = "Loading music";
    }
}
