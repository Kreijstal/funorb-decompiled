/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PowerLinkedEntitySupport {
    static int[] field_c;
    static volatile int field_d;
    static RgbSprite field_a;
    static RgbSprite field_b;

    public static void clearEntitySupportSprites(int param0) {
        try {
          field_c = null;
          field_a = null;
          field_b = null;
          if (param0 <= 24) {
            field_d = -17;
          }
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "lc.B(" + param0 + ')');
        }
    }

    final static void deactivatePowerLinkedEntity(WorldEntity param0, int param1) {
        boolean stackIn_14_0 = false;
        int stackIn_45_0 = 0;
        RuntimeException stackIn_53_0 = null;
        StringBuilder stackIn_53_1 = null;
        String stackIn_54_2 = null;
        RuntimeException decompiledCaughtException = null;
        boolean stackOut_13_0;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        var5 = HostileSpawn.field_I ? 1 : 0;
        try {
          var2_int = -101 / ((param1 + 64) / 34);
          if (param0.field_i == 125) {
            param0.field_I = 1;
            param0.field_i = 126;
            param0.field_u = MissionCheckpointState.field_l[129];
            if (PendingByteArrayRead.field_l == 1 &&
              ArchiveNetworkClient.tryAcquireSoundEffectCooldown((byte) 115)) {
              RasterAndMixerState.field_c.playSample(NetworkArchiveRequest.field_A[17], 100, EncodedNameCredentials.field_i);
            }
            boolean decompiledFrameCompleted0 = true;
            IntrusiveNode.triggerPowerSourceDestruction(param0.field_j.getClampedTileIndex(-4), (byte) 125);
            var3 = AccountSessionSnapshot.field_a.field_g[param0.field_j.getClampedTileIndex(-4)];
            if (var3 > 0) {
              var4 = 0;
              while (!(ProxySocketFactory.field_j <= var4)) {
                stackOut_13_0 = TextHotspotBounds.field_m[var4].field_b;
                stackIn_45_0 = stackOut_13_0 ? 1 : 0;
                stackIn_14_0 = stackOut_13_0;
                if (var5 != 0) {
                  decompiledFrameCompleted0 = false;
                  break;
                }
                if (stackIn_14_0 &&
                  TextHotspotBounds.field_m[var4].field_i != 8 &&
                  var3 == AccountSessionSnapshot.field_a.field_g[TextHotspotBounds.field_m[var4].field_j.getClampedTileIndex(-4)]) {
                  if (TextHotspotBounds.field_m[var4].field_i != 27) {
                    TextHotspotBounds.field_m[var4].field_I = 0;
                  } else {
                    AccountNameAvailabilityValidator.field_o = false;
                    if (FieldValidationStatus.field_c == 1 &&
                      MissionSelectionAndResourceAccess.field_c == 3) {
                      LinkTextWidgetRenderer.unlockAchievement(231, (byte) -113, 24);
                    }
                    TextHotspotBounds.field_m[var4].switchToDeathSprite((byte) -99);
                  }
                }
                var4++;
              }
            }
            if (decompiledFrameCompleted0) {
              if (ActiveMissionAndAudioState.field_g != null) {
                ActiveMissionAndAudioState.field_g.onSecurityConsoleActivated(-45, param0);
              }
              stackIn_45_0 = 100;
            }
            if (stackIn_45_0 > TickedSliderWidget.field_N) {
              TickedSliderWidget.field_N = 100;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_53_0 = var2;
          stackIn_53_1 = new StringBuilder().append("lc.C(");
          if (param0 == null) {
            stackIn_54_2 = "null";
          } else {
            stackIn_54_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_53_0), ((StringBuilder) (Object) stackIn_53_1).append(stackIn_54_2).append(',').append(param1).append(')').toString());
        }
    }

    final static void initializeAccountFormResources(boolean param0, ResourceArchive param1, ResourceArchive param2, int param3, ResourceArchive param4) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_15_1 = null;
        String stackIn_16_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          KerrusDebriefAndSceneryResources.field_a = StandardContentDialog.createEmailAvailabilityRequest(false, "");
          KerrusDebriefAndSceneryResources.field_a.complete(param3 ^ 21648, false);
          ProxyAuthenticationRequiredException.loadCommonInterfaceAssets(0, param4, param1, param2);
          SceneryObject.initializeSharedWidgetResources(false);
          StartupProgressAndStatusResources.field_f = MembershipExpansionPanel.field_q;
          if (param3 != 12789) {
            return;
          }
          DropTargetWidgetContainer.field_I = MembershipExpansionPanel.field_q;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_7_0 = runtimeException;
          stackIn_7_1 = new StringBuilder().append("lc.A(").append(param0).append(',');
          if (param1 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',');
          if (param2 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_15_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_16_2 = "null";
          } else {
            stackIn_16_2 = "{...}";
          }
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_15_1).append(stackIn_16_2).append(')').toString());
        }
    }

    static {
        field_c = new int[8192];
        field_d = -1;
    }
}
