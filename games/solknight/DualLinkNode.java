/*
 * Decompiled by CFR-JS 0.4.0.
 */
class DualLinkNode extends IntrusiveNode {
    static String field_j;
    long secondaryKey;
    static int field_h;
    DualLinkNode secondaryNext;
    DualLinkNode secondaryPrevious;

    final static WidgetThemeDefinition getSharedWidgetTheme(boolean param0) {
        if (param0) {
          field_j = (String) null;
        }
        if (null == SharedWidgetThemeAndValidationText.field_b) {
          SharedWidgetThemeAndValidationText.field_b = new WidgetThemeDefinition();
          SharedWidgetThemeAndValidationText.field_b.initializeDefaultWidgetTheme(87, NameSuggestionsPanel.field_G);
          SharedWidgetThemeAndValidationText.field_b.field_n = 2763306;
          SharedWidgetThemeAndValidationText.field_b.field_f = 14;
          SharedWidgetThemeAndValidationText.field_b.field_b = 7697781;
          SharedWidgetThemeAndValidationText.field_b.field_d = 5;
          SharedWidgetThemeAndValidationText.field_b.field_e = 0;
          SharedWidgetThemeAndValidationText.field_b.field_j = 6;
          SharedWidgetThemeAndValidationText.field_b.field_q = 4;
          SharedWidgetThemeAndValidationText.field_b.field_k = SecondaryNodeHashTable.field_g;
        }
        return SharedWidgetThemeAndValidationText.field_b;
    }

    final void unlinkSecondary(int obfuscationGuard) {
        if (obfuscationGuard != 97) {
          this.secondaryKey = 11L;
        }
        if (null == this.secondaryNext) {
          return;
        }
        this.secondaryNext.secondaryPrevious = this.secondaryPrevious;
        this.secondaryPrevious.secondaryNext = this.secondaryNext;
        this.secondaryPrevious = null;
        this.secondaryNext = null;
    }

    final static boolean isAsciiLetter(char param0, boolean param1) {
        boolean stackIn_10_0 = false;
        if (param1) {
          field_h = 22;
        }
        stackIn_10_0 = ((!(param0 < 65) &&
          !(param0 > 90)) ||
          (!(97 > param0) &&
          !(param0 > 122)));
        return stackIn_10_0;
    }

    final static boolean rankingEntryPrecedes(int param0, int param1, boolean param2, int param3) {
        int var4;
        int var5;
        if (param2) {
          if (IntHashTable.field_c[param0] < IntHashTable.field_c[param3]) {
            return true;
          }
          if (IntHashTable.field_c[param3] < IntHashTable.field_c[param0]) {
            return false;
          }
          if (SoundLoadingAndRankingState.field_a[param0] < SoundLoadingAndRankingState.field_a[param3]) {
            return true;
          }
          if (SoundLoadingAndRankingState.field_a[param3] < SoundLoadingAndRankingState.field_a[param0]) {
            return false;
          }
        } else {
          if (SoundLoadingAndRankingState.field_a[param0] < SoundLoadingAndRankingState.field_a[param3]) {
            return true;
          }
          if (SoundLoadingAndRankingState.field_a[param0] > SoundLoadingAndRankingState.field_a[param3]) {
            return false;
          }
          if (IntHashTable.field_c[param0] < IntHashTable.field_c[param3]) {
            return true;
          }
          if (IntHashTable.field_c[param3] < IntHashTable.field_c[param0]) {
            return false;
          }
        }
        var4 = ScoreRowAndAchievementSprites.field_a[param0] + ResizableModalDialog.field_M[param0] + ComboAndScoreRowState.field_n[param0];
        var5 = ScoreRowAndAchievementSprites.field_a[param3] + ResizableModalDialog.field_M[param3] + ComboAndScoreRowState.field_n[param3];
        if (var4 < var5) {
          return true;
        }
        if (param1 != -66) {
          field_j = (String) null;
        }
        if (var4 > var5) {
          return false;
        }
        return !(param0 >= param3);
    }

    final static boolean arePendingReflectionChecksReady(int param0) {
        AccountResponseAndMenuMessages var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        AccountResponseAndMenuMessages var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = SolKnight.field_L ? 1 : 0;
        try {
          var4 = (AccountResponseAndMenuMessages) (DisplayNameSelectionPanel.field_E.beginBackward((byte) 51));
          var1 = var4;
          if (var1 == null) {
            return false;
          }
          var2 = 0;
          if (param0 != 7697781) {
            return true;
          }
          while (var2 < var1.field_h) {
            if (null != var4.field_k[var2] &&
              var4.field_k[var2].status == 0) {
              return false;
            }
            if (var4.field_s[var2] != null &&
              var4.field_s[var2].status == 0) {
              return false;
            }
            var2++;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw MusicPatch.wrapClientException((Throwable) ((Object) var1_ref), "ec.DA(" + param0 + ')');
        }
    }

    final static boolean isDecimalInteger(int param0, CharSequence param1) {
        RuntimeException var2 = null;
        boolean stackIn_3_0 = false;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 != 30418) {
            field_j = (String) null;
          }
          stackIn_3_0 = AsteroidSpritesAndRegistrationHints.canParseIntInRadix(-913, true, param1, 10);
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("ec.IA(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    protected DualLinkNode() {
    }

    public static void clearSharedNodeText(int param0) {
        if (param0 != -1) {
          DualLinkNode.arePendingReflectionChecksReady(-35);
        }
        field_j = null;
    }

    static {
    }
}
