/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ByteArrayPoolSupport {
    private static String field_z;

    final synchronized static byte[] acquireByteArray(int param0, int param1) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        byte[][] fieldTemp$2 = null;
        int fieldTemp$3 = 0;
        int var3 = 0;
        int dupTemp$4 = 0;
        byte[][] arrayValue$5 = null;
        int var2;
        byte[] var3_ref_byte__;
        byte[] var4;
        byte[] var3_ref_byte__Lifetime1;
        byte[] var3_ref_byte__Lifetime2;
        var2 = 100 % ((10 - param0) / 54);
        if (param1 == 100 &&
          FullscreenAndAccountMessages.field_c > 0) {
          fieldTemp$0 = FullscreenAndAccountMessages.field_c - 1;
          FullscreenAndAccountMessages.field_c = FullscreenAndAccountMessages.field_c - 1;
          var3_ref_byte__ = IncomingPacketState.field_b[fieldTemp$0];
          IncomingPacketState.field_b[FullscreenAndAccountMessages.field_c] = null;
          return var3_ref_byte__;
        }
        if (5000 == param1 &&
          0 < ReflectionCheckRequest.field_h) {
          fieldTemp$1 = ReflectionCheckRequest.field_h - 1;
          ReflectionCheckRequest.field_h = ReflectionCheckRequest.field_h - 1;
          var3_ref_byte__Lifetime1 = SpriteTextureProvider.field_b[fieldTemp$1];
          SpriteTextureProvider.field_b[ReflectionCheckRequest.field_h] = null;
          return var3_ref_byte__Lifetime1;
        }
        if (30000 == param1 &&
          LoginMethodPreference.field_c > 0) {
          fieldTemp$2 = ArchiveFactoryAndRenderBuffers.field_c;
          fieldTemp$3 = LoginMethodPreference.field_c - 1;
          LoginMethodPreference.field_c = LoginMethodPreference.field_c - 1;
          var3_ref_byte__Lifetime2 = fieldTemp$2[fieldTemp$3];
          ArchiveFactoryAndRenderBuffers.field_c[LoginMethodPreference.field_c] = null;
          return var3_ref_byte__Lifetime2;
        }
        if (null != DialogMessagePane.field_H) {
          for (var3 = 0; var3 < ReflectionCheckRequest.field_q.length; var3++) {
            if (param1 == ReflectionCheckRequest.field_q[var3] &&
              ValidationResultCode.field_f[var3] > 0) {
              dupTemp$4 = ValidationResultCode.field_f[var3] - 1;
              arrayValue$5 = DialogMessagePane.field_H[var3];
              ValidationResultCode.field_f[var3] = dupTemp$4;
              var4 = arrayValue$5[dupTemp$4];
              DialogMessagePane.field_H[var3][ValidationResultCode.field_f[var3]] = null;
              return var4;
            }
          }
        }
        return new byte[param1];
    }

    static {
        field_z = "nh.A(";
    }
}
