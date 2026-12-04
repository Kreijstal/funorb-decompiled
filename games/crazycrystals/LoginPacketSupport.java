/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LoginPacketSupport {
    static String field_a;
    static boolean field_c;
    static String field_b;

    final static boolean containsNameOrReverseIgnoringUnderscores(int param0, String param1, String param2) {
        String var3 = null;
        boolean stackIn_7_0 = false;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3_ref = null;
        try {
          if (param0 < 14) {
            field_a = (String) null;
          }
          param2 = LastCrystalBonus.replaceCharacter((byte) 36, '_', param2, "");
          var3 = InteractiveWidget.reverseString(param2, 0);
          stackIn_7_0 = (param1.indexOf(param2) != -1) || (param1.indexOf(var3) != -1);
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("tf.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          stackIn_13_1 = ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',');
          if (param2 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(')').toString());
        }
    }

    final static void writeLoginHandshakePacket(boolean param0, byte param1, LoginCredentials param2, int param3, boolean param4) {
        RuntimeException stackIn_23_0 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        String var7 = null;
        try {
          WallTile.field_r[0] = DequeWidgetContainer.field_w.nextInt();
          WallTile.field_r[1] = DequeWidgetContainer.field_w.nextInt();
          WallTile.field_r[2] = (int)(CipherPacketBuffer.field_m >> 32);
          WallTile.field_r[3] = (int)CipherPacketBuffer.field_m;
          SectorCacheStore.field_c.position = 0;
          SectorCacheStore.field_c.writeInt(WallTile.field_r[0], -16384);
          SectorCacheStore.field_c.writeInt(WallTile.field_r[1], -16384);
          SectorCacheStore.field_c.writeInt(WallTile.field_r[2], param1 - 16459);
          SectorCacheStore.field_c.writeInt(WallTile.field_r[3], -16384);
          ClientClockSupport.appendCachedClientSeed(param1 - 51, SectorCacheStore.field_c);
          SectorCacheStore.field_c.writeShort(-161478600, param3);
          param2.writeLoginCredentials(SectorCacheStore.field_c, (byte) 124);
          HighScoreNameEntry.field_f.position = 0;
          if (!param0) {
            HighScoreNameEntry.field_f.writeByte(true, 16);
          } else {
            HighScoreNameEntry.field_f.writeByte(true, 18);
          }
          HighScoreNameEntry.field_f.position = HighScoreNameEntry.field_f.position + 2;
          var5_int = HighScoreNameEntry.field_f.position;
          HighScoreNameEntry.field_f.writeInt(TextLayout.field_g, -16384);
          HighScoreNameEntry.field_f.writeLong(LogTile.field_m, (byte) 13);
          var6 = 0;
          if (ByteStorageAndMenuSupport.field_d) {
            var6 = var6 | 1;
          }
          if (SpiderSpritesAndMenuText.field_b) {
            var6 = var6 | 4;
          }
          if (param4) {
            var6 = var6 | 8;
          }
          if (NetworkArchiveRequest.field_r != null) {
            var6 = var6 | 16;
          }
          HighScoreNameEntry.field_f.writeByte(true, var6);
          var7 = DiskArchiveRequest.readSavedAppletSettings(FirstTryBonus.getActiveApplet((byte) -20), -28697);
          if (param1 != 75) {
            field_a = (String) null;
          }
          if (var7 == null) {
            var7 = "";
          }
          HighScoreNameEntry.field_f.writeString(var7, (byte) -23);
          if (null != NetworkArchiveRequest.field_r) {
            HighScoreNameEntry.field_f.writePrefixedString(NetworkArchiveRequest.field_r, (byte) -117);
          }
          StartupRasterAndLoginSupport.appendEncryptedLoginPayload(SectorCacheStore.field_c, HighScoreNameEntry.field_f, FullscreenStatusDialog.field_S, -107, ArchiveLoadTask.field_j);
          HighScoreNameEntry.field_f.backpatchShortLength(977272835, -var5_int + HighScoreNameEntry.field_f.position);
          HighScoreTableRequest.flushGameConnectionOutput(-1, (byte) -48);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_23_0 = var5;
          stackIn_23_1 = new StringBuilder().append("tf.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_23_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 >= -6) {
          field_b = (String) null;
          field_b = null;
          return;
        }
        field_b = null;
    }

    static {
        field_b = "Last Spider";
        field_a = "Type your age in years";
    }
}
