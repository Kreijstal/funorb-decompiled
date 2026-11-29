/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MenuScreen {
    static int field_d;
    static int[] field_b;
    static String field_k;
    static AccountRequestState field_a;
    private int field_l;
    private int field_i;
    static int field_h;
    static String field_c;
    private int field_f;
    private int field_g;
    private MenuSelectionInput field_e;
    static int field_j;

    final void drawMenuTransition(int param0, int param1) {
        int var18 = 0;
        int stackIn_22_0 = 0;
        int stackIn_22_1 = 0;
        BinaryBitmapFont stackIn_68_0 = null;
        boolean stackIn_68_1 = false;
        boolean stackIn_69_2 = false;
        boolean stackIn_71_3;
        boolean stackIn_72_4 = false;
        int stackIn_79_0;
        BinaryBitmapFont stackIn_79_1;
        boolean stackIn_79_2;
        boolean stackIn_79_3;
        boolean stackIn_80_4 = false;
        boolean stackIn_83_5 = false;
        BinaryBitmapFont stackIn_89_0 = null;
        boolean stackIn_89_1 = false;
        boolean stackIn_90_2 = false;
        boolean stackIn_93_3 = false;
        BinaryBitmapFont stackIn_107_0 = null;
        boolean stackIn_107_1 = false;
        boolean stackIn_108_2 = false;
        boolean stackIn_110_3;
        boolean stackIn_111_4 = false;
        BinaryBitmapFont stackIn_113_0 = null;
        boolean stackIn_113_1 = false;
        boolean stackIn_113_2 = false;
        boolean stackIn_114_3 = false;
        boolean stackIn_117_4 = false;
        BinaryBitmapFont stackIn_119_0 = null;
        boolean stackIn_119_1 = false;
        boolean stackIn_120_2 = false;
        boolean stackIn_123_3;
        boolean stackIn_127_1 = false;
        boolean stackIn_133_0 = false;
        boolean stackIn_136_1 = false;
        boolean stackIn_137_2 = false;
        int stackIn_140_0 = 0;
        int stackIn_146_0 = 0;
        int stackIn_146_1 = 0;
        boolean stackOut_132_0;
        int var3_int = 0;
        Sprite var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var19 = 0;
        int var20 = 0;
        int var21 = 0;
        Sprite var22 = null;
        int stackIn_22_0Lifetime1;
        int stackIn_22_1Lifetime1;
        int stackIn_140_0Lifetime1;
        int stackIn_146_0Lifetime1;
        int stackIn_146_1Lifetime1;
        int var4Lifetime1;
        int var8Lifetime1;
        int var8Lifetime2;
        int var9Lifetime1;
        int var10Lifetime1;
        int var11Lifetime1;
        int var11Lifetime2;
        int var11Lifetime3;
        int var12Lifetime1;
        int var12Lifetime2;
        var21 = StarCannon.field_A;
        if (this.field_f == 7) {
          SoftwareRasterizer.saveClip(LoadingTextAndAchievementArtwork.field_b);
          var3_int = 480 * param1 / 100;
          SoftwareRasterizer.intersectClip(0, -var3_int + 480 >> 1, 640, var3_int + 480 >> 1);
          BenefitsScreenResources.drawMembershipBenefitsScreen(74);
          SoftwareRasterizer.restoreClip(LoadingTextAndAchievementArtwork.field_b);
          return;
        }
        var22 = LoginFieldRenderer.field_r[this.field_f];
        var3 = var22;
        if (var3 != null) {
          var4 = -var22.field_u + 640 >> 1;
          if (100 == param1) {
            ReflectionReplyAndUiResources.field_f[this.field_f].drawAdditive(var4, 35, 256);
            var22.draw(var4, 35);
          } else {
            ReflectionReplyAndUiResources.field_f[this.field_f].drawAdditive(var4, 35, param1 * 256 / 100);
            var22.drawWithOpacity(var4, 35, param1 * 256 / 100);
          }
        }
        var4Lifetime1 = 640;
        var5 = 0;
        var6 = 480;
        var7 = 0;
        var8 = 0;
        while (var8 < SecondaryNodeQueueWithCursor.field_c[this.field_f].length) {
          var9 = this.getMenuItemRight(true, var8);
          stackIn_22_0 = ~var4Lifetime1;
          stackIn_22_1 = ~var9;
          if (stackIn_22_0 < stackIn_22_1) {
            var4Lifetime1 = var9;
          }
          var10 = this.getMenuItemLeft((byte) 123, var8);
          if (var5 < var10) {
            var5 = var10;
          }
          var11 = this.getMenuItemTop((byte) -121, var8);
          if (var11 < var6) {
            var6 = var11;
          }
          var12 = this.getMenuItemHeight(-60, var8) + var11;
          if (var12 > var7) {
            var7 = var12;
          }
          var8++;
        }
        stackIn_22_0Lifetime1 = this.field_f;
        stackIn_22_1Lifetime1 = 2;
        boolean decompiledFrameRemainder1 = true;
        if (stackIn_22_0Lifetime1 != stackIn_22_1Lifetime1) {
          if (this.field_f != 3) {
            if (this.field_f != 4 &&
              this.field_f != 5) {
              if ((this.field_f == 6)) {
                if (var6 > PowerupDescriptionsAndTypes.field_b.field_p + (200 - DropTargetWidgetContainer.field_y.field_p - 5)) {
                  var6 = -5 - DropTargetWidgetContainer.field_y.field_p + 200 + PowerupDescriptionsAndTypes.field_b.field_p;
                }
                if (var7 < this.getMenuItemTop((byte) -119, 1) + (this.getMenuItemHeight(-104, 1) + (DropTargetWidgetContainer.field_y.field_p + DropTargetWidgetContainer.field_y.field_q) + 5)) {
                  var7 = 5 + this.getMenuItemTop((byte) -120, 1) + (this.getMenuItemHeight(-115, 1) - (-DropTargetWidgetContainer.field_y.field_p - DropTargetWidgetContainer.field_y.field_q));
                }
                var8Lifetime1 = 10 + DropTargetWidgetContainer.field_y.stringWidth(SecondaryNodeQueueWithCursor.field_e);
                if (var4Lifetime1 > (320 - (var8Lifetime1 >> 1))) {
                  var4Lifetime1 = -(var8Lifetime1 >> 1) + 320;
                }
                if (-(var8Lifetime1 >> 1) + (320 + var8Lifetime1) > var5) {
                  var5 = -(var8Lifetime1 >> 1) + 320 + var8Lifetime1;
                }
                stackIn_68_0 = DropTargetWidgetContainer.field_y;
                stackIn_68_1 = false;
                stackIn_69_2 = (ValidationStatusIcon.field_H != 0);
                stackIn_71_3 = false;
                stackIn_72_4 = (BitPacketBuffer.field_k != 0);
                var8Lifetime1 = ((BinaryBitmapFont) (Object) stackIn_68_0).stringWidth(StarCannon.getSaveResultsRequirementLine(stackIn_68_1, stackIn_69_2, stackIn_71_3, stackIn_72_4)) + 10;
                if (var5 < (320 + var8Lifetime1 - (var8Lifetime1 >> 1))) {
                  var5 = -(var8Lifetime1 >> 1) + (320 + var8Lifetime1);
                }
                if (var4Lifetime1 > 320 - (var8Lifetime1 >> 1)) {
                  var4Lifetime1 = -(var8Lifetime1 >> 1) + 320;
                }
                stackIn_79_0 = 10;
                stackIn_79_1 = DropTargetWidgetContainer.field_y;
                stackIn_79_2 = false;
                stackIn_79_3 = true;
                stackIn_80_4 = (BitPacketBuffer.field_k != 0);
                stackIn_83_5 = (0 != ValidationStatusIcon.field_H);
                var8Lifetime1 = stackIn_79_0 + ((BinaryBitmapFont) (Object) stackIn_79_1).stringWidth(IntHashTable.getDiscardOptionLeadIn(stackIn_79_2, stackIn_79_3, stackIn_80_4, stackIn_83_5));
                if (var4Lifetime1 > -(var8Lifetime1 >> 1) + 320) {
                  var4Lifetime1 = 320 - (var8Lifetime1 >> 1);
                }
                if (var5 < (-(var8Lifetime1 >> 1) + var8Lifetime1 + 320)) {
                  var5 = -(var8Lifetime1 >> 1) + var8Lifetime1 + 320;
                }
                stackIn_89_0 = DropTargetWidgetContainer.field_y;
                stackIn_89_1 = false;
                stackIn_90_2 = (BitPacketBuffer.field_k != 0);
                stackIn_93_3 = (ValidationStatusIcon.field_H != 0);
                var8Lifetime1 = ((BinaryBitmapFont) (Object) stackIn_89_0).stringWidth(IntHashTable.getDiscardResultsSuffix(stackIn_89_1, stackIn_90_2, stackIn_93_3, false)) + 10;
                if ((320 - (var8Lifetime1 >> 1)) < var4Lifetime1) {
                  var4Lifetime1 = 320 - (var8Lifetime1 >> 1);
                }
                if (!((-(var8Lifetime1 >> 1) + (320 + var8Lifetime1)) <= var5)) {
                  var5 = -(var8Lifetime1 >> 1) + (320 + var8Lifetime1);
                }
              }
              decompiledFrameRemainder1 = false;
            }
            else {
              if (var5 < 524) {
                var5 = 524;
              }
              if (var6 > 113) {
                var6 = 113;
              }
              if (var4Lifetime1 > 116) {
                var4Lifetime1 = 116;
              }
              if (var5 < 540) {
                var5 = 540;
              }
              if (var4Lifetime1 > 104) {
                var4Lifetime1 = 104;
              }
            }
          } else {
            if ((-5 + (130 - DropTargetWidgetContainer.field_y.field_p)) < var6) {
              var6 = -5 + (-DropTargetWidgetContainer.field_y.field_p + 130);
            }
          }
        } else {
          if (var6 > 115) {
            var6 = 115;
          }
          if (MouseInput.isOfflineMode(108)) {
            var8Lifetime1 = DropTargetWidgetContainer.field_y.stringWidth(MenuSelectionInput.field_g);
            if (-5 - (var8Lifetime1 >> 1) + 320 < var4Lifetime1) {
              var4Lifetime1 = -(var8Lifetime1 >> 1) + 320 - 5;
            }
            if ((-(var8Lifetime1 >> 1) + (320 + var8Lifetime1 + 5)) > var5) {
              var5 = 320 + var8Lifetime1 + (-(var8Lifetime1 >> 1) + 5);
            }
          }
        }
        boolean decompiledFrameRemainder0 = true;
        var4Lifetime1 -= 15;
        var5 += 15;
        var7 += 15;
        var6 -= 15;
        var8Lifetime2 = -var4Lifetime1 + var5;
        var9Lifetime1 = var7 + var6 >> 1;
        var7 = (var9Lifetime1 * (100 - param1) + var7 * param1) / 100;
        var6 = (param1 * var6 + var9Lifetime1 * (100 - param1)) / 100;
        var10Lifetime1 = 5 - var6 + var7;
        SoftwareRasterizer.saveClip(LoadingTextAndAchievementArtwork.field_b);
        SoftwareRasterizer.intersectClip(var4Lifetime1, var6, var8Lifetime2 + var4Lifetime1, var10Lifetime1 + var6);
        SoftwareRasterizer.fillRectangleAlpha(19 + var4Lifetime1, var6 + 14, -38 + var8Lifetime2, var10Lifetime1 - 28, 0, 128);
        IntrusiveDequeIterator.drawNineSliceFrame(var10Lifetime1, BaseMenuWidgetStyle.field_p, (byte) 28, var4Lifetime1, var8Lifetime2, var6);
        BufferedSocket.fillMatchingPixelsWithVerticalGradient(true, var8Lifetime2, 10596798, 0, var6, 16711680, var4Lifetime1, var10Lifetime1 >> 1);
        BufferedSocket.fillMatchingPixelsWithVerticalGradient(true, var8Lifetime2, 0, 10596798, (var10Lifetime1 >> 1) + var6, 16711680, var4Lifetime1, var10Lifetime1 - (var10Lifetime1 >> 1));
        SoftwareRasterizer.intersectClip(var4Lifetime1 + 19, var6 + 14, var8Lifetime2 + var4Lifetime1 - 19, var6 + var10Lifetime1 - 14);
        if (this.field_f != 2) {
          if (this.field_f != 3) {
            if (this.field_f != 4 &&
              this.field_f != 5) {
              if ((this.field_f == 6)) {
                var11Lifetime1 = 200 + PowerupDescriptionsAndTypes.field_b.field_p;
                var12Lifetime1 = 4 + (PowerupDescriptionsAndTypes.field_b.field_r + PowerupDescriptionsAndTypes.field_b.field_q);
                DropTargetWidgetContainer.field_y.drawCentred(SecondaryNodeQueueWithCursor.field_e, 320, var11Lifetime1, 65535, -1);
                stackIn_107_0 = DropTargetWidgetContainer.field_y;
                stackIn_107_1 = false;
                stackIn_108_2 = (ValidationStatusIcon.field_H != 0);
                stackIn_110_3 = false;
                stackIn_111_4 = (0 != BitPacketBuffer.field_k);
                ((BinaryBitmapFont) (Object) stackIn_107_0).drawCentred(StarCannon.getSaveResultsRequirementLine(stackIn_107_1, stackIn_108_2, stackIn_110_3, stackIn_111_4), 320, var12Lifetime1 + var11Lifetime1, 65535, -1);
                stackIn_113_0 = DropTargetWidgetContainer.field_y;
                stackIn_113_1 = false;
                stackIn_113_2 = true;
                stackIn_114_3 = (BitPacketBuffer.field_k != 0);
                stackIn_117_4 = (0 != ValidationStatusIcon.field_H);
                ((BinaryBitmapFont) (Object) stackIn_113_0).drawCentred(IntHashTable.getDiscardOptionLeadIn(stackIn_113_1, stackIn_113_2, stackIn_114_3, stackIn_117_4), 320, 24 + (var12Lifetime1 * 3 + var11Lifetime1), 65535, -1);
                stackIn_119_0 = DropTargetWidgetContainer.field_y;
                stackIn_119_1 = false;
                stackIn_120_2 = (BitPacketBuffer.field_k != 0);
                stackIn_123_3 = (ValidationStatusIcon.field_H != 0);
                ((BinaryBitmapFont) (Object) stackIn_119_0).drawCentred(IntHashTable.getDiscardResultsSuffix(stackIn_119_1, stackIn_120_2, stackIn_123_3, false), 320, var12Lifetime1 * 4 + var11Lifetime1 + 48, 65535, -1);
              }
              decompiledFrameRemainder0 = false;
            }
            else {
              stackIn_127_1 = (this.field_f == 5);
              this.drawAchievementPanel(stackIn_127_1, (byte) 15);
            }
          } else {
            this.drawHelpPage(320, var8Lifetime2 >> 1);
          }
        } else {
          this.drawHighscoreTable(-24071);
        }
        if (param0 != 320) {
          this.drawHighscoreTable(60);
        }
        var11Lifetime2 = 0;
        while (var11Lifetime2 < this.field_e.field_b) {
          stackOut_132_0 = this.isMenuItemEnabled((byte) -93, var11Lifetime2);
          stackIn_140_0 = stackOut_132_0 ? 1 : 0;
          stackIn_133_0 = stackOut_132_0;
          if (stackIn_133_0) {
            stackIn_136_1 = true;
            stackIn_137_2 = (this.field_e.field_k == var11Lifetime2);
            this.drawMenuItem(stackIn_136_1, stackIn_137_2, var11Lifetime2);
          }
          var11Lifetime2++;
        }
        SoftwareRasterizer.restoreClip(LoadingTextAndAchievementArtwork.field_b);
        stackIn_140_0Lifetime1 = -1;
        if (stackIn_140_0Lifetime1 > ~var10Lifetime1 && (this.field_f == 0 ||
          this.field_f == 1)) {
          var8Lifetime2 = var8Lifetime2 >> 1;
          var11Lifetime3 = -var8Lifetime2 + 320;
          var15 = 255;
          var16 = 255;
          var17 = -1 + var11Lifetime3;
          while (true) {
            stackIn_146_0 = var17;
            stackIn_146_1 = 1;
            if (stackIn_146_0 < stackIn_146_1) {
              NanoFrameTimer.field_i.draw(-NanoFrameTimer.field_i.field_x + (NanoFrameTimer.field_i.field_x + 10) * param1 / 100, 1);
              NanoFrameTimer.field_i.drawFlippedHorizontal(-(param1 * (NanoFrameTimer.field_i.field_x + 10) / 100) + 640, 1);
              break;
            }
            var12Lifetime2 = var8Lifetime2 * var17 / var11Lifetime3;
            var14 = (var6 + 16) * 5 << 7;
            for (var18 = var6 + 16; var18 < (-16 + var6 + var10Lifetime1); var18 = var18 + (4 - FullscreenFocusCanvas.field_d)) {
              var13 = (int)((double)var12Lifetime2 + Math.random() * 5.0 - 2.0);
              stackIn_146_0Lifetime1 = ~var8Lifetime2;
              stackIn_146_1Lifetime1 = ~var13;
              if (stackIn_146_0Lifetime1 > stackIn_146_1Lifetime1) {
                var13 = var8Lifetime2;
              }
              var19 = SoftwareRasterizer.field_a[var13 + (-var8Lifetime2 + 319 + var14)];
              if (var19 == 16777088 ||
                16711808 == var19) {
                var19 = 16777215;
              }
              var20 = SoftwareRasterizer.field_a[var14 + (-var13 + var8Lifetime2) + 320];
              if (var20 == 16777088 ||
                var20 == 16711808) {
                var20 = 16777215;
              }
              var15 = ((255 & var19) + (var16 * 2 + 2 * var15)) / 5;
              SoftwareRasterizer.setPixel(1 + var17, var18, var15 * 257);
              var16 = ((255 & var20) + 2 * var16 + var15 * 2) / 5;
              SoftwareRasterizer.setPixel(638 - var17, var18, var16 * 257);
              var14 = var14 + (-(640 * FullscreenFocusCanvas.field_d) + 2560);
            }
            var17--;
          }
        }
        if (100 != param1 && (!(StarCannon.field_z >= 0) ||
          !(0 <= ValidationStatusWidget.field_L))) {
          PasswordErrorAndFrameResources.field_e.drawScaled(param1 - 100 >> 2, param1 - 100 >> 2, (-param1 + 100 >> 1) + 640, (100 - param1 >> 1) + 480);
          return;
        }
        PasswordErrorAndFrameResources.field_e.draw(0, 0);
        return;
    }

    private final void drawHelpPage(int param0, int param1) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        var8 = StarCannon.field_A;
        param1 -= 30;
        var3 = 130;
        DropTargetWidgetContainer.field_y.drawRightAligned(SpriteState.field_t + (1 + AccountIdentifierAndBytePoolState.field_k) + " / " + 4, param0 + param1, var3, 33023, 255);
        var4 = 320 - param1;
        var5 = param1 << 1;
        var6 = 1024;
        var7 = AccountIdentifierAndBytePoolState.field_k;
        if (var7 == 0) {
          DropTargetWidgetContainer.field_y.drawString(BufferedSocket.field_p, -param1 + 320, var3, 16777215, -1);
          var3 += 30;
          DropTargetWidgetContainer.field_y.drawParagraph(QuickChatPhraseDefinition.field_p, var4, var3, var5, var6, 49407, -1, 0, 0, 14);
        } else {
          if (var7 == 1) {
            DropTargetWidgetContainer.field_y.drawString(ModalDialogHost.field_y, 320 - param1, var3, 16777215, -1);
            var3 += 30;
            var3 = var3 + (14 + DropTargetWidgetContainer.field_y.drawParagraph(LoginCredentialType.field_a, var4, var3, var5, var6, 49407, -1, 0, 0, 14) * 14);
            DropTargetWidgetContainer.field_w[4 + AccountFeedbackMessages.field_a * 8].draw(var4, -6 + var3);
            var3 = var3 + (14 + 14 * DropTargetWidgetContainer.field_y.drawParagraph(FrameTimer.field_a, var4 + 40, var3, -40 + var5, var6, 49407, -1, 0, 0, 14));
            var3 = var3 + (14 + 14 * DropTargetWidgetContainer.field_y.drawParagraph(PowerOrbAndMembershipResources.field_c, var4, var3, var5, var6, 49407, -1, 0, 0, 14));
            var3 = var3 + (DropTargetWidgetContainer.field_y.drawParagraph(ModalDialog.field_y, var4, var3, var5, var6, 49407, -1, 0, 0, 14) * 14 + 14);
            var3 += 14;
            DropTargetWidgetContainer.field_y.drawCentred(PasswordValidator.field_k, 320, var3, 16777215, -1);
            var3 += 14;
            DropTargetWidgetContainer.field_y.drawCentred(WeaponInstructionsAndLoginMethod.field_b, 320, var3, 16777215, -1);
            var3 += 14;
            DropTargetWidgetContainer.field_y.drawCentred(BenefitsScreenResources.field_e, 320, var3, 16777215, -1);
          } else {
            if (var7 == 2) {
              DropTargetWidgetContainer.field_y.drawString(PendingRankingTableRequest.field_k, -param1 + 320, var3, 16777215, -1);
              var3 += 30;
              DropTargetWidgetContainer.field_w[0 + 8 * AccountFeedbackMessages.field_a].draw(var4, -6 + var3);
              var3 = var3 + (14 * DropTargetWidgetContainer.field_y.drawParagraph(PulseLaserAndInputState.field_e, var4 + 40, var3, var5 - 40, var6, 49407, -1, 0, 0, 14) + 14);
              DropTargetWidgetContainer.field_w[1 + 8 * AccountFeedbackMessages.field_a].draw(var4, -6 + var3);
              var3 = var3 + (14 * DropTargetWidgetContainer.field_y.drawParagraph(ByteArrayPoolSupport.field_i, var4 + 40, var3, var5 - 40, var6, 49407, -1, 0, 0, 14) + 14);
              DropTargetWidgetContainer.field_w[2 + AccountFeedbackMessages.field_a * 8].draw(var4, -6 + var3);
              var3 = var3 + (14 + 14 * DropTargetWidgetContainer.field_y.drawParagraph(ImageProducerRasterBuffer.field_k, var4 + 40, var3, var5 - 40, var6, 49407, -1, 0, 0, 14));
              DropTargetWidgetContainer.field_w[8 * AccountFeedbackMessages.field_a + 5].draw(var4, -6 + var3);
              var3 = var3 + (14 * DropTargetWidgetContainer.field_y.drawParagraph(PowerupDescriptionsAndTypes.field_c, 40 + var4, var3, -40 + var5, var6, 49407, -1, 0, 0, 14) + 14);
              DropTargetWidgetContainer.field_y.drawParagraph(PowerupGuideAndOverlaySupport.field_a, var4, var3, var5, var6, 16777215, -1, 0, 0, 14);
            } else {
              if (3 == var7) {
                DropTargetWidgetContainer.field_y.drawString(AgeValidator.field_k, -param1 + 320, var3, 16777215, -1);
                var3 += 30;
                DropTargetWidgetContainer.field_w[AccountFeedbackMessages.field_a * 8 + 4].draw(var4, -6 + var3);
                var3 = var3 + (14 + 14 * DropTargetWidgetContainer.field_y.drawParagraph(PendingAchievementSubmission.field_g, 40 + var4, var3, -40 + var5, var6, 49407, -1, 0, 0, 14));
                DropTargetWidgetContainer.field_w[6 + 8 * AccountFeedbackMessages.field_a].draw(var4, var3 - 6);
                var3 = var3 + (14 + DropTargetWidgetContainer.field_y.drawParagraph(CachedArchiveSource.field_x, 40 + var4, var3, -40 + var5, var6, 49407, -1, 0, 0, 14) * 14);
                DropTargetWidgetContainer.field_w[AccountFeedbackMessages.field_a * 8 + 7].draw(var4, var3 - 6);
                var3 = var3 + (14 + DropTargetWidgetContainer.field_y.drawParagraph(TextHotspotBounds.field_i, 40 + var4, var3, var5 - 40, var6, 49407, -1, 0, 0, 14) * 14);
                DropTargetWidgetContainer.field_w[8 * AccountFeedbackMessages.field_a + 3].draw(var4, var3 - 6);
                var3 = var3 + (14 + 14 * DropTargetWidgetContainer.field_y.drawParagraph(NetworkArchiveRequest.field_y, 40 + var4, var3, var5 - 40, var6, 49407, -1, 0, 0, 14));
                DropTargetWidgetContainer.field_y.drawParagraph(RichTextWidget.field_B, var4, var3, var5, var6, 16777215, -1, 0, 0, 14);
              }
            }
          }
        }
    }

    private final void updateMenuKeyboardSelection(byte param0) {
        int stackIn_30_0 = 0;
        int stackIn_33_0 = 0;
        int var2;
        int var3;
        int var4;
        var4 = StarCannon.field_A;
        if (this.field_f == 2 &&
          !MouseInput.isOfflineMode(47)) {
          if (MeshVertexData.field_B == 96) {
            if (this.field_e.field_k > 0) {
              if (3 != this.field_e.field_k) {
                this.field_e.selectOption(-84, this.field_e.field_k - 1);
              }
            } else {
              this.field_e.selectOption(-96, 2);
            }
          }
          if (MeshVertexData.field_B == 97) {
            if (this.field_e.field_k >= 2) {
              if (this.field_e.field_k == 2) {
                this.field_e.selectOption(127, 0);
              }
            } else {
              this.field_e.selectOption(param0 - 169, this.field_e.field_k + 1);
            }
          }
          if (MeshVertexData.field_B == 99) {
            if (this.field_e.field_k >= 0 &&
              2 >= this.field_e.field_k) {
              this.field_e.selectOption(-125, 3);
            } else {
              this.field_e.selectOption(param0 - 4, RasterAndIndexedSpriteHelpers.field_a);
            }
          }
          if (MeshVertexData.field_B == 98) {
            if (this.field_e.field_k == 3) {
              this.field_e.selectOption(param0 ^ -51, RasterAndIndexedSpriteHelpers.field_a);
            } else {
              this.field_e.selectOption(param0 ^ 29, 3);
            }
          }
          this.field_e.captureCurrentKey((byte) 84);
          return;
        }
        if (3 != this.field_f) {
          if (this.field_f != 7 &&
            this.field_f != 5 &&
            2 != this.field_f) {
            this.field_e.handleVerticalNavigation(param0 - 101);
            if (param0 != 101) {
              field_c = (String) null;
            }
            return;
          }
          this.field_e.handleHorizontalNavigation((byte) 92);
          return;
        }
        stackIn_30_0 = (AccountIdentifierAndBytePoolState.field_k != 0) ? 0 : 1;
        var2 = stackIn_30_0;
        stackIn_33_0 = (AccountIdentifierAndBytePoolState.field_k != 3) ? 0 : 1;
        var3 = stackIn_33_0;
        if ((var2 != 0 ||
          var3 != 0) && (MeshVertexData.field_B == 96 ||
          97 == MeshVertexData.field_B)) {
          this.field_e.handleHorizontalNavigation((byte) 92);
          if (var2 == 0 ||
            this.field_e.field_k != 0) {
            if (var3 != 0 &&
              this.field_e.field_k == 2) {
              this.field_e.handleHorizontalNavigation((byte) 92);
              return;
            }
            this.field_e.captureCurrentKey((byte) 58);
            return;
          }
        }
        this.field_e.handleHorizontalNavigation((byte) 92);
        return;
    }

    private final int getMenuItemLeft(byte param0, int param1) {
        int var3;
        if (this.field_f == 2 &&
          !MouseInput.isOfflineMode(108)) {
          return this.getMenuItemRight(true, param1) - (-KeyboardAndBackdropState.field_c[this.field_f] + AccountTextComparisonAndLayout.field_c[this.field_f]);
        }
        if (this.field_f == 3) {
          return this.getMenuItemRight(true, param1) - (-KeyboardAndBackdropState.field_c[this.field_f] + AccountTextComparisonAndLayout.field_c[this.field_f]);
        }
        if (this.field_f != 4 &&
          this.field_f != 5 &&
          this.field_f != 2) {
          var3 = -88 % ((14 - param0) / 61);
          return KeyboardAndBackdropState.field_c[this.field_f];
        }
        return this.getMenuItemRight(true, param1) + PowerupDescriptionsAndTypes.field_b.stringWidth(LoginMethodCookie.field_c[SecondaryNodeQueueWithCursor.field_c[this.field_f][param1]]) + 20;
    }

    private final void drawMenuItem(boolean param0, boolean param1, int param2) {
        int var16 = 0;
        int stackIn_3_0 = 0;
        int stackIn_42_0 = 0;
        int var4;
        int var5;
        int var6;
        int var7;
        String var8;
        int var9;
        BinaryBitmapFont var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var15;
        int var17;
        var17 = StarCannon.field_A;
        var4 = this.getMenuItemTop((byte) -116, param2);
        var5 = this.getMenuItemRight(param0, param2);
        stackIn_3_0 = (!param1) ? 33023 : 16777215;
        var6 = stackIn_3_0;
        var7 = SecondaryNodeQueueWithCursor.field_c[this.field_f][param2];
        var8 = LoginMethodCookie.field_c[var7];
        if (19 == var7) {
          if (WhirlpoolHasher.field_l == 0) {
            var8 = ConfirmedEmailAvailabilityValidator.field_k;
          }
          if (WhirlpoolHasher.field_l == 1) {
            if (!param1) {
              var6 = 16777088;
            }
            var8 = ProxySocketConnector.field_g;
          }
          if (2 == WhirlpoolHasher.field_l) {
            if (!param1) {
              var6 = 16711808;
            }
            var8 = DisplayNameSelectionPanel.field_D;
          }
        }
        if (var7 == 20) {
          if (FullscreenFocusCanvas.field_d == 0) {
            var8 = SignupAndLowGraphicsResources.field_d;
          }
          if (FullscreenFocusCanvas.field_d == 1) {
            var8 = GraphicsAndResumeMenuLabels.field_d;
          }
          if (FullscreenFocusCanvas.field_d == 2) {
            var8 = CheckBoxWidget.field_A;
          }
        }
        if ((8 == var7 ||
          var7 == 10 ||
          var7 == 9) &&
          (!param1 &&
          ~RasterAndIndexedSpriteHelpers.field_a == ~(var7 - 8))) {
          var6 = 65535;
        }
        if (var8 == null) {
          var8 = "ERROR: missing text";
        }
        var9 = -var5 + this.getMenuItemLeft((byte) 91, param2);
        var10 = PowerupDescriptionsAndTypes.field_b;
        if (var7 != 12 &&
          var7 != 13) {
          var10.drawCentred(var8, (var9 >> 1) + var5, var4 + var10.field_p, var6, -1);
        } else {
          var11 = ArchiveIndex.field_e + 64 + 9;
          var12 = (var9 - var11 >> 1) + var5;
          var12 = var12 + (8 + ArchiveIndex.field_e);
          var13 = 7 + var4;
          var14 = 6783897;
          SoftwareRasterizer.drawHorizontalLine(2 + var12, var13, 64, var14);
          SoftwareRasterizer.drawVerticalLine(var12, 2 + var13, 13, var14);
          SoftwareRasterizer.drawVerticalLine(65 + var12, var13 + 1, 13, var14);
          SoftwareRasterizer.drawHorizontalLine(var12, var13 + 15, 64, var14);
          SoftwareRasterizer.fillRectangleAlpha(var12 + 1, 1 + var13, 63, 14, 0, 128);
          if (12 != var7) {
            stackIn_42_0 = ByteArrayPoolSupport.field_b >> 1;
          } else {
            stackIn_42_0 = LogoMeshAndSoftwareDrawing.field_g;
          }
          var15 = stackIn_42_0;
          var10.drawRightAligned(var8, -5 + var12, var10.field_p + var4, var6, -1);
          SoftwareRasterizer.fillRectangle(1 + var12, var13 + 1, var15, 14, var6);
          SoftwareRasterizer.drawHorizontalLineAlpha(var12 + 1, var13 + 5, 64, 3750201, 128);
          SoftwareRasterizer.drawHorizontalLineAlpha(var12 + 1, 10 + var13, 64, 3750201, 128);
          for (var16 = 5; 65 > var16; var16 += 5) {
            SoftwareRasterizer.drawVerticalLineAlpha(var16 + var12, 1 + var13, 14, 3750201, 128);
          }
          SoftwareRasterizer.setPixel(1 + var12, var13 + 1, var14);
          SoftwareRasterizer.setPixel(64 + var12, 14 + var13, var14);
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        field_c = null;
        field_k = null;
        field_b = null;
        if (param0 != 0) {
          field_k = (String) null;
        }
    }

    private final void handleMenuItemInput(int param0, boolean param1, boolean param2) {
        int stackIn_42_0 = 0;
        boolean stackIn_51_0 = false;
        int stackIn_72_0 = 0;
        int var4;
        int var5;
        PlayfieldEntity var5_ref_bf;
        int var6;
        int var7;
        int var8;
        int var9;
        ResourceArchive var10;
        var9 = StarCannon.field_A;
        if (!param2) {
          var10 = (ResourceArchive) null;
          MenuScreen.loadIndexedSpriteById(37, (ResourceArchive) null, (byte) 99, -66);
        }
        regionExit1: {
          var4 = SecondaryNodeQueueWithCursor.field_c[this.field_f][param0];
          var5 = var4;
          if (var5 != 0) {
            if (var5 != 1) {
              if (var5 == 5) {
                if (this.field_e.isActivationRequested(-84)) {
                  UsernameLoginCredentials.transitionToMenu(-116, 0, param1);
                  LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                }
              } else {
                if (var5 != 16) {
                  if (var5 == 14) {
                    if (!(!this.field_e.isActivationRequested(-84))) {
                      UsernameLoginCredentials.transitionToMenu(-123, 4, param1);
                      ProgressDialog.field_cb = this.field_f;
                      LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                    }
                    break regionExit1;
                  }
                  if (var5 == 3) {
                    if (!(!this.field_e.isActivationRequested(-84))) {
                      AccountIdentifierAndBytePoolState.field_k = 0;
                      UsernameLoginCredentials.transitionToMenu(-112, 3, param1);
                      ProgressDialog.field_cb = this.field_f;
                      LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                    }
                    break regionExit1;
                  }
                  if (var5 == 6) {
                    if (this.field_e.isActivationRequested(-84)) {
                      UsernameLoginCredentials.transitionToMenu(-103, ProgressDialog.field_cb, param1);
                      LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                    }
                  } else {
                    if (var5 != 2) {
                      if (var5 == 19) {
                        if (this.field_e.isNextOptionRequested(-1)) {
                          WhirlpoolHasher.field_l = WhirlpoolHasher.field_l + 1;
                          if (WhirlpoolHasher.field_l == 3) {
                            WhirlpoolHasher.field_l = 0;
                          }
                          LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                        }
                        if (this.field_e.isPreviousOptionRequested(-18433)) {
                          WhirlpoolHasher.field_l = WhirlpoolHasher.field_l - 1;
                          if (WhirlpoolHasher.field_l == -1) {
                            WhirlpoolHasher.field_l = 2;
                          }
                          LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                        }
                      } else {
                        if (var5 == 20) {
                          if (this.field_e.isNextOptionRequested(-1)) {
                            FullscreenFocusCanvas.field_d = FullscreenFocusCanvas.field_d + 1;
                            if (3 == FullscreenFocusCanvas.field_d) {
                              FullscreenFocusCanvas.field_d = 0;
                            }
                            LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                          }
                          if (!(!this.field_e.isPreviousOptionRequested(-18433))) {
                            FullscreenFocusCanvas.field_d = FullscreenFocusCanvas.field_d - 1;
                            if (FullscreenFocusCanvas.field_d == -1) {
                              FullscreenFocusCanvas.field_d = 2;
                            }
                            LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                          }
                          break regionExit1;
                        }
                        if (var5 == 12) {
                          var5 = LogoMeshAndSoftwareDrawing.field_g;
                          if (this.field_e.isHomePressed((byte) 82)) {
                            LogoMeshAndSoftwareDrawing.field_g = 0;
                          }
                          if (this.field_e.isEndPressed(-104)) {
                            LogoMeshAndSoftwareDrawing.field_g = 64;
                          }
                          if (this.field_e.isPointerHeld(0)) {
                            var6 = 9 + (64 + ArchiveIndex.field_e);
                            var7 = (this.getMenuItemRight(param2, param0) + this.getMenuItemLeft((byte) 77, param0) - var6 >> 1) + ArchiveIndex.field_e + 8;
                            var8 = AgeAndAchievementMenuResources.field_d - var7;
                            if (0 < var8) {
                              if (var8 < 64) {
                                LogoMeshAndSoftwareDrawing.field_g = var8;
                              } else {
                                LogoMeshAndSoftwareDrawing.field_g = 64;
                              }
                            } else {
                              LogoMeshAndSoftwareDrawing.field_g = 0;
                            }
                          }
                          if (this.field_e.isLeftPressed((byte) -59)) {
                            LogoMeshAndSoftwareDrawing.field_g = LogoMeshAndSoftwareDrawing.field_g - 8;
                            if (LogoMeshAndSoftwareDrawing.field_g < 0) {
                              LogoMeshAndSoftwareDrawing.field_g = 0;
                            }
                          }
                          if (this.field_e.isRightPressed((byte) 5)) {
                            LogoMeshAndSoftwareDrawing.field_g = LogoMeshAndSoftwareDrawing.field_g + 8;
                            if (LogoMeshAndSoftwareDrawing.field_g > 64) {
                              LogoMeshAndSoftwareDrawing.field_g = 64;
                            }
                          }
                          if (~var5 != ~LogoMeshAndSoftwareDrawing.field_g) {
                            LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                          }
                        } else {
                          if (13 == var5) {
                            var5 = ByteArrayPoolSupport.field_b;
                            if (this.field_e.isHomePressed((byte) -92)) {
                              ByteArrayPoolSupport.field_b = 0;
                            }
                            if (this.field_e.isEndPressed(-104)) {
                              ByteArrayPoolSupport.field_b = 128;
                            }
                            if (this.field_e.isPointerHeld(0)) {
                              var6 = 64 + (ArchiveIndex.field_e + 9);
                              var7 = 8 + ((-var6 + (this.getMenuItemRight(true, param0) + this.getMenuItemLeft((byte) 123, param0)) >> 1) + ArchiveIndex.field_e);
                              var8 = -var7 + AgeAndAchievementMenuResources.field_d << 1;
                              if (var8 <= 0) {
                                ByteArrayPoolSupport.field_b = 0;
                              } else {
                                if (var8 >= 128) {
                                  ByteArrayPoolSupport.field_b = 128;
                                } else {
                                  ByteArrayPoolSupport.field_b = var8;
                                }
                              }
                            }
                            if (this.field_e.isLeftPressed((byte) -84)) {
                              ByteArrayPoolSupport.field_b = ByteArrayPoolSupport.field_b - 16;
                              if (ByteArrayPoolSupport.field_b < 0) {
                                ByteArrayPoolSupport.field_b = 0;
                              }
                            }
                            if (this.field_e.isRightPressed((byte) 62)) {
                              ByteArrayPoolSupport.field_b = ByteArrayPoolSupport.field_b + 16;
                              if (ByteArrayPoolSupport.field_b > 128) {
                                ByteArrayPoolSupport.field_b = 128;
                              }
                            }
                            if ((var5 != ByteArrayPoolSupport.field_b)) {
                              ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
                            }
                            break regionExit1;
                          }
                          if (var5 == 4) {
                            if (this.field_e.isActivationRequested(-84)) {
                              if (MenuSelectionInput.field_a == null) {
                                var5 = param1 ? 1 : 0;
                                NanoFrameTimer.applyAccountOverlayTheme(240, 12, 22, DisplayMode.field_f, 18, 320, DisplayMode.field_f, 12, PowerupDescriptionsAndTypes.field_b, -11, 12, var5 != 0);
                              } else {
                                PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
                              }
                              LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                            }
                          } else {
                            switch (var5) {
                              case 7:
                                if (!this.field_e.isActivationRequested(-84)) {
                                  break;
                                }
                                if (MouseWheelSource.field_c >= 0) {
                                  FrameTimer.field_e.field_k = 0;
                                  MouseWheelSource.field_c = 0;
                                  DraggableWidgetContainer.field_G = 0;
                                  if (null != QuickChatHelpAndProjection.field_a) {
                                    QuickChatHelpAndProjection.field_a.fadeOutAndUnlink(6000);
                                    QuickChatHelpAndProjection.field_a = null;
                                  }
                                  if (AccountCreationResultPanel.field_tb != null) {
                                    DisplayMode.field_k.removeChildStream(AccountCreationResultPanel.field_tb);
                                    AccountCreationResultPanel.field_tb = null;
                                  }
                                  LoginMethodCookie.playSoundEffect(FullscreenCountdownAndTooltipState.field_l, 12, 0, 12, 50);
                                }
                                DraggableWidgetContainer.field_C = 0;
                                UsernameLoginCredentials.transitionToMenu(-116, -1, param1);
                                LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                break;
                              case 9:
                                if (!this.field_e.isActivationRequested(-84)) {
                                  break;
                                }
                                RasterAndIndexedSpriteHelpers.field_a = 1;
                                LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                break;
                              case 10:
                                if (!this.field_e.isActivationRequested(-84)) {
                                  break;
                                }
                                RasterAndIndexedSpriteHelpers.field_a = 2;
                                LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                break;
                              case 17:
                                if (this.field_e.isActivationRequested(-84) &&
                                  this.isMenuItemEnabled((byte) -118, param0)) {
                                  AccountIdentifierAndBytePoolState.field_k = AccountIdentifierAndBytePoolState.field_k - 1;
                                  LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                }
                                break;
                              case 18:
                                if (this.field_e.isActivationRequested(-84) &&
                                  this.isMenuItemEnabled((byte) -103, param0)) {
                                  AccountIdentifierAndBytePoolState.field_k = AccountIdentifierAndBytePoolState.field_k + 1;
                                  LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                }
                                break;
                              case 11:
                                if (!this.field_e.isActivationRequested(-84)) {
                                  break;
                                }
                                if (MenuSelectionInput.field_a != null) {
                                  PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
                                }
                                TextLineMetrics.openQuitPage(DelayedPacketAndLoginHelpers.getActiveApplet(113), 337033697);
                                LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                break;
                              default:
                                break;
                              case 21:
                                if (this.field_e.isActivationRequested(-84)) {
                                  if (MenuSelectionInput.field_a != null) {
                                    PendingHighscoreSubmission.exitFullscreenAndRestoreCanvas(0);
                                  }
                                  LoginScreenState.openSubscriptionPage(false, DelayedPacketAndLoginHelpers.getActiveApplet(94));
                                  LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                }
                                break;
                              case 15:
                                if (this.field_e.isActivationRequested(-84)) {
                                  if (this.field_f != 4 &&
                                    this.field_f != 2) {
                                    if (6 == this.field_f) {
                                      PendingRankingTableRequest.beginAccountMenuFade(5, (byte) 60, 6);
                                    }
                                  } else {
                                    PendingRankingTableRequest.beginAccountMenuFade(this.field_f, (byte) 60, this.field_f);
                                  }
                                  LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                }
                                break;
                              case 8:
                                if (this.field_e.isActivationRequested(-84)) {
                                  RasterAndIndexedSpriteHelpers.field_a = 0;
                                  LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                                }
                                break;
                            }
                          }
                        }
                      }
                    } else {
                      if (this.field_e.isActivationRequested(-84)) {
                        UsernameLoginCredentials.transitionToMenu(-117, 2, param1);
                        LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                      }
                    }
                  }
                } else {
                  if (this.field_e.isActivationRequested(-84)) {
                    UsernameLoginCredentials.transitionToMenu(-98, 7, param1);
                    DirectByteStorage.resetMembershipSlideshow(0, true);
                    ValidationStatusIcon.field_H = 0;
                    BenefitsScreenResources.field_c = 0;
                    SecondaryNodeDeque.field_e.clear(23505);
                    PasswordErrorAndFrameResources.field_a.clear(23505);
                    LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
                  }
                }
              }
            } else {
              if (this.field_e.isActivationRequested(-84)) {
                UsernameLoginCredentials.transitionToMenu(-126, -1, param1);
                stackIn_72_0 = (AccountMenuAndOfferState.field_d > 0) ? 0 : 7;
                ProgressDialog.field_cb = stackIn_72_0;
                if (ProgressDialog.field_cb == 7) {
                  DirectByteStorage.resetMembershipSlideshow(0, true);
                }
                LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
              }
            }
          } else {
            if (this.field_e.isActivationRequested(-84)) {
              LoadingTextAndAchievementArtwork.field_a = null;
              StartupAndTriangleRenderingSupport.field_f = null;
              UsernameLoginCredentials.transitionToMenu(-98, -1, param1);
              stackIn_42_0 = (AccountMenuAndOfferState.field_d <= 0) ? 7 : 0;
              ProgressDialog.field_cb = stackIn_42_0;
              if (ProgressDialog.field_cb == 7) {
                DirectByteStorage.resetMembershipSlideshow(0, true);
              }
              StartupAssetLoadingSequence.field_e = 0;
              ScoreAndInputEventState.field_a = 0;
              TextFieldValidator.field_h = 0;
              BrowserCookieAndGameResources.field_e = 0;
              AccountRequestState.field_d = WhirlpoolHasher.field_l + 1;
              if (PowerupDescriptionsAndTypes.field_a) {
                SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i - 1;
                PowerupDescriptionsAndTypes.field_a = false;
                DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - 1;
              }
              DisplayMode.field_j = 0;
              HighscoreAndBackdropResources.field_g = true;
              StartupAndTriangleRenderingSupport.field_f = null;
              ValidationStatusIcon.field_H = 0;
              if (WhirlpoolHasher.field_l == 2) {
                DisplayMode.field_j = 1;
              }
              DialogFrameAndLogoTiming.field_e = DialogFrameAndLogoTiming.field_e - (BitPacketBuffer.field_k << 1);
              MatchingFieldValidator.field_m = 1;
              ClientExceptionSupport.field_c = 0;
              MouseWheelSource.field_c = 2;
              AccountValidationResult.field_e = 0;
              BitPacketBuffer.field_k = 0;
              Windows1252AndPowerupState.field_c = -3;
              field_j = 5;
              DiskArchiveRequest.field_y = 10;
              DelayedPcmStream.field_n = 0;
              SpriteBackedWidgetStyle.field_i = SpriteBackedWidgetStyle.field_i + PendingAchievementStatusRequest.field_h;
              PulseLaserAndInputState.field_b = 2;
              PendingAchievementStatusRequest.field_h = 0;
              FrameTimer.field_e.field_f = 320;
              RotarySelectorRenderer.field_l = 128;
              FrameTimer.field_e.field_z = 0;
              SpriteState.field_p = 0;
              stackIn_51_0 = (PendingAchievementStatusRequest.field_h == 0);
              DelayedIncomingPacket.field_j = stackIn_51_0;
              FrameTimer.field_e.field_k = 1;
              FrameTimer.field_e.field_n = 0;
              DraggableWidgetContainer.field_G = 0;
              AlphaWidgetContainer.field_C = 0;
              FrameTimer.field_e.field_u = 580;
              UtcCalendarAndPacketHelpers.field_d = 0;
              var5_ref_bf = (PlayfieldEntity) (AccountRegistrationPanel.field_y.beginForward(-3905));
              while (var5_ref_bf != null) {
                if (var5_ref_bf != FrameTimer.field_e) {
                  var5_ref_bf.unlink(4);
                }
                var5_ref_bf = (PlayfieldEntity) (AccountRegistrationPanel.field_y.nextForward(-16913));
              }
              for (var5 = 0; var5 < FullscreenFocusCanvas.field_c.length; var5++) {
                FullscreenFocusCanvas.field_c[var5] = null;
              }
              RichTextLayout.field_m = 0;
              WhirlpoolHasher.field_e = 0;
              StandardContentDialog.field_gb = 0;
              if (WhirlpoolHasher.field_l > 0) {
                RichTextLayout.field_m = 1;
              }
              if (null != ResizableModalDialog.field_P) {
                ArchiveProvider.field_f.removeOwnedListener(ResizableModalDialog.field_P);
                ResizableModalDialog.field_P.resetWhileDetached();
                if (RotarySelectorRenderer.field_f != ResizableModalDialog.field_P) {
                  ResizableModalDialog.field_P = RotarySelectorRenderer.field_f;
                } else {
                  ResizableModalDialog.field_P = WeightedObjectCache.field_a;
                }
                ArchiveProvider.field_f.addListener(ResizableModalDialog.field_P);
                ResizableModalDialog.field_P.setTrackerPlaybackGain(ByteArrayPoolSupport.field_b);
              }
              LoginMethodCookie.playSoundEffect(255, 12, 0, 12, 50);
            }
          }
        }
    }

    final static void configureMenuButtonStyles(HighscoreAndBackdropResources param0, HighscoreAndBackdropResources param1, int param2, int param3, int param4, int param5) {
        ResizableModalDialog.field_S = param4;
        AlphaWidgetContainer.field_y = param0;
        ByteArrayPoolSupport.field_h = param2;
        ReflectionReplyAndUiResources.field_i = param5;
        if (param3 >= -5) {
          return;
        }
        try {
          LoginAccountCreationResources.field_d = param1;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "jl.R(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ')');
        }
    }

    private final void drawAchievementPanel(boolean param0, byte param1) {
        int var11 = 0;
        int stackIn_3_0 = 0;
        int stackIn_40_0 = 0;
        int stackIn_40_1 = 0;
        int stackIn_49_0 = 0;
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int var9;
        int var10;
        int var12;
        int var3Lifetime1;
        int var7Lifetime1;
        int stackIn_40_0Lifetime1;
        int stackIn_40_1Lifetime1;
        var12 = StarCannon.field_A;
        IntrusiveDequeIterator.drawNineSliceFrame(95, DisplayMode.field_f, (byte) 44, 136, 368, 122);
        var3 = 164;
        var4 = 134;
        if (param0) {
          stackIn_3_0 = ValidationStatusIcon.field_H;
        } else {
          stackIn_3_0 = BenefitsScreenResources.field_c;
        }
        var5 = stackIn_3_0;
        if ((32 & var5) == 0) {
          var3 += 20;
        }
        var6 = -1;
        if (param1 != 15) {
          return;
        }
        var7 = 0;
        while (AgeValidator.field_j.length > var7) {
          stackIn_40_0 = var7;
          stackIn_40_1 = 6;
          if (stackIn_40_0 != stackIn_40_1) {
            var3 += 40;
          } else {
            var4 += 40;
            var3 = 144;
          }
          boolean decompiledFrameRemainder0 = true;
          if ((1 << var7 & var5) == 0) {
            decompiledFrameRemainder0 = !(param0);
            if ((decompiledFrameRemainder0) &&
              (decompiledFrameRemainder0 = (var7 != 5))) {
              if (AccountMenuAndOfferState.field_d <= 0 &&
                (340 & 1 << var7) != 0) {
                AccountSessionAndAchievementIconState.field_a.drawQuarterSizeAveraged(var3, var4);
              } else {
                ProgressDialog.field_V.drawQuarterSizeAveraged(var3, var4);
              }
            }
          } else {
            LoadingTextAndAchievementArtwork.field_c[var7].drawQuarterSizeAveraged(var3, var4);
          }
          if (decompiledFrameRemainder0) {
            if (var3 <= AgeAndAchievementMenuResources.field_d &&
              AgeAndAchievementMenuResources.field_d <= var3 + 32 &&
              var4 <= PowerupGuideAndOverlaySupport.field_c &&
              (var4 + 32) >= PowerupGuideAndOverlaySupport.field_c) {
              var6 = var7;
              SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var3, -2 + var4, 36, 36, 6, 8421504);
            }
            if (var3 <= this.field_i &&
              this.field_i <= 32 + var3 &&
              var4 <= this.field_l &&
              this.field_l <= (32 + var4)) {
              this.field_i = -1;
              if (~var7 == ~this.field_g) {
                this.field_g = -1;
              } else {
                this.field_g = var7;
              }
            }
            if (var7 == this.field_g) {
              SoftwareRasterizer.drawRoundedRectangleOutline(-2 + var3, -2 + var4, 36, 36, 6, 65535);
            }
          }
          var7++;
        }
        stackIn_40_0Lifetime1 = -1;
        stackIn_40_1Lifetime1 = ~this.field_g;
        if (stackIn_40_0Lifetime1 >= stackIn_40_1Lifetime1) {
          var6 = this.field_g;
        }
        IntrusiveDequeIterator.drawNineSliceFrame(128 + ((DropTargetWidgetContainer.field_y.field_r + DropTargetWidgetContainer.field_y.field_q << 1) + DropTargetWidgetContainer.field_y.field_p), DisplayMode.field_f, (byte) 14, 118, 408, 241 - DropTargetWidgetContainer.field_y.field_p);
        if (var6 != -1) {
          var7Lifetime1 = DropTargetWidgetContainer.field_y.field_q + DropTargetWidgetContainer.field_y.field_r;
          DropTargetWidgetContainer.field_y.drawCentred(AgeValidator.field_j[var6], 320, 247, 16777215, -1);
          var8 = 2 + var7Lifetime1;
          stackIn_49_0 = ((var5 & 1 << var6) == 0) ? 0 : 1;
          var9 = stackIn_49_0;
          if (var9 != 0) {
            DropTargetWidgetContainer.field_y.drawCentred(PendingAchievementStatusRequest.field_f, 320, 247 + var8, 16777215, -1);
          } else {
            DropTargetWidgetContainer.field_y.drawCentred(AccountValidationResult.field_c, 320, var8 + 247, 16727871, -1);
          }
          var10 = (var8 << 1) + 247;
          if (var9 == 0) {
            if (AccountMenuAndOfferState.field_d <= 0 &&
              (1 << var6 & 340) != 0) {
              AccountSessionAndAchievementIconState.field_a.draw(128, -18 + var10);
            } else {
              ProgressDialog.field_V.draw(128, var10 - 18);
            }
          } else {
            LoadingTextAndAchievementArtwork.field_c[var6].draw(128, var10 - 18);
          }
          var10 = var10 + DropTargetWidgetContainer.field_y.field_p;
          var10 = var10 + ((var8 >> 1) + DropTargetWidgetContainer.field_y.drawParagraph(EmailLoginCredentials.field_h[var6], 276, var10 - DropTargetWidgetContainer.field_y.field_p, 236, 1000, 65535, -1, 0, 0, var8) * var8);
          DropTargetWidgetContainer.field_y.drawString(LoginIdentifier.field_f + LoginCredentialType.field_b[var6] * 100, 276, var10, 65535, -1);
          var10 = var10 + ((var8 >> 1) + var8);
          var3Lifetime1 = 276;
          DropTargetWidgetContainer.field_y.drawString(SoundCache.field_g, var3Lifetime1, var10, 65535, -1);
          var3Lifetime1 = var3Lifetime1 + DropTargetWidgetContainer.field_y.stringWidth(SoundCache.field_g);
          for (var11 = 0; var11 < LoginCredentialType.field_b[var6]; var11++) {
            RadialSelectorWidget.field_J.draw(var3Lifetime1, -DropTargetWidgetContainer.field_y.field_p + var10);
            var3Lifetime1 = var3Lifetime1 + RadialSelectorWidget.field_J.field_u / 3;
          }
          return;
        }
        if (!MouseInput.isOfflineMode(33)) {
          DropTargetWidgetContainer.field_y.drawCentred(DisplayMode.field_a, 320, 247 + DropTargetWidgetContainer.field_y.field_p * 5, 65535, -1);
        } else {
          DropTargetWidgetContainer.field_y.drawCentred(DisplayMode.field_a, 320, DropTargetWidgetContainer.field_y.field_p * 4 + 247, 65535, -1);
          DropTargetWidgetContainer.field_y.drawCentred(MenuSelectionInput.field_g, 320, 247 + 7 * DropTargetWidgetContainer.field_y.field_p, 65535, -1);
        }
        return;
    }

    final void initializeMenuSelection(boolean param0, int param1) {
        int var3 = param1;
        if (this.field_f == 7) {
          var3 = -1;
        }
        if (0 == this.field_f &&
          this.field_e.field_k != -1) {
          var3 = this.field_e.field_k;
        }
        if (1 == this.field_f && this.field_e.field_k != -1 &&
          StarCannon.field_z != -1) {
          var3 = this.field_e.field_k;
        }
        if (this.field_f == 3) {
          var3 = 2;
        }
        this.field_e.initializeSelection(false, param0, var3, this.findMenuItemAt(AgeAndAchievementMenuResources.field_d, PowerupGuideAndOverlaySupport.field_c, param1 ^ -24332));
        this.field_g = -1;
        if (this.field_f == 2) {
          LoadingTextAndAchievementArtwork.field_a = null;
        }
    }

    private final int getMenuItemRight(boolean param0, int param1) {
        int var3;
        int var3Lifetime1;
        if (this.field_f == 2 &&
          !MouseInput.isOfflineMode(104)) {
          if (param1 == 3) {
            param1 = 2;
          }
          var3 = -AccountTextComparisonAndLayout.field_c[this.field_f] + KeyboardAndBackdropState.field_c[this.field_f] >> 1;
          return (param1 - 1) * 140 + 320 - var3;
        }
        if (this.field_f == 3) {
          var3Lifetime1 = -AccountTextComparisonAndLayout.field_c[this.field_f] + KeyboardAndBackdropState.field_c[this.field_f] >> 1;
          return -var3Lifetime1 + 180 * (-1 + param1) + 320;
        }
        if (2 == this.field_f) {
          if (param1 != 0) {
            return -AccountTextComparisonAndLayout.field_c[this.field_f] + (630 - PowerupDescriptionsAndTypes.field_b.stringWidth(LoginMethodCookie.field_c[SecondaryNodeQueueWithCursor.field_c[this.field_f][param1]]));
          }
          return AccountTextComparisonAndLayout.field_c[this.field_f] - 10;
        }
        if (!param0) {
          this.updateMenuInput(14);
        }
        if (this.field_f == 4 &&
          MouseInput.isOfflineMode(40) &&
          param1 == 0) {
          return -10 + AccountTextComparisonAndLayout.field_c[this.field_f];
        }
        if (this.field_f == 5 &&
          0 == param1) {
          return -10 + AccountTextComparisonAndLayout.field_c[this.field_f];
        }
        if (4 != this.field_f &&
          this.field_f != 5) {
          return AccountTextComparisonAndLayout.field_c[this.field_f];
        }
        return 630 - AccountTextComparisonAndLayout.field_c[this.field_f] - PowerupDescriptionsAndTypes.field_b.stringWidth(LoginMethodCookie.field_c[SecondaryNodeQueueWithCursor.field_c[this.field_f][param1]]);
    }

    final static IndexedSprite loadIndexedSpriteById(int param0, ResourceArchive param1, byte param2, int param3) {
        RuntimeException var4 = null;
        IndexedSprite stackIn_5_0 = null;
        IndexedSprite stackIn_7_0 = null;
        RuntimeException stackIn_10_0 = null;
        StringBuilder stackIn_10_1 = null;
        String stackIn_11_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!AccountValidationResult.decodeArchivedSpriteSheet((byte) -82, param0, param3, param1)) {
            return null;
          }
          if (param2 == 64) {
            stackIn_7_0 = TooltipAndIndexedSpriteSupport.buildFirstDecodedIndexedSprite(14609);
            return stackIn_7_0;
          }
          stackIn_5_0 = (IndexedSprite) null;
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_10_0 = var4;
          stackIn_10_1 = new StringBuilder().append("jl.L(").append(param0).append(',');
          if (param1 == null) {
            stackIn_11_2 = "null";
          } else {
            stackIn_11_2 = "{...}";
          }
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) stackIn_10_0), ((StringBuilder) (Object) stackIn_10_1).append(stackIn_11_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    private final int getMenuItemHeight(int param0, int param1) {
        int discarded$0 = 0;
        if (param0 > -49) {
          discarded$0 = this.getMenuItemHeight(34, -114);
        }
        return HuffmanDecoder.field_c[this.field_f] <= 30 ? HuffmanDecoder.field_c[this.field_f] : 30;
    }

    private final boolean isMenuItemEnabled(byte param0, int param1) {
        boolean discarded$0 = false;
        if (this.field_f == 3) {
          if (param1 == 0 &&
            AccountIdentifierAndBytePoolState.field_k == 0) {
            return false;
          }
          if (2 == param1 &&
            3 == AccountIdentifierAndBytePoolState.field_k) {
            return false;
          }
        }
        if (param0 >= -78) {
          discarded$0 = this.isMenuItemEnabled((byte) 49, 106);
          return true;
        }
        return true;
    }

    private final int getMenuItemTop(byte param0, int param1) {
        if (this.field_f == 2 &&
          !MouseInput.isOfflineMode(60)) {
          if (param1 < 3) {
            return TooltipAndIndexedSpriteSupport.field_a[this.field_f];
          }
          return TooltipAndIndexedSpriteSupport.field_a[this.field_f] + HuffmanDecoder.field_c[this.field_f];
        }
        if (2 != this.field_f &&
          this.field_f != 3 &&
          this.field_f != 4 &&
          this.field_f != 5) {
          if (param0 <= -107) {
            return TooltipAndIndexedSpriteSupport.field_a[this.field_f] + HuffmanDecoder.field_c[this.field_f] * param1;
          }
          return 104;
        }
        return TooltipAndIndexedSpriteSupport.field_a[this.field_f];
    }

    private final int findMenuItemAt(int param0, int param1, int param2) {
        int var4 = 0;
        int var5;
        int var6;
        boolean stackIn_15_0 = false;
        var6 = StarCannon.field_A;
        if (7 != this.field_f) {
        }
        if (param2 != -24332) {
          field_k = (String) null;
        }
        for (var4 = 0; SecondaryNodeQueueWithCursor.field_c[this.field_f].length > var4; var4++) {
          var5 = this.getMenuItemTop((byte) -123, var4);
          stackIn_15_0 = this.isMenuItemEnabled((byte) -87, var4);
          if (stackIn_15_0 &&
            this.getMenuItemRight(true, var4) <= param0 &&
            param0 < this.getMenuItemLeft((byte) 80, var4) &&
            param1 >= var5 &&
            param1 < var5 + this.getMenuItemHeight(param2 + 24279, var4)) {
            return var4;
          }
        }
        return -1;
    }

    MenuScreen(int param0) {
        this.field_i = -1;
        this.field_g = -1;
        this.field_f = param0;
        this.field_e = new MenuSelectionInput(SecondaryNodeQueueWithCursor.field_c[param0].length);
    }

    private final void drawHighscoreTable(int param0) {
        String stackIn_30_0 = null;
        String var3;
        PendingRankingTableRequest var4_ref_vc;
        int var4;
        String[] var5;
        int var7;
        int var8;
        int var9;
        String var10;
        int var10_int;
        int var11;
        int var12;
        String var13;
        int var14;
        BinaryBitmapFont var15;
        BinaryBitmapFont var16;
        int[] var20;
        int var9Lifetime1;
        String stackIn_30_0Lifetime1;
        BinaryBitmapFont var15Lifetime1;
        var14 = StarCannon.field_A;
        var15 = DropTargetWidgetContainer.field_y;
        var16 = var15;
        if (param0 != -24071) {
          return;
        }
        regionExit1: {
          if (!MouseInput.isOfflineMode(73)) {
            if (LoadingTextAndAchievementArtwork.field_a == null) {
              LoadingTextAndAchievementArtwork.field_a = DisplayNameSelectionPanel.getOrRequestRankingTable(3, 1, 1, -84, 10);
            }
            var4_ref_vc = LoadingTextAndAchievementArtwork.field_a;
            if (!var4_ref_vc.field_j) {
              var3 = IntrusiveDequeIterator.field_a;
            } else {
              if (null != var4_ref_vc.field_n) {
                var3 = HuffmanDecoder.field_a;
                var5 = var4_ref_vc.field_n[RasterAndIndexedSpriteHelpers.field_a];
                var20 = var4_ref_vc.field_o[RasterAndIndexedSpriteHelpers.field_a];
                var7 = DraggableWidgetContainer.findSubmittedScoreRow(RasterAndIndexedSpriteHelpers.field_a, -1, StartupAndTriangleRenderingSupport.field_f, var4_ref_vc);
                var8 = var16.field_p + 120;
                var9 = 0;
                while (var9 < 10) {
                  stackIn_30_0 = var5[var9];
                  if (stackIn_30_0 != null) {
                    var10_int = 16777215;
                    var11 = var20[var9];
                    if (~var7 == ~var9) {
                      var10_int = 65535;
                    }
                    var15Lifetime1 = var16;
                    var16.drawRightAligned(var9 + 1 + ". ", 180, var8, var10_int, -1);
                    var15Lifetime1.drawString(var5[var9], 180, var8, var10_int, -1);
                    var12 = var11 % 3;
                    if (var12 != 0) {
                      if (var12 != 1) {
                        var13 = BufferedRandomAccessFile.field_j;
                      } else {
                        var13 = MeshVertexData.field_l;
                      }
                    } else {
                      var13 = QuickChatDefinitionCache.field_a;
                    }
                    var16.drawCentred(var13, 355, var8, var10_int, -1);
                    var16.drawRightAligned(Integer.toString(var11 / 3), 480, var8, var10_int, -1);
                    var3 = "";
                  }
                  var8 += 20;
                  var9++;
                }
                if (null != StartupAndTriangleRenderingSupport.field_f &&
                  var7 == -1) {
                  var16.drawString(AccountIdentifierAndBytePoolState.field_i, 180, var8, 65535, -1);
                  var9Lifetime1 = NameSuggestionsPanel.field_C % 3;
                  if (0 != var9Lifetime1) {
                    if (var9Lifetime1 == 1) {
                      var10 = MeshVertexData.field_l;
                    } else {
                      var10 = BufferedRandomAccessFile.field_j;
                    }
                  } else {
                    stackIn_30_0Lifetime1 = QuickChatDefinitionCache.field_a;
                    var10 = stackIn_30_0Lifetime1;
                  }
                  var16.drawCentred(var10, 355, var8, 65535, -1);
                  var16.drawRightAligned(Integer.toString(NameSuggestionsPanel.field_C / 3), 480, var8, 65535, -1);
                }
                break regionExit1;
              }
              var3 = StatefulWidgetTheme.field_q;
            }
          } else {
            var3 = HuffmanDecoder.field_a;
          }
        }
        var4 = 120 - (-var16.field_p - 100);
        var16.drawCentred(var3, 330, var4, 33023, -1);
        if (MouseInput.isOfflineMode(89)) {
          var16.drawCentred(MenuSelectionInput.field_g, 320, 140 + var16.field_p + 120, 33023, -1);
        } else {
          var16.drawParagraph(ReflectionCheckRequest.field_u, this.getMenuItemRight(true, 0), TooltipAndIndexedSpriteSupport.field_a[this.field_f] + HuffmanDecoder.field_c[this.field_f], -AccountTextComparisonAndLayout.field_c[this.field_f] + (620 - KeyboardAndBackdropState.field_c[this.field_f]), 1000, 16777215, -1, 1, 0, var16.field_p + var16.field_q);
        }
        return;
    }

    final void updateMenuInput(int param0) {
        int stackIn_21_0 = 0;
        int stackIn_25_0 = 0;
        int stackIn_25_1 = 0;
        int var2;
        int var3;
        int stackIn_25_0Lifetime1;
        int stackIn_25_1Lifetime1;
        var3 = StarCannon.field_A;
        if (this.field_f == 7) {
          var2 = GzipDecompressor.updateMembershipSlides(true, param0 + 0);
          if (var2 == 3) {
            LoginScreenState.openSubscriptionPage(false, DelayedPacketAndLoginHelpers.getActiveApplet(94));
          }
          if (var2 == 1) {
            UsernameLoginCredentials.transitionToMenu(-102, 0, false);
          }
          if (var2 == 2) {
            UsernameLoginCredentials.transitionToMenu(param0 ^ -109, 0, true);
          }
        }
        while (LabeledWidgetContainer.pollKeyEvent((byte) -81)) {
          stackIn_25_0 = -14;
          stackIn_25_1 = ~MeshVertexData.field_B;
          if (stackIn_25_0 != stackIn_25_1) {
            this.updateMenuKeyboardSelection((byte) 101);
            if (this.field_e.field_k == -1) {
              continue;
            }
            this.handleMenuItemInput(this.field_e.field_k, false, true);
            continue;
          }
          if (this.field_f == 1) {
            UsernameLoginCredentials.transitionToMenu(-107, -1, false);
            stackIn_21_0 = (AccountMenuAndOfferState.field_d <= 0) ? 7 : 0;
            ProgressDialog.field_cb = stackIn_21_0;
            if (ProgressDialog.field_cb != 7) {
              continue;
            }
            DirectByteStorage.resetMembershipSlideshow(param0 + 0, true);
            continue;
          }
          if (this.field_f == 6) {
            continue;
          }
          if (this.field_f == 7) {
            continue;
          }
          UsernameLoginCredentials.transitionToMenu(param0 - 128, ProgressDialog.field_cb, false);
        }
        this.field_e.updatePointerSelection(this.findMenuItemAt(LoginPanel.field_B, ResizableModalDialog.field_Q, -24332), this.findMenuItemAt(AgeAndAchievementMenuResources.field_d, PowerupGuideAndOverlaySupport.field_c, -24332), 126);
        stackIn_25_0Lifetime1 = 0;
        stackIn_25_1Lifetime1 = ~this.field_e.field_k;
        if (stackIn_25_0Lifetime1 != stackIn_25_1Lifetime1) {
          this.handleMenuItemInput(this.field_e.field_k, true, true);
        }
        if (LoginDialogAndElapsedTime.field_a != param0) {
          this.field_i = LoginPanel.field_B;
          this.field_l = ResizableModalDialog.field_Q;
        }
        return;
    }

    static {
        field_b = new int[4];
        field_d = 4;
        field_h = 0;
        field_k = "Please try again in a few minutes.";
        field_a = new AccountRequestState();
    }
}
