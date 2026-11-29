/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MusicPatchNode extends IntrusiveNode {
    static String field_x;
    static String field_q;
    int field_i;
    int field_w;
    int field_t;
    int field_y;
    int field_D;
    MusicPatch field_B;
    static int[] field_E;
    int field_o;
    int field_v;
    static volatile int field_z;
    int field_h;
    int field_l;
    MusicPatchEnvelope field_m;
    int field_j;
    int field_r;
    int field_s;
    PcmSampleStream field_k;
    static long field_n;
    int field_u;
    PcmSample field_F;
    int field_C;
    int field_G;
    int field_p;
    int field_A;

    public static void clearStaticReferences(int param0) {
        field_x = null;
        field_E = null;
        if (param0 > -26) {
          field_x = (String) null;
        }
        field_q = null;
    }

    final static void setTooltipPointerAnchor(byte param0, int param1, int param2) {
        BrowserCookieSupport.field_a = param1;
        BufferedSocket.field_k = param2;
        if (param0 > -110) {
          MusicPatchNode.clearStaticReferences(-18);
        }
    }

    final static void drawClientNoticeContents(int param0) {
        int var3 = 0;
        int stackIn_19_0 = 0;
        int stackIn_22_0 = 0;
        String stackIn_28_0 = null;
        String stackIn_34_0 = null;
        int stackIn_39_0 = 0;
        boolean stackIn_40_1 = false;
        NineSliceFrame stackIn_45_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        long var3_long = 0L;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        int var7Lifetime1;
        int var8Lifetime1;
        var10 = Terraphoenix.field_V;
        try {
          var1_int = CampaignDataRequest.field_m;
          var2 = 0;
          if (2 == MissionDebriefLabels.field_e) {
            var3_long = -DropTargetWidgetContainer.field_I + BrowserCookieSupport.correctedCurrentTimeMillis(1000);
            var2 = (int)((10999L - var3_long) / 1000L);
            if (var2 < 0) {
              var2 = 0;
            }
          }
          if (param0 != -1) {
            MusicPatchNode.drawClientNoticeContents(-70);
          }
          for (var3 = 0; var3 < HighscoreFilterAndRanking.field_d.length; var3++) {
            var4 = RadialSelectorRenderer.field_a[var3];
            if (var4 < 0) {
              var5 = AccountRegistrationPanel.field_P;
            } else {
              if (ClientNoticeSelectionState.field_i.field_h != var4) {
                var5 = InteractiveWidget.field_I;
              } else {
                var5 = ValidatedTextField.field_cb;
              }
            }
            var6 = HighscoreFilterAndRanking.field_d[var3];
            if (MissionDebriefLabels.field_e == 2 &&
              var2 == 1) {
              if (AccountNameAvailabilityValidator.field_r.length >= ArchiveIndex.field_c.length) {
                stackIn_19_0 = AccountNameAvailabilityValidator.field_r.length;
              } else {
                stackIn_19_0 = ArchiveIndex.field_c.length;
              }
              var7 = stackIn_19_0;
              if (CheckboxHighlightRenderer.field_c.length < TextValidationResult.field_d.length) {
                stackIn_22_0 = TextValidationResult.field_d.length;
              } else {
                stackIn_22_0 = CheckboxHighlightRenderer.field_c.length;
              }
              var8 = stackIn_22_0;
              if (6 <= var3 &&
                var3 < 6 + var7) {
                if (0 <= -var7 + (AccountNameAvailabilityValidator.field_r.length + var3 - 6)) {
                  stackIn_28_0 = AccountNameAvailabilityValidator.field_r[-var7 + AccountNameAvailabilityValidator.field_r.length + var3 - 6];
                } else {
                  stackIn_28_0 = "";
                }
                var6 = stackIn_28_0;
              }
              if (var3 >= 7 + var7 &&
                var8 + var7 + 7 > var3) {
                if (var3 - 7 - var7 < CheckboxHighlightRenderer.field_c.length) {
                  stackIn_34_0 = CheckboxHighlightRenderer.field_c[-7 + (var3 - var7)];
                } else {
                  stackIn_34_0 = "";
                }
                var6 = stackIn_34_0;
              }
            }
            if (-2 == var4) {
              var6 = Integer.toString(var2);
            }
            stackIn_39_0 = 87;
            stackIn_40_1 = !(var4 < 0);
            var7Lifetime1 = ArchiveLoadRequirement.measureSelectedFontTextWidthWithIntGuard(stackIn_39_0, stackIn_40_1, var6);
            var8Lifetime1 = -(var7Lifetime1 >> 1) + HighscoreQuery.field_r;
            if (var4 >= 0) {
              if (var4 == ClientNoticeSelectionState.field_i.field_h) {
                stackIn_45_0 = HuffmanDecoder.field_c;
              } else {
                stackIn_45_0 = ViewportSizingController.field_q;
              }
              var9 = stackIn_45_0;
              var1_int = var1_int + FullscreenStatusDialog.field_ab;
              if (var9 != null) {
                var9.drawFrame(var7Lifetime1 + (BattleIndicator.field_j << 1), var8Lifetime1 - BattleIndicator.field_j, StartupMeshRenderer.field_d + (ChatMessage.field_b << 1), 0, var1_int);
              }
              var1_int = var1_int + ChatMessage.field_b;
            }
            if (0 > var4) {
              SoundCache.field_h.drawString(var6, var8Lifetime1, DebouncedFieldValidator.field_a + var1_int, var5, -1);
              var1_int = var1_int + DelegatingCanvas.field_b;
            } else {
              WeightedObjectCache.field_a.drawString(var6, var8Lifetime1, var1_int + TooltipTheme.field_a, var5, -1);
              var1_int = var1_int + (FullscreenStatusDialog.field_ab + ChatMessage.field_b + StartupMeshRenderer.field_d);
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "sh.A(" + param0 + ')');
        }
    }

    final void releaseReferences(byte param0) {
        this.field_F = null;
        this.field_m = null;
        this.field_k = null;
        this.field_B = null;
        if (param0 >= -107) {
          MusicPatchNode.clearStaticReferences(-17);
        }
    }

    MusicPatchNode() {
    }

    static {
        field_q = "Account created successfully!";
        field_z = 0;
        field_E = new int[192];
        field_x = "This game has been updated! Please reload this page.";
    }
}
