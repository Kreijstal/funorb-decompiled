/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ProgressPacketAndFixedPointSupport {
    static int[] field_a;
    static String field_b;
    static String field_d;
    static String field_c;

    public static void clearProgressPacketStatics(boolean param0) {
        field_c = null;
        field_d = null;
        field_a = null;
        field_b = null;
        if (!param0) {
          ProgressLoadRequest var2 = (ProgressLoadRequest) null;
          ProgressPacketAndFixedPointSupport.writeProgressRequestPacket(34, 120, (ProgressLoadRequest) null);
        }
    }

    final static int multiplyFixedPoint16(boolean param0, int param1, int param2) {
        int var5 = 0;
        int var6 = 0;
        int var3 = param1 >> 16;
        int var4 = 65535 & param1;
        int var5Lifetime1;
        int var6Lifetime1;
        if (!param0) {
          var5 = param2 >> 16;
          var6 = 65535 & param2;
          return var4 * var5 + (var3 * param2 + (var6 * var4 >> 16));
        }
        field_c = (String) null;
        var5Lifetime1 = param2 >> 16;
        var6Lifetime1 = 65535 & param2;
        return var4 * var5Lifetime1 + (var3 * param2 + (var6Lifetime1 * var4 >> 16));
    }

    final static boolean isClientAndArchiveStartupReady(int param0) {
        if (param0 != 13) {
          ProgressPacketAndFixedPointSupport.writeInitialProgressMarkerPacket(4, -20);
          if (ClientDisplaySupport.field_b < 10) {
            return false;
          }
          if (SocketConnector.field_f >= 13) {
            return true;
          }
          return false;
        }
        if (ClientDisplaySupport.field_b < 10) {
          return false;
        }
        if (SocketConnector.field_f >= 13) {
          return true;
        }
        return false;
    }

    final static void writeProgressRequestPacket(int param0, int param1, ProgressLoadRequest param2) {
        BitPacketBuffer var3 = null;
        if (param1 > -15) {
          return;
        }
        try {
          var3 = WhirlpoolHasher.field_p;
          var3.writeCipheredByte(param0, -18392);
          var3.writeByte(2, (byte) -126);
          var3.writeByte(0, (byte) -128);
          var3.writeByte(param2.field_h, (byte) -127);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "bj.C(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void writeInitialProgressMarkerPacket(int param0, int param1) {
        BitPacketBuffer var2 = WhirlpoolHasher.field_p;
        var2.writeCipheredByte(param1, -18392);
        var2.writeByte(1, (byte) -117);
        var2.writeByte(2, (byte) -115);
        if (param0 == 2591) {
          return;
        }
        ProgressPacketAndFixedPointSupport.writeInitialProgressMarkerPacket(-75, -48);
    }

    static {
        field_b = "Press any key to continue";
        field_d = "Orb coins: <%0>";
        field_c = "Enter the name you'd prefer. This is the name displayed to other players.";
    }
}
