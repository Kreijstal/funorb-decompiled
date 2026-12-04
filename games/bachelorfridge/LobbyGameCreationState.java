/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LobbyGameCreationState {
    static FullscreenNoticeType field_b;
    static int field_a;

    public static void releaseStatics(int param0) {
        field_b = null;
        if (param0 > -73) {
          field_b = (FullscreenNoticeType) null;
        }
    }

    final static void sendLobbyGameCreationOptions(int param0, int param1, int param2, int param3, boolean param4, byte[] param5) {
        BitPacketBuffer var6 = null;
        int var7 = 0;
        int var9 = 0;
        try {
          var6 = StandardContentDialog.field_fb;
          var6.writeCipheredByte(param3, (byte) 112);
          int var8 = 112 % ((64 - param0) / 59);
          var6.position = var6.position + 1;
          var7 = var6.position;
          var6.writeByte(4, 0);
          var6.writeByte(param1, 0);
          var9 = param2;
          if (param4) {
            var9 += 128;
          }
          var6.writeByte(var9, 0);
          var6.writeBytes(0, -105, param5.length, param5);
          var6.writeLengthByte((byte) 77, var6.position - var7);
        } catch (RuntimeException runtimeException) {
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) runtimeException), "dn.B(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + (param5 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_b = new FullscreenNoticeType();
        field_a = 0;
    }
}
