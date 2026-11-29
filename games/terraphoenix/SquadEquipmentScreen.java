/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class SquadEquipmentScreen {
    int field_f;
    private int field_d;
    boolean field_b;
    static IntrusiveDeque field_i;
    static int[] field_a;
    private int field_g;
    static int field_h;
    static int[] field_e;
    static Sprite field_c;

    final SquadEquipmentScreen advanceEquipmentScreenTransition(Terraphoenix param0, int param1) {
        RuntimeException var3 = null;
        SquadEquipmentScreen stackIn_2_0 = null;
        SquadEquipmentScreen stackIn_6_0 = null;
        RuntimeException stackIn_16_0 = null;
        StringBuilder stackIn_16_1 = null;
        String stackIn_17_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param1 != 11803) {
            stackIn_2_0 = (SquadEquipmentScreen) null;
            return stackIn_2_0;
          }
          if (this.field_b) {
            stackIn_6_0 = this.advanceEquipmentScreenExit((byte) -19);
            return stackIn_6_0;
          }
          if (this.field_f >= 0) {
            return this;
          }
          param0.field_G = 0;
          this.field_f = 9 * this.field_f / 10;
          this.field_f = this.field_f + 1;
          if (this.field_f >= 0) {
            this.field_f = 0;
            ClientScreenState.field_i = 4;
          }
          return this;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_16_0 = var3;
          stackIn_16_1 = new StringBuilder().append("vl.D(");
          if (param0 == null) {
            stackIn_17_2 = "null";
          } else {
            stackIn_17_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_16_0), ((StringBuilder) (Object) stackIn_16_1).append(stackIn_17_2).append(',').append(param1).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != -1) {
          return;
        }
        field_c = null;
        field_i = null;
        field_e = null;
    }

    final static byte[] readEntireFile(int param0, File param1) {
        RuntimeException var2 = null;
        byte[] stackIn_3_0 = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0 < 21) {
            SquadEquipmentScreen.getAccountFormName(48);
          }
          stackIn_3_0 = AccountRequestState.readFileBytes(19758, param1, (int)param1.length());
          return stackIn_3_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_6_0 = var2;
          stackIn_6_1 = new StringBuilder().append("vl.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static String getAccountFormName(int param0) {
        if (param0 != 3) {
          field_c = (Sprite) null;
        }
        if (SectorCacheStore.field_d == IsaacCipher.field_f) {
          return QuickChatPhraseRepository.field_a;
        }
        if (!FrameTimer.field_a.hasValidationResponse(-113)) {
          return FrameTimer.field_a.getSubmittedText(-123);
        }
        if (MissionDebriefLabels.field_a == SectorCacheStore.field_d) {
          return FrameTimer.field_a.getSubmittedText(-121);
        }
        return VerticalScrollbar.field_Hb;
    }

    private final SquadEquipmentScreen advanceEquipmentScreenExit(byte param0) {
        this.field_f = this.field_f - 8;
        if (this.field_f <= -356) {
          return null;
        }
        int var2 = 18 / ((param0 - 41) / 55);
        return this;
    }

    final void drawSquadEquipmentScreen(int param0, Terraphoenix param1) {
        RuntimeException stackIn_403_0 = null;
        StringBuilder stackIn_403_1 = null;
        String stackIn_404_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var3_int = 0;
        RuntimeException var3 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        String var8_ref_String = null;
        int var9 = 0;
        Sprite var9_ref_ci = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        String var14 = null;
        String var15 = null;
        Sprite var16 = null;
        Sprite var17 = null;
        Sprite var18 = null;
        var13 = Terraphoenix.field_V;
        try {
          param1.field_yb = false;
          SoftwareRasterizer.setClip(0, 0, 640, 56 + this.field_f / 4);
          AccountDialogInput.field_d.drawOpaque(0, this.field_f / 4 + 0);
          SoftwareRasterizer.setClip(0, 56, 356 + this.field_f, 369);
          AccountDialogInput.field_d.drawOpaque(0 + this.field_f, 0);
          SoftwareRasterizer.setClip(0, 369, 356 + this.field_f, 480);
          SoftwareRasterizer.fillRectangle(0, 0, 640, 480, 0);
          SoftwareRasterizer.setClip(356 - this.field_f, 56, 640, 369);
          AccountDialogInput.field_d.drawOpaque(0 - this.field_f, 0);
          SoftwareRasterizer.setClip(-this.field_f + 356, 369, 640, 480);
          SoftwareRasterizer.fillRectangle(0, 0, 640, 480, 0);
          SoftwareRasterizer.setClip(0, -this.field_f + 369, 640, 480);
          AccountDialogInput.field_d.drawOpaque(0, -this.field_f + 0);
          SoftwareRasterizer.resetClip();
          IncomingPacketState.field_b.draw(624 - IncomingPacketState.field_b.field_r, -IncomingPacketState.field_b.field_t + 464 - this.field_f);
          if (param1.field_wb == null) {
            if (DisplayMode.field_j >= 624 - IncomingPacketState.field_b.field_r &&
              DisplayMode.field_j <= 624 &&
              -this.field_f + (464 - IncomingPacketState.field_b.field_t) <= MouseWheelInput.field_b &&
              464 - this.field_f >= MouseWheelInput.field_b) {
              SoftwareRasterizer.fillRectangleAlpha(624 - IncomingPacketState.field_b.field_r, 464 - this.field_f - IncomingPacketState.field_b.field_t, IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 16777215, 128);
            }
          } else {
            SoftwareRasterizer.fillRectangleAlpha(-IncomingPacketState.field_b.field_r + 624, -this.field_f + 464 - IncomingPacketState.field_b.field_t, IncomingPacketState.field_b.field_r, IncomingPacketState.field_b.field_t, 0, 192);
          }
          param1.field_I.field_a[0] = 100;
          var3_int = param1.field_Bb;
          param1.field_I.field_a[1] = 100;
          param1.field_I.field_d[0] = 100;
          EquipmentCatalog.field_c[1].field_q = true;
          LoginDialogAndParagraphLayout.field_a[2].field_e = true;
          param1.field_gb = 0;
          if (var3_int >= 7) {
            LoginDialogAndParagraphLayout.field_a[1].field_e = false;
            param1.field_I.field_d[1] = 100;
          }
          if (var3_int >= 3) {
            param1.field_I.field_a[2] = 100;
            EquipmentCatalog.field_c[2].field_q = false;
          }
          var4 = 58;
          var5 = 4;
          if (EquipmentCatalog.field_c[6].field_t) {
            var5 = 5;
          }
          if (EquipmentCatalog.field_c[8].field_t ||
            EquipmentCatalog.field_c[12].field_t) {
            var5 = 6;
          }
          for (var6 = 0; var6 < var5; var6++) {
            ClientStartupAndLoginServices.field_f[var6 + 1].draw(5 + this.field_f, var4);
            if (var6 == param1.field_hb) {
              ClientStartupAndLoginServices.field_f[0].draw(5 + this.field_f, var4);
            }
            if (DisplayMode.field_j >= this.field_f + 5 &&
              5 + (-this.field_f + ClientStartupAndLoginServices.field_f[0].field_r) > DisplayMode.field_j &&
              var4 <= MouseWheelInput.field_b &&
              MouseWheelInput.field_b < var4 + ClientStartupAndLoginServices.field_f[0].field_t) {
              param1.field_Eb = new String[1];
              param1.field_Eb[0] = EquipmentCategoryLabels.field_c[0];
              if (var6 == 1) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[1];
              }
              if (var6 == 2) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[2];
              }
              if (var6 == 3) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[3];
              }
              if (var6 == 4) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[4];
              }
              if (var6 == 5) {
                param1.field_Eb[0] = EquipmentCategoryLabels.field_c[5];
              }
              SoftwareRasterizer.drawRectangleOutline(5 + this.field_f, var4, ClientStartupAndLoginServices.field_f[0].field_r, ClientStartupAndLoginServices.field_f[0].field_t, 16777215);
              if (var6 != this.field_d) {
                this.field_d = var6;
                MusicPatch.playIndexedSoundEffectWithIntGuard(67, 28);
              }
              if (EquipmentInstance.field_f == 1 &&
                param1.field_wb == null) {
                if (param1.field_hb != var6) {
                  param1.field_G = 0;
                  this.field_g = -1;
                  MusicPatch.playIndexedSoundEffectWithIntGuard(119, 30);
                }
                param1.field_hb = var6;
              }
            }
            var4 += 52;
          }
          if (param1.field_hb == 0) {
            AccountRequestState.field_f.drawCentred(EquipmentCategoryLabels.field_c[0], this.field_f + 189, 79, 65280, -1);
          }
          if (param1.field_hb == 1) {
            AccountRequestState.field_f.drawCentred(EquipmentCategoryLabels.field_c[1], this.field_f + 189, 79, 65280, -1);
          }
          if (param1.field_hb == 2) {
            AccountRequestState.field_f.drawCentred(EquipmentCategoryLabels.field_c[2], 189 + this.field_f, 79, 65280, -1);
          }
          if (param1.field_hb == 3) {
            AccountRequestState.field_f.drawCentred(EquipmentCategoryLabels.field_c[3], this.field_f + 189, 79, 65280, -1);
          }
          if (param1.field_hb == 4) {
            AccountRequestState.field_f.drawCentred(EquipmentCategoryLabels.field_c[4], this.field_f + 189, 79, 65280, -1);
          }
          if (param1.field_hb == 5) {
            AccountRequestState.field_f.drawCentred(EquipmentCategoryLabels.field_c[5], this.field_f + 189, 79, 65280, -1);
          }
          SoftwareRasterizer.setClip(this.field_f + 57, 84, 323 + this.field_f, 364);
          var4 = 84 - param1.field_G;
          for (var6 = -1 + EquipmentCatalog.field_c.length; var6 >= 0; var6--) {
            boolean decompiledFrameRemainder0 = true;
            if (EquipmentCatalog.field_c[var6].field_t) {
              regionExit1: {
                if (param1.field_hb == 0) {
                  switch (var6) {
                    case 0:
                      break regionExit1;
                    case 3:
                      break regionExit1;
                    case 8:
                      break regionExit1;
                    case 12:
                      break regionExit1;
                    default:
                      break;
                  }
                }
                if (param1.field_hb == 1) {
                  switch (var6) {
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
                if (2 != param1.field_hb ||
                  var6 != 17) {
                  if (param1.field_hb == 3) {
                    if (var6 == 5) {
                      break regionExit1;
                    }
                    if (11 == var6) {
                      break regionExit1;
                    }
                  }
                  if (4 == param1.field_hb) {
                    switch (var6) {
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
                    decompiledFrameRemainder0 = (var6 == 8 ||
                      var6 == 9 ||
                      12 == var6 ||
                      var6 == 13 ||
                      var6 == 14 ||
                      15 == var6);
                  }
                }
              }
              if (decompiledFrameRemainder0) {
                boolean decompiledFrameRemainder3 = true;
                if (0 < param1.field_I.field_a[var6]) {
                  if (MouseWheelInput.field_b > 84 &&
                    364 > MouseWheelInput.field_b &&
                    DisplayMode.field_j >= 57 + this.field_f &&
                    DisplayMode.field_j < BattleState.field_g.field_r + (57 + this.field_f) &&
                    MouseWheelInput.field_b >= var4 &&
                    MouseWheelInput.field_b < var4 + BattleState.field_g.field_t) {
                    BattleState.field_g.drawTransparentWithIntensity(57 + this.field_f, var4, 384);
                    param1.field_gb = 1 + var6;
                    if ((this.field_g != param1.field_gb)) {
                      this.field_g = param1.field_gb;
                      MusicPatch.playIndexedSoundEffectWithIntGuard(101, 29);
                    }
                    decompiledFrameRemainder3 = false;
                  }
                  else {
                    BattleState.field_g.draw(57 + this.field_f, var4);
                  }
                } else {
                  BattleState.field_g.drawTransparentWithIntensity(this.field_f + 57, var4, 128);
                }
                SoftwareRasterizer.intersectClip(59 + this.field_f, 2 + var4, this.field_f + 321, var4 + 66);
                if (var6 != 5 &&
                  11 != var6) {
                  CampaignSaveRequest.field_i[var6].drawRotatedAndScaledSprite(192, 128, 164 + this.field_f, 50 + (var4 + 2), (byte) 21);
                } else {
                  var7 = 0;
                  if (var6 == 5) {
                    var7 -= 10;
                  }
                  var8 = 4;
                  CampaignSaveRequest.field_i[var6].drawRotatedAndScaledSprite(192, 128, var7 + (this.field_f + 164) - 64, 50 + (var4 + 2 + var8), (byte) 21);
                }
                SoftwareRasterizer.setClip(this.field_f + 57, 84, this.field_f + 323, 364);
                if (param1.field_I.field_a[var6] > 50) {
                  param1.field_I.field_a[var6] = 55;
                }
                if (!EquipmentCatalog.field_c[var6].field_q &&
                  !EquipmentCatalog.field_c[var6].field_f) {
                  param1.field_I.field_a[var6] = 55;
                }
                if (EquipmentCatalog.field_c[var6].field_q &&
                  param1.field_Fb > 0 &&
                  param1.field_I.field_a[var6] < 50) {
                  ClientStartupAndLoginServices.field_f[7].drawTransparentWithIntensity(59 + this.field_f, 2 + var4, (int)(120.0 * Math.cos(AccountFormLabels.field_f)) + 120);
                  var7 = 1;
                  if (var6 == 3) {
                    var7 = 2;
                  }
                  if (var6 == 5) {
                    var7 = 4;
                  }
                  if (var6 == 5 &&
                    EquipmentCatalog.field_c[11].field_t) {
                    var7 = 8;
                  }
                  if (var6 == 2 &&
                    EquipmentCatalog.field_c[10].field_t) {
                    var7 = 2;
                  }
                  if (var6 == 18 &&
                    EquipmentCatalog.field_c[10].field_t) {
                    var7 = 2;
                  }
                  if (var6 == 7 &&
                    EquipmentCatalog.field_c[16].field_t) {
                    var7 = 2;
                  }
                  if (6 == var6 &&
                    EquipmentCatalog.field_c[16].field_t) {
                    var7 = 2;
                  }
                  if (var6 == 2 &&
                    EquipmentCatalog.field_c[16].field_t) {
                    var7 = 4;
                  }
                  if (var6 == 18 &&
                    EquipmentCatalog.field_c[16].field_t) {
                    var7 = 4;
                  }
                  if (!(1 >= param1.field_Fb) ||
                    var7 > 1) {
                    var14 = Integer.toString(param1.field_Fb);
                    var8_ref_String = var14;
                    if (var7 > 1) {
                      var8_ref_String = var14 + "*" + var7;
                    }
                    AccountRequestState.field_f.drawCentred(var8_ref_String, this.field_f + 90, 32 + var4 + 8, 0, -1);
                    AccountRequestState.field_f.drawCentred(var8_ref_String, this.field_f + 88, var4 + 32 + 8, 0, -1);
                    AccountRequestState.field_f.drawCentred(var8_ref_String, 89 + this.field_f, 32 + (var4 + 9), 0, -1);
                    AccountRequestState.field_f.drawCentred(var8_ref_String, this.field_f + 89, 7 + (var4 + 32), 0, -1);
                    AccountRequestState.field_f.drawCentred(var8_ref_String, this.field_f + 89, 8 + var4 + 32, 16777215, -1);
                  }
                  if (DisplayMode.field_j >= 59 + this.field_f &&
                    DisplayMode.field_j < 103 + this.field_f &&
                    var4 + 2 <= MouseWheelInput.field_b &&
                    MouseWheelInput.field_b < 2 + (var4 + 44)) {
                    param1.field_yb = true;
                    param1.field_gb = 1 + var6;
                    SoftwareRasterizer.drawRectangleOutline(this.field_f + 59, 2 + var4, 44, 44, 16777215);
                  }
                }
                var7 = 65280;
                if (param1.field_I.field_a[var6] <= 0) {
                  var7 = 16711680;
                  AccountRequestState.field_f.drawString(EquipmentCatalog.field_c[var6].field_j, this.field_f + 65, 82 + var4, var7, -1);
                  AccountRequestState.field_f.drawRightAligned(AsyncUrlDownload.field_j, this.field_f + 313, 82 + var4, var7, -1);
                } else {
                  AccountRequestState.field_f.drawString(EquipmentCatalog.field_c[var6].field_j, 65 + this.field_f, 82 + var4, var7, -1);
                  if (param1.field_I.field_a[var6] < 50) {
                    AccountRequestState.field_f.drawRightAligned(MissionResult.field_c + param1.field_I.field_a[var6], this.field_f + 313, var4 + 82, var7, -1);
                  }
                }
                if (var6 != 17) {
                  if (var6 != 5 &&
                    var6 != 11 &&
                    4 != var6 &&
                    var6 != 15) {
                    if (8 != var6 &&
                      var6 != 9 &&
                      var6 != 10) {
                      if (1 == var6) {
                        AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + 10 * EquipmentCatalog.field_c[var6].field_l, this.field_f + 319, 16 + var4, var7, -1);
                      } else {
                        AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + EquipmentCatalog.field_c[var6].field_l, this.field_f + 319, 16 + var4, var7, -1);
                      }
                    } else {
                      AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + EquipmentCatalog.field_c[var6].field_l * 3, 319 + this.field_f, 16 + var4, var7, -1);
                    }
                  } else {
                    AccountRequestState.field_f.drawRightAligned(GameAssetState.field_e + EquipmentCatalog.field_c[var6].field_l + InputValidationStatus.field_a, 319 + this.field_f, 16 + var4, var7, -1);
                  }
                  if (EquipmentCatalog.field_c[var6].field_o > 1) {
                    AccountRequestState.field_f.drawRightAligned(StartupMeshRenderer.field_f + EquipmentCatalog.field_c[var6].field_o, 319 + this.field_f, 30 + var4, var7, -1);
                  }
                  if (var6 != 5 &&
                    11 != var6) {
                    var8 = EquipmentCatalog.field_c[var6].field_g[0];
                    if (8 == var6 ||
                      var6 == 9) {
                      var8 = var8 * 4 / 5;
                    }
                    if (var6 == 12 ||
                      var6 == 13) {
                      var8 = 3 * var8 / 4;
                    }
                    if (var6 == 14) {
                      var8 = var8 * 2 / 3;
                    }
                    AccountRequestState.field_f.drawRightAligned(DiskCacheWorker.field_g + var8 + "%", 319 + this.field_f, var4 + 16 + 28, var7, -1);
                    if (0 < EquipmentCatalog.field_c[var6].field_b[2] &&
                      5 >= EquipmentCatalog.field_c[var6].field_b[2]) {
                      AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[0], 319 + this.field_f, 16 + var4 + 42, var7, -1);
                    }
                    if (EquipmentCatalog.field_c[var6].field_b[2] > 5 &&
                      10 >= EquipmentCatalog.field_c[var6].field_b[2]) {
                      AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[1], this.field_f + 319, 16 + (var4 + 42), var7, -1);
                    }
                    if (EquipmentCatalog.field_c[var6].field_b[2] > 10 &&
                      EquipmentCatalog.field_c[var6].field_b[2] <= 20) {
                      AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[2], 319 + this.field_f, 16 + (var4 + 42), var7, -1);
                    }
                    if (EquipmentCatalog.field_c[var6].field_b[2] > 20) {
                      AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[3], 319 + this.field_f, 16 + (var4 + 42), var7, -1);
                    }
                    if (0 == EquipmentCatalog.field_c[var6].field_b[2]) {
                      AccountRequestState.field_f.drawRightAligned(TextFieldValidator.field_h[4], 319 + this.field_f, var4 + 58, var7, -1);
                    }
                  }
                } else {
                  AccountRequestState.field_f.drawRightAligned(ImageProducerRasterBuffer.field_n + 50, this.field_f + 319, 16 + var4, var7, -1);
                }
                var4 += 92;
              }
            }
          }
          for (var6 = LoginDialogAndParagraphLayout.field_a.length - 1; var6 >= 0; var6--) {
            if (LoginDialogAndParagraphLayout.field_a[var6].field_l &&
              param1.field_hb == 2) {
              boolean decompiledFrameRemainder2 = true;
              if (param1.field_I.field_d[var6] > 0) {
                if (MouseWheelInput.field_b > 84 &&
                  MouseWheelInput.field_b < 364 &&
                  57 + this.field_f <= DisplayMode.field_j &&
                  DisplayMode.field_j < this.field_f + (57 + BattleState.field_g.field_r) &&
                  MouseWheelInput.field_b >= var4 &&
                  BattleState.field_g.field_t + var4 > MouseWheelInput.field_b) {
                  BattleState.field_g.drawTransparentWithIntensity(57 + this.field_f, var4, 384);
                  param1.field_gb = -1 - var6;
                  if ((this.field_g != -param1.field_gb)) {
                    this.field_g = -param1.field_gb;
                    MusicPatch.playIndexedSoundEffectWithIntGuard(77, 29);
                  }
                  decompiledFrameRemainder2 = false;
                }
                else {
                  BattleState.field_g.draw(this.field_f + 57, var4);
                }
              } else {
                BattleState.field_g.drawTransparentWithIntensity(57 + this.field_f, var4, 128);
              }
              SoftwareRasterizer.intersectClip(this.field_f + 59, 2 + var4, this.field_f + 321, var4 + 66);
              Bzip2State.field_a[var6].drawRotatedAndScaledSprite(0, 128, this.field_f + 190, 32 + (var4 + 2), (byte) 21);
              SoftwareRasterizer.setClip(this.field_f + 57, 84, 323 + this.field_f, 364);
              if (param1.field_I.field_d[var6] > 50) {
                param1.field_I.field_d[var6] = 55;
              }
              if (LoginDialogAndParagraphLayout.field_a[var6].field_e &&
                param1.field_Fb > 0 &&
                50 > param1.field_I.field_d[var6]) {
                ClientStartupAndLoginServices.field_f[7].drawTransparentWithIntensity(this.field_f + 59, var4 + 2, 120 + (int)(120.0 * Math.cos(AccountFormLabels.field_f)));
                var7 = 1;
                if (var6 == 1 &&
                  LoginDialogAndParagraphLayout.field_a[2].field_l) {
                  var7 = 2;
                }
                if (1 == var6 &&
                  LoginDialogAndParagraphLayout.field_a[3].field_l) {
                  var7 = 4;
                }
                if (var6 == 2 &&
                  LoginDialogAndParagraphLayout.field_a[3].field_l) {
                  var7 = 2;
                }
                if (!(param1.field_Fb <= 1) ||
                  var7 > 1) {
                  var15 = Integer.toString(param1.field_Fb);
                  var8_ref_String = var15;
                  if (1 < var7) {
                    var8_ref_String = var15 + "*" + var7;
                  }
                  AccountRequestState.field_f.drawCentred(var8_ref_String, 90 + this.field_f, 8 + var4 + 32, 0, -1);
                  AccountRequestState.field_f.drawCentred(var8_ref_String, 88 + this.field_f, var4 + 32 + 8, 0, -1);
                  AccountRequestState.field_f.drawCentred(var8_ref_String, this.field_f + 89, 32 + (var4 + 9), 0, -1);
                  AccountRequestState.field_f.drawCentred(var8_ref_String, 89 + this.field_f, 7 + var4 + 32, 0, -1);
                  AccountRequestState.field_f.drawCentred(var8_ref_String, 89 + this.field_f, 8 + var4 + 32, 16777215, -1);
                }
                if (59 + this.field_f <= DisplayMode.field_j &&
                  DisplayMode.field_j < 103 + this.field_f &&
                  2 + var4 <= MouseWheelInput.field_b &&
                  MouseWheelInput.field_b < 44 + var4 + 2) {
                  param1.field_gb = -var6 - 1;
                  param1.field_yb = true;
                  SoftwareRasterizer.drawRectangleOutline(this.field_f + 59, 2 + var4, 44, 44, 16777215);
                }
              }
              if (0 >= param1.field_I.field_d[var6]) {
                AccountRequestState.field_f.drawString(LoginDialogAndParagraphLayout.field_a[var6].field_m, 65 + this.field_f, var4 + 82, 16711680, -1);
                AccountRequestState.field_f.drawRightAligned(AsyncUrlDownload.field_j, this.field_f + 313, 82 + var4, 16711680, -1);
                AccountRequestState.field_f.drawRightAligned(ImageProducerRasterBuffer.field_n + (LoginDialogAndParagraphLayout.field_a[var6].field_g + LoginDialogAndParagraphLayout.field_a[var6].field_d), this.field_f + 319, var4 + 16, 16711680, -1);
              } else {
                AccountRequestState.field_f.drawString(LoginDialogAndParagraphLayout.field_a[var6].field_m, 65 + this.field_f, 82 + var4, 65280, -1);
                if (50 > param1.field_I.field_d[var6]) {
                  AccountRequestState.field_f.drawRightAligned(MissionResult.field_c + param1.field_I.field_d[var6], this.field_f + 313, var4 + 82, 65280, -1);
                }
                AccountRequestState.field_f.drawRightAligned(ImageProducerRasterBuffer.field_n + (LoginDialogAndParagraphLayout.field_a[var6].field_g + LoginDialogAndParagraphLayout.field_a[var6].field_d), this.field_f + 319, 16 + var4, 65280, -1);
              }
              var4 += 92;
            }
          }
          SoftwareRasterizer.resetClip();
          var4 = var4 + param1.field_G;
          var4 -= 84;
          if (EquipmentInstance.field_f != 1) {
            param1.field_J = false;
          }
          boolean decompiledFrameRemainder1 = true;
          if (var4 > 280) {
            var6 = 78120 / var4;
            var7 = param1.field_G * (-var6 + 279) / (var4 - 280);
            StandardContentDialog.field_hb.drawScaled(this.field_f + 337, var7 + 73, StandardContentDialog.field_hb.field_r, var6);
            if ((!param1.field_J) &&
              (decompiledFrameRemainder1 = !(337 + this.field_f > DisplayMode.field_j))) {
              decompiledFrameRemainder1 = !(this.field_f + (337 + StandardContentDialog.field_hb.field_r) <= DisplayMode.field_j);
            }
            if ((decompiledFrameRemainder1) && (62 <= MouseWheelInput.field_b &&
              363 > MouseWheelInput.field_b &&
              EquipmentInstance.field_f == 1)) {
              var8 = var6 / 2 + 73;
              var9 = -(var6 / 2) + 352;
              if (param1.field_J &&
                param1.field_wb == null) {
                var9 = param1.field_rb;
                var8 = param1.field_eb;
                if (var8 > MouseWheelInput.field_b) {
                  param1.field_G = 0;
                } else {
                  if (var9 < MouseWheelInput.field_b) {
                    param1.field_G = -280 + var4;
                  } else {
                    param1.field_G = (var4 - 280) * (-var8 + MouseWheelInput.field_b) / (var9 - var8);
                  }
                }
                decompiledFrameRemainder1 = false;
              }
              else {
                if (73 + var7 < MouseWheelInput.field_b &&
                  var7 + (73 + var6) > MouseWheelInput.field_b) {
                  param1.field_rb = var9 - var6 / 2 + (MouseWheelInput.field_b - var7) - 73;
                  param1.field_J = true;
                  param1.field_eb = -var7 + (-73 + var8) + (-(var6 / 2) + MouseWheelInput.field_b);
                } else {
                  if (param1.field_wb == null) {
                    if (var8 > MouseWheelInput.field_b) {
                      param1.field_G = 0;
                    } else {
                      if (var9 >= MouseWheelInput.field_b) {
                        param1.field_G = (var4 - 280) * (-var8 + MouseWheelInput.field_b) / (var9 - var8);
                      } else {
                        param1.field_G = var4 - 280;
                      }
                    }
                    param1.field_eb = var8;
                    param1.field_rb = var9;
                    param1.field_J = true;
                  }
                }
              }
            }
          } else {
            SoftwareRasterizer.fillRectangle(this.field_f + 333, 58, 19, 309, 0);
          }
          var6 = 4;
          if (var3_int > 0) {
            var6 = 8;
          }
          if (var3_int > 3) {
            var6 = 12;
          }
          if (var3_int > 12) {
            var6 = 0;
          }
          var7 = 0;
          for (var8 = 0; 12 > var8; var8++) {
            if (param1.field_nb[var8] != null) {
              if (param1.field_nb[param1.field_qb] == null) {
                param1.field_qb = var8;
              }
              var7++;
            }
          }
          if (var6 > var7) {
            var7 = var6;
          }
          if (var7 > 1) {
            var8 = 550 / (-1 + var7);
          } else {
            var8 = 90;
          }
          if (param0 > -93) {
            return;
          }
          if (var8 > 90) {
            var8 = 90;
          }
          for (var9 = var7 - 1; var9 >= 0; var9--) {
            var10 = var8;
            if (param1.field_qb == var9) {
              var10 = 90;
            }
            var11 = var8 * var9;
            var4 = 384;
            if (var9 > param1.field_qb) {
              var11 = var11 + (-var8 + 90);
            }
            if (param1.field_nb[var9] == null) {
              BattleMessage.field_i.draw(var10 + (var11 - BattleMessage.field_i.field_r), -this.field_f + 370);
              var12 = (120 + (int)(Math.sin(AccountFormLabels.field_f) * 120.0)) * 65793;
              if (AccountRequestState.field_f.stringWidth(ViewportSizingController.field_v) <= -5 + var8) {
                AccountRequestState.field_f.drawString(ViewportSizingController.field_v, var11 + 5, -this.field_f + var4, var12, -1);
              } else {
                AccountRequestState.field_f.drawString(AccountServiceResult.field_e, 5 + var11, -this.field_f + var4, var12, -1);
              }
            } else {
              if (var9 != param1.field_qb) {
                BattleMessage.field_i.draw(-BattleMessage.field_i.field_r + (var11 + var10), 370 - this.field_f);
                AccountRequestState.field_f.drawString(param1.field_nb[var9].formatRecruitNameToWidth(-1426, -8 + var10), var11, -this.field_f + var4, 52224, -1);
              } else {
                field_c.draw(var10 + var11 - field_c.field_r, -this.field_f + 370);
                AccountRequestState.field_f.drawString(param1.field_nb[var9].formatRecruitNameToWidth(-1426, -8 + var10), var11, -this.field_f + var4, 65280, -1);
              }
            }
          }
          if (null != param1.field_nb[param1.field_qb]) {
            PcmPlayerPump.field_g[param1.field_nb[param1.field_qb].field_d].draw(10, -this.field_f + 9 + var4);
            Bzip2State.drawWrappedSquadLabel(120, 24, -this.field_f + 630, param1.field_nb[param1.field_qb].getRecruitNameWithRank(1), -this.field_f + 362, 88, 65280);
            if (param1.field_nb[param1.field_qb].field_b != null) {
              var16 = CampaignSaveRequest.field_i[param1.field_nb[param1.field_qb].field_b.field_g];
              var9_ref_ci = var16;
              var10 = -(3 * var16.field_p / 4) + (-(3 * var16.field_r / 8) + 398);
              var11 = -(var16.field_v * 3 / 4) + 213 - 3 * var16.field_t / 8;
              var9_ref_ci.drawScaled(-this.field_f + var10, var11, 75, 150);
            }
            if (param1.field_nb[param1.field_qb].field_A != null) {
              var17 = CampaignSaveRequest.field_i[param1.field_nb[param1.field_qb].field_A.field_g];
              var9_ref_ci = var17;
              var10 = -(var17.field_p * 3 / 4) + (-(3 * var17.field_r / 8) + 593);
              var11 = 194 - var17.field_t * 3 / 8 - 3 * var17.field_v / 4;
              var9_ref_ci.drawScaled(-this.field_f + var10, var11, 75, 150);
              AccountRequestState.field_f.drawCentred(param1.field_nb[param1.field_qb].field_A.field_d + " / " + EquipmentCatalog.field_c[param1.field_nb[param1.field_qb].field_A.field_g].field_o, -this.field_f + 593, 264, 65280, -1);
            }
            if (null != param1.field_nb[param1.field_qb].field_m) {
              Bzip2State.field_a[param1.field_nb[param1.field_qb].field_m.field_f].drawScaled(-this.field_f + 453, 139, 87, 87);
            }
            if (null != param1.field_nb[param1.field_qb].field_i) {
              var18 = CampaignSaveRequest.field_i[param1.field_nb[param1.field_qb].field_i.field_g].copy();
              var18.rotateClockwise();
              var10 = -(var18.field_p * 3 / 4) + (597 - 3 * var18.field_r / 8);
              var11 = -(var18.field_v * 3 / 4) - 3 * var18.field_t / 8 + 297;
              var18.drawScaled(-this.field_f + var10, var11, 150, 75);
              AccountRequestState.field_f.drawCentred(Integer.toString(param1.field_nb[param1.field_qb].field_i.field_d), 602 - this.field_f, 335, 65280, -1);
              if (!(7 >= param1.field_nb[param1.field_qb].field_i.field_d) ||
                !(param1.field_I.field_a[param1.field_nb[param1.field_qb].field_i.field_g] > 0)) {
                SoftwareRasterizer.fillRectangle(618 - this.field_f, 325, 6, 11, 6052956);
              }
            } else {
              SoftwareRasterizer.fillRectangle(582 - this.field_f, 325, 6, 11, 6052956);
              SoftwareRasterizer.fillRectangle(618 - this.field_f, 325, 6, 11, 6052956);
            }
            var9 = 171;
            var10 = 171;
            if (PasswordValidator.field_o == 1) {
              var10 += 6;
              var9 += 23;
            }
            param1.field_nb[param1.field_qb].recalculateEquipmentLoad((byte) 37);
            AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_e), var9, 406 - this.field_f, 16777215, -1);
            SoftwareRasterizer.setClip(var9, 0, param1.field_nb[param1.field_qb].field_t * 3 + var9, 640);
            WhirlpoolHasher.field_e.drawGrayModulated(var10, 416 - this.field_f, 16711680);
            SoftwareRasterizer.resetClip();
            AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_t), var9 + 1, -this.field_f + 426, 0, -1);
            AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_t), var9 - 1, 416 + (-this.field_f + 10), 0, -1);
            AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_t), var9, 10 + (-this.field_f + 416 + 1), 0, -1);
            AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_t), var9, 10 + (-this.field_f + 416 - 1), 0, -1);
            AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_t), var9, 10 + (416 - this.field_f), 16711680, -1);
            var11 = 65793 * (int)(Math.sin(AccountFormLabels.field_f) * 120.0) + 7895160;
            SoftwareRasterizer.setClip(var9, 0, param1.field_nb[param1.field_qb].field_w * 3 + var9, 640);
            WhirlpoolHasher.field_e.drawGrayModulated(var10, 432 - this.field_f, 255);
            if (param1.field_nb[param1.field_qb].field_w != param1.field_nb[param1.field_qb].field_s) {
              SoftwareRasterizer.fillRectangleAlpha(var9, 432 - this.field_f, param1.field_nb[param1.field_qb].field_s * 3, 9, var11, 192);
              SoftwareRasterizer.fillRectangleAlpha(3 * param1.field_nb[param1.field_qb].field_s + var9, 432 - this.field_f, 3 * (-param1.field_nb[param1.field_qb].field_s + param1.field_nb[param1.field_qb].field_w), 9, var11 & 16711680, 192);
              SoftwareRasterizer.resetClip();
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_s + AccountRequestState.field_b, var9 + 1, 10 + (432 - this.field_f), 0, -1);
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_s + AccountRequestState.field_b, var9 - 1, -this.field_f + 442, 0, -1);
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_s + AccountRequestState.field_b, var9, 442 - this.field_f + 1, 0, -1);
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_s + AccountRequestState.field_b, var9, 432 - this.field_f + 9, 0, -1);
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_s + AccountRequestState.field_b, var9, 10 + (-this.field_f + 432), var11, -1);
            } else {
              SoftwareRasterizer.resetClip();
              AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_s), var9 + 1, 432 - this.field_f + 10, 0, -1);
              AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_s), var9 - 1, 10 - this.field_f + 432, 0, -1);
              AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_s), var9, 1 + (442 - this.field_f), 0, -1);
              AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_s), var9, 10 + (432 - (this.field_f + 1)), 0, -1);
              AccountRequestState.field_f.drawString(Integer.toString(param1.field_nb[param1.field_qb].field_s), var9, 432 - (this.field_f - 10), 8421631, -1);
            }
            SoftwareRasterizer.setClip(var9, 0, param1.field_nb[param1.field_qb].field_u * 3 + var9, 640);
            WhirlpoolHasher.field_e.drawGrayModulated(var10, 448 - this.field_f, 16776960);
            if (param1.field_nb[param1.field_qb].field_w != param1.field_nb[param1.field_qb].field_s) {
              SoftwareRasterizer.fillRectangleAlpha(var9, 448 - this.field_f, param1.field_nb[param1.field_qb].field_v * 3, 9, var11, 192);
              SoftwareRasterizer.fillRectangleAlpha(param1.field_nb[param1.field_qb].field_v * 3 + var9, -this.field_f + 448, (param1.field_nb[param1.field_qb].field_u - param1.field_nb[param1.field_qb].field_v) * 3, 9, 16711680 & var11, 192);
            }
            SoftwareRasterizer.resetClip();
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_x + "/" + param1.field_nb[param1.field_qb].field_v, 1 + var9, 448 - this.field_f + 10, 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_x + "/" + param1.field_nb[param1.field_qb].field_v, -1 + var9, -this.field_f + 448 + 10, 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_x + "/" + param1.field_nb[param1.field_qb].field_v, var9, 458 - (this.field_f - 1), 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_x + "/" + param1.field_nb[param1.field_qb].field_v, var9, -1 - this.field_f + 448 + 10, 0, -1);
            if (param1.field_nb[param1.field_qb].field_s == param1.field_nb[param1.field_qb].field_w) {
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_x + "/" + param1.field_nb[param1.field_qb].field_v, var9, 10 + (-this.field_f + 448), 16776960, -1);
            } else {
              AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_x + "/" + param1.field_nb[param1.field_qb].field_v, var9, 10 + (448 - this.field_f), var11, -1);
            }
            SoftwareRasterizer.setClip(var9, 0, 3 * param1.field_nb[param1.field_qb].field_B + var9, 640);
            WhirlpoolHasher.field_e.drawGrayModulated(var10, 464 - this.field_f, 16777215);
            SoftwareRasterizer.resetClip();
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_B + "%", 1 + var9, 10 + (-this.field_f + 464), 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_B + "%", var9 - 1, 10 + (464 - this.field_f), 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_B + "%", var9, 10 + (-this.field_f + 464 + 1), 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_B + "%", var9, -1 + (10 + (464 - this.field_f)), 0, -1);
            AccountRequestState.field_f.drawString(param1.field_nb[param1.field_qb].field_B + "%", var9, 474 - this.field_f, 16777215, -1);
          }
          SoftwareRasterizer.resetClip();
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_403_0 = var3;
          stackIn_403_1 = new StringBuilder().append("vl.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_404_2 = "null";
          } else {
            stackIn_404_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_403_0), ((StringBuilder) (Object) stackIn_403_1).append(stackIn_404_2).append(')').toString());
        }
    }

    SquadEquipmentScreen() {
        this.field_d = -1;
        this.field_g = -1;
        MusicPatch.playIndexedSoundEffectWithIntGuard(94, 26);
        this.field_b = false;
        this.field_f = -356;
    }

    static {
        field_i = new IntrusiveDeque();
        field_h = 0;
        field_e = new int[4];
    }
}
