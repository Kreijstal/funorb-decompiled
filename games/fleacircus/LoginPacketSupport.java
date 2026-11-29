/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class LoginPacketSupport {
    static LoginMethodCookie field_b;
    static BeveledMenuButton field_a;
    static int field_c;

    public final String toString() {
        throw new IllegalStateException();
    }

    final static void resendPendingAchievementUnlocks(int param0, int param1) {
        IntrusiveNode var2 = null;
        int var3 = 0;
        AchievementUnlockRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        var3 = fleas.field_A ? 1 : 0;
        try {
          if (param0 != -29250) {
            field_c = -7;
          }
          var4 = (AchievementUnlockRequest) (SecondaryNodeQueue.field_e.beginForward((byte) 47));
          while (var4 != null) {
            KeyboardSnapshotSupport.writeAchievementUnlockRequest(param1, var4, param0 + 29251);
            var4 = (AchievementUnlockRequest) (SecondaryNodeQueue.field_e.nextForward((byte) -105));
          }
          var2 = EmailLoginCredentials.field_i.beginForward((byte) 47);
          while (var2 != null) {
            AwardListRequests.writeAwardListRequest(param1, 1);
            var2 = EmailLoginCredentials.field_i.nextForward((byte) -105);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) var2_ref), "wd.D(" + param0 + ',' + param1 + ')');
        }
    }

    final static void writeLoginHandshakePacket(boolean param0, int param1, LoginCredentials param2, int param3, boolean param4) {
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        int var7 = 0;
        String var8 = null;
        try {
          GouraudSpanRenderer.field_a[0] = ResizableModalDialog.field_R.nextInt();
          GouraudSpanRenderer.field_a[1] = ResizableModalDialog.field_R.nextInt();
          GouraudSpanRenderer.field_a[2] = (int)(LoginTimingState.field_a >> 32);
          LoginBufferState.field_i.position = 0;
          GouraudSpanRenderer.field_a[3] = (int)LoginTimingState.field_a;
          LoginBufferState.field_i.writeInt(GouraudSpanRenderer.field_a[0], (byte) -23);
          LoginBufferState.field_i.writeInt(GouraudSpanRenderer.field_a[1], (byte) -100);
          LoginBufferState.field_i.writeInt(GouraudSpanRenderer.field_a[2], (byte) -96);
          var5_int = 27 % ((-65 - param1) / 51);
          LoginBufferState.field_i.writeInt(GouraudSpanRenderer.field_a[3], (byte) -104);
          ArchiveConnectionState.writeClientRandomSeed(LoginBufferState.field_i, (byte) -113);
          LoginBufferState.field_i.writeShort((byte) 99, param3);
          param2.writeCredentialPayload(LoginBufferState.field_i, (byte) -100);
          OutgoingPacketState.field_b.position = 0;
          if (param0) {
            OutgoingPacketState.field_b.writeByte(-11, 18);
          } else {
            OutgoingPacketState.field_b.writeByte(-11, 16);
          }
          OutgoingPacketState.field_b.position = OutgoingPacketState.field_b.position + 2;
          var6 = OutgoingPacketState.field_b.position;
          OutgoingPacketState.field_b.writeInt(IsaacRandom.field_j, (byte) -125);
          OutgoingPacketState.field_b.writeLong(-108, EditableTextField.field_P);
          var7 = 0;
          if (ViewportSizingController.field_m) {
            var7 = var7 | 1;
          }
          if (TutorialAndNoticeDrawing.field_e) {
            var7 = var7 | 4;
          }
          if (param4) {
            var7 = var7 | 8;
          }
          if (MusicPatch.field_p != null) {
            var7 = var7 | 16;
          }
          OutgoingPacketState.field_b.writeByte(-11, var7);
          var8 = ArchiveNetworkClient.readSavedAppletSettings(0, BoundedRandomAccessFile.getApplet((byte) -75));
          if (var8 == null) {
            var8 = "";
          }
          OutgoingPacketState.field_b.writeString(116, var8);
          if (null != MusicPatch.field_p) {
            OutgoingPacketState.field_b.writePrefixedString(MusicPatch.field_p, (byte) -87);
          }
          CachedArchiveSource.writeEncryptedLoginPayload(LoginRsaModulus.field_c, -111, LoginBufferState.field_i, OutgoingPacketState.field_b, MusicPatchEnvelope.field_k);
          OutgoingPacketState.field_b.backpatchShortLength((byte) 119, -var6 + OutgoingPacketState.field_b.position);
          SingleChildWidgetContainer.flushOutgoingGamePackets((byte) 41, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_21_0 = var5;
          stackIn_21_1 = new StringBuilder().append("wd.B(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw GameAppletSupport.wrapClientException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearLoginPacketSupportReferences(boolean param0) {
        if (param0) {
          LoginPacketSupport.formatCookieExpiryDate((byte) -2, -36L);
          field_a = null;
          field_b = null;
          return;
        }
        field_a = null;
        field_b = null;
    }

    final static String formatCookieExpiryDate(byte param0, long param1) {
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        ClientShutdownSupport.field_c.setTime(new Date(param1));
        int var3 = ClientShutdownSupport.field_c.get(7);
        if (param0 <= -7) {
          var4 = ClientShutdownSupport.field_c.get(5);
          var5 = ClientShutdownSupport.field_c.get(2);
          var6 = ClientShutdownSupport.field_c.get(1);
          var7 = ClientShutdownSupport.field_c.get(11);
          var8 = ClientShutdownSupport.field_c.get(12);
          var9 = ClientShutdownSupport.field_c.get(13);
          return CrossfadingMidiPcmStream.field_m[-1 + var3] + ", " + var4 / 10 + var4 % 10 + "-" + RadialSelectorWidget.field_P[var5] + "-" + var6 + " " + var7 / 10 + var7 % 10 + ":" + var8 / 10 + var8 % 10 + ":" + var9 / 10 + var9 % 10 + " GMT";
        }
        return (String) null;
    }

    static {
        field_b = new LoginMethodCookie("usename");
    }
}
