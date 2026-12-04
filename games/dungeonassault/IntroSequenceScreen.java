/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class IntroSequenceScreen extends DungeonAssaultScreen {
    static RgbSprite[] field_s;
    static IntrusiveDeque field_v;
    static RgbSprite field_r;
    static int field_x;
    static ScrollableWidgetContainer field_t;
    static int[] field_w;
    static RgbSprite field_y;
    static String field_u;

    private final int[] projectIntroHorizontalKeyframes(int[] param0, boolean param1) {
        int var4 = 0;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int var5 = 0;
        int[] var6 = null;
        int[] stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = DungeonAssault.field_K;
        try {
          var6 = new int[param0.length];
          var3 = var6;
          if (param1) {
            this.updateScreen(true);
          }
          for (var4 = 0; param0.length > var4; var4++) {
            var6[var4] = -(param0[var4] / 4) + 320 << 4;
          }
          stackIn_7_0 = var3;
          return stackIn_7_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_10_0 = var3_ref;
          stackIn_10_1 = new StringBuilder().append("ud.A(");
          if (param0 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param1).append(')').toString());
        }
    }

    IntroSequenceScreen() {
        String var1 = DequeWidgetContainer.field_E.toUpperCase();
        BinaryBitmapFont var2 = IntrusiveNode.field_c;
        ModalDialog.field_O = new LayeredWidgetTreeNode(0L, (WidgetTreeNode) null, (WidgetTreeNode) null, (WidgetTreeNode) null, ClientSocialListSupport.field_i, "");
        ModalDialog.field_O.field_D = 10;
        ModalDialog.field_O.field_gb = 630 - ModalDialog.field_O.field_Tb.field_L.field_y;
        ModalDialog.field_O.field_ic.field_fb = 16777215;
        ModalDialog.field_O.field_ic.field_y = (BitmapFont) ((Object) var2);
        ModalDialog.field_O.field_ic.field_lb = 1;
        ModalDialog.field_O.field_ic.field_B = ModalDialog.field_O.field_Tb.field_L.field_v;
        ModalDialog.field_O.field_Tb.field_B = ModalDialog.field_O.field_Tb.field_L.field_v;
        ModalDialog.field_O.field_B = ModalDialog.field_O.field_Tb.field_L.field_v;
        ModalDialog.field_O.field_ic.field_ob = ModalDialog.field_O.field_Tb.field_L.field_y;
        ModalDialog.field_O.field_Tb.field_ob = ModalDialog.field_O.field_Tb.field_L.field_y;
        ModalDialog.field_O.field_ob = ModalDialog.field_O.field_Tb.field_L.field_y;
        DecodedSpritePixelBuffers.field_i = new TexturedTitleSprite(IntrusiveNode.field_c, var1, MasteryOrbTheme.field_c);
        WidgetTreeNode.field_Y = new TexturedTitleSprite(IntrusiveNode.field_c, var1, RotatedInterfaceArtwork.field_b);
        RaidSetupAndResultsDialog.field_B = false;
    }

    private final void finishIntroSequence(boolean param0, int param1) {
        GuestPlayConfirmationForm.field_K.field_w = 0;
        MasteryOrbWidget.releaseIntroSlideshowResources(param1 - 4080);
        DungeonImageButton.switchDungeonScreen(0, param1 ^ param1, 0, param0);
        RegistrationAgreementPane.configureClientAudioReverb(1.600000023841858f, 0.9200000166893005f, param1 - 11884, 0.10000000149011612f, 25.0f);
    }

    private final int[] projectIntroVerticalKeyframes(boolean param0, int[] param1) {
        int var4 = 0;
        int[] var3 = null;
        RuntimeException var3_ref = null;
        int var5 = 0;
        int[] var6 = null;
        int[] stackIn_3_0 = null;
        int[] stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = DungeonAssault.field_K;
        try {
          if (param0) {
            stackIn_3_0 = (int[]) null;
            return stackIn_3_0;
          }
          var6 = new int[param1.length];
          var3 = var6;
          for (var4 = 0; param1.length > var4; var4++) {
            var6[var4] = 240 - param1[var4] / 4 << 4;
          }
          stackIn_8_0 = var3;
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_11_0 = var3_ref;
          stackIn_11_1 = new StringBuilder().append("ud.G(").append(param0).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
        }
    }

    final void initializeScreen(boolean param0) {
        VolumeAdjustedMusicTrack var3 = (VolumeAdjustedMusicTrack) null;
        RaidPartySelectionDialog.transitionMenuMusic((byte) 121, (VolumeAdjustedMusicTrack) null);
        OverheadDungeonViewport.field_g = 256;
        DecodedSpritePixelBuffers.field_p = 0;
    }

    public static void clearStaticReferences(byte param0) {
        field_y = null;
        field_w = null;
        field_t = null;
        if (param0 > -17) {
          return;
        }
        field_v = null;
        field_r = null;
        field_u = null;
        field_s = null;
    }

    final void renderScreen(boolean param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = DungeonAssault.field_K;
        if (!param0) {
          return;
        }
        if (GuestPlayConfirmationForm.field_K == null) {
          SoftwareRasterizer.clearRaster();
        } else {
          if (GuestPlayConfirmationForm.field_K.field_w > GuestPlayConfirmationForm.field_K.field_g) {
            SoftwareRasterizer.clearRaster();
            var2 = -GouraudTriangleDrawing.field_b.field_y + 640 >> 1;
            var3 = -GouraudTriangleDrawing.field_b.field_v + 480 >> 1;
            GouraudTriangleDrawing.field_b.draw(var2, var3);
            if (OverheadDungeonViewport.field_g != 0) {
              SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, OverheadDungeonViewport.field_g);
            }
            ModalDialog.field_O.drawWidgetTreeToRaster(false, 84);
            (ModalDialog.field_O.field_hb ? WidgetTreeNode.field_Y : DecodedSpritePixelBuffers.field_i).drawAt(ModalDialog.field_O.field_D, 32, ModalDialog.field_O.field_gb + ModalDialog.field_O.field_ob / 2 - WidgetTreeNode.field_Y.field_i / 2);
          } else {
            GuestPlayConfirmationForm.field_K.drawSlideshowAtTick(-101);
            ModalDialog.field_O.drawWidgetTreeToRaster(false, 125);
            (!ModalDialog.field_O.field_hb ? DecodedSpritePixelBuffers.field_i : WidgetTreeNode.field_Y).drawAt(ModalDialog.field_O.field_D, 32, -(WidgetTreeNode.field_Y.field_i / 2) + (ModalDialog.field_O.field_ob / 2 + ModalDialog.field_O.field_gb));
          }
        }
    }

    final void updateScreen(boolean param0) {
        int var2 = 0;
        int fieldTemp$0 = 0;
        int var3;
        var3 = DungeonAssault.field_K;
        if (!param0) {
          return;
        }
        ModalDialog.field_O.layoutWidgetTreeToRaster(-2, true);
        if (ModalDialog.field_O.field_G != 0) {
          this.finishIntroSequence(true, 4096);
          return;
        }
        while (ProxySocketConnector.pollKeyboardEvent((byte) 47)) {
          if (ProgressUpdateRequest.field_t != 13) {
            continue;
          }
          this.finishIntroSequence(false, 4096);
          return;
        }
        if (!RaidSetupAndResultsDialog.field_B) {
          EditableTextField.loadIntroSlideshowArtwork(22362);
          if (RaidSetupAndResultsDialog.field_B) {
            this.buildIntroSequence(true);
          }
        }
        GuestPlayConfirmationForm.field_K.advanceSlideshowTick(true);
        if (GuestPlayConfirmationForm.field_K.field_w < GuestPlayConfirmationForm.field_K.field_g) {
          for (var2 = 0; var2 < ResizableModalDialog.field_db.length; var2++) {
            if (ResizableModalDialog.field_db[var2] == GuestPlayConfirmationForm.field_K.field_w &&
              var2 < RaiderTypeImageButton.field_T.length) {
              DungeonImageButton.playDungeonSoundEffect(64, RaiderTypeImageButton.field_T[var2]);
            }
          }
          return;
        }
        fieldTemp$0 = DecodedSpritePixelBuffers.field_p + 1;
        DecodedSpritePixelBuffers.field_p = DecodedSpritePixelBuffers.field_p + 1;
        if (fieldTemp$0 >= 150) {
          OverheadDungeonViewport.field_g = OverheadDungeonViewport.field_g + 8;
          if (OverheadDungeonViewport.field_g >= 256) {
            RegistrationAgreementPane.configureClientAudioReverb(0.0f, 0.0f, -7788, 0.10000000149011612f, 0.0f);
            this.finishIntroSequence(false, 4096);
            return;
          }
        } else {
          OverheadDungeonViewport.field_g = OverheadDungeonViewport.field_g - 8;
          if (OverheadDungeonViewport.field_g < 0) {
            OverheadDungeonViewport.field_g = 0;
            return;
          }
        }
        return;
    }

    private final void buildIntroSequence(boolean param0) {
        int[] var46 = null;
        int var5 = 0;
        int[] var47 = null;
        int var7 = 0;
        int[] var48 = null;
        int var3 = 0;
        int var9 = 0;
        int var13 = DungeonAssault.field_K;
        int[] var21 = new int[]{ResizableModalDialog.field_db[1], ResizableModalDialog.field_db[2] - ResizableModalDialog.field_db[1], -ResizableModalDialog.field_db[2] + ResizableModalDialog.field_db[3], ResizableModalDialog.field_db[4] - ResizableModalDialog.field_db[3], -ResizableModalDialog.field_db[4] + ResizableModalDialog.field_db[5], -ResizableModalDialog.field_db[5] + ResizableModalDialog.field_db[6], ResizableModalDialog.field_db[7] - ResizableModalDialog.field_db[6], ResizableModalDialog.field_db[8] - ResizableModalDialog.field_db[7], 1870 - ResizableModalDialog.field_db[8]};
        int var3Lifetime1;
        int var9Lifetime1;
        GuestPlayConfirmationForm.field_K = new IntroSlideshow(ConfirmedEmailAvailabilityValidator.field_o, var21, 0, IntrusiveNode.field_c, TriangleMesh.field_J, (RgbSprite[]) null);
        GuestPlayConfirmationForm.field_K.field_i = new boolean[]{param0, true, true, true, false, true, true, true, true};
        GuestPlayConfirmationForm.field_K.field_a[8] = 16777215;
        GuestPlayConfirmationForm.field_K.field_u[7] = 16777215;
        GuestPlayConfirmationForm.field_K.field_B = new boolean[]{true, true, true, true, true, false, true, true, true};
        GuestPlayConfirmationForm.field_K.field_r = 64;
        for (var3 = 0; GuestPlayConfirmationForm.field_K.field_n.length > var3; var3++) {
          GuestPlayConfirmationForm.field_K.field_n[var3] = 5120;
          GuestPlayConfirmationForm.field_K.field_s[var3] = 4096;
          var46 = GuestPlayConfirmationForm.field_K.field_c;
          GuestPlayConfirmationForm.field_K.field_h[var3] = 0;
          var5 = var3;
          var46[var5] = 0;
          GuestPlayConfirmationForm.field_K.field_j[var3] = 3840;
          GuestPlayConfirmationForm.field_K.field_f[var3] = 5120;
          GuestPlayConfirmationForm.field_K.field_q[var3] = 2880;
          GuestPlayConfirmationForm.field_K.field_x[var3] = 3840;
          var47 = GuestPlayConfirmationForm.field_K.field_A;
          GuestPlayConfirmationForm.field_K.field_e[var3] = 5120;
          var7 = var3;
          var47[var7] = 5120;
          var48 = GuestPlayConfirmationForm.field_K.field_y;
          GuestPlayConfirmationForm.field_K.field_m[var3] = 3840;
          var9 = var3;
          var48[var9] = 3840;
        }
        GuestPlayConfirmationForm.field_K.field_y[8] = 2560;
        GuestPlayConfirmationForm.field_K.field_m[8] = 3200;
        GuestPlayConfirmationForm.field_K.field_j = this.projectIntroHorizontalKeyframes(new int[]{-160, 160, 0, 42, GuestPlayConfirmationForm.field_K.field_j[4], GuestPlayConfirmationForm.field_K.field_j[5], -120, -18, -18}, false);
        GuestPlayConfirmationForm.field_K.field_q = this.projectIntroVerticalKeyframes(false, new int[]{-120, -120, -120, -9, GuestPlayConfirmationForm.field_K.field_q[4], GuestPlayConfirmationForm.field_K.field_q[5], -70, 2, 2});
        int var20 = 0;
        var3Lifetime1 = var20;
        while (GuestPlayConfirmationForm.field_K.field_n.length > var20) {
          GuestPlayConfirmationForm.field_K.field_n[var20] = 5120;
          GuestPlayConfirmationForm.field_K.field_s[var20] = 4096;
          var20++;
        }
        int[] var51 = GuestPlayConfirmationForm.field_K.field_n;
        int[] var50 = GuestPlayConfirmationForm.field_K.field_n;
        int[] var49 = GuestPlayConfirmationForm.field_K.field_s;
        GuestPlayConfirmationForm.field_K.field_s[5] = 4096;
        var49[4] = 4096;
        var50[5] = 4096;
        var51[4] = 4096;
        int[] var54 = GuestPlayConfirmationForm.field_K.field_c;
        int[] var52 = GuestPlayConfirmationForm.field_K.field_c;
        int[] var53 = GuestPlayConfirmationForm.field_K.field_h;
        GuestPlayConfirmationForm.field_K.field_h[5] = 0;
        var52[5] = 0;
        var53[4] = 0;
        var54[4] = 0;
        var9Lifetime1 = 600 * (-GuestPlayConfirmationForm.field_K.field_z[4] + GuestPlayConfirmationForm.field_K.field_d[4]) / (GuestPlayConfirmationForm.field_K.field_d[5] - GuestPlayConfirmationForm.field_K.field_z[4]);
        GuestPlayConfirmationForm.field_K.field_j[4] = 0;
        GuestPlayConfirmationForm.field_K.field_j[5] = -var9Lifetime1 << 4;
        GuestPlayConfirmationForm.field_K.field_f[4] = -var9Lifetime1 << 4;
        GuestPlayConfirmationForm.field_K.field_f[5] = -9600;
        int[] var57 = GuestPlayConfirmationForm.field_K.field_q;
        int[] var56 = GuestPlayConfirmationForm.field_K.field_q;
        GuestPlayConfirmationForm.field_K.field_x[5] = 3840;
        int[] var55 = GuestPlayConfirmationForm.field_K.field_x;
        var55[4] = 3840;
        var56[5] = 3840;
        GuestPlayConfirmationForm.field_K.field_w = 0;
        var57[4] = 3840;
        RegistrationAgreementPane.configureClientAudioReverb(0.0f, 0.0f, -7788, 0.10000000149011612f, 0.0f);
        RaidMusicPlayback.transitionMusicWithVolume(1048576, QueuedGameServiceRequest.field_o, false, true);
    }

    final static void detachKeyboardInput(java.awt.Component param0, int param1) {
        try {
          param0.removeKeyListener(NetworkGameClient.field_C);
          param0.removeFocusListener(NetworkGameClient.field_C);
          GuestPlayConfirmationForm.field_M = param1;
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "ud.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    static {
        field_v = new IntrusiveDeque();
        field_u = "Save the changes to your dungeon and return to the main menu";
    }
}
