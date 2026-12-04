/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class NameAvailabilityCheck {
    private boolean field_d;
    private String field_e;
    private boolean field_c;
    static String field_a;
    static String field_b;

    final boolean isNameAvailable(byte param0) {
        if (param0 != 47) {
          this.getCheckedName(81);
        }
        return this.field_c;
    }

    final void completeNameAvailabilityCheck(int param0, boolean param1) {
        this.field_d = true;
        int var3 = -32 % ((32 - param0) / 45);
        this.field_c = param1 ? true : false;
    }

    final static void initializePlayerDeathSoundPlayers(byte param0) {
        ArchiveProgressDisplay.field_f = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(ScoreModifierTallyStep.field_e, 100, 0));
        SecondaryNodeDeque.field_d = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(AccountFormValue.field_g, 100, 0));
        if (param0 >= -95) {
          field_a = (String) null;
        }
        SocketConnector.field_a = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(DelayedIncomingPacket.field_i, 100, 0));
        CrystalTile.field_p = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(MusicPatchNode.field_h, 100, 0));
        AccountCreationResultPanel.field_mb = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(QuickChatParameterType.field_d, 100, 0));
        ValidationStatusWidget.field_M = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(PasswordValidator.field_m, 100, 0));
        SurvivalBonus.field_k = new SpatialSoundEffect(RawPcmStream.createForPlaybackRate(RockTile.field_x, 100, 0));
    }

    public static void clearStaticReferences(boolean param0) {
        field_a = null;
        field_b = null;
        if (param0) {
          ResourceArchive var2 = (ResourceArchive) null;
          NameAvailabilityCheck.loadCommonInterfaceAssets(-15, (ResourceArchive) null, (ResourceArchive) null, (ResourceArchive) null);
        }
    }

    final static void loadPlayerDeathSounds(int param0, ResourceArchive param1, ResourceArchive param2) {
        ScoreModifierTallyStep.field_e = VorbisSample.loadByName(param2, "initialset", "crushed").decodeAllToPcm();
        if (param0 != 0) {
          return;
        }
        try {
          AccountFormValue.field_g = SynthesizedSoundEffect.loadByName(param1, "initialset", "fall-into-hole").toPcmSample();
          DelayedIncomingPacket.field_i = VorbisSample.loadByName(param2, "initialset", "got-by-spider").decodeAllToPcm();
          MusicPatchNode.field_h = VorbisSample.loadByName(param2, "initialset", "blown-up").decodeAllToPcm();
          QuickChatParameterType.field_d = VorbisSample.loadByName(param2, "initialset", "electrocuted-buzz").decodeAllToPcm();
          PasswordValidator.field_m = SynthesizedSoundEffect.loadByName(param1, "initialset", "electrocuted-end").toPcmSample();
          RockTile.field_x = VorbisSample.loadByName(param2, "initialset", "explode-into-sparks").decodeAllToPcm();
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.A(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    final boolean isComplete(int param0) {
        if (param0 > -9) {
          field_a = (String) null;
        }
        return this.field_d;
    }

    final static void loadCommonInterfaceAssets(int param0, ResourceArchive param1, ResourceArchive param2, ResourceArchive param3) {
        RgbSprite var17 = null;
        IndexedSprite[] var5 = null;
        IndexedSprite[][] var6 = null;
        int[][] var19 = null;
        int[][] var16 = null;
        int[][] var7 = null;
        IndexedSprite[] var14 = null;
        int var11_int = 0;
        RgbSprite var15 = null;
        RgbSprite var18 = null;
        RgbSprite var11 = null;
        RgbSprite var12 = null;
        int var8 = 0;
        int var9 = 0;
        int var13 = CrazyCrystals.field_B;
        int var8Lifetime1;
        int var9Lifetime1;
        try {
          RadialSelectorRenderer.field_d = FullscreenNoticeType.loadNamedRgbSprites(param0 - 5, "frame_top", "commonui", param2);
          ArchiveLoadTask.field_g = FullscreenNoticeType.loadNamedRgbSprites(-1, "frame_bottom", "commonui", param2);
          PauseMenu.field_f = ArchiveRequest.loadNamedRgbSprite("jagex_logo_grey", param2, 10, "commonui");
          ValidationStatusIcon.field_B = FullscreenNoticeType.loadNamedRgbSprites(-1, "button", "commonui", param2);
          KeyboardFrameStateSupport.field_b = LevelProgressUpdate.loadNamedSpriteSet("validation", "commonui", param2, false);
          BombClearingBonus.field_i = (BitmapFont) ((Object) FontAndLevelProgressSupport.loadNamedBinaryBitmapFont(param2, "commonui", param3, "arezzo12", 17153));
          AsyncUrlDownload.field_h = (BitmapFont) ((Object) FontAndLevelProgressSupport.loadNamedBinaryBitmapFont(param2, "commonui", param3, "arezzo14", 17153));
          DelayedIncomingPacket.field_m = (BitmapFont) ((Object) FontAndLevelProgressSupport.loadNamedBinaryBitmapFont(param2, "commonui", param3, "arezzo14bold", 17153));
          var17 = new RgbSprite(param1.getFileByName(7693, "", "button.gif"), (java.awt.Component) ((Object) DialogMessagePane.field_D));
          CachedArchiveSource.loadNamedIndexedSprite(param2, "commonui", (byte) -92, "dropdown");
          var5 = SafeTile.loadNamedIndexedSprites(param2, "screen_options", "commonui", false);
          MenuControl.field_g = new IndexedSprite[param0];
          TileOverlay.field_i = new IndexedSprite[4];
          ResourceArchive.field_a = new IndexedSprite[4];
          var6 = new IndexedSprite[][]{ResourceArchive.field_a, MenuControl.field_g, TileOverlay.field_i};
          var19 = new int[4][];
          var16 = var19;
          var7 = var16;
          var7[0] = var5[0].field_i;
          for (var8 = 1; var19.length > var8; var8++) {
            var7[var8] = (int[]) ((Object) var19[0].clone());
          }
          var8Lifetime1 = var5[0].field_j[0];
          var19[2][var8Lifetime1] = 16777215;
          var19[1][var8Lifetime1] = 2394342;
          var19[3][var8Lifetime1] = 4767999;
          for (var9 = 0; var9 < 3; var9++) {
            var14 = var6[var9];
            IndexedSprite[] var10 = var14;
            for (var11_int = 0; var11_int < var14.length; var11_int++) {
              var14[var11_int] = ModalDialogHost.copyIndexedSpriteWithPalette(var19[var11_int], 120, var5[var9]);
            }
          }
          var9Lifetime1 = var17.field_u;
          RasterStateSupport.pushRasterState(false);
          var17.bindAsRenderTarget();
          SoftwareRasterizer.grayscaleRectangle(0, 0, SoftwareRasterizer.field_l, SoftwareRasterizer.field_d);
          var15 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var18 = var15;
          var18.bindAsRenderTarget();
          var17.drawOpaque(0, 0);
          var11 = new RgbSprite(var9Lifetime1, var9Lifetime1);
          var11.bindAsRenderTarget();
          var17.drawOpaque(-var17.field_l + var9Lifetime1, 0);
          var12 = new RgbSprite(var17.field_l - 2 * var9Lifetime1, var9Lifetime1);
          var12.bindAsRenderTarget();
          var17.drawOpaque(-var9Lifetime1, 0);
          QuickChatPhraseRepository.popRasterState(1);
          ValidationStatusIcon.field_B = new RgbSprite[]{var15, var12, var11};
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.H(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + (param2 != null ? "{...}" : "null") + ',' + (param3 != null ? "{...}" : "null") + ')');
        }
    }

    NameAvailabilityCheck(String param0) {
        this.field_c = false;
        this.field_d = false;
        try {
          this.field_e = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "e.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final String getCheckedName(int param0) {
        if (param0 <= 118) {
          field_b = (String) null;
        }
        return this.field_e;
    }

    static {
        field_a = "Key";
        field_b = "Log in";
    }
}
