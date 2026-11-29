/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class ResearchScreen {
    boolean field_b;
    boolean field_a;
    private int field_e;
    static String field_h;
    static Archive field_g;
    static volatile int mouseY;
    private int field_f;
    int field_i;
    static int field_c;

    private final void drawResearchEquipmentCard(int param0, int param1, int param2, Terraphoenix param3, boolean param4, int param5) {
        RuntimeException stackIn_69_0 = null;
        StringBuilder stackIn_69_1 = null;
        String stackIn_70_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        int var8 = 0;
        int var9 = 0;
        Terraphoenix var10 = null;
        int var7_intLifetime1;
        var9 = Terraphoenix.field_V;
        try {
          if (57 + this.field_i <= DisplayMode.field_j &&
            DisplayMode.field_j < 57 + this.field_i + 266 &&
            MouseWheelInput.field_b >= param5 &&
            param5 + 92 > MouseWheelInput.field_b) {
            param3.field_gb = param0 + 1;
            if (this.field_e != param3.field_gb) {
              this.field_e = param3.field_gb;
              MusicPatch.playIndexedSoundEffectWithIntGuard(43, 29);
            }
            SoftwareRasterizer.drawRectangleOutline(this.field_i + 57, param5, 266, 92, 16777215);
          }
          SoftwareRasterizer.intersectClip(57 + (this.field_i + 2), param5 + 2, 321 + this.field_i, 66 + param5);
          if (param0 != 5 &&
            param0 != 11) {
            CampaignSaveRequest.field_i[param0].drawRotatedAndScaledSprite(192, 128, this.field_i + 164, 2 + param5 + 50, (byte) 21);
          } else {
            var7_int = 0;
            var8 = 4;
            if (param0 == 5) {
              var7_int -= 10;
            }
            CampaignSaveRequest.field_i[param0].drawRotatedAndScaledSprite(192, 128, 164 + this.field_i + (-64 + var7_int), var8 + (2 + param5 + 50), (byte) 21);
          }
          SoftwareRasterizer.setClip(this.field_i + 57, 62, 323 + this.field_i, 415);
          AccountRequestState.field_f.drawString(EquipmentCatalog.field_c[param0].field_j, 65 + this.field_i, 82 + param5, param1, -1);
          if (param4) {
            if (param0 == 17) {
              AccountRequestState.field_f.drawRightAligned(ImageProducerRasterBuffer.field_n + "50", 319 + this.field_i, param5 + 16, 0, -1);
            } else {
              if (5 != param0 &&
                param0 != 11 &&
                param0 != 4 &&
                param0 != 15) {
                if (8 != param0 &&
                  param0 != 9 &&
                  param0 != 10) {
                  if (param0 != 1) {
                    AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + EquipmentCatalog.field_c[param0].field_l, 319 + this.field_i, 16 + param5, param1, -1);
                  } else {
                    AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + EquipmentCatalog.field_c[param0].field_l * 10, this.field_i + 319, 16 + param5, param1, -1);
                  }
                } else {
                  AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + 3 * EquipmentCatalog.field_c[param0].field_l, 319 + this.field_i, param5 + 16, param1, -1);
                }
              } else {
                AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + EquipmentCatalog.field_c[param0].field_l + InputValidationStatus.field_a, 319 + this.field_i, 16 + param5, param1, -1);
              }
              if (EquipmentCatalog.field_c[param0].field_o > 1) {
                AccountRequestState.field_f.drawRightAligned(StartupMeshRenderer.field_f + EquipmentCatalog.field_c[param0].field_o, 319 + this.field_i, 16 + (param5 + 14), param1, -1);
              }
              if (param0 != 5 &&
                param0 != 11) {
                var7_intLifetime1 = EquipmentCatalog.field_c[param0].field_g[0];
                if (param0 == 8 ||
                  param0 == 9) {
                  var7_intLifetime1 = var7_intLifetime1 * 4 / 5;
                }
                if (12 == param0 ||
                  param0 == 13) {
                  var7_intLifetime1 = 3 * var7_intLifetime1 / 4;
                }
                if (param0 == 14) {
                  var7_intLifetime1 = var7_intLifetime1 * 2 / 3;
                }
                AccountRequestState.field_f.drawRightAligned(DiskCacheWorker.field_g + var7_intLifetime1 + "%", 319 + this.field_i, 16 + param5 + 28, param1, -1);
                if (0 == EquipmentCatalog.field_c[param0].field_b[2]) {
                  AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[4], this.field_i + 319, 42 + (16 + param5), param1, -1);
                }
                if (EquipmentCatalog.field_c[param0].field_b[2] > 0 &&
                  EquipmentCatalog.field_c[param0].field_b[2] <= 5) {
                  AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[0], this.field_i + 319, 42 + (param5 + 16), param1, -1);
                }
                if (5 < EquipmentCatalog.field_c[param0].field_b[2] &&
                  EquipmentCatalog.field_c[param0].field_b[2] <= 10) {
                  AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[1], 319 + this.field_i, 42 + (16 + param5), param1, -1);
                }
                if (EquipmentCatalog.field_c[param0].field_b[2] > 10 &&
                  EquipmentCatalog.field_c[param0].field_b[2] <= 20) {
                  AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[2], 319 + this.field_i, 16 + param5 + 42, param1, -1);
                }
                if (EquipmentCatalog.field_c[param0].field_b[2] > 20) {
                  AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[3], this.field_i + 319, 42 + param5 + 16, param1, -1);
                }
              }
            }
          }
          if (param2 != 319) {
            var10 = (Terraphoenix) null;
            this.drawResearchScreen(110, (Terraphoenix) null);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_69_0 = var7;
          stackIn_69_1 = new StringBuilder().append("ch.J(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_70_2 = "null";
          } else {
            stackIn_70_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_69_0), ((StringBuilder) (Object) stackIn_69_1).append(stackIn_70_2).append(',').append(param4).append(',').append(param5).append(')').toString());
        }
    }

    final static int getDialogTop(byte param0) {
        if (param0 != -5) {
          return -8;
        }
        return InteractiveWidget.field_F;
    }

    public static void clearResearchScreenStatics(int param0) {
        if (param0 != 6195) {
          ResearchScreen.getQuickChatParameterTypes(-99);
        }
        field_h = null;
        field_g = null;
    }

    private final ResearchScreen advanceResearchScreenExit(int param0) {
        this.field_i = this.field_i - 8;
        if (param0 >= this.field_i) {
          return null;
        }
        return this;
    }

    final static void fillHalfBlendSpan(int param0, int param1, int param2, int[] param3, int param4) {
        int[] var5 = null;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int[] var9 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var5_ref = null;
        var8 = Terraphoenix.field_V;
        try {
          while (true) {
            param1--;
            if (param1 < 0) {
              if (param2 != 15169) {
                mouseY = -12;
              }
              return;
            }
            var9 = param3;
            var5 = var9;
            var6 = param0;
            var7 = param4;
            var9[var6] = var7 + (AppletAndClientServices.bitwiseAnd(16711422, var9[var6]) >> 1);
            param0++;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5_ref = decompiledCaughtException;
          stackIn_8_0 = var5_ref;
          stackIn_8_1 = new StringBuilder().append("ch.G(").append(param0).append(',').append(param1).append(',').append(param2).append(',');
          if (param3 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param4).append(')').toString());
        }
    }

    final static QuickChatParameterType[] getQuickChatParameterTypes(int param0) {
        if (param0 > -35) {
          return (QuickChatParameterType[]) null;
        }
        return new QuickChatParameterType[]{RichTextWidget.field_K, ArchiveRequest.field_z, KeyboardState.field_f, ArchiveRequest.field_u, AccountNameResponse.field_e, BitPacketBuffer.field_p, BitPacketBuffer.field_n, QuickChatPhraseRepository.field_d, GameApplet.field_f, EmailFormatValidator.field_p, ClientNoticeSelectionState.field_b, BattleState.field_l, AgeValidator.field_n, ArchiveLoadProgress.field_b};
    }

    final void drawResearchScreen(int param0, Terraphoenix param1) {
        RuntimeException stackIn_350_0 = null;
        StringBuilder stackIn_350_1 = null;
        String stackIn_351_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6_int = 0;
        String var6 = null;
        int var7 = 0;
        Sprite var7_ref_ci = null;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        var10 = Terraphoenix.field_V;
        try {
          this.field_b = false;
          SoftwareRasterizer.setClip(0, 0, 640, this.field_i / 4 + 56);
          TextLineMetrics.field_c.drawOpaque(0, this.field_i / 4 + 0);
          SoftwareRasterizer.setClip(0, 56, 356 + this.field_i, 422);
          TextLineMetrics.field_c.drawOpaque(0 + this.field_i, 0);
          SoftwareRasterizer.setClip(356 - this.field_i, 56, 640, 422);
          TextLineMetrics.field_c.drawOpaque(0 - this.field_i, 0);
          SoftwareRasterizer.setClip(0, -this.field_i + 422, 640, 480);
          TextLineMetrics.field_c.drawOpaque(0, -this.field_i + 0);
          SoftwareRasterizer.resetClip();
          IncomingPacketState.field_b.draw(-IncomingPacketState.field_b.field_r + 624, -IncomingPacketState.field_b.field_t + (464 - this.field_i));
          if (param1.field_jb > 0) {
            SoftwareRasterizer.fillRectangleAlpha(624 - IncomingPacketState.field_b.field_r, -IncomingPacketState.field_b.field_t + (464 - this.field_i), IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 16777215, 0);
          }
          if (DisplayMode.field_j >= -IncomingPacketState.field_b.field_r + 624 &&
            DisplayMode.field_j <= 624 &&
            -IncomingPacketState.field_b.field_t + (464 - this.field_i) <= MouseWheelInput.field_b &&
            MouseWheelInput.field_b <= -this.field_i + 464 &&
            0 >= param1.field_jb) {
            SoftwareRasterizer.fillRectangleAlpha(624 - IncomingPacketState.field_b.field_r, -IncomingPacketState.field_b.field_t + (464 - this.field_i), IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 16777215, 128);
          }
          if (0 < param1.field_jb) {
            SoftwareRasterizer.fillRectangleAlpha(-IncomingPacketState.field_b.field_r + 624, -this.field_i + 464 - IncomingPacketState.field_b.field_t, IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 0, 128);
          }
          param1.field_gb = 0;
          var3_int = 58;
          var4 = 4;
          if (EquipmentCatalog.field_c[6].field_t ||
            !(param1.field_Bb <= 2)) {
            var4 = 5;
          }
          if (param0 != -3250) {
            return;
          }
          if (param1.field_Bb > 3) {
            var4 = 6;
          }
          for (var5 = 0; var5 < var4; var5++) {
            ClientStartupAndLoginServices.field_f[1 + var5].draw(this.field_i + 5, var3_int);
            if (var5 == param1.field_hb) {
              ClientStartupAndLoginServices.field_f[0].draw(this.field_i + 5, var3_int);
            }
            if (DisplayMode.field_j >= this.field_i + 5 &&
              DisplayMode.field_j < ClientStartupAndLoginServices.field_f[0].field_r + 5 + this.field_i &&
              var3_int <= MouseWheelInput.field_b &&
              ClientStartupAndLoginServices.field_f[0].field_t + var3_int > MouseWheelInput.field_b) {
              SoftwareRasterizer.drawRectangleOutline(this.field_i + 5, var3_int, ClientStartupAndLoginServices.field_f[0].field_r, ClientStartupAndLoginServices.field_f[0].field_t, 16777215);
              if (var5 != this.field_f) {
                this.field_f = var5;
                MusicPatch.playIndexedSoundEffectWithIntGuard(42, 28);
              }
              param1.field_Eb = new String[1];
              param1.field_Eb[0] = EquipmentCategoryLabels.field_c[0];
              if (var5 == 1) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[1];
              }
              if (var5 == 2) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[2];
              }
              if (3 == var5) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[3];
              }
              if (var5 == 4) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[4];
              }
              if (var5 == 5) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[5];
              }
              if (EquipmentInstance.field_f == 1 &&
                param1.field_wb == null) {
                if (param1.field_hb != var5) {
                  this.field_e = -1;
                  param1.field_G = 0;
                  MusicPatch.playIndexedSoundEffectWithIntGuard(112, 30);
                }
                param1.field_hb = var5;
              }
            }
            if (0 == var5) {
            }
            var6_int = 0;
            if (1 != var5) {
            }
            if (var5 == 2) {
              if (!EquipmentCatalog.field_c[17].field_t &&
                param1.field_I.field_a[17] > 0) {
                var6_int = 1;
              }
              if (!LoginDialogAndParagraphLayout.field_a[2].field_l &&
                param1.field_Bb > 4) {
                var6_int = 1;
              }
              if (!LoginDialogAndParagraphLayout.field_a[3].field_l &&
                LoginDialogAndParagraphLayout.field_a[2].field_l &&
                EquipmentCatalog.field_c[17].field_t) {
                var6_int = 1;
              }
            }
            if (var5 == 3 &&
              !EquipmentCatalog.field_c[11].field_t &&
              param1.field_I.field_a[11] > 0) {
              var6_int = 1;
            }
            if (var5 == 4) {
              if (!EquipmentCatalog.field_c[6].field_t) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[7].field_t &&
                EquipmentCatalog.field_c[6].field_t) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[10].field_t &&
                EquipmentCatalog.field_c[9].field_t) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[16].field_t &&
                EquipmentCatalog.field_c[13].field_t) {
                var6_int = 1;
              }
            }
            if (var5 == 5) {
              if (!EquipmentCatalog.field_c[8].field_t &&
                param1.field_I.field_a[8] > 0) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[9].field_t &&
                param1.field_I.field_a[9] > 0) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[12].field_t &&
                EquipmentCatalog.field_c[8].field_t &&
                0 < param1.field_I.field_a[12]) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[13].field_t &&
                EquipmentCatalog.field_c[8].field_t &&
                param1.field_I.field_a[13] > 0) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[14].field_t &&
                EquipmentCatalog.field_c[12].field_t &&
                0 < param1.field_I.field_a[14]) {
                var6_int = 1;
              }
              if (!EquipmentCatalog.field_c[15].field_t &&
                EquipmentCatalog.field_c[11].field_t &&
                EquipmentCatalog.field_c[12].field_t &&
                param1.field_I.field_a[15] > 0) {
                var6_int = 1;
              }
            }
            if (param1.field_jb <= 0) {
              var6_int = 0;
            }
            if (var6_int != 0) {
              var7 = (120 + (int)(Math.sin(AccountFormLabels.field_f) * 120.0)) * 65793;
              SoftwareRasterizer.drawRectangleOutline(4 + this.field_i, -1 + var3_int, 2 + ClientStartupAndLoginServices.field_f[0].field_r, 2 + ClientStartupAndLoginServices.field_f[0].field_t, var7);
            }
            var3_int += 52;
          }
          var5 = 256;
          if (param1.field_jb <= 0) {
            var5 = 128;
          }
          SoftwareRasterizer.setClip(57 + this.field_i, 62, 323 + this.field_i, 415);
          var3_int = -param1.field_G + 62;
          if (param1.field_hb == 2) {
            if (!EquipmentCatalog.field_c[17].field_t &&
              param1.field_I.field_a[17] > 0) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(this.field_i + 57, var3_int, var5);
              this.drawResearchEquipmentCard(17, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (!LoginDialogAndParagraphLayout.field_a[2].field_l &&
              4 < param1.field_Bb) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchArmorCard(false, (byte) 124, 2, var3_int, param1, 16777215);
              var3_int += 92;
            }
            if (0 < param1.field_jb &&
              !LoginDialogAndParagraphLayout.field_a[3].field_l &&
              LoginDialogAndParagraphLayout.field_a[2].field_l &&
              EquipmentCatalog.field_c[17].field_t) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchArmorCard(false, (byte) 29, 3, var3_int, param1, 16777215);
              var3_int += 92;
            }
          }
          if (param1.field_hb == 3 &&
            !EquipmentCatalog.field_c[11].field_t &&
            param1.field_I.field_a[11] > 0) {
            HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
            this.drawResearchEquipmentCard(11, 16777215, 319, param1, false, var3_int);
            var3_int += 92;
          }
          if (param1.field_hb == 4) {
            if (!EquipmentCatalog.field_c[6].field_t) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchEquipmentCard(6, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (param1.field_jb > 0 &&
              !EquipmentCatalog.field_c[7].field_t &&
              EquipmentCatalog.field_c[6].field_t) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(this.field_i + 57, var3_int, var5);
              this.drawResearchEquipmentCard(7, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (param1.field_jb > 0 &&
              !EquipmentCatalog.field_c[10].field_t &&
              EquipmentCatalog.field_c[9].field_t) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(this.field_i + 57, var3_int, var5);
              this.drawResearchEquipmentCard(10, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (0 < param1.field_jb &&
              !EquipmentCatalog.field_c[16].field_t &&
              EquipmentCatalog.field_c[13].field_t) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchEquipmentCard(16, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
          }
          if (param1.field_hb == 5) {
            if (!EquipmentCatalog.field_c[8].field_t &&
              param1.field_I.field_a[8] > 0) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchEquipmentCard(8, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (!EquipmentCatalog.field_c[9].field_t &&
              param1.field_I.field_a[9] > 0) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchEquipmentCard(9, 16777215, param0 + 3569, param1, false, var3_int);
              var3_int += 92;
            }
            if (!EquipmentCatalog.field_c[12].field_t &&
              EquipmentCatalog.field_c[8].field_t &&
              param1.field_I.field_a[12] > 0) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(this.field_i + 57, var3_int, var5);
              this.drawResearchEquipmentCard(12, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (!EquipmentCatalog.field_c[13].field_t &&
              EquipmentCatalog.field_c[8].field_t &&
              0 < param1.field_I.field_a[13]) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchEquipmentCard(13, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (!EquipmentCatalog.field_c[14].field_t &&
              EquipmentCatalog.field_c[12].field_t &&
              param1.field_I.field_a[14] > 0) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, var5);
              this.drawResearchEquipmentCard(14, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
            if (!EquipmentCatalog.field_c[15].field_t &&
              EquipmentCatalog.field_c[11].field_t &&
              EquipmentCatalog.field_c[12].field_t &&
              param1.field_I.field_a[15] > 0) {
              HighscoreAndMembershipAssets.field_g.drawTransparentWithIntensity(this.field_i + 57, var3_int, var5);
              this.drawResearchEquipmentCard(15, 16777215, 319, param1, false, var3_int);
              var3_int += 92;
            }
          }
          for (var6_int = -1 + EquipmentCatalog.field_c.length; var6_int >= 0; var6_int--) {
            boolean decompiledFrameRemainder0 = true;
            if (EquipmentCatalog.field_c[var6_int].field_t) {
              regionExit1: {
                if (param1.field_hb == 0) {
                  if (var6_int == 0) {
                    break regionExit1;
                  }
                  if (var6_int == 3) {
                    break regionExit1;
                  }
                }
                if (param1.field_hb == 1) {
                  switch (var6_int) {
                    case 1:
                      break regionExit1;
                    case 2:
                      break regionExit1;
                    case 4:
                      break regionExit1;
                    case 18:
                      break regionExit1;
                    default:
                      break;
                  }
                }
                if (param1.field_hb != 2 ||
                  17 != var6_int) {
                  if (param1.field_hb == 3) {
                    if (var6_int == 5) {
                      break regionExit1;
                    }
                    if (var6_int == 11) {
                      break regionExit1;
                    }
                  }
                  if (4 == param1.field_hb) {
                    switch (var6_int) {
                      case 6:
                        break regionExit1;
                      case 7:
                        break regionExit1;
                      case 10:
                        break regionExit1;
                      case 16:
                        break regionExit1;
                      default:
                        break;
                    }
                  }
                  decompiledFrameRemainder0 = (param1.field_hb == 5);
                  if (decompiledFrameRemainder0) {
                    decompiledFrameRemainder0 = (var6_int == 8 ||
                      9 == var6_int ||
                      var6_int == 11 ||
                      var6_int == 12 ||
                      var6_int == 13 ||
                      var6_int == 14 ||
                      var6_int == 15);
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                BattleState.field_g.drawTransparentWithIntensity(this.field_i + 57, var3_int, 384);
                this.drawResearchEquipmentCard(var6_int, 16777215, param0 + 3569, param1, true, var3_int);
                var3_int += 92;
              }
            }
          }
          for (var6_int = LoginDialogAndParagraphLayout.field_a.length - 1; var6_int >= 0; var6_int--) {
            if (LoginDialogAndParagraphLayout.field_a[var6_int].field_l &&
              2 == param1.field_hb) {
              BattleState.field_g.drawTransparentWithIntensity(57 + this.field_i, var3_int, 384);
              this.drawResearchArmorCard(true, (byte) -128, var6_int, var3_int, param1, 0);
              var3_int += 92;
            }
          }
          SoftwareRasterizer.resetClip();
          var3_int = var3_int + param1.field_G;
          if (1 != EquipmentInstance.field_f) {
            param1.field_J = false;
          }
          var3_int -= 62;
          if (var3_int > 353) {
            var6_int = 116137 / var3_int;
            var7 = param1.field_G * (329 - var6_int) / (var3_int - 353);
            StandardContentDialog.field_hb.drawScaledTinted(this.field_i + 337, var7 + 74, StandardContentDialog.field_hb.field_r, var6_int, 7381200);
            if (1 == EquipmentInstance.field_f && (param1.field_J ||
              !(337 + this.field_i > DisplayMode.field_j) &&
              !(StandardContentDialog.field_hb.field_r + 337 + this.field_i <= DisplayMode.field_j)) && (MouseWheelInput.field_b >= 64 &&
              414 > MouseWheelInput.field_b)) {
              var8 = var6_int / 2 + 74;
              var9 = -(var6_int / 2) + 403;
              if (!param1.field_J) {
                if (var7 + 74 < MouseWheelInput.field_b &&
                  var6_int + (74 + var7) > MouseWheelInput.field_b) {
                  param1.field_J = true;
                  param1.field_rb = var9 - var6_int / 2 + MouseWheelInput.field_b + (-var7 - 74);
                  param1.field_eb = MouseWheelInput.field_b + (var8 - var6_int / 2) - (var7 + 74);
                } else {
                  if (var8 > MouseWheelInput.field_b) {
                    param1.field_G = 0;
                  } else {
                    if (MouseWheelInput.field_b <= var9) {
                      param1.field_G = (-var8 + MouseWheelInput.field_b) * (-353 + var3_int) / (var9 - var8);
                    } else {
                      param1.field_G = -353 + var3_int;
                    }
                  }
                  param1.field_rb = var9;
                  param1.field_J = true;
                  param1.field_eb = var8;
                }
              } else {
                var9 = param1.field_rb;
                var8 = param1.field_eb;
                if (var8 > MouseWheelInput.field_b) {
                  param1.field_G = 0;
                } else {
                  if (var9 >= MouseWheelInput.field_b) {
                    param1.field_G = (-var8 + MouseWheelInput.field_b) * (var3_int - 353) / (-var8 + var9);
                  } else {
                    param1.field_G = var3_int - 353;
                  }
                }
              }
            }
          } else {
            SoftwareRasterizer.fillRectangle(333 + this.field_i, 58, 19, 360, 0);
          }
          if (param1.field_D == 0) {
            if (ConfirmedEmailAvailabilityValidator.field_q >= 1) {
              var6 = SingleChildWidgetContainer.field_E;
            } else {
              var6 = BattleUnit.field_kb;
            }
            var7 = AccountRequestState.field_f.lineCount(var6, 263);
            SoftwareRasterizer.fillRectangleAlpha(-this.field_i + 360, -(14 * var7) + 307 + 8, 268, 14 * var7 + 14 - 10, 0, 96);
            SoftwareRasterizer.drawHorizontalLineAlpha(-this.field_i + 360, 307 - 14 * var7 + 8, 268, 16777215, 192);
            SoftwareRasterizer.drawHorizontalLineAlpha(360 - this.field_i, 318, 268, 16777215, 192);
            ServiceLookupRequest.drawWrappedGameText(-this.field_i + 362, 14, 16777215, -60 + (397 - 14 * var7), var6, (byte) 88, -this.field_i + 625);
          } else {
            if (param1.field_D > 0) {
              var6_int = -1 + param1.field_D;
              if (!EquipmentCatalog.field_c[var6_int].field_t) {
                if (param1.field_jb > 0) {
                  GameTextArchiveLoader.field_b[0].draw(-this.field_i + 357, 386);
                  if (DisplayMode.field_j >= -this.field_i + 357 &&
                    DisplayMode.field_j <= -this.field_i + 631 &&
                    MouseWheelInput.field_b >= 386 &&
                    420 >= MouseWheelInput.field_b) {
                    SoftwareRasterizer.drawRectangleOutline(-this.field_i + 357, 386, 274, 34, 16777215);
                    this.field_b = true;
                  }
                }
                CampaignSaveRequest.field_i[var6_int].draw(-CampaignSaveRequest.field_i[var6_int].field_p + (362 - this.field_i), 100 - CampaignSaveRequest.field_i[var6_int].field_v);
                param1.drawCenteredTextWithOutline(FrameTimer.field_f, 124, 0, 16777215, -this.field_i + 493, param0 - 28085, EquipmentCatalog.field_c[var6_int].field_k);
                var7 = AccountRequestState.field_f.lineCount(EquipmentCatalog.field_c[var6_int].field_i, 263);
                SoftwareRasterizer.fillRectangleAlpha(360 - this.field_i, -90 + (397 - 14 * var7 + 8), 268, 14 * var7 + 4, 0, 96);
                SoftwareRasterizer.drawHorizontalLineAlpha(360 - this.field_i, 397 + (-(var7 * 14) - 90) + 8, 268, 16777215, 192);
                SoftwareRasterizer.drawHorizontalLineAlpha(360 - this.field_i, 318, 268, 16777215, 192);
                ServiceLookupRequest.drawWrappedGameText(362 - this.field_i, 14, 16777215, 397 - (var7 * 14 + 60), EquipmentCatalog.field_c[var6_int].field_i, (byte) 89, -this.field_i + 625);
              } else {
                GameTextArchiveLoader.field_b[1].draw(357 - this.field_i, 386);
                if (var6_int != 5 &&
                  var6_int != 11) {
                  CampaignSaveRequest.field_i[var6_int].draw(362 + (-CampaignSaveRequest.field_i[var6_int].field_p - this.field_i), 100 - CampaignSaveRequest.field_i[var6_int].field_v);
                } else {
                  var7_ref_ci = CampaignSaveRequest.field_i[var6_int].copy();
                  var7_ref_ci.rotateClockwise();
                  var7_ref_ci.draw(362 - (var7_ref_ci.field_p + this.field_i) + 16, 16 + (-var7_ref_ci.field_v + 100));
                }
                param1.drawCenteredTextWithOutline(FrameTimer.field_f, 124, 0, 16777215, -this.field_i + 493, -31335, EquipmentCatalog.field_c[var6_int].field_j);
                param1.drawCenteredTextWithOutline(FrameTimer.field_f, 154, 0, 16777215, 493 - this.field_i + 64, -31335, EquipmentCatalog.field_c[var6_int].field_r);
                var7 = AccountRequestState.field_f.lineCount(EquipmentCatalog.field_c[var6_int].field_e, 263);
                SoftwareRasterizer.fillRectangleAlpha(-this.field_i + 360, -(var7 * 14) + 397 - 82, 268, 14 + (var7 * 14 - 10), 0, 96);
                SoftwareRasterizer.drawHorizontalLineAlpha(-this.field_i + 360, 307 - (var7 * 14 - 8), 268, 16777215, 192);
                SoftwareRasterizer.drawHorizontalLineAlpha(360 - this.field_i, 318, 268, 16777215, 192);
                ServiceLookupRequest.drawWrappedGameText(362 - this.field_i, 14, 16777215, -60 + (397 - 14 * var7), EquipmentCatalog.field_c[var6_int].field_e, (byte) 98, 625 - this.field_i);
                if (var6_int != 5 &&
                  var6_int != 11) {
                  if (17 == var6_int) {
                    AccountRequestState.field_f.drawString(ClientErrorsAndLoadingText.field_b, -this.field_i + 362, 332, 0, -1);
                    AccountRequestState.field_f.drawString(ClientNoticeSelectionState.field_e + EquipmentCatalog.field_c[var6_int].field_s, -this.field_i + 362, 347, 0, -1);
                    return;
                  }
                  if (4 != var6_int &&
                    var6_int != 15) {
                    if (var6_int == 1) {
                      AccountRequestState.field_f.drawString(GameAssetState.field_e + 10 * EquipmentCatalog.field_c[var6_int].field_l, -this.field_i + 362, 332, 0, -1);
                    } else {
                      if (var6_int != 8 &&
                        var6_int != 9 &&
                        var6_int != 10) {
                        AccountRequestState.field_f.drawString(GameAssetState.field_e + EquipmentCatalog.field_c[var6_int].field_l, -this.field_i + 362, 332, 0, -1);
                      } else {
                        AccountRequestState.field_f.drawString(GameAssetState.field_e + 3 * EquipmentCatalog.field_c[var6_int].field_l, -this.field_i + 362, 332, 0, -1);
                      }
                    }
                    if (EquipmentCatalog.field_c[var6_int].field_o > 0) {
                      AccountRequestState.field_f.drawString(StartupMeshRenderer.field_f + EquipmentCatalog.field_c[var6_int].field_o, -this.field_i + 512, 377, 0, -1);
                    }
                    var8 = EquipmentCatalog.field_c[var6_int].field_g[0];
                    if (var6_int == 8 ||
                      var6_int == 9) {
                      var8 = 4 * var8 / 5;
                    }
                    if (var6_int == 12 ||
                      13 == var6_int) {
                      var8 = var8 * 3 / 4;
                    }
                    if (var6_int == 14) {
                      var8 = 2 * var8 / 3;
                    }
                    AccountRequestState.field_f.drawString(ConfirmedEmailAvailabilityValidator.field_m + var8 + "%", -this.field_i + 362, 347, 0, -1);
                    if (EquipmentCatalog.field_c[var6_int].field_b[2] > 0) {
                      if (var6_int != 8 &&
                        var6_int != 9) {
                        AccountRequestState.field_f.drawString(WeightedObjectCache.field_k + EquipmentCatalog.field_c[var6_int].field_b[1] + "%", -this.field_i + 512, 347, 0, -1);
                      } else {
                        AccountRequestState.field_f.drawString(WeightedObjectCache.field_k + EquipmentCatalog.field_c[var6_int].field_b[1] * 2 + "%", -this.field_i + 512, 347, 0, -1);
                      }
                    }
                    if (EquipmentCatalog.field_c[var6_int].field_b[2] <= 0) {
                      AccountRequestState.field_f.drawString(ModalDialog.field_K + EquipmentCatalog.field_c[var6_int].field_b[1] + "%", -this.field_i + 512, 347, 0, -1);
                    }
                    AccountRequestState.field_f.drawString(DisplayMode.field_c + EquipmentCatalog.field_c[var6_int].field_g[1] + "%", 362 - this.field_i, 362, 0, -1);
                    if (0 < EquipmentCatalog.field_c[var6_int].field_b[2]) {
                      AccountRequestState.field_f.drawString(ModalDialog.field_K + EquipmentCatalog.field_c[var6_int].field_b[2] + "%", 512 - this.field_i, 362, 0, -1);
                    }
                    AccountRequestState.field_f.drawString(ClientNoticeSelectionState.field_e + EquipmentCatalog.field_c[var6_int].field_s, 362 - this.field_i, 377, 0, -1);
                    return;
                  }
                  AccountRequestState.field_f.drawString(GameAssetState.field_e + EquipmentCatalog.field_c[var6_int].field_l + LoginReconnectState.field_a, 362 - this.field_i, 332, 0, -1);
                  var8 = EquipmentCatalog.field_c[var6_int].field_g[0];
                  if (var6_int == 8 ||
                    var6_int == 9) {
                    var8 = 4 * var8 / 5;
                  }
                  if (var6_int == 12 ||
                    13 == var6_int) {
                    var8 = 3 * var8 / 4;
                  }
                  if (var6_int == 14) {
                    var8 = 2 * var8 / 3;
                  }
                  AccountRequestState.field_f.drawString(DiskCacheWorker.field_g + var8 + "%", 362 - this.field_i, 347, 0, -1);
                  AccountRequestState.field_f.drawString(ModalDialog.field_K + EquipmentCatalog.field_c[var6_int].field_b[0] + "%", -this.field_i + 512, 347, 0, -1);
                  AccountRequestState.field_f.drawString(ClientNoticeSelectionState.field_e + EquipmentCatalog.field_c[var6_int].field_s, -this.field_i + 362, 362, 0, -1);
                  return;
                }
                AccountRequestState.field_f.drawString(GameAssetState.field_e + EquipmentCatalog.field_c[var6_int].field_l + LoginReconnectState.field_a, -this.field_i + 362, 332, 0, -1);
                AccountRequestState.field_f.drawString(IntHashTable.field_c + "15", 362 - this.field_i, 347, 0, -1);
                AccountRequestState.field_f.drawString(ClientNoticeSelectionState.field_e + EquipmentCatalog.field_c[var6_int].field_s, -this.field_i + 362, 362, 0, -1);
              }
            } else {
              var6_int = -1 - param1.field_D;
              if (LoginDialogAndParagraphLayout.field_a[var6_int].field_l) {
                GameTextArchiveLoader.field_b[1].draw(357 - this.field_i, 386);
                Bzip2State.field_a[var6_int].draw(-Bzip2State.field_a[var6_int].field_p + 362 - this.field_i, 100 - Bzip2State.field_a[var6_int].field_v);
                param1.drawCenteredTextWithOutline(FrameTimer.field_f, 124, 0, 16777215, -this.field_i + 493, -31335, LoginDialogAndParagraphLayout.field_a[var6_int].field_m);
                param1.drawCenteredTextWithOutline(FrameTimer.field_f, 154, 0, 16777215, 493 - (this.field_i - 64), -31335, LoginDialogAndParagraphLayout.field_a[var6_int].field_i);
                AccountRequestState.field_f.drawString(ImageProducerRasterBuffer.field_n + LoginDialogAndParagraphLayout.field_a[var6_int].field_g, -this.field_i + 362, 362, 0, -1);
                AccountRequestState.field_f.drawString(ClientNoticeSelectionState.field_e + LoginDialogAndParagraphLayout.field_a[var6_int].field_f, 362 - this.field_i, 377, 0, -1);
                var7 = AccountRequestState.field_f.lineCount(LoginDialogAndParagraphLayout.field_a[var6_int].field_k, 263);
                SoftwareRasterizer.fillRectangleAlpha(360 - this.field_i, -82 + (397 - 14 * var7), 268, 4 + var7 * 14, 0, 96);
                SoftwareRasterizer.drawHorizontalLineAlpha(360 - this.field_i, -90 + (397 - var7 * 14) + 8, 268, 16777215, 192);
                SoftwareRasterizer.drawHorizontalLineAlpha(-this.field_i + 360, 318, 268, 16777215, 192);
                ServiceLookupRequest.drawWrappedGameText(362 - this.field_i, 14, 16777215, -60 - var7 * 14 + 397, LoginDialogAndParagraphLayout.field_a[var6_int].field_k, (byte) 103, -this.field_i + 625);
              } else {
                if (0 < param1.field_jb) {
                  GameTextArchiveLoader.field_b[0].draw(-this.field_i + 357, 386);
                  if (-this.field_i + 357 <= DisplayMode.field_j &&
                    -this.field_i + 357 + 274 >= DisplayMode.field_j &&
                    386 <= MouseWheelInput.field_b &&
                    MouseWheelInput.field_b <= 420) {
                    SoftwareRasterizer.drawRectangleOutline(-this.field_i + 357, 386, 274, 34, 16777215);
                    this.field_b = true;
                  }
                }
                Bzip2State.field_a[var6_int].draw(362 - Bzip2State.field_a[var6_int].field_p - this.field_i, 100 - Bzip2State.field_a[var6_int].field_v);
                param1.drawCenteredTextWithOutline(FrameTimer.field_f, 124, 0, 16777215, -this.field_i + 493, -31335, LoginDialogAndParagraphLayout.field_a[var6_int].field_b);
                var7 = AccountRequestState.field_f.lineCount(LoginDialogAndParagraphLayout.field_a[var6_int].field_k, 263);
                SoftwareRasterizer.fillRectangleAlpha(360 - this.field_i, -90 + (397 + (-(14 * var7) + 8)), 268, -10 + (14 * var7 + 14), 0, 96);
                SoftwareRasterizer.drawHorizontalLineAlpha(-this.field_i + 360, -90 + (397 - (14 * var7 - 8)), 268, 16777215, 192);
                SoftwareRasterizer.drawHorizontalLineAlpha(-this.field_i + 360, 318, 268, 16777215, 192);
                ServiceLookupRequest.drawWrappedGameText(362 - this.field_i, 14, 16777215, 337 - 14 * var7, LoginDialogAndParagraphLayout.field_a[var6_int].field_a, (byte) 122, 625 - this.field_i);
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_350_0 = var3;
          stackIn_350_1 = new StringBuilder().append("ch.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_351_2 = "null";
          } else {
            stackIn_351_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_350_0), ((StringBuilder) (Object) stackIn_350_1).append(stackIn_351_2).append(')').toString());
        }
    }

    final static void drawStartupLogoAnimation(byte param0, int param1, int param2) {
        int var3;
        int var4;
        int var5;
        int var6;
        int var7;
        int var8;
        int[] var9;
        int var6Lifetime1;
        int var7Lifetime1;
        var8 = Terraphoenix.field_V;
        if (LoginMethodPreference.field_f < 0) {
          return;
        }
        var3 = param2 - 135;
        var4 = param1 - 35;
        var5 = 256;
        if (LoginMethodPreference.field_f < 75) {
          var5 = (LoginMethodPreference.field_f << 8) / 75;
        }
        if (LoginMethodPreference.field_f > 200) {
          var5 = (-LoginMethodPreference.field_f + 250 << 8) / 50;
        }
        if (param0 != -79) {
          var9 = (int[]) null;
          ResearchScreen.fillHalfBlendSpan(-64, -120, 87, (int[]) null, 24);
        }
        IntrusiveNodeHashTable.pushSpriteRenderTarget(1, StandardContentDialog.field_ib);
        RasterViewport.syncViewportToRasterClip();
        SoftwareRasterizer.clearRaster();
        DebouncedFieldValidator.drawStartupLogoMeshes(-2766);
        if (256 > var5) {
          SoftwareRasterizer.fillRectangleAlpha(0, 0, SoftwareRasterizer.field_k, SoftwareRasterizer.field_j, 0, 256 - var5);
        }
        MessageKeys.popRasterState(false);
        if (LoginMethodPreference.field_f >= 150) {
          AchievementNotification.field_l.drawWithOpacity(var3 + 15, 10 + var4, var5);
        } else {
          StandardContentDialog.field_ib.drawHalfSize(var3, var4);
        }
        var6 = -125 + LoginMethodPreference.field_f;
        if (0 < var6 &&
          50 > var6) {
          if (var6 >= 20) {
            if (var6 >= 30) {
              var7 = (50 - var6) * 256 / 20;
              StartupLogoAndShieldArtwork.field_a.drawAdditive(var3, var4, var7);
            } else {
              StartupLogoAndShieldArtwork.field_a.drawAdditive(var3, var4, 256);
            }
          } else {
            var7 = var6 * 256 / 20;
            StartupLogoAndShieldArtwork.field_a.drawAdditive(var3, var4, var7);
          }
        }
        var6Lifetime1 = -140 + LoginMethodPreference.field_f;
        if (0 < var6Lifetime1) {
          var7Lifetime1 = 256;
          if (var6Lifetime1 < 20) {
            var7Lifetime1 = 256 * var6Lifetime1 / 20;
          }
          ValidatedTextField.field_Y.drawWithOpacity(var3 + 15, var4 + 10, var5 * var7Lifetime1 >> 8);
        }
        return;
    }

    ResearchScreen() {
        this.field_e = -1;
        this.field_f = -1;
        this.field_i = -356;
        MusicPatch.playIndexedSoundEffectWithIntGuard(37, 26);
        this.field_a = false;
    }

    final ResearchScreen advanceResearchScreenTransition(byte param0, Terraphoenix param1) {
        RuntimeException var3 = null;
        Terraphoenix var4 = null;
        ResearchScreen stackIn_3_0 = null;
        RuntimeException stackIn_17_0 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (this.field_a) {
            stackIn_3_0 = this.advanceResearchScreenExit(-356);
            return stackIn_3_0;
          }
          if (this.field_i >= 0) {
            if (param0 != -29) {
              var4 = (Terraphoenix) null;
              this.drawResearchArmorCard(false, (byte) -11, -60, -33, (Terraphoenix) null, -119);
            }
            return this;
          }
          param1.field_G = 0;
          this.field_i = 9 * this.field_i / 10;
          this.field_i = this.field_i + 1;
          if (this.field_i >= 0) {
            this.field_i = 0;
            ClientScreenState.field_i = 3;
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_17_0 = var3;
          stackIn_17_1 = new StringBuilder().append("ch.I(").append(param0).append(',');
          if (param1 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_17_0), ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(')').toString());
        }
    }

    private final void drawResearchArmorCard(boolean param0, byte param1, int param2, int param3, Terraphoenix param4, int param5) {
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var7_int = 0;
        RuntimeException var7 = null;
        try {
          if (DisplayMode.field_j >= this.field_i + 57 &&
            DisplayMode.field_j < this.field_i + 323 &&
            MouseWheelInput.field_b >= param3 &&
            92 + param3 > MouseWheelInput.field_b) {
            param4.field_gb = -param2 - 1;
            if (-param4.field_gb != this.field_e) {
              this.field_e = -param4.field_gb;
              MusicPatch.playIndexedSoundEffectWithIntGuard(54, 29);
            }
            SoftwareRasterizer.drawRectangleOutline(this.field_i + 57, param3, 266, 92, 16777215);
          }
          SoftwareRasterizer.intersectClip(59 + this.field_i, param3 + 2, this.field_i + 321, 66 + param3);
          Bzip2State.field_a[param2].drawRotatedAndScaledSprite(0, 128, 190 + this.field_i, param3 + 2 + 32, (byte) 21);
          SoftwareRasterizer.setClip(this.field_i + 57, 62, this.field_i + 323, 415);
          AccountRequestState.field_f.drawString(LoginDialogAndParagraphLayout.field_a[param2].field_m, 65 + this.field_i, 82 + param3, 0, -1);
          if (param0) {
            AccountRequestState.field_f.drawRightAligned(ImageProducerRasterBuffer.field_n + (LoginDialogAndParagraphLayout.field_a[param2].field_g + LoginDialogAndParagraphLayout.field_a[param2].field_d), this.field_i + 319, 16 + param3, 0, -1);
          }
          var7_int = -117 / ((-72 - param1) / 54);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = decompiledCaughtException;
          stackIn_16_0 = var7;
          stackIn_16_1 = new StringBuilder().append("ch.A(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param5).append(')').toString());
        }
    }

    static {
        field_h = "Evacuate with data";
        mouseY = -1;
    }
}
