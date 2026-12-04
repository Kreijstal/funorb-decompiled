/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MembershipBenefitsMenu extends FrontendMenu {
    static ResourceArchive field_k;
    static String field_e;
    private MainMenu field_f;
    static String field_i;
    static SpatialSoundEffect field_g;
    static int field_h;
    static String field_j;

    public static void clearStaticReferences(byte param0) {
        field_k = null;
        field_e = null;
        field_j = null;
        if (param0 == 100) {
          field_i = null;
          field_g = null;
          return;
        }
        field_g = (SpatialSoundEffect) null;
        field_i = null;
        field_g = null;
    }

    final static void checkAppletUsernameParameter(java.applet.Applet param0, byte param1) {
        String var2 = null;
        RuntimeException var2_ref = null;
        CharSequence var3 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 126) {
            MembershipBenefitsMenu.clearStaticReferences((byte) -62);
          }
          var2 = param0.getParameter("username");
          if (var2 != null) {
            var3 = (CharSequence) ((Object) var2);
            if (StandardContentDialog.encodeBase37AccountName((byte) -29, var3) != 0L) {
              return;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2_ref = decompiledCaughtException;
          stackIn_8_0 = var2_ref;
          stackIn_8_1 = new StringBuilder().append("rb.C(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    MembershipBenefitsMenu(MainMenu param0, boolean param1) {
        super(0);
        try {
          this.field_f = param0;
          MarkedValueWidgetRenderer.initializeMembershipPreviewSelection(0, param1);
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "rb.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final void drawMenu(int param0) {
        RgbSprite var3;
        if (null != EditableTextField.field_L) {
          boolean decompiledFrameRemainder0 = true;
          if (!LoginPacketSupport.field_c) {
            if (!EditableTextField.field_L.tryLoadGroupByName(param0 ^ -20410, "benefits")) {
              if (!ArchiveNetworkClient.field_o &&
                EditableTextField.field_L.tryLoadGroupByName(param0 ^ -20410, "screenshots")) {
                IsaacRandom.setMembershipPreviewScreenshots(6437, FullscreenNoticeType.loadNamedRgbSprites(-1, "screenshots", "screenshots", EditableTextField.field_L));
                ArchiveNetworkClient.field_o = true;
                SecondaryIntrusiveHashTable.resetFrameTimingHistory(127);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              IntrusiveDeque.setMembershipBannerArtwork(0, ArchiveRequest.loadNamedRgbSprite("main", EditableTextField.field_L, param0 + 2, "benefits"), LabeledWidgetContainer.field_G);
              QuickChatParameterType.configureMembershipPreviewLayout(ArchiveRequest.loadNamedRgbSprite("crystal", EditableTextField.field_L, 10, "benefits"), -2, 17, 10, 107, 71, 40, 2500, (byte) 113);
              var3 = new RgbSprite(CachedArchiveSource.field_m.field_n / 3 + 6, 6 + CachedArchiveSource.field_m.field_o / 3);
              var3.bindAsRenderTarget();
              CachedArchiveSource.field_m.drawDownscaledAreaAveraged(3, 3, CachedArchiveSource.field_m.field_n / 3, CachedArchiveSource.field_m.field_o / 3);
              MusicPatch.field_o.setAsRasterTarget(6945);
              RankingTableRequest.expandSpriteOutline(3, var3.field_o, 0, var3.field_n, var3, -126, 1, 0);
              TextHotspotBounds.setMembershipPreviewBackdrop(param0 ^ -12, var3);
              LoginPacketSupport.field_c = true;
              SecondaryIntrusiveHashTable.resetFrameTimingHistory(107);
            }
          }
          if ((decompiledFrameRemainder0) && (!ArchiveNetworkClient.field_o &&
            EditableTextField.field_L.tryLoadGroupByName(param0 ^ -20410, "screenshots"))) {
            IsaacRandom.setMembershipPreviewScreenshots(6437, FullscreenNoticeType.loadNamedRgbSprites(-1, "screenshots", "screenshots", EditableTextField.field_L));
            ArchiveNetworkClient.field_o = true;
            SecondaryIntrusiveHashTable.resetFrameTimingHistory(127);
          }
          if (LoginPacketSupport.field_c &&
            ArchiveNetworkClient.field_o) {
            EditableTextField.field_L = null;
          }
        }
        this.field_f.drawMenu(param0);
        if (this.field_f.field_f != 0) {
          return;
        }
        MembershipBenefitsScreen.drawMembershipBenefitsScreen(-79);
    }

    final boolean handleMenuAction(int param0) {
        if (param0 < 99) {
          return true;
        }
        return false;
    }

    final void updateMenu(boolean param0) {
        int var2;
        this.field_f.decreaseBackgroundFade(-1);
        if (0 != this.field_f.field_f) {
          if (!param0) {
            return;
          }
          this.handleMenuAction(96);
          return;
        }
        var2 = LevelSelectionMenu.updateMembershipSlides(true, true);
        if (3 == var2) {
          PlayerResultState.exitFullscreenMode(param0);
          StartupLogoAndAccountSupport.openSubscriptionPage(95, FirstTryBonus.getActiveApplet((byte) -20));
        }
        if (var2 == 1) {
          MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_f);
          this.field_f.restoreMenuSelection(false, -13880);
        }
        if (var2 == 2) {
          MouseInputHandler.field_b = (FrontendMenu) ((Object) this.field_f);
          this.field_f.restoreMenuSelection(true, -13880);
        }
        if (!param0) {
          return;
        }
        this.handleMenuAction(96);
        return;
    }

    static {
        field_e = "Bouncy Ball";
        field_i = "... otherwise this crystal will be trapped!";
        field_j = "This is a safe.<br><br>Look for a key. Safes<br>open when you collect a<br>matching key. The safes<br>usually contain crystals,<br>so you'll probably need to open them to complete the level.";
    }
}
