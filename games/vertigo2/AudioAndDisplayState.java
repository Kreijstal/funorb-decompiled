/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AudioAndDisplayState {
    static LoginMethodPreference field_a;
    static ConnectionPhase field_f;
    static int field_c;
    static boolean field_g;
    static SpriteSheetLoader field_e;
    static boolean field_b;
    static int field_d;

    final static void setMusicPlaybackVolume(int param0, byte param1) {
        AlternateAccountNameLoginRequest.field_k = param0;
        if (null != WeightedCacheEntry.field_v) {
          WeightedCacheEntry.field_v.setMasterVolume(-82, param0);
        }
        if (param1 > 121) {
          if (null != SoftwareMesh.field_n) {
            SoftwareMesh.field_n.setVolume(param0, (byte) -50);
          }
          return;
        }
    }

    final static void updateInGameLobbyAndPlayerMenus(int param0, boolean param1) {
        int stackIn_3_0;
        int stackIn_3_1;
        int stackIn_3_2;
        int stackIn_3_3;
        int stackIn_3_4;
        boolean stackIn_4_5 = false;
        int stackIn_7_6;
        boolean stackIn_7_7;
        boolean stackIn_7_8;
        int stackIn_7_9;
        int stackIn_7_10;
        boolean stackIn_9_11 = false;
        int stackIn_24_0;
        int stackIn_24_1;
        int stackIn_24_2;
        int stackIn_24_3;
        int stackIn_24_4;
        boolean stackIn_25_5 = false;
        int stackIn_28_6;
        boolean stackIn_28_7;
        boolean stackIn_28_8;
        int stackIn_28_9;
        int stackIn_28_10;
        boolean stackIn_30_11 = false;
        int stackIn_44_0;
        int stackIn_44_1;
        int stackIn_44_2;
        int stackIn_44_3;
        int stackIn_44_4;
        boolean stackIn_45_5 = false;
        int stackIn_48_6;
        boolean stackIn_48_7;
        boolean stackIn_48_8;
        int stackIn_48_9;
        int stackIn_48_10;
        boolean stackIn_50_11 = false;
        int var2;
        ByteArrayPoolSupport.tickLobbyListEntryTimeouts((byte) -59);
        if (BezierTexturePrimitive.field_j == null) {
          var2 = 0;
          stackIn_3_0 = 109;
          stackIn_3_1 = 13;
          stackIn_3_2 = var2;
          stackIn_3_3 = 11;
          stackIn_3_4 = 0;
          stackIn_4_5 = (50 >= AccountRegistrationPanel.field_M) ? false : true;
          stackIn_7_6 = 15;
          stackIn_7_7 = true;
          stackIn_7_8 = param1;
          stackIn_7_9 = QuickChatCategoryArchive.field_h;
          stackIn_7_10 = 14;
          stackIn_9_11 = (LevelRenderer.field_b) || (PacketBuffer.field_q);
          HashNoiseTextureFilter.updateLobbyInterfaceWithIntGuard(stackIn_3_0, stackIn_3_1, stackIn_3_2 != 0, stackIn_3_3, stackIn_3_4, stackIn_4_5, stackIn_7_6, stackIn_7_7, stackIn_7_8, stackIn_7_9, stackIn_7_10, stackIn_9_11);
        } else {
          if (LobbyPreviewResources.isTwoPlayerRoom(-3, BezierTexturePrimitive.field_j.field_Qb)) {
            var2 = 1;
            stackIn_44_0 = 109;
            stackIn_44_1 = 13;
            stackIn_44_2 = var2;
            stackIn_44_3 = 11;
            stackIn_44_4 = 0;
            stackIn_45_5 = (50 >= AccountRegistrationPanel.field_M) ? false : true;
            stackIn_48_6 = 15;
            stackIn_48_7 = true;
            stackIn_48_8 = param1;
            stackIn_48_9 = QuickChatCategoryArchive.field_h;
            stackIn_48_10 = 14;
            stackIn_50_11 = (LevelRenderer.field_b) || (PacketBuffer.field_q);
            HashNoiseTextureFilter.updateLobbyInterfaceWithIntGuard(stackIn_44_0, stackIn_44_1, stackIn_44_2 != 0, stackIn_44_3, stackIn_44_4, stackIn_45_5, stackIn_48_6, stackIn_48_7, stackIn_48_8, stackIn_48_9, stackIn_48_10, stackIn_50_11);
            if (AgeValidator.field_p) {
              LobbyRoom.field_Wb.writeCipheredByte(57, 123);
              AgeValidator.field_p = false;
            }
            if (param0 != 1726) {
              field_e = (SpriteSheetLoader) null;
            }
            if (!LevelCamera.field_v) {
              return;
            }
            LobbyRoom.field_Wb.writeCipheredByte(10, 122);
            LevelCamera.field_v = false;
            return;
          }
          var2 = 0;
          stackIn_24_0 = 109;
          stackIn_24_1 = 13;
          stackIn_24_2 = var2;
          stackIn_24_3 = 11;
          stackIn_24_4 = 0;
          stackIn_25_5 = (50 >= AccountRegistrationPanel.field_M) ? false : true;
          stackIn_28_6 = 15;
          stackIn_28_7 = true;
          stackIn_28_8 = param1;
          stackIn_28_9 = QuickChatCategoryArchive.field_h;
          stackIn_28_10 = 14;
          stackIn_30_11 = (LevelRenderer.field_b) || (PacketBuffer.field_q);
          HashNoiseTextureFilter.updateLobbyInterfaceWithIntGuard(stackIn_24_0, stackIn_24_1, stackIn_24_2 != 0, stackIn_24_3, stackIn_24_4, stackIn_25_5, stackIn_28_6, stackIn_28_7, stackIn_28_8, stackIn_28_9, stackIn_28_10, stackIn_30_11);
        }
        if (AgeValidator.field_p) {
          LobbyRoom.field_Wb.writeCipheredByte(57, 123);
          AgeValidator.field_p = false;
        }
        if (param0 != 1726) {
          field_e = (SpriteSheetLoader) null;
        }
        if (!LevelCamera.field_v) {
          return;
        }
        LobbyRoom.field_Wb.writeCipheredByte(10, 122);
        LevelCamera.field_v = false;
    }

    public static void clearSharedResourceReferences(byte param0) {
        field_a = null;
        field_e = null;
        field_f = null;
        if (param0 > -122) {
          AudioAndDisplayState.updateInGameLobbyAndPlayerMenus(-5, false);
        }
    }

    static {
        field_a = new LoginMethodPreference(0);
        field_f = new ConnectionPhase();
    }
}
