/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WidgetStyleLayer {
    private int field_j;
    static Sprite field_b;
    private int field_g;
    Sprite field_e;
    private int field_f;
    static AccountRequestState field_a;
    static int field_c;
    Sprite[] field_k;
    private int field_h;
    private boolean field_d;
    private int field_i;

    final WidgetStyleLayer setFrameSprites(byte param0, Sprite[] param1) {
        RuntimeException var3 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 > -20) {
            this.field_f = 116;
          }
          this.field_k = param1;
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_6_0 = var3;
          stackIn_6_1 = new StringBuilder().append("gj.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final WidgetStyleLayer setPaintBeforeApplying(boolean param0, int param1) {
        if (param1 != -1) {
          return (WidgetStyleLayer) null;
        }
        this.field_d = param0 ? true : false;
        return this;
    }

    final WidgetStyleLayer setHorizontalContentOffset(int param0, byte param1) {
        this.field_f = param0;
        if (param1 != 118) {
          return (WidgetStyleLayer) null;
        }
        return this;
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != -909082559) {
          return;
        }
        field_a = null;
        field_b = null;
    }

    final WidgetStyleLayer setTextColor(int param0, int param1) {
        if (param0 != -764) {
          return (WidgetStyleLayer) null;
        }
        this.field_i = param1;
        return this;
    }

    final void copyAppearanceTo(WidgetStyleLayer param0, byte param1) {
        param0.field_e = this.field_e;
        if (param1 != 73) {
          return;
        }
        try {
          param0.field_j = this.field_j;
          param0.field_k = this.field_k;
          param0.field_h = this.field_h;
          param0.field_g = this.field_g;
          param0.field_d = this.field_d;
          param0.field_i = this.field_i;
          param0.field_f = this.field_f;
        } catch (RuntimeException runtimeException) {
          throw LocalizedClientText.wrapException((Throwable) ((Object) runtimeException), "gj.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final static void openGameOverlayMenu(int param0, int param1, boolean param2) {
        int stackIn_29_0 = 0;
        int stackIn_32_0 = 0;
        String[] stackIn_39_0 = null;
        int stackIn_39_1 = 0;
        String stackIn_40_2 = null;
        String[] stackIn_44_0 = null;
        int stackIn_44_1 = 0;
        int stackIn_44_2 = 0;
        int stackIn_44_3 = 0;
        String stackIn_47_2 = null;
        int stackIn_88_0 = 0;
        boolean stackIn_89_1 = false;
        int stackIn_112_0 = 0;
        int stackIn_113_1 = 0;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        String[] var4_ref_String__ = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] var10 = null;
        String var11 = null;
        String var12 = null;
        String[] var4_ref_String__Lifetime1;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var6Lifetime1;
        int var8Lifetime1;
        int var3_intLifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var7Lifetime1;
        int var7Lifetime2;
        int var8Lifetime2;
        int var8Lifetime3;
        int var5Lifetime2Lifetime1;
        int var7Lifetime1Lifetime1;
        var9 = TorChallenge.field_F ? 1 : 0;
        try {
          AppletAndFullscreenState.field_c = true;
          RandomAccessCacheFile.field_c = param1;
          if (param0 == ~RandomAccessCacheFile.field_c) {
            var3_int = StatefulWidgetStyle.wrapBalancedText(0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, FullscreenNoticeType.field_c);
            var4 = 3 + var3_int;
            MusicPatchNode.field_s = new int[var4];
            MatchingFieldValidator.field_s = new String[var4];
            for (var5 = 0; var4 > var5; var5++) {
              MusicPatchNode.field_s[var5] = -1;
            }
            ProgressDialog.field_db = new int[2];
            for (var5 = 0; var5 < var3_int; var5++) {
              MatchingFieldValidator.field_s[var5] = NoticeAndArchiveSupport.field_e[var5];
            }
            MatchingFieldValidator.field_s[-3 + var4] = "";
            MatchingFieldValidator.field_s[var4 - 2] = TowerPassageAndCombatState.field_d;
            MusicPatchNode.field_s[-2 + var4] = 0;
            ProgressDialog.field_db[0] = 4;
            MatchingFieldValidator.field_s[-1 + var4] = MusicPatchEnvelope.field_n;
            MusicPatchNode.field_s[-1 + var4] = 1;
            ProgressDialog.field_db[1] = 5;
          } else if (RandomAccessCacheFile.field_c == 1) {
            var3_int = StatefulWidgetStyle.wrapBalancedText(0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, FullscreenNoticeType.field_c);
            var4 = 2 + var3_int;
            MatchingFieldValidator.field_s = new String[var4];
            MusicPatchNode.field_s = new int[var4];
            for (var5 = 0; var4 > var5; var5++) {
              MusicPatchNode.field_s[var5] = -1;
            }
            ProgressDialog.field_db = new int[1];
            for (var5 = 0; var3_int > var5; var5++) {
              MatchingFieldValidator.field_s[var5] = NoticeAndArchiveSupport.field_e[var5];
            }
            MatchingFieldValidator.field_s[var4 - 2] = "";
            MatchingFieldValidator.field_s[-1 + var4] = MusicPatchEnvelope.field_n;
            MusicPatchNode.field_s[var4 - 1] = 0;
            ProgressDialog.field_db[0] = 5;
          } else if (RandomAccessCacheFile.field_c != 2) {
            if (3 == RandomAccessCacheFile.field_c) {
              if (!ArchiveRequest.field_u.privilegedTasksEnabled) {
                var3_int = StatefulWidgetStyle.wrapBalancedText(0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, GameClientBase.field_z);
              } else {
                var3_int = StatefulWidgetStyle.wrapBalancedText(0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, LevelSelectionAndSoundState.field_a);
              }
              var4 = var3_int + 2;
              MatchingFieldValidator.field_s = new String[var4];
              MusicPatchNode.field_s = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                MusicPatchNode.field_s[var5] = -1;
              }
              ProgressDialog.field_db = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                MatchingFieldValidator.field_s[var5] = NoticeAndArchiveSupport.field_e[var5];
              }
              MatchingFieldValidator.field_s[-2 + var4] = "";
              MatchingFieldValidator.field_s[-1 + var4] = MusicPatchEnvelope.field_n;
              MusicPatchNode.field_s[-1 + var4] = 0;
              ProgressDialog.field_db[0] = 5;
            } else if (RandomAccessCacheFile.field_c == 4) {
              var3_int = StatefulWidgetStyle.wrapBalancedText(~param0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, RadialSelectorWidget.field_T);
              var4 = 2 + var3_int;
              MatchingFieldValidator.field_s = new String[var4];
              MusicPatchNode.field_s = new int[var4];
              for (var5 = 0; var5 < var4; var5++) {
                MusicPatchNode.field_s[var5] = -1;
              }
              ProgressDialog.field_db = new int[1];
              for (var5 = 0; var5 < var3_int; var5++) {
                MatchingFieldValidator.field_s[var5] = NoticeAndArchiveSupport.field_e[var5];
              }
              MatchingFieldValidator.field_s[var4 - 2] = "";
              MatchingFieldValidator.field_s[-1 + var4] = MusicPatchEnvelope.field_n;
              MusicPatchNode.field_s[var4 - 1] = 0;
              ProgressDialog.field_db[0] = 5;
            } else {
              if (RandomAccessCacheFile.field_c != 5) {
                throw new IllegalArgumentException();
              }
              var3_int = StatefulWidgetStyle.wrapBalancedText(0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, ClientException.field_d);
              var4 = 3 + var3_int;
              MatchingFieldValidator.field_s = new String[var4];
              MusicPatchNode.field_s = new int[var4];
              for (var5 = 0; var4 > var5; var5++) {
                MusicPatchNode.field_s[var5] = -1;
              }
              ProgressDialog.field_db = new int[2];
              for (var5 = 0; var5 < var3_int; var5++) {
                MatchingFieldValidator.field_s[var5] = NoticeAndArchiveSupport.field_e[var5];
              }
              MatchingFieldValidator.field_s[-3 + var4] = "";
              MatchingFieldValidator.field_s[-2 + var4] = SecondaryNodeDeque.field_g;
              MusicPatchNode.field_s[-2 + var4] = 0;
              ProgressDialog.field_db[0] = 3;
              MatchingFieldValidator.field_s[-1 + var4] = MusicPatchEnvelope.field_n;
              MusicPatchNode.field_s[var4 - 1] = 1;
              ProgressDialog.field_db[1] = 5;
            }
          } else {
            var3_int = StatefulWidgetStyle.wrapBalancedText(0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, 0, MenuFontResources.field_b));
            var4 = -1;
            for (var5 = 0; var5 < var3_int; var5++) {
              if (!"<%0>".equals(NoticeAndArchiveSupport.field_e[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            HighscoreSubmission.field_n = new String[var4];
            ArrayBlockSupport.copyObjectRange(NoticeAndArchiveSupport.field_e, 0, HighscoreSubmission.field_n, 0, var4);
            FrameTimer.field_c = new String[-1 + (var3_int - var4)];
            ArrayBlockSupport.copyObjectRange(NoticeAndArchiveSupport.field_e, var4 + 1, FrameTimer.field_c, 0, -var4 + var3_int - 1);
            var3_int = StatefulWidgetStyle.wrapBalancedText(~param0, BenefitsAndVictoryAssets.field_c, NoticeAndArchiveSupport.field_e, AccountAndRankingSupport.field_b, ArchiveLoadRequirement.substituteIndexedPlaceholders(new String[]{"<br><%0><br>"}, 0, BufferedSocket.field_q));
            var4 = -1;
            for (var5 = 0; var3_int > var5; var5++) {
              if (!"<%0>".equals(NoticeAndArchiveSupport.field_e[var5])) {
                continue;
              }
              var4 = var5;
              break;
            }
            if (var4 == -1) {
              throw new IllegalStateException();
            }
            PointerAndTowerProjectionSupport.field_c = new String[var4];
            ArrayBlockSupport.copyObjectRange(NoticeAndArchiveSupport.field_e, 0, PointerAndTowerProjectionSupport.field_c, 0, var4);
            TextLineMetrics.field_b = new String[-1 + (-var4 + var3_int)];
            ArrayBlockSupport.copyObjectRange(NoticeAndArchiveSupport.field_e, 1 + var4, TextLineMetrics.field_b, 0, -1 + (-var4 + var3_int));
            if (PointerAndTowerProjectionSupport.field_c.length > HighscoreSubmission.field_n.length) {
              stackIn_29_0 = PointerAndTowerProjectionSupport.field_c.length;
            } else {
              stackIn_29_0 = HighscoreSubmission.field_n.length;
            }
            var5 = stackIn_29_0;
            if (TextLineMetrics.field_b.length > FrameTimer.field_c.length) {
              stackIn_32_0 = TextLineMetrics.field_b.length;
            } else {
              stackIn_32_0 = FrameTimer.field_c.length;
            }
            var6 = stackIn_32_0;
            var7 = 7 + (var5 + var6);
            MatchingFieldValidator.field_s = new String[var7];
            MusicPatchNode.field_s = new int[var7];
            for (var8 = 0; var7 > var8; var8++) {
              MusicPatchNode.field_s[var8] = -1;
            }
            MusicPatchNode.field_s[1] = 0;
            MatchingFieldValidator.field_s[0] = ArchiveProvider.field_c;
            ProgressDialog.field_db = new int[2];
            MatchingFieldValidator.field_s[1] = TextLayoutAndKeySprites.field_a;
            MatchingFieldValidator.field_s[2] = MusicPatch.field_i;
            MatchingFieldValidator.field_s[3] = LogoMeshMaterial.field_c;
            ProgressDialog.field_db[0] = 5;
            MatchingFieldValidator.field_s[4] = ValidationStatusIcon.field_T;
            ProgressDialog.field_db[1] = 2;
            MatchingFieldValidator.field_s[5] = "";
            MusicPatchNode.field_s[3] = 1;
            for (var8Lifetime2 = 0; var5 > var8Lifetime2; var8Lifetime2++) {
              stackIn_39_0 = MatchingFieldValidator.field_s;
              stackIn_39_1 = 6 + var8Lifetime2;
              if (0 > -var5 + (var8Lifetime2 + PointerAndTowerProjectionSupport.field_c.length)) {
                stackIn_40_2 = "";
              } else {
                stackIn_40_2 = PointerAndTowerProjectionSupport.field_c[-var5 + (PointerAndTowerProjectionSupport.field_c.length + var8Lifetime2)];
              }
              stackIn_39_0[stackIn_39_1] = stackIn_40_2;
            }
            MatchingFieldValidator.field_s[6 + var5] = null;
            MusicPatchNode.field_s[var5 + 6] = -2;
            for (var8Lifetime3 = 0; var6 > var8Lifetime3; var8Lifetime3++) {
              stackIn_44_0 = MatchingFieldValidator.field_s;
              stackIn_44_1 = var8Lifetime3 + 7 + var5;
              stackIn_44_2 = ~TextLineMetrics.field_b.length;
              stackIn_44_3 = ~var8Lifetime3;
              if (stackIn_44_2 < stackIn_44_3) {
                stackIn_47_2 = TextLineMetrics.field_b[var8Lifetime3];
              } else {
                stackIn_47_2 = "";
              }
              stackIn_44_0[stackIn_44_1] = stackIn_47_2;
            }
            IterableNodeHashTable.field_e = ClientTimingAndPlayback.correctedCurrentTimeMillis(256);
          }
          DebouncedFieldValidator.field_c.field_b = ProgressDialog.field_db.length;
          var3_intLifetime1 = 0;
          for (var4Lifetime1 = 0; var4Lifetime1 < MatchingFieldValidator.field_s.length; var4Lifetime1++) {
            stackIn_88_0 = -18;
            stackIn_89_1 = !(MusicPatchNode.field_s[var4Lifetime1] < 0);
            var5Lifetime1 = NoticeTextAndSoundState.measureSelectedFontTextWidthWithIntGuard(stackIn_88_0, stackIn_89_1, MatchingFieldValidator.field_s[var4Lifetime1]);
            if (var3_intLifetime1 < var5Lifetime1) {
              var3_intLifetime1 = var5Lifetime1;
            }
          }
          if (RandomAccessCacheFile.field_c == 2) {
            var10 = HighscoreSubmission.field_n;
            var4_ref_String__ = var10;
            for (var5Lifetime2 = 0; var10.length > var5Lifetime2; var5Lifetime2++) {
              var11 = var10[var5Lifetime2];
              var7Lifetime1 = NoticeTextAndSoundState.measureSelectedFontTextWidthWithIntGuard(-18, false, var11);
              if (var7Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1;
              }
            }
            var4_ref_String__Lifetime1 = FrameTimer.field_c;
            for (var5Lifetime2Lifetime1 = 0; var4_ref_String__Lifetime1.length > var5Lifetime2Lifetime1; var5Lifetime2Lifetime1++) {
              var12 = var4_ref_String__Lifetime1[var5Lifetime2Lifetime1];
              var7Lifetime1Lifetime1 = NoticeTextAndSoundState.measureSelectedFontTextWidthWithIntGuard(-18, false, var12);
              if (var7Lifetime1Lifetime1 > var3_intLifetime1) {
                var3_intLifetime1 = var7Lifetime1Lifetime1;
              }
            }
          }
          LevelEntity.field_R = AccountRegistrationPanel.field_ab - (var3_intLifetime1 >> 1);
          TowerAndBossState.field_c = DebouncedFieldValidator.field_c.field_b * (HuffmanAndNoticeSupport.field_a + RadialSelectorWidget.field_Y << 1);
          LoopingSoundAndInputSupport.field_a = -(var3_intLifetime1 >> 1) + (var3_intLifetime1 + AccountRegistrationPanel.field_ab);
          for (var4Lifetime2 = 0; MatchingFieldValidator.field_s.length > var4Lifetime2; var4Lifetime2++) {
            stackIn_112_0 = TowerAndBossState.field_c;
            if (MusicPatchNode.field_s[var4Lifetime2] >= 0) {
              stackIn_113_1 = IntrusiveDeque.field_f;
            } else {
              stackIn_113_1 = OverlayLayoutState.field_e;
            }
            TowerAndBossState.field_c = stackIn_112_0 + stackIn_113_1;
          }
          FrameTimer.field_e = -(TowerAndBossState.field_c >> 1) + DualLinkNodeDeque.field_c;
          ArchiveLoadProgress.field_h = new int[MatchingFieldValidator.field_s.length][];
          var4Lifetime3 = 0;
          var5Lifetime3 = FrameTimer.field_e;
          while (MatchingFieldValidator.field_s.length > var4Lifetime3) {
            var6Lifetime1 = MusicPatchNode.field_s[var4Lifetime3];
            if (0 > var6Lifetime1) {
              var5Lifetime3 = var5Lifetime3 + OverlayLayoutState.field_e;
            } else {
              var7Lifetime2 = NoticeTextAndSoundState.measureSelectedFontTextWidthWithIntGuard(-18, true, MatchingFieldValidator.field_s[var4Lifetime3]);
              var5Lifetime3 = var5Lifetime3 + RadialSelectorWidget.field_Y;
              var8Lifetime1 = -(var7Lifetime2 >> 1) + AccountRegistrationPanel.field_ab;
              ArchiveLoadProgress.field_h[var4Lifetime3] = new int[4];
              ArchiveLoadProgress.field_h[var4Lifetime3][0] = var8Lifetime1 - ArchiveLoadRequirement.field_i;
              ArchiveLoadProgress.field_h[var4Lifetime3][1] = var5Lifetime3;
              ArchiveLoadProgress.field_h[var4Lifetime3][2] = (ArchiveLoadRequirement.field_i << 1) + var7Lifetime2;
              var5Lifetime3 = var5Lifetime3 + (RadialSelectorWidget.field_Y + (HuffmanAndNoticeSupport.field_a << 1) + IntrusiveDeque.field_f);
              ArchiveLoadProgress.field_h[var4Lifetime3][3] = IntrusiveDeque.field_f + (HuffmanAndNoticeSupport.field_a << 1);
            }
            var4Lifetime3++;
          }
          if (2 == RandomAccessCacheFile.field_c) {
            DebouncedFieldValidator.field_c.initializeSelection((byte) -86, param2, -1, -1);
          } else {
            DebouncedFieldValidator.field_c.initializeSelection((byte) 13, param2, 0, IntrusiveNodeHashTable.findNoticeOptionAtPoint(MarkedSliderRenderer.field_d, ConfirmedEmailAvailabilityValidator.field_u, -36));
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          throw LocalizedClientText.wrapException((Throwable) ((Object) var3), "gj.M(" + param0 + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void drawWidgetAppearance(int param0, UiComponent param1, int param2, StatefulWidgetStyle param3, byte param4) {
        BitmapFont stackIn_20_0 = null;
        String stackIn_20_1 = null;
        int stackIn_21_2 = 0;
        int stackIn_23_2 = 0;
        int stackIn_24_3 = 0;
        int stackIn_26_3;
        int stackIn_26_4;
        int stackIn_26_5;
        int stackIn_26_6;
        int stackIn_26_7;
        int stackIn_27_8;
        RuntimeException stackIn_31_0 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        StringBuilder stackIn_34_1 = null;
        String stackIn_35_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var6_int = 0;
        String var6 = null;
        RuntimeException var6_ref = null;
        int var7 = 0;
        try {
          GzipDecoder.drawNineSlice(this.field_k, param1.field_l, param1.field_p, (byte) 95, param1.field_i + param0, param1.field_m + param2);
          if (null != this.field_e) {
            var6_int = param2 + param1.field_m + this.field_f;
            var7 = param1.field_i + (param0 + this.field_h);
            if (param3.field_e == 1) {
              var6_int = var6_int + (param1.field_p - this.field_e.fullWidth) / 2;
            }
            if (param3.field_i == 1) {
              var7 = var7 + (param1.field_l - this.field_e.fullHeight) / 2;
            }
            if (param3.field_e == 2) {
              var6_int = var6_int + (param1.field_p - this.field_e.fullWidth);
            }
            if (param3.field_i == 2) {
              var7 = var7 + (param1.field_l - this.field_e.fullHeight);
            }
            this.field_e.drawTransparent(var6_int, var7);
          }
          var6 = param3.resolveDisplayText(param1, -6782);
          if (param4 != 44) {
            this.setTextColor(-104, 43);
          }
          if (var6 != null &&
            param3.field_g != null &&
            this.field_i >= 0) {
            stackIn_20_0 = param3.field_g;
            stackIn_20_1 = var6;
            if (this.field_f == -2147483648) {
              stackIn_21_2 = 0;
            } else {
              stackIn_21_2 = this.field_f;
            }
            stackIn_23_2 = stackIn_21_2 + (param3.field_r + (param1.field_m + param2));
            if (this.field_h != -2147483648) {
              stackIn_24_3 = this.field_h;
            } else {
              stackIn_24_3 = 0;
            }
            stackIn_26_3 = stackIn_24_3 + param1.field_i + (param0 + param3.field_a);
            stackIn_26_4 = -param3.field_p - param3.field_r + param1.field_p;
            stackIn_26_5 = param1.field_l - param3.field_a - param3.field_b;
            stackIn_26_6 = this.field_i;
            stackIn_26_7 = this.field_g;
            if (this.field_j != -2147483648) {
              stackIn_27_8 = this.field_j;
            } else {
              stackIn_27_8 = 256;
            }
            ((BitmapFont) (Object) stackIn_20_0).drawParagraphAlpha(stackIn_20_1, stackIn_23_2, stackIn_26_3, stackIn_26_4, stackIn_26_5, stackIn_26_6, stackIn_26_7, stackIn_27_8, param3.field_e, param3.field_i, param3.field_n);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6_ref = decompiledCaughtException;
          stackIn_31_0 = var6_ref;
          stackIn_31_1 = new StringBuilder().append("gj.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          stackIn_34_1 = ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_35_2 = "null";
          } else {
            stackIn_35_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_31_0), ((StringBuilder) (Object) stackIn_34_1).append(stackIn_35_2).append(',').append(param4).append(')').toString());
        }
    }

    final static String formatPageCounter(int param0, byte param1, int param2) {
        if (param1 != -123) {
          field_c = 114;
        }
        return param2 + "/" + param0;
    }

    final WidgetStyleLayer setTextShadowColor(int param0, byte param1) {
        this.field_g = param0;
        int var3 = 89 % ((param1 - 48) / 54);
        return this;
    }

    final void applyAppearanceOverrides(int param0, WidgetStyleLayer param1, StatefulWidgetStyle param2, int param3, int param4, UiComponent param5) {
        RuntimeException stackIn_25_0 = null;
        StringBuilder stackIn_25_1 = null;
        String stackIn_26_2 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        StringBuilder stackIn_31_1 = null;
        String stackIn_32_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var7 = null;
        try {
          if (this.field_d) {
            param1.drawWidgetAppearance(param4, param5, param0, param2, (byte) 44);
            param1.resetAppearance(param3 ^ -15012);
          }
          if (this.field_f != -2147483648) {
            param1.field_f = this.field_f;
          }
          if (this.field_g >= -1) {
            param1.field_g = this.field_g;
          }
          if (-2147483648 != this.field_h) {
            param1.field_h = this.field_h;
          }
          if (this.field_j != -2147483648) {
            param1.field_j = this.field_j;
          }
          if (null != this.field_e) {
            param1.field_e = this.field_e;
          }
          if (this.field_i >= param3) {
            param1.field_i = this.field_i;
          }
          if (null != this.field_k) {
            param1.field_k = this.field_k;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_25_0 = var7;
          stackIn_25_1 = new StringBuilder().append("gj.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_26_2 = "null";
          } else {
            stackIn_26_2 = "{...}";
          }
          stackIn_28_1 = ((StringBuilder) (Object) stackIn_25_1).append(stackIn_26_2).append(',');
          if (param2 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          stackIn_31_1 = ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param3).append(',').append(param4).append(',');
          if (param5 == null) {
            stackIn_32_2 = "null";
          } else {
            stackIn_32_2 = "{...}";
          }
          throw LocalizedClientText.wrapException((Throwable) ((Object) stackIn_25_0), ((StringBuilder) (Object) stackIn_31_1).append(stackIn_32_2).append(')').toString());
        }
    }

    final WidgetStyleLayer setVerticalContentOffset(int param0, int param1) {
        if (param1 != 0) {
          return (WidgetStyleLayer) null;
        }
        this.field_h = param0;
        return this;
    }

    final void resetAppearance(int param0) {
        this.field_i = 0;
        this.field_e = null;
        this.field_g = -1;
        this.field_h = 0;
        this.field_j = 256;
        if (param0 != 15011) {
          return;
        }
        this.field_k = null;
        this.field_f = 0;
    }

    WidgetStyleLayer() {
        this.field_j = -2147483648;
        this.field_f = -2147483648;
        this.field_g = -2;
        this.field_e = null;
        this.field_k = null;
        this.field_d = false;
        this.field_h = -2147483648;
        this.field_i = -2;
    }

    static {
    }
}
