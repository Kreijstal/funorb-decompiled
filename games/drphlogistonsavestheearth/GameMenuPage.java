/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameMenuPage {
    private int field_a;
    MenuSelectionInput field_e;
    private int field_c;
    static long field_b;
    static IndexedSprite[] field_f;
    static int[] field_h;
    private int field_g;
    static IndexedSprite[] field_d;

    private final void drawLevelSelectPage(int param0) {
        int var3 = 0;
        int var4 = 0;
        int var2;
        int var5;
        int var6;
        int var7;
        int var8;
        var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = (int)(Math.exp((double)(-Base37TextSupport.field_b) / 25.0) * -400.0);
        AccountRegistrationPanel.field_O.drawOpaque(0, var2 / 2 + 200);
        this.drawMenuBackgroundGlows(200 + var2 / 2, param0 ^ -66);
        MouseWheelInput.field_f.drawWithIndexedSkipRuns(0, 200 + var2 / 2);
        this.drawMenuHeaderAndPanel(DropTargetWidgetContainer.field_L, 220, var2, -50);
        DialogMessagePane.drawExpandingMenuPanel(NodeHashTableIterator.field_e, 75, Base37TextSupport.field_b, false, 380);
        for (var3 = 0; var3 < 3; var3++) {
          for (var4 = 0; var4 < 3; var4++) {
            var5 = 40 + var4 * 70;
            var6 = var3 * 70 + 122 + var2;
            var7 = 3 * var3 + var4;
            if (var7 >= 3 &&
              CheckboxPainter.field_g <= 0) {
              AccountAndArchiveServices.field_a.drawOpaque(var5, var6);
            } else {
              if (var7 > LevelProjectile.field_D) {
                MembershipTextResources.field_f.drawOpaque(var5, var6);
              } else {
                AccountLoginSupport.field_e[var7].drawOpaque(var5, var6);
              }
            }
          }
        }
        ScriptFontResources.field_b.drawParagraph(MouseInput.field_f, 285, -ScriptFontResources.field_b.field_x + 122 + (var2 + 64), 200, 140, 0, -1, param0, 0, ScriptFontResources.field_b.field_x);
    }

    private final void drawAlternateActIntroSequence(byte param0) {
        int var3 = 0;
        int[] var2;
        int var4;
        int var5;
        int var6;
        int var7;
        int[] var8;
        int[] var9;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 < 22) {
          field_f = (IndexedSprite[]) null;
        }
        var9 = new int[AccountRegistrationPanel.field_W.length];
        var8 = var9;
        var2 = var8;
        for (var3 = -1 + AccountRegistrationPanel.field_W.length; var3 >= 0; var3--) {
          var4 = DefaultTextWidgetRenderer.field_n[LoginMethod.field_a.levelNumber][var3];
          var5 = ProgressQuery.field_o[LoginMethod.field_a.levelNumber][var3];
          if (GameMenuLayout.field_d > var4) {
            var2[var3] = -var4 + GameMenuLayout.field_d;
          }
          if (var5 < GameMenuLayout.field_d) {
            var2[var3] = 100 - (GameMenuLayout.field_d - var5);
          }
          if (var9[var3] >= 0) {
            if (100 < var9[var3]) {
              var9[var3] = 100;
            }
          } else {
            var9[var3] = 0;
          }
          var6 = (int)(2.55 * (double)var9[var3]);
          if (0 < var6) {
            AccountRegistrationPanel.field_W[var3].drawAlpha(-50 + var9[var3] / 2, var9[var3] / 2 - 50, var6);
            ScriptFontResources.field_b.drawParagraph(GzipDecompressor.field_a[LoginMethod.field_a.levelNumber][var3], 225, WidgetStyleLayer.field_f[LoginMethod.field_a.levelNumber][var3], 405, 640, var6 * 65793, -1, 0, 0, ScriptFontResources.field_b.field_x);
          }
        }
    }

    private final void drawMenuHeaderAndPanel(IndexedSprite param0, int param1, int param2, int param3) {
        int var5_int = 0;
        int var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          TitleScreenResources.field_h.draw(0, param2);
          param0.draw(0, param2);
          if (param3 != -50) {
            this.drawLevelHighscoresPage((byte) 68);
          }
          SoftwareRasterizer.fillRectangle(17, 116 + param2, 606, param1, 16249576);
          SoftwareRasterizer.drawVerticalLine(16, param2 + 116, param1, 0);
          for (var5_int = 0; 4 > var5_int; var5_int++) {
            SoftwareRasterizer.drawVerticalLine(623 + var5_int, param2 + 116, param1, 0);
          }
          SoftwareRasterizer.setClip(0, param1 + (116 + param2), 640, 480);
          TitleScreenResources.field_h.draw(0, param2 + param1);
          SoftwareRasterizer.resetClip();
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "ld.F(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ')');
        }
    }

    private final void drawFirstActIntroSequence(int param0) {
        int var3 = 0;
        int[] var2;
        int var4;
        int var5;
        int var6;
        int var7;
        int[] var8;
        int[] var9;
        int[] var10;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var10 = new int[LevelDefinition.field_g.length];
        var9 = var10;
        var8 = var9;
        var2 = var8;
        for (var3 = LevelDefinition.field_g.length + param0; var3 >= 0; var3--) {
          var4 = DefaultTextWidgetRenderer.field_n[LoginMethod.field_a.levelNumber][var3];
          var5 = ProgressQuery.field_o[LoginMethod.field_a.levelNumber][var3];
          if (var4 < GameMenuLayout.field_d) {
            var8[var3] = -var4 + GameMenuLayout.field_d;
          }
          if (var5 < GameMenuLayout.field_d) {
            var10 = var9;
            var8[var3] = 100 - GameMenuLayout.field_d + var5;
          }
          var10 = var9;
          if (0 > var10[var3]) {
            var10[var3] = 0;
          } else {
            if (var10[var3] > 100) {
              var10[var3] = 100;
            }
          }
          var6 = (int)((double)var10[var3] * 2.55);
          if (var6 > 0) {
            LevelDefinition.field_g[var3].drawAlpha(-50 + var10[var3] / 2, var10[var3] / 2 - 50, var6);
            ScriptFontResources.field_b.drawParagraph(GzipDecompressor.field_a[LoginMethod.field_a.levelNumber][var3], 225, WidgetStyleLayer.field_f[LoginMethod.field_a.levelNumber][var3], 405, 640, var6 * 65793, -1, 0, 0, ScriptFontResources.field_b.field_x);
          }
        }
        if (DefaultTextWidgetRenderer.field_n[LoginMethod.field_a.levelNumber][7] < GameMenuLayout.field_d &&
          ProgressQuery.field_o[LoginMethod.field_a.levelNumber][7] > GameMenuLayout.field_d) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, 640, 480, 16777215, 255 - (int)(2.5 * (double)var10[7]));
        }
    }

    private final int getMenuOptionRight(int param0, byte param1) {
        if (param1 < 15) {
          return -37;
        }
        int var3 = GameMenuLayout.field_j[this.field_c][param0];
        if (this.field_c == 2) {
          return this.getMenuOptionLeft(param0, true) + ScriptFontResources.field_b.stringWidth(SocialContact.field_ob[var3]);
        }
        if (10 == this.field_c &&
          GameMenuLayout.field_j[this.field_c][param0] != 5 &&
          13 != GameMenuLayout.field_j[this.field_c][param0]) {
          return 70 + this.getMenuOptionLeft(param0, true);
        }
        return GameMenuLayout.field_i[this.field_c];
    }

    private final int getMenuOptionLeft(int param0, boolean param1) {
        int var3;
        int var4;
        int var5;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (!param1) {
          field_f = (IndexedSprite[]) null;
        }
        var3 = GameMenuLayout.field_j[this.field_c][param0];
        if (this.field_c == 2 &&
          !GuestSessionSupport.isGuestSession(0)) {
          if (param0 >= 3) {
            return 320 - ScriptFontResources.field_b.stringWidth(SocialContact.field_ob[var3]) / 2;
          }
          return 140 * (param0 - 1) + 320 - ScriptFontResources.field_b.stringWidth(SocialContact.field_ob[var3]) / 2;
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_c == 10 &&
          var3 != 5) {
          var4 = var3;
          if (var4 != 26 &&
            var4 != 29 &&
            var4 != 32) {
            if ((27 != var4 &&
              var4 != 30 &&
              var4 != 33) &&
              (decompiledFrameRemainder0 = (var4 == 28 ||
              var4 == 31 ||
              var4 == 34))) {
              return 180;
            }
            if (decompiledFrameRemainder0) {
              return 110;
            }
          }
          if (decompiledFrameRemainder0) {
            return 40;
          }
        }
        return GameMenuLayout.field_b[this.field_c];
    }

    private final void drawSingleActIntroSlide(boolean param0, IndexedSprite[] param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_18_0 = null;
        StringBuilder stackIn_18_1 = null;
        String stackIn_19_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        int var5 = 0;
        int var6 = 0;
        try {
          if (param0) {
            return;
          }
          var3_int = 255;
          var4 = LevelImpactEffect.field_g[LoginMethod.field_a.levelNumber];
          if (GameMenuLayout.field_d < 100) {
            var3_int = (int)(2.55 * (double)GameMenuLayout.field_d);
          } else {
            if (-GameMenuLayout.field_d + var4 < 100) {
              var3_int = (int)(2.55 * (double)(-GameMenuLayout.field_d + var4));
            }
          }
          if (var3_int < 0) {
            var3_int = 0;
          }
          var5 = GameMenuLayout.field_d / 2 - 50;
          if (0 < var5) {
            var5 = 0;
          }
          var6 = -GameMenuLayout.field_d + 100;
          if (var6 < 0) {
            var6 = 0;
          }
          param1[0].drawAlpha(var5, var6, var3_int);
          ScriptFontResources.field_b.drawParagraph(GzipDecompressor.field_a[LoginMethod.field_a.levelNumber][0], 225, WidgetStyleLayer.field_f[LoginMethod.field_a.levelNumber][0], 405, 640, var3_int * 65793, -1, 0, 0, ScriptFontResources.field_b.field_x);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_18_0 = var3;
          stackIn_18_1 = new StringBuilder().append("ld.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_19_2 = "null";
          } else {
            stackIn_19_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_18_0), ((StringBuilder) (Object) stackIn_18_1).append(stackIn_19_2).append(')').toString());
        }
    }

    private final int getMenuOptionHeight(int param0, byte param1) {
        if (param1 != -59) {
          return -123;
        }
        if (this.field_c == 10 &&
          GameMenuLayout.field_j[this.field_c][param0] != 5) {
          return 70;
        }
        return 30;
    }

    private final void returnToMainMenuOrMembershipPage(int param0, boolean param1) {
        int var3;
        boolean decompiledFrameRemainder0 = true;
        IterableNodeHashTable.field_d = 0;
        var3 = -111 % ((18 - param0) / 61);
        if (ProxyAuthenticationRequiredException.field_c &&
          CheckboxPainter.field_g <= 0 && (this.field_c == 2 ||
          this.field_c == 4 ||
          9 == this.field_c)) {
          ProxyAuthenticationRequiredException.field_c = false;
          RasterStateSnapshot.switchGameMenuPage(-95, param1, 11);
          decompiledFrameRemainder0 = false;
        }
        else {
          RasterStateSnapshot.switchGameMenuPage(-74, param1, 0);
        }

    }

    private final void drawActTransitionBackground(int param0) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var3Lifetime1;
        var5 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = -122 / ((param0 + 76) / 50);
        if (8 == LoginMethod.field_a.levelNumber) {
          ByteArrayPoolSupport.switchMusicTrack(-1, true, TrackedSoundEffect.field_l);
        }
        var3 = 0;
        if (GouraudRasterizer.field_d != this.field_c) {
          var3Lifetime1 = -1 + LoginMethod.field_a.levelNumber;
        } else {
          var3Lifetime1 = LoginMethod.field_a.levelNumber;
        }
        if (ActCompletionArtwork.field_d[var3Lifetime1] == null) {
          if (LoginMethod.field_a.levelNumber != 8) {
            SpriteGeometry.advanceToNextLevel(-8372);
          }
        } else {
          if (var3Lifetime1 == 2 &&
            LoginMethod.field_e == 2) {
            SpriteAndRasterEffects.drawRippledSpriteReflection(DequeCursor.field_h, 360, (double)Base37TextSupport.field_b / 6.0);
            var4 = (int)(Math.exp((double)(-Base37TextSupport.field_b) / 25.0) * -200.0);
            this.drawMenuHeaderAndPanel(GameplayPresentationSupport.field_g, 0, var4, -50);
          } else {
            ActCompletionArtwork.field_d[var3Lifetime1].drawOpaque(0, 0);
            var4 = (int)(Math.exp((double)(-Base37TextSupport.field_b) / 25.0) * -200.0);
            this.drawMenuHeaderAndPanel(GameplayPresentationSupport.field_g, 0, var4, -50);
          }
        }
    }

    private final void advanceActIntroSequence(int param0) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        GameMenuLayout.field_d = GameMenuLayout.field_d + 1;
        var2 = LoginMethod.field_a.levelNumber;
        if (var2 == 0) {
          this.finishFirstLevelIntroIfReady((byte) -114);
        } else {
          if (1 != var2) {
            if (var2 == 2) {
              this.finishStandardLevelIntroIfReady(-9180);
            } else {
              if (var2 == 3) {
                this.finishFourthLevelIntroIfReady(true);
              } else {
                if (var2 == 4) {
                  this.finishStandardLevelIntroIfReady(-9180);
                } else {
                  if (var2 == 5) {
                    this.finishStandardLevelIntroIfReady(-9180);
                  } else {
                    if (var2 != 6) {
                      if (var2 == 7) {
                        this.finishStandardLevelIntroIfReady(-9180);
                      } else {
                        if (var2 == 8) {
                          this.finishStandardLevelIntroIfReady(-9180);
                        }
                      }
                    } else {
                      this.finishSeventhLevelIntroIfReady(119);
                    }
                  }
                }
              }
            }
          } else {
            this.finishStandardLevelIntroIfReady(-9180);
          }
        }
        var2Lifetime1 = 50 % ((24 - param0) / 57);
    }

    final void drawMenuPage(int param0) {
        int discarded$0 = 0;
        boolean stackIn_36_1 = false;
        boolean stackIn_49_1 = false;
        boolean stackIn_50_2 = false;
        int var2;
        int var3;
        int var4;
        var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_c != -1) {
          SoftwareRasterizer.clearRaster();
        }
        if (param0 != -8448) {
          discarded$0 = this.getMenuOptionTop((byte) 16, 0);
        }
        DialPainter.field_f = WidgetStyleLayer.field_b[this.field_c];
        NodeHashTableIterator.field_e = RegistrationAgreementPane.field_O[this.field_c];
        var3 = this.field_c;
        switch (var3) {
          case 0:
            AccountRegistrationPanel.field_O.drawOpaque(0, 0);
            this.drawMenuBackgroundGlows(0, param0 + 8367);
            TitleScreenResources.field_h.draw(0, 0);
            HyperlinkPainter.field_h.drawWithIndexedSkipRuns(-43, 35);
            DialogMessagePane.drawExpandingMenuPanel(NodeHashTableIterator.field_e, 311, Base37TextSupport.field_b, false, 155);
            OutgoingClientTraffic.field_f.draw(0, 0);
            break;
          case 5:
          case 6:
          case 7:
          case 8:
          case 10:
          case 11:
          default:
            if (var3 != 4 &&
              var3 != 9) {
              if (var3 == 5) {
                this.drawLoginRequirementPage(false);
                break;
              }
              if (var3 == 6) {
                this.drawCurrentActIntro((byte) 101);
                break;
              }
              if (var3 == 7) {
                this.drawCurrentActIntro((byte) 101);
                break;
              }
              if (var3 == 8) {
                this.drawActTransitionBackground(-128);
                DialogMessagePane.drawExpandingMenuPanel(NodeHashTableIterator.field_e, 70, Base37TextSupport.field_b, false, 370);
                break;
              }
              if (var3 == 10) {
                this.drawLevelSelectPage(0);
                break;
              }
              if (11 != var3) {
                break;
              }
              AccountRegistrationPanel.field_O.drawOpaque(0, 0);
              this.drawMenuBackgroundGlows(0, -93);
              HyperlinkPainter.field_h.drawWithIndexedSkipRuns(-120, 35);
              HighscoreSubmissionRequest.drawMembershipBenefitsPage(param0 ^ 2947);
              return;
            }
            stackIn_36_1 = (9 == this.field_c);
            this.drawAchievementsPage(stackIn_36_1, (byte) -106);
            break;
          case 3:
            this.drawInstructionsPage(param0 ^ 8331);
            break;
          case 2:
            this.drawLevelHighscoresPage((byte) -74);
            DialogMessagePane.drawExpandingMenuPanel(NodeHashTableIterator.field_e + 20, 80, Base37TextSupport.field_b, false, 375);
            break;
          case 1:
            DequeCursor.field_b.draw(0, 0);
            var2 = 241;
            TitleScreenResources.field_h.draw(0, 0);
            if (GuestSessionSupport.isGuestSession(param0 + 8448) ||
              !(CheckboxPainter.field_g > 0)) {
              var2 -= 30;
            }
            DialogMessagePane.drawExpandingMenuPanel(NodeHashTableIterator.field_e, var2, Base37TextSupport.field_b, false, 190);
            break;
        }
        for (var2 = 0; this.field_e.field_e > var2; var2++) {
          if (this.isMenuOptionAvailable(var2, false)) {
            stackIn_49_1 = true;
            stackIn_50_2 = (this.field_e.field_f == var2);
            this.drawMenuOption(stackIn_49_1, stackIn_50_2, var2);
          }
        }
    }

    private final void finishSeventhLevelIntroIfReady(int param0) {
        if (param0 < 61) {
          IndexedSprite var3 = (IndexedSprite) null;
          this.drawMenuHeaderAndPanel((IndexedSprite) null, 32, 19, -17);
        }
        if (CursorBackedSecondaryDeque.field_d ||
          LevelImpactEffect.field_g[LoginMethod.field_a.levelNumber] < GameMenuLayout.field_d) {
          RasterStateSnapshot.switchGameMenuPage(-80, false, -1);
          GameMenuLayout.field_d = 0;
        }
    }

    private final void drawLoginRequirementPage(boolean param0) {
        boolean stackIn_3_0 = false;
        boolean stackIn_6_1 = false;
        int stackIn_8_2 = 0;
        boolean stackIn_9_3 = false;
        boolean stackIn_16_0 = false;
        boolean stackIn_19_1 = false;
        boolean stackIn_22_2 = false;
        boolean stackIn_25_3 = false;
        int var2;
        BinaryBitmapFont var3;
        String var4;
        String var5;
        String var6;
        int var7;
        String var4Lifetime1;
        var2 = (int)(Math.exp((double)(-Base37TextSupport.field_b) / 25.0) * -400.0);
        var3 = EmailFormatValidator.field_q;
        AccountRegistrationPanel.field_O.drawOpaque(0, var2 / 2 + 200);
        this.drawMenuBackgroundGlows(200 + var2 / 2, -96);
        MouseWheelInput.field_f.drawWithIndexedSkipRuns(0, 200 + var2 / 2);
        this.drawMenuHeaderAndPanel(ClientLookupTables.field_d, 170, var2, -50);
        stackIn_3_0 = (StartupMeshMaterial.field_h != 0);
        stackIn_6_1 = (LoginMethod.field_a.field_H == 0) ? false : true;
        stackIn_8_2 = -125;
        stackIn_9_3 = (LoginMethod.field_a.levelNumber == 0) ? false : true;
        var4 = WhirlpoolHasher.getSaveResultsLoginPrompt(stackIn_3_0, stackIn_6_1, stackIn_8_2, stackIn_9_3);
        if (var4 == null) {
          var4 = ProgressDialog.field_nb[7];
        }
        var5 = BalancedTextWrapper.field_c + " " + var4 + " " + TitleScreenResources.field_i;
        if (param0) {
          return;
        }
        stackIn_16_0 = (0 != StartupMeshMaterial.field_h);
        stackIn_19_1 = (0 == LoginMethod.field_a.levelNumber) ? false : true;
        stackIn_22_2 = (LoginMethod.field_a.field_H == 0) ? false : true;
        stackIn_25_3 = (param0) ? false : true;
        var4Lifetime1 = PendingIndexedRequest.getDiscardResultsPromptSuffix(stackIn_16_0, stackIn_19_1, stackIn_22_2, stackIn_25_3);
        if (var4Lifetime1 == null) {
          var4Lifetime1 = CommonInterfaceResources.field_d[7];
        }
        var6 = "<br><br>" + MembershipBenefitsState.field_e + " " + RegistrationAgreementPane.field_P + " " + var4Lifetime1;
        var3.drawParagraph(var5 + " " + var6, 50, 130 + var2, 540, 480, 0, -1, 1, 0, var3.field_E);
        var7 = NodeHashTableIterator.field_e;
        DialogMessagePane.drawExpandingMenuPanel(var7, 75, Base37TextSupport.field_b, param0, 385);
        return;
    }

    private final int getMenuOptionTop(byte param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_c == 2 &&
          !GuestSessionSupport.isGuestSession(0)) {
          if (param1 < 3) {
            return GameMenuLayout.field_e[this.field_c];
          }
          return GameMenuLayout.field_f[this.field_c] + GameMenuLayout.field_e[this.field_c];
        }
        boolean decompiledFrameRemainder0 = true;
        var3 = GameMenuLayout.field_j[this.field_c][param1];
        if (10 == this.field_c &&
          var3 != 5) {
          var4 = (int)(Math.exp((double)(-Base37TextSupport.field_b) / 25.0) * -400.0);
          var5 = var3;
          if (var5 != 26 &&
            var5 != 27 &&
            var5 != 28) {
            if ((var5 != 29 &&
              30 != var5 &&
              var5 != 31) &&
              (decompiledFrameRemainder0 = (var5 == 32 ||
              var5 == 33 ||
              34 == var5))) {
              return 70 + (var4 + 122 + 70);
            }
            if (decompiledFrameRemainder0) {
              return 70 + var4 + 122;
            }
          }
          if (decompiledFrameRemainder0) {
            return 122 + var4;
          }
        }
        if (param0 >= -62) {
          field_f = (IndexedSprite[]) null;
        }
        return param1 * GameMenuLayout.field_f[this.field_c] + GameMenuLayout.field_e[this.field_c];
    }

    private final void drawCurrentActIntro(byte param0) {
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param0 <= 71) {
          this.field_a = 105;
        }
        var2 = LoginMethod.field_a.levelNumber;
        if (var2 != 0) {
          if (var2 == 1) {
            this.drawSingleActIntroSlide(false, MembershipOfferSupport.field_a);
          } else {
            if (2 == var2) {
              this.drawSingleActIntroSlide(false, ClientException.field_b);
            } else {
              if (3 == var2) {
                this.drawThirdActIntroSequence(true);
              } else {
                if (var2 == 4) {
                  this.drawSingleActIntroSlide(false, BufferedRandomAccessFile.field_p);
                } else {
                  if (5 == var2) {
                    this.drawSingleActIntroSlide(false, ClientFrameQueues.field_b);
                  } else {
                    if (var2 == 6) {
                      this.drawAlternateActIntroSequence((byte) 35);
                    } else {
                      if (var2 != 7) {
                        if (var2 == 8) {
                          this.drawSingleActIntroSlide(false, PunctuationKeyMappings.field_c);
                        }
                      } else {
                        this.drawSingleActIntroSlide(false, TextButtonPainter.field_x);
                      }
                    }
                  }
                }
              }
            }
          }
        } else {
          this.drawFirstActIntroSequence(-1);
        }
    }

    private final void playMenuSelectionSound(int param0) {
        if (param0 != 13) {
          this.finishStandardLevelIntroIfReady(-103);
        }
        StartupProgressState.playPcmSample(false, GameProgressUpdate.field_r[0]);
    }

    private final void handleMenuNavigationKeys(int param0) {
        int stackIn_43_0 = 0;
        int stackIn_46_0 = 0;
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (2 == this.field_c &&
          !GuestSessionSupport.isGuestSession(param0 ^ -97)) {
          if (AchievementArtwork.field_c == 96) {
            if (this.field_e.field_f > 0) {
              if (3 != this.field_e.field_f) {
                this.field_e.selectOption(this.field_e.field_f - 1, 100);
              }
            } else {
              this.field_e.selectOption(2, 100);
            }
          }
          if (97 == AchievementArtwork.field_c) {
            if (2 > this.field_e.field_f) {
              this.field_e.selectOption(1 + this.field_e.field_f, param0 + 197);
            } else {
              if (this.field_e.field_f == 2) {
                this.field_e.selectOption(0, 100);
              }
            }
          }
          if (AchievementArtwork.field_c == 99) {
            if (this.field_e.field_f >= 0 &&
              this.field_e.field_f <= 2) {
              this.field_e.selectOption(3, 100);
            } else {
              this.field_e.selectOption(DisplayNameSupport.field_d, 100);
            }
          }
          if (AchievementArtwork.field_c == 98) {
            if (this.field_e.field_f == 3) {
              this.field_e.selectOption(DisplayNameSupport.field_d, 100);
            } else {
              this.field_e.selectOption(3, 100);
            }
          }
          this.field_e.captureCurrentKey(50);
          return;
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_c != 11) {
          if (this.field_c != 10) {
            this.field_e.handleVerticalNavigation(38);
          } else {
            if (this.field_e.field_f != -1) {
              this.field_e.handleHorizontalNavigation(-1);
              if (0 > this.field_e.field_f) {
                this.field_e.field_f = 0;
              }
              if (GameMenuLayout.field_j[this.field_c].length < this.field_e.field_f) {
                this.field_e.field_f = GameMenuLayout.field_j[this.field_c].length;
              }
              var2 = GameMenuLayout.field_j[this.field_c][this.field_e.field_f];
              stackIn_43_0 = (GuestSessionSupport.isGuestSession(0)) ? 13 : 5;
              var3 = stackIn_43_0;
              stackIn_46_0 = (!GuestSessionSupport.isGuestSession(0)) ? 1 : 0;
              regionExit1: {
                var4 = stackIn_46_0;
                var5 = var2;
                if (var5 == 5) {
                  if (AchievementArtwork.field_c == 98) {
                    this.field_e.field_f = -var4 + (8 + this.field_g);
                  }
                  if (AchievementArtwork.field_c == 99) {
                    if (var3 != var2) {
                      this.field_e.field_f = 1;
                    } else {
                      this.field_e.field_f = this.field_e.field_f + (var4 + (1 + this.field_g));
                    }
                  }
                } else {
                  if (var5 == 13) {
                    if (98 == AchievementArtwork.field_c) {
                      this.field_e.field_f = 0;
                    }
                    if (99 == AchievementArtwork.field_c) {
                      this.field_e.field_f = this.field_e.field_f + (this.field_g + (1 + var4));
                    }
                  } else {
                    regionExit2: {
                      switch (var5) {
                        case 28:
                          break regionExit2;
                        default:
                          if (var5 != 29 &&
                            var5 != 30 &&
                            var5 != 31) {
                            switch (var5) {
                              default:
                                break regionExit1;
                              case 34:
                                break;
                              case 32:
                                this.field_g = 0;
                              case 33:
                                if (var2 == 33) {
                                  this.field_g = 1;
                                }
                                break;
                            }
                            if (AchievementArtwork.field_c == 98) {
                              this.field_e.field_f = this.field_e.field_f - 3;
                            }
                            if (var2 == 34) {
                              this.field_g = 2;
                            }
                            if ((AchievementArtwork.field_c == 99)) {
                              this.field_e.field_f = 0;
                            }
                            break regionExit1;
                          }
                          if (AchievementArtwork.field_c == 98) {
                            this.field_e.field_f = this.field_e.field_f - 3;
                          }
                          if (AchievementArtwork.field_c != 99) {
                            break regionExit1;
                          }
                          this.field_e.field_f = this.field_e.field_f + 3;
                          break regionExit1;
                        case 26:
                          this.field_g = 0;
                        case 27:
                          if (var2 == 27) {
                            this.field_g = 1;
                          }
                          break;
                      }
                    }
                    if (98 == AchievementArtwork.field_c) {
                      this.field_e.field_f = -var4 + 1;
                    }
                    if (var2 == 28) {
                      this.field_g = 2;
                    }
                    if (AchievementArtwork.field_c == 99) {
                      this.field_e.field_f = this.field_e.field_f + 3;
                    }
                  }
                }
              }
              if (this.field_e.field_f <= 0) {
                this.field_e.field_f = this.field_e.field_e;
              }
              if (this.field_e.field_e <= this.field_e.field_f) {
                this.field_e.field_f = 0;
              }
            } else {
              if (98 != AchievementArtwork.field_c &&
                AchievementArtwork.field_c != 96) {
                if ((AchievementArtwork.field_c == 99 ||
                  AchievementArtwork.field_c == 97)) {
                  this.field_e.field_g = false;
                  this.field_e.field_f = 1;
                }
                decompiledFrameRemainder0 = false;
              }
              else {
                this.field_e.field_g = false;
                this.field_e.field_f = 0;
              }
            }
          }
        } else {
          this.field_e.handleHorizontalNavigation(param0 ^ 96);
        }
        if (param0 != -97) {
          this.drawThirdActIntroSequence(true);
        }
    }

    final void initializeMenuPageSelection(boolean param0, byte param1) {
        int var3 = 0;
        if (11 == this.field_c) {
          var3 = -1;
        }
        if (this.field_c == 0 &&
          -1 != this.field_e.field_f) {
          var3 = this.field_e.field_f;
        }
        if (this.field_c == 1 &&
          this.field_e.field_f != -1 &&
          CursorBackedSecondaryDeque.field_f != -1) {
          var3 = this.field_e.field_f;
        }
        if (this.field_c == 3) {
          var3 = 1;
        }
        this.field_e.initializeSelection(var3, this.findMenuOptionAtPointer(ClientPreferencesSupport.field_g, false, ParticleTrail.field_c), param0, 113);
        if (param1 < 83) {
          field_b = -113L;
        }
        TextButtonPainter.field_y = -1;
        if (this.field_c == 11) {
          AppletNavigationSupport.initializeMembershipOfferSelection(param0, 0);
        }
    }

    private final void startSelectedAct(int param0, int param1) {
        ClientFrameQueues.field_a[param1].field_e.field_f = -1;
        if (0 >= CheckboxPainter.field_g &&
          param0 >= 3) {
          RasterStateSnapshot.switchGameMenuPage(-126, true, 11);
        } else {
          LevelActor.field_h = null;
          ClientPreferencesSupport.field_b = null;
          LoginMethod.field_a = new LevelSession(param0);
          SpriteGeometry.advanceToNextLevel(-8372);
        }
    }

    private final void drawInstructionsPage(int param0) {
        int var2;
        int var3;
        int var13;
        int stackIn_3_0 = 0;
        int stackIn_16_0 = 0;
        int var4;
        int var5;
        int var6;
        String var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var11Lifetime1;
        var13 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        AccountRegistrationPanel.field_O.drawOpaque(0, 0);
        MouseWheelInput.field_f.drawWithIndexedSkipRuns(0, 90);
        if (Base37TextSupport.field_b >= 100) {
          stackIn_3_0 = 100;
        } else {
          stackIn_3_0 = Base37TextSupport.field_b;
        }
        var3 = stackIn_3_0;
        if (LevelProjectile.field_b == 0) {
          var2 = 0;
        } else {
          if (LevelProjectile.field_b != 1) {
            var2 = -240 + (int)(Math.cos((double)(var3 + 100) * 0.031415926535897934) * -240.0);
          } else {
            var2 = (int)(-240.0 * Math.cos((double)var3 * 0.031415926535897934)) - 240;
          }
        }
        var2 = var2 + ProgressQuery.field_r;
        this.drawMenuHeaderAndPanel(StartupProgressState.field_g, 701, var2, -50);
        var4 = var2 + 125;
        var5 = 198;
        var6 = (31 + ScriptFontResources.field_b.field_x) / 2;
        AwtRasterBuffer.field_c.draw(50, var4);
        ScriptFontResources.field_b.drawString(StripedProgressWidget.field_O, var5, var4 + var6, 4210752, -1);
        SoftwareRasterizer.drawHorizontalLineAlpha(50, var4 + 33, 540, 0, 25);
        var4 += 40;
        GameMenuLayout.field_h.draw(50, var4);
        AccountRequestState.field_d.draw(83, var4);
        UsernameLoginCredentials.field_k.draw(116, var4);
        ArchiveRequest.field_D.draw(149, var4);
        ScriptFontResources.field_b.drawString(StatefulWidgetStyle.field_w, var5, var6 + var4, 4210752, -1);
        SoftwareRasterizer.drawHorizontalLineAlpha(50, var4 + 33, 540, 0, 25);
        var4 += 40;
        if (param0 >= -9) {
          this.drawLoginRequirementPage(false);
        }
        PendingIndexedRequest.field_h.draw(50, var4);
        ScriptFontResources.field_b.drawString(LevelDefinition.field_a, var5, var4 + var6, 4210752, -1);
        SoftwareRasterizer.drawHorizontalLineAlpha(50, var4 + 33, 540, 0, 25);
        var4 += 40;
        ViewportSizingController.field_c.draw(50, var4);
        ScriptFontResources.field_b.drawString(SocketConnector.field_c, var5, var4 + var6, 4210752, -1);
        SoftwareRasterizer.drawHorizontalLineAlpha(50, var4 + 33, 540, 0, 25);
        var4 += 56;
        PendingReflectionCheck.field_s.draw(50, var4);
        DelimiterTextSupport.field_b.draw(83, var4 - 16);
        TextHotspotBounds.field_l.draw(83, 17 + var4);
        SingleChildWidgetContainer.field_D.draw(116, var4);
        ScriptFontResources.field_b.drawString(TickMarkSliderPainter.field_c, var5, var4 + var6, 4210752, -1);
        var7 = AchievementArtwork.field_e[0];
        var8 = 480 + (30 + var2);
        var9 = 50;
        var10 = 60 + var8;
        MusicPatchEnvelope.field_b.draw(var9, var10);
        var9 += 34;
        ConnectionTimingSupport.field_x.draw(var9, var10);
        var9 += 34;
        NodeHashTableIterator.field_d.draw(var9, var10);
        var9 += 102;
        PacketBuffer.field_k.draw(var9, var10);
        var9 += 34;
        MenuLabelResources.field_a.draw(var9, var10);
        var9 += 34;
        Cp1252TextSupport.field_e.draw(var9, var10);
        var9 += 68;
        for (var11 = 0; var11 < 5; var11++) {
          var9 += 34;
          MultiplierPickupSprites.field_a[var11].draw(var9, var10);
        }
        var11Lifetime1 = (int)((double)EmailFormatValidator.field_q.field_x * 14.5);
        EmailFormatValidator.field_q.drawParagraph(var7, 50, var8, 540, var11Lifetime1, 0, 16777215, 0, 0, EmailFormatValidator.field_q.field_x);
        SoftwareRasterizer.drawRectangleOutline(40, var8, 560, var11Lifetime1, 1);
        if (0 == LevelProjectile.field_b) {
          stackIn_16_0 = Base37TextSupport.field_b;
        } else {
          stackIn_16_0 = 56;
        }
        var12 = stackIn_16_0;
        DialogMessagePane.drawExpandingMenuPanel(56, 80, var12, false, -10 + GameMenuLayout.field_e[this.field_c]);
    }

    private final void resetMenuPointerSelection(boolean param0, int param1) {
        this.field_e.resetPointerSelection(this.findMenuOptionAtPointer(ClientPreferencesSupport.field_g, false, ParticleTrail.field_c), (byte) 3, param0);
        if (param1 != 0) {
          this.field_c = 106;
        }
    }

    private final void finishFourthLevelIntroIfReady(boolean param0) {
        if (!param0) {
          field_f = (IndexedSprite[]) null;
        }
        if (0 == (!CursorBackedSecondaryDeque.field_d ? 1 : 0) ||
          LevelImpactEffect.field_g[LoginMethod.field_a.levelNumber] < GameMenuLayout.field_d) {
          RasterStateSnapshot.switchGameMenuPage(-63, false, -1);
          GameMenuLayout.field_d = 0;
        }
    }

    private final int getLockedLevelWarningColor(int param0) {
        if (param0 != 0) {
          this.field_a = -108;
        }
        return -4 > ArchiveIndex.field_c % 12 ? 16711680 : 0;
    }

    private final void drawThirdActIntroSequence(boolean param0) {
        int[] var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int[] var8;
        int[] var9;
        var7 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var9 = new int[AccountFormSupport.field_b.length];
        var8 = var9;
        var2 = var8;
        var3 = AccountFormSupport.field_b.length - 1;
        if (!param0) {
          return;
        }
        while (var3 >= 0) {
          var4 = DefaultTextWidgetRenderer.field_n[LoginMethod.field_a.levelNumber][var3];
          var5 = ProgressQuery.field_o[LoginMethod.field_a.levelNumber][var3];
          if (GameMenuLayout.field_d > var4) {
            var2[var3] = GameMenuLayout.field_d - var4;
          }
          if (var5 < GameMenuLayout.field_d) {
            var2[var3] = 100 - (-var5 + GameMenuLayout.field_d);
          }
          if (var9[var3] >= 0) {
            if (var9[var3] > 100) {
              var9[var3] = 100;
            }
          } else {
            var9[var3] = 0;
          }
          var6 = (int)((double)var9[var3] * 2.55);
          if (var6 > 0) {
            AccountFormSupport.field_b[var3].drawAlpha(-50 + var9[var3] / 2, -50 + var9[var3] / 2, var6);
            ScriptFontResources.field_b.drawParagraph(GzipDecompressor.field_a[LoginMethod.field_a.levelNumber][var3], 225, WidgetStyleLayer.field_f[LoginMethod.field_a.levelNumber][var3], 405, 640, var6 * 65793, -1, 0, 0, ScriptFontResources.field_b.field_x);
          }
          var3--;
        }
    }

    private final void drawMenuOption(boolean param0, boolean param1, int param2) {
        int var18_int = 0;
        int stackIn_5_0 = 0;
        int stackIn_11_0 = 0;
        int stackIn_19_0 = 0;
        int stackIn_22_0 = 0;
        int stackIn_63_0 = 0;
        String stackIn_82_0 = null;
        int var4;
        int var5;
        int var6;
        BinaryBitmapFont var7;
        int var8;
        Object var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        String[] var15_ref_String__;
        int var16;
        int var17;
        RgbSprite var18;
        int var19;
        int var20;
        int var21;
        String var22;
        int var14Lifetime1;
        int var17Lifetime1;
        int var14Lifetime2;
        int var14Lifetime3;
        int var17Lifetime2;
        int var19Lifetime1;
        Object var9Lifetime1;
        Object var9Lifetime1Lifetime1;
        Object var9Lifetime1Lifetime2;
        var21 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var4 = this.getMenuOptionTop((byte) -94, param2);
        var5 = this.getMenuOptionLeft(param2, param0);
        var6 = GameMenuLayout.field_f[this.field_c];
        var7 = ScriptFontResources.field_b;
        if (!param0) {
          field_f = (IndexedSprite[]) null;
        }
        var8 = GameMenuLayout.field_j[this.field_c][param2];
        var22 = SocialContact.field_ob[var8];
        var9 = var22;
        stackIn_5_0 = (param1) ? 16711680 : 4210752;
        var10 = stackIn_5_0;
        var11 = var5;
        var12 = Base37TextSupport.field_b * 5;
        if (this.field_c == 3) {
          stackIn_11_0 = (0 != LevelProjectile.field_b) ? 1 : 0;
        } else {
          stackIn_11_0 = 0;
        }
        var13 = stackIn_11_0;
        if (!(NodeHashTableIterator.field_e >= var12) ||
          var13 != 0) {
          var14 = (int)((0.0 + (double)(-NodeHashTableIterator.field_e + var12)) * 256.0 / (0.0 + (double)(DialPainter.field_f - NodeHashTableIterator.field_e)));
          if (var13 != 0) {
            var14 = 256;
          }
          stackIn_19_0 = (var14 < 0) ? 0 : var14;
          var14Lifetime2 = stackIn_19_0;
          stackIn_22_0 = (var14Lifetime2 <= 256) ? var14Lifetime2 : 256;
          var14Lifetime3 = stackIn_22_0;
          if (8 == var8) {
            var15_ref_String__ = new String[]{SocialContact.field_ob[20], SocialContact.field_ob[21], SocialContact.field_ob[22]};
            var16 = var7.stringWidth(var15_ref_String__[1]) / 2 + 15;
            for (var18_int = 0; 3 > var18_int; var18_int++) {
              if (DequeWidgetContainer.field_H) {
                if (ParticleTrail.field_c >= -var16 + 320) {
                  var17 = (ParticleTrail.field_c <= 320 + var16) ? 1 : 2;
                } else {
                  var17 = 0;
                }
              } else {
                var17 = DisplayNameSupport.field_d;
              }
              if (param1 &&
                var17 == var18_int) {
                var10 = 16711680;
              } else {
                var10 = 4210752;
              }
              if (DisplayNameSupport.field_d != var18_int) {
                if (param1 &&
                  var18_int == var17) {
                  var15_ref_String__[var18_int] = "{" + var15_ref_String__[var18_int] + "}";
                }
              } else {
                var15_ref_String__[var18_int] = "<lt>" + var15_ref_String__[var18_int] + "<gt>";
              }
              var7.drawCentredAlpha(var15_ref_String__[var18_int], (var18_int - 1) * 2 * var16 + 320, var7.field_x + var4, var10, -1, var14Lifetime3);
            }
            return;
          }
          if (var8 == 19) {
            var9 = var22 + CommonInterfaceResources.field_c[LoginMethod.field_e];
          } else {
            if (18 == var8) {
              var9 = var22 + StartupPresentation.field_d[WidgetStyle.field_G];
            }
          }
          if (var9 == null) {
            var9 = "ERROR: missing text";
          }
          var7.drawStringAlpha((String) (var9), var11, var4 + var7.field_x, var10, -1, var14Lifetime3);
          if (param1 &&
            ((String) (var9)).length() != 0) {
            var7.drawRightAlignedAlpha("{", var11, var7.field_x + var4, var10, -1, var14Lifetime3);
            var7.drawStringAlpha("}", var7.stringWidth((String) (var9)) + var11, var7.field_x + var4, var10, -1, var14Lifetime3);
          }
          if (var8 == 10 ||
            11 == var8) {
            DiskCacheWorker.field_c = ScriptFontResources.field_b.stringWidth(SocialContact.field_ob[10]);
            var15 = ScriptFontResources.field_b.stringWidth(SocialContact.field_ob[11]);
            if (var15 > DiskCacheWorker.field_c) {
              DiskCacheWorker.field_c = var15;
            }
            var16 = DiskCacheWorker.field_c + GameMenuLayout.field_b[this.field_c] + ScriptFontResources.field_b.stringWidth(" ");
            if (var8 != 10) {
              stackIn_63_0 = SecondaryNodeDequeIterator.field_b;
            } else {
              stackIn_63_0 = SecondaryNodeDeque.field_e;
            }
            var17Lifetime2 = stackIn_63_0;
            ButtonSpriteResources.field_a.drawAlpha(var16, -1 + (var4 + var6 / 4), var14Lifetime3);
            MouseWheelInput.field_h.drawAlpha(-(MouseWheelInput.field_h.field_h / 4) + (var17Lifetime2 + var16), var6 / 4 + var4 - 1, var14Lifetime3);
          }
        }
        if (26 <= var8 &&
          var8 <= 34 &&
          param1) {
          var14Lifetime1 = -26 + var8;
          var15 = var14Lifetime1 / 3;
          var16 = var14Lifetime1 % 3;
          var17Lifetime1 = (int)(-400.0 * Math.exp((double)(-Base37TextSupport.field_b) / 25.0));
          SoftwareRasterizer.fillRectangle(285, 122 + var17Lifetime1 + 40, 300, 110, 16249576);
          if (var14Lifetime1 >= 0) {
            if (var14Lifetime1 >= 3 &&
              CheckboxPainter.field_g <= 0) {
              var18 = AccountAndArchiveServices.field_a;
            } else {
              if (var14Lifetime1 <= LevelProjectile.field_D) {
                var18 = AccountLoginSupport.field_e[var14Lifetime1];
              } else {
                var18 = MembershipTextResources.field_f;
              }
            }
            for (var19 = 0; var19 < 4; var19++) {
              SoftwareRasterizer.drawRectangleOutlineAlpha(this.getMenuOptionLeft(param2, true) - var19, this.getMenuOptionTop((byte) -113, param2) - var19, var19 * 2 + var18.field_y, var18.field_w + var19 * 2, 128, 255 - 64 * var19);
            }
            var19Lifetime1 = 5;
            SoftwareRasterizer.drawRectangleOutlineAlpha(this.getMenuOptionLeft(param2, true) - var19Lifetime1, -var19Lifetime1 + this.getMenuOptionTop((byte) -90, param2), var18.field_y + 10, 2 * var19Lifetime1 + var18.field_w, 4227327, (int)(KeyboardAndHudState.sampleSine(65535, (double)Base37TextSupport.field_b / 10.0) * 128.0 + 128.0));
            var18.drawTinted(this.getMenuOptionLeft(param2, true), this.getMenuOptionTop((byte) -74, param2), (int)(224.0 - 32.0 * KeyboardAndHudState.sampleSine(65535, (double)Base37TextSupport.field_b / 10.0)), 16777215);
            if (LevelProjectile.field_D >= var14Lifetime1) {
              stackIn_82_0 = IterableNodeHashTable.field_b[var14Lifetime1];
            } else {
              stackIn_82_0 = StartupPresentation.field_f;
            }
            var9Lifetime1 = stackIn_82_0;
            if (var14Lifetime1 >= 3 &&
              CheckboxPainter.field_g <= 0) {
              var9Lifetime1 = StartupPresentation.field_f;
            }
            ScriptFontResources.field_b.drawString((String) (var9Lifetime1), 285, 64 + (var17Lifetime1 + 122), 0, -1);
            var20 = 0;
            if (CheckboxPainter.field_g <= 0 &&
              var14Lifetime1 >= 3) {
              var20 = this.getLockedLevelWarningColor(0);
              var9Lifetime1Lifetime1 = StartupPresentation.field_h;
            } else {
              if (LevelProjectile.field_D >= var14Lifetime1) {
                var9Lifetime1Lifetime1 = GameLoginPacketSupport.field_a[var14Lifetime1];
              } else {
                var20 = this.getLockedLevelWarningColor(0);
                var9Lifetime1Lifetime1 = IndexedSpriteState.field_i;
              }
            }
            ScriptFontResources.field_b.drawParagraph((String) (var9Lifetime1Lifetime1), 285, var17Lifetime1 + 122 + 94, 320, 240, var20, -1, 0, 0, ScriptFontResources.field_b.field_x);
            if (!(var14Lifetime1 > LevelProjectile.field_D)) {
              if (CheckboxPainter.field_g <= 0 &&
                var14Lifetime1 >= 3) {
                var9Lifetime1Lifetime2 = null;
              } else {
                var9Lifetime1Lifetime2 = ClientDisplaySupport.field_a;
              }
              ScriptFontResources.field_b.drawString((String) (var9Lifetime1Lifetime2), 285, 94 + (122 + var17Lifetime1) + 100, 0, -1);
            }
          }
          if (var15 != -1 &&
            -1 != var16) {
            ScriptFontResources.field_b.drawString(AccountCredentialValue.substituteIndexedPlaceholders(5044, RasterStateSnapshot.field_q, new String[]{Integer.toString(var15 + 1), Integer.toString(1 + var16)}), 285, var17Lifetime1 + 122 + 20, 0, -1);
          }
        }
    }

    final void updateMenuPage(int param0) {
        int stackIn_6_0 = 0;
        boolean stackIn_7_1 = false;
        int stackIn_47_0 = 0;
        int var2;
        int var3;
        var3 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (this.field_c == 8 &&
          9 == LevelProjectile.field_D) {
          IterableNodeHashTable.field_d = 5;
        }
        if (11 == this.field_c) {
          stackIn_6_0 = 21;
          stackIn_7_1 = (IndexedSpriteLoader.refreshLoginScreenState(-875)) ? false : true;
          var2 = LoginPanel.updateMembershipSlidesWithIntGuard(stackIn_6_0, stackIn_7_1);
          if (var2 == 3) {
            if (null != ArchiveSourceManager.field_l) {
              ProxyAuthenticationRequiredException.exitFullscreen(true);
            }
            Cp1252TextSupport.openSubscriptionPage(-161, AppletAccess.getActiveApplet(97));
          }
          if (var2 == 1) {
            RasterStateSnapshot.switchGameMenuPage(-73, false, 0);
          }
          if (2 == var2) {
            RasterStateSnapshot.switchGameMenuPage(-112, true, 0);
          }
          return;
        }
        if (this.field_c == 0 ||
          -2 == this.field_c) {
          IterableNodeHashTable.field_d = this.field_c;
          ProxyAuthenticationRequiredException.field_c = false;
        }
        if (this.field_a == 0) {
          this.field_a = LevelArchiveSupport.field_f;
        }
        ArchiveIndex.field_c = ArchiveIndex.field_c + 1;
        if (param0 != -14689) {
          field_b = -52L;
        }
        if (this.field_c == 3 &&
          DirectByteStorage.field_g > 0) {
          ProgressQuery.field_r = ProgressQuery.field_r - DirectByteStorage.field_g / 2;
          if (0 != (Base37TextSupport.field_b & 1)) {
            ProgressQuery.field_r = ProgressQuery.field_r - 1;
            DirectByteStorage.field_g = DirectByteStorage.field_g - 1;
          }
        }
        if (this.field_c != 6) {
          if (7 == this.field_c) {
            this.advanceActIntroSequence(110);
          }
        } else {
          this.advanceActIntroSequence(110);
        }
        while (ClientFrameQueues.pollKeyboardEvent(24)) {
          if (AchievementArtwork.field_c != 13) {
            this.handleMenuNavigationKeys(-97);
            if (this.field_e.field_f == -1) {
              continue;
            }
            this.activateMenuOption(this.field_e.field_f, 80, false);
            continue;
          }
          if (this.field_c == 1) {
            GouraudRasterizer.field_d = -1;
            stackIn_47_0 = (CheckboxPainter.field_g <= 0) ? 11 : 0;
            IterableNodeHashTable.field_d = stackIn_47_0;
            continue;
          }
          if (this.field_c == 5) {
            continue;
          }
          GouraudRasterizer.field_d = IterableNodeHashTable.field_d;
        }
        this.field_e.updatePointerSelection(0, this.findMenuOptionAtPointer(ClientPreferencesSupport.field_g, false, ParticleTrail.field_c), this.findMenuOptionAtPointer(RegistrationAgreementPane.field_R, false, FullscreenStatusDialog.field_gb));
        if (-1 != this.field_e.field_f) {
          this.activateMenuOption(this.field_e.field_f, 80, true);
        }
        DropTargetWidgetContainer.field_J = ClientPreferencesSupport.field_g;
        DisplayNameSupport.field_b = ParticleTrail.field_c;
    }

    private final int findMenuOptionAtPointer(int param0, boolean param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        var6 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (param1) {
          field_b = -6L;
        }
        for (var4 = 0; GameMenuLayout.field_j[this.field_c].length > var4; var4++) {
          var5 = this.getMenuOptionTop((byte) -109, var4);
          if (this.isMenuOptionAvailable(var4, false) &&
            param2 >= this.getMenuOptionLeft(var4, true) &&
            param2 < this.getMenuOptionRight(var4, (byte) 36) &&
            var5 <= param0 &&
            param0 < this.getMenuOptionHeight(var4, (byte) -59) + var5) {
            return var4;
          }
        }
        return -1;
    }

    private final void reverseMenuTransition(byte param0) {
        if (100 <= Base37TextSupport.field_b) {
          Base37TextSupport.field_b = 0;
        } else {
          Base37TextSupport.field_b = -Base37TextSupport.field_b + 100;
        }
        if (param0 > -17) {
          this.advanceActIntroSequence(121);
        }
    }

    private final void finishFirstLevelIntroIfReady(byte param0) {
        boolean stackIn_5_0 = false;
        if (param0 > -93) {
          return;
        }
        stackIn_5_0 = !(CursorBackedSecondaryDeque.field_d);
        if (!stackIn_5_0 ||
          !(GameMenuLayout.field_d <= LevelImpactEffect.field_g[LoginMethod.field_a.levelNumber])) {
          RasterStateSnapshot.switchGameMenuPage(-125, true, -1);
          GameMenuLayout.field_d = 0;
        }
    }

    private final void finishStandardLevelIntroIfReady(int param0) {
        if (param0 != -9180) {
          this.field_g = -103;
        }
        if (CursorBackedSecondaryDeque.field_d ||
          GameMenuLayout.field_d > LevelImpactEffect.field_g[LoginMethod.field_a.levelNumber]) {
          RasterStateSnapshot.switchGameMenuPage(-79, false, -1);
          GameMenuLayout.field_d = 0;
        }
    }

    private final void activateMenuOption(int param0, int param1, boolean param2) {
        int var11 = 0;
        int stackIn_71_0 = 0;
        int stackIn_100_0 = 0;
        int stackIn_212_0 = 0;
        int stackIn_217_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        BinaryBitmapFont var7_ref_jb;
        int var8;
        String[] var8_ref_String__;
        int var9;
        int var10;
        int var12;
        int var13;
        var12 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var4 = GouraudRasterizer.field_d;
        var5 = GameMenuLayout.field_j[this.field_c][param0];
        if (var5 != 10 &&
          11 != var5 &&
          this.field_e.isActivationRequested(param1 - 828)) {
          this.playMenuSelectionSound(13);
        }
        boolean decompiledFrameRemainder0 = true;
        var7 = var5;
        if (var7 == 0) {
          if (this.field_e.isActivationRequested(-748)) {
            if (WhirlpoolHasher.field_j >= 2 &&
              ParticleTrail.field_f[82]) {
              if (null == AppletAccess.field_a) {
                AppletAccess.field_a = ResourceArchive.createTerrainProfileBuffer((byte) 74);
              }
              LoginMethod.field_a = new LevelSession(7);
              LoginMethod.field_a.field_G = AppletAccess.field_a;
              RasterStateSnapshot.switchGameMenuPage(-57, param2, -1);
            } else {
              LevelActor.field_h = null;
              ClientPreferencesSupport.field_b = null;
              RasterStateSnapshot.switchGameMenuPage(-126, param2, 10);
              IterableNodeHashTable.field_d = 0;
            }
          }
        } else {
          if (1 != var7) {
            if (var7 != 2) {
              if (var7 != 12) {
                if (var7 != 3) {
                  if (4 != var7) {
                    if (var7 == 5) {
                      if (this.field_e.isActivationRequested(-748)) {
                        this.returnToMainMenuOrMembershipPage(-109, param2);
                      }
                    } else {
                      if (var7 == 14) {
                        if (this.field_e.isActivationRequested(-748)) {
                          RasterStateSnapshot.switchGameMenuPage(param1 ^ -48, param2, 11);
                          StartupMeshMaterial.field_h = 0;
                          LevelProjectile.field_D = 0;
                          ActorParticleTrail.field_j = 0;
                          MatchingFieldValidator.field_x.clear(255);
                        }
                      } else {
                        if (var7 == 6) {
                          if (this.field_e.isActivationRequested(param1 ^ -700)) {
                            if (IterableNodeHashTable.field_d == 5) {
                              this.returnToMainMenuOrMembershipPage(79, param2);
                            } else {
                              RasterStateSnapshot.switchGameMenuPage(-48, param2, IterableNodeHashTable.field_d);
                            }
                          }
                        } else {
                          if (var7 != 7) {
                            if (var7 != 8) {
                              if (var7 == 35) {
                                if (this.field_e.isActivationRequested(-748)) {
                                  DisplayNameSupport.field_d = 0;
                                }
                              } else {
                                if (var7 != 36) {
                                  if (37 == var7) {
                                    if (this.field_e.isActivationRequested(-748)) {
                                      DisplayNameSupport.field_d = 2;
                                    }
                                  } else {
                                    if (13 != var7) {
                                      if (9 == var7) {
                                        if (this.field_e.isActivationRequested(param1 - 828)) {
                                          DrPhlogistonSavesTheEarth.openQuitPage(AppletAccess.getActiveApplet(118), -119);
                                        }
                                      } else {
                                        if (var7 != 15) {
                                          if (var7 == 16) {
                                            if (this.field_e.isActivationRequested(-748)) {
                                              var7 = LoginMethod.field_a.levelNumber;
                                              var8 = DefaultTextWidgetRenderer.field_n[var7].length;
                                              if (this.field_c == 6) {
                                                if (DefaultTextWidgetRenderer.field_n[var7][-1 + var8] >= GameMenuLayout.field_d) {
                                                  var13 = 0;
                                                  var9 = var13;
                                                  while (-1 + var8 > var13) {
                                                    if (GameMenuLayout.field_d > DefaultTextWidgetRenderer.field_n[var7][var13] &&
                                                      GameMenuLayout.field_d < DefaultTextWidgetRenderer.field_n[var7][1 + var13]) {
                                                      GameMenuLayout.field_d = DefaultTextWidgetRenderer.field_n[var7][var13 + 1];
                                                    }
                                                    var13++;
                                                  }
                                                } else {
                                                  CursorBackedSecondaryDeque.field_d = true;
                                                }
                                              }
                                            }
                                          } else {
                                            if (var7 != 17) {
                                              if (var7 != 18) {
                                                if (19 == var7) {
                                                  if (this.field_e.isNextOptionRequested((byte) 59)) {
                                                    LoginMethod.field_e = LoginMethod.field_e + 1;
                                                    if (2 < LoginMethod.field_e) {
                                                      LoginMethod.field_e = 0;
                                                    }
                                                  }
                                                  if (this.field_e.isPreviousOptionRequested(-85)) {
                                                    LoginMethod.field_e = LoginMethod.field_e - 1;
                                                    if (LoginMethod.field_e < 0) {
                                                      LoginMethod.field_e = 2;
                                                    }
                                                  }
                                                } else {
                                                  if (var7 == 23) {
                                                    if (this.field_e.isActivationRequested(param1 ^ -700)) {
                                                      LevelProjectile.field_b = 1;
                                                      ClientResourceFactories.refreshStoryMenuOptions((byte) -40);
                                                      this.reverseMenuTransition((byte) -86);
                                                    }
                                                  } else {
                                                    if (var7 != 24) {
                                                      if (var7 == 10) {
                                                        var6 = 0;
                                                        if (this.field_e.isHomePressed(false)) {
                                                          PendingReflectionCheck.setSoundEffectsVolume(0, (byte) 24);
                                                          var6 = 1;
                                                        }
                                                        if (this.field_e.isEndPressed(-113)) {
                                                          PendingReflectionCheck.setSoundEffectsVolume(80, (byte) 24);
                                                          var6 = 1;
                                                        }
                                                        if (this.field_e.isPointerHeld(-14164)) {
                                                          var7 = ParticleTrail.field_c - 284;
                                                          if (var7 <= 0) {
                                                            PendingReflectionCheck.setSoundEffectsVolume(0, (byte) 24);
                                                          } else {
                                                            if (var7 < 80) {
                                                              PendingReflectionCheck.setSoundEffectsVolume(var7, (byte) 24);
                                                            } else {
                                                              PendingReflectionCheck.setSoundEffectsVolume(80, (byte) 24);
                                                            }
                                                          }
                                                          var6 = 1;
                                                        }
                                                        if (this.field_e.isLeftPressed(-62)) {
                                                          var7 = SecondaryNodeDeque.field_e;
                                                          StrongCacheEntry.decreaseSoundEffectsVolume(param1 + 220);
                                                          stackIn_212_0 = (!this.previewSoundVolumeChange(var7, -90)) ? 0 : 1;
                                                          var6 = stackIn_212_0;
                                                        }
                                                        if (this.field_e.isRightPressed(param1 ^ 43)) {
                                                          var7 = SecondaryNodeDeque.field_e;
                                                          SecondaryNodeDeque.increaseSoundEffectsVolume((byte) 34);
                                                          stackIn_217_0 = (!this.previewSoundVolumeChange(var7, -59)) ? 0 : 1;
                                                          var6 = stackIn_217_0;
                                                        }
                                                        if (var6 != 0) {
                                                          ClientSocketSupport.field_a.setScaledVolume(SecondaryNodeDeque.field_e);
                                                          if (ClientSocketSupport.field_a.isSamplePositionOutOfRange()) {
                                                            ClientSocketSupport.field_a.setSamplePosition(-1);
                                                            PacketBuffer.queueSoundSamplePlayback(param1 - 1630758088, ClientSocketSupport.field_a);
                                                          }
                                                        }
                                                      } else {
                                                        if (var7 != 11) {
                                                          switch (var7) {
                                                            case 26:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                this.startSelectedAct(0, param1 ^ 81);
                                                              }
                                                              break;
                                                            case 29:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D >= 3 &&
                                                                  0 < CheckboxPainter.field_g) {
                                                                  this.startSelectedAct(3, 1);
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            case 31:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D >= 5 &&
                                                                  CheckboxPainter.field_g > 0) {
                                                                  this.startSelectedAct(5, 1);
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            case 33:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D >= 7) {
                                                                  if (CheckboxPainter.field_g > 0) {
                                                                    this.startSelectedAct(7, param1 ^ 81);
                                                                  } else {
                                                                    ArchiveIndex.field_c = -50;
                                                                  }
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            default:
                                                              if (34 == var7 &&
                                                                this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D >= 8 &&
                                                                  CheckboxPainter.field_g > 0) {
                                                                  this.startSelectedAct(8, 1);
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            case 32:
                                                              if (this.field_e.isActivationRequested(param1 - 828)) {
                                                                if (LevelProjectile.field_D >= 6) {
                                                                  if (CheckboxPainter.field_g > 0) {
                                                                    this.startSelectedAct(6, 1);
                                                                  } else {
                                                                    ArchiveIndex.field_c = -50;
                                                                  }
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            case 30:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D >= 4 &&
                                                                  0 < CheckboxPainter.field_g) {
                                                                  this.startSelectedAct(4, param1 - 79);
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            case 28:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D >= 2) {
                                                                  this.startSelectedAct(2, 1);
                                                                } else {
                                                                  ArchiveIndex.field_c = -50;
                                                                }
                                                              }
                                                              break;
                                                            case 27:
                                                              if (this.field_e.isActivationRequested(-748)) {
                                                                if (LevelProjectile.field_D < 1) {
                                                                  ArchiveIndex.field_c = -50;
                                                                } else {
                                                                  this.startSelectedAct(1, 1);
                                                                }
                                                              }
                                                              break;
                                                          }
                                                        } else {
                                                          if (this.field_e.isHomePressed(false)) {
                                                            DeferredGamePacket.setMusicVolume(80, 0);
                                                          }
                                                          if (this.field_e.isEndPressed(param1 + 33)) {
                                                            DeferredGamePacket.setMusicVolume(80, 80);
                                                          }
                                                          if (this.field_e.isPointerHeld(param1 ^ -14084)) {
                                                            var7 = -284 + ParticleTrail.field_c;
                                                            if (var7 <= 0) {
                                                              DeferredGamePacket.setMusicVolume(param1 + 0, 0);
                                                            } else {
                                                              if (var7 >= 80) {
                                                                DeferredGamePacket.setMusicVolume(param1 + 0, 80);
                                                              } else {
                                                                DeferredGamePacket.setMusicVolume(param1 + 0, var7);
                                                              }
                                                            }
                                                          }
                                                          if (this.field_e.isLeftPressed(76)) {
                                                            NameSuggestionsPanel.decreaseMusicVolume((byte) -104);
                                                          }
                                                          if (this.field_e.isRightPressed(93)) {
                                                            AccountNameAvailabilityValidator.increaseMusicVolume(60);
                                                          }
                                                        }
                                                      }
                                                    } else {
                                                      if (this.field_e.isActivationRequested(-748)) {
                                                        LevelProjectile.field_b = 2;
                                                        ClientResourceFactories.refreshStoryMenuOptions((byte) -99);
                                                        this.reverseMenuTransition((byte) -82);
                                                      }
                                                    }
                                                  }
                                                }
                                              } else {
                                                if (this.field_e.isNextOptionRequested((byte) 86)) {
                                                  WidgetStyle.field_G = WidgetStyle.field_G + 1;
                                                  if (2 < WidgetStyle.field_G) {
                                                    WidgetStyle.field_G = 0;
                                                  }
                                                }
                                                if (this.field_e.isPreviousOptionRequested(-85)) {
                                                  WidgetStyle.field_G = WidgetStyle.field_G - 1;
                                                  if (WidgetStyle.field_G < 0) {
                                                    WidgetStyle.field_G = 2;
                                                  }
                                                }
                                              }
                                            } else {
                                              if (this.field_e.isActivationRequested(-748)) {
                                                CursorBackedSecondaryDeque.field_d = true;
                                              }
                                            }
                                          }
                                        } else {
                                          if (this.field_e.isActivationRequested(-748)) {
                                            if (8 == LoginMethod.field_a.levelNumber) {
                                              LoginMethod.field_a.levelNumber = LoginMethod.field_a.levelNumber + 1;
                                              RasterStateSnapshot.switchGameMenuPage(-72, param2, 2);
                                            } else {
                                              SpriteGeometry.advanceToNextLevel(param1 - 8452);
                                            }
                                          }
                                        }
                                      }
                                    } else {
                                      if (this.field_e.isActivationRequested(-748) &&
                                        GuestSessionSupport.isGuestSession(0)) {
                                        if (this.field_c != 4 &&
                                          this.field_c != 2 &&
                                          10 != this.field_c) {
                                          if (this.field_c == 5) {
                                            MenuTransitionState.startMenuPageTransition(9, 5, 123);
                                          } else {
                                            if ((11 == this.field_c)) {
                                              Cp1252TextSupport.openSubscriptionPage(-161, AppletAccess.getActiveApplet(param1 + 43));
                                            }
                                          }
                                          decompiledFrameRemainder0 = false;
                                        }
                                        else {
                                          MenuTransitionState.startMenuPageTransition(this.field_c, this.field_c, 57);
                                        }
                                      }
                                    }
                                  }
                                } else {
                                  if (this.field_e.isActivationRequested(-748)) {
                                    DisplayNameSupport.field_d = 1;
                                  }
                                }
                              }
                            } else {
                              if (this.field_e.isActivationRequested(-748)) {
                                var7_ref_jb = ScriptFontResources.field_b;
                                var8_ref_String__ = new String[]{SocialContact.field_ob[20], SocialContact.field_ob[21], SocialContact.field_ob[22]};
                                var9 = var7_ref_jb.stringWidth(var8_ref_String__[1]);
                                var10 = -1;
                                for (var11 = 0; var11 < 3; var11++) {
                                  if ((320 - var9) > ParticleTrail.field_c) {
                                    var10 = 0;
                                  } else {
                                    var10 = (ParticleTrail.field_c > var9 + 320) ? 2 : 1;
                                  }
                                }
                                if (param2 &&
                                  var10 != -1) {
                                  DisplayNameSupport.field_d = var10;
                                  DequeWidgetContainer.field_H = true;
                                }
                              }
                              if (DisplayNameSupport.field_b != ParticleTrail.field_c ||
                                ClientPreferencesSupport.field_g != DropTargetWidgetContainer.field_J) {
                                DequeWidgetContainer.field_H = true;
                              }
                              if (this.field_e.isLeftPressed(116)) {
                                DequeWidgetContainer.field_H = false;
                                DisplayNameSupport.field_d = DisplayNameSupport.field_d - 1;
                              }
                              if (this.field_e.isRightPressed(param1 + 15)) {
                                DisplayNameSupport.field_d = DisplayNameSupport.field_d + 1;
                                DequeWidgetContainer.field_H = false;
                              }
                              if (DisplayNameSupport.field_d >= 0) {
                                if (DisplayNameSupport.field_d > 2) {
                                  DisplayNameSupport.field_d = 0;
                                }
                              } else {
                                DisplayNameSupport.field_d = 2;
                              }
                            }
                          } else {
                            if (this.field_e.isActivationRequested(-748)) {
                              if (!LoginMethod.field_a.requiresLoginForRunResults(31578)) {
                                LoginMethod.field_a.returnToMenuWithRunResults((byte) 120);
                              } else {
                                RasterStateSnapshot.switchGameMenuPage(param1 - 190, param2, 5);
                              }
                              stackIn_100_0 = (CheckboxPainter.field_g <= 0) ? 11 : 0;
                              IterableNodeHashTable.field_d = stackIn_100_0;
                            }
                          }
                        }
                      }
                    }
                  } else {
                    if (this.field_e.isActivationRequested(-748)) {
                      if (null != ArchiveSourceManager.field_l) {
                        ProxyAuthenticationRequiredException.exitFullscreen(true);
                      } else {
                        StartupPresentation.configureStartupMenuPresentation(param2, (byte) -121);
                      }
                    }
                  }
                } else {
                  if (this.field_e.isActivationRequested(-748)) {
                    DirectByteStorage.field_g = 31;
                    Base37TextSupport.field_b = 0;
                    LevelProjectile.field_b = 0;
                    ProgressQuery.field_r = DirectByteStorage.field_g * (1 + DirectByteStorage.field_g) / 2;
                    ClientResourceFactories.refreshStoryMenuOptions((byte) -43);
                    RasterStateSnapshot.switchGameMenuPage(param1 ^ -57, param2, 3);
                    IterableNodeHashTable.field_d = this.field_c;
                  }
                }
              } else {
                if (this.field_e.isActivationRequested(-748)) {
                  RasterStateSnapshot.switchGameMenuPage(param1 ^ -127, param2, 4);
                  IterableNodeHashTable.field_d = this.field_c;
                }
              }
            } else {
              if (this.field_e.isActivationRequested(-748)) {
                RasterStateSnapshot.switchGameMenuPage(-85, param2, 2);
              }
            }
          } else {
            if (this.field_e.isActivationRequested(-748)) {
              RasterStateSnapshot.switchGameMenuPage(-112, param2, -1);
              stackIn_71_0 = (CheckboxPainter.field_g > 0) ? 0 : 11;
              IterableNodeHashTable.field_d = stackIn_71_0;
            }
          }
        }
        if (param1 != 80) {
          field_h = (int[]) null;
        }
        if (var4 != GouraudRasterizer.field_d &&
          GouraudRasterizer.field_d != -1) {
          ClientFrameQueues.field_a[GouraudRasterizer.field_d].resetMenuPointerSelection(param2, 0);
        }
    }

    private final boolean previewSoundVolumeChange(int param0, int param1) {
        int var3 = 0;
        if (SecondaryNodeDeque.field_e != param0) {
          ClientSocketSupport.field_a.setScaledVolume(SecondaryNodeDeque.field_e);
          ClientSocketSupport.field_a.setSamplePosition(-1);
          PacketBuffer.queueSoundSamplePlayback(-1630758008, ClientSocketSupport.field_a);
        }
        if (param1 >= -21) {
          this.field_g = -38;
        }
        return var3 != 0;
    }

    private final void drawAchievementsPage(boolean param0, byte param1) {
        int stackIn_5_0 = 0;
        IndexedSprite stackIn_8_0 = null;
        int stackIn_13_0 = 0;
        int stackIn_51_0 = 0;
        int stackIn_60_0 = 0;
        IndexedSprite stackIn_67_0 = null;
        int var4;
        int var5;
        int var6;
        IndexedSprite var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        Object var16;
        String var16_ref;
        IndexedSprite var17_ref_he;
        int var17;
        int var18;
        int var19;
        int var20;
        int var21;
        int var22;
        int var23;
        int var24;
        BinaryBitmapFont var25;
        int var14Lifetime1;
        int var19Lifetime1;
        var24 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var25 = ScriptFontResources.field_b;
        if (param1 >= -95) {
          return;
        }
        var4 = (int)(-400.0 * Math.exp((double)(-Base37TextSupport.field_b) / 25.0));
        AccountRegistrationPanel.field_O.drawOpaque(0, var4 / 2 + 200);
        this.drawMenuBackgroundGlows(200 + var4 / 2, 62);
        MouseWheelInput.field_f.drawWithIndexedSkipRuns(0, var4 / 2 + 200);
        stackIn_5_0 = (!GuestSessionSupport.isGuestSession(0)) ? 0 : 20;
        var5 = stackIn_5_0;
        var6 = var5 + 220;
        if (!param0) {
          stackIn_8_0 = BufferedSocket.field_k;
        } else {
          stackIn_8_0 = StandardContentDialog.field_ub;
        }
        var7 = stackIn_8_0;
        this.drawMenuHeaderAndPanel(var7, var6, var4, -50);
        var8 = NodeHashTableIterator.field_e;
        if (5 == this.field_c) {
          var8 += 140;
        }
        DialogMessagePane.drawExpandingMenuPanel(var8, 75, Base37TextSupport.field_b, false, 385);
        var9 = 34;
        var10 = 133 + var4;
        if (!param0) {
          stackIn_13_0 = ActorParticleTrail.field_j;
        } else {
          stackIn_13_0 = StartupMeshMaterial.field_h;
        }
        var11 = stackIn_13_0;
        var12 = 0;
        var13 = -1;
        for (var14 = 0; ByteArrayPoolSupport.field_b.length > var14; var14++) {
          regionExit1: {
            if ((1 << var14 & var11) != 0) {
              AchievementArtwork.field_b[var14].drawQuarterSizeAveraged(var9, var10);
            } else {
              if (param0) {
                break regionExit1;
              }
              if (!TextButtonPainter.field_u[var14]) {
                if (CheckboxPainter.field_g <= 0) {
                  BufferedRandomAccessFile.field_d.drawQuarterSizeAveraged(var9, var10);
                } else {
                  MarkerSliderWidget.field_P.drawQuarterSizeAveraged(var9, var10);
                }
              } else {
                MarkerSliderWidget.field_P.drawQuarterSizeAveraged(var9, var10);
              }
            }
            if (ParticleTrail.field_c >= var9 &&
              40 + var9 > ParticleTrail.field_c &&
              ClientPreferencesSupport.field_g >= var10 &&
              ClientPreferencesSupport.field_g < var10 + 40) {
              var13 = var14;
              if (this.field_a == 1) {
                this.field_a = 0;
                if (TextButtonPainter.field_y != var13) {
                  TextButtonPainter.field_y = var13;
                } else {
                  TextButtonPainter.field_y = -1;
                }
              }
            }
            if (var13 == var14) {
              SoftwareRasterizer.drawRectangleOutlineAlpha(var9, var10, 32, 32, 0, 64);
            }
            if (var14 == TextButtonPainter.field_y) {
              SoftwareRasterizer.drawRectangleOutline(var9, var10, 32, 32, 0);
            }
            var12++;
            if (var12 % 3 != 0) {
              var9 += 40;
            } else {
              var10 += 40;
              var9 = 34;
            }
          }
        }
        if (var13 == -1) {
          this.field_a = 0;
        }
        SoftwareRasterizer.drawRectangleOutline(30, -4 + var4 + 133, 120, 200, 0);
        if (TextButtonPainter.field_y != -1) {
          stackIn_51_0 = TextButtonPainter.field_y;
        } else {
          stackIn_51_0 = var13;
        }
        var14Lifetime1 = stackIn_51_0;
        if (var14Lifetime1 != -1) {
          if (GuestSessionSupport.isGuestSession(0)) {
            EmailFormatValidator.field_q.drawCentred(ClientException.field_f, 320, 116 + (var4 + var6), 1, -1);
          }
          SoftwareRasterizer.drawRectangleOutline(166, 163 + (var25.field_E + var4), 128, 128, 0);
          var25.drawString("<u>" + ByteArrayPoolSupport.field_b[var14Lifetime1] + "</u>", 166, var4 + 150, 0, -1);
          stackIn_60_0 = ((var11 & 1 << var14Lifetime1) == 0) ? 0 : 1;
          var15 = stackIn_60_0;
          var16 = null;
          if (var15 == 0) {
            if (!TextButtonPainter.field_u[var14Lifetime1] &&
              CheckboxPainter.field_g <= 0) {
              stackIn_67_0 = BufferedRandomAccessFile.field_d;
            } else {
              stackIn_67_0 = MarkerSliderWidget.field_P;
            }
            var17_ref_he = stackIn_67_0;
            var17_ref_he.draw(166, 163 + var4 + var25.field_E);
            var16_ref = SocketArchiveNetworkClient.field_q;
          } else {
            AchievementArtwork.field_b[var14Lifetime1].draw(166, var25.field_E + (var4 + 163));
            var16_ref = EmailAvailabilityQuery.field_d;
          }
          var25.drawString(var16_ref, 166, 150 + var4 + var25.field_E, 0, -1);
          var25.drawString(RankingAndProgressState.field_f + StrongCacheEntry.field_J[var14Lifetime1], 390, 150 + var4 + var25.field_E, 0, -1);
          var25.drawString(ProgressPacketAndFixedPointSupport.field_d, 390, var25.field_x + var4 - (-150 - var25.field_E), 0, -1);
          var17 = 7 + (-(ArchiveContainerDecoder.field_b.field_c / 4) + var25.field_x + (var25.field_E + var4) + 150);
          var18 = var25.stringWidth(ProgressPacketAndFixedPointSupport.field_d) + 390;
          for (var19 = 0; LevelMenuProgressState.field_a[var14Lifetime1] > var19; var19++) {
            ArchiveContainerDecoder.field_b.drawQuarterSizeAveraged(5 * var19 + var18, var17);
          }
          var19Lifetime1 = var25.field_x - 3;
          var20 = 310;
          var21 = 185 + var4 + var25.field_E;
          var22 = 297;
          var23 = var19Lifetime1 * 5;
          var25.drawParagraph(DropTargetWidgetContainer.field_K[var14Lifetime1], var20, var21, var22, var23, 0, -1, 0, 1, var19Lifetime1);
        } else {
          var25.drawParagraph(NodeHashTableIterator.field_j, 166, -var25.field_x + var4 + 150, 500, 200, 0, -1, 0, 0, var25.field_x);
          if (GuestSessionSupport.isGuestSession(0)) {
            EmailFormatValidator.field_q.drawParagraph(ClientException.field_f, 213, 116 + (var4 + var6 / 2), 300, 200, 1, -1, 1, 0, EmailFormatValidator.field_q.field_x);
          }
        }
        if (5 == this.field_c) {
          var25.drawString(BufferedRandomAccessFile.field_i + ": " + LoginMethod.field_a.field_H, 310, var25.field_E + (150 + var4), 4210752, -1);
        }
        return;
    }

    GameMenuPage(int param0) {
        this.field_a = LevelArchiveSupport.field_f;
        this.field_g = 2;
        this.field_c = param0;
        this.field_e = new MenuSelectionInput(GameMenuLayout.field_j[param0].length);
        if (ClientSocketSupport.field_a == null) {
          ClientSocketSupport.field_a = PcmSampleStream.createForSampleStepWithScaledVolume(GameProgressUpdate.field_r[0], 256, 256);
          ClientSocketSupport.field_a.setSamplePosition(-1);
        }
    }

    private final void drawLevelHighscoresPage(byte param0) {
        int var18 = 0;
        int stackIn_3_0 = 0;
        String stackIn_38_0 = null;
        int var2;
        String var3;
        BinaryBitmapFont var4;
        int var5;
        int var6;
        int var7;
        IndexedSprite var8;
        RgbSprite var9;
        int var10;
        HighscoreTableRequest var11_ref_vb;
        int var11;
        int var12;
        int var13;
        String[] var14;
        int var17;
        int var19;
        int var20;
        String var21;
        int var22;
        int[] var29;
        long[] var30;
        int var7Lifetime1;
        int var11Lifetime1;
        String var3Lifetime1;
        var22 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var2 = -113 / ((65 - param0) / 50);
        var3 = EmailAddressValidator.field_g;
        var4 = AccountCredentialValue.field_g;
        var5 = var4.field_x + var4.field_S;
        var6 = 0;
        var7 = 0;
        stackIn_3_0 = (!IterableNodeHashTable.field_i) ? 0 : 1;
        var7Lifetime1 = stackIn_3_0;
        if (null != LoginMethod.field_a) {
          var6 = LoginMethod.field_a.levelNumber;
        }
        if (DefaultTextWidgetRenderer.field_f.length > var6) {
          var9 = RankingAndProgressState.field_a[var6][var7Lifetime1];
          var8 = DefaultTextWidgetRenderer.field_f[var6][var7Lifetime1];
        } else {
          var8 = ClientResourceFactories.field_c;
          var9 = DebouncedFieldValidator.field_a;
        }
        boolean decompiledFrameRemainder0 = true;
        var8.drawOpaque(0, 0);
        var10 = (int)(Math.exp((double)(-Base37TextSupport.field_b) / 25.0) * -400.0);
        this.drawMenuHeaderAndPanel(BranchingArcEffect.field_d, 223, var10, -50);
        var9.drawOpaque(115, var5 + (140 + var10));
        SoftwareRasterizer.drawRectangleOutline(115, 140 + var5 + var10, 160, 120, 0);
        SoftwareRasterizer.drawRectangleOutline(85, var10 + 140 - var5, 465, 14 * var5, 0);
        if (!GuestSessionSupport.isGuestSession(0)) {
          if (ClientPreferencesSupport.field_b == null) {
            ClientPreferencesSupport.field_b = HighscoreSubmissionRequest.requestHighscoreTable(10, 21, 3, (byte) -105, 1);
          }
          var11_ref_vb = ClientPreferencesSupport.field_b;
          var12 = DisplayNameSupport.field_d;
          if (!var11_ref_vb.field_r) {
            var3 = ProxyAuthenticationRequiredException.field_e;
            for (var13 = 0; var13 < Base37TextSupport.field_b / 25 % 4; var13++) {
              var3 = var3 + ".";
            }
          } else {
            if (null != var11_ref_vb.field_p) {
              var13 = 0;
              var14 = var11_ref_vb.field_p[var12];
              var30 = var11_ref_vb.field_j[var12];
              var29 = var11_ref_vb.field_t[var12];
              var17 = var10 + (140 + var4.field_x);
              for (var18 = 0; var18 < 10; var18++) {
                if (var14[var18] != null) {
                  var19 = 4210752;
                  var20 = var29[var18];
                  var21 = var14[var18];
                  if (IsaacRandom.matchesLocalDisplayName(6, var21) &&
                    var13 == 0 &&
                    null != LevelActor.field_h &&
                    LevelActor.field_h.field_n == var30[var18] &&
                    null != LoginMethod.field_a &&
                    LoginMethod.field_a.field_H == var20) {
                    SoftwareRasterizer.drawRectangleOutlineAlpha(300, -var4.field_x + var17, 241, var5, 0, (int)(64.0 * KeyboardAndHudState.sampleSine(65535, (double)GameMenuLayout.field_d / 30.0)) + 128);
                    var13 = 1;
                    var19 = 16711680;
                    SoftwareRasterizer.fillRectangleAlpha(300, var17 - var4.field_x, 241, var5, 33023, (int)(32.0 * KeyboardAndHudState.sampleSine(65535, (double)GameMenuLayout.field_d / 30.0)) + 64);
                  }
                  var4.drawRightAligned(var18 + 1 + ". ", 325, var17, var19, -1);
                  var4.drawString(var21, 325, var17, var19, -1);
                  var4.drawRightAligned(Integer.toString(var20), 535, var17, var19, -1);
                  var3 = "";
                }
                var17 = var17 + var5;
              }
              if (((null != LoginMethod.field_a)) &&
                ((var13 == 0))) {
                var4.drawString(SecondaryNodeDequeIterator.field_d, 325, var17, 16711680, -1);
                var4.drawRightAligned(Integer.toString(LoginMethod.field_a.field_H), 535, var17, 16711680, -1);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              var3 = EmailLoginCredentials.field_o;
            }
          }
        }
        var11 = var4.field_x + var10 + (140 + var5 * 9 / 2);
        EmailFormatValidator.field_q.drawCentred(var3, 430, var11, 4210752, -1);
        if (!GuestSessionSupport.isGuestSession(0)) {
          stackIn_38_0 = TextLineMetrics.field_h;
        } else {
          stackIn_38_0 = ClientException.field_f;
        }
        var3Lifetime1 = stackIn_38_0;
        var11Lifetime1 = var4.field_x + (140 + var10) + var5 * 10;
        var4.drawParagraph(var3Lifetime1, 85, var5 / 2 + var11Lifetime1, 465, 100, 4210752, -1, 1, 0, EmailFormatValidator.field_q.field_x);
    }

    private final void drawMenuBackgroundGlows(int param0, int param1) {
        double var3;
        double var5;
        int[] var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int[] var12;
        int[] var13;
        int var8Lifetime1;
        int var10Lifetime1;
        int var9Lifetime1;
        int var8Lifetime1Lifetime1;
        var11 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        if (LoginMethod.field_e == 0) {
          return;
        }
        var3 = KeyboardAndHudState.sampleSine(65535, (double)Base37TextSupport.field_b / 100.0) * 0.75;
        var5 = DequeWidgetContainer.sampleCosine((double)Base37TextSupport.field_b / 99.0, 32768) * 0.75;
        var13 = new int[93];
        var12 = var13;
        var7 = var12;
        for (var8 = 0; var8 < 93; var8++) {
          var7[var8] = (int)(2.7 * (double)var8) * 65793;
        }
        for (var10 = 0; 480 > var10; var10++) {
          var8Lifetime1 = 100 + (int)(Math.tan(var3) * (double)(430 + (param0 - var10)));
          var9 = 100 + (int)((double)(430 + (param0 - var10)) * Math.tan(var3 + 0.25));
          SoftwareRasterizer.setClip(var8Lifetime1, var10, var9, 1 + var10);
          if (2 == LoginMethod.field_e) {
            SoftwareRasterizer.addRadialGlow(1600, 430 + param0 << 4, 4800, 92, var13);
          } else {
            SoftwareRasterizer.fillCircleAlpha(100, 430 + param0, 300, 16777215, 128);
          }
          var8Lifetime1Lifetime1 = (int)((double)(430 + (param0 - var10)) * Math.tan(var5)) + 540;
          var9Lifetime1 = 540 + (int)((double)(430 + param0 - var10) * Math.tan(var5 + 0.25));
          SoftwareRasterizer.setClip(var8Lifetime1Lifetime1, var10, var9Lifetime1, 1 + var10);
          if (2 == LoginMethod.field_e) {
            SoftwareRasterizer.addRadialGlow(8640, 430 + param0 << 4, 4800, 92, var13);
          } else {
            SoftwareRasterizer.fillCircleAlpha(540, param0 + 430, 300, 16777215, 128);
          }
        }
        var10Lifetime1 = 50 / ((-30 - param1) / 35);
        SoftwareRasterizer.resetClip();
        return;
    }

    private final boolean isMenuOptionAvailable(int param0, boolean param1) {
        if (param1) {
          field_b = -54L;
          return true;
        }
        return true;
    }

    public static void clearStaticReferences(byte param0) {
        field_f = null;
        field_d = null;
        if (param0 != 39) {
          field_d = (IndexedSprite[]) null;
        }
        field_h = null;
    }

    static {
        field_h = new int[]{0, 0, 5, 12, 12, 0, 0, 0, 0, 0, 0, 5, 4, 3, 4, 3, 0, 5, 11, 11, 1, 0, 1, 1, 11, 11, 0, 0, 0, 0};
    }
}
