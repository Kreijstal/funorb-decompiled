/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhraseRepository {
    static int field_c;
    private Archive field_e;
    static String field_a;
    static QuickChatParameterType field_d;
    static String[] field_b;
    private Archive field_g;
    private WeightedObjectCache field_f;

    final QuickChatPhrase getQuickChatPhrase(boolean param0, int param1) {
        byte[] var4 = null;
        QuickChatPhrase var3 = (QuickChatPhrase) (this.field_f.getCachedValue((long)param1, -24469));
        if (var3 != null) {
          return var3;
        }
        if (32768 > param1) {
          var4 = this.field_g.getFile(1, 116, param1);
        } else {
          var4 = this.field_e.getFile(1, 19, 32767 & param1);
        }
        QuickChatPhrase var5 = new QuickChatPhrase();
        if (var4 != null) {
          var5.decodeQuickChatPhrase(new PacketBuffer(var4), param0);
        }
        if (!param0) {
          field_a = (String) null;
          if (32768 <= param1) {
            var5.markRelatedPhrasesAsGlobal(-12);
            this.field_f.putUnitWeightValue((byte) -3, var5, (long)param1);
            return var5;
          }
          this.field_f.putUnitWeightValue((byte) -3, var5, (long)param1);
          return var5;
        }
        if (32768 > param1) {
          this.field_f.putUnitWeightValue((byte) -3, var5, (long)param1);
          return var5;
        }
        var5.markRelatedPhrasesAsGlobal(-12);
        this.field_f.putUnitWeightValue((byte) -3, var5, (long)param1);
        return var5;
    }

    final static String getSaveResultsLoginPrompt(boolean param0, byte param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param2) {
          var4 += 4;
          if (param0) {
            var4 += 2;
          }
          if (param3) {
            var4++;
          }
          if (param1 > 97) {
            return LoginMethodPreference.field_e[var4];
          }
          return (String) null;
        }
        if (param0) {
          var4 += 2;
        }
        if (param3) {
          var4++;
        }
        if (param1 > 97) {
          return LoginMethodPreference.field_e[var4];
        }
        return (String) null;
    }

    public static void clearStaticReferences(int param0) {
        field_b = null;
        field_a = null;
        int var1 = 41 / ((44 - param0) / 57);
        field_d = null;
    }

    final static void showRegistrationForm(int param0) {
        int var1 = -1 / ((36 - param0) / 61);
        MissionDebriefLabels.field_b = new AccountRegistrationPanel();
        HighscoreAndMembershipAssets.field_f.replaceContent(MissionDebriefLabels.field_b, -100);
    }

    private QuickChatPhraseRepository() throws Throwable {
        throw new Error();
    }

    static {
        field_b = new String[]{"£3.20", "€4.25", "US$ 5.00", "Can$ 4.95", "Aus$ 6.50", "Krn 29.95", "", "Rp 160", "Rng 17.95", "NZ$ 7.95", "SG$ 6.95", "Krn 44.95", "R$ 7,00"};
        field_c = 100;
        field_d = new QuickChatParameterType(9, 0, 4, 1);
    }

    /* Full JVM integer arguments; original narrow signature preserved. */
    final static String getSaveResultsLoginPromptWithIntGuard(boolean param0, int param1, boolean param2, boolean param3) {
        int var4 = 0;
        if (param2) {
          var4 += 4;
          if (param0) {
            var4 += 2;
          }
          if (param3) {
            var4++;
          }
          if (param1 > 97) {
            return LoginMethodPreference.field_e[var4];
          }
          return (String) null;
        }
        if (param0) {
          var4 += 2;
        }
        if (param3) {
          var4++;
        }
        if (param1 > 97) {
          return LoginMethodPreference.field_e[var4];
        }
        return (String) null;
    }
}
