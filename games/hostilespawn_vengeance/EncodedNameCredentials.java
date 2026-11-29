/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

class EncodedNameCredentials extends LoginCredentials {
    static String[] field_j;
    private long field_n;
    private String field_e;
    static ResourceArchive field_m;
    static Calendar field_h;
    static MidiPcmStream field_l;
    static boolean field_o;
    static int field_k;
    static RgbSprite field_f;
    static int field_i;
    static String field_g;

    LoginCredentialKind getCredentialKind(boolean param0) {
        if (param0) {
          this.field_e = (String) null;
          return AccountSessionSnapshot.field_l;
        }
        return AccountSessionSnapshot.field_l;
    }

    public static void resetStaticState(int param0) {
        field_l = null;
        if (param0 == 64) {
          field_m = null;
          field_f = null;
          field_h = null;
          field_g = null;
          field_j = null;
          return;
        }
        field_k = -111;
        field_m = null;
        field_f = null;
        field_h = null;
        field_g = null;
        field_j = null;
    }

    EncodedNameCredentials(long param0, String param1) {
        try {
          this.field_n = param0;
          this.field_e = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "uh.<init>(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void writeCredentials(PacketBuffer param0, int param1) {
        try {
          if (param1 >= -94) {
            field_g = (String) null;
          }
          param0.writeLong(9201, this.field_n);
          param0.writeBase38Name((byte) -36, this.field_e);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "uh.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_h = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        field_i = 64;
    }
}
