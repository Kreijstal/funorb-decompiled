/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class GameMenuPage {
    private Sprite field_a;
    private int field_g;
    private Sprite[] field_f;
    private boolean field_d;
    int field_e;
    static int field_b;
    static String field_h;
    private int field_i;
    private MenuSelectionController field_c;

    final static byte[] readPackedByteArray(int param0, GamePacketBuffer param1, byte[] param2, byte param3) {
        byte[] stackIn_3_0 = null;
        byte[] stackIn_24_0 = null;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        StringBuilder stackIn_30_1 = null;
        String stackIn_31_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var7Lifetime1;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        try {
          if (param3 != 99) {
            stackIn_3_0 = (byte[]) null;
            return stackIn_3_0;
          }
          var4_int = param1.readBits(8, param0);
          if (var4_int == 0) {
            return null;
          }
          if (param2 == null ||
            param2.length != var4_int) {
            param2 = new byte[var4_int];
          }
          boolean decompiledFrameCompleted0 = true;
          boolean decompiledFrameCompleted1 = true;
          var5 = param1.readBits(8, 3);
          var6 = (byte)param1.readBits(8, 8);
          if (var5 <= 0) {
            var7 = 0;
            while (var4_int > var7) {
              param2[var7] = (byte)var6;
              var7++;
              if (var8 != 0) {
                decompiledFrameCompleted1 = false;
                break;
              }
            }
          }
          if ((decompiledFrameCompleted1) &&
            (!(var5 <= 0) ||
            var8 != 0)) {
            var7Lifetime1 = 0;
            while (var7Lifetime1 < var4_int) {
              stackIn_24_0 = (byte[]) (param2);
              if (var8 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
              stackIn_24_0[var7Lifetime1] = (byte)(var6 + param1.readBits(param3 - 91, var5));
              var7Lifetime1++;
            }
          }
          if (decompiledFrameCompleted0) {
            stackIn_24_0 = (byte[]) (param2);
          }
          return stackIn_24_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_27_0 = var4;
          stackIn_27_1 = new StringBuilder().append("kk.D(").append(param0).append(',');
          if (param1 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          stackIn_30_1 = ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(',');
          if (param2 == null) {
            stackIn_31_2 = "null";
          } else {
            stackIn_31_2 = "{...}";
          }
          throw StrongCacheValueEntry.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_30_1).append(stackIn_31_2).append(',').append(param3).append(')').toString());
        }
    }

    final void drawMenuPage(byte param0) {
        int discarded$0 = 0;
        int stackIn_23_0 = 0;
        BinaryBitmapFont stackIn_60_0 = null;
        boolean stackIn_61_1 = false;
        boolean stackIn_63_2;
        int stackIn_63_3;
        boolean stackIn_64_4 = false;
        BinaryBitmapFont stackIn_66_0 = null;
        int stackIn_66_1 = 0;
        boolean stackIn_67_2 = false;
        boolean stackIn_70_3 = false;
        BinaryBitmapFont stackIn_72_0 = null;
        boolean stackIn_73_1 = false;
        int stackIn_75_2 = 0;
        boolean stackIn_76_3 = false;
        int stackIn_93_1 = 0;
        int stackIn_93_2 = 0;
        boolean stackIn_94_3 = false;
        int var2_int = 0;
        Sprite var2 = null;
        int var3 = 0;
        BinaryBitmapFont var3_ref_vk = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var3Lifetime1;
        int var3Lifetime2;
        int var4Lifetime1;
        int var4Lifetime2;
        int var5Lifetime1;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        AchievementNoticeAndErrorSupport.field_i.drawOpaque(0, 0);
        var2_int = 0;
        do {
          if (480 <= var2_int) {
            PasswordValidator.field_q[MenuAnimationAndBitSupport.field_a].draw(-(PasswordValidator.field_q[0].field_m >> 1) + 80, DomainValidationAndNoticeSupport.field_b);
            break;
          }
          ModalDialogHost.field_F.draw(-(ModalDialogHost.field_F.field_m >> 1) + 80, var2_int);
          var2_int = var2_int + ModalDialogHost.field_F.field_n;
        } while (var6 == 0);
        var2_int = 0;
        do {
          if (var2_int >= 480) {
            PasswordValidator.field_q[NetworkArchiveRequest.field_r].drawFlippedHorizontal(-(PasswordValidator.field_q[0].field_m >> 1) + 560, ClientException.field_e);
            break;
          }
          ModalDialogHost.field_F.draw(560 - (ModalDialogHost.field_F.field_m >> 1), var2_int);
          var2_int = var2_int + ModalDialogHost.field_F.field_n;
        } while (var6 == 0);
        var2_int = 0;
        scanLoop1: while (true) {
          if (var2_int < TooltipAndWidgetTheme.field_j) {
            stackIn_23_0 = 0;
            if (var6 != 0) {
              break scanLoop1;
            }
            var3 = stackIn_23_0;
            while (var3 < 5) {
              SoftwareRasterizer.drawVerticalLineAlpha(ClientClockAndRandomSupport.nextBoundedRandomInt((byte) 25, 640), ClientClockAndRandomSupport.nextBoundedRandomInt((byte) -100, 100), ClientClockAndRandomSupport.nextBoundedRandomInt((byte) 19, 500), 9283525, 60);
              var3++;
            }
            SceneDistortionAndSpriteSupport.drawRadialDistortion(PasswordFieldPainter.field_x[var2_int][0] << 4, PasswordFieldPainter.field_x[var2_int][1] << 4, 128, 40000);
            var2_int++;
            continue scanLoop1;
          }
          stackIn_23_0 = param0;
          break;
        }
        if (stackIn_23_0 < 119) {
          discarded$0 = this.getOptionTop((byte) 24, -74);
        }
        if (this.field_g != 8 &&
          10 != this.field_g) {
          if (this.field_g == 9) {
            var2 = MenuArtworkAndPointerTiming.field_a[2];
          } else if (this.field_g != 4) {
            var2 = MenuArtworkAndPointerTiming.field_a[this.field_g];
          } else {
            var2 = MenuArtworkAndPointerTiming.field_a[3];
          }
        } else {
          var2 = MenuArtworkAndPointerTiming.field_a[5];
        }
        if (!ResourceArchive.isMessageDialogActive(false) &&
          !MouseAndClearanceState.pollConnectionLostState((byte) -125) &&
          !this.field_d &&
          20 >= this.field_i ||
          this.field_d &&
          this.field_i >= 0) {
          var3Lifetime1 = var2.field_n;
          var4 = this.field_i * 255 / 20;
          if (var4 > 255) {
            var4 = 255;
          }
          var5 = var4 - 40;
          if (0 > var5) {
            var5 = 0;
          }
          SceneDistortionAndSpriteSupport.drawSpriteWithVerticalOpacityGradient(var2, 320 - (var2.field_m >> 1), 0, var3Lifetime1, var4, var5);
          if (var6 != 0) {
            var2.draw(-(var2.field_m >> 1) + 320, 0);
          }
        } else {
          var2.draw(-(var2.field_m >> 1) + 320, 0);
        }
        boolean decompiledFrameRemainder0 = true;
        if (this.field_g != 2) {
          if (this.field_g == 3) {
            this.drawInstructionsOrTipsPanel((byte) 1, true);
            decompiledFrameRemainder0 = (var6 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (this.field_g == 4) {
              this.drawInstructionsOrTipsPanel((byte) 1, false);
              decompiledFrameRemainder0 = (var6 != 0);
            }
            if (decompiledFrameRemainder0) {
              if (this.field_g != 5) {
                if (6 != this.field_g &&
                  this.field_g != 10) {
                  if (this.field_g == 7) {
                    GuestPlayConfirmationForm.drawNineSliceFrame(120, 400, (byte) -119, NodeHashTableIterator.field_e, 180, 185);
                    var3_ref_vk = BoundedRandomAccessFile.field_e;
                    var4Lifetime1 = var3_ref_vk.field_C + 200;
                    var5Lifetime1 = 4 + (var3_ref_vk.field_j + var3_ref_vk.field_D);
                    var3_ref_vk.drawCentred(AccountIdCredentials.field_f, 320, var4Lifetime1, 1, -1);
                    stackIn_60_0 = var3_ref_vk;
                    stackIn_61_1 = (FrameTimer.field_b != 0);
                    stackIn_63_2 = false;
                    stackIn_63_3 = 22890;
                    stackIn_64_4 = (DebouncedFieldValidator.field_f.field_A != 0);
                    ((BinaryBitmapFont) (Object) stackIn_60_0).drawCentred(SignInPromptTextSupport.getSignInPromptText(stackIn_61_1, stackIn_63_2, stackIn_63_3, stackIn_64_4), 320, var4Lifetime1 + var5Lifetime1, 1, -1);
                    stackIn_66_0 = var3_ref_vk;
                    stackIn_66_1 = -88;
                    stackIn_67_2 = (0 != FrameTimer.field_b);
                    stackIn_70_3 = (DebouncedFieldValidator.field_f.field_A != 0);
                    ((BinaryBitmapFont) (Object) stackIn_66_0).drawCentred(AccountRequestState.getAlternativeButtonPromptPrefix(stackIn_66_1, stackIn_67_2, stackIn_70_3, false), 320, 20 + (var4Lifetime1 + var5Lifetime1 * 3), 1, -1);
                    stackIn_72_0 = var3_ref_vk;
                    stackIn_73_1 = (DebouncedFieldValidator.field_f.field_A != 0);
                    stackIn_75_2 = 122;
                    stackIn_76_3 = (FrameTimer.field_b != 0);
                    ((BinaryBitmapFont) (Object) stackIn_72_0).drawCentred(SceneDistortionAndSpriteSupport.getDiscardResultsPromptSuffixWithIntGuard(stackIn_73_1, stackIn_75_2, stackIn_76_3, false), 320, 20 + (var5Lifetime1 * 4 + var4Lifetime1 + 40), 1, -1);
                    decompiledFrameRemainder0 = (var6 != 0);
                  }
                  if (decompiledFrameRemainder0) {
                    if (this.field_g == 9) {
                      this.drawAccountRequiredPanel(119);
                      decompiledFrameRemainder0 = (var6 != 0);
                    }
                    if ((decompiledFrameRemainder0) &&
                      (this.field_g == 8)) {
                      GameAssetsAndSpriteSupport.drawAchievementPanel((byte) -122, this.field_i, false);
                      if (var6 != 0) {
                        GameAssetsAndSpriteSupport.drawAchievementPanel((byte) -101, this.field_i, true);
                        GameAssetsAndSpriteSupport.drawAchievementPanel((byte) -100, this.field_i, false);
                        this.drawHighscorePanel(69);
                      }
                    }
                  }
                } else {
                  GameAssetsAndSpriteSupport.drawAchievementPanel((byte) -101, this.field_i, true);
                  if (var6 != 0) {
                    GameAssetsAndSpriteSupport.drawAchievementPanel((byte) -100, this.field_i, false);
                    this.drawHighscorePanel(69);
                  }
                }
              } else {
                GameAssetsAndSpriteSupport.drawAchievementPanel((byte) -100, this.field_i, false);
                if (var6 != 0) {
                  this.drawHighscorePanel(69);
                }
              }
            }
          }
        } else {
          this.drawHighscorePanel(69);
        }
        var3Lifetime2 = 0;
        while (true) {
          if (!(this.field_c.field_i > var3Lifetime2)) {
            if (!ResourceArchive.isMessageDialogActive(false)) {
              return;
            }
            var3Lifetime2 = ChatMessage.field_a;
            break;
          }
          if (var6 == 0) {
            stackIn_93_1 = -1;
            stackIn_93_2 = var3Lifetime2;
            stackIn_94_3 = (this.field_c.field_a == var3Lifetime2);
            this.drawMenuOption(stackIn_93_1, stackIn_93_2, stackIn_94_3);
            var3Lifetime2++;
            continue;
          }
          break;
        }
        if (32 < var3Lifetime2) {
          var3Lifetime2 = 32;
        }
        var4Lifetime2 = ChatMessage.field_a * 3;
        if (var4Lifetime2 > 128) {
          var4Lifetime2 = 128;
        }
        this.darkenRasterColors(var3Lifetime2, (byte) 110, 0, var4Lifetime2, 0, 0, 0, 0);
        return;
    }

    public static void clearStaticReferences(byte param0) {
        field_h = null;
        if (param0 != -104) {
          field_h = (String) null;
        }
    }

    private final void drawInstructionsOrTipsPanel(byte param0, boolean param1) {
        String stackIn_12_0 = null;
        int stackIn_15_0 = 0;
        int stackIn_15_1 = 0;
        int var3;
        int var4;
        BinaryBitmapFont var5;
        int var6;
        int var7_int;
        String var7;
        int var8;
        int var9;
        var9 = MonkeyPuzzle2.field_F ? 1 : 0;
        this.field_a.bindAsRenderTarget();
        var3 = 380;
        var4 = 263;
        SoftwareRasterizer.fillRectangle(3, 3, var3 - 6, -6 + var4, 16249775);
        GuestPlayConfirmationForm.drawNineSliceFrame(0, var3, (byte) -124, NodeHashTableIterator.field_e, 0, var4);
        var5 = BoundedRandomAccessFile.field_e;
        var6 = 0;
        var7_int = DiskArchiveRequest.field_r / 8;
        if (param0 != 1) {
          return;
        }
        while (true) {
          if (var6 >= 8) {
            if (param1) {
              var5.drawParagraph(BytePayloadRequest.field_j, 15, 53, -30 + var3, var4, 1, -1, 0, 0, 14);
            } else {
              var6 = GamePacketBuffer.countMarkedTutorialHints(false);
              if (SoundEffectsAndAccountTextSupport.field_b) {
                stackIn_12_0 = NineSliceFrame.substituteIndexedPlaceholders(new String[]{Integer.toString(var6), Integer.toString(5)}, AccountCreationResultPanel.field_kb, true);
              } else {
                stackIn_12_0 = TrackerMusicModule.field_I;
              }
              var7 = stackIn_12_0;
              var5.drawParagraph(NineSliceFrame.substituteIndexedPlaceholders(new String[]{var7}, WeightedObjectCache.field_a, true), 14, 53, var3 - 30, var4, 1, -1, 0, 0, 14);
            }
            ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 118);
            var6 = this.field_i * var4 / 20;
            stackIn_15_0 = ~var6;
            stackIn_15_1 = ~var4;
            break;
          }
          var8 = 0;
          stackIn_15_0 = -33;
          stackIn_15_1 = ~(DiskArchiveRequest.field_r + var7_int * 6 & 63);
          if (var9 == 0) {
            if (stackIn_15_0 <= stackIn_15_1) {
              var8 = var7_int % 4;
            }
            DelayedIncomingPacket.field_f[0][var6 % 5][var8].draw(-160 + 40 * var6 + (var3 >> 1), 15);
            var6++;
            var7_int++;
            continue;
          }
          break;
        }
        if (stackIn_15_0 < stackIn_15_1) {
          var6 = var4;
        }
        this.field_a.drawScaled(130, (-var6 + var4 >> 1) + 104, var3, var6);
        return;
    }

    private final int getOptionLeft(int param0, byte param1) {
        int var3;
        boolean decompiledFrameRemainder0 = true;
        if (2 != this.field_g) {
          if ((3 == this.field_g ||
            this.field_g == 4) &&
            param0 >= 2) {
            var3 = CacheValueEntry.field_j[this.field_g][param0];
            if (19 == var3) {
              return 30 + (this.field_f[param0].field_m + VineAndMusicSupport.field_a[this.field_g]);
            }
            decompiledFrameRemainder0 = (var3 == 18);
            if (decompiledFrameRemainder0) {
              return VineAndMusicSupport.field_a[this.field_g] - 10 + (-this.field_f[param0].field_m - 20);
            }
          }
          if (decompiledFrameRemainder0) {
            return VineAndMusicSupport.field_a[this.field_g];
          }
        }
        if (param1 != 52) {
          return -100;
        }
        if (3 > param0) {
          return VineAndMusicSupport.field_a[this.field_g] + (20 + this.field_f[param0].field_m) * param0;
        }
        return 20 + this.field_f[param0].field_m + VineAndMusicSupport.field_a[this.field_g];
    }

    final void updatePointerSelection(boolean param0, boolean param1) {
        if (param1) {
          this.drawMenuPage((byte) -56);
        }
        this.field_c.resetPointerSelection((byte) 60, this.findOptionAt(-6, HighscoreAndAccountResponseSupport.field_a, PointerAndAppletSupport.field_a), param0);
    }

    private final void drawHighscorePanel(int param0) {
        int stackIn_23_0 = 0;
        int stackIn_23_1 = 0;
        int var2;
        int var3;
        BinaryBitmapFont var4;
        HighscoreTableRequest var5;
        String var6;
        String[] var7_ref_String__;
        int var7;
        int var8;
        int var9;
        int var10;
        int var11;
        int var12;
        int var13;
        int var14;
        Throwable var15;
        int[] var19;
        var14 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (FullscreenStatusDialog.field_S == null) {
          FullscreenStatusDialog.field_S = PcmResampler.getOrRequestHighscoreTable(41, 10, 3, 1, -114);
        }
        if (param0 < 39) {
          var15 = (Throwable) null;
          GameMenuPage.reportClientError((String) null, (byte) -126, (Throwable) null);
        }
        regionExit1: {
          this.field_a.bindAsRenderTarget();
          var2 = 380;
          var3 = 275;
          SoftwareRasterizer.fillRectangle(3, 3, var2 - 6, var3 - 6, 16249775);
          GuestPlayConfirmationForm.drawNineSliceFrame(0, var2, (byte) -12, NodeHashTableIterator.field_e, 0, var3);
          RichTextLayout.field_r.drawCentred(AccountRegistrationPanel.field_B[TooltipStateSupport.field_b], var2 >> 1, 30, 9330743, -1);
          var4 = BoundedRandomAccessFile.field_e;
          var5 = FullscreenStatusDialog.field_S;
          if (var5.field_l) {
            if (var5.field_g == null) {
              var6 = DistortionFalloffTables.field_b;
              if (var14 == 0) {
                break regionExit1;
              }
            }
            var6 = ValidatedTextField.field_O;
            var7_ref_String__ = var5.field_g[TooltipStateSupport.field_b];
            var19 = var5.field_i[TooltipStateSupport.field_b];
            var9 = HighscoreRowAndEmailSupport.findSubmittedHighscoreRow(0, var5, TooltipStateSupport.field_b, ProxyAuthenticationRequiredException.field_b);
            var10 = var4.field_C + 40;
            var11 = 0;
            scanLoop2: while (true) {
              if (var11 < 10) {
                stackIn_23_0 = ~(1 & var11);
                stackIn_23_1 = -1;
                if (var14 == 0) {
                  if (stackIn_23_0 == stackIn_23_1) {
                    SoftwareRasterizer.fillRectangleAlpha(13, -2 - var4.field_C + var10, 354, 18, 12303291, 80);
                  } else {
                    SoftwareRasterizer.fillRectangleAlpha(13, -2 + (-var4.field_C + var10), 354, 18, 14540253, 40);
                  }
                  if (null != var7_ref_String__[var11]) {
                    var12 = 1;
                    var13 = var19[var11];
                    if (~var9 == ~var11) {
                      var12 = 5683782;
                    }
                    var4.drawRightAligned(var11 + 1 + ". ", 30, var10, var12, -1);
                    var4.drawString(var7_ref_String__[var11], 30, var10, var12, -1);
                    var4.drawRightAligned(Integer.toString(var13), 360, var10, var12, -1);
                    var6 = "";
                  }
                  var10 += 18;
                  var11++;
                  continue;
                }
              } else {
                if (DebouncedFieldValidator.field_f == null) {
                  break scanLoop2;
                }
                stackIn_23_0 = var9;
                stackIn_23_1 = -1;
              }
              if (stackIn_23_0 == stackIn_23_1 &&
                0 != DebouncedFieldValidator.field_f.field_A) {
                var4.drawString(HighscoreAndMeshSupport.field_e, 30, var10, 5683782, -1);
                var4.drawRightAligned(Integer.toString(DebouncedFieldValidator.field_f.field_A), 360, var10, 5683782, -1);
              }
              break;
            }
            if (var14 != 0) {
              var6 = DisplayMode.field_h;
            }
          } else {
            var6 = DisplayMode.field_h;
          }
        }
        BoundedRandomAccessFile.field_e.drawParagraph(StartupLogoAndLoginSupport.field_c, 30, var3 - 37, -60 + var2, 40, 1, -1, 1, 0, 12);
        var7 = 137;
        RichTextLayout.field_r.drawCentred(var6, var2 / 2, var7, 9330743, -1);
        ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 116);
        var8 = var3 * this.field_i / 20;
        if (var8 > var3) {
          var8 = var3;
        }
        this.field_a.drawScaled(130, (-var8 + var3 >> 1) + 90, var2, var8);
    }

    final void tickMenuPage(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        var2 = -53 / ((param0 - 15) / 33);
        if (this.field_d) {
          this.field_i = this.field_i - 1;
          if (this.field_i <= 0) {
            if (-1 == this.field_e) {
              PreviousPageTextSupport.field_b = 50;
              Bzip2State.field_f = this.field_e;
              if (var4 == 0) {
                return;
              }
            }
            if (this.field_g == 5 ||
              this.field_g == 6 ||
              this.field_g == 8) {
              DraggableWidgetContainer.field_F = -1;
            }
            ProxyAuthenticationRequiredException.field_d[this.field_e].resetPageTransition((byte) -122);
            if (this.field_e == 2) {
              FullscreenStatusDialog.field_S = null;
            }
            var3 = MouseInputHandler.field_b;
            if (this.field_g != 1 ||
              this.field_e == 6 ||
              this.field_e == 10 ||
              2 == this.field_e) {
              if (1 == var3) {
                PendingGameProgressWrite.field_g = 1;
              }
              if ((1 != var3 ||
                var4 != 0) &&
                (var3 == 0)) {
                PendingGameProgressWrite.field_g = 0;
                if (var4 != 0) {
                  PendingGameProgressWrite.field_g = this.field_g;
                }
              }} else {
              PendingGameProgressWrite.field_g = this.field_g;
            }
            Bzip2State.field_f = this.field_e;
            MouseInputHandler.field_b = this.field_e;
          }
          return;
        }
        this.field_i = this.field_i + 1;
        if (20 > this.field_i) {
          return;
        }
        boolean decompiledNaturalLoopExit0 = false;
        while (!(decompiledNaturalLoopExit0 = (!AwtRasterBuffer.pollKeyboardEvent(-1)))) {
          if (13 == DropTargetWidgetContainer.field_H &&
            this.field_g != 0) {
            if (this.field_g == 7) {
              continue;
            }
            this.field_e = PendingGameProgressWrite.field_g;
            if (1 == this.field_g) {
              this.field_e = -1;
              EmailAvailabilityQuery.queueTutorialHint(0, true);
            }
            if (-1 == this.field_e) {
              continue;
            }
            ProxyAuthenticationRequiredException.field_d[this.field_e].resetPageTransition((byte) -89);
            if (var4 == 0) {
              continue;
            }
          }
          if (this.field_g == 2 ||
            this.field_g == 3 ||
            this.field_g == 4) {
            if (this.field_g != 2) {
              if (3 != this.field_g) {
                if (this.field_g == 4) {
                  this.field_c.captureKeyboardEvent((byte) 119);
                  this.field_c.setKeyboardSelection(this.navigateThreeOptionMenu(122), 83);
                  if (var4 != 0) {
                    this.field_c.captureKeyboardEvent((byte) 113);
                    this.field_c.setKeyboardSelection(this.navigateThreeOptionMenu(122), -58);
                    this.field_c.captureKeyboardEvent((byte) 107);
                    this.field_c.setKeyboardSelection(this.navigateMenuGrid(-99, 3), -117);
                    this.field_c.updateVerticalKeyboardSelection(0);
                  }
                }
              } else {
                this.field_c.captureKeyboardEvent((byte) 113);
                this.field_c.setKeyboardSelection(this.navigateThreeOptionMenu(122), -58);
                if (var4 != 0) {
                  this.field_c.captureKeyboardEvent((byte) 107);
                  this.field_c.setKeyboardSelection(this.navigateMenuGrid(-99, 3), -117);
                  this.field_c.updateVerticalKeyboardSelection(0);
                }
              }
            } else {
              this.field_c.captureKeyboardEvent((byte) 107);
              this.field_c.setKeyboardSelection(this.navigateMenuGrid(-99, 3), -117);
              if (var4 != 0) {
                this.field_c.updateVerticalKeyboardSelection(0);
              }
            }
          } else {
            this.field_c.updateVerticalKeyboardSelection(0);
          }
          if (this.field_c.field_a == -1) {
            continue;
          }
          this.activateMenuOption(this.field_c.field_a, false, 77);
          if (var4 == 0) {
            continue;
          }
          break;
        }
        if ((decompiledNaturalLoopExit0) &&
          (~this.field_e == ~this.field_g)) {
          this.field_c.updatePointerSelection(this.findOptionAt(-6, HighscoreAndAccountResponseSupport.field_a, PointerAndAppletSupport.field_a), this.findOptionAt(-6, DirectByteStorage.field_e, GameSocketAndFullscreenSupport.field_c), true);
          if (this.field_c.field_a != -1) {
            this.activateMenuOption(this.field_c.field_a, true, 59);
          }
          if (this.field_e != MouseInputHandler.field_b) {
            this.field_i = 20;
            if (this.field_e != -1) {
              ProxyAuthenticationRequiredException.field_d[this.field_e].updatePointerSelection(true, false);
            }
            this.field_d = true;
          }
          return;
        }
        if (this.field_e != -1) {
          ProxyAuthenticationRequiredException.field_d[this.field_e].updatePointerSelection(false, false);
        }
        this.field_d = true;
        this.field_i = 20;
        return;
    }

    final static void reportClientError(String param0, byte param1, Throwable param2) {
        try {
          PlatformTaskDispatcher stackIn_14_0;
          int stackIn_14_1;
          java.net.URL stackIn_14_2;
          java.net.URL stackIn_14_3;
          java.net.URL stackIn_14_4;
          StringBuilder stackIn_14_5;
          java.net.URL stackIn_15_2;
          java.net.URL stackIn_15_3;
          String stackIn_15_6;
          Throwable decompiledCaughtException = null;
          String var3 = null;
          Exception var3_ref = null;
          PlatformTask var4 = null;
          DataInputStream var5 = null;
          int var6 = 0;
          String var7 = null;
          String var8 = null;
          String var9 = null;
          String var10 = null;
          var6 = MonkeyPuzzle2.field_F ? 1 : 0;
          try {
            var3 = "";
            if (param2 != null) {
              var3 = BufferedSocket.formatCompactExceptionTrace(param2, (byte) 37);
            }
            if (param0 != null) {
              if (param2 != null) {
                var3 = var3 + " | ";
              }
              var3 = var3 + param0;
            }
            AchievementNoticeAndErrorSupport.printClientError(var3, (byte) 80);
            var7 = DisplayMode.replaceSubstring("%3a", 4, ":", var3);
            var8 = DisplayMode.replaceSubstring("%40", 4, "@", var7);
            var9 = DisplayMode.replaceSubstring("%26", 4, "&", var8);
            var10 = DisplayMode.replaceSubstring("%23", 4, "#", var9);
            if (SecondaryNodeDeque.field_e == null) {
              return;
            }
            stackIn_14_0 = LoginCredentialKind.field_c;
            stackIn_14_1 = 101;
            stackIn_14_2 = null;
            stackIn_14_3 = null;
            stackIn_14_4 = SecondaryNodeDeque.field_e.getCodeBase();
            stackIn_14_5 = new StringBuilder().append("clienterror.ws?c=").append(ArchiveSocketRequestState.field_c).append("&u=");
            if (null == DequeCursor.field_f) {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = "" + MouseWheelInput.field_b;
            } else {
              stackIn_15_2 = null;
              stackIn_15_3 = null;
              stackIn_15_6 = DequeCursor.field_f;
            }
            var4 = ((PlatformTaskDispatcher) (Object) stackIn_14_0).requestUrlStream((byte) stackIn_14_1, new java.net.URL(stackIn_14_4, ((StringBuilder) (Object) stackIn_14_5).append(stackIn_15_6).append("&v1=").append(PlatformTaskDispatcher.field_l).append("&v2=").append(PlatformTaskDispatcher.field_m).append("&e=").append(var10).toString()));
            scanLoop1: while (true) {
              if (0 == var4.status) {
                CheckboxWidget.sleepMillis(1L, false);
                if (var6 == 0) {
                  continue;
                }
              } else {
                if (var4.status != 1) {
                  break scanLoop1;
                }
              }
              var5 = (DataInputStream) (var4.result);
              var5.read();
              var5.close();
              break;
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3_ref = (Exception) (Object) decompiledCaughtException;
          }
          if (param1 < 56) {
            field_h = (String) null;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    private final void drawMenuOption(int param0, int param1, boolean param2) {
        String[] array$0 = null;
        String[] stackIn_6_0 = null;
        String[] stackIn_6_1 = null;
        int stackIn_6_2 = 0;
        String stackIn_7_3 = null;
        int stackIn_17_0 = 0;
        int stackIn_25_0 = 0;
        int var4;
        int var5;
        int var6;
        String var7;
        int var8;
        int var9;
        BinaryBitmapFont var10;
        int var11;
        int var12;
        int var13;
        int var14;
        int var11Lifetime1;
        var14 = MonkeyPuzzle2.field_F ? 1 : 0;
        var4 = this.getOptionTop((byte) -128, param1);
        var5 = this.getOptionLeft(param1, (byte) 52);
        var6 = CacheValueEntry.field_j[this.field_g][param1];
        var7 = SceneDistortionAndSpriteSupport.field_a[var6];
        if (var7 == null) {
          var7 = "ERROR: missing text";
        }
        if (var6 == 16) {
          array$0 = new String[1];
          stackIn_6_0 = array$0;
          stackIn_6_1 = array$0;
          stackIn_6_2 = 0;
          if (SoundEffectsAndAccountTextSupport.field_b) {
            stackIn_7_3 = IntHashTable.field_d;
          } else {
            stackIn_7_3 = GameSocketAndFullscreenSupport.field_b;
          }
          stackIn_6_1[stackIn_6_2] = stackIn_7_3;
          var7 = NineSliceFrame.substituteIndexedPlaceholders(stackIn_6_0, var7, true);
          if ((var14 != 0) && (var6 == 5 &&
            this.field_g == 2)) {
            var7 = BoundedRandomAccessFile.field_c;
          }
        } else {
          if (var6 == 5 &&
            this.field_g == 2) {
            var7 = BoundedRandomAccessFile.field_c;
          }
        }
        var8 = this.field_f[param1].field_m;
        if (param0 != -1) {
          return;
        }
        this.field_f[param1].bindAsRenderTarget();
        stackIn_17_0 = (param2) ? 5683782 : 1;
        var9 = stackIn_17_0;
        if (this.field_g != 7) {
          GuestPlayConfirmationForm.drawNineSliceFrame(0, var8, (byte) -33, NodeHashTableIterator.field_e, 0, 40);
        }
        var10 = RichTextLayout.field_r;
        if (var6 == 11 ||
          var6 == 12) {
          var11 = SharedInterfaceAssets.field_b + 137;
          var12 = -var11 + var8 >> 1;
          var12 = var12 + (SharedInterfaceAssets.field_b + 13);
          var10.drawRightAligned(var7, var12, var10.field_C, var9, -1);
          AccountNameEncodingAndStartupState.field_f.draw(var12, -6 + SliderPainter.field_b[this.field_g] / 2);
          if (var6 == 11) {
            stackIn_25_0 = DistortionFalloffTables.field_e;
          } else {
            stackIn_25_0 = IsaacRandom.field_e;
          }
          var13 = stackIn_25_0;
          HighscoreTableRequest.field_f.draw(146 * var13 / 256 - 2 + var12, 14);
          if (var14 != 0) {
            var10.drawCentred(var7, var8 >> 1, var10.field_C, var9, -1);
          }
        } else {
          var10.drawCentred(var7, var8 >> 1, var10.field_C, var9, -1);
        }
        ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 114);
        var11Lifetime1 = 40 * this.field_i / 20;
        if (var11Lifetime1 > 40 ||
          ResourceArchive.isMessageDialogActive(false)) {
          var11Lifetime1 = 40;
        }
        this.field_f[param1].drawScaled(var5, var4 + (40 - var11Lifetime1 >> 1), var8, var11Lifetime1);
        return;
    }

    private final int getOptionHeight(int param0, boolean param1) {
        if (!param1) {
          return -16;
        }
        return 40;
    }

    private final void drawAccountRequiredPanel(int param0) {
        this.field_a.bindAsRenderTarget();
        int var2 = 380;
        int var3 = 275;
        SoftwareRasterizer.fillRectangle(3, 3, -6 + var2, -6 + var3, 16249775);
        GuestPlayConfirmationForm.drawNineSliceFrame(0, var2, (byte) 64, NodeHashTableIterator.field_e, 0, var3);
        int var5 = 86 % ((53 - param0) / 61);
        int var4 = 90;
        RichTextLayout.field_r.drawParagraph(SceneModeSupport.field_c, 20, var4, -40 + var2, 200, 9330743, -1, 1, 0, 0);
        ClientRasterAndVectorSupport.field_a.setAsRasterTarget((byte) 127);
        int var6 = this.field_i * var3 / 20;
        if (var3 < var6) {
          var6 = var3;
        }
        this.field_a.drawScaled(130, 90 + (var3 - var6 >> 1), var2, var6);
    }

    private final int navigateThreeOptionMenu(int param0) {
        int var2;
        int var3;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 < 93) {
          this.activateMenuOption(121, true, 108);
        }
        boolean decompiledFrameRemainder0 = true;
        var2 = this.field_c.field_a;
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          DropTargetWidgetContainer.field_H == 96) {
          this.field_c.field_b = false;
          if (var2 < 0) {
            var2 = 0;
            decompiledFrameRemainder0 = (var3 != 0);
          }
          if (decompiledFrameRemainder0) {
            if (var2 != 1) {
              if (var2 != 0) {
                var2 = 1;
                if (var3 != 0) {
                  var2 = 2;
                }
              }
            } else {
              var2 = 2;
            }
          }
        }
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          DropTargetWidgetContainer.field_H == 97) {
          this.field_c.field_b = false;
          if (0 <= var2) {
            if (1 != var2) {
              if (0 != var2) {
                var2 = 1;
                if (var3 != 0) {
                  var2 = 2;
                  var2 = 0;
                }
              }
            } else {
              var2 = 2;
              if (var3 != 0) {
                var2 = 0;
              }
            }
          } else {
            var2 = 0;
          }
        }
        regionExit1: {
          if (!this.field_c.isPointerButtonHeld((byte) 10) &&
            DropTargetWidgetContainer.field_H == 98) {
            this.field_c.field_b = false;
            if (var2 < 0) {
              var2 = 2;
              if (var3 == 0) {
                break regionExit1;
              }
            }
            if (var2 < 2) {
              if (var2 == 0) {
                var2 = 1;
                if (var3 != 0) {
                  var2--;
                }
              } else {
                var2--;
              }
            }
          }
        }
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          DropTargetWidgetContainer.field_H == 99) {
          this.field_c.field_b = false;
          if (var2 != -1) {
            if (var2 >= 1) {
              if (var2 == 1) {
                var2 = 0;
                if (var3 != 0) {
                  var2++;
                  var2 = 2;
                }
              }
            } else {
              var2++;
              if (var3 != 0) {
                var2 = 2;
              }
            }
          } else {
            var2 = 2;
          }
        }
        return var2;
    }

    private final int findOptionAt(int param0, int param1, int param2) {
        int var4;
        int var5;
        int var6;
        int stackIn_12_0 = 0;
        var6 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != -6) {
          return 122;
        }
        var4 = 0;
        while (CacheValueEntry.field_j[this.field_g].length > var4) {
          var5 = this.getOptionTop((byte) -128, var4);
          stackIn_12_0 = this.getOptionLeft(var4, (byte) 52);
          if (var6 != 0) {
            return stackIn_12_0;
          }
          if (stackIn_12_0 <= param2 &&
            param2 < this.getOptionRight(-6162, var4) &&
            param1 >= var5 &&
            param1 < this.getOptionHeight(var4, true) + var5) {
            return var4;
          }
          var4++;
        }
        return -1;
    }

    private final void activateMenuOption(int param0, boolean param1, int param2) {
        int fieldTemp$0 = 0;
        boolean stackIn_61_0 = false;
        boolean stackIn_201_0 = false;
        int var4;
        int var5;
        String[] var5_ref_String__;
        int var6;
        int var7;
        int var8;
        var8 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (this.field_c.isPrimaryActivation((byte) -104)) {
          AccountServiceResult.playSoundEffect((byte) -47, AchievementNoticeAndErrorSupport.field_h[0]);
        }
        if (param2 < 15) {
          field_b = 52;
        }
        boolean decompiledFrameRemainder0 = true;
        var4 = CacheValueEntry.field_j[this.field_g][param0];
        var5 = var4;
        if (var5 == 0) {
          if (this.field_c.isRepeatableActivation(0)) {
            boolean decompiledFrameRemainder1 = true;
            if (!SoundEffectsAndAccountTextSupport.field_b) {
              if (GameMenuAndGuestPlaySupport.isGuestPlay(false) &&
                TrackerMusicModule.field_w == 0) {
                SoundEffectsAndAccountTextSupport.field_b = true;
                decompiledFrameRemainder1 = (var8 != 0);
              }
              if ((decompiledFrameRemainder1) &&
                (FullscreenStatusDialog.field_S != null)) {
                if (!FullscreenStatusDialog.field_S.field_l) {
                  FullscreenStatusDialog.field_S = null;
                  TrackerMusicModule.field_w = TrackerMusicModule.field_w + 1;
                  ProxyAuthenticationRequiredException.field_b = null;
                  DebouncedFieldValidator.field_f = new MonkeyPuzzleGame();
                  this.field_e = -1;
                  decompiledFrameRemainder0 = false;
                }
                else {
                  if (null != FullscreenStatusDialog.field_S.field_g) {
                    var5_ref_String__ = FullscreenStatusDialog.field_S.field_g[1];
                    stackIn_61_0 = (null == var5_ref_String__[0]);
                    SoundEffectsAndAccountTextSupport.field_b = stackIn_61_0;
                  }
                }
              }
            }
            if (decompiledFrameRemainder0) {
              FullscreenStatusDialog.field_S = null;
              TrackerMusicModule.field_w = TrackerMusicModule.field_w + 1;
              ProxyAuthenticationRequiredException.field_b = null;
              DebouncedFieldValidator.field_f = new MonkeyPuzzleGame();
              this.field_e = -1;
            }
          }
        } else {
          switch ((var8 == 0
            || var5 == 3
            || var5 == 7
            || var5 == 8
            || var5 == 9
            || var5 == 10
            || var5 == 11
            || var5 == 13
            || var5 == 16
            || var5 == 19
            ) ? var5 : -1) {
            case 1:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              EmailAvailabilityQuery.queueTutorialHint(0, true);
              this.field_e = -1;
              if (var8 == 0) {
                break;
              }
            case 15:
              if (this.field_c.isRepeatableActivation(0)) {
                FullscreenNoticeType.field_c = 0;
              }
            case 5:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = 0;
              if (var8 == 0) {
                break;
              }
            case 13:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = 5;
              if (!GameMenuAndGuestPlaySupport.isGuestPlay(false)) {
                break;
              }
              this.field_e = 8;
              if (var8 == 0) {
                break;
              }
            case 3:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = 3;
              if (var8 == 0) {
                break;
              }
            case 2:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = 2;
              if (!GameMenuAndGuestPlaySupport.isGuestPlay(false)) {
                break;
              }
              this.field_e = 9;
              if (var8 == 0) {
                break;
              }
            case 11:
              if (this.field_c.isHomePressed(102)) {
                AccountServiceResult.playSoundEffect((byte) -37, AchievementNoticeAndErrorSupport.field_h[0]);
                SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, 0);
              }
              if (this.field_c.isEndPressed(-29996)) {
                AccountServiceResult.playSoundEffect((byte) 102, AchievementNoticeAndErrorSupport.field_h[0]);
                SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, 256);
              }
              if (this.field_c.isPointerButtonHeld((byte) 10)) {
                var5 = SharedInterfaceAssets.field_b + 137;
                var6 = (-var5 + (this.getOptionLeft(param0, (byte) 52) + this.getOptionRight(-6162, param0)) >> 1) - (-SharedInterfaceAssets.field_b - 30);
                var7 = ((-var6 + PointerAndAppletSupport.field_a) * 256 + 4608) / 146;
                if (var7 <= 0) {
                  SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, 0);
                  if (var8 != 0) {
                    if (var7 >= 256) {
                      SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, 256);
                      SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, var7);
                    } else {
                      SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, var7);
                    }
                  }
                } else {
                  if (var7 >= 256) {
                    SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, 256);
                    if (var8 != 0) {
                      SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, var7);
                    }
                  } else {
                    SoundEffectsAndAccountTextSupport.setSoundEffectVolume(256, var7);
                  }
                }
                fieldTemp$0 = UiWidget.field_j + 1;
                UiWidget.field_j = UiWidget.field_j + 1;
                if (fieldTemp$0 > 25) {
                  UiWidget.field_j = 0;
                  AccountServiceResult.playSoundEffect((byte) 109, AchievementNoticeAndErrorSupport.field_h[0]);
                }
              }
              if (this.field_c.isLeftPressed(0)) {
                AccountServiceResult.playSoundEffect((byte) -126, AchievementNoticeAndErrorSupport.field_h[0]);
                EmailQueryAndPieceConnectionSupport.decreaseSoundEffectVolume(-42);
              }
              if (!this.field_c.isRightPressed(25149)) {
                break;
              }
              AccountServiceResult.playSoundEffect((byte) -18, AchievementNoticeAndErrorSupport.field_h[0]);
              NodeHashTableIterator.increaseSoundEffectVolume(-17076);
              if (var8 == 0) {
                break;
              }
            case 12:
              if (this.field_c.isHomePressed(102)) {
                RankingAndMusicSupport.setMusicVolume(-1, 0);
              }
              if (this.field_c.isEndPressed(-29996)) {
                RankingAndMusicSupport.setMusicVolume(-1, 256);
              }
              {
                if (this.field_c.isPointerButtonHeld((byte) 10)) {
                  var5 = SharedInterfaceAssets.field_b + 128 + 9;
                  var6 = 30 + (this.getOptionLeft(param0, (byte) 52) - (-this.getOptionRight(-6162, param0) + var5) >> 1) + SharedInterfaceAssets.field_b;
                  var7 = 256 * (PointerAndAppletSupport.field_a - (var6 - 18)) / 146;
                  if (var7 <= 0) {
                    RankingAndMusicSupport.setMusicVolume(-1, 0);
                    if (var8 != 0) {
                      if (var7 >= 256) {
                        RankingAndMusicSupport.setMusicVolume(-1, 256);
                        RankingAndMusicSupport.setMusicVolume(-1, var7);
                      } else {
                        RankingAndMusicSupport.setMusicVolume(-1, var7);
                      }
                    }
                  } else {
                    if (var7 >= 256) {
                      RankingAndMusicSupport.setMusicVolume(-1, 256);
                      if (var8 != 0) {
                        RankingAndMusicSupport.setMusicVolume(-1, var7);
                      }
                    } else {
                      RankingAndMusicSupport.setMusicVolume(-1, var7);
                    }
                  }
                }
              }
              if (this.field_c.isLeftPressed(0)) {
                AccountServiceResult.playSoundEffect((byte) 103, AchievementNoticeAndErrorSupport.field_h[0]);
                ValidationStatusWidget.decreaseMusicVolume(124);
              }
              if (!this.field_c.isRightPressed(25149)) {
                break;
              }
              AccountServiceResult.playSoundEffect((byte) -51, AchievementNoticeAndErrorSupport.field_h[0]);
              VineAndMusicSupport.increaseMusicVolume(-225);
              if (var8 == 0) {
                break;
              }
            case 4:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              ChatMessage.field_a = 0;
              if (null != AwtRasterBuffer.field_f) {
                SocialContactEntry.exitFullscreen(3591);
                if (var8 == 0) {
                  break;
                }
              }
              AlphaWidgetContainer.configureGameNoticeDisplay((byte) 122, param1);
              if (var8 == 0) {
                break;
              }
            case 17:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = PendingGameProgressWrite.field_g;
              if (var8 == 0) {
                break;
              }
            case 6:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              if (DebouncedFieldValidator.field_f.field_I > 0) {
                DebouncedFieldValidator.field_f.field_A = DebouncedFieldValidator.field_f.field_A + (10000 + DebouncedFieldValidator.field_f.field_I);
                var5 = 10000 + DebouncedFieldValidator.field_f.field_I;
                var6 = PreviousPageTextSupport.field_b % 3;
                if (var6 != 0) {
                  if (var6 != 1) {
                    var7 = var5 / 3;
                    HighscoreAndMeshSupport.field_d = HighscoreAndMeshSupport.field_d + var7;
                    ByteArrayPoolSupport.field_b = ByteArrayPoolSupport.field_b - (-var7 + var5);
                    if (var8 != 0) {
                      ByteArrayPoolSupport.field_b = ByteArrayPoolSupport.field_b - var5;
                      HighscoreAndMeshSupport.field_d = HighscoreAndMeshSupport.field_d + var5;
                    }
                  } else {
                    ByteArrayPoolSupport.field_b = ByteArrayPoolSupport.field_b - var5;
                    if (var8 != 0) {
                      HighscoreAndMeshSupport.field_d = HighscoreAndMeshSupport.field_d + var5;
                    }
                  }
                } else {
                  HighscoreAndMeshSupport.field_d = HighscoreAndMeshSupport.field_d + var5;
                }
                DebouncedFieldValidator.field_f.updateScoreText(-19921);
                DebouncedFieldValidator.field_f.field_I = -1;
              }
              regionExit1: {
                if (GameMenuAndGuestPlaySupport.isGuestPlay(false)) {
                  if (DebouncedFieldValidator.field_f.field_A <= 0 &&
                    0 >= FrameTimer.field_b) {
                    this.field_e = 0;
                    if (var8 == 0) {
                      break regionExit1;
                    }
                  }
                  this.field_e = 7;
                  if (var8 == 0) {
                    break regionExit1;
                  }
                }
                DebouncedFieldValidator.field_f.submitScoreIfEligible((byte) -108);
                FullscreenStatusDialog.field_S = null;
                if (FrameTimer.field_b != 0) {
                  if (0 >= DebouncedFieldValidator.field_f.field_A) {
                    this.field_e = 10;
                    if (var8 == 0) {
                      break regionExit1;
                    }
                  }
                  this.field_e = 6;
                  if (var8 != 0) {
                    if (DebouncedFieldValidator.field_f.field_A > 0) {
                      this.field_e = 2;
                      this.field_e = 0;
                    } else {
                      this.field_e = 0;
                    }
                  }
                } else {
                  if (DebouncedFieldValidator.field_f.field_A > 0) {
                    this.field_e = 2;
                    if (var8 != 0) {
                      this.field_e = 0;
                    }
                  } else {
                    this.field_e = 0;
                  }
                }
              }
              TextHotspotBounds.playTrackerMusicImmediately(50, BytePayloadReadRequest.field_e);
              if (var8 == 0) {
                break;
              }
            case 7:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              TooltipStateSupport.field_b = 0;
              if (var8 == 0) {
                break;
              }
            case 8:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              TooltipStateSupport.field_b = 1;
              if (var8 == 0) {
                break;
              }
            case 9:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              TooltipStateSupport.field_b = 2;
              if (var8 == 0) {
                break;
              }
            case 18:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = 3;
              if (var8 == 0) {
                break;
              }
            case 19:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              this.field_e = 4;
              if (var8 == 0) {
                break;
              }
            case 14:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              if (8 == this.field_g) {
                ClientNoticeAndMenuTransitions.beginMenuPageTransition(0, 8, 5);
                if (var8 == 0) {
                  break;
                }
              }
              if (7 == this.field_g) {
                if (FrameTimer.field_b > 0) {
                  if (DebouncedFieldValidator.field_f.field_A <= 0) {
                    var5 = 10;
                    if (var8 != 0) {
                      var5 = 6;
                      var5 = 2;
                    }
                  } else {
                    var5 = 6;
                    if (var8 != 0) {
                      var5 = 2;
                    }
                  }
                } else {
                  var5 = 2;
                }
                ClientNoticeAndMenuTransitions.beginMenuPageTransition(0, 7, var5);
                if (var8 == 0) {
                  break;
                }
              }
              if (this.field_g != 9) {
                break;
              }
              ClientNoticeAndMenuTransitions.beginMenuPageTransition(0, 9, 2);
              if (var8 == 0) {
                break;
              }
            case 10:
              if (!this.field_c.isRepeatableActivation(0)) {
                break;
              }
              if (AwtRasterBuffer.field_f != null) {
                SocialContactEntry.exitFullscreen(3591);
              }
              MenuButtonPainter.openQuitPage(true, WidgetStyleProperties.getActiveApplet(false));
              if (var8 == 0) {
                break;
              }
            case 16:
              if (this.field_c.isRepeatableActivation(0)) {
                TutorialAndRasterBlendSupport.setTutorialHintFlags(-32663, false);
                stackIn_201_0 = !(SoundEffectsAndAccountTextSupport.field_b);
                SoundEffectsAndAccountTextSupport.field_b = stackIn_201_0;
              }
              break;
            default:
              break;
          }
        }

    }

    private final int navigateMenuGrid(int param0, int param1) {
        int var3;
        int var4;
        var4 = MonkeyPuzzle2.field_F ? 1 : 0;
        if (param0 != -99) {
          this.field_d = true;
        }
        var3 = this.field_c.field_a;
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          DropTargetWidgetContainer.field_H == 96) {
          if (var3 >= 0) {
            if (0 == var3 % param1) {
              var3 = var3 + param1;
              if (var4 != 0) {
                var3 = param1;
              }
            }
          } else {
            var3 = param1;
          }
          if (var3 > this.field_c.field_i) {
            var3 = this.field_c.field_i;
          }
          this.field_c.field_b = false;
          var3--;
        }
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          97 == DropTargetWidgetContainer.field_H) {
          if (var3 < 0) {
            var3 = 0;
            if (var4 != 0) {
              var3++;
              if (var3 % param1 == 0) {
                var3 = var3 - param1;
              }
              if (this.field_c.field_i <= var3) {
                var3 = var3 - this.field_c.field_i % param1;
              }
            }
          } else {
            var3++;
            if (var3 % param1 == 0) {
              var3 = var3 - param1;
            }
            if (this.field_c.field_i <= var3) {
              var3 = var3 - this.field_c.field_i % param1;
            }
          }
          this.field_c.field_b = false;
        }
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          DropTargetWidgetContainer.field_H == 98) {
          if (param1 <= var3) {
            var3 = 1;
            if (var4 != 0) {
              var3 = var3 - param1;
            }
          } else {
            var3 = var3 - param1;
          }
          this.field_c.field_b = false;
          if (var3 < 0) {
            var3 = 3;
          }
        }
        if (!this.field_c.isPointerButtonHeld((byte) 10) &&
          DropTargetWidgetContainer.field_H == 99) {
          var3 = var3 + param1;
          if (var3 >= this.field_c.field_i) {
            if ((this.field_c.field_i + this.field_c.field_i % param1) < var3) {
              var3 = 1;
              if (var4 != 0) {
                var3 = 3;
              }
            } else {
              var3 = 3;
            }
          }
          this.field_c.field_b = false;
        }
        return var3;
    }

    private final void darkenRasterColors(int param0, byte param1, int param2, int param3, int param4, int param5, int param6, int param7) {
        int var9;
        int var10;
        var10 = MonkeyPuzzle2.field_F ? 1 : 0;
        var9 = 101 / ((58 - param1) / 33);
        param4 = SoftwareRasterizer.field_i.length - 1;
        while (param4 >= 0) {
          param5 = SoftwareRasterizer.field_i[param4];
          param7 = 255 & param5;
          param2 = 255 & param5 >> 16;
          param6 = param5 >> 8 & 255;
          if (var10 == 0) {
            if (119 > param6) {
              param2 = param2 - param3;
              param7 = param7 - param3;
              param6 = param6 - param3;
            } else {
              param6 = param6 - param0;
              param7 = param7 - param0;
              param2 = param2 - param0;
            }
            if (param7 < 0) {
              param7 = 0;
            }
            if (0 > param2) {
              param2 = 0;
            }
            if (param6 < 0) {
              param6 = 0;
            }
            SoftwareRasterizer.field_i[param4] = LoginDialogAndPreviewState.bitwiseOr(param7, LoginDialogAndPreviewState.bitwiseOr(param2 << 16, param6 << 8));
            param4--;
            continue;
          }
          break;
        }
    }

    final void resetPageTransition(byte param0) {
        this.field_d = false;
        this.field_i = 0;
        int var2 = -55 % ((param0 + 6) / 62);
        this.field_e = this.field_g;
    }

    GameMenuPage(int param0) {
        int var2 = 0;
        int var3 = 0;
        int var2Lifetime1;
        boolean decompiledFrameCompleted1 = true;
        boolean decompiledFrameCompleted0 = true;
        var3 = MonkeyPuzzle2.field_F ? 1 : 0;
        this.field_g = param0;
        this.field_c = new MenuSelectionController(CacheValueEntry.field_j[param0].length);
        this.field_f = new Sprite[CacheValueEntry.field_j[param0].length];
        if (param0 != 2) {
          if (param0 != 3 &&
            param0 != 4) {
            if (param0 == 9) {
              this.field_a = new Sprite(380, 275);
              if (var3 != 0) {
                this.field_a = new Sprite(380, 263);
              }
            }
          } else {
            this.field_a = new Sprite(380, 263);
          }
          var2 = 0;
          while (CacheValueEntry.field_j[param0].length > var2) {
            this.field_f[var2] = new Sprite(RasterRestoreAndSpriteSupport.field_c[param0] - VineAndMusicSupport.field_a[param0], 40);
            var2++;
            if (var3 != 0) {
              decompiledFrameCompleted1 = false;
              break;
            }
          }
        }
        if (decompiledFrameCompleted1) {
          if (param0 == 2 ||
            var3 != 0) {
            var2Lifetime1 = 0;
            while (var2Lifetime1 < CacheValueEntry.field_j[param0].length) {
              this.field_f[var2Lifetime1] = new Sprite((-VineAndMusicSupport.field_a[param0] + RasterRestoreAndSpriteSupport.field_c[param0] - 30) / 3, 40);
              var2Lifetime1++;
              if (var3 != 0) {
                decompiledFrameCompleted0 = false;
                break;
              }
            }
            if (decompiledFrameCompleted0) {
              this.field_a = new Sprite(380, 275);
            }
          }
          if (decompiledFrameCompleted0) {
            this.field_d = false;
            this.field_i = 0;
            this.field_e = this.field_g;
          }
        }

    }

    private final int getOptionRight(int param0, int param1) {
        if (this.field_g != 2 && (3 != this.field_g &&
          this.field_g != 4 ||
          param1 < 2)) {
          return RasterRestoreAndSpriteSupport.field_c[this.field_g];
        }
        if (param0 != -6162) {
          this.updatePointerSelection(false, true);
        }
        return this.getOptionLeft(param1, (byte) 52) + this.field_f[param1].field_m;
    }

    private final int getOptionTop(byte param0, int param1) {
        if (this.field_g == 2) {
          if (param1 < 3) {
            return ReflectionCheckRequest.field_r[this.field_g];
          }
          if (param0 > -127) {
            this.updatePointerSelection(false, false);
          }
          return SliderPainter.field_b[this.field_g] + ReflectionCheckRequest.field_r[this.field_g];
        }
        if ((this.field_g == 3 ||
          this.field_g == 4) &&
          param1 >= 2) {
          return SliderPainter.field_b[this.field_g] + ReflectionCheckRequest.field_r[this.field_g];
        }
        return SliderPainter.field_b[this.field_g] * param1 + ReflectionCheckRequest.field_r[this.field_g];
    }

    static {
        field_h = "Unfortunately there was a focus problem while setting fullscreen mode. You could try disabling any multiple monitor drivers or window enhancements, if you have any enabled, or try a different resolution.";
    }
}
