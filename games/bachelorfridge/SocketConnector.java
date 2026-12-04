/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    static IntrusiveDeque field_d;
    String host;
    int port;
    static String field_c;

    final static Sprite[] createBeveledFramePreset(int param0, int param1, int param2, int param3, int param4) {
        if (param2 == 3) {
          return LobbyInvitationMessages.createBeveledFrameSprites(3, 5, param3, param1, 1, param4, 1, param0, 1);
        }
        field_c = (String) null;
        return LobbyInvitationMessages.createBeveledFrameSprites(3, 5, param3, param1, 1, param4, 1, param0, 1);
    }

    abstract java.net.Socket openSocket(byte param0) throws IOException;

    public static void releaseStatics(int param0) {
        field_c = null;
        if (param0 != 1) {
          field_d = (IntrusiveDeque) null;
          field_d = null;
          return;
        }
        field_d = null;
    }

    final static int getEffectsBufferDurationMillis(int param0) {
        if (param0 != 1) {
          return 75;
        }
        return SauceOfFlameSpecial.field_p;
    }

    final java.net.Socket openDirectSocket(int param0) throws IOException {
        if (param0 == 3332) {
          return new java.net.Socket(this.host, this.port);
        }
        SocketConnector.getEffectsBufferDurationMillis(-5);
        return new java.net.Socket(this.host, this.port);
    }

    static {
        field_c = "Creating your account";
        field_d = new IntrusiveDeque();
    }
}
