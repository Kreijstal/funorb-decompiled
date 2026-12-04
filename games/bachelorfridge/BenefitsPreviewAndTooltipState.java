/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class BenefitsPreviewAndTooltipState {
    final static void drawBenefitsScreenshotPreview(int param0) {
        RuntimeException decompiledCaughtException = null;
        Sprite var1 = null;
        RuntimeException var1_ref = null;
        int var2_int = 0;
        Object var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var6 = null;
        Sprite var7 = null;
        Sprite var8 = null;
        int var3Lifetime1;
        var4 = BachelorFridge.field_y;
        try {
          SoftwareRasterizer.drawRectangle(243, 197, 369, 143, 16777215);
          SoftwareRasterizer.fillRectangle(244, 198, 367, 141, 0);
          if (null == AccountNameSuggestionsAndClanText.field_f) {
            if (null != MidiNoteMask.field_f) {
              MidiNoteMask.field_f.drawParagraph(LobbyPlayerEntry.field_Ab, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
            return;
          }
          var6 = AccountNameSuggestionsAndClanText.field_f[FirstBattleTutorialLesson.field_l];
          var1 = var6;
          if (param0 < 124) {
            BenefitsPreviewAndTooltipState.resetTooltipState((byte) -87);
          }
          if (var6 != null) {
            var6.draw(245, 199);
          } else {
            if (null != MidiNoteMask.field_f) {
              MidiNoteMask.field_f.drawParagraph(LobbyPlayerEntry.field_Ab, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
          }
          if (DreamsAnimation.field_A < LoginPanel.field_E) {
            var7 = AccountNameSuggestionsAndClanText.field_f[ReportRulesAndMenuArtworkState.field_n];
            if (var7 != null) {
              var2_int = (60 + var7.field_n) * DreamsAnimation.field_A / LoginPanel.field_E;
              var3 = var2_int - 30;
              if (!ResetSpecial.field_p) {
                EliminateBattleTeamChange.drawSpriteWithHorizontalOpacityGradient((byte) 123, 199, -256 * var3 / 30, var7, (-var3 + var7.field_n) * 256 / 30, 245);
              } else {
                EliminateBattleTeamChange.drawSpriteWithHorizontalOpacityGradient((byte) -57, 199, 256 * (var7.field_n - var3) / 30, var7, -256 * var3 / 30, 245);
              }
            }
          }
          if (null == MidiNoteMask.field_f) {
            return;
          }
          var2 = null;
          var5 = 0;
          var3Lifetime1 = var5;
          while (AccountNameSuggestionsAndClanText.field_f.length > var5) {
            var8 = AccountNameSuggestionsAndClanText.field_f[var5];
            if (var8 != null && (365 != var8.field_n ||
              139 != var8.field_o)) {
              if (var2 != null) {
                var2 = (String) (var2) + ", " + var5;
              } else {
                var2 = Integer.toString(var5);
              }
            }
            var5++;
          }
          if (var2 == null) {
            return;
          }
          MidiNoteMask.field_f.drawParagraph("Screenshot(s) " + (String) (var2) + " is/are the wrong size! Should be " + 365 + "<times>" + 139, 245, 199, 365, 139, 16737843, 0, 1, 1, 0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw VerticalGradientOperator.wrapException((Throwable) ((Object) var1_ref), "va.A(" + param0 + ')');
        }
    }

    final static void resetTooltipState(byte param0) {
        LoginCredentialsAndAppletState.field_g = null;
        SuperSpeedEvent.field_s = -1;
        if (param0 < 7) {
          return;
        }
        IntrusiveDeque.field_b = -1;
        AnimatedSpriteParticle.field_r = false;
        MoveEvent.field_o = 0;
    }

    static {
    }
}
