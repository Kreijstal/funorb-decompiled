/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class RaidPartySelectionDialog extends DungeonModalDialog {
    private RgbSprite field_m;
    private RgbSprite field_u;
    private RgbSprite field_n;
    private MultiStateSpriteButton field_p;
    private int field_t;
    static DualLinkHashTable field_v;
    static String field_s;
    private int field_q;
    private MultiStateSpriteButton field_o;
    static String field_r;
    private String field_w;

    final void refreshStableRaiders(PlayerDungeonProfile param0, int param1) {
        int var3_int = 0;
        RuntimeException runtimeException = null;
        Raider var4 = null;
        int var5 = 0;
        RuntimeException stackIn_22_0 = null;
        StringBuilder stackIn_22_1 = null;
        String stackIn_23_2 = null;
        RuntimeException decompiledCaughtException = null;
        var5 = DungeonAssault.field_K;
        try {
          if (param1 != 83) {
            return;
          }
          for (var3_int = 0; var3_int < 8; var3_int++) {
            var4 = DungeonProfileState.field_d.field_a[var3_int];
            if ((var4 == null ||
              255 == var4.field_p) && (null != RaidPartySelectionState.field_c &&
              RaidPartySelectionState.field_c[var3_int])) {
              RaidPartySelectionState.field_c[var3_int] = false;
              AlphaWidgetContainer.field_J = AlphaWidgetContainer.field_J - 1;
            }
            if (var4 != null) {
              if (var4.field_p != 255) {
                var4.field_b = new SpriteAnimationPlayer(var4.field_n.field_e);
              } else {
                var4.field_b = new SpriteAnimationPlayer(TextTemplateBinding.field_c);
              }
            }
          }
          this.buildDialogBackground((byte) 37);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_22_0 = runtimeException;
          stackIn_22_1 = new StringBuilder().append("fk.P(");
          if (param0 == null) {
            stackIn_23_2 = "null";
          } else {
            stackIn_23_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_22_0), ((StringBuilder) (Object) stackIn_22_1).append(stackIn_23_2).append(',').append(param1).append(')').toString());
        }
    }

    private final void drawRaidPartySlotFrames(byte param0) {
        int var5 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var6 = DungeonAssault.field_K;
        int var2Lifetime1;
        int var3Lifetime1;
        int var4Lifetime1;
        if (param0 > -104) {
          this.field_u = (RgbSprite) null;
        }
        for (var2 = 0; var2 < 2; var2++) {
          for (var3 = 0; var3 < 4; var3++) {
            var4 = 199 + 83 * var3;
            var5 = 57 + var2 * 86;
            SoftwareRasterizer.fillRectangle(var4, var5, 72, 72, 65793);
            ClientSecureRandomState.drawBeveledPanelBorder(4, 64, (byte) 108, 4 + var4, 64, DialogMessagePane.field_V, var5 + 4);
          }
        }
        for (var2Lifetime1 = 0; 4 > var2Lifetime1; var2Lifetime1++) {
          var3Lifetime1 = var2Lifetime1 * 130 + 37;
          var4Lifetime1 = 227;
          SoftwareRasterizer.fillRectangle(var3Lifetime1, var4Lifetime1, 96, 96, 65793);
          ClientSecureRandomState.drawBeveledPanelBorder(4, 88, (byte) 108, 4 + var3Lifetime1, 88, DialogMessagePane.field_S, var4Lifetime1 + 4);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_s = null;
        field_v = null;
        field_r = null;
        if (param0 <= 53) {
          field_r = (String) null;
        }
    }

    final static void transitionMenuMusic(byte param0, VolumeAdjustedMusicTrack param1) {
        if (param1 == null) {
          IndexedSpriteState.transitionToMusicTrack(param0 ^ 13, true, (MusicTrack) null, 64, 0);
          return;
        }
        try {
          if (param0 != 121) {
            field_s = (String) null;
          }
          IndexedSpriteState.transitionToMusicTrack(85, true, param1.field_b, 64, param1.field_f);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "fk.R(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    final void drawDialog(int param0) {
        int stackIn_8_0 = 0;
        int var2;
        int var3;
        int var4;
        Object var5;
        int var5_int;
        int var6;
        int var7;
        int var4Lifetime1;
        var7 = DungeonAssault.field_K;
        var2 = 20;
        var3 = 1;
        for (var4 = -ContentTransitionDialog.field_Ab.field_v + var2; -ContentTransitionDialog.field_Ab.field_v < var4; var4 = var4 - ContentTransitionDialog.field_Ab.field_v) {
          var5_int = 70;
          var6 = 545;
          if (var3 == 0) {
            ContentTransitionDialog.field_Ab.drawFlippedVertical(var5_int, var4);
            ContentTransitionDialog.field_Ab.drawFlippedVertical(var6, var4);
          } else {
            ContentTransitionDialog.field_Ab.draw(var5_int, var4);
            ContentTransitionDialog.field_Ab.draw(var6, var4);
          }
          stackIn_8_0 = (var3 != 0) ? 0 : 1;
          var3 = stackIn_8_0;
        }
        SoftwareRasterizer.setClip(0, 0, 640, MenuFrameState.field_a.field_G + var2 - 12);
        MenuFrameState.field_a.draw(-(MenuFrameState.field_a.field_E / 2) + 320, var2);
        SoftwareRasterizer.resetClip();
        SaveChangesDialog.field_n.drawOpaque(321 - SaveChangesDialog.field_n.field_E / 2, 60 + var2);
        SaveChangesDialog.field_x.draw(320 - SaveChangesDialog.field_x.field_E / 2, MenuFrameState.field_a.field_G + (var2 - 28));
        var4Lifetime1 = -51 / ((41 - param0) / 63);
        SoftwareRasterizer.fillRectangleAlpha(37 + this.field_k, 57 + this.field_j, 155, 158, 65793, 64);
        super.drawDialog(-64);
        this.drawRaidPartyPortraits(-64);
        var5 = null;
        if (-1 != this.field_q) {
          var5 = DungeonProfileState.field_d.field_a[this.field_q];
        }
        DungeonAssaultScreen.drawRaiderStatBars(50 + this.field_k, this.field_j + 136, (Raider) (var5), 0);
        if (var5 != null) {
          DungeonOverviewScreen.field_v.drawParagraph(((Raider) (var5)).field_n.field_F.toUpperCase(), 45 + this.field_k, this.field_j + 62, 139, 58, 16777215, -1, 1, 1, DungeonOverviewScreen.field_v.field_H);
        }
    }

    final void processDialogPointerInput(boolean param0) {
        int var3_int = 0;
        String stackIn_19_0 = null;
        int stackIn_19_1 = 0;
        boolean stackIn_20_2 = false;
        MultiStateSpriteButton stackIn_39_0 = null;
        boolean stackIn_40_1 = false;
        int var2;
        Raider[] var2_ref_hb__;
        Raider var3;
        Raider var4;
        int var5;
        Raider[] var6;
        var5 = DungeonAssault.field_K;
        this.field_q = -1;
        super.processDialogPointerInput(param0);
        this.field_q = this.findRaiderSlotAt(RaiderSelectionWidget.field_S, 27403, SpriteAnimation.field_h);
        if (DefaultTextWidgetRenderer.field_s == this.field_p) {
          this.requestDialogClose(true, (byte) 22);
        } else {
          if (DefaultTextWidgetRenderer.field_s != this.field_o) {
            if (ClientTooltipState.field_d != 0) {
              var2 = this.findRaiderSlotAt(SoundCache.field_c, 27403, AchievementIconEntry.field_k);
              if (-1 != var2) {
                var3 = DungeonProfileState.field_d.field_a[var2];
                if (var3 != null &&
                  255 != var3.field_p) {
                  if (!RaidPartySelectionState.field_c[var2]) {
                    if (AlphaWidgetContainer.field_J < 4) {
                      AlphaWidgetContainer.field_J = AlphaWidgetContainer.field_J + 1;
                      RaidPartySelectionState.field_c[var2] = true;
                      if (var3.field_b.field_n == var3.field_b.field_i) {
                        var3.field_b.playOnceThenIdle(62, var3.field_n.field_u);
                        if (var3.field_n.field_p != null) {
                          DungeonImageButton.playDungeonSoundEffect(64, var3.field_n.field_p);
                        }
                      }
                    }
                  } else {
                    AlphaWidgetContainer.field_J = AlphaWidgetContainer.field_J - 1;
                    RaidPartySelectionState.field_c[var2] = false;
                    var3.field_b.playOnceThenIdle(107, var3.field_n.field_v);
                  }
                }
              }
              stackIn_39_0 = this.field_o;
              stackIn_40_1 = (AlphaWidgetContainer.field_J > 0) && (4 >= AlphaWidgetContainer.field_J);
              stackIn_39_0.field_w = stackIn_40_1;
            }
          } else {
            if (0 < AlphaWidgetContainer.field_J &&
              AlphaWidgetContainer.field_J <= 4) {
              var6 = DungeonProfileState.field_d.field_a;
              var2_ref_hb__ = var6;
              for (var3_int = 0; var6.length > var3_int; var3_int++) {
                var4 = var6[var3_int];
                if (var4 != null &&
                  RaidPartySelectionState.field_c[var4.field_j]) {
                  var4.field_b.playOnceThenIdle(62, var4.field_n.field_t);
                  if (var4.field_n.field_p != null) {
                    DungeonImageButton.playDungeonSoundEffect(64, var4.field_n.field_p);
                  }
                }
              }
              stackIn_19_0 = this.field_w;
              stackIn_19_1 = this.field_t;
              stackIn_20_2 = !(param0);
              TextFieldRenderer.submitRaidPartySelection(stackIn_19_0, stackIn_19_1, stackIn_20_2, RaidPartySelectionState.field_c);
            }
          }
        }
    }

    final void handleDialogKey(boolean param0) {
        if (param0) {
          return;
        }
        if (ProgressUpdateRequest.field_t == 13) {
          this.requestDialogClose(false, (byte) 22);
        } else {
          super.handleDialogKey(param0);
        }
    }

    private final int findRaiderSlotAt(int param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var5Lifetime1;
        int var6Lifetime1;
        int var7Lifetime1;
        var9 = DungeonAssault.field_K;
        var4 = 0;
        var5 = 0;
        if (param1 != 27403) {
          this.drawRaidPartySlotFrames((byte) -91);
        }
        while (var5 < 2) {
          var6 = 0;
          while (var6 < 4) {
            var7 = 199 + this.field_k + 83 * var6;
            var8 = 86 * var5 + (57 + this.field_j);
            if (var7 <= param0 &&
              var8 <= param2 &&
              var7 + 72 > param0 &&
              param2 < 72 + var8) {
              return var4;
            }
            if (var4 != 7) {
              var6++;
              var4++;
              continue;
            }
            break;
          }
          var5++;
        }
        var5Lifetime1 = this.field_k + 37;
        var6Lifetime1 = 227 + this.field_j;
        var10 = 0;
        var7Lifetime1 = var10;
        while (var10 < 8) {
          if (RaidPartySelectionState.field_c[var10]) {
            if (param0 >= var5Lifetime1 &&
              param2 >= var6Lifetime1 &&
              96 + var5Lifetime1 > param0 &&
              param2 < var6Lifetime1 + 96) {
              return var10;
            }
            var5Lifetime1 += 130;
          }
          var10++;
        }
        return -1;
    }

    final static void reloadAppletPage(int param0, java.applet.Applet param1) {
        try {
          String var2 = null;
          int var3 = 0;
          String var4 = null;
          java.net.URL var5 = null;
          RuntimeException stackIn_11_0 = null;
          StringBuilder stackIn_11_1 = null;
          String stackIn_12_2 = null;
          Throwable decompiledCaughtException = null;
          Exception var2_ref = null;
          RuntimeException var2_ref2 = null;
          try {
            try {
              if (param0 != 84) {
                field_s = (String) null;
              }
              var2 = param1.getDocumentBase().getFile();
              var3 = var2.indexOf('?');
              var4 = "reload.ws";
              if (var3 >= 0) {
                var4 = var4 + var2.substring(var3);
              }
              var5 = new java.net.URL(param1.getCodeBase(), var4);
              param1.getAppletContext().showDocument(RadialSelectorWidget.applyAppletContextToNavigationUrl((byte) 94, var5, param1), "_self");
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var2_ref = (Exception) (Object) decompiledCaughtException;
              var2_ref.printStackTrace();
            }
            return;
          } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
            decompiledCaughtException = decompiledCaughtParameter1;
            var2_ref2 = (RuntimeException) (Object) decompiledCaughtException;
            stackIn_11_0 = var2_ref2;
            stackIn_11_1 = new StringBuilder().append("fk.O(").append(param0).append(',');
            if (param1 == null) {
              stackIn_12_2 = "null";
            } else {
              stackIn_12_2 = "{...}";
            }
            throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(')').toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void drawRaidPartyPortraits(int param0) {
        Raider stackIn_30_0 = null;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var3Lifetime1;
        int var4Lifetime1;
        int var5Lifetime1;
        var8 = DungeonAssault.field_K;
        if (param0 > -57) {
          this.requestDialogClose(false, (byte) -23);
        }
        var2 = 0;
        for (var3 = 0; var3 < 2; var3++) {
          var4 = 0;
          while (var4 < 4) {
            var5 = 83 * var4 + this.field_k + 199;
            var6 = 86 * var3 + (this.field_j + 57);
            if (DungeonProfileState.field_d.field_a[var2] != null) {
              DungeonProfileState.field_d.field_a[var2].field_b.drawAnimation(60, var6 + 6, (byte) 102, var5 + 6, 60);
              DungeonAssaultScreen.drawRaiderStatusIndicators(72 + (var5 - 4), -4 + (var6 + 72), 3, DungeonProfileState.field_d.field_a[var2], 0);
              var7 = (int)(64.0 * (ProceduralTextureGenerator.sampleOctaveNoise2D(RaidActionResult.field_a, 10273 * var2, 0.015625) + 2.0));
              if (var7 < 0) {
                var7 = 0;
              }
              if (RaidPartySelectionState.field_c[var2]) {
                this.field_u.drawAdditive(var5, var6, var7);
              }
              if (this.field_q == var2) {
                this.field_m.drawAdditive(var5, var6, 64);
                this.field_n.drawAdditive(var5, var6, var7);
              }
            }
            var4++;
            var2++;
          }
        }
        var3Lifetime1 = this.field_k + 37;
        var4Lifetime1 = 227 + this.field_j;
        for (var5Lifetime1 = 0; var5Lifetime1 < 8; var5Lifetime1++) {
          if (RaidPartySelectionState.field_c[var5Lifetime1] &&
            null != DungeonProfileState.field_d.field_a[var5Lifetime1]) {
            stackIn_30_0 = DungeonProfileState.field_d.field_a[var5Lifetime1];
            ((SpriteAnimationPlayer) (Object) stackIn_30_0.field_b).drawAnimation(84, 6 + var4Lifetime1, (byte) 102, 6 + var3Lifetime1, 84);
            DungeonAssaultScreen.drawRaiderStatusIndicators(var3Lifetime1 + 96 - 4, var4Lifetime1 + 96 - 4, 3, DungeonProfileState.field_d.field_a[var5Lifetime1], 0);
            var3Lifetime1 += 130;
          }
        }
    }

    final void advanceDialogAnimation(byte param0) {
        int var4 = 0;
        int var2;
        Raider[] var3;
        Raider var5;
        int var6;
        var6 = DungeonAssault.field_K;
        super.advanceDialogAnimation((byte) 44);
        var2 = -25 % ((-34 - param0) / 57);
        var3 = DungeonProfileState.field_d.field_a;
        for (var4 = 0; var4 < var3.length; var4++) {
          var5 = var3[var4];
          if (var5 != null) {
            var5.field_b.advanceAnimation((byte) 109, 20);
          }
        }
    }

    private final void requestDialogClose(boolean param0, byte param1) {
        if (param1 != 22) {
          this.handleDialogKey(true);
        }
        this.field_d = true;
    }

    final void buildDialogBackground(byte param0) {
        int var3_int = 0;
        int var5 = DungeonAssault.field_K;
        int[] var6 = new int[64];
        int[] var2 = var6;
        for (var3_int = 0; var3_int < 64; var3_int++) {
          var6[var3_int] = ClientSoundAndTextSupport.bitwiseOr(-2147483648, (var3_int + 24) * 65793);
        }
        RgbSprite var3 = new RgbSprite(this.field_a, this.field_i);
        RgbSprite var4 = new RgbSprite(this.field_a, this.field_i);
        this.field_l = new NormalMappedSprite(var3, var4);
        NormalMappedRenderTargetStack.pushNormalMappedRenderTarget(this.field_l);
        if (param0 != 37) {
          return;
        }
        SingleChildWidgetContainer.drawCenteredTexturedTitle(WidgetStyle.field_i, RegistrationAgreementPane.field_M, this.field_a >> 1, 1917623617, (IntrusiveNode.field_c.field_H + 36 >> 1) + 7, IntrusiveNode.field_c);
        this.drawRaidPartySlotFrames((byte) -123);
        SoftwareRasterizer.fillRectangle(44, 64, 141, 53, 65793);
        ClientSecureRandomState.drawBeveledPanelBorder(4, 133, (byte) 108, 48, 45, DialogMessagePane.field_S, 68);
        NormalMappedRenderTargetStack.restoreRenderTarget();
    }

    RaidPartySelectionDialog(String param0, int param1) {
        super(40, 40, 560, 380);
        FlickeringFlameEffect discarded$0 = null;
        FlickeringFlameEffect discarded$1 = null;
        try {
          this.field_t = param1;
          this.field_w = param0;
          this.field_p = ValidationStatusWidget.createLabeledMenuButton(140, -20 + (-ClientSocialListSupport.field_i.field_v + this.field_j) + this.field_i, IntrusiveNode.field_c, ClientSocialListSupport.field_i, -112, MatchingFieldValidator.field_r.toUpperCase());
          this.field_o = ValidationStatusWidget.createLabeledMenuButton(-ClientSocialListSupport.field_i.field_y + 500, -ClientSocialListSupport.field_i.field_v + this.field_j + (this.field_i - 20), IntrusiveNode.field_c, ClientSocialListSupport.field_i, -73, MasteryOrbWidget.field_P);
          this.field_f.addFirst(this.field_p, false);
          this.field_f.addFirst(this.field_o, false);
          this.refreshStableRaiders((PlayerDungeonProfile) null, 83);
          this.field_m = DungeonMaskArtwork.createGradientHighlightFrame(10449103, 72, 6, 72, (byte) -102);
          this.field_n = DungeonMaskArtwork.createGradientHighlightFrame(255, 72, 12, 72, (byte) 71);
          this.field_u = DungeonMaskArtwork.createGradientHighlightFrame(16711680, 72, 12, 72, (byte) -83);
          RaidPartySelectionState.field_c = new boolean[8];
          this.field_o.field_w = false;
          AlphaWidgetContainer.field_J = 0;
          discarded$0 = new FlickeringFlameEffect(58, 394, 80, 160, 16711680, 768, 249);
          discarded$1 = new FlickeringFlameEffect(580, 394, 80, 160, 16711680, 768, 249);
          TriangleMesh.advanceTutorialForEvent(-13716, this.field_o, 24);
        } catch (RuntimeException runtimeException) {
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) runtimeException), "fk.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static RgbSprite copyTintedSprite(byte param0, RgbSprite param1, int param2, int param3) {
        int var7 = 0;
        RgbSprite stackIn_3_0 = null;
        RgbSprite stackIn_11_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        RgbSprite var12 = null;
        RgbSprite var13 = null;
        var11 = DungeonAssault.field_K;
        try {
          if (param0 != 36) {
            stackIn_3_0 = (RgbSprite) null;
            return stackIn_3_0;
          }
          var12 = param1.copy();
          var13 = var12;
          var5 = param3 & 16711935;
          var6 = 65280 & param3;
          for (var7 = 0; var13.field_B.length > var7; var7++) {
            var8 = var12.field_B[var7];
            var9 = (63 & var8 >> 2) + (var8 >> 18 & 63) + (127 & var8 >> 9);
            var10 = 16711680 & var6 * var9 | -16711936 & var9 * var5;
            if (0 == var10 &&
              var8 != 0) {
              var10 = 65793;
            }
            var12.field_B[var7] = var10 >>> 8;
          }
          NormalMappedRenderTargetStack.pushColorRenderTarget(var13);
          param1.drawWithOpacity(-param1.field_w, -param1.field_A, -param2 + 256);
          NormalMappedRenderTargetStack.restoreRenderTarget();
          stackIn_11_0 = var13;
          return stackIn_11_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_14_0 = var4;
          stackIn_14_1 = new StringBuilder().append("fk.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw AccountServiceResult.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_s = "Invalid Login or Password<br><br>For accounts created after the 24th of November 2010, please use your email address to log in.<br><br>Otherwise please log in with your username.";
        field_r = "Password: ";
    }
}
