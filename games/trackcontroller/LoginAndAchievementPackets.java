/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginAndAchievementPackets {
    static String field_f;
    static char field_d;
    static int[] keyQueue;
    static String field_c;
    static double field_a;
    static GameServiceMode field_e;

    final static void writeLoginPacket(LoginCredentials param0, int param1, boolean param2, int param3, boolean param4) {
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          LeaderboardAndDisplayNameSupport.field_a[0] = Cp1252AndAccountSupport.field_c.nextInt();
          LeaderboardAndDisplayNameSupport.field_a[1] = Cp1252AndAccountSupport.field_c.nextInt();
          LeaderboardAndDisplayNameSupport.field_a[3] = (int)MouseWheelInput.field_d;
          LeaderboardAndDisplayNameSupport.field_a[2] = (int)(MouseWheelInput.field_d >> 32);
          PasswordValidator.field_p.position = 0;
          PasswordValidator.field_p.writeInt(false, LeaderboardAndDisplayNameSupport.field_a[0]);
          PasswordValidator.field_p.writeInt(false, LeaderboardAndDisplayNameSupport.field_a[1]);
          PasswordValidator.field_p.writeInt(false, LeaderboardAndDisplayNameSupport.field_a[2]);
          PasswordValidator.field_p.writeInt(false, LeaderboardAndDisplayNameSupport.field_a[3]);
          AccountRegistrationPanel.writeClientRandomSeed(PasswordValidator.field_p, (byte) -69);
          PasswordValidator.field_p.writeShort(param1, (byte) -124);
          param0.writeCredentials((byte) -6, PasswordValidator.field_p);
          LevelView.field_C.position = 0;
          if (!param2) {
            LevelView.field_C.writeByte(16, (byte) -96);
          } else {
            LevelView.field_C.writeByte(18, (byte) -105);
          }
          LevelView.field_C.position = LevelView.field_C.position + 2;
          var5_int = LevelView.field_C.position;
          LevelView.field_C.writeInt(false, ContentTransitionDialog.field_Z);
          LevelView.field_C.writeLong(PrimaryAudioOutputState.field_a, 2147483647);
          var6 = 0;
          if (PackedTrackCellDirection.field_i) {
            var6 = var6 | 1;
          }
          if (FullscreenNoticeType.field_c) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (GameKeyboardAndMusicState.field_a != null) {
            var6 = var6 | 16;
          }
          LevelView.field_C.writeByte(var6, (byte) -77);
          var7 = AppletSettingsAndProjectionState.readSavedAppletSettings(CachedArchiveSource.getActiveApplet((byte) 77), -22004);
          if (var7 == null) {
            var7 = "";
          }
          LevelView.field_C.writeString((byte) -57, var7);
          if (null != GameKeyboardAndMusicState.field_a) {
            LevelView.field_C.writePrefixedString(GameKeyboardAndMusicState.field_a, 126);
          }
          NodeHashTableIterator.writeEncryptedCredentialPayload(EmailLoginCredentials.field_d, LevelView.field_C, DraggableWidgetContainer.field_N, ~param3, PasswordValidator.field_p);
          LevelView.field_C.backpatchShortLength(LevelView.field_C.position - var5_int, (byte) -96);
          MovingBlock.flushPendingGamePackets(param3, -1);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_22_0 = var5;
          stackIn_22_1 = new StringBuilder().append("md.B(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    final static void writeAchievementSubmissionPacket(int param0, PendingAchievementSubmission param1, int param2) {
        BitPacketBuffer var6 = null;
        int var5 = 0;
        try {
          var6 = LevelView.field_C;
          var6.writeCipheredByte(param0, 7);
          int var4 = 81 / ((-12 - param2) / 48);
          var6.position = var6.position + 1;
          var5 = var6.position;
          var6.writeByte(1, (byte) -87);
          var6.writeByte(param1.field_j, (byte) -91);
          var6.writeByte(param1.field_k, (byte) -77);
          var6.writeInt(false, param1.field_i);
          var6.writeInt(false, param1.field_n);
          var6.writeInt(false, param1.field_l);
          var6.writeInt(false, param1.field_o);
          var6.appendCrc32(var5, false);
          var6.backpatchByteLength(true, -var5 + var6.position);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "md.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    public static void clearLoginPacketReferences(boolean param0) {
        field_f = null;
        field_e = null;
        keyQueue = null;
        field_c = null;
        if (param0) {
          LoginCredentials var2 = (LoginCredentials) null;
          LoginAndAchievementPackets.writeLoginPacket((LoginCredentials) null, -5, false, 89, true);
        }
    }

    static {
        keyQueue = new int[128];
        field_c = "To Customer Support";
        field_f = "Create a free Account";
        field_a = Math.atan2(1.0, 0.0);
        field_e = new GameServiceMode();
    }
}
