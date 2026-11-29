/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BinarySubmissionAndPickupResources {
    static boolean field_h;
    static String field_f;
    static int[] field_d;
    static RgbSprite[] field_b;
    static int field_c;
    static IntrusiveDeque field_g;
    static RgbSprite field_a;
    static String field_e;

    final static AccountSessionSnapshot readChatMessage(boolean param0, boolean param1) {
        boolean stackIn_3_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_24_0 = null;
        Throwable decompiledCaughtException = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = HostileSpawn.field_I ? 1 : 0;
        var8 = AsyncUrlDownload.field_g;
        var3 = var8.readUnsignedByte(32270);
        stackIn_3_0 = (0 != (var3 & 128));
        PlanetsideMissionScript.field_k = stackIn_3_0;
        AccountServicePacketHandlers.field_b = 127 & var3;
        StartupResourceLoadTracker.field_c = var8.readUnsignedByte(32270);
        TextLineMetrics.field_c = var8.readLong(10818);
        if (!param0) {
          return (AccountSessionSnapshot) null;
        }
        if (AccountServicePacketHandlers.field_b != 2) {
          TileLightingAndSpriteDecoding.field_e = 0;
          KeyboardInput.field_c = 0;
        } else {
          KeyboardInput.field_c = var8.readUnsignedShort(8);
          TileLightingAndSpriteDecoding.field_e = var8.readUnsignedMedium(64);
        }
        stackIn_11_0 = (var8.readUnsignedByte(32270) != 1) ? 0 : 1;
        var4 = stackIn_11_0;
        TileLightingAndSpriteDecoding.field_f = var8.readString(32);
        if (var4 == 0) {
          PositionalAmbientSoundLoop.field_o = TileLightingAndSpriteDecoding.field_f;
        } else {
          PositionalAmbientSoundLoop.field_o = var8.readString(32);
        }
        if (AccountServicePacketHandlers.field_b == 1) {
          var8.readUnsignedShort(8);
          var8.readString(32);
        } else {
          if (AccountServicePacketHandlers.field_b == 4) {
            var8.readUnsignedShort(8);
            var8.readString(32);
          }
        }
        if (!param1) {
          DirectByteStorage.field_f = PlanetsideMissionScript.readHuffmanCompressedText(80, 122, var8);
          BufferedRandomAccessFile.field_b = null;
          return new AccountSessionSnapshot(param1);
        }
        var5 = var8.readUnsignedShort(8);
        try {
          var9 = MenuWidget.field_ub.getPhrase(var5, 1);
          DirectByteStorage.field_f = var9.buildDisplayTemplate((byte) -53);
          if (!PositionalAmbientSoundLoop.field_o.equals(PositionalAmbientSoundLoop.field_r)) {
            stackIn_24_0 = var9.field_w;
          } else {
            stackIn_24_0 = null;
          }
          BufferedRandomAccessFile.field_b = stackIn_24_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          PendingHighscoreLookup.reportClientError((byte) -115, "CC1", (Throwable) ((Object) var6));
          DirectByteStorage.field_f = null;
          BufferedRandomAccessFile.field_b = null;
          return new AccountSessionSnapshot(param1);
        }
        return new AccountSessionSnapshot(param1);
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_d = null;
        field_g = null;
        if (param0 == 2) {
          field_e = null;
          field_f = null;
          field_a = null;
          return;
        }
        field_e = (String) null;
        field_e = null;
        field_f = null;
        field_a = null;
    }

    final static PendingIntegerArrayRequest queueIntegerArrayRequest(int param0, int param1) {
        PendingIntegerArrayRequest var2 = new PendingIntegerArrayRequest();
        DelayedPacket.field_h.addLast(var2, 88);
        if (param1 == -2178) {
          AccountCreationResultPanel.writeIntegerArrayRequest(param1 ^ 11338, param0);
          return var2;
        }
        field_e = (String) null;
        AccountCreationResultPanel.writeIntegerArrayRequest(param1 ^ 11338, param0);
        return var2;
    }

    final static void spawnThreeShotSpread(int param0) {
        int var3 = 0;
        RuntimeException var1 = null;
        WorldEntity var2 = null;
        int var4 = 0;
        WorldObject var5 = null;
        RuntimeException decompiledCaughtException = null;
        var4 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2 = TextHotspotBounds.field_m[0];
          for (var3 = -10; var3 <= 10; var3 += 10) {
            var5 = AlphaWidgetContainer.field_F[LoginPanelAndScoreState.field_c];
            var5.field_i = 16;
            var5.field_c = var2.field_c + (double)var3;
            var5.field_j.copyCoordinatesFrom((byte) 46, var2.field_j);
            var5.field_l.copyFrom(var2.field_l, -28860);
            var5.field_e = 0;
            var5.field_l.field_f = var5.field_l.field_f - 0.5;
            var5.field_h = 0;
            var5.field_l.field_a = var5.field_l.field_a - 0.5;
            var5.field_l.offsetAlongHeading(6, (byte) 94, var5.field_c + 192.0);
            var5.field_l.offsetAlongHeading(20, (byte) 94, var5.field_c);
            LoginPanelAndScoreState.field_c = LoginPanelAndScoreState.field_c + 1;
          }
          if (param0 == 192) {
            return;
          }
          BinarySubmissionAndPickupResources.queueIntegerArrayRequest(61, -59);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) var1), "wk.B(" + param0 + ')');
        }
    }

    static {
        int var0 = 0;
        int var1 = 0;
        field_h = false;
        field_f = "Reach the lift and go down to the next level.";
        field_b = new RgbSprite[12];
        field_d = new int[255];
        for (var0 = 0; var0 < 255; var0++) {
          var1 = -384 + 3 * var0;
          if (255 < var1) {
            var1 = 255;
          }
          if (0 > var1) {
            var1 = 0;
          }
          field_d[var0] = var0 * 257 + (var1 << 16);
        }
        field_e = "Names can only contain letters, numbers, spaces and underscores";
        field_g = new IntrusiveDeque();
    }
}
