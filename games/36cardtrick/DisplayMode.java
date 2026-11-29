/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class DisplayMode {
    int field_b;
    int field_c;
    int field_d;
    int field_a;

    final static boolean a(byte param0) {
        if (param0 > -6) {
          DisplayMode.a(122, false);
          return RegistrationAgreementPane.isAppletStartupMarkerSet(PasswordValidator.g(-122), (byte) -98);
        }
        return RegistrationAgreementPane.isAppletStartupMarkerSet(PasswordValidator.g(-122), (byte) -98);
    }

    final static boolean a(int param0, boolean param1) {
        try {
          long dupTemp$1 = 0L;
          IOException var2 = null;
          BitPacketBuffer var4 = null;
          BitPacketBuffer var5 = null;
          int stackIn_13_0 = 0;
          Throwable decompiledCaughtException = null;
          if (null == LoginCredentialType.field_c) {
            LoginCredentialType.field_c = DialogTransitionPhase.field_b.requestDirectSocket(PasswordValidator.field_k, (byte) -108, MouseInputHandler.field_e);
          }
          if (param0 <= 47) {
            return true;
          }
          if (0 == LoginCredentialType.field_c.status) {
            return false;
          }
          dupTemp$1 = id.correctedCurrentTimeMillis(94);
          CheckboxWidget.field_E = dupTemp$1;
          IndexedSpriteState.field_a = dupTemp$1;
          if (LoginCredentialType.field_c.status != 1) {
            ra.field_b = ProgressDialog.field_fb;
          } else {
            try {
              GameConnectionState.field_j = new BufferedSocket((java.net.Socket) (LoginCredentialType.field_c.result), DialogTransitionPhase.field_b);
              var4 = EmailFormatValidator.field_j;
              var5 = var4;
              NetworkArchiveRequest.field_r.position = 0;
              var5.position = 0;
              stackIn_13_0 = (param1) ? -2 : -1;
              ni.field_d = stackIn_13_0;
              SectorCacheStore.field_f = stackIn_13_0;
              sb.field_a = stackIn_13_0;
              ra.field_b = ByteArrayStore.field_a;
              nf.a(NetworkArchiveRequest.field_r, false, MouseInputHandler.field_d, AwtRasterBuffer.field_g, InheritableRenderProperties.field_t);
              LoginCredentialType.a((byte) -36, -1);
            } catch (java.io.IOException decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2 = (IOException) (Object) decompiledCaughtException;
              ra.field_b = ProgressDialog.field_fb;
              LoginCredentialType.field_c = null;
              return true;
            }
          }
          LoginCredentialType.field_c = null;
          return true;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
    }
}
