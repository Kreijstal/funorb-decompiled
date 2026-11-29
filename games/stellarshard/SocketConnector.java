/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class SocketConnector {
    static IntrusiveDeque field_e;
    static String field_b;
    static String field_d;
    int port;
    static String field_a;
    String host;
    static String field_f;

    final static int[] createPitchYawTransform(int param0, int param1, int param2) {
        if (param0 > -110) {
          SocketConnector.clearStaticReferences((byte) 75);
        }
        int var3 = KeyCodeMap.sampleFixedPointSine(param1, 49);
        int var4 = PasswordValidator.sampleFixedPointCosine(param1, false);
        int var5 = KeyCodeMap.sampleFixedPointSine(param2, 116);
        int var6 = PasswordValidator.sampleFixedPointCosine(param2, false);
        int var7 = (int)((long)var5 * (long)var3 >> 16);
        int var8 = (int)((long)var3 * (long)var6 >> 16);
        int var9 = (int)((long)var5 * (long)var4 >> 16);
        int var10 = (int)((long)var6 * (long)var4 >> 16);
        return new int[]{0, 0, 0, var6, 0, var5, var7, var4, -var8, -var9, var3, var10};
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        if (param0 < 45) {
          return;
        }
        field_e = null;
        field_f = null;
        field_d = null;
        field_a = null;
    }

    abstract java.net.Socket openSocket(int param0) throws IOException;

    final java.net.Socket openDirectSocket(int param0) throws IOException {
        if (param0 == -28548) {
          return new java.net.Socket(this.host, this.port);
        }
        field_a = (String) null;
        return new java.net.Socket(this.host, this.port);
    }

    static {
        field_b = "Achievements";
        field_d = "members-only content";
        field_a = "Visit the Account Management section on the main site to view.";
        field_e = new IntrusiveDeque();
        field_f = "Wave gun";
    }
}
