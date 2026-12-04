/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BattleResultsMenu extends GameMenuScreen {
    static int[] field_j;
    private BitmapFont field_g;
    static IntrusiveNodeHashTable field_h;
    static int[] field_i;
    static String[] field_k;

    final void updateMenu(int param0) {
        int var3 = 0;
        CreatureActor[] var2;
        CreatureActor var4;
        int var5;
        var5 = BachelorFridge.field_y;
        if (!PasswordEmailWarningState.isTutorialAdvanceUnblocked(true)) {
          ClearPendingPetAttackEffect.updateTutorialAndBattleResults(61);
        }
        if (EmailValidationError.field_a != null) {
          var2 = EmailValidationError.field_a;
          for (var3 = 0; var2.length > var3; var3++) {
            var4 = var2[var3];
            if (var4 != null) {
              var4.field_f.advanceAnimation(11);
            }
          }
        }
        super.updateMenu(param0);
    }

    final int getButtonLeft(int param0, boolean param1) {
        int var3;
        if (!param1) {
          this.drawMatchAwardColumns(-126);
        }
        var3 = param0;
        if (0 == var3) {
          return 260;
        }
        if (var3 == 1) {
          return 475;
        }
        throw new IllegalArgumentException();
    }

    final int getButtonRight(int param0, int param1) {
        int var3;
        int var4;
        var4 = BachelorFridge.field_y;
        if (param1 != 40) {
          return -36;
        }
        var3 = param0;
        if (var3 == 0) {
          return 450;
        }
        if (var3 != 1) {
          throw new IllegalArgumentException();
        }
        return 600;
    }

    final int getButtonTop(int param0, byte param1) {
        if (param1 > -38) {
          return -58;
        }
        return 418;
    }

    private final void drawMatchAwardColumns(int param0) {
        int var9 = 0;
        int var16 = 0;
        int stackIn_7_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        String var10;
        int var11;
        int var12;
        int var13;
        int var14;
        String var15;
        int var17;
        int var5Lifetime1;
        var17 = BachelorFridge.field_y;
        if (param0 != 1) {
          this.drawMatchAwardColumns(-74);
        }
        var2 = LobbyConnectionMessages.field_o.length;
        var3 = LobbySpectateAndArchiveState.field_j.field_h.playerCount;
        var4 = 40;
        var5 = 110;
        var6 = 14;
        var7 = 9 * var6 + 6;
        var8 = 560 / var3;
        for (var9 = 0; var3 > var9; var9++) {
          var10 = LobbySpectateAndArchiveState.field_j.field_h.field_y[var9];
          var11 = 16777215;
          var12 = 8947848;
          var5Lifetime1 = 110;
          stackIn_7_0 = ((1 & var9) != 0) ? 24 : 40;
          var13 = stackIn_7_0;
          SoftwareRasterizer.fillRectangleAlpha(var4, -var6 + var5Lifetime1, var8, 2 * var6 + var7, 0, var13);
          this.field_g.drawCentred(var10, var8 / 2 + var4, var5Lifetime1, var11, -1);
          var14 = 1;
          var15 = "";
          for (var16 = 0; var16 < var2; var16++) {
            if (~this.findAwardWinner((byte) 54, var16) == ~var9) {
              if (var14 == 0) {
                var15 = var15 + ", ";
              } else {
                var14 = 0;
              }
              var15 = var15 + LobbyConnectionMessages.field_o[var16];
            }
          }
          if (var14 != 0) {
            var15 = PendingFoodItemCount.field_j;
          }
          var5Lifetime1 += 20;
          SoftwareRasterizer.setClip(var4, var5Lifetime1, var8 + var4, var7 + var5Lifetime1);
          this.field_g.drawParagraph(var15, var4 + 5, var5Lifetime1, -10 + var8, var7, var12, -1, 1, 0, var6);
          var4 = var4 + var8;
          SoftwareRasterizer.resetClip();
        }
    }

    final int getButtonHeight(int param0, int param1) {
        int var3 = -2 % ((-64 - param0) / 38);
        return 40;
    }

    public BattleResultsMenu() {
        super(3);
        this.field_g = (BitmapFont) ((Object) TileCaptureFlash.field_g);
    }

    private final Sprite getResultsButtonIcon(int param0, byte param1) {
        if (param1 != 96) {
          BattleResultsMenu.clearStaticReferences((byte) 68);
        }
        return param0 == 0 ? FoodShopPanel.field_g : BattleScreen.field_F;
    }

    final boolean isMenuButtonEnabled(int param0, int param1) {
        if (param1 != 19950) {
          this.field_g = (BitmapFont) null;
        }
        if (!LobbySpectateAndArchiveState.field_j.field_e.field_a &&
          param0 == 0) {
          return false;
        }
        if (null != UiComponent.field_fb) {
          if (param0 != 0) {
            return true;
          }
          return false;
        }
        return true;
    }

    private final void drawResultCreaturePortraits(int param0) {
        int var2;
        int var3;
        int var4;
        var4 = BachelorFridge.field_y;
        var2 = param0;
        var3 = 0;
        while (EmailValidationError.field_a.length > var2) {
          if (null != EmailValidationError.field_a[var2]) {
            EmailValidationError.field_a[var2].field_f.drawCreature(false, false, 2048, 2048, 0, -115, 256, (640 - DraggableWidgetContainer.field_F * 80 >> 1) + (80 * var3 - 30), 250);
            var3++;
          }
          var2++;
        }
    }

    final void drawMenuButton(boolean param0, int param1, int param2) {
        Sprite var11 = this.getResultsButtonIcon(param1, (byte) 96);
        int var5 = this.canUseMenuButton(param1, 26891) ? 1 : 0;
        String var6 = this.getMenuButtonLabel(false, BufferedSocket.field_b[this.field_b][param1]);
        PalettedBitmapFont var7 = EmbossOperator.field_n;
        int var8 = var5 != 0 ? !param0 ? 9 : 10 : 8;
        if (param2 != 0) {
          field_k = (String[]) null;
        }
        int var9 = this.getButtonLeft(param1, true) + this.getButtonRight(param1, param2 + 40) >> 1;
        int var10 = this.getButtonTop(param1, (byte) -48) + (this.getButtonHeight(-123, param1) >> 1);
        if (var5 == 0) {
          var11.drawTransparentWithIntensity(var9 - (var11.field_n >> 1), var10 - 22, 128);
        } else {
          var11.draw(var9 - (var11.field_n >> 1), var10 - 22);
        }
        ((BitmapFont) ((Object) var7)).drawCentred(var6, var9, 6 + var10, var8, -1);
    }

    final void drawMenu(int param0) {
        Sprite discarded$0 = null;
        String var2 = null;
        int var3 = BachelorFridge.field_y;
        if (null != ReportRulesAndMenuArtworkState.field_m) {
          ReportRulesAndMenuArtworkState.field_m.drawOpaque(0, 0);
        }
        SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 0, 128);
        ByteStorage.field_e.draw(-5, 0);
        if (param0 != 9) {
          discarded$0 = this.getResultsButtonIcon(23, (byte) -91);
        }
        SoftwareRasterizer.fillRoundedRectangleAlpha(40, 60, 560, 215, 20, 0, 80);
        SoftwareRasterizer.fillRoundedRectangleAlpha(40, 295, 560, 95, 20, 0, 80);
        if (FridgeFoodTutorialLesson.field_m) {
          var2 = BasicMoveDefinition.field_m;
        } else {
          if (null != NameSuggestionsPanel.field_G) {
            var2 = FridgeRoutePlanner.substituteIndexedPlaceholders(true, new String[]{NameSuggestionsPanel.field_G}, MeshFaceNormal.field_d);
          } else {
            var2 = LobbyChatHistoryState.field_n;
          }
        }
        InsanoSauceEvent.drawCenteredBoardCaption(var2, 40, 16760896, true, 320, false);
        this.drawMatchAwardColumns(1);
        if (null != EmailValidationError.field_a) {
          this.drawResultCreaturePortraits(0);
        }
        this.drawEnabledMenuButtons(true);
        if (!PasswordEmailWarningState.isTutorialAdvanceUnblocked(true)) {
          DiveBomberAnimation.drawCurrentTutorialHighlights(true);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_i = null;
        if (param0 != -39) {
          BattleResultsMenu.clearStaticReferences((byte) 31);
        }
        field_h = null;
        field_k = null;
        field_j = null;
    }

    private final int findAwardWinner(byte param0, int param1) {
        int var6 = 0;
        int var3;
        int var4;
        int var5;
        int var7;
        var7 = BachelorFridge.field_y;
        var3 = 0;
        var4 = -1;
        var5 = LobbySpectateAndArchiveState.field_j.field_h.playerCount;
        if (param0 <= 35) {
          return -83;
        }
        for (var6 = 0; var6 < var5; var6++) {
          if (var3 < LobbySpectateAndArchiveState.field_j.field_h.field_H[var6].getStat(param1, (byte) 68)) {
            var4 = var6;
            var3 = LobbySpectateAndArchiveState.field_j.field_h.field_H[var6].getStat(param1, (byte) 68);
          } else {
            if (var3 == LobbySpectateAndArchiveState.field_j.field_h.field_H[var6].getStat(param1, (byte) 68)) {
              var4 = -2;
            }
          }
        }
        return var4;
    }

    final void onMenuExit(int param0) {
        ReportRulesAndMenuArtworkState.field_m = null;
        super.onMenuExit(param0);
    }

    static {
        field_k = new String[]{"Loading text", "Lade Text", "Chargement du texte", "Carregando textos", "Tekst laden", "Cargando texto"};
        field_i = new int[8192];
    }
}
