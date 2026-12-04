/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ChatPacketAndOverlaySupport extends KeyboardAndQuickChatResources {
    static LevelRenderer field_l;
    static int[] field_o;
    static int field_n;
    static int[] field_p;
    static String field_m;

    final static UiPanel getLobbyRoomListContent(byte param0) {
        if (param0 <= 90) {
          field_l = (LevelRenderer) null;
          return CachedArchiveSource.field_v.field_Nb;
        }
        return CachedArchiveSource.field_v.field_Nb;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_l = null;
        field_m = null;
        field_p = null;
        field_o = null;
        if (param0 < 1) {
          ChatPacketAndOverlaySupport.clearDeclaredStaticReferences(-28);
        }
    }

    final static boolean hasActiveChatOverlay(byte param0) {
        if (param0 <= 22) {
          return true;
        }
        if (ContactNamePrompt.field_Lb != null) {
          return true;
        }
        if (AnimationSkeleton.isPlayerListEditDialogOpen((byte) -120)) {
          return true;
        }
        if (WeaveTextureFilter.field_z != null) {
          return true;
        }
        if (!MenuSelectionCursor.hasActiveClientOverlay((byte) -87)) {
          return false;
        }
        return true;
    }

    final static void writeChatMessagePacket(int param0, String param1, int param2, String param3, int param4, int param5) {
        BitPacketBuffer var9 = null;
        int var7 = 0;
        try {
          var9 = LobbyRoom.field_Wb;
          BitPacketBuffer var6 = var9;
          var9.writeCipheredByte(param4, 122);
          var9.position = var9.position + 1;
          var7 = var9.position;
          int var8 = 33 % ((-45 - param2) / 39);
          var9.writeByte(param0, 108);
          if (param0 == 2) {
            var9.writeString((byte) 0, param1);
          }
          if (param3 == null) {
            var9.writeShort(param5, -1783);
          } else {
            IntrusiveDeque.writeHuffmanCompressedString(param3, 7937, var9);
          }
          var9.patchByteLength((byte) 100, -var7 + var9.position);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "tf.D(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + (param3 != null ? "{...}" : "null") + ',' + param4 + ',' + param5 + ')');
        }
    }

    static {
        field_l = null;
        field_o = new int[12];
        field_m = "Connection timed out. Please try using a different server.";
    }
}
