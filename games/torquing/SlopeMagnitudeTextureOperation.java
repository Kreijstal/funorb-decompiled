/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class SlopeMagnitudeTextureOperation extends TextureOperation {
    private int field_s;
    static MouseWheelInput field_u;
    static String field_t;

    final static void handleNameAvailabilityResult(int param0, String[] param1, byte param2, String param3) {
        RuntimeException runtimeException = null;
        String[] var4 = null;
        int var4_int = 0;
        int var5 = 0;
        String[] var6 = null;
        int stackIn_4_0 = 0;
        boolean stackIn_5_1 = false;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = Torquing.field_u;
        try {
          Model.field_o = HighscoreRetrySupport.field_c;
          if (param0 != 255) {
            if (param0 >= 100 &&
              param0 <= 105) {
              var4 = param1;
              AccountValidationSupport.updateNameSuggestionPanels(123, var4);
              PointerAndAccountState.field_d = IndexedSpriteLayer.createAccountSuggestionsResult(0, param1);
            } else {
              PointerAndAccountState.field_d = ArchiveConnectionSupport.createAccountErrorResult(param0, param3, -1);
            }
          } else {
            stackIn_4_0 = 74;
            stackIn_5_1 = !(ShapeLineRasterizer.field_d >= 13);
            PointerAndAccountState.field_d = MeshDataBase.createAccountSuccessResult(stackIn_4_0, stackIn_5_1);
            var6 = (String[]) null;
            AccountValidationSupport.updateNameSuggestionPanels(102, (String[]) null);
          }
          var4_int = 85 / ((param2 + 8) / 47);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_14_0 = runtimeException;
          stackIn_14_1 = new StringBuilder().append("wb.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    final void decodeParameter(PacketBuffer param0, int param1, int param2) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        try {
          if (param1 != 35) {
            field_u = (MouseWheelInput) null;
          }
          if (param2 == 0) {
            this.field_s = param0.readUnsignedShort(7088);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_7_0 = var4;
          stackIn_7_1 = new StringBuilder().append("wb.H(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearSlopeMagnitudeStatics(byte param0) {
        field_t = null;
        if (param0 != 109) {
          SlopeMagnitudeTextureOperation.loadBenefitsScreenAssets(21);
        }
        field_u = null;
    }

    final static void loadBenefitsScreenAssets(int param0) {
        Sprite var1 = null;
        int var1_int = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        String var5_ref_String = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9_int = 0;
        Sprite var9 = null;
        int var10 = 0;
        Sprite var11 = null;
        Sprite var12 = null;
        String var14 = null;
        Sprite var16 = null;
        int[] var27 = null;
        int[] var28 = null;
        int[] var29 = null;
        int[] var30 = null;
        int stackIn_52_0 = 0;
        int stackIn_52_1 = 0;
        int stackIn_53_2 = 0;
        int stackIn_58_0 = 0;
        int stackIn_58_1 = 0;
        int stackIn_58_2 = 0;
        boolean stackIn_59_3;
        int stackIn_66_0 = 0;
        int stackIn_66_1 = 0;
        int stackIn_66_2 = 0;
        boolean stackIn_67_3;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1_ref = null;
        int var2Lifetime1;
        int var2Lifetime2;
        int var2Lifetime3;
        int var2Lifetime4;
        int var2Lifetime5;
        int var3Lifetime1;
        int var3Lifetime2;
        int var3Lifetime3;
        int var5Lifetime1;
        int var6Lifetime1;
        int var6Lifetime2;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime1;
        int var9_intLifetime1;
        int var9_intLifetime2;
        int var9_intLifetime3;
        var10 = Torquing.field_u;
        try {
          if (ContactLookupSupport.field_a != null &&
            ContactLookupSupport.field_a.ensureIndexLoaded(-12749) &&
            ContactLookupSupport.field_a.tryLoadGroupByName(true, "benefits") &&
            ContactRosterEntry.field_mb != null &&
            ContactRosterEntry.field_mb.ensureIndexLoaded(-12749) &&
            ContactRosterEntry.field_mb.tryLoadGroupByName(true, "benefits")) {
            RasterBuffer.field_f = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "headline", 86);
            ClientRasterState.field_a = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "blurbpane", param0 ^ -88);
            CrossedWaveMaskTextureOperation.field_s = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "button", 89);
            UnderlinedTextRenderer.field_e = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "signup_text", 113);
            AccountRegistrationPanel.field_H = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "menu_text", 111);
            ThresholdTextureOperation.field_t = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "button_frame", 112);
            StandardContentDialog.field_db = ProgressMessageDialog.loadRgbSpriteByName(ContactLookupSupport.field_a, "benefits", "arrow", 110);
            TrackerModule.field_O = (BitmapFont) ((Object) VoronoiTextureOperation.loadBitmapFontByName(ContactRosterEntry.field_mb, ContactLookupSupport.field_a, "benefits", "large_font", 255));
            DelayedPcmStream.field_o = (BitmapFont) ((Object) VoronoiTextureOperation.loadBitmapFontByName(ContactRosterEntry.field_mb, ContactLookupSupport.field_a, "benefits", "small_font", param0 + 256));
            var27 = SoftwareRasterizer.field_e;
            var2 = SoftwareRasterizer.field_j;
            var3 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(HslAdjustTextureOperation.field_w);
            var11 = new Sprite(StandardContentDialog.field_db.field_s + 4, 4 + StandardContentDialog.field_db.field_t);
            var11.bindAsRenderTarget();
            StandardContentDialog.field_db.drawGrayModulated(2, 2, AchievementUnlockState.field_c);
            MandelbrotTextureOperation.expandSpriteOutline(0, false, var11, var11.field_t, var11.field_s, 1, 0, 2);
            StandardContentDialog.field_db = var11;
            QuickChatPhrase.field_w = StandardContentDialog.field_db.copyMirroredHorizontally();
            var12 = new Sprite(195, 221);
            var6 = var12.field_s / 2;
            var12.bindAsRenderTarget();
            TrackerModule.field_O.drawCentred(LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{Level.field_u}, 0, MembershipTextResources.field_c), var6, 40, 16777215, -1);
            DelayedPcmStream.field_o.drawCentred(LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{Level.field_u}, 0, ProceduralTextureGraph.field_r), var6, 60, 16777215, -1);
            TrackerModule.field_O.drawCentred(LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{PerlinNoiseTextureOperation.field_y}, 0, IndexedSpriteLayer.field_c), var6, 110, 16777215, -1);
            DelayedPcmStream.field_o.drawCentred(LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{PerlinNoiseTextureOperation.field_y}, 0, TiledSpriteTextureOperation.field_B), var6, 130, 16777215, -1);
            TrackerModule.field_O.drawCentred(SliderScaleRenderer.field_a, var6, 180, 16777215, -1);
            DelayedPcmStream.field_o.drawCentred(LongArrayPoolEntry.field_o, var6, 200, 16777215, -1);
            MandelbrotTextureOperation.expandSpriteOutline(0, false, var12, var12.field_t, var12.field_s, 1, 0, 3);
            ClientRasterState.field_a.bindAsRenderTarget();
            var12.draw(18 - ClientRasterState.field_a.field_v, -ClientRasterState.field_a.field_r + 241);
            for (var7 = 0; ScrollingCircleCluster.field_k.length > var7; var7++) {
              ModalDialogHost.field_H[var7].bindAsRenderTarget();
              DelayedPcmStream.field_o.drawParagraph(ScrollingCircleCluster.field_k[var7], 3, 3, ModalDialogHost.field_H[var7].field_s - 6, ModalDialogHost.field_H[var7].field_t - 6, AchievementUnlockState.field_c, -1, 1, 1, DelayedPcmStream.field_o.field_t + DelayedPcmStream.field_o.field_x);
              MandelbrotTextureOperation.expandSpriteOutline(0, false, ModalDialogHost.field_H[var7], ModalDialogHost.field_H[var7].field_t, ModalDialogHost.field_H[var7].field_s, 1, 0, 3);
            }
            ScrollingCircleCluster.field_k = null;
            RandomAccessCacheFile.field_f = UnderlinedTextRenderer.field_e.copy();
            RandomAccessCacheFile.field_f.bindAsRenderTarget();
            TextLineMetrics.tintGreenRasterPixelsAmber(SoftwareRasterizer.field_j, 2 * SoftwareRasterizer.field_d / 3, 0, (byte) 16, 64, 0);
            SoftwareRasterizer.setRasterBuffer(var27, var2, var3);
            SoftwareRasterizer.restoreClip(HslAdjustTextureOperation.field_w);
            ContactLookupSupport.field_a = null;
            LabeledWidgetContainer.field_E = 231 + (CrossedWaveMaskTextureOperation.field_s.field_s - ThresholdTextureOperation.field_t.field_s) / 2;
            MenuSelectionInput.field_j = (-ThresholdTextureOperation.field_t.field_s + CrossedWaveMaskTextureOperation.field_s.field_s) / 2 + 434;
            ScaledEllipse.field_h = 390 + (-ThresholdTextureOperation.field_t.field_t + CrossedWaveMaskTextureOperation.field_s.field_t) / 2;
            ScrollingCircleRenderer.field_a = 390 + (CrossedWaveMaskTextureOperation.field_s.field_t - ThresholdTextureOperation.field_t.field_t) / 2;
          }
          if (param0 != -1) {
            field_u = (MouseWheelInput) null;
          }
          if (null == DropTargetWidgetContainer.field_D) {
            return;
          }
          if (Bzip2State.field_F != null &&
            null != TrackerModule.field_O) {
            var28 = SoftwareRasterizer.field_e;
            var2Lifetime1 = SoftwareRasterizer.field_j;
            var3Lifetime1 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(HslAdjustTextureOperation.field_w);
            var14 = LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{MembershipPriceTable.field_b[ProxySocketConnector.field_j]}, 0, HighscoreSubmission.field_t);
            var5 = TrackerModule.field_O.maxLineWidth(var14, WidgetContainer.field_x);
            var6Lifetime1 = TrackerModule.field_O.textHeight(var14, WidgetContainer.field_x, TrackerModule.field_O.field_x + TrackerModule.field_O.field_t);
            var7Lifetime1 = (-var5 + WidgetContainer.field_x) / 2 + EmailAvailabilityRequest.field_d;
            var5 += 6;
            var8 = DiskArchiveRequest.field_y + (-var6Lifetime1 + NormalMapTextureOperation.field_w) / 2;
            var7Lifetime1 -= 3;
            var6Lifetime1 += 6;
            var8 -= 3;
            if (var7Lifetime1 < 0) {
              var9_int = -var7Lifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_int;
              var5 = var5 + var9_int * 2;
              Bzip2State.field_F.field_w = Bzip2State.field_F.field_w + var9_int * 2;
              EmailAvailabilityRequest.field_d = EmailAvailabilityRequest.field_d + var9_int;
              MeshScalingSupport.field_d = MeshScalingSupport.field_d - var9_int;
              Bzip2State.field_F.field_v = Bzip2State.field_F.field_v + var9_int;
            }
            if (var5 + var7Lifetime1 > Bzip2State.field_F.field_w) {
              var9_intLifetime1 = var7Lifetime1 - (-var5 + Bzip2State.field_F.field_w);
              Bzip2State.field_F.field_w = Bzip2State.field_F.field_w + 2 * var9_intLifetime1;
              var5 = var5 + 2 * var9_intLifetime1;
              EmailAvailabilityRequest.field_d = EmailAvailabilityRequest.field_d + var9_intLifetime1;
              var7Lifetime1 = var7Lifetime1 + var9_intLifetime1;
              MeshScalingSupport.field_d = MeshScalingSupport.field_d - var9_intLifetime1;
              Bzip2State.field_F.field_v = Bzip2State.field_F.field_v + var9_intLifetime1;
            }
            if (var8 < 0) {
              var9_intLifetime2 = -var8;
              Torquing.field_x = Torquing.field_x - var9_intLifetime2;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime2;
              DiskArchiveRequest.field_y = DiskArchiveRequest.field_y + var9_intLifetime2;
              Bzip2State.field_F.field_u = Bzip2State.field_F.field_u + var9_intLifetime2 * 2;
              Bzip2State.field_F.field_r = Bzip2State.field_F.field_r + var9_intLifetime2;
              var8 = var8 + var9_intLifetime2;
            }
            if (Bzip2State.field_F.field_u < var8 + var6Lifetime1) {
              var9_intLifetime3 = -Bzip2State.field_F.field_u + (var6Lifetime1 + var8);
              DiskArchiveRequest.field_y = DiskArchiveRequest.field_y + var9_intLifetime3;
              var6Lifetime1 = var6Lifetime1 + 2 * var9_intLifetime3;
              Bzip2State.field_F.field_r = Bzip2State.field_F.field_r + var9_intLifetime3;
              Bzip2State.field_F.field_u = Bzip2State.field_F.field_u + var9_intLifetime3 * 2;
              var8 = var8 + var9_intLifetime3;
              Torquing.field_x = Torquing.field_x - var9_intLifetime3;
            }
            Bzip2State.field_F.normalizeCanvas();
            var9 = new Sprite(Bzip2State.field_F.field_w, Bzip2State.field_F.field_u);
            var9.bindAsRenderTarget();
            TrackerModule.field_O.drawParagraph(var14, EmailAvailabilityRequest.field_d, DiskArchiveRequest.field_y, WidgetContainer.field_x, NormalMapTextureOperation.field_w, 16777215, -1, 1, 1, TrackerModule.field_O.field_x + TrackerModule.field_O.field_t);
            MandelbrotTextureOperation.expandSpriteOutline(0, false, var9, var9.field_u, var9.field_w, 1, 0, 3);
            Bzip2State.field_F.bindAsRenderTarget();
            var9.draw(0, 0);
            MouseWheelInput.field_b = new Sprite(640, 480);
            MouseWheelInput.field_b.bindAsRenderTarget();
            Bzip2State.field_F.drawRotated((Bzip2State.field_F.field_w >> 1) + MeshScalingSupport.field_d, Torquing.field_x + (Bzip2State.field_F.field_u >> 1), LevelObject.field_n, 4096);
            Bzip2State.field_F = null;
            MouseWheelInput.field_b.trimTransparentBorders();
            SoftwareRasterizer.setRasterBuffer(var28, var2Lifetime1, var3Lifetime1);
            SoftwareRasterizer.restoreClip(HslAdjustTextureOperation.field_w);
          }
          if (null != AccountNameNormalizer.field_a &&
            DelayedPcmStream.field_o != null) {
            var29 = SoftwareRasterizer.field_e;
            var2Lifetime2 = SoftwareRasterizer.field_j;
            var3Lifetime2 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(HslAdjustTextureOperation.field_w);
            var16 = new Sprite(412, 43);
            var5_ref_String = LocalizedTextFormatter.substituteIndexedPlaceholders(new String[]{AccountNameNormalizer.field_a}, 0, DiskCacheWorker.field_d);
            AccountNameNormalizer.field_a = null;
            var16.bindAsRenderTarget();
            DelayedPcmStream.field_o.drawParagraph(var5_ref_String, 3, 3, var16.field_s - 6, -6 + var16.field_t, 16777215, -1, 0, 1, DelayedPcmStream.field_o.field_t + DelayedPcmStream.field_o.field_x);
            MandelbrotTextureOperation.expandSpriteOutline(0, false, var16, var16.field_t, var16.field_s, 1, 0, 3);
            DropTargetWidgetContainer.field_D.bindAsRenderTarget();
            var16.draw(199 - DropTargetWidgetContainer.field_D.field_v, -DropTargetWidgetContainer.field_D.field_r + 83);
            SoftwareRasterizer.setRasterBuffer(var29, var2Lifetime2, var3Lifetime2);
            SoftwareRasterizer.restoreClip(HslAdjustTextureOperation.field_w);
          }
          if (ScaledVectorShape.field_b != null &&
            DelayedPcmStream.field_o != null) {
            var30 = SoftwareRasterizer.field_e;
            var2Lifetime3 = SoftwareRasterizer.field_j;
            var3Lifetime3 = SoftwareRasterizer.field_d;
            SoftwareRasterizer.saveClip(HslAdjustTextureOperation.field_w);
            var4 = 6 + DelayedPcmStream.field_o.maxLineWidth(LevelEntity.field_e, 640);
            var5Lifetime1 = var4 - (-ScaledVectorShape.field_b.field_w - 20);
            var6Lifetime2 = -(var5Lifetime1 / 2) + 427;
            var7Lifetime2 = 20 + var6Lifetime2 + ScaledVectorShape.field_b.field_w;
            DropTargetWidgetContainer.field_D.bindAsRenderTarget();
            DelayedPcmStream.field_o.drawString(LevelEntity.field_e, -DropTargetWidgetContainer.field_D.field_v + var7Lifetime2, DelayedPcmStream.field_o.field_x + (155 - (DropTargetWidgetContainer.field_D.field_r - DelayedPcmStream.field_o.field_t)), 16777215, -1);
            MandelbrotTextureOperation.expandSpriteOutline(var7Lifetime2 + (-DropTargetWidgetContainer.field_D.field_v - 4), false, DropTargetWidgetContainer.field_D, 50, var4, 1, 155 - DropTargetWidgetContainer.field_D.field_r, 3);
            var8Lifetime1 = -((-DelayedPcmStream.field_o.field_t + (-DelayedPcmStream.field_o.field_x + ScaledVectorShape.field_b.field_u) - 3) / 2) + (-DropTargetWidgetContainer.field_D.field_r + 155);
            ScaledVectorShape.field_b.draw(var6Lifetime2 - DropTargetWidgetContainer.field_D.field_v, var8Lifetime1);
            SoftwareRasterizer.setRasterBuffer(var30, var2Lifetime3, var3Lifetime3);
            SoftwareRasterizer.restoreClip(HslAdjustTextureOperation.field_w);
            ScaledVectorShape.field_b = null;
          }
          SoftwareRasterizer.saveClip(HslAdjustTextureOperation.field_w);
          SoftwareRasterizer.fillRoundedRectangleAlpha(16, 16, 608, 112, 15, ModalDialogHost.field_G, VertexMesh.field_o);
          SoftwareRasterizer.fillRoundedRectangleAlpha(231, 144, 393, 232, 15, ModalDialogHost.field_G, VertexMesh.field_o);
          if (RasterBuffer.field_f != null) {
            RasterBuffer.field_f.draw(0, 0);
          }
          if (null != ClientRasterState.field_a) {
            ClientRasterState.field_a.draw(0, 0);
          }
          DropTargetWidgetContainer.field_D.draw(0, 0);
          if (MouseWheelInput.field_b != null) {
            MouseWheelInput.field_b.draw(0, 0);
          }
          if (CrossedWaveMaskTextureOperation.field_s != null &&
            ThresholdTextureOperation.field_t != null) {
            CrossedWaveMaskTextureOperation.field_s.draw(231, 390);
            var1 = UnderlinedTextRenderer.field_e;
            if (WavePatternTextureOperation.field_s.field_g == 0) {
              var1 = RandomAccessCacheFile.field_f;
            }
            var1.draw(0, 0);
            stackIn_52_0 = -109;
            stackIn_52_1 = RankingMetricSupport.field_c;
            if (WavePatternTextureOperation.field_s.field_g != 0) {
              stackIn_53_2 = 3;
            } else {
              stackIn_53_2 = 4;
            }
            var2Lifetime4 = (MeshVertexCapacitySupport.sampleSine2048(stackIn_52_0, stackIn_52_1 << stackIn_53_2) * 40 >> 16) + 40;
            if (var2Lifetime4 > 0) {
              CrossedWaveMaskTextureOperation.field_s.drawAdditive(230, 389, var2Lifetime4);
              CrossedWaveMaskTextureOperation.field_s.drawAdditive(232, 389, var2Lifetime4);
              CrossedWaveMaskTextureOperation.field_s.drawAdditive(232, 391, var2Lifetime4);
              CrossedWaveMaskTextureOperation.field_s.drawAdditive(230, 391, var2Lifetime4);
              var1.drawAdditive(1, 1, var2Lifetime4);
              var1.drawAdditive(-1, 1, var2Lifetime4);
              var1.drawAdditive(1, -1, var2Lifetime4);
              var1.drawAdditive(-1, -1, var2Lifetime4);
            }
            stackIn_58_0 = ScaledEllipse.field_h;
            stackIn_58_1 = LabeledWidgetContainer.field_E;
            stackIn_58_2 = 0;
            stackIn_59_3 = (WavePatternTextureOperation.field_s.field_g == 0);
            LevelEntity.drawBenefitsButtonFrame(stackIn_58_0, stackIn_58_1, stackIn_58_2, stackIn_59_3);
          }
          if (CrossedWaveMaskTextureOperation.field_s != null &&
            null != ThresholdTextureOperation.field_t) {
            CrossedWaveMaskTextureOperation.field_s.draw(434, 390);
            AccountRegistrationPanel.field_H.draw(0, 0);
            if (WavePatternTextureOperation.field_s.field_g == 1) {
              TextLineMetrics.tintGreenRasterPixelsAmber(-4 + CrossedWaveMaskTextureOperation.field_s.field_s, CrossedWaveMaskTextureOperation.field_s.field_t * 7 / 12, 436, (byte) 16, 64, 392);
            }
            stackIn_66_0 = ScrollingCircleRenderer.field_a;
            stackIn_66_1 = MenuSelectionInput.field_j;
            stackIn_66_2 = 0;
            stackIn_67_3 = (1 == WavePatternTextureOperation.field_s.field_g);
            LevelEntity.drawBenefitsButtonFrame(stackIn_66_0, stackIn_66_1, stackIn_66_2, stackIn_67_3);
          }
          if (StandardContentDialog.field_db != null) {
            var1_int = 357 - StandardContentDialog.field_db.field_u / 2;
            StandardContentDialog.field_db.draw(269 - StandardContentDialog.field_db.field_w, var1_int);
            QuickChatPhrase.field_w.draw(586, var1_int);
            if (QuickChatParameterKind.field_e > var1_int &&
              QuickChatParameterKind.field_e < StandardContentDialog.field_db.field_t + var1_int) {
              var2Lifetime5 = (MeshVertexCapacitySupport.sampleSine2048(-118, RankingMetricSupport.field_c << 4) * 40 >> 16) + 40;
              if (0 < var2Lifetime5) {
                if (NoisePermutationEntry.field_t > -StandardContentDialog.field_db.field_s + 269 &&
                  NoisePermutationEntry.field_t < 269) {
                  StandardContentDialog.field_db.drawAdditive(-1 - StandardContentDialog.field_db.field_w + 269, var1_int - 1, var2Lifetime5);
                  StandardContentDialog.field_db.drawAdditive(-StandardContentDialog.field_db.field_w + 270, -1 + var1_int, var2Lifetime5);
                  StandardContentDialog.field_db.drawAdditive(-1 + (269 - StandardContentDialog.field_db.field_w), var1_int + 1, var2Lifetime5);
                  StandardContentDialog.field_db.drawAdditive(-StandardContentDialog.field_db.field_w + 269 + 1, 1 + var1_int, var2Lifetime5);
                } else {
                  if (NoisePermutationEntry.field_t > 586 &&
                    NoisePermutationEntry.field_t < StandardContentDialog.field_db.field_s + 586) {
                    QuickChatPhrase.field_w.drawAdditive(585, var1_int - 1, var2Lifetime5);
                    QuickChatPhrase.field_w.drawAdditive(587, var1_int - 1, var2Lifetime5);
                    QuickChatPhrase.field_w.drawAdditive(585, 1 + var1_int, var2Lifetime5);
                    QuickChatPhrase.field_w.drawAdditive(587, 1 + var1_int, var2Lifetime5);
                  }
                }
              }
            }
            TiledSpriteTextureOperation.drawBenefitsScreenshotPreview(param0 + 102);
            ModalDialogHost.field_H[AccountIdentifierState.field_a].draw(269, 340);
          } else {
            TiledSpriteTextureOperation.drawBenefitsScreenshotPreview(param0 + 102);
            ModalDialogHost.field_H[AccountIdentifierState.field_a].draw(269, 340);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1_ref), "wb.D(" + param0 + ')');
        }
    }

    final int[] getMonochromeRow(byte param0, int param1) {
        int var7 = 0;
        int[] var3;
        int[] var5;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var16;
        int[] var17;
        int[] var24;
        int[] var25;
        int stackIn_7_0 = 0;
        var16 = Torquing.field_u;
        var17 = this.field_l.getRow(param1, 25657);
        var3 = var17;
        if (this.field_l.field_b) {
          var25 = this.getMonochromeInputRow(0, 0, NameSuggestionsPanel.field_I & -1 + param1);
          var5 = this.getMonochromeInputRow(0, 0, param1);
          var24 = this.getMonochromeInputRow(0, 0, 1 + param1 & NameSuggestionsPanel.field_I);
          for (var7 = 0; AccountValidationSupport.field_c > var7; var7++) {
            var8 = this.field_s * (var24[var7] - var25[var7]);
            var9 = this.field_s * (var5[SingleChildWidgetContainer.field_A & 1 + var7] - var5[var7 - 1 & SingleChildWidgetContainer.field_A]);
            var10 = var9 >> 12;
            var11 = var8 >> 12;
            var12 = var10 * var10 >> 12;
            var13 = var11 * var11 >> 12;
            var14 = (int)(4096.0 * Math.sqrt((double)((float)(var13 + var12 + 4096) / 4096.0f)));
            if (var14 != 0) {
              var17 = var3;
              stackIn_7_0 = 16777216 / var14;
            } else {
              stackIn_7_0 = 0;
            }
            var17 = var3;
            var15 = stackIn_7_0;
            var17[var7] = -var15 + 4096;
          }
        }
        if (param0 < 86) {
          return (int[]) null;
        }
        return var17;
    }

    final static void setRequestedDisplayName(String param0, int param1) {
        try {
          NormalMapTextureOperation.field_u = param0;
          if (param1 != 390) {
            String var3 = (String) null;
            SlopeMagnitudeTextureOperation.setRequestedDisplayName((String) null, 6);
          }
        } catch (RuntimeException runtimeException) {
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) runtimeException), "wb.E(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    public SlopeMagnitudeTextureOperation() {
        super(1, true);
        this.field_s = 4096;
    }

    static {
        field_t = null;
    }
}
