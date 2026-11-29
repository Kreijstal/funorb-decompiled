/*
 * Decompiled by CFR-JS 0.4.0.
 */
public final class MinerDisturbance extends NetworkGameClient {
    private int[] field_L;
    private boolean field_eb;
    private int field_R;
    private int field_M;
    private boolean field_Y;
    private int[] field_D;
    private int field_bb;
    private int field_T;
    private int field_cb;
    private int field_N;
    private boolean field_X;
    private int field_P;
    private int field_C;
    private int field_U;
    MinerMarket field_Q;
    boolean field_K;
    private int field_Z;
    private int field_E;
    private int field_db;
    private boolean field_O;
    private int field_G;
    private int field_I;
    private int field_W;
    private int field_F;
    private int field_H;
    private int field_S;
    private static int field_J;
    private boolean field_V;
    public static int field_ab;

    final static void drawStartupProgressBar(java.awt.Color param0, byte param1, String param2, boolean param3, int param4) {
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        Throwable decompiledCaughtException = null;
        int var5_int = 0;
        Exception var5 = null;
        RuntimeException var5_ref = null;
        java.awt.Graphics var6 = null;
        java.awt.Graphics var7 = null;
        Exception var7_ref = null;
        int var8 = 0;
        int var9 = 0;
        try {
          try {
            var5_int = -3 % ((-40 - param1) / 54);
            var6 = GameCanvasState.field_c.getGraphics();
            if (null == MouseInputHandler.field_a) {
              MouseInputHandler.field_a = new java.awt.Font("Helvetica", 1, 13);
            }
            if (param3) {
              var6.setColor(java.awt.Color.black);
              var6.fillRect(0, 0, RasterTargetSnapshot.field_x, MineMenuPage.field_a);
            }
            if (param0 == null) {
              param0 = new java.awt.Color(140, 17, 17);
            }
            try {
              if (null == DisplaySupport.field_a) {
                DisplaySupport.field_a = GameCanvasState.field_c.createImage(304, 34);
              }
              var7 = DisplaySupport.field_a.getGraphics();
              var7.setColor(param0);
              var7.drawRect(0, 0, 303, 33);
              var7.fillRect(2, 2, param4 * 3, 30);
              var7.setColor(java.awt.Color.black);
              var7.drawRect(1, 1, 301, 31);
              var7.fillRect(3 * param4 + 2, 2, -(3 * param4) + 300, 30);
              var7.setFont(MouseInputHandler.field_a);
              var7.setColor(java.awt.Color.white);
              var7.drawString(param2, (-(6 * param2.length()) + 304) / 2, 22);
              var6.drawImage(DisplaySupport.field_a, -152 + RasterTargetSnapshot.field_x / 2, -18 + MineMenuPage.field_a / 2, (java.awt.image.ImageObserver) null);
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var7_ref = (Exception) (Object) decompiledCaughtException;
              var8 = -152 + RasterTargetSnapshot.field_x / 2;
              var9 = -18 + MineMenuPage.field_a / 2;
              var6.setColor(param0);
              var6.drawRect(var8, var9, 303, 33);
              var6.fillRect(2 + var8, 2 + var9, param4 * 3, 30);
              var6.setColor(java.awt.Color.black);
              var6.drawRect(var8 + 1, var9 + 1, 301, 31);
              var6.fillRect(var8 + (2 + 3 * param4), var9 + 2, 300 - 3 * param4, 30);
              var6.setFont(MouseInputHandler.field_a);
              var6.setColor(java.awt.Color.white);
              var6.drawString(param2, var8 + (304 - 6 * param2.length()) / 2, 22 + var9);
            }
            if (null != CanvasSupport.field_c) {
              var6.setFont(MouseInputHandler.field_a);
              var6.setColor(java.awt.Color.white);
              var6.drawString(CanvasSupport.field_c, RasterTargetSnapshot.field_x / 2 - CanvasSupport.field_c.length() * 6 / 2, MineMenuPage.field_a / 2 - 26);
            }
          } catch (java.lang.Exception decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var5 = (Exception) (Object) decompiledCaughtException;
            GameCanvasState.field_c.repaint();
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter2) {
          decompiledCaughtException = decompiledCaughtParameter2;
          var5_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var5_ref;
          stackIn_27_1 = new StringBuilder().append("MinerDisturbance.BB(");
          if (param0 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    private final void recordLongestExplosionFreeStreak(int param0, byte param1) {
        try {
          BufferedSocket.field_h = 38054639 ^ param0;
          if (param1 <= 114) {
            this.applyHorizontalMinerMovement(-76);
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "MinerDisturbance.RA(" + param0 + ',' + param1 + ')');
        }
    }

    private final int getTicksSinceExplosion(int param0) {
        RuntimeException var2 = null;
        int stackIn_4_0 = 0;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != -1) {
            this.clearClientResources(-82);
          }
          stackIn_4_0 = 38054639 ^ TitleMusicAndTextSupport.field_d;
          return stackIn_4_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.BA(" + param0 + ')');
        }
    }

    final void renderClientFrame(boolean param0) {
        Object stackIn_5_0 = null;
        int stackIn_11_0 = 0;
        Object stackIn_11_1 = null;
        boolean stackIn_12_2 = false;
        boolean stackIn_46_0 = false;
        boolean stackIn_83_0 = false;
        BinaryBitmapFont stackIn_88_0;
        String stackIn_88_1;
        int stackIn_88_2;
        int stackIn_88_3;
        int stackIn_89_4;
        RuntimeException decompiledCaughtException = null;
        Object var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_ab;
        try {
          if (null == MineMenuInitialization.field_d) {
            stackIn_5_0 = GameCanvasState.field_c;
          } else {
            stackIn_5_0 = MineMenuInitialization.field_d;
          }
          var2 = stackIn_5_0;
          if (PlaceBouldersEditorTool.shouldDrawStartupFrame((byte) -125)) {
            stackIn_11_0 = 240;
            stackIn_11_1 = var2;
            if (MineMenuInitialization.field_d == null) {
              stackIn_12_2 = AppletStartupSupport.field_f;
            } else {
              stackIn_12_2 = true;
            }
            ClearFluidEditorTool.drawStartupScreenToCanvas(stackIn_11_0, (java.awt.Canvas) (stackIn_11_1), stackIn_12_2);
            return;
          }
          if (!MenuSelectionInput.field_n) {
            IsaacRandom.drawLoadingOverlayToCanvas(-752960408, (java.awt.Canvas) (var2));
            return;
          }
          if (!ConfirmedEmailAvailabilityValidator.shouldShowAccountDialog(param0) &&
            !AccountNameAvailabilityValidator.isWaitingForSavedProgress(-9202)) {
            if (AchievementPopupEntry.field_o == 0 &&
              GuestPlayConfirmationForm.field_S ||
              AchievementPopupEntry.field_o == 1 &&
              AwtRasterBuffer.field_b) {
              this.drawMineScene(48);
              if (var4 != 0) {
                SoftwareRasterizer.clearRaster();
              }
            } else {
              SoftwareRasterizer.clearRaster();
            }
            stackIn_46_0 = !(ValidatedTextField.field_V);
            CachedArchiveSource.field_p = stackIn_46_0;
            if (!ValidatedTextField.field_V &&
              ProgressRecordSubmission.isOutsideMineRun(-31391) &&
              SectorCacheStore.field_e) {
              this.drawEndGameScreen(false);
            }
            if (ValidatedTextField.field_V) {
              this.drawMineHud((byte) -110);
            }
            if (this.field_Q != null) {
              this.field_Q.drawMarketScreen(77);
            }
            ModalDialog.drawAchievementPopup((byte) -125);
            if (!MusicPatchPcmStream.field_w) {
              MineMenuRenderSupport.drawActiveMineMenu(false);
            }
            if (0 != StatefulWidgetRenderer.field_u) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 1, StatefulWidgetRenderer.field_u << 1);
            }
            boolean decompiledSharedTail0 = !(EmailLoginCredentials.isClientNoticeVisible(108));
            if (!decompiledSharedTail0) {
              NetworkArchiveRequest.drawClientNotice(14955);
              decompiledSharedTail0 = (var4 != 0);
            }
            if ((decompiledSharedTail0) &&
              (ArchiveIndex.armReconnectDelayAndCheckLoadingStage((byte) -126))) {
              if (MineMenuInitialization.field_d != null) {
                stackIn_83_0 = true;
              } else {
                stackIn_83_0 = AppletStartupSupport.field_f;
              }
              EncodedNameLoginCredentials.drawLoadingDialogBackdrop(stackIn_83_0, (byte) 120);
            }
            if (this.field_V) {
              var3 = 60;
              MineAchievementMenu.field_d.drawRightAligned("FPS: " + HighscoreAndContactSupport.field_b, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("LPS: " + WidgetStyleProperties.field_F, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("WALRUS KILLED: " + LoginCredentials.field_c, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("POINTS WITHOUT KILLING PINNIPED: " + ClientStartupSupport.field_e, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("POINTS EARNED COVERED IN OIL: " + ClientStartupSupport.field_b, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("SNOWTILES MINED: " + TextHotspotBounds.field_r, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("ICE BLOCKS CREATED: " + PlaceIronOreEditorTool.field_d, 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("PERCENT OIL FOR ACHIEVEMENT: " + 100 * IntrusiveNode.field_a / 2800 + "%", 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("CURRENTLEVEL: " + MineTile.field_u, 630, var3, 65535, -1);
              var3 += 30;
              stackIn_88_0 = MineAchievementMenu.field_d;
              stackIn_88_1 = "SECONDS FOR ERRUPTION: " + BufferedRandomAccessFile.field_h / 50;
              stackIn_88_2 = 630;
              stackIn_88_3 = var3;
              if (BufferedRandomAccessFile.field_h < 2000) {
                stackIn_89_4 = 65280;
              } else {
                stackIn_89_4 = 16711680;
              }
              ((BinaryBitmapFont) (Object) stackIn_88_0).drawRightAligned(stackIn_88_1, stackIn_88_2, stackIn_88_3, stackIn_89_4, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("ACHIVEMENT BITS: " + ClientNoticeAndMouseSupport.formatUnlockedAchievementBits((byte) -27), 630, var3, 65535, -1);
              var3 += 30;
              MineAchievementMenu.field_d.drawRightAligned("GAMEMULTI: " + MarkerSlider.getGameScoreMultiplier(false), 630, var3, 65535, -1);
            }
            if (AgeValidator.field_j >= 2) {
              PlaceFreeziumOreEditorTool.field_a.drawEditorTileCursor(-91);
              PlaceIceEditorTool.drawKeyboardShortcutOverlay((byte) -17);
            }
            LoginPanel.drawRasterToCanvas((java.awt.Canvas) (var2), 0, 0, 310);
            return;
          }
          LoadingStatusDisplay.setStartupProgress(true, LoginCredentialKind.field_f, 100.0f);
          IsaacRandom.drawLoadingOverlayToCanvas(-752960408, (java.awt.Canvas) (var2));
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "MinerDisturbance.QA(" + param0 + ')');
        }
    }

    private final boolean loadSupervolcanoAssets(byte param0) {
        int stackIn_47_0 = 0;
        int stackIn_47_1 = 0;
        int stackIn_62_0 = 0;
        int stackIn_66_0 = 0;
        int stackIn_66_1 = 0;
        int stackIn_81_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        IndexedSprite[] var2 = null;
        RuntimeException var2_ref = null;
        int[] var3 = null;
        int var3_int = 0;
        int var4 = 0;
        int var5 = 0;
        IndexedSprite[] var2Lifetime1;
        var5 = field_ab;
        try {
          if (null != MarkerSliderRenderer.field_f &&
            MarkerSliderRenderer.field_f.tryLoadGroupByName(false, "supervolcano")) {
            if (null == MineTile.field_k) {
              MineTile.field_k = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("permaice", MarkerSliderRenderer.field_f, "supervolcano", (byte) 122);
              MineTile.field_y = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedpermaice", MarkerSliderRenderer.field_f, "supervolcano", (byte) 123);
              MineTile.field_n = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedpermaice2", MarkerSliderRenderer.field_f, "supervolcano", (byte) 120);
              MineTile.field_G = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedpermaice3", MarkerSliderRenderer.field_f, "supervolcano", (byte) 116);
              return false;
            }
            if (null == MineTile.field_L) {
              MineTile.field_L = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("snow", MarkerSliderRenderer.field_f, "supervolcano", (byte) 119);
              MineTile.field_c = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedsnow", MarkerSliderRenderer.field_f, "supervolcano", (byte) 119);
              MineTile.field_C = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedsnow2", MarkerSliderRenderer.field_f, "supervolcano", (byte) 123);
              MineTile.field_g = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedsnow3", MarkerSliderRenderer.field_f, "supervolcano", (byte) 120);
              return false;
            }
            if (param0 <= 0) {
              this.loadCommonMineAssets(58);
            }
            if (null == MineTile.field_d[1]) {
              MineTile.field_d[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("rock", MarkerSliderRenderer.field_f, "supervolcano", (byte) 113);
              MineTile.field_P[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedrock", MarkerSliderRenderer.field_f, "supervolcano", (byte) 118);
              MineTile.field_R[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedrock2", MarkerSliderRenderer.field_f, "supervolcano", (byte) 115);
              MineTile.field_p[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedrock3", MarkerSliderRenderer.field_f, "supervolcano", (byte) 123);
              return false;
            }
            if (null == MineTile.field_z[0]) {
              MineTile.field_z[0] = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("snowleft", MarkerSliderRenderer.field_f, 10, "supervolcano");
              MineTile.field_z[2] = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("snowright", MarkerSliderRenderer.field_f, 10, "supervolcano");
              MineTile.field_z[1] = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("snowtop", MarkerSliderRenderer.field_f, 10, "supervolcano");
              MineTile.field_z[3] = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("snowbottom", MarkerSliderRenderer.field_f, 10, "supervolcano");
              return false;
            }
            if (null == WeightedLruCache.field_a) {
              MineTile.field_x[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("slopes", MarkerSliderRenderer.field_f, "supervolcano", (byte) 115);
              MineTile.field_j[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("sky", MarkerSliderRenderer.field_f, "supervolcano", (byte) 120);
              TitleMusicAndTextSupport.field_e = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("walrus", MarkerSliderRenderer.field_f, "supervolcano", (byte) 122);
              MineIntroAndHintSupport.field_b = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("penguin", MarkerSliderRenderer.field_f, "supervolcano", (byte) 124);
              ArchiveIndex.field_j = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("icebomb", MarkerSliderRenderer.field_f, "supervolcano", (byte) 118);
              WeightedLruCache.field_a = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("freezeexplosion", MarkerSliderRenderer.field_f, "supervolcano", (byte) 113);
              BufferedRandomAccessFile.field_k[1] = DelayedGamePacket.loadNamedRgbSprite("levelbackground", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              return false;
            }
            if (SoundEffectPlayback.field_t[1][0] == null) {
              SoundEffectPlayback.field_t[1][0] = SoftwareMesh.loadNamedIndexedSprite("supervolcano", MarkerSliderRenderer.field_f, "rankings1", (byte) -77);
              var2 = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("rankings2", "supervolcano", MarkerSliderRenderer.field_f, 1);
              ArrayBlockSupport.copyObjectRange(var2, 0, SoundEffectPlayback.field_t[1], 1, var2.length);
              var2Lifetime1 = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("rankings3", "supervolcano", MarkerSliderRenderer.field_f, 1);
              ArrayBlockSupport.copyObjectRange(var2Lifetime1, 0, SoundEffectPlayback.field_t[1], 6, var2Lifetime1.length);
              SoundEffectPlayback.field_t[1][8] = SoftwareMesh.loadNamedIndexedSprite("supervolcano", MarkerSliderRenderer.field_f, "rankings4", (byte) -77);
              SoundEffectPlayback.field_t[1][9] = SoftwareMesh.loadNamedIndexedSprite("supervolcano", MarkerSliderRenderer.field_f, "rankings5", (byte) -77);
              var3_int = 0;
              while (var3_int < SoundEffectPlayback.field_t[1].length) {
                SoundEffectPlayback.field_t[1][var3_int].encodeTransparentRuns();
                var3_int++;
                if (var5 == 0) {
                  continue;
                }
                break;
              }
              return false;
            }
            if (null == MidiNoteMask.field_o[1][8]) {
              MenuSelectionInput.field_h[1] = DelayedGamePacket.loadNamedRgbSprite("gravestone", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              ClientNoticeAndMouseSupport.field_d[1] = DelayedGamePacket.loadNamedRgbSprite("certificate_pattern", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][0] = DelayedGamePacket.loadNamedRgbSprite("certificate_topleft", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][1] = DelayedGamePacket.loadNamedRgbSprite("certificate_top", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][2] = DelayedGamePacket.loadNamedRgbSprite("certificate_topright", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][3] = DelayedGamePacket.loadNamedRgbSprite("certificate_left", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][4] = DelayedGamePacket.loadNamedRgbSprite("certificate_centre", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][5] = DelayedGamePacket.loadNamedRgbSprite("certificate_right", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][6] = DelayedGamePacket.loadNamedRgbSprite("certificate_bottomleft", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][7] = DelayedGamePacket.loadNamedRgbSprite("certificate_bottom", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              MidiNoteMask.field_o[1][8] = DelayedGamePacket.loadNamedRgbSprite("certificate_bottomright", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              return false;
            }
            if (ViewportSizingController.field_k == null) {
              ViewportSizingController.field_k = DelayedGamePacket.loadNamedRgbSprite("sub", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              ProgressRecordSubmission.field_s = DelayedGamePacket.loadNamedRgbSprite("theking", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              SecondaryNodeDequeIterator.field_b = DelayedGamePacket.loadNamedRgbSprite("obylisk", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              GrowableIntArray.field_i = DelayedGamePacket.loadNamedRgbSprite("mammoth", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              DialogTransitionStage.field_a = DelayedGamePacket.loadNamedRgbSprite("skeleton", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              AppletStartupSupport.field_b = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("miner2oily", MarkerSliderRenderer.field_f, "supervolcano", (byte) 109);
              CsvAndClientPacketSupport.field_c = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("miner_stash_oily", MarkerSliderRenderer.field_f, "supervolcano", (byte) 122);
              ProgressMessageDialog.field_tb = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("jetpack", MarkerSliderRenderer.field_f, "supervolcano", (byte) 112);
              EncodedNameLoginCredentials.field_f = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("jetpack_onfire", MarkerSliderRenderer.field_f, "supervolcano", (byte) 110);
              NetworkGameClient.field_w = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("miner_pickup_freezium", MarkerSliderRenderer.field_f, "supervolcano", (byte) 117);
              FullscreenFrameDisposer.field_c = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("miner_pickup_freezium_oily", MarkerSliderRenderer.field_f, "supervolcano", (byte) 122);
              TextHotspotBounds.field_x = new Sprite[NetworkGameClient.field_w.length];
              var2_int = 0;
              while (true) {
                stackIn_47_0 = var2_int;
                stackIn_47_1 = TextHotspotBounds.field_x.length;
                if (stackIn_47_0 < stackIn_47_1) {
                  TextHotspotBounds.field_x[var2_int] = NetworkGameClient.field_w[var2_int].copy();
                  MineMenuPage.copySpriteWithRecoloredEdges((byte) 93, 16777215, TextHotspotBounds.field_x[var2_int], NetworkGameClient.field_w[var2_int]);
                  var3 = TextHotspotBounds.field_x[var2_int].field_D;
                  stackIn_62_0 = -1 + var3.length;
                  if (var5 == 0) {
                    var4 = stackIn_62_0;
                    while (0 <= var4) {
                      stackIn_47_0 = ~var3[var4];
                      stackIn_47_1 = -1;
                      if (stackIn_47_0 < stackIn_47_1 &&
                        var3[var4] != 16777215) {
                        var3[var4] = 0;
                      }
                      var4--;
                    }
                    var2_int++;
                    continue;
                  }
                } else {
                  stackIn_62_0 = 0;
                }
                return stackIn_62_0 != 0;
              }
            } else {
              if (null != AccountTextInput.field_a) {
                AwtRasterBuffer.field_b = true;
                return true;
              }
              LoginAndMineState.field_d = DelayedGamePacket.loadNamedRgbSprite("thermometer", -29553, "supervolcano", MarkerSliderRenderer.field_f);
              LoginAndMineState.field_d.trimTransparentBorders();
              PlaceIceEditorTool.field_c = SoftwareMesh.loadNamedIndexedSprite("supervolcano", MarkerSliderRenderer.field_f, "thermometer_mask", (byte) -77);
              AccountConnectionResources.field_a = LoginAndMineState.field_d.copy();
              AccountTextInput.field_a = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("oildrips", MarkerSliderRenderer.field_f, "supervolcano", (byte) 123);
              MusicPatch.field_o = new Sprite[TitleMusicAndTextSupport.field_e.length];
              var2_int = 0;
              while (true) {
                stackIn_66_0 = ~var2_int;
                stackIn_66_1 = ~MusicPatch.field_o.length;
                if (stackIn_66_0 > stackIn_66_1) {
                  MusicPatch.field_o[var2_int] = TitleMusicAndTextSupport.field_e[var2_int].copy();
                  MineMenuPage.copySpriteWithRecoloredEdges((byte) 93, 16777215, MusicPatch.field_o[var2_int], TitleMusicAndTextSupport.field_e[var2_int]);
                  var3 = MusicPatch.field_o[var2_int].field_D;
                  stackIn_81_0 = var3.length - 1;
                  if (var5 == 0) {
                    var4 = stackIn_81_0;
                    while (var4 >= 0) {
                      stackIn_66_0 = ~var3[var4];
                      stackIn_66_1 = -1;
                      if (stackIn_66_0 < stackIn_66_1 &&
                        16777215 != var3[var4]) {
                        var3[var4] = 0;
                      }
                      var4--;
                    }
                    var2_int++;
                    continue;
                  }
                } else {
                  stackIn_81_0 = 0;
                }
                return stackIn_81_0 != 0;
              }
            }
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "MinerDisturbance.KA(" + param0 + ')');
        }
    }

    private final void updateMineGame(byte param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int stackIn_99_0 = 0;
        int stackIn_103_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var2_intLifetime1;
        int var3Lifetime1;
        var5 = field_ab;
        try {
          ClientNoticeAndMouseSupport.field_c = ClientNoticeAndMouseSupport.field_c + 1;
          if (param0 != 7) {
            this.field_O = false;
          }
          LoadingStatusDisplay.field_d = LoadingStatusDisplay.field_d + 1;
          if (ValidatedTextField.field_V &&
            AchievementPopupEntry.field_o != 0 &&
            PlaceMythEditorTool.field_a <= 0) {
            AchievementPopupEntry.field_o = 0;
          }
          fieldTemp$0 = this.field_P;
          this.field_P = this.field_P + 1;
          if (50 < fieldTemp$0) {
            this.field_P = this.field_P - 50;
          }
          if (KeyboardInputHandler.field_c > 0) {
            KeyboardInputHandler.field_c = KeyboardInputHandler.field_c - 1;
          }
          if (LoadingStatusDisplay.field_d >= 65536) {
            LoadingStatusDisplay.field_d = LoadingStatusDisplay.field_d - 65536;
          }
          if (null != this.field_Q &&
            MarkerSliderRenderer.field_d) {
            this.field_Q.updateMarketScreen(ContentTransitionDialog.field_ab, param0 - 12, NodeHashTableIterator.field_e, RasterTargetSnapshot.field_w);
            if (null != this.field_Q &&
              !this.field_Q.field_o) {
              return;
            }
          }
          if (!EmailLoginCredentials.isClientNoticeVisible(71) &&
            StatefulWidgetRenderer.field_u == 0) {
            EmailLoginCredentials.updateMineMenu(-18627);
          }
          boolean decompiledSharedTail0 = (this.field_K);
          if (!decompiledSharedTail0) {
            if (MineTile.field_N[AchievementPopupEntry.field_o] != MineTile.field_u) {
              BufferedRandomAccessFile.field_h = BufferedRandomAccessFile.field_h + 1;
            }
            this.field_R = this.field_R - 1;
            this.tickMineSimulation(-16506);
            this.field_cb = this.field_cb + 1;
            MineEditorTools.field_d = MineEditorTools.field_d + 1;
            this.field_I = this.field_I + 1;
            if (MineEditorTools.field_d > 1000) {
              LoadingStatusDisplay.field_c = -1;
            }
            fieldTemp$1 = this.field_H;
            this.field_H = this.field_H + 1;
            if (fieldTemp$1 >= DraggableWidgetContainer.field_O.field_A) {
              this.field_H = 0;
            }
            if (!MineHintAndSpriteState.field_c) {
              MineAchievementDescriptions.field_f = 0;
              if (var5 != 0) {
                MineAchievementDescriptions.field_f = MineAchievementDescriptions.field_f + 1;
              }
            } else {
              MineAchievementDescriptions.field_f = MineAchievementDescriptions.field_f + 1;
            }
            if (this.field_cb == 1) {
              this.field_cb = 0;
            }
            if (79 > this.field_S) {
              this.field_S = this.field_S + 1;
            }
            if (this.field_D.length == this.field_I) {
              this.field_I = 0;
            }
            var2_int = 6000 - ProgressMessageDialog.field_sb;
            if (var2_int <= 0) {
              var2_int = 1;
            }
            var3 = 25 * var2_int / 4000;
            var4 = var3 + DelimitedTextField.field_r;
            if (var4 > 50) {
              var4 = 50;
            }
            this.field_D[this.field_I] = (24 * (BufferedSocket.nextGameRandomInt((byte) -73, 1 + var4) * (BufferedSocket.nextGameRandomInt((byte) -73, 3) - 1) + var4) / 100 + BufferedSocket.nextGameRandomInt((byte) -73, 2)) * this.field_M;
            if (Math.abs(this.field_D[this.field_I]) > 25) {
              this.field_D[this.field_I] = 25 * this.field_M;
            }
            this.field_M = this.field_M * -1;
            if (MarkerSliderRenderer.field_d) {
              IntrusiveNode.updateMineHintPopups(this.field_K, 2);
            }
            if (BeveledFrameFactory.field_b) {
              if (!ByteStorage.isMineHintShownOrSaved(14, 11764) &&
                10 < Math.abs(this.field_D[this.field_I])) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 14, -1, -1);
              }
              MineHintAndSpriteState.queueMineHintIfEligible(true, 7, -1, -1);
              MineHintAndSpriteState.queueMineHintIfEligible(true, 8, -1, -1);
              if (MineScoreAndPlayerAssets.field_c > 3000) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 12, -1, -1);
              }
              this.field_K = RequiredMineHintGate.hasPendingRequiredMineHint(40);
              stackIn_99_0 = (this.field_K) ? 0 : 1;
              if (this.field_X) {
                stackIn_103_1 = 0;
              } else {
                stackIn_103_1 = 1;
              }
              if (stackIn_99_0 != stackIn_103_1) {
                if (!this.field_K) {
                  MouseInputHandler.resumeTrackedMineSounds((byte) 92);
                  if (var5 != 0) {
                    DualLinkNode.suspendTrackedMineSounds(param0 + 82);
                  }
                } else {
                  DualLinkNode.suspendTrackedMineSounds(param0 + 82);
                }
              }
              this.field_X = this.field_K;
            }
            this.field_W = SavedDataWriteRequest.field_t - 180;
            this.field_G = 180 + SavedDataWriteRequest.field_t;
            if (this.field_W < 0) {
              this.field_W = 0;
            }
            if (this.field_Z < this.field_G) {
              this.field_G = this.field_Z;
            }
            if (this.field_eb) {
              if (this.field_G - this.field_W > 0) {
                this.field_Z = this.field_Z - 1;
                if (var5 != 0 &&
                  this.field_Z < MineTile.field_t) {
                  this.field_Z = this.field_Z + 1;
                }
              }
            } else {
              if (this.field_Z < MineTile.field_t) {
                this.field_Z = this.field_Z + 1;
              }
            }
            decompiledSharedTail0 = (var5 != 0);
          }
          if ((decompiledSharedTail0) &&
            (BeveledFrameFactory.field_b)) {
            if (!this.field_Y &&
              MarkerSliderRenderer.field_d) {
              IntrusiveNode.updateMineHintPopups(this.field_K, 2);
            }
            MineTile.refreshVisibleTileLighting();
          }
          if (PlaceFreeziumOreEditorTool.field_a != null) {
            PlaceFreeziumOreEditorTool.field_a.applyEditorToolToTile(32);
          }
          if (MarkerSliderRenderer.field_d) {
            this.handleMineKeyboardShortcuts((byte) -116);
          }
          if (ViewportSizingController.field_h == 15) {
            MidiPcmStream.field_Z = 0;
            DisplaySupport.field_i = 15;
            CachedArchiveSource.field_p = false;
            if (var5 == 0) {
              return;
            }
          }
          regionExit1: {
            regionExit2: {
              regionExit3: {
                boolean decompiledFrameRemainder0 = true;
                var2_intLifetime1 = 0;
                var3Lifetime1 = ViewportSizingController.field_h;
                if (((var3Lifetime1 != 8 ||
                  var5 != 0) && (var3Lifetime1 != 9 ||
                  var5 != 0) && (var3Lifetime1 != 2 ||
                  var5 != 0) && (var3Lifetime1 != 3 ||
                  var5 != 0) && var3Lifetime1 != 4) &&
                  (decompiledFrameRemainder0 = (var3Lifetime1 != 6 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder0 = (var3Lifetime1 != 7 ||
                  var5 != 0)) &&
                  (decompiledFrameRemainder0 = (var3Lifetime1 != 10)) &&
                  (decompiledFrameRemainder0 = (var3Lifetime1 != 1)) &&
                  (decompiledFrameRemainder0 = (var3Lifetime1 != 11 ||
                  var5 != 0))) {
                  if (var3Lifetime1 == 0 &&
                    var5 == 0) {
                    break regionExit3;
                  }
                  if (var3Lifetime1 == 14 &&
                    var5 == 0) {
                    break regionExit2;
                  }
                  if (5 != var3Lifetime1) {
                    break regionExit1;
                  }
                  if (var5 == 0) {
                    break regionExit2;
                  }
                }
                if (decompiledFrameRemainder0) {
                  var2_intLifetime1 = 45;
                  if (var5 == 0) {
                    break regionExit1;
                  }
                }
                var2_intLifetime1 = 49;
                if (var5 == 0) {
                  break regionExit1;
                }
              }
              var2_intLifetime1 = 65;
              if (var5 == 0) {
                break regionExit1;
              }
            }
            var2_intLifetime1 = 1;
          }
          if (MidiPcmStream.field_Z == 20) {
            if (ViewportSizingController.field_h != 0) {
              IncomingGamePacketState.playMineDefeatMusic((byte) -123);
              if (var5 != 0) {
                NineSliceFrame.playMineVictoryMusic((byte) -116);
              }
            } else {
              NineSliceFrame.playMineVictoryMusic((byte) -116);
            }
          }
          if (var2_intLifetime1 >= AchievementPopupEntry.field_r) {
            MidiPcmStream.field_Z = 0;
            if (var5 != 0) {
              if (15 != ViewportSizingController.field_h &&
                var2_intLifetime1 < AchievementPopupEntry.field_r) {
                MidiPcmStream.field_Z = MidiPcmStream.field_Z + 1;
              }
              if (!ValidatedTextField.field_V &&
                DisplaySupport.field_i != ViewportSizingController.field_h &&
                CachedArchiveSource.field_p &&
                MidiPcmStream.field_Z > 512) {
                DisplaySupport.field_i = ViewportSizingController.field_h;
              }
            }
          } else {
            if (15 != ViewportSizingController.field_h &&
              var2_intLifetime1 < AchievementPopupEntry.field_r) {
              MidiPcmStream.field_Z = MidiPcmStream.field_Z + 1;
            }
            if (!ValidatedTextField.field_V &&
              DisplaySupport.field_i != ViewportSizingController.field_h &&
              CachedArchiveSource.field_p &&
              MidiPcmStream.field_Z > 512) {
              DisplaySupport.field_i = ViewportSizingController.field_h;
            }
          }
          if (null == ActiveDialogState.field_b) {
            PrintMineValueAction.switchMidiTrack(false, TitleMusicAndTextSupport.field_a, 2, 1, true, 2);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.MA(" + param0 + ')');
        }
    }

    private final void drawMineScene(int param0) {
        int fieldTemp$0 = 0;
        int stackIn_20_0 = 0;
        Object stackIn_92_0 = null;
        MineEntity stackIn_92_1 = null;
        RuntimeException decompiledCaughtException = null;
        Sprite var2 = null;
        int var2_int = 0;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        var8 = field_ab;
        try {
          boolean decompiledFrameCompleted2 = true;
          boolean decompiledFrameRemainder1 = true;
          if (WidgetTheme.field_h ||
            PcmResampler.field_e) {
            SoftwareRasterizer.clearRaster();
            decompiledFrameRemainder1 = (var8 != 0);
          }
          if (decompiledFrameRemainder1) {
            var2 = BufferedRandomAccessFile.field_k[AchievementPopupEntry.field_o];
            var3 = -(ToggleEndGameScreenAction.field_c % var2.field_x);
            while (var3 < 640) {
              stackIn_20_0 = -(ClientException.field_d % var2.field_A);
              if (var8 != 0) {
                decompiledFrameCompleted2 = false;
                break;
              }
              var4 = stackIn_20_0;
              while (var4 < 480) {
                var2.drawOpaque(var3, var4);
                var4 = var4 + var2.field_A;
              }
              var3 = var3 + var2.field_x;
            }
          }
          if (decompiledFrameCompleted2) {
            stackIn_20_0 = 0;
          }
          var2_int = stackIn_20_0;
          var3Lifetime1 = 0;
          if (!(DelimitedTextField.field_r <= 0) ||
            MineTile.field_u == MineTile.field_N[AchievementPopupEntry.field_o]) {
            var4Lifetime1 = DelimitedTextField.field_r;
            if (var4Lifetime1 > 4000) {
              var4Lifetime1 = 4000;
            }
            if (var4Lifetime1 < 2000) {
              var4Lifetime1 = 2000;
            }
            var2_int = (int)(Math.sin((double)ClientNoticeAndMouseSupport.field_c) * (double)var4Lifetime1) / 1000;
            var3Lifetime1 = (int)(Math.cos((double)(ClientNoticeAndMouseSupport.field_c >> 1)) * (double)var4Lifetime1) / 1000;
            if (12 < var2_int) {
              var2_int = 12;
            }
            if (var3Lifetime1 > 8) {
              var3Lifetime1 = 8;
            }
            if (var2_int < -12) {
              var2_int = -12;
            }
            if (var3Lifetime1 < -8) {
              var3Lifetime1 = -8;
            }
          }
          MineTile.drawRelicAndExposedCaveWalls(var2_int, var3Lifetime1);
          if (param0 <= 13) {
            return;
          }
          var4Lifetime2 = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder2 = true;
            boolean decompiledFrameCompleted1 = true;
            boolean decompiledFrameCompleted0 = true;
            if (1000 > var4Lifetime2) {
              stackIn_92_0 = null;
              stackIn_92_1 = SocketArchiveNetworkClient.field_p[var4Lifetime2];
              if (var8 == 0) {
                if (stackIn_92_0 != stackIn_92_1 &&
                  SocketArchiveNetworkClient.field_p[var4Lifetime2].usesGlowRenderPass(false)) {
                  SocketArchiveNetworkClient.field_p[var4Lifetime2].drawEntitySprite(-12);
                }
                var4Lifetime2++;
                continue;
              }
            } else {
              MineTile.drawMineTilesAndEffects(var2_int, var3Lifetime1);
              this.drawMiningTargetHighlights(1);
              var4Lifetime2 = 0;
              while (var4Lifetime2 < 1000) {
                stackIn_92_0 = null;
                stackIn_92_1 = SocketArchiveNetworkClient.field_p[var4Lifetime2];
                if (var8 != 0) {
                  decompiledFrameCompleted1 = false;
                  break;
                }
                if (stackIn_92_0 != stackIn_92_1 &&
                  !SocketArchiveNetworkClient.field_p[var4Lifetime2].usesGlowRenderPass(false) &&
                  SocketArchiveNetworkClient.field_p[var4Lifetime2].field_h < 12) {
                  SocketArchiveNetworkClient.field_p[var4Lifetime2].drawEntitySprite(-12);
                }
                var4Lifetime2++;
              }
              if (decompiledFrameCompleted1) {
                var4Lifetime2 = 0;
                while (var4Lifetime2 < 1000) {
                  stackIn_92_0 = null;
                  stackIn_92_1 = SocketArchiveNetworkClient.field_p[var4Lifetime2];
                  if (var8 != 0) {
                    decompiledFrameCompleted0 = false;
                    break;
                  }
                  if (stackIn_92_0 != stackIn_92_1 &&
                    SocketArchiveNetworkClient.field_p[var4Lifetime2].field_h >= 12 &&
                    !SocketArchiveNetworkClient.field_p[var4Lifetime2].usesGlowRenderPass(false)) {
                    SocketArchiveNetworkClient.field_p[var4Lifetime2].drawEntitySprite(-12);
                  }
                  var4Lifetime2++;
                }
                if (decompiledFrameCompleted0) {
                  if (!(!MineEquipmentState.field_b[9])) {
                    var4Lifetime2 = 0;
                    while (var4Lifetime2 < 1000) {
                      if (var8 != 0) {
                        break scanLoop1;
                      }
                      stackIn_92_0 = null;
                      stackIn_92_1 = SocketArchiveNetworkClient.field_p[var4Lifetime2];
                      if (stackIn_92_0 != stackIn_92_1 &&
                        SocketArchiveNetworkClient.field_p[var4Lifetime2].usesGlowRenderPass(false)) {
                        SocketArchiveNetworkClient.field_p[var4Lifetime2].drawEntityGlow(false);
                      }
                      var4Lifetime2++;
                    }
                  }
                  decompiledFrameRemainder2 = false;
                }
              }
            }
            if (decompiledFrameRemainder2) {
              while (true) {
                if (stackIn_92_0 != stackIn_92_1 &&
                  SocketArchiveNetworkClient.field_p[var4Lifetime2].usesGlowRenderPass(false)) {
                  SocketArchiveNetworkClient.field_p[var4Lifetime2].drawEntityGlow(false);
                }
                var4Lifetime2++;
                if (var8 != 0) {
                  break;
                }
                if (var4Lifetime2 >= 1000) {
                  break;
                }
                stackIn_92_0 = null;
                stackIn_92_1 = SocketArchiveNetworkClient.field_p[var4Lifetime2];
              }
            }
            var4Lifetime2 = 0;
            break;
          }
          while (true) {
            if (var4Lifetime2 >= 1000) {
              if (!ProgressRecordSubmission.isOutsideMineRun(-31391)) {
                return;
              }
              DelimitedTextField.field_r = (int)((double)DelimitedTextField.field_r * 0.9);
              var4Lifetime2 = PlaceSnowEditorTool.field_d / 10 + (-ToggleEndGameScreenAction.field_c + NanoFrameTimer.field_k * 32);
              break;
            }
            if (var8 == 0) {
              if (SocketArchiveNetworkClient.field_p[var4Lifetime2] != null &&
                SocketArchiveNetworkClient.field_p[var4Lifetime2].usesGlowRenderPass(false)) {
                SocketArchiveNetworkClient.field_p[var4Lifetime2].drawEntityThroughVisibleSubtiles(-86);
              }
              var4Lifetime2++;
              continue;
            }
            break;
          }
          var5 = IsaacRandom.field_i / 10 + SavedDataWriteRequest.field_t * 32 - ClientException.field_d;
          var6 = 0;
          if (ViewportSizingController.field_h == 0) {
            if (500 > AchievementPopupEntry.field_r) {
              AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
            }
            var6 = 7;
            MineScoreAndPlayerAssets.field_a[var6].draw(-4 + var4Lifetime2, var5 - 4 - AchievementPopupEntry.field_r);
          }
          if (ViewportSizingController.field_h == 1 ||
            ViewportSizingController.field_h == 11) {
            var6 = 120 + 7 * AchievementPopupEntry.field_r / 50;
          }
          if (ViewportSizingController.field_h == 2) {
            var6 = AchievementPopupEntry.field_r * 4 / 50 + 1;
          }
          if (ViewportSizingController.field_h == 8) {
            var6 = 4 * AchievementPopupEntry.field_r / 50 + 136;
          }
          boolean decompiledFrameRemainder0 = true;
          if (ViewportSizingController.field_h == 3) {
            ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb / 2;
            AccountRequestState.field_k = AccountRequestState.field_k / 2;
            if (MineTile.getLavaLevelAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) >= 5) {
              var6 = 12;
              if (AchievementPopupEntry.field_r > 12) {
                var6++;
              }
              if (25 < AchievementPopupEntry.field_r) {
                var6++;
              }
              if (AchievementPopupEntry.field_r > 35) {
                var6++;
              }
              decompiledFrameRemainder0 = !(AchievementPopupEntry.field_r < 50);
              if (decompiledFrameRemainder0) {
                var6 = 6;
                decompiledFrameRemainder0 = (var8 != 0);
              }
            }
            if (decompiledFrameRemainder0) {
              boolean decompiledSharedTail0 = !(0 >= MineTile.getLavaLevelAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1));
              if (!decompiledSharedTail0) {
                ViewportSizingController.field_h = 15;
                AchievementPopupEntry.field_r = 0;
                decompiledSharedTail0 = (var8 != 0);
              }
              if (decompiledSharedTail0) {
                var6 = AchievementPopupEntry.field_r % 5 + 83;
                if (5 < AchievementPopupEntry.field_r) {
                  AchievementPopupEntry.field_r = 0;
                }
              }
            }
          }
          if (ViewportSizingController.field_h == 12) {
            AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
            AccountRequestState.field_k = AccountRequestState.field_k / 2;
            ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb / 2;
            if (AchievementPopupEntry.field_r > 5) {
              var6 = 12;
            }
            if (AchievementPopupEntry.field_r > 10) {
              var6++;
            }
            if (15 < AchievementPopupEntry.field_r) {
              var6++;
            }
            if (AchievementPopupEntry.field_r > 20) {
              var6++;
            }
            if (25 <= AchievementPopupEntry.field_r) {
              var6 = 6;
            }
          }
          if (ViewportSizingController.field_h == 4) {
            if (AchievementPopupEntry.field_r < 50) {
              PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + (int)(30.0 * Math.random()) * MidiPcmStream.field_K;
              if (100.0 * Math.random() < 20.0) {
                MidiPcmStream.field_K = -MidiPcmStream.field_K;
              }
            }
            var6 = 31;
          }
          if (ViewportSizingController.field_h == 5 ||
            ViewportSizingController.field_h == 13 ||
            ViewportSizingController.field_h == 14) {
            if (AchievementPopupEntry.field_r < 50) {
              var6 = 102;
              MineScoreAndPlayerAssets.field_a[var6].drawScaledRotatedSprite(128 + AchievementPopupEntry.field_r * 8, 0, -(AchievementPopupEntry.field_r * 4) + 16 + var5, var4Lifetime2 + 16, -1271909436);
              if (var8 != 0) {
                AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
                if (AchievementPopupEntry.field_r <= 60) {
                  AgeValidator.field_l.drawScaledRotatedSprite(260, 0, 16 + (var5 - 196), 16 + var4Lifetime2, -1271909436);
                  AgeValidator.field_l.drawScaledRotatedSprite(264, 0, var5 - 180 + AchievementPopupEntry.field_r - 60, var4Lifetime2 + 16, -1271909436);
                } else {
                  AgeValidator.field_l.drawScaledRotatedSprite(264, 0, var5 - 180 + AchievementPopupEntry.field_r - 60, var4Lifetime2 + 16, -1271909436);
                }
              }
            } else {
              AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
              if (AchievementPopupEntry.field_r <= 60) {
                AgeValidator.field_l.drawScaledRotatedSprite(260, 0, 16 + (var5 - 196), 16 + var4Lifetime2, -1271909436);
                if (var8 != 0) {
                  AgeValidator.field_l.drawScaledRotatedSprite(264, 0, var5 - 180 + AchievementPopupEntry.field_r - 60, var4Lifetime2 + 16, -1271909436);
                }
              } else {
                AgeValidator.field_l.drawScaledRotatedSprite(264, 0, var5 - 180 + AchievementPopupEntry.field_r - 60, var4Lifetime2 + 16, -1271909436);
              }
            }
          }
          if (ViewportSizingController.field_h == 6) {
            var6 = 3 + (2 * AchievementPopupEntry.field_r / 50 + 48);
            if (AchievementPopupEntry.field_r >= 50) {
              var6 = 53;
              AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
              if (AchievementPopupEntry.field_r > 55) {
                var6 = 54;
              }
              if (!(AchievementPopupEntry.field_r <= 60)) {
                AchievementPopupEntry.field_r = 50;
                ValidatedTextField.field_V = false;
                if (var8 != 0) {
                  AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
                }
              }
            } else {
              AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
            }
          }
          if (7 == ViewportSizingController.field_h ||
            10 == ViewportSizingController.field_h) {
            var6 = 30;
            fieldTemp$0 = AchievementPopupEntry.field_r;
            AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
            var7 = 25 * fieldTemp$0;
            SoftwareRasterizer.fillRectangle(var4Lifetime2 - 1250, 0, var7, 480, 0);
            SoftwareRasterizer.fillRectangle(-var7 + (var4Lifetime2 + 1282), 0, var7, 480, 0);
            SoftwareRasterizer.fillRectangle(0, var5 - 1250, 640, var7, 0);
            SoftwareRasterizer.fillRectangle(0, 32 + var5 + (1250 - var7), 640, var7, 0);
          }
          if (13 != ViewportSizingController.field_h &&
            ViewportSizingController.field_h != 5 &&
            ViewportSizingController.field_h != 0 &&
            ViewportSizingController.field_h != 9 &&
            14 != ViewportSizingController.field_h) {
            if (1 == MidiPcmStream.field_K ||
              ViewportSizingController.field_h == 2 &&
              var6 > 1) {
              MineScoreAndPlayerAssets.field_a[var6].draw(-4 + var4Lifetime2, var5 - 4);
              if (var8 == 0) {
                return;
              }
            }
            MineScoreAndPlayerAssets.field_a[var6].drawHorizontalFlip(var4Lifetime2 - 4, var5 - 4);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "MinerDisturbance.EB(" + param0 + ')');
        }
    }

    final void captureReplayPromptPointer(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (LoadingTextAndAccountLabels.getTicksSinceMouseInput(-4440) < LabeledCheckboxRenderer.getKeyboardTickCount(99)) {
            this.field_O = false;
            if (field_ab != 0) {
              this.field_bb = NodeHashTableIterator.field_e;
              this.field_C = RasterTargetSnapshot.field_w;
              this.field_O = true;
            }
          } else {
            this.field_bb = NodeHashTableIterator.field_e;
            this.field_C = RasterTargetSnapshot.field_w;
            this.field_O = true;
          }
          if (param0 < 82) {
            this.initializeMineEditorTools((byte) 40);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.W(" + param0 + ')');
        }
    }

    private final void openGameResourceArchives(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0 != 22) {
            return;
          }
          if (ClientStartupState.field_c != null) {
            GameTextResources.loadGameInterfaceText(ClientStartupState.field_c, -36);
            ClientStartupState.field_c = null;
            ResizableModalDialog.resetFrameTimingHistory(param0 + 4440);
          }
          MarkerSliderRenderer.field_f = TextHotspotBounds.openCachedResourceArchive(param0 - 21, 1);
          NameSuggestionsPanel.field_Q = TextHotspotBounds.openCachedResourceArchive(1, 2);
          DisplaySupport.field_g = TextHotspotBounds.openCachedResourceArchive(1, 3);
          MineProgressSupport.field_c = TextHotspotBounds.openCachedResourceArchive(1, 4);
          MineAudioAndAssetSupport.field_e = TextHotspotBounds.openCachedResourceArchive(1, 5);
          MarkerSlider.field_L = TextHotspotBounds.openCachedResourceArchive(param0 ^ 23, 6);
          ChatHistoryEntry.field_c = TextHotspotBounds.openCachedResourceArchive(param0 - 21, 11);
          GamePacketInput.setExpansionPanelArchives(NetworkGameClient.field_q, (byte) 82, RadialSelectorWidget.field_P);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.OA(" + param0 + ')');
        }
    }

    private final void submitScoreAndResetMine(int param0) {
        RuntimeException runtimeException = null;
        int var2_int = 0;
        int var3 = 0;
        RuntimeException decompiledCaughtException = null;
        var3 = field_ab;
        try {
          this.field_K = false;
          DisplayMode.field_a = AchievementPopupEntry.field_o;
          this.submitMineHighscore(3, MineScoreAndPlayerAssets.field_c);
          this.field_T = BufferedSocket.nextGameRandomInt((byte) -73, AchievementSubmission.field_u[ViewportSizingController.field_h].length);
          ViewportSizingController.field_h = 15;
          var2_int = 0;
          do {
            if (var2_int >= 21) {
              PlaceRockEditorTool.field_b = false;
              MineEquipmentState.field_b[0] = true;
              MineEquipmentState.field_b[5] = true;
              InteractiveLoginLauncher.field_b = false;
              BoundedRandomAccessFile.field_d = false;
              RasterTargetSnapshot.field_p = false;
              break;
            }
            MineEquipmentState.field_b[var2_int] = false;
            var2_int++;
          } while (var3 == 0);
          if (param0 != -46) {
            this.drawMineMinimap(true);
          }
          MineEquipmentState.field_b[6] = true;
          MineEquipmentState.field_b[2] = true;
          this.resetMineRun((byte) 104);
          MineTile.field_J = false;
          ValidatedTextField.field_V = false;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "MinerDisturbance.VA(" + param0 + ')');
        }
    }

    private final void tickMineSimulation(int param0) {
        int fieldTemp$0 = 0;
        int fieldTemp$1 = 0;
        int dupTemp$2 = 0;
        MineEntity dupTemp$3 = null;
        int fieldTemp$4 = 0;
        boolean stackIn_290_0 = false;
        int stackIn_300_0 = 0;
        int stackIn_336_0 = 0;
        int stackIn_344_0 = 0;
        int stackIn_344_1 = 0;
        int stackIn_399_0 = 0;
        int stackIn_406_0 = 0;
        int stackIn_413_0 = 0;
        int stackIn_438_0 = 0;
        int stackIn_457_0 = 0;
        boolean stackIn_517_0 = false;
        boolean stackIn_518_1 = false;
        int stackIn_731_0 = 0;
        int stackIn_811_0 = 0;
        int stackIn_906_0 = 0;
        int stackIn_1669_0 = 0;
        int stackIn_2099_0 = 0;
        MineTile stackIn_2601_0 = null;
        int stackIn_2602_1 = 0;
        int stackIn_2618_0 = 0;
        int stackIn_2637_0 = 0;
        int stackIn_2653_0 = 0;
        int stackIn_2669_0 = 0;
        int stackIn_2688_0 = 0;
        int stackIn_2704_0 = 0;
        int stackIn_2723_0 = 0;
        int stackIn_2742_0 = 0;
        int stackIn_2771_0 = 0;
        int stackIn_2934_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        MineEntity var8_ref_gf = null;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        MineEntity var13_ref_gf = null;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        MineEntity var13_ref_gfLifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var6Lifetime3;
        int var6Lifetime4;
        int var6Lifetime5;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var9Lifetime1;
        int var9Lifetime2;
        int var9Lifetime3;
        int var9Lifetime4;
        int var10Lifetime1;
        int var10Lifetime2;
        int var11Lifetime1;
        int var11Lifetime2;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var13Lifetime2;
        int var6Lifetime3Lifetime1;
        int var7Lifetime3Lifetime1;
        int var8Lifetime2Lifetime1;
        int var9Lifetime2Lifetime1;
        var21 = field_ab;
        try {
          MineAchievementMenu.field_b = MineAchievementMenu.field_b + 1;
          if (SavedDataWriteRequest.field_t < 1) {
            SavedDataWriteRequest.field_t = 1;
          }
          if (MineAchievementMenu.field_b > 2560) {
            MineAchievementMenu.field_b = MineAchievementMenu.field_b - 2560;
          }
          if (MineTile.field_N[AchievementPopupEntry.field_o] > MineTile.field_u &&
            SavedDataWriteRequest.field_t > (-24 + MineTile.field_t)) {
            MineTile.generateNextMineSection();
            ProxySocketConnector.field_k = ProxySocketConnector.field_k + 6000;
            if (ProxySocketConnector.field_k > 6000) {
              ProxySocketConnector.field_k = 6000;
            }
          }
          if (MineTile.field_N[AchievementPopupEntry.field_o] > MineTile.field_u) {
            if (ProgressMessageDialog.field_sb > 0) {
              if (!(ProxySocketConnector.field_k <= 0)) {
                ProxySocketConnector.field_k = ProxySocketConnector.field_k - 1;
                if (var21 != 0) {
                  MineTile.field_u = MineTile.field_N[AchievementPopupEntry.field_o];
                  MineTile.generateNextMineSection();
                  if (BufferedRandomAccessFile.field_h < 2000) {
                    DelimitedTextRecord.unlockMineAchievement(31, 224, 3);
                  }
                }
              }
            } else {
              MineTile.field_u = MineTile.field_N[AchievementPopupEntry.field_o];
              MineTile.generateNextMineSection();
              if (BufferedRandomAccessFile.field_h < 2000) {
                DelimitedTextRecord.unlockMineAchievement(31, 224, 3);
              }
            }
          }
          if ((Bzip2State.field_C <= -300 &&
            1 == AchievementPopupEntry.field_o ||
            !(DequeWidgetContainer.field_E > 0)) &&
            (!ValidatedTextField.field_V &&
            ViewportSizingController.field_h == 15)) {
            this.resetMineRun((byte) 113);
          }
          boolean decompiledFrameRemainder11 = true;
          var2_int = CacheValueEntry.hasSolidTileContact(param0 ^ param0) ? 1 : 0;
          if (!ProgressRecordSubmission.isOutsideMineRun(param0 ^ 15079) ||
            !ValidatedTextField.field_V) {
            if (BeveledFrameFactory.field_b) {
              if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
                !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_v) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 15, 32 * SavedDataWriteRequest.field_t, 32 * NanoFrameTimer.field_k);
                decompiledFrameRemainder11 = (var21 != 0);
              }
              if ((decompiledFrameRemainder11) &&
                (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a) &&
                (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_S)) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 4, 32 * (-1 + SavedDataWriteRequest.field_t), 32 * NanoFrameTimer.field_k);
                if (var21 != 0) {
                  AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
                  if (AchievementPopupEntry.field_r > 50) {
                    this.finishMineRun((byte) -109);
                  }
                }
              }
            }
          } else {
            AchievementPopupEntry.field_r = AchievementPopupEntry.field_r + 1;
            if (AchievementPopupEntry.field_r > 50) {
              this.finishMineRun((byte) -109);
            }
          }
          if (ViewportSizingController.field_h == 15 &&
            field_J >= 0) {
            field_J = field_J + 1;
            if (field_J > 100) {
              DelimitedTextRecord.unlockMineAchievement(29, 226, 3);
            }
          }
          boolean decompiledFrameRemainder10 = true;
          boolean decompiledFrameRemainder9 = true;
          var3 = this.getTicksSinceExplosion(-1);
          if (!MouseWheelInput.field_b) {
            fieldTemp$0 = SocketConnector.field_a;
            SocketConnector.field_a = SocketConnector.field_a + 1;
            decompiledFrameRemainder9 = !(7 < fieldTemp$0);
          }
          if (decompiledFrameRemainder9) {
            if (MouseWheelInput.field_b) {
              SocketConnector.field_a = 0;
            }
            var3++;
            decompiledFrameRemainder10 = (var21 != 0);
          }
          if (decompiledFrameRemainder10) {
            var4 = MidiPcmStream.getLongestExplosionFreeStreak(true);
            if (var4 < var3) {
              this.recordLongestExplosionFreeStreak(var3, (byte) 122);
            }
            var3 = 0;
          }
          this.setTicksSinceExplosion((byte) -123, var3);
          MouseWheelInput.field_b = false;
          var4Lifetime1 = 0;
          scanLoop1: while (true) {
            if (var4Lifetime1 < 1000) {
              if (var21 == 0) {
                if (SocketArchiveNetworkClient.field_p[var4Lifetime1] != null) {
                  SocketArchiveNetworkClient.field_p[var4Lifetime1] = SocketArchiveNetworkClient.field_p[var4Lifetime1].tickMineEntity(true);
                }
                var4Lifetime1++;
                continue;
              }
            } else {
              if (!MineSplashSound.field_a) {
                if (ValidatedTextField.field_V) {
                  break scanLoop1;
                }
                if (ViewportSizingController.field_h != 15) {
                  break scanLoop1;
                }
                fieldTemp$1 = NanoFrameTimer.field_g;
                NanoFrameTimer.field_g = NanoFrameTimer.field_g + 1;
                if (9000 >= fieldTemp$1) {
                  break scanLoop1;
                }
                MineSplashSound.field_a = true;
                if (var21 == 0) {
                  break scanLoop1;
                }
              }
              this.resetMineRun((byte) -128);
              ValidatedTextField.field_V = false;
            }
            MineSplashSound.field_a = false;
            break;
          }
          boolean decompiledSharedTail7 = (ValidatedTextField.field_V ||
            15 == ViewportSizingController.field_h);
          if (!decompiledSharedTail7) {
            MineTile.field_l = MineTile.field_l + 0.1;
            decompiledSharedTail7 = (var21 != 0);
          }
          if (decompiledSharedTail7) {
            if (DelimitedTextField.field_r > 0) {
              ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 1;
              DelimitedTextField.field_r = DelimitedTextField.field_r - (1 + DelimitedTextField.field_r / 10);
            }
            HighscoreAndContactSupport.field_d.updateDebrisParticles(param0 ^ 16444);
            MineTile.tickMineTerrain();
          }
          if (!MembershipExpansionPanel.field_i) {
            ClientException.field_d = 16 + SavedDataWriteRequest.field_t * 32 + IsaacRandom.field_i / 10 - 240;
            if (var21 != 0) {
              if ((IsaacRandom.field_i / 10 + (32 * SavedDataWriteRequest.field_t - 240 + 16)) <= ClientException.field_d) {
                MembershipExpansionPanel.field_i = false;
                ClientException.field_d = ClientException.field_d + 1;
              } else {
                ClientException.field_d = ClientException.field_d + 1;
              }
            }
          } else {
            if ((IsaacRandom.field_i / 10 + (32 * SavedDataWriteRequest.field_t - 240 + 16)) <= ClientException.field_d) {
              MembershipExpansionPanel.field_i = false;
              if (var21 != 0) {
                ClientException.field_d = ClientException.field_d + 1;
              }
            } else {
              ClientException.field_d = ClientException.field_d + 1;
            }
          }
          ToggleEndGameScreenAction.field_c = -304 + (PlaceSnowEditorTool.field_d / 10 + 32 * NanoFrameTimer.field_k);
          if ((!(MineScoreAndPlayerAssets.field_c <= 0) ||
            ~MineTile.field_u == ~MineTile.field_N[AchievementPopupEntry.field_o] ||
            !(SavedDataWriteRequest.field_t >= 2)) && (NanoFrameTimer.field_k == 16 &&
            SavedDataWriteRequest.field_t <= 3 &&
            15 == ViewportSizingController.field_h &&
            ValidatedTextField.field_V)) {
            ViewportSizingController.field_h = 0;
            var3Lifetime1 = this.getTicksSinceExplosion(-1);
            var4Lifetime2 = MidiPcmStream.getLongestExplosionFreeStreak(true);
            this.recordLongestExplosionFreeStreak(0, (byte) 123);
            this.setTicksSinceExplosion((byte) -44, 0);
            if (var3Lifetime1 > 500 ||
              500 < var4Lifetime2) {
              DelimitedTextRecord.unlockMineAchievement(33, 222, 3);
            }
            if (MineTile.field_J &&
              EmailValidationError.isSessionFlagEnabled(18740, 0)) {
              DelimitedTextRecord.unlockMineAchievement(32, 223, 3);
            }
            MidiPcmStream.field_Z = 0;
            if (10 <= DiskCacheWorker.field_g[4] &&
              ValidatedTextField.field_V) {
              DelimitedTextRecord.unlockMineAchievement(13, 242, param0 + 16509);
            }
            if (25 <= SingleChildWidgetContainer.field_H &&
              ValidatedTextField.field_V) {
              DelimitedTextRecord.unlockMineAchievement(12, 243, param0 + 16509);
            }
            ValidatedTextField.field_V = false;
            this.field_T = BufferedSocket.nextGameRandomInt((byte) -73, AchievementSubmission.field_u[ViewportSizingController.field_h].length);
            AchievementPopupEntry.field_r = 0;
            if (ResizableModalDialog.isMineScoreConsistent(88)) {
              MineScoreAndPlayerAssets.field_c = MineScoreAndPlayerAssets.field_c * 2;
              var5 = MineScoreAndPlayerAssets.field_c / 2;
              var6 = ProgressMessageDialog.field_sb % 3;
              if (var6 != 0) {
                if (var6 != 1) {
                  var7 = var5 / 3;
                  MidiPcmStream.field_X = MidiPcmStream.field_X + var7;
                  FillOilEditorTool.field_g = FillOilEditorTool.field_g - (-var7 + var5);
                  if (var21 != 0) {
                    FillOilEditorTool.field_g = FillOilEditorTool.field_g - var5;
                    MidiPcmStream.field_X = MidiPcmStream.field_X + var5;
                  }
                } else {
                  FillOilEditorTool.field_g = FillOilEditorTool.field_g - var5;
                  if (var21 != 0) {
                    MidiPcmStream.field_X = MidiPcmStream.field_X + var5;
                  }
                }
              } else {
                MidiPcmStream.field_X = MidiPcmStream.field_X + var5;
              }
            }
          }
          if (ToggleEndGameScreenAction.field_c < 16) {
            ToggleEndGameScreenAction.field_c = 16;
          }
          if ((-544 + 32 * MineTile.field_t) < ClientException.field_d) {
            ClientException.field_d = -64 + 32 * MineTile.field_t - 480;
          }
          if (368 < ToggleEndGameScreenAction.field_c) {
            ToggleEndGameScreenAction.field_c = 368;
          }
          if (16 > ClientException.field_d) {
            ClientException.field_d = 16;
          }
          if (!ValidatedTextField.field_V &&
            ProgressRecordSubmission.isOutsideMineRun(-31391)) {
            ProgressMessageDialog.field_wb = 0;
            AccountRequestState.field_k = 0;
          }
          if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
            EncodedNameLoginCredentials.field_k = 0;
            if (var21 != 0) {
              HuffmanDecoder.field_b = 0;
              EncodedNameLoginCredentials.field_k = EncodedNameLoginCredentials.field_k + 1;
            }
          } else {
            HuffmanDecoder.field_b = 0;
            EncodedNameLoginCredentials.field_k = EncodedNameLoginCredentials.field_k + 1;
          }
          if (EncodedNameLoginCredentials.field_k > 5) {
            if (MineEditorShortcut.field_s > 0) {
              MineEditorShortcut.field_s = MineEditorShortcut.field_s - 1;
              MineTile.field_O.setOilAtSubtile((NanoFrameTimer.field_k << 2) + 1, 88, (SavedDataWriteRequest.field_t << 2) - 1, true);
            }
            EncodedNameLoginCredentials.field_k = 0;
          }
          var4Lifetime3 = DelimitedTextRecord.isMinerInOilTile(true) ? 1 : 0;
          if (var4Lifetime3 != 0 &&
            MineEditorShortcut.field_s < 4) {
            if (GuestPlayConfirmationForm.field_K < 100) {
              GuestPlayConfirmationForm.field_K = GuestPlayConfirmationForm.field_K + 1;
            }
            if (!MineEquipmentState.field_b[15]) {
              MineEditorShortcut.field_s = MineEditorShortcut.field_s + 1;
              MineTile.field_O.removeFirstOilCellInTile(SavedDataWriteRequest.field_t, NanoFrameTimer.field_k, (byte) 83);
            }
          }
          if (MineEditorShortcut.field_s > 0) {
            MineHintAndSpriteState.queueMineHintIfEligible(true, 31, SavedDataWriteRequest.field_t * 32, NanoFrameTimer.field_k * 32);
          }
          if ((!GuestPlayConfirmationForm.field_O[98] ||
            !GuestPlayConfirmationForm.field_O[86]) &&
            (!NanoFrameTimer.isMinerInJetpackState(-2302) &&
            (ClientNoticeAndMouseSupport.field_c & 7) == 0 &&
            100 > GuestPlayConfirmationForm.field_K)) {
            GuestPlayConfirmationForm.field_K = GuestPlayConfirmationForm.field_K + 1;
          }
          stackIn_290_0 = (ValidatedTextField.field_V) && (ViewportSizingController.field_h == 15);
          HintAndKeyboardSupport.field_b = stackIn_290_0;
          if (MineEditorShortcut.field_t > 0) {
            MineEditorShortcut.field_t = MineEditorShortcut.field_t - 1;
          }
          if (!ValidatedTextField.field_V &&
            ViewportSizingController.field_h == 15) {
            stackIn_300_0 = 1;
          } else {
            stackIn_300_0 = 0;
          }
          var5Lifetime1 = stackIn_300_0;
          if (var5Lifetime1 != 0) {
            SavedDataWriteRequest.field_r = SavedDataWriteRequest.field_r - 1;
            if (0 >= SavedDataWriteRequest.field_r &&
              PlaceSnowEditorTool.field_d <= 160 &&
              PlaceSnowEditorTool.field_d >= -160) {
              SavedDataWriteRequest.field_r = 50;
              var6Lifetime1 = 0;
              var7Lifetime1 = 1;
              while (true) {
                boolean decompiledFrameRemainder26 = true;
                boolean decompiledFrameRemainder25 = true;
                if (var7Lifetime1 < 5) {
                  stackIn_344_0 = -1;
                  stackIn_344_1 = ~(-var7Lifetime1 + SavedDataWriteRequest.field_t);
                  decompiledFrameRemainder26 = (var21 == 0);
                  if ((decompiledFrameRemainder26) &&
                    (stackIn_344_0 >= stackIn_344_1)) {
                    if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - var7Lifetime1].field_a ||
                      PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - var7Lifetime1].field_a ||
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t - var7Lifetime1].field_a) {
                      if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-var7Lifetime1 + SavedDataWriteRequest.field_t].field_S &&
                        PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-var7Lifetime1 + SavedDataWriteRequest.field_t].field_a) {
                        stackIn_336_0 = 1;
                      } else {
                        stackIn_336_0 = 0;
                      }
                      var6Lifetime1 = stackIn_336_0;
                      decompiledFrameRemainder25 = (!(PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - var7Lifetime1].field_a) ||
                        var21 != 0);
                    }
                    if (decompiledFrameRemainder25) {
                      var7Lifetime1++;
                      continue;
                    }
                  }
                }
                if (decompiledFrameRemainder26) {
                  stackIn_344_0 = 12;
                  stackIn_344_1 = NanoFrameTimer.field_k;
                }
                if (stackIn_344_0 > stackIn_344_1) {
                  this.field_E = 1;
                }
                if ((stackIn_344_0 <= stackIn_344_1 ||
                  var21 != 0) &&
                  20 < NanoFrameTimer.field_k) {
                  this.field_E = 2;
                }
                if (this.field_E == 1 ||
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
                  PlaceSnowEditorTool.field_d <= -30 ||
                  this.field_U == 1) {
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_a &&
                    30 <= PlaceSnowEditorTool.field_d ||
                    this.field_U == 4) {
                    this.field_E = 0;
                    if (var21 != 0) {
                      this.field_E = 1;
                      this.field_E = 2;
                    }
                  } else {
                    this.field_E = 1;
                    if (var21 != 0) {
                      this.field_E = 2;
                    }
                  }
                } else {
                  this.field_E = 2;
                }
                boolean decompiledFrameRemainder8 = true;
                if (var6Lifetime1 != 0 ||
                  var2_int == 0 ||
                  !(DequeWidgetContainer.field_E > 250)) {
                  this.field_U = 0;
                  decompiledFrameRemainder8 = (var21 != 0);
                }
                if (decompiledFrameRemainder8) {
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_a &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_b) {
                    stackIn_399_0 = 1;
                  } else {
                    stackIn_399_0 = 0;
                  }
                  var7Lifetime1 = stackIn_399_0;
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_a &&
                    !PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_b) {
                    stackIn_406_0 = 1;
                  } else {
                    stackIn_406_0 = 0;
                  }
                  var8 = stackIn_406_0;
                  if (PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_b) {
                    stackIn_413_0 = 1;
                  } else {
                    stackIn_413_0 = 0;
                  }
                  boolean decompiledFrameRemainder17 = true;
                  var9 = stackIn_413_0;
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_b && (MidiPcmStream.field_K > 0 &&
                    !PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_b &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_b ||
                    !(0 <= MidiPcmStream.field_K) &&
                    !PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_b &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_b)) {
                    stackIn_438_0 = 1;
                    decompiledFrameRemainder17 = false;
                  }
                  else {
                    stackIn_438_0 = 0;
                  }
                  boolean decompiledFrameRemainder16 = true;
                  var10 = stackIn_438_0;
                  if ((var8 != 0 &&
                    1 == this.field_U ||
                    var9 != 0 &&
                    this.field_U == 4) && (this.field_U != 5 &&
                    2 != this.field_U)) {
                    stackIn_457_0 = 0;
                    decompiledFrameRemainder16 = false;
                  }
                  else {
                    stackIn_457_0 = 1;
                  }
                  var11 = stackIn_457_0;
                  if (var11 != 0) {
                    if (var7Lifetime1 != 0 &&
                      this.field_U != 2) {
                      this.field_U = 2;
                      decompiledFrameRemainder8 = (var21 != 0);
                    }
                    if (decompiledFrameRemainder8) {
                      if (var8 == 0 ||
                        this.field_U == 4 &&
                        this.field_E != 1) {
                        if (var9 == 0 ||
                          this.field_U == 1 &&
                          2 != this.field_E) {
                          if (var10 != 0) {
                            this.field_U = 5;
                            if (var21 != 0) {
                              this.field_U = 0;
                              this.field_U = 4;
                              this.field_U = 1;
                            }
                          } else {
                            this.field_U = 0;
                            if (var21 != 0) {
                              this.field_U = 4;
                              this.field_U = 1;
                            }
                          }
                        } else {
                          this.field_U = 4;
                          if (var21 != 0) {
                            this.field_U = 1;
                          }
                        }
                      } else {
                        this.field_U = 1;
                      }
                    }
                  }
                }
                boolean decompiledFrameRemainder7 = true;
                if ((!PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_b ||
                  !PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_b ||
                  !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_b) &&
                  (decompiledFrameRemainder7 = !(MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 3, 3))) &&
                  (decompiledFrameRemainder7 = !(!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_b))) {
                  stackIn_517_0 = PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_b;
                  stackIn_518_1 = !(PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a);
                  decompiledFrameRemainder7 = !(stackIn_517_0 ^ !stackIn_518_1);
                  if ((decompiledFrameRemainder7) &&
                    (decompiledFrameRemainder7 = !(PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a))) {
                    SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 108)] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 6);
                    decompiledFrameRemainder7 = (var21 != 0);
                  }
                }
                if (decompiledFrameRemainder7) {
                  if (PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a &&
                    !PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_b ||
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t - 1].field_a &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t - 1].field_b) {
                    this.field_U = 5;
                    decompiledFrameRemainder7 = (var21 != 0);
                  }
                  if (decompiledFrameRemainder7) {
                    if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][-1 + SavedDataWriteRequest.field_t].field_a) {
                      if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][-1 + SavedDataWriteRequest.field_t].field_a) {
                        this.field_E = 5;
                        if (var21 != 0) {
                          this.field_E = 4;
                          this.field_E = 5;
                        }
                      } else {
                        this.field_E = 4;
                        if (var21 != 0) {
                          this.field_E = 5;
                        }
                      }
                    } else {
                      this.field_E = 5;
                    }
                  }
                }
                if (250 <= DequeWidgetContainer.field_E) {
                  break;
                }
                if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, -1 + SavedDataWriteRequest.field_t, 1, 1)) {
                  break;
                }
                if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a) {
                  break;
                }
                if (PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a) {
                  if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][-1 + SavedDataWriteRequest.field_t].field_a) {
                    this.field_E = 4;
                    if (var21 != 0) {
                      this.field_E = 5;
                    }
                  }
                } else {
                  this.field_E = 5;
                }
                this.field_U = 0;
                break;
              }
            }
          }
          if (PlaceRockEditorTool.field_f != 0) {
            TitleMusicAndTextSupport.field_b = 0;
          }
          regionExit2: {
            boolean decompiledFrameRemainder24 = true;
            boolean decompiledFrameRemainder23 = true;
            boolean decompiledFrameRemainder22 = true;
            boolean decompiledFrameRemainder21 = true;
            boolean decompiledFrameRemainder20 = true;
            boolean decompiledFrameRemainder19 = true;
            boolean decompiledFrameRemainder18 = true;
            boolean decompiledFrameRemainder6 = true;
            boolean decompiledFrameRemainder5 = true;
            var13 = PlaceRockEditorTool.field_f;
            if ((var13 != 0) &&
              (decompiledFrameRemainder5 = (var13 != 1 ||
              var21 != 0)) &&
              (decompiledFrameRemainder6 = (2 != var13))) {
              decompiledFrameRemainder18 = (var13 != 3 ||
                var21 != 0);
              if (((decompiledFrameRemainder18) &&
                (decompiledFrameRemainder18 = (4 != var13 ||
                var21 != 0))) &&
                (decompiledFrameRemainder19 = (var13 != 7)) &&
                (decompiledFrameRemainder20 = (8 != var13)) &&
                (decompiledFrameRemainder21 = (var13 != 9)) &&
                (decompiledFrameRemainder22 = (10 != var13)) &&
                (decompiledFrameRemainder23 = (11 != var13)) &&
                (decompiledFrameRemainder24 = (var13 != 12 ||
                var21 != 0))) {
                if (13 != var13) {
                  break regionExit2;
                }
                if (var21 == 0) {
                  field_J = 0;
                  MarkerSlider.playMineSound(36, 57);
                  IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
                  if (IncomingGamePacketState.field_d > 5) {
                    PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
                    IncomingGamePacketState.field_d = 0;
                  }
                  if (PlaceGoldOreEditorTool.field_c >= EncodedNameLoginCredentials.field_f.length) {
                    PlaceGoldOreEditorTool.field_c = 0;
                  }
                  if (TextLayout.field_e <= 0) {
                    PlaceRockEditorTool.field_f = 4;
                    MineEditorShortcut.field_s = 0;
                  } else {
                    TextLayout.field_e = TextLayout.field_e - 1;
                  }
                  if (GuestPlayConfirmationForm.field_K > 0) {
                    GuestPlayConfirmationForm.field_K = GuestPlayConfirmationForm.field_K - 1;
                  }
                  if (MineTile.hasGasAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
                    MineTile.field_O.clearGasAndTrailInTile(NanoFrameTimer.field_k, -4, SavedDataWriteRequest.field_t);
                    SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 108)] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 16);
                  }
                  if (HintAndKeyboardSupport.field_b &&
                    GuestPlayConfirmationForm.field_O[96]) {
                    MidiPcmStream.field_K = -1;
                    ProgressMessageDialog.field_wb = -10;
                  }
                  if (AccountRequestState.field_k > -160) {
                    AccountRequestState.field_k = -160;
                  }
                  if (HintAndKeyboardSupport.field_b &&
                    GuestPlayConfirmationForm.field_O[97]) {
                    MidiPcmStream.field_K = 1;
                    ProgressMessageDialog.field_wb = 10;
                  }
                  if ((TextLayout.field_e & 3) == 0) {
                    var13_ref_gf = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 16);
                    var13_ref_gf.field_g = 0;
                    var13_ref_gf.field_b = 240;
                    SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 61)] = var13_ref_gf;
                    AccountRequestState.field_k = -160;
                  }
                  IsaacRandom.field_i = IsaacRandom.field_i + AccountRequestState.field_k;
                  PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + ProgressMessageDialog.field_wb;
                  if (IsaacRandom.field_i > 40 &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                    IsaacRandom.field_i = 40;
                    AccountRequestState.field_k = 0;
                  }
                  if (IsaacRandom.field_i < -40 &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                    IsaacRandom.field_i = -40;
                    AccountRequestState.field_k = 0;
                  }
                  if (PlaceSnowEditorTool.field_d > 80 &&
                    IsaacRandom.field_i < -40 &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = 80;
                  }
                  if (PlaceSnowEditorTool.field_d < -80 &&
                    -40 > IsaacRandom.field_i &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = -80;
                  }
                  if (PlaceSnowEditorTool.field_d > 80 &&
                    IsaacRandom.field_i > 40 &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = 80;
                  }
                  if (PlaceSnowEditorTool.field_d < -80 &&
                    40 < IsaacRandom.field_i &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = -80;
                  }
                  if (PlaceSnowEditorTool.field_d > 80 &&
                    PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = 80;
                  }
                  if (-80 > PlaceSnowEditorTool.field_d &&
                    PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = -80;
                  }
                  if (PlaceSnowEditorTool.field_d > 160) {
                    NanoFrameTimer.field_k = NanoFrameTimer.field_k + 1;
                    PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d - 320;
                  }
                  if (PlaceSnowEditorTool.field_d < -160) {
                    NanoFrameTimer.field_k = NanoFrameTimer.field_k - 1;
                    PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + 320;
                  }
                  if (IsaacRandom.field_i > 160) {
                    SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t + 1;
                    IsaacRandom.field_i = IsaacRandom.field_i - 320;
                  }
                  if (-160 > IsaacRandom.field_i) {
                    IsaacRandom.field_i = IsaacRandom.field_i + 320;
                    SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t - 1;
                  }
                  if (!(!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1))) {
                    PlaceRockEditorTool.field_f = 2;
                  }
                  break regionExit2;
                }
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder6) &&
              (decompiledFrameRemainder5)) {
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[96] ||
                (2 == this.field_E ||
                this.field_E == 5)) {
                PlaceRockEditorTool.field_f = 1;
                MidiPcmStream.field_K = -1;
                if (HintAndKeyboardSupport.field_b) {
                  ReflectionCheckRequest.markMineHintShownDuringRun(7, 25);
                }
              }
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[97] ||
                (this.field_E == 1 ||
                this.field_E == 4)) {
                MidiPcmStream.field_K = 1;
                PlaceRockEditorTool.field_f = 1;
                if (HintAndKeyboardSupport.field_b) {
                  ReflectionCheckRequest.markMineHintShownDuringRun(7, 25);
                }
              }
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[98] &&
                !MineHintAndSpriteState.field_c ||
                (this.field_E == 3 ||
                this.field_E == 4 ||
                this.field_E == 5)) {
                var13 = 1;
                if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a) {
                  var13 = 0;
                }
                if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                  var13 = 0;
                }
                if (PlaceSnowEditorTool.field_d + 10 * MidiPcmStream.field_K > 165 &&
                  PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var13 = 0;
                }
                if (10 * MidiPcmStream.field_K + PlaceSnowEditorTool.field_d < -165 &&
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var13 = 0;
                }
                if (var13 != 0) {
                  boolean decompiledSharedTail6 = (!(MineEquipmentState.field_b[20]) ||
                    !(GuestPlayConfirmationForm.field_O[49]) ||
                    !(GuestPlayConfirmationForm.field_K > 10));
                  if (!decompiledSharedTail6) {
                    PlaceRockEditorTool.field_f = 12;
                    decompiledSharedTail6 = (var21 != 0);
                  }
                  if (decompiledSharedTail6) {
                    AccountRequestState.field_k = -40;
                    PlaceRockEditorTool.field_f = 3;
                    ProgressMessageDialog.field_wb = 10 * MidiPcmStream.field_K;
                    MarkerSlider.playMineSound(10, 79);
                  }
                }
              }
              boolean decompiledFrameRemainder15 = true;
              if (!MineEquipmentState.field_b[18] && (!(MineEditorShortcut.field_s <= 0) ||
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_E ||
                PlaceSnowEditorTool.field_d < 0 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].field_E ||
                !(PlaceSnowEditorTool.field_d <= 0) &&
                PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_E)) {
                stackIn_731_0 = 1;
                decompiledFrameRemainder15 = false;
              }
              else {
                stackIn_731_0 = 0;
              }
              var13 = stackIn_731_0;
              if (var2_int != 0) {
                if (var13 != 0) {
                  this.applyHorizontalMinerMovement(105);
                  if (var21 != 0) {
                    PlaceRockEditorTool.field_f = 4;
                  }
                }
              } else {
                PlaceRockEditorTool.field_f = 4;
              }
              if ((!MineEquipmentState.field_b[4] ||
                var2_int == 0) &&
                TitleMusicAndTextSupport.field_b == 6) {
                TitleMusicAndTextSupport.field_b = 0;
              }
              boolean decompiledFrameRemainder4 = true;
              PlaceGoldOreEditorTool.field_c = 0;
              BoundedRandomAccessFile.field_f = BoundedRandomAccessFile.field_f - 1;
              if (BoundedRandomAccessFile.field_f <= 0) {
                if (TitleMusicAndTextSupport.field_b == 0) {
                  TitleMusicAndTextSupport.field_b = (int)(3.0 * Math.random() + 1.0);
                  BoundedRandomAccessFile.field_f = 5;
                  FullscreenFrameDisposer.field_b = 0;
                  decompiledFrameRemainder4 = (var21 != 0);
                }
                if (decompiledFrameRemainder4) {
                  BoundedRandomAccessFile.field_f = 5;
                  FullscreenFrameDisposer.field_b = FullscreenFrameDisposer.field_b + 1;
                  if (FullscreenFrameDisposer.field_b <= 4) {
                    if ((!(3 >= FullscreenFrameDisposer.field_b)) &&
                      (TitleMusicAndTextSupport.field_b == 1)) {
                      TitleMusicAndTextSupport.field_b = 0;
                      BoundedRandomAccessFile.field_f = 500;
                    }
                  } else {
                    TitleMusicAndTextSupport.field_b = 0;
                    BoundedRandomAccessFile.field_f = 500;
                  }
                }
              }
              if (TitleMusicAndTextSupport.field_b == 0 &&
                BoundedRandomAccessFile.field_f < 400 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_q > 0) {
                FullscreenFrameDisposer.field_b = 0;
                TitleMusicAndTextSupport.field_b = 4;
                BoundedRandomAccessFile.field_f = 5;
              }
              if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_q > 150 &&
                TitleMusicAndTextSupport.field_b != 5) {
                FullscreenFrameDisposer.field_b = 0;
                BoundedRandomAccessFile.field_f = 5;
                TitleMusicAndTextSupport.field_b = 5;
              }
              if (1 == TitleMusicAndTextSupport.field_b) {
                PlaceGoldOreEditorTool.field_c = TitleMusicAndTextSupport.field_b * 8 + FullscreenFrameDisposer.field_b;
              }
              if (TitleMusicAndTextSupport.field_b == 2) {
                PlaceGoldOreEditorTool.field_c = TitleMusicAndTextSupport.field_b * 8 + FullscreenFrameDisposer.field_b;
              }
              if (TitleMusicAndTextSupport.field_b == 3) {
                PlaceGoldOreEditorTool.field_c = TitleMusicAndTextSupport.field_b * 8 + FullscreenFrameDisposer.field_b;
              }
              if (TitleMusicAndTextSupport.field_b == 4) {
                PlaceGoldOreEditorTool.field_c = 21 + FullscreenFrameDisposer.field_b % 3;
              }
              if (5 == TitleMusicAndTextSupport.field_b) {
                PlaceGoldOreEditorTool.field_c = FullscreenFrameDisposer.field_b + 83;
              }
              if (TitleMusicAndTextSupport.field_b == 0) {
                var13 = 0;
                var14 = SavedDataWriteRequest.field_t;
                while (true) {
                  if (var13 != 0) {
                    stackIn_811_0 = 0;
                  } else {
                    stackIn_811_0 = 1;
                    if (var21 == 0) {
                    }
                  }
                  if (stackIn_811_0 != 1) {
                    break;
                  }
                  var14--;
                  if (var14 < 1) {
                    var13 = 1;
                  }
                  if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][var14].field_a) {
                    continue;
                  }
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][var14].field_S) {
                    PlaceGoldOreEditorTool.field_c = 29;
                    if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][var14].field_r > 950) {
                      PlaceGoldOreEditorTool.field_c = 30;
                    }
                  }
                  var13 = 1;
                  if (var21 == 0) {
                    continue;
                  }
                  break;
                }
              }
              if (!MineEquipmentState.field_b[4]) {
                break regionExit2;
              }
              if (var2_int == 0) {
                break regionExit2;
              }
              var2_int = 0;
              if (AccountRequestState.field_k >= 0 &&
                !GuestPlayConfirmationForm.field_O[99]) {
                if (PlaceSnowEditorTool.field_d < -30 &&
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                  var2_int = 1;
                }
                if (PlaceSnowEditorTool.field_d > 30 &&
                  PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                  var2_int = 1;
                }
              }
              if (IsaacRandom.field_i >= 0 &&
                AccountRequestState.field_k >= 0) {
                if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var2_int = 0;
                }
                if (PlaceSnowEditorTool.field_d < -80 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var2_int = 0;
                }
                if (80 < PlaceSnowEditorTool.field_d &&
                  PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var2_int = 0;
                }
              }
              if (var2_int != 0) {
                PlaceGoldOreEditorTool.field_c = 104;
                IsaacRandom.field_i = IsaacRandom.field_i / 2;
                if (TitleMusicAndTextSupport.field_b != 6) {
                  BoundedRandomAccessFile.field_f = 5;
                  TitleMusicAndTextSupport.field_b = 6;
                }
                if (BoundedRandomAccessFile.field_f < 2) {
                  BoundedRandomAccessFile.field_f = 2;
                  PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
                }
              }
              var2_int = 1;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18) &&
              (decompiledFrameRemainder6)) {
              boolean decompiledFrameRemainder14 = true;
              var7Lifetime2 = 1;
              if (!MineEquipmentState.field_b[18] && (!(MineEditorShortcut.field_s <= 0) ||
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_E ||
                PlaceSnowEditorTool.field_d < 0 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].field_E ||
                !(PlaceSnowEditorTool.field_d <= 0) &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].field_E)) {
                stackIn_906_0 = 1;
                decompiledFrameRemainder14 = false;
              }
              else {
                stackIn_906_0 = 0;
              }
              regionExit3: {
                var6Lifetime2 = stackIn_906_0;
                if ((!HintAndKeyboardSupport.field_b ||
                  !GuestPlayConfirmationForm.field_O[96]) && this.field_E != 2) {
                  if (var6Lifetime2 != 0) {
                    break regionExit3;
                  }
                  if (0 <= ProgressMessageDialog.field_wb) {
                    break regionExit3;
                  }
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                  if (var21 == 0) {
                    break regionExit3;
                  }
                }
                if (var6Lifetime2 == 0) {
                  ProgressMessageDialog.field_wb = -20;
                }
                if ((var6Lifetime2 != 0 ||
                  var21 != 0) &&
                  ProgressMessageDialog.field_wb > -30) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                }
                MidiPcmStream.field_K = -1;
                var7Lifetime2 = 0;
                if (MineEquipmentState.field_b[11] &&
                  PlaceSnowEditorTool.field_d < 0 &&
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a) {
                  boolean decompiledSharedTail5 = !(25 > MineEditorShortcut.field_t);
                  if (!decompiledSharedTail5) {
                    MineEditorShortcut.field_t = MineEditorShortcut.field_t + 2;
                    decompiledSharedTail5 = (var21 != 0);
                  }
                  if (decompiledSharedTail5) {
                    PlaceRockEditorTool.field_f = 10;
                    ProgressMessageDialog.field_wb = -50;
                    IncomingGamePacketState.field_d = 0;
                    AccountRequestState.field_k = -10;
                    MineEditorShortcut.field_t = 0;
                  }
                }
              }
              regionExit4: {
                if ((!HintAndKeyboardSupport.field_b ||
                  !GuestPlayConfirmationForm.field_O[97]) &&
                  this.field_E != 1) {
                  if (var6Lifetime2 != 0) {
                    break regionExit4;
                  }
                  if (ProgressMessageDialog.field_wb <= 0) {
                    break regionExit4;
                  }
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                  if (var21 == 0) {
                    break regionExit4;
                  }
                }
                MidiPcmStream.field_K = 1;
                var7Lifetime2 = 0;
                if (var6Lifetime2 == 0) {
                  ProgressMessageDialog.field_wb = 20;
                }
                if ((var6Lifetime2 != 0 ||
                  var21 != 0) &&
                  ProgressMessageDialog.field_wb < 30) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                }
                if (MineEquipmentState.field_b[11] &&
                  PlaceSnowEditorTool.field_d > 0 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_a) {
                  if (MineEditorShortcut.field_t >= 25) {
                    AccountRequestState.field_k = -10;
                    MineEditorShortcut.field_t = 0;
                    PlaceRockEditorTool.field_f = 10;
                    ProgressMessageDialog.field_wb = 50;
                    IncomingGamePacketState.field_d = 0;
                    if (var21 != 0) {
                      MineEditorShortcut.field_t = MineEditorShortcut.field_t + 2;
                    }
                  } else {
                    MineEditorShortcut.field_t = MineEditorShortcut.field_t + 2;
                  }
                }
              }
              if (var6Lifetime2 == 0) {
                if (HintAndKeyboardSupport.field_b &&
                  GuestPlayConfirmationForm.field_O[96] &&
                  GuestPlayConfirmationForm.field_O[99]) {
                  MidiPcmStream.field_K = -1;
                  var7Lifetime2 = 0;
                  ProgressMessageDialog.field_wb = -10;
                  if ((var21 != 0) &&
                    (0 > ProgressMessageDialog.field_wb)) {
                    ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                  }
                } else {
                  if (0 > ProgressMessageDialog.field_wb) {
                    ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                  }
                }
                if (!HintAndKeyboardSupport.field_b ||
                  !GuestPlayConfirmationForm.field_O[97] ||
                  !GuestPlayConfirmationForm.field_O[99]) {
                  if (!(0 >= ProgressMessageDialog.field_wb)) {
                    ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                    if (var21 != 0) {
                      var7Lifetime2 = 0;
                      MidiPcmStream.field_K = 1;
                      ProgressMessageDialog.field_wb = 10;
                    }
                  }
                } else {
                  var7Lifetime2 = 0;
                  MidiPcmStream.field_K = 1;
                  ProgressMessageDialog.field_wb = 10;
                }
              }
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[98] &&
                !MineHintAndSpriteState.field_c) {
                var13 = 1;
                if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a) {
                  var13 = 0;
                }
                if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var13 = 0;
                }
                if (10 * MidiPcmStream.field_K + PlaceSnowEditorTool.field_d > 165 &&
                  PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var13 = 0;
                }
                if (PlaceSnowEditorTool.field_d + 10 * MidiPcmStream.field_K < -165 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  var13 = 0;
                }
                if (var13 != 0) {
                  ProgressMessageDialog.field_wb = MidiPcmStream.field_K * 10;
                  PlaceRockEditorTool.field_f = 3;
                  AccountRequestState.field_k = -40;
                  MarkerSlider.playMineSound(10, -77);
                }
              }
              this.applyHorizontalMinerMovement(param0 + 16427);
              if (var2_int == 0) {
                PlaceRockEditorTool.field_f = 4;
              }
              if ((MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) ||
                MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) &&
                var2_int == 0) {
                PlaceRockEditorTool.field_f = 2;
                MarkerSlider.playMineSound(30, 59);
              }
              BoundedRandomAccessFile.field_f = BoundedRandomAccessFile.field_f - 1;
              if ((ProgressMessageDialog.field_wb == 0 ||
                var6Lifetime2 != 0 &&
                var7Lifetime2 != 0) && var2_int != 0) {
                PlaceRockEditorTool.field_f = 0;
              }
              if (!(BoundedRandomAccessFile.field_f >= 0) ||
                !(BoundedRandomAccessFile.field_f <= 2)) {
                BoundedRandomAccessFile.field_f = 2;
                FullscreenFrameDisposer.field_b = FullscreenFrameDisposer.field_b + 1;
                if (FullscreenFrameDisposer.field_b == 1 ||
                  FullscreenFrameDisposer.field_b == 4) {
                  MarkerSlider.playMineSound(31, -101);
                }
              }
              FullscreenFrameDisposer.field_b = FullscreenFrameDisposer.field_b % 7;
              PlaceGoldOreEditorTool.field_c = FullscreenFrameDisposer.field_b + 112;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19) &&
              (decompiledFrameRemainder18)) {
              if ((HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[96] ||
                (this.field_E == 2 ||
                this.field_E == 5)) && (MineEquipmentState.field_b[11] &&
                0 > PlaceSnowEditorTool.field_d &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_a &&
                PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_S)) {
                if (MineEditorShortcut.field_t >= 25) {
                  PlaceRockEditorTool.field_f = 10;
                  ProgressMessageDialog.field_wb = 50;
                  AccountRequestState.field_k = -10;
                  IncomingGamePacketState.field_d = 0;
                  if (var21 != 0) {
                    MineEditorShortcut.field_t = MineEditorShortcut.field_t + 2;
                  }
                } else {
                  MineEditorShortcut.field_t = MineEditorShortcut.field_t + 2;
                }
              }
              if ((HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[97] ||
                (this.field_E == 1 ||
                this.field_E == 4)) && (MineEquipmentState.field_b[11] &&
                PlaceSnowEditorTool.field_d > 0 &&
                PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_S)) {
                boolean decompiledSharedTail4 = !(25 > MineEditorShortcut.field_t);
                if (!decompiledSharedTail4) {
                  MineEditorShortcut.field_t = MineEditorShortcut.field_t + 2;
                  decompiledSharedTail4 = (var21 != 0);
                }
                if (decompiledSharedTail4) {
                  AccountRequestState.field_k = -10;
                  ProgressMessageDialog.field_wb = 50;
                  IncomingGamePacketState.field_d = 0;
                  PlaceRockEditorTool.field_f = 10;
                }
              }
              if (!HintAndKeyboardSupport.field_b ||
                !GuestPlayConfirmationForm.field_O[96]) {
                if (!(0 <= ProgressMessageDialog.field_wb)) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                  if (var21 != 0) {
                    ProgressMessageDialog.field_wb = -20;
                    MidiPcmStream.field_K = -1;
                  }
                }
              } else {
                ProgressMessageDialog.field_wb = -20;
                MidiPcmStream.field_K = -1;
              }
              if ((HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[98] ||
                (this.field_E == 5 ||
                this.field_E == 4)) &&
                -40 < AccountRequestState.field_k) {
                AccountRequestState.field_k = AccountRequestState.field_k - 1;
                if ((var21 != 0) &&
                  (AccountRequestState.field_k < 0)) {
                  AccountRequestState.field_k = AccountRequestState.field_k + 1;
                }
              } else {
                if (AccountRequestState.field_k < 0) {
                  AccountRequestState.field_k = AccountRequestState.field_k + 1;
                }
              }
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[97]) {
                ProgressMessageDialog.field_wb = 20;
                MidiPcmStream.field_K = 1;
                if ((var21 != 0) &&
                  (ProgressMessageDialog.field_wb > 0)) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                }
              } else {
                if (ProgressMessageDialog.field_wb > 0) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                }
              }
              if ((HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[99] ||
                var5Lifetime1 != 0) &&
                (var2_int == 0 &&
                AccountRequestState.field_k < 40)) {
                AccountRequestState.field_k = AccountRequestState.field_k + 1;
                if ((var21 != 0) &&
                  (AccountRequestState.field_k > 0)) {
                  AccountRequestState.field_k = AccountRequestState.field_k - 1;
                }
              } else {
                if (AccountRequestState.field_k > 0) {
                  AccountRequestState.field_k = AccountRequestState.field_k - 1;
                }
              }
              if ((HintAndKeyboardSupport.field_b &&
                !GuestPlayConfirmationForm.field_O[99] ||
                var5Lifetime1 != 0) &&
                (!GuestPlayConfirmationForm.field_O[98] &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].isSolidTile() &&
                var2_int == 0 &&
                AccountRequestState.field_k < 40)) {
                AccountRequestState.field_k = AccountRequestState.field_k + 1;
              }
              if ((HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[99] ||
                (var5Lifetime1 != 0 ||
                !GuestPlayConfirmationForm.field_O[98])) &&
                var2_int != 0) {
                PlaceRockEditorTool.field_f = 1;
                AccountRequestState.field_k = 0;
                IsaacRandom.field_i = 0;
              }
              if (var4Lifetime3 != 0 &&
                !MineEquipmentState.field_b[15]) {
                if (ProgressMessageDialog.field_wb * ProgressMessageDialog.field_wb > 400) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb / 2;
                }
                if (AccountRequestState.field_k * AccountRequestState.field_k > 400) {
                  AccountRequestState.field_k = AccountRequestState.field_k / 2;
                }
              }
              IsaacRandom.field_i = IsaacRandom.field_i + AccountRequestState.field_k;
              PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + ProgressMessageDialog.field_wb;
              if (!GuestPlayConfirmationForm.field_O[98] &&
                this.field_E != 5) {
                if (80 < PlaceSnowEditorTool.field_d &&
                  PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                  PlaceSnowEditorTool.field_d = 80;
                }
                if ((!(PlaceSnowEditorTool.field_d >= -80)) &&
                  (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile())) {
                  PlaceSnowEditorTool.field_d = -80;
                  if (var21 != 0) {
                    if (IsaacRandom.field_i > 40 &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                      IsaacRandom.field_i = 40;
                      AccountRequestState.field_k = 0;
                    }
                    if (IsaacRandom.field_i < -40 &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                      IsaacRandom.field_i = -40;
                      AccountRequestState.field_k = 0;
                    }
                  }
                }
              } else {
                if (IsaacRandom.field_i > 40 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                  IsaacRandom.field_i = 40;
                  AccountRequestState.field_k = 0;
                }
                if (IsaacRandom.field_i < -40 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                  IsaacRandom.field_i = -40;
                  AccountRequestState.field_k = 0;
                }
              }
              if (PlaceSnowEditorTool.field_d > 80 &&
                IsaacRandom.field_i < -40 &&
                PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                PlaceSnowEditorTool.field_d = 80;
              }
              if (-80 > PlaceSnowEditorTool.field_d &&
                -40 > IsaacRandom.field_i &&
                PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = -80;
              }
              if (PlaceSnowEditorTool.field_d > 80 &&
                IsaacRandom.field_i > 40 &&
                PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = 80;
              }
              if (PlaceSnowEditorTool.field_d < -80 &&
                40 < IsaacRandom.field_i &&
                PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                PlaceSnowEditorTool.field_d = -80;
              }
              if (GuestPlayConfirmationForm.field_O[98]) {
                if (PlaceSnowEditorTool.field_d > 80 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
                  PlaceSnowEditorTool.field_d = 80;
                }
                if ((!(PlaceSnowEditorTool.field_d >= -80)) &&
                  (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile())) {
                  PlaceSnowEditorTool.field_d = -80;
                  if (var21 != 0) {
                    if (40 < IsaacRandom.field_i &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                      AccountRequestState.field_k = 0;
                      IsaacRandom.field_i = 40;
                    }
                    if (-40 > IsaacRandom.field_i &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                      IsaacRandom.field_i = -40;
                      AccountRequestState.field_k = 0;
                    }
                  }
                }
              } else {
                if (40 < IsaacRandom.field_i &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                  AccountRequestState.field_k = 0;
                  IsaacRandom.field_i = 40;
                }
                if (-40 > IsaacRandom.field_i &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  IsaacRandom.field_i = -40;
                  AccountRequestState.field_k = 0;
                }
              }
              if (160 < PlaceSnowEditorTool.field_d) {
                PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d - 320;
                NanoFrameTimer.field_k = NanoFrameTimer.field_k + 1;
              }
              if (160 < IsaacRandom.field_i) {
                SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t + 1;
                IsaacRandom.field_i = IsaacRandom.field_i - 320;
              }
              if (-160 > PlaceSnowEditorTool.field_d) {
                PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + 320;
                NanoFrameTimer.field_k = NanoFrameTimer.field_k - 1;
              }
              if (IsaacRandom.field_i < -160) {
                SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t - 1;
                IsaacRandom.field_i = IsaacRandom.field_i + 320;
              }
              if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) &&
                !MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 0, 1) &&
                !MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 2, 1) &&
                !MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 3, 1) &&
                !MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 0, 1) &&
                !MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) &&
                !MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 2, 1) &&
                !MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 3, 1)) {
                PlaceRockEditorTool.field_f = 3;
              }
              BoundedRandomAccessFile.field_f = BoundedRandomAccessFile.field_f - 1;
              if (!(BoundedRandomAccessFile.field_f >= 0) ||
                !(BoundedRandomAccessFile.field_f <= 8)) {
                FullscreenFrameDisposer.field_b = FullscreenFrameDisposer.field_b + 1;
                BoundedRandomAccessFile.field_f = 8;
                if (Math.abs(ProgressMessageDialog.field_wb) > 5) {
                  BoundedRandomAccessFile.field_f = BoundedRandomAccessFile.field_f / 4;
                }
              }
              FullscreenFrameDisposer.field_b = FullscreenFrameDisposer.field_b % 5;
              PlaceGoldOreEditorTool.field_c = 32 + FullscreenFrameDisposer.field_b;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20) &&
              (decompiledFrameRemainder19)) {
              boolean decompiledFrameRemainder3 = true;
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[96] ||
                5 == this.field_E) {
                MidiPcmStream.field_K = -1;
                if (AchievementPopupEntry.field_o == 0) {
                  ProgressMessageDialog.field_wb = -20;
                  decompiledFrameRemainder3 = (var21 != 0);
                }
                if ((decompiledFrameRemainder3) &&
                  (!(-20 >= ProgressMessageDialog.field_wb))) {
                  ProgressMessageDialog.field_wb = -20;
                  if ((var21 != 0) &&
                    (ProgressMessageDialog.field_wb < 0)) {
                    ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                  }
                }
              } else {
                if (ProgressMessageDialog.field_wb < 0) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                }
              }
              if (AccountRequestState.field_k < 40 && (HintAndKeyboardSupport.field_b ||
                var5Lifetime1 != 0)) {
                AccountRequestState.field_k = AccountRequestState.field_k + 1;
              }
              if (HintAndKeyboardSupport.field_b &&
                GuestPlayConfirmationForm.field_O[97] ||
                this.field_E == 4) {
                if (AchievementPopupEntry.field_o != 0) {
                  if (!(ProgressMessageDialog.field_wb >= 20)) {
                    ProgressMessageDialog.field_wb = 20;
                    if (var21 != 0) {
                      ProgressMessageDialog.field_wb = 20;
                    }
                  }
                } else {
                  ProgressMessageDialog.field_wb = 20;
                }
                MidiPcmStream.field_K = 1;
                if ((var21 != 0) &&
                  (ProgressMessageDialog.field_wb > 0)) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                }
              } else {
                if (ProgressMessageDialog.field_wb > 0) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                }
              }
              IsaacRandom.field_i = IsaacRandom.field_i + AccountRequestState.field_k;
              PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + ProgressMessageDialog.field_wb;
              if (IsaacRandom.field_i > 0 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t + 1, 1, 0)) {
                  if (AchievementPopupEntry.field_o == 0 ||
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_E) {
                    MarkerSlider.playMineSound(32, 94);
                    if ((var21 != 0) &&
                      (AchievementPopupEntry.field_o == 1)) {
                      MarkerSlider.playMineSound(41, 119);
                    }
                  } else {
                    if (AchievementPopupEntry.field_o == 1) {
                      MarkerSlider.playMineSound(41, 119);
                    }
                  }
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_v &&
                    20 <= AccountRequestState.field_k &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_E) {
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_S = true;
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_r = 975;
                    if (BeveledFrameFactory.field_b) {
                      MineHintAndSpriteState.queueMineHintIfEligible(true, 28, SavedDataWriteRequest.field_t + 1 << 5, NanoFrameTimer.field_k << 5);
                    }
                  }
                }
                IsaacRandom.field_i = 0;
                AccountRequestState.field_k = 0;
              }
              if (IsaacRandom.field_i < 0 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                IsaacRandom.field_i = 0;
                AccountRequestState.field_k = 0;
              }
              if (Math.abs(PlaceSnowEditorTool.field_d) >= Math.abs(IsaacRandom.field_i) && (!HintAndKeyboardSupport.field_b ||
                !GuestPlayConfirmationForm.field_O[99])) {
                if (80 < PlaceSnowEditorTool.field_d &&
                  IsaacRandom.field_i < 0 &&
                  AccountRequestState.field_k <= 0 &&
                  PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  AccountRequestState.field_k = 0;
                  IsaacRandom.field_i = 0;
                }
                if (PlaceSnowEditorTool.field_d < -80 &&
                  0 > IsaacRandom.field_i &&
                  AccountRequestState.field_k <= 0 &&
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile()) {
                  IsaacRandom.field_i = 0;
                  AccountRequestState.field_k = 0;
                }
                if (80 < PlaceSnowEditorTool.field_d &&
                  IsaacRandom.field_i > 0 &&
                  AccountRequestState.field_k >= 0 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t + 1].field_v &&
                    AccountRequestState.field_k >= 20 &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].field_E) {
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].field_S = true;
                    PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_r = 975;
                    if (BeveledFrameFactory.field_b) {
                      MineHintAndSpriteState.queueMineHintIfEligible(true, 28, 1 + SavedDataWriteRequest.field_t << 5, 1 + NanoFrameTimer.field_k << 5);
                    }
                  }
                  AccountRequestState.field_k = 0;
                  IsaacRandom.field_i = 0;
                }
                if ((!(PlaceSnowEditorTool.field_d >= -80)) &&
                  (!(IsaacRandom.field_i <= 0)) &&
                  (!(AccountRequestState.field_k < 0)) &&
                  (PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile())) {
                  if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].field_v &&
                    AccountRequestState.field_k >= 20 &&
                    !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][1 + SavedDataWriteRequest.field_t].field_E) {
                    PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_S = true;
                    PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_r = 975;
                    if (BeveledFrameFactory.field_b) {
                      MineHintAndSpriteState.queueMineHintIfEligible(true, 28, 1 + SavedDataWriteRequest.field_t << 5, -1 + NanoFrameTimer.field_k << 5);
                    }
                  }
                  AccountRequestState.field_k = 0;
                  IsaacRandom.field_i = 0;
                  if (var21 != 0) {
                    if (PlaceSnowEditorTool.field_d > 80 &&
                      IsaacRandom.field_i < 0 &&
                      ProgressMessageDialog.field_wb >= 0 &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                      PlaceSnowEditorTool.field_d = 80;
                    }
                    if (PlaceSnowEditorTool.field_d < -80 &&
                      IsaacRandom.field_i < 0 &&
                      0 >= ProgressMessageDialog.field_wb &&
                      PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                      PlaceSnowEditorTool.field_d = -80;
                    }
                    if (PlaceSnowEditorTool.field_d > 80 &&
                      IsaacRandom.field_i > 0 &&
                      ProgressMessageDialog.field_wb >= 0 &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                      PlaceSnowEditorTool.field_d = 80;
                    }
                    if (PlaceSnowEditorTool.field_d < -80 &&
                      IsaacRandom.field_i > 0 &&
                      ProgressMessageDialog.field_wb <= 0 &&
                      PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                      PlaceSnowEditorTool.field_d = -80;
                    }
                  }
                }
              } else {
                if (PlaceSnowEditorTool.field_d > 80 &&
                  IsaacRandom.field_i < 0 &&
                  ProgressMessageDialog.field_wb >= 0 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  PlaceSnowEditorTool.field_d = 80;
                }
                if (PlaceSnowEditorTool.field_d < -80 &&
                  IsaacRandom.field_i < 0 &&
                  0 >= ProgressMessageDialog.field_wb &&
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  PlaceSnowEditorTool.field_d = -80;
                }
                if (PlaceSnowEditorTool.field_d > 80 &&
                  IsaacRandom.field_i > 0 &&
                  ProgressMessageDialog.field_wb >= 0 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  PlaceSnowEditorTool.field_d = 80;
                }
                if (PlaceSnowEditorTool.field_d < -80 &&
                  IsaacRandom.field_i > 0 &&
                  ProgressMessageDialog.field_wb <= 0 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                  PlaceSnowEditorTool.field_d = -80;
                }
              }
              stackIn_1669_0 = (1 != AchievementPopupEntry.field_o) ? 0 : 1;
              var8Lifetime1 = stackIn_1669_0;
              if (PlaceSnowEditorTool.field_d > 40 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = 40;
                if (var8Lifetime1 != 0 &&
                  ProgressMessageDialog.field_wb > 28 &&
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_v) {
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_S = true;
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_r = 975;
                  ProgressMessageDialog.field_wb = -10;
                  AccountRequestState.field_k = AccountRequestState.field_k - 10;
                  if (BeveledFrameFactory.field_b) {
                    MineHintAndSpriteState.queueMineHintIfEligible(true, 28, SavedDataWriteRequest.field_t << 5, 1 + NanoFrameTimer.field_k << 5);
                    if (var21 != 0) {
                      ProgressMessageDialog.field_wb = 0;
                    }
                  }
                } else {
                  ProgressMessageDialog.field_wb = 0;
                }
              }
              var9Lifetime1 = 0;
              if (PlaceSnowEditorTool.field_d < -40 &&
                PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = -40;
                if (var8Lifetime1 != 0 &&
                  ProgressMessageDialog.field_wb < -28 &&
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_v) {
                  PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_S = true;
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_r = 975;
                  ProgressMessageDialog.field_wb = 10;
                  AccountRequestState.field_k = AccountRequestState.field_k - 10;
                  if (BeveledFrameFactory.field_b) {
                    MineHintAndSpriteState.queueMineHintIfEligible(true, 28, SavedDataWriteRequest.field_t << 5, -1 + NanoFrameTimer.field_k << 5);
                    if (var21 != 0) {
                      ProgressMessageDialog.field_wb = 0;
                    }
                  }
                } else {
                  ProgressMessageDialog.field_wb = 0;
                }
              }
              if (PlaceSnowEditorTool.field_d > 160) {
                var9Lifetime1 = 1;
                NanoFrameTimer.field_k = NanoFrameTimer.field_k + 1;
                PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d - 320;
              }
              if (PlaceSnowEditorTool.field_d < -160) {
                NanoFrameTimer.field_k = NanoFrameTimer.field_k - 1;
                var9Lifetime1 = 1;
                PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + 320;
              }
              if (IsaacRandom.field_i > 160) {
                IsaacRandom.field_i = IsaacRandom.field_i - 320;
                var9Lifetime1 = 1;
                SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t + 1;
              }
              if (IsaacRandom.field_i < -160) {
                IsaacRandom.field_i = IsaacRandom.field_i + 320;
                SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t - 1;
                var9Lifetime1 = 1;
              }
              if (var9Lifetime1 != 0 &&
                var4Lifetime3 == 0 &&
                MineTile.field_O.hasOilInTile(SavedDataWriteRequest.field_t, 2, NanoFrameTimer.field_k)) {
                MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 4) + 57, 85);
              }
              boolean decompiledFrameRemainder2 = true;
              if (0 < AccountRequestState.field_k) {
                PlaceRockEditorTool.field_f = 4;
                decompiledFrameRemainder2 = (var21 != 0);
              }
              if ((decompiledFrameRemainder2) && (AccountRequestState.field_k == 0 &&
                ProgressMessageDialog.field_wb * ProgressMessageDialog.field_wb > 225)) {
                if (ProgressMessageDialog.field_wb < 0) {
                  ProgressMessageDialog.field_wb = -15;
                  if (var21 != 0) {
                    ProgressMessageDialog.field_wb = 15;
                  }
                } else {
                  ProgressMessageDialog.field_wb = 15;
                }
              }
              if (var2_int == 0 && (MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) ||
                MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1))) {
                if (BeveledFrameFactory.field_b) {
                  MineHintAndSpriteState.queueMineHintIfEligible(true, 17, SavedDataWriteRequest.field_t * 32, NanoFrameTimer.field_k * 32);
                }
                PlaceRockEditorTool.field_f = 2;
              }
              if (var2_int != 0) {
                PlaceRockEditorTool.field_f = 1;
              }
              if (!GuestPlayConfirmationForm.field_O[98] ||
                !GuestPlayConfirmationForm.field_O[49] ||
                !MineEquipmentState.field_b[20] ||
                !(10 < GuestPlayConfirmationForm.field_K)) {
                if ((!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 3)) &&
                  (ViewportSizingController.field_h == 15)) {
                  var13 = (640 + IsaacRandom.field_i * 4) / 320;
                  if (var13 == 4) {
                    var13--;
                  }
                  if (MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t + 1, 1, var13)) {
                    MineSplashSound.playRandomMineSplash(100);
                  }
                  if (var21 != 0) {
                    PlaceRockEditorTool.field_f = 12;
                  }
                }
              } else {
                PlaceRockEditorTool.field_f = 12;
              }
              if (PlaceRockEditorTool.field_f == 3) {
                PlaceGoldOreEditorTool.field_c = 7;
              }
              if (PlaceRockEditorTool.field_f == 4) {
                PlaceGoldOreEditorTool.field_c = 15;
              }
              PlaceGoldOreEditorTool.field_c = 41;
              if (-10 < AccountRequestState.field_k) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (AccountRequestState.field_k > -20) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (var2_int == 0) {
                break regionExit2;
              }
              PlaceGoldOreEditorTool.field_c = 45;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21) &&
              (decompiledFrameRemainder20)) {
              PlaceGoldOreEditorTool.field_c = 48;
              if (IncomingGamePacketState.field_d > 3) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (7 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
              if (IncomingGamePacketState.field_d == 4) {
                if (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_a &&
                  !PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_b) {
                  if (AchievementPopupEntry.field_o == 1) {
                    if (!PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_E) {
                      if (!PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_v) {
                        MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 3) + 54, param0 + 16598);
                        if (var21 != 0) {
                          MarkerSlider.playMineSound(51 + BufferedSocket.nextGameRandomInt((byte) -73, 3), -125);
                          MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 3) + 48, 71);
                          MarkerSlider.playMineSound(24, -105);
                        }
                      } else {
                        MarkerSlider.playMineSound(51 + BufferedSocket.nextGameRandomInt((byte) -73, 3), -125);
                        if (var21 != 0) {
                          MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 3) + 48, 71);
                          MarkerSlider.playMineSound(24, -105);
                        }
                      }
                    } else {
                      MarkerSlider.playMineSound(BufferedSocket.nextGameRandomInt((byte) -73, 3) + 48, 71);
                      if (var21 != 0) {
                        MarkerSlider.playMineSound(24, -105);
                      }
                    }
                  } else {
                    MarkerSlider.playMineSound(24, -105);
                  }
                  if (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_S) {
                    MarkerSlider.playMineSound(21, 106);
                    if ((var21 != 0) &&
                      (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_b)) {
                      MarkerSlider.playMineSound(23, -119);
                      if (BeveledFrameFactory.field_b) {
                        MineHintAndSpriteState.queueMineHintIfEligible(true, 2, 32 * this.field_N, 32 * this.field_db);
                      }
                    }
                  }
                } else {
                  if (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_b) {
                    MarkerSlider.playMineSound(23, -119);
                    if (BeveledFrameFactory.field_b) {
                      MineHintAndSpriteState.queueMineHintIfEligible(true, 2, 32 * this.field_N, 32 * this.field_db);
                    }
                  }
                }
              }
              if (7 == IncomingGamePacketState.field_d &&
                PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_a &&
                !PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_b) {
                boolean decompiledSharedTail3 = (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_S ||
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_v);
                if (!decompiledSharedTail3) {
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_S = true;
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_r = 975;
                  ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 3;
                  decompiledSharedTail3 = (var21 != 0);
                }
                if (decompiledSharedTail3) {
                  if (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_v) {
                    TextHotspotBounds.field_r = TextHotspotBounds.field_r + 1;
                    if (200 <= TextHotspotBounds.field_r) {
                      DelimitedTextRecord.unlockMineAchievement(24, 231, 3);
                    }
                  }
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_a = false;
                  ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 3;
                }
              }
              if (IncomingGamePacketState.field_d <= 10) {
                break regionExit2;
              }
              PlaceRockEditorTool.field_f = 0;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22) &&
              (decompiledFrameRemainder21)) {
              PlaceGoldOreEditorTool.field_c = 56;
              if (IncomingGamePacketState.field_d > 3) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (7 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
              if (IncomingGamePacketState.field_d == 5 &&
                PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_a &&
                !PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_b) {
                boolean decompiledSharedTail2 = (PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_S ||
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_v);
                if (!decompiledSharedTail2) {
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_S = true;
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_r = 975;
                  ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 3;
                  decompiledSharedTail2 = (var21 != 0);
                }
                if (decompiledSharedTail2) {
                  if (BeveledFrameFactory.field_b &&
                    PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_b) {
                    MineHintAndSpriteState.queueMineHintIfEligible(true, 2, this.field_N * 32, this.field_db * 32);
                  }
                  MarkerSlider.playMineSound(21, param0 ^ 16424);
                  PlaceSilverOreEditorTool.field_e[this.field_db][this.field_N].field_a = false;
                  ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb - 3;
                }
              }
              if (IncomingGamePacketState.field_d <= 10) {
                break regionExit2;
              }
              PlaceRockEditorTool.field_f = 3;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23) &&
              (decompiledFrameRemainder22)) {
              PlaceGoldOreEditorTool.field_c = 96;
              IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
              if (5 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 10) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d == 16) {
                var13Lifetime2 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 52);
                SocketArchiveNetworkClient.field_p[var13Lifetime2] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 11);
                SocketArchiveNetworkClient.field_p[var13Lifetime2].field_i = MidiPcmStream.field_K;
                if (MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
                  SocketArchiveNetworkClient.field_p[var13Lifetime2].field_g = -1;
                }
                MarkerSlider.playMineSound(0, param0 + 16391);
              }
              if (IncomingGamePacketState.field_d > 15) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 20) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 34) {
                if (GuestPlayConfirmationForm.field_O[81]) {
                  IncomingGamePacketState.field_d = 15;
                  PlaceGoldOreEditorTool.field_c = 98;
                  if (var21 != 0) {
                    PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
                  }
                } else {
                  PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
                }
              }
              if (IncomingGamePacketState.field_d <= 40) {
                break regionExit2;
              }
              PlaceRockEditorTool.field_f = 0;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if ((decompiledFrameRemainder24) &&
              (decompiledFrameRemainder23)) {
              var10Lifetime1 = MidiPcmStream.field_K + NanoFrameTimer.field_k;
              var11Lifetime1 = -16 + var10Lifetime1;
              if (var11Lifetime1 < 0) {
                var11Lifetime1 = -var11Lifetime1;
              }
              if (0 >= var10Lifetime1 ||
                var10Lifetime1 >= 31 ||
                !(0 < SavedDataWriteRequest.field_t) ||
                var10Lifetime1 <= 0 ||
                var10Lifetime1 >= 31 ||
                !((-1 + MineTile.field_t) > SavedDataWriteRequest.field_t) ||
                !(SavedDataWriteRequest.field_t > var11Lifetime1 / 2)) {
                PlaceRockEditorTool.field_f = 0;
                IncomingGamePacketState.field_d = 0;
                if (var21 == 0) {
                  break regionExit2;
                }
              }
              IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
              PlaceGoldOreEditorTool.field_c = 88;
              if (IncomingGamePacketState.field_d > 5) {
                PlaceGoldOreEditorTool.field_c = 89;
              }
              if (15 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = 90;
              }
              if (18 == IncomingGamePacketState.field_d) {
                boolean decompiledSharedTail1 = !(PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + MidiPcmStream.field_K][SavedDataWriteRequest.field_t].field_S);
                if (!decompiledSharedTail1) {
                  boolean decompiledSharedTail0 = !(!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 2 * MidiPcmStream.field_K][SavedDataWriteRequest.field_t].field_a);
                  if (!decompiledSharedTail0) {
                    PlaceSilverOreEditorTool.field_e[MidiPcmStream.field_K * 2 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a = true;
                    PlaceSilverOreEditorTool.field_e[MidiPcmStream.field_K * 1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a = false;
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + MidiPcmStream.field_K * 2][SavedDataWriteRequest.field_t].field_U = PlaceSilverOreEditorTool.field_e[MidiPcmStream.field_K * 1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_U;
                    PlaceSilverOreEditorTool.field_e[MidiPcmStream.field_K * 1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_U = -1;
                    PlaceSilverOreEditorTool.field_e[MidiPcmStream.field_K * 2 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_S = PlaceSilverOreEditorTool.field_e[1 * MidiPcmStream.field_K + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_S;
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + MidiPcmStream.field_K * 2][SavedDataWriteRequest.field_t].field_r = 1000;
                    SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 108)] = new MineEntity(MidiPcmStream.field_K * 1 + NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 8);
                    decompiledSharedTail0 = (var21 != 0);
                  }
                  if (decompiledSharedTail0) {
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1 * MidiPcmStream.field_K][SavedDataWriteRequest.field_t].field_a = false;
                  }
                  ProgressMessageDialog.field_wb = 50 * MidiPcmStream.field_K;
                  PlaceRockEditorTool.field_f = 3;
                  AccountRequestState.field_k = -10;
                  decompiledSharedTail1 = (var21 != 0);
                }
                if (decompiledSharedTail1) {
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + MidiPcmStream.field_K][SavedDataWriteRequest.field_t].field_S = true;
                  PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + MidiPcmStream.field_K][SavedDataWriteRequest.field_t].field_r = 1000;
                }
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 60)] = new MineEntity(MidiPcmStream.field_K * 1 + NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 8);
              }
              if (IncomingGamePacketState.field_d <= 20) {
                break regionExit2;
              }
              PlaceRockEditorTool.field_f = 0;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            if (decompiledFrameRemainder24) {
              PlaceGoldOreEditorTool.field_c = 128;
              IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
              if (IncomingGamePacketState.field_d > 5) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 10) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (15 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 20) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (30 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (35 < IncomingGamePacketState.field_d) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 40) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 45) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c - 2;
              }
              if (IncomingGamePacketState.field_d > 50) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d > 55) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (IncomingGamePacketState.field_d <= 60) {
                break regionExit2;
              }
              PlaceRockEditorTool.field_f = 0;
              if (var21 == 0) {
                break regionExit2;
              }
            }
            MarkerSlider.playMineSound(35, param0 + 16440);
            IncomingGamePacketState.field_d = IncomingGamePacketState.field_d + 1;
            if (IncomingGamePacketState.field_d > 5) {
              PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              IncomingGamePacketState.field_d = 0;
            }
            if (!(PlaceGoldOreEditorTool.field_c >= 0) ||
              !(ProgressMessageDialog.field_tb.length > PlaceGoldOreEditorTool.field_c)) {
              PlaceGoldOreEditorTool.field_c = 0;
            }
            if (GuestPlayConfirmationForm.field_K > 0) {
              GuestPlayConfirmationForm.field_K = GuestPlayConfirmationForm.field_K - 1;
            }
            if (HintAndKeyboardSupport.field_b &&
              GuestPlayConfirmationForm.field_O[96]) {
              MidiPcmStream.field_K = -1;
              ProgressMessageDialog.field_wb = -10;
            }
            if (HintAndKeyboardSupport.field_b &&
              GuestPlayConfirmationForm.field_O[97]) {
              ProgressMessageDialog.field_wb = 10;
              MidiPcmStream.field_K = 1;
            }
            if (MineTile.hasGasAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
              MineTile.field_O.clearGasAndTrailInTile(NanoFrameTimer.field_k, param0 ^ 16506, SavedDataWriteRequest.field_t);
              dupTemp$2 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 73);
              dupTemp$3 = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 16);
              SocketArchiveNetworkClient.field_p[dupTemp$2] = dupTemp$3;
              var13_ref_gfLifetime1 = dupTemp$3;
              var13_ref_gfLifetime1.field_b = 250;
            }
            if (GuestPlayConfirmationForm.field_K > 0 &&
              HintAndKeyboardSupport.field_b &&
              GuestPlayConfirmationForm.field_O[98] &&
              GuestPlayConfirmationForm.field_O[49]) {
              stackIn_2099_0 = 1;
            } else {
              stackIn_2099_0 = 0;
            }
            var12 = stackIn_2099_0;
            if (var12 != 0 &&
              AccountRequestState.field_k > -80) {
              AccountRequestState.field_k = AccountRequestState.field_k - 1;
              if ((var21 != 0) &&
                (40 > AccountRequestState.field_k)) {
                AccountRequestState.field_k = AccountRequestState.field_k + 1;
              }
            } else {
              if (40 > AccountRequestState.field_k) {
                AccountRequestState.field_k = AccountRequestState.field_k + 1;
              }
            }
            if (!GuestPlayConfirmationForm.field_O[98] ||
              GuestPlayConfirmationForm.field_K == 0) {
              if (var2_int != 0) {
                PlaceRockEditorTool.field_f = 1;
                AccountRequestState.field_k = 0;
                IsaacRandom.field_i = 0;
                if (var21 != 0) {
                  PlaceRockEditorTool.field_f = 4;
                }
              } else {
                PlaceRockEditorTool.field_f = 4;
              }
            }
            PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + ProgressMessageDialog.field_wb;
            IsaacRandom.field_i = IsaacRandom.field_i + AccountRequestState.field_k;
            if ((var4Lifetime3 != 0 ||
              !(MineEditorShortcut.field_s <= 0)) && (var12 != 0 &&
              !MineEquipmentState.field_b[15])) {
              TextLayout.field_e = 40;
              PlaceRockEditorTool.field_f = 13;
            }
            if (var12 != 0) {
              if (IsaacRandom.field_i > 40 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
                IsaacRandom.field_i = 40;
                AccountRequestState.field_k = 0;
              }
              if ((!(IsaacRandom.field_i >= -40)) &&
                (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].isSolidTile())) {
                AccountRequestState.field_k = 0;
                IsaacRandom.field_i = -40;
                if (var21 != 0) {
                  if (PlaceSnowEditorTool.field_d > 80 &&
                    PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = 80;
                  }
                  if (PlaceSnowEditorTool.field_d < -80 &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = -80;
                  }
                }
              }
            } else {
              if (PlaceSnowEditorTool.field_d > 80 &&
                PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = 80;
              }
              if (PlaceSnowEditorTool.field_d < -80 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = -80;
              }
            }
            if (80 < PlaceSnowEditorTool.field_d &&
              -40 > IsaacRandom.field_i &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
              PlaceSnowEditorTool.field_d = 80;
            }
            if (PlaceSnowEditorTool.field_d < -80 &&
              -40 > IsaacRandom.field_i &&
              PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile()) {
              PlaceSnowEditorTool.field_d = -80;
            }
            if (PlaceSnowEditorTool.field_d > 80 &&
              IsaacRandom.field_i > 40 &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t + 1].isSolidTile()) {
              PlaceSnowEditorTool.field_d = 80;
            }
            if (PlaceSnowEditorTool.field_d < -80 &&
              IsaacRandom.field_i > 40 &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
              PlaceSnowEditorTool.field_d = -80;
            }
            if (var12 == 0) {
              if (40 < IsaacRandom.field_i &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].isSolidTile()) {
                IsaacRandom.field_i = 40;
                AccountRequestState.field_k = 0;
              }
              if ((!(-40 <= IsaacRandom.field_i)) &&
                (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].isSolidTile())) {
                IsaacRandom.field_i = -40;
                AccountRequestState.field_k = 0;
                if (var21 != 0) {
                  if (PlaceSnowEditorTool.field_d > 80 &&
                    PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = 80;
                  }
                  if (PlaceSnowEditorTool.field_d < -80 &&
                    PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                    PlaceSnowEditorTool.field_d = -80;
                  }
                }
              }
            } else {
              if (PlaceSnowEditorTool.field_d > 80 &&
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = 80;
              }
              if (PlaceSnowEditorTool.field_d < -80 &&
                PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
                PlaceSnowEditorTool.field_d = -80;
              }
            }
            if (PlaceSnowEditorTool.field_d > 160) {
              NanoFrameTimer.field_k = NanoFrameTimer.field_k + 1;
              PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d - 320;
            }
            if (IsaacRandom.field_i > 160) {
              IsaacRandom.field_i = IsaacRandom.field_i - 320;
              SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t + 1;
            }
            if (PlaceSnowEditorTool.field_d < -160) {
              NanoFrameTimer.field_k = NanoFrameTimer.field_k - 1;
              PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + 320;
            }
            if (IsaacRandom.field_i < -160) {
              IsaacRandom.field_i = IsaacRandom.field_i + 320;
              SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t - 1;
            }
            if (MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
              PlaceRockEditorTool.field_f = 2;
            }
          }
          boolean decompiledFrameRemainder1 = true;
          if (MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) ||
            MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) ||
            MineTile.hasGasAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) &&
            !MineEquipmentState.field_b[3]) {
            boolean decompiledFrameRemainder0 = true;
            if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) &&
              MineTile.hasGasAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) &&
              DequeWidgetContainer.field_E > 300 &&
              !MineEquipmentState.field_b[3]) {
              if (BeveledFrameFactory.field_b &&
                !ByteStorage.isMineHintShownOrSaved(16, 11764)) {
                var6Lifetime3 = 32 * NanoFrameTimer.field_k + PlaceSnowEditorTool.field_d / 10;
                var7Lifetime3 = IsaacRandom.field_i / 10 + 32 * SavedDataWriteRequest.field_t;
                var8Lifetime2 = -GzipDecompressor.field_a.field_x + (var6Lifetime3 - 1);
                var9Lifetime2 = -1 + var7Lifetime3;
                MineHintAndSpriteState.queueMineHintIfEligible(true, 16, -(GameCanvasState.field_b[3].field_A >> 1) + (GzipDecompressor.field_a.field_A >> 1) + var9Lifetime2, -GameCanvasState.field_b[3].field_y + var8Lifetime2);
              }
              DequeWidgetContainer.field_E = 300;
              decompiledFrameRemainder0 = (var21 != 0);
            }
            if ((decompiledFrameRemainder0) &&
              (BeveledFrameFactory.field_b)) {
              if (!MineEquipmentState.field_b[2] &&
                !MineEquipmentState.field_b[19] ||
                !(DequeWidgetContainer.field_E < 950)) {
                if ((!MineEquipmentState.field_b[2]) &&
                  (!(450 <= DequeWidgetContainer.field_E)) &&
                  (!ByteStorage.isMineHintShownOrSaved(9, 11764))) {
                  var6Lifetime3Lifetime1 = PlaceSnowEditorTool.field_d / 10 + NanoFrameTimer.field_k * 32;
                  var7Lifetime3Lifetime1 = IsaacRandom.field_i / 10 + 32 * SavedDataWriteRequest.field_t;
                  var8Lifetime2Lifetime1 = -1 - GzipDecompressor.field_a.field_x + var6Lifetime3Lifetime1;
                  var9Lifetime2Lifetime1 = -1 + var7Lifetime3Lifetime1;
                  MineHintAndSpriteState.queueMineHintIfEligible(true, 9, -(GameCanvasState.field_b[3].field_A >> 1) + (GzipDecompressor.field_a.field_A >> 1) + var9Lifetime2Lifetime1, var8Lifetime2Lifetime1 - GameCanvasState.field_b[3].field_y);
                }
              } else {
                if (!ByteStorage.isMineHintShownOrSaved(9, 11764)) {
                  var6Lifetime3Lifetime1 = PlaceSnowEditorTool.field_d / 10 + NanoFrameTimer.field_k * 32;
                  var7Lifetime3Lifetime1 = IsaacRandom.field_i / 10 + 32 * SavedDataWriteRequest.field_t;
                  var8Lifetime2Lifetime1 = -1 - GzipDecompressor.field_a.field_x + var6Lifetime3Lifetime1;
                  var9Lifetime2Lifetime1 = -1 + var7Lifetime3Lifetime1;
                  MineHintAndSpriteState.queueMineHintIfEligible(true, 9, -(GameCanvasState.field_b[3].field_A >> 1) + (GzipDecompressor.field_a.field_A >> 1) + var9Lifetime2Lifetime1, var8Lifetime2Lifetime1 - GameCanvasState.field_b[3].field_y);
                }
              }
            }
            DequeWidgetContainer.field_E = DequeWidgetContainer.field_E - 1;
            if ((DequeWidgetContainer.field_E >= 0) &&
              (decompiledFrameRemainder1 = !(DequeWidgetContainer.field_E % 50 <= 5)) &&
              (decompiledFrameRemainder1 = !(DequeWidgetContainer.field_E % 50 >= 30))) {
              decompiledFrameRemainder1 = !(DequeWidgetContainer.field_E >= 300);
            }
            if (decompiledFrameRemainder1) {
              PlaceGoldOreEditorTool.field_c = 55;
              if (MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
                PlaceGoldOreEditorTool.field_c = 63;
              }
              if (!(DequeWidgetContainer.field_E >= 0)) {
                if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) {
                  if ((!MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) &&
                    (decompiledFrameRemainder1 = !(!MineTile.hasGasAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)))) {
                    PlaceRockEditorTool.setMineRunEndState((byte) -38, 2);
                    decompiledFrameRemainder1 = (var21 != 0);
                  }
                  if (decompiledFrameRemainder1) {
                    PlaceRockEditorTool.setMineRunEndState((byte) -38, 11);
                    if (var21 != 0) {
                      PlaceRockEditorTool.setMineRunEndState((byte) -38, 1);
                      DequeWidgetContainer.field_E = 500;
                      if (MineEquipmentState.field_b[2]) {
                        DequeWidgetContainer.field_E = 1000;
                      }
                      if (MineEquipmentState.field_b[19]) {
                        DequeWidgetContainer.field_E = 2000;
                      }
                    }
                  }
                } else {
                  PlaceRockEditorTool.setMineRunEndState((byte) -38, 1);
                  if (var21 != 0) {
                    DequeWidgetContainer.field_E = 500;
                    if (MineEquipmentState.field_b[2]) {
                      DequeWidgetContainer.field_E = 1000;
                    }
                    if (MineEquipmentState.field_b[19]) {
                      DequeWidgetContainer.field_E = 2000;
                    }
                  }
                }
              }
            }
          } else {
            DequeWidgetContainer.field_E = 500;
            if (MineEquipmentState.field_b[2]) {
              DequeWidgetContainer.field_E = 1000;
            }
            if (MineEquipmentState.field_b[19]) {
              DequeWidgetContainer.field_E = 2000;
            }
          }
          if (MineEquipmentState.field_b[16] ||
            1 != AchievementPopupEntry.field_o ||
            !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_A) {
            if ((!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1)) &&
              (!MineTile.hasOilAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1))) {
              Bzip2State.field_C = Bzip2State.field_C + 1;
              if (!(Bzip2State.field_C <= 0)) {
                Bzip2State.field_C = 0;
                if (var21 != 0) {
                  Bzip2State.field_C = Bzip2State.field_C - 1;
                  if (BeveledFrameFactory.field_b &&
                    !ByteStorage.isMineHintShownOrSaved(29, 11764)) {
                    var6Lifetime4 = 32 * NanoFrameTimer.field_k + PlaceSnowEditorTool.field_d / 10;
                    var7Lifetime4 = IsaacRandom.field_i / 10 + 32 * SavedDataWriteRequest.field_t;
                    var8Lifetime3 = 28 + var6Lifetime4;
                    var9Lifetime3 = -1 + var7Lifetime4;
                    MineHintAndSpriteState.queueMineHintIfEligible(true, 29, var9Lifetime3 + 8 - (GameCanvasState.field_b[3].field_A >> 1), var8Lifetime3 - 2);
                  }
                  if (-300 > Bzip2State.field_C &&
                    15 == ViewportSizingController.field_h) {
                    if (ValidatedTextField.field_V) {
                      Bzip2State.field_C = -300;
                    }
                    PlaceRockEditorTool.setMineRunEndState((byte) -38, 8);
                  }
                }
              }
            }
          } else {
            Bzip2State.field_C = Bzip2State.field_C - 1;
            if (BeveledFrameFactory.field_b &&
              !ByteStorage.isMineHintShownOrSaved(29, 11764)) {
              var6Lifetime4 = 32 * NanoFrameTimer.field_k + PlaceSnowEditorTool.field_d / 10;
              var7Lifetime4 = IsaacRandom.field_i / 10 + 32 * SavedDataWriteRequest.field_t;
              var8Lifetime3 = 28 + var6Lifetime4;
              var9Lifetime3 = -1 + var7Lifetime4;
              MineHintAndSpriteState.queueMineHintIfEligible(true, 29, var9Lifetime3 + 8 - (GameCanvasState.field_b[3].field_A >> 1), var8Lifetime3 - 2);
            }
            if (-300 > Bzip2State.field_C &&
              15 == ViewportSizingController.field_h) {
              if (ValidatedTextField.field_V) {
                Bzip2State.field_C = -300;
              }
              PlaceRockEditorTool.setMineRunEndState((byte) -38, 8);
            }
          }
          if (!(MineTile.getLavaLevelAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 1, 1) <= 0) ||
            !(MineTile.getLavaLevelAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 2, 2) <= 0)) {
            PlaceRockEditorTool.setMineRunEndState((byte) -38, 3);
          }
          var6Lifetime5 = MineTile.hasBurningOilNearMiner() ? 1 : 0;
          if (ViewportSizingController.field_h == 15 &&
            HuffmanDecoder.field_b == 0 &&
            var6Lifetime5 != 0) {
            HuffmanDecoder.field_b = 30;
          }
          var7Lifetime5 = MineTile.field_O.hasOilInTile(SavedDataWriteRequest.field_t, 2, NanoFrameTimer.field_k) ? 1 : 0;
          if (HuffmanDecoder.field_b > 0 && (var2_int != 0 ||
            var6Lifetime5 != 0 ||
            var7Lifetime5 != 0)) {
            if (var6Lifetime5 == 0 &&
              var7Lifetime5 != 0) {
              var8_ref_gf = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 16);
              var8_ref_gf.field_b = 250;
              SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 53)] = var8_ref_gf;
              HuffmanDecoder.field_b = 1;
            }
            fieldTemp$4 = HuffmanDecoder.field_b - 1;
            HuffmanDecoder.field_b = HuffmanDecoder.field_b - 1;
            if (fieldTemp$4 == 0) {
              PlaceRockEditorTool.setMineRunEndState((byte) -38, 12);
            }
          }
          if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
            !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_v &&
            !MineEquipmentState.field_b[7]) {
            PlaceRockEditorTool.setMineRunEndState((byte) -38, 4);
          }
          if (ArchiveNetworkClient.field_h != -1) {
            PlaceGoldOreEditorTool.field_c = ArchiveNetworkClient.field_h;
            LoginPanel.field_I = LoginPanel.field_I + 1;
            if (ArchiveNetworkClient.field_h < 5 &&
              ArchiveNetworkClient.field_h >= 0) {
              PlaceGoldOreEditorTool.field_c = 4 * ArchiveNetworkClient.field_h + 64;
              if (LoginPanel.field_I > 5) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (LoginPanel.field_I > 10) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
            }
            if (ArchiveNetworkClient.field_h == 5) {
              PlaceGoldOreEditorTool.field_c = 0;
              if (5 < LoginPanel.field_I) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
              if (10 < LoginPanel.field_I) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c + 1;
              }
            }
            if (-1 > ArchiveNetworkClient.field_h) {
              PlaceGoldOreEditorTool.field_c = 3 + ArchiveNetworkClient.field_h;
              if (5 < LoginPanel.field_I) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c - 1;
              }
              if (LoginPanel.field_I > 10) {
                PlaceGoldOreEditorTool.field_c = PlaceGoldOreEditorTool.field_c - 1;
              }
            }
            if (50 < LoginPanel.field_I) {
              LoginPanel.field_I = 0;
              ArchiveNetworkClient.field_h = -1;
            }
          }
          stackIn_2601_0 = PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t];
          if (!MineEquipmentState.field_b[6]) {
            stackIn_2602_1 = 180;
          } else {
            stackIn_2602_1 = 255;
          }
          boolean decompiledFrameRemainder13 = true;
          stackIn_2601_0.field_i = stackIn_2602_1;
          PlaceSilverOreEditorTool.field_e[16][0].field_i = 255;
          PlaceSilverOreEditorTool.field_e[16][1].field_i = 255;
          PlaceSilverOreEditorTool.field_e[16][2].field_i = 255;
          PlaceSilverOreEditorTool.field_e[16][3].field_i = 255;
          PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_V = true;
          PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_e = true;
          var8Lifetime4 = GuestPlayConfirmationForm.field_O[83] ? 1 : 0;
          var9Lifetime4 = -1;
          var10Lifetime2 = -1;
          if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[HintAndKeyboardSupport.field_e] ||
            var8Lifetime4 != 0 &&
            GuestPlayConfirmationForm.field_O[96] &&
            GuestPlayConfirmationForm.field_O[98])) {
            stackIn_2618_0 = 1;
            decompiledFrameRemainder13 = false;
          }
          else {
            stackIn_2618_0 = 0;
          }
          regionExit5: {
            var11Lifetime2 = stackIn_2618_0;
            if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[TextHotspotBounds.field_w] ||
              var8Lifetime4 != 0 &&
              GuestPlayConfirmationForm.field_O[98] &&
              !GuestPlayConfirmationForm.field_O[96] &&
              !GuestPlayConfirmationForm.field_O[97])) {
              stackIn_2637_0 = 1;
              break regionExit5;
            }
            stackIn_2637_0 = 0;
          }
          regionExit6: {
            var12Lifetime1 = stackIn_2637_0;
            if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[IndexedSpriteState.field_l] ||
              var8Lifetime4 != 0 &&
              GuestPlayConfirmationForm.field_O[97] &&
              GuestPlayConfirmationForm.field_O[98])) {
              stackIn_2653_0 = 1;
              break regionExit6;
            }
            stackIn_2653_0 = 0;
          }
          regionExit7: {
            var13Lifetime1 = stackIn_2653_0;
            if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[PlaceEffluviumOreEditorTool.field_g] ||
              var8Lifetime4 != 0 &&
              GuestPlayConfirmationForm.field_O[96] &&
              GuestPlayConfirmationForm.field_O[99])) {
              stackIn_2669_0 = 1;
              break regionExit7;
            }
            stackIn_2669_0 = 0;
          }
          regionExit8: {
            var14Lifetime1 = stackIn_2669_0;
            if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[SecondaryNodeDeque.field_c] ||
              var8Lifetime4 != 0 &&
              GuestPlayConfirmationForm.field_O[99] &&
              !GuestPlayConfirmationForm.field_O[96] &&
              !GuestPlayConfirmationForm.field_O[97])) {
              stackIn_2688_0 = 1;
              break regionExit8;
            }
            stackIn_2688_0 = 0;
          }
          regionExit9: {
            var15 = stackIn_2688_0;
            if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[WhirlpoolHasher.field_a] ||
              var8Lifetime4 != 0 &&
              GuestPlayConfirmationForm.field_O[97] &&
              GuestPlayConfirmationForm.field_O[99])) {
              stackIn_2704_0 = 1;
              break regionExit9;
            }
            stackIn_2704_0 = 0;
          }
          regionExit10: {
            var16 = stackIn_2704_0;
            if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[MineAudioAndAssetSupport.field_f] ||
              var8Lifetime4 != 0 &&
              GuestPlayConfirmationForm.field_O[96] &&
              !GuestPlayConfirmationForm.field_O[98] &&
              !GuestPlayConfirmationForm.field_O[99])) {
              stackIn_2723_0 = 1;
              break regionExit10;
            }
            stackIn_2723_0 = 0;
          }
          boolean decompiledFrameRemainder12 = true;
          var17 = stackIn_2723_0;
          if (HintAndKeyboardSupport.field_b && (GuestPlayConfirmationForm.field_O[SpriteState.field_v] ||
            var8Lifetime4 != 0 &&
            GuestPlayConfirmationForm.field_O[97] &&
            !GuestPlayConfirmationForm.field_O[98] &&
            !GuestPlayConfirmationForm.field_O[99])) {
            stackIn_2742_0 = 1;
            decompiledFrameRemainder12 = false;
          }
          else {
            stackIn_2742_0 = 0;
          }
          var18 = stackIn_2742_0;
          if (var11Lifetime2 != 0 ||
            var12Lifetime1 != 0 ||
            var13Lifetime1 != 0 ||
            var17 != 0 ||
            var18 != 0 ||
            var14Lifetime1 != 0 ||
            var15 != 0 ||
            var16 != 0) {
            ReflectionCheckRequest.markMineHintShownDuringRun(8, param0 ^ -16481);
          }
          stackIn_2771_0 = (PlaceRockEditorTool.field_f > 1) ? 0 : 1;
          var19 = stackIn_2771_0;
          if ((var11Lifetime2 != 0 ||
            this.field_U == 5) && (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a)) {
            PlaceRockEditorTool.field_f = 7;
            IncomingGamePacketState.field_d = 0;
            var19 = 0;
            var9Lifetime4 = NanoFrameTimer.field_k - 1;
            var10Lifetime2 = SavedDataWriteRequest.field_t;
            MidiPcmStream.field_K = -1;
          }
          if ((var14Lifetime1 != 0 ||
            this.field_U == 3) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_a)) {
            var10Lifetime2 = SavedDataWriteRequest.field_t;
            IncomingGamePacketState.field_d = 0;
            MidiPcmStream.field_K = -1;
            var19 = 0;
            var9Lifetime4 = NanoFrameTimer.field_k - 1;
            PlaceRockEditorTool.field_f = 7;
          }
          if ((var13Lifetime1 != 0 ||
            this.field_U == 5) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_a &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a)) {
            PlaceRockEditorTool.field_f = 7;
            IncomingGamePacketState.field_d = 0;
            MidiPcmStream.field_K = 1;
            var19 = 0;
            var10Lifetime2 = SavedDataWriteRequest.field_t;
            var9Lifetime4 = NanoFrameTimer.field_k + 1;
          }
          if (var16 != 0 &&
            var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_a) {
            var19 = 0;
            IncomingGamePacketState.field_d = 0;
            MidiPcmStream.field_K = 1;
            var9Lifetime4 = NanoFrameTimer.field_k + 1;
            PlaceRockEditorTool.field_f = 7;
            var10Lifetime2 = SavedDataWriteRequest.field_t;
          }
          if ((var11Lifetime2 != 0 ||
            5 == this.field_U) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a)) {
            var9Lifetime4 = NanoFrameTimer.field_k - 1;
            IncomingGamePacketState.field_d = 0;
            MidiPcmStream.field_K = -1;
            var10Lifetime2 = -1 + SavedDataWriteRequest.field_t;
            PlaceRockEditorTool.field_f = 7;
          }
          if ((var17 != 0 ||
            4 == this.field_U) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_a)) {
            MidiPcmStream.field_K = -1;
            var9Lifetime4 = NanoFrameTimer.field_k - 1;
            var10Lifetime2 = SavedDataWriteRequest.field_t;
            PlaceRockEditorTool.field_f = 7;
            IncomingGamePacketState.field_d = 0;
          }
          if ((var14Lifetime1 != 0 ||
            this.field_U == 3) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].field_a)) {
            var9Lifetime4 = NanoFrameTimer.field_k - 1;
            IncomingGamePacketState.field_d = 0;
            PlaceRockEditorTool.field_f = 7;
            MidiPcmStream.field_K = -1;
            var10Lifetime2 = SavedDataWriteRequest.field_t + 1;
          }
          if ((var13Lifetime1 != 0 ||
            this.field_U == 5) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a)) {
            PlaceRockEditorTool.field_f = 7;
            MidiPcmStream.field_K = 1;
            var10Lifetime2 = SavedDataWriteRequest.field_t - 1;
            IncomingGamePacketState.field_d = 0;
            var9Lifetime4 = 1 + NanoFrameTimer.field_k;
          }
          if ((var18 != 0 ||
            this.field_U == 1) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_a)) {
            MidiPcmStream.field_K = 1;
            IncomingGamePacketState.field_d = 0;
            var9Lifetime4 = 1 + NanoFrameTimer.field_k;
            var10Lifetime2 = SavedDataWriteRequest.field_t;
            PlaceRockEditorTool.field_f = 7;
          }
          if (var16 != 0 &&
            var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_a) {
            var9Lifetime4 = NanoFrameTimer.field_k + 1;
            var10Lifetime2 = SavedDataWriteRequest.field_t + 1;
            MidiPcmStream.field_K = 1;
            IncomingGamePacketState.field_d = 0;
            PlaceRockEditorTool.field_f = 7;
          }
          if ((var12Lifetime1 != 0 ||
            5 == this.field_U) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a)) {
            var10Lifetime2 = SavedDataWriteRequest.field_t - 1;
            var9Lifetime4 = NanoFrameTimer.field_k;
            MidiPcmStream.field_K = 1;
            PlaceRockEditorTool.field_f = 7;
            IncomingGamePacketState.field_d = 0;
          }
          if ((var15 != 0 ||
            this.field_U == 2) &&
            (var19 != 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_a)) {
            var10Lifetime2 = 1 + SavedDataWriteRequest.field_t;
            PlaceRockEditorTool.field_f = 7;
            IncomingGamePacketState.field_d = 0;
            var9Lifetime4 = NanoFrameTimer.field_k;
          }
          if (MineEquipmentState.field_b[5]) {
            stackIn_2934_0 = (4 < PlaceRockEditorTool.field_f) ? 0 : 1;
            var20 = stackIn_2934_0;
            if (var17 != 0 &&
              var20 != 0 &&
              PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a) {
              MarkerSlider.playMineSound(22, 30);
              var9Lifetime4 = -1 + NanoFrameTimer.field_k;
              var10Lifetime2 = SavedDataWriteRequest.field_t;
              IncomingGamePacketState.field_d = 0;
              PlaceRockEditorTool.field_f = 8;
              MidiPcmStream.field_K = -1;
            }
            if (var18 != 0 &&
              var20 != 0 &&
              PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a) {
              MarkerSlider.playMineSound(22, 33);
              IncomingGamePacketState.field_d = 0;
              PlaceRockEditorTool.field_f = 8;
              var9Lifetime4 = 1 + NanoFrameTimer.field_k;
              var10Lifetime2 = SavedDataWriteRequest.field_t;
              MidiPcmStream.field_K = 1;
            }
          }
          if (var9Lifetime4 >= 1 &&
            var10Lifetime2 > 1 &&
            var9Lifetime4 < 31 &&
            MineTile.field_t > var10Lifetime2) {
            this.field_db = var9Lifetime4;
            this.field_N = var10Lifetime2;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.PA(" + param0 + ')');
        }
    }

    private final void initializeMineEditorTools(byte param0) {
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        MineEditorAction[] var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        var4 = field_ab;
        try {
          if (AgeValidator.field_j >= 2) {
            AsyncUrlDownload.setMineEditorFont(-673, MineAchievementMenu.field_d);
            PlaceFreeziumOreEditorTool.field_a = new MineEditorTools();
            var2 = PlaceFreeziumOreEditorTool.field_a.getEditorInputTools(-27555);
            var3 = 0;
            while (var2.length > var3) {
              FullscreenStatusDialog.registerMineEditorShortcut(var2[var3], (byte) -115);
              var3++;
              if (var4 != 0) {
                return;
              }
            }
          }
          if (param0 < 64) {
            this.field_N = 54;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "MinerDisturbance.LA(" + param0 + ')');
        }
    }

    private final void setTicksSinceExplosion(byte param0, int param1) {
        try {
          TitleMusicAndTextSupport.field_d = 38054639 ^ param1;
          if (param0 > -11) {
            this.field_W = 127;
          }
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "MinerDisturbance.IA(" + param0 + ',' + param1 + ')');
        }
    }

    private final void loadCommonMineAssets(int param0) {
        Sprite[] array$2 = null;
        Sprite[] array$3 = null;
        int var2_int = 0;
        double var2_double = 0.0;
        double var4 = 0.0;
        double var6 = 0.0;
        int var8_int = 0;
        IndexedSprite[] var8 = null;
        int[] var9 = null;
        int var9_int = 0;
        IndexedSprite[] var9_array = null;
        int var10_int = 0;
        IndexedSprite[] var10 = null;
        int[] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int stackIn_21_0 = 0;
        int stackIn_21_1 = 0;
        int stackIn_36_0 = 0;
        int stackIn_38_0 = 0;
        int stackIn_38_1 = 0;
        int stackIn_53_0 = 0;
        IndexedSprite[] stackIn_81_0 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int stackIn_21_0Lifetime1;
        int stackIn_21_1Lifetime1;
        int stackIn_21_0Lifetime1Lifetime1;
        int stackIn_21_1Lifetime1Lifetime1;
        var13 = field_ab;
        try {
          if (PlaceMythEditorTool.field_a <= 0) {
            FillGasEditorTool.field_c = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("screenshots", "membersexpansion", MarkerSliderRenderer.field_f, 1);
          }
          MineAchievementMenu.field_d = AppletStartupSupport.loadNamedBinaryBitmapFont("", -90, MarkerSlider.field_L, MarkerSliderRenderer.field_f, "b12");
          DisplaySupport.field_b = AppletStartupSupport.loadNamedBinaryBitmapFont("", -116, MarkerSlider.field_L, MarkerSliderRenderer.field_f, "big_font");
          PrintMineValueAction.field_a = AppletStartupSupport.loadNamedBinaryBitmapFont("", -79, MarkerSlider.field_L, MarkerSliderRenderer.field_f, "small_font");
          PacketBuffer.field_n = AlternateEncodedNameLoginCredentials.loadNamedPalettedBitmapFont("grave_font", MarkerSliderRenderer.field_f, 2, "", MarkerSlider.field_L);
          SpriteAndAccountValidationState.field_e = PacketBuffer.field_n.findClosestBasePaletteIndex(16777215);
          if (param0 > -29) {
            this.field_M = 19;
          }
          ClientMetricsRequest.field_p = PacketBuffer.field_n.findClosestBasePaletteIndex(65280);
          PlaceIronOreEditorTool.field_b = PacketBuffer.field_n.findClosestBasePaletteIndex(16711680);
          MineMenuBackdrop.field_c = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("achievements", MarkerSliderRenderer.field_f, "", (byte) 110);
          PlaceWalrusEditorTool.field_d = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("dinamite", MarkerSliderRenderer.field_f, "", (byte) 127);
          AgeValidator.field_k = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("smoke", MarkerSliderRenderer.field_f, "", (byte) 126);
          MarkerSlider.field_O = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("charge", MarkerSliderRenderer.field_f, "", (byte) 111);
          AgeValidator.field_l = DelayedGamePacket.loadNamedRgbSprite("minersplat", -29553, "", MarkerSliderRenderer.field_f);
          ArchiveLoadRequirement.field_h = DelayedGamePacket.loadNamedRgbSprite("rope", -29553, "", MarkerSliderRenderer.field_f);
          GameAppletShell.field_m = DelayedGamePacket.loadNamedRgbSprite("title1", -29553, "", MarkerSliderRenderer.field_f);
          FullscreenFocusCanvas.field_c = DelayedGamePacket.loadNamedRgbSprite("title_dwarf", -29553, "", MarkerSliderRenderer.field_f);
          RequiredMineHintGate.field_c = LoginDialogSupport.loadNamedRgbOrArgbSprite("iphone_ad", MarkerSliderRenderer.field_f, -127, "");
          KeyboardInputHandler.field_a = LoginDialogSupport.loadNamedRgbOrArgbSprite("iphone_ad_mouseover", MarkerSliderRenderer.field_f, -120, "");
          DelayedGamePacket.loadNamedRgbSprite("locked_option", -29553, "", MarkerSliderRenderer.field_f);
          DelayedGamePacket.loadNamedRgbSprite("locked_option_end", -29553, "", MarkerSliderRenderer.field_f);
          DisplaySupport.field_d = DelayedGamePacket.loadNamedRgbSprite("gold", -29553, "shop", MarkerSliderRenderer.field_f);
          NodeHashTableIterator.field_a = DelayedGamePacket.loadNamedRgbSprite("sold", -29553, "shop", MarkerSliderRenderer.field_f);
          MembershipExpansionPanel.field_r = DelayedGamePacket.loadNamedRgbSprite("green_frame", -29553, "shop", MarkerSliderRenderer.field_f);
          FillGasEditorTool.field_a = DelayedGamePacket.loadNamedRgbSprite("controls", -29553, "", MarkerSliderRenderer.field_f);
          MusicPatch.field_p = new Sprite[9];
          var2_int = 0;
          while (var2_int < 9) {
            MusicPatch.field_p[var2_int] = DelayedGamePacket.loadNamedRgbSprite("fs_button" + var2_int, -29553, "", MarkerSliderRenderer.field_f);
            var2_int++;
            if (var13 == 0) {
              continue;
            }
            break;
          }
          var2_double = 6.283185307179586;
          var4 = 2.356194490192345;
          var6 = 0.7853981633974483;
          GameCanvasState.field_b = new Sprite[8];
          GameCanvasState.field_b[3] = DelayedGamePacket.loadNamedRgbSprite("arrow", -29553, "", MarkerSliderRenderer.field_f);
          var8_int = 0;
          scanLoop1: while (true) {
            boolean decompiledFrameRemainder0 = true;
            if (var8_int < 8) {
              stackIn_21_0 = var8_int;
              stackIn_21_1 = 3;
              if (var13 != 0) {
                if (stackIn_21_0 > stackIn_21_1) {
                  DisplaySupport.field_h[var8_int] = MineScoreAndPlayerAssets.field_a[var8_int].copy();
                  MineMenuPage.copySpriteWithRecoloredEdges((byte) 93, 16777215, DisplaySupport.field_h[var8_int], MineScoreAndPlayerAssets.field_a[var8_int]);
                  var9 = DisplaySupport.field_h[var8_int].field_D;
                  stackIn_36_0 = -1 + var9.length;
                  break scanLoop1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                if (stackIn_21_0 == stackIn_21_1) {
                  var4 = var4 - var6;
                } else {
                  GameCanvasState.field_b[var8_int] = new Sprite(32, 32);
                  GameCanvasState.field_b[var8_int].bindAsRenderTarget();
                  GameCanvasState.field_b[3].drawTransformedSpriteAt(-106, 16, 4096, (int)(0.5 + 65535.0 * var4 / var2_double), 16);
                  GameCanvasState.field_b[var8_int].addOutline(1);
                  var4 = var4 - var6;
                }
                var8_int++;
                continue;
              }
            }
            if (decompiledFrameRemainder0) {
              GameCanvasState.field_b[3].addOutline(1);
              ResourceArchive.field_e.setAsRasterTarget((byte) -45);
              AccountTextSupport.field_c = DelayedGamePacket.loadNamedRgbSprite("unachieved", -29553, "basic", NetworkGameClient.field_q);
              TextFieldValidator.field_e = DelayedGamePacket.loadNamedRgbSprite("orbcoin", -29553, "basic", NetworkGameClient.field_q);
              MineScoreAndPlayerAssets.field_a = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("miner2", MarkerSliderRenderer.field_f, "", (byte) 118);
              MineHintAndSpriteState.field_a = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("miner_stash", MarkerSliderRenderer.field_f, "", (byte) 121);
              DisplaySupport.field_h = new Sprite[MineScoreAndPlayerAssets.field_a.length];
              var8_int = 0;
              while (true) {
                stackIn_21_0Lifetime1 = ~var8_int;
                stackIn_21_1Lifetime1 = ~DisplaySupport.field_h.length;
                if (stackIn_21_0Lifetime1 <= stackIn_21_1Lifetime1) {
                  break;
                }
                DisplaySupport.field_h[var8_int] = MineScoreAndPlayerAssets.field_a[var8_int].copy();
                MineMenuPage.copySpriteWithRecoloredEdges((byte) 93, 16777215, DisplaySupport.field_h[var8_int], MineScoreAndPlayerAssets.field_a[var8_int]);
                var9 = DisplaySupport.field_h[var8_int].field_D;
                stackIn_36_0 = -1 + var9.length;
                if (var13 != 0) {
                  break scanLoop1;
                }
                var10_int = stackIn_36_0;
                while (0 <= var10_int) {
                  stackIn_21_0Lifetime1Lifetime1 = 0;
                  stackIn_21_1Lifetime1Lifetime1 = var9[var10_int];
                  if (stackIn_21_0Lifetime1Lifetime1 < stackIn_21_1Lifetime1Lifetime1 &&
                    var9[var10_int] != 16777215) {
                    var9[var10_int] = 0;
                  }
                  var10_int--;
                }
                var8_int++;
              }
            }
            DefaultTextWidgetRenderer.field_m = new Sprite[MineHintAndSpriteState.field_a.length];
            stackIn_36_0 = 0;
            break;
          }
          var8_int = stackIn_36_0;
          while (true) {
            stackIn_38_0 = var8_int;
            stackIn_38_1 = DefaultTextWidgetRenderer.field_m.length;
            if (stackIn_38_0 < stackIn_38_1) {
              DefaultTextWidgetRenderer.field_m[var8_int] = MineHintAndSpriteState.field_a[var8_int].copy();
              MineMenuPage.copySpriteWithRecoloredEdges((byte) 93, 16777215, DefaultTextWidgetRenderer.field_m[var8_int], MineHintAndSpriteState.field_a[var8_int]);
              var9 = DefaultTextWidgetRenderer.field_m[var8_int].field_D;
              stackIn_53_0 = var9.length - 1;
              if (var13 == 0) {
                var10_int = stackIn_53_0;
                while (var10_int >= 0) {
                  stackIn_38_0 = 0;
                  stackIn_38_1 = var9[var10_int];
                  if (stackIn_38_0 < stackIn_38_1 &&
                    16777215 != var9[var10_int]) {
                    var9[var10_int] = 0;
                  }
                  var10_int--;
                }
                var8_int++;
                continue;
              }
            } else {
              PlaceMythEditorTool.field_e = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("shadow", MarkerSliderRenderer.field_f, 10, "");
              RichTextWidget.field_K = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("shop_illustrations", MarkerSliderRenderer.field_f, "shop", (byte) 118);
              ClearFluidEditorTool.field_c[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("powerups_volc", MarkerSliderRenderer.field_f, "shop", (byte) 109);
              array$2 = new Sprite[ClearFluidEditorTool.field_c[0].length];
              PlaceWalrusEditorTool.field_e[0] = array$2;
              stackIn_53_0 = 0;
            }
            var8_int = stackIn_53_0;
            do {
              if (!(var8_int < PlaceWalrusEditorTool.field_e[0].length)) {
                ClearFluidEditorTool.field_c[1] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("powerups_super", MarkerSliderRenderer.field_f, "shop", (byte) 127);
                array$3 = new Sprite[ClearFluidEditorTool.field_c[1].length];
                PlaceWalrusEditorTool.field_e[1] = array$3;
                break;
              }
              PlaceWalrusEditorTool.field_e[0][var8_int] = new Sprite(ClearFluidEditorTool.field_c[0][var8_int].field_x, ClearFluidEditorTool.field_c[0][var8_int].field_A);
              PlaceWalrusEditorTool.field_e[0][var8_int].bindAsRenderTarget();
              ClearFluidEditorTool.field_c[0][var8_int].drawHorizontalFlip(0, 0);
              var8_int++;
            } while (var13 == 0);
            var8_int = 0;
            do {
              if (!(PlaceWalrusEditorTool.field_e[1].length > var8_int)) {
                ResourceArchive.field_e.setAsRasterTarget((byte) -45);
                AccountStatusText.field_b = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("shopframe", MarkerSliderRenderer.field_f, "shop", (byte) 125);
                FillOilEditorTool.field_a = new Sprite[2];
                FillOilEditorTool.field_a[0] = DelayedGamePacket.loadNamedRgbSprite("shop_background", -29553, "shop", MarkerSliderRenderer.field_f);
                FillOilEditorTool.field_a[1] = DelayedGamePacket.loadNamedRgbSprite("shop_background_ice", -29553, "shop", MarkerSliderRenderer.field_f);
                SecondaryNodeDeque.field_d = DelayedGamePacket.loadNamedRgbSprite("shop_sign", -29553, "shop", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d = new Sprite[9];
                IndexedSpriteState.field_d[0] = DelayedGamePacket.loadNamedRgbSprite("frame_topleft", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[1] = DelayedGamePacket.loadNamedRgbSprite("frame_top", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[2] = DelayedGamePacket.loadNamedRgbSprite("frame_topright", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[3] = DelayedGamePacket.loadNamedRgbSprite("frame_left", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[4] = DelayedGamePacket.loadNamedRgbSprite("frame_centre", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[5] = DelayedGamePacket.loadNamedRgbSprite("frame_right", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[6] = DelayedGamePacket.loadNamedRgbSprite("frame_bottomleft", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[7] = DelayedGamePacket.loadNamedRgbSprite("frame_bottom", -29553, "", MarkerSliderRenderer.field_f);
                IndexedSpriteState.field_d[8] = DelayedGamePacket.loadNamedRgbSprite("frame_bottomright", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a = new Sprite[9];
                RequiredMineHintGate.field_a[0] = DelayedGamePacket.loadNamedRgbSprite("bigframe_topleft", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[1] = DelayedGamePacket.loadNamedRgbSprite("bigframe_top", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[2] = DelayedGamePacket.loadNamedRgbSprite("bigframe_topright", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[3] = DelayedGamePacket.loadNamedRgbSprite("bigframe_left", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[4] = DelayedGamePacket.loadNamedRgbSprite("bigframe_centre", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[5] = DelayedGamePacket.loadNamedRgbSprite("bigframe_right", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[6] = DelayedGamePacket.loadNamedRgbSprite("bigframe_bottomleft", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[7] = DelayedGamePacket.loadNamedRgbSprite("bigframe_bottom", -29553, "", MarkerSliderRenderer.field_f);
                RequiredMineHintGate.field_a[8] = DelayedGamePacket.loadNamedRgbSprite("bigframe_bottomright", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c = new Sprite[9];
                DialogFadeOutState.field_c[0] = DelayedGamePacket.loadNamedRgbSprite("danger_topleft", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[1] = DelayedGamePacket.loadNamedRgbSprite("danger_top", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[2] = DelayedGamePacket.loadNamedRgbSprite("danger_topright", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[3] = DelayedGamePacket.loadNamedRgbSprite("danger_left", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[4] = DelayedGamePacket.loadNamedRgbSprite("danger_centre", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[5] = DelayedGamePacket.loadNamedRgbSprite("danger_right", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[6] = DelayedGamePacket.loadNamedRgbSprite("danger_bottomleft", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[7] = DelayedGamePacket.loadNamedRgbSprite("danger_bottom", -29553, "", MarkerSliderRenderer.field_f);
                DialogFadeOutState.field_c[8] = DelayedGamePacket.loadNamedRgbSprite("danger_bottomright", -29553, "", MarkerSliderRenderer.field_f);
                CacheValueEntry.field_w = DelayedGamePacket.loadNamedRgbSprite("highscore_arrow", -29553, "", MarkerSliderRenderer.field_f);
                ClientTextAndRasterSupport.field_c = DelayedGamePacket.loadNamedRgbSprite("highscore_arrow_highlight", -29553, "", MarkerSliderRenderer.field_f);
                MineMenuRenderSupport.field_f = DelayedGamePacket.loadNamedRgbSprite("highscore_plaque", -29553, "", MarkerSliderRenderer.field_f);
                RadialSelectorWidget.field_L = new Sprite[3];
                RadialSelectorWidget.field_L[0] = DelayedGamePacket.loadNamedRgbSprite("scroll_top", -29553, "", MarkerSliderRenderer.field_f);
                RadialSelectorWidget.field_L[1] = DelayedGamePacket.loadNamedRgbSprite("scroll_middle", -29553, "", MarkerSliderRenderer.field_f);
                RadialSelectorWidget.field_L[2] = DelayedGamePacket.loadNamedRgbSprite("scroll_bottom", -29553, "", MarkerSliderRenderer.field_f);
                SpriteFrameLoader.field_a = DelayedGamePacket.loadNamedRgbSprite("seismograph_base", -29553, "", MarkerSliderRenderer.field_f);
                DraggableWidgetContainer.field_O = DelayedGamePacket.loadNamedRgbSprite("seismograph_grid", -29553, "", MarkerSliderRenderer.field_f);
                ResourceArchive.field_e.setAsRasterTarget((byte) -45);
                MineStoryText.field_a = DelayedGamePacket.loadNamedRgbSprite("seismograph_needle", -29553, "", MarkerSliderRenderer.field_f);
                MineStoryText.field_c = DelayedGamePacket.loadNamedRgbSprite("title_achievements", -29553, "", MarkerSliderRenderer.field_f);
                StatefulWidgetRenderer.field_x = DelayedGamePacket.loadNamedRgbSprite("title_allscores", -29553, "", MarkerSliderRenderer.field_f);
                PlaceSnowEditorTool.field_e = DelayedGamePacket.loadNamedRgbSprite("title_bestscores", -29553, "", MarkerSliderRenderer.field_f);
                CipherPacketBuffer.field_x = DelayedGamePacket.loadNamedRgbSprite("title_myscores", -29553, "", MarkerSliderRenderer.field_f);
                AccountTextSupport.field_a = DelayedGamePacket.loadNamedRgbSprite("title_instructions", -29553, "", MarkerSliderRenderer.field_f);
                SingleChildWidgetContainer.field_G = DelayedGamePacket.loadNamedRgbSprite("title_choose", -29553, "", MarkerSliderRenderer.field_f);
                GzipDecompressor.field_a = DelayedGamePacket.loadNamedRgbSprite("bubble", -29553, "", MarkerSliderRenderer.field_f);
                DelayedGamePacket.loadNamedRgbSprite("highscorearrow", -29553, "", MarkerSliderRenderer.field_f);
                ValidationStatusIcon.field_J = LoginDialogSupport.loadNamedRgbOrArgbSprite("worm_gums", MarkerSliderRenderer.field_f, -123, "");
                CachedArchiveSource.field_t = LoginDialogSupport.loadNamedRgbOrArgbSprite("worm_skin", MarkerSliderRenderer.field_f, -102, "");
                PlaceWalrusEditorTool.field_c = NamedSpriteLoader.loadNamedRgbOrArgbSpriteFrames("worm_teeth", MarkerSliderRenderer.field_f, 10, "");
                WidgetAppearance.field_a = new Sprite[PlaceWalrusEditorTool.field_c.length];
                break;
              }
              PlaceWalrusEditorTool.field_e[1][var8_int] = new Sprite(ClearFluidEditorTool.field_c[1][var8_int].field_x, ClearFluidEditorTool.field_c[1][var8_int].field_A);
              PlaceWalrusEditorTool.field_e[1][var8_int].bindAsRenderTarget();
              ClearFluidEditorTool.field_c[1][var8_int].drawHorizontalFlip(0, 0);
              var8_int++;
            } while (var13 == 0);
            var8_int = 0;
            do {
              if (!(PlaceWalrusEditorTool.field_c.length > var8_int)) {
                MarkerSliderRenderer.field_j = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("instruction_pics", "", MarkerSliderRenderer.field_f, 1);
                break;
              }
              WidgetAppearance.field_a[var8_int] = (Sprite) ((Object) ((ArgbSprite) (PlaceWalrusEditorTool.field_c[var8_int])).copyArgb());
              ((ArgbSprite) (WidgetAppearance.field_a[var8_int])).adjustArgbChannelsInPlace(0, -40, -40, -40);
              var8_int++;
            } while (var13 == 0);
            var8 = new IndexedSprite[3];
            var9_int = 0;
            boolean decompiledNaturalLoopExit0 = false;
            while (!(decompiledNaturalLoopExit0 = (var9_int >= var8.length))) {
              stackIn_81_0 = var8;
              if (var13 == 0) {
                stackIn_81_0[var9_int] = MarkerSliderRenderer.field_j[-var8.length + MarkerSliderRenderer.field_j.length + var9_int];
                var9_int++;
                continue;
              }
              break;
            }
            if (decompiledNaturalLoopExit0) {
              stackIn_81_0 = new IndexedSprite[14];
            }
            var9_array = stackIn_81_0;
            var9_array[0] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_esc", (byte) -77);
            var9_array[1] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_right", (byte) -77);
            var9_array[2] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_left", (byte) -77);
            var9_array[3] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_down", (byte) -77);
            var9_array[4] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_up", (byte) -77);
            var9_array[5] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_space", (byte) -77);
            var9_array[6] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_ctrl", (byte) -77);
            var9_array[7] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_enter", (byte) -77);
            var9_array[8] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_shift", (byte) -77);
            var9_array[9] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_w", (byte) -77);
            var9_array[10] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_d", (byte) -77);
            var9_array[11] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_c", (byte) -77);
            var9_array[12] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_s", (byte) -77);
            var9_array[13] = SoftwareMesh.loadNamedIndexedSprite("", MarkerSliderRenderer.field_f, "keys_alt", (byte) -77);
            var10 = new IndexedSprite[var8.length + MarkerSliderRenderer.field_j.length + var9_array.length];
            ArrayBlockSupport.copyObjectRange(MarkerSliderRenderer.field_j, 0, var10, 0, MarkerSliderRenderer.field_j.length);
            ArrayBlockSupport.copyObjectRange(var9_array, 0, var10, MarkerSliderRenderer.field_j.length - var8.length, var9_array.length);
            ArrayBlockSupport.copyObjectRange(var8, 0, var10, -var8.length + MarkerSliderRenderer.field_j.length + var9_array.length, var8.length);
            var11 = new int[var10.length];
            var12 = MarkerSliderRenderer.field_j.length - var8.length;
            while (var12 < var10.length) {
              var11[var12] = 12;
              var12++;
              if (var13 != 0) {
                return;
              }
            }
            MineAchievementMenu.field_d.setInlineSprites(var10, var11);
            SpriteAndAccountValidationState.field_f = true;
            return;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.GA(" + param0 + ')');
        }
    }

    final void disposeClient(boolean param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        try {
          if (param0) {
            this.initializeClient(-88);
          }
          if (null != MineMenuInitialization.field_d) {
            AwtRasterBuffer.detachCanvasInputListeners(MineMenuInitialization.field_d, 0);
            MineMenuInitialization.field_d.disposeFullscreenFrame(param0, ClientPlatformState.field_a);
            MineMenuInitialization.field_d = null;
          }
          AlternateEncodedNameLoginCredentials.disposeGameAudioOutputs((byte) 101);
          RichTextWidget.shutdownClientConnectionsAndInput((byte) -44);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.DA(" + param0 + ')');
        }
    }

    private final void drawScoreRankAndBadge(int param0, boolean param1, int param2, int param3) {
        int stackIn_53_0 = 0;
        boolean stackIn_54_1 = false;
        int stackIn_72_0 = 0;
        boolean stackIn_73_1 = false;
        boolean stackIn_80_0 = false;
        boolean stackIn_96_0 = false;
        boolean stackIn_106_0 = false;
        int stackIn_123_0 = 0;
        boolean stackIn_124_1 = false;
        int stackIn_136_0 = 0;
        boolean stackIn_137_1 = false;
        int stackIn_217_0 = 0;
        boolean stackIn_218_1 = false;
        int stackIn_230_0 = 0;
        boolean stackIn_231_1 = false;
        boolean stackIn_247_0 = false;
        RuntimeException decompiledCaughtException = null;
        IndexedSprite[] var5 = null;
        RuntimeException var5_ref = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        Sprite[] var9 = null;
        double var10_double = 0.0;
        int var10 = 0;
        int var12 = 0;
        Sprite[] var9Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        int var8Lifetime1;
        double var10_doubleLifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var8Lifetime5;
        int var7Lifetime1Lifetime1;
        int var7Lifetime1Lifetime2;
        int var7Lifetime1Lifetime3;
        int var7Lifetime1Lifetime4;
        int var8Lifetime1Lifetime1;
        int var8Lifetime1Lifetime2;
        int var8Lifetime1Lifetime3;
        int var8Lifetime1Lifetime4;
        var12 = field_ab;
        try {
          if (!param1) {
            return;
          }
          var5 = SoundEffectPlayback.field_t[AchievementPopupEntry.field_o];
          if (AchievementPopupEntry.field_o == 0) {
            var6 = param2 + 104;
            if (0 != ViewportSizingController.field_h) {
              var6 += 50;
            }
            boolean decompiledFrameRemainder0 = true;
            if (MineScoreAndPlayerAssets.field_c != 0) {
              if (MineScoreAndPlayerAssets.field_c < 1000) {
                MineAchievementMenu.field_d.drawCentred(PlaceBonesEditorTool.field_a, param2, param3, param0, -1);
                var5[1].drawWithIndexedSkipRuns(var6, 0);
                decompiledFrameRemainder0 = (var12 != 0);
              }
              if (decompiledFrameRemainder0) {
                if (5000 > MineScoreAndPlayerAssets.field_c) {
                  MineAchievementMenu.field_d.drawCentred(DropTargetWidgetContainer.field_J, param2, param3, param0, -1);
                  var5[2].drawWithIndexedSkipRuns(var6, 0);
                  decompiledFrameRemainder0 = (var12 != 0);
                }
                if (decompiledFrameRemainder0) {
                  if (25000 > MineScoreAndPlayerAssets.field_c) {
                    MineAchievementMenu.field_d.drawCentred(ExpansionPanelState.field_b, param2, param3, param0, -1);
                    var5[3].drawWithIndexedSkipRuns(var6, 0);
                    decompiledFrameRemainder0 = (var12 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    if (MineScoreAndPlayerAssets.field_c < 50000) {
                      MineAchievementMenu.field_d.drawCentred(ClientNoticeAndMouseSupport.field_b, param2, param3, param0, -1);
                      var5[4].drawWithIndexedSkipRuns(var6, 0);
                      decompiledFrameRemainder0 = (var12 != 0);
                    }
                    if (decompiledFrameRemainder0) {
                      if (MineScoreAndPlayerAssets.field_c >= 100000) {
                        if (MineScoreAndPlayerAssets.field_c < 200000) {
                          MineAchievementMenu.field_d.drawCentred(FinishEditingAction.field_a, param2, param3, param0, -1);
                          var5[6].drawWithIndexedSkipRuns(var6, 0);
                          if (MarkerSlider.getGameScoreMultiplier(false) != 6 &&
                            3 != MarkerSlider.getGameScoreMultiplier(false) &&
                            2 != MarkerSlider.getGameScoreMultiplier(false)) {
                            stackIn_53_0 = -2;
                            stackIn_54_1 = !(param1);
                            decompiledFrameRemainder0 = (stackIn_53_0 == ~MarkerSlider.getGameScoreMultiplier(stackIn_54_1));
                          }
                          if (decompiledFrameRemainder0) {
                            DelimitedTextRecord.unlockMineAchievement(0, 255, 3);
                            decompiledFrameRemainder0 = (var12 != 0);
                          }
                        }
                        if (decompiledFrameRemainder0) {
                          if (MineScoreAndPlayerAssets.field_c < 500000) {
                            MineAchievementMenu.field_d.drawCentred(WhirlpoolHasher.field_n, param2, param3, param0, -1);
                            var5[7].drawWithIndexedSkipRuns(var6, 0);
                            if (MarkerSlider.getGameScoreMultiplier(false) != 6 &&
                              MarkerSlider.getGameScoreMultiplier(false) != 3) {
                              stackIn_72_0 = -3;
                              stackIn_73_1 = !(param1);
                              if (stackIn_72_0 != ~MarkerSlider.getGameScoreMultiplier(stackIn_73_1)) {
                                stackIn_80_0 = !param1;
                                decompiledFrameRemainder0 = (MarkerSlider.getGameScoreMultiplier(stackIn_80_0) == 1);
                              }
                            }
                            if (decompiledFrameRemainder0) {
                              DelimitedTextRecord.unlockMineAchievement(0, 255, 3);
                              DelimitedTextRecord.unlockMineAchievement(1, 254, 3);
                              decompiledFrameRemainder0 = (var12 != 0);
                            }
                          }
                          if (decompiledFrameRemainder0) {
                            if (MineScoreAndPlayerAssets.field_c < 1000000) {
                              MineAchievementMenu.field_d.drawCentred(DelimitedTextRecord.field_r, param2, param3, param0, -1);
                              var5[8].drawWithIndexedSkipRuns(var6, 0);
                              if (MarkerSlider.getGameScoreMultiplier(false) != 6) {
                                stackIn_96_0 = !param1;
                                if (MarkerSlider.getGameScoreMultiplier(stackIn_96_0) != 3 &&
                                  MarkerSlider.getGameScoreMultiplier(false) != 2) {
                                  stackIn_106_0 = !param1;
                                  decompiledFrameRemainder0 = (MarkerSlider.getGameScoreMultiplier(stackIn_106_0) == 1);
                                }
                              }
                              if (decompiledFrameRemainder0) {
                                DelimitedTextRecord.unlockMineAchievement(0, 255, 3);
                                DelimitedTextRecord.unlockMineAchievement(1, 254, 3);
                                DelimitedTextRecord.unlockMineAchievement(2, 253, 3);
                                decompiledFrameRemainder0 = (var12 != 0);
                              }
                            }
                            if (decompiledFrameRemainder0) {
                              var5[9].drawWithIndexedSkipRuns(var6, 0);
                              var9 = AccountDialogHostState.field_d;
                              var10_double = 0.0;
                              scanLoop1: while (true) {
                                if (var10_double < 6.28) {
                                  var7 = (int)((double)(160 + var6) + 128.0 * Math.sin((double)LoadingStatusDisplay.field_d * 0.05 + var10_double));
                                  var8 = (int)(240.0 + 128.0 * Math.cos(var10_double + (double)LoadingStatusDisplay.field_d * 0.05));
                                  var9[4].drawScaledRotatedSprite(128, 0, var8, var7, -1271909436);
                                  var7Lifetime2 = (int)((double)(var6 + 160) + 144.0 * Math.sin(var10_double - (double)LoadingStatusDisplay.field_d * 0.04));
                                  var8Lifetime2 = (int)(144.0 * Math.cos(-((double)LoadingStatusDisplay.field_d * 0.04) + var10_double) + 240.0);
                                  var9[3].drawScaledRotatedSprite(128, 0, var8Lifetime2, var7Lifetime2, -1271909436);
                                  var7Lifetime3 = (int)((double)(160 + var6) + 160.0 * Math.sin((double)LoadingStatusDisplay.field_d * 0.03 + var10_double));
                                  var8Lifetime3 = (int)(Math.cos(var10_double + 0.03 * (double)LoadingStatusDisplay.field_d) * 160.0 + 240.0);
                                  var9[2].drawScaledRotatedSprite(128, 0, var8Lifetime3, var7Lifetime3, -1271909436);
                                  var7Lifetime4 = (int)(Math.sin(-(0.02 * (double)LoadingStatusDisplay.field_d) + var10_double) * 176.0 + (double)(160 + var6));
                                  var8Lifetime4 = (int)(240.0 + 176.0 * Math.cos(var10_double - 0.02 * (double)LoadingStatusDisplay.field_d));
                                  var9[1].drawScaledRotatedSprite(128, 0, var8Lifetime4, var7Lifetime4, -1271909436);
                                  var7Lifetime5 = (int)((double)(160 + var6) + 192.0 * Math.sin(0.01 * (double)LoadingStatusDisplay.field_d + var10_double));
                                  var8Lifetime5 = (int)(192.0 * Math.cos(0.01 * (double)LoadingStatusDisplay.field_d + var10_double) + 240.0);
                                  var9[0].drawScaledRotatedSprite(128, 0, var8Lifetime5, var7Lifetime5, -1271909436);
                                  var10_double = var10_double + 0.314;
                                  if (var12 == 0) {
                                    continue;
                                  }
                                } else {
                                  if (ViewportSizingController.field_h == 0) {
                                    var10 = 140;
                                    param3 -= 15;
                                    break scanLoop1;
                                  }
                                  param3 -= 27;
                                }
                                var10 = 300;
                                break;
                              }
                              MineAchievementMenu.field_d.drawParagraph(CheckboxWidgetRenderer.field_b, -1 - var10 / 2 + param2, param3, var10, 35, 6776679, -1, 1, 0, 16);
                              MineAchievementMenu.field_d.drawParagraph(CheckboxWidgetRenderer.field_b, 1 - var10 / 2 + param2, param3, var10, 35, 6776679, -1, 1, 0, 16);
                              MineAchievementMenu.field_d.drawParagraph(CheckboxWidgetRenderer.field_b, param2 - var10 / 2, param3 - 1, var10, 35, 6776679, -1, 1, 0, 16);
                              MineAchievementMenu.field_d.drawParagraph(CheckboxWidgetRenderer.field_b, param2 - var10 / 2, param3 + 1, var10, 35, 6776679, -1, 1, 0, 16);
                              MineAchievementMenu.field_d.drawParagraph(CheckboxWidgetRenderer.field_b, -(var10 / 2) + param2, param3, var10, 35, 16159517, 1, 1, 0, 16);
                              stackIn_123_0 = -7;
                              stackIn_124_1 = !(param1);
                              boolean decompiledSharedTail1 = (stackIn_123_0 == ~MarkerSlider.getGameScoreMultiplier(stackIn_124_1) ||
                                MarkerSlider.getGameScoreMultiplier(false) == 3 ||
                                MarkerSlider.getGameScoreMultiplier(false) == 2);
                              if (!decompiledSharedTail1) {
                                stackIn_136_0 = -2;
                                stackIn_137_1 = !(param1);
                                decompiledSharedTail1 = (stackIn_136_0 == ~MarkerSlider.getGameScoreMultiplier(stackIn_137_1));
                              }
                              if (decompiledSharedTail1) {
                                DelimitedTextRecord.unlockMineAchievement(0, 255, 3);
                                DelimitedTextRecord.unlockMineAchievement(1, 254, 3);
                                DelimitedTextRecord.unlockMineAchievement(2, 253, 3);
                                DelimitedTextRecord.unlockMineAchievement(3, 252, 3);
                              }
                              if (var12 != 0) {
                                MineAchievementMenu.field_d.drawCentred(SpriteFrameLoader.field_b, param2, param3, param0, -1);
                                var5[5].drawWithIndexedSkipRuns(var6, 0);
                                MineAchievementMenu.field_d.drawCentred(StartupMediaSupport.field_b, param2, param3, param0, -1);
                                var5[0].drawWithIndexedSkipRuns(var6, 0);
                              }
                            }
                          }
                        }
                      } else {
                        MineAchievementMenu.field_d.drawCentred(SpriteFrameLoader.field_b, param2, param3, param0, -1);
                        var5[5].drawWithIndexedSkipRuns(var6, 0);
                        if (var12 != 0) {
                          MineAchievementMenu.field_d.drawCentred(StartupMediaSupport.field_b, param2, param3, param0, -1);
                          var5[0].drawWithIndexedSkipRuns(var6, 0);
                        }
                      }
                    }
                  }
                }
              }
            } else {
              MineAchievementMenu.field_d.drawCentred(StartupMediaSupport.field_b, param2, param3, param0, -1);
              var5[0].drawWithIndexedSkipRuns(var6, 0);
            }
            if (var12 == 0) {
              return;
            }
          }
          if (AchievementPopupEntry.field_o == 1) {
            var6Lifetime1 = 104 + param2;
            if (0 != ViewportSizingController.field_h) {
              var6Lifetime1 += 50;
            }
            if (MineScoreAndPlayerAssets.field_c == 0) {
              MineAchievementMenu.field_d.drawCentred(TintedButtonRenderer.field_z, param2, param3, param0, -1);
              var5[0].drawWithIndexedSkipRuns(var6Lifetime1, 0);
              if (var12 == 0) {
                return;
              }
            }
            if (MineScoreAndPlayerAssets.field_c < 5000) {
              MineAchievementMenu.field_d.drawCentred(DialogMessagePane.field_O, param2, param3, param0, -1);
              var5[1].drawWithIndexedSkipRuns(var6Lifetime1, 0);
              if (var12 == 0) {
                return;
              }
            }
            if (MineScoreAndPlayerAssets.field_c < 25000) {
              MineAchievementMenu.field_d.drawCentred(PlaceWalrusEditorTool.field_b, param2, param3, param0, -1);
              var5[2].drawWithIndexedSkipRuns(var6Lifetime1, 0);
              if (var12 == 0) {
                return;
              }
            }
            if (MineScoreAndPlayerAssets.field_c >= 50000) {
              if (100000 <= MineScoreAndPlayerAssets.field_c) {
                if (MineScoreAndPlayerAssets.field_c < 200000) {
                  MineAchievementMenu.field_d.drawCentred(ModalDialogHost.field_N, param2, param3, param0, -1);
                  var5[5].drawWithIndexedSkipRuns(var6Lifetime1, 0);
                  if (var12 == 0) {
                    return;
                  }
                }
                if (MineScoreAndPlayerAssets.field_c >= 500000) {
                  if (MineScoreAndPlayerAssets.field_c < 1000000) {
                    MineAchievementMenu.field_d.drawCentred(ClearRockEditorTool.field_c, param2, param3, param0, -1);
                    var5[7].drawWithIndexedSkipRuns(var6Lifetime1, 0);
                    if (MarkerSlider.getGameScoreMultiplier(false) != 6 &&
                      MarkerSlider.getGameScoreMultiplier(false) != 3 &&
                      MarkerSlider.getGameScoreMultiplier(false) != 2 &&
                      MarkerSlider.getGameScoreMultiplier(false) != 1) {
                      return;
                    }
                    DelimitedTextRecord.unlockMineAchievement(14, 241, 3);
                    DelimitedTextRecord.unlockMineAchievement(15, 240, 3);
                    if (var12 == 0) {
                      return;
                    }
                  }
                  if (MineScoreAndPlayerAssets.field_c >= 2000000) {
                    var5[9].drawWithIndexedSkipRuns(var6Lifetime1, 0);
                    var9Lifetime1 = AccountDialogHostState.field_d;
                    var10_doubleLifetime1 = 0.0;
                    scanLoop2: while (true) {
                      if (6.28 > var10_doubleLifetime1) {
                        var7Lifetime1 = (int)((double)(160 + var6Lifetime1) + Math.sin(var10_doubleLifetime1 + 0.05 * (double)LoadingStatusDisplay.field_d) * 128.0);
                        var8Lifetime1 = (int)(240.0 + Math.cos(var10_doubleLifetime1 + 0.05 * (double)LoadingStatusDisplay.field_d) * 128.0);
                        var9Lifetime1[4].drawScaledRotatedSprite(128, 0, var8Lifetime1, var7Lifetime1, -1271909436);
                        var7Lifetime1Lifetime1 = (int)(Math.sin(-((double)LoadingStatusDisplay.field_d * 0.04) + var10_doubleLifetime1) * 144.0 + (double)(160 + var6Lifetime1));
                        var8Lifetime1Lifetime1 = (int)(240.0 + Math.cos(var10_doubleLifetime1 - 0.04 * (double)LoadingStatusDisplay.field_d) * 144.0);
                        var9Lifetime1[3].drawScaledRotatedSprite(128, 0, var8Lifetime1Lifetime1, var7Lifetime1Lifetime1, -1271909436);
                        var7Lifetime1Lifetime2 = (int)((double)(var6Lifetime1 + 160) + 160.0 * Math.sin(var10_doubleLifetime1 + (double)LoadingStatusDisplay.field_d * 0.03));
                        var8Lifetime1Lifetime2 = (int)(160.0 * Math.cos(0.03 * (double)LoadingStatusDisplay.field_d + var10_doubleLifetime1) + 240.0);
                        var9Lifetime1[2].drawScaledRotatedSprite(128, 0, var8Lifetime1Lifetime2, var7Lifetime1Lifetime2, -1271909436);
                        var7Lifetime1Lifetime3 = (int)(176.0 * Math.sin(-((double)LoadingStatusDisplay.field_d * 0.02) + var10_doubleLifetime1) + (double)(var6Lifetime1 + 160));
                        var8Lifetime1Lifetime3 = (int)(Math.cos(var10_doubleLifetime1 - (double)LoadingStatusDisplay.field_d * 0.02) * 176.0 + 240.0);
                        var9Lifetime1[1].drawScaledRotatedSprite(128, 0, var8Lifetime1Lifetime3, var7Lifetime1Lifetime3, -1271909436);
                        var7Lifetime1Lifetime4 = (int)(Math.sin(var10_doubleLifetime1 + (double)LoadingStatusDisplay.field_d * 0.01) * 192.0 + (double)(var6Lifetime1 + 160));
                        var8Lifetime1Lifetime4 = (int)(192.0 * Math.cos(var10_doubleLifetime1 + (double)LoadingStatusDisplay.field_d * 0.01) + 240.0);
                        var9Lifetime1[0].drawScaledRotatedSprite(128, 0, var8Lifetime1Lifetime4, var7Lifetime1Lifetime4, -1271909436);
                        var10_doubleLifetime1 = var10_doubleLifetime1 + 0.314;
                        if (var12 == 0) {
                          continue;
                        }
                      } else {
                        if (ViewportSizingController.field_h == 0) {
                          var10 = 140;
                          param3 -= 15;
                          break scanLoop2;
                        }
                      }
                      var10 = 300;
                      param3 -= 27;
                      break;
                    }
                    MineAchievementMenu.field_d.drawParagraph(PlaceFreeziumOreEditorTool.field_b, param2 + (-(var10 / 2) - 1), param3, var10, 35, 6776679, -1, 1, 0, 16);
                    MineAchievementMenu.field_d.drawParagraph(PlaceFreeziumOreEditorTool.field_b, param2 + (-(var10 / 2) + 1), param3, var10, 35, 6776679, -1, 1, 0, 16);
                    MineAchievementMenu.field_d.drawParagraph(PlaceFreeziumOreEditorTool.field_b, -(var10 / 2) + param2, param3 - 1, var10, 35, 6776679, -1, 1, 0, 16);
                    MineAchievementMenu.field_d.drawParagraph(PlaceFreeziumOreEditorTool.field_b, param2 - var10 / 2, 1 + param3, var10, 35, 6776679, -1, 1, 0, 16);
                    MineAchievementMenu.field_d.drawParagraph(PlaceFreeziumOreEditorTool.field_b, param2 - var10 / 2, param3, var10, 35, 16159517, 1, 1, 0, 16);
                    stackIn_217_0 = -7;
                    stackIn_218_1 = !(param1);
                    boolean decompiledSharedTail0 = (stackIn_217_0 == ~MarkerSlider.getGameScoreMultiplier(stackIn_218_1) ||
                      3 == MarkerSlider.getGameScoreMultiplier(false) ||
                      2 == MarkerSlider.getGameScoreMultiplier(false));
                    if (!decompiledSharedTail0) {
                      stackIn_230_0 = -2;
                      stackIn_231_1 = !(param1);
                      decompiledSharedTail0 = (stackIn_230_0 == ~MarkerSlider.getGameScoreMultiplier(stackIn_231_1));
                    }
                    if (decompiledSharedTail0) {
                      DelimitedTextRecord.unlockMineAchievement(14, 241, 3);
                      DelimitedTextRecord.unlockMineAchievement(15, 240, 3);
                      DelimitedTextRecord.unlockMineAchievement(16, 239, 3);
                      DelimitedTextRecord.unlockMineAchievement(17, 238, 3);
                      if (MineScoreAndPlayerAssets.field_c >= 4000000) {
                        DelimitedTextRecord.unlockMineAchievement(25, 230, 3);
                      }
                    }
                    if (var12 == 0) {
                      return;
                    }
                  }
                  MineAchievementMenu.field_d.drawCentred(AccountRequestState.field_a, param2, param3, param0, -1);
                  var5[8].drawWithIndexedSkipRuns(var6Lifetime1, 0);
                  if (MarkerSlider.getGameScoreMultiplier(false) != 6) {
                    stackIn_247_0 = !param1;
                    if (MarkerSlider.getGameScoreMultiplier(stackIn_247_0) != 3 &&
                      MarkerSlider.getGameScoreMultiplier(false) != 2 &&
                      MarkerSlider.getGameScoreMultiplier(false) != 1) {
                      return;
                    }
                  }
                  DelimitedTextRecord.unlockMineAchievement(14, 241, 3);
                  DelimitedTextRecord.unlockMineAchievement(15, 240, 3);
                  DelimitedTextRecord.unlockMineAchievement(16, 239, 3);
                  if (var12 == 0) {
                    return;
                  }
                }
                MineAchievementMenu.field_d.drawCentred(CheckboxWidget.field_L, param2, param3, param0, -1);
                var5[6].drawWithIndexedSkipRuns(var6Lifetime1, 0);
                if (MarkerSlider.getGameScoreMultiplier(false) != 6 &&
                  MarkerSlider.getGameScoreMultiplier(false) != 3 &&
                  MarkerSlider.getGameScoreMultiplier(false) != 2 &&
                  MarkerSlider.getGameScoreMultiplier(false) != 1) {
                  return;
                }
                DelimitedTextRecord.unlockMineAchievement(14, 241, 3);
                if (var12 == 0) {
                  return;
                }
              }
              MineAchievementMenu.field_d.drawCentred(FullscreenStatusDialog.field_ab, param2, param3, param0, -1);
              var5[4].drawWithIndexedSkipRuns(var6Lifetime1, 0);
              if (var12 == 0) {
                return;
              }
            }
            MineAchievementMenu.field_d.drawCentred(NanoFrameTimer.field_j, param2, param3, param0, -1);
            var5[3].drawWithIndexedSkipRuns(var6Lifetime1, 0);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var5_ref), "MinerDisturbance.FA(" + param0 + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    final void clearClientResources(int param0) {
        try {
          KeyboardInputHandler.clearStaticReferences(0);
          MineMenuPageSwitch.clearStaticReferences((byte) 125);
          GamePacketInput.clearStaticReferences(param0 ^ 6777);
          GameAppletShell.clearGameShellSharedReferences(-1);
          MouseInputHandler.clearMouseInputSharedSprite(true);
          SoftwareRasterizer.clearStaticReferences();
          DecodedSpriteFrames.clearDecodedSpriteSharedReferences((byte) 75);
          ResourceArchive.clearStaticReferences((byte) -125);
          BitmapFont.clearStaticReferences();
          MidiPcmStream.clearSharedAudioAndAccountReferences((byte) 98);
          ClientStartupSupport.clearStaticReferences((byte) 127);
          CanvasSupport.clearStaticReferences(-14839);
          ClientSoundAndShortcutSupport.clearStaticReferences((byte) 105);
          ClientPlatformState.clearPlatformAndStatisticsReferences((byte) -61);
          HighscoreAndContactSupport.clearStaticReferences(111);
          MembershipExpansionPanel.clearExpansionArtworkAndText(94);
          AccountNameSuggestionSupport.clearAccountSuggestionReferences(10);
          NetworkGameClient.clearStaticReferences(124);
          HighscoreSubmissionQueue.clearStaticReferences(false);
          MineAudioAndAssetSupport.resetStaticState(111);
          MineMusicSelection.clearStaticReferences(2);
          StartupMediaSupport.clearStartupMediaText(param0 + 28807);
          HalfBlendTriangleRasterizer.clearStaticReferences(-60);
          GameTextResources.clearAccountValidationText((byte) 76);
          MineHintTimingNode.resetStaticState(param0 ^ 151);
          MineEditorTools.clearMineEditorSharedText(param0 ^ 49);
          SpriteAndAccountValidationState.clearStaticReferences(param0 - 98);
          PacketBuffer.clearStaticReferences(109);
          ClientException.resetStaticState((byte) 84);
          AsyncUrlDownload.clearStaticReferences(false);
          MouseWheelInput.clearStaticReferences((byte) 124);
          ActiveDialogState.clearStaticReferences((byte) 34);
          MineIntroAndHintSupport.clearStaticReferences((byte) 125);
          MonotonicClientClock.clearClockSharedArray(param0 + 8191);
          AppletStartupSupport.clearStaticReferences((byte) 69);
          SessionTransitionSupport.clearStaticReferences(26686);
          InteractiveLoginLauncher.clearStaticReferences((byte) 83);
          MineMenuInitialization.clearStaticReferences(42959);
          NamedSpriteLoader.clearStaticReferences(98);
          ChatHistoryEntry.clearStaticReferences(8192);
          LoadingStatusDisplay.clearStaticReferences(param0 ^ 2);
          MineAchievementDescriptions.clearStaticReferences(true);
          FrameTimer.clearStaticReferences((byte) 19);
          AwtRasterBuffer.resetStaticState(0);
          ArchiveLoadProgress.clearStaticReferences(20583);
          FullscreenFocusCanvas.clearStaticReferences((byte) 79);
          ViewportSizingController.clearStaticReferences(-26537);
          MinerMarket.clearStaticReferences((byte) -43);
          MineEntity.clearStaticReferences(param0 ^ -114);
          MineTile.clearStaticReferences();
          MineDebrisParticles.clearStaticReferences(5);
          IntrusiveNode.clearStaticReferences(2);
          IntrusiveDeque.clearStaticReferences((byte) -113);
          MineRankDescriptions.clearStaticReferences(-123);
          ClientTextSupport.clearStaticReferences(param0 ^ 14913);
          AccountFormState.clearStaticReferences((byte) 60);
          MineFluidGrid.clearStaticReferences(-2004317953);
          RequiredMineHintGate.clearStaticReferences(false);
          MineGridAndClientState.clearMineGridReferences(20);
          MusicPatchNode.clearDeclaredStaticReferences(param0 ^ 1);
          MidiFileReader.clearStaticReferences();
          MusicPatchPcmStream.clearStaticReferences((byte) -114);
          SoundCache.clearStaticReferences((byte) -25);
          AudioOutput.clearStaticReferences();
          CrossfadingMidiPcmStream.clearDeclaredStaticReferences(98);
          SpriteDecodeWidths.clearStaticReferences(-1003);
          ArchiveNetworkClient.resetStaticState(-104);
          DiskCacheWorker.clearSharedLevelText(false);
          ArchiveSourceManager.clearStaticReferences((byte) -113);
          BufferedRandomAccessFile.clearStaticReferences((byte) -83);
          BufferedSocket.clearMouseAndDialogReferences((byte) -121);
          AccountTextSupport.clearAccountTextReferences((byte) 28);
          HintAndKeyboardSupport.clearHintAndKeyboardReferences((byte) 109);
          ClientTextAndRasterSupport.clearMusicAndTextReferences(true);
          MenuSelectionInput.clearStaticReferences(true);
          MineProgressSupport.clearProgressSupportReferences(119);
          ModalDialogHost.clearStaticReferences((byte) 112);
          AccountCreationResultPanel.discardDeclaredStaticReferences((byte) -42);
          ProgressDialog.releaseDeclaredStaticReferences((byte) 126);
          ProgressMessageDialog.resetStaticState(param0 ^ 28777);
          AccountRegistrationPanel.resetStaticState(120);
          GuestPlayConfirmationForm.clearStaticReferences(true);
          LoginPanel.resetStaticState(20);
          DisplayNameSelectionPanel.clearDeclaredStaticReferences((byte) -106);
          AccountTextInput.clearStaticReferences(-1);
          WidgetTheme.clearStaticReferences(-1);
          ClientNoticeAndMouseSupport.clearStaticReferences((byte) -118);
          ArchiveIndex.clearArchiveIndexSharedReferences(16704);
          GzipDecompressor.clearStaticReferences((byte) 117);
          ArchiveProvider.clearStaticReferences(-7672);
          EncodedNameLoginSupport.clearEncodedNameCredentialKind(true);
          ClientSocketRequestState.clearStaticReferences(param0 + 96);
          BeveledFrameFactory.clearSharedByteStorage(5565);
          LoginCredentialKind.clearStaticReferences(-65);
          LoginCredentials.resetStaticState(param0 - 1);
          CipherPacketBuffer.clearStaticReferences(false);
          MineResultsProcessor.clearStaticReferences((byte) -73);
          PcmResampler.clearAccountPromptResources(param0 - 8);
          MineDepthProfile.clearStaticReferences(0);
          DisplaySupport.clearStaticReferences(-94);
          DualLinkNode.clearDeclaredStaticReferences(-483);
          IndexedSpriteState.clearStaticReferences((byte) 123);
          LoadingTextAndAccountLabels.clearStaticReferences(33);
          MineMenuPage.clearStaticReferences((byte) 119);
          IncomingGamePacketState.clearIncomingPacketReferences(false);
          AccountStatusText.clearStaticReferences((byte) -124);
          AchievementPopupEntry.clearDeclaredStaticReferences(param0 + 17);
          ClientStartupState.clearStaticReferences(param0 ^ -12662);
          MineMenuRenderSupport.clearStaticReferences(-12);
          FullscreenFrameDisposer.resetStaticState(24044);
          SpriteState.clearStaticReferences(true);
          SocketArchiveNetworkClient.clearStaticReferences(param0 ^ 201);
          SecondaryNodeQueue.clearStaticReferences(112);
          NetworkArchiveRequest.releaseDeclaredStaticReferences(256);
          SectorCacheStore.clearPlatformUrlReferences((byte) -116);
          DiskArchiveRequest.releaseDeclaredStaticReferences(param0 + 125);
          CachedArchiveSource.clearStaticReferences(true);
          BoundedRandomAccessFile.clearStaticReferences(param0);
          ClientConnectionSupport.clearStaticReferences((byte) -128);
          AccountConnectionResources.clearStaticReferences(param0 ^ 16575);
          ArchiveRequest.clearStaticReferences((byte) -86);
          IsaacRandom.clearStaticReferences((byte) 81);
          GameCanvas.clearStaticReferences((byte) -22);
          MineMenuBackdrop.clearStaticReferences(-109);
          ByteStorage.clearStaticReferences((byte) -112);
          Bzip2Decompressor.clearStaticReferences();
          Bzip2State.resetStaticState(param0 - 129);
          MidiNoteMask.clearDeclaredStaticReferences(param0 - 28582);
          MusicPatch.clearDeclaredStaticReferences(param0 + 105);
          MusicPatchEnvelope.clearEnvelopeSharedReferences(-1);
          PcmOutputWorker.clearStaticReferences(90);
          LoginAndMineState.clearStaticReferences((byte) -56);
          DefaultTextWidgetRenderer.clearStaticReferences(-7709);
          SpriteFrameLoader.clearSpriteLoaderReferences((byte) -100);
          LabeledCheckboxRenderer.clearStaticReferences((byte) -91);
          StatefulWidgetRenderer.clearDeclaredStaticReferences(-112);
          DialWidgetRenderer.clearStaticReferences(0);
          MarkerSliderRenderer.resetStaticState(-1);
          IntrusiveDequeCursor.clearStaticReferences(-125);
          UiWidget.clearWidgetStaticReferences(-95);
          SingleChildWidgetContainer.resetStaticState(0);
          ModalDialog.clearDeclaredStaticReferences((byte) 15);
          TextLayout.clearStaticReferences(false);
          LabeledWidgetContainer.clearDeclaredStaticReferences(43);
          ValidatedTextField.resetStaticState(-125);
          EditableTextField.clearDeclaredStaticReferences(param0 ^ -2);
          DequeWidgetContainer.clearStaticReferences((byte) -15);
          ContentTransitionDialog.releaseDeclaredStaticReferences((byte) -36);
          ResizableModalDialog.clearDialogSharedResources((byte) 87);
          StripedProgressWidget.clearStaticReferences((byte) 91);
          NameSuggestionsPanel.clearDeclaredStaticReferences(-2638);
          RichTextWidget.resetStaticState(param0 - 3);
          ValidationStatusIcon.clearStaticReferences((byte) 84);
          ValidationStatusWidget.clearDeclaredStaticReferences(256);
          CheckboxWidget.clearStaticReferences((byte) -53);
          TextFieldValidator.clearTextValidatorSharedReferences(false);
          MineStoryText.clearStaticReferences(1);
          RegistrationAgreementPane.resetStaticState((byte) 54);
          MineSplashSound.clearStaticReferences(-20);
          SoftwareRasterProjection.clearStaticReferences();
          NamedRgbSpriteLoader.clearStaticReferences(false);
          FullscreenStatusDialog.releaseDeclaredStaticReferences((byte) 102);
          VorbisSample.clearStaticReferences();
          MeshMaterial.clearStaticReferences(-105);
          SoftwareMesh.clearStaticReferences(-98);
          GameCanvasState.clearGameCanvasAndSprites((byte) 102);
          MineAchievementMenu.resetStaticState(14480);
          AccountDialogHostState.clearStaticReferences(30520);
          DialogFadeOutState.resetStaticState(true);
          MineEquipmentState.clearStaticReferences((byte) 104);
          WidgetStyleProperties.releaseDeclaredStaticReferences(param0 - 258);
          SecondaryNodeHashTable.clearStaticReferences(param0 - 1);
          ReflectionCheckRequest.clearMineSoundAndTextReferences(-2869);
          MineMusicAndScoreState.clearStaticReferences(true);
          VorbisFloor.clearStaticReferences();
          ExpansionPanelState.clearStaticReferences(true);
          AccountNameRules.clearStaticReferences(-124);
          QuickChatPhraseRepository.clearStaticReferences(-105);
          WeightedLruCache.clearStaticReferences(127);
          LoginDialogSupport.clearStaticReferences(-4);
          HuffmanDecoder.resetStaticState((byte) 14);
          OutgoingGamePacketState.clearStaticReferences((byte) -18);
          MineScoreAndPlayerAssets.clearStaticReferences(0);
          SocketConnector.clearStaticReferences((byte) 39);
          ProxyAuthenticationRequiredException.clearStaticReferences(92);
          NanoFrameTimer.clearFrameTimerSharedReferences(param0 ^ 11);
          ImageProducerRasterBuffer.clearDisplayNamePromptText(16711680);
          DialogResizeStage.clearStaticReferences(param0 - 23642);
          DisplayMode.clearStaticReferences(119);
          MineHintPopup.clearStaticReferences((byte) -107);
          SynthesizerVoice.clearStaticReferences();
          WhirlpoolHasher.clearStaticReferences(-31434);
          RadialSelectorWidget.clearDeclaredStaticReferences(param0 - 117);
          MarkerSlider.clearMenuTextAndArtwork(2);
          PendingRankingQueries.clearStaticReferences((byte) -76);
          SoundFilter.clearStaticReferences();
          DelimitedTextField.resetStaticState((byte) -69);
          DirectByteStorage.clearStaticReferences(param0 - 1);
          RichTextLayout.clearStaticReferences(0);
          GrowableIntArray.clearStaticReferences((byte) -123);
          DraggableWidgetContainer.clearDeclaredStaticReferences(27934);
          DropTargetWidgetContainer.clearDeclaredStaticReferences(-13673);
          TitleMusicAndTextSupport.clearTitleMusicAndResources(0);
          QuickChatParameterType.clearStaticReferences(15917);
          IterableNodeHashTable.clearStaticReferences(-1);
          SecondaryNodeDeque.clearStaticReferences(2207);
          CacheValueEntry.clearStaticReferences((byte) 79);
          StrongCacheValueEntry.releaseDeclaredStaticReferences(-116);
          ProxySocketConnector.clearAccountSetupReferences(29);
          NodeHashTableIterator.clearMinePhysicsText(-102);
          SecondaryNodeDequeIterator.clearStaticReferences(35);
          AchievementSubmission.clearDeclaredStaticReferences(param0 ^ -3036);
          EmailAvailabilityQuery.clearStaticReferences((byte) -63);
          ClientConnectionState.clearStaticReferences((byte) -67);
          DelayedGamePacket.clearDeclaredStaticReferences(111);
          SavedDataReadRequest.clearDeclaredStaticReferences(param0 - 12708);
          SavedDataWriteRequest.clearDeclaredStaticReferences(-16935);
          AccountRequestState.releaseStatics((byte) 126);
          AccountServiceResult.clearAccountAndNoticeResources(-20613);
          HighscoreRequest.resetStaticState(param0 - 52);
          HighscoreSubmission.clearDeclaredStaticReferences(param0 ^ 1);
          CsvAndClientPacketSupport.clearSharedTextAndSprites(-114);
          SoundEffectPlayback.clearDeclaredStaticReferences(42);
          PlaceIronOreEditorTool.clearStaticReferences(-10887);
          PlaceSilverOreEditorTool.clearStaticReferences(-115);
          PlaceGoldOreEditorTool.clearStaticReferences(127);
          PlaceEffluviumOreEditorTool.clearStaticReferences(8225);
          PlaceFreeziumOreEditorTool.clearStaticReferences((byte) 45);
          PlaceDiamondOreEditorTool.clearStaticReferences((byte) -57);
          ClearRockEditorTool.clearSharedTileTextAndArtwork(-9392);
          PlaceRockEditorTool.resetStaticState(3);
          PlaceIceEditorTool.clearRankingAndMenuReferences(param0 ^ 16777214);
          PlaceSnowEditorTool.clearStaticReferences(true);
          PlaceBouldersEditorTool.clearStaticReferences(false);
          ClearFluidEditorTool.clearMineBackgroundAssets(0);
          FillWaterEditorTool.clearStaticReferences(param0 + 2);
          FillGasEditorTool.clearStaticReferences(1);
          FillOilEditorTool.clearStaticReferences(3);
          PlaceMythEditorTool.clearStaticReferences(param0 ^ 3);
          PlaceWalrusEditorTool.clearStaticReferences(31960);
          PlaceBonesEditorTool.clearStaticReferences((byte) -44);
          FinishEditingAction.clearEditorDisplayReferences(160);
          PrintMineValueAction.clearStaticReferences(param0 ^ 0);
          CenterCameraOnMinerAction.clearStaticReferences(param0 + 113);
          ShowMinerAndLightAction.clearStaticReferences(76);
          ToggleEndGameScreenAction.clearLocalizationSupportReferences((byte) -90);
          TintedButtonRenderer.clearStaticReferences((byte) -9);
          UnderlinedLinkRenderer.clearStaticReferences(param0 - 117);
          GradientBorderTextRenderer.clearStaticReferences((byte) -61);
          LoadingProgressSupport.clearLoadingProgressResources(42);
          CheckboxWidgetRenderer.clearStaticReferences((byte) 110);
          AlphaWidgetContainer.clearContainerSharedText(65536);
          ContactListEntry.clearStaticReferences((byte) -30);
          RankingQuery.clearStaticReferences((byte) -118);
          ArchiveLoadRequirement.clearStaticReferences(false);
          MineDebrisParticle.clearStaticReferences((byte) -100);
          RasterTargetSnapshot.resetStaticState(0);
          DialogMessagePane.clearDeclaredStaticReferences((byte) -123);
          LoginMethodPreference.resetStaticState((byte) 22);
          EncodedNameLoginCredentials.clearMineSpriteAndTextReferences(12);
          AlternateEncodedNameLoginCredentials.clearStaticReferences((byte) -121);
          EmailLoginCredentials.clearEmailCredentialSharedReferences(-640);
          DelimitedTextRecord.clearStaticReferences((byte) -96);
          MineHintHistory.clearStaticReferences(-15649);
          MineEditorShortcut.clearStaticReferences((byte) -91);
          WidgetAppearance.clearMenuLayoutReferences(19);
          TextLineMetrics.clearStaticReferences(125);
          PasswordValidator.clearDeclaredStaticReferences(param0 - 2);
          ConfirmedEmailAvailabilityValidator.clearAccountValidatorText(4);
          AgeValidator.clearCanvasAndAchievementReferences(-27836);
          MatchingFieldValidator.clearStaticReferences((byte) 23);
          DialogTransitionStage.clearStaticReferences(68);
          TextHotspotBounds.clearDeclaredStaticReferences(param0 ^ 1);
          MineHintAndSpriteState.clearSavedDataQueueAndArtwork(false);
          DebouncedFieldValidator.clearStaticReferences(param0 + 1626);
          FullscreenNoticeType.clearStaticReferences((byte) 125);
          IntegerArrayQuery.clearDeclaredStaticReferences(110);
          ProgressRecordSubmission.clearDeclaredStaticReferences(-128);
          EmailValidationError.clearStaticReferences(param0 ^ 29749);
          this.field_s = null;
          this.field_L = null;
          this.field_Q = null;
          this.field_D = null;
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "MinerDisturbance.EA(" + param0 + ')');
        }
    }

    private final void drawMiningTargetHighlights(int param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var7Lifetime1;
        int var7Lifetime2;
        int var7Lifetime3;
        int var7Lifetime4;
        int var7Lifetime5;
        int var7Lifetime6;
        int var7Lifetime7;
        int var8Lifetime1;
        int var8Lifetime2;
        int var8Lifetime3;
        int var8Lifetime4;
        int var8Lifetime5;
        int var8Lifetime6;
        int var8Lifetime7;
        try {
          if (MineHintAndSpriteState.field_c &&
            HintAndKeyboardSupport.field_b &&
            !this.field_K) {
            var2_int = CacheValueEntry.hasSolidTileContact(param0 ^ 1) ? 1 : 0;
            if (var2_int == 0 &&
              !MineEquipmentState.field_b[5]) {
              return;
            }
            var5 = 0;
            var6 = 0;
            if (DelimitedTextField.field_r > 0) {
              var5 = (int)((Math.random() * (double)DelimitedTextField.field_r - (double)(DelimitedTextField.field_r / 2)) / 20.0);
              if (var5 > 16) {
                var5 = 16;
              }
              var6 = (int)((Math.random() * (double)DelimitedTextField.field_r - (double)(DelimitedTextField.field_r / 2)) / 40.0);
              if (var5 < -16) {
                var5 = -16;
              }
              if (16 < var6) {
                var6 = 16;
              }
              if (var6 < -16) {
                var6 = -16;
              }
            }
            var4 = -ClientException.field_d + SavedDataWriteRequest.field_t * 32;
            var3 = -ToggleEndGameScreenAction.field_c + NanoFrameTimer.field_k * 32;
            var4 = -4 + var4 + (var6 >> 1);
            var3 = (var5 >> 1) + var3 - 4;
            var9 = (int)(80.0 * Math.sin(0.1 * (double)MineAchievementDescriptions.field_f) + 100.0);
            var10 = 4281405;
            if (var2_int != 0 &&
              !PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_b &&
              PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a && (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_a ||
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a)) {
              var8 = var4 - 32;
              var7 = var3 - 32;
              SoftwareRasterizer.fillRectangleAlpha(var7, var8, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7, var8, 32, 32, var10);
              GameCanvasState.field_b[0].draw(var7, var8);
            }
            if (var2_int != 0 &&
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_b &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t - 1].field_a) {
              var7Lifetime1 = var3;
              var8Lifetime1 = var4 - 32;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime1, var8Lifetime1, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime1, var8Lifetime1, 32, 32, var10);
              GameCanvasState.field_b[1].draw(var7Lifetime1, var8Lifetime1);
            }
            if (var2_int != 0 &&
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t - 1].field_b &&
              PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a && (!PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a ||
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][-1 + SavedDataWriteRequest.field_t].field_a)) {
              var8Lifetime2 = -32 + var4;
              var7Lifetime2 = 32 + var3;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime2, var8Lifetime2, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime2, var8Lifetime2, 32, 32, var10);
              GameCanvasState.field_b[2].draw(var7Lifetime2, var8Lifetime2);
            }
            if (!PlaceSilverOreEditorTool.field_e[param0 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_b &&
              PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a) {
              var8Lifetime3 = var4;
              var7Lifetime3 = var3 + 32;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime3, var8Lifetime3, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime3, var8Lifetime3, 32, 32, var10);
              GameCanvasState.field_b[3].draw(var7Lifetime3 + (GameCanvasState.field_b[3].field_x >> 2), var8Lifetime3 + (GameCanvasState.field_b[3].field_A >> 2));
            }
            if (var2_int != 0 &&
              !PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_b &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t + 1].field_a && (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_a ||
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_a)) {
              var8Lifetime4 = 32 + var4;
              var7Lifetime4 = 32 + var3;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime4, var8Lifetime4, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime4, var8Lifetime4, 32, 32, var10);
              GameCanvasState.field_b[4].draw(var7Lifetime4, var8Lifetime4);
            }
            if (var2_int != 0 &&
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_b &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_a) {
              var8Lifetime5 = 32 + var4;
              var7Lifetime5 = var3;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime5, var8Lifetime5, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime5, var8Lifetime5, 32, 32, var10);
              GameCanvasState.field_b[5].draw(var7Lifetime5, var8Lifetime5);
            }
            if (var2_int != 0 &&
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t + 1].field_b &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][1 + SavedDataWriteRequest.field_t].field_a && (!PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a ||
              !PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_a)) {
              var7Lifetime6 = var3 - 32;
              var8Lifetime6 = var4 + 32;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime6, var8Lifetime6, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime6, var8Lifetime6, 32, 32, var10);
              GameCanvasState.field_b[6].draw(var7Lifetime6, var8Lifetime6);
            }
            if (!PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_b &&
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_a) {
              var8Lifetime7 = var4;
              var7Lifetime7 = var3 - 32;
              SoftwareRasterizer.fillRectangleAlpha(var7Lifetime7, var8Lifetime7, 32, 32, var10, var9);
              SoftwareRasterizer.drawRectangleOutline(var7Lifetime7, var8Lifetime7, 32, 32, var10);
              GameCanvasState.field_b[7].draw(var7Lifetime7, var8Lifetime7);
            }
            return;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.CB(" + param0 + ')');
        }
    }

    private final void drawEndGameScreen(boolean param0) {
        int stackIn_134_0 = 0;
        int stackIn_188_1 = 0;
        boolean stackIn_189_2 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        String var8_ref_String = null;
        int var8 = 0;
        String var9_ref_String = null;
        int var9 = 0;
        int var10_int = 0;
        String var10 = null;
        int[] var10_array = null;
        int var11 = 0;
        int var12 = 0;
        String var12_ref_String = null;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        var15 = field_ab;
        try {
          if (128 > MidiPcmStream.field_Z) {
            if (MidiPcmStream.field_Z < 64) {
              var2_int = 255 - MidiPcmStream.field_Z * 4;
              MinerMarket.field_u.drawWithOpacity(0, 0, var2_int);
              ClientStartupState.field_e.drawWithOpacity(7, 0, var2_int);
              PlaceSilverOreEditorTool.field_d.drawWithOpacity(628, 0, var2_int);
              NameSuggestionsPanel.field_M.drawWithOpacity(7, 472, var2_int);
            }
            var2_int = 640 * MidiPcmStream.field_Z / 64;
            SoftwareRasterizer.setClip(0, 0, var2_int, 480);
          }
          boolean decompiledFrameRemainder12 = true;
          var2_int = 73;
          var3 = 245;
          var4 = 70;
          var5 = MineAchievementMenu.field_d.field_E + MineAchievementMenu.field_d.field_I;
          if (0 != ViewportSizingController.field_h) {
            MenuSelectionInput.field_h[AchievementPopupEntry.field_o].draw(0, 0);
            if (this.field_T < 0 ||
              !(this.field_T <= (-1 + AchievementSubmission.field_u[ViewportSizingController.field_h].length))) {
              this.field_T = BufferedSocket.nextGameRandomInt((byte) -73, AchievementSubmission.field_u[ViewportSizingController.field_h].length);
            }
            boolean decompiledFrameRemainder11 = true;
            regionExit1: {
              regionExit2: {
                regionExit3: {
                  regionExit4: {
                    boolean decompiledFrameRemainder10 = true;
                    boolean decompiledFrameRemainder9 = true;
                    boolean decompiledFrameRemainder8 = true;
                    boolean decompiledFrameRemainder7 = true;
                    boolean decompiledFrameRemainder6 = true;
                    boolean decompiledFrameRemainder5 = true;
                    boolean decompiledFrameRemainder4 = true;
                    boolean decompiledFrameRemainder3 = true;
                    boolean decompiledFrameRemainder2 = true;
                    boolean decompiledFrameRemainder1 = true;
                    boolean decompiledFrameRemainder0 = true;
                    var8_ref_String = AchievementSubmission.field_u[ViewportSizingController.field_h][this.field_T];
                    PacketBuffer.field_n.field_T[0][SpriteAndAccountValidationState.field_e] = 4408131;
                    PacketBuffer.field_n.field_T[0][ClientMetricsRequest.field_p] = 0;
                    PacketBuffer.field_n.field_T[0][PlaceIronOreEditorTool.field_b] = 14540253;
                    var10_int = ViewportSizingController.field_h;
                    if ((var10_int != 4) &&
                      (decompiledFrameRemainder0 = (var10_int != 1)) &&
                      (decompiledFrameRemainder1 = (var10_int != 7 ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder2 = (10 != var10_int ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder3 = (var10_int != 5 ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder4 = (var10_int != 13 ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder5 = (var10_int != 3 ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder6 = (var10_int != 2 ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder7 = (var10_int != 6 ||
                      var15 != 0)) &&
                      (decompiledFrameRemainder8 = (0 != var10_int)) &&
                      (decompiledFrameRemainder9 = (var10_int != 8)) &&
                      (decompiledFrameRemainder10 = (var10_int != 9 ||
                      var15 != 0))) {
                      switch (var10_int) {
                        case 11:
                          break regionExit4;
                        case 12:
                          break regionExit3;
                        default:
                          break regionExit1;
                        case 14:
                          if (var15 == 0) {
                            break regionExit2;
                          }
                          break;
                      }
                    }
                    if ((decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4) &&
                      (decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2) &&
                      (decompiledFrameRemainder1) &&
                      (decompiledFrameRemainder0)) {
                      var9_ref_String = UnderlinedLinkRenderer.field_b;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4) &&
                      (decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2) &&
                      (decompiledFrameRemainder1)) {
                      var9_ref_String = MatchingFieldValidator.field_k;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4) &&
                      (decompiledFrameRemainder3) &&
                      (decompiledFrameRemainder2)) {
                      var9_ref_String = FullscreenNoticeType.field_b;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4) &&
                      (decompiledFrameRemainder3)) {
                      var9_ref_String = AppletStartupSupport.field_d;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5) &&
                      (decompiledFrameRemainder4)) {
                      var9_ref_String = SavedDataWriteRequest.field_s;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6) &&
                      (decompiledFrameRemainder5)) {
                      var9_ref_String = TextLineMetrics.field_c;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7) &&
                      (decompiledFrameRemainder6)) {
                      var9_ref_String = SoftwareMesh.field_z;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8) &&
                      (decompiledFrameRemainder7)) {
                      var9_ref_String = MineMenuPageSwitch.field_c;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9) &&
                      (decompiledFrameRemainder8)) {
                      var9_ref_String = IntrusiveDequeCursor.field_d;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10) &&
                      (decompiledFrameRemainder9)) {
                      var9_ref_String = DebouncedFieldValidator.field_a;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if ((decompiledFrameRemainder11) &&
                      (decompiledFrameRemainder10)) {
                      var9_ref_String = MineRankDescriptions.field_a;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                    if (decompiledFrameRemainder11) {
                      var9_ref_String = DisplayMode.field_d;
                      decompiledFrameRemainder11 = (var15 != 0);
                    }
                  }
                  if (decompiledFrameRemainder11) {
                    var9_ref_String = ProgressDialog.field_bb;
                    decompiledFrameRemainder11 = (var15 != 0);
                  }
                }
                if (decompiledFrameRemainder11) {
                  var9_ref_String = PlaceBouldersEditorTool.field_c;
                  decompiledFrameRemainder11 = (var15 != 0);
                }
              }
              if (decompiledFrameRemainder11) {
                var9_ref_String = HighscoreAndContactSupport.field_a;
                decompiledFrameRemainder11 = (var15 != 0);
              }
            }
            if (decompiledFrameRemainder11) {
              var9_ref_String = MinerMarket.field_z;
            }
            var4 -= 10;
            var4 = var4 + MineAchievementMenu.field_d.drawParagraph(var9_ref_String, 100, var4, 130, 480, 16777215, 6710886, 1, 0, var5) * var5;
            var4 += 10;
            var10 = CheckboxWidget.field_J;
            if (var10 == null) {
              var10 = DelimitedTextField.field_s;
            }
            PacketBuffer.field_n.drawParagraph(BitmapFont.truncateWithEllipsis(PacketBuffer.field_n, var10, 170), -80 + (MenuSelectionInput.field_h[AchievementPopupEntry.field_o].field_x >> 1), var4, 160, PacketBuffer.field_n.field_E + PacketBuffer.field_n.field_I, 0, -1, 1, 0, 0);
            var4 += 40;
            var7 = 175;
            MineAchievementMenu.field_d.drawParagraph(var8_ref_String, var2_int, var4, var3 - var2_int, var5 * 3, 16777215, 6710886, 1, 1, var5);
            var6 = 70;
            var11 = var6;
            var12 = var7;
            if (AchievementPopupEntry.field_o == 1) {
              var13 = 28;
              var12 += 8;
              var11 -= 6;
              if (!(1 >= MarkerSlider.getGameScoreMultiplier(param0))) {
                var13 = 26;
                if (var15 != 0) {
                  var13 = 32;
                }
              }
            } else {
              var13 = 32;
            }
            AccountDialogHostState.field_d[0].draw(var11, var12);
            var14 = 12566463;
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -112, SectorCacheStore.field_c, new String[]{Integer.toString(DiskCacheWorker.field_g[0]), Integer.toString(DiskCacheWorker.field_g[0] * 100)}), 32 + var6, 30 + var7, var14, -1);
            var12 = var12 + var13;
            var7 = var7 + var13;
            var14 = 13619151;
            AccountDialogHostState.field_d[1].draw(var11, var12);
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -93, MusicPatchPcmStream.field_A, new String[]{Integer.toString(DiskCacheWorker.field_g[1]), Integer.toString(DiskCacheWorker.field_g[1] * 250)}), var6 + 32, var7 + 30, var14, -1);
            var7 = var7 + var13;
            var12 = var12 + var13;
            var14 = 14671839;
            AccountDialogHostState.field_d[2].draw(var11, var12);
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -116, MineAudioAndAssetSupport.field_h, new String[]{Integer.toString(DiskCacheWorker.field_g[2]), Integer.toString(DiskCacheWorker.field_g[2] * 500)}), var6 + 32, 30 + var7, var14, -1);
            var7 = var7 + var13;
            var12 = var12 + var13;
            var14 = 15724527;
            AccountDialogHostState.field_d[3].draw(var11, var12);
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -120, MarkerSliderRenderer.field_h, new String[]{Integer.toString(DiskCacheWorker.field_g[3]), Integer.toString(DiskCacheWorker.field_g[3] * 750)}), var6 + 32, var7 + 30, var14, -1);
            if (AchievementPopupEntry.field_o == 1) {
              var12 = var12 + var13;
              var7 = var7 + var13;
              var14 = 15724527;
              AccountDialogHostState.field_d[5].draw(var11, var12);
              if (ViewportSizingController.field_h == 0) {
                var14 = 3092271;
              }
              MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -118, MenuSelectionInput.field_a, new String[]{Integer.toString(DiskCacheWorker.field_g[5]), Integer.toString(1000 * DiskCacheWorker.field_g[5])}), 32 + var6, var7 + 30, var14, -1);
            }
            var7 = var7 + var13;
            var12 = var12 + var13;
            AccountDialogHostState.field_d[4].draw(var11, var12);
            var14 = 16777215;
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -91, CacheValueEntry.field_u, new String[]{Integer.toString(DiskCacheWorker.field_g[4]), Integer.toString(2500 * DiskCacheWorker.field_g[4])}), 32 + var6, var7 + 30, var14, -1);
            var7 += 32;
            var7 = 0;
            var6 = MenuSelectionInput.field_h[AchievementPopupEntry.field_o].field_x >> 1;
            decompiledFrameRemainder12 = (var15 != 0);
          }
          if (decompiledFrameRemainder12) {
            ArchiveIndex.drawNineSliceFrame(30, 420, 15, 360, (byte) 113, MidiNoteMask.field_o[AchievementPopupEntry.field_o]);
            var8 = 75;
            ClientNoticeAndMouseSupport.field_d[AchievementPopupEntry.field_o].draw(60, var8);
            ClientNoticeAndMouseSupport.field_d[AchievementPopupEntry.field_o].drawVerticalFlip(60, 285);
            ClientNoticeAndMouseSupport.field_d[AchievementPopupEntry.field_o].drawHorizontalFlip(270, var8);
            ClientNoticeAndMouseSupport.field_d[AchievementPopupEntry.field_o].flipVertically();
            ClientNoticeAndMouseSupport.field_d[AchievementPopupEntry.field_o].drawHorizontalFlip(270, 285);
            var2_int = 100;
            var3 = 295;
            ClientNoticeAndMouseSupport.field_d[AchievementPopupEntry.field_o].flipVertically();
            if (0 > this.field_T ||
              !(this.field_T <= AchievementSubmission.field_u[ViewportSizingController.field_h].length - 1)) {
              this.field_T = BufferedSocket.nextGameRandomInt((byte) -73, AchievementSubmission.field_u[ViewportSizingController.field_h].length);
            }
            var9_ref_String = AchievementSubmission.field_u[ViewportSizingController.field_h][this.field_T];
            PacketBuffer.field_n.field_T[0][SpriteAndAccountValidationState.field_e] = 9737364;
            PacketBuffer.field_n.field_T[0][ClientMetricsRequest.field_p] = 0;
            PacketBuffer.field_n.field_T[0][PlaceIronOreEditorTool.field_b] = 12892208;
            var10 = CheckboxWidget.field_J;
            if (var10 == null) {
              var10 = MidiNoteMask.field_q;
            }
            stackIn_134_0 = (MineScoreAndPlayerAssets.field_c < 1000000) ? 0 : 30;
            var11 = stackIn_134_0;
            PacketBuffer.field_n.drawCentred(var10, 195, 112 + var11, 0, -1);
            MineAchievementMenu.field_d.drawParagraph(var9_ref_String, var2_int, var11 + 137, -var2_int + var3, 50, 12584192, 6710886, 1, 1, var5);
            var12_ref_String = DebouncedFieldValidator.field_a;
            var6 = 100;
            MineAchievementMenu.field_d.drawParagraph(var12_ref_String, 40, var11 - MineAchievementMenu.field_d.field_E + (var4 - MineAchievementMenu.field_d.field_I + 70), 310, 20, 0, 16777215, 1, 0, -1);
            var7 = var11 + 175;
            var13 = 32;
            if (1 == AchievementPopupEntry.field_o) {
              var13 = 28;
            }
            DiskArchiveRequest.field_E.draw(var6, 15 + var7);
            var14 = 12566463;
            if (ViewportSizingController.field_h == 0) {
              var14 = 10526880;
            }
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -78, SectorCacheStore.field_c, new String[]{Integer.toString(DiskCacheWorker.field_g[0]), Integer.toString(100 * DiskCacheWorker.field_g[0])}), var6 + 32, 30 + var7, var14, -1);
            var7 = var7 + var13;
            var14 = 13619151;
            ArchiveRequest.field_y.draw(var6, 15 + var7);
            if (ViewportSizingController.field_h == 0) {
              var14 = 9408399;
            }
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -109, MusicPatchPcmStream.field_A, new String[]{Integer.toString(DiskCacheWorker.field_g[1]), Integer.toString(DiskCacheWorker.field_g[1] * 250)}), var6 + 32, 30 + var7, var14, -1);
            var7 = var7 + var13;
            OutgoingGamePacketState.field_a.draw(var6, 15 + var7);
            var14 = 14671839;
            if (0 == ViewportSizingController.field_h) {
              var14 = 5197647;
            }
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -80, MineAudioAndAssetSupport.field_h, new String[]{Integer.toString(DiskCacheWorker.field_g[2]), Integer.toString(500 * DiskCacheWorker.field_g[2])}), var6 + 32, var7 + 30, var14, -1);
            var7 = var7 + var13;
            var14 = 15724527;
            MidiPcmStream.field_ab.draw(var6, 17 + var7);
            if (ViewportSizingController.field_h == 0) {
              var14 = 3092271;
            }
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -115, MarkerSliderRenderer.field_h, new String[]{Integer.toString(DiskCacheWorker.field_g[3]), Integer.toString(750 * DiskCacheWorker.field_g[3])}), 32 + var6, 30 + var7, var14, -1);
            var7 = var7 + var13;
            if (1 == AchievementPopupEntry.field_o) {
              var14 = 15724527;
              AccountDialogHostState.field_d[5].draw(-6 + var6, 6 + var7);
              if (ViewportSizingController.field_h == 0) {
                var14 = 3092271;
              }
              MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -80, MenuSelectionInput.field_a, new String[]{Integer.toString(DiskCacheWorker.field_g[5]), Integer.toString(1000 * DiskCacheWorker.field_g[5])}), 32 + var6, var7 + 30, var14, -1);
              var7 = var7 + var13;
            }
            FillOilEditorTool.field_c.draw(var6, var7 + 15);
            var14 = 16777215;
            if (ViewportSizingController.field_h == 0) {
              var14 = 0;
            }
            MineAchievementMenu.field_d.drawString(DefaultTextStyle.substituteIndexedPlaceholders((byte) -110, CacheValueEntry.field_u, new String[]{Integer.toString(DiskCacheWorker.field_g[4]), Integer.toString(2500 * DiskCacheWorker.field_g[4])}), var6 + 32, 30 + var7, var14, -1);
            var7 = 0;
            var6 = 195;
          }
          if (MarkerSlider.getGameScoreMultiplier(param0) > 1) {
            boolean decompiledSharedTail1 = (ViewportSizingController.field_h != 0);
            if (!decompiledSharedTail1) {
              var8 = 360;
              if (MineScoreAndPlayerAssets.field_c >= 1000000) {
                var8 = 380;
              }
              if (AchievementPopupEntry.field_o == 1) {
                var8 += 5;
              }
              MineAchievementMenu.field_d.drawCentred(DefaultTextStyle.substituteIndexedPlaceholders((byte) -94, SectorCacheStore.field_f, new String[]{Integer.toString(MarkerSlider.getGameScoreMultiplier(false))}), var6, var8, 0, -1);
              decompiledSharedTail1 = (var15 != 0);
            }
            if (decompiledSharedTail1) {
              MineAchievementMenu.field_d.drawCentred(DefaultTextStyle.substituteIndexedPlaceholders((byte) -91, SectorCacheStore.field_f, new String[]{Integer.toString(MarkerSlider.getGameScoreMultiplier(param0))}), var6, 360, 16776960, -1);
            }
          }
          if (0 == ViewportSizingController.field_h) {
            var8 = 386;
            if (MineScoreAndPlayerAssets.field_c >= 1000000) {
              var8 = 400;
            }
            MineAchievementMenu.field_d.drawCentred(BoundedRandomAccessFile.field_g, var6, var8, 0, -1);
          }
          var8 = 16776960;
          if (ViewportSizingController.field_h == 0) {
            var8 = 12584192;
            var7 = 80;
          }
          var7 = 408;
          var9 = var7;
          if (1000000 <= MineScoreAndPlayerAssets.field_c) {
            var9 += 10;
          }
          boolean decompiledFrameCompleted0 = true;
          MineAchievementMenu.field_d.drawCentred(DefaultTextStyle.substituteIndexedPlaceholders((byte) -83, MineMusicAndScoreState.field_c, new String[]{Integer.toString(MineScoreAndPlayerAssets.field_c)}), var6, var9, var8, -1);
          var7 += 32;
          var7 = 462;
          var6 = MenuSelectionInput.field_h[AchievementPopupEntry.field_o].field_x >> 1;
          if (ViewportSizingController.field_h == 0) {
            var7 = 80;
            var6 = 195;
            var10_array = new int[4];
            SoftwareRasterizer.saveClip(var10_array);
            SoftwareRasterizer.intersectClip(40, 54, 350, 426);
            var11 = Math.abs(RasterTargetSnapshot.field_w - 320) / 2;
            var12 = 0;
            while (307 > var12) {
              SoftwareRasterizer.drawHorizontalLineAlpha(var11 + 40 + var12, 450 - var12, 10, 16777215, 140);
              SoftwareRasterizer.drawHorizontalLineAlpha(var11 + 60 + var12, 450 - var12, 40, 16777215, 140);
              SoftwareRasterizer.drawHorizontalLineAlpha(var11 + 107 + var12, -var12 + 450, 30, 16777215, 140);
              SoftwareRasterizer.drawHorizontalLineAlpha(var11 + var12 + 152, 450 - var12, 6, 16777215, 140);
              var12++;
              if (var15 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              SoftwareRasterizer.restoreClip(var10_array);
            }
          }
          stackIn_188_1 = var8;
          stackIn_189_2 = !(param0);
          this.drawScoreRankAndBadge(stackIn_188_1, stackIn_189_2, var6, var7);
          if (64 < MidiPcmStream.field_Z) {
            var10 = TextLineMetrics.field_g;
            var11 = 400;
            var12 = 408;
            PrintMineValueAction.field_a.drawString(var10, -2 + var11, var12 + DisplaySupport.field_b.field_I, 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, var11 + 2, DisplaySupport.field_b.field_I + var12, 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, var11, DisplaySupport.field_b.field_I + var12 - 2, 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, var11, 2 + DisplaySupport.field_b.field_I + var12, 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, -1 + var11, -1 + var12 + DisplaySupport.field_b.field_I, 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, var11 + 1, var12 - (-DisplaySupport.field_b.field_I + 1), 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, -1 + var11, 1 + (DisplaySupport.field_b.field_I + var12), 4, 8218369);
            PrintMineValueAction.field_a.drawString(var10, var11 + 1, var12 - (-DisplaySupport.field_b.field_I - 1), 4, 8218369);
            boolean decompiledSharedTail0 = !(HalfBlendTriangleRasterizer.field_a);
            if (!decompiledSharedTail0) {
              PrintMineValueAction.field_a.drawString(var10, var11, DisplaySupport.field_b.field_I + var12, 15885602, -1);
              decompiledSharedTail0 = (var15 != 0);
            }
            if (decompiledSharedTail0) {
              PrintMineValueAction.field_a.drawString(var10, var11, DisplaySupport.field_b.field_I + var12, 16502531, -1);
            }
          }
          if (param0) {
            return;
          }
          AccountTextSupport.field_b = MineScoreAndPlayerAssets.field_c;
          SoftwareRasterizer.resetClip();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.FB(" + param0 + ')');
        }
    }

    private final void applyHorizontalMinerMovement(int param0) {
        int stackIn_74_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_ab;
        try {
          PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + ProgressMessageDialog.field_wb;
          if (80 < PlaceSnowEditorTool.field_d &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].isSolidTile()) {
            PlaceSnowEditorTool.field_d = 80;
            if (PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_v &&
              ProgressMessageDialog.field_wb > 28) {
              PlaceSilverOreEditorTool.field_e[1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_S = true;
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][SavedDataWriteRequest.field_t].field_r = 975;
              AccountRequestState.field_k = AccountRequestState.field_k + 10;
              ProgressMessageDialog.field_wb = -10;
              if (BeveledFrameFactory.field_b) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 28, SavedDataWriteRequest.field_t << 5, NanoFrameTimer.field_k + 1 << 5);
                if ((var4 != 0) &&
                  (ProgressMessageDialog.field_wb > 1)) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
                }
              }
            } else {
              if (ProgressMessageDialog.field_wb > 1) {
                ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
              }
            }
          }
          if (PlaceSnowEditorTool.field_d < -80 &&
            PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].isSolidTile()) {
            PlaceSnowEditorTool.field_d = -80;
            if (PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_v &&
              ProgressMessageDialog.field_wb < -28) {
              PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k - 1][SavedDataWriteRequest.field_t].field_S = true;
              PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_r = 975;
              ProgressMessageDialog.field_wb = 10;
              AccountRequestState.field_k = AccountRequestState.field_k + 10;
              if (BeveledFrameFactory.field_b) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 28, SavedDataWriteRequest.field_t << 5, -1 + NanoFrameTimer.field_k << 5);
                if ((var4 != 0) &&
                  (ProgressMessageDialog.field_wb < -1)) {
                  ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
                }
              }
            } else {
              if (ProgressMessageDialog.field_wb < -1) {
                ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
              }
            }
          }
          if (PlaceSnowEditorTool.field_d > 160) {
            PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d - 320;
            NanoFrameTimer.field_k = NanoFrameTimer.field_k + 1;
          }
          var2_int = -94 % ((2 - param0) / 61);
          if (-160 > PlaceSnowEditorTool.field_d) {
            NanoFrameTimer.field_k = NanoFrameTimer.field_k - 1;
            PlaceSnowEditorTool.field_d = PlaceSnowEditorTool.field_d + 320;
          }
          boolean decompiledFrameRemainder0 = true;
          if (!MineEquipmentState.field_b[18] && (!(MineEditorShortcut.field_s <= 0) ||
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t + 1].field_E ||
            PlaceSnowEditorTool.field_d > 0 &&
            PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k + 1][1 + SavedDataWriteRequest.field_t].field_E ||
            !(PlaceSnowEditorTool.field_d >= 0) &&
            PlaceSilverOreEditorTool.field_e[-1 + NanoFrameTimer.field_k][1 + SavedDataWriteRequest.field_t].field_E)) {
            stackIn_74_0 = 1;
            decompiledFrameRemainder0 = false;
          }
          else {
            stackIn_74_0 = 0;
          }
          var3 = stackIn_74_0;
          if (var3 != 0 &&
            (ClientNoticeAndMouseSupport.field_c & 3) == 0 &&
            !GuestPlayConfirmationForm.field_O[96] &&
            !GuestPlayConfirmationForm.field_O[97]) {
            if (ProgressMessageDialog.field_wb < 0) {
              ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb + 1;
              if ((var4 != 0) &&
                (ProgressMessageDialog.field_wb > 0)) {
                ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
              }
            } else {
              if (ProgressMessageDialog.field_wb > 0) {
                ProgressMessageDialog.field_wb = ProgressMessageDialog.field_wb - 1;
              }
            }
          }
          if (var3 != 0) {
            if ((ProgressMessageDialog.field_wb == 0 ||
              GuestPlayConfirmationForm.field_O[96] ||
              GuestPlayConfirmationForm.field_O[97]) &&
              (!(0 > ProgressMessageDialog.field_wb) ||
              !GuestPlayConfirmationForm.field_O[97])) {
              if (0 >= ProgressMessageDialog.field_wb) {
                return;
              }
              if (!GuestPlayConfirmationForm.field_O[96]) {
                return;
              }
            }
            MarkerSlider.playMineSound(42, -79);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.UA(" + param0 + ')');
        }
    }

    public final void init() {
        try {
          this.startWithDefaultSize("minerdisturbance", 13, -6622);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "MinerDisturbance.init()");
        }
    }

    final void initializeClient(int param0) {
        MidiPcmStream var2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2_ref = null;
        try {
          this.initializeFramework(false, 5, (byte) -121, 9, 7, 8, 10, 12);
          ViewportSizingController.field_h = 15;
          AchievementPopupEntry.field_r = 0;
          if (param0 <= 37) {
            this.submitMineHighscore(-122, -50);
          }
          SavedDataWriteRequest.field_r = 50;
          ValidatedTextField.field_V = false;
          DelimitedTextField.field_r = 0;
          IncomingGamePacketState.setGameScoreMultiplier(1, -22156);
          var2 = new MidiPcmStream();
          var2.setChannelProgram(128, -6242, 9);
          ContactListEntry.initializeGameAudioOutputs(ClientPlatformState.field_a, 22050, 512, (byte) -124, true, (java.awt.Component) ((Object) GameCanvasState.field_c), var2, 22050);
          this.configureGamePacketHandlers(false, (byte) -61, true, true, false);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "MinerDisturbance.NA(" + param0 + ')');
        }
    }

    final void submitMineHighscore(int param0, int param1) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param1 > 0 &&
            !IncomingGamePacketState.isGuestSession(false) &&
            !WhirlpoolHasher.field_f) {
            boolean decompiledSharedTail0 = (0 != AchievementPopupEntry.field_o);
            if (!decompiledSharedTail0) {
              HighscoreSubmissionQueue.queueHighscoreSubmission(NineSliceFrame.field_b, 65529, GuestPlayConfirmationForm.field_M, (byte) -66, MidiPcmStream.field_X, new int[]{param1}, 6, FillOilEditorTool.field_g, 3);
              decompiledSharedTail0 = (field_ab != 0);
            }
            if ((decompiledSharedTail0) &&
              (AchievementPopupEntry.field_o == 1)) {
              HighscoreSubmissionQueue.queueHighscoreSubmission(NineSliceFrame.field_b, 65528, GuestPlayConfirmationForm.field_M, (byte) -66, MidiPcmStream.field_X, new int[]{param1}, 7, FillOilEditorTool.field_g, 3);
            }
            OutgoingGamePacketState.field_b[AchievementPopupEntry.field_o] = null;
          }
          if (param0 != 3) {
            this.field_L = (int[]) null;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var3), "MinerDisturbance.AB(" + param0 + ',' + param1 + ')');
        }
    }

    private final boolean loadVolcanoAssets(int param0) {
        int var2_int = 0;
        RuntimeException var2 = null;
        int var4 = 0;
        RuntimeException decompiledCaughtException = null;
        IndexedSprite[] var2_array = null;
        int var3 = 0;
        IndexedSprite[] var2_arrayLifetime1;
        var4 = field_ab;
        try {
          if (MarkerSliderRenderer.field_f != null &&
            MarkerSliderRenderer.field_f.tryLoadGroupByName(false, "volcano")) {
            if (MineTile.field_j[0] == null) {
              MineTile.field_w = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("ores", MarkerSliderRenderer.field_f, "volcano", (byte) 127);
              MineTile.field_d[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("rocks", MarkerSliderRenderer.field_f, "volcano", (byte) 125);
              MineTile.field_P[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedrocks", MarkerSliderRenderer.field_f, "volcano", (byte) 122);
              MineTile.field_R[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedrocks2", MarkerSliderRenderer.field_f, "volcano", (byte) 109);
              MineTile.field_p[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("damagedrocks3", MarkerSliderRenderer.field_f, "volcano", (byte) 125);
              AccountDialogHostState.field_d = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("gemstones", MarkerSliderRenderer.field_f, "volcano", (byte) 113);
              MineTile.field_B = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("boulders", MarkerSliderRenderer.field_f, "volcano", (byte) 117);
              MineTile.field_x[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("slopes", MarkerSliderRenderer.field_f, "volcano", (byte) 121);
              MineTile.field_j[0] = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("sky", MarkerSliderRenderer.field_f, "volcano", (byte) 119);
              return false;
            }
            if (null == SoundEffectPlayback.field_t[0][0]) {
              MineMenuRenderSupport.field_c = NamedRgbSpriteLoader.loadNamedRgbSpriteFrames("interface_items", MarkerSliderRenderer.field_f, "volcano", (byte) 119);
              SoundEffectPlayback.field_t[0][0] = SoftwareMesh.loadNamedIndexedSprite("volcano", MarkerSliderRenderer.field_f, "rankings1", (byte) -77);
              var2_array = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("rankings2", "volcano", MarkerSliderRenderer.field_f, 1);
              ArrayBlockSupport.copyObjectRange(var2_array, 0, SoundEffectPlayback.field_t[0], 1, var2_array.length);
              var2_arrayLifetime1 = PlaceGoldOreEditorTool.loadNamedIndexedSpriteFrames("rankings3", "volcano", MarkerSliderRenderer.field_f, 1);
              ArrayBlockSupport.copyObjectRange(var2_arrayLifetime1, 0, SoundEffectPlayback.field_t[0], 6, var2_arrayLifetime1.length);
              SoundEffectPlayback.field_t[0][8] = SoftwareMesh.loadNamedIndexedSprite("volcano", MarkerSliderRenderer.field_f, "rankings4", (byte) -77);
              SoundEffectPlayback.field_t[0][9] = SoftwareMesh.loadNamedIndexedSprite("volcano", MarkerSliderRenderer.field_f, "rankings5", (byte) -77);
              var3 = 0;
              while (var3 < SoundEffectPlayback.field_t[0].length) {
                SoundEffectPlayback.field_t[0][var3].encodeTransparentRuns();
                var3++;
                if (var4 == 0) {
                  continue;
                }
                break;
              }
              return false;
            }
            var2_int = 13 % ((param0 + 15) / 50);
            if (null != MidiNoteMask.field_o[0][8]) {
              if (null == MinerMarket.field_u) {
                MinerMarket.field_u = DelayedGamePacket.loadNamedRgbSprite("screen_box_left", -29553, "volcano", MarkerSliderRenderer.field_f);
                PlaceSilverOreEditorTool.field_d = DelayedGamePacket.loadNamedRgbSprite("screen_box_right", -29553, "volcano", MarkerSliderRenderer.field_f);
                ClientStartupState.field_e = DelayedGamePacket.loadNamedRgbSprite("screen_box_top", -29553, "volcano", MarkerSliderRenderer.field_f);
                NameSuggestionsPanel.field_M = DelayedGamePacket.loadNamedRgbSprite("screen_box_bottom", -29553, "volcano", MarkerSliderRenderer.field_f);
                IntrusiveNode.field_b = DelayedGamePacket.loadNamedRgbSprite("score_box", -29553, "volcano", MarkerSliderRenderer.field_f);
                BufferedRandomAccessFile.field_k[0] = DelayedGamePacket.loadNamedRgbSprite("levelbackground", -29553, "volcano", MarkerSliderRenderer.field_f);
              }
              GuestPlayConfirmationForm.field_S = true;
              return true;
            }
            MenuSelectionInput.field_h[0] = DelayedGamePacket.loadNamedRgbSprite("gravestone", -29553, "volcano", MarkerSliderRenderer.field_f);
            ClientNoticeAndMouseSupport.field_d[0] = DelayedGamePacket.loadNamedRgbSprite("certificate_pattern", -29553, "volcano", MarkerSliderRenderer.field_f);
            DiskArchiveRequest.field_E = DelayedGamePacket.loadNamedRgbSprite("certificate_iron", -29553, "volcano", MarkerSliderRenderer.field_f);
            ArchiveRequest.field_y = DelayedGamePacket.loadNamedRgbSprite("certificate_silver", -29553, "volcano", MarkerSliderRenderer.field_f);
            OutgoingGamePacketState.field_a = DelayedGamePacket.loadNamedRgbSprite("certificate_gold", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiPcmStream.field_ab = DelayedGamePacket.loadNamedRgbSprite("certificate_efluvium", -29553, "volcano", MarkerSliderRenderer.field_f);
            FillOilEditorTool.field_c = DelayedGamePacket.loadNamedRgbSprite("certificate_diamond", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][0] = DelayedGamePacket.loadNamedRgbSprite("certificate_topleft", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][1] = DelayedGamePacket.loadNamedRgbSprite("certificate_top", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][2] = DelayedGamePacket.loadNamedRgbSprite("certificate_topright", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][3] = DelayedGamePacket.loadNamedRgbSprite("certificate_left", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][4] = DelayedGamePacket.loadNamedRgbSprite("certificate_centre", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][5] = DelayedGamePacket.loadNamedRgbSprite("certificate_right", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][6] = DelayedGamePacket.loadNamedRgbSprite("certificate_bottomleft", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][7] = DelayedGamePacket.loadNamedRgbSprite("certificate_bottom", -29553, "volcano", MarkerSliderRenderer.field_f);
            MidiNoteMask.field_o[0][8] = DelayedGamePacket.loadNamedRgbSprite("certificate_bottomright", -29553, "volcano", MarkerSliderRenderer.field_f);
            return false;
          }
          return false;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.SA(" + param0 + ')');
        }
    }

    private final void drawMineMinimap(boolean param0) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int stackIn_11_0 = 0;
        int stackIn_37_0 = 0;
        int stackIn_48_0 = 0;
        int stackIn_48_1 = 0;
        int stackIn_99_0 = 0;
        int stackIn_101_0 = 0;
        int stackIn_101_1 = 0;
        int stackIn_112_0 = 0;
        RuntimeException decompiledCaughtException = null;
        MineTile var2 = null;
        RuntimeException var2_ref = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = 0;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var12Lifetime1;
        int var13Lifetime1;
        int var14Lifetime1;
        int var15Lifetime1;
        int var16Lifetime1;
        int var17Lifetime1;
        int var12Lifetime1Lifetime1;
        int var13Lifetime1Lifetime1;
        int var14Lifetime1Lifetime1;
        var25 = field_ab;
        try {
          var3 = 596 - (RadialSelectorWidget.field_L[1].field_x >> 1);
          RadialSelectorWidget.field_L[0].draw(var3, -RadialSelectorWidget.field_L[0].field_A + 76);
          SoftwareRasterizer.setClip(var3, 76, RadialSelectorWidget.field_L[1].field_x + 580, 76 - (-this.field_G + this.field_W));
          var4 = 76 + this.field_G;
          var5 = -ToggleEndGameScreenAction.field_c + (32 * NanoFrameTimer.field_k + PlaceSnowEditorTool.field_d / 10);
          var6 = -ClientException.field_d + (SavedDataWriteRequest.field_t * 32 + IsaacRandom.field_i / 10);
          if ((var3 - 96) < var5 &&
            var6 > -20 &&
            96 + (76 + var4) > var6) {
            stackIn_11_0 = 1;
          } else {
            stackIn_11_0 = 0;
          }
          boolean decompiledFrameCompleted0 = true;
          var7 = stackIn_11_0;
          if (var7 != 0) {
            var8 = 0;
            var9 = MineScoreAndPlayerAssets.field_a[0].field_x >> 1;
            var10 = MineScoreAndPlayerAssets.field_a[0].field_A >> 1;
            var11 = var9 + 48 + var5;
            var12 = var10 + var6 + 48;
            var13 = var10 + (var6 - 48);
            var14 = var9 + (var5 - 48);
            var15 = 0;
            var16 = 0;
            if (var14 < 0) {
              var15 = var14 * -1;
              var14 = 0;
            }
            if (-1 + SoftwareRasterizer.field_g < var11) {
              var16 = 1 - SoftwareRasterizer.field_g + var11;
              var11 = -1 + SoftwareRasterizer.field_g;
            }
            if (0 > var13) {
              var13 = 0;
            }
            if (var13 > -1 + SoftwareRasterizer.field_c) {
              var13 = -1 + SoftwareRasterizer.field_c;
            }
            while (var12 > var13) {
              var8 = var8 + var15;
              stackIn_37_0 = var14;
              if (var25 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              var17 = stackIn_37_0;
              while (var11 > var17) {
                incrementValue$0 = var8;
                var8++;
                this.field_L[incrementValue$0] = SoftwareRasterizer.field_f[var13 * SoftwareRasterizer.field_g + var17];
                var17++;
              }
              var8 = var8 + var16;
              var13++;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_37_0 = this.field_W + 76;
          }
          var8 = stackIn_37_0;
          do {
            if (var8 >= var4) {
              var8 = 0;
              break;
            }
            RadialSelectorWidget.field_L[1].drawOpaque(var3, -this.field_W + var8);
            var8 = var8 + RadialSelectorWidget.field_L[1].field_A;
          } while (var25 == 0);
          var9Lifetime1 = 0;
          if (!param0) {
            return;
          }
          var10Lifetime1 = this.field_W;
          while (true) {
            stackIn_48_0 = ~this.field_G;
            stackIn_48_1 = ~var10Lifetime1;
            if (stackIn_48_0 < stackIn_48_1) {
              var11Lifetime1 = 1;
              stackIn_99_0 = 0;
              if (var25 == 0) {
                var12Lifetime1 = stackIn_99_0;
                while (32 > var12Lifetime1) {
                  stackIn_48_0 = ~var10Lifetime1;
                  stackIn_48_1 = ~MineTile.field_t;
                  if (stackIn_48_0 > stackIn_48_1) {
                    var2 = PlaceSilverOreEditorTool.field_e[var12Lifetime1][var10Lifetime1];
                    if (var2.field_V) {
                      var13Lifetime1 = 8014124;
                      if (!var2.field_a) {
                        var11Lifetime1 = 0;
                      } else {
                        var13Lifetime1 = 13016173;
                      }
                      var14Lifetime1 = MineTile.getLavaLevelAtTileOffset(var12Lifetime1, var10Lifetime1, 1, 1);
                      if (var14Lifetime1 > 0) {
                        if (var14Lifetime1 == 1) {
                          var13Lifetime1 = 7748154;
                        }
                        if (var14Lifetime1 == 2) {
                          var13Lifetime1 = 9779770;
                        }
                        if (var14Lifetime1 == 3) {
                          var13Lifetime1 = 12399154;
                        }
                        if (2 == var14Lifetime1) {
                          var13Lifetime1 = 15553598;
                        }
                        if (var14Lifetime1 == 5) {
                          var13Lifetime1 = 16733246;
                        }
                        if (6 == var14Lifetime1) {
                          var13Lifetime1 = 16728867;
                        }
                        if (var14Lifetime1 == 7) {
                          var13Lifetime1 = 16720401;
                        }
                        if (8 == var14Lifetime1) {
                          var13Lifetime1 = 16718350;
                        }
                        if (var14Lifetime1 >= 9) {
                          var13Lifetime1 = 16714252;
                        }
                      }
                      SoftwareRasterizer.setPixel(2 + (var12Lifetime1 + 580), 76 + var9Lifetime1, var13Lifetime1);
                    }
                  }
                  var12Lifetime1++;
                }
                if (var11Lifetime1 != 0 &&
                  var9Lifetime1 > SavedDataWriteRequest.field_t) {
                  var8++;
                  if (var8 >= 2) {
                    this.field_Z = var10Lifetime1;
                    this.field_G = var10Lifetime1;
                  }
                } else {
                  var8 = 0;
                }
                var9Lifetime1++;
                var10Lifetime1++;
                continue;
              }
            } else {
              var9Lifetime1 = 743564;
              var10Lifetime1 = 6373481;
              var11Lifetime1 = 0;
              stackIn_99_0 = this.field_W;
            }
            var12Lifetime1Lifetime1 = stackIn_99_0;
            while (true) {
              stackIn_101_0 = var12Lifetime1Lifetime1;
              stackIn_101_1 = 24;
              if (stackIn_101_0 < stackIn_101_1) {
                var13Lifetime1Lifetime1 = var9Lifetime1 + var12Lifetime1Lifetime1 * var10Lifetime1 / 16;
                stackIn_112_0 = 0;
                if (var25 == 0) {
                  var14Lifetime1Lifetime1 = stackIn_112_0;
                  while (32 > var14Lifetime1Lifetime1) {
                    stackIn_101_0 = Math.abs(-16 + var14Lifetime1Lifetime1) >> 1;
                    stackIn_101_1 = var12Lifetime1Lifetime1;
                    if (stackIn_101_0 >= stackIn_101_1) {
                      SoftwareRasterizer.setPixel(580 + (var14Lifetime1Lifetime1 + 2), 76 + var11Lifetime1, var13Lifetime1Lifetime1);
                    }
                    var14Lifetime1Lifetime1++;
                  }
                  var12Lifetime1Lifetime1++;
                  var11Lifetime1++;
                  continue;
                }
              } else {
                SoftwareRasterizer.fillCircle(580 + (NanoFrameTimer.field_k + 2), -this.field_W + (SavedDataWriteRequest.field_t + 76), 2, 16777215);
                SoftwareRasterizer.drawCircleOutline(NanoFrameTimer.field_k + 580 + 2, 76 - this.field_W + SavedDataWriteRequest.field_t, 3, 0);
                SoftwareRasterizer.resetClip();
                RadialSelectorWidget.field_L[2].draw(var3, Math.max(this.field_G - this.field_W, 0) + 76);
                stackIn_112_0 = var7;
              }
              if (stackIn_112_0 != 0) {
                var11Lifetime1 = 0;
                var12Lifetime1Lifetime1 = MineScoreAndPlayerAssets.field_a[0].field_x >> 1;
                var13Lifetime1Lifetime1 = MineScoreAndPlayerAssets.field_a[0].field_A >> 1;
                var14Lifetime1Lifetime1 = 48 + var5 + var12Lifetime1Lifetime1;
                var15Lifetime1 = 48 + var6 + var13Lifetime1Lifetime1;
                var16Lifetime1 = var13Lifetime1Lifetime1 + var6 - 48;
                var17Lifetime1 = var12Lifetime1Lifetime1 - 48 + var5;
                var18 = 0;
                var19 = 0;
                if (var17Lifetime1 < 0) {
                  var18 = var17Lifetime1 * -1;
                  var17Lifetime1 = 0;
                }
                if (var16Lifetime1 < 0) {
                  var16Lifetime1 = 0;
                }
                if (var14Lifetime1Lifetime1 > (-1 + SoftwareRasterizer.field_g)) {
                  var19 = var14Lifetime1Lifetime1 + 1 - SoftwareRasterizer.field_g;
                  var14Lifetime1Lifetime1 = SoftwareRasterizer.field_g - 1;
                }
                if (var16Lifetime1 > (-1 + SoftwareRasterizer.field_c)) {
                  var16Lifetime1 = -1 + SoftwareRasterizer.field_c;
                }
                while (true) {
                  if (var16Lifetime1 >= var15Lifetime1) {
                    return;
                  }
                  var11Lifetime1 = var11Lifetime1 + var18;
                  if (var25 != 0) {
                    return;
                  }
                  var20 = var17Lifetime1;
                  while (var20 < var14Lifetime1Lifetime1) {
                    var21 = ProgressDialog.field_gb[var11Lifetime1];
                    var22 = -var21 + 256;
                    var23 = SoftwareRasterizer.field_f[var20 + var16Lifetime1 * SoftwareRasterizer.field_g];
                    incrementValue$1 = var11Lifetime1;
                    var11Lifetime1++;
                    var24 = this.field_L[incrementValue$1];
                    SoftwareRasterizer.field_f[var16Lifetime1 * SoftwareRasterizer.field_g + var20] = MineResultsProcessor.bitwiseAnd(-16711936, var22 * MineResultsProcessor.bitwiseAnd(var23, 16711935) + var21 * MineResultsProcessor.bitwiseAnd(var24, 16711935)) + MineResultsProcessor.bitwiseAnd(16711680, var22 * MineResultsProcessor.bitwiseAnd(var23, 65280) + MineResultsProcessor.bitwiseAnd(65280, var24) * var21) >> 8;
                    var20++;
                  }
                  var11Lifetime1 = var11Lifetime1 + var19;
                  var16Lifetime1++;
                }
              }
              return;
            }
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2_ref), "MinerDisturbance.WA(" + param0 + ')');
        }
    }

    private final void finishLoadingMineGame(boolean param0, byte param1) {
        RuntimeException decompiledCaughtException = null;
        PacketBuffer var3 = null;
        String var3_ref = null;
        RuntimeException var3_ref2 = null;
        PacketBuffer var4 = null;
        int var5 = 0;
        var5 = field_ab;
        try {
          if (param0) {
            ProgressRecordSubmission.processAccountDialogInput(AchievementQuery.field_n, (byte) -109);
          }
          if (NameSuggestionsPanel.field_Q.ensureIndexLoaded((byte) 127) &&
            NameSuggestionsPanel.field_Q.tryLoadAllGroups(-1)) {
            if (DisplaySupport.field_g.ensureIndexLoaded((byte) 104) &&
              DisplaySupport.field_g.tryLoadAllGroups(-1)) {
              if (MineAudioAndAssetSupport.field_e.ensureIndexLoaded((byte) 88) &&
                MineAudioAndAssetSupport.field_e.tryLoadAllGroups(-1)) {
                if (MineProgressSupport.field_c.ensureIndexLoaded((byte) 108) &&
                  MineProgressSupport.field_c.tryLoadAllGroups(-1)) {
                  if (MarkerSliderRenderer.field_f.ensureIndexLoaded((byte) 84) &&
                    MarkerSliderRenderer.field_f.tryLoadGroupByName(false, "")) {
                    if (MarkerSliderRenderer.field_f.ensureIndexLoaded((byte) 96) &&
                      MarkerSliderRenderer.field_f.tryLoadGroupByName(false, "shop")) {
                      if (0 >= PlaceMythEditorTool.field_a && (!MarkerSliderRenderer.field_f.ensureIndexLoaded((byte) 86) ||
                        !MarkerSliderRenderer.field_f.tryLoadGroupByName(false, "membersexpansion"))) {
                        LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(ShowMinerAndLightAction.field_c, MarkerSliderRenderer.field_f, HuffmanDecoder.field_d, -7157, "membersexpansion"), 29.0f);
                        return;
                      }
                      if (MarkerSlider.field_L.ensureIndexLoaded((byte) 108) &&
                        MarkerSlider.field_L.tryLoadAllGroups(-1)) {
                        if (NetworkGameClient.field_q.ensureIndexLoaded((byte) 86) &&
                          NetworkGameClient.field_q.tryLoadGroupByName(false, "basic")) {
                          if (ChatHistoryEntry.field_c.ensureIndexLoaded((byte) 107) &&
                            ChatHistoryEntry.field_c.tryLoadAllGroups(-1)) {
                            LoadingStatusDisplay.setStartupProgress(true, ClearRockEditorTool.field_b, 50.0f);
                            if (!param0) {
                              return;
                            }
                            FillOilEditorTool.prepareGameDialogsForSessionTransition(-128);
                            this.renderClientFrame(false);
                            LabeledWidgetContainer.loadMineSoundEffects(NameSuggestionsPanel.field_Q, 27);
                            ResizableModalDialog.resetFrameTimingHistory(4462);
                            LoadingStatusDisplay.setStartupProgress(true, AccountRegistrationPanel.field_S, 60.0f);
                            this.renderClientFrame(false);
                            RegistrationAgreementPane.loadMineMusicTracks(NameSuggestionsPanel.field_Q, DisplaySupport.field_g, MineAudioAndAssetSupport.field_e, true, MineProgressSupport.field_c);
                            MineProgressSupport.field_c = null;
                            DisplaySupport.field_g = null;
                            MineAudioAndAssetSupport.field_e = null;
                            NameSuggestionsPanel.field_Q = null;
                            ResizableModalDialog.resetFrameTimingHistory(4462);
                            LoadingStatusDisplay.setStartupProgress(true, DialWidgetRenderer.field_e, 75.0f);
                            this.renderClientFrame(false);
                            this.loadCommonMineAssets(-33);
                            NetworkGameClient.field_q = null;
                            MarkerSlider.field_L = null;
                            if (param1 > -77) {
                              this.drawMineHud((byte) -103);
                            }
                            LoadingStatusDisplay.setStartupProgress(true, RadialSelectorWidget.field_T, 95.0f);
                            this.renderClientFrame(false);
                            var3 = new PacketBuffer(ChatHistoryEntry.field_c.getFileByName("volcano.csv", 0, ""));
                            var4 = new PacketBuffer(ChatHistoryEntry.field_c.getFileByName("supervolcano.csv", 0, ""));
                            MineMenuPage.loadMineDepthProfiles(var4, (byte) 0, var3);
                            this.resetMineRun((byte) 65);
                            BoundedRandomAccessFile.setTickRate(-122, 50);
                            ValidatedTextField.field_V = false;
                            ResourceArchive.playMusicTrack(-6358, TitleMusicAndTextSupport.field_a);
                            StripedProgressWidget.configureNoticeFontsAndCenter(PrintMineValueAction.field_a, MineAchievementMenu.field_d, 97, 300);
                            MeshMaterial.configureAccountDialogFrame(new NineSliceFrame(IndexedSpriteState.field_d), 30, 30, 88);
                            ProxySocketConnector.setDialogThemeColors(113, 4473924, 15885602, 16502531);
                            GrowableIntArray.configureNoticeFrameStyle(6, new NineSliceFrame(MusicPatch.field_p), -1, 6, new NineSliceFrame(MusicPatch.field_p), 6);
                            ResourceArchive.field_e.setAsRasterTarget((byte) -45);
                            GuestPlayConfirmationForm.initializeLocalizedMenuTextAndHintTables(21);
                            MenuSelectionInput.field_n = true;
                            ResizableModalDialog.resetFrameTimingHistory(4462);
                            MineMenuInitialization.initializeMainMenu(this, 45977);
                            if (PlaceMythEditorTool.field_a <= 0) {
                              FillOilEditorTool.createMembershipExpansionPanel(3, FillGasEditorTool.field_c);
                              if (var5 != 0) {
                                MineAchievementMenu.initializeMineMenuPages(320);
                              }
                            } else {
                              MineAchievementMenu.initializeMineMenuPages(320);
                            }
                            this.initializeMineEditorTools((byte) 101);
                            MembershipExpansionPanel.initializeLocalHintHistory((byte) 48);
                            if (!IncomingGamePacketState.isGuestSession(false)) {
                              OutgoingGamePacketState.field_b[1] = GradientBorderTextRenderer.getOrRequestHighscoreRows(3, 1, 7, -65, 10);
                              OutgoingGamePacketState.field_b[0] = GradientBorderTextRenderer.getOrRequestHighscoreRows(3, 1, 6, -12, 10);
                              ArchiveLoadProgress.field_f = DelimitedTextRecord.requestSavedData(0, 6);
                              FullscreenNoticeType.field_d = GradientBorderTextRenderer.requestAchievementFlags(4, 1);
                            }
                            return;
                          }
                          LoadingStatusDisplay.setStartupProgress(true, ValidationStatusIcon.formatArchiveLoadingProgress(NameSuggestionsPanel.field_P, NamedRgbSpriteLoader.field_a, false, ChatHistoryEntry.field_c), 40.0f);
                          return;
                        }
                        LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(ShowMinerAndLightAction.field_c, NetworkGameClient.field_q, HuffmanDecoder.field_d, -7157, "basic"), 35.0f);
                        return;
                      }
                      LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(AccountDialogHostState.field_a, MarkerSlider.field_L, GameCanvas.field_a, -7157, ""), 30.0f);
                      return;
                    }
                    LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(ShowMinerAndLightAction.field_c, MarkerSliderRenderer.field_f, HuffmanDecoder.field_d, -7157, "shop"), 26.0f);
                    return;
                  }
                  LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(ShowMinerAndLightAction.field_c, MarkerSliderRenderer.field_f, HuffmanDecoder.field_d, -7157, ""), 20.0f);
                  return;
                }
                LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(MineSplashSound.field_c, MineProgressSupport.field_c, ValidationStatusWidget.field_X, -7157, ""), 16.0f);
                return;
              }
              if (MineAudioAndAssetSupport.field_e.ensureIndexLoaded((byte) 112)) {
                var3_ref = MineSplashSound.field_c;
                if (var5 != 0) {
                  var3_ref = ValidationStatusWidget.field_X;
                }
              } else {
                var3_ref = ValidationStatusWidget.field_X;
              }
              LoadingStatusDisplay.setStartupProgress(true, var3_ref, 8.0f);
              return;
            }
            LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(MineSplashSound.field_c, DisplaySupport.field_g, ValidationStatusWidget.field_X, -7157, ""), 4.0f);
            return;
          }
          LoadingStatusDisplay.setStartupProgress(true, LoadingTextAndAccountLabels.formatArchiveGroupLoadingProgress(MeshMaterial.field_f, NameSuggestionsPanel.field_Q, ModalDialogHost.field_M, -7157, ""), 0.0f);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var3_ref2), "MinerDisturbance.TA(" + param0 + ',' + param1 + ')');
        }
    }

    final void resetMineRun(byte param0) {
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var2_intLifetime1;
        var4 = field_ab;
        try {
          boolean decompiledFrameRemainder0 = true;
          this.recordLongestExplosionFreeStreak(0, (byte) 116);
          this.setTicksSinceExplosion((byte) -70, 0);
          HighscoreAndContactSupport.field_d.clearDebrisParticles(-29727);
          if (!ValidatedTextField.field_V) {
            var2_int = 0;
            while (true) {
              if (var2_int < 21) {
                MineEquipmentState.field_b[var2_int] = false;
                var2_int++;
                if (var4 == 0) {
                  continue;
                }
              } else {
                MineEquipmentState.field_b[7] = true;
                MineEquipmentState.field_b[0] = true;
                MineEquipmentState.field_b[6] = true;
              }
              break;
            }
            decompiledFrameRemainder0 = (var4 != 0);
          }
          if (decompiledFrameRemainder0) {
            AchievementPopupEntry.field_n = AchievementPopupEntry.field_n + 1;
            MineScoreAndPlayerAssets.field_c = 0;
            PlaceBouldersEditorTool.field_b = 2985;
            MidiPcmStream.field_X = 312;
            PlaceIceEditorTool.field_b = 3213;
            NineSliceFrame.field_b = 2439;
            GuestPlayConfirmationForm.field_M = 4533;
            ContactListEntry.field_sb = 1633100126;
            GrowableIntArray.field_b = 32424;
            FillOilEditorTool.field_g = 1235;
          }
          ProxySocketConnector.field_k = 1500;
          var2_intLifetime1 = -102 / ((param0 + 1) / 60);
          ProgressMessageDialog.field_sb = 6000;
          this.field_R = 300;
          AchievementPopupEntry.field_o = DialogFadeOutState.field_f;
          this.field_S = 0;
          this.field_U = 0;
          this.field_E = 0;
          this.field_I = 0;
          WhirlpoolHasher.field_f = false;
          if (AchievementPopupEntry.field_o == 1) {
            ProgressMessageDialog.field_sb = ProgressMessageDialog.field_sb + ProgressMessageDialog.field_sb / 2;
          }
          SingleChildWidgetContainer.field_H = 0;
          ArchiveNetworkClient.field_h = -1;
          LoginPanel.field_I = 0;
          IntrusiveNode.field_a = 0;
          ClientStartupSupport.field_e = 0;
          BufferedRandomAccessFile.field_h = 0;
          LoginCredentials.field_c = false;
          field_J = -1;
          DiskCacheWorker.field_g[2] = 0;
          MidiNoteMask.field_p = 0;
          WidgetTheme.field_q = 0;
          PlaceIronOreEditorTool.field_d = 0;
          DiskCacheWorker.field_g[5] = 0;
          ClientStartupSupport.field_b = 0;
          DiskCacheWorker.field_g[3] = 0;
          DiskCacheWorker.field_g[1] = 0;
          DiskCacheWorker.field_g[4] = 0;
          TextHotspotBounds.field_r = 0;
          DiskCacheWorker.field_g[0] = 0;
          var3 = 0;
          do {
            if (var3 >= 1000) {
              HintAndKeyboardSupport.field_b = true;
              PlaceSilverOreEditorTool.field_e = MineTile.generateInitialMineGrid();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              MineTile.tickMineTerrain();
              GuestPlayConfirmationForm.field_K = 100;
              MineEditorShortcut.field_s = 0;
              SavedDataWriteRequest.field_t = 4;
              NanoFrameTimer.field_g = 0;
              NanoFrameTimer.field_k = 16;
              IncomingGamePacketState.field_d = 0;
              this.field_Y = false;
              IsaacRandom.field_i = 0;
              PlaceSnowEditorTool.field_d = 0;
              PlaceGoldOreEditorTool.field_c = 0;
              Bzip2State.field_C = 0;
              PlaceRockEditorTool.field_f = 0;
              break;
            }
            SocketArchiveNetworkClient.field_p[var3] = null;
            var3++;
          } while (var4 == 0);
          if (BeveledFrameFactory.field_b) {
            ToggleEndGameScreenAction.field_c = 0;
            ClientException.field_d = 0;
          }
          AccountRequestState.field_k = -1;
          ProgressMessageDialog.field_wb = 0;
          this.field_K = false;
          EncodedNameLoginCredentials.field_k = 0;
          MidiPcmStream.field_K = 1;
          LoadingStatusDisplay.field_c = -1;
          MineGridAndClientState.field_b = PlaceSilverOreEditorTool.field_e;
          this.field_eb = false;
          DequeWidgetContainer.field_E = 1000;
          ViewportSizingController.field_h = 15;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.JA(" + param0 + ')');
        }
    }

    final void updateClient(byte param0) {
        boolean stackIn_5_1 = false;
        boolean stackIn_142_0 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        var4 = field_ab;
        try {
          NodeHashTableIterator.serviceAudioOutputs(-6129);
          var2_int = 111 % ((param0 - 7) / 42);
          stackIn_5_1 = (MineMenuInitialization.field_d != null);
          this.serviceFramework(stackIn_5_1, 18808);
          if (MouseWheelInput.field_a) {
            this.openGameResourceArchives((byte) 22);
            MouseWheelInput.field_a = false;
          }
          if (MineMenuInitialization.field_d != null &&
            MineMenuInitialization.field_d.field_b) {
            MusicPatchEnvelope.leaveFullscreenAndRestoreCanvasFocus((byte) -122);
            ClientTextAndRasterSupport.showNoticeIfVisible(4);
          }
          if (!PlaceBouldersEditorTool.shouldDrawStartupFrame((byte) -61)) {
            boolean decompiledFrameRemainder1 = true;
            if (!MenuSelectionInput.field_n) {
              this.finishLoadingMineGame(true, (byte) -120);
              decompiledFrameRemainder1 = (var4 != 0);
            }
            if (decompiledFrameRemainder1) {
              if (!DialogFadeOutState.field_i &&
                this.loadVolcanoAssets(127) &&
                this.loadSupervolcanoAssets((byte) 80) &&
                SpriteAndAccountValidationState.field_f) {
                MarkerSliderRenderer.field_f = null;
                DialogFadeOutState.field_i = true;
              }
              MineResultsProcessor.processMineResultsAndAchievements((byte) -98);
              PacketBuffer.pollSavedMineHintHistory(6);
              if (!ConfirmedEmailAvailabilityValidator.shouldShowAccountDialog(false) &&
                !AccountNameAvailabilityValidator.isWaitingForSavedProgress(-9202)) {
                if (!LoadingTextAndAccountLabels.deferReconnectAndCheckLoadingStage(27443) ||
                  EmailLoginCredentials.isClientNoticeVisible(75)) {
                  boolean decompiledFrameRemainder0 = true;
                  if (MineAudioAndAssetSupport.field_c &&
                    MusicPatch.canLeaveCurrentMineMenuPage(true)) {
                    if (MineHintPopup.field_v != 4 ||
                      !EmailLoginCredentials.isClientNoticeVisible(63)) {
                      AccountServiceResult.beginGuestUpgradeLogin(true);
                      if (var4 != 0) {
                        FullscreenNoticeType.beginGuestUpgradeWithExistingAccount(-14475);
                      }
                    } else {
                      FullscreenNoticeType.beginGuestUpgradeWithExistingAccount(-14475);
                    }
                    PlaceSilverOreEditorTool.field_f = true;
                    MineAudioAndAssetSupport.field_c = false;
                    decompiledFrameRemainder0 = (var4 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    if (!PlaceSilverOreEditorTool.field_f) {
                      if (!EmailLoginCredentials.isClientNoticeVisible(96)) {
                        StatefulWidgetRenderer.field_u = StatefulWidgetRenderer.field_u - 1;
                        decompiledFrameRemainder0 = !(0 <= StatefulWidgetRenderer.field_u);
                        if (decompiledFrameRemainder0) {
                          StatefulWidgetRenderer.field_u = 0;
                          decompiledFrameRemainder0 = (var4 != 0);
                        }
                      }
                      if (decompiledFrameRemainder0) {
                        StatefulWidgetRenderer.field_u = StatefulWidgetRenderer.field_u + 1;
                        if (StatefulWidgetRenderer.field_u > 50) {
                          StatefulWidgetRenderer.field_u = 50;
                        }
                        var3 = ClientNoticeAndMouseSupport.handleClientNoticeInput(-123);
                        switch (var3) {
                          case 4:
                            MineHintPopup.field_v = 4;
                            EmailAvailabilityQuery.field_b = 4;
                            MineAudioAndAssetSupport.field_c = true;
                            if (var4 == 0) {
                              break;
                            }
                          default:
                            this.updateMineGame((byte) 7);
                            if (var4 == 0) {
                              break;
                            }
                          case 3:
                            LoginPanel.requestFullscreenFromMenu(-94);
                            if (var4 == 0) {
                              break;
                            }
                          case 2:
                            MusicPatchEnvelope.leaveFullscreenAndRestoreCanvasFocus((byte) -128);
                            break;
                        }
                        if (!EmailLoginCredentials.isClientNoticeVisible(83)) {
                          WeightedLruCache.initializeCurrentMenuSelection((byte) -124);
                        }
                        decompiledFrameRemainder0 = (var4 != 0);
                      }
                    }
                    if (decompiledFrameRemainder0) {
                      var3 = 0;
                      scanLoop1: while (true) {
                        if (var3 < 2) {
                          OutgoingGamePacketState.field_b[var3] = null;
                          var3++;
                          if (var4 == 0) {
                            continue;
                          }
                        } else {
                          if (IncomingGamePacketState.isGuestSession(false)) {
                            SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -105, EmailAvailabilityQuery.field_b);
                            if (var4 == 0) {
                              break scanLoop1;
                            }
                          }
                        }
                        if (EmailLoginCredentials.isClientNoticeVisible(119)) {
                          LoginPanel.requestFullscreenFromMenu(-85);
                        }
                        if (MineHintPopup.field_v == 5 &&
                          MineProgressSupport.hasNewAchievementFlags(-20144)) {
                          SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -121, 2);
                          MembershipExpansionPanel.initializeExpansionMenuSelection(AchievementPopupEntry.field_o, (byte) -111);
                          if (var4 != 0) {
                            SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -116, MineHintPopup.field_v);
                          }
                        } else {
                          SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -116, MineHintPopup.field_v);
                        }
                        if (MineScoreAndPlayerAssets.field_c > 0) {
                          this.submitMineHighscore(3, MineScoreAndPlayerAssets.field_c);
                        }
                        if (PlaceMythEditorTool.field_a > 0) {
                          MineAchievementMenu.initializeMineMenuPages(320);
                        }
                        this.initializeMineEditorTools((byte) 121);
                        break;
                      }
                      PlaceSilverOreEditorTool.field_f = false;
                    }
                  }
                  this.updateMineGame((byte) 7);
                  decompiledFrameRemainder1 = (var4 != 0);
                }
                if (decompiledFrameRemainder1) {
                  stackIn_142_0 = (MineMenuInitialization.field_d != null);
                  var3 = MusicPatchPcmStream.pollAccountMenuActions(stackIn_142_0, -61, (NetworkGameClient) (this));
                  boolean decompiledSharedTail0 = (var3 != 2364824);
                  if (!decompiledSharedTail0) {
                    ClearRockEditorTool.clearStaticReferences(8952);
                    decompiledSharedTail0 = (var4 != 0);
                  }
                  if ((decompiledSharedTail0) && (1 == var3 ||
                    var3 == 2)) {
                    if (MineMenuInitialization.field_d != null) {
                      MineMenuInitialization.field_d.disposeFullscreenFrame(false, ClientPlatformState.field_a);
                      MineMenuInitialization.field_d = null;
                    }
                    if (2 == var3) {
                      SocketArchiveNetworkClient.openQuitPage(13, RichTextLayout.getActiveApplet(-101));
                    }
                  }
                }
              }
            }
            while (true) {
              if (GamePacketInput.pollIncomingGamePacket(MineAudioAndAssetSupport.field_g, 0)) {
                this.dispatchCommonPacket(22);
                if (var4 == 0) {
                  continue;
                }
              } else {
                ArchiveSourceManager.flushOutgoingPackets((byte) -69, 0);
              }
              break;
            }
            if (!AwtRasterBuffer.canAttemptAutomaticReconnect(105)) {
              return;
            }
            var3 = this.reconnectAndResendRequests((byte) -119);
            if (var3 == 2) {
              ClientStartupSupport.enterInteractiveLoginStage((byte) -106);
            }
            if (var4 == 0) {
              return;
            }
          }
          this.updateLoginFlow(10);
          if (ClientMetricsRequest.isMainUiReady(-11) &&
            !MenuSelectionInput.field_n) {
            this.finishLoadingMineGame(false, (byte) -101);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.HA(" + param0 + ')');
        }
    }

    private final void handleMineKeyboardShortcuts(byte param0) {
        int stackIn_54_0 = 0;
        int stackIn_54_1 = 0;
        boolean stackIn_61_1 = false;
        boolean stackIn_94_0 = false;
        boolean stackIn_205_0 = false;
        boolean stackIn_213_0 = false;
        boolean stackIn_221_0 = false;
        boolean stackIn_229_0 = false;
        boolean stackIn_240_0 = false;
        int stackIn_402_0 = 0;
        boolean stackIn_488_1 = false;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var6Lifetime1;
        int var6Lifetime1Lifetime1;
        int var6Lifetime1Lifetime2;
        int var6Lifetime1Lifetime3;
        int var6Lifetime1Lifetime4;
        int var6Lifetime1Lifetime5;
        var10 = field_ab;
        try {
          var2_int = -1;
          if (param0 > -106) {
            return;
          }
          var3 = 4;
          var4 = 6;
          var5 = 0;
          var6 = 0;
          scanLoop1: while (true) {
            if (21 > var6) {
              stackIn_54_0 = 0;
              stackIn_54_1 = var6;
              if (var10 == 0) {
                if ((stackIn_54_0 != stackIn_54_1 ||
                  !MineEquipmentState.field_b[1]) && (2 != var6 ||
                  !MineEquipmentState.field_b[19]) && MineEquipmentState.field_b[var6]) {
                  if (InteractiveWidget.isPointInsideRectangle(110, var4, 34, var3, RasterTargetSnapshot.field_w, 33, NodeHashTableIterator.field_e)) {
                    var2_int = var6;
                  }
                  var5++;
                  if (var5 > 8) {
                    var3 = 4;
                    var5 = 0;
                    var4 += 33;
                  } else {
                    var3 += 33;
                  }
                }
                var6++;
                continue;
              }
            } else {
              if (!MineEquipmentState.field_b[14]) {
                break scanLoop1;
              }
              if (ContentTransitionDialog.field_ab == 0) {
                if (InteractiveWidget.isPointInsideRectangle(19, 65, 10, 572, RasterTargetSnapshot.field_w, 48, NodeHashTableIterator.field_e)) {
                  var2_int = -2;
                  if (var10 == 0) {
                    break scanLoop1;
                  }
                }
                if (!InteractiveWidget.isPointInsideRectangle(119, 75, this.field_G - this.field_W, 576, RasterTargetSnapshot.field_w, 44, NodeHashTableIterator.field_e)) {
                  break scanLoop1;
                }
                var2_int = -3;
                if (var10 == 0) {
                  break scanLoop1;
                }
              }
              stackIn_54_0 = 119;
              stackIn_54_1 = 65;
            }
            if (InteractiveWidget.isPointInsideRectangle(stackIn_54_0, stackIn_54_1, 10, 572, TintedButtonRenderer.field_w, 48, GameAppletShell.field_e)) {
              stackIn_61_1 = !(this.field_eb);
              this.field_eb = stackIn_61_1;
            }
            break;
          }
          boolean decompiledFrameRemainder0 = true;
          DisplayNameSelectionPanel.updateMineHotspotTooltip(var2_int, 98);
          MineHintAndSpriteState.field_c = GuestPlayConfirmationForm.field_O[83];
          if (!ValidatedTextField.field_V &&
            ProgressRecordSubmission.isOutsideMineRun(-31391)) {
            if (this.field_C != RasterTargetSnapshot.field_w ||
              ~this.field_bb != ~NodeHashTableIterator.field_e) {
              this.field_O = false;
            }
            boolean decompiledFrameRemainder1 = true;
            this.field_C = RasterTargetSnapshot.field_w;
            this.field_bb = NodeHashTableIterator.field_e;
            if ((this.field_O ||
              !(RasterTargetSnapshot.field_w > 398) ||
              !(RasterTargetSnapshot.field_w < 623) ||
              !(NodeHashTableIterator.field_e > 429) ||
              !(NodeHashTableIterator.field_e < 449)) && !this.field_O) {
              stackIn_94_0 = false;
              decompiledFrameRemainder1 = false;
            }
            else {
              stackIn_94_0 = true;
            }
            HalfBlendTriangleRasterizer.field_a = stackIn_94_0;
            if (ContentTransitionDialog.field_ab != 0) {
              this.field_O = false;
              this.submitScoreAndResetMine(-46);
              ResourceArchive.playMusicTrack(-6358, TitleMusicAndTextSupport.field_a);
              DialogMessagePane.returnToMineMenu((byte) 81);
              if (!IncomingGamePacketState.isGuestSession(false)) {
                if (MineProgressSupport.hasNewAchievementFlags(-20144)) {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -126, 5);
                  decompiledFrameRemainder0 = (var10 != 0);
                }
                if (decompiledFrameRemainder0) {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -121, 2);
                  MembershipExpansionPanel.initializeExpansionMenuSelection(AchievementPopupEntry.field_o, (byte) -104);
                  if (var10 != 0) {
                    if (AccountTextSupport.field_b <= 0) {
                      SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -116, 4);
                      SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -105, 6);
                    } else {
                      SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -105, 6);
                    }
                  }
                }
              } else {
                if (AccountTextSupport.field_b <= 0) {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -116, 4);
                  if (var10 != 0) {
                    SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -105, 6);
                  }
                } else {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(true, -105, 6);
                }
              }
            }
          }
          while (PrintMineValueAction.pollKeyboardEvent((byte) 84)) {
            var6Lifetime1 = (DelimitedTextField.field_t + (ProgressMessageDialog.field_sb + (GameAppletShell.field_e + RasterTargetSnapshot.field_w))) % 8;
            if (var10 != 0) {
              return;
            }
            if (0 == var6Lifetime1) {
              NineSliceFrame.field_b = NineSliceFrame.field_b - 1;
              MidiPcmStream.field_X = MidiPcmStream.field_X + GuestPlayConfirmationForm.field_M;
            } else if (var6Lifetime1 != 1) {
              if (var6Lifetime1 == 2) {
                MidiPcmStream.field_X = MidiPcmStream.field_X - GuestPlayConfirmationForm.field_M;
                NineSliceFrame.field_b = NineSliceFrame.field_b + 1;
              } else if (3 == var6Lifetime1) {
                GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M + 1;
                MidiPcmStream.field_X = MidiPcmStream.field_X - NineSliceFrame.field_b;
              } else if (4 == var6Lifetime1) {
                NineSliceFrame.field_b = NineSliceFrame.field_b + 1;
                FillOilEditorTool.field_g = FillOilEditorTool.field_g + GuestPlayConfirmationForm.field_M;
              } else if (var6Lifetime1 == 5) {
                GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M + 1;
                FillOilEditorTool.field_g = FillOilEditorTool.field_g + NineSliceFrame.field_b;
              } else if (var6Lifetime1 != 6) {
                if (var6Lifetime1 == 7) {
                  FillOilEditorTool.field_g = FillOilEditorTool.field_g - NineSliceFrame.field_b;
                  GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M - 1;
                }
              } else {
                FillOilEditorTool.field_g = FillOilEditorTool.field_g - GuestPlayConfirmationForm.field_M;
                NineSliceFrame.field_b = NineSliceFrame.field_b - 1;
              }
            } else {
              GuestPlayConfirmationForm.field_M = GuestPlayConfirmationForm.field_M - 1;
              MidiPcmStream.field_X = MidiPcmStream.field_X + NineSliceFrame.field_b;
            }
            var6Lifetime1Lifetime1 = (RasterTargetSnapshot.field_w + GameAppletShell.field_e + (ProgressMessageDialog.field_sb + DelimitedTextField.field_t)) % 4;
            if (var6Lifetime1Lifetime1 == 0) {
              PlaceBouldersEditorTool.field_b = PlaceBouldersEditorTool.field_b + 1;
              PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b + GrowableIntArray.field_b;
            } else if (var6Lifetime1Lifetime1 == 1) {
              PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b - GrowableIntArray.field_b;
              PlaceBouldersEditorTool.field_b = PlaceBouldersEditorTool.field_b - 1;
            } else if (var6Lifetime1Lifetime1 != 2) {
              if (var6Lifetime1Lifetime1 == 3) {
                GrowableIntArray.field_b = GrowableIntArray.field_b - 1;
                PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b - PlaceBouldersEditorTool.field_b;
              }
            } else {
              GrowableIntArray.field_b = GrowableIntArray.field_b + 1;
              PlaceIceEditorTool.field_b = PlaceIceEditorTool.field_b + PlaceBouldersEditorTool.field_b;
            }
            if (AgeValidator.field_j >= 2 &&
              NetworkArchiveRequest.handleMineEditorShortcut((byte) 75) &&
              var10 == 0) {
              continue;
            }
            boolean decompiledFrameRemainder3 = true;
            if (AgeValidator.field_j >= 2 &&
              MeshMaterial.field_c > 0) {
              ConfirmedEmailAvailabilityValidator.field_i = ConfirmedEmailAvailabilityValidator.field_i.substring(1) + MeshMaterial.field_c;
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("megaslg")) {
                stackIn_205_0 = !(BoundedRandomAccessFile.field_d);
                BoundedRandomAccessFile.field_d = stackIn_205_0;
                WhirlpoolHasher.field_f = true;
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("watrbmb")) {
                stackIn_213_0 = !(InteractiveLoginLauncher.field_b);
                InteractiveLoginLauncher.field_b = stackIn_213_0;
                WhirlpoolHasher.field_f = true;
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("fartbmb")) {
                stackIn_221_0 = !(PlaceRockEditorTool.field_b);
                PlaceRockEditorTool.field_b = stackIn_221_0;
                WhirlpoolHasher.field_f = true;
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("oilybmb")) {
                stackIn_229_0 = !(RasterTargetSnapshot.field_p);
                RasterTargetSnapshot.field_p = stackIn_229_0;
                WhirlpoolHasher.field_f = true;
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("lavafld")) {
                WhirlpoolHasher.field_f = true;
                MineTile.field_u = MineTile.field_N[AchievementPopupEntry.field_o];
                MineTile.generateNextMineSection();
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("prtyhrd")) {
                stackIn_240_0 = !(RegistrationAgreementPane.field_M);
                RegistrationAgreementPane.field_M = stackIn_240_0;
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("hamyths")) {
                WhirlpoolHasher.field_f = true;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 123)] = new MineEntity(16, 4, 9);
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("owalrus")) {
                WhirlpoolHasher.field_f = true;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 92)] = new MineEntity(16, 4, 19);
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("bigloot")) {
                WhirlpoolHasher.field_f = true;
                SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 66)] = new MineEntity(16, 4, 12);
              }
              if (ConfirmedEmailAvailabilityValidator.field_i.equalsIgnoreCase("imgreat")) {
                WhirlpoolHasher.field_f = true;
                var6Lifetime1Lifetime2 = MineScoreAndPlayerAssets.field_c;
                if (0 == MineScoreAndPlayerAssets.field_c) {
                  MineScoreAndPlayerAssets.field_c = MineScoreAndPlayerAssets.field_c + 999;
                } else if (MineScoreAndPlayerAssets.field_c < 1000) {
                  MineScoreAndPlayerAssets.field_c = 4999;
                } else if (MineScoreAndPlayerAssets.field_c >= 5000) {
                  if (MineScoreAndPlayerAssets.field_c >= 25000) {
                    if (MineScoreAndPlayerAssets.field_c < 50000) {
                      MineScoreAndPlayerAssets.field_c = 99999;
                    } else if (MineScoreAndPlayerAssets.field_c >= 100000) {
                      if (MineScoreAndPlayerAssets.field_c < 200000) {
                        MineScoreAndPlayerAssets.field_c = 499999;
                      } else if (MineScoreAndPlayerAssets.field_c >= 500000) {
                        if (!(MineScoreAndPlayerAssets.field_c >= 1000000)) {
                          MineScoreAndPlayerAssets.field_c = 6000000;
                        }
                      } else {
                        MineScoreAndPlayerAssets.field_c = 999999;
                      }
                    } else {
                      MineScoreAndPlayerAssets.field_c = 199999;
                    }
                  } else {
                    MineScoreAndPlayerAssets.field_c = 49999;
                  }
                } else {
                  MineScoreAndPlayerAssets.field_c = 24999;
                }
                var7 = -var6Lifetime1Lifetime2 + MineScoreAndPlayerAssets.field_c;
                var8 = ProgressMessageDialog.field_sb % 3;
                if (var8 != 0) {
                  if (var8 != 1) {
                    var9 = var7 / 3;
                    FillOilEditorTool.field_g = FillOilEditorTool.field_g - (-var9 + var7);
                    MidiPcmStream.field_X = MidiPcmStream.field_X + var9;
                  } else {
                    FillOilEditorTool.field_g = FillOilEditorTool.field_g - var7;
                  }
                  decompiledFrameRemainder3 = false;
                }
                else {
                  MidiPcmStream.field_X = MidiPcmStream.field_X + var7;
                }
              }
            }
            if (DelimitedTextField.field_t == 13 &&
              ValidatedTextField.field_V &&
              15 == ViewportSizingController.field_h && (!this.field_K ||
              RequiredMineHintGate.hasPendingRequiredMineHint(-120))) {
              DialogMessagePane.returnToMineMenu((byte) 81);
              MineMenuPageSwitch.switchMineMenuPage(0, 5494, -1);
              MarkerSlider.playMineSound(1, -90);
              DualLinkNode.suspendTrackedMineSounds(107);
              this.field_K = true;
            }
            boolean decompiledFrameRemainder2 = true;
            if (!ValidatedTextField.field_V &&
              ProgressRecordSubmission.isOutsideMineRun(-31391)) {
              if (DelimitedTextField.field_t == 98 ||
                99 == DelimitedTextField.field_t) {
                this.field_O = true;
                HalfBlendTriangleRasterizer.field_a = true;
              }
              if (DelimitedTextField.field_t == 84) {
                this.submitScoreAndResetMine(-46);
                ResourceArchive.playMusicTrack(-6358, TitleMusicAndTextSupport.field_a);
                DialogMessagePane.returnToMineMenu((byte) 81);
                if (!IncomingGamePacketState.isGuestSession(false)) {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -107, 2);
                  MembershipExpansionPanel.initializeExpansionMenuSelection(AchievementPopupEntry.field_o, (byte) -106);
                  if (!(!MineProgressSupport.hasNewAchievementFlags(-20144))) {
                    SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -114, 5);
                  }
                  decompiledFrameRemainder2 = false;
                }
                else {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -120, 6);
                }
              }
            }
            if (HintAndKeyboardSupport.field_b &&
              DelimitedTextField.field_t == 82 &&
              0 >= KeyboardInputHandler.field_c && (MineEquipmentState.field_b[1] ||
              MineEquipmentState.field_b[0]) && ValidatedTextField.field_V) {
              KeyboardInputHandler.field_c = 25;
              if (BeveledFrameFactory.field_b) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 10, 32 * SavedDataWriteRequest.field_t, NanoFrameTimer.field_k * 32);
              }
              if (MineEquipmentState.field_b[1]) {
                var6Lifetime1Lifetime3 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 110);
                SocketArchiveNetworkClient.field_p[var6Lifetime1Lifetime3] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 7);
                ModalDialog.startTrackedMineBeep(var6Lifetime1Lifetime3, 136989569);
              } else {
                var6Lifetime1Lifetime3 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 101);
                SocketArchiveNetworkClient.field_p[var6Lifetime1Lifetime3] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 6);
                DelimitedTextRecord.startTrackedMineHiss(var6Lifetime1Lifetime3, 100);
              }
            }
            if (HintAndKeyboardSupport.field_b &&
              DelimitedTextField.field_t == 86 &&
              KeyboardInputHandler.field_c <= 0 &&
              MineEquipmentState.field_b[17] &&
              ValidatedTextField.field_V) {
              KeyboardInputHandler.field_c = 25;
              if (BeveledFrameFactory.field_b) {
                MineHintAndSpriteState.queueMineHintIfEligible(true, 26, 32 * SavedDataWriteRequest.field_t, NanoFrameTimer.field_k * 32);
              }
              var6Lifetime1Lifetime4 = EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 88);
              SocketArchiveNetworkClient.field_p[var6Lifetime1Lifetime4] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 20);
              ModalDialog.startTrackedMineBeep(var6Lifetime1Lifetime4, 136989569);
            }
            stackIn_402_0 = (PlaceRockEditorTool.field_f > 1) ? 0 : 1;
            var6Lifetime1Lifetime5 = stackIn_402_0;
            if (HintAndKeyboardSupport.field_b &&
              DelimitedTextField.field_t == 81 &&
              var6Lifetime1Lifetime5 != 0 &&
              MineEquipmentState.field_b[8] &&
              ValidatedTextField.field_V) {
              if (!MineTile.hasWaterAtTileOffset(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 3, 3)) {
                PlaceRockEditorTool.field_f = 9;
              } else {
                PlaceRockEditorTool.field_f = 11;
              }
              IncomingGamePacketState.field_d = 0;
            }
            if (2 <= AgeValidator.field_j) {
              if (HintAndKeyboardSupport.field_b &&
                86 == DelimitedTextField.field_t &&
                KeyboardInputHandler.field_c <= 0 &&
                ValidatedTextField.field_V) {
                KeyboardInputHandler.field_c = 25;
                if (InteractiveLoginLauncher.field_b) {
                  MarkerSlider.playMineSound(17, -126);
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 78)] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 15);
                }
              }
              if (HintAndKeyboardSupport.field_b &&
                DelimitedTextField.field_t == 80 &&
                KeyboardInputHandler.field_c <= 0 &&
                ValidatedTextField.field_V) {
                KeyboardInputHandler.field_c = 25;
                if (PlaceRockEditorTool.field_b) {
                  MarkerSlider.playMineSound(17, 115);
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 49)] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 18);
                }
              }
              if (HintAndKeyboardSupport.field_b &&
                1 == DelimitedTextField.field_t &&
                KeyboardInputHandler.field_c <= 0 &&
                ValidatedTextField.field_V) {
                KeyboardInputHandler.field_c = 25;
                if (RasterTargetSnapshot.field_p) {
                  MarkerSlider.playMineSound(17, 93);
                  SocketArchiveNetworkClient.field_p[EmailAvailabilityQuery.findFreeMineEntitySlot((byte) 52)] = new MineEntity(NanoFrameTimer.field_k, SavedDataWriteRequest.field_t, 22);
                }
              }
              if (~ByteStorage.field_a == ~DelimitedTextField.field_t) {
                WhirlpoolHasher.field_f = true;
                SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t + 4;
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a = false;
              }
              if (~DelimitedTextField.field_t == ~ProxyAuthenticationRequiredException.field_a) {
                WhirlpoolHasher.field_f = true;
                SavedDataWriteRequest.field_t = SavedDataWriteRequest.field_t - 4;
                PlaceSilverOreEditorTool.field_e[NanoFrameTimer.field_k][SavedDataWriteRequest.field_t].field_a = false;
              }
              if (39 == DelimitedTextField.field_t) {
                stackIn_488_1 = !(this.field_V);
                this.field_V = stackIn_488_1;
              }
              if (DelimitedTextField.field_t == 71 &&
                ProgressRecordSubmission.isOutsideMineRun(-31391)) {
                this.field_T = this.field_T - 1;
                if (0 > this.field_T) {
                  this.field_T = AchievementSubmission.field_u[ViewportSizingController.field_h].length - 1;
                }
              }
              if (DelimitedTextField.field_t == 72 &&
                ProgressRecordSubmission.isOutsideMineRun(-31391)) {
                this.field_T = this.field_T + 1;
                if ((AchievementSubmission.field_u[ViewportSizingController.field_h].length - 1) <= this.field_T) {
                  this.field_T = 0;
                }
              }
            }
            if (DelimitedTextField.field_t == 84) {
              this.field_K = WeightedLruCache.acknowledgeActiveMineHint(27);
              if (!ValidatedTextField.field_V &&
                MarkerSliderRenderer.field_d &&
                ProgressRecordSubmission.isOutsideMineRun(-31391)) {
                this.field_O = false;
                this.submitScoreAndResetMine(-46);
                ResourceArchive.playMusicTrack(-6358, TitleMusicAndTextSupport.field_a);
                DialogMessagePane.returnToMineMenu((byte) 81);
                if (IncomingGamePacketState.isGuestSession(false)) {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -125, 6);
                } else {
                  SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -107, 2);
                  MembershipExpansionPanel.initializeExpansionMenuSelection(AchievementPopupEntry.field_o, (byte) -124);
                  if (MineProgressSupport.hasNewAchievementFlags(-20144)) {
                    SingleChildWidgetContainer.switchFromCurrentMineMenuPage(false, -123, 5);
                  }
                }
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.AA(" + param0 + ')');
        }
    }

    private final void drawMineHud(byte param0) {
        int stackIn_47_0 = 0;
        int stackIn_47_1 = 0;
        int stackIn_128_0 = 0;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3_int = 0;
        Sprite var3 = null;
        String var4_ref_String = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7_int = 0;
        int[] var7 = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int stackIn_47_0Lifetime1;
        int stackIn_47_1Lifetime1;
        int var6Lifetime1;
        int var8Lifetime1;
        int var9Lifetime1;
        var10 = field_ab;
        try {
          if (param0 >= -55) {
            return;
          }
          if (MembershipExpansionPanel.field_i) {
            return;
          }
          if (this.field_R > 0) {
            if (this.field_R <= 100) {
              var2_int = this.field_R - 40;
              if (var10 != 0) {
                if (this.field_R <= 240) {
                  var2_int = 60;
                  var2_int = -this.field_R + 300;
                } else {
                  var2_int = -this.field_R + 300;
                }
              }
            } else {
              if (this.field_R <= 240) {
                var2_int = 60;
                if (var10 != 0) {
                  var2_int = -this.field_R + 300;
                }
              } else {
                var2_int = -this.field_R + 300;
              }
            }
            var3_int = var2_int;
            if (AchievementPopupEntry.field_o == 0) {
              var4_ref_String = DiskCacheWorker.field_c;
              if (var10 != 0) {
                var4_ref_String = ResizableModalDialog.field_V;
              }
            } else {
              var4_ref_String = ResizableModalDialog.field_V;
            }
            var5 = 320;
            var6 = 1;
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5 - 2, var3_int + DisplaySupport.field_b.field_I, var6, -1);
            var7_int = 16502531;
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, 2 + var5, var3_int + DisplaySupport.field_b.field_I, var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5, -2 + (DisplaySupport.field_b.field_I + var3_int), var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5, 2 + (var3_int + DisplaySupport.field_b.field_I), var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, -1 + var5, var3_int + (DisplaySupport.field_b.field_I - 1), var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5 + 1, DisplaySupport.field_b.field_I + var3_int - 1, var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5 - 1, 1 + var3_int + DisplaySupport.field_b.field_I, var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5 + 1, 1 + (DisplaySupport.field_b.field_I + var3_int), var6, -1);
            PrintMineValueAction.field_a.drawCentred(var4_ref_String, var5, DisplaySupport.field_b.field_I + var3_int, var7_int, -1);
          }
          SpriteFrameLoader.field_a.drawOpaque(15, 369);
          SoftwareRasterizer.setClip(19, 373, 69, 463);
          var2_int = -this.field_H + (373 - (-90 - DraggableWidgetContainer.field_O.field_A));
          var3_int = -this.field_H + 373;
          do {
            if (var2_int <= var3_int) {
              SoftwareRasterizer.resetClip();
              break;
            }
            DraggableWidgetContainer.field_O.drawOpaque(19, var3_int);
            var3_int = var3_int + DraggableWidgetContainer.field_O.field_A;
          } while (var10 == 0);
          boolean decompiledFrameRemainder0 = true;
          boolean decompiledFrameCompleted0 = true;
          if (this.field_S >= 1) {
            SoftwareRasterizer.drawLine(this.field_F, 453, this.field_D[this.field_I] + 44, 452 - this.field_cb, 1);
            var3_int = this.field_I - 1;
            if (var3_int < 0) {
              var3_int = -1 + this.field_D.length;
            }
            var4 = 1;
            scanLoop1: while (true) {
              boolean decompiledFrameRemainder1 = true;
              if (var4 < this.field_S) {
                var5 = 1 + var3_int;
                stackIn_47_0 = ~this.field_D.length;
                stackIn_47_1 = ~var5;
                if (var10 != 0) {
                  if (stackIn_47_0 < stackIn_47_1) {
                    SoftwareRasterizer.drawHorizontalLineAlpha(19, var5, 50, 1, var4);
                    var4 -= 20;
                    var5++;
                    break scanLoop1;
                  }
                  decompiledFrameRemainder1 = false;
                }
                else {
                  if (stackIn_47_0 == stackIn_47_1) {
                    var5 = 0;
                  }
                  SoftwareRasterizer.drawLine(this.field_D[var5] + 44, 453 + (-(1 * var4) - this.field_cb), this.field_D[var3_int] + 44, -(1 * (1 + var4)) - this.field_cb + 453, 1);
                  if (0 >= var3_int) {
                    var3_int = this.field_D.length - 1;
                  } else {
                    var3_int--;
                  }
                  var4++;
                  continue;
                }
              }
              if (decompiledFrameRemainder1) {
                var4 = 180;
                var5 = 373;
                while (true) {
                  stackIn_47_0Lifetime1 = var5;
                  stackIn_47_1Lifetime1 = 382;
                  if (stackIn_47_0Lifetime1 >= stackIn_47_1Lifetime1) {
                    break;
                  }
                  SoftwareRasterizer.drawHorizontalLineAlpha(19, var5, 50, 1, var4);
                  var4 -= 20;
                  var5++;
                  if (var10 != 0) {
                    break scanLoop1;
                  }
                }
              }
              var4 = 0;
              break;
            }
            var5 = 454;
            do {
              if (var5 >= 463) {
                MineStoryText.field_a.draw(this.field_D[this.field_I] + (-(MineStoryText.field_a.field_x >> 1) + 44), -(MineStoryText.field_a.field_A >> 1) + 453);
                break;
              }
              SoftwareRasterizer.drawHorizontalLineAlpha(19, var5, 50, 1, var4);
              var4 += 20;
              var5++;
            } while (var10 == 0);
            decompiledFrameRemainder0 = (var10 != 0);
          }
          if (decompiledFrameRemainder0) {
            var3_int = 180;
            var4 = 373;
            while (true) {
              if (382 > var4) {
                SoftwareRasterizer.drawHorizontalLineAlpha(19, var4, 50, 1, var3_int);
                var3_int -= 20;
                var4++;
                if (var10 == 0) {
                  continue;
                }
              } else {
                var3_int = 0;
              }
              break;
            }
            var4 = 454;
            while (var4 < 463) {
              SoftwareRasterizer.drawHorizontalLineAlpha(19, var4, 50, 1, var3_int);
              var3_int += 20;
              var4++;
              if (var10 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              MineStoryText.field_a.draw(44 - (MineStoryText.field_a.field_x >> 1), -(MineStoryText.field_a.field_A >> 1) + 453);
            }
          }
          if (MineEquipmentState.field_b[14] &&
            HintAndKeyboardSupport.field_b) {
            this.drawMineMinimap(true);
          }
          SecondaryNodeHashTable.drawActiveMineHints((byte) -112);
          MinerMarket.field_u.draw(0, 0);
          ClientStartupState.field_e.draw(7, 0);
          PlaceSilverOreEditorTool.field_d.draw(628, 0);
          NameSuggestionsPanel.field_M.draw(7, 472);
          var3 = IntrusiveNode.field_b;
          var3.draw(-var3.field_x + 640, 0);
          PrintMineValueAction.field_a.drawRightAligned(Integer.toString(MineScoreAndPlayerAssets.field_c), 627, 32, 16777215, -1);
          var4 = 2;
          var5 = 0;
          var6Lifetime1 = 0;
          var7 = new int[4];
          var8 = 0;
          boolean decompiledNaturalLoopExit0 = false;
          while (!(decompiledNaturalLoopExit0 = (var8 >= 21))) {
            stackIn_128_0 = var8;
            if (var10 == 0) {
              if ((stackIn_128_0 != 0 ||
                !MineEquipmentState.field_b[1]) &&
                (2 != var8 ||
                !MineEquipmentState.field_b[19]) &&
                MineEquipmentState.field_b[var8]) {
                MineMenuRenderSupport.field_c[var8].draw(var4, var5);
                if (var8 == LoadingStatusDisplay.field_c) {
                  SoftwareRasterizer.saveClip(var7);
                  SoftwareRasterizer.intersectClip(var4, var5 + 6, 33 + var4, var5 + 32);
                  var9 = 65 + (int)(Math.sin(0.03 * (double)MineEditorTools.field_d) * 130.0 + 0.5);
                  if (var9 > 0) {
                    MineMenuRenderSupport.field_c[var8].drawAdditive(var4, var5, var9);
                  } else {
                    MineMenuRenderSupport.field_c[var8].drawTransparentWithIntensity(var4, var5, var9 + 256);
                  }
                  SoftwareRasterizer.restoreClip(var7);
                }
                if (var8 == 20) {
                  SoftwareRasterizer.saveClip(var7);
                  var9Lifetime1 = 32 - GuestPlayConfirmationForm.field_K * 32 / 100;
                  SoftwareRasterizer.intersectClip(var4, var5 + 6, 33 + var4, var9Lifetime1 + (var5 + 6));
                  MineMenuRenderSupport.field_c[var8].drawTransparentWithIntensity(var4, var5, 64);
                  SoftwareRasterizer.restoreClip(var7);
                }
                var6Lifetime1++;
                var4 += 33;
                if (var6Lifetime1 > 8) {
                  MineMenuRenderSupport.field_c[21].draw(var4, var5);
                  var5 += 33;
                  var4 = 4;
                  var6Lifetime1 = 0;
                  SoftwareRasterizer.setClip(0, 39, 640, 480);
                  SoftwareRasterizer.saveClip(var7);
                }
              }
              var8++;
              continue;
            }
            break;
          }
          if (decompiledNaturalLoopExit0) {
            stackIn_128_0 = 0;
          }
          if (stackIn_128_0 != var5) {
            SoftwareRasterizer.setClip(0, 45, 640, 480);
          }
          MineMenuRenderSupport.field_c[21].draw(var4, var5);
          SoftwareRasterizer.resetClip();
          var8Lifetime1 = SoftwareMesh.getVisibleMineHotspotTooltipIndex(false);
          if (var8Lifetime1 == 6) {
            LoginDialogSupport.drawPointerTooltip(TextHotspotBounds.field_t, 0, MineAchievementMenu.field_d, 16513123, -6);
            if (var10 == 0) {
              return;
            }
          }
          if (var8Lifetime1 == 0) {
            LoginDialogSupport.drawPointerTooltip(DelimitedTextField.field_v, 0, MineAchievementMenu.field_d, 16513123, -6);
            if (var10 == 0) {
              return;
            }
          }
          if (var8Lifetime1 == 1) {
            LoginDialogSupport.drawPointerTooltip(MineMusicSelection.field_a, 0, MineAchievementMenu.field_d, 16513123, -6);
            if (var10 == 0) {
              return;
            }
          }
          if (var8Lifetime1 != 2) {
            if (3 == var8Lifetime1) {
              LoginDialogSupport.drawPointerTooltip(TextLineMetrics.field_b, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            if (var8Lifetime1 == 7) {
              LoginDialogSupport.drawPointerTooltip(AccountRequestState.field_i, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            if (var8Lifetime1 == 9) {
              LoginDialogSupport.drawPointerTooltip(EmailLoginCredentials.field_h, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            if (var8Lifetime1 == 11) {
              LoginDialogSupport.drawPointerTooltip(CsvAndClientPacketSupport.field_e, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            if (8 == var8Lifetime1) {
              LoginDialogSupport.drawPointerTooltip(LoginCredentials.field_a, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            if (var8Lifetime1 == 4) {
              LoginDialogSupport.drawPointerTooltip(NameSuggestionsPanel.field_K, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            if (var8Lifetime1 != 10) {
              if (5 == var8Lifetime1) {
                LoginDialogSupport.drawPointerTooltip(MineMusicSelection.field_b, 0, MineAchievementMenu.field_d, 16513123, -6);
                if (var10 == 0) {
                  return;
                }
              }
              if (14 == var8Lifetime1) {
                LoginDialogSupport.drawPointerTooltip(PcmOutputWorker.field_e, 0, MineAchievementMenu.field_d, 16513123, -6);
                if (var10 == 0) {
                  return;
                }
              }
              if (12 != var8Lifetime1) {
                if (13 == var8Lifetime1) {
                  LoginDialogSupport.drawPointerTooltip(MusicPatchPcmStream.field_z, 0, MineAchievementMenu.field_d, 16513123, -6);
                  if (var10 == 0) {
                    return;
                  }
                }
                if (var8Lifetime1 == -2) {
                  LoginDialogSupport.drawPointerTooltip(AccountFormState.field_d, 0, MineAchievementMenu.field_d, 16513123, -6);
                  if (var10 == 0) {
                    return;
                  }
                }
                if (var8Lifetime1 == -3) {
                  LoginDialogSupport.drawPointerTooltip(WidgetStyleProperties.field_W, 0, MineAchievementMenu.field_d, 16513123, -6);
                  if (var10 == 0) {
                    return;
                  }
                }
                if (var8Lifetime1 == 19) {
                  LoginDialogSupport.drawPointerTooltip(HighscoreSubmissionQueue.field_c, 0, MineAchievementMenu.field_d, 16513123, -6);
                  if (var10 == 0) {
                    return;
                  }
                }
                if (var8Lifetime1 != 15) {
                  if (17 != var8Lifetime1) {
                    if (var8Lifetime1 == 16) {
                      LoginDialogSupport.drawPointerTooltip(ArchiveIndex.field_e, 0, MineAchievementMenu.field_d, 16513123, -6);
                      if (var10 == 0) {
                        return;
                      }
                    }
                    if (18 == var8Lifetime1) {
                      LoginDialogSupport.drawPointerTooltip(SecondaryNodeHashTable.field_d, 0, MineAchievementMenu.field_d, 16513123, -6);
                      if (var10 == 0) {
                        return;
                      }
                    }
                    if (20 != var8Lifetime1) {
                      return;
                    }
                    LoginDialogSupport.drawPointerTooltip(CheckboxWidget.field_P, 0, MineAchievementMenu.field_d, 16513123, -6);
                    if (var10 == 0) {
                      return;
                    }
                  }
                  LoginDialogSupport.drawPointerTooltip(HighscoreSubmissionQueue.field_a, 0, MineAchievementMenu.field_d, 16513123, -6);
                  if (var10 == 0) {
                    return;
                  }
                }
                LoginDialogSupport.drawPointerTooltip(MineHintHistory.field_a, 0, MineAchievementMenu.field_d, 16513123, -6);
                if (var10 == 0) {
                  return;
                }
              }
              LoginDialogSupport.drawPointerTooltip(KeyboardInputHandler.field_b, 0, MineAchievementMenu.field_d, 16513123, -6);
              if (var10 == 0) {
                return;
              }
            }
            LoginDialogSupport.drawPointerTooltip(PlaceGoldOreEditorTool.field_g, 0, MineAchievementMenu.field_d, 16513123, -6);
            if (var10 == 0) {
              return;
            }
          }
          LoginDialogSupport.drawPointerTooltip(SavedDataWriteRequest.field_p, 0, MineAchievementMenu.field_d, 16513123, -6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) var2), "MinerDisturbance.DB(" + param0 + ')');
        }
    }

    private final void finishMineRun(byte param0) {
        if (param0 > -104) {
          return;
        }
        try {
          ValidatedTextField.field_V = false;
          TextLineMetrics.clearMineHintPopups((byte) -113);
          this.field_T = BufferedSocket.nextGameRandomInt((byte) -73, AchievementSubmission.field_u[ViewportSizingController.field_h].length);
        } catch (RuntimeException runtimeException) {
          throw DelimitedTextField.wrapClientException((Throwable) ((Object) runtimeException), "MinerDisturbance.CA(" + param0 + ')');
        }
    }

    public MinerDisturbance() {
        this.field_U = 0;
        this.field_Y = false;
        this.field_I = 0;
        this.field_E = 0;
        this.field_X = this.field_K;
        this.field_H = 0;
        this.field_M = 1;
        this.field_D = new int[80];
        this.field_O = false;
        this.field_F = 44;
        this.field_L = new int[9216];
    }

    static {
        field_J = 0;
    }
}
