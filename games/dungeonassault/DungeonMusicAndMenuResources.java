/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DungeonMusicAndMenuResources {
    static String field_d;
    static String field_c;
    static String[] field_a;
    static int field_f;
    static String field_b;
    static ResourceArchive field_e;

    final static void updateTextButtonArtwork(MultiStateSpriteButton param0, String param1, BitmapFont param2, int param3, RgbSprite param4) {
        int var9_int = 0;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        StringBuilder stackIn_23_1 = null;
        String stackIn_24_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var5_int = 0;
        RuntimeException var5 = null;
        int var6 = 0;
        RgbSprite var7 = null;
        RgbSprite var8 = null;
        RgbSprite var9 = null;
        int var10 = 0;
        int var11 = 0;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        RgbSprite var14 = null;
        RgbSprite var15 = null;
        int var16 = 0;
        var16 = DungeonAssault.field_K;
        try {
          NormalMappedRenderTargetStack.saveRenderTarget();
          var5_int = param2.stringWidth(param1);
          var6 = param2.field_E + param2.field_H;
          var7 = new RgbSprite(var5_int, var6);
          var7.bindAsRenderTarget();
          param2.drawString(param1, 0, param2.field_H, 16760960, -1);
          var8 = ProceduralTextureGenerator.buildNoiseTexture(var5_int, var6, MasteryOrbTheme.field_c, 32, 32, 0.125);
          for (var9_int = 0; var8.field_B.length > var9_int; var9_int++) {
            if (var7.field_B[var9_int] == 0) {
              var8.field_B[var9_int] = 0;
            }
          }
          var9 = CheckboxWidget.createColoredSpriteOutline(16, var7, 16776960, (byte) -38);
          if (param3 != 13195) {
            field_c = (String) null;
          }
          var10 = -var7.field_y + param4.field_y >> 1;
          var11 = -var7.field_v + param4.field_v >> 1;
          var12 = HorizontalScrollbar.createSpriteOutlineMask((byte) -112, 4, var8);
          var13 = param4.copy();
          var13.bindAsRenderTarget();
          GrowableIntArray.drawClippedDarkeningMask(var11, var12, var10, (byte) 99);
          var8.draw(var10, var11);
          var13.makeTransparentPixelsOpaque();
          var14 = var13.copy();
          var14.bindAsRenderTarget();
          SoftwareRasterizer.fillRectangleAlpha(0, 0, param4.field_y, param4.field_v, 0, 160);
          var15 = param4.copy();
          var15.bindAsRenderTarget();
          CheckboxWidget.createColoredSpriteOutline(8, var7, 12690143, (byte) -34).drawAdditive(var10, var11, 32);
          var7.draw(var10, var11);
          var9.field_w = var9.field_w + var10;
          var9.field_A = var9.field_A + var11;
          NormalMappedRenderTargetStack.restoreRenderTarget();
          param0.setStateArtwork(var13, var9, var15, var14, 31);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_14_0 = var5;
          stackIn_14_1 = new StringBuilder().append("mi.C(");
          if (param0 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param2 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          stackIn_23_1 = ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_24_2 = "null";
          } else {
            stackIn_24_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_23_1).append(stackIn_24_2).append(')').toString());
        }
    }

    final static void setOverlayRowGeometry(int param0, int param1, int param2, int param3, int param4) {
        if (param1 == 25570) {
          MasteryOrbTheme.field_a = param4;
          HighscorePlayerNameRecord.field_g = param2;
          SavedRasterState.field_n = param0;
          RaidRankingsQueue.field_g = param3;
          return;
        }
        field_b = (String) null;
        MasteryOrbTheme.field_a = param4;
        HighscorePlayerNameRecord.field_g = param2;
        SavedRasterState.field_n = param0;
        RaidRankingsQueue.field_g = param3;
    }

    final static void loadDungeonMusicTracks(int param0) {
        SaveChangesDialog.field_w = CheckboxRenderer.loadMusicTrackWithVolume(120, 1, "da_title3");
        QueuedGameServiceRequest.field_o = CheckboxRenderer.loadMusicTrackWithVolume(170, 1, "da_intro");
        CipherPacketBuffer.field_u = CheckboxRenderer.loadMusicTrackWithVolume(150, 1, "da_highscores");
        DungeonRoomDefinitions.field_d = CheckboxRenderer.loadMusicTrackWithVolume(110, 1, "da_ingame_battle");
        if (param0 >= -48) {
          field_b = (String) null;
          RaidPresentationResources.field_Lb = CheckboxRenderer.loadMusicTrackWithVolume(180, 1, "da_ingame_stealth");
          ProgressLookupRequest.field_o = CheckboxRenderer.loadMusicTrackWithVolume(89, 1, "da_raid_win");
          ArchiveIndex.field_b = CheckboxRenderer.loadMusicTrackWithVolume(131, 1, "da_raid_lose");
          DungeonViewSettings.field_Ib = CheckboxRenderer.loadMusicTrackWithVolume(200, 1, "da_stressing_music");
          HorizontalScrollbar.field_B = CheckboxRenderer.loadMusicTrackWithVolume(100, 1, "da_defeat_monster");
          FullscreenFocusCanvas.field_b.field_A.releasePatchSampleIds(-50);
          ProxySocketConnector.field_k = null;
          return;
        }
        RaidPresentationResources.field_Lb = CheckboxRenderer.loadMusicTrackWithVolume(180, 1, "da_ingame_stealth");
        ProgressLookupRequest.field_o = CheckboxRenderer.loadMusicTrackWithVolume(89, 1, "da_raid_win");
        ArchiveIndex.field_b = CheckboxRenderer.loadMusicTrackWithVolume(131, 1, "da_raid_lose");
        DungeonViewSettings.field_Ib = CheckboxRenderer.loadMusicTrackWithVolume(200, 1, "da_stressing_music");
        HorizontalScrollbar.field_B = CheckboxRenderer.loadMusicTrackWithVolume(100, 1, "da_defeat_monster");
        FullscreenFocusCanvas.field_b.field_A.releasePatchSampleIds(-50);
        ProxySocketConnector.field_k = null;
    }

    final static void increaseMusicVolumeStep(int param0) {
        int var1 = 0;
        if (DelegatingCanvas.field_d >= 224) {
          SocketConnector.setMusicVolume(256, false);
        } else {
          var1 = DelegatingCanvas.field_d % 32;
          SocketConnector.setMusicVolume(-var1 + (DelegatingCanvas.field_d + 32), false);
        }
        if (param0 == 210041889) {
          return;
        }
        DungeonMusicAndMenuResources.setOverlayRowGeometry(44, 123, 42, -24, 87);
    }

    public static void clearStaticReferences(int param0) {
        field_e = null;
        field_a = null;
        if (param0 > -111) {
          return;
        }
        field_c = null;
        field_d = null;
        field_b = null;
    }

    static {
        field_c = "There is a bounty on this dungeon - you will be awarded <%0> Treasure if you reach the hoard room.";
        field_a = new String[]{"Ferocity", "Double <%attack> in first round of combat."};
        field_b = "Tripwire Bell";
    }
}
