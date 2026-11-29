/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class GameScoreAndAchievements {
    static BufferedRandomAccessFile field_b;
    static AccountConnectionPhase field_a;

    public static void clearStaticReferences(int param0) {
        field_a = null;
        if (param0 != 1) {
          field_a = (AccountConnectionPhase) null;
        }
        field_b = null;
    }

    final static void writeScoreSubmission(ScoreSubmission param0, int param1, int param2) {
        BitPacketBuffer var7 = null;
        BitPacketBuffer var8 = null;
        int var4 = 0;
        int var5 = 0;
        int var6 = Terraphoenix.field_V;
        try {
          var7 = TextFieldValidator.field_l;
          var8 = var7;
          var8.writeCipheredByte(-17410, param1);
          var8.position = var8.position + 1;
          var4 = var8.position;
          var8.writeByte(1, -22);
          var8.writeShort(-1564407352, param0.field_s);
          var8.writeShort(-1564407352, param0.field_h);
          var8.writeShort(-1564407352, param0.field_q);
          var8.writeInt(param0.field_k, 8959);
          var8.writeInt(param0.field_l, 8959);
          var8.writeInt(param0.field_j, 8959);
          var8.writeInt(param0.field_o, 8959);
          var8.writeByte(param0.field_r.length, -99);
          for (var5 = param2; var5 < param0.field_r.length; var5++) {
            var7.writeInt(param0.field_r[var5], 8959);
          }
          var8.appendCrc32(var4, 8600);
          var8.backpatchByteLength(-var4 + var8.position, -119);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "mh.B(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static void recordAchievementUnlock(byte param0, int param1, int param2) {
        if (param0 <= 111) {
          return;
        }
        int var3 = 1 << param1;
        if ((var3 & DisplayMode.field_i) != 0) {
          return;
        }
        DisplayMode.field_i = DisplayMode.field_i | var3;
        TutorialText.field_a = TutorialText.field_a | var3;
        SquadMemberProfile.field_k.addFirst(new AchievementNotification(param1), -16611);
        if (!SocketArchiveNetworkClient.field_q) {
          if (!ClientPaneSelection.isOfflineInterfaceActive(-25704)) {
            RegistrationAgreementPane.queueAndSendAchievementUpdate(4, -CampaignScoreState.field_e + QuickChatPhraseRepository.field_c, EquipmentInstance.field_e, param1, ArchiveIndex.field_e, AsyncUrlDownload.field_a, param2, (byte) 43);
          } else {
            ClientErrorsAndLoadingText.field_c.addFirst(new AchievementUpdateRequest(param1, param2, -CampaignScoreState.field_e + QuickChatPhraseRepository.field_c, ArchiveIndex.field_e, EquipmentInstance.field_e, AsyncUrlDownload.field_a), -16611);
          }
        }
    }

    final static void drawBenefitsScreenshotPreview(byte param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2_int = 0;
        Object var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Sprite var6 = null;
        Sprite var7 = null;
        Sprite var8 = null;
        int var3Lifetime1;
        var4 = Terraphoenix.field_V;
        try {
          SoftwareRasterizer.drawRectangleOutline(243, 197, 369, 143, 16777215);
          SoftwareRasterizer.fillRectangle(244, 198, 367, 141, 0);
          if (SquadInventory.field_f == null) {
            if (null != ClientScreenState.field_m) {
              ClientScreenState.field_m.drawParagraph(TextHotspotBounds.field_k, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
            return;
          }
          var6 = SquadInventory.field_f[ProgressSubmission.field_q];
          if (var6 == null) {
            if (null != ClientScreenState.field_m) {
              ClientScreenState.field_m.drawParagraph(TextHotspotBounds.field_k, 245, 199, 365, 139, 16777215, -1, 1, 1, 0);
            }
          } else {
            var6.draw(245, 199);
          }
          if (ProgressSubmission.field_p < ByteStorage.field_c) {
            var7 = SquadInventory.field_f[AchievementNotification.field_h];
            if (var7 != null) {
              var2_int = ProgressSubmission.field_p * (60 + var7.field_q) / ByteStorage.field_c;
              var3 = var2_int - 30;
              if (!BattleSpriteRasterizer.field_c) {
                RegistrationAgreementPane.drawSpriteWithHorizontalOpacityGradient(var3 * -256 / 30, 245, (byte) -51, var7, 199, (var7.field_q - var3) * 256 / 30);
              } else {
                RegistrationAgreementPane.drawSpriteWithHorizontalOpacityGradient(256 * (-var3 + var7.field_q) / 30, 245, (byte) 99, var7, 199, var3 * -256 / 30);
              }
            }
          }
          if (null != ClientScreenState.field_m) {
            var2 = null;
            var5 = 0;
            var3Lifetime1 = var5;
            while (var5 < SquadInventory.field_f.length) {
              var8 = SquadInventory.field_f[var5];
              if (var8 != null && (var8.field_q != 365 ||
                var8.field_u != 139)) {
                if (var2 != null) {
                  var2 = (String) (var2) + ", " + var5;
                } else {
                  var2 = Integer.toString(var5);
                }
              }
              var5++;
            }
            if (var2 != null) {
              ClientScreenState.field_m.drawParagraph("Screenshot(s) " + (String) (var2) + " is/are the wrong size! Should be " + 365 + "<times>" + 139, 245, 199, 365, 139, 16737843, 0, 1, 1, 0);
            }
          }
          if (param0 > -52) {
            GameScoreAndAchievements.drawBenefitsScreenshotPreview((byte) -23);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1), "mh.C(" + param0 + ')');
        }
    }

    static {
    }
}
