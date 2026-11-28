/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ClientClock {
    static int field_b;
    static int field_c;
    static boolean field_a;

    final synchronized static long correctedCurrentTimeMillis(int param0) {
        int var3 = 0;
        long var1 = System.currentTimeMillis();
        int var3Lifetime1;
        if (var1 >= LoginCredentialsFactory.field_g) {
          var3 = 26 % ((26 - param0) / 45);
          LoginCredentialsFactory.field_g = var1;
          return var1 + SocketArchiveNetworkClient.field_n;
        }
        SocketArchiveNetworkClient.field_n = SocketArchiveNetworkClient.field_n + (-var1 + LoginCredentialsFactory.field_g);
        var3Lifetime1 = 26 % ((26 - param0) / 45);
        LoginCredentialsFactory.field_g = var1;
        return var1 + SocketArchiveNetworkClient.field_n;
    }

    final static Boolean consumeLoginResponseFlag(int param0) {
        Boolean var1 = null;
        Boolean var1Lifetime1;
        if (param0 != 1) {
          ClientClock.correctedCurrentTimeMillis(-89);
          var1 = UiWidget.field_p;
          UiWidget.field_p = null;
          return var1;
        }
        var1Lifetime1 = UiWidget.field_p;
        UiWidget.field_p = null;
        return var1Lifetime1;
    }

    final static ResourceArchive openStandardResourceArchive(byte param0, int param1) {
        if (param0 == -76) {
          return DelayedIncomingPacket.openCachedResourceArchive(false, (byte) -95, false, param1, true, 1);
        }
        field_b = 107;
        return DelayedIncomingPacket.openCachedResourceArchive(false, (byte) -95, false, param1, true, 1);
    }

    static {
        field_c = 0;
    }
}
