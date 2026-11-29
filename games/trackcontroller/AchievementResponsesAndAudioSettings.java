/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AchievementResponsesAndAudioSettings {
    static int[][] field_c;
    static int field_b;
    static String field_a;

    final static void writeByteArrayRequestPacket(int param0, byte param1, PendingByteArrayWrite param2) {
        BitPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = LevelView.field_C;
          var6.writeCipheredByte(param0, 7);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(1, (byte) -75);
          if (param2.field_l == null) {
            var6.writeByte(0, (byte) -81);
          } else {
            var6.writeByte(param2.field_l.length, (byte) -102);
            var6.writeBytes(param2.field_l.length, 96, 0, param2.field_l);
          }
          var6.appendCrc32(var4, false);
          var6.position = var6.position - 4;
          param2.field_n = var6.readInt((byte) 113);
          int var5 = -14 / ((param1 + 66) / 49);
          var6.backpatchByteLength(true, -var4 + var6.position);
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "kc.D(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final static void handleAchievementResponsePacket(int param0) {
        int var7 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int[] var3 = null;
        int[] var4 = null;
        BitPacketBuffer var5 = null;
        int var6 = 0;
        int var8 = 0;
        int[] var9 = null;
        int[] var10 = null;
        PendingAchievementSubmission var11 = null;
        BitPacketBuffer var12 = null;
        int[] var13 = null;
        PendingAchievementQuery var14 = null;
        PendingAchievementQuery var15 = null;
        int[] var16 = null;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          if (param0 > -83) {
            field_c = (int[][]) null;
          }
          var12 = HyperlinkRenderer.field_a;
          var2 = var12.readUnsignedByte(16383);
          if (var2 == 0) {
            var10 = DialogMessagePane.newAchievementValueArray(false);
            var16 = var10;
            var13 = var16;
            var3 = var13;
            var9 = var10;
            var4 = var9;
            var5 = var12;
            var6 = ((PacketBuffer) ((Object) var5)).readUnsignedByte(16383);
            for (var7 = 0; var6 > var7; var7++) {
              var9[var7] = ((PacketBuffer) ((Object) var5)).readInt((byte) 113);
            }
            var14 = (PendingAchievementQuery) (ByteStorage.field_b.first(2));
            if (var14 == null) {
              GameKeyHandler.closeGameSocket((byte) 116);
              return;
            }
            var14.field_m = var16[0];
            var14.field_k = var3;
            var14.field_j = true;
            var14.unlink(-67);
            return;
          }
          if (var2 == 1) {
            var11 = (PendingAchievementSubmission) (LoginCredentials.field_b.first(2));
            if (var11 != null) {
              var11.unlink(-77);
              return;
            }
            GameKeyHandler.closeGameSocket((byte) 114);
            return;
          }
          if (var2 != 2) {
            WeightedObjectCache.reportClientError((Throwable) null, 0, "A1: " + SoundCache.formatInboundPacketDebug(96));
            GameKeyHandler.closeGameSocket((byte) 120);
            return;
          }
          var15 = (PendingAchievementQuery) (ByteStorage.field_b.first(2));
          if (var15 == null) {
            GameKeyHandler.closeGameSocket((byte) 125);
            return;
          }
          var15.field_k = DialogMessagePane.newAchievementValueArray(false);
          var15.field_m = var15.field_k[0];
          var15.field_j = true;
          var15.unlink(-54);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "kc.B(" + param0 + ')');
        }
    }

    public static void clearStaticReferences(int param0) {
        field_c = (int[][]) null;
        field_a = null;
        if (param0 != 2) {
          field_a = (String) null;
        }
    }

    final static void writeAppletSessionCookie(java.applet.Applet param0, int param1, String param2) {
        try {
          String var3 = null;
          String var5 = null;
          String var4 = null;
          String var5Lifetime1;
          String var5Lifetime2;
          String var5Lifetime3;
          String var5Lifetime4;
          try {
            LabeledWidgetContainer.field_P = param2;
            try {
              var3 = param0.getParameter("cookieprefix");
              var5 = var3;
              var5Lifetime1 = var3;
              var4 = param0.getParameter("cookiehost");
              var5Lifetime2 = var4;
              var5Lifetime3 = var4;
              var5Lifetime4 = var3 + "session=" + param2 + "; version=1; path=/; domain=" + var4;
              if (param2.length() == 0) {
                var5Lifetime4 = var5Lifetime4 + "; Expires=Thu, 01-Jan-1970 00:00:00 GMT; Max-Age=0";
              }
              if (param1 != 1263) {
                AchievementResponsesAndAudioSettings.handleAchievementResponsePacket(-38);
              }
              JavaScriptBridge.evaluate(param0, "document.cookie=\"" + var5Lifetime4 + "\"", -24531);
            } catch (Throwable throwable) {
            }
            SecondaryNodeDeque.updateBrowserNavigationLinks(param0, (byte) -128);
          } catch (RuntimeException runtimeException) {
            throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "kc.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    static {
        field_b = 256;
        field_a = "Orb points: <%0>";
    }
}
