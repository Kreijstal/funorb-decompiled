/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPacketWriter {
    static String field_a;

    public static void clearAccountCreationErrorText(int param0) {
        field_a = null;
        if (param0 != 0) {
          LoginCredentials var2 = (LoginCredentials) null;
          LoginPacketWriter.writeLoginPacket(1, (LoginCredentials) null, false, true, -94);
        }
    }

    final static boolean isSupportedCp1252KeyCharacter(int param0, char param1) {
        char[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        char[] var6 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Bounce.field_N;
        try {
          if (param0 != -13891) {
            field_a = (String) null;
          }
          if (param1 > 0 &&
            param1 < 128) {
            return true;
          }
          if (160 <= param1 &&
            param1 <= 255) {
            return true;
          }
          if (0 != param1) {
            var6 = LeaderboardQuery.field_j;
            var2 = var6;
            var3 = 0;
            while (var3 < var6.length) {
              var4 = var6[var3];
              if (var4 != param1) {
                var3++;
                continue;
              }
              return true;
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var2_ref), "vf.A(" + param0 + ',' + param1 + ')');
        }
    }

    final static void writeLoginPacket(int param0, LoginCredentials param1, boolean param2, boolean param3, int param4) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          TextFieldStyle.field_r[0] = ValidationStatusIcon.field_C.nextInt();
          TextFieldStyle.field_r[1] = ValidationStatusIcon.field_C.nextInt();
          TextFieldStyle.field_r[3] = (int)AccountNameFormatter.field_i;
          TextFieldStyle.field_r[2] = (int)(AccountNameFormatter.field_i >> 32);
          FullscreenDisplayMode.field_g.position = 0;
          FullscreenDisplayMode.field_g.writeInt(TextFieldStyle.field_r[0], (byte) 48);
          FullscreenDisplayMode.field_g.writeInt(TextFieldStyle.field_r[1], (byte) -105);
          FullscreenDisplayMode.field_g.writeInt(TextFieldStyle.field_r[2], (byte) 74);
          FullscreenDisplayMode.field_g.writeInt(TextFieldStyle.field_r[3], (byte) 87);
          LoginCredentialType.writeClientRandomSeed(FullscreenDisplayMode.field_g, (byte) 25);
          FullscreenDisplayMode.field_g.writeShort(-750655096, param0);
          param1.writeToPacket(false, FullscreenDisplayMode.field_g);
          ReflectionCheck.field_p.position = 0;
          if (!param2) {
            ReflectionCheck.field_p.writeByte(16, (byte) 105);
          } else {
            ReflectionCheck.field_p.writeByte(18, (byte) 58);
          }
          ReflectionCheck.field_p.position = ReflectionCheck.field_p.position + 2;
          if (param4 >= -1) {
            field_a = (String) null;
          }
          var5_int = ReflectionCheck.field_p.position;
          ReflectionCheck.field_p.writeInt(UnreadMessageState.field_f, (byte) -128);
          ReflectionCheck.field_p.writeLong(252186072, RichTextLayout.field_s);
          var6 = 0;
          if (EditableTextField.field_B) {
            var6 = var6 | 1;
          }
          if (TextFieldStyle.field_t) {
            var6 = var6 | 4;
          }
          if (param3) {
            var6 = var6 | 8;
          }
          if (LoginScreenData.field_d != null) {
            var6 = var6 | 16;
          }
          ReflectionCheck.field_p.writeByte(var6, (byte) 104);
          var7 = Bzip2State.readSavedAppletSettings(true, DiskCacheWorker.getActiveApplet(0));
          if (var7 == null) {
            var7 = "";
          }
          ReflectionCheck.field_p.writeString(-256, var7);
          if (null != LoginScreenData.field_d) {
            ReflectionCheck.field_p.writePrefixedString(LoginScreenData.field_d, (byte) -67);
          }
          AccountNameRequests.writeEncryptedCredentialPayload(NodeHashTableIterator.field_b, false, ReflectionCheck.field_p, FullscreenDisplayMode.field_g, SocialListPriority.field_a);
          ReflectionCheck.field_p.backpatchShortLength(-100, -var5_int + ReflectionCheck.field_p.position);
          ByteArrayPoolSupport.flushGamePackets(-1, true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("vf.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public final String toString() {
        throw new IllegalStateException();
    }

    static {
        field_a = "Unfortunately we are unable to create an account for you at this time.";
    }
}
