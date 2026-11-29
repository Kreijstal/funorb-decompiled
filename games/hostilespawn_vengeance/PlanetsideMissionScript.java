/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PlanetsideMissionScript extends MissionScript {
    static String field_n;
    static int field_m;
    static char[] field_g;
    private GridPoint field_f;
    static int[] field_i;
    private MissionTextPrompt field_h;
    static int field_l;
    static boolean field_k;
    static RgbSprite[] field_d;
    static int[] field_e;
    static String field_j;

    final static void closeOptionMenu(int param0) {
        EmailFormatValidator.field_o = null;
        ModalDialogHost.field_D = null;
        if (param0 < -56) {
          EncodedNameCredentials.field_j = null;
          WorldObject.field_k = null;
          TextInputField.field_U = false;
          return;
        }
        field_e = (int[]) null;
        EncodedNameCredentials.field_j = null;
        WorldObject.field_k = null;
        TextInputField.field_U = false;
    }

    final String getMissionBriefingText(boolean param0) {
        if (param0) {
          this.updateMission(90);
          return GamePacketOpcodeAndMissionText.field_e;
        }
        return GamePacketOpcodeAndMissionText.field_e;
    }

    final void initializeMission(int param0) {
        this.field_f = new GridPoint(AccountSessionSnapshot.field_a.field_v[2], AccountSessionSnapshot.field_a.field_v[3]);
        this.field_h = new MissionTextPrompt(ThemedButtonRenderer.field_w, 0, param0);
        this.field_h.field_m = Math.min(this.field_h.field_m, this.field_h.field_i.stringWidth(this.field_h.field_k));
        this.field_h.field_l = -24 + 24 * this.field_f.field_e;
        this.field_h.field_a = 1;
        this.field_h.field_d = 24 * this.field_f.field_g - 120;
        CrossfadingMidiPcmStream.selectObjectiveWaypoint(0, 1);
        if (6 <= AccountSessionSnapshot.field_a.field_v.length) {
          LabeledWidgetContainer.field_E.setCoordinates(AccountSessionSnapshot.field_a.field_v[4], 8360, AccountSessionSnapshot.field_a.field_v[5]);
        }
    }

    final static void sleepIgnoringInterrupts(int param0, long param1) {
        try {
          try {
            Thread.sleep(param1);
          } catch (InterruptedException interruptedException) {
          }
          if (param0 != 207) {
            field_l = -120;
            return;
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final void updateMission(int param0) {
        GridPoint var2 = TextHotspotBounds.field_m[0].field_j;
        if (param0 == -1) {
          TextLineMetrics.field_d = (AccountSessionSnapshot.field_a.field_d - var2.field_e) * 26 / AccountSessionSnapshot.field_a.field_d;
          if (!(SocketArchiveNetworkClient.manhattanDistance(var2, (byte) -109, LabeledWidgetContainer.field_E) >= 2)) {
            AccountNameAndAchievementSupport.awardMissionAchievement(false, 2);
          }
          return;
        }
        field_i = (int[]) null;
        TextLineMetrics.field_d = (AccountSessionSnapshot.field_a.field_d - var2.field_e) * 26 / AccountSessionSnapshot.field_a.field_d;
        if (!(SocketArchiveNetworkClient.manhattanDistance(var2, (byte) -109, LabeledWidgetContainer.field_E) >= 2)) {
          AccountNameAndAchievementSupport.awardMissionAchievement(false, 2);
        }
    }

    final void onMissionEnded(int param0) {
        if (!AccountNameNormalizationSupport.field_a) {
          LinkTextWidgetRenderer.unlockAchievement(226, (byte) 95, 29);
        }
        if (param0 != 0) {
          this.updateMission(-102);
          return;
        }
    }

    final static String readHuffmanCompressedText(int param0, int param1, PacketBuffer param2) {
        int var3_int = 0;
        Exception var3 = null;
        RuntimeException var3_ref = null;
        byte[] var4 = null;
        int var5 = 0;
        String var6 = null;
        String stackIn_4_0 = null;
        String stackIn_6_0 = null;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        Throwable decompiledCaughtException = null;
        try {
          try {
            var3_int = param2.readSmart(255);
            if (param0 < var3_int) {
              var3_int = param0;
            }
            var4 = new byte[var3_int];
            var5 = 85 % ((71 - param1) / 43);
            param2.field_i = param2.field_i + VerticalScrollbar.field_Tb.decode(0, param2.field_n, param2.field_i, 17112, var3_int, var4);
            var6 = PasswordValidator.decodeCp1252String(var4, 0, (byte) -120, var3_int);
            stackIn_4_0 = var6;
            return stackIn_4_0;
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var3 = (Exception) (Object) decompiledCaughtException;
            stackIn_6_0 = "Cabbage";
            return stackIn_6_0;
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var3_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_9_0 = var3_ref;
          stackIn_9_1 = new StringBuilder().append("pk.K(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    public static void clearStaticReferences(int param0) {
        field_g = null;
        field_d = null;
        if (param0 == 2) {
          field_e = null;
          field_j = null;
          field_i = null;
          field_n = null;
          return;
        }
        field_d = (RgbSprite[]) null;
        field_e = null;
        field_j = null;
        field_i = null;
        field_n = null;
    }

    final void drawMissionPrompts(byte param0) {
        int var3 = -118 % ((param0 + 48) / 38);
        GridPoint var2 = TextHotspotBounds.field_m[0].field_j;
        if (1 != this.field_h.field_a) {
          return;
        }
        if (this.field_h.drawIfVisible((byte) -127)) {
          return;
        }
        if (var2.field_e >= this.field_f.field_e) {
          this.field_h.field_a = 2;
          return;
        }
    }

    public PlanetsideMissionScript() {
    }

    static {
        field_g = new char[]{(char)32, (char)160, (char)95, (char)45, (char)224, (char)225, (char)226, (char)228, (char)227, (char)192, (char)193, (char)194, (char)196, (char)195, (char)232, (char)233, (char)234, (char)235, (char)200, (char)201, (char)202, (char)203, (char)237, (char)238, (char)239, (char)205, (char)206, (char)207, (char)242, (char)243, (char)244, (char)246, (char)245, (char)210, (char)211, (char)212, (char)214, (char)213, (char)249, (char)250, (char)251, (char)252, (char)217, (char)218, (char)219, (char)220, (char)231, (char)199, (char)255, (char)376, (char)241, (char)209, (char)223};
        field_n = "Pick up enough explosive charges to destroy the incursion points.";
        field_l = 4;
        field_j = "Locate the reactor to return power to the lift.";
        field_e = new int[]{272, 272, 558};
    }
}
