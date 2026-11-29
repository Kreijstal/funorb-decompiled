/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MidiNoteMask extends IntrusiveNode {
    static QuickChatParameterType field_j;
    byte[] field_h;
    static String field_k;
    static double field_i;

    final static boolean isStartupPastInitialLoading(int param0) {
        boolean stackIn_6_0 = false;
        if (param0 >= -44) {
          field_k = (String) null;
        }
        stackIn_6_0 = (RememberedLoginMethod.field_c >= 10) && (AxisScrollbar.field_Kb >= 13);
        return stackIn_6_0;
    }

    public static void clearSharedMissionReferences(byte param0) {
        field_j = null;
        field_k = null;
        if (param0 != -52) {
          MidiNoteMask.initializeMissionPrompts(79);
        }
    }

    final static void updateWorldAndCamera(WorldEntity param0, int param1, int param2, int param3, byte param4, int param5, int param6, boolean[] param7, double param8, double param9, int[] param10, int param11) {
        int var21 = 0;
        int var22 = 0;
        RuntimeException stackIn_50_0 = null;
        StringBuilder stackIn_50_1 = null;
        String stackIn_51_2 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        StringBuilder stackIn_56_1 = null;
        String stackIn_57_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var14_int = 0;
        RuntimeException var14 = null;
        int var15 = 0;
        WorldEntity var15_ref_oj = null;
        int var16 = 0;
        GridPoint var16_ref_oc = null;
        int var17 = 0;
        int var18 = 0;
        int var19 = 0;
        int var20 = 0;
        int var23 = 0;
        int var14_intLifetime1;
        int var17Lifetime1;
        int var18Lifetime1;
        var23 = HostileSpawn.field_I ? 1 : 0;
        try {
          HuffmanDecoder.field_e = 0;
          ReflectionCheckRequest.field_u = ReflectionCheckRequest.field_u + 1;
          ArchiveSourceManager.field_i = ArchiveSourceManager.field_i + 1;
          for (var14_int = 0; ProxySocketFactory.field_j > var14_int; var14_int++) {
            var15_ref_oj = TextHotspotBounds.field_m[var14_int];
            var16_ref_oc = var15_ref_oj.field_j;
            var17 = var16_ref_oc.field_e - param3;
            if (var17 < 0) {
              var17 = -var17;
            }
            var18 = -param6 + var16_ref_oc.field_g;
            if (var18 < 0) {
              var18 = -var18;
            }
            if (var17 <= 53 && (var15_ref_oj.field_i == 30 ||
              40 >= var18)) {
              GameMenuController.field_n[HuffmanDecoder.field_e] = var15_ref_oj;
              HuffmanDecoder.field_e = HuffmanDecoder.field_e + 1;
            }
          }
          RoutefindingAndMeshBuckets.updateMissionRoutefinding(2);
          var14_intLifetime1 = (int)(((double)param3 + param9) * 24.0 - 320.0);
          if (param4 != 15) {
            MidiNoteMask.clearSharedMissionReferences((byte) 30);
          }
          var14_intLifetime1 = var14_intLifetime1 + (int)((double)(-320 + MousePositionAndCp1252Input.field_c) * 0.5);
          var15 = (int)(((double)param6 + param8) * 24.0 - 240.0);
          PendingByteArrayRead.field_p.field_e = (9 * PendingByteArrayRead.field_p.field_e + var14_intLifetime1) / 10;
          var15 = var15 + (int)(0.5 * (double)(CachedArchiveSource.field_m - 240));
          PendingByteArrayRead.field_p.field_g = (var15 + PendingByteArrayRead.field_p.field_g * 9) / 10;
          if (0 < TickedSliderWidget.field_N) {
            TickedSliderWidget.field_N = TickedSliderWidget.field_N - 1;
            PendingByteArrayRead.field_p.field_e = PendingByteArrayRead.field_p.field_e + (int)((-0.5 + Math.random()) * 8.0);
            PendingByteArrayRead.field_p.field_g = PendingByteArrayRead.field_p.field_g + (int)(8.0 * (Math.random() - 0.5));
          }
          if (FullscreenNoticeType.field_c == 0) {
            EmailAvailabilityRequest.field_d.setCoordinates((MousePositionAndCp1252Input.field_c + PendingByteArrayRead.field_p.field_e) / 24, 8360, (PendingByteArrayRead.field_p.field_g + CachedArchiveSource.field_m) / 24);
          }
          var16 = param6 - 25;
          var17Lifetime1 = 25 + param6;
          var18Lifetime1 = -30 + param3;
          if (var17Lifetime1 >= param11) {
            var17Lifetime1 = param11 - 1;
          }
          var19 = 30 + param3;
          if (var18Lifetime1 < 0) {
            var18Lifetime1 = 0;
          }
          if (var16 < 0) {
            var16 = 0;
          }
          if (param1 <= var19) {
            var19 = -1 + param1;
          }
          for (var21 = var16; var21 < var17Lifetime1; var21++) {
            var20 = var18Lifetime1 + param1 * var21;
            for (var22 = var18Lifetime1; var19 > var22; var22++) {
              if (!param7[var20]) {
                if (param10[var20] > 10) {
                  param10[var20] = param10[var20] - 1;
                }
              } else {
                if (param10[var20] < 26) {
                  param10[var20] = param10[var20] + 1;
                }
              }
              var20++;
            }
          }
          ArchiveSourceManager.advanceWorldEffects(true);
          QuickChatPhraseArchive.collectNearbyPickups(param3, param8, param6, param4 - 5176, param9, param5);
          ConfirmedEmailAvailabilityValidator.updateMissionEntities((byte) 61, EmailAvailabilityRequest.field_d);
          ConfirmedEmailAvailabilityValidator.updateEntityMovementAndInteractions(param3, param6, param0, param5, 0);
          if (null != ActiveMissionAndAudioState.field_g) {
            ActiveMissionAndAudioState.field_g.updateMission(-1);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var14 = decompiledCaughtException;
          stackIn_50_0 = var14;
          stackIn_50_1 = new StringBuilder().append("bc.B(");
          if (param0 == null) {
            stackIn_51_2 = "null";
          } else {
            stackIn_51_2 = "{...}";
          }
          stackIn_53_1 = ((StringBuilder) (Object) stackIn_50_1).append(stackIn_51_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(',').append(param5).append(',').append(param6).append(',');
          if (param7 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          stackIn_56_1 = ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param8).append(',').append(param9).append(',');
          if (param10 == null) {
            stackIn_57_2 = "null";
          } else {
            stackIn_57_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_50_0), ((StringBuilder) (Object) stackIn_56_1).append(stackIn_57_2).append(',').append(param11).append(')').toString());
        }
    }

    final static void initializeMissionPrompts(int param0) {
        int incrementValue$0 = 0;
        int incrementValue$1 = 0;
        int incrementValue$2 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        int incrementValue$6 = 0;
        int incrementValue$7 = 0;
        int incrementValue$8 = 0;
        int incrementValue$9 = 0;
        int incrementValue$10 = 0;
        int incrementValue$11 = 0;
        int var1;
        int var2;
        int[] var3;
        var2 = HostileSpawn.field_I ? 1 : 0;
        if (AccountTextAndPasswordRules.field_e == null) {
          AccountTextAndPasswordRules.field_e = new MissionTextPrompt[]{};
        }
        if (MissionSelectionAndResourceAccess.field_c == 0 &&
          FieldValidationStatus.field_c == 0) {
          if (AccountTextAndPasswordRules.field_e.length > 0 &&
            AsyncUrlDownload.field_h == AccountTextAndPasswordRules.field_e[0].field_k) {
            return;
          }
          AccountTextAndPasswordRules.field_e = new MissionTextPrompt[12];
          var1 = 0;
          incrementValue$0 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$0] = new MissionTextPrompt(AsyncUrlDownload.field_h, 1048, 1202, 320, 0);
          incrementValue$1 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$1] = new MissionTextPrompt(IntrusiveNode.field_b, 989, 1151, 256, 1);
          incrementValue$2 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$2] = new MissionTextPrompt(VolumeRampingMidiPcmStream.field_V, 1375, 1225, 192, 2);
          incrementValue$3 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$3] = new MissionTextPrompt(StartupProgressAndStatusResources.field_a, 822, 1229, 225, 3, true);
          incrementValue$4 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$4] = new MissionTextPrompt(StartupProgressAndStatusResources.field_a, 822, 1229, 225, 4, true);
          incrementValue$5 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$5] = new MissionTextPrompt(AccountHandshakeAndMissionMusic.field_d, 1264, 1109, 220, 5, true);
          incrementValue$6 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$6] = new MissionTextPrompt(AlphaWidgetContainer.field_E, 1352, 500, 180, 10, true);
          incrementValue$7 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$7] = new MissionTextPrompt(AlphaWidgetContainer.field_E, 1352, 1142, 180, 10);
          incrementValue$8 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$8] = new MissionTextPrompt(ValidationStatusIcon.field_G, 1530, 570, 180, 11, true);
          incrementValue$9 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$9] = new MissionTextPrompt(ValidationStatusIcon.field_G, 1850, 1104, 200, 12, true);
          incrementValue$10 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$10] = new MissionTextPrompt(LabeledCheckboxRenderer.field_q, 2210, 850, 160, 13, true);
          incrementValue$11 = var1;
          var1++;
          AccountTextAndPasswordRules.field_e[incrementValue$11] = new MissionTextPrompt(PendingServerRequest.field_k, 2210, 850, 160, 14, true);
          AccountTextAndPasswordRules.field_e[-1 + var1].field_h = Math.max(AccountTextAndPasswordRules.field_e[var1 - 1].field_h, AccountTextAndPasswordRules.field_e[var1 - 2].field_h);
        } else if (0 == FieldValidationStatus.field_c &&
          MissionSelectionAndResourceAccess.field_c == 1) {
          if (AccountTextAndPasswordRules.field_e.length > 0 &&
            DirectByteStorage.field_l == AccountTextAndPasswordRules.field_e[0].field_k) {
            return;
          }
          AccountTextAndPasswordRules.field_e = new MissionTextPrompt[2];
          AccountTextAndPasswordRules.field_e[0] = new MissionTextPrompt(DirectByteStorage.field_l, 600, 650, 200, true);
          AccountTextAndPasswordRules.field_e[1] = new MissionTextPrompt(PcmResampler.field_d, 480, 650, 200, true);
        } else if (0 == FieldValidationStatus.field_c &&
          MissionSelectionAndResourceAccess.field_c == 3) {
          if (AccountTextAndPasswordRules.field_e.length > 0 &&
            DirectByteStorage.field_l == AccountTextAndPasswordRules.field_e[0].field_k) {
            return;
          }
          AccountTextAndPasswordRules.field_e = new MissionTextPrompt[1];
          AccountTextAndPasswordRules.field_e[0] = new MissionTextPrompt(TextFieldValidator.field_m, 1800, 2050, 200, false);
        } else {
          if (0 < AccountTextAndPasswordRules.field_e.length) {
            AccountTextAndPasswordRules.field_e = new MissionTextPrompt[]{};
          }
        }
        if (param0 >= -77) {
          var3 = (int[]) null;
          MidiNoteMask.updateWorldAndCamera((WorldEntity) null, -120, 114, -115, (byte) -25, 124, -115, (boolean[]) null, 0.10071681121268564, -0.6069070466002616, (int[]) null, 49);
        }
    }

    MidiNoteMask(byte[] param0) {
        try {
          this.field_h = param0;
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "bc.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = new QuickChatParameterType(13, 0, 1, 0);
        field_k = "I will need energy weapons or explosives to get past these turrets.";
    }
}
