/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class TrackedSoundEffect extends IntrusiveNode {
    int field_j;
    static RgbSprite[] field_g;
    static int field_i;
    IntrusiveNode field_f;
    static GameConnectionPhase field_l;
    RawPcmStream field_h;
    static int field_k;

    final static void attachKeyboardListeners(boolean param0, java.awt.Component param1) {
        try {
          param1.setFocusTraversalKeysEnabled(param0);
          param1.addKeyListener(ArchiveLoadStage.field_b);
          param1.addFocusListener(ArchiveLoadStage.field_b);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hf.B(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final static void configureNoticeThemeAndDisplay(BitmapFont param0, int param1, int param2, int param3, int param4, boolean param5, int param6, RgbSprite[] param7, BitmapFont param8, int param9, int param10, int param11, int param12, RgbSprite[] param13, int param14) {
        try {
          RgbSprite[] var17 = (RgbSprite[]) null;
          PendingTurretShot.configureNoticeThemeFromSprites(param2, param9, param4, param13, param11, param6, param3, -1, 0, AccountNameAndContactState.field_e, MusicPatchNode.field_C, param7, param14, FixedPointCosineSupport.field_c, 480, (RgbSprite[]) null, param12, 0, param1, param0, param8);
          LookupResponseEntry.enterFullscreenForNotice(param5, (byte) -128);
          if (param10 < 5) {
            ResourceArchive var16 = (ResourceArchive) null;
            TrackedSoundEffect.initializeStartupLogoAssets((PcmStreamMixer) null, (ResourceArchive) null, 124, 16);
          }
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hf.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ',' + (param7 != null ? "{...}" : "null") + ',' + (param8 != null ? "{...}" : "null") + ',' + param9 + ',' + param10 + ',' + param11 + ',' + param12 + ',' + (param13 != null ? "{...}" : "null") + ',' + param14 + ')');
        }
    }

    final static void initializeStartupLogoAssets(PcmStreamMixer param0, ResourceArchive param1, int param2, int param3) {
        try {
          DualLinkDequeIterator.field_h = PendingTurretShot.getTargetFrameRate((byte) 84) * param2 / param3;
          PendingIntegerLookup.loadStartupLogoJingle(-2, param1);
          RasterBuffer.loadStartupLogoMeshesAndMaterials(param1, -237);
          DefenceRun.loadFinalFrameArtwork(param1, -17763);
          OrbDefence.initializeLogoRasterization(false);
          DequeWidgetContainer.buildStartupLogoGlowSprite(0);
          ClientClockAndIntroState.field_b = -DualLinkDequeIterator.field_h + 0;
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hf.C(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    public static void clearStaticReferences(boolean param0) {
        field_g = null;
        if (!param0) {
          return;
        }
        field_l = null;
    }

    TrackedSoundEffect(RawPcmStream param0, IntrusiveNode param1) {
        try {
          this.field_h = param0;
          this.field_j = param0.getTargetVolume();
          this.field_f = param1;
          this.field_h.setVolume(TickSliderPainter.field_f * this.field_j + 128 >> 8);
        } catch (RuntimeException runtimeException) {
          throw DraggableWidgetContainer.wrapClientException((Throwable) ((Object) runtimeException), "hf.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_i = 0;
        field_l = new GameConnectionPhase();
    }
}
