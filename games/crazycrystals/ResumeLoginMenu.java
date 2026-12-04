/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResumeLoginMenu extends FrontendMenu {
    private HighscoreCategoryMenu field_i;
    private boolean field_h;
    private int field_j;
    private boolean field_g;
    private boolean field_e;
    private MainMenu field_f;
    static String field_k;

    public static void clearStaticReferences(boolean param0) {
        field_k = null;
        if (param0) {
          ResumeLoginMenu.clearStaticReferences(false);
        }
    }

    final void drawMenu(int param0) {
        boolean stackIn_3_0 = false;
        boolean stackIn_6_1 = false;
        boolean stackIn_9_0 = false;
        boolean stackIn_12_1 = false;
        boolean stackIn_15_0 = false;
        int stackIn_17_1 = 0;
        boolean stackIn_17_2 = false;
        boolean stackIn_18_3 = false;
        String var3;
        String var4;
        String var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        String var11;
        int var7Lifetime1;
        int var7Lifetime2;
        this.field_f.drawMenu(8);
        var11 = ArchiveIndex.field_o;
        stackIn_3_0 = (InteractiveWidget.field_y != 0);
        stackIn_6_1 = (null == this.field_i) ? false : true;
        var3 = ArchivedSpriteDecoder.getSaveResultsPromptMessage(stackIn_3_0, stackIn_6_1, true, 12184);
        stackIn_9_0 = (InteractiveWidget.field_y != 0);
        stackIn_12_1 = (null == this.field_i) ? false : true;
        var4 = SaveResultsAndMembershipSupport.getSaveResultsAlternativePrompt(stackIn_9_0, stackIn_12_1, true, (byte) -69);
        stackIn_15_0 = (InteractiveWidget.field_y != 0);
        stackIn_17_1 = 0;
        stackIn_17_2 = true;
        stackIn_18_3 = (this.field_i == null) ? false : true;
        var5 = NineSliceFrame.getLoginRequiredPromptLine(stackIn_15_0, stackIn_17_1, stackIn_17_2, stackIn_18_3);
        var6 = FriendlyFirePenalty.field_l.stringWidth(var11);
        var7 = FriendlyFirePenalty.field_l.stringWidth(var3);
        if (var7 > var6) {
          var6 = var7;
        }
        var7Lifetime1 = FriendlyFirePenalty.field_l.stringWidth(var4);
        if (var6 < var7Lifetime1) {
          var6 = var7Lifetime1;
        }
        var7Lifetime2 = FriendlyFirePenalty.field_l.stringWidth(var5);
        if (var6 < var7Lifetime2) {
          var6 = var7Lifetime2;
        }
        var8 = -(var6 / 2) + 290;
        var9 = 640 - var8;
        var10 = var8 + this.field_j * (-var8 + var9) * this.field_j / 400;
        IndexedSpriteState.drawTranslucentMenuBackdrop(var8, PasswordValidator.field_o, 110, 260, (byte) -71, -var8 + var10);
        SoftwareRasterizer.fillRectangleAlpha(var8 + param0, 118, var10 - var8 - 16, 244, 0, 192);
        if (0 != this.field_f.field_f) {
          return;
        }
        if (this.field_j != 20) {
          return;
        }
        FriendlyFirePenalty.field_l.drawCentred(var11, 320, 150, 16760896, -1);
        FriendlyFirePenalty.field_l.drawCentred(var3, 320, 170, 16760896, -1);
        FriendlyFirePenalty.field_l.drawCentred(var4, 320, 275, 16760896, -1);
        FriendlyFirePenalty.field_l.drawCentred(var5, 320, 340, 16760896, -1);
        super.drawMenu(param0 ^ 0);
    }

    final boolean handleMenuAction(int param0) {
        if (0 == this.field_b.field_c &&
          this.field_b.isClickOrConfirmRequested(true)) {
          this.field_e = true;
          return true;
        }
        if (1 == this.field_b.field_c &&
          this.field_b.isClickOrConfirmRequested(true)) {
          this.field_g = true;
          return true;
        }
        if (param0 > 99) {
          return false;
        }
        this.handleMenuAction(77);
        return false;
    }

    final void updateMenu(boolean param0) {
        int var3;
        var3 = CrazyCrystals.field_B;
        if (this.field_g) {
          if (this.field_j > 0) {
            this.field_j = this.field_j - 1;
          }
          if (0 == this.field_j) {
            Cp1252AndClientTiming.clearLocalProgressAndPendingScores((byte) -85);
            MouseInputHandler.field_b = (FrontendMenu) ((Object) new MembershipBenefitsMenu(this.field_f, this.field_b.field_i));
          }
          return;
        }
        if (!this.field_e) {
          if (this.field_j < 20) {
            this.field_j = this.field_j + 1;
          }
          this.field_f.decreaseBackgroundFade(-1);
          super.updateMenu(param0);
          return;
        }
        if (this.field_j > 0) {
          this.field_j = this.field_j - 1;
        }
        this.field_f.increaseBackgroundFade(2, 40, 180);
        if (this.field_f.field_f < 40) {
          return;
        }
        if (!this.field_h) {
          AccountDialogActions.openOfflineLoginAtStage(0);
          this.field_b.resetPointerSelection(-1, true, -1);
          this.field_h = true;
        } else {
          this.field_e = false;
          this.field_h = false;
          if (CampaignAndOfflineSupport.isOfflinePlayActive(-56)) {
            if (this.field_j < 20) {
              this.field_j = this.field_j + 1;
            }
            this.field_f.decreaseBackgroundFade(-1);
            super.updateMenu(param0);
          } else {
            EmailLoginCredentials.flushQueuedScoreAchievementAndProgressUpdates((byte) -12);
            if (null != this.field_i) {
              this.field_i.buildHighScoreCategoryMenu(136);
            }
            if (InteractiveWidget.field_y != 0) {
              MouseInputHandler.field_b = (FrontendMenu) ((Object) new GuestAccountMenu(this.field_i, this.field_f, true));
            } else {
              if (null != this.field_i) {
                this.field_i.buildHighScoreCategoryMenu(136);
                MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_i);
              } else {
                if (0 == DelayedIncomingPacket.field_l) {
                  MouseInputHandler.field_b = (FrontendMenu) ((Object) new MembershipBenefitsMenu(this.field_f, true));
                } else {
                  MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_f);
                  this.field_f.restoreMenuSelection(this.field_b.field_i, -13880);
                }
              }
            }
          }
        }
    }

    ResumeLoginMenu(HighscoreCategoryMenu param0, MainMenu param1) {
        super(2);
        try {
          this.field_i = param0;
          this.field_f = param1;
          this.field_d = new MenuControl[2];
          this.field_b.field_c = -1;
          this.field_d[0] = (MenuControl) ((Object) new TextMenuButton(320, 190, AccountServiceResult.field_a, 2));
          this.field_d[1] = (MenuControl) ((Object) new TextMenuButton(320, 295, StyledWidgetRenderer.field_y, 2));
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "nc.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_k = "Resume Game";
    }
}
